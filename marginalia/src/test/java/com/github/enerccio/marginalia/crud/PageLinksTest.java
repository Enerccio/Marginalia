package com.github.enerccio.marginalia.crud;

import com.github.enerccio.marginalia.domain.service.pages.PageLinks;
import com.github.enerccio.marginalia.domain.service.pages.PageLinks.Target;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The [[links]] of the pages: the namespace a link names, the Markdown links of the rendered page and their addresses, and
 * a rename of the linked page.
 */
class PageLinksTest {

    private static final String BOOK = UUID.randomUUID().toString();

    @Test
    void aLinkNamesItsOwnNamespaceTheGlobalNotesOrAnObject() {
        String text = "[[Hero]] [[global:Magic]] [[" + BOOK + ":Plot|the plot]] [[Act 1: Start]] [[hero]]";

        assertThat(PageLinks.linksIn(text, "ns")).containsExactly(new Target("ns", "Hero"), new Target(null, "Magic"),
                new Target(BOOK, "Plot"), new Target("ns", "Act 1: Start"));
        assertThat(PageLinks.linksIn(text, null).getFirst()).isEqualTo(new Target(null, "Hero"));
    }

    @Test
    void theRenderedLinksLeadBack() {
        String rendered = PageLinks.linkify("See [[Hero|our [hero]]] and [[global:Old magic]].", BOOK);

        assertThat(rendered).isEqualTo("See [[Hero|our [hero]]] and [Old magic](#page:global/Old%20magic).");
        String hero = PageLinks.linkify("[[Hero|the hero]]", BOOK);
        assertThat(hero).isEqualTo("[the hero](#page:" + BOOK + "/Hero)");
        assertThat(PageLinks.targetOfHref("#page:" + BOOK + "/Hero")).isEqualTo(new Target(BOOK, "Hero"));
        assertThat(PageLinks.targetOfHref("#page:global/Old%20magic")).isEqualTo(new Target(null, "Old magic"));
        assertThat(PageLinks.targetOfHref("#elsewhere")).isNull();
        assertThat(PageLinks.targetOfHref("#page:nonsense/X")).isNull();
    }

    @Test
    void aLinkIsWrittenWithAPrefixOnlyForAnotherNamespace() {
        assertThat(PageLinks.link(BOOK, BOOK, "Hero")).isEqualTo("[[Hero]]");
        assertThat(PageLinks.link(BOOK, null, "Magic")).isEqualTo("[[global:Magic]]");
        assertThat(PageLinks.link(null, BOOK, "Hero")).isEqualTo("[[" + BOOK + ":Hero]]");
    }

    @Test
    void retargetChangesOnlyTheLinksToTheRenamedPage() {
        String text = "[[Magic]], [[magic|runes]], [[global:Magic]], [[Magician]]";

        assertThat(PageLinks.retarget(text, null, null, "Magic", "Runes"))
                .isEqualTo("[[Runes]], [[Runes|runes]], [[global:Runes]], [[Magician]]");
        assertThat(PageLinks.retarget(text, BOOK, null, "Magic", "Runes"))
                .isEqualTo("[[Magic]], [[magic|runes]], [[global:Runes]], [[Magician]]");
        assertThat(PageLinks.retarget("No links.", null, null, "Magic", "Runes")).isNull();
    }
}
