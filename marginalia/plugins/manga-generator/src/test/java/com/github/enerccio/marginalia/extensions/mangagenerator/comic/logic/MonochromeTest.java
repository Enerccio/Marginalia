package com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic;

import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicOutfit;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicPanel;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.PanelText;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.TextKind;
import org.junit.jupiter.api.Test;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.Set;
import java.util.TreeSet;

import static org.junit.jupiter.api.Assertions.*;

class MonochromeTest {

    /** From black to the colour, from left to right. */
    private static byte[] ramp(int red, int green, int blue) throws Exception {
        BufferedImage image = new BufferedImage(256, 64, BufferedImage.TYPE_INT_RGB);
        for (int x = 0; x < 256; x++) {
            for (int y = 0; y < 64; y++) {
                image.setRGB(x, y, red * x / 255 << 16 | green * x / 255 << 8 | blue * x / 255);
            }
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImageIO.write(image, "png", out);
        return out.toByteArray();
    }

    private static BufferedImage converted(Monochrome settings, byte[] picture) throws Exception {
        BufferedImage image = ImageIO.read(new ByteArrayInputStream(settings.convert(picture)));
        for (int x = 0; x < image.getWidth(); x++) {
            int rgb = image.getRGB(x, 5);
            assertTrue((rgb >> 16 & 0xFF) == (rgb & 0xFF) && (rgb >> 8 & 0xFF) == (rgb & 0xFF));
        }
        return image;
    }

    private static Set<Integer> shades(BufferedImage image) {
        Set<Integer> shades = new TreeSet<>();
        for (int x = 0; x < image.getWidth(); x++) {
            shades.add(image.getRGB(x, 5) & 0xFF);
        }
        return shades;
    }

    /** How light the columns are on average. */
    private static double light(BufferedImage image, int from, int to) {
        double sum = 0;
        for (int x = from; x < to; x++) {
            for (int y = 0; y < image.getHeight(); y++) {
                sum += image.getRGB(x, y) & 0xFF;
            }
        }
        return sum / (to - from) / image.getHeight();
    }

    @Test
    void greyStaysAsItIsAndTwiceIsTheSame() throws Exception {
        byte[] once = new Monochrome().convert(ramp(255, 255, 255));
        BufferedImage image = converted(new Monochrome(), once);
        assertEquals(128, image.getRGB(128, 5) & 0xFF);
        assertEquals(256, shades(image).size());
    }

    @Test
    void coloursGetTheirLightness() throws Exception {
        assertTrue((converted(new Monochrome(), ramp(0, 255, 0)).getRGB(255, 5) & 0xFF) > (converted(new Monochrome(), ramp(0, 0, 255)).getRGB(255, 5) & 0xFF));
    }

    @Test
    void flatHasAsManyShadesAsAskedFor() throws Exception {
        Monochrome flat = new Monochrome();
        flat.look = Monochrome.Look.FLAT;
        flat.shades = 4;
        assertEquals(Set.of(0, 85, 170, 255), shades(converted(flat, ramp(255, 255, 255))));
    }

    @Test
    void dotsKeepTheLightnessInkAndPaper() throws Exception {
        Monochrome tones = new Monochrome();
        tones.look = Monochrome.Look.TONES;
        BufferedImage image = converted(tones, ramp(255, 255, 255));
        assertEquals(0, light(image, 0, 28), 0.01);
        assertEquals(255, light(image, 240, 256), 0.01);
        double dark = light(image, 75, 110);
        double middle = light(image, 130, 165);
        double pale = light(image, 185, 220);
        assertTrue(dark < middle - 20 && middle < pale - 20, dark + " " + middle + " " + pale);
    }

    @Test
    void brightnessAndContrast() throws Exception {
        Monochrome settings = new Monochrome();
        settings.brightness = 50;
        assertEquals(192, converted(settings, ramp(255, 255, 255)).getRGB(128, 5) & 0xFF, 1);
        settings.brightness = 0;
        settings.contrast = 100;
        BufferedImage hard = converted(settings, ramp(255, 255, 255));
        assertEquals(0, hard.getRGB(80, 5) & 0xFF);
        assertEquals(255, hard.getRGB(180, 5) & 0xFF);
    }

    @Test
    void whatIsNoPictureIsNotConverted() throws Exception {
        assertNull(new Monochrome().convert(new byte[]{1, 2, 3}));
    }

    @Test
    void aPanelKeepsItsBubblesAndItsState() {
        ComicPanel panel = new ComicPanel();
        panel.picture = "colour";
        panel.good = true;
        panel.texts.add(new PanelText(TextKind.SPEECH, "Ann", "Hi"));
        panel.texts.getFirst().x = 5;
        panel.recolour("grey");
        assertEquals("grey", panel.picture);
        assertEquals("colour", panel.previous);
        assertTrue(panel.good);
        assertEquals(5, panel.texts.getFirst().x);
        panel.goBack();
        assertEquals("colour", panel.picture);
        assertEquals("grey", panel.previous);
        assertTrue(panel.good);
        assertEquals(5, panel.texts.getFirst().x);
        // another drawing: nothing is known about it
        panel.newPicture("other");
        panel.goBack();
        assertEquals("colour", panel.picture);
        assertFalse(panel.good);
        assertNull(panel.texts.getFirst().x);
    }

    @Test
    void aSheetKeepsItsStateToo() {
        ComicOutfit outfit = new ComicOutfit();
        outfit.replace(false, "colour");
        outfit.sheetState.good = true;
        outfit.recolour(false, "grey");
        assertEquals("grey", outfit.sheet);
        outfit.goBack(false);
        assertEquals("colour", outfit.sheet);
        assertTrue(outfit.sheetState.good);
        outfit.replace(false, "other");
        outfit.goBack(false);
        assertEquals("colour", outfit.sheet);
        assertFalse(outfit.sheetState.good);
    }
}
