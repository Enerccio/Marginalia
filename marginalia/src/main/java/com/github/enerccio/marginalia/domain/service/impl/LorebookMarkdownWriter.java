package com.github.enerccio.marginalia.domain.service.impl;

import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.collections.FilteringMode;
import com.github.enerccio.marginalia.domain.model.LoreSection;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.marginalia.domain.service.LoreImages;
import com.github.enerccio.marginalia.loc.M_L;
import org.apache.commons.lang3.StringUtils;
import org.commonmark.node.FencedCodeBlock;
import org.commonmark.node.Heading;
import org.commonmark.node.Node;
import org.commonmark.node.SourceSpan;
import org.commonmark.parser.IncludeSourceSpans;
import org.commonmark.parser.Parser;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Writes lorebooks as one Markdown text for reading: a heading of the first level for each lorebook, of the second for each entry, of
 * the third for each named section, and under them the settings a reader can use (tags, filter, note) and the content. The headings
 * inside the content are moved below the heading they stand under, so the outline of the file is the outline of the lore.
 * <p>
 * With a limit an entry is written as {@link LorebookEntry#sectionsAt} gives it. The filter, the tags and the note are written for the
 * whole entry, so an entry that lost a section to the limit has none of them, and one that has no text left is not there at all. Which
 * lorebooks to write is up to the caller ({@code ContentGate}).
 */
final class LorebookMarkdownWriter {

    private static final Parser PARSER = Parser.builder().includeSourceSpans(IncludeSourceSpans.BLOCKS).build();
    private static final int BOOK_LEVEL = 1;
    private static final int ENTRY_LEVEL = 2;
    private static final int SECTION_LEVEL = 3;
    private static final int MAX_LEVEL = 6;

    private final Localization loc;
    private final ContentRating limit;
    private final StringBuilder out = new StringBuilder();

    /**
     * @param limit what is rated above it is not written, null for everything
     */
    LorebookMarkdownWriter(Localization loc, ContentRating limit) {
        this.loc = loc;
        this.limit = limit;
    }

    /**
     * @param tags     the tags of the lorebook
     * @param subbooks its sub lorebooks that are in the file too
     */
    void book(Lorebook book, List<String> tags, List<Lorebook> subbooks) {
        heading(BOOK_LEVEL, StringUtils.defaultIfBlank(book.getName(), loc.getValue(M_L.LABEL_LOREBOOK)));
        List<String> facts = new ArrayList<>();
        if (!book.isEnabled()) {
            facts.add("*" + loc.getValue(M_L.LABEL_FILTER_DISABLED) + "*");
        }
        addFact(facts, M_L.LABEL_CONTENT_RATING, rating(book.getRating()));
        addFact(facts, M_L.LABEL_TAGS, names(tags));
        addFact(facts, M_L.LABEL_SUB_LOREBOOKS, names(subbooks.stream().map(Lorebook::getName).toList()));
        facts(facts);
        block(content(book.getDescription(), ENTRY_LEVEL));
    }

    /**
     * Writes the entry, or nothing when the limit leaves nothing of it.
     */
    void entry(LorebookEntry entry, List<String> tags, List<String> negativeTags) {
        if (!entry.visibleAt(limit)) {
            return;
        }
        List<LoreSection> sections = entry.sectionsAt(limit).stream().filter(section -> !text(section).isBlank()).toList();
        boolean cut = entry.hasHiddenSections(limit);
        if (cut && sections.isEmpty()) {
            return;
        }

        heading(ENTRY_LEVEL, StringUtils.defaultIfBlank(entry.getName(), loc.getValue(M_L.LABEL_ENTRY)));
        List<String> facts = new ArrayList<>();
        if (!entry.isEnabled()) {
            facts.add("*" + loc.getValue(M_L.LABEL_FILTER_DISABLED) + "*");
        }
        addFact(facts, M_L.LABEL_CONTENT_RATING, rating(entry.getRating()));
        if (!cut) {
            if (StringUtils.isNotBlank(entry.getFiltering())) {
                facts.add(filter(entry));
            }
            addFact(facts, M_L.LABEL_TAGS, names(tags));
            addFact(facts, M_L.LABEL_NEGATIVE_TAGS, names(negativeTags));
        }
        facts(facts);
        if (!cut && StringUtils.isNotBlank(entry.getComment())) {
            // a quote, so that whatever is in the note stays in it
            block(("**" + loc.getValue(M_L.LABEL_NOTE) + ":** " + entry.getComment().strip()).lines()
                    .map(line -> line.isBlank() ? ">" : "> " + line).collect(Collectors.joining("\n")));
        }

        for (int i = 0; i < sections.size(); i++) {
            LoreSection section = sections.get(i);
            // the content of an entry without sections, or what stands before the first named one
            if (i > 0 || !LoreSection.UNNAMED.equals(section.getName())) {
                heading(SECTION_LEVEL, section.getName());
            }
            facts = new ArrayList<>();
            addFact(facts, M_L.LABEL_CONTENT_RATING, rating(section.getRating()));
            facts(facts);
            block(content(text(section), (sections.size() == 1 && LoreSection.UNNAMED.equals(section.getName()) ? ENTRY_LEVEL : SECTION_LEVEL) + 1));
        }
    }

    @Override
    public String toString() {
        return out.toString().stripTrailing() + "\n";
    }

    private static String text(LoreSection section) {
        // a Markdown file has nowhere to keep the images
        return StringUtils.defaultString(LoreImages.strip(section.getContent()));
    }

    private void heading(int level, String text) {
        block("#".repeat(level) + " " + escape(text));
    }

    private void block(String text) {
        if (!text.isEmpty()) {
            out.append(text).append("\n\n");
        }
    }

    private void facts(List<String> facts) {
        // two spaces at the end of a line keep the next one on a line of its own
        block(String.join("  \n", facts));
    }

    private void addFact(List<String> facts, M_L label, String value) {
        if (!value.isEmpty()) {
            facts.add("**" + loc.getValue(label) + ":** " + value);
        }
    }

    private static String names(List<String> names) {
        return names.stream().filter(StringUtils::isNotBlank).map(LorebookMarkdownWriter::escape).collect(Collectors.joining(", "));
    }

    private String rating(ContentRating rating) {
        // general is what everything is
        return rating == null ? "" : switch (rating) {
            case GENERAL -> "";
            case MATURE -> loc.getValue(M_L.ENUM_CONTENT_RATING_MATURE);
            case EXPLICIT -> loc.getValue(M_L.ENUM_CONTENT_RATING_EXPLICIT);
        };
    }

    private String filter(LorebookEntry entry) {
        FilteringMode mode = entry.getFilteringMode() == null ? FilteringMode.TEXT : entry.getFilteringMode();
        String filter = entry.getFiltering().strip().replaceAll("\\s*\\R\\s*", " ");
        String label = loc.getValue(switch (mode) {
            case KEYWORDS_OR -> M_L.ENUM_FILTERING_MODE_KEYWORDS_OR;
            case KEYWORDS_AND -> M_L.ENUM_FILTERING_MODE_KEYWORDS_AND;
            case TEXT -> M_L.ENUM_FILTERING_MODE_TEXT;
            case REGEX -> M_L.ENUM_FILTERING_MODE_REGEX;
        });
        return "**" + loc.getValue(M_L.LABEL_FILTERING) + "** (" + label + "): " + (mode == FilteringMode.REGEX ? code(filter) : escape(filter));
    }

    /** The text as inline code, between more backticks than it has in a row. */
    private static String code(String text) {
        String fence = "`";
        while (text.contains(fence)) {
            fence += "`";
        }
        String space = fence.length() > 1 ? " " : "";
        return fence + space + text + space + fence;
    }

    /** The text on one line and without a meaning in Markdown. */
    static String escape(String text) {
        return text.strip().replaceAll("\\s+", " ")
                .replaceAll("([\\\\`*_\\[\\]<>~])", "\\\\$1")
                // a # that ends a heading, an & that starts an entity
                .replaceAll("(^| )#", "$1\\\\#")
                .replaceAll("&(?=#?\\w+;)", "\\\\&");
    }

    /**
     * The Markdown of a content with its headings moved down, all by the same number of levels, so that the highest one is on the level;
     * headings that are lower already stay. A code block that is not closed is closed, or it would swallow the rest of the file.
     */
    static String content(String markdown, int level) {
        if (StringUtils.isBlank(markdown)) {
            return "";
        }
        // the indentation of the first line may be a code block
        String text = markdown.replaceAll("\\R", "\n").replaceFirst("^(?:[ \\t]*\\n)+", "").stripTrailing();
        Node document = PARSER.parse(text);
        List<Heading> headings = new ArrayList<>();
        for (Node node = document.getFirstChild(); node != null; node = node.getNext()) {
            if (node instanceof Heading heading) {
                headings.add(heading);
            }
        }
        int down = Math.max(0, level - headings.stream().mapToInt(Heading::getLevel).min().orElse(MAX_LEVEL));
        List<String> lines = new ArrayList<>(List.of(text.split("\n", -1)));
        if (down > 0) {
            // from the last one, an underlined heading becomes one line
            for (Heading heading : headings.reversed()) {
                List<SourceSpan> spans = heading.getSourceSpans();
                int first = spans.getFirst().getLineIndex();
                List<String> source = lines.subList(first, spans.getLast().getLineIndex() + 1);
                String title = source.getFirst().stripLeading();
                if (source.size() > 1) {
                    title = source.subList(0, source.size() - 1).stream().map(String::strip).collect(Collectors.joining(" "));
                } else {
                    title = title.substring(heading.getLevel()).strip();
                }
                source.clear();
                lines.add(first, ("#".repeat(Math.min(MAX_LEVEL, heading.getLevel() + down)) + " " + title).strip());
            }
        }
        if (document.getLastChild() instanceof FencedCodeBlock code && code.getClosingFenceLength() == null) {
            lines.add(code.getFenceCharacter().repeat(code.getOpeningFenceLength()));
        }
        return String.join("\n", lines);
    }
}
