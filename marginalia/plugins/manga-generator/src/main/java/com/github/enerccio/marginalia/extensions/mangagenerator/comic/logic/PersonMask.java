package com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic;

import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicFigure;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicFigure.Joint;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicFigure.Joint.*;

/**
 * The part of a picture a person is added in: the stick figure with a body around it, wide enough for clothes, hair and what the person sits on. It may cover
 * people who are there already, the image model draws them again; only their faces are left out, as a face that is drawn again is another one.
 */
public final class PersonMask {

    /** Parts of the height of the person. */
    private static final double BODY = 0.18;
    private static final double ARM = 0.1;
    private static final double HAND = 0.11;
    private static final double HEAD_SIZE = 0.15;
    /** Smaller than the head: around it would stay a rim of what was behind the head before. */
    private static final double FACE = 0.05;

    private static final List<Joint> TRUNK = List.of(NECK, RIGHT_SHOULDER, LEFT_SHOULDER, RIGHT_HIP, LEFT_HIP, RIGHT_KNEE, LEFT_KNEE, RIGHT_ANKLE, LEFT_ANKLE);
    private static final List<List<Joint>> ARMS = List.of(List.of(RIGHT_SHOULDER, RIGHT_ELBOW), List.of(RIGHT_ELBOW, RIGHT_WRIST), List.of(LEFT_SHOULDER, LEFT_ELBOW),
            List.of(LEFT_ELBOW, LEFT_WRIST));

    private PersonMask() {
    }

    /**
     * @param others the figures of the people who are in the picture already
     * @return a PNG, white where the person is drawn, black elsewhere
     */
    public static byte[] draw(ComicFigure person, List<ComicFigure> others, int width, int height) throws IOException {
        double size = Poses.height(person, (double) width / height) * height / 1000;
        List<double[]> body = new ArrayList<>(TRUNK.stream().map(joint -> at(person, joint, width, height)).toList());
        // down to the ground under the hips: there is the seat of somebody who sits
        body.add(new double[]{at(person, RIGHT_HIP, width, height)[0], at(person, RIGHT_ANKLE, width, height)[1]});
        body.add(new double[]{at(person, LEFT_HIP, width, height)[0], at(person, LEFT_ANKLE, width, height)[1]});
        List<double[]> hull = hull(body);
        double[] head = head(person, width, height);
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (isPerson(person, hull, head, size, x, y, width, height) && !isFace(person, others, size, x, y, width, height)) {
                    image.setRGB(x, y, 0xffffff);
                }
            }
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImageIO.write(image, "png", out);
        return out.toByteArray();
    }

    private static boolean isPerson(ComicFigure person, List<double[]> hull, double[] head, double size, int x, int y, int width, int height) {
        if (Math.hypot(x - head[0], y - head[1]) <= HEAD_SIZE * size || toHull(hull, x, y) <= BODY * size) {
            return true;
        }
        return ARMS.stream().anyMatch(arm -> toLine(at(person, arm.getFirst(), width, height), at(person, arm.getLast(), width, height), x, y) <= ARM * size) || isHand(person, size, x, y, width, height);
    }

    private static boolean isHand(ComicFigure person, double size, int x, int y, int width, int height) {
        return List.of(RIGHT_WRIST, LEFT_WRIST).stream().map(joint -> at(person, joint, width, height)).anyMatch(hand -> Math.hypot(x - hand[0], y - hand[1]) <= HAND * size);
    }

    /** The face of somebody else, unless the new person's face or hand is there. */
    private static boolean isFace(ComicFigure person, List<ComicFigure> others, double size, int x, int y, int width, int height) {
        double[] own = head(person, width, height);
        if (Math.hypot(x - own[0], y - own[1]) <= FACE * size || isHand(person, 0.7 * size, x, y, width, height)) {
            return false;
        }
        return others.stream().anyMatch(other -> {
            double[] head = head(other, width, height);
            return Math.hypot(x - head[0], y - head[1]) <= FACE * Poses.height(other, (double) width / height) * height / 1000;
        });
    }

    /** The middle of the head: the figure has only the nose and the neck. */
    private static double[] head(ComicFigure figure, int width, int height) {
        double[] nose = at(figure, HEAD, width, height);
        double[] neck = at(figure, NECK, width, height);
        return new double[]{nose[0] + 0.15 * (nose[0] - neck[0]), nose[1] + 0.15 * (nose[1] - neck[1])};
    }

    private static double[] at(ComicFigure figure, Joint joint, int width, int height) {
        int[] at = figure.at(joint);
        return new double[]{at[0] * width / 1000d, at[1] * height / 1000d};
    }

    /** The convex outline of the points. */
    private static List<double[]> hull(List<double[]> points) {
        List<double[]> sorted = points.stream().sorted(Comparator.<double[]>comparingDouble(point -> point[0]).thenComparingDouble(point -> point[1])).toList();
        List<double[]> hull = new ArrayList<>(half(sorted));
        hull.addAll(half(sorted.reversed()));
        return hull;
    }

    private static List<double[]> half(List<double[]> sorted) {
        List<double[]> half = new ArrayList<>();
        for (double[] point : sorted) {
            while (half.size() > 1 && cross(half.get(half.size() - 2), half.getLast(), point) <= 0) {
                half.removeLast();
            }
            half.add(point);
        }
        half.removeLast();
        return half;
    }

    private static double cross(double[] from, double[] to, double[] point) {
        return (to[0] - from[0]) * (point[1] - from[1]) - (to[1] - from[1]) * (point[0] - from[0]);
    }

    /** How far the point is from the outline; 0 inside. */
    private static double toHull(List<double[]> hull, int x, int y) {
        boolean inside = true;
        double nearest = Double.MAX_VALUE;
        for (int i = 0; i < hull.size(); i++) {
            double[] from = hull.get(i);
            double[] to = hull.get((i + 1) % hull.size());
            inside &= cross(from, to, new double[]{x, y}) >= 0;
            nearest = Math.min(nearest, toLine(from, to, x, y));
        }
        return inside ? 0 : nearest;
    }

    private static double toLine(double[] from, double[] to, int x, int y) {
        double dx = to[0] - from[0];
        double dy = to[1] - from[1];
        double length = dx * dx + dy * dy;
        double along = length == 0 ? 0 : Math.clamp(((x - from[0]) * dx + (y - from[1]) * dy) / length, 0, 1);
        return Math.hypot(x - from[0] - along * dx, y - from[1] - along * dy);
    }
}
