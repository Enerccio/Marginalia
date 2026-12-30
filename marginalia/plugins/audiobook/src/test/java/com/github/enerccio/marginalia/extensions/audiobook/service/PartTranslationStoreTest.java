package com.github.enerccio.marginalia.extensions.audiobook.service;

import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.service.ChatMessageService;
import com.github.enerccio.marginalia.extensions.audiobook.script.Hashes;
import com.github.enerccio.marginalia.extensions.audiobook.script.ScriptEntry;
import com.github.enerccio.marginalia.extensions.audiobook.script.VoiceRef;
import com.github.enerccio.marginalia.extensions.audiobook.studio.StudioScript;
import com.github.enerccio.marginalia.extensions.audiobook.studio.StudioSegment;
import com.github.enerccio.marginalia.extensions.audiobook.translate.BookTranslation;
import com.google.gson.JsonObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/** What a part keeps for each language: the translated lines, and the script a person changed. */
class PartTranslationStoreTest {

    private static final BookTranslation GERMAN = new BookTranslation("g", "Deutsch", "German", "");

    private ChatMessage part;
    private ChatMessageService messages;

    @BeforeEach
    void setUp() {
        part = new ChatMessage();
        part.setUuid("p");
        part.setResponse("Text.");
        messages = (ChatMessageService) Proxy.newProxyInstance(getClass().getClassLoader(), new Class<?>[]{ChatMessageService.class}, (proxy, method, args) -> switch (method.getName()) {
            case "findForUser" -> "p".equals(args[0]) ? part : null;
            case "update" -> {
                ((ChatMessageService.PartChange) args[1]).apply(part);
                yield part;
            }
            default -> throw new UnsupportedOperationException(method.getName());
        });
    }

    @Test
    void theLinesOfEachLanguageAreKeptAndForgottenApart() {
        PartTranslationStore store = new PartTranslationStore(messages);
        assertEquals(Map.of(), store.find("p", "de"));

        store.put("p", "de", Map.of("1", "Eins"));
        store.put("p", "fr", Map.of("1", "Un"));
        store.put("p", "de", Map.of("2", "Zwei"));

        assertEquals(Map.of("2", "Zwei"), store.find("p", "de"));
        assertEquals(Map.of("1", "Un"), store.find("p", "fr"));
        assertTrue(PartTranslationStore.has(part, "de"));
        store.clear("p", "de");
        assertFalse(PartTranslationStore.has(part, "de"));
        assertEquals(Map.of("1", "Un"), store.find("p", "fr"));
    }

    private static StudioScript script(BookTranslation language, String text, boolean locked) {
        ScriptEntry entry = new ScriptEntry("N", text, VoiceRef.predefined("n.wav"), "m", null, 0.5, 0.5, 0.8, 1, 42, 240, "mp3", 0);
        return new StudioScript(List.of(StudioSegment.made(entry, "a", "NEUTRAL", 0.5, language == null ? null : text).withLocked(locked)), "h",
                StudioScript.Status.DRAFT, language);
    }

    @Test
    void aScriptChangedByHandComesBackWithItsLanguage() {
        PartStudioStore store = new PartStudioStore(messages);
        store.put("p", script(null, "by hand", true));

        store.put("p", script(GERMAN, "Deutsch", false));
        assertEquals(GERMAN, store.find("p").language());
        assertEquals("by hand", store.find("p", null).segments().getFirst().entry().text());

        store.put("p", script(null, "by hand", true));
        assertNull(store.find("p").language());
        assertNull(store.find("p", GERMAN.key()), "nothing was changed by hand in it: it is made again from the stored lines");
        assertFalse(part.getAttributes().getAsJsonObject(ResourceAudioStore.KEY).has("studioOthers"));
    }

    @Test
    void audioInAnotherLanguageThanTheBookIsSpokenInIsSaidSo() {
        JsonObject joined = new JsonObject();
        joined.addProperty("joinKey", "j");
        joined.addProperty("sourceHash", Hashes.sha256("Text."));
        joined.addProperty("resource", "res");
        JsonObject index = new JsonObject();
        index.add("part", joined);
        JsonObject attributes = new JsonObject();
        attributes.add(ResourceAudioStore.KEY, index);
        part.setAttributes(attributes);

        assertTrue(AudiobookService.inAnotherLanguage(null, GERMAN));
        assertTrue(AudiobookService.inAnotherLanguage(script(GERMAN, "x", false), null));
        assertFalse(AudiobookService.inAnotherLanguage(null, null));
        assertFalse(AudiobookService.inAnotherLanguage(script(GERMAN, "x", false), new BookTranslation("g", "renamed", "German", "")));
        assertEquals(AudiobookService.StoredAudio.OTHER_LANGUAGE, AudiobookService.stateOf(1, part, false, true).audio());
        assertEquals(AudiobookService.StoredAudio.CURRENT, AudiobookService.stateOf(1, part, false, false).audio());
    }

    @Test
    void theChapterOfATranslatedPartHasTheTranslatedHeading() {
        part.setResponse("# The Arch\n\nText.");
        assertEquals("Der Bogen", AudiobookService.translatedTitle(part, script(GERMAN, "Der Bogen", false)));
        assertNull(AudiobookService.translatedTitle(part, script(null, "x", false)));
        part.setResponse("Text.");
        assertNull(AudiobookService.translatedTitle(part, script(GERMAN, "Der Bogen", false)));
    }
}
