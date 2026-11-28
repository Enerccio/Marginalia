package com.github.enerccio.marginalia.ui.dialogs;

import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.test.AgentTestBase;
import com.vaadin.flow.component.UI;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Setting <i>Only in the extended API</i> on many books at once: the list shows the setting of each book, the checked books get
 * the value of the box (on or off), nothing is done without a checked book, and a book an agent works on is left alone.
 */
class MassExtendedApiOnlyDialogTest extends AgentTestBase {

    // UI.setCurrent keeps only a weak reference, see WorkspaceStateTest
    private UI ui;

    @BeforeEach
    void setUp() throws Exception {
        ui = new UI();
        UI.setCurrent(ui);
        loginAgentUser();
    }

    @AfterEach
    void noCurrentUI() {
        UI.setCurrent(null);
        ui = null;
    }

    private Manuscript book(String name, boolean extendedApiOnly) throws Exception {
        Manuscript book = new Manuscript();
        book.setName(name);
        book.setExtendedApiOnly(extendedApiOnly);
        return manuscriptService.save(book);
    }

    private MassExtendedApiOnlyDialog open(Runnable onChange) {
        MassExtendedApiOnlyDialog dialog = new MassExtendedApiOnlyDialog(onChange);
        dialog.create();
        return dialog;
    }

    private static MassExtendedApiOnlyDialog.Row row(MassExtendedApiOnlyDialog dialog, String name) {
        return dialog.getRows().stream().filter(row -> row.name().equals(name)).findFirst().orElseThrow();
    }

    private boolean extendedApiOnly(Manuscript book) throws Exception {
        return manuscriptService.findForUser(book.getUuid()).isExtendedApiOnly();
    }

    @Test
    void theListShowsTheSettingOfEachBook() throws Exception {
        book("Hidden", true);
        book("Listed", false);

        MassExtendedApiOnlyDialog dialog = open(null);

        assertThat(row(dialog, "Hidden").extendedApiOnly()).isTrue();
        assertThat(row(dialog, "Listed").extendedApiOnly()).isFalse();
        assertThat(dialog.getValueBox().getValue()).as("the box starts ticked").isTrue();
    }

    @Test
    void theCheckedBooksGetTheValueOfTheBox() throws Exception {
        Manuscript alpha = book("Alpha", false);
        Manuscript bravo = book("Bravo", false);
        Manuscript charlie = book("Charlie", true);
        AtomicInteger changes = new AtomicInteger();
        MassExtendedApiOnlyDialog dialog = open(changes::incrementAndGet);
        dialog.check(row(dialog, "Alpha"), true);
        dialog.check(row(dialog, "Bravo"), true);

        assertThat(dialog.replace()).isTrue();

        assertThat(extendedApiOnly(alpha)).isTrue();
        assertThat(extendedApiOnly(bravo)).isTrue();
        assertThat(extendedApiOnly(charlie)).isTrue();
        assertThat(changes.get()).isEqualTo(1);

        MassExtendedApiOnlyDialog off = open(null);
        off.getValueBox().setValue(false);
        off.check(row(off, "Bravo"), true);
        off.check(row(off, "Charlie"), true);
        assertThat(off.replace()).isTrue();

        assertThat(extendedApiOnly(alpha)).isTrue();
        assertThat(extendedApiOnly(bravo)).isFalse();
        assertThat(extendedApiOnly(charlie)).isFalse();
    }

    @Test
    void nothingIsDoneWithoutCheckedBooks() throws Exception {
        Manuscript alpha = book("Alpha", false);
        AtomicInteger changes = new AtomicInteger();
        MassExtendedApiOnlyDialog dialog = open(changes::incrementAndGet);

        assertThat(dialog.replace()).isFalse();

        assertThat(extendedApiOnly(alpha)).isFalse();
        assertThat(changes.get()).isZero();
    }

    @Test
    void theBooksAnAgentWorksOnAreListedButCanNotBeChanged() throws Exception {
        Manuscript free = book("Free", false);
        Manuscript locked = book("Locked", false);
        agentRunService.start(agentService.save(newAgent(locked)));
        MassExtendedApiOnlyDialog dialog = open(null);

        assertThat(row(dialog, "Locked").locked()).isTrue();

        dialog.check(row(dialog, "Locked"), true);
        dialog.check(row(dialog, "Free"), true);
        assertThat(dialog.replace()).isTrue();

        assertThat(extendedApiOnly(free)).isTrue();
        assertThat(extendedApiOnly(locked)).isFalse();
    }
}
