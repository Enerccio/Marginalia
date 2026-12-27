package com.github.enerccio.marginalia.extensions.storyboard.logic;

import com.github.enerccio.marginalia.extensions.storyboard.model.PartLink;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;

/** Finds the parts of a scene in the story as it is now. */
public final class PartLinks {

    private PartLinks() {
    }

    /** A part of the active branch. */
    public record Part(String uuid, String hash) {
    }

    public enum State {
        /** The part is there with the text it had. */
        SAME,
        /** The part is there, its text was changed. */
        CHANGED,
        /** The part is gone, another one is at its place. */
        GUESSED,
        MISSING
    }

    /** Where the part of a link is now, {@code number} from 1 (0 when it is missing). */
    public record Found(PartLink link, int number, State state) {
    }

    /** Links to the parts {@code from} to {@code to} (from 1), as they are now. */
    public static List<PartLink> link(List<Part> branch, int from, int to) {
        List<PartLink> links = new ArrayList<>();
        for (int i = Math.max(1, from); i <= Math.min(branch.size(), to); i++) {
            Part part = branch.get(i - 1);
            links.add(new PartLink(part.uuid(), part.hash(), i));
        }
        return links;
    }

    public static List<Found> find(List<Part> branch, List<PartLink> links) {
        return links.stream().map(link -> find(branch, link)).toList();
    }

    private static Found find(List<Part> branch, PartLink link) {
        for (int i = 0; i < branch.size(); i++) {
            if (branch.get(i).uuid().equals(link.uuid())) {
                return new Found(link, i + 1, branch.get(i).hash().equals(link.hash()) ? State.SAME : State.CHANGED);
            }
        }
        // a copy of the book: the same text, the nearest one when it is there more than once
        return IntStream.rangeClosed(1, branch.size()).boxed()
                .filter(number -> branch.get(number - 1).hash().equals(link.hash()))
                .min(Comparator.comparingInt(number -> Math.abs(number - link.number())))
                .map(number -> new Found(link, number, State.SAME))
                .orElseGet(() -> link.number() <= branch.size() ? new Found(link, link.number(), State.GUESSED) : new Found(link, 0, State.MISSING));
    }
}
