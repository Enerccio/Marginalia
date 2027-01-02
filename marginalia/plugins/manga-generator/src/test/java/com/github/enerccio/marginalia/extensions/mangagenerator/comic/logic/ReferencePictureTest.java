package com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic;

import org.junit.jupiter.api.Test;

import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class ReferencePictureTest {

    /** Red in the corner at the top left, the rest white. */
    private static byte[] picture(String format, int width, int height) throws Exception {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics = image.createGraphics();
        graphics.setColor(Color.WHITE);
        graphics.fillRect(0, 0, width, height);
        graphics.setColor(Color.RED);
        graphics.fillRect(0, 0, width / 4, height / 4);
        graphics.dispose();
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImageIO.write(image, format, out);
        return out.toByteArray();
    }

    private static byte[] turned(byte[] jpeg, int orientation) {
        byte[] exif = {(byte) 0xFF, (byte) 0xE1, 0, 34, 'E', 'x', 'i', 'f', 0, 0, 'M', 'M', 0, 42, 0, 0, 0, 8, 0, 1, 0x01, 0x12, 0, 3, 0, 0, 0, 1, 0, (byte) orientation, 0, 0, 0, 0, 0, 0};
        byte[] all = Arrays.copyOf(jpeg, jpeg.length + exif.length);
        System.arraycopy(exif, 0, all, 2, exif.length);
        System.arraycopy(jpeg, 2, all, 2 + exif.length, jpeg.length - 2);
        return all;
    }

    private static boolean isRed(BufferedImage image, double x, double y) {
        Color color = new Color(image.getRGB((int) (image.getWidth() * x), (int) (image.getHeight() * y)));
        return color.getRed() > 200 && color.getGreen() < 80;
    }

    @Test
    void aSmallUprightPictureStaysAsItIs() throws Exception {
        byte[] png = picture("png", 400, 300);
        assertSame(png, ReferencePicture.of(png));
        byte[] text = "no picture".getBytes();
        assertSame(text, ReferencePicture.of(text));
    }

    @Test
    void aLargeOneGetsSmaller() throws Exception {
        BufferedImage image = ImageIO.read(new ByteArrayInputStream(ReferencePicture.of(picture("png", 4000, 3000))));
        assertEquals(1536, image.getWidth());
        assertEquals(1152, image.getHeight());
        assertTrue(isRed(image, 0.1, 0.1));
        assertFalse(isRed(image, 0.9, 0.9));
    }

    @Test
    void aPhotoIsTurnedUpright() throws Exception {
        // where the corner of the stored pixels belongs, by the orientation
        double[][] corners = {{0.1, 0.1}, {0.9, 0.1}, {0.9, 0.9}, {0.1, 0.9}, {0.1, 0.1}, {0.9, 0.1}, {0.9, 0.9}, {0.1, 0.9}};
        for (int size : new int[]{400, 4000}) {
            byte[] jpeg = picture("jpg", size, size * 3 / 4);
            for (int orientation = 1; orientation <= 8; orientation++) {
                byte[] photo = turned(jpeg, orientation);
                assertEquals(orientation, ReferencePicture.orientation(photo));
                BufferedImage image = ImageIO.read(new ByteArrayInputStream(ReferencePicture.of(photo)));
                assertEquals(orientation >= 5, image.getHeight() > image.getWidth(), "orientation " + orientation);
                assertTrue(isRed(image, corners[orientation - 1][0], corners[orientation - 1][1]), "orientation " + orientation + " size " + size);
            }
        }
    }
}
