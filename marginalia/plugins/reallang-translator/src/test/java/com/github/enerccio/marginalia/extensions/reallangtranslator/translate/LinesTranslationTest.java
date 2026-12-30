package com.github.enerccio.marginalia.extensions.reallangtranslator.translate;

import com.github.enerccio.marginalia.extensions.reallangtranslator.ReallangTranslatorExtension;
import com.github.enerccio.marginalia.extensions.reallangtranslator.model.GlossaryEntry;
import com.github.enerccio.marginalia.extensions.reallangtranslator.model.RealLanguage;
import com.github.enerccio.marginalia.extensions.reallangtranslator.model.Script;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.extensions.translatorcommon.model.CharacterNote;
import com.github.enerccio.marginalia.extensions.translatorcommon.model.Speakers;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;

import static org.junit.jupiter.api.Assertions.*;

/** The request that translates the lines another extension reads aloud, and how its answer is read. */
class LinesTranslationTest {

    private static RealLanguage german() {
        RealLanguage language = new RealLanguage();
        language.setName("German");
        language.setRules("Use du between friends.");
        return language;
    }

    private static LinesTranslation.Line line(String speaker, String text) {
        return new LinesTranslation.Line(text, speaker, null);
    }

    @Test
    void theRequestHasTheLinesWithTheirSpeakersTheRulesAndTheGlossary() {
        GlossaryEntry name = new GlossaryEntry();
        name.setSource("Ashford");
        name.setWritten("Aschfurt");

        TranslationPrompt.Request request = LinesTranslation.build(german(), List.of(name), null,
                List.of(new LinesTranslation.Line("It rained.", "", "Es regnete.")), List.of(line("Marta", "I \"know\" Ashford."), line("", "She left.")));

        assertTrue(request.system().contains("into German"));
        assertTrue(request.system().contains("Use du between friends."));
        assertTrue(request.system().contains("- Ashford: Aschfurt"));
        assertTrue(request.user().contains("\"translation\":\"Es regnete.\""), request.user());
        assertTrue(request.user().contains("{\"id\":1,\"speaker\":\"Marta\",\"text\":\"I \\\"know\\\" Ashford.\"}"), request.user());
        assertTrue(request.user().contains("{\"id\":2,\"speaker\":\"(narration)\",\"text\":\"She left.\"}"), request.user());
    }

    @Test
    void aLanguageInRomajiIsWrittenInItsOwnScriptForTheVoice() {
        RealLanguage language = new RealLanguage();
        language.setName("Japanese");
        language.setScript(Script.ROMAJI);

        String system = LinesTranslation.build(language, List.of(), null, List.of(), List.of(line("", "Hello."))).system();

        assertTrue(system.contains(TranslationPrompt.scriptRule(Script.KANA_KANJI)), system);
        assertFalse(system.contains("romaji"), system);
    }

    @Test
    void theNotesOfTheCharactersInTheLinesAreTold() {
        Speakers speakers = new Speakers();
        CharacterNote marta = new CharacterNote();
        marta.setName("Marta");
        marta.setGender("female");
        CharacterNote absent = new CharacterNote();
        absent.setName("Otto");
        absent.setGender("male");
        speakers.setCharacters(List.of(marta, absent));

        String user = LinesTranslation.build(german(), List.of(), speakers, List.of(), List.of(line("Marta", "Hello."))).user();

        assertTrue(user.contains("- Marta: female"), user);
        assertFalse(user.contains("Otto"), user);
    }

    @Test
    void theAnswerIsReadByTheNumbersOfTheLines() {
        assertEquals(List.of("Eins.", "Zwei."), LinesTranslation.parse("```json\n{\"lines\":[{\"id\":2,\"text\":\"Zwei.\"},{\"id\":1,\"text\":\" Eins. \"}]}\n```", 2));
    }

    @Test
    void aLineTheAnswerDoesNotHaveIsNull() {
        assertEquals(Arrays.asList("Eins.", null, null),
                LinesTranslation.parse("{\"lines\":[{\"id\":1,\"text\":\"Eins.\"},{\"id\":2,\"text\":\"\"},{\"id\":9,\"text\":\"x\"},{\"text\":\"y\"}]}", 3));
        assertEquals(Arrays.asList(null, null), LinesTranslation.parse("Sorry, I can't.", 2));
        assertEquals(Arrays.asList(null, null), LinesTranslation.parse("{\"lines\":[{\"id\":1,\"te", 2));
    }

    /** The Audiobook finds these by reflection: a change here has to be made there too. */
    @Test
    void theCallsOfOtherExtensionsKeepTheirSignatures() throws Exception {
        assertEquals(List.class, ReallangTranslatorExtension.class.getMethod("lineLanguages").getReturnType());
        assertEquals(List.class, ReallangTranslatorExtension.class.getMethod("translateLines", Manuscript.class, String.class, List.class, List.class,
                BooleanSupplier.class, BiConsumer.class).getReturnType());
    }
}
