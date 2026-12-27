package com.github.enerccio.marginalia.extensions.storyboard.ui;

import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.ui.widgets.DialogFocus;
import com.github.enerccio.llm.commons.ui.widgets.DialogShortcuts;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;

import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.storyboard.StoryboardLocalization.*;

/** Asks what the model should do with a clip. */
class InstructionDialog extends Dialog {

    InstructionDialog(String title, String hint, boolean required, Consumer<String> onSend) {
        setHeaderTitle(title);
        setWidth("min(40em, 95vw)");
        Span note = new Span(hint);
        note.addClassName(CssStyles.HINT_TEXT);
        TextArea instruction = new TextArea(T.localized(required ? INSTRUCTION : INSTRUCTION_OPTIONAL));
        instruction.setWidthFull();
        instruction.setMinHeight("7em");
        VerticalLayout content = new VerticalLayout(note, instruction);
        content.setPadding(false);
        add(content);
        Button send = new Button(T.localized(SEND), e -> {
            if (required && instruction.getValue().isBlank()) {
                Notification.warning(T.localized(WRITE_AN_INSTRUCTION));
                return;
            }
            close();
            onSend.accept(instruction.getValue());
        });
        send.setThemeName("primary");
        getFooter().add(new Button(T.localized(CANCEL), e -> close()), send);
        DialogFocus.onOpen(this, instruction);
        DialogShortcuts.submitWith(send, instruction);
    }
}
