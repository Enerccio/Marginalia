package com.github.enerccio.marginalia.extensions.mangagenerator.comic.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/** A panel of a drawn page: what was ordered, the picture and what the check said. */
public class ComicPanel {

    public String id = UUID.randomUUID().toString();
    /** The name of a place of the book, blank for none. */
    public String place = "";
    /** The names of the characters that are seen, the most important first. */
    public List<String> characters = new ArrayList<>();
    /** What they wear: the id of the character with the id of the outfit; the usual one without an entry. */
    public Map<String, String> outfits = new HashMap<>();
    /** The ids of the characters who are seen from behind: their back views are references too. */
    public List<String> fromBehind = new ArrayList<>();
    /** What is seen, with the names of the characters in square brackets. */
    public String prompt = "";
    /** What the author wants of the picture besides; the checks and every new try get it until the author removes it. */
    public String note = "";
    public List<PanelText> texts = new ArrayList<>();
    /** The poses of the characters, as stick figures the panel is drawn after; empty for none. */
    public List<ComicFigure> figures = new ArrayList<>();
    /** The figures are the ones the model suggested in a run, for the order as it was then. */
    public boolean figuresSuggested;
    /** The model is asked for figures before the panel is drawn: the plan, or a picture with a wrong pose, says that words are not enough. */
    public boolean wantsFigures;
    /** The author wants none. */
    public boolean withoutFigures;

    /** The image backend that draws this panel, null for the one of the settings. */
    public String backend;

    public PanelWork work = PanelWork.DRAW;
    /** The change of {@link PanelWork#CHANGE}, one instruction for the image editor. */
    public String change;
    /** The part {@link #change} is about: a picture of the size of the panel's, white there and black elsewhere. Null for the whole picture. */
    public String mask;
    public long seed;
    /** The image resource, null until it is drawn. */
    public String picture;
    /** The picture before the last one, to go back to. */
    public String previous;
    /** {@link #previous} is the same drawing with other colours. */
    public boolean previousIsTheSameDrawing;
    /** The best picture so far while the panel is made again because of a check, null otherwise. */
    public ComicTry best;
    /** What is wrong with the picture; empty when it was not checked. A good one can have notes: details that are not worth another try. */
    public List<String> problems = new ArrayList<>();
    /** The check passed, or the author accepted it. */
    public boolean good;
    /** How often the picture was made again because of a check. */
    public int rounds;
    /** Why the last work failed, null when it did not. */
    public String error;
    /** What was done for it so far. */
    public List<LogEntry> log = new ArrayList<>();

    public ComicOutfit outfitOf(ComicCharacter character) {
        String id = outfits.get(character.id);
        return character.outfits.stream().filter(outfit -> outfit.id.equals(id)).findFirst().orElseGet(character::usual);
    }

    public boolean isFromBehind(ComicCharacter character) {
        return fromBehind.contains(character.id);
    }

    /** What is seen, with the note of the author. A name in the note adds nobody to the panel. */
    public String order() {
        return prompt.strip() + asOrder(note.replaceAll("[\\[\\]]", ""));
    }

    /** The note behind an order for the image model, nothing for a blank one. */
    public static String asOrder(String note) {
        return note.isBlank() ? "" : " Most important: " + note.strip().replaceAll("[.\\s]+$", "") + ".";
    }

    /** The work on the picture that is there goes on with this note, with all tries again. */
    public void refine(String text) {
        note = text;
        work = PanelWork.CHECK;
        change = null;
        mask = null;
        rounds = 0;
        best = null;
        error = null;
    }

    /** The author wrote another order: the figures the model made for the old one no longer fit. */
    public void changeOrder(String order) {
        prompt = order;
        if (figuresSuggested) {
            figures = new ArrayList<>();
            figuresSuggested = false;
            wantsFigures = true;
        }
    }

    /** The author placed the characters, or wants them without figures. */
    public void place(List<ComicFigure> placed) {
        figures = new ArrayList<>(placed);
        figuresSuggested = false;
        wantsFigures = false;
        withoutFigures = placed.isEmpty();
    }

    /** Whether the check (or the author) found the picture wrong. */
    public boolean isBad() {
        return picture != null && !good && !problems.isEmpty();
    }

    /** Whether the texts have their places on the picture. */
    public boolean isLettered() {
        return texts.stream().allMatch(text -> text.x != null && text.y != null);
    }

    /** The picture is another one now: the bubbles have to be placed again. */
    public void newPicture(String uuid) {
        previous = picture;
        previousIsTheSameDrawing = false;
        picture = uuid;
        problems = new ArrayList<>();
        good = false;
        error = null;
        unplaceTexts();
    }

    /** The author marked a part that is to be drawn again. */
    public void changePart(String maskUuid, String what, long newSeed) {
        boolean wasGood = good;
        redraw(newSeed);
        good = wasGood;
        work = PanelWork.CHANGE;
        change = what;
        mask = maskUuid;
        // the check tells what it sees, but makes nothing again: the author chose this
        rounds = Integer.MAX_VALUE;
    }

    /** Only a part is another one now: the bubbles stay, and the rest is as good as it was. */
    public void newPart(String uuid) {
        previous = picture;
        previousIsTheSameDrawing = false;
        picture = uuid;
        problems = new ArrayList<>();
        error = null;
        mask = null;
    }

    /** The same picture without its colours: the bubbles and what the check said stay. */
    public void recolour(String uuid) {
        previous = picture;
        previousIsTheSameDrawing = true;
        picture = uuid;
        best = null;
    }

    /** Back to the picture before; the one of now can be brought back the same way. */
    public void goBack() {
        if (previous == null) {
            return;
        }
        if (previousIsTheSameDrawing) {
            recolour(previous);
        } else {
            newPicture(previous);
            best = null;
        }
        work = PanelWork.NOTHING;
    }

    /** The author wants the picture of an earlier step; what its check said is known. */
    public void pick(LogEntry step) {
        if (step.picture == null || step.picture.equals(picture)) {
            return;
        }
        LogEntry check = LogEntry.lastCheck(log, step.picture);
        LogEntry.keep(log, picture);
        newPicture(step.picture);
        work = PanelWork.NOTHING;
        change = null;
        mask = null;
        best = null;
        if (check != null) {
            good = check.verdict == LogEntry.Verdict.GOOD;
            problems = new ArrayList<>(check.problems);
        }
    }

    /** No more tries: the best picture stays, the last one can be brought back. */
    public void useBest() {
        ComicTry found = best;
        best = null;
        if (found == null) {
            return;
        }
        if (!found.picture.equals(picture)) {
            newPicture(found.picture);
        }
        problems = new ArrayList<>(found.problems);
        good = found.good;
    }

    public void unplaceTexts() {
        texts.forEach(text -> text.x = text.y = text.mouthX = text.mouthY = null);
    }

    /** The author wants another picture of the same order. */
    public void redraw(long newSeed) {
        work = PanelWork.DRAW;
        change = null;
        mask = null;
        seed = newSeed;
        rounds = 0;
        best = null;
        good = false;
        error = null;
    }
}
