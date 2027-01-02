package com.github.enerccio.marginalia.extensions.mangagenerator.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.llm.commons.domain.service.CancellationToken;
import com.github.enerccio.llm.commons.domain.service.InferenceErrors;
import com.github.enerccio.llm.commons.domain.service.UsageContext;
import com.github.enerccio.llm.commons.domain.service.run.Runs;
import com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorExtension;
import com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLog;
import com.github.enerccio.marginalia.extensions.mangagenerator.model.Manga;
import com.github.enerccio.marginalia.extensions.mangagenerator.model.MangaPass;
import com.github.enerccio.marginalia.extensions.mangagenerator.model.MangaSection;
import com.github.enerccio.marginalia.extensions.mangagenerator.service.PromptData;
import com.github.enerccio.marginalia.extensions.mangagenerator.service.MangaService;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;
import com.github.enerccio.llm.commons.ui.UIPushGuard;
import com.github.enerccio.llm.commons.ui.widgets.DesktopNotifier;
import com.github.enerccio.llm.commons.ui.widgets.FloatingWindow;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.vaadin.flow.component.DetachEvent;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.contextmenu.SubMenu;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.markdown.Markdown;
import com.vaadin.flow.component.menubar.MenuBar;
import com.vaadin.flow.component.menubar.MenuBarVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextArea;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Supplier;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/**
 * One section of a manga: the parts of the story it adapts, and its script, image tags and translation, which can be generated,
 * edited and copied. The card runs one generation at a time; sections run side by side. With auto-translate on, a script that was
 * generated is translated right after.
 */
@Configurable(preConstruction = true)
public class MangaSectionCard extends VerticalLayout {

    /** Updates of the screen are at most this far apart while the answer streams in. */
    private static final long REFRESH_NANOS = 150_000_000L;

    @Autowired
    private Localization loc;

    private final MangaService service;
    private final Manuscript manuscript;
    private final Manga manga;
    private final MangaSection section;
    private final Supplier<MangaSection> previous;
    private final Runnable onChange;
    private final Consumer<Boolean> onRun;
    private final Runnable onDelete;

    private IntegerField contextStart;
    private IntegerField contextEnd;
    private IntegerField pageCount;
    private IntegerField startPart;
    private IntegerField endPart;
    private MenuBar overrides;
    private Tabs modeTabs;
    private Tab scriptTab;
    private Tab tagsTab;
    private Tab translationTab;
    private Details reasoningDetails;
    private Markdown reasoningMarkdown;
    private Markdown outputMarkdown;
    private Span emptyHint;
    private TextArea editArea;
    private VerticalLayout outputBox;
    private Button generateButton;
    private Button editButton;
    private Button saveEditButton;
    private Button cancelEditButton;
    private Button copyButton;
    private Button requestButton;
    private Button deleteButton;

    /** What the card shows. */
    private MangaPass mode = MangaPass.SCRIPT;
    private final Span title = new Span();
    private boolean editing;
    private boolean locked;
    private boolean frozen;
    /** What the running request writes. */
    private MangaPass generating;
    private CancellationToken activeToken;
    private FloatingWindow window;

    public MangaSectionCard(MangaService service, Manuscript manuscript, Manga manga, MangaSection section, int number,
                            Supplier<MangaSection> previous, Runnable onChange, Consumer<Boolean> onRun, Runnable onDelete) {
        this.service = service;
        this.manuscript = manuscript;
        this.manga = manga;
        this.section = section;
        this.previous = previous;
        this.onChange = onChange;
        this.onRun = onRun;
        this.onDelete = onDelete;

        setWidthFull();
        setPadding(true);
        setSpacing(true);
        addClassName(MangaStyles.CARD);

        add(buildHeader(number), buildRanges(), buildOutput(), buildButtons());
        refreshView();
    }

    /**
     * The window of the card: its run is the one the requests report to, and while it is folded into the corner (detached) the
     * generation goes on.
     */
    public void setWindow(FloatingWindow window) {
        this.window = window;
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        super.onDetach(detachEvent);
        if (activeToken != null && (window == null || !window.isMinimised())) {
            // the window was closed, what came in so far is kept
            activeToken.cancel();
        }
    }

    // --- building ---

    /** The sections before it are fewer now. */
    public void setNumber(int number) {
        title.setText(T.localized(SECTION).formatted(number));
    }

    private HorizontalLayout buildHeader(int number) {
        setNumber(number);
        title.addClassName(CssStyles.TEXT_BOLD);

        scriptTab = new Tab(T.localized(SCRIPT));
        tagsTab = new Tab(T.localized(TAGS));
        translationTab = new Tab(T.localized(TRANSLATION));
        modeTabs = new Tabs(scriptTab, tagsTab, translationTab);
        modeTabs.addSelectedChangeListener(e -> {
            mode = e.getSelectedTab() == tagsTab ? MangaPass.TAGS
                    : e.getSelectedTab() == translationTab ? MangaPass.TRANSLATION : MangaPass.SCRIPT;
            if (editing) {
                setEditing(false, false);
            }
            refreshView();
        });

        overrides = new MenuBar();
        overrides.addThemeVariants(MenuBarVariant.LUMO_TERTIARY_INLINE);
        SubMenu menu = overrides.addItem(T.localized(OVERRIDE)).getSubMenu();
        menu.addItem(T.localized(SCRIPT_PROMPT), e -> editOverride(T.localized(SCRIPT_PROMPT_OF_THIS_SECTION),
                section.getPromptOverride(), inheritedPrompt(), PromptData.Script.class, section::setPromptOverride));
        menu.addItem(T.localized(TAGS_PROMPT), e -> editOverride(T.localized(TAGS_PROMPT_OF_THIS_SECTION),
                section.getTagsPromptOverride(), inheritedTagsPrompt(), PromptData.Script.class, section::setTagsPromptOverride));
        menu.addItem(T.localized(ADDITIONAL_RULES), e -> editOverride(T.localized(ADDITIONAL_RULES_OF_THIS_SECTION),
                section.getAdditionalRules(), StringUtils.defaultString(manga.getAdditionalRules()), null, section::setAdditionalRules));
        menu.addItem(T.localized(RULES_ADDENDUM), e -> editOverride(T.localized(RULES_ADDED_TO_THE_RULES),
                section.getAdditionalRulesAddendum(), "", null, section::setAdditionalRulesAddendum));

        HorizontalLayout header = new HorizontalLayout(title, modeTabs, overrides);
        header.setWidthFull();
        header.setAlignItems(Alignment.CENTER);
        header.addClassName(MangaStyles.BAR);
        return header;
    }

    private HorizontalLayout buildRanges() {
        startPart = rangeField(T.localized(ADAPT_FROM_PART), section.getStartPart(), section::setStartPart);
        endPart = rangeField(T.localized(TO_PART), section.getEndPart(), section::setEndPart);
        contextStart = rangeField(T.localized(CONTEXT_FROM_PART), section.getContextStart(), section::setContextStart);
        contextEnd = rangeField(T.localized(TO_PART), section.getContextEnd(), section::setContextEnd);
        pageCount = MangaDialog.pageCountField(T.localized(PAGES), "");
        pageCount.setWidth("11em");
        pageCount.setValue(MangaDialog.orEmpty(section.getPageCount()));
        pageCount.addValueChangeListener(e -> {
            if (e.getValue() == null || e.getValue() > 0) {
                section.setPageCount(e.getValue() == null ? 0 : e.getValue());
                onChange.run();
            }
        });
        refreshPageCount();
        HorizontalLayout ranges = new HorizontalLayout(startPart, endPart, contextStart, contextEnd, pageCount);
        ranges.setWidthFull();
        ranges.setWrap(true);
        return ranges;
    }

    /** Shows what an empty field stands for: the number of the manga, else one from the length of the parts. */
    public void refreshPageCount() {
        pageCount.setPlaceholder(manga.getPageCount() > 0 ? String.valueOf(manga.getPageCount()) : T.localized(AUTOMATIC));
    }

    private IntegerField rangeField(String label, int value, Consumer<Integer> setter) {
        IntegerField field = new IntegerField(label);
        field.setMin(1);
        field.setStepButtonsVisible(true);
        field.setWidth("11em");
        field.setValue(value);
        field.addValueChangeListener(e -> {
            if (e.getValue() != null && e.getValue() >= 1) {
                setter.accept(e.getValue());
                onChange.run();
            }
        });
        return field;
    }

    private VerticalLayout buildOutput() {
        reasoningMarkdown = new Markdown();
        reasoningDetails = new Details("", reasoningMarkdown);
        reasoningDetails.setWidthFull();

        outputMarkdown = new Markdown();
        outputMarkdown.setWidthFull();
        emptyHint = new Span();
        emptyHint.addClassName(MangaStyles.EMPTY);

        editArea = new TextArea();
        editArea.setWidthFull();
        editArea.setMinHeight("16em");
        editArea.setVisible(false);

        outputBox = new VerticalLayout(outputMarkdown, emptyHint, editArea);
        outputBox.setPadding(false);
        outputBox.setSpacing(false);
        outputBox.setWidthFull();
        outputBox.addClassName(MangaStyles.OUTPUT);

        VerticalLayout output = new VerticalLayout(reasoningDetails, outputBox);
        output.setPadding(false);
        output.setSpacing(false);
        output.setWidthFull();
        return output;
    }

    private HorizontalLayout buildButtons() {
        generateButton = new Button(Solid.WAND_MAGIC_SPARKLES.create(), e -> generateOrAbort());
        generateButton.setThemeName("primary");

        editButton = new Button(Solid.PEN.create(), e -> setEditing(true, false));
        editButton.setTooltipText(T.localized(EDIT_THE_TEXT));
        saveEditButton = new Button(T.localized(SAVE), e -> setEditing(false, true));
        saveEditButton.setThemeName("primary");
        cancelEditButton = new Button(T.localized(CANCEL), e -> setEditing(false, false));

        copyButton = new Button(Solid.COPY.create(), e -> copy());
        copyButton.setTooltipText(T.localized(COPY));
        requestButton = new Button(Solid.EYE.create(), e -> showRequest());
        requestButton.setTooltipText(T.localized(SHOW_THE_REQUEST_THE_MODEL));
        deleteButton = new Button(Solid.TRASH.create(), e -> ConfirmDialog.show(T.localized(DELETE_THIS_SECTION), onDelete));
        deleteButton.setTooltipText(T.localized(DELETE));
        deleteButton.setThemeName("error");

        HorizontalLayout buttons = new HorizontalLayout(generateButton, editButton, saveEditButton, cancelEditButton,
                copyButton, requestButton, deleteButton);
        buttons.setWidthFull();
        buttons.setWrap(true);
        buttons.setAlignItems(Alignment.CENTER);
        return buttons;
    }

    // --- the view ---

    private String text() {
        return section.getText(mode);
    }

    private Tab tabOf(MangaPass pass) {
        return switch (pass) {
            case SCRIPT -> scriptTab;
            case TAGS -> tagsTab;
            case TRANSLATION -> translationTab;
        };
    }

    private void refreshView() {
        boolean busy = activeToken != null;

        String reasoning = section.getReasoning(mode);
        if (StringUtils.isNotBlank(reasoning)) {
            long millis = section.getReasoningMillis(mode);
            boolean finished = section.isReasoningFinished(mode);
            String seconds = String.format(Locale.ROOT, "%.1f", millis / 1000.0);
            reasoningDetails.setSummaryText(finished ? T.localized(THOUGHT).formatted(seconds)
                    : T.localized(THINKING).formatted(seconds));
            reasoningMarkdown.setContent(reasoning);
            reasoningDetails.setVisible(true);
        } else {
            reasoningDetails.setVisible(false);
        }

        String text = text();
        outputMarkdown.setVisible(!editing && StringUtils.isNotBlank(text));
        outputMarkdown.setContent(text);
        emptyHint.setVisible(!editing && StringUtils.isBlank(text));
        boolean here = busy && generating == mode;
        emptyHint.setText(here ? T.localized(WAITING_FOR_THE_MODEL) : switch (mode) {
            case SCRIPT -> T.localized(NO_SCRIPT_YET_GENERATE);
            case TAGS -> T.localized(NO_TAGS_YET_GENERATE_THEM);
            case TRANSLATION -> T.localized(NO_TRANSLATION_YET);
        });

        generateButton.setText(here ? T.localized(ABORT) : switch (mode) {
            case SCRIPT -> T.localized(GENERATE_SCRIPT);
            case TAGS -> T.localized(GENERATE_TAGS);
            case TRANSLATION -> T.localized(TRANSLATE);
        });
        generateButton.setIcon((here ? Solid.BAN : mode == MangaPass.TRANSLATION ? Solid.LANGUAGE : Solid.WAND_MAGIC_SPARKLES).create());
        generateButton.setEnabled(!editing && (here || (!busy && !frozen)));

        editButton.setVisible(!editing);
        editButton.setEnabled(!busy && !frozen);
        saveEditButton.setVisible(editing);
        cancelEditButton.setVisible(editing);
        copyButton.setEnabled(StringUtils.isNotBlank(text));
        requestButton.setEnabled(!busy && !editing);

        boolean free = !busy && !editing && !frozen;
        for (IntegerField field : new IntegerField[]{startPart, endPart, contextStart, contextEnd, pageCount}) {
            field.setEnabled(free);
        }
        overrides.setEnabled(free);
        deleteButton.setEnabled(free && !locked);
    }

    /**
     * The dialog locks the structure (deleting sections) while any section generates.
     */
    public void setLocked(boolean locked) {
        this.locked = locked;
        refreshView();
    }

    /**
     * The continuous mode of the window drives the sections: they cannot be generated or changed by hand (a running one can be aborted).
     */
    public void setFrozen(boolean frozen) {
        this.frozen = frozen;
        refreshView();
    }

    private void setEditing(boolean editing, boolean save) {
        if (editing) {
            editArea.setValue(text());
        } else if (save) {
            section.setText(mode, editArea.getValue());
            onChange.run();
        }
        this.editing = editing;
        editArea.setVisible(editing);
        refreshView();
    }

    private void copy() {
        UI.getCurrent().getPage().executeJs("navigator.clipboard.writeText($0)", text());
        Notification.show(switch (mode) {
            case SCRIPT -> T.localized(SCRIPT_COPIED);
            case TAGS -> T.localized(TAGS_COPIED);
            case TRANSLATION -> T.localized(TRANSLATION_COPIED);
        });
    }

    // --- overrides ---

    private String inheritedPrompt() {
        return StringUtils.defaultIfBlank(manga.getPromptOverride(), T.defaults().prompt());
    }

    private String inheritedTagsPrompt() {
        return StringUtils.defaultIfBlank(manga.getTagsPromptOverride(), T.defaults().tagsPrompt());
    }

    private void editOverride(String title, String current, String inherited, Class<? extends PromptData> type, Consumer<String> setter) {
        new TextEditDialog(title, T.localized(EMPTY_OR_UNCHANGED_THE_SETTING), current, inherited, type, value -> {
            setter.accept(value);
            onChange.run();
        }).open();
    }

    // --- the request ---

    private MangaService.Request buildRequest(MangaPass pass) throws Exception {
        return switch (pass) {
            case SCRIPT -> service.buildScriptRequest(manuscript, manga, section, previous.get());
            case TAGS -> service.buildTagsRequest(manuscript, manga, section);
            case TRANSLATION -> service.buildTranslationRequest(manuscript, manga, section, previous.get());
        };
    }

    private void showRequest() {
        try {
            MangaService.Request request = buildRequest(mode);
            Dialog dialog = new Dialog();
            dialog.setHeaderTitle(T.localized(REQUEST));
            dialog.setWidth("70vw");
            dialog.setHeight("80vh");

            Span stats = new Span(statsText(request));
            stats.addClassName(CssStyles.HINT_TEXT);
            TextArea area = new TextArea();
            area.setReadOnly(true);
            area.setWidthFull();
            area.setValue(request.asText());
            VerticalLayout content = new VerticalLayout(stats, area);
            content.setSizeFull();
            content.setPadding(false);
            content.addClassNames(CssStyles.MIN_HEIGHT_0, CssStyles.OVERFLOW_HIDDEN);
            area.addClassName(CssStyles.MIN_HEIGHT_0);
            content.expand(area);
            dialog.add(content);
            dialog.getFooter().add(new Button(T.localized(CLOSE), e -> dialog.close()));
            dialog.open();
        } catch (Exception e) {
            Notification.error(messageOf(e));
        }
    }

    private static String statsText(MangaService.Request request) {
        StringBuilder stats = new StringBuilder(T.localized(ABOUT_TOKENS).formatted(request.promptTokens()));
        if (request.promptLimit() > 0) {
            stats.append(" ").append(T.localized(OF_THE_MODEL_HAS_ROOM).formatted(request.promptLimit()));
        }
        if (request.pass() == MangaPass.TRANSLATION) {
            // the translation gets no lore
            return stats.toString();
        }
        stats.append(". ").append(T.localized(LORE_ENTRIES).formatted(request.loreEntries()));
        if (request.skippedLore() > 0) {
            stats.append(" ").append(T.localized(MORE_DID_NOT_FIT).formatted(request.skippedLore()));
        }
        return stats.toString();
    }

    private String messageOf(Throwable e) {
        return e instanceof IllegalStateException && e.getMessage() != null ? e.getMessage() : InferenceErrors.messageOf(loc, e);
    }

    // --- generation ---

    private void generateOrAbort() {
        if (activeToken != null) {
            activeToken.cancel();
            return;
        }
        start(mode, null);
    }

    /**
     * Whether what the pass writes (the script, the tags or the translation) of the section has any text.
     */
    public boolean hasText(MangaPass pass) {
        return StringUtils.isNotBlank(section.getText(pass));
    }

    /**
     * Shows the section on the screen.
     */
    public void scrollIntoView() {
        getElement().executeJs("this.scrollIntoView({block: 'nearest'})");
    }

    /**
     * Generates the script, the tags or the translation like the button does, for the continuous mode of the window: the view is
     * switched to it. A script followed by the automatic translation is over when the translation is.
     *
     * @param whenDone called when the answer is over (completed, aborted or failed), on the thread of the window
     * @return false when the generation did not start (the section is edited or generating, or the request cannot be made); the
     * reason is shown, and {@code whenDone} is not called
     */
    public boolean generate(MangaPass pass, Consumer<MangaService.Outcome> whenDone) {
        if (activeToken != null || editing) {
            return false;
        }
        modeTabs.setSelectedTab(tabOf(pass));
        return start(pass, whenDone);
    }

    /**
     * Stops the generation of the section, what came in so far is kept.
     */
    public void abort() {
        if (activeToken != null) {
            activeToken.cancel();
        }
    }

    private boolean start(MangaPass pass, Consumer<MangaService.Outcome> whenDone) {
        UI ui = UI.getCurrent();
        try {
            MangaService.Request request = buildRequest(pass);
            if (request.exceedsContext()) {
                Notification.warning(T.localized(THE_REQUEST_ABOUT_TOKENS).formatted(
                        request.promptTokens(), request.promptLimit()));
            } else if (request.skippedLore() > 0) {
                Notification.show(T.localized(LORE_ENTRIES_WERE_LEFT_OUT).formatted(request.skippedLore()));
            }

            section.setOutput(pass, "", "", 0, false);
            generating = pass;
            // the tokens and the time of the request are the book's
            try (UsageContext _ = UsageContext.open(manuscript); Runs.Binding _ = window == null ? null : window.bind()) {
                activeToken = service.stream(request, new Streaming(ui, pass, whenDone));
            }
            onRun.accept(true);
            refreshView();
            return true;
        } catch (Exception e) {
            activeToken = null;
            MangaGeneratorLog.get().warn("Failed to start the generation: {}", e.getMessage(), e);
            Notification.error(messageOf(e));
            refreshView();
            return false;
        }
    }

    /**
     * Brings the answer from the inference thread into the card, not more often than every {@link #REFRESH_NANOS}.
     */
    private final class Streaming implements MangaService.StreamListener {

        private record Snapshot(String text, String reasoning, long millis, boolean finished) {
        }

        private final UI ui;
        private final MangaPass pass;
        private final Consumer<MangaService.Outcome> whenDone;
        private volatile Snapshot snapshot = new Snapshot("", "", 0, false);
        private volatile boolean scheduled;
        private volatile long lastRefresh;

        private Streaming(UI ui, MangaPass pass, Consumer<MangaService.Outcome> whenDone) {
            this.ui = ui;
            this.pass = pass;
            this.whenDone = whenDone;
        }

        @Override
        public void onProgress(String text, String reasoning, long reasoningMillis, boolean reasoningFinished) {
            snapshot = new Snapshot(text, reasoning, reasoningMillis, reasoningFinished);
            long now = System.nanoTime();
            if (!scheduled && now - lastRefresh > REFRESH_NANOS) {
                scheduled = true;
                lastRefresh = now;
                ui.access(() -> {
                    scheduled = false;
                    apply();
                    UIPushGuard.push(ui);
                });
            }
        }

        @Override
        public void onDone(MangaService.Outcome outcome, Throwable error) {
            ui.access(() -> {
                // thinking that was cut short is over too
                Snapshot last = snapshot;
                snapshot = new Snapshot(last.text(), last.reasoning(), last.millis(), !last.reasoning().isEmpty());
                apply();
                activeToken = null;
                onChange.run();
                onRun.accept(false);
                if (outcome == MangaService.Outcome.FAILED) {
                    MangaGeneratorLog.get().warn("Generation failed: {}", error == null ? "" : error.getMessage(), error);
                    Notification.error(InferenceErrors.messageOf(loc, error));
                }
                refreshView();
                if (autoTranslates(outcome)) {
                    // the translation pass follows the script; the continuous mode goes on when it is over
                    if (whenDone == null) {
                        notifyDone(outcome);
                    }
                    if (start(MangaPass.TRANSLATION, whenDone)) {
                        if (whenDone != null) {
                            modeTabs.setSelectedTab(translationTab);
                        }
                    } else if (whenDone != null) {
                        whenDone.accept(MangaService.Outcome.FAILED);
                    }
                } else if (whenDone != null) {
                    whenDone.accept(outcome);
                } else {
                    // a step of the continuous mode does not tell, the dialog tells when the mode is over
                    notifyDone(outcome);
                }
                UIPushGuard.push(ui);
            });
        }

        /** A script was written, and the manga translates every new script. */
        private boolean autoTranslates(MangaService.Outcome outcome) {
            return pass == MangaPass.SCRIPT && outcome == MangaService.Outcome.COMPLETED && manga.isAutoTranslate()
                    && StringUtils.isNotBlank(section.getScript()) && StringUtils.isNotBlank(manga.getTranslationLanguage());
        }

        private void notifyDone(MangaService.Outcome outcome) {
            if (outcome == MangaService.Outcome.CANCELLED) {
                return;
            }
            DesktopNotifier notifier = new DesktopNotifier(ui);
            String source = switch (pass) {
                case SCRIPT -> MangaGeneratorExtension.NOTIFY_SCRIPT;
                case TAGS -> MangaGeneratorExtension.NOTIFY_TAGS;
                case TRANSLATION -> MangaGeneratorExtension.NOTIFY_TRANSLATION;
            };
            if (outcome == MangaService.Outcome.FAILED) {
                notifier.failed(source, false, manuscript.getName());
            } else {
                notifier.finished(source, false, manuscript.getName());
            }
        }

        private void apply() {
            Snapshot s = snapshot;
            String text = pass == MangaPass.TRANSLATION ? MangaService.withoutBlockLines(s.text()) : s.text();
            section.setOutput(pass, text, s.reasoning(), s.millis(), s.finished());
            refreshView();
        }
    }
}
