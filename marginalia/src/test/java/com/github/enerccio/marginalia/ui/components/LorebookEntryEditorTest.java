package com.github.enerccio.marginalia.ui.components;

import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.marginalia.domain.service.LorebookEntryService;
import com.github.enerccio.marginalia.domain.service.LorebookService;
import com.github.enerccio.marginalia.test.MarginaliaTestBase;
import com.github.enerccio.llm.commons.ui.widgets.MarkdownEditor;
import com.vaadin.flow.component.AbstractField;
import com.vaadin.flow.component.AbstractField.ComponentValueChangeEvent;
import com.vaadin.flow.component.ComponentUtil;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.node.BaseJsonNode;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * An entry in a tab of the lorebook editor: the fields show it and every change the user makes is saved at once.
 */
class LorebookEntryEditorTest extends MarginaliaTestBase {

    @Autowired
    private LorebookService lorebookService;

    @Autowired
    private LorebookEntryService lorebookEntryService;

    @Autowired
    private com.github.enerccio.llm.commons.domain.service.ResourceService resourceService;

    // UI.setCurrent keeps a weak reference only
    private UI ui;
    private LorebookEntry entry;
    private final AtomicInteger changed = new AtomicInteger();

    @BeforeEach
    void currentUI() throws Exception {
        ui = new UI();
        UI.setCurrent(ui);
        login();
        Lorebook lorebook = new Lorebook();
        lorebook.setName("World");
        lorebook.setSubbooks(new ArrayList<>());
        lorebook = lorebookService.save(lorebook);
        entry = new LorebookEntry();
        entry.setLorebook(lorebook);
        entry.setName("Varro");
        entry.setPayload("A captain.");
        entry.setComment("Dies in book two.");
        entry.setOrder(50);
        entry = lorebookEntryService.save(entry);
    }

    @AfterEach
    void noCurrentUI() {
        UI.setCurrent(null);
        ui = null;
    }

    private LorebookEntryEditor editor() {
        return new LorebookEntryEditor(entry, new LorebookTokens(), changed::incrementAndGet).create();
    }

    /**
     * A change the user made in the browser.
     */
    private static <T> void typed(AbstractField<?, T> field, T value) {
        T old = field.getValue();
        field.setValue(value);
        ComponentUtil.fireEvent(field, new ComponentValueChangeEvent<>(field, field, old, true));
    }

    /**
     * The React editor sends the text as the state "value" of the element.
     */
    private static void typed(MarkdownEditor editor, String text) {
        editor.getElement().setPropertyJson("value", (BaseJsonNode) JsonMapper.builder().build().valueToTree(text));
    }

    private LorebookEntry saved() throws Exception {
        return lorebookEntryService.find(entry.getId());
    }

    @Test
    void theFieldsShowTheEntry() {
        LorebookEntryEditor editor = editor();

        assertThat(editor.getNameField().getValue()).isEqualTo("Varro");
        assertThat(editor.getOrderField().getValue()).isEqualTo(50);
        assertThat(editor.getEnabledBox().getValue()).isTrue();
        assertThat(editor.getContentEditor().getValue()).isEqualTo("A captain.");
        assertThat(editor.getNoteField().getValue()).isEqualTo("Dies in book two.");
        assertThat(editor.getTokensSpan().getText()).startsWith("~");
        assertThat(editor.getProblemSpan().getText()).isEmpty();
    }

    @Test
    void theShortVersionIsSavedAndSaysWhenTheContentChanged() throws Exception {
        LorebookEntryEditor editor = editor();
        ShortVersionEditor brief = editor.getShortVersionEditor();
        assertThat(brief.getEnabledBox().getValue()).isFalse();

        typed(brief.getEnabledBox(), true);
        typed(brief.getTextField(), "The captain.");
        typed(brief.getOnMatchSelect(), true);
        assertThat(saved().hasShortVersion()).isTrue();
        assertThat(saved().getShortVersion()).isEqualTo("The captain.");
        assertThat(saved().isShortVersionOnMatch()).isTrue();
        assertThat(brief.getOutdatedSpan().isVisible()).isFalse();

        typed(editor.getContentEditor(), "A dead captain.");
        assertThat(brief.getOutdatedSpan().isVisible()).isTrue();
        brief.getStillFitsButton().click();
        assertThat(brief.getOutdatedSpan().isVisible()).isFalse();
        assertThat(saved().isShortVersionOutdated()).isFalse();
        assertThat(saved().getShortVersion()).isEqualTo("The captain.");
    }

    @Test
    void theNameTheOrderAndEnabledAreSavedAtOnce() throws Exception {
        LorebookEntryEditor editor = editor();

        typed(editor.getNameField(), "Captain Varro");
        typed(editor.getOrderField(), 7);
        typed(editor.getEnabledBox(), false);

        assertThat(saved().getName()).isEqualTo("Captain Varro");
        assertThat(saved().getOrder()).isEqualTo(7);
        assertThat(saved().isEnabled()).isFalse();
        // the list and the totals are told
        assertThat(changed).hasValue(3);
    }

    @Test
    void anEmptyNameIsNotSaved() throws Exception {
        LorebookEntryEditor editor = editor();

        typed(editor.getNameField(), " ");

        assertThat(editor.getNameField().isInvalid()).isTrue();
        assertThat(saved().getName()).isEqualTo("Varro");
    }

    @Test
    void theContentIsSavedAndCountedWhenTheEditorSendsIt() throws Exception {
        LorebookEntryEditor editor = editor();
        String before = editor.getTokensSpan().getText();

        typed(editor.getContentEditor(), "A captain of the watch, who keeps the gates of the old city and never sleeps.");

        assertThat(saved().getText(null)).startsWith("A captain of the watch");
        assertThat(editor.getTokensSpan().getText()).isNotEqualTo(before);
        assertThat(changed).hasValue(1);
    }

    @Test
    void aBrokenTemplateIsSavedAndShownInTheFooter() throws Exception {
        LorebookEntryEditor editor = editor();

        typed(editor.getContentEditor(), "A captain {{#if");

        assertThat(saved().getText(null)).isEqualTo("A captain {{#if");
        assertThat(editor.getProblemSpan().getText()).isNotEmpty();
    }

    @Test
    void theValueSetByTheServerIsNotAChangeOfTheUser() {
        LorebookEntryEditor editor = editor();

        editor.getContentEditor().setValue("Set by code.");

        assertThat(changed).hasValue(0);
    }

    @Test
    void theNoteIsShownOnlyWhenAskedFor() throws Exception {
        LorebookEntryEditor editor = editor();
        assertThat(editor.getNoteField().isVisible()).isFalse();

        editor.getShowNoteBox().setValue(true);
        assertThat(editor.getNoteField().isVisible()).isTrue();

        typed(editor.getNoteField(), "Lives.");
        assertThat(saved().getComment()).isEqualTo("Lives.");
    }

    @Test
    void reloadingShowsTheEntryFromTheDatabaseAndKeepsTheNoteShown() throws Exception {
        LorebookEntryEditor editor = editor();
        editor.getShowNoteBox().setValue(true);
        LorebookEntry other = lorebookEntryService.find(entry.getId());
        other.setPayload("Replaced elsewhere.");
        lorebookEntryService.save(other);

        editor.reload(lorebookEntryService.find(entry.getId()));

        assertThat(editor.getContentEditor().getValue()).isEqualTo("Replaced elsewhere.");
        assertThat(editor.getNoteField().isVisible()).isTrue();
        assertThat(editor.getShowNoteBox().getValue()).isTrue();
    }

    private LorebookEntry changeElsewhere(java.util.function.Consumer<LorebookEntry> change) throws Exception {
        LorebookEntry other = lorebookEntryService.find(entry.getId());
        change.accept(other);
        return lorebookEntryService.save(other);
    }

    private static com.vaadin.flow.component.button.Button button(LorebookEntryEditor editor, int index) {
        return (com.vaadin.flow.component.button.Button) editor.getConflictBar().getComponentAt(index);
    }

    @Test
    void aSaveKeepsWhatWasChangedElsewhereInTheOtherFields() throws Exception {
        LorebookEntryEditor editor = editor();
        changeElsewhere(other -> {
            other.setName("Captain Varro");
            other.setFiltering("Varro");
        });

        typed(editor.getContentEditor(), "A captain of the watch.");

        assertThat(saved().getText(null)).isEqualTo("A captain of the watch.");
        assertThat(saved().getName()).isEqualTo("Captain Varro");
        assertThat(saved().getFiltering()).isEqualTo("Varro");
        // the tab shows the entry as it is now, and the object of the tab (shared with the list) is up to date
        assertThat(editor.getNameField().getValue()).isEqualTo("Captain Varro");
        assertThat(entry.getName()).isEqualTo("Captain Varro");
        assertThat(editor.getEntry()).isSameAs(entry);
    }

    @Test
    void aTextChangedElsewhereIsNotOverwrittenUntilTheUserSaysSo() throws Exception {
        LorebookEntryEditor editor = editor();
        changeElsewhere(other -> other.setPayload("Theirs."));

        typed(editor.getContentEditor(), "Mine.");

        assertThat(saved().getText(null)).isEqualTo("Theirs.");
        assertThat(editor.getConflictBar().isVisible()).isTrue();
        assertThat(changed).hasValue(0);

        button(editor, 1).click();

        assertThat(saved().getText(null)).isEqualTo("Mine.");
        assertThat(editor.getConflictBar().isVisible()).isFalse();
        assertThat(editor.getContentEditor().getValue()).isEqualTo("Mine.");
    }

    @Test
    void theSavedTextCanBeLoadedInstead() throws Exception {
        LorebookEntryEditor editor = editor();
        changeElsewhere(other -> other.setComment("Their note."));
        editor.getShowNoteBox().setValue(true);

        typed(editor.getNoteField(), "My note.");
        assertThat(editor.getConflictBar().isVisible()).isTrue();

        button(editor, 2).click();

        assertThat(saved().getComment()).isEqualTo("Their note.");
        assertThat(editor.getNoteField().getValue()).isEqualTo("Their note.");
        assertThat(editor.getConflictBar().isVisible()).isFalse();
    }

    @Test
    void anEntryDeletedElsewhereIsReported() throws Exception {
        LorebookEntryEditor editor = editor();
        AtomicInteger gone = new AtomicInteger();
        editor.setOnGone(gone::incrementAndGet);
        lorebookEntryService.delete(lorebookEntryService.find(entry.getId()), false);

        typed(editor.getNameField(), "Captain Varro");

        assertThat(gone).hasValue(1);
    }

    @Test
    void aReadOnlyEditorSavesNothing() throws Exception {
        LorebookEntryEditor editor = editor();
        editor.setReadOnly(true);

        typed(editor.getContentEditor(), "Changed.");
        typed(editor.getNameField(), "Changed");

        assertThat(saved().getText(null)).isEqualTo("A captain.");
        assertThat(saved().getName()).isEqualTo("Varro");
    }

    @Test
    void aChangeMadeElsewhereIsShownInTheTab() throws Exception {
        LorebookEntryEditor editor = editor();
        changeElsewhere(other -> {
            other.setName("Captain Varro");
            other.setPayload("Theirs.");
        });

        editor.changedElsewhere();

        assertThat(editor.getNameField().getValue()).isEqualTo("Captain Varro");
        assertThat(editor.getContentEditor().getValue()).isEqualTo("Theirs.");
        assertThat(entry.getText(null)).isEqualTo("Theirs.");
        assertThat(changed).hasValue(1);
    }

    @Test
    void theTabsOwnSaveIsNoChange() throws Exception {
        LorebookEntryEditor editor = editor();
        typed(editor.getNameField(), "Captain Varro");
        changed.set(0);

        editor.changedElsewhere();

        assertThat(changed).hasValue(0);
    }

    @Test
    void aTextThatWaitsForTheUserStaysOverChangesElsewhereAndOtherSaves() throws Exception {
        LorebookEntryEditor editor = editor();
        changeElsewhere(other -> other.setPayload("Theirs."));
        typed(editor.getContentEditor(), "Mine.");
        assertThat(editor.getConflictBar().isVisible()).isTrue();

        changeElsewhere(other -> other.setFiltering("Varro"));
        editor.changedElsewhere();
        typed(editor.getNameField(), "Captain Varro");

        // the name is saved, the text waits and is not built over
        assertThat(saved().getName()).isEqualTo("Captain Varro");
        assertThat(saved().getText(null)).isEqualTo("Theirs.");
        assertThat(editor.getConflictBar().isVisible()).isTrue();
        assertThat(editor.getContentEditor().getValue()).isEqualTo("Mine.");

        button(editor, 1).click();

        assertThat(saved().getText(null)).isEqualTo("Mine.");
        assertThat(saved().getFiltering()).isEqualTo("Varro");
        assertThat(saved().getName()).isEqualTo("Captain Varro");
        assertThat(editor.getConflictBar().isVisible()).isFalse();
    }

    @Test
    void aChangeElsewhereUpdatesTheFieldsInPlace() throws Exception {
        LorebookEntryEditor editor = editor();
        var nameField = editor.getNameField();
        var contentEditor = editor.getContentEditor();
        changeElsewhere(other -> {
            other.setName("Captain Varro");
            other.setPayload("Theirs.");
            other.setFiltering("Varro");
        });

        editor.changedElsewhere();

        // the same components show the new values: the tab is not built again
        assertThat(editor.getNameField()).isSameAs(nameField);
        assertThat(editor.getContentEditor()).isSameAs(contentEditor);
        assertThat(nameField.getValue()).isEqualTo("Captain Varro");
        assertThat(contentEditor.getValue()).isEqualTo("Theirs.");
        assertThat(editor.getEntry()).isSameAs(entry);
    }

    @Test
    void theToolbarOfTheContentHasTooltipsInTheLanguageOfThePage() {
        LorebookEntryEditor editor = editor();

        assertThat(editor.getContentEditor().getLabels())
                .containsEntry("bold", "Bold")
                .containsEntry("heading2", "Heading 2")
                .containsEntry("preview", "Preview only")
                .containsKeys("italic", "strikethrough", "hr", "title", "quote", "code", "codeBlock", "table",
                        "unordered-list", "ordered-list", "checked-list", "edit", "live");
    }

    private static List<Button> linkButtons(LorebookEntryEditor editor) {
        return editor.getMentionsBar().getChildren().filter(Button.class::isInstance).map(Button.class::cast).toList();
    }

    @Test
    void theFooterListsTheEntriesThatNameThisOneAndOpensThem() throws Exception {
        LorebookEntry lia = new LorebookEntry();
        lia.setName("Lia");
        lia.setUuid("lia");
        lia.setPayload("She robbed Varro.");
        LorebookEntry odo = new LorebookEntry();
        odo.setName("Odo");
        odo.setUuid("odo");
        odo.setPayload("A priest.");
        List<LorebookEntry> all = new ArrayList<>(List.of(entry, lia, odo));
        List<String> opened = new ArrayList<>();
        LorebookEntryEditor editor = editor();

        // without links there is no list
        assertThat(editor.getMentionsBar().isVisible()).isFalse();

        editor.setLinks(() -> all, (target, newTab) -> opened.add(target.getName() + (newTab ? "+" : "")));
        assertThat(linkButtons(editor)).extracting(Button::getText).containsExactly("Lia");

        odo.setPayload("Odo blesses varro.");
        editor.showMentions();
        assertThat(linkButtons(editor)).extracting(Button::getText).containsExactly("Lia", "Odo");

        linkButtons(editor).getLast().click();
        assertThat(opened).containsExactly("Odo");

        // a Ctrl+click in the content: the name of another entry opens it, its own name nothing
        assertThat(editor.openLinkAt("Varro met Lia", 11, true)).isTrue();
        assertThat(editor.openLinkAt("Varro met Lia", 1, false)).isFalse();
        assertThat(opened).containsExactly("Odo", "Lia+");
    }

    @Test
    void anImageAddedToTheContentIsAResourceOfTheEntry() throws Exception {
        java.awt.image.BufferedImage picture = new java.awt.image.BufferedImage(3, 3, java.awt.image.BufferedImage.TYPE_INT_RGB);
        java.io.ByteArrayOutputStream png = new java.io.ByteArrayOutputStream();
        javax.imageio.ImageIO.write(picture, "png", png);
        LorebookEntryEditor editor = editor();

        String markup = editor.storeImage("portrait.png", png.toByteArray());

        List<com.github.enerccio.marginalia.domain.service.LoreImages.Reference> images =
                com.github.enerccio.marginalia.domain.service.LoreImages.references(markup);
        assertThat(images).singleElement().extracting(com.github.enerccio.marginalia.domain.service.LoreImages.Reference::caption)
                .isEqualTo("portrait");
        com.github.enerccio.llm.commons.domain.model.impl.Resource image = resourceService.findImage(images.getFirst().uuid());
        assertThat(image.getObjectId()).isEqualTo(entry.getId());
        assertThat(image.getClazz()).isEqualTo(LorebookEntry.class.getName());

        editor.setReadOnly(true);
        org.assertj.core.api.Assertions.assertThatThrownBy(() -> editor.storeImage("x.png", png.toByteArray()))
                .isInstanceOf(IllegalStateException.class);
    }
}
