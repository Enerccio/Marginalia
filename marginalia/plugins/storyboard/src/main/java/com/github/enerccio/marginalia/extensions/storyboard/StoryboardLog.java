package com.github.enerccio.marginalia.extensions.storyboard;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The logger of the extension: lines go to the extension log (Admin → Extensions → Log) once the extension is loaded;
 * before that, and after it is unloaded, only to the application log (which gets the lines of the extension log too).
 */
public final class StoryboardLog {

    private static final Logger FALLBACK = LoggerFactory.getLogger("storyboard");
    private static volatile Logger logger = FALLBACK;

    private StoryboardLog() {
    }

    public static Logger get() {
        return logger;
    }

    static void install(Logger extensionLogger) {
        logger = extensionLogger;
    }

    static void reset() {
        logger = FALLBACK;
    }
}
