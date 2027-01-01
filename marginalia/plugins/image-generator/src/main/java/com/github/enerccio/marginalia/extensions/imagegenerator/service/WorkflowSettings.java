package com.github.enerccio.marginalia.extensions.imagegenerator.service;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * What a workflow says about its model, in a {@code "marginalia"} object beside its nodes. It is taken out before the workflow is sent, and everything in it is optional:
 * <pre>
 * "marginalia": {"reference_name": "&lt;Picture 1&gt;", "min_megapixels": 4, "size_multiple": 32, "steps": false, "min_pictures": 1}
 * </pre>
 *
 * @param referenceName what the model calls its first reference picture, null for "image 1"; the number in it is the one the model starts to count with
 * @param minMegapixels {@code {{width}}} and {@code {{height}}} are made larger, in the same shape, until the picture has so many; 0 for no limit
 * @param sizeMultiple  {@code {{width}}} and {@code {{height}}} are rounded to a multiple of this
 * @param steps         whether the model can add one person after the other to a picture, with a mask and a stick figure
 * @param minPictures   how many reference pictures the model needs at least
 */
public record WorkflowSettings(String referenceName, double minMegapixels, int sizeMultiple, boolean steps, int minPictures) {

    public static final String KEY = "marginalia";

    public static final WorkflowSettings NONE = new WorkflowSettings(null, 0, 1, true, 0);

    private static final double MEGAPIXEL = 1024 * 1024;
    private static final double MAX_MEGAPIXELS = 64;
    private static final int MAX_MULTIPLE = 1024;
    private static final int MAX_PICTURES = 100;
    private static final Pattern REFERENCE = Pattern.compile("\\b[Ii]mage (\\d+)\\b");
    private static final Pattern NUMBER = Pattern.compile("\\d+");

    /** @param value the value of {@link #KEY}; null or something else than an object gives {@link #NONE} */
    static WorkflowSettings of(JsonElement value) {
        if (value == null || !value.isJsonObject()) {
            return NONE;
        }
        JsonObject settings = value.getAsJsonObject();
        JsonElement name = settings.get("reference_name");
        JsonElement steps = settings.get("steps");
        boolean isName = name != null && name.isJsonPrimitive() && NUMBER.matcher(name.getAsString()).find();
        return new WorkflowSettings(isName ? name.getAsString() : null, Math.clamp(number(settings, "min_megapixels", 0), 0, MAX_MEGAPIXELS),
                (int) Math.clamp(number(settings, "size_multiple", 1), 1, MAX_MULTIPLE), steps == null || !steps.isJsonPrimitive() || !"false".equals(steps.getAsString()),
                (int) Math.clamp(number(settings, "min_pictures", 0), 0, MAX_PICTURES));
    }

    private static double number(JsonObject settings, String name, double other) {
        JsonElement value = settings.get(name);
        return value != null && value.isJsonPrimitive() && value.getAsJsonPrimitive().isNumber() ? value.getAsDouble() : other;
    }

    /** The prompt with the names the model knows; only for the pictures it gets. */
    String prompt(String prompt, int pictures) {
        if (referenceName == null || prompt == null) {
            return prompt;
        }
        Matcher first = NUMBER.matcher(referenceName);
        if (!first.find()) {
            return prompt;
        }
        String before = referenceName.substring(0, first.start());
        String after = referenceName.substring(first.end());
        int start = Integer.parseInt(first.group());
        return REFERENCE.matcher(prompt).replaceAll(match -> {
            int number = match.group(1).length() > 3 ? 0 : Integer.parseInt(match.group(1));
            return Matcher.quoteReplacement(number < 1 || number > pictures ? match.group() : before + (start + number - 1) + after);
        });
    }

    /** The size to draw in for a picture of this size. */
    int[] size(int width, int height) {
        double factor = Math.max(1, Math.sqrt(minMegapixels * MEGAPIXEL / Math.max(1.0, (double) width * height)));
        return new int[]{rounded(width * factor), rounded(height * factor)};
    }

    private int rounded(double length) {
        return (int) Math.max(sizeMultiple, Math.round(length / sizeMultiple) * sizeMultiple);
    }
}
