package com.github.enerccio.marginalia.extensions.audiobook.audio;

import com.github.enerccio.marginalia.extensions.audiobook.audio.BreathTrimTest.Audio;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EdgeTrimTest {

    private static final WavJoiner.Format MONO = BreathTrimTest.MONO;

    private static double seconds(byte[] data) {
        return data.length / 2.0 / BreathTrimTest.RATE;
    }

    private static double trimmed(Audio audio) {
        return seconds(EdgeTrim.trim(MONO, audio.data()));
    }

    @Test
    void silenceAndHissBeforeTheFirstWordAreCut() {
        assertEquals(1.15, trimmed(new Audio().silence(0.6).hiss(1.0, -50).voice(1.0, -20)), 0.03, "150 ms before the word stay");
    }

    @Test
    void aBreathBeforeTheWordIsCutWithTheHiss() {
        assertEquals(1.15, trimmed(new Audio().silence(0.5).hiss(0.4, -55).voice(0.3, -47).hiss(0.5, -55).voice(1.0, -18)), 0.03);
    }

    @Test
    void aWhisperedFirstWordStays() {
        // the words after it are 20 dB louder
        assertEquals(1.95, trimmed(new Audio().silence(0.5).voice(0.5, -38).silence(0.3).voice(1.0, -18)), 0.03);
    }

    @Test
    void aClipThatStartsAtOnceKeepsItsStart() {
        byte[] data = new Audio().voice(1.0, -20).data();

        byte[] out = EdgeTrim.trim(MONO, data);

        assertEquals(data.length, out.length);
        assertArrayEquals(java.util.Arrays.copyOf(data, 4800), java.util.Arrays.copyOf(out, 4800), "not faded in");
    }

    @Test
    void aClickIsNotAWord() {
        assertEquals(1.15, trimmed(new Audio().silence(0.5).voice(0.02, -10).silence(0.8).voice(1.0, -20)), 0.03);
    }

    @Test
    void theHissAfterTheLastWordIsCutButNotALowLastWordAfterAPause() {
        assertEquals(1.3, trimmed(new Audio().voice(1.0, -20).hiss(1.5, -55)), 0.03);
        assertEquals(1.0 + 0.7 + 0.3 + 0.3, trimmed(new Audio().voice(1.0, -10).hiss(0.7, -50).voice(0.3, -37).hiss(1.0, -50)), 0.03);
    }

    @Test
    void theCutsAreFaded() {
        byte[] out = EdgeTrim.trim(MONO, new Audio().hiss(1.0, -46).voice(1.0, -20).hiss(1.0, -52).data());

        assertEquals(0, out[0]);
        assertEquals(0, out[1]);
        assertEquals(0, out[out.length - 1]);
        assertEquals(0, out[out.length - 2]);
    }

    @Test
    void aSilentOrEmptyClipIsLeftAlone() {
        byte[] silent = new Audio().silence(1.0).data();
        byte[] hiss = new Audio().hiss(1.0, -75).data();

        assertSame(silent, EdgeTrim.trim(MONO, silent));
        assertSame(hiss, EdgeTrim.trim(MONO, hiss));
        assertEquals(0, EdgeTrim.trim(MONO, new byte[0]).length);
    }
}
