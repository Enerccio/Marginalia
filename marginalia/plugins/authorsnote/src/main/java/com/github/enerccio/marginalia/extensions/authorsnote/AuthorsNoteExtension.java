package com.github.enerccio.marginalia.extensions.authorsnote;

import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.llm.commons.domain.service.CommandService;
import com.github.enerccio.llm.commons.domain.service.ExtensionService;
import com.github.enerccio.llm.commons.domain.service.ExtensionService.ExtendableMethodContext;
import com.github.enerccio.llm.commons.domain.service.ExtensionService.ExtensionDecorator;
import com.github.enerccio.llm.commons.domain.service.OsgiService;
import com.github.enerccio.marginalia.domain.service.StoryGenerationService;
import com.github.enerccio.marginalia.domain.service.impl.generation.Events;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationControllerEvent;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationControllerEvent.EventChain;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationControllerEvent.Registration;
import com.github.enerccio.llm.commons.extensions.ApplicationExtension;
import com.github.enerccio.marginalia.extensions.authorsnote.commands.AuthorsNoteCommands;
import com.github.enerccio.marginalia.extensions.authorsnote.model.AuthorsNoteData;
import com.github.enerccio.marginalia.extensions.authorsnote.service.AuthorsNoteService;
import com.github.enerccio.marginalia.extensions.authorsnote.ui.AuthorsNoteView;
import com.github.enerccio.llm.commons.ui.widgets.TabDock;
import com.github.enerccio.llm.commons.ui.widgets.TabDockIcon;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.ComponentUtil;
import org.osgi.framework.Bundle;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

import static com.github.enerccio.marginalia.extensions.authorsnote.AuthorsNoteLocalization.AUTHORS_NOTE;
import static com.github.enerccio.marginalia.extensions.authorsnote.AuthorsNoteLocalization.T;

@Configurable
public class AuthorsNoteExtension implements ApplicationExtension {

    /** The icon of the tab in the bar of the minimized tabs: a glyph on a 24 x 24 grid. */
    private static final TabDockIcon AUTHORS_NOTE_ICON = TabDockIcon.glyph(
            "<path d='M5 4h14v11l-5 5H5zM14 20v-5h5M8.5 9h7M8.5 12.5h4'/>");

    /** The logger of this extension, its lines go to the extension log (Admin → Extensions → Log). */
    private Logger log;

    private static final String AUTHORS_NOTE_VIEW_KEY = AuthorsNoteData.KEY + ".view";

    @Autowired
    private StoryGenerationService storyGenerationService;

    @Autowired
    private CommandService commandService;

    private final AuthorsNoteService authorsNoteService = new AuthorsNoteService();

    /** Kept to unregister it, the service takes the object. */
    private AuthorsNoteCommands commands;

    private ExtensionDecorator storyPartDecorator;
    private Registration reserveRegistration;
    private Registration payloadRegistration;

    private final Set<TabDock> activeTabSheets = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap<>()));

    @Override
    public void onExtensionLoad(Bundle bundle, OsgiService parentService, ExtensionService extensionService) {
        log = parentService.createLogger(bundle);
        try {
            // the Author's Note tab in the left sidebar of the story view (the drawer on a phone), next to the outline
            storyPartDecorator = new ExtensionDecorator() {
                @Override
                public void onMethodEnter(Object instrumented, ExtendableMethodContext context) throws Exception {}

                @Override
                public void onMethodLeave(Object instrumented, ExtendableMethodContext context, Throwable throwing) throws Exception {
                    TabDock leftBar = context.getReflectiveFieldValue(instrumented, "leftBar", TabDock.class);
                    Manuscript currentManuscript = context.getReflectiveFieldValue(instrumented, "currentManuscript", Manuscript.class);

                    if (leftBar != null && currentManuscript != null) {
                        if (ComponentUtil.getData(leftBar, AUTHORS_NOTE_VIEW_KEY) != null) {
                            return;
                        }

                        AuthorsNoteView view = new AuthorsNoteView(currentManuscript, authorsNoteService);
                        leftBar.add("authors-note", T.localized(AUTHORS_NOTE), AUTHORS_NOTE_ICON, view);

                        ComponentUtil.setData(leftBar, AUTHORS_NOTE_VIEW_KEY, view);
                        activeTabSheets.add(leftBar);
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

            // the note as the {{command::authors-note}} macro, to place it in a template by hand
            commands = new AuthorsNoteCommands(authorsNoteService);
            commandService.registerCommands(commands);

            // the context budget is computed in PREPARE_CONTENT - reserve room for the note before it
            reserveRegistration = storyGenerationService.addEventListener(Events.BEFORE_PREPARE_CONTENT,
                    this::reserveAuthorsNote);
            // the payload is complete after PREPARE_PAYLOAD, what the listener sets is sent to the model
            payloadRegistration = storyGenerationService.addEventListener(Events.AFTER_PREPARE_PAYLOAD,
                    this::insertAuthorsNote);

        } catch (Exception e) {
            // there may be no UI (loading at startup), the extension service logs it and skips the extension
            throw new IllegalStateException("Failed to load the Author's Note extension", e);
        }
    }

    private void reserveAuthorsNote(GenerationControllerEvent event, EventChain chain) {
        try {
            // listeners are global - every generation of every user comes here, the note is per book
            Manuscript manuscript = event.getManuscript();
            if (manuscript != null && event.getPrePromptData() != null) {
                AuthorsNoteData data = authorsNoteService.loadCurrent(manuscript);
                // the same note is inserted later, even if the user edits it during the generation
                event.getProperties().put(AuthorsNoteData.KEY, data);
                long tokens = authorsNoteService.countTokens(event.getAi(), data);
                event.getPrePromptData().setReservedTokens(event.getPrePromptData().getReservedTokens() + tokens);
            }
        } catch (Exception e) {
            // the note is then not inserted either - nothing is in the properties
            log.warn("Failed to reserve tokens for the author's note: {}", e.getMessage(), e);
        } finally {
            chain.next();
        }
    }

    private void insertAuthorsNote(GenerationControllerEvent event, EventChain chain) {
        try {
            // only a note that was counted in the context budget is inserted
            AuthorsNoteData data = event.getProperty(AuthorsNoteData.KEY);
            if (data != null) {
                event.setPayload(authorsNoteService.insertNote(event.getPayload(), data));
            }
        } catch (Exception e) {
            // generate without the note rather than fail the generation
            log.warn("Failed to insert the author's note: {}", e.getMessage(), e);
        } finally {
            chain.next();
        }
    }

    @Override
    public void onExtensionUnload(Bundle b, OsgiService osgiService, ExtensionService extensionService) {
        if (commands != null) {
            commandService.unregisterCommands(commands);
            commands = null;
        }
        if (storyPartDecorator != null) {
            extensionService.unregisterDecorator(storyPartDecorator);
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
                    AuthorsNoteView view = (AuthorsNoteView) ComponentUtil.getData(leftBar, AUTHORS_NOTE_VIEW_KEY);
                    if (view != null) {
                        leftBar.remove(view);
                        ComponentUtil.setData(leftBar, AUTHORS_NOTE_VIEW_KEY, null);
                    }
                });
            }
            activeTabSheets.clear();
        }
    }
}
