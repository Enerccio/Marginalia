package com.github.enerccio.marginalia.extensions.charactertracker.relations;

import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterBook;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterRelation;
import com.github.enerccio.marginalia.extensions.charactertracker.model.RelationDirection;
import com.github.enerccio.marginalia.extensions.charactertracker.relations.RelationChange.Action;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Checks the answer of the tidy and makes the changes of it: a dropped relationship ends, an update and a merge put one relationship in
 * the place of one or several. Only the numbered (not locked) relationships can change. Pure.
 */
public final class RelationTidyBuilder {

    private final CharacterBook book;
    private final RelationPrompt.Request request;
    private final String part;
    private final List<RelationChange> changes = new ArrayList<>();
    private final List<String> dropped = new ArrayList<>();
    private final Set<String> used = new HashSet<>();

    private RelationTidyBuilder(CharacterBook book, RelationPrompt.Request request, String part) {
        this.book = book;
        this.request = request;
        this.part = part;
    }

    /**
     * @param answer the answer to {@code request}, may be {@code null}
     * @param part   the last processed part (uuid): a reprocess from it takes the changes back
     */
    public static RelationChangeBuilder.Result build(CharacterBook book, RelationPrompt.Request request, RelationTidyAnswer answer, String part) {
        RelationTidyBuilder builder = new RelationTidyBuilder(book, request, part);
        if (answer != null) {
            orEmpty(answer.drop()).forEach(d -> builder.change(Action.END, List.of(d.relationship()), null, null, d.reason()));
            orEmpty(answer.update()).forEach(u -> builder.change(Action.UPDATE, List.of(u.relationship()), u.name(), u.tagline(), u.reason()));
            orEmpty(answer.merge()).forEach(m -> builder.merge(orEmpty(m.relationships()).stream().distinct().toList(), m));
        }
        return new RelationChangeBuilder.Result(builder.changes, builder.dropped);
    }

    private void merge(List<Integer> numbers, RelationTidyAnswer.Merge merge) {
        if (numbers.size() < 2) {
            dropped.add("A merge needs two or more different relationships");
            return;
        }
        change(Action.UPDATE, numbers, merge.name(), merge.tagline(), merge.reason());
    }

    private void change(Action action, List<Integer> numbers, String name, String tagline, String reason) {
        String what = "Relationship " + String.join(", ", numbers.stream().map(String::valueOf).toList());
        List<CharacterRelation> relations = new ArrayList<>();
        for (Integer number : numbers) {
            CharacterRelation relation = request.relation(number);
            if (relation == null || book.relation(relation.getUuid()) == null) {
                dropped.add(what + ": there is no relationship " + number);
                return;
            }
            if (used.contains(relation.getUuid())) {
                dropped.add(what + ": is named by more than one change");
                return;
            }
            relations.add(relation);
        }
        if (StringUtils.isBlank(reason)) {
            dropped.add(what + ": has no reason");
            return;
        }
        CharacterRelation first = relations.getFirst();
        RelationDirection direction = first.getDirection();
        for (CharacterRelation other : relations) {
            if (!first.samePair(other)) {
                dropped.add(what + ": is not between the same two characters");
                return;
            }
            if (other.getDirection() == RelationDirection.UNIDIRECTIONAL || !other.getSourceUuid().equals(first.getSourceUuid())) {
                direction = RelationDirection.UNIDIRECTIONAL;
            }
        }
        String newName = null;
        String newTagline = null;
        if (action == Action.UPDATE) {
            newName = StringUtils.trimToEmpty(name);
            newTagline = StringUtils.trimToEmpty(tagline);
            if (newName.isEmpty()) {
                dropped.add(what + ": has no name");
                return;
            }
            if (relations.size() == 1 && RelationChangeBuilder.sameName(newName, first.getName())
                    && RelationChangeBuilder.sameName(newTagline, first.getTagline())) {
                dropped.add(what + ": the update does not change it");
                return;
            }
        }
        relations.forEach(r -> used.add(r.getUuid()));
        changes.add(new RelationChange(action, RelationChangeBuilder.end(book.get(first.getSourceUuid())),
                RelationChangeBuilder.end(book.get(first.getTargetUuid())), direction, newName, newTagline,
                relations.stream().map(RelationChangeBuilder::ended).toList(), reason.strip(), part, true, true));
    }

    private static <T> List<T> orEmpty(List<T> list) {
        return list == null ? List.of() : list.stream().filter(Objects::nonNull).toList();
    }
}
