package com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.domain.service.ResourceService;
import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.*;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ComicPrompts;
import com.github.enerccio.marginalia.extensions.mangagenerator.ui.MangaStyles;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.server.streams.UploadHandler;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.upload.Upload;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/** The characters of the book with their sheets, its places, and the style of its pictures. */
class CastPane extends VerticalLayout {

    private final ComicDialog window;
    private final VerticalLayout characters = list();
    private final VerticalLayout places = list();
    private final TextArea style = new TextArea(T.localized(STYLE_OF_THE_BOOK));
    private final Checkbox rightToLeft = new Checkbox(T.localized(RIGHT_TO_LEFT));
    private final Button find;
    private final Button sheets;
    private final List<Button> drawButtons = new ArrayList<>();
    private final Map<String, Image> pictures = new HashMap<>();
    private String shown;

    CastPane(ComicDialog window) {
        this.window = window;
        setSizeFull();
        addClassName(MangaStyles.PANE);
        find = new Button(T.localized(FIND_CHARACTERS), Solid.WAND_MAGIC_SPARKLES.create(), e -> window.start((runner, stopped) ->
                window.service().addCharacters(window.book(), window.manga(), stopped::get), false));
        find.setTooltipText(T.localized(FIND_CHARACTERS_HELP));
        sheets = new Button(T.localized(DRAW_MISSING_SHEETS), Solid.PAINTBRUSH.create(), e -> drawSheets(window.data().characters.stream()
                .filter(character -> character.sheet == null).toList()));
        Button add = new Button(T.localized(ADD_A_CHARACTER), Solid.PLUS.create(), e -> {
            window.change(data -> data.characters.add(new ComicCharacter()));
            refresh();
        });
        HorizontalLayout buttons = new HorizontalLayout(add, find, sheets);
        buttons.setWrap(true);
        Span help = new Span(T.localized(CHARACTERS_HELP));
        help.addClassName(CssStyles.HINT_TEXT);
        Span placesHelp = new Span(T.localized(PLACES_HELP));
        placesHelp.addClassName(CssStyles.HINT_TEXT);
        Button addPlace = new Button(T.localized(ADD_A_PLACE), Solid.PLUS.create(), e -> {
            window.change(data -> data.places.add(new ComicPlace()));
            refresh();
        });
        style.setWidthFull();
        style.setHelperText(T.localized(STYLE_OF_THE_BOOK_HELP));
        style.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                window.change(data -> data.style = e.getValue().isBlank() ? null : e.getValue().strip());
            }
        });
        rightToLeft.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                window.change(data -> data.rightToLeft = e.getValue());
                window.refresh();
            }
        });
        add(new H4(T.localized(CHARACTERS)), help, buttons, characters, new H4(T.localized(PLACES)), placesHelp, places, addPlace, style, rightToLeft);
    }

    private static VerticalLayout list() {
        VerticalLayout list = new VerticalLayout();
        list.setPadding(false);
        list.setWidthFull();
        return list;
    }

    void refresh() {
        ComicData data = window.data();
        String now = data.characters.stream().map(character -> character.id).toList() + "/" + data.places.size();
        if (!now.equals(shown)) {
            shown = now;
            drawButtons.clear();
            pictures.clear();
            characters.removeAll();
            data.characters.forEach(character -> characters.add(card(character)));
            places.removeAll();
            for (int i = 0; i < data.places.size(); i++) {
                places.add(row(data.places.get(i), i));
            }
        }
        data.characters.forEach(character -> ComicDialog.show(pictures.get(character.id), character.sheet));
        String own = data.style == null ? "" : data.style;
        if (!own.equals(style.getValue())) {
            style.setValue(own);
        }
        String general = window.service().settings().style;
        style.setPlaceholder(general == null ? ComicPrompts.STYLE : general);
        rightToLeft.setValue(data.rightToLeft);
    }

    void setBusy(boolean busy) {
        find.setEnabled(!busy);
        sheets.setEnabled(!busy);
        drawButtons.forEach(button -> button.setEnabled(!busy));
    }

    private HorizontalLayout card(ComicCharacter character) {
        String id = character.id;
        Image picture = ComicDialog.picture(character.sheet, T.localized(CHARACTER_SHEET));
        pictures.put(id, picture);
        Button draw = new Button(T.localized(DRAW_THE_SHEET), Solid.PAINTBRUSH.create(), e -> drawSheets(window.data().characters.stream()
                .filter(each -> each.id.equals(id)).toList()));
        draw.setThemeName("small");
        drawButtons.add(draw);
        Upload upload = new Upload(UploadHandler.inMemory((metadata, bytes) -> {
            try {
                String uuid = window.store().store(bytes);
                edit(id, each -> each.sheet = uuid);
                window.refresh();
            } catch (Exception e) {
                window.failed(e);
            }
        }));
        upload.setAcceptedMimeTypes("image/png", "image/jpeg", "image/webp");
        upload.setMaxFileSize(ResourceService.MAX_IMAGE_BYTES);
        upload.setDropAllowed(false);
        Button choose = new Button(T.localized(UPLOAD_A_SHEET), Solid.UPLOAD.create());
        choose.setThemeName("tertiary small");
        upload.setUploadButton(choose);
        upload.addAllFinishedListener(e -> upload.clearFileList());
        VerticalLayout left = new VerticalLayout(picture, new HorizontalLayout(draw, upload));
        left.setPadding(false);
        left.setWidth("20em");

        TextField name = new TextField(T.localized(NAME_IN_THE_SCRIPT));
        name.setValue(character.name);
        name.addValueChangeListener(e -> edit(id, each -> each.name = e.getValue().strip()));
        TextArea look = new TextArea(T.localized(LOOK));
        look.setWidthFull();
        look.setHelperText(T.localized(LOOK_HELP));
        look.setValue(character.look);
        look.addValueChangeListener(e -> edit(id, each -> each.look = e.getValue().strip()));
        Button remove = new Button(T.localized(DELETE), Solid.TRASH.create(), e -> ConfirmDialog.show(T.localized(DELETE_THE_CHARACTER_QUESTION), () -> {
            window.change(data -> data.characters.removeIf(each -> each.id.equals(id)));
            window.refresh();
        }));
        remove.setThemeName("tertiary error small");
        VerticalLayout right = new VerticalLayout(name, look, remove);
        right.setPadding(false);
        right.setMinWidth("18em");
        right.setWidth("0");
        HorizontalLayout card = new HorizontalLayout(left, right);
        card.setWidthFull();
        card.setPadding(true);
        card.setWrap(true);
        card.setFlexGrow(1, right);
        card.addClassName(MangaStyles.CARD);
        return card;
    }

    private void edit(String id, Consumer<ComicCharacter> edit) {
        window.change(data -> data.characters.stream().filter(each -> each.id.equals(id)).forEach(edit));
    }

    private HorizontalLayout row(ComicPlace place, int index) {
        TextField name = new TextField(T.localized(PLACE));
        name.setValue(place.name);
        name.addValueChangeListener(e -> editPlace(index, each -> each.name = e.getValue().strip()));
        TextField look = new TextField(T.localized(LOOK_AND_LIGHT));
        look.setValue(place.look);
        look.addValueChangeListener(e -> editPlace(index, each -> each.look = e.getValue().strip()));
        Button remove = ComicDialog.icon(Solid.TRASH, DELETE, () -> {
            window.change(data -> {
                if (index < data.places.size()) {
                    data.places.remove(index);
                }
            });
            // the rows after it have other numbers now
            shown = null;
            refresh();
        });
        HorizontalLayout row = new HorizontalLayout(name, look, remove);
        row.setWidthFull();
        row.setAlignItems(FlexComponent.Alignment.BASELINE);
        row.expand(look);
        return row;
    }

    private void editPlace(int index, Consumer<ComicPlace> edit) {
        window.change(data -> {
            if (index < data.places.size()) {
                edit.accept(data.places.get(index));
            }
        });
    }

    private void drawSheets(List<ComicCharacter> wanted) {
        List<String> ids = wanted.stream().filter(character -> !character.look.isBlank()).map(character -> character.id).toList();
        if (ids.isEmpty()) {
            Notification.warning(T.localized(DESCRIBE_THE_CHARACTER_FIRST));
            return;
        }
        window.start((runner, _) -> runner.drawSheets(ids), false);
    }
}
