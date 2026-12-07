package com.github.enerccio.marginalia.domain.service;

import com.github.enerccio.llm.commons.domain.service.run.Runs;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;

/**
 * Writes the scenes of the planner ({@link PlannerService}) one after another, each with the whole cycle of a generation of the author:
 * the part is generated from the turn details of the scene, what follows the part runs (the automatic annotation and redraft, the
 * translators, the trackers, the audio; {@code AfterPart}), the scene is ticked done, the book is summarized when its text without a
 * summary got too long, and the next scene starts. The scenes are the first ones that are not done, in the order of the planner.
 * <p>
 * The run is one entry of the panel of the runs (source {@link #SOURCE}), its Stop stops the work in hand (the generation, what follows
 * the part, the summaries) and the scenes after it. It does not start while a step that follows a part of the book may wait for the
 * author: nobody would be there to decide. A stop or a failure ends it where it is: the scenes written stay ticked, the scene in hand is
 * not ticked (its part stays in the story).
 */
public interface PlannerRunService {

    /** The source of the run in the registry. */
    String SOURCE = "planner-run";

    /** The default of {@link Options#summarizeOver()}. */
    long DEFAULT_SUMMARIZE_OVER = 12_000;

    /** The default of {@link Options#keepUnsummarized()}. */
    long DEFAULT_KEEP_UNSUMMARIZED = 4_000;

    /**
     * @param scenes           how many scenes, the first ones that are not done (more than there are is all of them)
     * @param summarize        whether the book is summarized after a scene
     * @param summarizeOver    the tokens of the parts without a summary over which the book is summarized
     * @param keepUnsummarized the tokens of the newest parts that keep no summary when it is: the summaries end at the end of a part, so
     *                         at least this much of the story after them is sent in full
     */
    record Options(int scenes, boolean summarize, long summarizeOver, long keepUnsummarized) {
        public Options {
            if (scenes < 1) {
                throw new IllegalArgumentException("scenes");
            }
            if (summarize && (summarizeOver < 1 || keepUnsummarized < 0 || keepUnsummarized >= summarizeOver)) {
                throw new IllegalArgumentException("The text kept without a summary must be less than the text that starts the summaries");
            }
        }
    }

    /**
     * Where the run is shown. Everything is optional.
     */
    interface Display {

        /** The story that shows the generations as its own (the part streams in), null when none. */
        default GenerationView view() {
            return null;
        }

        /** The page (the Vaadin {@code UI}) the run belongs to: closing it stops the generation in hand, and with it the run. */
        default Object page() {
            return null;
        }

        /** A scene was written and what follows it is over: a page that does not show the generations reads the story again. */
        default void sceneWritten() {
        }

        /**
         * The run ended: how, and the text for the author (how many scenes were written, where and why it stopped). On the thread of
         * the run; the page may be gone.
         */
        default void ended(Runs.Outcome outcome, String message) {
        }
    }

    /**
     * Checks what {@link #start} checks besides the scenes: the book has a model, its scenes are not being written and no step that
     * follows a part may wait for the author. For the page, before it asks for the options.
     *
     * @throws IllegalStateException with the reason
     */
    void checkCanStart(Manuscript book) throws Exception;

    /**
     * Starts the run on a thread of its own, in the request scope of the caller (the user).
     *
     * @return the run of the registry
     * @throws IllegalStateException when no scene is left to write, the book has no model, the scenes of the book are being written
     *                               already or a step that follows a part may wait for the author (the message says which)
     */
    Runs.Run start(Manuscript book, Options options, Display display) throws Exception;

    /** Whether the scenes of the book are being written now. */
    boolean isRunning(Manuscript book);
}
