package com.github.enerccio.marginalia.extensions.loreupdater;

import com.github.enerccio.llm.commons.extensions.ModelReplacers;
import com.github.enerccio.marginalia.domain.service.ModelReferenceService;
import com.github.enerccio.marginalia.extensions.loreupdater.model.LoreLayer;
import com.github.enerccio.llm.commons.domain.service.OsgiService;
import com.github.enerccio.llm.commons.extensions.ApplicationExtension;
import com.github.enerccio.llm.commons.extensions.ExtensionService;
import com.github.enerccio.llm.commons.extensions.ExtensionService.ExtendableMethodContext;
import com.github.enerccio.llm.commons.extensions.ExtensionService.ExtensionDecorator;
import com.github.enerccio.llm.commons.ui.widgets.TabDock;
import com.github.enerccio.llm.commons.ui.widgets.TabDockIcon;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.StoryGenerationService;
import com.github.enerccio.marginalia.domain.service.impl.generation.Events;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationControllerEvent;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationControllerEvent.EventChain;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationControllerEvent.Registration;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationProperties;
import com.github.enerccio.marginalia.extensions.InheritedSetting;
import com.github.enerccio.marginalia.extensions.InheritedSettingRegistry;
import com.github.enerccio.marginalia.extensions.loreupdater.service.LoreUpdaterService;
import com.github.enerccio.marginalia.extensions.loreupdater.service.UpdatePrompt;
import com.github.enerccio.marginalia.extensions.loreupdater.service.VcsBridge;
import com.github.enerccio.marginalia.extensions.loreupdater.ui.LoreFacade;
import com.github.enerccio.marginalia.ui.widgets.LoreSectionsBar;
import com.github.enerccio.marginalia.extensions.loreupdater.ui.LoreUpdatesView;
import com.github.enerccio.marginalia.ui.components.LorebookView;
import com.github.enerccio.marginalia.ui.components.PhoneLorebookView;
import com.github.enerccio.marginalia.ui.dialogs.ManuscriptDialog;
import com.github.enerccio.marginalia.ui.dialogs.phone.PhoneManuscriptDialog;
import com.vaadin.flow.component.ComponentUtil;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import org.osgi.framework.Bundle;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.function.Supplier;

import static com.github.enerccio.marginalia.extensions.loreupdater.LoreUpdaterLocalization.*;

/**
 * Lore Updater: a book keeps its own versions of lore entries the story changed, without changing the entries (other books use
 * the same lorebook). The turns use the version that holds at their place in the story; the book's Lore tab shows it and its edits
 * go into it; the story view gets a tab with the versions, their differences, a reading of the story by the model and the way back
 * (the log and the checkpoints). A version can be written into the entry.
 */
@Configurable
public class LoreUpdaterExtension implements ApplicationExtension {

    @Autowired
    private ModelReplacers modelReplacers;

    @Autowired
    private ModelReferenceService modelReferences;

    private static final TabDockIcon ICON = TabDockIcon.glyph(
            "<path d='M4 4h11l5 5v11H4zM15 4v5h5M8 13h8M8 17h5'/><path d='M17 15l3 3-3 3'/>");

    private static final String LOREBOOK_VIEW = "com.github.enerccio.marginalia.ui.components.LorebookView";
    private static final String PHONE_LOREBOOK_VIEW = "com.github.enerccio.marginalia.ui.components.PhoneLorebookView";
    private static final String VIEW_KEY = LoreUpdaterService.SOURCE + ".view";

    private Logger log;

    @Autowired
    private StoryGenerationService storyGenerationService;

    @Autowired
    private InheritedSettingRegistry inheritedSettingRegistry;

    private final LoreUpdaterService service = new LoreUpdaterService();

    private ExtensionDecorator storyPartDecorator;
    private ExtensionDecorator lorePartDecorator;
    private ExtensionDecorator detailDecorator;
    private ExtensionDecorator saveDecorator;
    private Registration substituteRegistration;

    private final Set<TabDock> activeTabSheets = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap<>()));
    private final Set<VerticalLayout> activeDetails = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap<>()));

    @Override
    public void onExtensionLoad(Bundle bundle, OsgiService parentService, ExtensionService extensionService) {
        log = parentService.createLogger(bundle);
        // the model chosen for the extension, when the user replaces it by another one
        modelReplacers.register(bundle.getSymbolicName(), new ModelReplacers.Replacer(bundle.getSymbolicName(), () -> T.localized(LORE_UPDATER),
                replacement -> modelReferences.replace(replacement,
                        new ModelReferenceService.Places(Set.of(LoreLayer.KEY), Set.of("aiUuid")))));
        service.setVcs(new VcsBridge(parentService));
        try {
            inheritedSettingRegistry.register(bundle.getSymbolicName(), InheritedSetting.textArea(LoreUpdaterService.PROMPT,
                            () -> T.localized(LORE_UPDATE_PROMPT))
                    .group(() -> T.localized(LORE_UPDATER))
                    .help(() -> T.localized(THE_SYSTEM_MESSAGE_THAT_TELLS_THE_MODEL))
                    .fallback(() -> UpdatePrompt.DEFAULT_SYSTEM));

            // the tab of the story view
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
                    LoreUpdatesView view = new LoreUpdatesView(book, service);
                    leftBar.add(LoreUpdaterService.SOURCE, T.localized(LORE_UPDATES), ICON, view);
                    ComponentUtil.setData(leftBar, VIEW_KEY, view);
                    activeTabSheets.add(leftBar);
                }
            };
            extensionService.registerDecorator(storyPartDecorator,
                    "com.github.enerccio.marginalia.ui.dialogs.manuscript.ManuscriptStoryPart", "renderStoryContent");
            extensionService.registerDecorator(storyPartDecorator,
                    "com.github.enerccio.marginalia.ui.dialogs.phone.manuscript.PhoneManuscriptStoryPart", "renderStoryContent");

            // the Lore tab of a book: its view learns the book, so that the entries show (and edit) the book's versions
            lorePartDecorator = new ExtensionDecorator() {
                @Override
                public void onMethodEnter(Object instrumented, ExtendableMethodContext context) {
                }

                @Override
                public void onMethodLeave(Object instrumented, ExtendableMethodContext context, Throwable throwing) throws Exception {
                    Object parent = context.getReflectiveFieldValue(instrumented, "parent", Object.class);
                    Supplier<Manuscript> book = parent instanceof ManuscriptDialog dialog ? dialog::getManuscript
                            : parent instanceof PhoneManuscriptDialog phone ? phone::getManuscript : null;
                    Object view = context.getReflectiveFieldValue(instrumented, "lorebookView", Object.class);
                    if (book != null && view instanceof VerticalLayout lorebookView) {
                        LoreFacade.attach(lorebookView, book);
                    }
                }
            };
            extensionService.registerDecorator(lorePartDecorator,
                    "com.github.enerccio.marginalia.ui.dialogs.manuscript.ManuscriptLorebookPart", "create");
            extensionService.registerDecorator(lorePartDecorator,
                    "com.github.enerccio.marginalia.ui.dialogs.phone.manuscript.PhoneManuscriptLorebookPart", "create");

            // an opened entry of that view: the text that holds at the end of the active branch, and the bar of the facade
            detailDecorator = new ExtensionDecorator() {
                @Override
                public void onMethodEnter(Object instrumented, ExtendableMethodContext context) {
                }

                @Override
                public void onMethodLeave(Object instrumented, ExtendableMethodContext context, Throwable throwing) throws Exception {
                    if (!(instrumented instanceof VerticalLayout lorebookView) || !isLorebookView(lorebookView) || throwing != null) {
                        return;
                    }
                    Supplier<Manuscript> book = LoreFacade.bookOf(lorebookView);
                    LorebookEntry entry = context.getMethodArgument("entry", LorebookEntry.class);
                    VerticalLayout details = context.getLocalVariable("detailsLayout", VerticalLayout.class);
                    TextArea payload = context.getLocalVariable("payloadField", TextArea.class);
                    if (book == null || entry == null || details == null || payload == null || book.get() == null) {
                        return;
                    }
                    LoreSectionsBar sections = context.getLocalVariable("sectionsBar", LoreSectionsBar.class);
                    LoreFacade facade = new LoreFacade(service, lorebookView, book, entry, payload, currentLorebookOf(lorebookView), sections);
                    // above the field, below the section tabs
                    int index = details.indexOf(payload);
                    details.addComponentAtIndex(Math.max(index, 0), facade);
                    activeDetails.add(details);
                }
            };
            extensionService.registerDecorator(detailDecorator, LOREBOOK_VIEW, "createEntryDetailLayout");
            extensionService.registerDecorator(detailDecorator, PHONE_LOREBOOK_VIEW, "createEntryDetailLayout");

            // a change of the text in that view goes into the book's version, the entry keeps its own text
            saveDecorator = new ExtensionDecorator() {
                @Override
                public void onMethodEnter(Object instrumented, ExtendableMethodContext context) throws Exception {
                    if (instrumented instanceof VerticalLayout lorebookView && isLorebookView(lorebookView)) {
                        LorebookEntry entry = context.getMethodArgument("entry", LorebookEntry.class);
                        if (entry != null) {
                            LoreFacade.beforeSave(service, lorebookView, entry);
                        }
                    }
                }

                @Override
                public void onMethodLeave(Object instrumented, ExtendableMethodContext context, Throwable throwing) {
                }
            };
            extensionService.registerDecorator(saveDecorator, LOREBOOK_VIEW, "saveEntry");
            extensionService.registerDecorator(saveDecorator, PHONE_LOREBOOK_VIEW, "saveEntry");

            // the activated entries are rendered after this event: the versions go in there
            substituteRegistration = storyGenerationService.addEventListener(Events.PROCESS_ACTIVATED_ENTRIES, this::substitute);
        } catch (Exception e) {
            throw new IllegalStateException("Failed to load the Lore Updater extension", e);
        }
    }

    private void substitute(GenerationControllerEvent event, EventChain chain) {
        try {
            // listeners are global: every generation of every user comes here, the versions are per book
            Manuscript book = event.getManuscript();
            List<LorebookEntry> activated = event.getProperty(GenerationProperties.ACTIVATED_LOREBOOK_ENTRIES);
            if (book != null && activated != null && !activated.isEmpty()) {
                List<LorebookEntry> entries = new ArrayList<>(activated);
                service.substitute(book, event.getRequest(), entries);
                event.getProperties().put(GenerationProperties.ACTIVATED_LOREBOOK_ENTRIES, entries);
            }
        } catch (Exception e) {
            // generate with the entries' own texts rather than fail the generation
            log.warn("Failed to put the book's versions of the lore into the prompt: {}", e.getMessage(), e);
        } finally {
            chain.next();
        }
    }

    private static boolean isLorebookView(VerticalLayout view) {
        return view instanceof LorebookView || view instanceof PhoneLorebookView;
    }

    private static com.github.enerccio.marginalia.domain.model.impl.Lorebook currentLorebookOf(VerticalLayout view) {
        return view instanceof PhoneLorebookView phone ? phone.getCurrentLorebook() : ((LorebookView) view).getCurrentLorebook();
    }

    @Override
    public void onExtensionUnload(Bundle bundle, OsgiService osgiService, ExtensionService extensionService) {
        inheritedSettingRegistry.unregisterAll(bundle.getSymbolicName());
        for (ExtensionDecorator decorator : new ExtensionDecorator[]{storyPartDecorator, lorePartDecorator, detailDecorator, saveDecorator}) {
            if (decorator != null) {
                extensionService.unregisterDecorator(decorator);
            }
        }
        storyPartDecorator = lorePartDecorator = detailDecorator = saveDecorator = null;
        if (substituteRegistration != null) {
            substituteRegistration.unregister();
            substituteRegistration = null;
        }
        synchronized (activeTabSheets) {
            for (TabDock leftBar : activeTabSheets) {
                UIUtils.accessComponent(leftBar, () -> {
                    LoreUpdatesView view = (LoreUpdatesView) ComponentUtil.getData(leftBar, VIEW_KEY);
                    if (view != null) {
                        leftBar.remove(view);
                        ComponentUtil.setData(leftBar, VIEW_KEY, null);
                    }
                });
            }
            activeTabSheets.clear();
        }
        synchronized (activeDetails) {
            for (VerticalLayout details : activeDetails) {
                UIUtils.accessComponent(details, () -> details.getChildren().filter(LoreFacade.class::isInstance).toList()
                        .forEach(facade -> ((LoreFacade) facade).detach()));
            }
            activeDetails.clear();
        }
    }
}
