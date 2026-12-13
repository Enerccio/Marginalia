package com.github.enerccio.marginalia.extensions.loreupdater.model;

import com.github.enerccio.marginalia.extensions.storytracker.log.LogEntry;

import java.util.ArrayList;
import java.util.List;

/**
 * A change of the versions of an entry, kept so that it can be taken back. The entry of the log names the lore entry (as the
 * "character"), the version (as the "item"), its text, its part and the reason.
 */
public class LayerLogEntry extends LogEntry {

    public enum Action {
        /** A version was made. */
        ADDED,
        /** The text of a version changed. */
        CHANGED,
        /** A version was deleted. */
        DELETED,
        /** A version was written into the lore entry and the versions of the entry were removed. */
        BAKED
    }

    private Action action;
    /** CHANGED: the text before; BAKED: the text of the lore entry before. */
    private String previousText;
    /** DELETED: the version; BAKED: the versions that were removed. */
    private List<LoreVersion> versions = new ArrayList<>();

    public LayerLogEntry() {
    }

    public LayerLogEntry(Action action, long time, EntryLayer entry, LoreVersion version, String text, String previousText) {
        super(time, entry.getEntryUuid(), entry.getName(), version == null ? null : version.getId(), text,
                version == null ? null : version.getPartUuid(), version == null ? null : version.getReason());
        this.action = action;
        this.previousText = previousText;
    }

    public Action getAction() {
        return action;
    }

    public String getPreviousText() {
        return previousText;
    }

    public List<LoreVersion> getVersions() {
        if (versions == null) {
            versions = new ArrayList<>();
        }
        return versions;
    }
}
