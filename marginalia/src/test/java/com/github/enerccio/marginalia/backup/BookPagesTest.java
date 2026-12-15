package com.github.enerccio.marginalia.backup;

import com.github.enerccio.llm.commons.domain.model.impl.Resource;
import com.github.enerccio.llm.commons.domain.service.CleanupService;
import com.github.enerccio.llm.commons.domain.service.ResourceService;
import com.github.enerccio.marginalia.domain.model.impl.Folder;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.model.impl.Page;
import com.github.enerccio.marginalia.domain.service.BackupService.ManuscriptBackup;
import com.github.enerccio.marginalia.domain.service.FolderService;
import com.github.enerccio.marginalia.domain.service.PageService;
import org.apache.commons.io.FileUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The pages of a book go with it: into its backups and copies (the links that named the book name the copy), back with a
 * restored backup, and out of the database when the cleanup purges the book. Links to them are suggested while typed.
 */
class BookPagesTest extends BackupTestBase {

    @Autowired
    private PageService pageService;

    @Autowired
    private CleanupService cleanupService;

    @Autowired
    private FolderService folderService;

    @Autowired
    private ResourceService resourceService;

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

    @Test
    void imagesOfAPageAreLinkedToItTravelWithACopyAndGoWhenRemoved() throws Exception {
        Page villain = pageService.byTitle(book.getUuid(), "Villain");
        Resource portrait = pageService.uploadImage(villain, "portrait.png", png(1));
        Resource map = pageService.uploadImage(null, "map.png", png(2));
        villain.setImages(List.of(portrait.getUuid(), map.getUuid()));
        villain.setContent("![portrait](resource:" + portrait.getUuid() + ") Wants the crown.");
        villain = pageService.save(villain);

        assertThat(pageService.find(villain.getId()).getImages()).containsExactly(portrait.getUuid(), map.getUuid());
        assertThat(pageService.exportNamespace(book.getUuid()).toString()).contains(map.getUuid());
        // saving links the images to the page
        assertThat(resourceService.findImage(map.getUuid()).getClazz()).isEqualTo(Page.class.getName());
        assertThat(resourceService.findImage(map.getUuid()).getObjectId()).isEqualTo(villain.getId());

        // a copy of the book has its own images, in the list and in the text
        Manuscript clone = reload(backupService.cloneManuscript(book, "Copy", false));
        Page copied = pageService.byTitle(clone.getUuid(), "Villain");
        assertThat(copied.getImages()).hasSize(2).doesNotContain(portrait.getUuid(), map.getUuid());
        assertThat(copied.getContent()).contains("resource:" + copied.getImages().getFirst()).doesNotContain(portrait.getUuid());
        assertThat(resourceService.findImage(copied.getImages().get(1)).getObjectId()).isEqualTo(copied.getId());

        // removed from the list: the one the text still shows stays, the other goes
        villain.setImages(List.of());
        villain = pageService.save(villain);
        pageService.dropImages(villain, List.of(portrait.getUuid(), map.getUuid()));
        assertThat(resourceService.findImage(portrait.getUuid())).isNotNull();
        assertThat(resourceService.findImage(map.getUuid())).isNull();
    }

    private static byte[] png(int seed) throws Exception {
        BufferedImage image = new BufferedImage(4, 4, BufferedImage.TYPE_INT_RGB);
        image.setRGB(0, 0, seed);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ImageIO.write(image, "png", out);
        return out.toByteArray();
    }

    @Test
    void typingALinkSuggestsPagesTheGlobalNotesAndBooks() throws Exception {
        Folder top = new Folder();
        top.setName("Drafts");
        top = folderService.save(top);
        Folder inner = new Folder();
        inner.setName("Horror");
        inner.setParent(top);
        inner = folderService.save(inner);
        Manuscript other = new Manuscript();
        other.setName("Night Shift");
        other.setFolder(inner);
        other = manuscriptService.save(other);
        pageService.create(other.getUuid(), "Mara", "The head nurse.", null, true);
        pageService.create(null, "Style", "Short sentences.", null, true);

        // the pages of this book, those that start with the query first
        assertThat(pageService.suggestLinks(book.getUuid(), "l", 8)).extracting(PageService.LinkSuggestion::insert)
                .startsWith("Plot]]", "Villain]]");
        // the global notes and a book (with its folders) are prefixes
        List<PageService.LinkSuggestion> night = pageService.suggestLinks(book.getUuid(), "night", 8);
        assertThat(night).extracting(PageService.LinkSuggestion::kind).containsExactly(PageService.LinkKind.BOOK);
        assertThat(night.getFirst().label()).isEqualTo("Night Shift");
        assertThat(night.getFirst().detail()).isEqualTo("Drafts / Horror");
        assertThat(night.getFirst().insert()).isEqualTo(other.getUuid() + ":");
        assertThat(pageService.suggestLinks(book.getUuid(), "glo", 8)).extracting(PageService.LinkSuggestion::insert)
                .containsExactly("global:");
        // after a prefix: the pages of those notes, with where they are
        List<PageService.LinkSuggestion> ofOther = pageService.suggestLinks(book.getUuid(), other.getUuid() + ":ma", 8);
        assertThat(ofOther).extracting(PageService.LinkSuggestion::insert).containsExactly(other.getUuid() + ":Mara]]");
        assertThat(ofOther.getFirst().detail()).isEqualTo("Night Shift");
        assertThat(pageService.suggestLinks(book.getUuid(), "global:st", 8)).extracting(PageService.LinkSuggestion::insert)
                .containsExactly("global:Style]]");
        // the shown text of the link is being typed: nothing
        assertThat(pageService.suggestLinks(book.getUuid(), "Plot|the", 8)).isEmpty();
    }

    private List<String> titles(Manuscript manuscript) throws Exception {
        return pageService.all(manuscript.getUuid()).stream().map(Page::getTitle).sorted().toList();
    }
}
