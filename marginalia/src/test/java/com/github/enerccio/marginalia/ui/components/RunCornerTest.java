package com.github.enerccio.marginalia.ui.components;

import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.ui.components.PageRuns;
import com.github.enerccio.llm.commons.ui.components.RunCorner;

import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.ManuscriptService;
import com.github.enerccio.llm.commons.domain.service.run.Runs;
import com.github.enerccio.marginalia.test.MarginaliaTestBase;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The panel of the runs: the runs of the user from the registry, and the windows of the page folded into it.
 */
class RunCornerTest extends MarginaliaTestBase {

    @Autowired
    private ManuscriptService manuscriptService;

    // UI.setCurrent keeps a weak reference only
    private UI ui;

    @BeforeEach
    void setUp() throws Exception {
        ui = new UI();
        UI.setCurrent(ui);
        login();
    }

    @AfterEach
    void tearDown() {
        UI.setCurrent(null);
    }

    private static Stream<Component> all(Component root) {
        return Stream.concat(Stream.of(root), root.getChildren().flatMap(RunCornerTest::all));
    }

    private static List<Button> buttons(RunCorner corner) {
        return all(corner.panelForTest()).filter(Button.class::isInstance).map(Button.class::cast)
                .filter(button -> !button.getText().isEmpty()).toList();
    }

    private static String texts(RunCorner corner) {
        return corner.panelForTest().getElement().getTextRecursively();
    }

    @Test
    void aFoldedWindowOpensThePanelWithOpenAndStopAndCloseOnceTheModelIsDone() {
        RunCorner corner = new RunCorner();
        ui.add(corner);
        PageRuns runs = PageRuns.of(ui);
        assertThat(runs.hasCorner()).isTrue();
        AtomicInteger opened = new AtomicInteger();
        AtomicInteger stopped = new AtomicInteger();
        AtomicInteger closed = new AtomicInteger();
        PageRuns.Run run = runs.add(() -> "Annotating · Book", opened::incrementAndGet, stopped::incrementAndGet, closed::incrementAndGet);
        run.setRunning(true);

        assertThat(corner.panelForTest().isVisible()).as("an open window without a run is not in the panel").isFalse();
        run.setMinimised(true);
        assertThat(corner.panelForTest().isVisible()).isTrue();
        assertThat(corner.isExpandedForTest()).as("folding a window shows it").isTrue();

        List<Button> buttons = buttons(corner);
        assertThat(buttons).extracting(Button::getText).containsExactly("Open", "Stop");
        buttons.get(0).click();
        buttons.get(1).click();
        assertThat(opened.get()).isEqualTo(1);
        assertThat(stopped.get()).isEqualTo(1);

        // the model is done: the window can be closed from the panel
        run.setRunning(false);
        assertThat(buttons(corner)).extracting(Button::getText).containsExactly("Open", "Close");
        buttons(corner).get(1).click();
        assertThat(closed.get()).isEqualTo(1);

        run.remove();
        assertThat(corner.panelForTest().isVisible()).isFalse();
        ui.remove(corner);
        assertThat(runs.hasCorner()).isFalse();
    }

    @Test
    void aRunOfTheUserFromAnotherPageIsListedWithItsBookTheModelsTextAndStop() throws Exception {
        Manuscript m = new Manuscript();
        m.setName(uniqueName("book"));
        Manuscript book = manuscriptService.save(m);
        RunCorner corner = new RunCorner();
        ui.add(corner);
        AtomicInteger stopped = new AtomicInteger();

        UI other = new UI();
        Runs.Run run = Runs.run("reallang-translator", () -> "Translating the speech").container(book).page(other)
                .onStop(stopped::incrementAndGet).start();
        try {
            // a test page has no session: the listeners of the registry do not reach it, the test does what they do
            corner.refreshForTest();
            assertThat(corner.panelForTest().isVisible()).isTrue();
            assertThat(corner.isExpandedForTest()).as("a chip until it is opened").isFalse();
            assertThat(texts(corner)).contains("Translating the speech");

            corner.setExpandedForTest(true);
            run.waiting(2);
            corner.refreshForTest();
            assertThat(texts(corner)).contains(book.getName()).contains("2 requests before this one");

            run.requestStarted();
            run.chunk(false, "Er sagte: ");
            run.chunk(false, "Guten Tag.");
            // the text is shown a moment later, not for every piece (here: when the list is drawn again)
            corner.setExpandedForTest(true);
            assertThat(corner.shownTextsForTest()).containsExactly("Er sagte: Guten Tag.");
            assertThat(texts(corner)).contains("The model is writing");

            buttons(corner).stream().filter(b -> b.getText().equals("Stop")).findFirst().orElseThrow().click();
            assertThat(stopped.get()).isEqualTo(1);
            corner.refreshForTest();
            assertThat(texts(corner)).contains("Stopping");
        } finally {
            run.end();
        }
        corner.refreshForTest();
        assertThat(corner.panelForTest().isVisible()).as("nothing runs").isFalse();
        assertThat(run.getOutcome()).isEqualTo(Runs.Outcome.STOPPED);
    }

    @Test
    void theEntryOfARunStaysInThePageWhenAnotherStartsAndEnds() throws Exception {
        RunCorner corner = new RunCorner();
        ui.add(corner);
        Runs.Run run = Runs.run("summaries", () -> "Generating summaries").start();
        Runs.Run second = null;
        try {
            run.requestStarted();
            run.chunk(true, "Let me see.");
            corner.setExpandedForTest(true);
            Component box = textBox(corner);

            second = Runs.run("test", () -> "Second one").start();
            corner.refreshForTest();
            assertThat(texts(corner)).contains("Generating summaries").contains("Second one");
            assertThat(textBox(corner)).as("the box the user may have scrolled is the same").isSameAs(box);
            second.end();
            second.dismiss();
            corner.refreshForTest();
            assertThat(texts(corner)).doesNotContain("Second one");
            assertThat(textBox(corner)).isSameAs(box);

            corner.setExpandedForTest(false);
            corner.setExpandedForTest(true);
            assertThat(textBox(corner)).as("closed and opened again it follows the text from its end").isNotSameAs(box);
        } finally {
            run.end();
            if (second != null) {
                second.end();
            }
            Runs.reset();
        }
    }

    private static Component textBox(RunCorner corner) {
        return all(corner.panelForTest()).filter(c -> c.isVisible() && c.getElement().getClassList().contains(CssStyles.RUN_CORNER_TEXT))
                .findFirst().orElseThrow();
    }

    @Test
    void aRunThatEndedStaysInTheListWithHowItWentUntilItIsClosed() throws Exception {
        RunCorner corner = new RunCorner();
        ui.add(corner);
        Runs.Run finished = Runs.run("reallang-translator", () -> "Translating the speech").page(new UI()).start();
        Runs.Run failed = Runs.run("summaries", () -> "Generating summaries").start();
        Runs.Run stopped = Runs.run("test", () -> "Stopped one").onStop(() -> {
        }).start();
        stopped.stop();
        try {
            finished.end(Runs.Outcome.FINISHED);
            failed.end(Runs.Outcome.FAILED);
            stopped.end();
            corner.setExpandedForTest(true);

            assertThat(corner.panelForTest().isVisible()).isTrue();
            assertThat(texts(corner)).contains("Translating the speech").contains("Completed")
                    .contains("Generating summaries").contains("Failed")
                    .as("the author stopped it").doesNotContain("Stopped one");
            assertThat(buttons(corner)).extracting(Button::getText).containsExactly("Close", "Close");

            buttons(corner).getFirst().click();
            corner.refreshForTest();
            assertThat(Runs.finishedOfUser(finished.getOwnerId())).containsExactly(finished);
            buttons(corner).getFirst().click();
            corner.refreshForTest();
            assertThat(corner.panelForTest().isVisible()).isFalse();
        } finally {
            Runs.reset();
        }
    }

    @Test
    void theRunsOfAnotherUserAndTheWindowOfABookAreNotListed() throws Exception {
        RunCorner corner = new RunCorner();
        ui.add(corner);
        Manuscript m = new Manuscript();
        m.setName(uniqueName("book"));
        Manuscript book = manuscriptService.save(m);
        Runs.Run window = Runs.run(Runs.CONTAINER_WINDOW, () -> "Open").container(book).page(ui).quiet().start();
        Runs.Run someoneElses = Runs.run("test", () -> "Elsewhere").owner(-1L).start();
        try {
            corner.refreshForTest();
            assertThat(corner.panelForTest().isVisible()).isFalse();
        } finally {
            window.end();
            someoneElses.end();
        }
    }

    @Test
    void theEndOfARunWhosePageIsGoneIsNotifiedByAnotherPageOfTheUserOnceAndAStoppedOneNot() throws Exception {
        RunCorner corner = new RunCorner();
        ui.add(corner);
        Manuscript m = new Manuscript();
        m.setName(uniqueName("book"));
        Manuscript book = manuscriptService.save(m);
        Runs.Run finished = Runs.run("summaries", () -> "Rewriting the summaries").container(book).page(new UI())
                .notifies("resummarize", false, book.getName()).start();
        finished.end(Runs.Outcome.FINISHED);
        corner.endedForTest(finished);
        assertThat(finished.claimNotice()).as("this page sent it").isFalse();

        Runs.Run stopped = Runs.run("summaries", () -> "Rewriting the summaries").container(book).page(new UI())
                .notifies("resummarize", false, book.getName()).onStop(() -> {
                }).start();
        stopped.stop();
        stopped.end();
        corner.endedForTest(stopped);
        assertThat(stopped.claimNotice()).as("the author stopped it, nothing to say").isTrue();
    }
}
