package com.github.enerccio.marginalia.extensions;

import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;

/**
 * The content of a panel an extension puts into <i>Settings → Extension Settings</i> through the platform's
 * {@link com.github.enerccio.llm.commons.extensions.UserExtensionContainer}, when it edits values of the user's settings. The settings
 * page calls {@link #refresh()} when it loads the settings again and {@link #save(UserSetting)} when the user saves, before it saves its
 * own fields, so the extension needs no decorator of the page. A panel that only shows something does not implement it.
 */
public interface UserSettingsForm {

    /** Shows the values that are stored now (the settings were loaded again). */
    default void refresh() {
    }

    /**
     * Stores the values of the form into the user's settings (and saves them, as the extension's service does).
     *
     * @param userSetting the settings of the user, as the page loaded them
     */
    void save(UserSetting userSetting) throws Exception;
}
