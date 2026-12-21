package com.github.enerccio.marginalia.ui.workspace.parts.admin;

import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.domain.service.CommandBundleService;
import com.github.enerccio.llm.commons.domain.service.CommandService;
import com.github.enerccio.llm.commons.domain.service.command.CommandBundle;
import com.github.enerccio.llm.commons.domain.service.command.CommandDefinition;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.llm.commons.ui.LLMInteract;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.marginalia.loc.MarginaliaLocalization;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Administrator's mapping of the commands to the command bundles of the agents ({@link CommandBundleService}): a tab per
 * bundle, every command that agents can call with a check box. A check box that differs from the bundle's default is
 * stored as the administrator's choice (kept when the extension of the command is installed again); setting it back, or
 * the reset button, removes the choice.
 */
@Configurable
public class CommandBundlesPanel implements LLMInteract {

    @Autowired
    private MarginaliaLocalization loc;

    @Autowired
    private CommandService commandService;

    @Autowired
    private CommandBundleService commandBundleService;

    /**
     * A command in the open bundle: whether it is in by default, the administrator's choice (null: none), and the commands it
     * is linked to (an agent gets a command only with them, so they are checked and unchecked together).
     */
    record Row(String name, String humanName, boolean byDefault, Boolean choice, List<String> linked) {
        boolean offered() {
            return choice != null ? choice : byDefault;
        }
    }

    private final Map<Tab, CommandBundle> tabBundles = new LinkedHashMap<>();
    private CommandBundle bundle;
    private Span bundleDescription;
    private TextField search;
    private Grid<Row> grid;
    private List<Row> rows = List.of();

    /** Builds the component of the panel. */
    public Component create() {
        VerticalLayout layout = new VerticalLayout();
        layout.setSizeFull();

        Span description = new Span(loc.getValue(M_L.HELP_AGENT_COMMAND_BUNDLES));
        description.addClassName(CssStyles.TEXT_SECONDARY);

        Tabs tabs = new Tabs();
        for (CommandBundle each : commandBundleService.getBundles()) {
            Tab tab = new Tab(loc.getValue(each.name()));
            tabBundles.put(tab, each);
            tabs.add(tab);
        }
        tabs.addSelectedChangeListener(event -> {
            bundle = tabBundles.get(event.getSelectedTab());
            load();
        });

        bundleDescription = new Span();
        bundleDescription.addClassName(CssStyles.TEXT_SECONDARY);

        search = new TextField();
        search.setPlaceholder(loc.getValue(M_L.LABEL_SEARCH));
        search.setAriaLabel(loc.getValue(M_L.LABEL_SEARCH));
        search.setPrefixComponent(VaadinIcon.SEARCH.create());
        search.setClearButtonVisible(true);
        search.setValueChangeMode(ValueChangeMode.LAZY);
        search.addValueChangeListener(_ -> show());

        grid = new Grid<>();
        grid.setSizeFull();
        grid.addThemeVariants(GridVariant.LUMO_COMPACT, GridVariant.LUMO_ROW_STRIPES);
        grid.addComponentColumn(this::offeredBox).setHeader(loc.getValue(M_L.LABEL_OFFERED)).setAutoWidth(true).setFlexGrow(0);
        grid.addColumn(Row::humanName).setHeader(loc.getValue(M_L.LABEL_COMMAND)).setFlexGrow(2).setResizable(true);
        grid.addColumn(Row::name).setFlexGrow(1).setResizable(true);
        // a fixed width: sized by the content, the column would be empty while no command has a choice
        grid.addComponentColumn(this::resetButton).setWidth("64px").setFlexGrow(0);

        layout.add(description, tabs, bundleDescription, search, grid);
        layout.setFlexGrow(1, grid);
        bundle = tabBundles.isEmpty() ? null : tabBundles.values().iterator().next();
        load();
        return layout;
    }

    private Component offeredBox(Row row) {
        Checkbox box = new Checkbox(row.offered());
        box.setAriaLabel(row.humanName());
        box.addValueChangeListener(event -> {
            if (event.isFromClient()) {
                // the same as the default is no choice: the command follows the bundle again
                boolean value = Boolean.TRUE.equals(event.getValue());
                choose(row, value);
            }
        });
        return box;
    }

    private Component resetButton(Row row) {
        Button reset = new Button(VaadinIcon.ROTATE_LEFT.create(), _ -> reset(row));
        reset.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ICON);
        reset.setTooltipText(loc.getValue(L.LABEL_RESET_TO_DEFAULT));
        reset.setAriaLabel(loc.getValue(L.LABEL_RESET_TO_DEFAULT));
        reset.setVisible(row.choice() != null);
        return reset;
    }

    /**
     * Puts the command and the commands it is linked to into the bundle or out of it; a value that is the default of a command
     * is no choice (the command follows the bundle again).
     */
    private void choose(Row row, boolean value) {
        try {
            for (String name : withLinked(row)) {
                Row each = rows.stream().filter(other -> other.name().equals(name)).findFirst().orElse(null);
                if (each != null) {
                    commandBundleService.setChoice(bundle.id(), name, value == each.byDefault() ? null : value);
                }
            }
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
        load();
    }

    private void reset(Row row) {
        try {
            for (String name : withLinked(row)) {
                commandBundleService.setChoice(bundle.id(), name, null);
            }
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
        load();
    }

    /** The command and the ones it is linked to, both ways. */
    private List<String> withLinked(Row row) {
        List<String> names = new ArrayList<>();
        names.add(row.name());
        for (Row other : rows) {
            if (!names.contains(other.name()) && (row.linked().contains(other.name()) || other.linked().contains(row.name()))) {
                names.add(other.name());
            }
        }
        return names;
    }

    /** Reads the commands of the open bundle again. */
    private void load() {
        if (bundle == null) {
            rows = List.of();
            show();
            return;
        }
        bundleDescription.setText(bundle.description() == null ? "" : loc.getValue(bundle.description()));
        try {
            Map<String, CommandDefinition> byName = new LinkedHashMap<>();
            for (CommandDefinition definition : commandService.getCommands()) {
                if (definition.availableForAgent()) {
                    byName.putIfAbsent(definition.commandName(), definition);
                }
            }
            List<Row> loaded = new ArrayList<>();
            for (CommandDefinition definition : byName.values()) {
                loaded.add(new Row(definition.commandName(), definition.humanName().get(loc),
                        commandBundleService.isDefault(bundle.id(), definition),
                        commandBundleService.getChoice(bundle.id(), definition.commandName()),
                        definition.linkedCommands() == null ? List.of() : definition.linkedCommands()));
            }
            loaded.sort(Comparator.comparing(Row::humanName, loc.createLocaleComparator()));
            rows = loaded;
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            rows = List.of();
        }
        show();
    }

    private void show() {
        String filter = search.getValue() == null ? "" : search.getValue().trim().toLowerCase(Locale.ROOT);
        grid.setItems(rows.stream()
                .filter(row -> filter.isEmpty() || (row.name() + " " + row.humanName()).toLowerCase(Locale.ROOT).contains(filter))
                .toList());
    }

    @Override
    public String getLLMState() {
        StringBuilder sb = new StringBuilder();
        if (bundle != null) {
            sb.append(loc.getValue(bundle.name())).append(": ");
            sb.append(rows.stream().filter(Row::offered).map(Row::name).toList());
        }
        return sb.toString();
    }
}
