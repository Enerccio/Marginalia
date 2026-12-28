package com.github.enerccio.marginalia.ui.components;

import com.github.enerccio.marginalia.ui.dialogs.SillyTavernRenamesDialog;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.ui.widgets.ContentRatingSelect;
import com.github.enerccio.marginalia.ui.widgets.LoreSectionsBar;
import com.github.enerccio.marginalia.MarginaliaCssStyles;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.UIConstants;
import com.github.enerccio.marginalia.domain.collections.ActivationContext;
import com.github.enerccio.marginalia.domain.collections.FilteringMode;
import com.github.enerccio.marginalia.domain.collections.InsertionMode;
import com.github.enerccio.llm.commons.domain.model.BaseEntity;
import com.github.enerccio.marginalia.domain.model.impl.AgentRun;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.marginalia.domain.templates.LorebookTemplateData;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.marginalia.loc.MarginaliaLocalization;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.JavascriptLibrary;
import com.github.enerccio.llm.commons.ui.LLMInteract;
import com.github.enerccio.llm.commons.ui.Restorable;
import com.github.enerccio.llm.commons.ui.RestorableState;
import com.github.enerccio.marginalia.ui.dialogs.*;
import com.github.enerccio.llm.commons.ui.dialogs.*;
import com.github.enerccio.marginalia.ui.dialogs.search.LorebookSearchReplaceDialog;
import com.github.enerccio.marginalia.ui.widgets.*;
import com.github.enerccio.llm.commons.ui.widgets.*;
import com.github.enerccio.llm.commons.utils.MarkdownArchive;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.combobox.MultiSelectComboBox;
import com.vaadin.flow.component.contextmenu.ContextMenu;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.data.provider.ListDataProvider;
import com.vaadin.flow.data.renderer.ComponentRenderer;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.server.streams.DownloadResponse;
import com.vaadin.flow.server.streams.InMemoryUploadHandler;
import com.vaadin.flow.server.streams.InputStreamDownloadCallback;
import com.vaadin.flow.server.streams.InputStreamDownloadHandler;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

@Configurable
@Extendable
public class LorebookView extends VerticalLayout implements Restorable, LLMInteract {

    @Autowired
    private MarginaliaLocalization loc;

    @Autowired
    private LorebookService lorebookService;

    @Autowired
    private LorebookEntryService lorebookEntryService;

    @Autowired
    private TemplateService templateService;

    @Autowired
    private TokenizerService tokenizerService;

    @Autowired
    private AgentRunService agentRunService;

    @Autowired
    private TagRelationService tagRelationService;

    @PublicAPI(from = "1.1.0", type = Lorebook.class)
    private Lorebook currentLorebook;
    private boolean pinnedLorebook = false;

    private ComboBox<Lorebook> lorebookCombo;
    private Checkbox rootOnlyCheckbox;
    private Button addLorebookButton;
    private Button cloneLorebookButton;
    private Button deleteLorebookButton;
    private Button importLorebookButton;
    private Button tagLorebooksButton;
    private Button tagEntriesButton;
    private Button exportLorebookButton;
    private Button descriptionButton;

    private TextField lorebookNameField;
    private Checkbox lorebookEnabledCheckbox;
    private Checkbox lorebookSharedCheckbox;
    // one line under the header, the whole description is its tooltip
    private Span lorebookDescriptionLine;
    private MultiSelectComboBox<Lorebook> subLorebooksCombo;
    private TagMultiComboBox tagMultiComboBox;

    private Button addEntryButton;
    private Button editorButton;
    private Button searchReplaceButton;
    private Button massEditButton;
    private Button previewActivationButton;
    private Button deleteSelectedButton;
    private TextField entrySearchField;
    private ComboBox<String> entryTagFilter;
    private ComboBox<LorebookEntryFilter.Status> entryStatusFilter;
    private final LorebookEntryFilter entryFilter = new LorebookEntryFilter();
    private IntegerField scanDepthField;
    private IntegerField ownScanDepthField;

    // how explicit the lorebook is: models whose limit is lower do not get it
    private ComboBox<ContentRating> ratingSelect;
    private ListDataProvider<LorebookEntry> entryProvider;
    private Consumer<Lorebook> onOpenSubbook;
    private Button refreshButton;

    @PublicAPI(from = "1.1.0", type = Grid.class)
    private Grid<LorebookEntry> grid;
    private Span lorebookTokensSpan;
    private Span allTokensSpan;
    private Button countAllTokensButton;
    private HorizontalLayout tokensRow;

    private List<LorebookEntry> currentEntries = new ArrayList<>();
    private final LorebookTokens tokens = new LorebookTokens();

    // uuids of the entries whose details are opened, kept over reloading the entries
    private final Set<String> openEntries = new LinkedHashSet<>();
    private Runnable onStateChange;

    // what an agent that works on the book of the lorebook takes away: the lorebook is shown by the read only phone view
    private HorizontalLayout controlsRow;
    private HorizontalLayout entriesRow;
    private PhoneLorebookView lockedView;
    private final List<Component> hiddenByLock = new ArrayList<>();

    public LorebookView() {
        this(null);
    }

    public LorebookView(boolean pinnedLorebook) {
        this(null, pinnedLorebook);
    }

    public LorebookView(Lorebook lorebook) {
        this(lorebook, lorebook != null);
    }

    public LorebookView(Lorebook lorebook, boolean pinnedLorebook) {
        if (lorebook != null) {
            this.currentLorebook = lorebook;
        }
        this.pinnedLorebook = pinnedLorebook;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = Component.class),
            locals = {@APILocals(name = "controlsLayout", type = HorizontalLayout.class),
                    @APILocals(name = "importMenu", type = ContextMenu.class),
                    @APILocals(name = "exportMenu", type = ContextMenu.class),
                    @APILocals(name = "lorebookHeaderLayout", type = HorizontalLayout.class)})
    public Component create() throws Exception {
        setSizeFull();
        setPadding(false);
        setSpacing(false);
        addClassName(MarginaliaCssStyles.LOREBOOK_VIEW);

        HorizontalLayout controlsLayout = new HorizontalLayout();
        controlsLayout.setWidthFull();
        controlsLayout.setAlignItems(FlexComponent.Alignment.CENTER);

        lorebookCombo = new ComboBox<>(loc.getValue(M_L.LABEL_LOREBOOK));
        lorebookCombo.setItemLabelGenerator(Lorebook::getName);
        lorebookCombo.setWidth("280px");
        lorebookCombo.setVisible(!pinnedLorebook);
        lorebookCombo.addValueChangeListener(event -> {
            if (event.isFromClient()) {
                currentLorebook = event.getValue();
                openEntries.clear();
                updateSelectedLorebook();
                fireStateChanged();
            }
        });

        rootOnlyCheckbox = new Checkbox(loc.getValue(M_L.LABEL_ONLY_ROOT_LOREBOOKS));
        rootOnlyCheckbox.setVisible(!pinnedLorebook);
        rootOnlyCheckbox.addValueChangeListener(event -> {
            if (event.isFromClient()) {
                loadLorebooks();
                fireStateChanged();
            }
        });

        addLorebookButton = new Button(loc.getValue(M_L.LABEL_ADD_LOREBOOK), Solid.PLUS_CIRCLE.create(),event -> createNewLorebook());
        addLorebookButton.setThemeName("primary");
        addLorebookButton.setVisible(!pinnedLorebook);

        cloneLorebookButton = new Button(Solid.CLONE.create(), event -> cloneCurrentLorebook());
        cloneLorebookButton.setTooltipText(loc.getValue(M_L.LABEL_CLONE_LOREBOOK));
        cloneLorebookButton.setVisible(!pinnedLorebook);

        deleteLorebookButton = new Button(loc.getValue(M_L.LABEL_DELETE_LOREBOOK), Solid.TRASH.create(), event -> deleteCurrentLorebook());
        deleteLorebookButton.setThemeName("error");
        deleteLorebookButton.setVisible(!pinnedLorebook);

        importLorebookButton = new Button(Solid.FILE_IMPORT.create());
        importLorebookButton.setVisible(!pinnedLorebook);

        ContextMenu importMenu = new ContextMenu();
        importMenu.setTarget(importLorebookButton);
        importMenu.setOpenOnClick(true);
        importMenu.addItem(loc.getValue(M_L.LABEL_IMPORT_LOREBOOK), event ->
                openImportDialog(loc.getValue(M_L.LABEL_IMPORT_LOREBOOK), lorebookService::importLorebook));
        importMenu.addItem(loc.getValue(M_L.LABEL_IMPORT_FROM_SILLYTAVERN), event ->
                openImportDialog(loc.getValue(M_L.LABEL_IMPORT_FROM_SILLYTAVERN), (json, name) -> {
                    // the names to change come before the import
                    SillyTavernRenamesDialog.show(json, name, this::showImported);
                    return null;
                }));
        importMenu.addItem(loc.getValue(M_L.LABEL_IMPORT_FROM_ARCHIVE), event -> openArchiveImportDialog());
        importMenu.addItem(loc.getValue(M_L.LABEL_IMPORT_FROM_OTHER_USER), event -> openImportFromOtherUser());

        exportLorebookButton = new Button(Solid.FILE_EXPORT.create());
        exportLorebookButton.setTooltipText(loc.getValue(M_L.LABEL_EXPORT_LOREBOOK));

        ContextMenu exportMenu = new ContextMenu();
        exportMenu.setTarget(exportLorebookButton);
        exportMenu.setOpenOnClick(true);
        exportMenu.addItem(createExportLink(loc.getValue(M_L.LABEL_EXPORT_LOREBOOK), lorebookService::exportLorebook));
        exportMenu.addItem(createExportLink(loc.getValue(M_L.LABEL_EXPORT_TO_SILLYTAVERN), lorebookService::exportToSillytavern));
        exportMenu.addItem(loc.getValue(M_L.LABEL_EXPORT_TO_MARKDOWN), event -> openMarkdownExport());

        tagLorebooksButton = new Button(Solid.TAGS.create(), event -> openTagDialog(false));
        tagLorebooksButton.setTooltipText(loc.getValue(M_L.LABEL_TAG_LOREBOOKS));
        tagLorebooksButton.setVisible(!pinnedLorebook);

        descriptionButton = new Button(Solid.ALIGN_LEFT.create(), event -> editDescription());
        descriptionButton.setTooltipText(loc.getValue(M_L.LABEL_EDIT_DESCRIPTION));

        tagEntriesButton = new Button(Solid.TAGS.create(), event -> openTagDialog(true));
        tagEntriesButton.setTooltipText(loc.getValue(M_L.LABEL_TAG_ENTRIES));

        addEntryButton = new Button(loc.getValue(M_L.LABEL_ADD_ENTRY), Solid.PLUS_CIRCLE.create(), event -> createNewEntry());
        addEntryButton.setThemeName("primary");

        editorButton = new Button(loc.getValue(M_L.LABEL_FULL_SCREEN_EDITOR), Solid.EXPAND_ALT.create(), event -> openEditor());

        searchReplaceButton = new Button(loc.getValue(M_L.LABEL_SEARCH_AND_REPLACE), Solid.EXCHANGE_ALT.create(), event -> openSearchReplaceDialog());

        massEditButton = new Button(loc.getValue(M_L.LABEL_MASS_EDIT), Solid.TABLE.create(), event -> openMassEditDialog());

        previewActivationButton = new Button(loc.getValue(M_L.LABEL_PREVIEW_ACTIVATION), Solid.EYE.create(), event -> openActivationPreview());

        deleteSelectedButton = new Button(loc.getValue(L.LABEL_DELETE_SELECTED), Solid.TRASH.create(), event -> deleteSelectedEntries());
        deleteSelectedButton.setThemeName("error");
        deleteSelectedButton.setVisible(false);

        entrySearchField = new TextField();
        entrySearchField.setPlaceholder(loc.getValue(M_L.LABEL_SEARCH));
        entrySearchField.setPrefixComponent(Solid.SEARCH.create());
        entrySearchField.setClearButtonVisible(true);
        entrySearchField.setValueChangeMode(ValueChangeMode.LAZY);
        entrySearchField.addValueChangeListener(event -> applyEntrySearch());

        entryTagFilter = LorebookEntryFilter.createTagBox(loc);
        entryTagFilter.setWidth("180px");
        entryTagFilter.addValueChangeListener(event -> applyEntrySearch());

        entryStatusFilter = LorebookEntryFilter.createStatusBox(loc);
        entryStatusFilter.setWidth("160px");
        entryStatusFilter.addValueChangeListener(event -> applyEntrySearch());

        refreshButton = new Button(loc.getValue(L.LABEL_REFRESH), Solid.REFRESH.create(), event -> {
            try {
                refreshEntries();
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        });

        controlsLayout.add(lorebookCombo, rootOnlyCheckbox, addLorebookButton, cloneLorebookButton, deleteLorebookButton, importLorebookButton, exportLorebookButton, tagLorebooksButton, descriptionButton);
        controlsLayout.setAlignItems(Alignment.END);
        // the buttons are many: in a narrow window (a book, a small screen) they go to the next line instead of off the edge
        controlsLayout.setWrap(true);

        // what is done with the entries of the selected lorebook is a row of its own, apart from what is done with the lorebooks
        entriesRow = new HorizontalLayout(addEntryButton, editorButton, searchReplaceButton, massEditButton, tagEntriesButton, previewActivationButton, refreshButton, entrySearchField, entryTagFilter, entryStatusFilter, deleteSelectedButton);
        entriesRow.setWidthFull();
        entriesRow.setAlignItems(Alignment.END);
        entriesRow.setWrap(true);

        HorizontalLayout lorebookHeaderLayout = new HorizontalLayout();
        lorebookHeaderLayout.setWidthFull();
        // wraps on a narrow screen: a row that can't shrink would widen the whole section past the window, the grid under it
        // with it, and the page would clip the grid instead of letting it scroll
        lorebookHeaderLayout.setWrap(true);
        lorebookHeaderLayout.setAlignItems(FlexComponent.Alignment.BASELINE);

        lorebookNameField = new TextField(loc.getValue(L.LABEL_NAME));
        // grows with the row (setFlexGrow below), shares a line with the others when the row wraps
        lorebookNameField.setWidth("12em");
        lorebookNameField.addValueChangeListener(e -> {
            if (currentLorebook != null && e.isFromClient()) {
                try {
                    if (StringUtils.isBlank(e.getValue())) {
                        lorebookNameField.setInvalid(true);
                        lorebookNameField.setErrorMessage(loc.getValue(M_L.ERROR_NAME_CANT_BE_EMPTY));
                    } else {
                        lorebookNameField.setInvalid(false);
                        lorebookNameField.setErrorMessage("");
                        currentLorebook.setName(e.getValue());
                        lorebookService.save(currentLorebook);
                        if (!pinnedLorebook) {
                            loadLorebooks();
                            lorebookCombo.setValue(currentLorebook);
                        }
                    }
                } catch (Exception ex) {
                    UIUtils.internalServerError(loc, ex);
                }
            }
        });

        subLorebooksCombo = new MultiSelectComboBox<>(loc.getValue(M_L.LABEL_SUB_LOREBOOKS));
        subLorebooksCombo.setItemLabelGenerator(Lorebook::getName);
        // grows with the row (setFlexGrow below), shares a line with the others when the row wraps
        subLorebooksCombo.setWidth("12em");
        subLorebooksCombo.addValueChangeListener(e -> {
            if (currentLorebook != null && e.isFromClient()) {
                Set<Lorebook> newSelection = e.getValue();
                try {
                    currentLorebook = lorebookService.setSubbooks(currentLorebook, newSelection);
                } catch (LorebookCycleException ex) {
                    Notification.warning(loc.getValue(M_L.MSG_CYCLE_DETECTED));
                    subLorebooksCombo.setValue(e.getOldValue() != null ? e.getOldValue() : Collections.emptySet());
                } catch (Exception ex) {
                    UIUtils.internalServerError(loc, ex);
                }
            }
        });

        // a click on a chip of a subbook opens that lorebook
        subLorebooksCombo.getElement().addEventListener("chip-click", e -> {
            String label = e.getEventData().get("event.detail.label").asText();
            subLorebooksCombo.getValue().stream()
                    .filter(l -> Objects.equals(l.getName(), label))
                    .findFirst()
                    .ifPresent(this::openSubbook);
        }).addEventData("event.detail.label");
        subLorebooksCombo.addClassName(CssStyles.CLICKABLE_CHIPS);
        JavascriptLibrary.fireChipClickEvent(subLorebooksCombo.getElement());

        tagMultiComboBox = new TagMultiComboBox(loc.getValue(M_L.LABEL_TAGS));
        // grows with the row (setFlexGrow below), shares a line with the others when the row wraps
        tagMultiComboBox.setWidth("12em");

        lorebookEnabledCheckbox = new Checkbox(loc.getValue(M_L.LABEL_ENABLED));
        lorebookEnabledCheckbox.addValueChangeListener(e -> {
            if (currentLorebook != null && e.isFromClient()) {
                try {
                    currentLorebook.setEnabled(Boolean.TRUE.equals(e.getValue()));
                    lorebookService.save(currentLorebook);
                } catch (Exception ex) {
                    UIUtils.internalServerError(loc, ex);
                }
            }
        });

        lorebookSharedCheckbox = new Checkbox(loc.getValue(L.LABEL_SHARE_WITH_OTHER_USERS));
        UIUtils.addTooltip(lorebookSharedCheckbox, loc.getValue(M_L.HELP_LOREBOOK_SHARED));
        lorebookSharedCheckbox.addValueChangeListener(e -> {
            if (currentLorebook != null && e.isFromClient()) {
                changeShared(Boolean.TRUE.equals(e.getValue()));
            }
        });

        scanDepthField = new IntegerField(loc.getValue(M_L.LABEL_SCAN_DEPTH));
        scanDepthField.setMin(0);
        scanDepthField.setMax(LorebookActivationService.MAX_SCAN_DEPTH);
        scanDepthField.setStepButtonsVisible(true);
        scanDepthField.setWidth("120px");
        UIUtils.addTooltip(scanDepthField, loc.getValue(M_L.HELP_SCAN_DEPTH));
        scanDepthField.addValueChangeListener(e -> {
            if (currentLorebook != null && e.isFromClient() && e.getValue() != null) {
                try {
                    currentLorebook.setScanDepth(Math.max(0, Math.min(LorebookActivationService.MAX_SCAN_DEPTH, e.getValue())));
                    currentLorebook = lorebookService.save(currentLorebook);
                } catch (Exception ex) {
                    UIUtils.internalServerError(loc, ex);
                }
            }
        });

        // empty = the scan depth of the lorebook the book uses; only counts while this lorebook is a sub lorebook of another
        ownScanDepthField = new IntegerField(loc.getValue(M_L.LABEL_OWN_SCAN_DEPTH));
        ownScanDepthField.setMin(0);
        ownScanDepthField.setMax(LorebookActivationService.MAX_SCAN_DEPTH);
        ownScanDepthField.setStepButtonsVisible(true);
        ownScanDepthField.setClearButtonVisible(true);
        ownScanDepthField.setWidth("150px");
        UIUtils.addTooltip(ownScanDepthField, loc.getValue(M_L.HELP_OWN_SCAN_DEPTH));
        ownScanDepthField.addValueChangeListener(e -> {
            if (currentLorebook != null && e.isFromClient()) {
                try {
                    currentLorebook.setOwnScanDepth(e.getValue() == null ? null
                            : Math.max(0, Math.min(LorebookActivationService.MAX_SCAN_DEPTH, e.getValue())));
                    currentLorebook = lorebookService.save(currentLorebook);
                } catch (Exception ex) {
                    UIUtils.internalServerError(loc, ex);
                }
            }
        });

        ratingSelect = ContentRatingSelect.forLorebook(loc);
        ratingSelect.setWidth("150px");
        UIUtils.addTooltip(ratingSelect, loc.getValue(M_L.HELP_LOREBOOK_CONTENT_RATING));
        ratingSelect.addValueChangeListener(e -> {
            if (currentLorebook != null && e.isFromClient()) {
                try {
                    currentLorebook.setRating(e.getValue());
                    currentLorebook = lorebookService.save(currentLorebook);
                } catch (Exception ex) {
                    UIUtils.internalServerError(loc, ex);
                }
            }
        });

        lorebookHeaderLayout.add(lorebookNameField, subLorebooksCombo, tagMultiComboBox, scanDepthField, ownScanDepthField, ratingSelect, lorebookEnabledCheckbox, lorebookSharedCheckbox);
        lorebookHeaderLayout.setFlexGrow(1, lorebookNameField);
        lorebookHeaderLayout.setFlexGrow(1, subLorebooksCombo);
        lorebookHeaderLayout.setFlexGrow(1, tagMultiComboBox);

        lorebookDescriptionLine = new Span();
        lorebookDescriptionLine.addClassNames(CssStyles.CLIPPED_LINE, CssStyles.TEXT_SECONDARY);
        lorebookDescriptionLine.setVisible(false);

        lorebookTokensSpan = createTokensSpan();
        allTokensSpan = createTokensSpan();
        countAllTokensButton = new Button(loc.getValue(M_L.LABEL_COUNT_TOKENS_WITH_SUBBOOKS), event -> countTokensWithSubbooks());
        countAllTokensButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE, ButtonVariant.LUMO_SMALL);
        tokensRow = new HorizontalLayout(lorebookTokensSpan, countAllTokensButton, allTokensSpan);
        tokensRow.setAlignItems(Alignment.BASELINE);
        tokensRow.setPadding(false);

        setupGrid();

        add(controlsLayout, entriesRow, lorebookHeaderLayout, lorebookDescriptionLine, tokensRow, grid);
        setFlexGrow(1, grid);
        controlsRow = controlsLayout;

        refresh();

        return this;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = String.class),
            locals = {@APILocals(name = "name", type = String.class)})
    private String getExportFileName() {
        String name = currentLorebook != null ? StringUtils.defaultIfBlank(currentLorebook.getName(), "lorebook") : "lorebook";
        return name.replaceAll("[\\\\/:*?\"<>|]", "_") + ".json";
    }

    @FunctionalInterface
    private interface LorebookExporter {
        String export(Lorebook lorebook) throws Exception;
    }

    @PublicAPI(from = "1.5.0",
            returns = @APIReturn(type = Anchor.class),
            parameters = {@APIParameter(name = "text", type = String.class),
                    @APIParameter(name = "exporter", type = LorebookExporter.class)},
            locals = {@APILocals(name = "link", type = Anchor.class)})
    private Anchor createExportLink(String text, LorebookExporter exporter) {
        Anchor link = new Anchor(new InputStreamDownloadHandler((InputStreamDownloadCallback) downloadEvent -> {
            try {
                byte[] data = exporter.export(currentLorebook).getBytes(StandardCharsets.UTF_8);
                return new DownloadResponse(new ByteArrayInputStream(data),
                        getExportFileName(), "application/json", data.length);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }), text);
        link.getElement().setAttribute("download", true);
        return link;
    }

    /**
     * Asks what goes into the Markdown file of the lorebook and downloads it.
     */
    @PublicAPI(from = "1.14.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "e", type = Exception.class)})
    private void openMarkdownExport() {
        try {
            new LorebookMarkdownExportDialog(loc, lorebookService, currentLorebook).open();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    @FunctionalInterface
    private interface LorebookImporter {
        Lorebook importLorebook(String json, String name) throws Exception;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "title", type = String.class),
                    @APIParameter(name = "importer", type = LorebookView.LorebookImporter.class)},
            locals = {@APILocals(name = "dialog", type = Dialog.class),
                    @APILocals(name = "handler", type = InMemoryUploadHandler.class),
                    @APILocals(name = "upload", type = Upload.class),
                    @APILocals(name = "cancelButton", type = Button.class),
                    @APILocals(name = "dialogLayout", type = VerticalLayout.class)})
    private void openImportDialog(String title, LorebookImporter importer) {
        Dialog dialog = new Dialog();
        dialog.setHeaderTitle(title);
        dialog.setWidth("450px");

        InMemoryUploadHandler handler = new InMemoryUploadHandler((metadata, data) -> {
            try (InputStream inputStream = new ByteArrayInputStream(data)) {
                String jsonContent = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
                String fileName = metadata.fileName();
                if (fileName.endsWith(".json")) {
                    fileName = fileName.substring(0, fileName.length() - 5);
                }

                Lorebook importedLorebook = importer.importLorebook(jsonContent, fileName);
                dialog.close();
                if (importedLorebook != null) {
                    showImported(importedLorebook);
                }
            } catch (IllegalArgumentException | JsonParseException e) {
                Notification.warning(loc.getValue(M_L.MSG_INVALID_LOREBOOK_FILE));
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        });

        Upload upload = new Upload(handler);
        upload.setAcceptedMimeTypes("application/json");
        Button cancelButton = new Button(loc.getValue(L.LABEL_CANCEL), event -> dialog.close());
        VerticalLayout dialogLayout = new VerticalLayout(upload);
        dialogLayout.setPadding(true);

        dialog.add(dialogLayout);
        dialog.getFooter().add(cancelButton);
        dialog.open();
    }

    /**
     * Asks for a zip archive of {@code .md} files, shows the names the entries would get to change, and makes a lorebook of
     * it, see {@link ArchiveImportService#importLorebook}.
     */
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class))
    private void openArchiveImportDialog() {
        ArchiveUploadDialog.show(loc.getValue(M_L.LABEL_IMPORT_FROM_ARCHIVE), loc.getValue(M_L.MSG_IMPORT_FROM_ARCHIVE),
                (archive, fileName) -> {
                    MarkdownArchive.Content content = MarkdownArchive.read(archive);
                    ArchiveEntryNamesDialog.show(content, names ->
                            new ArchiveImportRunner().importLorebook(content, fileName, names, imported -> {
                                if (imported != null) {
                                    showImported(imported);
                                } else {
                                    loadLorebooks();
                                }
                            }));
                });
    }

    /**
     * Shows what the lorebooks of the other users share, to import a copy of one of them.
     */
    @PublicAPI(from = "1.7.0",
            returns = @APIReturn(type = void.class))
    private void openImportFromOtherUser() {
        SharedImportDialog.forLorebooks(loc, lorebookService, this::showImported).open();
    }

    /**
     * Shares the lorebook or stops sharing it. Sharing a lorebook with sub lorebooks that are not shared asks first whether to
     * share them too (others only get the sub lorebooks that are shared); the box stays unchecked until it is answered, and
     * stays so when the question is cancelled.
     */
    @PublicAPI(from = "1.7.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "shared", type = boolean.class)},
            locals = {@APILocals(name = "unshared", type = List.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void changeShared(boolean shared) {
        try {
            if (!shared) {
                currentLorebook.setShared(false);
                currentLorebook = lorebookService.save(currentLorebook);
                return;
            }
            List<Lorebook> unshared = lorebookService.findUnsharedSubbooks(currentLorebook);
            if (unshared.isEmpty()) {
                shareLorebook(false);
                return;
            }
            lorebookSharedCheckbox.setValue(false);
            ConfirmDialog.show(String.format(loc.getValue(M_L.MSG_SHARE_SUB_LOREBOOKS), unshared.size()),
                    () -> shareLorebook(true), () -> shareLorebook(false), true);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /**
     * Shares the lorebook, and the sub lorebooks that are not shared yet when asked.
     */
    @PublicAPI(from = "1.7.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "withSubbooks", type = boolean.class)},
            locals = {@APILocals(name = "e", type = Exception.class)})
    private void shareLorebook(boolean withSubbooks) {
        try {
            currentLorebook = lorebookService.share(currentLorebook, withSubbooks);
            lorebookSharedCheckbox.setValue(true);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /**
     * Asks for the description of the lorebook.
     */
    @PublicAPI(from = "1.7.0",
            returns = @APIReturn(type = void.class))
    private void editDescription() {
        if (currentLorebook == null) {
            return;
        }
        DescriptionDialog.show(loc, loc.getValue(M_L.LABEL_EDIT_DESCRIPTION), currentLorebook.getDescription(), text -> {
            try {
                currentLorebook.setDescription(StringUtils.trimToNull(text));
                currentLorebook = lorebookService.save(currentLorebook);
                showDescription();
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        });
    }

    /**
     * The description of the lorebook on one line under its header, hidden when it has none.
     */
    @PublicAPI(from = "1.7.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "description", type = String.class)})
    private void showDescription() {
        String description = currentLorebook == null ? null : StringUtils.trimToNull(currentLorebook.getDescription());
        lorebookDescriptionLine.setText(description == null ? "" : description);
        lorebookDescriptionLine.getElement().setAttribute("title", description == null ? "" : description);
        lorebookDescriptionLine.setVisible(description != null);
    }

    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "importedLorebook", type = Lorebook.class)})
    private void showImported(Lorebook importedLorebook) {
        this.currentLorebook = importedLorebook;
        if (!pinnedLorebook) {
            loadLorebooks();
        } else {
            updateSelectedLorebook();
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class))
    private void setupGrid() {
        grid = new Grid<>(LorebookEntry.class, false);
        grid.setSizeFull();
        grid.addClassName(MarginaliaCssStyles.LOREBOOK_ENTRIES);
        // the name and the tags keep a width they fit in and can be resized: on a narrow screen the grid scrolls sideways
        // instead of squeezing them
        // the buttons of the rows are the only way to open details, so that openEntries knows about all of them
        grid.setDetailsVisibleOnClick(false);
        grid.setSelectionMode(Grid.SelectionMode.MULTI);
        grid.addSelectionListener(event -> updateDeleteSelectedButton());

        grid.addComponentColumn(entry -> {
            Checkbox cb = new Checkbox(entry.isEnabled());
            cb.addValueChangeListener(e -> {
                if (e.isFromClient()) {
                    entry.setEnabled(Boolean.TRUE.equals(e.getValue()));
                    saveEntry(entry);
                    updateLorebookTokens();
                }
            });
            return cb;
        }).setHeader("").setFlexGrow(0).setWidth(UIConstants.TOOL_COLUMN_SIZE);

        grid.addComponentColumn(entry -> {
            TextField tf = new TextField();
            tf.setWidthFull();
            tf.setValue(StringUtils.defaultString(entry.getName()));
            tf.addValueChangeListener(e -> {
                if (e.isFromClient()) {
                    entry.setName(e.getValue());
                    saveEntry(entry);
                }
            });
            return tf;
        }).setHeader(loc.getValue(M_L.LABEL_ENTRY_NAME)).setWidth("14em").setFlexGrow(2).setResizable(true);

        grid.addComponentColumn(entry -> {
            IntegerField orderField = new IntegerField();
            orderField.setWidth("100px");
            orderField.setValue(entry.getOrder());
            orderField.addValueChangeListener(e -> {
                if (e.isFromClient() && e.getValue() != null) {
                    entry.setOrder(e.getValue());
                    saveEntry(entry);
                }
            });
            return orderField;
        }).setHeader(loc.getValue(M_L.LABEL_ORDER)).setFlexGrow(0).setWidth(UIConstants.TOOL_COLUMN_SIZE_LARGE);

        grid.addComponentColumn(entry -> {
            TagMultiComboBox tagCombo = new TagMultiComboBox();
            tagCombo.setWidthFull();
            tagCombo.setForEntity(entry);
            return tagCombo;
        }).setHeader(loc.getValue(M_L.LABEL_TAGS)).setWidth("14em").setFlexGrow(2).setResizable(true);

        grid.addComponentColumn(entry -> {
            HorizontalLayout actions = new HorizontalLayout();
            actions.setSpacing(true);

            Button toggleDetails = new Button((grid.isDetailsVisible(entry) ? Solid.ANGLE_UP : Solid.ANGLE_DOWN).create(), event -> {
                boolean isVisible = grid.isDetailsVisible(entry);
                grid.setDetailsVisible(entry, !isVisible);
                event.getSource().setIcon(!isVisible ? Solid.ANGLE_UP.create() : Solid.ANGLE_DOWN.create());
                if (isVisible) {
                    openEntries.remove(entry.getUuid());
                } else {
                    openEntries.add(entry.getUuid());
                }
                fireStateChanged();
            });
            toggleDetails.setThemeName("tertiary");

            Button deleteBtn = new Button(Solid.TRASH.create(), event -> {
                ConfirmDialog.show(loc.getValue(L.MSG_CONFIRM_DELETE), () -> {
                    try {
                        lorebookEntryService.delete(entry, false);
                        refreshEntries();
                    } catch (Exception ex) {
                        UIUtils.internalServerError(loc, ex);
                    }
                });
            });
            deleteBtn.setThemeName("error tertiary");

            Button fullScreen = new Button(Solid.EXPAND_ALT.create(), event -> openEditorOn(entry));
            fullScreen.setThemeName("tertiary");
            fullScreen.setTooltipText(loc.getValue(M_L.LABEL_OPEN_IN_FULL_SCREEN_EDITOR));
            fullScreen.setAriaLabel(loc.getValue(M_L.LABEL_OPEN_IN_FULL_SCREEN_EDITOR));

            actions.add(toggleDetails, fullScreen, deleteBtn);
            return actions;
        }).setHeader("").setFlexGrow(0).setWidth("180px"); // three buttons (details, full screen, delete) and their spacing

        grid.setItemDetailsRenderer(new ComponentRenderer<>(this::createEntryDetailLayout));
    }

    @PublicAPI(from = "1.14.0",
            returns = @APIReturn(type = Component.class),
            parameters = {@APIParameter(name = "entry", type = LorebookEntry.class)},
            locals = {@APILocals(name = "detailsLayout", type = VerticalLayout.class),
                    @APILocals(name = "sectionsBar", type = LoreSectionsBar.class),
                    @APILocals(name = "payloadField", type = TextAreaPopoverComponent.class),
                    @APILocals(name = "payloadTokensSpan", type = Span.class),
                    @APILocals(name = "shortVersion", type = ShortVersionEditor.class),
                    @APILocals(name = "entryRatingSelect", type = ComboBox.class),
                    @APILocals(name = "settingsForm", type = FormLayout.class),
                    @APILocals(name = "filteringModeCombo", type = ComboBox.class),
                    @APILocals(name = "filteringField", type = TextField.class),
                    @APILocals(name = "insertionModeCombo", type = ComboBox.class),
                    @APILocals(name = "negativeTagCombo", type = TagMultiComboBox.class),
                    @APILocals(name = "activationPartsField", type = IntegerField.class),
                    @APILocals(name = "activationContextCombo", type = ComboBox.class),
                    @APILocals(name = "fromMessageField", type = IntegerField.class),
                    @APILocals(name = "toMessageField", type = IntegerField.class),
                    @APILocals(name = "conditionField", type = TextArea.class),
                    @APILocals(name = "preventRecursionCheckbox", type = Checkbox.class),
                    @APILocals(name = "recursionOnlyCheckbox", type = Checkbox.class),
                    @APILocals(name = "activationSummariesCheckbox", type = Checkbox.class),
                    @APILocals(name = "commentField", type = TextArea.class)})
    public Component createEntryDetailLayout(LorebookEntry entry) {
        VerticalLayout detailsLayout = new VerticalLayout();
        detailsLayout.setWidthFull();
        detailsLayout.setPadding(false);
        detailsLayout.setSpacing(false);
        detailsLayout.getThemeList().add("spacing-xs");
        detailsLayout.addClassName(CssStyles.SUBTLE_BOX);

        // the sections of the content: the field below edits the open one
        LoreSectionsBar sectionsBar = new LoreSectionsBar(loc);
        sectionsBar.setSections(entry.getSections(), null);

        TextAreaPopoverComponent payloadField = new TextAreaPopoverComponent(loc.getValue(M_L.LABEL_CONTENT));
        payloadField.setWidthFull();
        ResizableTextArea.install(loc, payloadField, "160px");
        payloadField.setValue(LoreSectionsBar.textOf(entry, sectionsBar.getSelected()));
        payloadField.setPopoverContent(TemplateHints.create(loc, payloadField, payloadField.getPopover(), LorebookTemplateData.class, null));
        validatePayload(payloadField);

        Span payloadTokensSpan = createTokensSpan();
        payloadTokensSpan.setText(formatTokens(tokensOf(entry)));

        ShortVersionEditor shortVersion = new ShortVersionEditor(entry, tokens, new ShortVersionEditor.Saver() {
            @Override
            public <T> boolean save(Function<LorebookEntry, T> getter, BiConsumer<LorebookEntry, T> setter, T value, boolean guarded) {
                setter.accept(entry, value);
                saveEntry(entry);
                return true;
            }
        }).create();

        payloadField.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                // invalid templates are still saved (user may be in the middle of editing), generation uses them as plain text
                validatePayload(payloadField);
                String section = sectionsBar.getSelected();
                LoreSectionsBar.setText(entry, section, e.getValue());
                saveEntry(entry);
                // the bar's copy gets what the entry holds now (an extension may keep the typed text elsewhere)
                sectionsBar.setSelectedContent(LoreSectionsBar.textOf(entry, section));
                payloadTokensSpan.setText(formatTokens(recountEntry(entry)));
                shortVersion.refreshState();
                updateLorebookTokens();
            }
        });
        sectionsBar.onSelect(name -> {
            payloadField.setValue(LoreSectionsBar.textOf(entry, name));
            validatePayload(payloadField);
        });
        // a section added, renamed, rated, moved or deleted: the whole list is saved (the texts in it are the entry's)
        sectionsBar.onChange(list -> {
            entry.setSections(list.copy());
            saveEntry(entry);
            payloadTokensSpan.setText(formatTokens(recountEntry(entry)));
            shortVersion.refreshState();
            updateLorebookTokens();
        });

        ComboBox<ContentRating> entryRatingSelect = ContentRatingSelect.forLorebook(loc);
        entryRatingSelect.setWidthFull();
        entryRatingSelect.setValue(entry.getRating() == null ? ContentRating.GENERAL : entry.getRating());
        UIUtils.addTooltip(entryRatingSelect, loc.getValue(M_L.HELP_LORE_ENTRY_RATING));
        entryRatingSelect.addValueChangeListener(e -> {
            if (e.isFromClient() && e.getValue() != null) {
                entry.setRating(e.getValue() == ContentRating.GENERAL ? null : e.getValue());
                saveEntry(entry);
            }
        });

        FormLayout settingsForm = new FormLayout();
        settingsForm.setResponsiveSteps(new ResponsiveStep("400px", 2), new ResponsiveStep("800px", 4));
        settingsForm.setWidthFull();

        ComboBox<FilteringMode> filteringModeCombo = new ComboBox<>(loc.getValue(M_L.LABEL_FILTERING_MODE));
        filteringModeCombo.setItems(FilteringMode.values());
        filteringModeCombo.setItemLabelGenerator(mode -> loc.getValue(loc.getFilteringMode(mode)));
        filteringModeCombo.setValue(entry.getFilteringMode());
        filteringModeCombo.setWidthFull();
        filteringModeCombo.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                entry.setFilteringMode(e.getValue());
                saveEntry(entry);
            }
        });

        TextField filteringField = new TextField(loc.getValue(M_L.LABEL_FILTERING));
        filteringField.setWidthFull();
        filteringField.setValue(StringUtils.defaultString(entry.getFiltering()));
        filteringField.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                entry.setFiltering(e.getValue());
                saveEntry(entry);
            }
        });

        ComboBox<InsertionMode> insertionModeCombo = new ComboBox<>(loc.getValue(M_L.LABEL_INSERTION_MODE));
        insertionModeCombo.setItems(InsertionMode.values());
        insertionModeCombo.setItemLabelGenerator(mode -> loc.getValue(loc.getInsertionMode(mode)));
        insertionModeCombo.setValue(entry.getInsertionMode());
        insertionModeCombo.setWidthFull();
        insertionModeCombo.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                entry.setInsertionMode(e.getValue());
                saveEntry(entry);
            }
        });

        TagMultiComboBox negativeTagCombo = new TagMultiComboBox(loc.getValue(M_L.LABEL_NEGATIVE_TAGS), true);
        negativeTagCombo.setWidthFull();
        negativeTagCombo.setForEntity(entry, true);

        IntegerField activationPartsField = new IntegerField(loc.getValue(M_L.LABEL_PARTS));
        activationPartsField.setWidthFull();
        activationPartsField.setMin(1);
        activationPartsField.setStepButtonsVisible(true);
        activationPartsField.setValue(entry.getActivationParts());
        activationPartsField.setVisible(entry.getActivationContext() == ActivationContext.INCLUDE_PARTS);
        UIUtils.addTooltip(activationPartsField, loc.getValue(M_L.HELP_ACTIVATION_PARTS));
        activationPartsField.addValueChangeListener(e -> {
            if (e.isFromClient() && e.getValue() != null) {
                entry.setActivationParts(e.getValue());
                saveEntry(entry);
            }
        });

        ComboBox<ActivationContext> activationContextCombo = new ComboBox<>(loc.getValue(M_L.LABEL_ACTIVATION_CONTEXT));
        activationContextCombo.setItems(ActivationContext.values());
        activationContextCombo.setItemLabelGenerator(context -> loc.getValue(loc.getActivationContext(context)));
        activationContextCombo.setAllowCustomValue(false);
        activationContextCombo.setValue(entry.getActivationContext());
        activationContextCombo.setWidthFull();
        UIUtils.addTooltip(activationContextCombo, loc.getValue(M_L.HELP_ACTIVATION_CONTEXT));
        activationContextCombo.addValueChangeListener(e -> {
            if (e.isFromClient() && e.getValue() != null) {
                entry.setActivationContext(e.getValue());
                saveEntry(entry);
                activationPartsField.setVisible(e.getValue() == ActivationContext.INCLUDE_PARTS);
            }
        });

        IntegerField fromMessageField = new IntegerField(loc.getValue(M_L.LABEL_FROM_MESSAGE));
        fromMessageField.setWidthFull();
        fromMessageField.setMin(1);
        fromMessageField.setStepButtonsVisible(true);
        fromMessageField.setValue(entry.getFromMessage());
        UIUtils.addTooltip(fromMessageField, loc.getValue(M_L.HELP_ACTIVATION_RANGE));
        fromMessageField.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                entry.setFromMessage(e.getValue());
                saveEntry(entry);
            }
        });

        IntegerField toMessageField = new IntegerField(loc.getValue(M_L.LABEL_TO_MESSAGE));
        toMessageField.setWidthFull();
        toMessageField.setMin(1);
        toMessageField.setStepButtonsVisible(true);
        toMessageField.setValue(entry.getToMessage());
        UIUtils.addTooltip(toMessageField, loc.getValue(M_L.HELP_ACTIVATION_RANGE));
        toMessageField.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                entry.setToMessage(e.getValue());
                saveEntry(entry);
            }
        });

        TextArea conditionField = LoreConditionField.create(loc, templateService, entry, () -> saveEntry(entry));

        Checkbox preventRecursionCheckbox = new Checkbox(loc.getValue(M_L.LABEL_PREVENT_RECURSION), entry.isPreventRecursion());
        UIUtils.addTooltip(preventRecursionCheckbox, loc.getValue(M_L.HELP_PREVENT_RECURSION));
        preventRecursionCheckbox.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                entry.setPreventRecursion(Boolean.TRUE.equals(e.getValue()));
                saveEntry(entry);
            }
        });

        Checkbox recursionOnlyCheckbox = new Checkbox(loc.getValue(M_L.LABEL_RECURSION_ONLY), entry.isRecursionOnly());
        UIUtils.addTooltip(recursionOnlyCheckbox, loc.getValue(M_L.HELP_RECURSION_ONLY));
        recursionOnlyCheckbox.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                entry.setRecursionOnly(Boolean.TRUE.equals(e.getValue()));
                saveEntry(entry);
            }
        });

        Checkbox activationSummariesCheckbox = new Checkbox(loc.getValue(M_L.LABEL_ACTIVATION_SUMMARIES), entry.isActivationSummaries());
        UIUtils.addTooltip(activationSummariesCheckbox, loc.getValue(M_L.HELP_ACTIVATION_SUMMARIES));
        activationSummariesCheckbox.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                entry.setActivationSummaries(Boolean.TRUE.equals(e.getValue()));
                saveEntry(entry);
            }
        });

        TextArea commentField = new TextArea(loc.getValue(M_L.LABEL_NOTE));
        commentField.setWidthFull();
        ResizableTextArea.install(loc, commentField, "100px");
        commentField.setValue(StringUtils.defaultString(entry.getComment()));
        commentField.addValueChangeListener(e -> {
            if (e.isFromClient()) {
                entry.setComment(e.getValue());
                saveEntry(entry);
            }
        });

        settingsForm.add(filteringModeCombo, filteringField, insertionModeCombo, entryRatingSelect, negativeTagCombo, activationContextCombo, activationPartsField, fromMessageField, toMessageField, activationSummariesCheckbox, preventRecursionCheckbox, recursionOnlyCheckbox);

        detailsLayout.add(sectionsBar, payloadField, payloadTokensSpan, shortVersion, settingsForm, conditionField, commentField);
        return detailsLayout;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = Span.class),
            locals = {@APILocals(name = "span", type = Span.class)})
    private Span createTokensSpan() {
        Span span = new Span();
        span.addClassName(CssStyles.HINT_TEXT);
        return span;
    }

    @PublicAPI(from = "1.8.0",
            returns = @APIReturn(type = String.class),
            parameters = {@APIParameter(name = "count", type = long.class)})
    private String formatTokens(long count) {
        return tokens.format(count);
    }

    @PublicAPI(from = "1.8.0",
            returns = @APIReturn(type = long.class),
            parameters = {@APIParameter(name = "entry", type = LorebookEntry.class)},
            locals = {@APILocals(name = "ex", type = Exception.class)})
    private long tokensOf(LorebookEntry entry) {
        try {
            return tokens.of(entry);
        } catch (Exception ex) {
            UIUtils.internalServerError(loc, ex);
            return 0;
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = long.class),
            parameters = {@APIParameter(name = "entry", type = LorebookEntry.class)},
            locals = {@APILocals(name = "ex", type = Exception.class)})
    private long recountEntry(LorebookEntry entry) {
        try {
            return tokens.recount(entry);
        } catch (Exception ex) {
            UIUtils.internalServerError(loc, ex);
            return 0;
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "entry", type = LorebookEntry.class)})
    private void updateLorebookTokens() {
        // the count with the subbooks is of the entries as they were
        allTokensSpan.setText("");
        countAllTokensButton.setVisible(currentLorebook != null);
        if (currentLorebook == null) {
            lorebookTokensSpan.setText("");
            return;
        }
        long total = 0;
        for (LorebookEntry entry : currentEntries) {
            if (entry.isEnabled()) {
                total += tokensOf(entry);
            }
        }
        lorebookTokensSpan.setText(formatTokens(total));
    }

    /**
     * Counts the tokens of the enabled entries of the lorebook and of its subbooks, however deep, and shows the total next
     * to the count of the lorebook. As the generation does, a disabled subbook is left out with its own subbooks, and a
     * lorebook that is a subbook twice counts once.
     */
    @PublicAPI(from = "1.8.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "e", type = Exception.class)})
    private void countTokensWithSubbooks() {
        if (currentLorebook == null) {
            return;
        }
        try {
            allTokensSpan.setText(tokens.formatWithSubbooks(tokens.withSubbooks(currentLorebook)));
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "payloadField", type = TextArea.class)},
            locals = {@APILocals(name = "payload", type = String.class),
                    @APILocals(name = "result", type = TemplateService.ValidationResult.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void validatePayload(TextArea payloadField) {
        String payload = payloadField.getValue();
        if (StringUtils.isBlank(payload)) {
            payloadField.setInvalid(false);
            TemplateHints.showWarnings(loc, payloadField, null);
            return;
        }
        try {
            TemplateService.ValidationResult result = templateService.isValidTemplate(payload, "lorebookEntry", LorebookTemplateData.class);
            payloadField.setErrorMessage(result.isValid() ? null : loc.getValue(M_L.MSG_INVALID_TEMPLATE) + result.errorMessage());
            payloadField.setInvalid(!result.isValid());
            TemplateHints.showWarnings(loc, payloadField, result);
        } catch (Exception e) {
            payloadField.setErrorMessage(loc.getValue(M_L.MSG_INVALID_TEMPLATE) + e.getMessage());
            payloadField.setInvalid(true);
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class))
    public void refresh() throws Exception {
        if (!pinnedLorebook) {
            loadLorebooks();
        } else {
            updateSelectedLorebook();
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "lorebooks", type = List.class),
                    @APILocals(name = "subIds", type = Set.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void loadLorebooks() {
        try {
            List<Lorebook> lorebooks = lorebookService.findAllRegularForUser();
            lorebooks.sort(Comparator.comparing(Lorebook::getName));
            if (rootOnlyCheckbox.getValue()) {
                Set<Long> subIds = lorebooks.stream()
                        .filter(l -> l.getSubbooks() != null)
                        .flatMap(l -> l.getSubbooks().stream())
                        .map(BaseEntity::getId)
                        .collect(Collectors.toSet());
                // the selected lorebook stays in the list, even when it is not a root
                lorebooks = lorebooks.stream()
                        .filter(l -> !subIds.contains(l.getId()) || l.equals(currentLorebook))
                        .collect(Collectors.toList());
            }
            lorebookCombo.setItems(lorebooks);
            if (currentLorebook == null && !lorebooks.isEmpty()) {
                currentLorebook = lorebooks.getFirst();
            }
            if (currentLorebook != null) {
                lorebookCombo.setValue(currentLorebook);
            }
            updateSelectedLorebook();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /**
     * Makes the subbook the shown lorebook, the way choosing it in the lorebook list does.
     */
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "subbook", type = Lorebook.class)})
    private void openSubbook(Lorebook subbook) {
        if (subbook == null) {
            return;
        }
        if (pinnedLorebook) {
            // a pinned view has no list of lorebooks, its owner decides what is shown
            if (onOpenSubbook != null) {
                onOpenSubbook.accept(subbook);
            }
            return;
        }
        currentLorebook = subbook;
        openEntries.clear();
        loadLorebooks();
        fireStateChanged();
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "locking", type = AgentRun.class),
                    @APILocals(name = "e", type = Exception.class),
                    @APILocals(name = "allLorebooks", type = List.class),
                    @APILocals(name = "availableLorebooks", type = List.class),
                    @APILocals(name = "subIds", type = Set.class),
                    @APILocals(name = "selectedSubbooks", type = Set.class)})
    private void updateSelectedLorebook() {
        AgentRun locking = null;
        try {
            locking = currentLorebook == null ? null : agentRunService.findLockingRun(currentLorebook);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
        showLocked(locking);
        if (locking != null) {
            // read only, but it can be exported, and refreshed to see when the lock is gone
            exportLorebookButton.setEnabled(true);
            refreshButton.setEnabled(true);
            return;
        }

        boolean hasLorebook = currentLorebook != null;
        lorebookNameField.setEnabled(hasLorebook);
        lorebookEnabledCheckbox.setEnabled(hasLorebook);
        lorebookSharedCheckbox.setEnabled(hasLorebook);
        descriptionButton.setEnabled(hasLorebook);
        subLorebooksCombo.setEnabled(hasLorebook);
        addEntryButton.setEnabled(hasLorebook);
        editorButton.setEnabled(hasLorebook);
        searchReplaceButton.setEnabled(hasLorebook);
        massEditButton.setEnabled(hasLorebook);
        previewActivationButton.setEnabled(hasLorebook);
        scanDepthField.setEnabled(hasLorebook);
        ownScanDepthField.setEnabled(hasLorebook);
        ratingSelect.setEnabled(hasLorebook);
        tagEntriesButton.setEnabled(hasLorebook);
        cloneLorebookButton.setEnabled(hasLorebook);
        deleteLorebookButton.setEnabled(hasLorebook);
        exportLorebookButton.setEnabled(hasLorebook);
        refreshButton.setEnabled(hasLorebook);
        tagMultiComboBox.setEnabled(hasLorebook);
        tagMultiComboBox.setForEntity(currentLorebook);

        showDescription();
        if (hasLorebook) {
            lorebookNameField.setValue(StringUtils.defaultString(currentLorebook.getName()));
            lorebookEnabledCheckbox.setValue(currentLorebook.isEnabled());
            lorebookSharedCheckbox.setValue(currentLorebook.isShared());
            scanDepthField.setValue(currentLorebook.getScanDepth());
            ownScanDepthField.setValue(currentLorebook.getOwnScanDepth());
            ratingSelect.setValue(currentLorebook.getRating() == null ? ContentRating.GENERAL : currentLorebook.getRating());

            try {
                List<Lorebook> allLorebooks = lorebookService.findAllRegularForUser();
                List<Lorebook> availableLorebooks = allLorebooks.stream()
                        .filter(l -> l.getId() != null && !l.getId().equals(currentLorebook.getId()))
                        .sorted(Comparator.comparing(Lorebook::getName))
                        .collect(Collectors.toList());
                subLorebooksCombo.setItems(availableLorebooks);

                if (currentLorebook.getSubbooks() != null) {
                    Set<Long> subIds = currentLorebook.getSubbooks().stream()
                            .map(BaseEntity::getId)
                            .filter(Objects::nonNull)
                            .collect(Collectors.toSet());
                    Set<Lorebook> selectedSubbooks = availableLorebooks.stream()
                            .filter(l -> subIds.contains(l.getId()))
                            .collect(Collectors.toSet());
                    subLorebooksCombo.setValue(selectedSubbooks);
                } else {
                    subLorebooksCombo.setValue(Collections.emptySet());
                }
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }

            refreshEntries();
        } else {
            lorebookNameField.setValue("");
            lorebookEnabledCheckbox.setValue(false);
            lorebookSharedCheckbox.setValue(false);
            scanDepthField.setValue(0);
            ownScanDepthField.clear();
            ratingSelect.setValue(ContentRating.GENERAL);
            subLorebooksCombo.setValue(Collections.emptySet());
            // the grid keeps its own record of the opened details over setItems: close them, openEntries decides what opens again
            currentEntries.forEach(old -> grid.setDetailsVisible(old, false));
            grid.setItems(new ArrayList<>());
            currentEntries = new ArrayList<>();
            tokens.clear();
            updateLorebookTokens();
        }
    }

    /**
     * Shows the lorebook read only while an agent works on a book that uses it (a lorebook is locked with the book), as
     * the {@link PhoneLorebookView} shows it, and the editing again when the lock is gone.
     *
     * @param locking the run that holds the lock, null when the lorebook is free
     */
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "locking", type = AgentRun.class)},
            locals = {@APILocals(name = "component", type = Component.class),
                    @APILocals(name = "child", type = Component.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void showLocked(AgentRun locking) {
        if (lockedView != null) {
            remove(lockedView);
            lockedView = null;
        }
        for (Component component : hiddenByLock) {
            component.setVisible(true);
        }
        hiddenByLock.clear();

        boolean locked = locking != null;
        // a new or imported lorebook has nothing to do with the lock, so with every lorebook locked these are the way out;
        // only the delete of the locked one is refused
        addLorebookButton.setVisible(!pinnedLorebook);
        cloneLorebookButton.setVisible(!pinnedLorebook);
        importLorebookButton.setVisible(!pinnedLorebook);
        descriptionButton.setVisible(!locked);
        deleteLorebookButton.setVisible(!locked && !pinnedLorebook);
        addEntryButton.setVisible(!locked);
        editorButton.setVisible(!locked);
        searchReplaceButton.setVisible(!locked);
        massEditButton.setVisible(!locked);
        tagEntriesButton.setVisible(!locked);
        previewActivationButton.setVisible(!locked);
        entrySearchField.setVisible(!locked);
        entryTagFilter.setVisible(!locked);
        entryStatusFilter.setVisible(!locked);
        if (!locked) {
            return;
        }

        // everything but the two rows of buttons, also what an extension added
        for (Component child : getChildren().filter(c -> c != controlsRow && c != entriesRow && c.isVisible()).toList()) {
            child.setVisible(false);
            hiddenByLock.add(child);
        }
        try {
            lockedView = new PhoneLorebookView(true);
            lockedView.create();
            lockedView.setLorebook(currentLorebook);
            add(lockedView);
            setFlexGrow(1, lockedView);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "entries", type = List.class),
                    @APILocals(name = "tagNames", type = List.class),
                    @APILocals(name = "e", type = Exception.class)})
    public void refreshEntries() {
        if (lockedView != null) {
            // the lock may be gone by now
            updateSelectedLorebook();
            return;
        }
        if (currentLorebook == null || currentLorebook.getId() == null) {
            currentEntries.forEach(old -> grid.setDetailsVisible(old, false));
            grid.setItems(new ArrayList<>());
            currentEntries = new ArrayList<>();
            tokens.clear();
            updateLorebookTokens();
            return;
        }
        try {
            List<LorebookEntry> entries = lorebookEntryService.getEntriesForLorebook(currentLorebook.getId());
            currentEntries.forEach(old -> grid.setDetailsVisible(old, false));
            grid.deselectAll();
            entryFilter.setTags(LorebookEntryFilter.loadTags(tagRelationService, entries));
            List<String> tagNames = LorebookEntryFilter.tagNames(tagRelationService, entries);
            entryTagFilter.setItems(tagNames);
            if (entryTagFilter.getValue() != null && !tagNames.contains(entryTagFilter.getValue())) {
                entryTagFilter.clear();
            }
            entryProvider = new ListDataProvider<>(entries);
            entryProvider.setFilter(this::matchesEntrySearch);
            grid.setItems(entryProvider);
            showOpenEntries(entries);
            currentEntries = entries;
            tokens.clear();
            updateLorebookTokens();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "newLorebook", type = Lorebook.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void createNewLorebook() {
        try {
            Lorebook newLorebook = new Lorebook();
            newLorebook.setName(loc.getValue(M_L.LABEL_NEW_LOREBOOK));
            newLorebook.setEnabled(true);
            newLorebook = lorebookService.save(newLorebook);
            currentLorebook = newLorebook;
            openEntries.clear();
            loadLorebooks();
            fireStateChanged();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    @PublicAPI(from = "1.5.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "source", type = Lorebook.class)})
    private void cloneCurrentLorebook() {
        if (currentLorebook == null) {
            return;
        }
        Lorebook source = currentLorebook;
        CloneNameDialog.show(loc, loc.getValue(M_L.LABEL_CLONE_LOREBOOK), source.getName(), name -> {
            try {
                currentLorebook = lorebookService.cloneLorebook(source, name);
                openEntries.clear();
                loadLorebooks();
                fireStateChanged();
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        });
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class))
    private void deleteCurrentLorebook() {
        if (currentLorebook == null) {
            return;
        }
        ConfirmDialog.show(loc.getValue(L.MSG_CONFIRM_DELETE), () -> {
            try {
                lorebookService.delete(currentLorebook, false);
                currentLorebook = null;
                openEntries.clear();
                if (!pinnedLorebook) {
                    loadLorebooks();
                } else {
                    updateSelectedLorebook();
                }
                fireStateChanged();
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        });
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "entry", type = LorebookEntry.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void createNewEntry() {
        if (currentLorebook == null) {
            return;
        }
        try {
            LorebookEntry entry = new LorebookEntry();
            entry.setLorebook(currentLorebook);
            entry.setName(loc.getValue(M_L.LABEL_NEW_LOREBOOK_ENTRY));
            entry.setEnabled(true);
            entry.setOrder(100);
            lorebookEntryService.save(entry);
            refreshEntries();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    /**
     * Shows only the entries that fit the search box (name, content, note or filter has its text in it, case does not
     * matter), the tag and the status that are picked; an empty one lets everything through.
     */
    @PublicAPI(from = "1.5.0",
            returns = @APIReturn(type = void.class))
    private void applyEntrySearch() {
        entryFilter.setText(entrySearchField.getValue());
        entryFilter.setTag(entryTagFilter.getValue());
        entryFilter.setStatus(entryStatusFilter.getValue());
        if (entryProvider != null) {
            entryProvider.setFilter(this::matchesEntrySearch);
        }
    }

    @PublicAPI(from = "1.5.0",
            returns = @APIReturn(type = boolean.class),
            parameters = {@APIParameter(name = "entry", type = LorebookEntry.class)})
    private boolean matchesEntrySearch(LorebookEntry entry) {
        return entryFilter.matches(entry);
    }

    /**
     * Shows how many entries are selected on the button that deletes them, there is no button without a selection.
     */
    @PublicAPI(from = "1.5.0",
            returns = @APIReturn(type = void.class))
    private void updateDeleteSelectedButton() {
        int count = grid.getSelectedItems().size();
        deleteSelectedButton.setVisible(count > 0 && lockedView == null);
        deleteSelectedButton.setText(loc.getValue(L.LABEL_DELETE_SELECTED) + " (" + count + ")");
    }

    /**
     * Deletes the selected entries (to the trash) after the user confirms.
     */
    @PublicAPI(from = "1.5.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "selected", type = Set.class)})
    private void deleteSelectedEntries() {
        Set<LorebookEntry> selected = new LinkedHashSet<>(grid.getSelectedItems());
        if (selected.isEmpty()) {
            return;
        }
        ConfirmDialog.show(String.format(loc.getValue(M_L.MSG_CONFIRM_DELETE_ENTRIES), selected.size()), () -> {
            try {
                for (LorebookEntry entry : selected) {
                    lorebookEntryService.delete(entry, false);
                }
                refreshEntries();
            } catch (Exception ex) {
                UIUtils.internalServerError(loc, ex);
            }
        });
    }

    /**
     * Opens the preview of which entries a turn with some text would use.
     */
    @PublicAPI(from = "1.5.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "dialog", type = LorebookActivationPreviewDialog.class)})
    private void openActivationPreview() {
        if (currentLorebook == null) {
            return;
        }
        LorebookActivationPreviewDialog dialog = new LorebookActivationPreviewDialog(currentLorebook);
        dialog.create();
        dialog.open();
    }

    /**
     * Opens the dialog that puts a tag on many lorebooks at once, or on many entries of the lorebook; the list of entries
     * is shown again with the new tags when something was changed.
     *
     * @param entries true for the entries of the lorebook, false for the lorebooks
     */
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "entries", type = boolean.class)},
            locals = {@APILocals(name = "dialog", type = MultiTagDialog.class)})
    private void openTagDialog(boolean entries) {
        if (entries && currentLorebook == null) {
            return;
        }
        MultiTagDialog dialog = entries ? new MultiTagDialog(currentLorebook, this::refreshEntries)
                : new MultiTagDialog(MultiTagDialog.Kind.LOREBOOKS, () -> tagMultiComboBox.setForEntity(currentLorebook));
        dialog.create();
        dialog.open();
    }

    /**
     * Opens the mass edit of the entries of the lorebook and of its subbooks, the entries are shown again when the dialog
     * is closed after something was changed.
     */
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "dialog", type = LorebookMassEditDialog.class)})
    private void openMassEditDialog() {
        if (currentLorebook == null) {
            return;
        }
        LorebookMassEditDialog dialog = new LorebookMassEditDialog(currentLorebook, this::refreshEntries);
        dialog.create();
        dialog.open();
    }

    /**
     * Opens the lorebook editor (the entries in tabs, full screen) on the lorebook; the entries are shown again when it is
     * closed.
     */
    @PublicAPI(from = "1.8.0",
            returns = @APIReturn(type = void.class))
    private void openEditor() {
        openEditorOn(null);
    }

    /**
     * Opens the lorebook editor with the entry in a tab (as <i>Open</i> there), or as it was left when {@code entry} is null.
     */
    @PublicAPI(from = "1.8.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "entry", type = LorebookEntry.class)},
            locals = {@APILocals(name = "dialog", type = LorebookEditorDialog.class)})
    private void openEditorOn(LorebookEntry entry) {
        if (currentLorebook == null) {
            return;
        }
        LorebookEditorDialog dialog = new LorebookEditorDialog(currentLorebook, this, this::editorClosed).create();
        dialog.open();
        dialog.showEntry(entry);
    }

    /**
     * The editor saved its arrangement into the lorebook: the view takes the lorebook as it is now, or a later save here
     * (the name, a setting) would write the old attributes back; and it shows the entries again.
     */
    @PublicAPI(from = "1.8.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "fresh", type = Lorebook.class),
                    @APILocals(name = "e", type = Exception.class)})
    private void editorClosed() {
        try {
            Lorebook fresh = currentLorebook == null ? null : lorebookService.findForUser(currentLorebook.getUuid());
            if (fresh != null) {
                currentLorebook = fresh;
            }
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
        updateSelectedLorebook();
    }

    /**
     * Opens the search and replace in the entries of the lorebook, the entries are shown again when something was
     * replaced.
     */
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "dialog", type = LorebookSearchReplaceDialog.class)})
    private void openSearchReplaceDialog() {
        if (currentLorebook == null) {
            return;
        }
        LorebookSearchReplaceDialog dialog = new LorebookSearchReplaceDialog(currentLorebook, false);
        dialog.onReplaced(this::refreshEntries);
        dialog.open();
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "entry", type = LorebookEntry.class)},
            locals = {@APILocals(name = "e", type = Exception.class)})
    private void saveEntry(LorebookEntry entry) {
        try {
            lorebookEntryService.save(entry);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = Lorebook.class))
    public Lorebook getCurrentLorebook() {
        return currentLorebook;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "lorebook", type = Lorebook.class)})
    public void setLorebook(Lorebook lorebook) {
        if (!Objects.equals(currentLorebook, lorebook)) {
            openEntries.clear();
        }
        this.currentLorebook = lorebook;
        updateSelectedLorebook();
    }

    /**
     * Shows the details of the entries that were opened and still exist and hides those of the others, forgets the
     * entries that are gone.
     */
    @PublicAPI(from = "1.3.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "entries", type = List.class)},
            locals = {@APILocals(name = "entry", type = LorebookEntry.class)})
    private void showOpenEntries(List<LorebookEntry> entries) {
        openEntries.retainAll(entries.stream().map(LorebookEntry::getUuid).collect(Collectors.toSet()));
        for (LorebookEntry entry : entries) {
            grid.setDetailsVisible(entry, openEntries.contains(entry.getUuid()));
        }
    }

    /**
     * Called after the user changed what {@link #storeState()} stores (the lorebook, an opened entry), the owner
     * passes it on to the workspace autosave.
     */
    /**
     * What a pinned view does when the user clicks a subbook of the shown lorebook (a view that is not pinned shows it
     * itself); without it nothing happens.
     */
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "onOpenSubbook", type = Consumer.class)})
    public void setOnOpenSubbook(Consumer<Lorebook> onOpenSubbook) {
        this.onOpenSubbook = onOpenSubbook;
    }

    @PublicAPI(from = "1.3.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "onStateChange", type = Runnable.class)})
    public void setOnStateChange(Runnable onStateChange) {
        this.onStateChange = onStateChange;
    }

    @PublicAPI(from = "1.3.0",
            returns = @APIReturn(type = void.class))
    private void fireStateChanged() {
        if (onStateChange != null) {
            onStateChange.run();
        }
    }

    /**
     * The lorebook (unless it is pinned: its owner chooses it), whether only the root lorebooks are listed and the entries
     * whose details are opened.
     */
    @PublicAPI(from = "1.3.0",
            returns = @APIReturn(type = JsonObject.class),
            locals = {@APILocals(name = "state", type = JsonObject.class)})
    @Override
    public JsonObject storeState() {
        JsonObject state = new JsonObject();
        if (!pinnedLorebook && currentLorebook != null && currentLorebook.getUuid() != null) {
            state.addProperty("lorebook", currentLorebook.getUuid());
        }
        if (!pinnedLorebook && rootOnlyCheckbox != null && rootOnlyCheckbox.getValue()) {
            state.addProperty("rootOnly", true);
        }
        if (!openEntries.isEmpty()) {
            state.add("entries", RestorableState.array(openEntries));
        }
        return state;
    }

    /**
     * Selects the stored lorebook when it still exists (otherwise the lorebook stays as it is), sets the list of root
     * lorebooks only and opens the stored entries that are still in it.
     */
    @PublicAPI(from = "1.3.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "self", type = JsonObject.class)},
            locals = {@APILocals(name = "lorebookUuid", type = String.class),
                    @APILocals(name = "stored", type = Lorebook.class),
                    @APILocals(name = "e", type = Exception.class)})
    @Override
    public void restoreState(JsonObject self) {
        if (grid == null) {
            return;
        }
        try {
            if (!pinnedLorebook) {
                rootOnlyCheckbox.setValue(RestorableState.bool(self, "rootOnly", false));
            }
            String lorebookUuid = RestorableState.string(self, "lorebook");
            if (!pinnedLorebook && lorebookUuid != null) {
                Lorebook stored = lorebookService.findForUser(lorebookUuid);
                if (stored != null) {
                    currentLorebook = stored;
                }
            }
            openEntries.clear();
            openEntries.addAll(RestorableState.strings(self, "entries"));
            refresh();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
    }
}
