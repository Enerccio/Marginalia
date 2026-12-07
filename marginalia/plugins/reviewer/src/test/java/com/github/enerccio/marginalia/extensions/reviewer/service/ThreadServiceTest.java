package com.github.enerccio.marginalia.extensions.reviewer.service;

import com.github.enerccio.marginalia.extensions.reviewer.model.AdvancedOptions;
import com.github.enerccio.marginalia.extensions.reviewer.model.ReviewerSetting;
import com.github.enerccio.marginalia.extensions.reviewer.thread.*;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Threads: reading what the model writes (whole and while it is written), adding its comments to a thread and handing
 * the thread back to the model.
 */
class ThreadServiceTest {

    private static final String FIRST = """
            ```json
            {"subreddit": "r/WritingPrompts", "title": "Chapter 31, feedback?", "author": "u/Ink", "flair": "Critique", "karma": 140,
             "body": "Here it is.",
             "comments": [
               {"id": 1, "parent": 0, "username": "Leo", "karma": 45, "flair": "", "body": "Lovely."},
               {"id": 2, "parent": 1, "username": " Ink", "karma": 12, "flair": "", "body": "Thanks!"},
               {"id": 3, "parent": 2, "username": "Troll", "karma": -15, "flair": "", "body": "Boring."},
               {"id": 4, "parent": 9, "username": "Lost", "karma": 1, "flair": "", "body": "Reply to nothing."},
               {"id": 5, "parent": 0, "username": "Empty", "karma": 1, "flair": "", "body": "  "}
             ]}
            ```""";

    private static RedditThread firstThread() throws Exception {
        RedditThread thread = new RedditThread();
        ThreadService.merge(thread, ThreadService.read(thread, FIRST), 0);
        return thread;
    }

    private static GeneratedComment comment(int id, int parent, String body) {
        return new GeneratedComment(id, parent, "user" + id, 1, "", body);
    }

    @Test
    void theFirstAnswerGivesThePostAndTheNestedComments() throws Exception {
        RedditThread thread = firstThread();
        assertEquals("WritingPrompts", thread.getSubreddit());
        assertEquals("Ink", thread.getAuthor());
        assertEquals("Chapter 31, feedback?", thread.getTitle());
        assertEquals(140, thread.getKarma());
        // the empty comment is left out, the reply to a comment that is not there is one on the post
        assertEquals(List.of(1, 2, 3, 4), thread.getComments().stream().map(ThreadComment::getId).toList());
        assertEquals(List.of(0, 1, 2, 0), thread.getComments().stream().map(ThreadComment::getParent).toList());
        assertEquals("Ink", thread.getComments().get(1).getUsername());
        assertEquals(-15, thread.getComments().get(2).getKarma());
    }

    @Test
    void moreCommentsGetFreeIdsAndKeepTheirReplies() throws Exception {
        RedditThread thread = firstThread();
        // the model reuses taken ids: 2 is new here, and the reply to 2 in the same answer follows it; 3 is the old one
        List<ThreadComment> added = ThreadService.merge(thread, List.of(
                comment(2, 3, "A reply deep down"),
                comment(6, 2, "A reply to the new one"),
                comment(7, 0, "New on the post")), 1);
        assertEquals(List.of(5, 6, 7), added.stream().map(ThreadComment::getId).toList());
        assertEquals(List.of(3, 5, 0), added.stream().map(ThreadComment::getParent).toList());
        assertTrue(added.stream().allMatch(c -> c.getBatch() == 1));
        assertEquals(8, ThreadService.nextId(thread));
    }

    @Test
    void aPartialAnswerShowsTheCompleteCommentsOnly() throws Exception {
        RedditThread thread = new RedditThread();
        String cut = FIRST.substring(0, FIRST.indexOf("\"Boring.\"") + 4);
        GeneratedThread partial = ThreadService.readPartial(thread, cut);
        assertNotNull(partial);
        assertEquals("Chapter 31, feedback?", partial.title());
        // the third comment is being written
        assertEquals(List.of(1, 2), partial.comments().stream().map(GeneratedComment::id).toList());
        // nothing to show before the comments have started (the post may still grow)
        assertNull(ThreadService.readPartial(thread, "{\"subreddit\": \"x\", \"title\": \"Cha"));
        assertFalse(thread.hasPost());

        RedditThread written = firstThread();
        GeneratedThread more = ThreadService.readPartial(written, "{\"comments\": [{\"id\": 5, \"parent\": 1, \"username\": \"a\", "
                + "\"karma\": 1, \"flair\": \"\", \"body\": \"one\"}, {\"id\": 6, \"par");
        assertNotNull(more);
        assertEquals("Chapter 31, feedback?", more.title());
        assertEquals(1, more.comments().size());
    }

    @Test
    void anAnswerThatIsNoThreadIsAnError() {
        assertThrows(Exception.class, () -> ThreadService.read(new RedditThread(), "Sorry, I can't do that."));
    }

    @Test
    void theThreadGoesBackToTheModelInTheFormatItWrote() throws Exception {
        RedditThread thread = firstThread();
        thread.getComments().getFirst().setBatch(3);
        JsonObject json = JsonParser.parseString(ThreadService.threadJson(thread)).getAsJsonObject();
        assertEquals("WritingPrompts", json.get("subreddit").getAsString());
        assertEquals(4, json.getAsJsonArray("comments").size());
        JsonObject first = json.getAsJsonArray("comments").get(0).getAsJsonObject();
        assertEquals(java.util.Set.of("id", "parent", "username", "karma", "flair", "body"), first.keySet());
        // what it is read with
        GeneratedThread again = com.github.enerccio.llm.commons.domain.service.structured.StructuredOutputs
                .parse(ThreadService.threadJson(thread), GeneratedThread.class);
        assertEquals(4, again.comments().size());
    }

    @Test
    void theCountsComeFromTheOptionsElseTheProfileWithinLimits() {
        ReviewerSetting setting = new ReviewerSetting();
        setting.setThreadComments(40);
        setting.setThreadBatch(8);
        AdvancedOptions options = new AdvancedOptions();
        assertEquals(40, ThreadService.comments(setting, options));
        assertEquals(8, ThreadService.batch(setting, null));
        options.setThreadComments(5000);
        options.setThreadBatch(0);
        assertEquals(ThreadService.MAX_COMMENTS, ThreadService.comments(setting, options));
        assertEquals(1, ThreadService.batch(setting, options));

        setting.setThreadPrompt(" ");
        assertEquals(ReviewerSetting.DEFAULT_THREAD_PROMPT, ThreadService.prompt(setting, null));
        options.setPrompt("Only trolls.");
        assertTrue(ThreadService.firstPrompt(setting, options, 7).startsWith("Only trolls.\n\n"));
        assertTrue(ThreadService.firstPrompt(setting, options, 7).endsWith("first 7 comments, with the ids 1 to 7."));
    }

    @Test
    void theSchemaOfTheFirstAnswerHasThePostTheLaterOnesOnlyComments() throws Exception {
        assertTrue(ThreadService.schema(new RedditThread()).get("properties").has("title"));
        assertFalse(ThreadService.schema(firstThread()).get("properties").has("title"));
    }
}
