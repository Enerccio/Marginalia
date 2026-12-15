package com.github.enerccio.marginalia.crud;

import com.github.enerccio.marginalia.domain.model.impl.Page;
import com.github.enerccio.marginalia.domain.service.PageService;
import com.github.enerccio.marginalia.domain.service.pages.PageLinks;
import com.github.enerccio.marginalia.test.MarginaliaTestBase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * The pages of the notes: titles unique in a namespace, the root page, links across namespaces, a rename that follows the
 * links, the full-text search, the backlinks, deleting and copying a namespace.
 */
class PageServiceTest extends MarginaliaTestBase {

    private static final String BOOK = UUID.randomUUID().toString();

    @Autowired
    private PageService pageService;

    @BeforeEach
    void loginUser() throws Exception {
        login();
    }

    @Test
    void titlesAreUniqueInANamespaceIgnoringTheCase() throws Exception {
        pageService.create(null, "Magic system", "Runes and blood.", List.of("world"), true);

        assertThatThrownBy(() -> pageService.create(null, " magic SYSTEM ", "", null, true))
                .isInstanceOf(IllegalStateException.class);
        // another namespace may have the same title
        Page inBook = pageService.create(BOOK, "Magic system", "Only in the book.", null, true);
        assertThat(inBook.getObjectUuid()).isEqualTo(BOOK);

        assertThat(pageService.byTitle(null, "MAGIC system").getContent()).isEqualTo("Runes and blood.");
        assertThat(pageService.byTitle(BOOK, "magic system").getContent()).isEqualTo("Only in the book.");
        assertThatThrownBy(() -> pageService.create(null, "A [[bad]] title", "", null, true))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> pageService.create(null, "  ", "", null, true))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void theRootIsCreatedOnceAndCantBeDeleted() throws Exception {
        Page root = pageService.root(null, "Main page");
        assertThat(root.isRoot()).isTrue();
        assertThat(pageService.root(null, "Other title").getUuid()).isEqualTo(root.getUuid());
        assertThat(pageService.findRoot(BOOK)).isNull();

        assertThatThrownBy(() -> pageService.deletePage(root)).isInstanceOf(IllegalStateException.class);
    }

    @Test
    void anExistingPageWithTheTitleBecomesTheRoot() throws Exception {
        Page notes = pageService.create(BOOK, "Notes", "Old notes.", null, true);

        Page root = pageService.root(BOOK, "Notes");

        assertThat(root.getUuid()).isEqualTo(notes.getUuid());
        assertThat(root.isRoot()).isTrue();
        assertThat(pageService.count(BOOK)).isEqualTo(1);
    }

    @Test
    void linksLeadToPagesOfTheSameOrAnotherNamespace() throws Exception {
        Page hero = pageService.create(BOOK, "Hero", "", null, true);
        Page magic = pageService.create(null, "Magic", "", null, true);

        assertThat(pageService.resolve(new PageLinks.Target(BOOK, "hero")).getUuid()).isEqualTo(hero.getUuid());
        assertThat(pageService.resolve(new PageLinks.Target(null, "Magic")).getUuid()).isEqualTo(magic.getUuid());
        assertThat(pageService.resolve(new PageLinks.Target(null, "Hero"))).isNull();
    }

    @Test
    void aRenameChangesTheLinksInEveryNamespace() throws Exception {
        Page magic = pageService.create(null, "Magic", "", null, true);
        Page sameNamespace = pageService.create(null, "Index", "See [[Magic]] and [[magic|the runes]].", null, true);
        Page otherNamespace = pageService.create(BOOK, "Plot", "Uses [[global:Magic]], not [[Magic]].", null, true);

        List<Page> changed = pageService.rename(magic, "Rune magic");

        assertThat(changed).extracting(Page::getTitle).containsExactlyInAnyOrder("Index", "Plot");
        assertThat(pageService.find(sameNamespace.getId()).getContent()).isEqualTo("See [[Rune magic]] and [[Rune magic|the runes]].");
        // the link without a prefix in the book names a page of the book, not the renamed one
        assertThat(pageService.find(otherNamespace.getId()).getContent()).isEqualTo("Uses [[global:Rune magic]], not [[Magic]].");
        assertThat(pageService.byTitle(null, "Rune magic")).isNotNull();
    }

    @Test
    void backlinksComeFromEveryNamespace() throws Exception {
        Page magic = pageService.create(null, "Magic", "", null, true);
        pageService.create(null, "Index", "See [[Magic]].", null, true);
        pageService.create(BOOK, "Plot", "Uses [[global:Magic]].", null, true);
        pageService.create(BOOK, "Hero", "Knows [[Magic]] of the book only.", null, true);

        assertThat(pageService.backlinks(magic)).extracting(Page::getTitle).containsExactly("Index", "Plot");
    }

    @Test
    void theSearchFindsEveryWordInTitleOrText() throws Exception {
        pageService.create(null, "Dragons", "They sleep under the Šumava hills.", null, true);
        pageService.create(BOOK, "Hills", "The dragons of the book.", null, true);
        pageService.create(BOOK, "Rivers", "Water.", null, true);

        assertThat(pageService.search("dragons", null, 10)).extracting(Page::getTitle).containsExactly("Dragons", "Hills");
        assertThat(pageService.search("sleep dragon*", null, 10)).extracting(Page::getTitle).containsExactly("Dragons");
        assertThat(pageService.search("šumava", null, 10)).extracting(Page::getTitle).containsExactly("Dragons");
        assertThat(pageService.search("dragons", List.of(BOOK), 10)).extracting(Page::getTitle).containsExactly("Hills");
        assertThat(pageService.search("  ", null, 10)).isEmpty();
    }

    @Test
    void theListIsByTitleAndInPieces() throws Exception {
        for (String title : List.of("b", "C", "a", "d")) {
            pageService.create(BOOK, title, "", null, true);
        }

        assertThat(pageService.count(BOOK)).isEqualTo(4);
        assertThat(pageService.list(BOOK, 1, 2)).extracting(Page::getTitle).containsExactly("b", "C");
        assertThat(pageService.all(null)).isEmpty();
    }

    @Test
    void aNamespaceIsDeletedAndCopied() throws Exception {
        String copy = UUID.randomUUID().toString();
        pageService.root(BOOK, "Notes");
        pageService.create(BOOK, "Hero", "Self: [[" + BOOK + ":Hero]]", List.of("people"), false);

        pageService.copyNamespace(BOOK, copy);
        pageService.deleteNamespace(BOOK);

        assertThat(pageService.count(BOOK)).isZero();
        Page hero = pageService.byTitle(copy, "Hero");
        assertThat(hero.getContent()).isEqualTo("Self: [[" + copy + ":Hero]]");
        assertThat(hero.getTags()).containsExactly("people");
        assertThat(hero.isAiVisible()).isFalse();
        assertThat(pageService.findRoot(copy).getTitle()).isEqualTo("Notes");
    }

    @Test
    void theViewsOfANamespaceAreTold() throws Exception {
        AtomicInteger book = new AtomicInteger();
        AtomicInteger global = new AtomicInteger();
        Runnable remove = pageService.onChange(BOOK, book::incrementAndGet);
        pageService.onChange(null, global::incrementAndGet);

        pageService.create(BOOK, "Hero", "", null, true);
        remove.run();
        pageService.create(BOOK, "Villain", "", null, true);

        assertThat(book.get()).isEqualTo(1);
        assertThat(global.get()).isZero();
    }

    @Test
    void pagesAreTheUsersOwn() throws Exception {
        Page mine = pageService.create(null, "Mine", "", null, true);
        List<String> before = new ArrayList<>();
        pageService.all(null).forEach(p -> before.add(p.getTitle()));

        loginAs(createUser());

        assertThat(pageService.all(null)).isEmpty();
        assertThat(pageService.findForUser(mine.getUuid())).isNull();
        assertThat(pageService.search("Mine", null, 10)).isEmpty();
        assertThat(before).containsExactly("Mine");
    }
}
