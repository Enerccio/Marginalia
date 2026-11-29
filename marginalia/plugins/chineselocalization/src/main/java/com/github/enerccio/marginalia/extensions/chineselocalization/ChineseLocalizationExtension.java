package com.github.enerccio.marginalia.extensions.chineselocalization;

import com.github.enerccio.marginalia.Defaults;
import com.github.enerccio.llm.commons.domain.service.ExtensionService;
import com.github.enerccio.llm.commons.domain.service.OsgiService;
import com.github.enerccio.llm.commons.extensions.ExtensionHasLocalization;
import com.github.enerccio.marginalia.extensions.ExtensionHasLocalizedPrompts;
import com.github.enerccio.llm.commons.extensions.ApplicationExtension;
import com.github.enerccio.llm.commons.loc.LocalizationBundle;
import com.github.enerccio.llm.commons.loc.TextBundle;
import org.osgi.framework.Bundle;

import java.util.List;

/**
 * Adds Simplified Chinese to the languages of the UI and of the built-in prompts. There is nothing to do on load or
 * unload: Marginalia registers the bundles returned by {@link #getLocalizationBundles()} and {@link #getTextBundles()} and the prompts of
 * {@link #getPromptDefaults()} after the extension is loaded and removes them when it is unloaded.
 */
public class ChineseLocalizationExtension implements ApplicationExtension, ExtensionHasLocalization, ExtensionHasLocalizedPrompts {

    @Override
    public void onExtensionLoad(Bundle bundle, OsgiService parentService, ExtensionService extensionService) {
    }

    @Override
    public void onExtensionUnload(Bundle bundle, OsgiService parentService, ExtensionService extensionService) {
    }

    @Override
    public List<LocalizationBundle> getLocalizationBundles() {
        return List.of(new LocalizationBundleZH());
    }

    @Override
    public List<TextBundle<?>> getTextBundles() {
        return List.of(new MarginaliaLocalizationBundleZH());
    }

    @Override
    public List<Defaults> getPromptDefaults() {
        return List.of(new DefaultsZH());
    }

}
