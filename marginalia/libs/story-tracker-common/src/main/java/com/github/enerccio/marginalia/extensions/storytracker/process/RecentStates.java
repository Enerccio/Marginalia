package com.github.enerccio.marginalia.extensions.storytracker.process;

import com.google.gson.JsonElement;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiPredicate;

/**
 * The temporary buffer of a tracker: the states around its latest steps in the books (a run, the tidy after it, parts read without the
 * model), so that a part that is generated again can be undone exactly, the tidy and the log with it. In memory only: without it (after
 * a restart, or when the author changed something since) the tracker takes back what it noted as read from the part, see
 * {@link TrackerProgress#rewind}.
 * <p>
 * The steps of a book are a chain: each starts from the state the one before it left. A state that something else changed in between
 * starts a new chain.
 */
final class RecentStates {

    /** A run and its tidy, and the same of the part before. */
    static final int KEEP_STEPS = 4;
    private static final int KEEP_BOOKS = 20;

    /** One step: the state it found and the state it left. */
    record Step(JsonElement before, JsonElement after) {
    }

    /**
     * What was undone for a generation that replaces a part, to put it back when no new text comes.
     *
     * @param part   the part that is replaced
     * @param state  the state before it was undone
     * @param undone the state after
     * @param steps  the steps of the book before it was undone
     */
    record Undone(Part part, JsonElement state, JsonElement undone, List<Step> steps) {
    }

    private final Map<String, List<Step>> steps = lru();
    private final Map<String, Undone> undone = lru();

    /** The steps of the book, oldest first. */
    synchronized List<Step> steps(String book) {
        return steps.getOrDefault(book, List.of());
    }

    synchronized void setSteps(String book, List<Step> chain) {
        steps.put(book, List.copyOf(chain));
    }

    /** @param same whether two states are the same as far as the tracker followed the story */
    synchronized void add(String book, Step step, BiPredicate<JsonElement, JsonElement> same) {
        List<Step> chain = new ArrayList<>(steps(book));
        if (!chain.isEmpty() && !same.test(chain.getLast().after(), step.before())) {
            chain.clear();
        }
        chain.add(step);
        while (chain.size() > KEEP_STEPS) {
            chain.removeFirst();
        }
        setSteps(book, chain);
    }

    synchronized void setUndone(String book, Undone value) {
        undone.put(book, value);
    }

    /** What was undone in the book, removed; {@code null} when nothing was. */
    synchronized Undone takeUndone(String book) {
        return undone.remove(book);
    }

    private static <V> Map<String, V> lru() {
        return new LinkedHashMap<>(16, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<String, V> eldest) {
                return size() > KEEP_BOOKS;
            }
        };
    }
}
