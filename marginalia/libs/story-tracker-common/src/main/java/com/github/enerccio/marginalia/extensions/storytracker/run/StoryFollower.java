package com.github.enerccio.marginalia.extensions.storytracker.run;

import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.impl.generation.AfterPart;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationControllerEvent;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationControllerEvent.EventChain;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationProperties;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationRequest;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationRequestType;
import com.github.enerccio.marginalia.domain.service.impl.generation.dto.GenerationOutcome;
import com.github.enerccio.marginalia.extensions.storytracker.process.TrackerProcess;
import org.slf4j.Logger;

import java.util.function.Supplier;

/**
 * What makes a tracker follow the story by itself: the step after a generated part, the reading just before a prompt is built, and
 * taking back what came from a part that was regenerated. The extension of the tracker registers them with the generation.
 *
 * @param <P> the proposal of the tracker
 */
public final class StoryFollower<P extends TrackerRun.Proposal> {

    /** What the tracker says about a book. Asked for every generation of every user. */
    public interface Book {

        /** Whether the tracker is used in the book; nothing is read or aligned where it is not. */
        boolean isTracked(Manuscript manuscript) throws Exception;

        /** Whether the model reads the parts and the changes are applied without the user. */
        boolean readsByItself(Manuscript manuscript) throws Exception;

        /** The open tabs show how many parts wait: they read the branch again. */
        void changed(Manuscript manuscript);

        /**
         * A generation starts and the book does not read by itself. By default the state is only brought in line with the branch.
         *
         * @param replaced the part the generation replaces, it and the later ones are left alone; may be {@code null}
         */
        default void withoutModel(Manuscript manuscript, String replaced) throws Exception {
        }
    }

    private final TrackerRuns<P> runs;
    private final TrackerProcess<?> process;
    private final Book book;
    private final Logger log;

    public StoryFollower(TrackerRuns<P> runs, TrackerProcess<?> process, Book book, Logger log) {
        this.runs = runs;
        this.process = process;
        this.book = book;
        this.log = log;
    }

    /**
     * The step after a generated part, once its text is final (annotation, redraft, translations): the part is read then, while the
     * author reads it, instead of making the next generation wait.
     *
     * @param key  the key of the binding
     * @param name the name of the step in the panel of what follows the part
     */
    public AfterPart.Binding afterPart(String key, Supplier<String> name) {
        return new AfterPart.Binding(key, name, AfterPart.Stage.EXTRACT, AfterPart.Mode.PARALLEL, new AfterPart.Handler() {
            @Override
            public boolean appliesTo(Manuscript manuscript) throws Exception {
                // a new part is one more that waits
                book.changed(manuscript);
                return book.isTracked(manuscript) && book.readsByItself(manuscript);
            }

            @Override
            public void run(AfterPart.Context context) throws Exception {
                readFinishedPart(context);
            }
        });
    }

    /**
     * A run reads what waits, on its own thread, a part of the panel's entry of what follows the part; the step waits for it. A book
     * that is being read already reads the part with that run (it reads on from its cursor). Otherwise the next generation reads what
     * is left, see {@link #beforePrompt}.
     */
    private void readFinishedPart(AfterPart.Context context) throws Exception {
        TrackerRun<P> run;
        try {
            run = runs.start(context.getManuscript(), false, null);
        } catch (IllegalStateException e) {
            log.debug("The story is being processed already: {}", e.getMessage());
            context.skip();
            return;
        }
        context.onStop(run::cancel);
        context.await(run.whenFinished());
        TrackerRun.Status<P> status = run.getStatus();
        if (status.phase() == TrackerRun.Phase.FAILED) {
            throw new IllegalStateException(status.message());
        }
        if (status.phase() == TrackerRun.Phase.CANCELLED) {
            throw new AfterPart.Stopped();
        }
    }

    /**
     * Just in time: a generation that starts proves the parts before it are final, so the ones not read yet are read now (when the book
     * applies without asking), before the prompt is built; the generation waits for it. What came from a part that this generation
     * replaces and the ones after it is undone first, in every book, and they are left alone. A review is never forced on the user in the middle of a generation: it is started from the tab. A
     * failure only means the prompt is built from the state as it is.
     */
    public void beforePrompt(Manuscript manuscript, GenerationRequest request) {
        String replaced = replacedPart(request);
        if (replaced != null) {
            undoReplaced(manuscript, replaced);
        }
        try {
            if (!book.isTracked(manuscript)) {
                return;
            }
            // a swipe or another branch takes back what came from the parts that are not on it any more
            process.align(manuscript);
            if (book.readsByItself(manuscript)) {
                runs.start(manuscript, false, replaced).whenFinished().get();
            } else {
                book.withoutModel(manuscript, replaced);
            }
        } catch (IllegalStateException e) {
            // a run of the tab is going on: the generation does not start another
            log.debug("The story is being processed already: {}", e.getMessage());
        } catch (Exception e) {
            log.warn("Failed to process the story before the prompt: {}", e.getMessage(), e);
        }
    }

    /** The part a regenerate or a swipe replaces, {@code null} for a new part. */
    private static String replacedPart(GenerationRequest request) {
        return request != null && request.getRequestType() != GenerationRequestType.NEW_MESSAGE && request.getNode() != null
                ? request.getNode().getUuid() : null;
    }

    private void undoReplaced(Manuscript manuscript, String replaced) {
        try {
            TrackerRun<P> running = runs.running(manuscript);
            if (running != null) {
                running.leave(replaced);
            }
            process.undoReplaced(manuscript, replaced);
        } catch (Exception e) {
            log.warn("Failed to undo what was read from a part that is generated again: {}", e.getMessage(), e);
        }
    }

    /**
     * The end of a generation that replaced a part. When the old text stayed (it was stopped or failed), what was undone for it is put
     * back; when a regenerated part has a new text, what was still read from the old one meanwhile is taken back. A listener of the end
     * of a generation.
     */
    public void dropRegenerated(GenerationControllerEvent event, EventChain chain) {
        try {
            GenerationRequest request = event.getRequest();
            String replaced = replacedPart(request);
            if (replaced != null && event.getManuscript() != null && process.putBack(event.getManuscript(), replaced)) {
                return;
            }
            if (request != null && request.getRequestType() == GenerationRequestType.REGENERATE && request.getNode() != null
                    && event.getManuscript() != null && producedNewText(event)) {
                process.dropFrom(event.getManuscript(), request.getNode().getUuid());
            }
        } catch (Exception e) {
            log.warn("Failed to take back what was read from a regenerated part: {}", e.getMessage(), e);
        } finally {
            chain.next();
        }
    }

    /** A regenerate that was stopped or failed before any text came leaves the old text: nothing is taken back then. */
    private static boolean producedNewText(GenerationControllerEvent event) {
        if (event.getProperty(GenerationProperties.OUTCOME) == GenerationOutcome.COMPLETED) {
            return true;
        }
        ChatMessage original = event.getProperty(GenerationProperties.ORIGINAL_MESSAGE);
        ChatMessage now = event.getMessage();
        String text = now == null ? null : now.getResponse();
        return text != null && !text.isBlank() && (original == null || !text.equals(original.getResponse()));
    }
}
