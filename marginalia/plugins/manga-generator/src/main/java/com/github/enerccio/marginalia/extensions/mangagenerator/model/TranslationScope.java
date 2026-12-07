package com.github.enerccio.marginalia.extensions.mangagenerator.model;

/**
 * Which texts of a script the translation pass translates; the rest stays as the script has it.
 */
public enum TranslationScope {
    /** The lines the characters speak aloud. */
    DIALOGUE,
    /** Every text a reader sees on the page: speech, thoughts, captions, signs and sound effects. */
    LETTERING,
    /** The whole script, also the titles, the layout and camera notes and the descriptions. */
    EVERYTHING
}
