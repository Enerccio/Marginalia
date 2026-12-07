package com.github.enerccio.marginalia.extensions.charactertracker.ui;

import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.widgets.ResizableTextArea;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.marginalia.extensions.UserSettingsForm;
import com.github.enerccio.marginalia.extensions.charactertracker.lore.LoreCharacterImport;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterTrackerSettings;
import com.github.enerccio.marginalia.extensions.charactertracker.service.CharacterTrackerService;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import static com.github.enerccio.marginalia.extensions.charactertracker.CharacterTrackerLocalization.*;

/**
 * The Character Tracker section of the user settings: the prompt of the import of characters from the lore with a model.
 */
@Configurable(preConstruction = true)
public class CharacterTrackerSettingsForm extends VerticalLayout implements UserSettingsForm {

    @Autowired
    private Localization loc;

    private final CharacterTrackerService service;
    private final TextArea promptArea = new TextArea();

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

        refresh();
    }

    @Override
    public void refresh() {
        try {
            settings = service.getSettings();
            promptArea.setValue(StringUtils.defaultString(settings.getImportPrompt()));
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /** Stores the values of the form into the user's settings, as the settings page saves. */
    @Override
    public void save(UserSetting userSetting) {
        // what the form does not show (the last choice of the dialog) stays as it was stored
        CharacterTrackerSettings current = service.getSettings(userSetting);
        // empty means the built-in prompt
        current.setImportPrompt(StringUtils.defaultIfBlank(promptArea.getValue(), null));
        settings = current;
        service.saveSettings(current, userSetting);
    }
}
