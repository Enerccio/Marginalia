package com.github.enerccio.marginalia.ui.components;

import com.flowingcode.vaadin.addons.fontawesome.FontAwesome.Solid;
import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.ui.widgets.ResizableTextArea;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.marginalia.loc.MarginaliaLocalization;
import com.github.enerccio.marginalia.ui.dialogs.ShortVersionDialog;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.data.value.ValueChangeMode;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.function.BiConsumer;
import java.util.function.Function;

/**
 * The short version of a lore entry under its content: a check box and, while it is ticked, the text, what is sent when the
 * filter matches, what it saves, and a button that lets a model write it. A text whose entry changed since it was written says
 * so, until it is written again or the author says that it still fits.
 */
@Configurable
public class ShortVersionEditor extends VerticalLayout {

    /** Saves one field of the entry, as the editor the component is in does it. */
    public interface Saver {

        /**
         * @param guarded a text: not saved over one that was changed elsewhere meanwhile
         * @return whether it was saved
         */
        <T> boolean save(Function<LorebookEntry, T> getter, BiConsumer<LorebookEntry, T> setter, T value, boolean guarded);
    }

    @Autowired
    private MarginaliaLocalization loc;

    private final LorebookEntry entry;
    private final LorebookTokens tokens;
    private final Saver saver;

    private Checkbox enabled;
    private Select<Boolean> onMatch;
    private TextArea text;
    private Button write;
    private Span size;
    private Span outdated;
    private Button stillFits;
    private VerticalLayout body;
    private boolean readOnly;

    /**
     * @param entry the entry the editor shows and keeps up to date, its state is read again by {@link #refresh}
     */
    public ShortVersionEditor(LorebookEntry entry, LorebookTokens tokens, Saver saver) {
        this.entry = entry;
        this.tokens = tokens;
        this.saver = saver;
    }

    public ShortVersionEditor create() {
        setWidthFull();
        setPadding(false);
        setSpacing(false);

        enabled = new Checkbox(loc.getValue(M_L.LABEL_SHORT_VERSION));
        UIUtils.addTooltip(enabled, loc.getValue(M_L.HELP_SHORT_VERSION));
        enabled.addValueChangeListener(event -> {
            if (event.isFromClient()) {
                saver.save(LorebookEntry::isShortVersionEnabled, LorebookEntry::setShortVersionEnabled, Boolean.TRUE.equals(event.getValue()), false);
                refresh();
            }
        });

        text = new TextArea();
        text.setAriaLabel(loc.getValue(M_L.LABEL_SHORT_VERSION));
        text.setWidthFull();
        ResizableTextArea.install(loc, text, "90px");
        text.setValueChangeMode(ValueChangeMode.LAZY);
        text.addValueChangeListener(event -> {
            if (event.isFromClient()) {
                saveText(event.getValue(), true);
            }
        });

        onMatch = new Select<>();
        onMatch.setLabel(loc.getValue(M_L.LABEL_SHORT_VERSION_ON_MATCH));
        onMatch.setItems(false, true);
        onMatch.setItemLabelGenerator(brief -> loc.getValue(brief ? M_L.LABEL_SEND_SHORT_VERSION : M_L.LABEL_SEND_FULL_ENTRY));
        onMatch.addValueChangeListener(event -> {
            if (event.isFromClient() && event.getValue() != null) {
                saver.save(LorebookEntry::isShortVersionOnMatch, LorebookEntry::setShortVersionOnMatch, event.getValue(), false);
            }
        });

        write = new Button(loc.getValue(M_L.LABEL_WRITE_WITH_MODEL), Solid.WAND_MAGIC_SPARKLES.create(), event -> new ShortVersionDialog(entry, draft -> {
            saveText(draft, false);
            text.setValue(draft);
        }).create().open());

        size = new Span();
        size.addClassName(CssStyles.HINT_TEXT);
        outdated = new Span(loc.getValue(M_L.MSG_SHORT_VERSION_OUTDATED));
        outdated.addClassName(CssStyles.TEXT_ERROR);
        stillFits = new Button(loc.getValue(M_L.LABEL_SHORT_VERSION_STILL_FITS), event -> {
            saver.save(LorebookEntry::getShortVersionBasis, (target, basis) -> target.confirmShortVersion(), entry.getShortVersionBasis(), false);
            refresh();
        });
        stillFits.addThemeVariants(ButtonVariant.LUMO_SMALL);

        HorizontalLayout state = row(size, outdated, stillFits);
        body = new VerticalLayout(text, row(onMatch, write), state);
        body.setPadding(false);
        body.setSpacing(false);
        add(enabled, body);
        refresh();
        return this;
    }

    private static HorizontalLayout row(com.vaadin.flow.component.Component... components) {
        HorizontalLayout row = new HorizontalLayout(components);
        row.setAlignItems(FlexComponent.Alignment.BASELINE);
        row.addClassName(CssStyles.FLEX_WRAP);
        return row;
    }

    private void saveText(String value, boolean guarded) {
        saver.save(LorebookEntry::getShortVersion, LorebookEntry::writeShortVersion, value, guarded);
        refreshState();
    }

    /** Shows the entry as it is now. */
    public void refresh() {
        enabled.setValue(entry.isShortVersionEnabled());
        body.setVisible(entry.isShortVersionEnabled());
        text.setValue(StringUtils.defaultString(entry.getShortVersion()));
        onMatch.setValue(entry.isShortVersionOnMatch());
        refreshState();
    }

    /** What the short version saves and whether it is out of date: also after a change of the content. */
    public void refreshState() {
        try {
            size.setText(entry.getShortVersion() == null ? "" : String.format(loc.getValue(M_L.MSG_SHORT_VERSION_TOKENS),
                    tokens.format(tokens.estimate(entry.getShortVersion())), tokens.format(tokens.of(entry))));
        } catch (Exception e) {
            UIUtils.internalServerError(loc, e);
        }
        outdated.setVisible(entry.isShortVersionOutdated());
        stillFits.setVisible(entry.isShortVersionOutdated() && !readOnly);
    }

    public void setReadOnly(boolean readOnly) {
        this.readOnly = readOnly;
        enabled.setReadOnly(readOnly);
        text.setReadOnly(readOnly);
        onMatch.setReadOnly(readOnly);
        write.setEnabled(!readOnly);
        refreshState();
    }

    // for the tests

    public Checkbox getEnabledBox() {
        return enabled;
    }

    public TextArea getTextField() {
        return text;
    }

    public Select<Boolean> getOnMatchSelect() {
        return onMatch;
    }

    public Span getOutdatedSpan() {
        return outdated;
    }

    public Button getStillFitsButton() {
        return stillFits;
    }
}
