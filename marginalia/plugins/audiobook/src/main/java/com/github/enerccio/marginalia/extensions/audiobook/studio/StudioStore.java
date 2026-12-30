package com.github.enerccio.marginalia.extensions.audiobook.studio;

/** Where the script of a part is kept (the application keeps it in the attributes of the part; the tests use a map). */
public interface StudioStore {

    /** @return what is stored for the part, null for nothing (or something that cannot be read) */
    StudioScript find(String partId);

    void put(String partId, StudioScript script);

    /**
     * The script of the part in a language: the one that is stored when it is in it, else the one that was put away when the book was switched to another
     * language, so that what a person changed in it is not lost.
     *
     * @param languageKey {@link StudioScript#languageKey()}, null for the words of the book
     * @return null when there is none in the language
     */
    default StudioScript find(String partId, String languageKey) {
        StudioScript stored = find(partId);
        return stored != null && java.util.Objects.equals(stored.languageKey(), languageKey) ? stored : null;
    }
}
