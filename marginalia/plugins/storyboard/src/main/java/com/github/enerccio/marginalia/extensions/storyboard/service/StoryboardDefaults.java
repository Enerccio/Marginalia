package com.github.enerccio.marginalia.extensions.storyboard.service;

import com.github.enerccio.marginalia.extensions.storyboard.model.ProfileKind;

/** The built-in prompts; a subclass for each prompt language. */
public class StoryboardDefaults {

    // the names of the blocks of a request, the same in every language
    public static final String STORY = "STORY";
    public static final String DESCRIPTION = "SCENE DESCRIPTION";
    public static final String LORE = "BACKGROUND LORE";
    public static final String SCRIPT = "SCRIPT";
    public static final String CAST = "CAST";
    public static final String LOCKED = "LOCKED CLIPS";
    public static final String CLIPS = "CLIPS";

    /** Puts the names of the blocks into a prompt. */
    protected static String blocks(String prompt) {
        return prompt.formatted(STORY, DESCRIPTION, LORE, SCRIPT, CAST, LOCKED, CLIPS);
    }

    public String scriptPrompt() {
        return blocks("""
                You are a screenwriter. Adapt the parts of the %1$s you are told to into the script of one scene of a film.

                - Follow the %2$s, if there is one: it says what the author wants to see. When it names a passage, the script begins and ends with that passage; leave out everything before and after it, also when the parts have more.
                - Keep the events in the order of the story and add none. Turn thoughts and narration into what a camera sees and a microphone hears.
                - Write each beat in full, three to five sentences also when it is short: who does what and how; where they are and what is around them; posture, hands, face; what moves, breaks or changes, and how the beat ends. Use the concrete details of the story. Whoever reads only the script must be able to picture it.
                - A beat is one moment with one action or one short line, and has its length in square brackets, from 0.5 to 5 seconds: how long it takes on the screen. A glance or a blow is short, a slow move or a spoken line longer (about two words for each second). The sentences describe this moment more closely, they do not add actions: waking up, sitting up and looking around are three beats. Write as many beats as the scene needs.
                - Take the look of the characters and places from the %3$s and the story.

                Write exactly this structure, in Markdown, and nothing before or after it:

                ## Setting
                Where and when, the light, the mood.

                ## Present
                - Name: what they wear and carry in this scene

                ## Beats
                1. [3.5 s] What happens, in the present tense, in three to five full sentences about this one action: how it is done; the posture, hands and face; what is around and how it moves; how it ends. The next action is the next beat.
                   - Name: "What they say" (how)
                   - Sound: what is heard""");
    }

    public String castPrompt() {
        return blocks("""
                List the characters and the places that are seen in the %4$s and are not in the %5$s yet, each with a fixed look for a video model. Take the look from the %3$s, the script and the %1$s; where they say nothing, choose something plain that fits.

                For each entry:
                - name: as the script writes it
                - kind: CHARACTER or PLACE
                - look: one phrase of 15 to 25 words in {{language}} that can stand inside a sentence, without the name. A character: age, build, skin, hair, face, clothes. A place: kind of place, materials, colours, what stands there. Only what stays the same in every scene: no action, mood or light, no dirt, wet or damage, nothing held, put on or put down.
                - label: 3 to 6 words in {{language}} that tell the entry apart from the others, such as "the woman in the red coat\"""");
    }

    public String clipsPrompt() {
        return blocks("""
                Break the %4$s down into the clips of a video, in order. A clip shows one action with at most one move of the camera and is at most {{seconds}} seconds long. A beat is usually one clip, with the length the script gives in square brackets; use several only when it needs a cut, and share the length among them. Cover every beat of the script.

                If there are %6$s, the author keeps them as they are: write no clips for what they already show.

                {{rules}}""");
    }

    public String editPrompt() {
        return blocks("""
                Work on one clip of a video: the one marked with >>> in the %7$s. The others are there so that yours fits between them; do not repeat what they show.

                {{task}}

                Instruction of the author: {{instruction}}

                {{rules}}""");
    }

    /** What {@code {{rules}}} of the two prompts of the clips stands for. */
    public String clipRules() {
        return blocks("""
                The fields of a clip:
                - title: a few words
                - beat: the number of the beat of the script it belongs to
                - seconds: the length, from 0.5; the one of the beat, longer only when the spoken lines need it
                - shot: the size and the angle of the shot
                - camera: the one move of the camera, or that it does not move
                - action: what happens, in the present tense
                - light: the light and the mood
                - characters, place: the names as the %5$s has them
                - lookNotes: what differs from the look in the %5$s in this clip, such as dirt, wet clothes or a thing in the hand; empty when nothing does, never the look itself
                - dialogue: the lines word for word, at most two words for each second; delivery is the voice and the way of speaking, such as "low and hoarse", never a name; split longer lines over several clips
                - sound: the other sounds
                - continues: true only when the picture runs on from the last frame of the clip before without a cut, in the same place and the same shot; false at every new shot
                - endState: who is where, and how, when the clip ends
                - prompt: the text for the video model
                - negativePrompt: what must not be seen, or empty

                The prompt:
                - Write it in {{language}}; the spoken lines stay in their own language.
                - The video model knows nothing of the story or of the other clips: say everything that is seen. Never write "as before".
                - Write the name of everyone and every place of the %5$s in square brackets, such as [Mira]. The brackets are replaced with the look, so do not describe that look yourself. It is long: mention each name first where a long phrase reads well, and write "the hands of [Mira]", never "[Mira]'s hands". Outside of the spoken lines, never write a name without its brackets.
                - Say what the lookNotes say too, in words that fit the sentence.
                - {{style}}""");
    }

    public String task(ClipTask task) {
        return switch (task) {
            case REWRITE -> "Write the clip again as the instruction says. Keep what the instruction does not touch. Answer with one clip.";
            case PROMPT -> "The author changed the fields of the clip. Write a new prompt that shows exactly these fields and leave the fields as they are. Answer with one clip.";
            case SPLIT -> "Split the clip into two that show the same together, each with a length of its own. The second continues the first unless a cut is better. Answer with two clips.";
            case MERGE -> "Merge the clip with the one right after it into a single clip that shows what matters of both. Answer with one clip.";
            case INSERT -> "Write a new clip that comes right after the marked one and before the next. Answer with only the new clip.";
        };
    }

    public String style(ProfileKind kind) {
        return switch (kind) {
            case GENERAL -> "Style: two to five plain sentences: the shot, who and where, the action, the camera, the light.";
            case LTX2 -> "Style: one flowing paragraph of four to eight sentences in the present tense, in the order things happen. Name the shot first, then the scene, the action, the camera and the light. Describe the sounds, and put the spoken lines in quotation marks with the voice that says them.";
            case WAN22 -> "Style: 80 to 120 words: the subject, the scene, the motion, the camera, the light, the look of the picture. The model makes no sound, so leave out speech and sounds; a speaking character moves the lips.";
            case CUSTOM -> "Style: plain descriptive sentences: the shot, who and where, the action, the camera, the light, the sound.";
        };
    }
}
