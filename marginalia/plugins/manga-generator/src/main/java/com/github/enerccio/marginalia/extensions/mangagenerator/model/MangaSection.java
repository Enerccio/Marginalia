package com.github.enerccio.marginalia.extensions.mangagenerator.model;

/**
 * One slice of the story and what the model made of it: the script (pages and panels), the image tags of it and its translation. The
 * parts are numbered from 1 like in the outline of the story. Everything the manga has as a default (prompts, rules) is
 * overridden here when set.
 */
public class MangaSection {

    /** The parts the model gets as the background, around the parts it adapts. */
    private int contextStart = 1;
    private int contextEnd = 1;
    /** The parts the model adapts. */
    private int startPart = 1;
    private int endPart = 1;
    /** How many pages its script should have, 0 for the number of the manga. */
    private int pageCount;

    private String promptOverride;
    private String tagsPromptOverride;
    private String additionalRules;
    /** Rules added to the rules of the manga, not replacing them. */
    private String additionalRulesAddendum;

    private String script = "";
    private String reasoning = "";
    private long reasoningMillis;
    private boolean reasoningFinished;

    private String tags = "";
    private String tagsReasoning = "";
    private long tagsReasoningMillis;
    private boolean tagsReasoningFinished;

    /** The script in the target language of the manga. */
    private String translation = "";
    private String translationReasoning = "";
    private long translationReasoningMillis;
    private boolean translationReasoningFinished;

    public int getContextStart() {
        return contextStart;
    }

    public void setContextStart(int contextStart) {
        this.contextStart = contextStart;
    }

    public int getContextEnd() {
        return contextEnd;
    }

    public void setContextEnd(int contextEnd) {
        this.contextEnd = contextEnd;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public int getStartPart() {
        return startPart;
    }

    public void setStartPart(int startPart) {
        this.startPart = startPart;
    }

    public int getEndPart() {
        return endPart;
    }

    public void setEndPart(int endPart) {
        this.endPart = endPart;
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

    public String getAdditionalRulesAddendum() {
        return additionalRulesAddendum;
    }

    public void setAdditionalRulesAddendum(String additionalRulesAddendum) {
        this.additionalRulesAddendum = additionalRulesAddendum;
    }

    public String getScript() {
        return script == null ? "" : script;
    }

    public void setScript(String script) {
        this.script = script;
    }

    public String getReasoning() {
        return reasoning == null ? "" : reasoning;
    }

    public void setReasoning(String reasoning) {
        this.reasoning = reasoning;
    }

    public long getReasoningMillis() {
        return reasoningMillis;
    }

    public void setReasoningMillis(long reasoningMillis) {
        this.reasoningMillis = reasoningMillis;
    }

    public boolean isReasoningFinished() {
        return reasoningFinished;
    }

    public void setReasoningFinished(boolean reasoningFinished) {
        this.reasoningFinished = reasoningFinished;
    }

    public String getTags() {
        return tags == null ? "" : tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public String getTagsReasoning() {
        return tagsReasoning == null ? "" : tagsReasoning;
    }

    public void setTagsReasoning(String tagsReasoning) {
        this.tagsReasoning = tagsReasoning;
    }

    public long getTagsReasoningMillis() {
        return tagsReasoningMillis;
    }

    public void setTagsReasoningMillis(long tagsReasoningMillis) {
        this.tagsReasoningMillis = tagsReasoningMillis;
    }

    public boolean isTagsReasoningFinished() {
        return tagsReasoningFinished;
    }

    public void setTagsReasoningFinished(boolean tagsReasoningFinished) {
        this.tagsReasoningFinished = tagsReasoningFinished;
    }

    public String getTranslation() {
        return translation == null ? "" : translation;
    }

    public void setTranslation(String translation) {
        this.translation = translation;
    }

    public String getTranslationReasoning() {
        return translationReasoning == null ? "" : translationReasoning;
    }

    public void setTranslationReasoning(String translationReasoning) {
        this.translationReasoning = translationReasoning;
    }

    public long getTranslationReasoningMillis() {
        return translationReasoningMillis;
    }

    public void setTranslationReasoningMillis(long translationReasoningMillis) {
        this.translationReasoningMillis = translationReasoningMillis;
    }

    public boolean isTranslationReasoningFinished() {
        return translationReasoningFinished;
    }

    public void setTranslationReasoningFinished(boolean translationReasoningFinished) {
        this.translationReasoningFinished = translationReasoningFinished;
    }

    // --- by pass ---

    /** The text the pass wrote. */
    public String getText(MangaPass pass) {
        return switch (pass) {
            case SCRIPT -> getScript();
            case TAGS -> getTags();
            case TRANSLATION -> getTranslation();
        };
    }

    public void setText(MangaPass pass, String text) {
        switch (pass) {
            case SCRIPT -> setScript(text);
            case TAGS -> setTags(text);
            case TRANSLATION -> setTranslation(text);
        }
    }

    public String getReasoning(MangaPass pass) {
        return switch (pass) {
            case SCRIPT -> getReasoning();
            case TAGS -> getTagsReasoning();
            case TRANSLATION -> getTranslationReasoning();
        };
    }

    public long getReasoningMillis(MangaPass pass) {
        return switch (pass) {
            case SCRIPT -> getReasoningMillis();
            case TAGS -> getTagsReasoningMillis();
            case TRANSLATION -> getTranslationReasoningMillis();
        };
    }

    public boolean isReasoningFinished(MangaPass pass) {
        return switch (pass) {
            case SCRIPT -> isReasoningFinished();
            case TAGS -> isTagsReasoningFinished();
            case TRANSLATION -> isTranslationReasoningFinished();
        };
    }

    /** Sets what the pass wrote: the text and the thinking of the model, with its time. */
    public void setOutput(MangaPass pass, String text, String reasoning, long reasoningMillis, boolean reasoningFinished) {
        switch (pass) {
            case SCRIPT -> {
                setScript(text);
                setReasoning(reasoning);
                setReasoningMillis(reasoningMillis);
                setReasoningFinished(reasoningFinished);
            }
            case TAGS -> {
                setTags(text);
                setTagsReasoning(reasoning);
                setTagsReasoningMillis(reasoningMillis);
                setTagsReasoningFinished(reasoningFinished);
            }
            case TRANSLATION -> {
                setTranslation(text);
                setTranslationReasoning(reasoning);
                setTranslationReasoningMillis(reasoningMillis);
                setTranslationReasoningFinished(reasoningFinished);
            }
        }
    }
}
