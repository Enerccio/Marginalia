package com.github.enerccio.marginalia.domain.service.pages;

import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * The {@code [[links]]} between pages ({@code Page}), pure logic. A link names a page by its title:
 * <ul>
 *     <li>{@code [[Title]]}: the page of the same namespace (the namespace of the page the link is in);</li>
 *     <li>{@code [[global:Title]]}: a page of the global notes;</li>
 *     <li>{@code [[<object uuid>:Title]]}: a page of the namespace of that object, for example a page of the notes of a book
 *     from the global notes;</li>
 *     <li>{@code [[...|shown text]]}: the same, showing the text after the bar.</li>
 * </ul>
 * A title may contain a colon: only {@code global} or a uuid before the first colon names a namespace.
 */
public final class PageLinks {

    public static final int MAX_TITLE = 120;

    /** The prefix of a link to a page of the global notes. */
    public static final String GLOBAL = "global";

    /** What the address of a link of the rendered page starts with; the namespace, a slash and the encoded title follow. */
    public static final String HREF_PREFIX = "#page:";

    /** {@code [[...]]}: the group is all that is between the brackets. */
    private static final Pattern LINK = Pattern.compile("\\[\\[([^\\[\\]\\r\\n]{1," + (2 * MAX_TITLE + 40) + "}?)]]");

    private static final Pattern UUID = Pattern.compile("[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}");

    private PageLinks() {
    }

    /**
     * Where a link leads.
     *
     * @param namespace the object uuid of the namespace, {@code null} for the global notes
     * @param title     the title of the page
     */
    public record Target(String namespace, String title) {

        /** Whether this names the page (the title is compared ignoring the case and the spaces around it). */
        public boolean names(String pageNamespace, String pageTitle) {
            return Objects.equals(namespace, pageNamespace) && pageTitle != null && title.equalsIgnoreCase(pageTitle.strip());
        }
    }

    /** The parts of a link: the namespace it names ({@code explicit}), the title and the text it shows ({@code null}: the title). */
    private record Parts(boolean explicit, String namespace, String title, String shown) {

        static Parts of(String inner) {
            int bar = inner.indexOf('|');
            String target = bar < 0 ? inner : inner.substring(0, bar);
            String shown = bar < 0 ? null : inner.substring(bar + 1).strip();
            int colon = target.indexOf(':');
            if (colon > 0) {
                String prefix = target.substring(0, colon).strip();
                if (GLOBAL.equalsIgnoreCase(prefix)) {
                    return new Parts(true, null, target.substring(colon + 1).strip(), shown == null || shown.isEmpty() ? null : shown);
                }
                if (UUID.matcher(prefix).matches()) {
                    return new Parts(true, prefix.toLowerCase(Locale.ROOT), target.substring(colon + 1).strip(),
                            shown == null || shown.isEmpty() ? null : shown);
                }
            }
            return new Parts(false, null, target.strip(), shown == null || shown.isEmpty() ? null : shown);
        }

        Target target(String current) {
            return new Target(explicit ? namespace : current, title);
        }

        String write(String current, String newTitle) {
            String prefix = explicit ? (namespace == null ? GLOBAL : namespace) + ":" : "";
            return "[[" + prefix + newTitle + (shown != null ? "|" + shown : "") + "]]";
        }
    }

    /** The link to a page as it is written in a page of the namespace {@code from}. */
    public static String link(String from, String namespace, String title) {
        if (Objects.equals(from, namespace)) {
            return "[[" + title + "]]";
        }
        return "[[" + (namespace == null ? GLOBAL : namespace) + ":" + title + "]]";
    }

    /**
     * The pages {@code [[linked]]} in the text of a page of the namespace {@code current}, once each (ignoring the case of the
     * title), in the order they first appear.
     */
    public static List<Target> linksIn(String content, String current) {
        if (content == null || content.isEmpty()) {
            return List.of();
        }
        Map<String, Target> found = new LinkedHashMap<>();
        Matcher matcher = LINK.matcher(content);
        while (matcher.find()) {
            Target target = Parts.of(matcher.group(1)).target(current);
            if (!target.title().isEmpty()) {
                found.putIfAbsent(target.namespace() + "\u0000" + target.title().toLowerCase(Locale.ROOT), target);
            }
        }
        return new ArrayList<>(found.values());
    }

    /** Whether the text of a page of the namespace {@code current} links to the page. */
    public static boolean linksTo(String content, String current, String namespace, String title) {
        return linksIn(content, current).stream().anyMatch(t -> t.names(namespace, title));
    }

    /**
     * The text with every {@code [[link]]} turned into a Markdown link the rendered page shows ({@code [Title](#page:...)}, see
     * {@link #targetOfHref}); a link to another namespace shows its title only, {@code [[...|shown]]} the text after the bar.
     */
    public static String linkify(String content, String current) {
        if (content == null || content.isEmpty()) {
            return "";
        }
        Matcher matcher = LINK.matcher(content);
        StringBuilder result = new StringBuilder();
        while (matcher.find()) {
            Parts parts = Parts.of(matcher.group(1));
            String replacement = parts.title().isEmpty() ? matcher.group()
                    : "[" + escape(parts.shown() != null ? parts.shown() : parts.title()) + "](" + href(parts.target(current)) + ")";
            matcher.appendReplacement(result, Matcher.quoteReplacement(replacement));
        }
        matcher.appendTail(result);
        return result.toString();
    }

    /** The address of a link to the page, read back by {@link #targetOfHref}. */
    /** Whether the text is the uuid of an object, so a namespace a link can name before its colon. */
    public static boolean isUuid(String text) {
        return text != null && UUID.matcher(text).matches();
    }

    public static String href(Target target) {
        return HREF_PREFIX + (target.namespace() == null ? GLOBAL : target.namespace()) + "/"
                + URLEncoder.encode(target.title(), StandardCharsets.UTF_8).replace("+", "%20");
    }

    /** Where the address of a link made by {@link #linkify} leads, {@code null} when the address is something else. */
    public static Target targetOfHref(String href) {
        if (href == null || !href.startsWith(HREF_PREFIX)) {
            return null;
        }
        String rest = href.substring(HREF_PREFIX.length());
        int slash = rest.indexOf('/');
        if (slash <= 0 || slash == rest.length() - 1) {
            return null;
        }
        String namespace = rest.substring(0, slash);
        String title = URLDecoder.decode(rest.substring(slash + 1), StandardCharsets.UTF_8);
        if (GLOBAL.equals(namespace)) {
            return new Target(null, title);
        }
        return UUID.matcher(namespace).matches() ? new Target(namespace.toLowerCase(Locale.ROOT), title) : null;
    }

    /**
     * The text of a page of the namespace {@code current} with the links to a renamed page changed to its new title (the
     * text the links show stays), {@code null} when no link names it.
     */
    public static String retarget(String content, String current, String namespace, String oldTitle, String newTitle) {
        if (content == null || content.isEmpty()) {
            return null;
        }
        Matcher matcher = LINK.matcher(content);
        StringBuilder result = new StringBuilder();
        boolean any = false;
        while (matcher.find()) {
            Parts parts = Parts.of(matcher.group(1));
            if (parts.target(current).names(namespace, oldTitle)) {
                matcher.appendReplacement(result, Matcher.quoteReplacement(parts.write(current, newTitle)));
                any = true;
            } else {
                matcher.appendReplacement(result, Matcher.quoteReplacement(matcher.group()));
            }
        }
        if (!any) {
            return null;
        }
        matcher.appendTail(result);
        return result.toString();
    }

    // Markdown would read a bracket of the shown text as the end of the link
    private static String escape(String text) {
        return text.replace("\\", "\\\\").replace("[", "\\[").replace("]", "\\]");
    }
}
