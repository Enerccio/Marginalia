package com.github.enerccio.marginalia.extensions.reviewer;

import com.github.enerccio.llm.commons.extensions.ModelReplacers;
import com.github.enerccio.llm.commons.extensions.UserExtensionContainer;
import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.llm.commons.extensions.ExtensionService.ExtendableMethodContext;
import com.github.enerccio.llm.commons.extensions.ExtensionService.ExtensionDecorator;
import com.github.enerccio.llm.commons.extensions.ApplicationExtension;
import com.github.enerccio.llm.commons.extensions.ExtensionHasCss;
import com.github.enerccio.llm.commons.ui.main.ApplicationEntryPoint;
import com.github.enerccio.marginalia.extensions.reviewer.model.ReviewerSetting;
import com.github.enerccio.marginalia.extensions.reviewer.model.ReviewerSettings;
import com.github.enerccio.marginalia.extensions.reviewer.service.ReviewerService;
import com.github.enerccio.marginalia.extensions.reviewer.service.ThreadService;
import com.github.enerccio.marginalia.extensions.reviewer.ui.thread.ThreadDialog;
import com.github.enerccio.marginalia.extensions.reviewer.ui.thread.ThreadStyles;
import com.github.enerccio.marginalia.extensions.reviewer.ui.AdvancedOptionsDialog;
import com.github.enerccio.marginalia.extensions.reviewer.ui.ManuscriptProfileSelect;
import com.github.enerccio.marginalia.extensions.reviewer.ui.ReviewDialog;
import com.github.enerccio.marginalia.extensions.reviewer.ui.ReviewerSettingsForm;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.marginalia.ui.menu.*;
import com.github.enerccio.llm.commons.ui.menu.*;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.icon.VaadinIcon;
import org.osgi.framework.Bundle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

import static com.github.enerccio.marginalia.extensions.reviewer.ReviewerLocalization.*;
import com.github.enerccio.llm.commons.extensions.ExtensionService;

@Configurable
public class ReviewerExtension implements ApplicationExtension, ExtensionHasCss {

    @Autowired
    private ModelReplacers modelReplacers;

    @Autowired
    private ModelReferenceService modelReferences;

    @Autowired
    private UserExtensionContainer userExtensions;

    // the group of the menu of a part, which the items of the sub menu name in their path
    private static final String MENU_GROUP = "review";
    private static final String MENU_REVIEW = ReviewerSettings.KEY + ".review";
    private static final String MENU_VIEW = MENU_REVIEW + ".view";
    private static final String MENU_ADVANCED = MENU_REVIEW + ".advanced";
    private static final String MENU_DELETE = MENU_REVIEW + ".delete";
    private static final String MENU_THREAD = MENU_REVIEW + ".thread";
    private static final String MENU_THREAD_ADVANCED = MENU_REVIEW + ".threadAdvanced";
    private static final String MENU_THREAD_DELETE = MENU_REVIEW + ".threadDelete";
    private static final String SETTINGS_PANEL_KEY = ReviewerSettings.KEY + ".settingsPanel";
    /** The source of the notification that a review is generated, see {@code NotificationService}. */
    public static final String NOTIFY_REVIEW = ReviewerSettings.KEY + ".review";

    @Autowired
    private Localization loc;

    @Autowired
    private InferenceServices inferenceServices;

    @Autowired
    private ManuscriptService manuscriptService;

    @Autowired
    private StoryMenuRegistry menuRegistry;

    @Autowired
    private NotificationService notificationService;

    private final ReviewerService reviewerService = new ReviewerService();
    private final ThreadService threadService = new ThreadService(reviewerService);
    private ExtensionDecorator infoPartCreateDecorator;
    private ExtensionDecorator infoPartLoadDecorator;

    private final Set<ManuscriptProfileSelect> activeProfileSelects = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap<>()));

    @Override
    public void onExtensionLoad(Bundle bundle, OsgiService parentService, ExtensionService extensionService) {
        // the model chosen for the extension, when the user replaces it by another one
        modelReplacers.register(bundle.getSymbolicName(), new ModelReplacers.Replacer(bundle.getSymbolicName(), () -> T.localized(REVIEWER_SETTINGS),
                replacement -> modelReferences.replace(replacement,
                        new ModelReferenceService.Places(Set.of(ReviewerSettings.KEY), Set.of("selectedAiId")))));
        String owner = bundle.getSymbolicName();
        notificationService.register(owner, new NotificationService.Source(NOTIFY_REVIEW, () -> T.localized(REVIEWER_GENERATE_A_REVIEW)));
        try {
            // the Review sub menu of the menu of a part (desktop and phone), next to the summary; its items are shown by the story tab with
            // the keys of the user; what each one needs is read from the part the menu is opened for
            menuRegistry.group(owner, MenuKind.CARD, MENU_GROUP, l -> T.localized(REVIEW)).icon(VaadinIcon.STAR::create)
                    .position(MenuPosition.after(StoryMenuKeys.GROUP_SUMMARY));
            menuRegistry.register(owner, StoryMenuItem.card(MENU_VIEW, l -> T.localized(VIEW_GENERATE_REVIEW), (story, card) -> {
                        try {
                            ChatMessage freshMessage = reviewerService.refreshMessage(card.getMessage());
                            Manuscript manuscript = manuscriptService.find(freshMessage.getParentScript());
                            ReviewDialog dialog = new ReviewDialog(reviewerService, freshMessage, manuscript, null);
                            dialog.open();
                        } catch (Exception ex) {
                            UIUtils.internalServerError(loc, ex);
                        }
                    })
                    .path(MENU_GROUP));
            menuRegistry.register(owner, StoryMenuItem.card(MENU_ADVANCED, l -> T.localized(REVIEW_ADVANCED_OPTIONS), (story, card) -> {
                        try {
                            ChatMessage freshMessage = reviewerService.refreshMessage(card.getMessage());
                            Manuscript manuscript = manuscriptService.find(freshMessage.getParentScript());
                            ReviewerSettings settings = reviewerService.getSettings();
                            ReviewerSetting setting = reviewerService.resolveSetting(settings, manuscript);
                            AI targetAi = reviewerService.resolveAI(setting, manuscript);
                            InferenceService service = inferenceServices.forAI(targetAi);
                            AdvancedOptionsDialog dialog = new AdvancedOptionsDialog(
                                    reviewerService, service, manuscript, setting,
                                    freshMessage, null, false, opts -> {
                                ReviewDialog rDialog = new ReviewDialog(reviewerService, freshMessage, manuscript, opts);
                                rDialog.open();
                            });
                            dialog.open();
                        } catch (Exception ex) {
                            UIUtils.internalServerError(loc, ex);
                        }
                    })
                    .contextLabel((l, story, card) -> T.localized(ADVANCED_OPTIONS))
                    .path(MENU_GROUP));
            menuRegistry.register(owner, StoryMenuItem.card(MENU_DELETE, l -> T.localized(DELETE_REVIEW), (story, card) -> {
                        try {
                            ChatMessage freshMessage = reviewerService.refreshMessage(card.getMessage());
                            reviewerService.deleteReviewData(freshMessage);
                        } catch (Exception ex) {
                            UIUtils.internalServerError(loc, ex);
                        }
                    })
                    // the part menu reloads the message before it works the state of its items out
                    .enabledWhen((story, card) -> card != null && reviewerService.getReviewData(card.getMessage()) != null)
                    .path(MENU_GROUP));

            // the review as a forum thread: the post and the nested comments, written in requests of a few comments
            menuRegistry.register(owner, StoryMenuItem.card(MENU_THREAD, l -> T.localized(VIEW_GENERATE_THREAD), (story, card) -> {
                        try {
                            ChatMessage freshMessage = reviewerService.refreshMessage(card.getMessage());
                            Manuscript manuscript = manuscriptService.find(freshMessage.getParentScript());
                            new ThreadDialog(reviewerService, threadService, freshMessage, manuscript, null).open();
                        } catch (Exception ex) {
                            UIUtils.internalServerError(loc, ex);
                        }
                    })
                    .path(MENU_GROUP));
            menuRegistry.register(owner, StoryMenuItem.card(MENU_THREAD_ADVANCED, l -> T.localized(THREAD_ADVANCED_OPTIONS), (story, card) -> {
                        try {
                            ChatMessage freshMessage = reviewerService.refreshMessage(card.getMessage());
                            Manuscript manuscript = manuscriptService.find(freshMessage.getParentScript());
                            ReviewerSetting setting = reviewerService.resolveSetting(reviewerService.getSettings(), manuscript);
                            InferenceService service = inferenceServices.forAI(reviewerService.resolveAI(setting, manuscript));
                            new AdvancedOptionsDialog(reviewerService, service, manuscript, setting, freshMessage, null, true,
                                    opts -> new ThreadDialog(reviewerService, threadService, freshMessage, manuscript, opts).open()).open();
                        } catch (Exception ex) {
                            UIUtils.internalServerError(loc, ex);
                        }
                    })
                    .contextLabel((l, story, card) -> T.localized(THREAD_OPTIONS))
                    .path(MENU_GROUP));
            menuRegistry.register(owner, StoryMenuItem.card(MENU_THREAD_DELETE, l -> T.localized(DELETE_THREADS), (story, card) -> {
                        try {
                            threadService.deleteThreadData(reviewerService.refreshMessage(card.getMessage()));
                        } catch (Exception ex) {
                            UIUtils.internalServerError(loc, ex);
                        }
                    })
                    .enabledWhen((story, card) -> card != null && threadService.getThreadData(card.getMessage()) != null)
                    .path(MENU_GROUP));

            // the settings are a panel of Settings → Extension Settings; the page refreshes and saves the form (UserSettingsForm)
            userExtensions.register(bundle.getSymbolicName(),
                    new UserExtensionContainer.Panel(SETTINGS_PANEL_KEY, loc -> T.localized(REVIEWER_SETTINGS), () -> new ReviewerSettingsForm(reviewerService)));

            // the profile of the reviewer for the book, next to the model and the protocol of the info tab
            infoPartCreateDecorator = new ExtensionDecorator() {
                @Override
                public void onMethodEnter(Object instrumented, ExtendableMethodContext context) throws Exception {

                }

                @Override
                public void onMethodLeave(Object instrumented, ExtendableMethodContext context, Throwable throwing) throws Exception {
                    ComboBox<?> protocolCombo = context.getReflectiveFieldValue(instrumented, "protocolCombo", ComboBox.class);
                    if (protocolCombo == null || findProfileSelect(protocolCombo) != null) {
                        return;
                    }
                    protocolCombo.getParent().ifPresent(layout -> {
                        ManuscriptProfileSelect select = new ManuscriptProfileSelect(reviewerService);
                        int index = layout.getElement().indexOfChild(protocolCombo.getElement());
                        layout.getElement().insertChild(index + 1, select.getElement());
                        activeProfileSelects.add(select);
                    });
                }
            };

            infoPartLoadDecorator = new ExtensionDecorator() {
                @Override
                public void onMethodEnter(Object instrumented, ExtendableMethodContext context) throws Exception {

                }

                @Override
                public void onMethodLeave(Object instrumented, ExtendableMethodContext context, Throwable throwing) throws Exception {
                    ComboBox<?> protocolCombo = context.getReflectiveFieldValue(instrumented, "protocolCombo", ComboBox.class);
                    Manuscript manuscript = context.getMethodArgument("manuscript", Manuscript.class);
                    if (protocolCombo == null || manuscript == null) {
                        return;
                    }
                    ManuscriptProfileSelect select = findProfileSelect(protocolCombo);
                    if (select != null) {
                        select.load(manuscript);
                    }
                }
            };

            extensionService.registerDecorator(infoPartCreateDecorator,
                    "com.github.enerccio.marginalia.ui.dialogs.manuscript.ManuscriptInfoPart", "create");
            extensionService.registerDecorator(infoPartLoadDecorator,
                    "com.github.enerccio.marginalia.ui.dialogs.manuscript.ManuscriptInfoPart", "load");
            // the phone dialog has its own info tab with the same fields
            extensionService.registerDecorator(infoPartCreateDecorator,
                    "com.github.enerccio.marginalia.ui.dialogs.phone.manuscript.PhoneManuscriptInfoPart", "create");
            extensionService.registerDecorator(infoPartLoadDecorator,
                    "com.github.enerccio.marginalia.ui.dialogs.phone.manuscript.PhoneManuscriptInfoPart", "load");
        } catch (Exception e) {
            // there may be no UI (loading at startup), the extension service logs it and skips the extension
            throw new IllegalStateException("Failed to load the Reviewer extension", e);
        }
    }

    private static ManuscriptProfileSelect findProfileSelect(Component sibling) {
        return sibling.getParent().stream()
                .flatMap(Component::getChildren)
                .filter(ManuscriptProfileSelect.class::isInstance)
                .map(ManuscriptProfileSelect.class::cast)
                .findFirst().orElse(null);
    }

    @Override
    public String getCss(ApplicationEntryPoint entryPoint) {
        // the thread view is a dialog of the story, which the workspace and the phone page open
        return ThreadStyles.css();
    }

    @Override
    public void onExtensionUnload(Bundle b, OsgiService osgiService, ExtensionService extensionService) {
        userExtensions.unregister(SETTINGS_PANEL_KEY);
        // the menus that are open hide the items and they run nothing any more
        menuRegistry.unregisterAll(b.getSymbolicName());
        if (infoPartCreateDecorator != null) {
            extensionService.unregisterDecorator(infoPartCreateDecorator);
        }
        if (infoPartLoadDecorator != null) {
            extensionService.unregisterDecorator(infoPartLoadDecorator);
        }

        // the components belong to the UIs of all users - change each one in its own session
        synchronized (activeProfileSelects) {
            for (ManuscriptProfileSelect select : activeProfileSelects) {
                UIUtils.accessComponent(select, select::removeFromParent);
            }
            activeProfileSelects.clear();
        }

    }
}