package com.github.enerccio.marginalia.extensions.loregenerator.model;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * The changes of the saved generation prompts that the settings make: a new one, a rename, a duplicate and a delete. The prompts
 * keep their order (a renamed prompt stays where it was, a duplicate goes right after its original), and the prompt used last
 * follows a rename and is forgotten with a delete.
 */
public final class PromptLibrary {

    private PromptLibrary() {
    }

    /** Adds an empty prompt at the end; false when the name is taken. */
    public static boolean add(LoreGeneratorData data, String name) {
        if (data.getGenerationPrompts().containsKey(name)) {
            return false;
        }
        data.getGenerationPrompts().put(name, "");
        return true;
    }

    /** Renames a prompt in its place; false when the new name is taken by another prompt or the prompt is not there. */
    public static boolean rename(LoreGeneratorData data, String from, String to) {
        Map<String, String> prompts = data.getGenerationPrompts();
        if (!prompts.containsKey(from) || (!from.equals(to) && prompts.containsKey(to))) {
            return false;
        }
        Map<String, String> renamed = new LinkedHashMap<>();
        prompts.forEach((name, text) -> renamed.put(name.equals(from) ? to : name, text));
        data.setGenerationPrompts(renamed);
        if (from.equals(data.getLastGenerationPrompt())) {
            data.setLastGenerationPrompt(to);
        }
        return true;
    }

    /**
     * Copies a prompt under a free name right after it: "{name} (copy)", then "{name} (copy 2)" and so on.
     *
     * @param copyWord the word of the language of the user for "copy"
     * @return the name of the copy, null when the prompt is not there
     */
    public static String duplicate(LoreGeneratorData data, String name, String copyWord) {
        Map<String, String> prompts = data.getGenerationPrompts();
        if (!prompts.containsKey(name)) {
            return null;
        }
        String copy = name + " (" + copyWord + ")";
        for (int i = 2; prompts.containsKey(copy); i++) {
            copy = name + " (" + copyWord + " " + i + ")";
        }
        Map<String, String> result = new LinkedHashMap<>();
        for (Map.Entry<String, String> entry : prompts.entrySet()) {
            result.put(entry.getKey(), entry.getValue());
            if (entry.getKey().equals(name)) {
                result.put(copy, entry.getValue());
            }
        }
        data.setGenerationPrompts(result);
        return copy;
    }

    /** Deletes a prompt; with the last one gone, the default prompt comes back the next time the data is read. */
    public static void delete(LoreGeneratorData data, String name) {
        data.getGenerationPrompts().remove(name);
        if (name.equals(data.getLastGenerationPrompt())) {
            data.setLastGenerationPrompt(null);
        }
    }
}
