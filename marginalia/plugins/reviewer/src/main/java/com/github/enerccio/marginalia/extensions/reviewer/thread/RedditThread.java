package com.github.enerccio.marginalia.extensions.reviewer.thread;

import com.github.enerccio.marginalia.extensions.reviewer.model.ReviewMetadata;

import java.util.ArrayList;
import java.util.List;

/**
 * A stored thread: the post and its comments, a flat list in the order they were written, nested by their parents.
 */
public class RedditThread {
    private String subreddit = "";
    private String title = "";
    private String author = "";
    private String flair = "";
    private int karma;
    private String body = "";
    private List<ThreadComment> comments = new ArrayList<>();
    /** The number of the newest request that added comments (0: only the first one). */
    private int batch;
    /** The time the thread was made, the fake times of the comments count back from it. */
    private long created = System.currentTimeMillis();
    /** The error of the last request, shown until the next one. */
    private String error;
    private ReviewMetadata metadata = new ReviewMetadata();

    /** Whether the model has written the post yet. */
    public boolean hasPost() {
        return title != null && !title.isBlank();
    }

    public String getSubreddit() { return subreddit; }
    public void setSubreddit(String subreddit) { this.subreddit = subreddit; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getFlair() { return flair; }
    public void setFlair(String flair) { this.flair = flair; }

    public int getKarma() { return karma; }
    public void setKarma(int karma) { this.karma = karma; }

    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }

    public List<ThreadComment> getComments() { return comments; }
    public void setComments(List<ThreadComment> comments) { this.comments = comments; }

    public int getBatch() { return batch; }
    public void setBatch(int batch) { this.batch = batch; }

    public long getCreated() { return created; }
    public void setCreated(long created) { this.created = created; }

    public String getError() { return error; }
    public void setError(String error) { this.error = error; }

    public ReviewMetadata getMetadata() { return metadata; }
    public void setMetadata(ReviewMetadata metadata) { this.metadata = metadata; }
}
