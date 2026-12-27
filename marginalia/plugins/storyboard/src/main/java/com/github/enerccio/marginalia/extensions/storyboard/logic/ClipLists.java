package com.github.enerccio.marginalia.extensions.storyboard.logic;

import com.github.enerccio.marginalia.extensions.storyboard.model.Clip;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Changes of the list of clips of a scene. */
public final class ClipLists {

    private static final Gson GSON = new Gson();

    private ClipLists() {
    }

    public static Clip copy(Clip clip) {
        return GSON.fromJson(GSON.toJson(clip), Clip.class);
    }

    public static List<Clip> copy(List<Clip> clips) {
        List<Clip> copies = new ArrayList<>();
        clips.forEach(clip -> copies.add(copy(clip)));
        return copies;
    }

    public static int indexOf(List<Clip> clips, String code) {
        for (int i = 0; i < clips.size(); i++) {
            if (clips.get(i).code.equals(code)) {
                return i;
            }
        }
        return -1;
    }

    /** Moves a clip to the position it has in the list afterwards. */
    public static void move(List<Clip> clips, String code, int position) {
        int index = indexOf(clips, code);
        if (index >= 0) {
            Clip clip = clips.remove(index);
            clips.add(Math.clamp(position, 0, clips.size()), clip);
        }
    }

    /** New clips with the locked ones among them: a locked clip stands before the first new one of a later beat. */
    public static List<Clip> mergeLocked(List<Clip> locked, List<Clip> made) {
        List<Clip> result = new ArrayList<>(made);
        int from = 0;
        for (Clip keep : locked) {
            int at = from;
            while (at < result.size() && result.get(at).beat <= keep.beat) {
                at++;
            }
            result.add(at, keep);
            from = at + 1;
        }
        return result;
    }

    /**
     * The clips to go back to, with the videos that came in meanwhile: the takes of a clip that is in both lists are those of the current one.
     */
    public static List<Clip> restore(List<Clip> undo, List<Clip> current) {
        Map<String, Clip> now = new HashMap<>();
        current.forEach(clip -> now.put(clip.code, clip));
        List<Clip> restored = copy(undo);
        for (Clip clip : restored) {
            Clip same = now.get(clip.code);
            if (same != null) {
                clip.takes = copy(same).takes;
                clip.chosenTake = same.chosenTake;
            }
        }
        return restored;
    }

    /** Whether the clip continues another clip than the one that is before it now. */
    public static boolean brokenLink(List<Clip> clips, int index) {
        Clip clip = clips.get(index);
        return clip.continues && (index == 0 || clip.continuesCode != null && !clip.continuesCode.equals(clips.get(index - 1).code));
    }

    /** Notes for the clips that continue the one before them which one that is, where it is not known yet. */
    public static void linkNew(List<Clip> clips) {
        for (int i = 0; i < clips.size(); i++) {
            Clip clip = clips.get(i);
            if (!clip.continues) {
                clip.continuesCode = null;
            } else if (clip.continuesCode == null && i > 0) {
                clip.continuesCode = clips.get(i - 1).code;
            }
        }
    }
}
