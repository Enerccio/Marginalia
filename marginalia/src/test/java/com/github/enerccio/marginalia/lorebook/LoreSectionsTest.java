package com.github.enerccio.marginalia.lorebook;

import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.domain.service.CommandService;
import com.github.enerccio.llm.commons.domain.service.command.CommandContext;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.model.LoreSection;
import com.github.enerccio.marginalia.domain.model.impl.*;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.marginalia.domain.service.command.CommandScope;
import com.github.enerccio.marginalia.test.GenerationTestBase;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * The sections of the content of an entry, each with its own content rating: what a model with a limit is sent, what a limited
 * caller of the commands sees and changes, and that the sections travel with exports.
 * <p>
 * The lore: "World" (general) with Anna (sections Unnamed and "Intimate", explicit) and Bed (rated explicit as a whole).
 */
class LoreSectionsTest extends GenerationTestBase {

    @Autowired
    private ContentGate contentGate;

    @Autowired
    private LorebookService lorebookService;

    @Autowired
    private LorebookEntryService lorebookEntryService;

    @Autowired
    private LorebookActivationService activationService;

    @Autowired
    private CommandService commands;

    @Autowired
    private CommandScopes commandScopes;

    private Manuscript manuscript;
    private Lorebook world;
    private LorebookEntry anna, bed;

    @BeforeEach
    void setUp() throws Exception {
        Lorebook lorebook = new Lorebook();
        lorebook.setName("World");
        world = lorebookService.save(lorebook);

        anna = new LorebookEntry();
        anna.setLorebook(world);
        anna.setName("Anna");
        anna.setFiltering("dock");
        anna.setSections(List.of(new LoreSection(LoreSection.UNNAMED, null, "Anna is a ranger."),
                new LoreSection("Intimate", ContentRating.EXPLICIT, "Anna likes it rough.")));
        anna = lorebookEntryService.save(anna);

        bed = new LorebookEntry();
        bed.setLorebook(world);
        bed.setName("Bed");
        bed.setFiltering("dock");
        bed.setRating(ContentRating.EXPLICIT);
        bed.setPayload("What happened in bed.");
        bed = lorebookEntryService.save(bed);

        manuscript = newManuscript();
        manuscript.setLorebook(world);
        manuscript = manuscriptService.save(manuscript);
    }

    private AI limited(ContentRating limit) throws Exception {
        AI stored = aiService.find(ai.getId());
        contentGate.setLimit(stored, limit);
        return aiService.save(stored);
    }

    private CommandScope scope(ContentRating limit) {
        CommandScope fixed = commandScopes.forManuscript(manuscript, limit);
        return new CommandScope() {
            @Override
            public Manuscript getManuscript() throws Exception {
                return fixed.getManuscript();
            }

            @Override
            public Lorebook getLorebook() throws Exception {
                return fixed.getLorebook();
            }

            @Override
            public AgentRun getRun() {
                return null;
            }

            @Override
            public ContentRating getRatingLimit() throws Exception {
                return fixed.getRatingLimit();
            }

            @Override
            public boolean confirm(CommandContext context, String question) {
                return true;
            }

            @Override
            public ChatMessage resolveMessage(String uuid) throws Exception {
                return fixed.resolveMessage(uuid);
            }

            @Override
            public Lorebook resolveLorebook(String uuid) throws Exception {
                return fixed.resolveLorebook(uuid);
            }

            @Override
            public LorebookEntry resolveEntry(String uuid) throws Exception {
                return fixed.resolveEntry(uuid);
            }
        };
    }

    private String run(ContentRating limit, String line) throws Exception {
        return (String) commands.executeLine(line, false, scope(limit)).get(30, TimeUnit.SECONDS);
    }

    private LorebookEntry reload(LorebookEntry entry) throws Exception {
        return lorebookEntryService.find(entry.getId());
    }

    // --- the model

    @Test
    void contentWithoutSectionsIsOneUnnamedSection() throws Exception {
        LorebookEntry plain = new LorebookEntry();
        plain.setLorebook(world);
        plain.setName("Harbor");
        plain.setPayload("A harbor town.");
        plain = reload(lorebookEntryService.save(plain));

        assertThat(plain.getSections()).extracting(LoreSection::getName).containsExactly(LoreSection.UNNAMED);
        assertThat(plain.getText(ContentRating.GENERAL)).isEqualTo("A harbor town.");
        assertThat(reload(anna).getText(null)).isEqualTo("Anna is a ranger.\n\nAnna likes it rough.");
        assertThat(reload(anna).getText(ContentRating.MATURE)).isEqualTo("Anna is a ranger.");
    }

    @Test
    void theCollectedEntriesHoldOnlyWhatTheLimitAllows() throws Exception {
        List<LorebookEntry> general = activationService.orderedEntries(activationService.collectLorebooks(world, ContentRating.GENERAL));
        assertThat(general).extracting(LorebookEntry::getName).containsExactly("Anna");
        assertThat(general.getFirst().getSections()).extracting(LoreSection::getName).containsExactly(LoreSection.UNNAMED);
        // such a view can't be saved: it would delete the sections it does not hold
        assertThatThrownBy(() -> lorebookEntryService.save(general.getFirst())).isInstanceOf(IllegalStateException.class);

        List<LorebookEntry> all = activationService.orderedEntries(activationService.collectLorebooks(world, ContentRating.EXPLICIT));
        assertThat(all).extracting(LorebookEntry::getName).containsExactlyInAnyOrder("Anna", "Bed");
    }

    @Test
    void aModelWithALimitGetsOnlyTheSectionsItMaySee() throws Exception {
        limited(ContentRating.MATURE);
        generate(manuscript, "at the dock");

        assertThat(llm.lastCompletionRequest().getPromptText()).contains("Anna is a ranger.")
                .doesNotContain("Anna likes it rough.", "What happened in bed.");
    }

    @Test
    void aModelWithoutALimitGetsAllTheSectionsInTheirOrder() throws Exception {
        generate(manuscript, "at the dock");

        String prompt = llm.lastCompletionRequest().getPromptText();
        assertThat(prompt).contains("Anna is a ranger.\n\nAnna likes it rough.", "What happened in bed.");
    }

    // --- the commands

    @Test
    void aLimitedCallerReadsOnlyTheSectionsItSees() throws Exception {
        JsonObject entry = JsonParser.parseString(run(ContentRating.GENERAL, "/get-lore-entry " + anna.getUuid())).getAsJsonObject();
        assertThat(entry.getAsJsonObject("payload").get("text").getAsString()).isEqualTo("Anna is a ranger.");
        assertThat(entry.getAsJsonArray("sections")).hasSize(1);
        assertThat(run(ContentRating.GENERAL, "/search-lore rough")).doesNotContain("Anna");
        // an entry rated above the limit is not there for it
        assertThatThrownBy(() -> run(ContentRating.GENERAL, "/get-lore-entry " + bed.getUuid())).hasRootCauseInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void aWriteOfALimitedCallerKeepsTheSectionsItDoesNotSee() throws Exception {
        run(ContentRating.GENERAL, "/update-lore-entry " + anna.getUuid() + " Anna \"Anna is a scout.\"");

        LorebookEntry stored = reload(anna);
        assertThat(stored.getSections()).extracting(LoreSection::getContent).containsExactly("Anna is a scout.", "Anna likes it rough.");
        // it can't delete the entry with them
        assertThatThrownBy(() -> run(ContentRating.GENERAL, "/delete-lore-entry " + anna.getUuid())).hasRootCauseInstanceOf(IllegalArgumentException.class);
        assertThat(reload(anna).isDeleted()).isFalse();
    }

    @Test
    void sectionsAreSetRenamedAndDeletedByName() throws Exception {
        run(ContentRating.MATURE, "/set-lore-section " + anna.getUuid() + " Past \"Anna grew up at the dock.\" MATURE 1");
        LorebookEntry stored = reload(anna);
        assertThat(stored.getSections()).extracting(LoreSection::getName).containsExactly("Past", LoreSection.UNNAMED, "Intimate");
        assertThat(stored.getSections().named("Past").getRating()).isEqualTo(ContentRating.MATURE);

        // a caller can't write above its own limit, nor take the name of a section it does not see
        assertThatThrownBy(() -> run(ContentRating.MATURE, "/set-lore-section " + anna.getUuid() + " More \"x\" EXPLICIT"))
                .hasRootCauseInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> run(ContentRating.MATURE, "/set-lore-section " + anna.getUuid() + " Intimate \"x\""))
                .hasRootCauseInstanceOf(IllegalArgumentException.class);

        run(ContentRating.MATURE, "/rename-lore-section " + anna.getUuid() + " Past Childhood");
        run(ContentRating.MATURE, "/delete-lore-section " + anna.getUuid() + " Unnamed");
        assertThat(reload(anna).getSections()).extracting(LoreSection::getName).containsExactly("Childhood", "Intimate");

        // with several sections the caller sees, the content is changed per section
        run(null, "/set-lore-section " + anna.getUuid() + " Today \"Anna is a scout.\"");
        assertThatThrownBy(() -> run(null, "/update-lore-entry " + anna.getUuid() + " Anna \"x\""))
                .hasRootCauseInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void aMergeKeepsTheSectionsOfTheMergedEntry() throws Exception {
        LorebookEntry other = new LorebookEntry();
        other.setLorebook(world);
        other.setName("Anna (old)");
        other.setSections(List.of(new LoreSection(LoreSection.UNNAMED, null, "Anna was a guard."),
                new LoreSection("Secret", ContentRating.EXPLICIT, "Anna had a lover.")));
        other = lorebookEntryService.save(other);

        run(ContentRating.GENERAL, "/merge-lore-entries " + anna.getUuid() + " " + other.getUuid());

        LorebookEntry merged = reload(anna);
        assertThat(merged.getSections().named(LoreSection.UNNAMED).getContent()).isEqualTo("Anna is a ranger.\n\nAnna was a guard.");
        assertThat(merged.getSections().named("Secret").getRating()).isEqualTo(ContentRating.EXPLICIT);
        assertThat(merged.getSections().named("Intimate")).isNotNull();
    }

    // --- copies

    @Test
    void theSectionsTravelWithAnExportAndAClone() throws Exception {
        String exported = lorebookService.exportLorebook(world);
        assertThat(exported).contains("\"sections\"");
        Lorebook imported = lorebookService.importLorebook(exported, "Imported");
        LorebookEntry importedAnna = lorebookEntryService.getEntriesForLorebook(imported).stream()
                .filter(entry -> entry.getName().equals("Anna")).findFirst().orElseThrow();
        assertThat(importedAnna.getSections()).isEqualTo(reload(anna).getSections());
        LorebookEntry importedBed = lorebookEntryService.getEntriesForLorebook(imported).stream()
                .filter(entry -> entry.getName().equals("Bed")).findFirst().orElseThrow();
        assertThat(importedBed.getRating()).isEqualTo(ContentRating.EXPLICIT);

        Lorebook clone = lorebookService.cloneLorebook(world, "Clone");
        assertThat(lorebookEntryService.getEntriesForLorebook(clone).stream().filter(entry -> entry.getName().equals("Anna"))
                .findFirst().orElseThrow().getSections()).isEqualTo(reload(anna).getSections());
    }
}
