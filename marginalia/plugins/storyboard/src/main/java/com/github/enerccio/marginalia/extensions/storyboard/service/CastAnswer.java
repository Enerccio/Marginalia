package com.github.enerccio.marginalia.extensions.storyboard.service;

import com.github.enerccio.llm.commons.domain.traits.LLMField;
import com.github.enerccio.llm.commons.domain.traits.LLMSchema;
import com.github.enerccio.marginalia.extensions.storyboard.model.CastKind;

import java.util.List;

/** The answer of the request that drafts the cast. */
@LLMSchema(description = "The new entries of the cast")
public record CastAnswer(@LLMField(description = "The entries, empty when nothing is missing") List<Entry> entries) {

    @LLMSchema(description = "A character or a place")
    public record Entry(@LLMField(description = "The name as the script writes it", minLength = 1) String name,
                        @LLMField(description = "What it is") CastKind kind,
                        @LLMField(description = "How it always looks, one phrase without the name") String look,
                        @LLMField(description = "A few words that tell it apart") String label) {
    }
}
