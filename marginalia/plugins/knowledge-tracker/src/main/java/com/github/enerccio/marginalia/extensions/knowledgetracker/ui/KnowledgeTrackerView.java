package com.github.enerccio.marginalia.extensions.knowledgetracker.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.marginalia.extensions.storytracker.process.RunSettings;
import com.github.enerccio.marginalia.extensions.storytracker.ui.ProcessingPanel;
import com.github.enerccio.marginalia.extensions.storytracker.ui.RunSettingsForm;
import com.vaadin.flow.component.dialog.Dialog;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.marginalia.extensions.knowledgetracker.KnowledgeTrackerExtension;
import com.github.enerccio.marginalia.extensions.knowledgetracker.extract.ChangeApplier;
import com.github.enerccio.marginalia.extensions.knowledgetracker.extract.ChangeLog;
import com.github.enerccio.marginalia.extensions.knowledgetracker.model.*;
import com.github.enerccio.marginalia.extensions.knowledgetracker.service.ExtractionService;
import com.github.enerccio.marginalia.extensions.knowledgetracker.service.ExtractionService.Proposal;
import com.github.enerccio.marginalia.extensions.knowledgetracker.service.KnowledgeProcessService;
import com.github.enerccio.marginalia.extensions.storytracker.process.TrackerProcess.Status;
import com.github.enerccio.marginalia.extensions.knowledgetracker.service.KnowledgeStateService;
import com.github.enerccio.marginalia.extensions.storytracker.process.StaleProposalException;
import com.github.enerccio.marginalia.extensions.storytracker.characters.CharacterTrackerCharacters;
import com.github.enerccio.marginalia.extensions.storytracker.process.BranchProcessor.Report;
import com.github.enerccio.marginalia.extensions.storytracker.process.Part;
import com.github.enerccio.marginalia.extensions.storytracker.process.RunEstimate;
import com.github.enerccio.marginalia.extensions.storytracker.run.TrackerRun;
import com.github.enerccio.marginalia.extensions.storytracker.run.TrackerRuns;
import com.github.enerccio.marginalia.extensions.storytracker.scene.SeparatorText;
import com.github.enerccio.marginalia.extensions.storytracker.ui.ImportCharactersDialog;
import com.github.enerccio.marginalia.extensions.storytracker.ui.ProgressPanel;
import com.github.enerccio.marginalia.extensions.storytracker.ui.UiAccess;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.JavascriptLibrary;
import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;
import com.github.enerccio.marginalia.ui.dialogs.story.StoryEditor;
import com.github.enerccio.llm.commons.ui.widgets.DesktopNotifier;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.*;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.Scroller;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.popover.Popover;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.data.value.ValueChangeMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.*;
import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.knowledgetracker.KnowledgeTrackerLocalization.*;

/**
 * The Knowledge tab of the story sidebar: the tracked characters of the book, what each knows and does not know, the old
 * knowledge that was retracted, and the settings of the plugin. The state is kept in memory while the tab is open and
 * stored in the book after every change.
 */
@Configurable(preConstruction = true)
public class KnowledgeTrackerView extends VerticalLayout {

    @Autowired
    private Localization loc;

    private final KnowledgeStateService service;
    private final KnowledgeProcessService processService;
    private final ExtractionService extractionService;
    private final TrackerRuns<Proposal> runs;
    private final Manuscript manuscript;
    /** The story tab this one belongs to, to scroll it to a part; {@code null} when there is none. */
    private final StoryEditor story;
    private KnowledgeState state;

    /** Ids of the characters that are shown open and of those whose old knowledge is open; kept over a refresh. */
    private final Set<String> open = new HashSet<>();
    private final Set<String> oldOpen = new HashSet<>();
    /** The characters whose items are in selection mode, with the ids of the items that are ticked; kept over a refresh. */
    private final Map<String, Set<String>> selecting = new HashMap<>();

    private final VerticalLayout list = new VerticalLayout();
    /** What the shared panel and the shared settings need of this tracker. */
    private final Processing processing = new Processing();
    private ProcessingPanel<KnowledgeState, Proposal, ChangeLogEntry> panel;
    private Button settingsButton;
    /** A command or a run stored the state: one reload however many commits come in a row. */
    private final Runnable changeRefresh = UiAccess.coalesced(this, () -> {
        state = loadState();
        showSettingsState();
        refresh();
        reloadMassChanges();
    });
    /** The items copied in the <b>Mass changes</b> window, kept while the tab is open so they can be pasted after it was closed. */
    private final List<KnowledgeItem> clipboard = new ArrayList<>();
    /** The open <b>Mass changes</b> window, {@code null} when there is none. */
    private MassChangesDialog massChanges;
    /** Removes the listener that reads the state again when a command changes it, set while the view is attached. */
    private Runnable changeRegistration;

    public KnowledgeTrackerView(Manuscript manuscript, StoryEditor story, KnowledgeStateService service,
                                KnowledgeProcessService processService, ExtractionService extractionService, TrackerRuns<Proposal> runs) {
        this.manuscript = manuscript;
        this.story = story;
        this.service = service;
        this.processService = processService;
        this.extractionService = extractionService;
        this.runs = runs;
        this.state = loadState();

        setSizeFull();
        setPadding(false);
        buildUI();
        refresh();
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        super.onAttach(attachEvent);
        // a command (the command bar, an agent) stores the state behind the back of the view, which keeps it in memory
        changeRegistration = service.onChange(manuscript, changeRefresh);
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        if (changeRegistration != null) {
            changeRegistration.run();
            changeRegistration = null;
        }
        super.onDetach(detachEvent);
    }

    private KnowledgeState loadState() {
        try {
            // the story view keeps the book it was opened with, the state may have been saved since
            return service.load(manuscript);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            return service.read(manuscript);
        }
    }

    private void buildUI() {
        Button add = new Button(T.localized(TRACK_A_CHARACTER), Solid.PLUS.create(), _ -> openCharacterDialog(null));
        add.addThemeVariants(ButtonVariant.LUMO_PRIMARY, ButtonVariant.LUMO_SMALL);

        settingsButton = new Button(Solid.GEAR.create());
        settingsButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ICON);
        settingsButton.setAriaLabel(T.localized(SETTINGS));
        settingsButton.setTooltipText(T.localized(SETTINGS));
        Popover popover = new Popover();
        popover.setTarget(settingsButton);
        popover.setModal(false);
        popover.add(createSettings());
        showSettingsState();

        Button reload = new Button(Solid.ARROWS_ROTATE.create(), _ -> changeRefresh.run());
        reload.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ICON);
        reload.setAriaLabel(T.localized(REFRESH));
        reload.setTooltipText(T.localized(REFRESH));

        Button mass = new Button(Solid.TABLE_LIST.create(), _ -> openMassChanges());
        mass.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ICON);
        mass.setAriaLabel(T.localized(MASS_CHANGES));
        mass.setTooltipText(T.localized(CHANGE_MANY_ITEMS_AT_ONCE));

        Button importCharacters = new Button(Solid.USER_PLUS.create(), _ -> openImportCharacters());
        importCharacters.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ICON);
        importCharacters.setAriaLabel(T.localized(IMPORT_FROM_THE_CHARACTER_TRACKER));
        importCharacters.setTooltipText(T.localized(IMPORT_FROM_THE_CHARACTER_TRACKER));

        Button metCharacters = new Button(Solid.HANDSHAKE.create(), _ -> openMetCharacters());
        metCharacters.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ICON);
        metCharacters.setAriaLabel(T.localized(WHO_HAS_MET_WHOM));
        metCharacters.setTooltipText(T.localized(WHO_HAS_MET_WHOM));

        HorizontalLayout toolbar = new HorizontalLayout(add, importCharacters, metCharacters, mass, reload, settingsButton);
        toolbar.setAlignItems(Alignment.CENTER);
        toolbar.setPadding(true);
        toolbar.setSpacing(false);
        toolbar.setWidthFull();

        list.setPadding(false);
        list.addClassName(KnowledgeTrackerStyles.LIST);
        list.setSpacing(false);
        Scroller scroller = new Scroller(list);
        scroller.setSizeFull();

        panel = new ProcessingPanel<>(manuscript, processService, runs, processing);
        panel.addClassNames(KnowledgeTrackerStyles.CARD, KnowledgeTrackerStyles.PANEL);
        panel.setReload(changeRefresh);
        panel.dockInto(toolbar, scroller);
        list.add(panel);

        add(toolbar, scroller);
        setFlexGrow(1, scroller);
    }

    // --- settings ---

    /** The button is green while the knowledge is put into the prompt. */
    private void showSettingsState() {
        if (state.getSettings().isInPrompt()) {
            settingsButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS);
        } else {
            settingsButton.removeThemeVariants(ButtonVariant.LUMO_SUCCESS);
        }
    }

    private Component createSettings() {
        BookSettings settings = state.getSettings();

        Checkbox inPrompt = new Checkbox(T.localized(IN_PROMPT), settings.isInPrompt());
        inPrompt.setTooltipText(T.localized(INSERT_WHAT_THE_PRESENT_CHARACTERS_KNOW));
        inPrompt.addValueChangeListener(e -> {
            state.getSettings().setInPrompt(e.getValue());
            showSettingsState();
            saveState();
        });

        IntegerField depth = new IntegerField(T.localized(DEPTH));
        depth.setHelperText(T.localized(MESSAGES_AFTER_THE_KNOWLEDGE));
        depth.setMin(0);
        depth.setStepButtonsVisible(true);
        depth.setValue(settings.getDepth());
        depth.setWidthFull();
        depth.addValueChangeListener(e -> {
            if (e.getValue() != null && e.getValue() >= 0) {
                state.getSettings().setDepth(e.getValue());
                saveState();
            }
        });

        Select<LLMRole> role = new Select<>();
        role.setLabel(T.localized(ROLE));
        // text the model reads, not the result of a function call
        role.setItems(LLMRole.SYSTEM, LLMRole.ASSISTANT, LLMRole.USER);
        role.setItemLabelGenerator(r -> T.localized(r == LLMRole.SYSTEM ? SYSTEM : r == LLMRole.ASSISTANT ? ASSISTANT : USER));
        role.setValue(settings.getRole());
        role.setWidthFull();
        role.addValueChangeListener(e -> {
            if (e.getValue() != null) {
                state.getSettings().setRole(e.getValue());
                saveState();
            }
        });

        Checkbox closedWorld = new Checkbox(T.localized(SAY_THAT_NOTHING_ELSE_IS_KNOWN), settings.isClosedWorld());
        closedWorld.setTooltipText(T.localized(THE_CHARACTER_HAS_NEVER_MET_OR_HEARD));
        closedWorld.addValueChangeListener(e -> {
            state.getSettings().setClosedWorld(e.getValue());
            saveState();
        });

        Checkbox annotationFacts = new Checkbox(T.localized(GIVE_THE_FACTS_TO_THE_ANNOTATION), settings.isFactsForAnnotation());
        annotationFacts.setTooltipText(T.localized(WHEN_A_MODEL_ANNOTATES_A_PART));
        annotationFacts.addValueChangeListener(e -> {
            state.getSettings().setFactsForAnnotation(e.getValue());
            saveState();
        });

        TextArea bookSeparators = separatorsField(T.localized(SEPARATORS_OF_THIS_BOOK), SeparatorText.format(settings.getSeparators()));
        bookSeparators.setHelperText(T.localized(SEPARATORS_HELP));
        bookSeparators.addValueChangeListener(e -> {
            state.getSettings().setSeparators(SeparatorText.parse(e.getValue()));
            saveState();
        });

        TextArea mySeparators = separatorsField(T.localized(MY_SEPARATORS), SeparatorText.format(userSeparators()));
        mySeparators.addValueChangeListener(e -> {
            try {
                service.saveUserSeparators(SeparatorText.parse(e.getValue()));
            } catch (Exception ex) {
                UIUtils.internalServerError(loc, ex);
            }
        });

        VerticalLayout controls = new VerticalLayout(inPrompt, depth, role, closedWorld, annotationFacts,
                createRunSettings(settings), bookSeparators, mySeparators);
        controls.addClassName(KnowledgeTrackerStyles.SETTINGS);
        controls.setPadding(false);
        controls.setSpacing(false);
        return controls;
    }

    /** How the story is read: the shared settings, with what only the Knowledge Tracker has. */
    private RunSettingsForm createRunSettings(BookSettings settings) {
        RunSettingsForm form = new RunSettingsForm(settings, extractionService.models(), processing);
        form.tidyEvery().setHelperText(null);

        Checkbox extract = new Checkbox(T.localized(READ_WHAT_THE_CHARACTERS_LEARN), settings.isExtractWithModel());
        extract.setTooltipText(T.localized(ASK_THE_MODEL_WHAT_EACH_TRACKED));
        Checkbox readBack = new Checkbox(T.localized(LET_THE_MODEL_READ_EARLIER_PARTS), settings.isReadEarlierParts());
        readBack.setTooltipText(T.localized(WHEN_AN_ITEM_CAME_FROM_AN_EARLIER_PART));
        readBack.addValueChangeListener(e -> {
            state.getSettings().setReadEarlierParts(e.getValue());
            saveState();
        });
        IntegerField tidyParts = new IntegerField(T.localized(TIDY_PARTS_OF_CONTEXT));
        tidyParts.setMin(1);
        tidyParts.setStepButtonsVisible(true);
        tidyParts.setValue(settings.getTidyContextParts());
        tidyParts.setHelperText(T.localized(THE_LAST_PROCESSED_PARTS_THE_TIDY_PASS_READS));
        tidyParts.setWidthFull();
        tidyParts.addValueChangeListener(e -> {
            if (e.getValue() != null && e.getValue() >= 1) {
                state.getSettings().setTidyContextParts(e.getValue());
                saveState();
            }
        });
        IntegerField tidyMin = new IntegerField(T.localized(TIDY_FROM_N_ITEMS));
        tidyMin.setMin(2);
        tidyMin.setStepButtonsVisible(true);
        tidyMin.setValue(settings.getTidyMinItems());
        tidyMin.setHelperText(T.localized(A_CHARACTER_WITH_FEWER_ITEMS_IS_NOT_TIDIED));
        tidyMin.setWidthFull();
        tidyMin.addValueChangeListener(e -> {
            if (e.getValue() != null && e.getValue() >= 2) {
                state.getSettings().setTidyMinItems(e.getValue());
                saveState();
            }
        });
        form.insertAfter(form.automatic(), extract);
        form.insertAfter(form.ask(), readBack);
        form.insertAfter(form.tidyEvery(), tidyParts, tidyMin);

        Runnable enable = () -> {
            boolean on = extract.getValue();
            form.setReadsWithModel(on);
            form.tidyEvery().setEnabled(on && form.tidyAutomatically().getValue());
            readBack.setEnabled(on);
            tidyParts.setEnabled(on);
            tidyMin.setEnabled(on);
        };
        extract.addValueChangeListener(e -> {
            state.getSettings().setExtractWithModel(e.getValue());
            enable.run();
            saveState();
        });
        form.tidyAutomatically().addValueChangeListener(_ -> enable.run());
        enable.run();
        return form;
    }

    private static TextArea separatorsField(String label, String value) {
        TextArea field = new TextArea(label);
        field.setWidthFull();
        field.setMinHeight("80px");
        field.setValue(value);
        field.setValueChangeMode(ValueChangeMode.LAZY);
        field.setValueChangeTimeout(1000);
        return field;
    }

    private List<String> userSeparators() {
        try {
            return service.getUserSeparators();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            return List.of();
        }
    }

    // --- processing ---

    /** What the shared panel ({@link ProcessingPanel}) and the shared settings ({@link RunSettingsForm}) need of the Knowledge Tracker. */
    private class Processing implements ProcessingPanel.Tracker<KnowledgeState, Proposal, ChangeLogEntry>, RunSettingsForm.Tracker {

        @Override
        public KnowledgeState load() {
            // the view has read it: the panel and the cards show the same state
            return state;
        }

        @Override
        public boolean folds() {
            return false;
        }

        @Override
        public String title() {
            return T.localized(PROCESSING);
        }

        @Override
        public String processHint() {
            return T.localized(READ_THE_PARTS_THAT_ARE_NOT_PROCESSED);
        }

        @Override
        public String tidyLabel() {
            return T.localized(TIDY_KNOWLEDGE);
        }

        @Override
        public String tidyHint() {
            return T.localized(DROP_OR_MERGE_ITEMS_THAT_ARE_NOT_WORTH_KEEPING);
        }

        @Override
        public boolean canTidy(Status status) {
            return readsWithModel();
        }

        @Override
        public String confirmSeries(RunEstimate estimate) {
            return T.localized(READ_N_PARTS_IN_N_REQUESTS).formatted(estimate.parts(), estimate.runs(), estimate.storyTokens());
        }

        @Override
        public boolean readsWithModel() {
            return state.getSettings().isExtractWithModel();
        }

        /** Only notes who has met whom, which is quick. */
        @Override
        public void readWithoutModel(int maxParts) throws Exception {
            Report report = processService.process(manuscript, true, null, maxParts > 0 ? maxParts : KnowledgeProcessService.NO_LIMIT);
            Notification.success(report.processed() > 0 ? T.localized(PROCESSED_N_PARTS).formatted(report.processed())
                    : T.localized(NOTHING_NEW_TO_PROCESS));
        }

        @Override
        public void reprocessWithoutModel(Part part) throws Exception {
            processService.reprocessFrom(manuscript, part.uuid(), true);
        }

        @Override
        public String reprocessQuestion(int position) {
            return T.localized(REPROCESS_FROM_PART).formatted(position);
        }

        @Override
        public void started(TrackerRun<Proposal> run) {
            notifyWhenOver(run);
        }

        @Override
        public List<ChangeLogEntry> changeLog(KnowledgeState knowledge) {
            return knowledge.getChangeLog();
        }

        @Override
        public String describe(ChangeLogEntry entry) {
            Integer position = panel.positionOf(entry.getMessageUuid());
            return T.localized(entry.getType() == ChangeLogEntry.Type.ADDED ? ADDED_TO : RETRACTED_FROM).formatted(entry.getCharacterName())
                    + (position == null ? "" : " (" + T.localized(PART_N).formatted(position) + ")") + ": " + entry.getText();
        }

        @Override
        public boolean canRevert(KnowledgeState knowledge, ChangeLogEntry entry) {
            return ChangeLog.canRevert(knowledge, entry);
        }

        @Override
        public String changedSince() {
            return T.localized(THE_ITEM_HAS_BEEN_CHANGED_SINCE);
        }

        @Override
        public boolean countsRetracted() {
            return true;
        }

        @Override
        public ProgressPanel<Proposal> progress(TrackerRun<Proposal> run) {
            return KnowledgeRunScreens.panel(run);
        }

        @Override
        public String heldLabel(Proposal held) {
            return T.localized(CHANGES_FROM_A_COMMAND_TO_REVIEW).formatted(held.changeCount());
        }

        @Override
        public Dialog review(Proposal held, Runnable apply, Runnable cancel) {
            return KnowledgeRunScreens.review(1, held, apply, cancel);
        }

        @Override
        public void commitHeld(Proposal held) throws Exception {
            try {
                if (held.tidy()) {
                    ChangeApplier.Result result = extractionService.commitTidy(manuscript, held, false);
                    Notification.success(T.localized(TIDY_DONE).formatted(result.retracted(), result.added()));
                } else {
                    ChangeApplier.Result result = extractionService.commit(manuscript, held);
                    Notification.success(T.localized(DONE_PARTS_ADDED_RETRACTED).formatted(held.parts().size(), result.added(), result.retracted()));
                }
            } catch (StaleProposalException e) {
                Notification.warning(T.localized(THE_STORY_CHANGED_RUN_THE_COMMAND_AGAIN));
            }
        }

        @Override
        public void change(Consumer<RunSettings> change) {
            change.accept(state.getSettings());
            saveState();
        }

        @Override
        public String automaticHint() {
            return T.localized(BEFORE_A_GENERATION_THE_NEW_PARTS);
        }

        @Override
        public String askHint() {
            return T.localized(SHOW_WHAT_THE_MODEL_FOUND);
        }

        @Override
        public String bookDefaultsHint() {
            return T.localized(A_BOOK_WHERE_THE_TRACKER_WAS_NEVER_USED_STARTS_WITH_THEM);
        }

        @Override
        public boolean hasBookDefaults() {
            return service.getBookDefaults() != null;
        }

        @Override
        public void saveBookDefaults() throws Exception {
            service.saveBookDefaults(state.getSettings());
        }

        @Override
        public void clearBookDefaults() throws Exception {
            service.clearBookDefaults();
        }
    }

    /**
     * Tells the user, with a desktop notification, when a run they started has read the story and waits for the review, is done or
     * failed. The runs the extension starts by itself while a part is generated are not told: nobody asked for them.
     */
    private void notifyWhenOver(TrackerRun<Proposal> run) {
        UI ui = UI.getCurrent();
        java.util.concurrent.atomic.AtomicReference<TrackerRun.Phase> last = new java.util.concurrent.atomic.AtomicReference<>();
        run.addListener(status -> {
            TrackerRun.Phase phase = status.phase();
            boolean failed = phase == TrackerRun.Phase.FAILED;
            if ((failed || phase == TrackerRun.Phase.DONE || phase == TrackerRun.Phase.REVIEW) && last.getAndSet(phase) != phase) {
                UiAccess.run(ui, () -> {
                    DesktopNotifier notifier = new DesktopNotifier(ui);
                    if (failed) {
                        notifier.failed(KnowledgeTrackerExtension.NOTIFY_EXTRACT, false, manuscript.getName());
                    } else {
                        notifier.finished(KnowledgeTrackerExtension.NOTIFY_EXTRACT, false, manuscript.getName());
                    }
                });
            } else if (!phase.isFinished() && phase != TrackerRun.Phase.REVIEW) {
                // a new request of the series: the next review is told again
                last.set(phase);
            }
        });
    }

    /** Whether the tab is the one of this book. */
    public boolean isFor(Manuscript book) {
        return book != null && manuscript.getUuid().equals(book.getUuid());
    }

    /** Shows the run (the panel of the runs was clicked): its progress, and the review when its proposal waits. */
    public void showRun(TrackerRun<Proposal> run) {
        panel.showRun(run);
    }

    // --- characters ---

    private void refresh() {
        // the panel stays: taking it off the page would close the window of its run
        list.getChildren().filter(child -> child != panel).toList().forEach(list::remove);
        panel.refresh();
        if (state.getCharacters().isEmpty()) {
            Div empty = new Div(new Span(T.localized(NO_CHARACTER_IS_TRACKED_YET)));
            empty.addClassName(KnowledgeTrackerStyles.EMPTY);
            list.add(empty);
            return;
        }
        for (TrackedCharacter character : state.getCharacters()) {
            list.add(createCard(character));
        }
    }

    /** <b>Mass changes</b>: the items of all the characters in grids with check boxes, export and import. */
    private void openMassChanges() {
        massChanges = new MassChangesDialog(manuscript.getName(), () -> state, this::persist, panel::positionOf, clipboard);
        massChanges.addOpenedChangeListener(e -> {
            if (!e.isOpened()) {
                massChanges = null;
            }
        });
        massChanges.open();
    }

    /** The state was read again: the open mass changes window shows it. */
    private void reloadMassChanges() {
        if (massChanges != null) {
            massChanges.reload();
        }
    }

    private void openImportCharacters() {
        try {
            List<CharacterTrackerCharacters.Candidate> all = service.characterTrackerCharacters(manuscript);
            Checkbox relationsAsMet = new Checkbox(T.localized(RELATIONSHIPS_ARE_MEETINGS));
            relationsAsMet.setHelperText(T.localized(AN_IMPORTED_CHARACTER_HAS_MET_THE_PEOPLE));
            new ImportCharactersDialog(all, CharacterTrackerImport.untracked(state, all), relationsAsMet, null, chosen -> {
                CharacterTrackerImport.ImportResult result = CharacterTrackerImport.importInto(state, chosen, relationsAsMet.getValue());
                persist();
                Notification.success(T.localized(N_CHARACTERS_NOW_TRACKED).formatted(result.added(), result.met()));
            }).open();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /**
     * <b>Who has met whom</b>: tick the tracked characters one has met; each change is stored, the list is shown on close.
     * It needs two tracked characters.
     */
    private void openMetCharacters() {
        if (state.getCharacters().size() < 2) {
            Notification.warning(T.localized(TRACK_AT_LEAST_TWO_CHARACTERS));
            return;
        }
        new MetCharactersDialog(() -> state, this::saveState, this::refresh).open();
    }

    private void openCharacterDialog(TrackedCharacter character) {
        new TrackedCharacterDialog(state, character, this::persist).open();
    }

    private void confirmDeleteCharacter(TrackedCharacter character) {
        ConfirmDialog.show(T.localized(DELETE_THE_TRACKED_CHARACTER_AND_ALL).formatted(character.getName()), () -> {
            state.deleteCharacter(character.getId());
            open.remove(character.getId());
            oldOpen.remove(character.getId());
            selecting.remove(character.getId());
            persist();
        });
    }

    private Component createCard(TrackedCharacter character) {
        boolean isOpen = open.contains(character.getId());

        Button toggle = new Button((isOpen ? Solid.CHEVRON_UP : Solid.CHEVRON_DOWN).create(), _ -> {
            if (!open.remove(character.getId())) {
                open.add(character.getId());
            }
            refresh();
        });
        toggle.setAriaLabel(T.localized(SHOW_WHAT_THE_CHARACTER_KNOWS));

        Div name = new Div(new Span(character.getName()));
        name.addClassName(KnowledgeTrackerStyles.NAME);
        Div title = new Div(name);
        title.addClassName(KnowledgeTrackerStyles.CARD_TITLE);
        if (!character.getAliases().isEmpty()) {
            Div aliases = new Div(new Span(String.join(", ", character.getAliases())));
            aliases.addClassName(KnowledgeTrackerStyles.ALIASES);
            title.add(aliases);
        }
        Div counts = new Div(new Span(T.localized(ITEMS_ACTIVE_OLD)
                .formatted(character.activeItems().size(), character.oldItems().size())));
        counts.addClassName(KnowledgeTrackerStyles.COUNTS);
        title.add(counts);

        Button edit = iconButton(Solid.PEN, T.localized(EDIT), _ -> openCharacterDialog(character));
        Button delete = iconButton(Solid.TRASH, T.localized(DELETE), _ -> confirmDeleteCharacter(character));
        Div actions = new Div(edit, delete);
        actions.addClassName(KnowledgeTrackerStyles.ACTIONS);

        toggle.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ICON, ButtonVariant.LUMO_SMALL);
        Div header = new Div(toggle, title, actions);
        header.addClassName(KnowledgeTrackerStyles.CARD_HEADER);

        Div card = new Div(header);
        card.addClassName(KnowledgeTrackerStyles.CARD);
        if (isOpen) {
            card.add(createBody(character));
        }
        return card;
    }

    private Component createBody(TrackedCharacter character) {
        Div body = new Div();
        body.addClassName(KnowledgeTrackerStyles.BODY);

        Set<String> selected = selecting.get(character.getId());
        Runnable[] selectionChanged = {() -> { }};
        // the newest knowledge on top: the items are stored in the order they were added
        List<KnowledgeItem> active = newestFirst(character.activeItems());
        if (active.isEmpty()) {
            Div none = new Div(new Span(T.localized(NOTHING_IS_KNOWN_YET)));
            none.addClassName(KnowledgeTrackerStyles.EMPTY);
            body.add(none);
        }
        for (KnowledgeItem item : active) {
            body.add(createItem(character, item, false, selected, () -> selectionChanged[0].run()));
        }

        body.add(createItemBar(character, selected, selectionChanged));

        if (!character.getMet().isEmpty()) {
            String names = String.join(", ", character.getMet().stream().map(MetPerson::getName).toList());
            Div met = new Div(new Span(T.localized(HAS_MET).formatted(names)));
            met.addClassName(KnowledgeTrackerStyles.MET);
            body.add(met);
        }

        List<KnowledgeItem> old = newestFirst(character.oldItems());
        if (!old.isEmpty()) {
            VerticalLayout oldItems = new VerticalLayout();
            oldItems.setPadding(false);
            oldItems.setSpacing(false);
            old.forEach(item -> oldItems.add(createItem(character, item, true, selected, () -> selectionChanged[0].run())));
            // collapsed by default; whether it is open is a convenience of this view
            Details details = new Details(T.localized(OLD_KNOWLEDGE).formatted(old.size()), oldItems);
            details.addClassName(KnowledgeTrackerStyles.OLD);
            details.setOpened(oldOpen.contains(character.getId()));
            details.addOpenedChangeListener(e -> {
                if (e.isOpened()) {
                    oldOpen.add(character.getId());
                } else {
                    oldOpen.remove(character.getId());
                }
            });
            body.add(details);
        }
        return body;
    }

    /**
     * The buttons under the active items: add knowledge and select. In selection mode (the items have check boxes) select all, delete
     * the ticked items after one question, and leave the mode.
     *
     * @param selected         the ids of the ticked items, {@code null} when the character is not in selection mode
     * @param selectionChanged set to what updates the delete button when a check box is ticked
     */
    private Component createItemBar(TrackedCharacter character, Set<String> selected, Runnable[] selectionChanged) {
        Div bar = new Div();
        bar.addClassName(KnowledgeTrackerStyles.ITEM_BAR);
        if (selected == null) {
            Button addItem = new Button(T.localized(ADD_KNOWLEDGE), Solid.PLUS.create(), _ -> openItemDialog(character, null));
            addItem.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_SMALL);
            Button select = new Button(T.localized(SELECT_ITEMS), Solid.LIST_CHECK.create(), _ -> {
                selecting.put(character.getId(), new HashSet<>());
                // the old items are part of the selection: show them
                oldOpen.add(character.getId());
                refresh();
            });
            select.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_SMALL);
            select.setEnabled(!character.getItems().isEmpty());
            bar.add(addItem, select);
            return bar;
        }
        Button delete = new Button(Solid.TRASH.create(), _ -> {
            List<String> ids = new ArrayList<>(selected);
            ConfirmDialog.show(T.localized(DELETE_N_ITEMS_FOR_GOOD).formatted(ids.size()), () -> {
                character.deleteItems(ids);
                selecting.remove(character.getId());
                persist();
            });
        });
        delete.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_SMALL);
        selectionChanged[0] = () -> {
            delete.setText(T.localized(DELETE_SELECTED).formatted(selected.size()));
            delete.setEnabled(!selected.isEmpty());
        };
        selectionChanged[0].run();

        boolean all = !character.getItems().isEmpty() && selected.size() == character.getItems().size();
        Button toggleAll = new Button(T.localized(all ? DESELECT_ALL : SELECT_ALL), Solid.CHECK_DOUBLE.create(), _ -> {
            selected.clear();
            if (!all) {
                character.getItems().forEach(item -> selected.add(item.getId()));
            }
            refresh();
        });
        toggleAll.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_SMALL);
        Button done = new Button(T.localized(CANCEL), _ -> {
            selecting.remove(character.getId());
            refresh();
        });
        done.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_SMALL);
        bar.add(delete, toggleAll, done);
        return bar;
    }

    private Component createItem(TrackedCharacter character, KnowledgeItem item, boolean old, Set<String> selected, Runnable selectionChanged) {
        boolean knows = item.getKind() == ItemKind.KNOWS;
        Span kind = new Span(knows ? T.localized(KNOWS) : T.localized(DOES_NOT_KNOW));
        kind.addClassName(KnowledgeTrackerStyles.KIND);
        if (!knows) {
            kind.addClassName(KnowledgeTrackerStyles.KIND_NOT);
        }

        Span words = new Span(item.getText());
        if (old) {
            words.addClassName(KnowledgeTrackerStyles.OLD_ITEM);
        }
        Div text = new Div(words);
        text.addClassName(KnowledgeTrackerStyles.ITEM_TEXT);
        Component source = createSourceLink(item.getSourceMessage());
        if (source != null) {
            text.add(source);
        }
        if (old) {
            text.add(createOldReason(item));
        }

        if (selected != null) {
            // selection mode: a check box instead of the buttons, ticking changes only the delete button, not the whole tab
            Checkbox tick = new Checkbox(selected.contains(item.getId()));
            tick.setAriaLabel(T.localized(SELECT_THIS_ITEM));
            tick.addValueChangeListener(e -> {
                if (e.getValue()) {
                    selected.add(item.getId());
                } else {
                    selected.remove(item.getId());
                }
                selectionChanged.run();
            });
            Div selectable = new Div(tick, kind, text);
            selectable.addClassName(KnowledgeTrackerStyles.ITEM);
            return selectable;
        }

        Div actions = new Div();
        actions.addClassName(KnowledgeTrackerStyles.ACTIONS);
        if (old) {
            actions.add(iconButton(Solid.COPY, T.localized(COPY), _ -> copy(item)));
        } else if (item.getOrigin() == ItemOrigin.LEARNED) {
            // the tidy pass never sees a locked item (the story can still contradict it); what the user wrote is never tidied anyway
            boolean locked = item.isLocked();
            Button lock = iconButton(locked ? Solid.LOCK : Solid.LOCK_OPEN,
                    locked ? T.localized(LOCKED_THE_TIDY_PASS_LEAVES_IT_ALONE) : T.localized(LOCK_IT_SO_THAT_THE_TIDY_PASS_LEAVES_IT_ALONE), _ -> {
                        item.setLocked(!item.isLocked());
                        persist();
                    });
            if (locked) {
                lock.addClassName(KnowledgeTrackerStyles.LOCKED);
            }
            actions.add(lock);
        }
        actions.add(iconButton(Solid.PEN, T.localized(EDIT_ITEM), _ -> openItemDialog(character, item)));
        if (old) {
            actions.add(iconButton(Solid.ROTATE_LEFT, T.localized(RESTORE) + ": " + T.localized(MAKE_IT_ACTIVE_AGAIN), _ -> {
                item.restore();
                persist();
            }));
        } else {
            actions.add(iconButton(Solid.BAN, T.localized(RETRACT) + ": " + T.localized(NOT_TRUE_ANY_MORE_KEEP_IT_AS_OLD), _ -> {
                item.retractByHand();
                persist();
            }));
        }
        actions.add(iconButton(Solid.TRASH, T.localized(DELETE), _ -> ConfirmDialog.show(T.localized(DELETE_THIS_ITEM_FOR_GOOD), () -> {
            character.deleteItem(item.getId());
            persist();
        })));

        Div row = new Div(kind, text, actions);
        row.addClassName(KnowledgeTrackerStyles.ITEM);
        return row;
    }

    private static List<KnowledgeItem> newestFirst(List<KnowledgeItem> items) {
        List<KnowledgeItem> reversed = new ArrayList<>(items);
        Collections.reverse(reversed);
        return reversed;
    }

    /**
     * The small number of the part the item was learned in, which scrolls the story to that part. Nothing for an item that was written
     * by hand, and for one whose part is not on the active branch any more (another branch, or the part was deleted): the story can
     * only show the parts of the active branch.
     */
    private Component createSourceLink(String messageUuid) {
        Integer position = messageUuid == null ? null : panel.positionOf(messageUuid);
        Long id = position == null ? null : panel.partOf(messageUuid).id();
        if (position == null) {
            return null;
        }
        Span link = new Span("#" + position);
        link.addClassName(KnowledgeTrackerStyles.SOURCE);
        if (story != null && id != null) {
            link.addClassName(KnowledgeTrackerStyles.SOURCE_LINK);
            link.getElement().setAttribute("title", T.localized(SHOW_PART_IN_THE_STORY).formatted(position));
            link.getElement().setAttribute("role", "link");
            link.getElement().setAttribute("tabindex", "0");
            link.addClickListener(_ -> story.scrollToMessage(id));
            link.getElement().addEventListener("keydown", _ -> story.scrollToMessage(id)).setFilter("event.key === 'Enter'");
        }
        return link;
    }

    /**
     * Why an old item is old: retracted (with the part whose processing retracted it, while that part is on the active branch),
     * declined in a review, or tidied.
     */
    private Component createOldReason(KnowledgeItem item) {
        Span reason = new Span(T.localized(switch (item.getOldReason()) {
            case RETRACTED -> RETRACTED;
            case REJECTED -> DECLINED;
            case TIDIED -> TIDIED;
        }));
        reason.addClassName(KnowledgeTrackerStyles.OLD_REASON);
        Component part = item.getOldReason() == OldReason.RETRACTED ? createSourceLink(item.getRetractedAt()) : null;
        if (part != null) {
            reason.add(part);
        }
        return reason;
    }

    private void openItemDialog(TrackedCharacter character, KnowledgeItem existing) {
        new ItemDialog(existing, (text, kind) -> {
            if (existing == null) {
                character.getItems().add(KnowledgeItem.manual(text, kind));
            } else {
                existing.edit(text, kind);
            }
            persist();
        }).open();
    }

    private void copy(KnowledgeItem item) {
        getUI().ifPresent(ui -> JavascriptLibrary.copyToClipboard(ui.getPage(), item.getText()));
        Notification.success(T.localized(COPIED));
    }

    private static Button iconButton(Solid icon, String label, ComponentEventListener<ClickEvent<Button>> listener) {
        Button button = new Button(icon.create(), listener);
        button.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ICON, ButtonVariant.LUMO_SMALL);
        button.setAriaLabel(label);
        button.setTooltipText(label);
        return button;
    }

    /**
     * Stores the state after a change to the characters or items and shows it.
     */
    private void persist() {
        saveState();
        refresh();
    }

    private void saveState() {
        try {
            service.save(manuscript, state);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }
}
