package com.github.enerccio.marginalia.extensions.mangagenerator.comic.model;

/** What has to be done next with a panel. */
public enum PanelWork {
    /** Draw it from its prompt. */
    DRAW,
    /** Correct its picture, see {@link ComicPanel#change}. */
    CHANGE,
    /** Let the model compare the picture with the order. */
    CHECK,
    NOTHING
}
