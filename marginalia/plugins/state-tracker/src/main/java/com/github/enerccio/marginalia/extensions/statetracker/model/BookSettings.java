package com.github.enerccio.marginalia.extensions.statetracker.model;

import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.marginalia.extensions.storytracker.process.RunSettings;

import java.util.ArrayList;
import java.util.List;

/**
 * The settings of the plugin for one book: how it reads the story ({@link RunSettings}) and how the block goes into the prompt.
 */
public class BookSettings extends RunSettings {

    /** Insert the block into the prompt of every generation. */
    private boolean inPrompt = false;
    /** Messages after the block: 0 = after the instructions, 1 = right before them. */
    private int depth = 1;
    private LLMRole role = LLMRole.SYSTEM;
    /** How the present characters field is split; empty = the built-in separators. */
    private List<String> separators = new ArrayList<>();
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
