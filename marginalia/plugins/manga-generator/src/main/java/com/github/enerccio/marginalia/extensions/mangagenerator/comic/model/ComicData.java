package com.github.enerccio.marginalia.extensions.mangagenerator.comic.model;

import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.Monochrome;
import com.github.enerccio.marginalia.extensions.mangagenerator.model.MangaSettings;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Stream;

/** The drawn pages of a book, in its attributes under a key of their own: the scripts are saved by another window. */
public class ComicData {

    public static final String KEY = MangaSettings.KEY + ".comic";

    public List<ComicCharacter> characters = new ArrayList<>();
    public List<ComicPlace> places = new ArrayList<>();
    public List<ComicPage> pages = new ArrayList<>();
    /** The drawing style of the book, put behind every prompt; null for the user's. */
    public String style;
    /** The id of the {@link ComicProfile} the book is drawn with, null for the default. */
    public String profile;
    /** The first panel of a row is on the right. */
    public boolean rightToLeft;
    /** The settings of the last conversion to monochrome, null before the first. */
    public Monochrome monochrome;

    public List<ComicPage> pagesOf(String manga) {
        return pages.stream().filter(page -> Objects.equals(page.manga, manga)).toList();
    }

    public ComicPage page(String id) {
        return pages.stream().filter(page -> page.id.equals(id)).findFirst().orElse(null);
    }

    public ComicPanel panel(String id) {
        return pages.stream().flatMap(page -> page.panels.stream()).filter(panel -> panel.id.equals(id)).findFirst().orElse(null);
    }

    /** The character of that name; a part of a name ("Ann" for "Ann Smith") is enough when only one character has it. */
    public ComicCharacter character(String name) {
        if (name == null || name.isBlank()) {
            return null;
        }
        String wanted = name.strip();
        for (ComicCharacter character : characters) {
            if (character.isUsable() && character.name.strip().equalsIgnoreCase(wanted)) {
                return character;
            }
        }
        List<ComicCharacter> similar = characters.stream().filter(character -> character.isUsable()
                && (" " + character.name.strip().toLowerCase() + " ").contains(" " + wanted.toLowerCase() + " ")).toList();
        return similar.size() == 1 ? similar.getFirst() : null;
    }

    /** Moves the character up (-1) or down (1). */
    public void moveCharacter(String id, int by) {
        int from = characters.indexOf(characters.stream().filter(character -> character.id.equals(id)).findFirst().orElse(null));
        int to = from + by;
        if (from >= 0 && to >= 0 && to < characters.size()) {
            characters.add(to, characters.remove(from));
        }
    }

    /**
     * Moves an outfit of the character, see {@link ComicCharacter#move}. A panel that names no outfit shows the usual one; when another one
     * becomes the usual one, the panels that are there keep what is worn in them.
     */
    public void moveOutfit(String characterId, String outfitId, int by, String name) {
        characters.stream().filter(character -> character.id.equals(characterId)).forEach(character -> {
            ComicOutfit usual = character.usual();
            if (character.move(outfitId, by, name) && character.usual() != usual) {
                pages.stream().flatMap(page -> page.panels.stream()).forEach(panel -> panel.outfits.putIfAbsent(characterId, usual.id));
            }
        });
    }

    public ComicPlace place(String name) {
        return name == null || name.isBlank() ? null : places.stream().filter(place -> place.name.equalsIgnoreCase(name.strip())).findFirst().orElse(null);
    }

    /** The uuids of the pictures the pages and the sheets name, and of the files of the logs. */
    public Set<String> pictures() {
        Set<String> pictures = new HashSet<>();
        characters.forEach(character -> character.outfits.forEach(outfit -> {
            pictures.add(outfit.sheet);
            pictures.add(outfit.back);
            pictures.add(outfit.sheetState.previous);
            pictures.add(outfit.backState.previous);
            pictures.add(outfit.reference);
            Stream.of(outfit.sheetLog, outfit.backLog).flatMap(List::stream).flatMap(LogEntry::resources).forEach(pictures::add);
        }));
        pages.stream().flatMap(page -> page.panels.stream()).flatMap(panel -> Stream.of(panel.picture, panel.previous, panel.best == null ? null : panel.best.picture, panel.mask).filter(Objects::nonNull))
                .forEach(pictures::add);
        pages.stream().flatMap(page -> Stream.concat(Stream.of(page.log), page.panels.stream().map(panel -> panel.log))).flatMap(List::stream).flatMap(LogEntry::resources)
                .forEach(pictures::add);
        pictures.remove(null);
        return pictures;
    }
}
