package com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic;

import javax.imageio.ImageIO;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/**
 * The upright strip of a picture around a marked part. A person is drawn into this strip and not into the whole picture, so that people who are further away are not
 * seen by the image model, which gives the new person their looks. The model scales its references to a million pixels, so the strip is drawn in that size:
 * in a smaller one everything gets too large.
 *
 * @param pictureWidth the width of the whole picture
 * @param from         the first column of the strip in the picture
 * @param width        how many columns of the picture the strip has
 * @param height       the height of the picture
 * @param drawnWidth   the width the strip is drawn in
 * @param drawnHeight  the height the strip is drawn in
 */
public record PictureStrip(int pictureWidth, int from, int width, int height, int drawnWidth, int drawnHeight) {

    private static final double PIXELS = 1024 * 1024;
    /** The image model draws in steps of so many pixels. */
    private static final int STEP = 16;
    /** Of the height of the picture: what is seen beside the marked part on each side, and the least width. */
    private static final double BESIDE = 1 / 12d;
    private static final double LEAST_WIDTH = 2 / 3d;

    /** The strip around what is white in the mask; the whole picture when the part is wide. */
    public static PictureStrip around(byte[] mask) throws IOException {
        BufferedImage marks = read(mask);
        int width = marks.getWidth();
        int height = marks.getHeight();
        int left = width;
        int right = 0;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if ((marks.getRGB(x, y) & 255) > 127) {
                    left = Math.min(left, x);
                    right = Math.max(right, x);
                }
            }
        }
        int strip = STEP * (int) Math.ceil(Math.max(right - left + 2 * BESIDE * height, LEAST_WIDTH * height) / STEP);
        if (left > right || strip >= 0.9 * width) {
            return new PictureStrip(width, 0, width, height, width, height);
        }
        double scale = Math.sqrt(PIXELS / (strip * height));
        return new PictureStrip(width, Math.clamp((left + right) / 2 - strip / 2, 0, width - strip), strip, height,
                STEP * (int) Math.round(strip * scale / STEP), STEP * (int) Math.round(height * scale / STEP));
    }

    /** Whether the strip has this place of the picture, in thousandths of its width. */
    public boolean shows(int x) {
        int column = x * pictureWidth / 1000;
        return column >= from && column < from + width;
    }

    /** The strip of a picture, in the size it is drawn in. */
    public byte[] cut(byte[] picture) throws IOException {
        BufferedImage strip = new BufferedImage(drawnWidth, drawnHeight, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics = smooth(strip);
        // a picture of another size is brought to the one the strip was made for
        double scale = (double) drawnWidth / width;
        graphics.drawImage(read(picture), (int) Math.round(-from * scale), 0, (int) Math.round(pictureWidth * scale), drawnHeight, null);
        graphics.dispose();
        return write(strip);
    }

    /** The picture with the drawn strip in its place. */
    public byte[] putBack(byte[] picture, byte[] drawn) throws IOException {
        BufferedImage result = new BufferedImage(pictureWidth, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics = smooth(result);
        graphics.drawImage(read(picture), 0, 0, pictureWidth, height, null);
        graphics.drawImage(read(drawn), from, 0, width, height, null);
        graphics.dispose();
        return write(result);
    }

    private static Graphics2D smooth(BufferedImage image) {
        Graphics2D graphics = image.createGraphics();
        graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
        return graphics;
    }

    private static BufferedImage read(byte[] picture) throws IOException {
        BufferedImage image = ImageIO.read(new ByteArrayInputStream(picture));
        if (image == null) {
            throw new IOException("The picture can't be read");
        }
        return image;
    }

    private static byte[] write(BufferedImage image) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImageIO.write(image, "png", out);
        return out.toByteArray();
    }
}
