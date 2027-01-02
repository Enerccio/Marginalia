package com.github.enerccio.marginalia.extensions.imagegenerator.service;

import com.github.enerccio.marginalia.extensions.httphooks.BackendException;
import com.github.enerccio.marginalia.extensions.imagegenerator.model.BackendConfig;
import com.google.gson.JsonObject;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.jupiter.api.Assertions.*;

/** Reference pictures in a workflow, the images of a batch, and a server behind a gate that is taken away in the middle. */
class ReferencePicturesTest {

    private static final String WORKFLOW = """
            {"a": {"inputs": {"image": "{{image1}}"}}, "b": {"inputs": {"image": "{{image2}}"}},
             "scaled": {"inputs": {"image": ["b", 0], "size": 1}},
             "p": {"inputs": {"prompt": "{{prompt}}", "image1": ["a", 0], "image2": ["scaled", 0]}}, "k": {"inputs": {"positive": ["p", 0], "seed": {{seed}}}}}""";

    private static ImageRequest request(int pictures) {
        List<byte[]> references = new ArrayList<>();
        for (int i = 0; i < pictures; i++) {
            references.add(FakeServer.PNG);
        }
        return new ImageRequest("a castle", "", 7L, 512, 512, null, 1, references);
    }

    /** The workflows that come with the manga generator. */
    @Test
    void theWorkflowsForMangaPagesCanBeFilled() throws Exception {
        java.nio.file.Path folder = java.nio.file.Path.of("..", "manga-generator", "workflows");
        String sheets = java.nio.file.Files.readString(folder.resolve("character-sheets-krea2.json"));
        String panels = java.nio.file.Files.readString(folder.resolve("panels-qwen-image-edit-2511.json"));
        assertEquals(0, WorkflowTemplate.references(sheets));
        assertEquals(3, WorkflowTemplate.references(panels));
        ImageRequest request = new ImageRequest("a \"sheet\"", "", 5, 1344, 768, null, 1, List.of(new byte[]{1}));
        assertEquals("a \"sheet\"", WorkflowTemplate.fill(sheets, request, List.of()).getAsJsonObject("prompt").getAsJsonObject("inputs").get("text").getAsString());
        com.google.gson.JsonObject filled = WorkflowTemplate.fill(panels, request, List.of("a.png"));
        assertEquals("a.png", filled.getAsJsonObject("image1").getAsJsonObject("inputs").get("image").getAsString());
        assertEquals(1344, filled.getAsJsonObject("canvas").getAsJsonObject("inputs").get("width").getAsInt());
        assertFalse(filled.has("image2"));
        // no LoRA: the loader leaves both graphs, the one for few steps stays
        assertFalse(filled.has("style_lora"));
        assertEquals("lightning", filled.getAsJsonObject("sampling").getAsJsonObject("inputs").getAsJsonArray("model").get(0).getAsString());
        ImageRequest styled = new ImageRequest("a", "", 5, 1344, 768, "qwen/ink.safetensors", 0.7, List.of(new byte[]{1}));
        com.google.gson.JsonObject lora = WorkflowTemplate.fill(panels, styled, List.of("a.png")).getAsJsonObject("style_lora").getAsJsonObject("inputs");
        assertEquals("qwen/ink.safetensors", lora.get("lora_name").getAsString());
        assertEquals(0.7, lora.get("strength_model").getAsDouble());
        assertTrue(WorkflowTemplate.usesLora(sheets));
        assertEquals("model", WorkflowTemplate.fill(sheets, request, List.of()).getAsJsonObject("sampler").getAsJsonObject("inputs").getAsJsonArray("model").get(0)
                .getAsString());
        assertFalse(filled.getAsJsonObject("prompt").getAsJsonObject("inputs").has("image3"));
    }

    /** What is different about a model is in its workflow: no class knows one. */
    @Test
    void aWorkflowSaysWhatItsModelNeeds() throws Exception {
        java.nio.file.Path folder = java.nio.file.Path.of("..", "manga-generator", "workflows");
        Map<String, String> names = Map.of("sheets-and-panels-minimax-h3.json", "<Picture 2>", "panels-flux3-klein.json", "<ref_image_1>", "panels-qwen-image-2.1.json", "<image2>",
                "panels-qwen-image-2.1-turbo.json", "<image2>", "panels-moss-image.json", "image 2");
        for (Map.Entry<String, String> file : names.entrySet()) {
            String workflow = java.nio.file.Files.readString(folder.resolve(file.getKey()));
            assertTrue(WorkflowTemplate.references(workflow) >= 4, file.getKey());
            assertTrue(WorkflowTemplate.usesLora(workflow), file.getKey());
            ImageRequest request = new ImageRequest("Image 2 and image 12", "", 5, 1344, 768, null, 1, List.of(FakeServer.PNG, FakeServer.PNG));
            JsonObject filled = WorkflowTemplate.fill(workflow, request, List.of("a.png", "b.png"));
            assertFalse(filled.has(WorkflowSettings.KEY));
            assertFalse(filled.has("image3"));
            assertFalse(filled.has("style_lora"));
            assertFalse(filled.toString().contains("{{"), file.getKey());
            String expected = "image 2".equals(file.getValue()) ? "Image 2 and image 12" : file.getValue() + " and image 12";
            assertTrue(filled.toString().contains(com.google.gson.JsonParser.parseString("\"" + expected + "\"").toString()), file.getKey());
            // every link leads to a node
            filled.entrySet().forEach(node -> node.getValue().getAsJsonObject().getAsJsonObject("inputs").entrySet().stream().filter(input -> input.getValue().isJsonArray())
                    .forEach(input -> assertTrue(filled.has(input.getValue().getAsJsonArray().get(0).getAsString()), file.getKey() + " " + node.getKey())));
        }
        assertFalse(WorkflowTemplate.settings(java.nio.file.Files.readString(folder.resolve("panels-moss-image.json"))).steps());
        assertTrue(WorkflowTemplate.settings(java.nio.file.Files.readString(folder.resolve("panels-flux3-klein.json"))).steps());

        // a model that only edits pictures says so instead of failing on the server
        String moss = java.nio.file.Files.readString(folder.resolve("panels-moss-image.json"));
        BackendException none = assertThrows(BackendException.class, () -> WorkflowTemplate.fill(moss, new ImageRequest("a", "", 5, 1344, 768, null, 1, List.of()), List.of()));
        assertTrue(none.getMessage().contains("without a reference picture"), none.getMessage());

        // drawn large, kept in the size that was asked for
        String h3 = java.nio.file.Files.readString(folder.resolve("sheets-and-panels-minimax-h3.json"));
        JsonObject large = WorkflowTemplate.fill(h3, new ImageRequest("a", "", 5, 1344, 768, null, 1, List.of()), List.of());
        JsonObject canvas = large.getAsJsonObject("prompt").getAsJsonObject("inputs");
        assertEquals(List.of(2720, 1536), List.of(canvas.get("width").getAsInt(), canvas.get("height").getAsInt()));
        assertEquals(1344, large.getAsJsonObject("sized").getAsJsonObject("inputs").get("width").getAsInt());
        assertFalse(WorkflowTemplate.takesMask(h3));
    }

    @Test
    void aWorkflowWithoutUsableSettingsIsFilledAsItIs() throws Exception {
        for (String settings : List.of("1", "{}", "{\"reference_name\": \"picture\", \"min_megapixels\": \"x\", \"size_multiple\": 0}")) {
            JsonObject filled = WorkflowTemplate.fill("{\"marginalia\": " + settings + ", \"p\": {\"inputs\": {\"t\": \"{{prompt}}\", \"w\": {{width}}, \"i\": \"{{image1}}\"}}}",
                    new ImageRequest("image 1", "", 5, 510, 512, null, 1, List.of(FakeServer.PNG)), List.of("a.png"));
            assertEquals("{\"p\":{\"inputs\":{\"t\":\"image 1\",\"w\":510,\"i\":\"a.png\"}}}", filled.toString());
        }
        assertEquals(WorkflowSettings.NONE, WorkflowTemplate.settings(null));
    }

    @Test
    void aMaskMakesTheFirstPictureTheCanvas() throws Exception {
        java.nio.file.Path folder = java.nio.file.Path.of("..", "manga-generator", "workflows");
        String sheets = java.nio.file.Files.readString(folder.resolve("character-sheets-krea2.json"));
        String panels = java.nio.file.Files.readString(folder.resolve("panels-qwen-image-edit-2511.json"));
        assertTrue(WorkflowTemplate.takesMask(panels));
        // nothing to draw a part of, no canvas, no workflow
        assertFalse(WorkflowTemplate.takesMask(sheets));
        assertFalse(WorkflowTemplate.takesMask(WORKFLOW));
        assertFalse(WorkflowTemplate.takesMask(null));

        JsonObject filled = WorkflowTemplate.fill(panels, request(1), List.of("a.png"), "marks.png");
        JsonObject canvas = filled.getAsJsonObject("canvas");
        assertEquals("SetLatentNoiseMask", canvas.get("class_type").getAsString());
        assertEquals("canvas", filled.getAsJsonObject("sampler").getAsJsonObject("inputs").getAsJsonArray("latent_image").get(0).getAsString());
        JsonObject encoded = filled.getAsJsonObject(canvas.getAsJsonObject("inputs").getAsJsonArray("samples").get(0).getAsString()).getAsJsonObject("inputs");
        assertEquals("image1", encoded.getAsJsonArray("pixels").get(0).getAsString());
        assertEquals("vae", encoded.getAsJsonArray("vae").get(0).getAsString());
        JsonObject mask = filled.getAsJsonObject(canvas.getAsJsonObject("inputs").getAsJsonArray("mask").get(0).getAsString());
        assertEquals("marks.png", mask.getAsJsonObject("inputs").get("image").getAsString());
        assertEquals("EmptySD3LatentImage", WorkflowTemplate.fill(panels, request(1), List.of("a.png")).getAsJsonObject("canvas").get("class_type").getAsString());
        assertThrows(BackendException.class, () -> WorkflowTemplate.fill(WORKFLOW, request(1), List.of("a.png"), "marks.png"));
        assertThrows(BackendException.class, () -> WorkflowTemplate.fill(panels, request(0), List.of(), "marks.png"));
    }

    @Test
    void thePlacesWithoutAPictureLeaveTheWorkflow() throws Exception {
        assertEquals(2, WorkflowTemplate.references(WORKFLOW));
        JsonObject two = WorkflowTemplate.fill(WORKFLOW, request(2), List.of("x.png", "y.png"));
        assertEquals("x.png", two.getAsJsonObject("a").getAsJsonObject("inputs").get("image").getAsString());
        assertEquals("y.png", two.getAsJsonObject("b").getAsJsonObject("inputs").get("image").getAsString());

        JsonObject one = WorkflowTemplate.fill(WORKFLOW, request(1), List.of("x.png"));
        assertEquals(java.util.Set.of("a", "p", "k"), one.keySet());
        assertFalse(one.getAsJsonObject("p").getAsJsonObject("inputs").has("image2"));
        assertTrue(one.getAsJsonObject("p").getAsJsonObject("inputs").has("image1"));
        assertThrows(BackendException.class, () -> WorkflowTemplate.fill(WORKFLOW, request(3), List.of("x", "y", "z")));
    }

    private static void comfy(FakeServer server, AtomicBoolean gone) {
        server.json("/upload/image", 200, "{\"name\": \"up.png\"}");
        server.json("/prompt", 200, "{\"prompt_id\": \"abc\"}");
        server.on("/history/abc", exchange -> {
            // the card was given away in the middle: ComfyUI does not answer as before
            boolean lost = gone.getAndSet(false);
            FakeServer.reply(exchange, lost ? 502 : 200, "application/json",
                    "{\"abc\": {\"outputs\": {\"9\": {\"images\": [{\"filename\": \"f.png\"}]}}}}".getBytes());
        });
        server.on("/view", exchange -> FakeServer.reply(exchange, 200, "image/png", FakeServer.PNG));
    }

    private static BackendConfig config(FakeServer server) {
        BackendConfig config = new BackendConfig();
        config.setBaseUrl(server.url());
        config.setWorkflow(WORKFLOW);
        return config;
    }

    @Test
    void theReferencesAreUploadedBeforeTheWorkflowIsQueued() throws Exception {
        try (FakeServer server = new FakeServer()) {
            comfy(server, new AtomicBoolean());
            new ComfyUiBackend(config(server), null, 5).generate(request(2), () -> false);
            assertEquals(2, server.count("/upload/image"));
            assertEquals("/upload/image", server.calls.get(0).path());
            assertTrue(server.calls.get(2).body().contains("up.png"));
        }
    }

    @Test
    void anImageIsMadeAgainWhenTheGateTookTheServerAway() throws Exception {
        try (FakeServer server = new FakeServer()) {
            AtomicBoolean gone = new AtomicBoolean(true);
            comfy(server, gone);
            // busy, still giving back, starting, on; taken away during the first image; on again
            Iterator<String> states = List.of("off", "off", "queued", "switching", "on", "off", "off", "on").iterator();
            server.on("/_gpu/status", exchange -> {
                String state = states.next();
                FakeServer.reply(exchange, 200, "application/json", ("{\"state\": \"" + state + "\", \"ready\": " + "on".equals(state)
                        + ", \"holder\": \"Joi\", \"position\": 1, \"error\": null}").getBytes());
            });
            AtomicBoolean refused = new AtomicBoolean();
            server.on("/_gpu/start", exchange -> {
                assertEquals("https://studio", exchange.getRequestHeaders().getFirst("Origin"));
                FakeServer.reply(exchange, refused.getAndSet(true) ? 200 : 409, "application/json", "{}".getBytes());
            });
            List<String> waited = new ArrayList<>();
            GatedBackend backend = new GatedBackend(new ComfyUiBackend(config(server), null, 5), new ServerGate(server.url(), "https://studio", true, 5));
            byte[] image = backend.generate(request(1), new ImageBackend.Cancel() {
                @Override
                public boolean isCancelled() {
                    return false;
                }

                @Override
                public void waiting(ServerGate.Status status) {
                    waited.add(status == null ? "-" : status.state());
                }
            });
            assertArrayEquals(FakeServer.PNG, image);
            assertEquals(List.of("off", "off", "queued", "switching", "-", "off", "-"), waited);
            assertEquals(3, server.count("/_gpu/start"));
            assertEquals(2, server.count("/prompt"));
            assertEquals(2, server.count("/upload/image"), "the pictures are sent again");
        }
    }

    private static byte[] behindAGateThatIsOn(FakeServer server) throws Exception {
        // the gate has not noticed anything yet
        server.json("/_gpu/status", 200, "{\"state\": \"on\", \"ready\": true}");
        return new GatedBackend(new ComfyUiBackend(config(server), null, 5), new ServerGate(server.url(), "", true, 5)).generate(request(1), () -> false);
    }

    @Test
    void anImageIsMadeAgainWhenTheConnectionBreaks() throws Exception {
        try (FakeServer server = new FakeServer()) {
            server.json("/upload/image", 200, "{\"name\": \"up.png\"}");
            server.json("/prompt", 200, "{\"prompt_id\": \"abc\"}");
            server.on("/history/abc", exchange -> {
                if (server.count("/prompt") == 1) {
                    // half an answer, then nothing; the client asks again by itself
                    exchange.sendResponseHeaders(200, 100);
                    exchange.getResponseBody().write('{');
                    exchange.close();
                    return;
                }
                FakeServer.reply(exchange, 200, "application/json", "{\"abc\": {\"outputs\": {\"9\": {\"images\": [{\"filename\": \"f.png\"}]}}}}".getBytes());
            });
            server.on("/view", exchange -> FakeServer.reply(exchange, 200, "image/png", FakeServer.PNG));
            assertArrayEquals(FakeServer.PNG, behindAGateThatIsOn(server));
            assertEquals(2, server.count("/prompt"));
        }
    }

    @Test
    void anImageIsMadeAgainWhenComfyUiWasStartedAgainMeanwhile() throws Exception {
        try (FakeServer server = new FakeServer()) {
            java.util.concurrent.atomic.AtomicInteger jobs = new java.util.concurrent.atomic.AtomicInteger();
            server.json("/upload/image", 200, "{\"name\": \"up.png\"}");
            server.on("/prompt", exchange -> FakeServer.reply(exchange, 200, "application/json", ("{\"prompt_id\": \"job" + jobs.incrementAndGet() + "\"}").getBytes()));
            // the first job is forgotten; the second one waits for a while, then it is done
            server.json("/history/job1", 200, "{}");
            server.on("/history/job2", exchange -> FakeServer.reply(exchange, 200, "application/json", (server.count("/history/job2") < 13 ? "{}"
                    : "{\"job2\": {\"outputs\": {\"9\": {\"images\": [{\"filename\": \"f.png\"}]}}}}").getBytes()));
            server.json("/queue", 200, "{\"queue_running\": [[0, \"other\", {}]], \"queue_pending\": [[1, \"job2\", {}]]}");
            server.on("/view", exchange -> FakeServer.reply(exchange, 200, "image/png", FakeServer.PNG));
            assertArrayEquals(FakeServer.PNG, behindAGateThatIsOn(server));
            assertEquals(2, jobs.get());
        }
    }

    @Test
    void anErrorOfTheWorkflowIsNotTriedAgain() throws Exception {
        try (FakeServer server = new FakeServer()) {
            server.json("/upload/image", 200, "{\"name\": \"up.png\"}");
            server.json("/prompt", 400, "{\"error\": \"no such model\"}");
            BackendException e = assertThrows(BackendException.class, () -> behindAGateThatIsOn(server));
            assertTrue(e.getMessage().contains("no such model"));
            assertEquals(1, server.count("/prompt"));
        }
    }

    @Test
    void theLorasOfAServerThatIsOffAreAnErrorAndNoEmptyList() throws Exception {
        try (FakeServer server = new FakeServer()) {
            AtomicBoolean on = new AtomicBoolean();
            server.on("/_gpu/status", exchange -> FakeServer.reply(exchange, 200, "application/json",
                    (on.get() ? "{\"state\": \"on\", \"ready\": true}" : "{\"state\": \"off\", \"ready\": false}").getBytes()));
            server.json("/models/loras", 200, "[\"qwen/ink.safetensors\"]");
            GatedBackend backend = new GatedBackend(new ComfyUiBackend(config(server), null, 5), new ServerGate(server.url(), "", true, 5));
            assertThrows(BackendException.class, backend::loras);
            on.set(true);
            assertEquals(List.of("qwen/ink.safetensors"), backend.loras());
        }
    }

    @Test
    void aServerThatIsOffIsStartedForItsLoras() throws Exception {
        try (FakeServer server = new FakeServer()) {
            server.on("/_gpu/status", exchange -> FakeServer.reply(exchange, 200, "application/json",
                    (server.count("/_gpu/start") > 0 ? "{\"state\": \"on\", \"ready\": true}" : "{\"state\": \"off\", \"ready\": false}").getBytes()));
            server.json("/_gpu/start", 200, "{}");
            server.json("/models/loras", 200, "[\"qwen/ink.safetensors\"]");
            GatedBackend backend = new GatedBackend(new ComfyUiBackend(config(server), null, 5), new ServerGate(server.url(), "", true, 5));
            java.util.List<String> events = new java.util.ArrayList<>();
            assertEquals(List.of("qwen/ink.safetensors"), ImageJob.loras(_ -> {
                events.add("take");
                return () -> events.add("give back");
            }, backend, () -> events.add("before"), () -> events.add("after"), () -> false));
            assertEquals(List.of("take", "before", "after", "give back"), events);
            assertEquals(1, server.count("/_gpu/start"));
        }
    }

    @Test
    void aGateThatCannotStartTheServerIsAnError() throws Exception {
        try (FakeServer server = new FakeServer()) {
            server.json("/_gpu/status", 200, "{\"state\": \"off\", \"ready\": false, \"error\": \"no container\"}");
            server.json("/_gpu/start", 200, "{}");
            BackendException e = assertThrows(BackendException.class, () -> new ServerGate(server.url(), "", true, 5).ensure(() -> false));
            assertTrue(e.getMessage().contains("no container"));
        }
    }

    @Test
    void aStartIsAskedForAgainWhenTheGateLostItsConnection() throws Exception {
        try (FakeServer server = new FakeServer()) {
            String lost = "\"error\": \"the connection to the arbiter was lost\"";
            server.on("/_gpu/status", exchange -> FakeServer.reply(exchange, 200, "application/json", (server.count("/_gpu/start") > 2
                    ? "{\"state\": \"on\", \"ready\": true}" : "{\"state\": \"off\", \"ready\": false, " + lost + "}").getBytes()));
            server.json("/_gpu/start", 200, "{}");
            new ServerGate(server.url(), "", true, 5).ensure(() -> false);
            assertEquals(3, server.count("/_gpu/start"));
        }
        // not for ever
        try (FakeServer server = new FakeServer()) {
            String lost = "\"error\": \"the connection to the arbiter was lost\"";
            server.json("/_gpu/start", 200, "{}");
            server.json("/_gpu/status", 200, "{\"state\": \"off\", \"ready\": false, " + lost + "}");
            assertThrows(BackendException.class, () -> new ServerGate(server.url(), "", true, 5).ensure(() -> false));
        }
    }

    @Test
    void aBatchTakesTheGpuOnceAndGoesOnAfterAFailedImage() throws Exception {
        List<String> events = new ArrayList<>();
        Iterator<ImageRequest> images = List.of(request(0), request(1), request(0)).iterator();
        ImageBackend backend = new ImageBackend() {
            @Override
            public byte[] generate(ImageRequest request, Cancel cancel) throws BackendException {
                if (!request.references().isEmpty()) {
                    throw new BackendException("broken");
                }
                return FakeServer.PNG;
            }

            @Override
            public void test() {
            }
        };
        ImageBatch.run(cancel -> {
            events.add("take");
            return () -> events.add("give back");
        }, backend, () -> events.add("before"), () -> events.add("after"), new ImageBatch.Work() {
            @Override
            public ImageRequest next() {
                return images.hasNext() ? images.next() : null;
            }

            @Override
            public void done(byte[] image, BackendException error) {
                events.add(image == null ? error.getMessage() : "image");
            }
        }, () -> false);
        assertEquals(List.of("take", "before", "image", "broken", "image", "after", "give back"), events);
    }
}
