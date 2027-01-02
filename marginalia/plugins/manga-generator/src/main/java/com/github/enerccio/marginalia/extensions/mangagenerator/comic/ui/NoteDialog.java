package com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui;

import com.github.enerccio.llm.commons.ui.widgets.DialogFocus;
import com.github.enerccio.llm.commons.ui.widgets.DialogShortcuts;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.textfield.TextArea;

import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/** Asks for the note the work on a picture goes on with. */
class NoteDialog extends Dialog {

    /** @param go gets the note, blank for none */
    NoteDialog(String note, Consumer<String> go) {
        setHeaderTitle(T.localized(REFINE));
        setWidth("40em");
        setMaxWidth("96vw");
        TextArea text = new TextArea(T.localized(NOTE_FOR_THE_MODELS));
        text.setWidthFull();
        text.setMinHeight("8em");
        text.setHelperText(T.localized(NOTE_FOR_THE_MODELS_HELP));
        text.setValue(note);
        Button resume = new Button(T.localized(CONTINUE), e -> {
            close();
            go.accept(text.getValue().strip());
        });
        resume.setThemeName("primary");
        add(text);
        getFooter().add(new Button(T.localized(CANCEL), e -> close()), resume);
        DialogFocus.onOpen(this, text);
        DialogShortcuts.submitWith(resume, text);
    }
}
