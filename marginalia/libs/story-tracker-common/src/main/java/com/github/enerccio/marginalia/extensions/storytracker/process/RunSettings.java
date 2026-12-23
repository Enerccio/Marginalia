package com.github.enerccio.marginalia.extensions.storytracker.process;

import com.github.enerccio.marginalia.extensions.storytracker.llm.LoreMode;

/**
 * How a tracker reads the story of a book with the model: by itself or not, reviewed or not, how many parts at once, with what of the
 * lorebook, with which model, and when it tidies what it keeps. The settings of a tracker extend it with their own; the fields are
 * stored with the state of the book (Gson), so their names do not change.
 */
public class RunSettings {

    private static final int DEFAULT_TIDY_PARTS = 10;

    /** The parts that become final are read by themselves (after a generation, at the latest before the next prompt). */
    private boolean autoProcess = false;
    /** Every run ends in the review (guided); off = applied at once and logged. */
    private boolean askBeforeApplying = true;
    /** N, the parts one request reads. */
    private int partsPerRun = 1;
    private LoreMode loreMode = LoreMode.RESOLVE;
    /** The model and protocol of the extraction (uuids); {@code null} = the book's. */
    private String aiUuid;
    private String protocolUuid;
    /** The tidy runs by itself at the end of a run that applies its changes without asking, every {@link #tidyEveryParts} parts. */
    private boolean autoTidy;
    /** K: the automatic tidy is due after this many parts. */
    private int tidyEveryParts = DEFAULT_TIDY_PARTS;

    public RunSettings() {
        this(true);
    }

    /** @param autoTidy whether the tidy runs by itself where the book does not say */
    protected RunSettings(boolean autoTidy) {
        this.autoTidy = autoTidy;
    }

    /** Whether the parts are read and applied without the user: the setting is on and nothing waits for a review. */
    public boolean readsByItself() {
        return autoProcess && !askBeforeApplying;
    }

    public boolean isAutoProcess() {
        return autoProcess;
    }

    public void setAutoProcess(boolean autoProcess) {
        this.autoProcess = autoProcess;
    }

    public boolean isAskBeforeApplying() {
        return askBeforeApplying;
    }

    public void setAskBeforeApplying(boolean askBeforeApplying) {
        this.askBeforeApplying = askBeforeApplying;
    }

    public int getPartsPerRun() {
        return Math.max(1, partsPerRun);
    }

    public void setPartsPerRun(int partsPerRun) {
        this.partsPerRun = Math.max(1, partsPerRun);
    }

    public LoreMode getLoreMode() {
        return loreMode == null ? LoreMode.RESOLVE : loreMode;
    }

    public void setLoreMode(LoreMode loreMode) {
        this.loreMode = loreMode;
    }

    public String getAiUuid() {
        return aiUuid;
    }

    public void setAiUuid(String aiUuid) {
        this.aiUuid = aiUuid;
    }

    public String getProtocolUuid() {
        return protocolUuid;
    }

    public void setProtocolUuid(String protocolUuid) {
        this.protocolUuid = protocolUuid;
    }

    public boolean isAutoTidy() {
        return autoTidy;
    }

    public void setAutoTidy(boolean autoTidy) {
        this.autoTidy = autoTidy;
    }

    public int getTidyEveryParts() {
        return tidyEveryParts <= 0 ? DEFAULT_TIDY_PARTS : tidyEveryParts;
    }

    public void setTidyEveryParts(int tidyEveryParts) {
        this.tidyEveryParts = Math.max(1, tidyEveryParts);
    }
}
