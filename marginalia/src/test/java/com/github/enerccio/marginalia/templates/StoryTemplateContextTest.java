package com.github.enerccio.marginalia.templates;

import com.github.enerccio.llm.commons.domain.templates.TemplateContext;
import com.github.enerccio.llm.commons.domain.templates.macros.Macros;
import com.github.enerccio.marginalia.domain.templates.StoryMacros;
import com.github.enerccio.marginalia.domain.templates.StoryTemplateContext;
import com.github.enerccio.marginalia.domain.templates.UserPromptData;
import com.github.enerccio.marginalia.loc.M_L;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * What a book adds to the platform's templates: the story context, its fork and properties, and the descriptions of the
 * macros that read it.
 */
class StoryTemplateContextTest {

    @Test
    void aForkKeepsTheStory() {
        StoryTemplateContext context = new StoryTemplateContext();
        context.setPovCharacter("Alice");
        context.setPresentCharacters("Alice, Bob");
        context.setLatestSummary("Alice came to the harbour.");
        context.setSummaryLookup(n -> "summary " + n);
        context.setInstructions("Go on");

        TemplateContext fork = context.fork();

        assertThat(fork).isInstanceOf(StoryTemplateContext.class);
        StoryTemplateContext story = (StoryTemplateContext) fork;
        assertThat(story.getPovCharacter()).isEqualTo("Alice");
        assertThat(story.getPresentCharacters()).isEqualTo("Alice, Bob");
        assertThat(story.getLatestSummary()).isEqualTo("Alice came to the harbour.");
        assertThat(story.getSummaryLookup().apply(2)).isEqualTo("summary 2");
        assertThat(story.getInstructions()).isEqualTo("Go on");
        assertThat(story.property("povCharacter").value()).isEqualTo("Alice");
        assertThat(story.property("instructions").value()).isEqualTo("Go on");
        assertThat(story.describedProperties()).containsKeys("povCharacter", "sceneSetting", "manuscriptName", "instructions")
                .containsEntry("instructions", M_L.DESC_TEMPLATE_PLOT_INSTRUCTIONS);
    }

    @Test
    void theDataOfABookReadsTheStory() {
        UserPromptData data = new UserPromptData();
        assertThat(data.templateContext()).isInstanceOf(StoryTemplateContext.class);
        data.story().setPovCharacter("Alice");
        data.story().setPresentCharacters("Bob, alice, Carol");
        data.story().setSceneSetting("A rainy harbour");

        assertThat(data.character()).isEqualTo("Alice");
        assertThat(data.user()).isEqualTo("Alice");
        assertThat(data.notCharacter()).isEqualTo("Bob, Carol");
        assertThat(data.scenario()).isEqualTo("A rainy harbour");
        assertThat(data.hasProperty("povCharacter")).isTrue();
    }

    @Test
    void theMacrosOfAStoryAreDescribedAsMarginaliaUsesThem() {
        StoryMacros.register();

        assertThat(Macros.hints()).anySatisfy(hint -> {
            assertThat(hint.signature()).isEqualTo("{{char}}");
            assertThat(hint.description()).isEqualTo(M_L.DESC_MACRO_CHAR_POV_CHARACTER);
        });
        assertThat(Macros.find("char").description()).isEqualTo(M_L.DESC_MACRO_CHAR_POV_CHARACTER);
        assertThat(Macros.find("eval").description()).isEqualTo(M_L.DESC_MACRO_EVAL_STORY_NAMES);
    }
}
