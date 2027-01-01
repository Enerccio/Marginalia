package com.github.enerccio.marginalia.extensions.formsofaddress.service;

import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.domain.service.InferenceServices;
import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.ContentGate;
import com.github.enerccio.marginalia.domain.service.LorebookEntryService;
import com.github.enerccio.marginalia.domain.service.LorebookService;
import com.github.enerccio.marginalia.domain.service.ManuscriptService;
import com.github.enerccio.marginalia.extensions.formsofaddress.model.AddressData;
import com.github.enerccio.marginalia.extensions.formsofaddress.model.AddressText;
import com.github.enerccio.marginalia.extensions.storytracker.characters.CharacterTrackerCharacters;
import com.github.enerccio.marginalia.extensions.storytracker.scene.PresentCharacters;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.*;
import java.util.function.Consumer;

/**
 * The forms of address of a book: read, changed, counted, and where new characters are imported from.
 */
@Configurable
public class AddressService {

    /** Buffer for the headers of the inserted message, like {@code PrepareContentStep} adds for every story part. */
    private static final long MESSAGE_BUFFER_TOKENS = 100;

    /** What a generation inserts; kept from the moment its tokens are counted. */
    public record Insertion(String text, int depth, LLMRole role) {
    }

    /** A character that can be imported, and whether it comes from the Character Tracker (else from a lorebook). */
    public record Candidate(String name, String description, boolean tracked) {
    }

    @Autowired
    private ManuscriptService manuscriptService;

    @Autowired
    private InferenceServices inferenceServices;

    @Autowired
    private LorebookService lorebookService;

    @Autowired
    private LorebookEntryService lorebookEntryService;

    @Autowired
    private ContentGate contentGate;

    private final Gson gson = new Gson();

    public AddressData read(Manuscript manuscript) {
        JsonObject attributes = manuscript.getAttributes();
        AddressData data = attributes != null && attributes.has(AddressData.KEY)
                ? gson.fromJson(attributes.get(AddressData.KEY), AddressData.class) : null;
        return data != null ? data : new AddressData();
    }

    /** The forms as they are stored now: the book the caller holds may be from an earlier time. */
    public AddressData load(Manuscript manuscript) throws Exception {
        return read(current(manuscript));
    }

    /**
     * Applies a change to the stored forms, so two open views of the book do not overwrite each other's fields.
     *
     * @return the forms after the change
     */
    public AddressData edit(Manuscript manuscript, Consumer<AddressData> change) throws Exception {
        AddressData[] result = new AddressData[1];
        manuscriptService.update(manuscript, book -> {
            AddressData data = read(book);
            change.accept(data);
            JsonObject attributes = book.getAttributes();
            if (attributes == null) {
                attributes = new JsonObject();
                book.setAttributes(attributes);
            }
            attributes.add(AddressData.KEY, gson.toJsonTree(data));
            result[0] = data;
        });
        return result[0];
    }

    /** What a generation of the book inserts, {@code null} when it is switched off or nothing is filled in. */
    public Insertion insertion(AddressData data) {
        String text = data.isEnabled() ? AddressText.build(data) : "";
        return text.isEmpty() ? null : new Insertion(text, data.getDepth(), data.getRole());
    }

    /** Tokens the insertion takes in the prompt of the model that generates. */
    public long countTokens(AI ai, Insertion insertion) throws Exception {
        return inferenceServices.forAI(ai).countTokens(insertion.text()) + MESSAGE_BUFFER_TOKENS;
    }

    /** Approximate size of the text for the model of the book. */
    public long estimateTokens(Manuscript manuscript, String text) throws Exception {
        return text.isEmpty() ? 0 : inferenceServices.forAI(manuscript.getAi()).countTokensApprox(text);
    }

    /**
     * The characters of the Character Tracker, then the entries of the lorebooks of the book; without those that are in
     * the matrix already, and every name once.
     */
    public List<Candidate> candidates(Manuscript manuscript) throws Exception {
        Manuscript book = current(manuscript);
        List<Candidate> found = new ArrayList<>();
        CharacterTrackerCharacters.read(book.getAttributes())
                .forEach(character -> found.add(new Candidate(character.name(), character.tagline(), true)));
        for (LorebookEntry entry : loreEntries(book)) {
            found.add(new Candidate(entry.getName(), entry.getText(null), false));
        }
        return selectable(found, read(book));
    }

    static List<Candidate> selectable(List<Candidate> found, AddressData data) {
        Set<String> names = new HashSet<>();
        return found.stream().filter(candidate -> {
            String name = PresentCharacters.normalize(candidate.name());
            return !name.isEmpty() && !data.hasName(candidate.name(), null) && names.add(name);
        }).toList();
    }

    private List<LorebookEntry> loreEntries(Manuscript book) throws Exception {
        Lorebook root = book.getLorebook() != null ? lorebookService.find(book.getLorebook()) : null;
        if (root == null) {
            return List.of();
        }
        List<LorebookEntry> entries = new ArrayList<>();
        for (Lorebook lorebook : contentGate.visible(root, (ContentRating) null)) {
            if (!lorebook.isDeleted()) {
                lorebookEntryService.getEntriesForLorebook(lorebook).stream().filter(entry -> !entry.isDeleted()).forEach(entries::add);
            }
        }
        entries.sort(Comparator.comparingInt(LorebookEntry::getOrder));
        return entries;
    }

    private Manuscript current(Manuscript manuscript) throws Exception {
        Manuscript current = manuscriptService.find(manuscript);
        return current != null ? current : manuscript;
    }
}
