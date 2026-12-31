package com.github.enerccio.marginalia.extensions.mangagenerator.comic.model;

import java.util.UUID;

/** A character of the drawn pages, kept with the book: the same description and the same sheet go into every panel. */
public class ComicCharacter {

    public String id = UUID.randomUUID().toString();
    /** As the scripts write it. */
    public String name = "";
    /** How the character always looks, in English for the image model; put into every prompt word for word. */
    public String look = "";
    /** The image resource of the character sheet, null when there is none. */
    public String sheet;

    public boolean isUsable() {
        return !name.isBlank();
    }

    /** The text has the name or a word of it: a script calls "Ann Smith" often "Ann". */
    public boolean isIn(String text) {
        String words = " " + text.toLowerCase().replaceAll("[^\\p{L}\\p{N}]+", " ") + " ";
        return text.toLowerCase().contains(name.strip().toLowerCase()) || java.util.Arrays.stream(name.toLowerCase().split("[^\\p{L}\\p{N}]+"))
                .anyMatch(word -> word.length() > 2 && words.contains(" " + word + " "));
    }
}
