package com.github.enerccio.marginalia.extensions.mangagenerator.ui;

import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.ui.widgets.DialogFocus;
import com.github.enerccio.llm.commons.ui.widgets.DialogShortcuts;
import com.github.enerccio.marginalia.extensions.mangagenerator.service.PromptData;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import org.apache.commons.lang3.StringUtils;

import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/**
 * Edits a text that may replace an inherited one (a prompt of a section replaces the prompt of the manga, which replaces the
 * built-in one): an empty text, or the inherited one, is saved as null, meaning "use the inherited".
 */
public class TextEditDialog extends Dialog {

    /**
     * @param current   the text that is set, null when the inherited text is used
     * @param inherited what null means; shown when nothing is set, null or empty when null means no text at all
     * @param type      the variables of a prompt, null for a text that is no template
     * @param onSave    gets the new text, null for the inherited one
     */
    public TextEditDialog(String title, String hint, String current, String inherited, Class<? extends PromptData> type, Consumer<String> onSave) {
        setHeaderTitle(title);
        setWidth("70vw");
        setHeight("70vh");

        PromptField prompt = type == null ? null : new PromptField(null, type, null);
        TextArea area = prompt == null ? new TextArea() : prompt;
        area.setWidthFull();
        // the text area fills what the helper text leaves and scrolls itself; the dialog body must not scroll too
        area.addClassName(CssStyles.MIN_HEIGHT_0);
        if (prompt == null) {
            area.setHelperText(hint);
        } else {
            prompt.setInherited(hint, inherited);
        }
        area.setValue(StringUtils.isNotBlank(current) ? current : StringUtils.defaultString(inherited));
        DialogFocus.onOpen(this, area);
        VerticalLayout content = new VerticalLayout(area);
        content.setSizeFull();
        content.setPadding(false);
        content.addClassNames(CssStyles.MIN_HEIGHT_0, CssStyles.OVERFLOW_HIDDEN);
        content.expand(area);
        add(content);

        Button save = new Button(T.localized(SAVE), e -> {
            String value = area.getValue();
            boolean useInherited = StringUtils.isBlank(value) || value.equals(inherited);
            onSave.accept(useInherited ? null : value);
            close();
        });
        save.setThemeName("primary");
        Button cancel = new Button(T.localized(CANCEL), e -> close());
        if (StringUtils.isNotEmpty(inherited)) {
            Button reset = new Button(T.localized(RESET_TO_DEFAULT), e -> area.setValue(inherited));
            reset.setThemeName("tertiary");
            getFooter().add(reset);
        }
        getFooter().add(cancel, save);
        DialogShortcuts.submitWith(save, area);
    }
}
