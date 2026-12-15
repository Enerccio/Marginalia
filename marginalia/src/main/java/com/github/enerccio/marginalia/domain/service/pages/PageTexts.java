package com.github.enerccio.marginalia.domain.service.pages;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * The values of a page ({@code Page}) as they are stored, and the pieces of its text the lists and the assistants show,
 * pure logic.
 */
public final class PageTexts {

    public static final int MAX_TITLE = PageLinks.MAX_TITLE;
    public static final int MAX_CONTENT = 100_000;
    public static final int MAX_TAGS = 20;
    public static final int MAX_TAG = 40;

    private PageTexts() {
    }

    /**
     * The title as it is stored: without the spaces around it.
     *
     * @throws IllegalArgumentException when it is empty, too long or has a bracket, a bar or a line break (a link could not
     *                                  name it)
     */
    public static String cleanTitle(String title) {
        String clean = title == null ? "" : title.strip();
        if (clean.isEmpty()) {
            throw new IllegalArgumentException("The title is required");
        }
        if (clean.length() > MAX_TITLE) {
            throw new IllegalArgumentException("The title is at most " + MAX_TITLE + " characters");
        }
        if (clean.indexOf('[') >= 0 || clean.indexOf(']') >= 0 || clean.indexOf('|') >= 0 || clean.indexOf('\n') >= 0
                || clean.indexOf('\r') >= 0) {
            throw new IllegalArgumentException("The title can't have brackets, a bar or line breaks, [[links]] could not name it");
        }
        return clean;
    }

    /**
     * The text a page holds.
     *
     * @throws IllegalArgumentException when it is longer than {@link #MAX_CONTENT}
     */
    public static String cleanContent(String content) {
        String clean = content == null ? "" : content;
        if (clean.length() > MAX_CONTENT) {
            throw new IllegalArgumentException("A page is at most " + MAX_CONTENT + " characters");
        }
        return clean;
    }

    /** The tags of a comma (or line) separated text, stripped, without the empty ones and the repeated ones. */
    public static List<String> parseTags(String text) {
        return text == null ? List.of() : cleanTags(Arrays.asList(text.split("[,\\r\\n]")));
    }

    /**
     * Strips the tags and drops the empty ones and the repeated ones (ignoring the case).
     *
     * @throws IllegalArgumentException when there are too many or one is too long
     */
    public static List<String> cleanTags(Collection<String> tags) {
        Map<String, String> clean = new LinkedHashMap<>();
        for (String tag : tags) {
            String stripped = tag == null ? "" : tag.strip();
            if (stripped.isEmpty()) {
                continue;
            }
            if (stripped.length() > MAX_TAG) {
                throw new IllegalArgumentException("A tag is at most " + MAX_TAG + " characters");
            }
            clean.putIfAbsent(stripped.toLowerCase(Locale.ROOT), stripped);
        }
        if (clean.size() > MAX_TAGS) {
            throw new IllegalArgumentException("A page has at most " + MAX_TAGS + " tags");
        }
        return new ArrayList<>(clean.values());
    }

    /** A short piece of the text around the first place it contains the query, the start of the text when it does not. */
    public static String snippet(String content, String query, int length) {
        String text = content == null ? "" : content.replaceAll("\\s+", " ").strip();
        int at = query == null || query.isBlank() ? -1 : text.toLowerCase(Locale.ROOT).indexOf(query.strip().toLowerCase(Locale.ROOT));
        int start = Math.max(0, at < 0 ? 0 : at - length / 4);
        if (start > 0) {
            // do not cut a word in half
            int space = text.indexOf(' ', start);
            start = space < 0 || space > start + 20 ? start : space + 1;
        }
        String piece = text.substring(Math.min(start, text.length()), Math.min(text.length(), start + length));
        return (start > 0 ? "..." : "") + piece + (start + length < text.length() ? "..." : "");
    }

    /** The first line of the text that is not empty or a Markdown heading mark alone, cut to {@code length}. */
    public static String firstLine(String content, int length) {
        if (content == null) {
            return "";
        }
        for (String line : content.split("\\R")) {
            String stripped = line.strip().replaceFirst("^#{1,6}\\s*", "");
            if (!stripped.isEmpty()) {
                return stripped.length() > length ? stripped.substring(0, length - 1) + "…" : stripped;
            }
        }
        return "";
    }

    /** The text after a replacement and how many pieces were replaced. */
    public record Replacement(String content, int count) {
    }

    /**
     * Replaces the piece {@code find} of the text with {@code replace}, exactly as written (the case matters).
     *
     * @param all replace every occurrence; otherwise {@code find} must occur exactly once
     * @throws IllegalArgumentException when {@code find} is empty or not there, or is there more than once and {@code all} is
     *                                  false
     */
    public static Replacement replace(String content, String find, String replace, boolean all) {
        String text = content == null ? "" : content;
        if (find == null || find.isEmpty()) {
            throw new IllegalArgumentException("Give the text to replace");
        }
        String with = replace == null ? "" : replace;
        int first = text.indexOf(find);
        if (first < 0) {
            throw new IllegalArgumentException("The text to replace is not in the page, it has to be exactly as written there");
        }
        int count = 1;
        for (int at = text.indexOf(find, first + find.length()); at >= 0; at = text.indexOf(find, at + find.length())) {
            count++;
        }
        if (count > 1 && !all) {
            throw new IllegalArgumentException("The text to replace is in the page " + count
                    + " times: include more of the text around it, or replace every one");
        }
        String result = all ? text.replace(find, with) : text.substring(0, first) + with + text.substring(first + find.length());
        return new Replacement(result, count);
    }
}
