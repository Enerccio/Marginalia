package com.github.enerccio.marginalia.extensions.charactertracker.model;

import java.util.UUID;

/**
 * A relationship between two characters. It is <b>current</b> (in the map and the prompt) or <b>past</b> (replaced or ended; kept in the
 * history of the book and shown, never sent). Nothing the author wrote is lost: a relationship the story ends goes to the history, only a
 * delete removes it for good.
 */
public class CharacterRelation {

    /** Why a relationship left the map. */
    public enum EndReason {
        /** A newer relationship of the two characters took its place. */
        REPLACED,
        /** It ended, or the author removed it. */
        REMOVED,
        /** The tidy dropped it, reworded it or merged it with others. */
        TIDIED
    }

    private String uuid = UUID.randomUUID().toString();
    private RelationDirection direction = RelationDirection.SOURCE_TARGET;
    private String name = "";
    private String tagline = "";
    /**
     * Uuid of the {@link StoryCharacter} the relation starts at.
     */
    private String sourceUuid;
    /**
     * Uuid of the {@link StoryCharacter} the relation points to.
     */
    private String targetUuid;
    /** The tidy leaves a locked relationship alone (the reading of the story can still change it). */
    private boolean locked;
    /** The part (uuid) the model read the relationship in; {@code null} for one the author wrote or corrected. */
    private String sourceMessage;
    /** The tidy wrote it after {@link #sourceMessage}, the story did not state it there. */
    private boolean fromTidy;
    private long created;
    /** When it left the map, 0 while it is current. */
    private long ended;
    private EndReason endReason;
    /** The part (uuid) the model read its end in; {@code null} while it is current, or when the author ended it. */
    private String endedBy;
    /** The relationship (uuid) that took its place, {@code null} for none. */
    private String replacedBy;

    /** Makes the relationship the author's: what a reprocess takes back is not theirs. */
    public void edited() {
        sourceMessage = null;
        fromTidy = false;
    }

    /**
     * It leaves the map.
     *
     * @param part        the part the end was read in, {@code null} when the author ended it
     * @param replacement the relationship that takes its place, {@code null} for none
     */
    void end(EndReason reason, long now, String part, String replacement) {
        endReason = reason;
        ended = now;
        endedBy = part;
        replacedBy = replacement;
    }

    /** It is current again. */
    void reactivate() {
        end(null, 0, null, null);
    }

    public boolean isLocked() {
        return locked;
    }

    public void setLocked(boolean locked) {
        this.locked = locked;
    }

    public String getSourceMessage() {
        return sourceMessage;
    }

    /** @param fromTidy whether the tidy wrote it after the part, instead of the story stating it there */
    public void readIn(String part, boolean fromTidy, long now) {
        this.sourceMessage = part;
        this.fromTidy = fromTidy;
        this.created = now;
    }

    public boolean isFromTidy() {
        return fromTidy;
    }

    public long getCreated() {
        return created;
    }

    public long getEnded() {
        return ended;
    }

    public EndReason getEndReason() {
        return endReason;
    }

    public String getEndedBy() {
        return endedBy;
    }

    public String getReplacedBy() {
        return replacedBy;
    }

    void setReplacedBy(String replacedBy) {
        this.replacedBy = replacedBy;
    }

    /** "friends, since school": the name and the tagline, one line. */
    public String describe() {
        String first = name == null ? "" : name.strip();
        String second = tagline == null ? "" : tagline.strip();
        return second.isEmpty() ? first : first.isEmpty() ? second : first + ", " + second;
    }

    /** Whether the two relationships are between the same two characters, whichever way they go. */
    public boolean samePair(CharacterRelation other) {
        return involves(other.sourceUuid) && involves(other.targetUuid) && other.involves(sourceUuid) && other.involves(targetUuid);
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public RelationDirection getDirection() {
        return direction;
    }

    public void setDirection(RelationDirection direction) {
        this.direction = direction;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTagline() {
        return tagline;
    }

    public void setTagline(String tagline) {
        this.tagline = tagline;
    }

    public String getSourceUuid() {
        return sourceUuid;
    }

    public void setSourceUuid(String sourceUuid) {
        this.sourceUuid = sourceUuid;
    }

    public String getTargetUuid() {
        return targetUuid;
    }

    public void setTargetUuid(String targetUuid) {
        this.targetUuid = targetUuid;
    }

    public boolean involves(String characterUuid) {
        return characterUuid != null && (characterUuid.equals(sourceUuid) || characterUuid.equals(targetUuid));
    }

    /**
     * The character at the other end of the relation, seen from {@code characterUuid}.
     */
    public String otherEnd(String characterUuid) {
        return characterUuid != null && characterUuid.equals(sourceUuid) ? targetUuid : sourceUuid;
    }
}
