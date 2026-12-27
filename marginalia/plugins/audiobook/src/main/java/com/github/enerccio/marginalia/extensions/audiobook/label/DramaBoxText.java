package com.github.enerccio.marginalia.extensions.audiobook.label;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * The prompt DramaBox reads for a piece: a direction and the speech in double quotation marks, {@code A woman says angrily, "Get out."}. What is inside
 * the marks is spoken, what is outside is acted, so the words of the book always go inside and never hold a double mark of their own. The directions are
 * a fixed, plain set, one per delivery: in the tests the freely written ones ("A woman snaps angrily,") came with most of the nonsense the model put in
 * front of the speech. There are no sounds: a sound tag is left out. The result is the text of the script entry, so the studio shows exactly what is sent.
 */
public final class DramaBoxText {

    /** Below this intensity a delivery is not voiced, as for Higgs. */
    static final double MIN_INTENSITY = HiggsText.MIN_INTENSITY;
    /** The most characters of speech in one prompt: about 17 s, the model was trained on clips of up to about 20 s. */
    public static final int MAX_SPEECH = 240;

    private static final String READS = "reads aloud in an even, unhurried voice";
    private static final String NARRATOR = "A narrator reads in an even, unhurried voice";
    private static final String SAYS = "says";

    private static final Map<Delivery, String> DELIVERY = Map.ofEntries(
            Map.entry(Delivery.CALM, "says calmly"),
            Map.entry(Delivery.TENSE, "says tensely"),
            Map.entry(Delivery.SAD, "says sadly"),
            Map.entry(Delivery.ANGRY, "says angrily"),
            Map.entry(Delivery.JOYFUL, "says happily"),
            Map.entry(Delivery.AMUSED, "says with amusement"),
            Map.entry(Delivery.WHISPER, "whispers"),
            Map.entry(Delivery.SHOUT, "shouts"),
            Map.entry(Delivery.FEARFUL, "says fearfully"),
            Map.entry(Delivery.SURPRISED, "says in surprise"),
            Map.entry(Delivery.TENDER, "says tenderly"),
            Map.entry(Delivery.SARCASTIC, "says sarcastically"),
            Map.entry(Delivery.PLEADING, "says pleadingly"),
            Map.entry(Delivery.DESPERATE, "says desperately"),
            Map.entry(Delivery.DISGUSTED, "says with disgust"),
            Map.entry(Delivery.AROUSED, "says breathlessly"));

    /** Every direction the plugin writes: only these are replaced, one written by hand stays. */
    private static final Set<String> OWN = own();

    private static final Pattern QUOTED = Pattern.compile("\"([^\"]*)\"");
    private static final Pattern TOKEN = Pattern.compile("<\\|[^|]*\\|>");
    /** The end of a sentence, with a closing mark after it. */
    private static final Pattern SENTENCE_END = Pattern.compile("(?<=[.!?…]|[.!?…]['’)])\\s+");

    private DramaBoxText() {
    }

    /**
     * The prompt of a piece.
     *
     * @param text      the words as they are read (the spoken form applied)
     * @param narrator  the narrator reads it, whatever the delivery
     * @param gender    of the voice; unknown: "a person"
     * @param speech    direct speech: only speech gets the delivery
     * @param intensity how strongly, 0 to 1
     */
    public static String render(String text, boolean narrator, Gender gender, boolean speech, Delivery delivery, double intensity) {
        return direction(narrator, gender, speech, delivery, intensity) + ", \"" + words(text) + "\"";
    }

    /** The direction alone, without the comma before the speech. */
    static String direction(boolean narrator, Gender gender, boolean speech, Delivery delivery, double intensity) {
        if (narrator) {
            return NARRATOR;
        }
        String how = !speech ? READS : delivery == null || intensity < MIN_INTENSITY ? SAYS : DELIVERY.getOrDefault(delivery, SAYS);
        return who(gender) + " " + how;
    }

    private static String who(Gender gender) {
        return switch (Gender.orUnknown(gender)) {
            case MALE -> "A man";
            case FEMALE -> "A woman";
            case UNKNOWN -> "A person";
        };
    }

    private static Set<String> own() {
        Set<String> own = new HashSet<>(Set.of(NARRATOR));
        for (Gender gender : Gender.values()) {
            own.add(who(gender) + " " + READS);
            own.add(who(gender) + " " + SAYS);
            DELIVERY.values().forEach(how -> own.add(who(gender) + " " + how));
        }
        return Set.copyOf(own);
    }

    /** The prompt with another direction (the studio, when the delivery, the intensity or the speaker of a segment changes); one written by hand stays. */
    public static String withDirection(String prompt, boolean narrator, Gender gender, boolean speech, Delivery delivery, double intensity) {
        int quote = prompt.indexOf('"');
        String before = quote < 0 ? "" : prompt.substring(0, quote).strip().replaceFirst(",$", "");
        if (!OWN.contains(before)) {
            return prompt;
        }
        return direction(narrator, gender, speech, delivery, intensity) + ", " + prompt.substring(quote);
    }

    /** The words a prompt has spoken: what is in its double quotation marks, else (there are none) all of it. */
    public static String speech(String prompt) {
        String text = straight(prompt);
        Matcher quoted = QUOTED.matcher(text);
        StringBuilder all = new StringBuilder();
        while (quoted.find()) {
            all.append(all.isEmpty() ? "" : " ").append(quoted.group(1).strip());
        }
        return all.isEmpty() ? text.replace("\"", "").strip() : all.toString();
    }

    /** A text as a prompt on one line (a line break would start another generation); one without quoted speech is said plainly. */
    public static String prompt(String text) {
        String flat = straight(text).replaceAll("\\s+", " ").strip();
        return QUOTED.matcher(flat).find() ? flat : render(flat, false, Gender.UNKNOWN, true, Delivery.NEUTRAL, 0);
    }

    /**
     * The prompts of a speech that is too long for one: the same direction before each, split between sentences (inside one only when it is too long
     * itself). A prompt with several quoted parts is a scene written by hand and stays whole.
     */
    public static List<String> split(String prompt, int max) {
        Matcher quoted = QUOTED.matcher(prompt);
        if (!quoted.find() || quoted.group(1).length() <= max || !prompt.substring(quoted.end()).isBlank()) {
            return List.of(prompt);
        }
        String before = prompt.substring(0, quoted.start());
        List<String> parts = new ArrayList<>();
        StringBuilder part = new StringBuilder();
        for (String sentence : SENTENCE_END.split(quoted.group(1).strip())) {
            for (String bit : shortEnough(sentence, max)) {
                if (!part.isEmpty() && part.length() + 1 + bit.length() > max) {
                    parts.add(part.toString());
                    part.setLength(0);
                }
                part.append(part.isEmpty() ? "" : " ").append(bit);
            }
        }
        parts.add(part.toString());
        return parts.stream().map(words -> before + "\"" + words + "\"").toList();
    }

    /** A sentence in bits of at most {@code max} characters: after a comma or the like in the second half, else between words, else anywhere. */
    private static List<String> shortEnough(String sentence, int max) {
        List<String> bits = new ArrayList<>();
        String rest = sentence.strip();
        while (rest.length() > max) {
            int cut = -1;
            for (int i = max - 1; i >= max / 2; i--) {
                if (",;:–—".indexOf(rest.charAt(i)) >= 0 && i + 1 < rest.length() && rest.charAt(i + 1) == ' ') {
                    cut = i + 1;
                    break;
                }
            }
            if (cut < 0) {
                cut = rest.lastIndexOf(' ', max);
            }
            if (cut <= 0) {
                cut = max;
            }
            bits.add(rest.substring(0, cut).strip());
            rest = rest.substring(cut).strip();
        }
        if (!rest.isEmpty()) {
            bits.add(rest);
        }
        return bits;
    }

    /** The words of the book for inside the quotation marks: on one line, no tags or tokens, a double mark of their own as a single one. */
    static String words(String text) {
        String plain = Tags.strip(TOKEN.matcher(text == null ? "" : text).replaceAll(" "));
        return plain.replaceAll("[\"“”„‟«»]", "'").replaceAll("\\s+", " ").strip();
    }

    private static String straight(String text) {
        return text == null ? "" : text.replaceAll("[“”„‟«»]", "\"");
    }
}
