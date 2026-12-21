package com.github.enerccio.marginalia.ui.components;

import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.ui.widgets.TextAreaPopoverComponent;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.model.LoreSection;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.marginalia.domain.service.LorebookEntryService;
import com.github.enerccio.marginalia.domain.service.LorebookService;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.marginalia.test.MarginaliaTestBase;
import com.github.enerccio.marginalia.ui.widgets.LoreSectionsBar;
import com.vaadin.flow.component.AbstractField.ComponentValueChangeEvent;
import com.vaadin.flow.component.AbstractField;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentUtil;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * The details of an entry in the lorebook view: the section tabs above the content, the field edits the open section, and the
 * entry's own content rating among the settings.
 */
class LorebookViewSectionsTest extends MarginaliaTestBase {

    @Autowired
    private LorebookService lorebookService;

    @Autowired
    private LorebookEntryService entryService;

    @Autowired
    private Localization loc;

    // UI.setCurrent keeps a weak reference only
    private UI ui;
    private Lorebook lorebook;
    private LorebookEntry entry;

    @BeforeEach
    void setUp() throws Exception {
        ui = new UI();
        UI.setCurrent(ui);
        login();
        lorebook = new Lorebook();
        lorebook.setName(uniqueName("lore"));
        lorebook = lorebookService.save(lorebook);
        entry = new LorebookEntry();
        entry.setLorebook(lorebook);
        entry.setName("Mizuki");
        entry.setPayload("A nurse from Sendai.");
        entry = entryService.save(entry);
    }

    @AfterEach
    void noCurrentUI() {
        UI.setCurrent(null);
        ui = null;
    }

    private static Stream<Component> all(Component root) {
        return Stream.concat(Stream.of(root), root.getChildren().flatMap(LorebookViewSectionsTest::all));
    }

    private Component details(LorebookEntry shown) throws Exception {
        LorebookView view = new LorebookView(lorebook, true);
        view.create();
        return view.createEntryDetailLayout(shown);
    }

    private static LoreSectionsBar bar(Component details) {
        return all(details).filter(LoreSectionsBar.class::isInstance).map(LoreSectionsBar.class::cast).findFirst().orElseThrow();
    }

    private static TextAreaPopoverComponent content(Component details) {
        return all(details).filter(TextAreaPopoverComponent.class::isInstance).map(TextAreaPopoverComponent.class::cast)
                .findFirst().orElseThrow();
    }

    private Button addSection(Component details) {
        return all(details).filter(Button.class::isInstance).map(Button.class::cast)
                .filter(button -> loc.getValue(M_L.LABEL_ADD_SECTION).equals(button.getText())).findFirst().orElseThrow();
    }

    @SuppressWarnings("unchecked")
    private ComboBox<ContentRating> entryRating(Component details) {
        return all(details).filter(ComboBox.class::isInstance).map(component -> (ComboBox<ContentRating>) component)
                .filter(combo -> loc.getValue(M_L.LABEL_CONTENT_RATING).equals(combo.getLabel())).findFirst().orElseThrow();
    }

    private static <T> void typed(AbstractField<?, T> field, T value) {
        T old = field.getValue();
        field.setValue(value);
        ComponentUtil.fireEvent(field, new ComponentValueChangeEvent<>(field, field, old, true));
    }

    private LorebookEntry stored() throws Exception {
        return entryService.findForUser(entry.getUuid());
    }

    @Test
    void anAddedSectionIsSavedAndTheFieldEditsIt() throws Exception {
        Component details = details(entry);
        assertThat(content(details).getValue()).isEqualTo("A nurse from Sendai.");

        addSection(details).click();
        assertThat(bar(details).getSelected()).isNotEqualTo(LoreSection.UNNAMED);
        assertThat(content(details).getValue()).isEmpty();

        typed(content(details), "Her diary.");

        List<LoreSection> sections = stored().getSections();
        assertThat(sections).extracting(LoreSection::getName).containsExactly(LoreSection.UNNAMED, bar(details).getSelected());
        assertThat(sections).extracting(LoreSection::getContent).containsExactly("A nurse from Sendai.", "Her diary.");
    }

    @Test
    void anEntryWithSectionsOpensOnItsFirstAndIsEditable() throws Exception {
        entry.setSections(List.of(new LoreSection("Public", null, "A nurse."), new LoreSection("Diary", ContentRating.MATURE, "Secrets.")));
        entry = entryService.save(entry);

        Component details = details(entry);
        assertThat(content(details).isReadOnly()).isFalse();
        assertThat(content(details).getValue()).isEqualTo("A nurse.");

        typed(content(details), "A nurse from Sendai.");

        assertThat(stored().getSections()).extracting(LoreSection::getContent).containsExactly("A nurse from Sendai.", "Secrets.");
        assertThat(stored().getSections().getLast().getRating()).isEqualTo(ContentRating.MATURE);
    }

    @Test
    void theRatingOfTheEntryIsSaved() throws Exception {
        Component details = details(entry);
        ComboBox<ContentRating> rating = entryRating(details);
        assertThat(rating.getValue()).isEqualTo(ContentRating.GENERAL);

        typed(rating, ContentRating.EXPLICIT);
        assertThat(stored().getRating()).isEqualTo(ContentRating.EXPLICIT);

        typed(rating, ContentRating.GENERAL);
        assertThat(stored().getRating()).isNull();
    }
}
