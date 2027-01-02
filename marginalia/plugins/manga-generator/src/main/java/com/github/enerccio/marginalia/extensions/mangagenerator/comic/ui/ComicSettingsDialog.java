package com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui;

import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.ui.widgets.DialogShortcuts;
import com.github.enerccio.llm.commons.ui.widgets.ModelProtocolPicker;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicSettings;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ComicPrompts;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ComicService;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ImageBridge;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextArea;

import java.util.List;
import java.util.stream.Stream;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/** How the pages of the user are drawn, for all books. */
class ComicSettingsDialog extends Dialog {

    private static final int MIN_SIZE = 256;
    private static final int MAX_SIZE = 4096;

    ComicSettingsDialog(ComicDialog window) {
        ComicService service = window.service();
        ComicSettings settings = service.settings();
        setHeaderTitle(T.localized(DRAWING_SETTINGS));
        setWidth("56em");
        setMaxWidth("96vw");

        List<ImageBridge.Backend> backends = List.of();
        ModelProtocolPicker planner = new ModelProtocolPicker();
        ModelProtocolPicker checker = new ModelProtocolPicker();
        try {
            backends = service.images().backends();
            planner.setSelection(service.findAi(settings.planAiId), service.findProtocol(settings.planProtocolId));
            checker.setSelection(service.findAi(settings.checkAiId), service.findProtocol(settings.checkProtocolId));
        } catch (Exception e) {
            window.failed(e);
        }
        planner.setPlaceholder(T.localized(THE_ONE_OF_THE_SCRIPTS));
        checker.setPlaceholder(T.localized(THE_ONE_THAT_PLANS));

        Select<ImageBridge.Backend> sheets = backends(SHEET_BACKEND, SHEET_BACKEND_HELP, backends, settings.sheetBackend);
        Select<ImageBridge.Backend> panels = backends(PANEL_BACKEND, PANEL_BACKEND_HELP, backends, settings.panelBackend);
        LoraFields sheetLora = new LoraFields(SHEET_LORA, service.images(), sheets, settings.sheetLora, settings.sheetLoraStrength);
        LoraFields panelLora = new LoraFields(PANEL_LORA, service.images(), panels, settings.panelLora, settings.panelLoraStrength);

        Checkbox check = new Checkbox(T.localized(CHECK_THE_PANELS), settings.check);
        IntegerField rounds = new IntegerField(T.localized(CORRECTION_ROUNDS));
        rounds.setHelperText(T.localized(CORRECTION_ROUNDS_HELP));
        rounds.setMin(0);
        rounds.setMax(10);
        rounds.setStepButtonsVisible(true);
        rounds.setValue(settings.rounds);
        Checkbox strict = new Checkbox(T.localized(CHECK_BEFORE_THE_NEXT), settings.strict);
        strict.setHelperText(T.localized(CHECK_BEFORE_THE_NEXT_HELP));

        Checkbox poses = new Checkbox(T.localized(POSES_WHERE_NEEDED), settings.poses);
        poses.setHelperText(T.localized(POSES_WHERE_NEEDED_HELP));

        IntegerField wideWidth = size(WIDE_WIDTH, settings.wideWidth);
        IntegerField wideHeight = size(WIDE_HEIGHT, settings.wideHeight);
        IntegerField halfWidth = size(HALF_WIDTH, settings.halfWidth);
        IntegerField halfHeight = size(HALF_HEIGHT, settings.halfHeight);
        IntegerField sheetWidth = size(SHEET_WIDTH, settings.sheetWidth);
        IntegerField sheetHeight = size(SHEET_HEIGHT, settings.sheetHeight);
        IntegerField[] numbers = {wideWidth, wideHeight, halfWidth, halfHeight, sheetWidth, sheetHeight, rounds};

        TextArea style = area(PANEL_STYLE, EMPTY_OR_UNCHANGED_THE_BUILT, settings.style, ComicPrompts.STYLE);
        TextArea cast = area(CAST_PROMPT, CAST_PROMPT_HELP, settings.castPrompt, ComicPrompts.CAST);
        TextArea sheet = area(SHEET_PROMPT, EMPTY_OR_UNCHANGED_THE_BUILT_IN_PROMPT, settings.sheetPrompt, ComicPrompts.SHEET);
        TextArea plan = area(PLAN_PROMPT, EMPTY_OR_UNCHANGED_THE_BUILT_IN_PROMPT, settings.planPrompt, ComicPrompts.PLAN);
        TextArea checkPrompt = area(CHECK_PROMPT, EMPTY_OR_UNCHANGED_THE_BUILT_IN_PROMPT, settings.checkPrompt, ComicPrompts.CHECK);

        Span planHelp = hint(PLANNING_MODEL_HELP);
        Span checkHelp = hint(CHECKING_MODEL_HELP);
        VerticalLayout content = new VerticalLayout(new H4(T.localized(PLANNING_MODEL)), planHelp, planner, poses, new H4(T.localized(CHECKING_MODEL)), checkHelp, checker, check,
                row(rounds, strict), new H4(T.localized(DRAWING)), row(sheets, sheetLora.file, sheetLora.strength),
                row(panels, panelLora.file, panelLora.strength), row(wideWidth, wideHeight, halfWidth, halfHeight, sheetWidth, sheetHeight), style, cast, sheet, plan,
                checkPrompt);
        content.setPadding(false);
        add(content);

        Button save = new Button(T.localized(SAVE), e -> {
            if (Stream.of(numbers).anyMatch(field -> field.isInvalid() || field.getValue() == null)
                    || Stream.of(sheetLora.strength, panelLora.strength).anyMatch(field -> field.isInvalid() || field.getValue() == null)) {
                return;
            }
            try {
                ComicSettings changed = service.settings();
                changed.planAiId = planner.getAi() == null ? null : planner.getAi().getId();
                changed.planProtocolId = planner.getProtocol() == null ? null : planner.getProtocol().getId();
                changed.checkAiId = checker.getAi() == null ? null : checker.getAi().getId();
                changed.checkProtocolId = checker.getProtocol() == null ? null : checker.getProtocol().getId();
                // the choice stays while the Image Generator is not there to offer it
                changed.sheetBackend = sheets.getValue() == null ? changed.sheetBackend : sheets.getValue().id();
                changed.panelBackend = panels.getValue() == null ? changed.panelBackend : panels.getValue().id();
                if (sheetLora.usable()) {
                    changed.sheetLora = sheetLora.value();
                    changed.sheetLoraStrength = sheetLora.strength.getValue();
                }
                if (panelLora.usable()) {
                    changed.panelLora = panelLora.value();
                    changed.panelLoraStrength = panelLora.strength.getValue();
                }
                changed.check = check.getValue();
                changed.rounds = rounds.getValue();
                changed.strict = strict.getValue();
                changed.poses = poses.getValue();
                changed.wideWidth = wideWidth.getValue();
                changed.wideHeight = wideHeight.getValue();
                changed.halfWidth = halfWidth.getValue();
                changed.halfHeight = halfHeight.getValue();
                changed.sheetWidth = sheetWidth.getValue();
                changed.sheetHeight = sheetHeight.getValue();
                changed.style = own(style, ComicPrompts.STYLE);
                changed.castPrompt = own(cast, ComicPrompts.CAST);
                changed.sheetPrompt = own(sheet, ComicPrompts.SHEET);
                changed.planPrompt = own(plan, ComicPrompts.PLAN);
                changed.checkPrompt = own(checkPrompt, ComicPrompts.CHECK);
                service.saveSettings(changed);
                close();
                window.refresh();
            } catch (Exception ex) {
                window.failed(ex);
            }
        });
        save.setThemeName("primary");
        getFooter().add(new Button(T.localized(CANCEL), e -> close()), save);
        DialogShortcuts.submitWith(save, sheetLora.strength, panelLora.strength, wideWidth, wideHeight, halfWidth, halfHeight, sheetWidth, sheetHeight, rounds, style, cast, sheet, plan, checkPrompt);
    }

    private static Select<ImageBridge.Backend> backends(String label, String help, List<ImageBridge.Backend> backends, String chosen) {
        Select<ImageBridge.Backend> select = new Select<>();
        select.setLabel(T.localized(label));
        select.setHelperText(T.localized(help));
        select.setItems(backends);
        select.setItemLabelGenerator(backend -> backend == null ? "" : backend.references() == 0 ? backend.name()
                : backend.name() + " (" + T.localized(REFERENCE_PICTURES).formatted(backend.references()) + ")");
        select.setWidth("24em");
        backends.stream().filter(backend -> backend.id().equals(chosen)).findFirst().ifPresent(select::setValue);
        return select;
    }

    private static HorizontalLayout row(com.vaadin.flow.component.Component... fields) {
        HorizontalLayout row = new HorizontalLayout(fields);
        row.setWrap(true);
        return row;
    }

    private static Span hint(String text) {
        Span hint = new Span(T.localized(text));
        hint.addClassName(CssStyles.HINT_TEXT);
        return hint;
    }

    private static IntegerField size(String label, int value) {
        IntegerField field = new IntegerField(T.localized(label));
        field.setMin(MIN_SIZE);
        field.setMax(MAX_SIZE);
        field.setValue(value);
        return field;
    }

    private static TextArea area(String label, String help, String value, String builtIn) {
        TextArea area = new TextArea(T.localized(label));
        area.setWidthFull();
        area.setMaxHeight("18em");
        area.setHelperText(T.localized(help));
        area.setValue(value == null ? builtIn : value);
        return area;
    }

    private static String own(TextArea area, String builtIn) {
        String value = area.getValue().strip();
        return value.isEmpty() || value.equals(builtIn.strip()) ? null : value;
    }
}
