package com.github.enerccio.marginalia.extensions.charactertracker.service;

import com.github.enerccio.marginalia.domain.service.ContentGate;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.domain.model.impl.Protocol;
import com.github.enerccio.llm.commons.domain.security.model.User;
import com.github.enerccio.llm.commons.domain.service.AIService;
import com.github.enerccio.llm.commons.domain.service.ProtocolService;
import com.github.enerccio.llm.commons.domain.service.SettingService;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.marginalia.extensions.charactertracker.lore.LoreCharacterImport.LoreText;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.llm.commons.domain.service.InferenceServices;
import com.github.enerccio.marginalia.domain.service.LorebookEntryService;
import com.github.enerccio.marginalia.domain.service.LorebookService;
import com.github.enerccio.marginalia.domain.service.ManuscriptService;
import com.github.enerccio.llm.commons.domain.service.inference.LLMChatMessage;
import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.marginalia.extensions.charactertracker.model.*;
import com.github.enerccio.marginalia.extensions.storytracker.process.RunSettings;
import com.github.enerccio.marginalia.extensions.storytracker.process.TrackerStore;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;

import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Configurable
public class CharacterTrackerService implements TrackerStore<CharacterBook> {

    /**
     * Icons are scaled down to fit into this many pixels (width and height).
     */
    public static final int MAX_ICON_SIZE = 200;

    /**
     * Refuse images with more pixels than this, a small file can decompress to a huge image.
     */
    private static final long MAX_SOURCE_PIXELS = 50_000_000L;

    private static final Pattern COLOR = Pattern.compile("#[0-9a-fA-F]{6}");

    /** Whether the text is a color the tracker takes, {@code #rrggbb}. */
    public static boolean isColor(String color) {
        return color != null && COLOR.matcher(color).matches();
    }
    private static final Pattern BASE64 = Pattern.compile("[A-Za-z0-9+/]*={0,2}");

    @Autowired
    private ManuscriptService manuscriptService;

    @Autowired
    private ContentGate contentGate;

    @Autowired
    private LorebookService lorebookService;

    @Autowired
    private LorebookEntryService lorebookEntryService;

    @Autowired
    private InferenceServices inferenceServices;

    @Autowired
    private SettingService settingService;

    @Autowired
    private AIService aiService;

    @Autowired
    private ProtocolService protocolService;

    /**
     * Buffer for the headers of the inserted message, like {@code PrepareContentStep} adds for every story part.
     */
    private static final long MESSAGE_BUFFER_TOKENS = 100;

    @Autowired
    private User currentUser;

    private final Gson gson = new Gson();

    private final Map<String, Object> locks = new ConcurrentHashMap<>();

    /**
     * What a generation inserts into its prompt: the text of the characters and where it goes. Taken once when the
     * generation starts, so the tokens that were reserved for it are the ones that are sent.
     */
    public record PromptInsertion(String text, int depth, LLMRole role) {
    }

    /** Who wants to know that the characters of a book were changed from outside of its view, by the uuid of the book. */
    private final Map<String, Set<Runnable>> changeListeners = new ConcurrentHashMap<>();

    /**
     * Tells {@code listener} whenever {@link #changed} is called for the book, from the thread of the caller. For a view
     * that keeps the characters in memory and has to read them again when a command changed them.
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
     * Tells the views of the book that its characters were stored (by a view, a command or a run).
     */
    @Override
    public void changed(Manuscript manuscript) {
        Set<Runnable> listeners = changeListeners.get(manuscript.getUuid());
        if (listeners != null) {
            listeners.forEach(Runnable::run);
        }
    }

    /**
     * The characters of the book as they are stored now - the story view keeps the book it was opened with, the
     * characters may have been saved since.
     */
    @Override
    public CharacterBook load(Manuscript manuscript) throws Exception {
        Manuscript current = manuscriptService.find(manuscript);
        return read(current != null ? current : manuscript);
    }

    public CharacterBook read(Manuscript manuscript) {
        JsonObject attrs = manuscript.getAttributes();
        CharacterTrackerData data = null;
        if (attrs != null && attrs.has(CharacterTrackerData.KEY)) {
            data = gson.fromJson(attrs.get(CharacterTrackerData.KEY), CharacterTrackerData.class);
        }
        CharacterBook book = new CharacterBook(data);
        if (data == null) {
            // the tracker was never used in the book: it starts with what the user saved for new books
            RunSettings defaults = readUserSettings().getBookDefaults();
            if (defaults != null) {
                book.startWith(defaults);
            }
        }
        return book;
    }

    /** A change of the characters or the relationships of a book. */
    @FunctionalInterface
    public interface Edit<R> {
        R apply(CharacterBook book) throws Exception;
    }

    /**
     * Changes the book as it is stored now and stores it, then tells the open views. Everything that changes the characters goes through
     * here: a view may show an older copy than a run or a command stored, so a change names what it changes by uuid.
     */
    public <R> R edit(Manuscript manuscript, Edit<R> edit) throws Exception {
        R result;
        synchronized (lockOf(manuscript)) {
            CharacterBook book = load(manuscript);
            result = edit.apply(book);
            save(manuscript, book);
        }
        changed(manuscript);
        return result;
    }

    /** The lock of the book: whoever loads, changes and stores its characters holds it. */
    Object lockOf(Manuscript manuscript) {
        return locks.computeIfAbsent(manuscript.getUuid(), _ -> new Object());
    }

    /** What a checkpoint keeps: the relationships and where they stand in the story, not the characters (their icons are large). */
    @Override
    public JsonElement toJson(CharacterBook book) {
        CharacterTrackerData data = book.toData();
        data.setCharacters(null);
        return gson.toJsonTree(data);
    }

    @Override
    public CharacterBook restored(CharacterBook current, JsonElement checkpoint) {
        return current.withRelationsOf(gson.fromJson(checkpoint, CharacterTrackerData.class));
    }

    @Override
    public void save(Manuscript manuscript, CharacterBook book) throws Exception {
        manuscriptService.update(manuscript, current -> {
            JsonObject attrs = current.getAttributes();
            if (attrs == null) {
                attrs = new JsonObject();
                current.setAttributes(attrs);
            }
            attrs.add(CharacterTrackerData.KEY, gson.toJsonTree(book.toData()));
        });
    }

    /**
     * The characters of the book for the prompt, null when they are not inserted (switched off, or no characters). A
     * line for each character with its tagline and note, then a line for each relationship.
     */
    public PromptInsertion promptInsertion(CharacterBook book) {
        if (!book.isPromptEnabled()) {
            return null;
        }
        String text = renderPrompt(book);
        return text.isEmpty() ? null : new PromptInsertion(text, book.getPromptDepth(), book.getPromptRole());
    }

    /**
     * Text of the characters as the model reads it, empty when there are none.
     */
    public static String renderPrompt(CharacterBook book) {
        List<StoryCharacter> characters = book.sortedCharacters().stream()
                .filter(c -> StringUtils.isNotBlank(c.getName())).toList();
        if (characters.isEmpty()) {
            return "";
        }
        StringBuilder text = new StringBuilder("Characters of the story:");
        for (StoryCharacter character : characters) {
            text.append("\n- ").append(character.getName().trim());
            if (StringUtils.isNotBlank(character.getTagline())) {
                text.append(" (").append(character.getTagline().trim()).append(')');
            }
            if (StringUtils.isNotBlank(character.getNote())) {
                text.append(": ").append(character.getNote().trim().replaceAll("\\s*\\R\\s*", " "));
            }
        }
        StringBuilder relations = new StringBuilder();
        for (CharacterRelation relation : book.allRelations()) {
            StoryCharacter source = book.get(relation.getSourceUuid());
            StoryCharacter target = book.get(relation.getTargetUuid());
            if (source == null || target == null || StringUtils.isBlank(source.getName()) || StringUtils.isBlank(target.getName())) {
                continue;
            }
            relations.append("\n- ").append(source.getName().trim())
                    .append(relation.getDirection() == RelationDirection.UNIDIRECTIONAL ? " <-> " : " -> ")
                    .append(target.getName().trim());
            String detail = Stream.of(relation.getName(), relation.getTagline()).filter(StringUtils::isNotBlank)
                    .map(String::trim).collect(Collectors.joining(", "));
            if (!detail.isEmpty()) {
                relations.append(": ").append(detail);
            }
        }
        if (!relations.isEmpty()) {
            text.append("\n\nRelationships:").append(relations);
        }
        return text.toString();
    }

    /**
     * Tokens the insertion takes in the prompt of the model {@code ai} that generates.
     */
    public long countTokens(AI ai, PromptInsertion insertion) throws Exception {
        return inferenceServices.forAI(ai).countTokens(insertion.text()) + MESSAGE_BUFFER_TOKENS;
    }

    /**
     * Approximate size of the characters text for the model of the book - cheap enough to call when the view is built.
     */
    public long estimateTokens(Manuscript manuscript, String text) throws Exception {
        if (StringUtils.isBlank(text)) {
            return 0;
        }
        return inferenceServices.forAI(manuscript.getAi()).countTokensApprox(text);
    }

    /**
     * Returns a copy of {@code payload} with the text inserted {@link PromptInsertion#depth() depth} messages before
     * its end. It never goes before the leading system prompt.
     */
    public List<LLMChatMessage> insert(List<LLMChatMessage> payload, PromptInsertion insertion) {
        if (payload == null || insertion == null) {
            return payload;
        }
        int min = !payload.isEmpty() && payload.getFirst().getRole() == LLMRole.SYSTEM ? 1 : 0;
        int index = Math.clamp(payload.size() - Math.max(0, insertion.depth()), min, payload.size());

        List<LLMChatMessage> result = new ArrayList<>(payload);
        result.add(index, LLMChatMessage.of(insertion.role(), insertion.text()));
        return result;
    }

    /**
     * All entries of the book's lorebook and of its sub lorebooks (deleted ones are skipped), sorted by their order;
     * entries with the same order keep the order of the lorebooks (the book's own first) and of the entries in them.
     * Empty when the book has no lorebook.
     */
    public List<LorebookEntry> collectLoreEntries(Manuscript manuscript) throws Exception {
        return collectLoreEntries(manuscript, null, false);
    }

    /**
     * {@link #collectLoreEntries(Manuscript)} that may be sent to the AI: the lorebooks above its content rating limit are left
     * out (see {@link ContentGate}).
     */
    public List<LorebookEntry> collectLoreEntries(Manuscript manuscript, AI ai) throws Exception {
        return collectLoreEntries(manuscript, ai, true);
    }

    private List<LorebookEntry> collectLoreEntries(Manuscript manuscript, AI ai, boolean gated) throws Exception {
        Manuscript current = manuscriptService.find(manuscript);
        if (current == null) {
            current = manuscript;
        }
        Lorebook root = current.getLorebook() != null ? lorebookService.find(current.getLorebook()) : null;
        if (root == null) {
            return List.of();
        }

        List<LorebookEntry> entries = new ArrayList<>();
        for (Lorebook lorebook : gated ? contentGate.visibleTo(root, ai) : contentGate.visible(root, (ContentRating) null)) {
            if (lorebook.isDeleted()) {
                continue;
            }
            lorebookEntryService.getEntriesForLorebook(lorebook).stream()
                    .filter(entry -> !entry.isDeleted()).forEach(entries::add);
        }
        // a stable sort
        entries.sort(Comparator.comparingInt(LorebookEntry::getOrder));
        return entries;
    }

    /**
     * The entries of {@link #collectLoreEntries} as the import with a model sends them: the name and the content.
     */
    public List<LoreText> collectLoreTexts(Manuscript manuscript) throws Exception {
        return collectLoreEntries(manuscript).stream().map(entry -> new LoreText(entry.getName(), entry.getText(null))).toList();
    }

    /** {@link #collectLoreTexts(Manuscript)} that may be sent to the AI (its content rating limit, see {@link ContentGate}). */
    public List<LoreText> collectLoreTexts(Manuscript manuscript, AI ai) throws Exception {
        ContentRating limit = contentGate.limitOf(ai);
        return collectLoreEntries(manuscript, ai).stream().filter(entry -> entry.visibleAt(limit))
                .map(entry -> new LoreText(entry.getName(), entry.getText(limit))).toList();
    }

    // --- settings of the user ---

    /** Settings of the current user, empty ones when there are none. */
    public CharacterTrackerSettings getSettings() throws Exception {
        return getSettings(settingService.getOrCreate(UserSetting.class));
    }

    public CharacterTrackerSettings getSettings(UserSetting userSetting) {
        JsonObject attrs = userSetting.getAttributes();
        CharacterTrackerSettings settings = null;
        if (attrs != null && attrs.has(CharacterTrackerSettings.KEY)) {
            settings = gson.fromJson(attrs.get(CharacterTrackerSettings.KEY), CharacterTrackerSettings.class);
        }
        return settings != null ? settings : new CharacterTrackerSettings();
    }

    /**
     * The settings of the current user without storing any: asked while a book is read, inside a read-only transaction too. Empty ones
     * when they can't be read (the built-in ones apply then).
     */
    public CharacterTrackerSettings readUserSettings() {
        try {
            UserSetting userSetting = settingService.find(UserSetting.class, currentUser);
            return userSetting == null ? new CharacterTrackerSettings() : getSettings(userSetting);
        } catch (Exception e) {
            return new CharacterTrackerSettings();
        }
    }

    /** What the user saved as the prompt {@code key} (see {@link RelationInherited}), {@code null} for nothing. */
    public String getUserPrompt(String key) {
        CharacterTrackerSettings settings = readUserSettings();
        String text = RelationInherited.TIDY_PROMPT.equals(key) ? settings.getRelationsTidyPrompt() : settings.getRelationsPrompt();
        return StringUtils.isBlank(text) ? null : text;
    }

    /** Stores the settings a book starts with where the tracker was never used; {@code null} for the built-in ones. */
    public void saveBookDefaults(RunSettings settings) throws Exception {
        CharacterTrackerSettings all = getSettings();
        all.setBookDefaults(settings);
        saveSettings(all);
    }

    public void saveSettings(CharacterTrackerSettings settings) throws Exception {
        UserSetting userSetting = settingService.getOrCreate(UserSetting.class);
        saveSettings(settings, userSetting);
        settingService.save(userSetting);
    }

    /** Puts the settings into {@code userSetting}, saving the setting is up to the caller. */
    public void saveSettings(CharacterTrackerSettings settings, UserSetting userSetting) {
        JsonObject attrs = userSetting.getAttributes();
        if (attrs == null) {
            attrs = new JsonObject();
            userSetting.setAttributes(attrs);
        }
        attrs.add(CharacterTrackerSettings.KEY, gson.toJsonTree(settings));
    }

    // --- the model of the import ---

    /** The model and the protocol the import runs with. */
    public record ModelSelection(AI ai, Protocol protocol) {
    }

    /**
     * The model and protocol the import starts with: those of the book, and when the book has no model the defaults of
     * the user.
     *
     * @return null when neither the book nor the user has a model
     */
    public ModelSelection resolveModel(Manuscript manuscript) throws Exception {
        Manuscript current = manuscriptService.find(manuscript);
        Manuscript book = current != null ? current : manuscript;
        AI ai = book.getAi();
        if (ai != null && !ai.isDeleted()) {
            Protocol protocol = book.getProtocol();
            return new ModelSelection(ai, protocol != null && !protocol.isDeleted() ? protocol : null);
        }
        UserSetting userSetting = settingService.getOrCreate(UserSetting.class);
        AI defaultAi = userSetting.getDefaultModel() != null ? aiService.find(userSetting.getDefaultModel()) : null;
        if (defaultAi == null || defaultAi.isDeleted()) {
            return null;
        }
        Protocol protocol = userSetting.getDefaultProtocol() != null ? protocolService.find(userSetting.getDefaultProtocol()) : null;
        return new ModelSelection(defaultAi, protocol != null && !protocol.isDeleted() ? protocol : null);
    }

    /**
     * Scales the image down to fit into {@link #MAX_ICON_SIZE} x {@link #MAX_ICON_SIZE} (smaller images are kept as
     * they are, the proportions never change) and returns it as base64 of a PNG.
     *
     * @throws IllegalArgumentException when the data is not an image that can be read
     */
    public static String createIcon(byte[] content) {
        BufferedImage source = decode(content);
        int width = source.getWidth();
        int height = source.getHeight();
        double scale = Math.min(1.0, Math.min((double) MAX_ICON_SIZE / width, (double) MAX_ICON_SIZE / height));
        int targetWidth = Math.max(1, (int) Math.round(width * scale));
        int targetHeight = Math.max(1, (int) Math.round(height * scale));

        // halving first keeps the result sharp when a large photo is shrunk to an icon
        BufferedImage image = toArgb(source);
        while (image.getWidth() / 2 >= targetWidth && image.getHeight() / 2 >= targetHeight) {
            image = resize(image, image.getWidth() / 2, image.getHeight() / 2);
        }
        if (image.getWidth() != targetWidth || image.getHeight() != targetHeight) {
            image = resize(image, targetWidth, targetHeight);
        }

        try {
            ByteArrayOutputStream png = new ByteArrayOutputStream();
            if (!ImageIO.write(image, "png", png)) {
                throw new IllegalArgumentException("Can't write the icon");
            }
            return Base64.getEncoder().encodeToString(png.toByteArray());
        } catch (java.io.IOException e) {
            throw new IllegalArgumentException("Can't write the icon", e);
        }
    }

    private static BufferedImage decode(byte[] content) {
        try (ImageInputStream input = ImageIO.createImageInputStream(new ByteArrayInputStream(content))) {
            Iterator<ImageReader> readers = ImageIO.getImageReaders(input);
            if (!readers.hasNext()) {
                throw new IllegalArgumentException("Not an image");
            }
            ImageReader reader = readers.next();
            try {
                reader.setInput(input, true, true);
                if ((long) reader.getWidth(0) * reader.getHeight(0) > MAX_SOURCE_PIXELS) {
                    throw new IllegalArgumentException("The image has too many pixels");
                }
                return reader.read(0);
            } finally {
                reader.dispose();
            }
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new IllegalArgumentException("The image can't be read", e);
        }
    }

    private static BufferedImage toArgb(BufferedImage image) {
        if (image.getType() == BufferedImage.TYPE_INT_ARGB) {
            return image;
        }
        return resize(image, image.getWidth(), image.getHeight());
    }

    private static BufferedImage resize(BufferedImage image, int width, int height) {
        BufferedImage result = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = result.createGraphics();
        try {
            g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            g.drawImage(image, 0, 0, width, height, null);
        } finally {
            g.dispose();
        }
        return result;
    }

    /**
     * The color if it is a valid {@code #rrggbb}, otherwise the default one. Colors end up in the style of elements,
     * so nothing else is let through.
     */
    public static String safeColor(String color) {
        return color != null && COLOR.matcher(color).matches() ? color.toLowerCase() : StoryCharacter.DEFAULT_COLOR;
    }

    /**
     * Black or white, whichever is easier to read on {@code color}.
     */
    public static String textColor(String color) {
        String c = safeColor(color);
        int r = Integer.parseInt(c.substring(1, 3), 16);
        int g = Integer.parseInt(c.substring(3, 5), 16);
        int b = Integer.parseInt(c.substring(5, 7), 16);
        double luminance = (0.299 * r + 0.587 * g + 0.114 * b) / 255.0;
        return luminance > 0.55 ? "#000000" : "#ffffff";
    }

    /**
     * The {@code src} of an image element for the icon (base64 of a PNG) of a character, {@code null} if it has none.
     */
    public static String iconSource(String icon) {
        if (icon == null || icon.isBlank() || !BASE64.matcher(icon).matches()) {
            return null;
        }
        return "data:image/png;base64," + icon;
    }
}
