package com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic;

import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * What the image model gets for a panel. It knows no names: the names in the prompt become "the person from image 1", with the fixed description of the
 * character at the first one. The numbers follow the reference pictures, which are chosen here: the sheets of the characters in
 * what they wear in the panel, then the latest good
 * panel of the same place.
 */
public final class PanelOrder {

    /**
     * @param references the uuids of the pictures, in the order of their numbers; {@link #POSE} is the picture of the stick figures
     */
    public record Order(String prompt, List<String> references) {
    }

    /** Among the references: the stick figures of the panel, drawn when they are needed. */
    public static final String POSE = "pose";

    private static final Pattern BRACKETS = Pattern.compile("\\[([^\\[\\]\\n]{1,80})]");

    private PanelOrder() {
    }

    /**
     * @param style         put behind the prompt
     * @param maxReferences how many reference pictures the backend takes
     */
    public static Order draw(ComicData data, ComicPage page, ComicPanel panel, String style, int maxReferences) {
        List<String> references = new ArrayList<>();
        String text = withoutNames(data, panel, references, maxReferences);
        int sheets = references.size();
        if (!references.isEmpty()) {
            // the model likes to draw a person of a reference twice
            text += " Each of them appears only once in the picture: "
                    + IntStream.rangeClosed(1, references.size()).mapToObj(number -> "one person from image " + number).collect(Collectors.joining(" and ")) + ".";
        }
        List<ComicFigure> figures = figures(data, panel);
        if (!figures.isEmpty() && references.size() < maxReferences) {
            text += poses(data, panel, figures, references);
        }
        text += backs(data, panel, references, sheets, maxReferences);
        ComicPlace place = data.place(panel.place);
        if (place != null && !place.look.isBlank()) {
            text += "\nThe place: " + sentence(place.look);
        }
        ComicPanel before = placeReference(data, page, panel);
        if (before != null && references.size() < maxReferences) {
            references.add(before.picture);
            text += " Same place and light as image " + references.size() + ", but another moment: do not copy its people or its composition.";
        }
        return new Order(text + "\n" + style.strip(), references);
    }

    /** The figures of the characters that are seen, from left to right. */
    public static List<ComicFigure> figures(ComicData data, ComicPanel panel) {
        List<String> seen = seen(data, panel).stream().map(character -> character.id).toList();
        return panel.figures.stream().filter(figure -> figure.isComplete() && seen.contains(figure.character))
                .sorted(Comparator.comparingInt(figure -> figure.at(ComicFigure.Joint.NECK)[0])).toList();
    }

    /** Whether there is a place left for the picture of the figures behind the sheets. */
    public static boolean hasRoomForFigures(ComicData data, ComicPanel panel, int maxReferences) {
        List<ComicCharacter> seen = seen(data, panel);
        return !seen.isEmpty() && seen.stream().filter(character -> character.anySheet() != null).count() < maxReferences;
    }

    /**
     * Whether a panel with figures for everybody is drawn in steps: the sheets of its characters leave no place for the figures. First two people, then the
     * others one by one into the picture, each with the picture so far, the sheet and the figures as references.
     */
    public static boolean canBeSteps(ComicData data, ComicPanel panel, int maxReferences, boolean masks) {
        List<ComicCharacter> seen = seen(data, panel);
        return masks && maxReferences >= 3 && seen.size() > 2 && seen.stream().filter(character -> character.anySheet() != null).count() >= maxReferences;
    }

    /**
     * Whether a panel with these figures is better drawn at once: several people sit, and all their sheets fit. The first picture of the steps has a seat for two,
     * and the piece that is drawn for the next one does not match it.
     */
    public static boolean sitTogether(ComicData data, ComicPanel panel, int maxReferences) {
        List<ComicCharacter> seen = seen(data, panel);
        return seen.stream().filter(character -> character.anySheet() != null).count() <= maxReferences
                && seen.stream().map(character -> figure(panel, character)).filter(figure -> figure != null && Poses.isLow(figure)).count() > 1;
    }

    /** The characters of the panel in the order they are drawn in: first the two who are nearest to each other with a hand, as two who touch are best drawn together. */
    public static List<ComicCharacter> inSteps(ComicData data, ComicPanel panel, double ratio) {
        List<ComicCharacter> people = seen(data, panel);
        List<ComicCharacter> first = List.of();
        double nearest = Double.MAX_VALUE;
        for (ComicCharacter one : people) {
            for (ComicCharacter other : people) {
                double distance = one == other ? Double.MAX_VALUE : Poses.reachOf(figure(panel, one), figure(panel, other), ratio);
                if (distance < nearest) {
                    nearest = distance;
                    first = people.indexOf(one) < people.indexOf(other) ? List.of(one, other) : List.of(other, one);
                }
            }
        }
        List<ComicCharacter> ordered = new ArrayList<>(first);
        people.stream().filter(character -> !ordered.contains(character)).forEach(ordered::add);
        return ordered;
    }

    public static ComicFigure figure(ComicPanel panel, ComicCharacter character) {
        return panel.figures.stream().filter(figure -> figure.isComplete() && figure.character.equals(character.id)).findFirst().orElse(null);
    }

    /** The panel with only some of its people, and the order for them. */
    public static ComicPanel only(ComicPanel panel, List<ComicCharacter> people, String order) {
        ComicPanel only = new ComicPanel();
        only.id = panel.id;
        only.place = panel.place;
        only.backend = panel.backend;
        only.outfits = panel.outfits;
        only.fromBehind = panel.fromBehind;
        only.characters = people.stream().map(character -> character.name).toList();
        only.prompt = order;
        only.figures = panel.figures;
        return only;
    }

    /**
     * The order that draws one more person into a picture. Its references: the picture, the sheet of the person, the figure of this person alone. The others are
     * named only by their place, or not at all when they are outside of the strip the person is drawn in: when their looks and clothes are in the order, or their figures in the reference, the new person gets some of them.
     */
    public static Order add(ComicData data, ComicPanel panel, String picture, List<ComicCharacter> before, ComicCharacter person, String order,
                            Predicate<ComicFigure> isShown) {
        List<String> references = new ArrayList<>(List.of(picture));
        List<ComicCharacter> there = before.stream().filter(character -> isShown.test(figure(panel, character))).sorted(Comparator.comparingInt(character -> figure(panel, character).at(ComicFigure.Joint.NECK)[0])).toList();
        String text = order;
        int own = figure(panel, person).at(ComicFigure.Joint.NECK)[0];
        for (ComicCharacter other : before) {
            String side = figure(panel, other).at(ComicFigure.Joint.NECK)[0] < own ? "left" : "right";
            int place = there.indexOf(other);
            String where = there.size() == 1 ? "on the " + side : place == 0 ? "on the left" : place == there.size() - 1 ? "on the right" : there.size() == 3 ? "in the middle"
                    : "number " + (place + 1) + " from the left";
            // somebody who is not seen in the strip is not named: whoever is named is drawn
            String name = place < 0 ? "the free space on the " + side : "the person " + where + " in image 1";
            text = namePattern(other.name).matcher(text).replaceAll(match -> Matcher.quoteReplacement(name + (match.group("own") == null ? "" : "'s")));
        }
        String what = withoutNames(data, only(panel, List.of(person), text), references, 2);
        boolean sheet = references.size() > 1;
        String added = sheet ? "the person from image 2" : "the new person";
        references.add(POSE);
        return new Order("Edit image 1: add " + (sheet ? added : "one more person") + " to it. " + what
                + (sheet ? " The new person has the face, the hair and exactly the clothes of image 2, not those of the people in image 1." : "")
                + " Image " + references.size() + " is an OpenPose skeleton: draw " + added + " exactly in this pose, at this place and in this size."
                + " Everybody who is in image 1 stays as they are and appears only once. Keep the place, the light and the drawing style of image 1.", references);
    }

    /** Adds the picture of the figures to the references, after the sheets. @return which figure is who */
    private static String poses(ComicData data, ComicPanel panel, List<ComicFigure> figures, List<String> references) {
        List<ComicCharacter> seen = seen(data, panel);
        // the sheets are in the order of the characters; one without a sheet has no number
        List<String> numbered = numbered(seen, references.size());
        List<String> who = figures.stream().map(figure -> numbered.contains(figure.character) ? "the person from image " + (numbered.indexOf(figure.character) + 1) : "the other person").toList();
        references.add(POSE);
        String text = " Image " + references.size() + " is an OpenPose skeleton of this picture: draw " + (figures.size() == 1 ? who.getFirst() : "every person")
                + " exactly in its pose, at its place and in its size.";
        if (figures.size() == 2) {
            text += " The left skeleton is " + who.getFirst() + ", the right skeleton is " + who.getLast() + ".";
        } else if (figures.size() > 2) {
            text += " The skeletons from left to right are " + String.join(", ", who) + ".";
        }
        return text;
    }

    /** The ids of the characters with a sheet, in the order of the numbers of the sheets. */
    private static List<String> numbered(List<ComicCharacter> seen, int sheets) {
        return seen.stream().filter(character -> character.anySheet() != null).limit(sheets).map(character -> character.id).toList();
    }

    /** Adds the back views of those who are seen from behind, while there is room. The sheet stays a reference: with the back alone the model misses more of the order. */
    private static String backs(ComicData data, ComicPanel panel, List<String> references, int sheets, int maxReferences) {
        List<ComicCharacter> seen = seen(data, panel);
        List<String> numbered = numbered(seen, sheets);
        StringBuilder text = new StringBuilder();
        for (ComicCharacter character : seen) {
            String back = panel.outfitOf(character).back;
            if (back == null || !panel.isFromBehind(character) || references.size() >= maxReferences) {
                continue;
            }
            references.add(back);
            int number = numbered.indexOf(character.id) + 1;
            text.append(" Image ").append(references.size()).append(" shows ").append(number > 0 ? "the person from image " + number : "the person who is seen from the back")
                    .append(" from behind: draw the back of the head, the hair and the back of the clothes like there, but in the pose of this picture.");
        }
        return text.toString();
    }

    /** Who is in the picture: the characters of the panel, and those its prompt names in square brackets, for whom the image model needs the sheet too. */
    public static List<ComicCharacter> seen(ComicData data, ComicPanel panel) {
        LinkedHashSet<ComicCharacter> seen = new LinkedHashSet<>();
        panel.characters.stream().map(data::character).filter(Objects::nonNull).forEach(seen::add);
        Matcher matcher = BRACKETS.matcher(panel.prompt);
        while (matcher.find()) {
            ComicCharacter character = data.character(matcher.group(1));
            if (character != null) {
                seen.add(character);
            }
        }
        return new ArrayList<>(seen);
    }

    /** The correction of the picture of the panel; null when the backend takes no reference picture. */
    public static Order change(ComicData data, ComicPanel panel, int maxReferences) {
        return change(data, panel, maxReferences, "");
    }

    /** @param where the words for the marked part of the picture, see {@link MarkedPart#where}; empty for the whole picture */
    public static Order change(ComicData data, ComicPanel panel, int maxReferences, String where) {
        if (maxReferences < 1 || panel.picture == null) {
            return null;
        }
        List<String> references = new ArrayList<>(List.of(panel.picture));
        StringBuilder text = new StringBuilder("Edit image 1. Keep the same picture, people, poses, directions of view, clothes, background and style. Change only this: ").append(where);
        List<ComicCharacter> seen = seen(data, panel);
        ComicPanel fix = new ComicPanel();
        fix.outfits = panel.outfits;
        fix.fromBehind = panel.fromBehind;
        fix.prompt = panel.change == null ? "" : panel.change;
        // only the character the change is about, and no sheet when there are others in the picture: the model draws the person of the sheet over them
        fix.characters = seen.stream().map(character -> character.name).filter(name -> namePattern(name).matcher(fix.prompt).find()).toList();
        text.append(withoutNames(data, fix, references, seen.size() > 1 ? 1 : maxReferences));
        return new Order(text.toString(), references);
    }

    /**
     * The latest panel before this one that shows the same place and has a picture that was not found wrong: a mistake must not be handed on. The pages of
     * the same manga before this one count too. Null when there is none.
     */
    public static ComicPanel placeReference(ComicData data, ComicPage page, ComicPanel panel) {
        ComicPanel found = null;
        for (ComicPanel earlier : before(data, page, panel)) {
            if (samePlace(earlier, panel) && earlier.picture != null && !earlier.isBad()) {
                found = earlier;
            }
        }
        return found;
    }

    /** The panels of the manga before this one, in the order they are read. */
    public static List<ComicPanel> before(ComicData data, ComicPage page, ComicPanel panel) {
        List<ComicPanel> before = new ArrayList<>();
        for (ComicPage other : data.pagesOf(page.manga)) {
            for (ComicPanel each : other.panels) {
                if (each.id.equals(panel.id)) {
                    return before;
                }
                before.add(each);
            }
        }
        return before;
    }

    /** What the character wore last in the manga, up to the panels this page has so far; null when they were not seen yet. */
    public static ComicOutfit wornLast(ComicData data, ComicPage page, ComicCharacter character) {
        ComicOutfit worn = null;
        for (ComicPage each : data.pagesOf(page.manga)) {
            for (ComicPanel panel : each.panels) {
                if (seen(data, panel).contains(character)) {
                    worn = panel.outfitOf(character);
                }
            }
            if (each.id.equals(page.id)) {
                break;
            }
        }
        return worn;
    }

    public static boolean samePlace(ComicPanel one, ComicPanel other) {
        return !one.place.isBlank() && one.place.strip().equalsIgnoreCase(other.place.strip());
    }

    /** Replaces the names; the sheets of the characters that are seen are added to the references while there is room. */
    private static String withoutNames(ComicData data, ComicPanel panel, List<String> references, int maxReferences) {
        // a name in brackets may be a part of the name
        String text = BRACKETS.matcher(panel.prompt.strip()).replaceAll(match -> {
            ComicCharacter character = data.character(match.group(1));
            return Matcher.quoteReplacement(character == null ? match.group() : "[" + character.name.strip() + "]");
        });
        StringBuilder unnamed = new StringBuilder();
        for (ComicCharacter character : seen(data, panel)) {
            ComicOutfit outfit = panel.outfitOf(character);
            String look = character.lookIn(outfit);
            if (panel.isFromBehind(character) && !outfit.backLook.isBlank()) {
                look += (look.isEmpty() ? "" : "; ") + "on the back: " + outfit.backLook.strip().replaceAll("[.\\s]+$", "");
            }
            String person = "the person";
            // without a sheet of the outfit another one still gives the face
            String sheet = outfit.sheet == null ? character.anySheet() : outfit.sheet;
            if (sheet != null && references.size() < maxReferences) {
                references.add(sheet);
                person += " from image " + references.size();
                if (outfit.sheet == null) {
                    look += (look.isEmpty() ? "" : ", ") + "not the clothes of image " + references.size();
                }
            }
            String full = look.isEmpty() ? person : person + " (" + look + ")";
            Matcher matcher = namePattern(character.name).matcher(text);
            StringBuilder replaced = new StringBuilder();
            boolean first = true;
            while (matcher.find()) {
                String value = (first ? full : person) + (matcher.group("own") == null ? "" : "'s");
                matcher.appendReplacement(replaced, Matcher.quoteReplacement(isSentenceStart(text, matcher.start()) ? capital(value) : value));
                first = false;
            }
            matcher.appendTail(replaced);
            text = replaced.toString();
            if (first) {
                unnamed.append(" Also in the picture: ").append(full).append('.');
            }
        }
        // a name in brackets the cast does not know
        return (text + unnamed).replaceAll(BRACKETS.pattern(), "$1");
    }

    private static boolean isSentenceStart(String text, int at) {
        String before = text.substring(0, at).stripTrailing();
        return before.isEmpty() || ".!?:".indexOf(before.charAt(before.length() - 1)) >= 0;
    }

    private static String capital(String text) {
        return Character.toUpperCase(text.charAt(0)) + text.substring(1);
    }

    /** The name, with or without the brackets, as a word of its own. */
    private static Pattern namePattern(String name) {
        String quoted = Pattern.quote(name.strip());
        return Pattern.compile("(?:\\[" + quoted + "]|(?<![\\p{L}\\p{N}\\[])" + quoted + "(?![\\p{L}\\p{N}]))(?<own>['\u2019]s\\b)?",
                Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);
    }

    private static String sentence(String text) {
        String stripped = text.strip();
        return stripped.matches("(?s).*[.!?]$") ? stripped : stripped + ".";
    }
}
