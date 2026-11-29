package com.github.enerccio.marginalia.domain.service.impl;

import com.github.enerccio.llm.commons.domain.collections.Language;
import com.github.enerccio.marginalia.domain.model.WatchedPhrase;
import com.github.enerccio.marginalia.domain.model.impl.Folder;
import com.github.enerccio.marginalia.domain.service.FolderService;
import com.github.enerccio.marginalia.domain.service.PromptField;
import com.github.enerccio.marginalia.extensions.InheritedSettingValues;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Type;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The folder of a book in its backup: the {@code folder} object holds the {@code uuid} of the folder and the {@code path},
 * the folders from the top one to it, each with its name, uuid, description, language, the text settings it sets and its phrase
 * watch list. A
 * book restored from the backup goes into the folder of that uuid if the user has it, else into the folders of that path
 * (a missing one is made with the settings it had), else to the top level.
 */
final class BackupFolders {

    private static final Logger log = LoggerFactory.getLogger(BackupFolders.class);

    static final String KEY = "folder";
    /** The phrase watch list of a folder in its level of the path. */
    static final String PHRASES = "watchedPhrases";

    private static final Gson GSON = new Gson();
    private static final Type PHRASE_LIST = new TypeToken<List<WatchedPhrase>>() {
    }.getType();

    private BackupFolders() {
    }

    /**
     * @param chain the folder of the book and the folders above it, the folder of the book first (as {@code FolderService.findChain})
     */
    static void write(JsonObject backup, List<Folder> chain) {
        if (chain.isEmpty()) {
            return;
        }
        JsonArray path = new JsonArray();
        for (Folder folder : chain.reversed()) {
            JsonObject level = new JsonObject();
            level.addProperty("uuid", folder.getUuid());
            level.addProperty("name", folder.getName());
            if (StringUtils.isNotBlank(folder.getDescription())) {
                level.addProperty("description", folder.getDescription());
            }
            if (folder.getLanguage() != null) {
                level.addProperty("language", folder.getLanguage().name());
            }
            JsonObject settings = new JsonObject();
            for (PromptField field : PromptField.values()) {
                String value = field.ofFolder(folder);
                if (StringUtils.isNotBlank(value)) {
                    settings.addProperty(field.name(), value);
                }
            }
            if (!settings.isEmpty()) {
                level.add("settings", settings);
            }
            // the settings extensions added to the books, by key (kept whether the extension is loaded or not)
            JsonObject extensions = new JsonObject();
            InheritedSettingValues.all(folder).forEach(extensions::addProperty);
            if (!extensions.isEmpty()) {
                level.add("extensions", extensions);
            }
            if (!folder.getWatchedPhrases().isEmpty()) {
                level.add(PHRASES, GSON.toJsonTree(folder.getWatchedPhrases()));
            }
            path.add(level);
        }
        JsonObject folder = new JsonObject();
        folder.addProperty("uuid", chain.getFirst().getUuid());
        folder.add("path", path);
        backup.add(KEY, folder);
    }

    /**
     * The folder a book of the backup goes into, null for the top level (no folder in the backup, or its folders can't be
     * made: the book is restored anyway).
     */
    static Folder resolve(JsonObject backup, FolderService folders) {
        if (backup == null || !backup.has(KEY) || !backup.get(KEY).isJsonObject()) {
            return null;
        }
        JsonObject described = backup.getAsJsonObject(KEY);
        try {
            if (described.has("uuid") && described.get("uuid").isJsonPrimitive()) {
                Folder same = folders.findForUser(described.get("uuid").getAsString());
                if (same != null) {
                    return same;
                }
            }
            if (!described.has("path") || !described.get("path").isJsonArray()) {
                return null;
            }
            Folder current = null;
            for (JsonElement element : described.getAsJsonArray("path")) {
                if (!element.isJsonObject() || !element.getAsJsonObject().has("name")) {
                    return current;
                }
                JsonObject level = element.getAsJsonObject();
                Folder next = folders.findChild(current, level.get("name").getAsString());
                current = next != null ? next : make(level, current, folders);
            }
            return current;
        } catch (Exception e) {
            log.warn("The folder of the backup can't be found or made, restoring the book at the top level", e);
            return null;
        }
    }

    private static Folder make(JsonObject level, Folder parent, FolderService folders) throws Exception {
        String name = level.get("name").getAsString();
        Folder made = folders.create(name, parent);
        Map<PromptField, String> prompts = new EnumMap<>(PromptField.class);
        if (level.has("settings") && level.get("settings").isJsonObject()) {
            for (Map.Entry<String, JsonElement> entry : level.getAsJsonObject("settings").entrySet()) {
                try {
                    prompts.put(PromptField.valueOf(entry.getKey()), entry.getValue().getAsString());
                } catch (IllegalArgumentException ignored) {
                    // a setting this version does not know
                }
            }
        }
        Map<String, String> extensions = new LinkedHashMap<>();
        if (level.has("extensions") && level.get("extensions").isJsonObject()) {
            for (Map.Entry<String, JsonElement> entry : level.getAsJsonObject("extensions").entrySet()) {
                if (entry.getValue().isJsonPrimitive()) {
                    extensions.put(entry.getKey(), entry.getValue().getAsString());
                }
            }
        }
        Language language = null;
        if (level.has("language") && level.get("language").isJsonPrimitive()) {
            try {
                language = Language.valueOf(level.get("language").getAsString());
            } catch (IllegalArgumentException ignored) {
                // a language this version does not know: inherited
            }
        }
        String description = level.has("description") && level.get("description").isJsonPrimitive() ? level.get("description").getAsString() : null;
        Folder updated = folders.update(made, new FolderService.Details(made.getName(), description, language, prompts, null, extensions));
        Folder result = updated == null ? made : updated;
        if (level.has(PHRASES) && level.get(PHRASES).isJsonArray()) {
            try {
                List<WatchedPhrase> phrases = GSON.fromJson(level.get(PHRASES), PHRASE_LIST);
                if (phrases != null && !phrases.isEmpty()) {
                    result.setWatchedPhrases(phrases);
                    result = folders.save(result);
                }
            } catch (RuntimeException e) {
                log.warn("The phrase watch list of the folder {} in the backup can't be read", name, e);
            }
        }
        return result;
    }
}
