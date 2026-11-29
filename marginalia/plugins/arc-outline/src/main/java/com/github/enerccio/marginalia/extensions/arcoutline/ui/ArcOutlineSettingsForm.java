package com.github.enerccio.marginalia.extensions.arcoutline.ui;

import com.github.enerccio.marginalia.extensions.UserSettingsForm;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.marginalia.extensions.arcoutline.model.ArcOutlineSettings;
import com.github.enerccio.marginalia.extensions.arcoutline.service.ArcOutlineService;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.widgets.ResizableTextArea;
import com.github.enerccio.llm.commons.ui.widgets.TemplateHints;
import com.github.enerccio.llm.commons.ui.widgets.TextAreaPopoverComponent;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import static com.github.enerccio.marginalia.extensions.arcoutline.ArcOutlineLocalization.*;

/**
 * The Arc Outline section of the user settings.
 */
@Configurable(preConstruction = true)
public class ArcOutlineSettingsForm extends VerticalLayout implements UserSettingsForm {

    @Autowired
    private Localization loc;

    private final ArcOutlineService service;

    private final TextAreaPopoverComponent generationPromptArea;
    private final TextAreaPopoverComponent chapterGenerationPromptArea;
    private final TextAreaPopoverComponent importPromptArea;

    private ArcOutlineSettings settings;

    public ArcOutlineSettingsForm(ArcOutlineService service) {
        this.service = service;

        setWidthFull();
        setPadding(true);
        setSpacing(true);

        generationPromptArea = new TextAreaPopoverComponent(T.localized(ARC_GENERATION_PROMPT));
        generationPromptArea.setWidthFull();
        generationPromptArea.setPlaceholder(T.defaults().generationPrompt());
        generationPromptArea.setHelperText(T.localized(TEMPLATE_VARIABLES_BACKGROUNDLORE));
        ResizableTextArea.install(loc, generationPromptArea, "240px");
        generationPromptArea.setPopoverContent(TemplateHints.create(loc, generationPromptArea,
                generationPromptArea.getPopover(), null, T.defaults().generationPrompt()));
        add(generationPromptArea);

        chapterGenerationPromptArea = new TextAreaPopoverComponent(T.localized(CHAPTER_GENERATION_PROMPT));
        chapterGenerationPromptArea.setWidthFull();
        chapterGenerationPromptArea.setPlaceholder(T.defaults().chapterGenerationPrompt());
        chapterGenerationPromptArea.setHelperText(T.localized(TEMPLATE_VARIABLES_BACKGROUNDLORE_OUTLINE));
        ResizableTextArea.install(loc, chapterGenerationPromptArea, "240px");
        chapterGenerationPromptArea.setPopoverContent(TemplateHints.create(loc, chapterGenerationPromptArea,
                chapterGenerationPromptArea.getPopover(), null, T.defaults().chapterGenerationPrompt()));
        add(chapterGenerationPromptArea);

        importPromptArea = new TextAreaPopoverComponent(T.localized(STORY_IMPORT_PROMPT));
        importPromptArea.setWidthFull();
        importPromptArea.setPlaceholder(T.defaults().importPrompt());
        importPromptArea.setHelperText(T.localized(TEMPLATE_VARIABLES_BACKGROUNDLORE_EXISTINGARCS));
        ResizableTextArea.install(loc, importPromptArea, "240px");
        importPromptArea.setPopoverContent(TemplateHints.create(loc, importPromptArea,
                importPromptArea.getPopover(), null, T.defaults().importPrompt()));
        add(importPromptArea);

        refresh();
    }

    @Override
    public void refresh() {
        try {
            settings = service.getSettings();
            generationPromptArea.setValue(StringUtils.defaultString(settings.getGenerationPrompt()));
            chapterGenerationPromptArea.setValue(StringUtils.defaultString(settings.getChapterGenerationPrompt()));
            importPromptArea.setValue(StringUtils.defaultString(settings.getImportPrompt()));
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /** Stores the values of the form into the user's settings, as the settings page saves. */
    @Override
    public void save(UserSetting userSetting) {
        service.saveSettings(save(), userSetting);
    }

    /**
     * The settings with the values of the form; what the form does not show stays as it was loaded.
     */
    public ArcOutlineSettings save() {
        if (settings == null) {
            settings = new ArcOutlineSettings();
        }
        // empty means the default prompt is used
        settings.setGenerationPrompt(StringUtils.defaultIfBlank(generationPromptArea.getValue(), null));
        settings.setChapterGenerationPrompt(StringUtils.defaultIfBlank(chapterGenerationPromptArea.getValue(), null));
        settings.setImportPrompt(StringUtils.defaultIfBlank(importPromptArea.getValue(), null));
        return settings;
    }
}
