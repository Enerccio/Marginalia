package com.github.enerccio.marginalia.ui.dialogs;

import com.github.enerccio.llm.commons.ui.LLMInteract;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.loc.Localization;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.representer.Representer;

@Configurable
@Extendable
public class PromptDialog extends Dialog implements LLMInteract {

    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    private static final String FORMAT_YAML = "YAML";
    private static final String FORMAT_JSON = "JSON";
    private static final String FORMAT_RAW = "Raw";

    @Autowired
    private Localization loc;

    private final String prompt;
    private TextArea textArea;
    private ComboBox<String> formatCombo;

    public PromptDialog(String prompt) {
        this.prompt = prompt;
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "mainLayout", type = VerticalLayout.class),
                    @APILocals(name = "topBar", type = HorizontalLayout.class),
                    @APILocals(name = "closeButton", type = Button.class),
                    @APILocals(name = "footerLayout", type = HorizontalLayout.class)})
    public void create() {
        setHeaderTitle(loc.getValue(M_L.LABEL_SHOW_PROMPT));
        setWidth("850px");
        setHeight("650px");
        setResizable(true);
        setDraggable(true);

        VerticalLayout mainLayout = new VerticalLayout();
        mainLayout.setSizeUndefined();
        mainLayout.setPadding(false);
        mainLayout.setSpacing(true);

        HorizontalLayout topBar = new HorizontalLayout();
        topBar.setWidthFull();
        topBar.setJustifyContentMode(FlexComponent.JustifyContentMode.END);

        formatCombo = new ComboBox<>();
        formatCombo.setItems(FORMAT_YAML, FORMAT_JSON, FORMAT_RAW);
        formatCombo.setItemLabelGenerator(format -> FORMAT_RAW.equals(format) ? loc.getValue(M_L.LABEL_RAW) : format);
        formatCombo.setValue(FORMAT_YAML);
        formatCombo.setWidth("120px");
        formatCombo.addValueChangeListener(e -> updatePromptView(e.getValue()));

        topBar.add(formatCombo);

        textArea = new TextArea();
        textArea.setSizeFull();
        textArea.setReadOnly(true);

        mainLayout.add(topBar, textArea);
        mainLayout.setFlexGrow(1, textArea);
        add(mainLayout);

        Button closeButton = new Button(loc.getValue(L.LABEL_OK), event -> close());
        closeButton.setThemeName("primary");

        HorizontalLayout footerLayout = new HorizontalLayout(closeButton);
        footerLayout.setWidthFull();
        footerLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.END);

        getFooter().add(footerLayout);

        updatePromptView(FORMAT_YAML);
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = void.class),
            parameters = {@APIParameter(name = "format", type = String.class)})
    private void updatePromptView(String format) {
        if (StringUtils.isBlank(prompt)) {
            textArea.setValue("");
            return;
        }

        switch (format) {
            case FORMAT_YAML -> textArea.setValue(formatPromptAsYaml(prompt));
            case FORMAT_JSON -> textArea.setValue(formatPromptAsJson(prompt));
            default -> textArea.setValue(prompt);
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = String.class),
            parameters = {@APIParameter(name = "rawPrompt", type = String.class)},
            locals = {@APILocals(name = "parsedObject", type = Object.class),
                    @APILocals(name = "options", type = DumperOptions.class),
                    @APILocals(name = "representer", type = Representer.class),
                    @APILocals(name = "yaml", type = Yaml.class),
                    @APILocals(name = "e", type = Exception.class)})
    private String formatPromptAsYaml(String rawPrompt) {
        try {
            Object parsedObject = parseJsonObject(rawPrompt);

            DumperOptions options = new DumperOptions();
            options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
            options.setWidth(Integer.MAX_VALUE);
            options.setSplitLines(false);
            options.setPrettyFlow(true);

            Representer representer = new Representer(options) {
                {
                    this.representers.put(String.class, data -> {
                        String str = (String) data;
                        if (str.contains("\n")) {
                            String[] lines = str.split("\n", -1);
                            StringBuilder sb = new StringBuilder();
                            for (int i = 0; i < lines.length; i++) {
                                sb.append(lines[i].stripTrailing());
                                if (i < lines.length - 1) {
                                    sb.append("\n");
                                }
                            }
                            str = sb.toString();

                            return representScalar(Tag.STR, str, DumperOptions.ScalarStyle.LITERAL);
                        }
                        return representScalar(Tag.STR, str, DumperOptions.ScalarStyle.PLAIN);
                    });
                }
            };

            Yaml yaml = new Yaml(representer, options);
            return yaml.dump(parsedObject);
        } catch (Exception e) {
            return rawPrompt;
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = String.class),
            parameters = {@APIParameter(name = "rawPrompt", type = String.class)},
            locals = {@APILocals(name = "parsedObject", type = Object.class),
                    @APILocals(name = "e", type = Exception.class)})
    private String formatPromptAsJson(String rawPrompt) {
        try {
            Object parsedObject = parseJsonObject(rawPrompt);
            return gson.toJson(parsedObject);
        } catch (Exception e) {
            return rawPrompt;
        }
    }

    @PublicAPI(from = "1.1.0",
            returns = @APIReturn(type = Object.class),
            parameters = {@APIParameter(name = "rawPrompt", type = String.class)},
            locals = {@APILocals(name = "javaObject", type = Object.class),
                    @APILocals(name = "strVal", type = String.class)})
    private Object parseJsonObject(String rawPrompt) {
        Object javaObject = gson.fromJson(rawPrompt, Object.class);
        if (javaObject instanceof String strVal && (strVal.startsWith("{") || strVal.startsWith("["))) {
            try {
                javaObject = gson.fromJson(strVal, Object.class);
            } catch (Exception ignored) {
            }
        }
        return javaObject;
    }
}