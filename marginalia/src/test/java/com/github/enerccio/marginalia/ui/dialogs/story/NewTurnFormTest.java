package com.github.enerccio.marginalia.ui.dialogs.story;

import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.marginalia.test.MarginaliaTestBase;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The button of the new turn form that lets the model draft the instructions, and putting the draft into them.
 */
class NewTurnFormTest extends MarginaliaTestBase {

    @Autowired
    private Localization loc;

    private static Stream<Component> all(Component root) {
        return Stream.concat(Stream.of(root), root.getChildren().flatMap(NewTurnFormTest::all));
    }

    private Button impersonateButton(VerticalLayout content) {
        String label = loc.getValue(L.LABEL_IMPERSONATE);
        return all(content).filter(Button.class::isInstance).map(Button.class::cast)
                .filter(b -> label.equals(b.getText())).findFirst().orElseThrow();
    }

    private TextArea instructionsField(VerticalLayout content) {
        String label = loc.getValue(M_L.LABEL_INSTRUCTIONS);
        return all(content).filter(TextArea.class::isInstance).map(TextArea.class::cast)
                .filter(t -> label.equals(t.getLabel())).findFirst().orElseThrow();
    }

    @Test
    void theButtonIsThereOnlyWhenSomethingHandlesIt() {
        NewTurnForm form = new NewTurnForm(loc);
        VerticalLayout content = form.createContent(() -> {
        });
        assertThat(impersonateButton(content).isVisible()).isFalse();

        form.setOnImpersonate(() -> {
        });
        assertThat(impersonateButton(content).isVisible()).isTrue();

        form.setOnImpersonate(null);
        assertThat(impersonateButton(content).isVisible()).isFalse();
    }

    @Test
    void aHandlerSetBeforeTheFormIsBuiltShowsTheButton() {
        NewTurnForm form = new NewTurnForm(loc);
        form.setOnImpersonate(() -> {
        });

        assertThat(impersonateButton(form.createContent(() -> {
        })).isVisible()).isTrue();
    }

    @Test
    void clickingTheButtonRunsTheHandler() {
        NewTurnForm form = new NewTurnForm(loc);
        AtomicInteger clicks = new AtomicInteger();
        form.setOnImpersonate(clicks::incrementAndGet);
        VerticalLayout content = form.createContent(() -> {
        });

        impersonateButton(content).click();

        assertThat(clicks.get()).isEqualTo(1);
    }

    @Test
    void theDraftGoesIntoTheInstructionsAsIfTheUserTypedIt() {
        NewTurnForm form = new NewTurnForm(loc);
        AtomicInteger changes = new AtomicInteger();
        form.setOnChange(changes::incrementAndGet);
        VerticalLayout content = form.createContent(() -> {
        });

        form.setInstructions("Alice confronts Bob.");

        assertThat(instructionsField(content).getValue()).isEqualTo("Alice confronts Bob.");
        assertThat(form.toTurnInput().instructions()).isEqualTo("Alice confronts Bob.");
        // typed values are not replaced by the last part when the form opens again
        assertThat(form.storeState().get("edited").getAsBoolean()).isTrue();
        assertThat(changes.get()).isEqualTo(1);
    }

    @Test
    void theDraftWaitsForAFormThatIsNotBuiltYet() {
        NewTurnForm form = new NewTurnForm(loc);

        form.setInstructions("Alice confronts Bob.");

        assertThat(form.toTurnInput().instructions()).isEqualTo("Alice confronts Bob.");
    }

    private <C extends Component> C labelled(VerticalLayout content, Class<C> type, M_L label) {
        return all(content).filter(type::isInstance).map(type::cast)
                .filter(c -> loc.getValue(label).equals(c.getElement().getProperty("label"))).findFirst().orElseThrow();
    }

    @Test
    void theCheckboxOpensTheFieldForThePointOfViewOfThisPart() {
        NewTurnForm form = new NewTurnForm(loc);
        VerticalLayout content = form.createContent(() -> {
        });
        Checkbox override = labelled(content, Checkbox.class, M_L.LABEL_OVERRIDE_POV);
        TextArea pov = labelled(content, TextArea.class, M_L.LABEL_POV_OF_PART);
        assertThat(pov.isVisible()).isFalse();

        override.setValue(true);
        pov.setValue("First person");
        assertThat(pov.isVisible()).isTrue();
        assertThat(form.toTurnInput().narrativePov()).isEqualTo("First person");

        // the text waits while the box is not ticked
        override.setValue(false);
        assertThat(form.toTurnInput().narrativePov()).isEmpty();
        override.setValue(true);
        assertThat(form.toTurnInput().narrativePov()).isEqualTo("First person");

        NewTurnForm restored = new NewTurnForm(loc);
        restored.restoreState(form.storeState());
        assertThat(restored.toTurnInput().narrativePov()).isEqualTo("First person");
        assertThat(labelled(restored.createContent(() -> {
        }), Checkbox.class, M_L.LABEL_OVERRIDE_POV).getValue()).isTrue();
    }

    @Test
    void theNextTurnIsToldTheWayOfTheBookAgain() {
        NewTurnForm form = new NewTurnForm(loc);
        VerticalLayout content = form.createContent(() -> {
        });
        labelled(content, Checkbox.class, M_L.LABEL_OVERRIDE_POV).setValue(true);
        labelled(content, TextArea.class, M_L.LABEL_POV_OF_PART).setValue("First person");
        // the generation reads the turn after it was consumed
        assertThat(form.consume().narrativePov()).isEqualTo("First person");
        assertThat(form.toTurnInput().narrativePov()).isEqualTo("First person");

        ChatMessage written = new ChatMessage();
        written.setPovCharacter("Anya");
        written.setNarrativePov("First person");
        form.syncIfUntouched(written);

        assertThat(form.toTurnInput().povCharacter()).isEqualTo("Anya");
        assertThat(form.toTurnInput().narrativePov()).isEmpty();
        assertThat(labelled(content, Checkbox.class, M_L.LABEL_OVERRIDE_POV).getValue()).isFalse();
    }
}
