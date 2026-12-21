package com.github.enerccio.marginalia.domain.model;

import com.github.enerccio.marginalia.domain.collections.ContentRating;

import java.util.Objects;

/**
 * A named part of the content of a {@code LorebookEntry}, with its own {@link ContentRating}. The content of an entry is
 * the list of its sections: a triggered entry gives the sections a model may get, in their order, and a model with a
 * lower limit never sees the others (see {@code LorebookEntry#getText}). The content of an entry from before sections
 * is one section named {@link #UNNAMED} without a rating.
 */
public class LoreSection {

    /** The name of the section that holds content written without sections. */
    public static final String UNNAMED = "Unnamed";

    private String name;
    private ContentRating rating;
    private String content;

    public LoreSection() {
    }

    public LoreSection(String name, ContentRating rating, String content) {
        this.name = name;
        setRating(rating);
        this.content = content;
    }

    /** A copy, for a list that is changed apart from this one. */
    public LoreSection copy() {
        return new LoreSection(name, rating, content);
    }

    /** The name, unique within the entry (an agent edits a section by it); never blank. */
    public String getName() {
        return name == null || name.isBlank() ? UNNAMED : name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /** The own rating of the section; null is {@link ContentRating#GENERAL} (the rating of the entry and its lorebook count too). */
    public ContentRating getRating() {
        return rating;
    }

    public void setRating(ContentRating rating) {
        this.rating = rating == ContentRating.GENERAL ? null : rating;
    }

    /** The text, a template like the content of an entry always was. */
    public String getContent() {
        return content == null ? "" : content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof LoreSection other && getName().equals(other.getName()) && rating == other.rating
                && getContent().equals(other.getContent());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), rating, getContent());
    }

    @Override
    public String toString() {
        return getName() + "\n" + getContent();
    }
}
