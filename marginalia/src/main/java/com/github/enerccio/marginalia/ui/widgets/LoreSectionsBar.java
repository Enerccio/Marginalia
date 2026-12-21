package com.github.enerccio.marginalia.ui.widgets;

import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.model.LoreSection;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.marginalia.domain.model.LoreSections;
import com.github.enerccio.marginalia.loc.M_L;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * The sections of the content of a lorebook entry above the editor of their text: a tab for each section (its name, and its
 * rating when it has one) and, for the section that is open, its name, its rating, moving it and deleting it; and a button that
 * adds a section. An entry whose content is one unnamed section without a rating (the content of an entry without sections)
 * shows only the button. The bar works on its own copy of the sections and tells its owner every change: which section is open
 * ({@link #onSelect}) and the new list after a change of the sections themselves ({@link #onChange}); the text of a section is
 * edited by the owner.
 */
public class LoreSectionsBar extends HorizontalLayout {

    private final Localization loc;
    private final Tabs tabs = new Tabs();
    private final TextField nameField;
    private final ComboBox<ContentRating> ratingSelect;
    private final Button earlier;
    private final Button later;
    private final Button delete;
    private final Button add;
    private final List<Tab> tabList = new ArrayList<>();

    private LoreSections sections = new LoreSections();
    private String selected;
    private boolean showing;
    private Consumer<String> onSelect = name -> {
    };
    private Consumer<LoreSections> onChange = list -> {
    };
    private final List<Consumer<String>> selectListeners = new ArrayList<>();

    public LoreSectionsBar(Localization loc) {
        this.loc = loc;
        setWidthFull();
        setAlignItems(FlexComponent.Alignment.BASELINE);
        addClassName(CssStyles.FLEX_WRAP);
        setSpacing(false);
        getThemeList().add("spacing-xs");

        tabs.addThemeVariants(com.vaadin.flow.component.tabs.TabsVariant.LUMO_SMALL);
        tabs.addSelectedChangeListener(event -> {
            if (!showing && event.isFromClient() && event.getSelectedTab() != null) {
                select(sections.get(tabList.indexOf(event.getSelectedTab())).getName());
            }
        });

        nameField = new TextField();
        nameField.setPlaceholder(loc.getValue(M_L.LABEL_SECTION_NAME));
        nameField.setAriaLabel(loc.getValue(M_L.LABEL_SECTION_NAME));
        nameField.setValueChangeMode(ValueChangeMode.ON_CHANGE);
        nameField.addThemeVariants(com.vaadin.flow.component.textfield.TextFieldVariant.LUMO_SMALL);
        nameField.addValueChangeListener(event -> {
            if (event.isFromClient()) {
                rename(event.getValue());
            }
        });

        ratingSelect = ContentRatingSelect.forLorebook(loc);
        ratingSelect.setLabel(null);
        ratingSelect.setAriaLabel(loc.getValue(M_L.LABEL_CONTENT_RATING));
        ratingSelect.setWidth("150px");
        ratingSelect.addThemeVariants(com.vaadin.flow.component.combobox.ComboBoxVariant.LUMO_SMALL);
        UIUtils.addTooltip(ratingSelect, loc.getValue(M_L.HELP_LORE_SECTION_RATING));
        ratingSelect.addValueChangeListener(event -> {
            if (event.isFromClient() && current() != null) {
                current().setRating(event.getValue());
                changed();
            }
        });

        earlier = iconButton(Solid.ARROW_LEFT.create(), M_L.LABEL_MOVE_EARLIER, () -> move(-1));
        later = iconButton(Solid.ARROW_RIGHT.create(), M_L.LABEL_MOVE_LATER, () -> move(1));
        delete = iconButton(Solid.TRASH.create(), L.LABEL_DELETE, this::deleteCurrent);
        delete.addThemeVariants(ButtonVariant.LUMO_ERROR);

        add = new Button(loc.getValue(M_L.LABEL_ADD_SECTION), Solid.PLUS.create(), event -> addSection());
        add.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_TERTIARY);
        UIUtils.addTooltip(add, loc.getValue(M_L.HELP_LORE_SECTIONS));

        add(tabs, nameField, ratingSelect, earlier, later, delete, add);
        setFlexGrow(1, tabs);
    }

    private Button iconButton(com.vaadin.flow.component.Component icon, com.github.enerccio.llm.commons.loc.LocalizationKey text, Runnable action) {
        Button button = new Button(icon, event -> action.run());
        button.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ICON);
        button.setTooltipText(loc.getValue(text));
        button.setAriaLabel(loc.getValue(text));
        return button;
    }

    /** Called with the name of the section that is opened (also when the open one is gone and another takes its place). */
    public void onSelect(Consumer<String> listener) {
        this.onSelect = listener;
    }

    /**
     * Also called with the name of the opened section, after the owner's {@link #onSelect} (for an extension that shows something
     * of its own for some sections).
     */
    public void addSelectListener(Consumer<String> listener) {
        selectListeners.add(listener);
    }

    /** The name of the first section, the main one (null when there is none). */
    public String getFirstName() {
        return sections.isEmpty() ? null : sections.getFirst().getName();
    }

    /** The text of the entry's section of the name; the first section when the name is null and there is none of it. */
    public static String textOf(LorebookEntry entry, String name) {
        LoreSection section = entry.getSections().named(name);
        if (section == null && !entry.getSections().isEmpty() && name == null) {
            section = entry.getSections().getFirst();
        }
        return section == null ? "" : section.getContent();
    }

    /** Sets the text of the entry's section of the name, which is added when the entry has not got it (another place removed it). */
    public static void setText(LorebookEntry entry, String name, String text) {
        LoreSection section = entry.getSections().named(name);
        if (section == null) {
            section = new LoreSection(name == null ? LoreSection.UNNAMED : name, null, "");
            entry.getSections().add(section);
        }
        section.setContent(text);
    }

    /** Called with the new sections after a section was added, renamed, rated, moved or deleted. */
    public void onChange(Consumer<LoreSections> listener) {
        this.onChange = listener;
    }

    /**
     * Shows the sections (the bar keeps a copy) with the one of the name open, else the first; an empty list gets one
     * {@link LoreSection#UNNAMED} section.
     */
    public void setSections(List<LoreSection> list, String open) {
        sections = new LoreSections(list).copy();
        if (sections.isEmpty()) {
            sections.add(new LoreSection(LoreSection.UNNAMED, null, ""));
        }
        LoreSection found = sections.named(open);
        selected = (found != null ? found : sections.getFirst()).getName();
        show();
    }

    /** The name of the open section. */
    public String getSelected() {
        return selected;
    }

    /** The sections as the bar has them (a copy). */
    public LoreSections getSections() {
        return sections.copy();
    }

    /** Puts the text into the open section of the bar's copy (for an owner that saves the whole list at once). */
    public void setSelectedContent(String text) {
        if (current() != null) {
            current().setContent(text);
        }
    }

    /** The text of the open section in the bar's copy. */
    public String getSelectedContent() {
        return current() == null ? "" : current().getContent();
    }

    public void setReadOnly(boolean readOnly) {
        nameField.setReadOnly(readOnly);
        ratingSelect.setReadOnly(readOnly);
        earlier.setEnabled(!readOnly);
        later.setEnabled(!readOnly);
        delete.setEnabled(!readOnly);
        add.setEnabled(!readOnly);
    }

    private LoreSection current() {
        return sections.named(selected);
    }

    private boolean plain() {
        return sections.size() == 1 && LoreSection.UNNAMED.equals(sections.getFirst().getName()) && sections.getFirst().getRating() == null;
    }

    private void show() {
        showing = true;
        try {
            tabs.removeAll();
            tabList.clear();
            for (LoreSection section : sections) {
                String label = section.getRating() == null ? section.getName()
                        : section.getName() + " · " + ContentRatingSelect.label(loc, section.getRating(), "");
                Tab tab = new Tab(label);
                tabList.add(tab);
                tabs.add(tab);
            }
            LoreSection open = current();
            tabs.setSelectedTab(tabList.get(sections.indexOf(open)));
            boolean plain = plain();
            tabs.setVisible(!plain);
            nameField.setVisible(!plain);
            ratingSelect.setVisible(!plain);
            earlier.setVisible(!plain && sections.size() > 1);
            later.setVisible(!plain && sections.size() > 1);
            delete.setVisible(!plain && sections.size() > 1);
            nameField.setValue(open.getName());
            nameField.setInvalid(false);
            ratingSelect.setValue(open.getRating() == null ? ContentRating.GENERAL : open.getRating());
            earlier.setEnabled(sections.indexOf(open) > 0);
            later.setEnabled(sections.indexOf(open) < sections.size() - 1);
        } finally {
            showing = false;
        }
    }

    private void select(String name) {
        selected = name;
        show();
        selected(name);
    }

    private void selected(String name) {
        onSelect.accept(name);
        for (Consumer<String> listener : List.copyOf(selectListeners)) {
            listener.accept(name);
        }
    }

    private void changed() {
        show();
        onChange.accept(sections.copy());
    }

    private void rename(String value) {
        String name = value == null ? "" : value.strip();
        LoreSection other = sections.named(name);
        if (name.isEmpty() || other != null && other != current()) {
            nameField.setInvalid(true);
            nameField.setErrorMessage(loc.getValue(name.isEmpty() ? M_L.ERROR_NAME_CANT_BE_EMPTY : M_L.ERROR_SECTION_NAME_TAKEN));
            return;
        }
        current().setName(name);
        selected = name;
        changed();
        selected(name);
    }

    private void move(int by) {
        LoreSection open = current();
        int at = sections.indexOf(open);
        int to = at + by;
        if (to < 0 || to >= sections.size()) {
            return;
        }
        sections.remove(at);
        sections.add(to, open);
        changed();
    }

    private void deleteCurrent() {
        LoreSection open = current();
        if (open == null || sections.size() < 2) {
            return;
        }
        ConfirmDialog.show(String.format(loc.getValue(M_L.MSG_DELETE_SECTION_CONFIRM), open.getName()), () -> {
            int at = sections.indexOf(open);
            sections.remove(open);
            selected = sections.get(Math.min(at, sections.size() - 1)).getName();
            changed();
            selected(selected);
        });
    }

    private void addSection() {
        LoreSection section = new LoreSection(sections.freeName(loc.getValue(M_L.LABEL_SECTION)), current() == null ? null : current().getRating(), "");
        sections.add(section);
        selected = section.getName();
        changed();
        selected(selected);
    }
}
