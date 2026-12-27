package com.github.enerccio.marginalia.extensions.storyboard.logic;

import com.github.enerccio.marginalia.extensions.storyboard.model.Clip;
import com.github.enerccio.marginalia.extensions.storyboard.model.DialogueLine;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

/** The hashes that tell whether something changed since something else was made from it. */
public final class Hashes {

    private Hashes() {
    }

    public static String of(String text) {
        return HexFormat.of().formatHex(sha256().digest((text == null ? "" : text.strip()).getBytes(StandardCharsets.UTF_8)));
    }

    public static MessageDigest sha256() {
        try {
            return MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    /** The fields a prompt is written from. */
    public static String ofFields(Clip clip) {
        StringBuilder text = new StringBuilder();
        for (Object field : new Object[]{clip.seconds, clip.shot, clip.camera, clip.action, clip.light, clip.characters, clip.place,
                clip.lookNotes, clip.sound, clip.continues, clip.endState}) {
            text.append(field).append('\u0000');
        }
        for (DialogueLine line : clip.dialogue) {
            text.append(line.speaker).append('\u0001').append(line.line).append('\u0001').append(line.delivery).append('\u0000');
        }
        return of(text.toString());
    }

    /** Whether the fields were changed after the prompt was written. */
    public static boolean promptOutdated(Clip clip) {
        return !clip.prompt.isBlank() && !ofFields(clip).equals(clip.promptFields);
    }
}
