package com.github.enerccio.marginalia.extensions.formsofaddress;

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
import com.github.enerccio.llm.commons.extensions.ApplicationExtension;
import com.github.enerccio.marginalia.extensions.formsofaddress.commands.AddressCommands;
import com.github.enerccio.marginalia.extensions.formsofaddress.model.AddressData;
import com.github.enerccio.marginalia.extensions.formsofaddress.service.AddressService;
import com.github.enerccio.marginalia.extensions.formsofaddress.ui.AddressView;
import com.github.enerccio.llm.commons.ui.widgets.TabDock;
import com.github.enerccio.llm.commons.ui.widgets.TabDockIcon;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.github.enerccio.llm.commons.extensions.ExtensionHasCss;
import com.github.enerccio.llm.commons.ui.main.ApplicationEntryPoint;
import com.github.enerccio.marginalia.ui.main.Main;
import com.github.enerccio.marginalia.extensions.formsofaddress.service.AddressService.Insertion;
import com.github.enerccio.marginalia.extensions.formsofaddress.ui.AddressStyles;
import com.github.enerccio.marginalia.extensions.storytracker.block.PayloadInsertion;
import com.vaadin.flow.component.ComponentUtil;
import org.osgi.framework.Bundle;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

import static com.github.enerccio.marginalia.extensions.formsofaddress.FormsOfAddressLocalization.FORMS_OF_ADDRESS;
import static com.github.enerccio.marginalia.extensions.formsofaddress.FormsOfAddressLocalization.T;

@Configurable
public class FormsOfAddressExtension implements ApplicationExtension, ExtensionHasCss {

    /** The icon of the tab in the bar of the minimized tabs: a glyph on a 24 x 24 grid. */
    private static final TabDockIcon FORMS_OF_ADDRESS_ICON = TabDockIcon.glyph(
            "<path d='M3 5h11v8H8l-3 3v-3H3zM17 9h4v8h-2v3l-3-3h-6v-1'/>");

    /** The logger of this extension, its lines go to the extension log (Admin → Extensions → Log). */
    private Logger log;

    private static final String FORMS_OF_ADDRESS_VIEW_KEY = AddressData.KEY + ".view";

    @Autowired
    private StoryGenerationService storyGenerationService;

    @Autowired
    private CommandService commandService;

    private final AddressService addressService = new AddressService();

    /** Kept to unregister it, the service takes the object. */
    private AddressCommands commands;

    private ExtensionDecorator storyPartDecorator;
    private Registration reserveRegistration;
    private Registration payloadRegistration;

    private final Set<TabDock> activeTabSheets = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap<>()));

    @Override
    public void onExtensionLoad(Bundle bundle, OsgiService parentService, ExtensionService extensionService) {
        log = parentService.createLogger(bundle);
        try {
            // the Forms of Address tab in the left sidebar of the story view (the drawer on a phone), next to the outline
            storyPartDecorator = new ExtensionDecorator() {
                @Override
                public void onMethodEnter(Object instrumented, ExtendableMethodContext context) throws Exception {}

                @Override
                public void onMethodLeave(Object instrumented, ExtendableMethodContext context, Throwable throwing) throws Exception {
                    TabDock leftBar = context.getReflectiveFieldValue(instrumented, "leftBar", TabDock.class);
                    Manuscript currentManuscript = context.getReflectiveFieldValue(instrumented, "currentManuscript", Manuscript.class);

                    if (leftBar != null && currentManuscript != null) {
                        if (ComponentUtil.getData(leftBar, FORMS_OF_ADDRESS_VIEW_KEY) != null) {
                            return;
                        }

                        AddressView view = new AddressView(currentManuscript, addressService);
                        leftBar.add("forms-of-address", T.localized(FORMS_OF_ADDRESS), FORMS_OF_ADDRESS_ICON, view);

                        ComponentUtil.setData(leftBar, FORMS_OF_ADDRESS_VIEW_KEY, view);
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

            // the forms as the {{command::forms-of-address}} macro and for agents
            commands = new AddressCommands(addressService);
            commandService.registerCommands(commands);

            // the context budget is computed in PREPARE_CONTENT - reserve room for the forms before it
            reserveRegistration = storyGenerationService.addEventListener(Events.BEFORE_PREPARE_CONTENT,
                    this::reserveFormsOfAddress);
            // the payload is complete after PREPARE_PAYLOAD, what the listener sets is sent to the model
            payloadRegistration = storyGenerationService.addEventListener(Events.AFTER_PREPARE_PAYLOAD,
                    this::insertFormsOfAddress);

        } catch (Exception e) {
            // there may be no UI (loading at startup), the extension service logs it and skips the extension
            throw new IllegalStateException("Failed to load the Forms of Address extension", e);
        }
    }

    private void reserveFormsOfAddress(GenerationControllerEvent event, EventChain chain) {
        try {
            // listeners are global - every generation of every user comes here, the forms are per book
            Manuscript manuscript = event.getManuscript();
            if (manuscript != null && event.getPrePromptData() != null) {
                Insertion insertion = addressService.insertion(addressService.load(manuscript));
                if (insertion != null) {
                    long tokens = addressService.countTokens(event.getAi(), insertion);
                    event.getPrePromptData().setReservedTokens(event.getPrePromptData().getReservedTokens() + tokens);
                    // the same text is inserted later, even if the user edits the forms during the generation
                    event.getProperties().put(AddressData.KEY, insertion);
                }
            }
        } catch (Exception e) {
            // the forms are then not inserted either - nothing is in the properties
            log.warn("Failed to reserve tokens for the forms of address: {}", e.getMessage(), e);
        } finally {
            chain.next();
        }
    }

    private void insertFormsOfAddress(GenerationControllerEvent event, EventChain chain) {
        try {
            // only what was counted in the context budget is inserted
            Insertion insertion = event.getProperty(AddressData.KEY);
            if (insertion != null) {
                event.setPayload(PayloadInsertion.insert(event.getPayload(), insertion.text(), insertion.depth(), insertion.role()));
            }
        } catch (Exception e) {
            // generate without the forms rather than fail the generation
            log.warn("Failed to insert the forms of address: {}", e.getMessage(), e);
        } finally {
            chain.next();
        }
    }

    @Override
    public String getCss(ApplicationEntryPoint entryPoint) {
        // the tab lives in the workspace only
        return entryPoint instanceof Main ? AddressStyles.css() : null;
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
                    AddressView view = (AddressView) ComponentUtil.getData(leftBar, FORMS_OF_ADDRESS_VIEW_KEY);
                    if (view != null) {
                        leftBar.remove(view);
                        ComponentUtil.setData(leftBar, FORMS_OF_ADDRESS_VIEW_KEY, null);
                    }
                });
            }
            activeTabSheets.clear();
        }
    }
}
