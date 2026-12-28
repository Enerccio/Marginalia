package com.github.enerccio.marginalia.extensions.loreupdater.service;

import com.github.enerccio.marginalia.domain.service.ContentGate;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.model.LoreSections;
import com.github.enerccio.marginalia.domain.model.LoreSection;
import com.github.enerccio.llm.commons.domain.service.ResourceService;
import com.github.enerccio.llm.commons.domain.service.structured.StructuredOutputs;
import com.github.enerccio.marginalia.domain.components.PartLoreUsage;
import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.ChatMessageService;
import com.github.enerccio.marginalia.domain.service.LoreUsageService;
import com.github.enerccio.marginalia.domain.service.LorebookEntryService;
import com.github.enerccio.marginalia.domain.service.LorebookService;
import com.github.enerccio.marginalia.domain.service.ManuscriptService;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationRequest;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationRequestType;
import com.github.enerccio.marginalia.extensions.PartTextRegistry;
import com.github.enerccio.marginalia.extensions.loreupdater.model.EntryLayer;
import com.github.enerccio.marginalia.extensions.loreupdater.model.LayerLogEntry;
import com.github.enerccio.marginalia.extensions.loreupdater.model.LoreLayer;
import com.github.enerccio.marginalia.extensions.loreupdater.model.LoreVersion;
import com.github.enerccio.marginalia.extensions.loreupdater.model.VersionSource;
import com.github.enerccio.marginalia.extensions.storytracker.checkpoint.Checkpoint;
import com.github.enerccio.marginalia.extensions.storytracker.checkpoint.CheckpointFiles;
import com.github.enerccio.marginalia.extensions.storytracker.checkpoint.ResourceCheckpointFiles;
import com.github.enerccio.marginalia.extensions.storytracker.checkpoint.TrackerCheckpoints;
import com.github.enerccio.marginalia.extensions.storytracker.llm.Live;
import com.github.enerccio.marginalia.extensions.storytracker.llm.ModelCall;
import com.github.enerccio.marginalia.extensions.storytracker.llm.TrackerModels;
import com.github.enerccio.marginalia.extensions.storytracker.llm.TrackerModels.ModelSelection;
import com.github.enerccio.marginalia.extensions.storytracker.log.TrackerChangeLog;
import com.github.enerccio.marginalia.extensions.storytracker.process.Part;
import com.github.enerccio.marginalia.extensions.storytracker.process.StoryBranch;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/**
 * The versions of the lore entries of a book: stored in the book's attributes, put into the prompt in the place of the entries'
 * own text, changed by the user (the Lore tab, the Lore updates tab) and by the model (a reading of the story the user reviews),
 * taken back through the log or a checkpoint, and written into the entry when the user bakes a version in.
 */
@Configurable
public class LoreUpdaterService {

    /** The name of the plugin's runs, checkpoints and inference sessions. */
    public static final String SOURCE = "lore-updater";
    /** The inherited setting of the system message. */
    public static final String PROMPT = "loreupdater.prompt";
    /** The part of the context the request may take, the rest is left for the answer (which repeats the entries). */
    static final double REQUEST_SHARE = 0.45;

    @Autowired
    private ContentGate contentGate;

    @Autowired
    private ManuscriptService manuscriptService;
    @Autowired
    private ChatMessageService chatMessageService;
    @Autowired
    private LorebookEntryService lorebookEntryService;
    @Autowired
    private LorebookService lorebookService;
    @Autowired
    private LoreUsageService loreUsageService;
    @Autowired
    private ResourceService resourceService;
    @Autowired
    private PartTextRegistry partTexts;

    private final Gson gson = new Gson();
    private final TrackerCheckpoints checkpoints = new TrackerCheckpoints(SOURCE);
    private final Map<String, Object> locks = new ConcurrentHashMap<>();
    private final Map<String, Set<Runnable>> changeListeners = new ConcurrentHashMap<>();
    private VcsBridge vcs;

    public void setVcs(VcsBridge vcs) {
        this.vcs = vcs;
    }

    public boolean keepsHistory() {
        return vcs != null && vcs.isAvailable();
    }

    // --- storing ---

    /** The layer stored in the book as it is held, an empty one when there is none. */
    public LoreLayer read(Manuscript manuscript) {
        JsonObject attrs = manuscript.getAttributes();
        LoreLayer layer = attrs != null && attrs.has(LoreLayer.KEY) ? gson.fromJson(attrs.get(LoreLayer.KEY), LoreLayer.class) : null;
        return layer != null ? layer : new LoreLayer();
    }

    /** The layer as it is stored now. */
    public LoreLayer load(Manuscript manuscript) throws Exception {
        Manuscript current = manuscriptService.find(manuscript);
        return read(current != null ? current : manuscript);
    }

    public void save(Manuscript manuscript, LoreLayer layer) throws Exception {
        manuscriptService.update(manuscript, current -> {
            JsonObject attrs = current.getAttributes();
            if (attrs == null) {
                attrs = new JsonObject();
                current.setAttributes(attrs);
            }
            attrs.add(LoreLayer.KEY, gson.toJsonTree(layer));
        });
    }

    public JsonElement toJson(LoreLayer layer) {
        return gson.toJsonTree(layer);
    }

    public LoreLayer fromJson(JsonElement json) {
        LoreLayer layer = json == null || json.isJsonNull() ? null : gson.fromJson(json, LoreLayer.class);
        return layer != null ? layer : new LoreLayer();
    }

    /**
     * Calls {@code listener} when {@link #changed} says the layer of the book changed (another view, the Lore tab).
     *
     * @return what removes the listener
     */
    public Runnable onChange(Manuscript manuscript, Runnable listener) {
        String key = manuscript.getUuid();
        changeListeners.computeIfAbsent(key, _ -> new CopyOnWriteArraySet<>()).add(listener);
        return () -> changeListeners.computeIfPresent(key, (_, set) -> {
            set.remove(listener);
            return set.isEmpty() ? null : set;
        });
    }

    public void changed(Manuscript manuscript) {
        Set<Runnable> listeners = changeListeners.get(manuscript.getUuid());
        if (listeners != null) {
            listeners.forEach(Runnable::run);
        }
    }

    public Object lockOf(Manuscript manuscript) {
        return locks.computeIfAbsent(manuscript.getUuid(), _ -> new Object());
    }

    /** Loads the layer, changes it and stores it with the lock of the book; the change returns the entries of the log. */
    private void change(Manuscript manuscript, LayerChange change) throws Exception {
        synchronized (lockOf(manuscript)) {
            LoreLayer layer = load(manuscript);
            List<LayerLogEntry> logged = change.apply(layer);
            if (logged == null) {
                return;
            }
            TrackerChangeLog.add(layer.getChangeLog(), logged.stream().filter(Objects::nonNull).toList());
            save(manuscript, layer);
        }
        changed(manuscript);
    }

    @FunctionalInterface
    private interface LayerChange {
        /** @return the entries for the log, {@code null} when nothing changed (nothing is stored) */
        List<LayerLogEntry> apply(LoreLayer layer) throws Exception;
    }

    // --- the branch ---

    /** The uuids of the parts of the active branch, in order. */
    public List<String> branch(Manuscript manuscript) throws Exception {
        Manuscript current = manuscriptService.find(manuscript);
        ChatMessage leaf = (current != null ? current : manuscript).getActiveLeaf();
        List<String> uuids = new ArrayList<>();
        if (leaf != null) {
            for (ChatMessage message : chatMessageService.getBranchFromLeaf(leaf)) {
                uuids.add(message.getUuid());
            }
        }
        return uuids;
    }

    /** The parts of the active branch with their text, as the trackers read them. */
    public List<Part> parts(Manuscript manuscript) throws Exception {
        return StoryBranch.read(manuscript, manuscriptService, chatMessageService, partTexts);
    }

    /**
     * The branch a generation writes after: the active branch, without the part a regenerate or a swipe replaces and what follows
     * it (the lorebook step runs before the new part is made).
     */
    public List<String> branchFor(Manuscript manuscript, GenerationRequest request) throws Exception {
        List<String> branch = branch(manuscript);
        if (request != null && request.getRequestType() != GenerationRequestType.NEW_MESSAGE && request.getNode() != null) {
            int index = branch.indexOf(request.getNode().getUuid());
            if (index >= 0) {
                return new ArrayList<>(branch.subList(0, index));
            }
        }
        return branch;
    }

    // --- the prompt ---

    /**
     * Puts the versions that hold for the turn into the activated entries, in the place of the entries (copies that are never
     * stored: the entries stay as they are).
     */
    public void substitute(Manuscript manuscript, GenerationRequest request, List<LorebookEntry> activated) throws Exception {
        LoreLayer layer = load(manuscript);
        if (layer.getEntries().isEmpty() || activated == null || activated.isEmpty()) {
            return;
        }
        List<String> branch = branchFor(manuscript, request);
        for (int i = 0; i < activated.size(); i++) {
            LorebookEntry entry = activated.get(i);
            LoreVersion version = Versions.effective(layer.find(entry.getUuid()), branch);
            if (version != null) {
                LorebookEntry withVersion = copyWithText(entry, mainName(entry), version.getText());
                if (withVersion != null) {
                    activated.set(i, withVersion);
                }
            }
        }
    }

    /** The name of the main section of the entry as it is stored (an activated entry may hold only some of its sections). */
    private String mainName(LorebookEntry entry) throws Exception {
        LorebookEntry stored = lorebookEntryService.findForUser(entry.getUuid());
        LoreSection main = stored == null ? null : MainText.section(stored);
        return main == null ? LoreSection.UNNAMED : main.getName();
    }

    /**
     * What the prompt reads of an entry, with another text of its main section; null when the entry the prompt has holds no
     * section of that name (the model may not get the main section: the version is not its to read either).
     */
    static LorebookEntry copyWithText(LorebookEntry entry, String mainName, String text) {
        LorebookEntry copy = new LorebookEntry();
        copy.setUuid(entry.getUuid());
        copy.setName(entry.getName());
        LoreSections sections = entry.getSections().copy();
        LoreSection main = sections.named(mainName);
        if (main == null) {
            if (!sections.isEmpty()) {
                return null;
            }
            sections.add(new LoreSection(mainName, null, text));
        } else {
            main.setContent(text);
        }
        copy.setSections(sections);
        copy.setRating(entry.getRating());
        copy.setComment(entry.getComment());
        copy.copyShortVersionFrom(entry);
        copy.setInsertionMode(entry.getInsertionMode());
        copy.setOrder(entry.getOrder());
        copy.setLorebook(entry.getLorebook());
        return copy;
    }

    // --- the user's changes ---

    /** Whether the book keeps versions of the entry (the Lore tab shows and edits them then). */
    public boolean tracks(Manuscript manuscript, String entryUuid) throws Exception {
        return load(manuscript).find(entryUuid) != null;
    }

    /** The book keeps versions of the entry from now on: the Lore tab edits them instead of the entry. */
    public void track(Manuscript manuscript, LorebookEntry entry, Lorebook lorebook) throws Exception {
        change(manuscript, layer -> {
            if (layer.find(entry.getUuid()) != null) {
                return null;
            }
            layer.findOrAdd(entry.getUuid(), lorebook == null ? null : lorebook.getUuid(), entry.getName());
            return List.of();
        });
    }

    /** The book keeps no versions of the entry any more; its versions go into the log (they can be taken back). */
    public void untrack(Manuscript manuscript, String entryUuid) throws Exception {
        change(manuscript, layer -> {
            EntryLayer entry = layer.find(entryUuid);
            if (entry == null) {
                return null;
            }
            long now = System.currentTimeMillis();
            List<LayerLogEntry> logged = new ArrayList<>();
            for (LoreVersion version : List.copyOf(entry.getVersions())) {
                logged.add(Versions.delete(entry, version, now));
            }
            layer.getEntries().remove(entry);
            return logged;
        });
    }

    /**
     * An edit of the text the Lore tab shows (the one that holds after the active branch): it becomes a version of the last part of
     * the branch instead of a change of the entry.
     *
     * @param base the entry's own text
     * @return false when the book keeps no versions of the entry (the edit is the entry's own)
     */
    public boolean edit(Manuscript manuscript, LorebookEntry entry, String base, String text) throws Exception {
        boolean[] tracked = {false};
        List<String> branch = branch(manuscript);
        change(manuscript, layer -> {
            EntryLayer layerEntry = layer.find(entry.getUuid());
            if (layerEntry == null) {
                return null;
            }
            tracked[0] = true;
            layerEntry.setName(entry.getName());
            LayerLogEntry logged = Versions.edit(layerEntry, base, text, branch, System.currentTimeMillis());
            return logged == null ? null : List.of(logged);
        });
        return tracked[0];
    }

    /** The text the Lore tab shows for the entry: the version that holds after the active branch, or the entry's own text. */
    public String shownText(Manuscript manuscript, LorebookEntry entry) throws Exception {
        return Versions.effectiveText(load(manuscript).find(entry.getUuid()), MainText.of(entry), branch(manuscript));
    }

    /** A new version of the entry after the part ({@code null}: from the start of the book). */
    public void addVersion(Manuscript manuscript, String entryUuid, String text, String partUuid) throws Exception {
        change(manuscript, layer -> {
            EntryLayer entry = layer.find(entryUuid);
            return entry == null ? null : List.of(Versions.add(entry, text, partUuid, VersionSource.EDIT, null, System.currentTimeMillis()));
        });
    }

    public void changeVersion(Manuscript manuscript, String entryUuid, String versionId, String text) throws Exception {
        change(manuscript, layer -> {
            EntryLayer entry = layer.find(entryUuid);
            LoreVersion version = entry == null ? null : entry.find(versionId);
            LayerLogEntry logged = version == null ? null : Versions.change(entry, version, text, System.currentTimeMillis());
            return logged == null ? null : List.of(logged);
        });
    }

    public void deleteVersion(Manuscript manuscript, String entryUuid, String versionId) throws Exception {
        change(manuscript, layer -> {
            EntryLayer entry = layer.find(entryUuid);
            LoreVersion version = entry == null ? null : entry.find(versionId);
            return version == null ? null : List.of(Versions.delete(entry, version, System.currentTimeMillis()));
        });
    }

    /**
     * Writes the text of a version into the lore entry (its history keeps the text before, when the Lorebook VCS is loaded); the
     * book keeps no versions of the entry after that. The log can take it back while the entry still has that text.
     *
     * @return false when the entry is gone
     */
    public boolean bake(Manuscript manuscript, String entryUuid, String versionId) throws Exception {
        boolean[] baked = {false};
        change(manuscript, layer -> {
            EntryLayer entry = layer.find(entryUuid);
            LoreVersion version = entry == null ? null : entry.find(versionId);
            LorebookEntry stored = version == null ? null : lorebookEntryService.findForUser(entryUuid);
            if (stored == null) {
                return null;
            }
            String before = MainText.of(stored);
            writeEntry(manuscript, stored, version.getText());
            LayerLogEntry logged = Versions.baked(entry, before, version.getText(), System.currentTimeMillis());
            layer.getEntries().remove(entry);
            baked[0] = true;
            return List.of(logged);
        });
        return baked[0];
    }

    /** Writes the entry's own text, through the history of the Lorebook VCS when it is loaded. */
    private void writeEntry(Manuscript manuscript, LorebookEntry entry, String text) throws Exception {
        Lorebook lorebook = lorebookOf(manuscript, entry.getUuid());
        if (vcs != null && lorebook != null) {
            vcs.before(lorebook, entry);
        }
        MainText.set(entry, text);
        lorebookEntryService.save(entry);
        if (vcs != null && lorebook != null) {
            vcs.after(lorebook, entry);
        }
    }

    /** The revert of the log, with the entries' own text for a bake. */
    private LayerUndo undo(Manuscript manuscript, LoreLayer layer) {
        return new LayerUndo(layer, new LayerUndo.Base() {
            @Override
            public String text(String entryUuid) {
                try {
                    LorebookEntry entry = lorebookEntryService.findForUser(entryUuid);
                    return entry == null ? null : MainText.of(entry);
                } catch (Exception e) {
                    return null;
                }
            }

            @Override
            public void write(String entryUuid, String text) {
                try {
                    LorebookEntry entry = lorebookEntryService.findForUser(entryUuid);
                    if (entry != null) {
                        writeEntry(manuscript, entry, text);
                    }
                } catch (Exception e) {
                    throw new IllegalStateException(e);
                }
            }
        });
    }

    /** Whether the entry of the log can still be taken back. */
    public boolean canRevert(Manuscript manuscript, LoreLayer layer, LayerLogEntry entry) {
        return TrackerChangeLog.canRevert(entry, undo(manuscript, layer));
    }

    public TrackerChangeLog.Outcome revert(Manuscript manuscript, String logId) throws Exception {
        TrackerChangeLog.Outcome[] outcome = {TrackerChangeLog.Outcome.UNKNOWN};
        change(manuscript, layer -> {
            outcome[0] = TrackerChangeLog.revert(layer.getChangeLog(), logId, undo(manuscript, layer));
            return outcome[0] == TrackerChangeLog.Outcome.REVERTED ? List.of() : null;
        });
        return outcome[0];
    }

    // --- the model and the checkpoints ---

    /** Stores the model and the protocol of the book's readings ({@code null}: the book's own). */
    public void setModel(Manuscript manuscript, String aiUuid, String protocolUuid) throws Exception {
        change(manuscript, layer -> {
            layer.setAiUuid(aiUuid);
            layer.setProtocolUuid(protocolUuid);
            return List.of();
        });
    }

    private CheckpointFiles files(Manuscript manuscript) throws Exception {
        Manuscript stored = manuscript.getId() != null ? manuscript : manuscriptService.find(manuscript);
        return new ResourceCheckpointFiles(resourceService, stored != null ? stored : manuscript);
    }

    /** The checkpoints of the book whose part is on the active branch, newest first. */
    public List<TrackerCheckpoints.Placed> checkpoints(Manuscript manuscript, List<Part> branch) throws Exception {
        return TrackerCheckpoints.onBranch(checkpoints.list(files(manuscript)), branch);
    }

    /**
     * Returns the versions to a checkpoint (the state before a reading of the model); the model and the protocol stay. The state it
     * replaces is kept as a checkpoint too, so the return can be undone.
     */
    public TrackerCheckpoints.Restore restoreCheckpoint(Manuscript manuscript, String checkpointId) throws Exception {
        TrackerCheckpoints.Restore outcome;
        synchronized (lockOf(manuscript)) {
            List<Part> branch = parts(manuscript);
            LoreLayer current = load(manuscript);
            outcome = checkpoints.restore(files(manuscript), checkpointId, branch, toJson(current), current.getCheckedUntil(), json -> {
                LoreLayer restored = fromJson(json);
                restored.setAiUuid(current.getAiUuid());
                restored.setProtocolUuid(current.getProtocolUuid());
                save(manuscript, restored);
            });
        }
        if (outcome == TrackerCheckpoints.Restore.RESTORED) {
            changed(manuscript);
        }
        return outcome;
    }

    /** A reading of the story ready to be sent: the model, the messages and what they hold. */
    public record Reading(ModelSelection model, String system, String user, List<UpdatePrompt.Entry> entries,
                          List<UpdatePrompt.Part> parts, String lastPart, int remainingParts) {
    }

    /** A new text of an entry the model proposes. */
    public record Proposal(String entryUuid, String lorebookUuid, String name, String before, String after, String partUuid,
                           int partNumber, String reason) {
    }

    /**
     * What the next reading sends: the parts after the last one read (as many as the model's context takes) and the entries their
     * generations used, as they hold before the first of them.
     *
     * @return {@code null} when there is no part left to read
     * @throws IllegalStateException when the book has no model
     */
    public Reading prepare(Manuscript manuscript) throws Exception {
        LoreLayer layer = load(manuscript);
        ModelSelection model = new TrackerModels().resolve(manuscript, layer.getAiUuid(), layer.getProtocolUuid());
        if (model == null) {
            throw new IllegalStateException("no model");
        }
        List<Part> branch = parts(manuscript);
        int start = 0;
        if (layer.getCheckedUntil() != null) {
            for (int i = 0; i < branch.size(); i++) {
                if (branch.get(i).uuid().equals(layer.getCheckedUntil())) {
                    start = i + 1;
                    break;
                }
            }
        }
        if (start >= branch.size()) {
            return null;
        }
        List<String> before = branch.subList(0, start).stream().map(Part::uuid).toList();
        String instructions = StringUtils.defaultIfBlank(manuscriptService.resolveExtension(manuscript, PROMPT).value(), UpdatePrompt.DEFAULT_SYSTEM);
        String system = UpdatePrompt.system(instructions);
        long budget = (long) (TrackerModels.promptBudget(model.ai()) * REQUEST_SHARE);
        ContentRating limit = contentGate.limitOf(model.ai());
        Manuscript current = manuscriptService.find(manuscript);
        Lorebook root = current == null || current.getLorebook() == null ? null : lorebookService.find(current.getLorebook());
        java.util.Set<Long> hidden = root == null ? java.util.Set.of() : contentGate.hidden(root, limit);

        Map<String, UpdatePrompt.Entry> entries = new LinkedHashMap<>();
        List<UpdatePrompt.Part> parts = new ArrayList<>();
        long chars = system.length();
        int end = start;
        for (int i = start; i < branch.size(); i++) {
            Part part = branch.get(i);
            Map<String, UpdatePrompt.Entry> added = new LinkedHashMap<>();
            ChatMessage message = chatMessageService.findForUser(part.uuid());
            PartLoreUsage usage = message == null ? null : loreUsageService.forPart(message);
            if (usage != null) {
                for (PartLoreUsage.Used used : usage.entries()) {
                    if (!entries.containsKey(used.entry()) && !added.containsKey(used.entry())) {
                        LorebookEntry entry = lorebookEntryService.findForUser(used.entry());
                        // only an entry whose main section the model may get (its content rating limit and the lorebooks)
                        if (entry != null && mayRead(entry, limit, hidden)) {
                            String text = Versions.effectiveText(layer.find(entry.getUuid()), MainText.of(entry), before);
                            added.put(entry.getUuid(), new UpdatePrompt.Entry(null, entry.getUuid(), entry.getName(), text));
                        }
                    }
                }
            }
            long more = StringUtils.length(part.text()) + added.values().stream().mapToLong(e -> StringUtils.length(e.text()) + 40).sum();
            // about four characters a token; the first part goes in whatever its size
            if (!parts.isEmpty() && (chars + more) / 4 > budget) {
                break;
            }
            chars += more;
            entries.putAll(added);
            parts.add(new UpdatePrompt.Part(i + 1, part.uuid(), part.text()));
            end = i + 1;
        }
        List<UpdatePrompt.Entry> numbered = UpdatePrompt.number(new ArrayList<>(entries.values()));
        return new Reading(model, system, UpdatePrompt.user(numbered, parts), numbered, parts, parts.getLast().uuid(), branch.size() - end);
    }

    /** Sends the reading and reads the proposals out of the answer; blocks, an interrupt cancels the request. */
    public List<Proposal> ask(Manuscript manuscript, Reading reading, Live live) throws Exception {
        if (reading.entries().isEmpty()) {
            return List.of();
        }
        ModelCall.Read<UpdateAnswer> read = new ModelCall().askAndRead(reading.model(), manuscript, SOURCE, reading.system(),
                reading.user(), live, null, answered -> StructuredOutputs.parse(answered.text(), UpdateAnswer.class));
        return proposals(reading, read.value(), load(manuscript));
    }

    /** The proposals of the answer: known entries with a text that differs, each on a part of the reading. */
    static List<Proposal> proposals(Reading reading, UpdateAnswer answer, LoreLayer layer) {
        List<Proposal> proposals = new ArrayList<>();
        if (answer == null || answer.updates() == null) {
            return proposals;
        }
        Map<String, UpdatePrompt.Entry> byId = new LinkedHashMap<>();
        reading.entries().forEach(entry -> byId.put(entry.id(), entry));
        for (UpdateAnswer.Update update : answer.updates()) {
            UpdatePrompt.Entry entry = update == null ? null : byId.get(StringUtils.strip(update.entry(), "[] "));
            String text = update == null ? null : UpdatePrompt.clean(update.text());
            if (entry == null || StringUtils.isBlank(text) || text.equals(StringUtils.strip(entry.text()))) {
                continue;
            }
            UpdatePrompt.Part part = reading.parts().stream().filter(p -> p.number() == update.part()).findFirst()
                    .orElse(reading.parts().getLast());
            EntryLayer layerEntry = layer.find(entry.uuid());
            proposals.add(new Proposal(entry.uuid(), layerEntry == null ? null : layerEntry.getLorebookUuid(), entry.name(), entry.text(),
                    text, part.uuid(), part.number(), update.reason()));
        }
        return proposals;
    }

    /**
     * Stores the accepted proposals as versions (after a checkpoint of the state before) and moves the reading on past its parts.
     *
     * @param accepted the proposals the user kept, with their texts as edited
     */
    public void apply(Manuscript manuscript, Reading reading, List<Proposal> accepted) throws Exception {
        synchronized (lockOf(manuscript)) {
            LoreLayer layer = load(manuscript);
            JsonElement before = toJson(layer);
            String cursor = layer.getCheckedUntil();
            long now = System.currentTimeMillis();
            List<LayerLogEntry> logged = new ArrayList<>();
            for (Proposal proposal : accepted) {
                Lorebook lorebook = proposal.lorebookUuid() == null ? lorebookOf(manuscript, proposal.entryUuid()) : null;
                String lorebookUuid = proposal.lorebookUuid() != null ? proposal.lorebookUuid() : lorebook == null ? null : lorebook.getUuid();
                EntryLayer layerEntry = layer.findOrAdd(proposal.entryUuid(), lorebookUuid, proposal.name());
                logged.add(Versions.add(layerEntry, proposal.after(), proposal.partUuid(), VersionSource.MODEL, proposal.reason(), now));
            }
            layer.setCheckedUntil(reading.lastPart());
            TrackerChangeLog.add(layer.getChangeLog(), logged);
            save(manuscript, layer);
            try {
                checkpoints.take(files(manuscript), before, cursor, Checkpoint.Kind.RUN, accepted.size(), 0, true);
            } catch (Exception e) {
                // the book is gone or not stored; there is nothing to return to then
            }
        }
        changed(manuscript);
    }

    /** The reading starts again at the beginning of the branch. */
    public void readFromStart(Manuscript manuscript) throws Exception {
        change(manuscript, layer -> {
            layer.setCheckedUntil(null);
            return List.of();
        });
    }

    /** The entries of the book's lorebook and its subbooks, by lorebook, for choosing an entry to keep versions of. */
    /** Whether a model with the limit may read the main section of the entry: not in a hidden lorebook, the entry and the section allowed. */
    private static boolean mayRead(LorebookEntry entry, ContentRating limit, java.util.Set<Long> hiddenLorebooks) {
        if (limit == null) {
            return true;
        }
        if (entry.getLorebook() != null && hiddenLorebooks.contains(entry.getLorebook().getId())) {
            return false;
        }
        LoreSection main = MainText.section(entry);
        return entry.visibleAt(limit) && (main == null || limit.allows(entry.ratingOf(main)));
    }

    public Map<Lorebook, List<LorebookEntry>> bookEntries(Manuscript manuscript) throws Exception {
        Manuscript current = manuscriptService.find(manuscript);
        Lorebook root = (current != null ? current : manuscript).getLorebook();
        Map<Lorebook, List<LorebookEntry>> entries = new LinkedHashMap<>();
        if (root != null) {
            for (Lorebook lorebook : lorebookService.getLorebookTree(root)) {
                entries.put(lorebook, lorebookEntryService.getEntriesForLorebook(lorebook));
            }
        }
        return entries;
    }

    /**
     * The lorebook of the book (its lorebook or a sub lorebook) that holds the entry, {@code null} when none does. Found among
     * the book's lorebooks, not through the entry: its lorebook is a lazy reference that can't be read outside the service.
     */
    public Lorebook lorebookOf(Manuscript manuscript, String entryUuid) throws Exception {
        for (Map.Entry<Lorebook, List<LorebookEntry>> lorebook : bookEntries(manuscript).entrySet()) {
            for (LorebookEntry entry : lorebook.getValue()) {
                if (entry.getUuid().equals(entryUuid)) {
                    return lorebook.getKey();
                }
            }
        }
        return null;
    }

    /** The entry as it is stored now, {@code null} when it is gone. */
    public LorebookEntry entry(String entryUuid) throws Exception {
        return lorebookEntryService.findForUser(entryUuid);
    }
}
