package com.github.enerccio.marginalia.domain.service;

import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.loc.Localization;

/**
 * A change of a lorebook of a book an agent works on: the lorebooks of the book (the one it links and its subbooks) are
 * locked with the book, see {@link AgentRunService#checkNotLocked(com.github.enerccio.marginalia.domain.model.impl.Lorebook)}.
 * The screens show such a lorebook read only.
 */
public class LorebookLockedException extends ManuscriptLockedException {

    public LorebookLockedException(String agentName) {
        super("The lorebook is locked by the agent " + agentName + ", pause or stop its run to change the lorebook", agentName);
    }

    @Override
    public String describe(Localization loc) {
        return String.format(loc.getValue(M_L.ERROR_LOREBOOK_LOCKED), getAgentName());
    }
}
