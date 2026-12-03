package com.github.enerccio.marginalia.extensions.storytracker.llm;

import com.github.enerccio.llm.commons.domain.model.impl.OpenAICompatible;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import org.junit.jupiter.api.Test;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.CancellationException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * An answer of the model that can not be read is asked for again, as many times as the AI retries a failed request.
 */
class ModelCallRetryTest {

    /** Answers with the texts in order; a text "stop" is a stopped request. */
    private static final class Canned extends ModelCall {
        private final Deque<String> answers;
        private int asked;

        Canned(String... answers) {
            this.answers = new ArrayDeque<>(List.of(answers));
        }

        @Override
        public Answered ask(TrackerModels.ModelSelection model, Manuscript book, String session, String system, String user, Live live,
                            Reading<?> reading) {
            asked++;
            String text = answers.removeFirst();
            if (text.equals("stop")) {
                throw new CancellationException("The request was stopped");
            }
            return new Answered(text, "");
        }
    }

    private static TrackerModels.ModelSelection model(Integer retries) {
        OpenAICompatible ai = new OpenAICompatible();
        ai.setMaxRetries(retries);
        return new TrackerModels.ModelSelection(ai, null);
    }

    private static Integer read(ModelCall.Answered answered) {
        try {
            return Integer.valueOf(answered.text());
        } catch (NumberFormatException e) {
            throw new IllegalStateException("The model did not answer in the expected form: " + answered.text());
        }
    }

    private static ModelCall.Read<Integer> ask(ModelCall call, Integer retries) throws Exception {
        return call.askAndRead(model(retries), null, "test", "system", "user", null, null, ModelCallRetryTest::read);
    }

    @Test
    void anAnswerThatCanNotBeReadIsAskedForAgain() throws Exception {
        Canned call = new Canned("{broken", "42");

        ModelCall.Read<Integer> read = ask(call, 2);

        assertEquals(42, read.value());
        assertEquals("42", read.answered().text());
        assertEquals(2, call.asked);
    }

    @Test
    void asManyTimesAsTheAiRetriesThenTheLastFailureIsThrown() {
        Canned call = new Canned("a", "b", "c", "d");

        IllegalStateException failure = assertThrows(IllegalStateException.class, () -> ask(call, 2));

        assertTrue(failure.getMessage().endsWith(": c"));
        assertEquals(3, call.asked);
    }

    @Test
    void noRetriesAsksOnceAndTheDefaultIsTwo() {
        Canned once = new Canned("a", "b");
        assertThrows(IllegalStateException.class, () -> ask(once, 0));
        assertEquals(1, once.asked);

        Canned byDefault = new Canned("a", "b", "c", "d");
        assertThrows(IllegalStateException.class, () -> ask(byDefault, null));
        assertEquals(3, byDefault.asked);
    }

    @Test
    void aStoppedRequestIsNotAskedAgain() {
        Canned call = new Canned("stop", "42");

        CancellationException stopped = assertThrows(CancellationException.class, () -> ask(call, 2));

        assertSame(CancellationException.class, stopped.getClass());
        assertEquals(1, call.asked);
    }
}
