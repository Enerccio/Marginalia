package com.github.enerccio.marginalia.extensions.charactertracker.lore;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.github.enerccio.llm.commons.domain.traits.LLMField;
import com.github.enerccio.llm.commons.domain.traits.LLMSchema;

/**
 * A relationship between two characters as the model reads it from the lore; the characters are named, the plugin finds
 * them by their names.
 */
@JsonPropertyOrder({"source", "target", "mutual", "name", "tagline"})
@LLMSchema(description = "A relationship between two characters")
public record ExtractedRelation(
        @LLMField(description = "Name of the character the relationship goes from", minLength = 1) String source,
        @LLMField(description = "Name of the character the relationship goes to", minLength = 1) String target,
        @LLMField(description = "True when the relationship is the same both ways (friends, siblings), false when it goes from source to target (employs, mentor of)") boolean mutual,
        @LLMField(description = "Short name of the relationship, read from source to target", minLength = 1) String name,
        @LLMField(description = "A few words more about the relationship, empty for none") String tagline) {
}
