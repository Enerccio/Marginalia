package com.github.enerccio.marginalia.domain.service.impl;

import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.PageService;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

/**
 * The pages of a book ({@link PageService}, the namespace of the book's uuid) in its backup: the key {@code pages} of the
 * backup JSON. A backup without the key (taken before the book had pages) leaves the pages of the book as they are; one
 * with the key replaces them, the links that named the book of the backup name the restored book.
 */
final class BackupPages {

    static final String KEY = "pages";

    private BackupPages() {
    }

    /** Puts the pages into the backup, nothing when there are none. */
    static void write(JsonObject backup, JsonArray pages) {
        if (backup != null && pages != null && !pages.isEmpty()) {
            backup.add(KEY, pages);
        }
    }

    /** Gives the restored book the pages of the backup, when the backup has them. */
    static void restore(JsonObject backup, Manuscript restored, PageService pageService) throws Exception {
        if (backup == null || restored == null || !backup.has(KEY) || !backup.get(KEY).isJsonArray()) {
            return;
        }
        String oldUuid = backup.has("uuid") && backup.get("uuid").isJsonPrimitive() ? backup.get("uuid").getAsString() : null;
        pageService.importNamespace(restored.getUuid(), backup.getAsJsonArray(KEY), oldUuid);
    }
}
