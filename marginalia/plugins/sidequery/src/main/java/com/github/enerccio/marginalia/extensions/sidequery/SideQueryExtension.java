package com.github.enerccio.marginalia.extensions.sidequery;

import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.llm.commons.domain.service.ExtensionService;
import com.github.enerccio.llm.commons.domain.service.ExtensionService.ExtendableMethodContext;
import com.github.enerccio.llm.commons.domain.service.ExtensionService.ExtensionDecorator;
import com.github.enerccio.llm.commons.domain.service.NotificationService;
import com.github.enerccio.llm.commons.domain.service.OsgiService;
import com.github.enerccio.llm.commons.extensions.ExtensionHasCss;
import com.github.enerccio.llm.commons.extensions.ApplicationExtension;
import com.github.enerccio.marginalia.extensions.sidequery.model.SideQuerySettings;
import com.github.enerccio.marginalia.extensions.sidequery.service.SideQueryService;
import com.github.enerccio.marginalia.extensions.sidequery.ui.SideQuerySettingsForm;
import com.github.enerccio.marginalia.extensions.sidequery.ui.SideQueryStyles;
import com.github.enerccio.marginalia.extensions.sidequery.ui.SideQueryView;
import com.github.enerccio.llm.commons.ui.main.ApplicationEntryPoint;
import com.github.enerccio.marginalia.ui.main.Main;
import com.github.enerccio.llm.commons.ui.widgets.TabDock;
import com.github.enerccio.llm.commons.ui.widgets.TabDockIcon;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.ComponentUtil;
import com.vaadin.flow.component.accordion.Accordion;
import com.vaadin.flow.component.accordion.AccordionPanel;
import org.osgi.framework.Bundle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

import static com.github.enerccio.marginalia.extensions.sidequery.SideQueryLocalization.*;

@Configurable
public class SideQueryExtension implements ApplicationExtension, ExtensionHasCss {

    /** The icon of the tab in the bar of the minimized tabs: a glyph on a 24 x 24 grid. */
    private static final TabDockIcon SIDE_QUERY_ICON = TabDockIcon.glyph(
            "<circle cx='10.5' cy='10.5' r='6'/><path d='M15 15l5.5 5.5M8.5 9a2 2 0 1 1 2.8 1.8c-.5.3-.8.7-.8 1.2'/><circle cx='10.5' cy='13.9' r='.6' fill='white'/>");

    private static final String SIDE_QUERY_VIEW_KEY = SideQuerySettings.KEY + ".view";
    private static final String SETTINGS_PANEL_KEY = SideQuerySettings.KEY + ".settingsPanel";
    /** The source of the notification that a question is answered, see {@code NotificationService}. */
    public static final String NOTIFY_QUERY = SideQuerySettings.KEY + ".query";

    @Autowired
    private NotificationService notificationService;

    private final SideQueryService sideQueryService = new SideQueryService();

    private ExtensionDecorator storyPartDecorator;
    private ExtensionDecorator userPartDecorator;
    private ExtensionDecorator userPartSaveDecorator;

    private final Set<TabDock> activeTabSheets = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap<>()));
    private final Set<Accordion> activeAccordions = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap<>()));

    @Override
    public void onExtensionLoad(Bundle bundle, OsgiService parentService, ExtensionService extensionService) {
        SideQueryLog.install(parentService.createLogger(bundle));
        sideQueryService.setBundle(bundle);
        notificationService.register(bundle.getSymbolicName(), new NotificationService.Source(NOTIFY_QUERY, () -> T.localized(SIDEQUERY_ANSWER_A_QUESTION)));
        try {
            // Decorate ManuscriptStoryPart to inject SideQuery tab in leftMarginLayout (leftBar TabDock)
            storyPartDecorator = new ExtensionDecorator() {
                @Override
                public void onMethodEnter(Object instrumented, ExtendableMethodContext context) throws Exception {}

                @Override
                public void onMethodLeave(Object instrumented, ExtendableMethodContext context, Throwable throwing) throws Exception {
                    TabDock leftBar = context.getReflectiveFieldValue(instrumented, "leftBar", TabDock.class);
                    Manuscript currentManuscript = context.getReflectiveFieldValue(instrumented, "currentManuscript", Manuscript.class);

                    if (leftBar != null && currentManuscript != null) {
                        if (ComponentUtil.getData(leftBar, SIDE_QUERY_VIEW_KEY) != null) {
                            return;
                        }

                        SideQueryView sideQueryView = new SideQueryView(currentManuscript, sideQueryService);
                        leftBar.add("sidequery", T.localized(SIDE_QUERY), SIDE_QUERY_ICON, sideQueryView);

                        ComponentUtil.setData(leftBar, SIDE_QUERY_VIEW_KEY, sideQueryView);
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

            // Inject extension settings panel into UserPart settings Accordion
            userPartDecorator = new ExtensionDecorator() {
                @Override
                public void onMethodEnter(Object instrumented, ExtendableMethodContext context) throws Exception {}

                @Override
                public void onMethodLeave(Object instrumented, ExtendableMethodContext context, Throwable throwing) throws Exception {
                    Accordion extensionSettings = context.getReflectiveFieldValue(instrumented, "extensionSettings", Accordion.class);
                    if (extensionSettings != null) {
                        AccordionPanel contentPanel = (AccordionPanel) ComponentUtil.getData(extensionSettings, SETTINGS_PANEL_KEY);
                        if (contentPanel != null) {
                            contentPanel.getContent().findFirst().ifPresent(content -> {
                                if (content instanceof SideQuerySettingsForm form) {
                                    form.refresh();
                                }
                            });
                        } else {
                            SideQuerySettingsForm form = new SideQuerySettingsForm(sideQueryService);
                            contentPanel = extensionSettings.add(T.localized(SIDEQUERY_SETTINGS), form);
                            ComponentUtil.setData(extensionSettings, SETTINGS_PANEL_KEY, contentPanel);
                            activeAccordions.add(extensionSettings);
                        }
                    }
                }
            };

            extensionService.registerDecorator(
                    userPartDecorator,
                    "com.github.enerccio.marginalia.ui.workspace.parts.UserPart",
                    "refresh"
            );

            userPartSaveDecorator = new ExtensionDecorator() {
                @Override
                public void onMethodEnter(Object instrumented, ExtendableMethodContext context) throws Exception {
                    UserSetting userSetting = context.getReflectiveFieldValue(instrumented, "userSetting", UserSetting.class);
                    Accordion extensionSettings = context.getReflectiveFieldValue(instrumented, "extensionSettings", Accordion.class);
                    if (extensionSettings != null && userSetting != null) {
                        AccordionPanel contentPanel = (AccordionPanel) ComponentUtil.getData(extensionSettings, SETTINGS_PANEL_KEY);
                        if (contentPanel != null) {
                            contentPanel.getContent().findFirst().ifPresent(content -> {
                                if (content instanceof SideQuerySettingsForm form) {
                                    SideQuerySettings settings = form.save();
                                    sideQueryService.saveSettings(settings, userSetting);
                                }
                            });
                        }
                    }
                }

                @Override
                public void onMethodLeave(Object instrumented, ExtendableMethodContext context, Throwable throwing) throws Exception {}
            };

            extensionService.registerDecorator(
                    userPartSaveDecorator,
                    "com.github.enerccio.marginalia.ui.workspace.parts.UserPart",
                    "save"
            );

        } catch (Exception e) {
            // there may be no UI (loading at startup), the extension service logs it and skips the extension
            throw new IllegalStateException("Failed to load the Side Query extension", e);
        }
    }

    @Override
    public String getCss(ApplicationEntryPoint entryPoint) {
        // the Side Query tab lives in the workspace only
        return entryPoint instanceof Main ? SideQueryStyles.css() : null;
    }

    @Override
    public void onExtensionUnload(Bundle b, OsgiService osgiService, ExtensionService extensionService) {
        SideQueryLog.reset();
        if (storyPartDecorator != null) {
            extensionService.unregisterDecorator(storyPartDecorator);
        }
        if (userPartDecorator != null) {
            extensionService.unregisterDecorator(userPartDecorator);
        }
        if (userPartSaveDecorator != null) {
            extensionService.unregisterDecorator(userPartSaveDecorator);
        }

        // Clean up living tabs from leftBar UI instances on unload
        synchronized (activeTabSheets) {
            for (TabDock leftBar : activeTabSheets) {
                // the components belong to the UIs of all users - change each one in its own session
                UIUtils.accessComponent(leftBar, () -> {
                    SideQueryView sideQueryView = (SideQueryView) ComponentUtil.getData(leftBar, SIDE_QUERY_VIEW_KEY);
                    if (sideQueryView != null) {
                        leftBar.remove(sideQueryView);
                        ComponentUtil.setData(leftBar, SIDE_QUERY_VIEW_KEY, null);
                    }
                });
            }
            activeTabSheets.clear();
        }

        // Clean up settings panels from accordion UI instances on unload
        synchronized (activeAccordions) {
            for (Accordion accordion : activeAccordions) {
                UIUtils.accessComponent(accordion, () -> {
                    AccordionPanel panel = (AccordionPanel) ComponentUtil.getData(accordion, SETTINGS_PANEL_KEY);
                    if (panel != null) {
                        accordion.remove(panel);
                        ComponentUtil.setData(accordion, SETTINGS_PANEL_KEY, null);
                    }
                });
            }
            activeAccordions.clear();
        }
    }
}