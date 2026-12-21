package com.github.enerccio.marginalia.domain.service.agent;

import com.github.enerccio.llm.commons.domain.service.CommandBundleService;
import com.github.enerccio.llm.commons.domain.service.command.CommandBundle;
import com.github.enerccio.llm.commons.domain.service.command.CommandDefinition;
import com.github.enerccio.marginalia.domain.model.impl.Agent;
import com.github.enerccio.marginalia.domain.service.command.LorebookAgentCommands;
import com.github.enerccio.marginalia.loc.M_L;

import java.util.function.Predicate;

/**
 * The command bundles of the agents: {@link #BOOK} (the agents of a book: every command by default) and {@link #LOREBOOK}
 * (the agents of a lorebook, which have no story: by default the suites that are {@link LorebookAgentCommands}, so a
 * plugin's lorebook commands join it when the plugin is installed). The administrator maps any other command, for example
 * one of an extension of the library, in Admin → Agent commands.
 */
public final class AgentCommandBundles {

    /** The bundle of the agents of a book. */
    public static final String BOOK = "book";

    /** The bundle of the agents of a lorebook. */
    public static final String LOREBOOK = "lorebook";

    private AgentCommandBundles() {
    }

    /** Registers the two bundles, when the application starts. */
    public static void register(CommandBundleService bundles) {
        bundles.registerBundle(new CommandBundle(BOOK, M_L.LABEL_BOOK_AGENTS, M_L.HELP_BOOK_AGENT_COMMANDS, _ -> true));
        bundles.registerBundle(new CommandBundle(LOREBOOK, M_L.LABEL_LOREBOOK_AGENTS, M_L.HELP_LOREBOOK_AGENT_COMMANDS,
                LorebookAgentCommands::isFor));
    }

    /** The bundle of the agent. */
    public static String of(Agent agent) {
        return agent != null && agent.isLorebookAgent() ? LOREBOOK : BOOK;
    }

    /** The bundle of a book agent or of a lorebook agent. */
    public static String of(boolean lorebookAgent) {
        return lorebookAgent ? LOREBOOK : BOOK;
    }

    /** Which commands the agent can be given at all, whatever its own list says: those of its bundle. */
    public static Predicate<CommandDefinition> admitted(CommandBundleService bundles, Agent agent) throws Exception {
        return bundles.members(of(agent));
    }
}
