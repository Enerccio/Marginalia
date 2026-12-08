package com.github.enerccio.marginalia.extensions.loregenerator.ui;

import com.github.enerccio.llm.commons.ui.widgets.DialogShortcuts;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.textfield.TextField;
import org.apache.commons.lang3.StringUtils;

import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.loregenerator.LoreGeneratorLocalization.*;

/** Asks for the name of a prompt: to save it as, for a new one, for a rename. */
public class SavePromptAsDialog extends Dialog {

    /** @param onName gets the name, not empty, after the dialog closed */
    public SavePromptAsDialog(Consumer<String> onName) {
        this(T.localized(SAVE_PROMPT_AS), "", onName);
    }

    /**
     * @param title   the header of the dialog
     * @param initial the name the field starts with
     * @param onName  gets the name, not empty, after the dialog closed
     */
    public SavePromptAsDialog(String title, String initial, Consumer<String> onName) {
        setHeaderTitle(title);
        TextField name = new TextField(T.localized(NAME));
        name.setWidthFull();
        name.setValue(StringUtils.defaultString(initial));
        add(name);
        Button save = new Button(T.localized(SAVE), e -> {
            String newName = StringUtils.trimToNull(name.getValue());
            if (newName == null) {
                name.setInvalid(true);
                name.setErrorMessage(T.localized(NAME_CANT_BE_EMPTY));
                return;
            }
            close();
            onName.accept(newName);
        });
        save.setThemeName("primary");
        getFooter().add(new Button(T.localized(CANCEL), e -> close()), save);
        DialogShortcuts.submitWith(save, name);
        addOpenedChangeListener(e -> {
            if (e.isOpened()) {
                name.focus();
            }
        });
    }
}
