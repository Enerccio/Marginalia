package com.github.enerccio.marginalia.domain.service.impl;

import com.github.enerccio.llm.commons.domain.model.impl.Resource;
import com.github.enerccio.llm.commons.domain.service.CleanupService;
import com.github.enerccio.llm.commons.domain.service.ResourceService;
import com.github.enerccio.llm.commons.domain.service.impl.ExtendableServiceImpl;
import com.github.enerccio.llm.commons.domain.traits.CommonTx;
import com.github.enerccio.llm.commons.domain.traits.CommonTxReadOnly;
import com.github.enerccio.marginalia.domain.model.impl.Folder;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.model.impl.Page;
import com.github.enerccio.marginalia.domain.repository.PageRepository;
import com.github.enerccio.marginalia.domain.service.FolderService;
import com.github.enerccio.marginalia.domain.service.LoreImages;
import com.github.enerccio.marginalia.domain.service.ManuscriptService;
import com.github.enerccio.marginalia.domain.service.PageService;
import com.github.enerccio.marginalia.domain.service.pages.PageLinks;
import com.github.enerccio.marginalia.domain.service.pages.PageTexts;
import com.github.enerccio.marginalia.domain.service.search.FulltextQuery;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

public class PageServiceImpl extends ExtendableServiceImpl<Page, PageRepository>
        implements PageService, CleanupService.CleanupContributor, InitializingBean {

    private static final Comparator<Page> BY_TITLE = Comparator.comparing((Page p) -> p.getTitle().toLowerCase(Locale.ROOT))
            .thenComparing(Page::getUuid);

    @Autowired
    @Lazy
    private ManuscriptService manuscriptService;

    // the proxy of this service: a call through it has the transaction of the method
    @Autowired
    @Lazy
    private PageService self;

    /** Who wants to know that the pages of a namespace changed; the global notes under the empty key. */
    @Autowired(required = false)
    private CleanupService cleanupService;

    @Autowired
    @Lazy
    private FolderService folderService;

    @Autowired
    private ResourceService resourceService;

    private final Map<String, Set<Runnable>> listeners = new ConcurrentHashMap<>();

    private static String key(String namespace) {
        return namespace == null ? "" : namespace;
    }

    // --- writing ---

    @Override
    @CommonTx
    public Page save(Page page) throws Exception {
        page.setTitle(PageTexts.cleanTitle(page.getTitle()));
        page.setContent(PageTexts.cleanContent(page.getContent()));
        page.setTags(PageTexts.cleanTags(page.getTags()));
        if (page.getObjectUuid() != null && page.getObjectUuid().isBlank()) {
            page.setObjectUuid(null);
        }
        if (titleTaken(page.getObjectUuid(), page.getTitle(), page.getId())) {
            throw new IllegalStateException("Another page already has the title " + page.getTitle());
        }
        Page saved = super.save(page);
        linkImages(page.getImages(), saved.getId());
        changed(saved.getObjectUuid());
        return saved;
    }

    /** Links the images a page lists to it, so the cleanup knows whose they are (and purges them with the page). */
    private void linkImages(List<String> images, Long pageId) throws Exception {
        for (String uuid : images) {
            Resource image = resourceService.findImage(uuid);
            if (image != null && (!Page.class.getName().equals(image.getClazz()) || !Objects.equals(pageId, image.getObjectId()))) {
                resourceService.link(image, Page.class, pageId);
            }
        }
    }

    @Override
    @CommonTx
    public Resource uploadImage(Page page, String fileName, byte[] content) throws Exception {
        if (page != null && page.getId() != null) {
            return resourceService.uploadImage(fileName, content, Page.class, page.getId());
        }
        return resourceService.uploadImage(fileName, content);
    }

    @Override
    @CommonTx
    public void dropImages(Page page, Collection<String> uuids) throws Exception {
        Set<String> kept = new java.util.HashSet<>();
        if (page != null) {
            page.getImages().forEach(uuid -> kept.add(uuid.toLowerCase(Locale.ROOT)));
            kept.addAll(LoreImages.uuids(page.getContent()));
        }
        List<String> dropped = new ArrayList<>();
        for (String uuid : uuids) {
            if (uuid != null && !kept.contains(uuid.toLowerCase(Locale.ROOT)) && resourceService.findImage(uuid) != null) {
                dropped.add(uuid);
            }
        }
        if (!dropped.isEmpty()) {
            resourceService.softDelete(dropped);
        }
    }

    private boolean titleTaken(String namespace, String title, Long exceptId) throws Exception {
        String wanted = title.strip();
        for (Object[] row : getRepository().findTitles(namespace, currentUser)) {
            if (!Objects.equals(row[0], exceptId) && wanted.equalsIgnoreCase(((String) row[1]).strip())) {
                return true;
            }
        }
        return false;
    }

    @Override
    @CommonTx
    public Page root(String namespace, String titleIfNew) throws Exception {
        Page root = getRepository().findRoot(namespace, currentUser);
        if (root != null) {
            return root;
        }
        String base = PageTexts.cleanTitle(titleIfNew);
        Page existing = byTitle(namespace, base);
        if (existing != null) {
            // a page with the title becomes the root: the namespace may come from before roots existed (a conversion)
            existing.setRoot(true);
            return self.save(existing);
        }
        Page page = new Page();
        page.setObjectUuid(namespace);
        page.setTitle(base);
        page.setContent("");
        page.setRoot(true);
        return self.save(page);
    }

    @Override
    @CommonTx
    public Page create(String namespace, String title, String content, List<String> tags, boolean aiVisible) throws Exception {
        Page page = new Page();
        page.setObjectUuid(namespace);
        page.setTitle(title);
        page.setContent(content);
        page.setTags(tags);
        page.setAiVisible(aiVisible);
        return self.save(page);
    }

    @Override
    @CommonTx
    public List<Page> rename(Page page, String newTitle) throws Exception {
        String title = PageTexts.cleanTitle(newTitle);
        String old = page.getTitle().strip();
        if (titleTaken(page.getObjectUuid(), title, page.getId())) {
            throw new IllegalStateException("Another page already has the title " + title);
        }
        page.setTitle(title);
        self.save(page);
        if (old.isEmpty() || old.equals(title)) {
            return List.of();
        }
        List<Page> changed = new ArrayList<>();
        for (Page other : linkCandidates(old)) {
            if (other.getId().equals(page.getId())) {
                continue;
            }
            String text = PageLinks.retarget(other.getContent(), other.getObjectUuid(), page.getObjectUuid(), old, title);
            if (text != null) {
                other.setContent(text);
                changed.add(self.save(other));
            }
        }
        return changed;
    }

    @Override
    @CommonTx
    public void deletePage(Page page) throws Exception {
        if (page.isRoot()) {
            throw new IllegalStateException("The first page of the notes can't be deleted");
        }
        delete(page, false);
        changed(page.getObjectUuid());
    }

    @Override
    @CommonTx
    public void deleteNamespace(String namespace) throws Exception {
        for (Page page : getRepository().findAllInNamespace(namespace, currentUser)) {
            delete(page, false);
        }
        changed(namespace);
    }

    @Override
    @CommonTx
    public void copyNamespace(String from, String to) throws Exception {
        importNamespace(to, exportNamespace(from), from);
    }

    @Override
    @CommonTxReadOnly
    public JsonArray exportNamespace(String namespace) throws Exception {
        JsonArray pages = new JsonArray();
        for (Page page : getRepository().findAllInNamespace(namespace, currentUser)) {
            JsonObject json = new JsonObject();
            json.addProperty("title", page.getTitle());
            json.addProperty("root", page.isRoot());
            json.addProperty("content", page.getContent());
            JsonArray tags = new JsonArray();
            page.getTags().forEach(tags::add);
            json.add("tags", tags);
            if (!page.getImages().isEmpty()) {
                JsonArray images = new JsonArray();
                page.getImages().forEach(images::add);
                json.add("images", images);
            }
            json.addProperty("aiVisible", page.isAiVisible());
            json.addProperty("changedByCommand", page.isChangedByCommand());
            if (page.getAttributes() != null && !page.getAttributes().isEmpty()) {
                json.add("attributes", page.getAttributes().deepCopy());
            }
            pages.add(json);
        }
        return pages;
    }

    @Override
    @CommonTx
    public void importNamespace(String namespace, JsonArray pages, String oldNamespace) throws Exception {
        for (Page page : getRepository().findAllInNamespace(namespace, currentUser)) {
            delete(page, false);
        }
        Set<String> titles = new java.util.HashSet<>();
        boolean rootSeen = false;
        for (JsonElement element : pages == null ? new JsonArray() : pages) {
            if (!element.isJsonObject()) {
                continue;
            }
            JsonObject json = element.getAsJsonObject();
            Page copy = new Page();
            copy.setObjectUuid(namespace);
            try {
                copy.setTitle(PageTexts.cleanTitle(string(json, "title")));
            } catch (IllegalArgumentException e) {
                continue;
            }
            if (!titles.add(copy.getTitle().toLowerCase(Locale.ROOT))) {
                continue;
            }
            boolean root = !rootSeen && json.has("root") && json.get("root").getAsBoolean();
            rootSeen |= root;
            copy.setRoot(root);
            String content = PageTexts.cleanContent(string(json, "content"));
            // the links that named the old namespace now name this one
            if (oldNamespace != null && namespace != null && !oldNamespace.equals(namespace)) {
                content = content.replace(oldNamespace + ":", namespace + ":");
            }
            copy.setContent(content);
            List<String> tags = new ArrayList<>();
            if (json.has("tags") && json.get("tags").isJsonArray()) {
                json.getAsJsonArray("tags").forEach(t -> tags.add(t.isJsonPrimitive() ? t.getAsString() : ""));
            }
            copy.setTags(PageTexts.cleanTags(tags));
            List<String> images = new ArrayList<>();
            if (json.has("images") && json.get("images").isJsonArray()) {
                json.getAsJsonArray("images").forEach(i -> {
                    if (i.isJsonPrimitive() && PageLinks.isUuid(i.getAsString())) {
                        images.add(i.getAsString().toLowerCase(Locale.ROOT));
                    }
                });
            }
            copy.setImages(images);
            copy.setAiVisible(!json.has("aiVisible") || json.get("aiVisible").getAsBoolean());
            copy.setChangedByCommand(json.has("changedByCommand") && json.get("changedByCommand").getAsBoolean());
            if (json.has("attributes") && json.get("attributes").isJsonObject()) {
                copy.setAttributes(json.getAsJsonObject("attributes").deepCopy());
            }
            Page stored = super.save(copy);
            linkImages(images, stored.getId());
        }
        changed(namespace);
    }

    private static String string(JsonObject json, String key) {
        return json.has(key) && json.get(key).isJsonPrimitive() ? json.get(key).getAsString() : "";
    }

    // --- the cleanup: the pages of a purged book go with it ---

    @Override
    public void afterPropertiesSet() {
        if (cleanupService != null) {
            cleanupService.registerContributor(this);
        }
    }

    @Override
    public void beforePurge(Set<CleanupService.EntityKey> purged) throws Exception {
        List<Long> ids = purged.stream().filter(key -> key.type() == Manuscript.class).map(CleanupService.EntityKey::id).toList();
        for (int from = 0; from < ids.size(); from += 500) {
            getRepository().purgeBookPages(ids.subList(from, Math.min(ids.size(), from + 500)));
        }
    }

    // --- reading ---

    @Override
    @CommonTxReadOnly
    public Page findRoot(String namespace) throws Exception {
        return getRepository().findRoot(namespace, currentUser);
    }

    @Override
    @CommonTxReadOnly
    public Page byTitle(String namespace, String title) throws Exception {
        if (title == null || title.isBlank()) {
            return null;
        }
        String wanted = title.strip();
        for (Object[] row : getRepository().findTitles(namespace, currentUser)) {
            if (wanted.equalsIgnoreCase(((String) row[1]).strip())) {
                return getRepository().find((Long) row[0]);
            }
        }
        return null;
    }

    @Override
    @CommonTxReadOnly
    public Page resolve(PageLinks.Target target) throws Exception {
        return target == null ? null : byTitle(target.namespace(), target.title());
    }

    @Override
    @CommonTxReadOnly
    public List<Page> list(String namespace, int offset, int limit) throws Exception {
        return getRepository().findInNamespace(namespace, offset, limit, currentUser);
    }

    @Override
    @CommonTxReadOnly
    public List<Page> all(String namespace) throws Exception {
        return getRepository().findAllInNamespace(namespace, currentUser);
    }

    @Override
    @CommonTxReadOnly
    public long count(String namespace) throws Exception {
        return getRepository().countInNamespace(namespace, currentUser);
    }

    @Override
    @CommonTxReadOnly
    public List<Page> search(String query, List<String> namespaces, int limit) throws Exception {
        FulltextQuery parsed = FulltextQuery.parse(query);
        if (parsed.isEmpty()) {
            return List.of();
        }
        // LIKE ignores the case of A-Z only; the query checks the rest
        return getRepository().search(parsed.likePatterns(), namespaces, Math.max(limit * 4, 200), currentUser).stream()
                .filter(p -> parsed.matches(p.getTitle() + "\n" + p.getContent()))
                .limit(limit)
                .toList();
    }

    /** The pages whose text may link to a page with the title (the title is in their text). */
    private List<Page> linkCandidates(String title) throws Exception {
        FulltextQuery query = FulltextQuery.parse("\"" + title.replace("\"", "") + "\"");
        if (query.isEmpty()) {
            return List.of();
        }
        return getRepository().search(query.likePatterns(), null, Integer.MAX_VALUE, currentUser);
    }

    @Override
    @CommonTxReadOnly
    public List<Page> backlinks(Page page) throws Exception {
        String title = page.getTitle().strip();
        if (title.isEmpty()) {
            return List.of();
        }
        return linkCandidates(title).stream()
                .filter(p -> !p.getUuid().equals(page.getUuid()))
                .filter(p -> PageLinks.linksTo(p.getContent(), p.getObjectUuid(), page.getObjectUuid(), title))
                .sorted(BY_TITLE)
                .toList();
    }

    @Override
    @CommonTxReadOnly
    public List<LinkSuggestion> suggestLinks(String namespace, String query, int limit) throws Exception {
        String typed = query == null ? "" : query;
        if (typed.contains("|") || typed.contains("[") || typed.contains("]") || typed.contains("\n")) {
            return List.of();
        }
        String pagesOf = namespace;
        String prefix = "";
        String title = typed;
        int colon = typed.indexOf(':');
        boolean prefixed = false;
        if (colon >= 0) {
            String head = typed.substring(0, colon).strip();
            if (head.equalsIgnoreCase(PageLinks.GLOBAL) || PageLinks.isUuid(head)) {
                pagesOf = head.equalsIgnoreCase(PageLinks.GLOBAL) ? null : head.toLowerCase(Locale.ROOT);
                prefix = typed.substring(0, colon + 1);
                title = typed.substring(colon + 1);
                prefixed = true;
            }
        }
        String wanted = title.strip().toLowerCase(Locale.ROOT);
        String namePrefix = prefix;
        List<LinkSuggestion> found = new ArrayList<>();

        String where = Objects.equals(pagesOf, namespace) ? null : namespaceName(pagesOf);
        getRepository().findTitles(pagesOf, currentUser).stream()
                .map(row -> (String) row[1])
                .filter(t -> t.toLowerCase(Locale.ROOT).contains(wanted))
                .sorted(Comparator.comparing((String t) -> !t.toLowerCase(Locale.ROOT).startsWith(wanted))
                        .thenComparing(t -> t.toLowerCase(Locale.ROOT)))
                .limit(limit)
                .forEach(t -> found.add(new LinkSuggestion(LinkKind.PAGE, t, where, namePrefix + t + "]]")));
        if (prefixed) {
            return found;
        }

        if (namespace != null && (wanted.isEmpty() || PageLinks.GLOBAL.startsWith(wanted))) {
            found.add(new LinkSuggestion(LinkKind.GLOBAL, "", PageLinks.GLOBAL + ":", PageLinks.GLOBAL + ":"));
        }
        if (!wanted.isEmpty()) {
            int books = 0;
            for (Manuscript book : manuscriptService.findAllRegularForUser()) {
                if (books >= limit) {
                    break;
                }
                if (book.isDeleted() || book.getName() == null || book.getUuid().equalsIgnoreCase(String.valueOf(namespace))
                        || !book.getName().toLowerCase(Locale.ROOT).contains(wanted)) {
                    continue;
                }
                found.add(new LinkSuggestion(LinkKind.BOOK, book.getName(), folderPath(book), book.getUuid() + ":"));
                books++;
            }
        }
        return found;
    }

    /** The folders of the book from the top one down ({@code A / B}), {@code null} at the top level. */
    private String folderPath(Manuscript book) throws Exception {
        if (book.getFolder() == null) {
            return null;
        }
        List<String> names = new ArrayList<>();
        for (Folder folder : folderService.findChain(book.getFolder())) {
            names.add(0, folder.getName());
        }
        return names.isEmpty() ? null : String.join(" / ", names);
    }

    @Override
    @CommonTxReadOnly
    public String namespaceName(String namespace) throws Exception {
        if (namespace == null) {
            return null;
        }
        Manuscript manuscript = manuscriptService.findForUser(namespace);
        return manuscript == null ? null : manuscript.getName();
    }

    // --- listeners ---

    @Override
    public Runnable onChange(String namespace, Runnable listener) {
        String key = key(namespace);
        listeners.computeIfAbsent(key, _ -> new CopyOnWriteArraySet<>()).add(listener);
        return () -> listeners.computeIfPresent(key, (_, set) -> {
            set.remove(listener);
            return set.isEmpty() ? null : set;
        });
    }

    @Override
    public void changed(String namespace) {
        Set<Runnable> set = listeners.get(key(namespace));
        if (set != null) {
            new LinkedHashSet<>(set).forEach(Runnable::run);
        }
    }
}
