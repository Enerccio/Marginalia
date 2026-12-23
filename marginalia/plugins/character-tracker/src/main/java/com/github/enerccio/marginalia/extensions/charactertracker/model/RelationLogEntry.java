package com.github.enerccio.marginalia.extensions.charactertracker.model;

import com.github.enerccio.marginalia.extensions.storytracker.log.LogEntry;

import java.util.List;

/**
 * One change of the relationships that a run applied without asking (see {@code RelationLog}): the relationship it made
 * ({@link #getItemId()}, {@link #getText()}) and/or the ones it ended ({@link #getEndedIds()}, {@link #getEndedText()}), recorded on the
 * part it was read in (for the tidy the last processed part). {@link #getCharacterName()} names the two characters.
 */
public class RelationLogEntry extends LogEntry {

    private List<String> endedIds = List.of();
    private String endedText;
    private boolean tidy;

    public RelationLogEntry() {
    }

    /**
     * @param made      the relationship the change made, {@code null} for none
     * @param endedIds  the relationships (uuids) it ended
     * @param endedText what they said, {@code null} for none
     */
    public RelationLogEntry(long time, String characterId, String characters, CharacterRelation made, List<String> endedIds, String endedText,
                            String part, String evidence, boolean tidy) {
        super(time, characterId, characters, made == null ? null : made.getUuid(), made == null ? null : made.describe(), part, evidence);
        this.endedIds = List.copyOf(endedIds);
        this.endedText = endedText;
        this.tidy = tidy;
    }

    public List<String> getEndedIds() {
        return endedIds == null ? List.of() : endedIds;
    }

    public String getEndedText() {
        return endedText;
    }

    /** Whether the tidy made the change (not the reading of a part). */
    public boolean isTidy() {
        return tidy;
    }
}
