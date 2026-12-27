package com.github.enerccio.marginalia.extensions.audiobook.label;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class DramaBoxTextTest {

    private static String say(String text, Gender gender, Delivery delivery, double intensity) {
        return DramaBoxText.render(text, false, gender, true, delivery, intensity);
    }

    @Test
    void theDeliveryIsADirectionBeforeTheQuotedSpeech() {
        assertEquals("A woman says angrily, \"Get out.\"", say("Get out.", Gender.FEMALE, Delivery.ANGRY, 0.8));
        assertEquals("A man whispers, \"Quiet.\"", say("Quiet.", Gender.MALE, Delivery.WHISPER, 0.8));
        assertEquals("A person says, \"Hello.\"", say("Hello.", null, Delivery.NEUTRAL, 0.5));
        assertEquals("A person says, \"Hello.\"", say("Hello.", Gender.UNKNOWN, Delivery.ANGRY, 0.1), "a hint of a mood is none");
        assertEquals("A narrator reads in an even, unhurried voice, \"It rained.\"",
                DramaBoxText.render("It rained.", true, Gender.MALE, false, Delivery.ANGRY, 1));
    }

    @Test
    void everyDeliveryHasItsOwnDirectionWithoutQuotationMarks() {
        Set<String> all = new HashSet<>();
        for (Delivery delivery : Delivery.values()) {
            String direction = DramaBoxText.direction(false, Gender.FEMALE, true, delivery, 1);
            assertTrue(all.add(direction), direction + " twice");
            assertTrue(direction.matches("[A-Za-z ]+"), direction);
        }
    }

    @Test
    void theWordsOfTheBookNeverLeaveTheQuotationMarks() {
        assertEquals("A man says, \"He said 'no' and 'never'.\"", say("He said \"no\" and “never”.", Gender.MALE, Delivery.NEUTRAL, 0));
        assertEquals("A man says, \"One. Two.\"", say("One.\n\n<|sfx:laughter|>Two.", Gender.MALE, Delivery.NEUTRAL, 0));
        String direction = say("A woman laughs, \"ha\"", Gender.MALE, Delivery.NEUTRAL, 0);
        assertEquals(2, direction.chars().filter(c -> c == '"').count());
        assertEquals("A woman laughs, 'ha'", DramaBoxText.speech(direction));
    }

    @Test
    void theSpokenWordsAreTheQuotedOnes() {
        assertEquals("Get out.", DramaBoxText.speech("A woman says angrily, \"Get out.\""));
        assertEquals("Get out. Now.", DramaBoxText.speech("A woman shouts, “Get out.” She points. “Now.”"));
        assertEquals("No marks here", DramaBoxText.speech("No marks here"));
    }

    @Test
    void aTextWithoutQuotedSpeechIsSaidPlainly() {
        assertEquals("A person says, \"Hello there.\"", DramaBoxText.prompt("Hello\nthere."));
        assertEquals("A woman hums, \"Hello.\"", DramaBoxText.prompt("A woman hums,\n“Hello.”"));
    }

    @Test
    void onlyADirectionOfThePluginIsReplaced() {
        assertEquals("A woman says sadly, \"Go.\"",
                DramaBoxText.withDirection("A woman says angrily, \"Go.\"", false, Gender.FEMALE, true, Delivery.SAD, 0.8));
        String own = "A woman snaps, out of breath, \"Go.\"";
        assertEquals(own, DramaBoxText.withDirection(own, false, Gender.FEMALE, true, Delivery.SAD, 0.8));
    }

    @Test
    void aLongSpeechIsSplitBetweenSentencesWithTheSameDirection() {
        String speech = "This is a sentence of forty characters ok. ".repeat(12).strip();

        List<String> parts = DramaBoxText.split("A man says, \"" + speech + "\"", 240);

        assertEquals(3, parts.size());
        assertTrue(parts.stream().allMatch(p -> p.startsWith("A man says, \"This") && p.endsWith("ok.\"")), parts.toString());
        assertEquals(speech, String.join(" ", parts.stream().map(DramaBoxText::speech).toList()), "no word is lost");
        assertEquals(1, DramaBoxText.split("A man says, \"Short.\"", 240).size());
    }

    @Test
    void aSentenceThatIsTooLongIsSplitInside() {
        String speech = ("word ".repeat(30) + ", ").repeat(1) + "word ".repeat(60).strip() + ".";

        List<String> parts = DramaBoxText.split("A man says, \"" + speech + "\"", 200);

        assertTrue(parts.stream().allMatch(p -> DramaBoxText.speech(p).length() <= 200), parts.toString());
        assertEquals(speech.replaceAll("\\s+", " "), String.join(" ", parts.stream().map(DramaBoxText::speech).toList()).replaceAll("\\s+", " "));
    }
}
