package com.github.enerccio.marginalia.ui.workspace.parts;

import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.marginalia.Defaults;
import com.github.enerccio.llm.commons.bound.SessionPoint;
import com.github.enerccio.marginalia.domain.collections.WebhookFormat;
import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.llm.commons.domain.model.impl.Protocol;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.llm.commons.domain.security.model.User;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.marginalia.domain.service.BackupService.BackupStrategy;
import com.github.enerccio.marginalia.domain.templates.*;
import com.github.enerccio.llm.commons.domain.templates.*;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.loc.LocalizationKey;
import com.github.enerccio.llm.commons.loc.Language;
import com.github.enerccio.marginalia.loc.MarginaliaLocalization;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.JavascriptLibrary;
import com.github.enerccio.llm.commons.ui.LLMInteract;
import com.github.enerccio.llm.commons.ui.LLMInteraction;
import com.github.enerccio.llm.commons.ui.components.ApiKeysView;
import com.github.enerccio.llm.commons.ui.components.TagsView;
import com.github.enerccio.marginalia.ui.dialogs.LorebookImportDialog;
import com.github.enerccio.marginalia.ui.exports.ExportSettingsEditor;
import com.github.enerccio.llm.commons.ui.notifications.NotificationSettingsEditor;
import com.github.enerccio.llm.commons.ui.shortcuts.KeyBindings;
import com.github.enerccio.llm.commons.ui.shortcuts.KeyBindingsEditor;
import com.github.enerccio.marginalia.ui.styles.PartStyleEditor;
import com.github.enerccio.marginalia.ui.widgets.*;
import com.github.enerccio.llm.commons.ui.widgets.*;
import com.github.enerccio.marginalia.ui.workspace.Workspace;
import com.github.enerccio.marginalia.ui.workspace.WorkspaceComponent;
import com.github.enerccio.llm.commons.utils.AttributeMerge;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentUtil;
import com.vaadin.flow.component.HasValue;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.accordion.Accordion;
import com.vaadin.flow.component.accordion.AccordionPanel;
import com.github.enerccio.marginalia.extensions.UserSettingsForm;
import com.github.enerccio.llm.commons.ui.widgets.UserExtensionAccordion;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.popover.Popover;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.TabSheet;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.server.streams.UploadHandler;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.io.File;
import java.nio.file.Files;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

@Configurable
@Extendable
public class UserPart implements WorkspaceComponent {

    private static final Logger log = LoggerFactory.getLogger(UserPart.class);

    private static final String CHANGE_TRACKED_KEY = UserPart.class.getName() + ".changeTracked";

    @Autowired
    private SessionPoint sessionPoint;

    @Autowired
    private MarginaliaLocalization loc;

    @Autowired
    private SettingService settingService;

    @Autowired
    private AIService aiService;

    @Autowired
    private ProtocolService protocolService;

    @Autowired
    private TemplateService templateService;

    @Autowired
    private BackupService backupService;

    @Autowired
    private AgentService agentService;

    @Autowired
    private ManuscriptService manuscriptService;

    @Autowired
    private AgentWebhookService agentWebhookService;

    @Autowired
    private PartStyleService partStyleService;

    @Autowired
    private ExporterService exporterService;

    @Autowired
    private ExportSettingsService exportSettingsService;

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private StatisticsPolicyService statisticsPolicyService;

    @Autowired
    private User currentUser;

    private final Workspace workspace;

    private VerticalLayout mainLayout;
    private TabSheet tabSheet;
    protected Span unsavedChangesSpan;
    protected Button discardButton;

    // Tab 1 fields
    private ComboBox<AI> defaultModelCombo;
    private ComboBox<Protocol> defaultProtocolCombo;
    private ComboBox<AI> defaultAnnotateModelCombo;
    private ComboBox<Protocol> defaultAnnotateProtocolCombo;
    private ComboBox<BackupStrategy> backupStrategyCombo;
    private IntegerField backupStrategyValueField;
    private IntegerField storyPartsLimitField;
    private IntegerField pauseMinutesField;
    private IntegerField dailyGoalWordsField;
    private IntegerField dailyGoalMinutesField;
    private Checkbox statisticsRecordingBox;
    private IntegerField statisticsKeepMonthsField;
    private HistoryLimitField historyLimitField;
    // the message to a URL when an agent needs the user, for users who may use agents
    private TextField agentWebhookUrlField;
    private ComboBox<WebhookFormat> agentWebhookFormatCombo;
    private Checkbox agentWebhookAlwaysBox;
    private Button agentWebhookTestButton;

    // Tab 2 fields
    private ComboBox<Language> promptLanguageCombo;
    private TextAreaPopoverComponent masterTemplateField;
    private TextFieldPopOverComponent defaultPovField;
    private TextFieldPopOverComponent defaultTenseField;
    private TextAreaPopoverComponent defaultStyleField;
    private TextAreaPopoverComponent defaultUserPromptField;
    private TextAreaPopoverComponent defaultSummaryPromptField;
    private TextAreaPopoverComponent defaultMetaSummaryPromptField;
    private TextAreaPopoverComponent defaultRedraftSystemPromptField;
    private TextAreaPopoverComponent defaultRedraftPromptField;
    private TextArea defaultRedraftShorterField;
    private TextArea defaultRedraftLongerField;
    private TextAreaPopoverComponent defaultAnnotateSystemPromptField;
    private TextAreaPopoverComponent defaultAnnotatePromptField;
    private TextAreaPopoverComponent defaultImpersonatePromptField;
    private TextArea defaultAnnotateInstructionsField;
    private TextAreaPopoverComponent defaultAgentPromptField;
    private TextArea defaultAgentInstructionsField;
    private TextAreaPopoverComponent defaultAgentCompactionPromptField;

    // Tab 3 Tags, not a setting: acts at once, outside of the save and discard of the part
    private TagsView tagsView;

    // Tab 4 Keyboard shortcuts
    private KeyBindingsEditor keyBindingsEditor;

    // Styles: the editor saves and discards with the page
    private PartStyleEditor stylesEditor;

    // Exports: the style and the templates of each format, saved and discarded with the page like the styles
    private ExportSettingsEditor exportsEditor;

    // Notifications: the switch and the list of what notifies, saved and discarded with the page like the styles
    private NotificationSettingsEditor notificationsEditor;

    // Phrase watch list: the annotation templates and the user's phrases, saved and discarded with the page like the styles
    private AnnotationTemplatesEditor annotationTemplatesEditor;
    private WatchedPhrasesEditor watchedPhrasesEditor;

    // Tab 5 Extensions
    @PublicAPI(from = "1.1.0", type = Accordion.class)
    private Accordion extensionSettings;

    @PublicAPI(from = "1.1.0", type = UserSetting.class)
    private UserSetting userSetting;

    // true while refresh() (and the extension decorators around it) fills the fields
    private boolean loading;
    private boolean changed;

    public UserPart(Workspace workspace) {
        this.workspace = workspace;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = String.class))
    public String getName() {
        return loc.getValue(M_L.LABEL_SETTINGS);
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = Component.class),
            locals = {@APILocals(name = "headerLayout", type = Component.class),
                    @APILocals(name = "defaultsFormLayout", type = FormLayout.class),
                    @APILocals(name = "templatesFormLayout", type = FormLayout.class)})
    @Override
    public Component create() throws Exception {
        mainLayout = new VerticalLayout();
        mainLayout.setSizeFull();
        mainLayout.setPadding(true);
        mainLayout.setSpacing(true);

        Component headerLayout = createHeader();

        createFields();

        tabSheet = new TabSheet();
        tabSheet.setSizeFull();
        tabSheet.addClassName(CssStyles.MIN_HEIGHT_0);

        FormLayout defaultsFormLayout = new FormLayout();
        defaultsFormLayout.setWidthFull();
        defaultsFormLayout.add(defaultModelCombo, defaultProtocolCombo);
        defaultsFormLayout.add(defaultAnnotateModelCombo, defaultAnnotateProtocolCombo);
        defaultsFormLayout.add(new HorizontalLayout(backupStrategyCombo, backupStrategyValueField));
        defaultsFormLayout.add(storyPartsLimitField);
        defaultsFormLayout.add(pauseMinutesField);
        defaultsFormLayout.add(historyLimitField);
        defaultsFormLayout.add(dailyGoalWordsField, dailyGoalMinutesField);
        defaultsFormLayout.add(statisticsRecordingBox, statisticsKeepMonthsField);
        defaultsFormLayout.add(agentWebhookUrlField, 2);
        defaultsFormLayout.add(agentWebhookFormatCombo, agentWebhookAlwaysBox);
        defaultsFormLayout.add(agentWebhookTestButton, 2);

        tabSheet.add(loc.getValue(L.LABEL_GENERAL_SETTINGS), defaultsFormLayout);

        FormLayout templatesFormLayout = new FormLayout();
        templatesFormLayout.setWidthFull();
        templatesFormLayout.addClassName(CssStyles.FORM_PADDING_BOTTOM);

        templatesFormLayout.add(promptLanguageCombo);
        templatesFormLayout.setColspan(promptLanguageCombo, 2);

        templatesFormLayout.add(masterTemplateField);
        templatesFormLayout.setColspan(masterTemplateField, 2);

        templatesFormLayout.add(defaultPovField, defaultTenseField);

        templatesFormLayout.add(defaultStyleField);
        templatesFormLayout.setColspan(defaultStyleField, 2);

        templatesFormLayout.add(defaultUserPromptField);
        templatesFormLayout.setColspan(defaultUserPromptField, 2);

        templatesFormLayout.add(defaultSummaryPromptField);
        templatesFormLayout.setColspan(defaultSummaryPromptField, 2);

        templatesFormLayout.add(defaultMetaSummaryPromptField);
        templatesFormLayout.setColspan(defaultMetaSummaryPromptField, 2);

        templatesFormLayout.add(defaultRedraftSystemPromptField);
        templatesFormLayout.setColspan(defaultRedraftSystemPromptField, 2);
        templatesFormLayout.add(defaultRedraftPromptField);
        templatesFormLayout.setColspan(defaultRedraftPromptField, 2);
        templatesFormLayout.add(defaultRedraftShorterField);
        templatesFormLayout.setColspan(defaultRedraftShorterField, 2);
        templatesFormLayout.add(defaultRedraftLongerField);
        templatesFormLayout.setColspan(defaultRedraftLongerField, 2);
        templatesFormLayout.add(defaultAnnotateSystemPromptField);
        templatesFormLayout.setColspan(defaultAnnotateSystemPromptField, 2);
        templatesFormLayout.add(defaultAnnotatePromptField);
        templatesFormLayout.setColspan(defaultAnnotatePromptField, 2);
        templatesFormLayout.add(defaultAnnotateInstructionsField);
        templatesFormLayout.setColspan(defaultAnnotateInstructionsField, 2);
        templatesFormLayout.add(defaultImpersonatePromptField);
        templatesFormLayout.setColspan(defaultImpersonatePromptField, 2);

        templatesFormLayout.add(defaultAgentPromptField);
        templatesFormLayout.setColspan(defaultAgentPromptField, 2);

        templatesFormLayout.add(defaultAgentInstructionsField);
        templatesFormLayout.setColspan(defaultAgentInstructionsField, 2);

        templatesFormLayout.add(defaultAgentCompactionPromptField);
        templatesFormLayout.setColspan(defaultAgentCompactionPromptField, 2);

        tabSheet.add(loc.getValue(M_L.LABEL_TEMPLATES), templatesFormLayout);

        tabSheet.add(loc.getValue(M_L.LABEL_STYLES), createStylesTab());

        tabSheet.add(loc.getValue(M_L.LABEL_EXPORTS), createExportsTab());

        tagsView = new TagsView();
        tabSheet.add(loc.getValue(M_L.LABEL_TAGS), tagsView);

        tabSheet.add(loc.getValue(M_L.LABEL_KEYBOARD_SHORTCUTS), createShortcutsTab());

        tabSheet.add(loc.getValue(M_L.LABEL_NOTIFICATIONS), createNotificationsTab());

        tabSheet.add(loc.getValue(M_L.LABEL_PHRASE_WATCH), createPhraseWatchTab());

        // the keys are stored at once, not by the Save of the settings
        tabSheet.add(loc.getValue(M_L.LABEL_API_KEYS), new ApiKeysView());

        // the panels of the extensions' UserExtensionContainer, followed while the settings are open (extensions that still decorate
        // refresh() and add their panel to this accordion keep working); all closed, the user opens the one wanted
        extensionSettings = new UserExtensionAccordion();
        extensionSettings.setSizeFull();
        // the accordion builds its panels when its tab is first shown (after the page started to track its fields): their fields are
        // tracked then; the accordion's own attach listener, which builds them, runs first
        extensionSettings.addAttachListener(e -> e.getUI().beforeClientResponse(extensionSettings, ctx -> trackAllChanges()));
        tabSheet.add(loc.getValue(M_L.LABEL_EXTENSION_SETTINGS), extensionSettings);

        mainLayout.add(headerLayout, tabSheet);
        mainLayout.setFlexGrow(1, tabSheet);

        refresh();

        return mainLayout;
    }

    /**
     * The text styles of the books: the editor of the styles. It keeps its changes in memory and tells this part (which locks the
     * navigation); {@link #save} stores them and {@link #refresh} (the discard) reloads them. Its fields are not tracked by
     * {@link #trackChanges}, which would also count the editor filling them.
     */
    @PublicAPI(from = "1.6.0",
            returns = @APIReturn(type = Component.class),
            locals = {@APILocals(name = "layout", type = VerticalLayout.class),
                    @APILocals(name = "help", type = Span.class),
                    @APILocals(name = "editor", type = PartStyleEditor.class)})
    private Component createStylesTab() {
        VerticalLayout layout = new VerticalLayout();
        layout.setPadding(false);
        layout.setSizeFull();
        Span help = new Span(loc.getValue(M_L.HELP_STYLES));
        help.addClassName(CssStyles.TEXT_SECONDARY);
        PartStyleEditor editor = new PartStyleEditor(loc, partStyleService);
        editor.setOnChange(() -> {
            if (!loading) {
                setChanged(true);
            }
        });
        stylesEditor = editor;
        layout.add(help, editor);
        layout.setFlexGrow(1, editor);
        return layout;
    }

    /**
     * The exports: the style and the templates of each format. Like the styles it keeps its changes in its fields and tells this part;
     * {@link #save} stores them (after the styles, which it may choose from) and {@link #refresh} reloads them.
     */
    @PublicAPI(from = "1.6.0",
            returns = @APIReturn(type = Component.class),
            locals = {@APILocals(name = "layout", type = VerticalLayout.class),
                    @APILocals(name = "help", type = Span.class),
                    @APILocals(name = "editor", type = ExportSettingsEditor.class)})
    private Component createExportsTab() {
        VerticalLayout layout = new VerticalLayout();
        layout.setPadding(false);
        layout.setWidthFull();
        Span help = new Span(loc.getValue(M_L.HELP_EXPORT_SETTINGS));
        help.addClassName(CssStyles.TEXT_SECONDARY);
        ExportSettingsEditor editor = new ExportSettingsEditor(loc, exporterService, exportSettingsService, partStyleService, templateService);
        editor.setOnChange(() -> {
            if (!loading) {
                setChanged(true);
            }
        });
        exportsEditor = editor;
        layout.add(help, editor);
        return layout;
    }

    /**
     * The desktop notifications: whether the browser tells the user a run of a model is over and for which runs. Like the styles it keeps its
     * changes in its fields and tells this part; {@link #save} stores them and {@link #refresh} reloads them.
     */
    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = Component.class),
            locals = {@APILocals(name = "editor", type = NotificationSettingsEditor.class)})
    private Component createNotificationsTab() {
        NotificationSettingsEditor editor = new NotificationSettingsEditor(loc, notificationService);
        editor.setOnChange(() -> {
            if (!loading) {
                setChanged(true);
            }
        });
        notificationsEditor = editor;
        return editor;
    }

    /**
     * The phrase watch list of the user (the books and folders add theirs) and the annotation templates its entries name. Like the styles
     * the editors keep their changes in their fields and tell this part; {@link #save} stores them and {@link #refresh} reloads them.
     */
    @PublicAPI(from = "1.9.0",
            returns = @APIReturn(type = Component.class),
            locals = {@APILocals(name = "layout", type = VerticalLayout.class),
                    @APILocals(name = "phrasesTitle", type = H4.class),
                    @APILocals(name = "templatesTitle", type = H4.class)})
    private Component createPhraseWatchTab() {
        VerticalLayout layout = new VerticalLayout();
        layout.setPadding(false);
        layout.setWidthFull();
        annotationTemplatesEditor = new AnnotationTemplatesEditor(loc);
        watchedPhrasesEditor = new WatchedPhrasesEditor(loc);
        annotationTemplatesEditor.setOnChange(() -> {
            // the entries choose among the templates as they are edited
            watchedPhrasesEditor.setTemplates(annotationTemplatesEditor.getValue());
            if (!loading) {
                setChanged(true);
            }
        });
        watchedPhrasesEditor.setOnChange(() -> {
            if (!loading) {
                setChanged(true);
            }
        });
        H4 phrasesTitle = new H4(loc.getValue(M_L.LABEL_PHRASE_WATCH));
        H4 templatesTitle = new H4(loc.getValue(M_L.LABEL_ANNOTATION_TEMPLATES));
        layout.add(phrasesTitle, watchedPhrasesEditor, templatesTitle, annotationTemplatesEditor);
        return layout;
    }

    /**
     * The key bindings of the story editor shortcuts.
     */
    @PublicAPI(from = "1.5.0",
            returns = @APIReturn(type = Component.class),
            locals = {@APILocals(name = "layout", type = VerticalLayout.class),
                    @APILocals(name = "help", type = Span.class)})
    private Component createShortcutsTab() {
        keyBindingsEditor = new KeyBindingsEditor(loc);
        keyBindingsEditor.setWidthFull();
        VerticalLayout layout = new VerticalLayout();
        layout.setPadding(false);
        Span help = new Span(loc.getValue(M_L.HELP_KEYBOARD_SHORTCUTS));
        help.addClassName(CssStyles.TEXT_SECONDARY);
        layout.add(help, keyBindingsEditor);
        return layout;
    }

    /**
     * The top of the part: the title, the unsaved changes hint and the buttons. {@link #unsavedChangesSpan} and
     * {@link #discardButton} must be created here, the change tracking toggles them.
     */
    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = Component.class),
            locals = {@APILocals(name = "headerLayout", type = HorizontalLayout.class),
                    @APILocals(name = "titleSpan", type = Span.class),
                    @APILocals(name = "importBackupAsNewButton", type = Button.class),
                    @APILocals(name = "saveButton", type = Button.class)})
    protected Component createHeader() {
        HorizontalLayout headerLayout = new HorizontalLayout();
        headerLayout.setWidthFull();
        headerLayout.setAlignItems(FlexComponent.Alignment.CENTER);

        Span titleSpan = createTitle();
        unsavedChangesSpan = createUnsavedChangesSpan();

        Button importBackupAsNewButton = new Button(loc.getValue(M_L.LABEL_IMPORT_BACKUP_AS_NEW), event -> openImportBackupAsNewDialog());

        discardButton = createDiscardButton();
        Button saveButton = createSaveButton();

        headerLayout.add(titleSpan, unsavedChangesSpan, importBackupAsNewButton, discardButton, saveButton);
        headerLayout.setFlexGrow(1, titleSpan);
        headerLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.BETWEEN);
        return headerLayout;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = Span.class),
            locals = {@APILocals(name = "titleSpan", type = Span.class)})
    protected Span createTitle() {
        Span titleSpan = new Span(loc.getValue(M_L.LABEL_SETTINGS));
        titleSpan.addClassName(CssStyles.SECTION_TITLE);
        return titleSpan;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = Span.class),
            locals = {@APILocals(name = "span", type = Span.class)})
    protected Span createUnsavedChangesSpan() {
        Span span = new Span(loc.getValue(M_L.MSG_UNSAVED_SETTINGS));
        span.addClassName(CssStyles.TEXT_ERROR);
        span.setVisible(false);
        return span;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = Button.class),
            locals = {@APILocals(name = "button", type = Button.class)})
    protected Button createDiscardButton() {
        Button button = new Button(loc.getValue(M_L.LABEL_DISCARD_CHANGES), event -> discard());
        button.setEnabled(false);
        return button;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = Button.class),
            locals = {@APILocals(name = "button", type = Button.class)})
    protected Button createSaveButton() {
        Button button = new Button(loc.getValue(L.LABEL_SAVE), event -> save());
        button.setThemeName("primary");
        return button;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class))
    private void createFields() {
        defaultModelCombo = new ComboBox<>(loc.getValue(M_L.LABEL_DEFAULT_MODEL));
        defaultModelCombo.setWidthFull();
        defaultModelCombo.setItemLabelGenerator(AI::getName);
        defaultModelCombo.setClearButtonVisible(true);

        defaultProtocolCombo = new ComboBox<>(loc.getValue(M_L.LABEL_DEFAULT_PROTOCOL));
        defaultProtocolCombo.setWidthFull();
        defaultProtocolCombo.setItemLabelGenerator(Protocol::getName);
        defaultProtocolCombo.setClearButtonVisible(true);

        defaultAnnotateModelCombo = new ComboBox<>(loc.getValue(M_L.LABEL_DEFAULT_ANNOTATE_MODEL));
        defaultAnnotateModelCombo.setWidthFull();
        defaultAnnotateModelCombo.setItemLabelGenerator(AI::getName);
        defaultAnnotateModelCombo.setClearButtonVisible(true);

        defaultAnnotateProtocolCombo = new ComboBox<>(loc.getValue(M_L.LABEL_DEFAULT_ANNOTATE_PROTOCOL));
        defaultAnnotateProtocolCombo.setWidthFull();
        defaultAnnotateProtocolCombo.setItemLabelGenerator(Protocol::getName);
        defaultAnnotateProtocolCombo.setClearButtonVisible(true);

        backupStrategyCombo = new ComboBox<>(loc.getValue(M_L.LABEL_BACKUP_STRATEGY));
        backupStrategyCombo.setWidthFull();
        backupStrategyCombo.setItems(BackupStrategy.values());
        backupStrategyCombo.setClearButtonVisible(true);
        backupStrategyCombo.setItemLabelGenerator(s -> {
            if (s == null) {
                return loc.getValue(M_L.ENUM_BACKUP_STRATEGY_NONE);
            }
            return loc.getValue(loc.getBackupStrategy(s));
        });

        backupStrategyValueField = new IntegerField(loc.getValue(M_L.LABEL_BACKUP_STRATEGY_VALUE_MESSAGES));
        backupStrategyValueField.setWidthFull();
        backupStrategyValueField.setMin(1);
        backupStrategyValueField.setStepButtonsVisible(true);

        backupStrategyCombo.addValueChangeListener(e -> updateBackupStrategyValueField(e.getValue()));

        storyPartsLimitField = new IntegerField(loc.getValue(M_L.LABEL_STORY_PARTS_LIMIT));
        storyPartsLimitField.setWidthFull();
        storyPartsLimitField.setMin(1);
        storyPartsLimitField.setStepButtonsVisible(true);
        storyPartsLimitField.setClearButtonVisible(true);
        storyPartsLimitField.setHelperText(loc.getValue(M_L.HELP_STORY_PARTS_LIMIT));

        pauseMinutesField = new IntegerField(loc.getValue(M_L.LABEL_PAUSE_MINUTES));
        pauseMinutesField.setWidthFull();
        pauseMinutesField.setMin(0);
        pauseMinutesField.setStepButtonsVisible(true);
        pauseMinutesField.setPlaceholder(String.valueOf(UserSetting.DEFAULT_PAUSE_MINUTES));
        pauseMinutesField.setHelperText(loc.getValue(M_L.HELP_PAUSE_MINUTES));

        historyLimitField = new HistoryLimitField(loc.getValue(M_L.LABEL_HISTORY_MAX_VERSIONS));

        dailyGoalWordsField = goalField(M_L.LABEL_DAILY_GOAL_WORDS);
        dailyGoalMinutesField = goalField(M_L.LABEL_DAILY_GOAL_MINUTES);
        // one help text for the two goals
        dailyGoalMinutesField.setHelperText(null);

        statisticsRecordingBox = new Checkbox(loc.getValue(M_L.LABEL_STATISTICS_RECORD));
        statisticsRecordingBox.setHelperText(loc.getValue(M_L.HELP_STATISTICS_RECORD));
        statisticsKeepMonthsField = new IntegerField(loc.getValue(M_L.LABEL_STATISTICS_KEEP_MONTHS));
        statisticsKeepMonthsField.setWidthFull();
        statisticsKeepMonthsField.setMin(0);
        statisticsKeepMonthsField.setStepButtonsVisible(true);
        statisticsKeepMonthsField.setHelperText(loc.getValue(M_L.HELP_STATISTICS_KEEP_MONTHS));

        agentWebhookUrlField = new TextField(loc.getValue(M_L.LABEL_AGENT_WEBHOOK_URL));
        agentWebhookUrlField.setWidthFull();
        agentWebhookUrlField.setClearButtonVisible(true);
        agentWebhookUrlField.setHelperText(loc.getValue(M_L.HELP_AGENT_WEBHOOK_URL));
        agentWebhookUrlField.setPlaceholder("https://ntfy.sh/...");
        agentWebhookFormatCombo = new ComboBox<>(loc.getValue(M_L.LABEL_AGENT_WEBHOOK_FORMAT));
        agentWebhookFormatCombo.setItems(WebhookFormat.values());
        agentWebhookFormatCombo.setItemLabelGenerator(format -> loc.getValue(format.getLabel()));
        agentWebhookFormatCombo.setAllowCustomValue(false);
        agentWebhookFormatCombo.setClearButtonVisible(false);
        agentWebhookFormatCombo.setWidthFull();
        agentWebhookAlwaysBox = new Checkbox(loc.getValue(M_L.LABEL_AGENT_WEBHOOK_ALWAYS));
        agentWebhookTestButton = new Button(loc.getValue(M_L.LABEL_AGENT_WEBHOOK_TEST), event -> sendTestMessage());

        promptLanguageCombo = new ComboBox<>(loc.getValue(M_L.LABEL_PROMPT_LANGUAGE));
        promptLanguageCombo.setItems(loc.getPromptLanguages());
        promptLanguageCombo.setItemLabelGenerator(language -> loc.getDefaults(language).getDisplayName());
        promptLanguageCombo.setAllowCustomValue(false);
        promptLanguageCombo.setHelperText(loc.getValue(M_L.HELP_PROMPT_LANGUAGE));
        promptLanguageCombo.addValueChangeListener(e -> showDefaultPrompts(e.getValue()));

        masterTemplateField = new TextAreaPopoverComponent(loc.getValue(M_L.LABEL_MASTER_TEMPLATE));
        masterTemplateField.setWidthFull();
        ResizableTextArea.install(loc, masterTemplateField, "240px");

        defaultUserPromptField = new TextAreaPopoverComponent(loc.getValue(M_L.LABEL_USER_PROMPT));
        defaultUserPromptField.setWidthFull();
        ResizableTextArea.install(loc, defaultUserPromptField, "240px");

        defaultStyleField = new TextAreaPopoverComponent(loc.getValue(M_L.LABEL_STYLE));
        defaultStyleField.setWidthFull();
        ResizableTextArea.install(loc, defaultStyleField, "160px");

        defaultPovField = new TextFieldPopOverComponent(loc.getValue(M_L.LABEL_POV));
        defaultPovField.setWidthFull();

        defaultTenseField = new TextFieldPopOverComponent(loc.getValue(M_L.LABEL_TENSE));
        defaultTenseField.setWidthFull();

        defaultSummaryPromptField = new TextAreaPopoverComponent(loc.getValue(M_L.LABEL_SUMMARY_PROMPT));
        defaultSummaryPromptField.setWidthFull();
        ResizableTextArea.install(loc, defaultSummaryPromptField, "160px");

        defaultMetaSummaryPromptField = new TextAreaPopoverComponent(loc.getValue(M_L.LABEL_META_SUMMARY_PROMPT));
        defaultMetaSummaryPromptField.setWidthFull();
        ResizableTextArea.install(loc, defaultMetaSummaryPromptField, "160px");

        defaultAnnotateSystemPromptField = new TextAreaPopoverComponent(loc.getValue(M_L.LABEL_ANNOTATE_SYSTEM_PROMPT));
        defaultAnnotateSystemPromptField.setWidthFull();
        defaultAnnotateSystemPromptField.setHelperText(loc.getValue(M_L.HELP_PART_SYSTEM_PROMPT));
        ResizableTextArea.install(loc, defaultAnnotateSystemPromptField, "160px");

        defaultAnnotatePromptField = new TextAreaPopoverComponent(loc.getValue(M_L.LABEL_ANNOTATE_PROMPT));
        defaultAnnotatePromptField.setWidthFull();
        defaultAnnotatePromptField.setHelperText(loc.getValue(M_L.HELP_PART_LAST_PROMPT));
        ResizableTextArea.install(loc, defaultAnnotatePromptField, "160px");

        defaultAnnotateInstructionsField = new TextArea(loc.getValue(M_L.LABEL_ANNOTATE_INSTRUCTIONS));
        defaultAnnotateInstructionsField.setWidthFull();
        defaultAnnotateInstructionsField.setHelperText(loc.getValue(M_L.HELP_ANNOTATE_INSTRUCTIONS));
        defaultAnnotateInstructionsField.setPlaceholder(loc.getValue(M_L.MSG_ANNOTATE_PLACEHOLDER));
        ResizableTextArea.install(loc, defaultAnnotateInstructionsField, "100px");

        defaultImpersonatePromptField = new TextAreaPopoverComponent(loc.getValue(M_L.LABEL_IMPERSONATE_PROMPT));
        defaultImpersonatePromptField.setWidthFull();
        ResizableTextArea.install(loc, defaultImpersonatePromptField, "160px");

        defaultRedraftSystemPromptField = new TextAreaPopoverComponent(loc.getValue(M_L.LABEL_REDRAFT_SYSTEM_PROMPT));
        defaultRedraftSystemPromptField.setWidthFull();
        defaultRedraftSystemPromptField.setHelperText(loc.getValue(M_L.HELP_PART_SYSTEM_PROMPT));
        ResizableTextArea.install(loc, defaultRedraftSystemPromptField, "160px");

        defaultRedraftPromptField = new TextAreaPopoverComponent(loc.getValue(M_L.LABEL_REDRAFT_PROMPT));
        defaultRedraftPromptField.setWidthFull();
        defaultRedraftPromptField.setHelperText(loc.getValue(M_L.HELP_PART_LAST_PROMPT));
        ResizableTextArea.install(loc, defaultRedraftPromptField, "160px");

        // plain texts that the redraft adds to the instructions when it is asked to be shorter or longer
        defaultRedraftShorterField = new TextArea(loc.getValue(M_L.LABEL_REDRAFT_SHORTER_PROMPT));
        defaultRedraftShorterField.setWidthFull();
        defaultRedraftShorterField.setHelperText(loc.getValue(M_L.HELP_REDRAFT_LENGTH_PROMPT));
        ResizableTextArea.install(loc, defaultRedraftShorterField, "100px");

        defaultRedraftLongerField = new TextArea(loc.getValue(M_L.LABEL_REDRAFT_LONGER_PROMPT));
        defaultRedraftLongerField.setWidthFull();
        defaultRedraftLongerField.setHelperText(loc.getValue(M_L.HELP_REDRAFT_LENGTH_PROMPT));
        ResizableTextArea.install(loc, defaultRedraftLongerField, "100px");

        // plain text, not a template; what it follows is the placeholder (see refreshAgentPrompt)
        defaultAgentPromptField = new TextAreaPopoverComponent(loc.getValue(M_L.LABEL_AGENT_DEFAULT_PROMPT));
        defaultAgentPromptField.setWidthFull();
        defaultAgentPromptField.setHelperText(loc.getValue(M_L.HELP_AGENT_DEFAULT_PROMPT_USER));
        ResizableTextArea.install(loc, defaultAgentPromptField, "160px");

        // plain text; blank is no instructions
        defaultAgentInstructionsField = new TextArea(loc.getValue(M_L.LABEL_AGENT_DEFAULT_INSTRUCTIONS));
        defaultAgentInstructionsField.setWidthFull();
        defaultAgentInstructionsField.setMaxLength(AgentService.MAX_INSTRUCTIONS_LENGTH);
        defaultAgentInstructionsField.setHelperText(loc.getValue(M_L.HELP_AGENT_DEFAULT_INSTRUCTIONS_USER));
        ResizableTextArea.install(loc, defaultAgentInstructionsField, "160px");

        defaultAgentCompactionPromptField = new TextAreaPopoverComponent(loc.getValue(M_L.LABEL_AGENT_DEFAULT_COMPACTION_PROMPT));
        defaultAgentCompactionPromptField.setWidthFull();
        defaultAgentCompactionPromptField.setHelperText(loc.getValue(M_L.HELP_AGENT_DEFAULT_COMPACTION_PROMPT_USER));
        ResizableTextArea.install(loc, defaultAgentCompactionPromptField, "160px");
    }

    /**
     * The prompt of the agents is for the users who may use agents; its placeholder is what a user without a prompt of
     * their own gets (the administrator's default, else the built-in one), and the info popover fills it in.
     */
    /**
     * Shows the built-in prompts of the language as the placeholders (and in the hints) of the template fields: what a field left
     * empty stands for. Called when the settings are loaded and when the user picks another prompt language, before it is saved.
     */
    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "language", type = Language.class)},
            locals = {@APILocals(name = "defaults", type = Defaults.class)})
    private void showDefaultPrompts(Language language) {
        Defaults defaults = loc.getDefaults(language);
        masterTemplateField.setPlaceholder(defaults.masterTemplate());
        masterTemplateField.setPopoverContent(createTemplateHintPopoverContent(
                masterTemplateField, masterTemplateField.getPopover(), MasterTemplateData.class, defaults.masterTemplate()));
        defaultUserPromptField.setPlaceholder(defaults.userPrompt());
        defaultUserPromptField.setPopoverContent(createTemplateHintPopoverContent(
                defaultUserPromptField, defaultUserPromptField.getPopover(), UserPromptData.class, defaults.userPrompt()));
        defaultStyleField.setPlaceholder(defaults.style());
        defaultStyleField.setPopoverContent(createTemplateHintPopoverContent(
                defaultStyleField, defaultStyleField.getPopover(), null, defaults.style()));
        defaultPovField.setPlaceholder(defaults.pov());
        defaultPovField.setPopoverContent(createTemplateHintPopoverContent(
                defaultPovField, defaultPovField.getPopover(), null, defaults.pov()));
        defaultTenseField.setPlaceholder(defaults.tense());
        defaultTenseField.setPopoverContent(createTemplateHintPopoverContent(
                defaultTenseField, defaultTenseField.getPopover(), null, defaults.tense()));
        defaultSummaryPromptField.setPlaceholder(defaults.summaryPrompt());
        defaultSummaryPromptField.setPopoverContent(createTemplateHintPopoverContent(
                defaultSummaryPromptField, defaultSummaryPromptField.getPopover(), SummaryTemplateData.class, defaults.summaryPrompt()));
        defaultMetaSummaryPromptField.setPlaceholder(defaults.metaSummaryPrompt());
        defaultMetaSummaryPromptField.setPopoverContent(createTemplateHintPopoverContent(
                defaultMetaSummaryPromptField, defaultMetaSummaryPromptField.getPopover(), MetaSummaryTemplateData.class, defaults.metaSummaryPrompt()));
        defaultAnnotateSystemPromptField.setPlaceholder(defaults.annotateSystemPrompt());
        defaultAnnotateSystemPromptField.setPopoverContent(createTemplateHintPopoverContent(
                defaultAnnotateSystemPromptField, defaultAnnotateSystemPromptField.getPopover(), AnnotateTemplateData.class, defaults.annotateSystemPrompt()));
        defaultAnnotatePromptField.setPlaceholder(defaults.annotatePrompt());
        defaultAnnotatePromptField.setPopoverContent(createTemplateHintPopoverContent(
                defaultAnnotatePromptField, defaultAnnotatePromptField.getPopover(), AnnotateTemplateData.class, defaults.annotatePrompt()));
        defaultImpersonatePromptField.setPlaceholder(defaults.impersonatePrompt());
        defaultImpersonatePromptField.setPopoverContent(createTemplateHintPopoverContent(
                defaultImpersonatePromptField, defaultImpersonatePromptField.getPopover(), ImpersonateTemplateData.class, defaults.impersonatePrompt()));
        defaultRedraftSystemPromptField.setPlaceholder(defaults.redraftSystemPrompt());
        defaultRedraftSystemPromptField.setPopoverContent(createTemplateHintPopoverContent(
                defaultRedraftSystemPromptField, defaultRedraftSystemPromptField.getPopover(), RedraftTemplateData.class, defaults.redraftSystemPrompt()));
        defaultRedraftPromptField.setPlaceholder(defaults.redraftPrompt());
        defaultRedraftPromptField.setPopoverContent(createTemplateHintPopoverContent(
                defaultRedraftPromptField, defaultRedraftPromptField.getPopover(), RedraftTemplateData.class, defaults.redraftPrompt()));
        defaultRedraftShorterField.setPlaceholder(defaults.redraftShorter());
        defaultRedraftLongerField.setPlaceholder(defaults.redraftLonger());
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class))
    private void refreshAgentPrompt() throws Exception {
        defaultAgentPromptField.setVisible(agentService.isAllowed());
        defaultAgentPromptField.setPlaceholder(agentService.getAppDefaultSystemPrompt());
        defaultAgentPromptField.setPopoverContent(TemplateHints.create(loc, defaultAgentPromptField,
                defaultAgentPromptField.getPopover(), null, agentService.getAppDefaultSystemPrompt()));
        defaultAgentInstructionsField.setVisible(defaultAgentPromptField.isVisible());
        // its own permission: a user can get the messages without running agents (and the other way round)
        boolean webhook = agentWebhookService.isAllowed() && agentWebhookService.mayNotify(currentUser);
        agentWebhookUrlField.setVisible(webhook);
        agentWebhookFormatCombo.setVisible(webhook);
        agentWebhookAlwaysBox.setVisible(webhook);
        agentWebhookTestButton.setVisible(webhook);
        defaultAgentCompactionPromptField.setVisible(defaultAgentPromptField.isVisible());
        defaultAgentCompactionPromptField.setPlaceholder(agentService.getAppDefaultCompactionPrompt());
        defaultAgentCompactionPromptField.setPopoverContent(TemplateHints.create(loc, defaultAgentCompactionPromptField,
                defaultAgentCompactionPromptField.getPopover(), null, agentService.getAppDefaultCompactionPrompt()));
    }

    /**
     * Sends a message to the address as it stands in the field, saved or not, and tells what the service answered.
     */
    /** The stored pause minutes: null for the default (empty or the default value), else at least zero. */
    private static Integer storedPauseMinutes(Integer value) {
        return value == null || value == UserSetting.DEFAULT_PAUSE_MINUTES ? null : Math.max(0, value);
    }

    private static Integer positiveOrNull(Integer value) {
        return value != null && value > 0 ? value : null;
    }

    /**
     * The address, its format and the wish for the message while the application is open, into the setting. Only for a user who
     * sees them: they are hidden where the administrator turned the messages off, and what was set stays then.
     */
    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = IntegerField.class),
            parameters = {@APIParameter(name = "label", type = LocalizationKey.class)},
            locals = {@APILocals(name = "field", type = IntegerField.class)})
    private IntegerField goalField(LocalizationKey label) {
        IntegerField field = new IntegerField(loc.getValue(label));
        field.setWidthFull();
        field.setMin(1);
        field.setStepButtonsVisible(true);
        field.setClearButtonVisible(true);
        field.setHelperText(loc.getValue(M_L.HELP_DAILY_GOAL));
        return field;
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "userSetting", type = UserSetting.class)},
            locals = {@APILocals(name = "url", type = String.class),
                    @APILocals(name = "problem", type = String.class)})
    private void saveWebhook(UserSetting userSetting) {
        if (!agentWebhookUrlField.isVisible()) {
            return;
        }
        String url = agentWebhookUrlField.getValue() == null ? "" : agentWebhookUrlField.getValue().strip();
        String problem = url.isEmpty() ? null : agentWebhookService.check(currentUser, url);
        if (problem != null) {
            // the rest of the settings are saved, the address is not
            Notification.warning(problem);
            return;
        }
        userSetting.setAgentWebhookUrl(url.isEmpty() ? null : url);
        userSetting.setAgentWebhookFormat(agentWebhookFormatCombo.getValue());
        userSetting.setAgentWebhookAlways(agentWebhookAlwaysBox.getValue() ? Boolean.TRUE : null);
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "problem", type = String.class)})
    private void sendTestMessage() {
        String problem = agentWebhookService.sendTest(agentWebhookUrlField.getValue(),
                agentWebhookFormatCombo.getValue() == null ? WebhookFormat.PLAIN : agentWebhookFormatCombo.getValue());
        if (problem == null) {
            Notification.success(loc.getValue(M_L.MSG_AGENT_WEBHOOK_TEST_OK));
        } else {
            Notification.warning(String.format(loc.getValue(M_L.MSG_AGENT_WEBHOOK_TEST_FAILED), problem));
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "strategy", type = BackupService.BackupStrategy.class)})
    private void updateBackupStrategyValueField(BackupStrategy strategy) {
        if (strategy == null || strategy == BackupStrategy.DISABLED) {
            backupStrategyValueField.setVisible(false);
        } else if (strategy == BackupStrategy.AFTER_N_MESSAGES) {
            backupStrategyValueField.setVisible(true);
            backupStrategyValueField.setLabel(loc.getValue(M_L.LABEL_BACKUP_STRATEGY_VALUE_MESSAGES));
        } else if (strategy == BackupStrategy.AFTER_N_MINUTES) {
            backupStrategyValueField.setVisible(true);
            backupStrategyValueField.setLabel(loc.getValue(M_L.LABEL_BACKUP_STRATEGY_VALUE_MINUTES));
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = Component.class),
            parameters = {@APIParameter(name = "field", type = HasValue.class),
                    @APIParameter(name = "popover", type = Popover.class),
                    @APIParameter(name = "clazz", type = Class.class),
                    @APIParameter(name = "defaultValue", type = String.class)})
    private Component createTemplateHintPopoverContent(HasValue<?, String> field, Popover popover, Class<? extends TemplateData> clazz, String defaultValue) {
        return TemplateHints.create(loc, field, popover, clazz, defaultValue);
    }

    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "allModels", type = List.class),
                    @APILocals(name = "defaultModelId", type = Long.class),
                    @APILocals(name = "selectedModel", type = AI.class),
                    @APILocals(name = "allProtocols", type = List.class),
                    @APILocals(name = "defaultProtocolId", type = Long.class),
                    @APILocals(name = "selectedProtocol", type = Protocol.class),
                    @APILocals(name = "annotateModel", type = AI.class),
                    @APILocals(name = "annotateProtocol", type = Protocol.class),
                    @APILocals(name = "strategy", type = BackupService.BackupStrategy.class),
                    @APILocals(name = "stratVal", type = String.class),
                    @APILocals(name = "e", type = Exception.class)})
    @Override
    public void refresh() throws Exception {
        loading = true;
        try {
            userSetting = settingService.getOrCreate(UserSetting.class);
            if (stylesEditor != null) {
                stylesEditor.reload();
            }
            if (exportsEditor != null) {
                exportsEditor.reload();
            }
            if (notificationsEditor != null) {
                notificationsEditor.reload();
            }
            if (annotationTemplatesEditor != null) {
                annotationTemplatesEditor.setValue(userSetting.getAnnotationTemplates());
                watchedPhrasesEditor.setTemplates(userSetting.getAnnotationTemplates());
                watchedPhrasesEditor.setValue(userSetting.getWatchedPhrases());
            }

            List<AI> allModels = aiService.findAllForUser();
            defaultModelCombo.setItems(allModels);

            Long defaultModelId = userSetting.getDefaultModel();
            if (defaultModelId != null) {
                AI selectedModel = aiService.find(defaultModelId);
                if (selectedModel != null && !selectedModel.isDeleted()) {
                    defaultModelCombo.setValue(selectedModel);
                } else {
                    defaultModelCombo.setValue(null);
                }
            } else {
                defaultModelCombo.setValue(null);
            }

            List<Protocol> allProtocols = protocolService.findAllForUser();
            defaultProtocolCombo.setItems(allProtocols);

            Long defaultProtocolId = userSetting.getDefaultProtocol();
            if (defaultProtocolId != null) {
                Protocol selectedProtocol = protocolService.find(defaultProtocolId);
                if (selectedProtocol != null && !selectedProtocol.isDeleted()) {
                    defaultProtocolCombo.setValue(selectedProtocol);
                } else {
                    defaultProtocolCombo.setValue(null);
                }
            } else {
                defaultProtocolCombo.setValue(null);
            }

            defaultAnnotateModelCombo.setItems(allModels);
            AI annotateModel = userSetting.getDefaultAnnotateModel() == null ? null : aiService.find(userSetting.getDefaultAnnotateModel());
            defaultAnnotateModelCombo.setValue(annotateModel != null && !annotateModel.isDeleted() ? annotateModel : null);
            defaultAnnotateProtocolCombo.setItems(allProtocols);
            Protocol annotateProtocol = userSetting.getDefaultAnnotateProtocol() == null ? null
                    : protocolService.find(userSetting.getDefaultAnnotateProtocol());
            defaultAnnotateProtocolCombo.setValue(annotateProtocol != null && !annotateProtocol.isDeleted() ? annotateProtocol : null);

            BackupStrategy strategy = userSetting.getBackupStrategy();
            backupStrategyCombo.setValue(strategy);
            String stratVal = userSetting.getBackupStrategyValue();
            if (StringUtils.isNotBlank(stratVal) && StringUtils.isNumeric(stratVal)) {
                backupStrategyValueField.setValue(Integer.parseInt(stratVal));
            } else {
                backupStrategyValueField.setValue(1);
            }
            updateBackupStrategyValueField(strategy);

            storyPartsLimitField.setValue(userSetting.getStoryPartsLimit());
            pauseMinutesField.setValue(userSetting.getPauseMinutes() == null ? UserSetting.DEFAULT_PAUSE_MINUTES : userSetting.getPauseMinutes());
            historyLimitField.load(userSetting.getHistoryMaxVersions(), manuscriptService.resolvePermissionHistoryLimit());
            dailyGoalWordsField.setValue(userSetting.getDailyGoalWords());
            dailyGoalMinutesField.setValue(userSetting.getDailyGoalMinutes());
            statisticsRecordingBox.setValue(userSetting.isStatisticsRecording());
            statisticsKeepMonthsField.setValue(userSetting.getStatisticsKeepMonths());
            promptLanguageCombo.setValue(loc.resolvePromptLanguage(userSetting.getPromptLanguage()));
            showDefaultPrompts(promptLanguageCombo.getValue());
            masterTemplateField.setValue(StringUtils.defaultString(userSetting.getMasterTemplate()));
            defaultPovField.setValue(StringUtils.defaultString(userSetting.getDefaultPov()));
            defaultTenseField.setValue(StringUtils.defaultString(userSetting.getDefaultTense()));
            defaultStyleField.setValue(StringUtils.defaultString(userSetting.getDefaultStyle()));
            defaultUserPromptField.setValue(StringUtils.defaultString(userSetting.getDefaultUserPrompt()));
            defaultSummaryPromptField.setValue(StringUtils.defaultString(userSetting.getDefaultSummaryPrompt()));
            defaultMetaSummaryPromptField.setValue(StringUtils.defaultString(userSetting.getDefaultMetaSummaryPrompt()));
            defaultRedraftSystemPromptField.setValue(StringUtils.defaultString(userSetting.getDefaultRedraftSystemPrompt()));
            defaultRedraftPromptField.setValue(StringUtils.defaultString(userSetting.getDefaultRedraftPrompt()));
            defaultRedraftShorterField.setValue(StringUtils.defaultString(userSetting.getDefaultRedraftShorter()));
            defaultRedraftLongerField.setValue(StringUtils.defaultString(userSetting.getDefaultRedraftLonger()));
            defaultAnnotateSystemPromptField.setValue(StringUtils.defaultString(userSetting.getDefaultAnnotateSystemPrompt()));
            defaultAnnotatePromptField.setValue(StringUtils.defaultString(userSetting.getDefaultAnnotatePrompt()));
            defaultAnnotateInstructionsField.setValue(StringUtils.defaultString(userSetting.getDefaultAnnotateInstructions()));
            defaultImpersonatePromptField.setValue(StringUtils.defaultString(userSetting.getDefaultImpersonatePrompt()));
            defaultAgentPromptField.setValue(StringUtils.defaultString(userSetting.getDefaultAgentPrompt()));
            defaultAgentInstructionsField.setValue(StringUtils.defaultString(userSetting.getDefaultAgentInstructions()));
            agentWebhookUrlField.setValue(StringUtils.defaultString(userSetting.getAgentWebhookUrl()));
            agentWebhookFormatCombo.setValue(userSetting.getAgentWebhookFormat() == null ? WebhookFormat.PLAIN : userSetting.getAgentWebhookFormat());
            agentWebhookAlwaysBox.setValue(Boolean.TRUE.equals(userSetting.getAgentWebhookAlways()));
            defaultAgentCompactionPromptField.setValue(StringUtils.defaultString(userSetting.getDefaultAgentCompactionPrompt()));
            refreshAgentPrompt();
            validateTemplate(masterTemplateField, "masterTemplate", MasterTemplateData.class);
            validateTemplate(defaultUserPromptField, "defaultUserPrompt", UserPromptData.class);
            validateTemplate(defaultSummaryPromptField, "defaultSummaryPrompt", SummaryTemplateData.class);
            validateTemplate(defaultMetaSummaryPromptField, "defaultMetaSummaryPrompt", MetaSummaryTemplateData.class);
            validateTemplate(defaultRedraftSystemPromptField, "defaultRedraftSystemPrompt", RedraftTemplateData.class);
            validateTemplate(defaultRedraftPromptField, "defaultRedraftPrompt", RedraftTemplateData.class);
            validateTemplate(defaultAnnotateSystemPromptField, "defaultAnnotateSystemPrompt", AnnotateTemplateData.class);
            validateTemplate(defaultAnnotatePromptField, "defaultAnnotatePrompt", AnnotateTemplateData.class);
            validateTemplate(defaultImpersonatePromptField, "defaultImpersonatePrompt", ImpersonateTemplateData.class);
            tagsView.refresh();
            keyBindingsEditor.setValue(KeyBindings.of(userSetting).asMap());
            refreshExtensionForms();

        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        } finally {
            finishLoading();
        }
    }

    /** The forms of the extensions' panels ({@link UserSettingsForm}) show the settings that were loaded. */
    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "form", type = UserSettingsForm.class),
                    @APILocals(name = "e", type = RuntimeException.class)})
    private void refreshExtensionForms() {
        for (UserSettingsForm form : extensionForms()) {
            try {
                form.refresh();
            } catch (RuntimeException e) {
                log.warn("The settings form {} failed to refresh: {}", form.getClass().getName(), e.getMessage(), e);
            }
        }
    }

    /** The forms of the extensions' panels ({@link UserSettingsForm}) store their values, before the page saves its own. */
    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "form", type = UserSettingsForm.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void saveExtensionForms() {
        for (UserSettingsForm form : extensionForms()) {
            try {
                form.save(userSetting);
            } catch (Exception e) {
                log.warn("The settings form {} failed to save: {}", form.getClass().getName(), e.getMessage(), e);
                Notification.error(e.getMessage());
            }
        }
    }

    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = List.class))
    private List<UserSettingsForm> extensionForms() {
        if (extensionSettings == null) {
            return List.of();
        }
        return extensionSettings.getChildren()
                .filter(AccordionPanel.class::isInstance)
                .flatMap(panel -> ((AccordionPanel) panel).getContent())
                .filter(UserSettingsForm.class::isInstance)
                .map(UserSettingsForm.class::cast)
                .toList();
    }

    /**
     * Extension decorators fill their settings forms after refresh() returns, so the fields are tracked (and the
     * loaded values accepted as unchanged) only before the response is sent.
     */
    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class))
    private void finishLoading() {
        mainLayout.getElement().getNode().runWhenAttached(ui -> ui.beforeClientResponse(mainLayout, ctx -> {
            trackAllChanges();
            // a form reports what is not a value change of a tracked field (a row added or removed, a key removed), see SettingsChanges
            Runnable reported = () -> {
                if (!loading) {
                    trackAllChanges();
                    setChanged(true);
                }
            };
            SettingsChanges.listen(mainLayout, reported);
            SettingsChanges.listen(tabSheet, reported);
            loading = false;
            setChanged(false);
        }));
    }

    /**
     * Tracks the fields of the whole part; the ones tracked already are skipped, so it is run again after every change to pick up the
     * fields a form built since (the rows of a list, the fields of another item it shows).
     */
    @PublicAPI(from = "1.9.0",
            returns = @APIReturn(type = void.class))
    private void trackAllChanges() {
        trackChanges(mainLayout);
        // a TabSheet keeps only the content of the selected tab in the component tree
        for (int i = 0; i < tabSheet.getTabCount(); i++) {
            trackChanges(tabSheet.getComponent(tabSheet.getTabAt(i)));
        }
    }

    /**
     * Listens to every field of the part, including the extension settings forms. Any change outside of refresh()
     * locks the workspace navigation until the settings are saved or discarded.
     */
    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "component", type = Component.class)},
            locals = {@APILocals(name = "field", type = HasValue.class)})
    private void trackChanges(Component component) {
        if (component instanceof PartStyleEditor || component instanceof ExportSettingsEditor
                || component instanceof NotificationSettingsEditor || component instanceof AnnotationTemplatesEditor
                || component instanceof WatchedPhrasesEditor) {
            // reports its changes itself, see createStylesTab, createExportsTab, createNotificationsTab and createPhraseWatchTab
            return;
        }
        if (component instanceof HasValue<?, ?> field && ComponentUtil.getData(component, CHANGE_TRACKED_KEY) == null) {
            ComponentUtil.setData(component, CHANGE_TRACKED_KEY, Boolean.TRUE);
            field.addValueChangeListener(e -> {
                if (!loading) {
                    setChanged(true);
                    // the form may have built new fields in its own listener of this change (it runs first)
                    trackAllChanges();
                }
            });
        }
        component.getChildren().forEach(this::trackChanges);
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "changed", type = boolean.class)})
    private void setChanged(boolean changed) {
        if (this.changed == changed) {
            return;
        }
        this.changed = changed;
        unsavedChangesSpan.setVisible(changed);
        discardButton.setEnabled(changed);
        workspace.setNavigationLocked(changed);
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "e", type = Exception.class)})
    private void discard() {
        try {
            refresh();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "strategy", type = BackupService.BackupStrategy.class),
                    @APILocals(name = "masterTemplate", type = String.class),
                    @APILocals(name = "userPrompt", type = String.class),
                    @APILocals(name = "summaryPrompt", type = String.class),
                    @APILocals(name = "metaSummaryPrompt", type = String.class),
                    @APILocals(name = "redraftSystemPrompt", type = String.class),
                    @APILocals(name = "redraftPrompt", type = String.class),
                    @APILocals(name = "redraftShorter", type = String.class),
                    @APILocals(name = "redraftLonger", type = String.class),
                    @APILocals(name = "annotateSystemPrompt", type = String.class),
                    @APILocals(name = "annotatePrompt", type = String.class),
                    @APILocals(name = "annotateInstructions", type = String.class),
                    @APILocals(name = "impersonatePrompt", type = String.class),
                    @APILocals(name = "defaultPov", type = String.class),
                    @APILocals(name = "defaultTense", type = String.class),
                    @APILocals(name = "defaultStyle", type = String.class),
                    @APILocals(name = "selectedModel", type = AI.class),
                    @APILocals(name = "selectedProtocol", type = Protocol.class),
                    @APILocals(name = "storyPartsLimit", type = Integer.class),
                    @APILocals(name = "promptLanguage", type = Language.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void save() {
        if (userSetting == null) {
            return;
        }

        BackupStrategy strategy = backupStrategyCombo.getValue();
        if (strategy != null && (backupStrategyValueField.getValue() == null || backupStrategyValueField.getValue() < 1)) {
            Notification.warning(loc.getValue(L.MSG_VALIDATION_FAILED_CANT_SAVE));
            return;
        }

        if (!validateTemplate(masterTemplateField, "masterTemplate", MasterTemplateData.class)
                || !validateTemplate(defaultUserPromptField, "defaultUserPrompt", UserPromptData.class)
                || !validateTemplate(defaultSummaryPromptField, "defaultSummaryPrompt", SummaryTemplateData.class)
                || !validateTemplate(defaultMetaSummaryPromptField, "defaultMetaSummaryPrompt", MetaSummaryTemplateData.class)
                || !validateTemplate(defaultRedraftSystemPromptField, "defaultRedraftSystemPrompt", RedraftTemplateData.class)
                || !validateTemplate(defaultRedraftPromptField, "defaultRedraftPrompt", RedraftTemplateData.class)
                || !validateTemplate(defaultAnnotateSystemPromptField, "defaultAnnotateSystemPrompt", AnnotateTemplateData.class)
                || !validateTemplate(defaultAnnotatePromptField, "defaultAnnotatePrompt", AnnotateTemplateData.class)
                || !validateTemplate(defaultImpersonatePromptField, "defaultImpersonatePrompt", ImpersonateTemplateData.class)) {
            return;
        }

        if (stylesEditor != null && !stylesEditor.validate()) {
            return;
        }
        if (exportsEditor != null && !exportsEditor.validate()) {
            return;
        }
        if (annotationTemplatesEditor != null && (!annotationTemplatesEditor.validate() || !watchedPhrasesEditor.validate())) {
            return;
        }
        saveExtensionForms();

        String masterTemplate = masterTemplateField.getValue();
        String userPrompt = defaultUserPromptField.getValue();
        String summaryPrompt = defaultSummaryPromptField.getValue();
        String metaSummaryPrompt = defaultMetaSummaryPromptField.getValue();
        String redraftSystemPrompt = defaultRedraftSystemPromptField.getValue();
        String redraftPrompt = defaultRedraftPromptField.getValue();
        String redraftShorter = defaultRedraftShorterField.getValue();
        String redraftLonger = defaultRedraftLongerField.getValue();
        String annotateSystemPrompt = defaultAnnotateSystemPromptField.getValue();
        String annotatePrompt = defaultAnnotatePromptField.getValue();
        String annotateInstructions = defaultAnnotateInstructionsField.getValue();
        String impersonatePrompt = defaultImpersonatePromptField.getValue();

        String defaultPov = defaultPovField.getValue();
        String defaultTense = defaultTenseField.getValue();
        String defaultStyle = defaultStyleField.getValue();

        try {
            // the setting is also written by the workspace autosave and the language selector since it was loaded; the data the
            // extensions put into the loaded one (their decorators of this method ran before it) is carried over
            userSetting = reloadKeepingAttributes(settingService, userSetting);

            AI selectedModel = defaultModelCombo.getValue();
            userSetting.setDefaultModel(selectedModel != null ? selectedModel.getId() : null);

            Protocol selectedProtocol = defaultProtocolCombo.getValue();
            userSetting.setDefaultProtocol(selectedProtocol != null ? selectedProtocol.getId() : null);
            userSetting.setDefaultAnnotateModel(defaultAnnotateModelCombo.getValue() != null ? defaultAnnotateModelCombo.getValue().getId() : null);
            userSetting.setDefaultAnnotateProtocol(defaultAnnotateProtocolCombo.getValue() != null ? defaultAnnotateProtocolCombo.getValue().getId() : null);

            userSetting.setBackupStrategy(strategy);
            userSetting.setBackupStrategyValue(strategy != null && backupStrategyValueField.getValue() != null ? String.valueOf(backupStrategyValueField.getValue()) : null);

            Integer storyPartsLimit = storyPartsLimitField.getValue();
            userSetting.setStoryPartsLimit(storyPartsLimit != null && storyPartsLimit > 0 ? storyPartsLimit : null);
            userSetting.setHistoryMaxVersions(historyLimitField.getValue());
            userSetting.setPauseMinutes(storedPauseMinutes(pauseMinutesField.getValue()));
            userSetting.setDailyGoalWords(dailyGoalWordsField.getValue());
            userSetting.setDailyGoalMinutes(dailyGoalMinutesField.getValue());
            userSetting.setStatisticsRecording(statisticsRecordingBox.getValue() ? null : Boolean.FALSE);
            userSetting.setStatisticsKeepMonths(positiveOrNull(statisticsKeepMonthsField.getValue()));

            Language promptLanguage = promptLanguageCombo.getValue() == null ? Language.EN : promptLanguageCombo.getValue();
            userSetting.setPromptLanguage(Language.EN.equals(promptLanguage) ? null : promptLanguage.code());
            userSetting.setMasterTemplate(masterTemplate);
            userSetting.setDefaultPov(defaultPov);
            userSetting.setDefaultTense(defaultTense);
            userSetting.setDefaultStyle(defaultStyle);
            userSetting.setDefaultUserPrompt(userPrompt);
            userSetting.setDefaultSummaryPrompt(summaryPrompt);
            userSetting.setDefaultMetaSummaryPrompt(metaSummaryPrompt);
            userSetting.setDefaultRedraftSystemPrompt(redraftSystemPrompt);
            userSetting.setDefaultRedraftPrompt(redraftPrompt);
            userSetting.setDefaultRedraftShorter(redraftShorter);
            userSetting.setDefaultRedraftLonger(redraftLonger);
            userSetting.setDefaultAnnotateSystemPrompt(annotateSystemPrompt);
            userSetting.setDefaultAnnotatePrompt(annotatePrompt);
            userSetting.setDefaultAnnotateInstructions(annotateInstructions);
            userSetting.setDefaultImpersonatePrompt(impersonatePrompt);
            saveWebhook(userSetting);
            if (defaultAgentPromptField.isVisible()) {
                // hidden for a user who may not use agents: what they once set stays
                userSetting.setDefaultAgentPrompt(defaultAgentPromptField.getValue());
                userSetting.setDefaultAgentInstructions(defaultAgentInstructionsField.getValue());
                userSetting.setDefaultAgentCompactionPrompt(defaultAgentCompactionPromptField.getValue());
            }

            userSetting.setKeyBindings(KeyBindings.toStored(userSetting.getKeyBindings(), keyBindingsEditor.getValue()));
            if (annotationTemplatesEditor != null) {
                userSetting.setAnnotationTemplates(annotationTemplatesEditor.getValue());
                userSetting.setWatchedPhrases(watchedPhrasesEditor.getValue());
            }

            settingService.save(userSetting);
            sessionPoint.setPromptLanguage(promptLanguage);
            statisticsPolicyService.invalidate();
            statisticsPolicyService.prune(currentUser);
            if (stylesEditor != null) {
                stylesEditor.save();
            }
            if (exportsEditor != null) {
                // after the styles: it chooses among them, and a style deleted just now counts as none
                exportsEditor.save();
            }
            if (notificationsEditor != null) {
                notificationsEditor.save();
            }
            // the open story tabs use the new keys from the next key press
            JavascriptLibrary.setShortcutKeys(UI.getCurrent().getPage(), KeyBindings.of(userSetting).toJson());
            setChanged(false);
            Notification.success(loc.getValue(L.MSG_SETTINGS_SAVED));
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /**
     * @return false if the template is invalid and must not be saved; unknown names are only shown as a warning
     */
    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = boolean.class),
            parameters = {@APIParameter(name = "field", type = TextAreaPopoverComponent.class),
                    @APIParameter(name = "templateName", type = String.class),
                    @APIParameter(name = "dataClass", type = Class.class)},
            locals = {@APILocals(name = "template", type = String.class),
                    @APILocals(name = "result", type = TemplateService.ValidationResult.class),
                    @APILocals(name = "e", type = Exception.class)})
    private boolean validateTemplate(TextAreaPopoverComponent field, String templateName, Class<? extends TemplateData> dataClass) {
        String template = field.getValue();
        if (StringUtils.isBlank(template)) {
            TemplateHints.showWarnings(loc, field, null);
            return true;
        }
        try {
            TemplateService.ValidationResult result = templateService.isValidTemplate(template, templateName, dataClass);
            if (!result.isValid()) {
                Notification.warning(loc.getValue(L.MSG_VALIDATION_FAILED_CANT_SAVE_EXT) + result.errorMessage());
                return false;
            }
            TemplateHints.showWarnings(loc, field, result);
            return true;
        } catch (Exception e) {
            Notification.warning(loc.getValue(L.MSG_VALIDATION_FAILED_CANT_SAVE_EXT) + e.getMessage());
            return false;
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "dialog", type = Dialog.class),
                    @APILocals(name = "layout", type = VerticalLayout.class),
                    @APILocals(name = "nameField", type = TextField.class),
                    @APILocals(name = "uploaded", type = AtomicReference.class),
                    @APILocals(name = "upload", type = Upload.class),
                    @APILocals(name = "cancelBtn", type = Button.class)})
    protected void openImportBackupAsNewDialog() {
        Dialog dialog = new Dialog();
        dialog.setHeaderTitle(loc.getValue(M_L.LABEL_IMPORT_BACKUP_AS_NEW));
        dialog.setWidth("450px");
        UIUtils.fitPhone(dialog, false);

        VerticalLayout layout = new VerticalLayout();
        layout.setPadding(true);
        layout.setSpacing(true);

        TextField nameField = new TextField(loc.getValue(M_L.LABEL_NEW_MANUSCRIPT_NAME));
        nameField.setRequired(true);
        nameField.setWidthFull();
        nameField.setValueChangeMode(ValueChangeMode.EAGER);
        DialogFocus.onOpen(dialog, nameField);

        // the backup is read from a file, it can be big and have images; the file is needed until the lorebooks are
        // resolved (a dialog), so it's deleted when the restore is done or the dialog is closed
        AtomicReference<File> uploaded = new AtomicReference<>();
        dialog.addOpenedChangeListener(e -> {
            if (!e.isOpened()) {
                FileUtils.deleteQuietly(uploaded.getAndSet(null));
            }
        });

        Upload upload = new Upload(UploadHandler.toFile((metadata, file) -> {
            FileUtils.deleteQuietly(uploaded.getAndSet(file));
            String newName = nameField.getValue();
            if (StringUtils.isBlank(newName)) {
                Notification.warning(loc.getValue(L.MSG_VALIDATION_FAILED_CANT_SAVE));
                return;
            }
            try {
                LorebookImportDialog.resolve(backupService.analyzeLorebooks(file), decisions -> {
                    try {
                        Manuscript newManuscript = backupService.restoreAsNewManuscript(file, newName, decisions);
                        dialog.close();
                        Notification.success(loc.getValue(M_L.LABEL_IMPORT_BACKUP) + ": " + newManuscript.getName());
                    } catch (IllegalArgumentException e) {
                        Notification.warning(e.getMessage());
                    } catch (Exception e) {
                        UIUtils.internalServerError(loc, e);
                    }
                });
            } catch (IllegalArgumentException e) {
                Notification.warning(e.getMessage());
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        }, metadata -> {
            File file = Files.createTempFile("marginalia-backup-", ".upload").toFile();
            file.deleteOnExit();
            return file;
        }));
        upload.setAcceptedFileExtensions(".json", ".zip");
        // the name is needed when the upload arrives, so the file can be picked only after it's entered
        upload.setEnabled(false);
        nameField.addValueChangeListener(e -> upload.setEnabled(StringUtils.isNotBlank(e.getValue())));

        layout.add(nameField, upload);
        dialog.add(layout);
        DialogFocus.onOpen(dialog, nameField);

        Button cancelBtn = new Button(loc.getValue(L.LABEL_CANCEL), event -> dialog.close());
        dialog.getFooter().add(cancelBtn);

        dialog.open();
    }

    @PublicAPI(from = "1.3.0",
            returns = @APIReturn(type = String.class),
            locals = {@APILocals(name = "tabs", type = List.class),
                    @APILocals(name = "selected", type = Tab.class)})
    @Override
    public String getLLMState() {
        if (tabSheet == null) {
            return "";
        }
        List<String> tabs = new ArrayList<>();
        for (int i = 0; i < tabSheet.getTabCount(); i++) {
            tabs.add(tabSheet.getTabAt(i).getLabel());
        }
        Tab selected = tabSheet.getSelectedTab();
        return "The settings of the user. Its tabs: " + String.join(", ", tabs) + ". The open tab is **"
                + (selected == null ? "" : selected.getLabel()) + "**."
                + (changed ? " There are unsaved changes: the other sections of the main window can not be opened until"
                + " they are saved or discarded." : "");
    }

    @PublicAPI(from = "1.3.0",
            returns = @APIReturn(type = Map.class),
            locals = {@APILocals(name = "tabs", type = List.class)})
    @Override
    public Map<String, LLMInteraction> getInteraction() {
        if (tabSheet == null) {
            return Map.of();
        }
        List<Tab> tabs = new ArrayList<>();
        for (int i = 0; i < tabSheet.getTabCount(); i++) {
            tabs.add(tabSheet.getTabAt(i));
        }
        return LLMInteract.tabs(tabs, tabSheet.getSelectedTab(), tabSheet::setSelectedTab);
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class))
    @Override
    public void onTabSwitched() throws Exception {
        refresh();
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class))
    @Override
    public void onTabClosed() throws Exception {

    }

    /**
     * The user setting loaded again, with the attributes of {@code held} over its own: the extensions put their settings into the one
     * the screen holds (their decorators of {@code save} run before its body).
     */
    private static UserSetting reloadKeepingAttributes(SettingService settingService, UserSetting held) throws Exception {
        UserSetting fresh = settingService.getOrCreate(UserSetting.class);
        fresh.setAttributes(AttributeMerge.merge(held.getAttributes(), fresh.getAttributes()));
        return fresh;
    }
}
