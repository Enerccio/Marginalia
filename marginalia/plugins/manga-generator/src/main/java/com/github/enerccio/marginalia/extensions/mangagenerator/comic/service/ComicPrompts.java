package com.github.enerccio.marginalia.extensions.mangagenerator.comic.service;

import com.github.enerccio.marginalia.extensions.mangagenerator.service.PromptData;
import com.github.enerccio.marginalia.extensions.mangagenerator.service.PromptTemplates;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.BubbleSize;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.PanelOrder;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * The prompts of the drawn pages. They are English in every language of the user: the pictures are ordered in English, and the texts of the panels are copied from
 * the script as they are.
 */
public final class ComicPrompts {

    public static final String STYLE = "Modern seinen manga panel in colour, crisp ink outlines and flat cel shading, same drawing style as the reference images, "
            + "cinematic framing, detailed background, no text, no speech bubbles, no watermark, one single picture that fills the whole image, without a frame or a border.";

    private static final String PANEL_END = "cinematic framing, detailed background, no text, no speech bubbles, no watermark, one single picture that fills the whole image, "
            + "without a frame or a border.";
    public static final String STYLE_BLACK_AND_WHITE = "Black and white manga panel, crisp black ink outlines, grey screentones for the shadows and for everything that has a "
            + "colour, high contrast, no colour at all, same drawing style as the reference images, " + PANEL_END;
    public static final String STYLE_WESTERN_COMIC = "Western comic book panel in colour, bold black ink outlines of varied width, hatching, dramatic shadows, vivid flat "
            + "colours, same drawing style as the reference images, " + PANEL_END;

    private static final String SHEET_END = " Character reference sheet on a plain white background, the same person shown twice side by side: full body front view on the left, "
            + "full body side view on the right, arms relaxed, feet visible. No text. {{look}}";
    public static final String SHEET_BLACK_AND_WHITE = "Black and white manga illustration, crisp black ink outlines, grey screentones, no colour at all." + SHEET_END;
    public static final String SHEET_WESTERN_COMIC = "Western comic book illustration in colour, bold black ink outlines of varied width, hatching, vivid flat colours." + SHEET_END;

    /** {@code {{look}}} is the description of the character. */
    public static final String SHEET = "Clean modern seinen manga illustration in colour, crisp ink outlines, flat cel shading. Character reference sheet on a plain "
            + "white background, the same person shown twice side by side: full body front view on the left, full body side view on the right, arms relaxed, feet "
            + "visible. No text. {{look}}";

    /** {@code {{count}}}, {@code {{sizes}}}, {@code {{characters}}}, {@code {{places}}} and {@code {{script}}} are filled in. */
    public static final String PLAN = """
            You are the director of a comic. Below is the script of ONE page. Turn it into the orders for its drawings: exactly {{count}} panels, one for each PANEL of the script, in the same order.

            An image model draws every panel separately. It knows nothing about the story or the other panels. It sees only the character sheets of the characters you list and your prompt. So every prompt must be complete: who is in the picture, what they do, exact pose, facial expression, camera angle and framing. Say what is visible, not what is felt or smelled. The drawing style, the look of the characters and the look of the place are added automatically. Never ask for text or speech bubbles in the picture.

            Characters: write their names in square brackets, exactly as in the list, for example [Anna] opens the door. Do not describe their hair, face or usual clothes, that is added; do say it when something differs in this panel, for example a wet coat. People who are not in the list have no name for the image model: describe them.

            Outfits: some characters have several. Give for each character of each panel the name of the outfit the story calls for at that moment, exactly as in the list. A character keeps an outfit until the script changes it, also from page to page. When no outfit of the list fits, take the nearest one and describe the clothes in the prompt.

            From behind: say for each character of each panel whether the panel shows them from behind, as "fromBehind": true when the back and the back of the head are seen and not the face, false for everybody else, also in profile. Say it in the prompt too.

            Places: give every place a short name and describe it once, with its light and the time of day. Use the names of the places that are known already when it is the same place. When the light changes, it is another place with another name. Name only what is there to be seen, in the places and in the prompts: the image model draws everything that is named, also what is over or missing. Write "clear evening sky, wet ground" instead of "clear sky after rain".

            Rules:
            - Write the prompts and the places in English.
            - List every person who is in the picture, also at its edge or from behind. A person in square brackets is drawn: when somebody only looks at or talks to a person who is not in the picture, say "looks to the left out of the picture" instead of the name.
            - Take over every thing the script names, with what makes it recognisable to somebody who does not know the story, in every panel that shows it. A poster, a sign, a book or a screen needs a picture: "a colourful poster with fireworks and paper lanterns", not "a poster for the festival" and not "a poster".
            - Say for every person where they look, what each hand does, and what they do not touch.
            - When a facial expression matters, show that face from the front or in three-quarter view and close enough: in profile or far away it gets lost.
            - One simple moment per panel. If two things happen, choose the more important one.
            - The size of the panels is fixed: {{sizes}}. Frame them for it.
            - Vary the distance and the angle of the camera between the panels, and follow the camera of the script.

            Bodies: say for every panel by itself what the bodies in it do, as "bodies". PEOPLE_TOUCH: two characters touch, hug or hold the same thing. BOTH_HANDS: one character grips the same fixed thing with both hands, such as a railing or a wheel. UNUSUAL: somebody kneels, crouches, lies, climbs or falls. ORDINARY: everything else, and most panels are that: standing, sitting, walking, a gesture, things held in the hands, a face in close-up, a panel without people.

            Texts: copy the words from the script exactly, in the language they are written in, without quotation marks. Do not invent any. SPEECH is said aloud, THOUGHT is thought, CAPTION is the narrator, SOUND is a sound effect.

            CHARACTERS:
            {{characters}}

            KNOWN PLACES:
            {{places}}

            THE SCRIPT OF THE PAGE:
            {{script}}""";

    /** {@code {{pictures}}} and {@code {{order}}} are filled in. */
    public static final String CHECK = """
            You check the drawings of a comic before they are printed. {{pictures}}
            The panel was ordered like this: "{{order}}"
            First list from left to right every figure that is a character of a sheet, the main figures first of all, and leave out passers-by and the crowd, each with the hair and the clothes you see, and only then say whose sheet that is, with exactly the name given above, or OTHER for somebody who is on none of the sheets, and whether it is another outfit than on that sheet (or than the text gives for this panel): a completely different one, for example a kimono instead of an office suit, or something worn over the clothes that hides them, such as a raincoat. When only one piece differs, such as the shoes, the bag or the hat, or a shade, a pocket or a fold, it is no other outfit. List the hands of each character one by one: a drawing can have one too many. Judge by what is drawn, not by what was ordered: the same character can be in the panel twice by mistake.
            Then compare the panel with the order and with the character sheets: people, faces, hair, glasses, accessories, clothes and their colours, pose, hands, number of limbs. Coloured light may tint a picture; that, the drawing style, and things that are merely out of view are not mistakes, and neither is a colour that is somewhat lighter or darker. It is no mistake either when the left hand does what was ordered of the right one, or the other way round. When the order says that something is hidden or covered, look closely whether it really is.
            If it is not good: name only real mistakes, say whether it is a DETAIL (a thing, a colour or an accessory that can be corrected in the picture) or a POSE (hands, posture, who is where, limbs, the wrong people, another outfit; also when only one of several mistakes is of this kind), and write one instruction to the image editor, what to change in this panel.""";

    public static final String CHECK_BLACK_AND_WHITE = CHECK + """

            The comic is drawn in black and white on purpose: a colour that is named in the order or with a sheet is a shade of grey in the picture. Missing or other colours are no mistakes; colour in the picture is one, a DETAIL.""";

    /** {@code {{pictures}}} and {@code {{order}}} are filled in. */
    public static final String SHEET_CHECK = """
            You check the character sheets of a comic before the panels are drawn after them: a mistake on a sheet gets into every panel. {{pictures}}
            The checked picture was ordered like this: "{{order}}"
            First list from left to right every figure that is drawn in it: from which side it is seen, the hair, the face, the clothes and the shoes with their colours, and its hands one by one. Judge by what is drawn, not by what was ordered.
            Then compare the figures with the order and with each other: the views that were ordered are there, each figure whole, from the hair to the shoes (one more view of the same person is no mistake); on all of them the same person with the same face, hair, age and build and the same clothes, shoes and accessories in the same colours; everything the description names is there and has its colour; the limbs and the hands are right; the background is plain, and there is no text. The drawing style, a colour that is somewhat lighter or darker, folds, and what the order leaves open are not mistakes, and neither is what is out of sight from that side. When the order asks for black and white, a colour that is named is a shade of grey, and missing colours are no mistake; colour in the picture is one, a DETAIL.
            If it is not good: name only real mistakes, say whether it is a DETAIL (a thing, a colour or an accessory that can be corrected in the picture) or a POSE (a view that is missing, a figure that is cut off, limbs, another person, completely different clothes; also when only one of several mistakes is of this kind), and write one instruction to the image editor, what to change in this picture and on which of the figures.""";

    /** Whether the prompt explains {@link ComicAnswers.Bodies}: the model does not see the form of its answer, without an explanation its choice means nothing. */
    public static boolean asksForBodies(String planPrompt) {
        return planPrompt.contains(ComicAnswers.Bodies.BOTH_HANDS.name());
    }

    /** Whether the prompt explains {@link ComicAnswers.Worn#fromBehind()}. */
    public static boolean asksForBacks(String planPrompt) {
        return planPrompt.contains("fromBehind");
    }

    private static final String BUBBLES = """
            Above is a finished comic panel. Place the texts on it. Coordinates run from 0 to 1000: x from left to right, y from top to bottom.
            Texts, in reading order:
            {{texts}}
            For each text choose the centre of its bubble. The size of the bubble is given behind the text, in the same coordinates: the whole bubble must fit into an empty area, inside the panel, and cover no face, no hair, no hands and nothing important. Bubbles must not overlap. For speech and thoughts also give the mouth of the speaker, or 0 and 0 when it is not in the picture.{{speakers}} The first text must be higher or further {{side}} than the second.""";

    private static final String POSES = """
            You place the people of a comic panel before it is drawn, as stick figures. The figures are made from your answer: they get the posture, and their arms are bent so that the hands are where you say.

            The picture is {{width}} wide and 1000 high. x goes from left to right, y from top to bottom, with the same scale in both directions.

            The order of the panel: {{order}}

            The people, each of them once:
            {{people}}

            How to do it:
            - The posture is STANDING unless the order says that somebody sits, kneels, crouches, lies or walks, also in a close-up that shows only the head.
            - Then decide how large everybody is: height is how tall the person would be standing upright. When the whole person is seen it is about 700 to 850, in a medium shot, cut off at the legs, about 1400, in a close-up about 3000. People at the same distance keep the difference of their heights, also when one of them sits.
            - Parts of the height: the top of the head is 0.18 above the neck, the hips are 0.30 below it, the feet of a standing person 0.80, of a sitting one 0.58 and of a crouching one 0.45. Choose the neck so that the head is in the picture with some room above it, and so that people on the same ground have their feet at about the same y.
            - Facing is where the face looks: LEFT and RIGHT are the sides of the picture, FRONT is towards the viewer, BACK is away from the viewer.
            - Two people who look at each other face each other. Leave room between them, people do not overlap: the knees of somebody who sits are 0.25 of the height in front of the neck.
            - Right and left hand are the person's own: the right hand of somebody who faces the viewer is on the left side of the picture.
            - Put the hands where they do what the order says: on the railing, on the knee, at the mouth, around a cup. An arm reaches 0.32 of the height from the shoulder, no further, and the shoulders are at the neck. Two hands that hold the same thing are close to each other. A hand that does nothing stays empty.""";

    private static final String STEPS = """
            The panel of a comic is drawn in steps, because the image model can draw only two people it knows at once. Below is the order of the whole panel. First a picture is drawn with only these people: {{first}}. Then the others are drawn into that picture one after the other: {{others}}.

            The order of the panel: {{order}}

            Write the orders of the steps, in English, with the names in square brackets as here.
            - "first": the order of the first picture. Copy the order of the panel without the people who come later: the camera, the framing, the place, and what {{first}} do, where they look and what their hands do. Do not mention the others, not even that they are missing: the image model draws whoever is named. When somebody looks at one of them, say to which side of the picture they look instead. The later people are drawn into the places that are still empty, so say that the ground or the seat they need is there and reaches far enough: "a broad jetty that is empty on the left", "a long bench whose right third is empty".
            - "others": for each of the others one entry with the name and an order of one to three sentences that begins with the name in square brackets: the posture, from which side the person is seen, the face, where they look, and what each hand does. Write about this person alone, as if nobody else were in the picture: a stick figure shows the place, so do not say beside whom they stand, and instead of the person they look at say the side: "looks to the right". Name another person only when the two touch or overlap: say then who is in front, and what changes for the other, for example an arm that is touched. Say nothing about the rest of the picture.""";

    /** The missing characters and outfits; the background comes with its own heading, or not at all. */
    public static final String CAST = """
            Below is the script of a comic. List the characters that are drawn in it and are missing in this list: {{known}}.
            For each write how they always look, in English, as one description for an artist: age, build and height, hair with its colour and cut, eyes, glasses or accessories, without clothes. Only what can be seen, nothing about character or story, and without the name. Take it from the background and the script; what they do not say, choose so that it fits and tells the characters apart. Use the names as the script writes them. Only people who matter: no crowds.
            Then write what they wear, as outfits: the usual one, named "usual", with its clothes and shoes and their colours, and another one for everything else they wear in the script, also what they put on over their clothes, for example a raincoat, a uniform, a night dress or a costume: write all that can be seen of it then. Go through the script panel by panel for this. Often nobody says what they wear: when a scene needs other clothes than the usual ones, for example for sleeping, swimming, sport, a feast, a uniformed job or the cold, choose fitting ones yourself and name the outfit after its use. Scenes that do not need it keep the usual outfit, and one outfit is enough for scenes of the same kind. Something that is only taken off, or gets dirty, is no outfit. A character of the list who wears an outfit there that the list does not have: write them again with only the new outfits.{{lore}}

            THE SCRIPT:
            {{script}}""";

    private static final String DESCRIBE = """
            The picture shows a character of a comic. An artist who does not see it has to draw the same character in every panel from your words, so describe them in English, in short phrases with commas between them, not in sentences. Only what can be seen: nothing about the pose, the expression, the background, the light or the style of the picture, no name, no character or story. When there are several people in it, describe the one it is about.
            look: how the character always looks, as one description: age, build and height, skin, hair with its colour, length and cut, eyes, face, glasses, scars or other marks. Without clothes.
            clothes: everything the character wears from top to bottom, with the colours, the cut and the patterns, also the shoes, jewellery and bags.
            What the picture does not show, such as the legs and the shoes when it is cut off, choose so that it fits, describe it as surely as the rest, and name it in chosen.
            This is written already, in any language; keep what fits to the picture and say the rest from the picture. The look: {{look}}. The clothes: {{clothes}}.""";

    private ComicPrompts() {
    }

    public static String plan(PromptTemplates templates, String prompt, ComicData data, ComicPage page, List<Boolean> wide) {
        String characters = data.characters.stream().filter(ComicCharacter::isUsable).map(character -> "- " + character.name.strip() + ": " + looks(data, page, character))
                .collect(Collectors.joining("\n"));
        String places = data.places.stream().map(place -> "- " + place.name + ": " + place.look).collect(Collectors.joining("\n"));
        StringBuilder sizes = new StringBuilder();
        for (int i = 0; i < wide.size(); i++) {
            sizes.append(i == 0 ? "" : ", ").append("panel ").append(i + 1).append(wide.get(i) ? " is wide" : " is nearly square");
        }
        return templates.render(prompt, new PromptData.Plan().with("count", String.valueOf(wide.size())).with("sizes", sizes.toString())
                .with("characters", characters.isEmpty() ? "-" : characters).with("places", places.isEmpty() ? "-" : places).with("script", page.script.strip()));
    }

    /** The look, and the outfits when there is something to choose. */
    private static String looks(ComicData data, ComicPage page, ComicCharacter character) {
        if (character.outfits.size() < 2) {
            return character.lookIn(character.usual());
        }
        ComicOutfit worn = PanelOrder.wornLast(data, page, character);
        return character.look.strip() + character.outfits.stream().map(outfit -> "\n  - outfit \"" + outfit.modelName() + "\": " + outfit.clothes.strip())
                .collect(Collectors.joining()) + (worn == null ? "" : "\n  - worn just before this page: \"" + worn.modelName() + "\"");
    }

    /** @param sheets the characters whose sheets are sent before the drawing, in their order */
    public static String check(PromptTemplates templates, String prompt, List<ComicCharacter> sheets, ComicData data, ComicPanel panel) {
        StringBuilder pictures = new StringBuilder();
        for (int i = 0; i < sheets.size(); i++) {
            pictures.append("Picture ").append(i + 1).append(" is the character sheet of ").append(sheets.get(i).name.strip());
            ComicOutfit outfit = panel.outfitOf(sheets.get(i));
            // a colour in words settles what the sheet leaves open: charcoal looks black on it
            String look = sheets.get(i).lookIn(outfit);
            pictures.append(look.isEmpty() || outfit.sheet == null ? ". " : " (" + look + "). ");
            if (outfit.sheet == null) {
                pictures.append("In this panel ").append(sheets.get(i).name.strip()).append(" wears something else than on the sheet")
                        .append(outfit.clothes.isBlank() ? ". " : ": " + outfit.clothes.strip().replaceAll("[.\\s]+$", "") + ". ");
            }
        }
        for (ComicCharacter character : sheets) {
            ComicOutfit outfit = panel.outfitOf(character);
            if (panel.isFromBehind(character) && !outfit.backLook.isBlank()) {
                pictures.append("In this panel ").append(character.name.strip()).append(" is seen from behind; on the back: ")
                        .append(outfit.backLook.strip().replaceAll("[.\\s]+$", "")).append(". ");
            }
        }
        pictures.append(sheets.isEmpty() ? "The picture is the drawn panel." : "The last picture is the drawn panel.");
        ComicPlace place = data.place(panel.place);
        String order = panel.prompt.strip() + (place == null || place.look.isBlank() ? "" : " The place: " + place.look.strip());
        return templates.render(prompt, new PromptData.Check().with("pictures", pictures.toString()).with("order", order));
    }

    /** @param sizes about how big the texts are, in their order */
    public static String bubbles(ComicData data, ComicPanel panel, List<BubbleSize> sizes) {
        StringBuilder texts = new StringBuilder();
        for (int i = 0; i < panel.texts.size(); i++) {
            PanelText text = panel.texts.get(i);
            texts.append(i + 1).append(". ").append(text.kind).append(text.speaker.isBlank() ? "" : " of " + text.speaker).append(": ").append(text.text)
                    .append(" (").append(2 * sizes.get(i).halfWidth()).append(" wide, ").append(2 * sizes.get(i).halfHeight()).append(" high)\n");
        }
        // the model sees only the panel: it must know who is who
        String speakers = panel.texts.stream().map(text -> data.character(text.speaker)).filter(character -> character != null && !character.lookIn(panel.outfitOf(character)).isEmpty())
                .distinct().map(character -> " " + character.name.strip() + " is: " + character.lookIn(panel.outfitOf(character)) + ".").collect(Collectors.joining());
        return fill(BUBBLES, "texts", texts.toString().stripTrailing(), "speakers", speakers, "side", data.rightToLeft ? "right" : "left");
    }

    /** @param ratio the width of the picture as a part of its height */
    public static String poses(ComicData data, ComicPanel panel, double ratio) {
        ComicPlace place = data.place(panel.place);
        String people = PanelOrder.seen(data, panel).stream().map(character -> "- " + character.name.strip() + ": " + character.lookIn(panel.outfitOf(character)))
                .collect(Collectors.joining("\n"));
        return fill(POSES, "width", String.valueOf(Math.round(1000 * ratio)), "people", people,
                "order", panel.order() + (place == null || place.look.isBlank() ? "" : " The place: " + place.look.strip()));
    }

    /** @param added who is drawn into the first picture, one after the other */
    public static String steps(ComicPanel panel, List<ComicCharacter> first, List<ComicCharacter> added) {
        return fill(STEPS, "first", names(first, " and "), "others", names(added, ", "), "order", panel.order());
    }

    private static String names(List<ComicCharacter> characters, String between) {
        return characters.stream().map(character -> "[" + character.name.strip() + "]").collect(Collectors.joining(between));
    }

    /** @param prompt a prompt without a place for the script gets it at its end */
    public static String cast(PromptTemplates templates, String prompt, ComicData data, String script, String lore) {
        String known = data.characters.stream().filter(ComicCharacter::isUsable).map(character -> character.name.strip() + " (outfits: "
                + character.outfits.stream().map(ComicOutfit::modelName).collect(Collectors.joining(", ")) + ")").collect(Collectors.joining(", "));
        String whole = PromptTemplates.uses(prompt, "script") ? prompt : prompt.strip() + "\n\nTHE SCRIPT:\n{{script}}";
        return templates.render(whole, new PromptData.Cast().with("known", known.isEmpty() ? "it is empty" : known)
                .with("lore", lore.isBlank() ? "" : "\n\nTHE BACKGROUND:\n" + lore.strip()).with("script", script.strip()));
    }

    /** The sheet of another outfit, drawn after a sheet the character has: from the text alone it would be another face. */
    public static String outfit(ComicCharacter character, ComicOutfit outfit) {
        return "Character reference sheet in the drawing style of image 1: the same person as in image 1"
                + (character.look.isBlank() ? "" : " (" + character.look.strip().replaceAll("[.\\s]+$", "") + ")") + ", shown twice side by side: full body front view "
                + "on the left, full body side view on the right, arms relaxed, feet visible. The background is one solid white area without any pattern. Keep the face, the "
                + "hair, the age and the build of image 1. Replace all clothes and the shoes of image 1; the person now wears: " + outfit.clothes.strip().replaceAll("[.\\s]+$", "") + ". No text.";
    }

    /** @param order the order of a sheet from the text: it says how it is drawn */
    public static String afterReference(String order) {
        return "Draw the person of image 1 anew as a character reference sheet. Image 1 only shows who it is: keep the face, the hair, the age, the build, the clothes, the shoes and "
                + "the accessories. Do not keep the pose, the framing, the background, the light and the drawing style of image 1, and draw whole what is cut off there. " + order;
    }

    /** The sheet of another outfit after a sheet the character has (image 1) and a picture of the outfit (image 2). */
    public static String outfitAfterReference(ComicCharacter character, ComicOutfit outfit) {
        return "Character reference sheet in the drawing style of image 1: the same person as in image 1"
                + (character.look.isBlank() ? "" : " (" + character.look.strip().replaceAll("[.\\s]+$", "") + ")") + ", shown twice side by side: full body front view "
                + "on the left, full body side view on the right, arms relaxed, feet visible. The background is one solid white area without any pattern. Keep the face, the "
                + "hair, the age and the build of image 1. Replace all clothes and the shoes of image 1: the person now wears what is worn in image 2"
                + (outfit.clothes.isBlank() ? "" : ": " + outfit.clothes.strip().replaceAll("[.\\s]+$", "")) + ". Take nothing else from image 2, not its pose, its framing, its background or "
                + "its drawing style. No text.";
    }

    /** The prompt of a check with the note of the author behind it. */
    public static String withNote(String check, String note) {
        return note.isBlank() ? check : check.strip() + "\n\nThe author of the comic wants this of the checked picture: \"" + note.strip() + "\"\nIt counts more than everything above, also "
                + "where the order or a sheet says something else. Look first whether it is done in the picture; it may be. When it is not, the picture is not good: name that as the first problem, and "
                + "let the instruction say, in English, what to change for it.";
    }

    public static String describe(ComicCharacter character, ComicOutfit outfit) {
        return fill(DESCRIBE, "look", orNothing(character.look), "clothes", orNothing(outfit.clothes));
    }

    private static String orNothing(String text) {
        return text.isBlank() ? "nothing yet" : text.strip().replaceAll("[.\\s]+$", "");
    }

    /** The back of a character, drawn after the front view of the sheet. */
    public static String back(ComicCharacter character, ComicOutfit outfit) {
        String look = character.lookIn(outfit);
        return "Show the same person as in image 1 from behind: full body back view, standing upright, arms relaxed, the head faces straight away from the viewer so that only the "
                + "back of the head is seen, feet visible, on a plain white background. The same hair, the same build and exactly the same clothes in the same drawing style"
                + (look.isEmpty() ? "" : ": " + look) + "."
                + (outfit.backLook.isBlank() ? "" : " On the back: " + outfit.backLook.strip().replaceAll("[.\\s]+$", "") + ".") + " Only one person, no text.";
    }

    public static String sheet(PromptTemplates templates, String prompt, ComicCharacter character, ComicOutfit outfit) {
        return templates.render(PromptTemplates.uses(prompt, "look") ? prompt : prompt.strip() + " {{look}}", new PromptData.Sheet().with("look", character.lookIn(outfit)));
    }

    /** @param pictures what each of the pictures shows, the checked one is the last */
    public static String checkSheet(PromptTemplates templates, String prompt, String pictures, String order) {
        return templates.render(prompt, new PromptData.SheetCheck().with("pictures", pictures).with("order", order));
    }

    /** @param where the marked part, see {@link com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic.MarkedPart#where}; empty for all of it */
    public static String changeSheet(boolean back, String where, String what) {
        return "Edit image 1, " + (back ? "a picture of a person from behind" : "a character reference sheet that shows one person from several sides")
                + ". Keep the same picture, person, views, poses, clothes, colours, background and drawing style. Change only this: " + where
                + what.replaceAll("[\\[\\]]", "").strip();
    }

    /** The prompts that can't be changed. Replaces the placeholders once: what a value has in double braces stays as it is. */
    private static String fill(String prompt, String... pairs) {
        java.util.Map<String, String> values = new java.util.HashMap<>();
        for (int i = 0; i < pairs.length; i += 2) {
            values.put(pairs[i], pairs[i + 1]);
        }
        return java.util.regex.Pattern.compile("\\{\\{\\s*([a-z]+)\\s*}}").matcher(prompt)
                .replaceAll(match -> java.util.regex.Matcher.quoteReplacement(values.getOrDefault(match.group(1), match.group())));
    }
}
