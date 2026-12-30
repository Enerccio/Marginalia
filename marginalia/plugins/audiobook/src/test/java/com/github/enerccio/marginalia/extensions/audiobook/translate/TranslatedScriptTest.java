package com.github.enerccio.marginalia.extensions.audiobook.translate;

import com.github.enerccio.marginalia.extensions.audiobook.label.*;
import com.github.enerccio.marginalia.extensions.audiobook.model.BackendConfig;
import com.github.enerccio.marginalia.extensions.audiobook.model.SpokenSettings;
import com.github.enerccio.marginalia.extensions.audiobook.script.*;
import com.github.enerccio.marginalia.extensions.audiobook.studio.StudioScript;
import com.github.enerccio.marginalia.extensions.audiobook.studio.StudioSegment;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/** The script of a translated part: the pieces, the speakers and the pauses of the book with the words of the translation. */
class TranslatedScriptTest {

    static final BookTranslation GERMAN = new BookTranslation("g", "Deutsch", "German", "Latin");
    static final BookTranslation ENGLISH = new BookTranslation("e", "English", "English", "Latin");

    private static final Set<String> MULTILINGUAL = Set.of(BackendConfig.MODEL_TURBO, BackendConfig.MODEL_MULTILINGUAL);
    private static final String TEXT = "# Chapter 1\n\nMr. Fox had 3 hens. \"Oh. I know,\" said Marta.\n\n***\n\nThe end.";

    private static BackendConfig backend(String model) {
        BackendConfig backend = new BackendConfig();
        backend.setModel(model);
        return backend;
    }

    private static Translated german(List<Piece> pieces) {
        Map<Integer, String> texts = new HashMap<>();
        pieces.forEach(p -> texts.put(p.id(), p.text().contains("***") ? p.text() : "Satz " + p.id() + " mit Dr. und 3."));
        return new Translated(GERMAN, texts);
    }

    private static StudioScript script(BackendConfig backend, Translated translated, Map<Integer, PieceLabel> labels) {
        return ScriptFromLabels.studio(TEXT, PieceSplitter.split(TEXT), labels, backend,
                (speaker, delivery, language) -> VoiceRef.predefined(speaker + "-" + language + ".wav"), MULTILINGUAL, 42,
                SpokenForm.of(new SpokenSettings()), false, translated);
    }

    @Test
    void theWordsAreTheTranslationAndTheRestIsTheBook() {
        List<Piece> pieces = PieceSplitter.split(TEXT);
        Piece speech = pieces.stream().filter(p -> p.kind() == Piece.Kind.SPEECH).findFirst().orElseThrow();
        Map<Integer, PieceLabel> labels = Map.of(speech.id(), new PieceLabel(speech.id(), "Marta", Delivery.CALM, 0.4, ""));

        StudioScript original = script(backend(BackendConfig.MODEL_TURBO), null, labels);
        StudioScript translated = script(backend(BackendConfig.MODEL_TURBO), german(pieces), labels);

        assertEquals(original.segments().stream().map(s -> s.entry().speaker()).toList(), translated.segments().stream().map(s -> s.entry().speaker()).toList());
        assertEquals(original.segments().stream().map(s -> s.entry().pauseAfter()).toList(), translated.segments().stream().map(s -> s.entry().pauseAfter()).toList());
        assertEquals(original.segments().stream().map(StudioSegment::source).toList(), translated.segments().stream().map(StudioSegment::source).toList());
        assertEquals(original.sourceHash(), translated.sourceHash());
        assertNull(original.languageKey());
        assertEquals(GERMAN.key(), translated.languageKey());
        StudioSegment said = translated.segments().stream().filter(s -> s.entry().speaker().equals("Marta")).findFirst().orElseThrow();
        assertEquals("Satz " + speech.id() + " mit Dr. und 3.", said.translation());
        assertEquals(said.translation(), said.entry().text(), "the English rules for numbers and abbreviations are not for German");
        assertEquals(BackendConfig.MODEL_MULTILINGUAL, said.entry().model());
        assertEquals("de", said.entry().language());
        assertEquals("Marta-de.wav", said.entry().voice().id(), "the voice of the actor for the language");
        for (int i = 0; i < original.segments().size(); i++) {
            assertNotEquals(original.segments().get(i).entry().key(), translated.segments().get(i).entry().key(), "other audio");
        }
    }

    @Test
    void thePlainNarrationIsTranslatedByParagraph() {
        List<ScriptBuilder.Paragraph> paragraphs = ScriptBuilder.paragraphs(TEXT);
        Map<Integer, String> texts = new HashMap<>();
        paragraphs.forEach(p -> texts.put(p.id(), p.words().equals("***") ? p.words() : "Absatz " + p.id()));

        StudioScript script = ScriptBuilder.studio(TEXT, VoiceRef.predefined("n.wav"), backend(BackendConfig.MODEL_MULTILINGUAL), 42, SpokenForm.of(new SpokenSettings()),
                new Translated(GERMAN, texts), MULTILINGUAL);

        assertEquals(List.of("Absatz 0", "Absatz 1", "Absatz 3"), script.segments().stream().map(s -> s.entry().text()).toList());
        assertEquals("Chapter 1", script.segments().getFirst().source());
        assertEquals("de", script.segments().getFirst().entry().language());
        assertEquals(ScriptBuilder.PAUSE_SCENE_BREAK, script.segments().get(1).entry().pauseAfter());
    }

    @Test
    void aSoundStaysAtItsPlaceAmongTheSentences() {
        assertEquals("[sigh] Oh. Ich weiß.", SoundTags.transfer("[sigh] Oh. I know.", "Oh. Ich weiß."));
        assertEquals("Oh. [sigh] Ich weiß.", SoundTags.transfer("Oh. [sigh] I know.", "Oh. Ich weiß."));
        assertEquals("Oh. Ich weiß. [laugh]", SoundTags.transfer("Oh. I know. [laugh]", "Oh. Ich weiß."));
        assertEquals("ああ。 [sigh] 知ってる。", SoundTags.transfer("Oh. [sigh] I know.", "ああ。知ってる。"));
        assertEquals("Ich weiß.", SoundTags.transfer("I [really] know.", "Ich weiß."), "a bracket that is no sound is a word of the book");
    }

    @Test
    void theModelThatSpeaksTheLanguageIsChosen() {
        assertEquals(BackendConfig.MODEL_HIGGS, Translated.modelFor(GERMAN, backend(BackendConfig.MODEL_HIGGS), Set.of()));
        assertEquals(BackendConfig.MODEL_MULTILINGUAL, Translated.modelFor(GERMAN, backend(BackendConfig.MODEL_TURBO), MULTILINGUAL));
        assertEquals(BackendConfig.MODEL_TURBO, Translated.modelFor(ENGLISH, backend(BackendConfig.MODEL_TURBO), Set.of()));
        assertThrows(IllegalStateException.class, () -> Translated.modelFor(GERMAN, backend(BackendConfig.MODEL_TURBO), Set.of(BackendConfig.MODEL_TURBO)));
        assertThrows(IllegalStateException.class, () -> Translated.modelFor(new BookTranslation("x", "Elvish", "", ""), backend(BackendConfig.MODEL_TURBO), MULTILINGUAL));
        assertThrows(IllegalStateException.class, () -> Translated.modelFor(new BookTranslation("x", "Čeština", "Czech", ""), backend(BackendConfig.MODEL_TURBO), MULTILINGUAL));
    }

    @Test
    void aLanguageIsKnownByItsNameOrItsCode() {
        assertEquals("de", Languages.codeOf("German"));
        assertEquals("de", Languages.codeOf("Deutsch"));
        assertEquals("ja", Languages.codeOf(null, " Japanese "));
        assertEquals("pt", Languages.codeOf("Brazilian Portuguese"));
        assertEquals("pt", Languages.codeOf("pt-BR"));
        assertEquals("no", Languages.codeOf("Norwegian Bokmål"));
        assertNull(Languages.codeOf("Elvish", "", null));
    }

    @Test
    void anotherLanguageOrScriptIsAnotherTranslationAndANewNameIsNot() {
        assertEquals(GERMAN.key(), new BookTranslation("g", "German of my books", "German", "Latin").key());
        assertNotEquals(GERMAN.key(), new BookTranslation("g", "Deutsch", "German", "Fraktur").key());
        assertNotEquals(GERMAN.key(), ENGLISH.key());
    }

    @Test
    void theWordsWrittenByHandInTheStudioAreTheTranslation() {
        ScriptEntry entry = new ScriptEntry("Marta", "<|emotion:sad|>Ich weiß.", VoiceRef.predefined("m.wav"), BackendConfig.MODEL_HIGGS, "de", 0.5, 0.5, 0.8, 1, 42, 240,
                "mp3", 0.2);
        StudioSegment segment = StudioSegment.made(entry, "I know.", "SAD", 0.5, "Ich weiß.");

        ScriptEntry calmer = new ScriptEntry("Marta", "Ich weiß.", entry.voice(), entry.model(), "de", 0.5, 0.5, 0.8, 1, 42, 240, "mp3", 0.2);
        assertEquals("Ich weiß.", segment.edited(calmer).translation(), "only the way it is said changed");
        ScriptEntry other = new ScriptEntry("Marta", "<|emotion:sad|>Das weiß ich.", entry.voice(), entry.model(), "de", 0.5, 0.5, 0.8, 1, 42, 240, "mp3", 0.2);
        assertEquals("Das weiß ich.", segment.edited(other).translation());
        assertEquals("I know.", segment.edited(other).source());
        assertEquals("Ich weiß.", segment.anotherTake(7).withPause(1).withLocked(false).translation());
    }

    @Test
    void whatWasChangedByHandInOneLanguageIsNotMergedIntoAnother() {
        ScriptEntry entry = new ScriptEntry("N", "a", VoiceRef.predefined("n.wav"), "m", null, 0.5, 0.5, 0.8, 1, 42, 240, "mp3", 0);
        StudioScript stored = new StudioScript(List.of(StudioSegment.made(entry, "a", "NEUTRAL", 0.5).withLocked(true)), "h", StudioScript.Status.REVIEWED);
        StudioScript fresh = new StudioScript(List.of(StudioSegment.made(entry, "a", "NEUTRAL", 0.5, "b")), "h", StudioScript.Status.DRAFT, GERMAN);

        assertSame(fresh, StudioScript.merge(stored, fresh));
        assertEquals(GERMAN, StudioScript.merge(fresh, fresh).language());
    }
}
