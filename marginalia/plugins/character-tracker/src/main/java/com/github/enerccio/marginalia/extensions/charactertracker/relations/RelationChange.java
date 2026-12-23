package com.github.enerccio.marginalia.extensions.charactertracker.relations;

import com.github.enerccio.marginalia.extensions.charactertracker.model.RelationDirection;

import java.util.List;

/**
 * One checked change of the relationships, as the review shows it: the user can uncheck it and correct the name and the tagline before it
 * is applied.
 */
public class RelationChange {

    /** What the change does. */
    public enum Action {
        /** A new relationship. */
        ADD,
        /** A relationship takes the place of one (or, in a tidy, of several). */
        UPDATE,
        /** A relationship ends. */
        END
    }

    /** A relationship the change ends: its uuid and what it said. */
    public record Ended(String uuid, String text) {
    }

    private final Action action;
    private final String sourceUuid;
    private final String sourceName;
    private final String targetUuid;
    private final String targetName;
    private final RelationDirection direction;
    private final List<Ended> ended;
    private final String evidence;
    private final String part;
    private final boolean evidenceFound;
    private final boolean tidy;
    private String name;
    private String tagline;
    private int partNumber;
    private boolean apply = true;

    /**
     * @param source        the character the relationship starts at
     * @param name          what the new relationship is called, {@code null} for an end
     * @param ended         the relationships the change ends, none for an add
     * @param evidence      the quote, or the reason of the tidy
     * @param part          the part (uuid) the change was read in; for the tidy the last processed part
     * @param evidenceFound whether the quote is in the part
     */
    RelationChange(Action action, End source, End target, RelationDirection direction, String name, String tagline, List<Ended> ended,
                   String evidence, String part, boolean evidenceFound, boolean tidy) {
        this.action = action;
        this.sourceUuid = source.uuid();
        this.sourceName = source.name();
        this.targetUuid = target.uuid();
        this.targetName = target.name();
        this.direction = direction;
        this.name = name;
        this.tagline = tagline;
        this.ended = List.copyOf(ended);
        this.evidence = evidence;
        this.part = part;
        this.evidenceFound = evidenceFound;
        this.tidy = tidy;
    }

    /** One end of the relationship. */
    record End(String uuid, String name) {
    }

    /** "Alice → Bob", "Alice ↔ Bob". */
    public String characters() {
        return RelationPrompt.pair(sourceName, targetName, direction, "→", "↔");
    }

    public Action getAction() {
        return action;
    }

    public String getSourceUuid() {
        return sourceUuid;
    }

    public String getTargetUuid() {
        return targetUuid;
    }

    public String getSourceName() {
        return sourceName;
    }

    public String getTargetName() {
        return targetName;
    }

    public RelationDirection getDirection() {
        return direction;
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

    public List<Ended> getEnded() {
        return ended;
    }

    public String getEvidence() {
        return evidence;
    }

    public String getPart() {
        return part;
    }

    public boolean isEvidenceFound() {
        return evidenceFound;
    }

    public boolean isTidy() {
        return tidy;
    }

    /** The position of the part on the branch (the first part is 1), 0 for the tidy. */
    public int getPartNumber() {
        return partNumber;
    }

    public void setPartNumber(int partNumber) {
        this.partNumber = partNumber;
    }

    public boolean isApply() {
        return apply;
    }

    public void setApply(boolean apply) {
        this.apply = apply;
    }
}
