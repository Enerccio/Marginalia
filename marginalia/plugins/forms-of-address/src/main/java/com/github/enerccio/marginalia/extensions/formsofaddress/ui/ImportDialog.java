package com.github.enerccio.marginalia.extensions.formsofaddress.ui;

import com.github.enerccio.marginalia.extensions.formsofaddress.service.AddressService.Candidate;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.Span;
import org.apache.commons.lang3.StringUtils;

import java.util.List;
import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.formsofaddress.FormsOfAddressLocalization.*;

/**
 * Chooses the characters to import: those of the Character Tracker and the lorebook entries of the book. A lorebook has
 * places and things too, so nothing is checked at first; the content of an entry is the tooltip of its name.
 */
class ImportDialog extends Dialog {

    private static final int DESCRIPTION_LENGTH = 400;

    ImportDialog(List<Candidate> candidates, Consumer<List<String>> onImport) {
        setHeaderTitle(T.localized(IMPORT_CHARACTERS));
        setWidth("500px");
        setMaxWidth("95vw");

        Grid<Candidate> grid = new Grid<>();
        Button importButton = new Button(T.localized(IMPORT), _ -> {
            // in the order shown, not in the order they were checked
            onImport.accept(candidates.stream().filter(grid.getSelectedItems()::contains).map(Candidate::name).toList());
            close();
        });
        importButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        importButton.setEnabled(false);

        if (candidates.isEmpty()) {
            add(new Span(T.localized(NOTHING_TO_IMPORT)));
        } else {
            grid.setSelectionMode(Grid.SelectionMode.MULTI);
            grid.addThemeVariants(GridVariant.LUMO_NO_BORDER, GridVariant.LUMO_COMPACT);
            grid.addColumn(Candidate::name).setHeader(T.localized(NAME)).setFlexGrow(2)
                    .setTooltipGenerator(candidate -> StringUtils.trimToNull(StringUtils.abbreviate(candidate.description(), DESCRIPTION_LENGTH)));
            grid.addColumn(candidate -> T.localized(candidate.tracked() ? CHARACTER_TRACKER : LOREBOOK)).setHeader(T.localized(FROM)).setFlexGrow(1);
            grid.setItems(candidates);
            grid.setWidthFull();
            grid.setHeight("50vh");
            grid.addSelectionListener(e -> {
                int selected = e.getAllSelectedItems().size();
                importButton.setEnabled(selected > 0);
                importButton.setText(selected > 0 ? T.localized(IMPORT_D).formatted(selected) : T.localized(IMPORT));
            });
            add(grid);
        }
        getFooter().add(new Button(T.localized(CANCEL), _ -> close()), importButton);
    }
}
