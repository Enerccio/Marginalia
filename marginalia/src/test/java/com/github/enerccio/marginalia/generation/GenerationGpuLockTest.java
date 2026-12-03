package com.github.enerccio.marginalia.generation;

import com.github.enerccio.llm.commons.domain.collections.ProtocolType;
import com.github.enerccio.llm.commons.domain.model.impl.ChatCompletionProtocol;
import com.github.enerccio.llm.commons.domain.model.impl.Gpu;
import com.github.enerccio.llm.commons.domain.model.impl.GpuLock;
import com.github.enerccio.llm.commons.domain.model.impl.OpenAICompatible;
import com.github.enerccio.llm.commons.domain.service.AIService;
import com.github.enerccio.llm.commons.domain.service.GpuService;
import com.github.enerccio.llm.commons.domain.service.gpu.GpuStatus;
import com.github.enerccio.llm.commons.test.llm.MockLLMResponse;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.test.GenerationRun;
import com.github.enerccio.marginalia.test.GenerationTestBase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.Duration;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * A story generation of a book whose AI has a GPU lock holds the lock while the model writes.
 */
class GenerationGpuLockTest extends GenerationTestBase {

    @Autowired
    private GpuService gpuService;

    @Autowired
    private AIService aiService;

    @Test
    void theGenerationHoldsTheGpuLockOfTheAiWhileItStreams() throws Exception {
        holdsTheLock(false);
    }

    @Test
    void aBookSavedBeforeItsGenerationStillHasTheLockOfItsAi() throws Exception {
        holdsTheLock(true);
    }

    private void holdsTheLock(boolean savedFirst) throws Exception {
        // the GPU status is for administrators: the author of the book is one here
        loginAdmin();
        Gpu gpu = new Gpu();
        gpu.setName(uniqueName("gpu"));
        gpu = gpuService.saveGpu(gpu);
        GpuLock lock = new GpuLock();
        lock.setName("text");
        lock.setGpu(gpu);
        lock = gpuService.saveLock(lock);
        OpenAICompatible locked = createAI();
        locked.setGpuLock(lock.getUuid());
        ai = (OpenAICompatible) aiService.save(locked);
        ChatCompletionProtocol p = new ChatCompletionProtocol();
        p.setName("test protocol");
        p.setProtocolType(ProtocolType.CHAT_COMPLETION);
        p.setMaxTokens(32000);
        p.setReplyTokens(1000);
        protocol = protocolService.save(p);
        String gpuUuid = gpu.getUuid();

        Manuscript book = manuscriptService.save(newManuscript());
        llm.enqueue(MockLLMResponse.split("a long answer that streams slowly, word by word", 3).chunkDelay(Duration.ofMillis(100)));
        AtomicInteger most = new AtomicInteger();
        AtomicBoolean sampling = new AtomicBoolean(true);
        AtomicReference<Throwable> failed = new AtomicReference<>();
        var attributes = com.github.enerccio.llm.commons.bound.ThreadCopyRequestAttributes.create();
        Thread sampler = Thread.ofVirtual().start(() -> {
            try (var _ = new com.github.enerccio.llm.commons.bound.ThreadCopyRequestAttributes.InRequestScope(attributes)) {
                while (sampling.get()) {
                    most.accumulateAndGet(active(gpuUuid), Math::max);
                    Thread.sleep(20);
                }
            } catch (Throwable e) {
                failed.set(e);
            }
        });

        Manuscript generated = manuscriptService.find(book.getId());
        if (savedFirst) {
            // the story saves the book (a detached copy of its window) and generates with what the save returns
            generated = manuscriptService.save(generated);
            assertThat(generated.getAi().getGpuLock()).as("the AI of the saved book").isEqualTo(lock.getUuid());
        }
        GenerationRun run = generate(generated, "go");
        sampling.set(false);
        sampler.join();

        assertThat(failed.get()).isNull();
        assertThat(run.getMessage().getResponse()).contains("streams slowly");
        assertThat(most.get()).as("the lock was held while the part streamed").isEqualTo(1);
        assertThat(active(gpuUuid)).as("and given back").isZero();
    }

    private int active(String gpuUuid) throws Exception {
        return gpuService.statuses().stream().filter(s -> s.gpuUuid().equals(gpuUuid)).mapToInt(GpuStatus::active).sum();
    }
}
