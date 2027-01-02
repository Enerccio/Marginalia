package com.github.enerccio.marginalia.extensions.mangagenerator;

import com.github.enerccio.llm.commons.extensions.ModelReplacers;
import com.github.enerccio.marginalia.domain.service.ModelReferenceService;
import com.github.enerccio.llm.commons.extensions.UserExtensionContainer;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.llm.commons.extensions.ExtensionService;
import com.github.enerccio.llm.commons.extensions.ExtensionService.ExtendableMethodContext;
import com.github.enerccio.llm.commons.extensions.ExtensionService.ExtensionDecorator;
import com.github.enerccio.llm.commons.domain.service.NotificationService;
import com.github.enerccio.llm.commons.domain.service.OsgiService;
import com.github.enerccio.llm.commons.extensions.ExtensionHasCss;
import com.github.enerccio.llm.commons.extensions.ApplicationExtension;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicSettings;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ComicService;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ImageBridge;
import com.github.enerccio.marginalia.extensions.mangagenerator.model.MangaSettings;
import com.github.enerccio.marginalia.extensions.mangagenerator.service.MangaService;
import com.github.enerccio.marginalia.extensions.mangagenerator.ui.MangaDialog;
import com.github.enerccio.marginalia.extensions.mangagenerator.ui.MangaSettingsForm;
import com.github.enerccio.marginalia.extensions.mangagenerator.ui.MangaStyles;
import com.github.enerccio.llm.commons.ui.main.ApplicationEntryPoint;
import com.github.enerccio.marginalia.ui.main.Main;
import com.github.enerccio.marginalia.ui.menu.StoryMenuItem;
import com.github.enerccio.marginalia.ui.menu.StoryMenuRegistry;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import org.osgi.framework.Bundle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.Set;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/**
 * Adds <i>Manga Generator</i> to the settings menu of the story: a large window that turns the parts of the story into a manga
 * script and the image tags of it, and draws the pages of the script.
 */
@Configurable
public class MangaGeneratorExtension implements ApplicationExtension, ExtensionHasCss {

    @Autowired
    private ModelReplacers modelReplacers;

    @Autowired
    private ModelReferenceService modelReferences;

    @Autowired
    private UserExtensionContainer userExtensions;

    private static final String MENU_ITEM_KEY = "mangagenerator.open";
    /**
     * The sources of the notifications that a script, the tags or the translation of a section are written; the continuous mode is their
     * automatic run.
     */
    public static final String NOTIFY_SCRIPT = MangaSettings.KEY + ".script";
    public static final String NOTIFY_TAGS = MangaSettings.KEY + ".tags";
    public static final String NOTIFY_TRANSLATION = MangaSettings.KEY + ".translation";

    @Autowired
    private StoryMenuRegistry menuRegistry;

    @Autowired
    private NotificationService notificationService;

    private static final String SETTINGS_PANEL_KEY = MangaSettings.KEY + ".settingsPanel";

    /** The source of the notification that the drawing of pages is over. */
    public static final String NOTIFY_PAGES = MangaSettings.KEY + ".pages";

    private final MangaService mangaService = new MangaService();
    private ComicService comicService;

    @Override
    public void onExtensionLoad(Bundle bundle, OsgiService parentService, ExtensionService extensionService) {
        MangaGeneratorLog.install(parentService.createLogger(bundle));
        comicService = new ComicService(mangaService, new ImageBridge(parentService));
        // the models chosen for the extension, when the user replaces one by another one
        modelReplacers.register(bundle.getSymbolicName(), new ModelReplacers.Replacer(bundle.getSymbolicName(), () -> T.localized(MANGA_GENERATOR),
                replacement -> modelReferences.replace(replacement,
                        new ModelReferenceService.Places(Set.of(MangaSettings.KEY, ComicSettings.KEY),
                                Set.of("selectedAiId", "planAiId", "checkAiId")))));
        notificationService.register(bundle.getSymbolicName(), new NotificationService.Source(NOTIFY_SCRIPT, () -> T.localized(MANGA_GENERATOR_WRITE_A_SCRIPT), true));
        notificationService.register(bundle.getSymbolicName(), new NotificationService.Source(NOTIFY_TAGS, () -> T.localized(MANGA_GENERATOR_WRITE_THE_IMAGE_TAGS), true));
        notificationService.register(bundle.getSymbolicName(), new NotificationService.Source(NOTIFY_TRANSLATION, () -> T.localized(MANGA_GENERATOR_TRANSLATE_A_SCRIPT), true));
        notificationService.register(bundle.getSymbolicName(), new NotificationService.Source(NOTIFY_PAGES, () -> T.localized(MANGA_GENERATOR_DRAW_PAGES), true));
        // the story editor loads other books into the same instance, so the book is read when the item is chosen
        menuRegistry.register(bundle.getSymbolicName(),
                StoryMenuItem.tools(MENU_ITEM_KEY, l -> T.localized(MANGA_GENERATOR), story -> open(story.getCurrentManuscript()))
                        .icon(Solid.BOOK_OPEN::create));

        // the settings are a panel of Settings → Extension Settings; the page refreshes and saves the form (UserSettingsForm)
        userExtensions.register(bundle.getSymbolicName(),
                new UserExtensionContainer.Panel(SETTINGS_PANEL_KEY, loc -> T.localized(MANGA_GENERATOR_SETTINGS), () -> new MangaSettingsForm(mangaService, comicService)));

    }

    private void open(Manuscript manuscript) {
        if (manuscript == null) {
            Notification.warning(T.localized(OPEN_A_BOOK_FIRST));
            return;
        }
        new MangaDialog(manuscript, mangaService, comicService).open();
    }

    @Override
    public String getCss(ApplicationEntryPoint entryPoint) {
        // the window is opened from the workspace only
        return entryPoint instanceof Main ? MangaStyles.css() : null;
    }

    @Override
    public void onExtensionUnload(Bundle bundle, OsgiService osgiService, ExtensionService extensionService) {
        userExtensions.unregister(SETTINGS_PANEL_KEY);
        MangaGeneratorLog.reset();
        // the settings menus that are open hide the item and it runs nothing any more
        menuRegistry.unregisterAll(bundle.getSymbolicName());

    }
}
