package com.github.enerccio.marginalia.extensions.reviewer.thread;

import java.util.ArrayList;
import java.util.List;

/**
 * The threads of a story part, paged through like the reviews.
 */
public class ThreadData {
    private List<RedditThread> threads = new ArrayList<>();
    private int current = 0;

    public ThreadData() {
        threads.add(new RedditThread());
    }

    public List<RedditThread> getThreads() { return threads; }
    public void setThreads(List<RedditThread> threads) { this.threads = threads; }

    public int getCurrent() { return current; }
    public void setCurrent(int current) { this.current = current; }

    public RedditThread currentThread() {
        return threads.get(Math.max(0, Math.min(current, threads.size() - 1)));
    }
}
