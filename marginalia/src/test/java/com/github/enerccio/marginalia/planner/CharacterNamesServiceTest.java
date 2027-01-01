package com.github.enerccio.marginalia.planner;

import com.github.enerccio.llm.commons.domain.service.CancellationToken;
import com.github.enerccio.llm.commons.test.llm.MockLLMResponse;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.CharacterNamesService;
import com.github.enerccio.marginalia.domain.service.CharacterNamesService.Change;
import com.github.enerccio.marginalia.domain.service.CharacterNamesService.Scene;
import com.github.enerccio.marginalia.extensions.StoryCharactersRegistry;
import com.github.enerccio.marginalia.extensions.StoryCharactersRegistry.StoryCharacter;
import com.github.enerccio.marginalia.test.GenerationTestBase;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * A model changes the characters of scenes to the exact names of the characters of the book.
 */
class CharacterNamesServiceTest extends GenerationTestBase {

    private static final String OWNER = "test";
    private static final String ANYA = "Anya of the Silent Radiance";

    @Autowired
    private CharacterNamesService service;

    @Autowired
    private StoryCharactersRegistry registry;

    private Manuscript book;
    private List<StoryCharacter> characters = List.of(new StoryCharacter(ANYA, "a  priestess"), new StoryCharacter("Bob", ""),
            new StoryCharacter("Bob", "another"), new StoryCharacter(" ", "nobody"));

    private record Result(List<Change> changes, Throwable error, List<Integer> progress) {
    }

    @BeforeEach
    void register() {
        book = newManuscript();
        registry.register(OWNER, _ -> characters);
    }

    @AfterEach
    void unregister() {
        registry.unregisterAll(OWNER);
    }

    private static Scene scene(String id, String pov, String present) {
        return new Scene(id, "Scene " + id, pov, present);
    }

    private static String answer(Object... numberPovPresent) {
        List<String> scenes = new ArrayList<>();
        for (int i = 0; i < numberPovPresent.length; i += 3) {
            scenes.add("{\"scene\":%s,\"povCharacter\":\"%s\",\"presentCharacters\":\"%s\"}"
                    .formatted(numberPovPresent[i], numberPovPresent[i + 1], numberPovPresent[i + 2]));
        }
        return "{\"scenes\":[" + String.join(",", scenes) + "]}";
    }

    private Result match(List<Scene> scenes, boolean namesOnly, String instructions) throws Exception {
        CompletableFuture<Result> result = new CompletableFuture<>();
        List<Integer> progress = new ArrayList<>();
        service.match(book, scenes, ai, protocol, namesOnly, instructions, new CharacterNamesService.Callback() {
            @Override
            public void onProgress(int done, int total) {
                progress.add(done);
            }

            @Override
            public void onFinished(List<Change> changes, Throwable error) {
                result.complete(new Result(changes, error, progress));
            }
        });
        return result.get(20, TimeUnit.SECONDS);
    }

    private String request() {
        return llm.lastCompletionRequest().getBody().toString();
    }

    @Test
    void theRegistryGivesEachNameOnceAndIsInactiveWithoutAnExtension() {
        assertThat(service.characters(book)).containsExactly(new StoryCharacter(ANYA, "a priestess"), new StoryCharacter("Bob", ""));
        assertThat(registry.describe(book)).isEqualTo("- " + ANYA + ": a priestess\n- Bob");
        assertThat(service.isAvailable()).isTrue();

        registry.register("broken", _ -> {
            throw new IllegalStateException("broken");
        });
        assertThat(service.characters(book)).hasSize(2);
        registry.unregisterAll("broken");
        registry.unregisterAll(OWNER);
        assertThat(service.characters(book)).isEmpty();
    }

    @Test
    void onlyScenesWithOtherNamesAreLookedAt() {
        Scene exact = scene("1", ANYA, ANYA + ", Bob");
        Scene note = scene("2", "Bob", "Bob (wounded)");
        Scene shorter = scene("3", "Anya", null);
        Scene empty = scene("4", "", null);
        List<Scene> scenes = List.of(exact, note, shorter, empty);

        assertThat(service.unmatched(scenes, service.characters(book), false)).containsExactly(shorter);
        // a note is something to clean
        assertThat(service.unmatched(scenes, service.characters(book), true)).containsExactly(note, shorter);
    }

    @Test
    void theChangesAreTheFieldsTheModelRewrote() throws Exception {
        Scene first = scene("a", "Anya", "Anya (wounded), a guard");
        Scene same = scene("b", "Bob", "Bob, a guard");
        Scene emptied = scene("c", null, "Anya");
        // a scene that was not asked for, a field that was empty and one the model emptied are not used
        llm.enqueue(MockLLMResponse.text(answer(1, ANYA, ANYA + " (wounded), a guard", 2, "Bob", "Bob, a guard", 3, "Bob", "", 9, "x", "y")));

        Result result = match(List.of(first, same, emptied, scene("d", "Bob", "Bob")), false, "Anya is the priestess");

        assertThat(result.error()).isNull();
        assertThat(result.changes()).containsExactly(new Change(first, ANYA, ANYA + " (wounded), a guard"));
        assertThat(result.progress()).containsExactly(3);
        assertThat(request()).contains("a priestess", "Anya is the priestess", "Keep everything else of the field")
                .doesNotContain("Write only who it is");
    }

    @Test
    void namesOnlyAsksForCleanLists() throws Exception {
        Scene noted = scene("a", "Bob", "Bob (injured on bed)");
        llm.enqueue(MockLLMResponse.text(answer(1, "Bob", "Bob")));

        Result result = match(List.of(noted), true, null);

        assertThat(result.changes()).containsExactly(new Change(noted, "Bob", "Bob"));
        assertThat(request()).contains("Write only who it is").doesNotContain("Keep everything else of the field");
    }

    @Test
    void manyScenesTakeSeveralRequestsAndAFailureKeepsWhatWasFound() throws Exception {
        List<Scene> scenes = new ArrayList<>();
        for (int i = 0; i < 25; i++) {
            scenes.add(scene("s" + i, "Anya", ""));
        }
        llm.enqueue(MockLLMResponse.text(answer(1, ANYA, "")), MockLLMResponse.text(answer(5, ANYA, "")));
        Result result = match(scenes, false, null);
        assertThat(result.error()).isNull();
        assertThat(result.progress()).containsExactly(20, 25);
        assertThat(result.changes()).extracting(change -> change.scene().id()).containsExactly("s0", "s24");

        llm.enqueue(MockLLMResponse.text(answer(1, ANYA, "")), MockLLMResponse.error(400, "no"));
        result = match(scenes, false, null);
        assertThat(result.error()).isNotNull();
        assertThat(result.changes()).extracting(change -> change.scene().id()).containsExactly("s0");
    }

    @Test
    void nothingToMatchEndsAtOnceAndABookWithoutCharactersIsRefused() throws Exception {
        assertThat(match(List.of(scene("a", "Bob", "Bob")), false, null).changes()).isEmpty();
        assertThat(llm.getCompletionRequests()).isEmpty();

        characters = List.of();
        assertThatThrownBy(() -> match(List.of(scene("a", "Anya", "")), false, null)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void stoppingEndsItOnce() throws Exception {
        llm.enqueue(MockLLMResponse.text(answer(1, ANYA, "")).waitFor(new CountDownLatch(1), Duration.ofSeconds(3)));
        List<List<Change>> ends = new CopyOnWriteArrayList<>();
        CancellationToken token = service.match(book, List.of(scene("a", "Anya", "")), ai, protocol, false, null,
                new CharacterNamesService.Callback() {
                    @Override
                    public void onProgress(int done, int total) {
                    }

                    @Override
                    public void onFinished(List<Change> changes, Throwable error) {
                        assertThat(error).isNull();
                        ends.add(changes);
                    }
                });
        token.cancel();
        token.cancel();
        assertThat(ends).containsExactly(List.of());
    }
}
