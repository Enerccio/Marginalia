package com.github.enerccio.marginalia.extensions.storyboard.model;

/** A line spoken in a clip. */
public class DialogueLine {

    public String speaker = "";
    public String line = "";
    public String delivery = "";

    public DialogueLine() {
    }

    public DialogueLine(String speaker, String line, String delivery) {
        this.speaker = speaker;
        this.line = line;
        this.delivery = delivery;
    }
}
