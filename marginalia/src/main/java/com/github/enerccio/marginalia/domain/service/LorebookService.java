package com.github.enerccio.marginalia.domain.service;

import com.github.enerccio.llm.commons.domain.service.ExtendableService;

import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.repository.LorebookRepository;
import com.github.enerccio.marginalia.domain.service.agent.UuidPair;
import com.github.enerccio.marginalia.utils.NameRenames;

import com.google.gson.JsonArray;

import java.util.Collection;
import java.util.List;
import java.util.Map;

public interface LorebookService extends ExtendableService<Lorebook, LorebookRepository> {

    /**
     * @return the lorebooks of the current user that are not working copies of agents; what the UI lists
     */
    List<Lorebook> findAllRegularForUser() throws Exception;

    /**
     * @return the lorebooks of the current user that are working copies of agents
     */
    List<Lorebook> findAllAgenticForUser() throws Exception;

    List<Lorebook> getSubbooks(Lorebook lorebook) throws Exception;

    /**
     * The lorebook and its subbooks, however deep (not the deleted ones), the lorebook first, each lorebook once.
     */
    List<Lorebook> getLorebookTree(Lorebook lorebook) throws Exception;

    /**
     * Whether making {@code subbook} a subbook of {@code parent} would make a lorebook contain itself: it is the parent, or
     * the parent is one of its subbooks, however deep.
     */
    boolean wouldCycle(Lorebook parent, Lorebook subbook) throws Exception;

    /**
     * Makes the lorebook a subbook of the parent, if it is not one already.
     *
     * @return the saved parent
     * @throws LorebookCycleException   when the lorebook would contain itself
     * @throws IllegalArgumentException when a lorebook is not the user's, or one of them is a working copy of an agent and the
     *                                  other is not
     */
    Lorebook addSubbook(Lorebook parent, Lorebook subbook) throws Exception;

    /**
     * Brings back a lorebook that was deleted, with the entries and tags that went with it (what the trash does), for the lorebook
     * of the user. A lorebook that is not deleted is returned as it is. It is not made a subbook of anything.
     *
     * @return the restored lorebook
     * @throws IllegalArgumentException when the lorebook is not the user's
     * @throws IllegalStateException    when it can't be restored because something it depends on is deleted too
     */
    Lorebook restore(Lorebook lorebook) throws Exception;

    /**
     * Takes the lorebook out of the subbooks of the parent (nothing happens when it is not one).
     *
     * @return the saved parent
     */
    Lorebook removeSubbook(Lorebook parent, Lorebook subbook) throws Exception;

    /**
     * Replaces the subbooks of the lorebook.
     *
     * @return the saved parent
     * @throws LorebookCycleException when one of them would make the lorebook contain itself; nothing is changed
     */
    Lorebook setSubbooks(Lorebook parent, Collection<Lorebook> subbooks) throws Exception;

    /**
     * Makes a new, enabled lorebook with the name and adds it as a subbook of the parent (a working copy of an agent when
     * the parent is one).
     *
     * @return the new lorebook
     */
    Lorebook createSubbook(Lorebook parent, String name) throws Exception;

    Lorebook fillEntries(Lorebook book) throws Exception;

    /**
     * Makes a new lorebook of the user with the entries (their settings, tags and negative tags), the tags and the
     * attributes of the lorebook. The subbooks are not copied, the clone is linked to the same ones.
     *
     * @param name the name of the clone, the name of the lorebook when blank
     * @return the new lorebook
     * @throws IllegalArgumentException when the lorebook is not the user's or is a working copy of an agent
     */
    Lorebook cloneLorebook(Lorebook source, String name) throws Exception;

    /**
     * The lorebooks that other users share (the flag {@link Lorebook#isShared()}), what "Import from other user" lists: not
     * the user's own, not deleted, not working copies of agents. They are for reading and for {@link #importShared}, the
     * current user can't change them. The owner of each is {@link Lorebook#getOwner()}.
     */
    List<Lorebook> findAllShared() throws Exception;

    /**
     * Makes a copy of a lorebook another user shares: new lorebooks of the current user with the entries (their settings, tags
     * and negative tags), the tags, the description and the attributes of the lorebook and of its sub lorebooks, however deep,
     * the structure kept. Only the sub lorebooks that are shared themselves are copied (the other user's lorebooks can't be
     * linked), a sub lorebook that is not shared is left out together with everything below it. The copies are private and
     * enabled as the originals are, with new uuids.
     *
     * @param name the name of the copy of the lorebook, the name of the lorebook when blank
     * @return the copy of the lorebook
     * @throws IllegalArgumentException when the lorebook is not shared (any more), is the user's own or does not exist
     */
    Lorebook importShared(Lorebook source, String name) throws Exception;

    /**
     * The sub lorebooks of the lorebook, however deep, that are not shared (not the lorebook itself): what
     * {@link #importShared} leaves out when the lorebook is shared and these are not.
     *
     * @throws IllegalArgumentException when the lorebook is not the user's
     */
    List<Lorebook> findUnsharedSubbooks(Lorebook lorebook) throws Exception;

    /**
     * Shares the lorebook, and its sub lorebooks too when asked: all of them, however deep, that are not shared yet. Unsharing
     * is a plain {@code setShared(false)} and {@code save}, it does not touch the sub lorebooks.
     *
     * @param withSubbooks whether to share the sub lorebooks as well
     * @return the saved lorebook
     * @throws IllegalArgumentException when the lorebook is not the user's or is a working copy of an agent
     */
    Lorebook share(Lorebook lorebook, boolean withSubbooks) throws Exception;

    /**
     * {@link #importFromSillytavern(String, String, NameRenames)} without renames.
     */
    Lorebook importFromSillytavern(String json, String name) throws Exception;

    /**
     * Makes a new lorebook of a SillyTavern world info file ({@code SillyTavernEntryConverter} converts the entries).
     * The renames change the names in the name of the lorebook, the names, keys, contents and character filters of the
     * entries; when they are to be announced, an entry for each rename tells the model the old name (keywords: both names).
     *
     * @param renames the names to change, {@link NameRenames#NONE} for none
     * @throws IllegalArgumentException when the file is not world info
     */
    Lorebook importFromSillytavern(String json, String name, NameRenames renames) throws Exception;

    String exportLorebook(Lorebook lorebook) throws Exception;

    /**
     * The lorebook in the world info format of SillyTavern (the reverse of {@link #importFromSillytavern}): the entries
     * of the lorebook and of its subbooks in one list, root first. A filter becomes the keys of the entry (a text is
     * one key, keywords are keys, a regular expression a {@code /pattern/flags} key, no filter a constant entry), the
     * tags the character filter. Negative tags together with tags, the attributes of the entries and the structure of
     * the subbooks have no counterpart and are left out.
     */
    String exportToSillytavern(Lorebook lorebook) throws Exception;

    /**
     * The lorebook as one Markdown text for reading: a heading for each lorebook, entry and named section, with the tags, the filter
     * and the note of an entry. Disabled lorebooks and entries are in it, marked as disabled; images are left out.
     *
     * @param limit    what is rated above it is left out (see {@link ContentGate#visible} and {@link
     *                 com.github.enerccio.marginalia.domain.model.impl.LorebookEntry#sectionsAt}): lorebooks with everything under
     *                 them, entries, sections; an entry with no text left is not mentioned, one that lost a section has no filter, tags
     *                 and note. Null for everything
     * @param subbooks whether the sub lorebooks, however deep, go after the lorebook
     * @throws IllegalArgumentException when the lorebook is not the user's, or is rated above the limit itself
     */
    String exportToMarkdown(Lorebook lorebook, ContentRating limit, boolean subbooks) throws Exception;

    Lorebook importLorebook(String json, String name) throws Exception;

    /**
     * Serializes lorebook and all its (transitive) subbooks as flat list, root first. Subbooks are referenced by uuid.
     */
    JsonArray marshalLorebooks(Lorebook root) throws Exception;

    /**
     * As {@link #marshalLorebooks(Lorebook)}, the entries optionally with their {@code uuid}. The backup and export
     * format has none (the entries are matched by position when they are restored), a snapshot of the lorebooks to be
     * compared with the lorebooks later has to.
     */
    JsonArray marshalLorebooks(Lorebook root, boolean entryUuids) throws Exception;

    /**
     * Matches marshalled lorebooks against lorebooks of current user, first by uuid then by name.
     */
    List<LorebookImportCandidate> analyzeImport(JsonArray lorebooks, String rootUuid) throws Exception;

    /**
     * Imports marshalled lorebooks according to decisions (keyed by uuid, missing decision means skip unless
     * lorebook exists with same uuid). Returns resolved lorebooks keyed by marshalled uuid.
     */
    Map<String, Lorebook> importLorebooks(JsonArray lorebooks, Map<String, LorebookDecision> decisions) throws Exception;

    /**
     * Makes new working copies of marshalled lorebooks for an agent: every one of them is created again (nothing is
     * linked to the lorebooks of the user, not even by name), with a new uuid, hidden from the user's lists
     * ({@link Lorebook#isAgentic()}), the subbook structure and the entries kept. Returns the copies keyed by the
     * marshalled uuid.
     */
    Map<String, Lorebook> copyLorebooks(JsonArray lorebooks) throws Exception;

    /**
     * As {@link #copyLorebooks(JsonArray)}, reporting to {@code pairs} which lorebook and which entry of the copies was made
     * from which one of the marshalled ones (the uuids in it; an entry only has one when it was marshalled with
     * {@link #marshalLorebooks(Lorebook, boolean) entryUuids}).
     *
     * @param pairs where to add the pairs, null when nobody wants them
     */
    Map<String, Lorebook> copyLorebooks(JsonArray lorebooks, Collection<UuidPair> pairs) throws Exception;

    /**
     * Deletes for good the working copy of an agent, the lorebook and its subbooks with their entries and tags.
     *
     * @throws IllegalArgumentException when the lorebook, or one of its subbooks, is not a working copy of an agent
     */
    void deleteAgenticCopy(Lorebook root) throws Exception;

    enum LorebookMatch {
        EXISTING,
        SAME_NAME,
        NOT_FOUND,
    }

    enum LorebookDecision {
        LINK,
        CREATE,
        SKIP,
    }

    class LorebookImportCandidate {
        private String uuid;
        private String name;
        private int entryCount;
        private boolean root;
        private LorebookMatch match;
        private Lorebook matchedLorebook;
        private LorebookDecision decision;

        public String getUuid() {
            return uuid;
        }

        public void setUuid(String uuid) {
            this.uuid = uuid;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getEntryCount() {
            return entryCount;
        }

        public void setEntryCount(int entryCount) {
            this.entryCount = entryCount;
        }

        public boolean isRoot() {
            return root;
        }

        public void setRoot(boolean root) {
            this.root = root;
        }

        public LorebookMatch getMatch() {
            return match;
        }

        public void setMatch(LorebookMatch match) {
            this.match = match;
        }

        public Lorebook getMatchedLorebook() {
            return matchedLorebook;
        }

        public void setMatchedLorebook(Lorebook matchedLorebook) {
            this.matchedLorebook = matchedLorebook;
        }

        public LorebookDecision getDecision() {
            return decision;
        }

        public void setDecision(LorebookDecision decision) {
            this.decision = decision;
        }
    }

}