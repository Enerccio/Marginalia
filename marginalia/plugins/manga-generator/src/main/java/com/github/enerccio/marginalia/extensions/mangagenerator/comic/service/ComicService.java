package com.github.enerccio.marginalia.extensions.mangagenerator.comic.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.github.enerccio.llm.commons.domain.components.TokenLimits;
import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.domain.model.impl.Protocol;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.inference.LLMAttachment;
import com.github.enerccio.llm.commons.domain.service.inference.LLMChatMessage;
import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.llm.commons.domain.service.structured.SchemaCheck;
import com.github.enerccio.llm.commons.domain.service.structured.StructuredOutputs;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.marginalia.domain.service.ManuscriptService;
import com.github.enerccio.marginalia.extensions.mangagenerator.service.PromptTemplates;
import com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLog;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.*;
import com.github.enerccio.marginalia.extensions.mangagenerator.model.Manga;
import com.github.enerccio.marginalia.extensions.mangagenerator.model.MangaSection;
import com.github.enerccio.marginalia.extensions.mangagenerator.service.MangaService;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/** The drawn pages of the books of the user: their storage, the settings, and what a {@link ComicRunner} needs of the application. */
@Configurable
public class ComicService {

    @Autowired
    private SettingService settingService;
    @Autowired
    private AIService aiService;
    @Autowired
    private ProtocolService protocolService;
    @Autowired
    private InferenceServices inferenceServices;
    @Autowired
    private ManuscriptService manuscriptService;
    @Autowired
    private ResourceService resourceService;

    private final MangaService mangas;
    private final ImageBridge images;
    private final Gson gson = new Gson();

    public ComicService(MangaService mangas, ImageBridge images) {
        this.mangas = mangas;
        this.images = images;
    }

    public ImageBridge images() {
        return images;
    }

    public ComicStore store(Manuscript book) {
        return new ComicStore(book, manuscriptService, resourceService);
    }

    // --- settings ---

    public ComicSettings settings() {
        try {
            JsonObject attributes = settingService.getOrCreate(UserSetting.class).getAttributes();
            ComicSettings settings = attributes != null && attributes.has(ComicSettings.KEY)
                    ? gson.fromJson(attributes.get(ComicSettings.KEY), ComicSettings.class) : null;
            return settings == null ? new ComicSettings() : settings;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    /** The settings with the texts and the LoRAs of the profile the book is drawn with: not to be saved. */
    public ComicSettings settings(ComicData data) {
        return settings().drawnWith(data.profile);
    }

    /** Puts the settings into the user settings that are being edited; the caller saves them. */
    public void saveSettings(ComicSettings settings, UserSetting userSetting) {
        if (userSetting.getAttributes() == null) {
            userSetting.setAttributes(new JsonObject());
        }
        userSetting.getAttributes().add(ComicSettings.KEY, gson.toJsonTree(settings));
    }

    public void saveSettings(ComicSettings settings) throws Exception {
        UserSetting userSetting = settingService.getOrCreate(UserSetting.class);
        saveSettings(settings, userSetting);
        settingService.save(userSetting);
    }

    public AI findAi(Long id) throws Exception {
        AI ai = id == null ? null : aiService.find(id);
        return ai == null || ai.isDeleted() ? null : ai;
    }

    public Protocol findProtocol(Long id) throws Exception {
        Protocol protocol = id == null ? null : protocolService.find(id);
        return protocol == null || protocol.isDeleted() ? null : protocol;
    }

    public AI planAi(ComicSettings settings, Manuscript book) throws Exception {
        AI ai = findAi(settings.planAiId);
        return ai != null ? ai : mangas.resolveAI(mangas.getSettings(), book);
    }

    private Protocol planProtocol(ComicSettings settings, Manuscript book) throws Exception {
        Protocol protocol = findProtocol(settings.planProtocolId);
        return protocol != null ? protocol : mangas.resolveProtocol(mangas.getSettings(), book);
    }

    /** The model that checks the pictures, else the one that plans. */
    public AI checkAi(ComicSettings settings, Manuscript book) throws Exception {
        AI ai = findAi(settings.checkAiId);
        return ai != null ? ai : planAi(settings, book);
    }

    // --- the work ---

    /** Everything a run needs, for the current user. */
    public ComicRunner runner(Manuscript book, ComicRunner.Progress progress, BooleanSupplier stop) throws Exception {
        ComicSettings settings = settings(store(book).load());
        AI planAi = planAi(settings, book);
        Protocol planProtocol = planProtocol(settings, book);
        AI checkAi = checkAi(settings, book);
        Protocol own = findProtocol(settings.checkProtocolId);
        Protocol checkProtocol = own != null ? own : planProtocol;
        ComicRunner.Models models = new ComicRunner.Models() {
            @Override
            public <T> T ask(Job job, String prompt, List<byte[]> pictures, Class<T> answer, Consumer<LogDetails.Answer> said) throws Exception {
                boolean check = job == Job.CHECK || job == Job.CHECK_SHEET;
                return ComicService.this.ask(check ? checkAi : planAi, check ? checkProtocol : planProtocol, "comic-" + job.name().toLowerCase(Locale.ROOT), prompt,
                        pictures, answer, stop, said);
            }

            @Override
            public String name(Job job) {
                AI ai = job == Job.CHECK || job == Job.CHECK_SHEET ? checkAi : planAi;
                return ai == null ? "" : ai.getName();
            }

            @Override
            public boolean seesPictures(Job job) {
                AI ai = job == Job.CHECK || job == Job.CHECK_SHEET ? checkAi : planAi;
                return ai != null && ai.isMultimodal();
            }
        };
        Map<String, ImageBridge.Backend> backends = images.backends().stream().collect(Collectors.toMap(ImageBridge.Backend::id, backend -> backend, (one, _) -> one));
        ComicRunner.Drawing drawing = new ComicRunner.Drawing() {
            @Override
            public String backend(ComicPanel panel) {
                // a backend that was deleted
                return panel != null && panel.backend != null && backends.containsKey(panel.backend) ? panel.backend : settings.panelBackend;
            }

            @Override
            public String name(boolean forSheets, String id) {
                ImageBridge.Backend backend = backends.get(forSheets ? settings.sheetBackend : id);
                return backend == null ? "" : backend.name();
            }

            @Override
            public int references(ComicPanel panel) {
                ImageBridge.Backend backend = backends.get(backend(panel));
                return backend == null ? 0 : backend.references();
            }

            @Override
            public boolean steps(ComicPanel panel) {
                ImageBridge.Backend backend = backends.get(backend(panel));
                return backend != null && backend.steps();
            }

            @Override
            public void draw(boolean forSheets, String id, Supplier<ComicRunner.Picture> next, BiConsumer<byte[], String> done) throws Exception {
                ImageBridge.Backend backend = backends.get(forSheets ? settings.sheetBackend : id);
                if (backend == null) {
                    // nothing to draw is no reason to complain
                    if (next.get() == null) {
                        return;
                    }
                    throw new IllegalStateException(T.localized(CHOOSE_THE_IMAGE_BACKENDS));
                }
                // the LoRA of the settings is one for the model of the settings
                boolean isOther = !forSheets && !backend.id().equals(settings.panelBackend);
                String lora = isOther ? null : Objects.requireNonNullElse(forSheets ? settings.sheetLora : settings.panelLora, "");
                images.draw(backend.id(), lora, forSheets ? settings.sheetLoraStrength : settings.panelLoraStrength, next, done, waiting -> {
                    if (!waiting.isEmpty()) {
                        progress.doing(waiting);
                    }
                }, stop);
            }
        };
        return new ComicRunner(store(book), models, drawing, settings, mangas.templates(book), progress, stop);
    }

    /** Asks the model for the characters of the scripts that are not in the list yet and adds them; blocks. */
    public int addCharacters(Manuscript book, Manga manga, BooleanSupplier stop) throws Exception {
        String script = manga.getSections().stream().map(MangaSection::getScript).filter(StringUtils::isNotBlank).collect(Collectors.joining("\n\n"));
        if (script.isEmpty()) {
            throw new IllegalStateException(T.localized(WRITE_A_SCRIPT_FIRST));
        }
        ComicStore store = store(book);
        ComicSettings settings = settings(store.load());
        AI ai = planAi(settings, book);
        Protocol protocol = planProtocol(settings, book);
        InferenceService service = inferenceServices.forAIOrThrow(ai);
        int limit = TokenLimits.promptTokens(ai, protocol);
        String template = StringUtils.defaultIfBlank(settings.castPrompt, ComicPrompts.CAST);
        PromptTemplates templates = mangas.templates(book);
        String bare = ComicPrompts.cast(templates, template, store.load(), script, "");
        long room = limit <= 0 ? Long.MAX_VALUE : Math.max(0, limit - service.countTokensApprox(bare));
        String prompt = ComicPrompts.cast(templates, template, store.load(), script, mangas.lore(book, ai, script, room));
        ComicAnswers.Cast cast = ask(ai, protocol, "comic-cast", prompt, List.of(), ComicAnswers.Cast.class, stop, _ -> {
        });
        int[] added = new int[1];
        store.update(data -> {
            added[0] = 0;
            for (ComicAnswers.Person person : cast.characters() == null ? List.<ComicAnswers.Person>of() : cast.characters()) {
                added[0] += add(data, person);
            }
        });
        return added[0];
    }

    /** Adds the character, or the outfits that a character of the list does not have. */
    static int add(ComicData data, ComicAnswers.Person person) {
        if (person == null || StringUtils.isBlank(person.name())) {
            return 0;
        }
        int added = 0;
        ComicCharacter character = data.character(person.name());
        boolean isNew = character == null;
        if (isNew) {
            character = new ComicCharacter();
            character.name = person.name().strip();
            character.look = StringUtils.defaultString(person.look()).strip();
            data.characters.add(character);
            added++;
        }
        boolean first = isNew;
        for (ComicAnswers.Outfit found : person.outfits() == null ? List.<ComicAnswers.Outfit>of() : person.outfits()) {
            if (found == null || StringUtils.isBlank(found.clothes())) {
                continue;
            }
            if (first) {
                // the first is the usual one, whatever the model calls it
                character.usual().clothes = found.clothes().strip();
                character.usual().name = ComicOutfit.USUAL.equalsIgnoreCase(StringUtils.strip(found.name())) ? "" : StringUtils.defaultString(found.name()).strip();
                first = false;
            } else if (StringUtils.isNotBlank(found.name()) && character.outfits.stream().noneMatch(outfit -> outfit.modelName().equalsIgnoreCase(found.name().strip()))) {
                ComicOutfit outfit = new ComicOutfit();
                outfit.name = found.name().strip();
                outfit.clothes = found.clothes().strip();
                character.outfits.add(outfit);
                added++;
            }
        }
        return added;
    }

    /** Removes the pages of a manga that is deleted; the characters stay with the book. */
    public void forget(Manuscript book, String manga) throws Exception {
        if (manga != null && !store(book).load().pagesOf(manga).isEmpty()) {
            store(book).update(data -> data.pages.removeIf(page -> manga.equals(page.manga)));
        }
    }

    /** An answer that is not in the form that was asked for: worth another try. */
    private static class FormException extends IllegalStateException {
        FormException(String message) {
            super(message);
        }
    }

    private <T> T ask(AI ai, Protocol protocol, String scope, String prompt, List<byte[]> pictures, Class<T> answer, BooleanSupplier stop, Consumer<LogDetails.Answer> said) throws Exception {
        try {
            return askOnce(ai, protocol, scope, prompt, pictures, answer, stop, said);
        } catch (FormException e) {
            return askOnce(ai, protocol, scope, prompt, pictures, answer, stop, said);
        }
    }

    /** One request, on the thread of the caller: nothing of it holds the model or its GPU when this returns. */
    private <T> T askOnce(AI ai, Protocol protocol, String scope, String prompt, List<byte[]> pictures, Class<T> answer, BooleanSupplier stop, Consumer<LogDetails.Answer> said) throws Exception {
        InferenceService service = inferenceServices.forAIOrThrow(ai);
        LLMChatMessage message = LLMChatMessage.of(LLMRole.USER, prompt);
        message.setImagesFirst(true);
        for (byte[] picture : pictures) {
            message.addAttachment(LLMAttachment.of("image/" + ComicStore.extension(picture).replace("jpg", "jpeg"), picture));
        }
        JsonNode schema = StructuredOutputs.schemaOf(answer);
        CompletableFuture<LogDetails.Answer> result = new CompletableFuture<>();
        InferenceService.InferenceAsyncCallback callback = new InferenceService.InferenceAsyncCallback() {
            private final StringBuilder text = new StringBuilder();
            private final StringBuilder reasoning = new StringBuilder();

            @Override
            public void onChunk(InferenceService.InferenceAsyncController controller, InferenceService.ChunkType chunkType, String chunk) {
                (chunkType == InferenceService.ChunkType.REASONING ? reasoning : text).append(chunk);
                controller.continueInference();
            }

            @Override
            public void onCompletion() {
                LogDetails.Answer whole = new LogDetails.Answer();
                whole.reasoning = reasoning.toString().strip();
                whole.text = text.toString();
                result.complete(whole);
            }

            @Override
            public void onCancel() {
                result.completeExceptionally(new CancellationException());
            }

            @Override
            public void onError(Throwable exception) {
                result.completeExceptionally(exception);
            }

            @Override
            public boolean isDead() {
                return stop.getAsBoolean();
            }
        };
        CancellationToken token;
        try (InferenceSession _ = InferenceSession.open(MangaService.SESSION_KIND, scope)) {
            token = service.stream(List.of(message), protocol, schema, null, callback);
        }
        while (true) {
            try {
                LogDetails.Answer whole = result.get(300, TimeUnit.MILLISECONDS);
                String text = whole.text;
                SchemaCheck check = StructuredOutputs.validate(schema, text);
                if (!check.valid()) {
                    whole.error = T.localized(THE_ANSWER_HAS_ANOTHER_FORM);
                }
                said.accept(whole);
                if (!check.valid()) {
                    // the errors quote the answer: story text is not for the log of a release
                    MangaGeneratorLog.get().debug("The answer does not have the form it was asked for: {}", check.errors());
                    throw new FormException(T.localized(THE_ANSWER_HAS_ANOTHER_FORM));
                }
                return StructuredOutputs.parse(text, answer);
            } catch (TimeoutException e) {
                if (stop.getAsBoolean()) {
                    token.cancel();
                    throw new CancellationException();
                }
            } catch (InterruptedException e) {
                token.cancel();
                Thread.currentThread().interrupt();
                throw e;
            } catch (ExecutionException e) {
                throw e.getCause() instanceof Exception cause ? cause : e;
            }
        }
    }
}
