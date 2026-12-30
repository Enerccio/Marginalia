package com.github.enerccio.marginalia.extensions.audiobook.translate;

import com.github.enerccio.marginalia.extensions.audiobook.model.BackendConfig;

import java.util.Map;
import java.util.Set;

import static com.github.enerccio.marginalia.extensions.audiobook.AudiobookLocalization.*;

/**
 * The words of a part in the language the book is spoken in, for the makers of the script: they keep the pieces, the speakers and the pauses of the book and
 * take the words from here.
 *
 * @param texts the translation of each piece by its id
 */
public record Translated(BookTranslation language, Map<Integer, String> texts) {

    /** What Chatterbox Multilingual speaks. */
    private static final Set<String> MULTILINGUAL = Set.of("ar", "da", "de", "el", "en", "es", "fi", "fr", "he", "hi", "it", "ja", "ko", "ms", "nl", "no", "pl", "pt",
            "ru", "sv", "sw", "tr", "zh");

    /** The words of the piece, null when it was not translated (a scene break). */
    public String text(int id) {
        return texts.get(id);
    }

    /** Whether the target is English: then the English models and the English rules of the spoken form work as for a book that is not translated. */
    public boolean english() {
        return english(language);
    }

    private static boolean english(BookTranslation language) {
        return "en".equals(language.code());
    }

    /** The language code of the pieces, null for English (what a piece in the language of the book has). */
    public String code() {
        return english() ? null : language.code();
    }

    /** The model that speaks the pieces of a book read by {@code backend}. */
    public String model(BackendConfig backend, Set<String> available) {
        return modelFor(language, backend, available);
    }

    /**
     * The model that speaks the language: Higgs and the multilingual one speak it themselves, the English models hand it to the multilingual one.
     *
     * @throws IllegalStateException when nothing the user has can speak it, or the language is not recognised by its name
     */
    public static String modelFor(BookTranslation language, BackendConfig backend, Set<String> available) {
        if (english(language) || backend.isHiggs()) {
            return backend.getModel();
        }
        if (language.code() == null) {
            throw new IllegalStateException(T.localized(THE_LANGUAGE_IS_NOT_KNOWN).formatted(language.name()));
        }
        if (BackendConfig.MODEL_MULTILINGUAL.equals(backend.getModel()) || available.contains(BackendConfig.MODEL_MULTILINGUAL)) {
            if (!MULTILINGUAL.contains(language.code())) {
                throw new IllegalStateException(T.localized(THE_MODEL_DOES_NOT_SPEAK_THE_LANGUAGE).formatted(language.name()));
            }
            return BackendConfig.MODEL_MULTILINGUAL;
        }
        throw new IllegalStateException(T.localized(THE_BACKEND_SPEAKS_ENGLISH_ONLY).formatted(language.name()));
    }
}
