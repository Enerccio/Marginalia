package com.github.enerccio.marginalia.extensions.charactertracker.model;

/**
 * What is stored in the attributes of the user settings under {@link #KEY}: the prompt of the import of characters from the
 * lore with a model (blank means the built-in one) and what its dialog opens with.
 */
public class CharacterTrackerSettings {

    public static final String KEY = CharacterTrackerData.KEY + ".settings";

    /** The prompt of the import, see {@code LoreCharacterImport.DEFAULT_PROMPT}; the format of the answer follows it. */
    private String importPrompt;
    /** Whether the import also reads the relationships, as the dialog was last used. */
    private boolean importRelations;
    /** Tokens of lorebook entries in one request of the import at most; null: as many as the model's context takes. */
    private Integer importTokensPerRequest;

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
