package com.github.enerccio.marginalia.domain.service.impl;

import com.github.enerccio.llm.commons.bound.ThreadCopyRequestAttributes;
import com.github.enerccio.llm.commons.bound.ThreadCopyRequestAttributes.InRequestScope;
import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.domain.model.impl.Protocol;
import com.github.enerccio.llm.commons.domain.service.*;
import com.github.enerccio.llm.commons.domain.service.InferenceService.ChunkType;
import com.github.enerccio.llm.commons.domain.service.InferenceService.InferenceAsyncCallback;
import com.github.enerccio.llm.commons.domain.service.InferenceService.InferenceAsyncController;
import com.github.enerccio.llm.commons.domain.service.inference.LLMChatMessage;
import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.marginalia.domain.collections.ContentRating;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;
import com.github.enerccio.marginalia.domain.service.ContentGate;
import com.github.enerccio.marginalia.domain.service.LoreImages;
import com.github.enerccio.marginalia.domain.service.ShortVersionService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.request.RequestAttributes;

import java.util.List;

public class ShortVersionServiceImpl implements ShortVersionService {

    private static final String SESSION = "lore-short-version";

    private static final String INSTRUCTIONS = """
            You write the short version of one entry of a novel's lorebook. The model that writes the novel gets only the short version \
            as long as the entry is not needed, and opens the full entry when it is, so the short version has to say two things: \
            who or what this is, and when the full entry is worth opening.

            - One to three sentences, 60 words at the most, in the language of the entry.
            - First who or what it is (for a person: gender, role and the tie to the other characters), then what a writer would get \
            wrong without knowing it: whether they are alive, what must not be revealed, what they can not do.
            - Leave out the looks, the history and the details, but name what the full entry holds ("the full entry has her looks and her past").
            - Keep names as they are written. Leave out template expressions such as {{user}} or {{#if}}.
            - Only what the entry says. Answer with the text of the short version alone, no title and no comment.""";

    @Autowired
    private InferenceServices inferenceServices;

    @Autowired
    private ContentGate contentGate;

    @Override
    public boolean canWrite(LorebookEntry entry, AI ai) throws Exception {
        return !source(entry, ai).isBlank();
    }

    private String source(LorebookEntry entry, AI ai) {
        ContentRating own = entry.getRating() == null ? ContentRating.GENERAL : entry.getRating();
        ContentRating limit = contentGate.limitOf(ai);
        if (limit != null && entry.getLorebook() != null && !limit.allows(entry.getLorebook().getRating())) {
            return "";
        }
        return StringUtils.defaultString(LoreImages.strip(entry.getText(ContentRating.stricter(own, limit))));
    }

    @Override
    public CancellationToken write(LorebookEntry entry, AI ai, Protocol protocol, Callback callback) throws Exception {
        String source = source(entry, ai);
        if (source.isBlank()) {
            return null;
        }
        List<LLMChatMessage> payload = List.of(LLMChatMessage.of(LLMRole.SYSTEM, INSTRUCTIONS),
                LLMChatMessage.of(LLMRole.USER, "Entry: " + StringUtils.defaultString(entry.getName()) + "\n\n" + source.strip()));
        CancellationToken token = new CancellationToken();
        RequestAttributes attributes = ThreadCopyRequestAttributes.create();
        InferenceAsyncCallback inference = new InferenceAsyncCallback() {

            private final StringBuilder text = new StringBuilder();

            @Override
            public void onChunk(InferenceAsyncController controller, ChunkType type, String chunk) throws Exception {
                if (type == ChunkType.RESPONSE) {
                    text.append(chunk);
                    callback.onProgress(text.toString());
                }
                controller.continueInference();
            }

            @Override
            public void onCompletion() {
                finish();
            }

            @Override
            public void onCancel() {
                finish();
            }

            private void finish() {
                try (InRequestScope _ = new InRequestScope(attributes)) {
                    callback.onFinished(text.toString().strip());
                }
            }

            @Override
            public void onError(Throwable error) {
                try (InRequestScope _ = new InRequestScope(attributes)) {
                    callback.onError(error);
                }
            }

            @Override
            public boolean isDead() {
                return token.isCancelled();
            }
        };
        try (InferenceSession _ = InferenceSession.open(SESSION)) {
            token.onCancel(inferenceServices.forAIOrThrow(ai).stream(payload, protocol, inference)::cancel);
        }
        return token;
    }
}
