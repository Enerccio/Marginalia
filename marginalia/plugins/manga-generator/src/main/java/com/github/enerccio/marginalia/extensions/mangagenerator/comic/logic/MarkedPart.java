package com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/** Puts only the marked part of a new picture into the old one: whatever the image model did with the rest, it stays as it was. */
public final class MarkedPart {

    /** The softened edge, as a part of the width of the picture. */
    private static final double EDGE = 0.006;

    private MarkedPart() {
    }

    /**
     * @param mask white where the new picture is taken, black elsewhere
     * @return a PNG of the size of the old picture
     */
    public static byte[] paste(byte[] old, byte[] drawn, byte[] mask) throws IOException {
        BufferedImage picture = read(old);
        int width = picture.getWidth();
        int height = picture.getHeight();
        BufferedImage part = sized(read(drawn), width, height);
        BufferedImage marks = sized(read(mask), width, height);
        int[] weights = new int[width * height];
        for (int i = 0; i < weights.length; i++) {
            weights[i] = marks.getRGB(i % width, i / width) & 255;
        }
        int radius = Math.max(1, (int) Math.round(width * EDGE));
        // twice in both directions: a soft edge without corners
        for (int i = 0; i < 2; i++) {
            weights = blurred(weights, width, height, radius, 1, width);
            weights = blurred(weights, height, width, radius, width, 1);
        }
        BufferedImage result = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        for (int i = 0; i < weights.length; i++) {
            int x = i % width;
            int y = i / width;
            // the edge is soft on the inside only: what is not marked stays as it is to the pixel
            int weight = (marks.getRGB(x, y) & 255) < 128 ? 0 : Math.max(0, 2 * weights[i] - 255);
            result.setRGB(x, y, mixed(picture.getRGB(x, y), part.getRGB(x, y), weight));
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImageIO.write(result, "png", out);
        return out.toByteArray();
    }

    /** The mean over the neighbours in one direction; {@code step} leads to the next value of a line, {@code nextLine} to the next line. */
    private static int[] blurred(int[] values, int length, int lines, int radius, int step, int nextLine) {
        int[] result = new int[values.length];
        for (int line = 0; line < lines; line++) {
            int start = line * nextLine;
            for (int at = 0; at < length; at++) {
                int sum = 0;
                for (int i = -radius; i <= radius; i++) {
                    sum += values[start + Math.clamp(at + i, 0, length - 1) * step];
                }
                result[start + at * step] = sum / (2 * radius + 1);
            }
        }
        return result;
    }

    private static int mixed(int old, int drawn, int weight) {
        int result = 0;
        for (int shift = 0; shift <= 16; shift += 8) {
            result |= ((old >> shift & 255) * (255 - weight) + (drawn >> shift & 255) * weight) / 255 << shift;
        }
        return result;
    }

    private static BufferedImage read(byte[] picture) throws IOException {
        BufferedImage image = ImageIO.read(new ByteArrayInputStream(picture));
        if (image == null) {
            throw new IOException("The picture can't be read");
        }
        return image;
    }

    private static BufferedImage sized(BufferedImage image, int width, int height) {
        if (image.getWidth() == width && image.getHeight() == height) {
            return image;
        }
        BufferedImage result = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics = result.createGraphics();
        graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        graphics.drawImage(image, 0, 0, width, height, null);
        graphics.dispose();
        return result;
    }
}
