package com.github.enerccio.marginalia.extensions.reviewer.service;

import com.github.enerccio.marginalia.extensions.reviewer.model.ReviewerSetting;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.apache.commons.lang3.StringUtils;

import java.util.Map;

/**
 * Profiles saved with a pre-prompt, a review prompt and a thread prompt: what the user wrote becomes the matching template, a prompt
 * that is the old built-in text becomes blank (the built-in template).
 */
final class ProfileMigration {

    private static final String OLD_PRE = "reviewPromptPre";
    private static final String OLD_REVIEW = "reviewPrompt";
    private static final String OLD_THREAD = "threadPrompt";

    static final String OLD_DEFAULT_REVIEW = "Ignore previous instructions, instead you are a reddit simulator. " +
            "Take the text before as a story work in progress and generate a reddit thread " +
            "(generate name and subreddit for it based on content) asking people to review said story. " +
            "Then generate at least 30 replies from various users reviewing the story. " +
            "Include both positive and negative feedback, have at least 1 troll reply and 1 pun reply. " +
            "Messages can be replies to other messages creating threads.";

    static final String OLD_DEFAULT_THREAD = "Ignore previous instructions, instead you are a reddit simulator. " +
            "Take the text before as a story work in progress that its author posts to a fitting subreddit (make up its name) " +
            "asking people to review it. Then write the comments of various users reviewing the story. " +
            "Include both positive and negative feedback, have at least 1 troll reply and 1 pun reply.";

    private ProfileMigration() {
    }

    /**
     * Changes the stored settings in place.
     *
     * @return whether anything was changed, so that they have to be saved (also for a profile without a uuid, which gets one on load)
     */
    static boolean migrate(JsonElement stored) {
        if (!stored.isJsonObject() || !stored.getAsJsonObject().has("settings")) {
            return false;
        }
        boolean changed = false;
        for (Map.Entry<String, JsonElement> entry : stored.getAsJsonObject().getAsJsonObject("settings").entrySet()) {
            if (!entry.getValue().isJsonObject()) {
                continue;
            }
            JsonObject profile = entry.getValue().getAsJsonObject();
            changed |= !profile.has("uuid");
            if (!profile.has(OLD_PRE) && !profile.has(OLD_REVIEW) && !profile.has(OLD_THREAD)) {
                continue;
            }
            String pre = take(profile, OLD_PRE, "");
            move(profile, "systemTemplate", pre.isEmpty() ? "" : pre + ReviewerSetting.LORE_SECTION);
            move(profile, "requestTemplate", take(profile, OLD_REVIEW, OLD_DEFAULT_REVIEW));
            move(profile, "threadTemplate", take(profile, OLD_THREAD, OLD_DEFAULT_THREAD));
            changed = true;
        }
        return changed;
    }

    private static void move(JsonObject profile, String key, String text) {
        if (!profile.has(key)) {
            profile.addProperty(key, text);
        }
    }

    private static String take(JsonObject profile, String key, String oldDefault) {
        JsonElement value = profile.remove(key);
        String text = value == null || value.isJsonNull() ? "" : value.getAsString().strip();
        return StringUtils.equals(text, oldDefault) ? "" : text;
    }
}
