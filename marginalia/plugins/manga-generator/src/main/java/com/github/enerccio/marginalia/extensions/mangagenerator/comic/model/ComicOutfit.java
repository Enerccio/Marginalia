package com.github.enerccio.marginalia.extensions.mangagenerator.comic.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/** What a character wears in a part of the story, with a sheet of its own. Also a haircut or an injury that lasts. */
public class ComicOutfit {

    /** The first outfit of a character for the models, when it has no name. */
    public static final String USUAL = "usual";

    public String id = UUID.randomUUID().toString();
    /** The model of the planning chooses by it; blank for the usual one. */
    public String name = "";
    /** The clothes with their colours, in English for the image model. */
    public String clothes = "";
    /** The image resource of the character sheet in this outfit, null when there is none. */
    public String sheet;
    /** The image resource of the character in this outfit from behind, null when there is none. */
    public String back;
    /** What only the back shows, in English for the image model: an emblem, a backpack. */
    public String backLook = "";

    /** The image resource of a picture of the character in this outfit, in any pose: the sheet is drawn after it. Null when there is none. */
    public String reference;

    /** What is known about the two pictures. */
    public SheetState sheetState = new SheetState();
    public SheetState backState = new SheetState();
    /** What was done for them so far. */
    public List<LogEntry> sheetLog = new ArrayList<>();
    public List<LogEntry> backLog = new ArrayList<>();

    public List<LogEntry> log(boolean ofTheBack) {
        return ofTheBack ? backLog : sheetLog;
    }

    /** The sheet, or the back view. */
    public String picture(boolean ofTheBack) {
        return ofTheBack ? back : sheet;
    }

    public SheetState state(boolean ofTheBack) {
        return ofTheBack ? backState : sheetState;
    }

    public void put(boolean ofTheBack, String uuid) {
        if (ofTheBack) {
            back = uuid;
        } else {
            sheet = uuid;
        }
    }

    /** The author chose another picture, or none (null): nothing is known about it, and the one that was there can be brought back. */
    public void replace(boolean ofTheBack, String uuid) {
        SheetState state = new SheetState();
        state.previous = picture(ofTheBack);
        put(ofTheBack, uuid);
        if (ofTheBack) {
            backState = state;
        } else {
            sheetState = state;
        }
    }

    /** The same picture without its colours: what the check said stays. */
    public void recolour(boolean ofTheBack, String uuid) {
        state(ofTheBack).previous = picture(ofTheBack);
        state(ofTheBack).previousIsTheSameDrawing = true;
        put(ofTheBack, uuid);
    }

    /** Back to the picture before; the one of now can be brought back the same way. */
    public void goBack(boolean ofTheBack) {
        SheetState state = state(ofTheBack);
        if (state.previous != null && state.previousIsTheSameDrawing) {
            recolour(ofTheBack, state.previous);
        } else if (state.previous != null) {
            replace(ofTheBack, state.previous);
            state(ofTheBack).note = state.note;
        }
    }

    /** The author wants the picture of an earlier step; what its check said is known. */
    public void pick(boolean ofTheBack, LogEntry step) {
        if (step.picture == null || step.picture.equals(picture(ofTheBack))) {
            return;
        }
        LogEntry check = LogEntry.lastCheck(log(ofTheBack), step.picture);
        LogEntry.keep(log(ofTheBack), picture(ofTheBack));
        String note = state(ofTheBack).note;
        replace(ofTheBack, step.picture);
        state(ofTheBack).note = note;
        if (check != null) {
            state(ofTheBack).good = check.verdict == LogEntry.Verdict.GOOD;
            state(ofTheBack).problems = new ArrayList<>(check.problems);
        }
    }

    /** Whether there is something to say or to show about the back. */
    public boolean hasBack() {
        return back != null || !backLook.isBlank();
    }

    public String modelName() {
        return name.isBlank() ? USUAL : name.strip();
    }
}
