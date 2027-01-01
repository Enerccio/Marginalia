package com.github.enerccio.marginalia.extensions.reviewer.model;

import com.github.enerccio.marginalia.domain.templates.StoryTemplateData;

/**
 * The variables of the reviewer's templates. They are declared here and not in {@link ReviewTemplateData}: the hints of a template
 * field list what the data class itself declares, without a description, and the settings form lists these with one.
 */
public abstract class ReviewVariables extends StoryTemplateData {

    private String lore = "";
    private String summaries = "";
    private String story = "";
    private String part = "";

    /** The background lore of the reviewed part, blank when the lore is not sent. */
    public String getLore() { return lore; }
    public void setLore(String lore) { this.lore = lore; }

    /** The summaries of the story before the reviewed part, oldest first, blank when there are none or they are not sent. */
    public String getSummaries() { return summaries; }
    public void setSummaries(String summaries) { this.summaries = summaries; }

    /** The parts before the reviewed one that have room, blank when there are none. */
    public String getStory() { return story; }
    public void setStory(String story) { this.story = story; }

    /** The reviewed part. */
    public String getPart() { return part; }
    public void setPart(String part) { this.part = part; }
}
