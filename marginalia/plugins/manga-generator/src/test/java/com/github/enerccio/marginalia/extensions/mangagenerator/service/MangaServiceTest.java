package com.github.enerccio.marginalia.extensions.mangagenerator.service;

import static com.github.enerccio.marginalia.extensions.mangagenerator.TestTemplates.TEMPLATES;

import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.extensions.mangagenerator.model.Manga;
import com.github.enerccio.llm.commons.domain.service.InferenceSession;
import com.github.enerccio.marginalia.extensions.mangagenerator.model.MangaData;
import com.github.enerccio.marginalia.extensions.mangagenerator.model.MangaPass;
import com.github.enerccio.marginalia.extensions.mangagenerator.model.MangaSection;
import com.github.enerccio.marginalia.extensions.mangagenerator.model.MangaSettings;
import com.github.enerccio.marginalia.extensions.mangagenerator.model.TranslationScope;
import com.google.gson.Gson;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The text a request is made of: the placeholders of the prompts, the numbered parts of the story, the boundary rules of a section,
 * the translation; the session of each pass.
 */
class MangaServiceTest {

    private static ChatMessage part(String response) {
        ChatMessage message = new ChatMessage();
        message.setResponse(response);
        return message;
    }

    @Test
    void compileReplacesTheKnownPlaceholders() {
        Manga manga = new Manga();
        manga.setTokenBudget(2000);

        String text = MangaService.compile(TEMPLATES, "Use {{tokenBudget}} tokens.\n{{ additionalRules }}{{#if other}} x{{/if}} {{pageCount}} pages", manga, 9, "No SFX");

        assertEquals("Use 2000 tokens.\nNo SFX 9 pages", text);
    }

    @Test
    void compileKeepsDollarsAndBackslashesOfTheRules() {
        String text = MangaService.compile(TEMPLATES, "{{additionalRules}}", new Manga(), 1, "costs $5 \\ more");

        assertEquals("costs $5 \\ more", text);
    }

    @Test
    void aPromptThatIsNoTemplateIsNamedAsTheReason() {
        assertTrue(assertThrows(IllegalStateException.class, () -> MangaService.compile(TEMPLATES, "{{#if additionalRules}}", new Manga(), 1, "")).getMessage()
                .startsWith("The prompt is not a valid template"));
    }

    @Test
    void builtInPromptsHaveNoPlaceholderLeftAfterCompile() {
        Manga manga = new Manga();

        assertFalse(MangaService.compile(TEMPLATES, new Defaults().prompt(), manga, 1, "").contains("{{"));
        assertFalse(MangaService.compile(TEMPLATES, new Defaults().tagsPrompt(), manga, 1, "").contains("{{"));
        assertFalse(new Defaults().prompt().contains("====="), "the blocks are added by the service, not the prompt");
    }

    @Test
    void partsAreNumberedFromOneAndCutToTheStory() {
        List<ChatMessage> branch = List.of(part("First."), part("Second."), part("Third."));

        assertEquals("[Part 2]\nSecond.\n\n[Part 3]\nThird.", MangaService.partsText(branch, 2, 10));
        assertEquals("[Part 1]\nFirst.", MangaService.partsText(branch, -4, 1));
        assertEquals("", MangaService.partsText(branch, 5, 6));
    }

    @Test
    void partsWithoutTextAreLeftOutButKeepTheirNumbers() {
        List<ChatMessage> branch = List.of(part("First."), part("  "), part("Third."));

        assertEquals("[Part 1]\nFirst.\n\n[Part 3]\nThird.", MangaService.partsText(branch, 1, 3));
    }

    @Test
    void noBoundaryRulesWhenTheContextIsTheAdaptedParts() {
        MangaSection section = new MangaSection();
        section.setStartPart(3);
        section.setEndPart(5);
        section.setContextStart(3);
        section.setContextEnd(5);

        assertEquals("", MangaService.boundaryRules(section));
    }

    @Test
    void boundaryRulesNameTheAdaptedPartsAndTheContextAroundThem() {
        MangaSection section = new MangaSection();
        section.setStartPart(3);
        section.setEndPart(5);
        section.setContextStart(2);
        section.setContextEnd(6);

        String rules = MangaService.boundaryRules(section);

        assertTrue(rules.contains("parts 3 to 5"));
        assertTrue(rules.contains("before them"));
        assertTrue(rules.contains("after them"));
        assertTrue(rules.contains("part 5"));
    }

    @Test
    void thePagesAreOfTheSectionThenOfTheMangaThenOfTheLength() {
        Manga manga = new Manga();
        MangaSection section = new MangaSection();

        assertEquals(1, MangaService.pageCount(manga, section, ""));
        assertEquals(5, MangaService.pageCount(manga, section, "a".repeat(4000)));
        assertEquals(5, MangaService.pageCount(manga, section, "漫".repeat(1600)), "an ideograph says more than a letter");
        assertEquals(manga.getTokenBudget() / 300, MangaService.pageCount(manga, section, "a".repeat(100_000)), "no more than the budget has room for");

        manga.setPageCount(20);
        assertEquals(20, MangaService.pageCount(manga, section, "a"));
        section.setPageCount(3);
        assertEquals(3, MangaService.pageCount(manga, section, "a"));
    }

    @Test
    void aNewMangaStartsWithTheDefaultsOfTheUser() {
        MangaSettings settings = new MangaSettings();
        settings.setDefaultTokenBudget(1234);
        settings.setDefaultSplitCount(7);
        settings.setDefaultPageCount(11);
        settings.setDefaultContextLeft(2);
        settings.setDefaultContextRight(0);
        settings.setDefaultAdditionalRules("rules");

        Manga manga = new Manga("Title", settings);

        assertEquals("Title", manga.getTitle());
        assertEquals(1234, manga.getTokenBudget());
        assertEquals(7, manga.getSplitCount());
        assertEquals(11, manga.getPageCount());
        assertEquals(2, manga.getContextLeft());
        assertEquals(0, manga.getContextRight());
        assertEquals("rules", manga.getAdditionalRules());
        assertNull(manga.getPromptOverride());
    }

    @Test
    void dataSurvivesTheJsonItIsStoredAs() {
        MangaData data = new MangaData();
        Manga manga = new Manga("One", new MangaSettings());
        MangaSection section = new MangaSection();
        section.setStartPart(2);
        section.setScript("# PAGE 1");
        section.setTags("1girl");
        section.setReasoningMillis(1500);
        manga.getSections().add(section);
        data.getMangas().add(manga);
        data.setActiveManga(0);

        Gson gson = new Gson();
        MangaData read = gson.fromJson(gson.toJson(data), MangaData.class);

        assertEquals("One", read.getCurrent().getTitle());
        MangaSection readSection = read.getCurrent().getSections().getFirst();
        assertEquals(2, readSection.getStartPart());
        assertEquals("# PAGE 1", readSection.getScript());
        assertEquals("1girl", readSection.getTags());
        assertEquals(1500, readSection.getReasoningMillis());
    }

    @Test
    void dataWithoutMangasHasNoCurrent() {
        MangaData read = new Gson().fromJson("{}", MangaData.class);

        assertNull(read.getCurrent());
        assertEquals(new ArrayList<>(), read.getMangas());
    }

    @Test
    void everyPassHasASessionOfItsOwn() {
        Set<String> keys = new HashSet<>();
        for (MangaPass pass : MangaPass.values()) {
            try (InferenceSession _ = MangaService.openSession(pass)) {
                InferenceSession.Scope scope = InferenceSession.current();
                assertEquals(MangaService.SESSION_KIND, scope.kind());
                keys.add(scope.key());
            }
            assertNull(InferenceSession.current(), "the scope ends with the request");
        }
        assertEquals(MangaPass.values().length, keys.size(), "the script, the tags and the translation must not share a prompt cache");
    }

    @Test
    void compileTranslationPutsTheLanguageTheScopeAndTheRules() {
        Manga manga = new Manga();
        manga.setTranslationLanguage(" English ");
        manga.setTranslationScope(TranslationScope.LETTERING);
        manga.setTranslationRules("Keep -san and -kun.");
        Defaults defaults = new Defaults();

        String text = MangaService.compileTranslation(TEMPLATES, "Into {{targetLanguage}}: {{translationScope}}\n{{#if translationRules}}Rules: {{ translationRules }}{{/if}}",
                manga, defaults);

        assertEquals("Into English: " + defaults.translationScope(TranslationScope.LETTERING) + "\nRules: Keep -san and -kun.", text);
    }

    @Test
    void theScopesAskForDifferentTexts() {
        Defaults defaults = new Defaults();
        Set<String> texts = new HashSet<>();
        for (TranslationScope scope : TranslationScope.values()) {
            texts.add(defaults.translationScope(scope));
        }
        assertEquals(TranslationScope.values().length, texts.size());
        assertTrue(defaults.translationScope(TranslationScope.DIALOGUE).contains("only the spoken lines"));
    }

    @Test
    void builtInTranslationPromptHasNoPlaceholderLeft() {
        Manga manga = new Manga();
        manga.setTranslationLanguage("German");

        String text = MangaService.compileTranslation(TEMPLATES, new Defaults().translationPrompt(), manga, new Defaults());

        assertFalse(text.contains("{{"));
        assertTrue(text.contains("German"));
        assertTrue(text.contains(Defaults.SCRIPT));
    }

    @Test
    void theTranslationGetsThePreviousTranslationWhenThereIsOne() {
        MangaSection section = new MangaSection();
        section.setScript("# PAGE 3");
        MangaSection previous = new MangaSection();
        previous.setScript("# PAGE 1");

        String alone = MangaService.translationSource(section, previous);
        previous.setTranslation("# SEITE 1");
        String continued = MangaService.translationSource(section, previous);

        assertTrue(alone.contains("# PAGE 3"));
        assertFalse(alone.contains(Defaults.PREVIOUS_TRANSLATION));
        assertFalse(alone.contains("# PAGE 1"), "the previous script is not translated again");
        assertTrue(continued.contains(Defaults.PREVIOUS_TRANSLATION));
        assertTrue(continued.contains("# SEITE 1"));
        assertEquals(continued, MangaService.translationSource(section, previous));
        assertFalse(MangaService.translationSource(section, null).contains(Defaults.PREVIOUS_TRANSLATION));
    }

    @Test
    void aNewMangaStartsWithTheTranslationDefaultsOfTheUser() {
        MangaSettings settings = new MangaSettings();
        settings.setDefaultTranslationLanguage("French");
        settings.setDefaultTranslationScope(TranslationScope.EVERYTHING);
        settings.setDefaultTranslationRules("Names stay as they are.");
        settings.setDefaultAutoTranslate(true);

        Manga manga = new Manga("Title", settings);

        assertEquals("French", manga.getTranslationLanguage());
        assertEquals(TranslationScope.EVERYTHING, manga.getTranslationScope());
        assertEquals("Names stay as they are.", manga.getTranslationRules());
        assertTrue(manga.isAutoTranslate());
        assertNull(manga.getTranslationPromptOverride());
    }

    @Test
    void aMangaStoredBeforeTheTranslationTranslatesTheDialogueIntoNothing() {
        Manga manga = new Gson().fromJson("{\"title\":\"Old\",\"sections\":[{\"script\":\"# PAGE 1\"}]}", Manga.class);

        assertEquals("", manga.getTranslationLanguage());
        assertEquals(TranslationScope.DIALOGUE, manga.getTranslationScope());
        assertFalse(manga.isAutoTranslate());
        assertEquals("", manga.getSections().getFirst().getTranslation());
    }

    @Test
    void eachPassWritesItsOwnText() {
        MangaSection section = new MangaSection();
        for (MangaPass pass : MangaPass.values()) {
            section.setOutput(pass, "text " + pass, "thought " + pass, pass.ordinal() + 1, true);
        }
        section.setText(MangaPass.TAGS, "edited");

        assertEquals("text SCRIPT", section.getScript());
        assertEquals("edited", section.getTags());
        assertEquals("text TRANSLATION", section.getTranslation());
        assertEquals("thought TRANSLATION", section.getTranslationReasoning());
        assertEquals(3, section.getReasoningMillis(MangaPass.TRANSLATION));
        assertEquals("thought SCRIPT", section.getReasoning(MangaPass.SCRIPT));
        assertTrue(section.isReasoningFinished(MangaPass.TAGS));

        Gson gson = new Gson();
        MangaSection read = gson.fromJson(gson.toJson(section), MangaSection.class);
        assertEquals("text TRANSLATION", read.getTranslation());
        assertEquals(3, read.getTranslationReasoningMillis());
    }

    @Test
    void theBlockLinesTheModelRepeatsAreTakenOutOfTheTranslation() {
        String answer = "===== GENERATED MANGA SCRIPT START =====\n\n# PAGE 1 El sello roto\n- **Diálogo**: \"===== no\"\n\n"
                + "===== GENERATED MANGA SCRIPT END =====\n";

        assertEquals("# PAGE 1 El sello roto\n- **Diálogo**: \"===== no\"", MangaService.withoutBlockLines(answer));
        assertEquals("# PAGE 1", MangaService.withoutBlockLines("# PAGE 1"));
    }
}
