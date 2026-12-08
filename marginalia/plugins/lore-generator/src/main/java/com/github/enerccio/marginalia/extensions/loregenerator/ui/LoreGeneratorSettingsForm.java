package com.github.enerccio.marginalia.extensions.loregenerator.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.ui.widgets.ResizableTextArea;
import com.github.enerccio.llm.commons.ui.widgets.TemplateHints;
import com.github.enerccio.llm.commons.ui.widgets.TextAreaPopoverComponent;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.marginalia.extensions.UserSettingsForm;
import com.github.enerccio.marginalia.extensions.loregenerator.model.LoreGeneratorData;
import com.github.enerccio.marginalia.extensions.loregenerator.model.PromptLibrary;
import com.github.enerccio.marginalia.extensions.loregenerator.service.LoreGeneratorService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.data.value.ValueChangeMode;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.ArrayList;
import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.loregenerator.LoreGeneratorLocalization.*;

/**
 * The Lore Generator section of the user settings: the saved generation prompts (listed, their text edited, new, renamed, duplicated
 * and deleted) and the compaction prompt. The changes are stored when the settings page saves.
 */
@Configurable(preConstruction = true)
public class LoreGeneratorSettingsForm extends VerticalLayout implements UserSettingsForm {

    @Autowired
    private Localization loc;

    private final LoreGeneratorService loreGeneratorService;

    private final Grid<String> prompts = new Grid<>();
    private final TextArea promptText = new TextArea(T.localized(PROMPT));
    private final Button rename = new Button(T.localized(RENAME), Solid.PEN.create(), _ -> selected(this::rename));
    private final Button duplicate = new Button(T.localized(DUPLICATE), Solid.COPY.create(), _ -> selected(this::duplicate));
    private final Button delete = new Button(T.localized(DELETE), Solid.TRASH.create(), _ -> selected(this::delete));
    private TextAreaPopoverComponent compactionPromptArea;

    private LoreGeneratorData data;

    public LoreGeneratorSettingsForm(LoreGeneratorService loreGeneratorService) {
        this.loreGeneratorService = loreGeneratorService;

        setWidthFull();
        setPadding(true);
        setSpacing(true);

        Span title = new Span(T.localized(GENERATION_PROMPTS));
        title.addClassName(CssStyles.TEXT_BOLD);
        Span hint = new Span(T.localized(GENERATION_PROMPTS_HINT));
        hint.addClassNames(CssStyles.HINT_TEXT, CssStyles.TEXT_S);

        Button add = new Button(T.localized(NEW), Solid.PLUS.create(), _ -> add());
        delete.addThemeVariants(ButtonVariant.LUMO_ERROR);
        HorizontalLayout toolbar = new HorizontalLayout(add, rename, duplicate, delete);
        toolbar.setWrap(true);
        for (Button button : new Button[]{add, rename, duplicate, delete}) {
            button.addThemeVariants(ButtonVariant.LUMO_SMALL);
        }

        prompts.addThemeVariants(GridVariant.LUMO_COMPACT, GridVariant.LUMO_ROW_STRIPES);
        prompts.setWidthFull();
        prompts.setHeight("200px");
        prompts.addColumn(name -> name).setHeader(T.localized(NAME)).setFlexGrow(1).setResizable(true);
        prompts.addColumn(this::preview).setHeader(T.localized(PROMPT)).setFlexGrow(3);
        prompts.addSelectionListener(_ -> showSelected());

        promptText.setWidthFull();
        ResizableTextArea.install(loc, promptText, "200px");
        promptText.setValueChangeMode(ValueChangeMode.LAZY);
        promptText.addValueChangeListener(event -> {
            String name = selectedName();
            if (event.isFromClient() && name != null && data != null) {
                data.getGenerationPrompts().put(name, event.getValue());
                prompts.getDataProvider().refreshItem(name);
            }
        });

        compactionPromptArea = new TextAreaPopoverComponent(T.localized(COMPACTION_PROMPT));
        compactionPromptArea.setWidthFull();
        compactionPromptArea.setPlaceholder(T.defaults().compactionPrompt());
        ResizableTextArea.install(loc, compactionPromptArea, "160px");
        compactionPromptArea.setPopoverContent(TemplateHints.create(loc, compactionPromptArea,
                compactionPromptArea.getPopover(), null, T.defaults().compactionPrompt()));

        add(title, hint, toolbar, prompts, promptText, compactionPromptArea);

        refresh();
    }

    @Override
    public void refresh() {
        try {
            data = loreGeneratorService.getData();
            compactionPromptArea.setValue(StringUtils.defaultString(data.getCompactionPrompt()));
            showPrompts(null);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /** Stores the values of the form into the user's settings, as the settings page saves. */
    @Override
    public void save(UserSetting userSetting) {
        loreGeneratorService.saveData(save(), userSetting);
    }

    /**
     * The data with the values of the form; what the form does not show stays as it was loaded.
     */
    public LoreGeneratorData save() {
        if (data == null) {
            data = new LoreGeneratorData();
        }
        // empty means the default prompt is used
        data.setCompactionPrompt(StringUtils.defaultIfBlank(compactionPromptArea.getValue(), null));
        return data;
    }

    // --- the generation prompts ---

    /** The list again, with {@code select} selected (the first prompt when null or gone). */
    private void showPrompts(String select) {
        if (data.getGenerationPrompts().isEmpty()) {
            // like the window: the default prompt comes back when the last one is gone
            data.getGenerationPrompts().put(LoreGeneratorService.DEFAULT_GENERATION_PROMPT, T.defaults().generationPrompt());
        }
        ArrayList<String> names = new ArrayList<>(data.getGenerationPrompts().keySet());
        prompts.setItems(names);
        prompts.select(select != null && names.contains(select) ? select : names.getFirst());
    }

    private String preview(String name) {
        String text = StringUtils.defaultString(data.getGenerationPrompts().get(name)).strip();
        int line = text.indexOf('\n');
        return line < 0 ? text : text.substring(0, line);
    }

    private String selectedName() {
        return prompts.getSelectedItems().stream().findFirst().orElse(null);
    }

    private void selected(Consumer<String> action) {
        String name = selectedName();
        if (name != null) {
            action.accept(name);
        }
    }

    private void showSelected() {
        String name = selectedName();
        rename.setEnabled(name != null);
        duplicate.setEnabled(name != null);
        delete.setEnabled(name != null);
        promptText.setEnabled(name != null);
        promptText.setValue(name == null ? "" : StringUtils.defaultString(data.getGenerationPrompts().get(name)));
    }

    private void add() {
        new SavePromptAsDialog(T.localized(NEW_PROMPT), "", name -> {
            if (!PromptLibrary.add(data, name)) {
                Notification.warning(String.format(T.localized(A_PROMPT_NAMED_S_ALREADY_EXISTS), name));
                return;
            }
            showPrompts(name);
            promptText.focus();
        }).open();
    }

    private void rename(String from) {
        new SavePromptAsDialog(T.localized(RENAME_PROMPT), from, to -> {
            if (!PromptLibrary.rename(data, from, to)) {
                Notification.warning(String.format(T.localized(A_PROMPT_NAMED_S_ALREADY_EXISTS), to));
                return;
            }
            showPrompts(to);
        }).open();
    }

    private void duplicate(String name) {
        showPrompts(PromptLibrary.duplicate(data, name, T.localized(COPY)));
    }

    private void delete(String name) {
        ConfirmDialog.show(T.localized(DELETE_PROMPT).formatted(name), () -> {
            PromptLibrary.delete(data, name);
            showPrompts(null);
        });
    }
}
