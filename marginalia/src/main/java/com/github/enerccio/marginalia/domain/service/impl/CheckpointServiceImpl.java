package com.github.enerccio.marginalia.domain.service.impl;

import com.github.enerccio.marginalia.Defaults;
import com.github.enerccio.marginalia.domain.model.impl.AgentMessage;
import com.github.enerccio.marginalia.domain.model.impl.AgentRun;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.marginalia.domain.service.ManuscriptService.AgenticCopy;
import com.github.enerccio.marginalia.domain.service.agent.*;
import com.github.enerccio.llm.commons.domain.service.agent.*;
import com.github.enerccio.marginalia.domain.service.agent.CheckpointStore.Info;
import com.github.enerccio.marginalia.domain.service.agent.CheckpointStore.Kind;
import com.github.enerccio.llm.commons.domain.service.inference.LLMChatMessage;
import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.llm.commons.domain.service.inference.LLMToolCall;
import com.github.enerccio.llm.commons.domain.traits.CommonTx;
import com.github.enerccio.llm.commons.domain.traits.CommonTxReadOnly;
import com.github.enerccio.llm.commons.loc.Language;
import com.github.enerccio.marginalia.loc.MarginaliaLocalization;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.utils.TextDiff;
import com.google.gson.JsonObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;

public class CheckpointServiceImpl implements CheckpointService {

    private static final Logger log = LoggerFactory.getLogger(CheckpointServiceImpl.class);

    // a saved workspace is unpacked to the size it had, with some room for the folders
    private static final long UNPACK_SLACK_BYTES = 1024 * 1024;

    @Autowired
    private MarginaliaLocalization loc;

    @Autowired
    @Lazy
    private AgentRunService agentRunService;

    @Autowired
    @Lazy
    private AgentService agentService;

    @Autowired
    @Lazy
    private AgentVirtualFileSystemService fileSystemService;

    @Autowired
    @Lazy
    private ManuscriptService manuscriptService;

    @Autowired
    @Lazy
    private AgentRunPairService pairService;

    @Autowired
    @Lazy
    private AgentMessageService messageService;

    // by run uuid: whoever makes, deletes or restores a checkpoint of a run takes its lock
    private final Map<String, Lock> locks = new ConcurrentHashMap<>();

    private Lock lockOf(AgentRun run) {
        return locks.computeIfAbsent(run.getUuid(), uuid -> new ReentrantLock());
    }

    private AgentRun own(AgentRun run) throws Exception {
        AgentRun stored = run == null ? null : agentRunService.findForUser(run.getUuid());
        if (stored == null) {
            throw new IllegalArgumentException("The run does not exist");
        }
        return stored;
    }

    private CheckpointStore storeOf(AgentRun run) throws Exception {
        RunFolder folder = fileSystemService.getFolder(run);
        return new CheckpointStore(folder.checkpoints());
    }

    private long quotaOf(AgentRun run) throws Exception {
        long granted = agentService.getGrant(run.getOwner()).maxCheckpointBytes();
        return granted > 0 ? granted : DEFAULT_QUOTA_BYTES;
    }

    // ---------------------------------------------------------------------------------------------------------------
    // making
    // ---------------------------------------------------------------------------------------------------------------

    @Override
    public Info ensureStart(AgentRun run) throws Exception {
        AgentRun stored = own(run);
        Lock lock = lockOf(stored);
        lock.lock();
        try {
            for (Info info : storeOf(stored).list()) {
                if (info.kind() == Kind.START) {
                    return info;
                }
            }
            return make(stored, Kind.START, "start of the run", null, 0).checkpoint();
        } finally {
            lock.unlock();
        }
    }

    @Override
    public Made makeAutomatic(AgentRun run, String label) throws Exception {
        return makeAutomatic(run, label, null);
    }

    @Override
    public Made makeAutomatic(AgentRun run, String label, int forgetLast) throws Exception {
        return makeAutomatic(run, label, null, forgetLast);
    }

    private Made makeAutomatic(AgentRun run, String label, String protectedId) throws Exception {
        return makeAutomatic(run, label, protectedId, 0);
    }

    private Made makeAutomatic(AgentRun run, String label, String protectedId, int forgetLast) throws Exception {
        AgentRun stored = own(run);
        Lock lock = lockOf(stored);
        lock.lock();
        try {
            return make(stored, Kind.AUTOMATIC, label, protectedId, forgetLast);
        } finally {
            lock.unlock();
        }
    }

    @Override
    public Made makeManual(AgentRun run, String label) throws Exception {
        AgentRun stored = own(run);
        Lock lock = lockOf(stored);
        lock.lock();
        try {
            return make(stored, Kind.MANUAL, label, null, 0);
        } finally {
            lock.unlock();
        }
    }

    /**
     * Writes a checkpoint and decides whether it fits. The caller holds the lock of the run.
     *
     * @param protectedId a checkpoint the ring must not let go of (the one being restored), may be null
     * @param forgetLast  how many of the last rows of the transcript a rewind to this checkpoint forgets besides the ones after it
     */
    private Made make(AgentRun run, Kind kind, String label, String protectedId, int forgetLast) throws Exception {
        Manuscript copy = run.getWorkingCopy();
        if (copy == null) {
            throw new CheckpointException("The run has no working copy, there is nothing to save");
        }
        CheckpointStore store = storeOf(run);
        List<Info> before = store.list();
        long quota = quotaOf(run);
        JsonObject snapshot = manuscriptService.snapshotAgenticCopy(copy);
        List<UuidPair> pairs = pairService.getAll(run);
        VirtualFileSystem files = fileSystemService.open(run);
        try (CheckpointStore.Pending pending = store.begin(kind, label, run.getRounds(), messageService.lastRow(run, forgetLast))) {
            pending.write(snapshot, pairs, files);
            long size = pending.size();
            long used = before.stream().mapToLong(Info::bytes).sum();
            List<Info> dropped = new ArrayList<>();
            switch (kind) {
                case START -> {
                    if (used + size > quota) {
                        throw new CheckpointFullException("The checkpoint of the start needs " + CheckpointText.bytes(size)
                                + ", more than the " + CheckpointText.bytes(quota) + " the checkpoints of a run may take");
                    }
                }
                case AUTOMATIC -> dropped.addAll(ringDrops(before, size, quota, protectedId));
                case MANUAL -> {
                    long reserve = reserve(before, size);
                    if (used + size + reserve > quota) {
                        throw new CheckpointFullException(fullMessage(size, quota, used, reserve, before));
                    }
                }
            }
            Info made = pending.commit();
            for (Info gone : dropped) {
                store.delete(gone.id());
            }
            log.info("Agent run {}: checkpoint {} ({}) made, {}, {} workspace file(s){}", run.getUuid(), made.id(),
                    kind.name().toLowerCase(), CheckpointText.bytes(made.bytes()), made.workspaceFiles(),
                    dropped.isEmpty() ? "" : ", " + dropped.size() + " older automatic one(s) dropped");
            return new Made(made, dropped);
        } catch (IOException e) {
            throw new CheckpointException("The checkpoint could not be saved: " + e.getMessage());
        }
    }

    /**
     * Which automatic checkpoints the new one pushes out: the oldest ones beyond the ring, and more of them when the quota
     * is still exceeded. The start and the ones made on purpose are never touched.
     *
     * @throws CheckpointFullException when the quota can't hold the new one anyway
     */
    private static List<Info> ringDrops(List<Info> before, long size, long quota, String protectedId) {
        List<Info> automatic = before.stream().filter(info -> info.kind() == Kind.AUTOMATIC && !info.id().equals(protectedId)).toList();
        int keep = CheckpointStore.RING - 1;
        List<Info> dropped = new ArrayList<>();
        long used = before.stream().mapToLong(Info::bytes).sum();
        long autoCount = before.stream().filter(info -> info.kind() == Kind.AUTOMATIC).count();
        int next = 0;
        while (next < automatic.size() && (autoCount - dropped.size() > keep || used + size > quota)) {
            Info oldest = automatic.get(next++);
            dropped.add(oldest);
            used -= oldest.bytes();
        }
        if (used + size > quota) {
            throw new CheckpointFullException("The automatic checkpoint needs " + CheckpointText.bytes(size)
                    + " and the checkpoints made on purpose take the rest of the " + CheckpointText.bytes(quota));
        }
        return dropped;
    }

    /**
     * What the runner may still need: room for the start checkpoint if it is missing and for the ring to fill up, at the
     * size of the newest checkpoint.
     */
    private static long reserve(List<Info> before, long size) {
        long estimate = before.isEmpty() ? size : before.getLast().bytes();
        long automatic = before.stream().filter(info -> info.kind() == Kind.AUTOMATIC).count();
        boolean start = before.stream().anyMatch(info -> info.kind() == Kind.START);
        return (CheckpointStore.RING - automatic + (start ? 0 : 1)) * estimate;
    }

    private static String fullMessage(long size, long quota, long used, long reserve, List<Info> before) {
        long free = Math.max(0, quota - used - reserve);
        StringBuilder text = new StringBuilder("The checkpoint needs ").append(CheckpointText.bytes(size)).append(", but only ")
                .append(CheckpointText.bytes(free)).append(" are free: the checkpoints of a run may take ")
                .append(CheckpointText.bytes(quota)).append(", they take ").append(CheckpointText.bytes(used))
                .append(" and ").append(CheckpointText.bytes(reserve)).append(" are kept for the automatic ones.");
        if (size + reserve > quota) {
            text.append(" It would not fit even with no other checkpoint, so deleting does not help; tell the author.");
        } else if (!before.isEmpty()) {
            text.append(" Delete the checkpoints you do not need with checkpoint_delete and try again. The checkpoints:\n")
                    .append(CheckpointText.list(before));
        }
        return text.toString();
    }

    // ---------------------------------------------------------------------------------------------------------------
    // reading and deleting
    // ---------------------------------------------------------------------------------------------------------------

    @Override
    public List<Info> list(AgentRun run) throws Exception {
        return storeOf(own(run)).list();
    }

    @Override
    public Usage usage(AgentRun run) throws Exception {
        AgentRun stored = own(run);
        List<Info> infos = storeOf(stored).list();
        long used = infos.stream().mapToLong(Info::bytes).sum();
        long estimate = infos.isEmpty() ? 0 : infos.getLast().bytes();
        return new Usage(used, quotaOf(stored), reserve(infos, estimate), infos.size());
    }

    @Override
    public Info delete(AgentRun run, String id, boolean byAgent) throws Exception {
        AgentRun stored = own(run);
        Lock lock = lockOf(stored);
        lock.lock();
        try {
            CheckpointStore store = storeOf(stored);
            Info info = store.find(id);
            if (info == null) {
                throw new CheckpointException("There is no checkpoint " + id + ". The checkpoints:\n" + CheckpointText.list(store.list()));
            }
            if (byAgent) {
                if (info.kind() == Kind.START) {
                    throw new CheckpointException("The checkpoint of the start of the run can't be deleted");
                }
                List<Info> all = store.list();
                if (all.getLast().id().equals(info.id())) {
                    throw new CheckpointException("The newest checkpoint can't be deleted, so that there is always a state to go back to");
                }
            }
            store.delete(info.id());
            log.info("Agent run {}: checkpoint {} deleted{}", stored.getUuid(), info.id(), byAgent ? " by the agent" : "");
            return info;
        } finally {
            lock.unlock();
        }
    }

    @Override
    public Path file(AgentRun run, String id) throws Exception {
        Path file = storeOf(own(run)).fileOf(id);
        if (file == null) {
            throw new CheckpointException("There is no checkpoint " + id);
        }
        return file;
    }

    // ---------------------------------------------------------------------------------------------------------------
    // comparing
    // ---------------------------------------------------------------------------------------------------------------

    // the files of the workspace one comparison looks at
    private static final int MAX_COMPARED_FILES = 20_000;

    @Override
    @CommonTxReadOnly
    public Difference diff(AgentRun run, String id, String path) throws Exception {
        AgentRun stored = own(run);
        Lock lock = lockOf(stored);
        lock.lock();
        try (CheckpointStore.Snapshot snapshot = openOrFail(storeOf(stored), id)) {
            VirtualFileSystem files = fileSystemService.open(stored);
            VirtualPath filter = path == null || path.isBlank() ? null : files.parse(path);
            MergePlan book = null;
            if (filter == null) {
                JsonObject now = manuscriptService.snapshotAgenticCopy(stored.getWorkingCopy());
                book = MergeDiff.between(snapshot.manuscript(), keysOf(snapshot.pairs()), now, keysOf(pairService.getAll(stored)));
            }
            List<FileChange> changes = new ArrayList<>();
            Map<VirtualPath, VirtualEntry> current = new TreeMap<>();
            for (VirtualEntry entry : files.walk(VirtualPath.ROOT, MAX_COMPARED_FILES)) {
                if (!entry.directory() && (filter == null || entry.path().startsWith(filter))) {
                    current.put(entry.path(), entry);
                }
            }
            Set<VirtualPath> saved = new HashSet<>();
            List<ZipEntry> entries = new ArrayList<>(snapshot.zip().stream().toList());
            entries.sort(Comparator.comparing(ZipEntry::getName));
            for (ZipEntry entry : entries) {
                if (entry.isDirectory() || !entry.getName().startsWith(CheckpointStore.WORKSPACE)) {
                    continue;
                }
                VirtualPath file;
                try {
                    file = files.parse("/" + entry.getName().substring(CheckpointStore.WORKSPACE.length()));
                } catch (VirtualFileException e) {
                    continue;
                }
                if (filter != null && !file.startsWith(filter)) {
                    continue;
                }
                saved.add(file);
                VirtualEntry now = current.get(file);
                if (now == null) {
                    changes.add(new FileChange(file.toString(), MergePlan.Change.DELETED, entry.getSize(), 0));
                } else if (now.size() != entry.getSize() || crc(files, file) != entry.getCrc()) {
                    changes.add(new FileChange(file.toString(), MergePlan.Change.CHANGED, entry.getSize(), now.size()));
                }
            }
            current.forEach((file, entry) -> {
                if (!saved.contains(file)) {
                    changes.add(new FileChange(file.toString(), MergePlan.Change.ADDED, 0, entry.size()));
                }
            });
            changes.sort(Comparator.comparing(FileChange::path));
            TextDiff.Result lines = null;
            if (filter != null) {
                if (files.stat(filter) == null && !savedUnder(entries, filter)) {
                    throw new CheckpointException("There is no " + filter + " in the checkpoint " + snapshot.info().id() + " or now");
                }
                if (changes.size() == 1 && changes.getFirst().path().equals(filter.toString())) {
                    lines = fileLines(snapshot, files, filter, changes.getFirst());
                }
            }
            return new Difference(snapshot.info(), book, changes, lines);
        } catch (IOException e) {
            throw new CheckpointException("The checkpoint could not be read: " + e.getMessage());
        } finally {
            lock.unlock();
        }
    }

    private static CheckpointStore.Snapshot openOrFail(CheckpointStore store, String id) throws IOException {
        String normal = CheckpointStore.normalizeId(id);
        if (normal == null || store.find(normal) == null) {
            throw new CheckpointException("There is no checkpoint " + id + ". The checkpoints:\n" + CheckpointText.list(store.list()));
        }
        return store.open(normal);
    }

    /**
     * The key of every item of a copy for the comparison of two states: the uuid of the original, for an item the agent made its
     * handle (the same after a restore, which makes the items of a new copy), else its own uuid.
     */
    private static Map<String, String> keysOf(List<UuidPair> pairs) {
        Map<String, String> keys = new HashMap<>();
        for (UuidPair pair : pairs) {
            keys.put(pair.copyUuid(), pair.originalUuid() != null ? pair.originalUuid()
                    : MergeDiff.NEW + (pair.handle() != null ? pair.handle() : pair.copyUuid()));
        }
        return keys;
    }

    private static boolean savedUnder(List<ZipEntry> entries, VirtualPath folder) {
        String name = CheckpointStore.WORKSPACE + folder.toString().substring(1);
        return folder.isRoot() || entries.stream().map(ZipEntry::getName).anyMatch(entry -> entry.equals(name) || entry.equals(name + "/")
                || entry.startsWith(name + "/"));
    }

    private static long crc(VirtualFileSystem files, VirtualPath file) {
        CRC32 crc = new CRC32();
        try {
            crc.update(files.read(file));
        } catch (VirtualFileException e) {
            // not readable: never equal to the saved one
            return -1;
        }
        return crc.getValue();
    }

    private static TextDiff.Result fileLines(CheckpointStore.Snapshot snapshot, VirtualFileSystem files, VirtualPath file, FileChange change)
            throws IOException {
        String before = "";
        String after = "";
        try {
            if (change.change() != MergePlan.Change.ADDED) {
                ZipEntry entry = snapshot.zip().getEntry(CheckpointStore.WORKSPACE + file.toString().substring(1));
                try (InputStream in = snapshot.zip().getInputStream(entry)) {
                    before = VirtualFileSystem.decodeText(in.readAllBytes(), file);
                }
            }
            if (change.change() != MergePlan.Change.DELETED) {
                after = files.readText(file);
            }
        } catch (VirtualFileException e) {
            // an image or another file that is not text
            return null;
        }
        return TextDiff.diff(before, after);
    }

    // ---------------------------------------------------------------------------------------------------------------
    // restoring
    // ---------------------------------------------------------------------------------------------------------------

    @Override
    @CommonTx
    public Restored restore(AgentRun run, String id) throws Exception {
        AgentRun stored = own(run);
        Lock lock = lockOf(stored);
        lock.lock();
        try {
            CheckpointStore store = storeOf(stored);
            Info info = store.find(id);
            if (info == null) {
                throw new CheckpointException("There is no checkpoint " + id + ". The checkpoints:\n" + CheckpointText.list(store.list()));
            }
            // what the run is now, in case the restore was a mistake; it never pushes out the checkpoint that is restored
            Info safety = null;
            try {
                safety = makeAutomatic(stored, "before restoring " + info.id(), info.id()).checkpoint();
            } catch (CheckpointFullException e) {
                log.info("Agent run {}: no room for a checkpoint before the restore: {}", stored.getUuid(), e.getMessage());
            }
            try (CheckpointStore.Snapshot snapshot = store.open(info.id())) {
                AgenticCopy fresh = manuscriptService.createAgenticCopyFromSnapshot(snapshot.manuscript());
                List<UuidPair> pairs = remap(fresh.pairs(), snapshot.pairs(), pairService.getAll(stored));
                AgentRun replaced = agentRunService.replaceWorkingCopy(stored, fresh.manuscript(), pairs);
                // the sub-agents that were only paused worked in the book that is gone
                messageService.endOpenThreads(replaced, "CANCELLED", "The book was restored to checkpoint " + info.id() + " while it waited.");
                // the files last: when this fails the database work is rolled back and the workspace is as it was
                List<String> removed = fileSystemService.open(replaced).restoreWorkspace(snapshot.zip(), CheckpointStore.WORKSPACE,
                        info.workspaceBytes() + UNPACK_SLACK_BYTES);
                log.info("Agent run {}: restored to checkpoint {}, {} workspace file(s) removed", stored.getUuid(), info.id(), removed.size());
                return new Restored(info, safety, removed, replaced);
            }
        } catch (IOException e) {
            throw new CheckpointException("The checkpoint could not be restored: " + e.getMessage());
        } finally {
            lock.unlock();
        }
    }

    // ---------------------------------------------------------------------------------------------------------------
    // rewinding
    // ---------------------------------------------------------------------------------------------------------------

    /**
     * How many rows of the transcript stay when the run goes back to the checkpoint: the rows up to the one it was made at.
     *
     * @throws CheckpointException when the checkpoint has no place in the conversation, or it was rewound over
     */
    private int keepOf(AgentRun run, Info info) throws Exception {
        if (info.after() == null) {
            throw new CheckpointException("The checkpoint " + info.id() + " does not know where in the conversation it was made, so the "
                    + "conversation can't go back to it. Restore it instead.");
        }
        AgentMessage row = messageService.findForUser(info.after());
        if (row == null || row.getRun() == null || !row.getRun().getUuid().equals(run.getUuid()) || row.isRewound()) {
            throw new CheckpointException("The conversation after the checkpoint " + info.id() + " was undone by a rewind to an earlier one. "
                    + "Restore it instead.");
        }
        return row.getOrdinal() + 1;
    }

    @Override
    @CommonTxReadOnly
    public Set<String> rewindable(AgentRun run) throws Exception {
        AgentRun stored = own(run);
        Set<String> ids = new HashSet<>();
        for (Info info : storeOf(stored).list()) {
            try {
                keepOf(stored, info);
                ids.add(info.id());
            } catch (CheckpointException e) {
                // restore only
            }
        }
        return ids;
    }

    @Override
    @CommonTx
    public Rewound rewind(AgentRun run, String id) throws Exception {
        AgentRun stored = own(run);
        if (!stored.getStatus().isResumable()) {
            throw new CheckpointException("The run has to be paused or stopped to go back in its conversation, it is " + stored.getStatus());
        }
        Lock lock = lockOf(stored);
        lock.lock();
        try {
            Info info = storeOf(stored).find(id);
            if (info == null) {
                throw new CheckpointException("There is no checkpoint " + id);
            }
            return rewound(stored, info, keepOf(stored, info));
        } finally {
            lock.unlock();
        }
    }

    /**
     * The checkpoint a rewind to before a message goes to, and how many rows of the transcript stay with it.
     */
    private record Target(Info info, int keep) {
    }

    /**
     * The newest checkpoint whose place in the conversation is at or before the message. The checkpoint of the start has no
     * place when the transcript was still empty then: that is the very beginning.
     */
    private Target targetOf(AgentRun run, String messageUuid) throws Exception {
        AgentMessage row = messageUuid == null ? null : messageService.findForUser(messageUuid);
        if (row == null || row.getRun() == null || !row.getRun().getUuid().equals(run.getUuid())) {
            throw new CheckpointException("The message is not a message of this run");
        }
        if (row.isRewound()) {
            throw new CheckpointException("The message was undone by a rewind before, the conversation can't go back to it");
        }
        Target best = null;
        for (Info info : storeOf(run).list()) {
            int keep;
            try {
                keep = info.after() == null && info.kind() == Kind.START ? 0 : keepOf(run, info);
            } catch (CheckpointException e) {
                // no place in the conversation, or one that was rewound over
                continue;
            }
            if (keep <= row.getOrdinal() && (best == null || keep >= best.keep())) {
                best = new Target(info, keep);
            }
        }
        if (best == null) {
            throw new CheckpointException("No checkpoint was made before this message, the conversation can't go back to it");
        }
        return best;
    }

    @Override
    @CommonTxReadOnly
    public RewindPlan planRewindToMessage(AgentRun run, String messageUuid) throws Exception {
        AgentRun stored = own(run);
        Target target = targetOf(stored, messageUuid);
        int forgotten = (int) messageService.messages(stored).stream()
                .filter(row -> !row.isRewound() && row.getOrdinal() >= target.keep()).count();
        return new RewindPlan(target.info(), forgotten);
    }

    @Override
    @CommonTx
    public Rewound rewindToMessage(AgentRun run, String messageUuid) throws Exception {
        AgentRun stored = own(run);
        if (!stored.getStatus().isResumable()) {
            throw new CheckpointException("The run has to be paused or stopped to go back in its conversation, it is " + stored.getStatus());
        }
        Lock lock = lockOf(stored);
        lock.lock();
        try {
            Target target = targetOf(stored, messageUuid);
            return rewound(stored, target.info(), target.keep());
        } finally {
            lock.unlock();
        }
    }

    /**
     * The rewind itself. The caller holds the lock of the run and has checked that it is paused or stopped.
     *
     * @param keep how many rows of the transcript stay
     */
    private Rewound rewound(AgentRun stored, Info info, int keep) throws Exception {
        // the state first: it saves the state before as a checkpoint with the conversation as it is; the rows are only marked
        // after it, in the same transaction, so a failure of either leaves the database as it was
        Restored restored = restore(stored, info.id());
        AgentRun back = restored.run();
        int forgotten = messageService.rewind(back, keep);
        // the plan kept is the one of the conversation before the rewind; the runner reads the one of the rows that are left
        fileSystemService.writePlan(back, null);
        List<LLMChatMessage> tell = new ArrayList<>();
        // the author rewinds from the interface: the agent is told in its own language
        Defaults defaults = loc.getDefaults(Language.of(back.getLanguage()));
        // a round that was cut in the middle: the calls that are left have no result, a model can't be sent that
        List<LLMChatMessage> kept = messageService.transcript(back);
        Set<String> answered = new HashSet<>();
        LLMChatMessage calls = null;
        for (LLMChatMessage message : kept) {
            if (message.getRole() == LLMRole.ASSISTANT) {
                calls = message.hasToolCalls() ? message : null;
                answered.clear();
            } else if (message.getRole() == LLMRole.TOOL) {
                answered.add(message.getToolCallId());
            }
        }
        if (calls != null) {
            for (LLMToolCall call : calls.getToolCalls()) {
                if (!answered.contains(call.getId())) {
                    tell.add(LLMChatMessage.ofToolResult(call.getId(), defaults.agentRewoundCall()));
                }
            }
        }
        StringBuilder note = new StringBuilder(String.format(defaults.agentRewound(), info.id(), info.round(), forgotten));
        if (!restored.removedFiles().isEmpty()) {
            note.append(" The files you wrote after it are gone: ")
                    .append(restored.removedFiles().stream().limit(20).collect(java.util.stream.Collectors.joining(", ")))
                    .append(restored.removedFiles().size() > 20 ? ", ..." : ".");
        }
        tell.add(LLMChatMessage.of(LLMRole.USER, note.toString()));
        messageService.append(back, tell);
        log.info("Agent run {}: rewound to checkpoint {}, {} message(s) forgotten", stored.getUuid(), info.id(), forgotten);
        return new Rewound(restored, forgotten);
    }

    /**
     * The pairs of the new copy. An item of it was an item of the old copy (the new pair names that uuid as its original,
     * see {@code createAgenticCopyFromSnapshot}); it gets the original and the handle the old item has now, else those it had
     * when the checkpoint was made. The handles of items that were made after the checkpoint stay in the table without an
     * item: a handle of the transcript then points at nothing and is never given to another item.
     */
    public static List<UuidPair> remap(List<UuidPair> fresh, List<UuidPair> saved, List<UuidPair> current) {
        Map<String, UuidPair> savedByCopy = new HashMap<>();
        saved.forEach(pair -> savedByCopy.put(pair.copyUuid(), pair));
        Map<String, UuidPair> currentByCopy = new HashMap<>();
        current.forEach(pair -> currentByCopy.put(pair.copyUuid(), pair));
        List<UuidPair> pairs = new ArrayList<>();
        Set<String> taken = new HashSet<>();
        for (UuidPair made : fresh) {
            String before = made.originalUuid();
            UuidPair source = currentByCopy.containsKey(before) ? currentByCopy.get(before) : savedByCopy.get(before);
            if (source == null) {
                continue;
            }
            taken.add(before);
            pairs.add(new UuidPair(made.kind(), made.copyUuid(), source.originalUuid(), source.handle()));
        }
        for (UuidPair pair : current) {
            if (!taken.contains(pair.copyUuid()) && pair.handle() != null) {
                pairs.add(pair);
            }
        }
        return pairs;
    }
}
