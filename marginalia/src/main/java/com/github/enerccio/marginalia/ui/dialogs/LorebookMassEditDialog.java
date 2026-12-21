package com.github.enerccio.marginalia.ui.dialogs;

import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.marginalia.MarginaliaCssStyles;
import com.github.enerccio.llm.commons.UIConstants;
import com.github.enerccio.marginalia.domain.collections.ActivationContext;
import com.github.enerccio.marginalia.domain.collections.FilteringMode;
import com.github.enerccio.marginalia.domain.collections.InsertionMode;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.marginalia.domain.service.AgentRunService;
import com.github.enerccio.marginalia.domain.service.LorebookEntryService;
import com.github.enerccio.marginalia.domain.service.LorebookService;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.marginalia.loc.MarginaliaLocalization;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.ui.widgets.TagMultiComboBox;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ModalityMode;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.*;

/**
 * Edits all the entries of a lorebook at once (the activation context and the range of parts too): the entries of the lorebook and of its subbooks (however deep) in one grid,
 * by their order, a row on one line, the grid scrolls. The enabled box, the name, the order, the tags, the filtering, the
 * insertion mode, the negative tags and the note of an entry are changed in place, the text is only
 * shown, shortened; the lorebook an entry is in is a box in its row, which moves it to the lorebook itself or to one of its
 * subbooks. The entries that are checked can be moved together. A lorebook is locked while an agent works on a book that
 * uses it: its entries are shown grayed out, nothing can be done with them, and nothing can be moved into it.
 */
@Configurable
@Extendable
public class LorebookMassEditDialog extends Dialog {

    /**
     * How many characters of the text of an entry the grid shows.
     */
    static final int CONTENT_PREVIEW_LENGTH = 300;

    private static final String COMBO_COLUMN_SIZE = "200px";
    private static final String TEXT_COLUMN_SIZE = "220px";
    private static final String CONTENT_COLUMN_SIZE = "400px";

    /**
     * One entry of the grid, with the lorebook it is in, whether that lorebook is locked and whether it is checked.
     */
    static final class Row {
        private final LorebookEntry entry;
        private final Lorebook book;
        private final boolean locked;
        private boolean checked;

        private Row(LorebookEntry entry, Lorebook book, boolean locked) {
            this.entry = entry;
            this.book = book;
            this.locked = locked;
        }

        LorebookEntry entry() {
            return entry;
        }

        Lorebook book() {
            return book;
        }

        boolean locked() {
            return locked;
        }

        boolean checked() {
            return checked;
        }
    }

    @Autowired
    private MarginaliaLocalization loc;

    @Autowired
    private LorebookService lorebookService;

    @Autowired
    private LorebookEntryService lorebookEntryService;

    @Autowired
    private AgentRunService agentRunService;

    private final Lorebook root;
    private final Runnable onChange;

    private Grid<Row> grid;
    private Checkbox allBox;
    private ComboBox<Lorebook> targetBox;
    private Button moveChecked;
    private Button deleteChecked;
    private Span lockedHint;

    // the lorebook and its subbooks, the lorebook first; the ones an agent works on are in lockedBooks
    private final List<Lorebook> books = new ArrayList<>();
    private final Set<Long> lockedBooks = new HashSet<>();
    private final List<Row> rows = new ArrayList<>();
    private boolean changed;

    /**
     * @param root     the lorebook whose entries, and those of its subbooks, are edited
     * @param onChange told when the dialog is closed after something was changed, may be null
     */
    public LorebookMassEditDialog(Lorebook root, Runnable onChange) {
        this.root = root;
        this.onChange = onChange;
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "hint", type = Span.class),
                    @APILocals(name = "refresh", type = Button.class),
                    @APILocals(name = "close", type = Button.class),
                    @APILocals(name = "moveLayout", type = HorizontalLayout.class),
                    @APILocals(name = "footer", type = HorizontalLayout.class),
                    @APILocals(name = "content", type = VerticalLayout.class)})
    public void create() {
        setHeaderTitle(loc.getValue(M_L.LABEL_MASS_EDIT) + ": " + StringUtils.defaultString(root.getName()));
        setWidth("1400px");
        setMaxWidth("96%");
        setHeight("85%");
        setModality(ModalityMode.STRICT);
        setCloseOnOutsideClick(false);
        UIUtils.fitPhone(this, true);

        Span hint = new Span(loc.getValue(M_L.HELP_LOREBOOK_MASS_EDIT));
        hint.addClassName(CssStyles.HINT_TEXT);

        lockedHint = new Span(loc.getValue(M_L.LABEL_LOCKED_BY_AGENT));
        lockedHint.addClassName(CssStyles.HINT_TEXT);
        lockedHint.setVisible(false);

        allBox = new Checkbox();
        allBox.addValueChangeListener(event -> {
            if (event.isFromClient()) {
                rows.stream().filter(row -> !row.locked).forEach(row -> row.checked = event.getValue());
                grid.getDataProvider().refreshAll();
                updateButtons();
            }
        });
        UIUtils.addTooltip(allBox, loc.getValue(L.LABEL_SELECT_ALL));

        grid = new Grid<>();
        grid.setSizeFull();
        grid.addThemeVariants(GridVariant.LUMO_COMPACT);
        grid.addComponentColumn(this::checkbox).setHeader(allBox).setFlexGrow(0).setWidth(UIConstants.TOOL_COLUMN_SIZE);
        grid.addComponentColumn(this::enabledBox).setHeader("").setFlexGrow(0).setWidth(UIConstants.TOOL_COLUMN_SIZE);
        grid.addComponentColumn(this::nameField).setHeader(loc.getValue(M_L.LABEL_ENTRY_NAME)).setFlexGrow(2);
        grid.addComponentColumn(this::orderField).setHeader(loc.getValue(M_L.LABEL_ORDER)).setFlexGrow(0)
                .setWidth(UIConstants.TOOL_COLUMN_SIZE_LARGE);
        grid.addComponentColumn(this::bookBox).setHeader(loc.getValue(M_L.LABEL_LOREBOOK)).setFlexGrow(2);
        grid.addComponentColumn(this::tagsBox).setHeader(loc.getValue(M_L.LABEL_TAGS)).setFlexGrow(2);
        grid.addComponentColumn(this::filteringModeBox).setHeader(loc.getValue(M_L.LABEL_FILTERING_MODE)).setFlexGrow(0)
                .setWidth(COMBO_COLUMN_SIZE);
        grid.addComponentColumn(this::filteringField).setHeader(loc.getValue(M_L.LABEL_FILTERING)).setFlexGrow(1)
                .setWidth(TEXT_COLUMN_SIZE);
        grid.addComponentColumn(this::insertionModeBox).setHeader(loc.getValue(M_L.LABEL_INSERTION_MODE)).setFlexGrow(0)
                .setWidth(COMBO_COLUMN_SIZE);
        grid.addComponentColumn(this::negativeTagsBox).setHeader(loc.getValue(M_L.LABEL_NEGATIVE_TAGS)).setFlexGrow(2);
        grid.addComponentColumn(this::activationContextBox).setHeader(loc.getValue(M_L.LABEL_ACTIVATION_CONTEXT)).setFlexGrow(0)
                .setWidth(COMBO_COLUMN_SIZE);
        grid.addComponentColumn(this::activationPartsField).setHeader(loc.getValue(M_L.LABEL_PARTS)).setFlexGrow(0)
                .setWidth(UIConstants.TOOL_COLUMN_SIZE_LARGE);
        grid.addComponentColumn(row -> messageField(row, true)).setHeader(loc.getValue(M_L.LABEL_FROM_MESSAGE)).setFlexGrow(0)
                .setWidth(UIConstants.TOOL_COLUMN_SIZE_LARGE);
        grid.addComponentColumn(row -> messageField(row, false)).setHeader(loc.getValue(M_L.LABEL_TO_MESSAGE)).setFlexGrow(0)
                .setWidth(UIConstants.TOOL_COLUMN_SIZE_LARGE);
        grid.addComponentColumn(this::noteField).setHeader(loc.getValue(M_L.LABEL_NOTE)).setFlexGrow(1)
                .setWidth(TEXT_COLUMN_SIZE);
        grid.addComponentColumn(this::contentCell).setHeader(loc.getValue(M_L.LABEL_CONTENT)).setFlexGrow(4)
                .setWidth(CONTENT_COLUMN_SIZE);

        targetBox = new ComboBox<>(loc.getValue(M_L.LABEL_MOVE_TO_LOREBOOK));
        targetBox.setItemLabelGenerator(book -> StringUtils.defaultString(book.getName()));
        targetBox.addValueChangeListener(event -> updateButtons());
        moveChecked = new Button(loc.getValue(M_L.LABEL_MOVE_CHECKED), Solid.EXCHANGE_ALT.create(), event -> moveChecked());
        moveChecked.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        deleteChecked = new Button(loc.getValue(M_L.LABEL_DELETE_CHECKED), Solid.TRASH.create(), event -> deleteChecked());
        deleteChecked.addThemeVariants(ButtonVariant.LUMO_ERROR);
        Button refresh = new Button(loc.getValue(L.LABEL_REFRESH), Solid.REFRESH.create(), event -> reload());
        Button close = new Button(loc.getValue(L.LABEL_CLOSE), event -> close());
        HorizontalLayout moveLayout = new HorizontalLayout(targetBox, moveChecked, deleteChecked, refresh);
        moveLayout.setAlignItems(FlexComponent.Alignment.END);
        moveLayout.setWrap(true);
        HorizontalLayout footer = new HorizontalLayout(moveLayout, close);
        footer.setWidthFull();
        footer.setAlignItems(FlexComponent.Alignment.END);
        footer.setJustifyContentMode(FlexComponent.JustifyContentMode.BETWEEN);
        footer.setWrap(true);
        getFooter().add(footer);

        VerticalLayout content = new VerticalLayout(hint, lockedHint, grid);
        content.setSizeFull();
        content.setPadding(false);
        content.addClassName(CssStyles.MIN_HEIGHT_0);
        content.expand(grid);
        add(content);

        addOpenedChangeListener(event -> {
            if (!event.isOpened() && changed && onChange != null) {
                onChange.run();
            }
        });

        load();
        updateButtons();
    }

    /**
     * Reads the lorebooks, the locks and the entries again. The checks stay.
     */
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "loadedBooks", type = List.class),
                    @APILocals(name = "locked", type = Set.class),
                    @APILocals(name = "book", type = Lorebook.class),
                    @APILocals(name = "checked", type = Set.class),
                    @APILocals(name = "loaded", type = List.class),
                    @APILocals(name = "entry", type = LorebookEntry.class),
                    @APILocals(name = "row", type = LorebookMassEditDialog.Row.class),
                    @APILocals(name = "targets", type = List.class),
                    @APILocals(name = "e", type = Exception.class)})
    public void load() {
        try {
            List<Lorebook> loadedBooks = lorebookService.getLorebookTree(root);
            Set<Long> locked = new HashSet<>();
            for (Lorebook book : loadedBooks) {
                if (agentRunService.findLockingRun(book) != null) {
                    locked.add(book.getId());
                }
            }
            Set<Long> checked = new HashSet<>();
            rows.stream().filter(row -> row.checked).forEach(row -> checked.add(row.entry.getId()));
            List<Row> loaded = new ArrayList<>();
            for (Lorebook book : loadedBooks) {
                boolean isLocked = locked.contains(book.getId());
                for (LorebookEntry entry : lorebookEntryService.getEntriesForLorebook(book.getId())) {
                    Row row = new Row(entry, book, isLocked);
                    row.checked = !isLocked && checked.contains(entry.getId());
                    loaded.add(row);
                }
            }
            books.clear();
            books.addAll(loadedBooks);
            lockedBooks.clear();
            lockedBooks.addAll(locked);
            rows.clear();
            rows.addAll(loaded);
            sort();
            List<Lorebook> targets = books.stream().filter(book -> !lockedBooks.contains(book.getId())).toList();
            targetBox.setItems(targets);
            if (targetBox.getValue() != null && targets.stream().noneMatch(book -> Objects.equals(book.getId(), targetBox.getValue().getId()))) {
                targetBox.clear();
            }
            lockedHint.setVisible(!lockedBooks.isEmpty());
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /**
     * By the order of the entries, the ones with the same order by lorebook, then by name.
     */
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "byBook", type = Comparator.class)})
    private void sort() {
        Comparator<Row> byBook = Comparator.comparingInt(row -> indexOf(row.book));
        rows.sort(Comparator.comparingInt((Row row) -> row.entry.getOrder())
                .thenComparing(byBook)
                .thenComparing(row -> StringUtils.defaultString(row.entry.getName()), String.CASE_INSENSITIVE_ORDER));
        grid.setItems(rows);
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = int.class),
            parameters = {@APIParameter(name = "book", type = Lorebook.class)})
    private int indexOf(Lorebook book) {
        for (int i = 0; i < books.size(); i++) {
            if (Objects.equals(books.get(i).getId(), book.getId())) {
                return i;
            }
        }
        return books.size();
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = Checkbox.class),
            parameters = {@APIParameter(name = "row", type = LorebookMassEditDialog.Row.class)},
            locals = {@APILocals(name = "box", type = Checkbox.class)})
    private Checkbox checkbox(Row row) {
        Checkbox box = new Checkbox(row.checked);
        box.setEnabled(!row.locked);
        dimmed(box, row);
        box.addValueChangeListener(event -> {
            row.checked = event.getValue();
            updateButtons();
        });
        return box;
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = Checkbox.class),
            parameters = {@APIParameter(name = "row", type = LorebookMassEditDialog.Row.class)},
            locals = {@APILocals(name = "box", type = Checkbox.class)})
    private Checkbox enabledBox(Row row) {
        Checkbox box = new Checkbox(row.entry.isEnabled());
        box.setEnabled(!row.locked);
        box.addValueChangeListener(event -> {
            if (event.isFromClient()) {
                row.entry.setEnabled(Boolean.TRUE.equals(event.getValue()));
                save(row);
            }
        });
        return dimmed(box, row);
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = TextField.class),
            parameters = {@APIParameter(name = "row", type = LorebookMassEditDialog.Row.class)},
            locals = {@APILocals(name = "field", type = TextField.class)})
    private TextField nameField(Row row) {
        TextField field = new TextField();
        field.setWidthFull();
        field.setValue(StringUtils.defaultString(row.entry.getName()));
        field.setReadOnly(row.locked);
        field.addValueChangeListener(event -> {
            if (event.isFromClient()) {
                row.entry.setName(event.getValue());
                save(row);
            }
        });
        return dimmed(field, row);
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = IntegerField.class),
            parameters = {@APIParameter(name = "row", type = LorebookMassEditDialog.Row.class)},
            locals = {@APILocals(name = "field", type = IntegerField.class)})
    private IntegerField orderField(Row row) {
        IntegerField field = new IntegerField();
        field.setWidth("100px");
        field.setValue(row.entry.getOrder());
        field.setReadOnly(row.locked);
        field.addValueChangeListener(event -> {
            if (event.isFromClient() && event.getValue() != null) {
                row.entry.setOrder(event.getValue());
                if (save(row)) {
                    // the entry has its place by the new order
                    sort();
                }
            }
        });
        return dimmed(field, row);
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = ComboBox.class),
            parameters = {@APIParameter(name = "row", type = LorebookMassEditDialog.Row.class)},
            locals = {@APILocals(name = "box", type = ComboBox.class),
                    @APILocals(name = "items", type = List.class)})
    private ComboBox<Lorebook> bookBox(Row row) {
        ComboBox<Lorebook> box = new ComboBox<>();
        box.setWidthFull();
        box.setItemLabelGenerator(book -> StringUtils.defaultString(book.getName()));
        // the book of a locked entry is shown, nothing else can be picked
        List<Lorebook> items = row.locked ? List.of(row.book)
                : books.stream().filter(book -> !lockedBooks.contains(book.getId())).toList();
        box.setItems(items);
        items.stream().filter(book -> Objects.equals(book.getId(), row.book.getId())).findFirst().ifPresent(box::setValue);
        box.setEnabled(!row.locked);
        box.addValueChangeListener(event -> {
            if (event.isFromClient() && event.getValue() != null) {
                move(List.of(row), event.getValue());
            }
        });
        return dimmed(box, row);
    }

    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = TagMultiComboBox.class),
            parameters = {@APIParameter(name = "row", type = LorebookMassEditDialog.Row.class)},
            locals = {@APILocals(name = "box", type = TagMultiComboBox.class)})
    private TagMultiComboBox tagsBox(Row row) {
        TagMultiComboBox box = new TagMultiComboBox();
        box.setWidthFull();
        box.setForEntity(row.entry);
        box.setEnabled(!row.locked);
        return dimmed(box, row);
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = ComboBox.class),
            parameters = {@APIParameter(name = "row", type = LorebookMassEditDialog.Row.class)},
            locals = {@APILocals(name = "box", type = ComboBox.class)})
    private ComboBox<FilteringMode> filteringModeBox(Row row) {
        ComboBox<FilteringMode> box = new ComboBox<>();
        box.setWidthFull();
        box.setItems(FilteringMode.values());
        box.setItemLabelGenerator(mode -> loc.getValue(loc.getFilteringMode(mode)));
        box.setValue(row.entry.getFilteringMode());
        box.setEnabled(!row.locked);
        box.addValueChangeListener(event -> {
            if (event.isFromClient()) {
                row.entry.setFilteringMode(event.getValue());
                save(row);
            }
        });
        return dimmed(box, row);
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = TextField.class),
            parameters = {@APIParameter(name = "row", type = LorebookMassEditDialog.Row.class)},
            locals = {@APILocals(name = "field", type = TextField.class)})
    private TextField filteringField(Row row) {
        TextField field = new TextField();
        field.setWidthFull();
        field.setValue(StringUtils.defaultString(row.entry.getFiltering()));
        field.setReadOnly(row.locked);
        field.addValueChangeListener(event -> {
            if (event.isFromClient()) {
                row.entry.setFiltering(event.getValue());
                save(row);
            }
        });
        return dimmed(field, row);
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = ComboBox.class),
            parameters = {@APIParameter(name = "row", type = LorebookMassEditDialog.Row.class)},
            locals = {@APILocals(name = "box", type = ComboBox.class)})
    private ComboBox<InsertionMode> insertionModeBox(Row row) {
        ComboBox<InsertionMode> box = new ComboBox<>();
        box.setWidthFull();
        box.setItems(InsertionMode.values());
        box.setItemLabelGenerator(mode -> loc.getValue(loc.getInsertionMode(mode)));
        box.setValue(row.entry.getInsertionMode());
        box.setEnabled(!row.locked);
        box.addValueChangeListener(event -> {
            if (event.isFromClient()) {
                row.entry.setInsertionMode(event.getValue());
                save(row);
            }
        });
        return dimmed(box, row);
    }

    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = TagMultiComboBox.class),
            parameters = {@APIParameter(name = "row", type = LorebookMassEditDialog.Row.class)},
            locals = {@APILocals(name = "box", type = TagMultiComboBox.class)})
    private TagMultiComboBox negativeTagsBox(Row row) {
        TagMultiComboBox box = new TagMultiComboBox(null, true);
        box.setWidthFull();
        box.setForEntity(row.entry, true);
        box.setEnabled(!row.locked);
        return dimmed(box, row);
    }

    @PublicAPI(from = "1.7.0",
            returns = @APIReturn(type = ComboBox.class),
            parameters = {@APIParameter(name = "row", type = LorebookMassEditDialog.Row.class)},
            locals = {@APILocals(name = "box", type = ComboBox.class)})
    private ComboBox<ActivationContext> activationContextBox(Row row) {
        ComboBox<ActivationContext> box = new ComboBox<>();
        box.setWidthFull();
        box.setItems(ActivationContext.values());
        box.setItemLabelGenerator(context -> loc.getValue(loc.getActivationContext(context)));
        box.setValue(row.entry.getActivationContext());
        box.setAllowCustomValue(false);
        box.setEnabled(!row.locked);
        box.addValueChangeListener(event -> {
            if (event.isFromClient() && event.getValue() != null) {
                row.entry.setActivationContext(event.getValue());
                save(row);
            }
        });
        return dimmed(box, row);
    }

    @PublicAPI(from = "1.7.0",
            returns = @APIReturn(type = IntegerField.class),
            parameters = {@APIParameter(name = "row", type = LorebookMassEditDialog.Row.class)},
            locals = {@APILocals(name = "field", type = IntegerField.class)})
    private IntegerField activationPartsField(Row row) {
        IntegerField field = new IntegerField();
        field.setWidth("100px");
        field.setMin(1);
        field.setValue(row.entry.getActivationParts());
        field.setReadOnly(row.locked);
        field.addValueChangeListener(event -> {
            if (event.isFromClient() && event.getValue() != null) {
                row.entry.setActivationParts(event.getValue());
                save(row);
            }
        });
        return dimmed(field, row);
    }

    /**
     * The first or the last part (the number of the outline) the entry is used for; empty = no limit.
     */
    @PublicAPI(from = "1.7.0",
            returns = @APIReturn(type = IntegerField.class),
            parameters = {@APIParameter(name = "row", type = LorebookMassEditDialog.Row.class),
                    @APIParameter(name = "from", type = boolean.class)},
            locals = {@APILocals(name = "field", type = IntegerField.class)})
    private IntegerField messageField(Row row, boolean from) {
        IntegerField field = new IntegerField();
        field.setWidth("100px");
        field.setMin(1);
        field.setValue(from ? row.entry.getFromMessage() : row.entry.getToMessage());
        field.setReadOnly(row.locked);
        field.addValueChangeListener(event -> {
            if (event.isFromClient()) {
                if (from) {
                    row.entry.setFromMessage(event.getValue());
                } else {
                    row.entry.setToMessage(event.getValue());
                }
                save(row);
            }
        });
        return dimmed(field, row);
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = TextField.class),
            parameters = {@APIParameter(name = "row", type = LorebookMassEditDialog.Row.class)},
            locals = {@APILocals(name = "field", type = TextField.class)})
    private TextField noteField(Row row) {
        TextField field = new TextField();
        field.setWidthFull();
        field.setValue(StringUtils.defaultString(row.entry.getComment()));
        field.setReadOnly(row.locked);
        field.addValueChangeListener(event -> {
            if (event.isFromClient()) {
                row.entry.setComment(event.getValue());
                save(row);
            }
        });
        return dimmed(field, row);
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = Div.class),
            parameters = {@APIParameter(name = "row", type = LorebookMassEditDialog.Row.class)},
            locals = {@APILocals(name = "text", type = String.class),
                    @APILocals(name = "cell", type = Div.class)})
    private Div contentCell(Row row) {
        String text = StringUtils.defaultString(row.entry.getText(null));
        Div cell = new Div(new Span(StringUtils.abbreviate(text, CONTENT_PREVIEW_LENGTH)));
        cell.addClassName(MarginaliaCssStyles.MASS_EDIT_CONTENT);
        return dimmed(cell, row);
    }

    /**
     * An entry of a locked lorebook is shown grayed out.
     */
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = Component.class),
            parameters = {@APIParameter(name = "component", type = Component.class),
                    @APIParameter(name = "row", type = LorebookMassEditDialog.Row.class)})
    private <T extends Component> T dimmed(T component, Row row) {
        if (row.locked) {
            component.addClassName(MarginaliaCssStyles.MULTI_TAG_LOCKED);
            UIUtils.addTooltip(component, loc.getValue(M_L.LABEL_LOCKED_BY_AGENT));
        }
        return component;
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class))
    private void updateButtons() {
        if (moveChecked != null) {
            moveChecked.setEnabled(targetBox.getValue() != null && rows.stream().anyMatch(row -> row.checked && !row.locked));
        }
        if (deleteChecked != null) {
            deleteChecked.setEnabled(rows.stream().anyMatch(row -> row.checked && !row.locked));
        }
    }

    /**
     * Saves the changed fields of the entry; false when it could not be saved (the lorebook was locked meanwhile), the
     * grid is then read again from the database.
     */
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = boolean.class),
            parameters = {@APIParameter(name = "row", type = LorebookMassEditDialog.Row.class)},
            locals = {@APILocals(name = "e", type = Exception.class)})
    private boolean save(Row row) {
        try {
            lorebookEntryService.save(row.entry);
            changed = true;
            return true;
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            reload();
            return false;
        }
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "target", type = Lorebook.class),
                    @APILocals(name = "checked", type = List.class)})
    private void moveChecked() {
        Lorebook target = targetBox.getValue();
        List<Row> checked = rows.stream().filter(row -> row.checked).toList();
        if (target == null || checked.isEmpty()) {
            Notification.warning(loc.getValue(M_L.MSG_MOVE_PICK_FIRST));
            return;
        }
        move(checked, target);
    }

    /**
     * Deletes the checked entries (to the trash) after the user confirms; the ones of a lorebook an agent works on stay.
     */
    @PublicAPI(from = "1.7.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "checked", type = List.class)})
    private void deleteChecked() {
        List<Row> checked = rows.stream().filter(row -> row.checked && !row.locked).toList();
        if (checked.isEmpty()) {
            return;
        }
        ConfirmDialog.show(String.format(loc.getValue(M_L.MSG_CONFIRM_DELETE_ENTRIES), checked.size()), () -> delete(checked));
    }

    /**
     * Deletes the entries; the ones of a lorebook an agent works on by now stay.
     */
    @PublicAPI(from = "1.7.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "targets", type = List.class)},
            locals = {@APILocals(name = "row", type = LorebookMassEditDialog.Row.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void delete(List<Row> targets) {
        int deleted = 0;
        try {
            for (Row row : targets) {
                if (row.locked) {
                    continue;
                }
                lorebookEntryService.delete(row.entry, false);
                deleted++;
            }
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
        if (deleted > 0) {
            changed = true;
        }
        reload();
    }

    /**
     * Moves the entries to the lorebook. The ones that are in it already, and the ones of a lorebook an agent works on by
     * now, stay; a lorebook an agent works on by now takes nothing.
     */
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "targets", type = List.class),
                    @APIParameter(name = "target", type = Lorebook.class)},
            locals = {@APILocals(name = "row", type = LorebookMassEditDialog.Row.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void move(List<Row> targets, Lorebook target) {
        int moved = 0;
        try {
            for (Row row : targets) {
                if (row.locked || Objects.equals(row.book.getId(), target.getId())) {
                    continue;
                }
                lorebookEntryService.move(row.entry, target);
                moved++;
            }
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
        if (moved > 0) {
            changed = true;
            Notification.success(String.format(loc.getValue(M_L.MSG_ENTRIES_MOVED), moved, StringUtils.defaultString(target.getName())));
        }
        reload();
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class))
    private void reload() {
        load();
        updateButtons();
    }

    // for the tests of the dialog

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = Grid.class))
    Grid<Row> getGrid() {
        return grid;
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = List.class))
    List<Row> getRows() {
        return rows;
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = List.class))
    List<Lorebook> getBooks() {
        return books;
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = ComboBox.class))
    ComboBox<Lorebook> getTargetBox() {
        return targetBox;
    }

    @PublicAPI(from = "1.7.0",
            returns = @APIReturn(type = Button.class))
    Button getDeleteChecked() {
        return deleteChecked;
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = Button.class))
    Button getMoveChecked() {
        return moveChecked;
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "row", type = LorebookMassEditDialog.Row.class),
                    @APIParameter(name = "checked", type = boolean.class)})
    void check(Row row, boolean checked) {
        row.checked = checked;
        updateButtons();
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "row", type = LorebookMassEditDialog.Row.class),
                    @APIParameter(name = "target", type = Lorebook.class)})
    void moveTo(Row row, Lorebook target) {
        move(List.of(row), target);
    }

    @PublicAPI(from = "1.7.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "checked", type = List.class)})
    void deleteCheckedNow() {
        List<Row> checked = rows.stream().filter(row -> row.checked && !row.locked).toList();
        if (!checked.isEmpty()) {
            delete(checked);
        }
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "row", type = LorebookMassEditDialog.Row.class),
                    @APIParameter(name = "order", type = int.class)})
    void setOrder(Row row, int order) {
        row.entry.setOrder(order);
        if (save(row)) {
            sort();
        }
    }
}
