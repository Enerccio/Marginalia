package com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic;

import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/** How a colour picture becomes one without colours. Stored with the book, so that all its pictures can be made the same way. */
public class Monochrome {

    public enum Look {
        /** All shades. */
        GREYS,
        /** Only some shades, like flat areas of ink wash. */
        FLAT,
        /** Black dots on white, as screentone is printed; lines stay solid. */
        TONES,
        /** Black and white only. */
        INK
    }

    public static final int MIN_SHADES = 3;
    public static final int MAX_SHADES = 8;
    public static final int MIN_DOT = 4;
    public static final int MAX_DOT = 16;

    /** Darker is ink and lighter is paper: no dots there. */
    private static final double INK = 30;
    private static final double PAPER = 235;

    public Look look = Look.GREYS;
    /** From -100 to 100. */
    public int brightness;
    /** From -100 to 100. */
    public int contrast;
    /** Black and white included, for {@link Look#FLAT}. */
    public int shades = 4;
    /** The distance of the dots in pixels, for {@link Look#TONES}. */
    public int dot = 7;

    public Monochrome copy() {
        Monochrome copy = new Monochrome();
        copy.look = look == null ? Look.GREYS : look;
        copy.brightness = Math.clamp(brightness, -100, 100);
        copy.contrast = Math.clamp(contrast, -100, 100);
        copy.shades = Math.clamp(shades, MIN_SHADES, MAX_SHADES);
        copy.dot = Math.clamp(dot, MIN_DOT, MAX_DOT);
        return copy;
    }

    /** The picture as a PNG of the same size, null when it can't be read. */
    public byte[] convert(byte[] picture) throws IOException {
        BufferedImage read = ImageIO.read(new ByteArrayInputStream(picture));
        if (read == null) {
            return null;
        }
        Monochrome settings = copy();
        int width = read.getWidth();
        int height = read.getHeight();
        // RGB also for the result: Java reads a grey PNG with another gamma, and the picture would get lighter with every correction
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics = image.createGraphics();
        graphics.drawImage(read, 0, 0, Color.WHITE, null);
        graphics.dispose();
        int[] row = new int[width];
        for (int y = 0; y < height; y++) {
            image.getRGB(0, y, width, 1, row, 0, width);
            for (int x = 0; x < width; x++) {
                int rgb = row[x];
                double grey = 0.299 * (rgb >> 16 & 0xFF) + 0.587 * (rgb >> 8 & 0xFF) + 0.114 * (rgb & 0xFF);
                int shade = Math.clamp(Math.round(settings.shade(grey, x, y)), 0, 255);
                row[x] = shade << 16 | shade << 8 | shade;
            }
            image.setRGB(0, y, width, 1, row, 0, width);
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImageIO.write(image, "png", out);
        return out.toByteArray();
    }

    private double shade(double grey, int x, int y) {
        double steepness = contrast < 0 ? (100 + contrast) / 100.0 : 1 + contrast / 50.0;
        double value = Math.clamp((grey - 128) * steepness + 128 + brightness * 1.28, 0.0, 255.0);
        return switch (look) {
            case GREYS -> value;
            case FLAT -> Math.round(value / 255 * (shades - 1)) * 255.0 / (shades - 1);
            case TONES -> value <= INK ? 0 : value >= PAPER ? 255 : dots((value - INK) / (PAPER - INK), x, y);
            // the edge is a little soft, or the lines get steps
            case INK -> Math.clamp((value - 128) * 6 + 128, 0.0, 255.0);
        };
    }

    /** Rows of dots at 45 degrees that grow with the darkness and join where it is dark. */
    private double dots(double light, int x, int y) {
        double turn = 2 * Math.PI / dot / Math.sqrt(2);
        double spot = (Math.cos((x + y) * turn) + Math.cos((x - y) * turn)) / 4 + 0.5;
        return Math.clamp((light - spot) * dot * 0.6 + 0.5, 0.0, 1.0) * 255;
    }
}
