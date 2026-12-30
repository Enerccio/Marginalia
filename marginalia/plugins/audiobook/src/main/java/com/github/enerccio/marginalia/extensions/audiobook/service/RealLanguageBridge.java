package com.github.enerccio.marginalia.extensions.audiobook.service;

import com.github.enerccio.llm.commons.domain.service.OsgiService;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.extensions.audiobook.label.LabelCancel;
import com.github.enerccio.marginalia.extensions.audiobook.label.LabelWatch;
import com.github.enerccio.marginalia.extensions.audiobook.translate.BookTranslation;
import com.github.enerccio.marginalia.extensions.audiobook.translate.LineTranslator;
import com.github.enerccio.marginalia.extensions.audiobook.translate.SourceLine;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;

/**
 * The way to the Real Language Translator, which translates the lines before they are spoken. It is another bundle that can be missing, stopped or loaded
 * later, so it is found among the loaded extensions at every call by the name of its class and called by reflection, with types of the JDK and the
 * application only. Its languages, its model and its glossary are the ones the user set up there.
 */
public class RealLanguageBridge {

    static final String EXTENSION = "com.github.enerccio.marginalia.extensions.reallangtranslator.ReallangTranslatorExtension";

    private final OsgiService osgiService;

    public RealLanguageBridge(OsgiService osgiService) {
        this.osgiService = osgiService;
    }

    /** Whether the translator is loaded and can translate lines (an older one can't). */
    public boolean isAvailable() {
        Object translator = translator();
        if (translator == null) {
            return false;
        }
        try {
            translator.getClass().getMethod("lineLanguages");
            return true;
        } catch (NoSuchMethodException e) {
            return false;
        }
    }

    /** Tells {@code listener} of every extension that is loaded or unloaded; it is held weakly and called on another thread than the page's. */
    public void addListener(OsgiService.ExtensionListener listener) {
        if (osgiService != null) {
            osgiService.addExtensionListener(listener);
        }
    }

    public void removeListener(OsgiService.ExtensionListener listener) {
        if (osgiService != null) {
            osgiService.removeExtensionListener(listener);
        }
    }

    /** The languages of the user, none without the translator. For the current user. */
    @SuppressWarnings("unchecked")
    public List<BookTranslation> languages() throws Exception {
        if (!isAvailable()) {
            return List.of();
        }
        List<Map<String, String>> languages = (List<Map<String, String>>) call("lineLanguages", new Class<?>[0]);
        return languages.stream().map(language -> new BookTranslation(language.get("id"), language.get("name"), language.get("tongue"), language.get("script"))).toList();
    }

    /**
     * The translator of the lines of a book. The request ends when the work of the thread is stopped ({@link LabelCancel}), and who watches the labelling of
     * the thread ({@link LabelWatch}) sees what the model writes.
     */
    @SuppressWarnings("unchecked")
    public LineTranslator translator(Manuscript book, BookTranslation language) {
        return (previous, lines) -> {
            LabelWatch.Listener watch = LabelWatch.current();
            BooleanSupplier stop = LabelCancel.current();
            BiConsumer<Boolean, String> chunks = watch == null ? null : watch::chunk;
            List<Map<String, String>> context = new ArrayList<>();
            for (LineTranslator.Before earlier : previous) {
                Map<String, String> line = line(earlier.line());
                if (earlier.translation() != null) {
                    line.put("translation", earlier.translation());
                }
                context.add(line);
            }
            try {
                return (List<String>) call("translateLines", new Class<?>[]{Manuscript.class, String.class, List.class, List.class, BooleanSupplier.class, BiConsumer.class},
                        book, language.id(), context, lines.stream().map(RealLanguageBridge::line).toList(), stop, chunks);
            } catch (CancellationException e) {
                if (LabelCancel.requested()) {
                    throw new LabelCancel.Stopped();
                }
                throw e;
            }
        };
    }

    private static Map<String, String> line(SourceLine line) {
        Map<String, String> map = new HashMap<>();
        map.put("text", line.text());
        map.put("speaker", line.speaker() == null ? "" : line.speaker());
        return map;
    }

    private Object call(String name, Class<?>[] types, Object... arguments) throws Exception {
        Object translator = translator();
        if (translator == null) {
            throw new IllegalStateException("The Real Language Translator is not loaded");
        }
        try {
            return translator.getClass().getMethod(name, types).invoke(translator, arguments);
        } catch (NoSuchMethodException e) {
            throw new IllegalStateException("The Real Language Translator that is loaded can't translate for the audiobook: update it", e);
        } catch (InvocationTargetException e) {
            throw e.getCause() instanceof Exception cause ? cause : e;
        }
    }

    private Object translator() {
        if (osgiService == null) {
            return null;
        }
        return osgiService.getLoadedExtensions().stream().map(OsgiService.LoadedExtension::extension)
                .filter(extension -> EXTENSION.equals(extension.getClass().getName())).findFirst().orElse(null);
    }
}
