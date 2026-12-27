package com.github.enerccio.marginalia.extensions.storyboard.service;

import com.github.enerccio.marginalia.extensions.storyboard.logic.DialogueText;
import com.github.enerccio.marginalia.extensions.storyboard.model.CastEntry;
import com.github.enerccio.marginalia.extensions.storyboard.model.CastKind;
import com.github.enerccio.marginalia.extensions.storyboard.model.Clip;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StoryboardRequestTest {

    private static CastEntry entry(String name, CastKind kind, String look) {
        CastEntry entry = new CastEntry();
        entry.name = name;
        entry.kind = kind;
        entry.look = look;
        return entry;
    }

    @Test
    void theCastIsListedByKindAndTheNamesStandAlone() {
        assertEquals("CHARACTER\n- Ana: a tall woman\n- Bo: a boy\n\nPLACE\n- Cellar: a stone cellar\n", StoryboardService.castText(List.of(
                entry("Ana", CastKind.CHARACTER, "a tall woman"), entry("Cellar", CastKind.PLACE, "a stone cellar"), entry("Bo", CastKind.CHARACTER, "a boy"))));
        assertEquals("-", StoryboardService.castText(List.of()));
    }

    @Test
    void theFieldsHaveNoBracketsAndThePlaceIsNoCharacter() {
        Clip clip = new Clip();
        new ClipDraft("[Ana] waits", 1, 5, "close-up", "static", "[Ana] waits in the [Cellar]", "dim", List.of("[Ana]", "Cellar"), "Cellar", "", List.of(new ClipDraft.Line("[Ana]", "\"Who is there?\"", "low")), "", false,
                "[Ana] stands", "[Ana] waits.", "").applyTo(clip);
        assertEquals("Ana waits in the Cellar|Ana stands|[Ana] waits.", clip.action + "|" + clip.endState + "|" + clip.prompt);
        assertEquals(List.of("Ana"), clip.characters);
        assertEquals("Ana: Who is there? (low)", DialogueText.write(clip.dialogue));
    }
}
