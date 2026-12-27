package com.github.enerccio.marginalia.extensions.storyboard.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/** A scene: the parts of the story it shows, its script and its clips. */
public class Scene {

    public String id = UUID.randomUUID().toString();
    public String title = "";
    /** What the author wants to see, in their own words. */
    public String description = "";
    public List<PartLink> parts = new ArrayList<>();
    public int contextBefore = 1;
    public int contextAfter;
    public String script = "";
    public List<Clip> clips = new ArrayList<>();
    /** The clips as they were before the last change of the model or the last removal; taking it back swaps the two. Null: nothing to take back. */
    public List<Clip> undo;
}
