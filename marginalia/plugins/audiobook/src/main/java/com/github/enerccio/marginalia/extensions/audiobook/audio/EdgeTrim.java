package com.github.enerccio.marginalia.extensions.audiobook.audio;

import java.util.Arrays;

/**
 * Cuts what DramaBox makes before the first word of a piece and after the last one. Every clip begins with 0.5 to 0.9 s of silence, then a background hiss
 * that switches on (-45 to -70 dB), often with breaths or murmurs (up to -38 dB); the first word came 0.7 to 4.2 s into 26 test clips. After the last word
 * the hiss goes on for up to 1.5 s and stops abruptly. The piece starts {@value #KEEP_BEFORE_SECONDS} s before the first 60 ms that lie within
 * {@value #START_RANGE_DB} dB of the loudest part, and ends {@value #KEEP_AFTER_SECONDS} s after the last 60 ms within {@value #END_RANGE_DB} dB of it (a
 * wider range: a last word is often said low), faded in and out, so the soft start and end of a word stay. Nonsense that is as loud as the speech is not
 * cut: the check of the words finds it.
 * <p>
 * {@link BreathTrim} is not for DramaBox: it takes a last word after a pause ("Wait, what?") for the breath Higgs ends with.
 * <p>
 * 16-bit PCM only (what ffmpeg makes of the flac of ComfyUI); other audio, and a clip that is silent all through, is returned as it is.
 */
public final class EdgeTrim {

    static final double WINDOW_SECONDS = 0.02;
    static final double KEEP_BEFORE_SECONDS = 0.15;
    static final double KEEP_AFTER_SECONDS = 0.3;
    static final double FADE_SECONDS = 0.06;
    static final double START_RANGE_DB = 25;
    static final double END_RANGE_DB = 30;
    /** Under this level nothing in the clip is speech. */
    static final double SILENT_DB = -60;
    /** This many windows in a row have to be loud, a click is not a word. */
    private static final int WINDOWS_IN_A_ROW = 3;

    private EdgeTrim() {
    }

    /** The samples ({@code data} of a wav of that format) from just before the first word to just after the last one, faded in and out. */
    public static byte[] trim(WavJoiner.Format format, byte[] data) {
        if (format.bits() != 16 || format.channels() < 1 || data.length < format.blockAlign()) {
            return data;
        }
        double[] db = levels(format, data);
        if (db.length < WINDOWS_IN_A_ROW) {
            return data;
        }
        double[] sorted = db.clone();
        Arrays.sort(sorted);
        // the third loudest window: a single click does not set the level
        double loudest = sorted[sorted.length - WINDOWS_IN_A_ROW];
        int first = firstLoud(db, loudest - START_RANGE_DB);
        int last = lastLoud(db, loudest - END_RANGE_DB);
        if (loudest < SILENT_DB || first < 0 || last < first) {
            return data;
        }
        int frames = data.length / format.blockAlign();
        int window = window(format);
        int start = Math.max(0, first * window - (int) Math.round(KEEP_BEFORE_SECONDS * format.sampleRate()));
        int end = Math.min(frames, (last + 1) * window + (int) Math.round(KEEP_AFTER_SECONDS * format.sampleRate()));
        byte[] out = Arrays.copyOfRange(data, start * format.blockAlign(), end * format.blockAlign());
        fade(format, out, start > 0);
        return out;
    }

    /** Fades the end out, and the start in when something was cut there (a clip that begins with the word keeps its start). */
    private static void fade(WavJoiner.Format format, byte[] out, boolean in) {
        int frames = out.length / format.blockAlign();
        int fade = Math.min(frames / 2, (int) Math.round(FADE_SECONDS * format.sampleRate()));
        for (int i = 0; i < fade; i++) {
            for (int c = 0; c < format.channels(); c++) {
                if (in) {
                    scale(out, i * format.blockAlign() + c * 2, (double) i / fade);
                }
                scale(out, (frames - 1 - i) * format.blockAlign() + c * 2, (double) i / fade);
            }
        }
    }

    private static void scale(byte[] out, int at, double gain) {
        short faded = (short) Math.round(sample(out, at) * gain);
        out[at] = (byte) faded;
        out[at + 1] = (byte) (faded >> 8);
    }

    /** The first window of the first row of loud ones, -1 for none. */
    private static int firstLoud(double[] db, double level) {
        int row = 0;
        for (int w = 0; w < db.length; w++) {
            row = db[w] > level ? row + 1 : 0;
            if (row == WINDOWS_IN_A_ROW) {
                return w - WINDOWS_IN_A_ROW + 1;
            }
        }
        return -1;
    }

    /** The last window of the last row of loud ones, -1 for none. */
    private static int lastLoud(double[] db, double level) {
        int row = 0;
        for (int w = db.length - 1; w >= 0; w--) {
            row = db[w] > level ? row + 1 : 0;
            if (row == WINDOWS_IN_A_ROW) {
                return w + WINDOWS_IN_A_ROW - 1;
            }
        }
        return -1;
    }

    private static int window(WavJoiner.Format format) {
        return Math.max(1, (int) Math.round(WINDOW_SECONDS * format.sampleRate()));
    }

    /** The level of every window in dB, the channels mixed. */
    private static double[] levels(WavJoiner.Format format, byte[] data) {
        int window = window(format);
        double[] db = new double[data.length / format.blockAlign() / window];
        for (int w = 0; w < db.length; w++) {
            double energy = 0;
            for (int i = w * window; i < (w + 1) * window; i++) {
                double sum = 0;
                for (int c = 0; c < format.channels(); c++) {
                    sum += sample(data, i * format.blockAlign() + c * 2) / 32768.0;
                }
                double mono = sum / format.channels();
                energy += mono * mono;
            }
            db[w] = 20 * Math.log10(Math.sqrt(energy / window) + 1e-9);
        }
        return db;
    }

    private static short sample(byte[] data, int at) {
        return (short) ((data[at] & 0xFF) | (data[at + 1] << 8));
    }
}
