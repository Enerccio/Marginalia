package com.github.enerccio.marginalia.extensions.mangagenerator.comic.service;

import static com.github.enerccio.marginalia.extensions.mangagenerator.TestTemplates.TEMPLATES;

import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.*;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ComicAnswers.Mistake;
import com.google.gson.Gson;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.Poses;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;

import static org.junit.jupiter.api.Assertions.*;

/** The work on the pages with a store in memory, models with prepared answers and pictures that are only names. */
class ComicRunnerTest {

    private static class Store implements ComicRunner.Store {
        private final Gson gson = new Gson();
        private String json = "{}";
        private final Map<String, byte[]> pictures = new HashMap<>();
        private final Map<String, String> texts = new HashMap<>();

        @Override
        public ComicData load() {
            return gson.fromJson(json, ComicData.class);
        }

        @Override
        public void update(Consumer<ComicData> change) {
            ComicData data = load();
            change.accept(data);
            json = gson.toJson(data);
        }

        @Override
        public byte[] read(String uuid) {
            return Objects.requireNonNull(pictures.get(uuid), uuid);
        }

        @Override
        public String store(byte[] picture) {
            String uuid = "stored-" + new String(picture, StandardCharsets.UTF_8);
            pictures.put(uuid, picture);
            return uuid;
        }

        @Override
        public String storeText(String json) {
            String uuid = "text-" + texts.size();
            texts.put(uuid, json);
            return uuid;
        }

        private LogDetails details(LogEntry entry) {
            return gson.fromJson(texts.get(entry.details), LogDetails.class);
        }
    }

    private static final ComicAnswers.Check GOOD = new ComicAnswers.Check(List.of(), List.of(), true, Mistake.NONE, "");

    private final Store store = new Store();
    /** What happened, in its order. */
    private final List<String> log = new ArrayList<>();
    private final List<ComicRunner.Picture> drawn = new ArrayList<>();
    private final ComicSettings settings = new ComicSettings();
    private final Deque<Object> checks = new ArrayDeque<>();
    private final Deque<Object> sheetChecks = new ArrayDeque<>();
    private final List<String> sheetPrompts = new ArrayList<>();
    private final List<String> panelPrompts = new ArrayList<>();
    private boolean eyes = true;
    private boolean stop;
    private boolean masks = true;
    private int maxReferences = 3;
    private String drawError;
    private final List<String> drawnOn = new ArrayList<>();
    private Runnable whileDrawing = () -> { };
    /** What is drawn, null for a text that counts. */
    private byte[] answer;
    private String pageId;
    private static String outfit;

    private final ComicRunner.Models models = new ComicRunner.Models() {
        @Override
        public String name(Job job) {
            return "model of " + job;
        }

        @Override
        public <T> T ask(Job job, String prompt, List<byte[]> pictures, Class<T> answer, Consumer<LogDetails.Answer> said) throws Exception {
            LogDetails.Answer spoken = new LogDetails.Answer();
            spoken.reasoning = "thinking about " + job;
            spoken.text = "{}";
            said.accept(spoken);
            log.add(job + (pictures.isEmpty() ? "" : " " + pictures.stream().map(picture -> new String(picture, StandardCharsets.UTF_8)).toList()));
            Object result = switch (job) {
                case PLAN -> new ComicAnswers.Plan(List.of(new ComicAnswers.Place("Pier", "fog"), new ComicAnswers.Place("pier", "other words")), List.of(
                        planned("Pier", "[Ann] waits.", "“Late again.”"), planned("Pier", "[Ann] turns.", null), planned("Pier", "[Ann] smiles.", null)));
                case POSES -> new ComicAnswers.Poses(List.of(new ComicAnswers.Pose("[Ann]", Posture.SITTING, ComicFigure.Facing.LEFT, 800, List.of(600, 300), List.of(400, 400), List.of()),
                        new ComicAnswers.Pose("Nobody", Posture.STANDING, ComicFigure.Facing.LEFT, 800, List.of(600, 300), List.of(), List.of())));
                case STEPS -> new ComicAnswers.Steps("Wide shot. [Ann] and [Ben] stand. [Cat] is behind them.", List.of(new ComicAnswers.Added("[Cat]", "She stands to the right of [Ben].")));
                case DESCRIBE -> new ComicAnswers.Described("a girl with a braid", "a red coat", "the shoes");
                case CHECK -> {
                    panelPrompts.add(prompt);
                    yield checks.isEmpty() ? GOOD : checks.removeFirst();
                }
                case CHECK_SHEET -> {
                    sheetPrompts.add(prompt);
                    yield sheetChecks.isEmpty() ? sheetCheck(true, Mistake.NONE) : sheetChecks.removeFirst();
                }
                case BUBBLES -> new ComicAnswers.Bubbles(List.of(new ComicAnswers.Bubble(300, 200, 500, 400)));
            };
            if (result instanceof Exception e) {
                throw e;
            }
            return answer.cast(result);
        }

        @Override
        public boolean seesPictures(Job job) {
            return eyes;
        }
    };

    private static ComicAnswers.Panel planned(String place, String prompt, String text) {
        return new ComicAnswers.Panel(place, List.of(new ComicAnswers.Worn("[ann]", outfit, prompt.contains("turns")), new ComicAnswers.Worn("Nobody", "", true)), prompt, prompt.contains("both hands") ? ComicAnswers.Bodies.BOTH_HANDS : ComicAnswers.Bodies.ORDINARY, text == null ? null : List.of(new ComicAnswers.Text(TextKind.SPEECH, "Ann", text)));
    }

    private final ComicRunner.Drawing drawing = new ComicRunner.Drawing() {
        @Override
        public String backend(ComicPanel panel) {
            return panel == null || panel.backend == null ? "usual" : panel.backend;
        }

        @Override
        public String name(boolean sheets, String backend) {
            return sheets ? "sheets" : backend;
        }

        @Override
        public int references(ComicPanel panel) {
            return "many".equals(backend(panel)) ? 5 : maxReferences;
        }

        @Override
        public boolean steps(ComicPanel panel) {
            return masks;
        }

        @Override
        public void draw(boolean sheets, String backend, Supplier<ComicRunner.Picture> next, BiConsumer<byte[], String> done) {
            for (ComicRunner.Picture picture = next.get(); picture != null; picture = next.get()) {
                drawn.add(picture);
                drawnOn.add(sheets ? "sheets" : backend);
                log.add((sheets ? "sheet " : "draw ") + picture.references().stream().map(bytes -> new String(bytes, StandardCharsets.UTF_8)).toList());
                whileDrawing.run();
                if (drawError == null) {
                    done.accept(answer != null ? answer : ("pic" + drawn.size()).getBytes(StandardCharsets.UTF_8), null);
                } else {
                    done.accept(null, drawError);
                }
            }
        }
    };

    private ComicRunner runner() {
        return new ComicRunner(store, models, drawing, settings, TEMPLATES, new ComicRunner.Progress() {
            @Override
            public void doing(String what) {
                assertFalse(what.isBlank());
            }

            @Override
            public void changed() {
            }
        }, () -> stop);
    }

    @Test
    void aPanelIsDrawnOnItsOwnBackendAndEachBackendOnce() throws Exception {
        eyes = false;
        runner().plan(List.of(pageId));
        store.update(data -> data.page(pageId).panels.get(1).backend = "many");
        runner().make(List.of(pageId));
        assertEquals(List.of("usual", "usual", "many"), drawnOn);
        assertTrue(panels().stream().allMatch(panel -> panel.picture != null));
    }

    @Test
    void theBackIsDrawnAfterTheSheetAndUsedWhereItIsSeen() throws Exception {
        eyes = false;
        String id = store.load().characters.getFirst().usual().id;
        store.update(data -> data.characters.getFirst().usual().backLook = "a white crane.");
        runner().drawBacks(List.of(id, "unknown"));
        assertEquals(List.of("draw [sheet]"), log);
        assertEquals(List.of(768, 1152), List.of(drawn.getFirst().width(), drawn.getFirst().height()));
        assertTrue(drawn.getFirst().prompt().contains("from behind") && drawn.getFirst().prompt().contains("On the back: a white crane."), drawn.getFirst().prompt());
        String back = store.load().characters.getFirst().usual().back;
        assertEquals("sheet", store.load().characters.getFirst().usual().sheet);
        assertTrue(store.load().pictures().contains(back));
        log.clear();
        drawn.clear();
        runner().make(List.of(pageId));
        // the plan says that the second panel shows her from behind
        assertEquals(List.of("PLAN", "draw [sheet]", "draw [sheet, pic1, pic1]", "draw [sheet, pic2]"), log);
        assertFalse(drawn.getFirst().prompt().contains("crane"));
        assertTrue(drawn.get(1).prompt().contains("on the back: a white crane"), drawn.get(1).prompt());
        assertTrue(ComicPrompts.check(TEMPLATES, ComicPrompts.CHECK, store.load().characters, store.load(), panels().get(1)).contains("Ann is seen from behind; on the back: a white crane. "));
        assertFalse(ComicPrompts.check(TEMPLATES, ComicPrompts.CHECK, store.load().characters, store.load(), panels().getFirst()).contains("crane"));
        // a plan that was not asked for it means nothing by it
        settings.planPrompt = "Plan the page: {{script}}";
        store.update(data -> data.page(pageId).panels.clear());
        runner().plan(List.of(pageId));
        assertTrue(panels().stream().allMatch(panel -> panel.fromBehind.isEmpty()));
        // without a sheet there is nothing to draw it after
        store.update(data -> data.characters.getFirst().usual().sheet = null);
        drawn.clear();
        runner().drawBacks(List.of(id));
        assertEquals(List.of(), drawn);
    }

    @BeforeEach
    void setUp() {
        outfit = null;
        // the tests of the figures turn it on
        settings.poses = false;
        store.pictures.put("sheet", "sheet".getBytes(StandardCharsets.UTF_8));
        store.update(data -> {
            ComicCharacter ann = new ComicCharacter();
            ann.name = "Ann";
            ann.look = "a tall girl";
            ann.usual().sheet = "sheet";
            data.characters.add(ann);
            ComicPage page = new ComicPage();
            page.manga = "m";
            page.title = "PAGE 1";
            page.script = "# PAGE 1\n## PANEL 1\nAnn\n## PANEL 2\n\n## PANEL 3\n";
            data.pages.add(page);
            pageId = page.id;
        });
    }

    private List<ComicPanel> panels() {
        return store.load().page(pageId).panels;
    }

    private static ComicAnswers.Check wrong(Mistake mistake) {
        return new ComicAnswers.Check(List.of(), List.of("The scarf is missing."), false, mistake, "Give Ann her scarf.");
    }

    @Test
    void aPageIsPlannedDrawnCheckedAndLettered() throws Exception {
        runner().make(List.of(pageId));
        // one kind after the other: the models don't have to share the card
        assertEquals(List.of("PLAN [sheet]", "draw [sheet]", "draw [sheet, pic1]", "draw [sheet, pic2]", "CHECK [sheet, pic1]", "CHECK [sheet, pic2]",
                "CHECK [sheet, pic3]", "BUBBLES [pic1]"), log);
        assertEquals(List.of(1344, 1152, 1152), drawn.stream().map(ComicRunner.Picture::width).toList());
        List<ComicPanel> panels = panels();
        assertTrue(panels.stream().allMatch(panel -> panel.good && panel.work == PanelWork.NOTHING));
        assertEquals(List.of("Ann"), panels.getFirst().characters);
        PanelText text = panels.getFirst().texts.getFirst();
        assertEquals("Late again.", text.text);
        assertEquals(300, text.x);
        assertEquals(400, text.mouthY);
        assertEquals(1, store.load().places.size());
        // nothing is left to do
        log.clear();
        runner().make(List.of(pageId));
        assertEquals(List.of(), log);
    }

    @Test
    void aDetailIsCorrectedOnceAndIsANoteAfterThat() throws Exception {
        checks.addAll(List.of(wrong(Mistake.DETAIL), GOOD, GOOD, wrong(Mistake.DETAIL)));
        runner().make(List.of(pageId));
        assertEquals("draw [pic1, sheet]", log.get(7));
        assertTrue(drawn.get(3).prompt().startsWith("Edit image 1."), drawn.get(3).prompt());
        assertEquals(4, drawn.size());
        ComicPanel first = panels().getFirst();
        assertTrue(first.good);
        assertEquals(List.of("The scarf is missing."), first.problems);
        assertEquals(PanelWork.NOTHING, first.work);
        assertEquals(1, first.rounds);
        // the correction did not help: the picture before it stays
        assertEquals("stored-pic1", first.picture);
        assertEquals("stored-pic4", first.previous);
        assertNull(first.best);
    }

    @Test
    void theBestTryStaysWhenNoneIsGood() throws Exception {
        ComicAnswers.Check two = new ComicAnswers.Check(List.of(), List.of("Her hand is wrong.", "She looks away."), false, Mistake.POSE, "Turn her.");
        checks.addAll(List.of(two, GOOD, GOOD, wrong(Mistake.POSE), two));
        runner().make(List.of(pageId));
        assertEquals(5, drawn.size());
        assertNotEquals(drawn.get(0).seed(), drawn.get(4).seed());
        ComicPanel first = panels().getFirst();
        assertTrue(first.isBad());
        assertEquals(List.of("The scarf is missing."), first.problems);
        assertEquals(2, first.rounds);
        assertEquals("stored-pic4", first.picture);
        assertEquals("stored-pic5", first.previous);
        assertTrue(first.isLettered());
    }

    @Test
    void aMarkedPartIsPutIntoThePictureAndNothingIsMadeAgain() throws Exception {
        runner().make(List.of(pageId));
        int before = drawn.size();
        BufferedImage image = new BufferedImage(40, 40, BufferedImage.TYPE_INT_RGB);
        ByteArrayOutputStream png = new ByteArrayOutputStream();
        ImageIO.write(image, "png", png);
        store.pictures.put("old", png.toByteArray());
        store.pictures.put("mask", png.toByteArray());
        Integer[] bubble = new Integer[1];
        store.update(data -> {
            ComicPanel panel = data.page(pageId).panels.getFirst();
            panel.picture = "old";
            panel.good = false;
            panel.changePart("mask", "[Ann] wears a hat.", 5);
            assertTrue(data.pictures().contains("mask"));
            bubble[0] = panel.texts.getFirst().x;
        });
        answer = png.toByteArray();
        checks.add(wrong(Mistake.POSE));
        runner().make(List.of(pageId));
        assertEquals(before + 1, drawn.size());
        assertNotNull(drawn.getLast().mask());
        assertTrue(drawn.getLast().prompt().startsWith("Edit image 1."));
        ComicPanel panel = panels().getFirst();
        assertEquals("old", panel.previous);
        assertNotEquals("old", panel.picture);
        assertNull(panel.mask);
        assertNotNull(bubble[0]);
        assertEquals(bubble[0], panel.texts.getFirst().x);
        assertEquals(PanelWork.NOTHING, panel.work);
        assertTrue(panel.isBad());

        // a good picture stays good, without another check
        store.update(data -> {
            ComicPanel good = data.page(pageId).panels.getFirst();
            good.good = true;
            good.picture = "old";
            store.pictures.put("mask", store.pictures.get("old"));
            good.changePart("mask", "No hat.", 6);
        });
        int checked = log.size();
        runner().make(List.of(pageId));
        assertEquals(checked + 1, log.size(), log.toString());
        assertTrue(panels().getFirst().good);
        assertNull(panels().getFirst().change);
    }

    @Test
    void theWrongPeopleWeighMoreThanManyOtherProblems() {
        ComicPanel panel = new ComicPanel();
        panel.picture = "twice";
        ComicAnswers.Seen ann = new ComicAnswers.Seen("red scarf", "Ann", false, null);
        ComicRunner.judge(panel, new ComicAnswers.Check(List.of(ann, ann), List.of(), true, Mistake.NONE, ""), List.of("Ann"), 1);
        assertEquals(PanelWork.DRAW, panel.work);
        panel.picture = "pose";
        ComicRunner.judge(panel, new ComicAnswers.Check(List.of(ann), List.of("One.", "Two.", "Three."), false, Mistake.POSE, ""), List.of("Ann"), 1);
        assertEquals("pose", panel.picture);
        assertEquals(3, panel.problems.size());
        assertEquals(PanelWork.NOTHING, panel.work);
    }

    @Test
    void aWrongPoseIsDrawnAgain() throws Exception {
        checks.add(wrong(Mistake.POSE));
        runner().make(List.of(pageId));
        assertEquals(4, drawn.size());
        assertFalse(drawn.getLast().prompt().startsWith("Edit"));
        assertTrue(panels().getFirst().good);
    }

    @Test
    void strictlyAPanelWaitsUntilTheOneBeforeItIsFinished() throws Exception {
        settings.strict = true;
        checks.add(wrong(Mistake.POSE));
        runner().make(List.of(pageId));
        assertEquals(List.of("PLAN [sheet]", "draw [sheet]", "CHECK [sheet, pic1]", "draw [sheet]", "CHECK [sheet, pic2]", "draw [sheet, pic2]",
                "CHECK [sheet, pic3]", "draw [sheet, pic3]", "CHECK [sheet, pic4]", "BUBBLES [pic2]"), log);
    }

    @Test
    void aModelWithoutEyesPlansOnly() throws Exception {
        eyes = false;
        runner().make(List.of(pageId));
        assertEquals(List.of("PLAN", "draw [sheet]", "draw [sheet, pic1]", "draw [sheet, pic2]"), log);
        assertTrue(panels().stream().allMatch(panel -> panel.work == PanelWork.NOTHING && !panel.good && !panel.isBad()));
    }

    @Test
    void picturesThatFailInARowEndTheRunAndAreTriedInTheNext() throws Exception {
        drawError = "no server";
        ComicRunner failing = runner();
        assertEquals("no server", assertThrows(IllegalStateException.class, () -> failing.make(List.of(pageId))).getMessage());
        assertEquals(3, drawn.size());
        assertTrue(panels().stream().allMatch(panel -> "no server".equals(panel.error) && panel.work == PanelWork.DRAW));
        drawError = null;
        runner().make(List.of(pageId));
        assertTrue(panels().stream().allMatch(panel -> panel.good && panel.error == null));
    }

    @Test
    void aFailedCheckKeepsThePanelForTheNextRun() throws Exception {
        checks.add(new IllegalStateException("no model"));
        runner().make(List.of(pageId));
        assertEquals("no model", panels().getFirst().error);
        assertEquals(PanelWork.CHECK, panels().getFirst().work);
        log.clear();
        runner().make(List.of(pageId));
        assertTrue(panels().getFirst().good);
        assertEquals("CHECK [sheet, pic1]", log.getFirst());
    }

    @Test
    void aStoppedRunGoesOnWhereItWas() throws Exception {
        whileDrawing = () -> stop = drawn.size() == 2;
        runner().make(List.of(pageId));
        assertEquals(2, drawn.size());
        assertEquals(List.of(PanelWork.CHECK, PanelWork.CHECK, PanelWork.DRAW), panels().stream().map(panel -> panel.work).toList());
        stop = false;
        whileDrawing = () -> { };
        runner().make(List.of(pageId));
        assertEquals(3, drawn.size());
        assertTrue(panels().stream().allMatch(panel -> panel.good));
    }

    @Test
    void aPanelOrderedAgainWhileItIsDrawnIsDrawnAgain() throws Exception {
        whileDrawing = () -> {
            if (drawn.size() == 1) {
                store.update(data -> data.page(pageId).panels.getFirst().redraw(77));
            }
        };
        runner().make(List.of(pageId));
        assertEquals(4, drawn.size());
        assertEquals(77, drawn.get(1).seed());
    }

    @Test
    void aSheetIsDrawnFromTheDescription() throws Exception {
        String id = store.load().characters.getFirst().usual().id;
        runner().drawSheets(List.of(id));
        assertTrue(drawn.getFirst().prompt().endsWith("a tall girl"), drawn.getFirst().prompt());
        assertEquals("stored-pic1", store.load().characters.getFirst().usual().sheet);
        drawError = "refused";
        assertThrows(IllegalStateException.class, () -> runner().drawSheets(List.of(id)));
        assertEquals("stored-pic1", store.load().characters.getFirst().usual().sheet);
    }

    private static ComicAnswers.SheetCheck sheetCheck(boolean ok, Mistake mistake, String... hands) {
        return new ComicAnswers.SheetCheck(List.of(new ComicAnswers.Figure("front", "a girl", List.of(hands))), ok ? List.of() : List.of("The shoes are red."), ok, mistake,
                ok ? "" : "Make the shoes of [Ann] brown.");
    }

    private ComicOutfit usual() {
        return store.load().characters.getFirst().usual();
    }

    @Test
    void aDetailOfASheetIsCorrectedInIt() throws Exception {
        sheetChecks.add(sheetCheck(false, Mistake.DETAIL));
        runner().drawSheets(List.of(usual().id));
        assertEquals(List.of("sheet []", "CHECK_SHEET [pic1]", "draw [pic1]", "CHECK_SHEET [pic2]"), log);
        assertTrue(drawn.getLast().prompt().endsWith("Change only this: Make the shoes of Ann brown."), drawn.getLast().prompt());
        assertTrue(sheetPrompts.getFirst().contains("a tall girl") && sheetPrompts.getFirst().contains("the character sheet to check"), sheetPrompts.getFirst());
        assertEquals("stored-pic2", usual().sheet);
        assertTrue(usual().sheetState.good);
        // the one before the run, not the try in between
        assertEquals("sheet", usual().sheetState.previous);
        assertTrue(store.load().pictures().contains("sheet"));
    }

    @Test
    void aWrongSheetIsDrawnAgainAndTheBestOneStays() throws Exception {
        sheetChecks.add(sheetCheck(false, Mistake.POSE));
        // whatever the model says: nobody has three hands
        sheetChecks.add(sheetCheck(true, Mistake.NONE, "left", "right", "on the hip"));
        sheetChecks.add(new ComicAnswers.SheetCheck(List.of(), List.of("a", "b", "c"), false, Mistake.POSE, "x"));
        runner().drawSheets(List.of(usual().id));
        assertEquals(List.of("sheet []", "CHECK_SHEET [pic1]", "sheet []", "CHECK_SHEET [pic2]", "sheet []", "CHECK_SHEET [pic3]"), log);
        assertEquals("stored-pic1", usual().sheet);
        assertEquals(List.of("The shoes are red."), usual().sheetState.problems);
        assertFalse(usual().sheetState.good);
    }

    @Test
    void otherOutfitsWaitUntilTheFirstSheetIsFinished() throws Exception {
        String gown = addGown();
        store.update(data -> data.characters.getFirst().outfits.forEach(each -> each.sheet = null));
        sheetChecks.add(sheetCheck(false, Mistake.POSE));
        runner().drawSheets(List.of(usual().id, gown));
        assertEquals(List.of("sheet []", "CHECK_SHEET [pic1]", "sheet []", "CHECK_SHEET [pic2]", "draw [pic2]", "CHECK_SHEET [pic2, pic3]"), log);
    }

    @Test
    void withoutEyesOrWithTheCheckOffASheetIsOnlyDrawn() throws Exception {
        settings.check = false;
        runner().drawSheets(List.of(usual().id));
        assertEquals(List.of("sheet []"), log);
        // asked for by the author it is checked all the same
        runner().checkSheet(usual().id, false);
        assertEquals("CHECK_SHEET [pic1]", log.getLast());
        assertTrue(usual().sheetState.good);
        eyes = false;
        assertThrows(IllegalStateException.class, () -> runner().checkSheet(usual().id, false));
    }

    @Test
    void aCheckedSheetThatStaysTheBestIsNotReplaced() throws Exception {
        settings.rounds = 1;
        sheetChecks.add(sheetCheck(false, Mistake.POSE));
        sheetChecks.add(new ComicAnswers.SheetCheck(List.of(), List.of("a", "b"), false, Mistake.POSE, "x"));
        runner().checkSheet(usual().id, false);
        assertEquals(List.of("CHECK_SHEET [sheet]", "sheet []", "CHECK_SHEET [pic1]"), log);
        assertEquals("sheet", usual().sheet);
        assertNull(usual().sheetState.previous);
    }

    @Test
    void anUploadedSheetWithoutADescriptionIsOnlyJudged() throws Exception {
        store.update(data -> data.characters.getFirst().look = "");
        sheetChecks.add(sheetCheck(false, Mistake.POSE));
        runner().checkSheet(usual().id, false);
        assertEquals(List.of("CHECK_SHEET [sheet]"), log);
        assertEquals(1, usual().sheetState.problems.size());
    }

    @Test
    void theBackIsCheckedAgainstTheSheet() throws Exception {
        sheetChecks.add(sheetCheck(false, Mistake.DETAIL));
        runner().drawBacks(List.of(usual().id));
        assertEquals(List.of("draw [sheet]", "CHECK_SHEET [sheet, pic1]", "draw [pic1]", "CHECK_SHEET [sheet, pic2]"), log);
        assertTrue(drawn.getLast().prompt().startsWith("Edit image 1, a picture of a person from behind"));
        assertEquals("stored-pic2", usual().back);
        assertTrue(usual().backState.good);
        assertEquals("sheet", usual().sheet);
    }

    @Test
    void aMarkedPartOfASheetIsPutIntoItAndNothingIsMadeAgain() throws Exception {
        BufferedImage image = new BufferedImage(1000, 500, BufferedImage.TYPE_INT_RGB);
        ByteArrayOutputStream png = new ByteArrayOutputStream();
        ImageIO.write(image, "png", png);
        store.pictures.put("old", png.toByteArray());
        store.update(data -> data.characters.getFirst().usual().sheet = "old");
        answer = png.toByteArray();
        sheetChecks.add(sheetCheck(false, Mistake.POSE));
        runner().correctSheet(usual().id, false, "brown shoes", png.toByteArray());
        ComicRunner.Picture order = drawn.getFirst();
        // the shape of the picture, in a size the model can draw; the mask and the picture have it too
        assertEquals(List.of(0, 0), List.of(order.width() % 16, order.height() % 16));
        assertEquals(2, (double) order.width() / order.height(), 0.05);
        for (byte[] sent : List.of(order.references().getFirst(), order.mask())) {
            BufferedImage read = ImageIO.read(new java.io.ByteArrayInputStream(sent));
            assertEquals(List.of(order.width(), order.height()), List.of(read.getWidth(), read.getHeight()));
        }
        assertEquals(1, drawn.size());
        assertEquals("old", usual().sheetState.previous);
        assertEquals(1, usual().sheetState.problems.size());
        // the picture keeps its own size
        assertEquals(1000, ImageIO.read(new java.io.ByteArrayInputStream(store.read(usual().sheet))).getWidth());

        // a good one stays good without another check
        store.update(data -> data.characters.getFirst().usual().sheetState.good = true);
        int before = log.size();
        runner().correctSheet(usual().id, false, "brown shoes", png.toByteArray());
        assertEquals(before + 1, log.size());
        assertTrue(usual().sheetState.good);
    }

    @Test
    void theLogOfASheetHasEveryPictureAndWhatTheModelThought() throws Exception {
        sheetChecks.add(sheetCheck(false, Mistake.DETAIL));
        runner().drawSheets(List.of(usual().id));
        List<LogEntry> entries = usual().sheetLog;
        assertEquals(List.of(LogEntry.Kind.DRAW, LogEntry.Kind.CHECK, LogEntry.Kind.CORRECT, LogEntry.Kind.CHECK), entries.stream().map(entry -> entry.kind).toList());
        assertEquals(List.of("stored-pic1", "stored-pic1", "stored-pic2", "stored-pic2"), entries.stream().map(entry -> entry.picture).toList());
        assertEquals(LogEntry.Verdict.CORRECT, entries.get(1).verdict);
        assertEquals(List.of("The shoes are red."), entries.get(1).problems);
        assertEquals(LogEntry.Verdict.GOOD, entries.getLast().verdict);
        assertEquals(List.of("stored-pic1"), entries.get(2).references);
        assertEquals("sheets", store.details(entries.getFirst()).model);
        assertEquals(drawn.getFirst().prompt(), store.details(entries.getFirst()).prompt);
        LogDetails check = store.details(entries.get(1));
        assertEquals("thinking about CHECK_SHEET", check.answers.getFirst().reasoning);
        assertEquals("model of CHECK_SHEET", check.model);
        // the picture in between is kept for it, and the texts too
        assertTrue(store.load().pictures().containsAll(List.of("stored-pic1", entries.get(1).details)));
    }

    @Test
    void theLogOfAPanel() throws Exception {
        checks.add(wrong(Mistake.POSE));
        runner().make(List.of(pageId));
        assertEquals(List.of(LogEntry.Kind.PLAN), store.load().page(pageId).log.stream().map(entry -> entry.kind).toList());
        ComicPanel panel = panels().getFirst();
        assertEquals(LogEntry.Kind.DRAW, panel.log.getFirst().kind);
        LogEntry check = panel.log.stream().filter(entry -> entry.kind == LogEntry.Kind.CHECK).findFirst().orElseThrow();
        assertEquals(LogEntry.Verdict.DRAW_AGAIN, check.verdict);
        assertEquals(List.of("The scarf is missing."), check.problems);
        assertEquals(LogEntry.Kind.TEXTS, panel.log.getLast().kind);
        assertTrue(panel.log.stream().filter(entry -> entry.kind == LogEntry.Kind.DRAW).count() >= 2);
    }

    @Test
    void failuresAreInTheLogAndItCanBeOff() throws Exception {
        sheetChecks.add(new IllegalStateException("no answer"));
        runner().drawSheets(List.of(usual().id));
        assertTrue(usual().sheetLog.getLast().failed);
        assertEquals("no answer", store.details(usual().sheetLog.getLast()).error);
        drawError = "refused";
        assertThrows(IllegalStateException.class, () -> runner().drawSheets(List.of(usual().id)));
        assertEquals("refused", store.details(usual().sheetLog.getLast()).error);
        assertNull(usual().sheetLog.getLast().picture);
        int before = usual().sheetLog.size();
        drawError = null;
        settings.log = false;
        runner().drawSheets(List.of(usual().id));
        assertEquals(before, usual().sheetLog.size());
    }

    @Test
    void aPictureOfAnEarlierStepCanBeUsedAgain() throws Exception {
        sheetChecks.add(sheetCheck(false, Mistake.DETAIL));
        runner().drawSheets(List.of(usual().id));
        // the one of now came from elsewhere: it is in no step
        store.update(data -> data.characters.getFirst().usual().recolour(false, "grey"));
        store.update(data -> {
            ComicOutfit outfit = data.characters.getFirst().usual();
            outfit.pick(false, outfit.sheetLog.getFirst());
        });
        assertEquals("stored-pic1", usual().sheet);
        assertEquals(List.of("The shoes are red."), usual().sheetState.problems);
        assertFalse(usual().sheetState.good);
        assertEquals(LogEntry.Kind.OTHER, usual().sheetLog.getLast().kind);
        assertEquals("grey", usual().sheetLog.getLast().picture);
        int size = usual().sheetLog.size();
        store.update(data -> {
            ComicOutfit outfit = data.characters.getFirst().usual();
            outfit.pick(false, outfit.sheetLog.get(2));
        });
        assertEquals("stored-pic2", usual().sheet);
        assertTrue(usual().sheetState.good);
        assertEquals(size, usual().sheetLog.size());

        checks.add(wrong(Mistake.POSE));
        runner().make(List.of(pageId));
        store.update(data -> {
            ComicPanel panel = data.page(pageId).panels.getFirst();
            assertTrue(panel.good);
            panel.pick(panel.log.getFirst());
            assertEquals(panel.log.getFirst().picture, panel.picture);
            assertTrue(panel.isBad());
            assertEquals(PanelWork.NOTHING, panel.work);
        });
    }

    private void givesReference(int outfit, String name) {
        store.pictures.put(name, name.getBytes(StandardCharsets.UTF_8));
        store.update(data -> data.characters.getFirst().outfits.get(outfit).reference = name);
    }

    @Test
    void aSheetIsDrawnAfterAPictureOfTheAuthor() throws Exception {
        givesReference(0, "photo");
        sheetChecks.add(sheetCheck(false, Mistake.POSE));
        runner().drawSheets(List.of(usual().id));
        // on the backend that takes pictures, also the second time, when there is a sheet already
        assertEquals(List.of("draw [photo]", "CHECK_SHEET [photo, pic1]", "draw [photo]", "CHECK_SHEET [photo, pic2]"), log);
        assertTrue(drawn.getFirst().prompt().startsWith("Draw the person of image 1 anew"), drawn.getFirst().prompt());
        assertTrue(drawn.getFirst().prompt().contains("Clean modern seinen"), drawn.getFirst().prompt());
        assertTrue(sheetPrompts.getFirst().contains("Picture 1 shows the person the sheet was drawn after"), sheetPrompts.getFirst());
        // the log names the picture that is there instead of another copy
        assertEquals(List.of("photo"), usual().sheetLog.getFirst().references);
        assertTrue(store.load().pictures().contains("photo"));
    }

    @Test
    void aPictureIsEnoughForASheet() throws Exception {
        givesReference(0, "photo");
        store.update(data -> {
            data.characters.getFirst().look = "";
            data.characters.getFirst().usual().clothes = "";
        });
        runner().drawSheets(List.of(usual().id));
        assertEquals("draw [photo]", log.getFirst());
        // a backend without pictures has only the words, and there are none
        log.clear();
        maxReferences = 0;
        runner().drawSheets(List.of(usual().id));
        assertEquals(List.of(), log);
    }

    @Test
    void anotherOutfitHasTheFaceOfTheSheetAndTheClothesOfThePicture() throws Exception {
        store.update(data -> data.characters.getFirst().outfits.add(new ComicOutfit()));
        int last = store.load().characters.getFirst().outfits.size() - 1;
        String id = store.load().characters.getFirst().outfits.get(last).id;
        givesReference(last, "coat");
        runner().drawSheets(List.of(id));
        assertEquals(List.of("draw [sheet, coat]", "CHECK_SHEET [sheet, coat, pic1]"), log);
        assertTrue(drawn.getFirst().prompt().contains("what is worn in image 2."), drawn.getFirst().prompt());
        assertTrue(sheetPrompts.getFirst().contains("Picture 3 is the character sheet to check."));
        log.clear();
        maxReferences = 1;
        runner().drawSheets(List.of(id));
        assertEquals("draw [coat]", log.getFirst());
    }

    @Test
    void thePictureIsDescribed() throws Exception {
        assertNull(runner().describe(usual().id));
        givesReference(0, "photo");
        assertEquals("a red coat", runner().describe(usual().id).clothes());
        assertEquals(List.of("DESCRIBE [photo]"), log);
        LogEntry entry = usual().sheetLog.getLast();
        assertEquals(LogEntry.Kind.DESCRIBE, entry.kind);
        // it is no sheet that could be used
        assertNull(entry.picture);
        assertEquals(List.of("photo"), entry.references);
        eyes = false;
        assertThrows(IllegalStateException.class, () -> runner().describe(usual().id));
    }

    @Test
    void aSheetIsRefinedWithANote() throws Exception {
        runner().drawSheets(List.of(usual().id));
        log.clear();
        drawn.clear();
        sheetPrompts.clear();
        sheetChecks.add(sheetCheck(false, Mistake.DETAIL));
        sheetChecks.add(sheetCheck(false, Mistake.POSE));
        runner().refineSheet(usual().id, false, "shorter hair");
        assertEquals(List.of("CHECK_SHEET", "draw", "CHECK_SHEET", "draw", "CHECK_SHEET"), log.stream().map(line -> line.split(" ")[0].replace("sheet", "draw")).toList());
        assertTrue(sheetPrompts.stream().allMatch(prompt -> prompt.contains("\"shorter hair\"")));
        // the correction is the one of the check; a new try has the note
        assertFalse(drawn.getFirst().prompt().contains("shorter hair"));
        assertTrue(drawn.getLast().prompt().endsWith("Most important: shorter hair."), drawn.getLast().prompt());
        assertEquals("shorter hair", usual().sheetState.note);
        store.update(data -> data.characters.getFirst().usual().goBack(false));
        assertEquals("shorter hair", usual().sheetState.note);
        // without one it only goes on
        sheetPrompts.clear();
        runner().refineSheet(usual().id, false, "");
        assertFalse(sheetPrompts.getFirst().contains("The author of the comic wants"));
        // nobody looks at the picture: the note is the correction
        eyes = false;
        drawn.clear();
        runner().refineSheet(usual().id, false, "longer hair");
        assertEquals(1, drawn.size());
        assertTrue(drawn.getFirst().prompt().endsWith("longer hair"), drawn.getFirst().prompt());
    }

    @Test
    void aPanelIsRefinedWithANote() throws Exception {
        runner().make(List.of(pageId));
        drawn.clear();
        panelPrompts.clear();
        checks.add(wrong(Mistake.POSE));
        store.update(data -> data.page(pageId).panels.getFirst().refine("[Ann] looks up, [Ben] is not there"));
        runner().make(List.of(pageId));
        assertEquals(1, drawn.size());
        assertEquals(2, panelPrompts.size());
        assertTrue(panelPrompts.stream().allMatch(prompt -> prompt.contains("[Ann] looks up")));
        assertTrue(drawn.getFirst().prompt().contains("Most important: The person from image 1 looks up, Ben is not there."), drawn.getFirst().prompt());
        assertTrue(panels().getFirst().good);
        // without the checks the note is the correction
        settings.check = false;
        drawn.clear();
        store.update(data -> data.page(pageId).panels.getFirst().refine("She smiles"));
        runner().make(List.of(pageId));
        assertEquals(1, drawn.size());
        assertTrue(drawn.getFirst().prompt().startsWith("Edit image 1."));
        assertTrue(drawn.getFirst().prompt().contains("She smiles"));
        assertEquals(PanelWork.NOTHING, panels().getFirst().work);
    }

    @Test
    void anOldLogGetsShorter() {
        List<LogEntry> entries = new ArrayList<>();
        for (int i = 0; i < LogEntry.MAX + 5; i++) {
            LogEntry entry = new LogEntry();
            entry.at = i;
            LogEntry.add(entries, entry);
        }
        assertEquals(LogEntry.MAX, entries.size());
        assertEquals(5, entries.getFirst().at);
    }

    @Test
    void aFailedCheckKeepsTheSheet() throws Exception {
        sheetChecks.add(new IllegalStateException("no answer"));
        runner().drawSheets(List.of(usual().id));
        assertEquals("stored-pic1", usual().sheet);
        assertEquals("no answer", usual().sheetState.error);
    }

    private String addGown() {
        ComicOutfit gown = new ComicOutfit();
        gown.name = "gown";
        gown.clothes = "a black gown";
        store.update(data -> data.characters.getFirst().outfits.add(gown));
        return gown.id;
    }

    @Test
    void anotherOutfitIsDrawnAfterTheFirstSheet() throws Exception {
        String gown = addGown();
        runner().drawSheets(List.of(gown));
        assertEquals(List.of("draw [sheet]", "CHECK_SHEET [sheet, pic1]"), log);
        assertTrue(drawn.getFirst().prompt().contains("the same person as in image 1 (a tall girl)"), drawn.getFirst().prompt());
        assertTrue(drawn.getFirst().prompt().contains("a black gown"));
        assertEquals("stored-pic1", store.load().characters.getFirst().outfits.getLast().sheet);
        // both are missing: the first from the text, the other after it
        log.clear();
        store.update(data -> data.characters.getFirst().outfits.forEach(each -> each.sheet = null));
        runner().drawSheets(store.load().characters.getFirst().outfits.stream().map(each -> each.id).toList());
        assertEquals(List.of("sheet []", "CHECK_SHEET [pic2]", "draw [pic2]", "CHECK_SHEET [pic2, pic3]"), log);
        // the usual one again is another try at the character
        log.clear();
        runner().drawSheets(List.of(store.load().characters.getFirst().usual().id));
        assertEquals(List.of("sheet []", "CHECK_SHEET [pic4]"), log);
    }

    @Test
    void theChosenOutfitIsDrawnCheckedAndKeptOnTheNextPage() throws Exception {
        String gown = addGown();
        store.pictures.put("gown", "gown".getBytes(StandardCharsets.UTF_8));
        store.update(data -> data.characters.getFirst().outfits.getLast().sheet = "gown");
        outfit = "Gown";
        runner().make(List.of(pageId));
        String ann = store.load().characters.getFirst().id;
        assertTrue(panels().stream().allMatch(panel -> gown.equals(panel.outfits.get(ann))));
        assertEquals("draw [gown]", log.get(1));
        assertTrue(log.contains("CHECK [gown, pic1]"), log.toString());
        ComicPage next = new ComicPage();
        next.manga = "m";
        next.script = store.load().page(pageId).script;
        store.update(data -> data.pages.add(next));
        String prompt = ComicPrompts.plan(TEMPLATES, ComicPrompts.PLAN, store.load(), next, List.of(true));
        assertTrue(prompt.contains("- outfit \"usual\": ") && prompt.contains("- outfit \"gown\": a black gown"), prompt);
        assertTrue(prompt.contains("worn just before this page: \"gown\""), prompt);
        outfit = "";
        runner().plan(List.of(next.id));
        assertTrue(store.load().page(next.id).panels.stream().allMatch(panel -> gown.equals(panel.outfits.get(ann))));
    }

    @Test
    void foundOutfitsAreAddedToTheCharacterThatIsThere() {
        ComicData data = store.load();
        ComicAnswers.Outfit usual = new ComicAnswers.Outfit("usual", "a red scarf");
        ComicAnswers.Outfit coat = new ComicAnswers.Outfit("winter coat", "a grey coat");
        assertEquals(1, ComicService.add(data, new ComicAnswers.Person("ann", "", List.of(usual, coat))));
        assertEquals(List.of("usual", "winter coat"), data.character("Ann").outfits.stream().map(ComicOutfit::modelName).toList());
        assertEquals("sheet", data.character("Ann").usual().sheet);
        assertEquals(0, ComicService.add(data, new ComicAnswers.Person("Ann", "", List.of(coat))));
        assertEquals(2, ComicService.add(data, new ComicAnswers.Person("Bob", "an old man", List.of(usual, coat))));
        assertEquals("an old man; clothes: a red scarf", data.character("Bob").lookIn(data.character("Bob").usual()));
    }

    @Test
    void theSameCharacterTwiceIsAWrongPictureWhateverTheModelSays() {
        ComicPanel panel = new ComicPanel();
        panel.change = "Narrow her eyes.";
        ComicAnswers.Seen ann = new ComicAnswers.Seen("red scarf", "Ann", false, null);
        ComicRunner.judge(panel, new ComicAnswers.Check(List.of(ann, ann), List.of(), true, Mistake.NONE, ""), List.of("Ann", "Bob"), 2);
        assertFalse(panel.good);
        assertEquals(2, panel.problems.size(), panel.problems.toString());
        assertEquals(PanelWork.DRAW, panel.work);

        ComicPanel fine = new ComicPanel();
        ComicRunner.judge(fine, new ComicAnswers.Check(List.of(ann, new ComicAnswers.Seen("grey hat", "[bob]", false, null), new ComicAnswers.Seen("a waiter", "OTHER", false, null)),
                List.of(), true, Mistake.NONE, ""), List.of("Ann", "Bob"), 2);
        assertTrue(fine.good);
    }

    @Test
    void anotherOutfitIsAWrongPictureAndANameMayHaveMoreBehindIt() {
        ComicPanel panel = new ComicPanel();
        ComicAnswers.Seen ann = new ComicAnswers.Seen("yukata", "Ann, in the foreground", true, null);
        ComicRunner.judge(panel, new ComicAnswers.Check(List.of(ann), List.of(), true, Mistake.NONE, ""), List.of("Ann"), 2);
        assertEquals(1, panel.problems.size(), panel.problems.toString());
        assertEquals(PanelWork.DRAW, panel.work);
        ComicPanel fine = new ComicPanel();
        ComicRunner.judge(fine, new ComicAnswers.Check(List.of(new ComicAnswers.Seen("scarf", "Ann (character sheet 1)", false, null), new ComicAnswers.Seen("coat", "Anna", false, null),
                new ComicAnswers.Seen("coat", "Ann's friend", null, null)), List.of(), true, Mistake.NONE, ""), List.of("Ann"), 2);
        assertTrue(fine.good, fine.problems.toString());
    }

    @Test
    void aListWithoutTheNamesAndAShadeOfAColourSayNothing() {
        ComicPanel panel = new ComicPanel();
        ComicRunner.judge(panel, new ComicAnswers.Check(List.of(new ComicAnswers.Seen("dark coat", "man", false, null)), List.of(), true, Mistake.NONE, ""), List.of("Ann"), 2);
        assertTrue(panel.good, panel.problems.toString());
        ComicRunner.judge(panel, new ComicAnswers.Check(List.of(new ComicAnswers.Seen("grey trousers", "Ann", true, null)), List.of("The grey is too light."), false,
                Mistake.DETAIL, "Make the trousers darker."), List.of("Ann"), 2);
        assertEquals(List.of("The grey is too light."), panel.problems);
        assertEquals(PanelWork.CHANGE, panel.work);
    }

    @Test
    void aThirdHandIsDrawnAgainWhateverTheModelSays() {
        ComicPanel panel = new ComicPanel();
        ComicRunner.judge(panel, new ComicAnswers.Check(List.of(new ComicAnswers.Seen("scarf", "Ann", false, List.of("holds the fan", "hangs down", "on the hip"))),
                List.of(), true, Mistake.NONE, ""), List.of("Ann"), 2);
        assertEquals(1, panel.problems.size(), panel.problems.toString());
        assertEquals(PanelWork.DRAW, panel.work);
        ComicPanel fine = new ComicPanel();
        ComicRunner.judge(fine, new ComicAnswers.Check(List.of(new ComicAnswers.Seen("scarf", "Ann", false, List.of("holds the fan", "on the hip"))),
                List.of(), true, Mistake.NONE, ""), List.of("Ann"), 2);
        assertTrue(fine.good);
    }

    @Test
    void theCheckGetsTheDescriptionsOfTheSheets() {
        ComicData data = store.load();
        ComicCharacter ann = data.characters.getFirst();
        ann.usual().clothes = "charcoal trousers";
        ComicPanel panel = new ComicPanel();
        panel.prompt = "[Ann] waits.";
        String prompt = ComicPrompts.check(TEMPLATES, ComicPrompts.CHECK, List.of(ann), data, panel);
        assertTrue(prompt.contains("Picture 1 is the character sheet of Ann (a tall girl; clothes: charcoal trousers). The last picture"), prompt);
        ComicOutfit gown = new ComicOutfit();
        gown.name = "gown";
        gown.clothes = "a black gown.";
        ann.outfits.add(gown);
        panel.outfits.put(ann.id, gown.id);
        prompt = ComicPrompts.check(TEMPLATES, ComicPrompts.CHECK, List.of(ann), data, panel);
        assertTrue(prompt.contains("sheet of Ann. In this panel Ann wears something else than on the sheet: a black gown. The last picture"), prompt);
    }

    @Test
    void namedMistakesCountMoreThanTheVerdict() {
        ComicPanel panel = new ComicPanel();
        ComicRunner.judge(panel, new ComicAnswers.Check(null, List.of("She stands."), true, Mistake.POSE, "x"), List.of("Ann"), 2);
        assertFalse(panel.good);
        assertEquals(PanelWork.DRAW, panel.work);
        panel = new ComicPanel();
        ComicRunner.judge(panel, new ComicAnswers.Check(null, List.of(), true, Mistake.DETAIL, ""), List.of("Ann"), 2);
        assertTrue(panel.good);
    }

    @Test
    void aPanelWithFiguresIsDrawnAfterThem() throws Exception {
        runner().plan(List.of(pageId));
        String panelId = panels().getFirst().id;
        List<ComicFigure> suggested = runner().suggestPoses(panelId);
        assertEquals(1, suggested.size());
        ComicFigure ann = suggested.getFirst();
        assertEquals(ComicFigure.Facing.LEFT, ann.facing);
        double ratio = ComicRunner.ratio(store.load(), panels().getFirst(), settings);
        assertEquals(600 / ratio, ann.at(ComicFigure.Joint.NECK)[0], 1);
        // the hand is where the model wants it, the knee in front of the body
        assertEquals(400 / ratio, ann.at(ComicFigure.Joint.RIGHT_WRIST)[0], 2);
        assertEquals(400, ann.at(ComicFigure.Joint.RIGHT_WRIST)[1], 2);
        assertTrue(ann.at(ComicFigure.Joint.RIGHT_KNEE)[0] < ann.at(ComicFigure.Joint.RIGHT_HIP)[0]);
        assertTrue(panels().getFirst().figures.isEmpty());

        store.update(data -> data.panel(panelId).figures = suggested);
        runner().make(List.of(pageId));
        ComicRunner.Picture first = drawn.getFirst();
        assertEquals(2, first.references().size());
        BufferedImage pose = ImageIO.read(new java.io.ByteArrayInputStream(first.references().get(1)));
        assertEquals(first.width(), pose.getWidth());
        assertEquals(first.height(), pose.getHeight());
        assertTrue(first.prompt().contains("Image 2 is an OpenPose skeleton of this picture: draw the person from image 1 exactly in its pose"), first.prompt());
        assertFalse(drawn.get(1).prompt().contains("OpenPose"));
    }

    private String panelWith(Consumer<ComicPanel> change) throws Exception {
        runner().plan(List.of(pageId));
        String id = panels().getFirst().id;
        store.update(data -> change.accept(data.panel(id)));
        log.clear();
        return id;
    }

    @Test
    void theModelPlacesTheCharactersWhereThePlanAsksForIt() throws Exception {
        settings.poses = true;
        assertEquals(ComicAnswers.Bodies.BOTH_HANDS, planned("Pier", "[Ann] holds it with both hands.", null).bodies());
        String id = panelWith(panel -> panel.wantsFigures = true);
        runner().make(List.of(pageId));
        assertEquals("POSES", log.getFirst());
        assertEquals(1, log.stream().filter("POSES"::equals).count(), log.toString());
        assertTrue(drawn.getFirst().prompt().contains("OpenPose"));
        ComicPanel panel = store.load().panel(id);
        assertEquals(1, panel.figures.size());
        assertTrue(panel.figuresSuggested);
        assertFalse(panel.wantsFigures);

        // another order needs other figures; the ones of the author stay
        panel.changeOrder("[Ann] sits.");
        assertTrue(panel.figures.isEmpty());
        assertTrue(panel.wantsFigures);
        panel.place(List.of(new ComicFigure()));
        panel.changeOrder("[Ann] lies.");
        assertEquals(1, panel.figures.size());
    }

    @Test
    void noFiguresWhereTheAuthorOrTheSettingsSaySo() throws Exception {
        settings.poses = true;
        panelWith(panel -> {
            panel.place(List.of());
            panel.wantsFigures = true;
        });
        runner().make(List.of(pageId));
        assertFalse(log.contains("POSES"), log.toString());
        assertFalse(panels().getFirst().wantsFigures);

        settings.poses = false;
        store.update(data -> {
            ComicPanel panel = data.page(pageId).panels.getFirst();
            panel.withoutFigures = false;
            panel.wantsFigures = true;
            panel.redraw(3);
        });
        runner().make(List.of(pageId));
        assertFalse(log.contains("POSES"), log.toString());
    }

    @Test
    void aWrongPoseIsDrawnAgainAfterFigures() throws Exception {
        settings.poses = true;
        String id = panelWith(panel -> { });
        checks.add(new ComicAnswers.Check(List.of(), List.of("one hand only"), false, Mistake.POSE, "both hands"));
        runner().make(List.of(pageId));
        assertEquals(1, log.stream().filter("POSES"::equals).count(), log.toString());
        assertFalse(drawn.getFirst().prompt().contains("OpenPose"));
        assertTrue(drawn.getLast().prompt().contains("OpenPose"));
        assertTrue(store.load().panel(id).good);
    }

    @Test
    void aPromptOfTheAuthorThatDoesNotAskForBodiesMarksNothing() throws Exception {
        assertTrue(ComicPrompts.asksForBodies(ComicPrompts.PLAN));
        assertFalse(ComicPrompts.asksForBodies("Plan the page: {{script}}"));
    }

    @Test
    void figuresOfTheModelThatDoNotHelpAreLeftOut() throws Exception {
        settings.poses = true;
        String id = panelWith(panel -> panel.wantsFigures = true);
        checks.add(new ComicAnswers.Check(List.of(), List.of("one hand only"), false, Mistake.POSE, "both hands"));
        runner().make(List.of(pageId));
        assertEquals(1, log.stream().filter("POSES"::equals).count(), log.toString());
        assertTrue(drawn.getFirst().prompt().contains("OpenPose"));
        assertTrue(drawn.stream().skip(1).anyMatch(request -> !request.prompt().contains("OpenPose")));
        assertTrue(store.load().panel(id).figures.isEmpty());
    }

    /** Ann, Ben and Cat on one panel, each with a sheet and a figure. */
    private String crowdedPanel() throws Exception {
        answer = png();
        String id = panelWith(panel -> { });
        store.update(data -> {
            ComicPanel panel = data.panel(id);
            panel.prompt = "Wide shot. [Ann], [Ben] and [Cat] stand on the pier.";
            data.page(pageId).panels.removeIf(each -> !each.id.equals(id));
            for (String name : List.of("Ben", "Cat")) {
                ComicCharacter character = new ComicCharacter();
                character.name = name;
                character.look = "the look of " + name;
                character.usual().sheet = "sheet" + name;
                data.characters.add(character);
                store.pictures.put("sheet" + name, ("sheet" + name).getBytes(StandardCharsets.UTF_8));
            }
            panel.characters = new ArrayList<>(List.of("Ann", "Ben", "Cat"));
            panel.place(PosePlanner.standing(data, panel, 1.75));
        });
        return id;
    }

    private static byte[] png() throws Exception {
        ByteArrayOutputStream png = new ByteArrayOutputStream();
        ImageIO.write(new BufferedImage(1344, 768, BufferedImage.TYPE_INT_RGB), "png", png);
        return png.toByteArray();
    }

    @Test
    void whoDoesNotFitIsDrawnIntoThePicture() throws Exception {
        String id = crowdedPanel();
        runner().make(List.of(pageId));
        assertEquals(1, log.stream().filter("STEPS"::equals).count(), log.toString());
        assertEquals(2, drawn.size());
        ComicRunner.Picture first = drawn.getFirst();
        ComicRunner.Picture second = drawn.getLast();
        assertNull(first.mask());
        assertEquals(3, first.references().size());
        // who is named is drawn
        assertFalse(first.prompt().contains("behind them"), first.prompt());
        assertFalse(first.prompt().contains("the look of Cat"), first.prompt());
        assertNotNull(second.mask());
        assertEquals(first.seed(), second.seed());
        // only the strip around Cat, in the size the model scales its references to; Ann and Ben are too far away to be in it
        BufferedImage strip = ImageIO.read(new java.io.ByteArrayInputStream(second.references().getFirst()));
        assertEquals(second.width(), strip.getWidth());
        assertEquals(second.height(), strip.getHeight());
        assertTrue(second.width() < second.height());
        assertEquals(1024 * 1024, second.width() * second.height(), 40000);
        // the result is a whole picture again
        BufferedImage result = ImageIO.read(new java.io.ByteArrayInputStream(store.pictures.get(store.load().panel(id).picture)));
        assertEquals(first.width(), result.getWidth());
        assertEquals(first.height(), result.getHeight());
        assertEquals("sheetCat", new String(second.references().get(1), StandardCharsets.UTF_8));
        assertTrue(second.prompt().contains("The person from image 2 (the look of Cat) stands to the right of the free space on the left."), second.prompt());
        // their clothes would get onto the new person
        assertFalse(second.prompt().contains("the look of Ben"), second.prompt());
        // the picture between is not kept, and all three are checked
        ComicPanel panel = store.load().panel(id);
        assertTrue(panel.good);
        assertNull(panel.previous);
        assertEquals(1, log.stream().filter(line -> line.startsWith("CHECK")).count());
    }

    @Test
    void anotherTryBeginsWithTheFirstTwoAgain() throws Exception {
        String id = crowdedPanel();
        checks.add(wrong(Mistake.POSE));
        runner().make(List.of(pageId));
        assertEquals(4, drawn.size());
        assertNull(drawn.get(2).mask());
        assertNotEquals(drawn.getFirst().seed(), drawn.get(2).seed());
        // the orders are the same ones
        assertEquals(1, log.stream().filter("STEPS"::equals).count(), log.toString());
        assertTrue(store.load().panel(id).good);
    }

    @Test
    void withoutMasksOrFiguresACrowdIsDrawnAtOnce() throws Exception {
        masks = false;
        String id = crowdedPanel();
        runner().make(List.of(pageId));
        assertEquals(1, drawn.size());
        assertFalse(log.contains("STEPS"));
        masks = true;
        store.update(data -> {
            data.panel(id).place(List.of());
            data.panel(id).redraw(4);
        });
        runner().make(List.of(pageId));
        assertEquals(2, drawn.size());
        assertFalse(log.contains("STEPS"));
    }

    @Test
    void aCrowdGetsFiguresWithoutBeingAskedFor() throws Exception {
        String id = crowdedPanel();
        store.update(data -> data.panel(id).figures = new ArrayList<>());
        settings.poses = true;
        runner().make(List.of(pageId));
        assertEquals(List.of("POSES", "STEPS"), log.stream().filter(line -> line.equals("POSES") || line.equals("STEPS")).toList(), log.toString());
        assertEquals(2, drawn.size());
        assertTrue(store.load().panel(id).figuresSuggested);
    }

    @Test
    void peopleWhoSitTogetherAreDrawnAtOnce() throws Exception {
        String id = crowdedPanel();
        store.update(data -> data.panel(id).place(data.characters.stream().map(character -> Poses.figure(character.id, Posture.SITTING, ComicFigure.Facing.FRONT,
                300 + 200 * data.characters.indexOf(character), 300, 700, 1.75)).toList()));
        runner().make(List.of(pageId));
        assertEquals(1, drawn.size());
        assertFalse(log.contains("STEPS"));
        assertEquals(3, drawn.getFirst().references().size());
        assertFalse(drawn.getFirst().prompt().contains("OpenPose"));
    }
}
