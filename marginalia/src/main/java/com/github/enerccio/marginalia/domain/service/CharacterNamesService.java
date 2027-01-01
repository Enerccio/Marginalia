package com.github.enerccio.marginalia.domain.service;

import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.domain.model.impl.Protocol;
import com.github.enerccio.llm.commons.domain.service.CancellationToken;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.extensions.StoryCharactersRegistry;
import com.github.enerccio.marginalia.extensions.StoryCharactersRegistry.StoryCharacter;

import java.util.List;

/**
 * Lets a model change the point of view and present characters of scenes (the planner, the turn details of the Converter) to the exact
 * names of the characters of the book ({@link StoryCharactersRegistry}): <i>Anya</i> becomes <i>Anya of the Silent Radiance</i>.
 * Nothing is saved: the author reviews the changes and the one who asked applies them.
 */
public interface CharacterNamesService {

    /**
     * The characters of a scene.
     *
     * @param id      what the caller knows the scene by
     * @param title   what the author sees of it
     * @param pov     the point of view character, may be {@code null}
     * @param present the present characters, may be {@code null}
     */
    record Scene(String id, String title, String pov, String present) {
    }

    /** What the model made of the characters of a scene; a field it did not change is the one of the scene. */
    record Change(Scene scene, String pov, String present) {
    }

    /** Told how the matching goes, on the thread of the request. */
    interface Callback {

        /** That many of the scenes that are sent were read. */
        void onProgress(int done, int total);

        /**
         * The matching ended.
         *
         * @param changes the scenes that change, in their order; those found before it was stopped or failed too
         * @param error   why it failed, {@code null} when it did not
         */
        void onFinished(List<Change> changes, Throwable error);
    }

    /** Whether an extension that keeps characters is there; the matching is not offered otherwise. */
    boolean isAvailable();

    List<StoryCharacter> characters(Manuscript book);

    /**
     * The scenes a model has to look at: those with a name that is not exactly one of the characters.
     *
     * @param namesOnly whether a note after a name ({@code Anya (wounded)}) is something to look at too, see {@link #match}
     */
    List<Scene> unmatched(List<Scene> scenes, List<StoryCharacter> characters, boolean namesOnly);

    /**
     * Asks the model, in as many requests as the number of scenes takes, one after another.
     *
     * @param scenes       only the {@link #unmatched} ones are sent
     * @param protocol     null for the settings of the AI
     * @param namesOnly    the fields become clean lists of names: notes, states and anything else that is not a name is dropped;
     *                     {@code false} keeps it
     * @param instructions what the author adds for the model, may be blank
     * @return stops the matching ({@link Callback#onFinished} is called with what was found)
     * @throws IllegalArgumentException when the book has no characters
     */
    CancellationToken match(Manuscript book, List<Scene> scenes, AI ai, Protocol protocol, boolean namesOnly, String instructions,
                            Callback callback) throws Exception;
}
