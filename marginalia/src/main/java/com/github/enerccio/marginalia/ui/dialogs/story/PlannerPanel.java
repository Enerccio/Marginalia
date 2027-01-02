package com.github.enerccio.marginalia.ui.dialogs.story;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.marginalia.MarginaliaCssStyles;
import com.github.enerccio.marginalia.domain.model.PlannedScene;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.CharacterNamesService;
import com.github.enerccio.marginalia.domain.service.GenerationView;
import com.github.enerccio.marginalia.domain.service.PlannerRunService;
import com.github.enerccio.marginalia.domain.service.PlannerService;
import com.github.enerccio.llm.commons.domain.service.run.Runs;
import com.github.enerccio.llm.commons.ui.UIPushGuard;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.UIDetachedException;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.loc.LocalizationKey;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.marginalia.ui.dialogs.CharacterNamesDialog;
import com.github.enerccio.marginalia.ui.widgets.MergeTurnsDialog;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.marginalia.ui.widgets.TurnRow;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.google.gson.JsonObject;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.List;
import java.util.function.Supplier;

/**
 * The Planner, a tab of the story editor: the scenes the author plans to write, a list they fill by hand. <b>+</b> adds a scene (a
 * title and the turn details), the box in front of a scene says it is written, a click on a scene puts its details into the new turn
 * form, the arrows move it, the plus in its row adds a scene under it, the merge button makes one scene of it and the next one
 * ({@link MergeTurnsDialog}), the pen edits it and the trash can deletes it. <b>Import from the branch</b> adds a scene for every
 * part of the branch the book is on. <b>Match character names</b> gives the scenes the exact names of the characters of the book
 * ({@link CharacterNamesDialog}). The list is read again when the scenes change ({@link PlannerService#onChange}), also when
 * a model added one.
 */
@Configurable(preConstruction = true)
public class PlannerPanel extends VerticalLayout {

    /**
     * What the story does with a scene the author clicked.
     */
    public interface Host {

        /**
         * Puts the details of the scene into the new turn form and shows the form.
         *
         * @return false when the story has no form to put it into
         */
        boolean open(PlannedScene scene);

        /**
         * The story that shows the generations of the automatic run as its own (the part streams in), null when it can't: then the
         * run calls {@link #reload()} after each scene.
         */
        default GenerationView generationView() {
            return null;
        }

        /** Draws the story again from the database, after a scene of the automatic run; on the thread of the page. */
        default void reload() {
        }
    }

    @Autowired
    private Localization loc;

    @Autowired
    private PlannerService plannerService;

    @Autowired
    private PlannerRunService plannerRunService;

    @Autowired
    private CharacterNamesService characterNamesService;

    private final Supplier<Manuscript> book;
    private final Host host;
    private final Span summary = new Span();
    private final Button matchNames = new Button();
    private final VerticalLayout list = new VerticalLayout();

    // the book the listener below is registered for
    private String listeningTo;
    private Runnable stopListening;

    /**
     * @param book gives the book the story has open now (the story part loads other books into the same instance)
     */
    public PlannerPanel(Supplier<Manuscript> book, Host host) {
        this.book = book;
        this.host = host;
        setSizeFull();
        setPadding(false);
        setSpacing(false);

        Button add = new Button(loc.getValue(M_L.LABEL_ADD_SCENE), Solid.PLUS.create(), _ -> {
            Manuscript current = book.get();
            if (current != null) {
                new PlannedSceneDialog(loc, loc.getValue(M_L.LABEL_NEW_SCENE), new PlannedScene(), scene ->
                        run(() -> plannerService.add(current, scene))).open();
            }
        });
        add.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        summary.addClassName(CssStyles.TEXT_SECONDARY);
        Button importBranch = new Button(loc.getValue(M_L.LABEL_IMPORT_FROM_BRANCH), Solid.FILE_IMPORT.create(), _ -> confirmImport());
        importBranch.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
        importBranch.setTooltipText(loc.getValue(M_L.HELP_PLANNER_IMPORT_FROM_BRANCH));
        Button writeAutomatically = new Button(loc.getValue(M_L.LABEL_PLANNER_WRITE_AUTOMATICALLY), Solid.FORWARD.create(),
                _ -> writeAutomatically());
        writeAutomatically.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
        writeAutomatically.setTooltipText(loc.getValue(M_L.HELP_PLANNER_WRITE_AUTOMATICALLY));
        matchNames.setText(loc.getValue(M_L.LABEL_MATCH_CHARACTER_NAMES));
        matchNames.setIcon(Solid.USER_CHECK.create());
        matchNames.addClickListener(_ -> matchCharacterNames());
        matchNames.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
        matchNames.setTooltipText(loc.getValue(M_L.HELP_MATCH_CHARACTER_NAMES));
        matchNames.setVisible(false);
        HorizontalLayout bar = new HorizontalLayout(add, importBranch, writeAutomatically, matchNames, summary);
        bar.setWrap(true);
        bar.setAlignItems(FlexComponent.Alignment.CENTER);
        bar.setPadding(true);

        list.setPadding(false);
        list.setSpacing(false);
        list.setWidthFull();
        add(bar, list);
        setFlexGrow(1, list);
        list.addClassName(CssStyles.OVERFLOW_AUTO);

        addDetachListener(_ -> stopListening());
        addAttachListener(_ -> refresh());
    }

    /** Draws the scenes of the book again. */
    public void refresh() {
        Manuscript current = book.get();
        listen(current);
        list.removeAll();
        matchNames.setVisible(false);
        if (current == null) {
            summary.setText("");
            return;
        }
        List<PlannedScene> scenes;
        try {
            scenes = plannerService.list(current);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            return;
        }
        // only with an extension that keeps the characters of the book
        matchNames.setVisible(!scenes.isEmpty() && characterNamesService.isAvailable());
        long done = scenes.stream().filter(PlannedScene::isDone).count();
        summary.setText(scenes.isEmpty() ? "" : loc.getValue(M_L.MSG_PLANNER_SUMMARY).formatted(done, scenes.size()));
        if (scenes.isEmpty()) {
            Span none = new Span(loc.getValue(M_L.MSG_PLANNER_NONE));
            none.addClassNames(CssStyles.HINT_TEXT, CssStyles.PRE_WRAP);
            Div hint = new Div(none);
            list.add(hint);
            return;
        }
        for (int i = 0; i < scenes.size(); i++) {
            list.add(row(current, scenes.get(i), i < scenes.size() - 1 ? scenes.get(i + 1) : null, i));
        }
    }

    /**
     * @param next the scene after this one, null for the last scene
     */
    private Component row(Manuscript current, PlannedScene scene, PlannedScene next, int index) {
        Span title = new Span(scene.getTitle());
        title.addClassNames(CssStyles.TEXT_BOLD, CssStyles.WRAP_ANYWHERE);
        Div content = new Div(title);
        String detail = StringUtils.firstNonBlank(scene.getInstructions(), scene.getSceneSetting());
        if (StringUtils.isNotBlank(detail)) {
            Div text = new Div(new Span(detail));
            text.addClassName(MarginaliaCssStyles.PLANNER_SCENE_TEXT);
            content.add(text);
        }
        String doneTooltip = loc.getValue(scene.isDone() ? M_L.LABEL_MARK_NOT_DONE : M_L.LABEL_MARK_DONE);
        return TurnRow.builder(content)
                .done(scene.isDone(), doneTooltip, value -> run(() -> plannerService.setDone(current, scene.getUuid(), value)))
                .onClick(loc.getValue(M_L.LABEL_USE_IN_NEXT_TURN), () -> {
                    if (!host.open(scene)) {
                        Notification.warning(loc.getValue(M_L.MSG_PLANNER_NO_TURN_FORM));
                    }
                })
                .moveUp(action(L.LABEL_MOVE_UP, index > 0, () -> run(() -> plannerService.move(current, scene.getUuid(), -1))))
                .moveDown(action(L.LABEL_MOVE_DOWN, next != null, () -> run(() -> plannerService.move(current, scene.getUuid(), 1))))
                .insert(action(M_L.LABEL_INSERT_SCENE_BELOW, true, () -> new PlannedSceneDialog(loc, loc.getValue(M_L.LABEL_NEW_SCENE),
                        new PlannedScene(), added -> run(() -> plannerService.insert(current, scene.getUuid(), added))).open()))
                .merge(action(M_L.LABEL_MERGE_WITH_NEXT_SCENE, next != null, () -> merge(current, scene, next)))
                .edit(action(L.LABEL_EDIT, true, () -> new PlannedSceneDialog(loc, loc.getValue(M_L.LABEL_EDIT_SCENE), scene,
                        changed -> run(() -> plannerService.update(current, changed))).open()))
                .delete(action(L.LABEL_DELETE, true, () -> confirmDelete(current, scene)))
                .build();
    }

    private TurnRow.Action action(LocalizationKey tooltip, boolean enabled, Runnable run) {
        return new TurnRow.Action(loc.getValue(tooltip), enabled, run);
    }

    private void confirmDelete(Manuscript current, PlannedScene scene) {
        ConfirmDialog confirm = new ConfirmDialog();
        confirm.setHeader(loc.getValue(L.LABEL_DELETE));
        confirm.setText(loc.getValue(M_L.MSG_PLANNER_DELETE_CONFIRM).formatted(scene.getTitle()));
        confirm.setCancelable(true);
        confirm.setConfirmText(loc.getValue(L.LABEL_DELETE));
        confirm.setConfirmButtonTheme("error primary");
        confirm.addConfirmListener(_ -> run(() -> plannerService.delete(current, scene.getUuid())));
        confirm.open();
    }

    /** Shows the two scenes joined, for the author to edit, and makes one scene of them. */
    private void merge(Manuscript current, PlannedScene scene, PlannedScene next) {
        new MergeTurnsDialog(loc, loc.getValue(M_L.LABEL_MERGE_WITH_NEXT_SCENE), toTurn(scene), toTurn(next), PlannerService.MAX_TITLE_LENGTH,
                merged -> run(() -> plannerService.merge(current, scene.getUuid(), next.getUuid(), new PlannedScene(merged.title(),
                        merged.sceneSetting(), merged.povCharacter(), merged.presentCharacters(), merged.instructions())))).open();
    }

    private static MergeTurnsDialog.Turn toTurn(PlannedScene scene) {
        return new MergeTurnsDialog.Turn(StringUtils.defaultString(scene.getTitle()), scene.getSceneSetting(), scene.getPovCharacter(),
                scene.getPresentCharacters(), scene.getInstructions());
    }

    /**
     * The automatic run: the dialog asks how many of the scenes that are not done and the summaries, the run writes them on the server
     * ({@link PlannerRunService}) and the panel of the runs shows it.
     */
    private void writeAutomatically() {
        Manuscript current = book.get();
        if (current == null) {
            return;
        }
        int open;
        try {
            plannerRunService.checkCanStart(current);
            open = (int) plannerService.list(current).stream().filter(scene -> !scene.isDone()).count();
        } catch (IllegalArgumentException | IllegalStateException e) {
            Notification.warning(e.getMessage());
            return;
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            return;
        }
        new PlannerRunDialog(loc, open, options -> {
            UI ui = UI.getCurrent();
            try {
                plannerRunService.start(current, options, display(ui));
            } catch (IllegalArgumentException | IllegalStateException e) {
                Notification.warning(e.getMessage());
                return false;
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
                return false;
            }
            Notification.success(loc.getValue(M_L.MSG_PLANNER_RUN_STARTED).formatted(Math.min(options.scenes(), open)));
            return true;
        }).open();
    }

    /** A model changes the characters of the scenes to the exact names of the characters of the book, the author picks the changes. */
    private void matchCharacterNames() {
        Manuscript current = book.get();
        if (current == null) {
            return;
        }
        try {
            List<CharacterNamesService.Scene> scenes = plannerService.list(current).stream().map(scene -> new CharacterNamesService.Scene(
                    scene.getUuid(), scene.getTitle(), scene.getPovCharacter(), scene.getPresentCharacters())).toList();
            CharacterNamesDialog.open(loc, current, scenes, null, changes -> plannerService.changeCharacters(current, changes));
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /** Where the automatic run shows itself: the story of the host, the page of the click. */
    private PlannerRunService.Display display(UI ui) {
        return new PlannerRunService.Display() {
            @Override
            public GenerationView view() {
                return host.generationView();
            }

            @Override
            public Object page() {
                return ui;
            }

            @Override
            public void sceneWritten() {
                if (host.generationView() == null) {
                    inPage(ui, host::reload);
                }
            }

            @Override
            public void ended(Runs.Outcome outcome, String message) {
                inPage(ui, () -> {
                    switch (outcome) {
                        case FINISHED -> Notification.success(message);
                        case STOPPED -> Notification.warning(message);
                        case FAILED -> Notification.error(message);
                    }
                });
            }
        };
    }

    /** Runs the change in the page, when it is still there. */
    private static void inPage(UI ui, Runnable change) {
        if (ui == null) {
            return;
        }
        try {
            ui.access(() -> {
                change.run();
                UIPushGuard.push(ui);
            });
        } catch (UIDetachedException e) {
            // the page is gone
        }
    }

    private void confirmImport() {
        Manuscript current = book.get();
        if (current == null) {
            return;
        }
        ConfirmDialog confirm = new ConfirmDialog();
        confirm.setHeader(loc.getValue(M_L.LABEL_IMPORT_FROM_BRANCH));
        confirm.setText(loc.getValue(M_L.MSG_PLANNER_IMPORT_CONFIRM));
        confirm.setCancelable(true);
        confirm.setConfirmText(loc.getValue(M_L.LABEL_IMPORT));
        confirm.addConfirmListener(_ -> run(() -> {
            int added = plannerService.importBranch(current);
            if (added == 0) {
                Notification.warning(loc.getValue(M_L.MSG_PLANNER_IMPORT_NONE));
            } else {
                Notification.success(loc.getValue(M_L.MSG_PLANNER_IMPORTED).formatted(added));
            }
        }));
        confirm.open();
    }

    /**
     * Runs a change of the scenes; the list is drawn again by the listener of the service.
     *
     * @return false when the change failed (the reason is shown)
     */
    private boolean run(Change change) {
        try {
            change.run();
            return true;
        } catch (IllegalArgumentException | IllegalStateException e) {
            Notification.warning(e.getMessage());
            refresh();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            refresh();
        }
        return false;
    }

    private interface Change {
        void run() throws Exception;
    }

    // --- the changes made by someone else (a model) ---

    private void listen(Manuscript current) {
        String uuid = current == null ? null : current.getUuid();
        if (StringUtils.equals(uuid, listeningTo)) {
            return;
        }
        stopListening();
        if (current != null) {
            listeningTo = uuid;
            stopListening = plannerService.onChange(current, () -> UIUtils.accessComponent(this, this::refresh));
        }
    }

    private void stopListening() {
        if (stopListening != null) {
            stopListening.run();
        }
        stopListening = null;
        listeningTo = null;
    }

    /**
     * The state {@code NewTurnForm#restoreState} takes: the four fields of the turn details, marked as typed by the author so that
     * opening the form does not replace them with the ones of the last part.
     */
    public static JsonObject toFormState(PlannedScene scene) {
        JsonObject state = new JsonObject();
        state.addProperty("scene", StringUtils.defaultString(scene.getSceneSetting()));
        state.addProperty("pov", StringUtils.defaultString(scene.getPovCharacter()));
        state.addProperty("present", StringUtils.defaultString(scene.getPresentCharacters()));
        state.addProperty("instructions", StringUtils.defaultString(scene.getInstructions()));
        state.addProperty("narrativePov", StringUtils.defaultString(scene.getNarrativePov()));
        state.addProperty("edited", true);
        return state;
    }
}
