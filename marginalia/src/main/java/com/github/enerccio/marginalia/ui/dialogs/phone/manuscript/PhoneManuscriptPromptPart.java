package com.github.enerccio.marginalia.ui.dialogs.phone.manuscript;

import com.github.enerccio.marginalia.ui.dialogs.manuscript.GenerationHold;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.github.enerccio.marginalia.extensions.InheritedSettingValues;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.marginalia.ui.dialogs.phone.PhoneManuscriptDialog;
import com.github.enerccio.marginalia.ui.dialogs.phone.PhoneManuscriptDialogPart;
import com.github.enerccio.marginalia.ui.widgets.ExtensionSettingsForm;
import com.github.enerccio.marginalia.ui.widgets.PromptSettingsForm;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;


@Configurable
@Extendable
/**
 * The prompts tab of the {@link PhoneManuscriptDialog}: the {@link PromptSettingsForm} of the book, every field in one
 * column. An empty field is inherited from the folders of the book, the user settings or the defaults, the form says
 * which.
 */
public class PhoneManuscriptPromptPart implements PhoneManuscriptDialogPart {

    @Autowired
    private Localization loc;

    private final PhoneManuscriptDialog parent;

    private PromptSettingsForm form;
    private ExtensionSettingsForm extensionForm;

    public PhoneManuscriptPromptPart(PhoneManuscriptDialog parent) {
        this.parent = parent;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = Component.class),
            locals = {@APILocals(name = "mainLayout", type = VerticalLayout.class)})
    @Override
    public Component create() throws Exception {
        VerticalLayout mainLayout = new VerticalLayout();
        mainLayout.setSizeFull();
        mainLayout.setPadding(true);
        mainLayout.setSpacing(true);
        mainLayout.addClassName(CssStyles.OVERFLOW_AUTO);

        form = new PromptSettingsForm("160px", this::autosave).create();
        form.components().forEach(mainLayout::add);
        extensionForm = new ExtensionSettingsForm("160px", this::autosave).create();
        if (!extensionForm.isEmpty()) {
            mainLayout.add(extensionForm.layout());
        }
        return mainLayout;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = Manuscript.class))
    private Manuscript refreshModel() throws Exception {
        return parent.refreshManuscript();
    }

    @PublicAPI(from = "1.6.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "manuscript", type = Manuscript.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void autosave() {
        try {
            Manuscript manuscript = refreshModel();
            if (manuscript == null) {
                return;
            }

            form.values().forEach((field, value) -> field.setOfBook(manuscript, value));
            extensionForm.values().forEach((key, value) -> InheritedSettingValues.set(manuscript, key, value));

            parent.save();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /**
     * Free from the inference on: the generation does not need the settings of the book (its prompt is built), only its part.
     */
    @PublicAPI(from = "1.8.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "hold", type = GenerationHold.class)})
    @Override
    public void setHold(GenerationHold hold) {
        setFrozen(hold != null && hold.isWhole());
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "frozen", type = boolean.class)})
    @Override
    public void setFrozen(boolean frozen) {
        // ignored, since tab will be unselectable
    }

    @PublicAPI(from = "1.6.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "manuscript", type = Manuscript.class)})
    @Override
    public void load(Manuscript manuscript) {
        if (manuscript == null) {
            return;
        }
        form.load(field -> field.ofBook(manuscript), manuscript.getFolder());
        extensionForm.load(key -> InheritedSettingValues.get(manuscript, key), manuscript.getFolder());
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class))
    @Override
    public void onTabLeave() throws Exception {

    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class))
    @Override
    public void onTabEnter() throws Exception {

    }
}
