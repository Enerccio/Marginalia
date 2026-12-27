package com.github.enerccio.marginalia.extensions.audiobook.service;

import com.github.enerccio.marginalia.extensions.audiobook.audio.BreathTrim;
import com.github.enerccio.marginalia.extensions.audiobook.audio.Ffmpeg;
import com.github.enerccio.marginalia.extensions.audiobook.audio.WavJoiner;
import com.github.enerccio.marginalia.extensions.audiobook.model.BackendConfig;
import com.github.enerccio.marginalia.extensions.audiobook.model.HiggsPrecision;
import com.google.gson.JsonObject;

/**
 * Higgs Audio v3 in ComfyUI ({@link ComfySpeechBackend}). The delivery and the sounds are tokens in the text ({@code HiggsText}). Higgs breathes on after
 * the last word, cut off by the end of the clip: with ffmpeg that is trimmed ({@link BreathTrim}).
 */
public class HiggsComfyBackend extends ComfySpeechBackend {

    static final String ENGINE_NODE = "HiggsAudioV3EngineNode";
    static final String MODEL = "higgs-audio-v3-tts-4b";

    public HiggsComfyBackend(BackendConfig config, String apiKey) {
        this(config, apiKey, POLL_MILLIS, Ffmpeg.available());
    }

    HiggsComfyBackend(BackendConfig config, String apiKey, long pollMillis) {
        this(config, apiKey, pollMillis, Ffmpeg.available());
    }

    HiggsComfyBackend(BackendConfig config, String apiKey, long pollMillis, boolean ffmpeg) {
        super(config, apiKey, pollMillis, ffmpeg);
    }

    @Override
    String engineNode() {
        return ENGINE_NODE;
    }

    @Override
    String engineName() {
        return "Higgs";
    }

    @Override
    String engineTitle() {
        return "Higgs Audio v3";
    }

    @Override
    String modelInput() {
        return "model";
    }

    @Override
    String modelName() {
        return MODEL;
    }

    @Override
    JsonObject workflow(SpeechRequest request, String model, boolean flac) {
        return workflow(request, model, flac, config.getPrecision());
    }

    @Override
    byte[] trim(WavJoiner.Format format, byte[] data) {
        return BreathTrim.trim(format, data);
    }

    /**
     * @param flac      the audio comes as flac (to be trimmed and converted here) instead of mp3
     * @param precision the {@code dtype} of the engine: bf16 gave gibberish on an AMD R9700 with ROCm, fp32 the right words
     */
    static JsonObject workflow(SpeechRequest request, String model, boolean flac, HiggsPrecision precision) {
        JsonObject engine = new JsonObject();
        engine.addProperty("model", model);
        engine.addProperty("device", "auto");
        engine.addProperty("dtype", (precision == null ? HiggsPrecision.FP32 : precision).wire());
        engine.addProperty("attention", "auto");
        engine.addProperty("temperature", request.temperature());
        engine.addProperty("top_p", 0.95);
        engine.addProperty("top_k", 50);
        engine.addProperty("max_new_tokens", 2048);
        return workflow(ENGINE_NODE, engine, request, true, flac);
    }

    /** The workflow of a request as the studio shows it (the model as the backend would name it without asking the server). */
    public static String workflowOf(SpeechRequest request) {
        return workflow(request, MODEL, Ffmpeg.available(), HiggsPrecision.FP32).toString();
    }
}
