package com.github.enerccio.marginalia.extensions.audiobook.service;

import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.service.ChatMessageService;
import com.github.enerccio.marginalia.extensions.audiobook.translate.TranslationStore;
import com.google.gson.JsonObject;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * The translated lines of a part in its attributes, under {@code audiobook} -> {@code translations}: {@code {"<language>": {"<line>": "<text>"}}}. They travel
 * with the book like the labels ({@link PartLabelStore}); a book that is switched to another language and back finds its lines again. Must be used with the
 * request context of the user.
 */
public class PartTranslationStore implements TranslationStore {

    private static final String TRANSLATIONS = "translations";

    private final ChatMessageService messages;

    public PartTranslationStore(ChatMessageService messages) {
        this.messages = messages;
    }

    @Override
    public Map<String, String> find(String partId, String language) {
        try {
            Map<String, String> lines = new LinkedHashMap<>();
            JsonObject stored = translations(messages.findForUser(partId));
            if (stored != null && stored.has(language) && stored.get(language).isJsonObject()) {
                stored.getAsJsonObject(language).entrySet().forEach(line -> {
                    if (line.getValue().isJsonPrimitive()) {
                        lines.put(line.getKey(), line.getValue().getAsString());
                    }
                });
            }
            return lines;
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalStateException(e.getMessage(), e);
        }
    }

    @Override
    public void put(String partId, String language, Map<String, String> lines) {
        JsonObject stored = new JsonObject();
        lines.forEach(stored::addProperty);
        change(partId, translations -> translations.add(language, stored));
    }

    /** Forgets the lines of the part in the language: they are translated again the next time the part is made. */
    public void clear(String partId, String language) {
        change(partId, translations -> translations.remove(language));
    }

    /** Whether the part has lines in the language. */
    public static boolean has(ChatMessage part, String language) {
        JsonObject stored = translations(part);
        return stored != null && language != null && stored.has(language);
    }

    private void change(String partId, java.util.function.Consumer<JsonObject> change) {
        try {
            ChatMessage part = messages.findForUser(partId);
            if (part == null) {
                throw new IllegalStateException("The part is gone");
            }
            if (part.getAttributes() == null) {
                part.setAttributes(new JsonObject());
            }
            JsonObject index = part.getAttributes().has(ResourceAudioStore.KEY) && part.getAttributes().get(ResourceAudioStore.KEY).isJsonObject()
                    ? part.getAttributes().getAsJsonObject(ResourceAudioStore.KEY) : new JsonObject();
            JsonObject translations = index.has(TRANSLATIONS) && index.get(TRANSLATIONS).isJsonObject() ? index.getAsJsonObject(TRANSLATIONS) : new JsonObject();
            change.accept(translations);
            if (translations.isEmpty()) {
                index.remove(TRANSLATIONS);
            } else {
                index.add(TRANSLATIONS, translations);
            }
            part.getAttributes().add(ResourceAudioStore.KEY, index);
            ResourceAudioStore.writeIndex(messages, part, TRANSLATIONS);
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalStateException(e.getMessage(), e);
        }
    }

    private static JsonObject translations(ChatMessage part) {
        if (part == null || part.getAttributes() == null || !part.getAttributes().has(ResourceAudioStore.KEY)
                || !part.getAttributes().get(ResourceAudioStore.KEY).isJsonObject()) {
            return null;
        }
        JsonObject index = part.getAttributes().getAsJsonObject(ResourceAudioStore.KEY);
        return index.has(TRANSLATIONS) && index.get(TRANSLATIONS).isJsonObject() ? index.getAsJsonObject(TRANSLATIONS) : null;
    }
}
