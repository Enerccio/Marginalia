package com.github.enerccio.marginalia.extensions.knowledgetracker.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.marginalia.extensions.knowledgetracker.model.*;
import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.Scroller;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.data.provider.ListDataProvider;
import com.vaadin.flow.server.streams.DownloadResponse;
import com.vaadin.flow.server.streams.InMemoryUploadHandler;
import com.vaadin.flow.server.streams.InputStreamDownloadCallback;
import com.vaadin.flow.server.streams.InputStreamDownloadHandler;
import org.apache.commons.lang3.StringUtils;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.function.Function;
import java.util.function.Supplier;

import static com.github.enerccio.marginalia.extensions.knowledgetracker.KnowledgeTrackerLocalization.*;

/**
 * <b>Mass changes</b> of the Knowledge tab: every tracked character with all its items (old ones too) in a grid with check boxes, the
 * ticked items of all the grids are retracted, restored or deleted at once. The tracked characters are also exported to a JSON file
 * and imported from one ({@link KnowledgeTransfer}). The ticked items can be copied and pasted to a character (the paste button of its
 * group); the copies are kept by the tab, so they can be pasted after the dialog was closed and opened again.
 * <p>
 * The dialog does not keep a state of its own: every action reads the state the tab holds now ({@code state}), changes it and has the
 * tab store it ({@code persist}); the tab calls {@link #reload} when the state was read again (a run, a command). The ticks are kept by
 * the ids of the items, so they survive a reload. A reload updates the groups that are shown (their rows, counts and ticks) instead
 * of building them again, so the dialog and its grids stay where they were scrolled.
 */
public class MassChangesDialog extends Dialog {

    /** A grid with more items than this gets a fixed height and scrolls, a shorter one shows all its rows. */
    private static final int ROWS_SHOWN = 12;

    private final Supplier<KnowledgeState> state;
    private final Runnable persist;
    private final String bookName;
    private final UI ui = UI.getCurrent();

    /** The ids of the ticked items, by the id of their character. */
    private final Map<String, Set<String>> selected = new HashMap<>();

    private final Div content = new Div();
    private final Span status = new Span();
    private final Button retract = new Button(Solid.BAN.create());
    private final Button restore = new Button(Solid.ROTATE_LEFT.create());
    private final Button delete = new Button(Solid.TRASH.create());
    private final Button copy = new Button(Solid.COPY.create());
    /** The copied items (detached copies, see {@link KnowledgeTransfer#copy}), owned by the tab. */
    private final List<KnowledgeItem> clipboard;
    /** The part numbers of the active branch, by the uuid of the part, as the tab read them. */
    private final Function<String, Integer> positions;
    private boolean updatingSelection;
    /** The groups shown, by the id of their character. */
    private final Map<String, CharacterGroup> groups = new HashMap<>();
    private Div empty;

    /**
     * @param bookName  the name of the book, for the name of the export file
     * @param state     the state the tab holds now
     * @param persist   stores the state and shows it in the tab
     * @param positions the number of a part of the active branch by its uuid, {@code null} for a part that is not on it
     * @param clipboard the copied items, a list the tab keeps; the dialog replaces its content on a copy
     */
    public MassChangesDialog(String bookName, Supplier<KnowledgeState> state, Runnable persist, Function<String, Integer> positions,
                             List<KnowledgeItem> clipboard) {
        this.bookName = bookName;
        this.clipboard = clipboard;
        this.state = state;
        this.persist = persist;
        this.positions = positions;

        setHeaderTitle(T.localized(MASS_CHANGES));
        setWidth("1100px");
        setMaxWidth("100vw");
        setHeight("85vh");
        setMaxHeight("100vh");
        setDraggable(true);
        setResizable(true);

        content.addClassName(KnowledgeTrackerStyles.REVIEW);
        Scroller scroller = new Scroller(content);
        scroller.setSizeFull();
        add(scroller);

        getHeader().add(createTransferBar());

        retract.addThemeVariants(ButtonVariant.LUMO_SMALL);
        retract.setTooltipText(T.localized(NOT_TRUE_ANY_MORE_KEEP_IT_AS_OLD));
        retract.addClickListener(_ -> retractSelected());
        restore.addThemeVariants(ButtonVariant.LUMO_SMALL);
        restore.setTooltipText(T.localized(MAKE_IT_ACTIVE_AGAIN));
        restore.addClickListener(_ -> restoreSelected());
        delete.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_ERROR);
        delete.addClickListener(_ -> deleteSelected());
        copy.addThemeVariants(ButtonVariant.LUMO_SMALL);
        copy.setTooltipText(T.localized(COPY_THE_ITEMS_TO_PASTE_THEM));
        copy.addClickListener(_ -> copySelected());
        Button selectAll = new Button(T.localized(SELECT_ALL), Solid.CHECK_DOUBLE.create(), _ -> selectAll(true));
        selectAll.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_TERTIARY);
        Button deselectAll = new Button(T.localized(DESELECT_ALL), _ -> selectAll(false));
        deselectAll.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_TERTIARY);
        Button close = new Button(T.localized(CLOSE), _ -> close());
        status.addClassName(KnowledgeTrackerStyles.COUNTS);
        Div actions = new Div(status, selectAll, deselectAll, copy, retract, restore, delete, close);
        actions.addClassName(KnowledgeTrackerStyles.ITEM_BAR);
        getFooter().add(actions);

        reload();
    }

    /** Export (a download of the file) and import (an upload) in the header of the dialog. */
    private Div createTransferBar() {
        Anchor export = new Anchor(new InputStreamDownloadHandler((InputStreamDownloadCallback) _ -> {
            byte[] data = KnowledgeTransfer.export(state.get()).getBytes(StandardCharsets.UTF_8);
            String name = StringUtils.defaultIfBlank(bookName, "book").replaceAll("[\\\\/:*?\"<>|\\p{Cntrl}]", "_").trim();
            return new DownloadResponse(new ByteArrayInputStream(data), name + "-knowledge.json", "application/json", data.length);
        }), "");
        export.getElement().setAttribute("download", true);
        Button exportButton = new Button(T.localized(EXPORT_TO_JSON), Solid.FILE_EXPORT.create());
        exportButton.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_TERTIARY);
        export.add(exportButton);

        Upload upload = new Upload(new InMemoryUploadHandler((_, data) -> ui.access(() -> importFile(data))));
        upload.setAcceptedFileTypes(".json", "application/json");
        upload.setMaxFiles(1);
        upload.setMaxFileSize(10 * 1024 * 1024);
        upload.setDropAllowed(false);
        Button importButton = new Button(T.localized(IMPORT_FROM_JSON), Solid.FILE_IMPORT.create());
        importButton.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_TERTIARY);
        upload.setUploadButton(importButton);
        // the uploaded file is read at once: the list of files would only stand in the way of the next import
        upload.addAllFinishedListener(_ -> upload.clearFileList());

        Div bar = new Div(export, upload);
        bar.addClassName(KnowledgeTrackerStyles.ITEM_BAR);
        return bar;
    }

    private void importFile(byte[] data) {
        String text = new String(data, StandardCharsets.UTF_8);
        if (text.startsWith("﻿")) {
            text = text.substring(1);
        }
        KnowledgeTransfer.ImportResult result;
        try {
            result = KnowledgeTransfer.importInto(state.get(), text);
        } catch (IllegalArgumentException e) {
            Notification.error(T.localized(THE_FILE_IS_NOT_A_KNOWLEDGE_EXPORT).formatted(e.getMessage()));
            return;
        }
        persist.run();
        reload();
        Notification.success(T.localized(IMPORTED_SUMMARY).formatted(result.newCharacters(), result.updatedCharacters(),
                result.itemsAdded(), result.itemsSkipped()));
    }

    /**
     * Shows the characters and items of the state as it is now; ticks of items that are gone are dropped. The groups that are
     * shown are updated in place.
     */
    public void reload() {
        KnowledgeState current = state.get();
        Map<String, Set<String>> kept = new HashMap<>();
        List<Component> order = new ArrayList<>();
        Set<String> shown = new HashSet<>();
        if (current.getCharacters().isEmpty()) {
            if (empty == null) {
                empty = new Div(new Span(T.localized(NO_CHARACTER_IS_TRACKED_YET)));
                empty.addClassName(KnowledgeTrackerStyles.EMPTY);
            }
            order.add(empty);
        }
        for (TrackedCharacter character : current.getCharacters()) {
            Set<String> ticks = new HashSet<>(selected.getOrDefault(character.getId(), Set.of()));
            ticks.retainAll(character.getItems().stream().map(KnowledgeItem::getId).toList());
            kept.put(character.getId(), ticks);
            CharacterGroup group = groups.computeIfAbsent(character.getId(), CharacterGroup::new);
            group.update(character, ticks);
            order.add(group.root);
            shown.add(character.getId());
        }
        groups.keySet().retainAll(shown);
        // the children change only when characters came, went or moved, so the dialog keeps its scroll position
        if (!content.getChildren().toList().equals(order)) {
            content.removeAll();
            order.forEach(content::add);
        }
        selected.clear();
        selected.putAll(kept);
        updateButtons();
    }

    /** The group of one character: its header with the counts and the paste button, and its items in a grid. */
    private class CharacterGroup {

        private final String characterId;
        private final Div root = new Div();
        private final Span name = new Span();
        private final Span counts = new Span();
        private final Button paste = new Button(Solid.PASTE.create());
        private final Div none = new Div(new Span(T.localized(NO_ITEMS)));
        private final List<KnowledgeItem> items = new ArrayList<>();
        private final ListDataProvider<KnowledgeItem> provider = new ListDataProvider<>(items) {
            @Override
            public Object getId(KnowledgeItem item) {
                return item.getId();
            }
        };
        private final Grid<KnowledgeItem> grid = new Grid<>();

        CharacterGroup(String characterId) {
            this.characterId = characterId;
            Div nameBox = new Div(name);
            nameBox.addClassName(KnowledgeTrackerStyles.NAME);
            Div countsBox = new Div(counts);
            countsBox.addClassName(KnowledgeTrackerStyles.COUNTS);
            Div title = new Div(nameBox, countsBox);
            title.addClassName(KnowledgeTrackerStyles.CARD_TITLE);
            paste.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_TERTIARY);
            paste.setTooltipText(T.localized(ADD_THE_COPIED_ITEMS_TO_THIS_CHARACTER));
            paste.addClickListener(_ -> paste(characterId));
            Div actions = new Div(paste);
            actions.addClassName(KnowledgeTrackerStyles.ACTIONS);
            Div header = new Div(title, actions);
            header.addClassName(KnowledgeTrackerStyles.CARD_HEADER);
            none.addClassName(KnowledgeTrackerStyles.EMPTY);
            root.add(header);
            root.addClassName(KnowledgeTrackerStyles.REVIEW_GROUP);

            grid.addThemeVariants(GridVariant.LUMO_COMPACT, GridVariant.LUMO_WRAP_CELL_CONTENT, GridVariant.LUMO_ROW_STRIPES);
            grid.setSelectionMode(Grid.SelectionMode.MULTI);
            grid.addColumn(item -> T.localized(item.getKind() == ItemKind.KNOWS ? KNOWS : DOES_NOT_KNOW))
                    .setHeader(T.localized(KIND)).setAutoWidth(true).setFlexGrow(0);
            grid.addColumn(KnowledgeItem::getText).setHeader(T.localized(TEXT)).setFlexGrow(1);
            grid.addColumn(MassChangesDialog::stateLabel).setHeader(T.localized(STATE)).setAutoWidth(true).setFlexGrow(0);
            grid.addColumn(MassChangesDialog::originLabel).setHeader(T.localized(ORIGIN)).setAutoWidth(true).setFlexGrow(0);
            grid.addColumn(item -> {
                Integer position = item.getSourceMessage() == null ? null : positions.apply(item.getSourceMessage());
                return position == null ? "" : "#" + position;
            }).setHeader(T.localized(PART)).setAutoWidth(true).setFlexGrow(0);
            grid.setItems(provider);
            grid.addSelectionListener(e -> {
                if (updatingSelection) {
                    return;
                }
                Set<String> ids = selected.computeIfAbsent(characterId, _ -> new HashSet<>());
                ids.clear();
                e.getAllSelectedItems().forEach(item -> ids.add(item.getId()));
                updateButtons();
            });
        }

        void update(TrackedCharacter character, Set<String> ticks) {
            name.setText(character.getName());
            counts.setText(T.localized(ITEMS_ACTIVE_OLD).formatted(character.activeItems().size(), character.oldItems().size()));
            paste.setText(T.localized(PASTE_N).formatted(clipboard.size()));
            paste.setEnabled(!clipboard.isEmpty());

            // the newest on top, as in the tab
            items.clear();
            items.addAll(character.getItems());
            Collections.reverse(items);
            provider.refreshAll();
            if (items.size() <= ROWS_SHOWN) {
                grid.setHeight(null);
                grid.setAllRowsVisible(true);
            } else {
                grid.setAllRowsVisible(false);
                grid.setHeight("420px");
            }
            updatingSelection = true;
            try {
                grid.deselectAll();
                items.stream().filter(item -> ticks.contains(item.getId())).forEach(grid::select);
            } finally {
                updatingSelection = false;
            }
            Component body = items.isEmpty() ? none : grid;
            Component other = items.isEmpty() ? grid : none;
            if (other.getParent().isPresent()) {
                root.remove(other);
            }
            if (body.getParent().isEmpty()) {
                root.add(body);
            }
        }
    }

    private void selectAll(boolean all) {
        selected.clear();
        for (TrackedCharacter character : state.get().getCharacters()) {
            if (all) {
                Set<String> ids = new HashSet<>();
                character.getItems().forEach(item -> ids.add(item.getId()));
                selected.put(character.getId(), ids);
            }
        }
        reload();
    }

    /** The counts of the buttons: how many ticked items each one would change. */
    private void updateButtons() {
        int ticked = 0;
        int active = 0;
        int old = 0;
        int total = 0;
        for (TrackedCharacter character : state.get().getCharacters()) {
            Set<String> ids = selected.getOrDefault(character.getId(), Set.of());
            total += character.getItems().size();
            for (KnowledgeItem item : character.getItems()) {
                if (ids.contains(item.getId())) {
                    ticked++;
                    if (item.isActive()) {
                        active++;
                    } else {
                        old++;
                    }
                }
            }
        }
        status.setText(T.localized(N_OF_N_SELECTED).formatted(ticked, total));
        retract.setText(T.localized(RETRACT_SELECTED).formatted(active));
        retract.setEnabled(active > 0);
        restore.setText(T.localized(RESTORE_SELECTED).formatted(old));
        restore.setEnabled(old > 0);
        delete.setText(T.localized(DELETE_SELECTED).formatted(ticked));
        delete.setEnabled(ticked > 0);
        copy.setText(T.localized(COPY_SELECTED).formatted(ticked));
        copy.setEnabled(ticked > 0);
    }

    /** Puts copies of the ticked items (of all the characters, in the order of the state) into the clipboard, replacing what it had. */
    private void copySelected() {
        List<KnowledgeItem> copies = new ArrayList<>();
        for (TrackedCharacter character : state.get().getCharacters()) {
            Set<String> ids = selected.getOrDefault(character.getId(), Set.of());
            character.getItems().stream().filter(item -> ids.contains(item.getId())).map(KnowledgeTransfer::copy)
                    .filter(Objects::nonNull).forEach(copies::add);
        }
        clipboard.clear();
        clipboard.addAll(copies);
        // the paste buttons show the new count
        reload();
        Notification.success(T.localized(N_ITEMS_COPIED).formatted(copies.size()));
    }

    private void paste(String characterId) {
        TrackedCharacter target = state.get().findCharacter(characterId);
        if (target == null) {
            reload();
            return;
        }
        KnowledgeTransfer.PasteResult result = KnowledgeTransfer.paste(target, clipboard);
        if (result.added() > 0) {
            persist.run();
        }
        reload();
        Notification.success(T.localized(N_ITEMS_PASTED).formatted(result.added(), target.getName(), result.skipped()));
    }

    private void retractSelected() {
        int count = forSelected(TrackedCharacter::retractItems);
        // retracted items stay ticked: the next step (restore, delete) can take them as they are
        persist.run();
        reload();
        Notification.success(T.localized(N_ITEMS_RETRACTED).formatted(count));
    }

    private void restoreSelected() {
        int count = forSelected(TrackedCharacter::restoreItems);
        persist.run();
        reload();
        Notification.success(T.localized(N_ITEMS_RESTORED).formatted(count));
    }

    private void deleteSelected() {
        int ticked = selected.values().stream().mapToInt(Set::size).sum();
        ConfirmDialog.show(T.localized(DELETE_N_ITEMS_FOR_GOOD).formatted(ticked), () -> {
            int count = forSelected(TrackedCharacter::deleteItems);
            selected.clear();
            persist.run();
            reload();
            Notification.success(T.localized(N_ITEMS_DELETED).formatted(count));
        });
    }

    @FunctionalInterface
    private interface ItemsAction {
        int apply(TrackedCharacter character, Collection<String> itemIds);
    }

    /** Applies the action to the ticked items of every character of the state as it is now. */
    private int forSelected(ItemsAction action) {
        int count = 0;
        for (TrackedCharacter character : state.get().getCharacters()) {
            Set<String> ids = selected.get(character.getId());
            if (ids != null && !ids.isEmpty()) {
                count += action.apply(character, ids);
            }
        }
        return count;
    }

    private static String stateLabel(KnowledgeItem item) {
        if (item.isActive()) {
            return T.localized(ACTIVE);
        }
        return T.localized(switch (item.getOldReason()) {
            case REJECTED -> OLD_DECLINED;
            case TIDIED -> OLD_TIDIED;
            case RETRACTED -> OLD_RETRACTED;
        });
    }

    private static String originLabel(KnowledgeItem item) {
        return T.localized(switch (item.getOrigin()) {
            case INITIAL -> INITIAL_STATE;
            case MANUAL -> WRITTEN_BY_HAND;
            case LEARNED -> LEARNED_FROM_THE_STORY;
        });
    }
}
