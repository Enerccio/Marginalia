package com.github.enerccio.marginalia.ui.workspace.phone.parts;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.domain.model.impl.Usage;
import com.github.enerccio.llm.commons.domain.service.AIService;
import com.github.enerccio.llm.commons.domain.service.InferenceServices;
import com.github.enerccio.llm.commons.domain.service.UsageService;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.LLMInteract;
import com.github.enerccio.llm.commons.ui.LLMInteraction;
import com.github.enerccio.marginalia.ui.dialogs.*;
import com.github.enerccio.llm.commons.ui.dialogs.*;
import com.github.enerccio.marginalia.ui.workspace.Workspace;
import com.github.enerccio.marginalia.ui.workspace.WorkspaceComponent;
import com.github.enerccio.marginalia.ui.workspace.WorkspaceLLMSupport;
import com.github.enerccio.llm.commons.utils.AITypes;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.text.NumberFormat;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The model list for phones. Instead of the type, name and action columns of the desktop list it has a text column
 * (type and name on two lines) and a column with the buttons, so it fits a narrow screen.
 */
@Configurable
@Extendable
public class PhoneAIPart implements WorkspaceComponent {

    @Autowired
    private Localization loc;

    @Autowired
    private AIService aiService;

    @Autowired
    private InferenceServices inferenceServices;

    @Autowired
    private UsageService usageService;

    private final Workspace workspace;
    private Grid<AI> grid;
    private Button addModelButton;
    private final Map<Long, Usage> usages = new HashMap<>();
    private boolean administrator;
    private boolean canCreate;

    public PhoneAIPart(Workspace workspace) {
        this.workspace = workspace;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = String.class))
    public String getName() {
        return loc.getValue(M_L.LABEL_MODELS);
    }

    @PublicAPI(from = "1.14.1",
            returns = @APIReturn(type = Component.class),
            locals = {@APILocals(name = "mainLayout", type = VerticalLayout.class),
                    @APILocals(name = "addModelButton", type = Button.class),
                    @APILocals(name = "replaceModelButton", type = Button.class)})
    @Override
    public Component create() throws Exception {
        VerticalLayout mainLayout = new VerticalLayout();
        mainLayout.setSizeFull();
        mainLayout.setPadding(true);
        mainLayout.setSpacing(true);

        Button addModelButton = new Button(loc.getValue(M_L.LABEL_ADD_MODEL), Solid.PLUS.create(), event -> {
            AIDialog dialog = new com.github.enerccio.marginalia.ui.dialogs.MarginaliaAIDialog();
            dialog.setOnSave(this::refreshGrid);
            dialog.create();
            dialog.open();
        });
        addModelButton.setThemeName("primary");
        addModelButton.setWidthFull();
        this.addModelButton = addModelButton;

        grid = new Grid<>();
        grid.setSizeFull();
        // rows grow with their content, so a long name breaks into lines instead of running under the buttons
        grid.addThemeVariants(GridVariant.LUMO_WRAP_CELL_CONTENT);
        // the five buttons would take half of the width: they go under the text
        grid.addComponentColumn(this::createCard).setFlexGrow(1);

        Button replaceModelButton = new Button(loc.getValue(L.LABEL_REPLACE_MODEL), Solid.RIGHT_LEFT.create(), event -> {
            ReplaceModelDialog dialog = new ReplaceModelDialog(this::refreshGrid);
            dialog.create();
            dialog.open();
        });
        replaceModelButton.setWidthFull();

        mainLayout.add(addModelButton, replaceModelButton, grid);
        mainLayout.setFlexGrow(1, grid);

        refreshGrid();
        return mainLayout;
    }

    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = Component.class),
            parameters = {@APIParameter(name = "ai", type = AI.class)},
            locals = {@APILocals(name = "card", type = VerticalLayout.class)})
    private Component createCard(AI ai) {
        VerticalLayout card = new VerticalLayout(createText(ai), createActions(ai));
        card.setPadding(false);
        card.setSpacing(false);
        card.setWidthFull();
        return card;
    }

    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = Component.class),
            parameters = {@APIParameter(name = "ai", type = AI.class)},
            locals = {@APILocals(name = "textLayout", type = VerticalLayout.class)})
    private Component createText(AI ai) {
        VerticalLayout textLayout = new VerticalLayout();
        textLayout.setPadding(false);
        textLayout.setSpacing(false);
        textLayout.setWidthFull();
        textLayout.addClassName(CssStyles.MIN_WIDTH_0);

        textLayout.add(createLine(loc.getValue(L.LABEL_TYPE), AITypes.label(loc, inferenceServices, ai)));
        textLayout.add(createLine(loc.getValue(L.LABEL_NAME), ai.getName()));
        if (ai.isShared()) {
            textLayout.add(createLine(loc.getValue(M_L.LABEL_SHARED), loc.getValue(L.LABEL_YES)));
        }
        textLayout.add(createLine(loc.getValue(L.LABEL_TOKENS_SENT), formatTokens(usages.get(ai.getId()) == null ? 0 : usages.get(ai.getId()).getPrefillTokens())));
        textLayout.add(createLine(loc.getValue(L.LABEL_TOKENS_GENERATED), formatTokens(usages.get(ai.getId()) == null ? 0 : usages.get(ai.getId()).getGeneratedTokens())));
        return textLayout;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = Span.class),
            parameters = {@APIParameter(name = "label", type = String.class),
                    @APIParameter(name = "value", type = String.class)},
            locals = {@APILocals(name = "line", type = Span.class)})
    private Span createLine(String label, String value) {
        Span line = new Span(label + ": " + value);
        line.addClassNames(CssStyles.WHITE_SPACE_NORMAL, CssStyles.WRAP_ANYWHERE);
        return line;
    }

    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = Component.class),
            parameters = {@APIParameter(name = "ai", type = AI.class)},
            locals = {@APILocals(name = "editButton", type = Button.class),
                    @APILocals(name = "cloneButton", type = Button.class),
                    @APILocals(name = "deleteButton", type = Button.class),
                    @APILocals(name = "infoButton", type = Button.class),
                    @APILocals(name = "limitsButton", type = Button.class),
                    @APILocals(name = "actions", type = HorizontalLayout.class)})
    private Component createActions(AI ai) {
        Button editButton = new Button(Solid.PEN.create(), event -> {
            AIDialog dialog = new com.github.enerccio.marginalia.ui.dialogs.MarginaliaAIDialog(ai);
            dialog.setOnSave(this::refreshGrid);
            dialog.create();
            dialog.open();
        });

        Button cloneButton = new Button(Solid.CLONE.create(), event -> cloneModel(ai));
        cloneButton.setTooltipText(loc.getValue(M_L.LABEL_CLONE_PROVIDER));

        Button deleteButton = new Button(Solid.TRASH.create(), event ->
                ConfirmDialog.show(loc.getValue(L.MSG_CONFIRM_DELETE), () -> {
                    try {
                        aiService.delete(ai, false);
                        refreshGrid();
                    } catch (Exception e) {
                        UIUtils.internalServerError(loc, e);
                    }
                }));
        deleteButton.setThemeName("error tertiary");

        // what the user used of a shared AI and what they are limited to
        Button infoButton = new Button(Solid.INFO_CIRCLE.create(), event -> AILimitInfoDialog.show(ai));
        infoButton.setTooltipText(loc.getValue(L.LABEL_YOUR_LIMITS));
        infoButton.setVisible(ai.isShared());

        // the limits of the users of a shared AI
        Button limitsButton = new Button(Solid.USER_LOCK.create(), event -> AILimitsDialog.show(ai));
        limitsButton.setTooltipText(loc.getValue(L.LABEL_LIMITS));

        // AIs shared by somebody else can be used, not seen or changed
        boolean own = aiService.isOwnedByCurrentUser(ai);
        editButton.setVisible(own);
        cloneButton.setVisible(own && canCreate);
        deleteButton.setVisible(own);
        limitsButton.setVisible(own && ai.isShared() && administrator);

        HorizontalLayout actions = new HorizontalLayout(infoButton, limitsButton, editButton, cloneButton, deleteButton);
        actions.setSpacing(false);
        actions.setAlignItems(FlexComponent.Alignment.CENTER);
        actions.addClassName(CssStyles.FLEX_SHRINK_0);
        return actions;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class))
    @Override
    public void refresh() throws Exception {
        refreshGrid();
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "connections", type = List.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void refreshGrid() {
        if (grid == null) {
            return;
        }
        try {
            List<AI> connections = aiService.findAllForUser();
            connections.sort(Comparator.comparing(AI::getName));
            administrator = aiService.isAdministrator();
            usages.clear();
            usageService.findAllForUser().forEach(usage -> usages.put(usage.getAi().getId(), usage));
            canCreate = aiService.canCreate();
            addModelButton.setVisible(canCreate);
            grid.setItems(connections);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "ai", type = AI.class)})
    private void cloneModel(AI ai) {
        CloneNameDialog.show(loc, loc.getValue(M_L.LABEL_CLONE_PROVIDER), ai.getName(), name -> {
            try {
                aiService.cloneAI(ai, name);
                refreshGrid();
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        });
    }

    @PublicAPI(from = "1.3.0",
            returns = @APIReturn(type = String.class))
    @Override
    public String getLLMState() {
        return WorkspaceLLMSupport.describeTable("models", grid, addModelButton);
    }

    @PublicAPI(from = "1.3.0",
            returns = @APIReturn(type = Map.class))
    @Override
    public Map<String, LLMInteraction> getInteraction() {
        return LLMInteract.dialogButtons(addModelButton);
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class))
    @Override
    public void onTabSwitched() throws Exception {
        refresh();
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class))
    @Override
    public void onTabClosed() throws Exception {

    }

    private static String formatTokens(long tokens) {
        return NumberFormat.getIntegerInstance().format(tokens);
    }
}
