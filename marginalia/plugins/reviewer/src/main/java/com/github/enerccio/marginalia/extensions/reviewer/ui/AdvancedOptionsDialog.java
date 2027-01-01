package com.github.enerccio.marginalia.extensions.reviewer.ui;

import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.llm.commons.domain.service.InferenceService;
import com.github.enerccio.llm.commons.domain.service.inference.LLMChatMessage;
import com.github.enerccio.marginalia.extensions.reviewer.model.AdvancedOptions;
import com.github.enerccio.marginalia.extensions.reviewer.model.ReviewerProfile;
import com.github.enerccio.marginalia.extensions.reviewer.model.ReviewerSetting;
import com.github.enerccio.marginalia.extensions.reviewer.model.ReviewerSettings;
import com.github.enerccio.marginalia.extensions.reviewer.service.ReviewerService;
import com.github.enerccio.marginalia.extensions.reviewer.service.ThreadService;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.widgets.DialogFocus;
import com.github.enerccio.llm.commons.ui.widgets.DialogShortcuts;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.github.enerccio.marginalia.extensions.reviewer.thread.RedditThread;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.List;
import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.reviewer.ReviewerLocalization.*;

@Configurable(preConstruction = true)
public class AdvancedOptionsDialog extends Dialog {
    private static final Gson gson = new GsonBuilder().create();

    @Autowired
    private Localization loc;

    private final AdvancedOptions options;
    private final ReviewerSetting setting;
    private final Manuscript manuscript;
    private final ReviewerService reviewerService;
    private final InferenceService inferenceService;
    private final ChatMessage targetMessage;

    private ReviewTemplateField promptArea;
    private Checkbox usePromptInfo;
    private Checkbox lorebookBox;
    private Checkbox summariesBox;
    private Checkbox originalTextBox;
    private IntegerField tokenLimitField;
    /** Options of a thread instead of a review: the thread prompt, the number of comments. */
    private final boolean thread;
    private IntegerField commentsField;
    private IntegerField batchField;
    private Span counter;

    public AdvancedOptionsDialog(ReviewerService reviewerService, InferenceService inferenceService, Manuscript manuscript,
                                 ReviewerSetting setting, ChatMessage targetMessage, AdvancedOptions existingOptions, boolean thread,
                                 Consumer<AdvancedOptions> onConfirm) throws Exception {
        this.reviewerService = reviewerService;
        this.setting = setting;
        this.manuscript = manuscript;
        this.inferenceService = inferenceService;
        this.targetMessage = targetMessage;
        this.thread = thread;
        this.options = existingOptions != null ? existingOptions : new AdvancedOptions();

        if (existingOptions == null) {
            options.setPrompt(thread ? setting.effectiveThread() : setting.effectiveRequest());
        }

        setHeaderTitle(T.localized(thread ? ADVANCED_THREAD_OPTIONS : ADVANCED_REVIEW_OPTIONS));
        setWidth("900px");

        VerticalLayout layout = new VerticalLayout();
        layout.setSpacing(true);

        ReviewerSettings settings = reviewerService.getSettings();
        ComboBox<ReviewerProfile> promptProfileCombo = new ComboBox<>(T.localized(PROMPT_FROM_PROFILE));
        promptProfileCombo.setWidthFull();
        promptProfileCombo.setAllowCustomValue(false);
        promptProfileCombo.setItemLabelGenerator(ReviewerProfile::name);
        promptProfileCombo.setItems(reviewerService.getProfiles(settings));

        promptArea = new ReviewTemplateField(T.localized(PROMPT_OVERRIDE), thread ? T.localized(THE_FORMAT_IS_ADDED) : null,
                thread ? setting.effectiveThread() : setting.effectiveRequest(), "160px");
        DialogFocus.onOpen(this, promptArea);
        promptArea.setValue(options.getPrompt() != null ? options.getPrompt() : "");
        promptArea.addValueChangeListener(event -> {
            if (event.isFromClient()) {
                refreshCount();
            }
        });

        // only the prompt of the profile is taken, its model and protocol are not
        promptProfileCombo.addValueChangeListener(e -> {
            if (e.isFromClient() && e.getValue() != null) {
                ReviewerSetting profile = settings.getSettings().get(e.getValue().name());
                if (profile != null) {
                    promptArea.setValue(thread ? profile.effectiveThread() : profile.effectiveRequest());
                    refreshCount();
                }
            }
        });

        usePromptInfo = new Checkbox(T.localized(USE_STANDARD_PROMPT_INFO), options.isUsePromptInfo());
        usePromptInfo.setTooltipText(T.localized(SEND_THE_PROMPT_OF_THE_PART));
        usePromptInfo.addValueChangeListener(e -> toggleFields(!e.getValue()));
        usePromptInfo.addValueChangeListener(event -> {
            if (event.isFromClient()) {
                refreshCount();
            }
        });

        counter = new Span("");
        counter.setWidthFull();

        HorizontalLayout optionsRow = new HorizontalLayout();
        optionsRow.setWidthFull();
        optionsRow.setAlignItems(Alignment.BASELINE);

        lorebookBox = new Checkbox(T.localized(INCLUDE_LOREBOOK), options.lorebook(setting));
        lorebookBox.setTooltipText(T.localized(LORE_MAY_SPOIL));
        lorebookBox.addValueChangeListener(event -> {
            if (event.isFromClient()) {
                refreshCount();
            }
        });

        summariesBox = new Checkbox(T.localized(WITH_SUMMARIES), options.summaries(setting));
        summariesBox.setTooltipText(T.localized(SEND_THE_SUMMARIES));
        summariesBox.addValueChangeListener(event -> {
            if (event.isFromClient()) {
                refreshCount();
            }
        });

        originalTextBox = new Checkbox(T.localized(SEND_ORIGINAL_TEXT), options.isOriginalText());
        // only a translator makes the stored text differ from what a model reads
        originalTextBox.setVisible(reviewerService.hasModelTextTransformers());
        originalTextBox.setTooltipText(T.localized(SEND_THE_TEXT_AS_STORED));
        originalTextBox.addValueChangeListener(event -> {
            if (event.isFromClient()) {
                refreshCount();
            }
        });

        tokenLimitField = new IntegerField(T.localized(TOKEN_LIMIT));
        tokenLimitField.setValue(reviewerService.getTokenLimit(setting, manuscript));
        tokenLimitField.addValueChangeListener(event -> {
            if (event.isFromClient()) {
                refreshCount();
            }
        });

        optionsRow.add(lorebookBox, summariesBox, originalTextBox, tokenLimitField);

        layout.add(promptProfileCombo, promptArea, usePromptInfo, counter, optionsRow);
        if (thread) {
            commentsField = new IntegerField(T.localized(COMMENTS_IN_A_THREAD));
            commentsField.setMin(1);
            commentsField.setMax(ThreadService.MAX_COMMENTS);
            commentsField.setStepButtonsVisible(true);
            commentsField.setValue(ThreadService.comments(setting, options));
            batchField = new IntegerField(T.localized(COMMENTS_PER_REQUEST));
            batchField.setMin(1);
            batchField.setMax(ThreadService.MAX_BATCH);
            batchField.setStepButtonsVisible(true);
            batchField.setValue(ThreadService.batch(setting, options));
            batchField.setTooltipText(T.localized(GENERATE_MORE_ASKS_FOR));
            HorizontalLayout threadRow = new HorizontalLayout(commentsField, batchField);
            threadRow.setWidthFull();
            layout.add(threadRow);
        }
        add(layout);

        toggleFields(!usePromptInfo.getValue());
        refreshCount();

        Button generateBtn = new Button(T.localized(GENERATE), e -> {
            saveState();
            close();
            onConfirm.accept(options);
        });
        generateBtn.setThemeName("primary");

        Button cancelBtn = new Button(T.localized(CANCEL), e -> close());

        getFooter().add(cancelBtn, generateBtn);
        DialogShortcuts.submitWith(generateBtn, promptArea, tokenLimitField, commentsField, batchField);
    }

    private void refreshCount() {
        counter.setText("");
        if (!usePromptInfo.getValue() && !promptArea.isInvalid()) {
            try {
                saveState();
                List<LLMChatMessage> prompt = thread
                        ? new ThreadService(reviewerService).buildPayload(inferenceService, targetMessage, setting, options,
                                new RedditThread(), ThreadService.batch(setting, options))
                        : reviewerService.buildChatCompletePrompts(inferenceService, targetMessage, setting, options);
                String text = gson.toJson(prompt);
                counter.setText(T.localized(TOTAL_TOKENS).formatted(inferenceService.countTokensApprox(text)));
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        }
    }

    private void toggleFields(boolean enabled) {
        lorebookBox.setEnabled(enabled);
        summariesBox.setEnabled(enabled);
        tokenLimitField.setEnabled(enabled);
    }

    private void saveState() {
        try {
            options.setPrompt(promptArea.getValue());
            options.setUsePromptInfo(usePromptInfo.getValue());
            options.setLorebook(lorebookBox.getValue());
            options.setSummaries(summariesBox.getValue());
            options.setOriginalText(originalTextBox.getValue());
            options.setTokenLimit(tokenLimitField.getValue() != null ? tokenLimitField.getValue() :
                    reviewerService.getTokenLimit(setting, manuscript));
            if (thread) {
                options.setThreadComments(commentsField.getValue());
                options.setThreadBatch(batchField.getValue());
            }

        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }
}