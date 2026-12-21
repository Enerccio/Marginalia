package com.github.enerccio.marginalia.command;

import com.github.enerccio.marginalia.bound.AgenticSessionPoint;
import com.github.enerccio.marginalia.domain.collections.ActivationContext;
import com.github.enerccio.marginalia.domain.collections.FilteringMode;
import com.github.enerccio.marginalia.domain.collections.InsertionMode;
import com.github.enerccio.marginalia.domain.model.impl.*;
import com.github.enerccio.llm.commons.domain.model.impl.*;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.command.CommandContext;
import com.github.enerccio.marginalia.domain.service.command.CommandScope;
import com.github.enerccio.marginalia.test.AgenticRequestAttributes;
import com.github.enerccio.marginalia.test.GenerationTestBase;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.AfterEach;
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
 * The commands that copy and merge entries and lorebooks ({@code LoreCopyMergeCommands}), run in the session of an agent.
 * <p>
 * The lore: lorebook "World" with the entries Anna and John, and the subbook "Places" with Harbor. "Unused" is a lorebook the
 * book does not use.
 */
class LoreCopyMergeCommandsTest extends GenerationTestBase {

    @Autowired
    private TagService tagService;

    @Autowired
    private CommandService commands;

    @Autowired
    private CommandScopes commandScopes;

    @Autowired
    private LorebookService lorebookService;

    @Autowired
    private LorebookEntryService lorebookEntryService;

    @Autowired
    private TagRelationService tagRelationService;

    private AgenticRequestAttributes session;
    private Manuscript manuscript;
    private Lorebook world, places, unused;
    private LorebookEntry anna, john, harbor;
    private boolean answer = true;

    @BeforeEach
    void setUp() throws Exception {
        places = lorebookService.save(lorebook("Places"));
        world = lorebookService.save(lorebook("World"));
        world = lorebookService.find(world.getId());
        world.setSubbooks(new ArrayList<>(List.of(places)));
        world = lorebookService.save(world);
        unused = lorebookService.save(lorebook("Unused"));
        anna = entry(world, "Anna", 10, "Anna is a ranger.");
        john = entry(world, "John", 20, "John is her brother.");
        harbor = entry(places, "Harbor", 10, "A harbor town.");

        manuscript = newManuscript();
        manuscript.setLorebook(world);
        manuscript = manuscriptService.save(manuscript);
        session = AgenticRequestAttributes.install(new AgenticSessionPoint(manuscript));
    }

    @AfterEach
    void tearDown() {
        session.close();
    }

    private Lorebook lorebook(String name) {
        Lorebook lorebook = new Lorebook();
        lorebook.setName(name);
        lorebook.setSubbooks(new ArrayList<>());
        return lorebook;
    }

    private LorebookEntry entry(Lorebook book, String name, int order, String payload) throws Exception {
        LorebookEntry entry = new LorebookEntry();
        entry.setLorebook(book);
        entry.setName(name);
        entry.setOrder(order);
        entry.setPayload(payload);
        return lorebookEntryService.save(entry);
    }

    private CommandScope scope() {
        CommandScope session = commandScopes.session();
        return new CommandScope() {
            @Override
            public Manuscript getManuscript() throws Exception {
                return session.getManuscript();
            }

            @Override
            public Lorebook getLorebook() throws Exception {
                return session.getLorebook();
            }

            @Override
            public AgentRun getRun() {
                return session.getRun();
            }

            @Override
            public boolean confirm(CommandContext context, String question) {
                return answer;
            }

            @Override
            public ChatMessage resolveMessage(String uuid) throws Exception {
                return session.resolveMessage(uuid);
            }

            @Override
            public Lorebook resolveLorebook(String uuid) throws Exception {
                return session.resolveLorebook(uuid);
            }

            @Override
            public LorebookEntry resolveEntry(String uuid) throws Exception {
                return session.resolveEntry(uuid);
            }
        };
    }

    private JsonObject run(String line) throws Exception {
        Object result = commands.executeLine(line, false, scope()).get(30, TimeUnit.SECONDS);
        return JsonParser.parseString((String) result).getAsJsonObject();
    }

    private LorebookEntry reload(LorebookEntry entry) throws Exception {
        return lorebookEntryService.find(entry.getId());
    }

    private List<String> tags(LorebookEntry entry, boolean negative) throws Exception {
        return tagRelationService.getTagsForObject(entry, negative).stream().map(Tag::getValue).toList();
    }

    private Lorebook reload(Lorebook lorebook) throws Exception {
        return lorebookService.find(lorebook.getId());
    }

    private List<String> names(Lorebook lorebook) throws Exception {
        return lorebookEntryService.getEntriesForLorebook(lorebook).stream().map(LorebookEntry::getName).toList();
    }

    @Test
    void anEntryIsCopiedWithItsFieldsTagsAndAttributes() throws Exception {
        anna.setFiltering("Anna, ranger");
        anna.setComment("main");
        anna.getAttributes().addProperty("plugin", "data");
        anna = lorebookEntryService.save(anna);
        tagRelationService.createRelation(tagService.getOrCreateForUser("hero"), anna, false);
        tagRelationService.createRelation(tagService.getOrCreateForUser("villain"), anna, true);

        JsonObject copied = run("/copy-lore-entry " + anna.getUuid() + " " + places.getUuid() + " \"Anna (old)\"");

        LorebookEntry copy = lorebookEntryService.find(lorebookEntryService.find(copied.get("handle").getAsString()));
        assertThat(copy.getId()).isNotEqualTo(anna.getId());
        assertThat(copy.getLorebook().getId()).isEqualTo(places.getId());
        assertThat(copy.getName()).isEqualTo("Anna (old)");
        assertThat(copy.getText(null)).isEqualTo("Anna is a ranger.");
        assertThat(copy.getFiltering()).isEqualTo("Anna, ranger");
        assertThat(copy.getComment()).isEqualTo("main");
        assertThat(copy.getOrder()).isEqualTo(10);
        assertThat(copy.getAttributes().get("plugin").getAsString()).isEqualTo("data");
        assertThat(tags(copy, false)).containsExactly("hero");
        assertThat(tags(copy, true)).containsExactly("villain");
        // the original is untouched
        assertThat(reload(anna).getLorebook().getId()).isEqualTo(world.getId());
    }

    @Test
    void anEntryIsCopiedIntoItsOwnLorebookUnderTheSameNameByDefault() throws Exception {
        run("/copy-lore-entry " + john.getUuid());

        assertThat(names(world)).containsExactlyInAnyOrder("Anna", "John", "John");
    }

    @Test
    void twoEntriesAreMergedIntoOne() throws Exception {
        anna.setFiltering("Anna, ranger");
        anna = lorebookEntryService.save(anna);
        john.setFiltering("anna, John");
        john = lorebookEntryService.save(john);
        tagRelationService.createRelation(tagService.getOrCreateForUser("family"), john, false);

        JsonObject merged = run("/merge-lore-entries " + anna.getUuid() + " " + john.getUuid());

        LorebookEntry result = reload(anna);
        assertThat(result.getText(null)).isEqualTo("Anna is a ranger.\n\nJohn is her brother.");
        assertThat(result.getFiltering()).isEqualTo("Anna, ranger, John");
        assertThat(tags(result, false)).containsExactly("family");
        assertThat(reload(john).isDeleted()).isTrue();
        assertThat(names(world)).containsExactly("Anna");
        assertThat(merged.get("deletedName").getAsString()).isEqualTo("John");
    }

    @Test
    void aMergeTakesTheGivenTextAndRefusesAnEntryIntoItself() throws Exception {
        run("/merge-lore-entries " + anna.getUuid() + " " + harbor.getUuid() + " \"One text.\"");

        assertThat(reload(anna).getText(null)).isEqualTo("One text.");
        assertThat(reload(harbor).isDeleted()).isTrue();
        assertThatThrownBy(() -> run("/merge-lore-entries " + anna.getUuid() + " " + anna.getUuid()))
                .hasStackTraceContaining("merged into itself");
    }

    @Test
    void aMergeTheUserRefusesChangesNothing() throws Exception {
        answer = false;

        commands.executeLine("/merge-lore-entries " + anna.getUuid() + " " + john.getUuid(), false, scope()).get(30, TimeUnit.SECONDS);

        assertThat(reload(john).isDeleted()).isFalse();
        assertThat(reload(anna).getText(null)).isEqualTo("Anna is a ranger.");
    }

    @Test
    void aLorebookIsCopiedWithItsEntriesAndKeepsItsSubbooks() throws Exception {
        JsonObject copied = run("/copy-lorebook " + world.getUuid() + " \"World II\"");

        Lorebook copy = lorebookService.find(lorebookService.find(copied.get("handle").getAsString()));
        assertThat(copy.getName()).isEqualTo("World II");
        assertThat(names(copy)).containsExactlyInAnyOrder("Anna", "John");
        // the subbooks are shared, not copied
        assertThat(lorebookService.getSubbooks(copy)).extracting(Lorebook::getId).containsExactly(places.getId());
        // the copy is a subbook of the root, so it is in the lore of the book
        assertThat(lorebookService.getSubbooks(reload(world))).extracting(Lorebook::getId).contains(copy.getId());
        assertThat(copied.get("entries").getAsInt()).isEqualTo(2);
        assertThat(names(world)).containsExactlyInAnyOrder("Anna", "John");
    }

    @Test
    void aLorebookIsMergedIntoAnother() throws Exception {
        Lorebook towns = lorebookService.createSubbook(world, "Towns");
        entry(towns, "Mill", 10, "A mill.");
        Lorebook inner = lorebookService.createSubbook(towns, "Inner");

        JsonObject merged = run("/merge-lorebooks " + places.getUuid() + " " + towns.getUuid());

        assertThat(names(places)).containsExactlyInAnyOrder("Harbor", "Mill");
        assertThat(lorebookService.getSubbooks(reload(places))).extracting(Lorebook::getId).containsExactly(inner.getId());
        assertThat(lorebookService.getSubbooks(reload(world))).extracting(Lorebook::getId).containsExactly(places.getId());
        assertThat(reload(towns).isDeleted()).isTrue();
        assertThat(merged.get("entriesMoved").getAsInt()).isEqualTo(1);
    }

    @Test
    void theRootLorebookCannotBeMergedAway() {
        assertThatThrownBy(() -> run("/merge-lorebooks " + places.getUuid() + " " + world.getUuid()))
                .hasStackTraceContaining("root lorebook");
    }
}
