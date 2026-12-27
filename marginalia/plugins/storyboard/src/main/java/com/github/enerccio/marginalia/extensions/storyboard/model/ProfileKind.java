package com.github.enerccio.marginalia.extensions.storyboard.model;

/**
 * The video model the prompts are written for: how long a clip is in frames and the size of the picture. The style of the prompt is in the
 * built-in prompts, the user may change everything in the settings.
 */
public enum ProfileKind {
    /** Plain prose, for any model. */
    GENERAL(24, 1, 0, 1280, 720, true),
    /** One paragraph with sound and speech, a multiple of 8 frames plus one. */
    LTX2(24, 8, 1, 1280, 704, true),
    /** No sound, a multiple of 4 frames plus one. */
    WAN22(16, 4, 1, 832, 480, false),
    CUSTOM(24, 1, 0, 1280, 720, true);

    public final int fps;
    public final int frameStep;
    public final int frameExtra;
    public final int width;
    public final int height;
    public final boolean sound;

    ProfileKind(int fps, int frameStep, int frameExtra, int width, int height, boolean sound) {
        this.fps = fps;
        this.frameStep = frameStep;
        this.frameExtra = frameExtra;
        this.width = width;
        this.height = height;
        this.sound = sound;
    }
}
