package com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic;

import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/** A picture of the author as the models get it: upright and not larger than they can use. Photos are large, and many have their rotation only in the EXIF data, which most models ignore. */
public final class ReferencePicture {

    static final int LONGEST_SIDE = 1536;

    private ReferencePicture() {
    }

    /** The picture itself when there is nothing to change or it can't be read. */
    public static byte[] of(byte[] picture) throws IOException {
        BufferedImage image;
        try {
            image = ImageIO.read(new ByteArrayInputStream(picture));
        } catch (IOException e) {
            return picture;
        }
        int orientation = orientation(picture);
        if (image == null || orientation == 1 && Math.max(image.getWidth(), image.getHeight()) <= LONGEST_SIDE) {
            return picture;
        }
        int width = image.getWidth();
        int height = image.getHeight();
        double scale = Math.min(1, (double) LONGEST_SIDE / Math.max(width, height));
        boolean turned = orientation >= 5;
        int newWidth = Math.max(1, (int) Math.round((turned ? height : width) * scale));
        int newHeight = Math.max(1, (int) Math.round((turned ? width : height) * scale));
        // in halves first: a photo that is made much smaller in one step gets jagged
        while (scale < 0.5) {
            image = draw(image, image.getWidth() / 2, image.getHeight() / 2, AffineTransform.getScaleInstance(0.5, 0.5));
            scale *= 2;
        }
        AffineTransform upright = upright(orientation, image.getWidth(), image.getHeight());
        AffineTransform all = AffineTransform.getScaleInstance((double) newWidth / (turned ? image.getHeight() : image.getWidth()),
                (double) newHeight / (turned ? image.getWidth() : image.getHeight()));
        all.concatenate(upright);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImageIO.write(draw(image, newWidth, newHeight, all), "png", out);
        return out.toByteArray();
    }

    private static BufferedImage draw(BufferedImage image, int width, int height, AffineTransform how) {
        BufferedImage drawn = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics = drawn.createGraphics();
        graphics.setColor(Color.WHITE);
        graphics.fillRect(0, 0, width, height);
        graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        graphics.drawImage(image, how, null);
        graphics.dispose();
        return drawn;
    }

    /** From the stored pixels to the upright picture, both with their corner at 0, 0. */
    private static AffineTransform upright(int orientation, int width, int height) {
        return switch (orientation) {
            case 2 -> new AffineTransform(-1, 0, 0, 1, width, 0);
            case 3 -> new AffineTransform(-1, 0, 0, -1, width, height);
            case 4 -> new AffineTransform(1, 0, 0, -1, 0, height);
            case 5 -> new AffineTransform(0, 1, 1, 0, 0, 0);
            case 6 -> new AffineTransform(0, 1, -1, 0, height, 0);
            case 7 -> new AffineTransform(0, -1, -1, 0, height, width);
            case 8 -> new AffineTransform(0, -1, 1, 0, 0, width);
            default -> new AffineTransform();
        };
    }

    /** The EXIF orientation of a JPEG, 1 (upright) when it has none. */
    static int orientation(byte[] picture) {
        try {
            ByteBuffer data = ByteBuffer.wrap(picture);
            if (data.getShort(0) != (short) 0xFFD8) {
                return 1;
            }
            int at = 2;
            while ((data.get(at) & 0xFF) == 0xFF && (data.get(at + 1) & 0xFF) != 0xDA) {
                int length = data.getShort(at + 2) & 0xFFFF;
                // "Exif"
                if ((data.get(at + 1) & 0xFF) == 0xE1 && data.getInt(at + 4) == 0x45786966) {
                    return orientation(data, at + 10);
                }
                at += 2 + length;
            }
        } catch (IndexOutOfBoundsException e) {
            // cut off: as if it had none
        }
        return 1;
    }

    private static int orientation(ByteBuffer data, int tiff) {
        // "II" or "MM"
        data.order(data.get(tiff) == 'I' ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);
        int directory = tiff + data.getInt(tiff + 4);
        int entries = data.getShort(directory) & 0xFFFF;
        for (int i = 0; i < entries; i++) {
            int entry = directory + 2 + i * 12;
            if (data.getShort(entry) == 0x0112) {
                int orientation = data.getShort(entry + 8);
                return orientation >= 1 && orientation <= 8 ? orientation : 1;
            }
        }
        return 1;
    }
}
