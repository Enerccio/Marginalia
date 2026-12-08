package com.github.enerccio.marginalia.extensions.temporarynpcs.model;

/**
 * Where the checked NPCs go into the prompt, like the insertion of a lore entry. The template value {@code {{temporary-npcs}}}
 * has them whatever is chosen.
 */
public enum Insertion {
    /** With the activated lore entries (the background lore of the prompt template). */
    LORE_BLOCK,
    /** In front of the instructions of the turn, like a lore entry inserted before the user prompt. */
    BEFORE_USER_PROMPT,
    /** Only where a template has {@code {{temporary-npcs}}}. */
    TEMPLATE_ONLY
}
