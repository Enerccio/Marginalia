package com.github.enerccio.marginalia.domain.agents;

import com.github.enerccio.llm.commons.domain.service.CommandBundleService;
import com.github.enerccio.llm.commons.domain.service.CommandService;
import com.github.enerccio.llm.commons.domain.service.command.CommandDefinition;
import com.github.enerccio.llm.commons.domain.security.model.User;
import com.github.enerccio.marginalia.domain.collections.AgentRunStatus;
import com.github.enerccio.marginalia.domain.model.impl.*;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.marginalia.domain.service.AgentMergeService.MergeSelection;
import com.github.enerccio.marginalia.domain.service.agent.AgentCommandBundles;
import com.github.enerccio.marginalia.domain.service.agent.MergePlan;
import com.github.enerccio.marginalia.domain.service.agent.MergePlan.Item;
import com.github.enerccio.marginalia.domain.service.agent.MergePlan.Kind;
import com.github.enerccio.marginalia.test.AgentTestBase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * An agent of a lorebook: it works on a copy of the lorebook and its subbooks (carried by a hidden book without a story), calls
 * only the commands of the lorebooks, and its changes are reviewed and taken over into the lorebook like those of a book agent.
 */
class LorebookAgentTest extends AgentTestBase {

    @Autowired
    private AgentMergeService mergeService;

    @Autowired
    private CommandBundleService commandBundleService;

    @Autowired
    private LorebookService lorebookService;

    @Autowired
    private LorebookEntryService lorebookEntryService;

    @Autowired
    private ChatMessageService chatMessageService;

    @Autowired
    private CommandService commandService;

    private User user;
    private Lorebook root;
    private Lorebook places;
    private Agent agent;

    @BeforeEach
    void setUp() throws Exception {
        user = loginAgentUser();
        root = new Lorebook();
        root.setName("lore");
        root.setSubbooks(new ArrayList<>());
        root = lorebookService.save(root);
        entry(root, "dragon", "a red dragon");
        entry(root, "castle", "a grey castle");
        places = lorebookService.createSubbook(root, "places");
        entry(places, "village", "a small village");
        agent = agentService.save(newLorebookAgent(root));
    }

    private Agent newLorebookAgent(Lorebook lorebook) throws Exception {
        Agent created = new Agent();
        created.setName(uniqueName("lore-agent"));
        created.setLorebook(lorebook);
        created.getModelProfiles().add(profile("overseer"));
        return created;
    }

    private LorebookEntry entry(Lorebook lorebook, String name, String payload) throws Exception {
        LorebookEntry entry = new LorebookEntry();
        entry.setLorebook(lorebook);
        entry.setName(name);
        entry.setPayload(payload);
        return lorebookEntryService.save(entry);
    }

    private LorebookEntry entryOf(Lorebook lorebook, String name) throws Exception {
        return lorebookEntryService.getEntriesForLorebook(lorebook).stream().filter(e -> name.equals(e.getName())).findFirst().orElse(null);
    }

    private Lorebook copyRoot(AgentRun run) throws Exception {
        return lorebookService.find(agentRunService.find(run.getId()).getWorkingCopy().getLorebook());
    }

    private Lorebook subbook(Lorebook parent, String name) throws Exception {
        return lorebookService.getSubbooks(parent).stream().filter(l -> name.equals(l.getName())).findFirst().orElse(null);
    }

    private AgentRun finish(AgentRun run) throws Exception {
        AgentRun current = agentRunService.find(run.getId());
        return current.getStatus() == AgentRunStatus.DONE ? current : agentRunService.transition(current, AgentRunStatus.DONE, "report");
    }

    // --- the agent

    @Test
    void aLorebookHasAtMostOneAgentAndAnAgentHasOneTarget() throws Exception {
        assertThat(agent.isLorebookAgent()).isTrue();
        assertThat(agentService.findForLorebook(root).getId()).isEqualTo(agent.getId());
        assertThat(agentService.findLorebookNames(List.of(agent))).containsEntry(agent.getUuid(), "lore");

        assertThatThrownBy(() -> agentService.save(newLorebookAgent(root))).isInstanceOf(IllegalStateException.class);

        Agent both = newLorebookAgent(places);
        both.setManuscript(manuscript());
        assertThatThrownBy(() -> agentService.save(both)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void aLorebookAgentWithoutItsOwnPromptGetsTheLorebookPrompt() throws Exception {
        assertThat(agentService.getSystemPrompt(agent)).contains("lorebook").doesNotContain("MANUSCRIPT CHRONICLE");
    }

    @Test
    void deletingTheLorebookDeletesItsAgent() throws Exception {
        lorebookService.delete(lorebookService.find(root.getId()), false);

        Agent deleted = agentService.findForUser(agent.getUuid());
        assertThat(deleted == null || deleted.isDeleted()).isTrue();
        assertThat(agentService.findForLorebook(root)).isNull();
    }

    /** A command of an extension of the library: it can't be a {@code LorebookAgentCommands}. */
    public static class NameSuite {
        @com.github.enerccio.llm.commons.domain.traits.Command(commandName = "lorebook-agent-test-names", humanNameText = "Names")
        public void names(com.github.enerccio.llm.commons.domain.service.command.CommandContext context) {
        }
    }

    @Test
    void theAdministratorMapsACommandOfAnExtensionToTheLorebookAgents() throws Exception {
        NameSuite suite = new NameSuite();
        commandService.registerCommands(suite);
        try {
            CommandDefinition names = commandService.getCommands("lorebook-agent-test-names").getFirst();
            assertThat(AgentCommandBundles.admitted(commandBundleService, agent).test(names)).isFalse();

            loginAdmin();
            commandBundleService.setChoice(AgentCommandBundles.LOREBOOK, "lorebook-agent-test-names", true);
            assertThat(AgentCommandBundles.admitted(commandBundleService, agent).test(names)).isTrue();

            // a book agent had it all along; taking it out of the book bundle leaves the lorebook one alone
            commandBundleService.setChoice(AgentCommandBundles.BOOK, "lorebook-agent-test-names", false);
            assertThat(commandBundleService.members(AgentCommandBundles.BOOK).test(names)).isFalse();
            assertThat(AgentCommandBundles.admitted(commandBundleService, agent).test(names)).isTrue();
            commandBundleService.setChoice(AgentCommandBundles.LOREBOOK, "lorebook-agent-test-names", null);
            commandBundleService.setChoice(AgentCommandBundles.BOOK, "lorebook-agent-test-names", null);
        } finally {
            commandService.unregisterCommands(suite);
        }
    }

    @Test
    void aLorebookAgentCallsOnlyTheCommandsOfTheLorebooks() throws Exception {
        Predicate<CommandDefinition> admitted = AgentCommandBundles.admitted(commandBundleService, agent);
        Set<String> names = commandService.getCommands().stream().filter(admitted).map(CommandDefinition::commandName)
                .collect(Collectors.toSet());

        assertThat(names).contains("list-lorebooks", "list-lore-entries", "get-lore-entry", "create-lore-entry", "copy-lore-entry",
                "merge-lore-entries", "copy-lorebook", "merge-lorebooks", "search-replace-lore-entries");
        assertThat(names).doesNotContain("list-parts", "get-part", "set-lorebook", "preview-lore-activation", "next");
    }

    // --- the run

    @Test
    void aRunWorksOnACopyOfTheLorebookAndLocksTheOriginal() throws Exception {
        AgentRun run = agentRunService.start(agent);

        Manuscript carrier = agentRunService.find(run.getId()).getWorkingCopy();
        assertThat(carrier.isAgentic()).isTrue();
        assertThat(chatMessageService.getAllMessages(carrier)).isEmpty();
        Lorebook copy = copyRoot(run);
        assertThat(copy.getId()).isNotEqualTo(root.getId());
        assertThat(copy.isAgentic()).isTrue();
        assertThat(entryOf(copy, "dragon").getText(null)).isEqualTo("a red dragon");
        assertThat(entryOf(subbook(copy, "places"), "village")).isNotNull();

        assertThat(agentRunService.findLockingRun(lorebookService.find(places.getId())).getId()).isEqualTo(run.getId());
        LorebookEntry dragon = entryOf(root, "dragon");
        dragon.setPayload("changed while locked");
        assertThatThrownBy(() -> lorebookEntryService.update(dragon)).isInstanceOf(LorebookLockedException.class);
    }

    @Test
    void theChangesOfTheRunAreTakenOverIntoTheLorebook() throws Exception {
        Manuscript book = manuscript();
        book.setLorebook(root);
        book = manuscriptService.save(book);
        AgentRun run = agentRunService.start(agent);
        Lorebook copy = copyRoot(run);
        LorebookEntry dragon = entryOf(copy, "dragon");
        dragon.setPayload("a black dragon");
        lorebookEntryService.update(dragon);
        entry(subbook(copy, "places"), "harbor", "a busy harbor");
        lorebookEntryService.deleteEntry(copy, entryOf(copy, "castle"));
        lorebookService.createSubbook(copy, "people");

        run = finish(run);
        MergePlan plan = mergeService.plan(run);

        assertThat(plan.bookChanged()).isFalse();
        assertThat(plan.items()).extracting(Item::kind).containsOnly(Kind.LOREBOOK, Kind.ENTRY);
        mergeService.apply(run, new MergeSelection(plan.items().stream().map(Item::id).collect(Collectors.toSet()), Map.of(), false));

        Lorebook original = lorebookService.find(root.getId());
        assertThat(entryOf(original, "dragon").getText(null)).isEqualTo("a black dragon");
        assertThat(entryOf(original, "castle")).isNull();
        assertThat(entryOf(subbook(original, "places"), "harbor").getText(null)).isEqualTo("a busy harbor");
        Lorebook people = subbook(original, "people");
        assertThat(people).isNotNull();
        assertThat(people.isAgentic()).isFalse();
        // the book that uses the lorebook is not touched beyond it
        assertThat(manuscriptService.find(book.getId()).getLorebook().getId()).isEqualTo(root.getId());
    }

    @Test
    void aResumeTakesTheChangesOfTheUserIntoTheCopy() throws Exception {
        AgentRun run = agentRunService.start(agent);
        run = agentRunService.pause(agentRunService.find(run.getId()));
        LorebookEntry village = entryOf(lorebookService.find(places.getId()), "village");
        village.setPayload("a village by the sea");
        lorebookEntryService.update(village);

        run = agentRunService.resume(agentRunService.find(run.getId()));

        assertThat(entryOf(subbook(copyRoot(run), "places"), "village").getText(null)).isEqualTo("a village by the sea");
    }
}
