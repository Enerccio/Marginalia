package com.github.enerccio.marginalia.extensions.knowledgetracker.service;

import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.extensions.knowledgetracker.block.KnowledgeBlockBuilder;
import com.github.enerccio.marginalia.extensions.knowledgetracker.extract.ChangeLog;
import com.github.enerccio.marginalia.extensions.knowledgetracker.model.KnowledgeState;
import com.github.enerccio.marginalia.extensions.storytracker.checkpoint.Checkpoint;
import com.github.enerccio.marginalia.extensions.storytracker.log.TrackerChangeLog;
import com.github.enerccio.marginalia.extensions.storytracker.process.BranchProcessor;
import com.github.enerccio.marginalia.extensions.storytracker.process.BranchProcessor.Report;
import com.github.enerccio.marginalia.extensions.storytracker.process.Part;
import com.github.enerccio.marginalia.extensions.storytracker.process.TrackerProcess;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.Collection;
import java.util.List;

/**
 * Follows the active branch of a book with the cursor of the Knowledge Tracker, see {@link TrackerProcess}. Reading a part without the
 * model notes who has met whom.
 */
@Configurable
public class KnowledgeProcessService extends TrackerProcess<KnowledgeState> {

    private final KnowledgeStateService stateService;

    public KnowledgeProcessService(KnowledgeStateService stateService) {
        super(stateService, KnowledgeSteps.SOURCE);
        this.stateService = stateService;
    }

    @Override
    protected Collection<String> separators(KnowledgeState state) throws Exception {
        return KnowledgeBlockBuilder.effectiveSeparators(state, stateService.getUserSeparators());
    }

    @Override
    protected int partsPerRun(KnowledgeState state) {
        return state.getSettings().getPartsPerRun();
    }

    @Override
    protected TrackerChangeLog.Outcome revert(KnowledgeState state, String entryId) {
        return ChangeLog.revert(state, entryId);
    }

    @Override
    protected void partsRead(Manuscript manuscript, KnowledgeState state, Before before) {
        // a book that reads with the model takes its checkpoints after the runs of the model
        if (!state.getSettings().isExtractWithModel()) {
            checkpoint(manuscript, before, Checkpoint.Kind.READ, 0, 0, true);
        }
    }

    /**
     * Takes back what came from the part and the parts after it and reads them again (without the model).
     *
     * @return the report of the reading, or {@code null} when the part is not on the active branch
     */
    public Report reprocessFrom(Manuscript manuscript, String partUuid, boolean lastSettled) throws Exception {
        synchronized (lockOf(manuscript)) {
            KnowledgeState state = stateService.load(manuscript);
            List<Part> branch = branch(manuscript);
            int dropped = BranchProcessor.reprocessFrom(state, branch, partUuid);
            if (dropped < 0) {
                return null;
            }
            Report report = BranchProcessor.process(state, branch, BranchProcessor.settledCount(branch, lastSettled, null),
                    separators(state), System.currentTimeMillis(), NO_LIMIT);
            stateService.save(manuscript, state);
            stateService.changed(manuscript);
            return new Report(dropped + report.rewound(), report.processed(), report.pending());
        }
    }

    /** Empties the log of automatic runs (the knowledge stays as it is). */
    public void clearChangeLog(Manuscript manuscript) throws Exception {
        synchronized (lockOf(manuscript)) {
            KnowledgeState state = stateService.load(manuscript);
            ChangeLog.clear(state);
            stateService.save(manuscript, state);
        }
    }

    /** The state of a checkpoint in the place of the current one, in line with the branch. */
    public static KnowledgeState restore(KnowledgeState current, KnowledgeState checkpoint, List<Part> branch) {
        checkpoint.keepSetupOf(current);
        BranchProcessor.align(checkpoint, branch);
        return checkpoint;
    }
}
