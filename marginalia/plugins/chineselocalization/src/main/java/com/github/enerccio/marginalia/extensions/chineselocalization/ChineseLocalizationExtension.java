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
 * Marginalia's texts and built-in prompts in Simplified Chinese. The language itself (the platform's texts and the
 * formats) is the extension {@code chinese-localization} of llm-vaadin-commons-extensions: without it Chinese is not
 * offered in the language selector, with it alone Marginalia's own texts are in English. There is nothing to do on load
 * or unload: Marginalia registers the texts of {@link #getTextBundles()} and the prompts of {@link #getPromptDefaults()}
 * after the extension is loaded and removes them when it is unloaded.
 */
public class ChineseLocalizationExtension implements ApplicationExtension, ExtensionHasLocalization, ExtensionHasLocalizedPrompts {

    @Override
    public void onExtensionLoad(Bundle bundle, OsgiService parentService, ExtensionService extensionService) {
    }

    @Override
    public void onExtensionUnload(Bundle bundle, OsgiService parentService, ExtensionService extensionService) {
    }

    /** None: the language is the platform's extension chinese-localization. */
    @Override
    public List<LocalizationBundle> getLocalizationBundles() {
        return List.of();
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
