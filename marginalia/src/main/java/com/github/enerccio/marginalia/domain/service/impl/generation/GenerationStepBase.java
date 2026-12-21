package com.github.enerccio.marginalia.domain.service.impl.generation;

import com.github.enerccio.llm.commons.domain.components.TokenLimits;
import com.github.enerccio.marginalia.domain.components.TurnInput;
import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.model.impl.Summary;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.llm.commons.domain.model.impl.Resource;
import com.github.enerccio.llm.commons.domain.service.agent.ImageFiles;
import com.github.enerccio.llm.commons.domain.service.agent.VirtualPath;
import com.github.enerccio.llm.commons.domain.service.inference.LLMAttachment;
import com.github.enerccio.marginalia.domain.service.impl.generation.dto.LoreImage;
import com.github.enerccio.marginalia.domain.service.impl.generation.dto.PrePromptData;
import com.github.enerccio.llm.commons.domain.templates.TemplateContext;
import com.github.enerccio.llm.commons.domain.templates.TemplateVariables;
import com.github.enerccio.marginalia.extensions.PartTextRegistry;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.bound.ThreadCopyRequestAttributes.InRequestScope;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import com.github.enerccio.marginalia.domain.templates.StoryTemplateContext;

public abstract class GenerationStepBase implements GenerationStep {
    private static final Logger log = LoggerFactory.getLogger(GenerationStepBase.class);

    @Autowired
    protected Localization loc;

    @Autowired
    protected com.github.enerccio.marginalia.domain.service.ContentGate contentGate;

    @Autowired
    protected ManuscriptService manuscriptService;

    @Autowired
    protected ChatMessageService chatMessageService;

    @Autowired
    protected TemplateService templateService;

    @Autowired
    protected CommandService commandService;

    @Autowired
    protected CommandScopes commandScopes;

    @Autowired
    protected InferenceServices inferenceServices;

    @Autowired
    protected AIService aiService;

    @Autowired
    protected ProtocolService protocolService;

    @Autowired
    protected LorebookService lorebookService;

    @Autowired
    protected LorebookEntryService lorebookEntryService;

    @Autowired
    protected TagRelationService tagRelationService;

    @Autowired
    protected SummaryService summaryService;

    @Autowired
    protected AnnotationService annotationService;

    @Autowired
    protected MessagePromptService messagePromptService;

    @Autowired
    protected MessageRevisionService messageRevisionService;

    /** The text of a part as the model reads it (an extension may keep the story in another form than the model should read). */
    @Autowired
    protected PartTextRegistry partTextRegistry;

    @Autowired
    protected TokenizerService tokenizerService;

    @Autowired
    protected ResourceService resourceService;

    /**
     * The image of a lore entry as the model is sent it (read and {@link ImageFiles#prepare prepared}), the one the lorebook
     * step prepared when it is in {@link GenerationProperties#LORE_IMAGE_ATTACHMENTS}; null when it is not there or can't be
     * read (logged, the turn goes on without it).
     */
    @SuppressWarnings("unchecked")
    protected LLMAttachment loreImageAttachment(GenerationController controller, LoreImage image) {
        Map<String, LLMAttachment> prepared = (Map<String, LLMAttachment>) controller.getProperties().get(GenerationProperties.LORE_IMAGE_ATTACHMENTS);
        if (prepared != null && prepared.containsKey(image.resource())) {
            return prepared.get(image.resource());
        }
        try {
            Resource resource = resourceService.findImage(image.resource());
            if (resource == null) {
                log.warn("The image {} of the lore entry {} is not there", image.resource(), image.entryName());
                return null;
            }
            byte[] data = resourceService.getResourceData(resource);
            return ImageFiles.prepare(data, VirtualPath.parse("/lore/" + image.resource())).toAttachment(
                    StringUtils.defaultIfBlank(resource.getOriginalName(), image.resource()));
        } catch (Exception e) {
            log.warn("The image {} of the lore entry {} can't be sent", image.resource(), image.entryName(), e);
            return null;
        }
    }

    protected abstract void onStep(GenerationController controller) throws Exception;

    @Override
    public void step(GenerationController controller) throws Exception {
        try (InRequestScope _ = new InRequestScope(controller.getRequestAttributes())) {
            if (Thread.interrupted()) {
                controller.getUIListener().onSimpleError(loc.getValue(M_L.MSG_INTERRUPTED));
                controller.jumpTo(GenerationStepType.CLEANUP);
                return;
            }
            if (controller.getCancellationToken().isCancelled() && getType() != GenerationStepType.CLEANUP) {
                // cleanup reports the cancellation, with the part that is left (if any)
                controller.jumpTo(GenerationStepType.CLEANUP);
                return;
            }

            try {
                onStep(controller);
            } catch (Exception e) {
                log.error(e.getMessage());
                log.debug(e.getMessage(), e);
                controller.getUIListener().onError(e);
                controller.jumpTo(GenerationStepType.CLEANUP);
            }
        }
    }

    /**
     * Returns template context shared by all templates processed in this generation (user prompt, lorebook entries,
     * master template), creating it on first use. Must be called after {@link PrePromptData} is prepared.
     */
    protected StoryTemplateContext getTemplateContext(GenerationController controller) throws Exception {
        StoryTemplateContext context = (StoryTemplateContext) controller.getProperties().get(GenerationProperties.TEMPLATE_CONTEXT);
        if (context == null) {
            context = createTemplateContext(controller);
            controller.getProperties().put(GenerationProperties.TEMPLATE_CONTEXT, context);
        }
        return context;
    }

    private StoryTemplateContext createTemplateContext(GenerationController controller) throws Exception {
        Manuscript manuscript = controller.getManuscript();
        StoryTemplateContext context = new StoryTemplateContext();

        TurnInput input = controller.getInput();
        if (input != null) {
            context.setPovCharacter(input.povCharacter());
            context.setPresentCharacters(input.presentCharacters());
            context.setSceneSetting(input.sceneSetting());
            context.setInstructions(input.instructions());
        }

        PrePromptData data = controller.getPrePromptData();
        if (data != null) {
            context.setNarrativePov(data.getPov());
            context.setNarrativeTense(data.getTense());
            context.setStyle(data.getStyle());
        }

        context.setManuscriptName(manuscript.getName());
        context.setManuscript(manuscript);
        context.setManuscriptDescription(manuscript.getDescription());
        context.setPickSeed(String.valueOf(manuscript.getId()));

        AI ai = controller.getAi();
        if (ai != null) {
            context.setModelName(ai.getName());
            int limit = TokenLimits.contextTokens(ai, controller.getProtocol());
            // 0 means "not configured" - leave the macros empty instead of reporting nonsense
            if (limit > 0) {
                context.setMaxContextTokens(limit);
            }
            int responseTokens = TokenLimits.responseTokens(ai, controller.getProtocol());
            if (responseTokens > 0) {
                context.setMaxResponseTokens(responseTokens);
            }
        }

        context.setGenerationType(switch (controller.getRequest().getRequestType()) {
            case NEW_MESSAGE -> "normal";
            case REGENERATE -> "regenerate";
            case SWIPE -> "swipe";
        });

        // story so far, the same branch PrepareContentStep uses
        ChatMessage anchor = null;
        ChatMessage activeMessage = chatMessageService.find(manuscript.getActiveLeaf());
        if (activeMessage != null) {
            List<ChatMessage> branch = new ArrayList<>(chatMessageService.getBranchFromLeaf(activeMessage));
            if (!branch.isEmpty() && (controller.getRequest().getRequestType() == GenerationRequestType.REGENERATE
                    || controller.getRequest().getRequestType() == GenerationRequestType.SWIPE)) {
                branch.removeLast();
            }

            List<String> story = new ArrayList<>();
            List<String> readByModel = partTextRegistry.forModel(branch);
            for (String text : readByModel) {
                if (text != null && !text.isBlank()) {
                    story.add(text);
                }
            }
            context.setMessages(story);

            if (!branch.isEmpty()) {
                ChatMessage last = branch.getLast();
                anchor = last;
                context.setLastInstructions(last.getInstructions());
                context.setLastMessageTime(last.getRequest());
                // local variables follow the story branch
                context.getVariables().loadFrom(TemplateVariables.Scope.LOCAL, last.getAttributes());
            }

            // closest-summary::n: looked up when a template asks, the branch can have many summaries
            List<ChatMessage> summarized = List.copyOf(branch);
            context.setSummaryLookup(position -> {
                int seen = 0;
                for (ChatMessage message : summarized.reversed()) {
                    if (message.getSummary() == null) {
                        continue;
                    }
                    if (++seen == position) {
                        try {
                            Summary summary = summaryService.find(message.getSummary());
                            return summary == null ? "" : summary.getSummary();
                        } catch (Exception e) {
                            log.warn("Can't read the summary of a part for closest-summary: {}", e.getMessage(), e);
                            return "";
                        }
                    }
                }
                return "";
            });

            for (ChatMessage message : branch.reversed()) {
                if (message.getSummary() != null) {
                    Summary summary = summaryService.find(message.getSummary());
                    if (summary != null) {
                        context.setLatestSummary(summary.getSummary());
                    }
                    break;
                }
            }
        }

        context.getVariables().loadFrom(TemplateVariables.Scope.GLOBAL, manuscript.getAttributes());
        // current-message: the part a regenerate or a swipe replaces
        ChatMessage replaced = controller.getRequest().getNode();
        if (replaced != null) {
            ChatMessage stored = chatMessageService.find(replaced.getId());
            context.setCurrentMessage(partTextRegistry.forModel(stored != null ? stored : replaced));
        }
        // {{command::...}}: the answers are kept with the part this one continues from, a regenerate and a swipe ask again
        GenerationRequestType requestType = controller.getRequest().getRequestType();
        context.setCommandRunner(new CommandMacros(commandService, commandScopes, chatMessageService, manuscript, anchor,
                requestType == GenerationRequestType.REGENERATE || requestType == GenerationRequestType.SWIPE,
                contentGate.limitOf(controller.getAi())));
        log.debug("Template context created, variables: {}", context.getVariables());
        return context;
    }

    protected <T> void forEachAsync(
            GenerationController controller,
            Iterable<T> items,
            AsyncItemProcessor<T> processor,
            GenerationController.FromEventCallback onComplete) throws Exception {

        if (items == null) {
            if (onComplete != null) {
                onComplete.returnFromEvent();
            }
            return;
        }

        Iterator<T> iterator = items.iterator();
        processNextAsync(controller, iterator, processor, onComplete);
    }

    private <T> void processNextAsync(
            GenerationController controller,
            Iterator<T> iterator,
            AsyncItemProcessor<T> processor,
            GenerationController.FromEventCallback onComplete) throws Exception {
        try (InRequestScope _ = new InRequestScope(controller.getRequestAttributes())) {
            if (Thread.interrupted()) {
                controller.getUIListener().onSimpleError(loc.getValue(M_L.MSG_INTERRUPTED));
                controller.jumpTo(GenerationStepType.CLEANUP);
                return;
            }

            if (!iterator.hasNext()) {
                if (onComplete != null) {
                    onComplete.returnFromEvent();
                }
                return;
            }

            T item = iterator.next();
            processor.process(item, () -> processNextAsync(controller, iterator, processor, onComplete));
        } catch (Exception e) {
            log.error("Error during async iteration: {}", e.getMessage(), e);
            controller.getUIListener().onError(e);
            controller.jumpTo(GenerationStepType.CLEANUP);
        }
    }

    @FunctionalInterface
    public interface AsyncItemProcessor<T> {
        void process(T item, GenerationController.FromEventCallback next) throws Exception;
    }

}

