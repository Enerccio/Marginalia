package com.github.enerccio.marginalia.extensions.mangagenerator.comic.model;

import java.util.Arrays;

/** The pose of a character in a panel, as a stick figure. */
public class ComicFigure {

    /** The points of a figure. Left and right are the person's own. The order is the one of {@link #joints}. */
    public enum Joint {
        /** The tip of the nose. */
        HEAD,
        /** The base of the neck, between the shoulders. */
        NECK,
        RIGHT_SHOULDER, RIGHT_ELBOW, RIGHT_WRIST, LEFT_SHOULDER, LEFT_ELBOW, LEFT_WRIST, RIGHT_HIP, RIGHT_KNEE, RIGHT_ANKLE, LEFT_HIP, LEFT_KNEE, LEFT_ANKLE;

        /** The same joint of the other side of the body. */
        public Joint opposite() {
            String name = name();
            return name.startsWith("LEFT_") ? valueOf("RIGHT_" + name.substring(5)) : name.startsWith("RIGHT_") ? valueOf("LEFT_" + name.substring(6)) : this;
        }
    }

    /** Where the face looks: left and right are the sides of the picture, front is towards the viewer. */
    public enum Facing {
        FRONT, FRONT_LEFT, LEFT, BACK_LEFT, BACK, BACK_RIGHT, RIGHT, FRONT_RIGHT;

        /** -1 to the left, 1 to the right, 0 for neither. */
        public int side() {
            return name().endsWith("LEFT") ? -1 : name().endsWith("RIGHT") ? 1 : 0;
        }

        public boolean isAway() {
            return name().startsWith("BACK");
        }

        public boolean isProfile() {
            return this == LEFT || this == RIGHT;
        }

        public Facing mirrored() {
            return side() == 0 ? this : valueOf(side() < 0 ? name().replace("LEFT", "RIGHT") : name().replace("RIGHT", "LEFT"));
        }
    }

    /** The id of the character. */
    public String character;
    public Facing facing = Facing.FRONT;
    /**
     * x and y of each {@link Joint}, in thousandths of the width and of the height of the picture. A joint outside of the picture is negative or over 1000: the
     * frame cuts the person off there.
     */
    public int[][] joints = new int[Joint.values().length][2];

    public ComicFigure() {
    }

    public ComicFigure(String character, Facing facing, int[][] joints) {
        this.character = character;
        this.facing = facing;
        this.joints = joints;
    }

    public int[] at(Joint joint) {
        return joints[joint.ordinal()];
    }

    /** Whether it has all its joints: it may come from a browser. */
    public boolean isComplete() {
        return character != null && facing != null && joints != null && joints.length == Joint.values().length
                && Arrays.stream(joints).allMatch(point -> point != null && point.length == 2);
    }
}
