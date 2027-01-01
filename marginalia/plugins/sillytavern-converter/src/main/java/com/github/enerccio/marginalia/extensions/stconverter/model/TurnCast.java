package com.github.enerccio.marginalia.extensions.stconverter.model;

import com.github.enerccio.marginalia.utils.NameRenames;

/**
 * The characters the author gave a turn of the parts of a book (matched with the characters of the story), which take the place of the
 * ones read from the resource. Only these are kept with the book, the instructions stay in the resource.
 */
public class TurnCast {

    private int firstMessage;
    private int lastMessage;
    private String povCharacter;
    private String presentCharacters;

    public TurnCast() {
    }

    public TurnCast(TurnItem turn) {
        this.firstMessage = turn.getFirstMessage();
        this.lastMessage = turn.getLastMessage();
        this.povCharacter = turn.getPovCharacter();
        this.presentCharacters = turn.getPresentCharacters();
    }

    public boolean isOf(TurnItem turn) {
        return turn.getFirstMessage() == firstMessage && turn.getLastMessage() == lastMessage;
    }

    public void applyTo(TurnItem turn) {
        turn.setPovCharacter(povCharacter);
        turn.setPresentCharacters(presentCharacters);
    }

    public void rename(NameRenames renames) {
        povCharacter = renames.apply(povCharacter);
        presentCharacters = renames.apply(presentCharacters);
    }
}
