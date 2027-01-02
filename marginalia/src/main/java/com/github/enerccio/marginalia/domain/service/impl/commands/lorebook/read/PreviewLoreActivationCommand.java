package com.github.enerccio.marginalia.domain.service.impl.commands.lorebook.read;

import com.github.enerccio.marginalia.domain.service.command.CommandScope;
import com.github.enerccio.marginalia.domain.collections.InsertionMode;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.marginalia.domain.components.LoreConditions;
import com.github.enerccio.marginalia.domain.components.TurnInput;
import com.github.enerccio.marginalia.domain.model.impl.*;
import com.github.enerccio.llm.commons.domain.model.impl.*;
import com.github.enerccio.llm.commons.domain.service.InferenceService;
import com.github.enerccio.marginalia.domain.service.LorebookActivationService;
import com.github.enerccio.marginalia.domain.service.LorebookActivationService.Form;
import com.github.enerccio.marginalia.domain.service.impl.generation.dto.OfferedLore;
import com.github.enerccio.marginalia.domain.service.LorebookActivationService.Reason;
import com.github.enerccio.marginalia.domain.service.LorebookActivationService.Verdict;
import com.github.enerccio.llm.commons.domain.service.TemplateService;
import com.github.enerccio.llm.commons.domain.service.command.CommandContext;
import com.github.enerccio.marginalia.domain.service.impl.generation.dto.LorebookEntryVerdict;
import com.github.enerccio.llm.commons.domain.service.impl.inference.tokenizer.JavaTokkitStrategy;
import com.github.enerccio.marginalia.domain.templates.LorebookTemplateData;
import com.github.enerccio.llm.commons.domain.templates.TemplateContext;
import com.github.enerccio.llm.commons.domain.templates.TemplateVariables;
import com.github.enerccio.marginalia.domain.templates.UserPromptData;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.*;
import java.util.stream.Collectors;
import com.github.enerccio.marginalia.domain.templates.StoryTemplateContext;

/**
 * {@code /preview-lore-activation text [limit]}, {@code /preview-lore-activation part [branch [limit]]}: which entries of
 * the lorebooks the generation would use for a text, or for a turn like the one that made a part, and why - the rules of
 * the generation step ({@link LorebookActivationService}), the scan depth of the lorebook included (an entry used by the
 * content of other entries says so in its reason and has {@code scanDepth}, the pass) - and the lore text and its tokens
 * that would reach the prompt.
 * Changes nothing; the answer is JSON text, see {@link LorebookReadSupport}.
 * <p>
 * With a part the text the filters are looked for in is the user prompt of the book rendered from the turn input stored
 * with that part (instructions, scene, point of view, who is present); the rest of the story is not part of the template
 * context, so a payload that uses it renders without. With a text, that text is used as it is.
 */
public class PreviewLoreActivationCommand extends LorebookReadSupport {

    /**
     * The activation is tried on the parts of a story, which a lorebook agent does not have.
     */
    @Override
    public boolean isForLorebookAgents(String commandName) {
        return false;
    }


    private static final Logger log = LoggerFactory.getLogger(PreviewLoreActivationCommand.class);

    static final String NAME = "preview-lore-activation";

    @Autowired
    private LorebookActivationService activationService;

    @Autowired
    private TemplateService templateService;

    @Command(commandName = NAME,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "text", type = String.class)}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_PREVIEW_LORE_ACTIVATION,
            description = M_L.DESC_COMMAND_PREVIEW_LORE_ACTIVATION,
            llmDescription = M_L.DESC_COMMAND_PREVIEW_LORE_ACTIVATION_LLM,
            parameters = @MarginaliaParameterText(name = "text", description = M_L.DESC_COMMAND_PREVIEW_TEXT_PARAM),
            returns = M_L.DESC_COMMAND_PREVIEW_LORE_ACTIVATION_RETURN)
    public void previewText(CommandContext context) throws Exception {
        preview(context, context.get("text", String.class), null, null, null);
    }

    @Command(commandName = NAME,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "text", type = String.class),
                    @CommandParameter(name = "limit", type = Integer.class, optional = true, defaultValue = "50", min = "1", max = "200")}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_PREVIEW_LORE_ACTIVATION,
            description = M_L.DESC_COMMAND_PREVIEW_LORE_ACTIVATION,
            llmDescription = M_L.DESC_COMMAND_PREVIEW_LORE_ACTIVATION_LLM,
            parameters = {@MarginaliaParameterText(name = "text", description = M_L.DESC_COMMAND_PREVIEW_TEXT_PARAM),
                    @MarginaliaParameterText(name = "limit", description = M_L.DESC_COMMAND_LIMIT_PARAM)},
            returns = M_L.DESC_COMMAND_PREVIEW_LORE_ACTIVATION_RETURN)
    public void previewTextLimit(CommandContext context) throws Exception {
        preview(context, context.get("text", String.class), null, null, context.get("limit", Integer.class));
    }

    @Command(commandName = NAME,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "part", type = String.class),
                    @CommandParameter(name = "branch", type = String.class),
                    @CommandParameter(name = "limit", type = Integer.class, optional = true, defaultValue = "50", min = "1", max = "200")}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_PREVIEW_LORE_ACTIVATION,
            description = M_L.DESC_COMMAND_PREVIEW_LORE_ACTIVATION,
            llmDescription = M_L.DESC_COMMAND_PREVIEW_LORE_ACTIVATION_LLM,
            parameters = {@MarginaliaParameterText(name = "part", description = M_L.DESC_COMMAND_PART_PARAM),
                    @MarginaliaParameterText(name = "branch", description = M_L.DESC_COMMAND_BRANCH_PARAM),
                    @MarginaliaParameterText(name = "limit", description = M_L.DESC_COMMAND_LIMIT_PARAM)},
            returns = M_L.DESC_COMMAND_PREVIEW_LORE_ACTIVATION_RETURN)
    public void previewPartLimit(CommandContext context) throws Exception {
        preview(context, null, ref(context, "part"), ref(context, "branch"), context.get("limit", Integer.class));
    }

    private void preview(CommandContext context, String text, String position, String branch, Integer limit) throws Exception {
        if (position == null && isHandle(text)) {
            // the handle of a part is the part
            position = text.strip();
            text = null;
        }
        Book book = new Book(context);
        Manuscript manuscript = book.manuscript;
        Lore lore = new Lore(book);
        Lorebook root = lore.book(null);

        Book.Located at = position == null ? null : book.locate(position, branch);
        ChatMessage part = at == null ? null : at.message();
        TurnInput input = part == null ? null : new TurnInput(part.getSceneSetting(), part.getPovCharacter(),
                part.getPresentCharacters(), part.getInstructions(), part.getNarrativePov());
        StoryTemplateContext templateContext = templateContext(manuscript, input, part);
        String matched = part == null ? StringUtils.defaultString(text) : userPrompt(manuscript, input, templateContext);

        List<String> bookTags = tagRelationService.getTagsForObject(manuscript).stream().map(Tag::getValue).toList();
        List<Lorebook> books = activationService.collectLorebooks(root, CommandScope.of(context).getRatingLimit());
        Map<Long, Lorebook> bookOf = new HashMap<>();
        for (Lorebook l : books) {
            for (LorebookEntry entry : l.getCachedEntries()) {
                bookOf.put(entry.getId(), l);
            }
        }

        LorebookTemplateData data = new LorebookTemplateData();
        if (input != null) {
            data.setPovCharacter(input.povCharacter());
            data.setSceneSetting(input.sceneSetting());
            data.setPresentCharacters(input.presentCharacters());
            data.setInstructions(input.instructions());
        } else {
            // a text without a part is the instructions of the turn
            data.setInstructions(text);
            templateContext.setInstructions(text);
        }
        data.setNarrativePov(templateContext.getNarrativePov());
        data.setNarrativeTense(templateContext.getNarrativeTense());
        data.setStyle(templateContext.getStyle());
        data.setTemplateContext(templateContext);

        int max = limit(limit);
        JsonArray activated = new JsonArray();
        JsonArray skipped = new JsonArray();
        int activatedCount = 0;
        int skippedCount = 0;
        Map<Reason, Integer> byReason = new EnumMap<>(Reason.class);
        // names the entries sent in short as the generation does
        OfferedLore offered = new OfferedLore();
        StringBuilder loreBlock = new StringBuilder();
        StringBuilder userBlock = new StringBuilder();
        // the story before the turn, as far back as an entry looks: for a part the ones in front of it
        ChatMessage storyEnd = part != null ? part : manuscript.getActiveLeaf();
        LorebookActivationService.StoryText story = activationService.storyText(activationService.orderedEntries(books), storyEnd, part != null);
        // the number of the part the turn creates, for the entries that are limited to some parts
        Integer turnPosition = activationService.positionNeeded(activationService.orderedEntries(books))
                ? activationService.turnPosition(storyEnd, part != null) : null;
        for (LorebookEntryVerdict decided : activationService.evaluateAll(root, books, bookTags, matched, story, turnPosition, new LoreConditions(data))) {
            LorebookEntry entry = decided.entry();
            Verdict verdict = decided.verdict();
            Lorebook owner = bookOf.get(entry.getId());
            JsonObject row = new JsonObject();
            row.addProperty("lorebook", lore.number(owner));
            row.addProperty("entry", numberOf(lore, owner, entry));
            row.addProperty("handle", entry.getUuid());
            row.addProperty("name", entry.getName());
            row.addProperty("reason", verdict.reason().name());
            if (verdict.detail() != null) {
                row.addProperty("detail", verdict.detail());
            }
            Form form = LorebookActivationService.formOf(entry, verdict);
            if (form != Form.NONE) {
                String full = activationService.renderPayload(entry, form == Form.SHORT ? data.fork() : data, CommandScope.of(context).getRatingLimit());
                String payload = full;
                if (form == Form.SHORT) {
                    payload = activationService.renderShortVersion(entry, data);
                    if (StringUtils.isNoneBlank(payload, full)) {
                        payload = OfferedLore.block(offered.offer(entry.getUuid(), entry.getName(), full, 0).label(), payload.strip());
                    }
                }
                row.addProperty("sentAs", form.name());
                if (StringUtils.isNotBlank(payload)) {
                    StringBuilder block = entry.getInsertionMode() == InsertionMode.IN_LORE_BLOCK ? loreBlock : userBlock;
                    block.append(payload).append("\n\n");
                }
                row.addProperty("order", entry.getOrder());
                if (decided.depth() > 0) {
                    row.addProperty("scanDepth", decided.depth());
                }
                row.addProperty("insertion", entry.getInsertionMode().name());
                if (++activatedCount <= max) {
                    activated.add(row);
                }
            } else {
                byReason.merge(verdict.reason(), 1, Integer::sum);
                if (++skippedCount <= max) {
                    skipped.add(row);
                }
            }
        }

        JsonObject result = new JsonObject();
        result.addProperty("source", part == null ? "text" : "part");
        if (part != null) {
            result.addProperty("part", at.position());
            result.addProperty("handle", part.getUuid());
        }
        result.addProperty("matchedTextLength", matched.length());
        result.addProperty("activatedCount", activatedCount);
        result.add("activated", activated);
        result.addProperty("notActivatedCount", skippedCount);
        JsonObject reasons = new JsonObject();
        byReason.forEach((reason, count) -> reasons.addProperty(reason.name(), count));
        result.add("notActivatedByReason", reasons);
        result.add("notActivated", skipped);
        String lorePart = loreBlock.toString().trim();
        String userPart = userBlock.toString().trim();
        result.addProperty("loreBlock", lorePart);
        result.addProperty("loreBlockTokens", tokens(manuscript, lorePart));
        result.addProperty("userPromptLore", userPart);
        result.addProperty("userPromptLoreTokens", tokens(manuscript, userPart));
        answer(context, result);
    }

    /**
     * The number of the entry in its lorebook, the one {@code list-lore-entries} gives.
     */
    private int numberOf(Lore lore, Lorebook owner, LorebookEntry entry) throws Exception {
        List<LorebookEntry> all = lore.entries(owner);
        for (int i = 0; i < all.size(); i++) {
            if (Objects.equals(all.get(i).getId(), entry.getId())) {
                return i + 1;
            }
        }
        return 0;
    }

    /**
     * What the templates of a turn can read, as far as it can be known without the generation: the book, the settings
     * of the narration, the turn and the variables of the book and of the branch up to the part.
     */
    private StoryTemplateContext templateContext(Manuscript manuscript, TurnInput input, ChatMessage part) throws Exception {
        StoryTemplateContext context = new StoryTemplateContext();
        if (input != null) {
            context.setPovCharacter(input.povCharacter());
            context.setPresentCharacters(input.presentCharacters());
            context.setSceneSetting(input.sceneSetting());
            context.setInstructions(input.instructions());
        }
        String pov = manuscriptService.getPov(manuscript);
        context.setNarrativePov(input == null ? pov : input.narrativePovOr(pov));
        context.setNarrativeTense(manuscriptService.getTense(manuscript));
        context.setStyle(manuscriptService.getStyle(manuscript));
        context.setManuscriptName(manuscript.getName());
        context.setManuscriptDescription(manuscript.getDescription());
        context.setPickSeed(String.valueOf(manuscript.getId()));
        context.setGenerationType("normal");
        context.getVariables().loadFrom(TemplateVariables.Scope.GLOBAL, manuscript.getAttributes());
        if (part != null) {
            context.getVariables().loadFrom(TemplateVariables.Scope.LOCAL, part.getAttributes());
        }
        return context;
    }

    /**
     * The user prompt of the book for the turn, which is what the filters of the entries are looked for in. A template
     * that fails to render is replaced by the plain fields of the turn.
     */
    private String userPrompt(Manuscript manuscript, TurnInput input, StoryTemplateContext context) throws Exception {
        UserPromptData data = new UserPromptData();
        data.setInstructions(input.instructions());
        data.setPovCharacter(input.povCharacter());
        data.setPresentCharacters(input.presentCharacters());
        data.setSceneSetting(input.sceneSetting());
        data.setNarrativePovOverride(input.narrativePov());
        data.setTemplateContext(context);
        try {
            String rendered = templateService.processTemplate(manuscriptService.getUserPrompt(manuscript), "userPrompt", data);
            return rendered == null ? "" : rendered;
        } catch (Exception e) {
            log.debug("The user prompt of the book did not render: {}", e.getMessage());
            return Arrays.asList(input.instructions(), input.sceneSetting(), input.povCharacter(), input.presentCharacters())
                    .stream().filter(StringUtils::isNotBlank).collect(Collectors.joining("\n"));
        }
    }

    private long tokens(Manuscript manuscript, String text) throws Exception {
        if (text.isEmpty()) {
            return 0;
        }
        AI ai = manuscript.getAi();
        InferenceService inferenceService = ai == null ? null : inferenceServices.forAI(ai);
        return inferenceService == null ? new JavaTokkitStrategy().countTokens(null, text) : inferenceService.countTokens(text);
    }
}
