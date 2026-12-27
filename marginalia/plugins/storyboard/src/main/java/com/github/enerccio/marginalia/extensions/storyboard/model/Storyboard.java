package com.github.enerccio.marginalia.extensions.storyboard.model;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/** Everything the plugin keeps with a book. */
public class Storyboard {

    public int version = 1;
    public ProfileKind profile = ProfileKind.GENERAL;
    public List<Scene> scenes = new ArrayList<>();
    public List<CastEntry> cast = new ArrayList<>();
    /** The keys of the files of the linked folder that were taken in. */
    public Set<String> taken = new LinkedHashSet<>();

    public Scene scene(String id) {
        return scenes.stream().filter(scene -> scene.id.equals(id)).findFirst().orElse(null);
    }

    public CastEntry castEntry(String id) {
        return cast.stream().filter(entry -> entry.id.equals(id)).findFirst().orElse(null);
    }
}
