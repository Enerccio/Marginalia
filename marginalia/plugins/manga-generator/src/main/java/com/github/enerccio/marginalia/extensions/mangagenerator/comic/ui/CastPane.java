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
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.upload.Upload;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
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
    private final Select<String> profile = new Select<>();
    private final Checkbox rightToLeft = new Checkbox(T.localized(RIGHT_TO_LEFT));
    private final Button find;
    private final Button sheets;
    private final List<Button> drawButtons = new ArrayList<>();
    private final Map<String, Image> pictures = new HashMap<>();
    private final Map<String, Image> backs = new HashMap<>();
    private final Map<String, Button> removeBacks = new HashMap<>();
    private String shown;
    private Map<String, ComicProfile> profiles = new HashMap<>();

    CastPane(ComicDialog window) {
        this.window = window;
        setSizeFull();
        addClassName(MangaStyles.PANE);
        find = new Button(T.localized(FIND_CHARACTERS), Solid.WAND_MAGIC_SPARKLES.create(), e -> window.start((runner, stopped) ->
                window.service().addCharacters(window.book(), window.manga(), stopped::get), false));
        find.setTooltipText(T.localized(FIND_CHARACTERS_HELP));
        sheets = new Button(T.localized(DRAW_MISSING_SHEETS), Solid.PAINTBRUSH.create(), e -> drawSheets(window.data().characters.stream()
                .flatMap(character -> character.outfits.stream()).filter(outfit -> outfit.sheet == null).map(outfit -> outfit.id).toList()));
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
        profile.setLabel(T.localized(DRAWING_PROFILE));
        profile.setHelperText(T.localized(DRAWING_PROFILE_HELP));
        profile.setWidth("24em");
        profile.setItemLabelGenerator(id -> ProfilesEditor.nameOf(profiles.get(id)));
        profile.addValueChangeListener(e -> {
            if (e.isFromClient() && e.getValue() != null) {
                window.change(data -> data.profile = e.getValue().isEmpty() ? null : e.getValue());
                window.refresh();
            }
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
        add(new H4(T.localized(CHARACTERS)), help, buttons, characters, new H4(T.localized(PLACES)), placesHelp, places, addPlace, profile, style, rightToLeft);
    }

    private static VerticalLayout list() {
        VerticalLayout list = new VerticalLayout();
        list.setPadding(false);
        list.setWidthFull();
        return list;
    }

    void refresh() {
        ComicData data = window.data();
        String now = data.characters.stream().map(character -> character.id + character.outfits.stream().map(outfit -> outfit.id).toList()).toList() + "/" + data.places.size();
        if (!now.equals(shown)) {
            shown = now;
            drawButtons.clear();
            pictures.clear();
            backs.clear();
            removeBacks.clear();
            characters.removeAll();
            data.characters.forEach(character -> characters.add(card(character)));
            places.removeAll();
            for (int i = 0; i < data.places.size(); i++) {
                places.add(row(data.places.get(i), i));
            }
        }
        data.characters.forEach(character -> character.outfits.forEach(outfit -> {
            ComicDialog.show(pictures.get(outfit.id), outfit.sheet);
            ComicDialog.show(backs.get(outfit.id), outfit.back);
            removeBacks.get(outfit.id).setVisible(outfit.back != null);
        }));
        String own = data.style == null ? "" : data.style;
        if (!own.equals(style.getValue())) {
            style.setValue(own);
        }
        ComicSettings settings = window.service().settings();
        profiles = new LinkedHashMap<>();
        profiles.put("", null);
        settings.profiles().forEach(each -> profiles.put(each.id, each));
        profile.setItems(List.copyOf(profiles.keySet()));
        profile.setValue(settings.profile(data.profile) == null ? "" : data.profile);
        String general = settings.drawnWith(data.profile).style;
        style.setPlaceholder(general == null ? ComicPrompts.STYLE : general);
        rightToLeft.setValue(data.rightToLeft);
    }

    void setBusy(boolean busy) {
        find.setEnabled(!busy);
        sheets.setEnabled(!busy);
        drawButtons.forEach(button -> button.setEnabled(!busy));
    }

    static String outfitName(ComicOutfit outfit) {
        return outfit.name.isBlank() ? T.localized(USUAL_OUTFIT) : outfit.name.strip();
    }

    private VerticalLayout card(ComicCharacter character) {
        String id = character.id;
        TextField name = new TextField(T.localized(NAME_IN_THE_SCRIPT));
        name.setValue(character.name);
        name.addValueChangeListener(e -> edit(id, each -> each.name = e.getValue().strip()));
        TextArea look = new TextArea(T.localized(LOOK));
        look.setWidthFull();
        look.setHelperText(T.localized(LOOK_HELP));
        look.setValue(character.look);
        look.addValueChangeListener(e -> edit(id, each -> each.look = e.getValue().strip()));
        Button add = new Button(T.localized(ADD_AN_OUTFIT), Solid.PLUS.create(), e -> {
            edit(id, each -> each.outfits.add(new ComicOutfit()));
            refresh();
        });
        add.setTooltipText(T.localized(ADD_AN_OUTFIT_HELP));
        add.setThemeName("small");
        Button remove = new Button(T.localized(DELETE), Solid.TRASH.create(), e -> ConfirmDialog.show(T.localized(DELETE_THE_CHARACTER_QUESTION), () -> {
            window.change(data -> data.characters.removeIf(each -> each.id.equals(id)));
            window.refresh();
        }));
        remove.setThemeName("tertiary error small");
        VerticalLayout card = new VerticalLayout(name, look);
        character.outfits.forEach(outfit -> card.add(outfitRow(character, outfit)));
        card.add(new HorizontalLayout(add, remove));
        card.addClassName(MangaStyles.CARD);
        return card;
    }

    private HorizontalLayout outfitRow(ComicCharacter character, ComicOutfit outfit) {
        String id = outfit.id;
        boolean usual = outfit == character.usual();
        Image picture = ComicDialog.picture(outfit.sheet, T.localized(CHARACTER_SHEET));
        pictures.put(id, picture);
        Button draw = new Button(T.localized(DRAW_THE_SHEET), Solid.PAINTBRUSH.create(), e -> drawSheets(List.of(id)));
        draw.setThemeName("small");
        drawButtons.add(draw);
        Image back = ComicDialog.picture(outfit.back, T.localized(BACK_VIEW));
        backs.put(id, back);
        Button drawBack = new Button(T.localized(DRAW_THE_BACK), Solid.PAINTBRUSH.create(), e -> drawBack(id));
        drawBack.setThemeName("small");
        drawButtons.add(drawBack);
        Button removeBack = ComicDialog.icon(Solid.TRASH, REMOVE_THE_BACK, () -> {
            editOutfit(id, each -> each.back = null);
            window.refresh();
        });
        removeBacks.put(id, removeBack);
        HorizontalLayout backButtons = new HorizontalLayout(drawBack, upload(UPLOAD_A_BACK, uuid -> editOutfit(id, each -> each.back = uuid)), removeBack);
        backButtons.setWrap(true);
        VerticalLayout left = new VerticalLayout(picture, new HorizontalLayout(draw, upload(UPLOAD_A_SHEET, uuid -> editOutfit(id, each -> each.sheet = uuid))), back, backButtons);
        left.setPadding(false);
        left.setWidth("20em");

        TextField name = new TextField(T.localized(OUTFIT));
        name.setValue(outfit.name);
        name.setPlaceholder(T.localized(usual ? USUAL_OUTFIT : OUTFIT_EXAMPLE));
        name.addValueChangeListener(e -> editOutfit(id, each -> each.name = e.getValue().strip()));
        TextArea clothes = new TextArea(T.localized(CLOTHES));
        clothes.setWidthFull();
        clothes.setHelperText(T.localized(CLOTHES_HELP));
        clothes.setValue(outfit.clothes);
        clothes.addValueChangeListener(e -> editOutfit(id, each -> each.clothes = e.getValue().strip()));
        TextField onTheBack = new TextField(T.localized(ON_THE_BACK));
        onTheBack.setWidthFull();
        onTheBack.setHelperText(T.localized(ON_THE_BACK_HELP));
        onTheBack.setValue(outfit.backLook);
        onTheBack.addValueChangeListener(e -> {
            editOutfit(id, each -> each.backLook = e.getValue().strip());
            // the panels offer the characters with something on the back
            window.refresh();
        });
        HorizontalLayout title = new HorizontalLayout(name);
        title.setAlignItems(FlexComponent.Alignment.BASELINE);
        if (character.outfits.size() > 1) {
            Button up = ComicDialog.icon(Solid.ARROW_UP, MOVE_THE_OUTFIT_UP, () -> move(character.id, id, -1));
            up.setEnabled(!usual);
            Button down = ComicDialog.icon(Solid.ARROW_DOWN, MOVE_THE_OUTFIT_DOWN, () -> move(character.id, id, 1));
            down.setEnabled(outfit != character.outfits.getLast());
            title.add(up, down);
        }
        VerticalLayout right = new VerticalLayout(title, clothes, onTheBack);
        if (!usual) {
            Button remove = new Button(T.localized(DELETE_THE_OUTFIT), Solid.TRASH.create(), e -> ConfirmDialog.show(T.localized(DELETE_THE_OUTFIT_QUESTION), () -> {
                window.change(data -> data.characters.forEach(each -> each.outfits.removeIf(one -> one.id.equals(id))));
                window.refresh();
            }));
            remove.setThemeName("tertiary error small");
            right.add(remove);
        }
        right.setPadding(false);
        right.setMinWidth("18em");
        right.setWidth("0");
        HorizontalLayout row = new HorizontalLayout(left, right);
        row.setWidthFull();
        row.setWrap(true);
        row.setFlexGrow(1, right);
        return row;
    }

    private Upload upload(String label, Consumer<String> uploaded) {
        Upload upload = new Upload(UploadHandler.inMemory((metadata, bytes) -> {
            try {
                uploaded.accept(window.store().store(bytes));
                window.refresh();
            } catch (Exception e) {
                window.failed(e);
            }
        }));
        upload.setAcceptedMimeTypes("image/png", "image/jpeg", "image/webp");
        upload.setMaxFileSize(ResourceService.MAX_IMAGE_BYTES);
        upload.setDropAllowed(false);
        Button choose = new Button(T.localized(label), Solid.UPLOAD.create());
        choose.setThemeName("tertiary small");
        upload.setUploadButton(choose);
        upload.addAllFinishedListener(e -> upload.clearFileList());
        return upload;
    }

    private void drawBack(String id) {
        if (window.data().characters.stream().flatMap(character -> character.outfits.stream()).noneMatch(outfit -> outfit.id.equals(id) && outfit.sheet != null)) {
            Notification.warning(T.localized(SHEET_FIRST));
            return;
        }
        window.start((runner, _) -> runner.drawBacks(List.of(id)), false);
    }

    private void move(String character, String outfit, int by) {
        window.change(data -> data.moveOutfit(character, outfit, by, T.localized(OUTFIT)));
        // the panels show the outfits in their order
        window.refresh();
    }

    private void editOutfit(String id, Consumer<ComicOutfit> edit) {
        window.change(data -> data.characters.stream().flatMap(each -> each.outfits.stream()).filter(each -> each.id.equals(id)).forEach(edit));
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

    private void drawSheets(List<String> outfits) {
        // the usual outfit can be a part of the look, another one has to say what is different
        List<String> ids = window.data().characters.stream().flatMap(character -> character.outfits.stream().filter(outfit -> outfits.contains(outfit.id))
                .filter(outfit -> outfit == character.usual() ? !character.look.isBlank() : !outfit.clothes.isBlank())).map(outfit -> outfit.id).toList();
        if (ids.isEmpty()) {
            Notification.warning(T.localized(DESCRIBE_THE_CHARACTER_FIRST));
            return;
        }
        window.start((runner, _) -> runner.drawSheets(ids), false);
    }
}
