package com.github.enerccio.marginalia.extensions.formsofaddress.ui;

import com.github.enerccio.marginalia.extensions.formsofaddress.model.AddressData;
import com.github.enerccio.marginalia.extensions.formsofaddress.model.AddressData.Person;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.dom.Element;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.formsofaddress.FormsOfAddressLocalization.*;

/**
 * The matrix: a row for every speaker, a column for every character spoken to, a field where they meet. Plain inputs, as a
 * large cast has hundreds of them.
 */
class AddressMatrix extends Div {

    /** Saves what was typed into a field. */
    interface FormChange {
        void changed(String speaker, String addressed, String form);
    }

    private final FormChange onChange;
    private final Consumer<Person> onName;

    /** The characters shown, to see whether the matrix has to be built again. */
    private List<Person> shown;
    /** The suggestions of every column, by the id of the character spoken to. */
    private final Map<String, Element> suggestions = new HashMap<>();

    AddressMatrix(FormChange onChange, Consumer<Person> onName) {
        this.onChange = onChange;
        this.onName = onName;
        addClassName(AddressStyles.MATRIX);
    }

    /** Shows the forms; the fields are built only when the characters changed, so the cursor stays where it is. */
    void show(AddressData data, boolean rebuild) {
        if (rebuild || !data.getPeople().equals(shown)) {
            shown = List.copyOf(data.getPeople());
            build(data);
        }
        suggestions.forEach((id, list) -> {
            list.removeAllChildren();
            for (String suggestion : data.suggestions(id)) {
                list.appendChild(new Element("option").setAttribute("value", suggestion));
            }
        });
    }

    private void build(AddressData data) {
        removeAll();
        suggestions.clear();
        setVisible(!shown.isEmpty());
        if (shown.isEmpty()) {
            return;
        }

        NativeTableHeaderCell corner = new NativeTableHeaderCell(T.localized(SPEAKS_ADDRESSED));
        corner.addClassName(AddressStyles.CORNER);
        NativeTableRow head = new NativeTableRow(corner);
        Map<String, String> listIds = new HashMap<>();
        for (Person addressed : shown) {
            head.add(new NativeTableHeaderCell(nameButton(addressed)));
            String listId = "forms-of-address-" + UUID.randomUUID();
            Element list = new Element("datalist").setAttribute("id", listId);
            getElement().appendChild(list);
            listIds.put(addressed.id(), listId);
            suggestions.put(addressed.id(), list);
        }

        NativeTableBody body = new NativeTableBody();
        for (Person speaker : shown) {
            NativeTableRow row = new NativeTableRow(new NativeTableHeaderCell(nameButton(speaker)));
            for (Person addressed : shown) {
                NativeTableCell cell = new NativeTableCell();
                if (speaker.equals(addressed)) {
                    cell.addClassName(AddressStyles.SELF);
                } else {
                    cell.add(field(speaker, addressed, data.getForm(speaker.id(), addressed.id()), listIds.get(addressed.id())));
                }
                row.add(cell);
            }
            body.add(row);
        }
        NativeTable table = new NativeTable();
        table.add(new NativeTableHeader(head), body);
        add(table);
    }

    private Input field(Person speaker, Person addressed, String form, String listId) {
        Input field = new Input();
        field.addClassName(AddressStyles.INPUT);
        field.setValue(form);
        String label = T.localized(HOW_ADDRESSES).formatted(speaker.name(), addressed.name());
        field.getElement().setAttribute("aria-label", label).setAttribute("title", label)
                .setAttribute("list", listId).setAttribute("autocomplete", "off");
        field.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                onChange.changed(speaker.id(), addressed.id(), e.getValue());
            }
        });
        return field;
    }

    private Button nameButton(Person person) {
        Button button = new Button(person.name(), _ -> onName.accept(person));
        button.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
        button.addClassName(AddressStyles.NAME);
        button.setTooltipText(T.localized(RENAME_OR_DELETE));
        return button;
    }
}
