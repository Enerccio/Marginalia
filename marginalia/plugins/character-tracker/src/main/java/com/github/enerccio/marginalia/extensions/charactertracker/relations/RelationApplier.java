package com.github.enerccio.marginalia.extensions.charactertracker.relations;

import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterBook;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterRelation;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterRelation.EndReason;
import com.github.enerccio.marginalia.extensions.charactertracker.model.RelationLogEntry;
import com.github.enerccio.marginalia.extensions.charactertracker.relations.RelationChange.Action;
import com.github.enerccio.marginalia.extensions.charactertracker.relations.RelationChange.Ended;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * Applies the checked changes the user kept. What they end goes to the history, with the part it was read in (for the tidy: the last
 * processed part), so that a reprocess brings it back. A change whose characters or relationships are not as the model saw them any more
 * (the author changed the map while the review waited) is skipped.
 */
public final class RelationApplier {

    /**
     * @param applied  the changes that were applied
     * @param skipped  the changes that could not be applied any more
     * @param rejected the changes the user unchecked
     */
    public record Result(int applied, int skipped, int rejected) {
    }

    private RelationApplier() {
    }

    /** @param logged whether what is applied goes into the log of the book (nobody reviewed it), see {@link RelationLog} */
    public static Result apply(CharacterBook book, List<RelationChange> changes, long now, boolean logged) {
        List<RelationLogEntry> entries = new ArrayList<>();
        int applied = 0;
        int skipped = 0;
        int rejected = 0;
        for (RelationChange change : changes) {
            if (!change.isApply()) {
                rejected++;
                continue;
            }
            RelationLogEntry entry = apply(book, change, now);
            if (entry == null) {
                skipped++;
            } else {
                entries.add(entry);
                applied++;
            }
        }
        if (logged && !entries.isEmpty()) {
            RelationLog.add(book, entries);
        }
        return new Result(applied, skipped, rejected);
    }

    /** What was done, {@code null} when the change can't be applied. */
    private static RelationLogEntry apply(CharacterBook book, RelationChange change, long now) {
        if (book.get(change.getSourceUuid()) == null || book.get(change.getTargetUuid()) == null) {
            return null;
        }
        List<CharacterRelation> ended = new ArrayList<>();
        for (Ended end : change.getEnded()) {
            CharacterRelation relation = book.relation(end.uuid());
            // gone, ended or corrected by the author meanwhile; the tidy also leaves what they locked
            if (relation == null || !relation.describe().equals(end.text()) || change.isTidy() && relation.isLocked()) {
                return null;
            }
            ended.add(relation);
        }
        CharacterRelation made = null;
        if (change.getAction() != Action.END) {
            String name = StringUtils.trimToEmpty(change.getName());
            boolean there = change.getAction() == Action.ADD && book.allRelations().stream().anyMatch(r ->
                    RelationChangeBuilder.says(r, change.getSourceUuid(), change.getTargetUuid(), change.getDirection(), name));
            if (name.isEmpty() || there) {
                return null;
            }
            made = new CharacterRelation();
            made.setSourceUuid(change.getSourceUuid());
            made.setTargetUuid(change.getTargetUuid());
            made.setDirection(change.getDirection());
            made.setName(name);
            made.setTagline(StringUtils.trimToEmpty(change.getTagline()));
            made.readIn(change.getPart(), change.isTidy(), now);
        }
        EndReason reason = change.isTidy() ? EndReason.TIDIED : made == null ? EndReason.REMOVED : EndReason.REPLACED;
        for (CharacterRelation relation : ended) {
            book.end(relation, reason, now, change.getPart(), made);
        }
        if (made != null) {
            book.put(made);
        }
        String endedText = ended.isEmpty() ? null : String.join("; ", ended.stream().map(CharacterRelation::describe).toList());
        return new RelationLogEntry(now, change.getSourceUuid(), change.characters(), made,
                ended.stream().map(CharacterRelation::getUuid).toList(), endedText, change.getPart(), change.getEvidence(), change.isTidy());
    }
}
