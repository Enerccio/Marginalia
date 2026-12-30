package com.github.enerccio.marginalia.extensions.audiobook.script;

import com.github.enerccio.marginalia.extensions.audiobook.translate.Translated;
import com.github.enerccio.marginalia.extensions.audiobook.label.DramaBoxText;
import com.github.enerccio.marginalia.extensions.audiobook.model.BackendConfig;

import com.github.enerccio.marginalia.extensions.audiobook.studio.StudioScript;
import com.github.enerccio.marginalia.extensions.audiobook.studio.StudioSegment;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * Makes a script from the text of a part. This is the plain one: the narrator reads every paragraph, with a pause after a paragraph and a longer
 * one after a heading. The labelling (a voice for each speaker, delivery, sound tags) and the spoken form (numerals, a pronunciation dictionary) come
 * later and replace it; the shape of the result is the same.
 */
public final class ScriptBuilder {

    public static final double PAUSE_AFTER_HEADING = 1.0;
    public static final double PAUSE_AFTER_PARAGRAPH = 0.6;

    private ScriptBuilder() {
    }

    /** The pause that stands for a scene break (a line of asterisks), which is not spoken. */
    public static final double PAUSE_SCENE_BREAK = 1.2;

    /**
     * @param narrator the voice of the narrator
     * @param defaults the backend: its model, format and the defaults of a piece
     * @param seed     the seed of every piece (a fixed one makes the audio reproducible and cacheable)
     */
    public static PartScript narrated(String text, VoiceRef narrator, BackendConfig defaults, int seed) {
        return studio(text, narrator, defaults, seed, SpokenForm.DEFAULT).toPartScript();
    }

    /**
     * The plain script as the studio keeps it: the narrator reads every paragraph, spelled for the ear by {@code spoken}; the words of the book are the
     * {@code source} of each segment. A scene break is not read, it makes the pause before it longer.
     */
    public static StudioScript studio(String text, VoiceRef narrator, BackendConfig defaults, int seed, SpokenForm spoken) {
        return studio(text, narrator, defaults, seed, spoken, null, Set.of());
    }

    /** A paragraph of a part as it is read: its number, its words on one line without the marks of a heading. */
    public record Paragraph(int id, String words, boolean heading) {
    }

    /** The paragraphs of the text that have words. */
    public static List<Paragraph> paragraphs(String text) {
        List<Paragraph> paragraphs = new ArrayList<>();
        for (String paragraph : (text == null ? "" : text).strip().split("\\R\\s*\\R")) {
            String words = paragraph.strip().replaceFirst("^#+\\s*", "").replaceAll("\\s*\\R\\s*", " ").strip();
            if (!words.isEmpty()) {
                paragraphs.add(new Paragraph(paragraphs.size(), words, paragraph.stripLeading().startsWith("#")));
            }
        }
        return paragraphs;
    }

    /**
     * @param translated      the paragraphs in the language the book is spoken in (by the number of the {@link Paragraph}), null for the words of the book
     * @param availableModels the models the user has a backend for (what speaks another language)
     */
    public static StudioScript studio(String text, VoiceRef narrator, BackendConfig defaults, int seed, SpokenForm spoken, Translated translated,
                                      Set<String> availableModels) {
        List<StudioSegment> segments = new ArrayList<>();
        String source = text == null ? "" : text;
        String model = translated == null ? defaults.getModel() : translated.model(defaults, availableModels);
        String language = translated == null ? null : translated.code();
        SpokenForm form = language == null ? spoken : spoken.withoutEnglishRules();
        boolean breakBefore = false;
        for (Paragraph paragraph : paragraphs(text)) {
            boolean heading = paragraph.heading();
            String words = paragraph.words();
            String translation = translated == null ? null : translated.text(paragraph.id());
            String said = form.apply(translation == null ? words : translation, heading);
            if (said.isEmpty()) {
                breakBefore = true;
                if (!segments.isEmpty()) {
                    StudioSegment last = segments.getLast();
                    segments.set(segments.size() - 1, withPause(last, Math.max(last.entry().pauseAfter(), PAUSE_SCENE_BREAK)));
                }
                continue;
            }
            // DramaBox reads a direction before the quoted text, and none of the numbers (the same for every backend, see ScriptFromLabels)
            boolean drama = BackendConfig.MODEL_DRAMABOX.equals(model);
            segments.add(StudioSegment.made(new ScriptEntry("Narrator", drama ? DramaBoxText.render(said, true, null, false, null, 0) : said, narrator,
                    model, language, 0.5, drama ? BackendConfig.DEFAULT_CFG_WEIGHT : defaults.getCfgWeight(),
                    drama ? BackendConfig.DEFAULT_TEMPERATURE : defaults.getTemperature(), drama ? BackendConfig.DEFAULT_SPEED : defaults.getSpeed(), seed,
                    drama ? BackendConfig.DEFAULT_CHUNK_SIZE : defaults.getChunkSize(), defaults.getFormat(),
                    heading ? PAUSE_AFTER_HEADING : PAUSE_AFTER_PARAGRAPH), words, "NEUTRAL", 0.5, translation));
        }
        if (!segments.isEmpty()) {
            // nothing after the last piece
            segments.set(segments.size() - 1, withPause(segments.getLast(), 0));
        }
        return new StudioScript(segments, Hashes.sha256(source), StudioScript.Status.DRAFT, translated == null ? null : translated.language());
    }

    private static StudioSegment withPause(StudioSegment segment, double pause) {
        return segment.withPause(pause);
    }
}
