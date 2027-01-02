package com.github.enerccio.marginalia.domain.service.impl;

import com.github.enerccio.llm.commons.bound.ThreadCopyRequestAttributes;
import com.github.enerccio.llm.commons.bound.ThreadCopyRequestAttributes.InRequestScope;
import com.github.enerccio.llm.commons.domain.service.CancellationToken;
import com.github.enerccio.llm.commons.domain.service.SettingService;
import com.github.enerccio.llm.commons.domain.service.run.Runs;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.marginalia.domain.components.SummaryPlanner;
import com.github.enerccio.marginalia.domain.components.TurnInput;
import com.github.enerccio.marginalia.domain.model.PlannedScene;
import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.GenerationListener;
import com.github.enerccio.marginalia.domain.service.GenerationView;
import com.github.enerccio.marginalia.domain.service.ManuscriptService;
import com.github.enerccio.marginalia.domain.service.PlannerRunService;
import com.github.enerccio.marginalia.domain.service.PlannerService;
import com.github.enerccio.marginalia.domain.service.StoryGenerationService;
import com.github.enerccio.marginalia.domain.service.SummaryService;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationOptions;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationRequest;
import com.github.enerccio.marginalia.loc.M_L;
import com.vaadin.flow.component.UI;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.request.RequestAttributes;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Consumer;

public class PlannerRunServiceImpl implements PlannerRunService {

    private static final Logger log = LoggerFactory.getLogger(PlannerRunServiceImpl.class);

    @Autowired
    private Localization loc;

    @Autowired
    private ManuscriptService manuscriptService;

    @Autowired
    private PlannerService plannerService;

    @Autowired
    private StoryGenerationService storyGenerationService;

    @Autowired
    private SummaryService summaryService;

    @Autowired
    private SettingService settingService;

    /** The runs of the books, by the id of the book. */
    private final Map<Long, Runs.Run> running = new ConcurrentHashMap<>();

    @Override
    public Runs.Run start(Manuscript book, Options options, Display display) throws Exception {
        Objects.requireNonNull(options, "options");
        Display shownIn = display != null ? display : new Display() {
        };
        Manuscript stored = checked(book);
        List<String> scenes = plannerService.list(stored).stream().filter(scene -> !scene.isDone()).limit(options.scenes())
                .map(PlannedScene::getUuid).toList();
        if (scenes.isEmpty()) {
            throw new IllegalStateException(loc.getValue(M_L.MSG_PLANNER_RUN_NOTHING));
        }
        RequestAttributes attributes = ThreadCopyRequestAttributes.create();
        if (attributes == null) {
            throw new IllegalStateException("Called without a request context");
        }
        Job job = new Job(stored, scenes, options, shownIn, attributes);
        synchronized (running) {
            Runs.Run before = running.get(stored.getId());
            if (before != null && !before.isEnded()) {
                throw new IllegalStateException(loc.getValue(M_L.MSG_PLANNER_RUN_BUSY));
            }
            Runs.Builder builder = Runs.run(SOURCE, job::label).container(stored).quiet().onStop(job::stop)
                    .pausable(() -> AfterPartPhase.pauseTimeout(settingService));
            if (shownIn.page() != null) {
                builder.page(shownIn.page());
            }
            job.run = builder.start();
            running.put(stored.getId(), job.run);
        }
        Thread.ofVirtual().name("planner-run").start(job::work);
        return job.run;
    }

    @Override
    public void checkCanStart(Manuscript book) throws Exception {
        checked(book);
    }

    /** The book as stored, when a run of it may start. */
    private Manuscript checked(Manuscript book) throws Exception {
        Manuscript stored = manuscriptService.find(book);
        if (stored == null) {
            throw new IllegalArgumentException("No such book");
        }
        if (stored.getAi() == null) {
            throw new IllegalStateException(loc.getValue(M_L.ERROR_PLANNER_RUN_NO_MODEL));
        }
        if (isRunning(stored)) {
            throw new IllegalStateException(loc.getValue(M_L.MSG_PLANNER_RUN_BUSY));
        }
        List<String> waiting = storyGenerationService.afterPartStepsWaitingForAuthor(stored);
        if (!waiting.isEmpty()) {
            throw new IllegalStateException(String.format(loc.getValue(M_L.MSG_PLANNER_RUN_WAITS_FOR_AUTHOR), String.join(", ", waiting)));
        }
        return stored;
    }

    @Override
    public boolean isRunning(Manuscript book) {
        Runs.Run run = book == null || book.getId() == null ? null : running.get(book.getId());
        return run != null && !run.isEnded();
    }

    /** The tokens of a part as the summaries count them. */
    private static long tokens(ChatMessage part) {
        return part.getTokenCount() + 1;
    }

    /**
     * Where the summaries end: the last part of the parts without a summary after which at least {@code keep} tokens stay, null when
     * the parts do not reach {@code over} tokens or nothing would be left to summarize.
     *
     * @param parts the parts without a summary, the oldest first
     */
    public static ChatMessage summarizeTo(List<ChatMessage> parts, long over, long keep) {
        long total = parts.stream().mapToLong(PlannerRunServiceImpl::tokens).sum();
        if (total <= over) {
            return null;
        }
        int firstKept = parts.size();
        long kept = 0;
        while (firstKept > 0 && kept < keep) {
            firstKept--;
            kept += tokens(parts.get(firstKept));
        }
        return firstKept > 0 ? parts.get(firstKept - 1) : null;
    }

    /** The run was stopped (its Stop, the Stop of what it waited for, a closed page). */
    private static final class Stopped extends Exception {
        private Stopped() {
            super("Stopped");
        }
    }

    /**
     * One run: the scenes, one after another, on a thread of its own bound to the run (so that the sweeper sees it work and the
     * requests of the summaries report to it).
     */
    private final class Job {
        private final Manuscript book;
        private final List<String> scenes;
        private final Options options;
        private final Display display;
        private final RequestAttributes attributes;
        private Runs.Run run;
        private volatile boolean stopped;
        private volatile CancellationToken generation;
        private volatile CancellationToken summaries;
        private volatile Long partId;
        private volatile int position;
        private volatile String title = "";
        private volatile boolean summarizing;
        private volatile String lastWarning;
        private int written;

        private Job(Manuscript book, List<String> scenes, Options options, Display display, RequestAttributes attributes) {
            this.book = book;
            this.scenes = scenes;
            this.options = options;
            this.display = display;
            this.attributes = attributes;
        }

        private String label() {
            return summarizing ? String.format(loc.getValue(M_L.MSG_PLANNER_RUN_SUMMARIES), position, scenes.size())
                    : String.format(loc.getValue(M_L.MSG_PLANNER_RUN), position, scenes.size(), title);
        }

        private void work() {
            Runs.Outcome outcome = Runs.Outcome.FINISHED;
            String message;
            String failure = null;
            try (InRequestScope _ = new InRequestScope(attributes); Runs.Binding _ = run.bind()) {
                for (String uuid : scenes) {
                    hold();
                    if (stopped) {
                        throw new Stopped();
                    }
                    position++;
                    PlannedScene scene = plannerService.list(book).stream().filter(each -> each.getUuid().equals(uuid)).findFirst()
                            .orElse(null);
                    if (scene == null || scene.isDone()) {
                        // deleted or written by hand meanwhile
                        continue;
                    }
                    title = StringUtils.defaultString(scene.getTitle());
                    run.relabel();
                    write(scene);
                    written++;
                    plannerService.setDone(book, uuid, true);
                    tellWritten();
                    if (options.summarize()) {
                        hold();
                        summarizing = true;
                        run.relabel();
                        summarize();
                        summarizing = false;
                    }
                }
                if (stopped) {
                    throw new Stopped();
                }
            } catch (Stopped e) {
                outcome = Runs.Outcome.STOPPED;
            } catch (Throwable e) {
                if (stopped) {
                    outcome = Runs.Outcome.STOPPED;
                } else {
                    log.warn("Writing the planned scenes of {} failed: {}", book.getId(), e.getMessage(), e);
                    outcome = Runs.Outcome.FAILED;
                    failure = StringUtils.defaultIfBlank(e.getMessage(), e.getClass().getSimpleName());
                }
            }
            message = switch (outcome) {
                case FINISHED -> String.format(loc.getValue(M_L.MSG_PLANNER_RUN_FINISHED), written);
                case STOPPED -> String.format(loc.getValue(M_L.MSG_PLANNER_RUN_STOPPED), written, scenes.size());
                case FAILED -> String.format(loc.getValue(M_L.MSG_PLANNER_RUN_FAILED), title, failure, written, scenes.size());
            };
            running.remove(book.getId(), run);
            run.end(outcome);
            try {
                display.ended(outcome, message);
            } catch (RuntimeException e) {
                log.debug("The end of the planned scenes could not be shown: {}", e.getMessage(), e);
            }
        }

        /** The pause before the next step (a scene, the summaries): while the run is paused it waits. */
        private void hold() throws Stopped {
            try {
                run.awaitResume();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new Stopped();
            }
            if (stopped) {
                throw new Stopped();
            }
        }

        private void tellWritten() {
            try {
                display.sceneWritten();
            } catch (RuntimeException e) {
                log.debug("The page could not show the written scene: {}", e.getMessage(), e);
            }
        }

        /** Generates the scene and waits until what follows its part is over. */
        private void write(PlannedScene scene) throws Exception {
            Manuscript fresh = manuscriptService.find(book);
            TurnInput input = new TurnInput(StringUtils.defaultString(scene.getSceneSetting()),
                    StringUtils.defaultString(scene.getPovCharacter()), StringUtils.defaultString(scene.getPresentCharacters()),
                    StringUtils.defaultString(scene.getInstructions()), scene.getNarrativePov());
            GenerationRequest request = GenerationRequest.newMessage();
            GenerationView view = display.view();
            GenerationListener shown = view == null ? null : view.show(fresh, request);
            // a pause of this run holds what follows the part too: the user may look at the scene before its redraft
            GenerationOptions generationOptions = GenerationOptions.defaults().withContext(attributes).withPausedWith(run);
            Object page = shown != null ? view.getPage() : display.page();
            if (page != null) {
                generationOptions = generationOptions.withPage(page);
            }
            CompletableFuture<ChatMessage> done = new CompletableFuture<>();
            CompletableFuture<Runs.Outcome> after = new CompletableFuture<>();
            partId = null;
            try {
                generation = storyGenerationService.generateNextTurn(fresh, input, request, listener(shown, done, after), generationOptions);
            } catch (RuntimeException e) {
                if (shown != null) {
                    // refused: the story lets go of the window again
                    shown.onCancelled(null);
                }
                throw e;
            }
            if (stopped) {
                generation.cancel();
            }
            ChatMessage part = await(done);
            if (part == null) {
                throw new IllegalStateException(loc.getValue(M_L.ERROR_COMMAND_GENERATION_CANCELLED));
            }
            partId = part.getId();
            Runs.Outcome outcome = await(after);
            if (outcome == Runs.Outcome.STOPPED) {
                throw new Stopped();
            }
            if (outcome != Runs.Outcome.FINISHED) {
                throw new IllegalStateException(StringUtils.defaultIfBlank(lastWarning, loc.getValue(M_L.MSG_PLANNER_RUN_AFTER_PART_FAILED)));
            }
        }

        /** Summarizes the book when its text without a summary is over the limit, keeping the newest parts as they are. */
        private void summarize() throws Exception {
            Manuscript fresh = manuscriptService.find(book);
            ChatMessage to = summarizeTo(summaryService.unsummarizedParts(fresh), options.summarizeOver(), options.keepUnsummarized());
            if (to == null) {
                return;
            }
            int target = (int) Math.min(Integer.MAX_VALUE, Math.max(1, options.summarizeOver() - options.keepUnsummarized()));
            List<ChatMessage> cuts = summaryService.planSummaries(fresh, new SummaryPlanner.Options(SummaryPlanner.Mode.TOKENS, target, 0, true), to);
            if (cuts.isEmpty()) {
                return;
            }
            CompletableFuture<Integer> done = new CompletableFuture<>();
            summaries = summaryService.createSummaries(fresh, cuts, new SummaryService.BatchCallback() {
                @Override
                public void onStep(int number, int total, ChatMessage part) {
                }

                @Override
                public void onSummaryProgress(String reasoning, String summary) {
                }

                @Override
                public void onFinished(int count) {
                    done.complete(count);
                }

                @Override
                public void onTerminated(int count) {
                    done.cancel(false);
                }

                @Override
                public void onError(Throwable throwable, int count) {
                    done.completeExceptionally(throwable);
                }
            });
            if (summaries == null) {
                throw new IllegalStateException(loc.getValue(M_L.ERROR_COMMAND_SUMMARY_NOT_POSSIBLE));
            }
            if (stopped) {
                summaries.cancel();
            }
            await(done);
            summaries = null;
        }

        /**
         * Waits for the work in hand; while it waits after a Stop, what follows the part is stopped too (its run may start only after
         * the Stop).
         */
        private <T> T await(CompletableFuture<T> future) throws Exception {
            while (true) {
                try {
                    return future.get(1, TimeUnit.SECONDS);
                } catch (TimeoutException e) {
                    run.touch();
                    if (stopped) {
                        stopAfterPart();
                    }
                } catch (CancellationException e) {
                    throw new Stopped();
                } catch (ExecutionException e) {
                    if (e.getCause() instanceof CancellationException) {
                        throw new Stopped();
                    }
                    throw e.getCause() instanceof Exception cause ? cause : e;
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new Stopped();
                }
            }
        }

        private void stop() {
            stopped = true;
            CancellationToken token = generation;
            if (token != null) {
                token.cancel();
            }
            token = summaries;
            if (token != null) {
                token.cancel();
            }
            stopAfterPart();
        }

        /** Stops what follows the part in hand. */
        private void stopAfterPart() {
            Long part = partId;
            if (part == null) {
                return;
            }
            for (Runs.Run each : Runs.ofContainer(book.getId())) {
                if (Runs.AFTER_PART.equals(each.getSource()) && !each.isEnded() && !each.isStopping() && each.getHolds().stream()
                        .anyMatch(hold -> hold.type() == ChatMessage.class && part.equals(hold.id()))) {
                    each.stop();
                }
            }
        }

        /** Tells the story that shows the generation everything, and the run when the part is written and what follows it is over. */
        private GenerationListener listener(GenerationListener shown, CompletableFuture<ChatMessage> done,
                                            CompletableFuture<Runs.Outcome> after) {
            return new GenerationListener() {
                @Override
                public void onNodeCreated(ChatMessage message) {
                    if (shown != null) {
                        shown.onNodeCreated(message);
                    }
                }

                @Override
                public void onReasoningChunk(String chunk, ChatMessage message) {
                    if (shown != null) {
                        shown.onReasoningChunk(chunk, message);
                    }
                }

                @Override
                public void onResponseChunk(String chunk, ChatMessage message) {
                    if (shown != null) {
                        shown.onResponseChunk(chunk, message);
                    }
                }

                @Override
                public void onMetricsUpdated(ChatMessage message) {
                    if (shown != null) {
                        shown.onMetricsUpdated(message);
                    }
                }

                @Override
                public void onComplete(ChatMessage message) {
                    if (shown != null) {
                        shown.onComplete(message);
                    }
                    done.complete(message);
                }

                @Override
                public void onCancelled(ChatMessage partialMessage) {
                    if (shown != null) {
                        shown.onCancelled(partialMessage);
                    }
                    done.cancel(false);
                }

                @Override
                public void onError(Throwable cause) {
                    // the run says what failed when it ends: the story only lets go of the window, in its cleanup
                    done.completeExceptionally(cause);
                }

                @Override
                public void onSimpleError(String error) {
                    done.completeExceptionally(new IllegalStateException(error));
                }

                @Override
                public void onInferenceError(String description) {
                    done.completeExceptionally(new IllegalStateException(description));
                }

                @Override
                public void onWarning(String warning) {
                    if (shown != null) {
                        shown.onWarning(warning);
                    }
                    lastWarning = warning;
                }

                @Override
                public void onWaitingForModel(int ahead) {
                    if (shown != null) {
                        shown.onWaitingForModel(ahead);
                    }
                }

                @Override
                public void askQuestion(String question, Runnable yes, Runnable no) {
                    if (shown != null) {
                        shown.askQuestion(question, yes, no);
                    } else {
                        // nobody to ask: the safe answer
                        no.run();
                    }
                }

                @Override
                public void onPartChanged(ChatMessage part) {
                    if (shown != null) {
                        shown.onPartChanged(part);
                    }
                }

                @Override
                public void onPartFinal(ChatMessage part) {
                    if (shown != null) {
                        shown.onPartFinal(part);
                    }
                }

                @Override
                public void onAfterPartEnded(ChatMessage part, Runs.Outcome outcome) {
                    if (shown != null) {
                        shown.onAfterPartEnded(part, outcome);
                    }
                    after.complete(outcome);
                }

                @Override
                public boolean accessUI(Consumer<UI> action) {
                    return shown != null ? shown.accessUI(action) : GenerationListener.super.accessUI(action);
                }
            };
        }
    }
}
