package com.github.enerccio.marginalia.extensions.audiobook.translate;

/**
 * A line of a part to translate: a piece of the text as the script reads it.
 *
 * @param id      the number of the piece in the part
 * @param text    the words of the book
 * @param speaker who says it, null for the narration
 */
public record SourceLine(int id, String text, String speaker) {

    /** Whether there is anything to translate: a line of marks only ("...") is the same in every language. */
    public boolean hasWords() {
        return text.codePoints().anyMatch(Character::isLetterOrDigit);
    }
}
