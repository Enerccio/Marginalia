package com.github.enerccio.marginalia.extensions.charactertracker.lore;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.github.enerccio.llm.commons.domain.traits.LLMField;
import com.github.enerccio.llm.commons.domain.traits.LLMSchema;

/**
 * A character as the model reads it from the lore: the fields of a {@code StoryCharacter} it can fill.
 */
@JsonPropertyOrder({"name", "tagline", "note", "color"})
@LLMSchema(description = "A character of the story")
public record ExtractedCharacter(
        @LLMField(description = "Name of the character, as the lore calls it most often", minLength = 1) String name,
        @LLMField(description = "A few words on who the character is (role, title, occupation), empty when unknown") String tagline,
        @LLMField(description = "What the lore says about the character, empty when nothing more") String note,
        @LLMField(description = "Background color of the character's card, #rrggbb") String color) {
}
