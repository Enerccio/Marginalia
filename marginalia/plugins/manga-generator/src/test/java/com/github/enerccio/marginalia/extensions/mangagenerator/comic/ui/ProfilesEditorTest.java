package com.github.enerccio.marginalia.extensions.mangagenerator.comic.ui;

import com.github.enerccio.marginalia.extensions.mangagenerator.TestTemplates;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicProfile;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.model.ComicSettings;
import com.github.enerccio.marginalia.extensions.mangagenerator.comic.service.ComicPrompts;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static com.github.enerccio.marginalia.extensions.mangagenerator.MangaGeneratorLocalization.*;
import static org.junit.jupiter.api.Assertions.*;

/** The drawing profiles: what a book is drawn with, and the editor of the settings. */
class ProfilesEditorTest {

    static {
        TestTemplates.wire();
    }

    private final ProfilesEditor editor = new ProfilesEditor(null, null, null);

    private static Stream<Component> all(Component component) {
        return Stream.concat(Stream.of(component), component.getChildren().flatMap(ProfilesEditorTest::all));
    }

    private TextArea area(String label) {
        return all(editor).filter(TextArea.class::isInstance).map(TextArea.class::cast).filter(area -> T.localized(label).equals(area.getLabel())).findFirst().orElseThrow();
    }

    private TextField name() {
        return all(editor).filter(TextField.class::isInstance).map(TextField.class::cast).findFirst().orElseThrow();
    }

    @SuppressWarnings("unchecked")
    private Select<String> picker() {
        return all(editor).filter(Select.class::isInstance).map(each -> (Select<String>) each).findFirst().orElseThrow();
    }

    private void press(String label) {
        all(editor).filter(Button.class::isInstance).map(Button.class::cast).filter(button -> T.localized(label).equals(button.getAriaLabel().orElse(null)))
                .findFirst().orElseThrow().click();
    }

    @Test
    void aProfileChangesOnlyWhatItHas() {
        ComicSettings settings = new ComicSettings();
        settings.planPrompt = "my plan";
        settings.style = "my style";
        settings.sheetLora = "flat.safetensors";
        settings.panelLora = "flat.safetensors";
        ComicProfile ink = ComicProfile.builtIn().getFirst();
        ink.sheetLora = "";
        ink.panelLora = "ink.safetensors";
        ink.panelLoraStrength = 0.6;
        settings.profiles = new ArrayList<>(List.of(ink));

        settings.drawnWith("gone");
        assertEquals("my style", settings.style);
        settings.drawnWith(ComicProfile.BLACK_AND_WHITE);
        assertEquals(ComicPrompts.STYLE_BLACK_AND_WHITE, settings.style);
        assertEquals("my plan", settings.planPrompt);
        assertNull(settings.sheetLora);
        assertEquals("ink.safetensors", settings.panelLora);
        assertEquals(0.6, settings.panelLoraStrength);
    }

    @Test
    void settingsThatAreOnlyLookedAtStayAsTheyAre() {
        editor.show(new ComicSettings(), null);
        picker().setValue(ComicProfile.BLACK_AND_WHITE);
        assertEquals(ComicPrompts.STYLE_BLACK_AND_WHITE, area(PANEL_STYLE).getValue());
        assertEquals(ComicPrompts.PLAN, area(PLAN_PROMPT).getValue());
        picker().setValue(ComicProfile.WESTERN_COMIC);

        ComicSettings stored = new ComicSettings();
        editor.store(stored);
        assertNull(stored.profiles);
        assertNull(stored.style);
        assertNull(stored.planPrompt);
    }

    @Test
    void aTextOfTheDefaultIsInheritedAndOneOfAProfileStaysInIt() {
        editor.show(new ComicSettings(), null);
        area(PLAN_PROMPT).setValue("my plan");
        picker().setValue(ComicProfile.BLACK_AND_WHITE);
        assertEquals("my plan", area(PLAN_PROMPT).getValue());
        area(PANEL_STYLE).setValue("only pencil");

        ComicSettings stored = new ComicSettings();
        stored.wideWidth = 1000;
        editor.store(stored);
        assertEquals("my plan", stored.planPrompt);
        assertNull(stored.style);
        assertEquals(1000, stored.wideWidth);
        assertEquals("only pencil", stored.profile(ComicProfile.BLACK_AND_WHITE).style);
        assertNull(stored.profile(ComicProfile.BLACK_AND_WHITE).planPrompt);
    }

    @Test
    void profilesAreAddedDuplicatedRenamedAndDeleted() {
        editor.show(new ComicSettings(), ComicProfile.BLACK_AND_WHITE);
        press(DUPLICATE_THE_PROFILE);
        assertEquals(T.localized(COPY_OF).formatted(T.localized(BLACK_AND_WHITE_MANGA)), name().getValue());
        assertEquals(ComicPrompts.STYLE_BLACK_AND_WHITE, area(PANEL_STYLE).getValue());
        name().setValue("Pencil");
        press(ADD_A_PROFILE);
        assertEquals(ComicPrompts.STYLE, area(PANEL_STYLE).getValue());
        name().setValue("Mine");
        picker().setValue(ComicProfile.WESTERN_COMIC);
        press(DELETE_THE_PROFILE);

        ComicSettings stored = new ComicSettings();
        editor.store(stored);
        assertEquals(List.of(T.localized(BLACK_AND_WHITE_MANGA), "Pencil", "Mine"), stored.profiles.stream().map(ProfilesEditor::nameOf).toList());
        assertNull(stored.profiles.getLast().style);
    }

    @Test
    void theBuiltInPromptsAreTemplatesWithoutWarningsAndMistakesAreMarked() {
        ComicSettings settings = new ComicSettings();
        editor.show(settings, null);
        for (String profile : List.of("", ComicProfile.BLACK_AND_WHITE, ComicProfile.WESTERN_COMIC)) {
            picker().setValue(profile);
            for (String prompt : List.of(CAST_PROMPT, SHEET_PROMPT, PLAN_PROMPT, CHECK_PROMPT)) {
                assertFalse(area(prompt).isInvalid(), prompt);
                assertEquals(T.localized(profile.isEmpty() ? EMPTY_OR_UNCHANGED_THE_BUILT : EMPTY_OR_UNCHANGED_THE_DEFAULT), area(prompt).getHelperText());
            }
        }
        area(SHEET_PROMPT).setValue("A sheet. {{clothes}}");
        assertTrue(area(SHEET_PROMPT).getHelperText().contains("clothes"));
        area(SHEET_PROMPT).setValue("A sheet. {{#if look}}");
        assertTrue(area(SHEET_PROMPT).isInvalid());
        area(SHEET_PROMPT).setValue("A sheet. {{#if look}}{{look}}{{/if}}");
        assertFalse(area(SHEET_PROMPT).isInvalid());
    }
}
