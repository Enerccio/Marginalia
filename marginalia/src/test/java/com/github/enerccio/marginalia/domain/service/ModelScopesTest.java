package com.github.enerccio.marginalia.domain.service;

import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.domain.service.ModelInUseException;
import com.github.enerccio.llm.commons.domain.service.ModelReplacementService;
import com.github.enerccio.llm.commons.domain.service.ModelScope;
import com.github.enerccio.llm.commons.domain.service.SettingService;
import com.github.enerccio.llm.commons.extensions.ModelReplacers;
import com.github.enerccio.marginalia.domain.collections.AgentRunStatus;
import com.github.enerccio.marginalia.domain.model.AgentModelProfile;
import com.github.enerccio.marginalia.domain.model.impl.Agent;
import com.github.enerccio.marginalia.domain.model.impl.AgentRun;
import com.github.enerccio.marginalia.domain.model.impl.Folder;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.marginalia.extensions.InheritedSettingValues;
import com.github.enerccio.marginalia.test.AgentTestBase;
import com.google.gson.JsonObject;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Date;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Replacing a model in the books, the agents and the data of the extensions, only where it was asked and without a new date. */
class ModelScopesTest extends AgentTestBase {

    private static final String KEY = "test.extension";
    private static final String INHERITED = "test.ai";

    @Autowired
    private ModelReplacementService replacementService;

    @Autowired
    private ModelReferenceService references;

    @Autowired
    private ModelReplacers replacers;

    @Autowired
    private SettingService settingService;

    @Autowired
    private FolderService folderService;

    private AI from;
    private AI to;
    private Manuscript book;
    private Manuscript other;
    private Agent agent;
    private Folder folder;
    private Date bookDate;
    private Date agentDate;
    private Date folderDate;

    @BeforeEach
    void setUp() throws Exception {
        loginAgentUser();
        from = createAI();
        to = createAI();
        AI third = createAI();
        book = manuscript();
        book.setAi(from);
        book.setAutoAnnotateModel(from.getUuid());
        book.getAttributes().add(KEY, data());
        InheritedSettingValues.set(book, INHERITED, from.getUuid());
        book = manuscriptService.save(book);
        other = manuscript();
        other.setAi(third);
        other = manuscriptService.save(other);
        agent = newAgent(other);
        agent.setModelProfiles(List.of(new AgentModelProfile("writer", from.getUuid(), protocol().getUuid()),
                new AgentModelProfile("auditor", third.getUuid(), protocol().getUuid())));
        agent = agentService.save(agent);
        folder = new Folder();
        folder.setName("Folder");
        InheritedSettingValues.set(folder, INHERITED, from.getUuid());
        folder = folderService.save(folder);
        UserSetting settings = settingService.getOrCreate(UserSetting.class);
        settings.setDefaultModel(from.getId());
        settings.setDefaultAnnotateModel(third.getId());
        settings.getAttributes().add(KEY, data());
        settingService.save(settings);
        replacers.register(KEY, new ModelReplacers.Replacer(KEY, () -> "Test", replacement -> references.replace(replacement,
                new ModelReferenceService.Places(Set.of(KEY), Set.of("aiUuid", "aiId"), Set.of(INHERITED)))));
        bookDate = manuscriptService.find(book).getModification();
        agentDate = agentService.find(agent).getModification();
        folderDate = folderService.find(folder).getModification();
        assertThat(bookDate).isNotNull();
        // a new date would differ
        Thread.sleep(20);
    }

    @AfterEach
    void unload() {
        replacers.unregisterAll(KEY);
    }

    private JsonObject data() {
        JsonObject data = new JsonObject();
        data.addProperty("aiUuid", from.getUuid());
        data.addProperty("aiId", from.getId());
        return data;
    }

    private UserSetting settings() throws Exception {
        return settingService.getOrCreate(UserSetting.class);
    }

    private static String stored(JsonObject attributes) {
        return attributes.getAsJsonObject(KEY).get("aiUuid").getAsString();
    }

    @Test
    void theAreasAreTheBooksTheAgentsAndTheExtensions() {
        assertThat(replacementService.getScopes()).extracting(ModelScope::getId).containsExactly("books", "agents", "extensions");
    }

    @Test
    void theBooksAndTheDefaultModelsAreReplacedAndNothingElse() throws Exception {
        assertThat(replacementService.replace(from, to, List.of("books"))).isEqualTo(3);

        Manuscript stored = manuscriptService.find(book);
        assertThat(stored.getAi().getId()).isEqualTo(to.getId());
        assertThat(stored.getAutoAnnotateModel()).isEqualTo(to.getUuid());
        assertThat(stored.getModification()).as("the date of the last change stays").isEqualTo(bookDate);
        assertThat(stored(stored.getAttributes())).as("the extensions were not chosen").isEqualTo(from.getUuid());
        assertThat(manuscriptService.find(other).getAi().getId()).isEqualTo(other.getAi().getId());
        assertThat(settings().getDefaultModel()).isEqualTo(to.getId());
        assertThat(settings().getDefaultAnnotateModel()).isNotEqualTo(to.getId());
        assertThat(agentService.find(agent).getModelProfiles().getFirst().getAiUuid()).isEqualTo(from.getUuid());
    }

    @Test
    void theModelsOfTheAgentsAreReplaced() throws Exception {
        assertThat(replacementService.replace(from, to, List.of("agents"))).isEqualTo(1);

        Agent stored = agentService.find(agent);
        assertThat(stored.getModelProfiles().getFirst().getAiUuid()).isEqualTo(to.getUuid());
        assertThat(stored.getModelProfiles().getLast().getAiUuid()).isEqualTo(agent.getModelProfiles().getLast().getAiUuid());
        assertThat(stored.getModification()).isEqualTo(agentDate);
        assertThat(manuscriptService.find(book).getAi().getId()).isEqualTo(from.getId());
    }

    @Test
    void whatTheExtensionsKeepIsReplacedInTheSettingsTheBooksAndTheFolders() throws Exception {
        // two values in the settings, two and an inherited one in the book, an inherited one in the folder
        assertThat(replacementService.replace(from, to, List.of("extensions"))).isEqualTo(6);

        assertThat(stored(settings().getAttributes())).isEqualTo(to.getUuid());
        assertThat(settings().getDefaultModel()).isEqualTo(from.getId());
        Manuscript stored = manuscriptService.find(book);
        assertThat(stored(stored.getAttributes())).isEqualTo(to.getUuid());
        assertThat(InheritedSettingValues.get(stored, INHERITED)).isEqualTo(to.getUuid());
        assertThat(stored.getModification()).isEqualTo(bookDate);
        assertThat(stored.getAi().getId()).isEqualTo(from.getId());
        Folder storedFolder = folderService.find(folder);
        assertThat(InheritedSettingValues.get(storedFolder, INHERITED)).isEqualTo(to.getUuid());
        assertThat(storedFolder.getModification()).isEqualTo(folderDate);
    }

    @Test
    void allAreasTogetherKeepEachOthersChanges() throws Exception {
        assertThat(replacementService.replace(from, to, List.of("books", "agents", "extensions"))).isEqualTo(10);

        Manuscript stored = manuscriptService.find(book);
        assertThat(stored.getAi().getId()).isEqualTo(to.getId());
        assertThat(stored(stored.getAttributes())).isEqualTo(to.getUuid());
        assertThat(stored.getModification()).isEqualTo(bookDate);
        assertThat(settings().getDefaultModel()).isEqualTo(to.getId());
        assertThat(stored(settings().getAttributes())).isEqualTo(to.getUuid());
        assertThat(replacementService.replace(from, to, List.of("books", "agents", "extensions"))).as("nothing is left").isZero();
    }

    @Test
    void aFailureOfAnExtensionTakesBackTheBooksToo() throws Exception {
        replacers.register(KEY, new ModelReplacers.Replacer("fails", () -> "Fails", _ -> {
            throw new Exception("broken");
        }));

        assertThatThrownBy(() -> replacementService.replace(from, to, List.of("books", "extensions"))).hasMessageContaining("Fails");
        assertThat(manuscriptService.find(book).getAi().getId()).isEqualTo(from.getId());
        assertThat(settings().getDefaultModel()).isEqualTo(from.getId());
    }

    @Test
    void theModelOfAnAgentThatWorksOrWaitsCantBeReplaced() throws Exception {
        AgentRun run = agentRunService.start(agent);
        for (AgentRunStatus status : List.of(AgentRunStatus.RUNNING, AgentRunStatus.IDLE)) {
            if (run.getStatus() != status) {
                run = agentRunService.transition(run, status, null);
            }
            assertThat(replacementService.findUses(from)).containsExactly(agent.getName());
            assertThatThrownBy(() -> replacementService.replace(from, to, List.of("books"))).isInstanceOf(ModelInUseException.class);
        }

        agentRunService.transition(run, AgentRunStatus.PAUSED, null);
        assertThat(replacementService.findUses(from)).isEmpty();
        assertThat(replacementService.replace(from, to, List.of("agents"))).isEqualTo(1);
    }
}
