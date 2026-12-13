package com.github.enerccio.marginalia.extensions.loreupdater.model;

import java.util.UUID;

/**
 * One version of the text of a lore entry in a book: the whole text, used by the turns that follow its part on a branch that has
 * the part (the story made the change there). A version of no part holds from the start of the book.
 */
public class LoreVersion {

    private String id = UUID.randomUUID().toString();
    private String text;
    /** The part after which the version holds, {@code null} for the start of the book. */
    private String partUuid;
    private VersionSource source = VersionSource.EDIT;
    /** Why it changed (the model's reason), may be {@code null}. */
    private String reason;
    private long time;

    public LoreVersion() {
    }

    public LoreVersion(String text, String partUuid, VersionSource source, String reason, long time) {
        this.text = text;
        this.partUuid = partUuid;
        this.source = source;
        this.reason = reason;
        this.time = time;
    }

    /** A copy with the same id. */
    public LoreVersion copy() {
        LoreVersion copy = new LoreVersion(text, partUuid, source, reason, time);
        copy.id = id;
        return copy;
    }

    public String getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getPartUuid() {
        return partUuid;
    }

    public void setPartUuid(String partUuid) {
        this.partUuid = partUuid;
    }

    public VersionSource getSource() {
        return source;
    }

    public void setSource(VersionSource source) {
        this.source = source;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }
}
