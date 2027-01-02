package com.github.enerccio.marginalia.ui.dialogs.story;

import com.github.enerccio.marginalia.domain.components.TurnInput;
import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.llm.commons.domain.traits.APIParameter;
import com.github.enerccio.llm.commons.domain.traits.APIReturn;
import com.github.enerccio.llm.commons.domain.traits.Extendable;
import com.github.enerccio.llm.commons.domain.traits.PublicAPI;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.widgets.ResizableTextArea;
import com.github.enerccio.marginalia.ui.widgets.NarrativePovField;
import com.vaadin.flow.component.HasComponents;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import org.apache.commons.lang3.StringUtils;

import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

/**
 * The turn details of a part (scene, POV, present characters, instructions): editable on the last part of the branch
 * only, the changes are saved with the part.
 */
@Extendable
public class TurnDetailsForm {

    private final TextArea sceneField;
    @PublicAPI(from = "1.14.1", type = TextField.class)
    private final TextField povField;
    @PublicAPI(from = "1.14.1", type = TextArea.class)
    private final TextArea presentField;
    private final TextArea instructionsField;
    private final NarrativePovField narrativePovField;

    private final Supplier<ChatMessage> current;
    private final BooleanSupplier isLast;
    private final Runnable save;

    /**
     * @param message the part the fields are filled from
     * @param current the part now, the card replaces its message with the saved one
     * @param isLast  whether the part is the last one of the branch now
     * @param save    saves the changed message
     */
    public TurnDetailsForm(Localization loc, ChatMessage message, Supplier<ChatMessage> current, BooleanSupplier isLast, Runnable save) {
        this.current = current;
        this.isLast = isLast;
        this.save = save;
        boolean last = isLast.getAsBoolean();

        sceneField = new TextArea(loc.getValue(M_L.LABEL_SCENE_SETTING), StringUtils.defaultString(message.getSceneSetting()), "");
        sceneField.setReadOnly(!last);
        sceneField.setWidthFull();
        ResizableTextArea.install(loc, sceneField, "100px");
        sceneField.addValueChangeListener(e -> {
            if (e.isFromClient() && isLast.getAsBoolean()) {
                current.get().setSceneSetting(e.getValue());
                save.run();
            }
        });

        povField = new TextField(loc.getValue(M_L.LABEL_POV_CHARACTER), StringUtils.defaultString(message.getPovCharacter()), "");
        povField.setReadOnly(!last);
        povField.setWidthFull();
        povField.addValueChangeListener(e -> {
            if (e.isFromClient() && isLast.getAsBoolean()) {
                current.get().setPovCharacter(e.getValue());
                save.run();
            }
        });

        narrativePovField = new NarrativePovField(loc, povField, message.getNarrativePov());
        narrativePovField.setReadOnly(!last);
        narrativePovField.onChange(fromClient -> {
            if (fromClient && isLast.getAsBoolean()) {
                current.get().setNarrativePov(StringUtils.trimToNull(narrativePovField.getValue()));
                save.run();
            }
        });

        presentField = new TextArea(loc.getValue(M_L.LABEL_PRESENT_CHARACTERS), StringUtils.defaultString(message.getPresentCharacters()), "");
        presentField.setReadOnly(!last);
        presentField.setWidthFull();
        ResizableTextArea.install(loc, presentField, "80px");
        presentField.addValueChangeListener(e -> {
            if (e.isFromClient() && isLast.getAsBoolean()) {
                current.get().setPresentCharacters(e.getValue());
                save.run();
            }
        });

        instructionsField = new TextArea(loc.getValue(M_L.LABEL_INSTRUCTIONS), StringUtils.defaultString(message.getInstructions()), "");
        instructionsField.setReadOnly(!last);
        instructionsField.setWidthFull();
        ResizableTextArea.install(loc, instructionsField, "120px");
        instructionsField.addValueChangeListener(e -> {
            if (e.isFromClient() && isLast.getAsBoolean()) {
                current.get().setInstructions(e.getValue());
                save.run();
            }
        });
    }

    @PublicAPI(from = "1.2.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "container", type = HasComponents.class)})
    public void addTo(HasComponents container) {
        container.add(sceneField, narrativePovField.getRow(), narrativePovField.getCheckbox(), presentField, instructionsField);
    }

    @PublicAPI(from = "1.2.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "isLast", type = boolean.class)})
    public void setLastMessage(boolean isLast) {
        sceneField.setReadOnly(!isLast);
        povField.setReadOnly(!isLast);
        narrativePovField.setReadOnly(!isLast);
        presentField.setReadOnly(!isLast);
        instructionsField.setReadOnly(!isLast);
    }

    /** The part the details belong to, as it is now. */
    @PublicAPI(from = "1.14.1",
            returns = @APIReturn(type = ChatMessage.class))
    public ChatMessage getMessage() {
        return current.get();
    }

    /** Puts a POV character into the field and saves it with the part, as if it was typed; nothing when the part is not the last one. */
    @PublicAPI(from = "1.14.1",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "povCharacter", type = String.class)})
    public void setPovCharacter(String povCharacter) {
        if (!isLast.getAsBoolean()) {
            return;
        }
        povField.setValue(StringUtils.defaultString(povCharacter));
        current.get().setPovCharacter(povField.getValue());
        save.run();
    }

    /** Puts the present characters into the field and saves them with the part, as if they were typed; nothing when it is not the last one. */
    @PublicAPI(from = "1.14.1",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "presentCharacters", type = String.class)})
    public void setPresentCharacters(String presentCharacters) {
        if (!isLast.getAsBoolean()) {
            return;
        }
        presentField.setValue(StringUtils.defaultString(presentCharacters));
        current.get().setPresentCharacters(presentField.getValue());
        save.run();
    }

    @PublicAPI(from = "1.2.0",
            returns = @APIReturn(type = TurnInput.class))
    public TurnInput toTurnInput() {
        return new TurnInput(sceneField.getValue(), povField.getValue(), presentField.getValue(), instructionsField.getValue(),
                narrativePovField.getValue());
    }

}
