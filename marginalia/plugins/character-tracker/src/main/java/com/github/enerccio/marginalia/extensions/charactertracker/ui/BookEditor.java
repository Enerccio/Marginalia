package com.github.enerccio.marginalia.extensions.charactertracker.ui;

import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterBook;

import java.util.function.Consumer;

/**
 * The characters of the open book for the dialogs of the Characters tab: what is stored now, and the way to change it. A run or a command
 * can store the characters while a dialog is open, so a change looks up what it changes by uuid in the book it is given.
 */
public interface BookEditor {

    /** The characters as they were read last. */
    CharacterBook book();

    /**
     * Changes the characters as they are stored now, stores them and reads them again.
     *
     * @return false when it failed (the user was told)
     */
    boolean edit(Consumer<CharacterBook> change);

    /** The position of the part on the active branch (the first part is 1), {@code null} when it is not on it. */
    Integer positionOf(String partUuid);

    /**
     * Tells the listener, in the page, when the characters were read again.
     *
     * @return removes the listener
     */
    Runnable onChange(Runnable listener);
}
