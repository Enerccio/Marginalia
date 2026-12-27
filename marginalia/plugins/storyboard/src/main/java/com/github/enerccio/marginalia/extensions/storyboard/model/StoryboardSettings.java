package com.github.enerccio.marginalia.extensions.storyboard.model;

import java.util.EnumMap;
import java.util.Map;

/** The settings of the user: the model, their own prompts (null: the built-in one) and the target profiles they changed. */
public class StoryboardSettings {

    /** The key of the plugin in the attributes of the settings and of the book. */
    public static final String KEY = "com.github.enerccio.marginalia.extensions.storyboard";

    public Long aiId;
    public Long protocolId;
    public String initialQuery = "";
    public String scriptPrompt;
    public String castPrompt;
    public String clipsPrompt;
    public String editPrompt;
    /** The language the prompts for the video model are written in. */
    public String promptLanguage = "English";
    public Map<ProfileKind, TargetProfile> profiles = new EnumMap<>(ProfileKind.class);

    public TargetProfile profile(ProfileKind kind) {
        ProfileKind known = kind == null ? ProfileKind.GENERAL : kind;
        TargetProfile own = profiles == null ? null : profiles.get(known);
        return own == null ? TargetProfile.of(known) : own;
    }
}
