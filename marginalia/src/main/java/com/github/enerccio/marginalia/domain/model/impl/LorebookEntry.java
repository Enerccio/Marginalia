package com.github.enerccio.marginalia.domain.model.impl;

import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.model.LoreSection;
import com.github.enerccio.marginalia.domain.model.LoreSections;
import com.github.enerccio.marginalia.domain.collections.ActivationContext;
import com.github.enerccio.marginalia.domain.collections.FilteringMode;
import com.github.enerccio.marginalia.domain.collections.InsertionMode;
import com.github.enerccio.llm.commons.domain.model.ExtendableEntity;
import com.github.enerccio.llm.commons.domain.traits.CleanupReference;
import com.github.enerccio.llm.commons.domain.traits.CleanupReference.Policy;
import com.github.enerccio.llm.commons.domain.traits.ExtendedAttribute;
import com.github.enerccio.llm.commons.domain.traits.Fulltextable;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

@Entity
@Table(name = "entries")
public class LorebookEntry extends ExtendableEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @CleanupReference(Policy.OWNED_BY)
    private Lorebook lorebook;

    @Lob
    @Fulltextable
    private String name;

    // the content before sections: read only, getSections makes it the section UNNAMED (and the next save stores that)
    @ExtendedAttribute
    @Transient
    @Fulltextable
    private String payload;

    // the content: its sections in their order (see getText); null until read or set
    @ExtendedAttribute(inject = true, injectPrefix = "sections")
    @Transient
    @Fulltextable
    private LoreSections sections;

    // how explicit the whole entry is: a model with a lower limit does not see it at all; null = general
    @ExtendedAttribute
    @Transient
    private ContentRating rating;

    // the sections were cut to what a model with this limit may get (LorebookActivationService.collectLorebooks): never saved
    @Transient
    private transient boolean limitedView;

    @ExtendedAttribute
    @Transient
    @Fulltextable
    private String comment;

    private boolean enabled = true;

    private int ordinal = 100;

    @Transient
    private List<String> cachedTags = new ArrayList<>();

    @Transient
    private List<String> cachedNegativeTags = new ArrayList<>();

    @Transient
    @ExtendedAttribute
    private String filtering;

    @Transient
    @ExtendedAttribute
    private FilteringMode filteringMode = FilteringMode.TEXT;

    @Transient
    @ExtendedAttribute
    private InsertionMode insertionMode = InsertionMode.IN_LORE_BLOCK;

    // the content of the entry is not searched for the filters of other entries (see Lorebook#getScanDepth)
    @Transient
    @ExtendedAttribute
    private boolean preventRecursion = false;

    // the entry is used only because of the content of other entries (see Lorebook#getScanDepth), never by the instructions
    // or the story of the turn itself
    @Transient
    @ExtendedAttribute
    private boolean recursionOnly = false;

    // the filter is also looked for in the summaries of the story so far
    @Transient
    @ExtendedAttribute
    private boolean activationSummaries = false;

    // what the filter is looked for in: the instructions of the turn, or the instructions and the last activationParts parts
    @Transient
    @ExtendedAttribute
    private ActivationContext activationContext = ActivationContext.INSTRUCTIONS;

    // how many of the newest parts of the story count with ActivationContext.INCLUDE_PARTS, at least 1
    @Transient
    @ExtendedAttribute
    private int activationParts = 1;

    // the entry is used only for the turns that create the part with this number (the number in the outline of the
    // story, the first part is 1) or a later one; null = from the start
    @Transient
    @ExtendedAttribute
    private Integer fromMessage;

    // ... and not for the turns that create a later part than this one; null = to the end
    @Transient
    @ExtendedAttribute
    private Integer toMessage;

    // a template (macros and Handlebars, like the content) rendered for the turn; the entry is used only when the result
    // is true (see LorebookActivationService); null = no condition
    @Transient
    @ExtendedAttribute
    private String activationCondition;

    // a few lines that stand in for the content: a model gets them instead of it, and opens the content when the scene needs
    // it (see hasShortVersion); the switch, the text and whether they are sent also when the filter matches
    @Transient
    @ExtendedAttribute
    private boolean shortVersionEnabled = false;

    @Transient
    @ExtendedAttribute
    @Fulltextable
    private String shortVersion;

    @Transient
    @ExtendedAttribute
    private boolean shortVersionOnMatch = false;

    // the fingerprint of the content the short version was written for: another one now means it may be out of date
    @Transient
    @ExtendedAttribute
    private String shortVersionBasis;

    public Lorebook getLorebook() {
        return lorebook;
    }

    public void setLorebook(Lorebook lorebook) {
        this.lorebook = lorebook;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /**
     * The sections of the content, in their order (the list itself: changes go into the entry). The content of an entry
     * from before sections is one section {@link LoreSection#UNNAMED}.
     */
    public LoreSections getSections() {
        if (sections == null) {
            sections = new LoreSections();
            if (payload != null && !payload.isEmpty()) {
                sections.add(new LoreSection(LoreSection.UNNAMED, null, payload));
            }
            payload = null;
        }
        return sections;
    }

    public void setSections(List<LoreSection> sections) {
        this.sections = sections == null ? new LoreSections() : new LoreSections(sections);
        this.payload = null;
    }

    /**
     * Makes the content one section {@link LoreSection#UNNAMED} with this text (no rating), dropping all the sections: for a new
     * entry or one read from a format without sections. Code that edits the content of an existing entry changes its sections.
     */
    public void setPayload(String text) {
        LoreSections one = new LoreSections();
        if (text != null && !text.isEmpty()) {
            one.add(new LoreSection(LoreSection.UNNAMED, null, text));
        }
        setSections(one);
    }

    /** How explicit the whole entry is; null is general. */
    public ContentRating getRating() {
        return rating;
    }

    public void setRating(ContentRating rating) {
        this.rating = rating == ContentRating.GENERAL ? null : rating;
    }

    /** The rating a section really has: the higher of its own and the entry's (the lorebook's counts on top, see ContentGate). */
    public ContentRating ratingOf(LoreSection section) {
        return ContentRating.higher(rating, section.getRating());
    }

    /**
     * Whether a model with the limit (null = none) gets the entry at all: its rating is not above the limit, and it has no
     * sections or one of them the model may get.
     */
    public boolean visibleAt(ContentRating limit) {
        if (limit == null) {
            return true;
        }
        if (!limit.allows(rating)) {
            return false;
        }
        return getSections().isEmpty() || getSections().stream().anyMatch(section -> limit.allows(ratingOf(section)));
    }

    /** The sections a model with the limit (null = none) may get, in their order; nothing when the entry is not visible to it. */
    public List<LoreSection> sectionsAt(ContentRating limit) {
        if (limit == null) {
            return getSections();
        }
        if (!limit.allows(rating)) {
            return List.of();
        }
        return getSections().stream().filter(section -> limit.allows(ratingOf(section))).toList();
    }

    /** Whether some sections are above the limit (an agent with it must not replace all the sections). */
    public boolean hasHiddenSections(ContentRating limit) {
        return sectionsAt(limit).size() < getSections().size();
    }

    /**
     * The content for a model with the limit (null = everything, for what the user sees): the sections it may get, in their order,
     * one after another with an empty line between them; empty when there is none.
     */
    public String getText(ContentRating limit) {
        List<LoreSection> visible = sectionsAt(limit);
        if (visible.size() == 1) {
            return visible.getFirst().getContent();
        }
        StringJoiner text = new StringJoiner("\n\n");
        for (LoreSection section : visible) {
            if (!section.getContent().isBlank()) {
                text.add(section.getContent().strip());
            }
        }
        return text.toString();
    }

    /**
     * Cuts the sections to the ones a model with the limit may get and marks the entry as such a view, which can't be saved (it
     * would lose the others). For entries that were read for one request and are not kept.
     */
    public void limitTo(ContentRating limit) {
        if (limit == null) {
            return;
        }
        sections = new LoreSections(sectionsAt(limit));
        payload = null;
        limitedView = true;
    }

    /** Whether the sections were cut by {@link #limitTo}: the entry must not be saved. */
    public boolean isLimitedView() {
        return limitedView;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public int getOrder() {
        return ordinal;
    }

    public void setOrder(int ordinal) {
        this.ordinal = ordinal;
    }

    public List<String> getCachedTags() {
        return cachedTags;
    }

    public void setCachedTags(List<String> cachedTags) {
        this.cachedTags = cachedTags;
    }

    public List<String> getCachedNegativeTags() {
        return cachedNegativeTags;
    }

    public void setCachedNegativeTags(List<String> cachedNegativeTags) {
        this.cachedNegativeTags = cachedNegativeTags;
    }

    public String getFiltering() {
        return filtering;
    }

    public void setFiltering(String filtering) {
        this.filtering = filtering;
    }

    public FilteringMode getFilteringMode() {
        return filteringMode;
    }

    public void setFilteringMode(FilteringMode filteringMode) {
        this.filteringMode = filteringMode;
    }

    public InsertionMode getInsertionMode() {
        return insertionMode;
    }

    public void setInsertionMode(InsertionMode insertionMode) {
        this.insertionMode = insertionMode;
    }

    public boolean isPreventRecursion() {
        return preventRecursion;
    }

    public void setPreventRecursion(boolean preventRecursion) {
        this.preventRecursion = preventRecursion;
    }

    public boolean isRecursionOnly() {
        return recursionOnly;
    }

    public void setRecursionOnly(boolean recursionOnly) {
        this.recursionOnly = recursionOnly;
    }

    public boolean isActivationSummaries() {
        return activationSummaries;
    }

    public void setActivationSummaries(boolean activationSummaries) {
        this.activationSummaries = activationSummaries;
    }

    public ActivationContext getActivationContext() {
        return activationContext == null ? ActivationContext.INSTRUCTIONS : activationContext;
    }

    public void setActivationContext(ActivationContext activationContext) {
        this.activationContext = activationContext;
    }

    public int getActivationParts() {
        return Math.max(1, activationParts);
    }

    public void setActivationParts(int activationParts) {
        this.activationParts = Math.max(1, activationParts);
    }

    public Integer getFromMessage() {
        return fromMessage;
    }

    public void setFromMessage(Integer fromMessage) {
        this.fromMessage = fromMessage == null || fromMessage < 1 ? null : fromMessage;
    }

    public Integer getToMessage() {
        return toMessage;
    }

    public void setToMessage(Integer toMessage) {
        this.toMessage = toMessage == null || toMessage < 1 ? null : toMessage;
    }

    public String getActivationCondition() {
        return activationCondition;
    }

    public void setActivationCondition(String activationCondition) {
        this.activationCondition = activationCondition == null || activationCondition.isBlank() ? null : activationCondition;
    }

    /**
     * Whether the entry has a condition (a template that has to give a true value for the turn).
     */
    public boolean hasActivationCondition() {
        return activationCondition != null;
    }

    public boolean isShortVersionEnabled() {
        return shortVersionEnabled;
    }

    public void setShortVersionEnabled(boolean shortVersionEnabled) {
        this.shortVersionEnabled = shortVersionEnabled;
    }

    public String getShortVersion() {
        return shortVersion;
    }

    /**
     * Only the text; {@link #writeShortVersion} also notes the content it was written for.
     */
    public void setShortVersion(String shortVersion) {
        this.shortVersion = shortVersion == null || shortVersion.isBlank() ? null : shortVersion;
    }

    /**
     * Whether the short version is sent also when the filter of the entry matches; else the content is then.
     */
    public boolean isShortVersionOnMatch() {
        return shortVersionOnMatch;
    }

    public void setShortVersionOnMatch(boolean shortVersionOnMatch) {
        this.shortVersionOnMatch = shortVersionOnMatch;
    }

    public String getShortVersionBasis() {
        return shortVersionBasis;
    }

    public void setShortVersionBasis(String shortVersionBasis) {
        this.shortVersionBasis = shortVersionBasis;
    }

    /**
     * Sets the short version as one that says what the content says now.
     */
    public void writeShortVersion(String text) {
        setShortVersion(text);
        confirmShortVersion();
    }

    /**
     * Notes that the short version still fits the content as it is now.
     */
    public void confirmShortVersion() {
        shortVersionBasis = shortVersion == null ? null : fingerprint();
    }

    /**
     * Whether the entry has a short version to send: it is switched on and has a text.
     */
    public boolean hasShortVersion() {
        return shortVersionEnabled && shortVersion != null;
    }

    /**
     * Whether the content changed since the short version was written.
     */
    public boolean isShortVersionOutdated() {
        return shortVersion != null && shortVersionBasis != null && !shortVersionBasis.equals(fingerprint());
    }

    /**
     * Whether the entry goes into the prompt with its short version when it is used: it has one, and it has no filter (nothing
     * says that the turn is about it) or its filter does not ask for the content.
     */
    public boolean isShortWhenUsed() {
        return hasShortVersion() && (shortVersionOnMatch || filtering == null || filtering.isEmpty());
    }

    public void copyShortVersionFrom(LorebookEntry other) {
        shortVersionEnabled = other.shortVersionEnabled;
        shortVersion = other.shortVersion;
        shortVersionOnMatch = other.shortVersionOnMatch;
        shortVersionBasis = other.shortVersionBasis;
    }

    private String fingerprint() {
        String text = getText(null);
        return text.length() + ":" + Integer.toHexString(text.hashCode());
    }

    /**
     * Whether the entry is limited to some of the parts of the story ({@code fromMessage} or {@code toMessage} is set).
     */
    public boolean hasMessageRange() {
        return fromMessage != null || toMessage != null;
    }

    /**
     * Whether the entry may be used for the turn that creates the part with this number (1 = the first part): inside
     * {@code fromMessage} and {@code toMessage}, both included; a limit that is not set does not limit.
     */
    public boolean inMessageRange(int position) {
        return (fromMessage == null || position >= fromMessage) && (toMessage == null || position <= toMessage);
    }

    /**
     * How many parts of the story the filter is looked for in besides the instructions: 0 for
     * {@link ActivationContext#INSTRUCTIONS}.
     */
    public int partsInContext() {
        return getActivationContext() == ActivationContext.INCLUDE_PARTS ? getActivationParts() : 0;
    }

    @Override
    public String toString() {
        return "LorebookEntry{" +
                "name='" + name + '\'' +
                '}';
    }
}