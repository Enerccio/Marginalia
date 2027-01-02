package com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic;

import javax.imageio.ImageIO;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/** The size a sheet is corrected in: an uploaded one can have any size and shape, and an image model draws only some. */
public record SheetSize(int width, int height) {

    private static final int STEP = 16;

    /** The shape of the picture with about as many pixels as {@code usual}, which is also the size of a picture that can't be read. */
    public static SheetSize of(byte[] picture, SheetSize usual) {
        BufferedImage image = read(picture);
        if (image == null) {
            return usual;
        }
        int width = image.getWidth();
        int height = image.getHeight();
        long pixels = (long) usual.width * usual.height;
        if (width % STEP == 0 && height % STEP == 0 && (long) width * height <= pixels && (long) width * height * 3 >= pixels) {
            return new SheetSize(width, height);
        }
        double scale = Math.sqrt((double) pixels / ((double) width * height));
        return new SheetSize(rounded(width * scale), rounded(height * scale));
    }

    private static int rounded(double size) {
        return Math.max(4 * STEP, (int) Math.round(size / STEP) * STEP);
    }

    /** The picture in this size; itself when it has it or can't be read. */
    public byte[] fit(byte[] picture) throws IOException {
        BufferedImage image = read(picture);
        if (image == null || image.getWidth() == width && image.getHeight() == height) {
            return picture;
        }
        BufferedImage sized = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics = sized.createGraphics();
        graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        graphics.drawImage(image, 0, 0, width, height, java.awt.Color.WHITE, null);
        graphics.dispose();
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImageIO.write(sized, "png", out);
        return out.toByteArray();
    }

    private static BufferedImage read(byte[] picture) {
        try {
            return ImageIO.read(new ByteArrayInputStream(picture));
        } catch (IOException e) {
            return null;
        }
    }
}
