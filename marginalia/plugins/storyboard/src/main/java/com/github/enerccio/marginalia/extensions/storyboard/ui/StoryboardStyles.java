package com.github.enerccio.marginalia.extensions.storyboard.ui;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;

/**
 * CSS classes used only by this plugin. A plugin cannot add to the application's frontend bundle, so the rules are in
 * {@code storyboard.css} inside the bundle and the application puts them into the page while the extension is loaded
 * (see {@code ExtensionHasCss}, implemented by {@code StoryboardExtension}).
 */
public final class StoryboardStyles {

    public static final String BAR = "storyboard-bar";
    public static final String PANE = "storyboard-pane";
    public static final String CARD = "storyboard-card";
    public static final String MARK = "storyboard-mark";
    /** The lock of a clip in the list. */
    public static final String LOCK = "storyboard-lock";
    public static final String POSTER = "storyboard-poster";
    public static final String VIDEO = "storyboard-video";
    public static final String STAGE = "storyboard-stage";
    public static final String STAGE_CARD = "storyboard-stage-card";

    private static final String RESOURCE = "/storyboard.css";

    private static volatile String css;

    private StoryboardStyles() {
    }

    /**
     * The text of {@code storyboard.css}, read once.
     */
    public static String css() {
        if (css == null) {
            try (InputStream in = StoryboardStyles.class.getResourceAsStream(RESOURCE)) {
                if (in == null) {
                    throw new IllegalStateException("Missing " + RESOURCE);
                }
                css = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        }
        return css;
    }
}
