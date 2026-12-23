package com.github.enerccio.marginalia.extensions.charactertracker.relations;

import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterBook;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterRelation;
import com.github.enerccio.marginalia.extensions.charactertracker.model.RelationDirection;
import com.github.enerccio.marginalia.extensions.charactertracker.model.StoryCharacter;
import com.github.enerccio.marginalia.extensions.storytracker.process.Part;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static com.github.enerccio.marginalia.extensions.charactertracker.CharacterTrackerLocalization.T;

/**
 * The requests about the relationships: what changed in a few parts of the story, and which of them to tidy. Pure, no state.
 */
public final class RelationPrompt {

    /**
     * @param system    the system message
     * @param user      the user message
     * @param numbered  relationship number {@code n + 1} of the message is {@code numbered.get(n)}
     * @param parts     message number {@code n + 1} is {@code parts.get(n)}
     * @param cast      the characters of the request
     * @param isEmpty   whether there is nothing to ask
     */
    public record Request(String system, String user, List<CharacterRelation> numbered, List<Part> parts, Cast cast, boolean isEmpty) {

        CharacterRelation relation(Integer number) {
            return number == null || number < 1 || number > numbered.size() ? null : numbered.get(number - 1);
        }
    }

    private RelationPrompt() {
    }

    /**
     * What changed in the parts. There is nothing to ask when the book has fewer than two characters or none of them is mentioned.
     *
     * @param lore   the world text, may be empty
     * @param system the system message, blank = the built-in one
     */
    public static Request reading(CharacterBook book, String lore, List<Part> parts, String system) {
        Cast cast = new Cast(book);
        List<CharacterRelation> numbered = book.allRelations();
        StringBuilder user = new StringBuilder();
        if (StringUtils.isNotBlank(lore)) {
            user.append("[World]\n").append(lore.strip()).append("\n\n");
        }
        characters(user, cast);
        user.append("[Relationships]\n");
        for (int i = 0; i < numbered.size(); i++) {
            user.append(i + 1).append(". ").append(line(book, numbered.get(i))).append('\n');
        }
        if (numbered.isEmpty()) {
            user.append("(none yet)\n");
        }
        messages(user, parts);
        return new Request(StringUtils.isBlank(system) ? T.defaults().extractionSystem() : system.strip(), user.toString().stripTrailing(),
                numbered, List.copyOf(parts), cast, cast.characters().size() < 2 || cast.mentionedIn(parts).isEmpty());
    }

    /**
     * Which relationships faded, moved on or say the same thing. Only the ones the author did not lock are numbered, so only they can
     * change; the locked ones are shown and stay. A relationship none of whose characters is mentioned in the parts is not asked about:
     * there is nothing to judge it from.
     *
     * @param recent the last processed parts, oldest first
     */
    public static Request tidy(CharacterBook book, List<Part> recent, String system) {
        Cast cast = new Cast(book);
        Set<StoryCharacter> mentioned = cast.mentionedIn(recent);
        List<CharacterRelation> numbered = new ArrayList<>();
        StringBuilder user = new StringBuilder();
        characters(user, cast);
        user.append("[Relationships]\n");
        for (CharacterRelation relation : book.allRelations()) {
            if (!mentioned.contains(book.get(relation.getSourceUuid())) && !mentioned.contains(book.get(relation.getTargetUuid()))) {
                continue;
            }
            if (relation.isLocked()) {
                user.append("- (stays) ");
            } else {
                numbered.add(relation);
                user.append(numbered.size()).append(". ");
            }
            user.append(line(book, relation)).append('\n');
        }
        messages(user, recent);
        return new Request(StringUtils.isBlank(system) ? T.defaults().tidySystem() : system.strip(), user.toString().stripTrailing(),
                List.copyOf(numbered), List.copyOf(recent), cast, numbered.isEmpty());
    }

    private static void characters(StringBuilder user, Cast cast) {
        user.append("[Characters]\n");
        for (StoryCharacter character : cast.characters()) {
            user.append("- ").append(oneLine(character.getName()));
            if (StringUtils.isNotBlank(character.getTagline())) {
                user.append(" (").append(oneLine(character.getTagline())).append(')');
            }
            user.append('\n');
        }
        user.append('\n');
    }

    private static void messages(StringBuilder user, List<Part> parts) {
        user.append("\n[Messages]\n");
        for (int i = 0; i < parts.size(); i++) {
            Part part = parts.get(i);
            user.append('#').append(i + 1).append(" (POV ").append(StringUtils.defaultString(part.povCharacter()).strip())
                    .append("; present: ").append(StringUtils.defaultString(part.presentCharacters()).strip()).append(")\n")
                    .append(StringUtils.defaultString(part.text()).strip()).append("\n\n");
        }
    }

    /** "Alice -> Bob: employs, since the spring". */
    static String line(CharacterBook book, CharacterRelation relation) {
        return oneLine(pair(book, relation, "->", "<->") + ": " + relation.describe());
    }

    /** The two characters of the relationship with the arrow between them. */
    public static String pair(CharacterBook book, CharacterRelation relation, String oneWay, String bothWays) {
        return pair(name(book.get(relation.getSourceUuid())), name(book.get(relation.getTargetUuid())), relation.getDirection(), oneWay, bothWays);
    }

    static String pair(String source, String target, RelationDirection direction, String oneWay, String bothWays) {
        return source + " " + (direction == RelationDirection.UNIDIRECTIONAL ? bothWays : oneWay) + " " + target;
    }

    private static String name(StoryCharacter character) {
        return character == null || StringUtils.isBlank(character.getName()) ? "?" : character.getName().strip();
    }

    private static String oneLine(String text) {
        return text.strip().replaceAll("\\s*\\R\\s*", " ");
    }
}
