package com.github.enerccio.marginalia.domain.service.impl.commands.lorebook.read;

import com.github.enerccio.marginalia.domain.model.LoreSection;
import com.google.gson.JsonArray;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.llm.commons.domain.service.command.CommandContext;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.google.gson.JsonObject;

/**
 * {@code /get-lore-entry entry [lorebook [offset [length]]]}: one entry of a lorebook (the root when none is given) with
 * all its settings, its comment and a slice of its text with the total length. Changes nothing; the answer is JSON text,
 * see {@link LorebookReadSupport}.
 */
public class GetLoreEntryCommand extends LorebookReadSupport {

    static final String NAME = "get-lore-entry";

    @Command(commandName = NAME,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "entry", type = String.class)}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_GET_LORE_ENTRY,
            description = M_L.DESC_COMMAND_GET_LORE_ENTRY,
            llmDescription = M_L.DESC_COMMAND_GET_LORE_ENTRY_LLM,
            parameters = @MarginaliaParameterText(name = "entry", description = M_L.DESC_COMMAND_LORE_ENTRY_PARAM),
            returns = M_L.DESC_COMMAND_GET_LORE_ENTRY_RETURN)
    public void getLoreEntry(CommandContext context) throws Exception {
        getLoreEntry(context, ref(context, "entry"), null, null, null);
    }

    @Command(commandName = NAME,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "entry", type = String.class),
                    @CommandParameter(name = "lorebook", type = String.class)}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_GET_LORE_ENTRY,
            description = M_L.DESC_COMMAND_GET_LORE_ENTRY,
            llmDescription = M_L.DESC_COMMAND_GET_LORE_ENTRY_LLM,
            parameters = {@MarginaliaParameterText(name = "entry", description = M_L.DESC_COMMAND_LORE_ENTRY_PARAM),
                    @MarginaliaParameterText(name = "lorebook", description = M_L.DESC_COMMAND_LOREBOOK_PARAM)},
            returns = M_L.DESC_COMMAND_GET_LORE_ENTRY_RETURN)
    public void getLoreEntryLorebook(CommandContext context) throws Exception {
        getLoreEntry(context, ref(context, "entry"), ref(context, "lorebook"), null, null);
    }

    @Command(commandName = NAME,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "entry", type = String.class),
                    @CommandParameter(name = "lorebook", type = String.class),
                    @CommandParameter(name = "offset", type = Integer.class, optional = true, defaultValue = "0", min = "0")}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_GET_LORE_ENTRY,
            description = M_L.DESC_COMMAND_GET_LORE_ENTRY,
            llmDescription = M_L.DESC_COMMAND_GET_LORE_ENTRY_LLM,
            parameters = {@MarginaliaParameterText(name = "entry", description = M_L.DESC_COMMAND_LORE_ENTRY_PARAM),
                    @MarginaliaParameterText(name = "lorebook", description = M_L.DESC_COMMAND_LOREBOOK_PARAM),
                    @MarginaliaParameterText(name = "offset", description = M_L.DESC_COMMAND_OFFSET_PARAM)},
            returns = M_L.DESC_COMMAND_GET_LORE_ENTRY_RETURN)
    public void getLoreEntryOffset(CommandContext context) throws Exception {
        getLoreEntry(context, ref(context, "entry"), ref(context, "lorebook"), context.get("offset", Integer.class), null);
    }

    @Command(commandName = NAME,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "entry", type = String.class),
                    @CommandParameter(name = "lorebook", type = String.class),
                    @CommandParameter(name = "offset", type = Integer.class, optional = true, defaultValue = "0", min = "0"),
                    @CommandParameter(name = "length", type = Integer.class, optional = true, defaultValue = "6000", min = "1", max = "20000")}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_GET_LORE_ENTRY,
            description = M_L.DESC_COMMAND_GET_LORE_ENTRY,
            llmDescription = M_L.DESC_COMMAND_GET_LORE_ENTRY_LLM,
            parameters = {@MarginaliaParameterText(name = "entry", description = M_L.DESC_COMMAND_LORE_ENTRY_PARAM),
                    @MarginaliaParameterText(name = "lorebook", description = M_L.DESC_COMMAND_LOREBOOK_PARAM),
                    @MarginaliaParameterText(name = "offset", description = M_L.DESC_COMMAND_OFFSET_PARAM),
                    @MarginaliaParameterText(name = "length", description = M_L.DESC_COMMAND_LENGTH_PARAM)},
            returns = M_L.DESC_COMMAND_GET_LORE_ENTRY_RETURN)
    public void getLoreEntryLength(CommandContext context) throws Exception {
        getLoreEntry(context, ref(context, "entry"), ref(context, "lorebook"), context.get("offset", Integer.class), context.get("length", Integer.class));
    }

    private void getLoreEntry(CommandContext context, String entryNumber, String lorebook, Integer offset, Integer length) throws Exception {
        Lore lore = new Lore(new Book(context));
        Lore.Found found = lore.find(lorebook, entryNumber);
        Lorebook book = found.book();
        LorebookEntry entry = found.entry();

        JsonObject result = new JsonObject();
        result.addProperty("lorebook", lore.number(book));
        result.addProperty("lorebookHandle", book.getUuid());
        result.addProperty("entry", found.number());
        result.addProperty("handle", entry.getUuid());
        result.addProperty("name", entry.getName());
        result.addProperty("enabled", entry.isEnabled());
        result.addProperty("order", entry.getOrder());
        result.addProperty("insertion", entry.getInsertionMode().name());
        result.addProperty("filtering", entry.getFilteringMode().name());
        result.addProperty("keys", entry.getFiltering());
        addActivation(result, entry);
        addShortVersion(result, entry);
        result.add("tags", names(tagRelationService.getTagsForObject(entry)));
        result.add("negativeTags", names(tagRelationService.getTagsForObject(entry, true)));
        JsonObject comment = new JsonObject();
        slice(comment, entry.getComment(), null, null);
        result.add("comment", comment);
        JsonObject payload = new JsonObject();
        slice(payload, lore.text(entry), offset, length);
        result.add("payload", payload);
        if (entry.getRating() != null) {
            result.addProperty("rating", entry.getRating().name());
        }
        // the sections the caller sees (the payload is them one after another); /set-lore-section changes one
        JsonArray sections = new JsonArray();
        for (LoreSection section : lore.sections(entry)) {
            JsonObject row = new JsonObject();
            row.addProperty("name", section.getName());
            row.addProperty("rating", lore.rating(book, entry, section).name());
            row.addProperty("length", section.getContent().length());
            sections.add(row);
        }
        result.add("sections", sections);
        answer(context, result);
    }
}
