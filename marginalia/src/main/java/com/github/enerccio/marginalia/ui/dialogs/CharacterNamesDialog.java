package com.github.enerccio.marginalia.ui.dialogs;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.domain.model.impl.Protocol;
import com.github.enerccio.llm.commons.domain.service.AIService;
import com.github.enerccio.llm.commons.domain.service.CancellationToken;
import com.github.enerccio.llm.commons.domain.service.ProtocolService;
import com.github.enerccio.llm.commons.domain.service.SettingService;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.UIPushGuard;
import com.github.enerccio.llm.commons.ui.widgets.DialogFocus;
import com.github.enerccio.llm.commons.ui.widgets.DialogShortcuts;
import com.github.enerccio.llm.commons.ui.widgets.ModelProtocolPicker;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.marginalia.domain.service.CharacterNamesService;
import com.github.enerccio.marginalia.domain.service.CharacterNamesService.Change;
import com.github.enerccio.marginalia.domain.service.CharacterNamesService.Scene;
import com.github.enerccio.marginalia.domain.service.ManuscriptService;
import com.github.enerccio.marginalia.extensions.StoryCharactersRegistry.StoryCharacter;
import com.github.enerccio.marginalia.loc.M_L;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.DetachEvent;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.progressbar.ProgressBar;
import com.vaadin.flow.component.textfield.TextArea;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.List;

/**
 * Lets a model change the characters of scenes to the exact names of the characters of the book ({@link CharacterNamesService}): the
 * author chooses the model and whether only the names stay, then gets a table of the scenes that change, all ticked, and applies the
 * ticked ones. The Planner opens it, and the Converter for its turn details.
 */
@Configurable(preConstruction = true)
public class CharacterNamesDialog extends Dialog {

    /** The model the dialog starts with. */
    public record Model(AI ai, Protocol protocol) {
    }

    /** Stores the changes the author picked. */
    @FunctionalInterface
    public interface Apply {

        /** @return how many scenes were changed; the others were changed by someone else meanwhile */
        int apply(List<Change> changes) throws Exception;
    }

    @Autowired
    private CharacterNamesService characterNamesService;

    @Autowired
    private ManuscriptService manuscriptService;

    @Autowired
    private SettingService settingService;

    @Autowired
    private AIService aiService;

    @Autowired
    private ProtocolService protocolService;

    private final Localization loc;
    private final Manuscript book;
    private final List<Scene> scenes;
    private final List<StoryCharacter> characters;
    private final Apply apply;

    private final ModelProtocolPicker modelPicker = new ModelProtocolPicker();
    private final Checkbox namesOnly;
    private final TextArea instructions;
    private final Span info = new Span();
    private final Button matchButton = new Button();
    private final ProgressBar progress = new ProgressBar();
    private final Span status = new Span();
    private final Grid<Change> grid = new Grid<>();
    private final Button applyButton;

    private CancellationToken token;
    private boolean working;
    /** Counts the matchings: what a stopped one still tells is not shown. */
    private int runs;

    /**
     * Opens the dialog, or tells why there is nothing to match.
     *
     * @param model the model to start with, {@code null} for the one of the book, or the default of the user
     */
    public static void open(Localization loc, Manuscript book, List<Scene> scenes, Model model, Apply apply) {
        CharacterNamesDialog dialog = new CharacterNamesDialog(loc, book, scenes, model, apply);
        if (dialog.characters.isEmpty()) {
            Notification.warning(loc.getValue(M_L.MSG_MATCH_NAMES_NO_CHARACTERS));
            return;
        }
        dialog.open();
    }

    CharacterNamesDialog(Localization loc, Manuscript book, List<Scene> scenes, Model model, Apply apply) {
        this.loc = loc;
        this.book = book;
        this.scenes = scenes;
        this.apply = apply;
        this.characters = characterNamesService.characters(book);

        setHeaderTitle(loc.getValue(M_L.LABEL_MATCH_CHARACTER_NAMES));
        setWidth("min(1000px, 96vw)");
        setMaxHeight("92vh");
        // a click beside it would drop what the model found
        setCloseOnOutsideClick(false);
        UIUtils.fitPhone(this, true);

        try {
            Model start = model != null ? model : startModel();
            modelPicker.setSelection(usable(start.ai()), start.protocol() == null || start.protocol().isDeleted() ? null : start.protocol());
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
        modelPicker.addSelectionListener(this::updateControls);

        namesOnly = new Checkbox(loc.getValue(M_L.LABEL_MATCH_NAMES_ONLY));
        namesOnly.setHelperText(loc.getValue(M_L.HELP_MATCH_NAMES_ONLY));
        namesOnly.addValueChangeListener(_ -> updateControls());
        instructions = new TextArea(loc.getValue(M_L.LABEL_EXTRA_INSTRUCTIONS));
        instructions.setHelperText(loc.getValue(M_L.HELP_MATCH_NAMES_EXTRA));
        instructions.setWidthFull();
        instructions.setMaxRows(6);

        info.addClassName(CssStyles.HINT_TEXT);
        matchButton.addClickListener(_ -> {
            if (working) {
                stop();
            } else {
                start();
            }
        });
        status.addClassName(CssStyles.TEXT_SECONDARY);

        grid.setSelectionMode(Grid.SelectionMode.MULTI);
        grid.addThemeVariants(GridVariant.LUMO_COMPACT, GridVariant.LUMO_WRAP_CELL_CONTENT);
        grid.addColumn(change -> change.scene().title()).setHeader(loc.getValue(M_L.LABEL_SCENE)).setFlexGrow(2);
        grid.addComponentColumn(change -> cell(change.scene().pov(), change.pov()))
                .setHeader(loc.getValue(M_L.LABEL_POV_CHARACTER)).setFlexGrow(2);
        grid.addComponentColumn(change -> cell(change.scene().present(), change.present()))
                .setHeader(loc.getValue(M_L.LABEL_PRESENT_CHARACTERS)).setFlexGrow(4);
        grid.setWidthFull();
        grid.setHeight("45vh");
        grid.setVisible(false);
        grid.addSelectionListener(_ -> updateControls());

        VerticalLayout content = new VerticalLayout(modelPicker, namesOnly, instructions, info, matchButton, progress, status, grid);
        content.setPadding(false);
        content.getThemeList().add("spacing-s");
        add(content);

        applyButton = new Button(loc.getValue(M_L.LABEL_APPLY), _ -> applyPicked());
        applyButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        getFooter().add(new Button(loc.getValue(L.LABEL_CLOSE), _ -> close()), applyButton);

        DialogFocus.onOpen(this, instructions);
        DialogShortcuts.submitWith(matchButton, () -> working, instructions);
        updateControls();
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        super.onDetach(detachEvent);
        runs++;
        if (token != null) {
            token.cancel();
        }
    }

    private Model startModel() throws Exception {
        Manuscript current = manuscriptService.find(book);
        Manuscript stored = current != null ? current : book;
        if (usable(stored.getAi()) != null) {
            return new Model(stored.getAi(), stored.getProtocol());
        }
        UserSetting settings = settingService.getOrCreate(UserSetting.class);
        return new Model(settings.getDefaultModel() == null ? null : aiService.find(settings.getDefaultModel()),
                settings.getDefaultProtocol() == null ? null : protocolService.find(settings.getDefaultProtocol()));
    }

    private static AI usable(AI ai) {
        return ai == null || ai.isDeleted() ? null : ai;
    }

    /** The field as it is, or the old text and the new one under it. */
    private static Component cell(String before, String after) {
        Div cell = new Div();
        cell.addClassNames(CssStyles.PRE_WRAP, CssStyles.WRAP_ANYWHERE);
        if (StringUtils.equals(before, after)) {
            cell.setText(StringUtils.defaultString(after));
            return cell;
        }
        Span removed = new Span(StringUtils.defaultString(before));
        removed.addClassName(CssStyles.MERGE_DIFF_REMOVED);
        Span added = new Span(StringUtils.defaultString(after));
        added.addClassName(CssStyles.MERGE_DIFF_ADDED);
        cell.add(new Div(removed), new Div(added));
        return cell;
    }

    private void updateControls() {
        int open = characterNamesService.unmatched(scenes, characters, namesOnly.getValue()).size();
        info.setText(loc.getValue(M_L.MSG_MATCH_NAMES_INFO).formatted(open, scenes.size()));
        matchButton.setText(loc.getValue(working ? L.LABEL_STOP : M_L.LABEL_MATCH_CHARACTER_NAMES));
        matchButton.setIcon((working ? Solid.STOP : Solid.WAND_MAGIC_SPARKLES).create());
        matchButton.setEnabled(working || (open > 0 && modelPicker.getAi() != null));
        modelPicker.setEnabled(!working);
        namesOnly.setEnabled(!working);
        instructions.setReadOnly(working);
        progress.setVisible(working);
        applyButton.setEnabled(!working && grid.isVisible() && !grid.getSelectedItems().isEmpty());
    }

    private void start() {
        UI ui = UI.getCurrent();
        int run = ++runs;
        working = true;
        grid.setVisible(false);
        grid.setItems(List.of());
        showProgress(0, characterNamesService.unmatched(scenes, characters, namesOnly.getValue()).size());
        updateControls();
        try {
            token = characterNamesService.match(book, scenes, modelPicker.getAi(), modelPicker.getProtocol(), namesOnly.getValue(),
                    instructions.getValue(), new CharacterNamesService.Callback() {
                        @Override
                        public void onProgress(int done, int total) {
                            inPage(ui, run, () -> showProgress(done, total));
                        }

                        @Override
                        public void onFinished(List<Change> changes, Throwable error) {
                            inPage(ui, run, () -> {
                                show(changes);
                                if (error != null) {
                                    UIUtils.inferenceError(loc, error);
                                }
                            });
                        }
                    });
        } catch (Exception e) {
            show(List.of());
            UIUtils.inferenceError(loc, e);
        }
    }

    private void inPage(UI ui, int run, Runnable change) {
        ui.access(() -> {
            if (run == runs) {
                change.run();
            }
            UIPushGuard.push(ui);
        });
    }

    private void showProgress(int done, int total) {
        progress.setValue(total == 0 ? 0 : (double) done / total);
        // one request of a small book: nothing to count until it is over
        progress.setIndeterminate(done == 0);
        status.setText(loc.getValue(M_L.MSG_MATCH_NAMES_PROGRESS).formatted(done, total));
    }

    /** The matching ended, also when it was stopped or failed: the changes that were found, all ticked. */
    private void show(List<Change> changes) {
        working = false;
        token = null;
        status.setText(changes.isEmpty() ? loc.getValue(M_L.MSG_MATCH_NAMES_NO_CHANGES)
                : loc.getValue(M_L.MSG_MATCH_NAMES_FOUND).formatted(changes.size()));
        grid.setItems(changes);
        grid.setVisible(!changes.isEmpty());
        grid.asMultiSelect().select(changes);
        updateControls();
    }

    private void stop() {
        if (token != null) {
            token.cancel();
        }
    }

    private void applyPicked() {
        // in the order of the scenes, the selection has none
        List<Change> picked = grid.getListDataView().getItems().filter(grid.getSelectedItems()::contains).toList();
        if (picked.isEmpty()) {
            return;
        }
        try {
            int changed = apply.apply(picked);
            close();
            if (changed < picked.size()) {
                Notification.warning(loc.getValue(M_L.MSG_MATCH_NAMES_SKIPPED).formatted(changed, picked.size() - changed));
            } else {
                Notification.success(loc.getValue(M_L.MSG_MATCH_NAMES_APPLIED).formatted(changed));
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            Notification.warning(e.getMessage());
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }
}
