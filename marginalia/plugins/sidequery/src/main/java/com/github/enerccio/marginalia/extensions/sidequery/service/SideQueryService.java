package com.github.enerccio.marginalia.extensions.sidequery.service;

import com.github.enerccio.marginalia.domain.service.ContentGate;
import com.github.enerccio.marginalia.domain.model.impl.*;
import com.github.enerccio.llm.commons.domain.model.impl.*;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.inference.LLMChatMessage;
import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.marginalia.domain.templates.LorebookTemplateData;
import com.github.enerccio.llm.commons.domain.templates.TemplateVariables;
import com.github.enerccio.marginalia.extensions.PartTextRegistry;
import com.github.enerccio.marginalia.extensions.sidequery.SideQueryLog;
import com.github.enerccio.marginalia.extensions.sidequery.model.*;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import org.apache.commons.lang3.StringUtils;
import org.osgi.framework.Bundle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.*;
import java.util.function.Consumer;
import com.github.enerccio.marginalia.domain.templates.StoryTemplateContext;

@Configurable
public class SideQueryService {

    /** The kind of work its requests belong to for the cache of the provider (see {@code InferenceSession}). */
    public static final String SESSION_KIND = "sidequery";

    @Autowired
    private ContentGate contentGate;

    @Autowired
    private Localization loc;

    @Autowired
    private SettingService settingService;

    @Autowired
    private AIService aiService;

    @Autowired
    private ProtocolService protocolService;

    @Autowired
    private ManuscriptService manuscriptService;

    @Autowired
    private ChatMessageService chatMessageService;

    @Autowired
    private PartTextRegistry partTexts;

    @Autowired
    private LorebookService lorebookService;

    @Autowired
    private LorebookEntryService lorebookEntryService;

    @Autowired
    private TagRelationService tagRelationService;

    @Autowired
    private TemplateService templateService;

    @Autowired
    private SummaryService summaryService;

    @Autowired
    private InferenceServices inferenceServices;

    @Autowired
    private IPCService ipcService;

    /** Identifies this extension to the providers of data. */
    public static final String CALLER_IDENTIFIER = "com.github.enerccio.marginalia.extensions.sidequery.SideQueryExtension";

    /** A source of data another extension offers, see {@link IPCService}. */
    public record Source(String bundle, String key, String name) {

        /** The id the options keep. */
        public String id() {
            return SideQueryOptions.sourceId(bundle, key);
        }
    }

    /** The bundle of this extension, set when it loads. */
    private Bundle bundle;

    public void setBundle(Bundle bundle) {
        this.bundle = bundle;
    }

    /**
     * The providers of data about the book that are available now, in the order they registered.
     */
    public List<Source> listManuscriptSources() {
        return flatten(ipcService.getManuscriptProviders());
    }

    /**
     * The providers of data about story parts that are available now, in the order they registered.
     */
    public List<Source> listMessageSources() {
        return flatten(ipcService.getChatMessageProviders());
    }

    private static List<Source> flatten(Map<String, Map<String, String>> providers) {
        List<Source> sources = new ArrayList<>();
        providers.forEach((bundle, byKey) -> byKey.forEach((key, name) -> sources.add(new Source(bundle, key, name))));
        return sources;
    }

    private static final String TAB_NAME_PROMPT = "Give the following conversation a short title of at most five "
            + "words. Reply with the title only, without quotes or punctuation at the end.";

    private final Gson gson = new Gson();

    public SideQuerySettings getSettings() throws Exception {
        UserSetting userSetting = settingService.getOrCreate(UserSetting.class);
        JsonObject attrs = userSetting.getAttributes();
        SideQuerySettings settings = createDefault();
        if (attrs != null && attrs.has(SideQuerySettings.KEY)) {
            settings = gson.fromJson(attrs.get(SideQuerySettings.KEY), SideQuerySettings.class);
        }
        return settings;
    }

    public SideQuerySettings createDefault() {
        SideQuerySettings settings = new SideQuerySettings();
        settings.getSettings().put("_Default", new SideQuerySetting());
        settings.setDefaultSetting("_Default");
        return settings;
    }

    public void saveSettings(SideQuerySettings settings) throws Exception {
        UserSetting userSetting = settingService.getOrCreate(UserSetting.class);
        saveSettings(settings, userSetting);
        settingService.save(userSetting);
    }

    public void saveSettings(SideQuerySettings settings, UserSetting userSetting) {
        JsonObject attrs = userSetting.getAttributes();
        if (attrs == null) {
            attrs = new JsonObject();
            userSetting.setAttributes(attrs);
        }
        if (attrs.has(SideQuerySettings.KEY)) {
            attrs.remove(SideQuerySettings.KEY);
        }
        attrs.add(SideQuerySettings.KEY, gson.toJsonTree(settings));
    }

    public TreeMap<String, String> getSavedQueries() {
        try {
            return getSettings().getSavedQueries();
        } catch (Exception e) {
            return new TreeMap<>();
        }
    }

    public void saveQueryTemplate(String name, String content) throws Exception {
        SideQuerySettings settings = getSettings();
        settings.getSavedQueries().put(name, content);
        saveSettings(settings);
    }

    public void deleteQueryTemplate(String name) throws Exception {
        SideQuerySettings settings = getSettings();
        settings.getSavedQueries().remove(name);
        saveSettings(settings);
    }

    public AI resolveAI(SideQuerySettings settings, Manuscript manuscript) throws Exception {
        return resolveAI(settings.getSettings().get(settings.getDefaultSetting()), manuscript);
    }

    public AI resolveAI(SideQuerySetting setting, Manuscript manuscript) throws Exception {
        if (setting != null && setting.getSelectedAiId() != null) {
            try {
                AI configuredAi = aiService.find(setting.getSelectedAiId());
                if (configuredAi != null && !configuredAi.isDeleted()) {
                    return configuredAi;
                }
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        }
        return aiService.find(manuscript.getAi());
    }

    public Protocol resolveProtocol(SideQuerySettings settings, Manuscript manuscript) throws Exception {
        return resolveProtocol(settings.getSettings().get(settings.getDefaultSetting()), manuscript);
    }

    public Protocol resolveProtocol(SideQuerySetting setting, Manuscript manuscript) throws Exception {
        if (setting != null && setting.getSelectedProtocolId() != null) {
            try {
                Protocol configuredProtocol = protocolService.find(setting.getSelectedProtocolId());
                if (configuredProtocol != null && !configuredProtocol.isDeleted()) {
                    return configuredProtocol;
                }
            } catch (Exception e) {
                UIUtils.internalServerError(loc, e);
            }
        }
        return protocolService.find(manuscript.getProtocol());
    }

    public SideQueryData getSideQueryData(Manuscript manuscript) {
        JsonObject attrs = manuscript.getAttributes();
        if (attrs != null && attrs.has(SideQuerySettings.KEY)) {
            return gson.fromJson(attrs.get(SideQuerySettings.KEY), SideQueryData.class);
        }
        return new SideQueryData();
    }

    public void saveSideQueryData(Manuscript manuscript, SideQueryData data) throws Exception {
        manuscriptService.update(manuscript, current -> {
            JsonObject attrs = current.getAttributes();
            if (attrs == null) {
                attrs = new JsonObject();
                current.setAttributes(attrs);
            }
            attrs.add(SideQuerySettings.KEY, gson.toJsonTree(data));
        });
    }

    public List<LLMChatMessage> buildPromptPayload(
            Manuscript manuscript,
            SideQuerySetting setting,
            SideQuerySession session) throws Exception {

        List<LLMChatMessage> payload = new ArrayList<>();
        StringBuilder systemBuilder = new StringBuilder();

        if (StringUtils.isNotBlank(setting.getInitialQuery())) {
            systemBuilder.append(setting.getInitialQuery()).append("\n\n");
        }

        SideQueryOptions opts = session.getOptions();
        Manuscript current = manuscriptService.find(manuscript);
        if (current == null) {
            current = manuscript;
        }
        ChatMessage leaf = current.getActiveLeaf() != null ? chatMessageService.find(current.getActiveLeaf()) : null;
        List<ChatMessage> branch = leaf != null ? chatMessageService.getBranchFromLeaf(leaf) : List.of();

        if (opts.isIncludeLorebook()) {
            String lore = buildLore(current, branch, resolveAI(setting, manuscript));
            if (StringUtils.isNotBlank(lore)) {
                systemBuilder.append("Lorebook Context:\n").append(lore).append("\n\n");
            }
        }

        String sources = buildManuscriptSources(current, opts);
        if (StringUtils.isNotBlank(sources)) {
            systemBuilder.append(sources).append("\n\n");
        }

        if (opts.isIncludeMessages() && !branch.isEmpty()) {
            List<Source> messageSources = listMessageSources().stream()
                    .filter(source -> opts.getMessageSources().contains(source.id())).toList();
            // parts are numbered from 1, like in the outline
            int from = Math.max(1, opts.getPartsFrom());
            int to = Math.min(branch.size(), opts.getPartsTo());

            if (from <= to) {
                StringBuilder logBuilder = new StringBuilder("Chat History Context:\n");
                for (int i = from; i <= to; i++) {
                    ChatMessage msg = branch.get(i - 1);
                    String partText = partTexts.forModel(msg);
                    if (StringUtils.isNotBlank(partText)) {
                        logBuilder.append("Message #").append(i).append(":\n")
                                .append(partText).append("\n\n");
                        // what the extensions the user chose know about the part, next to its text
                        for (Source source : messageSources) {
                            String data = messageData(source, msg);
                            if (StringUtils.isNotBlank(data)) {
                                logBuilder.append("[").append(source.name()).append("]:\n")
                                        .append(data.trim()).append("\n\n");
                            }
                        }
                    }
                }
                systemBuilder.append(logBuilder.toString().trim()).append("\n\n");
            }
        }

        String fullSystemPrompt = systemBuilder.toString().trim();
        if (StringUtils.isNotBlank(fullSystemPrompt)) {
            payload.add(LLMChatMessage.of(LLMRole.SYSTEM, fullSystemPrompt));
        }

        int lastUserIndex = -1;
        for (SideQueryMessage msg : session.getMessages()) {
            if (msg.isIncluded() && StringUtils.isNotBlank(msg.getContents())) {
                LLMRole role = msg.isFromUser() ? LLMRole.USER : LLMRole.ASSISTANT;
                if (msg.isFromUser()) {
                    lastUserIndex = payload.size();
                }
                payload.add(LLMChatMessage.of(role, msg.getContents()));
            }
        }

        if (StringUtils.isNotBlank(setting.getInstructionsBeforeUser())) {
            if (lastUserIndex >= 0) {
                // instructions go right before the user's (last) question
                String question = payload.get(lastUserIndex).getContent();
                payload.set(lastUserIndex, LLMChatMessage.of(LLMRole.USER,
                        setting.getInstructionsBeforeUser().trim() + "\n\n" + question));
            } else {
                payload.add(LLMChatMessage.of(LLMRole.USER, setting.getInstructionsBeforeUser().trim()));
            }
        }

        return payload;
    }

    /**
     * The data about the book from the sources the user checked, each under the name of the source. A source that is
     * gone, has nothing or fails is left out (a failure is logged).
     */
    private String buildManuscriptSources(Manuscript manuscript, SideQueryOptions opts) {
        StringBuilder text = new StringBuilder();
        for (Source source : listManuscriptSources()) {
            if (!opts.getManuscriptSources().contains(source.id())) {
                continue;
            }
            try {
                String data = ipcService.getManuscriptData(source.bundle(), source.key(), manuscript, bundle, CALLER_IDENTIFIER);
                if (StringUtils.isNotBlank(data)) {
                    text.append(source.name()).append(":\n").append(data.trim()).append("\n\n");
                }
            } catch (Exception e) {
                SideQueryLog.get().warn("Source '{}' of {} failed: {}", source.name(), source.bundle(), e.getMessage(), e);
            }
        }
        return text.toString().trim();
    }

    private String messageData(Source source, ChatMessage message) {
        try {
            return ipcService.getChatMessageData(source.bundle(), source.key(), message, bundle, CALLER_IDENTIFIER);
        } catch (Exception e) {
            SideQueryLog.get().warn("Source '{}' of {} failed: {}", source.name(), source.bundle(), e.getMessage(), e);
            return null;
        }
    }

    /**
     * Lore of the book like the generation collects it: the book's lorebook and its sub lorebooks (disabled ones are
     * skipped), enabled entries whose tags match the book, entry payloads rendered as templates. Keyword filtering is
     * not applied - there is no story prompt to match, the side query gets all applicable lore.
     */
    private String buildLore(Manuscript manuscript, List<ChatMessage> branch, AI ai) throws Exception {
        Lorebook root = manuscript.getLorebook() != null ? lorebookService.find(manuscript.getLorebook()) : null;
        if (root == null) {
            return "";
        }
        // the lorebooks above the content rating limit of the model (and what is under them) are left out
        Set<Long> hidden = contentGate.hidden(root, contentGate.limitOf(ai));

        List<Lorebook> lorebooks = new ArrayList<>();
        Set<Long> processed = new HashSet<>();
        Queue<Lorebook> toProcess = new LinkedList<>();
        toProcess.add(root);
        while (!toProcess.isEmpty()) {
            Lorebook l = toProcess.remove();
            if (l.isDeleted() || !l.isEnabled() || hidden.contains(l.getId()) || !processed.add(l.getId())) {
                continue;
            }
            lorebooks.add(l);
            toProcess.addAll(lorebookService.getSubbooks(l));
        }

        Map<Integer, List<LorebookEntry>> byOrder = new TreeMap<>();
        for (Lorebook l : lorebooks) {
            l = lorebookService.fillEntries(l);
            // cached tags are set on the entities, don't leave them in the persistence context
            lorebookService.evict(l);
            for (LorebookEntry entry : l.getCachedEntries()) {
                lorebookEntryService.evict(entry);
                // only the entries and the sections the model may get (a view of the entry, never saved)
                if (!entry.visibleAt(contentGate.limitOf(ai))) {
                    continue;
                }
                entry.limitTo(contentGate.limitOf(ai));
                byOrder.computeIfAbsent(entry.getOrder(), _ -> new ArrayList<>()).add(entry);
            }
        }

        Set<String> bookTags = new HashSet<>();
        for (Tag tag : tagRelationService.getTagsForObject(manuscript)) {
            bookTags.add(tag.getValue());
        }

        LorebookTemplateData templateData = createTemplateData(manuscript, branch);
        StringBuilder loreBuilder = new StringBuilder();
        for (List<LorebookEntry> entries : byOrder.values()) {
            entries.sort(Comparator.comparing(LorebookEntry::getCreation, Comparator.nullsLast(Comparator.naturalOrder())));
            for (LorebookEntry entry : entries) {
                if (!entry.isEnabled() || StringUtils.isBlank(entry.getText(null))) {
                    continue;
                }
                if (!Collections.disjoint(entry.getCachedNegativeTags(), bookTags)) {
                    continue;
                }
                if (!entry.getCachedTags().isEmpty() && Collections.disjoint(entry.getCachedTags(), bookTags)) {
                    continue;
                }
                String content = renderEntry(entry, templateData);
                if (StringUtils.isNotBlank(content)) {
                    loreBuilder.append("[").append(entry.getName()).append("]:\n")
                            .append(content.trim()).append("\n\n");
                }
            }
        }
        return loreBuilder.toString().trim();
    }

    private String renderEntry(LorebookEntry entry, LorebookTemplateData templateData) {
        try {
            return templateService.processTemplate(entry.getText(null), "lorebookEntry", templateData);
        } catch (Exception e) {
            // a broken entry must not break the side query, use it as it is
            SideQueryLog.get().warn("Failed to process template of lorebook entry '{}': {}", entry.getName(), e.getMessage());
            return entry.getText(null);
        }
    }

    /**
     * Template data for lorebook entries, set up like a quiet generation after the last part of the active branch.
     * The context is a throw-away copy - variables set by the entries are not stored.
     */
    private LorebookTemplateData createTemplateData(Manuscript manuscript, List<ChatMessage> branch) throws Exception {
        StoryTemplateContext context = new StoryTemplateContext();
        ChatMessage last = branch.isEmpty() ? null : branch.getLast();
        if (last != null) {
            context.setPovCharacter(last.getPovCharacter());
            context.setPresentCharacters(last.getPresentCharacters());
            context.setSceneSetting(last.getSceneSetting());
            context.setInstructions(last.getInstructions());
            context.setLastInstructions(last.getInstructions());
            context.setLastMessageTime(last.getRequest());
        }
        String pov = manuscriptService.getPov(manuscript);
        String tense = manuscriptService.getTense(manuscript);
        String style = manuscriptService.getStyle(manuscript);
        context.setNarrativePov(pov);
        context.setNarrativeTense(tense);
        context.setStyle(style);
        context.setManuscriptName(manuscript.getName());
        context.setManuscriptDescription(manuscript.getDescription());
        context.setPickSeed(String.valueOf(manuscript.getId()));
        context.setGenerationType("quiet");

        List<String> story = new ArrayList<>();
        for (ChatMessage message : branch) {
            String text = partTexts.forModel(message);
            if (StringUtils.isNotBlank(text)) {
                story.add(text);
            }
        }
        context.setMessages(story);
        for (ChatMessage message : branch.reversed()) {
            if (message.getSummary() != null) {
                Summary summary = summaryService.find(message.getSummary());
                if (summary != null) {
                    context.setLatestSummary(summary.getSummary());
                }
                break;
            }
        }
        if (last != null) {
            context.getVariables().loadFrom(TemplateVariables.Scope.LOCAL, last.getAttributes());
        }
        context.getVariables().loadFrom(TemplateVariables.Scope.GLOBAL, manuscript.getAttributes());

        LorebookTemplateData templateData = new LorebookTemplateData();
        if (last != null) {
            templateData.setPovCharacter(last.getPovCharacter());
            templateData.setSceneSetting(last.getSceneSetting());
            templateData.setPresentCharacters(last.getPresentCharacters());
            templateData.setInstructions(last.getInstructions());
        }
        templateData.setNarrativePov(pov);
        templateData.setNarrativeTense(tense);
        templateData.setStyle(style);
        templateData.setTemplateContext(context);
        return templateData;
    }

    /**
     * Whether the tab should get a name from the model: AI tab naming is enabled in the profile, the user didn't
     * rename the tab and it has not been named yet.
     */
    public boolean shouldNameTab(SideQuerySetting setting, SideQuerySession session) {
        return setting != null && setting.isEnableAiTabNames()
                && !session.isManuallyRenamed() && !session.isAutoNamed()
                && session.getMessages().stream().anyMatch(m -> m.isFromUser() && StringUtils.isNotBlank(m.getContents()))
                && session.getMessages().stream().anyMatch(m -> !m.isFromUser() && StringUtils.isNotBlank(m.getContents()));
    }

    /**
     * Asks the model for a short name of the conversation (first question and answer). {@code onName} is called from
     * the inference thread with the cleaned up name, not called when the model fails or returns nothing.
     */
    public CancellationToken generateTabName(Manuscript manuscript, SideQuerySetting setting, SideQuerySession session,
                                             Consumer<String> onName) throws Exception {
        return generateTabName(manuscript, setting, session, onName, () -> {
        });
    }

    /**
     * As {@link #generateTabName(Manuscript, SideQuerySetting, SideQuerySession, Consumer)}; {@code onEnd} runs once when the request is
     * over, named or not (after {@code onName}), on the thread of the callback. Not run when no request was sent (null returned).
     */
    public CancellationToken generateTabName(Manuscript manuscript, SideQuerySetting setting, SideQuerySession session,
                                             Consumer<String> onName, Runnable onEnd) throws Exception {
        SideQueryMessage question = session.getMessages().stream()
                .filter(m -> m.isFromUser() && StringUtils.isNotBlank(m.getContents())).findFirst().orElse(null);
        SideQueryMessage answer = session.getMessages().stream()
                .filter(m -> !m.isFromUser() && StringUtils.isNotBlank(m.getContents())).findFirst().orElse(null);
        if (question == null || answer == null) {
            return null;
        }

        List<LLMChatMessage> payload = new ArrayList<>();
        payload.add(LLMChatMessage.of(LLMRole.SYSTEM, TAB_NAME_PROMPT));
        payload.add(LLMChatMessage.of(LLMRole.USER, "Question:\n" + StringUtils.abbreviate(question.getContents(), 2000)
                + "\n\nAnswer:\n" + StringUtils.abbreviate(answer.getContents(), 2000)));

        AI ai = resolveAI(setting, manuscript);
        Protocol protocol = resolveProtocol(setting, manuscript);
        InferenceService service = inferenceServices.forAI(ai);
        CancellationToken[] token = new CancellationToken[1];
        InferenceService.InferenceAsyncCallback nameCallback = new InferenceService.InferenceAsyncCallback() {
            private final StringBuilder name = new StringBuilder();

            @Override
            public void onChunk(InferenceService.InferenceAsyncController controller, InferenceService.ChunkType chunkType, String text) {
                if (chunkType == InferenceService.ChunkType.RESPONSE) {
                    name.append(text);
                }
                if (name.length() > 500) {
                    controller.terminateInference();
                } else {
                    controller.continueInference();
                }
            }

            @Override
            public void onCompletion() {
                try {
                    String cleaned = cleanTabName(name.toString());
                    if (StringUtils.isNotBlank(cleaned)) {
                        onName.accept(cleaned);
                    }
                } finally {
                    onEnd.run();
                }
            }

            @Override
            public void onCancel() {
                onEnd.run();
            }

            @Override
            public void onError(Throwable exception) {
                SideQueryLog.get().warn("Failed to name side query tab: {}", exception.getMessage());
                onEnd.run();
            }

            @Override
            public boolean isDead() {
                return token[0] != null && token[0].isCancelled();
            }
        };
        // a prompt of its own, the cache of the conversation stays
        try (InferenceSession _ = InferenceSession.open(SESSION_KIND, "tab-name"); UsageContext _ = UsageContext.open(manuscript)) {
            token[0] = service.stream(payload, protocol, nameCallback);
        }
        return token[0];
    }

    static String cleanTabName(String text) {
        if (text == null) {
            return "";
        }
        String line = text.strip().lines().map(String::strip).filter(StringUtils::isNotBlank).findFirst().orElse("");
        line = StringUtils.strip(line, "\"'*#`.: ");
        return StringUtils.abbreviate(line, 40);
    }

    public List<AI> getAvailableAiModels() throws Exception {
        return aiService.findAllForUser();
    }

    public AI findAi(Long id) throws Exception {
        return id != null ? aiService.find(id) : null;
    }

    public List<Protocol> getAvailableProtocols() throws Exception {
        return protocolService.findAllForUser();
    }

    public Protocol findProtocol(Long id) throws Exception {
        return id != null ? protocolService.find(id) : null;
    }
}