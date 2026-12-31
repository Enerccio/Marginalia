package com.github.enerccio.marginalia.extensions.mangagenerator.comic;

import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.PageLayout;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.PanelOrder;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.ScriptPages;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/** The pages of a script, their layout, and what the image model gets for a panel. */
class ComicLogicTest {

    private static ComicCharacter character(String name, String look, String sheet) {
        ComicCharacter character = new ComicCharacter();
        character.name = name;
        character.look = look;
        character.sheet = sheet;
        return character;
    }

    private static ComicPanel panel(String place, String picture, String prompt, String... characters) {
        ComicPanel panel = new ComicPanel();
        panel.place = place;
        panel.picture = picture;
        panel.prompt = prompt;
        panel.characters.addAll(List.of(characters));
        return panel;
    }

    private static ComicPage page(ComicData data, String manga, ComicPanel... panels) {
        ComicPage page = new ComicPage();
        page.manga = manga;
        page.panels.addAll(List.of(panels));
        data.pages.add(page);
        return page;
    }

    private static ComicData cast() {
        ComicData data = new ComicData();
        data.characters.add(character("Ann", "a tall girl with a red scarf.", "sheet-ann"));
        data.characters.add(character("Bob", "an old man", "sheet-bob"));
        data.places.add(new ComicPlace("Pier", "A wooden pier in fog"));
        return data;
    }

    @Test
    void aScriptIsSplitIntoItsPages() {
        List<ScriptPages.ScriptPage> pages = ScriptPages.split("""
                Some words before.
                # **PAGE 1**
                ## PANEL 1
                a
                ## PANEL 2
                b

                # Notes without panels

                # PAGE 2 [ Night ]
                ## PANEL 1
                c
                """);
        assertEquals(List.of("PAGE 1", "PAGE 2 [ Night ]"), pages.stream().map(ScriptPages.ScriptPage::title).toList());
        assertEquals(List.of(2, 1), pages.stream().map(ScriptPages.ScriptPage::panels).toList());
        assertTrue(pages.getFirst().text().endsWith("b"));
        assertTrue(ScriptPages.split(null).isEmpty());
    }

    @Test
    void boldLinesAndOtherLevelsAreHeadingsToo() {
        List<ScriptPages.ScriptPage> bold = ScriptPages.split("**Page 1**\n\n**Panel 1** (wide): a\n**Ann:** Page 2?\n\n**Panel 2**: b\n\n**Page 2: Night**\n\n**Panel 1**: c");
        assertEquals(List.of("Page 1", "Page 2: Night"), bold.stream().map(ScriptPages.ScriptPage::title).toList());
        assertEquals(List.of(2, 1), bold.stream().map(ScriptPages.ScriptPage::panels).toList());
        List<ScriptPages.ScriptPage> deeper = ScriptPages.split("# Chapter 1\n## PAGE 1\n### PANEL 1\n#### Dialogue\na\n### PANEL 2\n## PAGE 2\n### PANEL 1\n");
        assertEquals(List.of(2, 1), deeper.stream().map(ScriptPages.ScriptPage::panels).toList());
        assertEquals(1, ScriptPages.split("# Opening\n## The pier\nfog").getFirst().panels());
    }

    @Test
    void theLayoutHasAsManyPanelsAsThePage() {
        assertEquals("1-2-1", PageLayout.usual(4));
        assertEquals("1-2-2", PageLayout.usual(5));
        assertEquals(List.of("1-2", "1-1-1", "2-1"), PageLayout.options(3));
        assertEquals("2-1", PageLayout.fitting("2-1", 3));
        assertEquals("1-2-1", PageLayout.fitting("2-1", 4));
        assertEquals("1-2", PageLayout.fitting("nonsense", 3));
        assertEquals(List.of(true, false, false), PageLayout.wide("1-2"));
        for (String option : PageLayout.options(12)) {
            assertEquals(12, PageLayout.wide(option).size());
        }
    }

    @Test
    void theFirstOfAPairIsOnTheRightWhenReadFromThere() {
        PageLayout.Placed left = PageLayout.place("1-2", 0.5, 0.75, false);
        PageLayout.Placed right = PageLayout.place("1-2", 0.5, 0.75, true);
        assertEquals(3, left.boxes().size());
        assertTrue(left.boxes().get(1).x() < left.boxes().get(2).x());
        assertTrue(right.boxes().get(1).x() > right.boxes().get(2).x());
        PageLayout.Box last = left.boxes().get(2);
        assertEquals(PageLayout.PAGE_WIDTH - PageLayout.GAP, last.x() + last.width());
        assertEquals(left.height(), last.y() + last.height() + PageLayout.GAP);
    }

    @Test
    void namesBecomeNumberedPicturesWithTheFixedDescription() {
        ComicData data = cast();
        ComicPanel panel = panel("Pier", null, "[Ann] waves. Bob looks at [Ann]'s scarf, Annabel is far away.", "Ann", "Bob");
        PanelOrder.Order order = PanelOrder.draw(data, page(data, "m", panel), panel, "STYLE", 3);
        assertEquals(List.of("sheet-ann", "sheet-bob"), order.references());
        assertEquals("""
                The person from image 1 (a tall girl with a red scarf) waves. The person from image 2 (an old man) looks at the person from image 1's scarf, \
                Annabel is far away.
                The place: A wooden pier in fog.
                STYLE""", order.prompt());
    }

    @Test
    void theLatestGoodPanelOfThePlaceIsTheLastReference() {
        ComicData data = cast();
        ComicPanel bad = panel("pier", "p3", "x");
        bad.problems.add("three arms");
        ComicPage first = page(data, "m", panel("Pier", "p1", "x"), panel("Street", "p2", "x"));
        page(data, "other", panel("Pier", "stranger", "x"));
        ComicPanel panel = panel("Pier", null, "[Ann] sits.", "Ann");
        ComicPage second = page(data, "m", bad, panel, panel("Pier", "later", "x"));
        assertSame(first.panels.getFirst(), PanelOrder.placeReference(data, second, panel));
        PanelOrder.Order order = PanelOrder.draw(data, second, panel, "S", 3);
        assertEquals(List.of("sheet-ann", "p1"), order.references());
        assertTrue(order.prompt().contains("Same place and light as image 2"), order.prompt());
        // the characters come first when there is room for one picture only
        assertEquals(List.of("sheet-ann"), PanelOrder.draw(data, second, panel, "S", 1).references());
        // the author accepted it after all
        bad.good = true;
        assertEquals(List.of("sheet-ann", "p3"), PanelOrder.draw(data, second, panel, "S", 3).references());
    }

    @Test
    void aCharacterWithoutASheetIsDescribedAndAForgottenOneIsAdded() {
        ComicData data = cast();
        data.characters.getFirst().sheet = null;
        ComicPanel panel = panel("", null, "[Ann] runs with [Cleo].", "Ann", "Bob");
        assertEquals("The person (a tall girl with a red scarf) runs with Cleo. Also in the picture: the person from image 1 (an old man).\nS",
                PanelOrder.draw(data, page(data, "m", panel), panel, "S", 3).prompt());
    }

    @Test
    void aCorrectionEditsThePictureWithTheSheetsItNames() {
        ComicData data = cast();
        ComicPanel panel = panel("Pier", "drawn", "x", "Ann", "Bob");
        panel.change = "Give [Bob] his hat back.";
        PanelOrder.Order order = PanelOrder.change(data, panel, 3);
        assertEquals(List.of("drawn", "sheet-bob"), order.references());
        assertTrue(order.prompt().endsWith("Change only this: Give the person from image 2 (an old man) his hat back."), order.prompt());
        assertNull(PanelOrder.change(data, panel, 0));
    }
}
