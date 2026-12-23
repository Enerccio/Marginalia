package com.github.enerccio.marginalia.extensions.charactertracker;

import com.github.enerccio.llm.commons.domain.service.CommandService;
import com.github.enerccio.llm.commons.extensions.ExtensionService;
import com.github.enerccio.llm.commons.test.llm.MockLLMRequest;
import com.github.enerccio.llm.commons.test.llm.MockLLMResponse;
import com.github.enerccio.marginalia.domain.components.TurnInput;
import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.ChatMessageService;
import com.github.enerccio.marginalia.domain.service.CommandScopes;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationRequest;
import com.github.enerccio.marginalia.extensions.InheritedSettingValues;
import com.github.enerccio.marginalia.test.GenerationRun;
import com.github.enerccio.marginalia.test.GenerationTestBase;
import com.github.enerccio.marginalia.workset.PluginHost;
import com.github.enerccio.marginalia.workset.TranslationPass;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

/**
 * The relationships of the Character Tracker follow the story of a real book, against the mock LLM: on demand, by themselves after a
 * generated part, over swipes and regenerated parts, and around what the author wrote. The plugin runs without OSGi ({@link PluginHost});
 * its classes can't be a dependency of the application, so the test is skipped unless they are on the classpath (see testing.md):
 * {@code -Dmaven.test.additionalClasspath=plugins/character-tracker/target/classes,libs/story-tracker-common/target/classes}.
 */
class CharacterRelationsTest extends GenerationTestBase {

    private static final String KEY = "com.github.enerccio.marginalia.extensions.charactertracker";
    private static final String READING = "You keep the map of the relationships";
    private static final String NOTHING = "{\"changes\":[]}";

    @Autowired
    private ExtensionService extensionService;

    @Autowired
    private CommandService commandService;

    @Autowired
    private CommandScopes scopes;

    @Autowired
    private ChatMessageService chatMessageService;

    private PluginHost plugins;
    private TranslationPass commands;
    private Manuscript book;
    /** What the story generation answers next, and what the reading answers for a part that has the text. */
    private volatile String story = "generated";
    private final Map<String, String> readings = new LinkedHashMap<>();

    @BeforeEach
    void openBook() throws Exception {
        assumeTrue(isPluginThere(), "the classes of the Character Tracker are not on the classpath");
        plugins = new PluginHost(extensionService);
        plugins.load(List.of("characters"));
        commands = new TranslationPass(commandService, scopes);
        llm.respondWith(request -> MockLLMResponse.text(isReading(request) ? answerTo(request) : story));

        book = manuscriptService.save(newManuscript());
        command("create-character", Map.of("name", "Alice"));
        command("create-character", Map.of("name", "Bob"));
        command("add-character-relation", Map.of("source", "Alice", "target", "Bob", "name", "friends", "tagline", "", "bidirectional", true));
    }

    @AfterEach
    void unloadPlugin() {
        if (plugins != null) {
            plugins.unload();
        }
    }

    private static boolean isPluginThere() {
        try {
            Class.forName(PluginHost.KNOWN.get("characters"));
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }

    private static boolean isReading(MockLLMRequest request) {
        return request.getPromptText().contains(READING);
    }

    private String answerTo(MockLLMRequest request) {
        return readings.entrySet().stream().filter(e -> request.getPromptText().contains(e.getKey())).map(Map.Entry::getValue)
                .findFirst().orElse(NOTHING);
    }

    private long readingRequests() {
        return llm.getCompletionRequests().stream().filter(CharacterRelationsTest::isReading).count();
    }

    private JsonObject command(String name, Map<String, Object> arguments) throws Exception {
        return JsonParser.parseString(commands.run(manuscriptService.find(book.getId()), name, arguments)).getAsJsonObject();
    }

    private static String replaceFriends(String name, String quote) {
        return "{\"changes\":[{\"action\":\"update\",\"relationship\":1,\"name\":\"" + name + "\",\"tagline\":\"\",\"evidence\":\"" + quote
                + "\",\"message\":1}]}";
    }

    private JsonObject data() throws Exception {
        return manuscriptService.find(book.getId()).getAttributes().getAsJsonObject(KEY);
    }

    private static List<String> names(JsonArray relations) {
        List<String> names = new ArrayList<>();
        for (JsonElement relation : relations) {
            names.add(relation.getAsJsonObject().get("name").getAsString());
        }
        return names;
    }

    private List<String> map() throws Exception {
        return names(data().getAsJsonArray("relations"));
    }

    private List<String> history() throws Exception {
        return names(data().getAsJsonArray("pastRelations"));
    }

    private void settings(boolean automatic, boolean ask) throws Exception {
        manuscriptService.update(manuscriptService.find(book.getId()), b -> {
            JsonObject settings = b.getAttributes().getAsJsonObject(KEY).getAsJsonObject("tracking").getAsJsonObject("settings");
            settings.addProperty("autoProcess", automatic);
            settings.addProperty("askBeforeApplying", ask);
            settings.addProperty("autoTidy", false);
        });
    }

    private ChatMessage write(ChatMessage parent, String text) throws Exception {
        return chatMessageService.createPart(manuscriptService.find(book.getId()), parent, text, null);
    }

    private ChatMessage generate(GenerationRequest request, String text) throws Exception {
        story = text;
        GenerationRun run = new GenerationRun();
        storyGenerationService.generateNextTurn(manuscriptService.find(book.getId()), new TurnInput(null, null, null, "go"), request, run);
        assertThat(run.await(TIMEOUT)).isEqualTo(GenerationRun.Outcome.COMPLETED);
        return chatMessageService.find(run.getMessage().getId());
    }

    private interface Check {
        boolean holds() throws Exception;
    }

    /** What follows a part runs on its own thread after the generation. */
    private static void await(Check check) throws Exception {
        BooleanSupplier holds = () -> {
            try {
                return check.holds();
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        };
        long end = System.nanoTime() + TIMEOUT.toNanos();
        while (!holds.getAsBoolean() && System.nanoTime() < end) {
            Thread.sleep(50);
        }
        assertThat(holds.getAsBoolean()).isTrue();
    }

    @Test
    void theRelationshipsAreUpdatedOnDemand() throws Exception {
        write(null, "Alice slapped Bob. \"Never again,\" she said.");
        readings.put("slapped Bob", replaceFriends("enemies", "Never again"));

        JsonObject result = command("character-relations-process", Map.of());

        assertThat(result.get("partsRead").getAsInt()).isEqualTo(1);
        assertThat(result.get("applied").getAsInt()).isEqualTo(1);
        assertThat(map()).containsExactly("enemies");
        assertThat(history()).as("what the author wrote is kept").containsExactly("friends");
        MockLLMRequest request = llm.getCompletionRequests().stream().filter(CharacterRelationsTest::isReading).findFirst().orElseThrow();
        assertThat(request.getPromptText()).contains("1. Alice <-> Bob: friends", "slapped Bob");

        assertThat(command("character-relations-process", Map.of()).get("partsRead").getAsInt()).isZero();
        assertThat(readingRequests()).isEqualTo(1);
    }

    @Test
    void theChangesWaitForTheReviewWhenAsked() throws Exception {
        write(null, "Alice slapped Bob. \"Never again,\" she said.");
        readings.put("slapped Bob", "{\"changes\":[{\"action\":\"end\",\"relationship\":1,\"evidence\":\"Never again\",\"message\":1},"
                + "{\"action\":\"add\",\"source\":\"Alice\",\"target\":\"Bob\",\"mutual\":false,\"name\":\"despises\",\"evidence\":\"slapped Bob\",\"message\":1}]}");

        JsonObject held = command("character-relations-process", Map.of("parts", 1, "ask", true));
        assertThat(held.getAsJsonArray("changes")).hasSize(2);
        assertThat(map()).containsExactly("friends");
        assertThat(command("character-relations-status", Map.of()).get("unread").getAsInt()).isEqualTo(1);

        command("apply-character-relation-changes", Map.of("changes", "2"));
        assertThat(map()).containsExactly("friends", "despises");
        assertThat(command("character-relations-status", Map.of()).get("unread").getAsInt()).isZero();
    }

    @Test
    void aChangedStoryMakesTheReviewStale() throws Exception {
        ChatMessage first = write(null, "Rain fell on the empty road.");
        write(first, "Alice slapped Bob.");
        readings.put("slapped Bob", replaceFriends("enemies", "slapped Bob"));
        command("character-relations-process", Map.of("parts", 5, "ask", true));
        write(first, "Alice kissed Bob.");   // another version of the second part, now the active one
        assertThatThrownBy(() -> command("apply-character-relation-changes", Map.of())).hasMessageContaining("changed");
        assertThat(map()).containsExactly("friends");
    }

    @Test
    void aPartEditedDuringTheReviewIsShownAsChanged() throws Exception {
        ChatMessage part = write(null, "Alice slapped Bob.");
        readings.put("slapped Bob", replaceFriends("enemies", "slapped Bob"));
        command("character-relations-process", Map.of("parts", 1, "ask", true));
        chatMessageService.updateResponse(manuscriptService.find(book.getId()), part, "Alice kissed Bob.");

        command("apply-character-relation-changes", Map.of());

        assertThat(map()).as("the review is not thrown away").containsExactly("enemies");
        assertThat(command("character-relations-status", Map.of()).get("changedSinceProcessed").getAsInt()).isEqualTo(1);
    }

    @Test
    void aBookDoesNotReadByItselfUnlessTheAuthorSaysSo() throws Exception {
        generate(GenerationRequest.newMessage(), "Alice slapped Bob.");
        generate(GenerationRequest.newMessage(), "Bob left.");
        assertThat(readingRequests()).isZero();

        // automatic, but every change is reviewed: a generation never forces a review
        settings(true, true);
        generate(GenerationRequest.newMessage(), "Bob came back.");
        assertThat(readingRequests()).isZero();
        assertThat(map()).containsExactly("friends");
    }

    @Test
    void theAutomaticSettingUpdatesTheMapAfterAPart() throws Exception {
        settings(true, false);
        readings.put("slapped Bob", replaceFriends("enemies", "slapped Bob"));

        generate(GenerationRequest.newMessage(), "Alice slapped Bob.");

        await(() -> map().equals(List.of("enemies")));
        assertThat(history()).containsExactly("friends");
        assertThat(data().getAsJsonObject("tracking").getAsJsonArray("changeLog")).as("nobody reviewed it").hasSize(1);
    }

    @Test
    void anotherVersionOfAPartTakesBackWhatWasReadInTheFirst() throws Exception {
        settings(true, false);
        readings.put("slapped Bob", replaceFriends("enemies", "slapped Bob"));
        readings.put("kissed Bob", replaceFriends("lovers", "kissed Bob"));
        ChatMessage first = generate(GenerationRequest.newMessage(), "Alice slapped Bob.");
        await(() -> map().equals(List.of("enemies")));

        generate(GenerationRequest.newSwipe(first), "Alice kissed Bob.");
        await(() -> map().equals(List.of("lovers")));
        assertThat(history()).containsExactly("friends");
    }

    @Test
    void aRegeneratedPartIsReadAgain() throws Exception {
        settings(true, false);
        readings.put("slapped Bob", replaceFriends("enemies", "slapped Bob"));
        ChatMessage first = generate(GenerationRequest.newMessage(), "Alice slapped Bob.");
        await(() -> map().equals(List.of("enemies")));

        generate(GenerationRequest.regenerate(first), "Alice waved at Bob.");
        await(() -> map().equals(List.of("friends")));
        await(() -> readingRequests() == 2);
        assertThat(history()).isEmpty();
    }

    @Test
    void whatTheAuthorCorrectsStaysWhenThePartIsTakenBack() throws Exception {
        settings(true, false);
        readings.put("slapped Bob", replaceFriends("enemies", "slapped Bob"));
        ChatMessage first = generate(GenerationRequest.newMessage(), "Alice slapped Bob.");
        await(() -> map().equals(List.of("enemies")));

        command("update-character-relation", Map.of("relationship", 1, "name", "quarrelling siblings"));
        command("add-character-relation", Map.of("source", "Bob", "target", "Alice", "name", "owes money to"));
        generate(GenerationRequest.regenerate(first), "Alice waved at Bob.");
        await(() -> readingRequests() == 2);

        assertThat(map()).containsExactly("quarrelling siblings", "owes money to");
        assertThat(history()).containsExactly("friends");
    }

    @Test
    void partsWithoutACharacterOfTheMapAreNotSent() throws Exception {
        write(null, "Rain fell on the empty road.");
        assertThat(command("character-relations-process", Map.of()).get("partsRead").getAsInt()).isEqualTo(1);
        assertThat(readingRequests()).isZero();
        assertThat(command("character-relations-status", Map.of()).get("unread").getAsInt()).isZero();
    }

    @Test
    void theStartPointLeavesTheEarlierPartsOut() throws Exception {
        ChatMessage first = write(null, "Alice slapped Bob.");
        write(first, "Bob shrugged.");
        readings.put("slapped Bob", replaceFriends("enemies", "slapped Bob"));
        commands.run(manuscriptService.find(book.getId()), "character-relations-set-start", Map.of("part", "2"));

        assertThat(command("character-relations-process", Map.of("parts", 5)).get("partsRead").getAsInt()).isEqualTo(1);
        assertThat(map()).containsExactly("friends");
    }

    @Test
    void theBookPromptReplacesTheBuiltInOne() throws Exception {
        manuscriptService.update(manuscriptService.find(book.getId()),
                b -> InheritedSettingValues.set(b, "charactertracker.relationsPrompt", READING + " my way"));
        write(null, "Alice slapped Bob.");
        command("character-relations-process", Map.of());
        assertThat(llm.lastCompletionRequest().getPromptText()).contains(READING + " my way");
    }
}
