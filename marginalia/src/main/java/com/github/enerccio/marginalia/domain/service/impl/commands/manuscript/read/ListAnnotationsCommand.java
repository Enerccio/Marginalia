package com.github.enerccio.marginalia.domain.service.impl.commands.manuscript.read;

import com.github.enerccio.marginalia.domain.collections.AnnotationStatus;
import com.github.enerccio.marginalia.loc.M_L;
import com.github.enerccio.marginalia.domain.model.impl.Annotation;
import com.github.enerccio.llm.commons.domain.service.command.CommandContext;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.util.*;

/**
 * {@code /list-annotations [status [part [offset [limit]]]]}: the annotations of the book or of a part, the open ones unless a
 * status is given. Changes nothing; the answer is JSON text, see {@link ManuscriptReadSupport}.
 */
public class ListAnnotationsCommand extends ManuscriptReadSupport {

    static final String NAME = "list-annotations";

    @Command(commandName = NAME,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            signature = @CommandParameterSignature,
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_LIST_ANNOTATIONS,
            description = M_L.DESC_COMMAND_LIST_ANNOTATIONS,
            llmDescription = M_L.DESC_COMMAND_LIST_ANNOTATIONS_LLM,
            returns = M_L.DESC_COMMAND_LIST_ANNOTATIONS_RETURN)
    public void listAnnotations(CommandContext context) throws Exception {
        listAnnotations(context, null, null, null, null);
    }

    @Command(commandName = NAME,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "status", type = String.class, optional = true, defaultValue = "open")}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_LIST_ANNOTATIONS,
            description = M_L.DESC_COMMAND_LIST_ANNOTATIONS,
            llmDescription = M_L.DESC_COMMAND_LIST_ANNOTATIONS_LLM,
            parameters = @MarginaliaParameterText(name = "status", description = M_L.DESC_COMMAND_ANNOTATION_STATUS_FILTER_PARAM),
            returns = M_L.DESC_COMMAND_LIST_ANNOTATIONS_RETURN)
    public void listAnnotationsStatus(CommandContext context) throws Exception {
        listAnnotations(context, ref(context, "status"), null, null, null);
    }

    @Command(commandName = NAME,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "status", type = String.class, optional = true, defaultValue = "open"),
                    @CommandParameter(name = "part", type = String.class, optional = true)}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_LIST_ANNOTATIONS,
            description = M_L.DESC_COMMAND_LIST_ANNOTATIONS,
            llmDescription = M_L.DESC_COMMAND_LIST_ANNOTATIONS_LLM,
            parameters = {@MarginaliaParameterText(name = "status", description = M_L.DESC_COMMAND_ANNOTATION_STATUS_FILTER_PARAM),
                    @MarginaliaParameterText(name = "part", description = M_L.DESC_COMMAND_ANNOTATION_FILTER_PART_PARAM)},
            returns = M_L.DESC_COMMAND_LIST_ANNOTATIONS_RETURN)
    public void listAnnotationsPart(CommandContext context) throws Exception {
        listAnnotations(context, ref(context, "status"), ref(context, "part"), null, null);
    }

    @Command(commandName = NAME,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "status", type = String.class, optional = true, defaultValue = "open"),
                    @CommandParameter(name = "part", type = String.class, optional = true),
                    @CommandParameter(name = "offset", type = Integer.class, optional = true, defaultValue = "0", min = "0")}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_LIST_ANNOTATIONS,
            description = M_L.DESC_COMMAND_LIST_ANNOTATIONS,
            llmDescription = M_L.DESC_COMMAND_LIST_ANNOTATIONS_LLM,
            parameters = {@MarginaliaParameterText(name = "status", description = M_L.DESC_COMMAND_ANNOTATION_STATUS_FILTER_PARAM),
                    @MarginaliaParameterText(name = "part", description = M_L.DESC_COMMAND_ANNOTATION_FILTER_PART_PARAM),
                    @MarginaliaParameterText(name = "offset", description = M_L.DESC_COMMAND_OFFSET_PARAM)},
            returns = M_L.DESC_COMMAND_LIST_ANNOTATIONS_RETURN)
    public void listAnnotationsOffset(CommandContext context) throws Exception {
        listAnnotations(context, ref(context, "status"), ref(context, "part"), context.get("offset", Integer.class), null);
    }

    @Command(commandName = NAME,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "status", type = String.class, optional = true, defaultValue = "open"),
                    @CommandParameter(name = "part", type = String.class, optional = true),
                    @CommandParameter(name = "offset", type = Integer.class, optional = true, defaultValue = "0", min = "0"),
                    @CommandParameter(name = "limit", type = Integer.class, optional = true, defaultValue = "50", min = "1", max = "200")}),
            returns = @CommandReturn(name = "result", type = String.class))
    @MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_LIST_ANNOTATIONS,
            description = M_L.DESC_COMMAND_LIST_ANNOTATIONS,
            llmDescription = M_L.DESC_COMMAND_LIST_ANNOTATIONS_LLM,
            parameters = {@MarginaliaParameterText(name = "status", description = M_L.DESC_COMMAND_ANNOTATION_STATUS_FILTER_PARAM),
                    @MarginaliaParameterText(name = "part", description = M_L.DESC_COMMAND_ANNOTATION_FILTER_PART_PARAM),
                    @MarginaliaParameterText(name = "offset", description = M_L.DESC_COMMAND_OFFSET_PARAM),
                    @MarginaliaParameterText(name = "limit", description = M_L.DESC_COMMAND_LIMIT_PARAM)},
            returns = M_L.DESC_COMMAND_LIST_ANNOTATIONS_RETURN)
    public void listAnnotationsLimit(CommandContext context) throws Exception {
        listAnnotations(context, ref(context, "status"), ref(context, "part"), context.get("offset", Integer.class),
                context.get("limit", Integer.class));
    }

    private void listAnnotations(CommandContext context, String status, String part, Integer offset, Integer limit) throws Exception {
        Book book = new Book(context);
        Set<AnnotationStatus> wanted = statuses(status);
        Map<Long, Integer> positions = book.positions();

        List<Annotation> found;
        if (part == null || part.isBlank()) {
            found = new ArrayList<>(annotationService.listForManuscript(book.manuscript));
            // the story first, in its order, then the parts of the other branches
            found.sort(Comparator.comparingInt((Annotation a) -> positions.getOrDefault(a.getPartId(), Integer.MAX_VALUE))
                    .thenComparing(Annotation::getPartId)
                    .thenComparingInt(a -> a.getStart() == null ? -1 : a.getStart())
                    .thenComparing(Annotation::getId));
        } else {
            found = annotationService.listForPart(book.manuscript, book.locate(part, null).message());
        }
        found.removeIf(annotation -> !wanted.contains(annotation.getStatus()));

        int from = Math.min(Math.max(offset == null ? 0 : offset, 0), found.size());
        int to = Math.min(found.size(), from + limit(limit));
        JsonArray rows = new JsonArray();
        for (Annotation annotation : found.subList(from, to)) {
            rows.add(describe(annotation, book));
        }
        JsonObject result = new JsonObject();
        result.addProperty("total", found.size());
        result.addProperty("offset", from);
        result.add("annotations", rows);
        result.addProperty("truncated", to < found.size());
        answer(context, result);
    }

    /**
     * The statuses a filter names: open when none is given, every one for {@code all}.
     */
    private Set<AnnotationStatus> statuses(String status) {
        if (status == null || status.isBlank()) {
            return EnumSet.of(AnnotationStatus.OPEN);
        }
        if (status.strip().equalsIgnoreCase("all")) {
            return EnumSet.allOf(AnnotationStatus.class);
        }
        return EnumSet.of(parseStatus(status, loc));
    }

    /**
     * The status the text names.
     *
     * @throws IllegalArgumentException when it names none
     */
    static AnnotationStatus parseStatus(String status, com.github.enerccio.llm.commons.loc.Localization loc) {
        for (AnnotationStatus value : AnnotationStatus.values()) {
            if (value.name().equalsIgnoreCase(status.strip())) {
                return value;
            }
        }
        throw new IllegalArgumentException(String.format(loc.getValue(M_L.ERROR_COMMAND_ANNOTATION_STATUS), status,
                Arrays.stream(AnnotationStatus.values()).map(value -> value.name().toLowerCase(Locale.ROOT)).toList()));
    }
}
