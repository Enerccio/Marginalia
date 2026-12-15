package com.github.enerccio.marginalia.extensions.storynotes.service;

import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.model.impl.Page;
import com.github.enerccio.marginalia.domain.service.ManuscriptService;
import com.github.enerccio.marginalia.domain.service.PageService;
import com.github.enerccio.marginalia.domain.service.pages.PageTexts;
import com.github.enerccio.marginalia.extensions.storynotes.model.NoteBook;
import com.github.enerccio.marginalia.extensions.storynotes.model.NotePage;
import com.github.enerccio.marginalia.extensions.storynotes.model.StoryNotesData;
import com.google.gson.Gson;

import static com.github.enerccio.marginalia.extensions.storynotes.StoryNotesLocalization.NOTES;
import static com.github.enerccio.marginalia.extensions.storynotes.StoryNotesLocalization.T;
import com.google.gson.JsonObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * The notes of a book: the pages of the application ({@link PageService}) in the namespace of the book (its uuid), which
 * the Notes tab shows with the application's page browser. The commands work on them as a {@link NoteBook}: {@link #update}
 * reads the pages, lets the change work on the book of notes and stores what it changed, under a lock per book, so two
 * commands do not overwrite each other.
 * <p>
 * Before the pages of the application existed the notes were kept in the attributes of the book
 * ({@link StoryNotesData#KEY}); the first time the notes of such a book are needed they become pages ({@link #convert})
 * and the attribute is removed.
 */
@Configurable
public class StoryNotesService {

    @Autowired
    private ManuscriptService manuscriptService;

    @Autowired
    private PageService pageService;

    private final Gson gson = new Gson();

    private final Map<String, Object> locks = new ConcurrentHashMap<>();

    /** A change of the pages; it may throw, nothing is stored then. */
    @FunctionalInterface
    public interface Change<T> {
        T apply(NoteBook book) throws Exception;
    }

    /** The namespace of the pages of the book. */
    public static String namespace(Manuscript manuscript) {
        return manuscript.getUuid();
    }

    private Object lock(Manuscript manuscript) {
        return locks.computeIfAbsent(namespace(manuscript), _ -> new Object());
    }

    /**
     * Tells {@code listener} whenever pages of the book are stored, from the thread of the caller.
     *
     * @return what removes the listener
     */
    public Runnable onChange(Manuscript manuscript, Runnable listener) {
        return pageService.onChange(namespace(manuscript), listener);
    }

    /** Tells the views of the book that its pages were stored. */
    public void changed(Manuscript manuscript) {
        pageService.changed(namespace(manuscript));
    }

    // --- the notes kept in the attributes of the book before ---

    /**
     * Turns the notes the book keeps in its attributes into pages of the book and removes them from the attributes; nothing
     * when there are none; the main page of the book gets a list of links to them. A title that can't name a page (or is taken) gets a free one; the pages get uuids of their own (a copy or an
     * import of the book carries the same notes).
     *
     * @return whether there were notes to turn
     */
    public boolean convert(Manuscript manuscript) throws Exception {
        Manuscript stored = manuscriptService.find(manuscript);
        if (stored == null || stored.getAttributes() == null || !stored.getAttributes().has(StoryNotesData.KEY)) {
            return false;
        }
        synchronized (lock(manuscript)) {
            boolean[] converted = {false};
            manuscriptService.update(manuscript, current -> {
                JsonObject attrs = current.getAttributes();
                if (attrs == null || !attrs.has(StoryNotesData.KEY)) {
                    return;
                }
                StoryNotesData data = gson.fromJson(attrs.get(StoryNotesData.KEY), StoryNotesData.class);
                NoteBook book = new NoteBook(data);
                int index = 0;
                List<String> titles = new java.util.ArrayList<>();
                for (NotePage note : book.sorted()) {
                    index++;
                    Page page = new Page();
                    page.setObjectUuid(namespace(manuscript));
                    page.setTitle(freeTitle(manuscript, note.getTitle(), index));
                    page.setContent(note.getContent());
                    page.setTags(note.getTags());
                    page.setAiVisible(note.isAiVisible());
                    page.setChangedByCommand(note.isChangedByCommand());
                    titles.add(pageService.save(page).getTitle());
                }
                // the main page of the book links to them, so they can be browsed from it
                if (!titles.isEmpty()) {
                    Page root = pageService.root(namespace(manuscript), T.localized(NOTES));
                    String links = titles.stream().filter(t -> !t.equalsIgnoreCase(root.getTitle()))
                            .map(t -> "- [[" + t + "]]").collect(Collectors.joining("\n"));
                    if (!links.isEmpty()) {
                        root.setContent(root.getContent().isBlank() ? links : root.getContent().stripTrailing() + "\n\n" + links);
                        pageService.save(root);
                    }
                }
                attrs.remove(StoryNotesData.KEY);
                converted[0] = true;
            });
            return converted[0];
        }
    }

    private String freeTitle(Manuscript manuscript, String title, int index) throws Exception {
        String base;
        try {
            base = PageTexts.cleanTitle(title);
        } catch (IllegalArgumentException e) {
            base = "Note " + index;
        }
        String candidate = base;
        for (int n = 2; pageService.byTitle(namespace(manuscript), candidate) != null; n++) {
            candidate = base + " (" + n + ")";
        }
        return candidate;
    }

    // --- reading and changing ---

    /** The pages of the book as they are stored now. */
    public NoteBook load(Manuscript manuscript) throws Exception {
        return read(manuscript);
    }

    /** The pages of the book as they are stored now (converted first when the book still has the notes of before). */
    public NoteBook read(Manuscript manuscript) throws Exception {
        convert(manuscript);
        NoteBook book = new NoteBook();
        for (Page page : pageService.all(namespace(manuscript))) {
            book.put(toNote(page));
        }
        return book;
    }

    private static NotePage toNote(Page page) {
        NotePage note = new NotePage();
        note.setUuid(page.getUuid());
        note.setTitle(page.getTitle());
        note.setContent(page.getContent());
        note.setTags(page.getTags());
        note.setAiVisible(page.isAiVisible());
        note.setChangedByCommand(page.isChangedByCommand());
        if (page.getCreation() != null) {
            note.setCreated(page.getCreation().getTime());
        }
        if (page.getModification() != null) {
            note.setModified(page.getModification().getTime());
        }
        return note;
    }

    /**
     * Applies the change to the pages as they are stored now and stores the pages it added, changed or removed.
     *
     * @return what the change returns
     */
    public <T> T update(Manuscript manuscript, Change<T> change) throws Exception {
        synchronized (lock(manuscript)) {
            NoteBook book = read(manuscript);
            Map<String, NotePage> before = new HashMap<>();
            book.sorted().forEach(p -> before.put(p.getUuid(), p.copy()));
            T result = change.apply(book);

            Map<String, NotePage> after = book.sorted().stream().collect(Collectors.toMap(NotePage::getUuid, p -> p));
            for (NotePage removed : before.values()) {
                if (!after.containsKey(removed.getUuid())) {
                    Page page = pageService.findForUser(removed.getUuid());
                    if (page != null) {
                        pageService.deletePage(page);
                    }
                }
            }
            // the renames first: they change the links in every page, the text of the pages is compared afterwards
            for (NotePage note : after.values()) {
                NotePage old = before.get(note.getUuid());
                if (old != null && !old.getTitle().equals(note.getTitle())) {
                    Page page = pageService.findForUser(note.getUuid());
                    if (page != null) {
                        pageService.rename(page, note.getTitle());
                    }
                }
            }
            for (NotePage note : after.values()) {
                Page page = pageService.findForUser(note.getUuid());
                if (page == null) {
                    page = new Page();
                    page.setUuid(note.getUuid());
                    page.setObjectUuid(namespace(manuscript));
                } else if (page.getTitle().equals(note.getTitle()) && page.getContent().equals(note.getContent())
                        && Objects.equals(page.getTags(), note.getTags()) && page.isAiVisible() == note.isAiVisible()
                        && page.isChangedByCommand() == note.isChangedByCommand()) {
                    continue;
                }
                page.setTitle(note.getTitle());
                page.setContent(note.getContent());
                page.setTags(note.getTags());
                page.setAiVisible(note.isAiVisible());
                page.setChangedByCommand(note.isChangedByCommand());
                pageService.save(page);
            }
            return result;
        }
    }

    // --- the pages as text for the assistants ---

    /**
     * The titles of the pages the assistants may see, with the tags and the first line, empty when there are none.
     */
    public static String indexText(NoteBook book) {
        List<NotePage> pages = book.visible().stream().filter(p -> !p.getTitle().isBlank()).toList();
        if (pages.isEmpty()) {
            return "";
        }
        StringBuilder text = new StringBuilder("Notes of the author (title, tags, first line):");
        for (NotePage page : pages) {
            text.append("\n- ").append(page.getTitle().strip());
            if (!page.getTags().isEmpty()) {
                text.append(" [").append(String.join(", ", page.getTags())).append(']');
            }
            String line = NoteBook.firstLine(page.getContent(), 100);
            if (!line.isEmpty()) {
                text.append(": ").append(line);
            }
        }
        return text.toString();
    }

    /**
     * The pages the assistants may see with their whole text, empty when there are none.
     */
    public static String fullText(NoteBook book) {
        return book.visible().stream().filter(p -> !p.getTitle().isBlank()).map(StoryNotesService::pageText)
                .collect(Collectors.joining("\n\n"));
    }

    /** One page as the model reads it: its title, the tags and the text. */
    public static String pageText(NotePage page) {
        StringBuilder text = new StringBuilder("## ").append(page.getTitle().strip());
        if (!page.getTags().isEmpty()) {
            text.append("\nTags: ").append(String.join(", ", page.getTags()));
        }
        if (!page.getContent().isBlank()) {
            text.append("\n\n").append(page.getContent().strip());
        }
        return text.toString();
    }
}
