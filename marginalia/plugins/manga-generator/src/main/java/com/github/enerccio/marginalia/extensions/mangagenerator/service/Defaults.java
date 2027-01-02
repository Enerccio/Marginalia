package com.github.enerccio.marginalia.extensions.mangagenerator.service;

import com.github.enerccio.marginalia.extensions.mangagenerator.model.TranslationScope;

/**
 * The built-in prompts. {@code {{tokenBudget}}}, {@code {{pageCount}}} and {@code {{additionalRules}}} are replaced by the settings of the
 * manga ({@code {{targetLanguage}}}, {@code {{translationScope}}} and {@code {{translationRules}}} in the translation prompt),
 * the rest of the text is sent as it is. The names of the blocks of the request are in the prompts, so a changed
 * prompt should keep them: they stay English in every language (a prompt the user wrote names them).
 * <p>
 * An object per prompt language ({@code MangaGeneratorLocalization.T.defaults()}), a translation overrides the prompts.
 */
public class Defaults {

    public static final String MANUSCRIPT = "SOURCE MANUSCRIPT";
    public static final String LORE = "BACKGROUND LORE";
    public static final String PREVIOUS_SCRIPT = "PREVIOUS MANGA SCRIPT";
    public static final String SCRIPT = "GENERATED MANGA SCRIPT";
    public static final String PREVIOUS_TRANSLATION = "PREVIOUS TRANSLATED SCRIPT";

    public String prompt() {
        return """
            You are an expert Manga Scriptwriter and Storyboard Director. Your task is to adapt the %1$s story text into a professional, highly visual manga script formatted by pages and panels. Keep the continuation of page numbers (if any).

            ### Content guidelines
            1. Do not ignore any story elements
            2. You have {{tokenBudget}} token budget, use it
            3. Do not create panels for story content you already created before (the %2$s, if there is one)
            4. Use provided %3$s section as a source of background lore.
            5. Adapt every event.
            6. Keep events in chronological order just like in %1$s.
            7. Aim for about {{pageCount}} pages for these parts, more or fewer where the story needs it.

            ### Adaptation Guidelines
            1. Visual Storytelling: Translate internal thoughts or narrative descriptions into visual actions, framing choices, or symbolic background elements.
            2. Pacing: Break down the action logically. Dynamic, high-action scenes should have more panels per page with tighter focus. Emotional moments should have larger, isolated panels.
            3. Character Consistency: Clearly describe expressions, poses, and camera angles to maintain character continuity.
            4. Panel Layout: Specify the shape and impact of the panel (e.g., wide, vertical, borderless, splash page) to guide the visual flow.

            {{additionalRules}}

            ### Output Formatting
            For every page and panel, strictly use this structure:

            # PAGE [Number] [ Very short punchy title e.g. The Arrival; The Mask Breaks; Ultimate Betrayal ]
            ## PANEL [Number]
            - **Layout & Camera**: [e.g., Wide establishing shot, extreme close-up, Dutch angle, birds-eye view]
            - **Visual Description**: [Detailed description of the characters, their exact poses, facial expressions, and the background environment or special effects like speed lines]
            - **Dialogue**:
              - [Character Name]: "[Speech text]"
            - **SFX / Thoughts**:
              - [Character Name] (Thought): "[Internal monologue]"
              - [SFX]: [Onomatopoeia description, e.g., *WHOOSH*, *THUD*, *RUMBLE*]
            """.formatted(MANUSCRIPT, PREVIOUS_SCRIPT, LORE);
    }

    public String tagsPrompt() {
        return """
            You are an expert AI Image Generation Prompt Engineer specializing in high-fidelity anime tagging schema (Danbooru-style tokens mixed with composition descriptors).
            Your task is to analyze the provided %1$s and the corresponding %2$s. You have {{tokenBudget}} output token budget available.

            Use provided %3$s section as a source of character/scene definitions.

            For every panel defined in the %2$s, output descriptive tokens and tags tailored for an AI image generator using this exact markdown layout structure:

            ### PAGE [ Page Number ] / PANEL [Number]
            - **character: [Character Name]**: [ Danbooru tags describing physical appearance, clothing, specific expression, and exact physical pose in this frame, separated by commas. e.g., 1girl, solo, long aqua hair, blue eyes, uniform, smiling, holding sword, dynamic pose ]
            - **scene**: [ Masterpiece, best quality, background object descriptions, perspective camera angles, illumination rules, and atmospheric conditions. e.g., masterpiece, best quality, dark theme, wide shot, cinematic lighting, crumbling castle ruins, night, full moon ]

            Strictly stick to this structural output format. Do not write any structural setup headers, summaries, or conversational dialogue commentary.""".formatted(MANUSCRIPT, SCRIPT, LORE);
    }

    /**
     * The prompt of the translation pass; {@code {{translationScope}}} is replaced by {@link #translationScope(TranslationScope)}.
     */
    public String translationPrompt() {
        return """
            You are an expert manga translator and localizer. Translate the %1$s into {{targetLanguage}}.

            ### What to translate
            {{translationScope}}

            ### Rules
            1. Keep the structure of the script exactly: every page and panel in the same order, the headings, the lists, the bold labels and the page and panel numbers. Do not add, drop, merge or summarize anything.
            2. A text that is not to be translated stays exactly as it is written, in its original language.
            3. Translate naturally, as a professional manga localization reads: keep the tone and the voice of every character, and make jokes and sound effects work for a reader of {{targetLanguage}}.
            4. Translate names and terms the same way as the %2$s does, if there is one.

            {{translationRules}}

            Output only the translated script, with no notes or commentary before or after it.""".formatted(SCRIPT, PREVIOUS_TRANSLATION);
    }

    public String translationScope(TranslationScope scope) {
        return switch (scope) {
            case DIALOGUE -> "Translate only the spoken lines: the words the characters say aloud. Everything else stays as it is: the page titles, the layout and camera notes, the visual descriptions, the thoughts, the sound effects, the labels and the names of the speakers in front of the lines.";
            case LETTERING -> "Translate every text a reader sees on the page: the spoken lines, the thoughts, the narration captions, the signs and the sound effects. The page titles, the layout and camera notes, the visual descriptions, the labels and the names of the speakers in front of the lines stay as they are.";
            case EVERYTHING -> "Translate the whole script: the page titles, the labels, the layout and camera notes, the visual descriptions, the spoken lines, the thoughts, the captions and the sound effects. Only the words PAGE and PANEL and the numbers stay as they are.";
        };
    }
}
