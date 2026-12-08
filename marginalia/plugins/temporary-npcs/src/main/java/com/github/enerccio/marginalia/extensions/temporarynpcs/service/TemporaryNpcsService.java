package com.github.enerccio.marginalia.extensions.temporarynpcs.service;

import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.domain.service.InferenceServices;
import com.github.enerccio.llm.commons.domain.service.SettingService;
import com.github.enerccio.marginalia.domain.model.impl.Folder;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.marginalia.domain.service.FolderService;
import com.github.enerccio.marginalia.domain.service.ManuscriptService;
import com.github.enerccio.marginalia.extensions.temporarynpcs.model.BookNpcs;
import com.github.enerccio.marginalia.extensions.temporarynpcs.model.EffectiveNpc;
import com.github.enerccio.marginalia.extensions.temporarynpcs.model.Insertion;
import com.github.enerccio.marginalia.extensions.temporarynpcs.model.Level;
import com.github.enerccio.marginalia.extensions.temporarynpcs.model.NpcRegistry;
import com.github.enerccio.marginalia.extensions.temporarynpcs.model.Target;
import com.github.enerccio.marginalia.extensions.temporarynpcs.model.TemporaryNpc;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;

/**
 * The temporary NPCs of a book: the user's, those of the folders above the book and the book's own, which of them the book's turns
 * take and the text they put into the prompt. Each level keeps its NPCs under {@link NpcRegistry#KEY} in its attributes (the user
 * settings, the folder, the book), so they go with the backups of each.
 */
@Configurable
public class TemporaryNpcsService {

    /** One writer at a time: a change reads the level, changes the list and stores it. */
    private static final Object WRITE = new Object();

    private final Gson gson = new Gson();

    @Autowired
    private ManuscriptService manuscriptService;

    @Autowired
    private FolderService folderService;

    @Autowired
    private SettingService settingService;

    @Autowired
    private InferenceServices inferenceServices;

    // --- reading ---

    /** What the book keeps, as it is stored now. */
    public BookNpcs bookData(Manuscript book) throws Exception {
        return read(current(book).getAttributes(), BookNpcs.class);
    }

    /**
     * The folders above the book that can keep NPCs for it, the top one first; empty for a book at the top level.
     */
    public List<Folder> folders(Manuscript book) throws Exception {
        Manuscript current = current(book);
        if (current.getFolder() == null) {
            return List.of();
        }
        List<Folder> chain = new ArrayList<>(folderService.findChain(current.getFolder()));
        Collections.reverse(chain);
        return chain;
    }

    /**
     * Every NPC the book sees: the user's, then those of the folders from the top one down, then the book's; inside a level by name.
     * Reads only (the user settings are not created), so it works on the thread of a generation.
     */
    public List<EffectiveNpc> effective(Manuscript book) throws Exception {
        Manuscript current = current(book);
        BookNpcs own = read(current.getAttributes(), BookNpcs.class);
        List<EffectiveNpc> result = new ArrayList<>();
        UserSetting user = settingService.findOrBlank(UserSetting.class, current.getOwner());
        add(result, read(user.getAttributes(), NpcRegistry.class), Target.user(), null, own);
        for (Folder folder : folders(current)) {
            add(result, read(folder.getAttributes(), NpcRegistry.class), Target.folder(folder.getUuid()), folder.getName(), own);
        }
        add(result, own, Target.book(), null, own);
        return result;
    }

    private static void add(List<EffectiveNpc> result, NpcRegistry registry, Target target, String label, BookNpcs book) {
        List<TemporaryNpc> npcs = new ArrayList<>(registry.getNpcs());
        npcs.sort(Comparator.comparing((TemporaryNpc npc) -> StringUtils.defaultString(npc.getName()), String.CASE_INSENSITIVE_ORDER));
        for (TemporaryNpc npc : npcs) {
            result.add(new EffectiveNpc(npc, target, label, book.getIncluded().contains(npc.getId())));
        }
    }

    /** The NPCs the book's turns take, in the order of {@link #effective}. */
    public List<TemporaryNpc> included(Manuscript book) throws Exception {
        return effective(book).stream().filter(EffectiveNpc::included).map(EffectiveNpc::npc).toList();
    }

    /** What the prompt gets of the checked NPCs ({@code {{temporary-npcs}}}), empty when none is checked. */
    public String promptText(Manuscript book) throws Exception {
        return NpcText.render(included(book));
    }

    /** Tokens of the text for the model, 0 for a blank one. */
    public long countTokens(AI ai, String text) throws Exception {
        if (StringUtils.isBlank(text) || ai == null) {
            return 0;
        }
        return inferenceServices.forAIOrThrow(ai).countTokens(text);
    }

    /** About how many tokens the text takes for the book's model: cheap, for the view. */
    public long estimateTokens(Manuscript book, String text) throws Exception {
        if (StringUtils.isBlank(text) || book.getAi() == null) {
            return 0;
        }
        return inferenceServices.forAIOrThrow(book.getAi()).countTokensApprox(text);
    }

    // --- changing ---

    /** Adds the NPC to the level, or replaces the NPC of the same id there. */
    public void put(Manuscript book, Target target, TemporaryNpc npc) throws Exception {
        synchronized (WRITE) {
            change(book, target, registry -> {
                List<TemporaryNpc> npcs = registry.getNpcs();
                for (int i = 0; i < npcs.size(); i++) {
                    if (npcs.get(i).getId().equals(npc.getId())) {
                        npcs.set(i, npc.copy());
                        return;
                    }
                }
                npcs.add(npc.copy());
            });
        }
    }

    /** Deletes the NPC from its level; the book forgets that it was checked. */
    public void remove(Manuscript book, Target target, String id) throws Exception {
        synchronized (WRITE) {
            change(book, target, registry -> registry.getNpcs().removeIf(npc -> npc.getId().equals(id)));
            if (target.level() != Level.BOOK) {
                changeBook(book, data -> data.getIncluded().remove(id));
            }
        }
    }

    /** Moves the NPC to another level (it keeps its id, so the book keeps it checked). */
    public void move(Manuscript book, Target from, TemporaryNpc npc, Target to) throws Exception {
        if (from.equals(to)) {
            return;
        }
        synchronized (WRITE) {
            change(book, to, registry -> registry.getNpcs().add(npc.copy()));
            change(book, from, registry -> registry.getNpcs().removeIf(item -> item.getId().equals(npc.getId())));
        }
    }

    /** Whether the book's turns take the NPC. */
    public void setIncluded(Manuscript book, String id, boolean included) throws Exception {
        synchronized (WRITE) {
            changeBook(book, data -> {
                if (included) {
                    data.getIncluded().add(id);
                } else {
                    data.getIncluded().remove(id);
                }
            });
        }
    }

    /** Unchecks every NPC for the book. */
    public void clearIncluded(Manuscript book) throws Exception {
        synchronized (WRITE) {
            changeBook(book, data -> data.getIncluded().clear());
        }
    }

    /** Where the book's checked NPCs go into the prompt. */
    public void setInsertion(Manuscript book, Insertion insertion) throws Exception {
        synchronized (WRITE) {
            changeBook(book, data -> data.setInsertion(insertion));
        }
    }

    private void change(Manuscript book, Target target, Consumer<NpcRegistry> change) throws Exception {
        switch (target.level()) {
            case USER -> {
                UserSetting setting = settingService.getOrCreate(UserSetting.class);
                NpcRegistry registry = read(setting.getAttributes(), NpcRegistry.class);
                change.accept(registry);
                setting.setAttributes(write(setting.getAttributes(), registry));
                settingService.save(setting);
            }
            case FOLDER -> {
                Folder folder = folders(book).stream().filter(item -> item.getUuid().equals(target.folderUuid())).findFirst()
                        .orElseThrow(() -> new IllegalArgumentException("The book is not in that folder"));
                NpcRegistry registry = read(folder.getAttributes(), NpcRegistry.class);
                change.accept(registry);
                folder.setAttributes(write(folder.getAttributes(), registry));
                folderService.save(folder);
            }
            case BOOK -> changeBook(book, change::accept);
        }
    }

    private void changeBook(Manuscript book, Consumer<BookNpcs> change) throws Exception {
        manuscriptService.update(book, current -> {
            BookNpcs data = read(current.getAttributes(), BookNpcs.class);
            change.accept(data);
            current.setAttributes(write(current.getAttributes(), data));
        });
    }

    // --- storage ---

    private Manuscript current(Manuscript book) throws Exception {
        // the story view keeps the book it was opened with, a generation the one it started with
        Manuscript current = manuscriptService.find(book);
        return current != null ? current : book;
    }

    /** The data under the key of the plugin, a blank one when there is none. */
    <T extends NpcRegistry> T read(JsonObject attributes, Class<T> type) {
        try {
            JsonElement element = attributes == null ? null : attributes.get(NpcRegistry.KEY);
            T data = element != null && element.isJsonObject() ? gson.fromJson(element, type) : null;
            return data != null ? data : type.getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }

    /** The attributes with the data under the key of the plugin. */
    JsonObject write(JsonObject attributes, NpcRegistry data) {
        JsonObject result = attributes == null ? new JsonObject() : attributes;
        result.add(NpcRegistry.KEY, gson.toJsonTree(data));
        return result;
    }
}
