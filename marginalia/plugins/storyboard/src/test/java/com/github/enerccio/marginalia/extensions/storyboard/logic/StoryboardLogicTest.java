package com.github.enerccio.marginalia.extensions.storyboard.logic;

import com.github.enerccio.llm.commons.domain.service.structured.StructuredOutputs;
import com.github.enerccio.marginalia.extensions.storyboard.logic.PartLinks.Part;
import com.github.enerccio.marginalia.extensions.storyboard.logic.PartLinks.State;
import com.github.enerccio.marginalia.extensions.storyboard.model.*;
import com.github.enerccio.marginalia.extensions.storyboard.service.CastAnswer;
import com.github.enerccio.marginalia.extensions.storyboard.service.ClipAnswer;
import com.github.enerccio.marginalia.extensions.storyboard.service.ClipDraft;
import com.github.enerccio.marginalia.extensions.storyboard.service.ClipTask;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/** What the storyboard does with its own data, without the application. */
class StoryboardLogicTest {

    private static final String CLIP = """
            {"title":"Door","beat":1,"seconds":5,"shot":"wide","camera":"static","action":"She {opens} the \\"door\\"","light":"dawn","characters":["[Ana]"],\
            "place":"Hall","lookNotes":"","dialogue":[{"speaker":"Ana","line":"Hello?","delivery":"quietly"}],"sound":"","continues":%s,"endState":"at the door",\
            "prompt":"[Ana] opens the door. [Ana] waits.","negativePrompt":""}""";

    private static Clip clip(String code, int beat, boolean continues) {
        Clip clip = new Clip();
        clip.code = code;
        clip.title = code;
        clip.beat = beat;
        clip.continues = continues;
        clip.prompt = "prompt of " + code;
        clip.promptFields = Hashes.ofFields(clip);
        return clip;
    }

    private static CastEntry entry(String name, String look, String label) {
        CastEntry entry = new CastEntry();
        entry.name = name;
        entry.look = look;
        entry.label = label;
        return entry;
    }

    private static List<ClipDraft> drafts(boolean... continues) throws Exception {
        List<ClipDraft> drafts = new ArrayList<>();
        for (boolean value : continues) {
            drafts.add(StructuredOutputs.parse(CLIP.formatted(value), ClipDraft.class));
        }
        return drafts;
    }

    private static List<String> codes(List<Clip> clips) {
        return clips.stream().map(clip -> clip.code).toList();
    }

    private static Scene scene(Clip... clips) {
        Scene scene = new Scene();
        scene.clips = new ArrayList<>(List.of(clips));
        return scene;
    }

    @Test
    void theAnswersHaveASchemaAndAreRead() throws Exception {
        String answer = "{\"clips\":[" + CLIP.formatted(false) + "]}";
        var check = StructuredOutputs.validate(StructuredOutputs.schemaOf(ClipAnswer.class), answer);
        assertTrue(check.valid(), () -> check.errors().toString());
        assertEquals("Door", StructuredOutputs.parse(answer, ClipAnswer.class).clips().getFirst().title());

        String cast = "{\"entries\":[{\"name\":\"Ana\",\"kind\":\"CHARACTER\",\"look\":\"a woman\",\"label\":\"the woman\"}]}";
        assertTrue(StructuredOutputs.validate(StructuredOutputs.schemaOf(CastAnswer.class), cast).valid());
        assertEquals(CastKind.CHARACTER, StructuredOutputs.parse(cast, CastAnswer.class).entries().getFirst().kind());
    }

    @Test
    void completeClipsAreFoundWhileTheAnswerComesIn() {
        String answer = "{\"clips\": [" + CLIP.formatted(false) + ", " + CLIP.formatted(true) + "]}";
        int second = answer.lastIndexOf("{\"title\"");
        assertEquals(0, ArrayScanner.completeObjects(answer.substring(0, 60)).size());
        assertEquals(1, ArrayScanner.completeObjects(answer.substring(0, second + 80)).size());
        List<String> all = ArrayScanner.completeObjects(answer);
        assertEquals(2, all.size());
        assertEquals("Door", JsonParser.parseString(all.get(1)).getAsJsonObject().get("title").getAsString());
        assertEquals(0, ArrayScanner.completeObjects("").size());
    }

    @Test
    void aPromptGetsTheLookOnceAndThenTheLabel() {
        List<CastEntry> cast = List.of(entry("Ana", "a tall woman in a $5 red coat.", "the tall woman"));
        assertEquals("A tall woman in a $5 red coat opens the door. The tall woman waits for Bo, not the tall woman.",
                PromptText.expand("[ana] opens the door. [Ana] waits for [Bo], not [Ana].", cast));
        assertEquals(List.of("Bo"), PromptText.unknownNames("[Ana] and [Bo] and [Bo]", cast));
    }

    @Test
    void aPartOfANameIsEnoughWhenOnlyOneHasIt() {
        CastEntry ana = new CastEntry();
        ana.name = "Ana Novak";
        ana.look = "a tall woman";
        CastEntry ivo = new CastEntry();
        ivo.name = "Ivo Novak";
        ivo.look = "a boy";
        assertEquals("A tall woman and a boy.", PromptText.expand("[Ana] and [ivo].", List.of(ana, ivo)));
        assertEquals(List.of("Novak", "An"), PromptText.unknownNames("[Ana] [Novak] [An]", List.of(ana, ivo)));
    }

    @Test
    void aPossessiveGetsTheLabelAndTheLookComesElsewhere() {
        CastEntry ana = new CastEntry();
        ana.name = "Ana";
        ana.look = "a tall woman with red hair";
        ana.label = "the red-haired woman";
        assertEquals("Close-up of the red-haired woman's hands. The red-haired woman is a tall woman with red hair.",
                PromptText.expand("Close-up of [Ana]'s hands.", List.of(ana)));
        assertEquals("The red-haired woman\u2019s hands shake. A tall woman with red hair looks up.",
                PromptText.expand("[Ana]\u2019s hands shake. [Ana] looks up.", List.of(ana)));
        assertEquals("A tall woman with red hair looks at the red-haired woman's hands.", PromptText.expand("[Ana] looks at [Ana]'s hands.", List.of(ana)));
        ana.look = "A tall woman with red hair.";
        assertEquals("A shot of a tall woman with red hair.", PromptText.expand("A shot of [Ana].", List.of(ana)));
    }

    @Test
    void aNewNameIsWrittenIntoTheClipAndThePromptStaysUpToDate() throws Exception {
        Clip clip = new Clip();
        drafts(false).getFirst().applyTo(clip);
        clip.promptFields = Hashes.ofFields(clip);
        assertEquals(List.of("Ana"), clip.characters);
        PromptText.rename(clip, "Ana", "Anna");
        assertEquals("[Anna] opens the door. [Anna] waits.", clip.prompt);
        assertEquals(List.of("Anna"), clip.characters);
        assertEquals("Anna", clip.dialogue.getFirst().speaker);
        assertFalse(Hashes.promptOutdated(clip));
        clip.action = "She leaves";
        assertTrue(Hashes.promptOutdated(clip));
    }

    @Test
    void speechIsMeasured() {
        assertEquals(2, PromptText.speechSeconds(List.of(new DialogueLine("A", "one two three four five", ""))), 0.01);
        assertTrue(PromptText.speechSeconds(List.of(new DialogueLine("A", "\u4f60\u597d\u4f60\u597d\u4f60\u597d\u4f60\u597d\u4f60\u597d", ""))) >= 1.9);
        assertEquals(0, PromptText.speechSeconds(List.of()), 0.01);
    }

    @Test
    void dialogueIsWrittenAndReadAgain() {
        List<DialogueLine> lines = DialogueText.read("Ana: Who is there? (quietly)\n\nJust a voice\nBo\uff1aMe: again");
        assertEquals(3, lines.size());
        assertEquals("Ana|Who is there?|quietly", lines.get(0).speaker + "|" + lines.get(0).line + "|" + lines.get(0).delivery);
        assertEquals("|Just a voice|", lines.get(1).speaker + "|" + lines.get(1).line + "|" + lines.get(1).delivery);
        assertEquals("Bo|Me: again|", lines.get(2).speaker + "|" + lines.get(2).line + "|" + lines.get(2).delivery);
        assertEquals("Ana: Who is there? (quietly)\nJust a voice\nBo: Me: again", DialogueText.write(lines));
    }

    @Test
    void codesAreFoundInTheNamesOfVideos() {
        Set<String> used = new HashSet<>();
        for (int i = 0; i < 500; i++) {
            String code = ClipCodes.next(used);
            assertTrue(code.matches("[a-z][0-9][a-z][0-9]"), code);
            used.add(code);
        }
        assertEquals("k7f3", ClipCodes.in("scene-02_K7F3_00001_.mp4", List.of("k7f3", "a2b3")));
        assertNull(ClipCodes.in("ak7f34.mp4", List.of("k7f3")));
        assertNull(ClipCodes.in("video.mp4", List.of("k7f3")));
    }

    @Test
    void aSceneFindsItsPartsAgain() {
        List<Part> old = List.of(new Part("a", "1"), new Part("b", "2"), new Part("c", "3"));
        List<PartLink> links = PartLinks.link(old, 2, 9);
        assertEquals(2, links.size());
        List<Part> now = List.of(new Part("x", "0"), new Part("a", "1"), new Part("b", "2b"), new Part("c2", "3"));
        assertEquals(List.of(State.CHANGED, State.SAME), PartLinks.find(now, links).stream().map(PartLinks.Found::state).toList());
        assertEquals(List.of(3, 4), PartLinks.find(now, links).stream().map(PartLinks.Found::number).toList());
        assertEquals(List.of(State.GUESSED, State.MISSING), PartLinks.find(List.of(new Part("x", "8"), new Part("y", "9")), links).stream().map(PartLinks.Found::state).toList());
    }

    @Test
    void lockedClipsStayAtTheirBeatWhenTheClipsAreMadeAnew() throws Exception {
        Clip locked = clip("b2b2", 1, false);
        locked.locked = true;
        Scene scene = scene(clip("a2a2", 1, false), locked, clip("c2c2", 2, false));
        Set<String> used = new HashSet<>(codes(scene.clips));
        ClipResults.replaceAll(scene, drafts(false, true), "hash", used);
        assertEquals(3, scene.clips.size());
        assertTrue(codes(scene.clips).contains("b2b2"));
        assertFalse(codes(scene.clips).contains("a2a2"));
        assertEquals(3, scene.undo.size());
        for (int i = 0; i < scene.clips.size(); i++) {
            assertFalse(ClipLists.brokenLink(scene.clips, i));
        }
        assertEquals(new HashSet<>(codes(scene.clips)).size(), scene.clips.size());
    }

    @Test
    void aTaskChangesOnlyItsClip() throws Exception {
        Scene scene = scene(clip("a2a2", 1, false), clip("b2b2", 2, false));
        Take take = new Take();
        scene.clips.get(1).takes.add(take);
        Set<String> used = new HashSet<>(codes(scene.clips));

        assertNull(ClipResults.apply(scene, "a2a2", ClipTask.SPLIT, drafts(false), used), "a split needs two clips");
        assertNull(scene.undo);
        assertEquals("a2a2", ClipResults.apply(scene, "a2a2", ClipTask.SPLIT, drafts(false, true), used));
        assertEquals(3, scene.clips.size());
        assertEquals("a2a2", scene.clips.get(1).continuesCode);

        String added = ClipResults.apply(scene, "b2b2", ClipTask.INSERT, drafts(false), used);
        assertEquals(added, scene.clips.get(3).code);
        assertNull(ClipResults.apply(scene, added, ClipTask.MERGE, drafts(false), used), "there is no next clip");

        String second = scene.clips.get(1).code;
        assertEquals(second, ClipResults.apply(scene, second, ClipTask.MERGE, drafts(false), used));
        assertEquals(3, scene.clips.size());
        assertEquals(take.id, scene.clips.get(1).takes.getFirst().id);

        scene.clips.get(0).locked = true;
        assertNull(ClipResults.apply(scene, "a2a2", ClipTask.REWRITE, drafts(false), used));
        assertNull(ClipResults.apply(scene, "zzzz", ClipTask.REWRITE, drafts(false), used));
    }

    @Test
    void undoKeepsTheVideosThatCameInMeanwhile() {
        List<Clip> undo = List.of(clip("a2a2", 1, false));
        Clip now = clip("a2a2", 1, false);
        now.title = "changed";
        now.takes.add(new Take());
        List<Clip> restored = ClipLists.restore(undo, List.of(now, clip("b2b2", 1, false)));
        assertEquals(List.of("a2a2"), codes(restored));
        assertEquals("a2a2", restored.getFirst().title);
        assertEquals(1, restored.getFirst().takes.size());
    }

    @Test
    void aClipThatWasMovedNoLongerContinues() {
        List<Clip> clips = new ArrayList<>(List.of(clip("a2a2", 1, false), clip("b2b2", 1, true), clip("c2c2", 1, false)));
        ClipLists.linkNew(clips);
        assertFalse(ClipLists.brokenLink(clips, 1));
        ClipLists.move(clips, "b2b2", 2);
        assertEquals(List.of("a2a2", "c2c2", "b2b2"), codes(clips));
        assertTrue(ClipLists.brokenLink(clips, 2));
    }

    @Test
    void theFramesFitTheModel() {
        for (ProfileKind kind : ProfileKind.values()) {
            TargetProfile profile = TargetProfile.of(kind);
            int frames = profile.frames(5);
            assertEquals(0, (frames - profile.frameExtra) % profile.frameStep, kind.name());
            assertTrue(Math.abs(frames / (double) profile.fps - 5) < 0.6, kind + " " + frames);
        }
    }

    @Test
    void theExportHasTheWholePromptOfEveryClip() {
        Scene scene = scene(clip("a2a2", 1, false), clip("b2b2", 2, true));
        scene.title = "The door";
        scene.clips.getFirst().prompt = "[Ana] waits";
        List<CastEntry> cast = List.of(entry("Ana", "a tall woman", ""));
        TargetProfile profile = TargetProfile.of(ProfileKind.LTX2);
        assertTrue(ShotList.prompts(List.of(scene), cast).contains("A tall woman waits"));
        assertTrue(ShotList.markdown(List.of(scene), cast, profile).contains("A tall woman waits"));
        String json = ShotList.json(List.of(scene), cast, profile, uuid -> null);
        assertTrue(json.contains("A tall woman waits") && json.contains("b2b2"), json);
        var tree = JsonParser.parseString(json);
        assertTrue(tree.isJsonObject() || tree instanceof JsonArray);
    }
}
