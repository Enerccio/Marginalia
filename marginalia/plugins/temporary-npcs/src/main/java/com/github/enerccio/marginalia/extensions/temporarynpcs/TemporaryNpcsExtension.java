package com.github.enerccio.marginalia.extensions.temporarynpcs;

import com.github.enerccio.llm.commons.domain.service.OsgiService;
import com.github.enerccio.llm.commons.extensions.ApplicationExtension;
import com.github.enerccio.llm.commons.extensions.ExtensionService;
import com.github.enerccio.llm.commons.extensions.ExtensionService.ExtendableMethodContext;
import com.github.enerccio.llm.commons.extensions.ExtensionService.ExtensionDecorator;
import com.github.enerccio.llm.commons.ui.widgets.TabDock;
import com.github.enerccio.llm.commons.ui.widgets.TabDockIcon;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.StoryGenerationService;
import com.github.enerccio.marginalia.domain.service.impl.generation.Events;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationControllerEvent;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationControllerEvent.EventChain;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationControllerEvent.Registration;
import com.github.enerccio.marginalia.domain.service.impl.generation.dto.PrePromptData;
import com.github.enerccio.marginalia.extensions.TemplatePropertyRegistry;
import com.github.enerccio.marginalia.extensions.temporarynpcs.model.Insertion;
import com.github.enerccio.marginalia.extensions.temporarynpcs.model.NpcRegistry;
import com.github.enerccio.marginalia.extensions.temporarynpcs.service.LoreGeneratorBridge;
import com.github.enerccio.marginalia.extensions.temporarynpcs.service.TemporaryNpcsService;
import com.github.enerccio.marginalia.extensions.temporarynpcs.ui.TemporaryNpcsView;
import com.vaadin.flow.component.ComponentUtil;
import org.apache.commons.lang3.StringUtils;
import org.osgi.framework.Bundle;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

import static com.github.enerccio.marginalia.extensions.temporarynpcs.TemporaryNpcsLocalization.*;

/**
 * Temporary NPCs: minor characters written down as a name and a text, kept for the user, for a folder or for a book, and checked per
 * book to go into the prompt of its turns, like lore entries that are always active while checked. The story view gets a tab with
 * the list; the checked ones go in with the lore (or in front of the instructions) and are the template value
 * {@code {{temporary-npcs}}}.
 */
@Configurable
public class TemporaryNpcsExtension implements ApplicationExtension {

    /** The name templates use. */
    public static final String TEMPLATE_NAME = "temporary-npcs";

    private static final TabDockIcon ICON = TabDockIcon.glyph(
            "<path d='M9 11a3 3 0 1 0 0-6 3 3 0 0 0 0 6zM3 20c0-3.3 2.7-6 6-6s6 2.7 6 6M17 4v6M14 7h6'/>");

    private static final String VIEW_KEY = NpcRegistry.KEY + ".view";

    private Logger log;

    @Autowired
    private StoryGenerationService storyGenerationService;

    private final TemporaryNpcsService service = new TemporaryNpcsService();
    private LoreGeneratorBridge loreGenerator;

    private ExtensionDecorator storyPartDecorator;
    private Registration insertRegistration;

    private final Set<TabDock> activeTabSheets = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap<>()));

    @Override
    public void onExtensionLoad(Bundle bundle, OsgiService parentService, ExtensionService extensionService) {
        log = parentService.createLogger(bundle);
        loreGenerator = new LoreGeneratorBridge(parentService);
        try {
            storyPartDecorator = new ExtensionDecorator() {
                @Override
                public void onMethodEnter(Object instrumented, ExtendableMethodContext context) {
                }

                @Override
                public void onMethodLeave(Object instrumented, ExtendableMethodContext context, Throwable throwing) throws Exception {
                    TabDock leftBar = context.getReflectiveFieldValue(instrumented, "leftBar", TabDock.class);
                    Manuscript book = context.getReflectiveFieldValue(instrumented, "currentManuscript", Manuscript.class);
                    if (leftBar == null || book == null || ComponentUtil.getData(leftBar, VIEW_KEY) != null) {
                        return;
                    }
                    TemporaryNpcsView view = new TemporaryNpcsView(book, service, loreGenerator);
                    leftBar.add("temporary-npcs", T.localized(TEMPORARY_NPCS), ICON, view);
                    ComponentUtil.setData(leftBar, VIEW_KEY, view);
                    activeTabSheets.add(leftBar);
                }
            };
            extensionService.registerDecorator(storyPartDecorator,
                    "com.github.enerccio.marginalia.ui.dialogs.manuscript.ManuscriptStoryPart", "renderStoryContent");
            extensionService.registerDecorator(storyPartDecorator,
                    "com.github.enerccio.marginalia.ui.dialogs.phone.manuscript.PhoneManuscriptStoryPart", "renderStoryContent");

            TemplatePropertyRegistry.register(TEMPLATE_NAME, TEMPLATE_NAME, () -> T.localized(THE_CHECKED_TEMPORARY_NPCS_OF_THE_BOOK),
                    service::promptText);

            // the lore is in the prompt data after the lorebook step; the content step reads it after this event
            insertRegistration = storyGenerationService.addEventListener(Events.AFTER_PROCESS_LOREBOOK, this::insert);
        } catch (Exception e) {
            throw new IllegalStateException("Failed to load the Temporary NPCs extension", e);
        }
    }

    private void insert(GenerationControllerEvent event, EventChain chain) {
        try {
            // listeners are global: every generation of every user comes here, the NPCs are per book
            Manuscript book = event.getManuscript();
            PrePromptData data = event.getPrePromptData();
            if (book != null && data != null) {
                Insertion insertion = service.bookData(book).getInsertion();
                if (insertion != Insertion.TEMPLATE_ONLY) {
                    String text = service.promptText(book);
                    if (StringUtils.isNotBlank(text)) {
                        if (insertion == Insertion.LORE_BLOCK) {
                            String lore = StringUtils.isBlank(data.getBackgroundLore()) ? text : data.getBackgroundLore() + "\n\n" + text;
                            data.setBackgroundLore(lore);
                            data.setBackgroundLoreTokens(service.countTokens(event.getAi(), lore));
                        } else {
                            String prompt = data.getUserPromptProcessed();
                            data.setUserPromptProcessed(StringUtils.isBlank(prompt) ? text : text + "\n\n" + prompt);
                            data.setUserPromptProcessedTokens(service.countTokens(event.getAi(), data.getUserPromptProcessed()));
                        }
                    }
                }
            }
        } catch (Exception e) {
            // generate without the NPCs rather than fail the generation
            log.warn("Failed to insert the temporary NPCs: {}", e.getMessage(), e);
        } finally {
            chain.next();
        }
    }

    @Override
    public void onExtensionUnload(Bundle bundle, OsgiService osgiService, ExtensionService extensionService) {
        TemplatePropertyRegistry.unregister(TEMPLATE_NAME);
        if (storyPartDecorator != null) {
            extensionService.unregisterDecorator(storyPartDecorator);
            storyPartDecorator = null;
        }
        if (insertRegistration != null) {
            insertRegistration.unregister();
            insertRegistration = null;
        }
        synchronized (activeTabSheets) {
            for (TabDock leftBar : activeTabSheets) {
                UIUtils.accessComponent(leftBar, () -> {
                    TemporaryNpcsView view = (TemporaryNpcsView) ComponentUtil.getData(leftBar, VIEW_KEY);
                    if (view != null) {
                        leftBar.remove(view);
                        ComponentUtil.setData(leftBar, VIEW_KEY, null);
                    }
                });
            }
            activeTabSheets.clear();
        }
    }
}
