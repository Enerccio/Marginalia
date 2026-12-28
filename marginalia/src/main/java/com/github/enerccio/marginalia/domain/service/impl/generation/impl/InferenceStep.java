package com.github.enerccio.marginalia.domain.service.impl.generation.impl;

import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.Constants;
import com.github.enerccio.llm.commons.domain.components.TokenLimits;
import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.InferenceService.ChunkType;
import com.github.enerccio.llm.commons.domain.service.InferenceService.InferenceAsyncCallback;
import com.github.enerccio.llm.commons.domain.service.InferenceService.InferenceAsyncController;
import com.github.enerccio.marginalia.domain.service.impl.generation.*;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationController.State;
import com.github.enerccio.marginalia.domain.service.impl.generation.dto.OfferedLore;
import com.github.enerccio.llm.commons.domain.service.function.FunctionSet;
import com.github.enerccio.llm.commons.domain.service.inference.LLMChatMessage;
import com.github.enerccio.llm.commons.domain.service.inference.LLMToolCall;
import com.github.enerccio.llm.commons.utils.AppClock;
import com.github.enerccio.tools.Pointer;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InferenceStep extends GenerationStepBase {
    private static final Logger log = LoggerFactory.getLogger(InferenceStep.class);


    @Override
    protected void onStep(GenerationController controller) throws Exception {
        controller.emitEvent(Events.BEFORE_INFERENCE, () -> {
            if (controller.getCancellationToken().isCancelled()) {
                // stopped while the listeners of the event ran (one asked the user and the answer was no): nothing is sent
                controller.jumpTo(GenerationStepType.CLEANUP);
                return;
            }
            InferenceService inferenceService = inferenceServices.forAIOrThrow(controller.getAi());

            long promptTokens = countPromptTokens(inferenceService, controller.getPayload());
            controller.getMessage().setPromptTokens(promptTokens);
            controller.setMessage(chatMessageService.save(controller.getMessage()));
            warnIfOverflowing(controller, promptTokens);

            Pointer<Long> lastChunkReceived = new Pointer<>(System.currentTimeMillis());
            InferenceAsyncCallback callback = new InferenceAsyncCallback() {

                @Override
                public void onChunk(InferenceAsyncController inferenceController, ChunkType chunkType, String text) throws Exception {
                    if (controller.getCancellationToken().isCancelled()) {
                        ChatMessage chatMessage = controller.getMessage();
                        controller.setMessage(chatMessageService.save(chatMessage));
                        controller.jumpTo(GenerationStepType.CLEANUP);
                        inferenceController.terminateInference();
                        return;
                    }
                    if (Thread.interrupted()) {
                        ChatMessage chatMessage = controller.getMessage();
                        controller.setMessage(chatMessageService.save(chatMessage));
                        controller.getUIListener().onSimpleError(loc.getValue(M_L.MSG_INTERRUPTED));
                        controller.jumpTo(GenerationStepType.CLEANUP);
                        inferenceController.terminateInference();
                        return;
                    }

                    if (chunkType == ChunkType.REASONING) {
                        controller.getProperties().put(GenerationProperties.REASONING_CHUNK, text);
                        controller.emitEvent(Events.REASONING_CHUNK_RECEIVED, () -> {
                            ChatMessage chatMessage = controller.getMessage();
                            if (chatMessage.getTtft() == null) {
                                chatMessage.setTtft(AppClock.now());
                            }
                            String t = (String) controller.getProperties().get(GenerationProperties.REASONING_CHUNK);
                            long deltaTokenIncrease = inferenceService.countTokensApprox(t);
                            String existingReasoning = StringUtils.defaultString(chatMessage.getResponseReasoning());
                            chatMessage.setResponseReasoning(existingReasoning + t);
                            chatMessage.setTokenReasoningCount(chatMessage.getTokenReasoningCount() == null ? deltaTokenIncrease : chatMessage.getTokenReasoningCount() + deltaTokenIncrease);
                            chatMessage = saveIfNecessary(chatMessage, lastChunkReceived);
                            controller.setMessage(chatMessage);
                            controller.getUIListener().onReasoningChunk(t, controller.getMessage());
                            controller.getUIListener().onMetricsUpdated(controller.getMessage());
                            inferenceController.continueInference();
                        });
                    } else {
                        controller.getProperties().put(GenerationProperties.CHUNK, text);
                        controller.emitEvent(Events.CHUNK_RECEIVED, () -> {
                            ChatMessage chatMessage = controller.getMessage();
                            if (chatMessage.getTtft() == null) {
                                chatMessage.setTtft(AppClock.now());
                            }
                            if (chatMessage.getReasoningEnd() == null) {
                                chatMessage.setReasoningEnd(AppClock.now());
                            }
                            String t = (String) controller.getProperties().get(GenerationProperties.CHUNK);
                            long deltaTokenIncrease = inferenceService.countTokensApprox(t);
                            String existingResponse = StringUtils.defaultString(chatMessage.getResponse());
                            chatMessage.setResponse(existingResponse + t);
                            chatMessage.setOriginalResponse(StringUtils.defaultString(chatMessage.getOriginalResponse()) + t);
                            chatMessage.setTokenCount(chatMessage.getTokenCount() + deltaTokenIncrease);
                            chatMessage.setWordCount(countWords(chatMessage.getResponse()));
                            chatMessage = saveIfNecessary(chatMessage, lastChunkReceived);
                            controller.setMessage(chatMessage);
                            if (StringUtils.isNotBlank(chatMessage.getResponse())) {
                                // from now on stop or error keeps what arrived
                                controller.setState(State.PARTIAL_SUCCESS);
                            }
                            controller.getUIListener().onResponseChunk(t, controller.getMessage());
                            controller.getUIListener().onMetricsUpdated(controller.getMessage());
                            inferenceController.continueInference();
                        });
                    }
                }

                @Override
                public void onFunctionCall(LLMToolCall call, String result, boolean failed) {
                    // the model opened an entry it had in short and starts the part after it: what it wrote before is a remark
                    // ("let me look that up") or a start it writes again, and no part of the story
                    ChatMessage chatMessage = controller.getMessage();
                    if (StringUtils.isNotEmpty(chatMessage.getResponse())) {
                        String before = chatMessage.getResponse().strip();
                        if (!before.isEmpty()) {
                            String reasoning = StringUtils.defaultString(chatMessage.getResponseReasoning());
                            chatMessage.setResponseReasoning(reasoning + (reasoning.isBlank() ? "" : "\n\n") + before + "\n\n");
                        }
                        chatMessage.setResponse("");
                        chatMessage.setOriginalResponse("");
                        chatMessage.setTokenCount(0);
                        chatMessage.setWordCount(0);
                        chatMessage.setReasoningEnd(null);
                        // stopped now, there is no text to keep (the next chunk saves the part, or the cleanup removes it)
                        controller.setState(State.NOT_SUCCESSFUL);
                        controller.getUIListener().onReasoningChunk("", controller.getMessage());
                        controller.getUIListener().onResponseChunk("", controller.getMessage());
                    }
                }

                @Override
                public void onCompletion() throws Exception {
                    controller.emitEvent(Events.AFTER_INFERENCE, () -> {
                        Manuscript manuscript = controller.getManuscript();
                        ChatMessage chatMessage = controller.getMessage();
                        if (StringUtils.isNotBlank(chatMessage.getResponse())) {
                            chatMessage.setTokenCount(inferenceService.countTokens(chatMessage.getResponse()));
                        }
                        if (StringUtils.isNotBlank(chatMessage.getResponseReasoning())) {
                            chatMessage.setTokenReasoningCount(inferenceService.countTokens(chatMessage.getResponseReasoning()));
                        }
                        controller.setMessage(chatMessageService.save(chatMessage));
                        controller.setManuscript(manuscriptService.update(manuscript, _ -> {
                    }));
                        controller.setState(State.SUCCESSFUL);
                        controller.next();
                    });
                }

                @Override
                public void onCancel() throws Exception {
                    Manuscript manuscript = controller.getManuscript();
                    controller.setManuscript(manuscriptService.update(manuscript, _ -> {
                    }));
                    ChatMessage chatMessage = controller.getMessage();
                    chatMessage = chatMessageService.save(chatMessage);
                    controller.jumpTo(GenerationStepType.CLEANUP);
                }

                @Override
                public void onError(Throwable exception) throws Exception {
                    Manuscript manuscript = controller.getManuscript();
                    controller.setManuscript(manuscriptService.update(manuscript, _ -> {
                    }));
                    ChatMessage chatMessage = controller.getMessage();
                    chatMessageService.save(chatMessage);
                    String description = InferenceErrors.describe(loc, exception);
                    if (description != null) {
                        // the provider's answer, not a bug: say what to fix
                        log.warn("Inference request failed: {}", exception.getMessage());
                        controller.getUIListener().onInferenceError(description);
                    } else {
                        controller.getUIListener().onError(exception);
                    }
                    controller.jumpTo(GenerationStepType.CLEANUP);
                }

                @Override
                public boolean isDead() {
                    return controller.getCancellationToken().isCancelled();
                }

                @Override
                public void onWaiting(int ahead) {
                    controller.getUIListener().onWaitingForModel(ahead);
                }
            };
            // a new part, a regenerated one and a swipe are the same kind of work for the provider's cache
            try (InferenceSession _ = InferenceSession.open(InferenceSession.GENERATION);
                 UsageContext _ = UsageContext.open(controller.getManuscript())) {
                CancellationToken inferred = stream(controller, inferenceService, callback);
                // the stop of the user cancels the token of the generation: it has to reach the request, which is waiting for the
                // server to read the prompt (nothing arrives, so nothing polls isDead); at once if it was stopped meanwhile
                controller.getCancellationToken().onCancel(inferred::cancel);
            }
        });
    }

    /**
     * Sends the request, with the function that opens lore entries when the prompt has some in short. A model whose service
     * can't call functions writes with the short versions.
     */
    private CancellationToken stream(GenerationController controller, InferenceService inferenceService, InferenceAsyncCallback callback) throws Exception {
        OfferedLore offered = (OfferedLore) controller.getProperties().get(GenerationProperties.OFFERED_LORE);
        if (offered != null && !offered.isEmpty()) {
            FunctionSet functions = inferenceServices.getFunctionRegistry().bind(OpenLoreFunction.class,
                    (done, names) -> done.complete(offered.open(names)));
            try {
                return inferenceService.stream(controller.getPayload(), controller.getProtocol(), functions, callback);
            } catch (UnsupportedOperationException e) {
                log.info("The model can't open lore entries, it writes with their short versions: {}", e.getMessage());
            }
        }
        return inferenceService.stream(controller.getPayload(), controller.getProtocol(), callback);
    }

    /**
     * The prompt is trimmed to the budget when it is built, but extensions and the counting of the JSON payload can
     * still push it over: the provider would reject or cut it.
     */
    /**
     * Tokens of the text the model receives: the content of each message (and the calls of its tools), not the JSON
     * the payload is sent in. The server decodes the JSON before it applies the chat template, so its syntax and escapes
     * (<code>\n</code>, <code>\"</code>, Gson's <code>\u0027</code> for an apostrophe) never reach the model, and attached
     * media (base64) is not text. Identical texts (the repeated "generate more" messages) are counted once.
     */
    private long countPromptTokens(InferenceService inferenceService, List<LLMChatMessage> payload) throws Exception {
        if (payload == null) {
            return 0;
        }
        Map<String, Long> counted = new HashMap<>();
        long sum = 0;
        for (LLMChatMessage message : payload) {
            sum += countCached(inferenceService, counted, message.getContent());
            for (LLMToolCall call : message.getToolCalls()) {
                sum += countCached(inferenceService, counted, call.getName());
                sum += countCached(inferenceService, counted, call.getArguments());
            }
        }
        return sum;
    }

    private long countCached(InferenceService inferenceService, Map<String, Long> counted, String text) throws Exception {
        if (StringUtils.isEmpty(text)) {
            return 0;
        }
        Long tokens = counted.get(text);
        if (tokens == null) {
            tokens = inferenceService.countTokens(text);
            counted.put(text, tokens);
        }
        return tokens;
    }

    private void warnIfOverflowing(GenerationController controller, long promptTokens) {
        int context = TokenLimits.contextTokens(controller.getAi(), controller.getProtocol());
        int response = TokenLimits.responseTokens(controller.getAi(), controller.getProtocol());
        if (context > 0 && promptTokens + response > context) {
            log.warn("Prompt of {} tokens and response of {} exceed the context of {}", promptTokens, response, context);
            controller.getUIListener().onWarning(String.format(loc.getValue(M_L.MSG_PROMPT_MAY_OVERFLOW), promptTokens, response, context));
        }
    }

    private ChatMessage saveIfNecessary(ChatMessage chatMessage, Pointer<Long> lastChunkReceived) throws Exception {
        long wtime = lastChunkReceived.get();
        long ctime = System.currentTimeMillis();
        if (ctime - Constants.WRITE_TIMEOUT > wtime) {
            lastChunkReceived.set(ctime);
            return chatMessageService.save(chatMessage);
        }
        return chatMessage;
    }

    private int countWords(String text) {
         return chatMessageService.countWords(text);
    }

    @Override
    public GenerationStepType getType() {
        return GenerationStepType.INFERENCE;
    }
}