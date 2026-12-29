package com.github.enerccio.marginalia.extensions.charactertracker.ui;

import com.github.enerccio.marginalia.loc.M_L;
import com.fasterxml.jackson.databind.JsonNode;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.domain.model.impl.Protocol;
import com.github.enerccio.llm.commons.domain.service.CancellationToken;
import com.github.enerccio.llm.commons.domain.service.InferenceErrors;
import com.github.enerccio.llm.commons.domain.service.InferenceService;
import com.github.enerccio.llm.commons.domain.service.InferenceServices;
import com.github.enerccio.llm.commons.domain.service.InferenceSession;
import com.github.enerccio.llm.commons.domain.service.UsageContext;
import com.github.enerccio.llm.commons.domain.service.inference.LLMChatMessage;
import com.github.enerccio.llm.commons.domain.service.structured.StructuredOutputException;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.UIPushGuard;
import com.github.enerccio.llm.commons.ui.widgets.DialogFocus;
import com.github.enerccio.llm.commons.ui.widgets.DialogShortcuts;
import com.github.enerccio.llm.commons.ui.widgets.ModelProtocolPicker;
import com.github.enerccio.llm.commons.ui.widgets.Notification;
import com.github.enerccio.llm.commons.ui.widgets.ScrollPanel;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.extensions.charactertracker.lore.ExtractedCastWithRelations;
import com.github.enerccio.marginalia.extensions.charactertracker.lore.LoreCharacterImport;
import com.github.enerccio.marginalia.extensions.charactertracker.lore.LoreCharacterImport.*;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterTrackerSettings;
import com.github.enerccio.marginalia.extensions.charactertracker.service.CharacterTrackerService;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.DetachEvent;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.GridVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.markdown.Markdown;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.progressbar.ProgressBar;
import com.vaadin.flow.component.textfield.TextArea;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import static com.github.enerccio.marginalia.extensions.charactertracker.CharacterTrackerLocalization.*;

/**
 * Imports characters (and, when checked, their relationships) from the lorebook entries of the book with a model. The entries
 * are sent in parts that fit the model, one request after another; each answer is JSON of a schema. What was found is shown
 * for review: the new characters, the existing ones whose empty fields it fills, and the new relationships, each with a
 * checkbox; <i>Import</i> adds the checked ones to the book.
 */
@Configurable(preConstruction = true)
public class LoreImportDialog extends Dialog {

    /** How often the characters of an answer that is being written are counted. */
    private static final long PREVIEW_MILLIS = 600;

    @Autowired
    private InferenceServices inferenceServices;

    @Autowired
    private Localization loc;

    private final CharacterTrackerService service;
    private final Manuscript manuscript;
    /** The characters of the view, read when the findings are compared (the view may have read them again), and the way to add to them. */
    private final BookEditor editor;
    private final List<LoreText> entries;

    private final ModelProtocolPicker modelPicker = new ModelProtocolPicker();
    private final Checkbox relationsBox = new Checkbox(T.localized(ALSO_IMPORT_THE_RELATIONSHIPS));
    private final TextArea instructions = new TextArea(T.localized(EXTRA_INSTRUCTIONS));
    private final Button readButton = new Button();
    private final ProgressBar progress = new ProgressBar();
    private final Span status = new Span();
    private final Markdown reasoningMarkdown = new Markdown();
    private final Details reasoningDetails = new Details();
    private final Div errors = new Div();
    private final Span summary = new Span();
    private final Grid<CharacterCandidate> characterGrid = new Grid<>();
    private final Grid<RelationCandidate> relationGrid = new Grid<>();
    private final Button importButton = new Button();

    private CancellationToken running;
    /** Whether a run is going on; read by the callbacks of the model on their threads. */
    private volatile boolean working;
    /** Counts the requests: the callbacks of a request that was stopped (or of an earlier run) are dead. */
    private volatile int requestId;
    /** What the model thought in the requests of the run before the current one, each under its heading. */
    private String earlierReasoning = "";
    /** The heading of the current request over its reasoning. */
    private String reasoningHeading = "";
    /** What the model thinks in the current request, written by the thread of the stream. */
    private StringBuffer reasoning = new StringBuffer();
    private Findings findings;
    private List<List<LoreText>> parts = List.of();
    private int part;
    /** Whether the run that found what is shown read the relationships. */
    private boolean withRelations;

    public LoreImportDialog(CharacterTrackerService service, Manuscript manuscript, List<LoreText> entries,
                            BookEditor editor) {
        this.service = service;
        this.manuscript = manuscript;
        this.entries = entries;
        this.editor = editor;

        setHeaderTitle(T.localized(IMPORT_CHARACTERS_FROM_LORE_WITH_AI));
        setWidth("min(900px, 95vw)");
        setMaxHeight("90vh");
        // a click beside it would drop what the model found
        setCloseOnOutsideClick(false);

        build();
    }

    @Override
    protected void onDetach(DetachEvent detachEvent) {
        super.onDetach(detachEvent);
        requestId++;
        if (running != null) {
            running.cancel();
            running = null;
        }
        working = false;
    }

    private void build() {
        try {
            CharacterTrackerService.ModelSelection model = service.resolveModel(manuscript);
            if (model != null) {
                modelPicker.setSelection(model.ai(), model.protocol());
            }
            relationsBox.setValue(service.getSettings().isImportRelations());
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }

        instructions.setWidthFull();
        instructions.setHelperText(T.localized(ADDED_TO_THE_PROMPT_FOR_THIS_IMPORT));
        instructions.setMaxHeight("8em");

        Span info = new Span(entries.isEmpty() ? T.localized(THE_LOREBOOK_OF_THE_BOOK)
                : T.localized(THE_LOREBOOK_HAS_D_ENTRIES).formatted(entries.size()));
        info.addClassNames(CssStyles.TEXT_S);
        Span promptHint = new Span(T.localized(THE_PROMPT_IS_SET_IN_THE_SETTINGS));
        promptHint.addClassNames(CssStyles.TEXT_XS, CssStyles.TEXT_SECONDARY);

        readButton.addClickListener(_ -> {
            if (working) {
                stop();
            } else {
                start();
            }
        });
        DialogShortcuts.submitWith(readButton, () -> working, instructions);
        DialogFocus.onOpen(this, instructions);

        progress.setVisible(false);
        status.addClassNames(CssStyles.TEXT_S, CssStyles.TEXT_SECONDARY);
        // a box of its own: a long reasoning does not push what was found out of sight
        ScrollPanel reasoningScroll = new ScrollPanel(reasoningMarkdown);
        reasoningScroll.setHeight("25vh");
        reasoningDetails.setSummaryText(loc.getValue(M_L.LABEL_REASONING));
        reasoningDetails.add(reasoningScroll);
        reasoningDetails.setWidthFull();
        reasoningDetails.setVisible(false);
        errors.addClassNames(CssStyles.TEXT_S, CssStyles.TEXT_ERROR, CssStyles.PRE_WRAP);
        errors.setVisible(false);
        summary.addClassNames(CssStyles.TEXT_S);

        characterGrid.setSelectionMode(Grid.SelectionMode.MULTI);
        characterGrid.addThemeVariants(GridVariant.LUMO_COMPACT, GridVariant.LUMO_WRAP_CELL_CONTENT);
        characterGrid.addComponentColumn(this::nameCell).setHeader(T.localized(NAME)).setFlexGrow(2);
        characterGrid.addColumn(c -> c.found().tagline()).setHeader(T.localized(TAGLINE)).setFlexGrow(2);
        characterGrid.addColumn(c -> StringUtils.abbreviate(StringUtils.defaultString(c.found().note()), 160))
                .setHeader(T.localized(NOTE)).setFlexGrow(4)
                .setTooltipGenerator(c -> StringUtils.defaultString(c.found().note()));
        characterGrid.addColumn(c -> T.localized(c.kind() == Kind.NEW ? NEW_CHARACTER_STATUS : FILLS_EMPTY_FIELDS))
                .setHeader(T.localized(STATUS)).setFlexGrow(1);
        characterGrid.setWidthFull();
        characterGrid.setHeight("40vh");
        characterGrid.setVisible(false);
        characterGrid.addSelectionListener(_ -> updateImportButton());

        relationGrid.setSelectionMode(Grid.SelectionMode.MULTI);
        relationGrid.addThemeVariants(GridVariant.LUMO_COMPACT, GridVariant.LUMO_WRAP_CELL_CONTENT);
        relationGrid.addColumn(r -> r.found().source() + (r.found().mutual() ? " ↔ " : " → ") + r.found().target())
                .setHeader(T.localized(CHARACTERS)).setFlexGrow(2);
        relationGrid.addColumn(r -> r.found().name()).setHeader(T.localized(RELATIONSHIPS)).setFlexGrow(1);
        relationGrid.addColumn(r -> r.found().tagline()).setHeader(T.localized(TAGLINE)).setFlexGrow(2);
        relationGrid.setWidthFull();
        relationGrid.setHeight("25vh");
        relationGrid.setVisible(false);
        relationGrid.addSelectionListener(_ -> updateImportButton());

        VerticalLayout content = new VerticalLayout(modelPicker, relationsBox, instructions, info, promptHint, readButton,
                progress, status, reasoningDetails, errors, summary, characterGrid, relationGrid);
        content.setPadding(false);
        content.getThemeList().add("spacing-s");
        add(content);

        importButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        importButton.addClickListener(_ -> importChosen());
        getFooter().add(new Button(T.localized(CLOSE), _ -> close()), importButton);

        updateControls();
        updateImportButton();
    }

    /** The name of a found character on the color the model chose for it. */
    private Component nameCell(CharacterCandidate candidate) {
        Span name = new Span(candidate.found().name());
        name.addClassName(CharacterTrackerStyles.IMPORT_NAME);
        String color = CharacterTrackerService.safeColor(candidate.found().color() != null ? candidate.found().color()
                : candidate.existing() != null ? candidate.existing().getColor() : null);
        // the color differs for every character: the plugin's CSS reads the custom properties
        name.getElement().getStyle().set(CharacterTrackerStyles.VAR_COLOR, color);
        name.getElement().getStyle().set(CharacterTrackerStyles.VAR_TEXT, CharacterTrackerService.textColor(color));
        return name;
    }

    private void updateControls() {
        readButton.setText(T.localized(working ? STOP : READ_THE_LORE));
        readButton.setIcon((working ? Solid.STOP : Solid.WAND_MAGIC_SPARKLES).create());
        if (working) {
            readButton.removeThemeVariants(ButtonVariant.LUMO_PRIMARY);
            readButton.addThemeVariants(ButtonVariant.LUMO_ERROR);
        } else {
            readButton.removeThemeVariants(ButtonVariant.LUMO_ERROR);
            readButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        }
        readButton.setEnabled(working || !entries.isEmpty());
        modelPicker.setEnabled(!working);
        relationsBox.setEnabled(!working);
        instructions.setReadOnly(working);
        progress.setVisible(working);
        status.setVisible(working);
        importButton.setEnabled(!working && selectedCount() > 0);
    }

    private int selectedCount() {
        return characterGrid.getSelectedItems().size() + (relationGrid.isVisible() ? relationGrid.getSelectedItems().size() : 0);
    }

    private void updateImportButton() {
        int selected = selectedCount();
        importButton.setText(selected > 0 ? T.localized(IMPORT_D).formatted(selected) : T.localized(IMPORT));
        importButton.setEnabled(!working && selected > 0);
    }

    // ---- the run

    private void start() {
        AI ai = modelPicker.getAi();
        if (ai == null) {
            Notification.error(T.localized(CHOOSE_A_MODEL));
            return;
        }
        if (entries.isEmpty()) {
            return;
        }
        withRelations = relationsBox.getValue();
        try {
            CharacterTrackerSettings settings = service.getSettings();
            if (settings.isImportRelations() != withRelations) {
                settings.setImportRelations(withRelations);
                service.saveSettings(settings);
            }
            InferenceService inference = inferenceServices.forAIOrThrow(ai);
            long budget = LoreCharacterImport.entryBudget(ai.getMaxContext(), ai.getMaxCompletionTokens(),
                    settings.getImportTokensPerRequest());
            // only the lore the model may be sent (its content rating limit)
            List<LoreText> sent = service.collectLoreTexts(manuscript, ai);
            if (sent.isEmpty()) {
                Notification.warning(loc.getValue(M_L.MSG_NO_LORE_FOR_MODEL));
                return;
            }
            parts = LoreCharacterImport.split(sent, text -> {
                try {
                    return inference.countTokensApprox(text);
                } catch (Exception e) {
                    // about four characters a token
                    return text.length() / 4;
                }
            }, budget);
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            return;
        }
        findings = new Findings();
        part = 0;
        earlierReasoning = "";
        reasoning = new StringBuffer();
        showReasoning();
        reasoningDetails.setOpened(true);
        errors.setText("");
        errors.setVisible(false);
        summary.setText("");
        characterGrid.setVisible(false);
        relationGrid.setVisible(false);
        characterGrid.setItems(List.of());
        relationGrid.setItems(List.of());
        working = true;
        updateControls();
        request();
    }

    private void stop() {
        requestId++;
        if (running != null) {
            running.cancel();
            running = null;
        }
        working = false;
        showFindings();
    }

    /** Sends the current part. */
    private void request() {
        UI ui = UI.getCurrent();
        List<LoreText> current = parts.get(part);
        int first = parts.subList(0, part).stream().mapToInt(List::size).sum() + 1;
        String where = T.localized(REQUEST_D_OF_D_ENTRIES).formatted(part + 1, parts.size(), first, first + current.size() - 1,
                parts.stream().mapToInt(List::size).sum());
        status.setText(where + " · " + T.localized(THINKING));
        progress.setValue((double) part / parts.size());
        earlierReasoning = reasoningSoFar();
        reasoningHeading = parts.size() > 1 ? "**" + where + "**\n\n" : "";
        StringBuffer thought = new StringBuffer();
        reasoning = thought;

        AI ai = modelPicker.getAi();
        Protocol protocol = modelPicker.getProtocol();
        boolean relations = withRelations;
        int id = ++requestId;
        try {
            InferenceService inference = inferenceServices.forAIOrThrow(ai);
            List<LLMChatMessage> payload = LoreCharacterImport.payload(service.getSettings().getImportPrompt(),
                    instructions.getValue(), relations, findings.known(editor.book()), current);
            JsonNode schema = LoreCharacterImport.schema(relations);

            InferenceService.InferenceAsyncCallback callback = new InferenceService.InferenceAsyncCallback() {
                private final StringBuilder answer = new StringBuilder();
                private long lastPreview;
                private long lastReasoning;

                @Override
                public void onChunk(InferenceService.InferenceAsyncController controller, InferenceService.ChunkType chunkType, String text) {
                    long now = System.currentTimeMillis();
                    if (chunkType == InferenceService.ChunkType.REASONING) {
                        thought.append(text);
                        if (now - lastReasoning > PREVIEW_MILLIS) {
                            lastReasoning = now;
                            ui.access(() -> {
                                if (id == requestId) {
                                    showReasoning();
                                }
                                UIPushGuard.push(ui);
                            });
                        }
                        controller.continueInference();
                        return;
                    }
                    answer.append(text);
                    if (now - lastPreview > PREVIEW_MILLIS) {
                        lastPreview = now;
                        int count = written(answer.toString(), relations);
                        ui.access(() -> {
                            status.setText(where + " · " + T.localized(D_CHARACTERS_WRITTEN).formatted(count));
                            UIPushGuard.push(ui);
                        });
                    }
                    controller.continueInference();
                }

                @Override
                public void onCompletion() {
                    ui.access(() -> {
                        if (id == requestId) {
                            running = null;
                            finish(answer.toString(), relations);
                        }
                        UIPushGuard.push(ui);
                    });
                }

                @Override
                public void onCancel() {
                    ui.access(() -> {
                        if (id == requestId) {
                            running = null;
                        }
                        UIPushGuard.push(ui);
                    });
                }

                @Override
                public void onError(Throwable exception) {
                    ui.access(() -> {
                        if (id != requestId || !working) {
                            return;
                        }
                        running = null;
                        addError(T.localized(THE_REQUEST_FAILED).formatted(part + 1, InferenceErrors.messageOf(loc, exception)));
                        working = false;
                        showFindings();
                        UIPushGuard.push(ui);
                    });
                }

                @Override
                public boolean isDead() {
                    return !working || id != requestId;
                }
            };

            try (InferenceSession _ = InferenceSession.open("character-tracker"); UsageContext _ = UsageContext.open(manuscript)) {
                try {
                    running = inference.stream(payload, protocol, schema, null, callback);
                } catch (UnsupportedOperationException e) {
                    // a provider that takes no response schema: the prompt describes the format too
                    running = inference.stream(payload, protocol, callback);
                }
            }
        } catch (Exception e) {
            working = false;
            addError(T.localized(THE_REQUEST_FAILED).formatted(part + 1, StringUtils.defaultIfBlank(e.getMessage(), e.toString())));
            showFindings();
        }
    }

    /** The reasoning of the run, all its requests. */
    private String reasoningSoFar() {
        if (StringUtils.isBlank(reasoning)) {
            return earlierReasoning;
        }
        return (earlierReasoning.isEmpty() ? "" : earlierReasoning + "\n\n") + reasoningHeading + reasoning.toString().strip();
    }

    private void showReasoning() {
        String text = reasoningSoFar();
        reasoningMarkdown.setContent(text);
        reasoningDetails.setVisible(!text.isEmpty());
    }

    /** The characters an answer that is still being written has so far. */
    private static int written(String answer, boolean relations) {
        try {
            ExtractedCastWithRelations partial = LoreCharacterImport.read(answer, relations);
            return partial.characters() == null ? 0 : partial.characters().size();
        } catch (Exception e) {
            return 0;
        }
    }

    /** An answer is complete: what it found is kept, the next part is sent. An answer that can't be read is reported and skipped. */
    private void finish(String answer, boolean relations) {
        if (!working) {
            return;
        }
        showReasoning();
        try {
            findings.add(LoreCharacterImport.read(answer, relations));
        } catch (Exception e) {
            String why = e instanceof StructuredOutputException s && !s.getErrors().isEmpty() ? String.join("; ", s.getErrors())
                    : StringUtils.defaultIfBlank(e.getMessage(), e.toString());
            addError(T.localized(THE_ANSWER_COULD_NOT_BE_READ).formatted(part + 1, why));
        }
        part++;
        if (part < parts.size()) {
            request();
        } else {
            working = false;
            showFindings();
        }
    }

    private void addError(String message) {
        String text = errors.getText();
        errors.setText(StringUtils.isBlank(text) ? message : text + "\n" + message);
        errors.setVisible(true);
    }

    /** Shows what was found for review, everything checked. */
    private void showFindings() {
        updateControls();
        showReasoning();
        // the room is for the findings now, the reasoning can be opened again
        reasoningDetails.setOpened(false);
        if (findings == null) {
            return;
        }
        Proposal proposal = LoreCharacterImport.propose(editor.book(), findings);
        characterGrid.setItems(proposal.characters());
        characterGrid.asMultiSelect().select(proposal.characters());
        characterGrid.setVisible(!proposal.characters().isEmpty());
        relationGrid.setItems(proposal.relations());
        relationGrid.asMultiSelect().select(proposal.relations());
        relationGrid.setVisible(withRelations && !proposal.relations().isEmpty());

        List<String> lines = new ArrayList<>();
        lines.add(T.localized(FOUND_D_CHARACTERS).formatted(findings.characters().size()));
        if (proposal.unchanged() > 0) {
            lines.add(T.localized(D_ARE_ALREADY_IN_THE_TRACKER).formatted(proposal.unchanged()));
        }
        if (proposal.characters().isEmpty() && proposal.relations().isEmpty()) {
            lines.add(T.localized(NOTHING_NEW_TO_IMPORT));
        } else {
            lines.add(T.localized(CHECK_WHAT_TO_IMPORT));
        }
        summary.setText(String.join(" ", lines));
        updateImportButton();
    }

    private void importChosen() {
        if (working) {
            return;
        }
        List<CharacterCandidate> characters = findings == null ? List.of() : List.copyOf(characterGrid.getSelectedItems());
        List<RelationCandidate> relations = findings == null || !relationGrid.isVisible() ? List.of()
                : List.copyOf(relationGrid.getSelectedItems());
        if (characters.isEmpty() && relations.isEmpty()) {
            return;
        }
        AtomicReference<Applied> result = new AtomicReference<>();
        if (!editor.edit(book -> result.set(LoreCharacterImport.apply(book, characters, relations)))) {
            return;
        }
        Applied applied = result.get();
        Notification.success(T.localized(IMPORTED_D_NEW_D_UPDATED_D_RELATIONSHIPS)
                .formatted(applied.created(), applied.updated(), applied.relations()));
        close();
    }
}
