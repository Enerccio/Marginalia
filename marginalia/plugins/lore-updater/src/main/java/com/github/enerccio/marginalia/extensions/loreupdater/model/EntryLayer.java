package com.github.enerccio.marginalia.extensions.loreupdater.model;

import java.util.ArrayList;
import java.util.List;

/**
 * The versions a book keeps of one lore entry. The entry itself (the base) is not changed: the turns use the version that holds at
 * their place in the story, or the entry's own text where none does.
 */
public class EntryLayer {

    private String entryUuid;
    private String lorebookUuid;
    /** The name of the entry when it was last seen, for an entry that is gone. */
    private String name;
    /** In the order they were made. */
    private List<LoreVersion> versions = new ArrayList<>();

    public EntryLayer() {
    }

    public EntryLayer(String entryUuid, String lorebookUuid, String name) {
        this.entryUuid = entryUuid;
        this.lorebookUuid = lorebookUuid;
        this.name = name;
    }

    public LoreVersion find(String versionId) {
        for (LoreVersion version : versions) {
            if (version.getId().equals(versionId)) {
                return version;
            }
        }
        return null;
    }

    public String getEntryUuid() {
        return entryUuid;
    }

    public String getLorebookUuid() {
        return lorebookUuid;
    }

    public void setLorebookUuid(String lorebookUuid) {
        this.lorebookUuid = lorebookUuid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<LoreVersion> getVersions() {
        if (versions == null) {
            versions = new ArrayList<>();
        }
        return versions;
    }
}
