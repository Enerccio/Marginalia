package com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic;

import org.junit.jupiter.api.Test;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class MarkedPartTest {

    private static byte[] picture(int width, int height, Color colour, Rectangle white) throws IOException {
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics = image.createGraphics();
        graphics.setColor(colour);
        graphics.fillRect(0, 0, width, height);
        if (white != null) {
            graphics.setColor(Color.WHITE);
            graphics.fill(white);
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImageIO.write(image, "png", out);
        return out.toByteArray();
    }

    @Test
    void theModelIsToldWhereTheMarksAre() throws IOException {
        assertEquals("In the upper left part of the picture: ", where(5, 5, 60, 60));
        assertEquals("In the lower right part of the picture: ", where(230, 150, 60, 40));
        assertEquals("In the right part of the picture: ", where(230, 80, 60, 40));
        assertEquals("In the upper middle of the picture: ", where(120, 5, 60, 40));
        assertEquals("In the middle of the picture: ", where(120, 80, 60, 40));
        // a railing over the whole width, a mast, and nearly everything
        assertEquals("In the lower part of the picture: ", where(5, 150, 290, 40));
        assertEquals("Halfway up the picture: ", where(5, 80, 290, 40));
        assertEquals("In the left part of the picture: ", where(5, 5, 40, 190));
        assertEquals("In the middle of the picture, from top to bottom: ", where(130, 5, 40, 190));
        assertEquals("", where(5, 5, 290, 190));
        assertEquals("", where(0, 0, 0, 0));
        assertEquals("", MarkedPart.where(null));
        assertEquals("", MarkedPart.where(new byte[]{1}));
    }

    private static String where(int x, int y, int width, int height) throws IOException {
        BufferedImage marks = new BufferedImage(300, 200, BufferedImage.TYPE_INT_RGB);
        java.awt.Graphics2D graphics = marks.createGraphics();
        graphics.setColor(Color.WHITE);
        graphics.fillRect(x, y, width, height);
        graphics.dispose();
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        ImageIO.write(marks, "png", out);
        return MarkedPart.where(out.toByteArray());
    }

    @Test
    void onlyTheMarkedPartIsTaken() throws IOException {
        byte[] mask = picture(500, 300, Color.BLACK, new Rectangle(100, 100, 100, 100));
        // the drawn one may have another size
        BufferedImage result = ImageIO.read(new ByteArrayInputStream(MarkedPart.paste(picture(500, 300, Color.RED, null), picture(512, 320, Color.BLUE, null), mask)));
        assertEquals(500, result.getWidth());
        assertEquals(300, result.getHeight());
        assertEquals(Color.BLUE.getRGB(), result.getRGB(150, 150));
        assertEquals(Color.RED.getRGB(), result.getRGB(80, 150));
        assertEquals(Color.RED.getRGB(), result.getRGB(499, 299));
        for (int i = 0; i < 500 * 300; i++) {
            if (!new Rectangle(100, 100, 100, 100).contains(i % 500, i / 500)) {
                assertEquals(Color.RED.getRGB(), result.getRGB(i % 500, i / 500));
            }
        }
        // the edge is soft on the inside
        int edge = result.getRGB(102, 150);
        assertNotEquals(Color.BLUE.getRGB(), edge);
        assertNotEquals(Color.RED.getRGB(), edge);
    }

    @Test
    void aPictureThatCanNotBeReadIsAnError() {
        assertThrows(IOException.class, () -> MarkedPart.paste(new byte[]{1}, new byte[]{2}, new byte[]{3}));
    }
}
