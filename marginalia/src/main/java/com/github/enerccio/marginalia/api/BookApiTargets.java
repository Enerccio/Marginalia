package com.github.enerccio.marginalia.api;

import com.github.enerccio.llm.commons.api.ApiException;
import com.github.enerccio.llm.commons.api.ApiRequest;
import com.github.enerccio.llm.commons.api.ApiTargets;

import com.github.enerccio.marginalia.bound.AgenticSessionPoint;
import com.github.enerccio.llm.commons.bound.SessionPoint;
import com.github.enerccio.marginalia.domain.model.impl.Folder;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.CommandScopes;
import com.github.enerccio.marginalia.domain.service.FolderService;
import com.github.enerccio.marginalia.domain.service.ManuscriptService;
import com.github.enerccio.llm.commons.domain.service.command.BaseCommandScope;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The targets of the HTTP API are the regular books of the user ({@code GET /books}, {@code POST /books/{book}/commands/{name}}): a
 * call holds its book in an {@link AgenticSessionPoint}, and a command for a book runs in its {@link CommandScopes#forApi} scope. The
 * folders of the books are {@link FoldersApiRoute}.
 */
public class BookApiTargets implements ApiTargets {

    /** The query parameter of the lists that also takes the books only in the extended API. */
    static final String ALL = "all";

    static final Map<String, String> ALL_QUERY = Map.of(ALL,
            "Also the books marked *Only in the extended API* (true; without it they are left out)");

    @Autowired
    @Lazy
    private CommandScopes commandScopes;

    @Autowired
    @Lazy
    private ManuscriptService manuscriptService;

    @Autowired
    @Lazy
    private FolderService folderService;

    @Override
    public String collection() {
        return "books";
    }

    @Override
    public String item() {
        return "book";
    }

    @Override
    public String tag() {
        return "Books and commands";
    }

    @Override
    public String listSummary() {
        return "The books of the user";
    }

    @Override
    public String listDescription() {
        return "Each with its uuid, name, folder (uuid, name and path of the folder it is in, null at the top level) and whether"
                + " it is only in the extended API.";
    }

    @Override
    public Map<String, String> listQuery() {
        return ALL_QUERY;
    }

    @Override
    public Set<String> listFlags() {
        return Set.of(ALL);
    }

    @Override
    public String itemDescription() {
        return "The uuid of a book of the user (GET /books)";
    }

    @Override
    public String runDescription() {
        return "The book is the cage of the command, as for an agent.";
    }

    @Override
    public SessionPoint newSessionPoint() {
        return new AgenticSessionPoint();
    }

    @Override
    public JsonArray list(ApiRequest request) throws Exception {
        boolean all = request.flag(ALL);
        Map<Long, Folder> folders = foldersById();
        Map<Long, String> paths = folderService.getPaths();
        JsonArray list = new JsonArray();
        for (Manuscript book : books(all)) {
            JsonObject json = new JsonObject();
            json.addProperty("uuid", book.getUuid());
            json.addProperty("name", book.getName());
            // the folder is a lazy proxy outside of a transaction: its id is there, the rest comes from the user's folders
            Folder folder = book.getFolder() == null ? null : folders.get(book.getFolder().getId());
            json.addProperty("folder", folder == null ? null : folder.getUuid());
            json.addProperty("folderName", folder == null ? null : folder.getName());
            json.addProperty("folderPath", folder == null ? null : paths.get(folder.getId()));
            json.addProperty("extendedApiOnly", book.isExtendedApiOnly());
            list.add(json);
        }
        return list;
    }

    /**
     * The folders of the user by name path: uuid, name, the uuid of the parent (null at the top level), the path and the uuids of
     * the books directly in the folder (those only in the extended API only with {@code all}); {@link FoldersApiRoute}.
     */
    JsonArray folders(boolean all) throws Exception {
        Map<Long, Folder> folders = foldersById();
        Map<Long, String> paths = folderService.getPaths();
        Map<Long, JsonArray> books = new HashMap<>();
        for (Manuscript book : books(all)) {
            if (book.getFolder() != null && folders.containsKey(book.getFolder().getId())) {
                books.computeIfAbsent(book.getFolder().getId(), id -> new JsonArray()).add(book.getUuid());
            }
        }
        List<Folder> sorted = new ArrayList<>(folders.values());
        sorted.sort(Comparator.comparing((Folder f) -> paths.getOrDefault(f.getId(), f.getName()), String.CASE_INSENSITIVE_ORDER));
        JsonArray list = new JsonArray();
        for (Folder folder : sorted) {
            Folder parent = folder.getParent() == null ? null : folders.get(folder.getParent().getId());
            JsonObject json = new JsonObject();
            json.addProperty("uuid", folder.getUuid());
            json.addProperty("name", folder.getName());
            json.addProperty("parent", parent == null ? null : parent.getUuid());
            json.addProperty("path", paths.get(folder.getId()));
            json.add("books", books.getOrDefault(folder.getId(), new JsonArray()));
            list.add(json);
        }
        return list;
    }

    /**
     * The regular books of the user; without {@code all} not those marked {@link Manuscript#isExtendedApiOnly()}.
     */
    private List<Manuscript> books(boolean all) throws Exception {
        List<Manuscript> books = manuscriptService.findAllRegularForUser();
        return all ? books : books.stream().filter(book -> !book.isExtendedApiOnly()).toList();
    }

    private Map<Long, Folder> foldersById() throws Exception {
        Map<Long, Folder> byId = new HashMap<>();
        for (Folder folder : folderService.findAllForUser()) {
            byId.put(folder.getId(), folder);
        }
        return byId;
    }

    @Override
    public BaseCommandScope scope(String uuid, SessionPoint sessionPoint, boolean confirm) throws Exception {
        Manuscript book = null;
        if (uuid != null) {
            book = manuscriptService.findForUser(uuid);
            if (book == null || book.isAgentic()) {
                throw new ApiException(404, "No such book: " + uuid);
            }
            ((AgenticSessionPoint) sessionPoint).setManuscript(book);
        }
        return commandScopes.forApi(book, confirm);
    }
}
