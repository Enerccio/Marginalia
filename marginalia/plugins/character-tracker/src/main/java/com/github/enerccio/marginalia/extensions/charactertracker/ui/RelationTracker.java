package com.github.enerccio.marginalia.extensions.charactertracker.ui;

import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterBook;
import com.github.enerccio.marginalia.extensions.charactertracker.model.RelationLogEntry;
import com.github.enerccio.marginalia.extensions.charactertracker.relations.RelationLog;
import com.github.enerccio.marginalia.extensions.charactertracker.service.CharacterTrackerService;
import com.github.enerccio.marginalia.extensions.charactertracker.service.RelationExtractionService;
import com.github.enerccio.marginalia.extensions.charactertracker.service.RelationExtractionService.Proposal;
import com.github.enerccio.marginalia.extensions.storytracker.process.RunEstimate;
import com.github.enerccio.marginalia.extensions.storytracker.process.RunSettings;
import com.github.enerccio.marginalia.extensions.storytracker.run.TrackerRun;
import com.github.enerccio.marginalia.extensions.storytracker.ui.ProcessingPanel;
import com.github.enerccio.marginalia.extensions.storytracker.ui.ProgressPanel;
import com.github.enerccio.marginalia.extensions.storytracker.ui.RunSettingsForm;
import com.vaadin.flow.component.dialog.Dialog;

import java.util.List;
import java.util.function.Consumer;

import static com.github.enerccio.marginalia.extensions.charactertracker.CharacterTrackerLocalization.*;

/** What the relationships bring to the library's screens of a tracker: the processing panel and the settings of the reading. */
class RelationTracker implements ProcessingPanel.Tracker<CharacterBook, Proposal, RelationLogEntry>, RunSettingsForm.Tracker {

    private final Manuscript manuscript;
    private final CharacterTrackerService service;
    private final RelationExtractionService extraction;
    private final BookEditor editor;

    RelationTracker(Manuscript manuscript, CharacterTrackerService service, RelationExtractionService extraction, BookEditor editor) {
        this.manuscript = manuscript;
        this.service = service;
        this.extraction = extraction;
        this.editor = editor;
    }

    @Override
    public CharacterBook load() throws Exception {
        return service.load(manuscript);
    }

    @Override
    public String title() {
        return T.localized(RELATIONSHIPS_FROM_THE_STORY);
    }

    @Override
    public String processHint() {
        return T.localized(ASK_THE_MODEL_WHAT_CHANGED_BETWEEN);
    }

    @Override
    public String tidyLabel() {
        return T.localized(TIDY_THE_RELATIONSHIPS);
    }

    @Override
    public String tidyHint() {
        return T.localized(ASK_THE_MODEL_WHICH_RELATIONSHIPS_ARE_OVER);
    }

    @Override
    public String confirmSeries(RunEstimate estimate) {
        return T.localized(READ_N_PARTS_FOR_THE_RELATIONSHIPS).formatted(estimate.parts(), estimate.runs(), estimate.storyTokens());
    }

    @Override
    public List<RelationLogEntry> changeLog(CharacterBook book) {
        return book.getTracking().getChangeLog();
    }

    /** "Alice ↔ Bob (part 12): friends → rivals", "Alice → Carol (tidied): − employs". */
    @Override
    public String describe(RelationLogEntry entry) {
        Integer position = editor.positionOf(entry.getMessageUuid());
        String where = entry.isTidy() ? " (" + T.localized(TIDIED) + ")"
                : position == null ? "" : " (" + T.localized(PART_N).formatted(position) + ")";
        String what = entry.getEndedText() == null ? "+ " + entry.getText()
                : entry.getItemId() == null ? "− " + entry.getEndedText() : entry.getEndedText() + " → " + entry.getText();
        return entry.getCharacterName() + where + ": " + what;
    }

    @Override
    public boolean canRevert(CharacterBook book, RelationLogEntry entry) {
        return RelationLog.canRevert(book, entry);
    }

    @Override
    public String changedSince() {
        return T.localized(THE_RELATIONSHIP_HAS_BEEN_CHANGED_SINCE);
    }

    @Override
    public ProgressPanel<Proposal> progress(TrackerRun<Proposal> run) {
        return RelationRunScreens.panel(run);
    }

    @Override
    public Dialog review(Proposal held, Runnable apply, Runnable cancel) {
        return RelationRunScreens.review(1, held, apply, cancel);
    }

    @Override
    public void commitHeld(Proposal held) throws Exception {
        extraction.commitReviewed(manuscript, held);
    }

    // --- the settings ---

    @Override
    public void change(Consumer<RunSettings> change) {
        editor.edit(book -> change.accept(book.getSettings()));
    }

    @Override
    public String automaticHint() {
        return T.localized(WHEN_A_PART_IS_FINAL_THE_RELATIONSHIPS_ARE_READ);
    }

    @Override
    public String askHint() {
        return T.localized(SHOW_THE_RELATIONSHIPS_FOR_REVIEW_FIRST);
    }

    @Override
    public boolean hasBookDefaults() {
        return service.readUserSettings().getBookDefaults() != null;
    }

    @Override
    public void saveBookDefaults() throws Exception {
        service.saveBookDefaults(service.load(manuscript).getSettings());
    }

    @Override
    public void clearBookDefaults() throws Exception {
        service.saveBookDefaults(null);
    }
}
