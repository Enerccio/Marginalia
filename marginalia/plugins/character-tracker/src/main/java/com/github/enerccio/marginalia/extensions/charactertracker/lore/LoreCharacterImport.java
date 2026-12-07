package com.github.enerccio.marginalia.extensions.charactertracker.lore;

import com.fasterxml.jackson.databind.JsonNode;
import com.github.enerccio.llm.commons.domain.service.inference.LLMChatMessage;
import com.github.enerccio.llm.commons.domain.service.inference.LLMRole;
import com.github.enerccio.llm.commons.domain.service.structured.StructuredOutputs;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterBook;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterRelation;
import com.github.enerccio.marginalia.extensions.charactertracker.model.RelationDirection;
import com.github.enerccio.marginalia.extensions.charactertracker.model.StoryCharacter;
import com.github.enerccio.marginalia.extensions.charactertracker.service.CharacterTrackerService;
import org.apache.commons.lang3.StringUtils;

import java.util.*;
import java.util.function.ToLongFunction;

/**
 * The import of characters from the lore with a model: the requests (the lorebook entries in parts that fit the model, the
 * prompt with the format of the answer), the answers read from JSON and gathered over the requests, and what they add to the
 * characters of the book. The characters are matched by name (ignoring case and spaces), so nothing is imported twice.
 */
public final class LoreCharacterImport {

    /** The prompt when the user set none: what to look for and what to write. The format of the answer follows it. */
    public static final String DEFAULT_PROMPT = """
            You read the lorebook of a story: entries about its world, its people, places and things. Find the characters in the \
            entries: people and other beings that think and act (also animals, spirits, gods, machines with a mind). Places, \
            objects, factions, peoples and events are not characters. A character may have an entry of its own or only be \
            mentioned in the entry of something else.

            For each character write:
            - name: as the lore calls it most often, the full name when it has one; a title alone only when the lore has no name
            - tagline: a few words on who it is (role, title, occupation), as a tagline under its name
            - note: what the lore says about it that matters for writing it: appearance, personality, history, abilities, goals, \
            secrets; a few sentences, only what the lore says, nothing invented
            - color: a background color for its card that suits it (its hair, clothes, element or nature)

            Write the tagline and the note in the language of the entries.""";

    /** What the answer looks like, added after the prompt. */
    static final String FORMAT = """
            Answer with JSON in the given format and nothing else. "characters" is the list of the characters, each with "name", \
            "tagline" ("" when unknown), "note" ("" when the lore says nothing more) and "color" ("#rrggbb"). Each character is in \
            the list once, even when several entries talk about it.""";

    /** The relationships in the answer, added after {@link #FORMAT} when they are imported too. */
    static final String RELATIONS_FORMAT = """
            "relationships" is the list of the relationships between the characters that the lore tells of: family, love, \
            friendship, rivalry, enmity, work, rank, teaching... Each has "source" and "target" (names of characters exactly as \
            written in "characters" or in the list of the known characters), "mutual" (true when it is the same both ways: \
            friends, siblings, rivals; false when it goes from source to target: employs, serves, mentor of, father of), "name" \
            (a few words read from source to target, e.g. "father of", "employs"; a mutual one is named so it reads the same both \
            ways, e.g. "spouses", "friends", "siblings") and "tagline" (a few words more, "" \
            for none). Name each relationship once: not "A father of B" and also "B son of A".""";

    /** The list of the characters the earlier requests found and the tracker has, before the entries. */
    static final String KNOWN = """
            Known characters (write a character of this list with the same name; add it to your answer only when these entries \
            tell something new about it):""";

    static final String ENTRIES = "Lorebook entries:";

    /** Tokens of the entries of one request when the model's context is not known and the settings name no limit. */
    public static final long UNKNOWN_CONTEXT_ENTRY_TOKENS = 8000;

    /** Tokens of the entries of one request at the least, even when the model's context is small. */
    public static final long MIN_ENTRY_TOKENS = 1000;

    /** Room for the prompt, the format, the known characters and the headers of the messages. */
    static final long PROMPT_RESERVE = 3000;

    private LoreCharacterImport() {
    }

    /** A lorebook entry as it is sent: its name and its content. */
    public record LoreText(String name, String content) {

        /** The entry as the model reads it. */
        String render() {
            return "### " + StringUtils.defaultString(name).strip() + "\n" + StringUtils.defaultString(content).strip();
        }
    }

    // ---- the requests

    /**
     * How many tokens of entries one request takes: the model's context without its answer and the prompt, at most
     * {@code limit} when the user set one, at least {@link #MIN_ENTRY_TOKENS}. When the context is not known: the limit, else
     * {@link #UNKNOWN_CONTEXT_ENTRY_TOKENS}.
     *
     * @param maxContext       the context of the model, null when not known
     * @param maxCompletion    the tokens of its answer, null when not known
     * @param limit            the most tokens of entries per request the user wants, null or 0 for no limit
     */
    public static long entryBudget(Integer maxContext, Integer maxCompletion, Integer limit) {
        boolean limited = limit != null && limit > 0;
        long most = limited ? Math.max(limit, MIN_ENTRY_TOKENS) : Long.MAX_VALUE;
        if (maxContext == null || maxContext <= 0) {
            return limited ? most : UNKNOWN_CONTEXT_ENTRY_TOKENS;
        }
        long room = maxContext - (maxCompletion != null && maxCompletion > 0 ? maxCompletion : maxContext / 4) - PROMPT_RESERVE;
        return Math.clamp(room, MIN_ENTRY_TOKENS, most);
    }

    /**
     * Splits the entries into the parts of the requests, in their order: each part as many entries as fit into {@code budget}
     * tokens; an entry larger than that is a part of its own. Entries without a name and content are left out.
     */
    public static List<List<LoreText>> split(List<LoreText> entries, ToLongFunction<String> tokens, long budget) {
        List<List<LoreText>> parts = new ArrayList<>();
        List<LoreText> current = new ArrayList<>();
        long used = 0;
        for (LoreText entry : entries) {
            if (entry == null || (StringUtils.isBlank(entry.name()) && StringUtils.isBlank(entry.content()))) {
                continue;
            }
            long size = tokens.applyAsLong(entry.render()) + 2;
            if (!current.isEmpty() && used + size > budget) {
                parts.add(current);
                current = new ArrayList<>();
                used = 0;
            }
            current.add(entry);
            used += size;
        }
        if (!current.isEmpty()) {
            parts.add(current);
        }
        return parts;
    }

    /** The prompt the user set, the built-in one when it is blank. */
    public static String prompt(String userPrompt) {
        return StringUtils.isBlank(userPrompt) ? DEFAULT_PROMPT : userPrompt;
    }

    /**
     * The system message: the prompt, the extra instructions of this import, then the format of the answer.
     */
    public static String systemMessage(String prompt, String instructions, boolean relations) {
        StringBuilder text = new StringBuilder(prompt(prompt).strip());
        if (StringUtils.isNotBlank(instructions)) {
            text.append("\n\n").append(instructions.strip());
        }
        text.append("\n\n").append(FORMAT);
        if (relations) {
            text.append("\n\n").append(RELATIONS_FORMAT);
        }
        return text.toString();
    }

    /**
     * The user message: the characters known so far (the tracker's and those of the earlier requests), then the entries.
     */
    public static String userMessage(Collection<String> known, List<LoreText> entries) {
        StringBuilder text = new StringBuilder();
        if (known != null && !known.isEmpty()) {
            text.append(KNOWN);
            known.forEach(line -> text.append("\n- ").append(line));
            text.append("\n\n");
        }
        text.append(ENTRIES);
        for (LoreText entry : entries) {
            text.append("\n\n").append(entry.render());
        }
        return text.toString();
    }

    public static List<LLMChatMessage> payload(String prompt, String instructions, boolean relations, Collection<String> known,
                                               List<LoreText> entries) {
        return List.of(LLMChatMessage.of(LLMRole.SYSTEM, systemMessage(prompt, instructions, relations)),
                LLMChatMessage.of(LLMRole.USER, userMessage(known, entries)));
    }

    /** The JSON schema of the answer. */
    public static JsonNode schema(boolean relations) {
        return StructuredOutputs.schemaOf(relations ? ExtractedCastWithRelations.class : ExtractedCast.class);
    }

    // ---- the answers

    /**
     * Reads an answer (it may still be cut off: what can be read of it).
     *
     * @throws com.github.enerccio.llm.commons.domain.service.structured.StructuredOutputException when it is not JSON of
     *                                                                                             the answer
     */
    public static ExtractedCastWithRelations read(String text, boolean relations) throws Exception {
        if (relations) {
            ExtractedCastWithRelations answer = StructuredOutputs.parse(text, ExtractedCastWithRelations.class);
            return answer == null ? new ExtractedCastWithRelations(List.of(), List.of()) : answer;
        }
        ExtractedCast answer = StructuredOutputs.parse(text, ExtractedCast.class);
        return new ExtractedCastWithRelations(answer == null ? List.of() : answer.characters(), List.of());
    }

    /** The key a character is matched by: its name without the case and the spaces around and between the words. */
    public static String key(String name) {
        return StringUtils.normalizeSpace(StringUtils.defaultString(name)).toLowerCase(Locale.ROOT);
    }

    /**
     * The characters and relationships of all the answers of an import, each once. A character found again adds what is new
     * of it; a relationship found again is skipped.
     */
    public static class Findings {

        private final Map<String, ExtractedCharacter> characters = new LinkedHashMap<>();
        private final Map<String, ExtractedRelation> relations = new LinkedHashMap<>();

        /** Adds an answer; returns the number of characters that were not found before. */
        public int add(ExtractedCastWithRelations answer) {
            int added = 0;
            if (answer == null) {
                return 0;
            }
            if (answer.characters() != null) {
                for (ExtractedCharacter character : answer.characters()) {
                    if (character == null || key(character.name()).isEmpty()) {
                        continue;
                    }
                    String key = key(character.name());
                    ExtractedCharacter clean = clean(character);
                    ExtractedCharacter known = characters.get(key);
                    if (known == null) {
                        added++;
                        characters.put(key, clean);
                    } else {
                        characters.put(key, combine(known, clean));
                    }
                }
            }
            if (answer.relationships() != null) {
                for (ExtractedRelation relation : answer.relationships()) {
                    if (relation == null || key(relation.source()).isEmpty() || key(relation.target()).isEmpty()
                            || key(relation.source()).equals(key(relation.target())) || key(relation.name()).isEmpty()) {
                        continue;
                    }
                    relations.putIfAbsent(relationKey(relation.source(), relation.target(), relation.mutual(), relation.name()),
                            clean(relation));
                }
            }
            return added;
        }

        public List<ExtractedCharacter> characters() {
            return new ArrayList<>(characters.values());
        }

        public List<ExtractedRelation> relations() {
            return new ArrayList<>(relations.values());
        }

        /** The lines of the known characters for the next request: the tracker's and the found ones, each once. */
        public List<String> known(CharacterBook book) {
            Map<String, String> lines = new LinkedHashMap<>();
            for (StoryCharacter character : book.sortedCharacters()) {
                if (!key(character.getName()).isEmpty()) {
                    lines.putIfAbsent(key(character.getName()), line(character.getName(), character.getTagline()));
                }
            }
            for (ExtractedCharacter character : characters.values()) {
                lines.putIfAbsent(key(character.name()), line(character.name(), character.tagline()));
            }
            return new ArrayList<>(lines.values());
        }

        private static String line(String name, String tagline) {
            String clean = StringUtils.normalizeSpace(name);
            return StringUtils.isBlank(tagline) ? clean : clean + " (" + StringUtils.normalizeSpace(tagline) + ")";
        }
    }

    static String relationKey(String source, String target, boolean mutual, String name) {
        String a = key(source);
        String b = key(target);
        if (mutual && a.compareTo(b) > 0) {
            String swap = a;
            a = b;
            b = swap;
        }
        return a + (mutual ? "<->" : "->") + b + ":" + key(name);
    }

    private static ExtractedCharacter clean(ExtractedCharacter character) {
        return new ExtractedCharacter(StringUtils.normalizeSpace(character.name()),
                StringUtils.normalizeSpace(StringUtils.defaultString(character.tagline())),
                StringUtils.defaultString(character.note()).strip(),
                CharacterTrackerService.isColor(StringUtils.strip(character.color())) ? character.color().strip().toLowerCase(Locale.ROOT) : null);
    }

    private static ExtractedRelation clean(ExtractedRelation relation) {
        return new ExtractedRelation(StringUtils.normalizeSpace(relation.source()), StringUtils.normalizeSpace(relation.target()),
                relation.mutual(), StringUtils.normalizeSpace(relation.name()),
                StringUtils.normalizeSpace(StringUtils.defaultString(relation.tagline())));
    }

    /** A character found again: the first tagline and color stay, a note that tells something new is added. */
    static ExtractedCharacter combine(ExtractedCharacter known, ExtractedCharacter again) {
        return new ExtractedCharacter(known.name(),
                StringUtils.isNotBlank(known.tagline()) ? known.tagline() : again.tagline(),
                joinNotes(known.note(), again.note()),
                known.color() != null ? known.color() : again.color());
    }

    /** The two notes, the second one after an empty line unless the first already has it. */
    static String joinNotes(String first, String second) {
        if (StringUtils.isBlank(second) || StringUtils.containsIgnoreCase(StringUtils.normalizeSpace(first), StringUtils.normalizeSpace(second))) {
            return StringUtils.defaultString(first);
        }
        if (StringUtils.isBlank(first)) {
            return second;
        }
        return first.strip() + "\n\n" + second.strip();
    }

    // ---- what the import adds to the book

    /** What a found character is to the book. */
    public enum Kind {
        /** No character of the book has its name: it is created. */
        NEW,
        /** A character of the book has its name and empty fields the import fills. */
        UPDATE,
        /** A character of the book has its name and nothing to add: it is not offered. */
        UNCHANGED
    }

    /**
     * A found character as it is offered.
     *
     * @param found    what the model wrote
     * @param existing the character of the book with the same name, null for a new one
     */
    public record CharacterCandidate(ExtractedCharacter found, StoryCharacter existing, Kind kind) {
    }

    /** A found relationship that the book does not have yet, with both of its characters known by name. */
    public record RelationCandidate(ExtractedRelation found) {
    }

    /** What the import offers: the characters that are new or get more, and the new relationships. */
    public record Proposal(List<CharacterCandidate> characters, List<RelationCandidate> relations, int unchanged) {
    }

    /**
     * Compares the findings with the characters of the book. A relationship is offered when both of its characters are in
     * the book or found, and the book has no relationship between them with the same name and direction.
     */
    public static Proposal propose(CharacterBook book, Findings findings) {
        Map<String, StoryCharacter> byName = byName(book);
        List<CharacterCandidate> characters = new ArrayList<>();
        Set<String> found = new HashSet<>();
        int unchanged = 0;
        for (ExtractedCharacter character : findings.characters()) {
            String key = key(character.name());
            found.add(key);
            StoryCharacter existing = byName.get(key);
            if (existing == null) {
                characters.add(new CharacterCandidate(character, null, Kind.NEW));
            } else if (fills(existing, character)) {
                characters.add(new CharacterCandidate(character, existing, Kind.UPDATE));
            } else {
                unchanged++;
            }
        }

        Set<String> present = new HashSet<>();
        for (CharacterRelation relation : book.allRelations()) {
            StoryCharacter source = book.get(relation.getSourceUuid());
            StoryCharacter target = book.get(relation.getTargetUuid());
            if (source != null && target != null) {
                present.add(relationKey(source.getName(), target.getName(),
                        relation.getDirection() == RelationDirection.UNIDIRECTIONAL, relation.getName()));
            }
        }
        List<RelationCandidate> relations = new ArrayList<>();
        for (ExtractedRelation relation : findings.relations()) {
            boolean ends = (byName.containsKey(key(relation.source())) || found.contains(key(relation.source())))
                    && (byName.containsKey(key(relation.target())) || found.contains(key(relation.target())));
            if (ends && !present.contains(relationKey(relation.source(), relation.target(), relation.mutual(), relation.name()))) {
                relations.add(new RelationCandidate(relation));
            }
        }
        return new Proposal(characters, relations, unchanged);
    }

    /** The characters of the book by {@link #key}; of two with the same name the first by name. */
    private static Map<String, StoryCharacter> byName(CharacterBook book) {
        Map<String, StoryCharacter> byName = new HashMap<>();
        for (StoryCharacter character : book.sortedCharacters()) {
            if (!key(character.getName()).isEmpty()) {
                byName.putIfAbsent(key(character.getName()), character);
            }
        }
        return byName;
    }

    /** Whether the found character fills an empty field of the existing one (the tagline, the note, a color left default). */
    private static boolean fills(StoryCharacter existing, ExtractedCharacter found) {
        return (StringUtils.isBlank(existing.getTagline()) && StringUtils.isNotBlank(found.tagline()))
                || (StringUtils.isBlank(existing.getNote()) && StringUtils.isNotBlank(found.note()))
                || (defaultColor(existing) && found.color() != null);
    }

    private static boolean defaultColor(StoryCharacter character) {
        return StoryCharacter.DEFAULT_COLOR.equalsIgnoreCase(CharacterTrackerService.safeColor(character.getColor()));
    }

    /** What {@link #apply} did. */
    public record Applied(int created, int updated, int relations) {
    }

    /**
     * Adds the chosen candidates to the book: a new character is created, an existing one gets the fields that were empty;
     * a chosen relationship is added when both of its characters are in the book afterwards (a new character that was not
     * chosen is not).
     */
    public static Applied apply(CharacterBook book, Collection<CharacterCandidate> characters, Collection<RelationCandidate> relations) {
        int created = 0;
        int updated = 0;
        for (CharacterCandidate candidate : characters) {
            ExtractedCharacter found = candidate.found();
            StoryCharacter character = candidate.existing() != null ? book.get(candidate.existing().getUuid()) : null;
            if (character == null) {
                // a new one, or one that was deleted meanwhile: it is created (unless a character of the name appeared)
                if (byName(book).containsKey(key(found.name()))) {
                    continue;
                }
                character = new StoryCharacter();
                character.setName(found.name());
                character.setTagline(StringUtils.defaultString(found.tagline()));
                character.setNote(StringUtils.defaultString(found.note()));
                if (found.color() != null) {
                    character.setColor(found.color());
                }
                book.put(character);
                created++;
            } else if (fills(character, found)) {
                if (StringUtils.isBlank(character.getTagline()) && StringUtils.isNotBlank(found.tagline())) {
                    character.setTagline(found.tagline());
                }
                if (StringUtils.isBlank(character.getNote()) && StringUtils.isNotBlank(found.note())) {
                    character.setNote(found.note());
                }
                if (defaultColor(character) && found.color() != null) {
                    character.setColor(found.color());
                }
                updated++;
            }
        }

        Map<String, StoryCharacter> byName = byName(book);
        Set<String> present = new HashSet<>();
        for (CharacterRelation relation : book.allRelations()) {
            StoryCharacter source = book.get(relation.getSourceUuid());
            StoryCharacter target = book.get(relation.getTargetUuid());
            if (source != null && target != null) {
                present.add(relationKey(source.getName(), target.getName(),
                        relation.getDirection() == RelationDirection.UNIDIRECTIONAL, relation.getName()));
            }
        }
        int added = 0;
        for (RelationCandidate candidate : relations) {
            ExtractedRelation found = candidate.found();
            StoryCharacter source = byName.get(key(found.source()));
            StoryCharacter target = byName.get(key(found.target()));
            if (source == null || target == null || source == target
                    || !present.add(relationKey(found.source(), found.target(), found.mutual(), found.name()))) {
                continue;
            }
            CharacterRelation relation = new CharacterRelation();
            relation.setSourceUuid(source.getUuid());
            relation.setTargetUuid(target.getUuid());
            relation.setDirection(found.mutual() ? RelationDirection.UNIDIRECTIONAL : RelationDirection.SOURCE_TARGET);
            relation.setName(found.name());
            relation.setTagline(StringUtils.defaultString(found.tagline()));
            book.put(relation);
            added++;
        }
        return new Applied(created, updated, added);
    }
}
