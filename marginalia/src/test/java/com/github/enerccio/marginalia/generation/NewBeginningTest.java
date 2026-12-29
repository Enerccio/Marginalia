package com.github.enerccio.marginalia.generation;

import com.github.enerccio.llm.commons.test.llm.MockLLMResponse;
import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.ChatMessageService;
import com.github.enerccio.marginalia.test.GenerationRun;
import com.github.enerccio.marginalia.test.GenerationTestBase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * A new beginning ("New beginning" of the Branch view): a book with parts whose active leaf is empty.
 */
class NewBeginningTest extends GenerationTestBase {

    @Autowired
    private ChatMessageService chatMessageService;

    private ChatMessage oldEnd;

    private Manuscript bookAtANewBeginning() throws Exception {
        Manuscript book = manuscriptService.save(newManuscript());
        ChatMessage first = chatMessageService.createPart(book, null, "The old opening.", null);
        oldEnd = chatMessageService.createPart(book, first, "The old end.", null);
        book = manuscriptService.find(book);
        assertThat(book.getActiveLeaf().getId()).isEqualTo(oldEnd.getId());
        book.setActiveLeaf(null);
        return manuscriptService.save(book);
    }

    @Test
    void theModelWritesAnotherFirstPartWithoutTheOldStory() throws Exception {
        Manuscript book = bookAtANewBeginning();
        llm.enqueue(MockLLMResponse.text("Another opening."));

        GenerationRun run = generate(book, "Start again.");
        assertThat(run.await(TIMEOUT)).isEqualTo(GenerationRun.Outcome.COMPLETED);

        assertThat(llm.lastCompletionRequest().getBody().toString()).contains("Start again.").doesNotContain("The old");
        Manuscript stored = manuscriptService.find(book);
        List<ChatMessage> branch = chatMessageService.getBranchFromLeaf(stored.getActiveLeaf());
        assertThat(branch).extracting(ChatMessage::getResponse).containsExactly("Another opening.");
        assertThat(chatMessageService.getAllMessages(stored)).as("the old branch stays").hasSize(3);
        assertThat(chatMessageService.getBranchFromLeaf(oldEnd)).hasSize(2);
    }

    @Test
    void aPartWrittenByHandIsAnotherFirstPart() throws Exception {
        Manuscript book = bookAtANewBeginning();

        ChatMessage created = chatMessageService.createPart(book, null, "By hand.", null);

        Manuscript stored = manuscriptService.find(book);
        assertThat(created.getParent()).isNull();
        assertThat(stored.getActiveLeaf().getId()).isEqualTo(created.getId());
        assertThat(chatMessageService.getAllMessages(stored)).hasSize(3);
        // with an active part again, a part has to say what it follows
        assertThatThrownBy(() -> chatMessageService.createPart(stored, null, "Lost.", null)).isInstanceOf(IllegalArgumentException.class);
    }
}
