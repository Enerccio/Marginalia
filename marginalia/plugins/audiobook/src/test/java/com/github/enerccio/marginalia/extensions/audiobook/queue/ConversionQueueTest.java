package com.github.enerccio.marginalia.extensions.audiobook.queue;

import com.github.enerccio.marginalia.extensions.audiobook.model.BackendConfig;
import com.github.enerccio.marginalia.extensions.audiobook.queue.ConversionJob.State;
import com.github.enerccio.marginalia.extensions.audiobook.script.PartScript;
import com.github.enerccio.marginalia.extensions.audiobook.script.ScriptBuilder;
import com.github.enerccio.marginalia.extensions.audiobook.script.VoiceRef;
import com.github.enerccio.marginalia.extensions.audiobook.service.SpeechBackend;
import com.github.enerccio.marginalia.extensions.audiobook.service.SpeechBatch;
import com.github.enerccio.marginalia.extensions.audiobook.service.SpeechRequest;
import com.github.enerccio.marginalia.extensions.audiobook.service.SpeechRequest.VoiceMode;
import com.github.enerccio.marginalia.extensions.httphooks.BackendException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BooleanSupplier;

import static org.junit.jupiter.api.Assertions.*;

class ConversionQueueTest {

    private static final VoiceRef NARRATOR = VoiceRef.predefined("Henry.wav");

    /** What the fake server was asked to say, in order. */
    private final List<SpeechRequest> spoken = new CopyOnWriteArrayList<>();
    /** The batches the runner made: the model of each. */
    private final List<String> batches = new CopyOnWriteArrayList<>();
    private final Map<String, byte[]> segments = new HashMap<>();
    private final Map<String, AudioStore.PartAudio> parts = new HashMap<>();
    private final Map<String, byte[]> partBytes = new HashMap<>();
    private final List<String> flushed = new CopyOnWriteArrayList<>();
    private final Set<String> failing = Collections.synchronizedSet(new HashSet<>());
    private final AtomicBoolean paused = new AtomicBoolean();
    private volatile CountDownLatch holdSpeech;
    private volatile CountDownLatch speechStarted = new CountDownLatch(1);
    private volatile String beforeFails;
    /** Changes the backend the queue gets (the checks). */
    private java.util.function.Consumer<BackendConfig> configure = config -> {
    };
    /** The audio of a request, null for the tone. */
    private java.util.function.Function<SpeechRequest, byte[]> audioOf = request -> null;
    private ConversionQueue.WordChecker checker = ConversionQueue.WordChecker.NONE;

    private ConversionQueue queue;

    private static byte[] tone() {
        try (var in = ConversionQueueTest.class.getResourceAsStream("/tone.mp3")) {
            return in.readAllBytes();
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    private final Map<String, List<List<LabelTrace.Window>>> reasoning = new java.util.concurrent.ConcurrentHashMap<>();

    private final AudioStore store = new AudioStore() {
        @Override
        public void putReasoning(String partId, List<LabelTrace.Window> windows) {
            reasoning.computeIfAbsent(partId, p -> new CopyOnWriteArrayList<>()).add(windows);
        }

        public synchronized byte[] segment(String partId, String key) {
            return segments.get(partId + "/" + key);
        }

        public synchronized void putSegment(String partId, String key, byte[] audio) {
            segments.put(partId + "/" + key, audio);
        }

        public synchronized PartAudio partAudio(String partId) {
            return parts.get(partId);
        }

        public synchronized void putPart(String partId, String joinKey, String sourceHash, byte[] audio, java.util.Collection<String> liveKeys) {
            parts.put(partId, new PartAudio(joinKey, sourceHash));
            partBytes.put(partId, audio);
            segments.keySet().removeIf(k -> k.startsWith(partId + "/") && !liveKeys.contains(k.substring(partId.length() + 1)));
        }

        public synchronized void putPart(String partId, String joinKey, String sourceHash, byte[] audio, java.util.Collection<String> liveKeys, Double loudness) {
            putPart(partId, joinKey, sourceHash, audio, liveKeys);
            parts.put(partId, new PartAudio(joinKey, sourceHash, loudness));
        }

        public void flush(String partId) {
            flushed.add(partId);
        }
    };

    private SpeechBackend speaker(String model) {
        return new SpeechBackend() {
            public void prepare() {
            }

            public byte[] synthesize(SpeechRequest request, Cancel cancel) throws BackendException {
                speechStarted.countDown();
                CountDownLatch hold = holdSpeech;
                if (hold != null) {
                    try {
                        hold.await(10, TimeUnit.SECONDS);
                    } catch (InterruptedException e) {
                        throw new BackendException("interrupted", e);
                    }
                    if (cancel != null && cancel.isCancelled()) {
                        throw new BackendException("Cancelled");
                    }
                }
                if (failing.contains(request.text())) {
                    throw new BackendException("the server said no to: " + request.text());
                }
                spoken.add(request);
                byte[] audio = audioOf.apply(request);
                return audio != null ? audio : tone();
            }

            public List<String> referenceFiles() {
                return List.of();
            }

            public List<String> predefinedVoices() {
                return List.of();
            }

            public String ensureReference(byte[] audio, String extension) {
                return "m-x.wav";
            }
        };
    }

    private ConversionQueue.BatchRunner runner = new ConversionQueue.BatchRunner() {
        public <T> SpeechBatch.Outcome<T> run(BackendConfig backend, BooleanSupplier cancelled, SpeechBatch.Work<T> work) throws BackendException {
            batches.add(backend.getModel());
            if (beforeFails != null) {
                throw new BackendException(beforeFails);
            }
            T value = work.run(speaker(backend.getModel()));
            return new SpeechBatch.Outcome<>(value, null);
        }
    };

    private ConversionQueue queue(Set<String> models) {
        return queue(models, () -> null, (audio, lufs) -> audio);
    }

    /** A queue that levels the loudness to what {@code loudness} says with {@code leveller}. */
    private ConversionQueue queue(Set<String> models, java.util.function.Supplier<Double> loudness, ConversionQueue.Leveller leveller) {
        Voices voices = (backend, voice) -> new Voices.Resolved(voice.kind() == VoiceRef.Kind.CLIP ? VoiceMode.CLONE : VoiceMode.PREDEFINED,
                voice.kind() == VoiceRef.Kind.CLIP ? "m-" + voice.id() + ".wav" : voice.id());
        queue = new ConversionQueue(new ConversionQueue.Environment(store, voices, model -> {
            if (!models.contains(model)) {
                return null;
            }
            BackendConfig config = new BackendConfig();
            config.setModel(model);
            configure.accept(config);
            return config;
        }, runner, paused::get, 10, loudness, leveller, checker));
        return queue;
    }

    @AfterEach
    void stop() {
        if (queue != null) {
            queue.close();
        }
    }

    private static PartScript script(String text) {
        return ScriptBuilder.narrated(text, NARRATOR, new BackendConfig(), 42);
    }

    private static PartScript script(String text, String model) {
        BackendConfig config = new BackendConfig();
        config.setModel(model);
        return ScriptBuilder.narrated(text, NARRATOR, config, 42);
    }

    private ConversionJob.Snapshot finished(ConversionJob job) throws InterruptedException {
        assertTrue(queue.awaitIdle(10, TimeUnit.SECONDS), "the queue is still busy: " + queue.jobs());
        return job.snapshot();
    }

    @Test
    void aPartIsSpokenPieceByPieceAndJoined() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        PartScript script = script("# Title\n\nFirst paragraph.\n\nSecond paragraph.");

        ConversionJob job = queue.submit("p1", "Part 1", () -> script);
        ConversionJob.Snapshot done = finished(job);

        assertEquals(State.DONE, done.state(), done.message());
        assertEquals(3, spoken.size());
        assertEquals(List.of("Title", "First paragraph.", "Second paragraph."), spoken.stream().map(SpeechRequest::text).toList());
        assertEquals(3, done.done());
        assertEquals(3, done.total());
        assertEquals(new AudioStore.PartAudio(script.joinKey(), script.sourceHash()), parts.get("p1"));
        assertTrue(partBytes.get("p1").length > 0);
        assertEquals(List.of(BackendConfig.MODEL_TURBO), batches, "one batch for the part");
    }

    @Test
    void aBatchIsOneJobOfTheLogAndTheRequestsOfItsWorkerThreadAreItsCalls() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        PartScript script = script("One.\n\nTwo.");
        List<com.github.enerccio.llm.commons.domain.service.job.FinishedJob> ended = new CopyOnWriteArrayList<>();
        java.util.function.Consumer<com.github.enerccio.llm.commons.domain.service.job.FinishedJob> sink = ended::add;
        com.github.enerccio.llm.commons.domain.service.job.Jobs.addSink(sink);
        try {
            ConversionJob job = queue.submit("p1", "Part 1", () -> {
                // the labelling request, made on the worker thread while the script is made
                com.github.enerccio.llm.commons.domain.service.job.Jobs.beginCall(
                        com.github.enerccio.llm.commons.domain.service.job.JobCallType.LLM, "labelling model", "m")
                        .finish(com.github.enerccio.llm.commons.domain.service.job.JobStatus.COMPLETED, null);
                return script;
            });
            assertEquals(State.DONE, finished(job).state());
            long end = System.currentTimeMillis() + 5000;
            while (ended.isEmpty() && System.currentTimeMillis() < end) {
                Thread.sleep(10);
            }
        } finally {
            com.github.enerccio.llm.commons.domain.service.job.Jobs.removeSink(sink);
        }

        assertEquals(1, ended.size());
        assertEquals("audiobook", ended.get(0).kind());
        assertEquals("Conversion of 1 part", ended.get(0).label());
        assertEquals(com.github.enerccio.llm.commons.domain.service.job.JobStatus.COMPLETED, ended.get(0).status());
        assertEquals(1, ended.get(0).calls().size());
        assertEquals("labelling model", ended.get(0).calls().get(0).backend());
    }

    @Test
    void aRunIsToldToTheApplicationWithItsPartsAndItsEnd() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        PartScript script = script("One.\n\nTwo.");
        List<List<String>> started = new CopyOnWriteArrayList<>();
        List<String> ends = new CopyOnWriteArrayList<>();
        List<Runnable> stops = new CopyOnWriteArrayList<>();
        queue.setRunWatch((titles, stop) -> {
            started.add(titles);
            stops.add(stop);
            String thread = Thread.currentThread().getName();
            // the end is told on the thread of the run, which the application bound to its run
            return (stopped, failed) -> ends.add(stopped + "/" + failed + "/" + thread.equals(Thread.currentThread().getName()));
        });

        finished(queue.submit("p1", "Part 1", () -> script));
        assertTrue(queue.awaitIdle(5, java.util.concurrent.TimeUnit.SECONDS));

        assertEquals(List.of(List.of("Part 1")), started);
        assertEquals(List.of("false/false/true"), ends);
        assertEquals(1, stops.size());
    }

    @Test
    void theJobSaysWhichPiecesTheModelLabelsAndKeepsWhatItSaid() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        PartScript script = script("One.\n\nTwo.");
        List<String> messages = new CopyOnWriteArrayList<>();
        queue.addListener(snapshot -> messages.add(snapshot.message()));

        ConversionJob job = queue.submit("p1", "Part 1", () -> {
            // what the labelling does on this thread: a window, then what the model writes for it
            com.github.enerccio.marginalia.extensions.audiobook.label.LabelWatch.window(0, 16, 40);
            com.github.enerccio.marginalia.extensions.audiobook.label.LabelWatch.current().chunk(true, "Let me think. ");
            com.github.enerccio.marginalia.extensions.audiobook.label.LabelWatch.current().chunk(false, "{\"labels\":[]}");
            com.github.enerccio.marginalia.extensions.audiobook.label.LabelWatch.window(16, 32, 40);
            com.github.enerccio.marginalia.extensions.audiobook.label.LabelWatch.current().chunk(false, "second");
            return script;
        });
        ConversionJob.Snapshot done = finished(job);

        assertEquals(State.DONE, done.state(), done.message());
        assertTrue(messages.contains("Labelling pieces 1-16 of 40"), messages.toString());
        assertTrue(messages.contains("Labelling pieces 17-32 of 40"), messages.toString());
        List<LabelTrace.Window> windows = queue.trace(job.id()).windows();
        assertEquals(2, windows.size());
        assertEquals("pieces 1-16 of 40", windows.get(0).title());
        assertEquals("Let me think. ", windows.get(0).reasoning());
        assertEquals("{\"labels\":[]}", windows.get(0).output());
        assertEquals("second", windows.get(1).output());
        assertNull(queue.trace("nobody"));
        assertEquals(List.of(windows), reasoning.get("p1"), "the whole run is stored with the part");
    }

    @Test
    void theReasoningOfALabellingThatFailsIsStoredToo() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        ConversionJob job = queue.submit("p1", "Part 1", () -> {
            com.github.enerccio.marginalia.extensions.audiobook.label.LabelWatch.window(0, 16, 16);
            com.github.enerccio.marginalia.extensions.audiobook.label.LabelWatch.current().chunk(true, "Hm.");
            throw new IllegalStateException("cut off");
        });
        ConversionJob.Snapshot done = finished(job);

        assertEquals(State.FAILED, done.state());
        assertEquals(List.of(List.of(new LabelTrace.Window("pieces 1-16 of 16", "Hm.", ""))), reasoning.get("p1"));
    }

    @Test
    void theStoredRunIsNotCutLikeTheTraceOfTheJob() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        PartScript script = script("One.");
        String chunk = "x".repeat(LabelTrace.MAX_CHARS / 2);
        ConversionJob job = queue.submit("p1", "Part 1", () -> {
            for (int i = 0; i < 4; i++) {
                com.github.enerccio.marginalia.extensions.audiobook.label.LabelWatch.window(i, i + 1, 4);
                com.github.enerccio.marginalia.extensions.audiobook.label.LabelWatch.current().chunk(true, chunk);
            }
            return script;
        });
        finished(job);

        assertTrue(queue.trace(job.id()).windows().size() < 4);
        assertEquals(4, reasoning.get("p1").getFirst().size());
    }

    @Test
    void aJobWithoutLabellingHasNothingToShow() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        ConversionJob job = queue.submit("p1", "Part 1", () -> script("One."));
        finished(job);
        assertNull(reasoning.get("p1"), "nothing is stored when the model was not asked");

        assertTrue(queue.trace(job.id()).isEmpty());
    }

    @Test
    void aPartThatIsUpToDateCostsNoBatchAtAll() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        PartScript script = script("One.\n\nTwo.");
        finished(queue.submit("p1", "Part 1", () -> script));
        spoken.clear();
        batches.clear();

        ConversionJob.Snapshot again = finished(queue.submit("p1", "Part 1", () -> script));

        assertEquals(State.DONE, again.state());
        assertEquals("Up to date", again.message());
        assertTrue(spoken.isEmpty());
        assertTrue(batches.isEmpty(), "no swap of the language model for nothing");
    }

    @Test
    void aChangedParagraphIsTheOnlyOneMadeAgain() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        finished(queue.submit("p1", "Part 1", () -> script("One.\n\nTwo.\n\nThree.")));
        spoken.clear();

        ConversionJob.Snapshot again = finished(queue.submit("p1", "Part 1", () -> script("One.\n\nTwo, changed.\n\nThree.")));

        assertEquals(State.DONE, again.state(), again.message());
        assertEquals(List.of("Two, changed."), spoken.stream().map(SpeechRequest::text).toList());
        assertEquals(3, again.total());
    }

    @Test
    void stopEndsTheLabellingThatMakesTheScript() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        CountDownLatch asking = new CountDownLatch(1);
        // the script waits for a model that never answers, as the labelling does; it ends only when the user's stop is seen
        ConversionJob job = queue.submit("p1", "Part 1", () -> {
            asking.countDown();
            while (!com.github.enerccio.marginalia.extensions.audiobook.label.LabelCancel.requested()) {
                Thread.sleep(10);
            }
            throw new com.github.enerccio.marginalia.extensions.audiobook.label.LabelCancel.Stopped();
        });
        assertTrue(asking.await(5, TimeUnit.SECONDS));

        queue.cancelAll();

        assertEquals(State.CANCELLED, finished(job).state());
        assertTrue(batches.isEmpty(), "no batch was started for a part that was stopped");
    }

    @Test
    void everyPartThatWaitsIsOneRunAndOneBatchPerModel() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        holdSpeech = new CountDownLatch(1);
        ConversionJob first = queue.submit("p1", "Part 1", () -> script("Alpha."));
        assertTrue(speechStarted.await(5, TimeUnit.SECONDS));
        // while the first runs, two more come in: they wait and then share one batch
        ConversionJob second = queue.submit("p2", "Part 2", () -> script("Beta."));
        ConversionJob third = queue.submit("p3", "Part 3", () -> script("Gamma."));
        holdSpeech.countDown();
        finished(third);

        assertEquals(State.DONE, first.snapshot().state());
        assertEquals(State.DONE, second.snapshot().state());
        assertEquals(State.DONE, third.snapshot().state());
        assertEquals(2, batches.size(), "the first part alone, the other two together");
    }

    @Test
    void partsSubmittedTogetherAreOneRunEvenWhenTheWorkerIsQuick() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));

        List<ConversionJob> jobs = queue.submitAll(List.of(
                new ConversionQueue.Task("p1", "Part 1", () -> script("Alpha.")),
                new ConversionQueue.Task("p2", "Part 2", () -> script("Beta.")),
                new ConversionQueue.Task("p3", "Part 3", () -> script("Gamma."))));
        finished(jobs.getLast());

        assertTrue(jobs.stream().allMatch(j -> j.snapshot().state() == State.DONE));
        assertEquals(1, batches.size(), "one swap for the three parts: " + batches);
    }

    @Test
    void partsWithPiecesInTwoModelsGetABatchForEachModel() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO, BackendConfig.MODEL_MULTILINGUAL));
        PartScript turbo = script("English line.");
        PartScript multilingual = script("日本語の行。", BackendConfig.MODEL_MULTILINGUAL);
        List<com.github.enerccio.marginalia.extensions.audiobook.script.ScriptEntry> both = new ArrayList<>(turbo.entries());
        both.add(multilingual.entries().getFirst());
        PartScript mixed = new PartScript(both, "mixed");

        ConversionJob.Snapshot done = finished(queue.submit("p1", "Part 1", () -> mixed));

        assertEquals(State.DONE, done.state(), done.message());
        assertEquals(List.of(BackendConfig.MODEL_TURBO, BackendConfig.MODEL_MULTILINGUAL), batches);
    }

    @Test
    void aModelWithoutABackendFailsTheJob() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));

        ConversionJob.Snapshot done = finished(queue.submit("p1", "Part 1", () -> script("日本語。", BackendConfig.MODEL_MULTILINGUAL)));

        assertEquals(State.FAILED, done.state());
        assertTrue(done.message().contains("no backend for the model chatterbox-multilingual"), done.message());
        assertTrue(batches.isEmpty());
    }

    @Test
    void aPieceThatFailsFailsItsPartOnlyAndARetryKeepsTheRest() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        failing.add("Bad.");

        ConversionJob good = queue.submit("p1", "Part 1", () -> script("Fine one.\n\nFine two."));
        ConversionJob bad = queue.submit("p2", "Part 2", () -> script("Fine start.\n\nBad.\n\nFine end."));
        finished(bad);

        assertEquals(State.DONE, good.snapshot().state());
        assertEquals(State.FAILED, bad.snapshot().state());
        assertTrue(bad.snapshot().message().contains("Bad."), bad.snapshot().message());
        assertNull(parts.get("p2"));

        failing.clear();
        spoken.clear();
        queue.retry(bad.id());
        ConversionJob.Snapshot retried = finished(bad);

        assertEquals(State.DONE, retried.state(), retried.message());
        // "Fine start." was made before the failure; the retry made what was missing
        assertFalse(spoken.stream().anyMatch(r -> r.text().equals("Fine start.")), spoken.toString());
        assertTrue(spoken.stream().anyMatch(r -> r.text().equals("Bad.")));
        assertNotNull(parts.get("p2"));
    }

    @Test
    void aFailedBatchFailsEveryJobItCarried() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        beforeFails = "Request 1 of 2: cannot unload the language model";

        ConversionJob.Snapshot done = finished(queue.submit("p1", "Part 1", () -> script("Some text.")));

        assertEquals(State.FAILED, done.state());
        assertTrue(done.message().contains("cannot unload"), done.message());
    }

    @Test
    void aScriptThatCannotBeMadeOrIsEmptyFailsTheJob() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));

        ConversionJob broken = queue.submit("p1", "Part 1", () -> {
            throw new IllegalStateException("the part is gone");
        });
        ConversionJob empty = queue.submit("p2", "Part 2", () -> script("   "));
        finished(empty);

        assertEquals(State.FAILED, broken.snapshot().state());
        assertTrue(broken.snapshot().message().contains("the part is gone"));
        assertEquals(State.FAILED, empty.snapshot().state());
        assertTrue(empty.snapshot().message().contains("no text"));
        assertTrue(batches.isEmpty());
    }

    @Test
    void aBatchWaitsWhileAGenerationRuns() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        paused.set(true);

        ConversionJob job = queue.submit("p1", "Part 1", () -> script("Some text."));
        Thread.sleep(300);

        assertTrue(batches.isEmpty(), "the language model would be loaded under the speech server");
        assertEquals(State.RUNNING, job.snapshot().state());
        paused.set(false);
        assertEquals(State.DONE, finished(job).state());
        assertEquals(1, batches.size());
    }

    @Test
    void theUserCanStopARunThatIsSpeaking() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        holdSpeech = new CountDownLatch(1);

        ConversionJob job = queue.submit("p1", "Part 1", () -> script("One.\n\nTwo.\n\nThree."));
        assertTrue(speechStarted.await(5, TimeUnit.SECONDS));
        queue.cancelAll();
        holdSpeech.countDown();
        ConversionJob.Snapshot done = finished(job);

        assertEquals(State.CANCELLED, done.state(), done.message());
        assertNull(parts.get("p1"));
    }

    @Test
    void aStoppedPartWhosePiecesWereAllMadeIsStillJoined() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        // the user stops the run while the first piece of the second part is made
        audioOf = request -> {
            if (request.text().equals("Two.")) {
                queue.cancelAll();
            }
            return null;
        };

        List<ConversionJob> jobs = queue.submitAll(List.of(new ConversionQueue.Task("p1", "Part 1", () -> script("One.")),
                new ConversionQueue.Task("p2", "Part 2", () -> script("Two.\n\nThree."))));
        ConversionJob first = jobs.get(0);
        ConversionJob second = jobs.get(1);
        assertTrue(queue.awaitIdle(10, TimeUnit.SECONDS), "the queue is still busy: " + queue.jobs());

        assertEquals(State.DONE, first.snapshot().state(), first.snapshot().message());
        assertNotNull(partBytes.get("p1"));
        assertEquals(State.CANCELLED, second.snapshot().state(), second.snapshot().message());
        assertNull(parts.get("p2"));
    }

    @Test
    void aWaitingJobIsCancelledAtOnceAndRetried() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        holdSpeech = new CountDownLatch(1);
        ConversionJob running = queue.submit("p1", "Part 1", () -> script("One."));
        assertTrue(speechStarted.await(5, TimeUnit.SECONDS));
        ConversionJob waiting = queue.submit("p2", "Part 2", () -> script("Two."));

        queue.cancel(waiting.id());

        assertEquals(State.CANCELLED, waiting.snapshot().state());
        holdSpeech.countDown();
        finished(running);
        assertEquals(State.DONE, running.snapshot().state());

        queue.retry(waiting.id());
        assertEquals(State.DONE, finished(waiting).state());
    }

    @Test
    void aPartWithAJobAlreadyWaitingGetsNoSecondOne() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        holdSpeech = new CountDownLatch(1);

        ConversionJob first = queue.submit("p1", "Part 1", () -> script("One."));
        ConversionJob again = queue.submit("p1", "Part 1", () -> script("One."));
        holdSpeech.countDown();
        finished(first);

        assertSame(first, again);
        assertEquals(1, queue.jobs().size());
    }

    @Test
    void theClipOfAVoiceIsResolvedForTheRequest() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        BackendConfig config = new BackendConfig();
        PartScript script = ScriptBuilder.narrated("Hello.", VoiceRef.clip("uuid-1"), config, 5);

        finished(queue.submit("p1", "Part 1", () -> script));

        assertEquals(VoiceMode.CLONE, spoken.getFirst().voiceMode());
        assertEquals("m-uuid-1.wav", spoken.getFirst().voice());
        assertEquals(5, spoken.getFirst().seed());
    }

    @Test
    void theStoreIsFlushedWhenAJobEndsAndForgetsPiecesOfAnOlderText() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        finished(queue.submit("p1", "Part 1", () -> script("One.\n\nTwo.")));
        assertEquals(List.of("p1"), flushed);
        assertEquals(2, segments.keySet().stream().filter(k -> k.startsWith("p1/")).count());

        finished(queue.submit("p1", "Part 1", () -> script("One.\n\nTwo, changed.")));

        // the piece of the old second paragraph is gone, the first one stayed
        assertEquals(2, segments.keySet().stream().filter(k -> k.startsWith("p1/")).count());
        assertEquals(2, flushed.size());
    }

    @Test
    void aScriptOnlyJobMakesTheScriptAndSpeaksNothing() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));

        ConversionJob job = queue.submitAll(List.of(new ConversionQueue.Task("p1", "Part 1", () -> script("One.\n\nTwo."), ConversionJob.Mode.SCRIPT_ONLY))).getFirst();
        ConversionJob.Snapshot done = finished(job);

        assertEquals(State.DONE, done.state(), done.message());
        assertEquals("2 segments", done.message());
        assertTrue(spoken.isEmpty());
        assertTrue(batches.isEmpty(), "no swap of the language model for a script");
        assertNull(parts.get("p1"));
    }

    @Test
    void aSegmentsOnlyJobSpeaksThePiecesButStoresNoPart() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        PartScript one = script("Only this.");

        ConversionJob job = queue.submitAll(List.of(new ConversionQueue.Task("p1", "Hear", () -> one, ConversionJob.Mode.SEGMENTS_ONLY))).getFirst();
        ConversionJob.Snapshot done = finished(job);

        assertEquals(State.DONE, done.state(), done.message());
        assertEquals(1, spoken.size());
        assertNotNull(store.segment("p1", one.entries().getFirst().key()), "the audio of the piece is there to be heard");
        assertNull(parts.get("p1"), "no joined part");
        assertEquals(List.of("p1"), flushed);

        // hearing it again costs nothing
        spoken.clear();
        batches.clear();
        finished(queue.submitAll(List.of(new ConversionQueue.Task("p1", "Hear", () -> one, ConversionJob.Mode.SEGMENTS_ONLY))).getFirst());
        assertTrue(spoken.isEmpty());
        assertTrue(batches.isEmpty());
    }

    @Test
    void aSegmentsOnlyJobDoesNotTakeThePartForUpToDate() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        PartScript whole = script("One.\n\nTwo.");
        finished(queue.submit("p1", "Part 1", () -> whole));
        spoken.clear();

        // a take of the first piece: another seed
        PartScript take = new PartScript(List.of(whole.entries().getFirst().withSeed(9)), whole.sourceHash());
        finished(queue.submitAll(List.of(new ConversionQueue.Task("p1", "Hear", () -> take, ConversionJob.Mode.SEGMENTS_ONLY))).getFirst());

        assertEquals(1, spoken.size());
        assertEquals(9, spoken.getFirst().seed());
    }

    @Test
    void theOtherTakesAreKeptWhenThePartIsJoined() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        PartScript whole = script("One.");
        finished(queue.submit("p1", "Part 1", () -> whole));
        var first = whole.entries().getFirst();
        PartScript take = new PartScript(List.of(first.withSeed(9)), whole.sourceHash());
        finished(queue.submitAll(List.of(new ConversionQueue.Task("p1", "Hear", () -> take, ConversionJob.Mode.SEGMENTS_ONLY))).getFirst());

        // the part now uses the new take and asks to keep the first one
        PartScript both = new PartScript(List.of(first.withSeed(9)), whole.sourceHash(), Set.of(first.key()));
        finished(queue.submit("p1", "Part 1", () -> both));

        assertNotNull(store.segment("p1", first.key()), "the first take is still there");
        assertNotNull(store.segment("p1", first.withSeed(9).key()));
    }

    @Test
    void listenersSeeTheProgress() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        List<ConversionJob.Snapshot> seen = new CopyOnWriteArrayList<>();
        queue.addListener(seen::add);

        finished(queue.submit("p1", "Part 1", () -> script("One.\n\nTwo.")));

        assertEquals(State.WAITING, seen.getFirst().state());
        assertEquals(State.DONE, seen.getLast().state());
        assertTrue(seen.stream().anyMatch(s -> s.state() == State.RUNNING && s.done() == 1 && s.total() == 2), seen.toString());
    }

    @Test
    void aBatchIsOverOnceWhenItsLastJobEnds() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        failing.add("Two.");
        List<List<ConversionJob.Snapshot>> calls = new CopyOnWriteArrayList<>();

        List<ConversionJob> jobs = queue.submitAll(List.of(
                new ConversionQueue.Task("p1", "Part 1", () -> script("One.")),
                new ConversionQueue.Task("p2", "Part 2", () -> script("Two."))));
        com.github.enerccio.marginalia.extensions.audiobook.ui.BatchNotifier.whenOver(queue, jobs, calls::add);
        assertTrue(queue.awaitIdle(10, TimeUnit.SECONDS));
        Thread.sleep(50);

        assertEquals(1, calls.size(), "told once, when both are over");
        assertEquals(List.of(State.DONE, State.FAILED), calls.getFirst().stream().map(ConversionJob.Snapshot::state).toList());
    }

    @Test
    void aBatchThatIsOverAlreadyIsToldAtOnce() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        List<ConversionJob> jobs = queue.submitAll(List.of(new ConversionQueue.Task("p1", "Part 1", () -> script("One."))));
        assertTrue(queue.awaitIdle(10, TimeUnit.SECONDS));
        List<List<ConversionJob.Snapshot>> calls = new CopyOnWriteArrayList<>();

        com.github.enerccio.marginalia.extensions.audiobook.ui.BatchNotifier.whenOver(queue, jobs, calls::add);

        assertEquals(1, calls.size());
        assertEquals(State.DONE, calls.getFirst().getFirst().state());
    }

    // --- the loudness ---

    private static byte[] levelled(byte[] audio) {
        byte[] out = java.util.Arrays.copyOf(audio, audio.length + 1);
        out[audio.length] = 7;
        return out;
    }

    @Test
    void aJoinedPartIsLevelledWhenTheUserWantsItAndItsLoudnessIsKept() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO), () -> -18.0, (audio, lufs) -> {
            assertEquals(-18.0, lufs);
            return levelled(audio);
        });
        PartScript script = script("One.\n\nTwo.");

        ConversionJob.Snapshot done = finished(queue.submit("p1", "Part 1", () -> script));

        assertEquals(State.DONE, done.state(), done.message());
        assertEquals(-18.0, parts.get("p1").loudness());
        assertEquals(7, partBytes.get("p1")[partBytes.get("p1").length - 1], "what the leveller made is what is stored");
    }

    @Test
    void aPartMadeBeforeIsLevelledFromItsStoredPiecesWithoutTheSpeechServer() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO));
        PartScript script = script("One.\n\nTwo.");
        finished(queue.submit("p1", "Part 1", () -> script));
        assertNull(parts.get("p1").loudness());
        queue.close();
        spoken.clear();
        batches.clear();

        queue(Set.of(BackendConfig.MODEL_TURBO), () -> -18.0, (audio, lufs) -> levelled(audio));
        ConversionJob.Snapshot again = finished(queue.submit("p1", "Part 1", () -> script));

        assertEquals(State.DONE, again.state(), again.message());
        assertNotEquals("Up to date", again.message(), "the loudness is not the wanted one: the part is joined again");
        assertTrue(spoken.isEmpty(), "the pieces are kept, nothing is spoken again");
        assertTrue(batches.isEmpty(), "no swap of the language model for a join");
        assertEquals(-18.0, parts.get("p1").loudness());

        ConversionJob.Snapshot third = finished(queue.submit("p1", "Part 1", () -> script));
        assertEquals("Up to date", third.message(), "levelled to the wanted loudness: nothing to do");
    }

    @Test
    void turningTheLevellingOffLeavesTheLevelledPartsAsTheyAre() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO), () -> -18.0, (audio, lufs) -> levelled(audio));
        PartScript script = script("One.");
        finished(queue.submit("p1", "Part 1", () -> script));
        queue.close();

        queue(Set.of(BackendConfig.MODEL_TURBO));
        ConversionJob.Snapshot again = finished(queue.submit("p1", "Part 1", () -> script));

        assertEquals("Up to date", again.message());
        assertEquals(-18.0, parts.get("p1").loudness());
    }

    @Test
    void aLevellerThatFailsKeepsTheAudioAsItIsAndAsksAgainNextTime() throws Exception {
        queue(Set.of(BackendConfig.MODEL_TURBO), () -> -18.0, (audio, lufs) -> {
            throw new BackendException("ffmpeg failed");
        });
        PartScript script = script("One.");

        ConversionJob.Snapshot done = finished(queue.submit("p1", "Part 1", () -> script));

        assertEquals(State.DONE, done.state(), done.message());
        assertTrue(done.message().contains("not levelled: ffmpeg failed"), done.message());
        assertNull(parts.get("p1").loudness());
        assertTrue(partBytes.get("p1").length > 0);
    }

    // --- the checks of the pieces ---

    private static byte[] tone16() {
        try (var in = ConversionQueueTest.class.getResourceAsStream("/tone16.mp3")) {
            return in.readAllBytes();
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    /** A piece of about 14 s: far too long for a few words. */
    private static byte[] longPiece() {
        try {
            List<byte[]> tones = new ArrayList<>();
            List<Double> pauses = new ArrayList<>();
            for (int i = 0; i < 30; i++) {
                tones.add(tone());
                pauses.add(0.0);
            }
            return com.github.enerccio.marginalia.extensions.audiobook.audio.Mp3Joiner.join(tones, pauses);
        } catch (BackendException e) {
            throw new IllegalStateException(e);
        }
    }

    @Test
    void aPieceFarLongerThanItsTextIsMadeAgainWithTheNextSeed() throws Exception {
        byte[] babble = longPiece();
        audioOf = request -> request.seed() == 42 ? babble : null;
        queue(Set.of(BackendConfig.MODEL_TURBO));

        ConversionJob.Snapshot done = finished(queue.submit("p1", "Part 1", () -> script("A short line.")));

        assertEquals(State.DONE, done.state(), done.message());
        assertEquals(List.of(42, 43), spoken.stream().map(SpeechRequest::seed).toList());
        assertArrayEquals(tone(), segments.values().iterator().next(), "the take of the right length is stored");
    }

    @Test
    void theLengthCheckCanBeTurnedOff() throws Exception {
        byte[] babble = longPiece();
        audioOf = request -> babble;
        configure = config -> config.setCheckLength(false);
        queue(Set.of(BackendConfig.MODEL_TURBO));

        finished(queue.submit("p1", "Part 1", () -> script("A short line.")));

        assertEquals(List.of(42), spoken.stream().map(SpeechRequest::seed).toList());
    }

    @Test
    void aPieceStillTooLongAfterTheRetriesKeepsTheShortestTake() throws Exception {
        byte[] babble = longPiece();
        audioOf = request -> babble;
        configure = config -> config.setRetries(1);
        queue(Set.of(BackendConfig.MODEL_TURBO));

        ConversionJob.Snapshot done = finished(queue.submit("p1", "Part 1", () -> script("A short line.")));

        assertEquals(State.DONE, done.state(), done.message());
        assertEquals(List.of(42, 43), spoken.stream().map(SpeechRequest::seed).toList());
    }

    /** A recogniser that hears the text of the request a take was made from, except for the seeds given. */
    private ConversionQueue.WordChecker hearing(Map<byte[], String> heard, List<String> log) {
        return (cancelled, work) -> {
            log.add("lock");
            work.run(new com.github.enerccio.marginalia.extensions.audiobook.recognize.SpeechRecognizer() {
                public String transcribe(byte[] audio, String extension, String language, Cancel cancel) {
                    log.add("heard");
                    return heard.getOrDefault(audio, "");
                }

                public void test() {
                }
            });
            return true;
        };
    }

    @Test
    void piecesWhoseWordsAreOffAreMadeAgainAfterTheBatchAndTheBestTakeIsStored() throws Exception {
        byte[] wrong = tone();
        byte[] right = tone16();
        Map<byte[], String> heard = new IdentityHashMap<>();
        heard.put(wrong, "drake kumla kund kund kund");
        heard.put(right, "The banging continued, rhythmic and aggressive.");
        audioOf = request -> request.seed() == 42 ? wrong : right;
        configure = config -> {
            config.setCheckLength(false);
            config.setCheckWords(true);
        };
        List<String> log = new CopyOnWriteArrayList<>();
        checker = hearing(heard, log);
        queue(Set.of(BackendConfig.MODEL_TURBO));

        ConversionJob job = queue.submit("p1", "Part 1", () -> script("The banging continued, rhythmic and aggressive."));
        ConversionJob.Snapshot done = finished(job);

        assertEquals(List.of(42, 43), spoken.stream().map(SpeechRequest::seed).toList());
        assertEquals(List.of(BackendConfig.MODEL_TURBO, BackendConfig.MODEL_TURBO), batches, "the batch, then one more for the piece that was off");
        assertEquals(List.of("lock", "heard", "lock", "heard"), log, "checked after the batch, under the lock of the recognition");
        assertSame(right, segments.values().iterator().next());
        assertTrue(done.message().contains("1 pieces made again"), done.message());
    }

    @Test
    void piecesThatStayOffAreReportedAndTheBestTakeKept() throws Exception {
        byte[] bad = tone();
        byte[] worse = tone16();
        Map<byte[], String> heard = new IdentityHashMap<>();
        heard.put(bad, "the banging continued wildly");
        heard.put(worse, "nothing at all here");
        audioOf = request -> request.seed() == 42 ? bad : worse;
        configure = config -> {
            config.setCheckLength(false);
            config.setCheckWords(true);
            config.setRetries(1);
        };
        checker = hearing(heard, new CopyOnWriteArrayList<>());
        queue(Set.of(BackendConfig.MODEL_TURBO));

        ConversionJob.Snapshot done = finished(queue.submit("p1", "Part 1", () -> script("The banging continued, rhythmic and aggressive.")));

        assertEquals(State.DONE, done.state(), done.message());
        assertSame(bad, segments.values().iterator().next(), "the take with fewer wrong words stays");
        assertTrue(done.message().contains("1 pieces still differ"), done.message());
    }

    @Test
    void withoutASpeechRecognitionTheWordsAreNotCheckedAndThePartIsMade() throws Exception {
        configure = config -> config.setCheckWords(true);
        queue(Set.of(BackendConfig.MODEL_TURBO));

        ConversionJob.Snapshot done = finished(queue.submit("p1", "Part 1", () -> script("One line.")));

        assertEquals(State.DONE, done.state(), done.message());
        assertTrue(done.message().contains("no speech recognition"), done.message());
    }

    @Test
    void theTextOfTheClipIsSentToHiggsOnlyWhenTheBackendSendsIt() throws Exception {
        Voices voices = (backend, voice) -> new Voices.Resolved(VoiceMode.CLONE, "m-x.wav", "words of the clip");
        for (boolean send : List.of(false, true)) {
            spoken.clear();
            queue = new ConversionQueue(new ConversionQueue.Environment(store, voices, model -> {
                BackendConfig config = new BackendConfig();
                config.setModel(BackendConfig.MODEL_HIGGS);
                config.setSendClipText(send);
                return config;
            }, runner, paused::get, 10, () -> null, (audio, lufs) -> audio));
            finished(queue.submit("p" + send, "Part", () -> script("Hello there.", BackendConfig.MODEL_HIGGS)));
            queue.close();
            assertEquals(send ? "words of the clip" : null, spoken.getFirst().referenceText());
        }
        queue = null;
    }

    @Test
    void theWordsOfADramaBoxPieceAreTheQuotedOnesAndNonsenseGetsANewSeed() throws Exception {
        byte[] nonsense = tone();
        byte[] right = tone16();
        Map<byte[], String> heard = new IdentityHashMap<>();
        heard.put(nonsense, "Don't blah blah gonna wanna the rain fell on the roof");
        heard.put(right, "The rain fell on the roof.");
        audioOf = request -> request.seed() == 42 ? nonsense : right;
        configure = config -> config.setCheckLength(false);
        checker = hearing(heard, new CopyOnWriteArrayList<>());
        queue(Set.of(BackendConfig.MODEL_DRAMABOX));

        ConversionJob.Snapshot done = finished(queue.submit("p1", "Part 1", () -> script("The rain fell on the roof.", BackendConfig.MODEL_DRAMABOX)));

        assertEquals(State.DONE, done.state(), done.message());
        assertEquals("A narrator reads in an even, unhurried voice, \"The rain fell on the roof.\"", spoken.getFirst().text());
        assertEquals(List.of(42, 43), spoken.stream().map(SpeechRequest::seed).toList(), "checked without being switched on, the direction is no missing word");
        assertSame(right, segments.values().iterator().next());
    }

    @Test
    void thePiecesOfTwoEnginesAreMadeOneEngineAfterTheOtherAndJoinedInTheOrderOfTheText() throws Exception {
        configure = config -> {
            config.setCheckLength(false);
            config.setCheckWords(false);
        };
        queue(Set.of(BackendConfig.MODEL_HIGGS, BackendConfig.MODEL_DRAMABOX));
        PartScript a = script("One.\n\nThree.", BackendConfig.MODEL_HIGGS);
        PartScript b = script("Two.\n\nFour.", BackendConfig.MODEL_DRAMABOX);
        PartScript mixed = new PartScript(List.of(a.entries().get(0), b.entries().get(0), a.entries().get(1), b.entries().get(1)), a.sourceHash(), Set.of());

        ConversionJob.Snapshot done = finished(queue.submit("p1", "Part 1", () -> mixed));

        assertEquals(State.DONE, done.state(), done.message());
        assertEquals(List.of(BackendConfig.MODEL_HIGGS, BackendConfig.MODEL_DRAMABOX), batches);
        assertEquals(List.of("One.", "Three.", "Two.", "Four."),
                spoken.stream().map(r -> com.github.enerccio.marginalia.extensions.audiobook.label.DramaBoxText.speech(r.text())).toList());
        assertEquals(new AudioStore.PartAudio(mixed.joinKey(), mixed.sourceHash()), parts.get("p1"));
    }
}
