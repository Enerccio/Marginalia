package com.github.enerccio.marginalia.extensions.charactertracker.model;

import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.marginalia.extensions.storytracker.process.ProcessedPart;
import com.github.enerccio.marginalia.extensions.storytracker.process.RunSettings;
import com.github.enerccio.marginalia.extensions.storytracker.process.TrackerProgress;

import java.util.*;
import java.util.function.Predicate;

/**
 * The characters and relationships of a book in memory (by uuid): the current relationships, the past ones, and where they stand in the
 * story when they follow it ({@link RelationTracking}). A change goes through {@code CharacterTrackerService.edit}, which loads the book as
 * it is stored, so that a view that shows an older copy never overwrites what a run or a command stored meanwhile.
 */
public class CharacterBook implements TrackerProgress {

    private static final Comparator<StoryCharacter> BY_NAME = Comparator
            .comparing((StoryCharacter c) -> c.getName() == null ? "" : c.getName(), String.CASE_INSENSITIVE_ORDER)
            .thenComparing(StoryCharacter::getUuid);

    private final Map<String, StoryCharacter> characters = new LinkedHashMap<>();
    private final Map<String, CharacterRelation> relations = new LinkedHashMap<>();

    private final Map<String, CharacterRelation> past = new LinkedHashMap<>();
    private RelationTracking tracking = new RelationTracking();

    private boolean promptEnabled;
    private int promptDepth = 1;
    private LLMRole promptRole = LLMRole.SYSTEM;

    public CharacterBook() {
    }

    public CharacterBook(CharacterTrackerData data) {
        if (data == null) {
            return;
        }
        promptEnabled = data.isPromptEnabled();
        promptDepth = Math.max(0, data.getPromptDepth());
        promptRole = data.getPromptRole() == null ? LLMRole.SYSTEM : data.getPromptRole();
        if (data.getCharacters() != null) {
            data.getCharacters().stream().filter(c -> c != null && c.getUuid() != null)
                    .forEach(c -> characters.put(c.getUuid(), c));
        }
        if (data.getRelations() != null) {
            data.getRelations().stream().filter(this::isWhole).forEach(r -> relations.put(r.getUuid(), r));
        }
        if (data.getPastRelations() != null) {
            data.getPastRelations().stream().filter(r -> isWhole(r) && !relations.containsKey(r.getUuid())).forEach(r -> past.put(r.getUuid(), r));
        }
        if (data.getTracking() != null) {
            tracking = data.getTracking();
        }
    }

    /** A relation of a character that is not there anymore is dropped. */
    private boolean isWhole(CharacterRelation r) {
        return r != null && r.getUuid() != null && r.getDirection() != null
                && characters.containsKey(r.getSourceUuid()) && characters.containsKey(r.getTargetUuid());
    }

    public CharacterTrackerData toData() {
        CharacterTrackerData data = new CharacterTrackerData();
        data.setCharacters(new ArrayList<>(characters.values()));
        data.setRelations(new ArrayList<>(relations.values()));
        data.setPastRelations(new ArrayList<>(past.values()));
        data.setTracking(tracking);
        data.setPromptEnabled(promptEnabled);
        data.setPromptDepth(promptDepth);
        data.setPromptRole(promptRole);
        return data;
    }

    /**
     * Whether the characters are inserted into the prompt of every generation.
     */
    public boolean isPromptEnabled() {
        return promptEnabled;
    }

    public void setPromptEnabled(boolean promptEnabled) {
        this.promptEnabled = promptEnabled;
    }

    /**
     * Number of prompt messages after the inserted characters, 0 is the very end of the prompt.
     */
    public int getPromptDepth() {
        return promptDepth;
    }

    public void setPromptDepth(int promptDepth) {
        this.promptDepth = Math.max(0, promptDepth);
    }

    public LLMRole getPromptRole() {
        return promptRole;
    }

    public void setPromptRole(LLMRole promptRole) {
        this.promptRole = promptRole == null ? LLMRole.SYSTEM : promptRole;
    }

    public StoryCharacter get(String uuid) {
        return characters.get(uuid);
    }

    /**
     * All characters ordered by name (ignoring case).
     */
    public List<StoryCharacter> sortedCharacters() {
        return characters.values().stream().sorted(BY_NAME).toList();
    }

    /**
     * Adds a new character or replaces the one with the same uuid.
     */
    public void put(StoryCharacter character) {
        characters.put(character.getUuid(), character);
    }

    /**
     * Removes the character and all its relationships.
     */
    public void delete(StoryCharacter character) {
        characters.remove(character.getUuid());
        relations.values().removeIf(r -> r.involves(character.getUuid()));
        past.values().removeIf(r -> r.involves(character.getUuid()));
    }

    /** The current relationships, in the order they were made. */
    public List<CharacterRelation> allRelations() {
        return new ArrayList<>(relations.values());
    }

    /**
     * Current relationships the character is the target of, the source of, or (unidirectional) either end of.
     */
    public List<CharacterRelation> relationsOf(StoryCharacter character) {
        return relations.values().stream().filter(r -> r.involves(character.getUuid())).toList();
    }

    public void put(CharacterRelation relation) {
        relations.put(relation.getUuid(), relation);
    }

    /** Removes the relationship for good, from the map or from the history. */
    public void delete(CharacterRelation relation) {
        relations.remove(relation.getUuid());
        past.remove(relation.getUuid());
        relink(relation);
    }

    /** The current relationship with the uuid, {@code null} when there is none (any more). */
    public CharacterRelation relation(String uuid) {
        return relations.get(uuid);
    }

    /** The past relationship with the uuid, {@code null} when there is none (any more). */
    public CharacterRelation pastRelation(String uuid) {
        return past.get(uuid);
    }

    /** The past relationships, the most recently ended first. */
    public List<CharacterRelation> pastRelations() {
        return past.values().stream().sorted(Comparator.comparingLong(CharacterRelation::getEnded).reversed()).toList();
    }

    /** The past relationships the character is in, the most recently ended first. */
    public List<CharacterRelation> pastRelationsOf(StoryCharacter character) {
        return pastRelations().stream().filter(r -> r.involves(character.getUuid())).toList();
    }

    /**
     * Moves a current relationship to the history.
     *
     * @param part        the part (uuid) the end was read in, {@code null} when the author ends it
     * @param replacement the relationship that takes its place, {@code null} for none
     */
    public void end(CharacterRelation relation, CharacterRelation.EndReason reason, long now, String part, CharacterRelation replacement) {
        if (relations.remove(relation.getUuid()) != null) {
            relation.end(reason, now, part, replacement == null ? null : replacement.getUuid());
            past.put(relation.getUuid(), relation);
        }
    }

    /** Makes a past relationship current again. */
    public void restore(CharacterRelation relation) {
        if (past.remove(relation.getUuid()) != null) {
            relation.reactivate();
            relations.put(relation.getUuid(), relation);
        }
    }

    /** The ones the deleted relationship had replaced count as replaced by what replaced it. */
    private void relink(CharacterRelation deleted) {
        past.values().stream().filter(r -> deleted.getUuid().equals(r.getReplacedBy())).forEach(r -> r.setReplacedBy(deleted.getReplacedBy()));
    }

    // --- following the story ---

    public RelationTracking getTracking() {
        return tracking;
    }

    public RunSettings getSettings() {
        return tracking.getSettings();
    }

    /** What new books start with, for a book where the tracker was never used. */
    public void startWith(RunSettings settings) {
        tracking = new RelationTracking(settings);
    }

    /**
     * Takes back what was read in the parts that {@code dropped} accepts: the relationships read there are deleted, the ones ended there
     * are current again. What the author wrote, corrected or ended stays; a relationship whose successor the author corrected stays in
     * the history, or the two would stand side by side.
     */
    @Override
    public int rewind(Predicate<String> dropped) {
        int changed = 0;
        for (Map<String, CharacterRelation> kept : List.of(relations, past)) {
            for (CharacterRelation relation : List.copyOf(kept.values())) {
                if (relation.getSourceMessage() != null && dropped.test(relation.getSourceMessage())) {
                    delete(relation);
                    changed++;
                }
            }
        }
        for (CharacterRelation relation : List.copyOf(past.values())) {
            if (relation.getEndedBy() != null && dropped.test(relation.getEndedBy()) && !relations.containsKey(relation.getReplacedBy())) {
                restore(relation);
                changed++;
            }
        }
        return changed;
    }

    /**
     * The relationships and the progress of a checkpoint in the place of the current ones. The characters, what goes into the prompt, and
     * how the author set the reading up stay as they are now.
     */
    public CharacterBook withRelationsOf(CharacterTrackerData checkpoint) {
        CharacterTrackerData data = toData();
        data.setRelations(checkpoint.getRelations());
        data.setPastRelations(checkpoint.getPastRelations());
        RelationTracking restored = checkpoint.getTracking() == null ? new RelationTracking() : checkpoint.getTracking();
        restored.keepSetupOf(tracking);
        data.setTracking(restored);
        return new CharacterBook(data);
    }

    @Override
    public String getStartMessage() {
        return tracking.getStartMessage();
    }

    @Override
    public void setStartMessage(String startMessage) {
        tracking.setStartMessage(startMessage);
    }

    @Override
    public String getCursor() {
        return tracking.getCursor();
    }

    @Override
    public void setCursor(String cursor) {
        tracking.setCursor(cursor);
    }

    @Override
    public List<ProcessedPart> getProcessed() {
        return tracking.getProcessed();
    }
}
