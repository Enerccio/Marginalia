package com.github.enerccio.marginalia.extensions.formsofaddress.ui;

import com.github.enerccio.llm.commons.ui.widgets.DialogFocus;
import com.github.enerccio.llm.commons.ui.widgets.DialogShortcuts;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.textfield.TextField;

import java.util.function.Predicate;

import static com.github.enerccio.marginalia.extensions.formsofaddress.FormsOfAddressLocalization.*;

/**
 * The name of a character, a new one or one of the matrix, which can be deleted here too.
 */
class PersonDialog extends Dialog {

    /**
     * @param name     the name now, empty for a new character
     * @param onSave   stores the name; false when another character has it, the dialog then stays open
     * @param onDelete deletes the character, {@code null} for a new one
     */
    PersonDialog(String name, Predicate<String> onSave, Runnable onDelete) {
        setHeaderTitle(T.localized(onDelete == null ? ADD_CHARACTER : RENAME_OR_DELETE));

        TextField field = new TextField(T.localized(NAME));
        field.setWidthFull();
        field.setValue(name);
        add(field);

        Button save = new Button(T.localized(SAVE), _ -> {
            if (field.getValue().isBlank() || onSave.test(field.getValue())) {
                close();
            } else {
                field.setErrorMessage(T.localized(THERE_IS_ALREADY_A_CHARACTER));
                field.setInvalid(true);
            }
        });
        save.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        if (onDelete != null) {
            Button delete = new Button(T.localized(DELETE), _ -> {
                close();
                onDelete.run();
            });
            delete.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_TERTIARY);
            getFooter().add(delete);
        }
        getFooter().add(new Button(T.localized(CANCEL), _ -> close()), save);

        DialogFocus.onOpen(this, field);
        DialogShortcuts.submitWith(save, field);
    }
}
