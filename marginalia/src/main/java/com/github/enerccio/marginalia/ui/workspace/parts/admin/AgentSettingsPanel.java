package com.github.enerccio.marginalia.ui.workspace.parts.admin;

import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.marginalia.domain.service.AgentService;
import com.github.enerccio.marginalia.domain.service.AgentWebhookService;
import com.github.enerccio.llm.commons.domain.traits.APILocals;
import com.github.enerccio.llm.commons.domain.traits.APIReturn;
import com.github.enerccio.llm.commons.domain.traits.Extendable;
import com.github.enerccio.llm.commons.domain.traits.PublicAPI;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.marginalia.loc.MarginaliaLocalization;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.LLMInteract;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.ui.widgets.ResizableTextArea;
import com.github.enerccio.llm.commons.ui.widgets.TemplateHints;
import com.github.enerccio.llm.commons.ui.widgets.TextAreaPopoverComponent;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

/**
 * Administrator's settings of agents for the whole application: the system prompt of the agents that have none of their
 * own and whose users have no default prompt in their settings. Blank is the built-in prompt, which is the placeholder
 * and what the info popover fills in. (What the users may do with agents is the permission {@code AGENTS}.)
 */
@Configurable
@Extendable
public class AgentSettingsPanel implements LLMInteract {

    @Autowired
    private MarginaliaLocalization loc;

    @Autowired
    private AgentService agentService;

    @Autowired
    private AgentWebhookService webhookService;

    private Checkbox webhooksAllowed;

    private TextAreaPopoverComponent promptField;
    private TextAreaPopoverComponent compactionField;

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = Component.class),
            locals = {@APILocals(name = "layout", type = VerticalLayout.class),
                    @APILocals(name = "description", type = Span.class),
                    @APILocals(name = "compactionDescription", type = Span.class),
                    @APILocals(name = "save", type = Button.class)})
    public Component create() throws Exception {
        VerticalLayout layout = new VerticalLayout();
        layout.setSizeFull();

        Span description = new Span(loc.getValue(M_L.HELP_AGENT_DEFAULT_PROMPT_APP));
        description.addClassName(CssStyles.TEXT_SECONDARY);

        promptField = new TextAreaPopoverComponent(loc.getValue(M_L.LABEL_AGENT_DEFAULT_PROMPT));
        promptField.setWidthFull();
        promptField.setPlaceholder(loc.getDefaults().agentPrompt());
        promptField.setPopoverContent(TemplateHints.create(loc, promptField, promptField.getPopover(), null,
                loc.getDefaults().agentPrompt()));
        ResizableTextArea.install(loc, promptField, "240px");

        Span compactionDescription = new Span(loc.getValue(M_L.HELP_AGENT_DEFAULT_COMPACTION_PROMPT_APP));
        compactionDescription.addClassName(CssStyles.TEXT_SECONDARY);

        compactionField = new TextAreaPopoverComponent(loc.getValue(M_L.LABEL_AGENT_DEFAULT_COMPACTION_PROMPT));
        compactionField.setWidthFull();
        compactionField.setPlaceholder(loc.getDefaults().agentCompactionPrompt());
        compactionField.setPopoverContent(TemplateHints.create(loc, compactionField, compactionField.getPopover(), null,
                loc.getDefaults().agentCompactionPrompt()));
        ResizableTextArea.install(loc, compactionField, "240px");

        webhooksAllowed = new Checkbox(loc.getValue(M_L.LABEL_AGENT_WEBHOOKS_ALLOWED));
        webhooksAllowed.setHelperText(loc.getValue(M_L.HELP_AGENT_WEBHOOKS_ALLOWED));

        Button save = new Button(loc.getValue(L.LABEL_SAVE), e -> save());
        save.setThemeName("primary");

        layout.add(description, promptField, compactionDescription, compactionField, webhooksAllowed, save);
        load();
        return layout;
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class))
    private void load() throws Exception {
        promptField.setValue(agentService.getAppSystemPrompt());
        compactionField.setValue(agentService.getAppCompactionPrompt());
        webhooksAllowed.setValue(webhookService.isAllowed());
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "e", type = Exception.class)})
    private void save() {
        try {
            agentService.setAppSystemPrompt(promptField.getValue());
            agentService.setAppCompactionPrompt(compactionField.getValue());
            webhookService.setAllowed(webhooksAllowed.getValue());
            Notification.success(loc.getValue(L.MSG_SETTINGS_SAVED));
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }
}
