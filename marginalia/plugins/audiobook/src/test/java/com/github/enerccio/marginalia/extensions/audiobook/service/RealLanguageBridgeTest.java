package com.github.enerccio.marginalia.extensions.audiobook.service;

import com.github.enerccio.llm.commons.domain.service.OsgiService;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.extensions.audiobook.label.LabelCancel;
import com.github.enerccio.marginalia.extensions.audiobook.label.LabelWatch;
import com.github.enerccio.marginalia.extensions.audiobook.translate.BookTranslation;
import com.github.enerccio.marginalia.extensions.audiobook.translate.LineTranslator;
import com.github.enerccio.marginalia.extensions.audiobook.translate.SourceLine;
import com.github.enerccio.marginalia.extensions.reallangtranslator.ReallangTranslatorExtension;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/** The Real Language Translator is another extension that comes and goes. */
class RealLanguageBridgeTest {

    private static final BookTranslation GERMAN = new BookTranslation("g", "Deutsch", "German", "Latin");

    private final List<OsgiService.LoadedExtension> loaded = new ArrayList<>();
    private final RealLanguageBridge bridge = new RealLanguageBridge((OsgiService) Proxy.newProxyInstance(getClass().getClassLoader(), new Class<?>[]{OsgiService.class},
            (proxy, method, args) -> {
                if (method.getName().equals("getLoadedExtensions")) {
                    return loaded;
                }
                throw new UnsupportedOperationException(method.getName());
            }));

    @Test
    void withoutTheTranslatorThereIsNothingToChoose() throws Exception {
        assertFalse(bridge.isAvailable());
        assertEquals(List.of(), bridge.languages());
        assertFalse(new RealLanguageBridge(null).isAvailable());
        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> bridge.translator(new Manuscript(), GERMAN).translate(List.of(), List.of(new SourceLine(0, "One.", null))));
        assertTrue(e.getMessage().contains("not loaded"));
    }

    @Test
    void itIsFoundWhenItIsLoadedAndGoneWhenItIsNot() throws Exception {
        loaded.add(new OsgiService.LoadedExtension(null, new ReallangTranslatorExtension()));
        assertTrue(bridge.isAvailable());
        assertEquals(List.of(GERMAN), bridge.languages());

        loaded.clear();
        assertFalse(bridge.isAvailable());
    }

    @Test
    void theLinesGoWithTheirSpeakersAndTheLinesBeforeThem() throws Exception {
        ReallangTranslatorExtension translator = new ReallangTranslatorExtension();
        loaded.add(new OsgiService.LoadedExtension(null, translator));
        List<String> heard = new ArrayList<>();
        LabelWatch.Listener listener = new LabelWatch.Listener() {
            @Override
            public void window(int from, int to, int total) {
            }

            @Override
            public void chunk(boolean reasoning, String text) {
                heard.add(text);
            }
        };

        List<String> texts = LabelWatch.during(listener, () -> bridge.translator(new Manuscript(), GERMAN).translate(
                List.of(new LineTranslator.Before(new SourceLine(0, "Before.", null), "Vorher.")), List.of(new SourceLine(1, "One.", "Marta"))));

        assertEquals(List.of("g:One."), texts);
        assertEquals(List.of(Map.of("text", "Before.", "speaker", "", "translation", "Vorher.")), translator.before);
        assertEquals(List.of(Map.of("text", "One.", "speaker", "Marta")), translator.lines);
        assertEquals(List.of("[1] ..."), heard);
    }

    @Test
    void aStoppedRequestIsAStoppedJob() {
        loaded.add(new OsgiService.LoadedExtension(null, new ReallangTranslatorExtension()));

        assertThrows(LabelCancel.Stopped.class, () -> LabelCancel.during(() -> true,
                () -> bridge.translator(new Manuscript(), GERMAN).translate(List.of(), List.of(new SourceLine(1, "One.", null)))));
    }
}
