package com.github.enerccio.marginalia.ui.widgets;

import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.marginalia.loc.M_L;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.HasSize;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import org.apache.commons.lang3.StringUtils;

import java.util.function.Consumer;

/**
 * Lets the author tell one part in another way than the book says: a checkbox under the field of the POV character. Ticked, that field
 * gives half of its row to one for the point of view of this part. Not a component itself: the form adds {@link #getRow()} in the place of
 * the POV character, and {@link #getCheckbox()} under it.
 */
public class NarrativePovField {

    private final Checkbox checkbox;
    private final TextArea text;
    private final HorizontalLayout row;
    private boolean readOnly;

    /**
     * @param povCharacter the field of the POV character, it goes into the row
     * @param value        the point of view of the part, blank for the one of the book
     */
    public <C extends Component & HasSize> NarrativePovField(Localization loc, C povCharacter, String value) {
        checkbox = new Checkbox(loc.getValue(M_L.LABEL_OVERRIDE_POV));
        checkbox.setTooltipText(loc.getValue(M_L.HELP_OVERRIDE_POV));

        text = new TextArea(loc.getValue(M_L.LABEL_POV_OF_PART));
        text.setPlaceholder(loc.getValue(M_L.MSG_POV_OF_PART_EXAMPLE));
        text.setMinRows(1);
        text.setMaxRows(8);
        text.setWidthFull();
        text.addClassName(CssStyles.MIN_WIDTH_0);

        povCharacter.setWidthFull();
        povCharacter.addClassName(CssStyles.MIN_WIDTH_0);
        row = new HorizontalLayout(povCharacter, text);
        row.setWidthFull();
        row.setAlignItems(FlexComponent.Alignment.START);

        checkbox.addValueChangeListener(e -> {
            update();
            if (e.isFromClient() && e.getValue()) {
                text.focus();
            }
        });
        setValue(value);
    }

    public HorizontalLayout getRow() {
        return row;
    }

    public Checkbox getCheckbox() {
        return checkbox;
    }

    public TextArea getTextField() {
        return text;
    }

    /** @return the point of view of this part, empty for the one of the book (not ticked, or nothing written) */
    public String getValue() {
        return checkbox.getValue() ? text.getValue().strip() : "";
    }

    public void setValue(String value) {
        text.setValue(StringUtils.defaultString(value));
        checkbox.setValue(StringUtils.isNotBlank(value));
        update();
    }

    /** A part that can't be changed shows the checkbox only when it is ticked. */
    public void setReadOnly(boolean readOnly) {
        this.readOnly = readOnly;
        checkbox.setReadOnly(readOnly);
        text.setReadOnly(readOnly);
        update();
    }

    /** @param listener is told when the value changed, with whether the author did it */
    public void onChange(Consumer<Boolean> listener) {
        checkbox.addValueChangeListener(e -> listener.accept(e.isFromClient()));
        text.addValueChangeListener(e -> listener.accept(e.isFromClient()));
    }

    private void update() {
        text.setVisible(checkbox.getValue());
        checkbox.setVisible(!readOnly || checkbox.getValue());
    }
}
