package com.github.enerccio.marginalia.extensions.audiobook.translate;

import com.github.enerccio.marginalia.extensions.audiobook.label.Languages;
import com.github.enerccio.marginalia.extensions.audiobook.script.Hashes;

/**
 * The language a book is spoken in when it is not the one it is written in: a language of the library of the Real Language Translator, chosen in <i>Convert to
 * audio</i>. Kept in the book with what the plugin needs to know of the language, so that what was translated can be spoken also while the translator is not
 * loaded.
 *
 * @param id     the id of the language in the library of the user
 * @param name   what the user calls it
 * @param tongue the language as a model names it ({@code German})
 * @param script the script it is written in, as the translator names it
 */
public record BookTranslation(String id, String name, String tongue, String script) {

    /** What a translation is stored under: another language, or the same one in another script, is translated anew; a new name is not. */
    public String key() {
        return Hashes.sha256(String.join("\u0001", text(id), text(tongue), text(script))).substring(0, 16);
    }

    /** The code of the language for the speech server ({@code de}), null when the name is not one that is known. */
    public String code() {
        return Languages.codeOf(tongue, name);
    }

    private static String text(String value) {
        return value == null ? "" : value.strip();
    }
}
