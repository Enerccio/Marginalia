package com.github.enerccio.marginalia.domain.agents;

import com.github.enerccio.marginalia.domain.collections.AgentRunStatus;
import com.github.enerccio.marginalia.domain.collections.DestructiveCommandMode;
import com.github.enerccio.llm.commons.domain.collections.ReasoningPassthrough;
import com.github.enerccio.llm.commons.domain.service.inference.LLMToolCall;
import com.github.enerccio.marginalia.domain.model.AgentModelProfile;
import com.github.enerccio.marginalia.domain.model.impl.Agent;
import com.github.enerccio.marginalia.domain.model.impl.AgentRun;
import com.github.enerccio.marginalia.domain.service.AgentMessageService;
import com.github.enerccio.marginalia.domain.service.AgentRunner;
import com.github.enerccio.marginalia.domain.service.agent.AgentContext;
import com.github.enerccio.marginalia.domain.service.agent.AgentContext.Kind;
import com.github.enerccio.llm.commons.domain.service.inference.LLMChatMessage;
import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.marginalia.test.AgentTestBase;
import com.github.enerccio.llm.commons.test.llm.MockLLMRequest;
import com.github.enerccio.llm.commons.test.llm.MockLLMResponse;
import com.google.gson.JsonElement;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * The context of a run taken apart: what {@code AgentRunner#context} lists is what the model was sent, part by part.
 */
class AgentContextTest extends AgentTestBase {

    @Autowired
    private AgentRunner runner;

    @Autowired
    private AgentMessageService messageService;

    private AgentRun finishedTurn() throws Exception {
        loginAgentUser();
        Agent agent = newAgent(manuscript());
        agent.setSystemPrompt("You are a test agent.");
        agent.setInstructions("Count the parts.");
        agent.setAllowedCommands(List.of("get-book-info"));
        agent.setDestructiveMode(DestructiveCommandMode.DENY);
        agent = agentService.save(agent);
        llm.enqueue(MockLLMResponse.toolCall("get-book-info", "{}"), MockLLMResponse.text("The book is counted."));
        AgentRun run = agentRunService.start(agent);
        runner.run(run);
        long end = System.currentTimeMillis() + 20_000;
        while (System.currentTimeMillis() < end) {
            AgentRun current = agentRunService.find(run.getId());
            if (current.getStatus() == AgentRunStatus.IDLE && !runner.isWorking(current)) {
                return current;
            }
            Thread.sleep(25);
        }
        throw new AssertionError("The run did not end its turn");
    }

    @Test
    void theContextIsTheSystemMessageTheToolsAndTheConversationAsTheModelWasSentThem() throws Exception {
        AgentRun run = finishedTurn();
        MockLLMRequest sent = llm.lastCompletionRequest();

        AgentContext context = runner.context(run);

        List<AgentContext.Part> system = context.parts().stream().filter(part -> part.kind().isSystem()).toList();
        assertThat(system.getFirst().kind()).isEqualTo(Kind.SYSTEM_PROMPT);
        assertThat(system.getFirst().text()).isEqualTo("You are a test agent.");
        assertThat(system).extracting(AgentContext.Part::kind).contains(Kind.INSTRUCTIONS, Kind.NOTE);
        assertThat(String.join("\n\n", system.stream().map(AgentContext.Part::text).toList()))
                .as("the sections joined are the system message that was sent").isEqualTo(sent.getMessages("system").getFirst());

        List<String> toolNames = context.parts().stream().filter(part -> part.kind() == Kind.TOOL).map(AgentContext.Part::title).toList();
        assertThat(toolNames).contains("Tool: get-book-info", "Tool: finish", "Tool: read_file");
        Set<String> sentTools = new java.util.HashSet<>();
        for (JsonElement tool : sent.getBody().getAsJsonArray("tools")) {
            sentTools.add("Tool: " + tool.getAsJsonObject().getAsJsonObject("function").get("name").getAsString());
        }
        assertThat(toolNames).as("the tools of the next request").containsExactlyInAnyOrderElementsOf(sentTools);

        List<AgentContext.Part> conversation = context.parts().stream().filter(part -> !part.kind().isSystem() && part.kind() != Kind.TOOL).toList();
        assertThat(conversation).extracting(AgentContext.Part::kind)
                .containsExactly(Kind.USER, Kind.ASSISTANT, Kind.RESULT, Kind.ASSISTANT);
        assertThat(conversation.get(1).title()).contains("get-book-info");
        assertThat(conversation.get(1).text()).contains("[call ").contains("get-book-info");
        assertThat(conversation.get(2).title()).endsWith("result of get-book-info");
        assertThat(conversation.get(3).text()).isEqualTo("The book is counted.");

        assertThat(context.parts()).allSatisfy(part -> assertThat(part.tokens()).isPositive());
        assertThat(context.estimatedTokens()).isEqualTo(context.parts().stream().mapToLong(AgentContext.Part::tokens).sum());
        assertThat(context.status()).isEqualTo(AgentRunStatus.IDLE);
        assertThat(context.rounds()).isEqualTo(2);
    }

    @Test
    void theMarkdownHoldsEveryPartInACodeFence() throws Exception {
        AgentRun run = finishedTurn();

        String markdown = runner.context(run).toMarkdown();

        assertThat(markdown).startsWith("# Context of the agent")
                .contains("## System message", "### Prompt of the agent", "## Tools (", "### Tool: get-book-info", "## Conversation (4 message(s)")
                .contains("You are a test agent.", "The book is counted.");
        assertThat(markdown).contains("\n```\nYou are a test agent.\n```\n");
    }

    @Test
    void aRunThatDoesNotExistHasNoContext() throws Exception {
        AgentRun run = finishedTurn();
        AgentRun other = new AgentRun();
        other.setUuid("no-such-run");
        assertThat(run).isNotNull();

        assertThatThrownBy(() -> runner.context(other)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> runner.context(null)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void theHistoryTellsWhatTheContextWasMadeOfAtEachAnswer() throws Exception {
        loginAgentUser();
        Agent agent = newAgent(manuscript());
        agent.setSystemPrompt("You are a test agent.");
        agent.setAllowedCommands(List.of("get-book-info"));
        agent = agentService.save(agent);
        AgentRun run = agentRunService.start(agent);
        messageService.append(run, List.of(LLMChatMessage.of(LLMRole.USER, "Count the parts of the book please")));
        messageService.appendAnswer(run, LLMChatMessage.of(LLMRole.ASSISTANT, "The first answer of the agent"), 100, null);
        messageService.append(run, List.of(LLMChatMessage.of(LLMRole.USER, "And once more, count them again")));
        messageService.appendAnswer(run, LLMChatMessage.of(LLMRole.ASSISTANT, "The second answer of the agent"), 220, null);
        messageService.compact(run, LLMChatMessage.of(LLMRole.USER, "Summary of the work so far"), 40);
        messageService.appendAnswer(run, LLMChatMessage.of(LLMRole.ASSISTANT, "The third answer of the agent"), 60, null);

        List<AgentContext.Point> history = runner.context(run).history();

        assertThat(history).extracting(AgentContext.Point::tokens).containsExactly(100L, 220L, 40L, 60L);
        assertThat(history).allSatisfy(point -> {
            assertThat(point.estimated().get(Kind.SYSTEM_PROMPT)).as("the prompt is in every one").isPositive();
            assertThat(point.estimated().get(Kind.TOOL)).as("so are the tools").isPositive();
        });
        assertThat(history.get(0).estimated()).containsKeys(Kind.USER, Kind.ASSISTANT).doesNotContainKeys(Kind.SUMMARY, Kind.RESULT);
        assertThat(history.get(1).estimated().get(Kind.USER)).as("it grows with the conversation").isGreaterThan(history.get(0).estimated().get(Kind.USER));
        assertThat(history.get(1).estimated().get(Kind.ASSISTANT)).isGreaterThan(history.get(0).estimated().get(Kind.ASSISTANT));
        // the summary replaced what was said before it
        assertThat(history.get(2).estimated()).containsKey(Kind.SUMMARY).doesNotContainKeys(Kind.USER, Kind.ASSISTANT);
        assertThat(history.get(3).estimated()).containsKeys(Kind.SUMMARY, Kind.ASSISTANT).doesNotContainKey(Kind.USER);
        assertThat(history.get(3).estimatedTokens()).isLessThan(history.get(1).estimatedTokens());
    }

    /** The context of a turn with a call and its answer, and the start of the next, on an AI that is sent the thinking back as said. */
    private AgentContext contextWithThinking(ReasoningPassthrough mode, boolean nextTurn) throws Exception {
        loginAgentUser();
        Agent agent = newAgent(manuscript());
        agent.setAllowedCommands(List.of("get-book-info"));
        var ai = createAI();
        ai.setReasoningPassthrough(mode);
        aiService.save(ai);
        agent.getModelProfiles().clear();
        agent.getModelProfiles().add(new AgentModelProfile("overseer", ai.getUuid(), protocol().getUuid()));
        agent = agentService.save(agent);
        AgentRun run = agentRunService.start(agent);
        messageService.append(run, List.of(LLMChatMessage.of(LLMRole.USER, "Count the parts")));
        messageService.appendAnswer(run, LLMChatMessage.ofToolCalls(null, List.of(LLMToolCall.of("c1", "get-book-info", "{}"))), 100,
                "I should look at the book before I say anything about it");
        messageService.append(run, List.of(LLMChatMessage.ofToolResult("c1", "A book")));
        if (nextTurn) {
            messageService.append(run, List.of(LLMChatMessage.of(LLMRole.USER, "And now?")));
            messageService.appendAnswer(run, LLMChatMessage.ofToolCalls(null, List.of(LLMToolCall.of("c2", "get-book-info", "{}"))), 200, null);
        }
        return runner.context(run);
    }

    @Test
    void theThinkingIsCountedWhenTheModelIsSentItBack() throws Exception {
        AgentContext none = contextWithThinking(ReasoningPassthrough.NONE, false);
        AgentContext between = contextWithThinking(ReasoningPassthrough.TOOL_CALLS, false);
        AgentContext always = contextWithThinking(ReasoningPassthrough.ALWAYS, false);

        assertThat(none.toMarkdown()).doesNotContain("I should look at the book");
        assertThat(between.toMarkdown()).contains("[thinking]\nI should look at the book");
        assertThat(between.tokens(Kind.ASSISTANT)).isGreaterThan(none.tokens(Kind.ASSISTANT)).isEqualTo(always.tokens(Kind.ASSISTANT));
        assertThat(between.history().getFirst().estimated().get(Kind.ASSISTANT)).isEqualTo(between.tokens(Kind.ASSISTANT));
    }

    @Test
    void theThinkingOfAnEarlierTurnIsCountedOnlyWhenItIsAlwaysSent() throws Exception {
        AgentContext none = contextWithThinking(ReasoningPassthrough.NONE, true);
        AgentContext between = contextWithThinking(ReasoningPassthrough.TOOL_CALLS, true);
        AgentContext always = contextWithThinking(ReasoningPassthrough.ALWAYS, true);

        assertThat(between.tokens(Kind.ASSISTANT)).isEqualTo(none.tokens(Kind.ASSISTANT)).isLessThan(always.tokens(Kind.ASSISTANT));
        // at the first answer its turn was going on, at the second it was over
        assertThat(between.history().get(0).estimated().get(Kind.ASSISTANT)).isGreaterThan(none.history().get(0).estimated().get(Kind.ASSISTANT));
        assertThat(between.history().get(1).estimated().get(Kind.ASSISTANT)).isEqualTo(none.history().get(1).estimated().get(Kind.ASSISTANT));
    }

    @Test
    void whatARewindWentBackOverIsNotInTheContextOfTheLaterAnswers() throws Exception {
        loginAgentUser();
        Agent agent = newAgent(manuscript());
        agent.setAllowedCommands(List.of("get-book-info"));
        agent = agentService.save(agent);
        AgentRun run = agentRunService.start(agent);
        messageService.append(run, List.of(LLMChatMessage.of(LLMRole.USER, "Count the parts of the book please")));
        messageService.appendAnswer(run, LLMChatMessage.of(LLMRole.ASSISTANT, "First"), 100, null);
        messageService.append(run, List.of(LLMChatMessage.of(LLMRole.USER, "And once more, count them again")));
        messageService.appendAnswer(run, LLMChatMessage.of(LLMRole.ASSISTANT, "Second, a rather long answer that costs tokens"), 220, null);
        messageService.rewind(run, 3);
        messageService.appendAnswer(run, LLMChatMessage.of(LLMRole.ASSISTANT, "Another"), 130, null);

        List<AgentContext.Point> history = runner.context(run).history();

        assertThat(history).extracting(AgentContext.Point::tokens).containsExactly(100L, 220L, 130L);
        assertThat(history.get(2).estimated().get(Kind.USER)).as("what the author said stays").isEqualTo(history.get(1).estimated().get(Kind.USER));
        assertThat(history.get(2).estimated().get(Kind.ASSISTANT)).as("the answer that was gone is not counted")
                .isLessThan(history.get(1).estimated().get(Kind.ASSISTANT));
    }

    @Test
    void theMarkdownHasATableOfTheSizesAtEachAnswer() throws Exception {
        AgentRun run = finishedTurn();

        String markdown = runner.context(run).toMarkdown();

        assertThat(markdown).contains("## Size at each answer").contains("| Answer | Reported |");
    }
}
