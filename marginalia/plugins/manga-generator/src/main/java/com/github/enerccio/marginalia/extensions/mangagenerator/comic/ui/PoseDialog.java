package com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.ui.widgets.ResourceStreamHandler;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.PanelOrder;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.Poses;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.*;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicFigure.Facing;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicFigure.Joint;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ComicRunner;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.PosePlanner;
import com.github.enerccio.marginalia.extensions.mangagenerator.ui.MangaStyles;
import com.google.gson.Gson;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.dom.Element;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/** Places the characters of a panel as stick figures. The figures live in the browser while they are dragged; every button reads them, changes them and shows them again. */
class PoseDialog extends Dialog {

    private static final double STEP = 1.12;
    /** The height of the canvas inside the frame, in points. */
    private static final int HEIGHT = 720;

    private final ComicDialog window;
    private final String panelId;
    private final double ratio;
    private final List<ComicCharacter> seen;
    private final Gson gson = new Gson();
    private final Div view = new Div();
    private final VerticalLayout people = new VerticalLayout();
    private final Button suggest;

    PoseDialog(ComicDialog window, ComicPanel panel, String label) {
        this.window = window;
        this.panelId = panel.id;
        this.ratio = ComicRunner.ratio(window.data(), panel, window.service().settings());
        this.seen = PanelOrder.seen(window.data(), panel);
        setHeaderTitle(T.localized(POSES) + " · " + label);
        setWidth("min(96vw, 64em)");
        Span help = new Span(T.localized(POSES_HELP));
        help.addClassName(CssStyles.HINT_TEXT);
        view.addClassName(MangaStyles.POSE);
        if (panel.picture != null) {
            Image image = new Image();
            image.setAlt(label);
            image.getElement().setAttribute("src", new ResourceStreamHandler(panel.picture));
            view.add(image);
        }
        Element canvas = new Element("canvas");
        canvas.setAttribute("width", String.valueOf(Math.round(HEIGHT * ratio * (1 + 2 * PoseCanvas.MARGIN))));
        canvas.setAttribute("height", String.valueOf(Math.round(HEIGHT * (1 + 2 * PoseCanvas.MARGIN))));
        view.getElement().appendChild(canvas);
        people.setPadding(false);
        people.setSpacing(false);

        suggest = new Button(T.localized(SUGGEST_POSES), Solid.WAND_MAGIC_SPARKLES.create(), e -> suggest());
        suggest.setTooltipText(T.localized(SUGGEST_POSES_HELP));
        suggest.addThemeName("small");
        suggest.setEnabled(!window.busy());
        VerticalLayout content = new VerticalLayout(help, view, suggest, people);
        content.setPadding(false);
        add(content);
        Button none = new Button(T.localized(WITHOUT_POSES), e -> save(List.of(), false));
        none.setThemeName("tertiary");
        none.setVisible(!panel.figures.isEmpty());
        Button keep = new Button(T.localized(SAVE), e -> read(figures -> save(figures, false)));
        Button draw = new Button(T.localized(SAVE_AND_DRAW), e -> read(figures -> save(figures, true)));
        draw.setThemeName("primary");
        getFooter().add(none, new Button(T.localized(CANCEL), e -> close()), keep, draw);

        List<ComicFigure> known = PanelOrder.figures(window.data(), panel);
        List<ComicFigure> figures = known.isEmpty() ? PosePlanner.standing(window.data(), panel, ratio) : known;
        Map<String, String> names = seen.stream().collect(Collectors.toMap(character -> character.id, character -> character.name.strip()));
        view.getElement().executeJs(PoseCanvas.START, view.getElement(), gson.toJson(figures), gson.toJson(names), String.join(",", PoseCanvas.COLOURS), PoseCanvas.MARGIN);
        showPeople(figures);
    }

    /** What the browser has now. */
    private void read(Consumer<List<ComicFigure>> then) {
        view.getElement().executeJs(PoseCanvas.READ, view.getElement()).then(String.class, json -> {
            ComicFigure[] figures = gson.fromJson(json, ComicFigure[].class);
            then.accept(new ArrayList<>(Arrays.stream(figures).filter(figure -> figure != null && figure.isComplete()).toList()));
        });
    }

    private void show(List<ComicFigure> figures) {
        view.getElement().executeJs(PoseCanvas.SHOW, view.getElement(), gson.toJson(figures));
        showPeople(figures);
    }

    private void changeOne(String character, Consumer<ComicFigure> change) {
        read(figures -> {
            figures.stream().filter(figure -> figure.character.equals(character)).forEach(change);
            show(figures);
        });
    }

    /** Who has a figure, and the choices in their lines. */
    private List<String> shownPeople;
    private final Map<String, Select<Facing>> facings = new HashMap<>();
    private final List<Select<Posture>> postures = new ArrayList<>();

    /** A line for everybody in the panel. */
    private void showPeople(List<ComicFigure> figures) {
        List<String> placed = figures.stream().map(figure -> figure.character).sorted().toList();
        if (placed.equals(shownPeople)) {
            figures.stream().filter(figure -> facings.containsKey(figure.character)).forEach(figure -> facings.get(figure.character).setValue(figure.facing));
            postures.forEach(Select::clear);
            return;
        }
        shownPeople = placed;
        facings.clear();
        postures.clear();
        people.removeAll();
        for (ComicCharacter character : seen) {
            ComicFigure figure = figures.stream().filter(each -> each.character.equals(character.id)).findFirst().orElse(null);
            Span name = new Span(character.name.strip());
            name.setWidth("9em");
            HorizontalLayout row = new HorizontalLayout(name);
            row.setAlignItems(FlexComponent.Alignment.CENTER);
            row.setWrap(true);
            if (figure == null) {
                row.add(small(new Button(T.localized(ADD_A_FIGURE), Solid.PLUS.create(), e -> read(now -> {
                    now.add(Poses.figure(character.id, Posture.STANDING, Facing.FRONT, 500, 200, 780, ratio));
                    show(now);
                }))));
                people.add(row);
                continue;
            }
            Select<Posture> posture = new Select<>();
            postures.add(posture);
            posture.setItems(Posture.values());
            posture.setItemLabelGenerator(value -> value == null ? "" : name(value));
            posture.setPlaceholder(T.localized(START_FROM_A_POSTURE));
            posture.setAriaLabel(T.localized(START_FROM_A_POSTURE));
            posture.addValueChangeListener(e -> {
                if (e.getValue() != null) {
                    changeOne(character.id, each -> each.joints = Poses.figure(each.character, e.getValue(), each.facing, each.at(Joint.NECK)[0], each.at(Joint.NECK)[1],
                            Poses.height(each, ratio), ratio).joints);
                }
            });
            Select<Facing> facing = new Select<>();
            facings.put(character.id, facing);
            facing.setItems(Facing.values());
            facing.setItemLabelGenerator(value -> value == null ? "" : name(value));
            facing.setValue(figure.facing);
            facing.setAriaLabel(T.localized(LOOKS_TO));
            facing.setTooltipText(T.localized(LOOKS_TO));
            facing.addValueChangeListener(e -> {
                if (e.getValue() != null && e.isFromClient()) {
                    changeOne(character.id, each -> each.facing = e.getValue());
                }
            });
            row.add(posture, facing, ComicDialog.icon(Solid.MAGNIFYING_GLASS_PLUS, LARGER, () -> changeOne(character.id, each -> Poses.scale(each, STEP))),
                    ComicDialog.icon(Solid.MAGNIFYING_GLASS_MINUS, SMALLER, () -> changeOne(character.id, each -> Poses.scale(each, 1 / STEP))),
                    ComicDialog.icon(Solid.LEFT_RIGHT, TURN_TO_THE_OTHER_SIDE, () -> changeOne(character.id, Poses::mirror)),
                    ComicDialog.icon(Solid.TRASH, REMOVE_THE_FIGURE, () -> read(now -> {
                        now.removeIf(each -> each.character.equals(character.id));
                        show(now);
                    })));
            people.add(row);
        }
    }

    private static Button small(Button button) {
        button.setThemeName("tertiary small");
        return button;
    }

    private static String name(Posture posture) {
        return T.localized(switch (posture) {
            case STANDING -> POSTURE_STANDING;
            case WALKING -> POSTURE_WALKING;
            case SITTING -> POSTURE_SITTING;
            case KNEELING -> POSTURE_KNEELING;
            case CROUCHING -> POSTURE_CROUCHING;
            case LYING -> POSTURE_LYING;
        });
    }

    private static String name(Facing facing) {
        return T.localized(switch (facing) {
            case FRONT -> FACING_FRONT;
            case FRONT_LEFT -> FACING_FRONT_LEFT;
            case LEFT -> FACING_LEFT;
            case BACK_LEFT -> FACING_BACK_LEFT;
            case BACK -> FACING_BACK;
            case BACK_RIGHT -> FACING_BACK_RIGHT;
            case RIGHT -> FACING_RIGHT;
            case FRONT_RIGHT -> FACING_FRONT_RIGHT;
        });
    }

    /** The model works on the thread of the window's runs; the figures come when it is done, if this window is still open. */
    private void suggest() {
        UI ui = UI.getCurrent();
        suggest.setEnabled(false);
        window.start((runner, _) -> {
            try {
                List<ComicFigure> figures = runner.suggestPoses(panelId);
                ui.access(() -> {
                    if (isOpened() && !figures.isEmpty()) {
                        show(figures);
                    }
                });
            } finally {
                ui.access(() -> suggest.setEnabled(true));
            }
        }, false);
    }

    private void save(List<ComicFigure> figures, boolean draw) {
        close();
        window.changePanel(panelId, panel -> {
            panel.place(figures);
            if (draw) {
                panel.redraw(ComicRunner.newSeed());
            }
        });
        if (draw) {
            window.drawOpenPage();
        } else {
            window.refresh();
        }
    }
}
