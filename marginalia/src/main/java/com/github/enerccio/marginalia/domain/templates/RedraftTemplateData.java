package com.github.enerccio.marginalia.domain.templates;

import com.github.enerccio.llm.commons.domain.templates.TemplateData;

import com.github.enerccio.llm.commons.domain.traits.LocalizedTemplateDescription;
import com.github.enerccio.marginalia.domain.traits.MarginaliaTemplateDescription;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.marginalia.loc.M_L;

/**
 * Variables of the redraft prompt: the part the author wants written again, what the author wants changed, the story
 * around the part and the data the part was generated with.
 */
public class RedraftTemplateData extends TemplateData {

    @MarginaliaTemplateDescription(loc = M_L.DESC_TEMPLATE_BACKGROUND_LORE)
    private String backgroundLore;
    @LocalizedTemplateDescription(loc = L.DESC_TEMPLATE_NARRATIVE_POV)
    private String narrativePov;
    @LocalizedTemplateDescription(loc = L.DESC_TEMPLATE_NARRATIVE_TENSE)
    private String narrativeTense;
    @LocalizedTemplateDescription(loc = L.DESC_TEMPLATE_STYLE)
    private String style;
    @LocalizedTemplateDescription(loc = L.DESC_TEMPLATE_POV_CHARACTER)
    private String povCharacter;
    @LocalizedTemplateDescription(loc = L.DESC_TEMPLATE_SCENE_SETTING)
    private String sceneSetting;
    @LocalizedTemplateDescription(loc = L.DESC_TEMPLATE_PRESENT_CHARACTERS)
    private String presentCharacters;
    @LocalizedTemplateDescription(loc = L.DESC_TEMPLATE_INSTRUCTIONS)
    private String instructions;
    @MarginaliaTemplateDescription(loc = M_L.DESC_TEMPLATE_SUMMARIES)
    private String summaries;
    @MarginaliaTemplateDescription(loc = M_L.DESC_TEMPLATE_PREVIOUS_STORY)
    private String previousStory;
    @MarginaliaTemplateDescription(loc = M_L.DESC_TEMPLATE_PART_TEXT)
    private String text;
    @MarginaliaTemplateDescription(loc = M_L.DESC_TEMPLATE_FOLLOWING_STORY)
    private String followingStory;
    @MarginaliaTemplateDescription(loc = M_L.DESC_TEMPLATE_REDRAFT_INSTRUCTIONS)
    private String redraftInstructions;
    @MarginaliaTemplateDescription(loc = M_L.DESC_TEMPLATE_ANNOTATIONS)
    private String annotations;
    @MarginaliaTemplateDescription(loc = M_L.DESC_TEMPLATE_SELECTION)
    private String selection;
    @MarginaliaTemplateDescription(loc = M_L.DESC_TEMPLATE_SELECTION_BEFORE)
    private String selectionBefore;
    @MarginaliaTemplateDescription(loc = M_L.DESC_TEMPLATE_SELECTION_AFTER)
    private String selectionAfter;

    public String getBackgroundLore() {
        return backgroundLore;
    }

    public void setBackgroundLore(String backgroundLore) {
        this.backgroundLore = backgroundLore;
    }

    public String getNarrativePov() {
        return narrativePov;
    }

    public void setNarrativePov(String narrativePov) {
        this.narrativePov = narrativePov;
    }

    public String getNarrativeTense() {
        return narrativeTense;
    }

    public void setNarrativeTense(String narrativeTense) {
        this.narrativeTense = narrativeTense;
    }

    public String getStyle() {
        return style;
    }

    public void setStyle(String style) {
        this.style = style;
    }

    public String getPovCharacter() {
        return povCharacter;
    }

    public void setPovCharacter(String povCharacter) {
        this.povCharacter = povCharacter;
    }

    public String getSceneSetting() {
        return sceneSetting;
    }

    public void setSceneSetting(String sceneSetting) {
        this.sceneSetting = sceneSetting;
    }

    public String getPresentCharacters() {
        return presentCharacters;
    }

    public void setPresentCharacters(String presentCharacters) {
        this.presentCharacters = presentCharacters;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }

    public String getSummaries() {
        return summaries;
    }

    public void setSummaries(String summaries) {
        this.summaries = summaries;
    }

    public String getPreviousStory() {
        return previousStory;
    }

    public void setPreviousStory(String previousStory) {
        this.previousStory = previousStory;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getFollowingStory() {
        return followingStory;
    }

    public void setFollowingStory(String followingStory) {
        this.followingStory = followingStory;
    }

    public String getRedraftInstructions() {
        return redraftInstructions;
    }

    public void setRedraftInstructions(String redraftInstructions) {
        this.redraftInstructions = redraftInstructions;
    }

    public String getAnnotations() {
        return annotations;
    }

    public void setAnnotations(String annotations) {
        this.annotations = annotations;
    }

    public String getSelection() {
        return selection;
    }

    public void setSelection(String selection) {
        this.selection = selection;
    }

    public String getSelectionBefore() {
        return selectionBefore;
    }

    public void setSelectionBefore(String selectionBefore) {
        this.selectionBefore = selectionBefore;
    }

    public String getSelectionAfter() {
        return selectionAfter;
    }

    public void setSelectionAfter(String selectionAfter) {
        this.selectionAfter = selectionAfter;
    }

}
