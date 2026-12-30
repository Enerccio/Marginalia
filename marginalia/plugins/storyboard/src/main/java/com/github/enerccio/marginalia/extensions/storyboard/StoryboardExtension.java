package com.github.enerccio.marginalia.extensions.storyboard;

import com.github.enerccio.llm.commons.extensions.ModelReplacers;
import com.github.enerccio.marginalia.domain.service.ModelReferenceService;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.extensions.UserExtensionContainer;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.llm.commons.extensions.ExtensionService;
import com.github.enerccio.llm.commons.extensions.ExtensionService.ExtendableMethodContext;
import com.github.enerccio.llm.commons.extensions.ExtensionService.ExtensionDecorator;
import com.github.enerccio.llm.commons.domain.service.NotificationService;
import com.github.enerccio.llm.commons.domain.service.OsgiService;
import com.github.enerccio.llm.commons.extensions.ExtensionHasCss;
import com.github.enerccio.llm.commons.extensions.ApplicationExtension;
import com.github.enerccio.llm.commons.ui.main.ApplicationEntryPoint;
import com.github.enerccio.marginalia.ui.main.Main;
import com.github.enerccio.marginalia.ui.menu.StoryMenuItem;
import com.github.enerccio.marginalia.ui.menu.StoryMenuRegistry;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import org.osgi.framework.Bundle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;
import com.github.enerccio.marginalia.extensions.storyboard.model.StoryboardSettings;
import com.github.enerccio.marginalia.extensions.storyboard.service.StoryboardService;
import com.github.enerccio.marginalia.extensions.storyboard.ui.StoryboardDialog;
import com.github.enerccio.marginalia.extensions.storyboard.ui.StoryboardSettingsForm;
import com.github.enerccio.marginalia.extensions.storyboard.ui.StoryboardStyles;

import java.util.Set;

import static com.github.enerccio.marginalia.extensions.storyboard.StoryboardLocalization.*;

/** Adds <i>Storyboard</i> to the settings menu of the story: a window that turns parts of the story into a script and descriptions of video clips. */
@Configurable
public class StoryboardExtension implements ApplicationExtension, ExtensionHasCss {

    @Autowired
    private ModelReplacers modelReplacers;

    @Autowired
    private ModelReferenceService modelReferences;

    /** The sources of the notifications that a script and that the clips of a scene are written. */
    public static final String NOTIFY_SCRIPT = StoryboardSettings.KEY + ".script";
    public static final String NOTIFY_CLIPS = StoryboardSettings.KEY + ".clips";
    private static final String MENU_ITEM_KEY = "storyboard.open";
    private static final String SETTINGS_PANEL_KEY = StoryboardSettings.KEY + ".settingsPanel";

    @Autowired
    private UserExtensionContainer userExtensions;
    @Autowired
    private StoryMenuRegistry menuRegistry;
    @Autowired
    private NotificationService notificationService;

    private final StoryboardService service = new StoryboardService();

    @Override
    public void onExtensionLoad(Bundle bundle, OsgiService parentService, ExtensionService extensionService) {
        StoryboardLog.install(parentService.createLogger(bundle));
        // the model chosen for the extension, when the user replaces it by another one
        modelReplacers.register(bundle.getSymbolicName(), new ModelReplacers.Replacer(bundle.getSymbolicName(), () -> T.localized(STORYBOARD),
                replacement -> modelReferences.replace(replacement,
                        new ModelReferenceService.Places(Set.of(StoryboardSettings.KEY), Set.of("aiId")))));
        notificationService.register(bundle.getSymbolicName(), new NotificationService.Source(NOTIFY_SCRIPT, () -> T.localized(STORYBOARD_WRITE_A_SCRIPT), false));
        notificationService.register(bundle.getSymbolicName(), new NotificationService.Source(NOTIFY_CLIPS, () -> T.localized(STORYBOARD_MAKE_CLIPS), false));
        menuRegistry.register(bundle.getSymbolicName(),
                StoryMenuItem.tools(MENU_ITEM_KEY, l -> T.localized(STORYBOARD), story -> open(story.getCurrentManuscript())).icon(Solid.CLAPPERBOARD::create));
        userExtensions.register(bundle.getSymbolicName(),
                new UserExtensionContainer.Panel(SETTINGS_PANEL_KEY, loc -> T.localized(STORYBOARD_SETTINGS), () -> new StoryboardSettingsForm(service)));
    }

    private void open(Manuscript manuscript) {
        if (manuscript == null) {
            Notification.warning(T.localized(OPEN_A_BOOK_FIRST));
            return;
        }
        new StoryboardDialog(manuscript, service).open();
    }

    @Override
    public String getCss(ApplicationEntryPoint entryPoint) {
        return entryPoint instanceof Main ? StoryboardStyles.css() : null;
    }

    @Override
    public void onExtensionUnload(Bundle bundle, OsgiService osgiService, ExtensionService extensionService) {
        userExtensions.unregister(SETTINGS_PANEL_KEY);
        menuRegistry.unregisterAll(bundle.getSymbolicName());
        StoryboardLog.reset();
    }
}
