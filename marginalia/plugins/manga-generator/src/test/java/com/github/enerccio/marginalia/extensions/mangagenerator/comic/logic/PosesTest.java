package com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic;

import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicFigure;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicFigure.Facing;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicFigure.Joint;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.Posture;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.util.List;

import static com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicFigure.Joint.*;
import static org.junit.jupiter.api.Assertions.*;

class PosesTest {

    private static final double RATIO = 1.75;

    private static double length(ComicFigure figure, Joint from, Joint to) {
        return Math.hypot((figure.at(from)[0] - figure.at(to)[0]) * RATIO, figure.at(from)[1] - figure.at(to)[1]);
    }

    @ParameterizedTest
    @EnumSource(Posture.class)
    void noLimbIsLongerThanItIs(Posture posture) {
        for (Facing facing : Facing.values()) {
            ComicFigure figure = Poses.figure("a", posture, facing, 500, 300, 800, RATIO);
            assertTrue(figure.isComplete());
            assertArrayEquals(new int[]{500, 300}, figure.at(NECK));
            String what = posture + " " + facing;
            for (Joint[] arm : new Joint[][]{{RIGHT_SHOULDER, RIGHT_ELBOW, RIGHT_WRIST}, {LEFT_SHOULDER, LEFT_ELBOW, LEFT_WRIST}}) {
                assertTrue(length(figure, arm[0], arm[1]) < 0.2 * 800, what);
                assertTrue(length(figure, arm[1], arm[2]) < 0.18 * 800, what);
            }
            for (Joint[] leg : new Joint[][]{{RIGHT_HIP, RIGHT_KNEE, RIGHT_ANKLE}, {LEFT_HIP, LEFT_KNEE, LEFT_ANKLE}}) {
                assertTrue(length(figure, leg[0], leg[1]) < 0.28 * 800, what);
                assertTrue(length(figure, leg[1], leg[2]) < 0.27 * 800, what);
            }
            assertEquals(800, Poses.height(figure, RATIO), 70, what);
        }
    }

    @Test
    void theRightHandIsOnTheSideWhereItIsSeen() {
        assertTrue(Poses.figure("a", Posture.STANDING, Facing.FRONT, 500, 200, 800, RATIO).at(RIGHT_WRIST)[0] < 500);
        assertTrue(Poses.figure("a", Posture.STANDING, Facing.BACK, 500, 200, 800, RATIO).at(RIGHT_WRIST)[0] > 500);
    }

    @Test
    void aHandIsPutWhereItIsToBe() {
        ComicFigure figure = Poses.figure("a", Posture.STANDING, Facing.RIGHT, 500, 200, 800, RATIO);
        Poses.reach(figure, true, 580, 300, 800, RATIO);
        assertArrayEquals(new int[]{580, 300}, figure.at(RIGHT_WRIST));
        assertEquals(0.17 * 800, length(figure, RIGHT_SHOULDER, RIGHT_ELBOW), 2);
        assertEquals(0.15 * 800, length(figure, RIGHT_ELBOW, RIGHT_WRIST), 2);
        // the elbow hangs under the line from the shoulder to the hand
        assertTrue(figure.at(RIGHT_ELBOW)[1] > 260);

        // out of reach: the arm is stretched towards it
        Poses.reach(figure, false, 990, 208, 800, RATIO);
        assertEquals(0.32 * 800, length(figure, LEFT_SHOULDER, LEFT_WRIST), 5);
        assertEquals(208, figure.at(LEFT_WRIST)[1], 3);
    }

    @Test
    void aFigureIsTurnedAndScaled() {
        ComicFigure figure = Poses.figure("a", Posture.SITTING, Facing.FRONT_RIGHT, 500, 300, 800, RATIO);
        int right = figure.at(RIGHT_KNEE)[0];
        Poses.mirror(figure);
        assertEquals(Facing.FRONT_LEFT, figure.facing);
        assertEquals(1000 - right, figure.at(LEFT_KNEE)[0]);
        double height = Poses.height(figure, RATIO);
        Poses.scale(figure, 0.5);
        assertEquals(height / 2, Poses.height(figure, RATIO), 10);
        assertArrayEquals(new int[]{500, 300}, figure.at(NECK));
    }

    @Test
    void theSketchShowsTheNoseOnlyOfWhoLooksHere() throws Exception {
        ComicFigure front = Poses.figure("a", Posture.STANDING, Facing.FRONT, 250, 300, 600, RATIO);
        ComicFigure back = Poses.figure("b", Posture.STANDING, Facing.BACK, 750, 300, 600, RATIO);
        // the frame cuts it off
        front.at(RIGHT_ANKLE)[1] = 1500;
        BufferedImage image = ImageIO.read(new ByteArrayInputStream(PoseSketch.draw(List.of(front, back), 1400, 800)));
        assertEquals(1400, image.getWidth());
        assertEquals(800, image.getHeight());
        assertEquals(0xffff0000, at(image, front, HEAD));
        assertEquals(0xff000000, at(image, back, HEAD));
        assertEquals(0xffff5500, at(image, back, NECK));
        assertEquals(0xff000000, image.getRGB(5, 5));
    }

    private static int at(BufferedImage image, ComicFigure figure, Joint joint) {
        return image.getRGB(figure.at(joint)[0] * 1400 / 1000, figure.at(joint)[1] * 800 / 1000);
    }

    @Test
    void theMaskHasRoomForThePersonAndLeavesOutOtherFaces() throws Exception {
        ComicFigure person = Poses.figure("a", Posture.STANDING, Facing.FRONT, 500, 250, 700, RATIO);
        ComicFigure near = Poses.figure("b", Posture.STANDING, Facing.FRONT, 560, 400, 700, RATIO);
        BufferedImage mask = ImageIO.read(new ByteArrayInputStream(PersonMask.draw(person, List.of(near), 700, 400)));
        for (Joint joint : Joint.values()) {
            assertEquals(0xffffff, mask.getRGB(person.at(joint)[0] * 700 / 1000, person.at(joint)[1] * 400 / 1000) & 0xffffff, joint.name());
        }
        assertEquals(0, mask.getRGB(near.at(HEAD)[0] * 700 / 1000, near.at(HEAD)[1] * 400 / 1000) & 0xffffff);
        // the body in front is drawn again, far away nothing is
        assertEquals(0xffffff, mask.getRGB(near.at(RIGHT_HIP)[0] * 700 / 1000, near.at(RIGHT_HIP)[1] * 400 / 1000) & 0xffffff);
        assertEquals(0, mask.getRGB(100, 200) & 0xffffff);
        assertEquals(0, mask.getRGB(650, 200) & 0xffffff);
    }

    @Test
    void theMaskHasRoomForTheSeat() throws Exception {
        ComicFigure person = Poses.figure("a", Posture.SITTING, Facing.LEFT, 500, 300, 700, RATIO);
        BufferedImage mask = ImageIO.read(new ByteArrayInputStream(PersonMask.draw(person, List.of(), 700, 400)));
        assertEquals(0xffffff, mask.getRGB(person.at(LEFT_HIP)[0] * 700 / 1000, person.at(LEFT_ANKLE)[1] * 400 / 1000) & 0xffffff);
    }

    @ParameterizedTest
    @EnumSource(Posture.class)
    void onlyWhoStandsIsNotLow(Posture posture) {
        for (Facing facing : Facing.values()) {
            assertEquals(posture != Posture.STANDING && posture != Posture.WALKING, Poses.isLow(Poses.figure("a", posture, facing, 500, 300, 700, RATIO)), posture + " " + facing);
        }
    }

    @Test
    void theStripComesBackToItsPlace() throws Exception {
        ComicFigure person = Poses.figure("a", Posture.STANDING, Facing.FRONT, 250, 250, 700, RATIO);
        byte[] mask = PersonMask.draw(person, List.of(), 1344, 768);
        PictureStrip strip = PictureStrip.around(mask);
        assertTrue(strip.shows(250));
        assertFalse(strip.shows(800));
        BufferedImage back = ImageIO.read(new ByteArrayInputStream(strip.putBack(mask, strip.cut(mask))));
        BufferedImage before = ImageIO.read(new ByteArrayInputStream(mask));
        for (int[] at : new int[][]{{336, 300}, {336, 600}, {60, 300}, {900, 300}}) {
            assertEquals(before.getRGB(at[0], at[1]), back.getRGB(at[0], at[1]));
        }
    }
}
