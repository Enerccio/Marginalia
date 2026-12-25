package com.github.enerccio.marginalia.ui.dialogs;

import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.service.LorebookService;
import com.github.enerccio.marginalia.test.AgentTestBase;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.Anchor;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The dialog of the Markdown export: its choices are what is exported, and a lorebook above the limit itself can't be.
 */
class LorebookMarkdownExportDialogTest extends AgentTestBase {

    @Autowired
    private LorebookService lorebookService;

    @Autowired
    private Localization loc;

    // UI.setCurrent keeps a weak reference only
    private UI ui;

    @BeforeEach
    void setUp() throws Exception {
        ui = new UI();
        UI.setCurrent(ui);
        loginAgentUser();
    }

    @AfterEach
    void noCurrentUI() {
        UI.setCurrent(null);
        ui = null;
    }

    private Lorebook lorebook(String name, ContentRating rating, Lorebook... subbooks) throws Exception {
        Lorebook lorebook = new Lorebook();
        lorebook.setName(name);
        lorebook.setRating(rating);
        lorebook.setSubbooks(new ArrayList<>(List.of(subbooks)));
        return lorebookService.save(lorebook);
    }

    private static Stream<Component> all(Component root) {
        return Stream.concat(Stream.of(root), root.getChildren().flatMap(LorebookMarkdownExportDialogTest::all));
    }

    private static <T extends Component> T find(LorebookMarkdownExportDialog dialog, Class<T> type) {
        return all(dialog).filter(type::isInstance).map(type::cast).findFirst().orElseThrow();
    }

    @Test
    @SuppressWarnings("unchecked")
    void theChoicesAreExported() throws Exception {
        Lorebook world = lorebook("World: a/b", null, lorebook("Smut", ContentRating.EXPLICIT), lorebook("Shared", null));
        LorebookMarkdownExportDialog dialog = new LorebookMarkdownExportDialog(loc, lorebookService, world);
        ComboBox<ContentRating> limit = find(dialog, ComboBox.class);

        assertThat(dialog.fileName()).isEqualTo("World_ a_b.md");
        assertThat(dialog.export()).contains("# Smut", "# Shared");
        limit.setValue(ContentRating.MATURE);
        assertThat(dialog.export()).doesNotContain("Smut").contains("# Shared");
        find(dialog, Checkbox.class).setValue(false);
        assertThat(dialog.export()).doesNotContain("Shared");
    }

    @Test
    @SuppressWarnings("unchecked")
    void aLorebookAboveTheLimitCannotBeExported() throws Exception {
        LorebookMarkdownExportDialog dialog = new LorebookMarkdownExportDialog(loc, lorebookService, lorebook("Smut", ContentRating.EXPLICIT));
        ComboBox<ContentRating> limit = find(dialog, ComboBox.class);
        Anchor download = dialog.getFooter().getElement().getChildren().map(element -> element.getComponent().orElseThrow())
                .filter(Anchor.class::isInstance).map(Anchor.class::cast).findFirst().orElseThrow();

        assertThat(find(dialog, Checkbox.class).isVisible()).isFalse();
        limit.setValue(ContentRating.MATURE);
        assertThat(limit.isInvalid()).isTrue();
        assertThat(download.isEnabled()).isFalse();
        limit.clear();
        assertThat(limit.isInvalid()).isFalse();
        assertThat(download.isEnabled()).isTrue();
    }
}
