package com.github.enerccio.marginalia.extensions.reviewer.service;

import com.github.enerccio.llm.commons.domain.service.TemplateService;
import com.github.enerccio.llm.commons.domain.service.inference.LLMChatMessage;
import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.llm.commons.domain.templates.TemplateContext;
import com.github.enerccio.marginalia.extensions.reviewer.model.ReviewTemplateData;
import com.github.enerccio.marginalia.extensions.reviewer.model.ReviewerSetting;

import java.util.ArrayList;
import java.util.List;
import java.util.function.ToLongFunction;

/**
 * Puts a request together from the templates of a profile: the system prompt, then the summaries, the story and the request as a user
 * message each (an AI that wants them as one has its own option for that). A template that renders to nothing is not sent.
 */
final class ReviewPrompt {

    private static final String SEPARATOR = "\n\n";

    /** A part of the story before the reviewed one, with its size. */
    record Part(String text, long tokens) {
    }

    /**
     * What is asked for.
     *
     * @param template the last message
     * @param suffix   added to the rendered template as it is (the format of the answer)
     * @param reserve  the tokens of what the caller adds to the payload after it
     */
    record Request(String template, String suffix, long reserve) {
    }

    private ReviewPrompt() {
    }

    /**
     * @param data    the variables but the story, which is filled in here
     * @param earlier the parts before the reviewed one, oldest first: the newest that fit are sent, without a gap
     * @param limit   the most tokens of the whole request; only the earlier parts are cut for it, never the reviewed one
     */
    static List<LLMChatMessage> build(TemplateService templates, ReviewerSetting setting, Request request, ReviewTemplateData data,
                                      List<Part> earlier, ToLongFunction<String> tokens, long limit) throws Exception {
        // measured without the story, on a copy of the context: a macro that changes a variable must not run twice
        TemplateContext context = data.templateContext();
        data.setTemplateContext(context.fork());
        data.setStory("");
        long used = request.reserve();
        for (LLMChatMessage message : render(templates, setting, request, data)) {
            used += tokens.applyAsLong(message.getContent());
        }
        data.setTemplateContext(context);

        int from = earlier.size();
        while (from > 0 && used + earlier.get(from - 1).tokens() <= limit) {
            used += earlier.get(--from).tokens();
        }
        data.setStory(String.join(SEPARATOR, earlier.subList(from, earlier.size()).stream().map(Part::text).toList()));
        return render(templates, setting, request, data);
    }

    private static List<LLMChatMessage> render(TemplateService templates, ReviewerSetting setting, Request request,
                                               ReviewTemplateData data) throws Exception {
        List<LLMChatMessage> payload = new ArrayList<>();
        add(payload, LLMRole.SYSTEM, system(templates, setting, data));
        add(payload, LLMRole.USER, templates.processTemplate(setting.effectiveSummaries(), "reviewerSummaries", data));
        add(payload, LLMRole.USER, templates.processTemplate(setting.effectiveStory(), "reviewerStory", data));
        add(payload, LLMRole.USER, request(templates, request, data));
        return payload;
    }

    static String system(TemplateService templates, ReviewerSetting setting, ReviewTemplateData data) throws Exception {
        return templates.processTemplate(setting.effectiveSystem(), "reviewerSystem", data).strip();
    }

    static String request(TemplateService templates, Request request, ReviewTemplateData data) throws Exception {
        return templates.processTemplate(request.template(), "reviewerRequest", data).strip() + request.suffix();
    }

    private static void add(List<LLMChatMessage> payload, LLMRole role, String text) {
        if (!text.isBlank()) {
            payload.add(LLMChatMessage.of(role, text.strip()));
        }
    }
}
