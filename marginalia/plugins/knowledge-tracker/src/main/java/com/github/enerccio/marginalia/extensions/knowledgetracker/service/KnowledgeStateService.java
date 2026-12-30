package com.github.enerccio.marginalia.extensions.knowledgetracker.service;

import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.llm.commons.domain.security.model.User;
import com.github.enerccio.marginalia.domain.service.ManuscriptService;
import com.github.enerccio.llm.commons.domain.service.SettingService;
import com.github.enerccio.marginalia.extensions.knowledgetracker.model.BookSettings;
import com.github.enerccio.marginalia.extensions.knowledgetracker.model.KnowledgeState;
import com.github.enerccio.marginalia.extensions.storytracker.characters.CharacterTrackerCharacters;
import com.github.enerccio.marginalia.extensions.storytracker.process.TrackerStore;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/**
 * Reads and saves the state of a book (in the book's attributes) and the separators of the user (in the user settings).
 */
@Configurable
public class KnowledgeStateService implements TrackerStore<KnowledgeState> {

    /** Key of the separators in the attributes of the user settings. */
    static final String USER_SEPARATORS_KEY = KnowledgeState.KEY + ".separators";

    /** Key of the settings new books start with in the attributes of the user settings, see {@link #getBookDefaults}. */
    public static final String BOOK_DEFAULTS_KEY = KnowledgeState.KEY + ".bookDefaults";

    @Autowired
    private ManuscriptService manuscriptService;

    @Autowired
    private SettingService settingService;

    @Autowired
    private User currentUser;

    private final Gson gson = new Gson();

    /** Views that are open, by the uuid of the book, to tell them that a command changed the state. */
    private final Map<String, Set<Runnable>> changeListeners = new ConcurrentHashMap<>();

    /**
     * Calls {@code listener} when {@link #changed} says the state of the book was stored by someone else than the view.
     *
     * @return what removes the listener
     */
    public Runnable onChange(Manuscript manuscript, Runnable listener) {
        String key = manuscript.getUuid();
        changeListeners.computeIfAbsent(key, _ -> new CopyOnWriteArraySet<>()).add(listener);
        return () -> changeListeners.computeIfPresent(key, (_, set) -> {
            set.remove(listener);
            return set.isEmpty() ? null : set;
        });
    }

    /**
     * Tells the views of the book that its state was stored by someone else than the view (a command).
     */
    @Override
    public void changed(Manuscript manuscript) {
        Set<Runnable> listeners = changeListeners.get(manuscript.getUuid());
        if (listeners != null) {
            listeners.forEach(Runnable::run);
        }
    }

    /**
     * The state stored in {@code manuscript} as it is held, a new empty one when there is none (with the user's settings for new books,
     * see {@link #getBookDefaults}).
     */
    public KnowledgeState read(Manuscript manuscript) {
        JsonObject attrs = manuscript.getAttributes();
        KnowledgeState state = null;
        if (attrs != null && attrs.has(KnowledgeState.KEY)) {
            state = gson.fromJson(attrs.get(KnowledgeState.KEY), KnowledgeState.class);
        }
        if (state == null) {
            state = new KnowledgeState();
            BookSettings defaults = getBookDefaults();
            if (defaults != null) {
                state.setSettings(defaults);
            }
        }
        return state;
    }

    /**
     * The settings a book starts with where this tracker was never used: what the user saved with {@link #saveBookDefaults}, {@code null}
     * when they saved none (the built-in ones apply). It never stores anything and never throws: a book with no state is read from the
     * prompt builders and the generation too, and it reads as it did when the user settings can't be read.
     */
    public BookSettings getBookDefaults() {
        try {
            UserSetting userSetting = settingService.find(UserSetting.class, currentUser);
            JsonObject attrs = userSetting == null ? null : userSetting.getAttributes();
            if (attrs == null || !attrs.has(BOOK_DEFAULTS_KEY) || !attrs.get(BOOK_DEFAULTS_KEY).isJsonObject()) {
                return null;
            }
            return gson.fromJson(attrs.get(BOOK_DEFAULTS_KEY), BookSettings.class);
        } catch (Exception e) {
            return null;
        }
    }

    /** Stores a copy of the settings as the ones new books start with; the separators stay with their book. */
    public void saveBookDefaults(BookSettings settings) throws Exception {
        JsonObject copy = gson.toJsonTree(settings).getAsJsonObject();
        copy.remove("separators");
        UserSetting userSetting = settingService.getOrCreate(UserSetting.class);
        JsonObject attrs = userSetting.getAttributes();
        if (attrs == null) {
            attrs = new JsonObject();
            userSetting.setAttributes(attrs);
        }
        attrs.add(BOOK_DEFAULTS_KEY, copy);
        settingService.save(userSetting);
    }

    /** New books start with the built-in settings again. */
    public void clearBookDefaults() throws Exception {
        UserSetting userSetting = settingService.getOrCreate(UserSetting.class);
        if (userSetting.getAttributes() != null && userSetting.getAttributes().remove(BOOK_DEFAULTS_KEY) != null) {
            settingService.save(userSetting);
        }
    }


    /**
     * The state of the book as it is stored now: a running generation holds the book it was started with, the state
     * may have been edited since.
     */
    @Override
    public KnowledgeState load(Manuscript manuscript) throws Exception {
        Manuscript current = manuscriptService.find(manuscript);
        return read(current != null ? current : manuscript);
    }

    /**
     * The characters the Character Tracker plugin keeps in the book as it is stored now, see {@link CharacterTrackerCharacters}.
     */
    public List<CharacterTrackerCharacters.Candidate> characterTrackerCharacters(Manuscript manuscript) throws Exception {
        Manuscript current = manuscriptService.find(manuscript);
        return CharacterTrackerCharacters.read((current != null ? current : manuscript).getAttributes());
    }

    /** The state as it is stored in the book, for a checkpoint. */
    @Override
    public JsonElement toJson(KnowledgeState state) {
        return gson.toJsonTree(state);
    }

    /** A state stored by {@link #toJson}, a new empty one for nothing. */
    public KnowledgeState fromJson(JsonElement json) {
        KnowledgeState state = json == null || json.isJsonNull() ? null : gson.fromJson(json, KnowledgeState.class);
        return state != null ? state : new KnowledgeState();
    }

    @Override
    public KnowledgeState restored(KnowledgeState current, JsonElement checkpoint) {
        KnowledgeState state = fromJson(checkpoint);
        state.keepSetupOf(current);
        return state;
    }

    @Override
    public void save(Manuscript manuscript, KnowledgeState state) throws Exception {
        manuscriptService.update(manuscript, current -> {
            JsonObject attrs = current.getAttributes();
            if (attrs == null) {
                attrs = new JsonObject();
                current.setAttributes(attrs);
            }
            attrs.add(KnowledgeState.KEY, gson.toJsonTree(state));
        });
    }

    /**
     * The separators of the user, empty when they have none (the built-in ones are used then).
     */
    public List<String> getUserSeparators() throws Exception {
        JsonObject attrs = settingService.getOrCreate(UserSetting.class).getAttributes();
        List<String> separators = new ArrayList<>();
        if (attrs != null && attrs.has(USER_SEPARATORS_KEY) && attrs.get(USER_SEPARATORS_KEY).isJsonArray()) {
            for (JsonElement element : attrs.getAsJsonArray(USER_SEPARATORS_KEY)) {
                if (element.isJsonPrimitive()) {
                    separators.add(element.getAsString());
                }
            }
        }
        return separators;
    }

    public void saveUserSeparators(List<String> separators) throws Exception {
        UserSetting userSetting = settingService.getOrCreate(UserSetting.class);
        JsonObject attrs = userSetting.getAttributes();
        if (attrs == null) {
            attrs = new JsonObject();
            userSetting.setAttributes(attrs);
        }
        JsonArray array = new JsonArray();
        separators.forEach(array::add);
        attrs.add(USER_SEPARATORS_KEY, array);
        settingService.save(userSetting);
    }

    /**
     * What the user saved as the prompt {@code key} ({@link KnowledgeInherited#EXTRACTION_PROMPT}, {@link KnowledgeInherited#TIDY_PROMPT}),
     * the user level of the setting the books and folders inherit. {@code null} for nothing. It never stores anything, so it can be asked
     * from the suppliers of the registration, inside a read-only transaction too.
     */
    public String getUserPrompt(String key) {
        try {
            UserSetting userSetting = settingService.find(UserSetting.class, currentUser);
            JsonObject attrs = userSetting == null ? null : userSetting.getAttributes();
            if (attrs != null && attrs.has(key) && attrs.get(key).isJsonPrimitive()) {
                String text = attrs.get(key).getAsString();
                return text.isBlank() ? null : text;
            }
            return null;
        } catch (Exception e) {
            // asked from suppliers, which cannot throw a checked exception
            throw new IllegalStateException("The settings of the user can't be read", e);
        }
    }

    /**
     * Sets the user level of a prompt in {@code userSetting}; blank removes it (the built-in one applies again). Does not store it: the
     * Settings screen stores the user settings itself.
     */
    public void putUserPrompt(UserSetting userSetting, String key, String text) {
        JsonObject attrs = userSetting.getAttributes();
        if (attrs == null) {
            attrs = new JsonObject();
            userSetting.setAttributes(attrs);
        }
        if (text == null || text.isBlank()) {
            attrs.remove(key);
        } else {
            attrs.addProperty(key, text);
        }
    }
}
