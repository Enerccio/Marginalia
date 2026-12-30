package com.github.enerccio.marginalia.extensions.audiobook.export;

import com.github.enerccio.marginalia.extensions.audiobook.audio.Ffmpeg;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

class SubtitlesTest {

    private static SpokenLine line(double start, double end, String spoken) {
        return new SpokenLine(start, end, spoken, null);
    }

    @Test
    void aLineIsShownWhileItIsHeardAndTheChaptersAreShifted() {
        List<Subtitles.Cue> cues = Subtitles.cues(List.of(line(0, 2, "One."), line(2.5, 5, "Two.")), false, 10, 60);

        assertEquals(List.of(new Subtitles.Cue(10, 12, "One."), new Subtitles.Cue(12.5, 15, "Two.")), cues, "nothing is shown in the pause");
    }

    @Test
    void aLongLineIsCutAtItsSentencesAndSharesItsTime() {
        String first = "The door had been closed for so long that nobody remembered the key.";
        String second = "Marta found it on a Tuesday, under the third stone from the left of the well.";

        List<Subtitles.Cue> cues = Subtitles.cues(List.of(line(1, 11, first + " " + second)), false, 0, 60);

        assertEquals(List.of(first, second), cues.stream().map(c -> c.text().replace('\n', ' ')).toList());
        assertEquals(1, cues.getFirst().start());
        assertEquals(cues.getFirst().end(), cues.getLast().start());
        assertEquals(11, cues.getLast().end());
        assertEquals(1 + 10.0 * first.length() / (first.length() + second.length()), cues.getFirst().end(), 0.001);
        assertTrue(cues.stream().allMatch(c -> c.text().lines().count() == 2 && c.text().lines().allMatch(l -> l.length() <= 50)));
    }

    @Test
    void aShortLineStaysIntoThePauseButNotIntoTheNextLineNorPastTheChapter() {
        List<Subtitles.Cue> cues = Subtitles.cues(List.of(line(0, 0.4, "Yes."), line(0.8, 1.2, "No."), line(5, 5.3, "Oh.")), false, 0, 5.5);

        assertEquals(0.8, cues.get(0).end(), 0.001);
        assertEquals(2.0, cues.get(1).end(), 0.001);
        assertEquals(5.5, cues.get(2).end(), 0.001);
    }

    @Test
    void theOriginalIsTimedAsTheTranslation() {
        List<SpokenLine> lines = List.of(new SpokenLine(0, 2, "Eins.", "One."), new SpokenLine(2, 4, "Zwei.", null));

        assertEquals(List.of(new Subtitles.Cue(0, 2, "One.")), Subtitles.cues(lines, true, 0, 10));
        assertEquals("Eins.", Subtitles.cues(lines, false, 0, 10).getFirst().text());
    }

    @Test
    void wordsWithoutSpacesAreCutToo() {
        String japanese = "彼女は長い廊下を歩いて、古い扉の前で立ち止まった。鍵は錆びていて、なかなか回らなかった。それでも彼女は諦めずに何度も試してみた。";

        List<String> pieces = Subtitles.split(japanese);

        assertEquals(japanese, String.join("", pieces));
        assertTrue(pieces.size() > 1 && pieces.stream().allMatch(p -> Subtitles.width(p) <= Subtitles.MAX_WIDTH));
        assertTrue(pieces.getFirst().endsWith("。"));
        assertEquals("x".repeat(200), String.join("", Subtitles.split("x".repeat(200))));
        assertTrue(Subtitles.split("x".repeat(200)).stream().allMatch(p -> p.length() <= Subtitles.MAX_WIDTH));
    }

    @Test
    void theMarksOfTheTextAreNotShown() {
        assertEquals("Not again, she thought of snake_case.", Subtitles.clean("*Not again,* she **thought** of _snake_case_."));
        assertEquals("The Arch", Subtitles.clean("## The Arch"));
        assertEquals("", Subtitles.clean(null));
    }

    @Test
    void theTextCanNotBecomeATagATimeOrAnotherCue() {
        String file = Subtitles.webVtt(Subtitles.cues(List.of(line(3723.5, 3725, "<b>A & B</b> -->\n\n00:00 {\\an8}")), false, 0, 9999));

        assertEquals("WEBVTT\n\n01:02:03.500 --> 01:02:05.000\n&lt;b&gt;A &amp; B&lt;/b&gt; --&gt; 00:00 (\\an8)\n\n", file);
    }

    @Test
    void aVideoHasItsSubtitlesAndChapters() throws Exception {
        assumeTrue(Ffmpeg.canMakeVideo(), "ffmpeg can't make a video here");
        byte[] tone;
        try (var in = SubtitlesTest.class.getResourceAsStream("/tone.mp3")) {
            tone = in.readAllBytes();
        }
        List<AudiobookFiles.VideoChapter> chapters = List.of(
                new AudiobookFiles.VideoChapter(AudiobookFilesFixture.chapter("Der Bogen", tone), List.of(new SpokenLine(0, 0.5, "Hallo <Welt>; it's 'da' {\\b1}", "Hello, world"))),
                new AudiobookFiles.VideoChapter(AudiobookFilesFixture.chapter("Zwei", tone), List.of(new SpokenLine(0, 0.5, "Noch: eins", "Another one"))));

        String soft = AudiobookFilesFixture.video(chapters, "The; Book = 'x'", "An Author", new AudiobookFiles.SubtitleNames("Deutsch", "de", "Original text", false));
        assertEquals("ftyp", soft.substring(4, 8));
        assertTrue(soft.contains("Hallo <Welt>; it's 'da' (") && soft.contains("b1)") && soft.contains("Noch: eins"), "the words are in the subtitles as they are in the book, the braces as parentheses");
        assertTrue(soft.contains("Hello, world") && soft.contains("Another one"), "the original too");
        assertTrue(soft.contains("Der Bogen") && soft.contains("Zwei") && soft.contains("An Author"));

        assumeTrue(Ffmpeg.canBurnSubtitles(), "this ffmpeg can't draw subtitles");
        String burned = AudiobookFilesFixture.video(chapters, "B", "A", new AudiobookFiles.SubtitleNames("Deutsch", "de", null, true));
        assertFalse(burned.contains("Hallo <Welt>"), "the words are in the picture");
    }
}
