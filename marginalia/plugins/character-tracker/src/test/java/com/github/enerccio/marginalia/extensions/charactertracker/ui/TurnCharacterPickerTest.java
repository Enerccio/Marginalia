package com.github.enerccio.marginalia.extensions.charactertracker.ui;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Adding a picked name to the names of a field. */
class TurnCharacterPickerTest {

    @Test
    void aNameIsAddedAfterACommaOnce() {
        assertEquals("Mara", TurnCharacterPicker.withName(null, "Mara"));
        assertEquals("Mara, Tobin", TurnCharacterPicker.withName("Mara", "Tobin"));
        assertEquals("Mara, Tobin", TurnCharacterPicker.withName("Mara, ", "Tobin"));
        assertEquals("Mara, Tobin", TurnCharacterPicker.withName("Mara, Tobin", "mara"));
    }
}
