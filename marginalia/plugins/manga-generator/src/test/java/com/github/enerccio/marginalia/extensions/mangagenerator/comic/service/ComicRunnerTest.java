package com.github.enerccio.marginalia.extensions.mangagenerator.comic.service;

import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.*;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ComicAnswers.Mistake;
import com.google.gson.Gson;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
    }

    private static final ComicAnswers.Check GOOD = new ComicAnswers.Check(List.of(), List.of(), true, Mistake.NONE, "");

    private final Store store = new Store();
    /** What happened, in its order. */
    private final List<String> log = new ArrayList<>();
    private final List<ComicRunner.Picture> drawn = new ArrayList<>();
    private final ComicSettings settings = new ComicSettings();
    private final Deque<Object> checks = new ArrayDeque<>();
    private boolean eyes = true;
    private boolean stop;
    private String drawError;
    private Runnable whileDrawing = () -> { };
    private String pageId;

    private final ComicRunner.Models models = new ComicRunner.Models() {
        @Override
        public <T> T ask(Job job, String prompt, List<byte[]> pictures, Class<T> answer) throws Exception {
            log.add(job + (pictures.isEmpty() ? "" : " " + pictures.stream().map(picture -> new String(picture, StandardCharsets.UTF_8)).toList()));
            Object result = switch (job) {
                case PLAN -> new ComicAnswers.Plan(List.of(new ComicAnswers.Place("Pier", "fog"), new ComicAnswers.Place("pier", "other words")), List.of(
                        planned("Pier", "[Ann] waits.", "“Late again.”"), planned("Pier", "[Ann] turns.", null), planned("Pier", "[Ann] smiles.", null)));
                case CHECK -> checks.isEmpty() ? GOOD : checks.removeFirst();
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
        return new ComicAnswers.Panel(place, List.of("[ann]", "Nobody"), prompt, text == null ? null : List.of(new ComicAnswers.Text(TextKind.SPEECH, "Ann", text)));
    }

    private final ComicRunner.Drawing drawing = new ComicRunner.Drawing() {
        @Override
        public int references() {
            return 3;
        }

        @Override
        public void draw(boolean sheets, Supplier<ComicRunner.Picture> next, BiConsumer<byte[], String> done) {
            for (ComicRunner.Picture picture = next.get(); picture != null; picture = next.get()) {
                drawn.add(picture);
                log.add((sheets ? "sheet " : "draw ") + picture.references().stream().map(bytes -> new String(bytes, StandardCharsets.UTF_8)).toList());
                whileDrawing.run();
                if (drawError == null) {
                    done.accept(("pic" + drawn.size()).getBytes(StandardCharsets.UTF_8), null);
                } else {
                    done.accept(null, drawError);
                }
            }
        }
    };

    private ComicRunner runner() {
        return new ComicRunner(store, models, drawing, settings, new ComicRunner.Progress() {
            @Override
            public void doing(String what) {
                assertFalse(what.isBlank());
            }

            @Override
            public void changed() {
            }
        }, () -> stop);
    }

    @BeforeEach
    void setUp() {
        store.pictures.put("sheet", "sheet".getBytes(StandardCharsets.UTF_8));
        store.update(data -> {
            ComicCharacter ann = new ComicCharacter();
            ann.name = "Ann";
            ann.look = "a tall girl";
            ann.sheet = "sheet";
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
    void aDetailIsCorrectedOnceAndThenDrawnAgainUntilTheRoundsAreOver() throws Exception {
        checks.addAll(List.of(wrong(Mistake.DETAIL), GOOD, GOOD, wrong(Mistake.DETAIL), wrong(Mistake.DETAIL)));
        runner().make(List.of(pageId));
        assertEquals("draw [pic1, sheet]", log.get(7));
        assertTrue(drawn.get(3).prompt().startsWith("Edit image 1."), drawn.get(3).prompt());
        assertTrue(drawn.get(4).prompt().startsWith("The person from image 1"), drawn.get(4).prompt());
        assertNotEquals(drawn.get(0).seed(), drawn.get(4).seed());
        assertEquals(5, drawn.size());
        ComicPanel first = panels().getFirst();
        assertTrue(first.isBad());
        assertEquals(PanelWork.NOTHING, first.work);
        assertEquals(2, first.rounds);
        assertEquals("stored-pic5", first.picture);
        assertEquals("stored-pic4", first.previous);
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
        String id = store.load().characters.getFirst().id;
        runner().drawSheets(List.of(id));
        assertTrue(drawn.getFirst().prompt().endsWith("a tall girl"), drawn.getFirst().prompt());
        assertEquals("stored-pic1", store.load().characters.getFirst().sheet);
        drawError = "refused";
        assertThrows(IllegalStateException.class, () -> runner().drawSheets(List.of(id)));
        assertEquals("stored-pic1", store.load().characters.getFirst().sheet);
    }

    @Test
    void theSameCharacterTwiceIsAWrongPictureWhateverTheModelSays() {
        ComicPanel panel = new ComicPanel();
        panel.change = "Narrow her eyes.";
        ComicAnswers.Seen ann = new ComicAnswers.Seen("red scarf", "Ann");
        ComicRunner.judge(panel, new ComicAnswers.Check(List.of(ann, ann), List.of(), true, Mistake.NONE, ""), List.of("Ann", "Bob"), 2);
        assertFalse(panel.good);
        assertEquals(2, panel.problems.size(), panel.problems.toString());
        assertEquals(PanelWork.DRAW, panel.work);

        ComicPanel fine = new ComicPanel();
        ComicRunner.judge(fine, new ComicAnswers.Check(List.of(ann, new ComicAnswers.Seen("grey hat", "[bob]"), new ComicAnswers.Seen("a waiter", "OTHER")),
                List.of(), true, Mistake.NONE, ""), List.of("Ann", "Bob"), 2);
        assertTrue(fine.good);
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
}
