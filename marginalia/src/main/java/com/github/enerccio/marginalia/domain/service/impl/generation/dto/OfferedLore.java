package com.github.enerccio.marginalia.domain.service.impl.generation.dto;

import java.util.*;

/**
 * The lore entries a prompt has only in short, with the content the model gets when it opens them ({@code open_lore}). The
 * content is rendered with the prompt, so opening one reads no database. The functions of a request run on their own threads:
 * the methods are synchronized.
 */
public final class OfferedLore {

    /** The name of the function that opens an entry. */
    public static final String FUNCTION = "open_lore";

    /**
     * An entry of the prompt.
     *
     * @param entry  the uuid of the entry
     * @param label  its name in the prompt, no other offer has it
     * @param text   the content
     * @param tokens the tokens of the content
     */
    public record Offer(String entry, String label, String text, long tokens) {
    }

    private final Map<String, Offer> offers = new LinkedHashMap<>();
    private final Set<String> opened = new LinkedHashSet<>();

    /**
     * Offers the content of an entry.
     *
     * @return the offer, with the label the prompt has to use
     */
    public synchronized Offer offer(String entry, String name, String text, long tokens) {
        String base = name == null || name.isBlank() ? "?" : name.strip().replaceAll("\\s+", " ");
        String label = base;
        for (int i = 2; offers.containsKey(key(label)); i++) {
            label = base + " (" + i + ")";
        }
        Offer offer = new Offer(entry, label, text, tokens);
        offers.put(key(label), offer);
        return offer;
    }

    /**
     * The short version as the prompt has it, under the line that names the entry.
     */
    public static String block(String label, String shortVersion) {
        return "[" + label + " - short version, " + FUNCTION + " gives the full entry]\n" + shortVersion;
    }

    public synchronized boolean isEmpty() {
        return offers.isEmpty();
    }

    /** The tokens of the contents of all the offers. */
    public synchronized long totalTokens() {
        return offers.values().stream().mapToLong(Offer::tokens).sum();
    }

    /** The entries the model opened, in the order it did. */
    public synchronized List<Offer> opened() {
        return opened.stream().map(offers::get).toList();
    }

    /**
     * The answer to a call: the contents of the named entries. A name that is not offered is answered with the names that are.
     */
    public synchronized String open(Collection<String> names) {
        StringBuilder answer = new StringBuilder();
        List<String> unknown = new ArrayList<>();
        Set<String> given = new HashSet<>();
        for (String name : names == null ? List.<String>of() : names) {
            Offer offer = find(name);
            if (offer == null) {
                unknown.add(String.valueOf(name));
            } else if (given.add(key(offer.label()))) {
                opened.add(key(offer.label()));
                answer.append("[").append(offer.label()).append(" - full entry]\n").append(offer.text()).append("\n\n");
            }
        }
        if (!unknown.isEmpty() || given.isEmpty()) {
            if (!unknown.isEmpty()) {
                answer.append("No short entry is named ").append(String.join(", ", unknown)).append(". ");
            }
            answer.append("The entries that can be opened: ")
                    .append(String.join("; ", offers.values().stream().map(Offer::label).toList())).append(".\n\n");
        }
        return answer.append("Now write the whole part from its beginning; nothing you wrote before this call is kept. "
                + "Do not mention the entries or this call.").toString();
    }

    private Offer find(String name) {
        if (name == null || name.isBlank()) {
            return null;
        }
        Offer exact = offers.get(key(name));
        if (exact != null) {
            return exact;
        }
        // "Mara" for "Mara Venn", when no other entry has it
        String part = key(name);
        List<Offer> similar = offers.entrySet().stream().filter(e -> e.getKey().contains(part)).map(Map.Entry::getValue).toList();
        return similar.size() == 1 ? similar.getFirst() : null;
    }

    private static String key(String label) {
        return label.strip().replaceAll("\\s+", " ").toLowerCase(Locale.ROOT);
    }
}
