package com.github.enerccio.marginalia.domain.service.impl;

import com.github.enerccio.llm.commons.bound.ThreadCopyRequestAttributes;
import com.github.enerccio.llm.commons.bound.ThreadCopyRequestAttributes.InRequestScope;
import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.domain.model.impl.Protocol;
import com.github.enerccio.llm.commons.domain.service.CancellationToken;
import com.github.enerccio.llm.commons.domain.service.InferenceService.TypedInferenceCallback;
import com.github.enerccio.llm.commons.domain.service.InferenceServices;
import com.github.enerccio.llm.commons.domain.service.InferenceSession;
import com.github.enerccio.llm.commons.domain.service.UsageContext;
import com.github.enerccio.llm.commons.domain.service.inference.LLMChatMessage;
import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.llm.commons.domain.service.structured.StructuredOutputException;
import com.github.enerccio.llm.commons.domain.traits.LLMField;
import com.github.enerccio.llm.commons.domain.traits.LLMSchema;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.CharacterNamesService;
import com.github.enerccio.marginalia.extensions.StoryCharactersRegistry;
import com.github.enerccio.marginalia.extensions.StoryCharactersRegistry.StoryCharacter;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.request.RequestAttributes;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

public class CharacterNamesServiceImpl implements CharacterNamesService {

    private static final String SESSION = "character-names";

    /** The most scenes and characters of text of one request: a small model loses track of a long list. */
    static final int SCENES_PER_REQUEST = 20;
    private static final int TEXT_PER_REQUEST = 20_000;

    private static final String SYSTEM_PROMPT = """
            You correct the names of characters in the scenes of a novel. The novel has a list of characters with their exact names. In the \
            scenes the same characters may be written in another way: only a first name or a last name, a nickname, a title, a misspelling, \
            other capital letters. Rewrite the fields "povCharacter" and "presentCharacters" of every scene so that each character of the \
            list is written with the exact name of the list.

            - Copy a name from the list letter for letter, the whole name, without its description.
            - Change a name only when it is clear which character of the list it means. When it could be more than one of them, use the \
            descriptions and the other names of the scene; when it is still not clear, leave it as it is.
            - Someone who is not in the list (a minor character, a group, "two guards") stays as written.
            - Add nobody and leave out nobody. When two names of one field turn out to be the same character, write it once.
            - Keep the order of the characters. An empty field stays empty.
            %s

            Answer only with the JSON object of the response format: "scenes" with every scene you were given, each with its number in \
            "scene" and both fields, also when nothing changes in it.""";

    private static final String KEEP_NOTES = """
            - Keep everything else of the field: the separators, line breaks, and notes such as "(wounded)".

            Example: with "Anya of the Silent Radiance" in the list, "Anya (wounded), two guards" becomes \
            "Anya of the Silent Radiance (wounded), two guards".""";

    private static final String NAMES_ONLY = """
            - Write only who it is, separated by commas. Drop everything else: notes in parentheses, what state someone is in, where they \
            are, what they do or wear, comments and headings. This is about the texts around the characters: a character is never dropped.

            Example: with "Anya of the Silent Radiance" in the list, "Anya (injured, on the bed), two guards at the door" becomes \
            "Anya of the Silent Radiance, two guards".""";

    static String systemPrompt(boolean namesOnly) {
        return SYSTEM_PROMPT.formatted(namesOnly ? NAMES_ONLY : KEEP_NOTES);
    }

    @LLMSchema(description = "The characters of the scenes with the exact names of the list")
    record MatchedScenes(@LLMField(description = "Every scene that was given, in the same order") List<MatchedScene> scenes) {
    }

    @LLMSchema(description = "The characters of one scene")
    record MatchedScene(
            @LLMField(description = "The number of the scene", minimum = 1) int scene,
            @LLMField(description = "The point of view character with the exact name of the list") String povCharacter,
            @LLMField(description = "The present characters with the exact names of the list") String presentCharacters) {
    }

    @Autowired
    private InferenceServices inferenceServices;

    @Autowired
    private StoryCharactersRegistry storyCharacters;

    @Override
    public boolean isAvailable() {
        return storyCharacters.isActive();
    }

    @Override
    public List<StoryCharacter> characters(Manuscript book) {
        return storyCharacters.characters(book);
    }

    @Override
    public List<Scene> unmatched(List<Scene> scenes, List<StoryCharacter> characters, boolean namesOnly) {
        Set<String> names = new HashSet<>();
        characters.forEach(character -> names.add(character.name()));
        return scenes.stream().filter(scene -> !matches(scene.pov(), names, namesOnly) || !matches(scene.present(), names, namesOnly)).toList();
    }

    /** Whether every name of the field is one of the names, a note in parentheses after it aside unless only names are wanted. */
    private static boolean matches(String field, Set<String> names, boolean namesOnly) {
        if (StringUtils.isBlank(field) || names.contains(field.strip())) {
            return true;
        }
        for (String part : field.split("[,;\\n、，；]")) {
            String name = part.strip();
            if (!name.isEmpty() && !names.contains(name)
                    && (namesOnly || !names.contains(name.replaceAll("\\s*\\([^)]*\\)$", "")))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public CancellationToken match(Manuscript book, List<Scene> scenes, AI ai, Protocol protocol, boolean namesOnly, String instructions,
                                   Callback callback) throws Exception {
        List<StoryCharacter> characters = characters(book);
        if (characters.isEmpty()) {
            throw new IllegalArgumentException("The book has no characters");
        }
        Run run = new Run(book, batches(unmatched(scenes, characters, namesOnly)), StoryCharactersRegistry.describe(characters), ai, protocol,
                namesOnly, instructions, callback);
        // a service may not tell a request that was stopped while it waited
        run.token.onCancel(() -> run.end(null));
        run.next(AnnotateServiceImpl.retriesOf(ai));
        return run.token;
    }

    static List<List<Scene>> batches(List<Scene> scenes) {
        List<List<Scene>> batches = new ArrayList<>();
        int text = 0;
        for (Scene scene : scenes) {
            int length = StringUtils.length(scene.pov()) + StringUtils.length(scene.present());
            if (batches.isEmpty() || batches.getLast().size() >= SCENES_PER_REQUEST || text + length > TEXT_PER_REQUEST) {
                batches.add(new ArrayList<>());
                text = 0;
            }
            batches.getLast().add(scene);
            text += length;
        }
        return batches;
    }

    static String userMessage(String characters, String instructions, List<Scene> scenes) {
        JsonArray array = new JsonArray();
        for (int i = 0; i < scenes.size(); i++) {
            JsonObject scene = new JsonObject();
            scene.addProperty("scene", i + 1);
            scene.addProperty("povCharacter", StringUtils.defaultString(scenes.get(i).pov()));
            scene.addProperty("presentCharacters", StringUtils.defaultString(scenes.get(i).present()));
            array.add(scene);
        }
        return "### Characters\n" + characters
                + (StringUtils.isBlank(instructions) ? "" : "\n\n### Notes of the author\n" + instructions.strip())
                + "\n\n### Scenes\n" + new GsonBuilder().disableHtmlEscaping().setPrettyPrinting().create().toJson(array);
    }

    /** What changes in the scenes; an answer about a scene that was not given, or that empties or fills a field, is not used. */
    static List<Change> changes(List<Scene> scenes, MatchedScenes answer) {
        Change[] changes = new Change[scenes.size()];
        for (MatchedScene matched : answer.scenes()) {
            if (matched.scene() < 1 || matched.scene() > scenes.size()) {
                continue;
            }
            Scene scene = scenes.get(matched.scene() - 1);
            String pov = changed(scene.pov(), matched.povCharacter());
            String present = changed(scene.present(), matched.presentCharacters());
            changes[matched.scene() - 1] = StringUtils.equals(pov, scene.pov()) && StringUtils.equals(present, scene.present()) ? null
                    : new Change(scene, pov, present);
        }
        List<Change> found = new ArrayList<>();
        for (Change change : changes) {
            if (change != null) {
                found.add(change);
            }
        }
        return found;
    }

    private static String changed(String before, String after) {
        return StringUtils.isBlank(before) || StringUtils.isBlank(after) || after.strip().equals(before.strip()) ? before : after.strip();
    }

    /** The requests of one matching, one after another. */
    private final class Run {

        private final Manuscript book;
        private final List<List<Scene>> batches;
        private final String characters;
        private final AI ai;
        private final Protocol protocol;
        private final boolean namesOnly;
        private final String instructions;
        private final Callback callback;
        private final int total;
        private final CancellationToken token = new CancellationToken();
        private final AtomicBoolean ended = new AtomicBoolean();
        /** The requests go on from the threads of the answers, which have no request of their own. */
        private final RequestAttributes attributes = ThreadCopyRequestAttributes.create();
        private final List<Change> found = new ArrayList<>();
        private int batch;
        private int done;

        private Run(Manuscript book, List<List<Scene>> batches, String characters, AI ai, Protocol protocol, boolean namesOnly,
                    String instructions, Callback callback) {
            this.book = book;
            this.batches = batches;
            this.characters = characters;
            this.ai = ai;
            this.protocol = protocol;
            this.namesOnly = namesOnly;
            this.instructions = instructions;
            this.callback = callback;
            this.total = batches.stream().mapToInt(List::size).sum();
        }

        /** Sends the batch it is at; the changes are complete when there is none left. */
        private void next(int retries) throws Exception {
            if (batch >= batches.size() || token.isCancelled()) {
                end(null);
                return;
            }
            List<Scene> scenes = batches.get(batch);
            List<LLMChatMessage> payload = List.of(LLMChatMessage.of(LLMRole.SYSTEM, systemPrompt(namesOnly)),
                    LLMChatMessage.of(LLMRole.USER, userMessage(characters, instructions, scenes)));
            TypedInferenceCallback<MatchedScenes> answered = new TypedInferenceCallback<>() {
                @Override
                public void onResult(MatchedScenes result, String text) {
                    if (ended.get()) {
                        return;
                    }
                    synchronized (found) {
                        found.addAll(changes(scenes, result));
                    }
                    batch++;
                    done += scenes.size();
                    callback.onProgress(done, total);
                    goOn(AnnotateServiceImpl.retriesOf(ai));
                }

                @Override
                public void onCancel() {
                    end(null);
                }

                @Override
                public void onError(Throwable error) {
                    if (error instanceof StructuredOutputException && retries > 0 && !token.isCancelled()) {
                        goOn(retries - 1);
                    } else {
                        end(token.isCancelled() ? null : error);
                    }
                }

                @Override
                public boolean isDead() {
                    return token.isCancelled();
                }
            };
            try (InferenceSession _ = InferenceSession.open(SESSION); UsageContext _ = UsageContext.open(book)) {
                token.onCancel(inferenceServices.forAIOrThrow(ai).infer(payload, protocol, MatchedScenes.class, answered)::cancel);
            }
        }

        private void goOn(int retries) {
            try (InRequestScope _ = new InRequestScope(attributes)) {
                next(retries);
            } catch (Exception e) {
                end(e);
            }
        }

        private void end(Throwable error) {
            if (ended.compareAndSet(false, true)) {
                List<Change> changes;
                synchronized (found) {
                    changes = List.copyOf(found);
                }
                callback.onFinished(changes, error);
            }
        }
    }
}
