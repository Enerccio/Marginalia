package com.github.enerccio.marginalia.extensions.stconverter.model;

import com.github.enerccio.marginalia.domain.templates.StoryTemplateData;

/**
 * The variables of the prompt for preparing the turn details of a chat.
 */
public class ConverterTemplateData extends StoryTemplateData {

    /** The entries of the book's lorebook (and its sub lorebooks). */
    private String backgroundLore;
    /** The characters of the story with their exact names, one per line; empty when no extension keeps them or the book has none. */
    private String characters = "";
    /** The messages of the chosen range of the chat, each under a heading with its number. */
    private String chat;
    /** The number of the first message of the range. */
    private int firstMessage;
    /** The number of the last message of the range. */
    private int lastMessage;
    /** The details of the last turn before the range (the scene, the POV, who is present), empty when there is none. */
    private String previousTurn = "";

    public String getBackgroundLore() {
        return backgroundLore;
    }

    public void setBackgroundLore(String backgroundLore) {
        this.backgroundLore = backgroundLore;
    }

    public String getCharacters() {
        return characters;
    }

    public void setCharacters(String characters) {
        this.characters = characters;
    }

    public String getChat() {
        return chat;
    }

    public void setChat(String chat) {
        this.chat = chat;
    }

    public int getFirstMessage() {
        return firstMessage;
    }

    public void setFirstMessage(int firstMessage) {
        this.firstMessage = firstMessage;
    }

    public String getPreviousTurn() {
        return previousTurn;
    }

    public void setPreviousTurn(String previousTurn) {
        this.previousTurn = previousTurn;
    }

    public int getLastMessage() {
        return lastMessage;
    }

    /** The macro {@code {{lastMessage}}} (the last part of a story) has the name of this variable: here it is the number. */
    @Override
    public String lastMessage() {
        return String.valueOf(lastMessage);
    }

    public void setLastMessage(int lastMessage) {
        this.lastMessage = lastMessage;
    }
}
