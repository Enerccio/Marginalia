package com.github.enerccio.marginalia.extensions.charactertracker.lore;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.github.enerccio.llm.commons.domain.traits.LLMField;
import com.github.enerccio.llm.commons.domain.traits.LLMSchema;

import java.util.List;

/**
 * What the model answers to a request of the import with the relationships.
 */
@JsonPropertyOrder({"characters", "relationships"})
@LLMSchema(description = "The characters found in the lorebook entries and the relationships between them")
public record ExtractedCastWithRelations(
        @LLMField(description = "Each character once") List<ExtractedCharacter> characters,
        @LLMField(description = "Each relationship once") List<ExtractedRelation> relationships) {
}
