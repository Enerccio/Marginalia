package com.github.enerccio.marginalia.domain.model.impl;

import com.github.enerccio.llm.commons.domain.model.ExtendableEntity;
import com.github.enerccio.llm.commons.domain.traits.ExtendedAttribute;
import com.github.enerccio.llm.commons.domain.traits.Fulltextable;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/**
 * A page of the notes of a user: a small wiki of Markdown pages with a title, tags and {@code [[links]]} between them.
 * The pages are grouped in namespaces by {@link #getObjectUuid() the object they belong to}: {@code null} for the global
 * notes the user reaches from anywhere, the uuid of a book for the notes of that book (the Story Notes extension), any
 * other uuid for the pages an extension keeps for its own object. A title is unique in its namespace (ignoring the case);
 * one page of a namespace is its {@link #isRoot() root}, where the namespace opens. See {@code PageService} and
 * {@code PageLinks} for the links.
 */
@Entity
@Table(name = "pages")
public class Page extends ExtendableEntity {

    @Column(nullable = false, length = 255)
    @Fulltextable
    private String title = "";

    /** The uuid of the object the page belongs to (its namespace), {@code null} for the global notes. */
    @Column(length = 36)
    private String objectUuid;

    /** Whether this is the page the namespace opens on (one per namespace, created on demand). */
    @Column(nullable = false)
    private boolean root;

    /** The Markdown text. */
    @ExtendedAttribute
    @Transient
    @Fulltextable
    private String content;

    @ExtendedAttribute(inject = true, injectPrefix = "tags")
    @Transient
    private List<String> tags = new ArrayList<>();

    /**
     * The uuids of the images uploaded to the page (resources of the owner, linked to the page), in the order they were added; the
     * text shows one with {@code ![caption](resource:<uuid>)}.
     */
    @ExtendedAttribute(inject = true, injectPrefix = "images")
    @Transient
    private List<String> images = new ArrayList<>();

    /** Whether commands, agents and the plot wizard may see the page; {@code null} is yes. */
    @ExtendedAttribute
    @Transient
    private Boolean aiVisible;

    /**
     * Whether the last change came from a command (an agent, the plot wizard, the command bar) and not from the author in the
     * editor; cleared when the author saves the page.
     */
    @ExtendedAttribute
    @Transient
    private Boolean changedByCommand;

    public String getTitle() {
        return title == null ? "" : title;
    }

    public void setTitle(String title) {
        this.title = title == null ? "" : title;
    }

    public String getObjectUuid() {
        return objectUuid;
    }

    public void setObjectUuid(String objectUuid) {
        this.objectUuid = objectUuid;
    }

    public boolean isRoot() {
        return root;
    }

    public void setRoot(boolean root) {
        this.root = root;
    }

    public String getContent() {
        return content == null ? "" : content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public List<String> getTags() {
        if (tags == null) {
            tags = new ArrayList<>();
        }
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags == null ? new ArrayList<>() : new ArrayList<>(tags);
    }

    public boolean isAiVisible() {
        return aiVisible == null || aiVisible;
    }

    public void setAiVisible(boolean aiVisible) {
        this.aiVisible = aiVisible ? null : Boolean.FALSE;
    }

    public boolean isChangedByCommand() {
        return Boolean.TRUE.equals(changedByCommand);
    }

    public void setChangedByCommand(boolean changedByCommand) {
        this.changedByCommand = changedByCommand ? Boolean.TRUE : null;
    }

    /** The uuids of the images uploaded to the page. */
    public List<String> getImages() {
        if (images == null) {
            images = new ArrayList<>();
        }
        return images;
    }

    public void setImages(List<String> images) {
        this.images = images == null ? new ArrayList<>() : new ArrayList<>(images);
    }
}
