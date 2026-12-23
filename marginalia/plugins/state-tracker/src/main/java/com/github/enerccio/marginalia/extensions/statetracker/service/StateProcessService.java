package com.github.enerccio.marginalia.extensions.statetracker.service;

import com.github.enerccio.marginalia.extensions.statetracker.block.StateBlockBuilder;
import com.github.enerccio.marginalia.extensions.statetracker.extract.StateLog;
import com.github.enerccio.marginalia.extensions.statetracker.model.StateBook;
import com.github.enerccio.marginalia.extensions.storytracker.log.TrackerChangeLog;
import com.github.enerccio.marginalia.extensions.storytracker.process.BranchProcessor;
import com.github.enerccio.marginalia.extensions.storytracker.process.Part;
import com.github.enerccio.marginalia.extensions.storytracker.process.TrackerProcess;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.Collection;
import java.util.List;

/**
 * Follows the active branch of a book with the cursor of the State Tracker, see {@link TrackerProcess}.
 */
@Configurable
public class StateProcessService extends TrackerProcess<StateBook> {

    public StateProcessService(StateService stateService) {
        super(stateService, StateExtractionService.SOURCE);
    }

    @Override
    protected Collection<String> separators(StateBook state) {
        return StateBlockBuilder.effectiveSeparators(state);
    }

    @Override
    protected int partsPerRun(StateBook state) {
        return state.getSettings().getPartsPerRun();
    }

    @Override
    protected TrackerChangeLog.Outcome revert(StateBook state, String entryId) {
        return StateLog.revert(state, entryId);
    }

    /** The state of a checkpoint in the place of the current one, in line with the branch. */
    public static StateBook restore(StateBook current, StateBook checkpoint, List<Part> branch) {
        checkpoint.keepSetupOf(current);
        BranchProcessor.align(checkpoint, branch);
        return checkpoint;
    }
}
