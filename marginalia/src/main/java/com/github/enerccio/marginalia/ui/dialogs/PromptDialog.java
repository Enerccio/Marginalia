package com.github.enerccio.marginalia.ui.dialogs;

import com.github.enerccio.llm.commons.ui.LLMInteract;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.dialogs.PromptDescriptor;
import com.github.enerccio.llm.commons.ui.dialogs.PromptViewerDialog;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.vaadin.flow.component.button.Button;
import org.apache.commons.lang3.StringUtils;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.representer.Representer;

import java.util.List;

/**
 * The prompt of a part as it was built, read only, in the platform's {@link PromptViewerDialog}: the same text as YAML, as JSON and as it
 * was sent (tabs, YAML first). The texts are formatted once, when the dialog is shown.
 */
@Extendable
public class PromptDialog extends PromptViewerDialog<String> implements LLMInteract {

    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    private final Localization loc;

    public PromptDialog(String prompt, Localization loc) {
        super(PromptDescriptor.<String>titled(loc.getValue(M_L.LABEL_SHOW_PROMPT))
                .stableSection("YAML", text -> StringUtils.isBlank(text) ? "" : formatPromptAsYaml(text))
                .stableSection("JSON", text -> StringUtils.isBlank(text) ? "" : formatPromptAsJson(text))
                .stableSection(loc.getValue(M_L.LABEL_RAW), text -> text == null ? "" : text), () -> List.of(prompt == null ? "" : prompt));
        this.loc = loc;
    }

    @PublicAPI(from = "1.10.0",
            returns = @APIReturn(type = void.class),
            locals = {@APILocals(name = "closeButton", type = Button.class)})
    public void create() {
        setWidth("850px");
        setHeight("650px");

        Button closeButton = new Button(loc.getValue(L.LABEL_OK), event -> close());
        closeButton.setThemeName("primary");
        getFooter().add(closeButton);
    }

    private static String formatPromptAsYaml(String rawPrompt) {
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

    private static String formatPromptAsJson(String rawPrompt) {
        try {
            Object parsedObject = parseJsonObject(rawPrompt);
            return gson.toJson(parsedObject);
        } catch (Exception e) {
            return rawPrompt;
        }
    }

    private static Object parseJsonObject(String rawPrompt) {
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