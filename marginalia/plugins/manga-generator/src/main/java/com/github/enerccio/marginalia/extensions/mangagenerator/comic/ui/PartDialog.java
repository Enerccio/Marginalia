package com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui;

import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.ui.widgets.DialogFocus;
import com.github.enerccio.llm.commons.ui.widgets.DialogShortcuts;
import com.github.enerccio.llm.commons.ui.widgets.ResourceStreamHandler;
import com.github.enerccio.marginalia.extensions.mangagenerator.ui.MangaStyles;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.dom.Element;

import java.util.Base64;
import java.util.List;
import java.util.function.BiConsumer;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/** Marks a part of a picture with a brush and says what is to be there. */
class PartDialog extends Dialog {

    private static final String PNG = "data:image/png;base64,";
    /** The width of the brush in thousandths of the width of the picture. */
    private static final List<Integer> SIZES = List.of(25, 60, 120);

    private final Div view = new Div();
    private final Span nothing = new Span(T.localized(MARK_A_PART_FIRST));

    /** @param send gets the marks as a PNG, white where it was marked and black elsewhere, and the words */
    PartDialog(String picture, String label, BiConsumer<byte[], String> send) {
        setHeaderTitle(T.localized(CORRECT_A_PART));
        setWidth("min(96vw, 60em)");
        Span help = new Span(T.localized(CORRECT_A_PART_HELP));
        help.addClassName(CssStyles.HINT_TEXT);
        Image image = new Image();
        image.setAlt(label);
        image.getElement().setAttribute("src", new ResourceStreamHandler(picture));
        view.addClassName(MangaStyles.PART);
        view.add(image);
        view.getElement().appendChild(new Element("canvas"));
        RadioButtonGroup<Integer> size = new RadioButtonGroup<>(T.localized(BRUSH));
        size.setItems(SIZES);
        size.setItemLabelGenerator(value -> T.localized(switch (SIZES.indexOf(value)) {
            case 0 -> BRUSH_SMALL;
            case 1 -> BRUSH_MEDIUM;
            default -> BRUSH_LARGE;
        }));
        size.setValue(SIZES.get(1));
        size.addValueChangeListener(e -> view.getElement().executeJs(PartCanvas.BRUSH, view.getElement(), e.getValue()));
        Button undo = new Button(T.localized(UNDO_THE_LAST_MARK), e -> view.getElement().executeJs(PartCanvas.UNDO, view.getElement()));
        undo.setThemeName("tertiary small");
        HorizontalLayout tools = new HorizontalLayout(size, undo);
        tools.setAlignItems(FlexComponent.Alignment.CENTER);
        tools.setWrap(true);
        TextArea what = new TextArea(T.localized(WHAT_IS_TO_BE_THERE));
        what.setWidthFull();
        what.setHelperText(T.localized(WHAT_IS_TO_BE_THERE_HELP));
        nothing.addClassName(MangaStyles.MARK);
        nothing.setVisible(false);
        Button correct = new Button(T.localized(CORRECT), e -> {
            if (what.getValue().isBlank()) {
                what.focus();
                return;
            }
            view.getElement().executeJs(PartCanvas.MARKS, view.getElement()).then(String.class, marks -> {
                if (marks == null || !marks.startsWith(PNG)) {
                    nothing.setVisible(true);
                    return;
                }
                close();
                send.accept(Base64.getDecoder().decode(marks.substring(PNG.length())), what.getValue().strip());
            });
        });
        correct.setThemeName("primary");
        VerticalLayout content = new VerticalLayout(help, view, tools, what, nothing);
        content.setPadding(false);
        add(content);
        getFooter().add(new Button(T.localized(CANCEL), e -> close()), correct);
        DialogFocus.onOpen(this, what);
        DialogShortcuts.submitWith(correct, what);
        view.getElement().executeJs(PartCanvas.START, view.getElement(), SIZES.get(1));
    }
}
