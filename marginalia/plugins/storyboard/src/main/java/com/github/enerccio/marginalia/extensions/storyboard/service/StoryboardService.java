package com.github.enerccio.marginalia.extensions.storyboard.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.github.enerccio.llm.commons.domain.components.TokenLimits;
import com.github.enerccio.llm.commons.domain.model.impl.*;
import com.github.enerccio.llm.commons.domain.model.impl.settings.AppSettings;
import com.github.enerccio.llm.commons.domain.security.AdminGuard;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.inference.LLMChatMessage;
import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.llm.commons.domain.service.structured.SchemaCheck;
import com.github.enerccio.llm.commons.domain.service.structured.StructuredOutputs;
import com.github.enerccio.llm.commons.domain.templates.TemplateVariables;
import com.github.enerccio.marginalia.domain.model.impl.*;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.marginalia.domain.service.impl.generation.dto.LorebookEntryVerdict;
import com.github.enerccio.marginalia.domain.templates.LorebookTemplateData;
import com.github.enerccio.marginalia.domain.templates.StoryTemplateContext;
import com.github.enerccio.marginalia.extensions.PartTextRegistry;
import com.github.enerccio.marginalia.extensions.storyboard.StoryboardLog;
import com.github.enerccio.marginalia.extensions.storyboard.logic.ClipCodes;
import com.github.enerccio.marginalia.extensions.storyboard.logic.Hashes;
import com.github.enerccio.marginalia.extensions.storyboard.logic.PartLinks;
import com.github.enerccio.marginalia.extensions.storyboard.logic.PromptText;
import com.github.enerccio.marginalia.extensions.storyboard.logic.ShotList;
import com.github.enerccio.marginalia.extensions.storyboard.model.*;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.util.*;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import static com.github.enerccio.marginalia.extensions.storyboard.StoryboardLocalization.*;

/**
 * What the storyboard does with the book: keeps its data, builds the requests to the language model (the script, the cast, the clips, a change of
 * one clip), takes in the videos that come back and exports the prompts. The lore is activated by the text of the scene, as in a generation.
 */
@Configurable
public class StoryboardService {

    /** A video that is kept as it came (without ffmpeg) must not be larger. */
    static final long MAX_PLAIN_BYTES = 10L * 1024 * 1024;
    /** A file of the linked folder that was changed this short ago is still being written. */
    private static final long SETTLED_MILLIS = 10_000;
    private static final String SESSION_KIND = "storyboard";
    private static final Pattern PLACEHOLDER = Pattern.compile("\\{\\{\\s*([a-zA-Z]+)\\s*}}");

    @Autowired
    private ContentGate contentGate;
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
    private LorebookActivationService activationService;
    @Autowired
    private TagRelationService tagRelationService;
    @Autowired
    private SummaryService summaryService;
    @Autowired
    private InferenceServices inferenceServices;
    @Autowired
    private ResourceService resourceService;
    @Autowired
    private StorageLocationService storageLocations;
    @Autowired
    private AdminGuard adminGuard;

    private final Gson gson = new Gson();

    /** What a request is for; each kind has a prompt cache of its own on the server. */
    public enum Pass {
        SCRIPT, CAST, CLIPS, EDIT
    }

    /**
     * A request ready to be sent.
     *
     * @param parts       the parts of the scene as the model gets them, null when it does not get the story
     * @param scriptHash  the script the model gets
     * @param promptLimit the room the model has for the prompt, 0 when it is not known
     */
    public record Request(Pass pass, List<LLMChatMessage> payload, AI ai, Protocol protocol, InferenceService service, Class<?> answer,
                          List<PartLink> parts, String scriptHash, long promptTokens, int promptLimit, int loreEntries, int skippedLore) {

        public boolean exceedsContext() {
            return promptLimit > 0 && promptTokens > promptLimit;
        }

        public String asText() {
            StringBuilder text = new StringBuilder();
            for (LLMChatMessage message : payload) {
                text.append("--- ").append(message.getRole()).append(" ---\n").append(message.getContent()).append("\n\n");
            }
            return text.toString().strip();
        }
    }

    public enum Outcome {
        COMPLETED, CANCELLED, FAILED
    }

    /** Receives the answer, from the thread of the request. */
    public interface Listener {

        /** Everything received so far; the answer is empty while the model thinks. */
        void onProgress(String text, boolean thinking);

        /** Called once; {@code text} is what came in. An answer that does not have the form it was asked for is a failure. */
        void onDone(Outcome outcome, String text, Throwable error);
    }

    // --- the storyboard of the book ---

    private StoryboardStore store() {
        return new StoryboardStore(manuscriptService, resourceService);
    }

    public Storyboard load(Manuscript book) throws Exception {
        return store().load(book);
    }

    /** See {@link StoryboardStore#update}. */
    public Storyboard update(Manuscript book, Consumer<Storyboard> change) throws Exception {
        return store().update(book, change);
    }

    // --- settings ---

    public StoryboardSettings settings() {
        try {
            JsonObject attributes = settingService.getOrCreate(UserSetting.class).getAttributes();
            StoryboardSettings settings = attributes != null && attributes.has(StoryboardSettings.KEY)
                    ? gson.fromJson(attributes.get(StoryboardSettings.KEY), StoryboardSettings.class) : null;
            return settings == null ? new StoryboardSettings() : settings;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    public void saveSettings(StoryboardSettings settings) throws Exception {
        UserSetting userSetting = settingService.getOrCreate(UserSetting.class);
        saveSettings(settings, userSetting);
        settingService.save(userSetting);
    }

    /** Puts the settings into the user settings that are being edited; the caller saves them. */
    public void saveSettings(StoryboardSettings settings, UserSetting userSetting) {
        if (userSetting.getAttributes() == null) {
            userSetting.setAttributes(new JsonObject());
        }
        userSetting.getAttributes().add(StoryboardSettings.KEY, gson.toJsonTree(settings));
    }

    public AI resolveAI(StoryboardSettings settings, Manuscript book) throws Exception {
        AI chosen = settings.aiId == null ? null : aiService.find(settings.aiId);
        return chosen != null && !chosen.isDeleted() ? chosen : aiService.find(book.getAi());
    }

    public Protocol resolveProtocol(StoryboardSettings settings, Manuscript book) throws Exception {
        Protocol chosen = settings.protocolId == null ? null : protocolService.find(settings.protocolId);
        return chosen != null && !chosen.isDeleted() ? chosen : protocolService.find(book.getProtocol());
    }

    public boolean isAdmin() {
        try {
            return adminGuard.isAdmin();
        } catch (Exception e) {
            return false;
        }
    }

    /** Where the full videos are, the same for every user. */
    public VideoStorage videoStorage() throws Exception {
        JsonObject attributes = settingService.findOrBlank(AppSettings.class, null).getAttributes();
        VideoStorage storage = attributes != null && attributes.has(StoryboardSettings.KEY)
                ? gson.fromJson(attributes.get(StoryboardSettings.KEY), VideoStorage.class) : null;
        return storage == null ? VideoStorage.NONE : storage;
    }

    /** Only for an administrator. */
    public void saveVideoStorage(VideoStorage storage) throws Exception {
        adminGuard.requireAdmin();
        AppSettings app = settingService.getOrCreateApp(AppSettings.class);
        if (app.getAttributes() == null) {
            app.setAttributes(new JsonObject());
        }
        app.getAttributes().add(StoryboardSettings.KEY, gson.toJsonTree(storage));
        settingService.save(app);
    }

    /** The storage locations to choose from; only for an administrator. */
    public List<StorageLocationService.StorageLocation> allLocations(StorageLocationService.Mode mode) throws Exception {
        adminGuard.requireAdmin();
        return storageLocations.findAll().stream().filter(location -> location.mode() == mode).toList();
    }

    private boolean mayUse(String location) throws Exception {
        return location != null && storageLocations.findForUser().stream().anyMatch(own -> own.id().equals(location) && own.available());
    }

    // --- the story ---

    /** The parts of the active branch, from the first. */
    public List<ChatMessage> branch(Manuscript book) throws Exception {
        Manuscript current = manuscriptService.find(book);
        if (current == null || current.getActiveLeaf() == null) {
            return List.of();
        }
        ChatMessage leaf = chatMessageService.find(current.getActiveLeaf());
        return leaf == null ? List.of() : chatMessageService.getBranchFromLeaf(leaf);
    }

    public static List<PartLinks.Part> parts(List<ChatMessage> branch) {
        return branch.stream().map(part -> new PartLinks.Part(part.getUuid(), Hashes.of(part.getResponse()))).toList();
    }

    // --- requests ---

    public Request scriptRequest(Manuscript book, Storyboard board, Scene scene) throws Exception {
        StoryboardSettings settings = settings();
        String prompt = fill(StringUtils.defaultIfBlank(settings.scriptPrompt, T.defaults().scriptPrompt()), Map.of());
        return withStory(Pass.SCRIPT, null, book, scene, settings, "", prompt);
    }

    public Request castRequest(Manuscript book, Storyboard board, Scene scene) throws Exception {
        requireScript(scene);
        StoryboardSettings settings = settings();
        String prompt = fill(StringUtils.defaultIfBlank(settings.castPrompt, T.defaults().castPrompt()), Map.of("language", language(settings)));
        return withStory(Pass.CAST, CastAnswer.class, book, scene, settings, scriptAndCast(board, scene), prompt);
    }

    public Request clipsRequest(Manuscript book, Storyboard board, Scene scene) throws Exception {
        requireScript(scene);
        StoryboardSettings settings = settings();
        String after = scriptAndCast(board, scene);
        List<Clip> locked = scene.clips.stream().filter(clip -> clip.locked).toList();
        if (!locked.isEmpty()) {
            after += "\n\n" + block(StoryboardDefaults.LOCKED, clipsText(locked, null));
        }
        String prompt = clipPrompt(StringUtils.defaultIfBlank(settings.clipsPrompt, T.defaults().clipsPrompt()), settings, board, Map.of("seconds", "5"));
        return withStory(Pass.CLIPS, ClipAnswer.class, book, scene, settings, after, prompt);
    }

    /** A change of one clip. It gets the script, the cast and all the clips, but not the story: it is short, so that it answers soon. */
    public Request editRequest(Manuscript book, Storyboard board, Scene scene, Clip clip, ClipTask task, String instruction) throws Exception {
        StoryboardSettings settings = settings();
        String system = scriptAndCast(board, scene) + "\n\n" + block(StoryboardDefaults.CLIPS, clipsText(scene.clips, clip.code));
        String prompt = clipPrompt(StringUtils.defaultIfBlank(settings.editPrompt, T.defaults().editPrompt()), settings, board,
                Map.of("task", T.defaults().task(task), "instruction", StringUtils.defaultIfBlank(instruction, "-").strip()));
        AI ai = resolveAI(settings, book);
        return request(Pass.EDIT, ClipAnswer.class, ai, resolveProtocol(settings, book), inferenceServices.forAI(ai), head(settings) + system.strip(), prompt, null,
                scene, new Lore("", 0, 0));
    }

    private static void requireScript(Scene scene) {
        if (StringUtils.isBlank(scene.script)) {
            throw new IllegalStateException(T.localized(WRITE_THE_SCRIPT_FIRST));
        }
    }

    private static String language(StoryboardSettings settings) {
        return StringUtils.defaultIfBlank(settings.promptLanguage, "English").strip();
    }

    private static String head(StoryboardSettings settings) {
        return StringUtils.isBlank(settings.initialQuery) ? "" : settings.initialQuery.strip() + "\n\n";
    }

    private static String clipPrompt(String prompt, StoryboardSettings settings, Storyboard board, Map<String, String> values) {
        String style = StringUtils.defaultIfBlank(settings.profile(board.profile).style, T.defaults().style(board.profile));
        Map<String, String> all = new HashMap<>(values);
        all.put("language", language(settings));
        all.put("style", style);
        // the rules have placeholders of their own
        all.put("rules", fill(T.defaults().clipRules(), all));
        return fill(prompt, all);
    }

    /** Replaces the known placeholders once: what a value has in double braces stays as it is. */
    static String fill(String prompt, Map<String, String> values) {
        return PLACEHOLDER.matcher(prompt).replaceAll(match -> Matcher.quoteReplacement(values.getOrDefault(match.group(1), match.group())));
    }

    private static String block(String name, String content) {
        return "===== " + name + " START =====\n\n" + content.strip() + "\n\n===== " + name + " END =====";
    }

    private static String scriptAndCast(Storyboard board, Scene scene) {
        return (scene.script.isBlank() ? "" : block(StoryboardDefaults.SCRIPT, scene.script) + "\n\n") + block(StoryboardDefaults.CAST, castText(board.cast));
    }

    /** The cast for the model, by kind: next to a name the kind would be copied as a part of it. */
    static String castText(List<CastEntry> cast) {
        StringBuilder text = new StringBuilder();
        for (CastKind kind : CastKind.values()) {
            List<CastEntry> entries = cast.stream().filter(entry -> entry.kind == kind && !entry.name.isBlank()).toList();
            if (!entries.isEmpty()) {
                text.append(text.isEmpty() ? "" : "\n").append(kind).append("\n");
                entries.forEach(entry -> text.append("- ").append(entry.name.strip()).append(": ").append(entry.look.strip()).append("\n"));
            }
        }
        return text.isEmpty() ? "-" : text.toString();
    }

    /** The clips for the model, one JSON object in a line; the one with the code is marked. */
    static String clipsText(List<Clip> clips, String marked) {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < clips.size(); i++) {
            Clip clip = clips.get(i);
            JsonObject json = new Gson().toJsonTree(clip).getAsJsonObject();
            for (String internal : List.of("code", "continuesCode", "promptFields", "scriptHash", "locked", "startImage", "takes", "chosenTake")) {
                json.remove(internal);
            }
            text.append(clip.code.equals(marked) ? ">>> " : "").append(i + 1).append(". ").append(json).append("\n");
        }
        return text.toString();
    }

    private Request withStory(Pass pass, Class<?> answer, Manuscript book, Scene scene, StoryboardSettings settings, String after, String prompt) throws Exception {
        List<ChatMessage> branch = branch(book);
        List<PartLinks.Part> parts = parts(branch);
        List<Integer> numbers = PartLinks.find(parts, scene.parts).stream().map(PartLinks.Found::number).filter(number -> number > 0).toList();
        if (numbers.isEmpty()) {
            throw new IllegalStateException(T.localized(CHOOSE_THE_PARTS_FIRST));
        }
        int from = Collections.min(numbers);
        int to = Collections.max(numbers);
        int contextFrom = Math.max(1, from - Math.max(0, scene.contextBefore));
        int contextTo = Math.min(branch.size(), to + Math.max(0, scene.contextAfter));
        StringBuilder story = new StringBuilder();
        for (int i = contextFrom; i <= contextTo; i++) {
            String text = partTexts.forModel(branch.get(i - 1));
            if (StringUtils.isNotBlank(text)) {
                story.append("[Part ").append(i).append("]\n").append(text.strip()).append("\n\n");
            }
        }
        if (story.isEmpty()) {
            throw new IllegalStateException(T.localized(THE_PARTS_HAVE_NO_TEXT));
        }
        String scope = "[Parts] The scene is in the parts " + from + " to " + to + " of the " + StoryboardDefaults.STORY + "."
                + (contextFrom < from || contextTo > to ? " The other parts are only the context: do not show what happens in them." : "");
        String fixed = block(StoryboardDefaults.STORY, story.toString())
                + (StringUtils.isBlank(scene.description) ? "" : "\n\n" + block(StoryboardDefaults.DESCRIPTION, scene.description))
                + (after.isEmpty() ? "" : "\n\n" + after);
        // a smaller model forgets which passage the author chose when it stands only before the long rules and the story
        String user = prompt + "\n\n" + scope + (pass != Pass.SCRIPT || StringUtils.isBlank(scene.description) ? ""
                : "\n\n[" + StoryboardDefaults.DESCRIPTION + "] " + scene.description.strip());

        AI ai = resolveAI(settings, book);
        Protocol protocol = resolveProtocol(settings, book);
        InferenceService service = inferenceServices.forAI(ai);
        int limit = TokenLimits.promptTokens(ai, protocol);
        long budget = limit <= 0 ? Long.MAX_VALUE
                : Math.max(0, limit - service.countTokensApprox(head(settings) + fixed) - service.countTokensApprox(user));
        Lore lore = buildLore(book, branch, story + "\n" + scene.description + "\n" + scene.script, budget, ai, service);
        String system = head(settings) + (lore.text().isEmpty() ? "" : block(StoryboardDefaults.LORE, lore.text()) + "\n\n") + fixed;
        return request(pass, answer, ai, protocol, service, system, user, PartLinks.link(parts, from, to), scene, lore);
    }

    private static Request request(Pass pass, Class<?> answer, AI ai, Protocol protocol, InferenceService service, String system, String user, List<PartLink> parts,
                                   Scene scene, Lore lore) throws Exception {
        List<LLMChatMessage> payload = List.of(LLMChatMessage.of(LLMRole.SYSTEM, system), LLMChatMessage.of(LLMRole.USER, user));
        long tokens = service.countTokensApprox(system) + service.countTokensApprox(user);
        return new Request(pass, payload, ai, protocol, service, answer, parts, Hashes.of(scene.script), tokens, TokenLimits.promptTokens(ai, protocol),
                lore.used(), lore.skipped());
    }

    // --- lore ---

    private record Lore(String text, int used, int skipped) {
    }

    /**
     * The lore the text activates, like the generation: the lorebook of the book and its sub lorebooks, the entries whose filters
     * are found in the text (and the ones the scan depth brings in), rendered as templates, in the order they are used. Entries are added
     * until the budget is spent; the rest are left out.
     */
    private Lore buildLore(Manuscript manuscript, List<ChatMessage> branch, String matchedText, long budget,
                           AI ai, InferenceService service) throws Exception {
        Manuscript current = manuscriptService.find(manuscript);
        Lorebook root = current.getLorebook() != null ? lorebookService.find(current.getLorebook()) : null;
        if (root == null) {
            return new Lore("", 0, 0);
        }
        // only the lorebooks the model may be sent (its content rating limit)
        List<Lorebook> books = activationService.collectLorebooks(root, ai);
        List<String> tags = tagRelationService.getTagsForObject(current).stream().map(Tag::getValue).toList();
        LorebookTemplateData data = createTemplateData(current, branch);

        StringBuilder lore = new StringBuilder();
        long used = 0;
        int count = 0;
        int skipped = 0;
        for (LorebookEntryVerdict verdict : activationService.evaluateAll(root, books, tags, matchedText)) {
            if (!verdict.verdict().activated()) {
                continue;
            }
            String payload = activationService.renderPayload(verdict.entry(), data, contentGate.limitOf(ai));
            if (StringUtils.isBlank(payload)) {
                continue;
            }
            String entry = "[" + verdict.entry().getName() + "]:\n" + payload.strip();
            long tokens = service.countTokensApprox(entry);
            if (skipped > 0 || used + tokens > budget) {
                // the entries come in the order of their importance: once one does not fit, the later ones stay out too
                skipped++;
                continue;
            }
            lore.append(entry).append("\n\n");
            used += tokens;
            count++;
        }
        return new Lore(lore.toString().strip(), count, skipped);
    }

    /**
     * Template data for lorebook entries, set up like a quiet generation after the last part of the active branch. The context is a
     * throw-away copy - variables set by the entries are not stored.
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

    // --- inference ---

    /** Streams the answer; an answer with a form is checked when it is complete. */
    public CancellationToken stream(Request request, Listener listener) throws Exception {
        JsonNode schema = request.answer() == null ? null : StructuredOutputs.schemaOf(request.answer());
        CancellationToken[] token = new CancellationToken[1];
        InferenceService.InferenceAsyncCallback callback = new InferenceService.InferenceAsyncCallback() {
            private final StringBuilder text = new StringBuilder();

            @Override
            public void onChunk(InferenceService.InferenceAsyncController controller, InferenceService.ChunkType chunkType, String chunk) {
                boolean thinking = chunkType == InferenceService.ChunkType.REASONING;
                if (!thinking) {
                    text.append(chunk);
                }
                listener.onProgress(text.toString(), thinking);
                controller.continueInference();
            }

            @Override
            public void onCompletion() {
                String answer = text.toString();
                if (schema != null) {
                    SchemaCheck check = StructuredOutputs.validate(schema, answer);
                    if (!check.valid()) {
                        // the errors quote the answer: story text is not for the log of a release
                        StoryboardLog.get().debug("The answer does not have the form it was asked for: {}", check.errors());
                        listener.onDone(Outcome.FAILED, answer, new IllegalStateException(T.localized(THE_ANSWER_HAS_ANOTHER_FORM)));
                        return;
                    }
                }
                listener.onDone(Outcome.COMPLETED, answer, null);
            }

            @Override
            public void onCancel() {
                listener.onDone(Outcome.CANCELLED, text.toString(), null);
            }

            @Override
            public void onError(Throwable exception) {
                listener.onDone(Outcome.FAILED, text.toString(), exception);
            }

            @Override
            public boolean isDead() {
                return token[0] != null && token[0].isCancelled();
            }
        };
        try (InferenceSession _ = InferenceSession.open(SESSION_KIND, request.pass().name().toLowerCase(Locale.ROOT))) {
            token[0] = schema == null ? request.service().stream(request.payload(), request.protocol(), callback)
                    : request.service().stream(request.payload(), request.protocol(), schema, null, callback);
        }
        return token[0];
    }

    // --- the videos ---

    /** The key of a linked file that was taken in, so that a video that was removed again does not come back. */
    private static String linkedKey(StorageLocationService.LocationFile file) {
        return Hashes.of(file.path() + "\n" + file.size()).substring(0, 16);
    }

    /** A file of the linked folder and the clip its name belongs to. */
    public record LinkedVideo(StorageLocationService.LocationFile file, String code) {
    }

    /** Whether there is a linked folder the user may use now. */
    public boolean hasLinkedFolder() {
        try {
            return mayUse(videoStorage().linked());
        } catch (Exception e) {
            StoryboardLog.get().warn("The storage locations could not be read: {}", e.getMessage(), e);
            return false;
        }
    }

    /** The videos of the linked folder that belong to a clip of the book and were not taken in yet. */
    public List<LinkedVideo> newLinkedVideos(Storyboard board) throws Exception {
        VideoStorage storage = videoStorage();
        if (!mayUse(storage.linked())) {
            return List.of();
        }
        Set<String> codes = currentCodes(board);
        List<LinkedVideo> found = new ArrayList<>();
        for (StorageLocationService.LocationFile file : storageLocations.listFiles(storage.linked(), StringUtils.trimToNull(storage.linkedFolder()))) {
            String code = file.folder() ? null : ClipCodes.in(file.name(), codes);
            if (code != null && isVideoName(file.name()) && !board.taken.contains(linkedKey(file))
                    && System.currentTimeMillis() - file.lastModified() > SETTLED_MILLIS) {
                found.add(new LinkedVideo(file, code));
            }
        }
        found.sort(Comparator.comparingLong(video -> video.file().lastModified()));
        return found;
    }

    /** The codes of the clips that are in the scenes now. */
    public static Set<String> currentCodes(Storyboard board) {
        Set<String> codes = new HashSet<>();
        board.scenes.forEach(scene -> scene.clips.forEach(clip -> codes.add(clip.code)));
        return codes;
    }

    public static boolean isVideoName(String name) {
        return Set.of("mp4", "m4v", "mov", "webm", "mkv").contains(FilenameUtils.getExtension(name).toLowerCase(Locale.ROOT));
    }

    /** Takes in a video of the linked folder: the file stays where it is and is referenced. */
    public Storyboard importLinked(Manuscript book, LinkedVideo video) throws Exception {
        Resource full = storageLocations.attach(videoStorage().linked(), video.file().path(), Manuscript.class, book.getId());
        Path file = resourceService.getResourceFile(full).toPath();
        return importVideo(book, video.code(), file, video.file().name(), full, linkedKey(video.file()));
    }

    /** Takes in an uploaded video. The file is not deleted. */
    public Storyboard importUpload(Manuscript book, String code, Path file, String name) throws Exception {
        return importVideo(book, code, file, name, null, null);
    }

    /**
     * Makes a take of the clip from the video: the preview, the poster and the last frame, and the full video in the managed location when there is
     * one. It runs ffmpeg and copies the file, so it must not run on the thread of the page nor in a transaction.
     */
    private Storyboard importVideo(Manuscript book, String code, Path file, String name, Resource full, String linkedKey) throws Exception {
        List<String> made = new ArrayList<>();
        if (full != null) {
            made.add(full.getUuid());
        }
        Path folder = Files.createTempDirectory("storyboard-video");
        try {
            VideoFiles.Kind kind = Files.isRegularFile(file) ? VideoFiles.kindOf(file) : null;
            if (kind == null) {
                throw new VideoException(T.localized(NOT_A_VIDEO).formatted(name));
            }
            Take take = new Take();
            take.fileName = name;
            take.size = Files.size(file);
            take.hash = hash(file);
            take.created = System.currentTimeMillis();

            boolean encoded = VideoFiles.available();
            if (encoded) {
                Path preview = folder.resolve("preview.mp4");
                Path poster = folder.resolve("poster.jpg");
                Path last = folder.resolve("last.jpg");
                VideoFiles.preview(file, kind, preview);
                VideoFiles.poster(file, kind, poster);
                VideoFiles.lastFrame(file, kind, last);
                take.preview = keep(made, resourceService.upload(code + "-preview.mp4", Files.readAllBytes(preview), "video/mp4"), book);
                take.poster = keep(made, resourceService.uploadImage(code + "-poster.jpg", Files.readAllBytes(poster)), book);
                take.lastFrame = keep(made, resourceService.uploadImage(code + "-last.jpg", Files.readAllBytes(last)), book);
            }
            String managed = videoStorage().managed();
            if (full != null) {
                take.full = full.getUuid();
            } else if (mayUse(managed)) {
                try (InputStream in = Files.newInputStream(file)) {
                    take.full = keep(made, storageLocations.store(managed, in, name, kind.mime), book);
                }
            }
            if (!encoded && take.full == null) {
                if (take.size > MAX_PLAIN_BYTES) {
                    throw new VideoException(T.localized(TOO_LARGE_WITHOUT_FFMPEG).formatted(name));
                }
                take.preview = keep(made, resourceService.upload(code + "-preview." + kind.extension, Files.readAllBytes(file), kind.mime), book);
            }

            boolean[] added = new boolean[1];
            Storyboard result = update(book, board -> {
                added[0] = false;
                for (Scene scene : board.scenes) {
                    for (Clip clip : scene.clips) {
                        if (clip.code.equals(code)) {
                            take.promptHash = Hashes.of(PromptText.expand(clip.prompt, board.cast));
                            clip.takes.add(take);
                            clip.chosenTake = take.id;
                            added[0] = true;
                        }
                    }
                }
                if (added[0] && linkedKey != null) {
                    board.taken.add(linkedKey);
                }
            });
            if (!added[0]) {
                throw new VideoException(T.localized(THE_CLIP_IS_GONE));
            }
            made.clear();
            return result;
        } finally {
            if (!made.isEmpty()) {
                resourceService.softDelete(made);
            }
            deleteAll(folder);
        }
    }

    private String keep(List<String> made, Resource resource, Manuscript book) throws Exception {
        made.add(resource.getUuid());
        return resourceService.link(resource, Manuscript.class, book.getId()).getUuid();
    }

    private static String hash(Path file) throws IOException {
        MessageDigest digest = Hashes.sha256();
        try (InputStream in = new DigestInputStream(Files.newInputStream(file), digest)) {
            in.transferTo(java.io.OutputStream.nullOutputStream());
        }
        return HexFormat.of().formatHex(digest.digest());
    }

    private static void deleteAll(Path folder) {
        try (Stream<Path> files = Files.list(folder)) {
            for (Path file : files.toList()) {
                Files.deleteIfExists(file);
            }
            Files.deleteIfExists(folder);
        } catch (IOException e) {
            StoryboardLog.get().warn("The temporary folder {} could not be deleted", folder, e);
        }
    }

    /** Stores an image of the storyboard (the look of an entry of the cast, the start of a clip) and gives its uuid. */
    public String storeImage(Manuscript book, String name, byte[] content) throws Exception {
        return resourceService.uploadImage(name, content, Manuscript.class, book.getId()).getUuid();
    }

    /** Another resource with the same picture, for a clip that starts with the last frame of a take: the take may be deleted. */
    public String copyImage(Manuscript book, String uuid) throws Exception {
        Resource image = resourceService.findImage(uuid);
        return image == null ? null : resourceService.link(resourceService.copy(image), Manuscript.class, book.getId()).getUuid();
    }

    /** Whether the full video of the take can be played now. */
    public boolean fullAvailable(Take take) {
        try {
            Resource full = take == null || take.full == null ? null : resourceService.findForUser(take.full);
            return full != null && resourceService.getResourceFile(full).isFile();
        } catch (Exception e) {
            return false;
        }
    }

    // --- the export ---

    public String exportJson(Storyboard board, List<Scene> scenes) {
        return ShotList.json(scenes, board.cast, settings().profile(board.profile), this::imageName);
    }

    public String exportMarkdown(Storyboard board, List<Scene> scenes) {
        return ShotList.markdown(scenes, board.cast, settings().profile(board.profile));
    }

    /** The two files with the images the clips use. */
    public byte[] exportZip(Storyboard board, List<Scene> scenes) throws Exception {
        Set<String> images = new LinkedHashSet<>();
        scenes.forEach(scene -> scene.clips.forEach(clip -> images.add(clip.startImage)));
        board.cast.forEach(entry -> images.add(entry.image));
        images.remove(null);
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (ZipOutputStream zip = new ZipOutputStream(bytes)) {
            entry(zip, "clips.json", exportJson(board, scenes).getBytes(StandardCharsets.UTF_8));
            entry(zip, "shot-list.md", exportMarkdown(board, scenes).getBytes(StandardCharsets.UTF_8));
            for (String uuid : images) {
                String name = imageName(uuid);
                if (name != null) {
                    entry(zip, name, resourceService.getResourceData(resourceService.findForUser(uuid)));
                }
            }
        }
        return bytes.toByteArray();
    }

    private static void entry(ZipOutputStream zip, String name, byte[] content) throws IOException {
        zip.putNextEntry(new ZipEntry(name));
        zip.write(content);
        zip.closeEntry();
    }

    /** The name of an image in the export, null when its file is not there. */
    private String imageName(String uuid) {
        try {
            Resource image = resourceService.findForUser(uuid);
            return image == null || !resourceService.getResourceFile(image).isFile() ? null
                    : "images/" + uuid + "." + FilenameUtils.getExtension(image.getPath());
        } catch (Exception e) {
            return null;
        }
    }
}
