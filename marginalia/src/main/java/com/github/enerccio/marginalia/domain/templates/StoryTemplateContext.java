package com.github.enerccio.marginalia.domain.templates;

import com.github.enerccio.llm.commons.domain.templates.TemplateContext;
import com.github.enerccio.llm.commons.loc.LocalizationKey;
import com.github.enerccio.marginalia.loc.M_L;

import java.util.Map;
import java.util.function.IntFunction;

/**
 * The context of the templates of a book: on top of the platform's {@link TemplateContext} (model, messages, variables)
 * what a story knows: the point of view character, who is present, the scene, the narrative settings, the book and the
 * summaries of the branch. The properties are the templates' fallbacks ({{povCharacter}} works in every template) and
 * the data of {@link StoryTemplateData}'s {{char}}, {{group}}, {{scenario}}, {{summary}}.
 */
public class StoryTemplateContext extends TemplateContext {

    private String povCharacter;
    private String presentCharacters;
    private String sceneSetting;
    private String narrativePov;
    private String narrativeTense;
    private String style;
    private String manuscriptName;
    private String manuscriptDescription;
    private String latestSummary;
    /**
     * The n-th closest summary of the branch (1 is the closest, the one of {@link #latestSummary}), empty when there is
     * none; looked up when a template asks, a long branch has many. {@code null} when the render has no branch.
     */
    private IntFunction<String> summaryLookup;

    /** The story context of a context: a context of another kind (set from outside) knows no story. */
    public static StoryTemplateContext of(TemplateContext context) {
        return context instanceof StoryTemplateContext story ? story : new StoryTemplateContext();
    }

    @Override
    protected TemplateContext newInstance() {
        return new StoryTemplateContext();
    }

    @Override
    protected void copyTo(TemplateContext copy) {
        super.copyTo(copy);
        if (copy instanceof StoryTemplateContext story) {
            story.povCharacter = povCharacter;
            story.presentCharacters = presentCharacters;
            story.sceneSetting = sceneSetting;
            story.narrativePov = narrativePov;
            story.narrativeTense = narrativeTense;
            story.style = style;
            story.manuscriptName = manuscriptName;
            story.manuscriptDescription = manuscriptDescription;
            story.latestSummary = latestSummary;
            story.summaryLookup = summaryLookup;
        }
    }

    @Override
    public PropertyValue property(String name) {
        if (name == null) {
            return null;
        }
        return switch (name) {
            case "povCharacter" -> new PropertyValue(povCharacter);
            case "presentCharacters" -> new PropertyValue(presentCharacters);
            case "sceneSetting" -> new PropertyValue(sceneSetting);
            case "narrativePov" -> new PropertyValue(narrativePov);
            case "narrativeTense" -> new PropertyValue(narrativeTense);
            case "style" -> new PropertyValue(style);
            case "manuscriptName" -> new PropertyValue(manuscriptName);
            case "manuscriptDescription" -> new PropertyValue(manuscriptDescription);
            default -> super.property(name);
        };
    }

    @Override
    public Map<String, LocalizationKey> describedProperties() {
        Map<String, LocalizationKey> properties = super.describedProperties();
        properties.put("povCharacter", M_L.DESC_TEMPLATE_POV_CHARACTER);
        properties.put("sceneSetting", M_L.DESC_TEMPLATE_SCENE_SETTING);
        properties.put("presentCharacters", M_L.DESC_TEMPLATE_PRESENT_CHARACTERS);
        // the platform's instructions are the plot instructions of a continuation here
        properties.put("instructions", M_L.DESC_TEMPLATE_PLOT_INSTRUCTIONS);
        properties.put("narrativePov", M_L.DESC_TEMPLATE_NARRATIVE_POV);
        properties.put("narrativeTense", M_L.DESC_TEMPLATE_NARRATIVE_TENSE);
        properties.put("style", M_L.DESC_TEMPLATE_STYLE);
        properties.put("manuscriptName", M_L.DESC_TEMPLATE_MANUSCRIPT_NAME);
        properties.put("manuscriptDescription", M_L.DESC_TEMPLATE_MANUSCRIPT_DESCRIPTION);
        return properties;
    }

    /** The name of the point of view character ({{char}}, {{user}}). */
    public String getPovCharacter() {
        return povCharacter;
    }

    /** Sets the name of the point of view character ({{char}}, {{user}}). */
    public void setPovCharacter(String povCharacter) {
        this.povCharacter = povCharacter;
    }

    /** The characters present in the scene, separated by commas or lines ({{group}}). */
    public String getPresentCharacters() {
        return presentCharacters;
    }

    /** Sets the characters present in the scene, separated by commas or lines ({{group}}). */
    public void setPresentCharacters(String presentCharacters) {
        this.presentCharacters = presentCharacters;
    }

    /** The setting of the scene ({{scenario}}). */
    public String getSceneSetting() {
        return sceneSetting;
    }

    /** Sets the setting of the scene ({{scenario}}). */
    public void setSceneSetting(String sceneSetting) {
        this.sceneSetting = sceneSetting;
    }

    /** The narrative point of view. */
    public String getNarrativePov() {
        return narrativePov;
    }

    /** Sets the narrative point of view. */
    public void setNarrativePov(String narrativePov) {
        this.narrativePov = narrativePov;
    }

    /** The narrative tense. */
    public String getNarrativeTense() {
        return narrativeTense;
    }

    /** Sets the narrative tense. */
    public void setNarrativeTense(String narrativeTense) {
        this.narrativeTense = narrativeTense;
    }

    /** The writing style. */
    public String getStyle() {
        return style;
    }

    /** Sets the writing style. */
    public void setStyle(String style) {
        this.style = style;
    }

    /** The name of the work being written. */
    public String getManuscriptName() {
        return manuscriptName;
    }

    /** Sets the name of the work being written. */
    public void setManuscriptName(String manuscriptName) {
        this.manuscriptName = manuscriptName;
    }

    /** The description of the work being written ({{description}}). */
    public String getManuscriptDescription() {
        return manuscriptDescription;
    }

    /** Sets the description of the work being written ({{description}}). */
    public void setManuscriptDescription(String manuscriptDescription) {
        this.manuscriptDescription = manuscriptDescription;
    }

    /** The closest summary of the branch ({{summary}}). */
    public String getLatestSummary() {
        return latestSummary;
    }

    /** Sets the closest summary of the branch ({{summary}}). */
    public void setLatestSummary(String latestSummary) {
        this.latestSummary = latestSummary;
    }

    /** The lookup of the n-th closest summary of the branch (1 is the closest), {@code null} when the render has no branch. */
    public IntFunction<String> getSummaryLookup() {
        return summaryLookup;
    }

    /** Sets the lookup of the n-th closest summary of the branch (1 is the closest), {@code null} when the render has no branch. */
    public void setSummaryLookup(IntFunction<String> summaryLookup) {
        this.summaryLookup = summaryLookup;
    }
}
