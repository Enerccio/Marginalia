package com.github.enerccio.marginalia.utils;

import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Names to change while importing lore: each old name becomes its new name wherever it stands as a whole word (in any case;
 * an old name written in capitals gets the new name in capitals). All renames are applied in one pass, so two names can
 * swap and a longer name wins over a shorter one it starts with ({@code Anna} before {@code Ann}).
 *
 * @param renames  the renames in the order the user gave them; blank ones and renames to the same name are left out
 * @param announce whether the import adds an entry for each rename that tells the model the old name
 */
public record NameRenames(List<Rename> renames, boolean announce) {

    /**
     * One name to change.
     *
     * @param from the name in the imported lore
     * @param to   the name it gets
     */
    public record Rename(String from, String to) {
    }

    public static final NameRenames NONE = new NameRenames(List.of(), false);

    public NameRenames {
        Map<String, Rename> unique = new LinkedHashMap<>();
        for (Rename rename : renames == null ? List.<Rename>of() : renames) {
            if (rename == null || StringUtils.isBlank(rename.from()) || StringUtils.isBlank(rename.to())) {
                continue;
            }
            String from = rename.from().strip();
            String to = rename.to().strip();
            if (from.equals(to)) {
                continue;
            }
            // the first rename of a name wins
            unique.putIfAbsent(from.toLowerCase(Locale.ROOT), new Rename(from, to));
        }
        renames = List.copyOf(unique.values());
    }

    public boolean isEmpty() {
        return renames.isEmpty();
    }

    /**
     * The text with the old names replaced by the new ones.
     */
    public String apply(String text) {
        if (text == null || renames.isEmpty() || text.isEmpty()) {
            return text;
        }
        Map<String, String> byName = new LinkedHashMap<>();
        for (Rename rename : renames) {
            byName.put(rename.from().toLowerCase(Locale.ROOT), rename.to());
        }
        Matcher matcher = pattern(false).matcher(text);
        return matcher.replaceAll(match -> Matcher.quoteReplacement(cased(match.group(), byName.get(match.group().toLowerCase(Locale.ROOT)))));
    }

    /**
     * A key of SillyTavern with the old names replaced: a plain key like {@link #apply}, a {@code /pattern/flags} key gets
     * the new names in place of the old ones written literally in its pattern (quoted, so the new name is matched as text).
     */
    public String applyToKey(String key) {
        if (key == null || renames.isEmpty()) {
            return key;
        }
        Matcher regexKey = Pattern.compile("^/(.+)/([a-z]*)$", Pattern.DOTALL).matcher(key);
        if (!regexKey.matches()) {
            return apply(key);
        }
        Map<String, String> byName = new LinkedHashMap<>();
        for (Rename rename : renames) {
            byName.put(rename.from().toLowerCase(Locale.ROOT), rename.to());
        }
        String pattern = pattern(true).matcher(regexKey.group(1)).replaceAll(match ->
                Matcher.quoteReplacement(escapeRegex(cased(match.group(), byName.get(match.group().toLowerCase(Locale.ROOT))))));
        return "/" + pattern + "/" + regexKey.group(2);
    }

    private Pattern pattern(boolean insideRegex) {
        List<String> names = new ArrayList<>(renames.stream().map(Rename::from).toList());
        // longest first, so that a name is not replaced by a shorter one it starts with
        names.sort(Comparator.comparingInt(String::length).reversed());
        List<String> quoted = names.stream().map(Pattern::quote).toList();
        // inside a regular expression a name must not follow a backslash (it would be an escape like \w or \n)
        String before = insideRegex ? "(?<![\\w\\\\])" : "(?<!\\w)";
        return Pattern.compile(before + "(?:" + String.join("|", quoted) + ")(?!\\w)",
                Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE | Pattern.UNICODE_CHARACTER_CLASS);
    }

    private static String cased(String found, String replacement) {
        boolean upper = found.chars().anyMatch(Character::isLetter) && found.equals(found.toUpperCase(Locale.ROOT))
                && !found.equals(found.toLowerCase(Locale.ROOT)) && found.codePointCount(0, found.length()) > 1;
        return upper ? replacement.toUpperCase(Locale.ROOT) : replacement;
    }

    private static String escapeRegex(String text) {
        return text.replaceAll("[\\\\^$.|?*+()\\[\\]{}/]", "\\\\$0");
    }
}
