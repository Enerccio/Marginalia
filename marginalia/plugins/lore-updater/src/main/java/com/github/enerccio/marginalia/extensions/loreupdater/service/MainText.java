package com.github.enerccio.marginalia.extensions.loreupdater.service;

import com.github.enerccio.marginalia.domain.model.LoreSection;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;

/**
 * The text the versions of a book follow: the main section of the entry, its first one (the whole content of an entry
 * without sections). The other sections of an entry stay as they are; a version never touches them.
 */
public final class MainText {

    private MainText() {
    }

    /** The main section, null when the entry has no content. */
    public static LoreSection section(LorebookEntry entry) {
        return entry.getSections().isEmpty() ? null : entry.getSections().getFirst();
    }

    /** The text of the main section, empty when there is none. */
    public static String of(LorebookEntry entry) {
        LoreSection section = section(entry);
        return section == null ? "" : section.getContent();
    }

    /** Sets the text of the main section (the content, when the entry has none). */
    public static void set(LorebookEntry entry, String text) {
        LoreSection section = section(entry);
        if (section == null) {
            entry.setPayload(text);
        } else {
            section.setContent(text);
        }
    }
}
