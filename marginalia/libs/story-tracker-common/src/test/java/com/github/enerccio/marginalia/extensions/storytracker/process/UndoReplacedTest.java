package com.github.enerccio.marginalia.extensions.storytracker.process;

import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.extensions.storytracker.checkpoint.Checkpoint;
import com.github.enerccio.marginalia.extensions.storytracker.log.TrackerChangeLog;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** What a regenerate or a swipe undoes before its prompt is built, and when it is put back. */
class UndoReplacedTest {

    private static final Gson GSON = new Gson();

    /** A tracker whose notes are "part:text"; a tidy merges them into notes without a part, which a rewind can't take back. */
    static final class Notes implements TrackerProgress {
        String setup = "";
        String start;
        String cursor;
        List<ProcessedPart> processed = new ArrayList<>();
        List<String> notes = new ArrayList<>();

        @Override
        public String getStartMessage() {
            return start;
        }

        @Override
        public void setStartMessage(String startMessage) {
            this.start = startMessage;
        }

        @Override
        public String getCursor() {
            return cursor;
        }

        @Override
        public void setCursor(String cursor) {
            this.cursor = cursor;
        }

        @Override
        public List<ProcessedPart> getProcessed() {
            return processed;
        }

        @Override
        public int rewind(Predicate<String> dropped) {
            int before = notes.size();
            notes.removeIf(n -> n.contains(":") && dropped.test(n.substring(0, n.indexOf(':'))));
            return before - notes.size();
        }

        @Override
        public void read(Part part, Collection<String> separators) {
            notes.add(part.uuid() + ":" + part.text());
        }
    }

    static final class Store implements TrackerStore<Notes> {
        JsonElement stored = GSON.toJsonTree(new Notes());

        @Override
        public Notes load(Manuscript manuscript) {
            return GSON.fromJson(stored, Notes.class);
        }

        @Override
        public void save(Manuscript manuscript, Notes state) {
            stored = toJson(state);
        }

        @Override
        public void changed(Manuscript manuscript) {
        }

        @Override
        public JsonElement toJson(Notes state) {
            return GSON.toJsonTree(state);
        }

        @Override
        public Notes restored(Notes current, JsonElement checkpoint) {
            Notes state = GSON.fromJson(checkpoint, Notes.class);
            state.setup = current.setup;
            state.start = current.start;
            return state;
        }
    }

    static final class Process extends TrackerProcess<Notes> {
        List<Part> branch = new ArrayList<>();

        Process(Store store) {
            super(store, "notes");
        }

        @Override
        protected Collection<String> separators(Notes state) {
            return List.of();
        }

        @Override
        protected int partsPerRun(Notes state) {
            return 1;
        }

        @Override
        protected TrackerChangeLog.Outcome revert(Notes state, String entryId) {
            return TrackerChangeLog.Outcome.UNKNOWN;
        }

        @Override
        public List<Part> branch(Manuscript manuscript) {
            return branch;
        }
    }

    private final Manuscript book = new Manuscript();
    private final Store store = new Store();
    private final Process process = new Process(store);

    @BeforeEach
    void story() throws Exception {
        book.setUuid("book");
        process.branch = parts("a", "b");
        read(1);
        read(1);
        assertEquals(List.of("a:text of a", "b:text of b"), notes());
    }

    private static List<Part> parts(String... uuids) {
        List<Part> parts = new ArrayList<>();
        for (String uuid : uuids) {
            parts.add(new Part(uuid, "", "text of " + uuid));
        }
        return parts;
    }

    private void read(int max) throws Exception {
        process.process(book, true, null, max);
    }

    private List<String> notes() {
        return store.load(book).notes;
    }

    private void edit(Consumer<Notes> change) {
        Notes state = store.load(book);
        change.accept(state);
        store.save(book, state);
    }

    /** All the notes become one without a part. */
    private void tidy() {
        Notes state = store.load(book);
        TrackerProcess.Before before = process.before(state);
        state.notes = new ArrayList<>(List.of("merged"));
        store.save(book, state);
        process.checkpoint(book, before, Checkpoint.Kind.TIDY, 1, 2, false);
    }

    @Test
    void undoesThePartBeforeThePrompt() throws Exception {
        assertTrue(process.undoReplaced(book, "b"));
        assertEquals(List.of("a:text of a"), notes());
        assertEquals("a", store.load(book).cursor);
    }

    @Test
    void undoesTheTidyAfterThePartToo() throws Exception {
        tidy();
        assertTrue(process.undoReplaced(book, "b"));
        assertEquals(List.of("a:text of a"), notes());
    }

    @Test
    void aPartThatWasNotReadUndoesNothing() throws Exception {
        process.branch = parts("a", "b", "c");
        JsonElement before = store.stored;
        assertFalse(process.undoReplaced(book, "c"));
        assertFalse(process.undoReplaced(book, "elsewhere"));
        assertEquals(before, store.stored);
    }

    @Test
    void whatTheAuthorChangedSinceStays() throws Exception {
        edit(s -> s.notes.add("by hand"));
        assertTrue(process.undoReplaced(book, "b"));
        assertEquals(List.of("a:text of a", "by hand"), notes());
    }

    @Test
    void aChangedSettingStaysAndDoesNotMatter() throws Exception {
        tidy();
        edit(s -> s.setup = "changed");
        assertTrue(process.undoReplaced(book, "b"));
        assertEquals(List.of("a:text of a"), notes());
        assertEquals("changed", store.load(book).setup);
    }

    @Test
    void theEarlierPartsOfTheSameRunStay() throws Exception {
        process.branch = parts("a", "b", "c", "d");
        read(2);
        tidy();
        assertTrue(process.undoReplaced(book, "d"));
        assertEquals(List.of("a:text of a", "b:text of b", "c:text of c"), notes());
        assertEquals("c", store.load(book).cursor);
    }

    @Test
    void anEarlierPartUndoesTheLaterOnesToo() throws Exception {
        process.branch = parts("a", "b", "c");
        read(1);
        assertTrue(process.undoReplaced(book, "b"));
        assertEquals(List.of("a:text of a"), notes());
    }

    @Test
    void theFirstPartLeavesNothing() throws Exception {
        assertTrue(process.undoReplaced(book, "a"));
        assertEquals(List.of(), notes());
        assertNull(store.load(book).cursor);
    }

    @Test
    void theOldTextThatStaysGetsItsStateBack() throws Exception {
        tidy();
        JsonElement before = store.stored;
        process.undoReplaced(book, "b");
        assertTrue(process.putBack(book, "b"));
        assertEquals(before, store.stored);
        // and it can be undone as exactly as before
        process.undoReplaced(book, "b");
        assertEquals(List.of("a:text of a"), notes());
    }

    @Test
    void aNewTextIsReadFresh() throws Exception {
        process.undoReplaced(book, "b");
        process.branch = new ArrayList<>(List.of(process.branch.getFirst(), new Part("b", "", "new")));
        assertFalse(process.putBack(book, "b"));
        read(1);
        assertEquals(List.of("a:text of a", "b:new"), notes());
        // once more
        process.undoReplaced(book, "b");
        assertEquals(List.of("a:text of a"), notes());
    }

    @Test
    void aSwipeLeavesItUndone() throws Exception {
        process.undoReplaced(book, "b");
        process.branch = parts("a", "b2");
        assertFalse(process.putBack(book, "b"));
        assertEquals(List.of("a:text of a"), notes());
    }

    @Test
    void whatChangedDuringTheGenerationIsNotOverwritten() throws Exception {
        process.undoReplaced(book, "b");
        edit(s -> s.notes.add("by hand"));
        assertFalse(process.putBack(book, "b"));
        assertEquals(List.of("a:text of a", "by hand"), notes());
    }
}
