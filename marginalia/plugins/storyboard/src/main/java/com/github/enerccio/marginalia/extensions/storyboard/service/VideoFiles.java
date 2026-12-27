package com.github.enerccio.marginalia.extensions.storyboard.service;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * Makes the preview, the poster and the last frame of a video with the optional program ffmpeg. The kind of the file is read from its first
 * bytes and told to ffmpeg, so a file that is something else (a playlist, which may name other files of the server) is never opened.
 */
public final class VideoFiles {

    /** The longest side of the preview in pixels. */
    static final int PREVIEW_SIDE = 640;
    private static final int TIMEOUT_MINUTES = 10;
    private static final List<String> USUAL_FOLDERS = List.of("/opt/homebrew/bin", "/usr/local/bin", "/usr/bin", "/snap/bin", "C:\\ffmpeg\\bin");
    private static volatile Path found;

    private VideoFiles() {
    }

    /** A kind of video file. */
    public enum Kind {
        MP4("mov", "mp4", "video/mp4"), WEBM("matroska", "webm", "video/webm");

        final String demuxer;
        public final String extension;
        public final String mime;

        Kind(String demuxer, String extension, String mime) {
            this.demuxer = demuxer;
            this.extension = extension;
            this.mime = mime;
        }
    }

    /** The kind of the file, null when it is not an MP4, MOV, WebM or MKV video. */
    public static Kind kindOf(Path file) throws IOException {
        byte[] head;
        try (InputStream in = Files.newInputStream(file)) {
            head = in.readNBytes(12);
        }
        if (head.length == 12 && "ftyp".equals(new String(head, 4, 4, StandardCharsets.ISO_8859_1))) {
            return Kind.MP4;
        }
        return head.length >= 4 && (head[0] & 0xff) == 0x1a && (head[1] & 0xff) == 0x45 && (head[2] & 0xff) == 0xdf && (head[3] & 0xff) == 0xa3
                ? Kind.WEBM : null;
    }

    /** Whether ffmpeg is there; asked again until it is. */
    public static boolean available() {
        return locate() != null;
    }

    private static Path locate() {
        Path known = found;
        if (known != null && Files.isExecutable(known)) {
            return known;
        }
        List<String> candidates = new ArrayList<>();
        String custom = System.getenv("MARGINALIA_FFMPEG");
        if (custom != null && !custom.isBlank()) {
            candidates.add(custom);
        }
        List<String> folders = new ArrayList<>();
        String path = System.getenv("PATH");
        if (path != null) {
            folders.addAll(List.of(path.split(java.util.regex.Pattern.quote(java.io.File.pathSeparator))));
        }
        folders.addAll(USUAL_FOLDERS);
        for (String folder : folders) {
            if (!folder.isBlank()) {
                candidates.add(folder + java.io.File.separator + "ffmpeg");
                candidates.add(folder + java.io.File.separator + "ffmpeg.exe");
            }
        }
        for (String candidate : candidates) {
            try {
                Path program = Path.of(candidate);
                if (Files.isRegularFile(program) && Files.isExecutable(program)) {
                    found = program;
                    return program;
                }
            } catch (RuntimeException e) {
                // not a path on this system
            }
        }
        return null;
    }

    /** A small H.264 and AAC copy that every browser plays. */
    public static void preview(Path video, Kind kind, Path out) throws VideoException {
        run(video, kind, List.of(), List.of("-map", "0:v:0", "-map", "0:a:0?", "-map_metadata", "-1",
                "-vf", "scale='min(" + PREVIEW_SIDE + ",iw)':'min(" + PREVIEW_SIDE + ",ih)':force_original_aspect_ratio=decrease:force_divisible_by=2",
                "-c:v", "libx264", "-preset", "medium", "-crf", "30", "-maxrate", "400k", "-bufsize", "800k", "-pix_fmt", "yuv420p",
                "-c:a", "aac", "-b:a", "48k", "-ac", "1", "-movflags", "+faststart", "-f", "mp4"), out);
    }

    /** The first frame, small. */
    public static void poster(Path video, Kind kind, Path out) throws VideoException {
        run(video, kind, List.of(), List.of("-map", "0:v:0", "-vf", "scale=320:-2", "-frames:v", "1", "-q:v", "5", "-f", "image2", "-c:v", "mjpeg"), out);
    }

    /** The last frame in full size. */
    public static void lastFrame(Path video, Kind kind, Path out) throws VideoException {
        // every frame of the last second is written over the one before it
        run(video, kind, List.of("-sseof", "-1"), List.of("-map", "0:v:0", "-update", "1", "-q:v", "2", "-f", "image2", "-c:v", "mjpeg"), out);
    }

    private static void run(Path video, Kind kind, List<String> inputOptions, List<String> options, Path out) throws VideoException {
        Path program = locate();
        if (program == null) {
            throw new VideoException("ffmpeg is not installed");
        }
        List<String> command = new ArrayList<>(List.of(program.toString(), "-nostdin", "-hide_banner", "-loglevel", "error", "-y",
                "-protocol_whitelist", "file", "-f", kind.demuxer));
        command.addAll(inputOptions);
        command.addAll(List.of("-i", video.toAbsolutePath().toString()));
        command.addAll(options);
        command.add(out.toAbsolutePath().toString());
        Path log = out.resolveSibling(out.getFileName() + ".log");
        try {
            Process process = new ProcessBuilder(command).redirectErrorStream(true).redirectOutput(log.toFile()).start();
            try {
                if (!process.waitFor(TIMEOUT_MINUTES, TimeUnit.MINUTES)) {
                    throw new VideoException("ffmpeg did not finish in " + TIMEOUT_MINUTES + " minutes");
                }
            } finally {
                process.destroyForcibly();
            }
            if (process.exitValue() != 0 || !Files.isRegularFile(out) || Files.size(out) == 0) {
                String text = Files.readString(log, StandardCharsets.UTF_8).strip();
                throw new VideoException("ffmpeg: " + text.substring(Math.max(0, text.length() - 400)));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new VideoException("Interrupted", e);
        } catch (IOException e) {
            throw new VideoException("ffmpeg could not be run: " + e.getMessage(), e);
        }
    }
}
