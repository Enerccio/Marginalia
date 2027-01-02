package com.github.enerccio.marginalia.extensions.mangagenerator.service;

import com.github.enerccio.marginalia.domain.templates.StoryTemplateData;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/**
 * The variables of a prompt, one class for each kind of prompt: the field that edits the prompt lists them with their descriptions and checks
 * the prompt with the class. The macros of the prompts of a book work too.
 */
public abstract class PromptData extends StoryTemplateData {

    private final Map<String, String> descriptions = new LinkedHashMap<>();
    private final Map<String, String> values = new HashMap<>();

    /** @param variables the names, each followed by its description, a text of the localization */
    PromptData(String... variables) {
        for (int i = 0; i < variables.length; i += 2) {
            descriptions.put(variables[i], variables[i + 1]);
        }
    }

    /** The names of the variables with their descriptions. */
    public Map<String, String> described() {
        return descriptions;
    }

    public PromptData with(String name, String value) {
        if (!descriptions.containsKey(name)) {
            throw new IllegalArgumentException(name);
        }
        values.put(name, value);
        return this;
    }

    @Override
    public boolean hasProperty(String name) {
        return descriptions.containsKey(name) || super.hasProperty(name);
    }

    @Override
    public Object resolveProperty(String name) {
        return descriptions.containsKey(name) ? values.getOrDefault(name, "") : super.resolveProperty(name);
    }

    /** The prompts of the script and of the tags. */
    public static class Script extends PromptData {
        public Script() {
            super("tokenBudget", THE_TOKEN_BUDGET_OF_THE_MANGA, "pageCount", HOW_MANY_PAGES_THE_SECTION_SHOULD_HAVE,
                    "additionalRules", THE_ADDITIONAL_RULES_OF_THE_MANGA);
        }
    }

    public static class Translation extends PromptData {
        public Translation() {
            super("targetLanguage", THE_LANGUAGE_THE_TRANSLATION_IS_WRITTEN_IN, "translationScope", WHAT_IS_TRANSLATED_AS_INSTRUCTIONS,
                    "translationRules", THE_TRANSLATION_REQUIREMENTS);
        }
    }

    public static class Cast extends PromptData {
        public Cast() {
            super("known", THE_CHARACTERS_THAT_ARE_THERE, "lore", THE_BACKGROUND_WITH_ITS_HEADING, "script", THE_SCRIPTS_OF_THE_MANGA);
        }
    }

    public static class Sheet extends PromptData {
        public Sheet() {
            super("look", THE_LOOK_AND_THE_CLOTHES);
        }
    }

    public static class Plan extends PromptData {
        public Plan() {
            super("count", HOW_MANY_PANELS, "sizes", THE_SHAPE_OF_EACH_PANEL, "characters", THE_CHARACTERS_WITH_LOOKS, "places", THE_KNOWN_PLACES,
                    "script", THE_SCRIPT_OF_THE_PAGE);
        }
    }

    public static class Check extends PromptData {
        public Check() {
            super("pictures", WHAT_THE_PICTURES_SHOW, "order", THE_ORDER_OF_THE_PANEL);
        }
    }

    public static class SheetCheck extends PromptData {
        public SheetCheck() {
            super("pictures", WHAT_THE_PICTURES_SHOW, "order", WHAT_THE_SHEET_IS_TO_SHOW);
        }
    }
}
