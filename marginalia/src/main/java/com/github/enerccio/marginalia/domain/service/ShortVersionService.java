package com.github.enerccio.marginalia.domain.service;

import com.github.enerccio.llm.commons.domain.model.impl.AI;
import com.github.enerccio.llm.commons.domain.model.impl.Protocol;
import com.github.enerccio.llm.commons.domain.service.CancellationToken;
import com.github.enerccio.marginalia.domain.model.impl.LorebookEntry;

/**
 * Lets a model write the short version of a lore entry ({@link LorebookEntry#getShortVersion}) from its content. Nothing is
 * saved: the author reads the draft and uses it.
 */
public interface ShortVersionService {

    /** Told about the draft, on the thread of the request. */
    interface Callback {

        /** The text so far. */
        void onProgress(String text);

        /** The model is done, or was stopped: the text that arrived. */
        void onFinished(String text);

        void onError(Throwable error);
    }

    /**
     * Whether the entry has something to write from: a content the model may get, without the sections rated above the entry
     * (whoever gets the entry gets the short version, so nothing of them may be in it).
     */
    boolean canWrite(LorebookEntry entry, AI ai) throws Exception;

    /**
     * Asks the model for a short version of the content of the entry.
     *
     * @param protocol null for the settings of the AI
     * @return stops the request, null when there is nothing to write from ({@link #canWrite})
     */
    CancellationToken write(LorebookEntry entry, AI ai, Protocol protocol, Callback callback) throws Exception;
}
