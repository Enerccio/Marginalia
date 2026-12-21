package com.github.enerccio.marginalia.domain.service.command;

import com.github.enerccio.llm.commons.domain.service.command.CommandDefinition;

/**
 * A suite of commands that a <b>lorebook agent</b> may be given. A lorebook agent works on a copy of a lorebook with its
 * subbooks and has no story, so it is offered only the commands of the suites that implement this (the lorebook commands
 * of the application, and those of an extension that works on lorebooks, such as the Lore Generator); whatever else its
 * allowed commands name is left out. A suite tells apart its commands that need a story with
 * {@link #isForLorebookAgents(String)}.
 */
public interface LorebookAgentCommands {

    /**
     * Whether the command of the suite works without a story, on the lorebooks alone. All of them by default.
     */
    default boolean isForLorebookAgents(String commandName) {
        return true;
    }

    /**
     * Whether a lorebook agent may be given the command.
     */
    static boolean isFor(CommandDefinition definition) {
        return definition != null && definition.instance() instanceof LorebookAgentCommands suite
                && suite.isForLorebookAgents(definition.commandName());
    }
}
