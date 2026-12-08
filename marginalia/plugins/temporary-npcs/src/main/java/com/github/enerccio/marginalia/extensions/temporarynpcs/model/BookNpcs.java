package com.github.enerccio.marginalia.extensions.temporarynpcs.model;

import java.util.LinkedHashSet;
import java.util.Set;

/**
 * What a book keeps under {@link NpcRegistry#KEY} in its attributes: its own NPCs, which NPCs of every level the next turns take
 * and where they go into the prompt.
 */
public class BookNpcs extends NpcRegistry {

    /** The ids of the NPCs (of any level) that go into the prompt of the book's turns. */
    private Set<String> included = new LinkedHashSet<>();
    private Insertion insertion = Insertion.LORE_BLOCK;

    public Set<String> getIncluded() {
        if (included == null) {
            included = new LinkedHashSet<>();
        }
        return included;
    }

    public void setIncluded(Set<String> included) {
        this.included = included;
    }

    public Insertion getInsertion() {
        return insertion == null ? Insertion.LORE_BLOCK : insertion;
    }

    public void setInsertion(Insertion insertion) {
        this.insertion = insertion;
    }
}
