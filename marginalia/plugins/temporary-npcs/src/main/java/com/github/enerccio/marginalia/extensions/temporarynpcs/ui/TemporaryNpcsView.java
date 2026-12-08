package com.github.enerccio.marginalia.extensions.temporarynpcs.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.github.enerccio.marginalia.domain.model.impl.Folder;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.extensions.temporarynpcs.model.EffectiveNpc;
import com.github.enerccio.marginalia.extensions.temporarynpcs.model.Insertion;
import com.github.enerccio.marginalia.extensions.temporarynpcs.model.Target;
import com.github.enerccio.marginalia.extensions.temporarynpcs.model.TemporaryNpc;
import com.github.enerccio.marginalia.extensions.temporarynpcs.service.LoreGeneratorBridge;
import com.github.enerccio.marginalia.extensions.temporarynpcs.service.NpcText;
import com.github.enerccio.marginalia.extensions.temporarynpcs.service.TemporaryNpcsService;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.contextmenu.MenuItem;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.menubar.MenuBar;
import com.vaadin.flow.component.menubar.MenuBarVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;

import java.util.List;
import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.temporarynpcs.TemporaryNpcsLocalization.*;

/**
 * The tab of the story view: the temporary NPCs the book sees (the user's, the folders', the book's), each with the check box that
 * puts it into the prompt of the book's turns, a search, and the buttons to add, edit, delete and move them.
 */
public class TemporaryNpcsView extends VerticalLayout {

    private final Manuscript book;
    private final TemporaryNpcsService service;
    private final LoreGeneratorBridge loreGenerator;

    private final Grid<EffectiveNpc> grid = new Grid<>();
    private final TextField search = new TextField();
    private final Span tokens = new Span();
    private final boolean phone = UIUtils.isPhone();
    private final Button edit = tool(T.localized(EDIT), Solid.PEN, () -> selected(this::edit));
    private final Button delete = tool(T.localized(DELETE), Solid.TRASH, () -> selected(this::delete));
    private final MenuBar move = new MenuBar();
    private final MenuItem moveRoot;
    private List<EffectiveNpc> all = List.of();

    public TemporaryNpcsView(Manuscript book, TemporaryNpcsService service, LoreGeneratorBridge loreGenerator) {
        this.book = book;
        this.service = service;
        this.loreGenerator = loreGenerator;
        setSizeFull();
        setMinWidth("0");
        setPadding(false);
        setSpacing(false);
        getThemeList().add("spacing-xs");

        Select<Insertion> insertion = new Select<>();
        insertion.setLabel(T.localized(INSERTION));
        insertion.setItems(Insertion.values());
        insertion.setItemLabelGenerator(TemporaryNpcsView::insertionLabel);
        insertion.setWidthFull();
        try {
            insertion.setValue(service.bookData(book).getInsertion());
        } catch (Exception e) {
            Notification.error(String.format(T.localized(THE_NPCS_CAN_NOT_BE_READ), e.getMessage()));
        }
        insertion.addValueChangeListener(event -> {
            if (event.isFromClient() && event.getValue() != null) {
                run(() -> service.setInsertion(book, event.getValue()));
            }
        });

        search.setPlaceholder(T.localized(SEARCH));
        search.setPrefixComponent(Solid.MAGNIFYING_GLASS.create());
        search.setClearButtonVisible(true);
        search.setValueChangeMode(ValueChangeMode.LAZY);
        search.setWidthFull();
        search.addValueChangeListener(_ -> showFiltered());

        Button add = tool(T.localized(ADD), Solid.PLUS, this::add);
        add.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        delete.addThemeVariants(ButtonVariant.LUMO_ERROR);
        move.addThemeVariants(MenuBarVariant.LUMO_TERTIARY);
        moveRoot = phone ? move.addItem(Solid.ARROW_UP.create()) : move.addItem(T.localized(MOVE_TO));
        if (phone) {
            moveRoot.setAriaLabel(T.localized(MOVE_TO));
            move.setTooltipText(moveRoot, T.localized(MOVE_TO));
        }
        Button uncheck = tool(T.localized(UNCHECK_ALL), Solid.SQUARE_MINUS, this::uncheckAll);
        HorizontalLayout toolbar = new HorizontalLayout(add, edit, delete, move, uncheck);
        toolbar.setWidthFull();
        toolbar.setWrap(true);
        toolbar.getThemeList().add("spacing-xs");

        grid.addThemeVariants(GridVariant.LUMO_COMPACT, GridVariant.LUMO_NO_BORDER);
        grid.setWidthFull();
        grid.setMinHeight("8em");
        grid.addComponentColumn(this::checkbox).setFlexGrow(0).setAutoWidth(true);
        grid.addComponentColumn(TemporaryNpcsView::summary).setFlexGrow(1);
        grid.addSelectionListener(_ -> updateButtons());
        grid.addItemDoubleClickListener(event -> edit(event.getItem()));
        grid.setEmptyStateText(T.localized(NO_TEMPORARY_NPCS_YET));

        tokens.addClassNames(CssStyles.HINT_TEXT, CssStyles.TEXT_S);

        add(insertion, tokens, search, toolbar, grid);
        setFlexGrow(1, grid);
        refresh();
    }

    /** Reads the NPCs again. */
    public final void refresh() {
        try {
            all = service.effective(book);
        } catch (Exception e) {
            all = List.of();
            Notification.error(String.format(T.localized(THE_NPCS_CAN_NOT_BE_READ), e.getMessage()));
        }
        showFiltered();
        updateTokens();
    }

    private void showFiltered() {
        EffectiveNpc selected = grid.getSelectedItems().stream().findFirst().orElse(null);
        List<EffectiveNpc> shown = NpcText.search(all, search.getValue());
        grid.setItems(shown);
        if (selected != null) {
            shown.stream().filter(item -> item.npc().getId().equals(selected.npc().getId())).findFirst().ifPresent(grid::select);
        }
        updateButtons();
    }

    private void updateTokens() {
        long count = 0;
        long checked = all.stream().filter(EffectiveNpc::included).count();
        try {
            count = service.estimateTokens(book, NpcText.render(all.stream().filter(EffectiveNpc::included).map(EffectiveNpc::npc).toList()));
        } catch (Exception ignored) {
            // the estimate is a hint, the book may have no model
        }
        tokens.setText(String.format(T.localized(D_CHECKED_ABOUT_D_TOKENS), checked, count));
    }

    private Component checkbox(EffectiveNpc item) {
        Checkbox box = new Checkbox(item.included());
        box.setAriaLabel(T.localized(INCLUDE_IN_THE_PROMPT));
        box.setTooltipText(T.localized(INCLUDE_IN_THE_PROMPT));
        box.addValueChangeListener(event -> {
            if (event.isFromClient()) {
                run(() -> service.setIncluded(book, item.npc().getId(), event.getValue()));
            }
        });
        return box;
    }

    private static Component summary(EffectiveNpc item) {
        Span name = new Span(item.npc().getName());
        name.addClassNames(CssStyles.TEXT_BOLD, CssStyles.CLIPPED_LINE);
        Span level = new Span(levelLabel(item.target(), item.label()));
        level.addClassNames(CssStyles.TEXT_XS, CssStyles.TEXT_SECONDARY, CssStyles.CLIPPED_LINE);
        Span text = new Span(item.npc().getText());
        text.addClassNames(CssStyles.TEXT_S, CssStyles.TEXT_SECONDARY, CssStyles.CLIPPED_LINE);
        Div box = new Div(name, text, level);
        box.addClassName(CssStyles.FULL_WIDTH);
        box.setTitle(item.npc().getText());
        return box;
    }

    static String levelLabel(Target target, String label) {
        return switch (target.level()) {
            case USER -> T.localized(ALL_MY_BOOKS);
            case FOLDER -> String.format(T.localized(FOLDER_S), label);
            case BOOK -> T.localized(THIS_BOOK);
        };
    }

    private static String insertionLabel(Insertion insertion) {
        return switch (insertion) {
            case LORE_BLOCK -> T.localized(WITH_THE_LORE);
            case BEFORE_USER_PROMPT -> T.localized(BEFORE_THE_INSTRUCTIONS);
            case TEMPLATE_ONLY -> T.localized(ONLY_WHERE_A_TEMPLATE_HAS_TEMPORARY_NPCS);
        };
    }

    private void selected(Consumer<EffectiveNpc> action) {
        grid.getSelectedItems().stream().findFirst().ifPresent(action);
    }

    private void updateButtons() {
        EffectiveNpc item = grid.getSelectedItems().stream().findFirst().orElse(null);
        edit.setEnabled(item != null);
        delete.setEnabled(item != null);
        var sub = moveRoot.getSubMenu();
        sub.removeAll();
        moveRoot.setEnabled(item != null);
        if (item == null) {
            return;
        }
        for (Target target : targets()) {
            if (!target.equals(item.target())) {
                sub.addItem(levelLabel(target, folderName(target)), _ -> run(() -> service.move(book, item.target(), item.npc(), target)));
            }
        }
    }

    /** The levels that can keep an NPC of the book: the user, the folders above the book, the book. */
    List<Target> targets() {
        List<Target> targets = new java.util.ArrayList<>();
        targets.add(Target.user());
        for (Folder folder : folders()) {
            targets.add(Target.folder(folder.getUuid()));
        }
        targets.add(Target.book());
        return targets;
    }

    private List<Folder> folders() {
        try {
            return service.folders(book);
        } catch (Exception e) {
            return List.of();
        }
    }

    String folderName(Target target) {
        if (target.folderUuid() == null) {
            return null;
        }
        return folders().stream().filter(folder -> folder.getUuid().equals(target.folderUuid())).map(Folder::getName).findFirst().orElse("");
    }

    private Button tool(String name, Solid icon, Runnable action) {
        Button button = phone ? new Button(icon.create(), _ -> action.run()) : new Button(name, icon.create(), _ -> action.run());
        button.addThemeVariants(ButtonVariant.LUMO_SMALL);
        if (phone) {
            button.setTooltipText(name);
            button.setAriaLabel(name);
        }
        return button;
    }

    private void add() {
        new NpcDialog(this, book, new TemporaryNpc(), Target.book(), true, loreGenerator, (target, npc) -> run(() -> service.put(book, target, npc))).open();
    }

    private void edit(EffectiveNpc item) {
        new NpcDialog(this, book, item.npc().copy(), item.target(), false, loreGenerator, (target, npc) -> run(() -> {
            service.put(book, item.target(), npc);
            service.move(book, item.target(), npc, target);
        })).open();
    }

    private void delete(EffectiveNpc item) {
        String message = item.target().level() == com.github.enerccio.marginalia.extensions.temporarynpcs.model.Level.BOOK
                ? T.localized(DELETE_S) : T.localized(DELETE_S_IT_IS_SHARED);
        ConfirmDialog.show(String.format(message, item.npc().getName()), () -> run(() -> service.remove(book, item.target(), item.npc().getId())));
    }

    private void uncheckAll() {
        run(() -> service.clearIncluded(book));
    }

    /** A change, then the list read again; a failure is shown. */
    private void run(Change change) {
        try {
            change.run();
        } catch (Exception e) {
            Notification.error(String.format(T.localized(THE_NPCS_CAN_NOT_BE_CHANGED), e.getMessage()));
        }
        refresh();
    }

    @FunctionalInterface
    interface Change {
        void run() throws Exception;
    }
}
