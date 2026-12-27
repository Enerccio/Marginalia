package com.github.enerccio.marginalia.extensions.storyboard.logic;

import com.github.enerccio.marginalia.extensions.storyboard.model.Clip;
import com.github.enerccio.marginalia.extensions.storyboard.model.Scene;
import com.github.enerccio.marginalia.extensions.storyboard.model.Storyboard;

import java.security.SecureRandom;
import java.text.Normalizer;
import java.util.Collection;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** The codes of the clips: a letter, a digit, a letter, a digit, so no word of a file name is one by accident. */
public final class ClipCodes {

    private static final SecureRandom RANDOM = new SecureRandom();
    private static final String LETTERS = "abcdefghjkmnpqrstuvwxyz";
    private static final String DIGITS = "23456789";
    private static final Pattern CODE = Pattern.compile("(?<![\\p{L}\\p{N}])([a-z][0-9][a-z][0-9])(?![\\p{L}\\p{N}])", Pattern.CASE_INSENSITIVE);

    private ClipCodes() {
    }

    public static Set<String> used(Storyboard board) {
        Set<String> codes = new HashSet<>();
        for (Scene scene : board.scenes) {
            scene.clips.forEach(clip -> codes.add(clip.code));
            if (scene.undo != null) {
                scene.undo.forEach(clip -> codes.add(clip.code));
            }
        }
        return codes;
    }

    /** A new code; it is added to the used ones. */
    public static String next(Set<String> used) {
        while (true) {
            String code = "" + LETTERS.charAt(RANDOM.nextInt(LETTERS.length())) + DIGITS.charAt(RANDOM.nextInt(DIGITS.length()))
                    + LETTERS.charAt(RANDOM.nextInt(LETTERS.length())) + DIGITS.charAt(RANDOM.nextInt(DIGITS.length()));
            if (used.add(code)) {
                return code;
            }
        }
    }

    /** The code of the clip a file belongs to, null when its name has none of them. */
    public static String in(String fileName, Collection<String> codes) {
        Matcher matcher = CODE.matcher(fileName == null ? "" : fileName);
        while (matcher.find()) {
            String code = matcher.group(1).toLowerCase(Locale.ROOT);
            if (codes.contains(code)) {
                return code;
            }
        }
        return null;
    }

    /** The name of the file of a clip, without an extension: the title of its scene and the code. */
    public static String fileName(Scene scene, Clip clip) {
        String slug = Normalizer.normalize(scene.title, Normalizer.Form.NFD).replaceAll("\\p{M}", "").toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "-").replaceAll("^-+|-+$", "");
        slug = slug.substring(0, Math.min(30, slug.length())).replaceAll("-+$", "");
        return (slug.isEmpty() ? "scene" : slug) + "-" + clip.code;
    }
}
