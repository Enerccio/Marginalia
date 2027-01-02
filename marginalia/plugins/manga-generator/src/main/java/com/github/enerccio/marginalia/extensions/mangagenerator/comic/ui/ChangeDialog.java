package com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui;

import com.github.enerccio.llm.commons.ui.widgets.DialogFocus;
import com.github.enerccio.llm.commons.ui.widgets.DialogShortcuts;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.textfield.TextArea;

import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/** Asks what is to be changed in a picture. */
class ChangeDialog extends Dialog {

    /** @param send gets the words, never blank */
    ChangeDialog(String help, Consumer<String> send) {
        setHeaderTitle(T.localized(CORRECT));
        setWidth("40em");
        setMaxWidth("96vw");
        TextArea what = new TextArea(T.localized(WHAT_TO_CHANGE));
        what.setWidthFull();
        what.setMinHeight("8em");
        what.setHelperText(T.localized(help));
        Button correct = new Button(T.localized(CORRECT), e -> {
            if (!what.getValue().isBlank()) {
                close();
                send.accept(what.getValue().strip());
            }
        });
        correct.setThemeName("primary");
        add(what);
        getFooter().add(new Button(T.localized(CANCEL), e -> close()), correct);
        DialogFocus.onOpen(this, what);
        DialogShortcuts.submitWith(correct, what);
    }
}
