package com.github.enerccio.marginalia.extensions.charactertracker.commands;

import com.github.enerccio.llm.commons.domain.service.command.CommandContext;
import com.github.enerccio.marginalia.domain.service.impl.commands.manuscript.read.ManuscriptReadSupport;
import com.github.enerccio.marginalia.domain.traits.*;
import com.github.enerccio.llm.commons.domain.traits.*;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterBook;
import com.github.enerccio.marginalia.extensions.charactertracker.model.CharacterRelation;
import com.github.enerccio.marginalia.extensions.charactertracker.model.RelationDirection;
import com.github.enerccio.marginalia.extensions.charactertracker.model.StoryCharacter;
import com.github.enerccio.marginalia.extensions.charactertracker.relations.RelationApplier;
import com.github.enerccio.marginalia.extensions.charactertracker.relations.RelationChange;
import com.github.enerccio.marginalia.extensions.charactertracker.service.CharacterTrackerService;
import com.github.enerccio.marginalia.extensions.charactertracker.service.RelationExtractionService;
import com.github.enerccio.marginalia.extensions.charactertracker.service.RelationExtractionService.Proposal;
import com.github.enerccio.marginalia.extensions.charactertracker.service.RelationProcessService;
import com.github.enerccio.marginalia.extensions.storytracker.process.RunSettings;
import com.github.enerccio.marginalia.extensions.storytracker.process.StaleProposalException;
import com.github.enerccio.marginalia.extensions.storytracker.process.TrackerProcess;
import com.github.enerccio.marginalia.extensions.storytracker.run.TrackerRuns;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.apache.commons.lang3.StringUtils;

import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import static com.github.enerccio.marginalia.extensions.charactertracker.CharacterTrackerLocalization.*;

/**
 * The characters of the book as commands, for the command bar and for agents: {@code list-characters},
 * {@code get-character}, {@code create-character}, {@code update-character}, {@code delete-character} and for the
 * relationships {@code list-character-relations}, {@code add-character-relation}, {@code update-character-relation},
 * {@code delete-character-relation}, and {@code character-tracker-map}, the characters as the text of the prompt, for the
 * {@code {{command::character-tracker-map}}} macro. {@code character-relations-status}, {@code character-relations-process},
 * {@code apply-character-relation-changes}, {@code character-relations-tidy}, {@code character-relations-reprocess} and
 * {@code character-relations-set-start} read the relationships from the story with the model. They do what the Characters tab does (but for the icon), on the book of the scope of
 * the command (the open book, or the working copy of an agent), and the open tab shows the change at once.
 * <p>
 * A character is addressed by its <b>name</b> (the case does not matter), or by its <b>number</b> in
 * {@code list-characters} (the order of the names) when two characters have the same name or the name is a number. A
 * relationship is addressed by its number in {@code list-character-relations}. No uuid is given out or accepted. A command
 * that changes a character takes only the fields it is given ({@code null} leaves a field as it is, an empty text clears
 * a tagline or a note). Reading, adding and changing is {@code NON_DESTRUCTIVE}; deleting is {@code DESTRUCTIVE} and asks
 * the user first.
 */
public class CharacterTrackerCommands extends ManuscriptReadSupport {

    public static final String LIST = "list-characters";
    public static final String GET = "get-character";
    public static final String CREATE = "create-character";
    public static final String UPDATE = "update-character";
    public static final String DELETE = "delete-character";
    public static final String LIST_RELATIONS = "list-character-relations";
    public static final String ADD_RELATION = "add-character-relation";
    public static final String UPDATE_RELATION = "update-character-relation";
    public static final String DELETE_RELATION = "delete-character-relation";
    public static final String MAP = "character-tracker-map";
    public static final String STATUS = "character-relations-status";
    public static final String PROCESS = "character-relations-process";
    public static final String APPLY_CHANGES = "apply-character-relation-changes";
    public static final String TIDY = "character-relations-tidy";
    public static final String REPROCESS = "character-relations-reprocess";
    public static final String SET_START = "character-relations-set-start";

    private static final String LIST_TEXT = "Lists the characters of the book with their tagline and the number of their relationships. Reads only.";
    private static final String LIST_LLM = "Lists the characters of the book (the cast the author keeps track of) ordered by name, with the tagline, "
            + "the color, whether there is a note and how many relationships each has, as JSON. Characters are addressed by name in the other "
            + "commands. get-character returns the note. Reads only.";
    private static final String GET_TEXT = "Returns a character with its note and its relationships. Reads only.";
    private static final String GET_LLM = "Returns one character of the book: name, tagline, the full note, color and every relationship it is in "
            + "(with whom, in which direction, what it is called). Reads only.";
    private static final String CREATE_TEXT = "Adds a character to the book.";
    private static final String CREATE_LLM = "Adds a character to the book's cast and returns it. The tagline is a few words shown under the name, "
            + "the note is free text for the author. Add the relationships with add-character-relation.";
    private static final String UPDATE_TEXT = "Changes the name, tagline, note or color of a character.";
    private static final String UPDATE_LLM = "Changes a character. Pass only the fields to change, the others stay as they are; an empty tagline or "
            + "note clears it. Returns the character.";
    private static final String DELETE_TEXT = "Deletes a character and all its relationships.";
    private static final String DELETE_LLM = "Deletes a character with all its relationships. Destructive.";
    private static final String LIST_RELATIONS_TEXT = "Lists the relationships between the characters. Reads only.";
    private static final String LIST_RELATIONS_LLM = "Lists the relationships between the characters of the book as JSON: number, the two characters, "
            + "whether it goes one way (from the source to the target, like \"employs\") or both ways (like \"friends\"), its name and tagline. "
            + "Pass a character to see only its relationships. Reads only.";
    private static final String ADD_RELATION_TEXT = "Adds a relationship between two characters.";
    private static final String ADD_RELATION_LLM = "Adds a relationship between two characters of the book and returns it. By default it goes one way, "
            + "from the source to the target (\"employs\", \"is the mother of\"); pass bidirectional true for one in which they are equal "
            + "(\"friends\", \"rivals\").";
    private static final String UPDATE_RELATION_TEXT = "Changes the name or tagline of a relationship.";
    private static final String UPDATE_RELATION_LLM = "Changes a relationship by its number in list-character-relations. Pass only the fields to "
            + "change; an empty tagline clears it. Returns the relationship.";
    private static final String DELETE_RELATION_TEXT = "Deletes a relationship.";
    private static final String DELETE_RELATION_LLM = "Deletes a relationship by its number in list-character-relations. Destructive, the relationships "
            + "after it get lower numbers.";

    private static final String MAP_TEXT = "The characters and their relationships as plain text, the way the prompt gets them. Made for the "
            + "{{command::character-tracker-map}} macro of a template. Reads only.";

    private static final String STATUS_TEXT = "How the relationships of the characters follow the story: the settings, the start point and how many parts are not read yet. Reads only.";
    private static final String PROCESS_TEXT = "Asks the model what changed in the relationships of the characters in the parts that are not processed yet, and applies it.";
    private static final String PROCESS_LLM = "Reads the parts after the cursor of the active branch, from the start point on, with the model (the Parts per run of the "
            + "settings, or parts) and applies what changed in the relationships of the characters of the book. Pass ask true to get the changes as a "
            + "numbered list instead; " + APPLY_CHANGES + " then applies the ones you choose. The last part counts as settled, so call it when the part is "
            + "final. Only characters of list-characters get relationships. Returns how many parts were read and how many are left.";
    private static final String APPLY_TEXT = "Applies the changes that " + PROCESS + " returned for review.";
    private static final String APPLY_LLM = "Applies the changes that " + PROCESS + " (ask true) held, all of them or the numbers you give separated by commas, and "
            + "moves the cursor over the parts they came from (a held " + TIDY + " moves no cursor). Fails when the story changed since, then call "
            + PROCESS + " again.";
    private static final String TIDY_TEXT = "Asks the model which relationships are over, are worded badly or are listed twice; locked ones stay.";
    private static final String TIDY_LLM = "The tidy: the model reads the relationships of the characters that are mentioned in the last processed parts (the Tidy "
            + "after this many parts of the settings) with those parts, and drops what is over, updates what moved on and merges relationships of the same two "
            + "characters that say the same thing. Locked ones are never touched. What it ends goes to the history. Pass ask true to get the changes as a "
            + "numbered list instead; " + APPLY_CHANGES + " then applies the ones you choose.";
    private static final String REPROCESS_TEXT = "Takes back what was read from a part and the later parts, so that " + PROCESS + " reads them again.";
    private static final String REPROCESS_LLM = "Reprocess from a part of the active branch (its handle, or its position, the first part is 1): the relationships read "
            + "from it and from the later parts are taken back (the ones written or corrected by hand stay), and the cursor goes back to just before it; "
            + PROCESS + " reads them again. Use it after the author edited or rewrote an earlier part. Asks the user first.";
    private static final String SET_START_TEXT = "Sets the part where the reading of the relationships begins.";
    private static final String SET_START_LLM = "Sets the start point: the part (its handle, or its position, the first part is 1) the reading of the relationships begins "
            + "at; the parts before it are never processed. Without a part it is the start of the book.";

    private static final String PARAM_PARTS = "How many parts to read at most; the Parts per run of the settings when it is left out";
    private static final String PARAM_ASK = "true: return the changes as a numbered list without applying them";
    private static final String PARAM_CHANGE_NUMBERS = "The numbers of the changes to apply, separated by commas; all of them when left out";
    private static final String PARAM_PART = "The part: its handle, or its position on the active branch (the first part is 1)";
    private static final String PARAM_CHARACTER = "Name of the character (the case does not matter), or its number in list-characters";
    private static final String PARAM_NAME = "The name";
    private static final String PARAM_TAGLINE = "A few words shown under the name";
    private static final String PARAM_NOTE = "Free text for the author";
    private static final String PARAM_COLOR = "Background color of the character's card as #rrggbb";
    private static final String PARAM_RELATION = "Number of the relationship in list-character-relations, the first is 1";
    private static final String RESULT_CHARACTER = "JSON: the character as it is now";
    private static final String RESULT_RELATION = "JSON: the relationship as it is now";

    private final CharacterTrackerService service;
    private final RelationProcessService processService;
    private final RelationExtractionService extraction;
    private final TrackerRuns<Proposal> runs;

    public CharacterTrackerCommands(CharacterTrackerService service, RelationProcessService processService, RelationExtractionService extraction,
                                    TrackerRuns<Proposal> runs) {
        this.service = service;
        this.processService = processService;
        this.extraction = extraction;
        this.runs = runs;
    }

    // --- list-characters / get-character ---

    @Command(commandName = LIST, linkedCommand = GET, humanNameText = "List characters", dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            descriptionText = LIST_TEXT, llmDescriptionText = LIST_LLM,
            signature = @CommandParameterSignature,
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = "JSON: the characters"))
    public void list(CommandContext context) throws Exception {
        Book book = new Book(context);
        CharacterBook characters = service.read(book.manuscript);
        JsonArray list = new JsonArray();
        int number = 1;
        for (StoryCharacter character : characters.sortedCharacters()) {
            JsonObject row = new JsonObject();
            row.addProperty("number", number++);
            row.addProperty("name", character.getName());
            row.addProperty("tagline", character.getTagline());
            row.addProperty("color", CharacterTrackerService.safeColor(character.getColor()));
            row.addProperty("hasNote", StringUtils.isNotBlank(character.getNote()));
            row.addProperty("relationships", characters.relationsOf(character).size());
            list.add(row);
        }
        JsonObject result = new JsonObject();
        result.add("characters", list);
        if (list.isEmpty()) {
            result.addProperty("hint", "The book has no characters yet, create-character adds one");
        }
        answer(context, result);
    }

    @Command(commandName = GET, linkedCommand = LIST, humanNameText = "Get character", dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            descriptionText = GET_TEXT, llmDescriptionText = GET_LLM,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "character", type = String.class, descriptionText = PARAM_CHARACTER)}),
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = RESULT_CHARACTER))
    public void get(CommandContext context) throws Exception {
        Book book = new Book(context);
        CharacterBook characters = service.read(book.manuscript);
        StoryCharacter character = character(characters, context.get("character", String.class));
        answer(context, characterRow(characters, character));
    }

    // --- create-character ---

    @Command(commandName = CREATE, humanNameText = "Create character", dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            descriptionText = CREATE_TEXT, llmDescriptionText = CREATE_LLM,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "name", type = String.class, descriptionText = PARAM_NAME)}),
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = RESULT_CHARACTER))
    public void create(CommandContext context) throws Exception {
        runCreate(context);
    }

    @Command(commandName = CREATE, humanNameText = "Create character", dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            descriptionText = CREATE_TEXT, llmDescriptionText = CREATE_LLM,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "name", type = String.class, descriptionText = PARAM_NAME),
                    @CommandParameter(name = "tagline", type = String.class, optional = true, descriptionText = PARAM_TAGLINE)}),
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = RESULT_CHARACTER))
    public void createTagline(CommandContext context) throws Exception {
        runCreate(context);
    }

    @Command(commandName = CREATE, humanNameText = "Create character", dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            descriptionText = CREATE_TEXT, llmDescriptionText = CREATE_LLM,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "name", type = String.class, descriptionText = PARAM_NAME),
                    @CommandParameter(name = "tagline", type = String.class, optional = true, descriptionText = PARAM_TAGLINE),
                    @CommandParameter(name = "note", type = String.class, optional = true, descriptionText = PARAM_NOTE)}),
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = RESULT_CHARACTER))
    public void createNote(CommandContext context) throws Exception {
        runCreate(context);
    }

    @Command(commandName = CREATE, humanNameText = "Create character", dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            descriptionText = CREATE_TEXT, llmDescriptionText = CREATE_LLM,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "name", type = String.class, descriptionText = PARAM_NAME),
                    @CommandParameter(name = "tagline", type = String.class, optional = true, descriptionText = PARAM_TAGLINE),
                    @CommandParameter(name = "note", type = String.class, optional = true, descriptionText = PARAM_NOTE),
                    @CommandParameter(name = "color", type = String.class, optional = true, descriptionText = PARAM_COLOR)}),
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = RESULT_CHARACTER))
    public void createColor(CommandContext context) throws Exception {
        runCreate(context);
    }

    private void runCreate(CommandContext context) throws Exception {
        Book book = new Book(context);
        StoryCharacter character = new StoryCharacter();
        character.setName(requiredName(context.get("name", String.class)));
        character.setTagline(StringUtils.trimToEmpty(context.get("tagline", String.class)));
        character.setNote(StringUtils.defaultString(context.get("note", String.class)).strip());
        String color = context.get("color", String.class);
        if (color != null) {
            character.setColor(color(color));
        }
        answer(context, service.edit(book.manuscript, characters -> {
            characters.put(character);
            return characterRow(characters, character);
        }));
    }

    // --- update-character ---

    @Command(commandName = UPDATE, linkedCommand = LIST, humanNameText = "Update character", dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            descriptionText = UPDATE_TEXT, llmDescriptionText = UPDATE_LLM,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "character", type = String.class, descriptionText = PARAM_CHARACTER),
                    @CommandParameter(name = "name", type = String.class, optional = true, descriptionText = PARAM_NAME)}),
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = RESULT_CHARACTER))
    public void update(CommandContext context) throws Exception {
        runUpdate(context);
    }

    @Command(commandName = UPDATE, linkedCommand = LIST, humanNameText = "Update character", dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            descriptionText = UPDATE_TEXT, llmDescriptionText = UPDATE_LLM,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "character", type = String.class, descriptionText = PARAM_CHARACTER),
                    @CommandParameter(name = "name", type = String.class, optional = true, descriptionText = PARAM_NAME),
                    @CommandParameter(name = "tagline", type = String.class, optional = true, descriptionText = PARAM_TAGLINE)}),
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = RESULT_CHARACTER))
    public void updateTagline(CommandContext context) throws Exception {
        runUpdate(context);
    }

    @Command(commandName = UPDATE, linkedCommand = LIST, humanNameText = "Update character", dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            descriptionText = UPDATE_TEXT, llmDescriptionText = UPDATE_LLM,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "character", type = String.class, descriptionText = PARAM_CHARACTER),
                    @CommandParameter(name = "name", type = String.class, optional = true, descriptionText = PARAM_NAME),
                    @CommandParameter(name = "tagline", type = String.class, optional = true, descriptionText = PARAM_TAGLINE),
                    @CommandParameter(name = "note", type = String.class, optional = true, descriptionText = PARAM_NOTE)}),
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = RESULT_CHARACTER))
    public void updateNote(CommandContext context) throws Exception {
        runUpdate(context);
    }

    @Command(commandName = UPDATE, linkedCommand = LIST, humanNameText = "Update character", dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            descriptionText = UPDATE_TEXT, llmDescriptionText = UPDATE_LLM,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "character", type = String.class, descriptionText = PARAM_CHARACTER),
                    @CommandParameter(name = "name", type = String.class, optional = true, descriptionText = PARAM_NAME),
                    @CommandParameter(name = "tagline", type = String.class, optional = true, descriptionText = PARAM_TAGLINE),
                    @CommandParameter(name = "note", type = String.class, optional = true, descriptionText = PARAM_NOTE),
                    @CommandParameter(name = "color", type = String.class, optional = true, descriptionText = PARAM_COLOR)}),
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = RESULT_CHARACTER))
    public void updateColor(CommandContext context) throws Exception {
        runUpdate(context);
    }

    private void runUpdate(CommandContext context) throws Exception {
        Book book = new Book(context);
        String name = context.get("name", String.class);
        String tagline = context.get("tagline", String.class);
        String note = context.get("note", String.class);
        String color = context.get("color", String.class);
        if (name == null && tagline == null && note == null && color == null) {
            throw new IllegalArgumentException("Nothing to change: pass the name, the tagline, the note or the color");
        }
        answer(context, service.edit(book.manuscript, characters -> {
            StoryCharacter character = character(characters, context.get("character", String.class));
            if (name != null) {
                character.setName(requiredName(name));
            }
            if (tagline != null) {
                character.setTagline(tagline.strip());
            }
            if (note != null) {
                character.setNote(note.strip());
            }
            if (color != null) {
                character.setColor(color(color));
            }
            return characterRow(characters, character);
        }));
    }

    // --- delete-character ---

    @Command(commandName = DELETE, linkedCommand = LIST, humanNameText = "Delete character", dataSeverity = CommandDataSeverity.DESTRUCTIVE,
            descriptionText = DELETE_TEXT, llmDescriptionText = DELETE_LLM,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "character", type = String.class, descriptionText = PARAM_CHARACTER)}),
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = "What was deleted"))
    public void delete(CommandContext context) throws Exception {
        Book book = new Book(context);
        CharacterBook characters = service.read(book.manuscript);
        StoryCharacter character = character(characters, context.get("character", String.class));
        int relations = characters.relationsOf(character).size();
        if (!context.confirm(T.localized(DELETE_THE_CHARACTER_AND_ALL).formatted(character.getName()))) {
            if (!context.isTerminated()) {
                context.setReturn("Nothing was deleted");
            }
            return;
        }
        // the question may have waited long: the book is read again
        service.edit(book.manuscript, now -> {
            StoryCharacter stored = now.get(character.getUuid());
            if (stored != null) {
                now.delete(stored);
            }
            return null;
        });
        context.setReturn("Deleted the character " + character.getName()
                + (relations > 0 ? " and " + relations + " relationship(s)" : ""));
    }

    // --- relationships ---

    @Command(commandName = LIST_RELATIONS, linkedCommand = LIST, humanNameText = "List character relationships", dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            descriptionText = LIST_RELATIONS_TEXT, llmDescriptionText = LIST_RELATIONS_LLM,
            signature = @CommandParameterSignature,
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = "JSON: the relationships"))
    public void listRelations(CommandContext context) throws Exception {
        runListRelations(context);
    }

    @Command(commandName = LIST_RELATIONS, linkedCommand = LIST, humanNameText = "List character relationships", dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            descriptionText = LIST_RELATIONS_TEXT, llmDescriptionText = LIST_RELATIONS_LLM,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "character", type = String.class, optional = true,
                            descriptionText = "Only the relationships of this character (name or number); all when omitted")}),
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = "JSON: the relationships"))
    public void listRelationsOf(CommandContext context) throws Exception {
        runListRelations(context);
    }

    private void runListRelations(CommandContext context) throws Exception {
        Book book = new Book(context);
        CharacterBook characters = service.read(book.manuscript);
        String filter = context.get("character", String.class);
        StoryCharacter only = filter == null ? null : character(characters, filter);
        JsonArray list = new JsonArray();
        int number = 0;
        for (CharacterRelation relation : characters.allRelations()) {
            number++;
            if (only == null || relation.involves(only.getUuid())) {
                list.add(relationRow(characters, number, relation));
            }
        }
        JsonObject result = new JsonObject();
        result.add("relationships", list);
        answer(context, result);
    }

    @Command(commandName = MAP, humanNameText = "Character map", dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, readOnly = true,
            availableInMacros = true, availableForAgent = false, descriptionText = MAP_TEXT,
            signature = @CommandParameterSignature,
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = "Text: the characters, then their relationships; empty when there are none"))
    public void map(CommandContext context) throws Exception {
        Book book = new Book(context);
        context.setReturn(CharacterTrackerService.renderPrompt(service.read(book.manuscript)));
    }

    @Command(commandName = ADD_RELATION, linkedCommand = LIST, humanNameText = "Add character relationship", dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            descriptionText = ADD_RELATION_TEXT, llmDescriptionText = ADD_RELATION_LLM,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "source", type = String.class, descriptionText = "The character the relationship starts at (name or number)"),
                    @CommandParameter(name = "target", type = String.class, descriptionText = "The character it points to (name or number)"),
                    @CommandParameter(name = "name", type = String.class, descriptionText = "What the relationship is called, like \"employs\" or \"friends\"")}),
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = RESULT_RELATION))
    public void addRelation(CommandContext context) throws Exception {
        runAddRelation(context);
    }

    @Command(commandName = ADD_RELATION, linkedCommand = LIST, humanNameText = "Add character relationship", dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            descriptionText = ADD_RELATION_TEXT, llmDescriptionText = ADD_RELATION_LLM,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "source", type = String.class, descriptionText = "The character the relationship starts at (name or number)"),
                    @CommandParameter(name = "target", type = String.class, descriptionText = "The character it points to (name or number)"),
                    @CommandParameter(name = "name", type = String.class, descriptionText = "What the relationship is called, like \"employs\" or \"friends\""),
                    @CommandParameter(name = "tagline", type = String.class, optional = true, descriptionText = PARAM_TAGLINE)}),
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = RESULT_RELATION))
    public void addRelationTagline(CommandContext context) throws Exception {
        runAddRelation(context);
    }

    @Command(commandName = ADD_RELATION, linkedCommand = LIST, humanNameText = "Add character relationship", dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            descriptionText = ADD_RELATION_TEXT, llmDescriptionText = ADD_RELATION_LLM,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "source", type = String.class, descriptionText = "The character the relationship starts at (name or number)"),
                    @CommandParameter(name = "target", type = String.class, descriptionText = "The character it points to (name or number)"),
                    @CommandParameter(name = "name", type = String.class, descriptionText = "What the relationship is called, like \"employs\" or \"friends\""),
                    @CommandParameter(name = "tagline", type = String.class, optional = true, descriptionText = PARAM_TAGLINE),
                    @CommandParameter(name = "bidirectional", type = Boolean.class, optional = true, defaultValue = "false",
                            descriptionText = "true when the two are equal in it (friends); false when it goes from the source to the target")}),
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = RESULT_RELATION))
    public void addRelationBoth(CommandContext context) throws Exception {
        runAddRelation(context);
    }

    private void runAddRelation(CommandContext context) throws Exception {
        Book book = new Book(context);
        String name = context.get("name", String.class);
        if (StringUtils.isBlank(name)) {
            throw new IllegalArgumentException("The name of the relationship is required");
        }
        answer(context, service.edit(book.manuscript, characters -> {
            StoryCharacter source = character(characters, context.get("source", String.class));
            StoryCharacter target = character(characters, context.get("target", String.class));
            if (source == target) {
                throw new IllegalArgumentException("A character can't be in a relationship with itself");
            }
            CharacterRelation relation = new CharacterRelation();
            relation.setSourceUuid(source.getUuid());
            relation.setTargetUuid(target.getUuid());
            relation.setName(name.strip());
            relation.setTagline(StringUtils.trimToEmpty(context.get("tagline", String.class)));
            relation.setDirection(Boolean.TRUE.equals(context.get("bidirectional", Boolean.class))
                    ? RelationDirection.UNIDIRECTIONAL : RelationDirection.SOURCE_TARGET);
            characters.put(relation);
            return relationRow(characters, characters.allRelations().indexOf(relation) + 1, relation);
        }));
    }

    @Command(commandName = UPDATE_RELATION, linkedCommand = LIST_RELATIONS, humanNameText = "Update character relationship", dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            descriptionText = UPDATE_RELATION_TEXT, llmDescriptionText = UPDATE_RELATION_LLM,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "relationship", type = Integer.class, descriptionText = PARAM_RELATION),
                    @CommandParameter(name = "name", type = String.class, optional = true, descriptionText = "What the relationship is called")}),
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = RESULT_RELATION))
    public void updateRelation(CommandContext context) throws Exception {
        runUpdateRelation(context);
    }

    @Command(commandName = UPDATE_RELATION, linkedCommand = LIST_RELATIONS, humanNameText = "Update character relationship", dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            descriptionText = UPDATE_RELATION_TEXT, llmDescriptionText = UPDATE_RELATION_LLM,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "relationship", type = Integer.class, descriptionText = PARAM_RELATION),
                    @CommandParameter(name = "name", type = String.class, optional = true, descriptionText = "What the relationship is called"),
                    @CommandParameter(name = "tagline", type = String.class, optional = true, descriptionText = PARAM_TAGLINE)}),
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = RESULT_RELATION))
    public void updateRelationTagline(CommandContext context) throws Exception {
        runUpdateRelation(context);
    }

    private void runUpdateRelation(CommandContext context) throws Exception {
        Book book = new Book(context);
        Integer number = context.get("relationship", Integer.class);
        String name = context.get("name", String.class);
        String tagline = context.get("tagline", String.class);
        if (name == null && tagline == null) {
            throw new IllegalArgumentException("Nothing to change: pass the name or the tagline");
        }
        if (name != null && StringUtils.isBlank(name)) {
            throw new IllegalArgumentException("The name of the relationship is required");
        }
        answer(context, service.edit(book.manuscript, characters -> {
            CharacterRelation relation = relation(characters, number);
            if (name != null) {
                relation.setName(name.strip());
            }
            if (tagline != null) {
                relation.setTagline(tagline.strip());
            }
            relation.edited();
            return relationRow(characters, number, relation);
        }));
    }

    @Command(commandName = DELETE_RELATION, linkedCommand = LIST_RELATIONS, humanNameText = "Delete character relationship", dataSeverity = CommandDataSeverity.DESTRUCTIVE,
            descriptionText = DELETE_RELATION_TEXT, llmDescriptionText = DELETE_RELATION_LLM,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "relationship", type = Integer.class, descriptionText = PARAM_RELATION)}),
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = "What was deleted"))
    public void deleteRelation(CommandContext context) throws Exception {
        Book book = new Book(context);
        CharacterBook characters = service.read(book.manuscript);
        CharacterRelation relation = relation(characters, context.get("relationship", Integer.class));
        String described = describe(characters, relation);
        if (!context.confirm(T.localized(DELETE_THE_RELATIONSHIP).formatted(described))) {
            if (!context.isTerminated()) {
                context.setReturn("Nothing was deleted");
            }
            return;
        }
        service.edit(book.manuscript, now -> {
            CharacterRelation stored = now.relation(relation.getUuid());
            if (stored != null) {
                now.delete(stored);
            }
            return null;
        });
        context.setReturn("Deleted the relationship " + described);
    }

    // --- following the story with the model ---

    @Command(commandName = STATUS, linkedCommand = LIST_RELATIONS, humanNameText = "Status of the character relationships", readOnly = true,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, descriptionText = STATUS_TEXT, signature = @CommandParameterSignature,
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = "JSON: the settings and where the reading stands"))
    public void status(CommandContext context) throws Exception {
        Book book = new Book(context);
        CharacterBook characters = service.load(book.manuscript);
        RunSettings settings = characters.getSettings();
        TrackerProcess.Status status = processService.status(book.manuscript);
        JsonObject row = new JsonObject();
        row.addProperty("characters", characters.sortedCharacters().size());
        row.addProperty("relationships", characters.allRelations().size());
        row.addProperty("pastRelationships", characters.pastRelations().size());
        row.addProperty("parts", status.parts());
        row.addProperty("processedUpTo", status.cursor());
        row.addProperty("unread", status.unread());
        row.addProperty("changedSinceProcessed", status.changed().size());
        row.addProperty("automatic", settings.isAutoProcess());
        row.addProperty("askBeforeApplying", settings.isAskBeforeApplying());
        row.addProperty("partsPerRun", settings.getPartsPerRun());
        row.addProperty("autoTidy", settings.isAutoTidy());
        row.addProperty("tidyEveryParts", settings.getTidyEveryParts());
        row.addProperty("partsSinceTidy", characters.getTracking().getPartsSinceTidy());
        answer(context, row);
    }

    @Command(commandName = PROCESS, linkedCommand = STATUS, humanNameText = "Read the story for the relationships", async = true,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, descriptionText = PROCESS_TEXT, llmDescriptionText = PROCESS_LLM,
            signature = @CommandParameterSignature,
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = "JSON: how many parts were read, or the changes found"))
    public void process(CommandContext context) throws Exception {
        runProcess(context);
    }

    @Command(commandName = PROCESS, linkedCommand = STATUS, humanNameText = "Read the story for the relationships", async = true,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, descriptionText = PROCESS_TEXT, llmDescriptionText = PROCESS_LLM,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "parts", type = Integer.class, optional = true, min = "1", descriptionText = PARAM_PARTS)}),
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = "JSON: how many parts were read, or the changes found"))
    public void processParts(CommandContext context) throws Exception {
        runProcess(context);
    }

    @Command(commandName = PROCESS, linkedCommand = STATUS, humanNameText = "Read the story for the relationships", async = true,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, descriptionText = PROCESS_TEXT, llmDescriptionText = PROCESS_LLM,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "parts", type = Integer.class, optional = true, min = "1", descriptionText = PARAM_PARTS),
                    @CommandParameter(name = "ask", type = Boolean.class, optional = true, descriptionText = PARAM_ASK)}),
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = "JSON: how many parts were read, or the changes found"))
    public void processAsk(CommandContext context) throws Exception {
        runProcess(context);
    }

    private void runProcess(CommandContext context) throws Exception {
        Book book = new Book(context);
        Integer parts = context.get("parts", Integer.class);
        if (parts != null && parts < 1) {
            throw new IllegalArgumentException("parts is at least 1");
        }
        int partsPerRun = service.load(book.manuscript).getSettings().getPartsPerRun();
        Proposal proposal = extraction.propose(book.manuscript, parts != null ? parts : partsPerRun, true, null, null);
        if (proposal.isEmpty()) {
            JsonObject row = new JsonObject();
            row.addProperty("partsRead", 0);
            row.addProperty("stillUnread", 0);
            answer(context, row);
            return;
        }
        if (Boolean.TRUE.equals(context.get("ask", Boolean.class)) && !proposal.changes().isEmpty()) {
            hold(context, book, proposal);
            return;
        }
        answer(context, commitRow(proposal, extraction.commit(book.manuscript, proposal, true, true)));
    }

    /** Keeps the proposal for apply-character-relation-changes; the open tab shows a button to review the same changes. */
    private void hold(CommandContext context, Book book, Proposal proposal) {
        runs.hold(book.manuscript, proposal);
        service.changed(book.manuscript);
        answer(context, proposalRow(proposal));
    }

    @Command(commandName = APPLY_CHANGES, linkedCommand = PROCESS, humanNameText = "Apply the relationship changes", async = true,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, descriptionText = APPLY_TEXT, llmDescriptionText = APPLY_LLM,
            signature = @CommandParameterSignature,
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = "JSON: what was applied"))
    public void applyAll(CommandContext context) throws Exception {
        runApply(context);
    }

    @Command(commandName = APPLY_CHANGES, linkedCommand = PROCESS, humanNameText = "Apply the relationship changes", async = true,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, descriptionText = APPLY_TEXT, llmDescriptionText = APPLY_LLM,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "changes", type = String.class, optional = true, descriptionText = PARAM_CHANGE_NUMBERS)}),
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = "JSON: what was applied"))
    public void applyChosen(CommandContext context) throws Exception {
        runApply(context);
    }

    private void runApply(CommandContext context) throws Exception {
        Book book = new Book(context);
        Proposal proposal = runs.takeHeld(book.manuscript);
        if (proposal == null) {
            throw new IllegalArgumentException("No changes are waiting: call " + PROCESS + " with ask true first");
        }
        String chosen = context.get("changes", String.class);
        if (StringUtils.isNotBlank(chosen)) {
            Set<Integer> numbers = new HashSet<>();
            for (String piece : chosen.split("[,;\\s]+")) {
                if (!piece.isBlank()) {
                    numbers.add(Integer.parseInt(piece.strip()));
                }
            }
            List<RelationChange> changes = proposal.changes();
            for (int i = 0; i < changes.size(); i++) {
                changes.get(i).setApply(numbers.contains(i + 1));
            }
        }
        try {
            answer(context, commitRow(proposal, extraction.commitReviewed(book.manuscript, proposal)));
        } catch (StaleProposalException e) {
            throw new IllegalArgumentException(e.getMessage() + "; call " + PROCESS + " again");
        }
    }

    @Command(commandName = TIDY, linkedCommand = STATUS, humanNameText = "Tidy the relationships", async = true,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, descriptionText = TIDY_TEXT, llmDescriptionText = TIDY_LLM,
            signature = @CommandParameterSignature,
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = "JSON: what the tidy changed"))
    public void tidy(CommandContext context) throws Exception {
        runTidy(context);
    }

    @Command(commandName = TIDY, linkedCommand = STATUS, humanNameText = "Tidy the relationships", async = true,
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, descriptionText = TIDY_TEXT, llmDescriptionText = TIDY_LLM,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "ask", type = Boolean.class, optional = true, descriptionText = PARAM_ASK)}),
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = "JSON: what the tidy changed, or the changes it found"))
    public void tidyAsk(CommandContext context) throws Exception {
        runTidy(context);
    }

    private void runTidy(CommandContext context) throws Exception {
        Book book = new Book(context);
        Proposal proposal = extraction.proposeTidy(book.manuscript, null);
        if (proposal.changes().isEmpty()) {
            extraction.markTidied(book.manuscript);
            JsonObject row = new JsonObject();
            row.addProperty("applied", 0);
            row.addProperty("note", proposal.asked() ? "nothing to drop, update or merge"
                    : "nothing to tidy: no relationship that is not locked has a character of the last processed parts");
            answer(context, row);
            return;
        }
        if (Boolean.TRUE.equals(context.get("ask", Boolean.class))) {
            hold(context, book, proposal);
            return;
        }
        answer(context, commitRow(proposal, extraction.commitTidy(book.manuscript, proposal, true, true)));
    }

    @Command(commandName = REPROCESS, linkedCommand = STATUS, humanNameText = "Reprocess the relationships from a part", async = true,
            dataSeverity = CommandDataSeverity.DESTRUCTIVE, descriptionText = REPROCESS_TEXT, llmDescriptionText = REPROCESS_LLM,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "part", type = String.class, descriptionText = PARAM_PART)}),
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = "JSON: what was taken back"))
    public void reprocess(CommandContext context) throws Exception {
        Book book = new Book(context);
        Book.Located located = book.locate(context.get("part", String.class), null);
        if (!context.confirm(T.localized(REPROCESS_FROM_PART_N).formatted(located.position()))) {
            if (!context.isTerminated()) {
                context.setReturn("Nothing was reprocessed");
            }
            return;
        }
        int dropped = processService.dropFrom(book.manuscript, located.message().getUuid());
        if (dropped < 0) {
            throw new IllegalArgumentException("That part is not on the active branch");
        }
        JsonObject row = new JsonObject();
        row.addProperty("takenBack", dropped);
        row.addProperty("hint", PROCESS + " reads the parts again with the model");
        answer(context, row);
    }

    @Command(commandName = SET_START, linkedCommand = STATUS, humanNameText = "Set the start point of the relationships",
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, descriptionText = SET_START_TEXT, llmDescriptionText = SET_START_LLM,
            signature = @CommandParameterSignature,
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = "What the start point is now"))
    public void setStartOfTheBook(CommandContext context) throws Exception {
        runSetStart(context);
    }

    @Command(commandName = SET_START, linkedCommand = STATUS, humanNameText = "Set the start point of the relationships",
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE, descriptionText = SET_START_TEXT, llmDescriptionText = SET_START_LLM,
            signature = @CommandParameterSignature({
                    @CommandParameter(name = "part", type = String.class, descriptionText = PARAM_PART)}),
            returns = @CommandReturn(name = "result", type = String.class, descriptionText = "What the start point is now"))
    public void setStart(CommandContext context) throws Exception {
        runSetStart(context);
    }

    private void runSetStart(CommandContext context) throws Exception {
        Book book = new Book(context);
        String part = context.get("part", String.class);
        if (part == null) {
            processService.setStart(book.manuscript, null);
            context.setReturn("Processing starts at the start of the book");
            return;
        }
        Book.Located located = book.locate(part, null);
        processService.setStart(book.manuscript, located.message().getUuid());
        context.setReturn("Processing starts at part " + located.position());
    }

    private static JsonObject proposalRow(Proposal proposal) {
        JsonObject row = new JsonObject();
        row.addProperty("partsInThisRun", proposal.parts().size());
        row.addProperty("stillUnread", proposal.pending());
        if (!proposal.note().isBlank()) {
            row.addProperty("note", proposal.note());
        }
        JsonArray list = new JsonArray();
        int number = 1;
        for (RelationChange change : proposal.changes()) {
            JsonObject c = new JsonObject();
            c.addProperty("number", number++);
            c.addProperty("characters", change.characters());
            c.addProperty("action", change.getAction().name().toLowerCase(Locale.ROOT));
            if (!change.getEnded().isEmpty()) {
                c.addProperty("ends", String.join("; ", change.getEnded().stream().map(RelationChange.Ended::text).toList()));
            }
            if (change.getName() != null) {
                c.addProperty("name", change.getName());
                c.addProperty("tagline", change.getTagline());
            }
            if (change.isTidy()) {
                c.addProperty("reason", change.getEvidence());
            } else {
                c.addProperty("evidence", change.getEvidence());
                c.addProperty("part", change.getPartNumber());
                c.addProperty("evidenceFound", change.isEvidenceFound());
            }
            list.add(c);
        }
        row.add("changes", list);
        row.addProperty("hint", APPLY_CHANGES + " applies them (pass the numbers to apply only some)");
        return row;
    }

    private static JsonObject commitRow(Proposal proposal, RelationApplier.Result result) {
        JsonObject row = new JsonObject();
        if (!proposal.tidy()) {
            row.addProperty("partsRead", proposal.parts().size());
            row.addProperty("stillUnread", proposal.pending());
        }
        row.addProperty("applied", result.applied());
        row.addProperty("rejected", result.rejected());
        row.addProperty("skipped", result.skipped());
        if (!proposal.note().isBlank()) {
            row.addProperty("note", proposal.note());
        }
        return row;
    }

    // --- helpers ---

    /** The character with that name (the case does not matter) or, when the name is a number no character has, with that number. */
    private static StoryCharacter character(CharacterBook characters, String reference) {
        if (StringUtils.isBlank(reference)) {
            throw new IllegalArgumentException("Give the name of the character");
        }
        String wanted = reference.strip();
        List<StoryCharacter> sorted = characters.sortedCharacters();
        List<StoryCharacter> named = sorted.stream().filter(c -> wanted.equalsIgnoreCase(StringUtils.strip(c.getName()))).toList();
        if (named.size() == 1) {
            return named.getFirst();
        }
        if (named.size() > 1) {
            StringBuilder numbers = new StringBuilder();
            for (StoryCharacter c : named) {
                numbers.append(numbers.isEmpty() ? "" : ", ").append(sorted.indexOf(c) + 1);
            }
            throw new IllegalArgumentException("There are " + named.size() + " characters called " + wanted
                    + ", use their number instead (" + numbers + ", see list-characters)");
        }
        if (wanted.matches("\\d{1,6}")) {
            int number = Integer.parseInt(wanted);
            if (number >= 1 && number <= sorted.size()) {
                return sorted.get(number - 1);
            }
        }
        throw new IllegalArgumentException(sorted.isEmpty() ? "The book has no characters yet"
                : "There is no character " + wanted + ". Characters: " + String.join(", ", sorted.stream().map(StoryCharacter::getName).toList()));
    }

    private static CharacterRelation relation(CharacterBook characters, Integer number) {
        List<CharacterRelation> all = characters.allRelations();
        if (number == null || number < 1 || number > all.size()) {
            throw new IllegalArgumentException(all.isEmpty() ? "The book has no relationships yet"
                    : "There is no relationship " + number + ", there are " + all.size() + " (1 to " + all.size() + ")");
        }
        return all.get(number - 1);
    }

    private static String requiredName(String name) {
        if (StringUtils.isBlank(name)) {
            throw new IllegalArgumentException("The name is required");
        }
        return name.strip();
    }

    private static String color(String color) {
        if (!CharacterTrackerService.isColor(color.strip())) {
            throw new IllegalArgumentException("The color is #rrggbb, like #e0e0e0");
        }
        return color.strip().toLowerCase();
    }

    private static JsonObject characterRow(CharacterBook characters, StoryCharacter character) {
        JsonObject row = new JsonObject();
        row.addProperty("number", characters.sortedCharacters().indexOf(character) + 1);
        row.addProperty("name", character.getName());
        row.addProperty("tagline", character.getTagline());
        row.addProperty("note", character.getNote());
        row.addProperty("color", CharacterTrackerService.safeColor(character.getColor()));
        JsonArray relations = new JsonArray();
        List<CharacterRelation> all = characters.allRelations();
        for (CharacterRelation relation : characters.relationsOf(character)) {
            JsonObject item = relationRow(characters, all.indexOf(relation) + 1, relation);
            item.addProperty("with", characters.get(relation.otherEnd(character.getUuid())).getName());
            item.addProperty("direction", relation.getDirection() == RelationDirection.UNIDIRECTIONAL ? "both"
                    : character.getUuid().equals(relation.getSourceUuid()) ? "outgoing" : "incoming");
            relations.add(item);
        }
        row.add("relationships", relations);
        return row;
    }

    private static JsonObject relationRow(CharacterBook characters, int number, CharacterRelation relation) {
        JsonObject row = new JsonObject();
        row.addProperty("number", number);
        row.addProperty("source", characters.get(relation.getSourceUuid()).getName());
        row.addProperty("target", characters.get(relation.getTargetUuid()).getName());
        row.addProperty("bidirectional", relation.getDirection() == RelationDirection.UNIDIRECTIONAL);
        row.addProperty("name", relation.getName());
        row.addProperty("tagline", relation.getTagline());
        if (relation.isLocked()) {
            row.addProperty("locked", true);
        }
        return row;
    }

    private static String describe(CharacterBook characters, CharacterRelation relation) {
        return characters.get(relation.getSourceUuid()).getName()
                + (relation.getDirection() == RelationDirection.UNIDIRECTIONAL ? " <-> " : " -> ")
                + characters.get(relation.getTargetUuid()).getName() + " (" + relation.getName() + ")";
    }

}
