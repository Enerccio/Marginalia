package com.github.enerccio.marginalia.domain.service;

import com.github.enerccio.llm.commons.domain.service.NotificationService;

/**
 * The ids of Marginalia's own sources of desktop notifications ({@link NotificationService}), registered as built in by
 * {@code MarginaliaNotificationService}. The ids are the keys of the user's notification settings.
 */
public final class StoryNotifications {

    /** The generation of the next part of a story. */
    public static final String GENERATION = "generation";
    /** Annotate with AI (also automatic, after a generated part). */
    public static final String ANNOTATE = "annotate";
    /** A redraft (also automatic, after a generated part). */
    public static final String REDRAFT = "redraft";
    /** Impersonate: the model writes the user's turn. */
    public static final String IMPERSONATE = "impersonate";

    private StoryNotifications() {
    }
}
