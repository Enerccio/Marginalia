package com.github.enerccio.marginalia.extensions.charactertracker.model;

import com.github.enerccio.marginalia.extensions.storytracker.process.RunSettings;

/**
 * What is stored in the attributes of the user settings under {@link #KEY}: the prompt of the import of characters from the
 * lore with a model (blank means the built-in one) and what its dialog opens with, the user level of the prompts of the relationships, and
 * how a new book follows the story.
 */
public class CharacterTrackerSettings {

    public static final String KEY = CharacterTrackerData.KEY + ".settings";

    /** The prompt of the import, see {@code LoreCharacterImport.DEFAULT_PROMPT}; the format of the answer follows it. */
    private String importPrompt;
    /** Whether the import also reads the relationships, as the dialog was last used. */
    private boolean importRelations;
    /** Tokens of lorebook entries in one request of the import at most; null: as many as the model's context takes. */
    private Integer importTokensPerRequest;

    /** The user level of the system message that reads the relationships from the story; blank means the built-in one. */
    private String relationsPrompt;
    /** The user level of the system message of their tidy; blank means the built-in one. */
    private String relationsTidyPrompt;
    /** The settings of the reading that a book starts with where the tracker was never used; {@code null} for the built-in ones. */
    private RunSettings bookDefaults;

    public String getRelationsPrompt() {
        return relationsPrompt;
    }

    public void setRelationsPrompt(String relationsPrompt) {
        this.relationsPrompt = relationsPrompt;
    }

    public String getRelationsTidyPrompt() {
        return relationsTidyPrompt;
    }

    public void setRelationsTidyPrompt(String relationsTidyPrompt) {
        this.relationsTidyPrompt = relationsTidyPrompt;
    }

    public RunSettings getBookDefaults() {
        return bookDefaults;
    }

    public void setBookDefaults(RunSettings bookDefaults) {
        this.bookDefaults = bookDefaults;
    }

    public String getImportPrompt() {
        return importPrompt;
    }

    public void setImportPrompt(String importPrompt) {
        this.importPrompt = importPrompt;
    }

    public boolean isImportRelations() {
        return importRelations;
    }

    public void setImportRelations(boolean importRelations) {
        this.importRelations = importRelations;
    }

    public Integer getImportTokensPerRequest() {
        return importTokensPerRequest;
    }

    public void setImportTokensPerRequest(Integer importTokensPerRequest) {
        this.importTokensPerRequest = importTokensPerRequest;
    }
}
