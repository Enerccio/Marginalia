package com.github.enerccio.marginalia.extensions.reviewer.ui;

import com.github.enerccio.marginalia.extensions.UserSettingsForm;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.domain.model.impl.Protocol;
import com.github.enerccio.marginalia.extensions.reviewer.model.ReviewerSetting;
import com.github.enerccio.marginalia.extensions.reviewer.model.ReviewerSettings;
import com.github.enerccio.marginalia.extensions.reviewer.service.ReviewerService;
import com.github.enerccio.marginalia.extensions.reviewer.service.ThreadService;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.widgets.DialogFocus;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.checkbox.Checkbox;
import org.apache.commons.lang3.StringUtils;
import com.vaadin.flow.component.textfield.TextField;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.ArrayList;
import java.util.List;

import static com.github.enerccio.marginalia.extensions.reviewer.ReviewerLocalization.*;

@Configurable(preConstruction = true)
public class ReviewerSettingsForm extends VerticalLayout implements UserSettingsForm {

    public static final String DEFAULT_PROFILE = "_Default";

    @Autowired
    private Localization loc;

    private final ReviewerService reviewerService;

    private ComboBox<String> profileCombo;
    private Button newProfileBtn;
    private Button renameProfileBtn;
    private Button deleteProfileBtn;

    private ComboBox<AI> overrideModelCombo;
    private ComboBox<Protocol> overrideProtocolCombo;
    private ReviewTemplateField systemArea;
    private ReviewTemplateField summariesArea;
    private ReviewTemplateField storyArea;
    private ReviewTemplateField requestArea;
    private ReviewTemplateField threadArea;
    private Checkbox lorebookBox;
    private Checkbox summariesBox;
    private IntegerField threadCommentsField;
    private IntegerField threadBatchField;

    private ReviewerSettings settings;
    private String currentProfileName;

    public ReviewerSettingsForm(ReviewerService reviewerService) {
        this.reviewerService = reviewerService;

        setWidthFull();
        setPadding(true);
        setSpacing(true);

        buildForm();
        refresh();
    }

    private void buildForm() {
        HorizontalLayout profileLayout = new HorizontalLayout();
        profileLayout.setWidthFull();
        profileLayout.setAlignItems(FlexComponent.Alignment.BASELINE);

        profileCombo = new ComboBox<>(T.localized(PROFILE));
        profileCombo.setWidthFull();
        profileCombo.setAllowCustomValue(false);
        profileCombo.addValueChangeListener(e -> {
            if (e.isFromClient() && e.getValue() != null && !e.getValue().equals(currentProfileName)) {
                saveCurrentFieldsToProfile();
                currentProfileName = e.getValue();
                settings.setDefaultSetting(currentProfileName);
                loadProfileFields(currentProfileName);
                updateProfileButtonsState();
            }
        });

        newProfileBtn = new Button(T.localized(NEW), e -> createNewProfile());
        renameProfileBtn = new Button(T.localized(RENAME), e -> renameCurrentProfile());
        deleteProfileBtn = new Button(T.localized(DELETE), e -> deleteCurrentProfile());

        profileLayout.add(profileCombo, newProfileBtn, renameProfileBtn, deleteProfileBtn);
        profileLayout.setFlexGrow(1, profileCombo);

        FormLayout formLayout = new FormLayout();
        formLayout.setWidthFull();

        overrideModelCombo = new ComboBox<>(T.localized(REVIEWER_MODEL_DEFAULT_MANUSCRIPT));
        overrideModelCombo.setWidthFull();
        overrideModelCombo.setItemLabelGenerator(AI::getName);
        overrideModelCombo.setClearButtonVisible(true);

        overrideProtocolCombo = new ComboBox<>(T.localized(REVIEWER_PROTOCOL_DEFAULT_MANUSCRIPT));
        overrideProtocolCombo.setWidthFull();
        overrideProtocolCombo.setItemLabelGenerator(Protocol::getName);
        overrideProtocolCombo.setClearButtonVisible(true);

        formLayout.add(overrideModelCombo, overrideProtocolCombo);

        lorebookBox = new Checkbox(T.localized(INCLUDE_LOREBOOK));
        lorebookBox.setTooltipText(T.localized(LORE_MAY_SPOIL));
        summariesBox = new Checkbox(T.localized(WITH_SUMMARIES));
        summariesBox.setTooltipText(T.localized(SEND_THE_SUMMARIES));
        HorizontalLayout contents = new HorizontalLayout(lorebookBox, summariesBox);

        systemArea = new ReviewTemplateField(T.localized(SYSTEM_PROMPT_TEMPLATE), null, ReviewerSetting.DEFAULT_SYSTEM, "200px");
        summariesArea = new ReviewTemplateField(T.localized(SUMMARIES_TEMPLATE), T.localized(NOT_SENT_WHEN_EMPTY),
                ReviewerSetting.DEFAULT_SUMMARIES, "140px");
        storyArea = new ReviewTemplateField(T.localized(STORY_TEMPLATE), null, ReviewerSetting.DEFAULT_STORY, "180px");
        requestArea = new ReviewTemplateField(T.localized(REVIEW_REQUEST_TEMPLATE), null, ReviewerSetting.DEFAULT_REQUEST, "160px");
        threadArea = new ReviewTemplateField(T.localized(THREAD_REQUEST_TEMPLATE), T.localized(THE_FORMAT_IS_ADDED),
                ReviewerSetting.DEFAULT_THREAD, "160px");

        threadCommentsField = new IntegerField(T.localized(COMMENTS_IN_A_THREAD));
        threadCommentsField.setMin(1);
        threadCommentsField.setMax(ThreadService.MAX_COMMENTS);
        threadCommentsField.setStepButtonsVisible(true);
        threadBatchField = new IntegerField(T.localized(COMMENTS_PER_REQUEST));
        threadBatchField.setMin(1);
        threadBatchField.setMax(ThreadService.MAX_BATCH);
        threadBatchField.setStepButtonsVisible(true);
        threadBatchField.setTooltipText(T.localized(GENERATE_MORE_ASKS_FOR));
        HorizontalLayout threadCounts = new HorizontalLayout(threadCommentsField, threadBatchField);
        threadCounts.setWidthFull();

        add(profileLayout, formLayout, contents, systemArea, summariesArea, storyArea, requestArea, threadArea, threadCounts);
    }

    @Override
    public void refresh() {
        try {
            settings = reviewerService.getSettings();
            if (settings == null) {
                settings = reviewerService.createDefault();
            }
            if (settings.getSettings().isEmpty()) {
                settings.getSettings().put(DEFAULT_PROFILE, new ReviewerSetting());
            }

            List<String> profileNames = new ArrayList<>(settings.getSettings().keySet());
            profileCombo.setItems(profileNames);

            String activeProfile = settings.getDefaultSetting();
            if (activeProfile == null || !settings.getSettings().containsKey(activeProfile)) {
                activeProfile = settings.getSettings().containsKey(DEFAULT_PROFILE)
                        ? DEFAULT_PROFILE
                        : profileNames.get(0);
                settings.setDefaultSetting(activeProfile);
            }

            currentProfileName = activeProfile;
            profileCombo.setValue(currentProfileName);

            overrideModelCombo.setItems(reviewerService.getAvailableAiModels());
            overrideProtocolCombo.setItems(reviewerService.getAvailableProtocols());

            loadProfileFields(currentProfileName);
            updateProfileButtonsState();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    private void loadProfileFields(String profileName) {
        if (settings == null || profileName == null) return;
        ReviewerSetting profileSetting = settings.getSettings().get(profileName);
        if (profileSetting == null) {
            profileSetting = new ReviewerSetting();
            settings.getSettings().put(profileName, profileSetting);
        }

        try {
            if (profileSetting.getSelectedAiId() != null) {
                AI validAi = reviewerService.findAi(profileSetting.getSelectedAiId());
                overrideModelCombo.setValue(validAi != null && !validAi.isDeleted() ? validAi : null);
            } else {
                overrideModelCombo.setValue(null);
            }

            if (profileSetting.getSelectedProtocolId() != null) {
                Protocol validProtocol = reviewerService.findProtocol(profileSetting.getSelectedProtocolId());
                overrideProtocolCombo.setValue(validProtocol != null && !validProtocol.isDeleted() ? validProtocol : null);
            } else {
                overrideProtocolCombo.setValue(null);
            }
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }

        systemArea.setValue(StringUtils.defaultString(profileSetting.getSystemTemplate()));
        summariesArea.setValue(StringUtils.defaultString(profileSetting.getSummariesTemplate()));
        storyArea.setValue(StringUtils.defaultString(profileSetting.getStoryTemplate()));
        requestArea.setValue(StringUtils.defaultString(profileSetting.getRequestTemplate()));
        threadArea.setValue(StringUtils.defaultString(profileSetting.getThreadTemplate()));
        lorebookBox.setValue(profileSetting.isLorebook());
        summariesBox.setValue(profileSetting.isSummaries());
        threadCommentsField.setValue(ThreadService.comments(profileSetting, null));
        threadBatchField.setValue(ThreadService.batch(profileSetting, null));
    }

    private void saveCurrentFieldsToProfile() {
        if (settings == null || currentProfileName == null) return;
        ReviewerSetting profileSetting = settings.getSettings().get(currentProfileName);
        if (profileSetting == null) {
            profileSetting = new ReviewerSetting();
            settings.getSettings().put(currentProfileName, profileSetting);
        }

        AI selectedAi = overrideModelCombo.getValue();
        profileSetting.setSelectedAiId(selectedAi != null ? selectedAi.getId() : null);

        Protocol selectedProtocol = overrideProtocolCombo.getValue();
        profileSetting.setSelectedProtocolId(selectedProtocol != null ? selectedProtocol.getId() : null);

        profileSetting.setSystemTemplate(systemArea.getValue());
        profileSetting.setSummariesTemplate(summariesArea.getValue());
        profileSetting.setStoryTemplate(storyArea.getValue());
        profileSetting.setRequestTemplate(requestArea.getValue());
        profileSetting.setThreadTemplate(threadArea.getValue());
        profileSetting.setLorebook(lorebookBox.getValue());
        profileSetting.setSummaries(summariesBox.getValue());
        if (threadCommentsField.getValue() != null) {
            profileSetting.setThreadComments(Math.clamp(threadCommentsField.getValue(), 1, ThreadService.MAX_COMMENTS));
        }
        if (threadBatchField.getValue() != null) {
            profileSetting.setThreadBatch(Math.clamp(threadBatchField.getValue(), 1, ThreadService.MAX_BATCH));
        }
    }

    private void updateProfileButtonsState() {
        boolean isDefault = DEFAULT_PROFILE.equalsIgnoreCase(currentProfileName);
        renameProfileBtn.setEnabled(!isDefault);
        deleteProfileBtn.setEnabled(!isDefault);
    }

    private void createNewProfile() {
        Dialog dialog = new Dialog();
        dialog.setHeaderTitle(T.localized(NEW_PROFILE));

        TextField nameField = new TextField(T.localized(PROFILE_NAME));
        nameField.setWidthFull();
        DialogFocus.onOpen(dialog, nameField);

        VerticalLayout dialogLayout = new VerticalLayout(nameField);
        dialogLayout.setPadding(false);
        dialog.add(dialogLayout);

        Button createBtn = new Button(T.localized(CREATE), e -> {
            String name = nameField.getValue() != null ? nameField.getValue().trim() : "";
            if (name.isEmpty()) {
                Notification.error(T.localized(PROFILE_NAME_CANNOT_BE_EMPTY));
                return;
            }
            if (settings.getSettings().containsKey(name)) {
                Notification.error(T.localized(PROFILE_ALREADY_EXISTS));
                return;
            }

            saveCurrentFieldsToProfile();

            ReviewerSetting newSetting = new ReviewerSetting();
            settings.getSettings().put(name, newSetting);
            currentProfileName = name;
            settings.setDefaultSetting(name);

            profileCombo.setItems(new ArrayList<>(settings.getSettings().keySet()));
            profileCombo.setValue(name);
            loadProfileFields(name);
            updateProfileButtonsState();

            dialog.close();
        });
        createBtn.setThemeName("primary");

        Button cancelBtn = new Button(T.localized(CANCEL), e -> dialog.close());

        dialog.getFooter().add(cancelBtn, createBtn);
        dialog.open();
    }

    private void renameCurrentProfile() {
        if (DEFAULT_PROFILE.equalsIgnoreCase(currentProfileName)) {
            Notification.error(T.localized(CANNOT_RENAME_PROFILE).formatted(DEFAULT_PROFILE));
            return;
        }

        Dialog dialog = new Dialog();
        dialog.setHeaderTitle(T.localized(RENAME_PROFILE));

        TextField nameField = new TextField(T.localized(NEW_PROFILE_NAME));
        nameField.setWidthFull();
        DialogFocus.onOpen(dialog, nameField);
        nameField.setValue(currentProfileName != null ? currentProfileName : "");

        VerticalLayout dialogLayout = new VerticalLayout(nameField);
        dialogLayout.setPadding(false);
        dialog.add(dialogLayout);

        Button renameBtn = new Button(T.localized(RENAME), e -> {
            String newName = nameField.getValue() != null ? nameField.getValue().trim() : "";
            if (newName.isEmpty()) {
                Notification.error(T.localized(PROFILE_NAME_CANNOT_BE_EMPTY));
                return;
            }
            if (newName.equals(currentProfileName)) {
                dialog.close();
                return;
            }
            if (settings.getSettings().containsKey(newName)) {
                Notification.error(T.localized(PROFILE_ALREADY_EXISTS));
                return;
            }

            saveCurrentFieldsToProfile();

            ReviewerSetting profileSetting = settings.getSettings().remove(currentProfileName);
            if (profileSetting == null) {
                profileSetting = new ReviewerSetting();
            }

            settings.getSettings().put(newName, profileSetting);
            currentProfileName = newName;
            settings.setDefaultSetting(newName);

            profileCombo.setItems(new ArrayList<>(settings.getSettings().keySet()));
            profileCombo.setValue(newName);
            updateProfileButtonsState();

            dialog.close();
        });
        renameBtn.setThemeName("primary");

        Button cancelBtn = new Button(T.localized(CANCEL), e -> dialog.close());

        dialog.getFooter().add(cancelBtn, renameBtn);
        dialog.open();
    }

    private void deleteCurrentProfile() {
        if (DEFAULT_PROFILE.equalsIgnoreCase(currentProfileName)) {
            Notification.error(T.localized(CANNOT_DELETE_PROFILE).formatted(DEFAULT_PROFILE));
            return;
        }

        settings.getSettings().remove(currentProfileName);

        String fallbackProfile = DEFAULT_PROFILE;
        if (!settings.getSettings().containsKey(fallbackProfile) && !settings.getSettings().isEmpty()) {
            fallbackProfile = settings.getSettings().firstKey();
        } else if (settings.getSettings().isEmpty()) {
            settings.getSettings().put(DEFAULT_PROFILE, new ReviewerSetting());
        }

        currentProfileName = fallbackProfile;
        settings.setDefaultSetting(currentProfileName);

        profileCombo.setItems(new ArrayList<>(settings.getSettings().keySet()));
        profileCombo.setValue(currentProfileName);
        loadProfileFields(currentProfileName);
        updateProfileButtonsState();
    }

    /** Stores the values of the form into the user's settings, as the settings page saves. */
    @Override
    public void save(UserSetting userSetting) {
        reviewerService.saveSettings(save(), userSetting);
    }

    public ReviewerSettings save() {
        if (settings == null) {
            settings = reviewerService.createDefault();
        }
        if (currentProfileName == null) {
            currentProfileName = DEFAULT_PROFILE;
        }

        saveCurrentFieldsToProfile();
        settings.setDefaultSetting(currentProfileName);
        return settings;
    }
}