package com.github.enerccio.marginalia.extensions.mangagenerator.comic.service;

import static com.github.enerccio.marginalia.extensions.mangagenerator.TestTemplates.TEMPLATES;

import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicCharacter;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicData;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** The prompt of Find characters, the built-in one and the author's own. */
class ComicPromptsTest {

    private static ComicData withAnna() {
        ComicData data = new ComicData();
        ComicCharacter anna = new ComicCharacter();
        anna.name = "Anna";
        anna.look = "tall";
        anna.usual().clothes = "a red coat";
        data.characters.add(anna);
        return data;
    }

    @Test
    void theBuiltInPromptHasTheListTheBackgroundAndTheScript() {
        String prompt = ComicPrompts.cast(TEMPLATES, ComicPrompts.CAST, withAnna(), "Anna swims {{lore}}.", "Anna is a sailor.");
        assertTrue(prompt.contains("Anna (outfits: usual)") && prompt.contains("THE BACKGROUND:\nAnna is a sailor."), prompt);
        // what a script has in double braces stays as it is
        assertTrue(prompt.endsWith("Anna swims {{lore}}."), prompt);
        assertFalse(ComicPrompts.cast(TEMPLATES, ComicPrompts.CAST, new ComicData(), "x", "").contains("THE BACKGROUND"));
    }

    @Test
    void anOwnPromptWithoutAPlaceForTheScriptGetsItAtTheEnd() {
        assertEquals("List them, not Anna (outfits: usual).\n\nTHE SCRIPT:\nAnna swims.",
                ComicPrompts.cast(TEMPLATES, "List them, not {{known}}.\n", withAnna(), "Anna swims.", "lore"));
        assertEquals("Anna swims. Who?", ComicPrompts.cast(TEMPLATES, "{{script}} Who?", withAnna(), "Anna swims.", ""));
    }
}
