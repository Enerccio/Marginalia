package com.github.enerccio.marginalia.extensions.knowledgetracker.model;

import com.github.enerccio.marginalia.extensions.storytracker.process.Part;
import com.github.enerccio.marginalia.extensions.storytracker.process.ProcessedPart;
import com.github.enerccio.marginalia.extensions.storytracker.process.TrackerProgress;
import com.github.enerccio.marginalia.extensions.storytracker.scene.PresentCharacters;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

/**
 * Everything the plugin keeps for a book: the settings, the tracked characters and where the processing stands. Stored
 * in the book's attributes under {@link #KEY}, so it travels with backups.
 */
public class KnowledgeState implements TrackerProgress {

    public static final String KEY = "com.github.enerccio.marginalia.extensions.knowledgetracker";

    private BookSettings settings = new BookSettings();
    private List<TrackedCharacter> characters = new ArrayList<>();
    /** Message (uuid) processing begins at; {@code null} = the start of the book. */
    private String startMessage;
    /** The last message (uuid) that was processed; {@code null} = none yet. */
    private String cursor;
    /** The parts that were processed, in the order they were, with the hash of their text; information for the user. */
    private List<ProcessedPart> processed = new ArrayList<>();
    /** How many parts the model read since the last tidy (or since the start); the automatic tidy is due when it reaches the setting. */
    private int partsSinceTidy;
    /** What automatic runs applied without asking, oldest first; see {@code ChangeLog}. */
    private List<ChangeLogEntry> changeLog = new ArrayList<>();

    public TrackedCharacter findCharacter(String id) {
        return getCharacters().stream().filter(c -> c.getId().equals(id)).findFirst().orElse(null);
    }

    /**
     * The tracked character called {@code name} (its name or an alias), or {@code null}.
     */
    public TrackedCharacter findByName(String name) {
        return getCharacters().stream().filter(c -> c.isCalled(name)).findFirst().orElse(null);
    }

    /**
     * Another tracked character that is already called by {@code name} or one of {@code aliases}, or {@code null}.
     *
     * @param self the character being edited, which does not clash with itself; {@code null} for a new one
     */
    public TrackedCharacter findClash(TrackedCharacter self, String name, List<String> aliases) {
        for (TrackedCharacter other : getCharacters()) {
            if (other != self && (other.isCalled(name) || aliases.stream().anyMatch(other::isCalled))) {
                return other;
            }
        }
        return null;
    }

    public boolean deleteCharacter(String id) {
        return getCharacters().removeIf(c -> c.getId().equals(id));
    }

    /**
     * Takes back the state of the messages that {@code dropped} accepts, for every character, see
     * {@link TrackedCharacter#rewind}. The cursor is moved by the caller, which knows the order of the messages.
     *
     * @return how many things changed
     */
    @Override
    public int rewind(Predicate<String> dropped) {
        return getCharacters().stream().mapToInt(c -> c.rewind(dropped)).sum();
    }

    /**
     * The "has met" pass: a tracked character that is in the present characters field of the part has met every name in
     * it.
     */
    @Override
    public void read(Part part, Collection<String> separators) {
        List<String> names = PresentCharacters.parse(part.presentCharacters(), separators);
        Set<String> present = PresentCharacters.normalizedNames(part.presentCharacters(), separators);
        for (TrackedCharacter character : getCharacters()) {
            if (PresentCharacters.isPresent(present, character.getName(), character.getAliases())) {
                for (String name : names) {
                    character.addMet(name, part.uuid());
                }
            }
        }
    }

    /**
     * This state, read from a checkpoint, takes the place of {@code current}: what the author set up for the book (the settings and
     * the start point) stays as it is now, everything the tracker followed (the characters, the cursor, the processed parts, the
     * count for the tidy, the log) is the checkpoint's.
     */
    public void keepSetupOf(KnowledgeState current) {
        this.settings = current.getSettings();
        this.startMessage = current.getStartMessage();
    }

    public void setSettings(BookSettings settings) {
        this.settings = settings;
    }

    public BookSettings getSettings() {
        if (settings == null) {
            settings = new BookSettings();
        }
        return settings;
    }

    public List<TrackedCharacter> getCharacters() {
        if (characters == null) {
            characters = new ArrayList<>();
        }
        return characters;
    }

    @Override
    public List<ProcessedPart> getProcessed() {
        if (processed == null) {
            processed = new ArrayList<>();
        }
        return processed;
    }

    public int getPartsSinceTidy() {
        return partsSinceTidy;
    }

    /** The model read {@code parts} more parts. */
    public void partsRead(int parts) {
        partsSinceTidy += Math.max(0, parts);
    }

    /** A tidy was done or tried (even when it found nothing): the count starts again. */
    public void tidied() {
        partsSinceTidy = 0;
    }

    public List<ChangeLogEntry> getChangeLog() {
        if (changeLog == null) {
            changeLog = new ArrayList<>();
        }
        return changeLog;
    }

    @Override
    public String getStartMessage() {
        return startMessage;
    }

    @Override
    public void setStartMessage(String startMessage) {
        this.startMessage = startMessage;
    }

    @Override
    public String getCursor() {
        return cursor;
    }

    @Override
    public void setCursor(String cursor) {
        this.cursor = cursor;
    }
}
