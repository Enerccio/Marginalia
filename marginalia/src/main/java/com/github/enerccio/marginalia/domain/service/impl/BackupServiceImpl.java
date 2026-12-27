package com.github.enerccio.marginalia.domain.service.impl;

import com.github.enerccio.llm.commons.Configuration;
import com.github.enerccio.marginalia.domain.model.ImageAttachment;
import com.github.enerccio.marginalia.domain.model.impl.*;
import com.github.enerccio.llm.commons.domain.model.impl.*;
import com.github.enerccio.marginalia.domain.model.impl.settings.UserSetting;
import com.github.enerccio.llm.commons.domain.security.model.User;
import com.github.enerccio.marginalia.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.marginalia.domain.service.LorebookService.LorebookDecision;
import com.github.enerccio.marginalia.domain.service.LorebookService.LorebookImportCandidate;
import com.github.enerccio.marginalia.domain.service.ManuscriptService.MissingHistory;
import com.github.enerccio.marginalia.extensions.InheritedSettingRegistry;
import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.marginalia.loc.M_L;
import com.google.gson.*;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.*;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.*;
import java.util.function.UnaryOperator;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

public class BackupServiceImpl implements BackupService {
    private static final Logger log = LoggerFactory.getLogger(BackupServiceImpl.class);

    // names of the entries of the archive with images, see exportBackup
    private static final String ARCHIVE_BACKUP = "backup.json";
    private static final String ARCHIVE_RESOURCES = "resources.json";
    /** The biggest file of the archive that is not an image (the audio of a long part is some megabytes) that is read into memory. */
    private static final int MAX_ARCHIVED_RESOURCE_BYTES = 256 * 1024 * 1024;
    private static final Gson gson = new GsonBuilder().setPrettyPrinting()
            .excludeFieldsWithModifiers(Modifier.TRANSIENT).create();

    @Autowired
    private Configuration configuration;

    @Autowired
    private User currentUser;

    @Autowired
    private ManuscriptService manuscriptService;

    @Autowired
    private LorebookService lorebookService;

    @Autowired
    private FolderService folderService;

    @Autowired
    private SettingService settingService;

    @Autowired
    private InheritedSettingRegistry inheritedSettingRegistry;

    @Autowired
    private ResourceService resourceService;

    @Autowired
    private StorageLocationService storageLocationService;

    @Autowired
    private ChatMessageService chatMessageService;

    @Autowired
    private PageService pageService;

    @Autowired
    private Localization loc;

    @Override
    public ManuscriptBackup takeBackup(Manuscript manuscript) throws Exception {
        return takeBackup(manuscript, false);
    }

    @Override
    public ManuscriptBackup takeBackup(Manuscript manuscript, boolean includeHistory) throws Exception {
        if (manuscript == null) {
            throw new IllegalArgumentException(loc.getValue(M_L.ERROR_MANUSCRIPT_NULL));
        }

        File folder = getManuscriptBackupFolder(manuscript);

        JsonObject backupJson = manuscriptService.createBackup(manuscript, includeHistory);
        if (backupJson == null) {
            return null;
        }

        BackupPages.write(backupJson, pageService.exportNamespace(manuscript.getUuid()));

        Manuscript stored = manuscriptService.find(manuscript);
        if (stored != null && stored.getFolder() != null) {
            BackupFolders.write(backupJson, folderService.findChain(stored.getFolder()));
        }

        ManuscriptBackup backup = new ManuscriptBackup();
        backup.setManuscriptName(manuscript.getName());
        backup.setBackupCreationDate(new Date());

        if (currentUser != null && currentUser.getLogin() != null) {
            backup.setOwnerName(currentUser.getLogin());
        } else if (manuscript.getOwner() != null) {
            backup.setOwnerName(manuscript.getOwner().getLogin());
        }

        if (backupJson.has("messages") && backupJson.get("messages").isJsonArray()) {
            backup.setTotalMessagesCount(countMessages(backupJson.getAsJsonArray("messages")));
        } else {
            backup.setTotalMessagesCount(0);
        }

        backup.setImageCount(resourceUuids(backupJson, this::isOwnResource).size());
        backup.setBackup(backupJson);
        backup.setLoaded(true);

        File backupFile = createBackupFileHandle(folder, backup.getBackupCreationDate());
        FileUtils.writeStringToFile(backupFile, gson.toJson(backup), StandardCharsets.UTF_8);
        backup.setFile(backupFile.getAbsolutePath());

        return backup;
    }

    @Override
    public List<ManuscriptBackup> getBackups(Manuscript manuscript) throws Exception {
        File folder = getManuscriptBackupFolder(manuscript);
        List<ManuscriptBackup> backups = new ArrayList<>();

        File[] files = folder.listFiles((dir, name) -> name.endsWith(".json"));
        if (files != null) {
            for (File file : files) {
                ManuscriptBackup backup = parseMetadataOnly(file);
                if (backup != null) {
                    backups.add(backup);
                }
            }
        }

        // stored dates have second precision, the file name (creation time in millis) orders backups within a second
        backups.sort(Comparator.comparing(ManuscriptBackup::getBackupCreationDate, Comparator.nullsLast(Comparator.reverseOrder()))
                .thenComparing(b -> new File(b.getFile()).getName(), Comparator.reverseOrder()));
        return backups;
    }

    @Override
    public Manuscript applyBackup(Manuscript manuscript, ManuscriptBackup backup, boolean messagesOnly,
                                  Map<String, LorebookDecision> lorebookDecisions) throws Exception {
        if (manuscript == null || backup == null) {
            throw new IllegalArgumentException(loc.getValue(M_L.ERROR_BACKUP_NULL));
        }

        ensureLoaded(backup);

        if (backup.getBackup() == null) {
            throw new IllegalArgumentException(loc.getValue(M_L.ERROR_BACKUP_NULL));
        }

        // Ensure target manuscript backup directory exists
        getManuscriptBackupFolder(manuscript);

        if (messagesOnly) {
            Manuscript restored = manuscriptService.restoreBackup(manuscript, true, backup.getBackup());
            linkImages(restored);
            return restored;
        }
        Lorebook previousLorebook = manuscriptService.find(manuscript).getLorebook();
        Map<String, Lorebook> lorebooks = importLorebooks(backup.getBackup(), lorebookDecisions);
        Manuscript restored = manuscriptService.restoreBackup(manuscript, false, backup.getBackup());
        linkImages(restored);
        BackupPages.restore(backup.getBackup(), restored, pageService);
        return linkLorebook(restored, backup.getBackup(), lorebooks, previousLorebook);
    }

    @Override
    public ManuscriptBackup importBackup(Manuscript manuscript, byte[] backupData) throws Exception {
        return withTempFile(backupData, file -> importBackup(manuscript, file));
    }

    @Override
    public ManuscriptBackup importBackup(Manuscript manuscript, File backupFile) throws Exception {
        File folder = getManuscriptBackupFolder(manuscript);

        try (BackupSource source = openSource(backupFile)) {
            JsonObject rootObj = source.root();
            ManuscriptBackup backup;
            JsonObject innerBackup;

            if (rootObj.has("backup") && rootObj.get("backup").isJsonObject()) {
                backup = gson.fromJson(rootObj, ManuscriptBackup.class);
                innerBackup = backup.getBackup();
            } else {
                innerBackup = rootObj;
                backup = new ManuscriptBackup();
                backup.setBackup(innerBackup);
            }

            // Validate metadata before creating backup file
            if (innerBackup == null || !innerBackup.isJsonObject()) {
                throw new IllegalArgumentException(loc.getValue(M_L.ERROR_BACKUP_MISSING_CONTENT));
            }

            boolean hasName = innerBackup.has("name") && !innerBackup.get("name").isJsonNull();
            boolean hasUuid = innerBackup.has("uuid") && !innerBackup.get("uuid").isJsonNull();
            boolean hasMessages = innerBackup.has("messages") && innerBackup.get("messages").isJsonArray();

            if (!hasName && !hasUuid && !hasMessages) {
                throw new IllegalArgumentException(loc.getValue(M_L.ERROR_BACKUP_MISSING_METADATA));
            }

            // Ensure metadata fields are populated on ManuscriptBackup object
            if (backup.getManuscriptName() == null) {
                if (hasName) {
                    backup.setManuscriptName(innerBackup.get("name").getAsString());
                } else if (manuscript.getName() != null) {
                    backup.setManuscriptName(manuscript.getName());
                } else {
                    backup.setManuscriptName("Imported Backup");
                }
            }

            if (backup.getBackupCreationDate() == null) {
                backup.setBackupCreationDate(new Date());
            }

            if (backup.getOwnerName() == null) {
                if (currentUser != null && currentUser.getLogin() != null) {
                    backup.setOwnerName(currentUser.getLogin());
                } else if (manuscript.getOwner() != null) {
                    backup.setOwnerName(manuscript.getOwner().getLogin());
                }
            }

            if (backup.getTotalMessagesCount() <= 0 && hasMessages) {
                backup.setTotalMessagesCount(countMessages(innerBackup.getAsJsonArray("messages")));
            }

            if (source.isArchive()) {
                // the resources of the archive become the user's resources, the backup then uses those
                Set<String> others = otherResources(innerBackup, uuid -> source.images().containsKey(uuid) || isOwnResource(uuid));
                BackupImages.remap(innerBackup, adopting(source));
                UnaryOperator<String> adopting = adopting(source);
                Map<String, String> adopted = new HashMap<>();
                others.forEach(uuid -> {
                    String own = adopting.apply(uuid);
                    if (own != null && !own.equals(uuid)) {
                        adopted.put(uuid, own);
                    }
                });
                BackupResources.replace(innerBackup, adopted);
            }
            backup.setImageCount(resourceUuids(innerBackup, this::isOwnResource).size());

            backup.setLoaded(true);

            File storedFile = createBackupFileHandle(folder, backup.getBackupCreationDate());
            FileUtils.writeStringToFile(storedFile, gson.toJson(backup), StandardCharsets.UTF_8);
            backup.setFile(storedFile.getAbsolutePath());

            return backup;
        }
    }

    @Override
    public void deleteBackup(ManuscriptBackup backup) throws Exception {
        if (backup == null || backup.getFile() == null) {
            return;
        }

        File file = new File(backup.getFile());
        if (file.exists()) {
            file.delete();
        }
    }

    @Override
    public Manuscript restoreAsNewManuscript(byte[] backupData, String newName, Map<String, LorebookDecision> lorebookDecisions) throws Exception {
        return withTempFile(backupData, file -> restoreAsNewManuscript(file, newName, lorebookDecisions));
    }

    @Override
    public Manuscript restoreAsNewManuscript(File backupFile, String newName, Map<String, LorebookDecision> lorebookDecisions) throws Exception {
        try (BackupSource source = openSource(backupFile)) {
            JsonObject backupObj = innerOf(source.root());

            // every use of a resource gets a resource of its own, they are not shared by the books
            Set<String> others = otherResources(backupObj, uuid -> source.images().containsKey(uuid) || isOwnResource(uuid));
            BackupImages.remap(backupObj, uuid -> {
                try {
                    BundledImage bundled = source.images().get(uuid);
                    if (bundled != null) {
                        return storeBundled(source, bundled);
                    }
                    return copyOwnResource(uuid);
                } catch (Exception e) {
                    log.warn("Image {} of the backup can't be restored, leaving it out", uuid, e);
                    return null;
                }
            });
            Map<String, String> restoredOthers = new HashMap<>();
            for (String uuid : others) {
                try {
                    BundledImage bundled = source.images().get(uuid);
                    String own = bundled != null ? storeBundled(source, bundled) : copyOwnResource(uuid);
                    if (own != null) {
                        restoredOthers.put(uuid, own);
                    }
                } catch (Exception e) {
                    log.warn("Resource {} of the backup can't be restored, the reference stays as it is", uuid, e);
                }
            }
            BackupResources.replace(backupObj, restoredOthers);
            return createFromBackup(backupObj, newName, lorebookDecisions, MissingHistory.FIRST_VERSION);
        }
    }

    @Override
    public Manuscript cloneBackup(ManuscriptBackup backup, String newName, Map<String, LorebookDecision> lorebookDecisions) throws Exception {
        return cloneBackup(backup, newName, lorebookDecisions, false);
    }

    @Override
    public Manuscript cloneBackup(ManuscriptBackup backup, String newName, Map<String, LorebookDecision> lorebookDecisions, boolean withImages) throws Exception {
        if (backup == null) {
            throw new IllegalArgumentException(loc.getValue(M_L.ERROR_BACKUP_NULL));
        }

        ensureLoaded(backup);

        JsonObject backupObj = innerOf(backup.getBackup());
        if (backupObj != null && !resourceUuids(backupObj, this::isOwnResource).isEmpty()) {
            // the loaded backup is kept by the caller, the resources are changed in a copy
            backupObj = backupObj.deepCopy();
            Set<String> others = otherResources(backupObj, this::isOwnResource);
            BackupImages.remap(backupObj, uuid -> {
                if (!withImages) {
                    return null;
                }
                try {
                    return copyOwnResource(uuid);
                } catch (Exception e) {
                    log.warn("Image {} of the backup can't be cloned, leaving it out", uuid, e);
                    return null;
                }
            });
            // what the other data points to is copied too, or left pointing at nothing (an extension finds the resource gone and treats it as not made)
            Map<String, String> copies = new HashMap<>();
            if (withImages) {
                for (String uuid : others) {
                    try {
                        String own = copyOwnResource(uuid);
                        if (own != null) {
                            copies.put(uuid, own);
                        }
                    } catch (Exception e) {
                        log.warn("Resource {} of the backup can't be cloned, the reference stays as it is", uuid, e);
                    }
                }
            }
            BackupResources.replace(backupObj, copies);
        }
        return createFromBackup(backupObj, newName, lorebookDecisions, MissingHistory.FIRST_VERSION);
    }

    @Override
    public Manuscript cloneManuscript(Manuscript source, String newName, boolean onlyCurrentBranch) throws Exception {
        // the copy lies next to the original (and inherits from the same folders)
        Manuscript stored = source == null || source.getUuid() == null ? null : manuscriptService.findForUser(source.getUuid());
        return cloneManuscript(source, newName, onlyCurrentBranch, stored == null ? null : stored.getFolder());
    }

    @Override
    public Manuscript cloneManuscript(Manuscript source, String newName, boolean onlyCurrentBranch, Folder folder) throws Exception {
        Manuscript stored = source == null || source.getUuid() == null ? null : manuscriptService.findForUser(source.getUuid());
        if (stored == null || stored.isDeleted() || stored.isAgentic()) {
            throw new IllegalArgumentException("The manuscript does not exist");
        }
        if (StringUtils.isBlank(newName)) {
            throw new IllegalArgumentException("The name can't be empty");
        }
        JsonObject backupObj = manuscriptService.createBackup(stored);
        backupObj.addProperty("published", false);
        BackupPages.write(backupObj, pageService.exportNamespace(stored.getUuid()));
        if (onlyCurrentBranch) {
            keepCurrentBranch(backupObj);
        }
        // every part gets its own copy of its images, one that can't be copied is left out
        Set<String> others = otherResources(backupObj, this::isOwnResource);
        BackupImages.remap(backupObj, uuid -> {
            try {
                return copyOwnResource(uuid);
            } catch (Exception e) {
                log.warn("Image {} of the book can't be cloned, leaving it out", uuid, e);
                return null;
            }
        });
        // and of the other resources its data points to (the audio of an audiobook, a file of an extension)
        Map<String, String> copies = new HashMap<>();
        for (String uuid : others) {
            try {
                String own = copyOwnResource(uuid);
                if (own != null) {
                    copies.put(uuid, own);
                }
            } catch (Exception e) {
                log.warn("Resource {} of the book can't be cloned, the reference stays as it is", uuid, e);
            }
        }
        BackupResources.replace(backupObj, copies);
        // the lorebook of the backup is linked by cloneFromBackup, not imported
        Manuscript clone = createFromBackup(backupObj, newName, null, MissingHistory.DUPLICATE);
        if (folder != null) {
            manuscriptService.moveToFolder(List.of(clone), folder);
            clone = manuscriptService.find(clone.getId());
        }
        return clone;
    }

    /**
     * Drops the parts that are not on the path from the first part to the active leaf; without an active leaf all the
     * parts are kept.
     */
    private void keepCurrentBranch(JsonObject backupObj) {
        if (!backupObj.has("activeLeafUuid") || backupObj.get("activeLeafUuid").isJsonNull()
                || !backupObj.has("messages") || !backupObj.get("messages").isJsonArray()) {
            return;
        }
        Map<String, JsonObject> byUuid = new HashMap<>();
        for (JsonElement element : backupObj.getAsJsonArray("messages")) {
            JsonObject message = element.getAsJsonObject();
            byUuid.put(message.get("uuid").getAsString(), message);
        }
        Set<String> path = new HashSet<>();
        for (JsonObject current = byUuid.get(backupObj.get("activeLeafUuid").getAsString()); current != null; ) {
            if (!path.add(current.get("uuid").getAsString())) {
                break;
            }
            current = current.has("parentUuid") && !current.get("parentUuid").isJsonNull()
                    ? byUuid.get(current.get("parentUuid").getAsString()) : null;
        }
        if (path.isEmpty()) {
            return;
        }
        JsonArray kept = new JsonArray();
        for (JsonElement element : backupObj.getAsJsonArray("messages")) {
            if (path.contains(element.getAsJsonObject().get("uuid").getAsString())) {
                kept.add(element);
            }
        }
        backupObj.add("messages", kept);
    }

    private Manuscript createFromBackup(JsonObject backupObj, String newName, Map<String, LorebookDecision> lorebookDecisions,
                                        MissingHistory missingHistory) throws Exception {
        Map<String, Lorebook> lorebooks = importLorebooks(backupObj, lorebookDecisions);
        Manuscript manuscript = manuscriptService.cloneFromBackup(backupObj, null, missingHistory);
        manuscript = linkLorebook(manuscript, backupObj, lorebooks, null);
        BackupPages.restore(backupObj, manuscript, pageService);
        if (StringUtils.isNotBlank(newName)) {
            manuscript.setName(newName.trim());
            manuscript = manuscriptService.save(manuscript);
        }
        linkImages(manuscript);
        // the folder the book was in when the backup was taken, see BackupFolders
        Folder folder = BackupFolders.resolve(backupObj, folderService);
        if (folder != null) {
            manuscriptService.moveToFolder(List.of(manuscript), folder);
            manuscript = manuscriptService.find(manuscript.getId());
        }
        return manuscript;
    }

    @Override
    public List<LorebookImportCandidate> analyzeLorebooks(ManuscriptBackup backup) throws Exception {
        ensureLoaded(backup);
        return analyzeLorebooks(innerOf(backup.getBackup()));
    }

    @Override
    public List<LorebookImportCandidate> analyzeLorebooks(File backupFile) throws Exception {
        try (BackupSource source = openSource(backupFile)) {
            return analyzeLorebooks(innerOf(source.root()));
        }
    }

    @Override
    public List<LorebookImportCandidate> analyzeLorebooks(byte[] backupData) throws Exception {
        return withTempFile(backupData, this::analyzeLorebooks);
    }

    private List<LorebookImportCandidate> analyzeLorebooks(JsonObject backupObj) throws Exception {
        if (backupObj == null || !backupObj.has("lorebooks") || !backupObj.get("lorebooks").isJsonArray()) {
            return Collections.emptyList();
        }
        return lorebookService.analyzeImport(backupObj.getAsJsonArray("lorebooks"), getRootLorebookUuid(backupObj));
    }

    /**
     * Imports or links lorebooks stored in backup, old backups without lorebooks or missing decisions import nothing.
     */
    private Map<String, Lorebook> importLorebooks(JsonObject backupObj, Map<String, LorebookDecision> decisions) throws Exception {
        if (decisions == null || backupObj == null || !backupObj.has("lorebooks") || !backupObj.get("lorebooks").isJsonArray()) {
            return null;
        }
        return lorebookService.importLorebooks(backupObj.getAsJsonArray("lorebooks"), decisions);
    }

    /**
     * Manuscript restore links lorebook only by uuid, when backup carries lorebooks the resolved root wins.
     */
    private Manuscript linkLorebook(Manuscript manuscript, JsonObject backupObj, Map<String, Lorebook> lorebooks, Lorebook fallback) throws Exception {
        if (lorebooks == null) {
            return manuscript;
        }
        Lorebook root = lorebooks.get(getRootLorebookUuid(backupObj));
        Manuscript m = manuscriptService.find(manuscript);
        m.setLorebook(root != null ? root : fallback);
        return manuscriptService.save(m);
    }

    private String getRootLorebookUuid(JsonObject backupObj) {
        if (backupObj.has("lorebook") && backupObj.get("lorebook").isJsonObject()) {
            JsonObject lbObj = backupObj.getAsJsonObject("lorebook");
            if (lbObj.has("uuid") && !lbObj.get("uuid").isJsonNull()) {
                return lbObj.get("uuid").getAsString();
            }
        }
        return null;
    }

    // ------------------------------------------------------------------------------------------------------------
    // backup files: JSON, or ZIP with the images
    // ------------------------------------------------------------------------------------------------------------

    /**
     * An image in the archive.
     *
     * @param entry name of the entry of the archive with the file
     * @param hash  hash of the content, as the resource of the exporting user had it
     * @param path  the path of an external file, which is not in the archive (the entry is null); null for the others
     */
    private record BundledImage(String uuid, String entry, String name, String hash, String mimeType, JsonObject attributes, String path, long size) {
    }

    /**
     * A backup file that is open, {@code zip} is null for a plain JSON.
     *
     * @param root   JSON of the backup, the whole stored file with the header or only the backup
     * @param images the images of the archive by the uuid of their resource when the backup was exported
     */
    private record BackupSource(JsonObject root, ZipFile zip, Map<String, BundledImage> images) implements Closeable {

        boolean isArchive() {
            return zip != null;
        }

        @Override
        public void close() throws IOException {
            if (zip != null) {
                zip.close();
            }
        }
    }

    private interface FileAction<T> {
        T run(File file) throws Exception;
    }

    private <T> T withTempFile(byte[] data, FileAction<T> action) throws Exception {
        if (data == null || data.length == 0) {
            throw new IllegalArgumentException(loc.getValue(M_L.ERROR_BACKUP_DATA_EMPTY));
        }
        File file = Files.createTempFile("marginalia-backup-", ".json").toFile();
        try {
            Files.write(file.toPath(), data);
            return action.run(file);
        } finally {
            FileUtils.deleteQuietly(file);
        }
    }

    private static boolean isZip(File file) throws IOException {
        try (InputStream in = Files.newInputStream(file.toPath())) {
            byte[] head = in.readNBytes(4);
            return head.length == 4 && head[0] == 'P' && head[1] == 'K' && head[2] == 3 && head[3] == 4;
        }
    }

    private BackupSource openSource(File file) throws Exception {
        if (file == null || !file.isFile() || file.length() == 0) {
            throw new IllegalArgumentException(loc.getValue(M_L.ERROR_BACKUP_DATA_EMPTY));
        }
        if (!isZip(file)) {
            try (InputStream in = Files.newInputStream(file.toPath())) {
                return new BackupSource(parseObject(in), null, Map.of());
            }
        }

        ZipFile zip;
        try {
            zip = new ZipFile(file);
        } catch (IOException e) {
            throw new IllegalArgumentException(loc.getValue(M_L.ERROR_BACKUP_INVALID_JSON), e);
        }
        try {
            ZipEntry entry = zip.getEntry(ARCHIVE_BACKUP);
            if (entry == null) {
                throw new IllegalArgumentException(loc.getValue(M_L.ERROR_BACKUP_MISSING_CONTENT));
            }
            JsonObject root;
            try (InputStream in = zip.getInputStream(entry)) {
                root = parseObject(in);
            }
            return new BackupSource(root, zip, readImages(zip));
        } catch (Exception e) {
            zip.close();
            throw e;
        }
    }

    private JsonObject parseObject(InputStream in) throws IOException {
        JsonElement element;
        try (Reader reader = new InputStreamReader(in, StandardCharsets.UTF_8)) {
            element = JsonParser.parseReader(reader);
        } catch (JsonParseException e) {
            throw new IllegalArgumentException(loc.getValue(M_L.ERROR_BACKUP_INVALID_JSON), e);
        }
        if (!element.isJsonObject()) {
            throw new IllegalArgumentException(loc.getValue(M_L.ERROR_BACKUP_INVALID_ROOT_OBJECT));
        }
        return element.getAsJsonObject();
    }

    private Map<String, BundledImage> readImages(ZipFile zip) throws IOException {
        ZipEntry entry = zip.getEntry(ARCHIVE_RESOURCES);
        if (entry == null) {
            return Map.of();
        }
        Map<String, BundledImage> images = new HashMap<>();
        try (InputStream in = zip.getInputStream(entry)) {
            JsonObject manifest = parseObject(in);
            if (manifest.has("resources") && manifest.get("resources").isJsonArray()) {
                for (JsonElement element : manifest.getAsJsonArray("resources")) {
                    if (!element.isJsonObject()) {
                        continue;
                    }
                    JsonObject image = element.getAsJsonObject();
                    String uuid = string(image, "uuid");
                    String name = string(image, "entry");
                    JsonObject attributes = image.has("attributes") && image.get("attributes").isJsonObject() ? image.getAsJsonObject("attributes") : null;
                    String path = string(image, "externalPath");
                    if (uuid != null && path != null) {
                        images.put(uuid, new BundledImage(uuid, null, string(image, "name"), null, string(image, "mimeType"), attributes, path,
                                image.has("size") ? image.get("size").getAsLong() : 0));
                        continue;
                    }
                    // only the images of the archive are read, whatever the entry names say
                    if (uuid != null && name != null && name.startsWith("resources/") && zip.getEntry(name) != null) {
                        images.put(uuid, new BundledImage(uuid, name, string(image, "name"), string(image, "hash"), string(image, "mimeType"),
                                attributes, null, 0));
                    }
                }
            }
        }
        return images;
    }

    private static String string(JsonObject object, String key) {
        return object.has(key) && object.get(key).isJsonPrimitive() ? object.get(key).getAsString() : null;
    }

    /**
     * @return the backup itself, a stored backup file has it inside of the header
     */
    private static JsonObject innerOf(JsonObject root) {
        if (root != null && root.has("backup") && root.get("backup").isJsonObject()) {
            return root.getAsJsonObject("backup");
        }
        return root;
    }

    // ------------------------------------------------------------------------------------------------------------
    // images of the parts
    // ------------------------------------------------------------------------------------------------------------

    /**
     * Resolves the images of an imported backup to the resources of the user: an image of the archive is added, unless
     * the user has the same one, an image that is not in the archive stays if the user has it. Anything else is left out.
     */
    private UnaryOperator<String> adopting(BackupSource source) {
        Map<String, String> done = new HashMap<>();
        return uuid -> {
            if (!done.containsKey(uuid)) {
                done.put(uuid, adopt(source, uuid));
            }
            return done.get(uuid);
        };
    }

    private String adopt(BackupSource source, String uuid) {
        try {
            Resource own = resourceService.findForUser(uuid);
            BundledImage bundled = source.images().get(uuid);
            if (bundled == null) {
                return own != null ? uuid : null;
            }
            if (own != null && bundled.path() != null && own.isExternal() && bundled.path().equals(own.getPath())) {
                return uuid;
            }
            if (own != null && bundled.hash() != null && bundled.hash().equals(own.getHash())) {
                return uuid;
            }
            return storeBundled(source, bundled);
        } catch (Exception e) {
            log.warn("Image {} of the backup can't be imported, leaving it out", uuid, e);
            return null;
        }
    }

    /**
     * Stores an image of the archive as a new resource. The file is stored only if the user doesn't have one with the same
     * content, otherwise the resource uses that one.
     *
     * @return uuid of the resource, null if the image is not usable
     */
    private String storeBundled(BackupSource source, BundledImage bundled) throws Exception {
        if (bundled.path() != null) {
            // the reference is kept whether the file is available here or not
            try {
                Resource reference = storageLocationService.addReference(bundled.path(), bundled.name(), bundled.mimeType(), bundled.size());
                return resourceService.withAttributes(reference, bundled.attributes()).getUuid();
            } catch (IllegalArgumentException e) {
                log.warn("The external file {} of the archive is not usable", bundled.uuid(), e);
                return null;
            }
        }
        ZipEntry entry = source.zip().getEntry(bundled.entry());
        if (entry == null) {
            return null;
        }
        boolean image = bundled.mimeType() == null || bundled.mimeType().startsWith("image/");
        // an image is held to the size of an image of ours, any other file to the limit of a resource of the archive; a bigger file is not read to the end
        int limit = image ? ResourceService.MAX_IMAGE_BYTES : MAX_ARCHIVED_RESOURCE_BYTES;
        byte[] data;
        try (InputStream in = source.zip().getInputStream(entry)) {
            data = in.readNBytes(limit + 1);
        }
        if (data.length > limit) {
            return null;
        }
        String name = StringUtils.defaultIfBlank(bundled.name(), bundled.entry());
        try {
            Resource stored = image ? resourceService.uploadImage(name, data) : resourceService.upload(name, data, bundled.mimeType());
            return resourceService.withAttributes(stored, bundled.attributes()).getUuid();
        } catch (IllegalArgumentException e) {
            log.warn("Resource {} of the archive is not usable", bundled.uuid(), e);
            return null;
        }
    }

    /**
     * @return uuid of a new resource for the file of the user's resource, null if the user doesn't have it (any more); an external file may be
     * unavailable now, the copy refers to it all the same
     */
    private String copyOwnResource(String uuid) throws Exception {
        Resource own = resourceService.findForUser(uuid);
        if (own == null || !own.isExternal() && !resourceService.getResourceFile(own).isFile()) {
            return null;
        }
        return resourceService.copy(own).getUuid();
    }

    /** Whether the uuid is the uuid of a resource of the user. */
    private boolean isOwnResource(String uuid) {
        try {
            return resourceService.findForUser(uuid) != null;
        } catch (Exception e) {
            return false;
        }
    }

    /** The resources the backup points to besides the images of the parts: what the data of the book and of the parts names. */
    private Set<String> otherResources(JsonObject backup, java.util.function.Predicate<String> isResource) {
        Set<String> others = BackupResources.collect(backup, isResource);
        others.removeAll(BackupImages.collect(backup));
        return others;
    }

    /** All the resources the backup points to: the images of the parts and what the data of the book and of the parts names. */
    private Set<String> resourceUuids(JsonObject backup, java.util.function.Predicate<String> isResource) {
        Set<String> all = new java.util.LinkedHashSet<>(BackupImages.collect(backup));
        all.addAll(BackupResources.collect(backup, isResource));
        return all;
    }

    /**
     * Notes in the resources of the images that the new parts of the book use them. A resource that is used by a part
     * that exists is left as it is.
     */
    private void linkImages(Manuscript manuscript) throws Exception {
        linkOtherResources(manuscript);
        for (ChatMessage message : chatMessageService.getAllMessages(manuscript)) {
            for (ImageAttachment image : message.getImages()) {
                Resource resource = resourceService.findImage(image.resource());
                if (resource == null) {
                    continue;
                }
                ResourceService.ResourceLink link = resourceService.describeLink(resource);
                if (link == null || !link.present()) {
                    resourceService.link(resource, ChatMessage.class, message.getId());
                }
            }
        }
    }

    /**
     * Notes in the resources that the data of the new parts (and of the book) names that they are used by them, as the extension that made them did
     * ({@code ResourceService.link}); a resource that is linked to an object that exists is left as it is.
     */
    private void linkOtherResources(Manuscript manuscript) throws Exception {
        for (ChatMessage message : chatMessageService.getAllMessages(manuscript)) {
            linkNamed(message.getAttributes() == null ? null : message.getAttributes().toString(), ChatMessage.class, message.getId());
        }
        linkNamed(manuscript.getAttributes() == null ? null : manuscript.getAttributes().toString(), Manuscript.class, manuscript.getId());
    }

    private void linkNamed(String data, Class<?> owner, Long id) throws Exception {
        for (String uuid : BackupResources.uuidsIn(data)) {
            Resource resource = resourceService.findForUser(uuid);
            if (resource == null) {
                continue;
            }
            ResourceService.ResourceLink link = resourceService.describeLink(resource);
            if (link == null || !link.present()) {
                resourceService.link(resource, owner, id);
            }
        }
    }

    @Override
    public BackupExport exportBackup(ManuscriptBackup backup, boolean withImages, boolean includeInherited, Runnable imagePacked) throws Exception {
        if (backup == null || backup.getFile() == null || !new File(backup.getFile()).isFile()) {
            throw new IllegalArgumentException(loc.getValue(M_L.ERROR_BACKUP_NULL));
        }
        File stored = new File(backup.getFile());
        String name = StringUtils.isBlank(backup.getManuscriptName()) ? "manuscript" : backup.getManuscriptName();
        String base = name.replaceAll("[^a-zA-Z0-9.-]", "_") + "_backup";

        File file = Files.createTempFile("marginalia-backup-", withImages ? ".zip" : ".json").toFile();
        file.deleteOnExit();
        try {
            if (!withImages) {
                try (OutputStream out = new BufferedOutputStream(Files.newOutputStream(file.toPath()))) {
                    writeExported(stored, includeInherited, out);
                }
                return new BackupExport(file, base + ".json", "application/json", 0, 0);
            }

            ensureLoaded(backup);
            Set<String> uuids = resourceUuids(backup.getBackup(), this::isOwnResource);
            JsonArray manifest = new JsonArray();
            int missing = 0;
            int external = 0;
            try (ZipOutputStream zip = new ZipOutputStream(new BufferedOutputStream(Files.newOutputStream(file.toPath())))) {
                // the stored file without the folder, the images are streamed one by one from their folder
                zip.putNextEntry(new ZipEntry(ARCHIVE_BACKUP));
                writeExported(stored, includeInherited, zip);
                zip.closeEntry();

                for (String uuid : uuids) {
                    Resource resource = resourceService.findForUser(uuid);
                    boolean reference = resource != null && resource.isExternal();
                    File image = resource == null || reference ? null : resourceService.getResourceFile(resource);
                    if (reference) {
                        // too big for the archive, and only its path means something to this installation
                        external++;
                        manifest.add(manifestItem(uuid, "externalPath", resource.getPath(), resource));
                    } else if (image == null || !image.isFile()) {
                        missing++;
                    } else {
                        String entry = "resources/" + (manifest.size() + 1) + "." + FilenameUtils.getExtension(resource.getPath());
                        zip.putNextEntry(new ZipEntry(entry));
                        Files.copy(image.toPath(), zip);
                        zip.closeEntry();

                        manifest.add(manifestItem(uuid, "entry", entry, resource));
                    }
                    if (imagePacked != null) {
                        imagePacked.run();
                    }
                }

                JsonObject resources = new JsonObject();
                resources.addProperty("version", 1);
                resources.add("resources", manifest);
                zip.putNextEntry(new ZipEntry(ARCHIVE_RESOURCES));
                zip.write(gson.toJson(resources).getBytes(StandardCharsets.UTF_8));
                zip.closeEntry();
            }
            return new BackupExport(file, base + ".zip", "application/zip", missing, external);
        } catch (Exception e) {
            FileUtils.deleteQuietly(file);
            throw e;
        }
    }

    /** The resource in the manifest of the archive, with where its file is. */
    private static JsonObject manifestItem(String uuid, String whereKey, String where, Resource resource) {
        JsonObject item = new JsonObject();
        item.addProperty("uuid", uuid);
        item.addProperty(whereKey, where);
        item.addProperty("name", resource.getOriginalName());
        item.addProperty("mimeType", resource.getMimeType());
        item.addProperty("hash", resource.getHash());
        item.addProperty("size", resource.getSize());
        // the data of the extensions about the file
        if (!resource.getAttributes().isEmpty()) {
            item.add("attributes", resource.getAttributes());
        }
        return item;
    }

    /**
     * The stored backup as it leaves the installation, see {@link BackupInheritance}; the stream is left open.
     */
    private void writeExported(File stored, boolean includeInherited, OutputStream out) throws Exception {
        JsonObject root;
        try (Reader reader = Files.newBufferedReader(stored.toPath(), StandardCharsets.UTF_8)) {
            root = JsonParser.parseReader(reader).getAsJsonObject();
        }
        BackupInheritance.prepare(innerOf(root), includeInherited ? settingService.getOrCreate(UserSetting.class) : null,
                inheritedSettingRegistry, includeInherited);
        Writer writer = new OutputStreamWriter(out, StandardCharsets.UTF_8);
        gson.toJson(root, writer);
        writer.flush();
    }

    @Override
    public String serializeBackup(ManuscriptBackup backup) throws Exception {
        if (backup != null) {
            ensureLoaded(backup);
        }
        return gson.toJson(backup);
    }

    @Override
    public ManuscriptBackup loadBackup(ManuscriptBackup b) throws Exception {
        ensureLoaded(b);
        return b;
    }

    /**
     * Lazy-loads the full backup JsonObject from disk if it hasn't been loaded yet.
     */
    private void ensureLoaded(ManuscriptBackup backup) throws Exception {
        if (backup == null || backup.isLoaded() || backup.getBackup() != null) {
            return;
        }

        if (backup.getFile() == null) {
            return;
        }

        File file = new File(backup.getFile());
        if (!file.exists()) {
            return;
        }

        try (Reader reader = Files.newBufferedReader(file.toPath(), StandardCharsets.UTF_8)) {
            JsonObject rootObj = JsonParser.parseReader(reader).getAsJsonObject();
            if (rootObj.has("backup") && rootObj.get("backup").isJsonObject()) {
                backup.setBackup(rootObj.getAsJsonObject("backup"));
            } else {
                backup.setBackup(rootObj);
            }
            backup.setLoaded(true);
        }
    }

    /**
     * Streams only metadata fields from JSON file, skipping the heavy 'backup' tree using JsonReader.skipValue().
     */
    private ManuscriptBackup parseMetadataOnly(File file) {
        try (InputStream is = Files.newInputStream(file.toPath());
             InputStreamReader isr = new InputStreamReader(is, StandardCharsets.UTF_8);
             JsonReader reader = new JsonReader(isr)) {

            ManuscriptBackup backup = new ManuscriptBackup();
            backup.setFile(file.getAbsolutePath());
            backup.setLoaded(false);

            reader.beginObject();
            while (reader.hasNext()) {
                String name = reader.nextName();
                switch (name) {
                    case "manuscriptName":
                        if (reader.peek() != JsonToken.NULL) {
                            backup.setManuscriptName(reader.nextString());
                        } else {
                            reader.nextNull();
                        }
                        break;
                    case "ownerName":
                        if (reader.peek() != JsonToken.NULL) {
                            backup.setOwnerName(reader.nextString());
                        } else {
                            reader.nextNull();
                        }
                        break;
                    case "totalMessagesCount":
                        if (reader.peek() != JsonToken.NULL) {
                            backup.setTotalMessagesCount(reader.nextInt());
                        } else {
                            reader.nextNull();
                        }
                        break;
                    case "imageCount":
                        if (reader.peek() != JsonToken.NULL) {
                            backup.setImageCount(reader.nextInt());
                        } else {
                            reader.nextNull();
                        }
                        break;
                    case "backupCreationDate":
                        if (reader.peek() != JsonToken.NULL) {
                            backup.setBackupCreationDate(gson.fromJson(reader, Date.class));
                        } else {
                            reader.nextNull();
                        }
                        break;
                    case "backup":
                        reader.skipValue(); // Fast-forwards stream past huge subtree with 0 allocations
                        break;
                    default:
                        reader.skipValue();
                        break;
                }
            }
            reader.endObject();
            return backup;
        } catch (Exception e) {
            // Skip corrupt or unparseable files
            return null;
        }
    }

    private synchronized File getManuscriptBackupFolder(Manuscript manuscript) {
        if (manuscript == null || manuscript.getUuid() == null) {
            throw new IllegalArgumentException(loc.getValue(M_L.ERROR_MANUSCRIPT_UUID_NULL));
        }

        File dataFolder = configuration.getUserDataFolder(currentUser);
        File backupFolder = new File(dataFolder, "backups");
        File manuscriptBackupFolder = new File(backupFolder, "manuscripts");
        File specificManuscriptFolder = new File(manuscriptBackupFolder, manuscript.getUuid());

        if (!specificManuscriptFolder.exists()) {
            specificManuscriptFolder.mkdirs();
        }

        return specificManuscriptFolder;
    }

    private File createBackupFileHandle(File folder, Date creationDate) {
        long timestamp = creationDate != null ? creationDate.getTime() : System.currentTimeMillis();
        File backupFile = new File(folder, timestamp + ".json");
        if (backupFile.exists()) {
            backupFile = new File(folder, timestamp + "_" + System.nanoTime() + ".json");
        }
        return backupFile;
    }

    private int countMessages(JsonArray messagesArray) {
        if (messagesArray == null) {
            return 0;
        }
        int count = 0;
        for (JsonElement elem : messagesArray) {
            if (elem.isJsonObject()) {
                count++;
                JsonObject obj = elem.getAsJsonObject();
                if (obj.has("children") && obj.get("children").isJsonArray()) {
                    count += countMessages(obj.getAsJsonArray("children"));
                }
            }
        }
        return count;
    }
}