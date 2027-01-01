package com.github.enerccio.marginalia.extensions.storytracker.process;

import com.github.enerccio.llm.commons.domain.service.ResourceService;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.ChatMessageService;
import com.github.enerccio.marginalia.domain.service.ManuscriptService;
import com.github.enerccio.marginalia.extensions.PartTextRegistry;
import com.github.enerccio.marginalia.extensions.storytracker.checkpoint.Checkpoint;
import com.github.enerccio.marginalia.extensions.storytracker.checkpoint.CheckpointFiles;
import com.github.enerccio.marginalia.extensions.storytracker.checkpoint.ResourceCheckpointFiles;
import com.github.enerccio.marginalia.extensions.storytracker.checkpoint.TrackerCheckpoints;
import com.github.enerccio.marginalia.extensions.storytracker.log.TrackerChangeLog;
import com.github.enerccio.marginalia.extensions.storytracker.process.BranchProcessor.Report;
import com.google.gson.JsonElement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Follows the active branch of a book with the cursor of a tracker: loads the branch and the state, stores the result and tells the
 * open tabs; the log of what was applied without asking and the checkpoints go through it too. One change of a book at a time, see
 * {@link #lockOf}. A tracker extends it (its class is {@code @Configurable} as well).
 *
 * @param <S> the state of the tracker
 */
@Configurable
public abstract class TrackerProcess<S extends TrackerProgress> {

    /** The most parts a call reads when the caller does not limit it. */
    public static final int NO_LIMIT = Integer.MAX_VALUE;

    @Autowired
    private ChatMessageService chatMessageService;

    @Autowired
    private PartTextRegistry partTexts;

    @Autowired
    private ManuscriptService manuscriptService;

    @Autowired
    private ResourceService resourceService;

    private final TrackerStore<S> store;
    private final TrackerCheckpoints checkpoints;
    private final Map<String, Object> locks = new ConcurrentHashMap<>();
    private final RecentStates recent = new RecentStates();

    /** @param source the name of the tracker, the start of the names of its checkpoint files */
    protected TrackerProcess(TrackerStore<S> store, String source) {
        this.store = store;
        this.checkpoints = new TrackerCheckpoints(source);
    }

    /**
     * What the user sees of the processing.
     *
     * @param parts   how many parts the active branch has
     * @param cursor  the position (the first part is 1) of the last processed part, 0 when none
     * @param changed the uuids of the processed parts whose text changed since
     * @param unread  how many parts after the cursor are not processed yet
     */
    public record Status(int parts, int cursor, List<String> changed, int unread) {
    }

    // --- what a tracker says ---

    /** How the present characters field of a part is split. */
    protected abstract Collection<String> separators(S state) throws Exception;

    /** N, the parts one request reads, for the estimate of a series. */
    protected abstract int partsPerRun(S state);

    /** Takes back one entry of the log of the runs that applied without asking. */
    protected abstract TrackerChangeLog.Outcome revert(S state, String entryId);

    /** Parts were read without the model and stored; the lock of the book is held. Nothing by default. */
    protected void partsRead(Manuscript manuscript, S state, Before before) {
    }

    // --- the branch ---

    /**
     * The parts of the active branch of the book as it is stored now, the first part of the story first. Empty when the book has no
     * part.
     */
    public List<Part> branch(Manuscript manuscript) throws Exception {
        return StoryBranch.read(manuscript, manuscriptService, chatMessageService, partTexts);
    }

    /**
     * Moves the cursor over the settled parts without asking the model; the tracker notes what it notes without one
     * ({@link TrackerProgress#read}).
     *
     * @param lastSettled whether the last part of the branch counts as settled (a new generation starts, or the user asks)
     * @param excludeFrom the uuid of a part that is being replaced, it and the later parts are left alone; may be {@code null}
     * @param max         the most parts to pass, {@link #NO_LIMIT} for all
     */
    public Report process(Manuscript manuscript, boolean lastSettled, String excludeFrom, int max) throws Exception {
        synchronized (lockOf(manuscript)) {
            S state = store.load(manuscript);
            Before before = before(state);
            List<Part> branch = branch(manuscript);
            Report report = BranchProcessor.process(state, branch, BranchProcessor.settledCount(branch, lastSettled, excludeFrom),
                    separators(state), System.currentTimeMillis(), max);
            if (report.processed() > 0 || report.rewound() > 0) {
                store.save(manuscript, state);
                if (report.processed() > 0) {
                    remember(manuscript, before);
                    partsRead(manuscript, state, before);
                }
                store.changed(manuscript);
            }
            return report;
        }
    }

    /**
     * Takes back what came from the part and the parts after it, without reading them again (the next run does: a part was
     * regenerated, or a reprocess).
     *
     * @return how many things were taken back, -1 when the part is not on the active branch
     */
    public int dropFrom(Manuscript manuscript, String partUuid) throws Exception {
        synchronized (lockOf(manuscript)) {
            S state = store.load(manuscript);
            int dropped = BranchProcessor.reprocessFrom(state, branch(manuscript), partUuid);
            if (dropped > 0) {
                store.save(manuscript, state);
                store.changed(manuscript);
            }
            return dropped;
        }
    }

    // --- a part that is generated again ---

    /**
     * A generation starts that replaces the part: everything the tracker did since it read the part is undone before the prompt is
     * built, so the model does not see what was read from the text it replaces. While nothing else changed the state since, it is the
     * state from before the part was read (the values, the tidy, the log); else what was read from the part and the later ones is taken
     * back and the author's changes stay. {@link #putBack} brings it back when the generation leaves the old text.
     *
     * @return whether something was undone
     */
    public boolean undoReplaced(Manuscript manuscript, String partUuid) throws Exception {
        synchronized (lockOf(manuscript)) {
            String book = manuscript.getUuid();
            recent.takeUndone(book);
            S state = store.load(manuscript);
            List<Part> branch = branch(manuscript);
            int from = BranchProcessor.indexOf(branch, partUuid);
            if (from < 0) {
                return false;
            }
            JsonElement current = store.toJson(state);
            List<RecentStates.Step> steps = recent.steps(book);
            S undone = null;
            if (!steps.isEmpty() && readsFrom(state, branch, from) && same(manuscript, steps.getLast().after(), current)) {
                int step = steps.size() - 1;
                while (step > 0 && readsFrom(restored(manuscript, steps.get(step).before()), branch, from)) {
                    step--;
                }
                S before = restored(manuscript, steps.get(step).before());
                // a run that read earlier parts too: those stay, only what came from the replaced one goes
                undone = readsFrom(before, branch, from) || readUpTo(before, branch, from) ? before
                        : restored(manuscript, steps.get(step).after());
                steps = steps.subList(0, step);
            }
            int dropped = BranchProcessor.reprocessFrom(undone != null ? undone : state, branch, partUuid);
            if (undone == null) {
                undone = state;
            }
            if (dropped <= 0 && same(manuscript, current, store.toJson(undone))) {
                return false;
            }
            List<RecentStates.Step> all = recent.steps(book);
            store.save(manuscript, undone);
            recent.setSteps(book, steps);
            recent.setUndone(book, new RecentStates.Undone(branch.get(from), current, store.toJson(store.load(manuscript)), all));
            store.changed(manuscript);
            return true;
        }
    }

    /**
     * The generation ended: when it left the old text of the part (it was stopped or failed), what {@link #undoReplaced} undid is put
     * back, unless the state was changed since. Otherwise the undone stays undone.
     *
     * @return whether it was put back
     */
    public boolean putBack(Manuscript manuscript, String partUuid) throws Exception {
        synchronized (lockOf(manuscript)) {
            String book = manuscript.getUuid();
            RecentStates.Undone undone = recent.takeUndone(book);
            if (undone == null || !undone.part().uuid().equals(partUuid)) {
                return false;
            }
            List<Part> branch = branch(manuscript);
            int index = BranchProcessor.indexOf(branch, partUuid);
            if (index < 0 || !Objects.equals(branch.get(index).text(), undone.part().text())
                    || !same(manuscript, undone.undone(), store.toJson(store.load(manuscript)))) {
                return false;
            }
            store.save(manuscript, restored(manuscript, undone.state()));
            recent.setSteps(book, undone.steps());
            store.changed(manuscript);
            return true;
        }
    }

    /** Keeps the state before and after a step that was just stored; the lock of the book is held. */
    private void remember(Manuscript manuscript, Before before) {
        try {
            JsonElement after = store.toJson(store.load(manuscript));
            List<RecentStates.Step> steps = recent.steps(manuscript.getUuid());
            if (!steps.isEmpty() && steps.getLast().after().equals(after)) {
                return;
            }
            recent.add(manuscript.getUuid(), new RecentStates.Step(before.state(), after), (a, b) -> {
                try {
                    return same(manuscript, a, b);
                } catch (Exception e) {
                    return false;
                }
            });
        } catch (Exception e) {
            // without the buffer a part that is generated again is taken back by what it is noted to have brought
            recent.setSteps(manuscript.getUuid(), List.of());
        }
    }

    /** A stored state with what the author set up for the book as it is now; loads the book again, as the restored state may take parts of it. */
    private S restored(Manuscript manuscript, JsonElement state) throws Exception {
        return store.restored(store.load(manuscript), state.deepCopy());
    }

    /** Whether the tracker followed the story to the same state in both; what the author set up for the book does not count. */
    private boolean same(Manuscript manuscript, JsonElement a, JsonElement b) throws Exception {
        return store.toJson(restored(manuscript, a)).equals(store.toJson(restored(manuscript, b)));
    }

    /** Whether the part at the index or a later one of the branch was read. */
    private static boolean readsFrom(TrackerProgress state, List<Part> branch, int from) {
        return state.getProcessed().stream().anyMatch(p -> BranchProcessor.indexOf(branch, p.getUuid()) >= from);
    }

    /** Whether nothing before the part at the index waits to be read. */
    private static boolean readUpTo(TrackerProgress state, List<Part> branch, int from) {
        int start = state.getStartMessage() == null ? 0 : Math.max(0, BranchProcessor.indexOf(branch, state.getStartMessage()));
        return from <= start || state.getProcessed().stream().anyMatch(p -> p.getUuid().equals(branch.get(from - 1).uuid()));
    }

    /**
     * Brings the state in line with the active branch (a swipe or another branch takes back what came from the parts that are not on
     * it any more), and stores it when that changed anything.
     */
    public int align(Manuscript manuscript) throws Exception {
        synchronized (lockOf(manuscript)) {
            S state = store.load(manuscript);
            int rewound = BranchProcessor.align(state, branch(manuscript));
            if (rewound > 0) {
                store.save(manuscript, state);
                store.changed(manuscript);
            }
            return rewound;
        }
    }

    /**
     * Sets where processing begins; {@code null} = the start of the book. Moving it back makes the parts from the new start unread
     * again, moving it forward leaves what was read.
     */
    public void setStart(Manuscript manuscript, String partUuid) throws Exception {
        synchronized (lockOf(manuscript)) {
            S state = store.load(manuscript);
            state.setStartMessage(partUuid);
            store.save(manuscript, state);
            store.changed(manuscript);
        }
    }

    public Status status(Manuscript manuscript) throws Exception {
        S state = store.load(manuscript);
        List<Part> branch = branch(manuscript);
        BranchProcessor.align(state, branch);
        int cursor = BranchProcessor.cursorPosition(state, branch);
        // the parts before the start point are never read, they are not unread
        int start = state.getStartMessage() == null ? 0 : Math.max(0, BranchProcessor.indexOf(branch, state.getStartMessage()));
        return new Status(branch.size(), cursor, BranchProcessor.changedSinceProcessed(state, branch),
                Math.max(0, branch.size() - Math.max(cursor, start)));
    }

    /** What a series with the model over the parts after the cursor would cost, see {@link RunEstimate}. */
    public RunEstimate estimate(Manuscript manuscript) throws Exception {
        S state = store.load(manuscript);
        List<Part> branch = branch(manuscript);
        List<Part> pending = BranchProcessor.pending(state, branch, branch.size(), NO_LIMIT);
        long characters = 0;
        for (Part part : pending) {
            characters += part.text() == null ? 0 : part.text().length();
        }
        return RunEstimate.of(pending.size(), partsPerRun(state), characters);
    }

    /** Takes back one change of the log of the runs that applied without asking. */
    public TrackerChangeLog.Outcome revertChange(Manuscript manuscript, String entryId) throws Exception {
        synchronized (lockOf(manuscript)) {
            S state = store.load(manuscript);
            TrackerChangeLog.Outcome outcome = revert(state, entryId);
            if (outcome == TrackerChangeLog.Outcome.REVERTED) {
                store.save(manuscript, state);
                store.changed(manuscript);
            }
            return outcome;
        }
    }

    // --- checkpoints ---

    /** The state as a run found it, kept until the run knows what it changed, see {@link #checkpoint}. */
    public record Before(JsonElement state, String cursor) {
    }

    /** The state as it was loaded, before the run changes it (a copy: the run goes on changing the state). */
    public Before before(S state) {
        return new Before(store.toJson(state), state.getCursor());
    }

    /**
     * Takes a checkpoint of the state as the run found it (see {@link TrackerCheckpoints}), so that the run can be undone and its parts
     * read again; called by the commits of the runs with the lock of the book held, after the run was stored. The state is also kept for
     * a part that is generated again, see {@link #undoReplaced}. A failure is logged, the
     * run stays committed.
     *
     * @param added     what the run added (or all its changes)
     * @param retracted what the run took back, 0 for a tracker that counts its changes together
     * @param runStart  whether the state is the one before a whole run (its first request), kept whatever the limit
     */
    public void checkpoint(Manuscript manuscript, Before before, Checkpoint.Kind kind, int added, int retracted, boolean runStart) {
        remember(manuscript, before);
        try {
            checkpoints.take(files(manuscript), before.state(), before.cursor(), kind, added, retracted, runStart);
        } catch (Exception e) {
            // the book is gone or not stored; there is nothing to return to then
        }
    }

    /** The checkpoints of the book whose part is on the active branch, newest first. */
    public List<TrackerCheckpoints.Placed> checkpoints(Manuscript manuscript, List<Part> branch) throws Exception {
        return TrackerCheckpoints.onBranch(checkpoints.list(files(manuscript)), branch);
    }

    /**
     * Returns the tracker to a checkpoint: what it followed is the checkpoint's, what the author set up for the book stays (see
     * {@link TrackerStore#restored}). The next run reads the parts after the part of the checkpoint.
     */
    public TrackerCheckpoints.Restore restoreCheckpoint(Manuscript manuscript, String checkpointId) throws Exception {
        synchronized (lockOf(manuscript)) {
            List<Part> branch = branch(manuscript);
            S current = store.load(manuscript);
            TrackerCheckpoints.Restore outcome = checkpoints.restore(files(manuscript), checkpointId, branch, store.toJson(current),
                    current.getCursor(), json -> {
                        S restored = store.restored(current, json);
                        BranchProcessor.align(restored, branch);
                        store.save(manuscript, restored);
                    });
            if (outcome == TrackerCheckpoints.Restore.RESTORED) {
                store.changed(manuscript);
            }
            return outcome;
        }
    }

    private CheckpointFiles files(Manuscript manuscript) throws Exception {
        Manuscript stored = manuscript.getId() != null ? manuscript : manuscriptService.find(manuscript);
        return new ResourceCheckpointFiles(resourceService, stored != null ? stored : manuscript);
    }

    /** The lock of the book: whoever loads, changes and stores its state holds it. */
    public Object lockOf(Manuscript manuscript) {
        return locks.computeIfAbsent(manuscript.getUuid(), _ -> new Object());
    }
}
