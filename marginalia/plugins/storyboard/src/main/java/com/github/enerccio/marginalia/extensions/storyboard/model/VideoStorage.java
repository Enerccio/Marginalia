package com.github.enerccio.marginalia.extensions.storyboard.model;

/**
 * Where the full videos are, chosen by the administrator among the storage locations of the application.
 *
 * @param managed      the id of the managed location the videos are written to, null: only the previews are kept
 * @param linked       the id of the linked location that is searched for new videos, null for none
 * @param linkedFolder the folder in the linked location, empty for its top
 */
public record VideoStorage(String managed, String linked, String linkedFolder) {

    public static final VideoStorage NONE = new VideoStorage(null, null, "");
}
