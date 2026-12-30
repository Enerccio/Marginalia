package com.github.enerccio.marginalia.extensions.audiobook.audio;

import com.github.enerccio.marginalia.extensions.httphooks.BackendException;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * The optional program <b>ffmpeg</b>, used for what Java can't do here: the audiobook as an {@code .m4b} (AAC audio in an MP4 container with chapters,
 * which Apple Books and most phone audiobook apps read, unlike the chapter frames of an mp3). Without the program the format is not offered; nothing
 * else of the plugin needs it. It is found by the environment variable {@code MARGINALIA_FFMPEG} (a path), else on the {@code PATH}, else in the
 * usual folders (a desktop application started from the Finder or a menu does not get the {@code PATH} of the shell).
 */
public final class Ffmpeg {

    /** AAC at this rate is transparent for speech and a tenth of the size of the wav. */
    static final String BITRATE = "64k";

    /** The mp3 made of a wav for the export: speech does not need more. */
    static final String MP3_BITRATE = "96k";

    /** The longest the conversion of a whole book may take. */
    static final long TIMEOUT_MINUTES = 30;

    private static final List<String> USUAL_FOLDERS = List.of("/opt/homebrew/bin", "/usr/local/bin", "/usr/bin", "/snap/bin", "C:\\ffmpeg\\bin");

    private static volatile Path found;

    private Ffmpeg() {
    }

    /** Whether the program is there; asked again until it is (it may be installed while the application runs). */
    public static boolean available() {
        return locate() != null;
    }

    private static Path locate() {
        Path known = found;
        if (known != null && Files.isExecutable(known)) {
            return known;
        }
        List<Path> candidates = new ArrayList<>();
        String custom = System.getenv("MARGINALIA_FFMPEG");
        if (custom != null && !custom.isBlank()) {
            candidates.add(Path.of(custom));
        }
        List<String> folders = new ArrayList<>();
        String path = System.getenv("PATH");
        if (path != null) {
            folders.addAll(List.of(path.split(java.io.File.pathSeparator)));
        }
        folders.addAll(USUAL_FOLDERS);
        for (String folder : folders) {
            if (!folder.isBlank()) {
                for (String name : List.of("ffmpeg", "ffmpeg.exe")) {
                    try {
                        candidates.add(Path.of(folder).resolve(name));
                    } catch (RuntimeException e) {
                        // not a path on this system
                    }
                }
            }
        }
        for (Path candidate : candidates) {
            if (Files.isRegularFile(candidate) && Files.isExecutable(candidate)) {
                found = candidate;
                return candidate;
            }
        }
        return null;
    }

    /**
     * The file for ffmpeg that names the chapters and the tags ({@code ;FFMETADATA1}): the times are in milliseconds.
     *
     * @param title the title of the book, blank for none
     */
    static String metadata(String title, String author, String album, List<Id3Tag.Chapter> chapters) {
        StringBuilder text = new StringBuilder(";FFMETADATA1\n");
        tag(text, "title", title);
        tag(text, "artist", author);
        tag(text, "album", album);
        tag(text, "genre", "Audiobook");
        for (Id3Tag.Chapter chapter : chapters) {
            text.append("[CHAPTER]\nTIMEBASE=1/1000\nSTART=").append(chapter.startMillis()).append("\nEND=").append(chapter.endMillis()).append('\n');
            tag(text, "title", chapter.title());
        }
        return text.toString();
    }

    private static void tag(StringBuilder text, String key, String value) {
        if (value != null && !value.isBlank()) {
            text.append(key).append('=').append(escape(value)).append('\n');
        }
    }

    /** The characters that mean something in the file are written after a backslash. */
    static String escape(String value) {
        StringBuilder out = new StringBuilder();
        for (char c : value.toCharArray()) {
            switch (c) {
                case '\\', '=', ';', '#' -> out.append('\\').append(c);
                case '\n', '\r' -> out.append("\\\n");
                default -> out.append(c);
            }
        }
        return out.toString();
    }

    /**
     * An input file of ffmpeg, with the options that say what is in it when the file does not (bare samples).
     */
    public record Input(Path file, List<String> options) {

        /** A file ffmpeg recognises by itself (mp3, wav). */
        public static Input of(Path file) {
            return new Input(file, List.of());
        }

        /** Bare samples in the format of a wav, as {@link WavJoiner#joinRaw} writes them. */
        public static Input raw(Path file, WavJoiner.Format format) throws BackendException {
            String samples = switch (format.tag() == 3 ? -format.bits() : format.bits()) {
                case 16 -> "s16le";
                case 24 -> "s24le";
                case 32 -> "s32le";
                case -32 -> "f32le";
                case -64 -> "f64le";
                default -> throw new BackendException("This kind of wav can't be encoded (" + format.bits() + " bits)");
            };
            return new Input(file, List.of("-f", samples, "-ar", String.valueOf(format.sampleRate()), "-ac", String.valueOf(format.channels())));
        }
    }

    /**
     * Makes an m4b of the audio into the file, from file to file (the audio is never in memory). An mp3 is encoded a second time (AAC); samples
     * are encoded once.
     *
     * @param chapters where the chapters are in the audio
     * @throws BackendException when ffmpeg is not there or fails
     */
    public static void m4b(Input audio, String title, String author, String album, List<Id3Tag.Chapter> chapters, Path out) throws BackendException {
        execute(audio, metadata(title, author, album, chapters), M4B_OPTIONS, out);
    }

    /** An mp3 of the audio, from file to file (for the files of the export that are mp3, when the audio is stored as wav). */
    public static void toMp3(Input audio, Path out) throws BackendException {
        execute(audio, null, MP3_OPTIONS, out);
    }

    /** A wav of the audio file in the given format, from file to file (for the audio that was stored as mp3 and has to be joined with wav). */
    public static void toWav(Path audio, WavJoiner.Format format, Path out) throws BackendException {
        execute(Input.of(audio), null, wavOptions(format), out);
    }

    private static final List<String> M4B_OPTIONS = List.of("-map", "0:a", "-map_metadata", "1", "-map_chapters", "1", "-c:a", "aac", "-b:a", BITRATE,
            "-movflags", "+faststart", "-brand", "M4B ", "-f", "ipod");

    private static final List<String> MP3_OPTIONS = List.of("-map", "0:a", "-map_metadata", "-1", "-c:a", "libmp3lame", "-b:a", MP3_BITRATE, "-f", "mp3");

    private static List<String> wavOptions(WavJoiner.Format format) {
        return List.of("-map", "0:a", "-map_metadata", "-1", "-c:a", "pcm_s16le", "-ar", String.valueOf(format.sampleRate()), "-ac",
                String.valueOf(format.channels()), "-f", "wav");
    }

    /** An mp3 of a wav (for the files of the export that are mp3, when the audio is stored as wav). */
    public static byte[] toMp3(byte[] wav) throws BackendException {
        return run(wav, "wav", "mp3", null, MP3_OPTIONS);
    }

    /** A wav of the audio in the given format (for the audio that was stored as mp3 and has to be joined with wav). */
    public static byte[] toWav(byte[] audio, WavJoiner.Format format) throws BackendException {
        return run(audio, AudioKind.of(audio).extension(), "wav", null, wavOptions(format));
    }

    /** A 16-bit mono wav at 24 kHz of any audio ffmpeg reads (for measuring a reference clip). */
    public static byte[] toMonoWav(byte[] audio) throws BackendException {
        return run(audio, AudioKind.of(audio).extension(), "wav", null, List.of("-map", "0:a", "-map_metadata", "-1", "-ac", "1", "-ar", "24000",
                "-c:a", "pcm_s16le", "-f", "wav"));
    }

    /**
     * A reference clip with less steady background: a high-pass under the voice (rumble, hum) and a spectral noise reduction whose floor is the measured
     * level of the quietest parts of the clip. It lowers a steady hiss or hum; music, effects and other voices of a film clip stay. The result is wav at the
     * rate and channels of the clip.
     *
     * @param floorDb the level of the quietest parts of the clip ({@code ClipQuality})
     */
    public static byte[] cleanVoice(byte[] audio, double floorDb) throws BackendException {
        long floor = Math.round(Math.max(-80, Math.min(-20, floorDb)));
        return run(audio, AudioKind.of(audio).extension(), "wav", null, List.of("-map", "0:a", "-map_metadata", "-1", "-af",
                "highpass=f=70,afftdn=nr=12:nf=" + floor + ":gs=10", "-c:a", "pcm_s16le", "-f", "wav"));
    }

    /**
     * A 16-bit wav of the audio with only the range kept ({@code keep}) or with the range cut out, the two sides joined.
     *
     * @param from the start of the range in seconds
     * @param to   the end of the range in seconds
     */
    public static byte[] trim(byte[] audio, double from, double to, boolean keep) throws BackendException {
        String start = String.format(java.util.Locale.ROOT, "%.3f", from);
        String end = String.format(java.util.Locale.ROOT, "%.3f", to);
        String filter = keep ? "atrim=start=" + start + ":end=" + end + ",asetpts=PTS-STARTPTS"
                : "aselect=not(between(t\\," + start + "\\," + end + ")),asetpts=N/SR/TB";
        return run(audio, AudioKind.of(audio).extension(), "wav", null, List.of("-map", "0:a", "-map_metadata", "-1", "-af", filter, "-c:a", "pcm_s16le",
                "-f", "wav"));
    }

    /**
     * A 16-bit wav of the audio with the audio filter applied (a voice shift: {@code VoiceShift.filter()}), at the rate and channels of the audio.
     */
    public static byte[] filter(byte[] audio, String filter) throws BackendException {
        return run(audio, AudioKind.of(audio).extension(), "wav", null, List.of("-map", "0:a", "-map_metadata", "-1", "-af", filter, "-c:a", "pcm_s16le",
                "-f", "wav"));
    }

    /** The filters this ffmpeg was found to have, asked once per program (a build without a library has not its filter). */
    private static final java.util.Map<Path, java.util.Set<String>> FILTERS = new java.util.concurrent.ConcurrentHashMap<>();

    /** Whether ffmpeg is there and has the audio filter ({@code rubberband} needs a build with librubberband). */
    public static boolean hasFilter(String name) {
        Path program = locate();
        if (program == null) {
            return false;
        }
        return FILTERS.computeIfAbsent(program, Ffmpeg::filtersOf).contains(name);
    }

    private static java.util.Set<String> filtersOf(Path program) {
        return listed(program, "-filters");
    }

    private static final java.util.Map<Path, java.util.Set<String>> ENCODERS = new java.util.concurrent.ConcurrentHashMap<>();

    /** The encoders of the picture of a video in the order they are preferred, with their options: H.264 plays everywhere, a build without it has MPEG-4. */
    private static final java.util.Map<String, List<String>> VIDEO_ENCODERS = new java.util.LinkedHashMap<>();

    static {
        VIDEO_ENCODERS.put("libx264", List.of("-preset", "veryfast", "-tune", "stillimage", "-crf", "28"));
        VIDEO_ENCODERS.put("libopenh264", List.of("-b:v", "300k"));
        VIDEO_ENCODERS.put("mpeg4", List.of("-q:v", "6"));
    }

    /** The encoder a video is made with, null when ffmpeg is not there or can't make one. */
    static String videoEncoder() {
        Path program = locate();
        if (program == null) {
            return null;
        }
        java.util.Set<String> have = ENCODERS.computeIfAbsent(program, p -> listed(p, "-encoders"));
        return VIDEO_ENCODERS.keySet().stream().filter(have::contains).findFirst().orElse(null);
    }

    /** Whether ffmpeg is there and can make a video. */
    public static boolean canMakeVideo() {
        return videoEncoder() != null;
    }

    /** Whether the subtitles can be drawn into the picture (a build with libass). */
    public static boolean canBurnSubtitles() {
        return canMakeVideo() && hasFilter("subtitles");
    }

    /**
     * Subtitles of a video that the player can turn on and off.
     *
     * @param webVtt   the subtitles as WebVTT
     * @param title    what the player calls them
     * @param language the ISO 639-2 code, null when it is not known
     */
    public record Track(String webVtt, String title, String language) {
    }

    private static final String BACKGROUND = "0x1b1f27";
    /** How drawn subtitles look: in the middle of the empty picture (10 in the old numbering of the alignments, which this option takes; the
     * sizes are for a picture 288 high). */
    private static final String BURNED_STYLE = "Alignment=10,FontSize=20,MarginL=24,MarginR=24,Outline=1,Shadow=0";

    /**
     * Makes an mp4 of the audio over a plain picture, with chapters and subtitles, from file to file.
     *
     * @param seconds  the length of the audio
     * @param language the ISO 639-2 code of what is spoken, null when it is not known
     * @param tracks   the subtitles beside the picture, the first is on by default
     * @param burned   the subtitles that are drawn into the picture (WebVTT), null for none; needs {@link #canBurnSubtitles()}
     * @throws BackendException when ffmpeg is not there or fails
     */
    public static void video(Input audio, double seconds, String language, String title, String author, String album, List<Id3Tag.Chapter> chapters, List<Track> tracks,
                             String burned, Path out) throws BackendException {
        String encoder = videoEncoder();
        if (encoder == null) {
            throw new BackendException("ffmpeg is not installed, or it can't make a video");
        }
        Path folder = null;
        try {
            folder = Files.createTempDirectory("audiobook-ffmpeg");
            String length = String.format(java.util.Locale.ROOT, "%.3f", seconds);
            // a picture that does not change needs few frames; drawn subtitles change on a frame
            int rate = burned == null ? 5 : 10;
            List<String> arguments = new ArrayList<>(audio.options());
            arguments.addAll(List.of("-i", audio.file().toAbsolutePath().toString()));
            Files.writeString(folder.resolve("chapters.txt"), metadata(title, author, album, chapters), StandardCharsets.UTF_8);
            arguments.addAll(List.of("-i", "chapters.txt", "-f", "lavfi", "-i", "color=c=" + BACKGROUND + ":s=1280x720:r=" + rate + ":d=" + length));
            for (int i = 0; i < tracks.size(); i++) {
                Files.writeString(folder.resolve("track" + i + ".vtt"), tracks.get(i).webVtt(), StandardCharsets.UTF_8);
                arguments.addAll(List.of("-f", "webvtt", "-i", "track" + i + ".vtt"));
            }
            arguments.addAll(List.of("-map", "2:v", "-map", "0:a"));
            for (int i = 0; i < tracks.size(); i++) {
                arguments.addAll(List.of("-map", (i + 3) + ":s"));
            }
            arguments.addAll(List.of("-map_metadata", "1", "-map_chapters", "1"));
            if (burned != null) {
                // the file is named without a folder: nothing in the name has to be escaped for the filter
                Files.writeString(folder.resolve("burned.vtt"), burned, StandardCharsets.UTF_8);
                arguments.addAll(List.of("-vf", "subtitles=f=burned.vtt:force_style='" + BURNED_STYLE + "'"));
            }
            arguments.addAll(List.of("-c:v", encoder));
            arguments.addAll(VIDEO_ENCODERS.get(encoder));
            arguments.addAll(List.of("-pix_fmt", "yuv420p", "-g", String.valueOf(rate * 10), "-c:a", "aac", "-b:a", BITRATE));
            if (language != null) {
                arguments.addAll(List.of("-metadata:s:a:0", "language=" + language));
            }
            if (!tracks.isEmpty()) {
                arguments.addAll(List.of("-c:s", "mov_text"));
            }
            for (int i = 0; i < tracks.size(); i++) {
                Track track = tracks.get(i);
                if (track.language() != null) {
                    arguments.addAll(List.of("-metadata:s:s:" + i, "language=" + track.language()));
                }
                arguments.addAll(List.of("-metadata:s:s:" + i, "title=" + track.title(), "-metadata:s:s:" + i, "handler_name=" + track.title(),
                        "-disposition:s:" + i, i == 0 && burned == null ? "default" : "0"));
            }
            arguments.addAll(List.of("-t", length, "-movflags", "+faststart", "-f", "mp4"));
            // a long book is a long video: at worst as long as listening to it
            launch(folder, arguments, out, TIMEOUT_MINUTES + Math.round(seconds / 60));
        } catch (IOException e) {
            throw new BackendException("ffmpeg could not be run: " + e.getMessage(), e);
        } finally {
            if (folder != null) {
                deleteAll(folder);
            }
        }
    }

    /** The names ffmpeg lists for {@code -filters} or {@code -encoders}. */
    private static java.util.Set<String> listed(Path program, String what) {
        java.util.Set<String> names = new java.util.HashSet<>();
        try {
            Process process = new ProcessBuilder(program.toString(), "-hide_banner", what).redirectErrorStream(true).start();
            try (var reader = new java.io.BufferedReader(new java.io.InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8))) {
                // " ..C rubberband        A->A       Apply time-stretching and pitch-shifting."
                reader.lines().map(String::strip).map(line -> line.split("\\s+")).filter(parts -> parts.length > 2).forEach(parts -> names.add(parts[1]));
            }
            if (!process.waitFor(1, TimeUnit.MINUTES)) {
                process.destroyForcibly();
            }
        } catch (IOException e) {
            return names;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return names;
    }

    /** A 16-bit wav of a flac, at its own sample rate and channels (ComfyUI writes no wav: a Higgs piece comes as flac when the storage is wav). */
    public static byte[] flacToWav(byte[] flac) throws BackendException {
        return run(flac, "flac", "wav", null, List.of("-map", "0:a", "-map_metadata", "-1", "-c:a", "pcm_s16le", "-f", "wav"));
    }

    /** The loudness target of a part is a level a listener does not notice being missed by this much: such audio is left as it is (no second encoding). */
    static final double TOLERANCE_LU = 0.5;

    /** The mp3 of a part that was levelled: speech does not need more, and the pieces were 32 kbps. */
    static final String LEVELLED_MP3_BITRATE = "64k";

    /**
     * What ffmpeg measured of a piece of audio (EBU R128, the first pass of {@code loudnorm}).
     *
     * @param integrated the loudness of the whole in LUFS
     * @param truePeak   the highest peak in dBTP
     * @param range      the loudness range in LU
     * @param threshold  the gate of the measurement in LUFS
     * @param offset     the gain {@code loudnorm} suggests for the target it was asked
     * @param sampleRate the sample rate of the audio in Hz
     */
    public record Loudness(double integrated, double truePeak, double range, double threshold, double offset, int sampleRate) {
    }

    private static final java.util.regex.Pattern SAMPLE_RATE = java.util.regex.Pattern.compile("Audio: [^,]+, (\\d+) Hz");

    /**
     * Measures the loudness of the audio.
     *
     * @param targetLufs the target the suggested offset is worked out for
     * @return the measurement, null when there is nothing to measure (silence, or audio too short to have a loudness)
     * @throws BackendException when ffmpeg is not there or fails
     */
    public static Loudness measure(byte[] audio, double targetLufs) throws BackendException {
        String log = execute(audio, AudioKind.of(audio).extension(), null, null,
                List.of("-map", "0:a", "-af", "loudnorm=I=" + targetLufs + ":TP=-1.5:LRA=11:print_format=json", "-f", "null")).log();
        Double integrated = number(log, "input_i");
        Double peak = number(log, "input_tp");
        Double range = number(log, "input_lra");
        Double threshold = number(log, "input_thresh");
        Double offset = number(log, "target_offset");
        java.util.regex.Matcher rate = SAMPLE_RATE.matcher(log);
        if (integrated == null || peak == null || range == null || threshold == null || offset == null || !rate.find()) {
            return null;
        }
        return new Loudness(integrated, peak, range, threshold, offset, Integer.parseInt(rate.group(1)));
    }

    /** A number of the JSON that {@code loudnorm} prints, null when it is missing or is not a finite number ({@code -inf} for silence). */
    private static Double number(String log, String name) {
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("\"" + name + "\"\\s*:\\s*\"([^\"]+)\"").matcher(log);
        if (!m.find()) {
            return null;
        }
        try {
            double value = Double.parseDouble(m.group(1));
            return Double.isFinite(value) ? value : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /**
     * Levels the audio to the target loudness (EBU R128 {@code loudnorm} in two passes, linear: the dynamics are kept, only the level changes; true peak
     * -1.5 dB), in the kind it is (an mp3 is encoded again, a wav stays PCM) and at its sample rate. Audio that is within {@link #TOLERANCE_LU} of the target
     * and silence are returned as they are.
     *
     * @param targetLufs the loudness to reach, -30 to -10
     * @throws BackendException when ffmpeg is not there or fails
     */
    public static byte[] normalizeLoudness(byte[] audio, double targetLufs) throws BackendException {
        Loudness measured = measure(audio, targetLufs);
        if (measured == null || Math.abs(measured.integrated() - targetLufs) < TOLERANCE_LU) {
            return audio;
        }
        String filter = "loudnorm=I=" + targetLufs + ":TP=-1.5:LRA=11:measured_I=" + measured.integrated() + ":measured_TP=" + measured.truePeak()
                + ":measured_LRA=" + measured.range() + ":measured_thresh=" + measured.threshold() + ":offset=" + measured.offset() + ":linear=true";
        AudioKind kind = AudioKind.of(audio);
        List<String> encoder = kind == AudioKind.WAV ? List.of("-c:a", "pcm_s16le") : List.of("-c:a", "libmp3lame", "-b:a", LEVELLED_MP3_BITRATE);
        List<String> options = new ArrayList<>(List.of("-map", "0:a", "-map_metadata", "-1", "-af", filter, "-ar", String.valueOf(measured.sampleRate())));
        options.addAll(encoder);
        return run(audio, kind.extension(), kind.extension(), null, options);
    }

    /** What an ffmpeg run gave: the output file (null when the output was discarded) and its log, which has the measurements. */
    private record Executed(byte[] output, String log) {
    }

    private static byte[] run(byte[] input, String inputExtension, String outputExtension, String metadata, List<String> options) throws BackendException {
        return execute(input, inputExtension, outputExtension, metadata, options).output();
    }

    /**
     * Runs ffmpeg on one input (and a metadata file when there is text for it) and reads the output file; with no output extension the output is
     * discarded ({@code -f null}, the options must say the format) and only the log is read.
     */
    private static Executed execute(byte[] input, String inputExtension, String outputExtension, String metadata, List<String> options) throws BackendException {
        Path folder = null;
        try {
            folder = Files.createTempDirectory("audiobook-ffmpeg");
            Path in = folder.resolve("in." + inputExtension);
            Path out = outputExtension == null ? null : folder.resolve("out." + outputExtension);
            Files.write(in, input);
            String log = process(folder, Input.of(in), metadata, options, out);
            return new Executed(out == null ? null : Files.readAllBytes(out), log);
        } catch (IOException e) {
            throw new BackendException("ffmpeg could not be run: " + e.getMessage(), e);
        } finally {
            if (folder != null) {
                deleteAll(folder);
            }
        }
    }

    /** Runs ffmpeg from a file to a file; only its log goes through a folder of its own. */
    private static void execute(Input input, String metadata, List<String> options, Path out) throws BackendException {
        Path folder = null;
        try {
            folder = Files.createTempDirectory("audiobook-ffmpeg");
            process(folder, input, metadata, options, out);
        } catch (IOException e) {
            throw new BackendException("ffmpeg could not be run: " + e.getMessage(), e);
        } finally {
            if (folder != null) {
                deleteAll(folder);
            }
        }
    }

    /**
     * Runs ffmpeg on one input (and a metadata file, written into the folder, when there is text for it) into the output file; with no output
     * the output is discarded ({@code -f null}, the options must say the format).
     *
     * @return the log of ffmpeg (it has the measurements)
     */
    private static String process(Path folder, Input input, String metadata, List<String> options, Path out) throws BackendException, IOException {
        List<String> command = new ArrayList<>(input.options());
        command.addAll(List.of("-i", input.file().toAbsolutePath().toString()));
        if (metadata != null) {
            Path meta = folder.resolve("chapters.txt");
            Files.writeString(meta, metadata, StandardCharsets.UTF_8);
            command.addAll(List.of("-i", meta.toString()));
        }
        command.addAll(options);
        return launch(folder, command, out, TIMEOUT_MINUTES);
    }

    /** Runs ffmpeg with the arguments in the folder and waits for it; one that takes too long or is not wanted any more is ended. */
    private static String launch(Path folder, List<String> arguments, Path out, long minutes) throws BackendException, IOException {
        Path program = locate();
        if (program == null) {
            throw new BackendException("ffmpeg is not installed");
        }
        Path log = folder.resolve("ffmpeg.log");
        List<String> command = new ArrayList<>(List.of(program.toString(), "-nostdin", "-hide_banner", "-y"));
        command.addAll(arguments);
        command.add(out == null ? "-" : out.toAbsolutePath().toString());
        Process process = null;
        try {
            process = new ProcessBuilder(command).directory(folder.toFile()).redirectErrorStream(true).redirectOutput(log.toFile()).start();
            if (!process.waitFor(minutes, TimeUnit.MINUTES)) {
                process.destroyForcibly();
                throw new BackendException("ffmpeg did not finish in " + minutes + " minutes");
            }
            if (process.exitValue() != 0 || (out != null && (!Files.isRegularFile(out) || Files.size(out) == 0))) {
                throw new BackendException("ffmpeg failed: " + tail(log));
            }
        } catch (InterruptedException e) {
            process.destroyForcibly();
            Thread.currentThread().interrupt();
            throw new BackendException("Interrupted", e);
        }
        return Files.readString(log, StandardCharsets.UTF_8);
    }

    /** The last lines of the log: the reason is at the end. */
    private static String tail(Path log) {
        try {
            List<String> lines = Files.readAllLines(log, StandardCharsets.UTF_8);
            return String.join(" | ", lines.subList(Math.max(0, lines.size() - 4), lines.size()));
        } catch (IOException | RuntimeException e) {
            return "no log";
        }
    }

    private static void deleteAll(Path folder) {
        try (var files = Files.list(folder)) {
            files.forEach(f -> f.toFile().delete());
        } catch (IOException | RuntimeException e) {
            // a temporary folder that stays is not worth an error
        }
        folder.toFile().delete();
    }
}
