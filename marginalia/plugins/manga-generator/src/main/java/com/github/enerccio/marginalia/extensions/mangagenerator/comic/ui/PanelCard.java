package com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.PanelOrder;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.*;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ComicRunner;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ImageBridge;
import com.github.enerccio.marginalia.extensions.mangagenerator.ui.MangaStyles;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.combobox.MultiSelectComboBox;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.stream.Stream;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/** A panel: its picture with what the check said, the order it was drawn from, and what the author can do with it. */
class PanelCard extends HorizontalLayout {

    private final ComicDialog window;
    private final String id;
    private final Image picture;
    private final Span state = new Span();
    private final Span problems = new Span();
    private final Button accept;
    private final Button change;
    private final Button part;
    private final Button back;
    private final Button poses;
    private final Button monochrome;
    private final Button log;
    private final Button refine;
    private final Span note = new Span();
    private final Button check;
    private final int number;
    private final TextArea prompt = new TextArea(T.localized(WHAT_IS_SEEN));
    private final MultiSelectComboBox<String> characters = new MultiSelectComboBox<>(T.localized(CHARACTERS));
    private List<String> shownCharacters;
    private final ComboBox<String> place = new ComboBox<>(T.localized(PLACE));
    private List<String> shownPlaces;
    private final VerticalLayout texts = new VerticalLayout();
    /** In the order of the texts. */
    private final List<TextRow> textRows = new ArrayList<>();
    private final Select<ImageBridge.Backend> backend = new Select<>();
    private List<ImageBridge.Backend> shownBackends;
    private String shownDefault;
    private final HorizontalLayout outfits = new HorizontalLayout();
    /** By the ids of the characters. */
    private final Map<String, Select<String>> outfitChoices = new HashMap<>();
    private List<String> shownOutfits;
    private List<String> shownBacks = List.of();
    private List<String> shownBackNames;
    /** The ids of the characters. */
    private final MultiSelectComboBox<String> fromBehind = new MultiSelectComboBox<>(T.localized(SEEN_FROM_BEHIND));

    PanelCard(ComicDialog window, ComicPanel panel, int number) {
        this.window = window;
        this.id = panel.id;
        this.number = number;
        setWidthFull();
        setPadding(true);
        setAlignItems(FlexComponent.Alignment.START);
        setWrap(true);
        addClassName(MangaStyles.CARD);

        picture = ComicDialog.picture(panel.picture, T.localized(PANEL_X).formatted(number));
        problems.addClassName(MangaStyles.MARK);
        accept = new Button(T.localized(ACCEPT), Solid.CHECK.create(), e -> {
            window.changePanel(id, p -> {
                p.good = true;
                p.problems = new ArrayList<>();
                p.best = null;
                p.work = PanelWork.NOTHING;
                p.change = null;
                p.error = null;
            });
            window.refresh();
        });
        Button redraw = new Button(T.localized(DRAW_AGAIN), Solid.ROTATE.create(), e -> {
            window.changePanel(id, p -> p.redraw(ComicRunner.newSeed()));
            window.drawOpenPage();
        });
        redraw.setTooltipText(T.localized(DRAW_AGAIN_HELP));
        change = new Button(T.localized(CORRECT), Solid.WAND_MAGIC_SPARKLES.create(), e -> askForChange());
        change.setTooltipText(T.localized(CORRECT_HELP));
        part = new Button(T.localized(CORRECT_A_PART), Solid.PAINTBRUSH.create(), e -> askForPart(number));
        part.setTooltipText(T.localized(CORRECT_A_PART_HELP));
        check = new Button(T.localized(CHECK_AGAIN), Solid.MAGNIFYING_GLASS.create(), e -> {
            window.changePanel(id, p -> {
                p.work = PanelWork.CHECK;
                p.rounds = 0;
                p.best = null;
                p.error = null;
            });
            window.drawOpenPage();
        });
        refine = new Button(T.localized(REFINE), Solid.COMMENT.create(), e -> {
            ComicPanel now = window.data().panel(id);
            if (now != null) {
                window.askForNote(now.note, text -> {
                    window.changePanel(id, p -> p.refine(text));
                    window.drawOpenPage();
                });
            }
        });
        refine.setTooltipText(T.localized(REFINE_HELP));
        note.addClassName(CssStyles.HINT_TEXT);
        back = new Button(T.localized(PREVIOUS_PICTURE), Solid.ROTATE_LEFT.create(), e -> {
            window.changePanel(id, ComicPanel::goBack);
            window.refresh();
        });
        poses = new Button(T.localized(POSES), Solid.PERSON.create(), e -> {
            ComicPanel now = window.data().panel(id);
            if (now != null) {
                new PoseDialog(window, now, T.localized(PANEL_X).formatted(number)).open();
            }
        });
        poses.setTooltipText(T.localized(POSES_TOOLTIP));
        monochrome = new Button(T.localized(TO_MONOCHROME), Solid.CIRCLE_HALF_STROKE.create(), e -> {
            ComicPanel now = window.data().panel(id);
            if (now != null && now.picture != null) {
                String coloured = now.picture;
                MonochromeDialog.open(window, coloured, T.localized(PANEL_X).formatted(number), uuid -> {
                    window.changePanel(id, p -> {
                        // a run may have drawn another one meanwhile
                        if (coloured.equals(p.picture)) {
                            p.recolour(uuid);
                        }
                    });
                    window.refresh();
                });
            }
        });
        monochrome.setTooltipText(T.localized(TO_MONOCHROME_HELP));
        log = new Button(T.localized(LOG), Solid.LIST.create(), e -> window.showLog(T.localized(PANEL_X).formatted(number), new LogDialog.Subject() {
            @Override
            public List<LogEntry> own(ComicData data) {
                ComicPanel now = data.panel(id);
                return now == null ? null : now.log;
            }

            @Override
            public List<LogEntry> shared(ComicData data) {
                return data.pages.stream().filter(page -> page.panels.stream().anyMatch(each -> each.id.equals(id))).findFirst().map(page -> page.log).orElse(List.of());
            }

            @Override
            public String picture(ComicData data) {
                ComicPanel now = data.panel(id);
                return now == null ? null : now.picture;
            }

            @Override
            public void pick(ComicData data, LogEntry entry) {
                ComicPanel now = data.panel(id);
                if (now != null) {
                    now.pick(entry);
                }
            }
        }));
        log.setTooltipText(T.localized(LOG_HELP));
        Stream.of(accept, redraw, refine, change, part, poses, monochrome, check, back, log).forEach(button -> button.addThemeName("small"));
        HorizontalLayout buttons = new HorizontalLayout(accept, redraw, refine, change, part, poses, monochrome, check, back, log);
        buttons.setWrap(true);
        VerticalLayout left = new VerticalLayout(new Span(T.localized(PANEL_X).formatted(number)), picture, state, problems, note, buttons);
        left.setPadding(false);
        left.setWidth("26em");
        left.setMaxWidth("100%");

        prompt.setWidthFull();
        prompt.setHelperText(T.localized(WHAT_IS_SEEN_HELP));
        prompt.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                edit(p -> p.changeOrder(e.getValue()));
            }
        });
        characters.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                edit(p -> {
                    // the most important first: the ones that stay keep their order
                    List<String> chosen = new ArrayList<>(p.characters.stream().filter(e.getValue()::contains).toList());
                    e.getValue().stream().filter(name -> !chosen.contains(name)).forEach(chosen::add);
                    p.characters = chosen;
                });
                showAgain();
            }
        });
        outfits.setWrap(true);
        fromBehind.setHelperText(T.localized(SEEN_FROM_BEHIND_HELP));
        fromBehind.setItemLabelGenerator(this::nameOf);
        fromBehind.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                List<String> offered = List.copyOf(shownBacks);
                edit(p -> {
                    // who is not offered now stays: a back view can come later
                    p.fromBehind.removeAll(offered);
                    p.fromBehind.addAll(e.getValue());
                });
            }
        });
        place.setClearButtonVisible(true);
        place.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                edit(p -> p.place = e.getValue() == null ? "" : e.getValue());
            }
        });
        backend.setLabel(T.localized(IMAGE_MODEL));
        backend.setHelperText(T.localized(IMAGE_MODEL_HELP));
        backend.setWidth("16em");
        backend.setEmptySelectionAllowed(true);
        backend.setItemLabelGenerator(each -> each == null ? ofTheSettings() : each.name());
        backend.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                edit(p -> p.backend = e.getValue() == null ? null : e.getValue().id());
                window.refresh();
            }
        });
        HorizontalLayout who = new HorizontalLayout(characters, place, backend);
        who.setWidthFull();
        who.setWrap(true);
        who.expand(characters);

        texts.setPadding(false);
        texts.setSpacing(false);
        Button addText = new Button(T.localized(ADD_A_TEXT), Solid.PLUS.create(), e -> {
            edit(p -> p.texts.add(new PanelText(TextKind.SPEECH, p.characters.isEmpty() ? "" : p.characters.getFirst(), "")));
            window.refresh();
        });
        addText.setThemeName("tertiary small");
        VerticalLayout right = new VerticalLayout(prompt, who, outfits, fromBehind, texts, addText);
        right.setPadding(false);
        right.setMinWidth("20em");
        add(left, right);
        setFlexGrow(1, right);
        right.setWidth("0");
    }

    /** Whether this is the card of the panel at this place of the page. */
    boolean isOf(ComicPanel panel, int number) {
        return id.equals(panel.id) && this.number == number;
    }

    private String nameOf(String character) {
        return window.data().characters.stream().filter(each -> each.id.equals(character)).map(each -> each.name.strip()).findFirst().orElse("");
    }

    private void showAgain() {
        ComicPanel panel = window.data().panel(id);
        if (panel != null) {
            show(panel);
        }
    }

    private void showCharacters(ComicPanel panel) {
        List<String> names = Stream.concat(panel.characters.stream(), window.data().characters.stream().filter(ComicCharacter::isUsable)
                .map(character -> character.name.strip())).distinct().toList();
        if (!names.equals(shownCharacters)) {
            shownCharacters = names;
            characters.setItems(names);
        }
        characters.setValue(new LinkedHashSet<>(panel.characters));
    }

    private void showPlace(ComicPanel panel) {
        List<String> names = Stream.concat(window.data().places.stream().map(each -> each.name), Stream.of(panel.place)).filter(name -> !name.isBlank()).distinct().toList();
        if (!names.equals(shownPlaces)) {
            shownPlaces = names;
            place.setItems(names);
        }
        place.setValue(panel.place.isBlank() ? null : panel.place);
    }

    /** A choice for everybody in the panel who has more than one outfit. */
    private void showOutfits(ComicPanel panel) {
        List<ComicCharacter> choosing = PanelOrder.seen(window.data(), panel).stream().filter(character -> character.outfits.size() > 1).toList();
        List<String> offered = choosing.stream().map(character -> character.id + character.name + character.outfits.stream().map(each -> each.id + each.name).toList()).toList();
        if (!offered.equals(shownOutfits)) {
            shownOutfits = offered;
            outfits.removeAll();
            outfitChoices.clear();
            for (ComicCharacter character : choosing) {
                String of = character.id;
                Map<String, String> names = new LinkedHashMap<>();
                character.outfits.forEach(each -> names.put(each.id, CastPane.outfitName(each)));
                Select<String> outfit = new Select<>();
                outfit.setLabel(T.localized(OUTFIT_OF).formatted(character.name.strip()));
                outfit.setItems(List.copyOf(names.keySet()));
                outfit.setItemLabelGenerator(each -> names.getOrDefault(each, ""));
                outfit.addValueChangeListener(e -> {
                    if (e.isFromClient() && e.getValue() != null) {
                        edit(p -> p.outfits.put(of, e.getValue()));
                        showAgain();
                    }
                });
                outfitChoices.put(of, outfit);
                outfits.add(outfit);
            }
        }
        choosing.forEach(character -> outfitChoices.get(character.id).setValue(panel.outfitOf(character).id));
        outfits.setVisible(!choosing.isEmpty());
    }

    private void showTexts(ComicPanel panel) {
        while (textRows.size() > panel.texts.size()) {
            textRows.removeLast();
        }
        for (int i = 0; i < panel.texts.size(); i++) {
            if (i == textRows.size()) {
                textRows.add(new TextRow());
            }
            textRows.get(i).show(panel.texts.get(i));
        }
        Parts.arrange(texts, textRows, null);
    }

    /** A text of the panel; it is known by its position. */
    private class TextRow extends HorizontalLayout {

        private final Select<TextKind> kind = new Select<>();
        private final TextField speaker = new TextField();
        private final TextField words = new TextField();
        /** Whether the bubble points to somebody: the model says so when it places them. */
        private final Checkbox tail = new Checkbox(T.localized(POINTS_TO_THE_SPEAKER));

        TextRow() {
            kind.setItems(TextKind.values());
            kind.setItemLabelGenerator(value -> T.localized(switch (value) {
                case SPEECH -> SPEECH_BUBBLE;
                case THOUGHT -> THOUGHT_BUBBLE;
                case CAPTION -> CAPTION_BOX;
                case SOUND -> SOUND_EFFECT;
            }));
            kind.setWidth("9em");
            kind.setAriaLabel(T.localized(KIND_OF_THE_TEXT));
            speaker.setPlaceholder(T.localized(SPEAKER));
            speaker.setAriaLabel(T.localized(SPEAKER));
            speaker.setWidth("8em");
            words.setAriaLabel(T.localized(WORDS));
            words.setPlaceholder(T.localized(WORDS));
            kind.addValueChangeListener(e -> {
                if (e.isFromClient()) {
                    edit(t -> t.kind = e.getValue());
                }
            });
            speaker.addValueChangeListener(e -> {
                if (e.isFromClient()) {
                    edit(t -> t.speaker = e.getValue());
                }
            });
            words.addValueChangeListener(e -> {
                if (e.isFromClient()) {
                    edit(t -> t.text = e.getValue());
                }
            });
            tail.addValueChangeListener(e -> {
                if (e.isFromClient()) {
                    point(e.getValue());
                }
            });
            Button remove = ComicDialog.icon(Solid.TRASH, REMOVE_THE_TEXT, () -> {
                int index = textRows.indexOf(this);
                PanelCard.this.edit(p -> {
                    if (index >= 0 && index < p.texts.size()) {
                        p.texts.remove(index);
                    }
                });
                textRows.remove(this);
                window.refresh();
            });
            add(kind, speaker, words, tail, remove);
            setWidthFull();
            setAlignItems(FlexComponent.Alignment.CENTER);
            setWrap(true);
            expand(words);
        }

        void show(PanelText text) {
            kind.setValue(text.kind);
            Parts.show(speaker, text.speaker);
            Parts.show(words, text.text);
            tail.setValue(text.mouthX != null);
        }

        private void point(boolean on) {
            edit(t -> {
                if (on && t.x == null) {
                    t.x = 500;
                    t.y = 150;
                }
                t.mouthX = on ? t.x : null;
                t.mouthY = on ? Integer.valueOf(Math.min(1000, t.y + 350)) : null;
            });
        }

        private void edit(Consumer<PanelText> edit) {
            int index = textRows.indexOf(this);
            PanelCard.this.edit(p -> {
                if (index >= 0 && index < p.texts.size()) {
                    edit.accept(p.texts.get(index));
                }
            });
            window.refresh();
        }
    }

    private void edit(Consumer<ComicPanel> edit) {
        window.changePanel(id, edit);
    }

    private String ofTheSettings() {
        ImageBridge.Backend own = window.panelBackend();
        return T.localized(DEFAULT_MODEL).formatted(own == null ? "–" : own.name());
    }

    /** The backends can change while the window is open. */
    private void showBackend(ComicPanel panel) {
        if (!window.backends().equals(shownBackends) || !ofTheSettings().equals(shownDefault)) {
            shownBackends = window.backends();
            shownDefault = ofTheSettings();
            backend.setItems(shownBackends);
            backend.setEmptySelectionCaption(shownDefault);
        }
        backend.setValue(shownBackends.stream().filter(each -> each.id().equals(panel.backend)).findFirst().orElse(null));
        backend.setVisible(shownBackends.size() > 1);
    }

    /** Only for characters with something on the back: for the others the order says enough. */
    private void showFromBehind(ComicPanel panel) {
        List<ComicCharacter> backs = PanelOrder.seen(window.data(), panel).stream().filter(character -> panel.outfitOf(character).hasBack()).toList();
        List<String> names = backs.stream().map(character -> character.id + character.name).toList();
        if (!names.equals(shownBackNames)) {
            shownBackNames = names;
            shownBacks = backs.stream().map(character -> character.id).toList();
            fromBehind.setItems(shownBacks);
        }
        fromBehind.setValue(backs.stream().filter(panel::isFromBehind).map(character -> character.id).toList());
        fromBehind.setVisible(!backs.isEmpty());
    }

    /** Shows the panel as it is stored; what the author is typing stays. */
    void show(ComicPanel panel) {
        Parts.show(prompt, panel.prompt);
        showCharacters(panel);
        showPlace(panel);
        showOutfits(panel);
        showFromBehind(panel);
        showTexts(panel);
        showBackend(panel);
        poses.setEnabled(!PanelOrder.seen(window.data(), panel).isEmpty());
        ComicDialog.show(picture, panel.picture);
        state.setText(T.localized(switch (panel.work) {
            case DRAW -> panel.picture == null ? STATE_TO_DRAW : STATE_TO_DRAW_AGAIN;
            case CHANGE -> STATE_TO_CORRECT;
            case CHECK -> STATE_TO_CHECK;
            case NOTHING -> panel.good ? panel.problems.isEmpty() ? STATE_GOOD : STATE_GOOD_WITH_NOTES : panel.isBad() ? STATE_BAD : STATE_UNCHECKED;
        }));
        state.setClassName(MangaStyles.GOOD, panel.good);
        List<String> lines = new ArrayList<>(panel.problems);
        if (panel.error != null) {
            lines.add(panel.error);
        }
        problems.setText(String.join("\n", lines));
        problems.setVisible(!lines.isEmpty());
        boolean drawn = panel.picture != null;
        accept.setVisible(drawn && !panel.good);
        refine.setVisible(drawn);
        note.setText(T.localized(YOUR_NOTE).formatted(panel.note));
        note.setVisible(!panel.note.isBlank());
        change.setVisible(drawn);
        part.setVisible(drawn && window.drawsParts(panel));
        check.setVisible(drawn);
        monochrome.setVisible(drawn);
        poses.setText(T.localized(POSES) + (panel.figures.isEmpty() ? "" : " (" + panel.figures.size() + ")"));
        back.setVisible(panel.previous != null);
    }

    private void askForPart(int number) {
        ComicPanel panel = window.data().panel(id);
        if (panel == null || panel.picture == null) {
            return;
        }
        String marked = panel.picture;
        new PartDialog(marked, T.localized(PANEL_X).formatted(number), (mask, what) -> {
            try {
                String uuid = window.store().store(mask);
                window.changePanel(id, p -> {
                    // the marks are for the picture they were painted on
                    if (marked.equals(p.picture)) {
                        p.changePart(uuid, what, ComicRunner.newSeed());
                    }
                });
            } catch (Exception e) {
                window.failed(e);
                return;
            }
            window.drawOpenPage();
        }).open();
    }

    private void askForChange() {
        new ChangeDialog(WHAT_TO_CHANGE_HELP, what -> {
            window.changePanel(id, p -> {
                p.redraw(ComicRunner.newSeed());
                p.work = PanelWork.CHANGE;
                p.change = what;
            });
            window.drawOpenPage();
        }).open();
    }
}
