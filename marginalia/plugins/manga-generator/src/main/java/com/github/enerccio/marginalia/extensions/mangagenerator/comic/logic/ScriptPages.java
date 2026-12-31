package com.github.enerccio.marginalia.extensions.mangagenerator.comic.logic;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Takes a script of the manga generator apart into its pages. The script prompt asks for "# PAGE 1" and "## PANEL 1"; other levels of the headings and bold lines
 * ("**Page 1**") are taken as well, because models and own prompts write them.
 */
public final class ScriptPages {

    /** A page of a script. */
    public record ScriptPage(String title, String text) {

        /** How many panels it has: the ones that are called so, else its headings of the second level. */
        public int panels() {
            int named = (int) PANEL.matcher(text).results().count();
            return named > 0 ? named : (int) HEADING.matcher(text).results().count();
        }
    }

    private static final Pattern NAMED_PAGE = Pattern.compile("(?mi)^[ \\t]{0,3}(?:#{1,6}[ \\t]+|\\*\\*)[^\\w\\n]*(page\\s+\\d+.*)$");
    private static final Pattern PAGE = Pattern.compile("(?m)^[ \\t]{0,3}#[ \\t]+(.+)$");
    private static final Pattern PANEL = Pattern.compile("(?mi)^[ \\t]{0,3}(?:#{1,6}[ \\t]+|\\*\\*|[-*][ \\t]+\\*\\*)[^\\w\\n]*panel\\s+\\d+");
    private static final Pattern HEADING = Pattern.compile("(?m)^[ \\t]{0,3}##[ \\t]+\\S");

    private ScriptPages() {
    }

    /** The pages in their order; what stands before the first one belongs to no page. */
    public static List<ScriptPage> split(String script) {
        if (script == null) {
            return List.of();
        }
        List<ScriptPage> named = split(script, NAMED_PAGE);
        return named.isEmpty() ? split(script, PAGE) : named;
    }

    private static List<ScriptPage> split(String script, Pattern heading) {
        List<ScriptPage> pages = new ArrayList<>();
        Matcher matcher = heading.matcher(script);
        int start = -1;
        String title = null;
        while (matcher.find()) {
            add(pages, title, script, start, matcher.start());
            title = matcher.group(1).replaceAll("[*#]+", "").strip();
            start = matcher.start();
        }
        add(pages, title, script, start, script.length());
        return pages;
    }

    private static void add(List<ScriptPage> pages, String title, String script, int start, int end) {
        if (start >= 0) {
            // a chapter or notes after the page don't belong to it
            Matcher other = PAGE.matcher(script);
            int stop = other.find(script.indexOf('\n', start) < 0 ? end : script.indexOf('\n', start)) ? Math.min(end, other.start()) : end;
            ScriptPage page = new ScriptPage(title, script.substring(start, stop).strip());
            if (page.panels() > 0) {
                pages.add(page);
            }
        }
    }
}
