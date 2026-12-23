package com.github.enerccio.marginalia.extensions.statetracker.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.marginalia.extensions.storytracker.process.RunSettings;
import com.github.enerccio.marginalia.extensions.storytracker.ui.ProcessingPanel;
import com.github.enerccio.marginalia.extensions.storytracker.ui.RunSettingsForm;
import com.vaadin.flow.component.dialog.Dialog;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.marginalia.extensions.statetracker.extract.StateApplier;
import com.github.enerccio.marginalia.extensions.statetracker.extract.StateLog;
import com.github.enerccio.marginalia.extensions.statetracker.model.*;
import com.github.enerccio.marginalia.extensions.statetracker.service.StateExtractionService;
import com.github.enerccio.marginalia.extensions.statetracker.service.StateExtractionService.Proposal;
import com.github.enerccio.marginalia.extensions.statetracker.service.StateProcessService;
import com.github.enerccio.marginalia.extensions.statetracker.service.StateService;
import com.github.enerccio.marginalia.extensions.storytracker.characters.CharacterTrackerCharacters;
import com.github.enerccio.marginalia.extensions.storytracker.process.Part;
import com.github.enerccio.marginalia.extensions.storytracker.process.ProcessedPart;
import com.github.enerccio.marginalia.extensions.storytracker.process.RunEstimate;
import com.github.enerccio.marginalia.extensions.storytracker.run.TrackerRun;
import com.github.enerccio.marginalia.extensions.storytracker.run.TrackerRuns;
import com.github.enerccio.marginalia.extensions.storytracker.scene.SeparatorText;
import com.github.enerccio.marginalia.extensions.storytracker.ui.ImportCharactersDialog;
import com.github.enerccio.marginalia.extensions.storytracker.ui.ProgressPanel;
import com.github.enerccio.marginalia.extensions.storytracker.ui.UiAccess;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.DetachEvent;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.checkbox.CheckboxGroup;
import com.vaadin.flow.component.checkbox.CheckboxGroupVariant;
import com.vaadin.flow.component.datepicker.DatePicker;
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
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.*;
import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.statetracker.StateTrackerLocalization.*;

/**
 * The State tab of the story sidebar: the tracked characters of the book with the current values of their categories and the
 * history of each, the categories of the book, and the settings of the block.
 */
@Configurable
public class StateTrackerView extends VerticalLayout {

    @Autowired
    private Localization loc;

    private final StateService service;
    private final StateProcessService processService;
    private final StateExtractionService extractionService;
    private final TrackerRuns<Proposal> runs;
    private final Manuscript manuscript;
    private StateBook state;

    private final VerticalLayout list = new VerticalLayout();
    /** What the shared panel and the shared settings need of this tracker. */
    private final Processing processing = new Processing();
    private ProcessingPanel<StateBook, Proposal, StateLogEntry> panel;
    private Button settingsButton;
    /** Ids of the characters whose card is shown open (collapsed by default); kept over a refresh. */
    private final Set<String> open = new HashSet<>();
    /** The categories (character id + category id) whose history is shown open; kept over a refresh. */
    private final Set<String> historyOpen = new HashSet<>();
    /** A command stored the state: one reload however many come in a row. */
    private final Runnable changeRefresh = UiAccess.coalesced(this, () -> {
        state = loadState();
        showSettingsState();
        refresh();
    });
    /** Removes the listener that reads the state again when a command changes it, set while the view is attached. */
    private Runnable changeRegistration;

    public StateTrackerView(Manuscript manuscript, StateService service, StateProcessService processService,
                            StateExtractionService extractionService, TrackerRuns<Proposal> runs) {
        this.manuscript = manuscript;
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

    /** Whether the view shows {@code book}. */
    public boolean isFor(Manuscript book) {
        return book != null && manuscript.getUuid().equals(book.getUuid());
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        super.onAttach(attachEvent);
        // a command (the command bar, an agent) stores the state behind the back of the view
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

    private StateBook loadState() {
        try {
            return service.load(manuscript);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            return service.read(manuscript);
        }
    }

    private void buildUI() {
        Button add = new Button(T.localized(TRACK_A_CHARACTER), Solid.PLUS.create(), _ -> openCharacterDialog(null));
        add.addThemeVariants(ButtonVariant.LUMO_PRIMARY, ButtonVariant.LUMO_SMALL);

        Button importCharacters = iconButton(Solid.USER_PLUS, T.localized(IMPORT_FROM_THE_CHARACTER_TRACKER), this::openImportCharacters);

        Button categories = iconButton(Solid.TAGS, T.localized(CATEGORIES_OF_THIS_BOOK), () -> openCategories());

        Button reload = iconButton(Solid.ARROWS_ROTATE, T.localized(REFRESH), changeRefresh);

        settingsButton = new Button(Solid.GEAR.create());
        settingsButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ICON);
        settingsButton.setAriaLabel(T.localized(SETTINGS));
        settingsButton.setTooltipText(T.localized(SETTINGS));
        Popover popover = new Popover();
        popover.setTarget(settingsButton);
        popover.setModal(false);
        popover.add(createSettings());
        showSettingsState();

        HorizontalLayout toolbar = new HorizontalLayout(add, importCharacters, categories, reload, settingsButton);
        toolbar.setAlignItems(Alignment.CENTER);
        toolbar.setPadding(true);
        toolbar.setSpacing(false);
        toolbar.setWidthFull();

        list.setPadding(false);
        list.setSpacing(false);
        list.addClassName(StateTrackerStyles.LIST);
        Scroller scroller = new Scroller(list);
        scroller.setSizeFull();

        panel = new ProcessingPanel<>(manuscript, processService, runs, processing);
        panel.addClassNames(StateTrackerStyles.CARD, StateTrackerStyles.PANEL);
        panel.setReload(changeRefresh);
        panel.dockInto(toolbar, scroller);
        list.add(panel);

        add(toolbar, scroller);
        setFlexGrow(1, scroller);
    }

    // --- settings ---

    /** The button is green while the state is put into the prompt. */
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
        inPrompt.setTooltipText(T.localized(INSERT_THE_STATE_INTO_THE_PROMPT));
        inPrompt.addValueChangeListener(e -> {
            state.getSettings().setInPrompt(e.getValue());
            showSettingsState();
            saveState();
        });

        IntegerField depth = new IntegerField(T.localized(DEPTH));
        depth.setHelperText(T.localized(MESSAGES_AFTER_THE_STATE));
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

        TextArea separators = new TextArea(T.localized(NAME_SEPARATORS));
        separators.setWidthFull();
        separators.setHelperText(T.localized(HOW_THE_PRESENT_CHARACTERS_FIELD_IS_SPLIT));
        separators.setValue(SeparatorText.format(settings.getSeparators()));
        separators.setValueChangeMode(ValueChangeMode.ON_BLUR);
        separators.addValueChangeListener(e -> {
            state.getSettings().setSeparators(SeparatorText.parse(e.getValue()));
            saveState();
        });

        VerticalLayout controls = new VerticalLayout(inPrompt, depth, role, separators,
                new RunSettingsForm(settings, extractionService.models(), processing), createClockSettings());
        controls.addClassName(StateTrackerStyles.SETTINGS);
        controls.setPadding(false);
        return controls;
    }

    /** The story clock: on or off, the event day 1 is the day of, and the time at the start point. */
    private Component createClockSettings() {
        StoryClock clock = state.getClock();
        Checkbox enabled = new Checkbox(T.localized(STORY_CLOCK), clock.isEnabled());
        enabled.setTooltipText(T.localized(FOLLOW_THE_TIME_OF_THE_STORY));
        TextField anchor = new TextField(T.localized(DAY_ONE_IS_THE_DAY_OF));
        anchor.setValue(clock.getAnchor());
        anchor.setHelperText(T.localized(AN_EVENT_FOR_EXAMPLE_THE_AWAKENING));
        anchor.setValueChangeMode(ValueChangeMode.ON_BLUR);
        anchor.setWidthFull();
        IntegerField day = new IntegerField(T.localized(DAY_AT_THE_START_POINT));
        day.setMin(1);
        day.setStepButtonsVisible(true);
        day.setValue(clock.getStartDay());
        day.setWidthFull();
        Select<TimeOfDay> timeOfDay = new Select<>();
        timeOfDay.setLabel(T.localized(TIME_OF_DAY));
        timeOfDay.setItems(TimeOfDay.values());
        timeOfDay.setEmptySelectionAllowed(true);
        timeOfDay.setItemLabelGenerator(t -> t == null ? "" : ClockText.of(t));
        timeOfDay.setValue(clock.getStartTimeOfDay());
        timeOfDay.setWidthFull();
        DatePicker date = new DatePicker(T.localized(DATE_AT_THE_START_POINT));
        date.setValue(StoryClock.parse(clock.getStartDate()));
        date.setClearButtonVisible(true);
        date.setHelperText(T.localized(OPTIONAL_A_CALENDAR_DATE));
        date.setWidthFull();
        Runnable shown = () -> {
            boolean on = enabled.getValue();
            anchor.setEnabled(on);
            day.setEnabled(on);
            timeOfDay.setEnabled(on);
            date.setEnabled(on);
        };
        shown.run();
        enabled.addValueChangeListener(e -> {
            state.getClock().setEnabled(e.getValue());
            shown.run();
            persist();
        });
        anchor.addValueChangeListener(e -> {
            state.getClock().setAnchor(e.getValue().strip());
            persist();
        });
        day.addValueChangeListener(e -> {
            if (e.getValue() != null && e.getValue() >= 1) {
                state.getClock().setStartDay(e.getValue());
                persist();
            }
        });
        timeOfDay.addValueChangeListener(e -> {
            state.getClock().setStartTimeOfDay(e.getValue());
            persist();
        });
        date.addValueChangeListener(e -> {
            state.getClock().setStartDate(e.getValue() == null ? null : e.getValue().toString());
            persist();
        });
        VerticalLayout box = new VerticalLayout(enabled, anchor, day, timeOfDay, date);
        box.setPadding(false);
        box.setSpacing(false);
        return box;
    }

    // --- processing ---

    /** What the shared panel ({@link ProcessingPanel}) and the shared settings ({@link RunSettingsForm}) need of the State Tracker. */
    private class Processing implements ProcessingPanel.Tracker<StateBook, Proposal, StateLogEntry>, RunSettingsForm.Tracker {

        /** The times after the processed parts, as the last refresh of the panel read them. */
        private Map<String, StoryTime> times = Map.of();

        @Override
        public StateBook load() {
            // the view has read it: the panel and the cards show the same state
            times = state.getClock().isEnabled() ? state.getClock().timeline(state) : Map.of();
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
        public Component extraLine() {
            return state.getClock().isEnabled() ? createClockLine() : null;
        }

        @Override
        public String processHint() {
            return T.localized(ASK_THE_MODEL_WHAT_CHANGED);
        }

        @Override
        public String tidyLabel() {
            return T.localized(TIDY_THE_STATE);
        }

        @Override
        public String tidyHint() {
            return T.localized(ASK_THE_MODEL_WHICH_VALUES_FADED);
        }

        @Override
        public String confirmSeries(RunEstimate estimate) {
            return T.localized(READ_N_PARTS_WITH_THE_MODEL).formatted(estimate.parts(), estimate.runs(), estimate.storyTokens());
        }

        /** The story time after the part, and whether the user fixed it there. */
        @Override
        public void decorate(Part part, Div text, Div row) {
            if (!times.containsKey(part.uuid())) {
                return;
            }
            ClockMark mark = state.getClock().getMarks().get(part.uuid());
            Span time = new Span(ClockText.of(times.get(part.uuid()), state.getClock().getAnchor())
                    + (mark != null && mark.isManual() ? " · " + T.localized(SET_BY_HAND) : "")
                    + (mark != null && mark.getKind() == ClockMark.Kind.FLASHBACK ? " · " + T.localized(FLASHBACK) : ""));
            time.addClassName(StateTrackerStyles.SOURCE);
            if (mark != null && mark.getEvidence() != null) {
                time.setTitle(mark.getEvidence());
            }
            text.add(time);
            row.add(iconButton(Solid.CLOCK, T.localized(SET_THE_STORY_TIME), () -> openClockDialog(part.uuid())));
        }

        @Override
        public List<StateLogEntry> changeLog(StateBook book) {
            return book.getChangeLog();
        }

        /** "Fiora, Carrying (part 12): + lantern", "Fiora, Mood (tidied): angry → cheerful". */
        @Override
        public String describe(StateLogEntry entry) {
            Integer position = panel.positionOf(entry.getMessageUuid());
            String where = entry.isTidy() ? " (" + T.localized(TIDIED) + ")"
                    : position == null ? "" : " (" + T.localized(PART_N).formatted(position) + ")";
            String what = switch (entry.getAction()) {
                case ADD -> "+ " + entry.getText();
                case CLEAR, REMOVE -> "− " + entry.getEndedText();
                case SET, REPLACE -> entry.getEndedText() == null ? entry.getText() : entry.getEndedText() + " → " + entry.getText();
            };
            return entry.getCharacterName() + ", " + entry.getCategoryName() + where + ": " + what;
        }

        @Override
        public boolean canRevert(StateBook book, StateLogEntry entry) {
            return StateLog.canRevert(book, entry);
        }

        @Override
        public String changedSince() {
            return T.localized(THE_VALUE_HAS_BEEN_CHANGED_SINCE);
        }

        @Override
        public ProgressPanel<Proposal> progress(TrackerRun<Proposal> run) {
            return StateRunScreens.panel(run);
        }

        @Override
        public Dialog review(Proposal held, Runnable apply, Runnable cancel) {
            return StateRunScreens.review(1, held, apply, cancel);
        }

        @Override
        public void commitHeld(Proposal held) throws Exception {
            if (held.tidy()) {
                StateApplier.Result result = extractionService.commitTidy(manuscript, held, false);
                Notification.success(T.localized(TIDY_DONE).formatted(result.applied()));
            } else {
                extractionService.commit(manuscript, held, false);
            }
        }

        @Override
        public void change(Consumer<RunSettings> change) {
            change.accept(state.getSettings());
            saveState();
        }

        @Override
        public String automaticHint() {
            return T.localized(WHEN_A_PART_IS_FINAL_THE_MODEL_READS_IT);
        }

        @Override
        public String askHint() {
            return T.localized(SHOW_THE_CHANGES_FOR_REVIEW_FIRST);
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

    /** "Story time: Day 14 after the awakening, evening", with a button that sets it after the last processed part. */
    private Component createClockLine() {
        StoryClock clock = state.getClock();
        Span text = new Span(T.localized(STORY_TIME_S).formatted(ClockText.of(clock.now(state), clock.getAnchor())));
        text.addClassName(StateTrackerStyles.VALUE_TEXT);
        Div row = new Div(text);
        row.addClassName(StateTrackerStyles.VALUE);
        List<ProcessedPart> processed = state.getProcessed();
        if (!processed.isEmpty()) {
            String last = processed.getLast().getUuid();
            Button set = iconButton(Solid.CLOCK, T.localized(SET_THE_STORY_TIME), () -> openClockDialog(last));
            row.add(set);
        }
        return row;
    }

    /** Sets (or removes) the fixed point of the story time after a processed part. */
    private void openClockDialog(String part) {
        StoryClock clock = state.getClock();
        ClockMark mark = clock.getMarks().get(part);
        Integer position = panel.positionOf(part);
        new ClockDialog(part, position == null ? 0 : position, clock.upTo(state, part), mark != null && mark.isManual(), fixed -> {
            if (fixed == null && (mark == null || !mark.isManual())) {
                return;
            }
            clock.fix(part, fixed);
            persist();
        }).open();
    }

    /** Shows the run (the panel of the runs was clicked): its progress, and the review when its proposal waits. */
    public void showRun(TrackerRun<Proposal> run) {
        panel.showRun(run);
    }

    // --- the characters ---

    private void refresh() {
        // the panel stays: taking it off the page would close the window of its run
        list.getChildren().filter(child -> child != panel).toList().forEach(list::remove);
        panel.refresh();
        if (state.getCharacters().isEmpty()) {
            Div empty = new Div(new Span(T.localized(NO_CHARACTER_IS_TRACKED_YET)));
            empty.addClassName(StateTrackerStyles.MUTED);
            list.add(empty);
            return;
        }
        for (TrackedCharacter character : state.getCharacters()) {
            list.add(createCard(character));
        }
    }

    private Component createCard(TrackedCharacter character) {
        boolean isOpen = open.contains(character.getId());
        Button toggle = new Button((isOpen ? Solid.CHEVRON_UP : Solid.CHEVRON_DOWN).create(), _ -> {
            if (!open.remove(character.getId())) {
                open.add(character.getId());
            }
            refresh();
        });
        toggle.setAriaLabel(T.localized(SHOW_THE_STATE_OF_THE_CHARACTER));
        toggle.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ICON, ButtonVariant.LUMO_SMALL);

        Div name = new Div(new Span(character.getName()));
        name.addClassName(StateTrackerStyles.NAME);
        Div title = new Div(name);
        title.addClassName(StateTrackerStyles.CARD_TITLE);
        if (!character.getAliases().isEmpty()) {
            Div aliases = new Div(new Span(String.join(", ", character.getAliases())));
            aliases.addClassName(StateTrackerStyles.MUTED);
            title.add(aliases);
        }
        Div header = new Div(toggle, title,
                iconButton(Solid.PEN, T.localized(EDIT), () -> openCharacterDialog(character)),
                iconButton(Solid.TRASH, T.localized(DELETE), () -> deleteCharacter(character)));
        header.addClassName(StateTrackerStyles.CARD_HEADER);

        Div card = new Div(header);
        card.addClassName(StateTrackerStyles.CARD);
        if (!isOpen) {
            return card;
        }
        List<Category> categories = state.categoriesOf(character);
        if (categories.isEmpty()) {
            Div none = new Div(new Span(T.localized(NO_CATEGORY_IS_TRACKED_FOR_THIS_CHARACTER)));
            none.addClassName(StateTrackerStyles.MUTED);
            card.add(none);
        }
        for (Category category : categories) {
            card.add(createCategory(character, category));
        }
        return card;
    }

    private Component createCategory(TrackedCharacter character, Category category) {
        String addLabel = category.getKind().isSingleValued() ? T.localized(SET_THE_VALUE) : T.localized(ADD_AN_ENTRY);
        Div header = new Div(new Span(category.getName()),
                iconButton(Solid.PLUS, addLabel, () -> openItemDialog(character, category, null)));
        header.addClassName(StateTrackerStyles.CATEGORY_HEADER);

        Div box = new Div(header);
        box.addClassName(StateTrackerStyles.CATEGORY);
        List<StateItem> current = character.active(category.getId());
        if (current.isEmpty()) {
            Div none = new Div(new Span(T.localized(NOTHING_YET)));
            none.addClassName(StateTrackerStyles.MUTED);
            box.add(none);
        }
        for (StateItem item : current) {
            box.add(createValue(character, category, item));
        }

        List<StateItem> history = character.history(category.getId());
        if (!history.isEmpty()) {
            VerticalLayout past = new VerticalLayout();
            past.setPadding(false);
            past.setSpacing(false);
            past.addClassName(StateTrackerStyles.HISTORY);
            history.forEach(item -> past.add(createPastValue(character, category, item)));
            Details details = new Details(T.localized(HISTORY_N).formatted(history.size()), past);
            String key = character.getId() + "/" + category.getId();
            details.setOpened(historyOpen.contains(key));
            details.addOpenedChangeListener(e -> {
                if (e.isOpened()) {
                    historyOpen.add(key);
                } else {
                    historyOpen.remove(key);
                }
            });
            box.add(details);
        }
        return box;
    }

    private Component createValue(TrackedCharacter character, Category category, StateItem item) {
        Span text = new Span(item.getText());
        Integer position = item.getSourceMessage() == null ? null : panel.positionOf(item.getSourceMessage());
        if (position != null) {
            // where the model read it (or the tidy wrote it, after that part): a reprocess from that part takes it back
            Span source = new Span(T.localized(item.isFromTidy() ? BY_THE_TIDY_PART_N : PART_N).formatted(position));
            source.addClassName(StateTrackerStyles.SOURCE);
            source.setTitle(T.localized(item.isFromTidy() ? WRITTEN_BY_THE_TIDY_AFTER_PART_N : READ_FROM_THE_STORY_IN_PART_N).formatted(position));
            text.add(source);
        }
        if (item.getStoryDay() != null && state.getClock().isEnabled()) {
            Span day = new Span("· " + T.localized(SET_ON_DAY_N).formatted(item.getStoryDay()));
            day.addClassName(StateTrackerStyles.SOURCE);
            day.setTitle(T.localized(SET_ON_DAY_N_OF_THE_STORY).formatted(item.getStoryDay()));
            text.add(day);
        }
        text.addClassName(StateTrackerStyles.VALUE_TEXT);
        Button lock = iconButton(item.isLocked() ? Solid.LOCK : Solid.LOCK_OPEN, T.localized(item.isLocked() ? UNLOCK : LOCK), () -> {
            item.setLocked(!item.isLocked());
            persist();
        });
        if (!item.isLocked()) {
            lock.addThemeVariants(ButtonVariant.LUMO_CONTRAST);
        }
        Button edit = iconButton(Solid.PEN, T.localized(EDIT), () -> openItemDialog(character, category, item));
        Button remove = iconButton(Solid.XMARK, T.localized(REMOVE), () -> {
            character.remove(item, System.currentTimeMillis());
            persist();
        });
        remove.setTooltipText(T.localized(NOT_TRUE_ANY_MORE_KEEP_IT_IN_THE_HISTORY));
        Div row = new Div(text, lock, edit, remove);
        row.addClassName(StateTrackerStyles.VALUE);
        return row;
    }

    private Component createPastValue(TrackedCharacter character, Category category, StateItem item) {
        boolean tidied = item.getEndReason() == StateItem.EndReason.TIDIED;
        Span why = new Span(tidied ? T.localized(TIDIED)
                : item.getEndReason() == StateItem.EndReason.REPLACED ? T.localized(REPLACED) : T.localized(REMOVED));
        why.addClassName(StateTrackerStyles.MUTED);
        Integer endedIn = item.getEndedBy() == null ? null : panel.positionOf(item.getEndedBy());
        if (endedIn != null) {
            // the part whose reading (or the tidy after it) ended it: a reprocess from that part brings it back
            Span part = new Span(T.localized(PART_N).formatted(endedIn));
            part.addClassName(StateTrackerStyles.SOURCE);
            part.setTitle(T.localized(tidied ? TIDIED_AFTER_PART_N : ENDED_BY_THE_STORY_IN_PART_N).formatted(endedIn));
            why.add(part);
        }
        Span text = new Span(new Span(item.getText()), why);
        text.addClassName(StateTrackerStyles.VALUE_TEXT);
        Button restore = iconButton(Solid.ROTATE_LEFT, T.localized(RESTORE), () -> {
            character.restore(item, category, System.currentTimeMillis());
            persist();
        });
        restore.setTooltipText(T.localized(MAKE_IT_CURRENT_AGAIN));
        Button delete = iconButton(Solid.TRASH, T.localized(DELETE), () -> ConfirmDialog.show(T.localized(DELETE_THIS_VALUE_FOR_GOOD), () -> {
            character.delete(item);
            persist();
        }));
        Div row = new Div(text, restore, delete);
        row.addClassName(StateTrackerStyles.VALUE);
        return row;
    }

    // --- dialogs ---

    private void openCharacterDialog(TrackedCharacter existing) {
        List<Category> user = userCategories();
        new TrackedCharacterDialog(state, user, existing, (name, aliases, picked) -> {
            TrackedCharacter character = existing != null ? existing : new TrackedCharacter(name);
            character.setName(name);
            character.setAliases(aliases);
            List<String> ids = new ArrayList<>();
            for (Category category : picked) {
                // a user category the book has no copy of yet is copied into the book now
                Category own = state.findCategory(category.getId()) != null ? category : state.adopt(category);
                ids.add(own.getId());
            }
            // the categories the character kept stay in their order, the new ones follow
            List<String> ordered = new ArrayList<>(character.getCategories().stream().filter(ids::contains).toList());
            ids.stream().filter(id -> !ordered.contains(id)).forEach(ordered::add);
            character.setCategories(ordered);
            if (existing == null) {
                state.getCharacters().add(character);
            }
            persist();
        }).open();
    }

    /**
     * <b>Import from the Character Tracker</b>: the characters of that plugin the book does not track yet, and the categories every
     * one of them tracks (the book's, and those of the user that the book has no copy of yet).
     */
    private void openImportCharacters() {
        try {
            List<CharacterTrackerCharacters.Candidate> all = service.characterTrackerCharacters(manuscript);
            List<Category> offered = new ArrayList<>(state.getCategories());
            for (Category user : userCategories()) {
                if (state.copyOf(user.getId()) == null) {
                    offered.add(user);
                }
            }
            CheckboxGroup<Category> categories = new CheckboxGroup<>(T.localized(TRACKED_CATEGORIES));
            categories.setItems(offered);
            categories.setItemLabelGenerator(c -> state.findCategory(c.getId()) != null ? c.getName()
                    : T.localized(FROM_MY_CATEGORIES).formatted(c.getName()));
            categories.addThemeVariants(CheckboxGroupVariant.LUMO_VERTICAL);
            categories.setHelperText(T.localized(EVERY_IMPORTED_CHARACTER_TRACKS_THE_CHECKED_CATEGORIES));
            ImportCharactersDialog dialog = new ImportCharactersDialog(all, CharacterTrackerImport.untracked(state, all), categories,
                    () -> !categories.getValue().isEmpty(), chosen -> {
                Set<Category> picked = categories.getValue();
                int added = CharacterTrackerImport.importInto(state, chosen, offered.stream().filter(picked::contains).toList());
                persist();
                Notification.success(T.localized(N_CHARACTERS_NOW_TRACKED).formatted(added));
            });
            categories.addValueChangeListener(_ -> dialog.updateImportButton());
            dialog.open();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    private void deleteCharacter(TrackedCharacter character) {
        ConfirmDialog.show(T.localized(STOP_TRACKING_AND_DELETE_ITS_STATE).formatted(character.getName()), () -> {
            state.deleteCharacter(character.getId());
            open.remove(character.getId());
            persist();
        });
    }

    private void openItemDialog(TrackedCharacter character, Category category, StateItem existing) {
        new ItemDialog(state.categoriesOf(character), category, existing, c -> !character.active(c.getId()).isEmpty(),
                (chosen, text, locked) -> {
                    StateItem item = existing;
                    if (item == null) {
                        item = character.set(chosen, text, System.currentTimeMillis());
                        item.setStoryDay(state.today());
                    } else {
                        item.setText(text);
                        // a value the user corrected is theirs: a reprocess does not take it back
                        item.setSourceMessage(null);
                    }
                    item.setLocked(locked);
                    persist();
                }).open();
    }

    private void openCategories() {
        new BookCategoriesDialog(new BookCategoriesDialog.Host() {
            @Override
            public StateBook state() {
                return state;
            }

            @Override
            public List<Category> userCategories() throws Exception {
                return service.getUserCategories();
            }

            @Override
            public void persist() {
                StateTrackerView.this.persist();
            }

            @Override
            public void saveToMyCategories(Category category) throws Exception {
                service.addUserCategory(category);
            }

            @Override
            public void failed(Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        }).open();
    }

    private List<Category> userCategories() {
        try {
            return service.getUserCategories();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            return List.of();
        }
    }

    // --- storing ---

    /** Stores the state after a change and shows it. */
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

    private static Button iconButton(Solid icon, String label, Runnable action) {
        Button button = new Button(icon.create(), _ -> action.run());
        button.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ICON, ButtonVariant.LUMO_SMALL);
        button.setAriaLabel(label);
        button.setTooltipText(label);
        return button;
    }
}
