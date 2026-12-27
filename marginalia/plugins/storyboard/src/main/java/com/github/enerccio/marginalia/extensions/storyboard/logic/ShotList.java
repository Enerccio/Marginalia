package com.github.enerccio.marginalia.extensions.storyboard.logic;

import com.github.enerccio.marginalia.extensions.storyboard.model.CastEntry;
import com.github.enerccio.marginalia.extensions.storyboard.model.Clip;
import com.github.enerccio.marginalia.extensions.storyboard.model.DialogueLine;
import com.github.enerccio.marginalia.extensions.storyboard.model.Scene;
import com.github.enerccio.marginalia.extensions.storyboard.model.TargetProfile;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.util.List;
import java.util.function.Function;

/** The clips as they leave the application: for a reader, and for the program that makes the videos. */
public final class ShotList {

    private ShotList() {
    }

    /** The prompts alone, each under the name of its file. */
    public static String prompts(List<Scene> scenes, List<CastEntry> cast) {
        StringBuilder text = new StringBuilder();
        for (Scene scene : scenes) {
            for (Clip clip : scene.clips) {
                text.append("### ").append(ClipCodes.fileName(scene, clip)).append("\n").append(PromptText.expand(clip.prompt, cast)).append("\n\n");
            }
        }
        return text.toString().strip();
    }

    public static String markdown(List<Scene> scenes, List<CastEntry> cast, TargetProfile profile) {
        StringBuilder text = new StringBuilder();
        for (Scene scene : scenes) {
            text.append("# ").append(scene.title).append("\n\n");
            int number = 1;
            for (Clip clip : scene.clips) {
                text.append("## ").append(number++).append(". ").append(clip.title).append(" (`").append(ClipCodes.fileName(scene, clip)).append("`)\n\n");
                line(text, "Length", seconds(clip.seconds) + " s, " + profile.frames(clip.seconds) + " frames");
                line(text, "Shot", clip.shot);
                line(text, "Camera", clip.camera);
                line(text, "Action", clip.action);
                line(text, "Light", clip.light);
                line(text, "Characters", String.join(", ", clip.characters));
                line(text, "Place", clip.place);
                line(text, "Look", clip.lookNotes);
                for (DialogueLine line : clip.dialogue) {
                    line(text, line.speaker, "\"" + line.line + "\"" + (line.delivery.isBlank() ? "" : " (" + line.delivery + ")"));
                }
                line(text, "Sound", clip.sound);
                line(text, "Start", clip.continues ? "continues the clip before" : "cut");
                line(text, "End", clip.endState);
                text.append("\n> ").append(PromptText.expand(clip.prompt, cast).replaceAll("\\R", "\n> ")).append("\n\n");
                if (!clip.negativePrompt.isBlank()) {
                    line(text, "Negative prompt", clip.negativePrompt);
                    text.append("\n");
                }
            }
        }
        return text.toString().strip() + "\n";
    }

    private static void line(StringBuilder text, String label, String value) {
        if (value != null && !value.isBlank()) {
            text.append("- **").append(label).append("**: ").append(value.strip().replaceAll("\\s*\\R\\s*", " ")).append("\n");
        }
    }

    private static String seconds(double value) {
        return value == Math.rint(value) ? String.valueOf((long) value) : String.valueOf(value);
    }

    /**
     * One object for each clip, with what a script needs to run it.
     *
     * @param imageName the name of the file of an image by its uuid, null for an image that is not exported
     */
    public static String json(List<Scene> scenes, List<CastEntry> cast, TargetProfile profile, Function<String, String> imageName) {
        JsonArray clips = new JsonArray();
        for (Scene scene : scenes) {
            String before = null;
            for (Clip clip : scene.clips) {
                JsonObject item = new JsonObject();
                item.addProperty("code", clip.code);
                item.addProperty("fileName", ClipCodes.fileName(scene, clip));
                item.addProperty("scene", scene.title);
                item.addProperty("title", clip.title);
                item.addProperty("prompt", PromptText.expand(clip.prompt, cast));
                item.addProperty("negativePrompt", clip.negativePrompt);
                item.addProperty("seconds", clip.seconds);
                item.addProperty("frames", profile.frames(clip.seconds));
                item.addProperty("fps", profile.fps);
                item.addProperty("width", profile.width);
                item.addProperty("height", profile.height);
                item.addProperty("sound", profile.sound);
                if (clip.continues && before != null) {
                    item.addProperty("continues", before);
                }
                if (clip.startImage != null && imageName.apply(clip.startImage) != null) {
                    item.addProperty("startImage", imageName.apply(clip.startImage));
                }
                JsonArray references = new JsonArray();
                for (CastEntry entry : cast) {
                    boolean used = clip.characters.stream().anyMatch(name -> PromptText.find(cast, name) == entry)
                            || PromptText.find(cast, clip.place) == entry;
                    if (used && entry.image != null && imageName.apply(entry.image) != null) {
                        JsonObject reference = new JsonObject();
                        reference.addProperty("name", entry.name);
                        reference.addProperty("image", imageName.apply(entry.image));
                        references.add(reference);
                    }
                }
                if (!references.isEmpty()) {
                    item.add("referenceImages", references);
                }
                clips.add(item);
                before = clip.code;
            }
        }
        JsonObject file = new JsonObject();
        file.addProperty("version", 1);
        file.add("clips", clips);
        return new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create().toJson(file);
    }
}
