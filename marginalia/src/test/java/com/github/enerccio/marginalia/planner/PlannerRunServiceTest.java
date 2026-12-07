package com.github.enerccio.marginalia.planner;

import com.github.enerccio.llm.commons.domain.service.run.Runs;
import com.github.enerccio.marginalia.domain.model.PlannedScene;
import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.ChatMessageService;
import com.github.enerccio.marginalia.domain.service.PlannerRunService;
import com.github.enerccio.marginalia.domain.service.PlannerService;
import com.github.enerccio.marginalia.domain.service.SummaryService;
import com.github.enerccio.marginalia.domain.service.impl.PlannerRunServiceImpl;
import com.github.enerccio.marginalia.domain.service.impl.generation.AfterPart;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationControllerEvent.Registration;
import com.github.enerccio.marginalia.test.GenerationTestBase;
import com.github.enerccio.llm.commons.test.llm.MockLLMResponse;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import com.github.enerccio.llm.commons.domain.service.SettingService;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * The automatic run of the planner: the scenes that are not done, each generated with what follows its part, ticked, and the book
 * summarized on the way.
 */
class PlannerRunServiceTest extends GenerationTestBase {

    @Autowired
    private PlannerRunService plannerRunService;

    @Autowired
    private PlannerService plannerService;

    @Autowired
    private ChatMessageService chatMessageService;

    @Autowired
    private SummaryService summaryService;

    @Autowired
    private SettingService settingService;

    private final List<Registration> bindings = new ArrayList<>();
    private final List<String> read = new CopyOnWriteArrayList<>();

    @AfterEach
    void unbind() {
        bindings.forEach(Registration::unregister);
        bindings.clear();
    }

    private record End(Runs.Outcome outcome, String message) {
    }

    /** Where the test sees the run end. */
    private static final class Shown implements PlannerRunService.Display {
        private final CompletableFuture<End> end = new CompletableFuture<>();
        private final List<String> written = new CopyOnWriteArrayList<>();

        @Override
        public void sceneWritten() {
            written.add("scene");
        }

        @Override
        public void ended(Runs.Outcome outcome, String message) {
            end.complete(new End(outcome, message));
        }

        End await() throws Exception {
            return end.get(60, TimeUnit.SECONDS);
        }
    }

    /** A step after the part of the book's generations: it records the instructions of the part, then does {@code work}. */
    private void bind(Manuscript book, boolean waitsForAuthor, AfterPart.Handler work) {
        bindings.add(storyGenerationService.addAfterPartBinding(new AfterPart.Binding("test.read", () -> "test step",
                AfterPart.Stage.EXTRACT, AfterPart.Mode.PARALLEL, new AfterPart.Handler() {
            @Override
            public boolean appliesTo(Manuscript candidate) {
                return Objects.equals(candidate.getId(), book.getId());
            }

            @Override
            public boolean waitsForAuthor(Manuscript candidate) {
                return waitsForAuthor;
            }

            @Override
            public void run(AfterPart.Context context) throws Exception {
                work.run(context);
                read.add(context.getPart().getInstructions());
            }
        })));
    }

    private Manuscript bookWithScenes(String... instructions) throws Exception {
        Manuscript book = manuscriptService.save(newManuscript());
        for (String each : instructions) {
            plannerService.add(book, new PlannedScene(each, "the hall", "Anna", "Anna, Ben", each));
        }
        return book;
    }

    private List<ChatMessage> story(Manuscript book) throws Exception {
        Manuscript stored = manuscriptService.find(book.getId());
        return stored.getActiveLeaf() == null ? List.of() : chatMessageService.getBranchFromLeaf(stored.getActiveLeaf());
    }

    private static PlannerRunService.Options scenes(int count) {
        return new PlannerRunService.Options(count, false, 0, 0);
    }

    @Test
    void writesTheFirstScenesThatAreNotDoneEachWithWhatFollowsItsPartAndTicksThem() throws Exception {
        Manuscript book = bookWithScenes("first", "second", "third", "fourth");
        plannerService.setDone(book, plannerService.list(book).getFirst().getUuid(), true);
        bind(book, false, context -> {
        });
        Shown shown = new Shown();

        Runs.Run run = plannerRunService.start(book, scenes(2), shown);
        End end = shown.await();

        assertThat(end.outcome()).isEqualTo(Runs.Outcome.FINISHED);
        assertThat(end.message()).contains("2");
        assertThat(run.isEnded()).isTrue();
        assertThat(story(book)).extracting(ChatMessage::getInstructions).containsExactly("second", "third");
        assertThat(story(book)).allSatisfy(part -> assertThat(part.getSceneSetting()).isEqualTo("the hall"));
        assertThat(read).as("what follows each part ran before the next scene").containsExactly("second", "third");
        assertThat(plannerService.list(book)).extracting(PlannedScene::isDone).containsExactly(true, true, true, false);
        assertThat(shown.written).hasSize(2);
        assertThat(plannerRunService.isRunning(book)).isFalse();
    }

    @Test
    void doesNotStartWhileAStepAfterThePartWaitsForTheAuthor() throws Exception {
        Manuscript book = bookWithScenes("first");
        bind(book, true, context -> {
        });

        assertThatThrownBy(() -> plannerRunService.checkCanStart(book)).isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("test step");
        assertThatThrownBy(() -> plannerRunService.start(book, scenes(1), null)).isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("test step");
        assertThat(story(book)).isEmpty();
    }

    @Test
    void doesNotStartWhenEverySceneIsDone() throws Exception {
        Manuscript book = bookWithScenes("first");
        plannerService.setDone(book, plannerService.list(book).getFirst().getUuid(), true);

        assertThatThrownBy(() -> plannerRunService.start(book, scenes(3), null)).isInstanceOf(IllegalStateException.class);
    }

    @Test
    void stopEndsTheRunAndTheSceneInHandStaysNotDone() throws Exception {
        Manuscript book = bookWithScenes("first", "second");
        CountDownLatch reading = new CountDownLatch(1);
        bind(book, false, context -> {
            reading.countDown();
            context.await(new CompletableFuture<>());
        });
        Shown shown = new Shown();

        Runs.Run run = plannerRunService.start(book, scenes(2), shown);
        assertThat(reading.await(30, TimeUnit.SECONDS)).isTrue();
        run.stop();
        End end = shown.await();

        assertThat(end.outcome()).isEqualTo(Runs.Outcome.STOPPED);
        assertThat(story(book)).extracting(ChatMessage::getInstructions).containsExactly("first");
        assertThat(plannerService.list(book)).extracting(PlannedScene::isDone).containsExactly(false, false);
        assertThat(Runs.ofContainer(book.getId())).noneMatch(each -> Runs.AFTER_PART.equals(each.getSource()) && !each.isEnded());
    }

    @Test
    void aPauseHoldsWhatFollowsThePartAndTheNextSceneUntilResume() throws Exception {
        UserSetting setting = settingService.getOrCreate(UserSetting.class);
        setting.setPauseMinutes(0);
        settingService.save(setting);
        Manuscript book = bookWithScenes("first", "second");
        CountDownLatch writing = new CountDownLatch(1);
        llm.enqueue(MockLLMResponse.text("generated").waitFor(writing));
        bind(book, false, context -> {
        });
        Shown shown = new Shown();

        Runs.Run run = plannerRunService.start(book, scenes(2), shown);
        // paused while the first scene is written: it is written, nothing after it starts
        llm.awaitCompletionRequests(1, Duration.ofSeconds(30));
        run.pause();
        writing.countDown();
        Runs.Run after = null;
        long until = System.currentTimeMillis() + 30_000;
        while (after == null && System.currentTimeMillis() < until) {
            after = Runs.ofContainer(book.getId()).stream().filter(each -> Runs.AFTER_PART.equals(each.getSource()) && each.isHolding())
                    .findFirst().orElse(null);
            Thread.sleep(20);
        }
        assertThat(after).as("what follows the first part holds with the run").isNotNull();
        assertThat(read).isEmpty();
        assertThat(story(book)).extracting(ChatMessage::getInstructions).containsExactly("first");

        // Resume on the entry of what follows the part resumes the run too
        after.resume();
        End end = shown.await();

        assertThat(end.outcome()).isEqualTo(Runs.Outcome.FINISHED);
        assertThat(read).containsExactly("first", "second");
        assertThat(run.isPaused()).isFalse();
    }

    @Test
    void aPauseAfterTheSceneHoldsTheNextSceneUntilResume() throws Exception {
        UserSetting setting = settingService.getOrCreate(UserSetting.class);
        setting.setPauseMinutes(0);
        settingService.save(setting);
        Manuscript book = bookWithScenes("first", "second");
        AtomicReference<Runs.Run> planner = new AtomicReference<>();
        CountDownLatch started = new CountDownLatch(1);
        bind(book, false, context -> {
            started.await(10, TimeUnit.SECONDS);
            if (read.isEmpty()) {
                // the author pauses while what follows the first part works
                planner.get().pause();
            }
        });
        Shown shown = new Shown();

        planner.set(plannerRunService.start(book, scenes(2), shown));
        started.countDown();
        Runs.Run run = planner.get();
        long until = System.currentTimeMillis() + 30_000;
        while (!run.isHolding() && System.currentTimeMillis() < until) {
            Thread.sleep(20);
        }

        assertThat(run.isHolding()).as("the run holds before the next scene").isTrue();
        assertThat(read).containsExactly("first");
        assertThat(story(book)).hasSize(1);

        run.resume();
        End end = shown.await();

        assertThat(end.outcome()).isEqualTo(Runs.Outcome.FINISHED);
        assertThat(story(book)).extracting(ChatMessage::getInstructions).containsExactly("first", "second");
    }

    @Test
    void summarizesTheBookWhenItsTextWithoutASummaryGetsOverTheLimit() throws Exception {
        Manuscript book = bookWithScenes("first", "second", "third");
        Shown shown = new Shown();

        plannerRunService.start(book, new PlannerRunService.Options(3, true, 1, 0), shown);
        End end = shown.await();

        assertThat(end.outcome()).isEqualTo(Runs.Outcome.FINISHED);
        assertThat(story(book)).hasSize(3);
        assertThat(summaryService.unsummarizedParts(manuscriptService.find(book.getId()))).as("the older parts got summaries")
                .hasSizeLessThanOrEqualTo(1);
    }

    @Test
    void theSummariesEndAtAPartAndKeepAtLeastTheNewestTokens() {
        List<ChatMessage> parts = List.of(part(99), part(99), part(99), part(99));

        assertThat(PlannerRunServiceImpl.summarizeTo(parts, 400, 100)).as("not over the limit").isNull();
        assertThat(PlannerRunServiceImpl.summarizeTo(parts, 399, 100)).as("the last part keeps 100 tokens").isSameAs(parts.get(2));
        assertThat(PlannerRunServiceImpl.summarizeTo(parts, 399, 101)).as("rounded to a whole part").isSameAs(parts.get(1));
        assertThat(PlannerRunServiceImpl.summarizeTo(parts, 399, 0)).isSameAs(parts.get(3));
        assertThat(PlannerRunServiceImpl.summarizeTo(parts, 300, 1000)).as("nothing left to summarize").isNull();
    }

    private static ChatMessage part(long tokens) {
        ChatMessage part = new ChatMessage();
        part.setTokenCount(tokens);
        return part;
    }
}
