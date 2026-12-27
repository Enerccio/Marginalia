package com.github.enerccio.marginalia.extensions.audiobook.service;

import com.github.enerccio.marginalia.extensions.audiobook.audio.*;
import com.github.enerccio.marginalia.extensions.audiobook.model.BackendConfig;
import com.github.enerccio.marginalia.extensions.audiobook.service.SpeechRequest.VoiceMode;
import com.github.enerccio.marginalia.extensions.httphooks.BackendException;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

class DramaBoxComfyBackendTest {

    private static BackendConfig config(FakeServer server, String model) {
        BackendConfig config = new BackendConfig();
        config.setModel(model);
        config.setBaseUrl(server.url());
        return config;
    }

    private static void comfy(FakeServer server, byte[] audio) {
        server.json("/system_stats", 200, "{}");
        server.json("/object_info/DramaBoxEngineNode", 200, """
                {"DramaBoxEngineNode": {"input": {"required": {"model_name": [["DramaBox", "local:DramaBox"], {}]}}}}""");
        server.json("/object_info/HiggsAudioV3EngineNode", 200, """
                {"HiggsAudioV3EngineNode": {"input": {"required": {"model": [["higgs-audio-v3-tts-4b"], {}]}}}}""");
        server.json("/prompt", 200, "{\"prompt_id\": \"p1\", \"number\": 1}");
        server.json("/history/", 200, """
                {"p1": {"status": {"status_str": "success", "completed": true, "messages": []},
                        "outputs": {"save": {"audio": [{"filename": "a_00001_.flac", "subfolder": "marginalia", "type": "output"}]}}}}""");
        server.on("/view", exchange -> FakeServer.reply(exchange, 200, "audio/flac", audio));
        server.json("/free", 200, "");
    }

    private static List<JsonObject> workflows(FakeServer server) {
        return server.calls.stream().filter(c -> c.path().equals("/prompt"))
                .map(c -> JsonParser.parseString(c.body()).getAsJsonObject().getAsJsonObject("prompt")).toList();
    }

    private static List<String> frees(FakeServer server) {
        return server.calls.stream().filter(c -> c.path().equals("/free")).map(FakeServer.Call::body).toList();
    }

    private static byte[] tone() throws Exception {
        try (var in = DramaBoxComfyBackendTest.class.getResourceAsStream("/tone.mp3")) {
            return in.readAllBytes();
        }
    }

    @Test
    void thePromptGoesAsItIsWithTheSettingsThatWereTried() throws Exception {
        try (FakeServer server = new FakeServer()) {
            comfy(server, tone());
            BackendConfig config = config(server, BackendConfig.MODEL_DRAMABOX);

            new DramaBoxComfyBackend(config, null, 1, false)
                    .synthesize(SpeechRequest.of(config, "A woman says angrily, \"Get [out].\"", VoiceMode.CLONE, "m-abc.wav").withSeed(42), null);

            JsonObject workflow = workflows(server).getFirst();
            assertEquals("DramaBoxEngineNode", workflow.getAsJsonObject("engine").get("class_type").getAsString());
            JsonObject engine = workflow.getAsJsonObject("engine").getAsJsonObject("inputs");
            assertEquals("local:DramaBox", engine.get("model_name").getAsString());
            assertEquals("", engine.get("prompt_template").getAsString());
            assertEquals("fast", engine.get("memory_mode").getAsString());
            assertEquals("auto", engine.get("precision").getAsString());
            assertEquals(1.1, engine.get("duration_multiplier").getAsDouble());
            assertEquals(0.0, engine.get("gen_duration").getAsDouble());
            JsonObject text = workflow.getAsJsonObject("text").getAsJsonObject("inputs");
            assertEquals("A woman says angrily, \"Get (out).\"", text.get("text").getAsString());
            assertEquals(42, text.get("seed").getAsInt());
            assertFalse(text.get("enable_chunking").getAsBoolean());
            assertEquals("m-abc.wav", workflow.getAsJsonObject("clip").getAsJsonObject("inputs").get("audio").getAsString());
            assertEquals(List.of("{\"free_memory\": true}"), frees(server));
        }
    }

    @Test
    void aLongSpeechIsMadeInSeveralGenerationsAndJoined() throws Exception {
        try (FakeServer server = new FakeServer()) {
            comfy(server, tone());
            BackendConfig config = config(server, BackendConfig.MODEL_DRAMABOX);
            String speech = "This is a sentence of forty characters ok. ".repeat(8).strip();

            byte[] audio = new DramaBoxComfyBackend(config, null, 1, false)
                    .synthesize(SpeechRequest.of(config, "A man says sadly, \"" + speech + "\"", VoiceMode.CLONE, "m-abc.wav"), null);

            List<JsonObject> made = workflows(server);
            assertEquals(2, made.size());
            assertTrue(made.stream().allMatch(w -> w.getAsJsonObject("text").getAsJsonObject("inputs").get("text").getAsString().startsWith("A man says sadly, \"")));
            assertEquals(2, frees(server).size(), "the memory is freed after each");
            assertTrue(Mp3Joiner.seconds(audio) > 2 * Mp3Joiner.seconds(tone()), "both, with a pause between");
        }
    }

    @Test
    void withFfmpegTheEdgesAreCut() throws Exception {
        assumeTrue(Ffmpeg.available(), "ffmpeg is not installed");
        byte[] wav = WavJoiner.of(BreathTrimTest.MONO, new BreathTrimTest.Audio().silence(0.6).hiss(1.0, -55).voice(1.0, -20).hiss(1.0, -55).data());
        try (FakeServer server = new FakeServer()) {
            // ffmpeg looks at the bytes, so a wav passes for the flac
            comfy(server, wav);
            BackendConfig config = config(server, BackendConfig.MODEL_DRAMABOX);

            byte[] mp3 = new DramaBoxComfyBackend(config, null, 1, true)
                    .synthesize(SpeechRequest.of(config, "A man says, \"Yes.\"", VoiceMode.CLONE, "m-abc.wav"), null);

            assertEquals(1.45, Mp3Joiner.seconds(mp3), 0.1);
        }
    }

    @Test
    void anotherEngineOnTheSameComfyUiUnloadsTheModelsFirst() throws Exception {
        try (FakeServer server = new FakeServer()) {
            comfy(server, tone());
            new HiggsComfyBackend(config(server, BackendConfig.MODEL_HIGGS), null, 1, false).prepare();
            assertTrue(frees(server).isEmpty());

            new DramaBoxComfyBackend(config(server, BackendConfig.MODEL_DRAMABOX), null, 1, false).prepare();
            new DramaBoxComfyBackend(config(server, BackendConfig.MODEL_DRAMABOX), null, 1, false).prepare();

            assertEquals(1, frees(server).size(), "once, at the change");
            assertTrue(frees(server).getFirst().contains("unload_models"));
        }
    }

    @Test
    void theTestOfTheConnectionNamesTheEngineOrTheMissingNode() throws Exception {
        try (FakeServer server = new FakeServer()) {
            comfy(server, new byte[0]);
            BackendConfig config = config(server, BackendConfig.MODEL_DRAMABOX);
            assertEquals("DramaBox (local:DramaBox)", ServerCheck.check(config, null).model());

            server.off("/object_info/DramaBoxEngineNode");
            server.json("/object_info/DramaBoxEngineNode", 200, "{}");
            BackendException e = assertThrows(BackendException.class, () -> ServerCheck.check(config, null));
            assertTrue(e.getMessage().startsWith("ComfyUI has no DramaBoxEngineNode"), e.getMessage());
        }
    }

    @Test
    void theStudioShowsTheWorkflow() {
        SpeechRequest request = SpeechRequest.of(new BackendConfig(), "A man says, \"Yes.\"", VoiceMode.CLONE, "m-abc.wav");
        assertTrue(new String(DramaBoxComfyBackend.workflowOf(request).getBytes(StandardCharsets.UTF_8)).contains("DramaBoxEngineNode"));
    }
}
