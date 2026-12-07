package com.github.enerccio.marginalia.extensions.reviewer.ui.thread;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

/**
 * Avatars of the users of a thread: a small SVG picked by the name, so a user keeps the same one across the thread.
 * A few creatures (an alien, a robot, a cat, a mushroom, a ghost, a frog) in a few colours, some with a hat. The name is
 * never written into the SVG.
 */
public final class Avatars {

    private static final String[] BACKGROUNDS = {"#ffd5c2", "#c9e4ff", "#d6f5d6", "#fbe7a1", "#e8d5ff", "#ffd1e3", "#cdeff0", "#e9e9e9"};
    private static final String[] BODIES = {"#ff4500", "#0079d3", "#46d160", "#ffb000", "#7e53c1", "#ea0027", "#00a6a5", "#5f6368",
            "#ff8717", "#ff66ac"};
    private static final String[] HATS = {"#1a1a1b", "#0079d3", "#ea0027", "#46d160", "#ffb000"};

    private Avatars() {
    }

    /** The avatar of the user as a {@code data:} URI for an image. */
    public static String dataUri(String name) {
        return "data:image/svg+xml;base64," + Base64.getEncoder().encodeToString(svg(name).getBytes(StandardCharsets.UTF_8));
    }

    /** A stable spread of the name, not {@link String#hashCode()} alone: similar names should look different. */
    static int hash(String name) {
        int h = 0x9747b28c;
        for (byte b : (name == null ? "" : name).getBytes(StandardCharsets.UTF_8)) {
            h ^= b;
            h *= 0x5bd1e995;
            h ^= h >>> 15;
        }
        return h & 0x7fffffff;
    }

    static String svg(String name) {
        int h = hash(name);
        String bg = BACKGROUNDS[h % BACKGROUNDS.length];
        String body = BODIES[(h / 7) % BODIES.length];
        String hat = HATS[(h / 71) % HATS.length];
        int kind = (h / 503) % 6;
        boolean withHat = (h / 3011) % 3 == 0 && kind != 3;
        StringBuilder s = new StringBuilder("<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 40 40'>");
        s.append("<circle cx='20' cy='20' r='20' fill='").append(bg).append("'/>");
        switch (kind) {
            case 0 -> alien(s, body);
            case 1 -> robot(s, body);
            case 2 -> cat(s, body);
            case 3 -> mushroom(s, body);
            case 4 -> ghost(s, body);
            default -> frog(s, body);
        }
        if (withHat) {
            s.append("<rect x='12' y='5' width='16' height='3' rx='1' fill='").append(hat).append("'/>")
                    .append("<rect x='15' y='0' width='10' height='6' rx='1' fill='").append(hat).append("'/>");
        }
        return s.append("</svg>").toString();
    }

    private static void eyes(StringBuilder s, int y, String color) {
        s.append("<circle cx='16' cy='").append(y).append("' r='2.2' fill='").append(color).append("'/>")
                .append("<circle cx='24' cy='").append(y).append("' r='2.2' fill='").append(color).append("'/>");
    }

    private static void alien(StringBuilder s, String body) {
        // a round white head with an antenna, the body below
        s.append("<ellipse cx='20' cy='38' rx='11' ry='9' fill='").append(body).append("'/>")
                .append("<line x1='20' y1='13' x2='24' y2='5' stroke='#1a1a1b' stroke-width='1.2'/>")
                .append("<circle cx='24.5' cy='5' r='2.2' fill='").append(body).append("'/>")
                .append("<ellipse cx='20' cy='21' rx='11' ry='8.5' fill='#ffffff' stroke='#1a1a1b' stroke-width='0.8'/>")
                .append("<circle cx='9' cy='17' r='2.4' fill='#ffffff' stroke='#1a1a1b' stroke-width='0.8'/>")
                .append("<circle cx='31' cy='17' r='2.4' fill='#ffffff' stroke='#1a1a1b' stroke-width='0.8'/>");
        eyes(s, 20, body);
        s.append("<path d='M16 25 Q20 28 24 25' stroke='#1a1a1b' stroke-width='1' fill='none'/>");
    }

    private static void robot(StringBuilder s, String body) {
        s.append("<rect x='10' y='31' width='20' height='12' rx='3' fill='").append(body).append("'/>")
                .append("<rect x='10' y='11' width='20' height='17' rx='3' fill='#d7dadc' stroke='#1a1a1b' stroke-width='0.8'/>")
                .append("<rect x='13' y='15' width='14' height='6' rx='2' fill='#1a1a1b'/>")
                .append("<circle cx='17' cy='18' r='1.5' fill='").append(body).append("'/>")
                .append("<circle cx='23' cy='18' r='1.5' fill='").append(body).append("'/>")
                .append("<rect x='15' y='23.5' width='10' height='1.6' rx='0.8' fill='#1a1a1b'/>")
                .append("<line x1='20' y1='11' x2='20' y2='7' stroke='#1a1a1b' stroke-width='1.2'/>")
                .append("<circle cx='20' cy='6' r='1.8' fill='").append(body).append("'/>");
    }

    private static void cat(StringBuilder s, String body) {
        s.append("<ellipse cx='20' cy='39' rx='12' ry='9' fill='").append(body).append("'/>")
                .append("<path d='M10 16 L11 6 L17 12 Z' fill='").append(body).append("'/>")
                .append("<path d='M30 16 L29 6 L23 12 Z' fill='").append(body).append("'/>")
                .append("<circle cx='20' cy='20' r='10' fill='").append(body).append("'/>")
                .append("<ellipse cx='20' cy='23' rx='6' ry='4.5' fill='#ffffff' opacity='0.85'/>");
        eyes(s, 18, "#1a1a1b");
        s.append("<path d='M18.5 22 L21.5 22 L20 23.5 Z' fill='#ff66ac'/>")
                .append("<line x1='8' y1='22' x2='14' y2='23' stroke='#1a1a1b' stroke-width='0.6'/>")
                .append("<line x1='32' y1='22' x2='26' y2='23' stroke='#1a1a1b' stroke-width='0.6'/>");
    }

    private static void mushroom(StringBuilder s, String body) {
        s.append("<rect x='14' y='18' width='12' height='16' rx='5' fill='#f6e7d2' stroke='#1a1a1b' stroke-width='0.8'/>")
                .append("<path d='M5 20 Q20 0 35 20 Z' fill='").append(body).append("' stroke='#1a1a1b' stroke-width='0.8'/>")
                .append("<circle cx='13' cy='14' r='2.2' fill='#ffffff'/>")
                .append("<circle cx='22' cy='9' r='2.6' fill='#ffffff'/>")
                .append("<circle cx='28' cy='16' r='1.8' fill='#ffffff'/>");
        eyes(s, 25, "#1a1a1b");
        s.append("<path d='M17.5 29 Q20 31 22.5 29' stroke='#1a1a1b' stroke-width='0.9' fill='none'/>");
    }

    private static void ghost(StringBuilder s, String body) {
        s.append("<path d='M9 36 L9 19 Q9 7 20 7 Q31 7 31 19 L31 36 L27 33 L23.5 36 L20 33 L16.5 36 L13 33 Z' fill='#ffffff' "
                        + "stroke='#1a1a1b' stroke-width='0.8'/>")
                .append("<ellipse cx='16' cy='19' rx='2' ry='3' fill='").append(body).append("'/>")
                .append("<ellipse cx='24' cy='19' rx='2' ry='3' fill='").append(body).append("'/>")
                .append("<ellipse cx='20' cy='26' rx='2.2' ry='1.8' fill='#1a1a1b'/>");
    }

    private static void frog(StringBuilder s, String body) {
        s.append("<ellipse cx='20' cy='38' rx='13' ry='9' fill='").append(body).append("'/>")
                .append("<ellipse cx='20' cy='23' rx='12' ry='8' fill='").append(body).append("'/>")
                .append("<circle cx='14' cy='15' r='4.5' fill='").append(body).append("'/>")
                .append("<circle cx='26' cy='15' r='4.5' fill='").append(body).append("'/>")
                .append("<circle cx='14' cy='15' r='2.8' fill='#ffffff'/>")
                .append("<circle cx='26' cy='15' r='2.8' fill='#ffffff'/>")
                .append("<circle cx='14.5' cy='15.5' r='1.4' fill='#1a1a1b'/>")
                .append("<circle cx='26.5' cy='15.5' r='1.4' fill='#1a1a1b'/>")
                .append("<path d='M13 25 Q20 30 27 25' stroke='#1a1a1b' stroke-width='1' fill='none'/>")
                .append("<circle cx='11' cy='24' r='1.6' fill='#ff66ac' opacity='0.6'/>")
                .append("<circle cx='29' cy='24' r='1.6' fill='#ff66ac' opacity='0.6'/>");
    }

    /** The icon of a subreddit: a coloured circle with a white mark, by the name. */
    public static String subredditUri(String name) {
        int h = hash(name);
        String bg = BODIES[h % BODIES.length];
        String svg = "<svg xmlns='http://www.w3.org/2000/svg' viewBox='0 0 40 40'><circle cx='20' cy='20' r='20' fill='" + bg + "'/>"
                + "<text x='20' y='26.5' text-anchor='middle' font-family='Arial,Helvetica,sans-serif' font-weight='700' font-size='17' "
                + "fill='#ffffff'>r/</text></svg>";
        return "data:image/svg+xml;base64," + Base64.getEncoder().encodeToString(svg.getBytes(StandardCharsets.UTF_8));
    }
}
