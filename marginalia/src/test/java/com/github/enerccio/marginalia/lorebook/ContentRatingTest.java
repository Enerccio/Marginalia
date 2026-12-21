package com.github.enerccio.marginalia.lorebook;

import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.domain.service.command.CommandContext;
import com.github.enerccio.llm.commons.domain.service.CommandService;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.model.impl.*;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.marginalia.domain.service.command.CommandScope;
import com.github.enerccio.marginalia.test.GenerationTestBase;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Content ratings of lorebooks and the limits of models ({@link ContentGate}): what a model with a limit is sent, in the
 * generation and through the commands.
 * <p>
 * The lore: "World" (general) with Anna; its subbooks "Romance" (mature, with Kiss and the subbook "Scenes" (unrated) with Night)
 * and "Smut" (explicit, with Bed); "Shared" (general, with Harbor) is a subbook of both World and Romance.
 */
class ContentRatingTest extends GenerationTestBase {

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

    @Autowired
    private LorebookReplaceService replaceService;

    private Manuscript manuscript;
    private Lorebook world, romance, scenes, smut, shared;
    private LorebookEntry anna, kiss, night, bed, harbor;

    @BeforeEach
    void setUp() throws Exception {
        scenes = lorebookService.save(lorebook("Scenes", null));
        shared = lorebookService.save(lorebook("Shared", null));
        romance = lorebookService.save(lorebook("Romance", ContentRating.MATURE, scenes, shared));
        smut = lorebookService.save(lorebook("Smut", ContentRating.EXPLICIT));
        world = lorebookService.save(lorebook("World", null, romance, smut, shared));
        anna = entry(world, "Anna", "Anna is a ranger.");
        kiss = entry(romance, "Kiss", "They kiss at the dock.");
        night = entry(scenes, "Night", "The night they spent.");
        bed = entry(smut, "Bed", "What happened in bed.");
        harbor = entry(shared, "Harbor", "A harbor town.");

        manuscript = newManuscript();
        manuscript.setLorebook(world);
        manuscript = manuscriptService.save(manuscript);
    }

    private Lorebook lorebook(String name, ContentRating rating, Lorebook... subbooks) {
        Lorebook lorebook = new Lorebook();
        lorebook.setName(name);
        lorebook.setRating(rating);
        lorebook.setSubbooks(new ArrayList<>(List.of(subbooks)));
        return lorebook;
    }

    private LorebookEntry entry(Lorebook book, String name, String payload) throws Exception {
        LorebookEntry entry = new LorebookEntry();
        entry.setLorebook(book);
        entry.setName(name);
        entry.setPayload(payload);
        entry.setFiltering("dock");
        return lorebookEntryService.save(entry);
    }

    private List<String> names(List<Lorebook> books) {
        return books.stream().map(Lorebook::getName).toList();
    }

    private AI limited(ContentRating limit) throws Exception {
        AI stored = aiService.find(ai.getId());
        contentGate.setLimit(stored, limit);
        return aiService.save(stored);
    }

    /** A scope of the book whose results go to a model with the limit, that says yes to every question. */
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

    // --- the gate

    @Test
    void aLorebookAboveTheLimitIsHiddenWithEverythingUnderIt() throws Exception {
        List<String> all = names(contentGate.visible(world, null));
        assertThat(all.getFirst()).isEqualTo("World");
        assertThat(all).containsExactlyInAnyOrder("World", "Romance", "Smut", "Shared", "Scenes");
        // Shared is also a subbook of World, but it is under Romance, which a general model does not see
        assertThat(names(contentGate.visible(world, ContentRating.GENERAL))).containsExactly("World");
        assertThat(names(contentGate.visible(world, ContentRating.MATURE))).containsExactlyInAnyOrder("World", "Romance", "Shared", "Scenes");
        assertThat(names(contentGate.visible(world, ContentRating.EXPLICIT))).containsExactlyInAnyOrder("World", "Romance", "Smut", "Shared", "Scenes");
        assertThat(contentGate.visible(smut, ContentRating.MATURE)).isEmpty();
    }

    @Test
    void theRatingInTheTreeIsTheHighestOfItsOwnAndOfTheLorebooksAboveIt() throws Exception {
        assertThat(contentGate.effective(world, world)).isEqualTo(ContentRating.GENERAL);
        assertThat(contentGate.effective(world, romance)).isEqualTo(ContentRating.MATURE);
        assertThat(contentGate.effective(world, scenes)).isEqualTo(ContentRating.MATURE);
        assertThat(contentGate.effective(world, shared)).isEqualTo(ContentRating.MATURE);
        assertThat(contentGate.effective(world, smut)).isEqualTo(ContentRating.EXPLICIT);
    }

    @Test
    void theLimitIsKeptInTheAIAndTheStrictestOfSeveralWins() throws Exception {
        assertThat(contentGate.limitOf(aiService.find(ai.getId()))).isNull();
        AI mature = limited(ContentRating.MATURE);
        assertThat(contentGate.limitOf(aiService.find(mature.getId()))).isEqualTo(ContentRating.MATURE);
        AI other = createAI();
        assertThat(contentGate.strictest(List.of(mature, other))).isEqualTo(ContentRating.MATURE);
        contentGate.setLimit(other, ContentRating.GENERAL);
        assertThat(contentGate.strictest(List.of(mature, other))).isEqualTo(ContentRating.GENERAL);
        contentGate.setLimit(other, null);
        assertThat(contentGate.limitOf(other)).isNull();
    }

    // --- what goes to a model

    @Test
    void theCollectedLorebooksAreTheOnesTheModelSees() throws Exception {
        assertThat(names(activationService.collectLorebooks(world))).containsExactlyInAnyOrder("World", "Romance", "Smut", "Shared", "Scenes");
        assertThat(names(activationService.collectLorebooks(world, limited(ContentRating.MATURE))))
                .containsExactlyInAnyOrder("World", "Romance", "Shared", "Scenes");
        // the walk plugins use: the same lorebooks, the root first
        assertThat(names(contentGate.visibleTo(world, limited(ContentRating.GENERAL)))).containsExactly("World");
        assertThat(names(contentGate.visibleTo(world, aiService.find(ai.getId())))).first().isEqualTo("World");
        assertThat(contentGate.visibleTo(world, null)).hasSize(5);
    }

    @Test
    void theGenerationOfAModelWithALimitGetsOnlyTheLoreItMaySee() throws Exception {
        limited(ContentRating.GENERAL);
        generate(manuscript, "at the dock");

        assertThat(llm.lastCompletionRequest().getPromptText()).contains("Anna is a ranger.")
                .doesNotContain("They kiss at the dock.", "The night they spent.", "What happened in bed.", "A harbor town.");
    }

    @Test
    void theGenerationOfAModelWithoutALimitGetsAllTheLore() throws Exception {
        generate(manuscript, "at the dock");

        assertThat(llm.lastCompletionRequest().getPromptText()).contains("Anna is a ranger.", "They kiss at the dock.",
                "The night they spent.", "What happened in bed.", "A harbor town.");
    }

    // --- the commands

    @Test
    void theCommandsOfALimitedCallerDoNotSeeTheHiddenLorebooks() throws Exception {
        String listed = run(ContentRating.MATURE, "/list-lorebooks");
        assertThat(listed).contains("World", "Romance", "Shared", "Scenes").doesNotContain("Smut");

        assertThatThrownBy(() -> run(ContentRating.MATURE, "/get-lore-entry " + bed.getUuid()))
                .isInstanceOf(ExecutionException.class);
        assertThat(run(ContentRating.MATURE, "/search-lore bed")).doesNotContain("What happened in bed.");
        // the user at the command bar has no limit
        assertThat(run(null, "/list-lorebooks")).contains("Smut");
    }

    @Test
    void searchAndReplaceOfALimitedCallerFindsOnlyTheLoreItSees() throws Exception {
        LorebookReplaceService.Options options = new LorebookReplaceService.Options("[.]", "!", true, false);
        java.util.Set<Long> general = new java.util.HashSet<>();
        contentGate.visible(world, ContentRating.GENERAL).forEach(book -> general.add(book.getId()));

        assertThat(replaceService.plan(world, options, general, null, com.github.enerccio.marginalia.domain.service.search.replace.TaskProgress.NONE).items())
                .extracting(LorebookReplaceService.Item::name).containsExactly("Anna");
        // the root of an explicit book is not searched for a general model at all
        java.util.Set<Long> ofSmut = new java.util.HashSet<>();
        contentGate.visible(smut, ContentRating.GENERAL).forEach(book -> ofSmut.add(book.getId()));
        assertThat(replaceService.plan(smut, options, ofSmut, null, com.github.enerccio.marginalia.domain.service.search.replace.TaskProgress.NONE).items()).isEmpty();
        assertThat(replaceService.plan(smut, options, null, null, com.github.enerccio.marginalia.domain.service.search.replace.TaskProgress.NONE).items())
                .extracting(LorebookReplaceService.Item::name).containsExactly("Bed");
    }

    @Test
    void loreDoesNotMoveIntoALorebookRatedLower() throws Exception {
        assertThatThrownBy(() -> run(null, "/move-lore-entry " + kiss.getUuid() + " " + world.getUuid()))
                .hasRootCauseInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> run(null, "/copy-lore-entry " + bed.getUuid() + " " + romance.getUuid()))
                .hasRootCauseInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> run(null, "/merge-lorebooks " + world.getUuid() + " " + smut.getUuid()))
                .hasRootCauseInstanceOf(IllegalArgumentException.class);
        assertThat(lorebookEntryService.find(kiss.getId()).getLorebook().getId()).isEqualTo(romance.getId());

        // the other way is fine
        run(null, "/move-lore-entry " + anna.getUuid() + " " + romance.getUuid());
        assertThat(lorebookEntryService.find(anna.getId()).getLorebook().getId()).isEqualTo(romance.getId());
    }

    @Test
    void aCopiedLorebookKeepsTheRatingItHadInTheTree() throws Exception {
        String copied = run(null, "/copy-lorebook " + scenes.getUuid() + " \"Scenes 2\" " + world.getUuid());

        Lorebook copy = lorebookService.find(lorebookService.find(JsonParser.parseString(copied).getAsJsonObject().get("handle").getAsString()));
        // Scenes has no rating of its own, it is mature because it is under Romance; the copy is under World
        assertThat(copy.getRating()).isEqualTo(ContentRating.MATURE);
    }

    @Test
    void aLorebookWithHiddenSubbooksIsNotDeletedByALimitedCaller() throws Exception {
        Lorebook holder = lorebookService.createSubbook(world, "Holder");
        lorebookService.addSubbook(holder, smut);

        assertThatThrownBy(() -> run(ContentRating.MATURE, "/delete-lorebook " + holder.getUuid()))
                .hasRootCauseInstanceOf(IllegalArgumentException.class);
        assertThat(lorebookService.find(holder.getId()).isDeleted()).isFalse();
    }

    // --- copies

    @Test
    void theRatingTravelsWithACloneAndAnExport() throws Exception {
        assertThat(lorebookService.cloneLorebook(romance, "Romance 2").getRating()).isEqualTo(ContentRating.MATURE);

        Lorebook imported = lorebookService.importLorebook(lorebookService.exportLorebook(world), "Imported");
        Lorebook importedRomance = lorebookService.getSubbooks(imported).stream()
                .filter(book -> book.getName().equals("Romance")).findFirst().orElseThrow();
        assertThat(importedRomance.getRating()).isEqualTo(ContentRating.MATURE);
        assertThat(imported.getRating()).isNull();
    }
}
