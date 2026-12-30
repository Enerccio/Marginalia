package com.github.enerccio.marginalia.extensions.audiobook.label;

import com.github.enerccio.marginalia.extensions.audiobook.translate.SoundTags;
import com.github.enerccio.marginalia.extensions.audiobook.translate.SourceLine;
import com.github.enerccio.marginalia.extensions.audiobook.translate.Translated;
import com.github.enerccio.marginalia.extensions.audiobook.model.BackendConfig;
import com.github.enerccio.marginalia.extensions.audiobook.script.*;
import com.github.enerccio.marginalia.extensions.audiobook.studio.StudioScript;
import com.github.enerccio.marginalia.extensions.audiobook.studio.StudioSegment;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * Makes the script of a part from its pieces and their labels. This is where the book is protected from the model: the words of a piece are the
 * words of the book, a tagged text is taken only when it is the piece plus allowed tags, and a label that is missing or odd becomes the narrator
 * reading neutrally. Who speaks a piece is the model's call, also for narration (a letter in its writer's voice). What the labelling says is turned into what the engine has: the sound tags only for the models that voice them
 * (Turbo, Higgs), the intensity into {@code exaggeration} only for the models that have one, the delivery into Higgs's emotion tokens ({@link HiggsText}) or the direction DramaBox reads
 * ({@link DramaBoxText}). With an emotion model ({@link #emotional}) the emotional speech of a book read by another model is spoken by DramaBox.
 */
public final class ScriptFromLabels {

    public static final String NARRATOR = "Narrator";
    public static final double PAUSE_AFTER_HEADING = 1.0;
    public static final double PAUSE_BETWEEN_PARAGRAPHS = 0.6;
    public static final double PAUSE_BEFORE_ATTRIBUTION = 0.12;
    public static final double PAUSE_DEFAULT = 0.25;

    /** "he said", "Marta whispered": speech followed by it is one breath. */
    private static final Pattern ATTRIBUTION = Pattern.compile("^(he|she|they|I|[A-Z][a-zá-ž]+) (said|asked|answered|whispered|murmured)\\b.*");

    private ScriptFromLabels() {
    }

    /** The voice of a piece: who says it, how, and in which language (null when it is the language of the book). The cast of the book answers. */
    @FunctionalInterface
    public interface VoiceChooser {
        VoiceRef choose(String speaker, Delivery delivery, String language);

        /** The same with the label of the piece (its gender and age of an unnamed speaker, null when the piece has none). */
        default VoiceRef choose(String speaker, Delivery delivery, String language, PieceLabel label) {
            return choose(speaker, delivery, language);
        }

        /** Whether a man or a woman is heard for the speaker, for the models that are told (DramaBox). */
        default Gender gender(String speaker, PieceLabel label) {
            return Gender.orUnknown(label == null ? null : label.gender());
        }
    }

    /**
     * @param text            the text of the part (its hash is what tells that the audio has become stale)
     * @param voice           the voice of a piece (the narrator is {@link #NARRATOR}); the cast of the book
     * @param availableModels the models the user has a backend for: a piece in another script (Japanese in an English book) goes to the multilingual model
     *                        when it is among them, and stays on the model of the book when it is not
     * @param seed            the seed of every piece
     */
    public static PartScript build(String text, List<Piece> pieces, Map<Integer, PieceLabel> labels, BackendConfig backend, VoiceChooser voice,
                                   Set<String> availableModels, int seed) {
        return studio(text, pieces, labels, backend, voice, availableModels, seed).toPartScript();
    }

    public static StudioScript studio(String text, List<Piece> pieces, Map<Integer, PieceLabel> labels, BackendConfig backend, VoiceChooser voice,
                                      Set<String> availableModels, int seed) {
        return studio(text, pieces, labels, backend, voice, availableModels, seed, SpokenForm.DEFAULT);
    }

    /** The same script with what the studio keeps of each segment: the words of the piece, the delivery and the intensity. */
    public static StudioScript studio(String text, List<Piece> pieces, Map<Integer, PieceLabel> labels, BackendConfig backend, VoiceChooser voice,
                                      Set<String> availableModels, int seed, SpokenForm form) {
        return studio(text, pieces, labels, backend, voice, availableModels, seed, form, false);
    }

    /** From this intensity a speech with a mood is emotional: the model for the emotions speaks it. */
    static final double EMOTIONAL_INTENSITY = 0.4;

    /**
     * Whether DramaBox speaks the piece in a book read by another model: direct speech of a character with a mood (not neutral or calm) that is more
     * than a hint, in Latin script (DramaBox speaks English only), with no sound in it (DramaBox has none) and in the voice of a clip (the voices of one
     * server are not on another).
     */
    static boolean emotional(Piece piece, String speaker, Delivery delivery, double intensity, boolean sound, VoiceRef voice) {
        return piece.kind() == Piece.Kind.SPEECH && !NARRATOR.equals(speaker) && delivery != Delivery.NEUTRAL && delivery != Delivery.CALM
                && intensity >= EMOTIONAL_INTENSITY && !sound && Languages.ofScript(piece.text()) == null
                && voice != null && voice.kind() == VoiceRef.Kind.CLIP;
    }

    /**
     * @param emotions whether the user has a DramaBox backend for the emotional speech of books read by another model
     */
    public static StudioScript studio(String text, List<Piece> pieces, Map<Integer, PieceLabel> labels, BackendConfig backend, VoiceChooser voice,
                                      Set<String> availableModels, int seed, SpokenForm form, boolean emotions) {
        return studio(text, pieces, labels, backend, voice, availableModels, seed, form, emotions, null);
    }

    /**
     * @param translated the pieces in the language the book is spoken in, null for the words of the book. The speakers, the delivery, the sounds and the pauses are
     *                   the ones of the book, only the words are the translation's.
     */
    public static StudioScript studio(String text, List<Piece> pieces, Map<Integer, PieceLabel> labels, BackendConfig backend, VoiceChooser voice,
                                      Set<String> availableModels, int seed, SpokenForm form, boolean emotions, Translated translated) {
        // another language than English is spoken by one model, and none of the English rules fits it
        String spokenLanguage = translated == null ? null : translated.code();
        String translatedModel = translated == null ? null : translated.model(backend, availableModels);
        SpokenForm speller = spokenLanguage == null ? form : form.withoutEnglishRules();
        List<StudioSegment> entries = new ArrayList<>();
        // Higgs only: Turbo books keep the script (and the audio) they had
        Map<Integer, String> cues = backend.isHiggs() ? SoundCues.find(pieces, labels, Tags.HIGGS) : Map.of();
        for (int i = 0; i < pieces.size(); i++) {
            Piece piece = pieces.get(i);
            PieceLabel label = labels.get(piece.id());
            String speaker = speaker(piece, label);
            double intensity = label == null ? 0.5 : Math.max(0, Math.min(1, label.intensity()));

            String model = backend.getModel();
            String translation = translated == null ? null : translated.text(piece.id());
            String language = translated == null ? Languages.ofScript(piece.text()) : spokenLanguage;
            // Higgs reads many languages itself: the piece stays with the voice of the book
            if (translated != null) {
                model = translatedModel;
            } else if (language != null && !backend.isHiggs() && availableModels.contains(BackendConfig.MODEL_MULTILINGUAL)) {
                model = BackendConfig.MODEL_MULTILINGUAL;
            } else {
                language = null;
            }
            Delivery delivery = label == null || label.delivery() == null ? Delivery.NEUTRAL : label.delivery();
            VoiceRef chosen = voice.choose(speaker, delivery, language, label);
            if (emotions && language == null && emotional(piece, speaker, delivery, intensity,
                    cues.containsKey(piece.id()) || Tags.count(spoken(piece, label, Tags.forModel(model)), Tags.ALL) > 0, chosen)) {
                model = BackendConfig.MODEL_DRAMABOX;
            }
            boolean turbo = BackendConfig.MODEL_TURBO.equals(model);
            boolean higgs = BackendConfig.MODEL_HIGGS.equals(model);
            boolean drama = BackendConfig.MODEL_DRAMABOX.equals(model);
            // on Higgs whatever the narrator reads is read plainly: no sounds, no mood (also a speech the model left to the narrator)
            boolean plain = higgs && NARRATOR.equals(speaker);
            String words = translation == null ? piece.text() : translation;
            String tagged = plain ? words : spoken(piece, label, Tags.forModel(model));
            if (translation != null && !plain) {
                tagged = SoundTags.transfer(tagged, words);
            }
            String said = speller.apply(plain ? words : withCue(tagged, higgs ? cues.get(piece.id()) : null), piece.heading());
            if (higgs && !said.isEmpty()) {
                // Higgs voices the delivery and the sounds as tokens in the text
                said = HiggsText.render(said, piece.kind() == Piece.Kind.SPEECH && !plain, delivery, intensity);
            }
            if (drama && !said.isEmpty()) {
                // DramaBox is told in words, before the quoted speech
                said = DramaBoxText.render(said, NARRATOR.equals(speaker), voice.gender(speaker, label), piece.kind() == Piece.Kind.SPEECH, delivery, intensity);
            }
            if (said.isEmpty()) {
                // a scene break: nothing is read, the pause before it is longer (and none when nothing follows)
                if (!entries.isEmpty()) {
                    StudioSegment last = entries.getLast();
                    double pause = i == pieces.size() - 1 ? 0 : Math.max(last.entry().pauseAfter(), ScriptBuilder.PAUSE_SCENE_BREAK);
                    entries.set(entries.size() - 1, last.withPause(pause));
                }
                continue;
            }
            entries.add(StudioSegment.made(new ScriptEntry(speaker, said, chosen, model, language,
                    // Turbo, Higgs and DramaBox have no exaggeration: a constant keeps the cache from missing for a value that changes nothing
                    turbo || higgs || drama ? 0.5 : exaggeration(intensity),
                    // DramaBox takes none of these: the same for every backend, so that a change of theirs does not make its pieces again
                    drama ? BackendConfig.DEFAULT_CFG_WEIGHT : backend.getCfgWeight(), drama ? BackendConfig.DEFAULT_TEMPERATURE : backend.getTemperature(),
                    drama ? BackendConfig.DEFAULT_SPEED : backend.getSpeed(), seed, drama ? BackendConfig.DEFAULT_CHUNK_SIZE : backend.getChunkSize(),
                    backend.getFormat(), pause(pieces, i)), piece.text(), delivery.name(), intensity, translation));
        }
        return new StudioScript(entries, Hashes.sha256(text == null ? "" : text), StudioScript.Status.DRAFT,
                translated == null ? null : translated.language());
    }

    /** A piece that starts with an italic span: {@code *...*}, {@code _..._} (also bold): the form of a thought or a letter, and of an emphasis. */
    private static final Pattern STARTS_ITALIC = Pattern.compile("^[*_]{1,3}[^*_\\s].*?[*_]{1,3}");

    /** The pieces as lines to translate, each with who says it. */
    public static List<SourceLine> lines(List<Piece> pieces, Map<Integer, PieceLabel> labels) {
        return pieces.stream().map(piece -> {
            String speaker = speaker(piece, labels.get(piece.id()));
            return new SourceLine(piece.id(), piece.text(), NARRATOR.equals(speaker) ? null : speaker);
        }).toList();
    }

    /**
     * Who says a piece. The model decides who says speech. Narration is the narrator, also when it is told from a character's point of view
     * ("She watched as Percy..."): it is somebody else only when the model names a character <i>and</i> the piece starts in italics, which is how a
     * thought or a letter is written. Without that mark the answer of the model is not trusted (it takes the character the narration is about).
     */
    static String speaker(Piece piece, PieceLabel label) {
        if (label == null || label.speaker() == null || label.speaker().isBlank() || NARRATOR.equalsIgnoreCase(label.speaker().strip())) {
            return NARRATOR;
        }
        if (piece.kind() == Piece.Kind.NARRATION && !STARTS_ITALIC.matcher(piece.text()).find()) {
            return NARRATOR;
        }
        return label.speaker().strip();
    }

    /** The exaggeration of a piece of that intensity, for the models that have one. */
    public static double exaggeration(double intensity) {
        return Math.round((0.4 + 0.5 * Math.max(0, Math.min(1, intensity))) * 100) / 100.0;
    }

    /**
     * The words of the piece, with the tags of the model when they are valid and the engine can use them. A tagged text that differs in any word
     * from the piece (or has a bracket that is not an allowed tag) is thrown away.
     */
    static String spoken(Piece piece, PieceLabel label, List<String> tags) {
        if (tags.isEmpty() || piece.kind() != Piece.Kind.SPEECH || label == null || label.taggedText() == null || label.taggedText().isBlank()) {
            return piece.text();
        }
        String tagged = label.taggedText().strip();
        if (Tags.count(tagged, tags) == 0 || !Tags.onlyAllowed(tagged, tags)) {
            return piece.text();
        }
        return PieceSplitter.normalize(tagged).equals(PieceSplitter.normalize(piece.text())) ? tagged : piece.text();
    }

    /** The words with the sound the narration gives them ({@link SoundCues}) at their start, unless the model put a tag in already. */
    static String withCue(String spoken, String cue) {
        return cue == null || Tags.count(spoken, Tags.ALL) > 0 ? spoken : "[" + cue + "] " + spoken;
    }

    /** The pause after piece {@code i}, by where it is: after a heading, between paragraphs, before "he said", else a breath. */
    static double pause(List<Piece> pieces, int i) {
        if (i == pieces.size() - 1) {
            return 0;
        }
        Piece piece = pieces.get(i);
        Piece next = pieces.get(i + 1);
        if (piece.heading()) {
            return PAUSE_AFTER_HEADING;
        }
        if (next.paragraph() != piece.paragraph()) {
            return PAUSE_BETWEEN_PARAGRAPHS;
        }
        if (piece.kind() == Piece.Kind.SPEECH && next.kind() == Piece.Kind.NARRATION && ATTRIBUTION.matcher(next.text()).matches()) {
            return PAUSE_BEFORE_ATTRIBUTION;
        }
        return PAUSE_DEFAULT;
    }
}
