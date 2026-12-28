package com.github.enerccio.marginalia.extensions.storyboard.service;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.github.enerccio.llm.commons.domain.traits.LLMField;
import com.github.enerccio.llm.commons.domain.traits.LLMSchema;
import com.github.enerccio.marginalia.extensions.storyboard.model.Clip;
import com.github.enerccio.marginalia.extensions.storyboard.model.DialogueLine;

import java.util.ArrayList;
import java.util.List;

/** A clip as the model writes it. */
@JsonPropertyOrder({"title", "beat", "seconds", "shot", "camera", "action", "light", "characters", "place", "lookNotes", "dialogue", "sound", "continues",
        "endState", "prompt", "negativePrompt"})
@LLMSchema(description = "One clip of the video")
public record ClipDraft(
        @LLMField(description = "A few words") String title,
        @LLMField(description = "The number of the beat of the script", minimum = 0) int beat,
        @LLMField(description = "The length in seconds, 0.5 or more", minimum = 0, maximum = 60) double seconds,
        @LLMField(description = "The size and the angle of the shot") String shot,
        @LLMField(description = "The one move of the camera, or that it does not move") String camera,
        @LLMField(description = "What happens") String action,
        @LLMField(description = "The light and the mood") String light,
        @LLMField(description = "The names of the characters that are seen") List<String> characters,
        @LLMField(description = "The name of the place") String place,
        @LLMField(description = "What differs from the look of the cast, or empty") String lookNotes,
        @LLMField(description = "The spoken lines, empty when nobody speaks") List<Line> dialogue,
        @LLMField(description = "The other sounds, or empty") String sound,
        @LLMField(description = "Whether the clip goes on from the last frame of the clip before it") boolean continues,
        @LLMField(description = "Who is where, and how, when the clip ends") String endState,
        @LLMField(description = "The text for the video model, names of the cast in square brackets", minLength = 1) String prompt,
        @LLMField(description = "What must not be seen, or empty") String negativePrompt) {

    @LLMSchema(description = "A spoken line")
    public record Line(@LLMField(description = "Who says it") String speaker, @LLMField(description = "The words") String line,
                       @LLMField(description = "The voice and the way of speaking, or empty; not the name") String delivery) {
    }

    /** Writes what the model said into the clip; the code, the lock, the start image and the videos stay. */
    public void applyTo(Clip clip) {
        clip.title = plain(title);
        clip.beat = Math.max(0, beat);
        clip.seconds = seconds > 0 ? Math.clamp(seconds, 0.5, 60) : 5;
        clip.shot = plain(shot);
        clip.camera = plain(camera);
        clip.action = plain(action);
        clip.light = plain(light);
        clip.characters = new ArrayList<>(characters == null ? List.of() : characters.stream().map(ClipDraft::name)
                .filter(name -> !name.isEmpty() && !name.equalsIgnoreCase(name(place))).toList());
        clip.place = name(place);
        clip.lookNotes = plain(lookNotes);
        clip.dialogue = new ArrayList<>();
        if (dialogue != null) {
            dialogue.stream().filter(line -> line != null && !text(line.line()).isEmpty())
                    .forEach(line -> clip.dialogue.add(new DialogueLine(name(line.speaker()), spoken(line.line()), text(line.delivery()))));
        }
        clip.sound = plain(sound);
        clip.continues = continues;
        clip.continuesCode = null;
        clip.endState = plain(endState);
        applyPrompt(clip);
    }

    /** Writes only the prompt into the clip. */
    public void applyPrompt(Clip clip) {
        clip.prompt = text(prompt);
        clip.negativePrompt = text(negativePrompt);
    }

    /** A name without the brackets, which belong to the prompt only. */
    private static String name(String value) {
        return text(value).replaceAll("^\\[(.*)]$", "$1").strip();
    }

    /** A line without the quotation marks around all of it. */
    private static String spoken(String value) {
        return text(value).replaceAll("^[\"\u201C\u201D]([^\"\u201C\u201D]*)[\"\u201C\u201D]$", "$1").strip();
    }

    /** A field for people to read: the brackets around the names belong to the prompt only. */
    private static String plain(String value) {
        return text(value).replaceAll("\\[([^\\[\\]\\n]{1,80})]", "$1");
    }

    private static String text(String value) {
        return value == null ? "" : value.strip();
    }
}
