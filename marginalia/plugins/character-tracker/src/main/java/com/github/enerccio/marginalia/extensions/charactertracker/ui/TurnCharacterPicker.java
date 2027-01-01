package com.github.enerccio.marginalia.extensions.charactertracker.ui;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.ui.widgets.LazyContextMenu;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterBook;
import com.github.enerccio.marginalia.extensions.charactertracker.model.StoryCharacter;
import com.github.enerccio.marginalia.extensions.charactertracker.service.CharacterTrackerService;
import com.github.enerccio.marginalia.ui.dialogs.story.NewTurnForm;
import com.github.enerccio.marginalia.ui.dialogs.story.TurnDetailsForm;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import org.apache.commons.lang3.StringUtils;

import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.charactertracker.CharacterTrackerLocalization.*;

/**
 * A button at the end of the POV character and the present characters of the new turn, and of the turn details of a part, that lists the characters
 * of the book; a click on a name puts it into the field (the POV character is replaced, the name is added to the
 * present characters). A click with Ctrl (Cmd on a Mac) adds the name in both fields and leaves the list open for the next one. The fields stay free text, so a name can still be typed.
 */
public final class TurnCharacterPicker {

    private TurnCharacterPicker() {
    }

    /**
     * Adds the buttons to the fields of the new turn. The characters are read each time a list opens.
     */
    public static void attach(NewTurnForm form, TextField pov, TextArea present, Manuscript manuscript,
                              CharacterTrackerService service) {
        attach(pov, present, manuscript, service, form::setPovCharacter, form::setPresentCharacters);
    }

    /**
     * Adds the buttons to the fields of the turn details of a part; a pick is saved with the part. They are shown while the details can be
     * changed, see {@link #setVisible}.
     */
    public static void attach(TurnDetailsForm form, TextField pov, TextArea present, Manuscript manuscript,
                              CharacterTrackerService service) {
        attach(pov, present, manuscript, service, form::setPovCharacter, form::setPresentCharacters);
        setVisible(pov, present, !pov.isReadOnly());
    }

    private static void attach(TextField pov, TextArea present, Manuscript manuscript, CharacterTrackerService service,
                               Consumer<String> setPov, Consumer<String> setPresent) {
        pov.setSuffixComponent(createButton(manuscript, service, T.localized(PICK_THE_POV_CHARACTER),
                (name, add) -> setPov.accept(add ? withName(pov.getValue(), name) : name)));
        present.setSuffixComponent(createButton(manuscript, service, T.localized(ADD_A_PRESENT_CHARACTER),
                (name, _) -> setPresent.accept(withName(present.getValue(), name))));
    }

    /**
     * Shows or hides the buttons of the fields that have them.
     */
    public static void setVisible(TextField pov, TextArea present, boolean visible) {
        for (Component button : new Component[]{pov.getSuffixComponent(), present.getSuffixComponent()}) {
            if (button != null) {
                button.setVisible(visible);
            }
        }
    }

    /**
     * Removes the buttons, when the extension is unloaded.
     */
    public static void detach(TextField pov, TextArea present) {
        pov.setSuffixComponent(null);
        present.setSuffixComponent(null);
    }

    /** What a click on a name does; {@code add}: with Ctrl or Cmd, the name goes to the ones in the field. */
    private interface Pick {
        void accept(String name, boolean add);
    }

    private static Button createButton(Manuscript manuscript, CharacterTrackerService service, String tooltip,
                                       Pick onPick) {
        Button button = new Button(Solid.USER_PLUS.create());
        button.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_ICON, ButtonVariant.LUMO_SMALL);
        button.setTooltipText(tooltip);
        button.getElement().setAttribute("aria-label", tooltip);

        // the characters may have been added or renamed since the form was built: the list is read before each opening, never while it is
        // open (the browser would keep showing items the server has dropped, and a click on them does nothing)
        LazyContextMenu[] menu = new LazyContextMenu[1];
        menu[0] = new LazyContextMenu(button, () -> {
            menu[0].removeAll();
            boolean any = false;
            for (StoryCharacter character : book(manuscript, service).sortedCharacters()) {
                if (StringUtils.isNotBlank(character.getName())) {
                    String name = character.getName().strip();
                    // the browser closes the list on a click before the server knows the keys, so the items keep it open and a plain click closes it
                    menu[0].addItem(name, click -> {
                        boolean add = click.isCtrlKey() || click.isMetaKey();
                        if (!add) {
                            menu[0].close();
                        }
                        onPick.accept(name, add);
                    }).setKeepOpen(true);
                    any = true;
                }
            }
            if (!any) {
                menu[0].addItem(T.localized(THERE_ARE_NO_CHARACTERS_YET)).setEnabled(false);
            }
        });
        menu[0].setOpenOnClick(true);
        return button;
    }

    private static CharacterBook book(Manuscript manuscript, CharacterTrackerService service) {
        try {
            // the story view keeps the book it was opened with, the characters may have been saved since
            return service.load(manuscript);
        } catch (Exception e) {
            return service.read(manuscript);
        }
    }

    /**
     * The names of a field with the name added at the end, unchanged when it is there already.
     */
    static String withName(String present, String name) {
        String current = StringUtils.defaultString(present);
        for (String part : current.split("[,;\\n]")) {
            if (part.strip().equalsIgnoreCase(name)) {
                return current;
            }
        }
        String base = StringUtils.stripEnd(current, " \t\r\n,;");
        return base.isEmpty() ? name : base + ", " + name;
    }
}
