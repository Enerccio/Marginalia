package com.github.enerccio.marginalia.domain.service.impl;

import com.github.enerccio.marginalia.domain.collections.FilteringMode;
import com.github.enerccio.marginalia.domain.collections.InsertionMode;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/**
 * Maps a SillyTavern world info entry onto a Marginalia lorebook entry.
 * <p>
 * SillyTavern activates an entry when one of its primary keys appears in the scanned text, optionally combined with
 * secondary keys ({@code selectiveLogic}: AND ANY, NOT ALL, NOT ANY, AND ALL). Marginalia has a single filter per
 * entry, so the keys are compiled into one expression:
 * <ul>
 *     <li>a single plain key (case-insensitive, not whole-word) stays a readable {@link FilteringMode#TEXT} filter,</li>
 *     <li>anything else becomes a {@link FilteringMode#REGEX} of lookaheads, e.g. primary keys a, b and AND ALL
 *     secondary keys c, d give {@code (?s)^(?=.*(?:a|b))(?=.*c)(?=.*d)}.</li>
 * </ul>
 * Keys written as {@code /pattern/flags} are regular expressions in SillyTavern and are kept as such. Case-sensitive
 * and whole-word matching are inlined into the expression, because Marginalia matches case-insensitively.
 * <p>
 * Entries without primary keys and {@code constant} entries get no filter, so they are always active.
 */
public final class SillyTavernEntryConverter {

    /**
     * SillyTavern {@code selectiveLogic} values.
     */
    static final int AND_ANY = 0;
    static final int NOT_ALL = 1;
    static final int NOT_ANY = 2;
    static final int AND_ALL = 3;

    /**
     * SillyTavern {@code position} values that are inserted near the end of the prompt: author's note top/bottom and
     * at depth. Everything else (before/after character definitions, example messages) is background lore.
     */
    private static final int POSITION_AN_TOP = 2;
    private static final int POSITION_AN_BOTTOM = 3;
    private static final int POSITION_AT_DEPTH = 4;

    private static final Pattern REGEX_KEY = Pattern.compile("^/(.+)/([a-z]*)$", Pattern.DOTALL);

    public record Filter(String filtering, FilteringMode mode) {
    }

    private SillyTavernEntryConverter() {
    }

    /**
     * The world info file as JSON.
     *
     * @throws IllegalArgumentException when it is empty or has no {@code entries}
     */
    public static JsonObject parse(Gson gson, String json) {
        if (StringUtils.isBlank(json)) {
            throw new IllegalArgumentException("JSON content cannot be empty");
        }
        JsonObject root = gson.fromJson(json, JsonObject.class);
        if (root == null) {
            throw new IllegalArgumentException("JSON content cannot be empty");
        }
        if (!root.has("entries")) {
            throw new IllegalArgumentException("Format invalid");
        }
        return root;
    }

    /**
     * The entries of a world info file (an object keyed by uid or a list), sorted by uid.
     */
    public static List<JsonObject> entries(JsonObject root) {
        JsonElement entriesElement = root.get("entries");
        List<JsonObject> entries = new ArrayList<>();
        if (entriesElement == null) {
            return entries;
        }
        if (entriesElement.isJsonObject()) {
            for (Map.Entry<String, JsonElement> entry : entriesElement.getAsJsonObject().entrySet()) {
                if (entry.getValue() != null && entry.getValue().isJsonObject()) {
                    entries.add(entry.getValue().getAsJsonObject());
                }
            }
        } else if (entriesElement.isJsonArray()) {
            for (JsonElement item : entriesElement.getAsJsonArray()) {
                if (item != null && item.isJsonObject()) {
                    entries.add(item.getAsJsonObject());
                }
            }
        }
        entries.sort(Comparator.comparingInt(entry -> {
            Integer uid = integer(entry, "uid");
            return uid == null ? 0 : uid;
        }));
        return entries;
    }

    /**
     * The keys of an entry: a list, or one string of comma separated keys.
     */
    public static List<String> keys(JsonObject entry, String field) {
        List<String> keys = new ArrayList<>();
        JsonElement elem = entry == null ? null : entry.get(field);
        if (elem == null || elem.isJsonNull()) {
            return keys;
        }
        if (elem.isJsonArray()) {
            for (JsonElement item : elem.getAsJsonArray()) {
                if (item != null && item.isJsonPrimitive() && StringUtils.isNotBlank(item.getAsString())) {
                    keys.add(item.getAsString().trim());
                }
            }
        } else if (elem.isJsonPrimitive()) {
            for (String part : elem.getAsString().split(",")) {
                if (StringUtils.isNotBlank(part)) {
                    keys.add(part.trim());
                }
            }
        }
        return keys;
    }

    /**
     * Names worth offering to rename: the titles of the entries, their plain primary keys and the character names of
     * their character filters, each once, in the order they come.
     */
    public static List<String> names(JsonObject root) {
        Set<String> seen = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        List<String> names = new ArrayList<>();
        for (JsonObject entry : entries(root)) {
            List<String> candidates = new ArrayList<>();
            String comment = string(entry, "comment");
            if (StringUtils.isNotBlank(comment)) {
                candidates.add(comment.trim());
            }
            keys(entry, "key").stream().filter(key -> !REGEX_KEY.matcher(key).matches()).forEach(candidates::add);
            JsonElement characterFilter = entry.get("characterFilter");
            if (characterFilter != null && characterFilter.isJsonObject()) {
                candidates.addAll(keys(characterFilter.getAsJsonObject(), "names"));
            }
            for (String candidate : candidates) {
                if (seen.add(candidate)) {
                    names.add(candidate);
                }
            }
        }
        return names;
    }

    public static String name(JsonObject entry, List<String> primaryKeys, String fallback) {
        String comment = string(entry, "comment");
        if (StringUtils.isNotBlank(comment)) {
            return comment.trim();
        }
        if (!primaryKeys.isEmpty()) {
            return primaryKeys.getFirst();
        }
        return fallback;
    }

    public static int order(JsonObject entry) {
        JsonElement order = entry.get("order");
        if (order == null || order.isJsonNull()) {
            return 100;
        }
        try {
            return order.getAsInt();
        } catch (Exception e) {
            return 100;
        }
    }

    public static boolean enabled(JsonObject entry) {
        return !bool(entry, "disable", false);
    }

    public static InsertionMode insertionMode(JsonObject entry) {
        Integer position = integer(entry, "position");
        if (position != null && (position == POSITION_AN_TOP || position == POSITION_AN_BOTTOM || position == POSITION_AT_DEPTH)) {
            return InsertionMode.BEFORE_USER_PROMPT;
        }
        return InsertionMode.IN_LORE_BLOCK;
    }

    /**
     * @return filter for the entry, {@code null} when the entry is always active
     */
    public static Filter filter(JsonObject entry, List<String> primaryKeys, List<String> secondaryKeys) {
        if (bool(entry, "constant", false) || primaryKeys.isEmpty()) {
            return null;
        }
        boolean caseSensitive = bool(entry, "caseSensitive", false);
        boolean wholeWords = bool(entry, "matchWholeWords", false);
        boolean selective = bool(entry, "selective", true);
        List<String> secondary = selective ? secondaryKeys : List.of();

        if (primaryKeys.size() == 1 && secondary.isEmpty() && !caseSensitive && !wholeWords
                && !REGEX_KEY.matcher(primaryKeys.getFirst()).matches()) {
            return new Filter(primaryKeys.getFirst(), FilteringMode.TEXT);
        }

        StringBuilder regex = new StringBuilder("(?s)");
        if (wholeWords) {
            // \w also covers non-ASCII letters
            regex.append("(?U)");
        }
        if (caseSensitive) {
            regex.append("(?-i)");
        }
        regex.append('^');
        regex.append("(?=.*").append(anyOf(primaryKeys, wholeWords)).append(')');
        if (!secondary.isEmpty()) {
            int logic = integer(entry, "selectiveLogic") == null ? AND_ANY : integer(entry, "selectiveLogic");
            switch (logic) {
                case NOT_ALL -> regex.append("(?!").append(allOf(secondary, wholeWords)).append(')');
                case NOT_ANY -> regex.append("(?!.*").append(anyOf(secondary, wholeWords)).append(')');
                case AND_ALL -> regex.append(allOf(secondary, wholeWords));
                default -> regex.append("(?=.*").append(anyOf(secondary, wholeWords)).append(')');
            }
        }
        return new Filter(regex.toString(), FilteringMode.REGEX);
    }

    /**
     * Settings that have no Marginalia counterpart, so they are visible to the user instead of silently dropped.
     */
    public static String unsupportedSettings(JsonObject entry) {
        List<String> notes = new ArrayList<>();
        Integer position = integer(entry, "position");
        if (position != null && position == POSITION_AT_DEPTH) {
            Integer depth = integer(entry, "depth");
            notes.add("inserted at depth " + (depth == null ? "?" : depth) + " (imported as before user prompt)");
        }
        Integer probability = integer(entry, "probability");
        if (bool(entry, "useProbability", true) && probability != null && probability < 100) {
            notes.add("probability " + probability + "%");
        }
        String group = string(entry, "group");
        if (StringUtils.isNotBlank(group)) {
            notes.add("inclusion group \"" + group + "\"");
        }
        for (String timed : List.of("sticky", "cooldown", "delay")) {
            Integer value = integer(entry, timed);
            if (value != null && value > 0) {
                notes.add(timed + " " + value);
            }
        }
        if (notes.isEmpty()) {
            return null;
        }
        return "Imported from SillyTavern, not supported: " + String.join(", ", notes) + ".";
    }

    /**
     * The keys of an entry as SillyTavern stores them, the reverse of {@link #filter}.
     *
     * @param primary   the keys that activate the entry (any of them)
     * @param secondary the keys that also have to be found (all of them, {@code selectiveLogic} AND ALL)
     * @param regex     whether the keys are written as {@code /pattern/flags}
     */
    public record ExportedKeys(List<String> primary, List<String> secondary, boolean regex) {

        /**
         * Always active.
         */
        public boolean constant() {
            return primary.isEmpty();
        }
    }

    /**
     * Maps the filter of an entry on SillyTavern keys: a text is one key, keywords are keys (all keywords: the first
     * is the primary key, the others secondary with AND ALL), a regular expression becomes a {@code /pattern/flags}
     * key. An entry without a filter has no keys, so it is exported as constant.
     */
    public static ExportedKeys exportKeys(String filtering, FilteringMode mode) {
        if (StringUtils.isBlank(filtering)) {
            return new ExportedKeys(List.of(), List.of(), false);
        }
        FilteringMode m = mode == null ? FilteringMode.TEXT : mode;
        switch (m) {
            case KEYWORDS_OR:
                return new ExportedKeys(keywords(filtering), List.of(), false);
            case KEYWORDS_AND:
                List<String> words = keywords(filtering);
                if (words.isEmpty()) {
                    return new ExportedKeys(List.of(), List.of(), false);
                }
                return new ExportedKeys(List.of(words.getFirst()), words.subList(1, words.size()), false);
            case REGEX:
                return new ExportedKeys(List.of(javaScriptRegex(filtering)), List.of(), true);
            default:
                return new ExportedKeys(List.of(filtering), List.of(), false);
        }
    }

    private static List<String> keywords(String filtering) {
        List<String> words = new ArrayList<>();
        for (String word : filtering.split(",")) {
            if (!word.isBlank()) {
                words.add(word.strip());
            }
        }
        return words;
    }

    /**
     * A Java expression as a JavaScript {@code /pattern/flags} key: the flags in the leading {@code (?flags)} group move
     * after the pattern (Marginalia matches ignoring case unless {@code (?-i)}), {@code \Q...\E} quotes become
     * escaped text. Other Java-only syntax stays and does not match in SillyTavern.
     */
    static String javaScriptRegex(String expression) {
        String pattern = expression;
        boolean ignoreCase = true;
        boolean dotAll = false;
        boolean multiline = false;
        Matcher lead = Pattern.compile("^\\(\\?([a-zA-Z]*)(?:-([a-zA-Z]*))?\\)").matcher(pattern);
        while (lead.find()) {
            String on = lead.group(1);
            String off = lead.group(2) == null ? "" : lead.group(2);
            dotAll = (dotAll || on.contains("s")) && !off.contains("s");
            multiline = (multiline || on.contains("m")) && !off.contains("m");
            ignoreCase = (ignoreCase || on.contains("i")) && !off.contains("i");
            pattern = pattern.substring(lead.end());
            lead = Pattern.compile("^\\(\\?([a-zA-Z]*)(?:-([a-zA-Z]*))?\\)").matcher(pattern);
        }
        Matcher quoted = Pattern.compile("\\\\Q(.*?)\\\\E", Pattern.DOTALL).matcher(pattern);
        pattern = quoted.replaceAll(m -> Matcher.quoteReplacement(m.group(1).replaceAll("[\\\\^$.|?*+()\\[\\]{}/]", "\\\\$0")));
        // the slash ends the pattern in /pattern/flags
        pattern = pattern.replaceAll("(?<!\\\\)/", "\\\\/");
        return "/" + pattern + "/" + (dotAll ? "s" : "") + (multiline ? "m" : "") + (ignoreCase ? "i" : "");
    }

    private static String anyOf(List<String> keys, boolean wholeWords) {
        List<String> parts = new ArrayList<>();
        for (String key : keys) {
            parts.add(keyExpression(key, wholeWords));
        }
        return "(?:" + String.join("|", parts) + ")";
    }

    private static String allOf(List<String> keys, boolean wholeWords) {
        StringBuilder sb = new StringBuilder();
        for (String key : keys) {
            sb.append("(?=.*").append(keyExpression(key, wholeWords)).append(')');
        }
        return sb.toString();
    }

    /**
     * One key as a regex fragment: {@code /pattern/flags} keys keep their pattern (case-sensitive unless flagged
     * {@code i}, as in JavaScript), plain keys are quoted.
     */
    public static String keyExpression(String key, boolean wholeWords) {
        Matcher m = REGEX_KEY.matcher(key);
        if (m.matches()) {
            String pattern = m.group(1);
            String flags = m.group(2);
            try {
                Pattern.compile(pattern);
                StringBuilder inline = new StringBuilder();
                if (flags.contains("s")) inline.append('s');
                if (flags.contains("m")) inline.append('m');
                inline.append(flags.contains("i") ? "i" : "-i");
                return "(?" + inline + ":" + pattern + ")";
            } catch (PatternSyntaxException e) {
                // JavaScript-only syntax, match the text literally
            }
        }
        String quoted = Pattern.quote(key);
        return wholeWords ? "(?<!\\w)" + quoted + "(?!\\w)" : quoted;
    }

    public static String string(JsonObject parent, String field) {
        JsonElement value = parent.get(field);
        return value == null || value.isJsonNull() || !value.isJsonPrimitive() ? null : value.getAsString();
    }

    private static boolean bool(JsonObject parent, String field, boolean defaultValue) {
        JsonElement value = parent.get(field);
        if (value == null || value.isJsonNull() || !value.isJsonPrimitive()) {
            return defaultValue;
        }
        return value.getAsBoolean();
    }

    private static Integer integer(JsonObject parent, String field) {
        JsonElement value = parent.get(field);
        if (value == null || value.isJsonNull() || !value.isJsonPrimitive()) {
            return null;
        }
        try {
            return value.getAsInt();
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
