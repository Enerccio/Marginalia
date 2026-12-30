package com.github.enerccio.marginalia.domain.service.impl;

import com.github.enerccio.llm.commons.domain.components.ModelReplacement;
import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.domain.service.AIService;
import com.github.enerccio.llm.commons.domain.service.ModelScope;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.marginalia.domain.model.AgentModelProfile;
import com.github.enerccio.marginalia.domain.model.impl.Agent;
import com.github.enerccio.marginalia.domain.model.impl.AgentRun;
import com.github.enerccio.marginalia.domain.service.AgentRunService;
import com.github.enerccio.marginalia.domain.service.AgentService;
import com.github.enerccio.marginalia.domain.service.HelpAssistantService;
import com.github.enerccio.marginalia.loc.M_L;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

/**
 * The area of the agents: every model of each agent, and for an administrator the model of the help assistant (which has to be their own, so
 * it stays when the new one is shared by somebody else).
 */
public class AgentModelScope implements ModelScope {

    /** The id of the area. */
    public static final String ID = "agents";

    @Autowired
    private AgentService agentService;

    @Autowired
    private AgentRunService agentRunService;

    @Autowired
    private AIService aiService;

    @Autowired
    private HelpAssistantService helpAssistantService;

    @Override
    public String getId() {
        return ID;
    }

    @Override
    public String getLabel(Localization loc) {
        return loc.getValue(M_L.LABEL_AGENTS);
    }

    @Override
    public String getHelp(Localization loc) {
        return loc.getValue(M_L.HELP_REPLACE_MODEL_AGENTS);
    }

    /** The agents with the model whose run works or waits for the user: it goes on with the model it has. */
    @Override
    public List<String> findUses(AI ai, Localization loc) throws Exception {
        List<String> uses = new ArrayList<>();
        for (Agent agent : agentService.findAllForUser()) {
            if (agent.getModelProfiles().stream().noneMatch(profile -> ai.getUuid().equals(profile.getAiUuid()))) {
                continue;
            }
            AgentRun run = agentRunService.findUnfinished(agent);
            if (run != null && run.getStatus().holdsLock()) {
                uses.add(agent.getName());
            }
        }
        return uses;
    }

    @Override
    public int replace(ModelReplacement replacement) throws Exception {
        int count = 0;
        for (Agent agent : agentService.findAllForUser()) {
            int replaced = 0;
            for (AgentModelProfile profile : agent.getModelProfiles()) {
                if (replacement.matches(profile.getAiUuid())) {
                    profile.setAiUuid(replacement.getTo().getUuid());
                    replaced++;
                }
            }
            if (replaced > 0) {
                agentService.saveWithoutModification(agent);
                count += replaced;
            }
        }
        if (aiService.isAdministrator() && aiService.isOwnedByCurrentUser(replacement.getTo())) {
            HelpAssistantService.Settings help = helpAssistantService.getSettings();
            if (replacement.matches(help.aiUuid())) {
                helpAssistantService.saveSettings(new HelpAssistantService.Settings(replacement.getTo().getUuid(), help.adminPrompt(),
                        help.userPrompt(), help.adminData()));
                count++;
            }
        }
        return count;
    }
}
