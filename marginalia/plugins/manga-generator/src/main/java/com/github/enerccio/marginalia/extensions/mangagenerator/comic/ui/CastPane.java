package com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.domain.service.ResourceService;
import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.*;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.ReferencePicture;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.CharacterFile;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ComicAnswers;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ComicPrompts;
import com.github.enerccio.marginalia.extensions.mangagenerator.ui.MangaStyles;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.server.streams.DownloadResponse;
import com.vaadin.flow.server.streams.InputStreamDownloadHandler;
import com.vaadin.flow.server.streams.UploadHandler;
import com.vaadin.flow.component.html.Anchor;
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

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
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
    /** By the ids of the characters, and the rows of the places in their order. */
    private final Map<String, CharacterCard> cards = new HashMap<>();
    private final List<PlaceRow> placeRows = new ArrayList<>();
    private Map<String, ComicProfile> profiles = new HashMap<>();
    private List<String> shownProfiles;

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
        HorizontalLayout buttons = new HorizontalLayout(add, importing(), find, sheets);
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
        refresh(null);
    }

    /** @param still the card or the row that stays where it is in the page while the others move past it */
    private void refresh(Component still) {
        ComicData data = window.data();
        cards.keySet().removeIf(id -> data.characters.stream().noneMatch(character -> character.id.equals(id)));
        data.characters.forEach(character -> cards.computeIfAbsent(character.id, CharacterCard::new).show(character, still));
        Parts.arrange(characters, data.characters.stream().map(character -> cards.get(character.id)).toList(), still);
        while (placeRows.size() > data.places.size()) {
            placeRows.removeLast();
        }
        for (int i = 0; i < data.places.size(); i++) {
            if (i == placeRows.size()) {
                placeRows.add(new PlaceRow());
            }
            placeRows.get(i).show(data.places.get(i));
        }
        Parts.arrange(places, placeRows, null);
        Parts.show(style, data.style == null ? "" : data.style);
        ComicSettings settings = window.service().settings();
        profiles = new LinkedHashMap<>();
        profiles.put("", null);
        settings.profiles().forEach(each -> profiles.put(each.id, each));
        List<String> offered = profiles.entrySet().stream().map(each -> each.getKey() + ProfilesEditor.nameOf(each.getValue())).toList();
        if (!offered.equals(shownProfiles)) {
            shownProfiles = offered;
            profile.setItems(List.copyOf(profiles.keySet()));
        }
        profile.setValue(settings.profile(data.profile) == null ? "" : data.profile);
        String general = settings.drawnWith(data.profile).style;
        style.setPlaceholder(general == null ? ComicPrompts.STYLE : general);
        rightToLeft.setValue(data.rightToLeft);
        setBusy(window.busy());
    }

    void setBusy(boolean busy) {
        find.setEnabled(!busy);
        sheets.setEnabled(!busy);
        cards.values().forEach(card -> card.outfits.values().forEach(outfit -> outfit.setBusy(busy)));
    }

    static String outfitName(ComicOutfit outfit) {
        return outfit.name.isBlank() ? T.localized(USUAL_OUTFIT) : outfit.name.strip();
    }

    /** The buttons that move a card stay in view when it moved. */
    private static void keepInView(Component component) {
        component.getElement().executeJs("requestAnimationFrame(() => this.scrollIntoView({block: 'nearest'}))");
    }

    /** A character with the outfits. */
    private class CharacterCard extends VerticalLayout {

        private final String id;
        private final TextField name = new TextField(T.localized(NAME_IN_THE_SCRIPT));
        private final TextArea look = new TextArea(T.localized(LOOK));
        private final Button up = ComicDialog.icon(Solid.ARROW_UP, MOVE_THE_CHARACTER_UP, () -> move(-1));
        private final Button down = ComicDialog.icon(Solid.ARROW_DOWN, MOVE_THE_CHARACTER_DOWN, () -> move(1));
        private final VerticalLayout rows = list();
        private final Map<String, OutfitRow> outfits = new HashMap<>();

        CharacterCard(String id) {
            this.id = id;
            addClassNames(MangaStyles.CARD, MangaStyles.CHARACTER);
            name.addValueChangeListener(e -> {
                if (e.isFromClient()) {
                    edit(id, each -> each.name = e.getValue().strip());
                    // the panels offer the characters by their names
                    window.refresh();
                }
            });
            look.setWidthFull();
            look.setHelperText(T.localized(LOOK_HELP));
            look.addValueChangeListener(e -> {
                if (e.isFromClient()) {
                    edit(id, each -> each.look = e.getValue().strip());
                }
            });
            Button add = new Button(T.localized(ADD_AN_OUTFIT), Solid.PLUS.create(), e -> {
                edit(id, each -> each.outfits.add(new ComicOutfit()));
                window.refresh();
            });
            add.setTooltipText(T.localized(ADD_AN_OUTFIT_HELP));
            add.setThemeName("small");
            Button remove = new Button(T.localized(DELETE), Solid.TRASH.create(), e -> ConfirmDialog.show(T.localized(DELETE_THE_CHARACTER_QUESTION), () -> {
                window.change(data -> data.characters.removeIf(each -> each.id.equals(id)));
                window.refresh();
            }));
            remove.setThemeName("tertiary error small");
            HorizontalLayout title = new HorizontalLayout(name, up, down);
            title.setAlignItems(FlexComponent.Alignment.BASELINE);
            title.addClassName(MangaStyles.CHARACTER_TITLE);
            title.setWidthFull();
            HorizontalLayout buttons = new HorizontalLayout(add, exporting(), remove);
            buttons.addClassName(MangaStyles.DIVIDED);
            buttons.setWidthFull();
            add(title, look, rows, buttons);
        }

        /** A link around the button: the browser asks for the file, and it is packed then. */
        private Anchor exporting() {
            Button export = new Button(T.localized(EXPORT), Solid.DOWNLOAD.create());
            export.setThemeName("small");
            export.setTooltipText(T.localized(EXPORT_THE_CHARACTER_HELP));
            Anchor link = new Anchor(new InputStreamDownloadHandler(event -> {
                try {
                    ComicCharacter character = window.data().characters.stream().filter(each -> each.id.equals(id)).findFirst().orElseThrow();
                    byte[] file = CharacterFile.write(character, window.store());
                    return new DownloadResponse(new ByteArrayInputStream(file), CharacterFile.nameOf(character), "application/zip", file.length);
                } catch (Exception e) {
                    event.getUI().access(() -> window.failed(e));
                    return DownloadResponse.error(500);
                }
            }), "");
            link.getElement().setAttribute("download", true);
            link.add(export);
            return link;
        }

        private void move(int by) {
            window.change(data -> data.moveCharacter(id, by));
            refresh(this);
            keepInView(name);
        }

        void show(ComicCharacter character, Component still) {
            List<ComicCharacter> all = window.data().characters;
            Parts.show(name, character.name);
            Parts.show(look, character.look);
            up.setVisible(all.size() > 1);
            up.setEnabled(character != all.getFirst());
            down.setVisible(all.size() > 1);
            down.setEnabled(character != all.getLast());
            outfits.keySet().removeIf(outfit -> character.outfits.stream().noneMatch(each -> each.id.equals(outfit)));
            character.outfits.forEach(outfit -> outfits.computeIfAbsent(outfit.id, each -> new OutfitRow(id, each)).show(character, outfit));
            Parts.arrange(rows, character.outfits.stream().map(outfit -> outfits.get(outfit.id)).toList(), still);
        }
    }

    /** An outfit with its sheets. */
    private class OutfitRow extends HorizontalLayout {

        private final String character;
        private final String id;
        private final SheetView sheet;
        private final SheetView back;
        private final ReferenceView reference;
        private final TextField name = new TextField(T.localized(OUTFIT));
        private final TextArea clothes = new TextArea(T.localized(CLOTHES));
        private final TextField onTheBack = new TextField(T.localized(ON_THE_BACK));
        private final Button up = ComicDialog.icon(Solid.ARROW_UP, MOVE_THE_OUTFIT_UP, () -> move(-1));
        private final Button down = ComicDialog.icon(Solid.ARROW_DOWN, MOVE_THE_OUTFIT_DOWN, () -> move(1));
        private final Button remove;

        OutfitRow(String character, String id) {
            this.character = character;
            this.id = id;
            sheet = new SheetView(id, false);
            back = new SheetView(id, true);
            reference = new ReferenceView(character, id);
            VerticalLayout left = new VerticalLayout(sheet, back, reference);
            left.setPadding(false);
            left.setWidth("20em");

            name.addValueChangeListener(e -> {
                if (e.isFromClient()) {
                    editOutfit(id, each -> each.name = e.getValue().strip());
                    window.refresh();
                }
            });
            clothes.setWidthFull();
            clothes.setHelperText(T.localized(CLOTHES_HELP));
            clothes.addValueChangeListener(e -> {
                if (e.isFromClient()) {
                    editOutfit(id, each -> each.clothes = e.getValue().strip());
                }
            });
            onTheBack.setWidthFull();
            onTheBack.setHelperText(T.localized(ON_THE_BACK_HELP));
            onTheBack.addValueChangeListener(e -> {
                if (e.isFromClient()) {
                    editOutfit(id, each -> each.backLook = e.getValue().strip());
                    // the panels offer the characters with something on the back
                    window.refresh();
                }
            });
            HorizontalLayout title = new HorizontalLayout(name, up, down);
            title.setAlignItems(FlexComponent.Alignment.BASELINE);
            remove = new Button(T.localized(DELETE_THE_OUTFIT), Solid.TRASH.create(), e -> ConfirmDialog.show(T.localized(DELETE_THE_OUTFIT_QUESTION), () -> {
                window.change(data -> data.characters.forEach(each -> each.outfits.removeIf(one -> one.id.equals(id))));
                window.refresh();
            }));
            remove.setThemeName("tertiary error small");
            VerticalLayout right = new VerticalLayout(title, clothes, onTheBack, remove);
            right.setPadding(false);
            right.setMinWidth("18em");
            right.setWidth("0");
            add(left, right);
            addClassName(MangaStyles.DIVIDED);
            setWidthFull();
            setWrap(true);
            setFlexGrow(1, right);
        }

        private void move(int by) {
            window.change(data -> data.moveOutfit(character, id, by, T.localized(OUTFIT)));
            refresh(this);
            // the panels show the outfits in their order
            window.refresh();
            keepInView(name);
        }

        void setBusy(boolean busy) {
            sheet.setBusy(busy);
            back.setBusy(busy);
            reference.setBusy(busy);
        }

        void show(ComicCharacter of, ComicOutfit outfit) {
            boolean usual = outfit == of.usual();
            sheet.show(outfit);
            back.show(outfit);
            reference.show(outfit);
            Parts.show(name, outfit.name);
            name.setPlaceholder(T.localized(usual ? USUAL_OUTFIT : OUTFIT_EXAMPLE));
            Parts.show(clothes, outfit.clothes);
            Parts.show(onTheBack, outfit.backLook);
            up.setVisible(of.outfits.size() > 1);
            up.setEnabled(!usual);
            down.setVisible(of.outfits.size() > 1);
            down.setEnabled(outfit != of.outfits.getLast());
            remove.setVisible(!usual);
        }
    }

    /** The sheet of an outfit, or its back view, with what the check said and what can be done with it. */
    private class SheetView extends VerticalLayout {

        private final String id;
        private final boolean ofTheBack;
        private final Image picture;
        private final Span state = new Span();
        private final Span problems = new Span();
        private final Button accept;
        private final Button draw;
        private final Button correct;
        private final Button part;
        private final Button check;
        private final Button monochrome;
        private final Button log;
        private final Button refine;
        private final Span note = new Span();
        private final Button previous;
        private final Button remove;

        SheetView(String id, boolean ofTheBack) {
            this.id = id;
            this.ofTheBack = ofTheBack;
            String label = T.localized(ofTheBack ? BACK_VIEW : CHARACTER_SHEET);
            picture = ComicDialog.picture(null, label);
            problems.addClassName(MangaStyles.MARK);
            accept = new Button(T.localized(ACCEPT), Solid.CHECK.create(), e -> {
                editOutfit(id, outfit -> {
                    SheetState known = outfit.state(ofTheBack);
                    known.good = true;
                    known.problems = new ArrayList<>();
                    known.error = null;
                });
                refresh();
            });
            draw = new Button(T.localized(ofTheBack ? DRAW_THE_BACK : DRAW_THE_SHEET), Solid.PAINTBRUSH.create(), e -> {
                if (ofTheBack) {
                    drawBack(id);
                } else {
                    drawSheets(List.of(id));
                }
            });
            correct = new Button(T.localized(CORRECT), Solid.WAND_MAGIC_SPARKLES.create(), e -> new ChangeDialog(WHAT_TO_CHANGE_IN_A_SHEET, what -> correct(what, null)).open());
            correct.setTooltipText(T.localized(CORRECT_HELP));
            part = new Button(T.localized(CORRECT_A_PART), Solid.PAINTBRUSH.create(), e -> {
                String marked = stored();
                if (marked != null) {
                    new PartDialog(marked, label, (mask, what) -> {
                        // the marks are for the picture they were painted on
                        if (marked.equals(stored())) {
                            correct(what, mask);
                        }
                    }).open();
                }
            });
            part.setTooltipText(T.localized(CORRECT_A_PART_HELP));
            check = new Button(T.localized(CHECK_AGAIN), Solid.MAGNIFYING_GLASS.create(), e -> window.start((runner, _) -> runner.checkSheet(id, ofTheBack), false));
            check.setTooltipText(T.localized(CHECK_A_SHEET_HELP));
            refine = new Button(T.localized(REFINE), Solid.COMMENT.create(), e -> window.askForNote(known().note, text ->
                    window.start((runner, _) -> runner.refineSheet(id, ofTheBack, text), false)));
            refine.setTooltipText(T.localized(REFINE_HELP));
            refine.setThemeName("small");
            note.addClassName(CssStyles.HINT_TEXT);
            monochrome = new Button(T.localized(TO_MONOCHROME), Solid.CIRCLE_HALF_STROKE.create(), e -> {
                String coloured = stored();
                if (coloured != null) {
                    MonochromeDialog.open(window, coloured, label, uuid -> {
                        editOutfit(id, outfit -> {
                            if (coloured.equals(outfit.picture(ofTheBack))) {
                                outfit.recolour(ofTheBack, uuid);
                            }
                        });
                        window.refresh();
                    });
                }
            });
            monochrome.setTooltipText(T.localized(TO_MONOCHROME_HELP));
            previous = new Button(T.localized(PREVIOUS_PICTURE), Solid.ROTATE_LEFT.create(), e -> {
                editOutfit(id, outfit -> outfit.goBack(ofTheBack));
                window.refresh();
            });
            log = new Button(T.localized(LOG), Solid.LIST.create(), e -> window.showLog(titleOfTheLog(label), new LogDialog.Subject() {
                private ComicOutfit in(ComicData data) {
                    return data.characters.stream().flatMap(character -> character.outfits.stream()).filter(outfit -> outfit.id.equals(id)).findFirst().orElse(null);
                }

                @Override
                public List<LogEntry> own(ComicData data) {
                    return in(data) == null ? null : in(data).log(ofTheBack);
                }

                @Override
                public String picture(ComicData data) {
                    return in(data) == null ? null : in(data).picture(ofTheBack);
                }

                @Override
                public void pick(ComicData data, LogEntry entry) {
                    if (in(data) != null) {
                        in(data).pick(ofTheBack, entry);
                    }
                }
            }));
            log.setTooltipText(T.localized(LOG_HELP));
            log.setThemeName("small");
            remove = ComicDialog.icon(Solid.TRASH, REMOVE_THE_BACK, () -> {
                editOutfit(id, outfit -> outfit.replace(true, null));
                window.refresh();
            });
            for (Button button : new Button[]{accept, draw, correct, part, monochrome, check, previous}) {
                button.setThemeName("small");
            }
            HorizontalLayout buttons = new HorizontalLayout(accept, draw, refine, correct, part, monochrome, check, previous, log,
                    upload(ofTheBack ? UPLOAD_A_BACK : UPLOAD_A_SHEET, uuid -> editOutfit(id, outfit -> outfit.replace(ofTheBack, uuid))), remove);
            buttons.setWrap(true);
            add(picture, state, problems, note, buttons);
            setPadding(false);
        }

        /** The picture as it is stored now, null when there is none. */
        private String stored() {
            return window.data().characters.stream().flatMap(character -> character.outfits.stream()).filter(outfit -> outfit.id.equals(id))
                    .map(outfit -> outfit.picture(ofTheBack)).filter(Objects::nonNull).findFirst().orElse(null);
        }

        private SheetState known() {
            return window.data().characters.stream().flatMap(character -> character.outfits.stream()).filter(outfit -> outfit.id.equals(id)).findFirst()
                    .map(outfit -> outfit.state(ofTheBack)).orElseGet(SheetState::new);
        }

        private String titleOfTheLog(String label) {
            return window.data().characters.stream().filter(character -> character.outfits.stream().anyMatch(outfit -> outfit.id.equals(id))).findFirst()
                    .map(character -> character.name.strip() + ", " + character.outfits.stream().filter(outfit -> outfit.id.equals(id)).map(CastPane::outfitName).findFirst().orElse("")
                            + ", " + label).orElse(label);
        }

        private void correct(String what, byte[] mask) {
            window.start((runner, _) -> runner.correctSheet(id, ofTheBack, what, mask), false);
        }

        void setBusy(boolean busy) {
            for (Button button : new Button[]{accept, draw, correct, part, monochrome, check, previous, remove}) {
                button.setEnabled(!busy);
            }
        }

        void show(ComicOutfit outfit) {
            boolean drawn = outfit.picture(ofTheBack) != null;
            SheetState known = outfit.state(ofTheBack);
            ComicDialog.show(picture, outfit.picture(ofTheBack));
            state.setText(T.localized(known.good ? known.problems.isEmpty() ? STATE_GOOD : STATE_GOOD_WITH_NOTES : known.problems.isEmpty() ? STATE_UNCHECKED : STATE_BAD));
            state.setClassName(MangaStyles.GOOD, known.good);
            state.setVisible(drawn);
            List<String> lines = new ArrayList<>(known.problems);
            if (known.error != null) {
                lines.add(known.error);
            }
            problems.setText(String.join("\n", lines));
            problems.setVisible(drawn && !lines.isEmpty());
            accept.setVisible(drawn && !known.good);
            correct.setVisible(drawn && window.correctsSheets(false));
            part.setVisible(drawn && window.correctsSheets(true));
            check.setVisible(drawn);
            refine.setVisible(drawn);
            note.setText(T.localized(YOUR_NOTE).formatted(known.note));
            note.setVisible(!known.note.isBlank());
            monochrome.setVisible(drawn);
            log.setVisible(!outfit.log(ofTheBack).isEmpty());
            previous.setVisible(known.previous != null);
            remove.setVisible(ofTheBack && drawn);
        }
    }

    /** A picture of the character in any pose, which the sheet is drawn after. */
    private class ReferenceView extends VerticalLayout {

        private final Span label = new Span(T.localized(REFERENCE_PICTURE));
        private final Image picture = ComicDialog.picture(null, T.localized(REFERENCE_PICTURE));
        private final Span onlyDescribed = new Span(T.localized(REFERENCE_IS_ONLY_DESCRIBED));
        private final Button describe;
        private final Button remove;

        ReferenceView(String character, String id) {
            label.addClassName(CssStyles.HINT_TEXT);
            onlyDescribed.addClassName(CssStyles.HINT_TEXT);
            describe = new Button(T.localized(DESCRIBE_THE_PICTURE), Solid.WAND_MAGIC_SPARKLES.create(), e -> describe(character, id));
            describe.setTooltipText(T.localized(DESCRIBE_THE_PICTURE_HELP));
            describe.setThemeName("small");
            remove = ComicDialog.icon(Solid.TRASH, REMOVE_THE_REFERENCE, () -> {
                editOutfit(id, outfit -> outfit.reference = null);
                window.refresh();
            });
            Upload upload = upload(UPLOAD_A_REFERENCE, ReferencePicture::of, uuid -> editOutfit(id, outfit -> outfit.reference = uuid));
            ((Button) upload.getUploadButton()).setTooltipText(T.localized(UPLOAD_A_REFERENCE_HELP));
            HorizontalLayout buttons = new HorizontalLayout(describe, upload, remove);
            buttons.setWrap(true);
            add(label, picture, onlyDescribed, buttons);
            setPadding(false);
        }

        private void describe(String character, String id) {
            UI ui = UI.getCurrent();
            window.start((runner, _) -> {
                ComicAnswers.Described described = runner.describe(id);
                if (described != null) {
                    ui.access(() -> {
                        // the window may have been closed meanwhile
                        if (isAttached()) {
                            new DescriptionDialog(described, (look, clothes) -> {
                                if (!look.isEmpty()) {
                                    edit(character, each -> each.look = look);
                                }
                                if (!clothes.isEmpty()) {
                                    editOutfit(id, outfit -> outfit.clothes = clothes);
                                }
                                window.refresh();
                            }).open();
                        }
                    });
                }
            }, false);
        }

        void setBusy(boolean busy) {
            describe.setEnabled(!busy);
            remove.setEnabled(!busy);
        }

        void show(ComicOutfit outfit) {
            boolean there = outfit.reference != null;
            ComicDialog.show(picture, outfit.reference);
            label.setVisible(there);
            onlyDescribed.setVisible(there && !window.correctsSheets(false));
            describe.setVisible(there);
            remove.setVisible(there);
        }
    }

    private Upload importing() {
        Upload upload = new Upload(UploadHandler.inMemory((metadata, bytes) -> {
            try {
                ComicCharacter character = CharacterFile.read(bytes, window.data().characters.stream().map(each -> each.name).toList(), window.store());
                window.change(data -> data.characters.add(character));
                window.refresh();
                refresh();
                Notification.success(T.localized(CHARACTER_IMPORTED).formatted(character.name));
            } catch (Exception e) {
                window.failed(e);
            }
        }));
        upload.setAcceptedFileTypes(".zip", "application/zip");
        upload.setMaxFileSize(CharacterFile.MAX_BYTES);
        upload.setDropAllowed(false);
        Button choose = new Button(T.localized(IMPORT_A_CHARACTER), Solid.UPLOAD.create());
        choose.setTooltipText(T.localized(IMPORT_A_CHARACTER_HELP));
        upload.setUploadButton(choose);
        upload.addAllFinishedListener(e -> upload.clearFileList());
        return upload;
    }

    /** What is done with a picture before it is stored. */
    private interface Prepared {
        byte[] of(byte[] picture) throws Exception;
    }

    private Upload upload(String label, Consumer<String> uploaded) {
        return upload(label, picture -> picture, uploaded);
    }

    private Upload upload(String label, Prepared prepared, Consumer<String> uploaded) {
        Upload upload = new Upload(UploadHandler.inMemory((metadata, bytes) -> {
            try {
                uploaded.accept(window.store().store(prepared.of(bytes)));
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

    private void editOutfit(String id, Consumer<ComicOutfit> edit) {
        window.change(data -> data.characters.stream().flatMap(each -> each.outfits.stream()).filter(each -> each.id.equals(id)).forEach(edit));
    }

    private void edit(String id, Consumer<ComicCharacter> edit) {
        window.change(data -> data.characters.stream().filter(each -> each.id.equals(id)).forEach(edit));
    }

    /** A place; it is known by its position. */
    private class PlaceRow extends HorizontalLayout {

        private final TextField name = new TextField(T.localized(PLACE));
        private final TextField look = new TextField(T.localized(LOOK_AND_LIGHT));

        PlaceRow() {
            name.addValueChangeListener(e -> {
                if (e.isFromClient()) {
                    edit(each -> each.name = e.getValue().strip());
                    // the panels offer the places
                    window.refresh();
                }
            });
            look.addValueChangeListener(e -> {
                if (e.isFromClient()) {
                    edit(each -> each.look = e.getValue().strip());
                }
            });
            Button remove = ComicDialog.icon(Solid.TRASH, DELETE, () -> {
                int index = placeRows.indexOf(this);
                window.change(data -> {
                    if (index >= 0 && index < data.places.size()) {
                        data.places.remove(index);
                    }
                });
                placeRows.remove(this);
                window.refresh();
            });
            add(name, look, remove);
            setWidthFull();
            setAlignItems(FlexComponent.Alignment.BASELINE);
            expand(look);
        }

        private void edit(Consumer<ComicPlace> edit) {
            int index = placeRows.indexOf(this);
            window.change(data -> {
                if (index >= 0 && index < data.places.size()) {
                    edit.accept(data.places.get(index));
                }
            });
        }

        void show(ComicPlace place) {
            Parts.show(name, place.name);
            Parts.show(look, place.look);
        }
    }

    private void drawSheets(List<String> outfits) {
        // the usual outfit can be a part of the look, another one has to say what is different
        List<String> ids = window.data().characters.stream().flatMap(character -> character.outfits.stream().filter(outfit -> outfits.contains(outfit.id))
                .filter(outfit -> outfit.reference != null && window.correctsSheets(false) || (outfit == character.usual() ? !character.look.isBlank() : !outfit.clothes.isBlank()))).map(outfit -> outfit.id).toList();
        if (ids.isEmpty()) {
            Notification.warning(T.localized(DESCRIBE_THE_CHARACTER_FIRST));
            return;
        }
        window.start((runner, _) -> runner.drawSheets(ids), false);
    }
}
