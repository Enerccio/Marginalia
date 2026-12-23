package com.github.enerccio.marginalia.extensions.charactertracker.relations;

import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterBook;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterRelation;
import com.github.enerccio.marginalia.extensions.charactertracker.model.RelationLogEntry;
import com.github.enerccio.marginalia.extensions.storytracker.log.TrackerChangeLog;
import com.github.enerccio.marginalia.extensions.storytracker.log.TrackerChangeLog.Outcome;

import java.util.List;
import java.util.Objects;

/**
 * The log of what runs applied to the relationships without asking, over the shared {@link TrackerChangeLog}. Pure functions over the
 * book.
 * <p>
 * An entry is reverted as if the change had been unchecked in the review: the relationship it made is deleted, the ones it ended are
 * current again. Only while they are as the run left them; what the author corrected, removed or restored since is not touched.
 */
public final class RelationLog {

    private RelationLog() {
    }

    static void add(CharacterBook book, List<RelationLogEntry> entries) {
        TrackerChangeLog.add(book.getTracking().getChangeLog(), entries);
    }

    /** Whether {@link #revert} would change something now. */
    public static boolean canRevert(CharacterBook book, RelationLogEntry entry) {
        return TrackerChangeLog.canRevert(entry, undo(book));
    }

    public static Outcome revert(CharacterBook book, String entryId) {
        return TrackerChangeLog.revert(book.getTracking().getChangeLog(), entryId, undo(book));
    }

    private static TrackerChangeLog.Undo<RelationLogEntry> undo(CharacterBook book) {
        return new TrackerChangeLog.Undo<>() {
            @Override
            public Outcome check(RelationLogEntry entry) {
                if (entry.getItemId() != null) {
                    CharacterRelation made = book.relation(entry.getItemId());
                    if (made == null) {
                        return book.pastRelation(entry.getItemId()) == null ? Outcome.GONE : Outcome.ALREADY_HANDLED;
                    }
                    if (!made.describe().equals(entry.getText())) {
                        return Outcome.ALREADY_HANDLED;
                    }
                }
                for (String uuid : entry.getEndedIds()) {
                    CharacterRelation ended = book.pastRelation(uuid);
                    if (ended == null) {
                        return book.relation(uuid) == null ? Outcome.GONE : Outcome.ALREADY_HANDLED;
                    }
                    if (!Objects.equals(ended.getEndedBy(), entry.getMessageUuid())) {
                        return Outcome.ALREADY_HANDLED;
                    }
                }
                return Outcome.REVERTED;
            }

            @Override
            public void undo(RelationLogEntry entry) {
                if (entry.getItemId() != null) {
                    book.delete(book.relation(entry.getItemId()));
                }
                entry.getEndedIds().forEach(uuid -> book.restore(book.pastRelation(uuid)));
            }
        };
    }
}
