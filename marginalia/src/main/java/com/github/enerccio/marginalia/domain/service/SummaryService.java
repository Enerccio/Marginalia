package com.github.enerccio.marginalia.domain.service;

import com.github.enerccio.llm.commons.domain.service.CancellationToken;
import com.github.enerccio.llm.commons.domain.service.ExtendableService;

import com.github.enerccio.marginalia.domain.components.SummaryNode;
import com.github.enerccio.marginalia.domain.components.SummaryPlanner;
import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.model.impl.Summary;
import com.github.enerccio.marginalia.domain.repository.SummaryRepository;

import java.util.Collection;
import java.util.List;

public interface SummaryService extends ExtendableService<Summary, SummaryRepository> {

    CancellationToken createSummary(Manuscript manuscript, ChatMessage from, AsyncCallback callback) throws Exception;

    /**
     * The parts of the active branch that no summary covers yet: the ones after the newest part that has a summary (all of them
     * when there is none), the oldest first. A summary made for one of them covers them down to that part, so this is where new
     * summaries start whatever summaries lie further back.
     */
    List<ChatMessage> unsummarizedParts(Manuscript manuscript) throws Exception;

    /**
     * Where {@link #createSummaries} would put the summaries: the parts of {@link #unsummarizedParts} cut by the options (see
     * {@link SummaryPlanner}), a block never gets longer than the model of the book can read.
     *
     * @param to the last part to cover, null for the end of the story
     * @return the parts that get a summary, the oldest first; empty when there is nothing to summarize
     * @throws IllegalArgumentException when {@code to} is not one of the parts without a summary
     */
    List<ChatMessage> planSummaries(Manuscript manuscript, SummaryPlanner.Options options, ChatMessage to) throws Exception;

    /**
     * Writes a summary for each of the parts, one after another, the oldest first, each as {@link #createSummary} does (it covers
     * the parts down to the one after the summary before it). Every summary is stored when it is written, so a stop or an error
     * leaves those before it.
     *
     * @param parts the parts that get a summary, the oldest first, as {@link #planSummaries} gives them
     * @return null when the book has no model or there are no parts
     * @throws ManuscriptLockedException when an agent works on the book
     */
    CancellationToken createSummaries(Manuscript manuscript, List<ChatMessage> parts, BatchCallback callback) throws Exception;

    /**
     * What {@link #createSummaries} reports, on the threads the model answers on.
     */
    interface BatchCallback {
        /** The summary of the part is being written. */
        void onStep(int number, int total, ChatMessage part) throws Exception;

        /** The reasoning and the text of the summary being written, as far as they arrived. */
        void onSummaryProgress(String reasoning, String summary) throws Exception;

        /** Every summary was written. */
        void onFinished(int count) throws Exception;

        /** Stopped, {@code done} summaries were written before. */
        void onTerminated(int done) throws Exception;

        /** Failed (the prompt does not fit, the model failed or answered nothing), {@code done} summaries were written before. */
        void onError(Throwable throwable, int done) throws Exception;
    }

    /**
     * Merges the summaries from {@code from} (newest) to {@code to} (oldest) of the branch into one meta summary
     * stored on {@code from}, where it replaces the summary {@code from} had. Summaries the generation does not use
     * (already merged into another meta summary) are not merged again. {@code to} is rounded up to the end of the
     * summary block it is in.
     *
     * @return null when the range is not valid or there is nothing to merge
     */
    CancellationToken createMetaSummary(Manuscript manuscript, ChatMessage from, ChatMessage to, AsyncCallback callback) throws Exception;

    /**
     * Puts the finished meta summary on the message, the summary the message had is kept inside the meta summary.
     * The meta summary takes over uuid of the replaced summary, so meta summaries pointing to it still find it.
     */
    Summary attachMetaSummary(Summary metaSummary, ChatMessage message) throws Exception;

    /**
     * Soft deletes the summaries of all messages of the manuscript, for the delete of the manuscript.
     */
    void softDeleteForManuscript(Manuscript manuscript) throws Exception;

    /**
     * Soft deletes the summaries of the messages with the ids, for the delete of the messages.
     */
    void softDeleteForMessages(Collection<Long> messageIds) throws Exception;

    /**
     * Removes the summary of the message.
     *
     * @param unwind for a meta summary restores the summary it replaced instead of leaving the message without summary
     * @return the updated message
     */
    ChatMessage removeSummary(ChatMessage message, boolean unwind) throws Exception;

    Summary copySummary(Summary summary) throws Exception;

    /**
     * Writes every summary the active branch has again with the model, for when the summary prompts changed and the
     * summaries should follow them. Starts with the oldest and goes on one request at a time; a meta summary is made
     * after the summaries it stands in for (the inner ones first, a meta summary of meta summaries last), from their new
     * texts. Each summary keeps its place, its uuid and what points to it, and gets the hash of the story it covers, so
     * the ones that were outdated are valid afterwards.
     * <p>
     * Nothing is stored until the last summary is written: a stop or an error leaves every summary as it was.
     *
     * @return null when the book has no model or no summaries
     * @throws ManuscriptLockedException when an agent works on the book
     */
    CancellationToken resummarize(Manuscript manuscript, ResummaryCallback callback) throws Exception;


    /**
     * Says that the summaries of the branch still describe the story: works out their hash again from the story as it is
     * now, the way a search and replace does for the texts it changed. For the author (or an agent) who edited a part
     * and knows that what the summary says is still true.
     *
     * @param newestFirst the branch, from the newest part to the root
     * @param only        the part whose summary is revalidated, all the summaries of the branch when null
     * @return the summaries that were outdated and are valid now, oldest first
     * @throws ManuscriptLockedException when an agent works on the book
     */
    List<SummaryBlock> revalidate(Manuscript manuscript, List<ChatMessage> newestFirst, ChatMessage only) throws Exception;

    /**
     * {@link #revalidate(Manuscript, List, ChatMessage)} on the active branch of the book, for the summaries overview.
     *
     * @param only the part whose summary is revalidated, all the outdated summaries of the branch when null
     * @return the summaries that were outdated and are valid now, oldest first, empty when the book has no story
     * @throws ManuscriptLockedException when an agent works on the book
     */
    List<SummaryBlock> revalidateActiveBranch(Manuscript manuscript, ChatMessage only) throws Exception;

    /**
     * Says that the given summaries still describe the story: stores the hash of their block as it was collected (so they must
     * come from {@link #collectBlocks} after the change of the story, like the outdated summaries of
     * {@link ChatMessageService.PartEdit}).
     *
     * @throws ManuscriptLockedException when an agent works on the book
     */
    void revalidate(Manuscript manuscript, Collection<SummaryBlock> blocks) throws Exception;

    /**
     * Changes the text of the summary, its token count is counted again.
     * <p>
     * Only for summaries that no meta summary stands in for: the text of those is a part of the hash of the meta summary.
     */
    Summary updateSummaryText(Manuscript manuscript, Summary summary, String text) throws Exception;

    /**
     * The summaries generation uses on the active branch of the book, as a text file to edit and import again
     * ({@link com.github.enerccio.marginalia.utils.SummaryTransfer}): the oldest first, meta summaries as one summary each.
     * The summaries a meta summary stands in for are not in it, they are part of its hash and are never changed.
     */
    String exportSummaries(Manuscript manuscript) throws Exception;

    /**
     * Matches the summaries of an exported file to the summaries generation uses on the active branch of the book, changes
     * nothing. A summary belongs to the part with the uuid it names; with {@code byPosition} one whose part is not in the
     * branch (a file of another book, a copy has other uuids) goes to the summary on the part at the same position.
     *
     * @throws IllegalArgumentException when the text is not a file made by {@link #exportSummaries}
     */
    List<ImportEntry> analyzeImport(Manuscript manuscript, String text, boolean byPosition) throws Exception;

    /**
     * Writes the texts of the entries that are {@link ImportStatus#isChange() changes}, all or none.
     *
     * @return how many summaries were changed
     * @throws ManuscriptLockedException when an agent works on the book
     */
    int applyImport(Manuscript manuscript, List<ImportEntry> entries) throws Exception;

    /**
     * What an import does to one summary.
     */
    enum ImportStatus {
        /** The part of the summary was found and the text differs. */
        CHANGED,
        /** The part is not in the branch, the summary at the same position gets the text. */
        CHANGED_BY_POSITION,
        /** The text is the one the summary has. */
        UNCHANGED,
        /** No summary of the branch to put the text on (also when another entry of the file took it). */
        NOT_FOUND,
        /** The text of the file is empty, it would leave the part without a summary text. */
        EMPTY;

        public boolean isChange() {
            return this == CHANGED || this == CHANGED_BY_POSITION;
        }
    }

    /**
     * @param part   uuid of the part in the file
     * @param order  position of the part in the file
     * @param text   the text of the file
     * @param target the summary of the branch the text goes to, null when {@link ImportStatus#NOT_FOUND}
     */
    record ImportEntry(String part, int order, String text, ImportStatus status, SummaryNode target) {
    }

    /**
     * The summaries of the branch as {@link #collectBlocks} finds them, with the summaries a meta summary stands in for
     * (the one it replaced on its part and the ones further down the branch) as children, oldest first.
     *
     * @param newestFirst branch from the newest message to the root
     * @return top level nodes, oldest first
     */
    List<SummaryNode> collectTree(List<ChatMessage> newestFirst) throws Exception;

    /**
     * {@link #collectTree(List)} of the active branch of the book, empty when the book has no story.
     */
    List<SummaryNode> collectTree(Manuscript manuscript) throws Exception;

    /**
     * Splits the branch into the summary blocks generation uses, a block starts at message with summary and lasts to
     * the next block. Summaries a meta summary stands in for are not blocks, the messages and summaries between are part
     * of the meta summary block (and its hash).
     *
     * @param newestFirst branch from the newest message to the root
     * @return blocks newest first, messages newer than the first summary are not in any block
     */
    List<SummaryBlock> collectBlocks(List<ChatMessage> newestFirst) throws Exception;

    /**
     * As {@link #collectBlocks(List)} with the hashes the blocks would have if the story had the texts of {@code texts}: tells
     * which summaries a change of the story would make outdated before the change is made.
     */
    List<SummaryBlock> collectBlocks(List<ChatMessage> newestFirst, BlockTexts texts) throws Exception;

    /**
     * The first block of a branch that is given from the message with the summary down to the root, with the hash the
     * block would have if the story had the texts of {@code texts}. Gives the hash a summary needs after a change of
     * the story (a search and replace) without walking the whole branch.
     *
     * @param newestFirst the message with the summary and its ancestors, newest first
     * @return null when the first message has no summary
     */
    SummaryBlock collectFirstBlock(java.util.Iterator<ChatMessage> newestFirst, BlockTexts texts) throws Exception;

    /**
     * The texts the hash of a summary block is made of.
     */
    interface BlockTexts {

        /**
         * The story as it is saved.
         */
        BlockTexts CURRENT = new BlockTexts() {
            @Override
            public String response(ChatMessage message) {
                return message.getResponse();
            }

            @Override
            public String summary(Summary summary) {
                return summary.getSummary();
            }
        };

        String response(ChatMessage message);

        String summary(Summary summary);

    }

    /**
     * @param hash hash of the block as it is now, compared to {@link Summary#getSummaryMessageHash()} it tells whether
     *             the summary still describes the story
     */
    record SummaryBlock(ChatMessage head, Summary summary, String hash) {

        public boolean isValid() {
            return hash.equals(summary.getSummaryMessageHash());
        }

    }

    /**
     * What {@link #resummarize} reports, on the threads the model answers on.
     */
    interface ResummaryCallback {

        /**
         * The next summary is being written.
         *
         * @param number 1 based number of the summary, of {@code total}
         * @param part   the part the summary belongs to
         * @param meta   whether it is a meta summary
         */
        void onStep(int number, int total, ChatMessage part, boolean meta) throws Exception;

        /** The reasoning and the text of the summary being written, as far as they arrived. */
        void onSummaryProgress(String reasoning, String summary) throws Exception;

        /** Every summary was written and stored. */
        void onFinished(int count) throws Exception;

        /** Stopped, nothing was changed. */
        void onTerminated() throws Exception;

        /** Failed (the prompt does not fit, the model failed or answered nothing), nothing was changed. */
        void onError(Throwable throwable) throws Exception;

    }

    interface AsyncCallback {

        void onSummaryProgress(String reasoning, String summary) throws Exception;
        void onSummaryFinished(Summary summary) throws Exception;
        void onSummaryTerminated() throws Exception;
        void onError(Throwable throwable) throws Exception;

    }

}
