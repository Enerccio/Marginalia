package com.github.enerccio.marginalia.domain.repository;

import com.github.enerccio.llm.commons.domain.security.model.User;
import com.github.enerccio.llm.commons.domain.repository.ExtendableRepository;
import com.github.enerccio.marginalia.domain.model.impl.Page;

import java.util.List;

/**
 * The pages of the notes ({@link Page}). A namespace is the object uuid of the pages, {@code null} for the global notes.
 * Every query returns only the pages of the user that are not deleted.
 */
public interface PageRepository extends ExtendableRepository<Page> {

    /** The id and the title of every page of the namespace ({@code Object[]{Long, String}}), for the checks of the titles. */
    List<Object[]> findTitles(String namespace, User user) throws Exception;

    /** The pages of the namespace ordered by title (ignoring the case of A-Z), {@code limit} of them from {@code offset}. */
    List<Page> findInNamespace(String namespace, int offset, int limit, User user) throws Exception;

    /** All pages of the namespace, ordered by title. */
    List<Page> findAllInNamespace(String namespace, User user) throws Exception;

    long countInNamespace(String namespace, User user) throws Exception;

    /** The root page of the namespace, {@code null} when it has none yet. */
    Page findRoot(String namespace, User user) throws Exception;

    /**
     * The pages whose {@code _fulltext} (title and text) has every word of the search, ordered by title, at most {@code limit}.
     *
     * @param likePatterns see {@link com.github.enerccio.marginalia.domain.service.search.FulltextQuery#likePatterns()}
     * @param namespaces   only the pages of these namespaces, {@code null} for all of them; a {@code null} in the list is the
     *                     global notes
     */
    List<Page> search(List<List<String>> likePatterns, List<String> namespaces, int limit, User user) throws Exception;

    /** The namespaces the user has pages in, the global notes as {@code null}. */
    List<String> findNamespaces(User user) throws Exception;

    /** Removes the pages of the books from the database for good (the cleanup purges the books). */
    int purgeBookPages(List<Long> manuscriptIds) throws Exception;
}
