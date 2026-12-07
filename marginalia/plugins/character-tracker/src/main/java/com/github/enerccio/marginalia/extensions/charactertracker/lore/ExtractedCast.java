package com.github.enerccio.marginalia.extensions.charactertracker.lore;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.github.enerccio.llm.commons.domain.traits.LLMField;
import com.github.enerccio.llm.commons.domain.traits.LLMSchema;

import java.util.List;

/**
 * What the model answers to a request of the import without the relationships.
 */
@JsonPropertyOrder({"characters"})
@LLMSchema(description = "The characters found in the lorebook entries")
public record ExtractedCast(
        @LLMField(description = "Each character once") List<ExtractedCharacter> characters) {
}
