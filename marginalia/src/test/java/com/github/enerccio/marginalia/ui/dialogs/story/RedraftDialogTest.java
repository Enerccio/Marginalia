package com.github.enerccio.marginalia.ui.dialogs.story;

import com.github.enerccio.marginalia.domain.collections.AnnotationSource;
import com.github.enerccio.marginalia.domain.collections.AnnotationStatus;
import com.github.enerccio.marginalia.domain.components.TurnInput;
import com.github.enerccio.marginalia.domain.model.impl.Annotation;
import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.model.impl.Summary;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.marginalia.domain.service.SummaryService.BlockTexts;
import com.github.enerccio.llm.commons.domain.service.run.Runs;
import com.github.enerccio.marginalia.test.MarginaliaTestBase;
import com.github.enerccio.llm.commons.ui.components.PageRuns;
import com.github.enerccio.marginalia.ui.dialogs.ManuscriptWindow;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ModalityMode;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.textfield.TextArea;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * The window of the redraft of a part: nothing is stored before Apply, Apply replaces the text. (Streaming the redraft
 * is {@code RedraftTest}, it needs a UI with a session.)
 */
class RedraftDialogTest extends MarginaliaTestBase {

    @Autowired
    private ChatMessageService chatMessageService;

    @Autowired
    private ManuscriptService manuscriptService;

    @Autowired
    private AnnotationService annotationService;

    @Autowired
    private SummaryService summaryService;

    // UI.setCurrent keeps only a weak reference, see WorkspaceStateTest
    private UI ui;

    private Manuscript book;
    private ChatMessage part;

    @BeforeEach
    void setUp() throws Exception {
        ui = new UI();
        UI.setCurrent(ui);
        login();
        Manuscript m = new Manuscript();
        m.setName(uniqueName("book"));
        book = manuscriptService.save(m);
        part = chatMessageService.find(chatMessageService.createPart(book, null, "He drew his sword.", new TurnInput(null, null, null, "Write the duel")).getId());
    }

    private static Stream<Component> all(Component root) {
        return Stream.concat(Stream.of(root), root.getChildren().flatMap(RedraftDialogTest::all));
    }

    private static List<Component> components(RedraftDialog dialog) {
        List<Component> components = new ArrayList<>(all(dialog).toList());
        dialog.getFooter().getElement().getChildren().forEach(e -> e.getComponent().ifPresent(components::add));
        return components;
    }

    private static TextArea redrafted(List<Component> components) {
        // the instructions come first, the redrafted text second
        return (TextArea) components.stream().filter(TextArea.class::isInstance).skip(1).findFirst().orElseThrow();
    }

    private static Button applyButton(List<Component> components) {
        return components.stream().filter(Button.class::isInstance).map(Button.class::cast)
                .filter(b -> "primary".equals(b.getThemeName())).reduce((first, second) -> second).orElseThrow();
    }

    @Test
    void applyIsOffUntilThereIsARedraftedText() {
        RedraftDialog dialog = RedraftDialog.create(book, part, saved -> {
        });
        List<Component> components = components(dialog);

        assertThat(applyButton(components).isEnabled()).isFalse();

        redrafted(components).setValue("He drew his sword slowly.");
        assertThat(applyButton(components).isEnabled()).isTrue();

        redrafted(components).setValue("  ");
        assertThat(applyButton(components).isEnabled()).isFalse();
    }

    @Test
    @SuppressWarnings("unchecked")
    void theLengthStartsAsTheSameAndOffersShorterAndLonger() {
        List<Component> components = components(RedraftDialog.create(book, part, saved -> {
        }));
        com.vaadin.flow.component.select.Select<RedraftService.Length> length = (com.vaadin.flow.component.select.Select<RedraftService.Length>)
                components.stream().filter(com.vaadin.flow.component.select.Select.class::isInstance).findFirst().orElseThrow();

        assertThat(length.getValue()).isEqualTo(RedraftService.Length.SAME);
        assertThat(length.getListDataView().getItems()).containsExactly(RedraftService.Length.values());
        assertThat(length.getItemLabelGenerator().apply(RedraftService.Length.SHORTER)).isEqualTo("Shorter");
        assertThat(length.getItemLabelGenerator().apply(RedraftService.Length.LONGER)).isEqualTo("Longer");
    }

    @Test
    void theDifferencesFollowTheEditedText() {
        List<Component> components = components(RedraftDialog.create(book, part, saved -> {
        }));
        com.vaadin.flow.component.details.Details changes = components.stream().filter(com.vaadin.flow.component.details.Details.class::isInstance)
                .map(com.vaadin.flow.component.details.Details.class::cast)
                .filter(d -> d.getContent().anyMatch(com.github.enerccio.llm.commons.ui.widgets.WordDiffView.class::isInstance)).findFirst().orElseThrow();
        assertThat(changes.isVisible()).isFalse();

        redrafted(components).setValue("He drew his sword slowly.");
        assertThat(changes.isVisible()).isTrue();

        redrafted(components).setValue(" ");
        assertThat(changes.isVisible()).isFalse();
    }

    @Test
    void applyReplacesTheTextOfThePart() throws Exception {
        AtomicReference<ChatMessage> applied = new AtomicReference<>();
        RedraftDialog dialog = RedraftDialog.create(book, part, applied::set);
        List<Component> components = components(dialog);
        dialog.open();

        redrafted(components).setValue("He drew his sword slowly, rain on the blade.");
        // nothing changed yet
        assertThat(chatMessageService.find(part.getId()).getResponse()).isEqualTo("He drew his sword.");

        applyButton(components).click();

        ChatMessage stored = chatMessageService.find(part.getId());
        assertThat(stored.getResponse()).isEqualTo("He drew his sword slowly, rain on the blade.");
        assertThat(stored.getWordCount()).isEqualTo(9);
        assertThat(applied.get().getResponse()).isEqualTo(stored.getResponse());
        assertThat(dialog.isOpened()).isFalse();
    }

    @Test
    void theAutomaticRedraftIsAppliedWhenTheModelIsDoneAndTheDialogCloses() throws Exception {
        AtomicReference<ChatMessage> applied = new AtomicReference<>();
        RedraftDialog dialog = RedraftDialog.createAuto(book, part, true, applied::set);
        dialog.open();

        dialog.completedForTest("He drew his sword slowly.");

        assertThat(chatMessageService.find(part.getId()).getResponse()).isEqualTo("He drew his sword slowly.");
        assertThat(applied.get().getResponse()).isEqualTo("He drew his sword slowly.");
        assertThat(dialog.isOpened()).isFalse();
    }

    @Test
    void theAutomaticRedraftWaitsForTheAuthorWhenItIsNotToBeAppliedByItself() throws Exception {
        AtomicReference<ChatMessage> applied = new AtomicReference<>();
        RedraftDialog dialog = RedraftDialog.createAuto(book, part, false, applied::set);
        dialog.open();

        dialog.completedForTest("He drew his sword slowly.");

        assertThat(chatMessageService.find(part.getId()).getResponse()).isEqualTo("He drew his sword.");
        assertThat(applied.get()).isNull();
        assertThat(dialog.isOpened()).isTrue();
    }

    @Test
    void anAutomaticRedraftOfADialogTheAuthorClosedIsNotApplied() throws Exception {
        AtomicReference<ChatMessage> applied = new AtomicReference<>();
        RedraftDialog dialog = RedraftDialog.createAuto(book, part, true, applied::set);
        dialog.open();
        dialog.close();

        dialog.completedForTest("He drew his sword slowly.");

        assertThat(chatMessageService.find(part.getId()).getResponse()).isEqualTo("He drew his sword.");
        assertThat(applied.get()).isNull();
    }

    @Test
    void anAutomaticRedraftWithoutATextIsNotApplied() throws Exception {
        RedraftDialog dialog = RedraftDialog.createAuto(book, part, true, saved -> {
        });
        dialog.open();

        dialog.completedForTest("  ");

        assertThat(chatMessageService.find(part.getId()).getResponse()).isEqualTo("He drew his sword.");
        assertThat(dialog.isOpened()).isTrue();
    }

    @Test
    void theAutomaticRedraftStartsWithTheOpenAnnotationsGivenToTheModel() throws Exception {
        annotationService.create(book, part, 0, 2, "Who is he?", AnnotationSource.AUTHOR, null, null);
        RedraftDialog dialog = RedraftDialog.createAuto(book, part, true, saved -> {
        });

        Checkbox withAnnotations = components(dialog).stream().filter(Checkbox.class::isInstance).map(Checkbox.class::cast).findFirst().orElseThrow();
        assertThat(withAnnotations.isVisible()).isTrue();
        assertThat(withAnnotations.getValue()).isTrue();
    }

    @Test
    void theAutomaticRedraftShowsTheRedraftAndTheAnnotatedOriginalAsTabs() throws Exception {
        annotationService.create(book, part, 3, 7, "Which sword?", AnnotationSource.AUTHOR, null, null);
        List<Component> components = components(RedraftDialog.createAuto(book, part, false, saved -> {
        }));

        com.vaadin.flow.component.tabs.TabSheet tabs = components.stream().filter(com.vaadin.flow.component.tabs.TabSheet.class::isInstance)
                .map(com.vaadin.flow.component.tabs.TabSheet.class::cast).findFirst().orElseThrow();
        assertThat(tabs.getTabAt(0).getLabel()).isEqualTo("Redrafted text");
        assertThat(tabs.getTabAt(1).getLabel()).isEqualTo("Original text with annotations");
        String original = all(tabs.getComponent(tabs.getTabAt(1))).filter(com.vaadin.flow.component.markdown.Markdown.class::isInstance)
                .map(c -> ((com.vaadin.flow.component.markdown.Markdown) c).getContent()).findFirst().orElseThrow();
        assertThat(original).contains("<mark").contains("drew").contains("data-annotation");
        // the note a click on the mark brings into view
        assertThat(all(tabs.getComponent(tabs.getTabAt(1))).anyMatch(c -> c.getElement().hasAttribute("data-annotation-id")
                && c.getElement().getTextRecursively().contains("Which sword?"))).isTrue();
    }

    @Test
    void theRedraftByTheAuthorHasNoTabs() {
        assertThat(components(RedraftDialog.create(book, part, saved -> {
        })).stream().anyMatch(com.vaadin.flow.component.tabs.TabSheet.class::isInstance)).isFalse();
    }

    @Test
    void theCheckboxOfTheAnnotationsIsThereOnlyForAPartThatHasOpenOnes() throws Exception {
        List<Component> without = components(RedraftDialog.create(book, part, saved -> {
        }));
        assertThat(without.stream().filter(Checkbox.class::isInstance).map(Checkbox.class::cast).findFirst().orElseThrow().isVisible()).isFalse();

        annotationService.create(book, part, 0, 2, "Who?", AnnotationSource.AUTHOR, null, null);
        Checkbox with = components(RedraftDialog.create(book, part, saved -> {
        })).stream().filter(Checkbox.class::isInstance).map(Checkbox.class::cast).findFirst().orElseThrow();

        assertThat(with.isVisible()).isTrue();
        assertThat(with.getValue()).isTrue();
    }

    @Test
    void applyResolvesTheAnnotationsTheRedraftWasAskedToDealWith() throws Exception {
        Annotation open = annotationService.create(book, part, 0, 2, "Who?", AnnotationSource.AUTHOR, null, null);
        // the redraft would have been asked to; the dialog remembers the open ones when it starts
        RedraftDialog dialog = RedraftDialog.create(book, part, saved -> {
        });
        List<Component> components = components(dialog);
        java.lang.reflect.Field addressed = RedraftDialog.class.getDeclaredField("addressed");
        addressed.setAccessible(true);
        @SuppressWarnings("unchecked")
        List<Annotation> list = (List<Annotation>) addressed.get(dialog);
        list.add(open);
        dialog.open();

        redrafted(components).setValue("Arthur drew his sword.");
        applyButton(components).click();

        assertThat(annotationService.find(open.getId()).getStatus()).isEqualTo(AnnotationStatus.RESOLVED);
    }

    /**
     * Puts a valid summary on the part.
     */
    private void summarize(ChatMessage message) throws Exception {
        Summary summary = new Summary();
        summary.setSummary("A duel.");
        summary = summaryService.save(summary);
        message = chatMessageService.find(message.getId());
        message.setSummary(summary);
        chatMessageService.save(message);
        summary = summaryService.find(summary.getId());
        summary.setSummaryMessageHash(summaryService.collectFirstBlock(
                chatMessageService.getBranchFromLeaf(chatMessageService.find(message.getId())).reversed().iterator(),
                BlockTexts.CURRENT).hash());
        summaryService.save(summary);
    }

    private static Checkbox revalidateBox(List<Component> components) {
        return components.stream().filter(Checkbox.class::isInstance).map(Checkbox.class::cast).skip(1).findFirst().orElseThrow();
    }

    @Test
    void theCheckboxOfTheSummariesIsThereOnlyForAPartThatASummaryDescribes() throws Exception {
        assertThat(revalidateBox(components(RedraftDialog.create(book, part, saved -> {
        }))).isVisible()).isFalse();

        summarize(part);

        Checkbox box = revalidateBox(components(RedraftDialog.create(book, part, saved -> {
        })));
        assertThat(box.isVisible()).isTrue();
        assertThat(box.getValue()).isFalse();
    }

    @Test
    void theAutomaticRedraftNeverOffersToRevalidateSummaries() throws Exception {
        summarize(part);

        for (boolean apply : new boolean[]{true, false}) {
            Checkbox box = revalidateBox(components(RedraftDialog.createAuto(book, part, apply, saved -> {
            })));
            assertThat(box.isVisible()).isFalse();
            assertThat(box.getValue()).isFalse();
        }
    }

    @Test
    void applyLeavesTheSummaryOutdatedUnlessTheAuthorRevalidatesIt() throws Exception {
        summarize(part);
        RedraftDialog dialog = RedraftDialog.create(book, part, saved -> {
        });
        List<Component> components = components(dialog);
        dialog.open();

        redrafted(components).setValue("He drew his sword slowly.");
        applyButton(components).click();

        Summary summary = summaryService.find(chatMessageService.find(part.getId()).getSummary().getId());
        assertThat(summaryService.collectBlocks(List.of(chatMessageService.find(part.getId()))))
                .allMatch(block -> !block.isValid());
        assertThat(summary.getSummary()).isEqualTo("A duel.");
    }

    @Test
    void applyRevalidatesTheSummariesTheRedraftMadeOutdatedWhenAsked() throws Exception {
        summarize(part);
        RedraftDialog dialog = RedraftDialog.create(book, part, saved -> {
        });
        List<Component> components = components(dialog);
        dialog.open();

        revalidateBox(components).setValue(true);
        redrafted(components).setValue("He drew his sword slowly.");
        applyButton(components).click();

        assertThat(summaryService.collectBlocks(List.of(chatMessageService.find(part.getId()))))
                .isNotEmpty().allMatch(SummaryService.SummaryBlock::isValid);
    }

    @Test
    void thePassageReplacesOnlyItselfAndKeepsTheWhitespaceAroundIt() {
        RedraftService.Passage passage = new RedraftService.Passage(3, 12);

        assertThat(RedraftDialog.replacePassage("A.  Old one. B.", passage, "New text.")).isEqualTo("A.  New text. B.");
        assertThat(RedraftDialog.replacePassage("A.  Old one. B.", new RedraftService.Passage(4, 12), "\n New text.\n")).isEqualTo("A.  New text. B.");
        assertThat(RedraftDialog.replacePassage("Old one", new RedraftService.Passage(0, 7), "New")).isEqualTo("New");
    }

    @Test
    void applyForAPassageReplacesJustThePassage() throws Exception {
        // "He drew his sword." - the passage is "drew his sword"
        AtomicReference<ChatMessage> applied = new AtomicReference<>();
        RedraftDialog dialog = RedraftDialog.create(book, part, new RedraftService.Passage(3, 17), applied::set);
        List<Component> components = components(dialog);
        dialog.open();

        // the selected text, the instructions, the redrafted text
        TextArea redraftedText = (TextArea) components.stream().filter(TextArea.class::isInstance).skip(2).findFirst().orElseThrow();
        redraftedText.setValue("slowly lifted the blade");
        applyButton(components).click();

        assertThat(chatMessageService.find(part.getId()).getResponse()).isEqualTo("He slowly lifted the blade.");
        assertThat(applied.get().getResponse()).isEqualTo("He slowly lifted the blade.");
        assertThat(dialog.isOpened()).isFalse();
    }

    @Test
    void applyForAPassageIsRefusedWhenThePartChangedMeanwhile() throws Exception {
        RedraftDialog dialog = RedraftDialog.create(book, part, new RedraftService.Passage(3, 17), saved -> {
        });
        List<Component> components = components(dialog);
        dialog.open();
        chatMessageService.updateResponse(book, part, "He sheathed his sword.");

        ((TextArea) components.stream().filter(TextArea.class::isInstance).skip(2).findFirst().orElseThrow()).setValue("slowly lifted the blade");
        applyButton(components).click();

        assertThat(chatMessageService.find(part.getId()).getResponse()).isEqualTo("He sheathed his sword.");
    }

    @Test
    void onlyTheAnnotationsInThePassageOfferTheCheckbox() throws Exception {
        annotationService.create(book, part, 0, 2, "Who?", AnnotationSource.AUTHOR, null, null);
        Checkbox outside = components(RedraftDialog.create(book, part, new RedraftService.Passage(3, 17), saved -> {
        })).stream().filter(Checkbox.class::isInstance).map(Checkbox.class::cast).findFirst().orElseThrow();
        assertThat(outside.isVisible()).isFalse();

        annotationService.create(book, part, 8, 12, "Cliche", AnnotationSource.AUTHOR, null, null);
        Checkbox inside = components(RedraftDialog.create(book, part, new RedraftService.Passage(3, 17), saved -> {
        })).stream().filter(Checkbox.class::isInstance).map(Checkbox.class::cast).findFirst().orElseThrow();
        assertThat(inside.isVisible()).isTrue();
    }

    // ---- the window beside the story (TODO.CONCURRENCY.md step 3)

    @Test
    void theWindowIsNotModalAndMarksItsPartBusyUntilItIsClosed() {
        RedraftDialog dialog = RedraftDialog.create(book, part, saved -> {
        });
        assertThat(Runs.busyWith(part.getId())).isNull();

        dialog.open();

        assertThat(dialog.getModality()).isEqualTo(ModalityMode.MODELESS);
        assertThat(Runs.busyWith(part.getId())).contains(book.getName());
        dialog.close();
        assertThat(Runs.busyWith(part.getId())).isNull();
    }

    @Test
    void aFoldedWindowStaysWithItsPartUntilItIsClosedFromTheCorner() {
        RedraftDialog dialog = RedraftDialog.create(book, part, saved -> {
        });
        dialog.open();

        dialog.floatingForTest().minimise();

        assertThat(dialog.isOpened()).isFalse();
        PageRuns.Run run = PageRuns.of(ui).getRuns().getFirst();
        assertThat(run.isMinimised()).isTrue();
        assertThat(Runs.busyWith(part.getId())).isNotNull();
        run.open();
        assertThat(dialog.isOpened()).isTrue();
        assertThat(run.isMinimised()).isFalse();
        dialog.floatingForTest().minimise();
        run.close();
        assertThat(PageRuns.of(ui).getRuns()).isEmpty();
        assertThat(Runs.busyWith(part.getId())).isNull();
    }

    @Test
    void closingTheBookEndsAFoldedWindow() {
        // the book window, attached and modal as the browser would have it (only a book's window ends the run, not any modal)
        Dialog bookWindow = new BookWindow();
        ui.addModal(bookWindow);
        bookWindow.open();
        RedraftDialog dialog = RedraftDialog.create(book, part, saved -> {
        });
        dialog.open();
        dialog.floatingForTest().minimise();
        assertThat(PageRuns.of(ui).getRuns()).hasSize(1);

        // a closed window leaves the page (the browser is told, here it is taken away at once)
        bookWindow.close();
        ui.remove(bookWindow);

        assertThat(PageRuns.of(ui).getRuns()).isEmpty();
    }

    @Test
    void aFoldedAutomaticRedraftIsStillAppliedByItself() throws Exception {
        AtomicReference<ChatMessage> applied = new AtomicReference<>();
        RedraftDialog dialog = RedraftDialog.createAuto(book, part, true, applied::set);
        dialog.open();
        dialog.floatingForTest().minimise();

        dialog.completedForTest("He drew his sword slowly.");

        assertThat(chatMessageService.find(part.getId()).getResponse()).isEqualTo("He drew his sword slowly.");
        assertThat(applied.get()).isNotNull();
        assertThat(PageRuns.of(ui).getRuns()).isEmpty();
    }

    @Test
    void aRedraftOfAPartEditedMeanwhileIsNotAppliedWithoutAsking() throws Exception {
        AtomicReference<ChatMessage> applied = new AtomicReference<>();
        RedraftDialog dialog = RedraftDialog.create(book, part, applied::set);
        List<Component> components = components(dialog);
        dialog.open();
        redrafted(components).setValue("He drew his sword slowly.");
        chatMessageService.update(part, p -> p.setResponse("He drew his dagger."));

        dialog.applyForTest();

        assertThat(chatMessageService.find(part.getId()).getResponse()).isEqualTo("He drew his dagger.");
        assertThat(applied.get()).isNull();
        // the author is asked (the question is a window of its own)
        assertThat(dialog.isOpened()).isTrue();
    }

    @Test
    void anAutomaticRedraftOfAPartEditedMeanwhileWaitsForTheAuthor() throws Exception {
        AtomicReference<ChatMessage> applied = new AtomicReference<>();
        RedraftDialog dialog = RedraftDialog.createAuto(book, part, true, applied::set);
        dialog.open();
        chatMessageService.update(part, p -> p.setResponse("He drew his dagger."));

        dialog.completedForTest("He drew his sword slowly.");

        assertThat(chatMessageService.find(part.getId()).getResponse()).isEqualTo("He drew his dagger.");
        assertThat(applied.get()).isNull();
        assertThat(dialog.isOpened()).isTrue();
    }

    @Test
    void aRedraftOfADeletedPartWritesNothing() throws Exception {
        AtomicReference<ChatMessage> applied = new AtomicReference<>();
        RedraftDialog dialog = RedraftDialog.create(book, part, applied::set);
        List<Component> components = components(dialog);
        dialog.open();
        redrafted(components).setValue("He drew his sword slowly.");
        // the window holds the part: a delete is refused while it is open
        assertThatThrownBy(() -> chatMessageService.deleteNodeAndMigrateChildren(part, manuscriptService.find(book.getId()), false))
                .isInstanceOf(Runs.HeldException.class);
        // what the hold can not see (a bulk statement) may still take it away
        dialog.floatingForTest().holdForTest().end();
        chatMessageService.deleteNodeAndMigrateChildren(part, manuscriptService.find(book.getId()), false);

        dialog.applyForTest();

        assertThat(applied.get()).isNull();
        assertThat(dialog.isOpened()).isFalse();
    }

    /**
     * A stand-in for the window of a book: the run looks for a {@link ManuscriptWindow} among the open dialogs.
     */
    private static class BookWindow extends Dialog implements ManuscriptWindow {
        private Runnable onClose;

        @Override public void create() {}
        @Override public Manuscript getManuscript() { return null; }
        @Override public com.github.enerccio.llm.commons.domain.model.impl.AI getAi() { return null; }
        @Override public void selectStoryPart() {}
        @Override public void reload() {}
        @Override public void showMessage(Long messageId) {}
        @Override public Runnable getOnClose() { return onClose; }
        @Override public void setOnClose(Runnable onClose) { this.onClose = onClose; }
        @Override public void setOnStateChange(Runnable onStateChange) {}
        @Override public void stateChanged() {}
        @Override public Manuscript refreshManuscript() { return null; }
        @Override public Manuscript save() { return null; }
        @Override public void freeze() {}
        @Override public void unfreeze() {}
        @Override public com.google.gson.JsonObject storeState() { return new com.google.gson.JsonObject(); }
        @Override public void restoreState(com.google.gson.JsonObject self) {}
    }
}
