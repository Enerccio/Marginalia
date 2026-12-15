package com.github.enerccio.marginalia.domain.service;

import com.github.enerccio.llm.commons.domain.model.impl.Resource;
import com.github.enerccio.llm.commons.domain.service.ExtendableService;
import com.github.enerccio.marginalia.domain.model.impl.Page;
import com.github.enerccio.marginalia.domain.repository.PageRepository;
import com.github.enerccio.marginalia.domain.service.pages.PageLinks;

import java.util.Collection;
import java.util.List;

/**
 * The notes of the user: pages ({@link Page}) in namespaces, a namespace is the uuid of the object the pages belong to,
 * {@code null} for the global notes. The global notes are reached from anywhere (the notes drawer); the notes of a book
 * are kept by the Story Notes extension; an extension can keep pages for any object of its own.
 * <p>
 * {@link #save} checks the page: a title is required, unique in the namespace (ignoring the case), and a link can name it
 * (no brackets, bar or line break, {@link PageLinks}); the text, the tags are limited ({@code PageTexts}). It throws
 * {@link IllegalArgumentException} for a value that can't be right and {@link IllegalStateException} for a title that is
 * taken. Views that show pages are told when a namespace changed ({@link #onChange}).
 */
public interface PageService extends ExtendableService<Page, PageRepository> {

    /**
     * The root page of the namespace, created (empty, with {@code titleIfNew}, or a free variant of it) when the namespace has
     * none yet.
     */
    Page root(String namespace, String titleIfNew) throws Exception;

    /** The root page of the namespace, {@code null} when it has none. */
    Page findRoot(String namespace) throws Exception;

    /** The page of the namespace with the title (ignoring the case and the spaces around it), {@code null} when none has it. */
    Page byTitle(String namespace, String title) throws Exception;

    /** The page a link leads to, {@code null} when it does not exist. */
    Page resolve(PageLinks.Target target) throws Exception;

    /** The pages of the namespace by title, {@code limit} of them from {@code offset}. */
    List<Page> list(String namespace, int offset, int limit) throws Exception;

    /** All pages of the namespace by title. */
    List<Page> all(String namespace) throws Exception;

    long count(String namespace) throws Exception;

    /**
     * The pages that have every word of the query in their title or text ({@code FulltextQuery}: words in any order,
     * {@code "a phrase"}, {@code *} for any characters), by title, at most {@code limit}.
     *
     * @param namespaces the namespaces searched, {@code null} for every namespace of the user
     */
    List<Page> search(String query, List<String> namespaces, int limit) throws Exception;

    /** The pages that link to the page, of its namespace and of the others, by title; the page itself is not one of them. */
    List<Page> backlinks(Page page) throws Exception;

    /**
     * A new page of the namespace.
     *
     * @param tags may be {@code null}
     */
    Page create(String namespace, String title, String content, List<String> tags, boolean aiVisible) throws Exception;

    /**
     * Gives the page a new title and changes the links to its old title in every page of the user, in one transaction.
     *
     * @return the other pages whose text changed
     */
    List<Page> rename(Page page, String newTitle) throws Exception;

    /** Deletes the page; the root page of a namespace can't be deleted ({@link IllegalStateException}). */
    void deletePage(Page page) throws Exception;

    /** Deletes every page of the namespace (the object is gone). */
    void deleteNamespace(String namespace) throws Exception;

    /** Copies the pages of a namespace into another one (a copy of a book), the links of the copies follow it. */
    void copyNamespace(String from, String to) throws Exception;

    /**
     * The pages of the namespace as JSON (for the backup of a book): title, root, text, tags, visibility, attributes.
     */
    com.google.gson.JsonArray exportNamespace(String namespace) throws Exception;

    /**
     * Replaces the pages of the namespace with the pages of {@link #exportNamespace} (a backup of a book); the links that
     * named the namespace the pages were exported from ({@code oldNamespace}, may be {@code null}) name this one.
     * Entries that can't be pages are left out.
     */
    void importNamespace(String namespace, com.google.gson.JsonArray pages, String oldNamespace) throws Exception;

    /**
     * What the namespace is called for the user: the name of the book, {@code null} for the global notes and for an object
     * that is not a book of the user.
     */
    String namespaceName(String namespace) throws Exception;

    /**
     * Tells {@code listener} whenever pages of the namespace are stored, from the thread of the caller. For a view that shows
     * the pages and has to read them again when another view or a command changed them.
     *
     * @return what removes the listener
     */
    Runnable onChange(String namespace, Runnable listener);

    /** Tells the views of the namespace that its pages changed. */
    void changed(String namespace);

    /**
     * Stores an uploaded image for a page of the current user: an image resource, linked to the page when it is saved already.
     * It belongs to the page once its uuid is in {@link Page#getImages()} of the saved page (saving a page links its images).
     *
     * @param page the page, {@code null} for one that is not saved yet
     * @throws IllegalArgumentException if the content is not a supported image or too large
     */
    Resource uploadImage(Page page, String fileName, byte[] content) throws Exception;

    /**
     * Deletes the images (soft, the cleanup purges them) that the page no longer lists and whose text does not show: what the author
     * removed in the editor, or uploaded and did not keep. An image the page still lists or shows stays.
     *
     * @param page the page as it is now, {@code null} when it was never saved
     */
    void dropImages(Page page, Collection<String> uuids) throws Exception;

    /** What a suggestion of {@link #suggestLinks} puts into the text. */
    enum LinkKind {
        /** A page: the insert completes the link ({@code Title]]}, with the prefix of its namespace). */
        PAGE,
        /** The global notes: the insert is the prefix {@code global:}, a page of them comes next. */
        GLOBAL,
        /** A book: the insert is its uuid as the prefix ({@code <uuid>:}), a page of its notes comes next. */
        BOOK
    }

    /**
     * A suggestion for a link being typed.
     *
     * @param label  the title of the page or the name of the book (empty for {@link LinkKind#GLOBAL})
     * @param detail where the page is (the name of its book) or the folders of the book ({@code A / B}), may be {@code null}
     * @param insert the text that replaces what was typed after {@code [[}
     */
    record LinkSuggestion(LinkKind kind, String label, String detail, String insert) {
    }

    /**
     * Suggestions for a link being written in a page of the namespace: {@code query} is what was typed after {@code [[}. The
     * pages of the namespace whose title has the query (those that start with it first), or, after a prefix
     * ({@code global:}, {@code <uuid>:}), the pages of that namespace; without a prefix also the global notes and the books
     * whose name has the query. Nothing once the query has a bar (the shown text of the link follows).
     */
    List<LinkSuggestion> suggestLinks(String namespace, String query, int limit) throws Exception;
}
