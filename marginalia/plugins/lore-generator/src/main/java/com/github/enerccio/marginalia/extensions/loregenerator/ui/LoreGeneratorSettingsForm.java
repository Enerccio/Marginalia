package com.github.enerccio.marginalia.extensions.loregenerator.ui;

import com.github.enerccio.marginalia.extensions.UserSettingsForm;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.marginalia.extensions.loregenerator.model.LoreGeneratorData;
import com.github.enerccio.marginalia.extensions.loregenerator.service.LoreGeneratorService;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.widgets.ResizableTextArea;
import com.github.enerccio.llm.commons.ui.widgets.TemplateHints;
import com.github.enerccio.llm.commons.ui.widgets.TextAreaPopoverComponent;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import static com.github.enerccio.marginalia.extensions.loregenerator.LoreGeneratorLocalization.COMPACTION_PROMPT;
import static com.github.enerccio.marginalia.extensions.loregenerator.LoreGeneratorLocalization.T;

/**
 * The Lore Generator section of the user settings.
 */
@Configurable(preConstruction = true)
public class LoreGeneratorSettingsForm extends VerticalLayout implements UserSettingsForm {

    @Autowired
    private Localization loc;

    private final LoreGeneratorService loreGeneratorService;

    private TextAreaPopoverComponent compactionPromptArea;

    private LoreGeneratorData data;

    public LoreGeneratorSettingsForm(LoreGeneratorService loreGeneratorService) {
        this.loreGeneratorService = loreGeneratorService;

        setWidthFull();
        setPadding(true);
        setSpacing(true);

        compactionPromptArea = new TextAreaPopoverComponent(T.localized(COMPACTION_PROMPT));
        compactionPromptArea.setWidthFull();
        compactionPromptArea.setPlaceholder(T.defaults().compactionPrompt());
        ResizableTextArea.install(loc, compactionPromptArea, "160px");
        compactionPromptArea.setPopoverContent(TemplateHints.create(loc, compactionPromptArea,
                compactionPromptArea.getPopover(), null, T.defaults().compactionPrompt()));
        add(compactionPromptArea);

        refresh();
    }

    @Override
    public void refresh() {
        try {
            data = loreGeneratorService.getData();
            compactionPromptArea.setValue(StringUtils.defaultString(data.getCompactionPrompt()));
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
}
