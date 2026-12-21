package com.github.enerccio.marginalia.domain.service.impl.commands.lorebook.write;

import com.github.enerccio.llm.commons.domain.service.command.CommandContext;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.model.LoreSection;
import com.github.enerccio.marginalia.domain.model.LoreSections;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.marginalia.domain.service.LorebookEntryService;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.marginalia.loc.M_L;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.apache.commons.lang3.StringUtils;

import java.util.List;

/**
 * {@code /set-lore-section entry section content [rating [position]]}, {@code /rename-lore-section entry section name},
 * {@code /delete-lore-section entry section}: the commands that change one section of the content of an entry. The caller works
 * only with the sections it may see (its content rating limit, see {@link Lore#sections}): the others are not there for it and
 * stay as they are, so a change of what it sees never takes them along.
 */
public class LoreSectionCommands extends LorebookWriteSupport {

    static final String SET_LORE_SECTION = "set-lore-section";
    static final String RENAME_LORE_SECTION = "rename-lore-section";
    static final String DELETE_LORE_SECTION = "delete-lore-section";

    @Command(commandName = SET_LORE_SECTION,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "entry", type = String.class),
                    @CommandParameter(name = "section", type = String.class),
                    @CommandParameter(name = "content", type = String.class)}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_SET_LORE_SECTION,
            description = M_L.DESC_COMMAND_SET_LORE_SECTION,
            llmDescription = M_L.DESC_COMMAND_SET_LORE_SECTION_LLM,
            parameters = {@MarginaliaParameterText(name = "entry", description = M_L.DESC_COMMAND_LORE_ENTRY_HANDLE_PARAM),
                    @MarginaliaParameterText(name = "section", description = M_L.DESC_COMMAND_LORE_SECTION_PARAM),
                    @MarginaliaParameterText(name = "content", description = M_L.DESC_COMMAND_LORE_SECTION_CONTENT_PARAM)},
            returns = M_L.DESC_COMMAND_LORE_SECTION_RETURN)
    public void setLoreSection(CommandContext context) throws Exception {
        setLoreSection(context, ref(context, "entry"), context.get("section", String.class), context.get("content", String.class), null, null);
    }

    @Command(commandName = SET_LORE_SECTION,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "entry", type = String.class),
                    @CommandParameter(name = "section", type = String.class),
                    @CommandParameter(name = "content", type = String.class),
                    @CommandParameter(name = "rating", type = String.class)}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_SET_LORE_SECTION,
            description = M_L.DESC_COMMAND_SET_LORE_SECTION,
            llmDescription = M_L.DESC_COMMAND_SET_LORE_SECTION_LLM,
            parameters = {@MarginaliaParameterText(name = "entry", description = M_L.DESC_COMMAND_LORE_ENTRY_HANDLE_PARAM),
                    @MarginaliaParameterText(name = "section", description = M_L.DESC_COMMAND_LORE_SECTION_PARAM),
                    @MarginaliaParameterText(name = "content", description = M_L.DESC_COMMAND_LORE_SECTION_CONTENT_PARAM),
                    @MarginaliaParameterText(name = "rating", description = M_L.DESC_COMMAND_LORE_SECTION_RATING_PARAM)},
            returns = M_L.DESC_COMMAND_LORE_SECTION_RETURN)
    public void setLoreSectionRating(CommandContext context) throws Exception {
        setLoreSection(context, ref(context, "entry"), context.get("section", String.class), context.get("content", String.class),
                context.get("rating", String.class), null);
    }

    @Command(commandName = SET_LORE_SECTION,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "entry", type = String.class),
                    @CommandParameter(name = "section", type = String.class),
                    @CommandParameter(name = "content", type = String.class),
                    @CommandParameter(name = "rating", type = String.class),
                    @CommandParameter(name = "position", type = Integer.class, optional = true, min = "1")}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_SET_LORE_SECTION,
            description = M_L.DESC_COMMAND_SET_LORE_SECTION,
            llmDescription = M_L.DESC_COMMAND_SET_LORE_SECTION_LLM,
            parameters = {@MarginaliaParameterText(name = "entry", description = M_L.DESC_COMMAND_LORE_ENTRY_HANDLE_PARAM),
                    @MarginaliaParameterText(name = "section", description = M_L.DESC_COMMAND_LORE_SECTION_PARAM),
                    @MarginaliaParameterText(name = "content", description = M_L.DESC_COMMAND_LORE_SECTION_CONTENT_PARAM),
                    @MarginaliaParameterText(name = "rating", description = M_L.DESC_COMMAND_LORE_SECTION_RATING_PARAM),
                    @MarginaliaParameterText(name = "position", description = M_L.DESC_COMMAND_LORE_SECTION_POSITION_PARAM)},
            returns = M_L.DESC_COMMAND_LORE_SECTION_RETURN)
    public void setLoreSectionPosition(CommandContext context) throws Exception {
        setLoreSection(context, ref(context, "entry"), context.get("section", String.class), context.get("content", String.class),
                context.get("rating", String.class), context.get("position", Integer.class));
    }

    @Command(commandName = RENAME_LORE_SECTION,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "entry", type = String.class),
                    @CommandParameter(name = "section", type = String.class),
                    @CommandParameter(name = "name", type = String.class)}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_RENAME_LORE_SECTION,
            description = M_L.DESC_COMMAND_RENAME_LORE_SECTION,
            llmDescription = M_L.DESC_COMMAND_RENAME_LORE_SECTION_LLM,
            parameters = {@MarginaliaParameterText(name = "entry", description = M_L.DESC_COMMAND_LORE_ENTRY_HANDLE_PARAM),
                    @MarginaliaParameterText(name = "section", description = M_L.DESC_COMMAND_LORE_SECTION_PARAM),
                    @MarginaliaParameterText(name = "name", description = M_L.DESC_COMMAND_LORE_SECTION_NEW_NAME_PARAM)},
            returns = M_L.DESC_COMMAND_LORE_SECTION_RETURN)
    public void renameLoreSection(CommandContext context) throws Exception {
        Lore lore = new Lore(new Book(context));
        Lore.Found found = entry(lore, ref(context, "entry"));
        LorebookEntry entry = found.entry();
        LoreSection section = visible(lore, entry, context.get("section", String.class));
        String name = StringUtils.strip(context.get("name", String.class));
        if (StringUtils.isBlank(name)) {
            throw new IllegalArgumentException(loc.getValue(M_L.ERROR_COMMAND_NOTHING_TO_CHANGE));
        }
        LoreSection other = entry.getSections().named(name);
        if (other != null && other != section) {
            throw new IllegalArgumentException(String.format(loc.getValue(M_L.ERROR_COMMAND_SECTION_NAME_TAKEN), name));
        }
        section.setName(name);
        answer(context, lore, entry, lorebookEntryService.update(entry));
    }

    @Command(commandName = DELETE_LORE_SECTION,
            dataSeverity = CommandDataSeverity.DESTRUCTIVE,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "entry", type = String.class),
                    @CommandParameter(name = "section", type = String.class)}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_DELETE_LORE_SECTION,
            description = M_L.DESC_COMMAND_DELETE_LORE_SECTION,
            llmDescription = M_L.DESC_COMMAND_DELETE_LORE_SECTION_LLM,
            parameters = {@MarginaliaParameterText(name = "entry", description = M_L.DESC_COMMAND_LORE_ENTRY_HANDLE_PARAM),
                    @MarginaliaParameterText(name = "section", description = M_L.DESC_COMMAND_LORE_SECTION_PARAM)},
            returns = M_L.DESC_COMMAND_LORE_SECTION_RETURN)
    public void deleteLoreSection(CommandContext context) throws Exception {
        Lore lore = new Lore(new Book(context));
        Lore.Found found = entry(lore, ref(context, "entry"));
        LorebookEntry entry = found.entry();
        LoreSection section = visible(lore, entry, context.get("section", String.class));
        if (!confirmed(context, String.format(loc.getValue(M_L.MSG_COMMAND_DELETE_LORE_SECTION_CONFIRM), section.getName(), entry.getName()))) {
            return;
        }
        entry.getSections().remove(section);
        answer(context, lore, entry, lorebookEntryService.update(entry));
    }

    /**
     * Changes the section the caller sees, or adds it: a new one goes at the end of the sections it sees, or before the one at
     * {@code position} (counted among them); an existing one moves there when a position is given.
     */
    private void setLoreSection(CommandContext context, String handle, String name, String content, String rating, Integer position)
            throws Exception {
        Lore lore = new Lore(new Book(context));
        Lore.Found found = entry(lore, handle);
        LorebookEntry entry = found.entry();
        if (StringUtils.isBlank(name)) {
            throw new IllegalArgumentException(String.format(loc.getValue(M_L.ERROR_COMMAND_NO_SUCH_SECTION), "", entry.getName(), seen(lore, entry)));
        }
        ContentRating wanted = StringUtils.isBlank(rating) ? null : ContentRating.parse(rating);
        if (StringUtils.isNotBlank(rating) && wanted == null) {
            throw new IllegalArgumentException(String.format(loc.getValue(M_L.ERROR_COMMAND_UNKNOWN_RATING), rating));
        }
        LoreSections sections = entry.getSections();
        LoreSection section = sections.named(name);
        boolean seen = section != null && lore.sections(entry).contains(section);
        if (section != null && !seen) {
            // the name of a section the caller does not see: it is not there for it, but the name is not free either
            throw new IllegalArgumentException(String.format(loc.getValue(M_L.ERROR_COMMAND_SECTION_NAME_TAKEN), name.strip()));
        }
        if (section == null) {
            section = new LoreSection(name.strip(), null, "");
        }
        if (StringUtils.isNotBlank(rating)) {
            section.setRating(wanted);
        }
        // the caller can't write what it may not see itself
        ContentRating result = lore.rating(found.book(), entry, section);
        if (lore.limit != null && !lore.limit.allows(result)) {
            throw new IllegalArgumentException(String.format(loc.getValue(M_L.ERROR_COMMAND_RATING_ABOVE_LIMIT), result.name(), lore.limit.name()));
        }
        section.setContent(content == null ? "" : content);
        if (!seen || position != null) {
            sections.remove(section);
            List<LoreSection> visible = lore.sections(entry);
            int at;
            if (position != null && position >= 1 && position <= visible.size()) {
                at = sections.indexOf(visible.get(position - 1));
            } else {
                at = visible.isEmpty() ? sections.size() : sections.indexOf(visible.getLast()) + 1;
            }
            sections.add(at, section);
        }
        answer(context, lore, entry, lorebookEntryService.update(entry));
    }

    /** The section of the entry the caller sees with the name, else an error that names the ones it sees. */
    private LoreSection visible(Lore lore, LorebookEntry entry, String name) {
        LoreSection section = entry.getSections().named(name);
        if (section == null || !lore.sections(entry).contains(section)) {
            throw new IllegalArgumentException(String.format(loc.getValue(M_L.ERROR_COMMAND_NO_SUCH_SECTION),
                    StringUtils.defaultString(name), entry.getName(), seen(lore, entry)));
        }
        return section;
    }

    private static String seen(Lore lore, LorebookEntry entry) {
        return String.join(", ", lore.sections(entry).stream().map(LoreSection::getName).toList());
    }

    private void answer(CommandContext context, Lore lore, LorebookEntry entry, LorebookEntryService.EntrySaved saved) throws Exception {
        JsonObject result = new JsonObject();
        result.addProperty("handle", saved.entry().getUuid());
        result.addProperty("name", saved.entry().getName());
        JsonArray sections = new JsonArray();
        for (LoreSection section : lore.sections(saved.entry())) {
            sections.add(section.getName());
        }
        result.add("sections", sections);
        result.add("problems", problems(saved.problems()));
        changed();
        answer(context, result);
    }
}
