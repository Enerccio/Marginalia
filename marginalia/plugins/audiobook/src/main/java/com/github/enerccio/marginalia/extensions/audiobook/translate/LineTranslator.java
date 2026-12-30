package com.github.enerccio.marginalia.extensions.audiobook.translate;

import java.util.List;

/** Who translates the lines: the Real Language Translator, found at run time ({@code RealLanguageBridge}), or a fake in the tests. One call is one request. */
@FunctionalInterface
public interface LineTranslator {

    /** A line before the ones to translate, with its translation. */
    record Before(SourceLine line, String translation) {
    }

    /** @return the translations in the order of the lines, null for a line the model left out */
    List<String> translate(List<Before> before, List<SourceLine> lines) throws Exception;
}
