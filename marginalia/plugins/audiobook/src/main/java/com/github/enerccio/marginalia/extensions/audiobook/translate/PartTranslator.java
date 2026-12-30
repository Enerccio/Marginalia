package com.github.enerccio.marginalia.extensions.audiobook.translate;

import com.github.enerccio.marginalia.extensions.audiobook.label.LabelCancel;
import com.github.enerccio.marginalia.extensions.audiobook.label.LabelWatch;
import com.github.enerccio.marginalia.extensions.audiobook.script.Hashes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The translation of the lines of a part. What is stored for a line with the same words in the same language is taken as it is, so making the audio again
 * asks nothing and a changed text asks for the changed lines only. The rest goes to the translator in windows (the answer is as long as the text, and a model
 * asked for a hundred lines loses its place), each with the lines before it for the context; every window is stored when it is answered, so a run that fails
 * or is stopped goes on where it was. A window with lines the model left out is asked for again in halves, down to one line.
 */
public final class PartTranslator {

    /** The most lines in one request. */
    public static final int WINDOW = 24;
    /** The most characters in one request (a line alone may be longer). */
    public static final int WINDOW_CHARS = 5000;
    public static final int CONTEXT = 6;

    private PartTranslator() {
    }

    /**
     * What each line is stored under: its words, and which time they come in the part (a "Yes." said twice may be translated in two ways).
     */
    static List<String> lineKeys(List<SourceLine> lines) {
        Map<String, Integer> seen = new HashMap<>();
        List<String> keys = new ArrayList<>();
        for (SourceLine line : lines) {
            int time = seen.merge(line.text(), 1, Integer::sum);
            keys.add(Hashes.sha256(line.text()).substring(0, 20) + (time == 1 ? "" : "-" + time));
        }
        return keys;
    }

    /** Whether every line is stored, so that no translator is needed. */
    public static boolean complete(String partId, List<SourceLine> lines, String language, TranslationStore store) {
        Map<String, String> stored = store.find(partId, language);
        List<String> keys = lineKeys(lines);
        for (int i = 0; i < lines.size(); i++) {
            if (lines.get(i).hasWords() && !stored.containsKey(keys.get(i))) {
                return false;
            }
        }
        return true;
    }

    /**
     * @param language   the key of the language ({@link BookTranslation#key()})
     * @param translator asked for the lines that are not stored
     * @return the translation of every line by its id
     * @throws IllegalStateException when the model leaves a line out also when it is asked for it alone
     */
    public static Map<Integer, String> translate(String partId, List<SourceLine> lines, String language, TranslationStore store, LineTranslator translator)
            throws Exception {
        Map<String, String> stored = store.find(partId, language);
        List<String> keys = lineKeys(lines);
        String[] texts = new String[lines.size()];
        List<Integer> missing = new ArrayList<>();
        for (int i = 0; i < texts.length; i++) {
            SourceLine line = lines.get(i);
            texts[i] = line.hasWords() ? stored.get(keys.get(i)) : line.text();
            if (texts[i] == null) {
                missing.add(i);
            }
        }
        for (int from = 0; from < missing.size(); ) {
            int to = from;
            int chars = 0;
            while (to < missing.size() && to - from < WINDOW && (to == from || chars + lines.get(missing.get(to)).text().length() <= WINDOW_CHARS)) {
                chars += lines.get(missing.get(to)).text().length();
                to++;
            }
            LabelWatch.translating(from, to, missing.size());
            try {
                window(lines, missing.subList(from, to), texts, translator);
            } finally {
                // only the lines the part has now: what was stored for an older text goes
                Map<String, String> known = new LinkedHashMap<>();
                for (int i = 0; i < texts.length; i++) {
                    if (texts[i] != null && lines.get(i).hasWords()) {
                        known.put(keys.get(i), texts[i]);
                    }
                }
                if (!known.equals(stored)) {
                    store.put(partId, language, known);
                }
            }
            from = to;
        }
        Map<Integer, String> result = new LinkedHashMap<>();
        for (int i = 0; i < texts.length; i++) {
            result.put(lines.get(i).id(), texts[i]);
        }
        return result;
    }

    private static void window(List<SourceLine> lines, List<Integer> wanted, String[] texts, LineTranslator translator) throws Exception {
        if (LabelCancel.requested()) {
            throw new LabelCancel.Stopped();
        }
        List<LineTranslator.Before> before = new ArrayList<>();
        for (int i = Math.max(0, wanted.getFirst() - CONTEXT); i < wanted.getFirst(); i++) {
            before.add(new LineTranslator.Before(lines.get(i), texts[i]));
        }
        List<String> answer = translator.translate(before, wanted.stream().map(lines::get).toList());
        List<Integer> left = new ArrayList<>();
        for (int i = 0; i < wanted.size(); i++) {
            String text = answer == null || i >= answer.size() ? null : answer.get(i);
            if (text == null || text.isBlank()) {
                left.add(wanted.get(i));
            } else {
                texts[wanted.get(i)] = text.strip().replaceAll("\\s+", " ");
            }
        }
        if (left.isEmpty()) {
            return;
        }
        if (wanted.size() == 1) {
            throw new IllegalStateException("The model did not translate the line \"" + shorten(lines.get(wanted.getFirst()).text()) + "\"");
        }
        // half of the window at most, also when the model answered nothing at all
        int size = Math.max(1, wanted.size() / 2);
        for (int from = 0; from < left.size(); from += size) {
            window(lines, left.subList(from, Math.min(left.size(), from + size)), texts, translator);
        }
    }

    private static String shorten(String text) {
        return text.length() > 60 ? text.substring(0, 60) + "..." : text;
    }
}
