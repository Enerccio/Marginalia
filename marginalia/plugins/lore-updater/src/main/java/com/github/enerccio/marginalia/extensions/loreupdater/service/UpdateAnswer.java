package com.github.enerccio.marginalia.extensions.loreupdater.service;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.github.enerccio.llm.commons.domain.traits.LLMField;
import com.github.enerccio.llm.commons.domain.traits.LLMSchema;

import java.util.List;

/** What the model answers when it is asked which lore entries the story changed. */
@LLMSchema(description = "The lore entries whose text the story changed")
public record UpdateAnswer(
        @LLMField(description = "One item for every entry whose text changes, none for the entries that stay as they are") List<Update> updates) {

    @JsonPropertyOrder({"entry", "part", "reason", "text"})
    @LLMSchema(description = "The new text of one entry")
    public record Update(
            @LLMField(description = "The id of the entry, as it is written in the request (e1, e2...)") String entry,
            @LLMField(description = "The number of the part in which the story makes the change", minimum = 1) int part,
            @LLMField(description = "What changed, one short sentence") String reason,
            @LLMField(description = "The whole new text of the entry", minLength = 1) String text) {
    }
}
