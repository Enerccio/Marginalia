package com.github.enerccio.marginalia.domain.service;

import com.github.enerccio.llm.commons.domain.components.ModelReplacement;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;

import java.util.List;
import java.util.Set;

/**
 * The models that are kept in the attributes of the user settings, the books and the folders of the current user, which is where the
 * extensions keep theirs. An extension that stores a model registers with {@code ModelReplacers} and lets this service do the replacement.
 */
public interface ModelReferenceService {

    /**
     * Where an extension keeps models.
     *
     * @param keys      the names of its objects in the attributes ({@code getAttributes()}) of the user settings, the books and the folders
     * @param fields    the names of the members in those objects, at any depth, that hold the uuid or the id of a model
     * @param inherited the keys of its {@code InheritedSetting}s that hold the uuid of a model
     */
    record Places(Set<String> keys, Set<String> fields, Set<String> inherited) {

        /** Places without inherited settings. */
        public Places(Set<String> keys, Set<String> fields) {
            this(keys, fields, Set.of());
        }
    }

    /**
     * Replaces the model in the places, in the user settings, in every book (the working copies of the agents too) and in every folder of
     * the current user. The dates of the last change stay. A book an agent works on that would have to be changed is refused with a
     * {@code LockedException}.
     *
     * @return how many references were replaced
     */
    int replace(ModelReplacement replacement, Places places) throws Exception;

    /** The books of the current user with the working copies of the agents, loaded once for the replacement. */
    List<Manuscript> books(ModelReplacement replacement) throws Exception;

    /** Saves a book in which a model was replaced: its date stays, a book an agent works on is refused. */
    void saveBook(Manuscript book) throws Exception;
}
