package com.github.enerccio.marginalia.extensions.charactertracker.service;

import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.extensions.charactertracker.relations.RelationApplier;
import com.github.enerccio.marginalia.extensions.charactertracker.service.RelationExtractionService.Proposal;
import com.github.enerccio.marginalia.extensions.storytracker.llm.Live;
import com.github.enerccio.marginalia.extensions.storytracker.run.TrackerRun;
import com.github.enerccio.marginalia.extensions.storytracker.run.TrackerRuns;

import static com.github.enerccio.marginalia.extensions.charactertracker.CharacterTrackerLocalization.READ_THE_STORY_FOR_THE_RELATIONSHIPS;
import static com.github.enerccio.marginalia.extensions.charactertracker.CharacterTrackerLocalization.T;

/**
 * What a run over the relationships does for one book (see {@link TrackerRun}): it asks the model what changed between the characters in
 * the next parts, and the tidy asks which relationships are over or say the same thing twice.
 */
public final class RelationSteps implements TrackerRun.Steps<Proposal> {

    private final Manuscript manuscript;
    private final RelationExtractionService extraction;
    private final RelationProcessService processService;
    private final CharacterTrackerService service;

    public RelationSteps(Manuscript manuscript, RelationExtractionService extraction, RelationProcessService processService, CharacterTrackerService service) {
        this.manuscript = manuscript;
        this.extraction = extraction;
        this.processService = processService;
        this.service = service;
    }

    /** The runs of the books. */
    public static TrackerRuns<Proposal> runs(RelationExtractionService extraction, RelationProcessService processService, CharacterTrackerService service) {
        return new TrackerRuns<>(new TrackerRuns.Factory<>() {
            @Override
            public TrackerRun.Steps<Proposal> steps(Manuscript manuscript) {
                return new RelationSteps(manuscript, extraction, processService, service);
            }

            @Override
            public boolean askBeforeApplying(Manuscript manuscript) throws Exception {
                return service.load(manuscript).getSettings().isAskBeforeApplying();
            }
        }, RelationExtractionService.SOURCE, () -> T.localized(READ_THE_STORY_FOR_THE_RELATIONSHIPS));
    }

    /** The relationships are always read with the model: there is nothing to note without it. */
    @Override
    public boolean readsWithModel() {
        return true;
    }

    @Override
    public int partsPerRun() throws Exception {
        return service.load(manuscript).getSettings().getPartsPerRun();
    }

    @Override
    public int readWithoutModel(String excludeFrom, int maxParts) throws Exception {
        return processService.process(manuscript, true, excludeFrom, maxParts).processed();
    }

    @Override
    public Proposal propose(int maxParts, String excludeFrom, Live live) throws Exception {
        return extraction.propose(manuscript, maxParts, true, excludeFrom, live);
    }

    @Override
    public TrackerRun.Applied commit(Proposal proposal, boolean logged, boolean runStart) throws Exception {
        RelationApplier.Result result = extraction.commit(manuscript, proposal, logged, runStart);
        return new TrackerRun.Applied(result.applied(), result.rejected(), result.applied() + " applied"
                + (result.rejected() > 0 ? ", " + result.rejected() + " rejected" : "")
                + (result.skipped() > 0 ? ", " + result.skipped() + " skipped (the map changed meanwhile)" : ""));
    }

    @Override
    public Proposal proposeTidy(Live live) throws Exception {
        return extraction.proposeTidy(manuscript, live);
    }

    @Override
    public TrackerRun.Applied commitTidy(Proposal proposal, boolean logged, boolean runStart) throws Exception {
        RelationApplier.Result result = extraction.commitTidy(manuscript, proposal, logged, runStart);
        return new TrackerRun.Applied(result.applied(), result.rejected(), result.applied() + " relationship(s) tidied"
                + (result.rejected() > 0 ? ", " + result.rejected() + " kept" : "")
                + (result.skipped() > 0 ? ", " + result.skipped() + " skipped (the map changed meanwhile)" : ""));
    }

    @Override
    public boolean tidyDue(boolean guided) throws Exception {
        return service.load(manuscript).getTracking().tidyDue(guided);
    }

    @Override
    public void markTidied() throws Exception {
        extraction.markTidied(manuscript);
    }

    @Override
    public String nothingToTidy(boolean asked) {
        return asked ? "nothing to drop, update or merge" : "nothing to tidy (no relationship of a character of the last parts)";
    }
}
