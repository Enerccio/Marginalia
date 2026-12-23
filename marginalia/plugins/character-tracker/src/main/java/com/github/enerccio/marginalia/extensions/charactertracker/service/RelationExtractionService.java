package com.github.enerccio.marginalia.extensions.charactertracker.service;

import com.github.enerccio.llm.commons.domain.service.InferenceService;
import com.github.enerccio.llm.commons.domain.service.InferenceServices;
import com.github.enerccio.llm.commons.domain.service.structured.StructuredOutputs;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.ManuscriptService;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterBook;
import com.github.enerccio.marginalia.extensions.charactertracker.relations.*;
import com.github.enerccio.marginalia.extensions.storytracker.checkpoint.Checkpoint;
import com.github.enerccio.marginalia.extensions.storytracker.llm.Live;
import com.github.enerccio.marginalia.extensions.storytracker.llm.ModelCall;
import com.github.enerccio.marginalia.extensions.storytracker.llm.StoryLore;
import com.github.enerccio.marginalia.extensions.storytracker.llm.TrackerModels;
import com.github.enerccio.marginalia.extensions.storytracker.llm.TrackerModels.ModelSelection;
import com.github.enerccio.marginalia.extensions.storytracker.process.BranchProcessor;
import com.github.enerccio.marginalia.extensions.storytracker.process.Part;
import com.github.enerccio.marginalia.extensions.storytracker.process.RunSettings;
import com.github.enerccio.marginalia.extensions.storytracker.process.StaleProposalException;
import com.github.enerccio.marginalia.extensions.storytracker.process.TrackerProcess.Before;
import com.github.enerccio.marginalia.extensions.storytracker.run.TrackerRun;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.ArrayList;
import java.util.List;

/**
 * Asks the model what changed in the relationships of the characters in the next parts of the story, and applies what the user (or the
 * automatic mode) accepts. A run is {@link #propose} then {@link #commit}; nothing changes before the commit, so a run the user cancels
 * leaves the map and the cursor as they were and the same parts are proposed again next time.
 */
@Configurable
public class RelationExtractionService {

    /** The source of the requests and of the runs (the log of the jobs, the panel of the runs, the checkpoints). */
    public static final String SOURCE = "character-relations";

    @Autowired
    private InferenceServices inferenceServices;

    @Autowired
    private ManuscriptService manuscriptService;

    private final TrackerModels models = new TrackerModels();
    private final ModelCall modelCall = new ModelCall();
    private final StoryLore storyLore = new StoryLore();
    private final CharacterTrackerService service;
    private final RelationProcessService processService;

    public RelationExtractionService(CharacterTrackerService service, RelationProcessService processService) {
        this.service = service;
        this.processService = processService;
    }

    /**
     * What the model proposed for the next parts.
     *
     * @param parts     the parts the run covers (the cursor moves over them when it is committed)
     * @param changes   the checked changes, empty when nothing was asked or nothing changed
     * @param left      what was dropped from the answer, one line each
     * @param asked     whether the model was asked at all (not when no character of the map is mentioned in the parts)
     * @param note      what the user should know about the run
     * @param raw       what the model answered
     * @param pending   how many settled parts were not read by this run because it was limited
     * @param reasoning what the model thought before it answered, empty when the provider sends none
     * @param tidy      a proposal of the tidy (it has no parts and moves no cursor)
     */
    public record Proposal(List<Part> parts, List<RelationChange> changes, List<String> left, boolean asked, String note, String raw,
                           int pending, String reasoning, boolean tidy) implements TrackerRun.Proposal {

        static Proposal nothing(List<Part> parts, String note, int pending) {
            return new Proposal(List.copyOf(parts), List.of(), List.of(), false, note, "", pending, "", false);
        }

        static Proposal nothingToTidy() {
            return new Proposal(List.of(), List.of(), List.of(), false, "", "", 0, "", true);
        }

        @Override
        public int changeCount() {
            return changes.size();
        }

        @Override
        public int dropped() {
            return left.size();
        }
    }

    /** The models of the user, for the settings. */
    public TrackerModels models() {
        return models;
    }

    /**
     * Reads the next settled parts and asks the model. Blocks until the answer is there; an interrupt of the calling thread cancels
     * the request. Nothing is stored.
     *
     * @param maxParts    at most this many parts are read (fewer when they do not fit the context)
     * @param lastSettled whether the last part of the branch counts as settled
     * @param excludeFrom a part that is being replaced, it and the later ones are left alone; may be {@code null}
     * @param live        told what the model writes while it writes it, may be {@code null}
     * @return a proposal without parts when nothing is waiting
     */
    public Proposal propose(Manuscript manuscript, int maxParts, boolean lastSettled, String excludeFrom, Live live) throws Exception {
        CharacterBook book = service.load(manuscript);
        RunSettings settings = book.getSettings();
        List<Part> branch = processService.branch(manuscript);
        String system = manuscriptService.resolveExtension(manuscript, RelationInherited.EXTRACTION_PROMPT).value();
        List<Part> pending = BranchProcessor.pending(book, branch, BranchProcessor.settledCount(branch, lastSettled, excludeFrom),
                Integer.MAX_VALUE);
        if (pending.isEmpty()) {
            return Proposal.nothing(List.of(), "", 0);
        }
        List<Part> wanted = pending.subList(0, Math.min(Math.max(1, maxParts), pending.size()));

        // nobody of the map is in these parts: nothing to ask, the cursor can move on over all of them
        RelationPrompt.Request request = RelationPrompt.reading(book, "", wanted, system);
        if (request.isEmpty()) {
            return Proposal.nothing(wanted, "", pending.size() - wanted.size());
        }

        ModelSelection model = model(manuscript, settings);
        InferenceService inference = inferenceServices.forAIOrThrow(model.ai());
        long budget = TrackerModels.promptBudget(model.ai());

        // as many parts as fit, at least one
        int count = wanted.size();
        while (count > 1 && tokens(inference, request) > budget) {
            count--;
            request = RelationPrompt.reading(book, "", wanted.subList(0, count), system);
        }
        if (tokens(inference, request) > budget) {
            throw new IllegalStateException("A single part does not fit the context of the model together with the characters");
        }
        List<Part> run = wanted.subList(0, count);
        int leftParts = pending.size() - count;
        StringBuilder note = new StringBuilder();
        if (count < wanted.size()) {
            note.append(wanted.size() - count).append(" part(s) did not fit the context and are left for the next run. ");
        }
        if (request.isEmpty()) {
            // the parts that were dropped to fit may have been the only ones with a character of the map in them
            return Proposal.nothing(run, note.toString().strip(), leftParts);
        }

        String lore = storyLore.lore(manuscript, settings.getLoreMode(), run, budget - tokens(inference, request), model.ai(), inference, note);
        request = RelationPrompt.reading(book, lore, run, system);

        // an answer that can not be read is asked for again (the retries of the AI)
        ModelCall.Read<RelationAnswer> read = modelCall.askAndRead(model, manuscript, SOURCE, request.system(), request.user(), live, null,
                given -> parse(given, RelationAnswer.class));
        RelationChangeBuilder.Result checked = RelationChangeBuilder.build(book, request, read.value());
        for (RelationChange change : checked.changes()) {
            change.setPartNumber(BranchProcessor.indexOf(branch, change.getPart()) + 1);
        }
        return new Proposal(List.copyOf(run), checked.changes(), checked.dropped(), true, note.toString().strip(), read.answered().text(),
                leftParts, read.answered().reasoning(), false);
    }

    /**
     * Moves the cursor over the parts of the run, then applies the changes (with the choices the user made in them). The order
     * matters: moving the cursor first brings the map in line with the branch, which would take back changes applied before it.
     *
     * @param logged   whether what is applied goes into the log (nobody reviewed it)
     * @param runStart whether it is the first request of a run (a commit on its own is a whole run): the state before it is kept
     *                 whatever the limit of the checkpoints
     * @throws StaleProposalException when the parts that are next in line are not the ones of the proposal any more
     */
    public RelationApplier.Result commit(Manuscript manuscript, Proposal proposal, boolean logged, boolean runStart) throws Exception {
        synchronized (processService.lockOf(manuscript)) {
            CharacterBook book = service.load(manuscript);
            Before before = processService.before(book);
            List<Part> branch = processService.branch(manuscript);
            List<Part> next = BranchProcessor.pending(book, branch, branch.size(), proposal.parts().size());
            if (!BranchProcessor.sameParts(next, proposal.parts())) {
                throw new StaleProposalException("The story changed while the changes were being reviewed");
            }
            if (!proposal.parts().isEmpty()) {
                int end = BranchProcessor.indexOf(branch, proposal.parts().getLast().uuid()) + 1;
                BranchProcessor.process(book, branch, end, List.of(), System.currentTimeMillis(), proposal.parts().size());
                book.getTracking().partsRead(proposal.parts().size());
            }
            RelationApplier.Result result = RelationApplier.apply(book, proposal.changes(), System.currentTimeMillis(), logged);
            service.save(manuscript, book);
            processService.checkpoint(manuscript, before, Checkpoint.Kind.RUN, result.applied(), 0, runStart);
            service.changed(manuscript);
            return result;
        }
    }

    /**
     * The tidy: asks the model which relationships are over, are worded badly or say the same thing twice, with the last processed
     * parts. Blocks until the answer is there. Nothing is stored; without anything to tidy the proposal is empty and the model is not
     * asked.
     *
     * @param live told what the model writes while it writes it, may be {@code null}
     */
    public Proposal proposeTidy(Manuscript manuscript, Live live) throws Exception {
        CharacterBook book = service.load(manuscript);
        RunSettings settings = book.getSettings();
        List<Part> branch = processService.branch(manuscript);
        BranchProcessor.align(book, branch);
        int cursor = Math.min(BranchProcessor.cursorPosition(book, branch), branch.size());
        if (cursor <= 0) {
            return Proposal.nothingToTidy();
        }
        List<Part> recent = new ArrayList<>(branch.subList(Math.max(0, cursor - settings.getTidyEveryParts()), cursor));
        String part = branch.get(cursor - 1).uuid();
        String system = manuscriptService.resolveExtension(manuscript, RelationInherited.TIDY_PROMPT).value();

        RelationPrompt.Request request = RelationPrompt.tidy(book, recent, system);
        if (request.isEmpty()) {
            return Proposal.nothingToTidy();
        }
        ModelSelection model = model(manuscript, settings);
        InferenceService inference = inferenceServices.forAIOrThrow(model.ai());
        long budget = TrackerModels.promptBudget(model.ai());
        String note = "";
        // the oldest parts go first when the request does not fit
        while (recent.size() > 1 && tokens(inference, request) > budget) {
            recent.removeFirst();
            request = RelationPrompt.tidy(book, recent, system);
            note = "Only the last " + recent.size() + " part(s) fit.";
        }
        if (request.isEmpty()) {
            return Proposal.nothingToTidy();
        }
        if (tokens(inference, request) > budget) {
            throw new IllegalStateException("The last part does not fit the context of the model together with the characters");
        }

        ModelCall.Read<RelationTidyAnswer> read = modelCall.askAndRead(model, manuscript, SOURCE, request.system(), request.user(), live, null,
                given -> parse(given, RelationTidyAnswer.class));
        RelationChangeBuilder.Result checked = RelationTidyBuilder.build(book, request, read.value(), part);
        return new Proposal(List.of(), checked.changes(), checked.dropped(), true, note, read.answered().text(), 0,
                read.answered().reasoning(), true);
    }

    /**
     * Applies the reviewed changes of the tidy; the cursor does not move and the parts are counted again from here for the automatic
     * tidy. A change whose relationship is not current any more, or was locked meanwhile, is skipped.
     *
     * @param runStart whether the tidy is a run of its own (not the automatic one at the end of a run), see {@link #commit}
     */
    public RelationApplier.Result commitTidy(Manuscript manuscript, Proposal proposal, boolean logged, boolean runStart) throws Exception {
        synchronized (processService.lockOf(manuscript)) {
            CharacterBook book = service.load(manuscript);
            Before before = processService.before(book);
            book.getTracking().tidied();
            RelationApplier.Result result = RelationApplier.apply(book, proposal.changes(), System.currentTimeMillis(), logged);
            service.save(manuscript, book);
            processService.checkpoint(manuscript, before, Checkpoint.Kind.TIDY, result.applied(), 0, runStart);
            service.changed(manuscript);
            return result;
        }
    }

    /** Applies a proposal the user (or an agent for them) reviewed, of the reading or of the tidy. */
    public RelationApplier.Result commitReviewed(Manuscript manuscript, Proposal proposal) throws Exception {
        return proposal.tidy() ? commitTidy(manuscript, proposal, false, true) : commit(manuscript, proposal, false, true);
    }

    /** A tidy found nothing to change: the parts are counted from here for the automatic tidy. */
    public void markTidied(Manuscript manuscript) throws Exception {
        synchronized (processService.lockOf(manuscript)) {
            CharacterBook book = service.load(manuscript);
            book.getTracking().tidied();
            service.save(manuscript, book);
        }
    }

    private ModelSelection model(Manuscript manuscript, RunSettings settings) throws Exception {
        ModelSelection model = models.resolve(manuscript, settings.getAiUuid(), settings.getProtocolUuid());
        if (model == null) {
            throw new IllegalStateException("There is no model for the relationships: the book has none and neither have your defaults");
        }
        return model;
    }

    private static long tokens(InferenceService service, RelationPrompt.Request request) throws Exception {
        return TrackerModels.tokens(service, request.system(), request.user());
    }

    /** The answer in the shape of the class; throws when the model did not answer in the expected form. */
    private static <T> T parse(ModelCall.Answered answered, Class<T> type) {
        try {
            return StructuredOutputs.parse(answered.text(), type);
        } catch (Exception e) {
            throw new IllegalStateException("The model did not answer in the expected form: " + e.getMessage(), e);
        }
    }
}
