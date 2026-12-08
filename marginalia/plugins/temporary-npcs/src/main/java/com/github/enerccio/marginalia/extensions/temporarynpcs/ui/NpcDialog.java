package com.github.enerccio.marginalia.extensions.temporarynpcs.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.ui.widgets.DialogFocus;
import com.github.enerccio.llm.commons.ui.widgets.DialogShortcuts;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.extensions.temporarynpcs.model.Target;
import com.github.enerccio.marginalia.extensions.temporarynpcs.model.TemporaryNpc;
import com.github.enerccio.marginalia.extensions.temporarynpcs.service.LoreGeneratorBridge;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import org.apache.commons.lang3.StringUtils;

import java.util.function.BiConsumer;

import static com.github.enerccio.marginalia.extensions.temporarynpcs.TemporaryNpcsLocalization.*;

/**
 * Adds or edits one temporary NPC: where it is kept, its name and its text. When the Lore Generator is loaded, its window can write
 * the text: *Use the text* there puts the result into the text field of this dialog.
 */
class NpcDialog extends Dialog {

    private final TextField name = new TextField(T.localized(NAME));
    private final TextArea text = new TextArea(T.localized(TEXT));

    /**
     * @param onSave gets the level chosen and the NPC with the fields written in
     */
    NpcDialog(TemporaryNpcsView view, Manuscript book, TemporaryNpc npc, Target target, boolean isNew, LoreGeneratorBridge loreGenerator,
              BiConsumer<Target, TemporaryNpc> onSave) {
        setHeaderTitle(T.localized(isNew ? NEW_TEMPORARY_NPC : EDIT_TEMPORARY_NPC));
        setWidth("640px");
        setMaxWidth("95vw");

        Select<Target> level = new Select<>();
        level.setLabel(T.localized(KEPT_FOR));
        level.setItems(view.targets());
        level.setItemLabelGenerator(item -> TemporaryNpcsView.levelLabel(item, view.folderName(item)));
        level.setValue(target);
        level.setWidthFull();

        name.setValue(StringUtils.defaultString(npc.getName()));
        name.setWidthFull();
        text.setValue(StringUtils.defaultString(npc.getText()));
        text.setWidthFull();
        text.setMinHeight("10em");
        text.setHelperText(T.localized(WHAT_THE_MODEL_READS_ABOUT_THEM));

        VerticalLayout layout = new VerticalLayout(level, name, text);
        layout.setPadding(false);
        layout.getThemeList().add("spacing-xs");
        if (loreGenerator.isAvailable()) {
            Button generate = new Button(T.localized(WRITE_WITH_THE_LORE_GENERATOR), Solid.WAND_MAGIC_SPARKLES.create(),
                    _ -> openLoreGenerator(loreGenerator, book));
            generate.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
            layout.add(generate);
        }
        add(layout);
        DialogFocus.onOpen(this, name);

        Button save = new Button(T.localized(SAVE), _ -> {
            if (StringUtils.isBlank(name.getValue())) {
                name.setInvalid(true);
                name.setErrorMessage(T.localized(THE_NPC_NEEDS_A_NAME));
                return;
            }
            npc.setName(name.getValue().strip());
            npc.setText(StringUtils.strip(text.getValue()));
            close();
            onSave.accept(level.getValue() == null ? target : level.getValue(), npc);
        });
        save.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        getFooter().add(new Button(T.localized(CANCEL), _ -> close()), save);
        DialogShortcuts.submitWith(save, name, text);
    }

    /** The window of the Lore Generator for this NPC; the text it hands back replaces the text of the field. */
    private void openLoreGenerator(LoreGeneratorBridge loreGenerator, Manuscript book) {
        try {
            if (!loreGenerator.open(book, name.getValue(), text.getValue(), generated -> text.setValue(StringUtils.strip(generated)))) {
                Notification.warning(T.localized(THE_BOOK_HAS_NO_LOREBOOK));
            }
        } catch (Exception e) {
            Notification.error(String.format(T.localized(THE_LORE_GENERATOR_CAN_NOT_BE_OPENED), e.getMessage()));
        }
    }
}
