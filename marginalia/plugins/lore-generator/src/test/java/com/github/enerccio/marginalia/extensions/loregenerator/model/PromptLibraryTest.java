package com.github.enerccio.marginalia.extensions.loregenerator.model;

import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The changes of the saved generation prompts in the settings: the order stays, names do not clash, the prompt used last follows.
 */
class PromptLibraryTest {

    private static LoreGeneratorData data(String... namesAndTexts) {
        LoreGeneratorData data = new LoreGeneratorData();
        data.setGenerationPrompts(new LinkedHashMap<>());
        for (int i = 0; i < namesAndTexts.length; i += 2) {
            data.getGenerationPrompts().put(namesAndTexts[i], namesAndTexts[i + 1]);
        }
        return data;
    }

    private static List<String> names(LoreGeneratorData data) {
        return List.copyOf(data.getGenerationPrompts().keySet());
    }

    @Test
    void aNewPromptIsEmptyAtTheEndAndNeedsAFreeName() {
        LoreGeneratorData data = data("A", "a", "B", "b");
        assertTrue(PromptLibrary.add(data, "C"));
        assertEquals(List.of("A", "B", "C"), names(data));
        assertEquals("", data.getGenerationPrompts().get("C"));
        assertFalse(PromptLibrary.add(data, "A"));
        assertEquals("a", data.getGenerationPrompts().get("A"));
    }

    @Test
    void aRenameKeepsThePlaceTheTextAndTheLastUsed() {
        LoreGeneratorData data = data("A", "a", "B", "b", "C", "c");
        data.setLastGenerationPrompt("B");
        assertTrue(PromptLibrary.rename(data, "B", "Bee"));
        assertEquals(List.of("A", "Bee", "C"), names(data));
        assertEquals("b", data.getGenerationPrompts().get("Bee"));
        assertEquals("Bee", data.getLastGenerationPrompt());
        assertFalse(PromptLibrary.rename(data, "A", "C"));
        assertFalse(PromptLibrary.rename(data, "Gone", "D"));
        assertTrue(PromptLibrary.rename(data, "A", "A"));
        assertEquals(List.of("A", "Bee", "C"), names(data));
    }

    @Test
    void aDuplicateGoesRightAfterItsOriginalUnderAFreeName() {
        LoreGeneratorData data = data("A", "a", "B", "b");
        assertEquals("A (copy)", PromptLibrary.duplicate(data, "A", "copy"));
        assertEquals("A (copy 2)", PromptLibrary.duplicate(data, "A", "copy"));
        assertEquals(List.of("A", "A (copy 2)", "A (copy)", "B"), names(data));
        assertEquals("a", data.getGenerationPrompts().get("A (copy 2)"));
        assertNull(PromptLibrary.duplicate(data, "Gone", "copy"));
    }

    @Test
    void aDeleteForgetsTheLastUsed() {
        LoreGeneratorData data = data("A", "a", "B", "b");
        data.setLastGenerationPrompt("A");
        PromptLibrary.delete(data, "B");
        assertEquals("A", data.getLastGenerationPrompt());
        PromptLibrary.delete(data, "A");
        assertTrue(data.getGenerationPrompts().isEmpty());
        assertNull(data.getLastGenerationPrompt());
    }
}
