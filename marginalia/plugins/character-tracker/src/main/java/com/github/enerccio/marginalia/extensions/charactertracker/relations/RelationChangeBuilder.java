package com.github.enerccio.marginalia.extensions.charactertracker.relations;

import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterBook;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterRelation;
import com.github.enerccio.marginalia.extensions.charactertracker.model.RelationDirection;
import com.github.enerccio.marginalia.extensions.charactertracker.model.StoryCharacter;
import com.github.enerccio.marginalia.extensions.charactertracker.relations.RelationChange.Action;
import com.github.enerccio.marginalia.extensions.charactertracker.relations.RelationChange.End;
import com.github.enerccio.marginalia.extensions.charactertracker.relations.RelationChange.Ended;
import com.github.enerccio.marginalia.extensions.storytracker.process.Evidence;
import com.github.enerccio.marginalia.extensions.storytracker.process.Part;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

/**
 * Checks the answer of the model against the book and makes the changes of it; what can't be used is left out, one line each. Pure.
 */
public final class RelationChangeBuilder {

    /**
     * @param changes the changes that can be applied
     * @param dropped what was left out of the answer, one line each
     */
    public record Result(List<RelationChange> changes, List<String> dropped) {
    }

    private final CharacterBook book;
    private final RelationPrompt.Request request;
    private final List<RelationChange> changes = new ArrayList<>();
    private final List<String> dropped = new ArrayList<>();
    /** The relationships (uuids) that a change of the answer ends already. */
    private final Set<String> used = new HashSet<>();

    private RelationChangeBuilder(CharacterBook book, RelationPrompt.Request request) {
        this.book = book;
        this.request = request;
    }

    /** @param answer the answer to {@code request}, may be {@code null} */
    public static Result build(CharacterBook book, RelationPrompt.Request request, RelationAnswer answer) {
        RelationChangeBuilder builder = new RelationChangeBuilder(book, request);
        List<RelationAnswer.Change> all = answer == null || answer.changes() == null ? List.of()
                : answer.changes().stream().filter(Objects::nonNull).toList();
        // what ends first: a relationship that takes the place of an ended one is not a repeat of it
        all.stream().filter(c -> action(c.action()) != Action.ADD).forEach(builder::check);
        all.stream().filter(c -> action(c.action()) == Action.ADD).forEach(builder::check);
        return new Result(builder.changes, builder.dropped);
    }

    private void check(RelationAnswer.Change c) {
        Action action = action(c.action());
        if (action == null) {
            dropped.add("There is no action " + c.action());
            return;
        }
        String what = action == Action.ADD ? c.source() + " – " + c.target() + " (" + c.name() + ")" : "Relationship " + c.relationship();
        if (c.message() < 1 || c.message() > request.parts().size()) {
            dropped.add(what + ": names a message that does not exist (" + c.message() + ")");
            return;
        }
        if (StringUtils.isBlank(c.evidence())) {
            dropped.add(what + ": has no evidence");
            return;
        }
        Part part = request.parts().get(c.message() - 1);
        if (action == Action.ADD) {
            add(c, what, part);
        } else {
            change(c, action, what, part);
        }
    }

    private void add(RelationAnswer.Change c, String what, Part part) {
        StoryCharacter source = request.cast().find(c.source());
        StoryCharacter target = request.cast().find(c.target());
        if (source == null || target == null) {
            dropped.add(what + ": " + (source == null ? c.source() : c.target()) + " is not a character of the map");
            return;
        }
        if (source == target) {
            dropped.add(what + ": both ends are the same character");
            return;
        }
        if (StringUtils.isBlank(c.name())) {
            dropped.add(what + ": has no name");
            return;
        }
        RelationDirection direction = Boolean.TRUE.equals(c.mutual()) ? RelationDirection.UNIDIRECTIONAL : RelationDirection.SOURCE_TARGET;
        String name = c.name().strip();
        boolean there = book.allRelations().stream().filter(r -> !used.contains(r.getUuid()))
                .anyMatch(r -> says(r, source.getUuid(), target.getUuid(), direction, name));
        if (there) {
            dropped.add(what + ": is in the map already");
            return;
        }
        boolean repeated = changes.stream().filter(o -> o.getAction() != Action.END).anyMatch(o -> sameName(o.getName(), name)
                && sameEnds(o.getSourceUuid(), o.getTargetUuid(), o.getDirection(), source.getUuid(), target.getUuid(), direction));
        if (repeated) {
            return;
        }
        changes.add(new RelationChange(Action.ADD, end(source), end(target), direction, name, StringUtils.trimToEmpty(c.tagline()), List.of(),
                c.evidence().strip(), part.uuid(), Evidence.found(part.text(), c.evidence()), false));
    }

    private void change(RelationAnswer.Change c, Action action, String what, Part part) {
        CharacterRelation relation = request.relation(c.relationship());
        if (relation == null || book.relation(relation.getUuid()) == null) {
            dropped.add(what + ": there is no such relationship");
            return;
        }
        if (used.contains(relation.getUuid())) {
            dropped.add(what + ": is named by more than one change");
            return;
        }
        RelationDirection direction = c.mutual() == null ? relation.getDirection()
                : c.mutual() ? RelationDirection.UNIDIRECTIONAL : RelationDirection.SOURCE_TARGET;
        String name = null;
        String tagline = null;
        if (action == Action.UPDATE) {
            name = StringUtils.isBlank(c.name()) ? StringUtils.defaultString(relation.getName()) : c.name().strip();
            // a new name without a tagline has none: the old one belongs to the old name
            tagline = c.tagline() != null ? c.tagline().strip() : sameName(name, relation.getName()) ? StringUtils.defaultString(relation.getTagline()) : "";
            if (name.isBlank() || direction == relation.getDirection() && sameName(name, relation.getName()) && sameName(tagline, relation.getTagline())) {
                dropped.add(what + ": the update does not change it");
                return;
            }
        }
        used.add(relation.getUuid());
        changes.add(new RelationChange(action, end(book.get(relation.getSourceUuid())), end(book.get(relation.getTargetUuid())), direction, name,
                tagline, List.of(ended(relation)), c.evidence().strip(), part.uuid(), Evidence.found(part.text(), c.evidence()), false));
    }

    static Ended ended(CharacterRelation relation) {
        return new Ended(relation.getUuid(), relation.describe());
    }

    static End end(StoryCharacter character) {
        return new End(character.getUuid(), character.getName().strip());
    }

    static boolean sameName(String a, String b) {
        return Evidence.norm(a).equals(Evidence.norm(b));
    }

    /** Whether the relationship says this already: the same two characters, the same name, not the other way round. */
    static boolean says(CharacterRelation relation, String source, String target, RelationDirection direction, String name) {
        return sameName(relation.getName(), name)
                && sameEnds(relation.getSourceUuid(), relation.getTargetUuid(), relation.getDirection(), source, target, direction);
    }

    /** The same two characters, and not one way there and the other way here. */
    private static boolean sameEnds(String source1, String target1, RelationDirection direction1, String source2, String target2,
                                    RelationDirection direction2) {
        if (source1.equals(source2) && target1.equals(target2)) {
            return true;
        }
        return source1.equals(target2) && target1.equals(source2)
                && (direction1 == RelationDirection.UNIDIRECTIONAL || direction2 == RelationDirection.UNIDIRECTIONAL);
    }

    private static Action action(String text) {
        return switch (StringUtils.trimToEmpty(text).toLowerCase(Locale.ROOT)) {
            case "add", "new" -> Action.ADD;
            case "update", "change", "replace" -> Action.UPDATE;
            case "end", "remove", "delete" -> Action.END;
            default -> null;
        };
    }
}
