package com.github.enerccio.marginalia.extensions.mangagenerator.comic.model;

import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ComicPrompts;
import com.google.gson.Gson;

import java.util.List;
import java.util.UUID;

/**
 * A way to draw, such as black and white manga, kept with the settings of the user; a book names the one it is drawn with. What a profile does not have
 * (null) is the one of {@link ComicSettings}, the default.
 */
public class ComicProfile {

    public static final String BLACK_AND_WHITE = "black-and-white";
    public static final String WESTERN_COMIC = "western-comic";

    public String id = UUID.randomUUID().toString();
    /** Blank for a built-in one that was not renamed. */
    public String name = "";

    public String style;
    public String castPrompt;
    public String sheetPrompt;
    public String planPrompt;
    public String checkPrompt;
    public String sheetCheckPrompt;

    /** Empty for no LoRA, null for the one of the default; the strength belongs to it. */
    public String sheetLora;
    public double sheetLoraStrength = 1;
    public String panelLora;
    public double panelLoraStrength = 1;

    /** The profiles of a user who has not changed them. */
    public static List<ComicProfile> builtIn() {
        ComicProfile ink = new ComicProfile();
        ink.id = BLACK_AND_WHITE;
        ink.style = ComicPrompts.STYLE_BLACK_AND_WHITE;
        ink.sheetPrompt = ComicPrompts.SHEET_BLACK_AND_WHITE;
        ink.checkPrompt = ComicPrompts.CHECK_BLACK_AND_WHITE;
        ComicProfile comic = new ComicProfile();
        comic.id = WESTERN_COMIC;
        comic.style = ComicPrompts.STYLE_WESTERN_COMIC;
        comic.sheetPrompt = ComicPrompts.SHEET_WESTERN_COMIC;
        return List.of(ink, comic);
    }

    public ComicProfile duplicate(String name) {
        Gson gson = new Gson();
        ComicProfile copy = gson.fromJson(gson.toJson(this), ComicProfile.class);
        copy.id = UUID.randomUUID().toString();
        copy.name = name;
        return copy;
    }
}
