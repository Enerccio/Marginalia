package com.github.enerccio.marginalia.extensions.storyboard.model;

import java.util.UUID;

/** A finished video of a clip. The files are resources of the user, kept by their uuid; each may be null. */
public class Take {

    public String id = UUID.randomUUID().toString();
    /** The small copy that plays in the window. */
    public String preview;
    public String poster;
    /** The last frame in full size: a clip that continues this one can start with it. */
    public String lastFrame;
    /** The full video in a storage location. */
    public String full;
    /** The file as it came: its name, size and SHA-256, to find it again wherever it is kept. */
    public String fileName = "";
    public long size;
    public String hash;
    /** The hash of the prompt the video was made from (the one of the clip when the video came in). */
    public String promptHash;
    public long created;
}
