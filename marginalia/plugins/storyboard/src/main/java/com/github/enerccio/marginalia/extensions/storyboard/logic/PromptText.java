package com.github.enerccio.marginalia.extensions.storyboard.logic;

import com.github.enerccio.marginalia.extensions.storyboard.model.CastEntry;
import com.github.enerccio.marginalia.extensions.storyboard.model.Clip;
import com.github.enerccio.marginalia.extensions.storyboard.model.DialogueLine;
import org.apache.commons.lang3.StringUtils;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** The prompt as the video model gets it. A video model does not know the names of the story: a name in brackets becomes the look of the cast. */
public final class PromptText {

    private static final Pattern NAME = Pattern.compile("\\[([^\\[\\]\\n]{1,80})]");
    private static final Pattern POSSESSIVE = Pattern.compile("['\u2019]s\\b");
    private static final double WORDS_PER_SECOND = 2.5;

    private PromptText() {
    }

    /**
     * The full look at the first mention of an entry, its short label at the later ones; a name that is not in the cast stays, without the brackets.
     * A long look can't take a possessive ("[Ana]'s hands"): such a mention has the label, and an entry with no other mention gets its look in a
     * sentence at the end.
     */
    public static String expand(String prompt, List<CastEntry> cast) {
        Set<String> seen = new HashSet<>();
        Matcher matcher = NAME.matcher(prompt == null ? "" : prompt);
        StringBuilder text = new StringBuilder();
        Set<CastEntry> owners = new LinkedHashSet<>();
        while (matcher.find()) {
            CastEntry entry = find(cast, matcher.group(1));
            String value = matcher.group(1).strip();
            if (entry != null) {
                boolean owner = !entry.label.isBlank() && !entry.look.isBlank() && POSSESSIVE.matcher(prompt).region(matcher.end(), prompt.length()).lookingAt();
                if (owner && !seen.contains(entry.id)) {
                    owners.add(entry);
                }
                boolean first = !owner && seen.add(entry.id);
                String full = entry.look.isBlank() ? entry.label : entry.look;
                String shortText = entry.label.isBlank() ? entry.look : entry.label;
                value = (first ? full : shortText).strip();
                if (value.isEmpty()) {
                    value = entry.name;
                }
                value = phrase(value);
            }
            matcher.appendReplacement(text, "");
            text.append(startsSentence(text) ? StringUtils.capitalize(value) : entry == null ? value : inside(value));
        }
        String expanded = matcher.appendTail(text).toString().strip();
        for (CastEntry entry : owners) {
            if (!seen.contains(entry.id)) {
                expanded += (expanded.matches("(?s).*[.!?\"”]") ? " " : ". ") + StringUtils.capitalize(phrase(entry.label)) + " is " + inside(phrase(entry.look)) + ".";
            }
        }
        return expanded;
    }

    /** A look or a label as a part of a sentence. */
    private static String phrase(String value) {
        return value.strip().replaceAll("\\s*\\R\\s*", " ").replaceAll("[.\\s]+$", "");
    }

    /** A look that was written as a sentence begins with a small article inside another one. */
    private static String inside(String value) {
        return value.matches("(?s)(A|An|The) .*") ? StringUtils.uncapitalize(value) : value;
    }

    private static boolean startsSentence(CharSequence before) {
        int end = before.length();
        while (end > 0 && Character.isWhitespace(before.charAt(end - 1))) {
            end--;
        }
        return end == 0 || end < before.length() && ".!?".indexOf(before.charAt(end - 1)) >= 0;
    }

    /** The names in brackets that are not in the cast. */
    public static List<String> unknownNames(String prompt, List<CastEntry> cast) {
        Set<String> names = new LinkedHashSet<>();
        Matcher matcher = NAME.matcher(prompt == null ? "" : prompt);
        while (matcher.find()) {
            if (find(cast, matcher.group(1)) == null) {
                names.add(matcher.group(1).strip());
            }
        }
        return List.copyOf(names);
    }

    /** The entry with the name, else the only one whose name has these words ("Ana" for "Ana Novak"). */
    public static CastEntry find(List<CastEntry> cast, String name) {
        String wanted = name == null ? "" : name.strip();
        if (wanted.isEmpty()) {
            return null;
        }
        CastEntry exact = findExact(cast, wanted);
        if (exact != null) {
            return exact;
        }
        List<CastEntry> partly = cast.stream().filter(entry -> words(entry.name).containsAll(words(wanted))).toList();
        return partly.size() == 1 ? partly.getFirst() : null;
    }

    /** The entry with exactly this name, letter case aside. */
    public static CastEntry findExact(List<CastEntry> cast, String name) {
        String wanted = name == null ? "" : name.strip();
        return wanted.isEmpty() ? null : cast.stream().filter(entry -> entry.name.strip().equalsIgnoreCase(wanted)).findFirst().orElse(null);
    }

    private static List<String> words(String name) {
        return List.of(name.strip().toLowerCase(Locale.ROOT).split("\\s+"));
    }

    /** Writes the new name of an entry of the cast into the clip. */
    public static void rename(Clip clip, String from, String to) {
        if (from == null || from.isBlank() || to == null || to.isBlank()) {
            return;
        }
        boolean current = !Hashes.promptOutdated(clip);
        clip.prompt = Pattern.compile("\\[\\s*" + Pattern.quote(from.strip()) + "\\s*]", Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE)
                .matcher(clip.prompt).replaceAll(Matcher.quoteReplacement("[" + to.strip() + "]"));
        clip.characters.replaceAll(name -> name.strip().equalsIgnoreCase(from.strip()) ? to.strip() : name);
        clip.dialogue.stream().filter(line -> line.speaker.strip().equalsIgnoreCase(from.strip())).forEach(line -> line.speaker = to.strip());
        if (clip.place.strip().equalsIgnoreCase(from.strip())) {
            clip.place = to.strip();
        }
        if (current) {
            clip.promptFields = Hashes.ofFields(clip);
        }
    }

    /** About how long the lines take to say. Languages written without spaces are counted by their characters. */
    public static double speechSeconds(List<DialogueLine> dialogue) {
        double words = 0;
        for (DialogueLine line : dialogue) {
            for (String word : line.line.strip().split("[\\s\\p{Z}]+")) {
                long ideographs = word.codePoints().filter(PromptText::unspaced).count();
                words += ideographs > 0 ? ideographs / 2.0 : word.isEmpty() ? 0 : 1;
            }
        }
        return words / WORDS_PER_SECOND;
    }

    private static boolean unspaced(int c) {
        Character.UnicodeScript script = Character.UnicodeScript.of(c);
        return script == Character.UnicodeScript.HAN || script == Character.UnicodeScript.HIRAGANA || script == Character.UnicodeScript.KATAKANA;
    }

    public static boolean speechTooLong(Clip clip) {
        return speechSeconds(clip.dialogue) > clip.seconds;
    }
}
