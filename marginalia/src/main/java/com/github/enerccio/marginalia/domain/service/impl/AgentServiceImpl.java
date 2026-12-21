package com.github.enerccio.marginalia.domain.service.impl;

import com.github.enerccio.llm.commons.domain.service.impl.ExtendableServiceImpl;

import com.github.enerccio.marginalia.domain.model.AgentModelProfile;
import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.marginalia.domain.model.impl.Agent;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.llm.commons.domain.model.impl.Protocol;
import com.github.enerccio.llm.commons.domain.model.impl.settings.AppSettings;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.marginalia.domain.repository.AgentRepository;
import com.github.enerccio.llm.commons.domain.security.AdminGuard;
import com.github.enerccio.llm.commons.domain.security.model.Permission;
import com.github.enerccio.llm.commons.domain.security.model.User;
import com.github.enerccio.llm.commons.domain.security.permissions.PermissionType;
import com.github.enerccio.llm.commons.domain.security.service.PermissionService;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.llm.commons.domain.traits.CommonTx;
import com.github.enerccio.llm.commons.domain.traits.CommonTxReadOnly;
import com.github.enerccio.marginalia.loc.MarginaliaLocalization;
import com.github.enerccio.llm.commons.loc.Localization;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Hibernate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;

import java.util.*;

public class AgentServiceImpl extends ExtendableServiceImpl<Agent, AgentRepository> implements AgentService {

    @Autowired
    private MarginaliaLocalization loc;

    @Autowired
    @Lazy
    private ManuscriptService manuscriptService;

    @Autowired
    @Lazy
    private AgentRunService agentRunService;

    @Autowired
    @Lazy
    private AgentVirtualFileSystemService fileSystemService;

    @Autowired
    @Lazy
    private LorebookService lorebookService;

    @Autowired
    private AIService aiService;

    @Autowired
    private ProtocolService protocolService;

    @Autowired
    private PermissionService permissionService;

    @Autowired
    private SettingService settingService;

    @Autowired
    private AdminGuard adminGuard;

    @Override
    @CommonTxReadOnly
    public boolean isAllowed() throws Exception {
        return getGrant(currentUser).allowed();
    }

    @Override
    @CommonTxReadOnly
    public AgentGrant getGrant(User user) throws Exception {
        User holder = user == null || user.getId() == null ? null : userService.find(user.getId());
        if (holder == null || holder.isDeleted()) {
            return new AgentGrant(false, 0, 0, 0);
        }
        // the loaded user has the flag, the session's one does not
        Permission permission = permissionService.getPermission(holder, PermissionType.AGENTS);
        // an administrator needs no permission, but has the limits of one: they know what they need, and a runaway
        // agent is as costly for them as for anybody
        if (holder.isAdmin()) {
            return grantOf(permission);
        }
        if (permission == null || !permission.isGranted()) {
            return new AgentGrant(false, 0, 0, 0);
        }
        return grantOf(permission);
    }

    /**
     * The limits of a permission, the defaults for what is not filled in; null is a permission with no settings.
     */
    private static AgentGrant grantOf(Permission permission) {
        if (permission == null) {
            return new AgentGrant(true, 1, 0, DEFAULT_MAX_AGENTS);
        }
        Integer runs = permission.getAgentsMaxConcurrentRuns();
        Long budget = permission.getAgentsRunTokenBudget();
        Integer agents = permission.getAgentsMaxAgents();
        return new AgentGrant(true, runs == null ? 1 : Math.max(0, runs), budget == null ? 0 : Math.max(0, budget),
                agents == null ? DEFAULT_MAX_AGENTS : Math.max(0, agents),
                positive(permission.getAgentsMaxCopies()),
                positive(permission.getAgentsMaxFileKb()) * 1024L,
                positive(permission.getAgentsMaxWorkspaceMb()) * 1024L * 1024L,
                positive(permission.getAgentsMaxWorkspaceFiles()),
                positive(permission.getAgentsMaxCheckpointMb()) * 1024L * 1024L,
                permission.getAgentsMaxConcurrency() == null ? 1 : permission.getAgentsMaxConcurrency());
    }

    /**
     * A quota that was set: the number, zero for none or a number below one.
     */
    private static int positive(Integer value) {
        return value == null ? 0 : Math.max(0, value);
    }

    @Override
    @CommonTxReadOnly
    public boolean canCreate() throws Exception {
        AgentGrant grant = getGrant(currentUser);
        return grant.allowed() && findAllForUser().size() < grant.maxAgents();
    }

    @Override
    @CommonTx
    public Agent save(Agent agent) throws Exception {
        checkOwner(agent);
        validate(agent);
        return super.save(agent);
    }

    /**
     * Checks the agent and puts the stored manuscript or lorebook into it.
     */
    private void validate(Agent agent) throws Exception {
        if (StringUtils.isBlank(agent.getName())) {
            throw new IllegalArgumentException("The agent needs a name");
        }
        agent.setName(agent.getName().trim());
        boolean created = agent.getId() == null;
        if (created) {
            AgentGrant grant = getGrant(currentUser);
            if (!grant.allowed()) {
                throw new SecurityException("The user is not allowed to use agents");
            }
            if (findAllForUser().size() >= grant.maxAgents()) {
                throw new IllegalStateException("The user has all the agents they are allowed (" + grant.maxAgents() + ")");
            }
        }

        Long ownerId = agent.getOwner() != null ? agent.getOwner().getId() : currentUser.getId();
        Agent stored = created ? null : getRepository().find(agent.getId());
        if (agent.getManuscript() != null && agent.getLorebook() != null) {
            throw new IllegalArgumentException("An agent works on a book or on a lorebook, not on both");
        }
        if (agent.getLorebook() != null || stored != null && stored.getLorebook() != null) {
            agent.setLorebook(validateLorebook(agent, stored, ownerId));
        } else {
            agent.setManuscript(validateManuscript(agent, stored, ownerId));
        }

        if (agent.getInstructions() != null && agent.getInstructions().length() > MAX_INSTRUCTIONS_LENGTH) {
            throw new IllegalArgumentException("The instructions are longer than " + MAX_INSTRUCTIONS_LENGTH + " characters");
        }
        validateProfiles(agent.getModelProfiles());
        agent.setAllowedCommands(agent.getAllowedCommands().stream()
                .filter(StringUtils::isNotBlank).map(String::trim).distinct().toList());
        if (agent.getMaxRounds() != null && agent.getMaxRounds() <= 0) {
            throw new IllegalArgumentException("The most rounds must be positive");
        }
        if (agent.getContextCap() != null && agent.getContextCap() <= 0) {
            throw new IllegalArgumentException("The context limit must be positive");
        }
        if (agent.getAutoCompactPercent() != null && agent.getAutoCompactPercent() != 0
                && (agent.getAutoCompactPercent() < MIN_AUTO_COMPACT_PERCENT || agent.getAutoCompactPercent() > MAX_AUTO_COMPACT_PERCENT)) {
            throw new IllegalArgumentException("The share of the context at which the run is compacted must be zero (never) or between "
                    + MIN_AUTO_COMPACT_PERCENT + " and " + MAX_AUTO_COMPACT_PERCENT + " percent");
        }
        if (agent.getTokenBudget() != null && agent.getTokenBudget() < 0) {
            throw new IllegalArgumentException("The token budget can't be negative");
        }
        if (agent.getMaxSubagents() != null && (agent.getMaxSubagents() < 0 || agent.getMaxSubagents() > MAX_SUBAGENTS)) {
            throw new IllegalArgumentException("The most sub-agents must be between 0 and " + MAX_SUBAGENTS);
        }
    }

    /**
     * The stored manuscript of a book agent: the user's own, not changed, without another agent.
     */
    private Manuscript validateManuscript(Agent agent, Agent stored, Long ownerId) throws Exception {
        Manuscript manuscript = agent.getManuscript() == null || agent.getManuscript().getId() == null
                ? null : manuscriptService.find(agent.getManuscript().getId());
        if (manuscript == null || manuscript.isDeleted()) {
            throw new IllegalArgumentException("The agent needs a manuscript");
        }
        if (manuscript.getOwner() == null || !Objects.equals(manuscript.getOwner().getId(), ownerId)) {
            throw new IllegalArgumentException("The manuscript is not the user's own");
        }
        if (stored != null && (stored.getManuscript() == null || !Objects.equals(stored.getManuscript().getId(), manuscript.getId()))) {
            throw new IllegalStateException("The manuscript of an agent can't be changed");
        }
        Agent other = getRepository().findByManuscript(manuscript);
        if (other != null && !Objects.equals(other.getId(), agent.getId())) {
            throw new IllegalStateException("The manuscript already has an agent");
        }
        return manuscript;
    }

    /**
     * The stored lorebook of a lorebook agent: the user's own, not a working copy, not changed, without another agent.
     */
    private Lorebook validateLorebook(Agent agent, Agent stored, Long ownerId) throws Exception {
        Lorebook lorebook = agent.getLorebook() == null || agent.getLorebook().getId() == null
                ? null : lorebookService.find(agent.getLorebook().getId());
        if (lorebook == null || lorebook.isDeleted()) {
            throw new IllegalArgumentException("The agent needs a lorebook");
        }
        if (lorebook.isAgentic()) {
            throw new IllegalArgumentException("A working copy of an agent can't have an agent");
        }
        if (lorebook.getOwner() == null || !Objects.equals(lorebook.getOwner().getId(), ownerId)) {
            throw new IllegalArgumentException("The lorebook is not the user's own");
        }
        if (stored != null && (stored.getLorebook() == null || !Objects.equals(stored.getLorebook().getId(), lorebook.getId()))) {
            throw new IllegalStateException("The lorebook of an agent can't be changed");
        }
        Agent other = getRepository().findByLorebook(lorebook);
        if (other != null && !Objects.equals(other.getId(), agent.getId())) {
            throw new IllegalStateException("The lorebook already has an agent");
        }
        return lorebook;
    }

    private void validateProfiles(List<AgentModelProfile> profiles) {
        if (profiles.size() > MAX_MODEL_PROFILES) {
            throw new IllegalArgumentException("An agent can have at most " + MAX_MODEL_PROFILES + " models");
        }
        Set<String> roles = new HashSet<>();
        for (AgentModelProfile profile : profiles) {
            if (StringUtils.isBlank(profile.getRole())) {
                throw new IllegalArgumentException("A model of the agent needs a role");
            }
            profile.setRole(profile.getRole().trim());
            if (!roles.add(profile.getRole().toLowerCase())) {
                throw new IllegalArgumentException("The agent has two models with the role " + profile.getRole());
            }
            if (profile.getContextCap() != null && profile.getContextCap() <= 0) {
                throw new IllegalArgumentException("The context limit of the model " + profile.getRole() + " must be positive");
            }
            if (profile.getConcurrency() != null && profile.getConcurrency() <= 0) {
                throw new IllegalArgumentException("The concurrency of the model " + profile.getRole() + " must be positive");
            }
        }
    }

    @Override
    @CommonTx
    public Agent delete(Agent agent, boolean hard) throws Exception {
        if (agent != null && agent.getId() != null) {
            agentRunService.deleteForAgent(agent, hard);
        }
        Agent deleted = super.delete(agent, hard);
        if (hard && agent != null && agent.getId() != null) {
            fileSystemService.deleteWorkspace(agent);
        }
        return deleted;
    }

    @Override
    @CommonTx
    public void deleteForManuscript(Manuscript manuscript, boolean hard) throws Exception {
        for (Agent agent : getRepository().findAllByManuscript(manuscript)) {
            delete(agent, hard);
        }
    }

    @Override
    @CommonTxReadOnly
    public String getSystemPrompt(Agent agent) throws Exception {
        if (agent != null && StringUtils.isNotBlank(agent.getSystemPrompt())) {
            return agent.getSystemPrompt();
        }
        if (agent != null && agent.isLorebookAgent()) {
            // the defaults of the user and of the application are written for the agents of books
            return loc.getDefaults().agentLorebookPrompt();
        }
        User owner = agent == null ? null : agent.getOwner();
        if (owner != null) {
            UserSetting userSetting = settingService.findOrBlank(UserSetting.class, owner);
            if (StringUtils.isNotBlank(userSetting.getDefaultAgentPrompt())) {
                return userSetting.getDefaultAgentPrompt();
            }
        }
        return getAppDefaultSystemPrompt();
    }

    @Override
    @CommonTxReadOnly
    public String getInstructions(Agent agent) throws Exception {
        if (agent != null && StringUtils.isNotBlank(agent.getInstructions())) {
            return agent.getInstructions();
        }
        User owner = agent == null ? null : agent.getOwner();
        if (owner != null && !agent.isLorebookAgent()) {
            return StringUtils.defaultString(settingService.findOrBlank(UserSetting.class, owner).getDefaultAgentInstructions());
        }
        return "";
    }

    @Override
    @CommonTxReadOnly
    public String getDefaultInstructions() throws Exception {
        return StringUtils.defaultString(settingService.findOrBlank(UserSetting.class, currentUser).getDefaultAgentInstructions());
    }

    @Override
    @CommonTxReadOnly
    public String getDefaultSystemPrompt() throws Exception {
        UserSetting userSetting = settingService.findOrBlank(UserSetting.class, currentUser);
        if (StringUtils.isNotBlank(userSetting.getDefaultAgentPrompt())) {
            return userSetting.getDefaultAgentPrompt();
        }
        return getAppDefaultSystemPrompt();
    }

    @Override
    @CommonTxReadOnly
    public String getAppDefaultSystemPrompt() throws Exception {
        AppSettings app = settingService.findOrBlank(AppSettings.class, null);
        return StringUtils.isNotBlank(app.getDefaultAgentPrompt()) ? app.getDefaultAgentPrompt() : loc.getDefaults().agentPrompt();
    }

    @Override
    @CommonTxReadOnly
    public String getAppSystemPrompt() throws Exception {
        adminGuard.requireAdmin();
        return StringUtils.defaultString(settingService.findOrBlank(AppSettings.class, null).getDefaultAgentPrompt());
    }

    @Override
    @CommonTx
    public void setAppSystemPrompt(String prompt) throws Exception {
        adminGuard.requireAdmin();
        AppSettings app = settingService.findOrBlank(AppSettings.class, null);
        app.setDefaultAgentPrompt(StringUtils.isBlank(prompt) ? null : prompt);
        settingService.save(app);
    }

    @Override
    @CommonTxReadOnly
    public String getCompactionPrompt(Agent agent) throws Exception {
        if (agent != null && StringUtils.isNotBlank(agent.getCompactionPrompt())) {
            return agent.getCompactionPrompt();
        }
        User owner = agent == null ? null : agent.getOwner();
        if (owner != null) {
            UserSetting userSetting = settingService.findOrBlank(UserSetting.class, owner);
            if (StringUtils.isNotBlank(userSetting.getDefaultAgentCompactionPrompt())) {
                return userSetting.getDefaultAgentCompactionPrompt();
            }
        }
        return getAppDefaultCompactionPrompt();
    }

    @Override
    @CommonTxReadOnly
    public String getDefaultCompactionPrompt() throws Exception {
        UserSetting userSetting = settingService.findOrBlank(UserSetting.class, currentUser);
        if (StringUtils.isNotBlank(userSetting.getDefaultAgentCompactionPrompt())) {
            return userSetting.getDefaultAgentCompactionPrompt();
        }
        return getAppDefaultCompactionPrompt();
    }

    @Override
    @CommonTxReadOnly
    public String getAppDefaultCompactionPrompt() throws Exception {
        AppSettings app = settingService.findOrBlank(AppSettings.class, null);
        return StringUtils.isNotBlank(app.getDefaultAgentCompactionPrompt())
                ? app.getDefaultAgentCompactionPrompt() : loc.getDefaults().agentCompactionPrompt();
    }

    @Override
    @CommonTxReadOnly
    public String getAppCompactionPrompt() throws Exception {
        adminGuard.requireAdmin();
        return StringUtils.defaultString(settingService.findOrBlank(AppSettings.class, null).getDefaultAgentCompactionPrompt());
    }

    @Override
    @CommonTx
    public void setAppCompactionPrompt(String prompt) throws Exception {
        adminGuard.requireAdmin();
        AppSettings app = settingService.getOrCreateApp(AppSettings.class);
        app.setDefaultAgentCompactionPrompt(StringUtils.isBlank(prompt) ? null : prompt);
        settingService.save(app);
    }

    @Override
    @CommonTxReadOnly
    public Agent findForManuscript(Manuscript manuscript) throws Exception {
        Agent agent = getRepository().findByManuscript(manuscript);
        return agent != null && agent.getOwner() != null && Objects.equals(agent.getOwner().getId(), currentUser.getId())
                ? agent : null;
    }

    @Override
    @CommonTxReadOnly
    public Manuscript findManuscript(Agent agent) throws Exception {
        Agent stored = agent == null || agent.getUuid() == null ? null : findForUser(agent.getUuid());
        return stored == null || stored.getManuscript() == null ? null : (Manuscript) Hibernate.unproxy(manuscriptService.find(stored.getManuscript().getId()));
    }

    @Override
    @CommonTxReadOnly
    public Map<String, String> findBookNames(Collection<Agent> agents) throws Exception {
        List<String> uuids = agents == null ? List.of() : agents.stream().map(Agent::getUuid).filter(Objects::nonNull).toList();
        return getRepository().findBookNames(uuids, currentUser.getId());
    }

    @Override
    @CommonTxReadOnly
    public Agent findForLorebook(Lorebook lorebook) throws Exception {
        Agent agent = getRepository().findByLorebook(lorebook);
        return agent != null && agent.getOwner() != null && Objects.equals(agent.getOwner().getId(), currentUser.getId())
                ? agent : null;
    }

    @Override
    @CommonTxReadOnly
    public Lorebook findLorebook(Agent agent) throws Exception {
        Agent stored = agent == null || agent.getUuid() == null ? null : findForUser(agent.getUuid());
        return stored == null || stored.getLorebook() == null ? null : (Lorebook) Hibernate.unproxy(lorebookService.find(stored.getLorebook().getId()));
    }

    @Override
    @CommonTxReadOnly
    public Map<String, String> findLorebookNames(Collection<Agent> agents) throws Exception {
        List<String> uuids = agents == null ? List.of() : agents.stream().map(Agent::getUuid).filter(Objects::nonNull).toList();
        return getRepository().findLorebookNames(uuids, currentUser.getId());
    }

    @Override
    @CommonTx
    public void deleteForLorebook(Lorebook lorebook, boolean hard) throws Exception {
        for (Agent agent : getRepository().findAllByLorebook(lorebook)) {
            delete(agent, hard);
        }
    }

    @Override
    @CommonTxReadOnly
    public ResolvedProfile resolveProfile(AgentModelProfile profile) throws Exception {
        if (profile == null || StringUtils.isAnyBlank(profile.getAiUuid(), profile.getProtocolUuid())) {
            return null;
        }
        AI ai = aiService.findAllForUser().stream()
                .filter(candidate -> profile.getAiUuid().equals(candidate.getUuid())).findFirst().orElse(null);
        Protocol protocol = protocolService.findForUser(profile.getProtocolUuid());
        return ai == null || protocol == null ? null : new ResolvedProfile(profile, ai, protocol);
    }

    @Override
    @CommonTx
    public Agent cloneAgent(Agent source, String name, Manuscript target) throws Exception {
        Agent original = source == null ? null : findForUser(source.getUuid());
        if (original == null) {
            throw new IllegalArgumentException("The agent does not exist");
        }
        Manuscript manuscript = target == null ? null : manuscriptService.findForUser(target.getUuid());
        if (manuscript == null) {
            throw new IllegalArgumentException("The manuscript does not exist");
        }
        if (original.isLorebookAgent()) {
            throw new IllegalArgumentException("A lorebook agent is copied to a lorebook");
        }
        Agent copy = new Agent();
        copy.setManuscript(manuscript);
        return copyDefinition(original, copy, name);
    }

    @Override
    @CommonTx
    public Agent cloneAgent(Agent source, String name, Lorebook target) throws Exception {
        Agent original = source == null ? null : findForUser(source.getUuid());
        if (original == null) {
            throw new IllegalArgumentException("The agent does not exist");
        }
        Lorebook lorebook = target == null ? null : lorebookService.findForUser(target.getUuid());
        if (lorebook == null) {
            throw new IllegalArgumentException("The lorebook does not exist");
        }
        if (!original.isLorebookAgent()) {
            throw new IllegalArgumentException("A book agent is copied to a book");
        }
        Agent copy = new Agent();
        copy.setLorebook(lorebook);
        return copyDefinition(original, copy, name);
    }

    /**
     * Copies the definition of the agent into the copy, which has its book or lorebook already, saves it and copies the workspace.
     */
    private Agent copyDefinition(Agent original, Agent copy, String name) throws Exception {
        copy.setName(StringUtils.isBlank(name) ? original.getName() : name);
        copy.setEnabled(original.isEnabled());
        copy.setModelProfiles(original.getModelProfiles().stream().map(AgentServiceImpl::copyProfile).toList());
        copy.setSystemPrompt(original.getSystemPrompt());
        copy.setCompactionPrompt(original.getCompactionPrompt());
        copy.setInstructions(original.getInstructions());
        copy.setAllowedCommands(new ArrayList<>(original.getAllowedCommands()));
        copy.setDestructiveMode(original.getDestructiveMode());
        copy.setMaxRounds(original.getMaxRounds());
        copy.setTokenBudget(original.getTokenBudget());
        copy.setContextCap(original.getContextCap());
        copy.setAutoCompactPercent(original.getAutoCompactPercent());
        copy.setUseAgentModel(original.getUseAgentModel());
        copy.setBatchMode(original.getBatchMode());
        copy.setMaxSubagents(original.getMaxSubagents());
        copy.setAllowSelfSubagent(original.getAllowSelfSubagent());
        Agent saved = save(copy);
        fileSystemService.copyWorkspace(original, saved);
        return saved;
    }

    private static AgentModelProfile copyProfile(AgentModelProfile profile) {
        return profile.copy();
    }
}
