package com.github.enerccio.marginalia.extensions.temporarynpcs.service;

import com.github.enerccio.marginalia.extensions.temporarynpcs.model.BookNpcs;
import com.github.enerccio.marginalia.extensions.temporarynpcs.model.EffectiveNpc;
import com.github.enerccio.marginalia.extensions.temporarynpcs.model.Insertion;
import com.github.enerccio.marginalia.extensions.temporarynpcs.model.NpcRegistry;
import com.github.enerccio.marginalia.extensions.temporarynpcs.model.Target;
import com.github.enerccio.marginalia.extensions.temporarynpcs.model.TemporaryNpc;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * What the prompt gets of the NPCs, the search of the list and how a level stores its NPCs.
 */
class NpcTextTest {

    private static EffectiveNpc item(String name, String text) {
        return new EffectiveNpc(new TemporaryNpc(name, text), Target.book(), null, false);
    }

    @Test
    void theNpcsAreTheirNamesAndTextsInOrder() {
        String text = NpcText.render(List.of(new TemporaryNpc(" Mara ", " The innkeeper.\nGruff. "), new TemporaryNpc("Tob", ""),
                new TemporaryNpc("", "A nameless guard."), new TemporaryNpc(" ", " ")));
        assertEquals("### Mara\nThe innkeeper.\nGruff.\n\n### Tob\n\nA nameless guard.", text);
        assertEquals("", NpcText.render(List.of()));
    }

    @Test
    void theSearchFindsEveryWordInTheNameOrTheText() {
        List<EffectiveNpc> all = List.of(item("Mara", "The innkeeper of the harbour"), item("Tob", "A smuggler"), item("Harbour master", "Old"));
        assertEquals(all, NpcText.search(all, "  "));
        assertEquals(List.of("Mara", "Harbour master"), NpcText.search(all, "HARBOUR").stream().map(i -> i.npc().getName()).toList());
        assertEquals(List.of("Mara"), NpcText.search(all, "harbour inn").stream().map(i -> i.npc().getName()).toList());
        assertEquals(List.of(), NpcText.search(all, "dragon"));
    }

    @Test
    void aLevelKeepsItsNpcsUnderTheKeyOfThePlugin() {
        TemporaryNpcsService service = new TemporaryNpcsService();
        JsonObject attributes = JsonParser.parseString("{\"other\":1}").getAsJsonObject();
        assertTrue(service.read(attributes, BookNpcs.class).getNpcs().isEmpty());
        assertEquals(Insertion.LORE_BLOCK, service.read(null, BookNpcs.class).getInsertion());

        BookNpcs book = new BookNpcs();
        TemporaryNpc mara = new TemporaryNpc("Mara", "The innkeeper");
        book.getNpcs().add(mara);
        book.getIncluded().add(mara.getId());
        book.setInsertion(Insertion.BEFORE_USER_PROMPT);
        JsonObject written = service.write(attributes, book);
        assertSame(attributes, written);
        assertEquals(1, written.get("other").getAsInt());

        BookNpcs read = service.read(written, BookNpcs.class);
        assertEquals("Mara", read.getNpcs().getFirst().getName());
        assertEquals(mara.getId(), read.getNpcs().getFirst().getId());
        assertTrue(read.getIncluded().contains(mara.getId()));
        assertEquals(Insertion.BEFORE_USER_PROMPT, read.getInsertion());
        // the user settings and the folders read the same key as a plain list
        assertEquals("Mara", service.read(written, NpcRegistry.class).getNpcs().getFirst().getName());
    }
}
