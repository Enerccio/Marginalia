package com.github.enerccio.marginalia.extensions.audiobook.service;

import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.service.ChatMessageService;
import com.github.enerccio.marginalia.extensions.audiobook.studio.StudioScript;
import com.github.enerccio.marginalia.extensions.audiobook.studio.StudioSegment;
import com.github.enerccio.marginalia.extensions.audiobook.studio.StudioStore;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

import java.util.Objects;

/**
 * The script of a part in its attributes, under {@code audiobook} -> {@code studio}, so it travels with the book like the audio index
 * ({@link ResourceAudioStore}) and the labels ({@link PartLabelStore}). Must be used with the request context of the user.
 */
public class PartStudioStore implements StudioStore {

    private static final String STUDIO = "studio";
    /** The scripts in the other languages of the book, by the key of the language: only the ones a person changed. */
    private static final String OTHERS = "studioOthers";
    private static final String ORIGINAL = "original";

    private final ChatMessageService messages;
    private final Gson gson = new Gson();

    public PartStudioStore(ChatMessageService messages) {
        this.messages = messages;
    }

    @Override
    public StudioScript find(String partId) {
        try {
            ChatMessage part = messages.findForUser(partId);
            if (part == null || part.getAttributes() == null || !part.getAttributes().has(ResourceAudioStore.KEY)
                    || !part.getAttributes().get(ResourceAudioStore.KEY).isJsonObject()) {
                return null;
            }
            JsonObject index = part.getAttributes().getAsJsonObject(ResourceAudioStore.KEY);
            return index.has(STUDIO) ? gson.fromJson(index.get(STUDIO), StudioScript.class) : null;
        } catch (RuntimeException e) {
            // a script that cannot be read (changed by hand, an older form) is the same as none
            return null;
        } catch (Exception e) {
            throw new IllegalStateException(e.getMessage(), e);
        }
    }

    @Override
    public StudioScript find(String partId, String languageKey) {
        StudioScript stored = StudioStore.super.find(partId, languageKey);
        if (stored != null) {
            return stored;
        }
        try {
            ChatMessage part = messages.findForUser(partId);
            if (part == null || part.getAttributes() == null || !part.getAttributes().has(ResourceAudioStore.KEY)) {
                return null;
            }
            JsonObject index = part.getAttributes().getAsJsonObject(ResourceAudioStore.KEY);
            return index.has(OTHERS) ? gson.fromJson(index.getAsJsonObject(OTHERS).get(name(languageKey)), StudioScript.class) : null;
        } catch (RuntimeException e) {
            return null;
        } catch (Exception e) {
            throw new IllegalStateException(e.getMessage(), e);
        }
    }

    private static String name(String languageKey) {
        return languageKey == null ? ORIGINAL : languageKey;
    }

    /** Before a script in another language replaces the stored one: a stored one with segments that a person changed is kept beside it. */
    private void putAway(JsonObject index, StudioScript next) {
        StudioScript stored = null;
        try {
            stored = index.has(STUDIO) ? gson.fromJson(index.get(STUDIO), StudioScript.class) : null;
        } catch (RuntimeException e) {
            // a script that cannot be read is not worth keeping
        }
        JsonObject others = index.has(OTHERS) && index.get(OTHERS).isJsonObject() ? index.getAsJsonObject(OTHERS) : new JsonObject();
        others.remove(name(next.languageKey()));
        if (stored != null && !Objects.equals(stored.languageKey(), next.languageKey()) && stored.segments().stream().anyMatch(StudioSegment::locked)) {
            others.add(name(stored.languageKey()), gson.toJsonTree(stored));
        }
        if (others.isEmpty()) {
            index.remove(OTHERS);
        } else {
            index.add(OTHERS, others);
        }
    }

    @Override
    public void put(String partId, StudioScript script) {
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
            putAway(index, script);
            index.add(STUDIO, gson.toJsonTree(script));
            part.getAttributes().add(ResourceAudioStore.KEY, index);
            ResourceAudioStore.writeIndex(messages, part, STUDIO, OTHERS);
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalStateException(e.getMessage(), e);
        }
    }
}
