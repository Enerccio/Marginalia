package com.github.enerccio.marginalia.extensions.reviewer.thread;

import com.github.enerccio.llm.commons.domain.traits.LLMField;
import com.github.enerccio.llm.commons.domain.traits.LLMSchema;

import java.util.List;

/**
 * What the model answers when it is asked for more comments of a thread it has started.
 */
@LLMSchema(description = "More comments of the thread")
public record GeneratedComments(
        @LLMField(description = "The new comments in the order they are shown") List<GeneratedComment> comments) {
}
