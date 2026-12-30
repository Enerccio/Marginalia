package com.github.enerccio.marginalia.extensions.reallangtranslator;

import com.github.enerccio.llm.commons.domain.service.OsgiService;
import com.github.enerccio.llm.commons.extensions.ApplicationExtension;
import com.github.enerccio.llm.commons.extensions.ExtensionService;
import com.github.enerccio.marginalia.domain.model.impl.Manuscript;
import org.osgi.framework.Bundle;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;

/** Stands in for the Real Language Translator in the tests: the bridge finds it by the name of the class. The methods are the ones the real one offers. */
public class ReallangTranslatorExtension implements ApplicationExtension {

    public List<Map<String, String>> before;
    public List<Map<String, String>> lines;

    @Override
    public void onExtensionLoad(Bundle bundle, OsgiService parentService, ExtensionService extensionService) {
    }

    @Override
    public void onExtensionUnload(Bundle bundle, OsgiService parentService, ExtensionService extensionService) {
    }

    public List<Map<String, String>> lineLanguages() {
        return List.of(Map.of("id", "g", "name", "Deutsch", "tongue", "German", "script", "Latin"));
    }

    public List<String> translateLines(Manuscript book, String languageId, List<Map<String, String>> before, List<Map<String, String>> lines, BooleanSupplier stopped,
                                       BiConsumer<Boolean, String> chunks) {
        this.before = before;
        this.lines = lines;
        if (chunks != null) {
            chunks.accept(false, "[1] ...");
        }
        if (stopped != null && stopped.getAsBoolean()) {
            throw new CancellationException();
        }
        return lines.stream().map(line -> languageId + ":" + line.get("text")).toList();
    }
}
