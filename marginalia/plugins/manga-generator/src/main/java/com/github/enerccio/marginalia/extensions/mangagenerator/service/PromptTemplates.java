package com.github.enerccio.marginalia.extensions.mangagenerator.service;

import com.github.enerccio.llm.commons.domain.service.TemplateService;
import com.github.enerccio.llm.commons.domain.templates.TemplateContext;

import java.util.regex.Pattern;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;

/**
 * Renders the prompts, which are templates like the prompts of a book.
 *
 * @param context what the macros know about the book, null for nothing
 */
public record PromptTemplates(TemplateService service, TemplateContext context) {

    /** @throws IllegalStateException the prompt is no valid template */
    public String render(String prompt, PromptData data) {
        if (context != null) {
            data.setTemplateContext(context);
        }
        try {
            return service.processTemplate(prompt, "mangaGenerator", data);
        } catch (Exception e) {
            throw new IllegalStateException(T.localized(THE_PROMPT_IS_NOT_VALID).formatted(e.getMessage()), e);
        }
    }

    /** Whether the prompt has the variable, by itself or in a condition. */
    public static boolean uses(String prompt, String variable) {
        return Pattern.compile("\\{\\{[^}]*\\b" + Pattern.quote(variable) + "\\b").matcher(prompt).find();
    }
}
