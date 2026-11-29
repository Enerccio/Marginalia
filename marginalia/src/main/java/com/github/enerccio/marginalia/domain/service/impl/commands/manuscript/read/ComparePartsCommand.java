package com.github.enerccio.marginalia.domain.service.impl.commands.manuscript.read;

import com.github.enerccio.marginalia.domain.model.impl.ChatMessage;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.llm.commons.domain.service.command.CommandContext;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.github.enerccio.llm.commons.utils.TextDiff;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

/**
 * {@code /compare-parts a b [branchA [branchB]]}: the sentences that differ between two parts (two swipes, for one), {@code b} 0 compares part {@code a} with the text the model produced first.
 * Changes nothing; the answer is JSON text, see {@link ManuscriptReadSupport}.
 */
public class ComparePartsCommand extends ManuscriptReadSupport {

    static final String NAME = "compare-parts";

    /** The most changes that are shown, and the length of their text. */
    static final int MAX_DIFF_LINES = 200;
    static final int MAX_DIFF_LINE_LENGTH = 300;

    @Command(commandName = NAME,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "a", type = String.class),
                    @CommandParameter(name = "b", type = String.class)}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_COMPARE_PARTS,
            description = M_L.DESC_COMMAND_COMPARE_PARTS,
            llmDescription = M_L.DESC_COMMAND_COMPARE_PARTS_LLM,
            parameters = {@MarginaliaParameterText(name = "a", description = M_L.DESC_COMMAND_PART_A_PARAM),
                    @MarginaliaParameterText(name = "b", description = M_L.DESC_COMMAND_PART_B_PARAM)},
            returns = M_L.DESC_COMMAND_COMPARE_PARTS_RETURN)
    public void compareParts(CommandContext context) throws Exception {
        comparePartsImpl(context, ref(context, "a"), ref(context, "b"), null, null);
    }

    @Command(commandName = NAME,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "a", type = String.class),
                    @CommandParameter(name = "b", type = String.class),
                    @CommandParameter(name = "branchA", type = String.class)}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_COMPARE_PARTS,
            description = M_L.DESC_COMMAND_COMPARE_PARTS,
            llmDescription = M_L.DESC_COMMAND_COMPARE_PARTS_LLM,
            parameters = {@MarginaliaParameterText(name = "a", description = M_L.DESC_COMMAND_PART_A_PARAM),
                    @MarginaliaParameterText(name = "b", description = M_L.DESC_COMMAND_PART_B_PARAM),
                    @MarginaliaParameterText(name = "branchA", description = M_L.DESC_COMMAND_BRANCH_A_PARAM)},
            returns = M_L.DESC_COMMAND_COMPARE_PARTS_RETURN)
    public void comparePartsBranchA(CommandContext context) throws Exception {
        comparePartsImpl(context, ref(context, "a"), ref(context, "b"), ref(context, "branchA"), null);
    }

    @Command(commandName = NAME,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "a", type = String.class),
                    @CommandParameter(name = "b", type = String.class),
                    @CommandParameter(name = "branchA", type = String.class),
                    @CommandParameter(name = "branchB", type = String.class)}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_COMPARE_PARTS,
            description = M_L.DESC_COMMAND_COMPARE_PARTS,
            llmDescription = M_L.DESC_COMMAND_COMPARE_PARTS_LLM,
            parameters = {@MarginaliaParameterText(name = "a", description = M_L.DESC_COMMAND_PART_A_PARAM),
                    @MarginaliaParameterText(name = "b", description = M_L.DESC_COMMAND_PART_B_PARAM),
                    @MarginaliaParameterText(name = "branchA", description = M_L.DESC_COMMAND_BRANCH_A_PARAM),
                    @MarginaliaParameterText(name = "branchB", description = M_L.DESC_COMMAND_BRANCH_B_PARAM)},
            returns = M_L.DESC_COMMAND_COMPARE_PARTS_RETURN)
    public void comparePartsBranchB(CommandContext context) throws Exception {
        comparePartsImpl(context, ref(context, "a"), ref(context, "b"), ref(context, "branchA"), ref(context, "branchB"));
    }

    private void comparePartsImpl(CommandContext context, String a, String b, String branchA, String branchB)
            throws Exception {
        Book book = new Book(context);
        Book.Located locatedFirst = book.locate(a, branchA);
        ChatMessage first = locatedFirst.message();
        // part 0 stands for the text the model produced first, before the author edited it
        boolean original = b != null && b.strip().equals("0");
        Book.Located locatedSecond = original ? null : book.locate(b, branchB == null ? branchA : branchB);
        ChatMessage second = original ? null : locatedSecond.message();
        if (original && first.getOriginalResponse() == null) {
            throw new IllegalArgumentException(loc.getValue(M_L.ERROR_COMMAND_NO_ORIGINAL_RESPONSE));
        }
        String oldText = original ? first.getOriginalResponse() : first.getResponse();
        String newText = original ? first.getResponse() : second.getResponse();

        TextDiff.Result diff = TextDiff.diff(oldText, newText);
        if (diff == null) {
            throw new IllegalArgumentException(loc.getValue(M_L.ERROR_COMMAND_TOO_LARGE_TO_COMPARE));
        }
        JsonObject result = new JsonObject();
        result.addProperty("a", locatedFirst.position());
        result.addProperty("aHandle", first.getUuid());
        result.addProperty("b", original ? 0 : locatedSecond.position());
        if (!original) {
            result.addProperty("bHandle", second.getUuid());
        }
        result.addProperty("identical", diff.identical());
        result.addProperty("removed", diff.changes().stream().filter(c -> !c.added()).count());
        result.addProperty("added", diff.changes().stream().filter(TextDiff.Change::added).count());
        result.addProperty("sentencesA", diff.oldUnits());
        result.addProperty("sentencesB", diff.newUnits());
        JsonArray lines = new JsonArray();
        for (TextDiff.Change change : diff.changes()) {
            if (lines.size() >= MAX_DIFF_LINES) {
                break;
            }
            JsonObject line = new JsonObject();
            line.addProperty("change", change.added() ? "+" : "-");
            line.addProperty("sentence", change.index());
            line.addProperty("text", preview(change.text(), MAX_DIFF_LINE_LENGTH));
            lines.add(line);
        }
        result.addProperty("truncated", diff.changes().size() > lines.size());
        result.add("changes", lines);
        answer(context, result);
    }
}
