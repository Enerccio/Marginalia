package com.github.enerccio.marginalia.ui.dialogs;

import com.github.enerccio.llm.commons.domain.traits.APILocals;
import com.github.enerccio.llm.commons.domain.traits.APIParameter;
import com.github.enerccio.llm.commons.domain.traits.APIReturn;
import com.github.enerccio.llm.commons.domain.traits.Extendable;
import com.github.enerccio.llm.commons.domain.traits.PublicAPI;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.widgets.DialogFocus;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.service.LorebookService;
import com.github.enerccio.marginalia.domain.service.impl.SillyTavernEntryConverter;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.marginalia.ui.widgets.NameRenamesField;
import com.github.enerccio.marginalia.utils.NameRenames;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.vaadin.flow.component.ModalityMode;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.List;
import java.util.function.Consumer;

/**
 * The second step of the import of SillyTavern world info: names to change in the new lorebook (old name, picked from the
 * names of the file or typed, and the new name), and whether the model is told about each rename
 * ({@link LorebookService#importFromSillytavern(String, String, NameRenames)}). Import with no rows imports the file as it is.
 */
@Configurable
@Extendable
public class SillyTavernRenamesDialog extends Dialog {

    @Autowired
    private Localization loc;

    @Autowired
    private LorebookService lorebookService;

    private final String json;
    private final String fileName;
    private final List<String> names;
    private final Consumer<Lorebook> onImported;
    private NameRenamesField renamesField;

    private SillyTavernRenamesDialog(String json, String fileName, List<String> names, Consumer<Lorebook> onImported) {
        this.json = json;
        this.fileName = fileName;
        this.names = names;
        this.onImported = onImported;
    }

    /**
     * Opens the dialog for an uploaded world info file; the callback gets the imported lorebook.
     *
     * @throws IllegalArgumentException when the file is not world info
     * @throws JsonParseException       when it is not JSON
     */
    public static void show(String json, String fileName, Consumer<Lorebook> onImported) {
        List<String> names = SillyTavernEntryConverter.names(SillyTavernEntryConverter.parse(new Gson(), json));
        SillyTavernRenamesDialog dialog = new SillyTavernRenamesDialog(json, fileName, names, onImported);
        dialog.create();
        dialog.open();
    }

    @PublicAPI(from = "1.13.1",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "announce", type = Checkbox.class),
                    @APILocals(name = "importButton", type = Button.class),
                    @APILocals(name = "layout", type = VerticalLayout.class)})
    private void create() {
        setCloseOnOutsideClick(false);
        setModality(ModalityMode.STRICT);
        setWidth("640px");
        UIUtils.fitPhone(this, false);
        setHeaderTitle(loc.getValue(M_L.LABEL_RENAME_NAMES));

        Checkbox announce = new Checkbox(loc.getValue(M_L.LABEL_ANNOUNCE_RENAMES), true);

        Button importButton = new Button(loc.getValue(M_L.LABEL_IMPORT), _ -> runImport(announce.getValue()));
        importButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        renamesField = new NameRenamesField(loc, names, importButton);

        VerticalLayout layout = new VerticalLayout(new Span(loc.getValue(M_L.MSG_RENAME_NAMES)), renamesField, announce);
        layout.setPadding(false);
        add(layout);

        getFooter().add(new Button(loc.getValue(L.LABEL_CANCEL), _ -> close()), importButton);
        DialogFocus.onOpen(this, renamesField.getFirstField());
    }

    @PublicAPI(from = "1.13.1",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "announce", type = boolean.class)},
            locals = {@APILocals(name = "renames", type = NameRenames.class),
                    @APILocals(name = "imported", type = Lorebook.class),
                    @APILocals(name = "e", type = RuntimeException.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void runImport(boolean announce) {
        NameRenames renames = new NameRenames(renamesField.getRenames(), announce);
        try {
            Lorebook imported = lorebookService.importFromSillytavern(json, fileName, renames);
            close();
            onImported.accept(imported);
        } catch (IllegalArgumentException | JsonParseException e) {
            Notification.warning(loc.getValue(M_L.MSG_INVALID_LOREBOOK_FILE));
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }
}
