package com.github.enerccio.marginalia.domain.service.command;

import com.github.enerccio.llm.commons.domain.service.command.BaseCommandScope;
import com.github.enerccio.llm.commons.domain.service.command.CommandContext;

import com.github.enerccio.marginalia.domain.model.impl.*;
import com.github.enerccio.llm.commons.domain.model.impl.*;
import com.github.enerccio.marginalia.domain.service.GenerationView;
import com.github.enerccio.marginalia.domain.collections.ContentRating;

/**
 * What a command works on and who answers its questions: the book, the lorebooks of the book and the way to ask for a
 * confirmation. A command gets it with {@link #of(CommandContext)}, so it needs neither the open window nor the
 * session, and the same command works for the user at the command bar (the scope of the open book) and for an agent (the
 * scope of its working copy), see {@link com.github.enerccio.marginalia.domain.service.CommandScopes}.
 * <p>
 * The scope is also the <b>cage</b>: a part, a lorebook or an entry is reached through it by the uuid, and only the ones
 * that belong to the book of the scope (its parts, its lorebook and the subbooks of it, however deep) are found. A uuid of
 * anything else, a part of another book or a lorebook the book does not use, is refused as if it did not exist, so a
 * command can't be aimed outside of the book by what it is given.
 */
public interface CommandScope extends BaseCommandScope {

    /**
     * The scope of the context of a command of the application: the application runs every command in a {@code CommandScope}.
     *
     * @throws IllegalStateException when the command runs in a scope of something else
     */
    static CommandScope of(CommandContext context) {
        if (context.getScope() instanceof CommandScope scope) {
            return scope;
        }
        throw new IllegalStateException("The command does not run in the scope of a book");
    }


    /**
     * The book the command works on, as it is stored now.
     *
     * @return null when there is none (nothing is open)
     */
    Manuscript getManuscript() throws Exception;

    /**
     * The root lorebook of the book; null when the book has none.
     */
    Lorebook getLorebook() throws Exception;

    /**
     * The run of the agent that calls the command; null when the user does.
     */
    AgentRun getRun();

    /**
     * The AI and the protocol of work a command starts when the user did not choose a model: for an agent the model of the agent
     * (when its definition says to use it) else the model of its book, so a command of an extension that calls a model (the Lore
     * Generator) writes with it and not with some default of the user. Null when there is no choice to make here: the user at the
     * command bar has their own defaults, which the command then uses; the book has no model either.
     */
    default ModelChoice getModel() throws Exception {
        return null;
    }

    /**
     * An AI and the protocol to ask it with; the protocol may be null.
     */
    record ModelChoice(AI ai, Protocol protocol) {
    }

    /**
     * The story that shows a generation the command starts (the story tab of the command bar the user typed the command into), null
     * when nothing does (an agent, a template, a command bar that is not in a story): the generation then runs with no page.
     */
    default GenerationView getGenerationView() {
        return null;
    }

    /**
     * The content rating limit of the model the results of the commands go to (see
     * {@link com.github.enerccio.marginalia.domain.service.ContentGate}): for an agent the strictest limit of the models it can
     * use. The lorebooks above it, and everything under them, are not in the cage: they are not listed nor found by their
     * uuid, as if they did not exist. Null when there is no limit (the user at the command bar).
     */
    default ContentRating getRatingLimit() throws Exception {
        return null;
    }

    @Override
    default boolean isAgent() {
        return getRun() != null;
    }

    /**
     * Asks a yes/no question of whoever is behind the call and waits for the answer. The user at the command bar gets a
     * dialog; an agent is not asked again, what it may do without asking was decided when the command was called (the
     * destructive mode of the agent), so the answer is yes. Gives {@code false} when the answer is no, when the run is
     * terminated meanwhile and when nobody can be asked.
     *
     * @param context the context of the command that asks, to see whether it was stopped
     */
    @Override
    boolean confirm(CommandContext context, String question) throws InterruptedException;

    /**
     * The part of the book with that uuid.
     *
     * @throws IllegalArgumentException when it is not a part of the book of the scope, or is deleted
     */
    ChatMessage resolveMessage(String uuid) throws Exception;

    /**
     * The lorebook with that uuid, which has to be the lorebook of the book or one of its subbooks, however deep.
     *
     * @throws IllegalArgumentException when it is not one of them, or is deleted
     */
    Lorebook resolveLorebook(String uuid) throws Exception;

    /**
     * A lorebook of the book that is not one of its lorebooks any more, because a command deleted it or took it out of its
     * parent, so that it can be brought back (the lorebook and its entries stay as they were). It has to be one that the
     * caller was given before, which for an agent is a lorebook of its working copy that it has a handle for. A lorebook
     * that is still used is returned as well.
     *
     * @throws IllegalArgumentException when it is no such lorebook; the user at the command bar has no unused lorebooks,
     *                                  they restore from the trash
     */
    default Lorebook resolveUnusedLorebook(String uuid) throws Exception {
        return resolveLorebook(uuid);
    }

    /**
     * The entry with that uuid, which has to be an entry of one of the lorebooks of the book.
     *
     * @throws IllegalArgumentException when it is not one, or is deleted
     */
    LorebookEntry resolveEntry(String uuid) throws Exception;

    /**
     * The annotation with that uuid, which has to be an annotation of a part of the book of the scope.
     *
     * @throws IllegalArgumentException when it is not one, or is deleted
     */
    default Annotation resolveAnnotation(String uuid) throws Exception {
        throw new IllegalArgumentException("The annotation does not exist");
    }

}
