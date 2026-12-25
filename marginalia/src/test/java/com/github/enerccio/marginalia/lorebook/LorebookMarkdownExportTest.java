package com.github.enerccio.marginalia.lorebook;

import com.github.enerccio.llm.commons.bound.SessionPoint;
import com.github.enerccio.llm.commons.domain.service.TagRelationService;
import com.github.enerccio.llm.commons.domain.service.TagService;
import com.github.enerccio.llm.commons.loc.Language;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.collections.FilteringMode;
import com.github.enerccio.marginalia.domain.model.LoreSection;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.marginalia.domain.service.LoreImages;
import com.github.enerccio.marginalia.domain.service.LorebookEntryService;
import com.github.enerccio.marginalia.domain.service.LorebookService;
import com.github.enerccio.marginalia.test.MarginaliaTestBase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * The export of a lorebook as Markdown: the outline of the file, what a content rating limit leaves out of it, and texts that are
 * Markdown themselves.
 */
class LorebookMarkdownExportTest extends MarginaliaTestBase {

    @Autowired
    private LorebookService lorebookService;

    @Autowired
    private LorebookEntryService lorebookEntryService;

    @Autowired
    private TagService tagService;

    @Autowired
    private TagRelationService tagRelationService;

    @Autowired
    private SessionPoint sessionPoint;

    @BeforeEach
    void setUp() throws Exception {
        login();
    }

    private Lorebook lorebook(String name, ContentRating rating, Lorebook... subbooks) throws Exception {
        Lorebook lorebook = new Lorebook();
        lorebook.setName(name);
        lorebook.setRating(rating);
        lorebook.setSubbooks(new ArrayList<>(List.of(subbooks)));
        return lorebookService.save(lorebook);
    }

    private LorebookEntry entry(Lorebook lorebook, String name, int order, Consumer<LorebookEntry> setup) throws Exception {
        LorebookEntry entry = new LorebookEntry();
        entry.setLorebook(lorebook);
        entry.setName(name);
        entry.setOrder(order);
        setup.accept(entry);
        return lorebookEntryService.save(entry);
    }

    private LorebookEntry entry(Lorebook lorebook, String name, String text) throws Exception {
        return entry(lorebook, name, 1, e -> e.setPayload(text));
    }

    private String content(String text) throws Exception {
        Lorebook book = lorebook("Book", null);
        entry(book, "First", text);
        entry(book, "Second", 2, e -> e.setPayload("The end."));
        String exported = lorebookService.exportToMarkdown(book, null, true);
        String start = "# Book\n\n## First\n\n";
        String end = "\n\n## Second\n\nThe end.\n";
        assertThat(exported).startsWith(start).endsWith(end);
        return exported.substring(start.length(), exported.length() - end.length());
    }

    @Test
    void everythingIsExportedWithoutALimit() throws Exception {
        Lorebook magic = lorebook("Magic", ContentRating.EXPLICIT);
        magic.setEnabled(false);
        magic = lorebookService.save(magic);
        entry(magic, "Spells", 1, e -> {
            e.setPayload("Fire.");
            e.setEnabled(false);
            e.setFiltering("a`b|c*");
            e.setFilteringMode(FilteringMode.REGEX);
        });
        Lorebook world = lorebook("World", null, magic);
        world.setDescription("What there is.");
        world = lorebookService.save(world);
        tagRelationService.createRelation(tagService.getOrCreateForUser("fantasy"), world);
        LorebookEntry anna = entry(world, "Anna", 1, e -> {
            e.setSections(List.of(new LoreSection(LoreSection.UNNAMED, null, "Anna is a ranger."),
                    new LoreSection("Past", null, "Born in the hills."),
                    new LoreSection("Love", ContentRating.EXPLICIT, "She loves Tom.")));
            e.setRating(ContentRating.MATURE);
            e.setFiltering("Anna, ranger");
            e.setFilteringMode(FilteringMode.KEYWORDS_OR);
            e.setComment("Check her age.\n\n# Later");
        });
        tagRelationService.createRelation(tagService.getOrCreateForUser("hero"), anna);
        tagRelationService.createRelation(tagService.getOrCreateForUser("villain"), anna, true);
        entry(world, "Empty", 2, e -> { });
        lorebookEntryService.delete(entry(world, "Deleted", "Gone."), false);

        assertThat(lorebookService.exportToMarkdown(world, null, true)).isEqualTo("""
                # World

                **Tags:** fantasy \s
                **Sub Lorebooks:** Magic

                What there is.

                ## Anna

                **Content rating:** Mature \s
                **Filtering Text/Pattern** (Keywords (any)): Anna, ranger \s
                **Tags:** hero \s
                **Negative Tags (Exclusion):** villain

                > **Note:** Check her age.
                >
                > # Later

                Anna is a ranger.

                ### Past

                Born in the hills.

                ### Love

                **Content rating:** Explicit

                She loves Tom.

                ## Empty

                # Magic

                *Disabled* \s
                **Content rating:** Explicit

                ## Spells

                *Disabled* \s
                **Filtering Text/Pattern** (Regex): `` a`b|c* ``

                Fire.
                """);
    }

    @Test
    void aLimitHidesLorebooksWithEverythingUnderThem() throws Exception {
        Lorebook scenes = lorebook("Scenes", null);
        entry(scenes, "Night", "The night they spent.");
        Lorebook shared = lorebook("Shared", null);
        entry(shared, "Harbor", "A harbor town.");
        Lorebook romance = lorebook("Romance", ContentRating.MATURE, scenes);
        entry(romance, "Kiss", "They kiss at the dock.");
        Lorebook world = lorebook("World", null, romance, shared);

        assertThat(lorebookService.exportToMarkdown(world, ContentRating.GENERAL, true)).isEqualTo("""
                # World

                **Sub Lorebooks:** Shared

                # Shared

                ## Harbor

                A harbor town.
                """);
        assertThat(lorebookService.exportToMarkdown(world, ContentRating.MATURE, true))
                .contains("# Romance", "# Shared", "# Scenes", "They kiss", "The night they spent.", "A harbor town.");
        // nothing of a lorebook that is above the limit itself
        assertThatThrownBy(() -> lorebookService.exportToMarkdown(romance, ContentRating.GENERAL, true))
                .isInstanceOf(IllegalArgumentException.class).hasMessageNotContaining("Romance");
    }

    @Test
    void aLimitHidesEntriesAndSections() throws Exception {
        Lorebook world = lorebook("World", null);
        entry(world, "Bed", 1, e -> {
            e.setPayload("What happened.");
            e.setRating(ContentRating.EXPLICIT);
        });
        // the entry is general, all it has to say is not
        entry(world, "Whip", 2, e -> e.setSections(List.of(new LoreSection("Use", ContentRating.EXPLICIT, "Ouch."))));
        // what is left is only an image, or nothing
        entry(world, "Picture", 3, e -> e.setSections(List.of(new LoreSection(LoreSection.UNNAMED, null, LoreImages.markup("Nude", UUID.randomUUID().toString())),
                new LoreSection("Scene", ContentRating.MATURE, "Skin."))));
        LorebookEntry anna = entry(world, "Anna", 4, e -> {
            e.setSections(List.of(new LoreSection(LoreSection.UNNAMED, null, "Anna is a ranger."),
                    new LoreSection("Intimate", ContentRating.EXPLICIT, "Anna likes it rough.")));
            e.setFiltering("Anna, bondage");
            e.setComment("The rough part is new.");
        });
        tagRelationService.createRelation(tagService.getOrCreateForUser("kinky"), anna);
        tagRelationService.createRelation(tagService.getOrCreateForUser("prude"), anna, true);
        entry(world, "Tom", 5, e -> {
            e.setPayload("Tom is a smith.");
            e.setFiltering("Tom");
            e.setComment("Older than Anna.");
        });

        assertThat(lorebookService.exportToMarkdown(world, ContentRating.GENERAL, true)).isEqualTo("""
                # World

                ## Anna

                Anna is a ranger.

                ## Tom

                **Filtering Text/Pattern** (Text): Tom

                > **Note:** Older than Anna.

                Tom is a smith.
                """);
        assertThat(lorebookService.exportToMarkdown(world, ContentRating.EXPLICIT, true))
                .contains("## Bed", "## Whip", "### Intimate", "bondage", "kinky", "The rough part is new.");
    }

    @Test
    void subLorebooksAreAnOption() throws Exception {
        Lorebook deep = lorebook("Deep", null);
        entry(deep, "Pit", "Dark.");
        Lorebook magic = lorebook("Magic", null, deep);
        Lorebook world = lorebook("World", null, magic, deep);
        entry(world, "Anna", "A ranger.");
        // a cycle
        Lorebook loaded = lorebookService.find(deep.getId());
        loaded.setSubbooks(new ArrayList<>(List.of(world)));
        lorebookService.save(loaded);

        assertThat(lorebookService.exportToMarkdown(world, null, false)).isEqualTo("# World\n\n## Anna\n\nA ranger.\n");
        assertThat(lorebookService.exportToMarkdown(world, null, true).lines().filter(line -> line.startsWith("# ")))
                .startsWith("# World").containsExactlyInAnyOrder("# World", "# Magic", "# Deep");
    }

    @Test
    void headingsOfTheContentGoUnderTheHeadingOfTheEntry() throws Exception {
        assertThat(content("# Look\n\nTall.\n\n## Hair ##\nRed.")).isEqualTo("### Look\n\nTall.\n\n#### Hair ##\nRed.");
        assertThat(content("Look\n====\n\nTall.\n\nHair\nand eyes\n---\nRed.")).isEqualTo("### Look\n\nTall.\n\n#### Hair and eyes\nRed.");
        assertThat(content("# One\n###### Six")).isEqualTo("### One\n###### Six");
        assertThat(content("#### Deep")).isEqualTo("#### Deep");
        // no headings
        assertThat(content("```\n# a comment\n```\n#hashtag\n\n---\n\n    # indented")).isEqualTo("```\n# a comment\n```\n#hashtag\n\n---\n\n    # indented");
    }

    @Test
    void headingsOfASectionGoUnderTheSection() throws Exception {
        Lorebook world = lorebook("World", null);
        entry(world, "Anna", 1, e -> e.setSections(List.of(new LoreSection("Look", null, "# Hair\r\n\r\nRed."))));

        assertThat(lorebookService.exportToMarkdown(world, null, true)).isEqualTo("# World\n\n## Anna\n\n### Look\n\n#### Hair\n\nRed.\n");
    }

    @Test
    void theContentStaysAsItIsWritten() throws Exception {
        String text = "{{user}} meets *Žofie* & <b>Tom</b>\\n [link](x) 日本語 🐉\nSecond line.  \n- a\n- b";
        assertThat(content(text)).isEqualTo(text);
        assertThat(content("\n\n    code first\n\n")).isEqualTo("    code first");
        assertThat(content("Before\n\n![Anna](resource:" + UUID.randomUUID() + ")\n\nAfter")).isEqualTo("Before\n\nAfter");
    }

    @Test
    void anOpenCodeBlockDoesNotSwallowTheNextEntry() throws Exception {
        assertThat(content("Look:\n\n~~~~\nopen")).isEqualTo("Look:\n\n~~~~\nopen\n~~~~");
        assertThat(content("```\n# x\n```")).isEqualTo("```\n# x\n```");
    }

    @Test
    void namesHaveNoMarkdown() throws Exception {
        Lorebook world = lorebook("*World*\nof [A_B]", null);
        entry(world, "# 1 <Elder> `x` C# #", "Text.");
        entry(world, " ", 2, e -> e.setPayload("No name."));

        assertThat(lorebookService.exportToMarkdown(world, null, true)).isEqualTo("""
                # \\*World\\* of \\[A\\_B\\]

                ## \\# 1 \\<Elder\\> \\`x\\` C# \\#

                Text.

                ## Entry

                No name.
                """);
    }

    @Test
    void theLabelsAreInTheLanguageOfTheUser() throws Exception {
        Lorebook world = lorebook("Welt", null);
        entry(world, "Anna", 1, e -> {
            e.setPayload("Text.");
            e.setEnabled(false);
        });
        sessionPoint.setLanguage(Language.of("de"));

        assertThat(lorebookService.exportToMarkdown(world, null, true)).contains("*Deaktiviert*");
    }

    @Test
    void onlyTheOwnerExports() throws Exception {
        Lorebook world = lorebook("World", null);
        Lorebook deleted = lorebook("Deleted", null);
        lorebookService.delete(deleted, false);
        assertThatThrownBy(() -> lorebookService.exportToMarkdown(deleted, null, true)).isInstanceOf(IllegalArgumentException.class);

        login();
        assertThatThrownBy(() -> lorebookService.exportToMarkdown(world, null, true)).isInstanceOf(IllegalArgumentException.class);
    }
}
