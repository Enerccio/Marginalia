package com.github.enerccio.marginalia.domain.service.impl.commands.lorebook.read;

import com.github.enerccio.marginalia.domain.model.LoreSection;
import com.github.enerccio.marginalia.domain.service.command.LorebookAgentCommands;
import com.github.enerccio.marginalia.domain.service.command.CommandScope;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.llm.commons.domain.model.impl.Tag;
import com.github.enerccio.marginalia.domain.service.LorebookEntryService;
import com.github.enerccio.marginalia.domain.service.LorebookService;
import com.github.enerccio.marginalia.domain.service.ContentGate;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.llm.commons.domain.service.command.CommandContext;
import com.github.enerccio.marginalia.domain.service.impl.commands.manuscript.read.ManuscriptReadSupport;
import com.github.enerccio.marginalia.loc.M_L;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.*;

/**
 * What the commands that read the lorebooks of the open book have in common. The lorebooks of a book are its root
 * lorebook and the tree of its subbooks, and nothing else is reachable. Like the parts of the story they are addressed
 * without ids: a lorebook by its <b>number</b> (the order {@code list-lorebooks} gives, the root is 1; the numbers follow
 * the tree, so they change when a subbook is added or removed), an entry by its <b>number in the lorebook</b> (the
 * order of the entries in the lorebook, the first is 1). The options of a command are positional, as for the story.
 */
@Configurable
public abstract class LorebookReadSupport extends ManuscriptReadSupport implements LorebookAgentCommands {

    @Autowired
    protected LorebookService lorebookService;

    @Autowired
    protected LorebookEntryService lorebookEntryService;

    @Autowired
    protected ContentGate contentGate;

    /**
     * The lorebooks of the book, the root first and then the subbooks level by level, each once, and the entries of
     * the ones a command asks for.
     */
    protected final class Lore {

        public final List<Lorebook> books = new ArrayList<>();
        private final Map<Long, Integer> numbers = new HashMap<>();
        private final Map<Long, List<LorebookEntry>> entries = new HashMap<>();

        private final CommandContext context;
        /** The content rating limit of the caller: lorebooks, entries and sections above it are not there for it. */
        public final ContentRating limit;

        public Lore(Book book) throws Exception {
            this.context = book.context();
            this.limit = CommandScope.of(context).getRatingLimit();
            Lorebook root = book.manuscript.getLorebook() == null ? null : lorebookService.find(book.manuscript.getLorebook());
            if (root == null || root.isDeleted()) {
                throw new IllegalStateException(loc.getValue(M_L.ERROR_COMMAND_NO_LOREBOOK));
            }
            // the lorebooks above the content rating limit of the caller (and what is under them) are not there for it at all
            List<Lorebook> visible = contentGate.visible(root, limit);
            if (visible.isEmpty()) {
                throw new IllegalStateException(loc.getValue(M_L.ERROR_COMMAND_NO_LOREBOOK));
            }
            for (Lorebook next : visible) {
                books.add(next);
                numbers.put(next.getId(), books.size());
            }
        }

        /** The rating the lorebook has in the tree of the book, see {@link ContentGate#effective}. */
        public ContentRating rating(Lorebook book) throws Exception {
            return contentGate.effective(books.getFirst(), book);
        }

        /**
         * Refuses to take lore out of one lorebook into another that is rated lower: a model that may not see the one would get
         * it from the other.
         */
        public void requireNotLower(Lorebook from, Lorebook to) throws Exception {
            ContentRating source = rating(from);
            ContentRating target = rating(to);
            if (!target.allows(source)) {
                throw new IllegalArgumentException(String.format(loc.getValue(M_L.ERROR_COMMAND_LOWER_RATING),
                        from.getName(), source.name(), to.getName(), target.name()));
            }
        }

        /**
         * Whether the lorebook has subbooks the caller does not see (above its content rating limit): such a lorebook can't be
         * deleted, it would take them along.
         */
        public boolean hasHiddenSubbooks(Lorebook book) throws Exception {
            for (Lorebook sub : lorebookService.getSubbooks(book)) {
                if (!numbers.containsKey(sub.getId())) {
                    return true;
                }
            }
            return false;
        }

        /** The number of the lorebook, 1 for the root. */
        public int number(Lorebook book) {
            return numbers.get(book.getId());
        }

        /** The lorebook with that handle or number, the root when it is null. */
        public Lorebook book(String ref) throws Exception {
            if (ref == null || ref.isBlank()) {
                return books.getFirst();
            }
            if (isHandle(ref)) {
                Lorebook found = CommandScope.of(context).resolveLorebook(ref.strip());
                return books.stream().filter(b -> b.getId().equals(found.getId())).findFirst()
                        .orElseThrow(() -> new IllegalArgumentException(loc.getValue(M_L.ERROR_COMMAND_NO_SUCH_HANDLE)));
            }
            int n = number(ref);
            if (n < 1 || n > books.size()) {
                throw new IllegalArgumentException(String.format(loc.getValue(M_L.ERROR_COMMAND_NO_SUCH_LOREBOOK), n, books.size()));
            }
            return books.get(n - 1);
        }

        /**
         * The lorebook with that handle, also one that the book does not use any more (deleted, or taken out of its parent) and
         * that a command can bring back; a number is refused.
         */
        public Lorebook bookOrUnused(String handle) throws Exception {
            if (!isHandle(handle)) {
                throw new IllegalArgumentException(loc.getValue(M_L.ERROR_COMMAND_HANDLE_REQUIRED));
            }
            Lorebook found = CommandScope.of(context).resolveUnusedLorebook(handle.strip());
            return books.stream().filter(b -> b.getId().equals(found.getId())).findFirst().orElse(found);
        }

        private int number(String text) {
            try {
                return Integer.parseInt(text.strip());
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(String.format(loc.getValue(M_L.ERROR_COMMAND_NOT_A_REFERENCE), text), e);
            }
        }

        /** An entry, the lorebook it is in and its number there. */
        public record Found(Lorebook book, LorebookEntry entry, int number) {
        }

        /**
         * The entry the caller means: its handle (then the lorebook is the one it is in), or its number in the lorebook
         * (the root when none is given).
         */
        public Found find(String lorebookRef, String entryRef) throws Exception {
            if (entryRef != null && isHandle(entryRef)) {
                LorebookEntry entry = CommandScope.of(context).resolveEntry(entryRef.strip());
                Lorebook owner = books.stream().filter(b -> b.getId().equals(entry.getLorebook().getId())).findFirst()
                        .orElseThrow(() -> new IllegalArgumentException(loc.getValue(M_L.ERROR_COMMAND_NO_SUCH_HANDLE)));
                List<LorebookEntry> all = entries(owner);
                for (int i = 0; i < all.size(); i++) {
                    if (all.get(i).getId().equals(entry.getId())) {
                        return new Found(owner, all.get(i), i + 1);
                    }
                }
                throw new IllegalArgumentException(loc.getValue(M_L.ERROR_COMMAND_NO_SUCH_HANDLE));
            }
            Lorebook owner = book(lorebookRef);
            int number = entryRef == null ? 0 : number(entryRef);
            return new Found(owner, entry(owner, number), number);
        }

        /**
         * The entries of the lorebook that are not deleted and that the caller may see (see {@link LorebookEntry#visibleAt}), in
         * the order of the lorebook. They are whole: read their content with {@link #text} and {@link #sections}.
         */
        public List<LorebookEntry> entries(Lorebook book) throws Exception {
            List<LorebookEntry> found = entries.get(book.getId());
            if (found == null) {
                found = lorebookEntryService.getEntriesForLorebook(book).stream().filter(entry -> entry.visibleAt(limit)).toList();
                entries.put(book.getId(), found);
            }
            return found;
        }

        /** The content of the entry the caller may see: the sections of its limit. */
        public String text(LorebookEntry entry) {
            return entry.getText(limit);
        }

        /** The sections of the entry the caller may see, in their order. */
        public List<LoreSection> sections(LorebookEntry entry) {
            return entry.sectionsAt(limit);
        }

        /** The rating a section of the entry has in the tree: the highest of its own, the entry's and the lorebook's. */
        public ContentRating rating(Lorebook book, LorebookEntry entry, LoreSection section) throws Exception {
            return ContentRating.higher(rating(book), entry.ratingOf(section));
        }

        /**
         * Sets the content the caller sees: the only section it sees (a new one {@link LoreSection#UNNAMED} when it sees none). An
         * entry whose content has several sections the caller sees is changed per section ({@code /set-lore-section}); the
         * sections it does not see stay as they are.
         */
        public void setText(LorebookEntry entry, String text) {
            List<LoreSection> visible = sections(entry);
            if (visible.size() > 1) {
                throw new IllegalArgumentException(String.format(loc.getValue(M_L.ERROR_COMMAND_ENTRY_HAS_SECTIONS), entry.getName(),
                        String.join(", ", visible.stream().map(LoreSection::getName).toList())));
            }
            if (visible.size() == 1) {
                visible.getFirst().setContent(text);
            } else {
                entry.getSections().add(new LoreSection(entry.getSections().freeName(LoreSection.UNNAMED), null, text));
            }
        }

        /** The entry with that number in the lorebook. */
        public LorebookEntry entry(Lorebook book, Integer number) throws Exception {
            List<LorebookEntry> all = entries(book);
            if (number == null || number < 1 || number > all.size()) {
                throw new IllegalArgumentException(String.format(loc.getValue(M_L.ERROR_COMMAND_NO_SUCH_LORE_ENTRY),
                        number(book), number, all.size()));
            }
            return all.get(number - 1);
        }

        /** The numbers of the subbooks of the lorebook. */
        public JsonArray subbooks(Lorebook book) throws Exception {
            JsonArray subs = new JsonArray();
            for (Lorebook sub : lorebookService.getSubbooks(book)) {
                Integer n = numbers.get(sub.getId());
                if (n != null) {
                    subs.add(n);
                }
            }
            return subs;
        }
    }

    protected static JsonArray names(List<Tag> tags) {
        JsonArray array = new JsonArray();
        for (Tag tag : tags) {
            array.add(tag.getValue());
        }
        return array;
    }

    /**
     * One entry as a list shows it: the settings that decide how it is used and a preview of the text.
     */
    /**
     * The settings that say when an entry is used besides its keys: recursion, what the filter is looked for in, the range
     * of parts (0 = no limit) and the condition (empty = none).
     */
    protected static void addActivation(JsonObject target, LorebookEntry entry) {
        target.addProperty("preventRecursion", entry.isPreventRecursion());
        target.addProperty("recursionOnly", entry.isRecursionOnly());
        target.addProperty("activationSummaries", entry.isActivationSummaries());
        target.addProperty("activationContext", entry.getActivationContext().name());
        target.addProperty("activationParts", entry.getActivationParts());
        target.addProperty("fromMessage", entry.getFromMessage() == null ? 0 : entry.getFromMessage());
        target.addProperty("toMessage", entry.getToMessage() == null ? 0 : entry.getToMessage());
        target.addProperty("condition", entry.getActivationCondition() == null ? "" : entry.getActivationCondition());
    }

    /**
     * The short version of the entry, when it has a text: whether it is used, what is sent when the filter matches and whether
     * the content changed since it was written.
     */
    protected static void addShortVersion(JsonObject target, LorebookEntry entry) {
        if (entry.getShortVersion() == null) {
            return;
        }
        JsonObject brief = new JsonObject();
        brief.addProperty("enabled", entry.isShortVersionEnabled());
        brief.addProperty("text", entry.getShortVersion());
        brief.addProperty("onMatch", entry.isShortVersionOnMatch() ? "SHORT" : "FULL");
        brief.addProperty("outdated", entry.isShortVersionOutdated());
        target.add("shortVersion", brief);
    }

    protected JsonObject entryRow(Lore lore, int number, LorebookEntry entry) throws Exception {
        JsonObject row = new JsonObject();
        row.addProperty("entry", number);
        row.addProperty("handle", entry.getUuid());
        row.addProperty("name", entry.getName());
        row.addProperty("enabled", entry.isEnabled());
        row.addProperty("order", entry.getOrder());
        row.addProperty("insertion", entry.getInsertionMode().name());
        row.addProperty("filtering", entry.getFilteringMode().name());
        row.add("tags", names(tagRelationService.getTagsForObject(entry)));
        String payload = lore.text(entry);
        row.addProperty("payloadLength", payload == null ? 0 : payload.length());
        row.addProperty("preview", preview(payload, PREVIEW_LENGTH));
        return row;
    }
}
