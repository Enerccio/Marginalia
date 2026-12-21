package com.github.enerccio.marginalia.domain.model.impl;

import com.github.enerccio.llm.commons.domain.model.ExtendableEntity;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.llm.commons.domain.traits.CleanupReference;
import com.github.enerccio.llm.commons.domain.traits.CleanupReference.Policy;
import com.github.enerccio.llm.commons.domain.traits.ExtendedAttribute;
import com.github.enerccio.llm.commons.domain.traits.Fulltextable;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "lorebooks")
public class Lorebook extends ExtendableEntity {

    @Lob
    @Fulltextable
    private String name;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "lorebooks_lorebooks",
            joinColumns = @JoinColumn(name = "Lorebook_id"),
            inverseJoinColumns = @JoinColumn(name = "subbooks_id"))
    @CleanupReference(Policy.WEAK)
    private List<Lorebook> subbooks;

    @Transient
    private List<LorebookEntry> cachedEntries = new ArrayList<>();

    private boolean enabled = true;

    // the working copy of an agent, never listed with the books of the user
    private boolean agentic = false;

    // other users see the lorebook (with its sub lorebooks) in "Import from other user" and can import a copy of it
    private boolean shared = false;

    // what the lorebook is about, one line under its name in the lorebook editor
    @Transient
    @ExtendedAttribute
    private String description;

    // how many times the content of the entries that were used is searched for the filters of the others, 0 = never; read
    // from the lorebook the book uses (the root), not from its subbooks
    @Transient
    @ExtendedAttribute
    private int scanDepth = 0;

    // the scan depth of the entries of this lorebook while it is a sub lorebook of the one the book uses; null = the scan depth of
    // that lorebook. 0 = the entries of this lorebook are never found by the content of other entries
    @Transient
    @ExtendedAttribute
    private Integer ownScanDepth;

    // how explicit the lorebook is; a model whose limit is lower does not see it nor its subbooks. Null = general
    @Transient
    @ExtendedAttribute
    private ContentRating rating;

    public ContentRating getRating() {
        return rating;
    }

    public void setRating(ContentRating rating) {
        this.rating = rating == ContentRating.GENERAL ? null : rating;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isShared() {
        return shared;
    }

    public void setShared(boolean shared) {
        this.shared = shared;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isAgentic() {
        return agentic;
    }

    public void setAgentic(boolean agentic) {
        this.agentic = agentic;
    }

    public int getScanDepth() {
        return scanDepth;
    }

    public void setScanDepth(int scanDepth) {
        this.scanDepth = scanDepth;
    }

    public Integer getOwnScanDepth() {
        return ownScanDepth;
    }

    public void setOwnScanDepth(Integer ownScanDepth) {
        this.ownScanDepth = ownScanDepth == null || ownScanDepth < 0 ? null : ownScanDepth;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public List<Lorebook> getSubbooks() {
        return subbooks;
    }

    public void setSubbooks(List<Lorebook> subbooks) {
        this.subbooks = subbooks;
    }

    public List<LorebookEntry> getCachedEntries() {
        return cachedEntries;
    }

    public void setCachedEntries(List<LorebookEntry> cachedEntries) {
        this.cachedEntries = cachedEntries;
    }

    @Override
    public String toString() {
        return "Lorebook{" +
                "name='" + name + '\'' +
                ", enabled=" + enabled +
                '}';
    }
}
