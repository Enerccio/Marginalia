package com.github.enerccio.marginalia.extensions.storyboard.service;

/** What the model does with one clip. */
public enum ClipTask {
    /** Writes the clip again, by the instruction of the author. */
    REWRITE,
    /** Writes only the prompt again, from the fields of the clip. */
    PROMPT,
    /** Two clips of one. */
    SPLIT,
    /** One clip of it and the next one. */
    MERGE,
    /** A new clip after it. */
    INSERT
}
