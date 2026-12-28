package com.github.enerccio.marginalia.domain.service.impl.generation.impl;

import com.github.enerccio.marginalia.domain.collections.RevisionSource;
import com.github.enerccio.marginalia.domain.components.LoreUsage;
import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.model.impl.MessagePrompt;
import com.github.enerccio.marginalia.domain.service.impl.generation.*;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationController.State;
import com.github.enerccio.marginalia.domain.service.impl.generation.dto.GenerationFailure;
import com.github.enerccio.marginalia.domain.service.impl.generation.dto.GenerationOutcome;
import com.github.enerccio.marginalia.domain.service.impl.generation.dto.OfferedLore;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Collections;
import java.util.List;

public class CleanupStep extends GenerationStepBase {
    private static final Logger log = LoggerFactory.getLogger(CleanupStep.class);

    @Override
    protected void onStep(GenerationController controller) throws Exception {
        GenerationFailure failure = controller.getFailure();
        GenerationOutcome outcome = controller.getState() == State.SUCCESSFUL ? GenerationOutcome.COMPLETED
                : controller.getCancellationToken().isCancelled() ? GenerationOutcome.CANCELLED : GenerationOutcome.FAILED;
        controller.getProperties().put(GenerationProperties.OUTCOME, outcome);
        if (failure != null) {
            controller.getProperties().put(GenerationProperties.FAILURE, failure);
        }
        controller.emitEvent(Events.BEFORE_CLEANUP, () -> {
            try {
                cleanup(controller);
            } catch (Exception e) {
                // the end of the generation is still announced
                log.error("Cleanup of the generation failed", e);
                controller.getUIListener().onError(e);
            }
            controller.emitEvent(Events.AFTER_CLEANUP, controller::next);
        });
    }

    private void cleanup(GenerationController controller) throws Exception {
        if (controller.getState() == State.NOT_SUCCESSFUL) {
            ChatMessage message = controller.getMessage();
            if (message == null || message.getId() == null) {
                // ignore, did not even call new node
                controller.getUIListener().onCancelled(null);
            } else {
                message = chatMessageService.find(message);
                if (controller.getRequest().getRequestType() == GenerationRequestType.REGENERATE) {
                    restoreRegenerated(controller, message);
                } else {
                    removeEmptyPart(controller, message);
                }
            }
        } else if (controller.getState() == State.PARTIAL_SUCCESS) {
            recordVersion(controller);
            recordOpenedLore(controller);
            relocateAnnotations(controller);
            controller.getUIListener().onCancelled(controller.getMessage());
            controller.getUIListener().onMetricsUpdated(controller.getMessage());
        } else {
            recordVersion(controller);
            recordOpenedLore(controller);
            relocateAnnotations(controller);
            controller.getUIListener().onComplete(controller.getMessage());
            controller.getUIListener().onMetricsUpdated(controller.getMessage());
        }
    }

    /**
     * The text the model wrote (all of it, or what arrived before it was stopped or failed) is a version of the part, with the
     * reasoning it came with. The history never stops a generation from ending, a failure is logged.
     */
    private void recordVersion(GenerationController controller) {
        try {
            ChatMessage message = controller.getMessage();
            if (message == null || message.getId() == null) {
                return;
            }
            RevisionSource source = controller.getRequest().getRequestType() == GenerationRequestType.REGENERATE
                    ? RevisionSource.REGENERATE : RevisionSource.GENERATE;
            String detail = StringUtils.defaultString(message.getModelUsed()) + " · " + StringUtils.defaultString(message.getProtocolUsed());
            messageRevisionService.record(message, source, detail, false);
        } catch (Exception e) {
            log.error("Could not record the version of the generated part", e);
        }
    }

    /**
     * The entries the model opened go into the lore usage of the part. A failure is logged, the part is there.
     */
    private void recordOpenedLore(GenerationController controller) {
        OfferedLore offered = (OfferedLore) controller.getProperties().get(GenerationProperties.OFFERED_LORE);
        LoreUsage usage = controller.getPrePromptData().getLoreUsage();
        if (offered == null || usage == null || offered.opened().isEmpty()) {
            return;
        }
        try {
            offered.opened().forEach(offer -> usage.open(offer.entry(), offer.tokens()));
            messagePromptService.updateLoreUsage(controller.getMessage(), usage);
        } catch (Exception e) {
            log.error("Could not record the lore entries the model opened", e);
        }
    }

    /**
     * A part that was generated again has a text that is not the old one with some edits: the annotations of the part find their
     * passages by their quotes.
     */
    private void relocateAnnotations(GenerationController controller) throws Exception {
        if (controller.getRequest().getRequestType() == GenerationRequestType.REGENERATE && controller.getMessage() != null) {
            annotationService.relocate(controller.getManuscript(), controller.getMessage());
        }
    }

    /**
     * No text arrived - puts back the content the part had before it was cleared for regeneration.
     */
    private void restoreRegenerated(GenerationController controller, ChatMessage message) throws Exception {
        ChatMessage original = (ChatMessage) controller.getProperties().get(GenerationProperties.ORIGINAL_MESSAGE);
        if (message != null && original != null) {
            // replaces every value (attributes included), so nothing of the failed attempt stays in the part
            message.loadFrom(original);
            message = chatMessageService.save(message);
            MessagePrompt prompt = (MessagePrompt) controller.getProperties().get(GenerationProperties.ORIGINAL_PROMPT);
            messagePromptService.store(message, prompt == null ? null : prompt.getBuiltPrompt(),
                    prompt == null ? null : prompt.getBackgroundLore(), prompt == null ? null : prompt.getLoreUsage());
            controller.setMessage(message);
        }
        controller.getUIListener().onCancelled(message);
        controller.getUIListener().onMetricsUpdated(message);
    }

    /**
     * No text arrived - removes the new part (or swipe) and makes the previous part (or version) active again.
     */
    private void removeEmptyPart(GenerationController controller, ChatMessage message) throws Exception {
        if (message == null) {
            controller.getUIListener().onCancelled(null);
            return;
        }

        Manuscript manuscript = manuscriptService.find(controller.getManuscript());
        ChatMessage previousVersion = null;
        if (controller.getRequest().getRequestType() == GenerationRequestType.SWIPE) {
            previousVersion = chatMessageService.find(controller.getRequest().getNode());
            if (previousVersion == null) {
                List<ChatMessage> family = chatMessageService.getSwipesForMessage(message);
                Collections.reverse(family);
                for (ChatMessage m : family) {
                    if (!m.getId().equals(message.getId())) {
                        previousVersion = m;
                        break;
                    }
                }
            }
        }

        // active leaf must stop pointing at the part before it is deleted
        if (previousVersion != null) {
            chatMessageService.swipeTo(manuscript, previousVersion);
        } else {
            manuscript.setActiveLeaf(message.getParent());
        }
        controller.setManuscript(manuscriptService.save(manuscript));

        if (previousVersion != null) {
            chatMessageService.delete(message, true);
            controller.getUIListener().onCancelled(previousVersion);
            controller.getUIListener().onMetricsUpdated(previousVersion);
        } else {
            controller.setManuscript(chatMessageService.deleteNodeAndMigrateChildren(message, controller.getManuscript(), true));
            controller.getUIListener().onCancelled(null);
        }
        controller.setMessage(null);
    }

    @Override
    public GenerationStepType getType() {
        return GenerationStepType.CLEANUP;
    }
}
