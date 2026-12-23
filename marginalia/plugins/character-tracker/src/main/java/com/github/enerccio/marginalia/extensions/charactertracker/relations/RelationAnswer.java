package com.github.enerccio.marginalia.extensions.charactertracker.relations;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.github.enerccio.llm.commons.domain.traits.LLMField;
import com.github.enerccio.llm.commons.domain.traits.LLMSchema;

import java.util.List;

/**
 * What the model answers (in JSON) when it is asked what changed in the relationships. What it leaves out is {@code null};
 * {@link RelationChangeBuilder} checks everything.
 */
@JsonPropertyOrder({"changes"})
@LLMSchema(description = "What changed in the relationships between the characters")
public record RelationAnswer(@LLMField(description = "The changes, empty when nothing changed") List<Change> changes) {

    @JsonPropertyOrder({"action", "relationship", "source", "target", "mutual", "name", "tagline", "evidence", "message"})
    @LLMSchema(description = "One change of the map")
    public record Change(
            @LLMField(description = "add, update or end") String action,
            @LLMField(description = "The number of the relationship, for update and end", required = false) Integer relationship,
            @LLMField(description = "The character it starts at, for add", required = false) String source,
            @LLMField(description = "The character it points to, for add", required = false) String target,
            @LLMField(description = "Whether it is the same for both characters", required = false) Boolean mutual,
            @LLMField(description = "What the relationship is called", required = false) String name,
            @LLMField(description = "A few words that say more", required = false) String tagline,
            @LLMField(description = "A quote copied word for word from the message that shows it") String evidence,
            @LLMField(description = "The number of the message", minimum = 1) int message) {
    }
}
