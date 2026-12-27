package com.github.enerccio.marginalia.extensions.storyboard.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

/** The files made from a video; skipped where ffmpeg is not in the PATH. */
class VideoFilesTest {

    @TempDir
    Path folder;

    /** A video that is red and turns blue for its last half second. */
    private Path video(String name, String... codec) throws Exception {
        Path out = folder.resolve(name);
        List<String> command = new java.util.ArrayList<>(List.of("ffmpeg", "-loglevel", "error", "-f", "lavfi", "-i", "color=red:s=1280x720:d=1.5:r=10",
                "-f", "lavfi", "-i", "color=blue:s=1280x720:d=0.5:r=10", "-filter_complex", "[0][1]concat"));
        command.addAll(List.of(codec));
        command.add(out.toString());
        Process process;
        try {
            process = new ProcessBuilder(command).inheritIO().start();
        } catch (java.io.IOException e) {
            assumeTrue(false, "ffmpeg is not installed");
            return null;
        }
        assertTrue(process.waitFor(1, TimeUnit.MINUTES));
        assumeTrue(process.exitValue() == 0, "this ffmpeg cannot make the video");
        return out;
    }

    private static boolean blue(Path image) throws Exception {
        BufferedImage picture = ImageIO.read(image.toFile());
        int color = picture.getRGB(picture.getWidth() / 2, picture.getHeight() / 2);
        return (color & 0xff) > 150 && (color >> 16 & 0xff) < 100;
    }

    @Test
    void aVideoGetsASmallPreviewAPosterAndItsLastFrame() throws Exception {
        assumeTrue(VideoFiles.available());
        for (Path video : List.of(video("a.mp4", "-pix_fmt", "yuv420p"), video("b.mkv", "-pix_fmt", "yuv420p"))) {
            VideoFiles.Kind kind = VideoFiles.kindOf(video);
            assertNotNull(kind);
            Path preview = folder.resolve("preview.mp4");
            Path poster = folder.resolve("poster.jpg");
            Path last = folder.resolve("last.jpg");
            VideoFiles.preview(video, kind, preview);
            VideoFiles.poster(video, kind, poster);
            VideoFiles.lastFrame(video, kind, last);

            assertEquals(VideoFiles.Kind.MP4, VideoFiles.kindOf(preview));
            assertEquals(320, ImageIO.read(poster.toFile()).getWidth());
            assertFalse(blue(poster));
            assertEquals(1280, ImageIO.read(last.toFile()).getWidth());
            assertTrue(blue(last));

            Path small = folder.resolve("small.jpg");
            VideoFiles.lastFrame(preview, VideoFiles.Kind.MP4, small);
            assertEquals(VideoFiles.PREVIEW_SIDE, ImageIO.read(small.toFile()).getWidth());
        }
    }

    @Test
    void aFileThatIsNoVideoIsRefused() throws Exception {
        Path playlist = folder.resolve("video.mp4");
        Files.writeString(playlist, "#EXTM3U\n#EXTINF:1,\nfile:///etc/passwd\n");
        assertNull(VideoFiles.kindOf(playlist));
        assertNull(VideoFiles.kindOf(Files.createFile(folder.resolve("empty.mp4"))));
        if (VideoFiles.available()) {
            assertThrows(VideoException.class, () -> VideoFiles.preview(playlist, VideoFiles.Kind.MP4, folder.resolve("out.mp4")));
        }
    }

    @Test
    void placeholdersAreReplacedOnce() {
        assertEquals("a {{b}} {{c}}", StoryboardService.fill("{{a}} {{ b }} {{c}}", Map.of("a", "a", "b", "{{b}}")));
    }
}
