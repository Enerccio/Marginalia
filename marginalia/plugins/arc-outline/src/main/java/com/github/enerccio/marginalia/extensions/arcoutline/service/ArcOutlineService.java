package com.github.enerccio.marginalia.extensions.arcoutline.service;

import com.github.enerccio.marginalia.domain.service.ContentGate;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.enerccio.marginalia.domain.collections.DestructiveCommandMode;
import com.github.enerccio.marginalia.domain.collections.RevisionSource;
import com.github.enerccio.marginalia.domain.components.RevisionOrigin;
import com.github.enerccio.marginalia.domain.model.impl.*;
import com.github.enerccio.llm.commons.domain.model.impl.*;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.marginalia.domain.service.agent.CommandCage;
import com.github.enerccio.marginalia.domain.service.agent.CommandFunctions;
import com.github.enerccio.llm.commons.domain.service.function.FunctionSet;
import com.github.enerccio.llm.commons.domain.service.inference.LLMChatMessage;
import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.llm.commons.domain.service.structured.SchemaCheck;
import com.github.enerccio.llm.commons.domain.service.structured.StructuredOutputs;
import com.github.enerccio.llm.commons.domain.service.tool.ToolRequest;
import com.github.enerccio.llm.commons.domain.service.tool.ToolSelection;
import com.github.enerccio.llm.commons.domain.service.tool.ToolSet;
import com.github.enerccio.marginalia.domain.templates.LorebookTemplateData;
import com.github.enerccio.marginalia.extensions.PartTextRegistry;
import com.github.enerccio.marginalia.extensions.arcoutline.model.*;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import org.apache.commons.lang3.StringUtils;
import org.osgi.framework.Bundle;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.*;
import java.util.concurrent.*;

import static com.github.enerccio.marginalia.extensions.arcoutline.ArcOutlineLocalization.T;

@Configurable
public class ArcOutlineService {

    /** The model and the protocol the generation runs with, taken from the user settings. */
    public record ModelSelection(AI ai, Protocol protocol) {
    }

    /**
     * A message of the active branch that has text, for the import of an arc.
     *
     * @param number the place among the messages with text, from 1
     * @param order  the place among all the parts of the branch, from 1: the number the outline of the story shows
     * @param text   the text of the message
     * @param tokens the approximate number of tokens of the text
     */
    public record StoryMessage(int number, int order, String text, long tokens) {
    }

    /**
     * What a blocking generation returned.
     *
     * @param value  the answer, read into the class asked for
     * @param answer the answer of the model as it came (JSON)
     */
    public record Generated<T>(T value, String answer) {
    }

    /**
     * What of the story the plot wizard can send.
     *
     * @param summaries the summaries of the story, oldest first, empty when there are none or they were not asked for
     * @param parts     the parts with text after the newest summary (all of them without summaries), oldest first
     */
    public record StoryState(List<String> summaries, List<StoryMessage> parts) {
    }

    /**
     * The system prompt of the plot wizard and what went into it.
     *
     * @param system        the prompt
     * @param summaries     how many summaries it holds
     * @param storyParts    how many parts of the story it holds
     */
    public record WizardPrompt(String system, int summaries, int storyParts) {
    }

    /** The logger of the extension (Admin → Extensions → Log), set when the extension loads. */
    private Logger log;

    @Autowired
    private ManuscriptService manuscriptService;

    @Autowired
    private SettingService settingService;

    @Autowired
    private AIService aiService;

    @Autowired
    private ProtocolService protocolService;

    @Autowired
    private ChatMessageService chatMessageService;

    @Autowired
    private PartTextRegistry partTexts;

    @Autowired
    private TokenizerService tokenizerService;

    @Autowired
    private SummaryService summaryService;

    @Autowired
    private LorebookService lorebookService;

    @Autowired
    private LorebookEntryService lorebookEntryService;

    @Autowired
    private ContentGate contentGate;

    @Autowired
    private TemplateService templateService;

    @Autowired
    private InferenceServices inferenceServices;

    @Autowired
    private ToolService toolService;

    @Autowired
    private CommandService commandService;

    @Autowired
    private CommandScopes commandScopes;

    @Autowired
    private IPCService ipcService;

    @Autowired
    private com.github.enerccio.llm.commons.loc.Localization loc;

    /** Set when the extension loads, to tell the tool providers who asks. */
    private Bundle bundle;

    private final Gson gson = new Gson();

    /** Who wants to know that the outline of a book was changed from outside of its view, by the uuid of the book. */
    private final Map<String, Set<Runnable>> changeListeners = new ConcurrentHashMap<>();

    public void setLogger(Logger log) {
        this.log = log;
    }

    public void setBundle(Bundle bundle) {
        this.bundle = bundle;
    }

    // --- the outline of a book ---

    /**
     * The outline of the book as it is stored now - the story view keeps the book it was opened with, the outline
     * may have been saved since.
     */
    public ArcOutline load(Manuscript manuscript) throws Exception {
        Manuscript current = manuscriptService.find(manuscript);
        return read(current != null ? current : manuscript);
    }

    public ArcOutline read(Manuscript manuscript) {
        JsonObject attrs = manuscript.getAttributes();
        ArcOutlineData data = null;
        if (attrs != null && attrs.has(ArcOutlineData.KEY)) {
            data = gson.fromJson(attrs.get(ArcOutlineData.KEY), ArcOutlineData.class);
        }
        return new ArcOutline(data);
    }

    /**
     * The outline of the book as text, for other extensions (see {@code IPCService}): the arcs with their states and
     * descriptions and their chapters.
     *
     * @param withNotes also the notes of the arcs and chapters (the full version, the description is the terse one)
     * @return null when the book has no arcs
     */
    public String outlineText(Manuscript manuscript, boolean withNotes) throws Exception {
        ArcOutline outline = load(manuscript);
        return outline.arcs().isEmpty() ? null : describe(outline, null, ChapterContext.EVERYTHING, withNotes);
    }

    /**
     * The data of the chapter the story is at (see {@link ArcOutline#current()}), for the model that drafts the instructions of the next
     * turn: its arc and the chapter with their descriptions and notes, and the title and description of the chapter after it so that
     * the turn does not run ahead.
     *
     * @return null when the book has no current chapter
     */
    public String currentChapterText(Manuscript manuscript) throws Exception {
        return currentChapterText(load(manuscript));
    }

    public static String currentChapterText(ArcOutline outline) {
        ArcOutline.Current current = outline.current();
        if (current == null) {
            return null;
        }
        StringBuilder text = new StringBuilder();
        text.append("Arc: ").append(heading(current.arc())).append('\n');
        appendDescription(text, current.arc(), "   ", true);
        if (current.chapter() != null) {
            text.append("\nCurrent chapter: ").append(heading(current.chapter())).append('\n');
            appendDescription(text, current.chapter(), "   ", true);
        }
        if (current.next() != null) {
            text.append("\nNext chapter (the story must not get there yet): ").append(heading(current.next())).append('\n');
            appendDescription(text, current.next(), "   ", false);
        }
        return text.toString().stripTrailing();
    }

    public void save(Manuscript manuscript, ArcOutline outline) throws Exception {
        manuscriptService.update(manuscript, current -> {
            JsonObject attrs = current.getAttributes();
            if (attrs == null) {
                attrs = new JsonObject();
                current.setAttributes(attrs);
            }
            attrs.add(ArcOutlineData.KEY, gson.toJsonTree(outline.toData()));
        });
    }

    /**
     * Tells {@code listener} whenever {@link #changed} is called for the book, from the thread of the caller. For a view
     * that keeps the outline in memory and has to read it again when a command changed it.
     *
     * @return what removes the listener
     */
    public Runnable onChange(Manuscript manuscript, Runnable listener) {
        String key = manuscript.getUuid();
        changeListeners.computeIfAbsent(key, _ -> new CopyOnWriteArraySet<>()).add(listener);
        return () -> changeListeners.computeIfPresent(key, (_, set) -> {
            set.remove(listener);
            return set.isEmpty() ? null : set;
        });
    }

    /**
     * Tells the views of the book that its outline was stored by someone else than the view (a command).
     */
    public void changed(Manuscript manuscript) {
        Set<Runnable> listeners = changeListeners.get(manuscript.getUuid());
        if (listeners != null) {
            listeners.forEach(listener -> {
                try {
                    listener.run();
                } catch (RuntimeException e) {
                    if (log != null) {
                        log.warn("A view of the outline failed to refresh: {}", e.getMessage());
                    }
                }
            });
        }
    }

    // --- settings of the user ---

    /**
     * Settings of the current user.
     */
    public ArcOutlineSettings getSettings() throws Exception {
        return getSettings(settingService.getOrCreate(UserSetting.class));
    }

    public ArcOutlineSettings getSettings(UserSetting userSetting) {
        JsonObject attrs = userSetting.getAttributes();
        ArcOutlineSettings settings = null;
        if (attrs != null && attrs.has(ArcOutlineSettings.KEY)) {
            settings = gson.fromJson(attrs.get(ArcOutlineSettings.KEY), ArcOutlineSettings.class);
        }
        if (settings == null) {
            settings = new ArcOutlineSettings();
        }
        settings.migrateLegacyNameTools();
        if (settings.getTools() == null) {
            settings.setTools(new ToolSelection());
        }
        return settings;
    }

    public void saveSettings(ArcOutlineSettings settings) throws Exception {
        UserSetting userSetting = settingService.getOrCreate(UserSetting.class);
        saveSettings(settings, userSetting);
        settingService.save(userSetting);
    }

    /**
     * Puts the settings into {@code userSetting}, saving the setting is up to the caller.
     */
    public void saveSettings(ArcOutlineSettings settings, UserSetting userSetting) {
        JsonObject attrs = userSetting.getAttributes();
        if (attrs == null) {
            attrs = new JsonObject();
            userSetting.setAttributes(attrs);
        }
        attrs.add(ArcOutlineSettings.KEY, gson.toJsonTree(settings));
    }

    /**
     * The prompt template the dialog starts with: the user's or {@link Defaults#generationPrompt()}.
     */
    public String generationPrompt(ArcOutlineSettings settings) {
        return StringUtils.defaultIfBlank(settings.getGenerationPrompt(), T.defaults().generationPrompt());
    }

    /**
     * The prompt template the chapter dialog starts with: the user's or {@link Defaults#chapterGenerationPrompt()}.
     */
    public String chapterGenerationPrompt(ArcOutlineSettings settings) {
        return StringUtils.defaultIfBlank(settings.getChapterGenerationPrompt(), T.defaults().chapterGenerationPrompt());
    }

    /**
     * The prompt template the import dialog starts with: the user's or {@link Defaults#importPrompt()}.
     */
    public String importPrompt(ArcOutlineSettings settings) {
        return StringUtils.defaultIfBlank(settings.getImportPrompt(), T.defaults().importPrompt());
    }

    // --- the plot wizard ---

    public String wizardPrompt(WizardOptions options) {
        return StringUtils.defaultIfBlank(options.getPrompt(), T.defaults().wizardPrompt());
    }

    /** The conversations of the book as they are stored now. */
    public WizardData loadWizard(Manuscript manuscript) throws Exception {
        Manuscript current = manuscriptService.find(manuscript);
        JsonObject attrs = (current != null ? current : manuscript).getAttributes();
        WizardData data = attrs != null && attrs.has(WizardData.KEY) ? gson.fromJson(attrs.get(WizardData.KEY), WizardData.class) : null;
        return data != null ? data : new WizardData();
    }

    /** Stores the conversations with the book; none removes them. */
    public void saveWizard(Manuscript manuscript, WizardData data) throws Exception {
        manuscriptService.update(manuscript, current -> {
            JsonObject attrs = current.getAttributes();
            if (attrs == null) {
                attrs = new JsonObject();
                current.setAttributes(attrs);
            }
            if (data.getChats().isEmpty()) {
                attrs.remove(WizardData.KEY);
            } else {
                attrs.add(WizardData.KEY, gson.toJsonTree(data));
            }
        });
    }

    /**
     * The summaries of the active branch as a generation gathers them, oldest first (a meta summary in place of the
     * summaries it merged; a summary whose story was changed since it was made is left out), and the parts with text
     * after the newest of them. The summaries stand in for the story up to their part.
     *
     * @param withSummaries false: no summaries, all the parts
     */
    public StoryState storyState(Manuscript manuscript, boolean withSummaries) throws Exception {
        Manuscript current = manuscriptService.find(manuscript);
        ChatMessage leaf = (current != null ? current : manuscript).getActiveLeaf();
        if (leaf == null) {
            return new StoryState(List.of(), List.of());
        }
        List<ChatMessage> branch = chatMessageService.getBranchFromLeaf(leaf);
        List<String> summaries = new ArrayList<>();
        Long stopId = null;
        if (withSummaries) {
            List<SummaryService.SummaryBlock> blocks = summaryService.collectBlocks(new ArrayList<>(branch.reversed())).stream()
                    .filter(SummaryService.SummaryBlock::isValid).toList();
            if (!blocks.isEmpty()) {
                blocks.reversed().forEach(block -> summaries.add(StringUtils.defaultString(block.summary().getSummary())));
                stopId = blocks.getFirst().head().getId();
            }
        }
        // the parts after the part with the newest summary
        int from = 0;
        if (stopId != null) {
            for (int i = 0; i < branch.size(); i++) {
                if (stopId.equals(branch.get(i).getId())) {
                    from = i + 1;
                    break;
                }
            }
        }
        List<StoryMessage> parts = new ArrayList<>();
        for (int i = from; i < branch.size(); i++) {
            String text = partTexts.forModel(branch.get(i));
            if (StringUtils.isNotBlank(text)) {
                long tokens = branch.get(i).getTokenCount() > 0 ? branch.get(i).getTokenCount() : countTokens(text);
                // the place among all the parts of the branch, the number the outline of the story shows
                parts.add(new StoryMessage(parts.size() + 1, i + 1, text, tokens));
            }
        }
        return new StoryState(summaries, parts);
    }

    /**
     * The system prompt of the plot wizard: the template with what the options say to send put in.
     *
     * @param promptCapacity what the model takes of a prompt ({@code TokenLimits.promptTokens}), the story parts get
     *                       their share of it unless the options give a limit
     * @throws Exception when the template is not valid
     */
    public WizardPrompt buildWizardPrompt(Manuscript manuscript, ContentRating limit, ArcOutline outline, WizardOptions options,
                                          String template, long promptCapacity) throws Exception {
        PlotWizardTemplateData data = new PlotWizardTemplateData();
        if (options.isLorebook()) {
            data.setBackgroundLore(buildBackgroundLore(manuscript, limit));
        }
        if (options.getOutline() != WizardOptions.OutlineDetail.NONE && !outline.arcs().isEmpty()) {
            data.setOutline(describe(outline, null, ChapterContext.EVERYTHING, options.getOutline() == WizardOptions.OutlineDetail.FULL));
        }
        data.setNotes(notesText(manuscript, options.getNotes()));
        int summaryCount = 0;
        int partCount = 0;
        if (options.isSummaries() || options.isStory()) {
            StoryState state = storyState(manuscript, options.isSummaries());
            if (options.isSummaries()) {
                data.setSummaries(WizardContext.summariesText(state.summaries()));
                summaryCount = state.summaries().size();
            }
            if (options.isStory()) {
                long budget = options.getStoryTokens() != null ? options.getStoryTokens() : WizardContext.defaultStoryTokens(promptCapacity);
                List<StoryMessage> chosen = WizardContext.newestThatFit(state.parts(), budget);
                data.setStory(WizardContext.storyText(chosen));
                partCount = chosen.size();
            }
        }
        data.setMode(switch (options.getMode()) {
            case EXPLORE -> T.defaults().modeExplore();
            case CHALLENGE -> T.defaults().modeChallenge();
            case EXPAND -> T.defaults().modeExpand();
            case FREE -> "";
        });
        return new WizardPrompt(templateService.processTemplate(template, "plotWizard", data), summaryCount, partCount);
    }

    // --- the tools of the plot wizard ---

    /**
     * The names of the commands a group of tools is made of. The commands that are not there (a plugin that is not installed) are skipped
     * by the function set. Most deleting commands are left out; those of the planner and of the characters are in, they run on their
     * own or after the author's answer to the question of the dialog (the option to ask before changing).
     */
    public static List<String> toolNames(WizardOptions.ToolGroup group) {
        return switch (group) {
            case PLANNER -> List.of("get-planned-scenes", "add-planned-scene", "update-planned-scene", "set-planned-scene-done", "move-planned-scene",
                    "delete-planned-scene");
            case LORE -> List.of("list-lorebooks", "list-lore-entries", "get-lore-entry", "search-lore", "create-lore-entry", "update-lore-entry",
                    "set-lore-entry-tags", "set-lore-entry-activation");
            case OUTLINE -> List.of("get-arc-outline", "add-arc", "update-arc", "move-arc", "add-outline-chapter", "update-outline-chapter",
                    "move-outline-chapter");
            // the commands of the Story Notes plugin, not imported: found by name, skipped when it is not installed (delete-note is left out)
            case NOTES -> List.of("list-notes", "get-note", "search-notes", "create-note", "update-note", "append-to-note", "edit-note");
            // the commands of the Character Tracker plugin, the same way: the characters and their relationships, deleting included
            case CHARACTERS -> List.of("list-characters", "get-character", "create-character", "update-character", "delete-character",
                    "list-character-relations", "add-character-relation", "update-character-relation", "delete-character-relation");
            case GENERATE -> List.of("generate-arc", "generate-outline-chapters", "list-lore-templates", "generate-lore-entry");
        };
    }

    /** The bundle of the Story Notes plugin and the keys of its sources of data, see {@code IPCService}; the plugin is found by them, not imported. */
    public static final String NOTES_BUNDLE = "story-notes";
    public static final String NOTES_INDEX_SOURCE = "notes-index";
    public static final String NOTES_FULL_SOURCE = "notes";

    /** The command the tools of the characters are found by: there when the Character Tracker plugin is installed and loaded. */
    public static final String CHARACTERS_COMMAND = "list-characters";

    /** Whether the Character Tracker plugin is installed and loaded, so its tools can be offered. */
    public boolean charactersAvailable() {
        return !commandService.getCommands(CHARACTERS_COMMAND).isEmpty();
    }

    /** Whether the command is one of the tools of the characters (the Character Tracker plugin). */
    public static boolean isCharacterTool(String command) {
        return command != null && toolNames(WizardOptions.ToolGroup.CHARACTERS).contains(command);
    }

    /**
     * The cast of the book as the commands of the characters number it: what the wizard shows instead of the numbers the model passes.
     * Read with {@code list-characters} and {@code list-character-relations} in the scope of the book, on the thread of the caller;
     * {@link CharacterNumbers#NONE} when the plugin is not there or the commands fail.
     */
    public CharacterNumbers characterNumbers(Manuscript book) {
        try {
            String characters = runForText("list-characters", book);
            String relations = runForText("list-character-relations", book);
            return CharacterNumbers.parse(characters, relations);
        } catch (Exception e) {
            if (log != null) {
                log.debug("The characters could not be read for the wizard: {}", e.getMessage());
            }
            return CharacterNumbers.NONE;
        }
    }

    private String runForText(String command, Manuscript book) throws Exception {
        Object value = commandService.execute(command, new LinkedHashMap<>(), false, commandScopes.forManuscript(book)).get(30, TimeUnit.SECONDS);
        return value == null ? null : value.toString();
    }

    /** Whether the Story Notes plugin is installed and loaded. */
    public boolean notesAvailable() {
        return ipcService.getManuscriptProviders().containsKey(NOTES_BUNDLE);
    }

    /**
     * The notes of the author the plugin offers (it leaves out the pages the author hid from assistants), as much as the options say;
     * empty when none is asked for, the plugin is not installed or the book has no notes.
     */
    public String notesText(Manuscript manuscript, WizardOptions.NotesDetail detail) throws Exception {
        if (detail == WizardOptions.NotesDetail.NONE) {
            return "";
        }
        String text = ipcService.getManuscriptData(NOTES_BUNDLE,
                detail == WizardOptions.NotesDetail.FULL ? NOTES_FULL_SOURCE : NOTES_INDEX_SOURCE,
                manuscript, bundle, ArcOutlineService.class.getName());
        return text == null ? "" : text;
    }

    /**
     * The functions the model of the plot wizard may call: the commands of the chosen groups, run on the book, and the functions of the
     * tools the author chose (names...).
     *
     * @param approval who decides about a command that changes or removes what exists, null when nobody can be asked (such a command is then
     *                 refused)
     * @param names    the tools the author chose in the tool dialog, {@link ToolSet#NONE} for none
     */
    public FunctionSet wizardFunctions(Manuscript book, WizardOptions options, CommandFunctions.Approval approval, ToolSet names) {
        FunctionSet functions = toolFunctions(names);
        Set<String> allowed = new LinkedHashSet<>();
        options.getToolGroups().forEach(group -> allowed.addAll(toolNames(group)));
        if (!allowed.isEmpty()) {
            DestructiveCommandMode mode = options.isAskBeforeChanging() ? DestructiveCommandMode.ASK : DestructiveCommandMode.AUTO;
            functions = functions.and(CommandFunctions.create(commandService, allowed, mode, loc::getValue, approval, null, null, null,
                    // the question a command asks itself (delete-character) was answered by then: the dialog asked the author before the call
                    // (the option to ask), or the author let the model change and delete on its own; the scope of templates would say no
                    new CommandCage(commandScopes.forApi(book, true), null)));
        }
        return functions;
    }

    /**
     * The functions of the tools the author chose in the tool dialog; none for {@link ToolSet#NONE} (a set without functions has
     * {@code null} for them, which is not a {@link FunctionSet} to add to).
     */
    public static FunctionSet toolFunctions(ToolSet names) {
        return names == null || names.isEmpty() ? FunctionSet.empty() : names.functions();
    }

    // --- tools ---

    /**
     * The functions and the hints of the tools the selection turns on (the suites that are installed, the items that are
     * still offered); {@link ToolSet#NONE} when there are none.
     *
     * @throws IllegalStateException when two suites have a function of the same name
     */
    public ToolSet tools(ToolSelection selection) {
        return toolService.resolve(selection, new ToolRequest(bundle, ArcOutlineService.class.getName()));
    }

    // --- generation ---

    /**
     * The model and protocol the generation starts with: those of the book, and when the book has no model the
     * defaults of the user. The protocol is optional.
     *
     * @return null when neither the book nor the user has a model
     */
    public ModelSelection resolveModel(Manuscript manuscript) throws Exception {
        Manuscript current = manuscriptService.find(manuscript);
        AI ai = (current != null ? current : manuscript).getAi();
        if (ai != null && !ai.isDeleted()) {
            Protocol protocol = (current != null ? current : manuscript).getProtocol();
            return new ModelSelection(ai, protocol != null && !protocol.isDeleted() ? protocol : null);
        }
        return resolveModel();
    }

    /**
     * The default model and protocol of the user. The protocol is optional.
     *
     * @return null when the user has no default model
     */
    public ModelSelection resolveModel() throws Exception {
        UserSetting userSetting = settingService.getOrCreate(UserSetting.class);
        AI ai = userSetting.getDefaultModel() != null ? aiService.find(userSetting.getDefaultModel()) : null;
        if (ai == null || ai.isDeleted()) {
            return null;
        }
        Protocol protocol = userSetting.getDefaultProtocol() != null ? protocolService.find(userSetting.getDefaultProtocol()) : null;
        if (protocol != null && protocol.isDeleted()) {
            protocol = null;
        }
        return new ModelSelection(ai, protocol);
    }

    /**
     * Asks the model for an answer in the schema and waits for it (the dialogs stream it; a command has no one to show
     * it to).
     *
     * @param book the book the outline is of; the tokens and the time of the request are counted for it
     * @param type the class the answer is read into, the one the schema was made of
     * @throws CancellationException when the request was cancelled
     * @throws IllegalStateException when the answer does not match the schema
     */
    public <T> Generated<T> generate(ModelSelection model, Manuscript book, String prompt, JsonNode schema, Class<T> type) throws Exception {
        record Answer(String text, SchemaCheck check) {
        }
        CompletableFuture<Answer> answer = new CompletableFuture<>();
        CancellationToken token;
        try (InferenceSession _ = InferenceSession.open("arc-outline"); UsageContext _ = UsageContext.open(book)) {
            token = inferenceServices.forAIOrThrow(model.ai()).infer(toPayload(prompt), model.protocol(), schema,
                new InferenceService.InferenceResultCallback() {
                    @Override
                    public void onResult(String text, SchemaCheck check) {
                        answer.complete(new Answer(text, check));
                    }

                    @Override
                    public void onCancel() {
                        answer.cancel(false);
                    }

                    @Override
                    public void onError(Throwable exception) {
                        answer.completeExceptionally(exception);
                    }

                    @Override
                    public boolean isDead() {
                        return answer.isDone();
                    }
                });
        }
        Answer result;
        try {
            result = answer.get();
        } catch (InterruptedException e) {
            token.cancel();
            Thread.currentThread().interrupt();
            throw new CancellationException("The request was stopped");
        } catch (ExecutionException e) {
            throw e.getCause() instanceof Exception cause ? cause : e;
        }
        SchemaCheck check = StructuredOutputs.validate(schema, result.text());
        if (!check.valid()) {
            throw new IllegalStateException("The model's answer does not match what was asked for: " + String.join("; ", check.errors()));
        }
        return new Generated<>(StructuredOutputs.parse(result.text(), type), result.text());
    }

    /**
     * The JSON schema the model is asked to answer in.
     */
    public JsonNode schema() {
        return StructuredOutputs.schemaOf(GeneratedArc.class);
    }

    /**
     * The prompt for generating an arc: the template with the lore of the book, its arcs and the specification put in,
     * followed by the hints of the tools the model has (see {@link #withToolHints}).
     *
     * @param template      the prompt template, with {{backgroundLore}}, {{existingArcs}} and {{specification}}
     * @param specification what the author wants from the arc
     * @param tools         what the model gets, null for none
     * @throws Exception when the template is not valid
     */
    public String buildPrompt(Manuscript manuscript, ContentRating limit, ArcOutline outline, String template, String specification,
                              ToolSet tools) throws Exception {
        ArcGenerationTemplateData data = new ArcGenerationTemplateData();
        data.setBackgroundLore(buildBackgroundLore(manuscript, limit));
        data.setExistingArcs(describeArcs(outline));
        data.setSpecification(StringUtils.defaultIfBlank(specification, "(nothing in particular, decide yourself)").strip());

        return withToolHints(templateService.processTemplate(template, "arcGeneration", data), tools);
    }

    /**
     * The prompt followed by the hints of the tools the model has (the user's or the default one of each suite).
     *
     * @param tools what the model gets, null for none
     */
    private String withToolHints(String prompt, ToolSet tools) {
        return tools != null && !tools.isEmpty() && StringUtils.isNotBlank(tools.hint()) ? prompt + "\n\n" + tools.hint() : prompt;
    }

    /**
     * The JSON schema the model is asked to answer in when it writes chapters.
     *
     * @param exactCount the number of chapters the author wants, null when the model decides (at least one)
     */
    public JsonNode chaptersSchema(Integer exactCount) {
        ObjectNode schema = StructuredOutputs.schemaOf(GeneratedChapters.class);
        limitChapters(schema, exactCount);
        return schema;
    }

    /**
     * The JSON schema the model is asked to answer in when it turns a part of the story into an arc with chapters.
     *
     * @param exactCount the number of chapters the author wants, null when the model decides (at least one)
     */
    public JsonNode importSchema(Integer exactCount) {
        return importSchema(exactCount, false);
    }

    /**
     * @param mapParts the chapters say in which message they begin, see {@link GeneratedMappedStoryArc}
     * @see #importSchema(Integer)
     */
    public JsonNode importSchema(Integer exactCount, boolean mapParts) {
        ObjectNode schema = StructuredOutputs.schemaOf(mapParts ? GeneratedMappedStoryArc.class : GeneratedStoryArc.class);
        limitChapters(schema, exactCount);
        return schema;
    }

    /** Fixes the list of chapters of the schema and limits its length to {@code exactCount} when there is one. */
    private static void limitChapters(ObjectNode schema, Integer exactCount) {
        JsonNode chapters = schema.path("properties").path("chapters");
        if (chapters instanceof ObjectNode list) {
            // the constraints of the list field are also put on its items as an allOf, which some providers can't
            // take (response formats are turned into grammars): keep the schema of the item only
            JsonNode allOf = list.path("items").path("allOf");
            if (allOf.isArray() && !allOf.isEmpty()) {
                list.set("items", allOf.get(0));
            }
            if (exactCount != null) {
                list.put("minItems", exactCount);
                list.put("maxItems", exactCount);
            }
        }
    }

    /**
     * The prompt for generating chapters of {@code arc}, built like {@link #buildPrompt}.
     *
     * @param context              how much of the outline is sent
     * @param numberOfChapters     how many chapters the author wants, in words
     * @param generalSpecification what the author wants from the chapters in general
     * @param chapterSpecification the numbered list of what the author wants from each chapter
     * @throws Exception when the template is not valid
     */
    public String buildChapterPrompt(Manuscript manuscript, ContentRating limit, ArcOutline outline, Arc arc, ChapterContext context,
                                     String template, String numberOfChapters, String generalSpecification,
                                     String chapterSpecification, ToolSet tools) throws Exception {
        ChapterGenerationTemplateData data = new ChapterGenerationTemplateData();
        data.setBackgroundLore(buildBackgroundLore(manuscript, limit));
        data.setOutline(describeOutline(outline, arc, context));
        data.setNumberOfChapters(numberOfChapters);
        data.setGeneralSpecification(StringUtils.defaultIfBlank(generalSpecification, "(nothing in particular, decide yourself)").strip());
        data.setChapterSpecification(chapterSpecification);

        return withToolHints(templateService.processTemplate(template, "chapterGeneration", data), tools);
    }

    /**
     * The prompt for importing an arc from the story, built like {@link #buildPrompt} (the name tools make no sense
     * here, the names are in the story).
     *
     * @param template         the prompt template, with {{backgroundLore}}, {{existingArcs}}, {{story}} and
     *                         {{numberOfChapters}}
     * @param messages         the messages to summarize, in the order they are read
     * @param numberOfChapters how many chapters the author wants, null when the model decides
     * @throws Exception when the template is not valid
     */
    public String buildImportPrompt(Manuscript manuscript, ContentRating limit, ArcOutline outline, String template,
                                    List<StoryMessage> messages, Integer numberOfChapters) throws Exception {
        return buildImportPrompt(manuscript, limit, outline, template, messages, numberOfChapters, false);
    }

    /**
     * @param mapParts number the messages from 1 within the range sent, so the chapters can say where they begin
     *                 (see {@link #mapPart})
     * @see #buildImportPrompt(Manuscript, ContentRating, ArcOutline, String, List, Integer)
     */
    public String buildImportPrompt(Manuscript manuscript, ContentRating limit, ArcOutline outline, String template,
                                    List<StoryMessage> messages, Integer numberOfChapters, boolean mapParts) throws Exception {
        ImportGenerationTemplateData data = new ImportGenerationTemplateData();
        data.setBackgroundLore(buildBackgroundLore(manuscript, limit));
        data.setExistingArcs(describeArcs(outline));
        data.setStory(storyText(messages, mapParts));
        data.setMapParts(mapParts);
        data.setNumberOfChapters(numberOfChapters != null ? "exactly " + numberOfChapters
                : "as many as the story needs, divide it where it naturally divides");
        return templateService.processTemplate(template, "arcImport", data);
    }

    /** The messages as the prompt shows them, each under a heading with its number. */
    public static String storyText(List<StoryMessage> messages) {
        return storyText(messages, false);
    }

    /**
     * @param fromOne number the messages from 1 in the order they are sent, not by their place in the branch: a model that is
     *                asked where a chapter begins answers with these numbers whatever the range is, and {@link #mapPart} turns
     *                them back
     */
    public static String storyText(List<StoryMessage> messages, boolean fromOne) {
        StringBuilder text = new StringBuilder();
        int number = 0;
        for (StoryMessage message : messages) {
            number++;
            text.append("--- Message ").append(fromOne ? number : message.number()).append(" ---\n")
                    .append(message.text().strip()).append("\n\n");
        }
        return text.toString().stripTrailing();
    }

    // --- chapter headings in the text ---

    /** The version of the history a heading change makes. */
    private static final RevisionOrigin HEADINGS_ORIGIN = new RevisionOrigin(RevisionSource.PLUGIN, "Arc Outline", false, null);

    /**
     * What writing or removing the headings did.
     *
     * @param changed     the parts whose text changed
     * @param revalidated the summaries that the change made outdated and that were marked valid again
     * @param unlinked    the chapters (and arcs) that got no heading because they are not linked to a part
     * @param outside     the headings whose part is not in the active branch (it is shorter than the link)
     */
    public record HeadingResult(int changed, int revalidated, int unlinked, int outside) {
    }

    /**
     * Writes the heading of every linked arc and chapter at the start of its part of the active branch (see
     * {@link ChapterHeadings#plan}); the headings a part starts with are replaced, so running it again does not add them twice.
     *
     * @param arcPrefix     the word before the number of an arc
     * @param chapterPrefix the word before the number of a chapter
     */
    public HeadingResult writeHeadings(Manuscript manuscript, ArcOutline outline, HeadingOptions options, String arcPrefix,
                                       String chapterPrefix) throws Exception {
        ChapterHeadings.Plan plan = ChapterHeadings.plan(outline, options, arcPrefix, chapterPrefix);
        Map<Integer, List<String>> lines = new LinkedHashMap<>();
        plan.headings().forEach(heading -> lines.computeIfAbsent(heading.part(), _ -> new ArrayList<>()).add(heading.line()));
        return rewriteHeadings(manuscript, options.isWipeFirst(), lines, options.isRevalidateSummaries(), plan.unlinked());
    }

    /**
     * Removes every heading line from the text of the active branch.
     */
    public HeadingResult wipeHeadings(Manuscript manuscript, boolean revalidateSummaries) throws Exception {
        return rewriteHeadings(manuscript, true, Map.of(), revalidateSummaries, 0);
    }

    private HeadingResult rewriteHeadings(Manuscript manuscript, boolean wipe, Map<Integer, List<String>> headings,
                                          boolean revalidateSummaries, int unlinked) throws Exception {
        Manuscript current = manuscriptService.find(manuscript);
        Manuscript book = current != null ? current : manuscript;
        ChatMessage leaf = book.getActiveLeaf();
        if (leaf == null) {
            return new HeadingResult(0, 0, unlinked, headings.values().stream().mapToInt(List::size).sum());
        }
        List<ChatMessage> branch = chatMessageService.getBranchFromLeaf(leaf);
        int outside = headings.entrySet().stream().filter(entry -> entry.getKey() < 1 || entry.getKey() > branch.size())
                .mapToInt(entry -> entry.getValue().size()).sum();
        // the summaries that describe the story now: only those are made valid again, not the ones outdated before
        Set<Long> validBefore = new HashSet<>();
        if (revalidateSummaries) {
            summaryService.collectBlocks(new ArrayList<>(branch.reversed())).stream().filter(SummaryService.SummaryBlock::isValid)
                    .forEach(block -> validBefore.add(block.summary().getId()));
        }
        int changed = 0;
        for (int i = 0; i < branch.size(); i++) {
            ChatMessage part = branch.get(i);
            String text = StringUtils.defaultString(part.getResponse());
            String rewritten = wipe ? ChapterHeadings.wipe(text) : text;
            List<String> lines = headings.get(i + 1);
            if (lines != null) {
                rewritten = ChapterHeadings.withHeadings(rewritten, lines);
            }
            if (!rewritten.equals(text)) {
                chatMessageService.storeResponse(book, part, rewritten, HEADINGS_ORIGIN);
                changed++;
            }
        }
        int revalidated = 0;
        if (revalidateSummaries && changed > 0 && !validBefore.isEmpty()) {
            Manuscript after = manuscriptService.find(book);
            List<ChatMessage> newBranch = chatMessageService.getBranchFromLeaf((after != null ? after : book).getActiveLeaf());
            List<SummaryService.SummaryBlock> outdated = summaryService.collectBlocks(new ArrayList<>(newBranch.reversed())).stream()
                    .filter(block -> !block.isValid() && validBefore.contains(block.summary().getId())).toList();
            if (!outdated.isEmpty()) {
                summaryService.revalidate(book, outdated);
                revalidated = outdated.size();
            }
        }
        return new HeadingResult(changed, revalidated, unlinked, outside);
    }

    /**
     * The place in the branch (the number the outline of the story shows) of the message a model named by its number among the
     * messages sent with {@link #storyText(List, boolean)} numbered from 1.
     *
     * @param sent     the messages that were sent, in order
     * @param reported the number the model gave
     * @return null when the model named a message that was not sent
     */
    public static Integer mapPart(List<StoryMessage> sent, int reported) {
        return reported >= 1 && reported <= sent.size() ? sent.get(reported - 1).order() : null;
    }

    /**
     * The places in the active branch of the book as it is stored now (the number the outline of the story shows), from the
     * first, with the ids of the parts at them.
     */
    public List<Long> branchIds(Manuscript manuscript) throws Exception {
        Manuscript current = manuscriptService.find(manuscript);
        ChatMessage leaf = (current != null ? current : manuscript).getActiveLeaf();
        if (leaf == null) {
            return List.of();
        }
        return chatMessageService.getBranchFromLeaf(leaf).stream().map(ChatMessage::getId).toList();
    }

    /**
     * The messages with text of the active branch of the book as it is stored now (the story view keeps the book it
     * was opened with, the branch may have changed), from the first to the last.
     *
     * @return empty when the book has no active branch
     */
    public List<StoryMessage> activeBranch(Manuscript manuscript) throws Exception {
        Manuscript current = manuscriptService.find(manuscript);
        ChatMessage leaf = (current != null ? current : manuscript).getActiveLeaf();
        if (leaf == null) {
            return List.of();
        }
        List<StoryMessage> messages = new ArrayList<>();
        int order = 0;
        for (ChatMessage message : chatMessageService.getBranchFromLeaf(leaf)) {
            order++;
            String text = partTexts.forModel(message);
            if (StringUtils.isNotBlank(text)) {
                long tokens = message.getTokenCount() > 0 ? message.getTokenCount() : countTokens(text);
                messages.add(new StoryMessage(messages.size() + 1, order, text, tokens));
            }
        }
        return messages;
    }

    /** The approximate number of tokens of the text. */
    public long countTokens(String text) {
        if (StringUtils.isEmpty(text)) {
            return 0;
        }
        try {
            return tokenizerService.countTokensApprox(text);
        } catch (Exception e) {
            // a rough estimate does for a counter
            return text.length() / 4;
        }
    }

    /** The prompt as the system message, with a short user turn some providers require. */
    public List<LLMChatMessage> toPayload(String systemPrompt) {
        List<LLMChatMessage> payload = new ArrayList<>();
        payload.add(LLMChatMessage.of(LLMRole.SYSTEM, systemPrompt));
        payload.add(LLMChatMessage.of(LLMRole.USER, "[ Start ]"));
        return payload;
    }

    /**
     * The arcs of the outline for the prompt: a numbered list with the state and description of each arc and its
     * chapters. The private notes are left out.
     */
    public String describeArcs(ArcOutline outline) {
        return describe(outline, null, ChapterContext.EVERYTHING, false);
    }

    /** Marks the arc the chapters are written for in the outline sent to the model. */
    public static final String TARGET_MARKER = "<<< WRITE THE CHAPTERS FOR THIS ARC";

    /**
     * The outline for writing the chapters of {@code target}: the arcs up to and including it (later ones are not
     * sent), the target marked with {@link #TARGET_MARKER}, with the chapters {@code context} says.
     */
    public String describeOutline(ArcOutline outline, Arc target, ChapterContext context) {
        return describe(outline, target, context, false);
    }

    private String describe(ArcOutline outline, Arc target, ChapterContext context, boolean withNotes) {
        if (outline.arcs().isEmpty()) {
            return "(none yet)";
        }
        StringBuilder text = new StringBuilder();
        int number = 1;
        for (Arc arc : outline.arcs()) {
            text.append(number++).append(". ").append(heading(arc));
            if (arc == target) {
                text.append("  ").append(TARGET_MARKER);
            }
            text.append('\n');
            appendDescription(text, arc, "   ", withNotes);
            int chapterNumber = 0;
            for (Chapter chapter : arc.getChapters()) {
                // a chapter keeps its number when the ones before it are left out
                chapterNumber++;
                if (context == ChapterContext.ARCS_ONLY
                        || context == ChapterContext.ARCS_AND_FINISHED && chapter.getState() != OutlineState.FINISHED) {
                    continue;
                }
                text.append("   ").append(chapterNumber).append(") ").append(heading(chapter)).append('\n');
                appendDescription(text, chapter, "      ", withNotes);
            }
            if (arc == target) {
                // later arcs are not part of what the chapters are written against
                break;
            }
        }
        return text.toString().stripTrailing();
    }

    private static String heading(OutlineNode node) {
        return StringUtils.defaultIfBlank(node.getTitle(), "(untitled)") + " [" + node.getState().getLabel() + "]";
    }

    private static void appendDescription(StringBuilder text, OutlineNode node, String indent, boolean withNotes) {
        if (StringUtils.isNotBlank(node.getDescription())) {
            node.getDescription().strip().lines().forEach(line -> text.append(indent).append(line).append('\n'));
        }
        if (withNotes && StringUtils.isNotBlank(node.getNote())) {
            text.append(indent).append("Notes:\n");
            node.getNote().strip().lines().forEach(line -> text.append(indent).append("  ").append(line).append('\n'));
        }
    }

    /**
     * The entries of the book's lorebook and of its sub lorebooks (deleted ones are skipped) as the story would see
     * them, sorted by their order. Empty when the book has no lorebook. Which entries are used does not depend on
     * their enabled flags, tags or filtering.
     */
    /** The content rating limit of the AI (see {@link ContentGate}), for the {@code limit} of the prompt builders. */
    public ContentRating limitOf(AI ai) {
        return contentGate.limitOf(ai);
    }

    /**
     * @param limit the content rating limit of the model the lore goes to (null for none): the lorebooks above it are left out
     */
    public String buildBackgroundLore(Manuscript manuscript, ContentRating limit) throws Exception {
        Manuscript current = manuscriptService.find(manuscript);
        if (current == null) {
            current = manuscript;
        }
        Lorebook root = current.getLorebook() != null ? lorebookService.find(current.getLorebook()) : null;
        if (root == null) {
            return "(no lorebook)";
        }

        List<LorebookEntry> entries = new ArrayList<>();
        for (Lorebook lorebook : contentGate.visible(root, limit)) {
            if (lorebook.isDeleted()) {
                continue;
            }
            lorebookEntryService.getEntriesForLorebook(lorebook).stream()
                    .filter(entry -> !entry.isDeleted()).forEach(entries::add);
        }
        // a stable sort
        entries.sort(Comparator.comparingInt(LorebookEntry::getOrder));

        // one template data for all entries, like the generation does: variables set in an entry are visible in the next ones
        LorebookTemplateData templateData = new LorebookTemplateData();
        StringBuilder lore = new StringBuilder();
        for (LorebookEntry entry : entries) {
            String payload = render(entry, templateData, limit);
            if (StringUtils.isNotBlank(payload)) {
                lore.append(payload.trim()).append("\n\n");
            }
        }
        return lore.length() == 0 ? "(the lorebook is empty)" : lore.toString().stripTrailing();
    }

    /** The sections of the entry a model with the limit may get (see {@code LorebookEntry#getText}), as a template. */
    private String render(LorebookEntry entry, LorebookTemplateData templateData, ContentRating limit) {
        String payload = entry.getText(limit);
        if (StringUtils.isBlank(payload)) {
            return payload;
        }
        try {
            return templateService.processTemplate(payload, "lorebookEntry", templateData);
        } catch (Exception e) {
            // a broken entry must not break the generation, use it as it is (the same as the story generation does)
            if (log != null) {
                log.warn("Failed to process template of lorebook entry '{}': {}", entry.getName(), e.getMessage());
            }
            return payload;
        }
    }
}
