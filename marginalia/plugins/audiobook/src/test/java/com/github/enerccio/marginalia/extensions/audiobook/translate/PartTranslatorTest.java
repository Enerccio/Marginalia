package com.github.enerccio.marginalia.extensions.audiobook.translate;

import com.github.enerccio.marginalia.extensions.audiobook.label.LabelCancel;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.*;

/** The lines of a part are translated once: what is stored is not asked for again, and a run that ended early goes on. */
class PartTranslatorTest {

    private static final String GERMAN = "german";

    private final Map<String, Map<String, String>> stored = new HashMap<>();
    private int saves;
    private final TranslationStore store = new TranslationStore() {
        @Override
        public Map<String, String> find(String partId, String language) {
            return stored.getOrDefault(partId + "/" + language, Map.of());
        }

        @Override
        public void put(String partId, String language, Map<String, String> lines) {
            saves++;
            stored.put(partId + "/" + language, Map.copyOf(lines));
        }
    };
    /** The lines of each request. */
    private final List<List<String>> asked = new ArrayList<>();
    private final LineTranslator translator = (previous, lines) -> {
        asked.add(lines.stream().map(SourceLine::text).toList());
        return lines.stream().map(l -> "de:" + l.text()).toList();
    };

    private static List<SourceLine> lines(String... texts) {
        return IntStream.range(0, texts.length).mapToObj(i -> new SourceLine(i, texts[i], null)).toList();
    }

    private Map<Integer, String> run(List<SourceLine> lines, String language, LineTranslator with) throws Exception {
        return PartTranslator.translate("part", lines, language, store, with);
    }

    @Test
    void whatIsStoredIsNotTranslatedAgain() throws Exception {
        List<SourceLine> lines = lines("One.", "***", "Two.");
        assertFalse(PartTranslator.complete("part", lines, GERMAN, store));

        assertEquals(Map.of(0, "de:One.", 1, "***", 2, "de:Two."), run(lines, GERMAN, translator));
        assertEquals(List.of(List.of("One.", "Two.")), asked, "a line without words is not asked for");

        assertTrue(PartTranslator.complete("part", lines, GERMAN, store));
        assertEquals("de:Two.", run(lines, GERMAN, (previous, missing) -> fail("nothing is missing")).get(2));
        assertEquals(1, saves);
    }

    @Test
    void aChangedLineIsTranslatedAloneAndTheOldOneIsForgotten() throws Exception {
        run(lines("One.", "Two.", "Three."), GERMAN, translator);
        asked.clear();

        Map<Integer, String> texts = run(lines("One.", "Two, changed.", "Three."), GERMAN, translator);

        assertEquals(List.of(List.of("Two, changed.")), asked);
        assertEquals("de:Three.", texts.get(2));
        assertEquals(3, stored.get("part/" + GERMAN).size());
    }

    @Test
    void anotherLanguageIsTranslatedAnewAndTheFirstOneStays() throws Exception {
        run(lines("One."), GERMAN, translator);
        run(lines("One."), "french", translator);
        assertEquals(2, asked.size());

        run(lines("One."), GERMAN, translator);
        assertEquals(2, asked.size(), "back to the first language: its lines are still there");
    }

    @Test
    void aLineSaidTwiceIsTranslatedForEachPlace() throws Exception {
        LineTranslator numbered = (previous, lines) -> IntStream.range(0, lines.size()).mapToObj(i -> lines.get(i).text() + i).toList();

        run(lines("Yes.", "Yes."), GERMAN, numbered);

        assertEquals(Map.of(0, "Yes.0", 1, "Yes.1"), run(lines("Yes.", "Yes."), GERMAN, (previous, missing) -> fail("stored")));
    }

    @Test
    void aLongPartIsAskedForInWindowsWithTheLinesBeforeThem() throws Exception {
        List<SourceLine> lines = lines(IntStream.range(0, 30).mapToObj(i -> "Line " + i + ".").toArray(String[]::new));
        List<List<LineTranslator.Before>> context = new ArrayList<>();

        run(lines, GERMAN, (previous, missing) -> {
            context.add(previous);
            return translator.translate(previous, missing);
        });

        assertEquals(List.of(PartTranslator.WINDOW, 30 - PartTranslator.WINDOW), asked.stream().map(List::size).toList());
        assertTrue(context.getFirst().isEmpty());
        assertEquals(PartTranslator.CONTEXT, context.getLast().size());
        assertEquals("de:Line 23.", context.getLast().getLast().translation());
    }

    @Test
    void aRunThatFailsGoesOnWhereItWas() {
        List<SourceLine> lines = lines(IntStream.range(0, 30).mapToObj(i -> "Line " + i + ".").toArray(String[]::new));

        assertThrows(IllegalStateException.class, () -> run(lines, GERMAN, (previous, missing) -> {
            if (!asked.isEmpty()) {
                throw new IllegalStateException("The server is gone");
            }
            return translator.translate(previous, missing);
        }));
        assertEquals(PartTranslator.WINDOW, stored.get("part/" + GERMAN).size());

        asked.clear();
        assertDoesNotThrow(() -> run(lines, GERMAN, translator));
        assertEquals("Line 24.", asked.getFirst().getFirst());
        assertEquals(1, asked.size());
    }

    @Test
    void stopEndsItBeforeTheNextRequest() {
        List<SourceLine> lines = lines(IntStream.range(0, 30).mapToObj(i -> "Line " + i + ".").toArray(String[]::new));

        assertThrows(LabelCancel.Stopped.class, () -> LabelCancel.during(() -> !asked.isEmpty(), () -> run(lines, GERMAN, translator)));

        assertEquals(1, asked.size());
        assertEquals(PartTranslator.WINDOW, stored.get("part/" + GERMAN).size());
    }

    @Test
    void linesTheModelLeavesOutAreAskedForAgainInSmallerWindows() throws Exception {
        Map<Integer, String> texts = run(lines("One.", "Two.", "Three.", "Four."), GERMAN, (previous, missing) -> {
            asked.add(missing.stream().map(SourceLine::text).toList());
            // the model answers the first line only
            List<String> answer = new ArrayList<>();
            for (int i = 0; i < missing.size(); i++) {
                answer.add(i == 0 ? "de:" + missing.get(i).text() : null);
            }
            return answer;
        });

        assertEquals("de:Four.", texts.get(3));
        assertTrue(asked.stream().skip(1).allMatch(window -> window.size() <= 2), asked.toString());
    }

    @Test
    void aLineThatIsNeverTranslatedFailsAndWhatWasTranslatedIsKept() {
        IllegalStateException e = assertThrows(IllegalStateException.class, () -> run(lines("One.", "Two."), GERMAN,
                (previous, missing) -> missing.stream().map(l -> l.text().equals("Two.") ? "  " : "Eins.").toList()));

        assertTrue(e.getMessage().contains("Two."));
        assertEquals(List.of("Eins."), List.copyOf(stored.get("part/" + GERMAN).values()));
    }
}
