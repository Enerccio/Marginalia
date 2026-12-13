package com.github.enerccio.marginalia.extensions.arcoutline.ui;

import com.fasterxml.jackson.databind.JsonNode;
import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.llm.commons.domain.model.impl.Protocol;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.run.Runs;
import com.github.enerccio.llm.commons.domain.service.structured.PartialJson;
import com.github.enerccio.llm.commons.domain.service.tool.ToolSelection;
import com.github.enerccio.llm.commons.domain.service.tool.ToolSet;
import com.github.enerccio.marginalia.extensions.arcoutline.model.ArcOutlineSettings;
import com.github.enerccio.marginalia.extensions.arcoutline.service.ArcOutlineService;
import com.github.enerccio.marginalia.extensions.arcoutline.service.ArcOutlineService.ModelSelection;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.UIPushGuard;
import com.github.enerccio.llm.commons.ui.UIUpdateThrottle;
import com.github.enerccio.marginalia.ui.widgets.*;
import com.github.enerccio.llm.commons.ui.widgets.*;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.markdown.Markdown;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.splitlayout.SplitLayout;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import static com.github.enerccio.marginalia.extensions.arcoutline.ArcOutlineLocalization.*;

/**
 * A dialog that asks the model for something in a JSON schema (an arc, the chapters of an arc). On the left the model,
 * the prompt (a template, from the settings of the user), the inputs of the subclass and the button that runs or stops
 * the model; on the right the reasoning of the model and the result, which the subclass shows while the JSON streams in.
 * When the model is done its answer is checked and only a valid one can be saved.
 * <p>
 * The subclass sets up its own fields and then calls {@link #build}.
 */
@Configurable(preConstruction = true)
public abstract class GeneratorDialog extends Dialog {

    @Autowired
    protected Localization loc;

    @Autowired
    private InferenceServices inferenceServices;

    protected final ArcOutlineService service;
    protected final Manuscript manuscript;

    private final String saveLabel;
    private final StringBuilder reasoning = new StringBuilder();
    private final StringBuilder output = new StringBuilder();

    private ModelProtocolPicker modelPicker;
    private TextAreaPopoverComponent promptArea;
    private ToolSelectionButton toolsButton;
    private Button generateButton;
    private Button exitButton;
    private Button saveButton;
    private Span reasoningHeading;
    private Markdown reasoningMarkdown;
    private ScrollPanel reasoningScroll;
    private Div previewHolder;
    private Span status;

    private boolean generating;
    private CancellationToken running;
    // not modal: closing it while the model writes folds it into the corner, the generation goes on
    private final FloatingWindow floating;

    protected GeneratorDialog(ArcOutlineService service, Manuscript manuscript, String header, String saveLabel) {
        this.service = service;
        this.manuscript = manuscript;
        this.saveLabel = saveLabel;

        setHeaderTitle(header);
        setWidth("min(1200px, 90vw)");
        setHeight("90vh");
        // Esc would fold a running window by accident
        setCloseOnEsc(false);
        setCloseOnOutsideClick(false);
        // closed for good (also from the corner, or with the book), it stops the model
        floating = new FloatingWindow(this, "arc-outline", () -> header + " \u00b7 " + manuscript.getName(), this::stop)
                .container(manuscript);
    }

    // --- what the subclass provides ---

    /** The template the prompt field starts with: the one of the user settings, the default one when there is none. */
    protected abstract String promptTemplate(ArcOutlineSettings settings);

    /** The template "fill default" puts in the prompt field. */
    protected abstract String defaultPromptTemplate();

    /** The variables of the template, listed under the prompt field. */
    protected abstract String variables();

    /**
     * Whether the model may get tools (the button is shown when a tool suite is installed: names, places...).
     * Not for a dialog whose names are in its input already.
     */
    protected boolean supportsTools() {
        return true;
    }

    /** The id of the source of the notification that the model is done, one of the {@code NOTIFY_} constants of {@code ArcOutlineExtension}. */
    protected abstract String notificationSource();

    /**
     * The prompt field or the model has changed. For a subclass that shows something that depends on them, like the
     * size of the prompt.
     */
    protected void promptOrModelChanged() {
    }

    /** The inputs under the prompt, null for none. */
    protected abstract Component createInputs();

    /**
     * Makes Ctrl+Enter (Enter in a single line field) in the fields of the subclass press Generate, as in the prompt. Called
     * from {@link #createInputs()}, where the button exists already.
     */
    protected final void generateOnShortcut(Component... fields) {
        DialogShortcuts.submitWith(generateButton, () -> generating, fields);
    }

    /** Enables or disables the inputs of the subclass. */
    protected abstract void setInputsEnabled(boolean enabled);

    /**
     * The prompt to send.
     *
     * @param template  the template in the prompt field
     * @param tools     what the model gets, {@link ToolSet#NONE} for none (the hints of the tools are added to the prompt)
     * @throws Exception when the template is not valid
     */
    protected abstract String buildPrompt(String template, ToolSet tools) throws Exception;

    /** The JSON schema of the answer, for the generation that is about to start. */
    protected abstract JsonNode schema();

    /** Shows the empty result: nothing was generated yet. */
    protected abstract void showEmptyResult();

    /** Shows what has arrived of the answer, an object; called for every chunk of the answer. */
    protected abstract void showPartial(JsonNode partial);

    /**
     * Checks the complete answer and keeps its result for {@link #save}.
     *
     * @return {@code null} when the answer is valid, otherwise what is wrong with it
     */
    protected abstract String accept(String output);

    /** Forgets the result of the last generation (the dialog shows an empty one). */
    protected abstract void clearResult();

    protected abstract boolean hasResult();

    /**
     * Stores the result. The dialog closes afterwards.
     *
     * @param reasoning the reasoning of the model as it came, null when there was none
     * @param answer    the answer of the model as it came
     */
    protected abstract void save(String reasoning, String answer);

    /** The template in the prompt field. */
    protected final String promptValue() {
        return promptArea.getValue();
    }

    /** The model chosen for this generation, null when there is none. */
    protected final AI selectedAi() {
        return modelPicker.getAi();
    }

    /** The protocol chosen for this generation, null for none. */
    protected final Protocol selectedProtocol() {
        return modelPicker.getProtocol();
    }

    /** The place the subclass shows the result in. */
    protected final Div resultHolder() {
        return previewHolder;
    }

    // --- construction ---

    /**
     * Builds the dialog. Called by the subclass when its own fields are ready.
     */
    protected final void build() {
        ArcOutlineSettings settings = loadSettings();
        String prompt = promptTemplate(settings);

        // less padding than the default of the dialog and tight spacing, the texts get the room
        addThemeName("no-padding");

        // starts with the model of the book, can be changed for this generation
        modelPicker = new ModelProtocolPicker();
        try {
            ModelSelection initial = service.resolveModel(manuscript);
            if (initial != null) {
                modelPicker.setSelection(initial.ai(), initial.protocol());
            }
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }

        promptArea = new TextAreaPopoverComponent(T.localized(PROMPT));
        promptArea.setWidthFull();
        promptArea.setValue(prompt);
        promptArea.setMinHeight("160px");
        promptArea.setMaxHeight("40vh");
        promptArea.setHelperText(T.localized(VARIABLES).formatted(variables()));
        promptArea.setPopoverContent(TemplateHints.create(loc, promptArea, promptArea.getPopover(), null, defaultPromptTemplate()));
        promptArea.addValueChangeListener(_ -> promptOrModelChanged());
        modelPicker.addSelectionListener(this::promptOrModelChanged);

        // shown only when a tool suite is installed
        toolsButton = new ToolSelectionButton();
        toolsButton.setValue(settings.getTools());
        toolsButton.addValueChangeListener(this::rememberTools);

        generateButton = new Button(T.localized(GENERATE), Solid.WAND_MAGIC_SPARKLES.create(), _ -> {
            if (generating) {
                stop();
            } else {
                generate();
            }
        });

        generateOnShortcut(promptArea);

        HorizontalLayout buttons = supportsTools() ? new HorizontalLayout(toolsButton, generateButton) : new HorizontalLayout(generateButton);
        buttons.setWidthFull();
        buttons.setAlignItems(FlexComponent.Alignment.CENTER);
        buttons.setJustifyContentMode(FlexComponent.JustifyContentMode.BETWEEN);

        VerticalLayout left = new VerticalLayout(modelPicker, promptArea);
        Component inputs = createInputs();
        if (inputs != null) {
            left.add(inputs);
        }
        left.add(buttons);
        left.setPadding(true);
        left.getThemeList().add("spacing-xs");
        left.setSizeFull();
        // the inputs can be many (a text area for each chapter): the left side scrolls as a whole
        left.addClassNames(CssStyles.MIN_HEIGHT_0, CssStyles.OVERFLOW_AUTO);

        reasoningHeading = new Span(T.localized(REASONING));
        reasoningHeading.addClassName(ArcOutlineStyles.GENERATION_HEADING);
        reasoningHeading.setVisible(false);
        reasoningMarkdown = new Markdown();
        reasoningScroll = new ScrollPanel(reasoningMarkdown);
        reasoningScroll.addClassName(ArcOutlineStyles.REASONING);
        reasoningScroll.setWidthFull();
        reasoningScroll.setVisible(false);
        previewHolder = new Div();
        previewHolder.setWidthFull();
        status = new Span();
        status.addClassName(CssStyles.NOTICE_WARNING);
        status.setWidthFull();
        status.setVisible(false);

        VerticalLayout right = new VerticalLayout(reasoningHeading, reasoningScroll, previewHolder, status);
        right.setPadding(true);
        right.getThemeList().add("spacing-xs");
        right.setSizeFull();
        right.addClassNames(CssStyles.MIN_HEIGHT_0, CssStyles.OVERFLOW_AUTO);

        // the two halves can be resized, they start at 50%
        SplitLayout panels = new SplitLayout(left, right);
        panels.setSizeFull();
        panels.setSplitterPosition(50);
        panels.addClassName(CssStyles.MIN_HEIGHT_0);
        add(panels);

        exitButton = new Button(T.localized(EXIT), _ -> close());
        saveButton = new Button(saveLabel, _ -> {
            if (hasResult()) {
                save(StringUtils.defaultIfBlank(reasoning.toString(), null), output.toString());
                close();
            }
        });
        saveButton.setThemeName("primary");
        getFooter().add(exitButton, saveButton);

        showEmptyResult();
        updateControls();
    }

    private ArcOutlineSettings loadSettings() {
        try {
            return service.getSettings();
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
            return new ArcOutlineSettings();
        }
    }

    // --- tools ---

    /** Saves the choice as the one the dialogs open with next time. */
    private void rememberTools(ToolSelection selection) {
        try {
            // read again, the settings may have been changed in the meantime
            ArcOutlineSettings settings = service.getSettings();
            settings.setTools(selection);
            service.saveSettings(settings);
        } catch (Exception ex) {
            UIUtils.internalServerError(loc, ex);
        }
    }

    // --- inference ---

    private void generate() {
        if (StringUtils.isBlank(promptArea.getValue())) {
            Notification.warning(T.localized(THE_PROMPT_IS_EMPTY));
            return;
        }
        if (modelPicker.getAi() == null) {
            Notification.warning(T.localized(CHOOSE_A_MODEL));
            return;
        }
        try {
            // the hint about the tools is added only when the model gets them
            ToolSet tools = supportsTools() ? service.tools(toolsButton.getValue()) : ToolSet.NONE;
            String prompt = buildPrompt(promptArea.getValue(), tools);
            JsonNode schema = schema();
            // forget the last generation only when there is a new one to make
            reset();

            InferenceService inference = inferenceServices.forAI(modelPicker.getAi());
            UI ui = UI.getCurrent();
            generating = true;
            updateControls();
            try (InferenceSession _ = InferenceSession.open("arc-outline"); UsageContext _ = UsageContext.open(manuscript);
                 Runs.Binding _ = floating.bind()) {
                running = inference.stream(service.toPayload(prompt), modelPicker.getProtocol(), schema, tools.functions(),
                        callback(ui));
            } catch (Exception e) {
                // nothing runs, do not leave the controls frozen
                generating = false;
                running = null;
                updateControls();
                throw e;
            }
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            // a provider that can't take a response schema or call functions
            Notification.warning(e.getMessage());
        } catch (Exception e) {
            // most likely a prompt that is not a valid template
            Notification.error(T.localized(CANT_GENERATE).formatted(StringUtils.defaultIfBlank(e.getMessage(), e.toString())));
        }
    }

    private InferenceService.InferenceAsyncCallback callback(UI ui) {
        return new InferenceService.InferenceAsyncCallback() {
            // what the model writes reaches the dialog at most every so often, with the text so far
            private final UIUpdateThrottle shown = new UIUpdateThrottle(ui);

            @Override
            public void onChunk(InferenceService.InferenceAsyncController controller, InferenceService.ChunkType chunkType, String text) {
                String soFar = collect(chunkType, text);
                shown.update(chunkType, () -> show(chunkType, soFar));
                controller.continueInference();
            }

            @Override
            public void onCompletion() {
                finish(ui, shown, null);
                ended(ui, false);
            }

            @Override
            public void onCancel() {
                finish(ui, shown, null);
            }

            @Override
            public void onError(Throwable exception) {
                finish(ui, shown, exception);
                ended(ui, true);
            }

            @Override
            public boolean isDead() {
                return running != null && running.isCancelled();
            }
        };
    }

    /** Adds a piece to the thinking or the answer, on the stream's thread; the text so far. */
    private String collect(InferenceService.ChunkType type, String text) {
        StringBuilder target = type == InferenceService.ChunkType.REASONING ? reasoning : output;
        synchronized (target) {
            return target.append(text).toString();
        }
    }

    /** Shows the thinking or the answer so far, in the page. */
    private void show(InferenceService.ChunkType type, String soFar) {
        if (type == InferenceService.ChunkType.REASONING) {
            reasoningMarkdown.setContent(soFar);
            reasoningScroll.setVisible(true);
            reasoningHeading.setVisible(true);
        } else {
            // what has arrived of the answer; nothing changes until there is something to read
            JsonNode partial = PartialJson.parse(soFar);
            if (partial != null && partial.isObject()) {
                showPartial(partial);
            }
        }
    }

    /** The run ended by itself (not stopped): tells the user, see {@code NotificationService}. */
    private void ended(UI ui, boolean failed) {
        ui.access(() -> {
            DesktopNotifier notifier = new DesktopNotifier(ui);
            if (failed) {
                notifier.failed(notificationSource(), false, manuscript.getName());
            } else {
                notifier.finished(notificationSource(), false, manuscript.getName());
            }
        });
    }

    private void finish(UI ui, UIUpdateThrottle shown, Throwable error) {
        ui.access(() -> {
            shown.flush();
            generating = false;
            running = null;
            if (error != null) {
                UIUtils.inferenceError(loc, error);
            } else {
                String problem = StringUtils.isBlank(output) ? T.localized(THE_MODEL_DID_NOT_ANSWER) : accept(output.toString());
                if (problem != null) {
                    showStatus(problem);
                }
            }
            updateControls();
            UIPushGuard.push(ui);
        });
    }

    private void stop() {
        CancellationToken token = running;
        if (token != null) {
            token.cancel();
        }
    }

    // --- display ---

    /** Forgets the last generation. */
    private void reset() {
        reasoning.setLength(0);
        output.setLength(0);
        clearResult();
        reasoningMarkdown.setContent("");
        reasoningScroll.setVisible(false);
        reasoningHeading.setVisible(false);
        status.setVisible(false);
    }

    private void showStatus(String message) {
        status.setText(message);
        status.setVisible(true);
    }

    /** Freezes the controls while the model runs; the button that starts it then stops it. */
    private void updateControls() {
        modelPicker.setEnabled(!generating);
        promptArea.setEnabled(!generating);
        setInputsEnabled(!generating);
        toolsButton.setEnabled(!generating);
        floating.setRunning(generating);
        saveButton.setEnabled(!generating && hasResult());

        generateButton.setText(generating ? T.localized(STOP) : T.localized(GENERATE));
        generateButton.setIcon((generating ? Solid.STOP : Solid.WAND_MAGIC_SPARKLES).create());
        generateButton.setThemeName(generating ? "error primary" : "primary");
    }

    /** A hint in the place of the result, when there is none yet. */
    protected final Component emptyHint(String text) {
        Div empty = new Div(new Span(text));
        empty.addClassName(ArcOutlineStyles.EMPTY);
        return empty;
    }

    /** The text of a field of a JSON object, null when it is missing or not a text. */
    protected static String text(JsonNode node, String field) {
        JsonNode value = node.get(field);
        return value != null && value.isTextual() ? value.asText() : null;
    }
}
