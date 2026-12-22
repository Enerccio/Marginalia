package com.github.enerccio.marginalia.workset;

import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.BackupService;
import com.github.enerccio.marginalia.domain.service.LorebookService;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Collections;
import java.util.Map;
import java.util.UUID;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/**
 * The book of the dataset as a fixture of the tests ({@code src/test/resources/workset}, see the README of this package): restored the way a user restores a backup,
 * the lorebook first (a backup only links its lorebook, by a fixed uuid).
 */
final class WorksetFixture {

    static final String BOOK = "/workset/book.zip";
    static final String LOREBOOK = "/workset/lorebook.json";

    /** The uuid of the lorebook in both files. */
    private static final String LOREBOOK_UUID = "00000000-0000-4000-8000-000000000001";

    private WorksetFixture() {
    }

    /** The archive of the book as a file ({@code deleteOnExit}), for tests that read it themselves. */
    static Path archive() throws Exception {
        Path file = Files.createTempFile("workset-book", ".zip");
        file.toFile().deleteOnExit();
        try (InputStream in = WorksetFixture.class.getResourceAsStream(BOOK)) {
            if (in == null) {
                throw new IllegalStateException("the book of the dataset is not in the test resources: " + BOOK);
            }
            Files.copy(in, file, StandardCopyOption.REPLACE_EXISTING);
        }
        return file;
    }

    /** {@link #archive()} with another uuid of the lorebook. */
    private static Path archive(String lorebookUuid) throws Exception {
        Path file = Files.createTempFile("workset-book", ".zip");
        file.toFile().deleteOnExit();
        try (ZipFile source = new ZipFile(archive().toFile()); ZipOutputStream out = new ZipOutputStream(Files.newOutputStream(file))) {
            for (ZipEntry entry : Collections.list(source.entries())) {
                byte[] data = source.getInputStream(entry).readAllBytes();
                if (entry.getName().equals("backup.json")) {
                    data = new String(data, StandardCharsets.UTF_8).replace(LOREBOOK_UUID, lorebookUuid).getBytes(StandardCharsets.UTF_8);
                }
                out.putNextEntry(new ZipEntry(entry.getName()));
                out.write(data);
                out.closeEntry();
            }
        }
        return file;
    }

    /** Imports the lorebook of the book into the account of the logged in user, under this uuid. */
    private static void importLorebook(LorebookService lorebooks, String uuid) throws Exception {
        try (InputStream in = WorksetFixture.class.getResourceAsStream(LOREBOOK)) {
            if (in == null) {
                throw new IllegalStateException("the lorebook of the dataset is not in the test resources: " + LOREBOOK);
            }
            lorebooks.importLorebook(new String(in.readAllBytes(), StandardCharsets.UTF_8).replace(LOREBOOK_UUID, uuid), "Unregistered");
        }
    }

    /**
     * Restores the book as a new one of the logged in user (the lorebook is imported first when {@code withLorebook}). The lorebook
     * gets a uuid of its own: the test classes of one JVM share a database, and an import keeps the uuid of the file only while no
     * other user has it, so the book of the second class would not find its lorebook.
     */
    static Manuscript restore(BackupService backups, LorebookService lorebooks, String name, boolean withLorebook) throws Exception {
        String lorebookUuid = UUID.randomUUID().toString();
        if (withLorebook) {
            importLorebook(lorebooks, lorebookUuid);
        }
        return backups.restoreAsNewManuscript(archive(lorebookUuid).toFile(), name, Map.of());
    }
}
