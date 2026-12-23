package com.github.enerccio.marginalia.ui.widgets;

import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.widgets.DialogShortcuts;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.marginalia.utils.NameRenames;
import com.vaadin.flow.component.Focusable;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * The names to change ({@link NameRenames}), a row for each: the old name, picked from the names given or typed, and the new name, with
 * a button that adds a row and one in each row that removes it. It starts with one empty row. Used by the import of world info and by
 * plugins (the Converter); what the names are changed in is up to the caller.
 */
public class NameRenamesField extends VerticalLayout {

    private record Row(ComboBox<String> from, TextField to, HorizontalLayout layout) {
        private boolean isEmpty() {
            return StringUtils.isBlank(from.getValue()) && StringUtils.isBlank(to.getValue());
        }
    }

    private final Localization loc;
    private final List<String> names;
    private final Button submitButton;
    private final List<Row> rows = new ArrayList<>();
    private final VerticalLayout rowsLayout = new VerticalLayout();

    /**
     * @param names        the names offered as the old ones
     * @param submitButton the main button of the dialog, Enter in a field clicks it
     */
    public NameRenamesField(Localization loc, List<String> names, Button submitButton) {
        this.loc = loc;
        this.names = names;
        this.submitButton = submitButton;
        setPadding(false);
        rowsLayout.setPadding(false);
        rowsLayout.setSpacing(true);
        Button addButton = new Button(loc.getValue(M_L.LABEL_ADD_RENAME), VaadinIcon.PLUS.create(), _ -> addRow("", "").from().focus());
        addButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
        add(rowsLayout, addButton);
        addRow("", "");
    }

    /**
     * The field the cursor goes to when the dialog opens, null when there is no row.
     */
    public Focusable<?> getFirstField() {
        return rows.isEmpty() ? null : rows.getFirst().from();
    }

    /**
     * Adds a row for each rename whose old name has no row yet; the empty rows go away when there is something to add.
     *
     * @return how many were added
     */
    public int addRenames(List<NameRenames.Rename> renames) {
        List<NameRenames.Rename> missing = renames.stream()
                .filter(rename -> rows.stream().noneMatch(row -> rename.from().equalsIgnoreCase(StringUtils.strip(row.from().getValue()))))
                .toList();
        if (!missing.isEmpty()) {
            List.copyOf(rows).stream().filter(Row::isEmpty).forEach(this::removeRow);
            missing.forEach(rename -> addRow(rename.from(), rename.to()));
        }
        return missing.size();
    }

    /**
     * The renames in the order of the rows, as they were typed ({@link NameRenames} leaves out the incomplete ones).
     */
    public List<NameRenames.Rename> getRenames() {
        return rows.stream().map(row -> new NameRenames.Rename(row.from().getValue(), row.to().getValue())).toList();
    }

    private Row addRow(String oldName, String newName) {
        ComboBox<String> from = new ComboBox<>();
        from.setPlaceholder(loc.getValue(M_L.LABEL_OLD_NAME));
        from.setAriaLabel(loc.getValue(M_L.LABEL_OLD_NAME));
        from.setItems(names);
        from.setAllowCustomValue(true);
        from.addCustomValueSetListener(event -> from.setValue(event.getDetail()));
        from.setClearButtonVisible(true);
        from.setWidthFull();
        if (StringUtils.isNotBlank(oldName)) {
            from.setValue(oldName);
        }

        TextField to = new TextField();
        to.setPlaceholder(loc.getValue(M_L.LABEL_NEW_NAME));
        to.setAriaLabel(loc.getValue(M_L.LABEL_NEW_NAME));
        to.setWidthFull();
        to.setValue(StringUtils.defaultString(newName));

        Button removeButton = new Button(VaadinIcon.CLOSE_SMALL.create());
        removeButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
        removeButton.setAriaLabel(loc.getValue(L.LABEL_REMOVE));
        removeButton.setTooltipText(loc.getValue(L.LABEL_REMOVE));

        HorizontalLayout rowLayout = new HorizontalLayout(from, new Span("→"), to, removeButton);
        rowLayout.setWidthFull();
        rowLayout.setAlignItems(FlexComponent.Alignment.CENTER);
        rowLayout.setFlexGrow(1, from, to);
        Row row = new Row(from, to, rowLayout);
        removeButton.addClickListener(_ -> removeRow(row));
        rows.add(row);
        rowsLayout.add(rowLayout);
        DialogShortcuts.submitWith(submitButton, from, to);
        return row;
    }

    private void removeRow(Row row) {
        rows.remove(row);
        rowsLayout.remove(row.layout());
    }
}
