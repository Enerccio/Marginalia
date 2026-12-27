package com.github.enerccio.marginalia.extensions.audiobook.service;

import com.github.enerccio.marginalia.extensions.audiobook.audio.Ffmpeg;
import com.github.enerccio.marginalia.extensions.audiobook.audio.EdgeTrim;
import com.github.enerccio.marginalia.extensions.audiobook.audio.WavJoiner;
import com.github.enerccio.marginalia.extensions.audiobook.label.DramaBoxText;
import com.github.enerccio.marginalia.extensions.audiobook.model.BackendConfig;
import com.google.gson.JsonObject;

import java.util.List;

/**
 * DramaBox (Resemble AI, on LTX-2) in ComfyUI ({@link ComfySpeechBackend}): English only, the delivery is a sentence before the quoted speech
 * ({@link DramaBoxText}). The settings are the defaults of the node, with the prompt sent as it is. A long speech is made in several generations of the
 * same direction: the model was trained on clips of up to about 20 s, and the splitting of the suite does not look inside quotation marks. Each
 * generation begins with silence, hiss and breaths and ends in hiss, which are cut ({@link EdgeTrim}).
 */
public class DramaBoxComfyBackend extends ComfySpeechBackend {

    static final String ENGINE_NODE = "DramaBoxEngineNode";
    static final String MODEL = "DramaBox";

    public DramaBoxComfyBackend(BackendConfig config, String apiKey) {
        this(config, apiKey, POLL_MILLIS, Ffmpeg.available());
    }

    DramaBoxComfyBackend(BackendConfig config, String apiKey, long pollMillis, boolean ffmpeg) {
        super(config, apiKey, pollMillis, ffmpeg);
    }

    @Override
    String engineNode() {
        return ENGINE_NODE;
    }

    @Override
    String engineName() {
        return "DramaBox";
    }

    @Override
    String modelInput() {
        return "model_name";
    }

    @Override
    String modelName() {
        return MODEL;
    }

    @Override
    List<SpeechRequest> generations(SpeechRequest request) {
        return DramaBoxText.split(DramaBoxText.prompt(request.text()), DramaBoxText.MAX_SPEECH).stream().map(request::withText).toList();
    }

    @Override
    JsonObject workflow(SpeechRequest request, String model, boolean flac) {
        return workflowFor(request, model, flac);
    }

    @Override
    byte[] trim(WavJoiner.Format format, byte[] data) {
        return EdgeTrim.trim(format, data);
    }

    static JsonObject workflowFor(SpeechRequest request, String model, boolean flac) {
        JsonObject engine = new JsonObject();
        engine.addProperty("model_name", model);
        engine.addProperty("device", "auto");
        engine.addProperty("cfg_scale", 2.5);
        engine.addProperty("negative_prompt", "worst quality, inconsistent, robotic, distorted, noise, static, muffled, unclear, unnatural, monotone");
        engine.addProperty("stg_scale", 1.5);
        engine.addProperty("duration_multiplier", 1.1);
        // the node estimates the length from the prompt
        engine.addProperty("gen_duration", 0.0);
        engine.addProperty("ref_duration", 10.0);
        engine.addProperty("rescale_scale", "auto");
        engine.addProperty("watermark", false);
        // the text is a whole prompt already: sent unchanged
        engine.addProperty("prompt_template", "");
        engine.addProperty("precision", "auto");
        engine.addProperty("memory_mode", "fast");
        return workflow(ENGINE_NODE, engine, request, false, flac);
    }

    /** The workflow of a request as the studio shows it: the first generation of a long one. */
    public static String workflowOf(SpeechRequest request) {
        String first = DramaBoxText.split(DramaBoxText.prompt(request.text()), DramaBoxText.MAX_SPEECH).getFirst();
        return workflowFor(request.withText(first), MODEL, Ffmpeg.available()).toString();
    }
}
