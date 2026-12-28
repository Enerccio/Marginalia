package com.github.enerccio.marginalia.lorebook;

import com.github.enerccio.llm.commons.test.llm.MockLLMResponse;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.model.LoreSection;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.marginalia.domain.service.ShortVersionService;
import com.github.enerccio.marginalia.test.GenerationTestBase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * A model writes the short version of an entry.
 */
class ShortVersionServiceTest extends GenerationTestBase {

    @Autowired
    private ShortVersionService shortVersionService;

    private String write(LorebookEntry entry) throws Exception {
        CompletableFuture<String> answer = new CompletableFuture<>();
        assertThat(shortVersionService.write(entry, ai, protocol, new ShortVersionService.Callback() {
            @Override
            public void onProgress(String text) {
            }

            @Override
            public void onFinished(String text) {
                answer.complete(text);
            }

            @Override
            public void onError(Throwable error) {
                answer.completeExceptionally(error);
            }
        })).isNotNull();
        return answer.get(10, TimeUnit.SECONDS);
    }

    @Test
    void sectionsRatedAboveTheEntryAreNotRead() throws Exception {
        LorebookEntry entry = new LorebookEntry();
        entry.setName("Mara");
        entry.setSections(List.of(new LoreSection("Main", null, "A smith."), new LoreSection("Night", ContentRating.EXPLICIT, "Hidden.")));
        llm.enqueue(MockLLMResponse.text(" Mara, a smith. "));

        assertThat(write(entry)).isEqualTo("Mara, a smith.");

        assertThat(llm.lastCompletionRequest().getBody().toString()).contains("A smith.").doesNotContain("Hidden.");
    }

    @Test
    void anEntryWithoutContentHasNothingToWriteFrom() throws Exception {
        LorebookEntry entry = new LorebookEntry();
        entry.setName("Mara");
        assertThat(shortVersionService.canWrite(entry, ai)).isFalse();
        assertThat(shortVersionService.write(entry, ai, protocol, null)).isNull();
    }
}
