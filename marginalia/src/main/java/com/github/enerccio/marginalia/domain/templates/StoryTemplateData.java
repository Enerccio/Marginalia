package com.github.enerccio.marginalia.domain.templates;

import com.github.enerccio.llm.commons.domain.templates.TemplateContext;
import com.github.enerccio.llm.commons.domain.templates.TemplateData;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

/**
 * The template data of Marginalia: the base of every data class of its prompts (and of the plugins'). Its context is a
 * {@link StoryTemplateContext}, and the SillyTavern macros that need a story ({{user}}, {{char}}, {{group}},
 * {{notChar}}, {{description}}, {{scenario}}, {{summary}}, {{closest-summary}}) read it.
 */
public abstract class StoryTemplateData extends TemplateData {

    @Override
    protected TemplateContext newContext() {
        return new StoryTemplateContext();
    }

    /** The story context of this data object. */
    public StoryTemplateContext story() {
        return StoryTemplateContext.of(templateContext());
    }

    /**
     * {{user}} - the application may have no persona, the protagonist is the POV character.
     */
    @Override
    public String user() {
        return Objects.toString(story().getPovCharacter(), "");
    }

    /**
     * {{char}} - the POV character.
     */
    @Override
    public String character() {
        return Objects.toString(story().getPovCharacter(), "");
    }

    /**
     * {{group}} - characters present in the scene (falls back to the POV character).
     */
    @Override
    public String group() {
        String present = story().getPresentCharacters();
        if (present == null || present.isBlank()) {
            return character();
        }
        return present;
    }

    /**
     * {{notChar}} - present characters except the POV character (or characters, separated by commas or lines).
     */
    @Override
    public String notCharacter() {
        String present = story().getPresentCharacters();
        if (present == null || present.isBlank()) {
            return "";
        }
        Set<String> pov = new HashSet<>();
        for (String name : character().split("[,\\n]")) {
            pov.add(name.trim().toLowerCase(Locale.ROOT));
        }
        List<String> result = new ArrayList<>();
        for (String name : present.split("[,\\n]")) {
            String trimmed = name.trim();
            if (!trimmed.isEmpty() && !pov.contains(trimmed.toLowerCase(Locale.ROOT))) {
                result.add(trimmed);
            }
        }
        return String.join(", ", result);
    }

    /** {{description}} - the description of the work being written. */
    @Override
    public String description() {
        return Objects.toString(story().getManuscriptDescription(), "");
    }

    /** {{scenario}} - the setting of the scene. */
    @Override
    public String scenario() {
        return Objects.toString(story().getSceneSetting(), "");
    }

    /** {{summary}} - the closest summary of the branch. */
    @Override
    public String summary() {
        return Objects.toString(story().getLatestSummary(), "");
    }

    /**
     * {{closest-summary}}, {{closest-summary::n}} - the n-th closest summary of the branch, 1 (the default) is the newest.
     */
    @Override
    public String closestSummary(String n) {
        int position = position(n);
        if (position < 1 || story().getSummaryLookup() == null) {
            return "";
        }
        return Objects.toString(story().getSummaryLookup().apply(position), "");
    }
}
