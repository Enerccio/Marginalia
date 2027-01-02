package com.github.enerccio.marginalia.extensions.mangagenerator.ui;

import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.domain.service.TemplateService;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.widgets.ResizableTextArea;
import com.github.enerccio.llm.commons.ui.widgets.TemplateHints;
import com.github.enerccio.llm.commons.ui.widgets.TextAreaPopoverComponent;
import com.github.enerccio.marginalia.extensions.mangagenerator.service.PromptData;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/**
 * A prompt: a text area whose info icon lists the variables and macros and fills in the text that is used without one of its own. The template is
 * checked when it is changed.
 */
@Configurable(preConstruction = true)
public class PromptField extends TextAreaPopoverComponent {

    @Autowired
    private Localization loc;

    @Autowired
    private TemplateService templateService;

    private final Class<? extends PromptData> type;
    private String help;
    private String inherited = "";

    /**
     * @param label  null for none
     * @param type   the variables of the prompt
     * @param height null when the field is sized by what it is in
     */
    public PromptField(String label, Class<? extends PromptData> type, String height) {
        super(label);
        this.type = type;
        setWidthFull();
        if (height != null) {
            ResizableTextArea.install(loc, this, height);
        }

        VerticalLayout hints = new VerticalLayout();
        hints.setWidth("380px");
        Button fill = new Button(loc.getValue(L.LABEL_FILL_DEFAULT), _ -> {
            setValue(inherited);
            getPopover().close();
        });
        fill.setThemeName("primary small");
        fill.setWidthFull();
        Span header = new Span(loc.getValue(L.LABEL_AVAILABLE_VARIABLES));
        header.addClassNames(CssStyles.TEXT_BOLD, CssStyles.TEXT_M);
        hints.add(fill, header);
        sample().described().forEach((name, description) -> hints.add(variable(name, description)));
        hints.add(TemplateHints.createMacroList(loc));
        setPopoverContent(hints);

        addValueChangeListener(_ -> check());
    }

    /**
     * @param help      shown under the field while there is no warning
     * @param inherited the prompt that is used while the field is empty
     */
    public void setInherited(String help, String inherited) {
        this.help = help;
        this.inherited = StringUtils.defaultString(inherited);
        setPlaceholder(this.inherited);
        check();
    }

    private PromptData sample() {
        try {
            return type.getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }

    private static VerticalLayout variable(String name, String description) {
        Span signature = new Span("{{" + name + "}}");
        signature.addClassNames(CssStyles.TEXT_MONOSPACE, CssStyles.TEXT_BOLD, CssStyles.TEXT_PRIMARY);
        Span text = new Span(T.localized(description));
        text.addClassNames(CssStyles.TEXT_S, CssStyles.TEXT_SECONDARY);
        VerticalLayout item = new VerticalLayout(signature, text);
        item.setPadding(false);
        item.setSpacing(false);
        return item;
    }

    private void check() {
        setInvalid(false);
        setErrorMessage(null);
        setHelperText(help);
        if (StringUtils.isBlank(getValue())) {
            return;
        }
        try {
            TemplateService.ValidationResult result = templateService.isValidTemplate(getValue(), "mangaGenerator", type);
            if (!result.isValid()) {
                setErrorMessage(result.errorMessage());
                setInvalid(true);
            } else if (result.hasWarnings()) {
                TemplateHints.showWarnings(loc, this, result);
            }
        } catch (Exception e) {
            setErrorMessage(e.getMessage());
            setInvalid(true);
        }
    }
}
