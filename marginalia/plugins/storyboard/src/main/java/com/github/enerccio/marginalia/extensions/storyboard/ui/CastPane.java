package com.github.enerccio.marginalia.extensions.storyboard.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.domain.service.structured.StructuredOutputs;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.marginalia.extensions.storyboard.logic.PromptText;
import com.github.enerccio.marginalia.extensions.storyboard.model.CastEntry;
import com.github.enerccio.marginalia.extensions.storyboard.model.CastKind;
import com.github.enerccio.marginalia.extensions.storyboard.model.Scene;
import com.github.enerccio.marginalia.extensions.storyboard.service.CastAnswer;
import com.github.enerccio.marginalia.extensions.storyboard.service.StoryboardService.Outcome;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;

import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.storyboard.StoryboardLocalization.*;

/** The characters and the places of the book with the look the prompts give them. */
class CastPane extends VerticalLayout {

    private final StoryboardDialog window;
    private final VerticalLayout cards = new VerticalLayout();
    private final Button draft = new Button(T.localized(DRAFT_FROM_THE_SCENE), Solid.WAND_MAGIC_SPARKLES.create(), e -> draft());
    private final Button eye = StoryboardDialog.icon(Solid.EYE, SHOW_THE_REQUEST, this::showRequest);

    CastPane(StoryboardDialog window) {
        this.window = window;
        setSizeFull();
        setPadding(true);
        addClassName(StoryboardStyles.PANE);
        Span help = new Span(T.localized(CAST_HELP));
        help.addClassName(CssStyles.HINT_TEXT);
        draft.setThemeName("primary");
        draft.setTooltipText(T.localized(DRAFT_FROM_THE_SCENE_HELP));
        Button character = new Button(T.localized(ADD_A_CHARACTER), Solid.USER_PLUS.create(), e -> add(CastKind.CHARACTER));
        Button place = new Button(T.localized(ADD_A_PLACE), Solid.LOCATION_DOT.create(), e -> add(CastKind.PLACE));
        cards.setPadding(false);
        add(help, StoryboardDialog.row(draft, eye, character, place), cards);
    }

    private void add(CastKind kind) {
        CastEntry entry = new CastEntry();
        entry.kind = kind;
        window.change(board -> board.cast.add(entry));
        refresh();
    }

    void refresh() {
        boolean free = !window.busy();
        draft.setEnabled(free && window.scene() != null);
        eye.setEnabled(free && window.scene() != null);
        cards.removeAll();
        window.board().cast.forEach(entry -> cards.add(card(entry)));
        cards.setEnabled(free);
    }

    private VerticalLayout card(CastEntry entry) {
        TextField name = new TextField(T.localized(entry.kind == CastKind.PLACE ? PLACE : CHARACTER), entry.name, "");
        name.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                rename(entry.id, e.getOldValue(), e.getValue().strip());
            }
        });
        TextField label = new TextField(T.localized(SHORT_LABEL), entry.label, "");
        label.setWidth("22em");
        label.setTooltipText(T.localized(SHORT_LABEL_HELP));
        label.addValueChangeListener(e -> change(entry.id, target -> target.label = e.getValue()));
        ImageField image = new ImageField(window, T.localized(REFERENCE_IMAGE), entry.image, uuid -> change(entry.id, target -> target.image = uuid));
        Button delete = StoryboardDialog.icon(Solid.TRASH, DELETE, () -> {
            window.change(board -> board.cast.removeIf(other -> other.id.equals(entry.id)));
            window.refresh();
        });
        TextArea look = new TextArea(T.localized(LOOK), entry.look, "");
        look.setWidthFull();
        look.setHelperText(T.localized(LOOK_HELP));
        look.addValueChangeListener(e -> change(entry.id, target -> target.look = e.getValue()));
        VerticalLayout card = new VerticalLayout(StoryboardDialog.row(name, label, image, delete), look);
        card.addClassName(StoryboardStyles.CARD);
        return card;
    }

    private void change(String id, Consumer<CastEntry> change) {
        window.change(board -> {
            CastEntry entry = board.castEntry(id);
            if (entry != null) {
                change.accept(entry);
            }
        });
    }

    private void rename(String id, String old, String name) {
        CastEntry same = PromptText.findExact(window.board().cast, name);
        if (same != null && !same.id.equals(id)) {
            Notification.warning(T.localized(THE_NAME_IS_TAKEN).formatted(name));
            refresh();
            return;
        }
        window.change(board -> {
            CastEntry entry = board.castEntry(id);
            if (entry != null) {
                entry.name = name;
                for (Scene scene : board.scenes) {
                    scene.clips.forEach(clip -> PromptText.rename(clip, old, name));
                    if (scene.undo != null) {
                        scene.undo.forEach(clip -> PromptText.rename(clip, old, name));
                    }
                }
            }
        });
    }

    private void draft() {
        window.run(() -> window.service().castRequest(window.book(), window.board(), window.scene()), text -> {
        }, (request, outcome, text) -> {
            if (outcome != Outcome.COMPLETED) {
                return;
            }
            try {
                CastAnswer answer = StructuredOutputs.parse(text, CastAnswer.class);
                int[] added = new int[1];
                window.change(board -> {
                    added[0] = 0;
                    for (CastAnswer.Entry found : answer.entries()) {
                        String name = found.name().replaceAll("[\\[\\]]", "").strip();
                        if (!name.isEmpty() && PromptText.findExact(board.cast, name) == null) {
                            CastEntry entry = new CastEntry();
                            entry.name = name;
                            entry.kind = found.kind() == null ? CastKind.CHARACTER : found.kind();
                            entry.look = found.look() == null ? "" : found.look().strip();
                            entry.label = found.label() == null ? "" : found.label().strip();
                            board.cast.add(entry);
                            added[0]++;
                        }
                    }
                });
                Notification.success(T.localized(ENTRIES_ADDED).formatted(added[0]));
            } catch (Exception e) {
                window.failed(e);
            }
        }, null);
    }

    private void showRequest() {
        window.showRequest(() -> window.service().castRequest(window.book(), window.board(), window.scene()));
    }
}
