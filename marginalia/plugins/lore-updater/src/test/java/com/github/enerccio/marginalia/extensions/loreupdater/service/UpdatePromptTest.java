package com.github.enerccio.marginalia.extensions.loreupdater.service;

import com.github.enerccio.marginalia.extensions.loreupdater.model.LoreLayer;
import com.github.enerccio.marginalia.extensions.loreupdater.service.LoreUpdaterService.Proposal;
import com.github.enerccio.marginalia.extensions.loreupdater.service.LoreUpdaterService.Reading;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/** The request of a reading and how the answer becomes proposals. */
class UpdatePromptTest {

    private static Reading reading() {
        List<UpdatePrompt.Entry> entries = UpdatePrompt.number(List.of(
                new UpdatePrompt.Entry(null, "u1", "Aldric", "Aldric is the king."),
                new UpdatePrompt.Entry(null, "u2", "Varn", "Varn is a city.")));
        List<UpdatePrompt.Part> parts = List.of(new UpdatePrompt.Part(4, "p4", "Aldric dies."), new UpdatePrompt.Part(5, "p5", "Mourning."));
        return new Reading(null, "sys", UpdatePrompt.user(entries, parts), entries, parts, "p5", 0);
    }

    @Test
    void theRequestNamesEntriesAndParts() {
        Reading reading = reading();
        assertTrue(reading.user().contains("<entry id=\"e1\" name=\"Aldric\">\nAldric is the king.\n</entry>"));
        assertTrue(reading.user().contains("<entry id=\"e2\" name=\"Varn\">"));
        assertTrue(reading.user().contains("## Part 5\nMourning."));
        assertTrue(UpdatePrompt.system("Keep it.").startsWith("Keep it.\n\n"));
        assertTrue(UpdatePrompt.system("Keep it.").contains("\"updates\""));
    }

    @Test
    void theAnswerBecomesProposals() {
        UpdateAnswer answer = new UpdateAnswer(List.of(
                new UpdateAnswer.Update("e1", 4, "He died", "Aldric was the king; he died."),
                new UpdateAnswer.Update("[e2]", 9, "same", "Varn is a city."),
                new UpdateAnswer.Update("e7", 4, "unknown", "text"),
                new UpdateAnswer.Update("e2", 99, "", "Varn mourns its king.")));
        List<Proposal> proposals = LoreUpdaterService.proposals(reading(), answer, new LoreLayer());

        assertEquals(2, proposals.size());
        assertEquals("u1", proposals.get(0).entryUuid());
        assertEquals("p4", proposals.get(0).partUuid());
        assertEquals("Aldric is the king.", proposals.get(0).before());
        // a part the reading does not have: the last one
        assertEquals("u2", proposals.get(1).entryUuid());
        assertEquals("p5", proposals.get(1).partUuid());
        assertEquals(5, proposals.get(1).partNumber());
    }

    @Test
    void theHeadingOfTheRequestIsNotPartOfTheText() {
        UpdateAnswer answer = new UpdateAnswer(List.of(
                new UpdateAnswer.Update("e1", 4, "He died", "## [e1] King Aldric\n## King Aldric\n- dead"),
                new UpdateAnswer.Update("e2", 5, "", "## [e2] Varn"),
                new UpdateAnswer.Update("e2", 5, "", "<entry id=\"e2\" name=\"Varn\">\nVarn burns.\n</entry>")));
        List<Proposal> proposals = LoreUpdaterService.proposals(reading(), answer, new LoreLayer());
        assertEquals(2, proposals.size());
        assertEquals("Varn burns.", proposals.get(1).after());
        // the entry's own heading stays
        assertEquals("## King Aldric\n- dead", proposals.getFirst().after());
        assertEquals("# Title\ntext", UpdatePrompt.clean("# Title\ntext"));
    }

    @Test
    void noUpdatesNoProposals() {
        assertTrue(LoreUpdaterService.proposals(reading(), new UpdateAnswer(null), new LoreLayer()).isEmpty());
        assertTrue(LoreUpdaterService.proposals(reading(), null, new LoreLayer()).isEmpty());
    }
}
