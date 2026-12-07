package com.github.enerccio.marginalia.extensions.reviewer.ui.thread;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;

/**
 * CSS classes of the thread view, used only by this plugin. A plugin cannot add to the application's frontend bundle,
 * so the rules are in {@code reviewer.css} inside the bundle and the application puts them into the page while the
 * extension is loaded (see {@code ExtensionHasCss}, implemented by {@code ReviewerExtension}).
 */
public final class ThreadStyles {

    public static final String THREAD = "reviewer-thread";
    public static final String POST = "reviewer-thread-post";
    public static final String META = "reviewer-thread-meta";
    public static final String SUBREDDIT = "reviewer-thread-subreddit";
    public static final String TITLE = "reviewer-thread-title";
    public static final String AVATAR = "reviewer-thread-avatar";
    public static final String AVATAR_LARGE = "reviewer-thread-avatar-large";
    public static final String USER = "reviewer-thread-user";
    public static final String OP = "reviewer-thread-op";
    public static final String FLAIR = "reviewer-thread-flair";
    public static final String ACTIONS = "reviewer-thread-actions";
    public static final String PILL = "reviewer-thread-pill";
    public static final String PILL_FILLED = "reviewer-thread-pill-filled";
    public static final String SCORE_NEGATIVE = "reviewer-thread-score-negative";
    public static final String COMMENT = "reviewer-thread-comment";
    public static final String RAIL = "reviewer-thread-rail";
    public static final String LINE = "reviewer-thread-line";
    public static final String MAIN = "reviewer-thread-main";
    public static final String BODY = "reviewer-thread-body";
    public static final String CHILDREN = "reviewer-thread-children";
    public static final String COLLAPSE = "reviewer-thread-collapse";
    public static final String COLLAPSED = "reviewer-thread-collapsed";
    public static final String NEW = "reviewer-thread-new";
    public static final String NEW_BADGE = "reviewer-thread-new-badge";
    public static final String STATUS = "reviewer-thread-status";
    public static final String ERROR = "reviewer-thread-error";

    private static final String RESOURCE = "/reviewer.css";

    private static volatile String css;

    private ThreadStyles() {
    }

    /** The text of {@code reviewer.css}, read once. */
    public static String css() {
        if (css == null) {
            try (InputStream in = ThreadStyles.class.getResourceAsStream(RESOURCE)) {
                if (in == null) {
                    throw new IllegalStateException("Missing " + RESOURCE);
                }
                css = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        }
        return css;
    }
}
