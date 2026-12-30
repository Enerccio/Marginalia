package com.github.enerccio.marginalia.extensions.audiobook.export;

import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.service.ExporterService;
import com.github.enerccio.marginalia.extensions.audiobook.AudiobookLog;
import com.github.enerccio.marginalia.extensions.audiobook.audio.Ffmpeg;
import com.github.enerccio.marginalia.extensions.audiobook.translate.BookTranslation;
import com.github.enerccio.marginalia.extensions.httphooks.BackendException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import static com.github.enerccio.marginalia.extensions.audiobook.AudiobookLocalization.*;

/**
 * The audiobook as an export format of the book (the export dialog gives the title, the author, the file name and the range of parts): the audio of the
 * parts that were converted, one file per chapter in a zip, one mp3 with chapter marks, or (when ffmpeg is installed) one m4b
 * or one video with subtitles. A part without audio, or with audio older than its text or its
 * script, is left out and the author is told; nothing is converted by the export. It runs in the request context of the user (the audio is among
 * their resources) and keeps no state between exports.
 */
public final class AudiobookExporter implements ExporterService.Exporter {

    public enum Format {
        ZIP("audiobook-zip", "zip", "application/zip"), MP3("audiobook-mp3", "mp3", "audio/mpeg"), M4B("audiobook-m4b", "m4b", "audio/mp4"),
        VIDEO("audiobook-video", "mp4", "video/mp4");

        /** Whether it can be made here: all but the zip and the mp3 need ffmpeg. */
        public boolean available() {
            return switch (this) {
                case ZIP, MP3 -> true;
                case M4B -> Ffmpeg.available();
                case VIDEO -> Ffmpeg.canMakeVideo();
            };
        }

        private final String id;
        private final String extension;
        private final String mime;

        Format(String id, String extension, String mime) {
            this.id = id;
            this.extension = extension;
            this.mime = mime;
        }
    }

    /**
     * The audio of a part for the export: the file it is stored in (only read), or why there is none.
     *
     * @param title the name of the chapter when it is not the heading in the text of the part (a translated one), null for that
     */
    public record PartAudio(Path audio, String problem, String title) {

        public static PartAudio of(Path audio) {
            return of(audio, null);
        }

        public static PartAudio of(Path audio, String title) {
            return new PartAudio(audio, null, title);
        }

        public static PartAudio missing(String problem) {
            return new PartAudio(null, problem, null);
        }
    }

    /**
     * What is said in the parts, for the subtitles of the video.
     *
     * @param language what the book is translated into, null when its own words are spoken
     */
    public record PartLines(List<SpokenLine> lines, BookTranslation language) {
    }

    private final Format format;
    private final Function<ChatMessage, PartAudio> source;
    private final Function<ChatMessage, PartLines> lines;
    private final boolean burned;

    /** @param source the up to date audio of a part (read for the current user), or the reason there is none */
    public AudiobookExporter(Format format, Function<ChatMessage, PartAudio> source) {
        this(format, source, null, false);
    }

    /**
     * @param lines  what is said in a part and when, null when it is not known; only the video asks
     * @param burned whether the video has the subtitles drawn into the picture
     */
    public AudiobookExporter(Format format, Function<ChatMessage, PartAudio> source, Function<ChatMessage, PartLines> lines, boolean burned) {
        this.format = format;
        this.source = source;
        this.lines = lines;
        this.burned = burned;
    }

    public Format format() {
        return format;
    }

    /** The same export with the subtitles drawn into the picture. */
    public AudiobookExporter withBurnedSubtitles() {
        return new AudiobookExporter(format, source, lines, true);
    }

    @Override
    public String getName() {
        return switch (format) {
            case ZIP -> T.localized(AUDIOBOOK_ZIP);
            case MP3 -> T.localized(AUDIOBOOK_ONE_MP3);
            case M4B -> T.localized(AUDIOBOOK_M4B);
            case VIDEO -> T.localized(AUDIOBOOK_VIDEO);
        };
    }

    @Override
    public String getId() {
        return format.id;
    }

    @Override
    public String getFileExtension() {
        return format.extension;
    }

    @Override
    public String getMimeType() {
        return format.mime;
    }

    /** The chapters of the parts that have audio, and the parts that were left out with the reason. */
    record Gathered(List<AudiobookFiles.Chapter> chapters, List<ChatMessage> parts, List<String> left) {
    }

    /**
     * The whole audiobook, one mp3 with the chapters marked.
     *
     * @param audio a temporary file the caller serves and deletes; null when no part has audio
     * @param left  which parts were left out and why
     */
    public record Whole(Path audio, List<String> left) {
    }

    /** Joins the audio of the parts into one temporary file (the parts without up to date audio are left out and named). */
    public static Whole wholeBook(List<ChatMessage> parts, Function<ChatMessage, PartAudio> source, String book, String author) throws BackendException {
        Gathered gathered = gather(parts, source, () -> {
        });
        if (gathered.chapters().isEmpty()) {
            return new Whole(null, gathered.left());
        }
        Path file;
        try {
            file = Files.createTempFile("audiobook-", ".mp3");
        } catch (IOException e) {
            throw new BackendException("The audiobook could not be made: " + e.getMessage(), e);
        }
        try {
            AudiobookFiles.oneFile(gathered.chapters(), book, author, file);
        } catch (BackendException | RuntimeException e) {
            try {
                Files.deleteIfExists(file);
            } catch (IOException ignored) {
                // a temporary file that stays is not worth hiding the error
            }
            throw e;
        }
        return new Whole(file, gathered.left());
    }

    static Gathered gather(List<ChatMessage> parts, Function<ChatMessage, PartAudio> source, Runnable tick) {
        List<AudiobookFiles.Chapter> chapters = new ArrayList<>();
        List<ChatMessage> taken = new ArrayList<>();
        List<String> left = new ArrayList<>();
        int number = 0;
        for (ChatMessage part : parts) {
            number++;
            PartAudio found = source.apply(part);
            if (found.audio() == null) {
                left.add(number + " (" + found.problem() + ")");
            } else {
                chapters.add(new AudiobookFiles.Chapter(found.title() != null ? found.title()
                        : AudiobookFiles.titleOf(part.getResponse(), number, T.localized(PART_NUMBER)), found.audio()));
                taken.add(part);
            }
            tick.run();
        }
        return new Gathered(chapters, taken, left);
    }

    /** Writes the audiobook straight into the file of the export dialog, from the files of the parts. */
    @Override
    public void exportTo(ExporterService.ExportOptions options, List<ChatMessage> parts, ExporterService.ExportProgress progress, Path target) throws Exception {
        Gathered gathered = gather(parts, source, progress::updateProgress);
        if (gathered.chapters().isEmpty()) {
            String message = gathered.left().isEmpty() ? T.localized(NO_PART_TO_EXPORT)
                    : T.localized(NO_PART_HAS_UP_TO_DATE_AUDIO).formatted(String.join(", ", gathered.left()));
            // nothing to download: the progress window closes and the author is told why, instead of an error page
            progress.stopWithoutResult(message);
            return;
        }
        if (!gathered.left().isEmpty()) {
            String message = T.localized(PARTS_LEFT_OUT_OF_THE_AUDIOBOOK).formatted(String.join(", ", gathered.left()));
            AudiobookLog.get().info("Audiobook export: {}", message);
            progress.warn(message);
        }
        switch (format) {
            case ZIP -> AudiobookFiles.zip(gathered.chapters(), options.bookName(), options.author(), target);
            case MP3 -> AudiobookFiles.oneFile(gathered.chapters(), options.bookName(), options.author(), target);
            case M4B -> AudiobookFiles.m4b(gathered.chapters(), options.bookName(), options.author(), target);
            case VIDEO -> video(gathered, options, progress, target);
        }
    }

    private void video(Gathered gathered, ExporterService.ExportOptions options, ExporterService.ExportProgress progress, Path target) throws BackendException {
        List<AudiobookFiles.VideoChapter> chapters = new ArrayList<>();
        List<String> silent = new ArrayList<>();
        BookTranslation language = null;
        for (int i = 0; i < gathered.chapters().size(); i++) {
            AudiobookFiles.Chapter chapter = gathered.chapters().get(i);
            PartLines said = lines == null ? null : lines.apply(gathered.parts().get(i));
            if (said == null) {
                silent.add(chapter.title());
            } else if (said.language() != null) {
                language = said.language();
            }
            chapters.add(new AudiobookFiles.VideoChapter(chapter, said == null ? List.of() : said.lines()));
        }
        if (!silent.isEmpty()) {
            progress.warn(T.localized(PARTS_WITHOUT_SUBTITLES).formatted(String.join(", ", silent)));
        }
        AudiobookFiles.SubtitleNames names = language == null
                ? new AudiobookFiles.SubtitleNames(T.localized(SUBTITLES), null, null, burned)
                : new AudiobookFiles.SubtitleNames(language.name(), language.code(), T.localized(ORIGINAL_TEXT), burned);
        AudiobookFiles.video(chapters, options.bookName(), options.author(), names, target);
    }
}
