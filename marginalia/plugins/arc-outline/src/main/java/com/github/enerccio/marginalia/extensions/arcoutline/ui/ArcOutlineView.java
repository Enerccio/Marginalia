package com.github.enerccio.marginalia.extensions.arcoutline.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.marginalia.domain.components.TurnInput;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.extensions.arcoutline.model.*;
import com.github.enerccio.marginalia.extensions.arcoutline.service.ArcOutlineService;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;
import com.github.enerccio.marginalia.ui.dialogs.story.ImpersonateDialog;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.*;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.contextmenu.ContextMenu;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.markdown.Markdown;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.popover.Popover;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.arcoutline.ArcOutlineLocalization.*;

/**
 * The Arcs tab of the story sidebar: the arcs of the book with their chapters, colored by their state. The outline is
 * kept in memory while the tab is open and stored in the book after every change.
 */
@Configurable(preConstruction = true)
public class ArcOutlineView extends VerticalLayout {

    @Autowired
    private Localization loc;

    /**
     * The story the tab is in: the new turn form, where the drafted instructions go, and the parts, which the arcs and chapters
     * are linked to.
     */
    public interface StoryTarget {

        /**
         * @return what the author typed into the new turn form, {@code null} when it is not there
         */
        TurnInput turn();

        /**
         * Puts the instructions into the new turn form and shows it.
         *
         * @return false when the story has no such form
         */
        boolean put(String instructions);

        /**
         * Finds the part of the story that is the most visible on the screen.
         *
         * @param then gets its place in the active branch as the outline of the story numbers it (from 1), null when there is
         *             none; called later, from the UI
         */
        void visiblePart(Consumer<Integer> then);

        /**
         * Scrolls the story to the part and shows the story.
         *
         * @param order the place of the part in the active branch, from 1
         * @return false when the branch has no such part
         */
        boolean showPart(int order);

        /**
         * Shows the story again as it is stored, after its text was changed (the chapter headings).
         */
        void reloadStory();
    }

    private final ArcOutlineService service;
    private final Manuscript manuscript;
    private final StoryTarget storyTarget;
    private ArcOutline outline;
    /** Removes the listener that reads the outline again when a command changes it, set while the view is attached. */
    private Runnable changeRegistration;
    /**
     * Uuids of the arcs whose chapters are hidden; kept here because the list is rebuilt after every change.
     */
    private final Set<String> collapsed = new HashSet<>();
    /**
     * Uuids of the chapters whose note is shown under the description.
     */
    private final Set<String> notesShown = new HashSet<>();

    private final Div list = new Div();

    public ArcOutlineView(Manuscript manuscript, ArcOutlineService service) {
        this(manuscript, service, null);
    }

    /**
     * @param storyTarget the story the tab is in: where the instructions drafted from the current chapter go (without it that button is
     *                    hidden) and what the parts linked to arcs and chapters are shown in
     */
    public ArcOutlineView(Manuscript manuscript, ArcOutlineService service, StoryTarget storyTarget) {
        this.manuscript = manuscript;
        this.service = service;
        this.storyTarget = storyTarget;
        this.outline = loadOutline();

        setSizeFull();
        // the list goes to the edges of the tab, the button above it keeps its padding
        setPadding(false);
        buildUI();
        refresh();
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        super.onAttach(attachEvent);
        if (!attachEvent.isInitialAttach()) {
            // a detached view hears of no change (a minimized tab, a dock that was arranged anew): what was stored meanwhile, by a
            // command of the plot wizard or of an agent, is read again
            outline = loadOutline();
            refresh();
        }
        // a command (the command bar, an agent) stores the outline behind the back of the view, which keeps it in memory
        changeRegistration = service.onChange(manuscript, () -> UIUtils.accessComponent(this, () -> {
            outline = loadOutline();
            refresh();
        }));
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        if (changeRegistration != null) {
            changeRegistration.run();
            changeRegistration = null;
        }
        super.onDetach(detachEvent);
    }

    private ArcOutline loadOutline() {
        try {
            // the story view keeps the book it was opened with, the outline may have been saved since
            return service.load(manuscript);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            return service.read(manuscript);
        }
    }

    private void buildUI() {
        Button addArc = new Button(T.localized(ADD_NEW_ARC), Solid.PLUS.create(), _ -> {
            Arc arc = new Arc();
            new OutlineNodeDialog(T.localized(NEW_ARC), arc, storyTarget, () -> {
                outline.add(arc);
                persist();
            }).open();
        });
        addArc.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        // the wand: a new arc from the specification, one summarizing the written story, or a talk about the plot
        Button generate = new Button(Solid.WAND_MAGIC_SPARKLES.create());
        generate.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
        generate.setAriaLabel(T.localized(GENERATE_AN_ARC));
        generate.setTooltipText(T.localized(GENERATE_AN_ARC));
        ContextMenu generateMenu = new ContextMenu(generate);
        generateMenu.setOpenOnClick(true);
        generateMenu.addItem(UIUtils.menuItemWithIcon(Solid.WAND_MAGIC_SPARKLES.create(), T.localized(GENERATE_AN_ARC)), _ ->
                new ArcGeneratorDialog(service, manuscript, outline, this::addGenerated).open());
        generateMenu.addItem(UIUtils.menuItemWithIcon(Solid.FILE_IMPORT.create(), T.localized(IMPORT_FROM_STORY)), _ -> importFromStory());
        generateMenu.addItem(UIUtils.menuItemWithIcon(Solid.COMMENTS.create(), T.localized(DEVELOP_THE_PLOT)), _ ->
                new PlotWizardDialog(service, manuscript, () -> outline, this::addGenerated).open());
        generateMenu.addItem(UIUtils.menuItemWithIcon(Solid.HEADING.create(), T.localized(CHAPTER_HEADINGS_IN_THE_TEXT)), _ ->
                new ChapterHeadingsDialog(service, manuscript, outline, storyTarget == null ? null : storyTarget::reloadStory).open());

        HorizontalLayout buttons = new HorizontalLayout(addArc, generate);
        if (storyTarget != null) {
            // the model drafts the instructions of the next turn from the chapter the story is at
            Button draft = new Button(Solid.PEN_FANCY.create());
            draft.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
            draft.setAriaLabel(T.localized(DRAFT_THE_INSTRUCTIONS));
            draft.setTooltipText(T.localized(DRAFT_THE_INSTRUCTIONS));
            draft.addClickListener(_ -> draftInstructions());
            buttons.add(draft);
        }
        buttons.setAlignItems(Alignment.CENTER);
        buttons.setPadding(true);

        list.addClassName(ArcOutlineStyles.LIST);
        add(buttons, list);
        setFlexGrow(1, list);
    }

    /**
     * Opens the dialog that drafts the instructions of the next turn from the data of the current chapter.
     */
    private void draftInstructions() {
        String chapter;
        try {
            // the outline as it is now, a command may have changed it
            chapter = service.currentChapterText(manuscript);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            return;
        }
        if (chapter == null) {
            Notification.warning(T.localized(THERE_IS_NO_CURRENT_CHAPTER));
            return;
        }
        ImpersonateDialog.open(manuscript, storyTarget.turn(), chapter, text -> {
            if (!storyTarget.put(text)) {
                Notification.warning(T.localized(THE_STORY_HAS_NO_PLACE));
            }
        });
    }

    private void addGenerated(Arc arc) {
        outline.add(arc);
        persist();
    }

    /**
     * Opens the dialog that summarizes messages of the active branch of the book as an arc.
     */
    private void importFromStory() {
        List<ArcOutlineService.StoryMessage> messages;
        try {
            // the branch as it is now, it may have been changed since the story was opened
            messages = service.activeBranch(manuscript);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            return;
        }
        if (messages.isEmpty()) {
            Notification.warning(T.localized(THE_ACTIVE_BRANCH_HAS_NO_TEXT));
            return;
        }
        new StoryImportDialog(service, manuscript, outline, messages, this::addGenerated).open();
    }

    private void refresh() {
        list.removeAll();
        if (outline.arcs().isEmpty()) {
            Div empty = new Div(new Span(T.localized(THERE_ARE_NO_ARCS_YET)));
            empty.addClassName(ArcOutlineStyles.EMPTY);
            list.add(empty);
            return;
        }
        for (Arc arc : outline.arcs()) {
            list.add(createArcCard(arc));
            if (!collapsed.contains(arc.getUuid())) {
                arc.getChapters().forEach(chapter -> list.add(createChapterCard(arc, chapter)));
            }
        }
    }

    /**
     * Stores the outline after a change and shows it.
     */
    private void persist() {
        try {
            service.save(manuscript, outline);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
        refresh();
    }

    private Component createArcCard(Arc arc) {
        boolean isCollapsed = collapsed.contains(arc.getUuid());
        Button toggle = iconButton((isCollapsed ? Solid.CHEVRON_DOWN : Solid.CHEVRON_UP).create(),
                isCollapsed ? T.localized(SHOW_CHAPTERS) : T.localized(HIDE_CHAPTERS), _ -> {
                    if (!collapsed.remove(arc.getUuid())) {
                        collapsed.add(arc.getUuid());
                    }
                    refresh();
                });

        Button up = iconButton(Solid.ARROW_UP.create(), T.localized(MOVE_ARC_UP), _ -> {
            outline.moveUp(arc);
            persist();
        });
        up.setEnabled(outline.canMoveUp(arc));
        Button down = iconButton(Solid.ARROW_DOWN.create(), T.localized(MOVE_ARC_DOWN), _ -> {
            outline.moveDown(arc);
            persist();
        });
        down.setEnabled(outline.canMoveDown(arc));
        Button addChapter = iconButton(Solid.PLUS.create(), T.localized(ADD_CHAPTER), _ -> {
            Chapter chapter = new Chapter();
            new OutlineNodeDialog(T.localized(NEW_CHAPTER).formatted(arc.getTitle()), chapter, storyTarget, () -> {
                outline.add(arc, chapter);
                collapsed.remove(arc.getUuid());
                persist();
            }).open();
        });
        Button generateChapters = iconButton(Solid.WAND_MAGIC_SPARKLES.create(), T.localized(GENERATE_CHAPTERS), _ ->
                new ChapterGeneratorDialog(service, manuscript, outline, arc, chapters -> {
                    chapters.forEach(chapter -> outline.add(arc, chapter));
                    collapsed.remove(arc.getUuid());
                    persist();
                }).open());
        Button edit = iconButton(Solid.PEN.create(), T.localized(EDIT_ARC), _ ->
                new OutlineNodeDialog(T.localized(EDIT_ARC), arc, storyTarget, this::persist).open());
        Button delete = iconButton(Solid.TRASH.create(), T.localized(DELETE_ARC), _ -> confirmDelete(arc));

        List<Component> actions = new ArrayList<>();
        // only an arc the model wrote has something to show
        if (wasGenerated(arc)) {
            actions.add(createGenerationInfo(arc));
        }
        addGoToPart(actions, arc);
        actions.addAll(List.of(up, down, addChapter, generateChapters, edit, delete));
        return createCard(arc, ArcOutlineStyles.ARC, toggle, actions.toArray(new Component[0]));
    }

    private Component createChapterCard(Arc arc, Chapter chapter) {
        Button up = iconButton(Solid.ARROW_UP.create(), T.localized(MOVE_CHAPTER_UP), _ -> moveChapter(chapter, true));
        up.setEnabled(outline.canMoveUp(chapter));
        Button down = iconButton(Solid.ARROW_DOWN.create(), T.localized(MOVE_CHAPTER_DOWN), _ -> moveChapter(chapter, false));
        down.setEnabled(outline.canMoveDown(chapter));
        Button edit = iconButton(Solid.PEN.create(), T.localized(EDIT_CHAPTER), _ ->
                new OutlineNodeDialog(T.localized(EDIT_CHAPTER), chapter, storyTarget, this::persist).open());
        Button delete = iconButton(Solid.TRASH.create(), T.localized(DELETE_CHAPTER), _ -> confirmDelete(chapter));

        List<Component> actions = new ArrayList<>();
        if (wasGenerated(chapter)) {
            actions.add(createGenerationInfo(chapter));
        }
        addGoToPart(actions, chapter);
        actions.addAll(List.of(up, down, edit, delete));

        // the third level: the note of the chapter under its description, instead of the dialog of the chapter
        boolean hasNote = StringUtils.isNotBlank(chapter.getNote());
        boolean showNote = hasNote && notesShown.contains(chapter.getUuid());
        Button noteToggle = null;
        if (hasNote) {
            noteToggle = iconButton((showNote ? Solid.CHEVRON_UP : Solid.CHEVRON_DOWN).create(),
                    showNote ? T.localized(HIDE_THE_NOTE) : T.localized(SHOW_THE_NOTE), _ -> {
                        if (!notesShown.remove(chapter.getUuid())) {
                            notesShown.add(chapter.getUuid());
                        }
                        refresh();
                    });
        }
        return new NodeCard(chapter, ArcOutlineStyles.CHAPTER, createStateButton(chapter), noteToggle, false, showNote,
                actions.toArray(new Component[0]));
    }

    /**
     * Adds the button that scrolls the story to the part the node is linked to, when it is linked.
     */
    private void addGoToPart(List<Component> actions, OutlineNode node) {
        if (storyTarget == null) {
            return;
        }
        // pins the node to the part the author is reading, without the dialog
        actions.add(iconButton(Solid.THUMBTACK.create(), T.localized(LINK_THE_PART), _ -> storyTarget.visiblePart(order -> {
            if (order == null) {
                Notification.warning(T.localized(NO_PART_OF_THE_STORY));
            } else {
                node.setPart(order);
                persist();
                Notification.success(T.localized(LINKED_TO_PART).formatted(order));
            }
        })));
        if (node.getPart() == null) {
            return;
        }
        int part = node.getPart();
        actions.add(iconButton(Solid.LOCATION_CROSSHAIRS.create(), T.localized(GO_TO_PART).formatted(part), _ -> {
            if (!storyTarget.showPart(part)) {
                Notification.warning(T.localized(THE_ACTIVE_BRANCH_HAS_NO).formatted(part));
            }
        }));
    }

    private void moveChapter(Chapter chapter, boolean up) {
        Arc target = up ? outline.moveUp(chapter) : outline.moveDown(chapter);
        if (target != null) {
            // a chapter that moved into a collapsed arc would vanish from the list
            collapsed.remove(target.getUuid());
        }
        persist();
    }

    /**
     * A card with the state button, the title and the description of the node, the {@code toggle} next to them (an
     * arc only) and the {@code actions} under them.
     */
    private Component createCard(OutlineNode node, String kind, Button toggle, Component... actions) {
        return new NodeCard(node, kind, createStateButton(node), toggle, false, actions);
    }

    /** Whether the model wrote the node, so it has its reasoning and answer to show. */
    private static boolean wasGenerated(OutlineNode node) {
        return StringUtils.isNotBlank(node.getGenerationReasoning()) || StringUtils.isNotBlank(node.getGenerationResult());
    }

    /**
     * The button that shows what the model wrote when it generated the arc or chapter, in a popover so it stays out
     * of the way.
     */
    private Button createGenerationInfo(OutlineNode node) {
        Button button = iconButton(Solid.ROBOT.create(), T.localized(GENERATED_BY_THE_MODEL_SHOW), null);

        Div content = new Div();
        content.addClassName(ArcOutlineStyles.GENERATION);
        if (StringUtils.isNotBlank(node.getGenerationReasoning())) {
            Span heading = new Span(T.localized(REASONING));
            heading.addClassName(ArcOutlineStyles.GENERATION_HEADING);
            Markdown reasoning = new Markdown(node.getGenerationReasoning());
            reasoning.addClassName(ArcOutlineStyles.GENERATION_TEXT);
            content.add(heading, reasoning);
        }
        if (StringUtils.isNotBlank(node.getGenerationResult())) {
            Span heading = new Span(T.localized(ANSWER));
            heading.addClassName(ArcOutlineStyles.GENERATION_HEADING);
            Div json = new Div(new Span(node.getGenerationResult()));
            json.addClassName(ArcOutlineStyles.GENERATION_JSON);
            content.add(heading, json);
        }
        Popover popover = new Popover(content);
        popover.setTarget(button);
        return button;
    }

    /**
     * The button showing the state of the node; it opens a menu to change it.
     */
    private Button createStateButton(OutlineNode node) {
        Icon icon = switch (node.getState()) {
            case PLANNED -> Solid.CALENDAR.create();
            case CURRENT -> Solid.PLAY.create();
            case FINISHED -> Solid.CHECK.create();
        };
        Button button = iconButton(icon, T.localized(CHANGE_THE_STATE).formatted(T.localized(node.getState().getLabel())), null);

        ContextMenu menu = new ContextMenu(button);
        menu.setOpenOnClick(true);
        for (OutlineState state : OutlineState.values()) {
            menu.addItem(T.localized(state.getLabel()), _ -> {
                if (state != node.getState()) {
                    node.setState(state);
                    persist();
                }
            }).setEnabled(state != node.getState());
        }
        return button;
    }

    private static Button iconButton(Icon icon, String label, ComponentEventListener<ClickEvent<Button>> listener) {
        Button button = new Button(icon);
        if (listener != null) {
            button.addClickListener(listener);
        }
        button.setAriaLabel(label);
        button.setTooltipText(label);
        button.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ICON, ButtonVariant.LUMO_SMALL);
        return button;
    }

    private void confirmDelete(Arc arc) {
        int chapters = arc.getChapters().size();
        String message = chapters == 0 ? T.localized(DELETE_THE_ARC).formatted(arc.getTitle())
                : chapters == 1 ? T.localized(DELETE_THE_ARC_WITH_ITS_CHAPTER).formatted(arc.getTitle(), chapters)
                : T.localized(DELETE_THE_ARC_WITH_ITS_CHAPTERS).formatted(arc.getTitle(), chapters);
        ConfirmDialog.show(message, () -> {
            outline.delete(arc);
            collapsed.remove(arc.getUuid());
            persist();
        });
    }

    private void confirmDelete(Chapter chapter) {
        ConfirmDialog.show(T.localized(DELETE_THE_CHAPTER).formatted(chapter.getTitle()), () -> {
            outline.delete(chapter);
            notesShown.remove(chapter.getUuid());
            persist();
        });
    }
}
