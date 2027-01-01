package com.github.enerccio.marginalia.extensions.formsofaddress.ui;

import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.extensions.formsofaddress.model.AddressData;
import com.github.enerccio.marginalia.extensions.formsofaddress.model.AddressData.Person;
import com.github.enerccio.marginalia.extensions.formsofaddress.model.AddressText;
import com.github.enerccio.marginalia.extensions.formsofaddress.service.AddressService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.IntegerField;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.List;
import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.formsofaddress.FormsOfAddressLocalization.*;

/**
 * The Forms of Address tab of the story sidebar: where the forms go in the prompt, the characters and the matrix. Every
 * change is saved to the book right away, the next generation uses it.
 */
@Configurable(preConstruction = true)
public class AddressView extends VerticalLayout {

    @Autowired
    private Localization loc;

    private final Manuscript manuscript;
    private final AddressService service;
    private AddressData data;

    private final Span tokens = new Span();
    private final Span explanation = new Span();
    private final AddressMatrix matrix = new AddressMatrix(
            (speaker, addressed, form) -> edit(d -> d.setForm(speaker, addressed, form)), this::openPerson);

    public AddressView(Manuscript manuscript, AddressService service) {
        this.manuscript = manuscript;
        this.service = service;
        this.data = loadData();

        setSizeFull();
        tokens.addClassName(AddressStyles.HINT);
        explanation.addClassName(AddressStyles.HINT);
        Div buttons = new Div(new Button(T.localized(IMPORT_CHARACTERS), _ -> openImport()),
                new Button(T.localized(ADD_CHARACTER), _ -> openNewPerson()));
        buttons.addClassName(AddressStyles.CONTROLS);
        add(createPromptControls(), tokens, buttons, explanation, matrix);
        refresh(true);
    }

    private AddressData loadData() {
        try {
            return service.load(manuscript);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            return service.read(manuscript);
        }
    }

    private Div createPromptControls() {
        Checkbox enabled = new Checkbox(T.localized(INSERT_INTO_PROMPT), data.isEnabled());
        enabled.addValueChangeListener(e -> edit(d -> d.setEnabled(e.getValue())));

        IntegerField depth = new IntegerField(T.localized(INSERTION_DEPTH));
        depth.setTooltipText(T.localized(MESSAGES_AFTER_THE_FORMS));
        depth.setMin(0);
        depth.setStepButtonsVisible(true);
        depth.setValue(data.getDepth());
        depth.addValueChangeListener(e -> {
            if (e.getValue() != null && e.getValue() >= 0) {
                edit(d -> d.setDepth(e.getValue()));
            }
        });

        Select<LLMRole> role = new Select<>();
        role.setLabel(T.localized(ROLE));
        // text the model reads, not the result of a function call
        role.setItems(LLMRole.SYSTEM, LLMRole.ASSISTANT, LLMRole.USER);
        role.setItemLabelGenerator(r -> T.localized(switch (r) {
            case SYSTEM -> SYSTEM;
            case ASSISTANT -> ASSISTANT;
            default -> USER;
        }));
        role.setValue(data.getRole());
        role.addValueChangeListener(e -> {
            if (e.getValue() != null) {
                edit(d -> d.setRole(e.getValue()));
            }
        });

        Div controls = new Div(enabled, depth, role);
        controls.addClassName(AddressStyles.CONTROLS);
        return controls;
    }

    private void edit(Consumer<AddressData> change) {
        try {
            data = service.edit(manuscript, change);
            refresh(false);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            // nothing was saved (an agent works on the book): show what is stored
            data = loadData();
            refresh(true);
        }
    }

    private void refresh(boolean rebuild) {
        explanation.setText(T.localized(data.getPeople().isEmpty() ? IMPORT_OR_ADD_CHARACTERS : EACH_ROW_SPEAKS));
        matrix.show(data, rebuild);
        showTokens();
    }

    /** The approximate size of the text: it is taken from the context of every generation. */
    private void showTokens() {
        String text = AddressText.build(data);
        String hint = T.localized(NOTHING_IS_INSERTED_UNTIL);
        if (!text.isEmpty()) {
            try {
                hint = T.localized(data.isEnabled() ? TOKENS_TAKEN_FROM_THE_ROOM : TOKENS_NOT_INSERTED)
                        .formatted(service.estimateTokens(manuscript, text));
            } catch (Exception ignored) {
                // no estimate (the model of the book is gone), the forms still work
                hint = "";
            }
        }
        tokens.setText(hint);
    }

    private void openImport() {
        try {
            new ImportDialog(service.candidates(manuscript), this::addAll).open();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    private void addAll(List<String> names) {
        edit(d -> names.forEach(d::add));
    }

    private void openNewPerson() {
        new PersonDialog("", name -> {
            boolean[] added = new boolean[1];
            edit(d -> added[0] = d.add(name));
            return added[0];
        }, null).open();
    }

    private void openPerson(Person person) {
        new PersonDialog(person.name(), name -> {
            boolean[] renamed = new boolean[1];
            edit(d -> renamed[0] = d.rename(person.id(), name));
            return renamed[0];
        }, () -> ConfirmDialog.show(T.localized(DELETE_THE_CHARACTER).formatted(person.name()),
                () -> edit(d -> d.remove(person.id())))).open();
    }
}
