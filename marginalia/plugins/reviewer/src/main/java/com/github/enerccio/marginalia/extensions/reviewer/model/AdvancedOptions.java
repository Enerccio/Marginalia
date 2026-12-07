package com.github.enerccio.marginalia.extensions.reviewer.model;

public class AdvancedOptions {
    private String prompt;
    private boolean usePromptInfo = true;
    private boolean lorebook = false;
    /** Send the summaries of the story before the reviewed part, then the parts after the newest summary. */
    private boolean summaries = false;
    /** Send the text of the parts as it is stored (with the translated speech) instead of the source a model reads. */
    private boolean originalText = false;
    private Integer tokenLimit = null;
    /** Comments of a new thread and comments per request, null for the profile's. */
    private Integer threadComments = null;
    private Integer threadBatch = null;

    public String getPrompt() { return prompt; }
    public void setPrompt(String prompt) { this.prompt = prompt; }

    public boolean isUsePromptInfo() { return usePromptInfo; }
    public void setUsePromptInfo(boolean usePromptInfo) { this.usePromptInfo = usePromptInfo; }

    public boolean isLorebook() { return lorebook; }
    public void setLorebook(boolean lorebook) { this.lorebook = lorebook; }

    public boolean isSummaries() { return summaries; }
    public void setSummaries(boolean summaries) { this.summaries = summaries; }

    public boolean isOriginalText() { return originalText; }
    public void setOriginalText(boolean originalText) { this.originalText = originalText; }

    public Integer getTokenLimit() { return tokenLimit; }
    public void setTokenLimit(Integer tokenLimit) { this.tokenLimit = tokenLimit; }

    public Integer getThreadComments() { return threadComments; }
    public void setThreadComments(Integer threadComments) { this.threadComments = threadComments; }

    public Integer getThreadBatch() { return threadBatch; }
    public void setThreadBatch(Integer threadBatch) { this.threadBatch = threadBatch; }
}