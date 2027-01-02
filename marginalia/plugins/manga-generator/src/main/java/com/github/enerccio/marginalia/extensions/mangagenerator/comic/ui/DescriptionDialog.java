package com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui;

import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.ui.widgets.DialogFocus;
import com.github.enerccio.llm.commons.ui.widgets.DialogShortcuts;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ComicAnswers;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;

import java.util.function.BiConsumer;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/** What the model saw in the reference picture, for the author to change before it is used. */
class DescriptionDialog extends Dialog {

    /** @param save gets the look and the clothes, blank for what stays as it is */
    DescriptionDialog(ComicAnswers.Described described, BiConsumer<String, String> save) {
        setHeaderTitle(T.localized(DESCRIPTION_FROM_THE_PICTURE));
        setWidth("48em");
        setMaxWidth("96vw");
        Span help = new Span(T.localized(DESCRIPTION_FROM_THE_PICTURE_HELP));
        help.addClassName(CssStyles.HINT_TEXT);
        TextArea look = area(LOOK, described.look());
        look.setHelperText(T.localized(LOOK_COUNTS_FOR_ALL_OUTFITS));
        TextArea clothes = area(CLOTHES, described.clothes());
        VerticalLayout content = new VerticalLayout(help, look, clothes);
        content.setPadding(false);
        if (described.chosen() != null && !described.chosen().isBlank()) {
            content.add(new Span(T.localized(NOT_IN_THE_PICTURE).formatted(described.chosen().strip())));
        }
        add(content);
        Button use = new Button(T.localized(SAVE), e -> {
            close();
            save.accept(look.getValue().strip(), clothes.getValue().strip());
        });
        use.setThemeName("primary");
        getFooter().add(new Button(T.localized(CANCEL), e -> close()), use);
        DialogFocus.onOpen(this, look);
        DialogShortcuts.submitWith(use, look, clothes);
    }

    private static TextArea area(String label, String text) {
        TextArea area = new TextArea(T.localized(label));
        area.setWidthFull();
        area.setValue(text == null ? "" : text.strip());
        return area;
    }
}
