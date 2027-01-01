package com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.ui.widgets.DialogFocus;
import com.github.enerccio.llm.commons.ui.widgets.DialogShortcuts;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.PanelOrder;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.*;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ComicRunner;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ImageBridge;
import com.github.enerccio.marginalia.extensions.mangagenerator.ui.MangaStyles;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.combobox.MultiSelectComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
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
    private final Button check;
    /** Whether the bubble of each text points to somebody: the model says so when it places them. */
    private final List<Checkbox> tails = new ArrayList<>();
    private final Select<ImageBridge.Backend> backend = new Select<>();
    private List<ImageBridge.Backend> shownBackends;
    private String shownDefault;
    private final HorizontalLayout outfits = new HorizontalLayout();
    private final MultiSelectComboBox<ComicCharacter> fromBehind = new MultiSelectComboBox<>(T.localized(SEEN_FROM_BEHIND));

    PanelCard(ComicDialog window, ComicPanel panel, int number) {
        this.window = window;
        this.id = panel.id;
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
        back = new Button(T.localized(PREVIOUS_PICTURE), Solid.ROTATE_LEFT.create(), e -> {
            window.changePanel(id, p -> {
                String current = p.picture;
                if (p.previous != null) {
                    p.newPicture(p.previous);
                    p.previous = current;
                    p.best = null;
                    p.work = PanelWork.NOTHING;
                }
            });
            window.refresh();
        });
        poses = new Button(T.localized(POSES), Solid.PERSON.create(), e -> {
            ComicPanel now = window.data().panel(id);
            if (now != null) {
                new PoseDialog(window, now, T.localized(PANEL_X).formatted(number)).open();
            }
        });
        poses.setTooltipText(T.localized(POSES_TOOLTIP));
        poses.setEnabled(!PanelOrder.seen(window.data(), panel).isEmpty());
        Stream.of(accept, redraw, change, part, poses, check, back).forEach(button -> button.addThemeName("small"));
        HorizontalLayout buttons = new HorizontalLayout(accept, redraw, change, part, poses, check, back);
        buttons.setWrap(true);
        VerticalLayout left = new VerticalLayout(new Span(T.localized(PANEL_X).formatted(number)), picture, state, problems, buttons);
        left.setPadding(false);
        left.setWidth("26em");
        left.setMaxWidth("100%");

        TextArea prompt = new TextArea(T.localized(WHAT_IS_SEEN));
        prompt.setWidthFull();
        prompt.setHelperText(T.localized(WHAT_IS_SEEN_HELP));
        prompt.setValue(panel.prompt);
        prompt.addValueChangeListener(e -> edit(p -> p.changeOrder(e.getValue())));
        MultiSelectComboBox<String> characters = new MultiSelectComboBox<>(T.localized(CHARACTERS));
        LinkedHashSet<String> names = new LinkedHashSet<>(panel.characters);
        window.data().characters.stream().filter(ComicCharacter::isUsable).map(character -> character.name.strip()).forEach(names::add);
        characters.setItems(names);
        characters.setValue(new LinkedHashSet<>(panel.characters));
        characters.addValueChangeListener(e -> edit(p -> {
            // the most important first: the ones that stay keep their order
            List<String> chosen = new ArrayList<>(p.characters.stream().filter(e.getValue()::contains).toList());
            e.getValue().stream().filter(name -> !chosen.contains(name)).forEach(chosen::add);
            p.characters = chosen;
            showOutfits(p);
        }));
        outfits.setWrap(true);
        showOutfits(panel);
        fromBehind.setHelperText(T.localized(SEEN_FROM_BEHIND_HELP));
        fromBehind.setItemLabelGenerator(character -> character.name.strip());
        fromBehind.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                List<String> offered = fromBehind.getListDataView().getItems().map(character -> character.id).toList();
                edit(p -> {
                    // who is not offered now stays: a back view can come later
                    p.fromBehind.removeAll(offered);
                    e.getValue().forEach(character -> p.fromBehind.add(character.id));
                });
            }
        });
        ComboBox<String> place = new ComboBox<>(T.localized(PLACE));
        place.setItems(Stream.concat(window.data().places.stream().map(each -> each.name), Stream.of(panel.place)).filter(name -> !name.isBlank()).distinct().toList());
        place.setClearButtonVisible(true);
        place.setValue(panel.place.isBlank() ? null : panel.place);
        place.addValueChangeListener(e -> edit(p -> p.place = e.getValue() == null ? "" : e.getValue()));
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

        VerticalLayout texts = new VerticalLayout();
        texts.setPadding(false);
        texts.setSpacing(false);
        for (int i = 0; i < panel.texts.size(); i++) {
            texts.add(textRow(panel.texts.get(i), i));
        }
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

    /** A choice for everybody in the panel who has more than one outfit. */
    private void showOutfits(ComicPanel panel) {
        outfits.removeAll();
        for (ComicCharacter character : PanelOrder.seen(window.data(), panel)) {
            if (character.outfits.size() < 2) {
                continue;
            }
            Select<ComicOutfit> outfit = new Select<>();
            outfit.setLabel(T.localized(OUTFIT_OF).formatted(character.name.strip()));
            outfit.setItems(character.outfits);
            outfit.setItemLabelGenerator(each -> each == null ? "" : CastPane.outfitName(each));
            outfit.setValue(panel.outfitOf(character));
            String of = character.id;
            outfit.addValueChangeListener(e -> {
                if (e.getValue() != null) {
                    edit(p -> p.outfits.put(of, e.getValue().id));
                }
            });
            outfits.add(outfit);
        }
        outfits.setVisible(outfits.getComponentCount() > 0);
    }

    private HorizontalLayout textRow(PanelText text, int index) {
        Select<TextKind> kind = new Select<>();
        kind.setItems(TextKind.values());
        kind.setItemLabelGenerator(value -> T.localized(switch (value) {
            case SPEECH -> SPEECH_BUBBLE;
            case THOUGHT -> THOUGHT_BUBBLE;
            case CAPTION -> CAPTION_BOX;
            case SOUND -> SOUND_EFFECT;
        }));
        kind.setValue(text.kind);
        kind.setWidth("9em");
        kind.setAriaLabel(T.localized(KIND_OF_THE_TEXT));
        TextField speaker = new TextField();
        speaker.setPlaceholder(T.localized(SPEAKER));
        speaker.setAriaLabel(T.localized(SPEAKER));
        speaker.setValue(text.speaker);
        speaker.setWidth("8em");
        TextField words = new TextField();
        words.setAriaLabel(T.localized(WORDS));
        words.setPlaceholder(T.localized(WORDS));
        words.setValue(text.text);
        Checkbox tail = new Checkbox(T.localized(POINTS_TO_THE_SPEAKER), text.mouthX != null);
        kind.addValueChangeListener(e -> editText(index, t -> t.kind = e.getValue()));
        speaker.addValueChangeListener(e -> editText(index, t -> t.speaker = e.getValue()));
        words.addValueChangeListener(e -> editText(index, t -> t.text = e.getValue()));
        tails.add(tail);
        tail.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                point(index, e.getValue());
            }
        });
        Button remove = ComicDialog.icon(Solid.TRASH, REMOVE_THE_TEXT, () -> {
            edit(p -> {
                if (index < p.texts.size()) {
                    p.texts.remove(index);
                }
            });
            window.refresh();
        });
        HorizontalLayout row = new HorizontalLayout(kind, speaker, words, tail, remove);
        row.setWidthFull();
        row.setAlignItems(FlexComponent.Alignment.CENTER);
        row.setWrap(true);
        row.expand(words);
        return row;
    }

    private void point(int index, boolean on) {
        editText(index, t -> {
            if (on && t.x == null) {
                t.x = 500;
                t.y = 150;
            }
            t.mouthX = on ? t.x : null;
            t.mouthY = on ? Integer.valueOf(Math.min(1000, t.y + 350)) : null;
        });
    }

    private void edit(Consumer<ComicPanel> edit) {
        window.changePanel(id, edit);
    }

    private void editText(int index, Consumer<PanelText> edit) {
        edit(p -> {
            if (index < p.texts.size()) {
                edit.accept(p.texts.get(index));
            }
        });
        window.refresh();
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
        fromBehind.setItems(backs);
        fromBehind.setValue(backs.stream().filter(panel::isFromBehind).toList());
        fromBehind.setVisible(!backs.isEmpty());
    }

    /** What changes while the work goes on. */
    void show(ComicPanel panel) {
        showFromBehind(panel);
        showBackend(panel);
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
        for (int i = 0; i < Math.min(tails.size(), panel.texts.size()); i++) {
            tails.get(i).setValue(panel.texts.get(i).mouthX != null);
        }
        boolean drawn = panel.picture != null;
        accept.setVisible(drawn && !panel.good);
        change.setVisible(drawn);
        part.setVisible(drawn && window.drawsParts(panel));
        check.setVisible(drawn);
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
        Dialog dialog = new Dialog();
        dialog.setHeaderTitle(T.localized(CORRECT));
        dialog.setWidth("40em");
        dialog.setMaxWidth("96vw");
        TextArea what = new TextArea(T.localized(WHAT_TO_CHANGE));
        what.setWidthFull();
        what.setMinHeight("8em");
        what.setHelperText(T.localized(WHAT_TO_CHANGE_HELP));
        Button send = new Button(T.localized(CORRECT), e -> {
            if (what.getValue().isBlank()) {
                return;
            }
            dialog.close();
            window.changePanel(id, p -> {
                p.redraw(ComicRunner.newSeed());
                p.work = PanelWork.CHANGE;
                p.change = what.getValue().strip();
            });
            window.drawOpenPage();
        });
        send.setThemeName("primary");
        dialog.add(what);
        dialog.getFooter().add(new Button(T.localized(CANCEL), e -> dialog.close()), send);
        DialogFocus.onOpen(dialog, what);
        DialogShortcuts.submitWith(send, what);
        dialog.open();
    }
}
