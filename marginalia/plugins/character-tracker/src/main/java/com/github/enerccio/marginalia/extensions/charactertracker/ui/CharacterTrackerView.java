package com.github.enerccio.marginalia.extensions.charactertracker.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterBook;
import com.github.enerccio.marginalia.extensions.charactertracker.model.RelationLogEntry;
import com.github.enerccio.marginalia.extensions.charactertracker.model.StoryCharacter;
import com.github.enerccio.marginalia.extensions.charactertracker.service.CharacterTrackerService;
import com.github.enerccio.marginalia.extensions.charactertracker.service.RelationExtractionService;
import com.github.enerccio.marginalia.extensions.charactertracker.service.RelationExtractionService.Proposal;
import com.github.enerccio.marginalia.extensions.charactertracker.service.RelationProcessService;
import com.github.enerccio.marginalia.extensions.storytracker.run.TrackerRun;
import com.github.enerccio.marginalia.extensions.storytracker.run.TrackerRuns;
import com.github.enerccio.marginalia.extensions.storytracker.ui.ProcessingPanel;
import com.github.enerccio.marginalia.extensions.storytracker.ui.RunSettingsForm;
import com.github.enerccio.marginalia.extensions.storytracker.ui.StoryTrackerStyles;
import com.github.enerccio.marginalia.extensions.storytracker.ui.UiAccess;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.dialogs.ConfirmDialog;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.DetachEvent;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.contextmenu.MenuItem;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.menubar.MenuBar;
import com.vaadin.flow.component.menubar.MenuBarVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.Scroller;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.popover.Popover;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.charactertracker.CharacterTrackerLocalization.*;

/**
 * The Characters tab of the story sidebar: the characters of the book ordered by name, each on its own color, with the
 * dialogs to edit them, the relationship map and where the reading of the relationships from the story stands. The tab shows
 * a copy of the stored characters; every change goes through {@link #edit}, which changes and stores what is stored now.
 */
@Configurable(preConstruction = true)
public class CharacterTrackerView extends VerticalLayout implements BookEditor {

    @Autowired
    private Localization loc;

    private final CharacterTrackerService service;
    private final Manuscript manuscript;
    private final RelationExtractionService extraction;
    private final RelationTracker tracker;
    private final ProcessingPanel<CharacterBook, Proposal, RelationLogEntry> processing;
    private CharacterBook book;
    /** The open dialogs that show the characters; told after the view read them again. */
    private final List<Runnable> listeners = new ArrayList<>();
    /** Removes the listener that reads the characters again when a command changes them, set while the view is attached. */
    private Runnable changeRegistration;
    /**
     * Uuids of the characters whose icon and note are shown; kept here because the grid forgets it when it is reloaded.
     */
    private final Set<String> expanded = new HashSet<>();

    private final Grid<StoryCharacter> grid = new Grid<>();

    public CharacterTrackerView(Manuscript manuscript, CharacterTrackerService service, RelationProcessService processService,
                                RelationExtractionService extraction, TrackerRuns<Proposal> runs) {
        this.manuscript = manuscript;
        this.service = service;
        this.extraction = extraction;
        this.book = loadBook();
        this.tracker = new RelationTracker(manuscript, service, extraction, this);
        this.processing = new ProcessingPanel<>(manuscript, processService, runs, tracker);

        setSizeFull();
        // the grid goes to the edges of the tab, the buttons above it keep their padding
        setPadding(false);
        buildUI();
        show();
    }

    /** Whether the view shows the characters of the book. */
    public boolean isFor(Manuscript other) {
        return manuscript.getUuid().equals(other.getUuid());
    }

    /** Shows a run over the relationships (its entry in the panel of the runs was clicked). */
    public void showRun(TrackerRun<Proposal> run) {
        processing.showRun(run);
    }

    @Override
    protected void onAttach(AttachEvent attachEvent) {
        super.onAttach(attachEvent);
        if (!attachEvent.isInitialAttach()) {
            // a detached view hears of no change (a minimized tab, a dock that was arranged anew): what was stored meanwhile, by a
            // command of the plot wizard or of an agent, is read again
            reload();
        }
        // a run or a command (the command bar, an agent) stores the characters behind the back of the view
        changeRegistration = service.onChange(manuscript, UiAccess.coalesced(this, this::reload));
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        if (changeRegistration != null) {
            changeRegistration.run();
            changeRegistration = null;
        }
        super.onDetach(detachEvent);
    }

    @Override
    public CharacterBook book() {
        return book;
    }

    @Override
    public boolean edit(Consumer<CharacterBook> change) {
        boolean stored = true;
        try {
            service.edit(manuscript, now -> {
                change.accept(now);
                return null;
            });
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            stored = false;
        }
        reload();
        return stored;
    }

    @Override
    public Integer positionOf(String partUuid) {
        return processing.positionOf(partUuid);
    }

    @Override
    public Runnable onChange(Runnable listener) {
        listeners.add(listener);
        return () -> listeners.remove(listener);
    }

    /** Reads the characters again and shows them, here and in the open dialogs. */
    private void reload() {
        book = loadBook();
        show();
        List.copyOf(listeners).forEach(Runnable::run);
    }

    private void show() {
        refreshGrid();
        // there is nothing to follow without two characters
        processing.setVisible(book.sortedCharacters().size() > 1);
        processing.refresh();
    }

    private CharacterBook loadBook() {
        try {
            // the story view keeps the book it was opened with, the characters may have been saved since
            return service.load(manuscript);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            return service.read(manuscript);
        }
    }

    private void buildUI() {
        Button add = new Button(T.localized(ADD), Solid.PLUS.create(), _ -> openDialog(null));
        add.addThemeVariants(ButtonVariant.LUMO_PRIMARY, ButtonVariant.LUMO_SMALL);
        add.setTooltipText(T.localized(ADD_NEW_CHARACTER));
        Button map = new Button(Solid.SITEMAP.create(), _ -> new RelationshipMapDialog(this, processing::processNow).open());
        map.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ICON);
        map.setTooltipText(T.localized(RELATIONSHIP_MAP));
        map.getElement().setAttribute("aria-label", T.localized(RELATIONSHIP_MAP));
        Button prompt = createPromptButton();

        MenuBar tools = new MenuBar();
        tools.addThemeVariants(MenuBarVariant.LUMO_TERTIARY);
        MenuItem toolsItem = tools.addItem(Solid.WAND_MAGIC_SPARKLES.create());
        toolsItem.getElement().setAttribute("aria-label", T.localized(MORE_ACTIONS));
        toolsItem.getSubMenu().addItem(T.localized(IMPORT_LORE_ENTRIES_AS_CHARACTERS), _ -> openImportDialog());
        toolsItem.getSubMenu().addItem(T.localized(IMPORT_CHARACTERS_FROM_LORE_WITH_AI), _ -> openLoreImportDialog());

        HorizontalLayout buttons = new HorizontalLayout(add, tools, map, prompt, createSettingsButton());
        buttons.setAlignItems(Alignment.CENTER);
        buttons.setPadding(true);
        buttons.setSpacing(false);

        grid.addThemeVariants(GridVariant.LUMO_NO_BORDER, GridVariant.LUMO_NO_ROW_BORDERS);
        grid.setDetailsVisibleOnClick(false);
        grid.addComponentColumn(this::createCard);
        grid.setItemDetailsRenderer(new ComponentRenderer<>(this::createDetails));
        grid.setWidthFull();
        // the panel of the relationships can be longer than the tab: it and the list scroll together
        grid.setAllRowsVisible(true);

        Scroller scroller = new Scroller(new Div(processing, grid), Scroller.ScrollDirection.VERTICAL);
        scroller.setSizeFull();
        add(buttons, scroller);
        setFlexGrow(1, scroller);
    }

    /**
     * The button that opens the popover with the switch that puts the characters into the prompt and where they go,
     * like the Author's Note. It is green while the characters are in the prompt.
     */
    private Button createPromptButton() {
        Button button = new Button(Solid.COMMENT_DOTS.create());
        button.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ICON);
        button.getElement().setAttribute("aria-label", T.localized(CHARACTERS_IN_THE_PROMPT));
        button.setTooltipText(T.localized(CHARACTERS_IN_THE_PROMPT));
        showPromptState(button);

        Popover popover = new Popover();
        popover.setTarget(button);
        popover.setModal(false);
        popover.add(createPromptControls(button));
        return button;
    }

    /** The button that opens the settings of the reading of the relationships from the story. */
    private Button createSettingsButton() {
        Button button = new Button(Solid.GEAR.create());
        button.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ICON);
        button.setAriaLabel(T.localized(SETTINGS));
        button.setTooltipText(T.localized(SETTINGS));

        Popover popover = new Popover();
        popover.setTarget(button);
        popover.setModal(false);
        popover.addOpenedChangeListener(e -> {
            // the settings as they are stored now, each time it opens
            popover.removeAll();
            if (e.isOpened()) {
                RunSettingsForm form = new RunSettingsForm(book.getSettings(), extraction.models(), tracker);
                form.addClassName(StoryTrackerStyles.SETTINGS);
                popover.add(form);
            }
        });
        return button;
    }

    private void showPromptState(Button button) {
        if (book.isPromptEnabled()) {
            button.addThemeVariants(ButtonVariant.LUMO_SUCCESS);
        } else {
            button.removeThemeVariants(ButtonVariant.LUMO_SUCCESS);
        }
    }

    private VerticalLayout createPromptControls(Button button) {
        Checkbox enabled = new Checkbox(T.localized(IN_PROMPT), book.isPromptEnabled());
        enabled.setTooltipText(T.localized(INSERT_THE_CHARACTERS_AND_THEIR));
        enabled.addValueChangeListener(e -> {
            edit(b -> b.setPromptEnabled(e.getValue()));
            showPromptState(button);
        });

        IntegerField depth = new IntegerField();
        depth.setPrefixComponent(new Span(T.localized(DEPTH)));
        depth.setTooltipText(T.localized(MESSAGES_AFTER_THE_CHARACTERS));
        depth.setMin(0);
        depth.setStepButtonsVisible(true);
        depth.setValue(book.getPromptDepth());
        depth.setWidth("11em");
        depth.addValueChangeListener(e -> {
            if (e.getValue() != null && e.getValue() >= 0) {
                edit(b -> b.setPromptDepth(e.getValue()));
            }
        });

        Select<LLMRole> role = new Select<>();
        role.setTooltipText(T.localized(ROLE_OF_THE_MESSAGE));
        // text the model reads, not the result of a function call
        role.setItems(LLMRole.SYSTEM, LLMRole.ASSISTANT, LLMRole.USER);
        role.setItemLabelGenerator(r -> T.localized(switch (r) {
            case SYSTEM -> SYSTEM;
            case ASSISTANT -> ASSISTANT;
            default -> USER;
        }));
        role.setValue(book.getPromptRole());
        role.setWidth("11em");
        role.addValueChangeListener(e -> {
            if (e.getValue() != null) {
                edit(b -> b.setPromptRole(e.getValue()));
            }
        });

        VerticalLayout controls = new VerticalLayout(enabled, depth, role);
        controls.setPadding(false);
        controls.setSpacing(true);
        return controls;
    }

    private void refreshGrid() {
        grid.setItems(book.sortedCharacters());
        for (StoryCharacter character : book.sortedCharacters()) {
            if (expanded.contains(character.getUuid())) {
                grid.setDetailsVisible(character, true);
            }
        }
    }

    private void openDialog(StoryCharacter character) {
        new CharacterDialog(this, character).open();
    }

    private void openImportDialog() {
        try {
            new ImportLoreDialog(service.collectLoreEntries(manuscript), this::importCharacters).open();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /**
     * The import with a model.
     */
    private void openLoreImportDialog() {
        try {
            new LoreImportDialog(service, manuscript, service.collectLoreTexts(manuscript), this).open();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /**
     * Creates a character with the name of each lore entry.
     */
    private void importCharacters(List<String> names) {
        boolean stored = edit(b -> {
            for (String name : names) {
                StoryCharacter character = new StoryCharacter();
                character.setName(name.trim());
                b.put(character);
            }
        });
        if (stored) {
            Notification.success(T.localized(IMPORTED_CHARACTERS).formatted(names.size()));
        }
    }

    private Component createCard(StoryCharacter character) {
        Div name = new Div(new Span(character.getName()));
        name.addClassName(CharacterTrackerStyles.NAME);
        Div body = new Div(name);
        body.addClassName(CharacterTrackerStyles.CARD_BODY);
        if (StringUtils.isNotBlank(character.getTagline())) {
            Div tagline = new Div(new Span(character.getTagline()));
            tagline.addClassName(CharacterTrackerStyles.TAGLINE);
            body.add(tagline);
        }

        Button toggle = new Button();
        toggle.setIcon(toggleIcon(character));
        toggle.addClickListener(_ -> {
            boolean show = !grid.isDetailsVisible(character);
            grid.setDetailsVisible(character, show);
            if (show) {
                expanded.add(character.getUuid());
            } else {
                expanded.remove(character.getUuid());
            }
            toggle.setIcon(toggleIcon(character));
        });
        toggle.setAriaLabel(T.localized(SHOW_ICON_AND_NOTE));
        Button edit = new Button(Solid.PEN.create(), _ -> openDialog(character));
        edit.setAriaLabel(T.localized(EDIT_CHARACTER));
        Button delete = new Button(Solid.TRASH.create(), _ -> confirmDelete(character));
        delete.setAriaLabel(T.localized(DELETE_CHARACTER));
        for (Button button : new Button[]{toggle, edit, delete}) {
            button.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ICON, ButtonVariant.LUMO_SMALL);
        }
        Div actions = new Div(toggle, edit, delete);
        actions.addClassName(CharacterTrackerStyles.CARD_ACTIONS);

        Div card = new Div(body, actions);
        card.addClassName(CharacterTrackerStyles.CARD);
        applyColors(card, character);
        return card;
    }

    private Component toggleIcon(StoryCharacter character) {
        return (expanded.contains(character.getUuid()) ? Solid.CHEVRON_UP : Solid.CHEVRON_DOWN).create();
    }

    /**
     * Icon and note of the expanded character, on its color.
     */
    private Component createDetails(StoryCharacter character) {
        Div details = new Div();
        details.addClassNames(CharacterTrackerStyles.CARD, CharacterTrackerStyles.DETAILS);
        applyColors(details, character);

        String source = CharacterTrackerService.iconSource(character.getIcon());
        if (source != null) {
            Image icon = new Image(source, character.getName());
            icon.addClassName(CharacterTrackerStyles.ICON);
            details.add(icon);
        }
        if (StringUtils.isNotBlank(character.getNote())) {
            Div note = new Div(new Span(character.getNote()));
            note.addClassName(CharacterTrackerStyles.NOTE);
            details.add(note);
        }
        if (source == null && StringUtils.isBlank(character.getNote())) {
            details.add(new Span(T.localized(NO_ICON_OR_NOTE)));
        }
        return details;
    }

    /**
     * The color is different for every character, so it can't be a class: the rules of the plugin's CSS use the
     * custom properties set here.
     */
    private static void applyColors(Component component, StoryCharacter character) {
        String color = CharacterTrackerService.safeColor(character.getColor());
        component.getElement().getStyle().set(CharacterTrackerStyles.VAR_COLOR, color);
        component.getElement().getStyle().set(CharacterTrackerStyles.VAR_TEXT, CharacterTrackerService.textColor(color));
    }

    private void confirmDelete(StoryCharacter character) {
        ConfirmDialog.show(T.localized(DELETE_THE_CHARACTER_AND_ALL).formatted(character.getName()), () -> {
            expanded.remove(character.getUuid());
            edit(b -> b.delete(character));
        });
    }
}
