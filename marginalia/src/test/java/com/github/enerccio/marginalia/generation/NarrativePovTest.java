package com.github.enerccio.marginalia.generation;

import com.github.enerccio.llm.commons.test.llm.MockLLMResponse;
import com.github.enerccio.marginalia.domain.components.TurnInput;
import com.github.enerccio.marginalia.domain.model.PlannedScene;
import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.ChatMessageService;
import com.github.enerccio.marginalia.domain.service.PlannerService;
import com.github.enerccio.marginalia.domain.components.RevisionOrigin;
import com.github.enerccio.marginalia.test.GenerationTestBase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * One part told in another way than the book says.
 */
class NarrativePovTest extends GenerationTestBase {

    private static final String OVERRIDE = "First person, as \"Anya\"";

    @Autowired
    private ChatMessageService chatMessageService;

    @Autowired
    private PlannerService plannerService;

    private Manuscript book() throws Exception {
        Manuscript manuscript = newManuscript();
        // the built-in prompts
        manuscript.setTemplate(null);
        manuscript.setUserPrompt(null);
        manuscript.setPov("Third person limited");
        return manuscriptService.save(manuscript);
    }

    private String prompt() {
        return llm.lastCompletionRequest().getPromptText();
    }

    @Test
    void theOverrideTakesThePlaceOfThePointOfViewOfTheBookInOnePart() throws Exception {
        Manuscript book = book();
        llm.enqueue(MockLLMResponse.text("I woke."), MockLLMResponse.text("She rose."));

        ChatMessage first = chatMessageService.find(generate(book, new TurnInput(null, "Anya", null, "wake", " " + OVERRIDE + " ")).getMessage());

        assertThat(prompt()).contains("Narrative Voice: " + OVERRIDE, "Narrative Voice of This Part: " + OVERRIDE,
                "except for the point of view").doesNotContain("Third person limited");
        assertThat(first.getNarrativePov()).isEqualTo(OVERRIDE);

        ChatMessage second = chatMessageService.find(generate(manuscriptService.find(book), new TurnInput(null, "Anya", null, "rise")).getMessage());

        assertThat(prompt()).contains("Narrative Voice: Third person limited").doesNotContain("First person", "Voice of This Part", "except for");
        assertThat(second.getNarrativePov()).isNull();
        // a review or a redraft of a part knows how it is told
        assertThat(manuscriptService.getPov(book, first)).isEqualTo(OVERRIDE);
        assertThat(manuscriptService.getPov(book, second)).isEqualTo("Third person limited");
        assertThat(ChatMessage.copyOf(first).getNarrativePov()).isEqualTo(OVERRIDE);
    }

    @Test
    void aBlankOverrideIsNone() throws Exception {
        llm.enqueue(MockLLMResponse.text("She woke."));
        ChatMessage part = chatMessageService.find(generate(book(), new TurnInput(null, null, null, "wake", "  ")).getMessage());
        assertThat(prompt()).contains("Narrative Voice: Third person limited").doesNotContain("Voice of This Part");
        assertThat(part.getNarrativePov()).isNull();
    }

    @Test
    void thePlannerKeepsItWithTheSceneAndMergedPartsKeepTheFirst() throws Exception {
        Manuscript book = book();
        ChatMessage first = chatMessageService.createPart(book, null, "He drew.", new TurnInput(null, null, null, "draw"), RevisionOrigin.AUTHOR);
        ChatMessage second = chatMessageService.createPart(manuscriptService.find(book), first, "I ran.",
                new TurnInput(null, null, null, "run", OVERRIDE), RevisionOrigin.AUTHOR);

        assertThat(chatMessageService.previewMergeIntoPrevious(manuscriptService.find(book), second).input().narrativePov()).isEqualTo(OVERRIDE);

        plannerService.importBranch(manuscriptService.find(book));
        PlannedScene plain = plannerService.list(book).get(0);
        PlannedScene told = plannerService.list(book).get(1);
        assertThat(plain.getNarrativePov()).isNull();
        assertThat(told.getNarrativePov()).isEqualTo(OVERRIDE);

        told.setTitle("Run");
        plannerService.update(book, told);
        assertThat(plannerService.list(book).get(1).getNarrativePov()).isEqualTo(OVERRIDE);
        assertThat(plannerService.merge(book, plain.getUuid(), told.getUuid(), new PlannedScene("Both", "", "", "", "")).getNarrativePov())
                .isEqualTo(OVERRIDE);
    }
}
