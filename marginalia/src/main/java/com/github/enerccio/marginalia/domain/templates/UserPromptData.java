package com.github.enerccio.marginalia.domain.templates;


import com.github.enerccio.llm.commons.domain.traits.LocalizedTemplateDescription;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.marginalia.domain.traits.MarginaliaTemplateDescription;
import com.github.enerccio.marginalia.loc.M_L;

public class UserPromptData extends StoryTemplateData {

    @MarginaliaTemplateDescription(loc = M_L.DESC_TEMPLATE_POV_CHARACTER)
    private String povCharacter;

    @MarginaliaTemplateDescription(loc = M_L.DESC_TEMPLATE_SCENE_SETTING)
    private String sceneSetting;

    @MarginaliaTemplateDescription(loc = M_L.DESC_TEMPLATE_PRESENT_CHARACTERS)
    private String presentCharacters;

    @LocalizedTemplateDescription(loc = L.DESC_TEMPLATE_INSTRUCTIONS)
    private String instructions;

    @MarginaliaTemplateDescription(loc = M_L.DESC_TEMPLATE_NARRATIVE_POV_OVERRIDE)
    private String narrativePovOverride = "";

    public String getNarrativePovOverride() {
        return narrativePovOverride;
    }

    public void setNarrativePovOverride(String narrativePovOverride) {
        this.narrativePovOverride = narrativePovOverride == null ? "" : narrativePovOverride.strip();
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
}
