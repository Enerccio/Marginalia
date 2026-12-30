package com.github.enerccio.marginalia.extensions.reallangtranslator.translate;

import com.github.enerccio.marginalia.extensions.reallangtranslator.model.Glossary;
import com.github.enerccio.marginalia.extensions.reallangtranslator.model.GlossaryEntry;
import com.github.enerccio.marginalia.extensions.reallangtranslator.model.RealLanguage;
import com.github.enerccio.marginalia.extensions.reallangtranslator.model.Script;
import com.github.enerccio.marginalia.extensions.translatorcommon.model.CharacterNote;
import com.github.enerccio.marginalia.extensions.translatorcommon.model.Speakers;
import com.github.enerccio.marginalia.extensions.translatorcommon.translate.ModelJson;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * The request that translates lines of a story one by one, narration and speech, for another extension that reads them aloud (the Audiobook). Unlike
 * {@link TranslationPrompt} everything is translated, whoever speaks: the listener hears the whole story in the language. The language, its rules and the
 * glossary are the ones of the other requests.
 */
public final class LinesTranslation {

    static final String INSTRUCTIONS = """
            You translate a story into %1$s, to be read aloud as an audiobook. You are given LINES of the story in the order they are read: narration, or the words a character says. Translate EVERY line into %1$s, %2$s

            - Give exactly one entry for each line, with the number of the line. Never merge, split, skip or reorder lines.
            - A line can be a part of a sentence, because the words of a character and the narration around them are separate lines ("I know," / she said.). Translate each so that the lines read one after the other are good %1$s.
            - Write it the way a native author would write it, not word for word. The level of speech follows the relationship of the speaker and the listener and the voice of the speaker.
            - Write numbers, dates, times and abbreviations in words, the way they are read aloud.
            - Do not add quotation marks around a line and do not explain anything. Keep markdown marks such as *...* around the same words.
            - A line that is already in %1$s, or that is in an invented language, is copied as it is.

            Answer with one JSON object only, no other text, in this form:
            {"lines":[{"id":1,"text":"..."}]}""";

    private static final Gson GSON = new Gson();

    private LinesTranslation() {
    }

    /**
     * A line of the story.
     *
     * @param text        the words
     * @param speaker     who says it, empty for the narration
     * @param translation the translation of a line that comes before the ones to translate, null for none
     */
    public record Line(String text, String speaker, String translation) {
    }

    /**
     * @param speakers what the book knows of the voices of its characters, null for nothing
     * @param before   the lines before, with their translation (for the names, the tone and who speaks to whom); may be empty
     */
    public static TranslationPrompt.Request build(RealLanguage language, List<GlossaryEntry> glossary, Speakers speakers, List<Line> before, List<Line> lines) {
        StringBuilder all = new StringBuilder();
        before.forEach(line -> all.append(line.text()).append('\n').append(line.speaker()).append('\n'));
        lines.forEach(line -> all.append(line.text()).append('\n').append(line.speaker()).append('\n'));
        List<GlossaryEntry> sent = glossary.size() <= TranslationPrompt.WHOLE_GLOSSARY ? glossary : Glossary.relevant(glossary, all.toString());
        // a voice reads the script of the language; Latin letters are for the eye of a reader
        Script script = language.getScript() == Script.ROMAJI ? Script.KANA_KANJI : language.getScript();
        String system = String.format(INSTRUCTIONS, language.getTongue(), TranslationPrompt.scriptRule(script)) + "\n\n"
                + TranslationPrompt.languageBlock(language) + TranslationPrompt.glossaryBlock(sent);
        StringBuilder user = new StringBuilder();
        String voices = voices(speakers, all.toString());
        if (!voices.isEmpty()) {
            user.append("CHARACTERS:\n").append(voices).append('\n');
        }
        if (!before.isEmpty()) {
            JsonArray earlier = new JsonArray();
            for (Line line : before) {
                JsonObject object = json(line);
                if (line.translation() != null) {
                    object.addProperty("translation", line.translation());
                }
                earlier.add(object);
            }
            user.append("THE LINES BEFORE (for the context; do not translate them again):\n").append(GSON.toJson(earlier)).append("\n\n");
        }
        JsonArray wanted = new JsonArray();
        for (int i = 0; i < lines.size(); i++) {
            JsonObject object = new JsonObject();
            object.addProperty("id", i + 1);
            json(lines.get(i)).entrySet().forEach(entry -> object.add(entry.getKey(), entry.getValue()));
            wanted.add(object);
        }
        user.append("LINES:\n").append(GSON.toJson(wanted)).append('\n');
        return new TranslationPrompt.Request(system, user.toString());
    }

    private static JsonObject json(Line line) {
        JsonObject object = new JsonObject();
        object.addProperty("speaker", line.speaker() == null || line.speaker().isBlank() ? "(narration)" : line.speaker().strip());
        object.addProperty("text", line.text());
        return object;
    }

    /** What the notes of the book say of the characters that are in the lines: gender and voice decide the forms in many languages. */
    private static String voices(Speakers speakers, String text) {
        if (speakers == null) {
            return "";
        }
        String haystack = text.toLowerCase(Locale.ROOT);
        StringBuilder out = new StringBuilder();
        for (CharacterNote note : speakers.getCharacters()) {
            if (note.getName().isBlank() || note.getGender().isBlank() && note.getVoice().isBlank()) {
                continue;
            }
            boolean named = haystack.contains(note.getName().strip().toLowerCase(Locale.ROOT))
                    || note.getAliases().stream().anyMatch(alias -> !alias.isBlank() && haystack.contains(alias.strip().toLowerCase(Locale.ROOT)));
            if (!named) {
                continue;
            }
            List<String> known = new ArrayList<>();
            if (!note.getGender().isBlank()) {
                known.add(note.getGender().strip());
            }
            if (!note.getVoice().isBlank()) {
                known.add("voice: " + note.getVoice().strip());
            }
            out.append("- ").append(note.getName().strip()).append(": ").append(String.join("; ", known)).append('\n');
        }
        return out.toString();
    }

    /**
     * @param count how many lines were asked for
     * @return the translation of each line in their order, null for a line the answer does not have (all of them for an answer that can't be read)
     */
    public static List<String> parse(String raw, int count) {
        String[] texts = new String[count];
        String json = ModelJson.object(raw);
        if (json != null) {
            try {
                JsonElement lines = JsonParser.parseString(json).getAsJsonObject().get("lines");
                for (JsonElement element : lines == null || !lines.isJsonArray() ? new JsonArray() : lines.getAsJsonArray()) {
                    read(element, texts);
                }
            } catch (RuntimeException e) {
                // not JSON: what was read so far counts, the rest is asked for again by the caller
            }
        }
        List<String> result = new ArrayList<>();
        for (String text : texts) {
            result.add(text);
        }
        return result;
    }

    private static void read(JsonElement element, String[] texts) {
        try {
            JsonObject line = element.getAsJsonObject();
            int index = line.get("id").getAsInt() - 1;
            String text = line.get("text").getAsString().strip();
            // the first answer for a line wins
            if (index >= 0 && index < texts.length && texts[index] == null && !text.isEmpty()) {
                texts[index] = text;
            }
        } catch (RuntimeException e) {
            // an entry without a number or a text is left out
        }
    }
}
