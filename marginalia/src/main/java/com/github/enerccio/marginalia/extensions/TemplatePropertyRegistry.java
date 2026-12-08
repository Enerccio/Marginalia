package com.github.enerccio.marginalia.extensions;

import com.github.enerccio.marginalia.domain.model.impl.Manuscript;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

/**
 * Template values that extensions add to every template of a book: {@code {{name}}} in a prompt template, a lore entry or a summary
 * template renders what the extension computes for the book (the Temporary NPCs plugin adds {@code {{temporary-npcs}}}). A
 * {@link com.github.enerccio.marginalia.domain.templates.StoryTemplateContext} asks for the value the first time a template of its
 * render reads the name, once per render; a template rendered without a book (a sample, a check of the template) gets an empty text.
 * The template editors list the names with their descriptions and do not warn about them.
 * <p>
 * Static, like the macros: a context is created with {@code new} anywhere. An extension registers its names in
 * {@code onExtensionLoad} and removes them with {@link #unregister(String)} in {@code onExtensionUnload}.
 */
public final class TemplatePropertyRegistry {

    /** Computes the value of a property for a book. */
    @FunctionalInterface
    public interface Provider {
        /**
         * @param book the book the template is rendered for, as the render has it
         * @return the value, usually a text; null renders as nothing
         */
        Object value(Manuscript book) throws Exception;
    }

    /**
     * One property.
     *
     * @param owner       who registered it (the extension), for {@link #unregister(String)}
     * @param name        the name templates use, without the braces
     * @param description what the hints of the template editors show, in the language of the user (asked for when shown)
     * @param provider    what computes the value
     */
    public record Property(String owner, String name, Supplier<String> description, Provider provider) {
    }

    private static final Map<String, Property> PROPERTIES = new ConcurrentHashMap<>();

    private TemplatePropertyRegistry() {
    }

    /**
     * Adds a property, or replaces the one of the same name.
     *
     * @throws IllegalArgumentException when the name is not a letter followed by letters, digits, dashes and underscores
     */
    public static void register(String owner, String name, Supplier<String> description, Provider provider) {
        Objects.requireNonNull(owner, "owner");
        Objects.requireNonNull(provider, "provider");
        if (name == null || !name.matches("[A-Za-z][A-Za-z0-9_-]*")) {
            throw new IllegalArgumentException("Not a template name: " + name);
        }
        PROPERTIES.put(name, new Property(owner, name, description == null ? () -> "" : description, provider));
    }

    /** Removes every property of the owner. */
    public static void unregister(String owner) {
        PROPERTIES.values().removeIf(property -> property.owner().equals(owner));
    }

    /** The property of that name, null when no extension added one. */
    public static Property find(String name) {
        return name == null ? null : PROPERTIES.get(name);
    }

    /** All the properties, ordered by name. */
    public static List<Property> all() {
        List<Property> result = new ArrayList<>(PROPERTIES.values());
        result.sort((a, b) -> a.name().compareTo(b.name()));
        return result;
    }
}
