package com.github.enerccio.marginalia.extensions.mangagenerator.comic.model;

import java.util.UUID;

/** What a character wears in a part of the story, with a sheet of its own. Also a haircut or an injury that lasts. */
public class ComicOutfit {

    /** The first outfit of a character for the models, when it has no name. */
    public static final String USUAL = "usual";

    public String id = UUID.randomUUID().toString();
    /** The model of the planning chooses by it; blank for the usual one. */
    public String name = "";
    /** The clothes with their colours, in English for the image model. */
    public String clothes = "";
    /** The image resource of the character sheet in this outfit, null when there is none. */
    public String sheet;

    public String modelName() {
        return name.isBlank() ? USUAL : name.strip();
    }
}
