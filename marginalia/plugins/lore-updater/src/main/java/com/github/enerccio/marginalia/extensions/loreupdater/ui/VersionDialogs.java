package com.github.enerccio.marginalia.extensions.loreupdater.ui;

import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.ui.widgets.DialogFocus;
import com.github.enerccio.llm.commons.ui.widgets.DialogShortcuts;
import com.github.enerccio.llm.commons.ui.widgets.WordDiffView;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.textfield.TextArea;

import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.loreupdater.LoreUpdaterLocalization.*;

/** The dialogs of a version: its text, the difference of two texts, an edit. */
final class VersionDialogs {

    private VersionDialogs() {
    }

    static void show(String title, String text) {
        Div body = new Div();
        body.addClassNames(CssStyles.PRE_WRAP, CssStyles.WRAP_ANYWHERE);
        body.setText(text == null ? "" : text);
        open(title, body);
    }

    /** What turns {@code before} into {@code after}, word by word. */
    static void diff(String title, String before, String after) {
        WordDiffView diff = new WordDiffView(T.localized(THE_TEXTS_ARE_THE_SAME));
        diff.show(before == null ? "" : before, after == null ? "" : after);
        open(title, diff);
    }

    static void edit(String title, String text, Consumer<String> onSave) {
        Dialog dialog = new Dialog();
        dialog.setHeaderTitle(title);
        dialog.setWidth("800px");
        TextArea field = new TextArea();
        field.setWidthFull();
        field.setMinHeight("300px");
        field.setValue(text == null ? "" : text);
        dialog.add(field);
        Button save = new Button(T.localized(SAVE), _ -> {
            dialog.close();
            onSave.accept(field.getValue());
        });
        save.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        Button cancel = new Button(T.localized(CANCEL), _ -> dialog.close());
        dialog.getFooter().add(cancel, save);
        DialogFocus.onOpen(dialog, field);
        DialogShortcuts.submitWith(save, field);
        dialog.open();
    }

    private static void open(String title, com.vaadin.flow.component.Component body) {
        Dialog dialog = new Dialog(body);
        dialog.setHeaderTitle(title);
        dialog.setWidth("800px");
        Button close = new Button(T.localized(CLOSE), _ -> dialog.close());
        dialog.getFooter().add(close);
        dialog.open();
    }
}
