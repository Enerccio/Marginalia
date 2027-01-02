package com.github.enerccio.marginalia.domain.components;

import org.apache.commons.lang3.StringUtils;

/**
 * What the author gives a turn.
 *
 * @param narrativePov how this one part is told (first person, an objective narrator...) instead of the way the book says, blank for the
 *                     point of view of the book
 */
public record TurnInput(
    String sceneSetting,
    String povCharacter,
    String presentCharacters,
    String instructions,
    String narrativePov
) {

    /** A turn told the way the book says. */
    public TurnInput(String sceneSetting, String povCharacter, String presentCharacters, String instructions) {
        this(sceneSetting, povCharacter, presentCharacters, instructions, null);
    }

    /** The point of view of the turn: its own, or the one of the book that is given. */
    public String narrativePovOr(String ofTheBook) {
        return StringUtils.isBlank(narrativePov) ? ofTheBook : narrativePov.strip();
    }
}
