package com.github.enerccio.marginalia.extensions.loreupdater.service;

import com.github.enerccio.llm.commons.domain.service.structured.StructuredOutputs;

import java.util.ArrayList;
import java.util.List;

/**
 * The request that asks the model which entries the story changed: the entries as they hold before the parts (each between
 * {@code <entry>} tags with a short id, so the entry's own markdown is not taken for the request's), the parts with their numbers
 * on the branch, and the schema of the answer.
 */
public final class UpdatePrompt {

    /** The built-in system message. */
    public static final String DEFAULT_SYSTEM = """
            You keep the lore entries of a story up to date. You get the lore entries as they are now and the parts of the story \
            that follow. For each entry, decide whether the parts change what it says: a fact that is no longer true, or a lasting \
            new fact about its subject (a character lost an arm, a city fell, a secret became known to everyone).

            Do not change an entry for what lasts only a scene (clothes, mood, where someone stands, what someone carries) and do not \
            add a summary of the plot. An entry the parts do not touch stays as it is: leave it out of the answer.

            When an entry changes, write its whole new text in the same style: the same form (headings, lists, paragraphs), the same \
            tone, person and tense, about the same length. Keep every sentence that is still true word for word and change only \
            what the story changed. Template macros in the text ({{...}}) stay as they are.

            Check every entry, also those that only mention what changed: a city that names its ruler, a character whose \
            relation to someone changed.

            Each entry of the request is between <entry id="..." name="..."> and </entry>; its text is what is between the \
            tags, and the new text replaces all of it (without the tags).""";

    /** An entry in the request. */
    public record Entry(String id, String uuid, String name, String text) {
    }

    /** A part in the request, with its number on the branch. */
    public record Part(int number, String uuid, String text) {
    }

    private UpdatePrompt() {
    }

    /** The heading of an entry in the request, when the model copies it into the text. */
    private static final java.util.regex.Pattern HEADING = java.util.regex.Pattern.compile(
            "^\\s*(#+\\s*\\[e\\d+\\][^\\n]*|<entry\\b[^>]*>)(\\n|$)");
    private static final java.util.regex.Pattern CLOSING = java.util.regex.Pattern.compile("\\s*</entry>\\s*$");

    /** The text of an answer without the heading of the request the model may have copied in front of it. */
    public static String clean(String text) {
        return text == null ? null : CLOSING.matcher(HEADING.matcher(text).replaceFirst("")).replaceFirst("").strip();
    }

    /** The ids of the entries: e1, e2... in the order given. */
    public static List<Entry> number(List<Entry> entries) {
        List<Entry> numbered = new ArrayList<>();
        for (int i = 0; i < entries.size(); i++) {
            Entry entry = entries.get(i);
            numbered.add(new Entry("e" + (i + 1), entry.uuid(), entry.name(), entry.text()));
        }
        return numbered;
    }

    /** The system message with the schema of the answer after it. */
    public static String system(String instructions) {
        return instructions.strip() + "\n\nAnswer with one JSON object that follows this JSON schema, and nothing else:\n"
                + StructuredOutputs.schemaOf(UpdateAnswer.class).toPrettyString();
    }

    private static String attribute(String value) {
        return value == null ? "" : value.replace("&", "&amp;").replace("\"", "&quot;").replace("<", "&lt;");
    }

    /** The user message: the entries, then the parts. */
    public static String user(List<Entry> entries, List<Part> parts) {
        StringBuilder text = new StringBuilder("# Lore entries\n");
        for (Entry entry : entries) {
            text.append("\n<entry id=\"").append(entry.id()).append("\" name=\"").append(attribute(entry.name())).append("\">\n")
                    .append(entry.text() == null ? "" : entry.text().strip()).append("\n</entry>\n");
        }
        text.append("\n# The story\n");
        for (Part part : parts) {
            text.append("\n## Part ").append(part.number()).append("\n").append(part.text() == null ? "" : part.text().strip()).append("\n");
        }
        return text.toString();
    }
}
