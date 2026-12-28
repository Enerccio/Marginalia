package com.github.enerccio.marginalia.domain.service.impl.generation;

import com.github.enerccio.llm.commons.domain.service.function.FunctionContinuation;
import com.github.enerccio.llm.commons.domain.traits.LLMFunction;
import com.github.enerccio.llm.commons.domain.traits.LLMParam;
import com.github.enerccio.marginalia.domain.service.impl.generation.dto.OfferedLore;

import java.util.List;

/**
 * What the model may call while it writes a part whose prompt has lore entries in short ({@link OfferedLore}).
 */
public interface OpenLoreFunction {

    @LLMFunction(name = OfferedLore.FUNCTION, description = "Gives the full text of lore entries that you have only as a short version (they are marked "
            + "'short version'). Open an entry when the part you are about to write needs more than the short version says: the character is in "
            + "the scene, the place is where it happens, the thing is used. Do not open an entry that is only mentioned, and do not open entries "
            + "just in case. Call this before you write anything, with all the entries you need in one call.")
    void openLore(FunctionContinuation<String> done,
                  @LLMParam(name = "names", description = "The names of the entries as they stand in the brackets") List<String> names) throws Exception;
}
