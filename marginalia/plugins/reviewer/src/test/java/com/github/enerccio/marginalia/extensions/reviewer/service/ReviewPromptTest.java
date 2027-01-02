package com.github.enerccio.marginalia.extensions.reviewer.service;

import com.github.enerccio.llm.commons.domain.service.TemplateService;
import com.github.enerccio.llm.commons.domain.service.impl.TemplateServiceImpl;
import com.github.enerccio.llm.commons.domain.service.inference.LLMChatMessage;
import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.marginalia.extensions.reviewer.model.ReviewTemplateData;
import com.github.enerccio.marginalia.extensions.reviewer.model.ReviewerSetting;
import com.github.enerccio.marginalia.extensions.reviewer.model.ReviewerSettings;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/** How the templates of a profile become the messages of a request, and how the old prompts become templates. */
class ReviewPromptTest {

    private static TemplateService templates;

    @BeforeAll
    static void templates() throws Exception {
        TemplateServiceImpl service = new TemplateServiceImpl();
        service.afterPropertiesSet();
        templates = service;
    }

    private static ReviewTemplateData data(String lore, String summaries) {
        ReviewTemplateData data = new ReviewTemplateData();
        data.setPart("She opened the \"door\" & left {{char}}.");
        data.setLore(lore);
        data.setSummaries(summaries);
        return data;
    }

    private static List<LLMChatMessage> build(ReviewerSetting setting, ReviewTemplateData data, long limit, long reserve) throws Exception {
        List<ReviewPrompt.Part> earlier = List.of(new ReviewPrompt.Part("One.", 100), new ReviewPrompt.Part("Two.", 100),
                new ReviewPrompt.Part("Three.", 100));
        // every message counts as 10 tokens
        return ReviewPrompt.build(templates, setting, new ReviewPrompt.Request(setting.effectiveRequest(), "", reserve), data, earlier, t -> 10, limit);
    }

    private static List<LLMRole> roles(List<LLMChatMessage> payload) {
        return payload.stream().map(LLMChatMessage::getRole).toList();
    }

    @Test
    void theBuiltInTemplatesGiveTheSystemPromptAndAMessageForEachSection() throws Exception {
        List<LLMChatMessage> payload = build(new ReviewerSetting(), data("Elves live long.", "They met."), 10_000, 0);
        assertEquals(List.of(LLMRole.SYSTEM, LLMRole.USER, LLMRole.USER, LLMRole.USER), roles(payload));
        assertTrue(payload.get(0).getContent().contains("<lore>\nElves live long.\n</lore>"));
        assertTrue(payload.get(1).getContent().contains("<earlier_chapters>\nThey met.\n</earlier_chapters>"));
        String story = payload.get(2).getContent();
        assertTrue(story.contains("<story>\nOne.\n\nTwo.\n\nThree.\n</story>"), story);
        // the text of the story is not a template and nothing in it is escaped
        assertTrue(story.contains("<part>\nShe opened the \"door\" & left {{char}}.\n</part>"), story);
        // with the lore the request says how the made-up readers may use it
        String request = payload.get(3).getContent();
        assertTrue(request.startsWith("Simulate a reddit thread"), request);
        assertTrue(request.contains("Use the notes to give their theories"), request);
        assertFalse(request.contains("{{"), request);
    }

    @Test
    void whatIsNotSentLeavesNoTrace() throws Exception {
        List<LLMChatMessage> payload = build(new ReviewerSetting(), data("", ""), 40, 0);
        assertEquals(List.of(LLMRole.SYSTEM, LLMRole.USER, LLMRole.USER), roles(payload));
        assertFalse(payload.get(0).getContent().contains("lore"));
        assertTrue(payload.get(0).getContent().endsWith("nothing else."));
        assertTrue(payload.get(1).getContent().startsWith("# The part under review"));
        assertTrue(payload.get(2).getContent().endsWith("the part in the post."), payload.get(2).getContent());

        ReviewPrompt.Request thread = new ReviewPrompt.Request(ReviewerSetting.DEFAULT_THREAD, "", 0);
        assertTrue(ReviewPrompt.request(templates, thread, data("", "")).strip().endsWith("at least 1 pun."));
        assertTrue(ReviewPrompt.request(templates, thread, data("Elves.", "")).contains("Use the notes to give their theories"));
    }

    @Test
    void onlyTheEarlierPartsAreCutForTheLimitOldestFirst() throws Exception {
        // three messages of 10 tokens and the reserve leave room for two parts
        String story = build(new ReviewerSetting(), data("", ""), 250, 20).get(1).getContent();
        assertTrue(story.contains("<story>\nTwo.\n\nThree.\n</story>"), story);
        story = build(new ReviewerSetting(), data("", ""), 249, 20).get(1).getContent();
        assertTrue(story.contains("<story>\nThree.\n</story>"), story);
        // the reviewed part is sent even when it does not fit
        story = build(new ReviewerSetting(), data("", ""), 1, 0).get(1).getContent();
        assertTrue(story.contains("She opened") && !story.contains("<story>"), story);
    }

    @Test
    void aVariableIsChangedOnceAlthoughTheRequestIsMeasuredFirst() throws Exception {
        ReviewerSetting setting = new ReviewerSetting();
        setting.setSystemTemplate("{{incvar::n}}");
        setting.setRequestTemplate("n={{getvar::n}}");
        List<LLMChatMessage> payload = build(setting, data("", ""), 1000, 0);
        assertEquals("n=1", payload.getLast().getContent());
    }

    @Test
    void theBuiltInTemplatesAreValidAndKnowTheirVariables() throws Exception {
        ReviewerSetting setting = new ReviewerSetting();
        for (String template : List.of(setting.effectiveSystem(), setting.effectiveSummaries(), setting.effectiveStory(),
                setting.effectiveRequest(), setting.effectiveThread())) {
            TemplateService.ValidationResult result = templates.isValidTemplate(template, "t", ReviewTemplateData.class);
            assertTrue(result.isValid(), result.errorMessage());
            assertFalse(result.hasWarnings(), () -> "" + result.unknownNames());
        }
        assertTrue(templates.isValidTemplate("{{storry}}", "t", ReviewTemplateData.class).hasWarnings());
    }

    @Test
    void oldPromptsBecomeTemplatesAndTheOldBuiltInOnesTheNew() throws Exception {
        com.google.gson.JsonObject old = new com.google.gson.JsonObject();
        old.addProperty("uuid", "u1");
        old.addProperty("reviewPromptPre", "");
        old.addProperty("reviewPrompt", ProfileMigration.OLD_DEFAULT_REVIEW);
        old.addProperty("threadPrompt", ProfileMigration.OLD_DEFAULT_THREAD);
        old.addProperty("threadComments", 12);
        JsonElement stored = JsonParser.parseString("""
                {"settings": {"Own": {"uuid": "u2", "reviewPromptPre": "You are an editor.", "reviewPrompt": "Find errors.",
                  "threadPrompt": "Only trolls."}}, "defaultSetting": "Own"}""");
        stored.getAsJsonObject().getAsJsonObject("settings").add("_Default", old);

        assertTrue(ProfileMigration.migrate(stored));
        ReviewerSettings settings = new Gson().fromJson(stored, ReviewerSettings.class);
        ReviewerSetting untouched = settings.getSettings().get("_Default");
        assertEquals("u1", untouched.getUuid());
        assertEquals(12, untouched.getThreadComments());
        assertEquals("", untouched.getSystemTemplate() + untouched.getRequestTemplate() + untouched.getThreadTemplate());
        assertEquals(ReviewerSetting.DEFAULT_REQUEST, untouched.effectiveRequest());

        ReviewerSetting own = settings.getSettings().get("Own");
        assertEquals("Find errors.", own.getRequestTemplate());
        assertEquals("Only trolls.", own.getThreadTemplate());
        assertFalse(own.isLorebook());
        assertTrue(own.isSummaries());
        assertEquals("You are an editor.", build(own, data("", ""), 1000, 0).getFirst().getContent());
        assertTrue(build(own, data("Elves.", ""), 1000, 0).getFirst().getContent().contains("<lore>\nElves."));

        // what is saved now is not changed again
        assertFalse(ProfileMigration.migrate(new Gson().toJsonTree(settings)));
    }
}
