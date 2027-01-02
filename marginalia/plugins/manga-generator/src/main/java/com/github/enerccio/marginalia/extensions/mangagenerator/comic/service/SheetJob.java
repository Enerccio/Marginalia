package com.github.enerccio.marginalia.extensions.mangagenerator.comic.service;

import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.*;

import java.util.ArrayList;

/** A sheet, or a back view, in a run: what is to be done with it next, and its tries. Not stored: a run that is stopped leaves the last picture. */
class SheetJob {

    final String outfit;
    final boolean back;
    /** Drawn after another picture of the character on the backend of the panels, not from the text. */
    final boolean fromPicture;
    /** That picture, or one of them, is the sheet of another outfit. */
    boolean afterAnother;
    /** The tries are judged like those of a panel. */
    final ComicPanel tries = new ComicPanel();
    /** The part that is drawn again, null for the whole picture. */
    byte[] mask;
    /** Checked whatever the settings say: the author asked for it. */
    boolean asked;
    private final SheetState before;
    private final String pictureBefore;

    SheetJob(ComicOutfit outfit, boolean back, boolean fromPicture, PanelWork work) {
        this.outfit = outfit.id;
        this.back = back;
        this.fromPicture = fromPicture;
        this.before = outfit.state(back);
        this.pictureBefore = outfit.picture(back);
        tries.work = work;
        tries.picture = pictureBefore;
    }

    /** The check tells what it sees, and nothing is made again. */
    void onlyTell() {
        tries.rounds = Integer.MAX_VALUE;
    }

    /** Whether the author looks at the part they marked in a good picture. */
    boolean staysGood() {
        return mask != null && before.good;
    }

    /** Puts the picture of the last try into the outfit. The one before the run can be brought back, whatever was tried in between. */
    void show(ComicOutfit target) {
        target.put(back, tries.picture);
        SheetState state = target.state(back);
        state.previous = tries.picture.equals(pictureBefore) ? before.previous : pictureBefore;
        state.previousIsTheSameDrawing &= tries.picture.equals(pictureBefore);
        state.problems = new ArrayList<>(tries.problems);
        state.good = tries.good;
        state.error = null;
    }
}
