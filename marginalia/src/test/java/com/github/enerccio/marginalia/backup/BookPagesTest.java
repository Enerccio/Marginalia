package com.github.enerccio.marginalia.backup;

import com.github.enerccio.llm.commons.domain.service.CleanupService;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.model.impl.Page;
import com.github.enerccio.marginalia.domain.service.BackupService.ManuscriptBackup;
import com.github.enerccio.marginalia.domain.service.PageService;
import org.apache.commons.io.FileUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The pages of a book go with it: into its backups and copies (the links that named the book name the copy), back with a
 * restored backup, and out of the database when the cleanup purges the book.
 */
class BookPagesTest extends BackupTestBase {

    @Autowired
    private PageService pageService;

    @Autowired
    private CleanupService cleanupService;

    private Manuscript book;

    @BeforeEach
    void createBook() throws Exception {
        login();
        book = story(manuscript("With notes", ai(uniqueName("ai")), protocol(uniqueName("protocol")), lorebook(uniqueName("lore"))));
        pageService.root(book.getUuid(), "Notes");
        pageService.create(book.getUuid(), "Villain", "Wants the crown, see [[" + book.getUuid() + ":Plot]].", List.of("cast"), false);
        pageService.create(book.getUuid(), "Plot", "The [[Villain]] loses. [[global:Style]]", null, true);
    }

    @Test
    void aCopyOfTheBookHasItsOwnPages() throws Exception {
        Manuscript clone = reload(backupService.cloneManuscript(book, "Copy", false));

        assertThat(titles(clone)).containsExactly("Notes", "Plot", "Villain");
        Page villain = pageService.byTitle(clone.getUuid(), "Villain");
        assertThat(villain.getContent()).isEqualTo("Wants the crown, see [[" + clone.getUuid() + ":Plot]].");
        assertThat(villain.getTags()).containsExactly("cast");
        assertThat(villain.isAiVisible()).isFalse();
        assertThat(pageService.findRoot(clone.getUuid()).getTitle()).isEqualTo("Notes");
        assertThat(pageService.byTitle(clone.getUuid(), "Plot").getContent()).isEqualTo("The [[Villain]] loses. [[global:Style]]");
        // the original keeps its own
        assertThat(pageService.byTitle(book.getUuid(), "Villain").getUuid()).isNotEqualTo(villain.getUuid());
    }

    @Test
    void aBackupBringsThePagesBack() throws Exception {
        ManuscriptBackup backup = backupService.takeBackup(manuscriptService.find(book.getId()));
        pageService.deletePage(pageService.byTitle(book.getUuid(), "Plot"));
        pageService.create(book.getUuid(), "Later", "Written after the backup.", null, true);

        backupService.applyBackup(manuscriptService.find(book.getId()), backup, false, Map.of());
        assertThat(titles(book)).containsExactly("Notes", "Plot", "Villain");

        String json = FileUtils.readFileToString(new File(backup.getFile()), StandardCharsets.UTF_8);
        Manuscript restored = reload(backupService.restoreAsNewManuscript(json.getBytes(StandardCharsets.UTF_8), "Restored", Map.of()));
        assertThat(titles(restored)).containsExactly("Notes", "Plot", "Villain");
        assertThat(pageService.byTitle(restored.getUuid(), "Villain").getContent()).contains("[[" + restored.getUuid() + ":Plot]]");
    }

    @Test
    void theCleanupPurgesThePagesOfADeletedBook() throws Exception {
        Page villain = pageService.byTitle(book.getUuid(), "Villain");
        Page global = pageService.create(null, "Style", "Short sentences.", null, true);
        manuscriptService.delete(manuscriptService.find(book.getId()), false);

        loginAdmin();
        cleanupService.purge();

        assertThat(pageService.find(villain.getId())).isNull();
        assertThat(pageService.find(global.getId())).isNotNull();
    }

    private List<String> titles(Manuscript manuscript) throws Exception {
        return pageService.all(manuscript.getUuid()).stream().map(Page::getTitle).sorted().toList();
    }
}
