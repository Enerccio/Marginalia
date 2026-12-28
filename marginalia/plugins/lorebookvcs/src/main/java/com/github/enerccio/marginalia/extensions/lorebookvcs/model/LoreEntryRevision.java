package com.github.enerccio.marginalia.extensions.lorebookvcs.model;

import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.model.LoreSections;
import com.github.enerccio.marginalia.domain.model.LoreSection;
import com.github.enerccio.marginalia.domain.collections.ActivationContext;
import com.github.enerccio.marginalia.domain.collections.FilteringMode;
import com.github.enerccio.marginalia.domain.collections.InsertionMode;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class LoreEntryRevision {

    private String revisionId;
    private long lastModified;

    private String name = "";
    private boolean enabled = true;
    private int order = 100;
    // the whole content (the sections one after another), what the history shows and compares as text
    private String payload = "";
    // the sections of the content; revisions made before sections have none: their content is the payload
    private List<LoreSection> sections;
    // the rating of the entry; older revisions have none
    private ContentRating rating;
    private String comment = "";
    private FilteringMode filteringMode = FilteringMode.TEXT;
    private String filtering = "";
    private InsertionMode insertionMode = InsertionMode.IN_LORE_BLOCK;
    // revisions made before the field existed have no value and read as false
    private boolean preventRecursion = false;
    // likewise: older revisions read as false
    private boolean recursionOnly = false;
    private boolean activationSummaries = false;
    // likewise: older revisions have no short version
    private boolean shortVersionEnabled = false;
    private String shortVersion;
    private boolean shortVersionOnMatch = false;
    private String shortVersionBasis;
    // likewise: older revisions read as the instructions only
    private ActivationContext activationContext = ActivationContext.INSTRUCTIONS;
    private int activationParts = 1;
    // likewise: older revisions have no range of parts
    private Integer fromMessage;
    private Integer toMessage;
    // likewise: older revisions have no condition
    private String activationCondition;
    private List<String> positiveTags = new ArrayList<>();
    private List<String> negativeTags = new ArrayList<>();

    public LoreEntryRevision() {
        this.revisionId = "rev-" + System.currentTimeMillis();
        this.lastModified = System.currentTimeMillis();
    }

    public static LoreEntryRevision snapshotOf(LorebookEntry entry, List<String> positiveTags, List<String> negativeTags) {
        LoreEntryRevision rev = new LoreEntryRevision();
        rev.setName(entry.getName() != null ? entry.getName() : "");
        rev.setEnabled(entry.isEnabled());
        rev.setOrder(entry.getOrder());
        rev.setPayload(entry.getText(null));
        rev.setSections(entry.getSections().copy());
        rev.setRating(entry.getRating());
        rev.setComment(entry.getComment() != null ? entry.getComment() : "");
        rev.setFilteringMode(entry.getFilteringMode() != null ? entry.getFilteringMode() : FilteringMode.TEXT);
        rev.setFiltering(entry.getFiltering() != null ? entry.getFiltering() : "");
        rev.setInsertionMode(entry.getInsertionMode() != null ? entry.getInsertionMode() : InsertionMode.IN_LORE_BLOCK);
        rev.setPreventRecursion(entry.isPreventRecursion());
        rev.setRecursionOnly(entry.isRecursionOnly());
        rev.setActivationSummaries(entry.isActivationSummaries());
        rev.setActivationContext(entry.getActivationContext());
        rev.setActivationParts(entry.getActivationParts());
        rev.setFromMessage(entry.getFromMessage());
        rev.setToMessage(entry.getToMessage());
        rev.setActivationCondition(entry.getActivationCondition());
        rev.setShortVersionEnabled(entry.isShortVersionEnabled());
        rev.setShortVersion(entry.getShortVersion());
        rev.setShortVersionOnMatch(entry.isShortVersionOnMatch());
        rev.setShortVersionBasis(entry.getShortVersionBasis());
        rev.setPositiveTags(positiveTags != null ? new ArrayList<>(positiveTags) : new ArrayList<>());
        rev.setNegativeTags(negativeTags != null ? new ArrayList<>(negativeTags) : new ArrayList<>());
        return rev;
    }

    public void applyTo(LorebookEntry entry) {
        entry.setName(getName());
        entry.setEnabled(this.enabled);
        entry.setOrder(this.order);
        entry.setSections(contentSections());
        entry.setRating(rating);
        entry.setComment(getComment());
        entry.setFilteringMode(getFilteringMode());
        entry.setFiltering(getFiltering());
        entry.setInsertionMode(getInsertionMode());
        entry.setPreventRecursion(this.preventRecursion);
        entry.setRecursionOnly(this.recursionOnly);
        entry.setActivationSummaries(this.activationSummaries);
        entry.setActivationContext(getActivationContext());
        entry.setActivationParts(getActivationParts());
        entry.setFromMessage(getFromMessage());
        entry.setToMessage(getToMessage());
        entry.setActivationCondition(getActivationCondition());
        entry.setShortVersionEnabled(shortVersionEnabled);
        entry.setShortVersion(shortVersion);
        entry.setShortVersionOnMatch(shortVersionOnMatch);
        entry.setShortVersionBasis(shortVersionBasis);
    }

    public boolean matches(LorebookEntry entry, List<String> curPosTags, List<String> curNegTags) {
        if (entry == null) return false;
        if (!Objects.equals(getName(), entry.getName() != null ? entry.getName() : "")) return false;
        if (this.enabled != entry.isEnabled()) return false;
        if (this.order != entry.getOrder()) return false;
        if (!contentSections().equals(entry.getSections())) return false;
        if (rating != entry.getRating()) return false;
        if (!Objects.equals(getComment(), entry.getComment() != null ? entry.getComment() : "")) return false;
        if (getFilteringMode() != (entry.getFilteringMode() != null ? entry.getFilteringMode() : FilteringMode.TEXT)) return false;
        if (!Objects.equals(getFiltering(), entry.getFiltering() != null ? entry.getFiltering() : "")) return false;
        if (getInsertionMode() != (entry.getInsertionMode() != null ? entry.getInsertionMode() : InsertionMode.IN_LORE_BLOCK)) return false;
        if (this.preventRecursion != entry.isPreventRecursion()) return false;
        if (this.recursionOnly != entry.isRecursionOnly()) return false;
        if (this.activationSummaries != entry.isActivationSummaries()) return false;
        if (getActivationContext() != entry.getActivationContext()) return false;
        if (getActivationParts() != entry.getActivationParts()) return false;
        if (!Objects.equals(getFromMessage(), entry.getFromMessage())) return false;
        if (!Objects.equals(getToMessage(), entry.getToMessage())) return false;
        if (!Objects.equals(getActivationCondition(), entry.getActivationCondition())) return false;
        if (this.shortVersionEnabled != entry.isShortVersionEnabled()) return false;
        if (!Objects.equals(shortVersion, entry.getShortVersion())) return false;
        if (this.shortVersionOnMatch != entry.isShortVersionOnMatch()) return false;

        List<String> p1 = getPositiveTags() != null ? new ArrayList<>(getPositiveTags()) : new ArrayList<>();
        List<String> p2 = curPosTags != null ? new ArrayList<>(curPosTags) : new ArrayList<>();
        p1.sort(String.CASE_INSENSITIVE_ORDER);
        p2.sort(String.CASE_INSENSITIVE_ORDER);
        if (p1.size() != p2.size()) return false;
        for (int i = 0; i < p1.size(); i++) {
            if (!p1.get(i).equalsIgnoreCase(p2.get(i))) return false;
        }

        List<String> n1 = getNegativeTags() != null ? new ArrayList<>(getNegativeTags()) : new ArrayList<>();
        List<String> n2 = curNegTags != null ? new ArrayList<>(curNegTags) : new ArrayList<>();
        n1.sort(String.CASE_INSENSITIVE_ORDER);
        n2.sort(String.CASE_INSENSITIVE_ORDER);
        if (n1.size() != n2.size()) return false;
        for (int i = 0; i < n1.size(); i++) {
            if (!n1.get(i).equalsIgnoreCase(n2.get(i))) return false;
        }

        return true;
    }

    public String getRevisionId() { return revisionId; }
    public void setRevisionId(String revisionId) { this.revisionId = revisionId; }

    public long getLastModified() { return lastModified; }
    public void setLastModified(long lastModified) { this.lastModified = lastModified; }

    public String getName() { return name != null ? name : ""; }
    public void setName(String name) { this.name = name; }

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }

    public int getOrder() { return order; }
    public void setOrder(int order) { this.order = order; }

    public String getPayload() { return payload != null ? payload : ""; }
    public void setPayload(String payload) { this.payload = payload; }

    public List<LoreSection> getSections() { return sections; }
    public void setSections(List<LoreSection> sections) { this.sections = sections == null ? null : new LoreSections(sections).copy(); }

    public ContentRating getRating() { return rating; }
    public void setRating(ContentRating rating) { this.rating = rating == ContentRating.GENERAL ? null : rating; }

    /** The sections of the content: the stored ones, or the payload as one unnamed section (a revision from before sections). */
    public LoreSections contentSections() {
        if (sections != null) {
            return new LoreSections(sections).copy();
        }
        LoreSections one = new LoreSections();
        if (!getPayload().isEmpty()) {
            one.add(new LoreSection(LoreSection.UNNAMED, null, getPayload()));
        }
        return one;
    }

    public String getComment() { return comment != null ? comment : ""; }
    public void setComment(String comment) { this.comment = comment; }

    public FilteringMode getFilteringMode() { return filteringMode != null ? filteringMode : FilteringMode.TEXT; }
    public void setFilteringMode(FilteringMode filteringMode) { this.filteringMode = filteringMode; }

    public String getFiltering() { return filtering != null ? filtering : ""; }
    public void setFiltering(String filtering) { this.filtering = filtering; }

    public InsertionMode getInsertionMode() { return insertionMode != null ? insertionMode : InsertionMode.IN_LORE_BLOCK; }
    public void setInsertionMode(InsertionMode insertionMode) { this.insertionMode = insertionMode; }

    public boolean isPreventRecursion() { return preventRecursion; }
    public void setPreventRecursion(boolean preventRecursion) { this.preventRecursion = preventRecursion; }
    public boolean isRecursionOnly() { return recursionOnly; }
    public void setRecursionOnly(boolean recursionOnly) { this.recursionOnly = recursionOnly; }
    public boolean isActivationSummaries() { return activationSummaries; }
    public void setActivationSummaries(boolean activationSummaries) { this.activationSummaries = activationSummaries; }

    public ActivationContext getActivationContext() { return activationContext != null ? activationContext : ActivationContext.INSTRUCTIONS; }
    public void setActivationContext(ActivationContext activationContext) { this.activationContext = activationContext; }

    public int getActivationParts() { return Math.max(1, activationParts); }
    public void setActivationParts(int activationParts) { this.activationParts = activationParts; }

    public Integer getFromMessage() { return fromMessage != null && fromMessage >= 1 ? fromMessage : null; }
    public void setFromMessage(Integer fromMessage) { this.fromMessage = fromMessage; }

    public Integer getToMessage() { return toMessage != null && toMessage >= 1 ? toMessage : null; }
    public void setToMessage(Integer toMessage) { this.toMessage = toMessage; }

    public String getActivationCondition() { return activationCondition == null || activationCondition.isBlank() ? null : activationCondition; }
    public void setActivationCondition(String activationCondition) { this.activationCondition = activationCondition; }

    public boolean isShortVersionEnabled() { return shortVersionEnabled; }
    public void setShortVersionEnabled(boolean shortVersionEnabled) { this.shortVersionEnabled = shortVersionEnabled; }

    public String getShortVersion() { return shortVersion; }
    public void setShortVersion(String shortVersion) { this.shortVersion = shortVersion; }

    public boolean isShortVersionOnMatch() { return shortVersionOnMatch; }
    public void setShortVersionOnMatch(boolean shortVersionOnMatch) { this.shortVersionOnMatch = shortVersionOnMatch; }

    public String getShortVersionBasis() { return shortVersionBasis; }
    public void setShortVersionBasis(String shortVersionBasis) { this.shortVersionBasis = shortVersionBasis; }

    public List<String> getPositiveTags() { return positiveTags != null ? positiveTags : new ArrayList<>(); }
    public void setPositiveTags(List<String> positiveTags) { this.positiveTags = positiveTags; }

    public List<String> getNegativeTags() { return negativeTags != null ? negativeTags : new ArrayList<>(); }
    public void setNegativeTags(List<String> negativeTags) { this.negativeTags = negativeTags; }
}