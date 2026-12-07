package com.github.enerccio.marginalia.extensions.reviewer.thread;

/**
 * A stored comment of a thread.
 */
public class ThreadComment {
    private int id;
    /** 0 for a comment on the post. */
    private int parent;
    private String username = "";
    private int karma;
    private String flair = "";
    private String body = "";
    /** Which request wrote it: 0 for the first one, the comments of a later request are marked as new. */
    private int batch;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getParent() { return parent; }
    public void setParent(int parent) { this.parent = parent; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public int getKarma() { return karma; }
    public void setKarma(int karma) { this.karma = karma; }

    public String getFlair() { return flair; }
    public void setFlair(String flair) { this.flair = flair; }

    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }

    public int getBatch() { return batch; }
    public void setBatch(int batch) { this.batch = batch; }
}
