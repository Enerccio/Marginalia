package com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * The first whole figure of a character sheet, its front view. A sheet shows a person from several sides, and the model of the panels draws everybody it sees:
 * with the whole sheet the same person can be in the panel twice.
 */
public final class FrontView {

    /** How much a colour differs from the background, summed over its three parts, to be a part of a figure. */
    private static final int DIFFERENT = 60;
    /** Parts of the width of the picture: the empty columns between two figures, and the least width of a figure. */
    private static final double GAP = 0.008;
    private static final double FIGURE = 0.05;
    private static final double MARGIN = 0.02;
    /** A figure much lower than the highest one is only a part of a person: a head, or a jacket without the legs. */
    private static final double WHOLE = 0.85;

    /** The columns of something on the sheet, and how high it is. */
    private record Figure(int left, int right, int height) {
    }

    private FrontView() {
    }

    /** @return a PNG with the figure, or the sheet itself when it has only one, no plain background, or a format that can't be read */
    public static byte[] of(byte[] sheet) {
        try {
            BufferedImage image = ImageIO.read(new ByteArrayInputStream(sheet));
            if (image == null) {
                return sheet;
            }
            List<Figure> all = figures(image);
            List<Figure> figures = all.stream().filter(figure -> figure.right - figure.left >= image.getWidth() * FIGURE).toList();
            if (figures.size() < 2) {
                return sheet;
            }
            int highest = figures.stream().mapToInt(Figure::height).max().orElseThrow();
            Figure front = figures.stream().filter(figure -> figure.height >= highest * WHOLE).findFirst().orElseThrow();
            int margin = (int) (image.getWidth() * MARGIN);
            int left = Math.max(0, front.left - margin);
            int right = Math.min(image.getWidth(), front.right + margin);
            // half of the gap at most: nothing of the figures beside it
            int at = all.indexOf(front);
            if (at > 0) {
                left = Math.max(left, (all.get(at - 1).right + front.left) / 2 + 1);
            }
            if (at < all.size() - 1) {
                right = Math.min(right, (front.right + all.get(at + 1).left) / 2);
            }
            BufferedImage cut = new BufferedImage(right - left, image.getHeight(), BufferedImage.TYPE_INT_RGB);
            for (int y = 0; y < cut.getHeight(); y++) {
                for (int x = 0; x < cut.getWidth(); x++) {
                    cut.setRGB(x, y, image.getRGB(left + x, y));
                }
            }
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            ImageIO.write(cut, "png", out);
            return out.toByteArray();
        } catch (IOException | RuntimeException e) {
            return sheet;
        }
    }

    private static List<Figure> figures(BufferedImage image) {
        int width = image.getWidth();
        int background = image.getRGB(2, 2);
        List<Figure> figures = new ArrayList<>();
        if (isDifferent(image.getRGB(width - 3, 2), background)) {
            return figures;
        }
        int gap = Math.max(2, (int) (width * GAP));
        int start = -1;
        int last = -1;
        int top = 0;
        int bottom = 0;
        for (int x = 0; x <= width; x++) {
            int[] filled = x < width ? filled(image, x, background) : null;
            if (filled != null) {
                if (start < 0) {
                    start = x;
                    top = filled[0];
                    bottom = filled[1];
                }
                last = x;
                top = Math.min(top, filled[0]);
                bottom = Math.max(bottom, filled[1]);
            } else if (start >= 0 && (x - last > gap || x == width)) {
                figures.add(new Figure(start, last, bottom - top));
                start = -1;
            }
        }
        return figures;
    }

    /** The first and the last row of the column that belong to a figure; null when it is empty but for a speck. */
    private static int[] filled(BufferedImage image, int x, int background) {
        int height = image.getHeight();
        int different = 0;
        int first = -1;
        int last = -1;
        for (int y = 0; y < height; y++) {
            if (isDifferent(image.getRGB(x, y), background)) {
                different++;
                first = first < 0 ? y : first;
                last = y;
            }
        }
        return different > height / 200 ? new int[]{first, last} : null;
    }

    private static boolean isDifferent(int one, int other) {
        return Math.abs((one >> 16 & 255) - (other >> 16 & 255)) + Math.abs((one >> 8 & 255) - (other >> 8 & 255)) + Math.abs((one & 255) - (other & 255)) > DIFFERENT;
    }
}
