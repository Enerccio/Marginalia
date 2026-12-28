package com.github.enerccio.marginalia.domain.components;

import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.List;

/**
 * The lorebook entries a generation put into its prompt, kept with the prompt of the part
 * ({@code MessagePrompt#getLoreUsage()}). Only the entries that were used are listed: the ones that were left out are the
 * entries of the lorebooks minus these, and why an entry is not used now is answered by the activation preview. An empty
 * list means the lorebook was scanned and nothing was used; {@code null} on the prompt means it was not recorded (the part
 * was made before this, or the book has no lorebook).
 */
public class LoreUsage {

    private static final Gson GSON = new Gson();

    private List<Used> entries = new ArrayList<>();

    /**
     * One entry that was used.
     *
     * @param entry  the uuid of the entry (the id of a restored book differs, the uuid is kept)
     * @param tokens the tokens of the text it added to the prompt, as the model of the book counts them, and of the images it
     *               sent (each image with the first entry that shows it)
     * @param depth  0 when the prompt activated it, n when the content of the entries of the pass n - 1 did (scan depth)
     * @param brief  the prompt had only the short version of the entry
     * @param opened the tokens of the content when the model opened the entry it had in short, 0 when it did not
     */
    public record Used(String entry, long tokens, int depth, boolean brief, long opened) {

        public Used(String entry, long tokens, int depth) {
            this(entry, tokens, depth, false, 0);
        }
    }

    public List<Used> getEntries() {
        return entries;
    }

    public void setEntries(List<Used> entries) {
        this.entries = entries == null ? new ArrayList<>() : entries;
    }

    public void add(String entry, long tokens, int depth) {
        entries.add(new Used(entry, tokens, depth));
    }

    public void add(String entry, long tokens, int depth, boolean brief) {
        entries.add(new Used(entry, tokens, depth, brief, 0));
    }

    /**
     * Notes that the model opened the entry it had in short.
     *
     * @param tokens the tokens of the content it got
     */
    public void open(String entry, long tokens) {
        entries.replaceAll(used -> used.brief() && used.entry().equals(entry)
                ? new Used(entry, used.tokens(), used.depth(), true, Math.max(1, tokens)) : used);
    }

    /**
     * @return the tokens of all the entries in the prompt, without the contents the model opened
     */
    public long totalTokens() {
        long sum = 0;
        for (Used used : entries) {
            sum += used.tokens();
        }
        return sum;
    }

    /**
     * @return json for storing, never null
     */
    public String toJson() {
        return GSON.toJson(this);
    }

    /**
     * @return parsed usage, null for null, blank or malformed input (a part whose lore was not recorded)
     */
    public static LoreUsage fromJson(String json) {
        if (json == null || json.isBlank()) {
            return null;
        }
        try {
            return GSON.fromJson(json, LoreUsage.class);
        } catch (RuntimeException e) {
            return null;
        }
    }
}
