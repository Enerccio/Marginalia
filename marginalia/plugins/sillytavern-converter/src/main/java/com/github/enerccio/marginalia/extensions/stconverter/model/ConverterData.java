package com.github.enerccio.marginalia.extensions.stconverter.model;

import com.github.enerccio.marginalia.utils.NameRenames;

import java.util.ArrayList;
import java.util.List;

/**
 * Everything the converter keeps with a book, as the attribute {@link #KEY} of the book: which source was loaded (the file
 * itself is a resource of the user, a chat can be megabytes, and is not in this attribute) and the messages the author has
 * ticked, the turn details made of the chat, the model chosen for the wand and the prompt of the user.
 * <p>
 * The source is a SillyTavern chat, or, when {@link #isBookSource()}, the stripped parts of another book ({@link BookSource}):
 * the messages and the turn details are then read from the resource each time, only the ticks and the turn details the
 * author merged ({@link #getJoinedTurns()}) are kept here.
 */
public class ConverterData {

    public static final String KEY = "com.github.enerccio.marginalia.extensions.stconverter";

    public static final int DEFAULT_BATCH_SIZE = 20;

    /** The {@link #sourceKind} of the parts of a book. */
    public static final String SOURCE_BOOK = "book";

    /** What the resource holds, {@link #SOURCE_BOOK} for the parts of a book, null for a SillyTavern chat (the data stored before books were a source). */
    private String sourceKind;
    /** The name of the uploaded file (the name of the book for a book), null while no chat is loaded. */
    private String fileName;
    /** The uuid of the resource with the uploaded file, null while no chat is loaded. */
    private String resourceUuid;
    /** The numbers (from 1) of the messages the author has ticked; {@link ChatLine#isReviewed} is made of it when the chat is read. */
    private List<Integer> reviewed = new ArrayList<>();
    /** The messages of the chat, read from the resource when the data is loaded; not stored here. */
    private transient List<ChatLine> chat = new ArrayList<>();
    /** The numbers (from 1) of the turn details the author has ticked, kept instead of the turns themselves for the parts of a book. */
    private List<Integer> reviewedTurns = new ArrayList<>();
    /** The turn details, in the order of the chat; for the parts of a book they are read from the resource and not stored here. */
    private List<TurnItem> turns = new ArrayList<>();
    /**
     * For the parts of a book: the turn details the author made of several parts (merged), which take the place of those
     * read from the resource for the parts they cover. Empty for a chat, whose turn details are all stored in {@link #turns}.
     */
    private List<TurnItem> joinedTurns = new ArrayList<>();
    /** For the parts of a book: the characters of turns the author matched with those of the story, see {@link TurnCast}. */
    private List<TurnCast> casts = new ArrayList<>();
    /** The model the wand runs with, null for the model of the book. */
    private Long aiId;
    private Long protocolId;
    /** The prompt template of the user, null for the default one. */
    private String prompt;
    /**
     * The names the author changes: the old one as the source has it, the new one as the story has it. The messages are read with the new
     * names, the turn details are stored with them.
     */
    private List<NameRenames.Rename> renames = new ArrayList<>();
    /** Whether the range snaps to the boundaries of the turns, and how many messages the auto mode sends at once. */
    private boolean align;
    private int batchSize = DEFAULT_BATCH_SIZE;
    /**
     * The resource of the source could not be read when the data was loaded (it is gone, or reading it failed): the link and the
     * ticks are kept as they are stored, so that saving the data does not lose them; not stored.
     */
    private transient boolean unreadable;

    public String getSourceKind() {
        return sourceKind;
    }

    public void setSourceKind(String sourceKind) {
        this.sourceKind = sourceKind;
    }

    /** @return true when the source is the parts of a book, not a chat */
    public boolean isBookSource() {
        return SOURCE_BOOK.equals(sourceKind);
    }

    public List<Integer> getReviewedTurns() {
        if (reviewedTurns == null) {
            reviewedTurns = new ArrayList<>();
        }
        return reviewedTurns;
    }

    public void setReviewedTurns(List<Integer> reviewedTurns) {
        this.reviewedTurns = reviewedTurns;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getResourceUuid() {
        return resourceUuid;
    }

    public void setResourceUuid(String resourceUuid) {
        this.resourceUuid = resourceUuid;
    }

    public List<Integer> getReviewed() {
        if (reviewed == null) {
            reviewed = new ArrayList<>();
        }
        return reviewed;
    }

    public void setReviewed(List<Integer> reviewed) {
        this.reviewed = reviewed;
    }

    public List<ChatLine> getChat() {
        if (chat == null) {
            chat = new ArrayList<>();
        }
        return chat;
    }

    public void setChat(List<ChatLine> chat) {
        this.chat = chat;
    }

    public List<TurnItem> getTurns() {
        if (turns == null) {
            turns = new ArrayList<>();
        }
        return turns;
    }

    public void setTurns(List<TurnItem> turns) {
        this.turns = turns;
    }

    public List<TurnItem> getJoinedTurns() {
        if (joinedTurns == null) {
            joinedTurns = new ArrayList<>();
        }
        return joinedTurns;
    }

    public void setJoinedTurns(List<TurnItem> joinedTurns) {
        this.joinedTurns = joinedTurns;
    }

    public List<TurnCast> getCasts() {
        if (casts == null) {
            casts = new ArrayList<>();
        }
        return casts;
    }

    public void setCasts(List<TurnCast> casts) {
        this.casts = casts;
    }

    public Long getAiId() {
        return aiId;
    }

    public void setAiId(Long aiId) {
        this.aiId = aiId;
    }

    public Long getProtocolId() {
        return protocolId;
    }

    public void setProtocolId(Long protocolId) {
        this.protocolId = protocolId;
    }

    public String getPrompt() {
        return prompt;
    }

    public void setPrompt(String prompt) {
        this.prompt = prompt;
    }

    public List<NameRenames.Rename> getRenames() {
        if (renames == null) {
            renames = new ArrayList<>();
        }
        return renames;
    }

    public void setRenames(List<NameRenames.Rename> renames) {
        this.renames = renames;
    }

    public boolean isAlign() {
        return align;
    }

    public void setAlign(boolean align) {
        this.align = align;
    }

    public int getBatchSize() {
        return batchSize > 0 ? batchSize : DEFAULT_BATCH_SIZE;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public boolean isUnreadable() {
        return unreadable;
    }

    public void setUnreadable(boolean unreadable) {
        this.unreadable = unreadable;
    }
}
