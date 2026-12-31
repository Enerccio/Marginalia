package com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/** Where the panels of a page go: rows of one wide panel or of two halves, as many as there are panels. */
public final class PageLayout {

    public static final int PAGE_WIDTH = 1800;
    public static final int GAP = 24;
    /** More panels than this have only the usual layouts, or the list would be endless. */
    private static final int MANY = 8;

    /** A panel on the page, in pixels. */
    public record Box(int x, int y, int width, int height) {
    }

    /** The boxes in the order of the panels, and the height of the page. */
    public record Placed(List<Box> boxes, int height) {
    }

    private PageLayout() {
    }

    /** The usual layout: a wide panel opens the page, then pairs; a wide one closes it when one is left over. */
    public static String usual(int panels) {
        if (panels <= 0) {
            return "";
        }
        List<Integer> rows = new ArrayList<>(List.of(1));
        int left = panels - 1;
        for (; left >= 2; left -= 2) {
            rows.add(2);
        }
        if (left == 1) {
            rows.add(1);
        }
        return text(rows);
    }

    /** All layouts for so many panels, the usual one first. */
    public static List<String> options(int panels) {
        List<String> options = new ArrayList<>();
        if (panels <= 0) {
            return options;
        }
        options.add(usual(panels));
        if (panels <= MANY) {
            compose(panels, new ArrayList<>(), options);
        } else {
            options.add(text(java.util.Collections.nCopies(panels, 1)));
        }
        return options.stream().distinct().toList();
    }

    private static void compose(int left, List<Integer> rows, List<String> options) {
        if (left == 0) {
            options.add(text(rows));
            return;
        }
        for (int row = 1; row <= Math.min(2, left); row++) {
            rows.add(row);
            compose(left - row, rows, options);
            rows.removeLast();
        }
    }

    /** The layout when it fits the number of panels, else the usual one. */
    public static String fitting(String layout, int panels) {
        return layout != null && layout.matches("[12](-[12])*") && rows(layout).stream().mapToInt(row -> row).sum() == panels ? layout : usual(panels);
    }

    /** Whether each panel has the whole width. */
    public static List<Boolean> wide(String layout) {
        List<Boolean> wide = new ArrayList<>();
        for (int row : rows(layout)) {
            for (int i = 0; i < row; i++) {
                wide.add(row == 1);
            }
        }
        return wide;
    }

    /**
     * @param wideRatio the height of a wide picture by its width
     * @param halfRatio the same of a half one
     */
    public static Placed place(String layout, double wideRatio, double halfRatio, boolean rightToLeft) {
        List<Box> boxes = new ArrayList<>();
        int full = PAGE_WIDTH - 2 * GAP;
        int half = (PAGE_WIDTH - 3 * GAP) / 2;
        int y = GAP;
        for (int row : rows(layout)) {
            int height;
            if (row == 1) {
                height = (int) Math.round(full * wideRatio);
                boxes.add(new Box(GAP, y, full, height));
            } else {
                height = (int) Math.round(half * halfRatio);
                int right = 2 * GAP + half;
                boxes.add(new Box(rightToLeft ? right : GAP, y, half, height));
                boxes.add(new Box(rightToLeft ? GAP : right, y, half, height));
            }
            y += height + GAP;
        }
        return new Placed(boxes, y);
    }

    private static List<Integer> rows(String layout) {
        return layout == null || layout.isBlank() ? List.of() : Arrays.stream(layout.split("-")).map(Integer::valueOf).toList();
    }

    private static String text(List<Integer> rows) {
        return rows.stream().map(String::valueOf).collect(Collectors.joining("-"));
    }
}
