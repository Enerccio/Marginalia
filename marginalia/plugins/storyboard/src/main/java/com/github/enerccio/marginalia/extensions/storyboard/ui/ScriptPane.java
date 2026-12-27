package com.github.enerccio.marginalia.extensions.storyboard.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.marginalia.extensions.storyboard.StoryboardExtension;
import com.github.enerccio.marginalia.extensions.storyboard.logic.PartLinks;
import com.github.enerccio.marginalia.extensions.storyboard.logic.PartLinks.Found;
import com.github.enerccio.marginalia.extensions.storyboard.logic.PartLinks.State;
import com.github.enerccio.marginalia.extensions.storyboard.model.Scene;
import com.github.enerccio.marginalia.extensions.storyboard.service.StoryboardService;
import com.github.enerccio.marginalia.extensions.storyboard.service.StoryboardService.Outcome;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;

import static com.github.enerccio.marginalia.extensions.storyboard.StoryboardLocalization.*;

/** The parts and the description of a scene, and its script. */
class ScriptPane extends VerticalLayout {

    private final StoryboardDialog window;
    private final Span empty = new Span(T.localized(NO_SCENE_YET));
    private final TextField title = new TextField(T.localized(TITLE));
    private final IntegerField from = new IntegerField(T.localized(FROM_PART));
    private final IntegerField to = new IntegerField(T.localized(TO_PART));
    private final IntegerField before = new IntegerField(T.localized(CONTEXT_BEFORE));
    private final IntegerField after = new IntegerField(T.localized(CONTEXT_AFTER));
    private final TextArea description = new TextArea(T.localized(DESCRIPTION));
    private final Span changed = new Span();
    private final Button fits = new Button(T.localized(IT_STILL_FITS), e -> stillFits());
    private final HorizontalLayout marks = new HorizontalLayout(changed, fits);
    private final TextArea script = new TextArea(T.localized(SCRIPT));
    private final Button write = new Button(T.localized(WRITE_THE_SCRIPT), Solid.WAND_MAGIC_SPARKLES.create(), e -> write());
    private final Button eye = StoryboardDialog.icon(Solid.EYE, SHOW_THE_REQUEST, this::showRequest);
    private final VerticalLayout content;

    ScriptPane(StoryboardDialog window) {
        this.window = window;
        setSizeFull();
        setPadding(false);
        addClassName(StoryboardStyles.PANE);
        empty.addClassName(CssStyles.HINT_TEXT);

        title.setWidth("20em");
        title.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                window.changeScene(scene -> scene.title = e.getValue().strip());
                window.refreshSceneNames();
            }
        });
        for (IntegerField field : List.of(from, to)) {
            field.setMin(1);
            field.setStepButtonsVisible(true);
            field.setWidth("9em");
            field.addValueChangeListener(e -> {
                if (e.isFromClient()) {
                    range(field == from);
                }
            });
        }
        number(before, (scene, value) -> scene.contextBefore = value);
        number(after, (scene, value) -> scene.contextAfter = value);
        description.setWidthFull();
        description.setMinHeight("5em");
        description.setHelperText(T.localized(DESCRIPTION_HELP));
        description.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                window.changeScene(scene -> scene.description = e.getValue());
            }
        });
        changed.addClassName(StoryboardStyles.MARK);
        fits.setThemeName("tertiary small");
        fits.setTooltipText(T.localized(IT_STILL_FITS_HELP));
        marks.setAlignItems(Alignment.CENTER);
        script.setWidthFull();
        script.setMinHeight("20em");
        script.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                window.changeScene(scene -> scene.script = e.getValue());
            }
        });
        write.setThemeName("primary");
        content = new VerticalLayout(StoryboardDialog.row(title, from, to, before, after), description, StoryboardDialog.row(write, eye), marks, script);
        content.setWidthFull();
        add(empty, content);
    }

    private void number(IntegerField field, BiConsumer<Scene, Integer> setter) {
        field.setMin(0);
        field.setStepButtonsVisible(true);
        field.setWidth("9em");
        field.setTooltipText(T.localized(CONTEXT_HELP));
        field.addValueChangeListener(e -> {
            if (e.isFromClient() && e.getValue() != null && e.getValue() >= 0) {
                window.changeScene(scene -> setter.accept(scene, e.getValue()));
            }
        });
    }

    private List<PartLinks.Part> parts() {
        try {
            return StoryboardService.parts(window.service().branch(window.book()));
        } catch (Exception e) {
            window.failed(e);
            return List.of();
        }
    }

    private void range(boolean first) {
        int start = from.getValue() == null ? to.getValue() == null ? 1 : to.getValue() : from.getValue();
        int end = to.getValue() == null ? start : to.getValue();
        if (start > end) {
            // the other end follows the one that was changed
            start = first ? start : end;
            end = start;
        }
        List<PartLinks.Part> parts = parts();
        int a = Math.max(1, start);
        int z = end;
        window.changeScene(scene -> scene.parts = PartLinks.link(parts, a, z));
        refresh();
    }

    private void stillFits() {
        range(true);
    }

    void refresh() {
        Scene scene = window.scene();
        empty.setVisible(scene == null);
        content.setVisible(scene != null);
        if (scene == null) {
            return;
        }
        boolean free = !window.busy();
        title.setValue(scene.title);
        before.setValue(scene.contextBefore);
        after.setValue(scene.contextAfter);
        description.setValue(scene.description);
        List<PartLinks.Part> parts = parts();
        List<Found> found = PartLinks.find(parts, scene.parts);
        List<Integer> numbers = found.stream().map(Found::number).filter(number -> number > 0).toList();
        from.setValue(numbers.isEmpty() ? null : numbers.stream().min(Integer::compare).get());
        to.setValue(numbers.isEmpty() ? null : numbers.stream().max(Integer::compare).get());
        String count = T.localized(PARTS_IN_THE_STORY).formatted(parts.size());
        from.setTooltipText(count);
        to.setTooltipText(count);
        if (free) {
            script.setValue(scene.script);
        }
        String text = "";
        if (!scene.script.isBlank()) {
            text = mark(found, State.CHANGED, PARTS_CHANGED) + mark(found, State.GUESSED, PARTS_TO_CHECK);
            text += found.stream().anyMatch(f -> f.state() == State.MISSING) ? T.localized(PARTS_ARE_GONE) : "";
        }
        changed.setText(text);
        marks.setVisible(!text.isBlank());
        for (com.vaadin.flow.component.HasEnabled component : List.<com.vaadin.flow.component.HasEnabled>of(title, from, to, before, after, description, write, eye, fits)) {
            component.setEnabled(free);
        }
        script.setReadOnly(!free);
    }

    private static String mark(List<Found> found, State state, String text) {
        String numbers = found.stream().filter(f -> f.state() == state).map(f -> String.valueOf(f.number())).collect(Collectors.joining(", "));
        return numbers.isEmpty() ? "" : T.localized(text).formatted(numbers) + " ";
    }

    private void write() {
        Scene scene = window.scene();
        String old = scene.script;
        Runnable start = () -> window.run(() -> window.service().scriptRequest(window.book(), window.board(), scene), script::setValue, (request, outcome, text) -> {
            // a script that was stopped is kept only when there was none
            if (!text.isBlank() && (outcome == Outcome.COMPLETED || old.isBlank())) {
                window.changeScene(target -> {
                    target.script = text.strip();
                    target.parts = request.parts();
                });
            }
        }, StoryboardExtension.NOTIFY_SCRIPT);
        if (old.isBlank()) {
            start.run();
        } else {
            com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog.show(T.localized(REPLACE_THE_SCRIPT), start);
        }
    }

    private void showRequest() {
        window.showRequest(() -> window.service().scriptRequest(window.book(), window.board(), window.scene()));
    }
}
