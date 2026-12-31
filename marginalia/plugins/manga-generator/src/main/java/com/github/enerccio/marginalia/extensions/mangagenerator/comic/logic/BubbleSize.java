package com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic;

import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.PanelText;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.TextKind;

import java.util.ArrayList;
import java.util.List;

/**
 * About how big a text is on its panel, half of its width and height in thousandths of the panel. The browser measures the letters when it draws them
 * ({@code ComicCanvas}, whose rules these are); here their width is estimated, for the model that places the bubbles and to keep them off the speaker's face.
 */
public record BubbleSize(int halfWidth, int halfHeight) {

    /** How far a face reaches around the mouth, in thousandths of the longer side of the panel. */
    private static final int FACE = 75;

    /** @param ratio height of the picture divided by its width */
    public static BubbleSize of(PanelText text, boolean wide, double ratio) {
        double frameWidth = wide ? PageLayout.PAGE_WIDTH - 2 * PageLayout.GAP : (PageLayout.PAGE_WIDTH - 3 * PageLayout.GAP) / 2.0;
        double frameHeight = frameWidth * ratio;
        boolean sound = text.kind == TextKind.SOUND;
        boolean caption = text.kind == TextKind.CAPTION;
        double size = sound ? 58 : caption ? 29 : 31;
        double line = size * 1.22;
        List<Double> parts = parts(text.text, size);
        double most = Math.min(frameWidth * (caption ? 0.8 : 0.5), caption ? 760 : 460);
        double width = Math.min(most, Math.max(120, parts.stream().mapToDouble(Double::doubleValue).max().orElse(0)));
        List<Double> lines = wrap(parts, width, size);
        while (width < most && lines.size() * line > width * (caption ? 0.25 : 0.62)) {
            width = Math.min(most, width + 20);
            lines = wrap(parts, width, size);
        }
        width = lines.stream().mapToDouble(Double::doubleValue).max().orElse(1);
        double height = lines.size() * line;
        double rx = caption ? width / 2 + 18 : sound ? width / 2 + 8 : width / 2 * 1.22 + 26;
        double ry = caption ? height / 2 + 12 : sound ? height / 2 : height / 2 * 1.28 + 18;
        return new BubbleSize((int) Math.round(1000 * rx / frameWidth), (int) Math.round(1000 * ry / frameHeight));
    }

    /** Moves a bubble that covers the face of its speaker to the side of it, the nearer one where it has room. Returns the x of its centre. */
    public int besideTheFace(int x, int y, int mouthX, int mouthY, double ratio) {
        double faceWidth = ratio > 1 ? FACE * ratio : FACE;
        double faceHeight = faceWidth / ratio;
        // the mouth is in the lower part of the face
        boolean clear = Math.abs(x - mouthX) >= halfWidth + faceWidth || y - halfHeight >= mouthY + faceHeight * 0.6 || y + halfHeight <= mouthY - faceHeight * 1.6;
        if (clear) {
            return x;
        }
        int left = (int) Math.round(mouthX - faceWidth - halfWidth);
        int right = (int) Math.round(mouthX + faceWidth + halfWidth);
        boolean leftFits = left >= halfWidth;
        boolean rightFits = right <= 1000 - halfWidth;
        if (!leftFits && !rightFits) {
            return x;
        }
        return leftFits && (!rightFits || Math.abs(x - left) <= Math.abs(x - right)) ? left : right;
    }

    /** The widths of the words, of the signs in a script without spaces. */
    private static List<Double> parts(String text, double size) {
        List<Double> parts = new ArrayList<>();
        for (String word : text.strip().split("\\s+")) {
            double width = 0;
            for (int sign : word.codePoints().toArray()) {
                if (sign >= 0x2E80 && !Character.isWhitespace(sign)) {
                    if (width > 0) {
                        parts.add(width);
                        width = 0;
                    }
                    parts.add(size);
                } else {
                    width += size * 0.58;
                }
            }
            if (width > 0) {
                parts.add(width);
            }
        }
        return parts;
    }

    private static List<Double> wrap(List<Double> parts, double width, double size) {
        List<Double> lines = new ArrayList<>();
        double line = 0;
        for (double part : parts) {
            double longer = line == 0 ? part : line + size * 0.3 + part;
            if (line > 0 && longer > width) {
                lines.add(line);
                line = part;
            } else {
                line = longer;
            }
        }
        if (line > 0) {
            lines.add(line);
        }
        return lines;
    }
}
