package com.github.enerccio.marginalia.domain.agents;

import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.domain.service.CommandService;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.model.AgentModelProfile;
import com.github.enerccio.marginalia.domain.model.impl.*;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.marginalia.domain.service.command.CommandScope;
import com.github.enerccio.marginalia.test.AgentTestBase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * An agent sees only the lorebooks of its working copy that all of its models may be sent (see {@link ContentGate}); the copy
 * keeps the ratings of the lorebooks.
 */
class ContentRatingAgentTest extends AgentTestBase {

    @Autowired
    private ContentGate contentGate;

    @Autowired
    private LorebookService lorebookService;

    @Autowired
    private LorebookEntryService lorebookEntryService;

    @Autowired
    private CommandService commandService;

    @Autowired
    private CommandScopes commandScopes;

    private Manuscript book;

    @BeforeEach
    void setUp() throws Exception {
        loginAgentUser();
        Lorebook smut = new Lorebook();
        smut.setName("Smut");
        smut.setRating(ContentRating.EXPLICIT);
        smut.setSubbooks(new ArrayList<>());
        smut = lorebookService.save(smut);
        LorebookEntry bed = new LorebookEntry();
        bed.setLorebook(smut);
        bed.setName("Bed");
        bed.setPayload("What happened in bed.");
        lorebookEntryService.save(bed);
        Lorebook world = new Lorebook();
        world.setName("World");
        world.setSubbooks(new ArrayList<>(List.of(smut)));
        world = lorebookService.save(world);
        book = manuscript();
        book.setLorebook(world);
        book = manuscriptService.save(book);
    }

    private AgentModelProfile limitedProfile(String role, ContentRating limit) throws Exception {
        AgentModelProfile profile = profile(role);
        AI ai = aiService.find(aiService.find(profile.getAiUuid()));
        contentGate.setLimit(ai, limit);
        aiService.save(ai);
        return profile;
    }

    private Agent agent(AgentModelProfile... profiles) throws Exception {
        Agent agent = new Agent();
        agent.setName(uniqueName("agent"));
        agent.setManuscript(book);
        agent.getModelProfiles().addAll(List.of(profiles));
        return agentService.save(agent);
    }

    @Test
    void theAgentGetsTheStrictestLimitOfItsModelsAndDoesNotSeeWhatIsAboveIt() throws Exception {
        AgentRun run = agentRunService.start(agent(profile("overseer"), limitedProfile("helper", ContentRating.MATURE)));
        CommandScope scope = commandScopes.forRun(run);

        assertThat(scope.getRatingLimit()).isEqualTo(ContentRating.MATURE);
        Lorebook copyRoot = scope.getLorebook();
        Lorebook copySmut = lorebookService.getSubbooks(copyRoot).getFirst();
        // the working copy keeps the rating
        assertThat(copySmut.getRating()).isEqualTo(ContentRating.EXPLICIT);
        String listed = (String) commandService.executeLine("/list-lorebooks", false, scope).get(30, TimeUnit.SECONDS);
        assertThat(listed).contains("World").doesNotContain("Smut");
        assertThatThrownBy(() -> scope.resolveLorebook(copySmut.getUuid())).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void anAgentWhoseModelsHaveNoLimitSeesEverything() throws Exception {
        AgentRun run = agentRunService.start(agent(profile("overseer")));
        CommandScope scope = commandScopes.forRun(run);

        assertThat(scope.getRatingLimit()).isNull();
        String listed = (String) commandService.executeLine("/list-lorebooks", false, scope).get(30, TimeUnit.SECONDS);
        assertThat(listed).contains("World", "Smut");
    }
}
