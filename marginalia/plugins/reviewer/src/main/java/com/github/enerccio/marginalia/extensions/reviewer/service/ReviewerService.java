package com.github.enerccio.marginalia.extensions.reviewer.service;

import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import static com.github.enerccio.marginalia.extensions.reviewer.ReviewerLocalization.*;
import com.github.enerccio.llm.commons.domain.components.TokenLimits;
import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.llm.commons.domain.model.impl.Protocol;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.inference.LLMChatMessage;
import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.marginalia.extensions.PartTextRegistry;
import com.github.enerccio.marginalia.extensions.reviewer.model.*;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.utils.UIUtils;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Configurable
public class ReviewerService {

    @Autowired
    private Localization loc;

    @Autowired
    private SettingService settingService;

    @Autowired
    private AIService aiService;

    @Autowired
    private InferenceServices inferenceServices;

    @Autowired
    private ProtocolService protocolService;

    @Autowired
    private ManuscriptService manuscriptService;

    @Autowired
    private ChatMessageService chatMessageService;

    @Autowired
    private PartTextRegistry partTexts;

    @Autowired
    private MessagePromptService messagePromptService;

    @Autowired
    private SummaryService summaryService;

    @Autowired
    private ContentGate contentGate;

    @Autowired
    private LorebookActivationService activationService;

    @Autowired
    private LorebookService lorebookService;

    private static final String MANUSCRIPT_PROFILE_KEY = ReviewerSettings.KEY + ".profile";

    private final Gson gson = new Gson();

    public ReviewerSettings getSettings() throws Exception {
        UserSetting userSetting = settingService.getOrCreate(UserSetting.class);
        JsonObject attrs = userSetting.getAttributes();
        if (attrs == null || !attrs.has(ReviewerSettings.KEY)) {
            // books refer to the profiles by uuid, so even the default one has to be stored
            ReviewerSettings settings = createDefault();
            saveSettings(settings, userSetting);
            settingService.save(userSetting);
            return settings;
        }
        JsonElement stored = attrs.get(ReviewerSettings.KEY);
        ReviewerSettings settings = gson.fromJson(stored, ReviewerSettings.class);
        if (hasProfileWithoutUuid(stored)) {
            // saved before the profiles had a uuid: the ones generated on load are kept
            saveSettings(settings, userSetting);
            settingService.save(userSetting);
        }
        return settings;
    }

    private static boolean hasProfileWithoutUuid(JsonElement stored) {
        if (!stored.isJsonObject() || !stored.getAsJsonObject().has("settings")) {
            return false;
        }
        for (Map.Entry<String, JsonElement> profile : stored.getAsJsonObject().getAsJsonObject("settings").entrySet()) {
            if (!profile.getValue().isJsonObject() || !profile.getValue().getAsJsonObject().has("uuid")) {
                return true;
            }
        }
        return false;
    }

    public ReviewerSettings createDefault() {
        ReviewerSettings settings = new ReviewerSettings();
        settings.getSettings().put("_Default", new ReviewerSetting());
        settings.setDefaultSetting("_Default");
        return settings;
    }

    public void saveSettings(ReviewerSettings settings) throws Exception {
        UserSetting userSetting = settingService.getOrCreate(UserSetting.class);
        saveSettings(settings, userSetting);
        settingService.save(userSetting);
    }

    public void saveSettings(ReviewerSettings settings, UserSetting userSetting) {
        JsonObject attrs = userSetting.getAttributes();
        if (attrs == null) {
            attrs = new JsonObject();
            userSetting.setAttributes(attrs);
        }
        if (attrs.has(ReviewerSettings.KEY)) {
            attrs.remove(ReviewerSettings.KEY);
        }
        attrs.add(ReviewerSettings.KEY, gson.toJsonTree(settings));
    }

    /**
     * The profile for the book: the one chosen on the book if it still exists, the globally selected one otherwise.
     */
    public ReviewerSetting resolveSetting(ReviewerSettings settings, Manuscript manuscript) {
        String uuid = getManuscriptProfile(manuscript);
        if (uuid != null) {
            for (ReviewerSetting setting : settings.getSettings().values()) {
                if (uuid.equals(setting.getUuid())) {
                    return setting;
                }
            }
        }
        return settings.getSettings().get(settings.getDefaultSetting());
    }

    public String getManuscriptProfile(Manuscript manuscript) {
        JsonObject attrs = manuscript.getAttributes();
        if (attrs != null && attrs.has(MANUSCRIPT_PROFILE_KEY) && !attrs.get(MANUSCRIPT_PROFILE_KEY).isJsonNull()) {
            return attrs.get(MANUSCRIPT_PROFILE_KEY).getAsString();
        }
        return null;
    }

    /**
     * @param profileUuid uuid of the profile, {@code null} for the globally selected one
     */
    public Manuscript saveManuscriptProfile(Manuscript manuscript, String profileUuid) throws Exception {
        return manuscriptService.update(manuscript, current -> {
            JsonObject attrs = current.getAttributes();
            if (attrs == null) {
                attrs = new JsonObject();
                current.setAttributes(attrs);
            }
            if (profileUuid == null) {
                attrs.remove(MANUSCRIPT_PROFILE_KEY);
            } else {
                attrs.addProperty(MANUSCRIPT_PROFILE_KEY, profileUuid);
            }
        });
    }

    public List<ReviewerProfile> getProfiles(ReviewerSettings settings) {
        List<ReviewerProfile> profiles = new ArrayList<>();
        settings.getSettings().forEach((name, setting) -> profiles.add(new ReviewerProfile(setting.getUuid(), name)));
        return profiles;
    }

    public AI resolveAI(ReviewerSettings settings, Manuscript manuscript) throws Exception {
        return resolveAI(resolveSetting(settings, manuscript), manuscript);
    }

    public AI resolveAI(ReviewerSetting setting, Manuscript manuscript) throws Exception {
        if (setting.getSelectedAiId() != null) {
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

    public Protocol resolveProtocol(ReviewerSettings settings, Manuscript manuscript) throws Exception {
        return resolveProtocol(resolveSetting(settings, manuscript), manuscript);
    }

    public Protocol resolveProtocol(ReviewerSetting setting, Manuscript manuscript) throws Exception {
        if (setting.getSelectedProtocolId() != null) {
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

    public ReviewData getReviewData(ChatMessage message) {
        JsonObject attrs = message.getAttributes();
        if (attrs != null && attrs.has(ReviewerSettings.KEY)) {
            return gson.fromJson(attrs.get(ReviewerSettings.KEY), ReviewData.class);
        }
        return null;
    }

    public ChatMessage saveReviewData(ChatMessage message, ReviewData data) throws Exception {
        return chatMessageService.update(message, current -> {
            JsonObject attrs = current.getAttributes();
            if (attrs == null) {
                attrs = new JsonObject();
                current.setAttributes(attrs);
            }
            attrs.add(ReviewerSettings.KEY, gson.toJsonTree(data));
        });
    }

    public ChatMessage deleteReviewData(ChatMessage message) throws Exception {
        ChatMessage current = chatMessageService.find(message);
        JsonObject attrs = current.getAttributes();
        if (attrs == null || !attrs.has(ReviewerSettings.KEY)) {
            return current;
        }
        return chatMessageService.update(current, fresh -> {
            if (fresh.getAttributes() != null) {
                fresh.getAttributes().remove(ReviewerSettings.KEY);
            }
        });
    }

    public List<LLMChatMessage> buildChatCompletePrompts(
            InferenceService inferenceService,
            ChatMessage targetMessage,
            ReviewerSetting setting,
            AdvancedOptions advancedOptions) throws Exception {
        String reviewPrompt = (advancedOptions != null && StringUtils.isNotBlank(advancedOptions.getPrompt()))
                ? advancedOptions.getPrompt()
                : setting.getReviewPrompt();
        return buildChatCompletePrompts(inferenceService, targetMessage, setting, advancedOptions, reviewPrompt);
    }

    /**
     * The story and what goes with it, as the options say, and the prompt as the last user message.
     *
     * @param reviewPrompt the last user message (what is asked for)
     */
    public List<LLMChatMessage> buildChatCompletePrompts(
            InferenceService inferenceService,
            ChatMessage targetMessage,
            ReviewerSetting setting,
            AdvancedOptions advancedOptions,
            String reviewPrompt) throws Exception {
        List<LLMChatMessage> payload = new ArrayList<>();

        String prePrompt = setting.getReviewPromptPre();

        List<ChatMessage> branch = chatMessageService.getBranchFromLeaf(targetMessage);
        // the model the review goes to, and its content rating limit (see ContentGate)
        ChatMessage stored = chatMessageService.find(targetMessage.getId());
        Manuscript book = stored == null || stored.getParentScript() == null ? null : manuscriptService.find(stored.getParentScript().getId());
        AI ai = book == null ? null : resolveAI(setting, book);

        if (advancedOptions != null && !advancedOptions.isUsePromptInfo()) {
            int tokenLimit = advancedOptions.getTokenLimit();
            long currentTokens = 0;

            if (StringUtils.isNotBlank(prePrompt)) {
                currentTokens += countTokens(inferenceService, prePrompt);
            }
            if (StringUtils.isNotBlank(reviewPrompt)) {
                currentTokens += countTokens(inferenceService, reviewPrompt);
            }

            // Lorebook background lore attached to target message
            // the lore as the lorebooks are now, without what the model may not get; the stored one only when the book has no lorebook
            String current = book == null ? null : activationService.currentBackgroundLore(book, stored, ai);
            String lore = current != null ? current : messagePromptService.getBackgroundLore(targetMessage);
            boolean includeLore = advancedOptions.isLorebook() && StringUtils.isNotBlank(lore);
            if (includeLore) {
                currentTokens += countTokens(inferenceService, lore);
            }

            // the summaries stand in for the story up to the newest of them, the parts after it are sent as they are
            List<String> summaries = new ArrayList<>();
            ChatMessage stopMessage = null;
            if (advancedOptions.isSummaries()) {
                stopMessage = gatherSummaries(branch, summaries);
            }
            String summaryText = String.join("\n", summaries);
            boolean includeSummaries = StringUtils.isNotBlank(summaryText);
            if (includeSummaries) {
                currentTokens += countTokens(inferenceService, summaryText);
            }

            // Iterate backwards through chat branch to fit within tokenLimit
            List<ChatMessage> selectedMessages = new ArrayList<>();
            for (int i = branch.size() - 1; i >= 0; i--) {
                ChatMessage msg = branch.get(i);
                if (stopMessage != null && stopMessage.getId().equals(msg.getId())) {
                    break;
                }
                String response = partText(msg, advancedOptions);
                if (StringUtils.isBlank(response)) continue;

                // the stored count is of the text a model reads, the stored text is counted again
                long msgTokens = msg.getTokenCount() > 0 && !advancedOptions.isOriginalText()
                        ? msg.getTokenCount()
                        : countTokens(inferenceService, response);

                if (currentTokens + msgTokens > tokenLimit) {
                    break;
                }

                currentTokens += msgTokens;
                selectedMessages.addFirst(msg);
            }

            // Assemble LLMChatMessage list
            if (StringUtils.isNotBlank(prePrompt)) {
                payload.add(LLMChatMessage.of(LLMRole.SYSTEM, prePrompt));
            }
            if (includeLore) {
                payload.add(LLMChatMessage.of(LLMRole.SYSTEM, "Lorebook:\n" + lore));
            }
            if (includeSummaries) {
                payload.add(LLMChatMessage.of(LLMRole.SYSTEM, "Summaries of the story so far:\n" + summaryText));
            }
            for (ChatMessage msg : selectedMessages) {
                payload.add(LLMChatMessage.of(LLMRole.ASSISTANT, partText(msg, advancedOptions)));
            }
            payload.add(LLMChatMessage.of(LLMRole.USER, reviewPrompt));

        } else {
            // Standard prompt info assembly
            if (StringUtils.isNotBlank(prePrompt)) {
                payload.add(LLMChatMessage.of(LLMRole.SYSTEM, prePrompt));
            }

            String buildPrompt = messagePromptService.getBuiltPrompt(targetMessage);
            if (buildPrompt != null && hasHiddenLore(book, ai)) {
                // the stored prompt carries the lore of its generation as text: it can't be filtered
                throw new IllegalStateException(T.localized(STORED_PROMPT_HAS_RATED_LORE));
            }
            if (buildPrompt != null) {
                JsonArray originalChain = gson.fromJson(buildPrompt,JsonArray.class);
                for (int i=0; i<originalChain.size() - 1; i++) {
                    JsonElement je = originalChain.get(i);
                    JsonObject jsonObject = je.getAsJsonObject();
                    payload.add(LLMChatMessage.of(LLMRole.valueOf(jsonObject.get("role").getAsString()),
                            jsonObject.get("content").getAsString()));
                }
            }

            payload.add(LLMChatMessage.of(LLMRole.USER, "[ Generate more story ]"));
            payload.add(LLMChatMessage.of(LLMRole.ASSISTANT, partText(targetMessage, advancedOptions)));
            payload.add(LLMChatMessage.of(LLMRole.USER, reviewPrompt));
        }

        return payload;
    }

    /**
     * Whether an extension (a translator) gives a model another text than the stored one, so that *sending the original text* makes a
     * difference.
     */
    /** Whether the book has lorebooks above the content rating limit of the AI. */
    private boolean hasHiddenLore(Manuscript book, AI ai) throws Exception {
        if (book == null || book.getLorebook() == null) {
            return false;
        }
        Lorebook root = lorebookService.find(book.getLorebook());
        return root != null && !contentGate.hidden(root, contentGate.limitOf(ai)).isEmpty();
    }

    public boolean hasModelTextTransformers() {
        return partTexts.isActive();
    }

    /**
     * The text of a part for the review: what a model reads (the source of the translated speech), or the text as it is stored (the
     * translation) when the option asks for the original.
     */
    private String partText(ChatMessage part, AdvancedOptions advancedOptions) {
        if (advancedOptions != null && advancedOptions.isOriginalText()) {
            return StringUtils.defaultString(part.getResponse());
        }
        return partTexts.forModel(part);
    }

    /**
     * The summaries of the story before the reviewed part, as a generation gathers them: oldest first, a meta summary in place of the
     * summaries it merged. A summary whose story was changed since it was made is left out (a generation would remove it; the
     * review changes nothing).
     *
     * @param branch   the story from the first part to the reviewed one
     * @param summaries gets the texts of the summaries
     * @return the part with the newest summary that is used, it and the parts before it are represented by the summaries; null when
     * there is none
     */
    private ChatMessage gatherSummaries(List<ChatMessage> branch, List<String> summaries) throws Exception {
        // the reviewed part is like the part a generation is about to write: it is not a summary point
        List<ChatMessage> newestFirst = new ArrayList<>(branch.subList(0, Math.max(0, branch.size() - 1)).reversed());
        List<SummaryService.SummaryBlock> blocks = summaryService.collectBlocks(newestFirst).stream()
                .filter(SummaryService.SummaryBlock::isValid).toList();
        if (blocks.isEmpty()) {
            return null;
        }
        blocks.reversed().forEach(block -> summaries.add(StringUtils.defaultString(block.summary().getSummary())));
        return blocks.getFirst().head();
    }

    private long countTokens(InferenceService inferenceService, String text) {
        if (StringUtils.isBlank(text)) return 0;
        try {
            if (inferenceService != null) {
                return inferenceService.countTokensApprox(text);
            }
        } catch (Exception ignored) {}
        return text.length() / 4L; // Rough fallback estimate
    }

    public Integer getTokenLimit(ReviewerSettings settings, Manuscript manuscript) throws Exception {
        return getTokenLimit(resolveSetting(settings, manuscript), manuscript);
    }

    public Integer getTokenLimit(ReviewerSetting setting, Manuscript manuscript) throws Exception {
        AI ai = resolveAI(setting, manuscript);
        Protocol protocol = resolveProtocol(setting, manuscript);
        // room for the response is reserved, the prompt gets the rest of the context
        return TokenLimits.promptTokens(ai, protocol);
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

    public ChatMessage refreshMessage(ChatMessage message) throws Exception {
        return chatMessageService.find(message);
    }
}