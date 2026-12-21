package com.github.enerccio.marginalia.domain.service.impl.commands;

import com.github.enerccio.marginalia.domain.service.command.LorebookAgentCommands;
import com.github.enerccio.marginalia.domain.service.command.CommandScope;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.LorebookReplaceService;
import com.github.enerccio.marginalia.domain.service.LorebookService;
import com.github.enerccio.marginalia.domain.service.ContentGate;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.service.ManuscriptService;
import com.github.enerccio.llm.commons.domain.service.command.CommandContext;
import com.github.enerccio.llm.commons.domain.service.search.replace.TextSearch.InvalidSearchException;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.marginalia.utils.CommandUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;

/**
 * {@code /search-replace-lore-entries search replace [regex [caseSensitive]]}: the search and replace dialog of the
 * lorebook as a command, for the lorebook of the book that is open (the entries' name, text and comment). The options
 * that are left out have the defaults of the dialog: no regex, case sensitive. Like
 * {@link SearchReplaceChatMessageCommand} it is {@code async}, asks the user to confirm the number of matches (there is
 * no preview), can't be stopped while it replaces and works only with a book window open. Fails when the book has no
 * lorebook.
 */
@Configurable
public class SearchReplaceLoreEntryCommand implements LorebookAgentCommands {

    static final String NAME = "search-replace-lore-entries";

    @Autowired
    private ContentGate contentGate;

    @Autowired
    private LorebookReplaceService replaceService;

    @Autowired
    private ManuscriptService manuscriptService;

    @Autowired
    private LorebookService lorebookService;

    @Autowired
    private Localization loc;

    @Command(commandName = NAME, async = true,
            dataSeverity = CommandDataSeverity.DESTRUCTIVE,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "search", type = String.class),
                    @CommandParameter(name = "replace", type = String.class)}),
            returns = @CommandReturn(name = "message", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_SEARCH_REPLACE_LOREBOOK,
            description = M_L.DESC_COMMAND_SEARCH_REPLACE_LOREBOOK,
            llmDescription = M_L.DESC_COMMAND_SEARCH_REPLACE_LOREBOOK_LLM,
            parameters = {@MarginaliaParameterText(name = "search", description = M_L.DESC_COMMAND_SEARCH_PARAM),
                    @MarginaliaParameterText(name = "replace", description = M_L.DESC_COMMAND_REPLACE_PARAM)},
            returns = M_L.DESC_COMMAND_SEARCH_REPLACE_LOREBOOK_RETURN)
    public void replace(CommandContext context) throws Exception {
        run(context, false, true, null, false);
    }

    @Command(commandName = NAME, async = true,
            dataSeverity = CommandDataSeverity.DESTRUCTIVE,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "search", type = String.class),
                    @CommandParameter(name = "replace", type = String.class),
                    @CommandParameter(name = "regex", type = Boolean.class, optional = true, defaultValue = "false")}),
            returns = @CommandReturn(name = "message", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_SEARCH_REPLACE_LOREBOOK,
            description = M_L.DESC_COMMAND_SEARCH_REPLACE_LOREBOOK,
            llmDescription = M_L.DESC_COMMAND_SEARCH_REPLACE_LOREBOOK_LLM,
            parameters = {@MarginaliaParameterText(name = "search", description = M_L.DESC_COMMAND_SEARCH_PARAM),
                    @MarginaliaParameterText(name = "replace", description = M_L.DESC_COMMAND_REPLACE_PARAM),
                    @MarginaliaParameterText(name = "regex", description = M_L.DESC_COMMAND_REGEX_PARAM)},
            returns = M_L.DESC_COMMAND_SEARCH_REPLACE_LOREBOOK_RETURN)
    public void replaceRegex(CommandContext context) throws Exception {
        run(context, context.get("regex", Boolean.class), true, null, false);
    }

    @Command(commandName = NAME, async = true,
            dataSeverity = CommandDataSeverity.DESTRUCTIVE,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "search", type = String.class),
                    @CommandParameter(name = "replace", type = String.class),
                    @CommandParameter(name = "regex", type = Boolean.class, optional = true, defaultValue = "false"),
                    @CommandParameter(name = "caseSensitive", type = Boolean.class, optional = true, defaultValue = "true")}),
            returns = @CommandReturn(name = "message", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_SEARCH_REPLACE_LOREBOOK,
            description = M_L.DESC_COMMAND_SEARCH_REPLACE_LOREBOOK,
            llmDescription = M_L.DESC_COMMAND_SEARCH_REPLACE_LOREBOOK_LLM,
            parameters = {@MarginaliaParameterText(name = "search", description = M_L.DESC_COMMAND_SEARCH_PARAM),
                    @MarginaliaParameterText(name = "replace", description = M_L.DESC_COMMAND_REPLACE_PARAM),
                    @MarginaliaParameterText(name = "regex", description = M_L.DESC_COMMAND_REGEX_PARAM),
                    @MarginaliaParameterText(name = "caseSensitive", description = M_L.DESC_COMMAND_CASE_SENSITIVE_PARAM)},
            returns = M_L.DESC_COMMAND_SEARCH_REPLACE_LOREBOOK_RETURN)
    public void replaceCase(CommandContext context) throws Exception {
        run(context, context.get("regex", Boolean.class), context.get("caseSensitive", Boolean.class), null, false);
    }

    @Command(commandName = NAME, async = true,
            dataSeverity = CommandDataSeverity.DESTRUCTIVE,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "search", type = String.class),
                    @CommandParameter(name = "replace", type = String.class),
                    @CommandParameter(name = "regex", type = Boolean.class, optional = true, defaultValue = "false"),
                    @CommandParameter(name = "caseSensitive", type = Boolean.class, optional = true, defaultValue = "true"),
                    @CommandParameter(name = "maxHits", type = Integer.class, optional = true, min = "1")}),
            returns = @CommandReturn(name = "message", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_SEARCH_REPLACE_LOREBOOK,
            description = M_L.DESC_COMMAND_SEARCH_REPLACE_LOREBOOK,
            llmDescription = M_L.DESC_COMMAND_SEARCH_REPLACE_LOREBOOK_LLM,
            parameters = {@MarginaliaParameterText(name = "search", description = M_L.DESC_COMMAND_SEARCH_PARAM),
                    @MarginaliaParameterText(name = "replace", description = M_L.DESC_COMMAND_REPLACE_PARAM),
                    @MarginaliaParameterText(name = "regex", description = M_L.DESC_COMMAND_REGEX_PARAM),
                    @MarginaliaParameterText(name = "caseSensitive", description = M_L.DESC_COMMAND_CASE_SENSITIVE_PARAM),
                    @MarginaliaParameterText(name = "maxHits", description = M_L.DESC_COMMAND_MAX_HITS_PARAM)},
            returns = M_L.DESC_COMMAND_SEARCH_REPLACE_LOREBOOK_RETURN)
    public void replaceMaxHits(CommandContext context) throws Exception {
        run(context, context.get("regex", Boolean.class), context.get("caseSensitive", Boolean.class),
                context.get("maxHits", Integer.class), false);
    }

    @Command(commandName = NAME, async = true,
            dataSeverity = CommandDataSeverity.DESTRUCTIVE,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "search", type = String.class),
                    @CommandParameter(name = "replace", type = String.class),
                    @CommandParameter(name = "regex", type = Boolean.class, optional = true, defaultValue = "false"),
                    @CommandParameter(name = "caseSensitive", type = Boolean.class, optional = true, defaultValue = "true"),
                    @CommandParameter(name = "maxHits", type = Integer.class, optional = true, min = "1"),
                    @CommandParameter(name = "dryRun", type = Boolean.class, optional = true, defaultValue = "false")}),
            returns = @CommandReturn(name = "message", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_SEARCH_REPLACE_LOREBOOK,
            description = M_L.DESC_COMMAND_SEARCH_REPLACE_LOREBOOK,
            llmDescription = M_L.DESC_COMMAND_SEARCH_REPLACE_LOREBOOK_LLM,
            parameters = {@MarginaliaParameterText(name = "search", description = M_L.DESC_COMMAND_SEARCH_PARAM),
                    @MarginaliaParameterText(name = "replace", description = M_L.DESC_COMMAND_REPLACE_PARAM),
                    @MarginaliaParameterText(name = "regex", description = M_L.DESC_COMMAND_REGEX_PARAM),
                    @MarginaliaParameterText(name = "caseSensitive", description = M_L.DESC_COMMAND_CASE_SENSITIVE_PARAM),
                    @MarginaliaParameterText(name = "maxHits", description = M_L.DESC_COMMAND_MAX_HITS_PARAM),
                    @MarginaliaParameterText(name = "dryRun", description = M_L.DESC_COMMAND_DRY_RUN_PARAM)},
            returns = M_L.DESC_COMMAND_SEARCH_REPLACE_LOREBOOK_RETURN)
    public void replaceDryRun(CommandContext context) throws Exception {
        run(context, context.get("regex", Boolean.class), context.get("caseSensitive", Boolean.class),
                context.get("maxHits", Integer.class), context.get("dryRun", Boolean.class));
    }

    private void run(CommandContext context, boolean regex, boolean caseSensitive, Integer maxHits, boolean dryRun) throws Exception {
        Manuscript manuscript = CommandScope.of(context).getManuscript();
        if (manuscript == null) {
            throw new IllegalStateException(loc.getValue(M_L.ERROR_COMMAND_NO_BOOK_OPEN));
        }
        Lorebook lorebook = manuscript.getLorebook() == null ? null
                : lorebookService.findForUser(manuscript.getLorebook().getUuid());
        if (lorebook == null) {
            throw new IllegalStateException(loc.getValue(M_L.ERROR_COMMAND_NO_LOREBOOK));
        }
        String search = context.get("search", String.class);
        String replacement = context.get("replace", String.class);
        if (search == null || search.isEmpty()) {
            throw new IllegalArgumentException(loc.getValue(M_L.ERROR_SEARCH_TEXT_EMPTY));
        }
        if (replacement == null) {
            replacement = "";
        }

        context.setStatus(loc.getValue(M_L.MSG_COMMAND_SEARCHING));
        LorebookReplaceService.Plan plan;
        try {
            // a caller with a content rating limit searches only the lorebooks it sees
            ContentRating limit = CommandScope.of(context).getRatingLimit();
            Set<Long> visible = null;
            if (limit != null) {
                visible = new HashSet<>();
                for (Lorebook book : contentGate.visible(lorebook, limit)) {
                    visible.add(book.getId());
                }
            }
            plan = replaceService.plan(lorebook, new LorebookReplaceService.Options(search, replacement, regex,
                    caseSensitive), visible, limit, SearchReplaceCommands.progress(context));
        } catch (CancellationException e) {
            return;
        } catch (InvalidSearchException e) {
            throw new IllegalArgumentException(String.format(loc.getValue(e.getKind() == InvalidSearchException.Kind.SEARCH
                    ? M_L.ERROR_INVALID_REGEX : M_L.ERROR_INVALID_REPLACEMENT), e.getMessage()), e);
        }
        if (context.isTerminated()) {
            return;
        }
        if (plan.items().isEmpty()) {
            context.setReturn(loc.getValue(M_L.MSG_SEARCH_NOTHING_FOUND));
            return;
        }

        context.setStatus(null);
        context.setSubStatus(null);
        if (dryRun) {
            // only the numbers and a few matches, to decide whether the replace is wanted
            context.setReturn(String.format(loc.getValue(M_L.MSG_COMMAND_REPLACE_DRY_RUN), plan.hitCount(), plan.items().size())
                    + SearchReplaceCommands.samples(plan.items().stream().flatMap(item -> item.hits().stream()).toList()));
            return;
        }
        if (maxHits != null && plan.hitCount() > maxHits) {
            throw new IllegalArgumentException(String.format(loc.getValue(M_L.ERROR_COMMAND_TOO_MANY_HITS), plan.hitCount(), maxHits));
        }
        // there is no preview, so the user decides on the numbers
        String question = String.format(loc.getValue(M_L.MSG_COMMAND_REPLACE_CONFIRM), plan.hitCount(),
                plan.items().size(), SearchReplaceCommands.shorten(search), SearchReplaceCommands.shorten(replacement));
        if (!confirm(context, question)) {
            if (!context.isTerminated()) {
                context.setReturn(loc.getValue(M_L.MSG_COMMAND_REPLACE_CANCELLED));
            }
            return;
        }

        // one transaction that is finished or rolled back as a whole, the user can't stop it half way
        context.setUninterruptable(true);
        context.setStatus(loc.getValue(M_L.MSG_COMMAND_REPLACING));
        LorebookReplaceService.Result result = replaceService.apply(lorebook, plan, SearchReplaceCommands.NO_STOP);
        CommandUtils.reloadManuscriptWindow();

        String message = String.format(loc.getValue(M_L.MSG_REPLACE_DONE), result.hits(), result.changed());
        context.setReturn(result.skipped() == 0 ? message
                : message + "\n" + String.format(loc.getValue(M_L.MSG_REPLACE_SKIPPED), result.skipped()));
    }

    /**
     * Asks the user whether to replace. A hook for tests, which have no browser to ask in.
     */
    protected boolean confirm(CommandContext context, String question) throws Exception {
        return context.confirm(question);
    }

}
