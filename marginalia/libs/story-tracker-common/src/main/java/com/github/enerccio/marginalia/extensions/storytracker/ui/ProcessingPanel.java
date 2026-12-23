package com.github.enerccio.marginalia.extensions.storytracker.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.extensions.storytracker.checkpoint.Checkpoint;
import com.github.enerccio.marginalia.extensions.storytracker.checkpoint.TrackerCheckpoints;
import com.github.enerccio.marginalia.extensions.storytracker.log.LogEntry;
import com.github.enerccio.marginalia.extensions.storytracker.log.TrackerChangeLog;
import com.github.enerccio.marginalia.extensions.storytracker.process.Part;
import com.github.enerccio.marginalia.extensions.storytracker.process.RunEstimate;
import com.github.enerccio.marginalia.extensions.storytracker.process.StaleProposalException;
import com.github.enerccio.marginalia.extensions.storytracker.process.TrackerProcess;
import com.github.enerccio.marginalia.extensions.storytracker.process.TrackerProcess.Status;
import com.github.enerccio.marginalia.extensions.storytracker.process.TrackerProgress;
import com.github.enerccio.marginalia.extensions.storytracker.run.TrackerRun;
import com.github.enerccio.marginalia.extensions.storytracker.run.TrackerRun.Phase;
import com.github.enerccio.marginalia.extensions.storytracker.run.TrackerRuns;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.DetachEvent;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.storytracker.ui.StoryTrackerLocalization.*;

/**
 * Where the reading of the story stands in a book: the buttons that process and tidy, the start point, the
 * processed parts, what was applied without asking and the checkpoints. It is folded into one line ({@link Tracker#folds}; the button of
 * a run that works, or of changes that wait for a review, stays in sight then) or always open. The view that holds it calls
 * {@link #refresh} when the state of the book was stored; the panel follows the runs itself. A view that shows more of the state than
 * the panel gives {@link #setReload} what to do when the panel changed it. {@link #dockInto} puts copies of the buttons into the bar
 * of the view.
 *
 * @param <S> the state of the tracker
 * @param <P> its proposal
 * @param <E> an entry of its log
 */
@Configurable(preConstruction = true)
public class ProcessingPanel<S extends TrackerProgress, P extends TrackerRun.Proposal, E extends LogEntry> extends Div {

    /** How many of the processed parts are listed, the latest. */
    private static final int SHOWN_PARTS = 30;

    /** What the tracker brings to the panel. */
    public interface Tracker<S, P extends TrackerRun.Proposal, E> {

        /** The state of the book as it is stored now. */
        S load() throws Exception;

        String title();

        /** The tooltip of <b>Process now</b>: what the model is asked. */
        String processHint();

        String tidyLabel();

        String tidyHint();

        /** The question before a long series. */
        String confirmSeries(RunEstimate estimate);

        List<E> changeLog(S state);

        /** The line of a log entry; {@link ProcessingPanel#positionOf} says which part is which. */
        String describe(E entry);

        boolean canRevert(S state, E entry);

        /** What the user is told when a change can't be taken back any more. */
        String changedSince();

        ProgressPanel<P> progress(TrackerRun<P> run);

        /** The review of a proposal that a command held. */
        Dialog review(P held, Runnable apply, Runnable cancel);

        /** Applies a proposal that a command held. */
        void commitHeld(P held) throws Exception;

        /** Whether the panel is folded into one line until it is opened; else it is always open. */
        default boolean folds() {
            return true;
        }

        /** A line under where the reading stands, {@code null} for none. */
        default Component extraLine() {
            return null;
        }

        /** Adds what the tracker says about a processed part to its text, and its buttons to the row. */
        default void decorate(Part part, Div text, Div row) {
        }

        default boolean canTidy(Status status) {
            return status.cursor() > 0;
        }

        /** Whether the parts are read with the model; else the two methods below read them at once. */
        default boolean readsWithModel() {
            return true;
        }

        /** Reads the parts that wait without the model. @param maxParts at most, 0 = all */
        default void readWithoutModel(int maxParts) throws Exception {
            throw new UnsupportedOperationException();
        }

        /** Takes back what came from the part and the later ones and reads them again without the model. */
        default void reprocessWithoutModel(Part part) throws Exception {
            throw new UnsupportedOperationException();
        }

        /** The user started a run here. */
        default void started(TrackerRun<P> run) {
        }

        default String reprocessQuestion(int position) {
            return T.localized(REPROCESS_FROM_PART_N).formatted(position);
        }

        /** The button that opens the review of a proposal that a command held. */
        default String heldLabel(P held) {
            return T.localized(CHANGES_TO_REVIEW).formatted(held.changeCount());
        }

        /** Whether a checkpoint tells what its run added and retracted, instead of one number of changes. */
        default boolean countsRetracted() {
            return false;
        }
    }

    @Autowired
    private Localization loc;

    private final Manuscript manuscript;
    private final TrackerProcess<S> process;
    private final TrackerRuns<P> runs;
    private final Tracker<S, P, E> tracker;

    /** What to do when the panel changed the state or the run went on. */
    private Runnable reload = this::refresh;

    private final Span standing = new Span();
    private final Div extra = new Div();
    private final Div body = new Div();
    private final Div waiting = new Div();
    /** The positions of the parts of the active branch by uuid (the first part is 1), as the last refresh read them. */
    private final Map<String, Integer> positions = new HashMap<>();
    private final Map<String, Part> parts = new HashMap<>();
    /** The icon-only copies of the buttons in the bar of the view, and what the view scrolls. */
    private final Div dock = new Div();
    private Button dockNow;
    private Button dockNext;
    private Button dockTidy;
    private Component bar;
    private Component scroller;
    /** The row of the buttons the last refresh made, {@code null} when it has none. */
    private Div buttons;
    private boolean processedOpen;
    private boolean logOpen;
    private boolean checkpointsOpen;

    /** The progress panel of the run that is shown, and the run this panel follows. */
    private ProgressPanel<P> progressPanel;
    private TrackerRun<P> watched;
    /** At most one refresh waits at a time, however fast the run reports. */
    private final Runnable runRefresh = UiAccess.coalesced(this, () -> reload.run());
    private final Consumer<TrackerRun.Status<P>> runListener = status -> {
        if (status.phase().isFinished() || status.phase() == Phase.REVIEW) {
            runRefresh.run();
        }
    };

    public ProcessingPanel(Manuscript manuscript, TrackerProcess<S> process, TrackerRuns<P> runs, Tracker<S, P, E> tracker) {
        this.manuscript = manuscript;
        this.process = process;
        this.runs = runs;
        this.tracker = tracker;

        Span title = new Span(tracker.title());
        title.addClassName(StoryTrackerStyles.NAME);
        standing.addClassName(StoryTrackerStyles.COUNTS);
        body.addClassName(StoryTrackerStyles.PANEL_BODY);
        if (!tracker.folds()) {
            add(new Div(title), new Div(standing), extra, body);
            return;
        }
        addClassName(StoryTrackerStyles.PANEL);
        Div summary = new Div(title, standing);
        summary.addClassName(StoryTrackerStyles.PANEL_SUMMARY);
        Details details = new Details(summary, body);
        details.addClassName(StoryTrackerStyles.PANEL_DETAILS);
        waiting.addClassName(StoryTrackerStyles.PANEL_BUTTONS);
        add(details, waiting);
    }

    /** The view shows more of the state than this panel: what it does instead of {@link #refresh}, which it then calls itself. */
    public void setReload(Runnable reload) {
        this.reload = reload;
    }

    /**
     * Docks icon-only copies of the buttons into the bar of the view while their row is scrolled out of sight above the list: an
     * observer in the browser sets the attribute {@code docked} on the bar and the CSS shows them then, so scrolling sends nothing to
     * the server.
     */
    public void dockInto(HorizontalLayout bar, Component scroller) {
        this.bar = bar;
        this.scroller = scroller;
        dockNow = iconButton(T.localized(PROCESS_NOW), Solid.PLAY, this::processNow);
        dockNext = iconButton(T.localized(PROCESS_NEXT_PART), Solid.FORWARD_STEP, () -> process(1));
        dockTidy = iconButton(tracker.tidyLabel(), Solid.BROOM, this::tidy);
        dock.add(dockNow, dockNext, dockTidy);
        dock.addClassName(StoryTrackerStyles.DOCK);
        bar.addClassName(StoryTrackerStyles.TOOLBAR);
        bar.add(dock);
        updateDock(false, false, false);
    }

    /** The buttons are made again by every refresh, and the observer is lost when the view leaves the page. */
    private void updateDock(boolean now, boolean next, boolean tidy) {
        if (bar == null) {
            return;
        }
        dockNow.setEnabled(now);
        dockNext.setEnabled(next);
        dockTidy.setEnabled(tidy);
        watchButtons();
    }

    private void watchButtons() {
        if (bar == null) {
            return;
        }
        if (buttons == null) {
            bar.getElement().executeJs("""
                    if (this.__trackerDock) { this.__trackerDock.disconnect(); this.__trackerDock = null; }
                    this.removeAttribute('docked');""");
            return;
        }
        bar.getElement().executeJs("""
                const bar = this, row = $0, root = $1;
                if (bar.__trackerDock) { bar.__trackerDock.disconnect(); }
                bar.removeAttribute('docked');
                if (!row || typeof IntersectionObserver === 'undefined') { bar.__trackerDock = null; return; }
                bar.__trackerDock = new IntersectionObserver(entries => {
                    for (const e of entries) {
                        const top = e.rootBounds ? e.rootBounds.top : 0;
                        bar.toggleAttribute('docked', !e.isIntersecting && e.boundingClientRect.bottom <= top + 1);
                    }
                }, {root: root, threshold: 0});
                bar.__trackerDock.observe(row);""", buttons.getElement(), scroller.getElement());
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        super.onAttach(attachEvent);
        watchButtons();
        TrackerRun<P> running = runs.running(manuscript);
        if (running != null) {
            watch(running);
        }
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        if (watched != null) {
            watched.removeListener(runListener);
            watched = null;
        }
        if (progressPanel != null) {
            progressPanel.close();
            progressPanel = null;
        }
        super.onDetach(detachEvent);
    }

    /** The position of the part on the active branch (the first part is 1), {@code null} when it is not on it. */
    public Integer positionOf(String partUuid) {
        return partUuid == null ? null : positions.get(partUuid);
    }

    /** The part of the active branch, {@code null} when it is not on it. */
    public Part partOf(String partUuid) {
        return partUuid == null ? null : parts.get(partUuid);
    }

    /** Reads the state, the branch and the runs again. */
    public void refresh() {
        body.removeAll();
        waiting.removeAll();
        extra.removeAll();
        positions.clear();
        parts.clear();
        buttons = null;
        S state;
        List<Part> branch;
        Status status;
        try {
            state = tracker.load();
            branch = process.branch(manuscript);
            status = process.status(manuscript);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            return;
        }
        for (int i = 0; i < branch.size(); i++) {
            positions.put(branch.get(i).uuid(), i + 1);
            parts.put(branch.get(i).uuid(), branch.get(i));
        }
        standing.setText(branch.isEmpty() ? T.localized(THE_BOOK_HAS_NO_PARTS_YET)
                : status.cursor() > 0 ? T.localized(PROCESSED_UP_TO_PART).formatted(status.cursor(), status.parts())
                : T.localized(NOTHING_IS_PROCESSED_YET).formatted(status.parts()));
        Component line = tracker.extraLine();
        extra.setVisible(line != null);
        if (line != null) {
            extra.add(line);
        }
        if (branch.isEmpty()) {
            updateDock(false, false, false);
            return;
        }

        TrackerRun<P> running = runs.running(manuscript);
        if (running != null && isAttached()) {
            // a run that a command or a generation started is followed too
            watch(running);
        }
        body.add(createButtons(status, running == null));
        Div review = tracker.folds() ? waiting : body;
        if (running != null) {
            review.add(createRunButton(running));
        }
        TrackerRun<P> last = runs.latest(manuscript);
        if (last != null && last.getStatus().phase().isFinished() && !last.getThoughts().isEmpty()) {
            // the reasoning of the last run, also when it proposed nothing and no review ever opened
            Button lastRun = new Button(T.localized(LAST_RUN_WHAT_THE_MODEL_THOUGHT), Solid.LIGHTBULB.create(), _ -> showProgress(last));
            lastRun.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_TERTIARY);
            body.add(lastRun);
        }
        P held = runs.peekHeld(manuscript);
        if (held != null) {
            Button open = new Button(tracker.heldLabel(held), _ -> tracker.review(held, () -> applyHeld(held), () -> discardHeld(held)).open());
            open.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_PRIMARY);
            review.add(open);
        }
        body.add(createStartSelect(state, branch));
        addIfAny(createProcessedParts(state, branch, status));
        addIfAny(ChangeLogPanel.create(tracker.changeLog(state), tracker::describe, entry -> tracker.canRevert(state, entry), this::revert,
                logOpen, opened -> logOpen = opened));
        addIfAny(createCheckpoints(branch, running == null));
    }

    private void addIfAny(Component component) {
        if (component != null) {
            body.add(component);
        }
    }

    private Component createButtons(Status status, boolean idle) {
        Button now = button(T.localized(PROCESS_NOW), Solid.PLAY, tracker.processHint(), this::processNow);
        now.setEnabled(status.unread() > 0 && idle);
        Button next = button(T.localized(PROCESS_NEXT_PART), Solid.FORWARD_STEP, T.localized(READ_ONLY_THE_NEXT_PART_THAT_IS_NOT_PROCESSED),
                () -> process(1));
        next.setEnabled(status.unread() > 0 && idle);
        Button tidy = button(tracker.tidyLabel(), Solid.BROOM, tracker.tidyHint(), this::tidy);
        tidy.setEnabled(tracker.canTidy(status) && idle);
        buttons = new Div(now, next, tidy);
        buttons.addClassName(StoryTrackerStyles.PANEL_BUTTONS);
        updateDock(now.isEnabled(), next.isEnabled(), tidy.isEnabled());
        return buttons;
    }

    private static Button button(String text, Solid icon, String hint, Runnable action) {
        Button button = new Button(text, icon.create(), _ -> action.run());
        button.addThemeVariants(ButtonVariant.LUMO_SMALL);
        button.setTooltipText(hint);
        return button;
    }

    private static Button iconButton(String label, Solid icon, Runnable action) {
        Button button = new Button(icon.create(), _ -> action.run());
        button.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ICON, ButtonVariant.LUMO_SMALL);
        button.setAriaLabel(label);
        button.setTooltipText(label);
        return button;
    }

    private Button createRunButton(TrackerRun<P> run) {
        TrackerRun.Status<P> status = run.getStatus();
        boolean review = status.phase() == Phase.REVIEW && status.proposal() != null;
        Button button = new Button(review ? T.localized(CHANGES_TO_REVIEW).formatted(status.proposal().changeCount())
                : T.localized(PROCESSING_THE_STORY));
        button.addThemeVariants(ButtonVariant.LUMO_SMALL);
        if (review) {
            button.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        }
        button.addClickListener(_ -> {
            if (progressPanel == null || !progressPanel.isOpened()) {
                showProgress(run);
            }
            if (review) {
                progressPanel.openReview();
            }
        });
        return button;
    }

    // --- the start point and the processed parts ---

    /** An entry of the start point selector: a part, or {@code null} for the start of the book. */
    private record StartOption(String uuid, String label) {
    }

    private Component createStartSelect(S state, List<Part> branch) {
        List<StartOption> options = new ArrayList<>();
        StartOption selected = new StartOption(null, T.localized(CHECKPOINT_START_OF_THE_BOOK));
        options.add(selected);
        for (int i = 0; i < branch.size(); i++) {
            StartOption option = new StartOption(branch.get(i).uuid(), partLabel(i + 1, branch.get(i)));
            options.add(option);
            if (option.uuid().equals(state.getStartMessage())) {
                selected = option;
            }
        }
        ComboBox<StartOption> start = new ComboBox<>(T.localized(START_POINT));
        start.setItems(options);
        start.setItemLabelGenerator(StartOption::label);
        start.setHelperText(T.localized(PARTS_BEFORE_THE_START_POINT));
        start.setValue(selected);
        start.setAllowCustomValue(false);
        start.setWidthFull();
        start.addValueChangeListener(e -> {
            if (e.isFromClient() && e.getValue() != null) {
                attempt(() -> process.setStart(manuscript, e.getValue().uuid()));
            }
        });
        return start;
    }

    /** The latest processed parts, each with a button to reprocess from it, and a note on the ones whose text changed since. */
    private Component createProcessedParts(S state, List<Part> branch, Status status) {
        Set<String> processed = new HashSet<>();
        state.getProcessed().forEach(p -> processed.add(p.getUuid()));
        Set<String> changed = new HashSet<>(status.changed());
        List<Integer> done = new ArrayList<>();
        for (int i = 0; i < branch.size(); i++) {
            if (processed.contains(branch.get(i).uuid())) {
                done.add(i + 1);
            }
        }
        if (done.isEmpty()) {
            return null;
        }
        VerticalLayout rows = new VerticalLayout();
        rows.setPadding(false);
        rows.setSpacing(false);
        for (int position : done.subList(Math.max(0, done.size() - SHOWN_PARTS), done.size()).reversed()) {
            Part part = branch.get(position - 1);
            Div text = new Div(new Span(partLabel(position, part)));
            text.addClassName(StoryTrackerStyles.LOG_TEXT);
            Div row = new Div(text);
            row.addClassName(StoryTrackerStyles.LOG_ROW);
            tracker.decorate(part, text, row);
            if (changed.contains(part.uuid())) {
                Span stale = new Span(T.localized(CHANGED_SINCE_PROCESSED));
                stale.addClassName(StoryTrackerStyles.STALE);
                row.add(stale);
            }
            row.add(iconButton(T.localized(REPROCESS_FROM_HERE), Solid.ARROWS_ROTATE, () ->
                    ConfirmDialog.show(tracker.reprocessQuestion(position), () -> reprocessFrom(part))));
            rows.add(row);
        }
        Details details = new Details(T.localized(PROCESSED_PARTS).formatted(done.size()), rows);
        details.setOpened(processedOpen);
        details.addOpenedChangeListener(e -> processedOpen = e.isOpened());
        return details;
    }

    /** "Part 12: the first words of the part", one line. */
    private static String partLabel(int position, Part part) {
        String text = part.text() == null ? "" : part.text().replaceAll("\\s+", " ").strip();
        String preview = text.length() > 50 ? text.substring(0, 50) + "…" : text;
        return T.localized(CHECKPOINT_PART_N).formatted(position) + (preview.isEmpty() ? "" : ": " + preview);
    }

    // --- the log and the checkpoints ---

    private void revert(E entry) {
        attempt(() -> {
            if (process.revertChange(manuscript, entry.getId()) != TrackerChangeLog.Outcome.REVERTED) {
                Notification.warning(tracker.changedSince());
            }
        });
    }

    private Component createCheckpoints(List<Part> branch, boolean enabled) {
        try {
            return CheckpointsPanel.create(process.checkpoints(manuscript, branch), tracker.countsRetracted(), enabled, this::restoreCheckpoint,
                    checkpointsOpen, opened -> checkpointsOpen = opened);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            return null;
        }
    }

    private void restoreCheckpoint(Checkpoint checkpoint) {
        if (runs.running(manuscript) != null) {
            return;
        }
        int position = positions.getOrDefault(checkpoint.partUuid(), 0);
        attempt(() -> {
            TrackerCheckpoints.Restore outcome = process.restoreCheckpoint(manuscript, checkpoint.id());
            switch (outcome) {
                case RESTORED -> Notification.success(CheckpointsPanel.restoredMessage(checkpoint, position));
                case NOT_ON_BRANCH -> Notification.warning(T.localized(THE_PART_OF_THE_CHECKPOINT_IS_NOT_ON_THE_ACTIVE_BRANCH));
                case GONE -> Notification.warning(T.localized(THE_CHECKPOINT_CAN_NOT_BE_READ));
            }
        });
    }

    // --- the runs ---

    /** <b>Process now</b>: reads every part that waits; a long series is many requests, the user is told before it starts. */
    public void processNow() {
        process(0);
    }

    /** @param maxParts how many parts at most, 0 = all that are waiting */
    private void process(int maxParts) {
        try {
            if (!tracker.readsWithModel()) {
                attempt(() -> tracker.readWithoutModel(maxParts));
                return;
            }
            if (maxParts == 0 && runs.running(manuscript) == null) {
                RunEstimate estimate = process.estimate(manuscript);
                if (estimate.parts() == 0) {
                    Notification.success(T.localized(NOTHING_NEW_TO_PROCESS));
                    return;
                }
                if (estimate.isLong()) {
                    ConfirmDialog.show(tracker.confirmSeries(estimate), () -> startRun(0));
                    return;
                }
            }
            startRun(maxParts);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /** Starts a run with the model (or shows the one that is going on). {@code maxParts} 0 = all that are waiting. */
    private void startRun(int maxParts) {
        start(() -> runs.start(manuscript, null, null, maxParts));
    }

    private void tidy() {
        start(() -> runs.startTidy(manuscript, null));
    }

    private interface Starter<P extends TrackerRun.Proposal> {
        TrackerRun<P> start() throws Exception;
    }

    private void start(Starter<P> starter) {
        try {
            TrackerRun<P> run = runs.running(manuscript);
            if (run == null) {
                run = starter.start();
                tracker.started(run);
            }
            watch(run);
            showProgress(run);
        } catch (IllegalStateException e) {
            Notification.warning(T.localized(THE_STORY_IS_BEING_PROCESSED_ALREADY));
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
        reload.run();
    }

    /** Takes back what came from the part and the later ones, then a run reads them again. */
    private void reprocessFrom(Part part) {
        attempt(() -> {
            if (!tracker.readsWithModel()) {
                tracker.reprocessWithoutModel(part);
            } else if (process.dropFrom(manuscript, part.uuid()) >= 0) {
                startRun(0);
            }
        });
    }

    private void applyHeld(P held) {
        attempt(() -> {
            if (runs.takeHeld(manuscript) == held) {
                tracker.commitHeld(held);
            }
        });
    }

    private void discardHeld(P held) {
        if (runs.peekHeld(manuscript) == held) {
            runs.takeHeld(manuscript);
        }
        reload.run();
    }

    /** Keeps this panel in line with the run. */
    private void watch(TrackerRun<P> run) {
        if (watched == run) {
            return;
        }
        if (watched != null) {
            watched.removeListener(runListener);
        }
        watched = run;
        run.addListener(runListener);
    }

    /** Shows the run (the panel of the runs was clicked): its progress, and the review when its proposal waits. */
    public void showRun(TrackerRun<P> run) {
        watch(run);
        showProgress(run);
        progressPanel.openReview();
    }

    private void showProgress(TrackerRun<P> run) {
        if (progressPanel != null) {
            progressPanel.close();
        }
        progressPanel = tracker.progress(run);
        progressPanel.open();
    }

    private interface Action {
        void run() throws Exception;
    }

    private void attempt(Action action) {
        try {
            action.run();
        } catch (StaleProposalException e) {
            Notification.warning(T.localized(THE_STORY_CHANGED_WHILE_YOU_REVIEWED));
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
        reload.run();
    }
}
