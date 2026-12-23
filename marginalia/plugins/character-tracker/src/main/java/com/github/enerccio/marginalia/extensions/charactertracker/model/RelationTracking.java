package com.github.enerccio.marginalia.extensions.charactertracker.model;

import com.github.enerccio.marginalia.extensions.storytracker.process.ProcessedPart;
import com.github.enerccio.marginalia.extensions.storytracker.process.RunSettings;

import java.util.ArrayList;
import java.util.List;

/**
 * Where the relationships of a book stand in the story: how it is read, the start point, the cursor, the parts that were read and what
 * runs applied without asking.
 */
public class RelationTracking {

    private RunSettings settings = new RunSettings();
    /** The part (uuid) processing begins at; {@code null} = the start of the book. */
    private String startMessage;
    /** The last part (uuid) that was processed; {@code null} = none yet. */
    private String cursor;
    /** The parts that were processed, with the hash of their text. */
    private List<ProcessedPart> processed = new ArrayList<>();
    /** How many parts were read since the last tidy (or since the start). */
    private int partsSinceTidy;
    /** What runs applied without asking, oldest first; see {@code RelationLog}. */
    private List<RelationLogEntry> changeLog = new ArrayList<>();

    public RelationTracking() {
    }

    public RelationTracking(RunSettings settings) {
        this.settings = settings;
    }

    public RunSettings getSettings() {
        if (settings == null) {
            settings = new RunSettings();
        }
        return settings;
    }

    public String getStartMessage() {
        return startMessage;
    }

    public void setStartMessage(String startMessage) {
        this.startMessage = startMessage;
    }

    public String getCursor() {
        return cursor;
    }

    public void setCursor(String cursor) {
        this.cursor = cursor;
    }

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

    /** Whether the automatic tidy is due at the end of a run: one that applied without asking, the setting on, enough parts read. */
    public boolean tidyDue(boolean guided) {
        return !guided && getSettings().isAutoTidy() && partsSinceTidy >= getSettings().getTidyEveryParts();
    }

    public List<RelationLogEntry> getChangeLog() {
        if (changeLog == null) {
            changeLog = new ArrayList<>();
        }
        return changeLog;
    }

    /** This one, read from a checkpoint, takes the place of {@code current}: how the author set the reading up stays as it is now. */
    void keepSetupOf(RelationTracking current) {
        settings = current.getSettings();
        startMessage = current.getStartMessage();
    }
}
