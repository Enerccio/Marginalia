package com.github.enerccio.marginalia.extensions.charactertracker.relations;

import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterBook;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterRelation;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterRelation.EndReason;
import com.github.enerccio.marginalia.extensions.charactertracker.model.RelationDirection;
import com.github.enerccio.marginalia.extensions.charactertracker.model.RelationLogEntry;
import com.github.enerccio.marginalia.extensions.charactertracker.model.StoryCharacter;
import com.github.enerccio.marginalia.extensions.storytracker.log.TrackerChangeLog.Outcome;
import com.github.enerccio.marginalia.extensions.storytracker.process.Part;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/** From the answer of the model to the map: the request, the checks, what is applied, the log and the tidy. */
class RelationUpdateTest {

    private final CharacterBook book = new CharacterBook();
    private final List<Part> parts = List.of(
            new Part("p1", "Alice", "Alice, Bob", "Alice gave the ring back. \"It is over,\" she said."),
            new Part("p2", "Bob", "Bob, Carol", "Bob and Carol swore to hunt the wolf together."));

    @BeforeEach
    void cast() {
        character("a", "Alice Moore");
        character("b", "Bob");
        character("c", "Carol");
        relation("r1", "a", "b", RelationDirection.UNIDIRECTIONAL, "engaged");
        relation("r2", "b", "c", RelationDirection.SOURCE_TARGET, "employs");
    }

    private void character(String uuid, String name) {
        StoryCharacter character = new StoryCharacter();
        character.setUuid(uuid);
        character.setName(name);
        book.put(character);
    }

    private CharacterRelation relation(String uuid, String source, String target, RelationDirection direction, String name) {
        CharacterRelation relation = new CharacterRelation();
        relation.setUuid(uuid);
        relation.setSourceUuid(source);
        relation.setTargetUuid(target);
        relation.setDirection(direction);
        relation.setName(name);
        relation.setTagline("");
        book.put(relation);
        return relation;
    }

    private static RelationAnswer.Change add(String source, String target, boolean mutual, String name) {
        return new RelationAnswer.Change("add", null, source, target, mutual, name, null, "swore to hunt the wolf together", 2);
    }

    private static RelationAnswer.Change update(int number, String name, String tagline) {
        return new RelationAnswer.Change("update", number, null, null, null, name, tagline, "gave the ring back", 1);
    }

    private static RelationAnswer.Change end(int number) {
        return new RelationAnswer.Change("end", number, null, null, null, null, null, "It is over", 1);
    }

    private RelationChangeBuilder.Result build(RelationAnswer.Change... changes) {
        return RelationChangeBuilder.build(book, RelationPrompt.reading(book, "", parts, null), new RelationAnswer(List.of(changes)));
    }

    private List<String> map() {
        return book.allRelations().stream().map(r -> RelationPrompt.line(book, r)).toList();
    }

    // --- the request ---

    @Test
    void theRequestHasTheCastTheNumberedRelationshipsAndTheParts() {
        RelationPrompt.Request request = RelationPrompt.reading(book, "The wolf is real.", parts, "my prompt");
        assertEquals("my prompt", request.system());
        assertEquals("""
                [World]
                The wolf is real.

                [Characters]
                - Alice Moore
                - Bob
                - Carol

                [Relationships]
                1. Alice Moore <-> Bob: engaged
                2. Bob -> Carol: employs

                [Messages]
                #1 (POV Alice; present: Alice, Bob)
                Alice gave the ring back. "It is over," she said.

                #2 (POV Bob; present: Bob, Carol)
                Bob and Carol swore to hunt the wolf together.""", request.user());
        assertFalse(request.isEmpty());
    }

    @Test
    void nothingIsAskedWithoutACharacterOfTheMapInTheParts() {
        assertTrue(RelationPrompt.reading(book, "", List.of(new Part("p", "", "Rain fell on the empty road.")), null).isEmpty());
        assertFalse(RelationPrompt.reading(book, "", List.of(new Part("p", "", "Miss Moore came in.")), null).isEmpty());
        CharacterBook alone = new CharacterBook();
        alone.put(book.get("a"));
        assertTrue(RelationPrompt.reading(alone, "", parts, null).isEmpty());
    }

    @Test
    void charactersAreFoundByAPartOfTheirName() {
        Cast cast = new Cast(book);
        assertEquals("a", cast.find("alice moore").getUuid());
        assertEquals("a", cast.find("Alice").getUuid());
        assertNull(cast.find("Dave"));
        assertNull(cast.find(null));
        character("d", "Jonas Moore");
        assertNull(new Cast(book).find("Moore"), "two characters are called so");
    }

    @Test
    void namesWithoutSpacesAreFoundByTheGivenName() {
        CharacterBook japanese = new CharacterBook();
        StoryCharacter sakura = new StoryCharacter();
        sakura.setName("春野サクラ");
        japanese.put(sakura);
        assertEquals(1, new Cast(japanese).mentionedIn(List.of(new Part("p", "", "サクラは笑った。"))).size());
        assertEquals(0, new Cast(japanese).mentionedIn(List.of(new Part("p", "", "雨が降っていた。"))).size());
    }

    // --- the checks ---

    @Test
    void whatCanNotBeUsedIsLeftOutWithALine() {
        RelationChangeBuilder.Result result = build(add("Alice", "Dave", true, "friends"), add("Bob", "Bob", true, "friends"),
                add("Bob", "Carol", false, "Employs"), add("Alice", "Carol", true, " "), end(7), update(2, "employs", ""),
                new RelationAnswer.Change("end", 1, null, null, null, null, null, " ", 1),
                new RelationAnswer.Change("end", 1, null, null, null, null, null, "x", 9),
                new RelationAnswer.Change("dance", 1, null, null, null, null, null, "x", 1));
        assertEquals(List.of(), result.changes());
        assertEquals(9, result.dropped().size(), result.dropped().toString());
        assertEquals(List.of(), RelationChangeBuilder.build(book, RelationPrompt.reading(book, "", parts, null), null).changes());
    }

    @Test
    void aRelationshipIsChangedOnceAndARepeatedAddIsOne() {
        RelationChangeBuilder.Result result = build(end(1), update(1, "enemies", ""), add("Alice", "Carol", true, "friends"),
                add("Carol", "Alice", true, "Friends"));
        assertEquals(2, result.changes().size());
    }

    @Test
    void aQuoteThatIsNotInThePartIsMarked() {
        assertTrue(build(end(1)).changes().getFirst().isEvidenceFound());
        assertFalse(build(new RelationAnswer.Change("end", 1, null, null, null, null, null, "He left for the sea", 1)).changes().getFirst().isEvidenceFound());
    }

    // --- what is applied ---

    @Test
    void theChangesAreAppliedAndWhatTheyEndGoesToTheHistory() {
        List<RelationChange> changes = build(update(1, "former fiancés", "she gave the ring back"), add("Bob", "Carol", true, "hunting partners")).changes();
        RelationApplier.Result result = RelationApplier.apply(book, changes, 10, false);
        assertEquals(new RelationApplier.Result(2, 0, 0), result);
        assertEquals(List.of("Bob -> Carol: employs", "Alice Moore <-> Bob: former fiancés, she gave the ring back",
                "Bob <-> Carol: hunting partners"), map());
        CharacterRelation old = book.pastRelation("r1");
        assertEquals(EndReason.REPLACED, old.getEndReason());
        assertEquals("p1", old.getEndedBy());
        assertEquals(List.of(), book.getTracking().getChangeLog(), "the user reviewed it");

        book.rewind("p1"::equals);
        assertTrue(map().contains("Alice Moore <-> Bob: engaged"));
        assertEquals(3, map().size());
    }

    @Test
    void whatTheAuthorChangedMeanwhileIsNotOverwritten() {
        List<RelationChange> changes = build(update(1, "former fiancés", ""), end(2)).changes();
        book.relation("r1").setName("married");
        changes.get(1).setApply(false);
        assertEquals(new RelationApplier.Result(0, 1, 1), RelationApplier.apply(book, changes, 10, true));
        assertEquals(List.of("Alice Moore <-> Bob: married", "Bob -> Carol: employs"), map());
    }

    @Test
    void theUserCorrectsTheNameInTheReview() {
        List<RelationChange> changes = build(add("Alice", "Carol", true, "friends")).changes();
        changes.getFirst().setName("best friends");
        RelationApplier.apply(book, changes, 10, false);
        assertTrue(map().contains("Alice Moore <-> Carol: best friends"));
    }

    // --- the log ---

    @Test
    void anAppliedChangeIsTakenBackFromTheLog() {
        RelationApplier.apply(book, build(update(1, "enemies", "")).changes(), 10, true);
        RelationLogEntry entry = book.getTracking().getChangeLog().getFirst();
        assertEquals("Alice Moore ↔ Bob", entry.getCharacterName());
        assertEquals("engaged", entry.getEndedText());
        assertTrue(RelationLog.canRevert(book, entry));
        assertEquals(Outcome.REVERTED, RelationLog.revert(book, entry.getId()));
        assertEquals(List.of("Bob -> Carol: employs", "Alice Moore <-> Bob: engaged"), map());
    }

    @Test
    void aChangeTheAuthorCorrectedIsNotTakenBack() {
        RelationApplier.apply(book, build(update(1, "enemies", "")).changes(), 10, true);
        RelationLogEntry entry = book.getTracking().getChangeLog().getFirst();
        CharacterRelation enemies = book.relation(entry.getItemId());
        enemies.setName("sworn enemies");
        enemies.edited();
        assertFalse(RelationLog.canRevert(book, entry));
        assertNotEquals(Outcome.REVERTED, RelationLog.revert(book, entry.getId()));
        assertTrue(map().contains("Alice Moore <-> Bob: sworn enemies"));
    }

    // --- the tidy ---

    @Test
    void theTidyShowsLockedOnesWithoutANumberAndLeavesOutWhoIsNotThere() {
        character("d", "Dave");
        character("e", "Erin");
        relation("r3", "d", "e", RelationDirection.UNIDIRECTIONAL, "siblings");
        book.relation("r1").setLocked(true);
        RelationPrompt.Request request = RelationPrompt.tidy(book, parts, null);
        assertTrue(request.user().contains("- (stays) Alice Moore <-> Bob: engaged\n1. Bob -> Carol: employs"), request.user());
        assertFalse(request.user().contains("siblings"));
    }

    @Test
    void theTidyDropsRewordsAndMerges() {
        relation("r3", "b", "a", RelationDirection.SOURCE_TARGET, "loves");
        RelationPrompt.Request request = RelationPrompt.tidy(book, parts, null);
        RelationTidyAnswer answer = new RelationTidyAnswer(List.of(new RelationTidyAnswer.Drop(2, "he fired her"), new RelationTidyAnswer.Drop(9, "x")),
                null, List.of(new RelationTidyAnswer.Merge(List.of(1, 3), "in love", "engaged", "the same")));
        RelationChangeBuilder.Result built = RelationTidyBuilder.build(book, request, answer, "p2");
        assertEquals(1, built.dropped().size());
        RelationApplier.apply(book, built.changes(), 10, true);
        assertEquals(List.of("Alice Moore <-> Bob: in love, engaged"), map());
        assertEquals(3, book.pastRelations().size());
        assertTrue(book.pastRelations().stream().allMatch(r -> r.getEndReason() == EndReason.TIDIED));
        book.rewind("p2"::equals);
        assertEquals(3, map().size());
    }

    @Test
    void theTidyMergesOnlyTheSameTwoAndNeedsAReason() {
        RelationPrompt.Request request = RelationPrompt.tidy(book, parts, null);
        RelationTidyAnswer answer = new RelationTidyAnswer(List.of(new RelationTidyAnswer.Drop(1, "")),
                List.of(new RelationTidyAnswer.Update(2, "employs", null, "same")),
                List.of(new RelationTidyAnswer.Merge(List.of(1, 2), "all", null, "x"), new RelationTidyAnswer.Merge(List.of(1, 1), "all", null, "x")));
        RelationChangeBuilder.Result built = RelationTidyBuilder.build(book, request, answer, "p2");
        assertEquals(List.of(), built.changes());
        assertEquals(4, built.dropped().size(), built.dropped().toString());
    }

    @Test
    void aRelationshipLockedDuringTheReviewStays() {
        RelationPrompt.Request request = RelationPrompt.tidy(book, parts, null);
        RelationChangeBuilder.Result built = RelationTidyBuilder.build(book, request,
                new RelationTidyAnswer(List.of(new RelationTidyAnswer.Drop(1, "over")), null, null), "p2");
        book.relation("r1").setLocked(true);
        assertEquals(1, RelationApplier.apply(book, built.changes(), 10, true).skipped());
        assertEquals(2, map().size());
    }
}
