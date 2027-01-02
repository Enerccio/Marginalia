package com.github.enerccio.marginalia.extensions.mangagenerator.comic.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.IntStream;

/** A character of the drawn pages, kept with the book: the same description and the sheet of the outfit go into every panel. */
public class ComicCharacter {

    public String id = UUID.randomUUID().toString();
    /** As the scripts write it. */
    public String name = "";
    /** How the character looks in every outfit, in English for the image model; put into every prompt word for word. */
    public String look = "";
    /** At least one; the first is the usual one. */
    public List<ComicOutfit> outfits = new ArrayList<>(List.of(new ComicOutfit()));

    public boolean isUsable() {
        return !name.isBlank();
    }

    public ComicOutfit usual() {
        if (outfits.isEmpty()) {
            outfits.add(new ComicOutfit());
        }
        return outfits.getFirst();
    }

    /**
     * Moves the outfit up (-1) or down (1). The first is the usual one: worn when nothing else is said, and the sheets of the others are
     * drawn after its sheet.
     *
     * @param name a name for the outfit that is the usual one no longer and has none (without one it is "usual" for the models), with a
     *             number behind it
     * @return whether it was moved
     */
    public boolean move(String outfitId, int by, String name) {
        int from = IntStream.range(0, outfits.size()).filter(i -> outfits.get(i).id.equals(outfitId)).findFirst().orElse(-1);
        int to = from + by;
        if (from < 0 || to < 0 || to >= outfits.size() || by == 0) {
            return false;
        }
        ComicOutfit usual = usual();
        outfits.add(to, outfits.remove(from));
        if (usual() != usual && usual.name.isBlank()) {
            int number = 2;
            while (outfit(name + " " + number) != null) {
                number++;
            }
            usual.name = name + " " + number;
        }
        return true;
    }

    /** The outfit of that name, or the only one whose name has these words; null when there is none. */
    public ComicOutfit outfit(String wanted) {
        if (wanted == null || wanted.isBlank()) {
            return null;
        }
        String name = wanted.strip().toLowerCase();
        ComicOutfit same = outfits.stream().filter(outfit -> outfit.modelName().toLowerCase().equals(name)).findFirst().orElse(null);
        if (same != null) {
            return same;
        }
        List<ComicOutfit> similar = outfits.stream().filter(outfit -> outfit.modelName().toLowerCase().contains(name) || name.contains(outfit.modelName().toLowerCase())).toList();
        return similar.size() == 1 ? similar.getFirst() : null;
    }

    /** A sheet that shows the face: the one of the usual outfit, else the first there is; null when there is none. */
    public String anySheet() {
        return outfits.stream().map(outfit -> outfit.sheet).filter(Objects::nonNull).findFirst().orElse(null);
    }

    /** The look with the clothes of the outfit, without a full stop. */
    public String lookIn(ComicOutfit outfit) {
        String always = look.strip().replaceAll("[.\\s]+$", "");
        String clothes = outfit.clothes.strip().replaceAll("[.\\s]+$", "");
        return always.isEmpty() || clothes.isEmpty() ? always + clothes : always + "; clothes: " + clothes;
    }

    /** The text has the name or a word of it: a script calls "Ann Smith" often "Ann". */
    public boolean isIn(String text) {
        String words = " " + text.toLowerCase().replaceAll("[^\\p{L}\\p{N}]+", " ") + " ";
        return text.toLowerCase().contains(name.strip().toLowerCase()) || java.util.Arrays.stream(name.toLowerCase().split("[^\\p{L}\\p{N}]+"))
                .anyMatch(word -> word.length() > 2 && words.contains(" " + word + " "));
    }
}
