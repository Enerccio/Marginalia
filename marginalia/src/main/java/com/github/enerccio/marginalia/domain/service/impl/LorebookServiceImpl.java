package com.github.enerccio.marginalia.domain.service.impl;

import com.github.enerccio.marginalia.utils.NameRenames;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.domain.service.impl.ExtendableServiceImpl;

import com.github.enerccio.marginalia.domain.collections.ActivationContext;
import com.github.enerccio.marginalia.domain.collections.AgentRunPairKind;
import com.github.enerccio.marginalia.domain.collections.FilteringMode;
import com.github.enerccio.marginalia.domain.collections.InsertionMode;
import com.github.enerccio.llm.commons.domain.model.ExtendableEntity;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.llm.commons.domain.model.impl.Resource;
import com.github.enerccio.llm.commons.domain.model.impl.Tag;
import com.github.enerccio.marginalia.domain.repository.LorebookRepository;
import com.github.enerccio.llm.commons.domain.security.model.User;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.marginalia.domain.service.agent.UuidPair;
import com.github.enerccio.llm.commons.domain.traits.CommonTx;
import com.github.enerccio.llm.commons.domain.traits.CommonTxReadOnly;
import com.google.gson.*;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Hibernate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;

import java.util.*;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;

public class LorebookServiceImpl extends ExtendableServiceImpl<Lorebook, LorebookRepository> implements LorebookService {
    private static final Logger log = LoggerFactory.getLogger(LorebookServiceImpl.class);
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().serializeNulls().create();

    public static final String EXPORT_FORMAT = "marginalia-lorebook";
    public static final int EXPORT_VERSION = 2;

    @Autowired
    private Localization loc;

    @Autowired
    private LorebookEntryService lorebookEntryService;

    @Autowired
    private TagRelationService tagRelationService;

    @Autowired
    private TagService tagService;

    @Autowired
    private ResourceService resourceService;

    @Autowired
    @Lazy
    private AgentRunService agentRunService;

    @Autowired
    @Lazy
    private TrashService trashService;

    @Autowired
    @Lazy
    private AgentService agentService;

    @Autowired
    @Lazy
    private ContentGate contentGate;

    /**
     * The lorebooks of a book an agent works on can't be changed, see {@link AgentRunService#checkNotLocked(Lorebook)}.
     */
    @Override
    @CommonTx
    public Lorebook save(Lorebook lorebook) throws Exception {
        if (lorebook != null && lorebook.getId() != null) {
            agentRunService.checkNotLocked(lorebook);
        }
        return super.save(lorebook);
    }

    /**
     * A soft deleted lorebook takes its entries (with their tags), its tags and its lorebook agent with it. Books that include it as a
     * subbook only lose the link when it is purged.
     */
    @Override
    @CommonTx
    public Lorebook delete(Lorebook lorebook, boolean hard) throws Exception {
        if (lorebook != null && lorebook.getId() != null) {
            agentRunService.checkNotLocked(lorebook);
        }
        if (!hard && lorebook != null && lorebook.getId() != null) {
            for (LorebookEntry entry : lorebookEntryService.getEntriesForLorebook(lorebook)) {
                lorebookEntryService.delete(entry, false);
            }
            tagRelationService.deleteForObject(lorebook, false);
            // a lorebook agent goes with its lorebook, as a book agent with its book
            agentService.deleteForLorebook(lorebook, false);
        }
        return super.delete(lorebook, hard);
    }

    @Override
    @CommonTxReadOnly
    public List<Lorebook> findAllRegularForUser() throws Exception {
        return getRepository().findAllByAgentic(false, currentUser);
    }

    @Override
    @CommonTxReadOnly
    public List<Lorebook> findAllAgenticForUser() throws Exception {
        return getRepository().findAllByAgentic(true, currentUser);
    }

    @Override
    @CommonTxReadOnly
    public List<Lorebook> getSubbooks(Lorebook lorebook) throws Exception {
        Lorebook refresh = find(lorebook);
        List<Lorebook> subbooks = new ArrayList<>();
        // a lorebook made in this transaction has no list until it is flushed
        for (Lorebook l : refresh.getSubbooks() == null ? List.<Lorebook>of() : refresh.getSubbooks()) {
            Lorebook subbook = find(l);
            if (subbook != null && !subbook.isDeleted()) {
                subbooks.add(subbook);
            }
        }
        return subbooks;
    }

    @Override
    @CommonTxReadOnly
    public List<Lorebook> getLorebookTree(Lorebook lorebook) throws Exception {
        List<Lorebook> tree = new ArrayList<>();
        Set<Long> seen = new HashSet<>();
        Deque<Lorebook> queue = new ArrayDeque<>();
        queue.add(lorebook);
        while (!queue.isEmpty()) {
            Lorebook book = queue.remove();
            if (book.getId() == null || !seen.add(book.getId())) {
                continue;
            }
            tree.add(book);
            queue.addAll(getSubbooks(book));
        }
        return tree;
    }

    @Override
    @CommonTxReadOnly
    public boolean wouldCycle(Lorebook parent, Lorebook subbook) throws Exception {
        Lorebook p = own(parent);
        Lorebook sub = own(subbook);
        return reaches(sub, p.getId());
    }

    /**
     * Whether the lorebook is the one with the id, or has it among its subbooks, however deep.
     */
    private boolean reaches(Lorebook start, Long id) throws Exception {
        Set<Long> visited = new HashSet<>();
        Deque<Lorebook> queue = new ArrayDeque<>();
        queue.add(start);
        while (!queue.isEmpty()) {
            Lorebook current = queue.remove();
            if (current == null || current.getId() == null || !visited.add(current.getId())) {
                continue;
            }
            if (current.getId().equals(id)) {
                return true;
            }
            if (current.getSubbooks() != null) {
                queue.addAll(current.getSubbooks());
            }
        }
        return false;
    }

    /**
     * The stored lorebook of the current user.
     */
    private Lorebook own(Lorebook lorebook) throws Exception {
        Lorebook stored = lorebook == null || lorebook.getUuid() == null ? null : (Lorebook) Hibernate.unproxy(findForUser(lorebook.getUuid()));
        if (stored == null || stored.isDeleted()) {
            throw new IllegalArgumentException("The lorebook does not exist");
        }
        return stored;
    }

    private void checkSameKind(Lorebook parent, Lorebook subbook) {
        if (parent.isAgentic() != subbook.isAgentic()) {
            throw new IllegalArgumentException("A working copy of an agent and a lorebook of the user can't be mixed");
        }
    }

    private void checkNoCycle(Lorebook parent, Lorebook subbook) throws Exception {
        if (reaches(subbook, parent.getId())) {
            throw new LorebookCycleException("The lorebook " + subbook.getName() + " can't be a subbook of " + parent.getName()
                    + ", it would contain itself");
        }
    }

    @Override
    @CommonTx
    public Lorebook addSubbook(Lorebook parent, Lorebook subbook) throws Exception {
        Lorebook p = own(parent);
        Lorebook sub = own(subbook);
        checkSameKind(p, sub);
        checkNoCycle(p, sub);
        List<Lorebook> subbooks = p.getSubbooks() == null ? new ArrayList<>() : new ArrayList<>(p.getSubbooks());
        if (subbooks.stream().noneMatch(l -> l.getId().equals(sub.getId()))) {
            subbooks.add(sub);
            p.setSubbooks(subbooks);
            p = save(p);
        }
        return p;
    }

    @Override
    @CommonTx
    public Lorebook restore(Lorebook lorebook) throws Exception {
        Lorebook stored = lorebook == null || lorebook.getId() == null ? null : (Lorebook) Hibernate.unproxy(find(lorebook.getId()));
        if (stored == null || stored.getOwner() == null || !stored.getOwner().getId().equals(currentUser.getId())) {
            throw new IllegalArgumentException("The lorebook does not exist");
        }
        if (!stored.isDeleted()) {
            return stored;
        }
        agentRunService.checkNotLocked(stored);
        TrashService.RestoreResult result = trashService.restore(List.of(new CleanupService.EntityKey(Lorebook.class, stored.getId())));
        if (!result.getBlocked().isEmpty()) {
            throw new IllegalStateException("The lorebook can't be restored, it depends on " + result.getBlocked().values().stream()
                    .flatMap(List::stream).map(TrashService.Blocker::label).distinct().collect(Collectors.joining(", ")));
        }
        return (Lorebook) Hibernate.unproxy(find(stored.getId()));
    }

    @Override
    @CommonTx
    public Lorebook removeSubbook(Lorebook parent, Lorebook subbook) throws Exception {
        Lorebook p = own(parent);
        if (subbook == null || p.getSubbooks() == null
                || p.getSubbooks().stream().noneMatch(l -> l.getId().equals(subbook.getId()))) {
            return p;
        }
        p.setSubbooks(p.getSubbooks().stream().filter(l -> !l.getId().equals(subbook.getId())).collect(Collectors.toCollection(ArrayList::new)));
        return save(p);
    }

    @Override
    @CommonTx
    public Lorebook setSubbooks(Lorebook parent, Collection<Lorebook> subbooks) throws Exception {
        Lorebook p = own(parent);
        List<Lorebook> chosen = new ArrayList<>();
        for (Lorebook candidate : subbooks == null ? List.<Lorebook>of() : subbooks) {
            Lorebook sub = own(candidate);
            checkSameKind(p, sub);
            checkNoCycle(p, sub);
            if (chosen.stream().noneMatch(l -> l.getId().equals(sub.getId()))) {
                chosen.add(sub);
            }
        }
        p.setSubbooks(chosen);
        return save(p);
    }

    @Override
    @CommonTx
    public Lorebook createSubbook(Lorebook parent, String name) throws Exception {
        Lorebook p = own(parent);
        if (StringUtils.isBlank(name)) {
            throw new IllegalArgumentException("The name can't be empty");
        }
        Lorebook created = new Lorebook();
        created.setName(name.trim());
        created.setEnabled(true);
        created.setSubbooks(new ArrayList<>());
        created.setAgentic(p.isAgentic());
        created = save(created);
        addSubbook(p, created);
        return created;
    }

    @Override
    @CommonTx
    public Lorebook cloneLorebook(Lorebook source, String name) throws Exception {
        Lorebook original = source == null ? null : findForUser(source.getUuid());
        if (original == null || original.isAgentic()) {
            throw new IllegalArgumentException("The lorebook does not exist");
        }

        JsonObject content = new JsonObject();
        content.add("tags", toJsonArray(tagRelationService.getTagsForObject(original)));
        JsonArray entries = new JsonArray();
        for (LorebookEntry entry : lorebookEntryService.getEntriesForLorebook(original)) {
            entries.add(marshalEntry(entry, false));
        }
        content.add("entries", entries);
        // the copy has images of its own: a resource deleted in one of them stays in the other
        remapImages(entries, memoized(this::copyOwnImage));

        Lorebook copy = new Lorebook();
        copy.setName(StringUtils.isBlank(name) ? original.getName() : name);
        copy.setEnabled(original.isEnabled());
        copy.setScanDepth(original.getScanDepth());
        copy.setOwnScanDepth(original.getOwnScanDepth());
        copy.setDescription(original.getDescription());
        copy.setRating(original.getRating());
        if (original.getAttributes() != null) {
            copy.setAttributes(original.getAttributes().deepCopy());
        }
        copy.setSubbooks(new ArrayList<>(getSubbooks(original)));
        copy = save(copy);
        unmarshalContent(copy, content, null);
        return copy;
    }

    @Override
    @CommonTxReadOnly
    public List<Lorebook> findAllShared() throws Exception {
        return getRepository().findAllShared(currentUser);
    }

    @Override
    @CommonTx
    public Lorebook importShared(Lorebook source, String name) throws Exception {
        // what the caller hands over is only a name for it, the sharing is checked on the stored lorebook
        Lorebook original = source == null || StringUtils.isBlank(source.getUuid()) ? null
                : getRepository().findShared(source.getUuid(), currentUser);
        if (original == null) {
            throw new IllegalArgumentException("The lorebook is not shared");
        }

        // the lorebooks of the other user can't be linked: the tree is copied, every lorebook of it with a new uuid (the copies
        // must not be taken for the originals if they are exported and imported back), but only the sub lorebooks that are
        // shared too: what the other user keeps to themselves is not read here
        JsonArray lorebooks = marshalLorebooks(original, false, Lorebook::isShared);
        Map<String, String> uuids = new HashMap<>();
        for (JsonElement element : lorebooks) {
            JsonObject bookObj = element.getAsJsonObject();
            uuids.put(getString(bookObj, "uuid"), UUID.randomUUID().toString());
        }
        Map<String, LorebookDecision> decisions = new HashMap<>();
        for (JsonElement element : lorebooks) {
            JsonObject bookObj = element.getAsJsonObject();
            bookObj.addProperty("uuid", uuids.get(getString(bookObj, "uuid")));
            JsonArray subbooks = new JsonArray();
            for (String subbook : extractStrings(bookObj, "subbooks")) {
                subbooks.add(uuids.getOrDefault(subbook, subbook));
            }
            bookObj.add("subbooks", subbooks);
            decisions.put(getString(bookObj, "uuid"), LorebookDecision.CREATE);
        }

        // the images are the other user's: the user gets copies of their own (only those the shared entries show)
        User owner = original.getOwner();
        UnaryOperator<String> adopt = memoized(uuid -> {
            try {
                Resource image = resourceService.copyImageOf(uuid, owner);
                return image == null ? null : image.getUuid();
            } catch (Exception e) {
                log.warn("The image {} of the shared lorebook can't be copied", uuid, e);
                return null;
            }
        });
        for (JsonElement element : lorebooks) {
            remapImages(entriesOf(element.getAsJsonObject()), adopt);
        }

        Lorebook copy = importLorebooks(lorebooks, decisions).get(uuids.get(original.getUuid()));
        if (copy == null) {
            throw new IllegalStateException("The lorebook was not copied");
        }
        if (StringUtils.isNotBlank(name) && !name.equals(copy.getName())) {
            copy.setName(name);
            copy = save(copy);
        }
        return copy;
    }

    @Override
    @CommonTxReadOnly
    public List<Lorebook> findUnsharedSubbooks(Lorebook lorebook) throws Exception {
        Lorebook root = own(lorebook);
        return getLorebookTree(root).stream()
                .filter(book -> !book.getId().equals(root.getId()) && !book.isShared())
                .toList();
    }

    @Override
    @CommonTx
    public Lorebook share(Lorebook lorebook, boolean withSubbooks) throws Exception {
        Lorebook root = own(lorebook);
        if (root.isAgentic()) {
            throw new IllegalArgumentException("A working copy of an agent can't be shared");
        }
        if (withSubbooks) {
            for (Lorebook book : findUnsharedSubbooks(root)) {
                book.setShared(true);
                save(book);
            }
        }
        root.setShared(true);
        return save(root);
    }

    @Override
    @CommonTxReadOnly
    public Lorebook fillEntries(Lorebook book) throws Exception {
        book.setCachedEntries(lorebookEntryService.getEntriesForLorebook(book));
        List<Tag> bookTags = tagRelationService.getTagsForObject(book);
        for (LorebookEntry entry : book.getCachedEntries()) {
            List<Tag> entryTags = tagRelationService.getTagsForObject(entry);
            List<Tag> entryNegativeTags = tagRelationService.getTagsForObject(entry, true);
            Set<String> positiveTags = new HashSet<>();
            for (Tag tag : bookTags) {
                positiveTags.add(tag.getValue());
            }
            for (Tag tag : entryTags) {
                positiveTags.add(tag.getValue());
            }
            entry.setCachedTags(positiveTags.stream().toList());
            entry.setCachedNegativeTags(entryNegativeTags.stream().map(Tag::getValue).toList());
        }
        return book;
    }

    @Override
    @CommonTx
    public Lorebook importFromSillytavern(String json, String name) throws Exception {
        return importFromSillytavern(json, name, NameRenames.NONE);
    }

    @Override
    @CommonTx
    public Lorebook importFromSillytavern(String json, String name, NameRenames renames) throws Exception {
        NameRenames names = renames == null ? NameRenames.NONE : renames;
        JsonObject rootObj = SillyTavernEntryConverter.parse(gson, json);

        // world info name stored in the file wins over the uploaded file name
        String bookName = SillyTavernEntryConverter.string(rootObj, "name");
        if (StringUtils.isBlank(bookName)) {
            bookName = name;
        }
        if (StringUtils.isBlank(bookName)) {
            bookName = loc.getValue(M_L.LABEL_IMPORTED_LOREBOOK);
        } else if (bookName.toLowerCase().endsWith(".json")) {
            bookName = bookName.substring(0, bookName.length() - 5);
        }
        bookName = names.apply(bookName.trim());

        Lorebook lorebook = new Lorebook();
        lorebook.setName(bookName);
        lorebook.setEnabled(true);
        lorebook = save(lorebook);

        for (JsonObject entryObj : SillyTavernEntryConverter.entries(rootObj)) {
            List<String> primaryKeys = SillyTavernEntryConverter.keys(entryObj, "key").stream().map(names::applyToKey).toList();
            List<String> secondaryKeys = SillyTavernEntryConverter.keys(entryObj, "keysecondary").stream().map(names::applyToKey).toList();

            LorebookEntry lorebookEntry = new LorebookEntry();
            lorebookEntry.setLorebook(lorebook);
            lorebookEntry.setName(names.apply(SillyTavernEntryConverter.name(entryObj, primaryKeys, loc.getValue(M_L.LABEL_ENTRY))));
            lorebookEntry.setComment(SillyTavernEntryConverter.unsupportedSettings(entryObj));
            lorebookEntry.setPayload(names.apply(StringUtils.defaultString(SillyTavernEntryConverter.string(entryObj, "content"))));
            lorebookEntry.setOrder(SillyTavernEntryConverter.order(entryObj));
            lorebookEntry.setEnabled(SillyTavernEntryConverter.enabled(entryObj));
            lorebookEntry.setInsertionMode(SillyTavernEntryConverter.insertionMode(entryObj));

            // trigger keys are matched against the prompt text, like SillyTavern scans the chat
            SillyTavernEntryConverter.Filter filter = SillyTavernEntryConverter.filter(entryObj, primaryKeys, secondaryKeys);
            if (filter != null) {
                lorebookEntry.setFiltering(filter.filtering());
                lorebookEntry.setFilteringMode(filter.mode());
            }

            lorebookEntry = lorebookEntryService.save(lorebookEntry);

            // character filter restricts the entry to certain characters/tags - the closest concept are book tags
            if (entryObj.has("characterFilter") && entryObj.get("characterFilter").isJsonObject()) {
                JsonObject filterObj = entryObj.getAsJsonObject("characterFilter");
                boolean isExclude = getBoolean(filterObj, "isExclude", false);

                List<String> filterTags = new ArrayList<>();
                filterTags.addAll(extractStrings(filterObj, "names").stream().map(names::apply).toList());
                filterTags.addAll(extractStrings(filterObj, "tags"));

                for (String tagStr : filterTags) {
                    Tag tag = getOrCreateTag(tagStr);
                    if (tag != null) {
                        tagRelationService.createRelation(tag, lorebookEntry, isExclude);
                    }
                }
            }
        }

        if (names.announce()) {
            int order = 0;
            for (NameRenames.Rename rename : names.renames()) {
                // the model may know the old name (from the story so far, or from the work the lore was written for)
                LorebookEntry notice = new LorebookEntry();
                notice.setLorebook(lorebook);
                notice.setName(rename.from() + " → " + rename.to());
                notice.setPayload(String.format(loc.getValue(M_L.MSG_RENAMED_NOTICE), rename.from(), rename.to()));
                notice.setOrder(order++);
                notice.setEnabled(true);
                notice.setInsertionMode(InsertionMode.IN_LORE_BLOCK);
                // brought in whenever either name comes up
                notice.setFiltering(rename.from() + ", " + rename.to());
                notice.setFilteringMode(FilteringMode.KEYWORDS_OR);
                lorebookEntryService.save(notice);
            }
        }

        return lorebook;
    }

    @Override
    @CommonTxReadOnly
    public String exportLorebook(Lorebook lorebook) throws Exception {
        Lorebook book = find(lorebook);
        if (book == null) {
            throw new IllegalArgumentException("Lorebook not found");
        }

        JsonObject root = new JsonObject();
        root.addProperty("format", EXPORT_FORMAT);
        root.addProperty("version", EXPORT_VERSION);
        root.addProperty("root", book.getUuid());
        JsonArray lorebooks = marshalLorebooks(book);
        root.add("lorebooks", lorebooks);
        // the images of the entries travel in the file
        JsonObject images = new JsonObject();
        for (JsonElement element : lorebooks) {
            for (JsonElement entry : entriesOf(element.getAsJsonObject())) {
                for (String uuid : LoreSectionsJson.texts(entry.getAsJsonObject()).stream().flatMap(text -> LoreImages.uuids(text).stream()).toList()) {
                    if (images.has(uuid)) {
                        continue;
                    }
                    Resource image = resourceService.findImage(uuid);
                    if (image == null) {
                        continue;
                    }
                    JsonObject imageObj = new JsonObject();
                    imageObj.addProperty("name", image.getOriginalName());
                    imageObj.addProperty("mimeType", image.getMimeType());
                    imageObj.addProperty("data", Base64.getEncoder().encodeToString(resourceService.getResourceData(image)));
                    if (!image.getAttributes().isEmpty()) {
                        imageObj.add("attributes", image.getAttributes());
                    }
                    images.add(uuid, imageObj);
                }
            }
        }
        if (!images.isEmpty()) {
            root.add(IMAGES_KEY, images);
        }
        return gson.toJson(root);
    }

    @Override
    @CommonTxReadOnly
    public String exportToSillytavern(Lorebook lorebook) throws Exception {
        Lorebook book = find(lorebook);
        if (book == null) {
            throw new IllegalArgumentException("Lorebook not found");
        }

        JsonObject entries = new JsonObject();
        Set<Long> visited = new HashSet<>();
        Deque<Lorebook> queue = new ArrayDeque<>();
        queue.add(book);
        int uid = 0;
        while (!queue.isEmpty()) {
            Lorebook current = queue.remove();
            if (!visited.add(current.getId())) {
                continue;
            }
            queue.addAll(getSubbooks(current));
            for (LorebookEntry entry : lorebookEntryService.getEntriesForLorebook(current)) {
                entries.add(String.valueOf(uid), marshalSillytavernEntry(entry, uid));
                uid++;
            }
        }

        JsonObject root = new JsonObject();
        root.addProperty("name", book.getName());
        root.add("entries", entries);
        return gson.toJson(root);
    }

    @Override
    @CommonTxReadOnly
    public String exportToMarkdown(Lorebook lorebook, ContentRating limit, boolean subbooks) throws Exception {
        Lorebook root = own(lorebook);
        List<Lorebook> books = contentGate.visible(root, limit);
        if (books.isEmpty()) {
            throw new IllegalArgumentException("The lorebook is rated above the limit");
        }
        if (!subbooks) {
            books = List.of(root);
        }
        Set<Long> exported = books.stream().map(Lorebook::getId).collect(Collectors.toSet());

        LorebookMarkdownWriter writer = new LorebookMarkdownWriter(loc, limit);
        for (Lorebook book : books) {
            writer.book(book, tagValues(book, false), getSubbooks(book).stream().filter(sub -> exported.contains(sub.getId())).toList());
            for (LorebookEntry entry : lorebookEntryService.getEntriesForLorebook(book)) {
                writer.entry(entry, tagValues(entry, false), tagValues(entry, true));
            }
        }
        return writer.toString();
    }

    private List<String> tagValues(ExtendableEntity object, boolean negative) throws Exception {
        return tagRelationService.getTagsForObject(object, negative).stream().map(Tag::getValue).toList();
    }

    private JsonObject marshalSillytavernEntry(LorebookEntry entry, int uid) throws Exception {
        SillyTavernEntryConverter.ExportedKeys keys = SillyTavernEntryConverter.exportKeys(entry.getFiltering(), entry.getFilteringMode());
        boolean beforePrompt = entry.getInsertionMode() == InsertionMode.BEFORE_USER_PROMPT;

        JsonObject obj = new JsonObject();
        obj.addProperty("uid", uid);
        obj.add("key", toJsonArray(keys.primary()));
        obj.add("keysecondary", toJsonArray(keys.secondary()));
        obj.addProperty("comment", entry.getName());
        // SillyTavern can't show the images of the entry
        obj.addProperty("content", StringUtils.defaultString(LoreImages.strip(entry.getText(null))));
        obj.addProperty("constant", keys.constant());
        obj.addProperty("selective", !keys.secondary().isEmpty());
        obj.addProperty("selectiveLogic", SillyTavernEntryConverter.AND_ALL);
        obj.addProperty("addMemo", true);
        obj.addProperty("order", entry.getOrder());
        // 0: before the character definitions, 4: at a depth of the chat (the user prompt is the last message)
        obj.addProperty("position", beforePrompt ? 4 : 0);
        obj.addProperty("depth", 1);
        obj.addProperty("role", 0);
        obj.addProperty("disable", !entry.isEnabled());
        obj.addProperty("excludeRecursion", false);
        obj.addProperty("probability", 100);
        obj.addProperty("useProbability", true);
        obj.addProperty("group", "");
        obj.addProperty("displayIndex", uid);

        List<Tag> tags = tagRelationService.getTagsForObject(entry);
        List<Tag> negative = tagRelationService.getTagsForObject(entry, true);
        if (!tags.isEmpty() || !negative.isEmpty()) {
            // one list and one direction: the tags win, the negative tags are used only when there are no tags
            JsonObject characterFilter = new JsonObject();
            characterFilter.addProperty("isExclude", tags.isEmpty());
            characterFilter.add("names", toJsonArray(tags.isEmpty() ? negative : tags));
            characterFilter.add("tags", new JsonArray());
            obj.add("characterFilter", characterFilter);
        }
        return obj;
    }

    @Override
    @CommonTx
    public Lorebook importLorebook(String json, String name) throws Exception {
        if (StringUtils.isBlank(json)) {
            throw new IllegalArgumentException("JSON content cannot be empty");
        }

        JsonObject rootObj = gson.fromJson(json, JsonObject.class);
        if (rootObj == null || !EXPORT_FORMAT.equals(getString(rootObj, "format"))) {
            throw new IllegalArgumentException("Not a " + EXPORT_FORMAT + " file");
        }

        if (!rootObj.has("lorebooks")) {
            // version 1, single lorebook without subbooks
            Lorebook lorebook = new Lorebook();
            lorebook.setName(StringUtils.defaultIfBlank(getString(rootObj, "name"), StringUtils.defaultIfBlank(name, loc.getValue(M_L.LABEL_IMPORTED_LOREBOOK))));
            lorebook.setEnabled(getBoolean(rootObj, "enabled", true));
            lorebook = save(lorebook);
            unmarshalContent(lorebook, rootObj, null);
            return lorebook;
        }

        // explicit file import always creates new lorebooks
        JsonArray lorebooks = rootObj.getAsJsonArray("lorebooks");
        // the images of the file become images of the user (one that is not in the file: a copy of the user's own, if they have it)
        JsonObject images = rootObj.has(IMAGES_KEY) && rootObj.get(IMAGES_KEY).isJsonObject() ? rootObj.getAsJsonObject(IMAGES_KEY) : new JsonObject();
        UnaryOperator<String> adopt = memoized(uuid -> {
            JsonElement embedded = images.get(uuid);
            if (embedded != null && embedded.isJsonObject()) {
                try {
                    byte[] data = Base64.getDecoder().decode(StringUtils.defaultString(getString(embedded.getAsJsonObject(), "data")));
                    JsonObject embeddedObj = embedded.getAsJsonObject();
                    Resource stored = resourceService.uploadImage(StringUtils.defaultIfBlank(getString(embeddedObj, "name"), uuid), data);
                    JsonElement attributes = embeddedObj.get("attributes");
                    return resourceService.withAttributes(stored, attributes != null && attributes.isJsonObject() ? attributes.getAsJsonObject() : null).getUuid();
                } catch (Exception e) {
                    log.warn("The image {} of the lorebook file can't be stored", uuid, e);
                    return null;
                }
            }
            return copyOwnImage(uuid);
        });
        for (JsonElement element : lorebooks) {
            if (element.isJsonObject()) {
                remapImages(entriesOf(element.getAsJsonObject()), adopt);
            }
        }
        Map<String, LorebookDecision> decisions = new HashMap<>();
        for (JsonElement element : lorebooks) {
            String uuid = element.isJsonObject() ? getString(element.getAsJsonObject(), "uuid") : null;
            if (uuid != null) {
                decisions.put(uuid, LorebookDecision.CREATE);
            }
        }
        Map<String, Lorebook> imported = importLorebooks(lorebooks, decisions);
        Lorebook root = imported.get(getString(rootObj, "root"));
        if (root == null) {
            throw new IllegalArgumentException("Root lorebook missing in " + EXPORT_FORMAT + " file");
        }
        return root;
    }

    @Override
    @CommonTxReadOnly
    public JsonArray marshalLorebooks(Lorebook root) throws Exception {
        return marshalLorebooks(root, false);
    }

    @Override
    @CommonTxReadOnly
    public JsonArray marshalLorebooks(Lorebook root, boolean entryUuids) throws Exception {
        return marshalLorebooks(root, entryUuids, book -> true);
    }

    /**
     * As {@link #marshalLorebooks(Lorebook, boolean)}, but a sub lorebook that {@code include} does not accept is left out with
     * everything below it (and the reference to it).
     */
    private JsonArray marshalLorebooks(Lorebook root, boolean entryUuids, java.util.function.Predicate<Lorebook> include) throws Exception {
        JsonArray array = new JsonArray();
        Set<Long> visited = new HashSet<>();
        Deque<Lorebook> queue = new ArrayDeque<>();
        Lorebook rootBook = find(root);
        if (rootBook != null) {
            queue.add(rootBook);
        }
        while (!queue.isEmpty()) {
            Lorebook book = queue.remove();
            if (!visited.add(book.getId())) {
                continue;
            }
            List<Lorebook> subbooks = getSubbooks(book).stream().filter(include).toList();
            JsonObject bookObj = new JsonObject();
            bookObj.addProperty("uuid", book.getUuid());
            bookObj.addProperty("name", book.getName());
            bookObj.addProperty("enabled", book.isEnabled());
            bookObj.addProperty("scanDepth", book.getScanDepth());
            if (book.getOwnScanDepth() != null) {
                bookObj.addProperty("ownScanDepth", book.getOwnScanDepth());
            }
            if (StringUtils.isNotBlank(book.getDescription())) {
                bookObj.addProperty("description", book.getDescription());
            }
            if (book.getRating() != null) {
                bookObj.addProperty("rating", book.getRating().name());
            }
            addAttributes(bookObj, book);
            bookObj.add("tags", toJsonArray(tagRelationService.getTagsForObject(book)));
            JsonArray subbookRefs = new JsonArray();
            for (Lorebook subbook : subbooks) {
                subbookRefs.add(subbook.getUuid());
                queue.add(subbook);
            }
            bookObj.add("subbooks", subbookRefs);
            JsonArray entries = new JsonArray();
            for (LorebookEntry entry : lorebookEntryService.getEntriesForLorebook(book)) {
                entries.add(marshalEntry(entry, entryUuids));
            }
            bookObj.add("entries", entries);
            array.add(bookObj);
        }
        return array;
    }

    @Override
    @CommonTxReadOnly
    public List<LorebookImportCandidate> analyzeImport(JsonArray lorebooks, String rootUuid) throws Exception {
        List<LorebookImportCandidate> candidates = new ArrayList<>();
        if (lorebooks == null) {
            return candidates;
        }
        // the working copies of agents are not the user's, never matched by name
        List<Lorebook> userLorebooks = findAllRegularForUser();
        for (JsonElement element : lorebooks) {
            if (!element.isJsonObject()) {
                continue;
            }
            JsonObject bookObj = element.getAsJsonObject();
            LorebookImportCandidate candidate = new LorebookImportCandidate();
            candidate.setUuid(getString(bookObj, "uuid"));
            candidate.setName(getString(bookObj, "name"));
            candidate.setRoot(candidate.getUuid() != null && candidate.getUuid().equals(rootUuid));
            candidate.setEntryCount(bookObj.has("entries") && bookObj.get("entries").isJsonArray() ? bookObj.getAsJsonArray("entries").size() : 0);

            Lorebook byUuid = findForUser(candidate.getUuid());
            Lorebook byName = userLorebooks.stream()
                    .filter(l -> StringUtils.equalsIgnoreCase(StringUtils.trim(l.getName()), StringUtils.trim(candidate.getName())))
                    .findFirst().orElse(null);
            if (byUuid != null) {
                candidate.setMatch(LorebookMatch.EXISTING);
                candidate.setMatchedLorebook(byUuid);
                candidate.setDecision(LorebookDecision.LINK);
            } else if (byName != null) {
                candidate.setMatch(LorebookMatch.SAME_NAME);
                candidate.setMatchedLorebook(byName);
                candidate.setDecision(LorebookDecision.LINK);
            } else {
                candidate.setMatch(LorebookMatch.NOT_FOUND);
                candidate.setDecision(LorebookDecision.CREATE);
            }
            candidates.add(candidate);
        }
        return candidates;
    }

    @Override
    @CommonTx
    public Map<String, Lorebook> importLorebooks(JsonArray lorebooks, Map<String, LorebookDecision> decisions) throws Exception {
        return importLorebooks(lorebooks, decisions, false, null);
    }

    @Override
    @CommonTx
    public Map<String, Lorebook> copyLorebooks(JsonArray lorebooks) throws Exception {
        return copyLorebooks(lorebooks, null);
    }

    @Override
    @CommonTx
    public Map<String, Lorebook> copyLorebooks(JsonArray lorebooks, Collection<UuidPair> pairs) throws Exception {
        Map<String, LorebookDecision> decisions = new HashMap<>();
        if (lorebooks != null) {
            for (JsonElement element : lorebooks) {
                String uuid = element.isJsonObject() ? getString(element.getAsJsonObject(), "uuid") : null;
                if (uuid != null) {
                    decisions.put(uuid, LorebookDecision.CREATE);
                }
            }
        }
        return importLorebooks(lorebooks, decisions, true, pairs);
    }

    @Override
    @CommonTx
    public void deleteAgenticCopy(Lorebook root) throws Exception {
        Lorebook rootBook = root == null ? null : find(root);
        if (rootBook == null) {
            return;
        }
        // the tree first, nothing is deleted before every book of it is known to be a copy
        Map<Long, Lorebook> tree = new LinkedHashMap<>();
        Deque<Lorebook> queue = new ArrayDeque<>();
        queue.add(rootBook);
        while (!queue.isEmpty()) {
            Lorebook book = queue.remove();
            if (tree.containsKey(book.getId())) {
                continue;
            }
            if (!book.isAgentic()) {
                throw new IllegalArgumentException("The lorebook " + book.getUuid() + " is not a working copy of an agent");
            }
            tree.put(book.getId(), book);
            if (book.getSubbooks() != null) {
                for (Lorebook subbook : book.getSubbooks()) {
                    Lorebook found = find(subbook);
                    if (found != null) {
                        queue.add(found);
                    }
                }
            }
        }
        for (Lorebook book : tree.values()) {
            book.setSubbooks(new ArrayList<>());
            save(book);
        }
        for (Lorebook book : tree.values()) {
            for (LorebookEntry entry : lorebookEntryService.getEntriesForLorebook(book)) {
                tagRelationService.deleteForObject(entry, true);
                lorebookEntryService.delete(entry, true);
            }
            tagRelationService.deleteForObject(book, true);
            delete(book, true);
        }
    }

    private Map<String, Lorebook> importLorebooks(JsonArray lorebooks, Map<String, LorebookDecision> decisions, boolean agentic,
                                                  Collection<UuidPair> pairs) throws Exception {
        Map<String, Lorebook> resolved = new HashMap<>();
        if (lorebooks == null) {
            return resolved;
        }
        Map<String, LorebookImportCandidate> candidates = new HashMap<>();
        for (LorebookImportCandidate candidate : analyzeImport(lorebooks, null)) {
            candidates.put(candidate.getUuid(), candidate);
        }

        Map<String, JsonObject> processed = new LinkedHashMap<>();
        for (JsonElement element : lorebooks) {
            if (!element.isJsonObject()) {
                continue;
            }
            JsonObject bookObj = element.getAsJsonObject();
            String uuid = getString(bookObj, "uuid");
            LorebookImportCandidate candidate = candidates.get(uuid);
            if (uuid == null || candidate == null || resolved.containsKey(uuid)) {
                continue;
            }
            LorebookDecision decision = decisions != null ? decisions.get(uuid) : null;
            if (candidate.getMatch() == LorebookMatch.EXISTING && decision != LorebookDecision.CREATE) {
                decision = LorebookDecision.LINK;
            }
            if (decision == null || decision == LorebookDecision.SKIP) {
                continue;
            }
            if (decision == LorebookDecision.LINK && candidate.getMatchedLorebook() != null) {
                resolved.put(uuid, candidate.getMatchedLorebook());
                processed.put(uuid, bookObj);
                continue;
            }

            Lorebook lorebook = new Lorebook();
            lorebook.setName(StringUtils.defaultIfBlank(getString(bookObj, "name"), loc.getValue(M_L.LABEL_IMPORTED_LOREBOOK)));
            lorebook.setEnabled(getBoolean(bookObj, "enabled", true));
            if (bookObj.has("ownScanDepth") && bookObj.get("ownScanDepth").isJsonPrimitive()) {
                lorebook.setOwnScanDepth(bookObj.get("ownScanDepth").getAsInt());
            }
            if (bookObj.has("scanDepth") && bookObj.get("scanDepth").isJsonPrimitive()) {
                lorebook.setScanDepth(bookObj.get("scanDepth").getAsInt());
            }
            lorebook.setDescription(getString(bookObj, "description"));
            lorebook.setRating(ContentRating.parse(getString(bookObj, "rating")));
            lorebook.setAgentic(agentic);
            lorebook.setAttributes(attributesOf(bookObj));
            // keep original uuid when free, so later restores link to this copy; a working copy is always new
            if (!agentic && find(uuid) == null) {
                lorebook.setUuid(uuid);
            }
            lorebook = save(lorebook);
            if (pairs != null) {
                pairs.add(new UuidPair(AgentRunPairKind.LOREBOOK, lorebook.getUuid(), uuid));
            }
            unmarshalContent(lorebook, bookObj, pairs);
            resolved.put(uuid, lorebook);
            processed.put(uuid, bookObj);
        }

        // rebuild the backup's subbook structure between the resolved lorebooks; linked lorebooks get the missing
        // subbooks added and keep the ones they already have
        for (Map.Entry<String, JsonObject> entry : processed.entrySet()) {
            Lorebook lorebook = find(resolved.get(entry.getKey()));
            List<Lorebook> subbooks = lorebook.getSubbooks() == null ? new ArrayList<>() : new ArrayList<>(lorebook.getSubbooks());
            boolean changed = false;
            for (String subbookUuid : extractStrings(entry.getValue(), "subbooks")) {
                Lorebook subbook = resolved.get(subbookUuid);
                if (subbook != null && !subbook.getId().equals(lorebook.getId())
                        && subbooks.stream().noneMatch(l -> l.getId().equals(subbook.getId()))) {
                    subbooks.add(subbook);
                    changed = true;
                }
            }
            if (changed) {
                lorebook.setSubbooks(subbooks);
                resolved.put(entry.getKey(), save(lorebook));
            }
        }
        return resolved;
    }

    /** The images of the entries of a lorebook export file, by the uuid they have in the entries. */
    static final String IMAGES_KEY = "images";

    private static JsonArray entriesOf(JsonObject bookObj) {
        return bookObj.has("entries") && bookObj.get("entries").isJsonArray() ? bookObj.getAsJsonArray("entries") : new JsonArray();
    }

    /**
     * Writes other resources into the images of the entries (in their {@code payload}).
     *
     * @param adopt the uuid of the resource that is to replace one, null keeps the image as it is
     */
    private void remapImages(JsonArray entries, UnaryOperator<String> adopt) {
        for (JsonElement element : entries) {
            if (!element.isJsonObject()) {
                continue;
            }
            JsonObject entry = element.getAsJsonObject();
            LoreSectionsJson.rewrite(entry, text -> LoreImages.uuids(text).isEmpty() ? text : LoreImages.replace(text, adopt));
        }
    }

    /** Each uuid is adopted once, an image shown twice gets one copy. */
    private static UnaryOperator<String> memoized(UnaryOperator<String> adopt) {
        Map<String, java.util.Optional<String>> done = new HashMap<>();
        return uuid -> done.computeIfAbsent(uuid, key -> java.util.Optional.ofNullable(adopt.apply(key))).orElse(null);
    }

    /** A copy of an image of the user (the same file), null when the user has no such image. */
    private String copyOwnImage(String uuid) {
        try {
            Resource own = resourceService.findImage(uuid);
            return own == null ? null : resourceService.copy(own).getUuid();
        } catch (Exception e) {
            log.warn("The image {} of a lorebook entry can't be copied", uuid, e);
            return null;
        }
    }

    private JsonObject marshalEntry(LorebookEntry entry, boolean uuid) throws Exception {
        JsonObject entryObj = new JsonObject();
        if (uuid) {
            entryObj.addProperty("uuid", entry.getUuid());
        }
        entryObj.addProperty("name", entry.getName());
        LoreSectionsJson.write(entryObj, entry);
        entryObj.addProperty("comment", entry.getComment());
        entryObj.addProperty("enabled", entry.isEnabled());
        entryObj.addProperty("order", entry.getOrder());
        entryObj.addProperty("filtering", entry.getFiltering());
        entryObj.addProperty("filteringMode", entry.getFilteringMode() != null ? entry.getFilteringMode().name() : null);
        entryObj.addProperty("insertionMode", entry.getInsertionMode() != null ? entry.getInsertionMode().name() : null);
        entryObj.addProperty("preventRecursion", entry.isPreventRecursion());
        entryObj.addProperty("recursionOnly", entry.isRecursionOnly());
        entryObj.addProperty("activationSummaries", entry.isActivationSummaries());
        entryObj.addProperty("activationContext", entry.getActivationContext().name());
        entryObj.addProperty("activationParts", entry.getActivationParts());
        entryObj.addProperty("fromMessage", entry.getFromMessage());
        entryObj.addProperty("toMessage", entry.getToMessage());
        entryObj.addProperty("activationCondition", entry.getActivationCondition());
        if (entry.getShortVersion() != null) {
            entryObj.addProperty("shortVersion", entry.getShortVersion());
            entryObj.addProperty("shortVersionEnabled", entry.isShortVersionEnabled());
            entryObj.addProperty("shortVersionOnMatch", entry.isShortVersionOnMatch());
            entryObj.addProperty("shortVersionBasis", entry.getShortVersionBasis());
        }
        addAttributes(entryObj, entry);
        entryObj.add("tags", toJsonArray(tagRelationService.getTagsForObject(entry)));
        entryObj.add("negativeTags", toJsonArray(tagRelationService.getTagsForObject(entry, true)));
        return entryObj;
    }

    /**
     * The data extensions keep in the attributes of the object, when there is any.
     */
    private static void addAttributes(JsonObject target, ExtendableEntity source) {
        if (source.getAttributes() != null && source.getAttributes().size() > 0) {
            target.add("attributes", source.getAttributes().deepCopy());
        }
    }

    /**
     * The attributes of a marshalled object, empty when it has none.
     */
    private static JsonObject attributesOf(JsonObject marshalled) {
        JsonElement attributes = marshalled.get("attributes");
        return attributes != null && attributes.isJsonObject() ? attributes.getAsJsonObject().deepCopy() : new JsonObject();
    }

    /**
     * Imports tags and entries of marshalled lorebook into already saved lorebook.
     */
    private void unmarshalContent(Lorebook lorebook, JsonObject bookObj, Collection<UuidPair> pairs) throws Exception {
        for (String tagStr : extractStrings(bookObj, "tags")) {
            Tag tag = getOrCreateTag(tagStr);
            if (tag != null) {
                tagRelationService.createRelation(tag, lorebook, false);
            }
        }

        if (!bookObj.has("entries") || !bookObj.get("entries").isJsonArray()) {
            return;
        }
        for (JsonElement item : bookObj.getAsJsonArray("entries")) {
            if (item == null || !item.isJsonObject()) {
                continue;
            }
            JsonObject entryObj = item.getAsJsonObject();

            LorebookEntry entry = new LorebookEntry();
            entry.setLorebook(lorebook);
            entry.setName(StringUtils.defaultIfBlank(getString(entryObj, "name"), loc.getValue(M_L.LABEL_ENTRY)));
            LoreSectionsJson.read(entryObj, entry);
            entry.setComment(getString(entryObj, "comment"));
            entry.setEnabled(getBoolean(entryObj, "enabled", true));
            entry.setFiltering(getString(entryObj, "filtering"));
            entry.setPreventRecursion(getBoolean(entryObj, "preventRecursion", false));
            entry.setRecursionOnly(getBoolean(entryObj, "recursionOnly", false));
            entry.setActivationSummaries(getBoolean(entryObj, "activationSummaries", false));
            entry.setAttributes(attributesOf(entryObj));

            if (entryObj.has("order") && !entryObj.get("order").isJsonNull()) {
                entry.setOrder(entryObj.get("order").getAsInt());
            }
            FilteringMode filteringMode = getEnum(entryObj, "filteringMode", FilteringMode.class);
            if (filteringMode != null) {
                entry.setFilteringMode(filteringMode);
            }
            InsertionMode insertionMode = getEnum(entryObj, "insertionMode", InsertionMode.class);
            if (insertionMode != null) {
                entry.setInsertionMode(insertionMode);
            }
            ActivationContext activationContext = getEnum(entryObj, "activationContext", ActivationContext.class);
            if (activationContext != null) {
                entry.setActivationContext(activationContext);
            }
            if (entryObj.has("activationParts") && !entryObj.get("activationParts").isJsonNull()) {
                entry.setActivationParts(entryObj.get("activationParts").getAsInt());
            }
            if (entryObj.has("fromMessage") && !entryObj.get("fromMessage").isJsonNull()) {
                entry.setFromMessage(entryObj.get("fromMessage").getAsInt());
            }
            if (entryObj.has("toMessage") && !entryObj.get("toMessage").isJsonNull()) {
                entry.setToMessage(entryObj.get("toMessage").getAsInt());
            }
            if (entryObj.has("activationCondition") && !entryObj.get("activationCondition").isJsonNull()) {
                entry.setActivationCondition(entryObj.get("activationCondition").getAsString());
            }
            entry.setShortVersion(getString(entryObj, "shortVersion"));
            entry.setShortVersionEnabled(getBoolean(entryObj, "shortVersionEnabled", false));
            entry.setShortVersionOnMatch(getBoolean(entryObj, "shortVersionOnMatch", false));
            entry.setShortVersionBasis(getString(entryObj, "shortVersionBasis"));

            entry = lorebookEntryService.save(entry);
            if (pairs != null && getString(entryObj, "uuid") != null) {
                pairs.add(new UuidPair(AgentRunPairKind.ENTRY, entry.getUuid(), getString(entryObj, "uuid")));
            }

            for (String tagStr : extractStrings(entryObj, "tags")) {
                Tag tag = getOrCreateTag(tagStr);
                if (tag != null) {
                    tagRelationService.createRelation(tag, entry, false);
                }
            }
            for (String tagStr : extractStrings(entryObj, "negativeTags")) {
                Tag tag = getOrCreateTag(tagStr);
                if (tag != null) {
                    tagRelationService.createRelation(tag, entry, true);
                }
            }
        }
    }

    private JsonArray toJsonArray(Collection<String> values) {
        JsonArray array = new JsonArray();
        values.forEach(array::add);
        return array;
    }

    private JsonArray toJsonArray(List<Tag> tags) {
        JsonArray array = new JsonArray();
        for (Tag tag : tags) {
            array.add(tag.getValue());
        }
        return array;
    }

    private String getString(JsonObject parent, String fieldName) {
        if (parent == null || !parent.has(fieldName) || parent.get(fieldName).isJsonNull()) {
            return null;
        }
        return parent.get(fieldName).getAsString();
    }

    /**
     * Enum value of a field, {@code null} when missing or unknown (e.g. a mode added in a newer version), so the
     * entry keeps its default instead of failing the whole import.
     */
    private <E extends Enum<E>> E getEnum(JsonObject parent, String fieldName, Class<E> type) {
        String value = getString(parent, fieldName);
        if (StringUtils.isBlank(value)) {
            return null;
        }
        try {
            return Enum.valueOf(type, value.trim());
        } catch (IllegalArgumentException e) {
            log.warn("Unknown {} '{}' in imported lorebook entry, using default", fieldName, value);
            return null;
        }
    }

    private boolean getBoolean(JsonObject parent, String fieldName, boolean defaultValue) {
        if (parent == null || !parent.has(fieldName) || parent.get(fieldName).isJsonNull()) {
            return defaultValue;
        }
        return parent.get(fieldName).getAsBoolean();
    }

    private List<String> extractStrings(JsonObject parent, String fieldName) {
        List<String> list = new ArrayList<>();
        if (parent == null || !parent.has(fieldName) || parent.get(fieldName).isJsonNull()) {
            return list;
        }
        JsonElement elem = parent.get(fieldName);
        if (elem.isJsonArray()) {
            for (JsonElement item : elem.getAsJsonArray()) {
                if (item != null && !item.isJsonNull() && item.isJsonPrimitive()) {
                    String str = item.getAsString();
                    if (StringUtils.isNotBlank(str)) {
                        list.add(str.trim());
                    }
                }
            }
        } else if (elem.isJsonPrimitive()) {
            String str = elem.getAsString();
            if (StringUtils.isNotBlank(str)) {
                for (String part : str.split(",")) {
                    if (StringUtils.isNotBlank(part)) {
                        list.add(part.trim());
                    }
                }
            }
        }
        return list;
    }

    private Tag getOrCreateTag(String value) throws Exception {
        return tagService.getOrCreateForUser(value);
    }
}