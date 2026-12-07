package com.github.enerccio.marginalia.extensions.reviewer.thread;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.github.enerccio.llm.commons.domain.traits.LLMField;
import com.github.enerccio.llm.commons.domain.traits.LLMSchema;

import java.util.List;

/**
 * What the model answers to the first request of a thread: the post and its first comments. Its JSON schema goes to the
 * provider; the plugin draws everything else (avatars, times, buttons).
 */
@JsonPropertyOrder({"subreddit", "title", "author", "flair", "karma", "body", "comments"})
@LLMSchema(description = "A forum thread: the post and its comments")
public record GeneratedThread(
        @LLMField(description = "Name of the subreddit without r/", minLength = 1) String subreddit,
        @LLMField(description = "Title of the post", minLength = 1) String title,
        @LLMField(description = "Username of the poster", minLength = 1) String author,
        @LLMField(description = "Flair of the post, empty for none") String flair,
        @LLMField(description = "Score of the post") int karma,
        @LLMField(description = "Text of the post, markdown") String body,
        @LLMField(description = "The comments in the order they are shown") List<GeneratedComment> comments) {
}
