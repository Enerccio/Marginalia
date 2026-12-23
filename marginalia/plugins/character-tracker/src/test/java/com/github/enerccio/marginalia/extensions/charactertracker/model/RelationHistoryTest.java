package com.github.enerccio.marginalia.extensions.charactertracker.model;

import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterRelation.EndReason;
import com.google.gson.Gson;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterBookTest.character;
import static org.junit.jupiter.api.Assertions.*;

/**
 * The history of the relationships and what a rewind of the story takes back: what was read in the dropped parts, never what the author
 * wrote, corrected or ended.
 */
class RelationHistoryTest {

    private final StoryCharacter alice = character("a", "Alice");
    private final StoryCharacter bob = character("b", "Bob");
    private final CharacterBook book = new CharacterBook();

    @BeforeEach
    void characters() {
        book.put(alice);
        book.put(bob);
    }

    private CharacterRelation relation(String uuid, String name, String readIn) {
        CharacterRelation relation = CharacterBookTest.relation(uuid, alice, bob, RelationDirection.UNIDIRECTIONAL);
        relation.setName(name);
        if (readIn != null) {
            relation.readIn(readIn, false, 1);
        }
        book.put(relation);
        return relation;
    }

    private List<String> current() {
        return book.allRelations().stream().map(CharacterRelation::getName).toList();
    }

    private List<String> past() {
        return book.pastRelations().stream().map(CharacterRelation::getName).toList();
    }

    @Test
    void anEndedRelationshipIsKeptInTheHistoryAndNotInTheMap() {
        CharacterRelation friends = relation("r", "friends", null);
        book.end(friends, EndReason.REMOVED, 5, null, null);
        assertEquals(List.of(), current());
        assertEquals(List.of(), book.relationsOf(alice));
        assertEquals(List.of("friends"), book.pastRelationsOf(bob).stream().map(CharacterRelation::getName).toList());

        book.restore(friends);
        assertEquals(List.of("friends"), current());
        assertNull(friends.getEndReason());
        assertEquals(List.of(), past());
    }

    @Test
    void aRewindTakesBackWhatWasReadAndBringsBackWhatEnded() {
        CharacterRelation friends = relation("r1", "friends", null);
        CharacterRelation rivals = relation("r2", "rivals", "p2");
        book.end(friends, EndReason.REPLACED, 5, "p2", rivals);

        assertEquals(0, book.rewind(Set.of("p3")::contains));
        assertEquals(List.of("rivals"), current());
        assertEquals(2, book.rewind(Set.of("p2")::contains));
        assertEquals(List.of("friends"), current());
        assertEquals(List.of(), past());
    }

    @Test
    void aRewindGoesThroughAChainOfReplacements() {
        CharacterRelation strangers = relation("r1", "strangers", null);
        CharacterRelation friends = relation("r2", "friends", "p2");
        book.end(strangers, EndReason.REPLACED, 5, "p2", friends);
        CharacterRelation lovers = relation("r3", "lovers", "p3");
        book.end(friends, EndReason.REPLACED, 6, "p3", lovers);

        book.rewind(Set.of("p3")::contains);
        assertEquals(List.of("friends"), current());
        assertEquals(List.of("strangers"), past());
        book.rewind(Set.of("p2")::contains);
        assertEquals(List.of("strangers"), current());
    }

    @Test
    void whatTheAuthorCorrectedStaysAndItsPredecessorDoesNotComeBack() {
        CharacterRelation friends = relation("r1", "friends", null);
        CharacterRelation rivals = relation("r2", "rivals", "p2");
        book.end(friends, EndReason.REPLACED, 5, "p2", rivals);
        rivals.setName("sworn enemies");
        rivals.edited();

        book.rewind(Set.of("p2")::contains);
        assertEquals(List.of("sworn enemies"), current());
        assertEquals(List.of("friends"), past());
    }

    @Test
    void whatTheAuthorRemovedStaysRemoved() {
        CharacterRelation friends = relation("r1", "friends", null);
        book.end(friends, EndReason.REMOVED, 5, null, null);
        assertEquals(0, book.rewind(_ -> true));
        assertEquals(List.of("friends"), past());
    }

    @Test
    void deletingACharacterDeletesItsHistory() {
        book.end(relation("r1", "friends", null), EndReason.REMOVED, 5, null, null);
        book.delete(alice);
        assertEquals(List.of(), past());
    }

    @Test
    void aBookSavedBeforeTheHistoryLoadsAsItIs() {
        String old = """
                {"characters":[{"uuid":"a","name":"Alice"},{"uuid":"b","name":"Bob"}],
                 "relations":[{"uuid":"r","name":"friends","tagline":"","direction":"UNIDIRECTIONAL","sourceUuid":"a","targetUuid":"b"}],
                 "promptEnabled":true,"promptDepth":2}""";
        CharacterBook loaded = new CharacterBook(new Gson().fromJson(old, CharacterTrackerData.class));
        assertEquals(1, loaded.allRelations().size());
        assertTrue(loaded.isPromptEnabled());
        assertEquals(List.of(), loaded.pastRelations());
        assertNull(loaded.getCursor());
        assertFalse(loaded.getSettings().isAutoProcess());
        assertTrue(loaded.getSettings().isAskBeforeApplying());
        assertEquals(0, loaded.rewind(_ -> true));
    }

    @Test
    void theHistoryAndTheProgressAreStored() {
        CharacterRelation friends = relation("r1", "friends", null);
        CharacterRelation rivals = relation("r2", "rivals", "p2");
        rivals.setLocked(true);
        book.end(friends, EndReason.REPLACED, 5, "p2", rivals);
        book.setCursor("p2");
        book.getSettings().setAutoProcess(true);

        Gson gson = new Gson();
        CharacterBook loaded = new CharacterBook(gson.fromJson(gson.toJson(book.toData()), CharacterTrackerData.class));
        assertTrue(loaded.relation("r2").isLocked());
        assertEquals("p2", loaded.relation("r2").getSourceMessage());
        assertEquals("r2", loaded.pastRelation("r1").getReplacedBy());
        assertEquals(EndReason.REPLACED, loaded.pastRelation("r1").getEndReason());
        assertEquals("p2", loaded.getCursor());
        assertTrue(loaded.getSettings().isAutoProcess());
    }

    @Test
    void aCheckpointBringsBackTheRelationshipsNotTheCharactersOrTheSettings() {
        relation("r1", "friends", null);
        book.setCursor("p1");
        CharacterTrackerData checkpoint = new Gson().fromJson(new Gson().toJson(book.toData()), CharacterTrackerData.class);
        checkpoint.setCharacters(null);

        book.delete(book.relation("r1"));
        relation("r2", "rivals", "p2");
        book.setCursor("p2");
        book.setPromptEnabled(true);
        book.getSettings().setPartsPerRun(4);
        book.setStartMessage("p0");
        alice.setName("Alicia");

        CharacterBook restored = book.withRelationsOf(checkpoint);
        assertEquals(List.of("friends"), restored.allRelations().stream().map(CharacterRelation::getName).toList());
        assertEquals("p1", restored.getCursor());
        assertEquals("Alicia", restored.get("a").getName());
        assertEquals(4, restored.getSettings().getPartsPerRun());
        assertEquals("p0", restored.getStartMessage());
        assertTrue(restored.isPromptEnabled());
    }
}
