package com.github.enerccio.marginalia.domain.service.impl.commands.manuscript.read;

import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.domain.service.command.CommandContext;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.util.ArrayList;
import java.util.List;

/**
 * {@code /list-swipes part [branch]}: the alternatives of a part, with the branch that shows each of them.
 * Changes nothing; the answer is JSON text, see {@link ManuscriptReadSupport}.
 */
public class ListSwipesCommand extends ManuscriptReadSupport {

    static final String NAME = "list-swipes";

    @Command(commandName = NAME,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "part", type = String.class)}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_LIST_SWIPES,
            description = M_L.DESC_COMMAND_LIST_SWIPES,
            llmDescription = M_L.DESC_COMMAND_LIST_SWIPES_LLM,
            parameters = @MarginaliaParameterText(name = "part", description = M_L.DESC_COMMAND_PART_PARAM),
            returns = M_L.DESC_COMMAND_LIST_SWIPES_RETURN)
    public void listSwipes(CommandContext context) throws Exception {
        listSwipes(context, ref(context, "part"), null);
    }

    @Command(commandName = NAME,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "part", type = String.class),
                    @CommandParameter(name = "branch", type = String.class)}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_LIST_SWIPES,
            description = M_L.DESC_COMMAND_LIST_SWIPES,
            llmDescription = M_L.DESC_COMMAND_LIST_SWIPES_LLM,
            parameters = {@MarginaliaParameterText(name = "part", description = M_L.DESC_COMMAND_PART_PARAM),
                    @MarginaliaParameterText(name = "branch", description = M_L.DESC_COMMAND_BRANCH_PARAM)},
            returns = M_L.DESC_COMMAND_LIST_SWIPES_RETURN)
    public void listSwipesBranch(CommandContext context) throws Exception {
        listSwipes(context, ref(context, "part"), ref(context, "branch"));
    }

    private void listSwipes(CommandContext context, String position, String branch) throws Exception {
        Book book = new Book(context);
        Book.Located at = book.locate(position, branch);
        ChatMessage message = at.message();
        StoryTree tree = book.tree();

        List<ChatMessage> swipes = new ArrayList<>(chatMessageService.getSwipesForMessage(message));
        swipes.removeIf(ChatMessage::isDeleted);
        swipes.sort(StoryTree.CREATED);
        JsonArray list = new JsonArray();
        int number = 0;
        for (ChatMessage swipe : swipes) {
            number++;
            JsonObject row = new JsonObject();
            row.addProperty("handle", swipe.getUuid());
            row.addProperty("swipe", number);
            row.addProperty("shown", swipe.getId().equals(message.getId()));
            row.addProperty("words", swipe.getWordCount());
            row.addProperty("preview", preview(swipe.getResponse(), PREVIEW_LENGTH));
            // the branch that shows the swipe, to read it with get-part
            ChatMessage known = tree.byId.get(swipe.getId());
            if (known != null) {
                row.addProperty("branch", tree.branchOf(known));
            }
            list.add(row);
        }
        JsonObject result = new JsonObject();
        result.addProperty("handle", message.getUuid());
        result.addProperty("position", at.position());
        result.add("swipes", list);
        answer(context, result);
    }
}
