package com.github.enerccio.marginalia.extensions.promptinspector;

import com.github.enerccio.llm.commons.ui.dialogs.PromptDescriptor;
import com.github.enerccio.llm.commons.ui.dialogs.PromptViewerDialog;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;

import java.util.List;

import static com.github.enerccio.marginalia.extensions.promptinspector.PromptInspectorLocalization.*;

/**
 * The prompt of a generation, read only and scrollable, in the platform's {@link PromptViewerDialog} (one item, one section: the
 * text alone), with the choice to send it or to stop the generation. It does not close on Esc or a click outside: the
 * generation waits for the answer. If it goes away without one (the page was closed), that is a refusal.
 */
class PromptInspectorDialog extends PromptViewerDialog<String> implements GenerationQuestion.View {

    PromptInspectorDialog(String prompt, Runnable send, Runnable cancel) {
        super(PromptDescriptor.<String>titled(T.localized(SEND_THIS_PROMPT_TO_THE_MODEL))
                .section(T.localized(SEND_THIS_PROMPT_TO_THE_MODEL), text -> text), () -> List.of(prompt));
        setCloseOnEsc(false);
        setCloseOnOutsideClick(false);
        setModal(true);

        // the answer first, then close: closing detaches the dialog, and a dialog that goes away unanswered counts as a refusal
        Button sendButton = new Button(T.localized(SEND), event -> {
            send.run();
            close();
        });
        sendButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        Button cancelButton = new Button(T.localized(CANCEL), event -> {
            cancel.run();
            close();
        });
        getFooter().add(cancelButton, sendButton);
    }

    @Override
    public void whenDetached(Runnable action) {
        addDetachListener(event -> action.run());
    }
}
