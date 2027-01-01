package com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic;

import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicFigure;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicFigure.Facing;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicFigure.Joint;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.Posture;

import static com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicFigure.Joint.*;

/**
 * Makes figures with the proportions of a body: from a posture, a direction, a place and a height, and with the hands where they are to be. Models are bad at
 * giving believable joints one by one, and so are people.
 */
public final class Poses {

    /** The parts of the height of a person. */
    private static final double UPPER_ARM = 0.17;
    private static final double FOREARM = 0.15;
    private static final double HEAD_TO_NECK = 0.11;
    private static final double NECK_TO_HIPS = 0.3;

    private Poses() {
    }

    /** Seen from the front, in hundredths of the height from the neck, in the order of {@link Joint}. */
    private static double[][] front(Posture posture) {
        return switch (posture) {
            case STANDING -> points(0, -11, 0, 0, -10, 1, -13, 18, -14, 33, 10, 1, 13, 18, 14, 33, -6, 30, -7, 54, -7, 77, 6, 30, 7, 54, 7, 77);
            case WALKING -> points(0, -11, 0, 0, -10, 1, -13, 18, -13, 30, 10, 1, 13, 18, 14, 33, -6, 30, -6, 53, -5, 70, 6, 30, 7, 54, 6, 77);
            case SITTING -> points(0, -11, 0, 0, -10, 1, -13, 17, -8, 29, 10, 1, 13, 17, 8, 29, -7, 30, -9, 38, -8, 61, 7, 30, 9, 38, 8, 61);
            case KNEELING -> points(0, -11, 0, 0, -10, 1, -13, 18, -9, 31, 10, 1, 13, 18, 9, 31, -6, 30, -8, 53, -7, 57, 6, 30, 8, 53, 7, 57);
            case CROUCHING -> points(0, -11, 0, 0, -10, 2, -15, 15, -9, 26, 10, 2, 15, 15, 9, 26, -7, 27, -13, 20, -9, 42, 7, 27, 13, 20, 9, 42);
            case LYING -> side(posture);
        };
    }

    /** Seen from the side, looking to the right. */
    private static double[][] side(Posture posture) {
        return switch (posture) {
            case STANDING -> points(3, -11, 0, 0, -2, 1, -3, 18, 1, 33, 2, 1, 2, 18, 5, 32, -1, 30, 0, 54, -1, 77, 1, 30, 2, 54, 1, 77);
            case WALKING -> points(3, -11, 0, 0, -2, 1, -9, 16, -5, 30, 2, 1, 7, 17, 17, 28, -1, 30, 7, 53, 8, 76, 1, 30, -2, 54, -14, 73);
            case SITTING -> points(3, -11, 0, 0, -2, 1, -1, 18, 12, 26, 2, 1, 3, 18, 16, 26, -2, 30, 21, 32, 21, 55, 1, 30, 24, 31, 25, 54);
            case KNEELING -> points(3, -11, 0, 0, -2, 1, -2, 18, 6, 31, 2, 1, 3, 18, 10, 30, -1, 30, 3, 54, -19, 57, 1, 30, 6, 53, -16, 57);
            case CROUCHING -> points(8, -8, 0, 0, -1, 2, 8, 16, 21, 21, 2, 1, 12, 14, 25, 18, -18, 24, 5, 21, -8, 40, -16, 25, 8, 20, -5, 40);
            case LYING -> points(-11, -3, 0, 0, 1, -1, 14, 8, 28, 7, 2, 1, 15, 9, 29, 9, 30, 2, 54, 1, 77, 4, 30, 4, 54, 4, 77, 6);
        };
    }

    private static double[][] points(double... values) {
        double[][] points = new double[values.length / 2][];
        for (int i = 0; i < points.length; i++) {
            points[i] = new double[]{values[2 * i] / 100, values[2 * i + 1] / 100};
        }
        return points;
    }

    /**
     * @param x      the base of the neck, in thousandths of the width
     * @param y      and of the height
     * @param height how tall the person would be upright, in thousandths of the height of the picture
     * @param ratio  the width of the picture as a part of its height
     */
    public static ComicFigure figure(String character, Posture posture, Facing facing, double x, double y, double height, double ratio) {
        double[][] front = front(posture);
        double[][] side = side(posture);
        int look = facing.side();
        int[][] joints = new int[Joint.values().length][];
        for (int i = 0; i < joints.length; i++) {
            // who is seen from behind has the right hand on the right
            double fromFront = facing.isAway() ? -front[i][0] : front[i][0];
            double fromSide = look * side[i][0];
            double left = posture == Posture.LYING ? (look < 0 ? -1 : 1) * side[i][0] : facing.isProfile() ? fromSide : look == 0 ? fromFront : 0.7 * fromFront + 0.6 * fromSide;
            double down = facing.isProfile() ? side[i][1] : look == 0 ? front[i][1] : (front[i][1] + side[i][1]) / 2;
            joints[i] = point(x * ratio + left * height, y + down * height, ratio);
        }
        return new ComicFigure(character, facing, joints);
    }

    /** Puts a hand somewhere: the arm bends at the elbow, and it reaches only as far as it is long. */
    public static void reach(ComicFigure figure, boolean right, double x, double y, double height, double ratio) {
        int[] shoulder = figure.at(right ? RIGHT_SHOULDER : LEFT_SHOULDER);
        double fromX = shoulder[0] * ratio;
        double fromY = shoulder[1];
        double dx = x * ratio - fromX;
        double dy = y - fromY;
        double wanted = Math.hypot(dx, dy);
        double upper = UPPER_ARM * height;
        double lower = FOREARM * height;
        if (wanted < 1) {
            return;
        }
        double distance = Math.clamp(wanted, (upper - lower) * 1.5, (upper + lower) * 0.99);
        dx /= wanted;
        dy /= wanted;
        double along = (upper * upper - lower * lower + distance * distance) / (2 * distance);
        double aside = Math.sqrt(Math.max(0, upper * upper - along * along));
        // of the two ways to bend the arm the one with the lower elbow, but not across the chest: seen from the front the elbow is rather on the outside
        double outside = Math.clamp((shoulder[0] - figure.at(NECK)[0]) * ratio / (0.1 * height), -1, 1);
        double sign = dx - dy * outside >= 0 ? 1 : -1;
        figure.joints[(right ? RIGHT_ELBOW : LEFT_ELBOW).ordinal()] = point(fromX + dx * along - dy * aside * sign, fromY + dy * along + dx * aside * sign, ratio);
        figure.joints[(right ? RIGHT_WRIST : LEFT_WRIST).ordinal()] = point(fromX + dx * distance, fromY + dy * distance, ratio);
    }

    /** How tall the person of the figure is, in thousandths of the height of the picture: what the trunk or the head says, whichever is not foreshortened. */
    public static double height(ComicFigure figure, double ratio) {
        int[] neck = figure.at(NECK);
        int[] head = figure.at(HEAD);
        int[] right = figure.at(RIGHT_HIP);
        int[] left = figure.at(LEFT_HIP);
        double toHead = Math.hypot((head[0] - neck[0]) * ratio, head[1] - neck[1]);
        double toHips = Math.hypot(((right[0] + left[0]) / 2d - neck[0]) * ratio, (right[1] + left[1]) / 2d - neck[1]);
        return Math.max(50, Math.max(toHead / HEAD_TO_NECK, toHips / NECK_TO_HIPS));
    }

    /** Whether the person sits, kneels, crouches or lies: the feet are nearer below the hips than legs that stand are long. */
    static boolean isLow(ComicFigure figure) {
        int hips = (figure.at(RIGHT_HIP)[1] + figure.at(LEFT_HIP)[1]) / 2;
        int feet = Math.max(figure.at(RIGHT_ANKLE)[1], figure.at(LEFT_ANKLE)[1]);
        return feet - hips < 1.2 * (hips - figure.at(NECK)[1]) || hips <= figure.at(NECK)[1];
    }

    /** How far the nearest hand of either is from the trunk or a hand of the other, in thousandths of the height of the picture. */
    static double reachOf(ComicFigure one, ComicFigure other, double ratio) {
        return Math.min(fromHands(one, other, ratio), fromHands(other, one, ratio));
    }

    private static double fromHands(ComicFigure one, ComicFigure other, double ratio) {
        double nearest = Double.MAX_VALUE;
        for (Joint hand : new Joint[]{RIGHT_WRIST, LEFT_WRIST}) {
            for (Joint joint : new Joint[]{NECK, RIGHT_SHOULDER, LEFT_SHOULDER, RIGHT_WRIST, LEFT_WRIST, RIGHT_HIP, LEFT_HIP}) {
                int[] from = one.at(hand);
                int[] to = other.at(joint);
                nearest = Math.min(nearest, Math.hypot((from[0] - to[0]) * ratio, from[1] - to[1]));
            }
        }
        return nearest;
    }

    /** Larger or smaller around the neck. */
    public static void scale(ComicFigure figure, double factor) {
        int[] neck = figure.at(NECK).clone();
        for (int[] joint : figure.joints) {
            joint[0] = (int) Math.round(neck[0] + (joint[0] - neck[0]) * factor);
            joint[1] = (int) Math.round(neck[1] + (joint[1] - neck[1]) * factor);
        }
    }

    /** Turns the figure to the other side: the right hand does what the left one did. */
    public static void mirror(ComicFigure figure) {
        int neck = figure.at(NECK)[0];
        int[][] joints = new int[figure.joints.length][];
        for (Joint joint : Joint.values()) {
            int[] from = figure.at(joint);
            joints[joint.opposite().ordinal()] = new int[]{2 * neck - from[0], from[1]};
        }
        figure.joints = joints;
        figure.facing = figure.facing.mirrored();
    }

    private static int[] point(double x, double y, double ratio) {
        return new int[]{(int) Math.round(x / ratio), (int) Math.round(y)};
    }
}
