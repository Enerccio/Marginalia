package com.github.enerccio.marginalia.extensions.storyboard.service;

import com.github.enerccio.llm.commons.domain.traits.LLMField;
import com.github.enerccio.llm.commons.domain.traits.LLMSchema;

import java.util.List;

/** The answer of the requests that make clips. */
@LLMSchema(description = "The clips, in the order they are seen")
public record ClipAnswer(@LLMField(description = "The clips", minItems = 1) List<ClipDraft> clips) {
}
