package com.github.enerccio.marginalia.extensions.audiobook.export;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * The subtitles of an audiobook: the lines that are spoken, cut into pieces that fit on the screen, each shown while it is heard. A piece of a long line gets
 * its share of the time of the line by its length (the speech server does not tell when it says which word). Written as WebVTT, which ffmpeg reads.
 */
public final class Subtitles {

    /** The most that is shown at once: two rows. */
    static final int MAX_WIDTH = 84;
    static final int ROW_WIDTH = 42;
    /** A short piece stays on the screen this long, when the pause after it lets it. */
    static final double MIN_SECONDS = 1.2;

    private static final Pattern SENTENCE = Pattern.compile("[.!?…]+[\"'”’»)]*\\s+|[。！？]+[」』”’）]*\\s*");
    private static final Pattern CLAUSE = Pattern.compile("[,;:–—][\"'”’»)]*\\s+|[、，；：]\\s*");
    private static final Pattern SPACE = Pattern.compile("\\s+");

    private Subtitles() {
    }

    /** What is shown from {@code start} to {@code end} (seconds of the whole file). */
    public record Cue(double start, double end, String text) {
    }

    /** The cues of the lines of one part whose audio starts at {@code offset} seconds of the file and ends at {@code limit}. */
    public static List<Cue> cues(List<SpokenLine> lines, boolean original, double offset, double limit) {
        List<Cue> cues = new ArrayList<>();
        for (int i = 0; i < lines.size(); i++) {
            SpokenLine line = lines.get(i);
            String text = clean(original ? line.original() : line.spoken());
            double start = offset + line.start();
            double end = Math.min(limit, offset + line.end());
            if (text.isEmpty() || end <= start) {
                continue;
            }
            List<String> pieces = split(text);
            double all = pieces.stream().mapToInt(Subtitles::width).sum();
            double at = start;
            for (int k = 0; k < pieces.size(); k++) {
                double until = k == pieces.size() - 1 ? end : at + (end - start) * width(pieces.get(k)) / all;
                if (k == pieces.size() - 1 && until - at < MIN_SECONDS) {
                    // into the pause, not into the next line
                    double next = i + 1 < lines.size() ? Math.min(limit, offset + lines.get(i + 1).start()) : limit;
                    until = Math.max(until, Math.min(next, at + MIN_SECONDS));
                }
                cues.add(new Cue(at, until, rows(pieces.get(k))));
                at = until;
            }
        }
        return cues;
    }

    /** The words without the marks of the text (emphasis, headings, code), on one line. */
    static String clean(String text) {
        if (text == null) {
            return "";
        }
        return text.replaceAll("\\*+|`+", "").replaceAll("(?<![\\p{L}\\p{N}])_+(?=\\S)|(?<=\\S)_+(?![\\p{L}\\p{N}])", "").replaceFirst("^\\s*#+\\s*", "")
                .replaceAll("\\p{Cntrl}", " ").replaceAll("\\s+", " ").strip();
    }

    /** The text in pieces of at most {@link #MAX_WIDTH}: cut after a sentence when there is one, else after a clause, else between words, else anywhere. */
    static List<String> split(String text) {
        List<String> pieces = new ArrayList<>();
        String rest = text.strip();
        while (width(rest) > MAX_WIDTH) {
            int cut = cut(rest, MAX_WIDTH);
            pieces.add(rest.substring(0, cut).strip());
            rest = rest.substring(cut).strip();
        }
        if (!rest.isEmpty()) {
            pieces.add(rest);
        }
        return pieces;
    }

    /** Where the text is cut so that what is before it is at most {@code max} wide. */
    private static int cut(String text, int max) {
        int fits = fitting(text, max);
        for (Pattern pattern : List.of(SENTENCE, CLAUSE, SPACE)) {
            // a cut near the start would leave one word on the screen
            int cut = lastEnd(pattern, text, fits, pattern == SPACE ? 1 : fits / 4);
            if (cut > 0) {
                return cut;
            }
        }
        return fits;
    }

    /** The end of the last match whose text (without the space after it) is within {@code fits}, 0 when none is after {@code least}. */
    private static int lastEnd(Pattern pattern, String text, int fits, int least) {
        Matcher matcher = pattern.matcher(text);
        int found = 0;
        while (matcher.find()) {
            if (matcher.start() + matcher.group().strip().length() > fits) {
                break;
            }
            if (matcher.end() < text.length() && matcher.end() >= least) {
                found = matcher.end();
            }
        }
        return found;
    }

    /** How many chars of the text are at most {@code max} wide (at least one character). */
    private static int fitting(String text, int max) {
        int width = 0;
        int at = 0;
        while (at < text.length()) {
            int c = text.codePointAt(at);
            width += width(c);
            if (width > max && at > 0) {
                return at;
            }
            at += Character.charCount(c);
        }
        return text.length();
    }

    /** A piece that is wider than a row in two rows of about the same length. */
    static String rows(String piece) {
        int width = width(piece);
        if (width <= ROW_WIDTH) {
            return piece;
        }
        int middle = fitting(piece, (width + 1) / 2);
        int best = -1;
        Matcher spaces = SPACE.matcher(piece);
        while (spaces.find()) {
            if (best < 0 || Math.abs(spaces.start() - middle) < Math.abs(best - middle)) {
                best = spaces.start();
            }
        }
        if (best < 0 || Math.max(width(piece.substring(0, best)), width(piece.substring(best))) > MAX_WIDTH * 3 / 4) {
            // no spaces (Japanese, Chinese): the middle
            best = middle;
        }
        return piece.substring(0, best).strip() + "\n" + piece.substring(best).strip();
    }

    /** The width of the text in narrow letters: a wide one (Han, kana, Hangul) takes the room of two. */
    static int width(String text) {
        return text.codePoints().map(Subtitles::width).sum();
    }

    private static int width(int c) {
        if (Character.getType(c) == Character.NON_SPACING_MARK) {
            return 0;
        }
        return switch (Character.UnicodeScript.of(c)) {
            case HAN, HIRAGANA, KATAKANA, HANGUL -> 2;
            default -> c >= 0x3000 && c <= 0x303F || c >= 0xFF01 && c <= 0xFF60 ? 2 : 1;
        };
    }

    /** The cues as a WebVTT file. The text of the book is only text in it: what WebVTT reads as a tag or the arrow of a time is escaped. */
    public static String webVtt(List<Cue> cues) {
        StringBuilder out = new StringBuilder("WEBVTT\n\n");
        for (Cue cue : cues) {
            out.append(time(cue.start())).append(" --> ").append(time(cue.end())).append('\n').append(escape(cue.text())).append("\n\n");
        }
        return out.toString();
    }

    /**
     * Curly braces are commands in the format ffmpeg takes every subtitle through, and its way of escaping them is seen in the subtitles of an mp4: they are
     * written as parentheses.
     */
    static String escape(String text) {
        return text.replace('{', '(').replace('}', ')').replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    static String time(double seconds) {
        long millis = Math.round(Math.max(0, seconds) * 1000);
        return String.format(Locale.ROOT, "%02d:%02d:%02d.%03d", millis / 3_600_000, millis / 60_000 % 60, millis / 1000 % 60, millis % 1000);
    }
}
