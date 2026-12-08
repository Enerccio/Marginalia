package com.github.enerccio.marginalia.extensions.temporarynpcs.model;

/**
 * An NPC as a book sees it.
 *
 * @param npc      the NPC
 * @param target   the level that keeps it
 * @param label    the name of the folder for {@link Level#FOLDER}, null otherwise
 * @param included whether the book's turns take it
 */
public record EffectiveNpc(TemporaryNpc npc, Target target, String label, boolean included) {
}
