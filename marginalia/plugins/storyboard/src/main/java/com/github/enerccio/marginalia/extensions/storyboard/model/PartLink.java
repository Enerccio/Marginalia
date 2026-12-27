package com.github.enerccio.marginalia.extensions.storyboard.model;

/**
 * A part of the story a scene was made from. The uuid finds it; a restored or copied book has other uuids, then the hash of the text does, and
 * the number is the last resort.
 *
 * @param hash   of the text of the part when the script was made
 * @param number of the part on the active branch then, from 1
 */
public record PartLink(String uuid, String hash, int number) {
}
