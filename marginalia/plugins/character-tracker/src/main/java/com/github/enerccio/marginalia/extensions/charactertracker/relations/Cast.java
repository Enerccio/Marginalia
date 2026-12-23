package com.github.enerccio.marginalia.extensions.charactertracker.relations;

import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterBook;
import com.github.enerccio.marginalia.extensions.charactertracker.model.StoryCharacter;
import com.github.enerccio.marginalia.extensions.storytracker.process.Part;
import org.apache.commons.lang3.StringUtils;

import java.text.Normalizer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * The named characters of a book: who a name of the answer means, and who is mentioned in some parts. The characters have no aliases, so
 * a part of a name counts: "Alice" is Alice Moore when no other character is called so.
 */
public final class Cast {

    private static final Pattern MARKS = Pattern.compile("\\p{M}+");
    private static final Pattern NOT_LETTERS = Pattern.compile("[^\\p{L}\\p{N}]+");
    /** Shorter words of a name (of, de, Mr) say nothing about who is meant. */
    private static final int MIN_WORD = 3;

    private final List<StoryCharacter> characters;

    public Cast(CharacterBook book) {
        this.characters = book.sortedCharacters().stream().filter(c -> StringUtils.isNotBlank(c.getName())).toList();
    }

    public List<StoryCharacter> characters() {
        return characters;
    }

    /** The character the model means: the one of that name, else the only one whose name has all its words; {@code null} for none. */
    public StoryCharacter find(String name) {
        String wanted = normalize(name);
        if (wanted.isEmpty()) {
            return null;
        }
        List<StoryCharacter> called = characters.stream().filter(c -> normalize(c.getName()).equals(wanted)).toList();
        if (called.isEmpty()) {
            Set<String> words = Set.of(wanted.split(" "));
            called = characters.stream().filter(c -> new HashSet<>(Arrays.asList(normalize(c.getName()).split(" "))).containsAll(words)).toList();
        }
        return called.size() == 1 ? called.getFirst() : null;
    }

    /**
     * The characters that are mentioned in the parts (their point of view, the present characters or the text). Rather one too many than
     * one missed: a word of the name is enough, and it may have another ending.
     */
    public Set<StoryCharacter> mentionedIn(List<Part> parts) {
        StringBuilder all = new StringBuilder(" ");
        for (Part part : parts) {
            for (String piece : new String[]{part.povCharacter(), part.presentCharacters(), part.text()}) {
                all.append(normalize(piece)).append(' ');
            }
        }
        String text = all.toString();
        Set<StoryCharacter> mentioned = new HashSet<>();
        for (StoryCharacter character : characters) {
            if (isMentioned(normalize(character.getName()), text)) {
                mentioned.add(character);
            }
        }
        return mentioned;
    }

    private static boolean isMentioned(String name, String text) {
        if (name.codePoints().anyMatch(Cast::isWithoutSpaces)) {
            // no spaces between the words: two characters in a row of the name are enough (the family or the given name alone)
            String joined = name.replace(" ", "");
            if (joined.length() < 2) {
                return text.contains(joined);
            }
            for (int i = 0; i + 2 <= joined.length(); i++) {
                if (text.contains(joined.substring(i, i + 2))) {
                    return true;
                }
            }
            return false;
        }
        boolean longWord = false;
        for (String word : name.split(" ")) {
            if (word.length() >= MIN_WORD) {
                longWord = true;
                // the last letter may change with the case (Honza, Honzy)
                String stem = word.length() >= 5 ? word.substring(0, word.length() - 1) : word;
                if (text.contains(" " + stem)) {
                    return true;
                }
            }
        }
        return !longWord && !name.isEmpty() && text.contains(" " + name + " ");
    }

    private static boolean isWithoutSpaces(int codePoint) {
        Character.UnicodeScript script = Character.UnicodeScript.of(codePoint);
        return script == Character.UnicodeScript.HAN || script == Character.UnicodeScript.HIRAGANA || script == Character.UnicodeScript.KATAKANA
                || script == Character.UnicodeScript.HANGUL;
    }

    /** Lower case, no accents, words of letters and digits separated by one space. */
    static String normalize(String text) {
        if (text == null) {
            return "";
        }
        String plain = MARKS.matcher(Normalizer.normalize(text, Normalizer.Form.NFKD)).replaceAll("");
        return NOT_LETTERS.matcher(Normalizer.normalize(plain, Normalizer.Form.NFC).toLowerCase(Locale.ROOT)).replaceAll(" ").strip();
    }
}
