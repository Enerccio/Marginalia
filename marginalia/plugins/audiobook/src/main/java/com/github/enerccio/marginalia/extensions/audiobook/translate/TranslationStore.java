package com.github.enerccio.marginalia.extensions.audiobook.translate;

import java.util.Map;

/** Where the translated lines of a part are kept (the application keeps them in the attributes of the part, the tests use a map). */
public interface TranslationStore {

    /**
     * @param language the key of the language ({@link BookTranslation#key()})
     * @return the translations by the key of the line ({@link PartTranslator#lineKeys}), empty for none
     */
    Map<String, String> find(String partId, String language);

    /** Replaces the lines stored for the language; the other languages of the part stay. */
    void put(String partId, String language, Map<String, String> lines);
}
