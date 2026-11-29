package com.github.enerccio.marginalia.domain.templates;

import com.github.enerccio.llm.commons.domain.templates.TemplateData;

import com.github.enerccio.llm.commons.domain.traits.LocalizedTemplateDescription;
import com.github.enerccio.marginalia.domain.traits.MarginaliaTemplateDescription;
import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.marginalia.loc.M_L;

public class MasterTemplateData extends TemplateData {

    @MarginaliaTemplateDescription(loc = M_L.DESC_TEMPLATE_BACKGROUND_LORE)
    private String backgroundLore;

    @LocalizedTemplateDescription(loc = L.DESC_TEMPLATE_NARRATIVE_POV)
    private String narrativePov;

    @LocalizedTemplateDescription(loc = L.DESC_TEMPLATE_NARRATIVE_TENSE)
    private String narrativeTense;

    @LocalizedTemplateDescription(loc = L.DESC_TEMPLATE_STYLE)
    private String style;

    @MarginaliaTemplateDescription(loc = M_L.DESC_TEMPLATE_SUMMARIES)
    private String summaries;

    @MarginaliaTemplateDescription(loc = M_L.DESC_TEMPLATE_STORY_ANNOTATIONS)
    private String annotations;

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

    public String getSummaries() {
        return summaries;
    }

    public void setSummaries(String summaries) {
        this.summaries = summaries;
    }

    public String getAnnotations() {
        return annotations;
    }

    public void setAnnotations(String annotations) {
        this.annotations = annotations;
    }

}
