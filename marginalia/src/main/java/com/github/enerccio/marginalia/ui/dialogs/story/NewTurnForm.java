package com.github.enerccio.marginalia.ui.dialogs.story;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.marginalia.domain.components.TurnInput;
import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.Restorable;
import com.github.enerccio.llm.commons.ui.RestorableState;
import com.github.enerccio.llm.commons.ui.widgets.ResizableTextArea;
import com.github.enerccio.marginalia.ui.widgets.NarrativePovField;
import com.google.gson.JsonObject;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import org.apache.commons.lang3.StringUtils;

/**
 * The fields of the "new turn" popover of a story tab (scene, POV, present characters, instructions) and what the user
 * typed in them. The tab puts {@link #createContent} into a popover of its own size and position.
 */
@Extendable
public class NewTurnForm implements Restorable {

    private final Localization loc;

    private TextArea sceneSettingField;
    @PublicAPI(from = "1.2.0", type = TextField.class)
    private TextField povCharacterField;
    @PublicAPI(from = "1.2.0", type = TextArea.class)
    private TextArea presentCharactersField;
    private TextArea instructionsField;
    private NarrativePovField narrativePovField;
    private Button generateButton;
    private Button impersonateButton;

    private String pendingSceneSetting = "";
    private String pendingPovCharacter = "";
    private String pendingPresentCharacters = "";
    private String pendingInstructions = "";
    private String pendingNarrativePov = "";
    private boolean editedByUser = false;
    private Runnable onChange;
    private Runnable onImpersonate;

    public NewTurnForm(Localization loc) {
        this.loc = loc;
    }

    /**
     * @param onGenerate runs when the generate button is clicked
     */
    @PublicAPI(from = "1.2.0",
            returns = @APIReturn(type = VerticalLayout.class),
            parameters = {@APIParameter(name = "onGenerate", type = Runnable.class)},
            locals = {@APILocals(name = "content", type = VerticalLayout.class),
                    @APILocals(name = "title", type = Span.class),
                    @APILocals(name = "generateBtn", type = Button.class),
                    @APILocals(name = "impersonateBtn", type = Button.class)})
    public VerticalLayout createContent(Runnable onGenerate) {
        VerticalLayout content = new VerticalLayout();
        content.setPadding(true);
        content.setSpacing(false);

        Span title = new Span(loc.getValue(M_L.LABEL_NEW_TURN_INSTRUCTIONS));
        title.addClassName(CssStyles.TEXT_BOLD);

        sceneSettingField = new TextArea(loc.getValue(M_L.LABEL_SCENE_SETTING));
        sceneSettingField.setWidthFull();
        ResizableTextArea.install(loc, sceneSettingField, "100px");
        sceneSettingField.addValueChangeListener(e -> {
            pendingSceneSetting = e.getValue();
            editedByUser = true;
            fireChanged(e.isFromClient());
        });

        povCharacterField = new TextField(loc.getValue(M_L.LABEL_POV_CHARACTER));
        povCharacterField.setWidthFull();
        povCharacterField.addValueChangeListener(e -> {
            pendingPovCharacter = e.getValue();
            editedByUser = true;
            fireChanged(e.isFromClient());
        });

        narrativePovField = new NarrativePovField(loc, povCharacterField, pendingNarrativePov);
        narrativePovField.onChange(fromClient -> {
            pendingNarrativePov = narrativePovField.getValue();
            editedByUser = true;
            fireChanged(fromClient);
        });

        presentCharactersField = new TextArea(loc.getValue(M_L.LABEL_PRESENT_CHARACTERS));
        presentCharactersField.setWidthFull();
        ResizableTextArea.install(loc, presentCharactersField, "80px");
        presentCharactersField.addValueChangeListener(e -> {
            pendingPresentCharacters = e.getValue();
            editedByUser = true;
            fireChanged(e.isFromClient());
        });

        instructionsField = new TextArea(loc.getValue(M_L.LABEL_INSTRUCTIONS));
        instructionsField.setWidthFull();
        ResizableTextArea.install(loc, instructionsField, "120px");
        instructionsField.addValueChangeListener(e -> {
            pendingInstructions = e.getValue();
            editedByUser = true;
            fireChanged(e.isFromClient());
        });

        Button generateBtn = new Button(loc.getValue(M_L.LABEL_GENERATE), Solid.PLAY.create(), event -> onGenerate.run());
        generateBtn.setThemeName("primary small");
        generateBtn.setWidthFull();
        generateButton = generateBtn;

        Button impersonateBtn = new Button(loc.getValue(L.LABEL_IMPERSONATE), Solid.PEN_FANCY.create(), event -> {
            if (onImpersonate != null) {
                onImpersonate.run();
            }
        });
        impersonateBtn.setThemeName("tertiary small");
        impersonateBtn.setVisible(onImpersonate != null);
        impersonateButton = impersonateBtn;

        content.add(title, sceneSettingField, narrativePovField.getRow(), narrativePovField.getCheckbox(), presentCharactersField, instructionsField, impersonateBtn, generateBtn);
        return content;
    }

    /**
     * Shows the button that lets the model draft the instructions in the place of the author.
     *
     * @param onImpersonate runs when the button is clicked, {@code null} hides the button
     */
    @PublicAPI(from = "1.5.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "onImpersonate", type = Runnable.class)})
    public void setOnImpersonate(Runnable onImpersonate) {
        this.onImpersonate = onImpersonate;
        if (impersonateButton != null) {
            impersonateButton.setVisible(onImpersonate != null);
        }
    }

    /**
     * Puts the text into the instructions, as if the user typed it.
     */
    @PublicAPI(from = "1.5.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "instructions", type = String.class)})
    public void setInstructions(String instructions) {
        pendingInstructions = StringUtils.defaultString(instructions);
        editedByUser = true;
        if (instructionsField != null) {
            instructionsField.setValue(pendingInstructions);
        }
        fireChanged(true);
    }

    /**
     * Puts the name into the POV character, as if the user typed it.
     */
    @PublicAPI(from = "1.5.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "povCharacter", type = String.class)})
    public void setPovCharacter(String povCharacter) {
        pendingPovCharacter = StringUtils.defaultString(povCharacter);
        editedByUser = true;
        if (povCharacterField != null) {
            povCharacterField.setValue(pendingPovCharacter);
        }
        fireChanged(true);
    }

    /**
     * Puts the text into the present characters, as if the user typed it.
     */
    @PublicAPI(from = "1.5.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "presentCharacters", type = String.class)})
    public void setPresentCharacters(String presentCharacters) {
        pendingPresentCharacters = StringUtils.defaultString(presentCharacters);
        editedByUser = true;
        if (presentCharactersField != null) {
            presentCharactersField.setValue(pendingPresentCharacters);
        }
        fireChanged(true);
    }

    /**
     * Shows the key that generates in the tooltip of the generate button.
     *
     * @param key the key combination, null for none
     */
    @PublicAPI(from = "1.5.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "key", type = String.class)})
    public void setGenerateShortcut(String key) {
        if (generateButton != null) {
            generateButton.setTooltipText(key == null ? null : loc.getValue(M_L.LABEL_GENERATE) + " (" + key + ")");
        }
    }

    /**
     * Puts the cursor into the instructions, the field the user fills most often.
     */
    @PublicAPI(from = "1.4.0",
            returns = @APIReturn(type = void.class))
    public void focusInstructions() {
        if (instructionsField != null) {
            instructionsField.focus();
        }
    }

    /**
     * Fills the fields from the last part of the branch, unless the user typed something that is not generated yet.
     */
    @PublicAPI(from = "1.2.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "lastMsg", type = ChatMessage.class)})
    public void syncIfUntouched(ChatMessage lastMsg) {
        if (!editedByUser) {
            syncFieldsFromState(lastMsg);
        }
    }

    @PublicAPI(from = "1.2.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "lastMsg", type = ChatMessage.class)})
    private void syncFieldsFromState(ChatMessage lastMsg) {
        if (lastMsg != null) {
            pendingSceneSetting = StringUtils.defaultString(lastMsg.getSceneSetting());
            pendingPovCharacter = StringUtils.defaultString(lastMsg.getPovCharacter());
            pendingPresentCharacters = StringUtils.defaultString(lastMsg.getPresentCharacters());
        }
        pendingInstructions = "";
        // for the one part it was written for, never for the next
        pendingNarrativePov = "";

        sceneSettingField.setValue(pendingSceneSetting);
        povCharacterField.setValue(pendingPovCharacter);
        presentCharactersField.setValue(pendingPresentCharacters);
        instructionsField.setValue(pendingInstructions);
        narrativePovField.setValue(pendingNarrativePov);
    }

    /**
     * The typed values go into a turn, the next opening of the popover shows the last part again.
     */
    @PublicAPI(from = "1.2.0",
            returns = @APIReturn(type = TurnInput.class))
    public TurnInput consume() {
        editedByUser = false;
        return toTurnInput();
    }

    @PublicAPI(from = "1.2.0",
            returns = @APIReturn(type = TurnInput.class))
    public TurnInput toTurnInput() {
        return new TurnInput(pendingSceneSetting, pendingPovCharacter, pendingPresentCharacters, pendingInstructions, pendingNarrativePov);
    }

    /**
     * Keeps what the user typed on the next opening of the popover, e.g. after the turn was discarded.
     */
    @PublicAPI(from = "1.2.0",
            returns = @APIReturn(type = void.class))
    public void keepTypedValues() {
        editedByUser = true;
    }

    /**
     * @param onChange runs after the user changed a field, the owner passes it on to the workspace autosave
     */
    @PublicAPI(from = "1.3.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "onChange", type = Runnable.class)})
    public void setOnChange(Runnable onChange) {
        this.onChange = onChange;
    }

    @PublicAPI(from = "1.3.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "fromClient", type = boolean.class)})
    private void fireChanged(boolean fromClient) {
        if (fromClient && onChange != null) {
            onChange.run();
        }
    }

    /**
     * The scene, the POV character, the present characters, the instructions and the point of view of this one part, as the user left them.
     */
    @PublicAPI(from = "1.3.0",
            returns = @APIReturn(type = JsonObject.class),
            locals = {@APILocals(name = "state", type = JsonObject.class)})
    @Override
    public JsonObject storeState() {
        JsonObject state = new JsonObject();
        state.addProperty("scene", pendingSceneSetting);
        state.addProperty("pov", pendingPovCharacter);
        state.addProperty("present", pendingPresentCharacters);
        state.addProperty("instructions", pendingInstructions);
        if (!pendingNarrativePov.isEmpty()) {
            state.addProperty("narrativePov", pendingNarrativePov);
        }
        state.addProperty("edited", editedByUser);
        return state;
    }

    /**
     * Fills the fields with the stored values (the fields are filled when they exist, otherwise the values wait for
     * them).
     */
    @PublicAPI(from = "1.3.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "self", type = JsonObject.class)})
    @Override
    public void restoreState(JsonObject self) {
        pendingSceneSetting = RestorableState.string(self, "scene", pendingSceneSetting);
        pendingPovCharacter = RestorableState.string(self, "pov", pendingPovCharacter);
        pendingPresentCharacters = RestorableState.string(self, "present", pendingPresentCharacters);
        pendingInstructions = RestorableState.string(self, "instructions", pendingInstructions);
        // not given: the turn is told the way of the book
        pendingNarrativePov = RestorableState.string(self, "narrativePov", "");
        if (sceneSettingField != null) {
            sceneSettingField.setValue(pendingSceneSetting);
            povCharacterField.setValue(pendingPovCharacter);
            presentCharactersField.setValue(pendingPresentCharacters);
            instructionsField.setValue(pendingInstructions);
            narrativePovField.setValue(pendingNarrativePov);
        }
        // the fields set it when their value changed
        editedByUser = RestorableState.bool(self, "edited", editedByUser);
    }

}
