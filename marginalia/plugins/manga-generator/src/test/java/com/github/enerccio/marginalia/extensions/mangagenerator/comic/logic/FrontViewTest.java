package com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic;

import org.junit.jupiter.api.Test;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class FrontViewTest {

    private static byte[] sheet(Color background, int... figures) throws IOException {
        BufferedImage image = new BufferedImage(1000, 800, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics = image.createGraphics();
        graphics.setColor(background);
        graphics.fillRect(0, 0, 1000, 800);
        graphics.setColor(Color.BLUE);
        for (int i = 0; i < figures.length; i += 2) {
            graphics.fillRect(figures[i], 50, figures[i + 1], 700);
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImageIO.write(image, "png", out);
        return out.toByteArray();
    }

    @Test
    void theFirstOfSeveralFiguresIsCutOut() throws IOException {
        BufferedImage front = ImageIO.read(new ByteArrayInputStream(FrontView.of(sheet(Color.WHITE, 100, 200, 400, 150, 600, 150))));
        assertEquals(800, front.getHeight());
        assertEquals(239, front.getWidth());
        assertEquals(Color.BLUE.getRGB(), front.getRGB(120, 400));
    }

    @Test
    void nothingOfAFigureCloseByIsInThePicture() throws IOException {
        BufferedImage front = ImageIO.read(new ByteArrayInputStream(FrontView.of(sheet(Color.WHITE, 100, 200, 315, 150))));
        assertEquals(Color.WHITE.getRGB(), front.getRGB(front.getWidth() - 1, 400));
    }

    @Test
    void aFigureWithoutLegsIsNotTheFrontView() throws IOException {
        BufferedImage image = ImageIO.read(new ByteArrayInputStream(sheet(Color.WHITE, 400, 200, 700, 150)));
        Graphics2D graphics = image.createGraphics();
        graphics.setColor(Color.RED);
        graphics.fillRect(100, 50, 200, 400);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImageIO.write(image, "png", out);
        BufferedImage front = ImageIO.read(new ByteArrayInputStream(FrontView.of(out.toByteArray())));
        assertEquals(Color.WHITE.getRGB(), front.getRGB(0, 100));
        assertEquals(Color.BLUE.getRGB(), front.getRGB(120, 600));
    }

    @Test
    void aSpeckBeforeTheFigureIsNoFigure() throws IOException {
        BufferedImage front = ImageIO.read(new ByteArrayInputStream(FrontView.of(sheet(Color.WHITE, 10, 8, 100, 200, 400, 150))));
        assertEquals(Color.BLUE.getRGB(), front.getRGB(120, 400));
    }

    @Test
    void aPictureThatCanNotBeCutStaysAsItIs() throws IOException {
        byte[] one = sheet(Color.WHITE, 300, 300);
        assertSame(one, FrontView.of(one));
        byte[] noPicture = "text".getBytes(StandardCharsets.UTF_8);
        assertSame(noPicture, FrontView.of(noPicture));
    }
}
