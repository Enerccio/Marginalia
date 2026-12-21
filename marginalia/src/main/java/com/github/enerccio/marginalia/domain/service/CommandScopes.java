package com.github.enerccio.marginalia.domain.service;

import com.github.enerccio.marginalia.domain.model.impl.AgentRun;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.command.CommandScope;
import com.github.enerccio.llm.commons.domain.service.command.CommandScopeSource;

/**
 * Makes the {@link CommandScope}s commands run in.
 */
public interface CommandScopes extends CommandScopeSource {

    /**
     * The scope of the user at the command bar: the book that is open in their session (read again every time it is asked,
     * the user may open another one), asking by a dialog.
     */
    @Override
    CommandScope session();

    /**
     * As {@link #session()}, typed into the command bar of a story that shows the generations its commands start
     * ({@link CommandScope#getGenerationView()}).
     *
     * @param view the story, null for none (then it is {@link #session()})
     */
    CommandScope session(GenerationView view);

    /**
     * The scope of the run of an agent: the working copy of the run, whichever it is at the moment (a resumed run may have
     * a new one), never the book of the user.
     *
     * @throws IllegalArgumentException when the run does not exist
     */
    CommandScope forRun(AgentRun run);

    /**
     * The scope of a template that runs a command (the {@code command} macro): the given book, as it is stored at the
     * moment, whoever has it open. Nobody is asked anything: a question is answered with no.
     *
     * @throws IllegalArgumentException when the book does not exist
     */
    CommandScope forManuscript(Manuscript manuscript);

    /**
     * {@link #forManuscript(Manuscript)} whose results go to a model with that content rating limit (null for none), see
     * {@link CommandScope#getRatingLimit()}.
     */
    CommandScope forManuscript(Manuscript manuscript, com.github.enerccio.marginalia.domain.collections.ContentRating limit);

    /**
     * The scope of a call of the HTTP API: the given book, as it is stored at the moment, or no book for a command that needs none.
     * Nobody can be asked: a question is answered with {@code confirm}, what the caller sent with the call.
     *
     * @param manuscript the book, null for none
     * @throws IllegalArgumentException when the book is given and does not exist
     */
    CommandScope forApi(Manuscript manuscript, boolean confirm);

}
