package com.github.enerccio.marginalia.extensions.charactertracker.service;

import com.github.enerccio.marginalia.extensions.InheritedSetting;
import com.github.enerccio.marginalia.extensions.InheritedSettingRegistry;

import static com.github.enerccio.marginalia.extensions.charactertracker.CharacterTrackerLocalization.*;

/**
 * The settings of the plugin that books and folders inherit (see {@code InheritedSettingRegistry}): the system messages of the reading of
 * the relationships and of their tidy. Their user level is the text the user saved in the Character Tracker section of the settings, their
 * last level the built-in wording in the prompt language.
 */
public final class RelationInherited {

    public static final String EXTRACTION_PROMPT = "charactertracker.relationsPrompt";
    public static final String TIDY_PROMPT = "charactertracker.relationsTidyPrompt";

    private RelationInherited() {
    }

    /**
     * Registers the two prompts.
     *
     * @param owner the symbolic name of the bundle
     * @param user  the user level, it must not write (it is asked when a setting is resolved)
     */
    public static void register(InheritedSettingRegistry registry, String owner, UserPrompts user) {
        registry.register(owner, InheritedSetting.textArea(EXTRACTION_PROMPT, () -> T.localized(RELATIONSHIPS_PROMPT))
                .group(() -> T.localized(CHARACTER_TRACKER))
                .help(() -> T.localized(THE_SYSTEM_MESSAGE_OF_THE_READING))
                .userValue(() -> user.get(EXTRACTION_PROMPT))
                .fallback(() -> T.defaults().extractionSystem()));
        registry.register(owner, InheritedSetting.textArea(TIDY_PROMPT, () -> T.localized(RELATIONSHIPS_TIDY_PROMPT))
                .group(() -> T.localized(CHARACTER_TRACKER))
                .help(() -> T.localized(THE_SYSTEM_MESSAGE_OF_THE_TIDY))
                .userValue(() -> user.get(TIDY_PROMPT))
                .fallback(() -> T.defaults().tidySystem()));
    }

    /** The user level of the prompts. */
    @FunctionalInterface
    public interface UserPrompts {

        /** What the user saved under {@code key}, {@code null} or blank for nothing. */
        String get(String key);
    }
}
