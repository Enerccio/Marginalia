package com.github.enerccio.marginalia.extensions.temporarynpcs.model;

import java.util.UUID;

/**
 * One temporary NPC: a name and a text, like a lore entry without the activation. The id stays when the NPC is edited or moved to
 * another level, so a book that checked it keeps it checked.
 */
public class TemporaryNpc {

    private String id = UUID.randomUUID().toString();
    private String name = "";
    private String text = "";

    public TemporaryNpc() {
    }

    public TemporaryNpc(String name, String text) {
        this.name = name;
        this.text = text;
    }

    /** A copy with the same id. */
    public TemporaryNpc copy() {
        TemporaryNpc copy = new TemporaryNpc(name, text);
        copy.id = id;
        return copy;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
