package com.github.enerccio.marginalia.templates;

import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.templates.MasterTemplateData;
import com.github.enerccio.marginalia.domain.templates.StoryTemplateContext;
import com.github.enerccio.marginalia.extensions.TemplatePropertyRegistry;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * The template values extensions add: rendered for the book of the context, computed once per render, empty without a book, known
 * to the check of a template and listed in its hints, and gone when the extension removes them.
 */
class TemplatePropertyRegistryTest extends TemplateTestBase {

    private static final String OWNER = "test-extension";

    @AfterEach
    void unregister() {
        TemplatePropertyRegistry.unregister(OWNER);
    }

    private static Manuscript book(String name) {
        Manuscript book = new Manuscript();
        book.setName(name);
        return book;
    }

    @Test
    void aValueOfAnExtensionRendersForTheBookOnce() throws Exception {
        AtomicInteger calls = new AtomicInteger();
        TemplatePropertyRegistry.register(OWNER, "temporary-npcs", () -> "The NPCs", book -> {
            calls.incrementAndGet();
            return "NPCs of " + book.getName();
        });
        context.setManuscript(book("Harbour Lights"));

        assertThat(render("[{{temporary-npcs}}] [{{temporary-npcs}}]")).isEqualTo("[NPCs of Harbour Lights] [NPCs of Harbour Lights]");
        // a fork (the estimation render) shares the values
        StoryTemplateContext fork = (StoryTemplateContext) context.fork();
        assertThat(fork.property("temporary-npcs").value()).isEqualTo("NPCs of Harbour Lights");
        assertThat(calls).hasValue(1);
        assertThat(render("{{#if temporary-npcs}}yes{{/if}}")).isEqualTo("yes");
    }

    @Test
    void withoutABookOrWhenItFailsTheValueIsEmpty() throws Exception {
        TemplatePropertyRegistry.register(OWNER, "temporary-npcs", () -> "", book -> "x");
        TemplatePropertyRegistry.register(OWNER, "broken", () -> "", book -> {
            throw new IllegalStateException("no");
        });
        assertThat(render("[{{temporary-npcs}}]")).isEqualTo("[]");

        context.setManuscript(book("B"));
        assertThat(render("[{{broken}}]")).isEqualTo("[]");
    }

    @Test
    void theCheckOfATemplateKnowsTheNameAndTheHintsListIt() throws Exception {
        assertThat(templateService.isValidTemplate("{{temporary-npcs}}", "masterTemplate", MasterTemplateData.class).unknownNames())
                .containsExactly("temporary-npcs");
        TemplatePropertyRegistry.register(OWNER, "temporary-npcs", () -> "The checked NPCs", book -> "");
        assertThat(templateService.isValidTemplate("{{temporary-npcs}}", "masterTemplate", MasterTemplateData.class).unknownNames())
                .isEmpty();
        assertThat(new StoryTemplateContext().extraPropertyHints()).containsEntry("temporary-npcs", "The checked NPCs");

        TemplatePropertyRegistry.unregister(OWNER);
        assertThat(TemplatePropertyRegistry.find("temporary-npcs")).isNull();
        assertThat(new StoryTemplateContext().extraPropertyHints()).doesNotContainKey("temporary-npcs");
    }

    @Test
    void aNameMustBeATemplateName() {
        assertThatThrownBy(() -> TemplatePropertyRegistry.register(OWNER, "two words", () -> "", book -> ""))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> TemplatePropertyRegistry.register(OWNER, "-x", () -> "", book -> ""))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
