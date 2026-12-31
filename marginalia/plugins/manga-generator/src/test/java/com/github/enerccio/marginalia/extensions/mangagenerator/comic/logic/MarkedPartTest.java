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
