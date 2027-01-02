package com.github.enerccio.marginalia.extensions.mangagenerator.comic;

import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.BubbleSize;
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
        character.usual().sheet = sheet;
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

    /** What stands behind the prompt when sheets are sent. */
    private static String once(String pictures) {
        return " Each of them appears only once in the picture: " + pictures + ".";
    }

    @Test
    void namesBecomeNumberedPicturesWithTheFixedDescription() {
        ComicData data = cast();
        ComicPanel panel = panel("Pier", null, "[Ann] waves. Bob looks at [Ann]'s scarf, Annabel is far away.", "Ann", "Bob");
        PanelOrder.Order order = PanelOrder.draw(data, page(data, "m", panel), panel, "STYLE", 3);
        assertEquals(List.of("sheet-ann", "sheet-bob"), order.references());
        assertEquals("""
                The person from image 1 (a tall girl with a red scarf) waves. The person from image 2 (an old man) looks at the person from image 1's scarf, \
                Annabel is far away.%s
                The place: A wooden pier in fog.
                STYLE""".formatted(once("one person from image 1 and one person from image 2")), order.prompt());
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
        data.characters.getFirst().usual().sheet = null;
        ComicPanel panel = panel("", null, "[Ann] runs with [Cleo].", "Ann", "Bob");
        assertEquals("The person (a tall girl with a red scarf) runs with Cleo. Also in the picture: the person from image 1 (an old man)." + once("one person from image 1") + "\nS",
                PanelOrder.draw(data, page(data, "m", panel), panel, "S", 3).prompt());
    }

    @Test
    void aCorrectionEditsThePictureWithTheSheetsItNames() {
        ComicData data = cast();
        ComicPanel panel = panel("Pier", "drawn", "x", "Ann", "Bob");
        panel.change = "Give [Bob] his hat back.";
        // the sheet would be drawn over Ann
        PanelOrder.Order order = PanelOrder.change(data, panel, 3);
        assertEquals(List.of("drawn"), order.references());
        assertTrue(order.prompt().endsWith("Change only this: Give the person (an old man) his hat back."), order.prompt());
        panel.characters.remove("Ann");
        order = PanelOrder.change(data, panel, 3);
        assertEquals(List.of("drawn", "sheet-bob"), order.references());
        assertTrue(order.prompt().endsWith("Change only this: Give the person from image 2 (an old man) his hat back."), order.prompt());
        assertNull(PanelOrder.change(data, panel, 0));
    }

    @Test
    void everybodyThePromptNamesInBracketsGetsTheirSheet() {
        ComicData data = cast();
        data.character("Bob").name = "Bob Smith";
        ComicPanel panel = panel("Pier", null, "[Ann] looks at [Bob] who kneels.", "Ann");
        PanelOrder.Order order = PanelOrder.draw(data, page(data, "m", panel), panel, "Ink.", 3);
        assertEquals(List.of("sheet-ann", "sheet-bob"), order.references());
        assertTrue(order.prompt().startsWith("The person from image 1 (a tall girl with a red scarf) looks at the person from image 2 (an old man) who kneels."), order.prompt());
        assertTrue(data.character("Bob Smith").isIn("Bob: hello"));
        assertFalse(data.character("Bob Smith").isIn("Bobby: hello"));
    }

    @Test
    void theSheetAndTheClothesAreThoseOfTheOutfitOfThePanel() {
        ComicData data = cast();
        ComicCharacter ann = data.characters.getFirst();
        ann.look = "a tall girl";
        ann.usual().clothes = "a red scarf.";
        ComicOutfit gown = new ComicOutfit();
        gown.name = "Evening gown";
        gown.clothes = "a black gown";
        gown.sheet = "sheet-gown";
        ann.outfits.add(gown);
        ComicPanel before = panel("", null, "[Ann] walks.", "Ann");
        ComicPanel panel = panel("", null, "[Ann] sits.", "Ann");
        panel.outfits.put(ann.id, gown.id);
        ComicPage page = page(data, "m", before, panel);
        assertEquals(List.of("sheet-ann"), PanelOrder.draw(data, page, before, "S", 3).references());
        assertEquals("The person from image 1 (a tall girl; clothes: a red scarf) walks." + once("one person from image 1") + "\nS", PanelOrder.draw(data, page, before, "S", 3).prompt());
        assertEquals(List.of("sheet-gown"), PanelOrder.draw(data, page, panel, "S", 3).references());
        assertSame(gown, PanelOrder.wornLast(data, page, ann));
        panel.change = "Lift the hand of [Ann].";
        panel.picture = "drawn";
        assertEquals(List.of("drawn", "sheet-gown"), PanelOrder.change(data, panel, 3).references());
        // no sheet of the outfit yet: the face of another one
        gown.sheet = null;
        PanelOrder.Order order = PanelOrder.draw(data, page, panel, "S", 3);
        assertEquals(List.of("sheet-ann"), order.references());
        assertEquals("The person from image 1 (a tall girl; clothes: a black gown, not the clothes of image 1) sits." + once("one person from image 1") + "\nS", order.prompt());
        assertSame(gown, ann.outfit("evening GOWN"));
        assertSame(gown, ann.outfit("gown"));
        assertSame(ann.usual(), ann.outfit("usual"));
        assertNull(ann.outfit("coat"));
        ann.outfits.remove(gown);
        assertSame(ann.usual(), panel.outfitOf(ann));
    }

    @Test
    void whoIsSeenFromBehindIsDrawnAfterTheBackViewWhenThereIsRoom() {
        ComicData data = cast();
        ComicCharacter ann = data.characters.getFirst();
        ann.look = "a tall girl";
        ann.usual().back = "back-ann";
        ann.usual().backLook = "a green backpack.";
        ComicPanel panel = panel("", null, "[Ann] walks away.", "Ann");
        ComicPage page = page(data, "m", panel);
        assertEquals(List.of("sheet-ann"), PanelOrder.draw(data, page, panel, "S", 3).references());
        assertFalse(PanelOrder.draw(data, page, panel, "S", 3).prompt().contains("backpack"));
        panel.fromBehind.add(ann.id);
        PanelOrder.Order order = PanelOrder.draw(data, page, panel, "S", 3);
        assertEquals(List.of("sheet-ann", "back-ann"), order.references());
        assertEquals("The person from image 1 (a tall girl; on the back: a green backpack) walks away." + once("one person from image 1")
                + " Image 2 shows the person from image 1 from behind: draw the back of the head, the hair and the back of the clothes like there, but in the pose of this picture.\nS", order.prompt());
        // no room for it: the words are left
        order = PanelOrder.draw(data, page, panel, "S", 1);
        assertEquals(List.of("sheet-ann"), order.references());
        assertTrue(order.prompt().contains("a green backpack"));
        // the steps of a panel keep it
        assertTrue(PanelOrder.only(panel, List.of(ann), "[Ann] walks.").isFromBehind(ann));
        // without a sheet the back still is one
        ann.usual().sheet = null;
        order = PanelOrder.draw(data, page, panel, "S", 3);
        assertEquals(List.of("back-ann"), order.references());
        assertTrue(order.prompt().contains("Image 1 shows the person who is seen from the back from behind"), order.prompt());
    }

    @Test
    void aPartOfANameTwoCharactersHaveIsNobody() {
        ComicData data = cast();
        data.characters.add(character("Ann Smith", "", null));
        data.characters.add(character("Joe Smith", "", null));
        assertEquals("Ann", data.character("ann").name);
        assertNull(data.character("Smith"));
        assertEquals("Joe Smith", data.character("Joe").name);
    }

    @Test
    void aBubbleStaysBesideTheFaceOfItsSpeaker() {
        BubbleSize size = BubbleSize.of(new PanelText(TextKind.SPEECH, "Ann", "Bad word?"), true, 768 / 1344.0);
        assertTrue(size.halfWidth() > 35 && size.halfWidth() < 70 && size.halfHeight() > 45 && size.halfHeight() < 90, size.toString());
        int moved = size.besideTheFace(250, 150, 321, 181, 768 / 1344.0);
        assertTrue(moved + size.halfWidth() <= 321 - 70, moved + " " + size);
        assertEquals(700, size.besideTheFace(700, 150, 321, 181, 768 / 1344.0));
        // it hangs above the head
        assertEquals(500, size.besideTheFace(500, 90, 500, 600, 768 / 1344.0));
        // no room at the left edge
        assertTrue(size.besideTheFace(60, 200, 90, 220, 768 / 1344.0) > 90 + 70);
        BubbleSize japanese = BubbleSize.of(new PanelText(TextKind.SPEECH, "", "\u608A\u3044\u8A00\u8449\u3067\u3059\u304B\uFF1F\u608A\u3044\u8A00\u8449\u3067\u3059\u304B\uFF1F"), false, 0.78);
        assertTrue(japanese.halfWidth() < 270 && japanese.halfHeight() > 60, japanese.toString());
    }

    @Test
    void theOutfitThatIsMovedToTheTopIsTheUsualOne() {
        ComicCharacter ann = new ComicCharacter();
        ComicOutfit coat = ann.usual();
        coat.sheet = "coat";
        ComicOutfit school = new ComicOutfit();
        school.name = "school";
        ComicOutfit night = new ComicOutfit();
        night.name = "Outfit 2";
        night.sheet = "night";
        ann.outfits.addAll(List.of(school, night));

        assertFalse(ann.move(coat.id, -1, "Outfit"));
        assertFalse(ann.move(night.id, 1, "Outfit"));
        assertFalse(ann.move("unknown", 1, "Outfit"));
        assertEquals("", coat.name);

        // the others keep their place, and the usual one its name, until it is moved itself
        assertTrue(ann.move(night.id, -1, "Outfit"));
        assertEquals(List.of(coat, night, school), ann.outfits);
        assertEquals("", coat.name);
        assertEquals("coat", ann.anySheet());

        assertTrue(ann.move(night.id, -1, "Outfit"));
        assertSame(night, ann.usual());
        assertEquals("Outfit 3", coat.name);
        assertEquals("night", ann.anySheet());
    }

    @Test
    void thePanelsKeepWhatIsWornWhenAnotherOutfitBecomesTheUsualOne() {
        ComicData data = new ComicData();
        ComicCharacter ann = new ComicCharacter();
        ComicOutfit coat = ann.usual();
        ComicOutfit school = new ComicOutfit();
        school.name = "school";
        ComicOutfit night = new ComicOutfit();
        night.name = "night";
        ann.outfits.addAll(List.of(school, night));
        data.characters.add(ann);
        ComicPanel inTheCoat = new ComicPanel();
        ComicPanel atNight = new ComicPanel();
        atNight.outfits.put(ann.id, night.id);
        ComicPage page = new ComicPage();
        page.panels.addAll(List.of(inTheCoat, atNight));
        data.pages.add(page);

        data.moveOutfit(ann.id, night.id, -1, "Outfit");
        assertTrue(inTheCoat.outfits.isEmpty());
        data.moveOutfit(ann.id, coat.id, 1, "Outfit");

        assertSame(night, ann.usual());
        assertSame(coat, inTheCoat.outfitOf(ann));
        assertSame(night, atNight.outfitOf(ann));
        assertSame(night, new ComicPanel().outfitOf(ann));
    }

    @Test
    void aCharacterIsMovedInsideTheList() {
        ComicData data = new ComicData();
        ComicCharacter ann = new ComicCharacter();
        ComicCharacter bea = new ComicCharacter();
        data.characters.addAll(List.of(ann, bea));
        data.moveCharacter(bea.id, -1);
        assertEquals(List.of(bea, ann), data.characters);
        data.moveCharacter(bea.id, -1);
        data.moveCharacter("gone", 1);
        assertEquals(List.of(bea, ann), data.characters);
        data.moveCharacter(bea.id, 1);
        assertEquals(List.of(ann, bea), data.characters);
    }
}
