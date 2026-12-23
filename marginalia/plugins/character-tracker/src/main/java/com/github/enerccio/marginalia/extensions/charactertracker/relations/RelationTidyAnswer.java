package com.github.enerccio.marginalia.extensions.charactertracker.relations;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.github.enerccio.llm.commons.domain.traits.LLMField;
import com.github.enerccio.llm.commons.domain.traits.LLMSchema;

import java.util.List;

/**
 * What the model answers (in JSON) when it is asked to tidy the relationships. One it does not name is kept; a list it leaves out is
 * {@code null}, {@link RelationTidyBuilder} treats it as empty.
 */
@JsonPropertyOrder({"drop", "update", "merge"})
@LLMSchema(description = "What to drop, update or merge in the relationships")
public record RelationTidyAnswer(
        @LLMField(description = "Relationships that do not belong in the map any more", required = false) List<Drop> drop,
        @LLMField(description = "Relationships that moved on or are worded badly", required = false) List<Update> update,
        @LLMField(description = "Relationships of the same two characters that say the same thing", required = false) List<Merge> merge) {

    @JsonPropertyOrder({"relationship", "reason"})
    @LLMSchema(description = "A relationship that is dropped")
    public record Drop(
            @LLMField(description = "The number of the relationship", minimum = 1) int relationship,
            @LLMField(description = "Why it does not belong in the map any more") String reason) {
    }

    @JsonPropertyOrder({"relationship", "name", "tagline", "reason"})
    @LLMSchema(description = "A relationship replaced by what is true now")
    public record Update(
            @LLMField(description = "The number of the relationship", minimum = 1) int relationship,
            @LLMField(description = "What it is called now") String name,
            @LLMField(description = "A few words that say more", required = false) String tagline,
            @LLMField(description = "What shows it") String reason) {
    }

    @JsonPropertyOrder({"relationships", "name", "tagline", "reason"})
    @LLMSchema(description = "Relationships of the same two characters that become one")
    public record Merge(
            @LLMField(description = "The numbers of two or more relationships of the same two characters", minItems = 2) List<Integer> relationships,
            @LLMField(description = "What the one that replaces them is called") String name,
            @LLMField(description = "A few words that say more", required = false) String tagline,
            @LLMField(description = "Why they are the same") String reason) {
    }
}
