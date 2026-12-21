package com.github.enerccio.marginalia.domain.service.impl;

import com.github.enerccio.llm.commons.domain.service.impl.ExtendableServiceImpl;

import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.domain.service.NotificationService;
import com.github.enerccio.llm.commons.domain.service.run.Runs;
import com.github.enerccio.llm.commons.Constants;
import com.github.enerccio.marginalia.domain.collections.SummaryType;
import com.github.enerccio.marginalia.domain.components.SummaryNode;
import com.github.enerccio.marginalia.domain.components.SummaryPlanner;
import com.github.enerccio.llm.commons.domain.components.TokenLimits;
import com.github.enerccio.llm.commons.domain.listener.ExtendableEntityListener;
import com.github.enerccio.marginalia.domain.model.impl.*;
import com.github.enerccio.llm.commons.domain.model.impl.*;
import com.github.enerccio.marginalia.domain.repository.SummaryRepository;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.InferenceService.ChunkType;
import com.github.enerccio.llm.commons.domain.service.InferenceService.InferenceAsyncCallback;
import com.github.enerccio.llm.commons.domain.service.InferenceService.InferenceAsyncController;
import com.github.enerccio.llm.commons.domain.service.inference.LLMChatMessage;
import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.llm.commons.domain.service.job.JobCallType;
import com.github.enerccio.llm.commons.domain.service.job.JobStatus;
import com.github.enerccio.llm.commons.domain.service.job.Jobs;
import com.github.enerccio.marginalia.domain.templates.MetaSummaryTemplateData;
import com.github.enerccio.marginalia.domain.templates.SummaryTemplateData;
import com.github.enerccio.llm.commons.domain.templates.TemplateContext;
import com.github.enerccio.llm.commons.domain.templates.TemplateVariables;
import com.github.enerccio.llm.commons.domain.traits.CommonTx;
import com.github.enerccio.llm.commons.domain.traits.CommonTxReadOnly;
import com.github.enerccio.marginalia.extensions.PartTextRegistry;
import com.github.enerccio.llm.commons.bound.ThreadCopyRequestAttributes;
import com.github.enerccio.llm.commons.bound.ThreadCopyRequestAttributes.InRequestScope;
import com.github.enerccio.marginalia.utils.SummaryTransfer;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.context.request.RequestAttributes;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;
import java.util.stream.Collectors;
import com.github.enerccio.marginalia.domain.templates.StoryTemplateContext;

public class SummaryServiceImpl extends ExtendableServiceImpl<Summary, SummaryRepository> implements SummaryService {

    private static final Logger log = LoggerFactory.getLogger(SummaryServiceImpl.class);

    private final ExtendableEntityListener extendableListener = new ExtendableEntityListener();

    @Autowired
    private Localization loc;

    @Autowired
    @Lazy
    private SummaryService self;

    @Autowired
    private MessagePromptService messagePromptService;

    @Autowired
    private LorebookActivationService loreActivationService;

    @Autowired
    private ChatMessageService chatMessageService;

    @Autowired
    private PartTextRegistry partTextRegistry;

    @Autowired
    private InferenceServices inferenceServices;

    @Autowired
    private AIService aiService;

    @Autowired
    private ProtocolService protocolService;

    @Autowired
    private ManuscriptService manuscriptService;

    @Autowired
    private TemplateService templateService;

    @Autowired
    @Lazy
    private AgentRunService agentRunService;

    @Autowired
    @Qualifier("common")
    private PlatformTransactionManager transactionManager;

    @Override
    @CommonTx
    public CancellationToken createSummary(Manuscript manuscript, ChatMessage from, AsyncCallback callback) throws Exception {
        return createSummary(manuscript, from, null, callback);
    }

    @Override
    @CommonTx
    public CancellationToken createMetaSummary(Manuscript manuscript, ChatMessage from, ChatMessage to, AsyncCallback callback) throws Exception {
        if (to == null)
            return null;
        return createSummary(manuscript, from, to, callback);
    }

    /**
     * @param to null for summary of the messages, otherwise the oldest message of the range the meta summary merges
     */
    private CancellationToken createSummary(Manuscript manuscript, ChatMessage from, ChatMessage to, AsyncCallback callback) throws Exception {
        if (manuscript == null || from == null || callback == null || manuscript.getAi() == null)
            return null;
        agentRunService.checkNotLocked(manuscript);

        AI ai = aiService.find(manuscript.getAi());
        Protocol protocol = protocolService.find(manuscript.getProtocol());
        InferenceService inferenceService = inferenceServices.forAIOrThrow(ai);
        if (inferenceService == null)
            return null;
        
        CancellationToken cancellationToken = new CancellationToken();
        Summary newSummary = new Summary();
        newSummary.setReasoning("");
        newSummary.setSummary("");
        newSummary.setReasoningTokens(0L);
        newSummary.setSummaryTokens(0L);

        List<LLMChatMessage> payload = to == null
                ? createSummaryPayload(manuscript, from, ai, protocol, inferenceService, newSummary)
                : createMetaSummaryPayload(manuscript, from, to, ai, protocol, inferenceService, newSummary);
        if (payload == null)
            return null;

        newSummary = save(newSummary);
        Summary finalSummary = newSummary;
        InferenceAsyncCallback inferenceCallback = new InferenceAsyncCallback() {

            Summary summary = finalSummary;
            long lastSave = System.currentTimeMillis();
            final RequestAttributes attributes = ThreadCopyRequestAttributes.create();

            @Override
            public void onChunk(InferenceAsyncController controller, ChunkType chunkType, String text) throws Exception {
                try (InRequestScope _ = new InRequestScope(attributes)) {
                    if (chunkType == ChunkType.REASONING) {
                        summary.setReasoning(summary.getReasoning() + text);
                        summary.setReasoningTokens(inferenceService.countTokensApprox(summary.getReasoning()));
                    } else {
                        summary.setSummary(summary.getSummary() + text);
                        summary.setSummaryTokens(inferenceService.countTokensApprox(summary.getSummary()));
                    }
                    long now = System.currentTimeMillis();
                    if (now - Constants.WRITE_TIMEOUT > lastSave) {
                        lastSave = now;
                        summary = self.save(summary);
                    }
                    callback.onSummaryProgress(summary.getReasoning(), summary.getSummary());
                    controller.continueInference();
                }
            }

            @Override
            public void onCompletion() throws Exception {
                try (InRequestScope _ = new InRequestScope(attributes)) {
                    summary.setSummaryTokens(inferenceService.countTokens(summary.getSummary()));
                    summary.setReasoningTokens(inferenceService.countTokens(summary.getReasoning()));
                    summary = self.save(summary);
                    if (to == null) {
                        ChatMessage message = chatMessageService.find(from);
                        message.setSummary(summary);
                        chatMessageService.save(message);
                    } else {
                        summary = self.attachMetaSummary(summary, from);
                    }
                    callback.onSummaryFinished(summary);
                }
            }

            @Override
            public void onCancel() throws Exception {
                try (InRequestScope _ = new InRequestScope(attributes)) {
                    self.delete(summary, true);
                    callback.onSummaryTerminated();
                }
            }

            @Override
            public void onError(Throwable exception) throws Exception {
                try (InRequestScope _ = new InRequestScope(attributes)) {
                    self.delete(summary, true);
                    callback.onError(exception);
                }
            }

            @Override
            public boolean isDead() {
                return cancellationToken.isCancelled();
            }
        };

        // the summary row is inserted by this transaction: the inference runs on another thread, which saves the summary
        // as soon as the model answers, so it must not start before the commit makes the row visible to it
        Runnable start = () -> {
            try (InferenceSession _ = InferenceSession.open(InferenceSession.SUMMARY); UsageContext _ = UsageContext.open(manuscript)) {
                // a stop reaches the request also while the server still reads the prompt
                cancellationToken.onCancel(inferenceService.stream(payload, protocol, inferenceCallback)::cancel);
            } catch (Exception e) {
                log.error("Failed to start the summary inference", e);
                try {
                    inferenceCallback.onError(e);
                } catch (Exception ex) {
                    log.error("Failed to report the summary error", ex);
                }
            }
        };
        if (TransactionSynchronizationManager.isSynchronizationActive()) {
            TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
                @Override
                public void afterCommit() {
                    start.run();
                }
            });
        } else {
            start.run();
        }

        return cancellationToken;
    }

    @Override
    @CommonTxReadOnly
    public List<ChatMessage> unsummarizedParts(Manuscript manuscript) throws Exception {
        if (manuscript == null || manuscript.getActiveLeaf() == null) {
            return List.of();
        }
        List<ChatMessage> branch = chatMessageService.getBranchFromLeaf(manuscript.getActiveLeaf());
        int last = -1;
        for (int i = 0; i < branch.size(); i++) {
            if (branch.get(i).getSummary() != null) {
                last = i;
            }
        }
        return new ArrayList<>(branch.subList(last + 1, branch.size()));
    }

    @Override
    @CommonTxReadOnly
    public List<ChatMessage> planSummaries(Manuscript manuscript, SummaryPlanner.Options options, ChatMessage to) throws Exception {
        List<ChatMessage> parts = unsummarizedParts(manuscript);
        if (to != null) {
            int end = -1;
            for (int i = 0; i < parts.size(); i++) {
                if (Objects.equals(parts.get(i).getId(), to.getId())) {
                    end = i;
                }
            }
            if (end < 0) {
                throw new IllegalArgumentException("The part is not one without a summary");
            }
            parts = parts.subList(0, end + 1);
        }
        long limit = 0;
        if (manuscript.getAi() != null) {
            // room for the prompt of the summary and its instructions is kept, the parts are not the whole request
            limit = TokenLimits.promptTokens(aiService.find(manuscript.getAi()), protocolService.find(manuscript.getProtocol())) * 8L / 10;
        }
        return SummaryPlanner.plan(parts, options, limit);
    }

    @Override
    @CommonTxReadOnly
    public CancellationToken createSummaries(Manuscript manuscript, List<ChatMessage> parts, BatchCallback callback) throws Exception {
        if (manuscript == null || callback == null || parts == null || parts.isEmpty() || manuscript.getAi() == null) {
            return null;
        }
        agentRunService.checkNotLocked(manuscript);
        if (inferenceServices.forAIOrThrow(aiService.find(manuscript.getAi())) == null) {
            return null;
        }
        // a run of the book: it is not deleted or replaced under the batch; given back when the batch reports its end
        Runs.Run held = summaryRun(manuscript, null);
        SummaryBatch batch = new SummaryBatch(manuscript, List.copyOf(parts), endingWith(held, callback));
        // on a thread of its own: it calls services, each in a transaction of its own
        held.setOnStop(batch.token::cancel);
        Thread.ofVirtual().name("summaries").start(() -> {
            // its requests report to the run (the panel), also the ones made later from their callbacks
            try (Runs.Binding _ = held.bind()) {
                batch.run(0);
            }
        });
        return batch.token;
    }

    /**
     * @param notice the source of the notification the panel sends when the batch ends after its page is gone, null for none
     */
    private Runs.Run summaryRun(Manuscript manuscript, String notice) {
        return Runs.run("summaries", () -> loc.getValue(M_L.LABEL_GENERATING_SUMMARY)).container(manuscript)
                .hold(manuscript, Runs.Mode.READ).quiet().currentPage().notifies(notice, false, manuscript.getName()).start();
    }

    /** The callback of a batch that ends its run before it reports the end. */
    private static BatchCallback endingWith(Runs.Run run, BatchCallback callback) {
        return new BatchCallback() {
            @Override
            public void onStep(int number, int total, ChatMessage part) throws Exception {
                callback.onStep(number, total, part);
            }

            @Override
            public void onSummaryProgress(String reasoning, String summary) throws Exception {
                callback.onSummaryProgress(reasoning, summary);
            }

            @Override
            public void onFinished(int count) throws Exception {
                run.end(Runs.Outcome.FINISHED);
                callback.onFinished(count);
            }

            @Override
            public void onTerminated(int done) throws Exception {
                run.end(Runs.Outcome.STOPPED);
                callback.onTerminated(done);
            }

            @Override
            public void onError(Throwable throwable, int done) throws Exception {
                run.end(Runs.Outcome.FAILED);
                callback.onError(throwable, done);
            }
        };
    }

    /** The callback of a resummary that ends its run before it reports the end. */
    private static ResummaryCallback endingWith(Runs.Run run, ResummaryCallback callback) {
        return new ResummaryCallback() {
            @Override
            public void onStep(int number, int total, ChatMessage part, boolean meta) throws Exception {
                callback.onStep(number, total, part, meta);
            }

            @Override
            public void onSummaryProgress(String reasoning, String summary) throws Exception {
                callback.onSummaryProgress(reasoning, summary);
            }

            @Override
            public void onFinished(int count) throws Exception {
                run.end(Runs.Outcome.FINISHED);
                callback.onFinished(count);
            }

            @Override
            public void onTerminated() throws Exception {
                run.end(Runs.Outcome.STOPPED);
                callback.onTerminated();
            }

            @Override
            public void onError(Throwable throwable) throws Exception {
                run.end(Runs.Outcome.FAILED);
                callback.onError(throwable);
            }
        };
    }

    /**
     * One run of {@link #createSummaries}: a summary after the other, the next one starts when the previous one is stored.
     */
    private final class SummaryBatch {
        final CancellationToken token = new CancellationToken();

        private final Manuscript manuscript;
        private final List<ChatMessage> parts;
        private final BatchCallback callback;
        private final RequestAttributes attributes = ThreadCopyRequestAttributes.create();

        SummaryBatch(Manuscript manuscript, List<ChatMessage> parts, BatchCallback callback) {
            this.manuscript = manuscript;
            this.parts = parts;
            this.callback = callback;
        }

        void run(int index) {
            try (InRequestScope _ = new InRequestScope(attributes)) {
                if (token.isCancelled()) {
                    callback.onTerminated(index);
                    return;
                }
                if (index >= parts.size()) {
                    callback.onFinished(parts.size());
                    return;
                }
                callback.onStep(index + 1, parts.size(), parts.get(index));
                ChatMessage part = chatMessageService.find(parts.get(index));
                Runnable[] unregister = new Runnable[1];
                CancellationToken step = self.createSummary(manuscript, part, new AsyncCallback() {
                    @Override
                    public void onSummaryProgress(String reasoning, String summary) throws Exception {
                        callback.onSummaryProgress(reasoning, summary);
                    }

                    @Override
                    public void onSummaryFinished(Summary summary) {
                        release(unregister);
                        // not on the thread of the answer: the next request is started from a thread of its own
                        Thread.ofVirtual().name("summaries").start(() -> run(index + 1));
                    }

                    @Override
                    public void onSummaryTerminated() throws Exception {
                        release(unregister);
                        try (InRequestScope _ = new InRequestScope(attributes)) {
                            callback.onTerminated(index);
                        }
                    }

                    @Override
                    public void onError(Throwable throwable) throws Exception {
                        release(unregister);
                        fail(throwable, index);
                    }
                });
                if (step == null) {
                    fail(new IllegalStateException("The summary of the part " + part.getId() + " was not started"), index);
                    return;
                }
                unregister[0] = token.onCancel(step::cancel);
            } catch (Exception e) {
                fail(e, index);
            }
        }

        // the answer can arrive before the registration of the cancel is made
        private void release(Runnable[] unregister) {
            Runnable registered = unregister[0];
            if (registered != null) {
                registered.run();
            }
        }

        private void fail(Throwable error, int done) {
            log.error("Failed to create the summaries", error);
            try (InRequestScope _ = new InRequestScope(attributes)) {
                callback.onError(error, done);
            } catch (Exception e) {
                log.error("Failed to report the error of creating the summaries", e);
            }
        }
    }

    @Override
    @CommonTxReadOnly
    public CancellationToken resummarize(Manuscript manuscript, ResummaryCallback callback) throws Exception {
        if (manuscript == null || callback == null || manuscript.getAi() == null || manuscript.getActiveLeaf() == null) {
            return null;
        }
        agentRunService.checkNotLocked(manuscript);

        AI ai = aiService.find(manuscript.getAi());
        Protocol protocol = protocolService.find(manuscript.getProtocol());
        InferenceService inferenceService = inferenceServices.forAIOrThrow(ai);
        if (inferenceService == null) {
            return null;
        }

        // newest first
        List<ChatMessage> tree = chatMessageService.getBranchFromLeaf(manuscript.getActiveLeaf()).reversed();
        List<SummaryNode> roots = collectTree(tree);
        if (roots.isEmpty()) {
            return null;
        }
        Summary[] attached = new Summary[tree.size()];
        for (int i = 0; i < attached.length; i++) {
            ChatMessage message = tree.get(i);
            attached[i] = message.getSummary() == null ? null : find(message.getSummary());
        }

        // the oldest first, a summary after those it stands in for
        List<ResummaryStep> steps = new ArrayList<>();
        for (SummaryNode root : roots) {
            planResummary(root, tree, steps);
        }

        Runs.Run held = summaryRun(manuscript, NotificationService.RESUMMARIZE);
        ResummaryRun run = new ResummaryRun(manuscript, ai, protocol, inferenceService, tree, attached, roots, steps, endingWith(held, callback));
        // on a thread of its own: building a request calls services (each in its own transaction), which does not work
        // in the thread of this one, not even after its commit
        held.setOnStop(run.token::cancel);
        Thread.ofVirtual().name("resummarize").start(() -> {
            try (Runs.Binding _ = held.bind()) {
                run.run(0);
            }
        });
        return run.token;
    }

    private void planResummary(SummaryNode node, List<ChatMessage> tree, List<ResummaryStep> steps) {
        for (SummaryNode child : node.getChildren()) {
            planResummary(child, tree, steps);
        }
        steps.add(new ResummaryStep(node, indexOf(tree, node.getMessage()), node.getSummary().getSummaryType() == SummaryType.META_SUMMARY));
    }

    /**
     * Puts the new texts into the summaries, children first: a summary a meta summary replaced is kept as text inside it,
     * so the meta summary stores it again after it was changed.
     */
    private void storeResummary(SummaryNode node, Map<SummaryNode, ResummaryResult> results) throws Exception {
        SummaryNode replaced = null;
        for (SummaryNode child : node.getChildren()) {
            storeResummary(child, results);
            if (child.isReplaced()) {
                replaced = child;
            }
        }
        ResummaryResult result = results.get(node);
        Summary target = node.isReplaced() ? node.getSummary() : find(node.getSummary());
        target.setSummary(result.summary());
        target.setSummaryTokens(result.summaryTokens());
        target.setReasoning(result.reasoning());
        target.setReasoningTokens(result.reasoningTokens());
        target.setSummaryMessageHash(result.hash());
        if (replaced != null) {
            extendableListener.serialize(replaced.getSummary());
            target.setReplacedSummary(new String(replaced.getSummary().getExtendedContent(), StandardCharsets.UTF_8));
        }
        if (!node.isReplaced()) {
            save(target);
        }
    }

    private record ResummaryStep(SummaryNode node, int index, boolean meta) {
    }

    private record ResummaryResult(String summary, String reasoning, long summaryTokens, long reasoningTokens, String hash) {
    }

    /**
     * One run of {@link #resummarize}: the requests go one after another, the next one starts when the answer of the
     * previous one is complete. Everything is kept here and stored at the end.
     */
    private final class ResummaryRun {
        final CancellationToken token = new CancellationToken();

        private final Manuscript manuscript;
        private final AI ai;
        private final Protocol protocol;
        private final InferenceService inferenceService;
        // the branch, newest first, and the summary on each part of it (null for none)
        private final List<ChatMessage> tree;
        private final Summary[] attached;
        private final List<SummaryNode> roots;
        private final List<ResummaryStep> steps;
        private final ResummaryCallback callback;
        private final RequestAttributes attributes = ThreadCopyRequestAttributes.create();
        private final Map<SummaryNode, ResummaryResult> results = new IdentityHashMap<>();
        // the new text of the summaries that are stored on a part, by uuid: the hash of a meta summary is made of them
        private final Map<String, String> newTexts = new HashMap<>();
        // the job of the whole run (its requests go one after another, on different threads), null until the first step
        private Jobs.Handle job;

        ResummaryRun(Manuscript manuscript, AI ai, Protocol protocol, InferenceService inferenceService, List<ChatMessage> tree,
                     Summary[] attached, List<SummaryNode> roots, List<ResummaryStep> steps, ResummaryCallback callback) {
            this.manuscript = manuscript;
            this.ai = ai;
            this.protocol = protocol;
            this.inferenceService = inferenceService;
            this.tree = tree;
            this.attached = attached;
            this.roots = roots;
            this.steps = steps;
            this.callback = callback;
        }

        void run(int index) {
            try (InRequestScope _ = new InRequestScope(attributes)) {
                if (job == null) {
                    // ends in endJob, from whichever thread the last request answers on
                    job = Jobs.openAsync(InferenceSession.SUMMARY, "Rewrite of the summaries, " + steps.size() + " steps", JobCallType.LLM);
                    job.close();
                }
                if (token.isCancelled()) {
                    endJob(JobStatus.CANCELLED);
                    callback.onTerminated();
                    return;
                }
                if (index >= steps.size()) {
                    store();
                    endJob(JobStatus.COMPLETED);
                    callback.onFinished(steps.size());
                    return;
                }
                ResummaryStep step = steps.get(index);
                callback.onStep(index + 1, steps.size(), tree.get(step.index()), step.meta());

                SummaryPayload prepared = prepare(step);
                if (prepared == null) {
                    throw new IllegalStateException("Nothing to summarize at the part " + tree.get(step.index()).getId());
                }
                if (token.isCancelled()) {
                    endJob(JobStatus.CANCELLED);
                    callback.onTerminated();
                    return;
                }
                try (Jobs.Scope _ = job.enter(); InferenceSession _ = InferenceSession.open(InferenceSession.SUMMARY);
                     UsageContext _ = UsageContext.open(manuscript)) {
                    // a stop reaches the request also while the server still reads the prompt
                    StepCallback stepCallback = new StepCallback(index, step, prepared.hash());
                    stepCallback.unregister = token.onCancel(inferenceService.stream(prepared.payload(), protocol, stepCallback)::cancel);
                }
            } catch (Exception e) {
                fail(e);
            }
        }

        private void endJob(JobStatus status) {
            if (job != null) {
                job.finish(status);
            }
        }

        private void fail(Throwable error) {
            endJob(JobStatus.FAILED);
            log.error("Failed to write the summaries again", error);
            try (InRequestScope _ = new InRequestScope(attributes)) {
                callback.onError(error);
            } catch (Exception e) {
                log.error("Failed to report the error of writing the summaries again", e);
            }
        }

        private void store() throws Exception {
            agentRunService.checkNotLocked(manuscript);
            new TransactionTemplate(transactionManager).executeWithoutResult(_ -> {
                try {
                    for (SummaryNode root : roots) {
                        storeResummary(root, results);
                    }
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e) {
                    throw new IllegalStateException(e);
                }
            });
        }

        /**
         * The request and the hash of the summary at the step: for the parts it covers (down to the next part with a
         * summary), for a meta summary also the new texts of the summaries it stands in for.
         */
        private SummaryPayload prepare(ResummaryStep step) throws Exception {
            int index = step.index();
            ChatMessage head = tree.get(index);
            List<ChatMessage> branch = tree.subList(index, tree.size());
            if (!step.meta()) {
                int end = index + 1;
                while (end < tree.size() && attached[end] == null) {
                    end++;
                }
                return buildSummaryPayload(manuscript, head, branch, tree.subList(index, end), ai, protocol, inferenceService);
            }

            List<String> texts = new ArrayList<>();
            for (SummaryNode child : step.node().getChildren()) {
                texts.add(StringUtils.defaultString(results.get(child).summary()));
            }
            List<LLMChatMessage> payload = buildMetaPayload(manuscript, head, branch, texts, ai, protocol, inferenceService);
            return new SummaryPayload(payload, metaHash(step));
        }

        /**
         * The hash {@link #walkBlocks} makes of a meta summary block: the parts down to the summary it continues with and
         * the summaries on them, the head's own not included.
         */
        private String metaHash(ResummaryStep step) throws Exception {
            int index = step.index();
            int end = tree.size();
            String next = step.node().getSummary().getNextSummaryUuid();
            if (next != null) {
                for (int i = index + 1; i < tree.size(); i++) {
                    if (attached[i] != null && next.equals(attached[i].getUuid())) {
                        end = i;
                        break;
                    }
                }
            }
            BlockTexts texts = new BlockTexts() {
                @Override
                public String response(ChatMessage message) {
                    return message.getResponse();
                }

                @Override
                public String summary(Summary summary) {
                    return newTexts.getOrDefault(summary.getUuid(), summary.getSummary());
                }
            };
            MessageDigest digest = MessageDigest.getInstance("SHA512");
            for (int i = index; i < end; i++) {
                updateHash(digest, tree.get(i), i == index ? null : attached[i], texts);
            }
            return HexFormat.of().formatHex(digest.digest());
        }

        private final class StepCallback implements InferenceAsyncCallback {
            private final int index;
            private final ResummaryStep step;
            private final String hash;
            private final StringBuilder summary = new StringBuilder();
            private final StringBuilder reasoning = new StringBuilder();
            Runnable unregister = () -> {
            };

            StepCallback(int index, ResummaryStep step, String hash) {
                this.index = index;
                this.step = step;
                this.hash = hash;
            }

            @Override
            public void onChunk(InferenceAsyncController controller, ChunkType chunkType, String text) throws Exception {
                try (InRequestScope _ = new InRequestScope(attributes)) {
                    (chunkType == ChunkType.REASONING ? reasoning : summary).append(text);
                    callback.onSummaryProgress(reasoning.toString(), summary.toString());
                    controller.continueInference();
                }
            }

            @Override
            public void onCompletion() throws Exception {
                unregister.run();
                try (InRequestScope _ = new InRequestScope(attributes)) {
                    String text = summary.toString();
                    if (StringUtils.isBlank(text)) {
                        // storing it would wipe the summary
                        fail(new IllegalStateException("The model wrote no summary for the part " + tree.get(step.index()).getId()));
                        return;
                    }
                    ResummaryResult result = new ResummaryResult(text, reasoning.toString(), inferenceService.countTokens(text),
                            inferenceService.countTokens(reasoning.toString()), hash);
                    results.put(step.node(), result);
                    if (!step.node().isReplaced()) {
                        newTexts.put(step.node().getSummary().getUuid(), text);
                    }
                } catch (Exception e) {
                    fail(e);
                    return;
                }
                run(index + 1);
            }

            @Override
            public void onCancel() throws Exception {
                unregister.run();
                endJob(JobStatus.CANCELLED);
                try (InRequestScope _ = new InRequestScope(attributes)) {
                    callback.onTerminated();
                }
            }

            @Override
            public void onError(Throwable exception) throws Exception {
                unregister.run();
                fail(exception);
            }

            @Override
            public boolean isDead() {
                return token.isCancelled();
            }
        }
    }

    @Override
    @CommonTx
    public Summary copySummary(Summary summary) throws Exception {
        if (summary == null) return null;
        Summary copy = new Summary();
        copy.setReasoning(summary.getReasoning());
        copy.setReasoningTokens(summary.getReasoningTokens());
        copy.setSummary(summary.getSummary());
        copy.setSummaryTokens(summary.getSummaryTokens());
        copy.setSummaryMessageHash(summary.getSummaryMessageHash());
        copy.setSummaryType(summary.getSummaryType());
        copy.setNextSummaryUuid(summary.getNextSummaryUuid());
        copy.setReplacedSummary(summary.getReplacedSummary());
        return save(copy);
    }

    @Override
    @CommonTx
    public Summary attachMetaSummary(Summary metaSummary, ChatMessage message) throws Exception {
        message = chatMessageService.find(message);
        agentRunService.checkNotLocked(message.getParentScript());
        Summary replaced = message.getSummary() == null ? null : find(message.getSummary());
        if (replaced != null) {
            extendableListener.serialize(replaced);
            metaSummary.setReplacedSummary(new String(replaced.getExtendedContent(), StandardCharsets.UTF_8));
            swapUuid(replaced, metaSummary);
            replaced = save(replaced);
        }
        metaSummary = save(metaSummary);
        message.setSummary(metaSummary);
        chatMessageService.save(message);
        if (replaced != null) {
            delete(replaced, true);
        }
        return metaSummary;
    }

    @Override
    @CommonTx
    public void softDeleteForManuscript(Manuscript manuscript) throws Exception {
        getRepository().softDeleteByManuscript(manuscript);
    }

    @Override
    @CommonTx
    public void softDeleteForMessages(Collection<Long> messageIds) throws Exception {
        getRepository().softDeleteByMessageIds(messageIds);
    }

    @Override
    @CommonTx
    public ChatMessage removeSummary(ChatMessage message, boolean unwind) throws Exception {
        message = chatMessageService.find(message);
        if (message == null || message.getSummary() == null) {
            return message;
        }
        agentRunService.checkNotLocked(message.getParentScript());
        Summary summary = find(message.getSummary());
        Summary restored = null;
        if (unwind && summary != null && summary.getSummaryType() == SummaryType.META_SUMMARY
                && StringUtils.isNotBlank(summary.getReplacedSummary())) {
            restored = new Summary();
            restored.setExtendedContent(summary.getReplacedSummary().getBytes(StandardCharsets.UTF_8));
            extendableListener.deserialize(restored);
        }

        message.setSummary(null);
        message = chatMessageService.save(message);
        if (summary == null) {
            return message;
        }
        if (restored != null) {
            swapUuid(summary, restored);
            summary = save(summary);
            restored = save(restored);
            message.setSummary(restored);
            message = chatMessageService.save(message);
        }
        delete(summary, true);
        return message;
    }

    /**
     * Gives uuid of the summary that goes away to the one that takes its place (summaries point to each other by uuid).
     * The outgoing one gets a new uuid, it must be saved before the incoming one.
     */
    private static void swapUuid(Summary outgoing, Summary incoming) {
        incoming.setUuid(outgoing.getUuid());
        outgoing.setUuid(UUID.randomUUID().toString());
    }

    @Override
    @CommonTx
    public Summary updateSummaryText(Manuscript manuscript, Summary summary, String text) throws Exception {
        agentRunService.checkNotLocked(manuscript);
        summary = find(summary);
        summary.setSummary(text);
        InferenceService inferenceService = inferenceServices.forAI(aiService.find(manuscript.getAi()));
        summary.setSummaryTokens(inferenceService == null ? inferenceTokensFallback(text) : inferenceService.countTokens(text));
        return save(summary);
    }

    @Override
    @CommonTxReadOnly
    public String exportSummaries(Manuscript manuscript) throws Exception {
        List<SummaryTransfer.Item> items = new ArrayList<>();
        for (SummaryNode node : collectTree(manuscript)) {
            items.add(new SummaryTransfer.Item(node.getMessage().getUuid(), node.getOrder(),
                    node.getSummary().getSummaryType() == SummaryType.META_SUMMARY, node.getSummary().getSummary()));
        }
        return SummaryTransfer.write(items);
    }

    @Override
    @CommonTxReadOnly
    public List<ImportEntry> analyzeImport(Manuscript manuscript, String text, boolean byPosition) throws Exception {
        List<SummaryTransfer.Entry> entries = SummaryTransfer.read(text);
        List<SummaryNode> nodes = collectTree(manuscript);
        Map<String, SummaryNode> byPart = new HashMap<>();
        Map<Integer, SummaryNode> byOrder = new HashMap<>();
        for (SummaryNode node : nodes) {
            byPart.put(node.getMessage().getUuid(), node);
            byOrder.put(node.getOrder(), node);
        }

        // by part first, so that a position never takes the summary an entry names by its part
        Set<SummaryNode> taken = Collections.newSetFromMap(new IdentityHashMap<>());
        Map<SummaryTransfer.Entry, SummaryNode> targets = new IdentityHashMap<>();
        for (SummaryTransfer.Entry entry : entries) {
            SummaryNode node = entry.part() == null ? null : byPart.get(entry.part());
            if (node != null && taken.add(node)) {
                targets.put(entry, node);
            }
        }
        Set<SummaryTransfer.Entry> positional = Collections.newSetFromMap(new IdentityHashMap<>());
        if (byPosition) {
            for (SummaryTransfer.Entry entry : entries) {
                if (targets.containsKey(entry) || entry.part() != null && byPart.containsKey(entry.part())) {
                    continue;
                }
                SummaryNode node = byOrder.get(entry.order());
                if (node != null && taken.add(node)) {
                    targets.put(entry, node);
                    positional.add(entry);
                }
            }
        }

        List<ImportEntry> result = new ArrayList<>();
        for (SummaryTransfer.Entry entry : entries) {
            SummaryNode node = targets.get(entry);
            ImportStatus status;
            if (node == null) {
                status = ImportStatus.NOT_FOUND;
            } else if (StringUtils.isBlank(entry.text())) {
                status = ImportStatus.EMPTY;
            } else if (entry.text().equals(SummaryTransfer.normalize(StringUtils.defaultString(node.getSummary().getSummary())))) {
                status = ImportStatus.UNCHANGED;
            } else {
                status = positional.contains(entry) ? ImportStatus.CHANGED_BY_POSITION : ImportStatus.CHANGED;
            }
            result.add(new ImportEntry(entry.part(), entry.order(), entry.text(), status, node));
        }
        return result;
    }

    @Override
    @CommonTx
    public int applyImport(Manuscript manuscript, List<ImportEntry> entries) throws Exception {
        agentRunService.checkNotLocked(manuscript);
        int changed = 0;
        for (ImportEntry entry : entries) {
            if (entry.status().isChange()) {
                self.updateSummaryText(manuscript, entry.target().getSummary(), entry.text());
                changed++;
            }
        }
        return changed;
    }

    @Override
    @CommonTx
    public List<SummaryBlock> revalidate(Manuscript manuscript, List<ChatMessage> newestFirst, ChatMessage only) throws Exception {
        agentRunService.checkNotLocked(manuscript);
        List<SummaryBlock> revalidated = new ArrayList<>();
        for (SummaryBlock block : collectBlocks(newestFirst)) {
            if (block.isValid() || only != null && !block.head().getId().equals(only.getId())) {
                continue;
            }
            Summary summary = find(block.summary());
            summary.setSummaryMessageHash(block.hash());
            save(summary);
            revalidated.add(block);
        }
        Collections.reverse(revalidated);
        return revalidated;
    }

    @Override
    @CommonTx
    public List<SummaryBlock> revalidateActiveBranch(Manuscript manuscript, ChatMessage only) throws Exception {
        if (manuscript == null || manuscript.getActiveLeaf() == null) {
            return List.of();
        }
        return revalidate(manuscript, chatMessageService.getBranchFromLeaf(manuscript.getActiveLeaf()).reversed(), only);
    }

    @Override
    @CommonTx
    public void revalidate(Manuscript manuscript, Collection<SummaryBlock> blocks) throws Exception {
        agentRunService.checkNotLocked(manuscript);
        for (SummaryBlock block : blocks) {
            Summary summary = find(block.summary());
            summary.setSummaryMessageHash(block.hash());
            save(summary);
        }
    }

    private static long inferenceTokensFallback(String text) {
        return StringUtils.length(text) / 4;
    }

    @Override
    @CommonTxReadOnly
    public List<SummaryNode> collectTree(List<ChatMessage> newestFirst) throws Exception {
        List<SummaryNode> nodes = new ArrayList<>();
        for (SummaryBlock block : collectBlocks(newestFirst)) {
            nodes.add(createNode(newestFirst, newestFirst.indexOf(block.head()), block.summary(), false, block.isValid()));
        }
        return nodes.reversed();
    }

    @Override
    @CommonTxReadOnly
    public List<SummaryNode> collectTree(Manuscript manuscript) throws Exception {
        if (manuscript == null || manuscript.getActiveLeaf() == null) {
            return new ArrayList<>();
        }
        return collectTree(chatMessageService.getBranchFromLeaf(manuscript.getActiveLeaf()).reversed());
    }

    private SummaryNode createNode(List<ChatMessage> newestFirst, int index, Summary summary, boolean replaced, boolean valid) throws Exception {
        List<SummaryNode> children = summary.getSummaryType() == SummaryType.META_SUMMARY
                ? createChildren(newestFirst, index, summary) : List.of();
        return new SummaryNode(newestFirst.get(index), newestFirst.size() - index, summary, replaced, valid, children);
    }

    /**
     * Same walk as {@link #collectBlocks}, from the part of the meta summary to the summary it points to.
     */
    private List<SummaryNode> createChildren(List<ChatMessage> newestFirst, int index, Summary meta) throws Exception {
        List<SummaryNode> children = new ArrayList<>();
        boolean ignoring = false;
        String nextUuid = null;

        if (StringUtils.isNotBlank(meta.getReplacedSummary())) {
            Summary replaced = new Summary();
            replaced.setExtendedContent(meta.getReplacedSummary().getBytes(StandardCharsets.UTF_8));
            extendableListener.deserialize(replaced);
            children.add(createNode(newestFirst, index, replaced, true, true));
            ignoring = replaced.getSummaryType() == SummaryType.META_SUMMARY;
            nextUuid = replaced.getNextSummaryUuid();
        }

        for (int i = index + 1; i < newestFirst.size(); i++) {
            ChatMessage message = newestFirst.get(i);
            Summary summary = message.getSummary() == null ? null : find(message.getSummary());
            if (summary == null) {
                continue;
            }
            if (meta.getNextSummaryUuid() != null && Objects.equals(summary.getUuid(), meta.getNextSummaryUuid())) {
                break;
            }
            if (!ignoring || Objects.equals(summary.getUuid(), nextUuid)) {
                children.add(createNode(newestFirst, i, summary, false, true));
                ignoring = summary.getSummaryType() == SummaryType.META_SUMMARY;
                nextUuid = summary.getNextSummaryUuid();
            }
        }
        return children.reversed();
    }

    @Override
    @CommonTxReadOnly
    public List<SummaryBlock> collectBlocks(List<ChatMessage> newestFirst) throws Exception {
        return walkBlocks(newestFirst.iterator(), BlockTexts.CURRENT, false);
    }

    @Override
    @CommonTxReadOnly
    public List<SummaryBlock> collectBlocks(List<ChatMessage> newestFirst, BlockTexts texts) throws Exception {
        return walkBlocks(newestFirst.iterator(), texts, false);
    }

    @Override
    @CommonTxReadOnly
    public SummaryBlock collectFirstBlock(Iterator<ChatMessage> newestFirst, BlockTexts texts) throws Exception {
        List<SummaryBlock> blocks = walkBlocks(newestFirst, texts, true);
        return blocks.isEmpty() ? null : blocks.getFirst();
    }

    /**
     * @param firstOnly stop at the end of the first block, the messages after it are not read
     */
    private List<SummaryBlock> walkBlocks(Iterator<ChatMessage> newestFirst, BlockTexts texts, boolean firstOnly) throws Exception {
        List<SummaryBlock> blocks = new ArrayList<>();
        MessageDigest digest = null;
        ChatMessage head = null;
        Summary headSummary = null;
        // meta summary stands in for the summaries until the one with this uuid (none: until the root)
        boolean ignoring = false;
        String nextUuid = null;

        while (newestFirst.hasNext()) {
            ChatMessage message = newestFirst.next();
            Summary summary = message.getSummary() == null ? null : find(message.getSummary());
            if (summary != null && (!ignoring || Objects.equals(summary.getUuid(), nextUuid))) {
                if (head != null) {
                    blocks.add(new SummaryBlock(head, headSummary, HexFormat.of().formatHex(digest.digest())));
                    if (firstOnly) {
                        return blocks;
                    }
                }
                head = message;
                headSummary = summary;
                digest = MessageDigest.getInstance("SHA512");
                ignoring = summary.getSummaryType() == SummaryType.META_SUMMARY;
                nextUuid = summary.getNextSummaryUuid();
                // summary of the head is what is being checked
                updateHash(digest, message, null, texts);
            } else if (head != null) {
                updateHash(digest, message, summary, texts);
            } else if (firstOnly) {
                // the branch has to start with the message of the summary
                return blocks;
            }
        }
        if (head != null) {
            blocks.add(new SummaryBlock(head, headSummary, HexFormat.of().formatHex(digest.digest())));
        }
        return blocks;
    }

    /**
     * What a summary block hash is made of: the story text and, for the summaries a meta summary stands in for, their
     * text. Head of the block puts in no summary, that is the one being checked.
     */
    private static void updateHash(MessageDigest digest, ChatMessage message, Summary summary, BlockTexts texts) {
        digest.update(StringUtils.defaultString(texts.response(message)).getBytes(StandardCharsets.UTF_8));
        if (summary != null) {
            digest.update(StringUtils.defaultString(texts.summary(summary)).getBytes(StandardCharsets.UTF_8));
        }
    }

    private List<LLMChatMessage> createSummaryPayload(Manuscript manuscript, ChatMessage from, AI ai, Protocol protocol, InferenceService inferenceService, Summary newSummary) throws Exception {
        List<ChatMessage> tree = chatMessageService.getBranchFromLeaf(from);
        tree = tree.reversed();

        List<ChatMessage> messagesToSummarize = new ArrayList<>();
        for (ChatMessage chatMessage : tree) {
            if (chatMessage.getSummary() != null) {
                break;
            }
            messagesToSummarize.add(chatMessage);
        }

        SummaryPayload built = buildSummaryPayload(manuscript, from, tree, messagesToSummarize, ai, protocol, inferenceService);
        if (built == null) {
            return null;
        }
        newSummary.setSummaryMessageHash(built.hash());
        return built.payload();
    }

    /**
     * The request that summarizes the parts, and the hash of their texts.
     *
     * @param tree              the branch from {@code from} to the root, newest first
     * @param messagesToSummarize the parts the summary covers, newest first
     * @return null when there is nothing to summarize
     */
    private SummaryPayload buildSummaryPayload(Manuscript manuscript, ChatMessage from, List<ChatMessage> tree,
                                               List<ChatMessage> messagesToSummarize, AI ai, Protocol protocol,
                                               InferenceService inferenceService) throws Exception {
        String systemPrompt = manuscriptService.getSummaryPrompt(manuscript);

        // room for the response is reserved, the prompt gets the rest of the context
        int maxTokens = TokenLimits.promptTokens(ai, protocol);
        SummaryTemplateData template = new SummaryTemplateData();
        StoryTemplateContext templateContext = createTemplateContext(manuscript, partTextRegistry, from, ai, protocol, tree);
        // estimation render must not change variables or the real render would apply them twice
        template.setTemplateContext(templateContext.fork());

        // the jailbreak goes first, before everything else in the prompt
        String jailbreak = Boolean.TRUE.equals(ai.getNeedsJailbreak()) && StringUtils.isNotBlank(ai.getJailbreak())
                ? ai.getJailbreak() + "\n\n" : "";

        // the lore as the lorebooks are now; the lore the part was written with only when the book has no lorebook
        String lore = loreActivationService.currentBackgroundLore(manuscript, from, ai);
        template.setBackgroundLore(StringUtils.defaultString(lore != null ? lore : messagePromptService.getBackgroundLore(from)));

        String prompt = jailbreak + templateService.processTemplate(systemPrompt, "summaryPrompt", template);
        long tokens = inferenceService.countTokens(prompt);

        if (tokens > maxTokens) {
            throw new SummaryContextInsufficient(tokens, maxTokens);
        }

        if (messagesToSummarize.isEmpty()) {
            // should not happen
            return null;
        }

        tokens += messagesToSummarize.stream().map(ChatMessage::getTokenCount).reduce(0L, (a, b) -> a + b + 1);
        if (tokens > maxTokens) {
            throw new SummaryContextInsufficient(tokens, maxTokens);
        }

        MessageDigest digest = MessageDigest.getInstance("SHA512");
        messagesToSummarize.stream().map(ChatMessage::getResponse).map(s -> s.getBytes(StandardCharsets.UTF_8)).forEach(digest::update);
        String hash = HexFormat.of().formatHex(digest.digest());
        // the summarizer reads the story as a model reads it; the hash above is made of the story as it is stored
        template.setText(String.join("\n\n", partTextRegistry.forModel(messagesToSummarize.reversed())));
        template.setTemplateContext(templateContext);
        String fullPrompt = jailbreak + templateService.processTemplate(systemPrompt, "summaryPrompt", template);
        tokens = inferenceService.countTokens(fullPrompt);

        if (tokens > maxTokens) {
            throw new SummaryContextInsufficient(tokens, maxTokens);
        }

        return new SummaryPayload(List.of(LLMChatMessage.of(LLMRole.SYSTEM, fullPrompt)), hash);
    }

    private record SummaryPayload(List<LLMChatMessage> payload, String hash) {
    }

    private List<LLMChatMessage> createMetaSummaryPayload(Manuscript manuscript, ChatMessage from, ChatMessage to, AI ai, Protocol protocol, InferenceService inferenceService, Summary newSummary) throws Exception {
        if (from.getSummary() == null || to.getSummary() == null) {
            return null;
        }

        List<ChatMessage> tree = chatMessageService.getBranchFromLeaf(from).reversed();
        int toIndex = indexOf(tree, to);
        if (toIndex <= 0) {
            // not on the branch of from, or from itself
            return null;
        }

        // the blocks the story uses are merged, the summaries inside of them are not the story summaries anymore
        List<SummaryBlock> blocks = collectBlocks(tree);
        List<SummaryBlock> merged = new ArrayList<>();
        SummaryBlock next = null;
        for (SummaryBlock block : blocks) {
            if (indexOf(tree, block.head()) <= toIndex) {
                merged.add(block);
            } else {
                next = block;
                break;
            }
        }
        if (merged.size() < 2) {
            return null;
        }

        newSummary.setSummaryType(SummaryType.META_SUMMARY);
        newSummary.setNextSummaryUuid(next == null ? null : next.summary().getUuid());

        MessageDigest digest = MessageDigest.getInstance("SHA512");
        int end = next == null ? tree.size() : indexOf(tree, next.head());
        for (int i = 0; i < end; i++) {
            ChatMessage message = tree.get(i);
            updateHash(digest, message, i == 0 || message.getSummary() == null ? null : find(message.getSummary()), BlockTexts.CURRENT);
        }
        newSummary.setSummaryMessageHash(HexFormat.of().formatHex(digest.digest()));

        List<String> texts = merged.reversed().stream()
                .map(block -> StringUtils.defaultString(block.summary().getSummary()))
                .collect(Collectors.toList());

        return buildMetaPayload(manuscript, from, tree, texts, ai, protocol, inferenceService);
    }

    /**
     * The request that merges the texts (the oldest first) into a meta summary.
     *
     * @param tree the branch from {@code from} to the root, newest first
     */
    private List<LLMChatMessage> buildMetaPayload(Manuscript manuscript, ChatMessage from, List<ChatMessage> tree, List<String> texts,
                                                  AI ai, Protocol protocol, InferenceService inferenceService) throws Exception {
        String systemPrompt = manuscriptService.getMetaSummaryPrompt(manuscript);
        // room for the response is reserved, the prompt gets the rest of the context
        int maxTokens = TokenLimits.promptTokens(ai, protocol);
        MetaSummaryTemplateData template = new MetaSummaryTemplateData();
        StoryTemplateContext templateContext = createTemplateContext(manuscript, partTextRegistry, from, ai, protocol, tree);
        // estimation render must not change variables or the real render would apply them twice
        template.setTemplateContext(templateContext.fork());

        // the jailbreak goes first, before everything else in the prompt
        String jailbreak = Boolean.TRUE.equals(ai.getNeedsJailbreak()) && StringUtils.isNotBlank(ai.getJailbreak())
                ? ai.getJailbreak() + "\n\n" : "";

        // the lore as the lorebooks are now; the lore the part was written with only when the book has no lorebook
        String lore = loreActivationService.currentBackgroundLore(manuscript, from, ai);
        template.setBackgroundLore(StringUtils.defaultString(lore != null ? lore : messagePromptService.getBackgroundLore(from)));
        template.setSummaryBlocks("");

        long summaryTokens = 0;
        for (String text : texts) {
            summaryTokens += inferenceService.countTokens(text);
        }

        String prompt = jailbreak + templateService.processTemplate(systemPrompt, "metaSummaryPrompt", template);
        long tokens = inferenceService.countTokens(prompt);
        if (tokens > maxTokens) {
            throw new SummaryContextInsufficient(tokens, maxTokens);
        }

        tokens += summaryTokens + texts.size();
        if (tokens > maxTokens) {
            throw new SummaryContextInsufficient(tokens, maxTokens);
        }

        template.setSummaryBlocks(String.join("\n\n", texts));
        template.setTemplateContext(templateContext);
        String fullPrompt = jailbreak + templateService.processTemplate(systemPrompt, "metaSummaryPrompt", template);
        tokens = inferenceService.countTokens(fullPrompt);
        if (tokens > maxTokens) {
            throw new SummaryContextInsufficient(tokens, maxTokens);
        }

        return List.of(LLMChatMessage.of(LLMRole.SYSTEM, fullPrompt));
    }

    private static int indexOf(List<ChatMessage> messages, ChatMessage message) {
        for (int i = 0; i < messages.size(); i++) {
            if (Objects.equals(messages.get(i).getId(), message.getId())) {
                return i;
            }
        }
        return -1;
    }


    /**
     * Context for macros in the summary prompt. Variables are loaded from the summarized branch, but changes are not
     * persisted - summaries are side jobs, not story continuations.
     *
     * @param newestFirst branch from {@code from} back to the root
     */
    static StoryTemplateContext createTemplateContext(Manuscript manuscript, PartTextRegistry texts, ChatMessage from, AI ai, Protocol protocol,
                                                 List<ChatMessage> newestFirst) {
        StoryTemplateContext context = new StoryTemplateContext();
        context.setPovCharacter(from.getPovCharacter());
        context.setPresentCharacters(from.getPresentCharacters());
        context.setSceneSetting(from.getSceneSetting());
        context.setInstructions(from.getInstructions());
        context.setLastInstructions(from.getInstructions());
        context.setLastMessageTime(from.getRequest());
        context.setManuscriptName(manuscript.getName());
        context.setManuscript(manuscript);
        context.setManuscriptDescription(manuscript.getDescription());
        context.setPickSeed(String.valueOf(manuscript.getId()));
        context.setModelName(ai.getName());
        int contextTokens = TokenLimits.contextTokens(ai, protocol);
        if (contextTokens > 0) {
            context.setMaxContextTokens(contextTokens);
        }
        int responseTokens = TokenLimits.responseTokens(ai, protocol);
        if (responseTokens > 0) {
            context.setMaxResponseTokens(responseTokens);
        }
        context.setGenerationType("quiet");
        context.setMessages(texts.forModel(newestFirst.reversed()).stream()
                .filter(StringUtils::isNotBlank)
                .collect(Collectors.toCollection(ArrayList::new)));
        context.getVariables().loadFrom(TemplateVariables.Scope.LOCAL, from.getAttributes());
        context.getVariables().loadFrom(TemplateVariables.Scope.GLOBAL, manuscript.getAttributes());
        return context;
    }

    public static class SummaryContextInsufficient extends Exception {
        private final long contextRequired;
        private final long contextMax;

        public SummaryContextInsufficient(long contextRequired, long contextMax) {
            this.contextRequired = contextRequired;
            this.contextMax = contextMax;
        }

        public long getContextRequired() {
            return contextRequired;
        }

        public long getContextMax() {
            return contextMax;
        }
    }
}

