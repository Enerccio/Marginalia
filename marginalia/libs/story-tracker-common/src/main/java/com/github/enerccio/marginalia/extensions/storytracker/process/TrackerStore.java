package com.github.enerccio.marginalia.extensions.storytracker.process;

import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.google.gson.JsonElement;

/**
 * Where a tracker keeps the state of a book, for {@link TrackerProcess}.
 *
 * @param <S> the state of the tracker
 */
public interface TrackerStore<S extends TrackerProgress> {

    /** The state of the book as it is stored now. */
    S load(Manuscript manuscript) throws Exception;

    void save(Manuscript manuscript, S state) throws Exception;

    /** Tells the open views of the book that its state was stored by someone else. */
    void changed(Manuscript manuscript);

    /** What a checkpoint keeps of the state (a copy: the state goes on changing). */
    JsonElement toJson(S state);

    /**
     * The state of a checkpoint in the place of the current one: what the author set up for the book stays as it is now, what the
     * tracker followed is the checkpoint's.
     *
     * @param checkpoint what {@link #toJson} made
     */
    S restored(S current, JsonElement checkpoint);
}
