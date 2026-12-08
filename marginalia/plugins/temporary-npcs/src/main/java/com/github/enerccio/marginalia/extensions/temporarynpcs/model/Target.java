package com.github.enerccio.marginalia.extensions.temporarynpcs.model;

/**
 * A level that keeps NPCs.
 *
 * @param level      which kind
 * @param folderUuid the folder of {@link Level#FOLDER}, null otherwise
 */
public record Target(Level level, String folderUuid) {

    public static Target user() {
        return new Target(Level.USER, null);
    }

    public static Target folder(String uuid) {
        return new Target(Level.FOLDER, uuid);
    }

    public static Target book() {
        return new Target(Level.BOOK, null);
    }
}
