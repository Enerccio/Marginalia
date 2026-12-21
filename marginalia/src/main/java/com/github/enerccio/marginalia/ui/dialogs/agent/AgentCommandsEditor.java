package com.github.enerccio.marginalia.ui.dialogs.agent;

import com.github.enerccio.marginalia.domain.collections.DestructiveCommandMode;
import com.github.enerccio.llm.commons.domain.service.CommandBundleService;
import com.github.enerccio.llm.commons.domain.service.CommandService;
import com.github.enerccio.llm.commons.domain.service.TokenizerService;
import com.github.enerccio.marginalia.domain.service.agent.CommandFunctions;
import com.github.enerccio.marginalia.domain.service.agent.AgentCommandBundles;
import com.github.enerccio.llm.commons.domain.service.command.CommandDefinition;
import com.github.enerccio.llm.commons.domain.service.command.CommandLinks;
import com.github.enerccio.llm.commons.domain.service.function.FunctionDefinition;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.grid.ColumnTextAlign;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.provider.ListDataProvider;
import com.vaadin.flow.data.value.ValueChangeMode;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.function.Predicate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * The commands an agent may call: a table with a check box per command and a selection that sets them all at once
 * (all, none, all that don't remove data, and the roles auditor, lore keeper, editor and drafter). A command the agent is allowed that is not registered now (the extension
 * that brought it is not loaded) is not shown but stays allowed when the selection is saved.
 */
@Configurable(preConstruction = true)
@Extendable
public class AgentCommandsEditor extends VerticalLayout {

    /**
     * A command as the table shows it.
     */
    record Row(String name, String humanName, String effect, String batch, String description, boolean destructive, boolean readOnly, long tokens) {
    }

    @Autowired
    private Localization loc;

    @Autowired
    private CommandService commandService;

    @Autowired
    private CommandBundleService commandBundleService;

    @Autowired
    private TokenizerService tokenizerService;

    private final ComboBox<AgentCommandPreset> presetCombo;
    private final TextField searchField;
    private final Grid<Row> grid;
    private final ListDataProvider<Row> dataProvider = new ListDataProvider<>(new ArrayList<>());
    private final List<Row> rows = new ArrayList<>();
    private final Set<String> selected = new LinkedHashSet<>();
    // allowed names that no command has now
    private final Set<String> unknown = new LinkedHashSet<>();
    private final List<Runnable> listeners = new ArrayList<>();
    private boolean loading;
    // the editor of a lorebook agent lists only the commands of the lorebooks
    private final boolean lorebooks;

    public AgentCommandsEditor() {
        this(UIUtils.isPhone());
    }

    /**
     * @param phone whether to make the table of a phone: a command is a card (the box with its name, what it does, its
     *              batch policy and size, its description) in place of a row of six columns
     */
    public AgentCommandsEditor(boolean phone) {
        this(phone, false);
    }

    /**
     * @param phone     whether to make the table of a phone, see {@link #AgentCommandsEditor(boolean)}
     * @param lorebooks whether the commands are those of a lorebook agent: only the commands it may call are listed
     */
    public AgentCommandsEditor(boolean phone, boolean lorebooks) {
        this.lorebooks = lorebooks;
        presetCombo = new ComboBox<>(loc.getValue(M_L.LABEL_COMMAND_SELECTION));
        presetCombo.setItems(AgentCommandPreset.values());
        presetCombo.setItemLabelGenerator(preset -> loc.getValue(preset.getLabel()));
        presetCombo.setPlaceholder(loc.getValue(M_L.LABEL_COMMAND_SELECTION_CUSTOM));
        presetCombo.setClearButtonVisible(false);
        presetCombo.setHelperText(loc.getValue(M_L.HELP_COMMAND_PRESETS));
        presetCombo.addValueChangeListener(event -> {
            if (!loading && event.isFromClient() && event.getValue() != null) {
                select(event.getValue());
            }
        });

        searchField = new TextField(loc.getValue(M_L.LABEL_SEARCH_COMMANDS));
        searchField.setClearButtonVisible(true);
        searchField.setPrefixComponent(com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid.MAGNIFYING_GLASS.create());
        searchField.setHelperText(loc.getValue(M_L.HELP_COMMAND_SEARCH));
        searchField.setValueChangeMode(ValueChangeMode.LAZY);
        searchField.addValueChangeListener(event -> dataProvider.setFilter(row -> matches(row, event.getValue())));

        grid = new Grid<>(Row.class, false);
        grid.setDataProvider(dataProvider);
        grid.addThemeVariants(GridVariant.LUMO_COMPACT, GridVariant.LUMO_ROW_STRIPES);
        if (phone) {
            grid.setHeight("420px");
            grid.addThemeVariants(GridVariant.LUMO_NO_BORDER);
            grid.addComponentColumn(this::card).setHeader(loc.getValue(M_L.LABEL_COMMAND));
        } else {
            grid.setHeight("280px");
            grid.addComponentColumn(row -> checkbox(row, null)).setHeader(loc.getValue(M_L.LABEL_ENABLED)).setFlexGrow(0)
                    .setWidth("100px").setResizable(true);
            grid.addColumn(Row::humanName).setHeader(loc.getValue(M_L.LABEL_COMMAND)).setFlexGrow(2).setResizable(true);
            grid.addColumn(Row::effect).setHeader(loc.getValue(M_L.LABEL_COMMAND_EFFECT)).setFlexGrow(1).setResizable(true);
            grid.addColumn(Row::batch).setHeader(loc.getValue(M_L.LABEL_COMMAND_BATCH_POLICY)).setFlexGrow(0).setWidth("110px")
                    .setResizable(true).setTooltipGenerator(row -> loc.getValue(M_L.HELP_COMMAND_BATCH_POLICY));
            grid.addColumn(Row::tokens).setHeader(loc.getValue(M_L.LABEL_TOKENS)).setTextAlign(ColumnTextAlign.END).setFlexGrow(0)
                    .setWidth("100px").setResizable(true).setTooltipGenerator(row -> loc.getValue(M_L.HELP_AGENT_COMMAND_TOKENS));
            grid.addColumn(Row::description).setHeader(loc.getValue(L.LABEL_DESCRIPTION)).setFlexGrow(4).setResizable(true);
        }

        setPadding(false);
        setSpacing(false);
        HorizontalLayout controls = new HorizontalLayout(presetCombo, searchField);
        controls.setWidthFull();
        controls.setPadding(false);
        controls.setWrap(true);
        controls.setFlexGrow(1, presetCombo, searchField);
        add(controls, grid);
        loadCommands();
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = Checkbox.class),
            parameters = {@APIParameter(name = "row", type = AgentCommandsEditor.Row.class),
                    @APIParameter(name = "label", type = String.class)},
            locals = {@APILocals(name = "checkbox", type = Checkbox.class)})
    private Checkbox checkbox(Row row, String label) {
        Checkbox checkbox = label == null ? new Checkbox(selected.contains(row.name())) : new Checkbox(label, selected.contains(row.name()));
        checkbox.addValueChangeListener(event -> {
            if (toggle(row.name(), event.getValue())) {
                grid.getDataProvider().refreshAll();
            }
            presetCombo.setValue(currentPreset());
            changed();
        });
        return checkbox;
    }

    /**
     * Ticks or clears the command with the commands that go with it: ticking adds the commands linked to it, clearing
     * clears those that are linked to it.
     *
     * @return whether another command than this one changed
     */
    @PublicAPI(from = "1.5.0",
            returns = @APIReturn(type = boolean.class),
            parameters = {@APIParameter(name = "commandName", type = String.class),
                    @APIParameter(name = "value", type = boolean.class)},
            locals = {@APILocals(name = "others", type = Set.class)})
    private boolean toggle(String commandName, boolean value) {
        Set<String> others = new LinkedHashSet<>(value ? CommandLinks.close(commandService.getCommands(), List.of(commandName))
                : CommandLinks.dependents(commandService.getCommands(), commandName));
        others.remove(commandName);
        if (value) {
            selected.add(commandName);
            others.retainAll(rows.stream().map(Row::name).collect(Collectors.toSet()));
            return selected.addAll(others);
        }
        selected.remove(commandName);
        return selected.removeAll(others);
    }

    // package visible for the tests
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = Component.class),
            parameters = {@APIParameter(name = "row", type = AgentCommandsEditor.Row.class)},
            locals = {@APILocals(name = "card", type = VerticalLayout.class),
                    @APILocals(name = "line", type = HorizontalLayout.class)})
    Component card(Row row) {
        VerticalLayout card = AgentCard.of(row.humanName(), "", List.of(
                row.effect() + "   " + loc.getValue(M_L.LABEL_COMMAND_BATCH_POLICY) + ": " + row.batch() + "   "
                        + loc.getValue(M_L.LABEL_TOKENS) + ": " + row.tokens(), row.description()), null);
        HorizontalLayout line = new HorizontalLayout(checkbox(row, null), card);
        line.setWidthFull();
        line.setPadding(false);
        line.setSpacing(true);
        line.expand(card);
        return line;
    }

    /** The commands of the bundle of the agent (Admin → Agent commands); none when the bundles can't be read. */
    @PublicAPI(from = "1.12.1",
            returns = @APIReturn(type = Predicate.class),
            locals = {@APILocals(name = "e", type = Exception.class)})
    private Predicate<CommandDefinition> bundleMembers() {
        try {
            return commandBundleService.members(AgentCommandBundles.of(lorebooks));
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            return _ -> false;
        }
    }

    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "byName", type = Map.class),
                    @APILocals(name = "single", type = Set.class),
                    @APILocals(name = "inBundle", type = Predicate.class),
                    @APILocals(name = "definition", type = CommandDefinition.class),
                    @APILocals(name = "description", type = String.class)})
    private void loadCommands() {
        Map<String, CommandDefinition> byName = new LinkedHashMap<>();
        // a command is alone in its answer when any of its overloads says so, as the runner takes it
        Set<String> single = new LinkedHashSet<>();
        Predicate<CommandDefinition> inBundle = bundleMembers();
        for (CommandDefinition definition : commandService.getCommands()) {
            if (definition.availableForAgent() && inBundle.test(definition)) {
                byName.putIfAbsent(definition.commandName(), definition);
                if (definition.batch() == BatchPolicy.SINGLE) {
                    single.add(definition.commandName());
                }
            }
        }
        rows.clear();
        for (CommandDefinition definition : byName.values()) {
            boolean destructive = definition.dataSeverity().isDestructive();
            String description = definition.llmDescription().isEmpty()
                    ? definition.description().get(loc) : definition.llmDescription().get(loc);
            rows.add(new Row(definition.commandName(), definition.humanName().get(loc),
                    loc.getValue(definition.dataSeverity().getLabel()),
                    loc.getValue((single.contains(definition.commandName()) ? BatchPolicy.SINGLE : BatchPolicy.BATCHABLE).getLabel()),
                    description == null ? "" : description, destructive,
                    definition.readOnly(), tokensOf(definition.commandName())));
        }
        rows.sort(Comparator.comparing(Row::humanName, loc.createLocaleComparator()));
        dataProvider.getItems().clear();
        dataProvider.getItems().addAll(rows);
        dataProvider.refreshAll();
    }

    /**
     * Whether the command has every word of the filter (in any order, ignoring the case) in its name, human name or
     * description; every command for a blank filter.
     */
    static boolean matches(Row row, String filter) {
        if (filter == null || filter.isBlank()) {
            return true;
        }
        String text = (row.name() + " " + row.humanName() + " " + row.description()).toLowerCase(Locale.ROOT);
        return Arrays.stream(filter.strip().toLowerCase(Locale.ROOT).split("\\s+")).allMatch(text::contains);
    }

    /**
     * What the definition of the command adds to every request of the agent, in tokens: its name, description and parameters as the
     * model reads them (the same estimate the runner makes).
     */
    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = long.class),
            parameters = {@APIParameter(name = "commandName", type = String.class)},
            locals = {@APILocals(name = "function", type = FunctionDefinition.class),
                    @APILocals(name = "e", type = Exception.class)})
    private long tokensOf(String commandName) {
        try {
            long tokens = 0;
            for (FunctionDefinition function : CommandFunctions.create(commandService, List.of(commandName), DestructiveCommandMode.AUTO,
                    l -> loc.getValue(l), null).getDefinitions()) {
                if (!function.getName().equals(CommandFunctions.functionName(commandName))) {
                    // the commands linked to it come along, but they have a row (and tokens) of their own
                    continue;
                }
                tokens += tokenizerService.countTokensApprox(function.getName() + " " + StringUtils.defaultString(function.getDescription())
                        + " " + function.getParametersSchema());
            }
            return tokens;
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * What the definitions of the ticked commands add to every request of the agent, in tokens (estimated).
     */
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = long.class))
    public long getSelectedTokens() {
        return rows.stream().filter(row -> selected.contains(row.name())).mapToLong(Row::tokens).sum();
    }

    /**
     * Allows exactly these commands (the names), the table shows the ones that exist.
     */
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "names", type = Collection.class)},
            locals = {@APILocals(name = "known", type = Set.class),
                    @APILocals(name = "name", type = String.class)})
    public void setAllowed(Collection<String> names) {
        loading = true;
        try {
            Set<String> known = rows.stream().map(Row::name).collect(Collectors.toSet());
            selected.clear();
            unknown.clear();
            // the linked commands go with a command, also for an agent that was saved before they were linked
            for (String name : CommandLinks.close(commandService.getCommands(), names)) {
                (known.contains(name) ? selected : unknown).add(name);
            }
            presetCombo.setValue(currentPreset());
            grid.getDataProvider().refreshAll();
        } finally {
            loading = false;
        }
    }

    /**
     * The allowed commands: the ticked ones in the order of the table, then the allowed ones that don't exist now.
     */
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = List.class),
            locals = {@APILocals(name = "allowed", type = List.class)})
    public List<String> getAllowed() {
        List<String> allowed = new ArrayList<>();
        rows.stream().map(Row::name).filter(selected::contains).forEach(allowed::add);
        allowed.addAll(unknown);
        return allowed;
    }

    /**
     * Ticks the commands of the preset and clears the others.
     */
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "preset", type = AgentCommandPreset.class)},
            locals = {@APILocals(name = "row", type = AgentCommandsEditor.Row.class)})
    public void select(AgentCommandPreset preset) {
        selected.clear();
        for (Row row : rows) {
            if (preset.includes(row)) {
                selected.add(row.name());
            }
        }
        selected.addAll(CommandLinks.close(commandService.getCommands(), selected).stream()
                .filter(name -> rows.stream().anyMatch(row -> row.name().equals(name))).toList());
        loading = true;
        try {
            presetCombo.setValue(currentPreset());
        } finally {
            loading = false;
        }
        grid.getDataProvider().refreshAll();
        changed();
    }

    /**
     * The preset that the ticked commands are exactly, null for any other selection.
     */
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = AgentCommandPreset.class))
    public AgentCommandPreset getPreset() {
        return currentPreset();
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = boolean.class),
            parameters = {@APIParameter(name = "commandName", type = String.class)})
    public boolean isSelected(String commandName) {
        return selected.contains(commandName);
    }

    /**
     * Ticks or clears one command, as the check box in its row does.
     */
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "commandName", type = String.class),
                    @APIParameter(name = "value", type = boolean.class)})
    public void setSelected(String commandName, boolean value) {
        if (rows.stream().noneMatch(row -> row.name().equals(commandName))) {
            throw new IllegalArgumentException("No such command: " + commandName);
        }
        toggle(commandName, value);
        presetCombo.setValue(currentPreset());
        grid.getDataProvider().refreshAll();
        changed();
    }

    /**
     * Names of the commands in the table.
     */
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = List.class))
    public List<String> getCommandNames() {
        return rows.stream().map(Row::name).toList();
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "listener", type = Runnable.class)})
    public void onChange(Runnable listener) {
        listeners.add(listener);
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = AgentCommandPreset.class),
            locals = {@APILocals(name = "preset", type = AgentCommandPreset.class),
                    @APILocals(name = "names", type = Set.class)})
    private AgentCommandPreset currentPreset() {
        if (rows.isEmpty()) {
            return null;
        }
        for (AgentCommandPreset preset : AgentCommandPreset.values()) {
            Set<String> names = rows.stream().filter(preset::includes).map(Row::name).collect(Collectors.toSet());
            if (selected.equals(names)) {
                return preset;
            }
        }
        return null;
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class))
    private void changed() {
        if (!loading) {
            listeners.forEach(Runnable::run);
        }
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = ComboBox.class))
    ComboBox<AgentCommandPreset> getPresetCombo() {
        return presetCombo;
    }

    @PublicAPI(from = "1.5.0",
            returns = @APIReturn(type = TextField.class))
    TextField getSearchField() {
        return searchField;
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = Grid.class))
    Grid<Row> getGrid() {
        return grid;
    }
}
