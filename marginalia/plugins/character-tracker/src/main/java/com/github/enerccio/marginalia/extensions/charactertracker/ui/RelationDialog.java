package com.github.enerccio.marginalia.extensions.charactertracker.ui;

import com.github.enerccio.llm.commons.ui.widgets.DialogFocus;
import com.github.enerccio.llm.commons.ui.widgets.DialogShortcuts;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterBook;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterRelation;
import com.github.enerccio.marginalia.extensions.charactertracker.model.RelationDirection;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.TextField;
import org.apache.commons.lang3.StringUtils;

import java.util.List;

import static com.github.enerccio.marginalia.extensions.charactertracker.CharacterTrackerLocalization.*;

/**
 * Corrects a relationship: its name, its tagline and which way it goes. What the author corrects is theirs, a reprocess of the story does
 * not take it back.
 */
public class RelationDialog extends Dialog {

    /** Which way it goes, with the names of the two characters. */
    private record Way(String source, String target, RelationDirection direction, String label) {
    }

    public RelationDialog(BookEditor editor, CharacterRelation relation) {
        setHeaderTitle(T.localized(EDIT_RELATIONSHIP));
        setWidth("480px");
        setMaxWidth("95vw");

        CharacterBook book = editor.book();
        String a = relation.getSourceUuid();
        String b = relation.getTargetUuid();
        String nameA = book.get(a).getName();
        String nameB = book.get(b).getName();
        List<Way> ways = List.of(new Way(a, b, RelationDirection.SOURCE_TARGET, nameA + " → " + nameB),
                new Way(b, a, RelationDirection.SOURCE_TARGET, nameB + " → " + nameA),
                new Way(a, b, RelationDirection.UNIDIRECTIONAL, nameA + " ↔ " + nameB));
        Select<Way> direction = new Select<>();
        direction.setLabel(T.localized(DIRECTION));
        direction.setItems(ways);
        direction.setItemLabelGenerator(Way::label);
        direction.setValue(relation.getDirection() == RelationDirection.UNIDIRECTIONAL ? ways.get(2) : ways.getFirst());
        direction.setWidthFull();

        TextField name = new TextField(T.localized(NAME));
        name.setRequiredIndicatorVisible(true);
        name.setValue(StringUtils.defaultString(relation.getName()));
        name.setWidthFull();
        TextField tagline = new TextField(T.localized(TAGLINE));
        tagline.setValue(StringUtils.defaultString(relation.getTagline()));
        tagline.setWidthFull();

        VerticalLayout content = new VerticalLayout(name, tagline, direction);
        content.setPadding(false);
        add(content);

        Button save = new Button(T.localized(SAVE), _ -> {
            if (StringUtils.isBlank(name.getValue())) {
                name.setInvalid(true);
                name.setErrorMessage(T.localized(THE_NAME_IS_REQUIRED));
                return;
            }
            Way way = direction.getValue();
            boolean saved = editor.edit(now -> {
                CharacterRelation stored = now.relation(relation.getUuid());
                if (stored != null) {
                    stored.setName(name.getValue().strip());
                    stored.setTagline(tagline.getValue().strip());
                    stored.setSourceUuid(way.source());
                    stored.setTargetUuid(way.target());
                    stored.setDirection(way.direction());
                    stored.edited();
                }
            });
            if (saved) {
                close();
            }
        });
        save.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        getFooter().add(new Button(T.localized(CANCEL), _ -> close()), save);
        DialogFocus.onOpen(this, name);
        DialogShortcuts.submitWith(save, name, tagline);
    }
}
