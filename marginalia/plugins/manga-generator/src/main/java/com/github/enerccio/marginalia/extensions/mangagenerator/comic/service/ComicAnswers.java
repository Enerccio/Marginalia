package com.github.enerccio.marginalia.extensions.mangagenerator.comic.service;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.github.enerccio.llm.commons.domain.traits.LLMField;
import com.github.enerccio.llm.commons.domain.traits.LLMSchema;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicFigure;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.Posture;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.TextKind;

import java.util.List;

/** The forms of the answers of the models. */
public final class ComicAnswers {

    private ComicAnswers() {
    }

    @JsonPropertyOrder({"places", "panels"})
    @LLMSchema(description = "The plan of a comic page")
    public record Plan(@LLMField(description = "Every place the panels show") List<Place> places,
                       @LLMField(description = "The panels in the order they are read", minItems = 1) List<Panel> panels) {
    }

    @JsonPropertyOrder({"name", "look"})
    @LLMSchema(description = "A place with its light")
    public record Place(@LLMField(description = "A short name, the same for every panel there", minLength = 1) String name,
                        @LLMField(description = "How it looks and how it is lit, one or two sentences") String look) {
    }

    @JsonPropertyOrder({"place", "characters", "prompt", "bodies", "texts"})
    @LLMSchema(description = "A panel")
    public record Panel(@LLMField(description = "The name of the place") String place,
                        @LLMField(description = "The characters that are seen, the most important first") List<Worn> characters,
                        @LLMField(description = "What is seen, in English, names in square brackets", minLength = 1) String prompt,
                        @LLMField(description = "What the bodies do, as the prompt of this panel says: PEOPLE_TOUCH when two characters touch, hug or hold the same thing; BOTH_HANDS when one character grips the same fixed thing with both hands, such as a railing or a wheel; UNUSUAL when somebody kneels, crouches, lies, climbs or falls; ORDINARY for everything else: standing, sitting, walking, a gesture, a thing held in a hand, a face in close-up, nobody there") Bodies bodies,
                        @LLMField(description = "The texts on the panel, empty for none") List<Text> texts) {
    }

    /** What the characters of a panel do with their bodies. */
    public enum Bodies {
        /** The image model draws the unusual (crouching, for example) from the words too, and needless figures can spoil a panel. */
        ORDINARY(false), BOTH_HANDS(true), PEOPLE_TOUCH(true), UNUSUAL(false);

        final boolean needsFigures;

        Bodies(boolean needsFigures) {
            this.needsFigures = needsFigures;
        }
    }

    @JsonPropertyOrder({"name", "outfit", "fromBehind"})
    @LLMSchema(description = "A character in a panel")
    public record Worn(@LLMField(description = "The name as in the list", minLength = 1) String name,
                       @LLMField(description = "The name of the outfit as in the list; empty when the list has none for this character") String outfit,
                       @LLMField(description = "true when this panel shows the character from behind: the back and the back of the head, not the face") Boolean fromBehind) {
    }

    @JsonPropertyOrder({"kind", "speaker", "text"})
    @LLMSchema(description = "A text")
    public record Text(@LLMField(description = "How it is lettered") TextKind kind,
                       @LLMField(description = "Who says or thinks it, empty for a caption or a sound") String speaker,
                       @LLMField(description = "The words") String text) {
    }

    /** What kind of mistake it is: a detail is corrected in the picture, anything else is drawn again. */
    public enum Mistake {
        NONE, DETAIL, POSE
    }

    @JsonPropertyOrder({"look", "name", "anotherOutfit", "hands"})
    @LLMSchema(description = "A person in the drawing")
    public record Seen(@LLMField(description = "The hair and the clothes with their colours, as they are drawn") String look,
                       @LLMField(description = "Exactly one of the names given for the character sheets, or OTHER for everybody else") String name,
                       @LLMField(description = "true only when this character is dressed in a completely different outfit than on the character sheet (or than the text gives for this panel), for example a kimono instead of an office suit; false when only one piece such as the shoes, the bag or the hat differs, for a difference in shade, a pocket or a fold, and for OTHER") Boolean anotherOutfit,
                       @LLMField(description = "Every hand of this person that is visible, one entry each: where it is in the drawing and what it does. Follow each arm; list what is drawn, also a third hand; empty for OTHER") List<String> hands) {
    }

    @JsonPropertyOrder({"people", "problems", "ok", "mistake", "fix"})
    @LLMSchema(description = "What the check of a drawing found")
    public record Check(@LLMField(description = "From left to right every figure that is a character of a sheet, also the same character twice; passers-by and the crowd are left out") List<Seen> people,
                        @LLMField(description = "Only real mistakes, one short sentence each; empty when there is none") List<String> problems,
                        @LLMField(description = "Whether the drawing can be printed") boolean ok,
                        @LLMField(description = "NONE, DETAIL (a thing, a colour, an accessory) or POSE (hands, posture, who is where, limbs, the wrong people)") Mistake mistake,
                        @LLMField(description = "One instruction to the image editor, what to change; empty when it is good") String fix) {
    }

    @JsonPropertyOrder({"view", "look", "hands"})
    @LLMSchema(description = "A figure on the sheet")
    public record Figure(@LLMField(description = "From which side it is seen: front, side or back, and whether it is seen from head to feet") String view,
                         @LLMField(description = "The hair, the face, the clothes and the shoes with their colours, as they are drawn") String look,
                         @LLMField(description = "Every hand of this figure that is visible, one entry each; follow each arm and list also a third hand") List<String> hands) {
    }

    @JsonPropertyOrder({"figures", "problems", "ok", "mistake", "fix"})
    @LLMSchema(description = "What the check of a character sheet found")
    public record SheetCheck(@LLMField(description = "Every figure of the checked picture, from left to right") List<Figure> figures,
                             @LLMField(description = "Only real mistakes, one short sentence each; empty when there is none") List<String> problems,
                             @LLMField(description = "Whether the sheet can be used") boolean ok,
                             @LLMField(description = "NONE, DETAIL (a thing, a colour, an accessory) or POSE (the figures, the views, limbs, another person, other clothes)") Mistake mistake,
                             @LLMField(description = "One instruction to the image editor, what to change; empty when it is good") String fix) {
    }

    @LLMSchema(description = "Where the texts go")
    public record Bubbles(@LLMField(description = "One for every text, in their order") List<Bubble> bubbles) {
    }

    @JsonPropertyOrder({"x", "y", "mouthX", "mouthY"})
    @LLMSchema(description = "The place of a text, coordinates from 0 to 1000")
    public record Bubble(@LLMField(description = "The centre of the bubble, from the left", minimum = 0, maximum = 1000) int x,
                         @LLMField(description = "The centre of the bubble, from the top", minimum = 0, maximum = 1000) int y,
                         @LLMField(description = "The mouth of the speaker, from the left; 0 when it is not seen", minimum = 0, maximum = 1000) int mouthX,
                         @LLMField(description = "The mouth of the speaker, from the top; 0 when it is not seen", minimum = 0, maximum = 1000) int mouthY) {
    }

    @LLMSchema(description = "The poses of the people of a panel")
    public record Poses(@LLMField(description = "One for every person of the list") List<Pose> people) {
    }

    @JsonPropertyOrder({"name", "posture", "facing", "height", "neck", "rightHand", "leftHand"})
    @LLMSchema(description = "The pose of a person")
    public record Pose(@LLMField(description = "The name as in the list", minLength = 1) String name,
                       @LLMField(description = "What comes nearest") Posture posture,
                       @LLMField(description = "Where the face looks: left and right are the sides of the picture, FRONT is towards the viewer, BACK is away from the viewer") ComicFigure.Facing facing,
                       @LLMField(description = "How tall the person would be standing upright, in the units of the picture") int height,
                       @LLMField(description = "The base of the neck: x and y", minItems = 2, maxItems = 2) List<Integer> neck,
                       @LLMField(description = "Where the person's own right hand is: x and y; empty when it hangs down or rests where the posture puts it", maxItems = 2) List<Integer> rightHand,
                       @LLMField(description = "Where the person's own left hand is: x and y; empty when it hangs down or rests where the posture puts it", maxItems = 2) List<Integer> leftHand) {
    }

    @JsonPropertyOrder({"first", "others"})
    @LLMSchema(description = "The orders of a panel that is drawn in steps")
    public record Steps(@LLMField(description = "The order of the first picture", minLength = 1) String first,
                        @LLMField(description = "One for every person who is added, in the order of the list") List<Added> others) {
    }

    @JsonPropertyOrder({"name", "order"})
    @LLMSchema(description = "A person who is added")
    public record Added(@LLMField(description = "The name as in the list", minLength = 1) String name,
                        @LLMField(description = "What this person does and where", minLength = 1) String order) {
    }

    @LLMSchema(description = "The characters of the script")
    public record Cast(@LLMField(description = "The characters and outfits that are missing in the list, empty when none is") List<Person> characters) {
    }

    @JsonPropertyOrder({"name", "look", "outfits"})
    @LLMSchema(description = "A character")
    public record Person(@LLMField(description = "The name as the script writes it", minLength = 1) String name,
                         @LLMField(description = "How the character always looks, in English, without the name and the clothes; empty for a character of the list") String look,
                         @LLMField(description = "What the character wears, the usual outfit first") List<Outfit> outfits) {
    }

    @JsonPropertyOrder({"look", "clothes", "chosen"})
    @LLMSchema(description = "The character in the picture")
    public record Described(@LLMField(description = "How the character always looks, in English, without the clothes", minLength = 1) String look,
                            @LLMField(description = "The clothes, the shoes and the things worn, with their colours, in English", minLength = 1) String clothes,
                            @LLMField(description = "What of the look and the clothes the picture does not show and you chose, a few words; empty for nothing") String chosen) {
    }

    @JsonPropertyOrder({"name", "clothes"})
    @LLMSchema(description = "An outfit")
    public record Outfit(@LLMField(description = "A short name, for example usual or evening dress", minLength = 1) String name,
                         @LLMField(description = "The clothes with their colours, in English") String clothes) {
    }
}
