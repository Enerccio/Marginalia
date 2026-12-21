package com.github.enerccio.marginalia.domain.service;

import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.model.LoreSection;
import com.github.enerccio.marginalia.domain.model.LoreSections;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.util.ArrayList;
import java.util.List;
import java.util.function.UnaryOperator;

/**
 * The content of a lorebook entry in the JSON of exports, backups and working copies. {@code payload} is always the whole
 * text (the sections one after another), so a reader that knows no sections gets the content; {@code sections} (name,
 * rating, content) and the {@code rating} of the entry are written only when the entry has more than one section or a
 * rating, and win over {@code payload} when they are read.
 */
public final class LoreSectionsJson {

    private LoreSectionsJson() {
    }

    /** Puts the content and the rating of the entry into its object. */
    public static void write(JsonObject entryObj, LorebookEntry entry) {
        entryObj.addProperty("payload", entry.getText(null));
        if (entry.getRating() != null) {
            entryObj.addProperty("rating", entry.getRating().name());
        }
        if (isPlain(entry)) {
            return;
        }
        JsonArray sections = new JsonArray();
        for (LoreSection section : entry.getSections()) {
            JsonObject obj = new JsonObject();
            obj.addProperty("name", section.getName());
            if (section.getRating() != null) {
                obj.addProperty("rating", section.getRating().name());
            }
            obj.addProperty("content", section.getContent());
            sections.add(obj);
        }
        entryObj.add("sections", sections);
    }

    /** Sets the content and the rating of the entry from its object. */
    public static void read(JsonObject entryObj, LorebookEntry entry) {
        entry.setRating(ContentRating.parse(string(entryObj, "rating")));
        JsonElement sections = entryObj.get("sections");
        if (sections != null && sections.isJsonArray()) {
            entry.setSections(sections(sections.getAsJsonArray()));
        } else {
            entry.setPayload(string(entryObj, "payload"));
        }
    }

    /** The sections of a {@code sections} array. */
    public static LoreSections sections(JsonArray array) {
        LoreSections sections = new LoreSections();
        for (JsonElement element : array) {
            if (!element.isJsonObject()) {
                continue;
            }
            JsonObject obj = element.getAsJsonObject();
            String name = string(obj, "name");
            sections.add(new LoreSection(sections.freeName(name), ContentRating.parse(string(obj, "rating")), string(obj, "content")));
        }
        return sections;
    }

    /** All the texts of the content in the object: the payload and every section (for the images they show). */
    public static List<String> texts(JsonObject entryObj) {
        List<String> texts = new ArrayList<>();
        String payload = string(entryObj, "payload");
        if (payload != null) {
            texts.add(payload);
        }
        JsonElement sections = entryObj.get("sections");
        if (sections != null && sections.isJsonArray()) {
            for (JsonElement element : sections.getAsJsonArray()) {
                if (element.isJsonObject() && string(element.getAsJsonObject(), "content") != null) {
                    texts.add(string(element.getAsJsonObject(), "content"));
                }
            }
        }
        return texts;
    }

    /** Changes every text of the content in the object (the payload and every section). */
    public static void rewrite(JsonObject entryObj, UnaryOperator<String> change) {
        String payload = string(entryObj, "payload");
        if (payload != null) {
            String changed = change.apply(payload);
            if (!changed.equals(payload)) {
                entryObj.addProperty("payload", changed);
            }
        }
        JsonElement sections = entryObj.get("sections");
        if (sections != null && sections.isJsonArray()) {
            for (JsonElement element : sections.getAsJsonArray()) {
                if (!element.isJsonObject()) {
                    continue;
                }
                String content = string(element.getAsJsonObject(), "content");
                if (content != null) {
                    String changed = change.apply(content);
                    if (!changed.equals(content)) {
                        element.getAsJsonObject().addProperty("content", changed);
                    }
                }
            }
        }
    }

    /** Whether the content is one unnamed section without a rating (or none), the content of an entry without sections. */
    public static boolean isPlain(LorebookEntry entry) {
        LoreSections sections = entry.getSections();
        return sections.isEmpty() || sections.size() == 1 && LoreSection.UNNAMED.equals(sections.getFirst().getName())
                && sections.getFirst().getRating() == null;
    }

    private static String string(JsonObject obj, String key) {
        JsonElement element = obj.get(key);
        return element == null || element.isJsonNull() || !element.isJsonPrimitive() ? null : element.getAsString();
    }
}
