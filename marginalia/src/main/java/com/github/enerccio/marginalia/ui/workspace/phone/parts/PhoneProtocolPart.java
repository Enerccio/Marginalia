package com.github.enerccio.marginalia.ui.workspace.phone.parts;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.domain.model.impl.Protocol;
import com.github.enerccio.llm.commons.domain.service.ProtocolService;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.LLMInteract;
import com.github.enerccio.llm.commons.ui.LLMInteraction;
import com.github.enerccio.marginalia.ui.dialogs.CloneNameDialog;
import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;
import com.github.enerccio.llm.commons.ui.dialogs.ProtocolDialog;
import com.github.enerccio.marginalia.ui.dialogs.SharedImportDialog;
import com.github.enerccio.marginalia.ui.workspace.Workspace;
import com.github.enerccio.marginalia.ui.workspace.WorkspaceComponent;
import com.github.enerccio.marginalia.ui.workspace.WorkspaceLLMSupport;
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

import java.util.Comparator;
import java.util.List;
import java.util.Map;

/**
 * The protocol list for phones. Instead of the type, name and action columns of the desktop list it has a text column
 * (type and name on two lines) and a column with the buttons, so it fits a narrow screen.
 */
@Configurable
@Extendable
public class PhoneProtocolPart implements WorkspaceComponent {

    @Autowired
    private Localization loc;

    @Autowired
    private ProtocolService protocolService;

    private final Workspace workspace;
    private Grid<Protocol> grid;
    private Button addProtocolButton;

    public PhoneProtocolPart(Workspace workspace) {
        this.workspace = workspace;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = String.class))
    public String getName() {
        return loc.getValue(L.LABEL_PROTOCOLS);
    }

    @PublicAPI(from = "1.7.0",
            returns = @APIReturn(type = Component.class),
            locals = {@APILocals(name = "mainLayout", type = VerticalLayout.class),
                    @APILocals(name = "addProtocolButton", type = Button.class),
                    @APILocals(name = "importFromOtherUserButton", type = Button.class)})
    @Override
    public Component create() throws Exception {
        VerticalLayout mainLayout = new VerticalLayout();
        mainLayout.setSizeFull();
        mainLayout.setPadding(true);
        mainLayout.setSpacing(true);

        Button addProtocolButton = new Button(loc.getValue(M_L.LABEL_ADD_PROTOCOL), Solid.PLUS.create(), event -> {
            ProtocolDialog dialog = new ProtocolDialog();
            dialog.setOnSave(this::refreshGrid);
            dialog.create();
            dialog.open();
        });
        addProtocolButton.setThemeName("primary");
        this.addProtocolButton = addProtocolButton;
        addProtocolButton.setWidthFull();

        Button importFromOtherUserButton = new Button(loc.getValue(M_L.LABEL_IMPORT_FROM_OTHER_USER), Solid.FILE_IMPORT.create(),
                event -> SharedImportDialog.forProtocols(loc, protocolService, imported -> refreshGrid()).open());
        importFromOtherUserButton.setWidthFull();

        grid = new Grid<>();
        grid.setSizeFull();
        // rows grow with their content, so a long name breaks into lines instead of running under the buttons
        grid.addThemeVariants(GridVariant.LUMO_WRAP_CELL_CONTENT);
        grid.addComponentColumn(this::createText).setFlexGrow(1);
        grid.addComponentColumn(this::createActions).setFlexGrow(0).setAutoWidth(true);

        mainLayout.add(addProtocolButton, importFromOtherUserButton, grid);
        mainLayout.setFlexGrow(1, grid);

        refreshGrid();
        return mainLayout;
    }

    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = Component.class),
            parameters = {@APIParameter(name = "protocol", type = Protocol.class)},
            locals = {@APILocals(name = "textLayout", type = VerticalLayout.class)})
    private Component createText(Protocol protocol) {
        VerticalLayout textLayout = new VerticalLayout();
        textLayout.setPadding(false);
        textLayout.setSpacing(false);
        textLayout.setWidthFull();
        textLayout.addClassName(CssStyles.MIN_WIDTH_0);

        textLayout.add(createLine(loc.getValue(L.LABEL_TYPE), loc.getValue(loc.getProtocolType(protocol.getProtocolType()))));
        textLayout.add(createLine(loc.getValue(L.LABEL_NAME), protocol.getName()));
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
            parameters = {@APIParameter(name = "protocol", type = Protocol.class)},
            locals = {@APILocals(name = "editButton", type = Button.class),
                    @APILocals(name = "cloneButton", type = Button.class),
                    @APILocals(name = "deleteButton", type = Button.class),
                    @APILocals(name = "actions", type = HorizontalLayout.class)})
    private Component createActions(Protocol protocol) {
        Button editButton = new Button(Solid.PEN.create(), event -> {
            ProtocolDialog dialog = new ProtocolDialog(protocol);
            dialog.setOnSave(this::refreshGrid);
            dialog.create();
            dialog.open();
        });

        Button cloneButton = new Button(Solid.CLONE.create(), event -> cloneProtocol(protocol));
        cloneButton.setTooltipText(loc.getValue(M_L.LABEL_CLONE_PROTOCOL));

        Button deleteButton = new Button(Solid.TRASH.create(), event ->
                ConfirmDialog.show(loc.getValue(L.MSG_CONFIRM_DELETE), () -> {
                    try {
                        protocolService.delete(protocol, false);
                        refreshGrid();
                    } catch (Exception e) {
                        UIUtils.internalServerError(loc, e);
                    }
                }));
        deleteButton.setThemeName("error tertiary");

        HorizontalLayout actions = new HorizontalLayout(editButton, cloneButton, deleteButton);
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
            locals = {@APILocals(name = "protocols", type = List.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void refreshGrid() {
        if (grid == null) {
            return;
        }
        try {
            List<Protocol> protocols = protocolService.findAllForUser();
            protocols.sort(Comparator.comparing(Protocol::getName));
            grid.setItems(protocols);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "protocol", type = Protocol.class)})
    private void cloneProtocol(Protocol protocol) {
        CloneNameDialog.show(loc, loc.getValue(M_L.LABEL_CLONE_PROTOCOL), protocol.getName(), name -> {
            try {
                protocolService.cloneProtocol(protocol, name);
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
        return WorkspaceLLMSupport.describeTable("protocols", grid, addProtocolButton);
    }

    @PublicAPI(from = "1.3.0",
            returns = @APIReturn(type = Map.class))
    @Override
    public Map<String, LLMInteraction> getInteraction() {
        return LLMInteract.dialogButtons(addProtocolButton);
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
}
