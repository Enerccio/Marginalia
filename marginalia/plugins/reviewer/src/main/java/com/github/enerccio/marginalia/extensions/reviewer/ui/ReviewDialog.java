package com.github.enerccio.marginalia.extensions.reviewer.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.llm.commons.domain.model.impl.Protocol;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.inference.LLMChatMessage;
import com.github.enerccio.llm.commons.domain.service.run.Runs;
import com.github.enerccio.marginalia.extensions.reviewer.ReviewerExtension;
import com.github.enerccio.marginalia.extensions.reviewer.model.*;
import com.github.enerccio.marginalia.extensions.reviewer.service.ReviewerService;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.UIPushGuard;
import com.github.enerccio.llm.commons.ui.UIUpdateThrottle;
import com.github.enerccio.llm.commons.ui.widgets.DesktopNotifier;
import com.github.enerccio.llm.commons.ui.widgets.FloatingWindow;
import com.github.enerccio.llm.commons.ui.widgets.ScrollPanel;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.DetachEvent;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.markdown.Markdown;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.List;

import static com.github.enerccio.marginalia.extensions.reviewer.ReviewerLocalization.*;

@Configurable(preConstruction = true)
public class ReviewDialog extends Dialog {

    @Autowired
    private InferenceServices inferenceServices;

    @Autowired
    private Localization loc;

    private ChatMessage message;
    private Manuscript manuscript;
    private final ReviewerService reviewerService;

    private ReviewData reviewData;
    private AdvancedOptions pendingAdvancedOptions;

    private Button leftSwipeBtn;
    private Button rightSwipeBtn;
    private Span counterSpan;
    private Button stopContinueBtn;

    private Details reasoningDetails;
    private Markdown reasoningMarkdown;
    private Markdown reviewMarkdown;
    private TextArea reviewEditArea;

    private boolean editing = false;
    private CancellationToken isGenerating;
    // not modal: closing it while the model writes folds it into the corner, the review goes on
    private final FloatingWindow floating;

    public ReviewDialog(ReviewerService reviewerService,
            ChatMessage message,
            Manuscript manuscript,
            AdvancedOptions advancedOptions) {

        this.reviewerService = reviewerService;
        this.message = message;
        this.manuscript = manuscript;
        this.pendingAdvancedOptions = advancedOptions;

        setHeaderTitle(T.localized(MESSAGE_REVIEW));
        setWidth("min(900px, 80vw)");
        setHeight("80vh");
        floating = new FloatingWindow(this, ReviewerExtension.NOTIFY_REVIEW,
                () -> T.localized(MESSAGE_REVIEW) + " \u00b7 " + manuscript.getName(), this::toggleGeneration).container(manuscript);

        loadData();
        buildUI();

        if (reviewData.getReviews().get(reviewData.getCurrent()).getText().isEmpty()) {
            startGeneration();
        } else if (advancedOptions != null) {
            // the options were chosen for a new review
            newReview();
        } else {
            displayReview();
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        super.onDetach(detachEvent);
        // a window folded into the corner is detached too, and goes on; closed for good, it stops through toggleGeneration
        if (isGenerating != null && !floating.isLive()) {
            isGenerating.cancel();
        }
    }

    private void loadData() {
        reviewData = reviewerService.getReviewData(message);
        if (reviewData == null) {
            reviewData = new ReviewData();
            persistData();
        }
    }

    private void persistData() {
        try {
            message = reviewerService.saveReviewData(message, reviewData);
        } catch (Exception ignored) {}
    }

    private void buildUI() {
        VerticalLayout mainLayout = new VerticalLayout();
        mainLayout.setSizeFull();
        mainLayout.setPadding(false);

        HorizontalLayout controlsHeader = new HorizontalLayout();
        controlsHeader.setWidthFull();
        controlsHeader.setAlignItems(FlexComponent.Alignment.CENTER);

        stopContinueBtn = new Button(T.localized(STOP_GENERATING), e -> toggleGeneration());
        stopContinueBtn.setThemeName("error primary");

        leftSwipeBtn = new Button(Solid.CHEVRON_LEFT.create(), e -> shiftLeft());
        rightSwipeBtn = new Button(Solid.CHEVRON_RIGHT.create(), e -> shiftRight());
        counterSpan = new Span("0 / 0");

        controlsHeader.add(stopContinueBtn, UIUtils.voidComponent(), leftSwipeBtn, counterSpan, rightSwipeBtn);

        reasoningMarkdown = new Markdown();
        reasoningDetails = new Details(T.localized(THINKING_PROCESS), reasoningMarkdown);
        reasoningDetails.setWidthFull();
        reasoningDetails.setVisible(false);

        reviewMarkdown = new Markdown();
        reviewMarkdown.setWidthFull();
        reviewMarkdown.getElement().addEventListener("click", e -> toggleEdit());

        reviewEditArea = new TextArea();
        reviewEditArea.setSizeFull();
        reviewEditArea.setVisible(false);
        reviewEditArea.addBlurListener(e -> confirmEdit());

        ScrollPanel scrollPanel = new ScrollPanel();
        scrollPanel.setSizeFull();
        scrollPanel.add(new VerticalLayout(reasoningDetails, reviewMarkdown, reviewEditArea));

        mainLayout.add(controlsHeader, scrollPanel);
        mainLayout.setFlexGrow(1, scrollPanel);
        add(mainLayout);

        Button closeBtn = new Button(T.localized(CLOSE), e -> close());
        getFooter().add(closeBtn);
    }

    private void displayReview() {
        ReviewItem item = reviewData.getReviews().get(reviewData.getCurrent());

        if (item.getMetadata() != null && !item.getMetadata().getReasoning().isEmpty()) {
            reasoningMarkdown.setContent(item.getMetadata().getReasoning());
            reasoningDetails.setVisible(true);
        } else {
            reasoningDetails.setVisible(false);
        }

        reviewMarkdown.setContent(item.getText().isEmpty() ? T.localized(GENERATING_REVIEW_PLEASE_WAIT) : item.getText());
        counterSpan.setText((reviewData.getCurrent() + 1) + " / " + reviewData.getReviews().size());

        boolean generating = isGenerating != null && !isGenerating.isCancelled();
        stopContinueBtn.setEnabled(generating);
        floating.setRunning(generating);
    }

    private void shiftLeft() {
        if (reviewData.getCurrent() > 0) {
            reviewData.setCurrent(reviewData.getCurrent() - 1);
            persistData();
            displayReview();
        }
    }

    private void shiftRight() {
        if (reviewData.getCurrent() < reviewData.getReviews().size() - 1) {
            reviewData.setCurrent(reviewData.getCurrent() + 1);
            persistData();
            displayReview();
        } else {
            newReview();
        }
    }

    private void newReview() {
        reviewData.getReviews().add(new ReviewItem());
        reviewData.setCurrent(reviewData.getReviews().size() - 1);
        persistData();
        startGeneration();
    }

    private void toggleEdit() {
        if (isGenerating != null && !isGenerating.isCancelled()) return;
        editing = true;
        ReviewItem item = reviewData.getReviews().get(reviewData.getCurrent());
        reviewEditArea.setValue(item.getText());
        reviewMarkdown.setVisible(false);
        reviewEditArea.setVisible(true);
        reviewEditArea.focus();
    }

    private void confirmEdit() {
        if (!editing) return;
        ReviewItem item = reviewData.getReviews().get(reviewData.getCurrent());
        item.setText(reviewEditArea.getValue());
        persistData();
        reviewEditArea.setVisible(false);
        reviewMarkdown.setVisible(true);
        editing = false;
        displayReview();
    }

    private void toggleGeneration() {
        if (isGenerating != null && !isGenerating.isCancelled()) {
            isGenerating.cancel();
            displayReview();
        }
    }

    private void startGeneration() {
        if (isGenerating != null) {
            isGenerating.cancel();
        }
        displayReview();
        UI ui = UI.getCurrent();

        try {
            ReviewerSettings settings = reviewerService.getSettings();
            ReviewerSetting setting = reviewerService.resolveSetting(settings, manuscript);
            AI targetAi = reviewerService.resolveAI(setting, manuscript);
            Protocol targetProtocol = reviewerService.resolveProtocol(setting, manuscript);
            InferenceService service = inferenceServices.forAI(targetAi);

            AdvancedOptions opts = pendingAdvancedOptions != null ? pendingAdvancedOptions : new AdvancedOptions();

            List<LLMChatMessage> payload = reviewerService.buildChatCompletePrompts(service,
                    message, setting, opts);

            ReviewItem currentItem = reviewData.getReviews().get(reviewData.getCurrent());
            currentItem.getMetadata().setAdvancedInfo(opts);

            InferenceService.InferenceAsyncCallback reviewCallback = new InferenceService.InferenceAsyncCallback() {
                private final StringBuilder responseBuf = new StringBuilder();
                private final StringBuilder reasoningBuf = new StringBuilder();
                // the review is drawn at most every so often, with what has arrived so far
                private final UIUpdateThrottle shown = new UIUpdateThrottle(ui);

                @Override
                public synchronized void onChunk(InferenceService.InferenceAsyncController controller, InferenceService.ChunkType chunkType,
                                                 String text) {
                    if (chunkType == InferenceService.ChunkType.REASONING) {
                        reasoningBuf.append(text);
                    } else {
                        responseBuf.append(text);
                    }
                    String reasoning = reasoningBuf.toString();
                    String response = responseBuf.toString();
                    shown.update(() -> {
                        currentItem.getMetadata().setReasoning(reasoning);
                        currentItem.setText(response);
                        displayReview();
                    });
                    controller.continueInference();
                }

                @Override
                public void onCompletion() {
                    ui.access(() -> {
                        shown.flush();
                        isGenerating = null;
                        persistData();
                        displayReview();
                        new DesktopNotifier(ui).finished(ReviewerExtension.NOTIFY_REVIEW, false, manuscript.getName());
                        UIPushGuard.push(ui);
                    });
                }

                @Override
                public void onCancel() {
                    ui.access(() -> {
                        shown.flush();
                        isGenerating = null;
                        displayReview();
                        UIPushGuard.push(ui);
                    });
                }

                @Override
                public void onError(Throwable exception) {
                    ui.access(() -> {
                        shown.flush();
                        isGenerating = null;
                        currentItem.setText(T.localized(ERROR_GENERATING_REVIEW).formatted(InferenceErrors.messageOf(loc, exception)));
                        displayReview();
                        new DesktopNotifier(ui).failed(ReviewerExtension.NOTIFY_REVIEW, false, manuscript.getName());
                        UIPushGuard.push(ui);
                    });
                }

                @Override
                public boolean isDead() {
                    return isGenerating != null && isGenerating.isCancelled();
                }
            };
            floating.setRunning(true);
            try (InferenceSession _ = InferenceSession.open("reviewer"); UsageContext _ = UsageContext.open(manuscript);
                 Runs.Binding _ = floating.bind()) {
                isGenerating = service.stream(payload, targetProtocol, reviewCallback);
            }

        } catch (Exception e) {
            if (isGenerating != null) {
                isGenerating.cancel();
                isGenerating = null;
            }
            ReviewItem currentItem = reviewData.getReviews().get(reviewData.getCurrent());
            currentItem.setText(T.localized(FAILED_TO_START_INFERENCE).formatted(e.getMessage()));
            UIUtils.internalServerError(loc, e);
            displayReview();
        }
    }
}