package com.github.enerccio.marginalia.extensions.knowledgetracker.model;

import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.marginalia.extensions.storytracker.process.RunSettings;

import java.util.ArrayList;
import java.util.List;

/**
 * The settings of the book, saved in the state.
 */
public class BookSettings extends RunSettings {

    /** Whether the block is inserted into the prompt by the plugin (the macro works either way). */
    private boolean inPrompt = false;
    /** Number of prompt messages that follow the block, as for the Author's Note. */
    private int depth = 1;
    private LLMRole role = LLMRole.SYSTEM;
    /** The "knows nothing else" line of the block. */
    private boolean closedWorld = true;
    /**
     * Whether the annotation of a part is given what the tracked characters knew at that part, to find the ones who act on what they cannot
     * know. Costs tokens only for the parts that have tracked characters.
     */
    private boolean factsForAnnotation = true;
    /**
     * Whether processing asks the model what the tracked characters learned. Off (the default): processing only notes who
     * has met whom, which costs nothing.
     */
    private boolean extractWithModel = false;
    /**
     * Whether the model may read earlier parts of the story while it reads the new ones (the function {@code read_part}), to see where
     * an item came from. Each read is one more round to the model, so it is off by default.
     */
    private boolean readEarlierParts = false;
    /** The tidy pass reads this many of the last processed parts for context. */
    private int tidyContextParts = 10;
    /** A character with fewer items that the tidy pass may touch is left alone. */
    private int tidyMinItems = 8;
    /** Separators of the present characters field; empty = the user's setting, then the built-in ones. */
    private List<String> separators = new ArrayList<>();

    /** The tidy does not run by itself where the book does not say. */
    public BookSettings() {
        super(false);
    }

    public boolean isInPrompt() {
        return inPrompt;
    }

    public void setInPrompt(boolean inPrompt) {
        this.inPrompt = inPrompt;
    }

    public int getDepth() {
        return depth;
    }

    public void setDepth(int depth) {
        this.depth = Math.max(0, depth);
    }

    public LLMRole getRole() {
        return role == null ? LLMRole.SYSTEM : role;
    }

    public void setRole(LLMRole role) {
        this.role = role;
    }

    public boolean isExtractWithModel() {
        return extractWithModel;
    }

    public void setExtractWithModel(boolean extractWithModel) {
        this.extractWithModel = extractWithModel;
    }

    public int getTidyContextParts() {
        return Math.max(1, tidyContextParts == 0 ? 10 : tidyContextParts);
    }

    public void setTidyContextParts(int tidyContextParts) {
        this.tidyContextParts = Math.max(1, tidyContextParts);
    }

    public int getTidyMinItems() {
        return Math.max(2, tidyMinItems == 0 ? 8 : tidyMinItems);
    }

    public void setTidyMinItems(int tidyMinItems) {
        this.tidyMinItems = Math.max(2, tidyMinItems);
    }

    public boolean isReadEarlierParts() {
        return readEarlierParts;
    }

    public void setReadEarlierParts(boolean readEarlierParts) {
        this.readEarlierParts = readEarlierParts;
    }

    public boolean isClosedWorld() {
        return closedWorld;
    }

    public void setClosedWorld(boolean closedWorld) {
        this.closedWorld = closedWorld;
    }

    public boolean isFactsForAnnotation() {
        return factsForAnnotation;
    }

    public void setFactsForAnnotation(boolean factsForAnnotation) {
        this.factsForAnnotation = factsForAnnotation;
    }

    public List<String> getSeparators() {
        if (separators == null) {
            separators = new ArrayList<>();
        }
        return separators;
    }

    public void setSeparators(List<String> separators) {
        this.separators = new ArrayList<>(separators);
    }
}
