package com.github.enerccio.marginalia.backup;

import com.github.enerccio.llm.commons.domain.model.impl.Resource;
import com.github.enerccio.llm.commons.domain.security.model.User;
import com.github.enerccio.llm.commons.domain.service.ResourceService;
import com.github.enerccio.llm.commons.domain.service.StorageLocationService;
import com.github.enerccio.llm.commons.domain.service.StorageLocationService.Mode;
import com.github.enerccio.llm.commons.domain.service.StorageLocationService.StorageLocation;
import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.BackupService.BackupExport;
import com.github.enerccio.marginalia.domain.service.BackupService.ManuscriptBackup;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.apache.commons.io.FileUtils;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The external files (in a storage location) of a book: the archive has only their references, which find the files again on this
 * installation and are unavailable elsewhere, and copies of the book share the files.
 */
class BackupExternalFilesTest extends BackupTestBase {

    private static final String CONTENT = "a big video";

    @Autowired
    private ResourceService resourceService;

    @Autowired
    private StorageLocationService locations;

    @TempDir
    Path disk;

    private final List<File> temp = new ArrayList<>();
    private User admin;
    private User owner;
    private StorageLocation location;
    private Manuscript original;
    private Resource video;

    @BeforeEach
    void createBookWithVideo() throws Exception {
        owner = createUser();
        admin = loginAdmin();
        location = locations.save(new StorageLocation(null, uniqueName("videos"), disk.toString(), Mode.MANAGED, List.of(owner.getUuid())));
        loginAs(owner);
        original = story(manuscript("Filmed", ai(uniqueName("ai")), protocol(uniqueName("protocol")), null));
        ChatMessage part = messageByResponse(original, "chapter 1");
        video = locations.store(location.id(), new ByteArrayInputStream(CONTENT.getBytes(StandardCharsets.UTF_8)), "clip.mp4", "video/mp4",
                ChatMessage.class, part.getId());
        video.getAttributes().addProperty("storyboard", "shot 1");
        video = resourceService.save(video);
        JsonObject data = new JsonObject();
        data.addProperty("video", video.getUuid());
        part.getAttributes().add("storyboard", data);
        chatMessageService.save(part);
    }

    @AfterEach
    void cleanUp() throws Exception {
        temp.forEach(FileUtils::deleteQuietly);
        loginAs(admin);
        locations.delete(location.id());
    }

    private File export() throws Exception {
        AtomicInteger progress = new AtomicInteger();
        BackupExport export = backupService.exportBackup(backupService.takeBackup(original), true, progress::incrementAndGet);
        temp.add(export.file());
        assertThat(export.externalFiles()).isEqualTo(1);
        assertThat(export.missingImages()).isZero();
        assertThat(progress).hasValue(1);
        return export.file();
    }

    private Resource videoOf(Manuscript book) throws Exception {
        String uuid = messageByResponse(book, "chapter 1").getAttributes().getAsJsonObject("storyboard").get("video").getAsString();
        return resourceService.findForUser(uuid);
    }

    private void unmount() throws Exception {
        Files.move(disk.resolve(StorageLocationService.MARKER), disk.resolve("away"));
    }

    @Test
    void theArchiveHasTheReferenceOnly() throws Exception {
        try (ZipFile zip = new ZipFile(export())) {
            assertThat(zip.stream().map(ZipEntry::getName)).containsExactlyInAnyOrder("backup.json", "resources.json");
            JsonObject item = JsonParser.parseReader(new InputStreamReader(zip.getInputStream(zip.getEntry("resources.json")))).getAsJsonObject()
                    .getAsJsonArray("resources").get(0).getAsJsonObject();
            assertThat(item.get("externalPath").getAsString()).isEqualTo(video.getPath());
            assertThat(item.has("entry")).isFalse();
        }
    }

    @Test
    void anExternalFileThatIsNotAvailableIsStillAReference() throws Exception {
        unmount();
        export();
    }

    @Test
    void theRestoredBookFindsTheFileEvenWhenTheResourceIsGone() throws Exception {
        File archive = export();
        resourceService.softDelete(List.of(video.getUuid()));
        assertThat(resourceService.findForUser(video.getUuid())).isNull();

        Manuscript restored = backupService.restoreAsNewManuscript(archive, "Restored", Map.of());

        Resource own = videoOf(restored);
        assertThat(own.getUuid()).isNotEqualTo(video.getUuid());
        assertThat(own.isExternal()).isTrue();
        assertThat(own.getMimeType()).isEqualTo("video/mp4");
        assertThat(own.getOriginalName()).isEqualTo("clip.mp4");
        assertThat(own.getSize()).isEqualTo(CONTENT.length());
        assertThat(own.getAttributes().get("storyboard").getAsString()).isEqualTo("shot 1");
        assertThat(own.getObjectId()).isEqualTo(messageByResponse(restored, "chapter 1").getId());
        assertThat(resourceService.getResourceFile(own)).hasContent(CONTENT);
    }

    @Test
    void anImportIntoTheBookKeepsItsOwnResource() throws Exception {
        ManuscriptBackup imported = backupService.importBackup(original, export());

        Manuscript applied = backupService.applyBackup(original, imported, false, Map.of());

        assertThat(videoOf(applied).getUuid()).isEqualTo(video.getUuid());
        assertThat(resourceService.getResourceFile(videoOf(applied))).hasContent(CONTENT);
    }

    @Test
    void elsewhereTheBookIsRestoredAndTheFileIsUnavailable() throws Exception {
        File archive = export();
        // somebody else has neither the location nor the file
        loginAs(createUser());

        Manuscript restored = backupService.restoreAsNewManuscript(archive, "Restored", Map.of());

        Resource reference = videoOf(restored);
        assertThat(reference.isExternal()).isTrue();
        assertThat(locations.isAvailable(reference)).isFalse();
        assertThat(resourceService.getResourceFile(reference)).doesNotExist();
        // and the reference survives another way through an archive
        BackupExport again = backupService.exportBackup(backupService.takeBackup(restored), true, null);
        temp.add(again.file());
        assertThat(again.externalFiles()).isEqualTo(1);
    }

    @Test
    void aClonedBookSharesTheFileAlsoWhileItIsNotMounted() throws Exception {
        unmount();
        Manuscript copy = backupService.cloneManuscript(original, "Copy", false);

        Resource own = videoOf(copy);
        assertThat(own.getUuid()).isNotEqualTo(video.getUuid());
        assertThat(own.getPath()).isEqualTo(video.getPath());
        Files.move(disk.resolve("away"), disk.resolve(StorageLocationService.MARKER));
        assertThat(resourceService.getResourceFile(own)).hasContent(CONTENT);
    }
}
