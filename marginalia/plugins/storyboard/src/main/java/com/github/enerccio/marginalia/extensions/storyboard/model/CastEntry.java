package com.github.enerccio.marginalia.extensions.storyboard.model;

import java.util.UUID;

/** A character or a place with the look every prompt gives it, so that it looks the same in every clip. */
public class CastEntry {

    public String id = UUID.randomUUID().toString();
    public String name = "";
    public CastKind kind = CastKind.CHARACTER;
    /** The full description, put where a prompt first names the entry. */
    public String look = "";
    /** A few words for the later mentions ("the woman in the red coat"). */
    public String label = "";
    /** The uuid of the image, null when there is none. */
    public String image;
}
