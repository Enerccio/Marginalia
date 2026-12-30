package com.github.enerccio.marginalia.extensions.audiobook.translate;

import com.github.enerccio.marginalia.extensions.audiobook.label.Tags;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Puts the sound tags of a line into its translation. The labelling writes them into the words of the book ({@code "Oh. [sigh] I know."}); the translation has
 * other words, so a tag goes to the same place among the sentences: before the first, between them, or after the last.
 */
public final class SoundTags {

    private static final Pattern TAG = Pattern.compile("\\[([^\\[\\]]+)]");
    /** The end of a sentence with the marks that close it, in Latin and in East Asian writing. */
    private static final Pattern SENTENCE_END = Pattern.compile("[.!?…。！？]+[\"'”’»)」』]*(?=\\s|$)|[。！？]+[」』”’]*");

    private SoundTags() {
    }

    /**
     * @param tagged      the line of the book with its tags; one without tags gives the translation as it is
     * @param translation the line in the other language
     */
    public static String transfer(String tagged, String translation) {
        Matcher tags = TAG.matcher(tagged);
        // the tags by the number of sentences that are before them
        List<Integer> places = new ArrayList<>();
        List<String> found = new ArrayList<>();
        StringBuilder plain = new StringBuilder();
        int last = 0;
        while (tags.find()) {
            if (!Tags.ALL.contains(tags.group(1))) {
                continue;
            }
            plain.append(tagged, last, tags.start());
            last = tags.end();
            boolean end = tagged.substring(last).replaceAll(TAG.pattern(), "").isBlank();
            places.add(plain.toString().isBlank() ? 0 : end ? Integer.MAX_VALUE : ends(plain.toString()).size());
            found.add(tags.group());
        }
        if (found.isEmpty()) {
            return translation;
        }
        List<Integer> ends = ends(translation);
        StringBuilder out = new StringBuilder();
        int from = 0;
        for (int i = 0; i < found.size(); i++) {
            int place = places.get(i);
            int at = place == 0 ? 0 : place > ends.size() ? translation.length() : ends.get(place - 1);
            at = Math.max(at, from);
            out.append(translation, from, at).append(' ').append(found.get(i)).append(' ');
            from = at;
        }
        out.append(translation, from, translation.length());
        return out.toString().replaceAll("\\s+", " ").strip();
    }

    /** Where the sentences of the text end. */
    private static List<Integer> ends(String text) {
        List<Integer> ends = new ArrayList<>();
        Matcher matcher = SENTENCE_END.matcher(text);
        while (matcher.find()) {
            ends.add(matcher.end());
        }
        return ends;
    }
}
