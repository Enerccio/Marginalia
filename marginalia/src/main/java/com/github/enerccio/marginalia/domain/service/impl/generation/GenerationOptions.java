package com.github.enerccio.marginalia.domain.service.impl.generation;

import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.domain.model.impl.Protocol;
import com.github.enerccio.llm.commons.domain.service.run.Runs;
import org.springframework.web.context.request.RequestAttributes;

/**
 * What a caller can decide about one generation besides the turn itself. Every part is optional, {@code null} means
 * the default, so {@link #defaults()} is what the user interface uses.
 *
 * @param ai AI used for this generation, the manuscript's AI when {@code null}. Never stored in the manuscript.
 * @param protocol protocol used for this generation, the manuscript's protocol when {@code null}.
 * @param context request context the worker threads of the generation run in (it resolves the session scoped
 *                beans, ie the user), a copy of the context of the calling thread when {@code null}.
 * @param afterPart whether what the book does after a part ({@link AfterPart}: the automatic annotation, the translation...) follows a
 *                  completed generation; true but for an agent, which does those steps by its own commands.
 * @param page the page (the Vaadin {@code UI}) that shows the generation, the current one of the calling thread when {@code null}:
 *             for a generation started on another thread for a page (a command of the story's command bar). A closed page stops the
 *             generation, and what follows the part opens its windows there.
 * @param pausedWith the run whose pause also holds what follows the part (the planner's Write automatically, which waits for it): its
 *                   steps wait while that run is paused, null for none.
 */
public record GenerationOptions(AI ai, Protocol protocol, RequestAttributes context, boolean afterPart, Object page, Runs.Run pausedWith) {

    private static final GenerationOptions DEFAULTS = new GenerationOptions(null, null, null);

    public GenerationOptions(AI ai, Protocol protocol, RequestAttributes context) {
        this(ai, protocol, context, true);
    }

    public GenerationOptions(AI ai, Protocol protocol, RequestAttributes context, boolean afterPart) {
        this(ai, protocol, context, afterPart, null);
    }

    public GenerationOptions(AI ai, Protocol protocol, RequestAttributes context, boolean afterPart, Object page) {
        this(ai, protocol, context, afterPart, page, null);
    }

    public static GenerationOptions defaults() {
        return DEFAULTS;
    }

    public GenerationOptions withModel(AI ai, Protocol protocol) {
        return new GenerationOptions(ai, protocol, context, afterPart, page, pausedWith);
    }

    public GenerationOptions withContext(RequestAttributes context) {
        return new GenerationOptions(ai, protocol, context, afterPart, page, pausedWith);
    }

    /** Nothing follows the generated part (an agent's generation). */
    public GenerationOptions withoutAfterPart() {
        return new GenerationOptions(ai, protocol, context, false, page, pausedWith);
    }

    /** The page that shows the generation (see {@link #page()}). */
    public GenerationOptions withPage(Object page) {
        return new GenerationOptions(ai, protocol, context, afterPart, page, pausedWith);
    }

    /** The run whose pause also holds what follows the part (see {@link #pausedWith()}). */
    public GenerationOptions withPausedWith(Runs.Run run) {
        return new GenerationOptions(ai, protocol, context, afterPart, page, run);
    }
}
