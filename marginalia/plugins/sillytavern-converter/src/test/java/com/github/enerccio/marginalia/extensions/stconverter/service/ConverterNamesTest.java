package com.github.enerccio.marginalia.extensions.stconverter.service;

import com.github.enerccio.marginalia.extensions.stconverter.model.ChatLine;
import com.github.enerccio.marginalia.extensions.stconverter.model.ConverterData;
import com.github.enerccio.marginalia.extensions.stconverter.model.TurnItem;
import com.github.enerccio.marginalia.utils.NameRenames;
import com.google.gson.Gson;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The names the author changes in the messages and the turn details.
 */
class ConverterNamesTest {

    private static NameRenames names(String... pairs) {
        List<NameRenames.Rename> renames = new ArrayList<>();
        for (int i = 0; i < pairs.length; i += 2) {
            renames.add(new NameRenames.Rename(pairs[i], pairs[i + 1]));
        }
        return new NameRenames(renames, false);
    }

    private static String change(NameRenames before, NameRenames after, String text) {
        return ConverterService.changeOf(before, after).apply(text);
    }

    @Test
    void aMessageGetsTheNewNamesAndRemembersItsSpeaker() {
        ChatLine line = new ChatLine("Alice", false, "Alice's malice. ALICE!");

        line.rename(names("Alice", "Beatrice"));

        assertEquals("Beatrice", line.getName());
        assertEquals("Beatrice's malice. BEATRICE!", line.getText());
        assertEquals("Alice", line.getSourceName());
    }

    @Test
    void allFieldsOfATurnGetTheNewNames() {
        TurnItem turn = new TurnItem(1, 2, "Alice's room", "Alice", "Alice, Bob", "Alice leaves");

        turn.rename(names("Alice", "Beatrice"));

        assertEquals("Beatrice's room", turn.getSceneSetting());
        assertEquals("Beatrice", turn.getPovCharacter());
        assertEquals("Beatrice, Bob", turn.getPresentCharacters());
        assertEquals("Beatrice leaves", turn.getInstructions());
    }

    @Test
    void theTurnDetailsFollowAChangeOfTheRenames() {
        // the first rename, another new name, no rename any more
        assertEquals("Beatrice and Bob", change(NameRenames.NONE, names("Alice", "Beatrice"), "Alice and Bob"));
        assertEquals("Clara and Bob", change(names("Alice", "Beatrice"), names("Alice", "Clara"), "Beatrice and Bob"));
        assertEquals("Alice and Bob", change(names("Alice", "Beatrice"), NameRenames.NONE, "Beatrice and Bob"));
        // one more, the first stays
        assertEquals("Beatrice and Carl", change(names("Alice", "Beatrice"), names("Alice", "Beatrice", "Bob", "Carl"), "Beatrice and Bob"));
        // nothing changed; an old name the model wrote all the same is fixed by saving the renames again
        assertEquals("Beatrice and Beatrice", change(names("Alice", "Beatrice"), names("Alice", "Beatrice"), "Beatrice and Alice"));
    }

    @Test
    void swappedNamesAreSwappedOnceAndBack() {
        NameRenames swap = names("Alice", "Bob", "Bob", "Alice");

        assertEquals("Bob hits Alice", change(NameRenames.NONE, swap, "Alice hits Bob"));
        assertEquals("Bob hits Alice", change(swap, swap, "Bob hits Alice"));
        assertEquals("Alice hits Bob", change(swap, NameRenames.NONE, "Bob hits Alice"));
    }

    @Test
    void aNewNameIsNotTakenForAnOldOne() {
        // Beatrice in the turn details is Alice, not the Beatrice of the chat that is renamed now
        assertEquals("Beatrice", change(names("Alice", "Beatrice"), names("Alice", "Beatrice", "Beatrice", "Clara"), "Beatrice"));
    }

    @Test
    void theNamesOfferedAreThoseOfTheSource() {
        ConverterData data = new ConverterData();
        ChatLine line = new ChatLine("Alice Liddell", false, "Hello");
        data.setRenames(List.of(new NameRenames.Rename("Alice", "Beatrice")));
        line.rename(names("Alice", "Beatrice"));
        data.setChat(List.of(line));
        data.setTurns(List.of(new TurnItem(1, 1, "", "Beatrice", "Beatrice, Bob (angry)", "")));

        assertEquals(List.of("Alice", "Alice Liddell", "Bob", "Liddell"), ConverterService.namesToOffer(data));
    }

    @Test
    void theRenamesOfTheLoreAreReadFromTheEntriesTheImportMakes() {
        assertEquals(new NameRenames.Rename("Alice", "Beatrice"), ConverterService.renameOf("Alice → Beatrice", "Alice, Beatrice"));
        assertNull(ConverterService.renameOf("Alice → Beatrice", "door"));
        assertNull(ConverterService.renameOf("Alice", "Alice"));
        assertNull(ConverterService.renameOf(null, null));
    }

    @Test
    void theRenamesAreKeptWithTheBook() {
        ConverterData data = new ConverterData();
        data.setRenames(new ArrayList<>(List.of(new NameRenames.Rename("Alice", "Beatrice"))));
        Gson gson = new Gson();

        assertEquals(data.getRenames(), gson.fromJson(gson.toJson(data), ConverterData.class).getRenames());
        // data stored without them
        assertEquals(List.of(), gson.fromJson("{}", ConverterData.class).getRenames());
    }
}
