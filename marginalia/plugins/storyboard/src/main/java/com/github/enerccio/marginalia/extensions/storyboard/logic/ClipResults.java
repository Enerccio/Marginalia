package com.github.enerccio.marginalia.extensions.storyboard.logic;

import com.github.enerccio.marginalia.extensions.storyboard.model.Clip;
import com.github.enerccio.marginalia.extensions.storyboard.model.Scene;
import com.github.enerccio.marginalia.extensions.storyboard.service.ClipDraft;
import com.github.enerccio.marginalia.extensions.storyboard.service.ClipTask;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/** Puts the clips a model wrote into a scene. What was there can be taken back ({@link Scene#undo}). */
public final class ClipResults {

    private ClipResults() {
    }

    /** All the clips of the scene anew, the locked ones stay. */
    public static void replaceAll(Scene scene, List<ClipDraft> drafts, String scriptHash, Set<String> usedCodes) {
        scene.undo = scene.clips.isEmpty() ? null : ClipLists.copy(scene.clips);
        List<Clip> locked = scene.clips.stream().filter(clip -> clip.locked).toList();
        List<Clip> made = new ArrayList<>();
        for (ClipDraft draft : drafts) {
            made.add(create(draft, scriptHash, usedCodes));
        }
        scene.clips = ClipLists.mergeLocked(locked, made);
        ClipLists.linkNew(scene.clips);
    }

    /**
     * The answer of a task for one clip.
     *
     * @return the code of the clip to show, null when nothing was changed (the clip is gone or was locked meanwhile, or the answer has too few clips)
     */
    public static String apply(Scene scene, String code, ClipTask task, List<ClipDraft> drafts, Set<String> usedCodes) {
        int index = ClipLists.indexOf(scene.clips, code);
        int needed = task == ClipTask.SPLIT ? 2 : 1;
        if (index < 0 || drafts.size() < needed || scene.clips.get(index).locked && task != ClipTask.INSERT) {
            return null;
        }
        if (task == ClipTask.MERGE && (index + 1 >= scene.clips.size() || scene.clips.get(index + 1).locked)) {
            return null;
        }
        List<Clip> before = ClipLists.copy(scene.clips);
        Clip clip = scene.clips.get(index);
        String shown = code;
        switch (task) {
            case PROMPT -> {
                drafts.getFirst().applyPrompt(clip);
                clip.promptFields = Hashes.ofFields(clip);
            }
            case REWRITE -> fill(clip, drafts.getFirst());
            case MERGE -> {
                fill(clip, drafts.getFirst());
                Clip next = scene.clips.remove(index + 1);
                // its videos show a half of the new clip, they are kept to choose from
                clip.takes.addAll(next.takes);
            }
            case SPLIT -> {
                fill(clip, drafts.getFirst());
                scene.clips.add(index + 1, create(drafts.get(1), clip.scriptHash, usedCodes));
            }
            case INSERT -> {
                Clip added = create(drafts.getFirst(), clip.scriptHash, usedCodes);
                scene.clips.add(index + 1, added);
                shown = added.code;
            }
        }
        scene.undo = before;
        ClipLists.linkNew(scene.clips);
        return shown;
    }

    private static Clip create(ClipDraft draft, String scriptHash, Set<String> usedCodes) {
        Clip clip = new Clip();
        clip.code = ClipCodes.next(usedCodes);
        clip.scriptHash = scriptHash;
        fill(clip, draft);
        return clip;
    }

    private static void fill(Clip clip, ClipDraft draft) {
        draft.applyTo(clip);
        clip.promptFields = Hashes.ofFields(clip);
    }
}
