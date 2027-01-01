package com.github.enerccio.marginalia.extensions.formsofaddress;

import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.extensions.formsofaddress.model.AddressData;
import com.github.enerccio.marginalia.extensions.formsofaddress.model.AddressText;
import com.github.enerccio.marginalia.extensions.formsofaddress.service.AddressService;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The matrix of a book, the text made of it and how it is stored.
 */
class AddressDataTest {

    private final AddressService service = new AddressService();

    private static AddressData matrix(String... names) {
        AddressData data = new AddressData();
        for (String name : names) {
            assertTrue(data.add(name), name);
        }
        return data;
    }

    private static String id(AddressData data, String name) {
        return data.getPeople().stream().filter(person -> person.name().equals(name)).findFirst().orElseThrow().id();
    }

    private static void form(AddressData data, String speaker, String addressed, String form) {
        data.setForm(id(data, speaker), id(data, addressed), form);
    }

    private static List<String> lines(String text) {
        return text.lines().filter(line -> line.startsWith("- ")).toList();
    }

    @Test
    void everyFilledPairIsALineAndTheDirectionsDiffer() {
        AddressData data = matrix("Rin Kobayashi", "Tomas Hale", "Mara");
        form(data, "Rin Kobayashi", "Tomas Hale", "  Hale-sensei,  Professor ");
        form(data, "Tomas Hale", "Rin Kobayashi", "Rin");
        assertEquals(List.of("- Rin Kobayashi -> Tomas Hale: Hale-sensei, Professor", "- Tomas Hale -> Rin Kobayashi: Rin"),
                lines(AddressText.build(data)));
    }

    @Test
    void nothingFilledInIsNoText() {
        AddressData data = matrix("Rin", "Tomas");
        assertEquals("", AddressText.build(data));
        form(data, "Rin", "Tomas", "Tom");
        form(data, "Rin", "Tomas", "  ");
        assertEquals("", AddressText.build(data), "a cleared field");
        data.setForm(id(data, "Rin"), id(data, "Rin"), "me");
        assertEquals("", AddressText.build(data), "nobody addresses themselves");
    }

    @Test
    void aListOfCharactersLeavesOnlyThePairsAmongThem() {
        AddressData data = matrix("Rin Kobayashi", "Tomas Hale", "Mara");
        form(data, "Rin Kobayashi", "Tomas Hale", "Professor");
        form(data, "Rin Kobayashi", "Mara", "Mars");
        form(data, "Mara", "Tomas Hale", "Tom");
        assertEquals(List.of("- Rin Kobayashi -> Tomas Hale: Professor"),
                lines(AddressText.build(data, "Rin (wounded), Professor Tomas Hale")));
        assertEquals(3, lines(AddressText.build(data, " ")).size(), "no list is everybody");
        assertEquals("", AddressText.build(data, "Rin"));
        assertEquals("", AddressText.build(data, "Somebody, Else"));
    }

    @Test
    void aRenamedCharacterKeepsTheFormsAndADeletedOneTakesThemAlong() {
        AddressData data = matrix("Rin", "Tomas", "Mara");
        form(data, "Rin", "Tomas", "Tom");
        form(data, "Tomas", "Mara", "Mars");
        assertTrue(data.rename(id(data, "Tomas"), "Tomas Hale"));
        assertEquals(List.of("- Rin -> Tomas Hale: Tom", "- Tomas Hale -> Mara: Mars"), lines(AddressText.build(data)));
        data.remove(id(data, "Tomas Hale"));
        assertEquals("", AddressText.build(data));
        assertEquals(2, data.getPeople().size());
    }

    @Test
    void aNameIsThereOnce() {
        AddressData data = matrix("Rin", "Tomas");
        assertFalse(data.add(" rin "));
        assertFalse(data.add(" "));
        assertFalse(data.rename(id(data, "Tomas"), "RIN"));
        assertTrue(data.rename(id(data, "Rin"), "RIN"), "its own name in another case");
    }

    @Test
    void theSuggestionsAreWhatOthersSayAndThePartsOfTheName() {
        AddressData data = matrix("Rin", "Tomas Hale", "Mara");
        form(data, "Rin", "Tomas Hale", "Professor");
        form(data, "Mara", "Tomas Hale", "Hale");
        assertEquals(List.of("Professor", "Hale", "Tomas Hale", "Tomas"), data.suggestions(id(data, "Tomas Hale")));
    }

    @Test
    void theBookKeepsTheMatrixAndMissingValuesHaveDefaults() {
        AddressData data = matrix("Rin", "Tomas");
        form(data, "Rin", "Tomas", "Tom");
        data.setDepth(3);
        data.setRole(LLMRole.USER);
        AddressData read = service.read(book(new Gson().toJson(data)));
        assertEquals(AddressText.build(data), AddressText.build(read));
        assertEquals(3, read.getDepth());
        assertEquals(LLMRole.USER, read.getRole());

        AddressData empty = service.read(book("{\"people\": null, \"forms\": null, \"role\": null}"));
        assertEquals(LLMRole.SYSTEM, empty.getRole());
        assertEquals(1, empty.getDepth());
        assertEquals("", AddressText.build(empty));
        assertTrue(empty.add("Rin"));
        assertTrue(empty.add("Tomas"));
        form(empty, "Rin", "Tomas", "Tom");
        assertEquals(1, lines(AddressText.build(empty)).size());
        assertTrue(service.read(new Manuscript()).getPeople().isEmpty());
    }

    @Test
    void onlyAFilledMatrixThatIsSwitchedOnIsInserted() {
        AddressData data = matrix("Rin", "Tomas");
        assertNull(service.insertion(data));
        form(data, "Rin", "Tomas", "Tom");
        assertEquals(1, service.insertion(data).depth());
        data.setEnabled(false);
        assertNull(service.insertion(data));
    }

    private static Manuscript book(String json) {
        JsonObject attributes = new JsonObject();
        attributes.add(AddressData.KEY, JsonParser.parseString(json));
        Manuscript manuscript = new Manuscript();
        manuscript.setAttributes(attributes);
        return manuscript;
    }
}
