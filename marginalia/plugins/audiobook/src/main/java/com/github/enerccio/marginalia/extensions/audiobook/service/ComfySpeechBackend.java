package com.github.enerccio.marginalia.extensions.audiobook.service;

import com.github.enerccio.marginalia.extensions.audiobook.AudiobookLog;
import com.github.enerccio.marginalia.extensions.audiobook.audio.AudioKind;
import com.github.enerccio.marginalia.extensions.audiobook.audio.Ffmpeg;
import com.github.enerccio.marginalia.extensions.audiobook.audio.WavJoiner;
import com.github.enerccio.marginalia.extensions.audiobook.model.BackendConfig;
import com.github.enerccio.marginalia.extensions.httphooks.Multipart;
import com.github.enerccio.marginalia.extensions.httphooks.BackendException;
import com.github.enerccio.marginalia.extensions.httphooks.Http;
import com.github.enerccio.marginalia.extensions.httphooks.UrlGuard;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;

/**
 * A speech engine of the TTS Audio Suite (diodiogod/TTS-Audio-Suite) in ComfyUI: a built-in workflow is posted to {@code /prompt},
 * {@code /history/<id>} is polled and the audio is fetched from {@code /view}, as the Image Generator does with images. Reference clips go to the input
 * folder of ComfyUI ({@code /upload/image} takes any file) under the same names made from their bytes as on a Chatterbox server; the voices of the suite
 * and the clips are read from {@code /object_info}. What differs by engine (its node and settings, the text, the trimming) is in the subclasses.
 * <p>
 * <b>After every generation {@code POST /free {"free_memory": true}}</b>: on the author's AMD R9700 (ROCm 7.2) a second generation of Higgs on the engine
 * the suite keeps loaded crashed the GPU (HSA_STATUS_ERROR_EXCEPTION, ComfyUI dies) within three pieces; with the cache emptied between pieces 17 of 17
 * were fine and the weights stay loaded. See TODO.md.
 * <p>
 * <b>Another engine on the same ComfyUI</b> unloads the models first ({@link #prepare}): two engines do not fit on one card together.
 * <p>
 * With ffmpeg the audio comes as flac and is trimmed here, then stored as wav or mp3; without it the mp3 of ComfyUI is stored as it is.
 */
abstract class ComfySpeechBackend implements SpeechBackend {

    /** The core node that puts the info of the generation into the history. */
    static final String PREVIEW_NODE = "PreviewAny";
    static final String INFO_NODE_ID = "info";
    /** How the suite starts the info of a generation that failed ("❌ TTS Text generation failed: ..."). */
    static final String FAILURE_MARK = "❌";
    static final String FAILURE_PREFIX = "TTS Text generation failed:";
    static final long POLL_MILLIS = 1000;
    private static final int SHORT_SECONDS = 30;
    private static final int MAX_AUDIO_BYTES = 64 * 1024 * 1024;
    private static final int MAX_CLIP_BYTES = 20 * 1024 * 1024;
    private static final String OUTPUT_PREFIX = "marginalia/audiobook";

    /** The pause between the generations of a piece that is made in several. */
    static final double PAUSE_BETWEEN_GENERATIONS = 0.2;
    /** The engine that was used last on a ComfyUI, by its address: another one unloads it. */
    private static final Map<String, String> LAST_ENGINE = new ConcurrentHashMap<>();

    protected final BackendConfig config;
    private final String apiKey;
    private final long pollMillis;
    /** Whether ffmpeg is there to trim the pieces (and to make wav). */
    private final boolean ffmpeg;
    /** The name of the model as the engine node lists it, read once. */
    private String model;

    ComfySpeechBackend(BackendConfig config, String apiKey, long pollMillis, boolean ffmpeg) {
        this.config = config;
        this.apiKey = apiKey;
        this.pollMillis = pollMillis;
        this.ffmpeg = ffmpeg;
    }

    /** The class of the node of the engine; its presence says that the suite is installed. */
    abstract String engineNode();

    /** The name of the engine for people. */
    abstract String engineName();

    /** The name with the version, for the test of the connection. */
    String engineTitle() {
        return engineName();
    }

    /** The input of the engine node that names the model. */
    abstract String modelInput();

    /** The model the suite downloads; {@code local:} and this name once the files are in the models folder. */
    abstract String modelName();

    /** The workflow of one generation. */
    abstract JsonObject workflow(SpeechRequest request, String model, boolean flac);

    /** The samples of a generation without what the engine makes around the words. */
    abstract byte[] trim(WavJoiner.Format format, byte[] data);

    /** The generations a piece is made in (one by default); their audio is joined. */
    List<SpeechRequest> generations(SpeechRequest request) {
        return List.of(request);
    }

    /** What the settings' test says about the server: it is there and has the node of the engine. */
    static ServerCheck.Result check(ComfySpeechBackend backend) throws BackendException {
        backend.connect();
        return new ServerCheck.Result(true, backend.engineTitle() + " (" + backend.model + ")");
    }

    /** Checks the server and, when another engine was used on it before, has the models of that one unloaded. */
    @Override
    public void prepare() throws BackendException {
        connect();
        String before = LAST_ENGINE.put(config.getBaseUrl().strip(), engineName());
        if (before != null && !before.equals(engineName())) {
            AudiobookLog.get().info("{} follows {} on the same ComfyUI: the loaded models are unloaded first", engineName(), before);
            free(true);
        }
    }

    private void connect() throws BackendException {
        if (config.getBaseUrl().isBlank()) {
            throw new BackendException("The address of ComfyUI is empty");
        }
        Http.requireOk(Http.send(builder("/system_stats", SHORT_SECONDS).GET().build()), "Connecting to ComfyUI");
        model = model();
    }

    /** The model the engine node offers: the local copy when the files are there, else the one it downloads. */
    private String model() throws BackendException {
        JsonObject info = objectInfo(engineNode());
        if (info == null) {
            throw new BackendException("ComfyUI has no " + engineNode() + ": install the TTS Audio Suite (diodiogod/TTS-Audio-Suite) into its custom_nodes "
                    + "and restart it");
        }
        List<String> options = options(info, modelInput());
        if (options.contains("local:" + modelName())) {
            return "local:" + modelName();
        }
        return options.contains(modelName()) || options.isEmpty() ? modelName() : options.getFirst();
    }

    @Override
    public byte[] synthesize(SpeechRequest request, Cancel cancel) throws BackendException {
        return com.github.enerccio.marginalia.extensions.httphooks.JobCalls.track(
                com.github.enerccio.llm.commons.domain.service.job.JobCallType.AUDIO, "audiobook", config.getBaseUrl(),
                config.getModel(), () -> speak(request, cancel));
    }

    private byte[] speak(SpeechRequest request, Cancel cancel) throws BackendException {
        if (request.text() == null || request.text().isBlank()) {
            throw new BackendException("There is nothing to say");
        }
        if (request.voice() == null || request.voice().isBlank()) {
            throw new BackendException("The piece has no voice");
        }
        if (cancel != null && cancel.isCancelled()) {
            throw new BackendException("Cancelled");
        }
        if (model == null) {
            model = model();
        }
        boolean wav = "wav".equals(request.format());
        if (wav && !ffmpeg) {
            throw new BackendException("ComfyUI writes no wav: the audio is stored as wav here, which needs ffmpeg on the server of Marginalia to convert it");
        }
        List<byte[]> made = new ArrayList<>();
        for (SpeechRequest generation : generations(request)) {
            if (cancel != null && cancel.isCancelled()) {
                throw new BackendException("Cancelled");
            }
            try {
                byte[] audio = run(workflow(generation, model, ffmpeg), cancel);
                made.add(ffmpeg ? trimmed(audio) : audio);
            } finally {
                free(false);
            }
        }
        byte[] piece = made.size() == 1 ? made.getFirst()
                : AudioKind.join(made, Collections.nCopies(made.size(), PAUSE_BETWEEN_GENERATIONS));
        return ffmpeg && !wav ? Ffmpeg.toMp3(piece) : piece;
    }

    /** The flac of a generation as wav, without what the engine makes around the words. */
    private byte[] trimmed(byte[] flac) throws BackendException {
        byte[] decoded = Ffmpeg.flacToWav(flac);
        WavJoiner.Format format = WavJoiner.formatOf(decoded);
        return WavJoiner.of(format, trim(format, WavJoiner.data(decoded)));
    }

    private byte[] run(JsonObject workflow, Cancel cancel) throws BackendException {
        JsonObject body = new JsonObject();
        body.add("prompt", workflow);
        body.addProperty("client_id", UUID.randomUUID().toString());
        HttpResponse<byte[]> queued = Http.send(builder("/prompt", SHORT_SECONDS)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body.toString())).build());
        if (queued.statusCode() == 400) {
            // ComfyUI says why it refuses a workflow (a missing node, a value it does not take)
            throw new BackendException("ComfyUI refused the workflow: " + Http.excerpt(queued));
        }
        Http.requireOk(queued, "Queueing the speech");
        JsonElement id = parse(queued).getAsJsonObject().get("prompt_id");
        if (id == null || !id.isJsonPrimitive()) {
            throw new BackendException("ComfyUI did not return a prompt id: " + Http.excerpt(queued));
        }
        String promptId = id.getAsString();
        long deadline = System.nanoTime() + config.getTimeoutSeconds() * 1_000_000_000L;
        while (true) {
            if (cancel != null && cancel.isCancelled()) {
                interrupt();
                throw new BackendException("Cancelled");
            }
            if (System.nanoTime() > deadline) {
                interrupt();
                throw new BackendException("ComfyUI did not finish the piece in " + config.getTimeoutSeconds() + " s");
            }
            HttpResponse<byte[]> history = Http.send(builder("/history/" + promptId, SHORT_SECONDS).GET().build());
            Http.requireOk(history, "Reading the history");
            JsonObject all = parse(history).getAsJsonObject();
            if (all.has(promptId) && all.get(promptId).isJsonObject()) {
                JsonObject entry = all.getAsJsonObject(promptId);
                String failed = failureOf(entry);
                if (failed != null) {
                    // the suite catches its own errors (CUDA out of memory, ...) and returns a second of silence as if all went well
                    throw new BackendException(engineName() + " failed on the server: " + failed);
                }
                JsonObject audio = firstAudio(entry);
                // the audio only together with the info of the generation (or at the end), which says whether the audio is the suite's silence of an error
                if (audio != null && (infoOf(entry) != null || isFinished(entry))) {
                    return fetch(audio);
                }
                if (isFinished(entry)) {
                    throw new BackendException("ComfyUI finished without audio" + errorOf(entry));
                }
            }
            try {
                Thread.sleep(pollMillis);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new BackendException("Interrupted", e);
            }
        }
    }

    /**
     * The workflow of one generation in the API format of ComfyUI: the engine, the TTS text node of the suite with the voice (a clip of the input folder
     * through {@code LoadAudio} and the suite's {@code CharacterVoicesNode}, or one of the suite's voices by name) and a node that saves the audio (mp3 at
     * a constant 128 kbps, which {@code Mp3Joiner} joins; flac when it is trimmed and converted here).
     *
     * @param engine   the inputs of the engine node
     * @param chunking whether the suite splits a long text
     */
    static JsonObject workflow(String engineNode, JsonObject engine, SpeechRequest request, boolean chunking, boolean flac) {
        boolean clip = request.voiceMode() == SpeechRequest.VoiceMode.CLONE;
        JsonObject text = new JsonObject();
        text.add("TTS_engine", link("engine"));
        text.addProperty("text", safeText(request.text()));
        text.addProperty("narrator_voice", clip ? "none" : request.voice());
        text.addProperty("seed", request.seed() != 0 ? request.seed() : ThreadLocalRandom.current().nextInt(1, Integer.MAX_VALUE));
        text.addProperty("enable_chunking", chunking);
        text.addProperty("max_chars_per_chunk", 400);
        text.addProperty("chunk_combination_method", "auto");
        text.addProperty("silence_between_chunks_ms", 100);
        // the audio is cached here, by the key of the entry
        text.addProperty("enable_audio_cache", false);
        text.addProperty("batch_size", 0);

        JsonObject save = new JsonObject();
        save.add("audio", link("text"));
        save.addProperty("filename_prefix", OUTPUT_PREFIX);

        JsonObject workflow = new JsonObject();
        workflow.add("engine", node(engineNode, engine));
        if (clip) {
            JsonObject load = new JsonObject();
            load.addProperty("audio", request.voice());
            JsonObject voice = new JsonObject();
            voice.addProperty("voice_name", "none");
            // the words spoken in the clip, when the backend sends them (the request has them only then)
            voice.addProperty("reference_text", request.referenceText() == null ? "" : request.referenceText().strip());
            voice.addProperty("trim_start", 0.0);
            voice.addProperty("trim_end", 0.0);
            voice.addProperty("customized", false);
            voice.add("opt_audio_input", link("clip"));
            workflow.add("clip", node("LoadAudio", load));
            workflow.add("voice", node("CharacterVoicesNode", voice));
            text.add("opt_narrator", link("voice"));
        }
        workflow.add("text", node("UnifiedTTSTextNode", text));
        // the second output of the TTS node (generation_info) into the history: the error of a generation that failed
        JsonObject info = new JsonObject();
        JsonArray infoLink = new JsonArray();
        infoLink.add("text");
        infoLink.add(1);
        info.add("source", infoLink);
        workflow.add(INFO_NODE_ID, node(PREVIEW_NODE, info));
        if (flac) {
            workflow.add("save", node("SaveAudio", save));
        } else {
            save.addProperty("quality", "128k");
            workflow.add("save", node("SaveAudioMP3", save));
        }
        return workflow;
    }

    /**
     * The text with the brackets of the book turned into parentheses: the suite reads {@code [Name]} as a switch to another character and {@code [pause:1]}
     * as a pause, so a bracket of the story must not reach it as one. The sound tags of the labelling are gone by now.
     */
    static String safeText(String text) {
        return text.replace('[', '(').replace(']', ')');
    }

    private static JsonObject node(String type, JsonObject inputs) {
        JsonObject node = new JsonObject();
        node.addProperty("class_type", type);
        node.add("inputs", inputs);
        return node;
    }

    private static JsonArray link(String node) {
        JsonArray link = new JsonArray();
        link.add(node);
        link.add(0);
        return link;
    }

    /**
     * Empties the memory of ComfyUI after a generation; the weights stay loaded, unless {@code unload}. A failure is only logged: the next piece may still
     * work.
     */
    private void free(boolean unload) {
        try {
            HttpResponse<byte[]> response = Http.send(builder("/free", SHORT_SECONDS)
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(unload ? "{\"unload_models\": true, \"free_memory\": true}" : "{\"free_memory\": true}"))
                    .build());
            Http.requireOk(response, "Freeing the memory of ComfyUI");
        } catch (BackendException e) {
            AudiobookLog.get().warn("Could not free the memory of ComfyUI: {}", e.getMessage());
        }
    }

    private void interrupt() {
        try {
            Http.send(builder("/interrupt", SHORT_SECONDS).POST(HttpRequest.BodyPublishers.noBody()).build());
        } catch (BackendException e) {
            AudiobookLog.get().warn("Could not interrupt ComfyUI: {}", e.getMessage());
        }
    }

    /** The audio the outputs name first, a saved one before a temporary one. */
    static JsonObject firstAudio(JsonObject entry) {
        if (!entry.has("outputs") || !entry.get("outputs").isJsonObject()) {
            return null;
        }
        JsonObject temp = null;
        for (var output : entry.getAsJsonObject("outputs").entrySet()) {
            if (!output.getValue().isJsonObject() || !output.getValue().getAsJsonObject().has("audio")
                    || !output.getValue().getAsJsonObject().get("audio").isJsonArray()) {
                continue;
            }
            for (JsonElement element : output.getValue().getAsJsonObject().getAsJsonArray("audio")) {
                if (!element.isJsonObject() || !element.getAsJsonObject().has("filename")) {
                    continue;
                }
                JsonObject audio = element.getAsJsonObject();
                if (!audio.has("type") || "output".equals(audio.get("type").getAsString())) {
                    return audio;
                }
                if (temp == null) {
                    temp = audio;
                }
            }
        }
        return temp;
    }

    /** The text of the info node in the outputs, null when it is not there (yet). */
    static String infoOf(JsonObject entry) {
        if (!entry.has("outputs") || !entry.get("outputs").isJsonObject()) {
            return null;
        }
        JsonElement output = entry.getAsJsonObject("outputs").get(INFO_NODE_ID);
        if (output == null || !output.isJsonObject() || !output.getAsJsonObject().has("text") || !output.getAsJsonObject().get("text").isJsonArray()) {
            return null;
        }
        StringBuilder all = new StringBuilder();
        for (JsonElement text : output.getAsJsonObject().getAsJsonArray("text")) {
            if (text.isJsonPrimitive()) {
                all.append(all.isEmpty() ? "" : " ").append(text.getAsString());
            }
        }
        return all.toString();
    }

    /** Why the suite failed the generation (it then returns silence and the run succeeds), null when it did not. */
    static String failureOf(JsonObject entry) {
        String info = infoOf(entry);
        if (info == null || !info.strip().startsWith(FAILURE_MARK)) {
            return null;
        }
        String reason = info.strip().substring(FAILURE_MARK.length()).strip();
        if (reason.startsWith(FAILURE_PREFIX)) {
            reason = reason.substring(FAILURE_PREFIX.length()).strip();
        }
        return reason.isEmpty() ? info.strip() : reason;
    }

    static boolean isFinished(JsonObject entry) {
        if (!entry.has("status") || !entry.get("status").isJsonObject()) {
            return false;
        }
        JsonObject status = entry.getAsJsonObject("status");
        return status.has("completed") && status.get("completed").getAsBoolean()
                || status.has("status_str") && "error".equals(status.get("status_str").getAsString());
    }

    static String errorOf(JsonObject entry) {
        try {
            for (JsonElement message : entry.getAsJsonObject("status").getAsJsonArray("messages")) {
                JsonArray pair = message.getAsJsonArray();
                if ("execution_error".equals(pair.get(0).getAsString())) {
                    JsonObject data = pair.get(1).getAsJsonObject();
                    return ": " + data.get("exception_message").getAsString().strip();
                }
            }
        } catch (RuntimeException ignored) {
            // no readable error, the generic message stays
        }
        return "";
    }

    private byte[] fetch(JsonObject audio) throws BackendException {
        String query = "filename=" + enc(audio.get("filename").getAsString())
                + "&subfolder=" + enc(audio.has("subfolder") ? audio.get("subfolder").getAsString() : "")
                + "&type=" + enc(audio.has("type") ? audio.get("type").getAsString() : "output");
        HttpResponse<byte[]> response = Http.send(builder("/view?" + query, SHORT_SECONDS).GET().build(), MAX_AUDIO_BYTES);
        Http.requireOk(response, "Fetching the audio");
        if (response.body().length == 0) {
            throw new BackendException("ComfyUI returned an empty audio file");
        }
        return response.body();
    }

    @Override
    public List<String> referenceFiles() throws BackendException {
        JsonObject info = objectInfo("LoadAudio");
        return info == null ? List.of() : options(info, "audio");
    }

    @Override
    public List<String> predefinedVoices() throws BackendException {
        JsonObject info = objectInfo("CharacterVoicesNode");
        List<String> voices = new ArrayList<>(info == null ? List.of() : options(info, "voice_name"));
        voices.remove("none");
        return voices;
    }

    @Override
    public String ensureReference(byte[] audio, String extension) throws BackendException {
        String ext = extension == null ? "" : extension.toLowerCase(Locale.ROOT).replace(".", "");
        if (!ext.equals("wav") && !ext.equals("mp3")) {
            throw new BackendException("A reference clip must be wav or mp3");
        }
        if (audio == null || audio.length == 0 || audio.length > MAX_CLIP_BYTES) {
            throw new BackendException("A reference clip must be between 1 byte and " + MAX_CLIP_BYTES / (1024 * 1024) + " MB");
        }
        String name = ChatterboxBackend.referenceName(audio, ext);
        if (referenceFiles().contains(name)) {
            return name;
        }
        // the upload of images takes any file into the input folder
        Multipart form = new Multipart().file("image", name, ext.equals("wav") ? "audio/wav" : "audio/mpeg", audio)
                .field("type", "input").field("overwrite", "true");
        HttpResponse<byte[]> response = Http.send(builder("/upload/image", config.getTimeoutSeconds())
                .header("Content-Type", form.contentType())
                .POST(HttpRequest.BodyPublishers.ofByteArray(form.body())).build());
        Http.requireOk(response, "Uploading the reference clip");
        JsonElement answer = parse(response);
        String kept = answer.isJsonObject() && answer.getAsJsonObject().has("name") ? answer.getAsJsonObject().get("name").getAsString() : null;
        if (!name.equals(kept)) {
            throw new BackendException("ComfyUI did not keep the reference clip under its name: " + Http.excerpt(response));
        }
        return name;
    }

    /** The description of a node, null when ComfyUI does not know it (it answers {@code {}}). */
    private JsonObject objectInfo(String node) throws BackendException {
        HttpResponse<byte[]> response = Http.send(builder("/object_info/" + node, SHORT_SECONDS).GET().build(), MAX_AUDIO_BYTES);
        Http.requireOk(response, "Reading the nodes of ComfyUI");
        JsonElement all = parse(response);
        return all.isJsonObject() && all.getAsJsonObject().has(node) && all.getAsJsonObject().get(node).isJsonObject()
                ? all.getAsJsonObject().getAsJsonObject(node) : null;
    }

    /**
     * The choices of an input of a node: {@code [[...], {...}]} in the older format of {@code /object_info}, {@code ["COMBO", {"options": [...]}]} in the
     * newer one.
     */
    static List<String> options(JsonObject info, String input) {
        List<String> values = new ArrayList<>();
        JsonElement spec = null;
        for (String section : List.of("required", "optional")) {
            JsonObject inputs = info.has("input") && info.get("input").isJsonObject() ? info.getAsJsonObject("input") : null;
            if (inputs != null && inputs.has(section) && inputs.get(section).isJsonObject() && inputs.getAsJsonObject(section).has(input)) {
                spec = inputs.getAsJsonObject(section).get(input);
                break;
            }
        }
        if (spec == null || !spec.isJsonArray() || spec.getAsJsonArray().isEmpty()) {
            return values;
        }
        JsonArray array = spec.getAsJsonArray();
        JsonElement choices = array.get(0).isJsonArray() ? array.get(0)
                : array.size() > 1 && array.get(1).isJsonObject() ? array.get(1).getAsJsonObject().get("options") : null;
        if (choices != null && choices.isJsonArray()) {
            for (JsonElement choice : choices.getAsJsonArray()) {
                if (choice.isJsonPrimitive()) {
                    values.add(choice.getAsString());
                }
            }
        }
        return values;
    }

    private HttpRequest.Builder builder(String path, int timeoutSeconds) throws BackendException {
        URI uri = UrlGuard.check(config.getBaseUrl().strip().replaceAll("/+$", "") + path, config.isLocal());
        HttpRequest.Builder builder = Http.request(uri, timeoutSeconds);
        if (apiKey != null && !apiKey.isBlank()) {
            builder.header("Authorization", "Bearer " + apiKey);
        }
        return builder;
    }

    private static JsonElement parse(HttpResponse<byte[]> response) throws BackendException {
        try {
            return JsonParser.parseString(new String(response.body(), StandardCharsets.UTF_8));
        } catch (RuntimeException e) {
            throw new BackendException("ComfyUI answered with something that is not JSON: " + Http.excerpt(response), e);
        }
    }

    private static String enc(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8);
    }
}
