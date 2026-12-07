package com.github.enerccio.marginalia.extensions.mangagenerator.model;

/**
 * What a request of a section writes: the script of the parts, the image tags of the script, or the translation of the script. Each
 * pass is a kind of work of its own for the prompt cache of the server ({@link #sessionScope()}): their prompts differ, so one must not
 * take the cache of another.
 */
public enum MangaPass {
    SCRIPT("script"),
    TAGS("tags"),
    TRANSLATION("translation");

    private final String sessionScope;

    MangaPass(String sessionScope) {
        this.sessionScope = sessionScope;
    }

    /** The scope of the inference session of the pass (the session id is made of the plugin's kind and it). */
    public String sessionScope() {
        return sessionScope;
    }
}
