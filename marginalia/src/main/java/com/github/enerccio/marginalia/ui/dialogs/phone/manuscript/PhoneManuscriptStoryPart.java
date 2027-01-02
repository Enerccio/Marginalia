package com.github.enerccio.marginalia.ui.dialogs.phone.manuscript;

import com.github.enerccio.marginalia.domain.model.PlannedScene;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.marginalia.MarginaliaCssStyles;
import com.github.enerccio.marginalia.domain.components.SummaryNode;
import com.github.enerccio.marginalia.domain.components.TurnInput;
import com.github.enerccio.marginalia.domain.model.impl.Annotation;
import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.marginalia.domain.service.impl.generation.GenerationRequest;
import com.github.enerccio.marginalia.domain.styles.PartStyle;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.RestorableState;
import com.github.enerccio.marginalia.ui.components.LorebookPreview;
import com.github.enerccio.marginalia.ui.components.MessageImages;
import com.github.enerccio.llm.commons.domain.service.run.Runs;
import com.github.enerccio.llm.commons.ui.components.RunsOnPage;
import com.github.enerccio.marginalia.ui.dialogs.*;
import com.github.enerccio.llm.commons.ui.dialogs.*;
import com.github.enerccio.marginalia.ui.dialogs.bookimport.AfterImportDialog;
import com.github.enerccio.marginalia.ui.dialogs.bookimport.BookImportDialog;
import com.github.enerccio.marginalia.ui.dialogs.manuscript.*;
import com.github.enerccio.marginalia.ui.dialogs.phone.PhoneManuscriptDialog;
import com.github.enerccio.marginalia.ui.dialogs.phone.PhoneManuscriptDialogPart;
import com.github.enerccio.marginalia.ui.dialogs.phone.PhoneStatisticsDialog;
import com.github.enerccio.marginalia.ui.dialogs.phone.PhoneSummariesDialog;
import com.github.enerccio.marginalia.ui.dialogs.search.ManuscriptSearchReplaceDialog;
import com.github.enerccio.marginalia.ui.dialogs.story.*;
import com.github.enerccio.llm.commons.ui.menu.BuiltMenu;
import com.github.enerccio.marginalia.ui.menu.MenuKind;
import com.github.enerccio.marginalia.ui.menu.StoryMenuItem;
import com.github.enerccio.marginalia.ui.menu.StoryMenuRegistry;
import com.github.enerccio.marginalia.ui.styles.PartStyleApplier;
import com.github.enerccio.llm.commons.ui.widgets.LazyContextMenu;
import com.github.enerccio.llm.commons.ui.widgets.MassDeleteBox;
import com.github.enerccio.llm.commons.ui.widgets.ScrollPanel;
import com.github.enerccio.llm.commons.ui.widgets.TabDock;
import com.github.enerccio.llm.commons.utils.TextMarkup;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.google.gson.JsonObject;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.contextmenu.ContextMenu;
import com.vaadin.flow.component.contextmenu.MenuItem;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.shared.Registration;
import com.vaadin.flow.component.markdown.Markdown;
import com.vaadin.flow.component.menubar.MenuBar;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.popover.Popover;
import com.vaadin.flow.component.popover.PopoverPosition;
import com.vaadin.flow.component.textfield.TextArea;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.*;
import java.util.function.Consumer;

/**
 * The story tab of the {@link PhoneManuscriptDialog}. One column: the parts of the story fill the screen and the
 * outline is the drawer of an {@link AppLayout}, slid in from the left by the toggle of the navbar. A part is a
 * {@code ChatMessageCard} with nothing but its text and a small header line (menu and information icons), the
 * metadata of the part and the turn details are in the popover of the information icon.
 * <p>
 * It is a separate class and not a subclass of the desktop {@code ManuscriptStoryPart}, so extensions know which of
 * them they decorate. The hooks for extensions are the same as there: {@link #populateMenuBar} and
 * {@link #createCogsMenuItem} fill the menu bar of the navbar, {@link #createStoryOutline} the drawer (its tab sheet {@code leftBar}).
 */
@Configurable
@Extendable
public class PhoneManuscriptStoryPart implements PhoneManuscriptDialogPart, StoryEditor {

    @Autowired
    private Localization loc;

    @Autowired
    private ActivityTracker activityTracker;

    @Autowired
    private ChatMessageService chatMessageService;

    @Autowired
    private MessageRevisionService messageRevisionService;

    @Autowired
    private MessagePromptService messagePromptService;

    @Autowired
    private ManuscriptService manuscriptService;

    @Autowired
    private StoryGenerationService storyGenerationService;

    @Autowired
    private SummaryService summaryService;

    @Autowired
    private StoryMenuRegistry menuRegistry;

    @Autowired
    private PartStyleService partStyleService;

    private final PhoneManuscriptDialog parent;
    private CancellationToken activeGenerationToken;

    @PublicAPI(from = "1.1.0", type = AppLayout.class)
    private AppLayout layout;
    private DrawerToggle drawerToggle;
    private Span navTitle;
    private VerticalLayout centerLayout;
    private ScrollPanel centerContentPanel;
    private HorizontalLayout bottomControlsLayout;
    @PublicAPI(from = "1.10.0", type = TabDock.class)
    private TabDock leftBar;
    private Span sidebarHeader;
    @PublicAPI(from = "1.1.0", type = VerticalLayout.class)
    private VerticalLayout sidebarList;

    private MenuBar menuBar;
    private MenuItem summariesMenuItem;
    private MenuItem cogsMenuItem;
    private BuiltMenu<StoryEditor, StoryCard> toolsMenu;
    private Button actionButton;

    @PublicAPI(from = "1.1.0", type = Popover.class)
    private Popover newTurnPopover;
    @PublicAPI(from = "1.2.0", type = NewTurnForm.class)
    private NewTurnForm newTurnForm;

    @PublicAPI(from = "1.1.0", type = Manuscript.class)
    private Manuscript currentManuscript;
    private StoryActivity activity;
    private boolean isFrozen = false;

    private final StoryCards<ChatMessageCard> cards = new StoryCards<>();
    // not stored: the text a model wrote is highlighted in the cards
    private boolean showGeneratedDiff = false;
    private final StorySupport support = new StorySupport();
    @PublicAPI(from = "1.4.0", type = StoryLazyLoader.class)
    private StoryLazyLoader<ChatMessageCard> lazyLoader;
    private StoryBranchSearch branchSearch;
    private StoryAnnotations annotations;
    private AnnotationsPanel annotationsPanel;
    private PlannerPanel plannerPanel;
    private LorebookPreview lorebookPreview;
    private final StoryBackup backup = new StoryBackup();
    private final StoryMassDelete massDelete;
    private Long scrollToMessageId;

    public PhoneManuscriptStoryPart(PhoneManuscriptDialog parent) {
        this.parent = parent;
        this.massDelete = new StoryMassDelete(parent, this::refreshMassDeleteBoxes, this::reloadStory);
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = Component.class))
    @Override
    public Component create() throws Exception {
        layout = new AppLayout();
        layout.addClassNames(CssStyles.FULL_SIZE, MarginaliaCssStyles.PHONE_STORY_LAYOUT);

        drawerToggle = new DrawerToggle();
        navTitle = new Span();
        navTitle.addClassName(CssStyles.TEXT_SECONDARY);
        menuBar = createMenuBar();
        menuBar.addClassName(CssStyles.MARGIN_LEFT_AUTO);
        layout.addToNavbar(drawerToggle, navTitle, menuBar);

        layout.addToDrawer(createStoryOutline());
        layout.setDrawerOpened(false);

        centerLayout = new VerticalLayout();
        centerLayout.setSizeFull();
        centerLayout.setPadding(false);
        centerLayout.setSpacing(false);

        centerContentPanel = new ScrollPanel();
        centerContentPanel.setSizeFull();
        centerContentPanel.addClassName(MarginaliaCssStyles.STORY_SCROLL_PANEL);

        lazyLoader = new StoryLazyLoader<>(centerContentPanel, cards, ChatMessageCard::new, () -> isFrozen, loc);

        bottomControlsLayout = buildBottomControls();

        massDelete.listenTo(centerContentPanel.getElement());
        centerLayout.add(centerContentPanel, massDelete.getBar(), bottomControlsLayout);
        centerLayout.setFlexGrow(1, centerContentPanel);
        centerLayout.setFlexGrow(0, massDelete.getBar());
        centerLayout.setFlexGrow(0, bottomControlsLayout);

        // the time the book is open and edited, for the statistics
        activity = new StoryActivity(centerLayout, activityTracker);
        activity.track(currentManuscript);

        layout.setContent(centerLayout);
        applyBookStyles();
        return layout;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = HorizontalLayout.class),
            locals = {@APILocals(name = "controls", type = HorizontalLayout.class)})
    private HorizontalLayout buildBottomControls() {
        HorizontalLayout controls = new HorizontalLayout();
        controls.setWidthFull();
        controls.setPadding(false);
        controls.setSpacing(false);
        controls.setAlignItems(FlexComponent.Alignment.CENTER);
        controls.addClassNames(CssStyles.PADDING_COMPACT, CssStyles.BORDER_TOP_SUBTLE);

        actionButton = new Button(Solid.PLUS.create());
        actionButton.setThemeName("primary");
        actionButton.setWidthFull();

        newTurnPopover = buildNewTurnPopover(actionButton);

        actionButton.addClickListener(event -> {
            if (this.isFrozen && parent != null) {
                stopGeneration();
            }
        });

        controls.add(actionButton);
        return controls;
    }

    /**
     * Menu bar of the story: the summaries item and the settings (cogs) item. Extensions add to it by decorating the
     * methods that fill it (their argument {@code bar} is the menu bar): {@link #populateMenuBar} for new items of the
     * bar, {@link #createCogsMenuItem} (local variable {@code cogs}) for new items of the settings menu.
     */
    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = MenuBar.class),
            locals = {@APILocals(name = "bar", type = MenuBar.class)})
    private MenuBar createMenuBar() {
        MenuBar bar = new MenuBar();
        summariesMenuItem = createSummariesMenuItem(bar);
        cogsMenuItem = createCogsMenuItem(bar);
        populateMenuBar(bar);
        return bar;
    }

    /**
     * Nothing to do here, runs after the application's items were added: the hook for extensions that add their own
     * items to the menu bar.
     */
    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "bar", type = MenuBar.class)})
    private void populateMenuBar(MenuBar bar) {
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = MenuItem.class),
            parameters = {@APIParameter(name = "bar", type = MenuBar.class)},
            locals = {@APILocals(name = "item", type = MenuItem.class)})
    private MenuItem createSummariesMenuItem(MenuBar bar) {
        MenuItem item = bar.addItem(Solid.LIST_UL.create(), event -> openSummariesDialog());
        UIUtils.addTooltip(item, loc.getValue(M_L.LABEL_SUMMARIES));
        return item;
    }

    @PublicAPI(from = "1.5.0",
            returns = @APIReturn(type = Manuscript.class))
    @Override
    public Manuscript getCurrentManuscript() {
        return currentManuscript;
    }

    /**
     * The story settings menu, filled from the {@link StoryMenuRegistry} (kind {@link MenuKind#TOOLS}, the items the phone shows);
     * extensions that decorate this method add their items to its sub menu ({@code cogs.getSubMenu()}).
     */
    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = MenuItem.class),
            parameters = {@APIParameter(name = "bar", type = MenuBar.class)},
            locals = {@APILocals(name = "cogs", type = MenuItem.class)})
    private MenuItem createCogsMenuItem(MenuBar bar) {
        MenuItem cogs = bar.addItem(Solid.COGS.create());
        // the phone has no keyboard: no keys in the menus
        toolsMenu = menuRegistry.definition(MenuKind.TOOLS, true, null).build(cogs.getSubMenu(), loc, this, () -> null);
        // an extension that is loaded, unloaded or updated while the book is open
        menuRegistry.onChange(bar, () -> toolsMenu.refresh(menuRegistry.definition(MenuKind.TOOLS, true, null)));
        return cogs;
    }

    /**
     * The entries of the "Change styles" menu, see {@link StoryEditor#getPartStyleChoices}.
     */
    @PublicAPI(from = "1.6.0",
            returns = @APIReturn(type = List.class),
            locals = {@APILocals(name = "e", type = Exception.class)})
    @Override
    public List<StoryMenuItem.Choice> getPartStyleChoices() {
        try {
            return PartStyleApplier.choices(loc, partStyleService, currentManuscript, this::choosePartStyle);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            return List.of();
        }
    }

    /**
     * Stores the style in the book (null: follow the default of the user) and shows the story with it.
     */
    @PublicAPI(from = "1.6.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "styleId", type = String.class)},
            locals = {@APILocals(name = "manuscript", type = Manuscript.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void choosePartStyle(String styleId) {
        try {
            Manuscript manuscript = parent.refreshManuscript();
            manuscript.setPartStyle(styleId);
            // the old switch must not bring the book style back when the choice is removed
            manuscript.setShowBookStyles(false);
            currentManuscript = manuscriptService.save(manuscript);
            applyBookStyles();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /**
     * Opens the export of the story.
     */
    @PublicAPI(from = "1.5.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "e", type = Exception.class)})
    @Override
    public void openExportDialog() {
        try {
            new ExportDialog(parent.refreshManuscript()).open();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /**
     * Opens the search and replace of the book, the story is shown again when something was replaced.
     */
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "dialog", type = ManuscriptSearchReplaceDialog.class),
                    @APILocals(name = "e", type = Exception.class)})
    @Override
    public void openSearchReplaceDialog() {
        try {
            ManuscriptSearchReplaceDialog dialog = new ManuscriptSearchReplaceDialog(parent.refreshManuscript(), true);
            dialog.onReplaced(() -> {
                try {
                    load(parent.refreshManuscript());
                } catch (Exception e) {
                    UIUtils.internalServerError(loc, e);
                }
            });
            dialog.open();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /**
     * Opens the import into the book (an archive of {@code .md} files, a document, an Obsidian vault, a Scrivener project): the parts are added
     * at the place the author picks, after the last part or before or after a part, see {@link BookImportDialog#showInto} and
     * {@link ArchiveImportService#insertParts}; the story is shown again.
     */
    @PublicAPI(from = "1.8.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "e", type = Exception.class)})
    @Override
    public void openArchiveImportDialog() {
        try {
            BookImportDialog.showInto(parent.refreshManuscript(), imported -> {
                load(parent.refreshManuscript());
                // the summaries and the lore notes of what was just imported
                if (imported != null) {
                    AfterImportDialog.show(parent.refreshManuscript(), this::reloadStory);
                }
            });
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /**
     * Opens <i>Create summaries</i>: summaries for the story after the newest summary, cut by tokens, chapters or parts, see
     * {@link CreateSummariesDialog}; the story is shown again.
     */
    @PublicAPI(from = "1.8.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "e", type = Exception.class)})
    @Override
    public void openCreateSummariesDialog() {
        try {
            new CreateSummariesDialog(parent.refreshManuscript(), this::reloadStory).show();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /**
     * Asks whether an agent should take the lore notes of the book and starts it, see {@link AfterImportDialog#startLoreNotes}.
     */
    @PublicAPI(from = "1.8.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "e", type = Exception.class)})
    @Override
    public void openLoreNotesDialog() {
        try {
            AfterImportDialog.startLoreNotes(parent.refreshManuscript());
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /**
     * Turns the mass delete on or off, see {@link StoryMassDelete}.
     */
    @PublicAPI(from = "1.6.0",
            returns = @APIReturn(type = void.class))
    @Override
    public void toggleMassDelete() {
        massDelete.toggle();
    }

    @PublicAPI(from = "1.7.0",
            returns = @APIReturn(type = boolean.class))
    @Override
    public boolean isShowGeneratedDiff() {
        return showGeneratedDiff;
    }

    /**
     * Switches the highlight of the text a model wrote: the response of every card is drawn again.
     */
    @PublicAPI(from = "1.7.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "show", type = boolean.class)},
            locals = {@APILocals(name = "card", type = PhoneManuscriptStoryPart.ChatMessageCard.class)})
    @Override
    public void setShowGeneratedDiff(boolean show) {
        showGeneratedDiff = show;
        for (ChatMessageCard card : cards.values()) {
            card.renderResponse();
        }
    }

    @PublicAPI(from = "1.6.0",
            returns = @APIReturn(type = boolean.class))
    @Override
    public boolean isMassDelete() {
        return massDelete.isActive();
    }

    /**
     * Shows the check boxes of the cards when the mass delete is on, hides them when it is off.
     */
    @PublicAPI(from = "1.6.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "card", type = ChatMessageCard.class)})
    private void refreshMassDeleteBoxes() {
        for (ChatMessageCard card : cards.values()) {
            card.showMassDelete(massDelete.isActive(), massDelete.isSelected(card.getMessage().getId()));
        }
    }

    /**
     * Draws the story again from the database, after the mass delete.
     */
    @PublicAPI(from = "1.6.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "e", type = Exception.class)})
    @Override
    public void reloadStory() {
        try {
            load(parent.refreshManuscript());
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /**
     * Closes the drawer and scrolls to the part and flashes it, nothing happens when the part is not on the branch.
     */
    @PublicAPI(from = "1.7.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "messageId", type = Long.class)})
    @Override
    public void scrollToMessage(Long messageId) {
        if (messageId != null) {
            layout.setDrawerOpened(false);
            lazyLoader.scrollTo(messageId);
        }
    }

    /**
     * Opens the annotation by a model of a range of the parts of the story ({@link AnnotateDialog#openRange}); the story is shown
     * again when annotations were added.
     */
    @PublicAPI(from = "1.5.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "e", type = Exception.class)})
    @Override
    public void openAnnotateRangeDialog() {
        try {
            AnnotateDialog.openRange(parent.refreshManuscript(), () -> {
                try {
                    load(parent.refreshManuscript());
                } catch (Exception e) {
                    UIUtils.internalServerError(loc, e);
                }
            });
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /**
     * Opens the settings of the automatic annotation of the book; the check mark of the menu item follows what was saved.
     */
    @PublicAPI(from = "1.5.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "e", type = Exception.class)})
    @Override
    public void openAutoAnnotateDialog() {
        try {
            AutoAnnotateDialog.open(parent.refreshManuscript(), () -> {
                try {
                    currentManuscript = parent.refreshManuscript();
                } catch (Exception e) {
                    UIUtils.internalServerError(loc, e);
                }
            });
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    @PublicAPI(from = "1.5.0",
            returns = @APIReturn(type = boolean.class))
    @Override
    public boolean isAutoAnnotate() {
        return AutoAnnotate.isEnabled(currentManuscript);
    }

    /**
     * Shows the tokens the story of the active branch takes in the next prompt, with and without the summaries.
     */
    @PublicAPI(from = "1.5.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "dialog", type = BranchTokensDialog.class),
                    @APILocals(name = "e", type = Exception.class)})
    @Override
    public void openBranchTokensDialog() {
        try {
            BranchTokensDialog dialog = new BranchTokensDialog(parent.refreshManuscript());
            dialog.create();
            dialog.open();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /**
     * Shows which lorebook entries the generations of the book used and which never did, over a branch or the whole tree.
     */
    @PublicAPI(from = "1.7.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "dialog", type = BookLoreUsageDialog.class),
                    @APILocals(name = "e", type = Exception.class)})
    @Override
    public void openLoreUsageDialog() {
        try {
            BookLoreUsageDialog dialog = new BookLoreUsageDialog(parent.refreshManuscript());
            dialog.create();
            dialog.open();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /**
     * Shows what was done to the book day by day: words, tokens, time and size.
     */
    @PublicAPI(from = "1.6.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "dialog", type = PhoneStatisticsDialog.class),
                    @APILocals(name = "e", type = Exception.class)})
    @Override
    public void openStatisticsDialog() {
        try {
            PhoneStatisticsDialog dialog = new PhoneStatisticsDialog(parent.refreshManuscript());
            dialog.create();
            dialog.open();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "dialog", type = PhoneSummariesDialog.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void openSummariesDialog() {
        try {
            PhoneSummariesDialog dialog = new PhoneSummariesDialog(parent.refreshManuscript());
            dialog.onClosed(this::refreshSummariesMenuItem);
            dialog.open();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /**
     * Shows how many tokens the summaries generation uses take, as the description of the summaries item.
     */
    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "e", type = Exception.class)})
    private void refreshSummariesMenuItem() {
        refreshOutlineSummaryMarks();
        if (summariesMenuItem == null || currentManuscript == null) {
            return;
        }
        try {
            long tokens = summaryService.collectTree(currentManuscript).stream().filter(SummaryNode::isValid).mapToLong(SummaryNode::getTokens).sum();
            UIUtils.addTooltip(summariesMenuItem, loc.getValue(M_L.LABEL_SUMMARIES) + "\n"
                    + String.format(loc.getValue(M_L.MSG_ACTIVE_SUMMARIES_TOKENS), tokens));
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /**
     * Shows in the outline which parts have a summary (it changes when a summary is made, edited away or deleted).
     */
    @PublicAPI(from = "1.6.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "e", type = Exception.class)})
    private void refreshOutlineSummaryMarks() {
        if (sidebarList == null || currentManuscript == null || currentManuscript.getActiveLeaf() == null) {
            return;
        }
        try {
            OutlineSummaryMarks.refresh(sidebarList, chatMessageService.getBranchFromLeaf(currentManuscript.getActiveLeaf()), loc);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "manuscript", type = Manuscript.class)})
    private void applyBookStyles() throws Exception {
        Manuscript manuscript = parent.refreshManuscript();
        applyLanguage(manuscript);
        PartStyleApplier.apply(layout, partStyleService.resolve(manuscript));
    }

    // lang drives the browser's hyphenation dictionary (see hyphens in shared-styles.css)
    @PublicAPI(from = "1.6.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "manuscript", type = Manuscript.class)},
            locals = {@APILocals(name = "e", type = Exception.class)})
    private void applyLanguage(Manuscript manuscript) {
        try {
            layout.getElement().setAttribute("lang", manuscriptService.getLanguage(manuscript).getCode());
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = Popover.class),
            parameters = {@APIParameter(name = "targetButton", type = Button.class)},
            locals = {@APILocals(name = "popover", type = Popover.class),
                    @APILocals(name = "content", type = VerticalLayout.class)})
    private Popover buildNewTurnPopover(Button targetButton) {
        Popover popover = new Popover();
        popover.setTarget(targetButton);
        popover.setPosition(PopoverPosition.TOP);

        newTurnForm = new NewTurnForm(loc);
        newTurnForm.setOnChange(() -> {
            if (parent != null) {
                parent.stateChanged();
            }
        });
        newTurnForm.setOnImpersonate(() -> ImpersonateDialog.open(currentManuscript, newTurnForm.toTurnInput(), null, text -> {
            newTurnForm.setInstructions(text);
            popover.setOpened(true);
        }));
        VerticalLayout content = newTurnForm.createContent(() -> {
            popover.close();
            if (parent != null) {
                newTurnForm.consume();
                parent.stateChanged();
                autosaveAndSwapAllToMarkdown();
                startGeneration();
            }
        });
        content.addClassName(MarginaliaCssStyles.PHONE_POPOVER_CONTENT);
        popover.add(content);

        popover.addOpenedChangeListener(event -> {
            if (event.isOpened()) {
                newTurnForm.syncIfUntouched(currentManuscript != null ? currentManuscript.getActiveLeaf() : null);
                newTurnForm.focusInstructions();
            }
        });

        return popover;
    }

    /**
     * Redraws the message cards and the chapter outline. The left bar (and so the selected tab) is kept, the state of
     * the cards that is not stored in the message - which reasonings are opened - is carried over to the new cards.
     */
    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "openedReasonings", type = Set.class),
                    @APILocals(name = "emptyLabel", type = Span.class),
                    @APILocals(name = "branch", type = List.class),
                    @APILocals(name = "header", type = String.class),
                    @APILocals(name = "msg", type = ChatMessage.class),
                    @APILocals(name = "positions", type = Map.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void renderStoryContent() {
        Set<Long> openedReasonings = cards.collectOpenedReasonings();
        // the texts may have changed since the annotations were read
        annotations.invalidate();
        // the book may be another one than before
        plannerPanel.refresh();
        // the user may have changed the lore in the other tabs
        lorebookPreview.refresh(currentManuscript == null ? null : currentManuscript.getLorebook());

        centerContentPanel.removeAll();
        sidebarList.removeAll();
        cards.clear();
        lazyLoader.clear();

        if (currentManuscript == null || currentManuscript.getActiveLeaf() == null) {
            sidebarHeader.setText("");
            navTitle.setText("");
            branchSearch.refresh(List.of());
            annotationsPanel.refresh(Map.of());
            Span emptyLabel = new Span(loc.getValue(M_L.MSG_NO_ACTIVE_BRANCH));
            centerContentPanel.add(UIUtils.centerComponent(emptyLabel));
        } else {
            try {
                List<ChatMessage> branch = chatMessageService.getBranchFromLeaf(currentManuscript.getActiveLeaf());
                int total = branch.size();
                String header = String.format(loc.getValue(M_L.LABEL_CHAPTER_OUTLINE_HEADER), total);
                sidebarHeader.setText(header);
                navTitle.setText(header);

                for (int i = 0; i < total; i++) {
                    ChatMessage msg = branch.get(i);
                    createSidebarButton(msg, i + 1, msg.getId());
                }

                branchSearch.refresh(branch);
                Map<Long, Integer> positions = new HashMap<>();
                for (int i = 0; i < total; i++) {
                    positions.put(branch.get(i).getId(), i + 1);
                }
                annotationsPanel.refresh(positions);
                massDelete.setBranch(branch);
                // the cards of the last parts only, the earlier ones are added when the user scrolls up
                lazyLoader.render(branch, support.partsLimit(), scrollToMessageId, openedReasonings);
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
            scrollToMessageId = null;
        }
    }

    /**
     * The branch of the story as it is in the database now, what the search of the outline searches.
     */
    @PublicAPI(from = "1.5.0",
            returns = @APIReturn(type = List.class),
            locals = {@APILocals(name = "manuscript", type = Manuscript.class)})
    private List<ChatMessage> currentBranch() throws Exception {
        Manuscript manuscript = parent.refreshManuscript();
        return manuscript == null || manuscript.getActiveLeaf() == null
                ? List.of() : chatMessageService.getBranchFromLeaf(manuscript.getActiveLeaf());
    }

    /**
     * The next render of the story (the tab being entered) scrolls to the part instead of to the bottom (the parts
     * before it are loaded), used by the search of the tree.
     */
    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "messageId", type = Long.class)})
    public void scrollToMessageOnNextRender(Long messageId) {
        this.scrollToMessageId = messageId;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "msg", type = ChatMessage.class),
                    @APIParameter(name = "orderId", type = int.class),
                    @APIParameter(name = "dbId", type = Long.class)},
            locals = {@APILocals(name = "sidebarBtn", type = Button.class)})
    private void createSidebarButton(ChatMessage msg, int orderId, Long dbId) {
        Button sidebarBtn = new Button(String.format(loc.getValue(M_L.LABEL_CHAPTER_OUTLINE_NODE), orderId, dbId));
        sidebarBtn.setThemeName("tertiary small");
        sidebarBtn.setWidthFull();
        sidebarBtn.addClassName(MarginaliaCssStyles.SIDEBAR_BUTTON);
        OutlineSummaryMarks.init(sidebarBtn, msg, dbId, loc);

        sidebarBtn.addClickListener(event -> {
            layout.setDrawerOpened(false);
            if (dbId != null) {
                lazyLoader.scrollTo(dbId);
            }
        });
        sidebarList.add(sidebarBtn);
    }

    /**
     * The content of the drawer: a tab sheet ({@code leftBar}) with the outline of the story, like the left bar of the
     * desktop story. Extensions add their own tabs to it.
     */
    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = VerticalLayout.class),
            locals = {@APILocals(name = "outlineTab", type = VerticalLayout.class),
                    @APILocals(name = "outline", type = VerticalLayout.class)})
    private VerticalLayout createStoryOutline() {
        // the drawer is narrow, the tabs are not detachable there
        leftBar = new TabDock(false);
        leftBar.setSizeFull();

        VerticalLayout outlineTab = new VerticalLayout();
        outlineTab.setSizeFull();
        outlineTab.setPadding(false);
        outlineTab.setSpacing(false);

        sidebarHeader = new Span();
        sidebarHeader.addClassName(MarginaliaCssStyles.SIDEBAR_HEADER);

        sidebarList = new VerticalLayout();
        sidebarList.setPadding(false);
        sidebarList.setSpacing(false);
        sidebarList.setWidthFull();

        branchSearch = new StoryBranchSearch(this::currentBranch,
                ids -> lazyLoader.renderResponses(ids), id -> {
                    // the drawer covers the story, the user opens it again for the next match
                    layout.setDrawerOpened(false);
                    lazyLoader.showMatch(id, MarginaliaCssStyles.SEARCH_MATCH_CURRENT);
                });

        outlineTab.add(branchSearch, sidebarHeader, sidebarList);
        outlineTab.setFlexGrow(1, sidebarList);
        leftBar.add(ManuscriptStoryPart.CHAPTERS_TAB, loc.getValue(M_L.LABEL_CHAPTERS), outlineTab);

        annotations = new StoryAnnotations(() -> currentManuscript, ids -> lazyLoader.renderResponses(ids));
        annotationsPanel = new AnnotationsPanel(annotations, new AnnotationView.Host() {
            @Override
            public boolean canGoToPart(Annotation annotation) {
                return true;
            }

            @Override
            public void goToPart(Annotation annotation) {
                // the drawer covers the story
                layout.setDrawerOpened(false);
                lazyLoader.scrollTo(annotation.getPartId());
            }
        });
        leftBar.add(ManuscriptStoryPart.ANNOTATIONS_TAB, loc.getValue(M_L.LABEL_ANNOTATIONS), annotationsPanel);

        plannerPanel = new PlannerPanel(() -> currentManuscript, new PlannerPanel.Host() {
            @Override
            public boolean open(PlannedScene scene) {
                if (newTurnForm == null || newTurnPopover == null) {
                    return false;
                }
                newTurnForm.restoreState(PlannerPanel.toFormState(scene));
                // the drawer covers the story and the button the form opens from
                layout.setDrawerOpened(false);
                newTurnPopover.setOpened(true);
                return true;
            }

            @Override
            public void reload() {
                // the phone story does not show a generation it did not start: it reads the story again after each scene
                reloadStory();
            }
        });
        leftBar.add(ManuscriptStoryPart.PLANNER_TAB, loc.getValue(M_L.LABEL_PLANNER), plannerPanel);

        // the lore of the story: look at the entries and fix their text without leaving the story
        lorebookPreview = new LorebookPreview().create();
        lorebookPreview.setEditable(true);
        leftBar.add(ManuscriptStoryPart.LOREBOOK_TAB, loc.getValue(M_L.LABEL_LOREBOOK), lorebookPreview);

        VerticalLayout outline = new VerticalLayout(leftBar);
        outline.setSizeFull();
        outline.setPadding(false);
        outline.setSpacing(false);
        return outline;
    }

    /**
     * The text of a part changed (an edit, a redraft): the passages of its annotations moved, so they are read again.
     */
    @PublicAPI(from = "1.5.0",
            returns = @APIReturn(type = void.class))
    private void annotationsChanged() {
        annotations.invalidate();
        annotationsPanel.refresh();
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class))
    public void autosaveAndSwapAllToMarkdown() {
        cards.autosaveAndSwapAllToMarkdown();
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class))
    private void startGeneration() {
        startGeneration(GenerationRequest.newMessage(), newTurnForm.toTurnInput());
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class))
    private void checkAndApplyBackupStrategy() {
        backup.checkAndApplyBackupStrategy(parent);
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "request", type = GenerationRequest.class),
                    @APIParameter(name = "turnInput", type = TurnInput.class)},
            locals = {@APILocals(name = "ui", type = UI.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void startGeneration(GenerationRequest request, TurnInput turnInput) {
        autosaveAndSwapAllToMarkdown();
        // the new part is added after the last one, which the user may have scrolled away from
        lazyLoader.showTail();
        UI ui = UI.getCurrent();

        parent.freeze();

        try {
            this.currentManuscript = parent.refreshManuscript();
            this.activeGenerationToken = storyGenerationService.generateNextTurn(
                    currentManuscript,
                    turnInput,
                    request,
                    new StoryGenerationListener<>(ui, request, cards, centerContentPanel, ChatMessageCard::new, parent,
                            loc, new StoryGenerationListener.Callbacks() {
                        @Override
                        public void generationEnded() {
                            activeGenerationToken = null;
                        }

                        @Override
                        public void partGenerated() {
                            checkAndApplyBackupStrategy();
                        }

                        @Override
                        public void partCompleted(ChatMessage message) {
                            try {
                                new AutoAnnotate(parent.refreshManuscript(), () -> {
                                    try {
                                        load(parent.refreshManuscript());
                                    } catch (Exception e) {
                                        UIUtils.internalServerError(loc, e);
                                    }
                                }).finished(message);
                            } catch (Exception e) {
                                UIUtils.internalServerError(loc, e);
                            }
                        }

                        @Override
                        public void turnDiscarded() {
                            newTurnForm.keepTypedValues();
                        }

                        @Override
                        public void reloadManuscript() throws Exception {
                            currentManuscript = parent.refreshManuscript();
                        }

                        @Override
                        public void renderStory() {
                            lazyLoader.keepViewportWhile(() -> renderStoryContent());
                        }
                    })
            );
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /**
     * The Stop of the round button: the generation this tab started, else the one the window follows (started by a command or a
     * plugin), else the window just lets go.
     */
    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "generation", type = Runs.Run.class)})
    private void stopGeneration() {
        if (activeGenerationToken != null) {
            activeGenerationToken.cancel();
            return;
        }
        Runs.Run generation = currentManuscript == null ? null : Runs.generationOf(currentManuscript.getId());
        if (generation != null) {
            generation.stop();
        } else {
            parent.unfreeze();
        }
    }

    /**
     * Follows what the generation of the book holds, as the desktop story does: everything while it prepares; from the inference on
     * only the card of the new part, the parts before it keep their place and the button stays Stop.
     */
    @PublicAPI(from = "1.8.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "hold", type = GenerationHold.class)})
    @Override
    public void setHold(GenerationHold hold) {
        setFrozen(hold != null);
        if (hold != null && !hold.isWhole()) {
            drawerToggle.setEnabled(true);
            menuBar.setEnabled(true);
        }
        cards.setHold(hold == null || hold.isWhole() ? null : hold);
        if (hold != null && hold.isWhole()) {
            cards.setFrozen(true);
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "frozen", type = boolean.class)})
    @Override
    public void setFrozen(boolean frozen) {
        this.isFrozen = frozen;

        drawerToggle.setEnabled(!frozen);
        if (frozen) {
            layout.setDrawerOpened(false);
        }
        menuBar.setEnabled(!frozen);
        if (frozen) {
            // the part that is generated has no id to tick yet
            massDelete.deactivate();
        }

        cards.setFrozen(frozen);

        if (frozen) {
            newTurnPopover.close();
            newTurnPopover.setTarget(null);
            actionButton.setIcon(Solid.STOP.create());
            actionButton.setThemeName("error primary");
        } else {
            newTurnPopover.setTarget(actionButton);
            actionButton.setIcon(Solid.PLUS.create());
            actionButton.setThemeName("primary");
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "manuscript", type = Manuscript.class)})
    @Override
    public void load(Manuscript manuscript) {
        if (massDelete.isActive() && (manuscript == null || currentManuscript == null
                || !Objects.equals(manuscript.getId(), currentManuscript.getId()))) {
            // the parts that were ticked are in another book
            massDelete.deactivate();
        }
        this.currentManuscript = manuscript;
        if (activity != null) {
            activity.track(manuscript);
        }
        if (manuscript != null && layout != null) {
            applyLanguage(manuscript);
        }
        renderStoryContent();
        refreshSummariesMenuItem();
    }

    /**
     * What the user typed into the new turn form.
     */
    @PublicAPI(from = "1.3.0",
            returns = @APIReturn(type = JsonObject.class),
            locals = {@APILocals(name = "state", type = JsonObject.class)})
    @Override
    public JsonObject storeState() {
        JsonObject state = new JsonObject();
        RestorableState.put(state, "newTurn", newTurnForm == null ? null : newTurnForm.storeState());
        return state;
    }

    @PublicAPI(from = "1.3.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "self", type = JsonObject.class)},
            locals = {@APILocals(name = "newTurn", type = JsonObject.class)})
    @Override
    public void restoreState(JsonObject self) {
        JsonObject newTurn = RestorableState.object(self, "newTurn");
        if (newTurn != null && newTurnForm != null) {
            newTurnForm.restoreState(newTurn);
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class))
    @Override
    public void onTabLeave() throws Exception {
        autosaveAndSwapAllToMarkdown();
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class))
    @Override
    public void onTabEnter() throws Exception {
        if (parent != null) {
            load(parent.refreshManuscript());
            if (layout != null) {
                // the styles may have been edited, or the default changed, in the settings
                applyBookStyles();
            }
        }
    }

    /**
     * A part of the story: its text under a small header line with two icons, the menu and the information about
     * the inference (popover, with the turn details). Extensions decorate its methods like
     * the ones of the card of the desktop story.
     */
    @Extendable
    private class ChatMessageCard extends VerticalLayout implements StoryCard {
        @PublicAPI(from = "1.1.0", type = ChatMessage.class)
        private ChatMessage message;
        private boolean isLast;
        private final int orderId;

        private final Button menuBtn;
        private final Button infoBtn;
        private final MassDeleteBox massDeleteBox = new MassDeleteBox((checked, shift) -> {
            massDelete.clicked(this.message.getId(), checked, shift);
            getClassNames().set(MarginaliaCssStyles.MARKED_FOR_DELETE, checked);
        });
        @PublicAPI(from = "1.1.0", type = ContextMenu.class)
        private ContextMenu hamburgerMenu;
        private BuiltMenu<StoryEditor, StoryCard> cardMenu;
        private BuiltMenu<StoryEditor, StoryCard> textMenu;
        private boolean menuItemsCreated;
        private Details reasoningDetails;
        private Markdown reasoningMarkdown;
        private Markdown responseMarkdown;
        private MessageImages messageImages;
        private TextArea responseTextArea;
        private boolean editing = false;
        // set by the dialog about outdated summaries: the save marks the summaries the edit made outdated as valid
        private boolean revalidateSummariesOnSave = false;

        private CardAnnotations cardAnnotations;
        // who wrote the words of the text, read from the history of the part
        private final CardAuthorship authorship = new CardAuthorship(messageRevisionService, loc);
        // the text is being generated again: the passages of the annotations are not in it yet
        private boolean generating = false;

        private Popover infoPopover;
        private MessageMetrics metrics;
        private boolean wasReasoningOpenedByGeneration;

        private TurnDetailsForm detailsForm;

        // what a window of the model (annotate, redraft) does to the part, null when none is open on it
        private String busyWith;
        // a generation continues the branch of the part: no delete, merge or branch
        private boolean keptInPlace;
        private final Span busyBadge = new Span();
        private Registration busyRegistration;

        public ChatMessageCard(ChatMessage message, int orderId) {
            this(message, false, orderId);
        }

        public ChatMessageCard(ChatMessage message, boolean isLast, int orderId) {
            this.message = message;
            this.isLast = isLast;
            this.orderId = orderId;

            setWidthFull();
            setPadding(false);
            setSpacing(false);
            addClassName(MarginaliaCssStyles.PHONE_MESSAGE);

            HorizontalLayout headerBar = new HorizontalLayout();
            headerBar.setWidthFull();
            headerBar.setPadding(false);
            headerBar.setSpacing(false);
            headerBar.setAlignItems(FlexComponent.Alignment.CENTER);
            headerBar.addClassName(MarginaliaCssStyles.PHONE_MESSAGE_HEADER);

            menuBtn = new Button(Solid.HAMBURGER.create());
            menuBtn.setThemeName("tertiary icon small");

            infoBtn = new Button(Solid.INFO_CIRCLE.create());
            infoBtn.setThemeName("tertiary icon small");
            UIUtils.addTooltip(infoBtn, loc.getValue(M_L.LABEL_NODE_METADATA));

            createHamburgerMenu();
            createInfoPopover();

            showMassDelete(massDelete.isActive(), massDelete.isSelected(message.getId()));

            busyBadge.addClassName(MarginaliaCssStyles.PART_BUSY);
            busyBadge.setVisible(false);
            addAttachListener(event -> {
                busyRegistration = RunsOnPage.listen(event.getUI(), this::refreshBusy);
                refreshBusy();
            });
            addDetachListener(event -> {
                if (busyRegistration != null) {
                    busyRegistration.remove();
                    busyRegistration = null;
                }
            });

            headerBar.add(massDeleteBox, menuBtn, infoBtn, busyBadge);

            reasoningMarkdown = new Markdown();
            reasoningMarkdown.addClassName(MarginaliaCssStyles.CHAT_MESSAGE_MARKDOWN);
            if (StringUtils.isNotBlank(message.getResponseReasoning())) {
                reasoningMarkdown.setContent(message.getResponseReasoning());
            }

            reasoningDetails = new Details(loc.getValue(M_L.LABEL_VIEW_REASONING), reasoningMarkdown);
            reasoningDetails.setWidthFull();
            reasoningDetails.addClassNames(MarginaliaCssStyles.REASONING_BLOCK, CssStyles.MAX_WIDTH_FULL, CssStyles.MIN_WIDTH_0, CssStyles.BORDER_BOX);

            responseMarkdown = new Markdown();
            responseMarkdown.addClassName(MarginaliaCssStyles.CHAT_MESSAGE_MARKDOWN);
            renderResponse();

            // a tap on a mark of an annotation opens its note at the mark
            cardAnnotations = new CardAnnotations(loc, annotations, () -> this.message, responseMarkdown,
                    () -> responseTextArea, this::autosaveAndSwapToMarkdown, this::redraftSelection, this::prepareTextMenu);
            headerBar.add(cardAnnotations.getBadge());
            refreshAnnotationBadge();

            messageImages = new MessageImages(message.getImages());

            add(headerBar, reasoningDetails, responseMarkdown, messageImages, cardAnnotations.getAnchor());
        }

        @PublicAPI(from = "1.8.0",
                returns = @APIReturn(type = String.class))
        @Override
        public String getBusyWith() {
            return busyWith;
        }

        @PublicAPI(from = "1.8.0",
                returns = @APIReturn(type = void.class),
                parameters = {@APIParameter(name = "kept", type = boolean.class)})
        @Override
        public void setKeptInPlace(boolean kept) {
            this.keptInPlace = kept;
        }

        @PublicAPI(from = "1.8.0",
                returns = @APIReturn(type = boolean.class))
        @Override
        public boolean isKeptInPlace() {
            return keptInPlace;
        }

        /**
         * Shows on the card the run that works on the part (a window of the model, a translation), read from the {@link Runs}.
         */
        @PublicAPI(from = "1.8.0",
                returns = @APIReturn(type = void.class))
        private void refreshBusy() {
            busyWith = message == null || message.getId() == null ? null
                    : Runs.busyWith(message.getId());
            busyBadge.setText(StringUtils.defaultString(busyWith));
            busyBadge.setVisible(busyWith != null);
        }

        @PublicAPI(from = "1.6.0",
                returns = @APIReturn(type = void.class),
                parameters = {@APIParameter(name = "shown", type = boolean.class),
                        @APIParameter(name = "selected", type = boolean.class)})
        @Override
        public void showMassDelete(boolean shown, boolean selected) {
            massDeleteBox.setVisible(shown && message.getId() != null);
            massDeleteBox.setChecked(selected);
            getClassNames().set(MarginaliaCssStyles.MARKED_FOR_DELETE, shown && selected);
        }

        @PublicAPI(from = "1.1.0",
                returns = @APIReturn(type = void.class))
        private void createInfoPopover() {
            infoPopover = new Popover();
            // opened here, not by the click in the browser, so the content is in the popover before it is positioned (a
            // popover that grows after it opened can end up on the wrong side of its button and be cut off)
            infoPopover.setOpenOnClick(false);
            infoBtn.addClickListener(event -> {
                createDetails();
                if (infoPopover.getTarget() == null) {
                    // only now: with a target the popover is in the page as long as the card (see CardAnnotations)
                    infoPopover.setTarget(infoBtn);
                }
                infoPopover.setOpened(!infoPopover.isOpened());
            });

            metrics = new MessageMetrics(loc, message, this.orderId, true);
        }

        /**
         * Fills the info popover, once. It is not done when the card is created, because the text fields of the form
         * measure their height in the browser as soon as they are in the page, which makes a story of hundreds of parts
         * freeze it. Regenerating needs the form too, so it calls this as well.
         */
        @PublicAPI(from = "1.4.0",
                returns = @APIReturn(type = void.class),
                locals = {@APILocals(name = "content", type = VerticalLayout.class),
                        @APILocals(name = "detailsHeader", type = Span.class)})
        private void createDetails() {
            if (detailsForm != null) {
                return;
            }
            VerticalLayout content = new VerticalLayout();
            content.setPadding(false);
            content.setSpacing(false);
            content.addClassName(MarginaliaCssStyles.PHONE_POPOVER_CONTENT);

            Span detailsHeader = new Span(loc.getValue(M_L.LABEL_TURN_DETAILS));
            detailsHeader.addClassNames(CssStyles.TEXT_SEMIBOLD, CssStyles.TEXT_XS);

            detailsForm = new TurnDetailsForm(loc, message, () -> this.message, () -> this.isLast, this::saveMessage);

            content.add(metrics.getHeader());
            content.add(metrics.getLines());
            content.add(detailsHeader);
            detailsForm.addTo(content);
            infoPopover.add(content);
        }

        /**
         * Creates the empty menu of the card. The items are added when the menu is opened for the first time, see
         * {@link #prepareMenu()}.
         */
        @PublicAPI(from = "1.4.0",
                returns = @APIReturn(type = void.class))
        private void createHamburgerMenu() {
            hamburgerMenu = new LazyContextMenu(menuBtn, this::prepareMenu);
            hamburgerMenu.setOpenOnClick(true);
        }

        /**
         * Runs each time the menu is about to open: creates the items the first time, then refreshes their text and visibility.
         */
        @PublicAPI(from = "1.4.0",
                returns = @APIReturn(type = void.class))
        private void prepareMenu() {
            if (!menuItemsCreated) {
                menuItemsCreated = true;
                createMenuItems();
            }
            refreshSummaryMenuItems();
            cardMenu.refresh(menuRegistry.definition(MenuKind.CARD, true, null));
        }

        /**
         * Adds the items of the registry (kind {@link MenuKind#CARD}, the items the phone shows) to {@code hamburgerMenu}. Called when the
         * menu is opened for the first time, not when the card is created, so the cards of a long story stay cheap; extensions that
         * decorate it add their items after these.
         */
        @PublicAPI(from = "1.1.0",
                returns = @APIReturn(type = void.class))
        private void createMenuItems() {
            cardMenu = menuRegistry.definition(MenuKind.CARD, true, null).build(hamburgerMenu, loc, PhoneManuscriptStoryPart.this, () -> this);
        }

        /**
         * Runs each time the menu of the text is about to open: creates its items from the registry the first time, then refreshes them.
         */
        @PublicAPI(from = "1.5.0",
                returns = @APIReturn(type = void.class),
                parameters = {@APIParameter(name = "menu", type = ContextMenu.class)})
        private void prepareTextMenu(ContextMenu menu) {
            if (textMenu == null) {
                textMenu = menuRegistry.definition(MenuKind.TEXT, true, null).build(menu, loc, PhoneManuscriptStoryPart.this, () -> this);
            }
            textMenu.refresh(menuRegistry.definition(MenuKind.TEXT, true, null));
        }

        @PublicAPI(from = "1.1.0",
                returns = @APIReturn(type = void.class))
        @Override
        public void openImagesDialog() {
            new ImagesDialog(message, this::imagesChanged, this::openImagePreview).open();
        }

        @PublicAPI(from = "1.6.0",
                returns = @APIReturn(type = void.class),
                parameters = {@APIParameter(name = "updated", type = ChatMessage.class)})
        @Override
        public void imagesChanged(ChatMessage updated) {
            message = updated;
            messageImages.setImages(updated.getImages());
        }

        @PublicAPI(from = "1.6.0",
                returns = @APIReturn(type = void.class),
                locals = {@APILocals(name = "text", type = String.class),
                        @APILocals(name = "style", type = PartStyle.class)})
        @Override
        public void openImagePreview() {
            String text = responseTextArea != null ? responseTextArea.getValue() : message.getResponse();
            PartStyle style = null;
            try {
                style = partStyleService.resolve(currentManuscript);
            } catch (Exception e) {
                // the preview is shown without the style of the book
            }
            new PartPreviewDialog(text, message.getImages(), style).open();
        }

        @PublicAPI(from = "1.1.0",
                returns = @APIReturn(type = void.class),
                locals = {@APILocals(name = "latest", type = ChatMessage.class)})
        private void refreshSummaryMenuItems() {
            try {
                if (message != null && message.getId() != null) {
                    ChatMessage latest = chatMessageService.find(message.getId());
                    if (latest != null) {
                        this.message = latest;
                    }
                }
            } catch (Exception ignored) {}
        }

        @PublicAPI(from = "1.1.0",
                returns = @APIReturn(type = void.class))
        @Override
        public void confirmDeleteSummary() {
            SummaryRemoval.confirmAndRemove(loc, summaryService, message, updated -> {
                message = updated;
                refreshSummaryMenuItems();
                refreshSummariesMenuItem();
            });
        }

        /**
         * Opens the dialog that lets the model write the part again from the instructions of the author, see
         * {@link RedraftDialog}. The part is replaced when the author applies the result.
         */
        @PublicAPI(from = "1.5.0",
                returns = @APIReturn(type = void.class),
                locals = {@APILocals(name = "e", type = Exception.class)})
        @Override
        public void redraft() {
            try {
                currentManuscript = parent.refreshManuscript();
                RedraftDialog.open(currentManuscript, message, saved -> {
                    message = saved;
                    annotationsChanged();
                    renderResponse();
                    updateMetrics(message);
                });
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        }

        /**
         * Opens the version history of the part, see {@link PartHistoryDialog}. A text that was put back replaces the one of the card.
         */
        @PublicAPI(from = "1.6.0",
                returns = @APIReturn(type = void.class),
                locals = {@APILocals(name = "e", type = Exception.class)})
        @Override
        public void openHistory() {
            try {
                currentManuscript = parent.refreshManuscript();
                PartHistoryDialog.open(currentManuscript, message, saved -> {
                    message = saved;
                    annotationsChanged();
                    renderResponse();
                    updateMetrics(message);
                });
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        }

        /**
         * How many versions of the part the history has, the number the menu item shows.
         */
        @PublicAPI(from = "1.6.0",
                returns = @APIReturn(type = long.class),
                locals = {@APILocals(name = "e", type = Exception.class)})
        @Override
        public long getHistoryCount() {
            try {
                return message == null || message.getId() == null ? 0
                        : messageRevisionService.countFor(List.of(message)).getOrDefault(message.getId(), 0L);
            } catch (Exception e) {
                return 0;
            }
        }

        /**
         * Opens the redraft for the passage of the part the author selected (the item of the menu of the text), see
         * {@link RedraftDialog}. Only the passage is replaced when the author applies the result.
         */
        @PublicAPI(from = "1.5.0",
                parameters = {@APIParameter(name = "passage", type = RedraftService.Passage.class)},
                returns = @APIReturn(type = void.class),
                locals = {@APILocals(name = "e", type = Exception.class)})
        private void redraftSelection(RedraftService.Passage passage) {
            try {
                currentManuscript = parent.refreshManuscript();
                RedraftDialog.open(currentManuscript, message, passage, saved -> {
                    message = saved;
                    annotationsChanged();
                    renderResponse();
                    updateMetrics(message);
                });
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        }

        /**
         * Opens the review of merging the part into the part before it, see {@link PartMergeDialog}.
         */
        @PublicAPI(from = "1.5.0",
                returns = @APIReturn(type = void.class),
                locals = {@APILocals(name = "e", type = Exception.class)})
        @Override
        public void mergeIntoPrevious() {
            try {
                currentManuscript = parent.refreshManuscript();
                PartMergeDialog.open(currentManuscript, message, merged -> {
                    try {
                        load(parent.refreshManuscript());
                    } catch (Exception e) {
                        UIUtils.internalServerError(loc, e);
                    }
                });
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        }

        @PublicAPI(from = "1.1.0",
                returns = @APIReturn(type = void.class),
                locals = {@APILocals(name = "e", type = Exception.class)})
        @Override
        public void branch() {
            try {
                currentManuscript = parent.refreshManuscript();
                currentManuscript.setActiveLeaf(chatMessageService.branch(currentManuscript, message));
                load(parent.save());
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        }

        @PublicAPI(from = "1.1.0",
                returns = @APIReturn(type = void.class),
                locals = {@APILocals(name = "summaryDialog", type = SummaryDialog.class)})
        @Override
        public void openSummaryDialog() {
            refreshSummaryMenuItems();
            boolean hasSummary = (message != null && message.getSummary() != null);
            SummaryDialog summaryDialog = new SummaryDialog(currentManuscript, message, !hasSummary);
            summaryDialog.onClosed(PhoneManuscriptStoryPart.this::refreshSummariesMenuItem);
            summaryDialog.open();
            if (!hasSummary) {
                summaryDialog.startGeneration();
            }
        }

        @PublicAPI(from = "1.1.0",
                returns = @APIReturn(type = void.class))
        @Override
        public void regenerate() {
            createDetails();
            startGeneration(GenerationRequest.regenerate(message), detailsForm.toTurnInput());
        }

        @PublicAPI(from = "1.1.0",
                returns = @APIReturn(type = void.class))
        @Override
        public void swipe() {
            createDetails();
            startGeneration(GenerationRequest.newSwipe(message), detailsForm.toTurnInput());
        }

        @PublicAPI(from = "1.1.0",
                returns = @APIReturn(type = void.class),
                locals = {@APILocals(name = "e", type = Exception.class)})
        private void saveMessage() {
            try {
                this.message = chatMessageService.save(this.message);
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        }

        @PublicAPI(from = "1.1.0",
                returns = @APIReturn(type = void.class),
                parameters = {@APIParameter(name = "isLast", type = boolean.class)})
        public void setLastMessage(boolean isLast) {
            this.isLast = isLast;
            if (detailsForm != null) {
                detailsForm.setLastMessage(isLast);
            }
        }

        @PublicAPI(from = "1.1.0",
                returns = @APIReturn(type = void.class),
                parameters = {@APIParameter(name = "frozen", type = boolean.class)})
        public void setFrozen(boolean frozen) {
            if (menuBtn != null) {
                menuBtn.setEnabled(!frozen);
            }
            if (infoBtn != null) {
                infoBtn.setEnabled(!frozen);
            }
        }

        @PublicAPI(from = "1.5.0",
                returns = @APIReturn(type = boolean.class))
        @Override
        public boolean isLast() {
            return isLast;
        }

        /**
         * Makes a note about the text selected in the part.
         */
        @PublicAPI(from = "1.5.0",
                returns = @APIReturn(type = void.class))
        @Override
        public void annotateSelection() {
            cardAnnotations.annotateSelection();
        }

        /**
         * Makes a note about the whole part.
         */
        @PublicAPI(from = "1.5.0",
                returns = @APIReturn(type = void.class))
        @Override
        public void annotatePart() {
            cardAnnotations.annotatePart();
        }

        /**
         * Has the model write the passage the author selected again.
         */
        @PublicAPI(from = "1.5.0",
                returns = @APIReturn(type = void.class))
        @Override
        public void redraftSelection() {
            cardAnnotations.redraftSelection();
        }

        /**
         * Gives the action the range of the text the author selected, see {@link CardAnnotations#withSelection}.
         */
        @PublicAPI(from = "1.7.0",
                returns = @APIReturn(type = void.class),
                parameters = {@APIParameter(name = "action", type = Consumer.class)})
        @Override
        public void withSelection(Consumer<int[]> action) {
            cardAnnotations.withSelection(action);
        }

        @PublicAPI(from = "1.5.0",
                returns = @APIReturn(type = void.class))
        @Override
        public void copySelection() {
            cardAnnotations.copySelection();
        }

        /**
         * Asks, then deletes the part: what followed it continues from its parent.
         */
        @PublicAPI(from = "1.5.0",
                returns = @APIReturn(type = void.class))
        @Override
        public void confirmDelete() {
            ConfirmDialog.show(loc.getValue(L.MSG_CONFIRM_DELETE), () -> {
                try {
                    chatMessageService.deleteNodeAndMigrateChildren(message, currentManuscript, false);

                    parent.refreshManuscript();
                    load(parent.getManuscript());
                } catch (Exception e) {
                    UIUtils.internalServerError(loc, e);
                }
            });
        }

        @PublicAPI(from = "1.1.0",
                returns = @APIReturn(type = boolean.class))
        public boolean isEditing() {
            return editing;
        }

        @PublicAPI(from = "1.1.0",
                returns = @APIReturn(type = void.class))
        @Override
        public void toggleEdit() {
            if (editing) {
                saveEdit();
            } else {
                editing = true;
                // created only while a part is edited: a text area measures its height in the browser as soon as it
                // is in the page, which makes a story of hundreds of parts freeze it
                responseTextArea = new TextArea();
                responseTextArea.setWidthFull();
                responseTextArea.setMinHeight("100px");
                responseTextArea.setValue(StringUtils.defaultString(message.getResponse()));
                addComponentAtIndex(indexOf(responseMarkdown) + 1, responseTextArea);
                responseMarkdown.setVisible(false);
                activity.editorOpened(responseTextArea.getElement());
            }
        }

        /**
         * Leaves the editor without saving: the part keeps the text it was last saved with. The author is asked first
         * when the text in the editor differs from it.
         */
        @PublicAPI(from = "1.5.0",
                returns = @APIReturn(type = void.class))
        @Override
        public void discardEdit() {
            if (!editing) {
                return;
            }
            if (StringUtils.defaultString(responseTextArea.getValue()).equals(StringUtils.defaultString(message.getResponse()))) {
                closeEditor();
            } else {
                ConfirmDialog.show(loc.getValue(M_L.MSG_CONFIRM_DISCARD_EDIT), this::closeEditor);
            }
        }

        @PublicAPI(from = "1.5.0",
                returns = @APIReturn(type = void.class))
        private void closeEditor() {
            if (!editing) {
                return;
            }
            activity.editorClosed(responseTextArea.getElement());
            remove(responseTextArea);
            responseTextArea = null;
            responseMarkdown.setVisible(true);
            editing = false;
        }

        /**
         * Saves the edit the author made. When the new text would make summaries outdated the author is asked first: back to
         * the editor, save anyway, or save and revalidate the summaries.
         */
        @PublicAPI(from = "1.7.0",
                returns = @APIReturn(type = void.class),
                locals = {@APILocals(name = "e", type = Exception.class)})
        @Override
        public void saveEdit() {
            if (!editing) {
                return;
            }
            try {
                int outdated = support.outdatedSummaries(currentManuscript, message, responseTextArea.getValue()).size();
                if (outdated == 0) {
                    autosaveAndSwapToMarkdown();
                    return;
                }
                OutdatedSummariesDialog.open(outdated, this::autosaveAndSwapToMarkdown, () -> {
                    revalidateSummariesOnSave = true;
                    autosaveAndSwapToMarkdown();
                });
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        }

        @PublicAPI(from = "1.1.0",
                returns = @APIReturn(type = void.class),
                locals = {@APILocals(name = "newResponse", type = String.class),
                        @APILocals(name = "e", type = Exception.class)})
        public void autosaveAndSwapToMarkdown() {
            if (editing) {
                try {
                    String newResponse = responseTextArea.getValue();
                    boolean revalidate = revalidateSummariesOnSave;
                    revalidateSummariesOnSave = false;
                    message = support.saveEditedResponse(currentManuscript, message, newResponse, revalidate);
                    // the passages of the annotations moved with the edit
                    annotationsChanged();
                    renderResponse();
                    activity.editorClosed(responseTextArea.getElement());
                    remove(responseTextArea);
                    responseTextArea = null;
                    responseMarkdown.setVisible(true);
                    editing = false;
                    updateMetrics(message);
                } catch (Exception e) {
                    UIUtils.internalServerError(loc, e);
                }
            }
        }

        @PublicAPI(from = "1.1.0",
                returns = @APIReturn(type = boolean.class))
        public boolean isReasoningOpened() {
            return reasoningDetails.isOpened();
        }

        @PublicAPI(from = "1.1.0",
                returns = @APIReturn(type = void.class),
                parameters = {@APIParameter(name = "opened", type = boolean.class)})
        public void setReasoningOpened(boolean opened) {
            if (opened) {
                reasoningDetails.setOpened(true);
                wasReasoningOpenedByGeneration = true;
            }
        }

        @PublicAPI(from = "1.1.0",
                returns = @APIReturn(type = void.class),
                parameters = {@APIParameter(name = "reasoningText", type = String.class)})
        public void updateReasoning(String reasoningText) {
            if (!wasReasoningOpenedByGeneration) {
                reasoningDetails.setOpened(true);
                wasReasoningOpenedByGeneration = true;
            }
            message.setResponseReasoning(reasoningText);
            reasoningMarkdown.setContent(StringUtils.defaultString(reasoningText));
        }

        @PublicAPI(from = "1.1.0",
                returns = @APIReturn(type = void.class),
                parameters = {@APIParameter(name = "responseText", type = String.class)})
        public void updateResponse(String responseText) {
            message.setResponse(responseText);
            renderResponse();
        }

        /**
         * Draws the response of the message, the places the search of the outline found and the passages of the annotations are
         * marked.
         */
        @PublicAPI(from = "1.5.0",
                returns = @APIReturn(type = void.class),
                locals = {@APILocals(name = "response", type = String.class),
                        @APILocals(name = "marks", type = List.class)})
        @Override
        public void renderResponse() {
            String response = StringUtils.defaultString(message.getResponse());
            List<TextMarkup.Mark> marks = new ArrayList<>();
            if (showGeneratedDiff) {
                marks.addAll(authorship.marks(message, response, generating));
            }
            marks.addAll(branchSearch.marks(message.getId(), response));
            if (!generating) {
                marks.addAll(annotations.marks(message, response));
            }
            responseMarkdown.setContent(TextMarkup.apply(response, marks));
            refreshAnnotationBadge();
        }

        /**
         * Opens the dialog that lets a model propose annotations for the part, see {@link AnnotateDialog}. The ones the author
         * accepts are marked in the text.
         */
        @PublicAPI(from = "1.5.0",
                returns = @APIReturn(type = void.class),
                locals = {@APILocals(name = "e", type = Exception.class)})
        @Override
        public void annotateWithAi() {
            try {
                currentManuscript = parent.refreshManuscript();
                AnnotateDialog.open(currentManuscript, message, () -> {
                    annotationsChanged();
                    renderResponse();
                });
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        }

        /**
         * Shows how many annotations of the part need a look.
         */
        @PublicAPI(from = "1.5.0",
                returns = @APIReturn(type = void.class))
        private void refreshAnnotationBadge() {
            if (cardAnnotations != null) {
                cardAnnotations.refresh(generating);
            }
        }

        @PublicAPI(from = "1.2.0",
                returns = @APIReturn(type = ChatMessage.class))
        @Override
        public ChatMessage getMessage() {
            return message;
        }

        @PublicAPI(from = "1.2.0",
                returns = @APIReturn(type = void.class),
                parameters = {@APIParameter(name = "msg", type = ChatMessage.class)})
        @Override
        public void restartStreaming(ChatMessage msg) {
            generating = true;
            updateReasoning("");
            updateResponse("");
            updateMetrics(msg);
            wasReasoningOpenedByGeneration = false;
        }

        @PublicAPI(from = "1.1.0",
                returns = @APIReturn(type = void.class),
                parameters = {@APIParameter(name = "msg", type = ChatMessage.class)})
        public void updateMetrics(ChatMessage msg) {
            metrics.update(message, msg);
        }

        @PublicAPI(from = "1.1.0",
                returns = @APIReturn(type = void.class),
                locals = {@APILocals(name = "dialog", type = TokenUsageDialog.class)})
        @Override
        public void showTokenUsage() {
            // null for parts generated before the breakdown was recorded, the dialog says so
            TokenUsageDialog dialog = new TokenUsageDialog(message.getTokenBreakdown());
            dialog.create();
            dialog.open();
        }

        @PublicAPI(from = "1.7.0",
                returns = @APIReturn(type = void.class),
                locals = {@APILocals(name = "dialog", type = LoreUsageDialog.class),
                        @APILocals(name = "e", type = Exception.class)})
        @Override
        public void showLoreUsage() {
            try {
                LoreUsageDialog dialog = new LoreUsageDialog(message);
                dialog.create();
                dialog.open();
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        }

        @PublicAPI(from = "1.5.0",
                returns = @APIReturn(type = void.class),
                locals = {@APILocals(name = "dialog", type = PromptDialog.class),
                        @APILocals(name = "e", type = Exception.class)})
        @Override
        public void showPrompt() {
            try {
                PromptDialog dialog = new PromptDialog(messagePromptService.getBuiltPrompt(message), loc);
                dialog.create();
                dialog.open();
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        }

        @PublicAPI(from = "1.6.0",
                returns = @APIReturn(type = void.class),
                locals = {@APILocals(name = "dialog", type = PromptComparisonDialog.class),
                        @APILocals(name = "e", type = Exception.class)})
        @Override
        public void comparePrompt() {
            try {
                PromptComparisonDialog dialog = new PromptComparisonDialog(message);
                dialog.create();
                dialog.open();
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        }
    }
}
