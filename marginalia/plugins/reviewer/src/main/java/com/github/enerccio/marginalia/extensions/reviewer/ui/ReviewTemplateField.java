package com.github.enerccio.marginalia.extensions.reviewer.ui;

import com.github.enerccio.llm.commons.domain.service.TemplateService;
import com.github.enerccio.llm.commons.loc.Localization;

import com.github.enerccio.llm.commons.CssStyles;
import com.github.enerccio.llm.commons.ui.widgets.ResizableTextArea;
import com.github.enerccio.llm.commons.ui.widgets.TemplateHints;
import com.github.enerccio.llm.commons.ui.widgets.TextAreaPopoverComponent;
import com.github.enerccio.marginalia.extensions.reviewer.model.ReviewTemplateData;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import static com.github.enerccio.marginalia.extensions.reviewer.ReviewerLocalization.*;

/**
 * A template of the reviewer: a text area whose info icon lists the variables and macros and fills in the built-in text (also the
 * placeholder of the empty field). The template is checked when it is changed.
 */
@Configurable(preConstruction = true)
class ReviewTemplateField extends TextAreaPopoverComponent {

    @Autowired
    private Localization loc;

    @Autowired
    private TemplateService templateService;

    private final String help;

    /**
     * @param help    shown under the field while there is no warning, null for none
     * @param builtIn the built-in template
     */
    ReviewTemplateField(String label, String help, String builtIn, String height) {
        super(label);
        this.help = help;
        setWidthFull();
        setPlaceholder(builtIn);
        setHelperText(help);
        ResizableTextArea.install(loc, this, height);

        VerticalLayout variables = new VerticalLayout();
        variables.setPadding(true);
        variables.setSpacing(true);
        variables.setWidth("380px");
        Span header = new Span(T.localized(VARIABLES_OF_THE_REVIEW));
        header.addClassNames(CssStyles.TEXT_BOLD, CssStyles.TEXT_M);
        variables.add(header, variable("part", THE_PART_UNDER_REVIEW), variable("story", THE_EARLIER_PARTS),
                variable("summaries", THE_SUMMARIES_BEFORE_THE_PART), variable("lore", THE_LORE_OF_THE_PART));
        setPopoverContent(variables);
        addPopoverContent(TemplateHints.create(loc, this, getPopover(), ReviewTemplateData.class, builtIn));

        addValueChangeListener(e -> check());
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
            TemplateService.ValidationResult result = templateService.isValidTemplate(getValue(), "reviewer", ReviewTemplateData.class);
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
