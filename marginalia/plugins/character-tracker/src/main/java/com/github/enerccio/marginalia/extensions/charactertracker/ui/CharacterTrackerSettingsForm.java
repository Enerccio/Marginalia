package com.github.enerccio.marginalia.extensions.charactertracker.ui;

import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.widgets.ResizableTextArea;
import com.github.enerccio.llm.commons.ui.widgets.TemplateHints;
import com.github.enerccio.llm.commons.ui.widgets.TextAreaPopoverComponent;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.marginalia.extensions.UserSettingsForm;
import com.github.enerccio.marginalia.extensions.charactertracker.lore.LoreCharacterImport;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterTrackerSettings;
import com.github.enerccio.marginalia.extensions.charactertracker.service.CharacterTrackerService;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextArea;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import static com.github.enerccio.marginalia.extensions.charactertracker.CharacterTrackerLocalization.*;

/**
 * The Character Tracker section of the user settings: the prompt of the import of characters from the lore with a model,
 * how many tokens of entries one of its requests takes at most, and the user level of the two prompts that follow the relationships in the
 * story, which books and folders inherit.
 */
@Configurable(preConstruction = true)
public class CharacterTrackerSettingsForm extends VerticalLayout implements UserSettingsForm {

    @Autowired
    private Localization loc;

    private final CharacterTrackerService service;
    private final TextArea promptArea = new TextArea();
    private final IntegerField tokensField = new IntegerField();

    private final TextAreaPopoverComponent relationsPromptArea;
    private final TextAreaPopoverComponent tidyPromptArea;

    private CharacterTrackerSettings settings;

    public CharacterTrackerSettingsForm(CharacterTrackerService service) {
        this.service = service;

        setWidthFull();
        setPadding(true);
        setSpacing(true);

        promptArea.setLabel(T.localized(LORE_IMPORT_PROMPT));
        promptArea.setHelperText(T.localized(THE_PROMPT_OF_IMPORT_CHARACTERS_WITH));
        promptArea.setPlaceholder(LoreCharacterImport.DEFAULT_PROMPT);
        promptArea.setWidthFull();
        ResizableTextArea.install(loc, promptArea, "240px");
        add(promptArea);

        tokensField.setLabel(T.localized(LORE_TOKENS_PER_REQUEST));
        tokensField.setHelperText(T.localized(AT_MOST_THIS_MANY_TOKENS_OF_LOREBOOK));
        tokensField.setMin((int) LoreCharacterImport.MIN_ENTRY_TOKENS);
        tokensField.setStep(1000);
        tokensField.setStepButtonsVisible(true);
        tokensField.setClearButtonVisible(true);
        add(tokensField);

        relationsPromptArea = prompt(RELATIONSHIPS_PROMPT, THE_SYSTEM_MESSAGE_OF_THE_READING, T.defaults().extractionSystem());
        tidyPromptArea = prompt(RELATIONSHIPS_TIDY_PROMPT, THE_SYSTEM_MESSAGE_OF_THE_TIDY, T.defaults().tidySystem());
        add(relationsPromptArea, tidyPromptArea);

        refresh();
    }

    private TextAreaPopoverComponent prompt(String label, String help, String builtIn) {
        TextAreaPopoverComponent area = new TextAreaPopoverComponent(T.localized(label));
        area.setWidthFull();
        area.setPlaceholder(builtIn);
        area.setHelperText(T.localized(help));
        ResizableTextArea.install(loc, area, "240px");
        area.setPopoverContent(TemplateHints.create(loc, area, area.getPopover(), null, builtIn));
        return area;
    }

    @Override
    public void refresh() {
        try {
            settings = service.getSettings();
            promptArea.setValue(StringUtils.defaultString(settings.getImportPrompt()));
            tokensField.setValue(settings.getImportTokensPerRequest());
            relationsPromptArea.setValue(StringUtils.defaultString(settings.getRelationsPrompt()));
            tidyPromptArea.setValue(StringUtils.defaultString(settings.getRelationsTidyPrompt()));
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /** Stores the values of the form into the user's settings, as the settings page saves. */
    @Override
    public void save(UserSetting userSetting) {
        // what the form does not show (the last choice of the dialog, the settings for new books) stays as it was stored
        CharacterTrackerSettings current = service.getSettings(userSetting);
        // empty means the built-in prompt
        current.setImportPrompt(StringUtils.defaultIfBlank(promptArea.getValue(), null));
        // empty means as much as the model's context takes
        Integer tokens = tokensField.getValue();
        current.setImportTokensPerRequest(tokens != null && tokens > 0 ? Math.max(tokens, (int) LoreCharacterImport.MIN_ENTRY_TOKENS) : null);
        // empty means the inherited or the built-in one
        current.setRelationsPrompt(StringUtils.defaultIfBlank(relationsPromptArea.getValue(), null));
        current.setRelationsTidyPrompt(StringUtils.defaultIfBlank(tidyPromptArea.getValue(), null));
        settings = current;
        service.saveSettings(current, userSetting);
    }
}
