package com.github.enerccio.marginalia.domain.templates;

import com.github.enerccio.llm.commons.domain.templates.macros.Macros;
import com.github.enerccio.marginalia.loc.M_L;

/**
 * What the SillyTavern macros mean in a book: the descriptions the hints of a template field show for the macros that
 * read the story ({@link StoryTemplateData}). {@link #install()} sets them when the Spring context starts (the bean's
 * init method).
 */
public final class StoryMacros {

    /** Sets the descriptions. */
    public void install() {
        register();
    }

    /** Sets the descriptions (again: each replaces the platform's). */
    public static void register() {
        Macros.describe("{{user}}", M_L.DESC_MACRO_USER_POV_CHARACTER);
        Macros.describe("{{char}}", M_L.DESC_MACRO_CHAR_POV_CHARACTER);
        Macros.describe("{{group}}", M_L.DESC_MACRO_GROUP_PRESENT_CHARACTERS);
        Macros.describe("{{notChar}}", M_L.DESC_MACRO_NOT_CHAR_PRESENT_CHARACTERS);
        Macros.describe("{{description}}", M_L.DESC_MACRO_MANUSCRIPT_DESCRIPTION);
        Macros.describe("{{scenario}}", M_L.DESC_MACRO_SCENE_SETTING);
        Macros.describe("{{input}}", M_L.DESC_MACRO_INPUT_CONTINUATION);
        Macros.describe("{{lastMessage}}", M_L.DESC_MACRO_LAST_STORY_PART);
        Macros.describe("{{lastMessageId}}", M_L.DESC_MACRO_LAST_STORY_PART_ID);
        Macros.describe("{{lastUserMessage}}", M_L.DESC_MACRO_INSTRUCTIONS_OF_LAST_PART);
        Macros.describe("{{summary}}", M_L.DESC_MACRO_BRANCH_SUMMARY);
        Macros.describe("{{closest-message}} / {{closest-message::2}}", M_L.DESC_MACRO_CLOSEST_STORY_PART);
        Macros.describe("{{current-message}}", M_L.DESC_MACRO_REPLACED_PART);
        Macros.describe("{{eval::name == \"Fiora\" and not .met}}", M_L.DESC_MACRO_EVAL_STORY_NAMES);
    }
}
