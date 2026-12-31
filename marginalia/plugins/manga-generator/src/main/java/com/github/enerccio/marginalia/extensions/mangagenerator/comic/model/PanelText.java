package com.github.enerccio.marginalia.extensions.mangagenerator.comic.model;

/** A text on a panel. The coordinates run from 0 to 1000, from the left and from the top of the panel; null until they are placed. */
public class PanelText {

    public TextKind kind = TextKind.SPEECH;
    public String speaker = "";
    public String text = "";
    public Integer x;
    public Integer y;
    /** The mouth of the speaker the bubble points to, null for none. */
    public Integer mouthX;
    public Integer mouthY;

    public PanelText() {
    }

    public PanelText(TextKind kind, String speaker, String text) {
        this.kind = kind;
        this.speaker = speaker;
        this.text = text;
    }
}
