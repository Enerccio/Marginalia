package com.github.enerccio.marginalia.extensions.reviewer.thread;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.github.enerccio.llm.commons.domain.traits.LLMField;
import com.github.enerccio.llm.commons.domain.traits.LLMSchema;

/**
 * A comment of a thread as the model writes it. The nesting is a reference to the parent, not a tree: a flat list is
 * easier for a model to write and to continue, and a schema of a tree would refer to itself.
 */
@JsonPropertyOrder({"id", "parent", "username", "karma", "flair", "body"})
@LLMSchema(description = "A comment of the thread")
public record GeneratedComment(
        @LLMField(description = "Unique number of the comment") int id,
        @LLMField(description = "0 for a comment on the post, otherwise the id of the earlier comment it replies to") int parent,
        @LLMField(description = "Username of the commenter", minLength = 1) String username,
        @LLMField(description = "Score of the comment (upvotes minus downvotes), can be negative") int karma,
        @LLMField(description = "Flair of the user, empty for none") String flair,
        @LLMField(description = "Text of the comment, markdown", minLength = 1) String body) {
}
