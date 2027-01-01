package com.github.enerccio.marginalia.extensions;

import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Where an extension that keeps the <b>characters of a book</b> offers them to the application and to other extensions: their exact
 * names, and a line that says who they are. The application has no characters of its own; the Character Tracker registers its.
 * <p>
 * Who needs them: the names of the planned scenes and of the turn details of the Converter are matched with them
 * ({@link com.github.enerccio.marginalia.domain.service.CharacterNamesService}), and the Converter tells its model to use them.
 * <p>
 * Extensions register a {@link Provider} when they are loaded and call {@link #unregisterAll} in {@code onExtensionUnload}. A provider
 * that fails is logged and its characters are left out.
 */
public class StoryCharactersRegistry {

    private static final Logger log = LoggerFactory.getLogger(StoryCharactersRegistry.class);

    /**
     * A character of a book.
     *
     * @param name        the name as the story is to use it
     * @param description who the character is, in a line; empty for none
     */
    public record StoryCharacter(String name, String description) {
    }

    /** Says which characters a book has. */
    public interface Provider {

        /** @return the characters of the book as they are stored now, empty or {@code null} for none */
        List<StoryCharacter> characters(Manuscript book) throws Exception;
    }

    // registration order is the order of the characters
    private final Map<Provider, String> providers = new LinkedHashMap<>();

    /**
     * Adds a provider.
     *
     * @param owner who registers it, the symbolic name of the bundle of an extension; see {@link #unregisterAll}
     */
    public synchronized void register(String owner, Provider provider) {
        Objects.requireNonNull(owner, "owner");
        Objects.requireNonNull(provider, "provider");
        providers.put(provider, owner);
    }

    public synchronized void unregister(Provider provider) {
        providers.remove(provider);
    }

    /** Removes the providers an owner registered. */
    public synchronized void unregisterAll(String owner) {
        providers.values().removeIf(registered -> Objects.equals(registered, owner));
    }

    /** Whether any extension keeps characters (what needs them is not offered otherwise). */
    public synchronized boolean isActive() {
        return !providers.isEmpty();
    }

    private synchronized List<Provider> registered() {
        return new ArrayList<>(providers.keySet());
    }

    /** The characters of the book, each name once (the first provider wins), texts in one line; those without a name are left out. */
    public List<StoryCharacter> characters(Manuscript book) {
        Map<String, StoryCharacter> characters = new LinkedHashMap<>();
        for (Provider provider : registered()) {
            try {
                List<StoryCharacter> found = provider.characters(book);
                if (found == null) {
                    continue;
                }
                for (StoryCharacter character : found) {
                    String name = StringUtils.normalizeSpace(StringUtils.defaultString(character.name()));
                    if (!name.isEmpty()) {
                        characters.putIfAbsent(name, new StoryCharacter(name,
                                StringUtils.normalizeSpace(StringUtils.defaultString(character.description()))));
                    }
                }
            } catch (Exception | LinkageError e) {
                log.warn("An extension could not give the characters of a book, they are left out: {}", e.getMessage(), e);
            }
        }
        return new ArrayList<>(characters.values());
    }

    /** The characters as a prompt lists them, one per line: {@code - name: description}. Empty when the book has none. */
    public String describe(Manuscript book) {
        return describe(characters(book));
    }

    public static String describe(List<StoryCharacter> characters) {
        return String.join("\n", characters.stream()
                .map(c -> "- " + c.name() + (c.description().isEmpty() ? "" : ": " + c.description())).toList());
    }
}
