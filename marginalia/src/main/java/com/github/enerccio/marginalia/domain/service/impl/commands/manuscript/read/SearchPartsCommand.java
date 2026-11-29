package com.github.enerccio.marginalia.domain.service.impl.commands.manuscript.read;

import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.llm.commons.domain.service.command.CommandContext;
import com.github.enerccio.marginalia.domain.service.search.FulltextHit;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.github.enerccio.marginalia.loc.M_L;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.util.List;

/**
 * {@code /search-parts query [limit]}: the full-text search over the parts of all branches, with snippets.
 * Changes nothing; the answer is JSON text, see {@link ManuscriptReadSupport}.
 */
public class SearchPartsCommand extends ManuscriptReadSupport {

    static final String NAME = "search-parts";

    @Command(commandName = NAME,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "query", type = String.class)}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_SEARCH_PARTS,
            description = M_L.DESC_COMMAND_SEARCH_PARTS,
            llmDescription = M_L.DESC_COMMAND_SEARCH_PARTS_LLM,
            parameters = @MarginaliaParameterText(name = "query", description = M_L.DESC_COMMAND_QUERY_PARAM),
            returns = M_L.DESC_COMMAND_SEARCH_PARTS_RETURN)
    public void searchParts(CommandContext context) throws Exception {
        searchParts(context, context.get("query", String.class), null, false);
    }

    @Command(commandName = NAME,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "query", type = String.class),
                    @CommandParameter(name = "limit", type = Integer.class, optional = true, defaultValue = "50", min = "1", max = "200")}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_SEARCH_PARTS,
            description = M_L.DESC_COMMAND_SEARCH_PARTS,
            llmDescription = M_L.DESC_COMMAND_SEARCH_PARTS_LLM,
            parameters = {@MarginaliaParameterText(name = "query", description = M_L.DESC_COMMAND_QUERY_PARAM),
                    @MarginaliaParameterText(name = "limit", description = M_L.DESC_COMMAND_LIMIT_PARAM)},
            returns = M_L.DESC_COMMAND_SEARCH_PARTS_RETURN)
    public void searchPartsLimit(CommandContext context) throws Exception {
        searchParts(context, context.get("query", String.class), context.get("limit", Integer.class), false);
    }

    @Command(commandName = NAME,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "query", type = String.class),
                    @CommandParameter(name = "limit", type = Integer.class, optional = true, defaultValue = "50", min = "1", max = "200"),
                    @CommandParameter(name = "includeVersions", type = Boolean.class, optional = true, defaultValue = "false")}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_SEARCH_PARTS,
            description = M_L.DESC_COMMAND_SEARCH_PARTS,
            llmDescription = M_L.DESC_COMMAND_SEARCH_PARTS_LLM,
            parameters = {@MarginaliaParameterText(name = "query", description = M_L.DESC_COMMAND_QUERY_PARAM),
                    @MarginaliaParameterText(name = "limit", description = M_L.DESC_COMMAND_LIMIT_PARAM),
                    @MarginaliaParameterText(name = "includeVersions", description = M_L.DESC_COMMAND_INCLUDE_VERSIONS_PARAM)},
            returns = M_L.DESC_COMMAND_SEARCH_PARTS_RETURN)
    public void searchPartsVersions(CommandContext context) throws Exception {
        searchParts(context, context.get("query", String.class), context.get("limit", Integer.class),
                Boolean.TRUE.equals(context.get("includeVersions", Boolean.class)));
    }

    private void searchParts(CommandContext context, String query, Integer limit, boolean includeVersions) throws Exception {
        if (query == null || query.isBlank()) {
            throw new IllegalArgumentException(loc.getValue(M_L.ERROR_SEARCH_TEXT_EMPTY));
        }
        Book book = new Book(context);
        List<FulltextHit> found = chatMessageService.searchFulltext(book.manuscript, query, includeVersions);
        int max = limit(limit);
        StoryTree tree = book.tree();
        JsonArray hits = new JsonArray();
        for (FulltextHit hit : found) {
            ChatMessage message = tree.byId.get(hit.id());
            if (message == null) {
                continue;
            }
            if (hits.size() >= max) {
                break;
            }
            JsonObject row = new JsonObject();
            row.addProperty("handle", message.getUuid());
            row.addProperty("position", tree.depth(message));
            if (!tree.activeIds.contains(message.getId())) {
                row.addProperty("branch", tree.branchOf(message));
            }
            row.addProperty("snippet", hit.snippet());
            if (hit.isVersion()) {
                // the part itself does not have the words, an older version of it has
                JsonObject version = new JsonObject();
                version.addProperty("id", hit.version());
                version.addProperty("time", hit.versionTime().toInstant().toString());
                version.addProperty("source", hit.versionSource().name());
                row.add("version", version);
            }
            hits.add(row);
        }
        JsonObject result = new JsonObject();
        result.addProperty("found", found.size());
        result.add("hits", hits);
        answer(context, result);
    }
}
