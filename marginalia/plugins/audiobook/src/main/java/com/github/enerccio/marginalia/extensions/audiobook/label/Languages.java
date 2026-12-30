package com.github.enerccio.marginalia.extensions.audiobook.label;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Which language a piece is in when it is not the language of the book: by its script (a piece in kana is Japanese, in Cyrillic Russian); and the code of a
 * language a person named.
 */
public final class Languages {

    private Languages() {
    }

    /** The codes by the names of the languages in lower case: in English and in the language itself. */
    private static final Map<String, String> BY_NAME = new HashMap<>();

    static {
        for (String code : Locale.getISOLanguages()) {
            Locale locale = Locale.of(code);
            for (String name : new String[]{locale.getDisplayLanguage(Locale.ENGLISH), locale.getDisplayLanguage(locale)}) {
                BY_NAME.putIfAbsent(name.toLowerCase(Locale.ROOT), code);
            }
        }
        BY_NAME.putAll(Map.of("mandarin", "zh", "cantonese", "zh", "castilian", "es", "farsi", "fa", "norwegian", "no", "bokmål", "no",
                "norwegian bokmål", "no", "norwegian nynorsk", "no", "tagalog", "tl"));
    }

    /**
     * The two letter code of the first of the names that is a language: the name of one in English or in itself ({@code German}, {@code Deutsch}), a code
     * ({@code de}, {@code pt-BR}), or a text with the name of one in it ({@code Brazilian Portuguese}). Null when none is.
     */
    public static String codeOf(String... names) {
        for (String given : names) {
            String name = given == null ? "" : given.strip().toLowerCase(Locale.ROOT);
            if (name.isEmpty()) {
                continue;
            }
            if (BY_NAME.containsKey(name)) {
                return BY_NAME.get(name);
            }
            if (name.matches("[a-z]{2}([-_][a-z0-9]+)*") && BY_NAME.containsValue(name.substring(0, 2))) {
                return name.substring(0, 2);
            }
            for (String word : name.split("[^\\p{L}\\p{M}]+")) {
                // the short names of rare languages (Ga, Vai) are words of other texts
                if (word.length() > 3 && BY_NAME.containsKey(word)) {
                    return BY_NAME.get(word);
                }
            }
        }
        return null;
    }

    /**
     * @return the code of the language of the script the text is mostly in when it is not Latin, null for Latin script (the language of the book) or
     * no letters. Han characters alone are taken for Chinese, with kana for Japanese.
     */
    public static String ofScript(String text) {
        int latin = 0, han = 0, kana = 0, hangul = 0, cyrillic = 0, greek = 0, hebrew = 0, arabic = 0, devanagari = 0;
        for (int i = 0; i < text.length(); ) {
            int cp = text.codePointAt(i);
            i += Character.charCount(cp);
            if (!Character.isLetter(cp)) {
                continue;
            }
            switch (Character.UnicodeScript.of(cp)) {
                case LATIN -> latin++;
                case HAN -> han++;
                case HIRAGANA, KATAKANA -> kana++;
                case HANGUL -> hangul++;
                case CYRILLIC -> cyrillic++;
                case GREEK -> greek++;
                case HEBREW -> hebrew++;
                case ARABIC -> arabic++;
                case DEVANAGARI -> devanagari++;
                default -> {
                }
            }
        }
        int other = han + kana + hangul + cyrillic + greek + hebrew + arabic + devanagari;
        if (other == 0 || other < latin) {
            return null;
        }
        if (kana > 0) {
            return "ja";
        }
        int most = Math.max(Math.max(Math.max(han, hangul), Math.max(cyrillic, greek)), Math.max(Math.max(hebrew, arabic), devanagari));
        if (most == han) return "zh";
        if (most == hangul) return "ko";
        if (most == cyrillic) return "ru";
        if (most == greek) return "el";
        if (most == hebrew) return "he";
        if (most == arabic) return "ar";
        return "hi";
    }
}
