package com.github.enerccio.marginalia.extensions.imagegenerator.model;

import com.github.enerccio.marginalia.extensions.httphooks.HttpHook;
import com.google.gson.Gson;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BackendConfigTest {

    private static final Gson GSON = new Gson();

    @Test
    void theOneRequestOfAnOldSettingBecomesTheList() {
        // saved before the lists: a single "before" and "after" request, some headers still in plain text
        BackendConfig config = GSON.fromJson("""
                {"name": "ComfyUI", "baseUrl": "http://x:8188",
                 "before": {"url": "http://proxy/unload", "method": "POST", "headers": "Authorization: Bearer old"},
                 "after": {"url": "", "method": "POST"}}""", BackendConfig.class);

        List<HttpHook> before = config.getBeforeHooks();
        assertEquals(1, before.size());
        assertEquals("http://proxy/unload", before.getFirst().getUrl());
        assertEquals("Authorization: Bearer old", before.getFirst().headersText(null));
        assertTrue(config.getAfterHooks().isEmpty(), "an empty request is no request");
    }

    @Test
    void aSettingWithoutAnyRequestHasEmptyLists() {
        BackendConfig config = GSON.fromJson("{\"name\": \"OpenAI\"}", BackendConfig.class);
        assertTrue(config.getBeforeHooks().isEmpty());
        assertTrue(config.getAfterHooks().isEmpty());
        assertTrue(new BackendConfig().getBeforeHooks().isEmpty());
    }

    @Test
    void settingTheListsReplacesTheOldRequestAndRoundTrips() {
        BackendConfig config = GSON.fromJson("{\"before\": {\"url\": \"http://old/\"}}", BackendConfig.class);
        HttpHook unload = new HttpHook();
        unload.setUrl("http://litellm/v1/chat/completions");
        unload.setProtectedHeaders("sealed");
        HttpHook start = new HttpHook();
        start.setUrl("http://litellm/gpu/comfy/start");
        start.setTimeoutSeconds(120);
        start.setWaitSeconds(3);

        config.setBeforeHooks(List.of(unload, start));
        BackendConfig again = GSON.fromJson(GSON.toJson(config), BackendConfig.class);

        List<HttpHook> hooks = again.getBeforeHooks();
        assertEquals(2, hooks.size(), "the old single request is gone");
        assertEquals("http://litellm/v1/chat/completions", hooks.get(0).getUrl());
        assertEquals("sealed", hooks.get(0).getProtectedHeaders());
        assertEquals(120, hooks.get(1).getTimeoutSeconds());
        assertEquals(3, hooks.get(1).getWaitSeconds());
        assertFalse(GSON.toJson(config).contains("http://old/"));
    }

    @Test
    void theListsAreCopies() {
        BackendConfig config = new BackendConfig();
        HttpHook hook = new HttpHook();
        hook.setUrl("http://a/");
        config.setAfterHooks(List.of(hook));

        config.getAfterHooks().clear();

        assertEquals(1, config.getAfterHooks().size());
    }

    @Test
    void theLoraChoiceHasDefaultsAndFollowsTheWorkflow() {
        BackendConfig config = GSON.fromJson("{\"name\": \"ComfyUI\"}", BackendConfig.class);
        assertNull(config.getLora());
        assertEquals(1.0, config.getLoraStrength());
        assertFalse(config.usesLora());

        config.setWorkflow("{\"2\": {\"inputs\": {\"lora_name\": \"{{lora}}\"}}}");
        assertTrue(config.usesLora());
        config.setType(BackendType.OPENAI);
        assertFalse(config.usesLora(), "only ComfyUI runs a workflow");

        config.setLora("x.safetensors");
        config.setLoraStrength(0);
        BackendConfig read = GSON.fromJson(GSON.toJson(config), BackendConfig.class);
        assertEquals("x.safetensors", read.getLora());
        assertEquals(0.0, read.getLoraStrength());
    }

    @Test
    void theInstructionFollowsThePromptForm() {
        BackendConfig old = GSON.fromJson("{\"name\": \"ComfyUI\"}", BackendConfig.class);
        assertFalse(old.hasPromptForm());
        assertEquals(PromptForm.TAGS, old.getPromptForm());
        assertEquals(PromptForm.TAGS.instruction(), old.instructionFor(null));
        assertEquals("my words", old.instructionFor("my words"), "a backend from before keeps the instruction the user had");

        old.setPromptForm(PromptForm.SENTENCES);
        assertEquals(PromptForm.SENTENCES.instruction(), old.instructionFor("my words"));

        old.setPromptForm(PromptForm.CUSTOM);
        assertEquals(PromptForm.TAGS.instruction(), old.instructionFor("my words"), "free text left empty writes tags");
        old.setPromptInstruction("Write a haiku.");
        BackendConfig read = GSON.fromJson(GSON.toJson(old), BackendConfig.class);
        assertEquals(PromptForm.CUSTOM, read.getPromptForm());
        assertEquals("Write a haiku.", read.instructionFor(null));
    }

    @Test
    void theLorasTheServerListedAreRemembered() {
        BackendConfig config = GSON.fromJson("{\"name\": \"ComfyUI\"}", BackendConfig.class);
        assertTrue(config.getKnownLoras().isEmpty());

        config.setKnownLoras(List.of("a.safetensors", "styles/b.safetensors"));
        config.getKnownLoras().clear();
        BackendConfig read = GSON.fromJson(GSON.toJson(config), BackendConfig.class);

        assertEquals(List.of("a.safetensors", "styles/b.safetensors"), read.getKnownLoras(), "a copy is handed out, the stored list stays");
    }

    @Test
    void aBackendOffersTheLorasOfAnotherOneOnTheSameServer() {
        BackendConfig sheets = new BackendConfig();
        sheets.setBaseUrl("http://10.0.0.1:8188/");
        sheets.setKnownLoras(List.of("a.safetensors"));
        BackendConfig panels = new BackendConfig();
        panels.setBaseUrl("http://10.0.0.1:8188");
        BackendConfig elsewhere = new BackendConfig();
        elsewhere.setBaseUrl("http://10.0.0.2:8188");
        ImageSettings settings = new ImageSettings();
        settings.getBackends().addAll(List.of(sheets, panels, elsewhere));

        assertEquals(List.of("a.safetensors"), settings.knownLoras(panels));
        assertTrue(settings.knownLoras(elsewhere).isEmpty());
        panels.setKnownLoras(List.of("b.safetensors"));
        assertEquals(List.of("b.safetensors"), settings.knownLoras(panels));
    }

    @Test
    void aDuplicateHasEverythingButTheIdAndTheName() {
        BackendConfig config = new BackendConfig();
        config.setName("Sheets");
        config.setBaseUrl("http://10.0.0.1:8188");
        config.setProtectedApiKey("protected");
        config.setWorkflow("{}");
        config.setGpuLock("lock");
        config.setLora("a.safetensors");

        BackendConfig copy = config.duplicate("Sheets (copy)");
        assertNotEquals(config.getId(), copy.getId());
        assertEquals("Sheets (copy)", copy.getName());
        copy.setId(config.getId());
        copy.setName(config.getName());
        com.google.gson.Gson gson = new com.google.gson.Gson();
        assertEquals(gson.toJson(config), gson.toJson(copy));
    }
}
