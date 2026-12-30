package com.github.enerccio.marginalia.extensions.audiobook.export;

/**
 * A line of a part as it is heard, for the subtitles of the video.
 *
 * @param start    seconds from the start of the audio of the part to the first word
 * @param end      seconds to the end of the piece, without the pause after it
 * @param spoken   the words in the language they are spoken in
 * @param original the words of the book when they are spoken in translation, else null
 */
public record SpokenLine(double start, double end, String spoken, String original) {
}
