package com.github.enerccio.marginalia.extensions.charactertracker;

import com.github.enerccio.llm.commons.extensions.ModelReplacers;
import com.github.enerccio.marginalia.domain.service.ModelReferenceService;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterTrackerSettings;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.llm.commons.domain.service.CommandService;
import com.github.enerccio.llm.commons.extensions.ExtensionService;
import com.github.enerccio.llm.commons.extensions.ExtensionService.ExtendableMethodContext;
import com.github.enerccio.llm.commons.extensions.ExtensionService.ExtensionDecorator;
import com.github.enerccio.llm.commons.domain.service.OsgiService;
import com.github.enerccio.marginalia.domain.service.StoryGenerationService;
import com.github.enerccio.marginalia.domain.service.impl.generation.Events;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationControllerEvent;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationControllerEvent.EventChain;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationControllerEvent.Registration;
import com.github.enerccio.marginalia.extensions.InheritedSettingRegistry;
import com.github.enerccio.marginalia.extensions.StoryCharactersRegistry;
import com.github.enerccio.llm.commons.extensions.ExtensionHasCss;
import com.github.enerccio.llm.commons.extensions.ApplicationExtension;
import com.github.enerccio.llm.commons.extensions.UserExtensionContainer;
import com.github.enerccio.marginalia.extensions.charactertracker.ui.CharacterTrackerSettingsForm;
import com.github.enerccio.marginalia.extensions.charactertracker.commands.CharacterTrackerCommands;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterTrackerData;
import com.github.enerccio.marginalia.extensions.charactertracker.service.CharacterTrackerService;
import com.github.enerccio.marginalia.extensions.charactertracker.service.RelationExtractionService;
import com.github.enerccio.marginalia.extensions.charactertracker.service.RelationExtractionService.Proposal;
import com.github.enerccio.marginalia.extensions.charactertracker.service.RelationInherited;
import com.github.enerccio.marginalia.extensions.charactertracker.service.RelationProcessService;
import com.github.enerccio.marginalia.extensions.charactertracker.service.RelationSteps;
import com.github.enerccio.marginalia.extensions.charactertracker.ui.RelationRunScreens;
import com.github.enerccio.marginalia.extensions.charactertracker.ui.CharacterTrackerStyles;
import com.github.enerccio.marginalia.extensions.charactertracker.ui.CharacterTrackerView;
import com.github.enerccio.marginalia.extensions.charactertracker.ui.TurnCharacterPicker;
import com.github.enerccio.marginalia.extensions.storytracker.run.StoryFollower;
import com.github.enerccio.marginalia.extensions.storytracker.run.TrackerRun;
import com.github.enerccio.marginalia.extensions.storytracker.run.TrackerRuns;
import com.github.enerccio.marginalia.extensions.storytracker.ui.ProgressPanel;
import com.github.enerccio.marginalia.extensions.storytracker.ui.StoryTrackerStyles;
import com.github.enerccio.marginalia.ui.dialogs.BookWindows;
import com.github.enerccio.marginalia.ui.dialogs.story.NewTurnForm;
import com.github.enerccio.marginalia.ui.dialogs.story.TurnDetailsForm;
import com.github.enerccio.llm.commons.ui.main.ApplicationEntryPoint;
import com.github.enerccio.marginalia.ui.main.Main;
import com.github.enerccio.llm.commons.ui.widgets.TabDock;
import com.github.enerccio.llm.commons.ui.widgets.TabDockIcon;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.ComponentUtil;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import org.apache.commons.lang3.StringUtils;
import org.osgi.framework.Bundle;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

import static com.github.enerccio.marginalia.extensions.charactertracker.CharacterTrackerLocalization.CHARACTERS;
import static com.github.enerccio.marginalia.extensions.charactertracker.CharacterTrackerLocalization.CHARACTER_TRACKER;
import static com.github.enerccio.marginalia.extensions.charactertracker.CharacterTrackerLocalization.RELATIONSHIPS;
import static com.github.enerccio.marginalia.extensions.charactertracker.CharacterTrackerLocalization.T;

/**
 * Adds the Characters tab to the left sidebar of the story view and the lists of the characters to the new turn form, puts the characters
 * into the prompt and follows their relationships in the story.
 */
@Configurable
public class CharacterTrackerExtension implements ApplicationExtension, ExtensionHasCss {

    @Autowired
    private ModelReplacers modelReplacers;

    @Autowired
    private ModelReferenceService modelReferences;

    /** The icon of the tab in the bar of the minimized tabs: a glyph on a 24 x 24 grid. */
    private static final TabDockIcon CHARACTERS_ICON = TabDockIcon.glyph(
            "<circle cx='12' cy='8' r='4'/><path d='M4 21c0-4.4 3.6-7 8-7s8 2.6 8 7'/>");

    private static final String TAB_ID = "character-tracker";
    private static final String VIEW_KEY = CharacterTrackerData.KEY + ".view";
    private static final String SETTINGS_PANEL_KEY = CharacterTrackerData.KEY + ".settingsPanel";

    /** The logger of this extension, its lines go to the extension log (Admin → Extensions → Log). */
    private Logger log;

    @Autowired
    private CommandService commandService;

    @Autowired
    private UserExtensionContainer userExtensions;

    @Autowired
    private StoryGenerationService storyGenerationService;

    @Autowired
    private StoryCharactersRegistry storyCharactersRegistry;

    @Autowired
    private InheritedSettingRegistry inheritedSettingRegistry;

    private final CharacterTrackerService service = new CharacterTrackerService();
    private final RelationProcessService processService = new RelationProcessService(service);
    private final RelationExtractionService extraction = new RelationExtractionService(service, processService);
    private final TrackerRuns<Proposal> runs = RelationSteps.runs(extraction, processService, service);

    /** Kept to unregister it, the service takes the object. */
    private CharacterTrackerCommands commands;

    private StoryFollower<Proposal> follower;
    private ExtensionDecorator storyPartDecorator;
    private ExtensionDecorator turnDetailsDecorator;
    private Registration reserveRegistration;
    private Registration payloadRegistration;
    private Registration afterPartRegistration;
    private Registration cleanupRegistration;

    private final Set<TabDock> activeTabSheets = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap<>()));
    /** The POV field of every new turn form and turn details with a picker, with its present characters field. */
    private final Map<TextField, TextArea> activePickers = Collections.synchronizedMap(new WeakHashMap<>());

    @Override
    public void onExtensionLoad(Bundle bundle, OsgiService parentService, ExtensionService extensionService) {
        log = parentService.createLogger(bundle);
        // the model chosen for the extension, when the user replaces it by another one
        modelReplacers.register(bundle.getSymbolicName(), new ModelReplacers.Replacer(bundle.getSymbolicName(), () -> T.localized(CHARACTER_TRACKER),
                replacement -> modelReferences.replace(replacement,
                        new ModelReferenceService.Places(Set.of(CharacterTrackerData.KEY, CharacterTrackerSettings.KEY), Set.of("aiUuid")))));
        try {
            // the Characters tab in the left sidebar of the story view (the drawer on a phone), next to the outline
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

                        CharacterTrackerView view = new CharacterTrackerView(currentManuscript, service, processService, extraction, runs);
                        leftBar.add(TAB_ID, T.localized(CHARACTERS), CHARACTERS_ICON, view);

                        ComponentUtil.setData(leftBar, VIEW_KEY, view);
                        activeTabSheets.add(leftBar);

                        // the lists of the characters at the POV and present characters of the new turn
                        NewTurnForm newTurnForm = context.getReflectiveFieldValue(instrumented, "newTurnForm", NewTurnForm.class);
                        if (newTurnForm != null) {
                            TextField pov = context.getReflectiveFieldValue(newTurnForm, "povCharacterField", TextField.class);
                            TextArea present = context.getReflectiveFieldValue(newTurnForm, "presentCharactersField", TextArea.class);
                            if (pov != null && present != null) {
                                TurnCharacterPicker.attach(newTurnForm, pov, present, currentManuscript, service);
                                activePickers.put(pov, present);
                            }
                        }
                    }
                }
            };

            extensionService.registerDecorator(
                    storyPartDecorator,
                    "com.github.enerccio.marginalia.ui.dialogs.manuscript.ManuscriptStoryPart",
                    "renderStoryContent"
            );
            // the drawer of the story in the phone dialog has the same left bar
            extensionService.registerDecorator(
                    storyPartDecorator,
                    "com.github.enerccio.marginalia.ui.dialogs.phone.manuscript.PhoneManuscriptStoryPart",
                    "renderStoryContent"
            );

            // the same lists at the turn details of a part, while they can be changed (the last part of the branch)
            turnDetailsDecorator = new ExtensionDecorator() {
                @Override
                public void onMethodEnter(Object instrumented, ExtendableMethodContext context) throws Exception {}

                @Override
                public void onMethodLeave(Object instrumented, ExtendableMethodContext context, Throwable throwing) throws Exception {
                    TextField pov = context.getReflectiveFieldValue(instrumented, "povField", TextField.class);
                    TextArea present = context.getReflectiveFieldValue(instrumented, "presentField", TextArea.class);
                    if (pov == null || present == null || !(instrumented instanceof TurnDetailsForm form)) {
                        return;
                    }
                    if (activePickers.containsKey(pov)) {
                        TurnCharacterPicker.setVisible(pov, present, !pov.isReadOnly());
                    } else {
                        TurnCharacterPicker.attach(form, pov, present, form.getMessage().getParentScript(), service);
                        activePickers.put(pov, present);
                    }
                }
            };
            for (String method : List.of("addTo", "setLastMessage")) {
                extensionService.registerDecorator(turnDetailsDecorator, "com.github.enerccio.marginalia.ui.dialogs.story.TurnDetailsForm", method);
            }

            // what books and folders inherit (their dialogs get the fields); the user level is in the section of the settings
            RelationInherited.register(inheritedSettingRegistry, bundle.getSymbolicName(), service::getUserPrompt);

            // the prompts (the import from the lore with a model, the relationships) are a panel of Settings → Extension Settings
            userExtensions.register(bundle.getSymbolicName(), new UserExtensionContainer.Panel(SETTINGS_PANEL_KEY,
                    _ -> T.localized(CHARACTER_TRACKER), () -> new CharacterTrackerSettingsForm(service)));

            // a click on a run in the panel of the runs shows it in the page of the click
            runs.setOpener(this::openRun);

            // after a generated part, just before a prompt and after a regenerate the relationships follow the story by themselves
            follower = new StoryFollower<>(runs, processService, new StoryFollower.Book() {
                @Override
                public boolean isTracked(Manuscript book) throws Exception {
                    return service.load(book).sortedCharacters().size() > 1;
                }

                @Override
                public boolean readsByItself(Manuscript book) throws Exception {
                    return service.load(book).getSettings().readsByItself();
                }

                @Override
                public void changed(Manuscript book) {
                    service.changed(book);
                }
            }, log);
            afterPartRegistration = storyGenerationService.addAfterPartBinding(
                    follower.afterPart(CharacterTrackerData.KEY + ".afterPart", () -> T.localized(RELATIONSHIPS)));
            // a regenerated part has a new text: what was read from the old one is taken back
            cleanupRegistration = storyGenerationService.addEventListener(Events.AFTER_CLEANUP, follower::dropRegenerated);

            // the exact names for what matches or writes names of characters (the Planner, the Converter)
            storyCharactersRegistry.register(bundle.getSymbolicName(), book -> service.load(book).sortedCharacters().stream()
                    .map(c -> new StoryCharactersRegistry.StoryCharacter(c.getName(), StringUtils.defaultIfBlank(c.getTagline(),
                            StringUtils.abbreviate(StringUtils.normalizeSpace(StringUtils.defaultString(c.getNote())), 200)))).toList());

            // the characters for the command bar and for agents
            commands = new CharacterTrackerCommands(service, processService, extraction, runs);
            commandService.registerCommands(commands);

            // the context budget is computed in PREPARE_CONTENT - reserve room for the characters before it
            reserveRegistration = storyGenerationService.addEventListener(Events.BEFORE_PREPARE_CONTENT,
                    this::reserveCharacters);
            // the payload is complete after PREPARE_PAYLOAD, what the listener sets is sent to the model
            payloadRegistration = storyGenerationService.addEventListener(Events.AFTER_PREPARE_PAYLOAD,
                    this::insertCharacters);
        } catch (Exception e) {
            // there may be no UI (loading at startup), the extension service logs it and skips the extension
            throw new IllegalStateException("Failed to load the Character Tracker extension", e);
        }
    }

    /**
     * Shows a run in the page of the click on its entry in the panel of the runs: in the Characters tab of its book (selected, with the
     * progress and the review that waits). A book that is not open in the page is opened first.
     */
    private void openRun(TrackerRun<Proposal> run) {
        UI ui = UI.getCurrent();
        if (ui == null || showInTab(ui, run)) {
            return;
        }
        BookWindows.openHere(run.getManuscript(), _ -> {
            if (!showInTab(ui, run)) {
                ProgressPanel<Proposal> panel = RelationRunScreens.panel(run);
                panel.open();
                panel.openReview();
            }
        });
    }

    /** Selects the Characters tab of the run's book in the page and shows the run there; false when the page has no such tab. */
    private boolean showInTab(UI ui, TrackerRun<Proposal> run) {
        synchronized (activeTabSheets) {
            for (TabDock leftBar : activeTabSheets) {
                CharacterTrackerView view = (CharacterTrackerView) ComponentUtil.getData(leftBar, VIEW_KEY);
                if (view != null && leftBar.getUI().orElse(null) == ui && view.isFor(run.getManuscript())) {
                    leftBar.select(TAB_ID);
                    view.showRun(run);
                    return true;
                }
            }
        }
        return false;
    }

    private void reserveCharacters(GenerationControllerEvent event, EventChain chain) {
        try {
            // listeners are global - every generation of every user comes here, the characters are per book
            Manuscript manuscript = event.getManuscript();
            if (manuscript != null) {
                // the relationships are brought in line with the story before they go into the prompt
                follower.beforePrompt(manuscript, event.getRequest());
            }
            if (manuscript != null && event.getPrePromptData() != null) {
                CharacterTrackerService.PromptInsertion insertion = service.promptInsertion(service.load(manuscript));
                if (insertion != null) {
                    // the same text is inserted later, even if the user edits the characters during the generation
                    event.getProperties().put(CharacterTrackerData.KEY, insertion);
                    long tokens = service.countTokens(event.getAi(), insertion);
                    event.getPrePromptData().setReservedTokens(event.getPrePromptData().getReservedTokens() + tokens);
                }
            }
        } catch (Exception e) {
            // the characters are then not inserted either - nothing is in the properties
            event.getProperties().remove(CharacterTrackerData.KEY);
            log.warn("Failed to reserve tokens for the characters: {}", e.getMessage(), e);
        } finally {
            chain.next();
        }
    }

    private void insertCharacters(GenerationControllerEvent event, EventChain chain) {
        try {
            // only characters that were counted in the context budget are inserted
            CharacterTrackerService.PromptInsertion insertion = event.getProperty(CharacterTrackerData.KEY);
            if (insertion != null) {
                event.setPayload(service.insert(event.getPayload(), insertion));
            }
        } catch (Exception e) {
            // generate without the characters rather than fail the generation
            log.warn("Failed to insert the characters: {}", e.getMessage(), e);
        } finally {
            chain.next();
        }
    }

    @Override
    public String getCss(ApplicationEntryPoint entryPoint) {
        // the Characters tab lives in the workspace only
        return entryPoint instanceof Main ? CharacterTrackerStyles.css() + "\n" + StoryTrackerStyles.css() : null;
    }

    @Override
    public void onExtensionUnload(Bundle b, OsgiService osgiService, ExtensionService extensionService) {
        userExtensions.unregister(SETTINGS_PANEL_KEY);
        runs.setOpener(null);
        inheritedSettingRegistry.unregisterAll(b.getSymbolicName());
        storyCharactersRegistry.unregisterAll(b.getSymbolicName());
        if (afterPartRegistration != null) {
            afterPartRegistration.unregister();
            afterPartRegistration = null;
        }
        if (cleanupRegistration != null) {
            cleanupRegistration.unregister();
            cleanupRegistration = null;
        }
        if (commands != null) {
            commandService.unregisterCommands(commands);
            commands = null;
        }
        if (storyPartDecorator != null) {
            extensionService.unregisterDecorator(storyPartDecorator);
        }
        if (turnDetailsDecorator != null) {
            extensionService.unregisterDecorator(turnDetailsDecorator);
        }
        if (reserveRegistration != null) {
            reserveRegistration.unregister();
            reserveRegistration = null;
        }
        if (payloadRegistration != null) {
            payloadRegistration.unregister();
            payloadRegistration = null;
        }

        // remove the tab from story views that are open
        synchronized (activeTabSheets) {
            for (TabDock leftBar : activeTabSheets) {
                // the components belong to the UIs of all users - change each one in its own session
                UIUtils.accessComponent(leftBar, () -> {
                    CharacterTrackerView view = (CharacterTrackerView) ComponentUtil.getData(leftBar, VIEW_KEY);
                    if (view != null) {
                        leftBar.remove(view);
                        ComponentUtil.setData(leftBar, VIEW_KEY, null);
                    }
                });
            }
            activeTabSheets.clear();
        }
        synchronized (activePickers) {
            activePickers.forEach((pov, present) -> UIUtils.accessComponent(pov, () -> TurnCharacterPicker.detach(pov, present)));
            activePickers.clear();
        }
    }
}
