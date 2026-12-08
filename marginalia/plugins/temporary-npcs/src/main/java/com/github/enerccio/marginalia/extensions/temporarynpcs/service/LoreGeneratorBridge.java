package com.github.enerccio.marginalia.extensions.temporarynpcs.service;

import com.github.enerccio.llm.commons.domain.service.OsgiService;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.function.Consumer;

/**
 * Opens the window of the Lore Generator plugin for the text of an NPC. The Lore Generator is another bundle that can be missing,
 * or unloaded and installed again, so it is found among the loaded extensions at every call by the name of its class and called by
 * reflection ({@code LoreGeneratorExtension.openGenerator}), with types of the JDK and of the application only.
 */
public class LoreGeneratorBridge {

    static final String EXTENSION = "com.github.enerccio.marginalia.extensions.loregenerator.LoreGeneratorExtension";
    static final String METHOD = "openGenerator";

    private final OsgiService osgiService;

    public LoreGeneratorBridge(OsgiService osgiService) {
        this.osgiService = osgiService;
    }

    /** Whether the Lore Generator is loaded (and has the method). */
    public boolean isAvailable() {
        Object generator = generator();
        return generator != null && method(generator) != null;
    }

    /**
     * Opens the Lore Generator for the NPC; on the UI thread.
     *
     * @param onText gets the text the author takes from the window
     * @return false when the book has no lorebook (nothing is opened)
     * @throws IllegalStateException when the Lore Generator is not loaded
     */
    public boolean open(Manuscript book, String name, String text, Consumer<String> onText) throws Exception {
        Object generator = generator();
        Method method = generator == null ? null : method(generator);
        if (method == null) {
            throw new IllegalStateException("The Lore Generator is not loaded");
        }
        try {
            return Boolean.TRUE.equals(method.invoke(generator, book, name, text, onText));
        } catch (InvocationTargetException e) {
            if (e.getCause() instanceof Exception cause) {
                throw cause;
            }
            throw e;
        }
    }

    private static Method method(Object generator) {
        try {
            return generator.getClass().getMethod(METHOD, Manuscript.class, String.class, String.class, Consumer.class);
        } catch (NoSuchMethodException e) {
            // an older Lore Generator
            return null;
        }
    }

    /** The loaded Lore Generator extension, found again at every call. */
    private Object generator() {
        if (osgiService == null) {
            return null;
        }
        return osgiService.getLoadedExtensions().stream().map(OsgiService.LoadedExtension::extension)
                .filter(extension -> EXTENSION.equals(extension.getClass().getName())).findFirst().orElse(null);
    }
}
