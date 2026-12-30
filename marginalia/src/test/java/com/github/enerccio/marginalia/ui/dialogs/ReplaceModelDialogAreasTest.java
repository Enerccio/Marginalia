package com.github.enerccio.marginalia.ui.dialogs;

import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.ui.dialogs.ReplaceModelDialog;
import com.github.enerccio.marginalia.test.AgentTestBase;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.Span;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;

/** The dialog that replaces a model, with the areas of the application. */
class ReplaceModelDialogAreasTest extends AgentTestBase {

    // UI.setCurrent keeps only a weak reference, see WorkspaceStateTest
    private UI ui;
    private AI from;
    private AI to;
    private Manuscript book;

    @BeforeEach
    void setUp() throws Exception {
        ui = new UI();
        UI.setCurrent(ui);
        loginAgentUser();
        from = createAI();
        to = createAI();
        book = manuscript();
        book.setAi(from);
        book = manuscriptService.save(book);
    }

    @AfterEach
    void noCurrentUI() {
        UI.setCurrent(null);
        ui = null;
    }

    @SuppressWarnings("unchecked")
    private static <T> T part(ReplaceModelDialog dialog, String field) {
        return (T) ReflectionTestUtils.getField(dialog, field);
    }

    @Test
    void theModelIsReplacedInTheCheckedAreas() throws Exception {
        AtomicInteger changes = new AtomicInteger();
        ReplaceModelDialog dialog = new ReplaceModelDialog(changes::incrementAndGet);
        dialog.create();
        ComboBox<AI> fromCombo = part(dialog, "fromCombo");
        ComboBox<AI> toCombo = part(dialog, "toCombo");
        Map<String, Checkbox> boxes = part(dialog, "scopeBoxes");
        Button replace = part(dialog, "replaceButton");
        assertThat(boxes.keySet()).containsExactly("books", "agents", "extensions");
        assertThat(replace.isEnabled()).as("nothing chosen").isFalse();

        fromCombo.setValue(from);
        assertThat(toCombo.getListDataView().getItems()).extracting(AI::getId).contains(to.getId()).doesNotContain(from.getId());
        toCombo.setValue(to);
        assertThat(replace.isEnabled()).isTrue();
        boxes.values().forEach(box -> box.setValue(false));
        assertThat(replace.isEnabled()).as("no area").isFalse();

        boxes.get("agents").setValue(true);
        replace.click();
        assertThat(manuscriptService.find(book).getAi().getId()).as("not in the books").isEqualTo(from.getId());
        assertThat(changes.get()).isZero();

        boxes.get("books").setValue(true);
        replace.click();
        assertThat(manuscriptService.find(book).getAi().getId()).isEqualTo(to.getId());
        assertThat(changes.get()).isEqualTo(1);
    }

    @Test
    void aModelInUseSaysWhoUsesItAndCantBeReplaced() throws Exception {
        var agent = newAgent(book);
        agent.getModelProfiles().getFirst().setAiUuid(from.getUuid());
        agent = agentService.save(agent);
        agentRunService.start(agent);
        ReplaceModelDialog dialog = new ReplaceModelDialog(null);
        dialog.create();
        ComboBox<AI> fromCombo = part(dialog, "fromCombo");
        ComboBox<AI> toCombo = part(dialog, "toCombo");
        Component inUse = part(dialog, "inUse");
        Button replace = part(dialog, "replaceButton");

        fromCombo.setValue(from);
        toCombo.setValue(to);
        assertThat(inUse.isVisible()).isTrue();
        assertThat(((Span) inUse).getText()).contains(agent.getName());
        assertThat(replace.isEnabled()).isFalse();

        fromCombo.setValue(to);
        assertThat(inUse.isVisible()).as("another model").isFalse();
    }
}
