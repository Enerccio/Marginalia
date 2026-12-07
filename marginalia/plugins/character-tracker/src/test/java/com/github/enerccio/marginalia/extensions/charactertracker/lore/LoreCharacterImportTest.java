package com.github.enerccio.marginalia.extensions.charactertracker.lore;

import com.fasterxml.jackson.databind.JsonNode;
import com.github.enerccio.llm.commons.domain.service.inference.LLMChatMessage;
import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.llm.commons.domain.service.structured.StructuredOutputException;
import com.github.enerccio.marginalia.extensions.charactertracker.lore.LoreCharacterImport.*;
import com.github.enerccio.marginalia.extensions.charactertracker.model.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The import of characters from the lore with a model: the requests, the reading of the answers, how the answers of several
 * requests are put together and what they add to the characters of a book.
 */
class LoreCharacterImportTest {

    private static StoryCharacter character(String name, String tagline, String note) {
        StoryCharacter character = new StoryCharacter();
        character.setName(name);
        character.setTagline(tagline);
        character.setNote(note);
        return character;
    }

    private static ExtractedCharacter found(String name, String tagline, String note, String color) {
        return new ExtractedCharacter(name, tagline, note, color);
    }

    private static Findings findings(List<ExtractedCharacter> characters, List<ExtractedRelation> relations) {
        Findings findings = new Findings();
        findings.add(new ExtractedCastWithRelations(characters, relations));
        return findings;
    }

    // ---- the requests

    @Test
    void entriesAreSplitIntoPartsThatFitTheBudget() {
        List<LoreText> entries = List.of(new LoreText("A", "x".repeat(40)), new LoreText("B", "x".repeat(40)),
                new LoreText(" ", " "), new LoreText("C", "x".repeat(200)), new LoreText("D", "x".repeat(10)));
        // a token a character
        List<List<LoreText>> parts = LoreCharacterImport.split(entries, String::length, 120);
        assertEquals(List.of(List.of("A", "B"), List.of("C"), List.of("D")),
                parts.stream().map(part -> part.stream().map(LoreText::name).toList()).toList());
    }

    @Test
    void theBudgetFollowsTheContextOfTheModelUpToTheLimitOfTheSettings() {
        assertEquals(128_000 - 8000 - LoreCharacterImport.PROMPT_RESERVE, LoreCharacterImport.entryBudget(128_000, 8000, null));
        assertEquals(8192 - 2048 - LoreCharacterImport.PROMPT_RESERVE, LoreCharacterImport.entryBudget(8192, 2048, null));
        assertEquals(LoreCharacterImport.MIN_ENTRY_TOKENS, LoreCharacterImport.entryBudget(4096, 4000, null));
        // the limit of the settings
        assertEquals(20_000, LoreCharacterImport.entryBudget(128_000, 8000, 20_000));
        assertEquals(8192 - 2048 - LoreCharacterImport.PROMPT_RESERVE, LoreCharacterImport.entryBudget(8192, 2048, 20_000));
        assertEquals(LoreCharacterImport.MIN_ENTRY_TOKENS, LoreCharacterImport.entryBudget(128_000, 8000, 10));
        assertEquals(128_000 - 8000 - LoreCharacterImport.PROMPT_RESERVE, LoreCharacterImport.entryBudget(128_000, 8000, 0));
        // a model whose context is not known
        assertEquals(LoreCharacterImport.UNKNOWN_CONTEXT_ENTRY_TOKENS, LoreCharacterImport.entryBudget(null, null, null));
        assertEquals(30_000, LoreCharacterImport.entryBudget(null, null, 30_000));
    }

    @Test
    void thePayloadHasThePromptTheFormatTheKnownCharactersAndTheEntries() {
        List<LLMChatMessage> payload = LoreCharacterImport.payload("  ", "Only the main characters.", true,
                List.of("Alice (the smith)"), List.of(new LoreText("Alice", "A smith.\n")));
        assertEquals(LLMRole.SYSTEM, payload.get(0).getRole());
        String system = payload.get(0).getContent();
        assertTrue(system.startsWith(LoreCharacterImport.DEFAULT_PROMPT));
        assertTrue(system.indexOf("Only the main characters.") < system.indexOf(LoreCharacterImport.FORMAT));
        assertTrue(system.endsWith(LoreCharacterImport.RELATIONS_FORMAT));
        assertEquals(LLMRole.USER, payload.get(1).getRole());
        assertEquals(LoreCharacterImport.KNOWN + "\n- Alice (the smith)\n\n" + LoreCharacterImport.ENTRIES + "\n\n### Alice\nA smith.",
                payload.get(1).getContent());

        String own = LoreCharacterImport.systemMessage("My prompt", null, false);
        assertEquals("My prompt\n\n" + LoreCharacterImport.FORMAT, own);
    }

    @Test
    void theSchemaHasTheRelationshipsOnlyWhenAskedFor() {
        JsonNode with = LoreCharacterImport.schema(true);
        JsonNode without = LoreCharacterImport.schema(false);
        assertTrue(with.path("properties").has("relationships"));
        assertFalse(without.path("properties").has("relationships"));
        // the items may be wrapped in an allOf with the description of the list
        JsonNode items = without.path("properties").path("characters").path("items");
        JsonNode character = (items.has("allOf") ? items.path("allOf").path(0) : items).path("properties");
        assertTrue(character.has("name") && character.has("tagline") && character.has("note") && character.has("color"), without.toString());
    }

    // ---- the answers

    @Test
    void anAnswerIsRead() throws Exception {
        String answer = """
                ```json
                {"characters": [{"name": "Alice", "tagline": "the smith", "note": "Strong.", "color": "#AA3300"}],
                 "relationships": [{"source": "Alice", "target": "Bob", "mutual": false, "name": "employs", "tagline": ""}]}
                ```""";
        ExtractedCastWithRelations read = LoreCharacterImport.read(answer, true);
        assertEquals("Alice", read.characters().getFirst().name());
        assertEquals("employs", read.relationships().getFirst().name());

        ExtractedCastWithRelations noRelations = LoreCharacterImport.read(answer, false);
        assertEquals(1, noRelations.characters().size());
        assertTrue(noRelations.relationships().isEmpty());
    }

    @Test
    void anAnswerCutOffIsReadAsFarAsItGoes() throws Exception {
        ExtractedCastWithRelations read = LoreCharacterImport.read(
                "{\"characters\": [{\"name\": \"Alice\", \"tagline\": \"\", \"note\": \"\", \"color\": \"#000000\"}, {\"name\": \"Bo", false);
        assertFalse(read.characters().isEmpty());
        assertEquals("Alice", read.characters().getFirst().name());
    }

    @Test
    void anAnswerThatIsNotJsonFails() {
        assertThrows(StructuredOutputException.class, () -> LoreCharacterImport.read("I could not find any characters.", true));
    }

    @Test
    void aCharacterFoundAgainAddsWhatIsNew() {
        Findings findings = new Findings();
        assertEquals(2, findings.add(new ExtractedCastWithRelations(List.of(
                found(" Alice  Smith ", "", "Strong.", "#AA3300"),
                found("Bob", "the baker", "", "red"),
                found("  ", "nobody", "", "")), List.of())));
        assertEquals(0, findings.add(new ExtractedCastWithRelations(List.of(
                found("alice smith", "the smith", "Strong.", "#000000"),
                found("ALICE SMITH", "", "Has a dog.", null)), List.of())));

        List<ExtractedCharacter> characters = findings.characters();
        assertEquals(2, characters.size());
        ExtractedCharacter alice = characters.getFirst();
        assertEquals("Alice Smith", alice.name());
        assertEquals("the smith", alice.tagline());
        assertEquals("Strong.\n\nHas a dog.", alice.note());
        assertEquals("#aa3300", alice.color());
        // not a color the tracker takes
        assertNull(characters.get(1).color());
    }

    @Test
    void aRelationshipIsKeptOnce() {
        Findings findings = findings(List.of(found("Alice", "", "", null), found("Bob", "", "", null)), List.of(
                new ExtractedRelation("Alice", "Bob", true, "friends", ""),
                new ExtractedRelation("bob", "ALICE", true, "Friends", "since school"),
                new ExtractedRelation("Alice", "Bob", false, "employs", ""),
                new ExtractedRelation("Bob", "Alice", false, "employs", ""),
                new ExtractedRelation("Alice", "alice", false, "self", ""),
                new ExtractedRelation("Alice", "Bob", false, " ", "")));
        assertEquals(List.of("Alice<->Bob friends", "Alice->Bob employs", "Bob->Alice employs"),
                findings.relations().stream().map(r -> r.source() + (r.mutual() ? "<->" : "->") + r.target() + " " + r.name()).toList());
    }

    @Test
    void theKnownCharactersAreTheTrackersAndTheFoundOnes() {
        CharacterBook book = new CharacterBook();
        book.put(character("Alice", "the smith", ""));
        Findings findings = findings(List.of(found("alice", "x", "", null), found("Bob", "", "", null)), List.of());
        assertEquals(List.of("Alice (the smith)", "Bob"), findings.known(book));
    }

    // ---- what the import adds to the book

    @Test
    void theProposalOffersNewCharactersAndWhatFillsEmptyFields() {
        CharacterBook book = new CharacterBook();
        StoryCharacter alice = character("Alice", "", "");
        StoryCharacter bob = character("Bob", "the baker", "Bakes bread.");
        bob.setColor("#123456");
        book.put(alice);
        book.put(bob);

        Proposal proposal = LoreCharacterImport.propose(book, findings(List.of(
                found("alice", "the smith", "Strong.", "#aa3300"),
                found("Bob", "a baker", "Other text.", "#ffffff"),
                found("Carol", "the queen", "", null)), List.of()));

        assertEquals(1, proposal.unchanged());
        assertEquals(List.of(Kind.UPDATE, Kind.NEW), proposal.characters().stream().map(CharacterCandidate::kind).toList());
        assertSame(alice, proposal.characters().getFirst().existing());
    }

    @Test
    void theProposalOffersOnlyNewRelationshipsBetweenKnownCharacters() {
        CharacterBook book = new CharacterBook();
        StoryCharacter alice = character("Alice", "", "");
        StoryCharacter bob = character("Bob", "", "");
        book.put(alice);
        book.put(bob);
        CharacterRelation friends = new CharacterRelation();
        friends.setSourceUuid(bob.getUuid());
        friends.setTargetUuid(alice.getUuid());
        friends.setDirection(RelationDirection.UNIDIRECTIONAL);
        friends.setName("Friends");
        book.put(friends);

        Proposal proposal = LoreCharacterImport.propose(book, findings(List.of(found("Carol", "", "", null)), List.of(
                new ExtractedRelation("Alice", "Bob", true, "friends", ""),
                new ExtractedRelation("Alice", "Bob", false, "employs", ""),
                new ExtractedRelation("Carol", "Alice", false, "queen of", ""),
                new ExtractedRelation("Dave", "Alice", false, "knows", ""))));

        assertEquals(List.of("employs", "queen of"), proposal.relations().stream().map(r -> r.found().name()).toList());
    }

    @Test
    void applyCreatesFillsAndRelatesOnlyWhatWasChosen() {
        CharacterBook book = new CharacterBook();
        StoryCharacter alice = character("Alice", "", "Her own note.");
        book.put(alice);

        Proposal proposal = LoreCharacterImport.propose(book, findings(List.of(
                found("Alice", "the smith", "Strong.", "#aa3300"),
                found("Bob", "the baker", "Bakes.", "#00ff00"),
                found("Carol", "the queen", "", null)), List.of(
                new ExtractedRelation("Alice", "Bob", false, "employs", "since spring"),
                new ExtractedRelation("Carol", "Alice", false, "queen of", ""),
                new ExtractedRelation("Bob", "Alice", true, "friends", ""))));

        // Carol is not chosen: her relationship is not added either
        List<CharacterCandidate> chosen = proposal.characters().stream().filter(c -> !c.found().name().equals("Carol")).toList();
        Applied applied = LoreCharacterImport.apply(book, chosen, proposal.relations());

        assertEquals(new Applied(1, 1, 2), applied);
        assertEquals("the smith", alice.getTagline());
        assertEquals("Her own note.", alice.getNote());
        assertEquals("#aa3300", alice.getColor());
        StoryCharacter bob = book.sortedCharacters().stream().filter(c -> c.getName().equals("Bob")).findFirst().orElseThrow();
        assertEquals("the baker", bob.getTagline());
        assertEquals("#00ff00", bob.getColor());
        assertEquals(2, book.sortedCharacters().size());

        List<CharacterRelation> relations = book.allRelations();
        assertEquals(2, relations.size());
        CharacterRelation employs = relations.stream().filter(r -> r.getName().equals("employs")).findFirst().orElseThrow();
        assertEquals(alice.getUuid(), employs.getSourceUuid());
        assertEquals(bob.getUuid(), employs.getTargetUuid());
        assertEquals(RelationDirection.SOURCE_TARGET, employs.getDirection());
        assertEquals("since spring", employs.getTagline());
        assertEquals(RelationDirection.UNIDIRECTIONAL,
                relations.stream().filter(r -> r.getName().equals("friends")).findFirst().orElseThrow().getDirection());

        // the same import again adds nothing
        Proposal again = LoreCharacterImport.propose(book, findings(List.of(
                found("Alice", "the smith", "Strong.", "#aa3300"), found("Bob", "the baker", "Bakes.", "#00ff00")), List.of(
                new ExtractedRelation("Alice", "Bob", false, "employs", ""),
                new ExtractedRelation("Alice", "Bob", true, "friends", ""))));
        assertTrue(again.characters().isEmpty());
        assertTrue(again.relations().isEmpty());
        assertEquals(new Applied(0, 0, 0), LoreCharacterImport.apply(book, chosen, proposal.relations()));
    }
}
