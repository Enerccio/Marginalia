package com.github.enerccio.marginalia.extensions.mangagenerator.comic.model;

import com.github.enerccio.marginalia.extensions.mangagenerator.model.MangaSettings;

import java.util.List;

/**
 * How the pages are drawn, kept with the user: the models, the image backends, the sizes and the checks. Its texts and LoRAs
 * are the default, {@link ComicProfile}s change them for the books that name one.
 */
public class ComicSettings {

    public static final String KEY = MangaSettings.KEY + ".comic";

    /** Plans the pages and places the bubbles; null for the one of the book. */
    public Long planAiId;
    public Long planProtocolId;
    /** Checks the pictures, so it has to read images; null for the one that plans. */
    public Long checkAiId;
    public Long checkProtocolId;
    /** The backends of the Image Generator, null until they are chosen. */
    public String sheetBackend;
    public String panelBackend;
    /** The file of the LoRA for {@code {{lora}}} in the workflow of the backend, null for none. */
    public String sheetLora;
    public double sheetLoraStrength = 1;
    public String panelLora;
    public double panelLoraStrength = 1;

    public boolean check = true;
    /** Whether the steps of the work are kept with their pictures. */
    public boolean log = true;
    /** How often a picture is corrected or drawn again after a check. */
    public int rounds = 2;
    /** A panel is checked before the next ones of its place are drawn after it. */
    public boolean strict;

    /** The model places the characters as stick figures where words are not enough. */
    public boolean poses = true;

    public int wideWidth = 1344;
    public int wideHeight = 768;
    public int halfWidth = 1152;
    public int halfHeight = 896;
    public int sheetWidth = 1344;
    public int sheetHeight = 1152;

    /** Null for the built-in ones. */
    public String style;
    public String castPrompt;
    public String sheetPrompt;
    public String planPrompt;
    public String checkPrompt;
    public String sheetCheckPrompt;

    /** Null while the user has only the built-in ones. */
    public List<ComicProfile> profiles;

    public List<ComicProfile> profiles() {
        return profiles == null ? ComicProfile.builtIn() : profiles;
    }

    /** The profile, null for the default and for one that is gone. */
    public ComicProfile profile(String id) {
        return id == null ? null : profiles().stream().filter(profile -> id.equals(profile.id)).findFirst().orElse(null);
    }

    /** Puts the texts and the LoRAs of the profile over the default ones: for drawing, not to be saved. */
    public ComicSettings drawnWith(String profileId) {
        ComicProfile profile = profile(profileId);
        if (profile != null) {
            style = orElse(profile.style, style);
            castPrompt = orElse(profile.castPrompt, castPrompt);
            sheetPrompt = orElse(profile.sheetPrompt, sheetPrompt);
            planPrompt = orElse(profile.planPrompt, planPrompt);
            checkPrompt = orElse(profile.checkPrompt, checkPrompt);
            sheetCheckPrompt = orElse(profile.sheetCheckPrompt, sheetCheckPrompt);
            if (profile.sheetLora != null) {
                sheetLora = profile.sheetLora.isBlank() ? null : profile.sheetLora;
                sheetLoraStrength = profile.sheetLoraStrength;
            }
            if (profile.panelLora != null) {
                panelLora = profile.panelLora.isBlank() ? null : profile.panelLora;
                panelLoraStrength = profile.panelLoraStrength;
            }
        }
        return this;
    }

    private static String orElse(String own, String other) {
        return own == null || own.isBlank() ? other : own;
    }
}
