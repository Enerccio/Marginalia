package com.github.enerccio.marginalia.domain.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.StringJoiner;

/**
 * The sections of a lorebook entry, in their order. A list of its own type only so that the full text search gets the
 * names and the texts of all of them ({@link #toString()}).
 */
public class LoreSections extends ArrayList<LoreSection> {

    public LoreSections() {
    }

    public LoreSections(Collection<? extends LoreSection> sections) {
        super(sections);
    }

    /** A deep copy. */
    public LoreSections copy() {
        LoreSections copy = new LoreSections();
        forEach(section -> copy.add(section.copy()));
        return copy;
    }

    /** The section with the name (case insensitive), null when there is none. */
    public LoreSection named(String name) {
        if (name == null) {
            return null;
        }
        for (LoreSection section : this) {
            if (section.getName().equalsIgnoreCase(name.strip())) {
                return section;
            }
        }
        return null;
    }

    /** A name for a new section that no section has yet: {@code base}, else {@code base 2}, {@code base 3}... */
    public String freeName(String base) {
        String name = base == null || base.isBlank() ? LoreSection.UNNAMED : base.strip();
        if (named(name) == null) {
            return name;
        }
        for (int i = 2; ; i++) {
            if (named(name + " " + i) == null) {
                return name + " " + i;
            }
        }
    }

    @Override
    public String toString() {
        StringJoiner text = new StringJoiner("\n");
        for (LoreSection section : this) {
            // the default name would make every entry a hit
            text.add(LoreSection.UNNAMED.equals(section.getName()) ? section.getContent() : section.toString());
        }
        return text.toString();
    }
}
