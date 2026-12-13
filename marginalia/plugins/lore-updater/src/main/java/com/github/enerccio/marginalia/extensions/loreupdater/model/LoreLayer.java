package com.github.enerccio.marginalia.extensions.loreupdater.model;

import java.util.ArrayList;
import java.util.List;

/**
 * What the Lore Updater keeps in a book (its attributes, under {@link #KEY}): the versions of the lore entries the story changed,
 * the log of the changes with their revert, how far the model read the story and the model it uses.
 */
public class LoreLayer {

    public static final String KEY = "com.github.enerccio.marginalia.extensions.loreupdater";

    private List<EntryLayer> entries = new ArrayList<>();
    /** Oldest first, see {@code TrackerChangeLog}. */
    private List<LayerLogEntry> changeLog = new ArrayList<>();
    /** The last part the model read, {@code null} before the first reading. */
    private String checkedUntil;
    private String aiUuid;
    private String protocolUuid;

    public EntryLayer find(String entryUuid) {
        for (EntryLayer entry : getEntries()) {
            if (entry.getEntryUuid().equals(entryUuid)) {
                return entry;
            }
        }
        return null;
    }

    public EntryLayer findOrAdd(String entryUuid, String lorebookUuid, String name) {
        EntryLayer found = find(entryUuid);
        if (found == null) {
            found = new EntryLayer(entryUuid, lorebookUuid, name);
            getEntries().add(found);
        } else if (name != null) {
            found.setName(name);
        }
        return found;
    }

    public List<EntryLayer> getEntries() {
        if (entries == null) {
            entries = new ArrayList<>();
        }
        return entries;
    }

    public List<LayerLogEntry> getChangeLog() {
        if (changeLog == null) {
            changeLog = new ArrayList<>();
        }
        return changeLog;
    }

    public String getCheckedUntil() {
        return checkedUntil;
    }

    public void setCheckedUntil(String checkedUntil) {
        this.checkedUntil = checkedUntil;
    }

    public String getAiUuid() {
        return aiUuid;
    }

    public void setAiUuid(String aiUuid) {
        this.aiUuid = aiUuid;
    }

    public String getProtocolUuid() {
        return protocolUuid;
    }

    public void setProtocolUuid(String protocolUuid) {
        this.protocolUuid = protocolUuid;
    }
}
