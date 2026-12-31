package com.github.enerccio.marginalia.extensions.mangagenerator.comic.service;

import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.PanelOrder;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.Poses;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.*;

import java.util.ArrayList;
import java.util.List;

/** The figures of a panel to begin with: from the answer of the model, or simply everybody standing. */
public final class PosePlanner {

    private static final int STANDING_HEIGHT = 780;
    /** The base of the neck of somebody who stands in the picture as a whole. */
    private static final int STANDING_NECK = 200;

    private PosePlanner() {
    }

    /** The figures the model described; who is missing in the answer stands. */
    public static List<ComicFigure> figures(ComicAnswers.Poses answer, ComicData data, ComicPanel panel, double ratio) {
        List<ComicFigure> figures = standing(data, panel, ratio);
        if (answer.people() == null) {
            return figures;
        }
        for (ComicAnswers.Pose pose : answer.people()) {
            ComicCharacter character = pose == null || pose.name() == null ? null : data.character(pose.name().replaceAll("[\\[\\]]", ""));
            if (character == null || !isPoint(pose.neck())) {
                continue;
            }
            double height = Math.clamp(pose.height(), 100, 6000);
            ComicFigure figure = Poses.figure(character.id, pose.posture() == null ? Posture.STANDING : pose.posture(),
                    pose.facing() == null ? ComicFigure.Facing.FRONT : pose.facing(), across(pose.neck(), ratio), pose.neck().get(1), height, ratio);
            if (isPoint(pose.rightHand())) {
                Poses.reach(figure, true, across(pose.rightHand(), ratio), pose.rightHand().get(1), height, ratio);
            }
            if (isPoint(pose.leftHand())) {
                Poses.reach(figure, false, across(pose.leftHand(), ratio), pose.leftHand().get(1), height, ratio);
            }
            figures.replaceAll(each -> each.character.equals(character.id) ? figure : each);
        }
        return figures;
    }

    /** Everybody of the panel, side by side. */
    public static List<ComicFigure> standing(ComicData data, ComicPanel panel, double ratio) {
        List<ComicCharacter> seen = PanelOrder.seen(data, panel);
        List<ComicFigure> figures = new ArrayList<>();
        for (int i = 0; i < seen.size(); i++) {
            figures.add(Poses.figure(seen.get(i).id, Posture.STANDING, ComicFigure.Facing.FRONT, 1000d * (i + 1) / (seen.size() + 1), STANDING_NECK, STANDING_HEIGHT, ratio));
        }
        return figures;
    }

    /** The model counts in thousandths of the height in both directions. */
    private static double across(List<Integer> point, double ratio) {
        return point.getFirst() / ratio;
    }

    private static boolean isPoint(List<Integer> point) {
        return point != null && point.size() == 2 && point.getFirst() != null && point.get(1) != null;
    }
}
