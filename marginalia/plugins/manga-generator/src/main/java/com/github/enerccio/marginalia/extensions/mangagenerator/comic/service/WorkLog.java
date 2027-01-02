package com.github.enerccio.marginalia.extensions.mangagenerator.comic.service;

import com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLog;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicData;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.LogDetails;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.LogEntry;
import com.google.gson.Gson;

import java.security.MessageDigest;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Writes down what a run does, for the author to look at. What goes wrong here never ends the run. */
class WorkLog {

    /** The log of a panel, a sheet or a page; null when it is not there any more. */
    interface Where {
        List<LogEntry> in(ComicData data);
    }

    private final ComicRunner.Store store;
    private final boolean on;
    private final Gson gson = new Gson();
    /** The pictures of this run by their hash: a sheet is sent with every panel. */
    private final Map<String, String> known = new HashMap<>();

    WorkLog(ComicRunner.Store store, boolean on) {
        this.store = store;
        this.on = on;
    }

    /** Picture bytes that are stored under this uuid already. */
    void knows(byte[] picture, String uuid) {
        if (on) {
            try {
                known.put(hash(picture), uuid);
            } catch (Exception e) {
                MangaGeneratorLog.get().debug("No hash: {}", e.getMessage());
            }
        }
    }

    /**
     * Adds a step.
     *
     * @return the id of the entry, null when nothing was written
     */
    String add(Where where, LogEntry entry, LogDetails details, List<byte[]> references, byte[] mask) {
        if (!on) {
            return null;
        }
        try {
            ComicData data = store.load();
            if (where.in(data) == null) {
                return null;
            }
            for (byte[] reference : references) {
                entry.references.add(stored(data, reference));
            }
            entry.mask = mask == null ? null : stored(data, mask);
            entry.details = store.storeText(gson.toJson(details));
            entry.at = System.currentTimeMillis();
            store.update(current -> {
                List<LogEntry> log = where.in(current);
                if (log != null) {
                    LogEntry.add(log, entry);
                }
            });
            return entry.id;
        } catch (Exception e) {
            MangaGeneratorLog.get().warn("The log could not be written: {}", e.getMessage(), e);
            return null;
        }
    }

    private String stored(ComicData data, byte[] picture) throws Exception {
        String hash = hash(picture);
        String uuid = known.get(hash);
        // it may have been deleted with the last thing that used it
        if (uuid == null || !data.pictures().contains(uuid)) {
            uuid = store.store(picture);
            known.put(hash, uuid);
        }
        return uuid;
    }

    private static String hash(byte[] picture) throws Exception {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(picture));
    }

    /** Notes what followed from a check; for the update that changes the panel. */
    static void conclude(List<LogEntry> log, String id, LogEntry.Verdict verdict, List<String> problems) {
        if (log != null && id != null) {
            log.stream().filter(entry -> Objects.equals(entry.id, id)).forEach(entry -> {
                entry.verdict = verdict;
                entry.problems = List.copyOf(problems);
            });
        }
    }
}
