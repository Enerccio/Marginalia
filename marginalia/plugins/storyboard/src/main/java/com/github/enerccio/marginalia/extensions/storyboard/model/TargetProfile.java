package com.github.enerccio.marginalia.extensions.storyboard.model;

/** A target profile as the user has it. */
public class TargetProfile {

    public int fps;
    public int frameStep;
    public int frameExtra;
    public int width;
    public int height;
    public boolean sound;
    /** How the prompt is written, null for the built-in text. */
    public String style;

    public TargetProfile() {
    }

    public static TargetProfile of(ProfileKind kind) {
        TargetProfile profile = new TargetProfile();
        profile.fps = kind.fps;
        profile.frameStep = kind.frameStep;
        profile.frameExtra = kind.frameExtra;
        profile.width = kind.width;
        profile.height = kind.height;
        profile.sound = kind.sound;
        return profile;
    }

    /** How many frames a clip of the length has: the nearest number the model takes. */
    public int frames(double seconds) {
        int step = Math.max(1, frameStep);
        long steps = Math.max(1, Math.round((seconds * Math.max(1, fps) - frameExtra) / step));
        return (int) (steps * step + frameExtra);
    }
}
