package com.github.enerccio.marginalia.extensions.temporarynpcs.model;

import java.util.ArrayList;
import java.util.List;

/**
 * The temporary NPCs of one level: the user settings and every folder keep one under {@link #KEY} in their attributes, the book
 * keeps them in its {@link BookNpcs}.
 */
public class NpcRegistry {

    public static final String KEY = "com.github.enerccio.marginalia.extensions.temporarynpcs";

    private List<TemporaryNpc> npcs = new ArrayList<>();

    public List<TemporaryNpc> getNpcs() {
        if (npcs == null) {
            npcs = new ArrayList<>();
        }
        return npcs;
    }

    public void setNpcs(List<TemporaryNpc> npcs) {
        this.npcs = npcs;
    }
}
