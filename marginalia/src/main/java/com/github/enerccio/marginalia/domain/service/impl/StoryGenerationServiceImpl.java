package com.github.enerccio.marginalia.domain.service.impl;

import com.github.enerccio.llm.commons.Configuration;
import com.github.enerccio.llm.commons.concurrent.AsyncRunnableWrapper;
import com.github.enerccio.marginalia.domain.components.TurnInput;
import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.llm.commons.domain.model.impl.Protocol;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.marginalia.domain.service.impl.generation.*;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationControllerEvent.EventChain;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationControllerEvent.Registration;
import com.github.enerccio.marginalia.domain.service.impl.generation.dto.GenerationFailure;
import com.github.enerccio.marginalia.domain.service.impl.generation.dto.GenerationOutcome;
import com.github.enerccio.llm.commons.domain.service.inference.LLMChatMessage;
import com.github.enerccio.marginalia.domain.service.impl.generation.dto.PrePromptData;
import com.github.enerccio.llm.commons.domain.service.run.Runs;
import com.github.enerccio.llm.commons.domain.traits.NoTx;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.bound.ThreadCopyRequestAttributes;
import com.github.enerccio.llm.commons.bound.ThreadCopyRequestAttributes.InRequestScope;
import com.vaadin.flow.component.UI;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.context.request.RequestAttributes;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;

public class StoryGenerationServiceImpl implements StoryGenerationService, InitializingBean, DisposableBean {
    private static final Logger log = LoggerFactory.getLogger(StoryGenerationServiceImpl.class);

    @Autowired
    private Localization loc;

    @Autowired
    private Configuration configuration;

    @Autowired
    @Lazy
    private AgentRunService agentRunService;

    @Autowired
    @Lazy
    private ChatMessageService chatMessageService;

    @Autowired
    @Lazy
    private ManuscriptService manuscriptService;

    @Autowired
    private SettingService settingService;

    private List<GenerationStep> installedSteps;
    private final Map<GenerationStepType, GenerationStep> steps = new LinkedHashMap<>();
    private final Map<Events, List<GenerationEvent>> listeners = new ConcurrentHashMap<>();
    private final Map<Events, List<GenerationObserver>> observers = new ConcurrentHashMap<>();
    private final List<AfterPart.Binding> afterPartBindings = new CopyOnWriteArrayList<>();
    private ExecutorService taskExecutor;

    @Override
    public Registration addEventListener(Events event, GenerationEvent listener) {
        List<GenerationEvent> list = listeners.computeIfAbsent(event, e -> new CopyOnWriteArrayList<>());
        list.add(listener);

        // Return callback for clean, mid-run safe removal
        return () -> list.remove(listener);
    }

    @Override
    public Registration addEventObserver(Events event, GenerationObserver observer) {
        List<GenerationObserver> list = observers.computeIfAbsent(event, e -> new CopyOnWriteArrayList<>());
        list.add(observer);
        return () -> list.remove(observer);
    }

    @Override
    public Registration addAfterPartBinding(AfterPart.Binding binding) {
        Objects.requireNonNull(binding, "binding");
        afterPartBindings.add(binding);
        return () -> afterPartBindings.remove(binding);
    }

    @Override
    public List<String> afterPartStepsWaitingForAuthor(Manuscript book) {
        List<String> names = new ArrayList<>();
        for (AfterPart.Binding binding : afterPartBindings) {
            try {
                if (binding.handler().appliesTo(book) && binding.handler().waitsForAuthor(book)) {
                    names.add(StringUtils.defaultIfBlank(binding.name().get(), binding.id()));
                }
            } catch (Exception e) {
                log.warn("The step {} could not say whether it waits for the author: {}", binding.id(), e.getMessage(), e);
            }
        }
        return names;
    }

    // Accessible to GenerationEngine
    protected List<GenerationEvent> getListeners(Events event) {
        return listeners.get(event);
    }

    @Override
    @NoTx
    public CancellationToken generateNextTurn(Manuscript manuscript, TurnInput input, GenerationRequest generationRequest, GenerationListener listener, GenerationOptions options) {
        CancellationToken token = new CancellationToken();

        try {
            // a book an agent works on is not continued
            agentRunService.checkNotLocked(manuscript);
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }

        RequestAttributes attributes = options.context() != null ? options.context() : ThreadCopyRequestAttributes.create();
        if (attributes == null) {
            throw new IllegalStateException("Called without a request context (neither in a request nor with one in the options)!");
        }
        endAfterPart(manuscript, generationRequest);
        // one generation of a book at a time, from any page, command or plugin; the run is given back when the cleanup starts
        Runs.Builder builder = Runs.run(Runs.GENERATION, () -> loc.getValue(M_L.MSG_COMMAND_GENERATING))
                .container(manuscript).hold(manuscript, Runs.Mode.READ).stage(Runs.Stage.PREPARE).quiet().onStop(token::cancel);
        // the page that shows it: the caller's, or the one a command started it for
        Runs.Run run = (options.page() != null ? builder.page(options.page()) : builder.currentPage())
                .startUnless(manuscript, Runs.Operation.GENERATE);
        Runs.Run command = Runs.current();
        if (command != null && Runs.GENERATION_COMMAND.equals(command.getSource()) && Objects.equals(command.getContainerId(), run.getContainerId())) {
            // the generation holds the book from here on
            command.end();
        }
        GenerationEngine generationEngine = new GenerationEngine();
        generationEngine.run = run;
        generationEngine.setManuscript(manuscript);
        generationEngine.ai = options.ai() != null ? options.ai() : manuscript.getAi();
        generationEngine.protocol = options.protocol() != null ? options.protocol() : manuscript.getProtocol();
        generationEngine.generationRequest = generationRequest;
        generationEngine.turnInput = input;
        generationEngine.cancellationToken = token;
        generationEngine.uiListener = new FailureTrackingListener(listener);
        generationEngine.properties.put(GenerationProperties.RUN_ID, UUID.randomUUID().toString());
        generationEngine.requestAttributes = attributes;
        generationEngine.afterPart = options.afterPart();
        generationEngine.pausedWith = options.pausedWith();
        try {
            generationEngine.executeNextStep();
        } catch (RuntimeException e) {
            run.end();
            throw e;
        }

        return token;
    }

    /**
     * A part that is generated again ends what follows its earlier generation (its notes and redraft were about the old text).
     */
    private static void endAfterPart(Manuscript manuscript, GenerationRequest request) {
        if (request == null || request.getRequestType() != GenerationRequestType.REGENERATE || request.getNode() == null
                || request.getNode().getId() == null) {
            return;
        }
        Long partId = request.getNode().getId();
        for (Runs.Run run : Runs.ofContainer(manuscript.getId())) {
            if (Runs.AFTER_PART.equals(run.getSource()) && run.getHolds().stream()
                    .anyMatch(hold -> hold.type() == ChatMessage.class && partId.equals(hold.id()))) {
                run.stop();
            }
        }
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        AtomicLong tc = new AtomicLong();
        taskExecutor = Executors.newCachedThreadPool(runnable -> {
            Thread thread = new Thread(runnable);
            thread.setName("Generation thread " + StringUtils.leftPad("" + tc.getAndAdd(1), 3, '0'));
            return thread;
        });
        for (GenerationStep step : installedSteps) {
            if (steps.containsKey(step.getType()))
                throw new IllegalStateException("Steps are unique");
            steps.put(step.getType(), step);
        }
    }

    @Override
    public void destroy() throws Exception {
        taskExecutor.shutdownNow();
    }

    public List<GenerationStep> getInstalledSteps() {
        return installedSteps;
    }

    public void setInstalledSteps(List<GenerationStep> installedSteps) {
        this.installedSteps = installedSteps;
    }

    protected class GenerationEngine implements GenerationController {

        private final Map<String, Object> properties = new HashMap<>();
        private GenerationRequest generationRequest;
        private GenerationStepType currentStep = GenerationStepType.PREPARE_GENERATION;
        private TurnInput turnInput;
        private Manuscript manuscript;
        private ChatMessage chatMessage;
        private CancellationToken cancellationToken;
        private FailureTrackingListener uiListener;
        private RequestAttributes requestAttributes;
        private AI ai;
        private Protocol protocol;
        private PrePromptData prePromptData;
        private List<LLMChatMessage> payload;
        private State state = State.NOT_SUCCESSFUL;
        // what the generation holds: the book, and the part once it exists
        private Runs.Run run;
        // whether what the book does after a part follows a completed generation
        private boolean afterPart;
        private Runs.Run pausedWith;

        public GenerationEngine() {

        }

        @Override
        public Map<String, Object> getProperties() {
            return properties;
        }

        @Override
        public GenerationRequest getRequest() {
            return generationRequest;
        }

        @Override
        public Manuscript getManuscript() {
            return manuscript;
        }

        @Override
        public void setManuscript(Manuscript manuscript) {
            this.manuscript = manuscript;
        }

        @Override
        public AI getAi() {
            return ai;
        }

        @Override
        public void setAi(AI ai) {
            this.ai = ai;
        }

        @Override
        public Protocol getProtocol() {
            return protocol;
        }

        @Override
        public void setProtocol(Protocol protocol) {
            this.protocol = protocol;
        }

        @Override
        public ChatMessage getMessage() {
            return chatMessage;
        }

        @Override
        public void setMessage(ChatMessage message) {
            this.chatMessage = message;
            if (message != null && message.getId() != null && run != null && currentStep != GenerationStepType.CLEANUP) {
                run.hold(message, Runs.Mode.WRITE);
            }
        }

        @Override
        public TurnInput getInput() {
            return turnInput;
        }

        @Override
        public CancellationToken getCancellationToken() {
            return cancellationToken;
        }

        @Override
        public GenerationListener getUIListener() {
            return uiListener;
        }

        @Override
        public RequestAttributes getRequestAttributes() {
            return requestAttributes;
        }

        @Override
        public PrePromptData getPrePromptData() {
            return prePromptData;
        }

        @Override
        public void setPrePromptData(PrePromptData prePromptData) {
            this.prePromptData = prePromptData;
        }

        @Override
        public List<LLMChatMessage> getPayload() {
            return payload;
        }

        @Override
        public void setPayload(List<LLMChatMessage> payload) {
            this.payload = payload;
        }

        @Override
        public State getState() {
            return state;
        }

        @Override
        public void setState(State state) {
            this.state = state;
        }

        @Override
        public GenerationFailure getFailure() {
            return uiListener.getFailure();
        }

        @Override
        public void next() throws Exception {
            currentStep = currentStep.next();
            executeNextStep();
        }

        @Override
        public void jumpTo(GenerationStepType stepType) throws Exception {
            currentStep = stepType;
            executeNextStep();
        }

        private void executeNextStep() {
            AsyncRunnableWrapper wrapper = new AsyncRunnableWrapper(configuration);
            taskExecutor.submit(() -> {
                if (currentStep == null || currentStep == GenerationStepType.CLEANUP) {
                    // the cleanup takes the empty part away and tells the page: the next generation may start once it did
                    run.end();
                }
                if (currentStep == null) {
                    // the generation is done: what follows the part is a phase of its own
                    startAfterPart();
                    return;
                }

                if (Thread.interrupted()) {
                    getUIListener().onSimpleError(loc.getValue(M_L.MSG_INTERRUPTED));
                    try {
                        wrapper.run(() -> jumpTo(GenerationStepType.CLEANUP));
                    } catch (Throwable e) {
                        getUIListener().onError(e);
                    }
                    return;
                }

                if (cancellationToken.isCancelled() && currentStep != GenerationStepType.CLEANUP) {
                    log.info("Generation cancelled by user, short-circuiting to CLEANUP");
                    try {
                        wrapper.run(() -> jumpTo(GenerationStepType.CLEANUP));
                    } catch (Throwable e) {
                        getUIListener().onError(e);
                    }
                    return;
                }

                GenerationStep step = steps.get(currentStep);
                try {
                    // the requests of the step report to the run (the panel shows what the model writes); a stop ends the
                    // counts of tokens it waits for (a server that loads the model to count would hold it until it is loaded)
                    wrapper.run(() -> {
                        try (Runs.Binding _ = run.bind(); CancellationToken.Binding _ = cancellationToken.bind()) {
                            runStep(step);
                        }
                    });
                } catch (Throwable e) {
                    log.error(e.getMessage(), e);
                    getUIListener().onError(e);
                    if (currentStep != GenerationStepType.CLEANUP) {
                        currentStep = GenerationStepType.CLEANUP;
                        executeNextStep();
                    }
                }
            });
        }

        private void runStep(GenerationStep step) throws Exception {
            if (step == null) {
                // not installed? during development normal
                uiListener.onSimpleError("NOT IMPLEMENTED");
                if (currentStep != GenerationStepType.CLEANUP)
                    jumpTo(GenerationStepType.CLEANUP);
                return;
            }
            if (currentStep == GenerationStepType.INFERENCE) {
                startInference();
            }
            step.step(this);
        }

        /**
         * The second phase ({@link AfterPart}), for a completed generation that has a part: its own run, stop and end; the generation
         * (its token, its run, its page) is done with.
         */
        private void startAfterPart() {
            if (!afterPart || afterPartBindings.isEmpty() || properties.get(GenerationProperties.OUTCOME) != GenerationOutcome.COMPLETED
                    || chatMessage == null || chatMessage.getId() == null) {
                if (afterPart && chatMessage != null && properties.get(GenerationProperties.OUTCOME) == GenerationOutcome.COMPLETED) {
                    // nothing follows: the part is final at once
                    try {
                        uiListener.onPartFinal(chatMessage);
                    } catch (RuntimeException e) {
                        log.debug("The page of the generation is gone: {}", e.getMessage());
                    }
                    try {
                        uiListener.onAfterPartEnded(chatMessage, Runs.Outcome.FINISHED);
                    } catch (RuntimeException e) {
                        log.debug("The end of what follows the part could not be told: {}", e.getMessage(), e);
                    }
                }
                return;
            }
            new AfterPartPhase(loc, chatMessageService, manuscriptService, taskExecutor, requestAttributes, uiListener, manuscript,
                    chatMessage, generationRequest, ai, protocol, turnInput, run.getPage(), properties, settingService, pausedWith)
                    .start(afterPartBindings);
        }

        /**
         * The prompt is fixed: from here on the generation holds only its part and the branch above it (no delete, merge or insert
         * there), the rest of the book is free.
         */
        private void startInference() throws Exception {
            if (chatMessage != null && chatMessage.getId() != null) {
                List<ChatMessage> above = new ArrayList<>(chatMessageService.getBranchFromLeaf(chatMessage));
                above.removeIf(part -> part.getId().equals(chatMessage.getId()));
                run.holdMore(above, Runs.Mode.STRUCTURE);
            }
            run.setStage(Runs.Stage.INFERENCE);
        }

        @Override
        public void emitEvent(Events event, FromEventCallback continueAfterEventHandlingArg) {
            log.debug("Emitting event {}.", event);
            notifyObservers(event);
            FromEventCallback continueAfterEventHandling = () -> {
                log.debug("Returning from event {}.", event);
                continueAfterEventHandlingArg.returnFromEvent();
            };
            List<GenerationEvent> eventListeners = getListeners(event);

            if (eventListeners == null || eventListeners.isEmpty()) {
                invokeContinuation(continueAfterEventHandling);
                return;
            }

            Iterator<GenerationEvent> iterator = eventListeners.iterator();
            GenerationControllerEventImpl eventImpl = new GenerationControllerEventImpl(this);

            EventChain chain = new EventChain() {
                @Override
                public void next() {
                    AsyncRunnableWrapper wrapper = new AsyncRunnableWrapper(configuration);
                    taskExecutor.submit(() -> {
                        // the listeners of an event work for the generation (an extension that changes the part on an event)
                        try (InRequestScope _ = new InRequestScope(getRequestAttributes()); Runs.Binding _ = run == null ? null : run.bind();
                         CancellationToken.Binding _ = cancellationToken.bind()) {
                            if (cancellationToken.isCancelled() && !event.isTerminal()) {
                                invokeContinuation(continueAfterEventHandling);
                                return;
                            }

                            if (!event.isTerminal() && Thread.interrupted()) {
                                getUIListener().onSimpleError(loc.getValue(M_L.MSG_INTERRUPTED));
                                try {
                                    wrapper.run(() -> jumpTo(GenerationStepType.CLEANUP));
                                } catch (Throwable e) {
                                    log.error(e.getMessage(), e);
                                    getUIListener().onError(e);
                                }
                                return;
                            }

                            if (iterator.hasNext() && !eventImpl.terminated) {
                                try {
                                    wrapper.run(() -> {
                                        GenerationEvent listener = iterator.next();
                                        listener.onEvent(eventImpl, this);
                                    });
                                } catch (Throwable e) {
                                    log.error("Error executing listener for event {}", event, e);
                                    next();
                                }
                            } else {
                                invokeContinuation(continueAfterEventHandling);
                            }
                        }
                    });
                }

                @Override
                public void terminate() {
                    invokeContinuation(continueAfterEventHandling);
                }
            };

            chain.next();
        }

        private void notifyObservers(Events event) {
            List<GenerationObserver> eventObservers = observers.get(event);
            if (eventObservers == null || eventObservers.isEmpty()) {
                return;
            }
            GenerationObservation observation = new GenerationObservationImpl(event, this);
            for (GenerationObserver observer : eventObservers) {
                try {
                    observer.observe(observation);
                } catch (Throwable e) {
                    log.warn("Observer of event {} failed: {}", event, e.getMessage());
                    log.debug(e.getMessage(), e);
                }
            }
        }

        @Override
        public Runnable wrapCallback(FromEventCallback callback) {
            return () -> {
                invokeContinuation(callback);
            };
        }

        private void invokeContinuation(FromEventCallback continuation) {
            if (continuation != null) {
                AsyncRunnableWrapper wrapper = new AsyncRunnableWrapper(configuration);
                taskExecutor.submit(() -> {
                    // the work after an event is the generation's own: its saves of the part and its requests are the run's
                    try (InRequestScope _ = new InRequestScope(getRequestAttributes()); Runs.Binding _ = run == null ? null : run.bind();
                         CancellationToken.Binding _ = cancellationToken.bind()) {
                        wrapper.run(continuation::returnFromEvent);
                    } catch (Throwable e) {
                        log.error("Failed continuation after event emission", e);
                        getUIListener().onError(e);
                        try {
                            jumpTo(GenerationStepType.CLEANUP);
                        } catch (Exception ex) {
                            log.error(ex.getMessage(), e);
                        }
                    }
                });
            }
        }
    }

    private record GenerationObservationImpl(Events event, GenerationController controller)
            implements GenerationObservation {

        @Override
        public Events getEvent() {
            return event;
        }

        @Override
        public String getRunId() {
            return (String) controller.getProperties().get(GenerationProperties.RUN_ID);
        }

        @Override
        public Manuscript getManuscript() {
            return controller.getManuscript();
        }

        @Override
        public AI getAi() {
            return controller.getAi();
        }

        @Override
        public Protocol getProtocol() {
            return controller.getProtocol();
        }

        @Override
        public ChatMessage getMessage() {
            return controller.getMessage();
        }

        @Override
        public GenerationRequest getRequest() {
            return controller.getRequest();
        }

        @Override
        public TurnInput getInput() {
            return controller.getInput();
        }

        @Override
        public Map<String, Object> getProperties() {
            return Collections.unmodifiableMap(controller.getProperties());
        }
    }

    public static class GenerationControllerEventImpl implements GenerationControllerEvent {

        private final GenerationController controller;
        private boolean terminated = false;

        public GenerationControllerEventImpl(GenerationController controller) {
            this.controller = controller;
        }

        @Override
        public Manuscript getManuscript() {
            return controller.getManuscript();
        }

        @Override
        public void setManuscript(Manuscript manuscript) {
            controller.setManuscript(manuscript);
        }

        @Override
        public AI getAi() {
            return controller.getAi();
        }

        @Override
        public Protocol getProtocol() {
            return controller.getProtocol();
        }

        @Override
        public ChatMessage getMessage() {
            return controller.getMessage();
        }

        @Override
        public void setMessage(ChatMessage message) {
            controller.setMessage(message);
        }

        @Override
        public CancellationToken getCancellationToken() {
            return controller.getCancellationToken();
        }

        @Override
        public GenerationRequest getRequest() {
            return controller.getRequest();
        }

        @Override
        public TurnInput getInput() {
            return controller.getInput();
        }

        @Override
        public PrePromptData getPrePromptData() {
            return controller.getPrePromptData();
        }

        @Override
        public void setPrePromptData(PrePromptData prePromptData) {
            controller.setPrePromptData(prePromptData);
        }

        @Override
        public List<LLMChatMessage> getPayload() {
            return controller.getPayload();
        }

        @Override
        public void setPayload(List<LLMChatMessage> payload) {
            controller.setPayload(payload);
        }

        @Override
        public Map<String, Object> getProperties() {
            return controller.getProperties();
        }

        @Override
        public boolean accessUI(Consumer<UI> action) {
            return controller.getUIListener().accessUI(action);
        }

        @Override
        public void terminateEvents() {
            this.terminated = true;
        }

        public boolean isTerminated() {
            return terminated;
        }
    }
}