package com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic;

import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicFigure;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicFigure.Joint;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

import static com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicFigure.Joint.*;

/**
 * Draws the stick figures of a panel for the image model, in the colours of OpenPose: image editing models know this kind of picture, and each colour tells them
 * which limb it is. Drawn point by point, without the graphics of the desktop.
 */
public final class PoseSketch {

    /** Half the width of a limb, as a part of the height of the picture. */
    private static final double LIMB = 0.009;
    private static final double DOT = 1.4;

    private record Bone(Joint from, Joint to, int colour) {
    }

    private static final List<Bone> BONES = List.of(new Bone(NECK, RIGHT_SHOULDER, 0x990000), new Bone(NECK, LEFT_SHOULDER, 0x993300),
            new Bone(RIGHT_SHOULDER, RIGHT_ELBOW, 0x996600), new Bone(RIGHT_ELBOW, RIGHT_WRIST, 0x999900),
            new Bone(LEFT_SHOULDER, LEFT_ELBOW, 0x669900), new Bone(LEFT_ELBOW, LEFT_WRIST, 0x339900),
            new Bone(NECK, RIGHT_HIP, 0x009900), new Bone(RIGHT_HIP, RIGHT_KNEE, 0x009933), new Bone(RIGHT_KNEE, RIGHT_ANKLE, 0x009966),
            new Bone(NECK, LEFT_HIP, 0x009999), new Bone(LEFT_HIP, LEFT_KNEE, 0x006699), new Bone(LEFT_KNEE, LEFT_ANKLE, 0x003399),
            new Bone(NECK, HEAD, 0x000099));

    /** The dot of each joint, in the order of {@link Joint}. */
    private static final int[] DOTS = {0xff0000, 0xff5500, 0xffaa00, 0xffff00, 0xaaff00, 0x55ff00, 0x00ff00, 0x00ff55, 0x00ffaa, 0x00ffff, 0x00aaff, 0x0055ff, 0x0000ff, 0x5500ff};
    private static final int EYE = 0xff00ff;
    private static final int EYE_LINE = 0x330099;
    private static final int EAR = 0xff00aa;
    private static final int EAR_LINE = 0x990099;

    private final BufferedImage image;
    private final double thick;

    private PoseSketch(int width, int height) {
        image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        thick = Math.max(3, height * LIMB);
    }

    /** @return a PNG, black but for the figures */
    public static byte[] draw(List<ComicFigure> figures, int width, int height) throws IOException {
        PoseSketch sketch = new PoseSketch(width, height);
        figures.forEach(sketch::draw);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImageIO.write(sketch.image, "png", out);
        return out.toByteArray();
    }

    private void draw(ComicFigure figure) {
        // of somebody who looks away the nose is not seen, and the model turns them to the viewer when it is there
        boolean nose = !figure.facing.isAway();
        for (Bone bone : BONES) {
            if (bone.to == HEAD && !nose) {
                continue;
            }
            line(place(figure, bone.from), place(figure, bone.to), thick, bone.colour);
        }
        face(figure);
        for (Joint joint : Joint.values()) {
            if (joint == HEAD && !nose) {
                continue;
            }
            double[] at = place(figure, joint);
            line(at, at, thick * DOT, DOTS[joint.ordinal()]);
        }
    }

    /** The eyes and ears tell where the person looks: which of them are seen follows from the direction. */
    private void face(ComicFigure figure) {
        double[] nose = place(figure, HEAD);
        double[] neck = place(figure, NECK);
        double size = Math.hypot(nose[0] - neck[0], nose[1] - neck[1]);
        int side = figure.facing.side();
        if (figure.facing.isAway()) {
            for (int ear : side == 0 ? new int[]{-1, 1} : new int[]{-side}) {
                feature(neck, nose, ear * 0.42, -0.1, size, EAR, EAR_LINE);
            }
        } else if (side == 0) {
            for (int each : new int[]{-1, 1}) {
                feature(feature(nose, nose, each * 0.18, -0.2, size, EYE, EYE_LINE), nose, each * 0.42, -0.1, size, EAR, EAR_LINE);
            }
        } else if (figure.facing.isProfile()) {
            feature(feature(nose, nose, -side * 0.08, -0.2, size, EYE, EYE_LINE), nose, -side * 0.55, -0.08, size, EAR, EAR_LINE);
        } else {
            feature(nose, nose, side * 0.2, -0.2, size, EYE, EYE_LINE);
            feature(feature(nose, nose, -side * 0.12, -0.2, size, EYE, EYE_LINE), nose, -side * 0.5, -0.08, size, EAR, EAR_LINE);
        }
    }

    /** A dot beside the nose with a line to it. @return where it is */
    private double[] feature(double[] from, double[] nose, double x, double y, double size, int dot, int line) {
        double[] at = {nose[0] + x * size, nose[1] + y * size};
        line(from, at, thick, line);
        line(at, at, thick, dot);
        return at;
    }

    private double[] place(ComicFigure figure, Joint joint) {
        int[] at = figure.at(joint);
        return new double[]{at[0] * image.getWidth() / 1000d, at[1] * image.getHeight() / 1000d};
    }

    /** A line with round ends; from a point to itself it is a dot. */
    private void line(double[] from, double[] to, double radius, int colour) {
        int left = (int) Math.max(0, Math.min(from[0], to[0]) - radius);
        int right = (int) Math.min(image.getWidth() - 1, Math.max(from[0], to[0]) + radius + 1);
        int top = (int) Math.max(0, Math.min(from[1], to[1]) - radius);
        int bottom = (int) Math.min(image.getHeight() - 1, Math.max(from[1], to[1]) + radius + 1);
        double dx = to[0] - from[0];
        double dy = to[1] - from[1];
        double length = dx * dx + dy * dy;
        for (int y = top; y <= bottom; y++) {
            for (int x = left; x <= right; x++) {
                double along = length == 0 ? 0 : Math.clamp(((x - from[0]) * dx + (y - from[1]) * dy) / length, 0, 1);
                if (Math.hypot(x - from[0] - along * dx, y - from[1] - along * dy) <= radius) {
                    image.setRGB(x, y, colour);
                }
            }
        }
    }
}
