package com.github.enerccio.marginalia.extensions.knowledgetracker;

import com.github.enerccio.llm.commons.extensions.ModelReplacers;
import com.github.enerccio.llm.commons.extensions.UserExtensionContainer;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.llm.commons.extensions.ExtensionService.ExtendableMethodContext;
import com.github.enerccio.llm.commons.extensions.ExtensionService.ExtensionDecorator;
import com.github.enerccio.marginalia.domain.service.impl.generation.*;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationControllerEvent.EventChain;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationControllerEvent.Registration;
import com.github.enerccio.marginalia.extensions.AnnotationFactsRegistry;
import com.github.enerccio.llm.commons.extensions.ExtensionHasCss;
import com.github.enerccio.marginalia.extensions.InheritedSettingRegistry;
import com.github.enerccio.llm.commons.extensions.ApplicationExtension;
import com.github.enerccio.marginalia.extensions.knowledgetracker.commands.KnowledgeTrackerCommands;
import com.github.enerccio.marginalia.extensions.knowledgetracker.facts.KnowledgeFactsProvider;
import com.github.enerccio.marginalia.extensions.knowledgetracker.model.BookSettings;
import com.github.enerccio.marginalia.extensions.knowledgetracker.model.KnowledgeState;
import com.github.enerccio.marginalia.extensions.knowledgetracker.service.*;
import com.github.enerccio.marginalia.extensions.knowledgetracker.service.ExtractionService.Proposal;
import com.github.enerccio.marginalia.extensions.knowledgetracker.service.KnowledgePromptService.Prepared;
import com.github.enerccio.marginalia.extensions.knowledgetracker.ui.KnowledgeRunScreens;
import com.github.enerccio.marginalia.extensions.knowledgetracker.ui.KnowledgeSettingsForm;
import com.github.enerccio.marginalia.extensions.knowledgetracker.ui.KnowledgeTrackerStyles;
import com.github.enerccio.marginalia.extensions.knowledgetracker.ui.KnowledgeTrackerView;
import com.github.enerccio.marginalia.extensions.storytracker.block.PayloadInsertion;
import com.github.enerccio.marginalia.extensions.storytracker.run.StoryFollower;
import com.github.enerccio.marginalia.extensions.storytracker.run.TrackerRun;
import com.github.enerccio.marginalia.extensions.storytracker.run.TrackerRuns;
import com.github.enerccio.marginalia.extensions.storytracker.ui.ProgressPanel;
import com.github.enerccio.marginalia.extensions.storytracker.ui.StoryTrackerStyles;
import com.github.enerccio.marginalia.ui.dialogs.BookWindows;
import com.github.enerccio.marginalia.ui.dialogs.story.StoryEditor;
import com.github.enerccio.llm.commons.ui.main.ApplicationEntryPoint;
import com.github.enerccio.marginalia.ui.main.Main;
import com.github.enerccio.llm.commons.ui.widgets.TabDock;
import com.github.enerccio.llm.commons.ui.widgets.TabDockIcon;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.ComponentUtil;
import com.vaadin.flow.component.UI;
import org.osgi.framework.Bundle;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

import static com.github.enerccio.marginalia.extensions.knowledgetracker.KnowledgeTrackerLocalization.KNOWLEDGE;
import static com.github.enerccio.marginalia.extensions.knowledgetracker.KnowledgeTrackerLocalization.T;
import com.github.enerccio.llm.commons.extensions.ExtensionService;

/**
 * Keeps track of what each tracked character of the book knows (and does not know) and puts it into the prompt: by an
 * insertion into the payload, like the Author's Note, and/or by the {@code {{command::knowledge-tracker-block::...}}}
 * macro. See TODO.md for the plan.
 */
@Configurable
public class KnowledgeTrackerExtension implements ApplicationExtension, ExtensionHasCss {

    @Autowired
    private ModelReplacers modelReplacers;

    @Autowired
    private ModelReferenceService modelReferences;

    @Autowired
    private UserExtensionContainer userExtensions;

    /** The icon of the tab in the bar of the minimized tabs: a brain, two halves, on a 24 x 24 grid. */
    private static final TabDockIcon KNOWLEDGE_ICON = TabDockIcon.glyph(
            "<path d='M12 4.5C12 3.4 11.1 3 10 3 8.2 3 7 4.3 7 5.8 5.3 6.2 4 7.5 4 9.3c0 1 .4 1.8 1 2.4C4.4 12.3 4 13.1 4 14c0 1.6 1.1 2.8 2.6 3 .3 1.8 1.7 3 3.4 3 1.1 0 2-.6 2-1.8z'/>"
                    + "<path d='M12 4.5C12 3.4 12.9 3 14 3c1.8 0 3 1.3 3 2.8 1.7.4 3 1.7 3 3.5 0 1-.4 1.8-1 2.4.6.6 1 1.4 1 2.3 0 1.6-1.1 2.8-2.6 3-.3 1.8-1.7 3-3.4 3-1.1 0-2-.6-2-1.8z'/>"
                    + "<path d='M8 10.5c1 0 2 .6 2 1.8M16 10.5c-1 0-2 .6-2 1.8'/>");

    private static final String VIEW_KEY = KnowledgeState.KEY + ".view";
    private static final String TAB_ID = "knowledge-tracker";
    private static final String SETTINGS_PANEL_KEY = KnowledgeState.KEY + ".settingsPanel";
    /** The source of the notification that a run the user started reads the story or waits for the review, see {@code NotificationService}. */
    public static final String NOTIFY_EXTRACT = KnowledgeState.KEY + ".extract";

    /** What the generation prepared for the prompt, in the properties of the generation. */
    private static final String PREPARED_KEY = KnowledgeState.KEY + ".prepared";

    /** The logger of this extension, its lines go to the extension log (Admin → Extensions → Log). */
    private Logger log;

    @Autowired
    private StoryGenerationService storyGenerationService;

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private CommandService commandService;

    @Autowired
    private AnnotationFactsRegistry annotationFacts;

    @Autowired
    private InheritedSettingRegistry inheritedSettingRegistry;

    private final KnowledgeStateService stateService = new KnowledgeStateService();
    private final KnowledgePromptService promptService = new KnowledgePromptService(stateService);
    private final KnowledgeProcessService processService = new KnowledgeProcessService(stateService);
    private final ExtractionService extractionService = new ExtractionService(stateService, processService);
    private final TrackerRuns<Proposal> runs = KnowledgeSteps.runs(extractionService, processService, stateService);

    /** Kept to unregister it, the service takes the object. */
    private KnowledgeTrackerCommands commands;

    private KnowledgeFactsProvider factsProvider;

    private StoryFollower<Proposal> follower;
    private ExtensionDecorator storyPartDecorator;
    private Registration afterPartRegistration;
    private Registration reserveRegistration;
    private Registration payloadRegistration;
    private Registration cleanupRegistration;

    private final Set<TabDock> activeTabSheets = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap<>()));

    @Override
    public void onExtensionLoad(Bundle bundle, OsgiService parentService, ExtensionService extensionService) {
        log = parentService.createLogger(bundle);
        // the model chosen for the extension, when the user replaces it by another one
        modelReplacers.register(bundle.getSymbolicName(), new ModelReplacers.Replacer(bundle.getSymbolicName(), () -> T.localized(KnowledgeTrackerLocalization.KNOWLEDGE_TRACKER),
                replacement -> modelReferences.replace(replacement,
                        new ModelReferenceService.Places(Set.of(KnowledgeState.KEY, KnowledgeStateService.BOOK_DEFAULTS_KEY), Set.of("aiUuid")))));
        notificationService.register(bundle.getSymbolicName(), new NotificationService.Source(NOTIFY_EXTRACT, () -> T.localized(KnowledgeTrackerLocalization.KNOWLEDGE_TRACKER_READ_THE_STORY)));
        try {
            // what books and folders inherit (their dialogs get the fields); the user level is in the Knowledge tab
            KnowledgeInherited.register(inheritedSettingRegistry, bundle.getSymbolicName(), stateService::getUserPrompt);

            // the settings are a panel of Settings → Extension Settings; the page refreshes and saves the form (UserSettingsForm)
            userExtensions.register(bundle.getSymbolicName(),
                    new UserExtensionContainer.Panel(SETTINGS_PANEL_KEY, loc -> T.localized(KnowledgeTrackerLocalization.KNOWLEDGE_TRACKER), () -> new KnowledgeSettingsForm(stateService)));

            // a click on a run in the panel of the runs shows it in the page of the click
            runs.setOpener(this::openRun);

            // the Knowledge tab in the left sidebar of the story view (the drawer on a phone)
            storyPartDecorator = new ExtensionDecorator() {
                @Override
                public void onMethodEnter(Object instrumented, ExtendableMethodContext context) throws Exception {}

                @Override
                public void onMethodLeave(Object instrumented, ExtendableMethodContext context, Throwable throwing) throws Exception {
                    TabDock leftBar = context.getReflectiveFieldValue(instrumented, "leftBar", TabDock.class);
                    Manuscript currentManuscript = context.getReflectiveFieldValue(instrumented, "currentManuscript", Manuscript.class);
                    if (leftBar != null && currentManuscript != null) {
                        if (ComponentUtil.getData(leftBar, VIEW_KEY) != null) {
                            return;
                        }
                        StoryEditor story = instrumented instanceof StoryEditor editor ? editor : null;
                        KnowledgeTrackerView view = new KnowledgeTrackerView(currentManuscript, story, stateService, processService, extractionService, runs);
                        leftBar.add(TAB_ID, T.localized(KNOWLEDGE), KNOWLEDGE_ICON, view);
                        ComponentUtil.setData(leftBar, VIEW_KEY, view);
                        activeTabSheets.add(leftBar);
                    }
                }
            };
            extensionService.registerDecorator(storyPartDecorator,
                    "com.github.enerccio.marginalia.ui.dialogs.manuscript.ManuscriptStoryPart", "renderStoryContent");
            // the drawer of the story in the phone dialog has the same left bar
            extensionService.registerDecorator(storyPartDecorator,
                    "com.github.enerccio.marginalia.ui.dialogs.phone.manuscript.PhoneManuscriptStoryPart", "renderStoryContent");

            // after a generated part, just before a prompt and after a regenerate the tracker follows the story by itself
            follower = new StoryFollower<>(runs, processService, new StoryFollower.Book() {
                @Override
                public boolean isTracked(Manuscript book) throws Exception {
                    return stateService.load(book).getSettings().isAutoProcess();
                }

                @Override
                public boolean readsByItself(Manuscript book) throws Exception {
                    BookSettings settings = stateService.load(book).getSettings();
                    return settings.isExtractWithModel() && settings.readsByItself();
                }

                @Override
                public void changed(Manuscript book) {
                    stateService.changed(book);
                }

                @Override
                public void withoutModel(Manuscript book, String replaced) throws Exception {
                    // who has met whom costs nothing; what the model finds is proposed for review, started from the tab
                    processService.process(book, true, replaced, KnowledgeProcessService.NO_LIMIT);
                }
            }, log);
            afterPartRegistration = storyGenerationService.addAfterPartBinding(
                    follower.afterPart(KnowledgeState.KEY + ".afterPart", () -> T.localized(KnowledgeTrackerLocalization.KNOWLEDGE)));

            // what the characters know at a part, for the model that reviews it (Annotate with AI)
            factsProvider = new KnowledgeFactsProvider(stateService);
            annotationFacts.register(bundle.getSymbolicName(), factsProvider);

            commands = new KnowledgeTrackerCommands(stateService, processService, extractionService, runs);
            commandService.registerCommands(commands);

            // the context budget is computed in PREPARE_CONTENT - reserve room for the block before it
            reserveRegistration = storyGenerationService.addEventListener(Events.BEFORE_PREPARE_CONTENT, this::reserveBlock);
            // the payload is complete after PREPARE_PAYLOAD, what the listener sets is sent to the model
            payloadRegistration = storyGenerationService.addEventListener(Events.AFTER_PREPARE_PAYLOAD, this::insertBlock);
            // a regenerated part has a new text: what was learned from the old one is taken back
            cleanupRegistration = storyGenerationService.addEventListener(Events.AFTER_CLEANUP, follower::dropRegenerated);
            log.info("Knowledge Tracker loaded");
        } catch (Exception e) {
            throw new IllegalStateException("Failed to load the Knowledge Tracker extension", e);
        }
    }

    private void reserveBlock(GenerationControllerEvent event, EventChain chain) {
        try {
            // listeners are global - every generation of every user comes here, the state is per book
            Manuscript manuscript = event.getManuscript();
            if (manuscript != null) {
                follower.beforePrompt(manuscript, event.getRequest());
            }
            if (manuscript != null && event.getPrePromptData() != null && event.getInput() != null) {
                Prepared prepared = promptService.prepare(manuscript, event.getInput().presentCharacters());
                if (!prepared.block().isBlank()) {
                    // the same block is inserted later, even if the user edits the state during the generation
                    event.getProperties().put(PREPARED_KEY, prepared);
                    long tokens = promptService.countTokens(event.getAi(), prepared.block());
                    event.getPrePromptData().setReservedTokens(event.getPrePromptData().getReservedTokens() + tokens);
                }
            }
        } catch (Exception e) {
            // the block is then not inserted either - nothing is in the properties
            log.warn("Failed to prepare the knowledge block: {}", e.getMessage(), e);
        } finally {
            chain.next();
        }
    }

    private void insertBlock(GenerationControllerEvent event, EventChain chain) {
        try {
            // only a block that was counted in the context budget is inserted
            Prepared prepared = event.getProperty(PREPARED_KEY);
            if (prepared != null) {
                event.setPayload(PayloadInsertion.insert(event.getPayload(), prepared.block(),
                        prepared.state().getSettings().getDepth(), prepared.state().getSettings().getRole()));
            }
        } catch (Exception e) {
            // generate without the block rather than fail the generation
            log.warn("Failed to insert the knowledge block: {}", e.getMessage(), e);
        } finally {
            chain.next();
        }
    }

    @Override
    public String getCss(ApplicationEntryPoint entryPoint) {
        // the Knowledge tab lives in the workspace only
        return entryPoint instanceof Main ? KnowledgeTrackerStyles.css() + "\n" + StoryTrackerStyles.css() : null;
    }

    /**
     * Shows a run in the page of the click on its entry in the panel of the runs: in the Knowledge tab of its book (selected, with the
     * progress and the review that waits). A book that is not open in the page is opened first; when another book is open there, the
     * author is told to close it and nothing else happens.
     */
    private void openRun(TrackerRun<Proposal> run) {
        UI ui = UI.getCurrent();
        if (ui == null) {
            return;
        }
        if (showInTab(ui, run)) {
            return;
        }
        BookWindows.openHere(run.getManuscript(), _ -> {
            if (!showInTab(ui, run)) {
                // the window has no Knowledge tab (yet): the progress alone
                ProgressPanel<Proposal> panel = KnowledgeRunScreens.panel(run);
                panel.open();
                panel.openReview();
            }
        });
    }

    /** Selects the Knowledge tab of the run's book in the page and shows the run there; false when the page has no such tab. */
    private boolean showInTab(UI ui, TrackerRun<Proposal> run) {
        synchronized (activeTabSheets) {
            for (TabDock leftBar : activeTabSheets) {
                KnowledgeTrackerView view = (KnowledgeTrackerView) ComponentUtil.getData(leftBar, VIEW_KEY);
                if (view != null && leftBar.getUI().orElse(null) == ui && view.isFor(run.getManuscript())) {
                    leftBar.select(TAB_ID);
                    view.showRun(run);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public void onExtensionUnload(Bundle b, OsgiService parentService, ExtensionService extensionService) {
        userExtensions.unregister(SETTINGS_PANEL_KEY);
        runs.setOpener(null);
        annotationFacts.unregisterAll(b.getSymbolicName());
        inheritedSettingRegistry.unregisterAll(b.getSymbolicName());
        factsProvider = null;
        if (commands != null) {
            commandService.unregisterCommands(commands);
            commands = null;
        }
        if (storyPartDecorator != null) {
            extensionService.unregisterDecorator(storyPartDecorator);
            storyPartDecorator = null;
        }
        if (afterPartRegistration != null) {
            afterPartRegistration.unregister();
            afterPartRegistration = null;
        }
        if (reserveRegistration != null) {
            reserveRegistration.unregister();
            reserveRegistration = null;
        }
        if (payloadRegistration != null) {
            payloadRegistration.unregister();
            payloadRegistration = null;
        }
        if (cleanupRegistration != null) {
            cleanupRegistration.unregister();
            cleanupRegistration = null;
        }
        // remove the tab from story views that are open
        synchronized (activeTabSheets) {
            for (TabDock leftBar : activeTabSheets) {
                // the components belong to the UIs of all users - change each one in its own session
                UIUtils.accessComponent(leftBar, () -> {
                    KnowledgeTrackerView view = (KnowledgeTrackerView) ComponentUtil.getData(leftBar, VIEW_KEY);
                    if (view != null) {
                        leftBar.remove(view);
                        ComponentUtil.setData(leftBar, VIEW_KEY, null);
                    }
                });
            }
            activeTabSheets.clear();
        }
        log.info("Knowledge Tracker unloaded");
    }
}
