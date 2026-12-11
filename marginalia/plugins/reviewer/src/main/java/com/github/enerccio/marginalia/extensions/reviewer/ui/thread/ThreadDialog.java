package com.github.enerccio.marginalia.extensions.reviewer.ui.thread;

import com.fasterxml.jackson.databind.JsonNode;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.domain.model.impl.Protocol;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.inference.LLMChatMessage;
import com.github.enerccio.llm.commons.domain.service.run.Runs;
import com.github.enerccio.llm.commons.domain.service.structured.StructuredOutputException;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.UIPushGuard;
import com.github.enerccio.llm.commons.ui.UIUpdateThrottle;
import com.github.enerccio.llm.commons.ui.widgets.DesktopNotifier;
import com.github.enerccio.llm.commons.ui.widgets.FloatingWindow;
import com.github.enerccio.llm.commons.ui.widgets.ScrollPanel;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.extensions.reviewer.ReviewerExtension;
import com.github.enerccio.marginalia.extensions.reviewer.model.AdvancedOptions;
import com.github.enerccio.marginalia.extensions.reviewer.model.ReviewerSetting;
import com.github.enerccio.marginalia.extensions.reviewer.service.ReviewerService;
import com.github.enerccio.marginalia.extensions.reviewer.service.ThreadService;
import com.github.enerccio.marginalia.extensions.reviewer.thread.*;
import com.google.gson.Gson;
import com.vaadin.flow.component.DetachEvent;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.markdown.Markdown;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.List;

import static com.github.enerccio.marginalia.extensions.reviewer.ReviewerLocalization.*;

/**
 * The threads of a story part. A new thread is written in requests of a few comments until it has as many as the
 * profile (or the options) asks for; <i>Generate more</i> asks for one more request, its comments are marked as new.
 * While a request runs, the comments are shown as they are written.
 */
@Configurable(preConstruction = true)
public class ThreadDialog extends Dialog {

    private static final Gson GSON = new Gson();
    /** How often a thread that is being written is drawn again. */
    private static final long PREVIEW_MILLIS = 600;

    @Autowired
    private InferenceServices inferenceServices;

    @Autowired
    private Localization loc;

    private ChatMessage message;
    private final Manuscript manuscript;
    private final ReviewerService reviewerService;
    private final ThreadService threadService;
    private final AdvancedOptions options;

    private ThreadData data;

    private Button stopBtn;
    private Button moreBtn;
    private Button leftBtn;
    private Button rightBtn;
    private Span counterSpan;
    private Span status;
    private Div error;
    private Details reasoningDetails;
    private Markdown reasoningMarkdown;
    private ThreadView view;

    private CancellationToken running;
    /** The comments the current run still has to write; it ends when they are written or a request writes none. */
    private int remaining;
    private int runTotal;
    // not modal: closing it while the model writes folds it into the corner, the thread goes on
    private final FloatingWindow floating;

    public ThreadDialog(ReviewerService reviewerService, ThreadService threadService, ChatMessage message, Manuscript manuscript,
                        AdvancedOptions options) {
        this.reviewerService = reviewerService;
        this.threadService = threadService;
        this.message = message;
        this.manuscript = manuscript;
        this.options = options != null ? options : new AdvancedOptions();

        setHeaderTitle(T.localized(REVIEW_THREAD));
        setWidth("min(900px, 95vw)");
        setHeight("85vh");
        floating = new FloatingWindow(this, ReviewerExtension.NOTIFY_REVIEW,
                () -> T.localized(REVIEW_THREAD) + " · " + manuscript.getName(), this::stop).container(manuscript);

        loadData();
        buildUI();

        RedditThread thread = data.currentThread();
        // options given: a new thread with them (unless the current one is still empty)
        if (options != null && (thread.hasPost() || !thread.getComments().isEmpty())) {
            data.getThreads().add(new RedditThread());
            data.setCurrent(data.getThreads().size() - 1);
            persist();
            startThread();
        } else if (!data.currentThread().hasPost()) {
            startThread();
        } else {
            display(true);
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        super.onDetach(detachEvent);
        // a window folded into the corner is detached too, and goes on; closed for good, it stops through stop()
        if (running != null && !floating.isLive()) {
            running.cancel();
        }
    }

    private void loadData() {
        data = threadService.getThreadData(message);
        if (data == null) {
            data = new ThreadData();
            persist();
        }
    }

    private void persist() {
        try {
            message = threadService.saveThreadData(message, data);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    private void buildUI() {
        VerticalLayout layout = new VerticalLayout();
        layout.setSizeFull();
        layout.setPadding(false);

        stopBtn = new Button(T.localized(STOP_GENERATING), e -> stop());
        stopBtn.setThemeName("error primary");
        moreBtn = new Button(T.localized(GENERATE_MORE), Solid.PLUS.create(), e -> generateMore());
        moreBtn.setThemeName("primary");
        leftBtn = new Button(Solid.CHEVRON_LEFT.create(), e -> shiftLeft());
        rightBtn = new Button(Solid.CHEVRON_RIGHT.create(), e -> shiftRight());
        counterSpan = new Span("0 / 0");

        HorizontalLayout controls = new HorizontalLayout(stopBtn, moreBtn, UIUtils.voidComponent(), leftBtn, counterSpan, rightBtn);
        controls.setWidthFull();
        controls.setAlignItems(FlexComponent.Alignment.CENTER);

        status = new Span();
        status.addClassName(ThreadStyles.STATUS);
        error = new Div();
        error.addClassName(ThreadStyles.ERROR);

        reasoningMarkdown = new Markdown();
        reasoningDetails = new Details(T.localized(THINKING_PROCESS), reasoningMarkdown);
        reasoningDetails.setWidthFull();
        reasoningDetails.setVisible(false);

        view = new ThreadView();

        VerticalLayout content = new VerticalLayout(reasoningDetails, status, error, view);
        content.setPadding(false);
        ScrollPanel scroll = new ScrollPanel();
        scroll.setSizeFull();
        scroll.add(content);

        layout.add(controls, scroll);
        layout.setFlexGrow(1, scroll);
        add(layout);

        getFooter().add(new Button(T.localized(CLOSE), e -> close()));
    }

    private boolean isRunning() {
        return running != null && !running.isCancelled();
    }

    /** Shows the current thread; {@code redraw} draws it from the start, else only what is new is added. */
    private void display(boolean redraw) {
        RedditThread thread = data.currentThread();
        int highlight = thread.getBatch() > 0 ? thread.getBatch() : -1;
        if (redraw) {
            view.show(thread, highlight);
        } else {
            view.sync(thread, highlight);
        }
        String reasoning = thread.getMetadata() != null ? thread.getMetadata().getReasoning() : "";
        reasoningMarkdown.setContent(StringUtils.defaultString(reasoning));
        reasoningDetails.setVisible(StringUtils.isNotBlank(reasoning));
        error.setText(StringUtils.defaultString(thread.getError()));
        error.setVisible(StringUtils.isNotBlank(thread.getError()));
        counterSpan.setText((data.getCurrent() + 1) + " / " + data.getThreads().size());
        updateControls();
    }

    private void updateControls() {
        boolean generating = isRunning();
        stopBtn.setEnabled(generating);
        moreBtn.setEnabled(!generating && data.currentThread().hasPost());
        leftBtn.setEnabled(!generating && data.getCurrent() > 0);
        rightBtn.setEnabled(!generating);
        if (generating) {
            int written = runTotal - remaining;
            status.setText(data.currentThread().hasPost()
                    ? T.localized(WRITING_COMMENTS).formatted(written, runTotal)
                    : T.localized(WRITING_THE_THREAD));
        }
        status.setVisible(generating);
        floating.setRunning(generating);
    }

    private void shiftLeft() {
        if (!isRunning() && data.getCurrent() > 0) {
            data.setCurrent(data.getCurrent() - 1);
            persist();
            display(true);
        }
    }

    private void shiftRight() {
        if (isRunning()) {
            return;
        }
        if (data.getCurrent() < data.getThreads().size() - 1) {
            data.setCurrent(data.getCurrent() + 1);
            persist();
            display(true);
        } else {
            data.getThreads().add(new RedditThread());
            data.setCurrent(data.getThreads().size() - 1);
            persist();
            startThread();
        }
    }

    private void stop() {
        if (isRunning()) {
            running.cancel();
        }
        running = null;
        display(false);
    }

    private ReviewerSetting setting() throws Exception {
        return reviewerService.resolveSetting(reviewerService.getSettings(), manuscript);
    }

    private void startThread() {
        try {
            RedditThread thread = data.currentThread();
            thread.getMetadata().setAdvancedInfo(options);
            runTotal = ThreadService.comments(setting(), options);
            remaining = runTotal;
            display(true);
            request();
        } catch (Exception e) {
            fail(e);
        }
    }

    private void generateMore() {
        if (isRunning() || !data.currentThread().hasPost()) {
            return;
        }
        try {
            RedditThread thread = data.currentThread();
            thread.setBatch(thread.getBatch() + 1);
            runTotal = ThreadService.batch(setting(), options);
            remaining = runTotal;
            // the comments of the last "more" are not new any more
            display(true);
            request();
        } catch (Exception e) {
            fail(e);
        }
    }

    /** Asks for the next comments of the run. */
    private void request() throws Exception {
        UI ui = UI.getCurrent();
        RedditThread thread = data.currentThread();
        thread.setError(null);
        ReviewerSetting setting = setting();
        AI ai = reviewerService.resolveAI(setting, manuscript);
        Protocol protocol = reviewerService.resolveProtocol(setting, manuscript);
        InferenceService service = inferenceServices.forAIOrThrow(ai);
        int count = Math.min(remaining, ThreadService.batch(setting, options));
        List<LLMChatMessage> payload = threadService.buildPayload(service, message, setting, options, thread, count);
        JsonNode schema = ThreadService.schema(thread);

        InferenceService.InferenceAsyncCallback callback = new InferenceService.InferenceAsyncCallback() {
            private final StringBuilder answer = new StringBuilder();
            private final StringBuilder reasoning = new StringBuilder();
            /** The thinking reaches the dialog at most every so often, with the text so far. */
            private final UIUpdateThrottle shownReasoning = new UIUpdateThrottle(ui);
            /** The comments read so far: reading a partial answer costs more, so less often. */
            private final UIUpdateThrottle shownPreview = new UIUpdateThrottle(ui, PREVIEW_MILLIS);

            @Override
            public synchronized void onChunk(InferenceService.InferenceAsyncController controller, InferenceService.ChunkType chunkType,
                                             String text) {
                if (chunkType == InferenceService.ChunkType.REASONING) {
                    String soFar = reasoning.append(text).toString();
                    shownReasoning.update(() -> {
                        thread.getMetadata().setReasoning(soFar);
                        reasoningMarkdown.setContent(soFar);
                        reasoningDetails.setVisible(true);
                    });
                } else {
                    String soFar = answer.append(text).toString();
                    shownPreview.update(() -> preview(thread, soFar));
                }
                controller.continueInference();
            }

            private synchronized String answer() {
                return answer.toString();
            }

            @Override
            public void onCompletion() {
                ui.access(() -> {
                    shownReasoning.flush();
                    shownPreview.cancel();
                    running = null;
                    finish(ui, thread, answer());
                    UIPushGuard.push(ui);
                });
            }

            @Override
            public void onCancel() {
                ui.access(() -> {
                    shownReasoning.cancel();
                    shownPreview.cancel();
                    running = null;
                    // what was written so far is dropped: the thread stays as it was before the request
                    display(true);
                    UIPushGuard.push(ui);
                });
            }

            @Override
            public void onError(Throwable exception) {
                ui.access(() -> {
                    shownReasoning.flush();
                    shownPreview.cancel();
                    running = null;
                    thread.setError(T.localized(ERROR_GENERATING_THREAD).formatted(InferenceErrors.messageOf(loc, exception)));
                    persist();
                    display(true);
                    new DesktopNotifier(ui).failed(ReviewerExtension.NOTIFY_REVIEW, false, manuscript.getName());
                    UIPushGuard.push(ui);
                });
            }

            @Override
            public boolean isDead() {
                return running != null && running.isCancelled();
            }
        };

        floating.setRunning(true);
        try (InferenceSession _ = InferenceSession.open("reviewer"); UsageContext _ = UsageContext.open(manuscript);
             Runs.Binding _ = floating.bind()) {
            try {
                running = service.stream(payload, protocol, schema, null, callback);
            } catch (UnsupportedOperationException e) {
                // a provider that takes no response schema: the prompt describes the format too
                running = service.stream(payload, protocol, callback);
            }
        }
        updateControls();
    }

    /** Shows what can be read of the answer so far, on a copy: the thread changes only when the answer is complete. */
    private void preview(RedditThread thread, String answer) {
        GeneratedThread partial = ThreadService.readPartial(thread, answer);
        if (partial == null) {
            return;
        }
        RedditThread copy = GSON.fromJson(GSON.toJson(thread), RedditThread.class);
        if (!copy.hasPost()) {
            ThreadService.setPost(copy, partial);
        }
        List<ThreadComment> added = ThreadService.merge(copy, partial.comments(), copy.getBatch());
        view.sync(copy, copy.getBatch() > 0 ? copy.getBatch() : -1);
        int written = runTotal - remaining + added.size();
        status.setText(T.localized(WRITING_COMMENTS).formatted(written, runTotal));
    }

    private void finish(UI ui, RedditThread thread, String answer) {
        List<ThreadComment> added;
        try {
            List<GeneratedComment> comments = ThreadService.read(thread, answer);
            added = ThreadService.merge(thread, comments, thread.getBatch());
        } catch (Exception e) {
            String why = e instanceof StructuredOutputException s && !s.getErrors().isEmpty() ? String.join("; ", s.getErrors())
                    : StringUtils.defaultIfBlank(e.getMessage(), e.toString());
            thread.setError(T.localized(ERROR_GENERATING_THREAD).formatted(why));
            persist();
            display(true);
            new DesktopNotifier(ui).failed(ReviewerExtension.NOTIFY_REVIEW, false, manuscript.getName());
            return;
        }
        remaining -= added.size();
        persist();
        if (!added.isEmpty() && remaining > 0) {
            display(false);
            try {
                request();
            } catch (Exception e) {
                fail(e);
            }
            return;
        }
        // drawn again: the preview of the last request may differ from the final answer
        display(true);
        new DesktopNotifier(ui).finished(ReviewerExtension.NOTIFY_REVIEW, false, manuscript.getName());
    }

    private void fail(Exception e) {
        if (running != null) {
            running.cancel();
            running = null;
        }
        data.currentThread().setError(T.localized(FAILED_TO_START_INFERENCE).formatted(e.getMessage()));
        UIUtils.internalServerError(loc, e);
        display(true);
    }
}
