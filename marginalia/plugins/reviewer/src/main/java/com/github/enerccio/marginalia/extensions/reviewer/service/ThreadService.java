package com.github.enerccio.marginalia.extensions.reviewer.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.github.enerccio.llm.commons.domain.service.InferenceService;
import com.github.enerccio.llm.commons.domain.service.inference.LLMChatMessage;
import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.llm.commons.domain.service.structured.StructuredOutputs;
import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.service.ChatMessageService;
import com.github.enerccio.marginalia.extensions.reviewer.model.AdvancedOptions;
import com.github.enerccio.marginalia.extensions.reviewer.model.ReviewerSetting;
import com.github.enerccio.marginalia.extensions.reviewer.model.ReviewerSettings;
import com.github.enerccio.marginalia.extensions.reviewer.thread.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.*;

/**
 * Threads: a review written as a forum thread. The model answers in JSON (the post and a flat list of comments that
 * name their parents); a thread is written in requests of a few comments, each later request gets the thread so far as
 * the model's own answer and asks for more.
 */
@Configurable
public class ThreadService {

    /** Key of the threads of a part in its attributes (next to the reviews, {@link ReviewerSettings#KEY}). */
    public static final String KEY = ReviewerSettings.KEY + ".threads";

    /** Most comments a profile or the options may ask for, in all and in one request. */
    public static final int MAX_COMMENTS = 500;
    public static final int MAX_BATCH = 50;

    /** What the answer looks like, added after the prompt of the profile. */
    static final String FORMAT = """
            Write the thread as JSON in the given format and nothing else:
            - "subreddit": the name of the subreddit without "r/", "title": the title of the post, "author": the username of the poster, \
            "flair": the flair of the post ("" for none), "karma": the score of the post, "body": the text of the post (markdown; not the story itself).
            - "comments": the comments in the order they are shown. Each has an "id" (a unique number), a "parent" (0 for a comment on the \
            post, otherwise the id of an earlier comment it replies to), "username", "karma" (the score of the comment, it can be negative), \
            "flair" (the user's flair, "" for none) and "body" (markdown).
            Make it read like a real thread: many different users with their own voices and usernames, replies to comments and replies to \
            those replies several levels deep, users who argue, agree, joke or go off topic, and the poster (the same username as "author") \
            answering some of them. Scores differ a lot: the best comments are high, most are low, a few are negative.""";

    static final String FIRST = "Write the post and its first %d comments, with the ids 1 to %d.";

    static final String MORE = """
            Continue the thread: write %d more comments, with the ids %d to %d. Each one is either a new comment on the post \
            (parent 0) or a reply to any comment above (its id), also deep down in a thread. Do not repeat what was already said, \
            new users join and the users above may answer the replies they got. Answer with JSON in the given format: {"comments": [...]} \
            and nothing else.""";

    private static final Gson GSON = new GsonBuilder().disableHtmlEscaping().create();

    @Autowired
    private ChatMessageService chatMessageService;

    private final ReviewerService reviewerService;

    public ThreadService(ReviewerService reviewerService) {
        this.reviewerService = reviewerService;
    }

    // ---- storage

    public ThreadData getThreadData(ChatMessage message) {
        JsonObject attrs = message.getAttributes();
        if (attrs != null && attrs.has(KEY)) {
            return GSON.fromJson(attrs.get(KEY), ThreadData.class);
        }
        return null;
    }

    public ChatMessage saveThreadData(ChatMessage message, ThreadData data) throws Exception {
        return chatMessageService.update(message, current -> {
            JsonObject attrs = current.getAttributes();
            if (attrs == null) {
                attrs = new JsonObject();
                current.setAttributes(attrs);
            }
            attrs.add(KEY, GSON.toJsonTree(data));
        });
    }

    public ChatMessage deleteThreadData(ChatMessage message) throws Exception {
        ChatMessage current = chatMessageService.find(message);
        JsonObject attrs = current.getAttributes();
        if (attrs == null || !attrs.has(KEY)) {
            return current;
        }
        return chatMessageService.update(current, fresh -> {
            if (fresh.getAttributes() != null) {
                fresh.getAttributes().remove(KEY);
            }
        });
    }

    // ---- the request

    /** The comments of a new thread: the options', else the profile's. */
    public static int comments(ReviewerSetting setting, AdvancedOptions options) {
        Integer value = options != null && options.getThreadComments() != null ? options.getThreadComments() : setting.getThreadComments();
        return Math.clamp(value, 1, MAX_COMMENTS);
    }

    /** The comments asked for in one request: the options', else the profile's. */
    public static int batch(ReviewerSetting setting, AdvancedOptions options) {
        Integer value = options != null && options.getThreadBatch() != null ? options.getThreadBatch() : setting.getThreadBatch();
        return Math.clamp(value, 1, MAX_BATCH);
    }

    /** The prompt of the thread: the options' override, else the profile's thread prompt. */
    public static String prompt(ReviewerSetting setting, AdvancedOptions options) {
        if (options != null && StringUtils.isNotBlank(options.getPrompt())) {
            return options.getPrompt();
        }
        return setting.effectiveThread();
    }

    /**
     * What is sent for the next request of the thread: the story (as for a review) and the prompt with the format; when
     * the thread has a post already, the thread so far follows as the model's answer and a request for {@code count}
     * more comments.
     */
    public List<LLMChatMessage> buildPayload(InferenceService inferenceService, ChatMessage message, ReviewerSetting setting,
                                             AdvancedOptions options, RedditThread thread, int count) throws Exception {
        boolean first = !thread.hasPost();
        // the first request of a thread that is continued asked for as many as one request does
        int firstCount = first ? count : batch(setting, options);
        List<LLMChatMessage> added = new ArrayList<>();
        if (!first) {
            added.add(LLMChatMessage.of(LLMRole.ASSISTANT, threadJson(thread)));
            int next = nextId(thread);
            added.add(LLMChatMessage.of(LLMRole.USER, MORE.formatted(count, next, next + count - 1)));
        }
        // the thread so far takes its room from the earlier story
        long reserve = added.stream().mapToLong(m -> reviewerService.tokens(inferenceService, m.getContent())).sum();
        List<LLMChatMessage> payload = new ArrayList<>(reviewerService.buildChatCompletePrompts(inferenceService, message, setting, options,
                new ReviewPrompt.Request(prompt(setting, options), format(firstCount), reserve)));
        payload.addAll(added);
        return payload;
    }

    /** What follows the prompt in the first request: the format of the answer and how many comments to write. */
    static String format(int count) {
        return "\n\n" + FORMAT + "\n\n" + FIRST.formatted(count, count);
    }

    /** The JSON schema of the answer to the next request. */
    public static JsonNode schema(RedditThread thread) {
        return StructuredOutputs.schemaOf(thread.hasPost() ? GeneratedComments.class : GeneratedThread.class);
    }

    /** The thread as the model wrote it (the format it is asked for), to be continued. */
    public static String threadJson(RedditThread thread) {
        JsonObject root = new JsonObject();
        root.addProperty("subreddit", thread.getSubreddit());
        root.addProperty("title", thread.getTitle());
        root.addProperty("author", thread.getAuthor());
        root.addProperty("flair", StringUtils.defaultString(thread.getFlair()));
        root.addProperty("karma", thread.getKarma());
        root.addProperty("body", StringUtils.defaultString(thread.getBody()));
        JsonArray comments = new JsonArray();
        for (ThreadComment comment : thread.getComments()) {
            JsonObject c = new JsonObject();
            c.addProperty("id", comment.getId());
            c.addProperty("parent", comment.getParent());
            c.addProperty("username", comment.getUsername());
            c.addProperty("karma", comment.getKarma());
            c.addProperty("flair", StringUtils.defaultString(comment.getFlair()));
            c.addProperty("body", comment.getBody());
            comments.add(c);
        }
        root.add("comments", comments);
        return GSON.toJson(root);
    }

    public static int nextId(RedditThread thread) {
        return thread.getComments().stream().mapToInt(ThreadComment::getId).max().orElse(0) + 1;
    }

    // ---- the answer

    /**
     * Reads a complete answer. A thread without a post takes the post from it.
     *
     * @return the comments of the answer, empty when it has none
     * @throws com.github.enerccio.llm.commons.domain.service.structured.StructuredOutputException when it is not an answer of that shape
     */
    public static List<GeneratedComment> read(RedditThread thread, String text) throws Exception {
        if (!thread.hasPost()) {
            GeneratedThread answer = StructuredOutputs.parse(text, GeneratedThread.class);
            if (answer == null || StringUtils.isBlank(answer.title())) {
                throw new IllegalStateException("The answer has no post");
            }
            setPost(thread, answer);
            return answer.comments() != null ? answer.comments() : List.of();
        }
        GeneratedComments answer = StructuredOutputs.parse(text, GeneratedComments.class);
        return answer != null && answer.comments() != null ? answer.comments() : List.of();
    }

    /**
     * What can be shown of an answer that is still being written: the post once all of it is there (the comments have
     * started) and the comments but the last one, which may be cut off.
     *
     * @return null while nothing can be read yet
     */
    public static GeneratedThread readPartial(RedditThread thread, String text) {
        try {
            if (!thread.hasPost()) {
                GeneratedThread answer = StructuredOutputs.parse(text, GeneratedThread.class);
                if (answer == null || answer.comments() == null || StringUtils.isBlank(answer.title())) {
                    return null;
                }
                return new GeneratedThread(answer.subreddit(), answer.title(), answer.author(), answer.flair(), answer.karma(),
                        answer.body(), withoutLast(answer.comments()));
            }
            GeneratedComments answer = StructuredOutputs.parse(text, GeneratedComments.class);
            if (answer == null || answer.comments() == null) {
                return null;
            }
            return new GeneratedThread(thread.getSubreddit(), thread.getTitle(), thread.getAuthor(), thread.getFlair(),
                    thread.getKarma(), thread.getBody(), withoutLast(answer.comments()));
        } catch (Exception e) {
            return null;
        }
    }

    private static List<GeneratedComment> withoutLast(List<GeneratedComment> comments) {
        return comments.isEmpty() ? List.of() : comments.subList(0, comments.size() - 1);
    }

    public static void setPost(RedditThread thread, GeneratedThread answer) {
        thread.setSubreddit(StringUtils.removeStartIgnoreCase(StringUtils.defaultString(answer.subreddit()).strip(), "r/"));
        thread.setTitle(StringUtils.defaultString(answer.title()).strip());
        thread.setAuthor(StringUtils.removeStartIgnoreCase(StringUtils.defaultString(answer.author()).strip(), "u/"));
        thread.setFlair(StringUtils.defaultString(answer.flair()).strip());
        thread.setKarma(answer.karma());
        thread.setBody(StringUtils.defaultString(answer.body()).strip());
    }

    /**
     * Adds the comments of an answer to the thread. The ids are the thread's own: one that is taken (or missing) gets the
     * next free one and the replies to it in the same answer follow it; a parent that is not in the thread makes the
     * comment one on the post. Empty comments are skipped.
     *
     * @param batch what the new comments are marked with ({@link ThreadComment#getBatch()})
     * @return the comments added
     */
    public static List<ThreadComment> merge(RedditThread thread, List<GeneratedComment> answer, int batch) {
        Set<Integer> used = new HashSet<>();
        thread.getComments().forEach(c -> used.add(c.getId()));
        int next = nextId(thread);
        // the ids of this answer as the model wrote them -> the ids in the thread
        Map<Integer, Integer> local = new HashMap<>();
        List<ThreadComment> added = new ArrayList<>();
        for (GeneratedComment generated : answer) {
            if (generated == null || StringUtils.isBlank(generated.body())) {
                continue;
            }
            Integer parent = local.get(generated.parent());
            if (parent == null) {
                parent = used.contains(generated.parent()) ? generated.parent() : 0;
            }
            int id = generated.id();
            if (id <= 0 || used.contains(id)) {
                id = next;
            }
            next = Math.max(next, id + 1);
            local.put(generated.id(), id);
            used.add(id);

            ThreadComment comment = new ThreadComment();
            comment.setId(id);
            comment.setParent(parent);
            comment.setUsername(StringUtils.defaultIfBlank(
                    StringUtils.removeStartIgnoreCase(StringUtils.defaultString(generated.username()).strip(), "u/"), "[deleted]"));
            comment.setKarma(generated.karma());
            comment.setFlair(StringUtils.defaultString(generated.flair()).strip());
            comment.setBody(generated.body().strip());
            comment.setBatch(batch);
            thread.getComments().add(comment);
            added.add(comment);
        }
        return added;
    }
}
