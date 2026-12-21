package com.github.enerccio.marginalia.ui.dialogs;

import com.vaadin.flow.data.value.ValueChangeMode;
import com.github.enerccio.marginalia.ui.widgets.ContentRatingSelect;
import com.github.enerccio.marginalia.ui.widgets.LoreSectionsBar;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.collections.FilteringMode;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.marginalia.domain.service.LorebookEntryService;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.marginalia.loc.MarginaliaLocalization;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.widgets.DialogFocus;
import com.github.enerccio.llm.commons.ui.widgets.DialogShortcuts;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.ModalityMode;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

/**
 * Edits the text of one lorebook entry without leaving the place it was opened from (the lorebook tab of the story editor):
 * the name, whether it is used, its filter and the way the filter is looked for, the content and the note. The rest of the
 * settings (tags, order, the activation settings) are edited in the lorebook editor. Saves when the user presses Save.
 */
@Configurable
public class LorebookEntryEditDialog extends Dialog {

    @Autowired
    private MarginaliaLocalization loc;

    @Autowired
    private LorebookEntryService lorebookEntryService;

    private final LorebookEntry entry;
    private final Runnable onSaved;

    private TextField nameField;
    private Checkbox enabledBox;
    private ComboBox<FilteringMode> filteringModeBox;
    private TextField filteringField;
    private TextArea payloadField;
    // the sections of the content: the text area edits the open one, the bar keeps the others until the save
    private LoreSectionsBar sectionsBar;
    private ComboBox<ContentRating> ratingSelect;
    private TextArea commentField;

    /**
     * @param entry   the entry to edit; it changes only when the user saves
     * @param onSaved told after the entry was saved, may be null
     */
    public LorebookEntryEditDialog(LorebookEntry entry, Runnable onSaved) {
        this.entry = entry;
        this.onSaved = onSaved;
    }

    public LorebookEntryEditDialog create() {
        setHeaderTitle(loc.getValue(M_L.LABEL_EDIT_ENTRY));
        setWidth("700px");
        setMaxWidth("96%");
        setModality(ModalityMode.STRICT);
        setCloseOnOutsideClick(false);
        UIUtils.fitPhone(this, true);

        nameField = new TextField(loc.getValue(M_L.LABEL_ENTRY_NAME));
        nameField.setWidthFull();
        nameField.setValue(StringUtils.defaultString(entry.getName()));

        enabledBox = new Checkbox(loc.getValue(M_L.LABEL_ENABLED), entry.isEnabled());

        filteringModeBox = new ComboBox<>(loc.getValue(M_L.LABEL_FILTERING_MODE));
        filteringModeBox.setItems(FilteringMode.values());
        filteringModeBox.setItemLabelGenerator(mode -> loc.getValue(loc.getFilteringMode(mode)));
        filteringModeBox.setAllowCustomValue(false);
        filteringModeBox.setValue(entry.getFilteringMode());
        filteringModeBox.setWidthFull();

        filteringField = new TextField(loc.getValue(M_L.LABEL_FILTERING));
        filteringField.setWidthFull();
        filteringField.setValue(StringUtils.defaultString(entry.getFiltering()));

        ratingSelect = ContentRatingSelect.forLorebook(loc);
        ratingSelect.setWidthFull();
        ratingSelect.setValue(entry.getRating() == null ? ContentRating.GENERAL : entry.getRating());
        ratingSelect.setHelperText(loc.getValue(M_L.HELP_LORE_ENTRY_RATING));

        sectionsBar = new LoreSectionsBar(loc);
        sectionsBar.setSections(entry.getSections(), null);

        payloadField = new TextArea(loc.getValue(M_L.LABEL_CONTENT));
        payloadField.setWidthFull();
        payloadField.setMinHeight("200px");
        payloadField.setValue(sectionsBar.getSelectedContent());
        payloadField.setValueChangeMode(ValueChangeMode.EAGER);
        payloadField.addValueChangeListener(event -> sectionsBar.setSelectedContent(event.getValue()));
        sectionsBar.onSelect(name -> payloadField.setValue(sectionsBar.getSelectedContent()));

        commentField = new TextArea(loc.getValue(M_L.LABEL_NOTE));
        commentField.setWidthFull();
        commentField.setValue(StringUtils.defaultString(entry.getComment()));

        VerticalLayout content = new VerticalLayout(nameField, enabledBox, filteringModeBox, filteringField, ratingSelect,
                sectionsBar, payloadField, commentField);
        content.setPadding(false);
        add(content);

        Button save = new Button(loc.getValue(L.LABEL_SAVE), event -> save());
        save.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        Button cancel = new Button(loc.getValue(L.LABEL_CANCEL), event -> close());
        getFooter().add(cancel, save);

        DialogFocus.onOpen(this, nameField);
        DialogShortcuts.submitWith(save, nameField, filteringField, payloadField, commentField);
        return this;
    }

    /**
     * Puts the fields into the entry and saves it; the dialog stays open when that fails.
     */
    void save() {
        if (StringUtils.isBlank(nameField.getValue())) {
            nameField.setInvalid(true);
            nameField.setErrorMessage(loc.getValue(M_L.ERROR_NAME_CANT_BE_EMPTY));
            return;
        }
        try {
            entry.setName(nameField.getValue());
            entry.setEnabled(enabledBox.getValue());
            entry.setFilteringMode(filteringModeBox.getValue() == null ? entry.getFilteringMode() : filteringModeBox.getValue());
            entry.setFiltering(filteringField.getValue());
            sectionsBar.setSelectedContent(payloadField.getValue());
            entry.setSections(sectionsBar.getSections());
            entry.setRating(ratingSelect.getValue());
            entry.setComment(commentField.getValue());
            lorebookEntryService.save(entry);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            return;
        }
        close();
        if (onSaved != null) {
            onSaved.run();
        }
    }

    // for the tests of the dialog

    TextField getNameField() {
        return nameField;
    }

    TextArea getPayloadField() {
        return payloadField;
    }

    LoreSectionsBar getSectionsBar() {
        return sectionsBar;
    }

    TextField getFilteringField() {
        return filteringField;
    }

    Checkbox getEnabledBox() {
        return enabledBox;
    }
}
