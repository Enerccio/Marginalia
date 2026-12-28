package com.github.enerccio.marginalia.generation;

import com.github.enerccio.llm.commons.test.llm.MockLLMRequest;
import com.github.enerccio.llm.commons.test.llm.MockLLMResponse;
import com.github.enerccio.marginalia.domain.collections.FilteringMode;
import com.github.enerccio.marginalia.domain.components.LoreUsage;
import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.domain.model.impl.Lorebook;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import com.github.enerccio.marginalia.domain.service.ChatMessageService;
import com.github.enerccio.marginalia.domain.service.LorebookActivationService;
import com.github.enerccio.marginalia.domain.service.LorebookActivationService.Form;
import com.github.enerccio.marginalia.domain.service.LorebookActivationService.Reason;
import com.github.enerccio.marginalia.domain.service.LorebookActivationService.Verdict;
import com.github.enerccio.marginalia.domain.service.LorebookEntryService;
import com.github.enerccio.marginalia.domain.service.LorebookService;
import com.github.enerccio.marginalia.domain.service.MessagePromptService;
import com.github.enerccio.marginalia.domain.service.impl.generation.Events;
import com.github.enerccio.marginalia.domain.service.impl.generation.dto.OfferedLore;
import com.github.enerccio.marginalia.test.GenerationRun;
import com.github.enerccio.marginalia.test.GenerationTestBase;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Entries with a short version: which text the prompt gets, and the model opening the content with {@code open_lore}.
 */
class ShortVersionTest extends GenerationTestBase {

    @Autowired
    private LorebookService lorebookService;

    @Autowired
    private LorebookEntryService lorebookEntryService;

    @Autowired
    private MessagePromptService messagePromptService;

    @Autowired
    private ChatMessageService chatMessageService;

    private Lorebook lorebook() throws Exception {
        Lorebook lorebook = new Lorebook();
        lorebook.setName("world");
        lorebook.setSubbooks(new ArrayList<>());
        return lorebookService.save(lorebook);
    }

    private LorebookEntry entry(Lorebook lorebook, String name, String filter, String brief, Consumer<LorebookEntry> setup) throws Exception {
        LorebookEntry entry = new LorebookEntry();
        entry.setLorebook(lorebook);
        entry.setName(name);
        entry.setPayload("FULL " + name);
        entry.setFiltering(filter);
        entry.setFilteringMode(FilteringMode.TEXT);
        if (brief != null) {
            entry.writeShortVersion(brief);
            entry.setShortVersionEnabled(true);
        }
        setup.accept(entry);
        return lorebookEntryService.save(entry);
    }

    private LorebookEntry entry(Lorebook lorebook, String name, String filter, String brief) throws Exception {
        return entry(lorebook, name, filter, brief, _ -> {
        });
    }

    private Manuscript book(Lorebook lorebook) throws Exception {
        Manuscript manuscript = newManuscript();
        manuscript.setLorebook(lorebook);
        return manuscriptService.save(manuscript);
    }

    private GenerationRun write(Manuscript book, String instructions) throws Exception {
        GenerationRun run = generate(book, instructions);
        assertThat(run.await(TIMEOUT)).isEqualTo(GenerationRun.Outcome.COMPLETED);
        assertThat(run.getErrors()).isEmpty();
        return run;
    }

    private static String prompt(MockLLMRequest request) {
        return request.getBody().getAsJsonArray("messages").toString();
    }

    private LoreUsage.Used used(ChatMessage part, LorebookEntry entry) throws Exception {
        return messagePromptService.getLoreUsage(part).getEntries().stream()
                .filter(used -> used.entry().equals(entry.getUuid())).findFirst().orElse(null);
    }

    @Test
    void theFormDependsOnTheVerdictAndTheOption() {
        LorebookEntry entry = new LorebookEntry();
        entry.setPayload("text");
        entry.setFiltering("mara");
        Verdict matched = new Verdict(Reason.FILTER_MATCHED, null);
        Verdict missed = new Verdict(Reason.FILTER_NOT_MATCHED, null);
        assertThat(LorebookActivationService.formOf(entry, matched)).isEqualTo(Form.FULL);
        assertThat(LorebookActivationService.formOf(entry, missed)).isEqualTo(Form.NONE);

        // ticked without a text is as without it
        entry.setShortVersionEnabled(true);
        entry.setShortVersion("  ");
        assertThat(LorebookActivationService.formOf(entry, missed)).isEqualTo(Form.NONE);

        entry.setShortVersion("brief");
        assertThat(LorebookActivationService.formOf(entry, matched)).isEqualTo(Form.FULL);
        assertThat(LorebookActivationService.formOf(entry, missed)).isEqualTo(Form.SHORT);
        for (Reason reason : List.of(Reason.DISABLED, Reason.NEGATIVE_TAG, Reason.MISSING_TAG, Reason.OUT_OF_RANGE,
                Reason.CONDITION_FALSE, Reason.CONDITION_ERROR, Reason.EXTENSION_SKIPPED)) {
            assertThat(LorebookActivationService.formOf(entry, new Verdict(reason, null))).as(reason.name()).isEqualTo(Form.NONE);
        }
        entry.setShortVersionOnMatch(true);
        assertThat(LorebookActivationService.formOf(entry, matched)).isEqualTo(Form.SHORT);

        // nothing says that the turn is about an entry without a filter
        entry.setShortVersionOnMatch(false);
        entry.setFiltering("");
        assertThat(LorebookActivationService.formOf(entry, new Verdict(Reason.CONSTANT, null))).isEqualTo(Form.SHORT);
    }

    @Test
    void theShortVersionStandsInWhenTheFilterDoesNotMatch() throws Exception {
        Lorebook world = lorebook();
        LorebookEntry mara = entry(world, "Mara Venn", "mara", "BRIEF Mara");
        LorebookEntry harbour = entry(world, "Harbour", "harbour", "BRIEF Harbour");
        entry(world, "Silent", "nothing", null);
        entry(world, "Off", "nothing", "BRIEF Off", e -> e.setEnabled(false));
        Manuscript book = book(world);
        llm.enqueue(MockLLMResponse.text("Rain."));

        GenerationRun run = write(book, "At the harbour.");

        String prompt = prompt(llm.lastCompletionRequest());
        assertThat(prompt).contains("[Mara Venn - short version, open_lore gives the full entry]", "BRIEF Mara", "FULL Harbour")
                .doesNotContain("FULL Mara", "BRIEF Harbour", "Silent", "Off");
        JsonArray tools = llm.lastCompletionRequest().getBody().getAsJsonArray("tools");
        assertThat(tools).hasSize(1);
        assertThat(tools.get(0).getAsJsonObject().getAsJsonObject("function").get("name").getAsString()).isEqualTo("open_lore");
        assertThat(used(run.getMessage(), mara)).matches(used -> used.brief() && used.opened() == 0);
        assertThat(used(run.getMessage(), harbour)).matches(used -> !used.brief());
    }

    @Test
    void withoutAShortEntryTheRequestHasNoFunctions() throws Exception {
        Lorebook world = lorebook();
        entry(world, "Harbour", "harbour", "BRIEF Harbour");
        llm.enqueue(MockLLMResponse.text("Rain."));

        write(book(world), "At the harbour.");

        assertThat(llm.lastCompletionRequest().getBody().has("tools")).isFalse();
        assertThat(prompt(llm.lastCompletionRequest())).contains("FULL Harbour").doesNotContain("short version");
    }

    @Test
    void theModelOpensAnEntryAndWhatItWroteBeforeIsNotStory() throws Exception {
        Lorebook world = lorebook();
        LorebookEntry mara = entry(world, "Mara Venn", "nothing", "BRIEF Mara", e -> e.setPayload("Secret of {{pov}}"));
        LorebookEntry borin = entry(world, "Borin", "nothing", "BRIEF Borin");
        llm.enqueue(MockLLMResponse.text("Let me check Mara.").andToolCall("open_lore", "{\"names\":[\"mara venn\"]}"));
        llm.enqueue(MockLLMResponse.text("Mara came in."));

        GenerationRun run = write(book(world), "She comes in.");

        assertThat(llm.getCompletionRequests()).hasSize(2);
        JsonArray messages = llm.lastCompletionRequest().getBody().getAsJsonArray("messages");
        JsonObject result = messages.get(messages.size() - 1).getAsJsonObject();
        assertThat(result.get("role").getAsString()).isEqualTo("tool");
        assertThat(result.get("content").toString()).contains("[Mara Venn - full entry]", "Secret of").doesNotContain("Borin");
        ChatMessage part = chatMessageService.find(run.getMessage().getId());
        assertThat(part.getResponse()).isEqualTo("Mara came in.");
        assertThat(part.getOriginalResponse()).isEqualTo("Mara came in.");
        assertThat(part.getResponseReasoning()).contains("Let me check Mara.");
        assertThat(used(part, mara)).matches(used -> used.brief() && used.opened() > 0);
        assertThat(used(part, borin)).matches(used -> used.brief() && used.opened() == 0);
    }

    @Test
    void roomForTheContentsIsReservedUpToATenth() throws Exception {
        Lorebook world = lorebook();
        entry(world, "Small", "nothing", "BRIEF");
        AtomicLong reserved = new AtomicLong();
        Manuscript book = book(world);
        onEvent(Events.AFTER_PROCESS_LOREBOOK, book, e -> reserved.set(e.getPrePromptData().getReservedTokens()));
        llm.enqueue(MockLLMResponse.text("a"));
        write(book, "go");
        assertThat(reserved.get()).isBetween(1L, 20L);

        entry(world, "Huge", "nothing", "BRIEF", e -> e.setPayload("many words of lore ".repeat(20_000)));
        llm.enqueue(MockLLMResponse.text("b"));
        write(book, "go");
        assertThat(reserved.get()).isEqualTo(com.github.enerccio.llm.commons.domain.components.TokenLimits.promptTokens(ai, protocol) / 10);
    }

    @Test
    void theScanDepthReadsWhatThePromptGets() throws Exception {
        Lorebook world = lorebook();
        world.setScanDepth(1);
        world = lorebookService.save(world);
        entry(world, "Mara", "", "BRIEF of the guild", e -> e.setPayload("Lives at the harbour."));
        entry(world, "Guild", "guild", null);
        entry(world, "Harbour", "harbour", null);
        llm.enqueue(MockLLMResponse.text("a"));

        write(book(world), "go");

        assertThat(prompt(llm.lastCompletionRequest())).contains("FULL Guild").doesNotContain("FULL Harbour");
    }

    @Test
    void offersAreFoundByNameAndNamedApart() {
        OfferedLore offered = new OfferedLore();
        assertThat(offered.offer("1", "Mara Venn", "one", 1).label()).isEqualTo("Mara Venn");
        assertThat(offered.offer("2", "mara  venn", "two", 1).label()).isEqualTo("mara venn (2)");
        offered.offer("3", "Borin", "three", 1);

        assertThat(offered.open(List.of("bor"))).contains("three");
        // two entries have it: neither is guessed
        assertThat(offered.open(List.of("mara"))).doesNotContain("one", "two").contains("Mara Venn; mara venn (2); Borin");
        assertThat(offered.open(null)).contains("The entries that can be opened");
        assertThat(offered.opened()).extracting(OfferedLore.Offer::entry).containsExactly("3");
    }

    @Test
    void theShortVersionIsOutOfDateWhenTheContentChanges() throws Exception {
        LorebookEntry entry = entry(lorebook(), "Mara", "", "BRIEF");
        assertThat(entry.isShortVersionOutdated()).isFalse();
        entry.setPayload("Dead now.");
        entry = lorebookEntryService.find(lorebookEntryService.save(entry).getId());
        assertThat(entry.isShortVersionOutdated()).isTrue();
        entry.confirmShortVersion();
        assertThat(entry.isShortVersionOutdated()).isFalse();
    }

    @Test
    void usageStoredBeforeShortVersionsIsReadAsFull() {
        LoreUsage usage = LoreUsage.fromJson("{\"entries\":[{\"entry\":\"x\",\"tokens\":12,\"depth\":1}]}");
        assertThat(usage.getEntries()).containsExactly(new LoreUsage.Used("x", 12, 1));
    }
}
