package com.github.enerccio.marginalia.domain.service;

import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/**
 * What lore a model may be sent. A lorebook has a {@link ContentRating} (none is general), an AI a limit (none is no limit);
 * a lorebook whose rating is above the limit is hidden from the model, and so is everything under it: its subbooks however
 * deep, also one that is a subbook of a lorebook the model sees as well. Everything that puts lore into a request (the
 * generation, the summaries, the redrafts, the agents through their command scope) asks here with the AI it sends to.
 */
public interface ContentGate {

    /** The key of the limit in the attributes of the AI. */
    String AI_LIMIT_ATTRIBUTE = "contentRatingLimit";

    /** The limit of the AI; null when it has none (or there is no AI): it may be sent everything. */
    ContentRating limitOf(AI ai);

    /** Sets the limit into the attributes of the AI (null removes it); the caller saves the AI. */
    void setLimit(AI ai, ContentRating limit);

    /** The strictest limit of the AIs (null ones are left out); null when none of them has a limit. */
    ContentRating strictest(Collection<AI> ais);

    /**
     * The lorebooks of the tree from the root that a model with the limit sees, the root first and then the subbooks level by
     * level, each once (deleted and disabled ones included, as {@link LorebookService#getSubbooks(Lorebook)} gives them). With no
     * limit, all of them; empty when the root itself is hidden.
     */
    List<Lorebook> visible(Lorebook root, ContentRating limit) throws Exception;

    /**
     * {@link #visible(Lorebook, ContentRating)} with the limit of the AI: the lorebooks of the tree that may go into a request to
     * it. A plugin that walks the lorebooks of a book to send their entries to a model uses this instead of its own walk.
     */
    List<Lorebook> visibleTo(Lorebook root, AI ai) throws Exception;

    /** The ids of the lorebooks of the tree from the root that a model with the limit does not see; empty with no limit. */
    Set<Long> hidden(Lorebook root, ContentRating limit) throws Exception;

    /**
     * The rating the lorebook has in the tree from the root: the highest of its own and of every lorebook it is under (the lowest
     * limit that sees it). Lore taken out of the lorebook may go only where this is not lower.
     */
    ContentRating effective(Lorebook root, Lorebook book) throws Exception;
}
