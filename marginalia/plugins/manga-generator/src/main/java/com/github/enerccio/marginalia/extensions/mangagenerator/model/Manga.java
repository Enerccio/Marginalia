package com.github.enerccio.marginalia.extensions.mangagenerator.model;

import java.util.ArrayList;
import java.util.List;

/**
 * A manga of the book: its sections, in the order of the story, and the settings they share. A null prompt or rules
 * text means the one of the user's defaults (and, when there is none, the built-in one).
 */
public class Manga {

    /** Names the manga for its drawn pages; null until it has some. */
    private String id;
    private String title = "Untitled";
    private List<MangaSection> sections = new ArrayList<>();

    private String promptOverride;
    private String tagsPromptOverride;
    private String additionalRules;

    /** The size of the script the model is asked for, in tokens. */
    private int tokenBudget = MangaSettings.DEFAULT_TOKEN_BUDGET;
    /** How many pages a section should have, 0 to take it from the length of its parts. */
    private int pageCount;
    /** How many story parts a new section adapts. */
    private int splitCount = MangaSettings.DEFAULT_SPLIT_COUNT;
    /** How many parts before and after the adapted ones a new section gets as the context. */
    private int contextLeft = MangaSettings.DEFAULT_CONTEXT;
    private int contextRight = MangaSettings.DEFAULT_CONTEXT;

    /** The language the translation pass writes into, empty when the manga is not translated. */
    private String translationLanguage;
    /** What the translation must keep to (how to translate the names, honorifics...), put into the translation prompt. */
    private String translationRules;
    private TranslationScope translationScope;
    /** The translation pass runs by itself after a script is generated. */
    private boolean autoTranslate;
    private String translationPromptOverride;

    public Manga() {
    }

    /**
     * A manga that starts with the settings the user chose as the defaults.
     */
    public Manga(String title, MangaSettings defaults) {
        this.title = title;
        this.promptOverride = defaults.getDefaultPromptOverride();
        this.tagsPromptOverride = defaults.getDefaultTagsPromptOverride();
        this.additionalRules = defaults.getDefaultAdditionalRules();
        this.tokenBudget = defaults.getDefaultTokenBudget();
        this.pageCount = defaults.getDefaultPageCount();
        this.splitCount = defaults.getDefaultSplitCount();
        this.contextLeft = defaults.getDefaultContextLeft();
        this.contextRight = defaults.getDefaultContextRight();
        this.translationLanguage = defaults.getDefaultTranslationLanguage();
        this.translationRules = defaults.getDefaultTranslationRules();
        this.translationScope = defaults.getDefaultTranslationScope();
        this.autoTranslate = defaults.isDefaultAutoTranslate();
        this.translationPromptOverride = defaults.getDefaultTranslationPromptOverride();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<MangaSection> getSections() {
        if (sections == null) {
            sections = new ArrayList<>();
        }
        return sections;
    }

    public String getPromptOverride() {
        return promptOverride;
    }

    public void setPromptOverride(String promptOverride) {
        this.promptOverride = promptOverride;
    }

    public String getTagsPromptOverride() {
        return tagsPromptOverride;
    }

    public void setTagsPromptOverride(String tagsPromptOverride) {
        this.tagsPromptOverride = tagsPromptOverride;
    }

    public String getAdditionalRules() {
        return additionalRules;
    }

    public void setAdditionalRules(String additionalRules) {
        this.additionalRules = additionalRules;
    }

    public int getTokenBudget() {
        return tokenBudget;
    }

    public void setTokenBudget(int tokenBudget) {
        this.tokenBudget = tokenBudget;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public int getSplitCount() {
        return splitCount;
    }

    public void setSplitCount(int splitCount) {
        this.splitCount = splitCount;
    }

    public int getContextLeft() {
        return contextLeft;
    }

    public void setContextLeft(int contextLeft) {
        this.contextLeft = contextLeft;
    }

    public int getContextRight() {
        return contextRight;
    }

    public void setContextRight(int contextRight) {
        this.contextRight = contextRight;
    }

    public String getTranslationLanguage() {
        return translationLanguage == null ? "" : translationLanguage;
    }

    public void setTranslationLanguage(String translationLanguage) {
        this.translationLanguage = translationLanguage;
    }

    public String getTranslationRules() {
        return translationRules == null ? "" : translationRules;
    }

    public void setTranslationRules(String translationRules) {
        this.translationRules = translationRules;
    }

    public TranslationScope getTranslationScope() {
        return translationScope == null ? MangaSettings.DEFAULT_TRANSLATION_SCOPE : translationScope;
    }

    public void setTranslationScope(TranslationScope translationScope) {
        this.translationScope = translationScope;
    }

    public boolean isAutoTranslate() {
        return autoTranslate;
    }

    public void setAutoTranslate(boolean autoTranslate) {
        this.autoTranslate = autoTranslate;
    }

    public String getTranslationPromptOverride() {
        return translationPromptOverride;
    }

    public void setTranslationPromptOverride(String translationPromptOverride) {
        this.translationPromptOverride = translationPromptOverride;
    }
}
