package com.github.enerccio.marginalia.extensions.mangagenerator.comic.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Stream;

/** A step of the work on a panel, a sheet or a page. The long texts are in a file of their own: these are read with the book. */
public class LogEntry {

    public enum Kind {
        PLAN, POSES, STEPS, DRAW, ADD_A_CHARACTER, CORRECT, CHECK, TEXTS, DESCRIBE,
        /** A picture that came from elsewhere: uploaded, or turned into monochrome. */
        OTHER
    }

    /** What followed from a check. */
    public enum Verdict {
        GOOD, CORRECT, DRAW_AGAIN,
        /** No more tries, this picture stays. */
        STAYS,
        /** No more tries, a picture before this one was better. */
        EARLIER_STAYS
    }

    /** So many steps are kept for each panel and sheet. */
    public static final int MAX = 60;

    public String id = UUID.randomUUID().toString();
    public Kind kind;
    /** When it was over, in milliseconds. */
    public long at;
    /** The picture that was drawn, or looked at; null for none. */
    public String picture;
    /** The pictures that were sent along. */
    public List<String> references = new ArrayList<>();
    /** The part that was drawn again, null for the whole picture. */
    public String mask;
    /** The resource with the {@link LogDetails}. */
    public String details;
    public Verdict verdict;
    public List<String> problems = new ArrayList<>();
    public boolean failed;

    /** The resources it needs. */
    public Stream<String> resources() {
        return Stream.concat(references.stream(), Stream.of(picture == null ? "" : picture, mask == null ? "" : mask, details == null ? "" : details))
                .filter(uuid -> Objects.nonNull(uuid) && !uuid.isEmpty());
    }

    /** The last check of the picture, null when there is none. */
    static LogEntry lastCheck(List<LogEntry> log, String picture) {
        return log.stream().filter(entry -> entry.kind == Kind.CHECK && entry.verdict != null && picture.equals(entry.picture)).reduce((_, last) -> last).orElse(null);
    }

    /** Makes sure that the picture can be chosen again when another one takes its place. */
    static void keep(List<LogEntry> log, String picture) {
        if (picture != null && log.stream().noneMatch(entry -> picture.equals(entry.picture))) {
            LogEntry entry = new LogEntry();
            entry.kind = Kind.OTHER;
            entry.at = System.currentTimeMillis();
            entry.picture = picture;
            add(log, entry);
        }
    }

    public static void add(List<LogEntry> log, LogEntry entry) {
        log.add(entry);
        while (log.size() > MAX) {
            log.removeFirst();
        }
    }
}
