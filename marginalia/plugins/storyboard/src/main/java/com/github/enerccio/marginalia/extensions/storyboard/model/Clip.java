package com.github.enerccio.marginalia.extensions.storyboard.model;

import java.util.ArrayList;
import java.util.List;

/** The description of one clip of the video, and the videos that were made of it. */
public class Clip {

    /** Never changes: file names carry it, so that a video finds its clip. Unique in the book. */
    public String code;
    public String title = "";
    /** The number of the beat of the script, 0 when it is not known. */
    public int beat;
    public double seconds = 5;
    public String shot = "";
    public String camera = "";
    public String action = "";
    public String light = "";
    /** The names of the entries of the cast. */
    public List<String> characters = new ArrayList<>();
    public String place = "";
    /** What differs from the look of the cast in this clip. */
    public String lookNotes = "";
    public List<DialogueLine> dialogue = new ArrayList<>();
    public String sound = "";
    /** The clip goes on where the one before it ends, without a cut. */
    public boolean continues;
    /** The code of the clip before it when {@link #continues} was set; another one there now means the link is broken. */
    public String continuesCode;
    public String endState = "";

    /** The prompt as it is written, with the names of the cast in brackets. */
    public String prompt = "";
    public String negativePrompt = "";
    /** The hash of the fields the prompt was written for. */
    public String promptFields;
    /** The hash of the script the clip was made from. */
    public String scriptHash;

    /** Kept by a new generation, and not changed until it is unlocked. */
    public boolean locked;
    /** The uuid of the image the video starts with, null when there is none. */
    public String startImage;
    public List<Take> takes = new ArrayList<>();
    public String chosenTake;

    /** The take that is played, null when the clip has no video. */
    public Take take() {
        for (Take take : takes) {
            if (take.id.equals(chosenTake)) {
                return take;
            }
        }
        return takes.isEmpty() ? null : takes.getLast();
    }
}
