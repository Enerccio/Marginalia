package com.github.enerccio.marginalia.domain.service.impl.commands.lorebook.write;

import com.github.enerccio.marginalia.domain.model.LoreSection;
import com.github.enerccio.llm.commons.domain.model.BaseEntity;
import com.github.enerccio.llm.commons.domain.model.impl.Tag;
import com.github.enerccio.llm.commons.domain.service.command.CommandContext;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.marginalia.domain.service.LorebookEntryService;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.marginalia.loc.M_L;
import com.google.gson.JsonObject;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * {@code /copy-lore-entry entry [lorebook [name]]}, {@code /merge-lore-entries entry from [payload]},
 * {@code /copy-lorebook lorebook [name [parent]]} and {@code /merge-lorebooks lorebook from}: the commands that copy and merge
 * the entries and the lorebooks of the lorebooks of the book, for the author who tidies up a lorebook and for a lorebook
 * agent. Entries and lorebooks are given by their handles, see {@link LorebookWriteSupport}.
 * <p>
 * A copy takes every field, the tags and the data of the extensions of what it copies. A merge keeps the one it merges into
 * and deletes the other (to the trash): two entries become one entry with the keys and the tags of both and the texts one after
 * the other (or the text given), two lorebooks one lorebook with the entries and the subbooks of both.
 */
public class LoreCopyMergeCommands extends LorebookWriteSupport {

    static final String COPY_LORE_ENTRY = "copy-lore-entry";
    static final String MERGE_LORE_ENTRIES = "merge-lore-entries";
    static final String COPY_LOREBOOK = "copy-lorebook";
    static final String MERGE_LOREBOOKS = "merge-lorebooks";

    // --- copy-lore-entry

    @Command(commandName = COPY_LORE_ENTRY,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "entry", type = String.class)}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_COPY_LORE_ENTRY,
            description = M_L.DESC_COMMAND_COPY_LORE_ENTRY,
            llmDescription = M_L.DESC_COMMAND_COPY_LORE_ENTRY_LLM,
            parameters = @MarginaliaParameterText(name = "entry", description = M_L.DESC_COMMAND_LORE_ENTRY_HANDLE_PARAM),
            returns = M_L.DESC_COMMAND_COPY_LORE_ENTRY_RETURN)
    public void copyLoreEntry(CommandContext context) throws Exception {
        copyLoreEntry(context, ref(context, "entry"), null, null);
    }

    @Command(commandName = COPY_LORE_ENTRY,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "entry", type = String.class),
                    @CommandParameter(name = "lorebook", type = String.class)}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_COPY_LORE_ENTRY,
            description = M_L.DESC_COMMAND_COPY_LORE_ENTRY,
            llmDescription = M_L.DESC_COMMAND_COPY_LORE_ENTRY_LLM,
            parameters = {@MarginaliaParameterText(name = "entry", description = M_L.DESC_COMMAND_LORE_ENTRY_HANDLE_PARAM),
                    @MarginaliaParameterText(name = "lorebook", description = M_L.DESC_COMMAND_COPY_TARGET_LOREBOOK_PARAM)},
            returns = M_L.DESC_COMMAND_COPY_LORE_ENTRY_RETURN)
    public void copyLoreEntryLorebook(CommandContext context) throws Exception {
        copyLoreEntry(context, ref(context, "entry"), ref(context, "lorebook"), null);
    }

    @Command(commandName = COPY_LORE_ENTRY,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "entry", type = String.class),
                    @CommandParameter(name = "lorebook", type = String.class),
                    @CommandParameter(name = "name", type = String.class)}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_COPY_LORE_ENTRY,
            description = M_L.DESC_COMMAND_COPY_LORE_ENTRY,
            llmDescription = M_L.DESC_COMMAND_COPY_LORE_ENTRY_LLM,
            parameters = {@MarginaliaParameterText(name = "entry", description = M_L.DESC_COMMAND_LORE_ENTRY_HANDLE_PARAM),
                    @MarginaliaParameterText(name = "lorebook", description = M_L.DESC_COMMAND_COPY_TARGET_LOREBOOK_PARAM),
                    @MarginaliaParameterText(name = "name", description = M_L.DESC_COMMAND_COPY_NAME_PARAM)},
            returns = M_L.DESC_COMMAND_COPY_LORE_ENTRY_RETURN)
    public void copyLoreEntryName(CommandContext context) throws Exception {
        copyLoreEntry(context, ref(context, "entry"), ref(context, "lorebook"), context.get("name", String.class));
    }

    // --- merge-lore-entries

    @Command(commandName = MERGE_LORE_ENTRIES,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "entry", type = String.class),
                    @CommandParameter(name = "from", type = String.class)}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_MERGE_LORE_ENTRIES,
            description = M_L.DESC_COMMAND_MERGE_LORE_ENTRIES,
            llmDescription = M_L.DESC_COMMAND_MERGE_LORE_ENTRIES_LLM,
            parameters = {@MarginaliaParameterText(name = "entry", description = M_L.DESC_COMMAND_MERGE_INTO_ENTRY_PARAM),
                    @MarginaliaParameterText(name = "from", description = M_L.DESC_COMMAND_MERGE_FROM_ENTRY_PARAM)},
            returns = M_L.DESC_COMMAND_MERGE_LORE_ENTRIES_RETURN)
    public void mergeLoreEntries(CommandContext context) throws Exception {
        mergeLoreEntries(context, ref(context, "entry"), ref(context, "from"), null);
    }

    @Command(commandName = MERGE_LORE_ENTRIES,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "entry", type = String.class),
                    @CommandParameter(name = "from", type = String.class),
                    @CommandParameter(name = "payload", type = String.class)}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_MERGE_LORE_ENTRIES,
            description = M_L.DESC_COMMAND_MERGE_LORE_ENTRIES,
            llmDescription = M_L.DESC_COMMAND_MERGE_LORE_ENTRIES_LLM,
            parameters = {@MarginaliaParameterText(name = "entry", description = M_L.DESC_COMMAND_MERGE_INTO_ENTRY_PARAM),
                    @MarginaliaParameterText(name = "from", description = M_L.DESC_COMMAND_MERGE_FROM_ENTRY_PARAM),
                    @MarginaliaParameterText(name = "payload", description = M_L.DESC_COMMAND_MERGE_PAYLOAD_PARAM)},
            returns = M_L.DESC_COMMAND_MERGE_LORE_ENTRIES_RETURN)
    public void mergeLoreEntriesPayload(CommandContext context) throws Exception {
        mergeLoreEntries(context, ref(context, "entry"), ref(context, "from"), context.get("payload", String.class));
    }

    // --- copy-lorebook

    @Command(commandName = COPY_LOREBOOK,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "lorebook", type = String.class)}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_COPY_LOREBOOK,
            description = M_L.DESC_COMMAND_COPY_LOREBOOK,
            llmDescription = M_L.DESC_COMMAND_COPY_LOREBOOK_LLM,
            parameters = @MarginaliaParameterText(name = "lorebook", description = M_L.DESC_COMMAND_LOREBOOK_HANDLE_PARAM),
            returns = M_L.DESC_COMMAND_COPY_LOREBOOK_RETURN)
    public void copyLorebook(CommandContext context) throws Exception {
        copyLorebook(context, ref(context, "lorebook"), null, null);
    }

    @Command(commandName = COPY_LOREBOOK,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "lorebook", type = String.class),
                    @CommandParameter(name = "name", type = String.class)}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_COPY_LOREBOOK,
            description = M_L.DESC_COMMAND_COPY_LOREBOOK,
            llmDescription = M_L.DESC_COMMAND_COPY_LOREBOOK_LLM,
            parameters = {@MarginaliaParameterText(name = "lorebook", description = M_L.DESC_COMMAND_LOREBOOK_HANDLE_PARAM),
                    @MarginaliaParameterText(name = "name", description = M_L.DESC_COMMAND_COPY_NAME_PARAM)},
            returns = M_L.DESC_COMMAND_COPY_LOREBOOK_RETURN)
    public void copyLorebookName(CommandContext context) throws Exception {
        copyLorebook(context, ref(context, "lorebook"), context.get("name", String.class), null);
    }

    @Command(commandName = COPY_LOREBOOK,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "lorebook", type = String.class),
                    @CommandParameter(name = "name", type = String.class),
                    @CommandParameter(name = "parent", type = String.class)}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_COPY_LOREBOOK,
            description = M_L.DESC_COMMAND_COPY_LOREBOOK,
            llmDescription = M_L.DESC_COMMAND_COPY_LOREBOOK_LLM,
            parameters = {@MarginaliaParameterText(name = "lorebook", description = M_L.DESC_COMMAND_LOREBOOK_HANDLE_PARAM),
                    @MarginaliaParameterText(name = "name", description = M_L.DESC_COMMAND_COPY_NAME_PARAM),
                    @MarginaliaParameterText(name = "parent", description = M_L.DESC_COMMAND_PARENT_LOREBOOK_PARAM)},
            returns = M_L.DESC_COMMAND_COPY_LOREBOOK_RETURN)
    public void copyLorebookParent(CommandContext context) throws Exception {
        copyLorebook(context, ref(context, "lorebook"), context.get("name", String.class), ref(context, "parent"));
    }

    // --- merge-lorebooks

    @Command(commandName = MERGE_LOREBOOKS,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "lorebook", type = String.class),
                    @CommandParameter(name = "from", type = String.class)}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_MERGE_LOREBOOKS,
            description = M_L.DESC_COMMAND_MERGE_LOREBOOKS,
            llmDescription = M_L.DESC_COMMAND_MERGE_LOREBOOKS_LLM,
            parameters = {@MarginaliaParameterText(name = "lorebook", description = M_L.DESC_COMMAND_MERGE_INTO_LOREBOOK_PARAM),
                    @MarginaliaParameterText(name = "from", description = M_L.DESC_COMMAND_MERGE_FROM_LOREBOOK_PARAM)},
            returns = M_L.DESC_COMMAND_MERGE_LOREBOOKS_RETURN)
    public void mergeLorebooks(CommandContext context) throws Exception {
        mergeLorebooks(context, ref(context, "lorebook"), ref(context, "from"));
    }

    // ---------------------------------------------------------------------------------------------------------------

    private void copyLoreEntry(CommandContext context, String handle, String lorebook, String name) throws Exception {
        Lore lore = new Lore(new Book(context));
        Lore.Found found = entry(lore, handle);
        Lorebook target = lorebook == null ? found.book() : book(lore, lorebook);
        lore.requireNotLower(found.book(), target);
        LorebookEntry copy = copyEntry(found.entry(), target, StringUtils.isBlank(name) ? found.entry().getName() : name.strip());
        answerEntry(context, copy);
    }

    /**
     * A new entry of the lorebook with the fields, the tags and the data of the extensions of the entry.
     */
    private LorebookEntry copyEntry(LorebookEntry source, Lorebook target, String name) throws Exception {
        LorebookEntry fields = new LorebookEntry();
        fields.setName(name);
        // all the sections, also the ones the caller does not see: the copy is rated like the source (see requireNotLower)
        fields.setSections(source.getSections().copy());
        fields.setRating(source.getRating());
        fields.setComment(source.getComment());
        fields.setEnabled(source.isEnabled());
        fields.setOrder(source.getOrder());
        fields.setFiltering(source.getFiltering());
        fields.setFilteringMode(source.getFilteringMode());
        fields.setInsertionMode(source.getInsertionMode());
        fields.setPreventRecursion(source.isPreventRecursion());
        fields.setRecursionOnly(source.isRecursionOnly());
        fields.setActivationSummaries(source.isActivationSummaries());
        fields.setActivationContext(source.getActivationContext());
        fields.setActivationParts(source.getActivationParts());
        fields.setFromMessage(source.getFromMessage());
        fields.setToMessage(source.getToMessage());
        fields.setActivationCondition(source.getActivationCondition());
        fields.copyShortVersionFrom(source);
        LorebookEntry copy = lorebookEntryService.create(target, fields).entry();
        if (source.getAttributes() != null && !source.getAttributes().isEmpty()) {
            // create takes the fields, not the data of the extensions
            copy.setAttributes(source.getAttributes().deepCopy());
            copy = lorebookEntryService.save(copy);
        }
        copyTags(source, copy);
        return copy;
    }

    /**
     * Gives the target the tags (and the negative tags) of the source it does not have yet.
     */
    private void copyTags(BaseEntity source, BaseEntity target) throws Exception {
        for (boolean negative : new boolean[]{false, true}) {
            List<Tag> present = tagRelationService.getTagsForObject(target, negative);
            for (Tag tag : tagRelationService.getTagsForObject(source, negative)) {
                if (present.stream().noneMatch(other -> other.getId().equals(tag.getId()))) {
                    tagRelationService.createRelation(tag, target, negative);
                }
            }
        }
    }

    /**
     * The content of {@code other} into {@code entry}. With a payload, it is the text the caller sees of the merged entry
     * ({@link Lore#setText}); without one, a section of the other entry the caller sees is added to the one of the same name it
     * sees, else it becomes a section of its own. The sections of the other entry the caller does not see are added as they
     * are; every added section keeps the rating it had in the other entry.
     */
    private void mergeSections(Lore lore, LorebookEntry entry, LorebookEntry other, String payload) {
        if (payload != null) {
            lore.setText(entry, payload);
        }
        for (LoreSection section : other.getSections()) {
            boolean visible = lore.sections(other).contains(section);
            if (visible && payload != null) {
                continue; // its text is in the payload
            }
            LoreSection same = entry.getSections().named(section.getName());
            if (visible && same != null && lore.sections(entry).contains(same)
                    && java.util.Objects.equals(entry.ratingOf(same), other.ratingOf(section))) {
                same.setContent(joined(same.getContent(), section.getContent(), "\n\n"));
                continue;
            }
            entry.getSections().add(new LoreSection(entry.getSections().freeName(section.getName()), other.ratingOf(section),
                    section.getContent()));
        }
    }

    private void mergeLoreEntries(CommandContext context, String handle, String fromHandle, String payload) throws Exception {
        Lore lore = new Lore(new Book(context));
        Lore.Found into = entry(lore, handle);
        Lore.Found from = entry(lore, fromHandle);
        if (into.entry().getId().equals(from.entry().getId())) {
            throw new IllegalArgumentException(loc.getValue(M_L.ERROR_COMMAND_MERGE_INTO_ITSELF));
        }
        lore.requireNotLower(from.book(), into.book());
        if (!confirmed(context, String.format(loc.getValue(M_L.MSG_COMMAND_MERGE_LORE_ENTRIES_CONFIRM),
                from.entry().getName(), into.entry().getName()))) {
            return;
        }
        LorebookEntry entry = into.entry();
        LorebookEntry other = from.entry();
        mergeSections(lore, entry, other, payload);
        entry.setFiltering(joinedKeys(entry.getFiltering(), other.getFiltering()));
        entry.setComment(joined(entry.getComment(), other.getComment(), "\n"));
        LorebookEntryService.EntrySaved saved = lorebookEntryService.update(entry);
        copyTags(other, saved.entry());
        lorebookEntryService.deleteEntry(from.book(), other);

        JsonObject result = new JsonObject();
        result.addProperty("handle", saved.entry().getUuid());
        result.addProperty("name", saved.entry().getName());
        result.addProperty("deleted", fromHandle);
        result.addProperty("deletedName", other.getName());
        result.add("problems", problems(saved.problems()));
        changed();
        answer(context, result);
    }

    /**
     * The two texts one after the other; one of them when the other is blank or the same.
     */
    private static String joined(String first, String second, String separator) {
        if (StringUtils.isBlank(second) || Objects.equals(StringUtils.strip(first), StringUtils.strip(second))) {
            return first;
        }
        if (StringUtils.isBlank(first)) {
            return second;
        }
        return first.stripTrailing() + separator + second.strip();
    }

    /**
     * The keys of both entries, each once (the case is not told apart), in the order they come.
     */
    private static String joinedKeys(String first, String second) {
        Set<String> seen = new LinkedHashSet<>();
        List<String> keys = new ArrayList<>();
        for (String key : list(first)) {
            if (seen.add(key.toLowerCase())) {
                keys.add(key);
            }
        }
        for (String key : list(second)) {
            if (seen.add(key.toLowerCase())) {
                keys.add(key);
            }
        }
        return keys.isEmpty() ? first : String.join(", ", keys);
    }

    private void copyLorebook(CommandContext context, String handle, String name, String parent) throws Exception {
        Lore lore = new Lore(new Book(context));
        Lorebook source = book(lore, handle);
        Lorebook under = parent == null ? lore.book(null) : book(lore, parent);
        // read before the copy is made: a copy put under the lorebook it copies is one of its subbooks then
        List<LorebookEntry> sourceEntries = lore.entries(source);
        List<Lorebook> sourceSubbooks = lorebookService.getSubbooks(source);
        String copyName = StringUtils.isBlank(name) ? source.getName() : name.strip();
        // the copy is rated as the source is where it is, also when that rating came from a lorebook above it
        ContentRating rating = lore.rating(source);
        Lorebook copy = lorebookService.createSubbook(under, copyName);
        copy.setEnabled(source.isEnabled());
        if (source.getAttributes() != null && !source.getAttributes().isEmpty()) {
            copy.setAttributes(source.getAttributes().deepCopy());
        }
        copy.setRating(rating);
        copy = lorebookService.save(copy);
        copyTags(source, copy);
        int entries = 0;
        for (LorebookEntry entry : sourceEntries) {
            copyEntry(entry, copy, entry.getName());
            entries++;
        }
        // the subbooks are the same lorebooks, not copies of them: a lorebook is often a subbook of several
        for (Lorebook sub : sourceSubbooks) {
            copy = lorebookService.addSubbook(copy, sub);
        }
        JsonObject result = bookResult(new Lore(new Book(context)), copy);
        result.addProperty("copiedFrom", handle);
        result.addProperty("entries", entries);
        changed();
        answer(context, result);
    }

    private void mergeLorebooks(CommandContext context, String handle, String fromHandle) throws Exception {
        Lore lore = new Lore(new Book(context));
        Lorebook into = book(lore, handle);
        Lorebook from = book(lore, fromHandle);
        if (into.getId().equals(from.getId())) {
            throw new IllegalArgumentException(loc.getValue(M_L.ERROR_COMMAND_MERGE_INTO_ITSELF));
        }
        if (from.getId().equals(lore.book(null).getId())) {
            throw new IllegalArgumentException(loc.getValue(M_L.ERROR_COMMAND_CANNOT_MERGE_ROOT_LOREBOOK));
        }
        lore.requireNotLower(from, into);
        if (lore.hasHiddenSubbooks(from)) {
            throw new IllegalArgumentException(loc.getValue(M_L.ERROR_COMMAND_LOREBOOK_HAS_HIDDEN_SUBBOOKS));
        }
        List<LorebookEntry> entries = lore.entries(from);
        if (!confirmed(context, String.format(loc.getValue(M_L.MSG_COMMAND_MERGE_LOREBOOKS_CONFIRM), from.getName(), entries.size(),
                into.getName()))) {
            return;
        }
        for (LorebookEntry entry : entries) {
            lorebookEntryService.move(entry, into);
        }
        copyTags(from, into);
        // the subbooks of the merged one become subbooks of the one it is merged into (not itself, and none it has already)
        Set<Long> present = new LinkedHashSet<>();
        for (Lorebook sub : lorebookService.getSubbooks(into)) {
            present.add(sub.getId());
        }
        for (Lorebook sub : lorebookService.getSubbooks(from)) {
            if (!sub.getId().equals(into.getId()) && present.add(sub.getId())) {
                into = lorebookService.addSubbook(into, sub);
            }
        }
        // out of every lorebook that has it, then to the trash (empty now)
        for (Lorebook parent : lore.books) {
            if (lorebookService.getSubbooks(parent).stream().anyMatch(sub -> sub.getId().equals(from.getId()))) {
                lorebookService.removeSubbook(parent, from);
            }
        }
        lorebookService.delete(from, false);

        JsonObject result = bookResult(new Lore(new Book(context)), into);
        result.addProperty("deleted", fromHandle);
        result.addProperty("deletedName", from.getName());
        result.addProperty("entriesMoved", entries.size());
        changed();
        answer(context, result);
    }

    /**
     * A lorebook: its handle, its number, its name and its subbooks.
     */
    private JsonObject bookResult(Lore lore, Lorebook changed) throws Exception {
        JsonObject result = new JsonObject();
        result.addProperty("handle", changed.getUuid());
        Lorebook book = lore.books.stream().filter(b -> b.getId().equals(changed.getId())).findFirst().orElse(null);
        if (book != null) {
            result.addProperty("lorebook", lore.number(book));
            result.add("subbooks", lore.subbooks(book));
        }
        result.addProperty("name", changed.getName());
        result.addProperty("enabled", changed.isEnabled());
        return result;
    }

    /**
     * Tells about the entry that was made: where it is and its handle.
     */
    private void answerEntry(CommandContext context, LorebookEntry made) throws Exception {
        Lore lore = new Lore(new Book(context));
        Lore.Found found = lore.find(null, made.getUuid());
        JsonObject result = new JsonObject();
        result.addProperty("handle", found.entry().getUuid());
        result.addProperty("lorebook", lore.number(found.book()));
        result.addProperty("entry", found.number());
        result.addProperty("name", found.entry().getName());
        result.add("problems", problems(lorebookEntryService.validate(found.entry())));
        changed();
        answer(context, result);
    }
}
