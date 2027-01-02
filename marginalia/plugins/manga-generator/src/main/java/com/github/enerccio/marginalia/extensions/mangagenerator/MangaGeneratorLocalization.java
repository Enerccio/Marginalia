package com.github.enerccio.marginalia.extensions.mangagenerator;

import com.github.enerccio.llm.commons.extensions.PluginLocalizationBundle;
import com.github.enerccio.marginalia.extensions.mangagenerator.service.*;
import com.github.enerccio.llm.commons.loc.Language;
import com.github.enerccio.llm.commons.loc.L;

import java.util.Map;

/**
 * Texts of the Manga Generator in the languages besides English; the English text is the key.
 */
public class MangaGeneratorLocalization extends PluginLocalizationBundle {

    public static final MangaGeneratorLocalization T = new MangaGeneratorLocalization();

    // the built-in prompts of the plugin, one object per prompt language
    private final Defaults englishDefaults = new Defaults();
    private final Map<Language, Defaults> translatedDefaults = Map.of(JA, new DefaultsJA(), ZH, new DefaultsZH(), FR, new DefaultsFR(), ES, new DefaultsES(), DE, new DefaultsDE(),
            IT, new DefaultsIT(), KO, new DefaultsKO());

    /**
     * The built-in prompts of the plugin in the prompt language of the user.
     */
    public Defaults defaults() {
        return forPromptLanguage(englishDefaults, translatedDefaults);
    }

    public static final String MANGA_GENERATOR = "Manga Generator";
    public static final String OPEN_A_BOOK_FIRST = "Open a book first";
    public static final String NEW_MANGA = "New manga";
    public static final String RENAME_THE_MANGA = "Rename the manga";
    public static final String MOVE_THE_MANGA = "Move the manga to the left";
    public static final String MOVE_THE_MANGA_TO_THE_RIGHT = "Move the manga to the right";
    public static final String DELETE_THE_MANGA = "Delete the manga";
    public static final String TOKEN_BUDGET = "Token budget";
    public static final String HOW_LONG_A_SCRIPT = "How long a script the model is asked for";
    public static final String PAGES_PER_SECTION = "Pages per section";
    public static final String PAGES = "Pages";
    public static final String AUTOMATIC = "Automatic";
    public static final String RECOMMENDED_PAGES_HELP = "How many pages the model is recommended to make; automatic takes it from the length of the parts and the token budget";
    public static final String HOW_MANY_PAGES_THE_SECTION_SHOULD_HAVE = "The recommended number of pages of the section";
    public static final String PARTS_PER_SECTION = "Parts per section";
    public static final String HOW_MANY_PARTS = "How many parts of the story a new section adapts";
    public static final String CONTEXT_BEFORE = "Context before";
    public static final String PARTS_BEFORE_THE_ADAPTED_ONES = "Parts before the adapted ones that a new section gives the model as the background";
    public static final String CONTEXT_AFTER = "Context after";
    public static final String PARTS_AFTER_THE_ADAPTED_ONES = "Parts after the adapted ones that a new section gives the model as the background";
    public static final String SCRIPT_PROMPT = "Script prompt";
    public static final String TAGS_PROMPT = "Tags prompt";
    public static final String ADDITIONAL_RULES = "Additional rules";
    public static final String PUT_IN_PLACE_OF_ADDITIONALRULES = "Put in place of {{additionalRules}} in the script prompt";
    public static final String COPY_ALL = "Copy all";
    public static final String ADD_SECTION = "Add section";
    public static final String CONTINUOUS_MODE = "Continuous mode";
    public static final String STOP_CONTINUOUS_MODE = "Stop continuous mode";
    public static final String SCRIPTS_ONLY = "Scripts only";
    public static final String TAGS_ONLY = "Tags only";
    public static final String WHAT_THE_CONTINUOUS_MODE_GENERATES = "What the continuous mode generates: it does one kind at a time, so the model keeps the same prompt";
    public static final String GENERATE_THE_TAGS = "Generate the tags of the sections that have a script but no tags, until there are none or you stop it";
    public static final String GENERATE_THE_SCRIPT = "Generate the script of the sections that have none, and keep adding sections for the next parts of the story and generating their scripts, until the story runs out or you stop it";
    public static final String CONTINUOUS_MODE_IS_FINISHED = "Continuous mode is finished: every script has its tags";
    public static final String CONTINUOUS_MODE_IS_FINISHED_THERE = "Continuous mode is finished: there are no more parts of the story";
    public static final String CONTINUOUS_MODE_STOPPED = "Continuous mode stopped";
    public static final String CONTINUOUS_MODE_STOPPED_THE_MODEL = "Continuous mode stopped: the model wrote nothing";
    public static final String THERE_IS_NO_MANGA = "There is no manga in this book yet. Create one with the plus.";
    public static final String CLOSE = "Close";
    public static final String NO_SECTIONS_YET_ADD_ONE = "No sections yet. Add one to start with the first parts of the story.";
    public static final String MANGA_SCRIPT = "Manga Script %d";
    public static final String TITLE = "Title";
    public static final String SAVE = "Save";
    public static final String CANCEL = "Cancel";
    public static final String DELETE_THE_MANGA_THIS_CANNOT = "Delete the manga \"%s\"? This cannot be undone.";
    public static final String EMPTY_OR_UNCHANGED_THE_BUILT = "Empty or unchanged: the built-in text is used";
    public static final String THE_STORY_HAS_NO_PARTS = "The story has no parts yet";
    public static final String NO_NEW_PARTS = "No new parts of the story for another section (the story has %d parts)";
    public static final String THERE_IS_NO_SCRIPT = "There is no script or tags to copy";
    public static final String SECTION = "Section %d";
    public static final String SCRIPT = "Script";
    public static final String TAGS = "Tags";
    public static final String OVERRIDE = "Override";
    public static final String SCRIPT_PROMPT_OF_THIS_SECTION = "Script prompt of this section";
    public static final String TAGS_PROMPT_OF_THIS_SECTION = "Tags prompt of this section";
    public static final String ADDITIONAL_RULES_OF_THIS_SECTION = "Additional rules of this section";
    public static final String RULES_ADDENDUM = "Rules addendum";
    public static final String RULES_ADDED_TO_THE_RULES = "Rules added to the rules of the manga";
    public static final String ADAPT_FROM_PART = "Adapt from part";
    public static final String TO_PART = "to part";
    public static final String CONTEXT_FROM_PART = "Context from part";
    public static final String EDIT_THE_TEXT = "Edit the text";
    public static final String COPY = "Copy";
    public static final String SHOW_THE_REQUEST_THE_MODEL = "Show the request the model gets";
    public static final String DELETE_THIS_SECTION = "Delete this section?";
    public static final String DELETE = "Delete";
    public static final String THOUGHT = "Thought for %s s";
    public static final String THINKING = "Thinking for %s s";
    public static final String WAITING_FOR_THE_MODEL = "Waiting for the model...";
    public static final String NO_TAGS_YET_GENERATE_THEM = "No tags yet. Generate them from the script, or write them.";
    public static final String NO_SCRIPT_YET_GENERATE = "No script yet. Generate it, or write it.";
    public static final String ABORT = "Abort";
    public static final String GENERATE_TAGS = "Generate tags";
    public static final String GENERATE_SCRIPT = "Generate script";
    public static final String TAGS_COPIED = "Tags copied";
    public static final String SCRIPT_COPIED = "Script copied";
    public static final String EMPTY_OR_UNCHANGED_THE_SETTING = "Empty or unchanged: the setting of the manga is used";
    public static final String REQUEST = "Request";
    public static final String ABOUT_TOKENS = "About %d tokens";
    public static final String OF_THE_MODEL_HAS_ROOM = "of %d the model has room for (its context without the reply)";
    public static final String LORE_ENTRIES = "Lore entries: %d";
    public static final String MORE_DID_NOT_FIT = "(%d more did not fit)";
    public static final String THE_REQUEST_ABOUT_TOKENS = "The request (about %d tokens) is more than the model has room for (%d)";
    public static final String LORE_ENTRIES_WERE_LEFT_OUT = "%d lore entries were left out to fit the context";
    public static final String RESET_TO_DEFAULT = "Reset to default";
    public static final String A_NEW_MANGA_STARTS = "A new manga starts with these settings. A manga you made already keeps its own.";
    public static final String TEXT_BEFORE_EVERY_REQUEST = "Text before every request";
    public static final String PUT_INTO_THE_SYSTEM_MESSAGE = "Put into the system message, before the lore. For instructions that hold for all of your mangas.";
    public static final String CONTEXT_PARTS_BEFORE = "Context parts before";
    public static final String CONTEXT_PARTS_AFTER = "Context parts after";
    public static final String DEFAULT_SCRIPT_PROMPT = "Default script prompt";
    public static final String EMPTY_OR_UNCHANGED_THE_BUILT_IN_PROMPT = "Empty or unchanged: the built-in prompt is used";
    public static final String DEFAULT_TAGS_PROMPT = "Default tags prompt";
    public static final String DEFAULT_ADDITIONAL_RULES = "Default additional rules";
    public static final String THE_STORY_HAS_NO_TEXT = "The story has no text in the parts of this section";
    public static final String GENERATE_OR_WRITE_THE_SCRIPT = "Generate or write the script of the section first";
    public static final String MANGA_GENERATOR_SETTINGS = "Manga Generator Settings";
    public static final String MANGA_GENERATOR_WRITE_A_SCRIPT = "Manga Generator: write a script";
    public static final String MANGA_GENERATOR_WRITE_THE_IMAGE_TAGS = "Manga Generator: write the image tags";
    public static final String TRANSLATION = "Translation";
    public static final String TRANSLATE = "Translate";
    public static final String NO_TRANSLATION_YET = "No translation yet. Translate the script, or write it.";
    public static final String TRANSLATION_COPIED = "Translation copied";
    public static final String SET_THE_TARGET_LANGUAGE_FIRST = "Set the target language first (Translation, in the settings of the manga)";
    public static final String THE_LANGUAGE_THE_SCRIPTS_ARE_TRANSLATED_INTO = "The language the scripts are translated into, which texts, and how";
    public static final String TRANSLATION_OF_THE_MANGA = "Translation of the manga";
    public static final String TARGET_LANGUAGE = "Target language";
    public static final String THE_LANGUAGE_THE_TRANSLATION_IS_WRITTEN_IN = "The language the translation is written in, named for the model (English, Brazilian Portuguese...)";
    public static final String WHAT_TO_TRANSLATE = "What to translate";
    public static final String DIALOGUE_ONLY = "Dialogue only";
    public static final String EVERYTHING_ON_THE_PAGE = "Everything on the page (dialogue, thoughts, captions, sound effects)";
    public static final String THE_WHOLE_SCRIPT = "The whole script";
    public static final String TRANSLATION_REQUIREMENTS = "Translation requirements";
    public static final String PUT_IN_PLACE_OF_TRANSLATIONRULES = "Put in place of {{translationRules}} in the translation prompt: how to translate names, honorifics, terms...";
    public static final String AUTO_TRANSLATE = "Auto-translate";
    public static final String TRANSLATE_A_SCRIPT_AS_SOON = "Translate the script of a section as soon as it is generated";
    public static final String TRANSLATION_PROMPT = "Translation prompt";
    public static final String DEFAULT_TRANSLATION_PROMPT = "Default translation prompt";
    public static final String TRANSLATIONS_ONLY = "Translations only";
    public static final String TRANSLATE_THE_SCRIPTS = "Translate the scripts of the sections that have no translation, until there are none or you stop it";
    public static final String CONTINUOUS_MODE_IS_FINISHED_EVERY_SCRIPT_TRANSLATED = "Continuous mode is finished: every script has its translation";
    public static final String ALL_SCRIPTS_TRANSLATIONS_AND_TAGS_COPIED = "All scripts, translations and tags copied";
    public static final String MANGA_GENERATOR_TRANSLATE_A_SCRIPT = "Manga Generator: translate a script";
    public static final String DRAW_PAGES = "Draw pages";
    public static final String DRAW_PAGES_HELP = "Turns the scripts into finished pages: panels drawn by image models, with speech bubbles";
    public static final String MANGA_GENERATOR_DRAW_PAGES = "Manga Generator: draw pages";
    public static final String PAGES_OF = "Pages of %s";
    public static final String ADD_PAGES = "Add pages";
    public static final String MOVE_THE_PAGE_UP = "Move the page up";
    public static final String MOVE_THE_PAGE_DOWN = "Move the page down";
    public static final String DELETE_THE_PAGE = "Delete the page";
    public static final String DELETE_THE_PAGE_QUESTION = "Delete this page and its pictures?";
    public static final String PLAN_THE_PAGE = "Plan the page";
    public static final String PLAN_THE_PAGE_HELP = "The model turns the script into the orders for the panels. Look at them under Panels before you draw.";
    public static final String PLAN_THE_PAGE_AGAIN = "Plan the page again? Its panels and their pictures are deleted.";
    public static final String DRAW_THE_PAGE = "Draw the page";
    public static final String DRAW_THE_PAGE_HELP = "Does what is left to do: plans, draws, checks and corrects the panels and places the bubbles";
    public static final String DRAW_ALL_PAGES = "Draw all pages";
    public static final String DOWNLOAD_THE_PAGE = "Download the page";
    public static final String DOWNLOAD_ALL_PAGES = "Download all pages";
    public static final String STOP = "Stop";
    public static final String STARTING = "Starting...";
    public static final String STOPPING = "Stopping...";
    public static final String DRAWING_SETTINGS = "Drawing settings";
    public static final String PAGE = "Page";
    public static final String PANELS = "Panels";
    public static final String CHARACTERS_AND_LOOK = "Characters and look";
    public static final String PANELS_GOOD_AND_BAD = "Good panels: %d of %d, with problems: %d";
    public static final String THE_IMAGE_GENERATOR_IS_NEEDED = "Drawing needs the Image Generator extension with at least one image backend in its settings";
    public static final String CHOOSE_THE_IMAGE_BACKENDS = "Choose the image backends for the sheets and the panels in the drawing settings";
    public static final String THE_MODEL_CANT_SEE_PICTURES = "%s does not read images, so the panels and the sheets are not checked";
    public static final String NO_SHEETS_FOR = "These characters have no sheet and would look different in every panel: %s. Draw anyway?";
    public static final String DRAWING_THE_SHEET = "Drawing the sheet of %s (%d of %d)";
    public static final String PLANNING_THE_PAGE = "Planning page %d of %d";
    public static final String DRAWING_A_PANEL = "Drawing panel %d of %s (%d to go)";
    public static final String CHECKING_THE_SHEETS = "Checking the sheets (%d of %d)";
    public static final String THE_CHECKING_MODEL_IS_BLIND = "The checking model does not read images. Choose another one in the drawing settings.";
    public static final String CORRECTING_NEEDS_REFERENCES = "The image model of the panels takes no reference pictures, so it can't correct one.";
    public static final String WHAT_TO_CHANGE_IN_A_SHEET = "One instruction in English, for example: Make the shoes of both figures brown.";
    public static final String CHECK_A_SHEET_HELP = "The checking model compares the picture with the description. What is wrong is corrected or drawn again; the picture of now can be brought back.";
    public static final String SHEET_CHECK_PROMPT = "Prompt of the check of the sheets";
    public static final String WHAT_THE_SHEET_IS_TO_SHOW = "What the sheet was ordered to show, with the description of the character";
    public static final String CHECKING_THE_PANELS = "Checking the panels (%d of %d)";
    public static final String PLACING_THE_TEXTS = "Placing the bubbles (%d of %d)";
    public static final String WRITE_A_SCRIPT_FIRST = "Write a script first";
    public static final String THE_ANSWER_HAS_ANOTHER_FORM = "The model did not answer in the form it was asked for";
    public static final String NO_PAGES_YET = "No pages yet. Add pages of the scripts to draw them.";
    public static final String THE_PAGE_IS_NOT_PLANNED = "The page is not planned yet. Plan it to see its panels, or draw it right away.";
    public static final String MOVE_THE_BUBBLES = "Drag a bubble to move it, and its tip to point it somewhere else";
    public static final String LAYOUT_OF_THE_PAGE = "Layout";
    public static final String LAYOUT_OF_THE_PAGE_HELP = "The panels in each row, from the top. A panel that changes its size should be drawn again.";
    public static final String PANEL_X = "Panel %d";
    public static final String ACCEPT = "Accept";
    public static final String DRAW_AGAIN = "Draw again";
    public static final String DRAW_AGAIN_HELP = "Draws a new picture from the order: for a wrong pose or composition";
    public static final String CORRECT = "Correct";
    public static final String CORRECT_HELP = "Changes something in this picture and keeps the rest: for a detail, a colour, an accessory";
    public static final String CHECK_AGAIN = "Check again";
    public static final String PREVIOUS_PICTURE = "Previous picture";
    public static final String WHAT_IS_SEEN = "What is seen";
    public static final String WHAT_IS_SEEN_HELP = "The order for the image model, in English, with the characters in square brackets. After a change, draw the panel again.";
    public static final String CHARACTERS = "Characters";
    public static final String PLACE = "Place";
    public static final String ADD_A_TEXT = "Add a text";
    public static final String SPEECH_BUBBLE = "Speech";
    public static final String THOUGHT_BUBBLE = "Thought";
    public static final String CAPTION_BOX = "Caption";
    public static final String SOUND_EFFECT = "Sound effect";
    public static final String KIND_OF_THE_TEXT = "Kind of the text";
    public static final String SPEAKER = "Speaker";
    public static final String WORDS = "Words";
    public static final String POINTS_TO_THE_SPEAKER = "Points to the speaker";
    public static final String REMOVE_THE_TEXT = "Remove the text";
    public static final String STATE_TO_DRAW = "To be drawn";
    public static final String STATE_TO_DRAW_AGAIN = "To be drawn again";
    public static final String STATE_TO_CORRECT = "To be corrected";
    public static final String STATE_TO_CHECK = "To be checked";
    public static final String STATE_GOOD = "Good";
    public static final String STATE_BAD = "Has problems";
    public static final String STATE_UNCHECKED = "Not checked";
    public static final String WHAT_TO_CHANGE = "What to change";
    public static final String WHAT_TO_CHANGE_HELP = "One instruction in English, for example: Give [Anna] her red scarf back. A pose is better drawn again.";
    public static final String CHARACTERS_HELP = "The description of a character and the sheet of the outfit go into every panel, so the character looks the same on all pages of the book.";
    public static final String ADD_A_CHARACTER = "Add a character";
    public static final String FIND_CHARACTERS = "Find characters";
    public static final String FIND_CHARACTERS_HELP = "The model lists the characters of the scripts and their outfits that are missing here and describes them from the lore";
    public static final String DRAW_MISSING_SHEETS = "Draw missing sheets";
    public static final String DRAW_THE_SHEET = "Draw the sheet";
    public static final String UPLOAD_A_SHEET = "Upload a sheet";
    public static final String CHARACTER_SHEET = "Character sheet";
    public static final String NAME_IN_THE_SCRIPT = "Name in the script";
    public static final String LOOK = "Look";
    public static final String LOOK_HELP = "How the character always looks, in English: age, build, hair, eyes, accessories. What they wear belongs to the outfits. After a change, draw the sheet again.";
    public static final String DELETE_THE_CHARACTER_QUESTION = "Delete this character and the sheet?";
    public static final String DESCRIBE_THE_CHARACTER_FIRST = "Describe the look of a character first";
    public static final String PLACES = "Places";
    public static final String PLACES_HELP = "The planning adds the places it finds. Their words go into every panel there, and a panel is drawn after the one before it at the same place.";
    public static final String ADD_A_PLACE = "Add a place";
    public static final String LOOK_AND_LIGHT = "Look and light, in English";
    public static final String STYLE_OF_THE_BOOK = "Drawing style of this book";
    public static final String STYLE_OF_THE_BOOK_HELP = "Put behind the order of every panel, in English. Empty: the style of the drawing profile.";
    public static final String RIGHT_TO_LEFT = "Read from right to left";
    public static final String NO_PAGES_IN_THE_SCRIPTS = "The scripts of this manga have no pages. A page is a heading \"# PAGE 1\", its panels are headings \"## PANEL 1\".";
    public static final String PAGE_OF_SECTION = "%s (section %d, panels: %d)";
    public static final String TAKE_THE_TRANSLATIONS = "Take the translated scripts";
    public static final String PLANNING_MODEL = "Planning model";
    public static final String PLANNING_MODEL_HELP = "Writes the orders for the panels, finds the characters and, when it reads images, places the bubbles";
    public static final String CHECKING_MODEL = "Checking model";
    public static final String CHECKING_MODEL_HELP = "Compares every picture with the character sheets and the order; it has to read images";
    public static final String THE_ONE_OF_THE_SCRIPTS = "The one of the scripts";
    public static final String THE_ONE_THAT_PLANS = "The one that plans";
    public static final String CHECK_THE_PANELS = "Check the panels and the sheets";
    public static final String CORRECTION_ROUNDS = "Correction rounds";
    public static final String CORRECTION_ROUNDS_HELP = "How often a panel with problems is corrected or drawn again before it is left to you";
    public static final String CHECK_BEFORE_THE_NEXT = "Finish a panel before the next one of its place";
    public static final String CHECK_BEFORE_THE_NEXT_HELP = "Mistakes are not passed on to the next panels, but the models change places more often";
    public static final String DRAWING = "Drawing";
    public static final String SHEET_BACKEND = "Image backend for the sheets";
    public static final String SHEET_BACKEND_HELP = "Draws from text alone";
    public static final String PANEL_BACKEND = "Image backend for the panels";
    public static final String IMAGE_MODEL = "Image model";
    public static final String IMAGE_MODEL_HELP = "Used the next time the panel is drawn or corrected";
    public static final String DEFAULT_MODEL = "Default: %s";
    public static final String PANEL_BACKEND_HELP = "A workflow with reference pictures ({{image1}}...), or the characters change from panel to panel";
    public static final String REFERENCE_PICTURES = "reference pictures: %d";
    public static final String WIDE_WIDTH = "Wide panel, width";
    public static final String WIDE_HEIGHT = "Wide panel, height";
    public static final String HALF_WIDTH = "Half panel, width";
    public static final String HALF_HEIGHT = "Half panel, height";
    public static final String SHEET_WIDTH = "Sheet, width";
    public static final String SHEET_HEIGHT = "Sheet, height";
    public static final String PANEL_STYLE = "Drawing style";
    public static final String SHEET_PROMPT = "Prompt of the sheets";
    public static final String PLAN_PROMPT = "Prompt of the planning";
    public static final String CHECK_PROMPT = "Prompt of the check";
    public static final String CAST_PROMPT = "Prompt of Find characters";
    public static final String DRAWING_PROFILE = "Drawing profile";
    public static final String DRAWING_PROFILES = "Drawing profiles";
    public static final String DRAWING_PROFILE_HELP = "The style, the prompts and the LoRAs of this book's pages. After a change draw the sheets again: the panels take the look of the sheets.";
    public static final String DRAWING_PROFILES_HELP = "The Default is used by every book that has no other profile. A book chooses its profile on the tab Characters and look.";
    public static final String DEFAULT_PROFILE = "Default";
    public static final String BLACK_AND_WHITE_MANGA = "Black and white manga";
    public static final String WESTERN_COMIC = "Western comic";
    public static final String NEW_PROFILE = "New profile";
    public static final String NAME_OF_THE_PROFILE = "Name of the profile";
    public static final String ADD_A_PROFILE = "Add a profile";
    public static final String DUPLICATE_THE_PROFILE = "Duplicate the profile";
    public static final String DELETE_THE_PROFILE = "Delete the profile";
    public static final String COPY_OF = "%s (copy)";
    public static final String EMPTY_OR_UNCHANGED_THE_DEFAULT = "Empty or unchanged: the text of the Default is used";
    public static final String THE_TOKEN_BUDGET_OF_THE_MANGA = "The token budget of the manga";
    public static final String THE_ADDITIONAL_RULES_OF_THE_MANGA = "The additional rules";
    public static final String WHAT_IS_TRANSLATED_AS_INSTRUCTIONS = "The instructions of What to translate";
    public static final String THE_TRANSLATION_REQUIREMENTS = "The translation requirements";
    public static final String THE_CHARACTERS_THAT_ARE_THERE = "The characters and outfits that are there";
    public static final String THE_BACKGROUND_WITH_ITS_HEADING = "The lore of the scripts with its heading, empty when there is none";
    public static final String THE_SCRIPTS_OF_THE_MANGA = "The scripts of the manga";
    public static final String THE_LOOK_AND_THE_CLOTHES = "The description of the character and the clothes of the outfit";
    public static final String HOW_MANY_PANELS = "The number of panels of the page";
    public static final String THE_SHAPE_OF_EACH_PANEL = "The shape of each panel, wide or nearly square";
    public static final String THE_CHARACTERS_WITH_LOOKS = "The characters with their descriptions and outfits";
    public static final String THE_KNOWN_PLACES = "The places that are there";
    public static final String THE_SCRIPT_OF_THE_PAGE = "The script of the page";
    public static final String WHAT_THE_PICTURES_SHOW = "What each picture the model gets shows";
    public static final String THE_ORDER_OF_THE_PANEL = "What is to be seen in the panel, with its place";
    public static final String THE_PROMPT_IS_NOT_VALID = "The prompt is not a valid template: %s";
    public static final String IS_NOT_IN_THE_PICTURE = "%s is not in the picture.";
    public static final String IS_IN_THE_PICTURE_TWICE = "%s is in the picture more than once.";
    public static final String SHEET_LORA = "LoRA of the sheets";
    public static final String PANEL_LORA = "LoRA of the panels";
    public static final String LORA_STRENGTH = "Strength";
    public static final String NO_LORA = "None";
    public static final String LORA_HELP = "A file of the server for the image model of this backend; you can also type its name";
    public static final String LORA_NEEDS_A_PLACEHOLDER = "The workflow of this backend has no {{lora}} in a LoRA loader";
    public static final String START_THE_SERVER_FOR_THE_LORAS = "Start the image server if it is not running and read its LoRAs";
    public static final String READING_THE_LORAS = "Reading the LoRAs";
    public static final String THE_LORAS_COULD_NOT_BE_READ = "The LoRAs of the server could not be read: %s";
    public static final String OUTFIT = "Outfit";
    public static final String OUTFIT_OF = "Outfit of %s";
    public static final String BACK_VIEW = "Back view";
    public static final String DRAW_THE_BACK = "Draw the back";
    public static final String UPLOAD_A_BACK = "Upload a back view";
    public static final String REMOVE_THE_BACK = "Remove the back view";
    public static final String ON_THE_BACK = "On the back";
    public static final String ON_THE_BACK_HELP = "What only the back shows, in English, such as an emblem or a backpack. Used in the panels that show the character from behind.";
    public static final String DRAWING_THE_BACK = "Drawing the back of %s (%d of %d)";
    public static final String SHEET_FIRST = "Draw or upload the sheet first: the back is drawn after it";
    public static final String BACK_NEEDS_REFERENCES = "The image model of the panels takes no reference pictures. Upload a back view instead.";
    public static final String SEEN_FROM_BEHIND = "Seen from behind";
    public static final String SEEN_FROM_BEHIND_HELP = "They are drawn after their back views";
    public static final String USUAL_OUTFIT = "Usual";
    public static final String MOVE_THE_OUTFIT_UP = "Move the outfit up. The first one is the usual one, and the sheets of the others are drawn after it";
    public static final String MOVE_THE_OUTFIT_DOWN = "Move the outfit down";
    public static final String MOVE_THE_CHARACTER_UP = "Move the character up";
    public static final String MOVE_THE_CHARACTER_DOWN = "Move the character down";
    public static final String OUTFIT_EXAMPLE = "For example: evening dress";
    public static final String CLOTHES = "Clothes";
    public static final String CLOTHES_HELP = "What the character wears, in English, with the colours; also anything else that is different only in this outfit";
    public static final String ADD_AN_OUTFIT = "Add an outfit";
    public static final String ADD_AN_OUTFIT_HELP = "Its sheet is drawn after a sheet the character has, so the face stays the same. The planning chooses the outfit of every panel by its name.";
    public static final String DELETE_THE_OUTFIT = "Delete the outfit";
    public static final String DELETE_THE_OUTFIT_QUESTION = "Delete this outfit and its sheet? Panels with it take the usual one.";
    public static final String WEARS_ANOTHER_OUTFIT = "%s wears another outfit";
    public static final String HAS_TOO_MANY_HANDS = "%s has %d hands";
    public static final String STATE_GOOD_WITH_NOTES = "Good, with notes";
    public static final String CORRECT_A_PART = "Correct a part";
    public static final String CORRECT_A_PART_HELP = "Paint over all of what is wrong. Only the marked part is drawn again, the rest of the picture stays as it is.";
    public static final String BRUSH = "Brush";
    public static final String BRUSH_SMALL = "Small";
    public static final String BRUSH_MEDIUM = "Medium";
    public static final String BRUSH_LARGE = "Large";
    public static final String EXPORT = "Export";
    public static final String EXPORT_THE_CHARACTER_HELP = "A ZIP file with the description, the outfits and their sheets and back views, for another book";
    public static final String IMPORT_A_CHARACTER = "Import a character";
    public static final String IMPORT_A_CHARACTER_HELP = "Adds the character of a ZIP file that was exported here. The characters that are there stay as they are.";
    public static final String CHARACTER_IMPORTED = "%s was imported";
    public static final String NO_CHARACTER_FILE = "This is not a file with an exported character";
    public static final String CHARACTER_FILE_IS_NEWER = "The file comes from a newer version of the extension";
    public static final String CHARACTER_FILE_HAS_NO_PICTURE = "The picture %s is missing in the file";
    public static final String CHARACTER_FILE_IS_TOO_LARGE = "The file is too large";
    public static final String LOG = "Log";
    public static final String LOG_HELP = "Every step with its pictures, and what the models thought and answered. The picture of an earlier step can be used again.";
    public static final String LOG_OF = "Log: %s";
    public static final String LOG_IS_EMPTY = "Nothing was written down yet";
    public static final String LOG_IS_GONE = "The texts of this step are not there any more";
    public static final String CLEAR_THE_LOG = "Clear the log";
    public static final String CLEAR_THE_LOG_QUESTION = "Clear the log? The pictures of its steps are deleted, except the ones that are in use.";
    public static final String LOG_PLAN = "Plan of the page";
    public static final String LOG_POSES = "Poses";
    public static final String LOG_STEPS = "Orders of the steps";
    public static final String LOG_DRAW = "Drawing";
    public static final String LOG_ADD_A_CHARACTER = "A character is added";
    public static final String LOG_CORRECT = "Correction";
    public static final String LOG_CHECK = "Check";
    public static final String LOG_TEXTS = "Places of the texts";
    public static final String LOG_OTHER = "Uploaded or converted picture";
    public static final String LOG_FAILED = "Failed";
    public static final String VERDICT_CORRECT = "Has problems: corrected next";
    public static final String VERDICT_DRAW_AGAIN = "Has problems: drawn again next";
    public static final String VERDICT_STAYS = "Has problems: left to you";
    public static final String VERDICT_EARLIER_STAYS = "Has problems: an earlier picture was better and stays";
    public static final String USE_THIS_PICTURE = "Use this picture";
    public static final String THE_PICTURE_NOW = "This is the picture now";
    public static final String REASONING = "Reasoning";
    public static final String NO_REASONING = "The model showed none";
    public static final String ANSWER = "Answer";
    public static final String ORDER = "Order";
    public static final String WHAT_WAS_SENT = "What the model was sent";
    public static final String PICTURE_X = "Picture %d";
    public static final String MARKED_PART = "Marked part";
    public static final String SECONDS = "%d s";
    public static final String KEEP_A_LOG = "Keep a log";
    public static final String KEEP_A_LOG_HELP = "Every try of a panel and a sheet stays with its picture, and can be used again. Takes space: a picture is one or two megabytes.";
    public static final String REFERENCE_PICTURE = "Reference picture";
    public static final String UPLOAD_A_REFERENCE = "Upload a reference picture";
    public static final String UPLOAD_A_REFERENCE_HELP = "A picture of the character in any pose, for example a portrait or a scene. The sheet is drawn after it.";
    public static final String REMOVE_THE_REFERENCE = "Remove the reference picture";
    public static final String REFERENCE_IS_ONLY_DESCRIBED = "The image model of the panels takes no pictures: the sheet is drawn from the description alone.";
    public static final String DESCRIBE_THE_PICTURE = "Describe it";
    public static final String DESCRIBE_THE_PICTURE_HELP = "The checking model writes the look and the clothes from the picture. You can change them before they are saved.";
    public static final String DESCRIPTION_FROM_THE_PICTURE = "Description from the picture";
    public static final String DESCRIPTION_FROM_THE_PICTURE_HELP = "These texts replace the ones of the character. An empty field leaves its text as it is.";
    public static final String LOOK_COUNTS_FOR_ALL_OUTFITS = "Counts for all outfits of the character";
    public static final String NOT_IN_THE_PICTURE = "Not in the picture, chosen by the model: %s";
    public static final String LOOKING_AT_THE_PICTURE = "Describing the picture";
    public static final String LOG_DESCRIBE = "Description of the reference picture";
    public static final String REFINE = "Refine with a note";
    public static final String REFINE_HELP = "Checks and corrects the picture again, with what you tell the models. Stops the work that is going on.";
    public static final String NOTE_FOR_THE_MODELS = "Note for the models";
    public static final String NOTE_FOR_THE_MODELS_HELP = "What is still wrong, or what may stay as it is, best in English. It counts more than the description, for the checks and for every new try, until you change it. Without a note the work just goes on.";
    public static final String CONTINUE = "Continue";
    public static final String YOUR_NOTE = "Your note: %s";
    public static final String TO_MONOCHROME = "To monochrome";
    public static final String TO_MONOCHROME_HELP = "Takes the colours out of this picture. Nothing is drawn again, and the picture of now can be brought back. The settings are kept for the next picture of the book.";
    public static final String MONOCHROME_PREVIEW = "Preview in monochrome";
    public static final String MONOCHROME_LOOK = "Look";
    public static final String LOOK_GREYS = "All greys";
    public static final String LOOK_FLAT = "A few flat greys";
    public static final String LOOK_TONES = "Screentone";
    public static final String LOOK_INK = "Only black and white";
    public static final String BRIGHTNESS = "Brightness";
    public static final String CONTRAST = "Contrast";
    public static final String SHADES = "Shades";
    public static final String DOT_SIZE = "Size of the dots";
    public static final String CONVERT = "Convert";
    public static final String PICTURE_CANT_BE_READ = "This picture is in a format that can't be converted. Upload it as PNG or JPEG.";
    public static final String UNDO_THE_LAST_MARK = "Undo the last mark";
    public static final String WHAT_IS_TO_BE_THERE = "What is to be there";
    public static final String WHAT_IS_TO_BE_THERE_HELP = "For example: his hand rests on the wooden railing. Mark both the place where it is now and the place where it is to be.";
    public static final String MARK_A_PART_FIRST = "Mark a part of the picture first.";
    public static final String POSES = "Poses";
    public static final String POSES_TOOLTIP = "Place the characters as stick figures; the panel is drawn after them";
    public static final String POSES_HELP = "Drag the joints. The neck moves the whole figure, an elbow or a knee takes along what hangs on it. What is outside of the frame is cut off in the picture. The fainter arm and leg are the left ones.";
    public static final String SUGGEST_POSES = "Suggest poses";
    public static final String SUGGEST_POSES_HELP = "The planning model places the figures as the order of the panel says; the figures here are replaced";
    public static final String LOOKING_FOR_POSES = "Looking for poses…";
    public static final String WITHOUT_POSES = "Without poses";
    public static final String SAVE_AND_DRAW = "Save and draw";
    public static final String ADD_A_FIGURE = "Add a figure";
    public static final String START_FROM_A_POSTURE = "Start from a posture";
    public static final String LOOKS_TO = "Looks to";
    public static final String LARGER = "Larger";
    public static final String SMALLER = "Smaller";
    public static final String TURN_TO_THE_OTHER_SIDE = "Turn to the other side";
    public static final String REMOVE_THE_FIGURE = "Remove the figure";
    public static final String POSTURE_STANDING = "Standing";
    public static final String POSTURE_WALKING = "Walking";
    public static final String POSTURE_SITTING = "Sitting";
    public static final String POSTURE_KNEELING = "Kneeling";
    public static final String POSTURE_CROUCHING = "Crouching";
    public static final String POSTURE_LYING = "Lying";
    public static final String FACING_FRONT = "To the viewer";
    public static final String FACING_FRONT_LEFT = "To the front left";
    public static final String FACING_LEFT = "To the left";
    public static final String FACING_BACK_LEFT = "To the back left";
    public static final String FACING_BACK = "Away from the viewer";
    public static final String FACING_BACK_RIGHT = "To the back right";
    public static final String FACING_RIGHT = "To the right";
    public static final String FACING_FRONT_RIGHT = "To the front right";
    public static final String POSES_WHERE_NEEDED = "Stick figures where they are needed";
    public static final String POSES_WHERE_NEEDED_HELP = "The planning model places the characters of a panel where words are not enough, such as both hands on a railing, and of a panel that was drawn with a wrong pose";

    @Override
    protected void loadKeys() {
        ja(MANGA_GENERATOR, "マンガジェネレーター");
        zh(MANGA_GENERATOR, "漫画生成器");
        fr(MANGA_GENERATOR, "Générateur de manga");
        es(MANGA_GENERATOR, "Generador de manga");
        de(MANGA_GENERATOR, "Manga-Generator");
        ko(MANGA_GENERATOR, "만화 생성기");
        it(MANGA_GENERATOR, "Generatore di manga");

        ja(OPEN_A_BOOK_FIRST, "先に本を開いてください");
        zh(OPEN_A_BOOK_FIRST, "请先打开一本书");
        fr(OPEN_A_BOOK_FIRST, "Ouvrez d'abord un livre");
        es(OPEN_A_BOOK_FIRST, "Abre primero un libro");
        de(OPEN_A_BOOK_FIRST, "Öffne zuerst ein Buch");
        ko(OPEN_A_BOOK_FIRST, "먼저 책을 여세요");
        it(OPEN_A_BOOK_FIRST, "Apri prima un libro");

        ja(NEW_MANGA, "新しいマンガ");
        zh(NEW_MANGA, "新建漫画");
        fr(NEW_MANGA, "Nouveau manga");
        es(NEW_MANGA, "Nuevo manga");
        de(NEW_MANGA, "Neuer Manga");
        ko(NEW_MANGA, "새 만화");
        it(NEW_MANGA, "Nuovo manga");

        ja(RENAME_THE_MANGA, "マンガの名前を変更");
        zh(RENAME_THE_MANGA, "重命名漫画");
        fr(RENAME_THE_MANGA, "Renommer le manga");
        es(RENAME_THE_MANGA, "Renombrar el manga");
        de(RENAME_THE_MANGA, "Den Manga umbenennen");
        ko(RENAME_THE_MANGA, "만화 이름 바꾸기");
        it(RENAME_THE_MANGA, "Rinomina il manga");

        ja(MOVE_THE_MANGA, "マンガを左へ移動");
        zh(MOVE_THE_MANGA, "将漫画左移");
        fr(MOVE_THE_MANGA, "Déplacer le manga vers la gauche");
        es(MOVE_THE_MANGA, "Mover el manga a la izquierda");
        de(MOVE_THE_MANGA, "Den Manga nach links verschieben");
        ko(MOVE_THE_MANGA, "만화를 왼쪽으로 이동");
        it(MOVE_THE_MANGA, "Sposta il manga a sinistra");

        ja(MOVE_THE_MANGA_TO_THE_RIGHT, "マンガを右へ移動");
        zh(MOVE_THE_MANGA_TO_THE_RIGHT, "将漫画右移");
        fr(MOVE_THE_MANGA_TO_THE_RIGHT, "Déplacer le manga vers la droite");
        es(MOVE_THE_MANGA_TO_THE_RIGHT, "Mover el manga a la derecha");
        de(MOVE_THE_MANGA_TO_THE_RIGHT, "Den Manga nach rechts verschieben");
        ko(MOVE_THE_MANGA_TO_THE_RIGHT, "만화를 오른쪽으로 이동");
        it(MOVE_THE_MANGA_TO_THE_RIGHT, "Sposta il manga a destra");

        ja(DELETE_THE_MANGA, "マンガを削除");
        zh(DELETE_THE_MANGA, "删除漫画");
        fr(DELETE_THE_MANGA, "Supprimer le manga");
        es(DELETE_THE_MANGA, "Eliminar el manga");
        de(DELETE_THE_MANGA, "Den Manga löschen");
        ko(DELETE_THE_MANGA, "만화 삭제");
        it(DELETE_THE_MANGA, "Elimina il manga");

        ja(TOKEN_BUDGET, "トークン予算");
        zh(TOKEN_BUDGET, "令牌预算");
        fr(TOKEN_BUDGET, "Budget de jetons");
        es(TOKEN_BUDGET, "Presupuesto de tokens");
        de(TOKEN_BUDGET, "Token-Budget");
        ko(TOKEN_BUDGET, "토큰 예산");
        it(TOKEN_BUDGET, "Budget di token");

        ja(HOW_LONG_A_SCRIPT, "モデルに求めるスクリプトの長さ");
        zh(HOW_LONG_A_SCRIPT, "要求模型生成的脚本长度");
        fr(HOW_LONG_A_SCRIPT, "La longueur du script demandé au modèle");
        es(HOW_LONG_A_SCRIPT, "Qué extensión de guion se le pide al modelo");
        de(HOW_LONG_A_SCRIPT, "Wie langes Skript vom Modell verlangt wird");
        ko(HOW_LONG_A_SCRIPT, "모델에 요청하는 스크립트의 길이");
        it(HOW_LONG_A_SCRIPT, "Quanto lungo deve essere il copione richiesto al modello");

        ja(PAGES_PER_SECTION, "セクションあたりのページ数");
        zh(PAGES_PER_SECTION, "每节的页数");
        fr(PAGES_PER_SECTION, "Pages par section");
        es(PAGES_PER_SECTION, "Páginas por sección");
        de(PAGES_PER_SECTION, "Seiten je Sektion");
        ko(PAGES_PER_SECTION, "섹션당 페이지 수");
        it(PAGES_PER_SECTION, "Pagine per sezione");

        ja(PAGES, "ページ数");
        zh(PAGES, "页数");
        fr(PAGES, "Pages");
        es(PAGES, "Páginas");
        de(PAGES, "Seiten");
        ko(PAGES, "페이지 수");
        it(PAGES, "Pagine");

        ja(AUTOMATIC, "自動");
        zh(AUTOMATIC, "自动");
        fr(AUTOMATIC, "Automatique");
        es(AUTOMATIC, "Automático");
        de(AUTOMATIC, "Automatisch");
        ko(AUTOMATIC, "자동");
        it(AUTOMATIC, "Automatico");

        ja(RECOMMENDED_PAGES_HELP, "モデルに推奨するページ数。自動ではパートの長さとトークン予算から決まります");
        zh(RECOMMENDED_PAGES_HELP, "建议模型生成的页数；自动时根据段落长度和令牌预算确定");
        fr(RECOMMENDED_PAGES_HELP, "Le nombre de pages recommandé au modèle ; en automatique, il vient de la longueur des parties et du budget de jetons");
        es(RECOMMENDED_PAGES_HELP, "Cuántas páginas se le recomiendan al modelo; en automático sale de la longitud de las partes y del presupuesto de tokens");
        de(RECOMMENDED_PAGES_HELP, "Wie viele Seiten dem Modell empfohlen werden; automatisch ergibt es sich aus der Länge der Abschnitte und dem Token-Budget");
        ko(RECOMMENDED_PAGES_HELP, "모델에 권장하는 페이지 수. 자동이면 파트의 길이와 토큰 예산으로 정해집니다");
        it(RECOMMENDED_PAGES_HELP, "Quante pagine sono consigliate al modello; in automatico dipende dalla lunghezza delle parti e dal budget di token");

        ja(HOW_MANY_PAGES_THE_SECTION_SHOULD_HAVE, "セクションの推奨ページ数");
        zh(HOW_MANY_PAGES_THE_SECTION_SHOULD_HAVE, "本节的建议页数");
        fr(HOW_MANY_PAGES_THE_SECTION_SHOULD_HAVE, "Le nombre de pages recommandé pour la section");
        es(HOW_MANY_PAGES_THE_SECTION_SHOULD_HAVE, "El número de páginas recomendado para la sección");
        de(HOW_MANY_PAGES_THE_SECTION_SHOULD_HAVE, "Die empfohlene Seitenzahl der Sektion");
        ko(HOW_MANY_PAGES_THE_SECTION_SHOULD_HAVE, "섹션의 권장 페이지 수");
        it(HOW_MANY_PAGES_THE_SECTION_SHOULD_HAVE, "Il numero di pagine consigliato per la sezione");

        ja(PARTS_PER_SECTION, "セクションあたりのパート数");
        zh(PARTS_PER_SECTION, "每节的段落数");
        fr(PARTS_PER_SECTION, "Parties par section");
        es(PARTS_PER_SECTION, "Partes por sección");
        de(PARTS_PER_SECTION, "Abschnitte je Sektion");
        ko(PARTS_PER_SECTION, "섹션당 파트 수");
        it(PARTS_PER_SECTION, "Parti per sezione");

        ja(HOW_MANY_PARTS, "新しいセクションが脚色する物語のパート数");
        zh(HOW_MANY_PARTS, "新的一节改编的故事段落数");
        fr(HOW_MANY_PARTS, "Combien de parties de l'histoire une nouvelle section adapte");
        es(HOW_MANY_PARTS, "Cuántas partes de la historia adapta una sección nueva");
        de(HOW_MANY_PARTS, "Wie viele Abschnitte der Geschichte eine neue Sektion adaptiert");
        ko(HOW_MANY_PARTS, "새 섹션이 각색하는 이야기의 파트 수");
        it(HOW_MANY_PARTS, "Quante parti della storia adatta una nuova sezione");

        ja(CONTEXT_BEFORE, "前の文脈");
        zh(CONTEXT_BEFORE, "前文上下文");
        fr(CONTEXT_BEFORE, "Contexte avant");
        es(CONTEXT_BEFORE, "Contexto anterior");
        de(CONTEXT_BEFORE, "Kontext davor");
        ko(CONTEXT_BEFORE, "앞 컨텍스트");
        it(CONTEXT_BEFORE, "Contesto prima");

        ja(PARTS_BEFORE_THE_ADAPTED_ONES, "脚色するパートの前にある、新しいセクションが背景としてモデルに渡すパート");
        zh(PARTS_BEFORE_THE_ADAPTED_ONES, "新的一节作为背景交给模型的、位于改编段落之前的段落");
        fr(PARTS_BEFORE_THE_ADAPTED_ONES, "Parties avant celles adaptées qu'une nouvelle section donne au modèle comme arrière-plan");
        es(PARTS_BEFORE_THE_ADAPTED_ONES, "Partes anteriores a las adaptadas que una sección nueva da al modelo como trasfondo");
        de(PARTS_BEFORE_THE_ADAPTED_ONES, "Abschnitte vor den adaptierten, die eine neue Sektion dem Modell als Hintergrund gibt");
        ko(PARTS_BEFORE_THE_ADAPTED_ONES, "새 섹션이 모델에 배경으로 제공하는, 각색 대상 앞의 파트");
        it(PARTS_BEFORE_THE_ADAPTED_ONES, "Parti prima di quelle adattate che una nuova sezione dà al modello come sfondo");

        ja(CONTEXT_AFTER, "後の文脈");
        zh(CONTEXT_AFTER, "后文上下文");
        fr(CONTEXT_AFTER, "Contexte après");
        es(CONTEXT_AFTER, "Contexto posterior");
        de(CONTEXT_AFTER, "Kontext danach");
        ko(CONTEXT_AFTER, "뒤 컨텍스트");
        it(CONTEXT_AFTER, "Contesto dopo");

        ja(PARTS_AFTER_THE_ADAPTED_ONES, "脚色するパートの後にある、新しいセクションが背景としてモデルに渡すパート");
        zh(PARTS_AFTER_THE_ADAPTED_ONES, "新的一节作为背景交给模型的、位于改编段落之后的段落");
        fr(PARTS_AFTER_THE_ADAPTED_ONES, "Parties après celles adaptées qu'une nouvelle section donne au modèle comme arrière-plan");
        es(PARTS_AFTER_THE_ADAPTED_ONES, "Partes posteriores a las adaptadas que una sección nueva da al modelo como trasfondo");
        de(PARTS_AFTER_THE_ADAPTED_ONES, "Abschnitte nach den adaptierten, die eine neue Sektion dem Modell als Hintergrund gibt");
        ko(PARTS_AFTER_THE_ADAPTED_ONES, "새 섹션이 모델에 배경으로 제공하는, 각색 대상 뒤의 파트");
        it(PARTS_AFTER_THE_ADAPTED_ONES, "Parti dopo quelle adattate che una nuova sezione dà al modello come sfondo");

        ja(SCRIPT_PROMPT, "スクリプトのプロンプト");
        zh(SCRIPT_PROMPT, "脚本提示词");
        fr(SCRIPT_PROMPT, "Prompt du script");
        es(SCRIPT_PROMPT, "Prompt del guion");
        de(SCRIPT_PROMPT, "Skriptprompt");
        ko(SCRIPT_PROMPT, "스크립트 프롬프트");
        it(SCRIPT_PROMPT, "Prompt del copione");

        ja(TAGS_PROMPT, "タグのプロンプト");
        zh(TAGS_PROMPT, "标签提示词");
        fr(TAGS_PROMPT, "Prompt des tags");
        es(TAGS_PROMPT, "Prompt de las etiquetas");
        de(TAGS_PROMPT, "Tags-Prompt");
        ko(TAGS_PROMPT, "태그 프롬프트");
        it(TAGS_PROMPT, "Prompt dei tag");

        ja(ADDITIONAL_RULES, "追加ルール");
        zh(ADDITIONAL_RULES, "附加规则");
        fr(ADDITIONAL_RULES, "Règles supplémentaires");
        es(ADDITIONAL_RULES, "Reglas adicionales");
        de(ADDITIONAL_RULES, "Zusätzliche Regeln");
        ko(ADDITIONAL_RULES, "추가 규칙");
        it(ADDITIONAL_RULES, "Regole aggiuntive");

        ja(PUT_IN_PLACE_OF_ADDITIONALRULES, "スクリプトのプロンプトの {{additionalRules}} の代わりに入ります");
        zh(PUT_IN_PLACE_OF_ADDITIONALRULES, "替换脚本提示词中的 {{additionalRules}}");
        fr(PUT_IN_PLACE_OF_ADDITIONALRULES, "Mis à la place de {{additionalRules}} dans le prompt du script");
        es(PUT_IN_PLACE_OF_ADDITIONALRULES, "Se pone en lugar de {{additionalRules}} en el prompt del guion");
        de(PUT_IN_PLACE_OF_ADDITIONALRULES, "Wird im Skriptprompt anstelle von {{additionalRules}} eingesetzt");
        ko(PUT_IN_PLACE_OF_ADDITIONALRULES, "스크립트 프롬프트의 {{additionalRules}} 자리에 들어갑니다");
        it(PUT_IN_PLACE_OF_ADDITIONALRULES, "Messe al posto di {{additionalRules}} nel prompt del copione");

        ja(COPY_ALL, "すべてコピー");
        zh(COPY_ALL, "全部复制");
        fr(COPY_ALL, "Tout copier");
        es(COPY_ALL, "Copiar todo");
        de(COPY_ALL, "Alles kopieren");
        ko(COPY_ALL, "모두 복사");
        it(COPY_ALL, "Copia tutto");

        ja(ADD_SECTION, "セクションを追加");
        zh(ADD_SECTION, "添加一节");
        fr(ADD_SECTION, "Ajouter une section");
        es(ADD_SECTION, "Añadir sección");
        de(ADD_SECTION, "Sektion hinzufügen");
        ko(ADD_SECTION, "섹션 추가");
        it(ADD_SECTION, "Aggiungi sezione");

        ja(CONTINUOUS_MODE, "連続モード");
        zh(CONTINUOUS_MODE, "连续模式");
        fr(CONTINUOUS_MODE, "Mode continu");
        es(CONTINUOUS_MODE, "Modo continuo");
        de(CONTINUOUS_MODE, "Dauermodus");
        ko(CONTINUOUS_MODE, "연속 모드");
        it(CONTINUOUS_MODE, "Modalità continua");

        ja(STOP_CONTINUOUS_MODE, "連続モードを停止");
        zh(STOP_CONTINUOUS_MODE, "停止连续模式");
        fr(STOP_CONTINUOUS_MODE, "Arrêter le mode continu");
        es(STOP_CONTINUOUS_MODE, "Detener el modo continuo");
        de(STOP_CONTINUOUS_MODE, "Dauermodus beenden");
        ko(STOP_CONTINUOUS_MODE, "연속 모드 중지");
        it(STOP_CONTINUOUS_MODE, "Ferma la modalità continua");

        ja(SCRIPTS_ONLY, "スクリプトのみ");
        zh(SCRIPTS_ONLY, "仅脚本");
        fr(SCRIPTS_ONLY, "Scripts seulement");
        es(SCRIPTS_ONLY, "Solo guiones");
        de(SCRIPTS_ONLY, "Nur Skripte");
        ko(SCRIPTS_ONLY, "스크립트만");
        it(SCRIPTS_ONLY, "Solo copioni");

        ja(TAGS_ONLY, "タグのみ");
        zh(TAGS_ONLY, "仅标签");
        fr(TAGS_ONLY, "Tags seulement");
        es(TAGS_ONLY, "Solo etiquetas");
        de(TAGS_ONLY, "Nur Tags");
        ko(TAGS_ONLY, "태그만");
        it(TAGS_ONLY, "Solo tag");

        ja(WHAT_THE_CONTINUOUS_MODE_GENERATES, "連続モードが生成するもの：一度に一種類ずつ行うので、モデルは同じプロンプトを使い続けます");
        zh(WHAT_THE_CONTINUOUS_MODE_GENERATES, "连续模式生成的内容：每次只生成一种，因此模型始终使用同一个提示词");
        fr(WHAT_THE_CONTINUOUS_MODE_GENERATES, "Ce que génère le mode continu : il fait un seul genre à la fois, pour que le modèle garde le même prompt");
        es(WHAT_THE_CONTINUOUS_MODE_GENERATES, "Lo que genera el modo continuo: hace un tipo cada vez, para que el modelo conserve el mismo prompt");
        de(WHAT_THE_CONTINUOUS_MODE_GENERATES, "Was der Dauermodus generiert: Er erledigt jeweils eine Art, damit das Modell denselben Prompt behält");
        ko(WHAT_THE_CONTINUOUS_MODE_GENERATES, "연속 모드가 생성하는 것: 한 번에 한 종류씩 처리하므로 모델이 같은 프롬프트를 유지합니다");
        it(WHAT_THE_CONTINUOUS_MODE_GENERATES, "Cosa genera la modalità continua: fa un tipo alla volta, così il modello mantiene lo stesso prompt");

        ja(GENERATE_THE_TAGS, "スクリプトがありタグのないセクションのタグを、なくなるか停止するまで生成します");
        zh(GENERATE_THE_TAGS, "为有脚本但没有标签的各节生成标签，直到没有为止或你停止");
        fr(GENERATE_THE_TAGS, "Générer les tags des sections qui ont un script mais pas de tags, jusqu'à ce qu'il n'y en ait plus ou que vous l'arrêtiez");
        es(GENERATE_THE_TAGS, "Genera las etiquetas de las secciones que tienen guion pero no etiquetas, hasta que no quede ninguna o lo detengas");
        de(GENERATE_THE_TAGS, "Die Tags der Sektionen generieren, die ein Skript, aber keine Tags haben, bis es keine mehr gibt oder du ihn stoppst");
        ko(GENERATE_THE_TAGS, "스크립트는 있지만 태그가 없는 섹션의 태그를, 없어질 때까지 또는 중지할 때까지 생성합니다");
        it(GENERATE_THE_TAGS, "Genera i tag delle sezioni che hanno un copione ma non i tag, finché non ce ne sono più o finché non la fermi");

        ja(GENERATE_THE_SCRIPT, "スクリプトのないセクションのスクリプトを生成し、物語の次のパートのセクションを追加してそのスクリプトを生成し続けます。物語のパートがなくなるか、停止するまで続きます");
        zh(GENERATE_THE_SCRIPT, "为没有脚本的各节生成脚本，并持续为故事的后续段落添加新的一节并生成脚本，直到故事用完或你停止为止");
        fr(GENERATE_THE_SCRIPT, "Générer le script des sections qui n'en ont pas, et continuer à ajouter des sections pour les parties suivantes de l'histoire et à générer leurs scripts, jusqu'à la fin de l'histoire ou jusqu'à ce que vous l'arrêtiez");
        es(GENERATE_THE_SCRIPT, "Genera el guion de las secciones que no lo tienen, y sigue añadiendo secciones para las partes siguientes de la historia y generando sus guiones, hasta que se acabe la historia o lo detengas");
        de(GENERATE_THE_SCRIPT, "Das Skript der Sektionen generieren, die keines haben, und weiter Sektionen für die nächsten Abschnitte der Geschichte hinzufügen und ihre Skripte generieren, bis die Geschichte zu Ende ist oder du ihn stoppst");
        ko(GENERATE_THE_SCRIPT, "스크립트가 없는 섹션의 스크립트를 생성하고, 이야기가 끝나거나 중지할 때까지 이야기의 다음 파트를 위한 섹션을 계속 추가하며 스크립트를 생성합니다");
        it(GENERATE_THE_SCRIPT, "Genera il copione delle sezioni che non ne hanno, e continua ad aggiungere sezioni per le parti successive della storia e a generarne i copioni, finché la storia non finisce o finché non la fermi");

        ja(CONTINUOUS_MODE_IS_FINISHED, "連続モードが完了しました：すべてのスクリプトにタグがあります");
        zh(CONTINUOUS_MODE_IS_FINISHED, "连续模式已完成：所有脚本都已有标签");
        fr(CONTINUOUS_MODE_IS_FINISHED, "Le mode continu est terminé : chaque script a ses tags");
        es(CONTINUOUS_MODE_IS_FINISHED, "El modo continuo ha terminado: todos los guiones tienen sus etiquetas");
        de(CONTINUOUS_MODE_IS_FINISHED, "Der Dauermodus ist beendet: Jedes Skript hat seine Tags");
        ko(CONTINUOUS_MODE_IS_FINISHED, "연속 모드가 끝났습니다: 모든 스크립트에 태그가 있습니다");
        it(CONTINUOUS_MODE_IS_FINISHED, "La modalità continua è terminata: ogni copione ha i suoi tag");

        ja(CONTINUOUS_MODE_IS_FINISHED_THERE, "連続モードが完了しました：物語のパートがもうありません");
        zh(CONTINUOUS_MODE_IS_FINISHED_THERE, "连续模式已完成：故事中没有更多段落了");
        fr(CONTINUOUS_MODE_IS_FINISHED_THERE, "Le mode continu est terminé : il n'y a plus de parties de l'histoire");
        es(CONTINUOUS_MODE_IS_FINISHED_THERE, "El modo continuo ha terminado: no quedan más partes de la historia");
        de(CONTINUOUS_MODE_IS_FINISHED_THERE, "Der Dauermodus ist beendet: Es gibt keine weiteren Abschnitte der Geschichte");
        ko(CONTINUOUS_MODE_IS_FINISHED_THERE, "연속 모드가 끝났습니다: 이야기의 파트가 더 없습니다");
        it(CONTINUOUS_MODE_IS_FINISHED_THERE, "La modalità continua è terminata: non ci sono più parti della storia");

        ja(CONTINUOUS_MODE_STOPPED, "連続モードを停止しました");
        zh(CONTINUOUS_MODE_STOPPED, "连续模式已停止");
        fr(CONTINUOUS_MODE_STOPPED, "Mode continu arrêté");
        es(CONTINUOUS_MODE_STOPPED, "Modo continuo detenido");
        de(CONTINUOUS_MODE_STOPPED, "Dauermodus gestoppt");
        ko(CONTINUOUS_MODE_STOPPED, "연속 모드가 중지되었습니다");
        it(CONTINUOUS_MODE_STOPPED, "Modalità continua interrotta");

        ja(CONTINUOUS_MODE_STOPPED_THE_MODEL, "連続モードを停止しました：モデルが何も書きませんでした");
        zh(CONTINUOUS_MODE_STOPPED_THE_MODEL, "连续模式已停止：模型没有写出任何内容");
        fr(CONTINUOUS_MODE_STOPPED_THE_MODEL, "Mode continu arrêté : le modèle n'a rien écrit");
        es(CONTINUOUS_MODE_STOPPED_THE_MODEL, "Modo continuo detenido: el modelo no escribió nada");
        de(CONTINUOUS_MODE_STOPPED_THE_MODEL, "Dauermodus gestoppt: Das Modell hat nichts geschrieben");
        ko(CONTINUOUS_MODE_STOPPED_THE_MODEL, "연속 모드가 중지되었습니다: 모델이 아무것도 쓰지 않았습니다");
        it(CONTINUOUS_MODE_STOPPED_THE_MODEL, "Modalità continua interrotta: il modello non ha scritto nulla");

        ja(THERE_IS_NO_MANGA, "この本にはまだマンガがありません。プラスで作成してください。");
        zh(THERE_IS_NO_MANGA, "这本书还没有漫画。请用加号创建一个。");
        fr(THERE_IS_NO_MANGA, "Il n'y a pas encore de manga dans ce livre. Créez-en un avec le plus.");
        es(THERE_IS_NO_MANGA, "Todavía no hay ningún manga en este libro. Crea uno con el signo más.");
        de(THERE_IS_NO_MANGA, "In diesem Buch gibt es noch keinen Manga. Erstelle einen mit dem Plus.");
        ko(THERE_IS_NO_MANGA, "이 책에는 아직 만화가 없습니다. 더하기 버튼으로 만드세요.");
        it(THERE_IS_NO_MANGA, "Questo libro non ha ancora un manga. Creane uno con il più.");

        ja(CLOSE, "閉じる");
        zh(CLOSE, "关闭");
        fr(CLOSE, "Fermer");
        es(CLOSE, "Cerrar");
        de(CLOSE, "Schließen");
        ko(CLOSE, "닫기");
        it(CLOSE, "Chiudi");

        ja(NO_SECTIONS_YET_ADD_ONE, "セクションはまだありません。追加すると物語の最初のパートから始まります。");
        zh(NO_SECTIONS_YET_ADD_ONE, "还没有任何一节。添加一节，从故事的最初几段开始。");
        fr(NO_SECTIONS_YET_ADD_ONE, "Pas encore de sections. Ajoutez-en une pour commencer par les premières parties de l'histoire.");
        es(NO_SECTIONS_YET_ADD_ONE, "Todavía no hay secciones. Añade una para empezar con las primeras partes de la historia.");
        de(NO_SECTIONS_YET_ADD_ONE, "Noch keine Sektionen. Füge eine hinzu, um mit den ersten Abschnitten der Geschichte zu beginnen.");
        ko(NO_SECTIONS_YET_ADD_ONE, "아직 섹션이 없습니다. 이야기의 첫 파트부터 시작하도록 추가하세요.");
        it(NO_SECTIONS_YET_ADD_ONE, "Ancora nessuna sezione. Aggiungine una per iniziare con le prime parti della storia.");

        ja(MANGA_SCRIPT, "マンガスクリプト %d");
        zh(MANGA_SCRIPT, "漫画脚本 %d");
        fr(MANGA_SCRIPT, "Script de manga %d");
        es(MANGA_SCRIPT, "Guion de manga %d");
        de(MANGA_SCRIPT, "Manga-Skript %d");
        ko(MANGA_SCRIPT, "만화 스크립트 %d");
        it(MANGA_SCRIPT, "Copione del manga %d");

        ja(TITLE, "タイトル");
        zh(TITLE, "标题");
        fr(TITLE, "Titre");
        es(TITLE, "Título");
        de(TITLE, "Titel");
        ko(TITLE, "제목");
        it(TITLE, "Titolo");

        ja(SAVE, "保存");
        zh(SAVE, "保存");
        fr(SAVE, "Enregistrer");
        es(SAVE, "Guardar");
        de(SAVE, "Speichern");
        ko(SAVE, "저장");
        it(SAVE, "Salva");

        ja(CANCEL, "キャンセル");
        zh(CANCEL, "取消");
        fr(CANCEL, "Annuler");
        es(CANCEL, "Cancelar");
        de(CANCEL, "Abbrechen");
        ko(CANCEL, "취소");
        it(CANCEL, "Annulla");

        ja(DELETE_THE_MANGA_THIS_CANNOT, "マンガ「%s」を削除しますか？ 元に戻せません。");
        zh(DELETE_THE_MANGA_THIS_CANNOT, "删除漫画“%s”？此操作无法撤销。");
        fr(DELETE_THE_MANGA_THIS_CANNOT, "Supprimer le manga « %s » ? C'est irréversible.");
        es(DELETE_THE_MANGA_THIS_CANNOT, "¿Eliminar el manga \"%s\"? No se puede deshacer.");
        de(DELETE_THE_MANGA_THIS_CANNOT, "Den Manga „%s“ löschen? Das kann nicht rückgängig gemacht werden.");
        ko(DELETE_THE_MANGA_THIS_CANNOT, "만화 \"%s\"을(를) 삭제하시겠습니까? 되돌릴 수 없습니다.");
        it(DELETE_THE_MANGA_THIS_CANNOT, "Eliminare il manga \"%s\"? Non si può annullare.");

        ja(EMPTY_OR_UNCHANGED_THE_BUILT, "空または未変更の場合: 組み込みのテキストを使います");
        zh(EMPTY_OR_UNCHANGED_THE_BUILT, "留空或未修改：使用内置文本");
        fr(EMPTY_OR_UNCHANGED_THE_BUILT, "Vide ou inchangé : le texte intégré est utilisé");
        es(EMPTY_OR_UNCHANGED_THE_BUILT, "Vacío o sin cambios: se usa el texto integrado");
        de(EMPTY_OR_UNCHANGED_THE_BUILT, "Leer oder unverändert: Der eingebaute Text wird verwendet");
        ko(EMPTY_OR_UNCHANGED_THE_BUILT, "비어 있거나 변경하지 않으면: 내장 텍스트를 사용합니다");
        it(EMPTY_OR_UNCHANGED_THE_BUILT, "Vuoto o invariato: viene usato il testo integrato");

        ja(THE_STORY_HAS_NO_PARTS, "物語にはまだパートがありません");
        zh(THE_STORY_HAS_NO_PARTS, "故事还没有任何段落");
        fr(THE_STORY_HAS_NO_PARTS, "L'histoire n'a pas encore de parties");
        es(THE_STORY_HAS_NO_PARTS, "La historia todavía no tiene partes");
        de(THE_STORY_HAS_NO_PARTS, "Die Geschichte hat noch keine Abschnitte");
        ko(THE_STORY_HAS_NO_PARTS, "이야기에 아직 파트가 없습니다");
        it(THE_STORY_HAS_NO_PARTS, "La storia non ha ancora parti");

        ja(NO_NEW_PARTS, "別のセクションにできる新しい物語のパートがありません（物語は %d パート）");
        zh(NO_NEW_PARTS, "没有可再建一节的新故事段落（故事共有 %d 段）");
        fr(NO_NEW_PARTS, "Pas de nouvelles parties de l'histoire pour une autre section (l'histoire a %d parties)");
        es(NO_NEW_PARTS, "No hay partes nuevas de la historia para otra sección (la historia tiene %d partes)");
        de(NO_NEW_PARTS, "Keine neuen Abschnitte der Geschichte für eine weitere Sektion (die Geschichte hat %d Abschnitte)");
        ko(NO_NEW_PARTS, "다른 섹션을 위한 이야기의 새 파트가 없습니다 (이야기에 파트 %d개)");
        it(NO_NEW_PARTS, "Nessuna nuova parte della storia per un'altra sezione (la storia ha %d parti)");

        ja(THERE_IS_NO_SCRIPT, "コピーするスクリプトもタグもありません");
        zh(THERE_IS_NO_SCRIPT, "没有可复制的脚本或标签");
        fr(THERE_IS_NO_SCRIPT, "Il n'y a ni script ni tags à copier");
        es(THERE_IS_NO_SCRIPT, "No hay guion ni etiquetas que copiar");
        de(THERE_IS_NO_SCRIPT, "Es gibt kein Skript und keine Tags zum Kopieren");
        ko(THERE_IS_NO_SCRIPT, "복사할 스크립트나 태그가 없습니다");
        it(THERE_IS_NO_SCRIPT, "Non c'è un copione né tag da copiare");


        ja(SECTION, "セクション %d");
        zh(SECTION, "第 %d 节");
        fr(SECTION, "Section %d");
        es(SECTION, "Sección %d");
        de(SECTION, "Sektion %d");
        ko(SECTION, "섹션 %d");
        it(SECTION, "Sezione %d");

        ja(SCRIPT, "スクリプト");
        zh(SCRIPT, "脚本");
        fr(SCRIPT, "Script");
        es(SCRIPT, "Guion");
        de(SCRIPT, "Skript");
        ko(SCRIPT, "스크립트");
        it(SCRIPT, "Copione");

        ja(TAGS, "タグ");
        zh(TAGS, "标签");
        fr(TAGS, "Tags");
        es(TAGS, "Etiquetas");
        de(TAGS, "Tags");
        ko(TAGS, "태그");
        it(TAGS, "Tag");

        ja(OVERRIDE, "上書き");
        zh(OVERRIDE, "覆盖");
        fr(OVERRIDE, "Remplacer");
        es(OVERRIDE, "Sustituir");
        de(OVERRIDE, "Überschreiben");
        ko(OVERRIDE, "재정의");
        it(OVERRIDE, "Sostituisci");

        ja(SCRIPT_PROMPT_OF_THIS_SECTION, "このセクションのスクリプトのプロンプト");
        zh(SCRIPT_PROMPT_OF_THIS_SECTION, "本节的脚本提示词");
        fr(SCRIPT_PROMPT_OF_THIS_SECTION, "Prompt du script de cette section");
        es(SCRIPT_PROMPT_OF_THIS_SECTION, "Prompt del guion de esta sección");
        de(SCRIPT_PROMPT_OF_THIS_SECTION, "Skriptprompt dieser Sektion");
        ko(SCRIPT_PROMPT_OF_THIS_SECTION, "이 섹션의 스크립트 프롬프트");
        it(SCRIPT_PROMPT_OF_THIS_SECTION, "Prompt del copione di questa sezione");

        ja(TAGS_PROMPT_OF_THIS_SECTION, "このセクションのタグのプロンプト");
        zh(TAGS_PROMPT_OF_THIS_SECTION, "本节的标签提示词");
        fr(TAGS_PROMPT_OF_THIS_SECTION, "Prompt des tags de cette section");
        es(TAGS_PROMPT_OF_THIS_SECTION, "Prompt de las etiquetas de esta sección");
        de(TAGS_PROMPT_OF_THIS_SECTION, "Tags-Prompt dieser Sektion");
        ko(TAGS_PROMPT_OF_THIS_SECTION, "이 섹션의 태그 프롬프트");
        it(TAGS_PROMPT_OF_THIS_SECTION, "Prompt dei tag di questa sezione");

        ja(ADDITIONAL_RULES_OF_THIS_SECTION, "このセクションの追加ルール");
        zh(ADDITIONAL_RULES_OF_THIS_SECTION, "本节的附加规则");
        fr(ADDITIONAL_RULES_OF_THIS_SECTION, "Règles supplémentaires de cette section");
        es(ADDITIONAL_RULES_OF_THIS_SECTION, "Reglas adicionales de esta sección");
        de(ADDITIONAL_RULES_OF_THIS_SECTION, "Zusätzliche Regeln dieser Sektion");
        ko(ADDITIONAL_RULES_OF_THIS_SECTION, "이 섹션의 추가 규칙");
        it(ADDITIONAL_RULES_OF_THIS_SECTION, "Regole aggiuntive di questa sezione");

        ja(RULES_ADDENDUM, "ルールの追記");
        zh(RULES_ADDENDUM, "规则补充");
        fr(RULES_ADDENDUM, "Complément aux règles");
        es(RULES_ADDENDUM, "Complemento de las reglas");
        de(RULES_ADDENDUM, "Regelergänzung");
        ko(RULES_ADDENDUM, "규칙 추가분");
        it(RULES_ADDENDUM, "Aggiunta alle regole");

        ja(RULES_ADDED_TO_THE_RULES, "マンガのルールに加えるルール");
        zh(RULES_ADDED_TO_THE_RULES, "加到漫画规则之后的规则");
        fr(RULES_ADDED_TO_THE_RULES, "Règles ajoutées aux règles du manga");
        es(RULES_ADDED_TO_THE_RULES, "Reglas que se añaden a las reglas del manga");
        de(RULES_ADDED_TO_THE_RULES, "Regeln, die zu den Regeln des Mangas hinzugefügt werden");
        ko(RULES_ADDED_TO_THE_RULES, "만화의 규칙에 추가되는 규칙");
        it(RULES_ADDED_TO_THE_RULES, "Regole aggiunte alle regole del manga");

        ja(ADAPT_FROM_PART, "脚色の開始パート");
        zh(ADAPT_FROM_PART, "改编起始段");
        fr(ADAPT_FROM_PART, "Adapter depuis la partie");
        es(ADAPT_FROM_PART, "Adaptar desde la parte");
        de(ADAPT_FROM_PART, "Adaptieren ab Abschnitt");
        ko(ADAPT_FROM_PART, "각색 시작 파트");
        it(ADAPT_FROM_PART, "Adatta dalla parte");

        ja(TO_PART, "終了パート");
        zh(TO_PART, "至段");
        fr(TO_PART, "jusqu'à la partie");
        es(TO_PART, "hasta la parte");
        de(TO_PART, "bis Abschnitt");
        ko(TO_PART, "끝 파트");
        it(TO_PART, "alla parte");

        ja(CONTEXT_FROM_PART, "文脈の開始パート");
        zh(CONTEXT_FROM_PART, "上下文起始段");
        fr(CONTEXT_FROM_PART, "Contexte depuis la partie");
        es(CONTEXT_FROM_PART, "Contexto desde la parte");
        de(CONTEXT_FROM_PART, "Kontext ab Abschnitt");
        ko(CONTEXT_FROM_PART, "컨텍스트 시작 파트");
        it(CONTEXT_FROM_PART, "Contesto dalla parte");

        ja(EDIT_THE_TEXT, "テキストを編集");
        zh(EDIT_THE_TEXT, "编辑文本");
        fr(EDIT_THE_TEXT, "Modifier le texte");
        es(EDIT_THE_TEXT, "Editar el texto");
        de(EDIT_THE_TEXT, "Den Text bearbeiten");
        ko(EDIT_THE_TEXT, "텍스트 편집");
        it(EDIT_THE_TEXT, "Modifica il testo");

        ja(COPY, "コピー");
        zh(COPY, "复制");
        fr(COPY, "Copier");
        es(COPY, "Copiar");
        de(COPY, "Kopieren");
        ko(COPY, "복사");
        it(COPY, "Copia");

        ja(SHOW_THE_REQUEST_THE_MODEL, "モデルに送るリクエストを表示");
        zh(SHOW_THE_REQUEST_THE_MODEL, "显示发给模型的请求");
        fr(SHOW_THE_REQUEST_THE_MODEL, "Afficher la requête que reçoit le modèle");
        es(SHOW_THE_REQUEST_THE_MODEL, "Mostrar la solicitud que recibe el modelo");
        de(SHOW_THE_REQUEST_THE_MODEL, "Die Anfrage anzeigen, die das Modell erhält");
        ko(SHOW_THE_REQUEST_THE_MODEL, "모델이 받는 요청 보기");
        it(SHOW_THE_REQUEST_THE_MODEL, "Mostra la richiesta che riceve il modello");

        ja(DELETE_THIS_SECTION, "このセクションを削除しますか？");
        zh(DELETE_THIS_SECTION, "删除这一节？");
        fr(DELETE_THIS_SECTION, "Supprimer cette section ?");
        es(DELETE_THIS_SECTION, "¿Eliminar esta sección?");
        de(DELETE_THIS_SECTION, "Diese Sektion löschen?");
        ko(DELETE_THIS_SECTION, "이 섹션을 삭제하시겠습니까?");
        it(DELETE_THIS_SECTION, "Eliminare questa sezione?");

        ja(DELETE, "削除");
        zh(DELETE, "删除");
        fr(DELETE, "Supprimer");
        es(DELETE, "Eliminar");
        de(DELETE, "Löschen");
        ko(DELETE, "삭제");
        it(DELETE, "Elimina");

        ja(THOUGHT, "%s 秒間思考しました");
        zh(THOUGHT, "思考了 %s 秒");
        fr(THOUGHT, "A réfléchi %s s");
        es(THOUGHT, "Pensó durante %s s");
        de(THOUGHT, "%s s nachgedacht");
        ko(THOUGHT, "%s초 동안 생각함");
        it(THOUGHT, "Ha ragionato per %s s");

        ja(THINKING, "%s 秒間思考中");
        zh(THINKING, "已思考 %s 秒");
        fr(THINKING, "Réfléchit depuis %s s");
        es(THINKING, "Pensando durante %s s");
        de(THINKING, "Denkt seit %s s nach");
        ko(THINKING, "%s초 동안 생각하는 중");
        it(THINKING, "Sta ragionando da %s s");

        ja(WAITING_FOR_THE_MODEL, "モデルを待っています...");
        zh(WAITING_FOR_THE_MODEL, "正在等待模型...");
        fr(WAITING_FOR_THE_MODEL, "En attente du modèle...");
        es(WAITING_FOR_THE_MODEL, "Esperando al modelo...");
        de(WAITING_FOR_THE_MODEL, "Warte auf das Modell ...");
        ko(WAITING_FOR_THE_MODEL, "모델을 기다리는 중...");
        it(WAITING_FOR_THE_MODEL, "In attesa del modello...");

        ja(NO_TAGS_YET_GENERATE_THEM, "タグはまだありません。スクリプトから生成するか、自分で書いてください。");
        zh(NO_TAGS_YET_GENERATE_THEM, "还没有标签。可根据脚本生成，或自己编写。");
        fr(NO_TAGS_YET_GENERATE_THEM, "Pas encore de tags. Générez-les à partir du script, ou écrivez-les.");
        es(NO_TAGS_YET_GENERATE_THEM, "Todavía no hay etiquetas. Genéralas a partir del guion, o escríbelas.");
        de(NO_TAGS_YET_GENERATE_THEM, "Noch keine Tags. Generiere sie aus dem Skript oder schreibe sie.");
        ko(NO_TAGS_YET_GENERATE_THEM, "아직 태그가 없습니다. 스크립트에서 생성하거나 직접 쓰세요.");
        it(NO_TAGS_YET_GENERATE_THEM, "Ancora nessun tag. Generali dal copione, o scrivili.");

        ja(NO_SCRIPT_YET_GENERATE, "スクリプトはまだありません。生成するか、自分で書いてください。");
        zh(NO_SCRIPT_YET_GENERATE, "还没有脚本。可生成，或自己编写。");
        fr(NO_SCRIPT_YET_GENERATE, "Pas encore de script. Générez-le, ou écrivez-le.");
        es(NO_SCRIPT_YET_GENERATE, "Todavía no hay guion. Genéralo, o escríbelo.");
        de(NO_SCRIPT_YET_GENERATE, "Noch kein Skript. Generiere es oder schreibe es.");
        ko(NO_SCRIPT_YET_GENERATE, "아직 스크립트가 없습니다. 생성하거나 직접 쓰세요.");
        it(NO_SCRIPT_YET_GENERATE, "Ancora nessun copione. Generalo, o scrivilo.");

        ja(ABORT, "中止");
        zh(ABORT, "中止");
        fr(ABORT, "Interrompre");
        es(ABORT, "Abortar");
        de(ABORT, "Abbrechen");
        ko(ABORT, "중단");
        it(ABORT, "Interrompi");

        ja(GENERATE_TAGS, "タグを生成");
        zh(GENERATE_TAGS, "生成标签");
        fr(GENERATE_TAGS, "Générer les tags");
        es(GENERATE_TAGS, "Generar etiquetas");
        de(GENERATE_TAGS, "Tags generieren");
        ko(GENERATE_TAGS, "태그 생성");
        it(GENERATE_TAGS, "Genera i tag");

        ja(GENERATE_SCRIPT, "スクリプトを生成");
        zh(GENERATE_SCRIPT, "生成脚本");
        fr(GENERATE_SCRIPT, "Générer le script");
        es(GENERATE_SCRIPT, "Generar guion");
        de(GENERATE_SCRIPT, "Skript generieren");
        ko(GENERATE_SCRIPT, "스크립트 생성");
        it(GENERATE_SCRIPT, "Genera il copione");

        ja(TAGS_COPIED, "タグをコピーしました");
        zh(TAGS_COPIED, "标签已复制");
        fr(TAGS_COPIED, "Tags copiés");
        es(TAGS_COPIED, "Etiquetas copiadas");
        de(TAGS_COPIED, "Tags kopiert");
        ko(TAGS_COPIED, "태그를 복사했습니다");
        it(TAGS_COPIED, "Tag copiati");

        ja(SCRIPT_COPIED, "スクリプトをコピーしました");
        zh(SCRIPT_COPIED, "脚本已复制");
        fr(SCRIPT_COPIED, "Script copié");
        es(SCRIPT_COPIED, "Guion copiado");
        de(SCRIPT_COPIED, "Skript kopiert");
        ko(SCRIPT_COPIED, "스크립트를 복사했습니다");
        it(SCRIPT_COPIED, "Copione copiato");

        ja(EMPTY_OR_UNCHANGED_THE_SETTING, "空または未変更の場合: マンガの設定を使います");
        zh(EMPTY_OR_UNCHANGED_THE_SETTING, "留空或未修改：使用漫画的设置");
        fr(EMPTY_OR_UNCHANGED_THE_SETTING, "Vide ou inchangé : le réglage du manga est utilisé");
        es(EMPTY_OR_UNCHANGED_THE_SETTING, "Vacío o sin cambios: se usa el ajuste del manga");
        de(EMPTY_OR_UNCHANGED_THE_SETTING, "Leer oder unverändert: Die Einstellung des Mangas wird verwendet");
        ko(EMPTY_OR_UNCHANGED_THE_SETTING, "비어 있거나 변경하지 않으면: 만화의 설정을 사용합니다");
        it(EMPTY_OR_UNCHANGED_THE_SETTING, "Vuoto o invariato: viene usata l'impostazione del manga");

        ja(REQUEST, "リクエスト");
        zh(REQUEST, "请求");
        fr(REQUEST, "Requête");
        es(REQUEST, "Solicitud");
        de(REQUEST, "Anfrage");
        ko(REQUEST, "요청");
        it(REQUEST, "Richiesta");

        ja(ABOUT_TOKENS, "約 %d トークン");
        zh(ABOUT_TOKENS, "约 %d 个令牌");
        fr(ABOUT_TOKENS, "Environ %d jetons");
        es(ABOUT_TOKENS, "Unos %d tokens");
        de(ABOUT_TOKENS, "Etwa %d Tokens");
        ko(ABOUT_TOKENS, "약 %d 토큰");
        it(ABOUT_TOKENS, "Circa %d token");

        ja(OF_THE_MODEL_HAS_ROOM, "（モデルの余裕: %d、返答分を除いたコンテキスト）");
        zh(OF_THE_MODEL_HAS_ROOM, "（模型可容纳 %d，即去掉回复后的上下文）");
        fr(OF_THE_MODEL_HAS_ROOM, "sur les %d que le modèle peut accueillir (son contexte sans la réponse)");
        es(OF_THE_MODEL_HAS_ROOM, "de los %d que caben en el modelo (su contexto sin la respuesta)");
        de(OF_THE_MODEL_HAS_ROOM, "von %d, für die das Modell Platz hat (sein Kontext ohne die Antwort)");
        ko(OF_THE_MODEL_HAS_ROOM, "/ 모델이 수용할 수 있는 %d (응답을 뺀 컨텍스트)");
        it(OF_THE_MODEL_HAS_ROOM, "su %d di cui il modello ha spazio (il suo contesto senza la risposta)");

        ja(LORE_ENTRIES, "ロアエントリ: %d");
        zh(LORE_ENTRIES, "设定条目：%d");
        fr(LORE_ENTRIES, "Entrées de lore : %d");
        es(LORE_ENTRIES, "Entradas de lore: %d");
        de(LORE_ENTRIES, "Lore-Einträge: %d");
        ko(LORE_ENTRIES, "로어 항목: %d개");
        it(LORE_ENTRIES, "Voci del lore: %d");

        ja(MORE_DID_NOT_FIT, "（さらに %d 件は収まりませんでした）");
        zh(MORE_DID_NOT_FIT, "（另有 %d 条放不下）");
        fr(MORE_DID_NOT_FIT, "(%d de plus ne tenaient pas)");
        es(MORE_DID_NOT_FIT, "(%d más no cabían)");
        de(MORE_DID_NOT_FIT, "(%d weitere passten nicht)");
        ko(MORE_DID_NOT_FIT, "(%d개 더 맞지 않음)");
        it(MORE_DID_NOT_FIT, "(altre %d non ci stavano)");

        ja(THE_REQUEST_ABOUT_TOKENS, "リクエスト（約 %d トークン）がモデルの余裕（%d）を超えています");
        zh(THE_REQUEST_ABOUT_TOKENS, "请求（约 %d 个令牌）超出了模型可容纳的范围（%d）");
        fr(THE_REQUEST_ABOUT_TOKENS, "La requête (environ %d jetons) dépasse ce que le modèle peut accueillir (%d)");
        es(THE_REQUEST_ABOUT_TOKENS, "La solicitud (unos %d tokens) supera lo que cabe en el modelo (%d)");
        de(THE_REQUEST_ABOUT_TOKENS, "Die Anfrage (etwa %d Tokens) ist größer, als das Modell Platz hat (%d)");
        ko(THE_REQUEST_ABOUT_TOKENS, "요청(약 %d 토큰)이 모델이 수용할 수 있는 양(%d)을 초과합니다");
        it(THE_REQUEST_ABOUT_TOKENS, "La richiesta (circa %d token) supera ciò di cui il modello ha spazio (%d)");

        ja(LORE_ENTRIES_WERE_LEFT_OUT, "コンテキストに収めるため、ロアエントリ %d 件を除きました");
        zh(LORE_ENTRIES_WERE_LEFT_OUT, "为适应上下文，已省略 %d 条设定条目");
        fr(LORE_ENTRIES_WERE_LEFT_OUT, "%d entrées de lore ont été omises pour tenir dans le contexte");
        es(LORE_ENTRIES_WERE_LEFT_OUT, "Se omitieron %d entradas de lore para ajustarse al contexto");
        de(LORE_ENTRIES_WERE_LEFT_OUT, "%d Lore-Einträge wurden weggelassen, damit es in den Kontext passt");
        ko(LORE_ENTRIES_WERE_LEFT_OUT, "컨텍스트에 맞추기 위해 로어 항목 %d개가 제외되었습니다");
        it(LORE_ENTRIES_WERE_LEFT_OUT, "%d voci del lore sono state escluse per rientrare nel contesto");

        ja(RESET_TO_DEFAULT, "デフォルトに戻す");
        zh(RESET_TO_DEFAULT, "恢复默认");
        fr(RESET_TO_DEFAULT, "Rétablir la valeur par défaut");
        es(RESET_TO_DEFAULT, "Restablecer el valor predeterminado");
        de(RESET_TO_DEFAULT, "Auf Standard zurücksetzen");
        ko(RESET_TO_DEFAULT, "기본값으로 초기화");
        it(RESET_TO_DEFAULT, "Ripristina i valori predefiniti");

        ja(A_NEW_MANGA_STARTS, "新しいマンガはこの設定で始まります。作成済みのマンガは自分の設定のままです。");
        zh(A_NEW_MANGA_STARTS, "新漫画以这些设置开始。已创建的漫画保留自己的设置。");
        fr(A_NEW_MANGA_STARTS, "Un nouveau manga commence avec ces paramètres. Un manga déjà créé garde les siens.");
        es(A_NEW_MANGA_STARTS, "Un manga nuevo empieza con estos ajustes. Un manga que ya hayas creado conserva los suyos.");
        de(A_NEW_MANGA_STARTS, "Ein neuer Manga beginnt mit diesen Einstellungen. Ein bereits erstellter Manga behält seine eigenen.");
        ko(A_NEW_MANGA_STARTS, "새 만화는 이 설정으로 시작합니다. 이미 만든 만화는 자체 설정을 유지합니다.");
        it(A_NEW_MANGA_STARTS, "Un nuovo manga parte con queste impostazioni. Un manga che hai già creato mantiene le sue.");

        ja(TEXT_BEFORE_EVERY_REQUEST, "すべてのリクエストの前に置くテキスト");
        zh(TEXT_BEFORE_EVERY_REQUEST, "每个请求之前的文本");
        fr(TEXT_BEFORE_EVERY_REQUEST, "Texte avant chaque requête");
        es(TEXT_BEFORE_EVERY_REQUEST, "Texto antes de cada solicitud");
        de(TEXT_BEFORE_EVERY_REQUEST, "Text vor jeder Anfrage");
        ko(TEXT_BEFORE_EVERY_REQUEST, "모든 요청 앞의 텍스트");
        it(TEXT_BEFORE_EVERY_REQUEST, "Testo prima di ogni richiesta");

        ja(PUT_INTO_THE_SYSTEM_MESSAGE, "システムメッセージの、ロアの前に入ります。すべてのマンガに共通する指示用です。");
        zh(PUT_INTO_THE_SYSTEM_MESSAGE, "放入系统消息中、设定之前。用于适用于你所有漫画的指令。");
        fr(PUT_INTO_THE_SYSTEM_MESSAGE, "Mis dans le message système, avant le lore. Pour des instructions valables pour tous vos mangas.");
        es(PUT_INTO_THE_SYSTEM_MESSAGE, "Se pone en el mensaje del sistema, antes del lore. Para instrucciones que valen para todos tus mangas.");
        de(PUT_INTO_THE_SYSTEM_MESSAGE, "Wird in die Systemnachricht vor der Lore gesetzt. Für Anweisungen, die für alle deine Mangas gelten.");
        ko(PUT_INTO_THE_SYSTEM_MESSAGE, "로어 앞의 시스템 메시지에 들어갑니다. 모든 만화에 적용되는 지시문용입니다.");
        it(PUT_INTO_THE_SYSTEM_MESSAGE, "Messo nel messaggio di sistema, prima del lore. Per istruzioni valide per tutti i tuoi manga.");

        ja(CONTEXT_PARTS_BEFORE, "前の文脈のパート数");
        zh(CONTEXT_PARTS_BEFORE, "前文上下文段数");
        fr(CONTEXT_PARTS_BEFORE, "Parties de contexte avant");
        es(CONTEXT_PARTS_BEFORE, "Partes de contexto anteriores");
        de(CONTEXT_PARTS_BEFORE, "Kontextabschnitte davor");
        ko(CONTEXT_PARTS_BEFORE, "앞 컨텍스트 파트");
        it(CONTEXT_PARTS_BEFORE, "Parti di contesto prima");

        ja(CONTEXT_PARTS_AFTER, "後の文脈のパート数");
        zh(CONTEXT_PARTS_AFTER, "后文上下文段数");
        fr(CONTEXT_PARTS_AFTER, "Parties de contexte après");
        es(CONTEXT_PARTS_AFTER, "Partes de contexto posteriores");
        de(CONTEXT_PARTS_AFTER, "Kontextabschnitte danach");
        ko(CONTEXT_PARTS_AFTER, "뒤 컨텍스트 파트");
        it(CONTEXT_PARTS_AFTER, "Parti di contesto dopo");

        ja(DEFAULT_SCRIPT_PROMPT, "デフォルトのスクリプトのプロンプト");
        zh(DEFAULT_SCRIPT_PROMPT, "默认脚本提示词");
        fr(DEFAULT_SCRIPT_PROMPT, "Prompt du script par défaut");
        es(DEFAULT_SCRIPT_PROMPT, "Prompt del guion predeterminado");
        de(DEFAULT_SCRIPT_PROMPT, "Standard-Skriptprompt");
        ko(DEFAULT_SCRIPT_PROMPT, "기본 스크립트 프롬프트");
        it(DEFAULT_SCRIPT_PROMPT, "Prompt del copione predefinito");

        ja(EMPTY_OR_UNCHANGED_THE_BUILT_IN_PROMPT, "空または未変更の場合: 組み込みのプロンプトを使います");
        zh(EMPTY_OR_UNCHANGED_THE_BUILT_IN_PROMPT, "留空或未修改：使用内置提示词");
        fr(EMPTY_OR_UNCHANGED_THE_BUILT_IN_PROMPT, "Vide ou inchangé : le prompt intégré est utilisé");
        es(EMPTY_OR_UNCHANGED_THE_BUILT_IN_PROMPT, "Vacío o sin cambios: se usa el prompt integrado");
        de(EMPTY_OR_UNCHANGED_THE_BUILT_IN_PROMPT, "Leer oder unverändert: Der eingebaute Prompt wird verwendet");
        ko(EMPTY_OR_UNCHANGED_THE_BUILT_IN_PROMPT, "비어 있거나 변경하지 않으면: 내장 프롬프트를 사용합니다");
        it(EMPTY_OR_UNCHANGED_THE_BUILT_IN_PROMPT, "Vuoto o invariato: viene usato il prompt integrato");

        ja(DEFAULT_TAGS_PROMPT, "デフォルトのタグのプロンプト");
        zh(DEFAULT_TAGS_PROMPT, "默认标签提示词");
        fr(DEFAULT_TAGS_PROMPT, "Prompt des tags par défaut");
        es(DEFAULT_TAGS_PROMPT, "Prompt de las etiquetas predeterminado");
        de(DEFAULT_TAGS_PROMPT, "Standard-Tags-Prompt");
        ko(DEFAULT_TAGS_PROMPT, "기본 태그 프롬프트");
        it(DEFAULT_TAGS_PROMPT, "Prompt dei tag predefinito");

        ja(DEFAULT_ADDITIONAL_RULES, "デフォルトの追加ルール");
        zh(DEFAULT_ADDITIONAL_RULES, "默认附加规则");
        fr(DEFAULT_ADDITIONAL_RULES, "Règles supplémentaires par défaut");
        es(DEFAULT_ADDITIONAL_RULES, "Reglas adicionales predeterminadas");
        de(DEFAULT_ADDITIONAL_RULES, "Standardmäßige zusätzliche Regeln");
        ko(DEFAULT_ADDITIONAL_RULES, "기본 추가 규칙");
        it(DEFAULT_ADDITIONAL_RULES, "Regole aggiuntive predefinite");

        ja(THE_STORY_HAS_NO_TEXT, "このセクションのパートに物語のテキストがありません");
        zh(THE_STORY_HAS_NO_TEXT, "本节的段落中没有故事文本");
        fr(THE_STORY_HAS_NO_TEXT, "L'histoire n'a pas de texte dans les parties de cette section");
        es(THE_STORY_HAS_NO_TEXT, "La historia no tiene texto en las partes de esta sección");
        de(THE_STORY_HAS_NO_TEXT, "Die Geschichte hat in den Abschnitten dieser Sektion keinen Text");
        ko(THE_STORY_HAS_NO_TEXT, "이 섹션의 파트에 이야기 텍스트가 없습니다");
        it(THE_STORY_HAS_NO_TEXT, "La storia non ha testo nelle parti di questa sezione");

        ja(GENERATE_OR_WRITE_THE_SCRIPT, "先にこのセクションのスクリプトを生成するか書いてください");
        zh(GENERATE_OR_WRITE_THE_SCRIPT, "请先生成或编写本节的脚本");
        fr(GENERATE_OR_WRITE_THE_SCRIPT, "Générez ou écrivez d'abord le script de la section");
        es(GENERATE_OR_WRITE_THE_SCRIPT, "Genera o escribe primero el guion de la sección");
        de(GENERATE_OR_WRITE_THE_SCRIPT, "Generiere oder schreibe zuerst das Skript der Sektion");
        ko(GENERATE_OR_WRITE_THE_SCRIPT, "먼저 섹션의 스크립트를 생성하거나 쓰세요");
        it(GENERATE_OR_WRITE_THE_SCRIPT, "Genera o scrivi prima il copione della sezione");

        ja(MANGA_GENERATOR_SETTINGS, "マンガジェネレーター設定");
        zh(MANGA_GENERATOR_SETTINGS, "漫画生成器设置");
        fr(MANGA_GENERATOR_SETTINGS, "Paramètres du générateur de manga");
        es(MANGA_GENERATOR_SETTINGS, "Ajustes del generador de manga");
        de(MANGA_GENERATOR_SETTINGS, "Einstellungen des Manga-Generators");
        ko(MANGA_GENERATOR_SETTINGS, "만화 생성기 설정");
        it(MANGA_GENERATOR_SETTINGS, "Impostazioni del generatore di manga");

        ja(MANGA_GENERATOR_WRITE_A_SCRIPT, "マンガジェネレーター: スクリプトを作成");
        zh(MANGA_GENERATOR_WRITE_A_SCRIPT, "漫画生成器：撰写脚本");
        fr(MANGA_GENERATOR_WRITE_A_SCRIPT, "Générateur de manga : écrire un script");
        es(MANGA_GENERATOR_WRITE_A_SCRIPT, "Generador de manga: escribir un guion");
        de(MANGA_GENERATOR_WRITE_A_SCRIPT, "Manga-Generator: ein Skript schreiben");
        ko(MANGA_GENERATOR_WRITE_A_SCRIPT, "만화 생성기: 스크립트 쓰기");
        it(MANGA_GENERATOR_WRITE_A_SCRIPT, "Generatore di manga: scrivi un copione");

        ja(MANGA_GENERATOR_WRITE_THE_IMAGE_TAGS, "マンガジェネレーター: 画像タグを作成");
        zh(MANGA_GENERATOR_WRITE_THE_IMAGE_TAGS, "漫画生成器：撰写图像标签");
        fr(MANGA_GENERATOR_WRITE_THE_IMAGE_TAGS, "Générateur de manga : écrire les tags d'image");
        es(MANGA_GENERATOR_WRITE_THE_IMAGE_TAGS, "Generador de manga: escribir las etiquetas de imagen");
        de(MANGA_GENERATOR_WRITE_THE_IMAGE_TAGS, "Manga-Generator: die Bild-Tags schreiben");
        ko(MANGA_GENERATOR_WRITE_THE_IMAGE_TAGS, "만화 생성기: 이미지 태그 쓰기");
        it(MANGA_GENERATOR_WRITE_THE_IMAGE_TAGS, "Generatore di manga: scrivi i tag delle immagini");

        ja(TRANSLATION, "翻訳");
        zh(TRANSLATION, "翻译");
        fr(TRANSLATION, "Traduction");
        es(TRANSLATION, "Traducción");
        de(TRANSLATION, "Übersetzung");
        ko(TRANSLATION, "번역");
        it(TRANSLATION, "Traduzione");

        ja(TRANSLATE, "翻訳する");
        zh(TRANSLATE, "翻译");
        fr(TRANSLATE, "Traduire");
        es(TRANSLATE, "Traducir");
        de(TRANSLATE, "Übersetzen");
        ko(TRANSLATE, "번역하기");
        it(TRANSLATE, "Traduci");

        ja(NO_TRANSLATION_YET, "まだ翻訳がありません。スクリプトを翻訳するか、書いてください。");
        zh(NO_TRANSLATION_YET, "还没有译文。翻译脚本，或自己写。");
        fr(NO_TRANSLATION_YET, "Pas encore de traduction. Traduisez le script, ou écrivez-la.");
        es(NO_TRANSLATION_YET, "Aún no hay traducción. Traduce el guion, o escríbela.");
        de(NO_TRANSLATION_YET, "Noch keine Übersetzung. Übersetze das Skript oder schreibe sie selbst.");
        ko(NO_TRANSLATION_YET, "아직 번역이 없습니다. 스크립트를 번역하거나 직접 쓰세요.");
        it(NO_TRANSLATION_YET, "Nessuna traduzione ancora. Traduci il copione, o scrivila.");

        ja(TRANSLATION_COPIED, "翻訳をコピーしました");
        zh(TRANSLATION_COPIED, "译文已复制");
        fr(TRANSLATION_COPIED, "Traduction copiée");
        es(TRANSLATION_COPIED, "Traducción copiada");
        de(TRANSLATION_COPIED, "Übersetzung kopiert");
        ko(TRANSLATION_COPIED, "번역을 복사했습니다");
        it(TRANSLATION_COPIED, "Traduzione copiata");

        ja(SET_THE_TARGET_LANGUAGE_FIRST, "先に翻訳先の言語を設定してください（マンガの設定の「翻訳」）");
        zh(SET_THE_TARGET_LANGUAGE_FIRST, "请先设置目标语言（漫画设置中的“翻译”）");
        fr(SET_THE_TARGET_LANGUAGE_FIRST, "Choisissez d'abord la langue cible (Traduction, dans les réglages du manga)");
        es(SET_THE_TARGET_LANGUAGE_FIRST, "Elige primero el idioma de destino (Traducción, en los ajustes del manga)");
        de(SET_THE_TARGET_LANGUAGE_FIRST, "Lege zuerst die Zielsprache fest (Übersetzung, in den Einstellungen des Mangas)");
        ko(SET_THE_TARGET_LANGUAGE_FIRST, "먼저 대상 언어를 정하세요(만화 설정의 \"번역\")");
        it(SET_THE_TARGET_LANGUAGE_FIRST, "Imposta prima la lingua di destinazione (Traduzione, nelle impostazioni del manga)");

        ja(THE_LANGUAGE_THE_SCRIPTS_ARE_TRANSLATED_INTO, "スクリプトを翻訳する言語、翻訳するテキスト、その訳し方");
        zh(THE_LANGUAGE_THE_SCRIPTS_ARE_TRANSLATED_INTO, "脚本译成的语言、翻译哪些文字以及如何翻译");
        fr(THE_LANGUAGE_THE_SCRIPTS_ARE_TRANSLATED_INTO, "La langue dans laquelle les scripts sont traduits, quels textes, et comment");
        es(THE_LANGUAGE_THE_SCRIPTS_ARE_TRANSLATED_INTO, "El idioma al que se traducen los guiones, qué textos y cómo");
        de(THE_LANGUAGE_THE_SCRIPTS_ARE_TRANSLATED_INTO, "Die Sprache, in die die Skripte übersetzt werden, welche Texte und wie");
        ko(THE_LANGUAGE_THE_SCRIPTS_ARE_TRANSLATED_INTO, "스크립트를 번역할 언어, 번역할 텍스트와 그 방법");
        it(THE_LANGUAGE_THE_SCRIPTS_ARE_TRANSLATED_INTO, "La lingua in cui si traducono i copioni, quali testi e come");

        ja(TRANSLATION_OF_THE_MANGA, "マンガの翻訳");
        zh(TRANSLATION_OF_THE_MANGA, "漫画的翻译");
        fr(TRANSLATION_OF_THE_MANGA, "Traduction du manga");
        es(TRANSLATION_OF_THE_MANGA, "Traducción del manga");
        de(TRANSLATION_OF_THE_MANGA, "Übersetzung des Mangas");
        ko(TRANSLATION_OF_THE_MANGA, "만화 번역");
        it(TRANSLATION_OF_THE_MANGA, "Traduzione del manga");

        ja(TARGET_LANGUAGE, "翻訳先の言語");
        zh(TARGET_LANGUAGE, "目标语言");
        fr(TARGET_LANGUAGE, "Langue cible");
        es(TARGET_LANGUAGE, "Idioma de destino");
        de(TARGET_LANGUAGE, "Zielsprache");
        ko(TARGET_LANGUAGE, "대상 언어");
        it(TARGET_LANGUAGE, "Lingua di destinazione");

        ja(THE_LANGUAGE_THE_TRANSLATION_IS_WRITTEN_IN, "翻訳を書く言語。モデルに伝わる名前で（英語、ブラジルポルトガル語など）");
        zh(THE_LANGUAGE_THE_TRANSLATION_IS_WRITTEN_IN, "译文所用的语言，用模型能理解的名称（英语、巴西葡萄牙语……）");
        fr(THE_LANGUAGE_THE_TRANSLATION_IS_WRITTEN_IN, "La langue de la traduction, nommée pour le modèle (anglais, portugais du Brésil...)");
        es(THE_LANGUAGE_THE_TRANSLATION_IS_WRITTEN_IN, "El idioma de la traducción, nombrado para el modelo (inglés, portugués de Brasil...)");
        de(THE_LANGUAGE_THE_TRANSLATION_IS_WRITTEN_IN, "Die Sprache der Übersetzung, so benannt, dass das Modell sie versteht (Englisch, brasilianisches Portugiesisch...)");
        ko(THE_LANGUAGE_THE_TRANSLATION_IS_WRITTEN_IN, "번역을 쓸 언어. 모델이 알아듣는 이름으로(영어, 브라질 포르투갈어...)");
        it(THE_LANGUAGE_THE_TRANSLATION_IS_WRITTEN_IN, "La lingua della traduzione, indicata per il modello (inglese, portoghese brasiliano...)");

        ja(WHAT_TO_TRANSLATE, "翻訳する範囲");
        zh(WHAT_TO_TRANSLATE, "翻译范围");
        fr(WHAT_TO_TRANSLATE, "Ce qu'il faut traduire");
        es(WHAT_TO_TRANSLATE, "Qué traducir");
        de(WHAT_TO_TRANSLATE, "Was übersetzt wird");
        ko(WHAT_TO_TRANSLATE, "번역할 범위");
        it(WHAT_TO_TRANSLATE, "Che cosa tradurre");

        ja(DIALOGUE_ONLY, "台詞のみ");
        zh(DIALOGUE_ONLY, "仅台词");
        fr(DIALOGUE_ONLY, "Dialogues seulement");
        es(DIALOGUE_ONLY, "Solo diálogos");
        de(DIALOGUE_ONLY, "Nur Dialoge");
        ko(DIALOGUE_ONLY, "대사만");
        it(DIALOGUE_ONLY, "Solo dialoghi");

        ja(EVERYTHING_ON_THE_PAGE, "ページ上の文字すべて（台詞、心の声、キャプション、効果音）");
        zh(EVERYTHING_ON_THE_PAGE, "页面上的所有文字（台词、内心独白、旁白框、拟声词）");
        fr(EVERYTHING_ON_THE_PAGE, "Tout ce qui est sur la page (dialogues, pensées, récitatifs, onomatopées)");
        es(EVERYTHING_ON_THE_PAGE, "Todo lo que hay en la página (diálogos, pensamientos, cartuchos, onomatopeyas)");
        de(EVERYTHING_ON_THE_PAGE, "Alles auf der Seite (Dialoge, Gedanken, Erzählkästen, Soundeffekte)");
        ko(EVERYTHING_ON_THE_PAGE, "페이지의 모든 글자(대사, 속마음, 캡션, 효과음)");
        it(EVERYTHING_ON_THE_PAGE, "Tutto ciò che è sulla pagina (dialoghi, pensieri, didascalie, onomatopee)");

        ja(THE_WHOLE_SCRIPT, "スクリプト全体");
        zh(THE_WHOLE_SCRIPT, "整个脚本");
        fr(THE_WHOLE_SCRIPT, "Tout le script");
        es(THE_WHOLE_SCRIPT, "Todo el guion");
        de(THE_WHOLE_SCRIPT, "Das ganze Skript");
        ko(THE_WHOLE_SCRIPT, "스크립트 전체");
        it(THE_WHOLE_SCRIPT, "Tutto il copione");

        ja(TRANSLATION_REQUIREMENTS, "翻訳の要件");
        zh(TRANSLATION_REQUIREMENTS, "翻译要求");
        fr(TRANSLATION_REQUIREMENTS, "Exigences de traduction");
        es(TRANSLATION_REQUIREMENTS, "Requisitos de la traducción");
        de(TRANSLATION_REQUIREMENTS, "Vorgaben für die Übersetzung");
        ko(TRANSLATION_REQUIREMENTS, "번역 요구 사항");
        it(TRANSLATION_REQUIREMENTS, "Requisiti della traduzione");

        ja(PUT_IN_PLACE_OF_TRANSLATIONRULES, "翻訳プロンプトの {{translationRules}} の位置に入ります: 名前、敬称、用語などの訳し方");
        zh(PUT_IN_PLACE_OF_TRANSLATIONRULES, "放在翻译提示词的 {{translationRules}} 处：名字、敬称、术语等如何翻译");
        fr(PUT_IN_PLACE_OF_TRANSLATIONRULES, "Mis à la place de {{translationRules}} dans le prompt de traduction : comment traduire les noms, les titres honorifiques, les termes...");
        es(PUT_IN_PLACE_OF_TRANSLATIONRULES, "Se pone en lugar de {{translationRules}} en el prompt de traducción: cómo traducir nombres, honoríficos, términos...");
        de(PUT_IN_PLACE_OF_TRANSLATIONRULES, "Steht an der Stelle von {{translationRules}} im Übersetzungsprompt: wie Namen, Anreden, Begriffe übersetzt werden...");
        ko(PUT_IN_PLACE_OF_TRANSLATIONRULES, "번역 프롬프트의 {{translationRules}} 자리에 들어갑니다: 이름, 경칭, 용어 등을 번역하는 방법");
        it(PUT_IN_PLACE_OF_TRANSLATIONRULES, "Messo al posto di {{translationRules}} nel prompt di traduzione: come tradurre nomi, onorifici, termini...");

        ja(AUTO_TRANSLATE, "自動翻訳");
        zh(AUTO_TRANSLATE, "自动翻译");
        fr(AUTO_TRANSLATE, "Traduction automatique");
        es(AUTO_TRANSLATE, "Traducción automática");
        de(AUTO_TRANSLATE, "Automatisch übersetzen");
        ko(AUTO_TRANSLATE, "자동 번역");
        it(AUTO_TRANSLATE, "Traduzione automatica");

        ja(TRANSLATE_A_SCRIPT_AS_SOON, "セクションのスクリプトが生成されたらすぐに翻訳する");
        zh(TRANSLATE_A_SCRIPT_AS_SOON, "某节的脚本生成后立即翻译");
        fr(TRANSLATE_A_SCRIPT_AS_SOON, "Traduire le script d'une section dès qu'il est généré");
        es(TRANSLATE_A_SCRIPT_AS_SOON, "Traducir el guion de una sección en cuanto se genera");
        de(TRANSLATE_A_SCRIPT_AS_SOON, "Das Skript eines Abschnitts übersetzen, sobald es erzeugt ist");
        ko(TRANSLATE_A_SCRIPT_AS_SOON, "섹션의 스크립트가 생성되면 바로 번역합니다");
        it(TRANSLATE_A_SCRIPT_AS_SOON, "Traduci il copione di una sezione appena viene generato");

        ja(TRANSLATION_PROMPT, "翻訳プロンプト");
        zh(TRANSLATION_PROMPT, "翻译提示词");
        fr(TRANSLATION_PROMPT, "Prompt de traduction");
        es(TRANSLATION_PROMPT, "Prompt de traducción");
        de(TRANSLATION_PROMPT, "Übersetzungsprompt");
        ko(TRANSLATION_PROMPT, "번역 프롬프트");
        it(TRANSLATION_PROMPT, "Prompt di traduzione");

        ja(DEFAULT_TRANSLATION_PROMPT, "デフォルトの翻訳プロンプト");
        zh(DEFAULT_TRANSLATION_PROMPT, "默认翻译提示词");
        fr(DEFAULT_TRANSLATION_PROMPT, "Prompt de traduction par défaut");
        es(DEFAULT_TRANSLATION_PROMPT, "Prompt de traducción predeterminado");
        de(DEFAULT_TRANSLATION_PROMPT, "Standard-Übersetzungsprompt");
        ko(DEFAULT_TRANSLATION_PROMPT, "기본 번역 프롬프트");
        it(DEFAULT_TRANSLATION_PROMPT, "Prompt di traduzione predefinito");

        ja(TRANSLATIONS_ONLY, "翻訳のみ");
        zh(TRANSLATIONS_ONLY, "仅译文");
        fr(TRANSLATIONS_ONLY, "Traductions seulement");
        es(TRANSLATIONS_ONLY, "Solo traducciones");
        de(TRANSLATIONS_ONLY, "Nur Übersetzungen");
        ko(TRANSLATIONS_ONLY, "번역만");
        it(TRANSLATIONS_ONLY, "Solo traduzioni");

        ja(TRANSLATE_THE_SCRIPTS, "翻訳のないセクションのスクリプトを、なくなるか停止するまで翻訳します");
        zh(TRANSLATE_THE_SCRIPTS, "翻译还没有译文的各节脚本，直到没有为止或你停止它");
        fr(TRANSLATE_THE_SCRIPTS, "Traduire les scripts des sections qui n'ont pas de traduction, jusqu'à ce qu'il n'y en ait plus ou que vous l'arrêtiez");
        es(TRANSLATE_THE_SCRIPTS, "Traducir los guiones de las secciones sin traducción, hasta que no quede ninguna o lo detengas");
        de(TRANSLATE_THE_SCRIPTS, "Die Skripte der Abschnitte ohne Übersetzung übersetzen, bis keine mehr übrig ist oder du es stoppst");
        ko(TRANSLATE_THE_SCRIPTS, "번역이 없는 섹션의 스크립트를, 더 없거나 멈출 때까지 번역합니다");
        it(TRANSLATE_THE_SCRIPTS, "Traduci i copioni delle sezioni senza traduzione, finché non ce ne sono più o lo fermi");

        ja(CONTINUOUS_MODE_IS_FINISHED_EVERY_SCRIPT_TRANSLATED, "連続モードが完了しました：すべてのスクリプトに翻訳があります");
        zh(CONTINUOUS_MODE_IS_FINISHED_EVERY_SCRIPT_TRANSLATED, "连续模式已完成：每个脚本都有译文");
        fr(CONTINUOUS_MODE_IS_FINISHED_EVERY_SCRIPT_TRANSLATED, "Le mode continu est terminé : chaque script a sa traduction");
        es(CONTINUOUS_MODE_IS_FINISHED_EVERY_SCRIPT_TRANSLATED, "El modo continuo ha terminado: cada guion tiene su traducción");
        de(CONTINUOUS_MODE_IS_FINISHED_EVERY_SCRIPT_TRANSLATED, "Der Dauermodus ist beendet: Jedes Skript hat seine Übersetzung");
        ko(CONTINUOUS_MODE_IS_FINISHED_EVERY_SCRIPT_TRANSLATED, "연속 모드가 끝났습니다: 모든 스크립트에 번역이 있습니다");
        it(CONTINUOUS_MODE_IS_FINISHED_EVERY_SCRIPT_TRANSLATED, "La modalità continua è terminata: ogni copione ha la sua traduzione");

        ja(ALL_SCRIPTS_TRANSLATIONS_AND_TAGS_COPIED, "すべてのスクリプト、翻訳、タグをコピーしました");
        zh(ALL_SCRIPTS_TRANSLATIONS_AND_TAGS_COPIED, "已复制所有脚本、译文和标签");
        fr(ALL_SCRIPTS_TRANSLATIONS_AND_TAGS_COPIED, "Tous les scripts, traductions et tags copiés");
        es(ALL_SCRIPTS_TRANSLATIONS_AND_TAGS_COPIED, "Todos los guiones, traducciones y etiquetas copiados");
        de(ALL_SCRIPTS_TRANSLATIONS_AND_TAGS_COPIED, "Alle Skripte, Übersetzungen und Tags kopiert");
        ko(ALL_SCRIPTS_TRANSLATIONS_AND_TAGS_COPIED, "모든 스크립트, 번역, 태그를 복사했습니다");
        it(ALL_SCRIPTS_TRANSLATIONS_AND_TAGS_COPIED, "Tutti i copioni, le traduzioni e i tag copiati");

        ja(MANGA_GENERATOR_TRANSLATE_A_SCRIPT, "マンガジェネレーター: スクリプトを翻訳");
        zh(MANGA_GENERATOR_TRANSLATE_A_SCRIPT, "漫画生成器：翻译脚本");
        fr(MANGA_GENERATOR_TRANSLATE_A_SCRIPT, "Générateur de manga : traduire un script");
        es(MANGA_GENERATOR_TRANSLATE_A_SCRIPT, "Generador de manga: traducir un guion");
        de(MANGA_GENERATOR_TRANSLATE_A_SCRIPT, "Manga-Generator: ein Skript übersetzen");
        ko(MANGA_GENERATOR_TRANSLATE_A_SCRIPT, "만화 생성기: 스크립트 번역");
        it(MANGA_GENERATOR_TRANSLATE_A_SCRIPT, "Generatore di manga: traduci un copione");

        ja(DRAW_PAGES, "ページを描く");
        zh(DRAW_PAGES, "绘制页面");
        fr(DRAW_PAGES, "Dessiner les pages");
        es(DRAW_PAGES, "Dibujar páginas");
        de(DRAW_PAGES, "Seiten zeichnen");
        ko(DRAW_PAGES, "페이지 그리기");
        it(DRAW_PAGES, "Disegna le pagine");

        ja(DRAW_PAGES_HELP, "スクリプトを完成したページにします: 画像モデルが描いたコマに吹き出しを付けます");
        zh(DRAW_PAGES_HELP, "把脚本变成成品页面：由图像模型绘制分格并加上对话气泡");
        fr(DRAW_PAGES_HELP, "Transforme les scripts en pages finies : des cases dessinées par des modèles d’image, avec des bulles");
        es(DRAW_PAGES_HELP, "Convierte los guiones en páginas terminadas: viñetas dibujadas por modelos de imagen, con bocadillos");
        de(DRAW_PAGES_HELP, "Macht aus den Skripten fertige Seiten: Panels von Bildmodellen, mit Sprechblasen");
        ko(DRAW_PAGES_HELP, "스크립트를 완성된 페이지로 만듭니다: 이미지 모델이 그린 컷에 말풍선을 넣습니다");
        it(DRAW_PAGES_HELP, "Trasforma i copioni in pagine finite: vignette disegnate da modelli di immagini, con i fumetti");

        ja(MANGA_GENERATOR_DRAW_PAGES, "マンガジェネレーター: ページを描く");
        zh(MANGA_GENERATOR_DRAW_PAGES, "漫画生成器：绘制页面");
        fr(MANGA_GENERATOR_DRAW_PAGES, "Générateur de manga : dessiner des pages");
        es(MANGA_GENERATOR_DRAW_PAGES, "Generador de manga: dibujar páginas");
        de(MANGA_GENERATOR_DRAW_PAGES, "Manga-Generator: Seiten zeichnen");
        ko(MANGA_GENERATOR_DRAW_PAGES, "만화 생성기: 페이지 그리기");
        it(MANGA_GENERATOR_DRAW_PAGES, "Generatore di manga: disegna le pagine");

        ja(PAGES_OF, "%sのページ");
        zh(PAGES_OF, "%s 的页面");
        fr(PAGES_OF, "Pages de %s");
        es(PAGES_OF, "Páginas de %s");
        de(PAGES_OF, "Seiten von %s");
        ko(PAGES_OF, "%s의 페이지");
        it(PAGES_OF, "Pagine di %s");

        ja(ADD_PAGES, "ページを追加");
        zh(ADD_PAGES, "添加页面");
        fr(ADD_PAGES, "Ajouter des pages");
        es(ADD_PAGES, "Añadir páginas");
        de(ADD_PAGES, "Seiten hinzufügen");
        ko(ADD_PAGES, "페이지 추가");
        it(ADD_PAGES, "Aggiungi pagine");

        ja(MOVE_THE_PAGE_UP, "ページを上へ移動");
        zh(MOVE_THE_PAGE_UP, "上移页面");
        fr(MOVE_THE_PAGE_UP, "Déplacer la page vers le haut");
        es(MOVE_THE_PAGE_UP, "Subir la página");
        de(MOVE_THE_PAGE_UP, "Seite nach oben");
        ko(MOVE_THE_PAGE_UP, "페이지를 위로");
        it(MOVE_THE_PAGE_UP, "Sposta la pagina in su");

        ja(MOVE_THE_PAGE_DOWN, "ページを下へ移動");
        zh(MOVE_THE_PAGE_DOWN, "下移页面");
        fr(MOVE_THE_PAGE_DOWN, "Déplacer la page vers le bas");
        es(MOVE_THE_PAGE_DOWN, "Bajar la página");
        de(MOVE_THE_PAGE_DOWN, "Seite nach unten");
        ko(MOVE_THE_PAGE_DOWN, "페이지를 아래로");
        it(MOVE_THE_PAGE_DOWN, "Sposta la pagina in giù");

        ja(DELETE_THE_PAGE, "ページを削除");
        zh(DELETE_THE_PAGE, "删除页面");
        fr(DELETE_THE_PAGE, "Supprimer la page");
        es(DELETE_THE_PAGE, "Eliminar la página");
        de(DELETE_THE_PAGE, "Seite löschen");
        ko(DELETE_THE_PAGE, "페이지 삭제");
        it(DELETE_THE_PAGE, "Elimina la pagina");

        ja(DELETE_THE_PAGE_QUESTION, "このページと画像を削除しますか?");
        zh(DELETE_THE_PAGE_QUESTION, "删除此页面及其图片？");
        fr(DELETE_THE_PAGE_QUESTION, "Supprimer cette page et ses images ?");
        es(DELETE_THE_PAGE_QUESTION, "¿Eliminar esta página y sus imágenes?");
        de(DELETE_THE_PAGE_QUESTION, "Diese Seite und ihre Bilder löschen?");
        ko(DELETE_THE_PAGE_QUESTION, "이 페이지와 그림을 삭제할까요?");
        it(DELETE_THE_PAGE_QUESTION, "Eliminare questa pagina e le sue immagini?");

        ja(PLAN_THE_PAGE, "ページを計画");
        zh(PLAN_THE_PAGE, "规划页面");
        fr(PLAN_THE_PAGE, "Planifier la page");
        es(PLAN_THE_PAGE, "Planificar la página");
        de(PLAN_THE_PAGE, "Seite planen");
        ko(PLAN_THE_PAGE, "페이지 계획");
        it(PLAN_THE_PAGE, "Pianifica la pagina");

        ja(PLAN_THE_PAGE_HELP, "モデルがスクリプトをコマの指示にします。描く前に「コマ」で確認できます。");
        zh(PLAN_THE_PAGE_HELP, "模型把脚本变成各分格的绘制要求。绘制前可在“分格”中查看。");
        fr(PLAN_THE_PAGE_HELP, "Le modèle transforme le script en consignes pour les cases. Regardez-les sous Cases avant de dessiner.");
        es(PLAN_THE_PAGE_HELP, "El modelo convierte el guion en encargos para las viñetas. Míralos en Viñetas antes de dibujar.");
        de(PLAN_THE_PAGE_HELP, "Das Modell macht aus dem Skript die Aufträge für die Panels. Sieh sie dir unter Panels an, bevor du zeichnest.");
        ko(PLAN_THE_PAGE_HELP, "모델이 스크립트를 컷별 지시로 바꿉니다. 그리기 전에 컷 탭에서 확인하세요.");
        it(PLAN_THE_PAGE_HELP, "Il modello trasforma il copione nelle richieste per le vignette. Guardale in Vignette prima di disegnare.");

        ja(PLAN_THE_PAGE_AGAIN, "ページを計画し直しますか? コマと画像は削除されます。");
        zh(PLAN_THE_PAGE_AGAIN, "重新规划页面？现有分格及其图片将被删除。");
        fr(PLAN_THE_PAGE_AGAIN, "Planifier à nouveau la page ? Ses cases et leurs images sont supprimées.");
        es(PLAN_THE_PAGE_AGAIN, "¿Planificar la página de nuevo? Se eliminan sus viñetas y sus imágenes.");
        de(PLAN_THE_PAGE_AGAIN, "Die Seite neu planen? Ihre Panels und deren Bilder werden gelöscht.");
        ko(PLAN_THE_PAGE_AGAIN, "페이지를 다시 계획할까요? 컷과 그림이 삭제됩니다.");
        it(PLAN_THE_PAGE_AGAIN, "Pianificare di nuovo la pagina? Le sue vignette e le immagini vengono eliminate.");

        ja(DRAW_THE_PAGE, "このページを描く");
        zh(DRAW_THE_PAGE, "绘制此页");
        fr(DRAW_THE_PAGE, "Dessiner la page");
        es(DRAW_THE_PAGE, "Dibujar la página");
        de(DRAW_THE_PAGE, "Seite zeichnen");
        ko(DRAW_THE_PAGE, "이 페이지 그리기");
        it(DRAW_THE_PAGE, "Disegna la pagina");

        ja(DRAW_THE_PAGE_HELP, "残りの作業をします: 計画、作画、確認、修正、吹き出しの配置");
        zh(DRAW_THE_PAGE_HELP, "完成剩余工作：规划、绘制、检查并修正分格，放置气泡");
        fr(DRAW_THE_PAGE_HELP, "Fait ce qui reste : planifie, dessine, vérifie et corrige les cases, puis place les bulles");
        es(DRAW_THE_PAGE_HELP, "Hace lo que falta: planifica, dibuja, revisa y corrige las viñetas y coloca los bocadillos");
        de(DRAW_THE_PAGE_HELP, "Macht, was noch fehlt: planen, zeichnen, prüfen, korrigieren und die Sprechblasen setzen");
        ko(DRAW_THE_PAGE_HELP, "남은 작업을 합니다: 계획, 그리기, 확인, 수정, 말풍선 배치");
        it(DRAW_THE_PAGE_HELP, "Fa ciò che manca: pianifica, disegna, controlla e corregge le vignette e colloca i fumetti");

        ja(DRAW_ALL_PAGES, "全ページを描く");
        zh(DRAW_ALL_PAGES, "绘制所有页面");
        fr(DRAW_ALL_PAGES, "Dessiner toutes les pages");
        es(DRAW_ALL_PAGES, "Dibujar todas las páginas");
        de(DRAW_ALL_PAGES, "Alle Seiten zeichnen");
        ko(DRAW_ALL_PAGES, "모든 페이지 그리기");
        it(DRAW_ALL_PAGES, "Disegna tutte le pagine");

        ja(DOWNLOAD_THE_PAGE, "ページをダウンロード");
        zh(DOWNLOAD_THE_PAGE, "下载页面");
        fr(DOWNLOAD_THE_PAGE, "Télécharger la page");
        es(DOWNLOAD_THE_PAGE, "Descargar la página");
        de(DOWNLOAD_THE_PAGE, "Seite herunterladen");
        ko(DOWNLOAD_THE_PAGE, "페이지 다운로드");
        it(DOWNLOAD_THE_PAGE, "Scarica la pagina");

        ja(DOWNLOAD_ALL_PAGES, "全ページをダウンロード");
        zh(DOWNLOAD_ALL_PAGES, "下载所有页面");
        fr(DOWNLOAD_ALL_PAGES, "Télécharger toutes les pages");
        es(DOWNLOAD_ALL_PAGES, "Descargar todas las páginas");
        de(DOWNLOAD_ALL_PAGES, "Alle Seiten herunterladen");
        ko(DOWNLOAD_ALL_PAGES, "모든 페이지 다운로드");
        it(DOWNLOAD_ALL_PAGES, "Scarica tutte le pagine");

        ja(STOP, "停止");
        zh(STOP, "停止");
        fr(STOP, "Arrêter");
        es(STOP, "Detener");
        de(STOP, "Stopp");
        ko(STOP, "중지");
        it(STOP, "Ferma");

        ja(STARTING, "開始しています...");
        zh(STARTING, "正在开始...");
        fr(STARTING, "Démarrage...");
        es(STARTING, "Empezando...");
        de(STARTING, "Wird gestartet...");
        ko(STARTING, "시작하는 중...");
        it(STARTING, "Avvio...");

        ja(STOPPING, "停止しています...");
        zh(STOPPING, "正在停止...");
        fr(STOPPING, "Arrêt...");
        es(STOPPING, "Deteniendo...");
        de(STOPPING, "Wird gestoppt...");
        ko(STOPPING, "중지하는 중...");
        it(STOPPING, "Arresto...");

        ja(DRAWING_SETTINGS, "作画の設定");
        zh(DRAWING_SETTINGS, "绘制设置");
        fr(DRAWING_SETTINGS, "Réglages du dessin");
        es(DRAWING_SETTINGS, "Ajustes de dibujo");
        de(DRAWING_SETTINGS, "Zeicheneinstellungen");
        ko(DRAWING_SETTINGS, "그리기 설정");
        it(DRAWING_SETTINGS, "Impostazioni del disegno");

        ja(PAGE, "ページ");
        zh(PAGE, "页面");
        fr(PAGE, "Page");
        es(PAGE, "Página");
        de(PAGE, "Seite");
        ko(PAGE, "페이지");
        it(PAGE, "Pagina");

        ja(PANELS, "コマ");
        zh(PANELS, "分格");
        fr(PANELS, "Cases");
        es(PANELS, "Viñetas");
        de(PANELS, "Panels");
        ko(PANELS, "컷");
        it(PANELS, "Vignette");

        ja(CHARACTERS_AND_LOOK, "キャラクターと画風");
        zh(CHARACTERS_AND_LOOK, "角色与画风");
        fr(CHARACTERS_AND_LOOK, "Personnages et style");
        es(CHARACTERS_AND_LOOK, "Personajes y estilo");
        de(CHARACTERS_AND_LOOK, "Figuren und Stil");
        ko(CHARACTERS_AND_LOOK, "캐릭터와 화풍");
        it(CHARACTERS_AND_LOOK, "Personaggi e stile");

        ja(PANELS_GOOD_AND_BAD, "%2$dコマ中%1$dコマが良好、%3$dコマに問題");
        zh(PANELS_GOOD_AND_BAD, "%2$d 格中 %1$d 格合格，%3$d 格有问题");
        fr(PANELS_GOOD_AND_BAD, "Cases bonnes : %d sur %d, avec défauts : %d");
        es(PANELS_GOOD_AND_BAD, "Viñetas bien: %d de %d, con problemas: %d");
        de(PANELS_GOOD_AND_BAD, "Gute Panels: %d von %d, mit Fehlern: %d");
        ko(PANELS_GOOD_AND_BAD, "컷 %2$d개 중 %1$d개 양호, %3$d개에 문제");
        it(PANELS_GOOD_AND_BAD, "Vignette riuscite: %d su %d, con problemi: %d");

        ja(THE_IMAGE_GENERATOR_IS_NEEDED, "作画には、設定に画像バックエンドが1つ以上ある画像ジェネレーター拡張機能が必要です");
        zh(THE_IMAGE_GENERATOR_IS_NEEDED, "绘制需要图像生成器扩展，并在其设置中至少有一个图像后端");
        fr(THE_IMAGE_GENERATOR_IS_NEEDED, "Le dessin nécessite l’extension Générateur d’images avec au moins un service d’image dans ses réglages");
        es(THE_IMAGE_GENERATOR_IS_NEEDED, "Para dibujar hace falta la extensión Generador de imágenes con al menos un servicio de imágenes en sus ajustes");
        de(THE_IMAGE_GENERATOR_IS_NEEDED, "Zum Zeichnen wird die Erweiterung Bildgenerator mit mindestens einem Bilddienst in ihren Einstellungen gebraucht");
        ko(THE_IMAGE_GENERATOR_IS_NEEDED, "그리려면 설정에 이미지 백엔드가 하나 이상 있는 이미지 생성기 확장이 필요합니다");
        it(THE_IMAGE_GENERATOR_IS_NEEDED, "Per disegnare serve l’estensione Generatore di immagini con almeno un servizio di immagini nelle sue impostazioni");

        ja(CHOOSE_THE_IMAGE_BACKENDS, "作画の設定で、設定画とコマの画像バックエンドを選んでください");
        zh(CHOOSE_THE_IMAGE_BACKENDS, "请在绘制设置中选择用于设定图和分格的图像后端");
        fr(CHOOSE_THE_IMAGE_BACKENDS, "Choisissez dans les réglages du dessin les services d’image des planches et des cases");
        es(CHOOSE_THE_IMAGE_BACKENDS, "Elige en los ajustes de dibujo los servicios de imágenes de las hojas y de las viñetas");
        de(CHOOSE_THE_IMAGE_BACKENDS, "Wähle in den Zeicheneinstellungen die Bilddienste für die Bögen und die Panels");
        ko(CHOOSE_THE_IMAGE_BACKENDS, "그리기 설정에서 설정화와 컷에 쓸 이미지 백엔드를 고르세요");
        it(CHOOSE_THE_IMAGE_BACKENDS, "Scegli nelle impostazioni del disegno i servizi di immagini per le schede e le vignette");

        ja(THE_MODEL_CANT_SEE_PICTURES, "%sは画像を読めないため、コマと設定画は確認されません");
        zh(THE_MODEL_CANT_SEE_PICTURES, "%s 无法读取图片，因此不会检查分格和设定图");
        fr(THE_MODEL_CANT_SEE_PICTURES, "%s ne lit pas les images : les cases et les planches ne sont pas vérifiées");
        es(THE_MODEL_CANT_SEE_PICTURES, "%s no lee imágenes, así que las viñetas y las hojas no se revisan");
        de(THE_MODEL_CANT_SEE_PICTURES, "%s liest keine Bilder, die Panels und die Bögen werden also nicht geprüft");
        ko(THE_MODEL_CANT_SEE_PICTURES, "%s은(는) 이미지를 읽지 못해 컷과 설정화를 확인하지 않습니다");
        it(THE_MODEL_CANT_SEE_PICTURES, "%s non legge le immagini, quindi le vignette e le schede non vengono controllate");

        ja(NO_SHEETS_FOR, "次のキャラクターには設定画がなく、コマごとに見た目が変わります: %s。それでも描きますか?");
        zh(NO_SHEETS_FOR, "以下角色没有设定图，每格的样子会不同：%s。仍要绘制吗？");
        fr(NO_SHEETS_FOR, "Ces personnages n’ont pas de planche et changeraient d’aspect à chaque case : %s. Dessiner quand même ?");
        es(NO_SHEETS_FOR, "Estos personajes no tienen hoja y se verían distintos en cada viñeta: %s. ¿Dibujar de todos modos?");
        de(NO_SHEETS_FOR, "Diese Figuren haben keinen Bogen und sähen in jedem Panel anders aus: %s. Trotzdem zeichnen?");
        ko(NO_SHEETS_FOR, "다음 캐릭터는 설정화가 없어 컷마다 모습이 달라집니다: %s. 그래도 그릴까요?");
        it(NO_SHEETS_FOR, "Questi personaggi non hanno una scheda e cambierebbero aspetto in ogni vignetta: %s. Disegnare lo stesso?");

        ja(DRAWING_THE_SHEET, "%sの設定画を描いています (%d/%d)");
        zh(DRAWING_THE_SHEET, "正在绘制 %s 的设定图（%d/%d）");
        fr(DRAWING_THE_SHEET, "Dessin de la planche de %s (%d sur %d)");
        es(DRAWING_THE_SHEET, "Dibujando la hoja de %s (%d de %d)");
        de(DRAWING_THE_SHEET, "Der Bogen von %s wird gezeichnet (%d von %d)");
        ko(DRAWING_THE_SHEET, "%s의 설정화를 그리는 중 (%d/%d)");
        it(DRAWING_THE_SHEET, "Disegno della scheda di %s (%d di %d)");

        ja(PLANNING_THE_PAGE, "ページを計画しています (%d/%d)");
        zh(PLANNING_THE_PAGE, "正在规划页面（%d/%d）");
        fr(PLANNING_THE_PAGE, "Planification de la page %d sur %d");
        es(PLANNING_THE_PAGE, "Planificando la página %d de %d");
        de(PLANNING_THE_PAGE, "Seite %d von %d wird geplant");
        ko(PLANNING_THE_PAGE, "페이지 계획 중 (%d/%d)");
        it(PLANNING_THE_PAGE, "Pianificazione della pagina %d di %d");

        ja(DRAWING_A_PANEL, "コマ%dを描いています: %s (残り%d)");
        zh(DRAWING_A_PANEL, "正在绘制第 %d 格：%s（剩余 %d）");
        fr(DRAWING_A_PANEL, "Dessin de la case %d de %s (encore %d)");
        es(DRAWING_A_PANEL, "Dibujando la viñeta %d de %s (quedan %d)");
        de(DRAWING_A_PANEL, "Panel %d von %s wird gezeichnet (noch %d)");
        ko(DRAWING_A_PANEL, "컷 %d 그리는 중: %s (남은 컷 %d)");
        it(DRAWING_A_PANEL, "Disegno della vignetta %d di %s (ne restano %d)");

        ja(CHECKING_THE_SHEETS, "設定画を確認中（%d / %d）");
        zh(CHECKING_THE_SHEETS, "正在检查设定图（%d / %d）");
        fr(CHECKING_THE_SHEETS, "Vérification des planches (%d sur %d)");
        es(CHECKING_THE_SHEETS, "Comprobando las hojas (%d de %d)");
        de(CHECKING_THE_SHEETS, "Die Bögen werden geprüft (%d von %d)");
        ko(CHECKING_THE_SHEETS, "설정화 확인 중 (%d / %d)");
        it(CHECKING_THE_SHEETS, "Controllo delle schede (%d di %d)");

        ja(THE_CHECKING_MODEL_IS_BLIND, "確認モデルは画像を読めません。描画設定で別のモデルを選んでください。");
        zh(THE_CHECKING_MODEL_IS_BLIND, "检查模型不能读取图像。请在绘制设置中选择其他模型。");
        fr(THE_CHECKING_MODEL_IS_BLIND, "Le modèle de vérification ne lit pas les images. Choisis-en un autre dans les réglages du dessin.");
        es(THE_CHECKING_MODEL_IS_BLIND, "El modelo de comprobación no lee imágenes. Elige otro en los ajustes de dibujo.");
        de(THE_CHECKING_MODEL_IS_BLIND, "Das prüfende Modell liest keine Bilder. Wähle in den Zeicheneinstellungen ein anderes.");
        ko(THE_CHECKING_MODEL_IS_BLIND, "확인 모델이 이미지를 읽지 못합니다. 그리기 설정에서 다른 모델을 고르세요.");
        it(THE_CHECKING_MODEL_IS_BLIND, "Il modello di controllo non legge immagini. Scegline un altro nelle impostazioni del disegno.");

        ja(CORRECTING_NEEDS_REFERENCES, "コマの画像モデルは参照画像を受け取らないため、修正できません。");
        zh(CORRECTING_NEEDS_REFERENCES, "分格的图像模型不接受参考图，因此无法修正图片。");
        fr(CORRECTING_NEEDS_REFERENCES, "Le modèle d'image des cases n'accepte pas d'images de référence, il ne peut donc pas en corriger.");
        es(CORRECTING_NEEDS_REFERENCES, "El modelo de imagen de las viñetas no acepta imágenes de referencia, así que no puede corregir ninguna.");
        de(CORRECTING_NEEDS_REFERENCES, "Das Bildmodell der Panels nimmt keine Referenzbilder, es kann also keines korrigieren.");
        ko(CORRECTING_NEEDS_REFERENCES, "컷의 이미지 모델이 참조 이미지를 받지 않아 수정할 수 없습니다.");
        it(CORRECTING_NEEDS_REFERENCES, "Il modello di immagini delle vignette non accetta immagini di riferimento, quindi non può correggerne.");

        ja(WHAT_TO_CHANGE_IN_A_SHEET, "英語で指示を一つ。例: Make the shoes of both figures brown.");
        zh(WHAT_TO_CHANGE_IN_A_SHEET, "用英语写一条指令，例如：Make the shoes of both figures brown.");
        fr(WHAT_TO_CHANGE_IN_A_SHEET, "Une seule consigne en anglais, par exemple : Make the shoes of both figures brown.");
        es(WHAT_TO_CHANGE_IN_A_SHEET, "Una sola instrucción en inglés, por ejemplo: Make the shoes of both figures brown.");
        de(WHAT_TO_CHANGE_IN_A_SHEET, "Eine Anweisung auf Englisch, zum Beispiel: Make the shoes of both figures brown.");
        ko(WHAT_TO_CHANGE_IN_A_SHEET, "영어로 된 지시 하나, 예: Make the shoes of both figures brown.");
        it(WHAT_TO_CHANGE_IN_A_SHEET, "Una sola istruzione in inglese, per esempio: Make the shoes of both figures brown.");

        ja(CHECK_A_SHEET_HELP, "確認モデルが画像を説明と比べます。間違いは修正するか描き直します。今の画像は元に戻せます。");
        zh(CHECK_A_SHEET_HELP, "检查模型会将图片与描述比较。有错误时会修正或重画；现在的图片可以恢复。");
        fr(CHECK_A_SHEET_HELP, "Le modèle de vérification compare l'image à la description. Ce qui est faux est corrigé ou redessiné ; l'image actuelle peut être rétablie.");
        es(CHECK_A_SHEET_HELP, "El modelo de comprobación compara la imagen con la descripción. Lo que está mal se corrige o se dibuja de nuevo; la imagen actual se puede recuperar.");
        de(CHECK_A_SHEET_HELP, "Das prüfende Modell vergleicht das Bild mit der Beschreibung. Was falsch ist, wird korrigiert oder neu gezeichnet; das jetzige Bild lässt sich zurückholen.");
        ko(CHECK_A_SHEET_HELP, "확인 모델이 그림을 설명과 비교합니다. 틀린 것은 수정하거나 다시 그리며, 지금 그림은 되돌릴 수 있습니다.");
        it(CHECK_A_SHEET_HELP, "Il modello di controllo confronta l'immagine con la descrizione. Ciò che è sbagliato viene corretto o ridisegnato; l'immagine attuale si può ripristinare.");

        ja(SHEET_CHECK_PROMPT, "設定画の確認のプロンプト");
        zh(SHEET_CHECK_PROMPT, "检查设定图的提示词");
        fr(SHEET_CHECK_PROMPT, "Prompt de la vérification des planches");
        es(SHEET_CHECK_PROMPT, "Prompt de la comprobación de las hojas");
        de(SHEET_CHECK_PROMPT, "Prompt der Prüfung der Bögen");
        ko(SHEET_CHECK_PROMPT, "설정화 확인 프롬프트");
        it(SHEET_CHECK_PROMPT, "Prompt del controllo delle schede");

        ja(WHAT_THE_SHEET_IS_TO_SHOW, "設定画に描かれるべき内容。キャラクターの説明を含む");
        zh(WHAT_THE_SHEET_IS_TO_SHOW, "设定图应当显示的内容，包括角色描述");
        fr(WHAT_THE_SHEET_IS_TO_SHOW, "Ce que la planche doit montrer, avec la description du personnage");
        es(WHAT_THE_SHEET_IS_TO_SHOW, "Lo que debe mostrar la hoja, con la descripción del personaje");
        de(WHAT_THE_SHEET_IS_TO_SHOW, "Was der Bogen zeigen soll, mit der Beschreibung der Figur");
        ko(WHAT_THE_SHEET_IS_TO_SHOW, "설정화가 보여야 할 내용, 인물 설명 포함");
        it(WHAT_THE_SHEET_IS_TO_SHOW, "Che cosa deve mostrare la scheda, con la descrizione del personaggio");

        ja(CHECKING_THE_PANELS, "コマを確認しています (%d/%d)");
        zh(CHECKING_THE_PANELS, "正在检查分格（%d/%d）");
        fr(CHECKING_THE_PANELS, "Vérification des cases (%d sur %d)");
        es(CHECKING_THE_PANELS, "Revisando las viñetas (%d de %d)");
        de(CHECKING_THE_PANELS, "Die Panels werden geprüft (%d von %d)");
        ko(CHECKING_THE_PANELS, "컷 확인 중 (%d/%d)");
        it(CHECKING_THE_PANELS, "Controllo delle vignette (%d di %d)");

        ja(PLACING_THE_TEXTS, "吹き出しを配置しています (%d/%d)");
        zh(PLACING_THE_TEXTS, "正在放置气泡（%d/%d）");
        fr(PLACING_THE_TEXTS, "Placement des bulles (%d sur %d)");
        es(PLACING_THE_TEXTS, "Colocando los bocadillos (%d de %d)");
        de(PLACING_THE_TEXTS, "Die Sprechblasen werden gesetzt (%d von %d)");
        ko(PLACING_THE_TEXTS, "말풍선 배치 중 (%d/%d)");
        it(PLACING_THE_TEXTS, "Collocazione dei fumetti (%d di %d)");

        ja(WRITE_A_SCRIPT_FIRST, "先にスクリプトを書いてください");
        zh(WRITE_A_SCRIPT_FIRST, "请先编写脚本");
        fr(WRITE_A_SCRIPT_FIRST, "Écrivez d’abord un script");
        es(WRITE_A_SCRIPT_FIRST, "Escribe primero un guion");
        de(WRITE_A_SCRIPT_FIRST, "Schreibe zuerst ein Skript");
        ko(WRITE_A_SCRIPT_FIRST, "먼저 스크립트를 쓰세요");
        it(WRITE_A_SCRIPT_FIRST, "Scrivi prima un copione");

        ja(THE_ANSWER_HAS_ANOTHER_FORM, "モデルが求められた形式で回答しませんでした");
        zh(THE_ANSWER_HAS_ANOTHER_FORM, "模型没有按要求的格式回答");
        fr(THE_ANSWER_HAS_ANOTHER_FORM, "Le modèle n’a pas répondu sous la forme demandée");
        es(THE_ANSWER_HAS_ANOTHER_FORM, "El modelo no respondió en la forma pedida");
        de(THE_ANSWER_HAS_ANOTHER_FORM, "Das Modell hat nicht in der verlangten Form geantwortet");
        ko(THE_ANSWER_HAS_ANOTHER_FORM, "모델이 요청한 형식으로 답하지 않았습니다");
        it(THE_ANSWER_HAS_ANOTHER_FORM, "Il modello non ha risposto nella forma richiesta");

        ja(NO_PAGES_YET, "ページはまだありません。描くページをスクリプトから追加してください。");
        zh(NO_PAGES_YET, "还没有页面。请从脚本添加要绘制的页面。");
        fr(NO_PAGES_YET, "Pas encore de pages. Ajoutez des pages des scripts pour les dessiner.");
        es(NO_PAGES_YET, "Aún no hay páginas. Añade páginas de los guiones para dibujarlas.");
        de(NO_PAGES_YET, "Noch keine Seiten. Füge Seiten der Skripte hinzu, um sie zu zeichnen.");
        ko(NO_PAGES_YET, "아직 페이지가 없습니다. 그릴 페이지를 스크립트에서 추가하세요.");
        it(NO_PAGES_YET, "Ancora nessuna pagina. Aggiungi pagine dei copioni per disegnarle.");

        ja(THE_PAGE_IS_NOT_PLANNED, "ページはまだ計画されていません。計画してコマを見るか、すぐに描いてください。");
        zh(THE_PAGE_IS_NOT_PLANNED, "页面尚未规划。可先规划以查看分格，或直接绘制。");
        fr(THE_PAGE_IS_NOT_PLANNED, "La page n’est pas encore planifiée. Planifiez-la pour voir ses cases, ou dessinez-la directement.");
        es(THE_PAGE_IS_NOT_PLANNED, "La página aún no está planificada. Planifícala para ver sus viñetas o dibújala directamente.");
        de(THE_PAGE_IS_NOT_PLANNED, "Die Seite ist noch nicht geplant. Plane sie, um ihre Panels zu sehen, oder zeichne sie gleich.");
        ko(THE_PAGE_IS_NOT_PLANNED, "페이지가 아직 계획되지 않았습니다. 계획해서 컷을 보거나 바로 그리세요.");
        it(THE_PAGE_IS_NOT_PLANNED, "La pagina non è ancora pianificata. Pianificala per vedere le vignette, oppure disegnala subito.");

        ja(MOVE_THE_BUBBLES, "吹き出しをドラッグして移動し、先端をドラッグして向きを変えます");
        zh(MOVE_THE_BUBBLES, "拖动气泡可移动，拖动尖端可改变指向");
        fr(MOVE_THE_BUBBLES, "Faites glisser une bulle pour la déplacer, et sa pointe pour l’orienter");
        es(MOVE_THE_BUBBLES, "Arrastra un bocadillo para moverlo y su punta para que señale a otro sitio");
        de(MOVE_THE_BUBBLES, "Ziehe eine Sprechblase, um sie zu verschieben, und ihre Spitze, um sie anders auszurichten");
        ko(MOVE_THE_BUBBLES, "말풍선을 끌어 옮기고, 끝을 끌어 방향을 바꾸세요");
        it(MOVE_THE_BUBBLES, "Trascina un fumetto per spostarlo e la sua punta per orientarla altrove");

        ja(LAYOUT_OF_THE_PAGE, "コマ割り");
        zh(LAYOUT_OF_THE_PAGE, "版式");
        fr(LAYOUT_OF_THE_PAGE, "Mise en page");
        es(LAYOUT_OF_THE_PAGE, "Distribución");
        de(LAYOUT_OF_THE_PAGE, "Aufteilung");
        ko(LAYOUT_OF_THE_PAGE, "컷 배치");
        it(LAYOUT_OF_THE_PAGE, "Disposizione");

        ja(LAYOUT_OF_THE_PAGE_HELP, "上から順に、各段のコマ数。大きさが変わるコマは描き直してください。");
        zh(LAYOUT_OF_THE_PAGE_HELP, "从上到下每行的分格数。大小改变的分格应重新绘制。");
        fr(LAYOUT_OF_THE_PAGE_HELP, "Le nombre de cases par rangée, à partir du haut. Une case dont la taille change devrait être redessinée.");
        es(LAYOUT_OF_THE_PAGE_HELP, "Las viñetas de cada fila, desde arriba. Una viñeta que cambia de tamaño debería dibujarse de nuevo.");
        de(LAYOUT_OF_THE_PAGE_HELP, "Die Panels je Reihe, von oben. Ein Panel, dessen Größe sich ändert, sollte neu gezeichnet werden.");
        ko(LAYOUT_OF_THE_PAGE_HELP, "위에서부터 각 줄의 컷 수. 크기가 바뀐 컷은 다시 그리는 것이 좋습니다.");
        it(LAYOUT_OF_THE_PAGE_HELP, "Le vignette di ogni riga, dall’alto. Una vignetta che cambia dimensione andrebbe ridisegnata.");

        ja(PANEL_X, "コマ%d");
        zh(PANEL_X, "第 %d 格");
        fr(PANEL_X, "Case %d");
        es(PANEL_X, "Viñeta %d");
        de(PANEL_X, "Panel %d");
        ko(PANEL_X, "컷 %d");
        it(PANEL_X, "Vignetta %d");

        ja(ACCEPT, "採用");
        zh(ACCEPT, "接受");
        fr(ACCEPT, "Accepter");
        es(ACCEPT, "Aceptar");
        de(ACCEPT, "Annehmen");
        ko(ACCEPT, "채택");
        it(ACCEPT, "Accetta");

        ja(DRAW_AGAIN, "描き直す");
        zh(DRAW_AGAIN, "重新绘制");
        fr(DRAW_AGAIN, "Redessiner");
        es(DRAW_AGAIN, "Dibujar de nuevo");
        de(DRAW_AGAIN, "Neu zeichnen");
        ko(DRAW_AGAIN, "다시 그리기");
        it(DRAW_AGAIN, "Ridisegna");

        ja(DRAW_AGAIN_HELP, "指示から新しい絵を描きます: ポーズや構図が違うときに");
        zh(DRAW_AGAIN_HELP, "按要求重新画一张：适用于姿势或构图不对时");
        fr(DRAW_AGAIN_HELP, "Dessine une nouvelle image d’après la consigne : pour une mauvaise pose ou composition");
        es(DRAW_AGAIN_HELP, "Dibuja una imagen nueva según el encargo: para una pose o composición equivocada");
        de(DRAW_AGAIN_HELP, "Zeichnet nach dem Auftrag ein neues Bild: bei falscher Haltung oder Komposition");
        ko(DRAW_AGAIN_HELP, "지시대로 새로 그립니다: 자세나 구도가 틀렸을 때");
        it(DRAW_AGAIN_HELP, "Disegna una nuova immagine secondo la richiesta: per una posa o composizione sbagliata");

        ja(CORRECT, "修正する");
        zh(CORRECT, "修正");
        fr(CORRECT, "Corriger");
        es(CORRECT, "Corregir");
        de(CORRECT, "Korrigieren");
        ko(CORRECT, "수정하기");
        it(CORRECT, "Correggi");

        ja(CORRECT_HELP, "この絵の一部だけを変えます: 細部、色、小物などに");
        zh(CORRECT_HELP, "只修改图中的某处：适用于细节、颜色、配饰");
        fr(CORRECT_HELP, "Change quelque chose dans cette image et garde le reste : un détail, une couleur, un accessoire");
        es(CORRECT_HELP, "Cambia algo en esta imagen y conserva el resto: un detalle, un color, un accesorio");
        de(CORRECT_HELP, "Ändert etwas in diesem Bild und behält den Rest: ein Detail, eine Farbe, ein Accessoire");
        ko(CORRECT_HELP, "이 그림의 일부만 바꿉니다: 세부, 색, 소품 등");
        it(CORRECT_HELP, "Cambia qualcosa in questa immagine e mantiene il resto: un dettaglio, un colore, un accessorio");

        ja(CHECK_AGAIN, "再確認");
        zh(CHECK_AGAIN, "重新检查");
        fr(CHECK_AGAIN, "Vérifier à nouveau");
        es(CHECK_AGAIN, "Revisar de nuevo");
        de(CHECK_AGAIN, "Erneut prüfen");
        ko(CHECK_AGAIN, "다시 확인");
        it(CHECK_AGAIN, "Controlla di nuovo");

        ja(PREVIOUS_PICTURE, "前の絵");
        zh(PREVIOUS_PICTURE, "上一张图");
        fr(PREVIOUS_PICTURE, "Image précédente");
        es(PREVIOUS_PICTURE, "Imagen anterior");
        de(PREVIOUS_PICTURE, "Voriges Bild");
        ko(PREVIOUS_PICTURE, "이전 그림");
        it(PREVIOUS_PICTURE, "Immagine precedente");

        ja(WHAT_IS_SEEN, "描く内容");
        zh(WHAT_IS_SEEN, "画面内容");
        fr(WHAT_IS_SEEN, "Ce que l’on voit");
        es(WHAT_IS_SEEN, "Lo que se ve");
        de(WHAT_IS_SEEN, "Was zu sehen ist");
        ko(WHAT_IS_SEEN, "보이는 것");
        it(WHAT_IS_SEEN, "Cosa si vede");

        ja(WHAT_IS_SEEN_HELP, "画像モデルへの指示 (英語、キャラクター名は角括弧)。変更後はコマを描き直してください。");
        zh(WHAT_IS_SEEN_HELP, "给图像模型的要求，用英文书写，角色名放在方括号中。修改后请重新绘制该格。");
        fr(WHAT_IS_SEEN_HELP, "La consigne pour le modèle d’image, en anglais, avec les personnages entre crochets. Après une modification, redessinez la case.");
        es(WHAT_IS_SEEN_HELP, "El encargo para el modelo de imagen, en inglés, con los personajes entre corchetes. Tras un cambio, dibuja la viñeta de nuevo.");
        de(WHAT_IS_SEEN_HELP, "Der Auftrag für das Bildmodell, auf Englisch, die Figuren in eckigen Klammern. Nach einer Änderung das Panel neu zeichnen.");
        ko(WHAT_IS_SEEN_HELP, "이미지 모델에 주는 지시. 영어로 쓰고 캐릭터 이름은 대괄호에 넣습니다. 바꾼 뒤에는 컷을 다시 그리세요.");
        it(WHAT_IS_SEEN_HELP, "La richiesta per il modello di immagini, in inglese, con i personaggi tra parentesi quadre. Dopo una modifica, ridisegna la vignetta.");

        ja(CHARACTERS, "キャラクター");
        zh(CHARACTERS, "角色");
        fr(CHARACTERS, "Personnages");
        es(CHARACTERS, "Personajes");
        de(CHARACTERS, "Figuren");
        ko(CHARACTERS, "캐릭터");
        it(CHARACTERS, "Personaggi");

        ja(PLACE, "場所");
        zh(PLACE, "地点");
        fr(PLACE, "Lieu");
        es(PLACE, "Lugar");
        de(PLACE, "Ort");
        ko(PLACE, "장소");
        it(PLACE, "Luogo");

        ja(ADD_A_TEXT, "テキストを追加");
        zh(ADD_A_TEXT, "添加文字");
        fr(ADD_A_TEXT, "Ajouter un texte");
        es(ADD_A_TEXT, "Añadir un texto");
        de(ADD_A_TEXT, "Text hinzufügen");
        ko(ADD_A_TEXT, "텍스트 추가");
        it(ADD_A_TEXT, "Aggiungi un testo");

        ja(SPEECH_BUBBLE, "台詞");
        zh(SPEECH_BUBBLE, "对话");
        fr(SPEECH_BUBBLE, "Parole");
        es(SPEECH_BUBBLE, "Diálogo");
        de(SPEECH_BUBBLE, "Rede");
        ko(SPEECH_BUBBLE, "대사");
        it(SPEECH_BUBBLE, "Parlato");

        ja(THOUGHT_BUBBLE, "心の声");
        zh(THOUGHT_BUBBLE, "内心");
        fr(THOUGHT_BUBBLE, "Pensée");
        es(THOUGHT_BUBBLE, "Pensamiento");
        de(THOUGHT_BUBBLE, "Gedanke");
        ko(THOUGHT_BUBBLE, "생각");
        it(THOUGHT_BUBBLE, "Pensiero");

        ja(CAPTION_BOX, "ナレーション");
        zh(CAPTION_BOX, "旁白");
        fr(CAPTION_BOX, "Récitatif");
        es(CAPTION_BOX, "Cartela");
        de(CAPTION_BOX, "Erzähltext");
        ko(CAPTION_BOX, "내레이션");
        it(CAPTION_BOX, "Didascalia");

        ja(SOUND_EFFECT, "効果音");
        zh(SOUND_EFFECT, "音效");
        fr(SOUND_EFFECT, "Onomatopée");
        es(SOUND_EFFECT, "Efecto de sonido");
        de(SOUND_EFFECT, "Geräusch");
        ko(SOUND_EFFECT, "효과음");
        it(SOUND_EFFECT, "Effetto sonoro");

        ja(KIND_OF_THE_TEXT, "テキストの種類");
        zh(KIND_OF_THE_TEXT, "文字类型");
        fr(KIND_OF_THE_TEXT, "Type de texte");
        es(KIND_OF_THE_TEXT, "Tipo de texto");
        de(KIND_OF_THE_TEXT, "Art des Textes");
        ko(KIND_OF_THE_TEXT, "텍스트 종류");
        it(KIND_OF_THE_TEXT, "Tipo di testo");

        ja(SPEAKER, "話者");
        zh(SPEAKER, "说话者");
        fr(SPEAKER, "Locuteur");
        es(SPEAKER, "Hablante");
        de(SPEAKER, "Sprecher");
        ko(SPEAKER, "화자");
        it(SPEAKER, "Chi parla");

        ja(WORDS, "文言");
        zh(WORDS, "文字内容");
        fr(WORDS, "Paroles");
        es(WORDS, "Palabras");
        de(WORDS, "Worte");
        ko(WORDS, "내용");
        it(WORDS, "Parole");

        ja(POINTS_TO_THE_SPEAKER, "話者を指す");
        zh(POINTS_TO_THE_SPEAKER, "指向说话者");
        fr(POINTS_TO_THE_SPEAKER, "Pointe vers le locuteur");
        es(POINTS_TO_THE_SPEAKER, "Señala al hablante");
        de(POINTS_TO_THE_SPEAKER, "Zeigt auf den Sprecher");
        ko(POINTS_TO_THE_SPEAKER, "화자를 가리킴");
        it(POINTS_TO_THE_SPEAKER, "Punta verso chi parla");

        ja(REMOVE_THE_TEXT, "テキストを削除");
        zh(REMOVE_THE_TEXT, "删除文字");
        fr(REMOVE_THE_TEXT, "Supprimer le texte");
        es(REMOVE_THE_TEXT, "Quitar el texto");
        de(REMOVE_THE_TEXT, "Text entfernen");
        ko(REMOVE_THE_TEXT, "텍스트 삭제");
        it(REMOVE_THE_TEXT, "Rimuovi il testo");

        ja(STATE_TO_DRAW, "未作画");
        zh(STATE_TO_DRAW, "待绘制");
        fr(STATE_TO_DRAW, "À dessiner");
        es(STATE_TO_DRAW, "Por dibujar");
        de(STATE_TO_DRAW, "Zu zeichnen");
        ko(STATE_TO_DRAW, "그릴 예정");
        it(STATE_TO_DRAW, "Da disegnare");

        ja(STATE_TO_DRAW_AGAIN, "描き直し待ち");
        zh(STATE_TO_DRAW_AGAIN, "待重画");
        fr(STATE_TO_DRAW_AGAIN, "À redessiner");
        es(STATE_TO_DRAW_AGAIN, "Por dibujar de nuevo");
        de(STATE_TO_DRAW_AGAIN, "Neu zu zeichnen");
        ko(STATE_TO_DRAW_AGAIN, "다시 그릴 예정");
        it(STATE_TO_DRAW_AGAIN, "Da ridisegnare");

        ja(STATE_TO_CORRECT, "修正待ち");
        zh(STATE_TO_CORRECT, "待修正");
        fr(STATE_TO_CORRECT, "À corriger");
        es(STATE_TO_CORRECT, "Por corregir");
        de(STATE_TO_CORRECT, "Zu korrigieren");
        ko(STATE_TO_CORRECT, "수정 예정");
        it(STATE_TO_CORRECT, "Da correggere");

        ja(STATE_TO_CHECK, "確認待ち");
        zh(STATE_TO_CHECK, "待检查");
        fr(STATE_TO_CHECK, "À vérifier");
        es(STATE_TO_CHECK, "Por revisar");
        de(STATE_TO_CHECK, "Zu prüfen");
        ko(STATE_TO_CHECK, "확인 예정");
        it(STATE_TO_CHECK, "Da controllare");

        ja(STATE_GOOD, "良好");
        zh(STATE_GOOD, "合格");
        fr(STATE_GOOD, "Bonne");
        es(STATE_GOOD, "Bien");
        de(STATE_GOOD, "Gut");
        ko(STATE_GOOD, "양호");
        it(STATE_GOOD, "Va bene");

        ja(STATE_BAD, "問題あり");
        zh(STATE_BAD, "有问题");
        fr(STATE_BAD, "A des défauts");
        es(STATE_BAD, "Tiene problemas");
        de(STATE_BAD, "Hat Fehler");
        ko(STATE_BAD, "문제 있음");
        it(STATE_BAD, "Ha problemi");

        ja(STATE_UNCHECKED, "未確認");
        zh(STATE_UNCHECKED, "未检查");
        fr(STATE_UNCHECKED, "Non vérifiée");
        es(STATE_UNCHECKED, "Sin revisar");
        de(STATE_UNCHECKED, "Nicht geprüft");
        ko(STATE_UNCHECKED, "확인 안 함");
        it(STATE_UNCHECKED, "Non controllata");

        ja(WHAT_TO_CHANGE, "変更する点");
        zh(WHAT_TO_CHANGE, "要修改什么");
        fr(WHAT_TO_CHANGE, "Ce qu’il faut changer");
        es(WHAT_TO_CHANGE, "Qué cambiar");
        de(WHAT_TO_CHANGE, "Was geändert werden soll");
        ko(WHAT_TO_CHANGE, "바꿀 점");
        it(WHAT_TO_CHANGE, "Cosa cambiare");

        ja(WHAT_TO_CHANGE_HELP, "英語で1つの指示を。例: Give [Anna] her red scarf back. ポーズは描き直すほうが確実です。");
        zh(WHAT_TO_CHANGE_HELP, "用英文写一条指令，例如：Give [Anna] her red scarf back. 姿势问题最好重新绘制。");
        fr(WHAT_TO_CHANGE_HELP, "Une seule consigne en anglais, par exemple : Give [Anna] her red scarf back. Pour une pose, mieux vaut redessiner.");
        es(WHAT_TO_CHANGE_HELP, "Una sola instrucción en inglés, por ejemplo: Give [Anna] her red scarf back. Una pose es mejor dibujarla de nuevo.");
        de(WHAT_TO_CHANGE_HELP, "Eine Anweisung auf Englisch, zum Beispiel: Give [Anna] her red scarf back. Eine Haltung wird besser neu gezeichnet.");
        ko(WHAT_TO_CHANGE_HELP, "영어로 지시 하나만 쓰세요. 예: Give [Anna] her red scarf back. 자세는 다시 그리는 편이 낫습니다.");
        it(WHAT_TO_CHANGE_HELP, "Una sola istruzione in inglese, per esempio: Give [Anna] her red scarf back. Una posa è meglio ridisegnarla.");

        ja(CHARACTERS_HELP, "キャラクターの説明と設定画がすべてのコマに使われるため、本のどのページでも同じ見た目になります。");
        zh(CHARACTERS_HELP, "角色的描述和设定图用于每一格，因此角色在本书所有页面上样子一致。");
        fr(CHARACTERS_HELP, "La description et la planche d’un personnage servent à chaque case : il garde le même aspect sur toutes les pages du livre.");
        es(CHARACTERS_HELP, "La descripción y la hoja de un personaje se usan en cada viñeta, así se ve igual en todas las páginas del libro.");
        de(CHARACTERS_HELP, "Beschreibung und Bogen einer Figur gehen in jedes Panel ein, so sieht sie auf allen Seiten des Buches gleich aus.");
        ko(CHARACTERS_HELP, "캐릭터의 설명과 설정화가 모든 컷에 쓰여 책의 모든 페이지에서 같은 모습을 유지합니다.");
        it(CHARACTERS_HELP, "La descrizione e la scheda di un personaggio entrano in ogni vignetta, così ha lo stesso aspetto in tutte le pagine del libro.");

        ja(ADD_A_CHARACTER, "キャラクターを追加");
        zh(ADD_A_CHARACTER, "添加角色");
        fr(ADD_A_CHARACTER, "Ajouter un personnage");
        es(ADD_A_CHARACTER, "Añadir un personaje");
        de(ADD_A_CHARACTER, "Figur hinzufügen");
        ko(ADD_A_CHARACTER, "캐릭터 추가");
        it(ADD_A_CHARACTER, "Aggiungi un personaggio");

        ja(FIND_CHARACTERS, "キャラクターを探す");
        zh(FIND_CHARACTERS, "查找角色");
        fr(FIND_CHARACTERS, "Trouver les personnages");
        es(FIND_CHARACTERS, "Buscar personajes");
        de(FIND_CHARACTERS, "Figuren finden");
        ko(FIND_CHARACTERS, "캐릭터 찾기");
        it(FIND_CHARACTERS, "Trova i personaggi");

        ja(FIND_CHARACTERS_HELP, "モデルが、ここにないスクリプトのキャラクターを挙げ、設定資料をもとに外見を書きます");
        zh(FIND_CHARACTERS_HELP, "模型列出脚本中此处缺少的角色，并根据设定描述其外貌");
        fr(FIND_CHARACTERS_HELP, "Le modèle liste les personnages des scripts qui manquent ici et les décrit d’après le lore");
        es(FIND_CHARACTERS_HELP, "El modelo enumera los personajes de los guiones que faltan aquí y los describe según el lore");
        de(FIND_CHARACTERS_HELP, "Das Modell nennt die Figuren der Skripte, die hier fehlen, und beschreibt sie anhand der Lore");
        ko(FIND_CHARACTERS_HELP, "모델이 여기 없는 스크립트의 캐릭터를 찾아 설정을 바탕으로 외모를 적습니다");
        it(FIND_CHARACTERS_HELP, "Il modello elenca i personaggi dei copioni che mancano qui e li descrive in base al lore");

        ja(DRAW_MISSING_SHEETS, "足りない設定画を描く");
        zh(DRAW_MISSING_SHEETS, "绘制缺少的设定图");
        fr(DRAW_MISSING_SHEETS, "Dessiner les planches manquantes");
        es(DRAW_MISSING_SHEETS, "Dibujar las hojas que faltan");
        de(DRAW_MISSING_SHEETS, "Fehlende Bögen zeichnen");
        ko(DRAW_MISSING_SHEETS, "없는 설정화 그리기");
        it(DRAW_MISSING_SHEETS, "Disegna le schede mancanti");

        ja(DRAW_THE_SHEET, "設定画を描く");
        zh(DRAW_THE_SHEET, "绘制设定图");
        fr(DRAW_THE_SHEET, "Dessiner la planche");
        es(DRAW_THE_SHEET, "Dibujar la hoja");
        de(DRAW_THE_SHEET, "Bogen zeichnen");
        ko(DRAW_THE_SHEET, "설정화 그리기");
        it(DRAW_THE_SHEET, "Disegna la scheda");

        ja(UPLOAD_A_SHEET, "設定画をアップロード");
        zh(UPLOAD_A_SHEET, "上传设定图");
        fr(UPLOAD_A_SHEET, "Envoyer une planche");
        es(UPLOAD_A_SHEET, "Subir una hoja");
        de(UPLOAD_A_SHEET, "Bogen hochladen");
        ko(UPLOAD_A_SHEET, "설정화 업로드");
        it(UPLOAD_A_SHEET, "Carica una scheda");

        ja(CHARACTER_SHEET, "キャラクター設定画");
        zh(CHARACTER_SHEET, "角色设定图");
        fr(CHARACTER_SHEET, "Planche du personnage");
        es(CHARACTER_SHEET, "Hoja del personaje");
        de(CHARACTER_SHEET, "Figurenbogen");
        ko(CHARACTER_SHEET, "캐릭터 설정화");
        it(CHARACTER_SHEET, "Scheda del personaggio");

        ja(NAME_IN_THE_SCRIPT, "スクリプトでの名前");
        zh(NAME_IN_THE_SCRIPT, "脚本中的名字");
        fr(NAME_IN_THE_SCRIPT, "Nom dans le script");
        es(NAME_IN_THE_SCRIPT, "Nombre en el guion");
        de(NAME_IN_THE_SCRIPT, "Name im Skript");
        ko(NAME_IN_THE_SCRIPT, "스크립트에 쓰인 이름");
        it(NAME_IN_THE_SCRIPT, "Nome nel copione");

        ja(LOOK, "外見");
        zh(LOOK, "外貌");
        fr(LOOK, "Apparence");
        es(LOOK, "Aspecto");
        de(LOOK, "Aussehen");
        ko(LOOK, "외모");
        it(LOOK, "Aspetto");

        ja(LOOK_HELP, "いつもの外見を英語で: 年齢、体格、髪、目、小物。着ているものは衣装に書きます。変更後は設定画を描き直してください。");
        zh(LOOK_HELP, "角色固定的外貌，用英文书写：年龄、体型、头发、眼睛、配饰。穿着写在服装中。修改后请重新绘制设定图。");
        fr(LOOK_HELP, "L’aspect constant du personnage, en anglais : âge, carrure, cheveux, yeux, accessoires. Ce qu’il porte va dans les tenues. Après une modification, redessinez la planche.");
        es(LOOK_HELP, "Cómo se ve siempre el personaje, en inglés: edad, complexión, pelo, ojos, accesorios. Lo que lleva va en los atuendos. Tras un cambio, dibuja la hoja de nuevo.");
        de(LOOK_HELP, "Wie die Figur immer aussieht, auf Englisch: Alter, Statur, Haare, Augen, Accessoires. Was sie trägt, gehört zu den Outfits. Nach einer Änderung den Bogen neu zeichnen.");
        ko(LOOK_HELP, "캐릭터의 변하지 않는 모습을 영어로: 나이, 체격, 머리, 눈, 소품. 입는 옷은 의상에 적습니다. 바꾼 뒤에는 설정화를 다시 그리세요.");
        it(LOOK_HELP, "Come appare sempre il personaggio, in inglese: età, corporatura, capelli, occhi, accessori. Quello che indossa va negli abbigliamenti. Dopo una modifica, ridisegna la scheda.");

        ja(DELETE_THE_CHARACTER_QUESTION, "このキャラクターと設定画を削除しますか?");
        zh(DELETE_THE_CHARACTER_QUESTION, "删除此角色及其设定图？");
        fr(DELETE_THE_CHARACTER_QUESTION, "Supprimer ce personnage et sa planche ?");
        es(DELETE_THE_CHARACTER_QUESTION, "¿Eliminar este personaje y su hoja?");
        de(DELETE_THE_CHARACTER_QUESTION, "Diese Figur und ihren Bogen löschen?");
        ko(DELETE_THE_CHARACTER_QUESTION, "이 캐릭터와 설정화를 삭제할까요?");
        it(DELETE_THE_CHARACTER_QUESTION, "Eliminare questo personaggio e la sua scheda?");

        ja(DESCRIBE_THE_CHARACTER_FIRST, "先にキャラクターの外見を書いてください");
        zh(DESCRIBE_THE_CHARACTER_FIRST, "请先描述角色的外貌");
        fr(DESCRIBE_THE_CHARACTER_FIRST, "Décrivez d’abord l’apparence d’un personnage");
        es(DESCRIBE_THE_CHARACTER_FIRST, "Describe primero el aspecto de un personaje");
        de(DESCRIBE_THE_CHARACTER_FIRST, "Beschreibe zuerst das Aussehen einer Figur");
        ko(DESCRIBE_THE_CHARACTER_FIRST, "먼저 캐릭터의 외모를 적으세요");
        it(DESCRIBE_THE_CHARACTER_FIRST, "Descrivi prima l’aspetto di un personaggio");

        ja(PLACES, "場所");
        zh(PLACES, "地点");
        fr(PLACES, "Lieux");
        es(PLACES, "Lugares");
        de(PLACES, "Orte");
        ko(PLACES, "장소");
        it(PLACES, "Luoghi");

        ja(PLACES_HELP, "計画時に見つかった場所が追加されます。説明はその場所のすべてのコマに使われ、同じ場所の前のコマを手本に描かれます。");
        zh(PLACES_HELP, "规划时会加入发现的地点。其描述用于该地点的每一格，并以同一地点的上一格为参考绘制。");
        fr(PLACES_HELP, "La planification ajoute les lieux qu’elle trouve. Leur description sert à chaque case du lieu, dessinée d’après la case précédente au même endroit.");
        es(PLACES_HELP, "La planificación añade los lugares que encuentra. Su descripción se usa en cada viñeta de ese lugar, que se dibuja a partir de la anterior en el mismo sitio.");
        de(PLACES_HELP, "Die Planung ergänzt die Orte, die sie findet. Ihre Worte gehen in jedes Panel dort ein, und ein Panel wird nach dem vorigen am selben Ort gezeichnet.");
        ko(PLACES_HELP, "계획할 때 찾은 장소가 추가됩니다. 설명은 그 장소의 모든 컷에 쓰이고, 같은 장소의 앞 컷을 참고해 그립니다.");
        it(PLACES_HELP, "La pianificazione aggiunge i luoghi che trova. Le loro parole entrano in ogni vignetta di quel luogo, disegnata a partire dalla precedente nello stesso posto.");

        ja(ADD_A_PLACE, "場所を追加");
        zh(ADD_A_PLACE, "添加地点");
        fr(ADD_A_PLACE, "Ajouter un lieu");
        es(ADD_A_PLACE, "Añadir un lugar");
        de(ADD_A_PLACE, "Ort hinzufügen");
        ko(ADD_A_PLACE, "장소 추가");
        it(ADD_A_PLACE, "Aggiungi un luogo");

        ja(LOOK_AND_LIGHT, "様子と光 (英語)");
        zh(LOOK_AND_LIGHT, "外观与光线（英文）");
        fr(LOOK_AND_LIGHT, "Aspect et lumière, en anglais");
        es(LOOK_AND_LIGHT, "Aspecto y luz, en inglés");
        de(LOOK_AND_LIGHT, "Aussehen und Licht, auf Englisch");
        ko(LOOK_AND_LIGHT, "모습과 빛 (영어)");
        it(LOOK_AND_LIGHT, "Aspetto e luce, in inglese");

        ja(STYLE_OF_THE_BOOK, "この本の画風");
        zh(STYLE_OF_THE_BOOK, "本书的画风");
        fr(STYLE_OF_THE_BOOK, "Style de dessin de ce livre");
        es(STYLE_OF_THE_BOOK, "Estilo de dibujo de este libro");
        de(STYLE_OF_THE_BOOK, "Zeichenstil dieses Buches");
        ko(STYLE_OF_THE_BOOK, "이 책의 화풍");
        it(STYLE_OF_THE_BOOK, "Stile di disegno di questo libro");

        ja(STYLE_OF_THE_BOOK_HELP, "すべてのコマの指示の後に付きます (英語)。空欄: 作画プロファイルの画風。");
        zh(STYLE_OF_THE_BOOK_HELP, "附加在每一格的要求之后，用英文书写。留空：使用绘制配置中的画风。");
        fr(STYLE_OF_THE_BOOK_HELP, "Ajouté après la consigne de chaque case, en anglais. Vide : le style du profil de dessin.");
        es(STYLE_OF_THE_BOOK_HELP, "Se añade tras el encargo de cada viñeta, en inglés. Vacío: el estilo del perfil de dibujo.");
        de(STYLE_OF_THE_BOOK_HELP, "Wird an den Auftrag jedes Panels angehängt, auf Englisch. Leer: der Stil des Zeichenprofils.");
        ko(STYLE_OF_THE_BOOK_HELP, "모든 컷의 지시 뒤에 붙습니다 (영어). 비우면 그리기 프로필의 화풍을 씁니다.");
        it(STYLE_OF_THE_BOOK_HELP, "Aggiunto dopo la richiesta di ogni vignetta, in inglese. Vuoto: lo stile del profilo di disegno.");

        ja(RIGHT_TO_LEFT, "右から左へ読む");
        zh(RIGHT_TO_LEFT, "从右向左阅读");
        fr(RIGHT_TO_LEFT, "Lecture de droite à gauche");
        es(RIGHT_TO_LEFT, "Se lee de derecha a izquierda");
        de(RIGHT_TO_LEFT, "Von rechts nach links gelesen");
        ko(RIGHT_TO_LEFT, "오른쪽에서 왼쪽으로 읽기");
        it(RIGHT_TO_LEFT, "Si legge da destra a sinistra");

        ja(NO_PAGES_IN_THE_SCRIPTS, "このマンガのスクリプトにはページがありません。ページは見出し「# PAGE 1」、コマは見出し「## PANEL 1」です。");
        zh(NO_PAGES_IN_THE_SCRIPTS, "此漫画的脚本中没有页面。页面是标题“# PAGE 1”，其分格是标题“## PANEL 1”。");
        fr(NO_PAGES_IN_THE_SCRIPTS, "Les scripts de ce manga n’ont pas de pages. Une page est un titre « # PAGE 1 », ses cases des titres « ## PANEL 1 ».");
        es(NO_PAGES_IN_THE_SCRIPTS, "Los guiones de este manga no tienen páginas. Una página es un título «# PAGE 1» y sus viñetas, títulos «## PANEL 1».");
        de(NO_PAGES_IN_THE_SCRIPTS, "Die Skripte dieses Mangas haben keine Seiten. Eine Seite ist eine Überschrift „# PAGE 1“, ihre Panels sind Überschriften „## PANEL 1“.");
        ko(NO_PAGES_IN_THE_SCRIPTS, "이 만화의 스크립트에는 페이지가 없습니다. 페이지는 제목 \"# PAGE 1\", 컷은 제목 \"## PANEL 1\"입니다.");
        it(NO_PAGES_IN_THE_SCRIPTS, "I copioni di questo manga non hanno pagine. Una pagina è un titolo «# PAGE 1», le sue vignette sono titoli «## PANEL 1».");

        ja(PAGE_OF_SECTION, "%s (セクション%d、コマ: %d)");
        zh(PAGE_OF_SECTION, "%s（第 %d 节，分格：%d）");
        fr(PAGE_OF_SECTION, "%s (section %d, cases : %d)");
        es(PAGE_OF_SECTION, "%s (sección %d, viñetas: %d)");
        de(PAGE_OF_SECTION, "%s (Abschnitt %d, Panels: %d)");
        ko(PAGE_OF_SECTION, "%s (섹션 %d, 컷: %d)");
        it(PAGE_OF_SECTION, "%s (sezione %d, vignette: %d)");

        ja(TAKE_THE_TRANSLATIONS, "翻訳されたスクリプトを使う");
        zh(TAKE_THE_TRANSLATIONS, "使用译后的脚本");
        fr(TAKE_THE_TRANSLATIONS, "Prendre les scripts traduits");
        es(TAKE_THE_TRANSLATIONS, "Tomar los guiones traducidos");
        de(TAKE_THE_TRANSLATIONS, "Die übersetzten Skripte nehmen");
        ko(TAKE_THE_TRANSLATIONS, "번역된 스크립트 사용");
        it(TAKE_THE_TRANSLATIONS, "Prendi i copioni tradotti");

        ja(PLANNING_MODEL, "計画するモデル");
        zh(PLANNING_MODEL, "规划模型");
        fr(PLANNING_MODEL, "Modèle qui planifie");
        es(PLANNING_MODEL, "Modelo que planifica");
        de(PLANNING_MODEL, "Modell für die Planung");
        ko(PLANNING_MODEL, "계획 모델");
        it(PLANNING_MODEL, "Modello che pianifica");

        ja(PLANNING_MODEL_HELP, "コマの指示を書き、キャラクターを探し、画像を読める場合は吹き出しを配置します");
        zh(PLANNING_MODEL_HELP, "编写各分格的要求、查找角色；能读取图片时还会放置气泡");
        fr(PLANNING_MODEL_HELP, "Écrit les consignes des cases, trouve les personnages et, s’il lit les images, place les bulles");
        es(PLANNING_MODEL_HELP, "Escribe los encargos de las viñetas, busca los personajes y, si lee imágenes, coloca los bocadillos");
        de(PLANNING_MODEL_HELP, "Schreibt die Aufträge für die Panels, findet die Figuren und setzt die Sprechblasen, wenn es Bilder liest");
        ko(PLANNING_MODEL_HELP, "컷의 지시를 쓰고 캐릭터를 찾으며, 이미지를 읽을 수 있으면 말풍선을 배치합니다");
        it(PLANNING_MODEL_HELP, "Scrive le richieste per le vignette, trova i personaggi e, se legge le immagini, colloca i fumetti");

        ja(CHECKING_MODEL, "確認するモデル");
        zh(CHECKING_MODEL, "检查模型");
        fr(CHECKING_MODEL, "Modèle qui vérifie");
        es(CHECKING_MODEL, "Modelo que revisa");
        de(CHECKING_MODEL, "Modell für die Prüfung");
        ko(CHECKING_MODEL, "확인 모델");
        it(CHECKING_MODEL, "Modello che controlla");

        ja(CHECKING_MODEL_HELP, "すべての絵を設定画と指示に照らして確認します。画像を読めるモデルが必要です");
        zh(CHECKING_MODEL_HELP, "把每张图与设定图和要求对比；必须能读取图片");
        fr(CHECKING_MODEL_HELP, "Compare chaque image avec les planches et la consigne ; il doit lire les images");
        es(CHECKING_MODEL_HELP, "Compara cada imagen con las hojas y el encargo; tiene que leer imágenes");
        de(CHECKING_MODEL_HELP, "Vergleicht jedes Bild mit den Figurenbögen und dem Auftrag; es muss Bilder lesen");
        ko(CHECKING_MODEL_HELP, "모든 그림을 설정화와 지시에 비추어 확인합니다. 이미지를 읽을 수 있어야 합니다");
        it(CHECKING_MODEL_HELP, "Confronta ogni immagine con le schede e la richiesta; deve leggere le immagini");

        ja(THE_ONE_OF_THE_SCRIPTS, "スクリプトと同じ");
        zh(THE_ONE_OF_THE_SCRIPTS, "与脚本相同");
        fr(THE_ONE_OF_THE_SCRIPTS, "Celui des scripts");
        es(THE_ONE_OF_THE_SCRIPTS, "El de los guiones");
        de(THE_ONE_OF_THE_SCRIPTS, "Das der Skripte");
        ko(THE_ONE_OF_THE_SCRIPTS, "스크립트와 같은 것");
        it(THE_ONE_OF_THE_SCRIPTS, "Quello dei copioni");

        ja(THE_ONE_THAT_PLANS, "計画と同じ");
        zh(THE_ONE_THAT_PLANS, "与规划相同");
        fr(THE_ONE_THAT_PLANS, "Celui qui planifie");
        es(THE_ONE_THAT_PLANS, "El que planifica");
        de(THE_ONE_THAT_PLANS, "Das der Planung");
        ko(THE_ONE_THAT_PLANS, "계획과 같은 것");
        it(THE_ONE_THAT_PLANS, "Quello che pianifica");

        ja(CHECK_THE_PANELS, "コマと設定画を確認する");
        zh(CHECK_THE_PANELS, "检查分格和设定图");
        fr(CHECK_THE_PANELS, "Vérifier les cases et les planches");
        es(CHECK_THE_PANELS, "Revisar las viñetas y las hojas");
        de(CHECK_THE_PANELS, "Die Panels und die Bögen prüfen");
        ko(CHECK_THE_PANELS, "컷과 설정화 확인");
        it(CHECK_THE_PANELS, "Controlla le vignette e le schede");

        ja(CORRECTION_ROUNDS, "修正の回数");
        zh(CORRECTION_ROUNDS, "修正次数");
        fr(CORRECTION_ROUNDS, "Tours de correction");
        es(CORRECTION_ROUNDS, "Rondas de corrección");
        de(CORRECTION_ROUNDS, "Korrekturrunden");
        ko(CORRECTION_ROUNDS, "수정 횟수");
        it(CORRECTION_ROUNDS, "Giri di correzione");

        ja(CORRECTION_ROUNDS_HELP, "問題のあるコマを、あなたに任せる前に修正・描き直しする回数");
        zh(CORRECTION_ROUNDS_HELP, "有问题的分格在交给你之前修正或重画的次数");
        fr(CORRECTION_ROUNDS_HELP, "Combien de fois une case fautive est corrigée ou redessinée avant de vous être laissée");
        es(CORRECTION_ROUNDS_HELP, "Cuántas veces se corrige o se dibuja de nuevo una viñeta con problemas antes de dejártela");
        de(CORRECTION_ROUNDS_HELP, "Wie oft ein fehlerhaftes Panel korrigiert oder neu gezeichnet wird, bevor es dir überlassen wird");
        ko(CORRECTION_ROUNDS_HELP, "문제 있는 컷을 사용자에게 맡기기 전에 수정하거나 다시 그리는 횟수");
        it(CORRECTION_ROUNDS_HELP, "Quante volte una vignetta con problemi viene corretta o ridisegnata prima di lasciarla a te");

        ja(CHECK_BEFORE_THE_NEXT, "同じ場所の次のコマの前に仕上げる");
        zh(CHECK_BEFORE_THE_NEXT, "先完成一格，再画同一地点的下一格");
        fr(CHECK_BEFORE_THE_NEXT, "Finir une case avant la suivante du même lieu");
        es(CHECK_BEFORE_THE_NEXT, "Terminar una viñeta antes de la siguiente del mismo lugar");
        de(CHECK_BEFORE_THE_NEXT, "Ein Panel fertig machen, bevor das nächste am selben Ort beginnt");
        ko(CHECK_BEFORE_THE_NEXT, "같은 장소의 다음 컷 전에 컷을 완성");
        it(CHECK_BEFORE_THE_NEXT, "Finisci una vignetta prima della successiva nello stesso luogo");

        ja(CHECK_BEFORE_THE_NEXT_HELP, "誤りが次のコマに引き継がれませんが、モデルの切り替えが増えます");
        zh(CHECK_BEFORE_THE_NEXT_HELP, "错误不会传给后面的分格，但模型切换更频繁");
        fr(CHECK_BEFORE_THE_NEXT_HELP, "Les erreurs ne passent pas aux cases suivantes, mais les modèles alternent plus souvent");
        es(CHECK_BEFORE_THE_NEXT_HELP, "Los errores no pasan a las viñetas siguientes, pero los modelos se alternan más a menudo");
        de(CHECK_BEFORE_THE_NEXT_HELP, "Fehler gehen nicht auf die nächsten Panels über, aber die Modelle wechseln sich öfter ab");
        ko(CHECK_BEFORE_THE_NEXT_HELP, "실수가 다음 컷으로 이어지지 않지만 모델이 더 자주 바뀝니다");
        it(CHECK_BEFORE_THE_NEXT_HELP, "Gli errori non passano alle vignette successive, ma i modelli si alternano più spesso");

        ja(DRAWING, "作画");
        zh(DRAWING, "绘制");
        fr(DRAWING, "Dessin");
        es(DRAWING, "Dibujo");
        de(DRAWING, "Zeichnen");
        ko(DRAWING, "그리기");
        it(DRAWING, "Disegno");

        ja(SHEET_BACKEND, "設定画の画像バックエンド");
        zh(SHEET_BACKEND, "设定图的图像后端");
        fr(SHEET_BACKEND, "Service d’image des planches");
        es(SHEET_BACKEND, "Servicio de imágenes de las hojas");
        de(SHEET_BACKEND, "Bilddienst für die Bögen");
        ko(SHEET_BACKEND, "설정화용 이미지 백엔드");
        it(SHEET_BACKEND, "Servizio di immagini per le schede");

        ja(SHEET_BACKEND_HELP, "テキストだけから描きます");
        zh(SHEET_BACKEND_HELP, "仅根据文字绘制");
        fr(SHEET_BACKEND_HELP, "Dessine d’après le texte seul");
        es(SHEET_BACKEND_HELP, "Dibuja solo a partir de texto");
        de(SHEET_BACKEND_HELP, "Zeichnet allein nach Text");
        ko(SHEET_BACKEND_HELP, "텍스트만으로 그립니다");
        it(SHEET_BACKEND_HELP, "Disegna solo dal testo");

        ja(PANEL_BACKEND, "コマの画像バックエンド");
        zh(PANEL_BACKEND, "分格的图像后端");
        fr(PANEL_BACKEND, "Service d’image des cases");
        es(PANEL_BACKEND, "Servicio de imágenes de las viñetas");
        de(PANEL_BACKEND, "Bilddienst für die Panels");
        ko(PANEL_BACKEND, "컷용 이미지 백엔드");
        it(PANEL_BACKEND, "Servizio di immagini per le vignette");

        ja(IMAGE_MODEL, "画像モデル");
        zh(IMAGE_MODEL, "图像模型");
        fr(IMAGE_MODEL, "Modèle d’image");
        es(IMAGE_MODEL, "Modelo de imagen");
        de(IMAGE_MODEL, "Bildmodell");
        ko(IMAGE_MODEL, "이미지 모델");
        it(IMAGE_MODEL, "Modello di immagini");
        ja(IMAGE_MODEL_HELP, "次にこのコマを描くとき、または修正するときに使われます");
        zh(IMAGE_MODEL_HELP, "下次绘制或修正该分格时使用");
        fr(IMAGE_MODEL_HELP, "Utilisé la prochaine fois que la case est dessinée ou corrigée");
        es(IMAGE_MODEL_HELP, "Se usa la próxima vez que se dibuja o corrige la viñeta");
        de(IMAGE_MODEL_HELP, "Gilt, wenn das Panel das nächste Mal gezeichnet oder korrigiert wird");
        ko(IMAGE_MODEL_HELP, "다음에 컷을 그리거나 수정할 때 사용됩니다");
        it(IMAGE_MODEL_HELP, "Usato la prossima volta che la vignetta viene disegnata o corretta");
        ja(DEFAULT_MODEL, "既定: %s");
        zh(DEFAULT_MODEL, "默认：%s");
        fr(DEFAULT_MODEL, "Par défaut : %s");
        es(DEFAULT_MODEL, "Predeterminado: %s");
        de(DEFAULT_MODEL, "Standard: %s");
        ko(DEFAULT_MODEL, "기본값: %s");
        it(DEFAULT_MODEL, "Predefinito: %s");
        ja(PANEL_BACKEND_HELP, "参照画像 ({{image1}}など) を使うワークフロー。ないとコマごとにキャラクターが変わります");
        zh(PANEL_BACKEND_HELP, "使用参考图（{{image1}}…）的工作流，否则角色在每格都会变");
        fr(PANEL_BACKEND_HELP, "Un workflow avec images de référence ({{image1}}...), sinon les personnages changent d’une case à l’autre");
        es(PANEL_BACKEND_HELP, "Un flujo con imágenes de referencia ({{image1}}...), o los personajes cambian de una viñeta a otra");
        de(PANEL_BACKEND_HELP, "Ein Workflow mit Referenzbildern ({{image1}}...), sonst ändern sich die Figuren von Panel zu Panel");
        ko(PANEL_BACKEND_HELP, "참조 이미지({{image1}}...)를 쓰는 워크플로. 없으면 컷마다 캐릭터가 달라집니다");
        it(PANEL_BACKEND_HELP, "Un workflow con immagini di riferimento ({{image1}}...), altrimenti i personaggi cambiano da una vignetta all’altra");

        ja(REFERENCE_PICTURES, "参照画像: %d");
        zh(REFERENCE_PICTURES, "参考图：%d");
        fr(REFERENCE_PICTURES, "images de référence : %d");
        es(REFERENCE_PICTURES, "imágenes de referencia: %d");
        de(REFERENCE_PICTURES, "Referenzbilder: %d");
        ko(REFERENCE_PICTURES, "참조 이미지: %d");
        it(REFERENCE_PICTURES, "immagini di riferimento: %d");

        ja(WIDE_WIDTH, "横長コマの幅");
        zh(WIDE_WIDTH, "宽分格宽度");
        fr(WIDE_WIDTH, "Case large, largeur");
        es(WIDE_WIDTH, "Viñeta ancha, ancho");
        de(WIDE_WIDTH, "Breites Panel, Breite");
        ko(WIDE_WIDTH, "넓은 컷 너비");
        it(WIDE_WIDTH, "Vignetta larga, larghezza");

        ja(WIDE_HEIGHT, "横長コマの高さ");
        zh(WIDE_HEIGHT, "宽分格高度");
        fr(WIDE_HEIGHT, "Case large, hauteur");
        es(WIDE_HEIGHT, "Viñeta ancha, alto");
        de(WIDE_HEIGHT, "Breites Panel, Höhe");
        ko(WIDE_HEIGHT, "넓은 컷 높이");
        it(WIDE_HEIGHT, "Vignetta larga, altezza");

        ja(HALF_WIDTH, "半幅コマの幅");
        zh(HALF_WIDTH, "半宽分格宽度");
        fr(HALF_WIDTH, "Demi-case, largeur");
        es(HALF_WIDTH, "Media viñeta, ancho");
        de(HALF_WIDTH, "Halbes Panel, Breite");
        ko(HALF_WIDTH, "반쪽 컷 너비");
        it(HALF_WIDTH, "Mezza vignetta, larghezza");

        ja(HALF_HEIGHT, "半幅コマの高さ");
        zh(HALF_HEIGHT, "半宽分格高度");
        fr(HALF_HEIGHT, "Demi-case, hauteur");
        es(HALF_HEIGHT, "Media viñeta, alto");
        de(HALF_HEIGHT, "Halbes Panel, Höhe");
        ko(HALF_HEIGHT, "반쪽 컷 높이");
        it(HALF_HEIGHT, "Mezza vignetta, altezza");

        ja(SHEET_WIDTH, "設定画の幅");
        zh(SHEET_WIDTH, "设定图宽度");
        fr(SHEET_WIDTH, "Planche, largeur");
        es(SHEET_WIDTH, "Hoja, ancho");
        de(SHEET_WIDTH, "Bogen, Breite");
        ko(SHEET_WIDTH, "설정화 너비");
        it(SHEET_WIDTH, "Scheda, larghezza");

        ja(SHEET_HEIGHT, "設定画の高さ");
        zh(SHEET_HEIGHT, "设定图高度");
        fr(SHEET_HEIGHT, "Planche, hauteur");
        es(SHEET_HEIGHT, "Hoja, alto");
        de(SHEET_HEIGHT, "Bogen, Höhe");
        ko(SHEET_HEIGHT, "설정화 높이");
        it(SHEET_HEIGHT, "Scheda, altezza");

        ja(PANEL_STYLE, "画風");
        zh(PANEL_STYLE, "画风");
        fr(PANEL_STYLE, "Style de dessin");
        es(PANEL_STYLE, "Estilo de dibujo");
        de(PANEL_STYLE, "Zeichenstil");
        ko(PANEL_STYLE, "화풍");
        it(PANEL_STYLE, "Stile di disegno");

        ja(SHEET_PROMPT, "設定画のプロンプト");
        zh(SHEET_PROMPT, "设定图提示词");
        fr(SHEET_PROMPT, "Prompt des planches");
        es(SHEET_PROMPT, "Prompt de las hojas");
        de(SHEET_PROMPT, "Prompt der Bögen");
        ko(SHEET_PROMPT, "설정화 프롬프트");
        it(SHEET_PROMPT, "Prompt delle schede");

        ja(PLAN_PROMPT, "計画のプロンプト");
        zh(PLAN_PROMPT, "规划提示词");
        fr(PLAN_PROMPT, "Prompt de la planification");
        es(PLAN_PROMPT, "Prompt de la planificación");
        de(PLAN_PROMPT, "Prompt der Planung");
        ko(PLAN_PROMPT, "계획 프롬프트");
        it(PLAN_PROMPT, "Prompt della pianificazione");

        ja(CHECK_PROMPT, "確認のプロンプト");
        zh(CHECK_PROMPT, "检查提示词");
        fr(CHECK_PROMPT, "Prompt de la vérification");
        es(CHECK_PROMPT, "Prompt de la revisión");
        de(CHECK_PROMPT, "Prompt der Prüfung");
        ko(CHECK_PROMPT, "확인 프롬프트");
        it(CHECK_PROMPT, "Prompt del controllo");

        ja(CAST_PROMPT, "キャラクターを探すプロンプト");
        zh(CAST_PROMPT, "查找角色的提示词");
        fr(CAST_PROMPT, "Prompt de la recherche des personnages");
        es(CAST_PROMPT, "Prompt de la búsqueda de personajes");
        de(CAST_PROMPT, "Prompt für „Figuren finden“");
        ko(CAST_PROMPT, "캐릭터 찾기 프롬프트");
        it(CAST_PROMPT, "Prompt della ricerca dei personaggi");


        ja(DRAWING_PROFILE, "作画プロファイル");
        zh(DRAWING_PROFILE, "绘制配置");
        fr(DRAWING_PROFILE, "Profil de dessin");
        es(DRAWING_PROFILE, "Perfil de dibujo");
        de(DRAWING_PROFILE, "Zeichenprofil");
        ko(DRAWING_PROFILE, "그리기 프로필");
        it(DRAWING_PROFILE, "Profilo di disegno");

        ja(DRAWING_PROFILES, "作画プロファイル一覧");
        zh(DRAWING_PROFILES, "绘制配置列表");
        fr(DRAWING_PROFILES, "Profils de dessin");
        es(DRAWING_PROFILES, "Perfiles de dibujo");
        de(DRAWING_PROFILES, "Zeichenprofile");
        ko(DRAWING_PROFILES, "그리기 프로필 목록");
        it(DRAWING_PROFILES, "Profili di disegno");

        ja(DRAWING_PROFILE_HELP, "この本のページの画風、プロンプト、LoRA。変更したら設定画を描き直してください。コマは設定画の見た目に従います。");
        zh(DRAWING_PROFILE_HELP, "本书页面的画风、提示词和 LoRA。更改后请重新绘制设定图：分格会沿用设定图的画风。");
        fr(DRAWING_PROFILE_HELP, "Le style, les prompts et les LoRA des pages de ce livre. Après un changement, redessinez les planches : les cases reprennent leur aspect.");
        es(DRAWING_PROFILE_HELP, "El estilo, los prompts y las LoRA de las páginas de este libro. Tras un cambio, dibuja de nuevo las hojas: las viñetas toman su aspecto.");
        de(DRAWING_PROFILE_HELP, "Der Stil, die Prompts und die LoRAs der Seiten dieses Buchs. Nach einer Änderung die Bögen neu zeichnen: Die Panels übernehmen ihr Aussehen.");
        ko(DRAWING_PROFILE_HELP, "이 책 페이지의 화풍, 프롬프트, LoRA입니다. 바꾼 뒤에는 설정화를 다시 그리세요. 컷은 설정화의 모습을 따릅니다.");
        it(DRAWING_PROFILE_HELP, "Lo stile, i prompt e le LoRA delle pagine di questo libro. Dopo una modifica ridisegna le schede: le vignette ne riprendono l’aspetto.");

        ja(DRAWING_PROFILES_HELP, "ほかのプロファイルを選んでいない本は「デフォルト」を使います。本のプロファイルは「キャラクターと画風」タブで選びます。");
        zh(DRAWING_PROFILES_HELP, "未选择其他配置的书都使用“默认”。书的配置在“角色与画风”选项卡中选择。");
        fr(DRAWING_PROFILES_HELP, "Le profil par défaut sert à tous les livres qui n’en ont pas d’autre. Un livre choisit son profil dans l’onglet Personnages et style.");
        es(DRAWING_PROFILES_HELP, "El predeterminado se usa en todos los libros que no tienen otro perfil. Un libro elige su perfil en la pestaña Personajes y estilo.");
        de(DRAWING_PROFILES_HELP, "Der Standard gilt für jedes Buch ohne anderes Profil. Ein Buch wählt sein Profil auf dem Tab Figuren und Stil.");
        ko(DRAWING_PROFILES_HELP, "다른 프로필이 없는 모든 책은 기본값을 사용합니다. 책의 프로필은 캐릭터와 화풍 탭에서 고릅니다.");
        it(DRAWING_PROFILES_HELP, "Il predefinito vale per ogni libro che non ha un altro profilo. Un libro sceglie il suo profilo nella scheda Personaggi e stile.");

        ja(DEFAULT_PROFILE, "デフォルト");
        zh(DEFAULT_PROFILE, "默认");
        fr(DEFAULT_PROFILE, "Par défaut");
        es(DEFAULT_PROFILE, "Predeterminado");
        de(DEFAULT_PROFILE, "Standard");
        ko(DEFAULT_PROFILE, "기본값");
        it(DEFAULT_PROFILE, "Predefinito");

        ja(BLACK_AND_WHITE_MANGA, "白黒漫画");
        zh(BLACK_AND_WHITE_MANGA, "黑白漫画");
        fr(BLACK_AND_WHITE_MANGA, "Manga en noir et blanc");
        es(BLACK_AND_WHITE_MANGA, "Manga en blanco y negro");
        de(BLACK_AND_WHITE_MANGA, "Schwarz-Weiß-Manga");
        ko(BLACK_AND_WHITE_MANGA, "흑백 만화");
        it(BLACK_AND_WHITE_MANGA, "Manga in bianco e nero");

        ja(WESTERN_COMIC, "アメコミ風");
        zh(WESTERN_COMIC, "美式漫画");
        fr(WESTERN_COMIC, "Comics américain");
        es(WESTERN_COMIC, "Cómic estadounidense");
        de(WESTERN_COMIC, "Westlicher Comic");
        ko(WESTERN_COMIC, "미국 만화풍");
        it(WESTERN_COMIC, "Fumetto americano");

        ja(NEW_PROFILE, "新しいプロファイル");
        zh(NEW_PROFILE, "新配置");
        fr(NEW_PROFILE, "Nouveau profil");
        es(NEW_PROFILE, "Perfil nuevo");
        de(NEW_PROFILE, "Neues Profil");
        ko(NEW_PROFILE, "새 프로필");
        it(NEW_PROFILE, "Nuovo profilo");

        ja(NAME_OF_THE_PROFILE, "プロファイル名");
        zh(NAME_OF_THE_PROFILE, "配置名称");
        fr(NAME_OF_THE_PROFILE, "Nom du profil");
        es(NAME_OF_THE_PROFILE, "Nombre del perfil");
        de(NAME_OF_THE_PROFILE, "Name des Profils");
        ko(NAME_OF_THE_PROFILE, "프로필 이름");
        it(NAME_OF_THE_PROFILE, "Nome del profilo");

        ja(ADD_A_PROFILE, "プロファイルを追加");
        zh(ADD_A_PROFILE, "添加配置");
        fr(ADD_A_PROFILE, "Ajouter un profil");
        es(ADD_A_PROFILE, "Añadir un perfil");
        de(ADD_A_PROFILE, "Profil hinzufügen");
        ko(ADD_A_PROFILE, "프로필 추가");
        it(ADD_A_PROFILE, "Aggiungi un profilo");

        ja(DUPLICATE_THE_PROFILE, "プロファイルを複製");
        zh(DUPLICATE_THE_PROFILE, "复制配置");
        fr(DUPLICATE_THE_PROFILE, "Dupliquer le profil");
        es(DUPLICATE_THE_PROFILE, "Duplicar el perfil");
        de(DUPLICATE_THE_PROFILE, "Profil duplizieren");
        ko(DUPLICATE_THE_PROFILE, "프로필 복제");
        it(DUPLICATE_THE_PROFILE, "Duplica il profilo");

        ja(DELETE_THE_PROFILE, "プロファイルを削除");
        zh(DELETE_THE_PROFILE, "删除配置");
        fr(DELETE_THE_PROFILE, "Supprimer le profil");
        es(DELETE_THE_PROFILE, "Eliminar el perfil");
        de(DELETE_THE_PROFILE, "Profil löschen");
        ko(DELETE_THE_PROFILE, "프로필 삭제");
        it(DELETE_THE_PROFILE, "Elimina il profilo");

        ja(COPY_OF, "%s (コピー)");
        zh(COPY_OF, "%s（副本）");
        fr(COPY_OF, "%s (copie)");
        es(COPY_OF, "%s (copia)");
        de(COPY_OF, "%s (Kopie)");
        ko(COPY_OF, "%s (사본)");
        it(COPY_OF, "%s (copia)");

        ja(EMPTY_OR_UNCHANGED_THE_DEFAULT, "空または未変更の場合: 「デフォルト」のテキストを使います");
        zh(EMPTY_OR_UNCHANGED_THE_DEFAULT, "留空或未修改：使用“默认”的文本");
        fr(EMPTY_OR_UNCHANGED_THE_DEFAULT, "Vide ou inchangé : le texte du profil par défaut est utilisé");
        es(EMPTY_OR_UNCHANGED_THE_DEFAULT, "Vacío o sin cambios: se usa el texto del predeterminado");
        de(EMPTY_OR_UNCHANGED_THE_DEFAULT, "Leer oder unverändert: Der Text des Standards wird verwendet");
        ko(EMPTY_OR_UNCHANGED_THE_DEFAULT, "비어 있거나 변경하지 않으면: 기본값의 텍스트를 사용합니다");
        it(EMPTY_OR_UNCHANGED_THE_DEFAULT, "Vuoto o invariato: viene usato il testo del predefinito");

        ja(THE_TOKEN_BUDGET_OF_THE_MANGA, "漫画のトークン予算");
        zh(THE_TOKEN_BUDGET_OF_THE_MANGA, "漫画的令牌预算");
        fr(THE_TOKEN_BUDGET_OF_THE_MANGA, "Le budget de jetons du manga");
        es(THE_TOKEN_BUDGET_OF_THE_MANGA, "El presupuesto de tokens del manga");
        de(THE_TOKEN_BUDGET_OF_THE_MANGA, "Das Token-Budget des Mangas");
        ko(THE_TOKEN_BUDGET_OF_THE_MANGA, "만화의 토큰 예산");
        it(THE_TOKEN_BUDGET_OF_THE_MANGA, "Il budget di token del manga");

        ja(THE_ADDITIONAL_RULES_OF_THE_MANGA, "追加ルール");
        zh(THE_ADDITIONAL_RULES_OF_THE_MANGA, "附加规则");
        fr(THE_ADDITIONAL_RULES_OF_THE_MANGA, "Les règles supplémentaires");
        es(THE_ADDITIONAL_RULES_OF_THE_MANGA, "Las reglas adicionales");
        de(THE_ADDITIONAL_RULES_OF_THE_MANGA, "Die zusätzlichen Regeln");
        ko(THE_ADDITIONAL_RULES_OF_THE_MANGA, "추가 규칙");
        it(THE_ADDITIONAL_RULES_OF_THE_MANGA, "Le regole aggiuntive");

        ja(WHAT_IS_TRANSLATED_AS_INSTRUCTIONS, "「翻訳する対象」の指示");
        zh(WHAT_IS_TRANSLATED_AS_INSTRUCTIONS, "“翻译内容”的说明");
        fr(WHAT_IS_TRANSLATED_AS_INSTRUCTIONS, "Les instructions de « Que traduire »");
        es(WHAT_IS_TRANSLATED_AS_INSTRUCTIONS, "Las instrucciones de «Qué traducir»");
        de(WHAT_IS_TRANSLATED_AS_INSTRUCTIONS, "Die Anweisungen von „Was übersetzt wird“");
        ko(WHAT_IS_TRANSLATED_AS_INSTRUCTIONS, "'번역할 대상'의 지시");
        it(WHAT_IS_TRANSLATED_AS_INSTRUCTIONS, "Le istruzioni di «Cosa tradurre»");

        ja(THE_TRANSLATION_REQUIREMENTS, "翻訳の要件");
        zh(THE_TRANSLATION_REQUIREMENTS, "翻译要求");
        fr(THE_TRANSLATION_REQUIREMENTS, "Les exigences de traduction");
        es(THE_TRANSLATION_REQUIREMENTS, "Los requisitos de traducción");
        de(THE_TRANSLATION_REQUIREMENTS, "Die Anforderungen an die Übersetzung");
        ko(THE_TRANSLATION_REQUIREMENTS, "번역 요구 사항");
        it(THE_TRANSLATION_REQUIREMENTS, "I requisiti della traduzione");

        ja(THE_CHARACTERS_THAT_ARE_THERE, "既にあるキャラクターと服装");
        zh(THE_CHARACTERS_THAT_ARE_THERE, "已有的角色和服装");
        fr(THE_CHARACTERS_THAT_ARE_THERE, "Les personnages et tenues déjà présents");
        es(THE_CHARACTERS_THAT_ARE_THERE, "Los personajes y atuendos que ya están");
        de(THE_CHARACTERS_THAT_ARE_THERE, "Die vorhandenen Figuren und Outfits");
        ko(THE_CHARACTERS_THAT_ARE_THERE, "이미 있는 캐릭터와 의상");
        it(THE_CHARACTERS_THAT_ARE_THERE, "I personaggi e gli abiti già presenti");

        ja(THE_BACKGROUND_WITH_ITS_HEADING, "スクリプトに関する設定資料 (見出し付き)。なければ空");
        zh(THE_BACKGROUND_WITH_ITS_HEADING, "与脚本相关的背景设定及其标题，没有时为空");
        fr(THE_BACKGROUND_WITH_ITS_HEADING, "Le contexte des scripts avec son titre, vide s’il n’y en a pas");
        es(THE_BACKGROUND_WITH_ITS_HEADING, "El trasfondo de los guiones con su título, vacío si no hay");
        de(THE_BACKGROUND_WITH_ITS_HEADING, "Der Hintergrund der Skripte mit Überschrift, leer, wenn es keinen gibt");
        ko(THE_BACKGROUND_WITH_ITS_HEADING, "스크립트의 배경 설정과 제목, 없으면 비어 있음");
        it(THE_BACKGROUND_WITH_ITS_HEADING, "Lo sfondo dei copioni con il suo titolo, vuoto se non c’è");

        ja(THE_SCRIPTS_OF_THE_MANGA, "漫画のスクリプト");
        zh(THE_SCRIPTS_OF_THE_MANGA, "漫画的脚本");
        fr(THE_SCRIPTS_OF_THE_MANGA, "Les scripts du manga");
        es(THE_SCRIPTS_OF_THE_MANGA, "Los guiones del manga");
        de(THE_SCRIPTS_OF_THE_MANGA, "Die Skripte des Mangas");
        ko(THE_SCRIPTS_OF_THE_MANGA, "만화의 스크립트");
        it(THE_SCRIPTS_OF_THE_MANGA, "I copioni del manga");

        ja(THE_LOOK_AND_THE_CLOTHES, "キャラクターの説明と服装");
        zh(THE_LOOK_AND_THE_CLOTHES, "角色的描述和服装");
        fr(THE_LOOK_AND_THE_CLOTHES, "La description du personnage et les vêtements de la tenue");
        es(THE_LOOK_AND_THE_CLOTHES, "La descripción del personaje y la ropa del atuendo");
        de(THE_LOOK_AND_THE_CLOTHES, "Die Beschreibung der Figur und die Kleidung des Outfits");
        ko(THE_LOOK_AND_THE_CLOTHES, "캐릭터 설명과 의상의 옷");
        it(THE_LOOK_AND_THE_CLOTHES, "La descrizione del personaggio e i vestiti dell’abito");

        ja(HOW_MANY_PANELS, "ページのコマ数");
        zh(HOW_MANY_PANELS, "页面的分格数量");
        fr(HOW_MANY_PANELS, "Le nombre de cases de la page");
        es(HOW_MANY_PANELS, "El número de viñetas de la página");
        de(HOW_MANY_PANELS, "Die Anzahl der Panels der Seite");
        ko(HOW_MANY_PANELS, "페이지의 컷 수");
        it(HOW_MANY_PANELS, "Il numero di vignette della pagina");

        ja(THE_SHAPE_OF_EACH_PANEL, "各コマの形 (横長またはほぼ正方形)");
        zh(THE_SHAPE_OF_EACH_PANEL, "每个分格的形状：宽幅或接近正方形");
        fr(THE_SHAPE_OF_EACH_PANEL, "La forme de chaque case, large ou presque carrée");
        es(THE_SHAPE_OF_EACH_PANEL, "La forma de cada viñeta, ancha o casi cuadrada");
        de(THE_SHAPE_OF_EACH_PANEL, "Die Form jedes Panels, breit oder fast quadratisch");
        ko(THE_SHAPE_OF_EACH_PANEL, "각 컷의 모양, 넓거나 거의 정사각형");
        it(THE_SHAPE_OF_EACH_PANEL, "La forma di ogni vignetta, larga o quasi quadrata");

        ja(THE_CHARACTERS_WITH_LOOKS, "キャラクターとその説明、服装");
        zh(THE_CHARACTERS_WITH_LOOKS, "角色及其描述和服装");
        fr(THE_CHARACTERS_WITH_LOOKS, "Les personnages avec leurs descriptions et tenues");
        es(THE_CHARACTERS_WITH_LOOKS, "Los personajes con sus descripciones y atuendos");
        de(THE_CHARACTERS_WITH_LOOKS, "Die Figuren mit Beschreibungen und Outfits");
        ko(THE_CHARACTERS_WITH_LOOKS, "캐릭터와 설명, 의상");
        it(THE_CHARACTERS_WITH_LOOKS, "I personaggi con descrizioni e abiti");

        ja(THE_KNOWN_PLACES, "既にある場所");
        zh(THE_KNOWN_PLACES, "已有的地点");
        fr(THE_KNOWN_PLACES, "Les lieux déjà présents");
        es(THE_KNOWN_PLACES, "Los lugares que ya están");
        de(THE_KNOWN_PLACES, "Die vorhandenen Orte");
        ko(THE_KNOWN_PLACES, "이미 있는 장소");
        it(THE_KNOWN_PLACES, "I luoghi già presenti");

        ja(THE_SCRIPT_OF_THE_PAGE, "ページのスクリプト");
        zh(THE_SCRIPT_OF_THE_PAGE, "页面的脚本");
        fr(THE_SCRIPT_OF_THE_PAGE, "Le script de la page");
        es(THE_SCRIPT_OF_THE_PAGE, "El guion de la página");
        de(THE_SCRIPT_OF_THE_PAGE, "Das Skript der Seite");
        ko(THE_SCRIPT_OF_THE_PAGE, "페이지의 스크립트");
        it(THE_SCRIPT_OF_THE_PAGE, "Il copione della pagina");

        ja(WHAT_THE_PICTURES_SHOW, "モデルに渡す各画像の内容");
        zh(WHAT_THE_PICTURES_SHOW, "模型收到的每张图片的内容");
        fr(WHAT_THE_PICTURES_SHOW, "Ce que montre chaque image donnée au modèle");
        es(WHAT_THE_PICTURES_SHOW, "Lo que muestra cada imagen que recibe el modelo");
        de(WHAT_THE_PICTURES_SHOW, "Was jedes Bild zeigt, das das Modell bekommt");
        ko(WHAT_THE_PICTURES_SHOW, "모델이 받는 각 그림의 내용");
        it(WHAT_THE_PICTURES_SHOW, "Che cosa mostra ogni immagine data al modello");

        ja(THE_ORDER_OF_THE_PANEL, "コマに描かれるべき内容とその場所");
        zh(THE_ORDER_OF_THE_PANEL, "分格中应看到的内容及其地点");
        fr(THE_ORDER_OF_THE_PANEL, "Ce que la case doit montrer, avec son lieu");
        es(THE_ORDER_OF_THE_PANEL, "Lo que debe verse en la viñeta, con su lugar");
        de(THE_ORDER_OF_THE_PANEL, "Was im Panel zu sehen sein soll, mit dem Ort");
        ko(THE_ORDER_OF_THE_PANEL, "컷에 보여야 할 내용과 장소");
        it(THE_ORDER_OF_THE_PANEL, "Che cosa si deve vedere nella vignetta, con il luogo");

        ja(THE_PROMPT_IS_NOT_VALID, "プロンプトが有効なテンプレートではありません: %s");
        zh(THE_PROMPT_IS_NOT_VALID, "提示词不是有效的模板：%s");
        fr(THE_PROMPT_IS_NOT_VALID, "Le prompt n’est pas un modèle valide : %s");
        es(THE_PROMPT_IS_NOT_VALID, "El prompt no es una plantilla válida: %s");
        de(THE_PROMPT_IS_NOT_VALID, "Der Prompt ist keine gültige Vorlage: %s");
        ko(THE_PROMPT_IS_NOT_VALID, "프롬프트가 올바른 템플릿이 아닙니다: %s");
        it(THE_PROMPT_IS_NOT_VALID, "Il prompt non è un modello valido: %s");

        ja(IS_NOT_IN_THE_PICTURE, "%sが絵の中にいません。");
        zh(IS_NOT_IN_THE_PICTURE, "%s不在画面中。");
        fr(IS_NOT_IN_THE_PICTURE, "%s n’est pas dans l’image.");
        es(IS_NOT_IN_THE_PICTURE, "%s no está en la imagen.");
        de(IS_NOT_IN_THE_PICTURE, "%s ist nicht im Bild.");
        ko(IS_NOT_IN_THE_PICTURE, "%s이(가) 그림에 없습니다.");
        it(IS_NOT_IN_THE_PICTURE, "%s non è nell’immagine.");

        ja(IS_IN_THE_PICTURE_TWICE, "%sが絵の中に複数います。");
        zh(IS_IN_THE_PICTURE_TWICE, "%s在画面中出现了不止一次。");
        fr(IS_IN_THE_PICTURE_TWICE, "%s est plusieurs fois dans l’image.");
        es(IS_IN_THE_PICTURE_TWICE, "%s está más de una vez en la imagen.");
        de(IS_IN_THE_PICTURE_TWICE, "%s ist mehr als einmal im Bild.");
        ko(IS_IN_THE_PICTURE_TWICE, "%s이(가) 그림에 두 번 이상 있습니다.");
        it(IS_IN_THE_PICTURE_TWICE, "%s è nell’immagine più di una volta.");

        ja(SHEET_LORA, "設定画の LoRA");
        zh(SHEET_LORA, "设定图的 LoRA");
        fr(SHEET_LORA, "LoRA des planches");
        es(SHEET_LORA, "LoRA de las hojas");
        de(SHEET_LORA, "LoRA der Figurenblätter");
        ko(SHEET_LORA, "시트의 LoRA");
        it(SHEET_LORA, "LoRA delle schede");

        ja(PANEL_LORA, "コマの LoRA");
        zh(PANEL_LORA, "画格的 LoRA");
        fr(PANEL_LORA, "LoRA des cases");
        es(PANEL_LORA, "LoRA de las viñetas");
        de(PANEL_LORA, "LoRA der Panels");
        ko(PANEL_LORA, "컷의 LoRA");
        it(PANEL_LORA, "LoRA delle vignette");

        ja(LORA_STRENGTH, "強さ");
        zh(LORA_STRENGTH, "强度");
        fr(LORA_STRENGTH, "Force");
        es(LORA_STRENGTH, "Intensidad");
        de(LORA_STRENGTH, "Stärke");
        ko(LORA_STRENGTH, "강도");
        it(LORA_STRENGTH, "Intensità");

        ja(NO_LORA, "なし");
        zh(NO_LORA, "无");
        fr(NO_LORA, "Aucune");
        es(NO_LORA, "Ninguna");
        de(NO_LORA, "Keine");
        ko(NO_LORA, "없음");
        it(NO_LORA, "Nessuna");

        ja(LORA_HELP, "このバックエンドの画像モデル用の、サーバー上のファイル。名前の入力もできます");
        zh(LORA_HELP, "服务器上适用于此后端图像模型的文件；也可以直接输入文件名");
        fr(LORA_HELP, "Un fichier du serveur pour le modèle d’images de ce backend ; vous pouvez aussi saisir son nom");
        es(LORA_HELP, "Un archivo del servidor para el modelo de imágenes de este backend; también puede escribir su nombre");
        de(LORA_HELP, "Eine Datei des Servers für das Bildmodell dieses Backends; der Name lässt sich auch eintippen");
        ko(LORA_HELP, "이 백엔드의 이미지 모델용 서버 파일. 이름을 직접 입력할 수도 있습니다");
        it(LORA_HELP, "Un file del server per il modello di immagini di questo backend; si può anche digitarne il nome");

        ja(LORA_NEEDS_A_PLACEHOLDER, "このバックエンドのワークフローの LoRA ローダーに {{lora}} がありません");
        zh(LORA_NEEDS_A_PLACEHOLDER, "此后端的工作流在 LoRA 加载器中没有 {{lora}}");
        fr(LORA_NEEDS_A_PLACEHOLDER, "Le workflow de ce backend n’a pas de {{lora}} dans un chargeur de LoRA");
        es(LORA_NEEDS_A_PLACEHOLDER, "El flujo de este backend no tiene {{lora}} en un cargador de LoRA");
        de(LORA_NEEDS_A_PLACEHOLDER, "Der Workflow dieses Backends hat kein {{lora}} in einem LoRA-Loader");
        ko(LORA_NEEDS_A_PLACEHOLDER, "이 백엔드의 워크플로에 있는 LoRA 로더에 {{lora}}가 없습니다");
        it(LORA_NEEDS_A_PLACEHOLDER, "Il workflow di questo backend non ha {{lora}} in un caricatore di LoRA");

        ja(START_THE_SERVER_FOR_THE_LORAS, "画像サーバーが動いていなければ起動し、LoRA を読み込みます");
        zh(START_THE_SERVER_FOR_THE_LORAS, "如果图像服务器未运行，则启动它并读取其 LoRA");
        fr(START_THE_SERVER_FOR_THE_LORAS, "Démarrer le serveur d’images s’il n’est pas lancé et lire ses LoRA");
        es(START_THE_SERVER_FOR_THE_LORAS, "Iniciar el servidor de imágenes si no está en marcha y leer sus LoRA");
        de(START_THE_SERVER_FOR_THE_LORAS, "Den Bildserver starten, falls er nicht läuft, und seine LoRAs lesen");
        ko(START_THE_SERVER_FOR_THE_LORAS, "이미지 서버가 실행 중이 아니면 시작하고 LoRA를 읽습니다");
        it(START_THE_SERVER_FOR_THE_LORAS, "Avviare il server delle immagini se non è in esecuzione e leggere le sue LoRA");

        ja(READING_THE_LORAS, "LoRA を読み込んでいます");
        zh(READING_THE_LORAS, "正在读取 LoRA");
        fr(READING_THE_LORAS, "Lecture des LoRA");
        es(READING_THE_LORAS, "Leyendo las LoRA");
        de(READING_THE_LORAS, "Die LoRAs werden gelesen");
        ko(READING_THE_LORAS, "LoRA를 읽는 중");
        it(READING_THE_LORAS, "Lettura delle LoRA");

        ja(THE_LORAS_COULD_NOT_BE_READ, "サーバーの LoRA を読み込めませんでした: %s");
        zh(THE_LORAS_COULD_NOT_BE_READ, "无法读取服务器的 LoRA：%s");
        fr(THE_LORAS_COULD_NOT_BE_READ, "Impossible de lire les LoRA du serveur : %s");
        es(THE_LORAS_COULD_NOT_BE_READ, "No se pudieron leer las LoRA del servidor: %s");
        de(THE_LORAS_COULD_NOT_BE_READ, "Die LoRAs des Servers konnten nicht gelesen werden: %s");
        ko(THE_LORAS_COULD_NOT_BE_READ, "서버의 LoRA를 읽을 수 없습니다: %s");
        it(THE_LORAS_COULD_NOT_BE_READ, "Impossibile leggere le LoRA del server: %s");

        ja(OUTFIT, "衣装");
        zh(OUTFIT, "服装");
        fr(OUTFIT, "Tenue");
        es(OUTFIT, "Atuendo");
        de(OUTFIT, "Outfit");
        ko(OUTFIT, "의상");
        it(OUTFIT, "Abbigliamento");

        ja(OUTFIT_OF, "%s の衣装");
        zh(OUTFIT_OF, "%s 的服装");
        fr(OUTFIT_OF, "Tenue de %s");
        es(OUTFIT_OF, "Atuendo de %s");
        de(OUTFIT_OF, "Outfit von %s");
        ko(OUTFIT_OF, "%s의 의상");
        it(OUTFIT_OF, "Abbigliamento di %s");

        ja(BACK_VIEW, "後ろ姿");
        zh(BACK_VIEW, "背面图");
        fr(BACK_VIEW, "Vue de dos");
        es(BACK_VIEW, "Vista de espaldas");
        de(BACK_VIEW, "Rückansicht");
        ko(BACK_VIEW, "뒷모습");
        it(BACK_VIEW, "Vista da dietro");

        ja(DRAW_THE_BACK, "後ろ姿を描く");
        zh(DRAW_THE_BACK, "绘制背面");
        fr(DRAW_THE_BACK, "Dessiner le dos");
        es(DRAW_THE_BACK, "Dibujar la espalda");
        de(DRAW_THE_BACK, "Rücken zeichnen");
        ko(DRAW_THE_BACK, "뒷모습 그리기");
        it(DRAW_THE_BACK, "Disegna la schiena");

        ja(UPLOAD_A_BACK, "後ろ姿をアップロード");
        zh(UPLOAD_A_BACK, "上传背面图");
        fr(UPLOAD_A_BACK, "Envoyer une vue de dos");
        es(UPLOAD_A_BACK, "Subir una vista de espaldas");
        de(UPLOAD_A_BACK, "Rückansicht hochladen");
        ko(UPLOAD_A_BACK, "뒷모습 업로드");
        it(UPLOAD_A_BACK, "Carica una vista da dietro");

        ja(REMOVE_THE_BACK, "後ろ姿を削除");
        zh(REMOVE_THE_BACK, "移除背面图");
        fr(REMOVE_THE_BACK, "Retirer la vue de dos");
        es(REMOVE_THE_BACK, "Quitar la vista de espaldas");
        de(REMOVE_THE_BACK, "Rückansicht entfernen");
        ko(REMOVE_THE_BACK, "뒷모습 제거");
        it(REMOVE_THE_BACK, "Rimuovi la vista da dietro");

        ja(ON_THE_BACK, "背中にあるもの");
        zh(ON_THE_BACK, "背后的东西");
        fr(ON_THE_BACK, "Dans le dos");
        es(ON_THE_BACK, "En la espalda");
        de(ON_THE_BACK, "Auf dem Rücken");
        ko(ON_THE_BACK, "등에 있는 것");
        it(ON_THE_BACK, "Sulla schiena");

        ja(ON_THE_BACK_HELP, "背中だけに見えるものを英語で書きます。例: 紋章、リュック。キャラクターを後ろから見せるコマで使います。");
        zh(ON_THE_BACK_HELP, "只有背面才能看到的东西，用英文书写，例如徽章或背包。用于从背后展示角色的分格。");
        fr(ON_THE_BACK_HELP, "Ce que seul le dos montre, en anglais, par exemple un emblème ou un sac à dos. Utilisé dans les cases qui montrent le personnage de dos.");
        es(ON_THE_BACK_HELP, "Lo que solo se ve por detrás, en inglés, por ejemplo un emblema o una mochila. Se usa en las viñetas que muestran al personaje de espaldas.");
        de(ON_THE_BACK_HELP, "Was nur der Rücken zeigt, auf Englisch, zum Beispiel ein Emblem oder ein Rucksack. Wird in den Panels verwendet, die die Figur von hinten zeigen.");
        ko(ON_THE_BACK_HELP, "뒤에서만 보이는 것을 영어로 적습니다. 예: 문장, 배낭. 캐릭터를 뒤에서 보여 주는 칸에 쓰입니다.");
        it(ON_THE_BACK_HELP, "Ciò che si vede solo da dietro, in inglese, per esempio un emblema o uno zaino. Usato nelle vignette che mostrano il personaggio di spalle.");

        ja(DRAWING_THE_BACK, "%sの後ろ姿を描いています (%d/%d)");
        zh(DRAWING_THE_BACK, "正在绘制 %s 的背面（%d/%d）");
        fr(DRAWING_THE_BACK, "Dessin du dos de %s (%d sur %d)");
        es(DRAWING_THE_BACK, "Dibujando la espalda de %s (%d de %d)");
        de(DRAWING_THE_BACK, "Der Rücken von %s wird gezeichnet (%d von %d)");
        ko(DRAWING_THE_BACK, "%s의 뒷모습을 그리는 중 (%d/%d)");
        it(DRAWING_THE_BACK, "Disegno della schiena di %s (%d di %d)");

        ja(SHEET_FIRST, "先に設定画を描くかアップロードしてください。後ろ姿はそれをもとに描かれます");
        zh(SHEET_FIRST, "请先绘制或上传设定图：背面会依照它绘制");
        fr(SHEET_FIRST, "Dessinez ou envoyez d’abord la planche : le dos est dessiné d’après elle");
        es(SHEET_FIRST, "Dibuja o sube primero la hoja: la espalda se dibuja a partir de ella");
        de(SHEET_FIRST, "Zuerst den Bogen zeichnen oder hochladen: Der Rücken wird nach ihm gezeichnet");
        ko(SHEET_FIRST, "먼저 설정화를 그리거나 업로드하세요. 뒷모습은 그것을 바탕으로 그립니다");
        it(SHEET_FIRST, "Disegna o carica prima la scheda: la schiena viene disegnata in base a essa");

        ja(BACK_NEEDS_REFERENCES, "コマの画像モデルは参照画像を受け取りません。代わりに後ろ姿をアップロードしてください。");
        zh(BACK_NEEDS_REFERENCES, "分格的图像模型不接受参考图。请改为上传背面图。");
        fr(BACK_NEEDS_REFERENCES, "Le modèle d’image des cases n’accepte pas d’images de référence. Envoyez plutôt une vue de dos.");
        es(BACK_NEEDS_REFERENCES, "El modelo de imagen de las viñetas no admite imágenes de referencia. Sube una vista de espaldas.");
        de(BACK_NEEDS_REFERENCES, "Das Bildmodell der Panels nimmt keine Referenzbilder. Lade stattdessen eine Rückansicht hoch.");
        ko(BACK_NEEDS_REFERENCES, "칸의 이미지 모델은 참조 그림을 받지 않습니다. 대신 뒷모습을 업로드하세요.");
        it(BACK_NEEDS_REFERENCES, "Il modello di immagini delle vignette non accetta immagini di riferimento. Carica invece una vista da dietro.");

        ja(SEEN_FROM_BEHIND, "後ろから見えるキャラクター");
        zh(SEEN_FROM_BEHIND, "从背后看到的角色");
        fr(SEEN_FROM_BEHIND, "Vus de dos");
        es(SEEN_FROM_BEHIND, "Vistos de espaldas");
        de(SEEN_FROM_BEHIND, "Von hinten zu sehen");
        ko(SEEN_FROM_BEHIND, "뒤에서 보이는 캐릭터");
        it(SEEN_FROM_BEHIND, "Visti da dietro");

        ja(SEEN_FROM_BEHIND_HELP, "後ろ姿をもとに描かれます");
        zh(SEEN_FROM_BEHIND_HELP, "依照背面图绘制");
        fr(SEEN_FROM_BEHIND_HELP, "Ils sont dessinés d’après leur vue de dos");
        es(SEEN_FROM_BEHIND_HELP, "Se dibujan según su vista de espaldas");
        de(SEEN_FROM_BEHIND_HELP, "Sie werden nach ihrer Rückansicht gezeichnet");
        ko(SEEN_FROM_BEHIND_HELP, "뒷모습을 바탕으로 그립니다");
        it(SEEN_FROM_BEHIND_HELP, "Sono disegnati in base alla vista da dietro");

        ja(USUAL_OUTFIT, "いつもの");
        zh(USUAL_OUTFIT, "日常");
        fr(USUAL_OUTFIT, "Habituelle");
        es(USUAL_OUTFIT, "Habitual");
        de(USUAL_OUTFIT, "Üblich");
        ko(USUAL_OUTFIT, "평소");
        it(USUAL_OUTFIT, "Abituale");

        ja(MOVE_THE_OUTFIT_UP, "衣装を上へ移動。一番上がいつもの衣装で、ほかの衣装の設定画はそれをもとに描かれます");
        zh(MOVE_THE_OUTFIT_UP, "上移服装。第一套是日常服装，其他服装的设定图以它为准绘制");
        fr(MOVE_THE_OUTFIT_UP, "Monter la tenue. La première est l’habituelle, et les planches des autres sont dessinées d’après elle");
        es(MOVE_THE_OUTFIT_UP, "Subir el atuendo. El primero es el habitual, y las hojas de los demás se dibujan a partir de él");
        de(MOVE_THE_OUTFIT_UP, "Das Outfit nach oben schieben. Das erste ist das übliche, und die Bögen der anderen werden nach ihm gezeichnet");
        ko(MOVE_THE_OUTFIT_UP, "의상을 위로 이동합니다. 첫 번째가 평소 의상이며, 다른 의상의 설정화는 그것을 바탕으로 그립니다");
        it(MOVE_THE_OUTFIT_UP, "Sposta l’abbigliamento in su. Il primo è quello abituale, e le schede degli altri sono disegnate a partire da esso");

        ja(MOVE_THE_OUTFIT_DOWN, "衣装を下へ移動");
        zh(MOVE_THE_OUTFIT_DOWN, "下移服装");
        fr(MOVE_THE_OUTFIT_DOWN, "Descendre la tenue");
        es(MOVE_THE_OUTFIT_DOWN, "Bajar el atuendo");
        de(MOVE_THE_OUTFIT_DOWN, "Das Outfit nach unten schieben");
        ko(MOVE_THE_OUTFIT_DOWN, "의상을 아래로 이동");
        it(MOVE_THE_OUTFIT_DOWN, "Sposta l’abbigliamento in giù");

        ja(MOVE_THE_CHARACTER_UP, "キャラクターを上へ移動");
        zh(MOVE_THE_CHARACTER_UP, "上移角色");
        fr(MOVE_THE_CHARACTER_UP, "Monter le personnage");
        es(MOVE_THE_CHARACTER_UP, "Subir el personaje");
        de(MOVE_THE_CHARACTER_UP, "Die Figur nach oben schieben");
        ko(MOVE_THE_CHARACTER_UP, "캐릭터를 위로 이동");
        it(MOVE_THE_CHARACTER_UP, "Sposta il personaggio in su");

        ja(MOVE_THE_CHARACTER_DOWN, "キャラクターを下へ移動");
        zh(MOVE_THE_CHARACTER_DOWN, "下移角色");
        fr(MOVE_THE_CHARACTER_DOWN, "Descendre le personnage");
        es(MOVE_THE_CHARACTER_DOWN, "Bajar el personaje");
        de(MOVE_THE_CHARACTER_DOWN, "Die Figur nach unten schieben");
        ko(MOVE_THE_CHARACTER_DOWN, "캐릭터를 아래로 이동");
        it(MOVE_THE_CHARACTER_DOWN, "Sposta il personaggio in giù");

        ja(OUTFIT_EXAMPLE, "例: イブニングドレス");
        zh(OUTFIT_EXAMPLE, "例如：晚礼服");
        fr(OUTFIT_EXAMPLE, "Par exemple : robe de soirée");
        es(OUTFIT_EXAMPLE, "Por ejemplo: vestido de noche");
        de(OUTFIT_EXAMPLE, "Zum Beispiel: Abendkleid");
        ko(OUTFIT_EXAMPLE, "예: 이브닝드레스");
        it(OUTFIT_EXAMPLE, "Per esempio: abito da sera");

        ja(CLOTHES, "服装");
        zh(CLOTHES, "衣着");
        fr(CLOTHES, "Vêtements");
        es(CLOTHES, "Ropa");
        de(CLOTHES, "Kleidung");
        ko(CLOTHES, "옷");
        it(CLOTHES, "Vestiti");

        ja(CLOTHES_HELP, "キャラクターが着ているもの。英語で、色も書きます。この衣装のときだけ違うほかの点も書けます");
        zh(CLOTHES_HELP, "角色的穿着，用英文书写并注明颜色；也可写仅在此服装下不同的其他特征");
        fr(CLOTHES_HELP, "Ce que porte le personnage, en anglais, avec les couleurs ; et tout ce qui ne change qu’avec cette tenue");
        es(CLOTHES_HELP, "Lo que lleva el personaje, en inglés, con los colores; también lo demás que solo cambia con este atuendo");
        de(CLOTHES_HELP, "Was die Figur trägt, auf Englisch, mit den Farben; auch alles andere, was nur in diesem Outfit anders ist");
        ko(CLOTHES_HELP, "캐릭터가 입는 옷을 영어로, 색과 함께. 이 의상에서만 다른 점도 적습니다");
        it(CLOTHES_HELP, "Che cosa indossa il personaggio, in inglese, con i colori; anche ogni altra cosa diversa solo in questo abbigliamento");

        ja(ADD_AN_OUTFIT, "衣装を追加");
        zh(ADD_AN_OUTFIT, "添加服装");
        fr(ADD_AN_OUTFIT, "Ajouter une tenue");
        es(ADD_AN_OUTFIT, "Añadir un atuendo");
        de(ADD_AN_OUTFIT, "Outfit hinzufügen");
        ko(ADD_AN_OUTFIT, "의상 추가");
        it(ADD_AN_OUTFIT, "Aggiungi un abbigliamento");

        ja(ADD_AN_OUTFIT_HELP, "設定画は既存の設定画をもとに描かれるので、顔は同じままです。プランニングが各コマの衣装を名前で選びます。");
        zh(ADD_AN_OUTFIT_HELP, "其设定图根据角色已有的设定图绘制，因此面容不变。规划时按名称为每一格选择服装。");
        fr(ADD_AN_OUTFIT_HELP, "Sa planche est dessinée d’après une planche existante du personnage, le visage reste donc le même. La planification choisit la tenue de chaque case par son nom.");
        es(ADD_AN_OUTFIT_HELP, "Su hoja se dibuja a partir de una que ya tiene el personaje, así la cara no cambia. La planificación elige el atuendo de cada viñeta por su nombre.");
        de(ADD_AN_OUTFIT_HELP, "Der Bogen wird nach einem vorhandenen Bogen der Figur gezeichnet, so bleibt das Gesicht gleich. Die Planung wählt das Outfit jedes Panels nach dem Namen.");
        ko(ADD_AN_OUTFIT_HELP, "이미 있는 설정화를 바탕으로 그려 얼굴이 그대로입니다. 계획 단계에서 컷마다 이름으로 의상을 고릅니다.");
        it(ADD_AN_OUTFIT_HELP, "La scheda è disegnata da una che il personaggio ha già, così il viso resta uguale. La pianificazione sceglie l’abbigliamento di ogni vignetta dal nome.");

        ja(DELETE_THE_OUTFIT, "衣装を削除");
        zh(DELETE_THE_OUTFIT, "删除服装");
        fr(DELETE_THE_OUTFIT, "Supprimer la tenue");
        es(DELETE_THE_OUTFIT, "Eliminar el atuendo");
        de(DELETE_THE_OUTFIT, "Outfit löschen");
        ko(DELETE_THE_OUTFIT, "의상 삭제");
        it(DELETE_THE_OUTFIT, "Elimina l’abbigliamento");

        ja(DELETE_THE_OUTFIT_QUESTION, "この衣装と設定画を削除しますか？ 使っているコマはいつもの衣装になります。");
        zh(DELETE_THE_OUTFIT_QUESTION, "删除此服装及其设定图？使用它的画格将改用日常服装。");
        fr(DELETE_THE_OUTFIT_QUESTION, "Supprimer cette tenue et sa planche ? Les cases qui l’utilisent prennent la tenue habituelle.");
        es(DELETE_THE_OUTFIT_QUESTION, "¿Eliminar este atuendo y su hoja? Las viñetas que lo usan toman el habitual.");
        de(DELETE_THE_OUTFIT_QUESTION, "Dieses Outfit und seinen Bogen löschen? Panels damit nehmen das übliche.");
        ko(DELETE_THE_OUTFIT_QUESTION, "이 의상과 설정화를 삭제할까요? 사용하던 컷은 평소 의상이 됩니다.");
        it(DELETE_THE_OUTFIT_QUESTION, "Eliminare questo abbigliamento e la sua scheda? Le vignette che lo usano prendono quello abituale.");

        ja(WEARS_ANOTHER_OUTFIT, "%s の衣装が違います");
        zh(WEARS_ANOTHER_OUTFIT, "%s 穿着另一套服装");
        fr(WEARS_ANOTHER_OUTFIT, "%s porte une autre tenue");
        es(WEARS_ANOTHER_OUTFIT, "%s lleva otro atuendo");
        de(WEARS_ANOTHER_OUTFIT, "%s trägt ein anderes Outfit");
        ko(WEARS_ANOTHER_OUTFIT, "%s의 의상이 다릅니다");
        it(WEARS_ANOTHER_OUTFIT, "%s indossa un altro abbigliamento");

        ja(HAS_TOO_MANY_HANDS, "%s の手が %d 本あります");
        zh(HAS_TOO_MANY_HANDS, "%s 有 %d 只手");
        fr(HAS_TOO_MANY_HANDS, "%s a %d mains");
        es(HAS_TOO_MANY_HANDS, "%s tiene %d manos");
        de(HAS_TOO_MANY_HANDS, "%s hat %d Hände");
        ko(HAS_TOO_MANY_HANDS, "%s의 손이 %d개입니다");
        it(HAS_TOO_MANY_HANDS, "%s ha %d mani");

        ja(STATE_GOOD_WITH_NOTES, "良好(注記あり)");
        zh(STATE_GOOD_WITH_NOTES, "良好,有备注");
        fr(STATE_GOOD_WITH_NOTES, "Bon, avec des remarques");
        es(STATE_GOOD_WITH_NOTES, "Bien, con notas");
        de(STATE_GOOD_WITH_NOTES, "Gut, mit Anmerkungen");
        ko(STATE_GOOD_WITH_NOTES, "좋음(참고 사항 있음)");
        it(STATE_GOOD_WITH_NOTES, "Buono, con note");

        ja(CORRECT_A_PART, "一部を修正");
        zh(CORRECT_A_PART, "修改局部");
        fr(CORRECT_A_PART, "Corriger une partie");
        es(CORRECT_A_PART, "Corregir una parte");
        de(CORRECT_A_PART, "Einen Teil korrigieren");
        ko(CORRECT_A_PART, "일부 수정");
        it(CORRECT_A_PART, "Correggi una parte");

        ja(CORRECT_A_PART_HELP, "直したい所をすべて塗ってください。塗った部分だけが描き直され、ほかの部分はそのまま残ります。");
        zh(CORRECT_A_PART_HELP, "涂抹所有有问题的地方。只会重画标记的部分，图片其余部分保持不变。");
        fr(CORRECT_A_PART_HELP, "Peignez sur tout ce qui ne va pas. Seule la partie marquée est redessinée, le reste de l’image ne change pas.");
        es(CORRECT_A_PART_HELP, "Pinta sobre todo lo que está mal. Solo se vuelve a dibujar la parte marcada; el resto de la imagen no cambia.");
        de(CORRECT_A_PART_HELP, "Übermale alles, was falsch ist. Nur der markierte Teil wird neu gezeichnet, der Rest des Bildes bleibt, wie er ist.");
        ko(CORRECT_A_PART_HELP, "잘못된 곳을 모두 칠하세요. 표시한 부분만 다시 그리고 그림의 나머지는 그대로 둡니다.");
        it(CORRECT_A_PART_HELP, "Dipingi sopra tutto ciò che è sbagliato. Viene ridisegnata solo la parte segnata, il resto dell’immagine rimane com’è.");

        ja(BRUSH, "ブラシ");
        zh(BRUSH, "画笔");
        fr(BRUSH, "Pinceau");
        es(BRUSH, "Pincel");
        de(BRUSH, "Pinsel");
        ko(BRUSH, "브러시");
        it(BRUSH, "Pennello");

        ja(BRUSH_SMALL, "小");
        zh(BRUSH_SMALL, "小");
        fr(BRUSH_SMALL, "Petit");
        es(BRUSH_SMALL, "Pequeño");
        de(BRUSH_SMALL, "Klein");
        ko(BRUSH_SMALL, "작게");
        it(BRUSH_SMALL, "Piccolo");

        ja(BRUSH_MEDIUM, "中");
        zh(BRUSH_MEDIUM, "中");
        fr(BRUSH_MEDIUM, "Moyen");
        es(BRUSH_MEDIUM, "Mediano");
        de(BRUSH_MEDIUM, "Mittel");
        ko(BRUSH_MEDIUM, "보통");
        it(BRUSH_MEDIUM, "Medio");

        ja(BRUSH_LARGE, "大");
        zh(BRUSH_LARGE, "大");
        fr(BRUSH_LARGE, "Grand");
        es(BRUSH_LARGE, "Grande");
        de(BRUSH_LARGE, "Groß");
        ko(BRUSH_LARGE, "크게");
        it(BRUSH_LARGE, "Grande");

        ja(EXPORT, "書き出す");
        zh(EXPORT, "导出");
        fr(EXPORT, "Exporter");
        es(EXPORT, "Exportar");
        de(EXPORT, "Exportieren");
        ko(EXPORT, "내보내기");
        it(EXPORT, "Esporta");

        ja(EXPORT_THE_CHARACTER_HELP, "説明、衣装、その設定画と後ろ姿を入れたZIPファイル。別の本で使えます");
        zh(EXPORT_THE_CHARACTER_HELP, "包含描述、服装及其设定图和背面图的 ZIP 文件，可用于其他书");
        fr(EXPORT_THE_CHARACTER_HELP, "Un fichier ZIP avec la description, les tenues, leurs planches et leurs vues de dos, pour un autre livre");
        es(EXPORT_THE_CHARACTER_HELP, "Un archivo ZIP con la descripción, los atuendos y sus hojas y vistas de espaldas, para otro libro");
        de(EXPORT_THE_CHARACTER_HELP, "Eine ZIP-Datei mit der Beschreibung, den Outfits und ihren Bögen und Rückansichten, für ein anderes Buch");
        ko(EXPORT_THE_CHARACTER_HELP, "설명, 의상, 설정화와 뒷모습이 담긴 ZIP 파일로, 다른 책에서 쓸 수 있습니다");
        it(EXPORT_THE_CHARACTER_HELP, "Un file ZIP con la descrizione, gli abiti e le loro schede e viste da dietro, per un altro libro");

        ja(IMPORT_A_CHARACTER, "キャラクターを読み込む");
        zh(IMPORT_A_CHARACTER, "导入角色");
        fr(IMPORT_A_CHARACTER, "Importer un personnage");
        es(IMPORT_A_CHARACTER, "Importar un personaje");
        de(IMPORT_A_CHARACTER, "Figur importieren");
        ko(IMPORT_A_CHARACTER, "인물 가져오기");
        it(IMPORT_A_CHARACTER, "Importa un personaggio");

        ja(IMPORT_A_CHARACTER_HELP, "ここで書き出したZIPファイルのキャラクターを追加します。今あるキャラクターは変わりません。");
        zh(IMPORT_A_CHARACTER_HELP, "添加从这里导出的 ZIP 文件中的角色。已有的角色保持不变。");
        fr(IMPORT_A_CHARACTER_HELP, "Ajoute le personnage d'un fichier ZIP exporté ici. Les personnages existants ne changent pas.");
        es(IMPORT_A_CHARACTER_HELP, "Añade el personaje de un archivo ZIP exportado aquí. Los personajes que ya están no cambian.");
        de(IMPORT_A_CHARACTER_HELP, "Fügt die Figur aus einer hier exportierten ZIP-Datei hinzu. Die vorhandenen Figuren bleiben, wie sie sind.");
        ko(IMPORT_A_CHARACTER_HELP, "여기서 내보낸 ZIP 파일의 인물을 추가합니다. 이미 있는 인물은 그대로입니다.");
        it(IMPORT_A_CHARACTER_HELP, "Aggiunge il personaggio di un file ZIP esportato qui. I personaggi presenti restano come sono.");

        ja(CHARACTER_IMPORTED, "%sを読み込みました");
        zh(CHARACTER_IMPORTED, "已导入 %s");
        fr(CHARACTER_IMPORTED, "%s a été importé");
        es(CHARACTER_IMPORTED, "Se importó %s");
        de(CHARACTER_IMPORTED, "%s wurde importiert");
        ko(CHARACTER_IMPORTED, "%s을(를) 가져왔습니다");
        it(CHARACTER_IMPORTED, "%s è stato importato");

        ja(NO_CHARACTER_FILE, "書き出したキャラクターのファイルではありません");
        zh(NO_CHARACTER_FILE, "这不是导出的角色文件");
        fr(NO_CHARACTER_FILE, "Ce n'est pas le fichier d'un personnage exporté");
        es(NO_CHARACTER_FILE, "Este no es el archivo de un personaje exportado");
        de(NO_CHARACTER_FILE, "Das ist keine Datei mit einer exportierten Figur");
        ko(NO_CHARACTER_FILE, "내보낸 인물의 파일이 아닙니다");
        it(NO_CHARACTER_FILE, "Questo non è il file di un personaggio esportato");

        ja(CHARACTER_FILE_IS_NEWER, "このファイルは拡張機能の新しいバージョンのものです");
        zh(CHARACTER_FILE_IS_NEWER, "此文件来自该扩展的较新版本");
        fr(CHARACTER_FILE_IS_NEWER, "Le fichier vient d'une version plus récente de l'extension");
        es(CHARACTER_FILE_IS_NEWER, "El archivo es de una versión más reciente de la extensión");
        de(CHARACTER_FILE_IS_NEWER, "Die Datei stammt aus einer neueren Version der Erweiterung");
        ko(CHARACTER_FILE_IS_NEWER, "이 파일은 확장 기능의 더 새로운 버전에서 만들어졌습니다");
        it(CHARACTER_FILE_IS_NEWER, "Il file proviene da una versione più recente dell'estensione");

        ja(CHARACTER_FILE_HAS_NO_PICTURE, "ファイルに画像 %s がありません");
        zh(CHARACTER_FILE_HAS_NO_PICTURE, "文件中缺少图片 %s");
        fr(CHARACTER_FILE_HAS_NO_PICTURE, "L'image %s manque dans le fichier");
        es(CHARACTER_FILE_HAS_NO_PICTURE, "Falta la imagen %s en el archivo");
        de(CHARACTER_FILE_HAS_NO_PICTURE, "Das Bild %s fehlt in der Datei");
        ko(CHARACTER_FILE_HAS_NO_PICTURE, "파일에 그림 %s이(가) 없습니다");
        it(CHARACTER_FILE_HAS_NO_PICTURE, "Nel file manca l'immagine %s");

        ja(CHARACTER_FILE_IS_TOO_LARGE, "ファイルが大きすぎます");
        zh(CHARACTER_FILE_IS_TOO_LARGE, "文件太大");
        fr(CHARACTER_FILE_IS_TOO_LARGE, "Le fichier est trop volumineux");
        es(CHARACTER_FILE_IS_TOO_LARGE, "El archivo es demasiado grande");
        de(CHARACTER_FILE_IS_TOO_LARGE, "Die Datei ist zu groß");
        ko(CHARACTER_FILE_IS_TOO_LARGE, "파일이 너무 큽니다");
        it(CHARACTER_FILE_IS_TOO_LARGE, "Il file è troppo grande");

        ja(LOG, "記録");
        zh(LOG, "日志");
        fr(LOG, "Journal");
        es(LOG, "Registro");
        de(LOG, "Protokoll");
        ko(LOG, "기록");
        it(LOG, "Registro");

        ja(LOG_HELP, "すべての手順とその画像、モデルの思考と回答です。前の手順の画像をまた使えます。");
        zh(LOG_HELP, "每一步及其图片，以及模型的思考和回答。可以重新使用之前步骤的图片。");
        fr(LOG_HELP, "Chaque étape avec ses images, et ce que les modèles ont pensé et répondu. L'image d'une étape précédente peut être reprise.");
        es(LOG_HELP, "Cada paso con sus imágenes, y lo que los modelos pensaron y respondieron. Se puede volver a usar la imagen de un paso anterior.");
        de(LOG_HELP, "Jeder Schritt mit seinen Bildern, und was die Modelle gedacht und geantwortet haben. Das Bild eines früheren Schritts lässt sich wieder verwenden.");
        ko(LOG_HELP, "모든 단계와 그림, 모델의 생각과 답변입니다. 이전 단계의 그림을 다시 쓸 수 있습니다.");
        it(LOG_HELP, "Ogni passo con le sue immagini, e ciò che i modelli hanno pensato e risposto. L'immagine di un passo precedente si può riusare.");

        ja(LOG_OF, "記録：%s");
        zh(LOG_OF, "日志：%s");
        fr(LOG_OF, "Journal : %s");
        es(LOG_OF, "Registro: %s");
        de(LOG_OF, "Protokoll: %s");
        ko(LOG_OF, "기록: %s");
        it(LOG_OF, "Registro: %s");

        ja(LOG_IS_EMPTY, "まだ記録はありません");
        zh(LOG_IS_EMPTY, "还没有记录");
        fr(LOG_IS_EMPTY, "Rien n'a encore été noté");
        es(LOG_IS_EMPTY, "Todavía no hay nada anotado");
        de(LOG_IS_EMPTY, "Noch nichts aufgezeichnet");
        ko(LOG_IS_EMPTY, "아직 기록이 없습니다");
        it(LOG_IS_EMPTY, "Non è stato ancora annotato nulla");

        ja(LOG_IS_GONE, "この手順のテキストはもうありません");
        zh(LOG_IS_GONE, "此步骤的文本已不存在");
        fr(LOG_IS_GONE, "Les textes de cette étape ne sont plus là");
        es(LOG_IS_GONE, "Los textos de este paso ya no están");
        de(LOG_IS_GONE, "Die Texte dieses Schritts sind nicht mehr da");
        ko(LOG_IS_GONE, "이 단계의 글이 더 이상 없습니다");
        it(LOG_IS_GONE, "I testi di questo passo non ci sono più");

        ja(CLEAR_THE_LOG, "記録を消去");
        zh(CLEAR_THE_LOG, "清空日志");
        fr(CLEAR_THE_LOG, "Vider le journal");
        es(CLEAR_THE_LOG, "Vaciar el registro");
        de(CLEAR_THE_LOG, "Protokoll leeren");
        ko(CLEAR_THE_LOG, "기록 지우기");
        it(CLEAR_THE_LOG, "Svuota il registro");

        ja(CLEAR_THE_LOG_QUESTION, "記録を消去しますか？使用中のものを除き、手順の画像は削除されます。");
        zh(CLEAR_THE_LOG_QUESTION, "要清空日志吗？各步骤的图片将被删除，正在使用的除外。");
        fr(CLEAR_THE_LOG_QUESTION, "Vider le journal ? Les images de ses étapes sont supprimées, sauf celles qui sont utilisées.");
        es(CLEAR_THE_LOG_QUESTION, "¿Vaciar el registro? Se eliminan las imágenes de sus pasos, salvo las que están en uso.");
        de(CLEAR_THE_LOG_QUESTION, "Das Protokoll leeren? Die Bilder seiner Schritte werden gelöscht, außer denen, die verwendet werden.");
        ko(CLEAR_THE_LOG_QUESTION, "기록을 지울까요? 사용 중인 것을 제외하고 단계의 그림이 삭제됩니다.");
        it(CLEAR_THE_LOG_QUESTION, "Svuotare il registro? Le immagini dei suoi passi vengono eliminate, tranne quelle in uso.");

        ja(LOG_PLAN, "ページの計画");
        zh(LOG_PLAN, "页面规划");
        fr(LOG_PLAN, "Plan de la page");
        es(LOG_PLAN, "Plan de la página");
        de(LOG_PLAN, "Plan der Seite");
        ko(LOG_PLAN, "페이지 계획");
        it(LOG_PLAN, "Piano della pagina");

        ja(LOG_POSES, "ポーズ");
        zh(LOG_POSES, "姿势");
        fr(LOG_POSES, "Poses");
        es(LOG_POSES, "Poses");
        de(LOG_POSES, "Posen");
        ko(LOG_POSES, "포즈");
        it(LOG_POSES, "Pose");

        ja(LOG_STEPS, "各段階の指示");
        zh(LOG_STEPS, "各步骤的指令");
        fr(LOG_STEPS, "Consignes des étapes");
        es(LOG_STEPS, "Órdenes de los pasos");
        de(LOG_STEPS, "Aufträge der Schritte");
        ko(LOG_STEPS, "단계별 지시");
        it(LOG_STEPS, "Ordini dei passi");

        ja(LOG_DRAW, "描画");
        zh(LOG_DRAW, "绘制");
        fr(LOG_DRAW, "Dessin");
        es(LOG_DRAW, "Dibujo");
        de(LOG_DRAW, "Zeichnung");
        ko(LOG_DRAW, "그리기");
        it(LOG_DRAW, "Disegno");

        ja(LOG_ADD_A_CHARACTER, "キャラクターを追加");
        zh(LOG_ADD_A_CHARACTER, "添加一个角色");
        fr(LOG_ADD_A_CHARACTER, "Ajout d'un personnage");
        es(LOG_ADD_A_CHARACTER, "Se añade un personaje");
        de(LOG_ADD_A_CHARACTER, "Eine Figur kommt dazu");
        ko(LOG_ADD_A_CHARACTER, "인물 추가");
        it(LOG_ADD_A_CHARACTER, "Si aggiunge un personaggio");

        ja(LOG_CORRECT, "修正");
        zh(LOG_CORRECT, "修正");
        fr(LOG_CORRECT, "Correction");
        es(LOG_CORRECT, "Corrección");
        de(LOG_CORRECT, "Korrektur");
        ko(LOG_CORRECT, "수정");
        it(LOG_CORRECT, "Correzione");

        ja(LOG_CHECK, "確認");
        zh(LOG_CHECK, "检查");
        fr(LOG_CHECK, "Vérification");
        es(LOG_CHECK, "Revisión");
        de(LOG_CHECK, "Prüfung");
        ko(LOG_CHECK, "확인");
        it(LOG_CHECK, "Controllo");

        ja(LOG_TEXTS, "テキストの位置");
        zh(LOG_TEXTS, "文字位置");
        fr(LOG_TEXTS, "Emplacement des textes");
        es(LOG_TEXTS, "Lugares de los textos");
        de(LOG_TEXTS, "Plätze der Texte");
        ko(LOG_TEXTS, "글의 위치");
        it(LOG_TEXTS, "Posizioni dei testi");

        ja(LOG_OTHER, "アップロードまたは変換した画像");
        zh(LOG_OTHER, "上传或转换的图片");
        fr(LOG_OTHER, "Image envoyée ou convertie");
        es(LOG_OTHER, "Imagen subida o convertida");
        de(LOG_OTHER, "Hochgeladenes oder umgewandeltes Bild");
        ko(LOG_OTHER, "올리거나 변환한 그림");
        it(LOG_OTHER, "Immagine caricata o convertita");

        ja(LOG_FAILED, "失敗");
        zh(LOG_FAILED, "失败");
        fr(LOG_FAILED, "Échec");
        es(LOG_FAILED, "Falló");
        de(LOG_FAILED, "Fehlgeschlagen");
        ko(LOG_FAILED, "실패");
        it(LOG_FAILED, "Non riuscito");

        ja(VERDICT_CORRECT, "問題あり：次に修正");
        zh(VERDICT_CORRECT, "有问题：接着修正");
        fr(VERDICT_CORRECT, "Des problèmes : corrigé ensuite");
        es(VERDICT_CORRECT, "Con problemas: se corrige después");
        de(VERDICT_CORRECT, "Hat Mängel: wird danach korrigiert");
        ko(VERDICT_CORRECT, "문제 있음: 다음에 수정");
        it(VERDICT_CORRECT, "Con problemi: poi corretto");

        ja(VERDICT_DRAW_AGAIN, "問題あり：次に描き直し");
        zh(VERDICT_DRAW_AGAIN, "有问题：接着重画");
        fr(VERDICT_DRAW_AGAIN, "Des problèmes : redessiné ensuite");
        es(VERDICT_DRAW_AGAIN, "Con problemas: se dibuja de nuevo después");
        de(VERDICT_DRAW_AGAIN, "Hat Mängel: wird danach neu gezeichnet");
        ko(VERDICT_DRAW_AGAIN, "문제 있음: 다음에 다시 그림");
        it(VERDICT_DRAW_AGAIN, "Con problemi: poi ridisegnato");

        ja(VERDICT_STAYS, "問題あり：あなたに任されます");
        zh(VERDICT_STAYS, "有问题：由你决定");
        fr(VERDICT_STAYS, "Des problèmes : à toi de voir");
        es(VERDICT_STAYS, "Con problemas: queda en tus manos");
        de(VERDICT_STAYS, "Hat Mängel: dir überlassen");
        ko(VERDICT_STAYS, "문제 있음: 직접 결정하세요");
        it(VERDICT_STAYS, "Con problemi: lasciato a te");

        ja(VERDICT_EARLIER_STAYS, "問題あり：前の画像の方が良いため残します");
        zh(VERDICT_EARLIER_STAYS, "有问题：之前的图片更好，予以保留");
        fr(VERDICT_EARLIER_STAYS, "Des problèmes : une image précédente était meilleure et reste");
        es(VERDICT_EARLIER_STAYS, "Con problemas: una imagen anterior era mejor y se queda");
        de(VERDICT_EARLIER_STAYS, "Hat Mängel: ein früheres Bild war besser und bleibt");
        ko(VERDICT_EARLIER_STAYS, "문제 있음: 이전 그림이 더 좋아 그대로 둡니다");
        it(VERDICT_EARLIER_STAYS, "Con problemi: un'immagine precedente era migliore e resta");

        ja(USE_THIS_PICTURE, "この画像を使う");
        zh(USE_THIS_PICTURE, "使用这张图片");
        fr(USE_THIS_PICTURE, "Utiliser cette image");
        es(USE_THIS_PICTURE, "Usar esta imagen");
        de(USE_THIS_PICTURE, "Dieses Bild verwenden");
        ko(USE_THIS_PICTURE, "이 그림 사용");
        it(USE_THIS_PICTURE, "Usa questa immagine");

        ja(THE_PICTURE_NOW, "現在の画像です");
        zh(THE_PICTURE_NOW, "这是当前图片");
        fr(THE_PICTURE_NOW, "C'est l'image actuelle");
        es(THE_PICTURE_NOW, "Es la imagen actual");
        de(THE_PICTURE_NOW, "Das ist das jetzige Bild");
        ko(THE_PICTURE_NOW, "지금 쓰는 그림입니다");
        it(THE_PICTURE_NOW, "È l'immagine attuale");

        ja(REASONING, "思考");
        zh(REASONING, "思考过程");
        fr(REASONING, "Raisonnement");
        es(REASONING, "Razonamiento");
        de(REASONING, "Gedankengang");
        ko(REASONING, "추론");
        it(REASONING, "Ragionamento");

        ja(NO_REASONING, "モデルは示しませんでした");
        zh(NO_REASONING, "模型没有给出");
        fr(NO_REASONING, "Le modèle n'en a pas montré");
        es(NO_REASONING, "El modelo no mostró ninguno");
        de(NO_REASONING, "Das Modell hat keinen gezeigt");
        ko(NO_REASONING, "모델이 보여 주지 않았습니다");
        it(NO_REASONING, "Il modello non ne ha mostrato");

        ja(ANSWER, "回答");
        zh(ANSWER, "回答");
        fr(ANSWER, "Réponse");
        es(ANSWER, "Respuesta");
        de(ANSWER, "Antwort");
        ko(ANSWER, "답변");
        it(ANSWER, "Risposta");

        ja(ORDER, "指示");
        zh(ORDER, "指令");
        fr(ORDER, "Consigne");
        es(ORDER, "Orden");
        de(ORDER, "Auftrag");
        ko(ORDER, "지시");
        it(ORDER, "Ordine");

        ja(WHAT_WAS_SENT, "モデルに送った内容");
        zh(WHAT_WAS_SENT, "发送给模型的内容");
        fr(WHAT_WAS_SENT, "Ce que le modèle a reçu");
        es(WHAT_WAS_SENT, "Lo que recibió el modelo");
        de(WHAT_WAS_SENT, "Was das Modell bekam");
        ko(WHAT_WAS_SENT, "모델에 보낸 내용");
        it(WHAT_WAS_SENT, "Che cosa ha ricevuto il modello");

        ja(PICTURE_X, "画像 %d");
        zh(PICTURE_X, "图片 %d");
        fr(PICTURE_X, "Image %d");
        es(PICTURE_X, "Imagen %d");
        de(PICTURE_X, "Bild %d");
        ko(PICTURE_X, "그림 %d");
        it(PICTURE_X, "Immagine %d");

        ja(MARKED_PART, "塗った部分");
        zh(MARKED_PART, "标记的部分");
        fr(MARKED_PART, "Partie marquée");
        es(MARKED_PART, "Parte marcada");
        de(MARKED_PART, "Markierter Teil");
        ko(MARKED_PART, "표시한 부분");
        it(MARKED_PART, "Parte segnata");

        ja(SECONDS, "%d 秒");
        zh(SECONDS, "%d 秒");
        fr(SECONDS, "%d s");
        es(SECONDS, "%d s");
        de(SECONDS, "%d s");
        ko(SECONDS, "%d초");
        it(SECONDS, "%d s");

        ja(KEEP_A_LOG, "記録を残す");
        zh(KEEP_A_LOG, "保留日志");
        fr(KEEP_A_LOG, "Tenir un journal");
        es(KEEP_A_LOG, "Llevar un registro");
        de(KEEP_A_LOG, "Protokoll führen");
        ko(KEEP_A_LOG, "기록 남기기");
        it(KEEP_A_LOG, "Tieni un registro");

        ja(KEEP_A_LOG_HELP, "コマと設定画のすべての試みを画像とともに残し、また使えるようにします。1枚あたり1〜2MBの容量を使います。");
        zh(KEEP_A_LOG_HELP, "保留分格和设定图的每次尝试及其图片，可重新使用。会占用空间：每张图片一到两兆字节。");
        fr(KEEP_A_LOG_HELP, "Chaque essai d'une case ou d'une planche reste avec son image et peut être repris. Prend de la place : une image fait un ou deux mégaoctets.");
        es(KEEP_A_LOG_HELP, "Cada intento de una viñeta y de una hoja se queda con su imagen y se puede volver a usar. Ocupa espacio: una imagen son uno o dos megabytes.");
        de(KEEP_A_LOG_HELP, "Jeder Versuch eines Panels und eines Bogens bleibt mit seinem Bild und lässt sich wieder verwenden. Braucht Platz: ein Bild hat ein bis zwei Megabyte.");
        ko(KEEP_A_LOG_HELP, "컷과 설정화의 모든 시도를 그림과 함께 남겨 다시 쓸 수 있습니다. 그림 하나에 1~2MB를 차지합니다.");
        it(KEEP_A_LOG_HELP, "Ogni tentativo di una vignetta e di una scheda resta con la sua immagine e si può riusare. Occupa spazio: un'immagine è di uno o due megabyte.");

        ja(REFERENCE_PICTURE, "参考画像");
        zh(REFERENCE_PICTURE, "参考图片");
        fr(REFERENCE_PICTURE, "Image de référence");
        es(REFERENCE_PICTURE, "Imagen de referencia");
        de(REFERENCE_PICTURE, "Vorlage");
        ko(REFERENCE_PICTURE, "참고 그림");
        it(REFERENCE_PICTURE, "Immagine di riferimento");

        ja(UPLOAD_A_REFERENCE, "参考画像をアップロード");
        zh(UPLOAD_A_REFERENCE, "上传参考图片");
        fr(UPLOAD_A_REFERENCE, "Envoyer une image de référence");
        es(UPLOAD_A_REFERENCE, "Subir una imagen de referencia");
        de(UPLOAD_A_REFERENCE, "Vorlage hochladen");
        ko(UPLOAD_A_REFERENCE, "참고 그림 올리기");
        it(UPLOAD_A_REFERENCE, "Carica un'immagine di riferimento");

        ja(UPLOAD_A_REFERENCE_HELP, "ポートレートや場面など、どんなポーズでもよいキャラクターの画像です。設定画はこれをもとに描かれます。");
        zh(UPLOAD_A_REFERENCE_HELP, "角色任意姿势的图片，例如肖像或场景。设定图将据此绘制。");
        fr(UPLOAD_A_REFERENCE_HELP, "Une image du personnage dans n'importe quelle pose, par exemple un portrait ou une scène. La planche est dessinée d'après elle.");
        es(UPLOAD_A_REFERENCE_HELP, "Una imagen del personaje en cualquier pose, por ejemplo un retrato o una escena. La hoja se dibuja a partir de ella.");
        de(UPLOAD_A_REFERENCE_HELP, "Ein Bild der Figur in beliebiger Pose, zum Beispiel ein Porträt oder eine Szene. Der Bogen wird danach gezeichnet.");
        ko(UPLOAD_A_REFERENCE_HELP, "초상화나 장면처럼 어떤 포즈든 좋은 인물 그림입니다. 설정화를 이 그림에 따라 그립니다.");
        it(UPLOAD_A_REFERENCE_HELP, "Un'immagine del personaggio in qualsiasi posa, per esempio un ritratto o una scena. La scheda viene disegnata sulla sua base.");

        ja(REMOVE_THE_REFERENCE, "参考画像を削除");
        zh(REMOVE_THE_REFERENCE, "移除参考图片");
        fr(REMOVE_THE_REFERENCE, "Retirer l'image de référence");
        es(REMOVE_THE_REFERENCE, "Quitar la imagen de referencia");
        de(REMOVE_THE_REFERENCE, "Vorlage entfernen");
        ko(REMOVE_THE_REFERENCE, "참고 그림 제거");
        it(REMOVE_THE_REFERENCE, "Rimuovi l'immagine di riferimento");

        ja(REFERENCE_IS_ONLY_DESCRIBED, "コマの画像モデルは画像を受け取れないため、設定画は説明だけから描かれます。");
        zh(REFERENCE_IS_ONLY_DESCRIBED, "分格的图像模型不接受图片：设定图仅根据描述绘制。");
        fr(REFERENCE_IS_ONLY_DESCRIBED, "Le modèle d'image des cases n'accepte pas d'images : la planche est dessinée d'après la seule description.");
        es(REFERENCE_IS_ONLY_DESCRIBED, "El modelo de imagen de las viñetas no acepta imágenes: la hoja se dibuja solo a partir de la descripción.");
        de(REFERENCE_IS_ONLY_DESCRIBED, "Das Bildmodell der Panels nimmt keine Bilder an: Der Bogen wird nur nach der Beschreibung gezeichnet.");
        ko(REFERENCE_IS_ONLY_DESCRIBED, "컷의 이미지 모델이 그림을 받지 않아 설정화를 설명만으로 그립니다.");
        it(REFERENCE_IS_ONLY_DESCRIBED, "Il modello di immagini delle vignette non accetta immagini: la scheda viene disegnata solo dalla descrizione.");

        ja(DESCRIBE_THE_PICTURE, "説明を書く");
        zh(DESCRIBE_THE_PICTURE, "描述图片");
        fr(DESCRIBE_THE_PICTURE, "La décrire");
        es(DESCRIBE_THE_PICTURE, "Describirla");
        de(DESCRIBE_THE_PICTURE, "Beschreiben");
        ko(DESCRIBE_THE_PICTURE, "설명 쓰기");
        it(DESCRIBE_THE_PICTURE, "Descrivila");

        ja(DESCRIBE_THE_PICTURE_HELP, "確認用のモデルが画像から外見と服装を書きます。保存前に変更できます。");
        zh(DESCRIBE_THE_PICTURE_HELP, "检查模型根据图片写出外貌和服装，保存前可以修改。");
        fr(DESCRIBE_THE_PICTURE_HELP, "Le modèle de vérification écrit l'apparence et les vêtements d'après l'image. Tu peux les modifier avant de les enregistrer.");
        es(DESCRIBE_THE_PICTURE_HELP, "El modelo de revisión escribe el aspecto y la ropa a partir de la imagen. Puedes cambiarlos antes de guardarlos.");
        de(DESCRIBE_THE_PICTURE_HELP, "Das prüfende Modell schreibt Aussehen und Kleidung nach dem Bild. Du kannst beides ändern, bevor es gespeichert wird.");
        ko(DESCRIBE_THE_PICTURE_HELP, "확인 모델이 그림을 보고 외모와 옷을 씁니다. 저장하기 전에 고칠 수 있습니다.");
        it(DESCRIBE_THE_PICTURE_HELP, "Il modello di controllo scrive l'aspetto e i vestiti dall'immagine. Puoi modificarli prima di salvarli.");

        ja(DESCRIPTION_FROM_THE_PICTURE, "画像からの説明");
        zh(DESCRIPTION_FROM_THE_PICTURE, "根据图片的描述");
        fr(DESCRIPTION_FROM_THE_PICTURE, "Description d'après l'image");
        es(DESCRIPTION_FROM_THE_PICTURE, "Descripción a partir de la imagen");
        de(DESCRIPTION_FROM_THE_PICTURE, "Beschreibung nach dem Bild");
        ko(DESCRIPTION_FROM_THE_PICTURE, "그림에서 얻은 설명");
        it(DESCRIPTION_FROM_THE_PICTURE, "Descrizione dall'immagine");

        ja(DESCRIPTION_FROM_THE_PICTURE_HELP, "これらのテキストはキャラクターの説明を置き換えます。空欄にすると元のテキストが残ります。");
        zh(DESCRIPTION_FROM_THE_PICTURE_HELP, "这些文本将替换角色的描述。留空则保留原文本。");
        fr(DESCRIPTION_FROM_THE_PICTURE_HELP, "Ces textes remplacent ceux du personnage. Un champ vide laisse son texte tel quel.");
        es(DESCRIPTION_FROM_THE_PICTURE_HELP, "Estos textos sustituyen a los del personaje. Un campo vacío deja su texto como está.");
        de(DESCRIPTION_FROM_THE_PICTURE_HELP, "Diese Texte ersetzen die der Figur. Ein leeres Feld lässt den Text, wie er ist.");
        ko(DESCRIPTION_FROM_THE_PICTURE_HELP, "이 글이 인물의 설명을 대신합니다. 비워 두면 원래 글이 그대로 남습니다.");
        it(DESCRIPTION_FROM_THE_PICTURE_HELP, "Questi testi sostituiscono quelli del personaggio. Un campo vuoto lascia il testo com'è.");

        ja(LOOK_COUNTS_FOR_ALL_OUTFITS, "キャラクターのすべての衣装に共通です");
        zh(LOOK_COUNTS_FOR_ALL_OUTFITS, "适用于该角色的所有服装");
        fr(LOOK_COUNTS_FOR_ALL_OUTFITS, "Vaut pour toutes les tenues du personnage");
        es(LOOK_COUNTS_FOR_ALL_OUTFITS, "Vale para todos los atuendos del personaje");
        de(LOOK_COUNTS_FOR_ALL_OUTFITS, "Gilt für alle Outfits der Figur");
        ko(LOOK_COUNTS_FOR_ALL_OUTFITS, "인물의 모든 의상에 적용됩니다");
        it(LOOK_COUNTS_FOR_ALL_OUTFITS, "Vale per tutti gli abiti del personaggio");

        ja(NOT_IN_THE_PICTURE, "画像になくモデルが選んだもの：%s");
        zh(NOT_IN_THE_PICTURE, "图片中没有、由模型选择：%s");
        fr(NOT_IN_THE_PICTURE, "Absent de l'image, choisi par le modèle : %s");
        es(NOT_IN_THE_PICTURE, "No está en la imagen, lo eligió el modelo: %s");
        de(NOT_IN_THE_PICTURE, "Nicht im Bild, vom Modell gewählt: %s");
        ko(NOT_IN_THE_PICTURE, "그림에 없어 모델이 정한 것: %s");
        it(NOT_IN_THE_PICTURE, "Non è nell'immagine, scelto dal modello: %s");

        ja(LOOKING_AT_THE_PICTURE, "画像の説明を作成中");
        zh(LOOKING_AT_THE_PICTURE, "正在描述图片");
        fr(LOOKING_AT_THE_PICTURE, "Description de l'image");
        es(LOOKING_AT_THE_PICTURE, "Describiendo la imagen");
        de(LOOKING_AT_THE_PICTURE, "Das Bild wird beschrieben");
        ko(LOOKING_AT_THE_PICTURE, "그림 설명 쓰는 중");
        it(LOOKING_AT_THE_PICTURE, "Descrizione dell'immagine");

        ja(LOG_DESCRIBE, "参考画像の説明");
        zh(LOG_DESCRIBE, "参考图片的描述");
        fr(LOG_DESCRIBE, "Description de l'image de référence");
        es(LOG_DESCRIBE, "Descripción de la imagen de referencia");
        de(LOG_DESCRIBE, "Beschreibung der Vorlage");
        ko(LOG_DESCRIBE, "참고 그림 설명");
        it(LOG_DESCRIBE, "Descrizione dell'immagine di riferimento");

        ja(REFINE, "メモを付けて続ける");
        zh(REFINE, "附注继续改进");
        fr(REFINE, "Affiner avec une note");
        es(REFINE, "Refinar con una nota");
        de(REFINE, "Mit Notiz verfeinern");
        ko(REFINE, "메모로 다듬기");
        it(REFINE, "Affina con una nota");

        ja(REFINE_HELP, "モデルへの指示を加えて、画像をもう一度確認し修正します。進行中の作業は停止します。");
        zh(REFINE_HELP, "按你告诉模型的内容再次检查并修正图片。会停止正在进行的工作。");
        fr(REFINE_HELP, "Vérifie et corrige à nouveau l'image, avec ce que tu dis aux modèles. Arrête le travail en cours.");
        es(REFINE_HELP, "Revisa y corrige de nuevo la imagen con lo que digas a los modelos. Detiene el trabajo en curso.");
        de(REFINE_HELP, "Prüft und korrigiert das Bild noch einmal, mit dem, was du den Modellen sagst. Hält die laufende Arbeit an.");
        ko(REFINE_HELP, "모델에 전하는 말과 함께 그림을 다시 확인하고 고칩니다. 진행 중인 작업은 멈춥니다.");
        it(REFINE_HELP, "Controlla e corregge di nuovo l'immagine, con quello che dici ai modelli. Ferma il lavoro in corso.");

        ja(NOTE_FOR_THE_MODELS, "モデルへのメモ");
        zh(NOTE_FOR_THE_MODELS, "给模型的附注");
        fr(NOTE_FOR_THE_MODELS, "Note pour les modèles");
        es(NOTE_FOR_THE_MODELS, "Nota para los modelos");
        de(NOTE_FOR_THE_MODELS, "Notiz für die Modelle");
        ko(NOTE_FOR_THE_MODELS, "모델에게 남길 메모");
        it(NOTE_FOR_THE_MODELS, "Nota per i modelli");

        ja(NOTE_FOR_THE_MODELS_HELP, "まだ違う点や、そのままでよい点を、できれば英語で書いてください。変更するまで、確認と新しい試みのすべてで説明より優先されます。空欄なら作業をそのまま続けます。");
        zh(NOTE_FOR_THE_MODELS_HELP, "写下仍然不对的地方，或可以保持不变的地方，最好用英语。在你更改之前，它在检查和每次新尝试中都优先于描述。不写附注则直接继续。");
        fr(NOTE_FOR_THE_MODELS_HELP, "Ce qui ne va pas encore, ou ce qui peut rester ainsi, de préférence en anglais. Elle compte plus que la description, pour les vérifications et pour chaque nouvel essai, jusqu'à ce que tu la changes. Sans note, le travail continue simplement.");
        es(NOTE_FOR_THE_MODELS_HELP, "Lo que aún está mal, o lo que puede quedarse como está, mejor en inglés. Cuenta más que la descripción, para las revisiones y para cada nuevo intento, hasta que la cambies. Sin nota, el trabajo simplemente continúa.");
        de(NOTE_FOR_THE_MODELS_HELP, "Was noch nicht stimmt, oder was so bleiben darf, am besten auf Englisch. Sie zählt mehr als die Beschreibung, für die Prüfungen und für jeden neuen Versuch, bis du sie änderst. Ohne Notiz geht die Arbeit einfach weiter.");
        ko(NOTE_FOR_THE_MODELS_HELP, "아직 틀린 점이나 그대로 두어도 되는 점을 되도록 영어로 쓰세요. 바꿀 때까지 확인과 모든 새 시도에서 설명보다 우선합니다. 메모가 없으면 작업을 그냥 이어 갑니다.");
        it(NOTE_FOR_THE_MODELS_HELP, "Che cosa non va ancora, o che cosa può restare così, meglio in inglese. Conta più della descrizione, per i controlli e per ogni nuovo tentativo, finché non la cambi. Senza nota il lavoro semplicemente continua.");

        ja(CONTINUE, "続ける");
        zh(CONTINUE, "继续");
        fr(CONTINUE, "Continuer");
        es(CONTINUE, "Continuar");
        de(CONTINUE, "Weiter");
        ko(CONTINUE, "계속");
        it(CONTINUE, "Continua");

        ja(YOUR_NOTE, "あなたのメモ：%s");
        zh(YOUR_NOTE, "你的附注：%s");
        fr(YOUR_NOTE, "Ta note : %s");
        es(YOUR_NOTE, "Tu nota: %s");
        de(YOUR_NOTE, "Deine Notiz: %s");
        ko(YOUR_NOTE, "내 메모: %s");
        it(YOUR_NOTE, "La tua nota: %s");

        ja(TO_MONOCHROME, "モノクロにする");
        zh(TO_MONOCHROME, "转为黑白");
        fr(TO_MONOCHROME, "En monochrome");
        es(TO_MONOCHROME, "A monocromo");
        de(TO_MONOCHROME, "In Schwarz-Weiß umwandeln");
        ko(TO_MONOCHROME, "흑백으로 변환");
        it(TO_MONOCHROME, "In monocromia");

        ja(TO_MONOCHROME_HELP, "この画像から色を取り除きます。描き直しはせず、今の画像は元に戻せます。設定はこの本の次の画像にも使われます。");
        zh(TO_MONOCHROME_HELP, "去掉这张图片的颜色。不会重画，现在的图片可以恢复。设置会保留给本书的下一张图片。");
        fr(TO_MONOCHROME_HELP, "Retire les couleurs de cette image. Rien n'est redessiné, et l'image actuelle peut être rétablie. Les réglages sont gardés pour la prochaine image du livre.");
        es(TO_MONOCHROME_HELP, "Quita los colores de esta imagen. No se dibuja nada de nuevo y la imagen actual se puede recuperar. Los ajustes se guardan para la siguiente imagen del libro.");
        de(TO_MONOCHROME_HELP, "Nimmt die Farben aus diesem Bild. Nichts wird neu gezeichnet, und das jetzige Bild lässt sich zurückholen. Die Einstellungen bleiben für das nächste Bild des Buchs.");
        ko(TO_MONOCHROME_HELP, "이 그림에서 색을 뺍니다. 다시 그리지 않으며 지금 그림은 되돌릴 수 있습니다. 설정은 이 책의 다음 그림에도 쓰입니다.");
        it(TO_MONOCHROME_HELP, "Toglie i colori da questa immagine. Non viene ridisegnato nulla e l'immagine attuale si può ripristinare. Le impostazioni restano per la prossima immagine del libro.");

        ja(MONOCHROME_PREVIEW, "モノクロのプレビュー");
        zh(MONOCHROME_PREVIEW, "黑白预览");
        fr(MONOCHROME_PREVIEW, "Aperçu en monochrome");
        es(MONOCHROME_PREVIEW, "Vista previa en monocromo");
        de(MONOCHROME_PREVIEW, "Vorschau in Schwarz-Weiß");
        ko(MONOCHROME_PREVIEW, "흑백 미리보기");
        it(MONOCHROME_PREVIEW, "Anteprima in monocromia");

        ja(MONOCHROME_LOOK, "仕上がり");
        zh(MONOCHROME_LOOK, "效果");
        fr(MONOCHROME_LOOK, "Rendu");
        es(MONOCHROME_LOOK, "Aspecto");
        de(MONOCHROME_LOOK, "Aussehen");
        ko(MONOCHROME_LOOK, "표현");
        it(MONOCHROME_LOOK, "Aspetto");

        ja(LOOK_GREYS, "すべての灰色");
        zh(LOOK_GREYS, "全部灰阶");
        fr(LOOK_GREYS, "Tous les gris");
        es(LOOK_GREYS, "Todos los grises");
        de(LOOK_GREYS, "Alle Grautöne");
        ko(LOOK_GREYS, "모든 회색");
        it(LOOK_GREYS, "Tutti i grigi");

        ja(LOOK_FLAT, "少ない階調の灰色");
        zh(LOOK_FLAT, "少量平涂灰色");
        fr(LOOK_FLAT, "Quelques gris en aplat");
        es(LOOK_FLAT, "Unos pocos grises planos");
        de(LOOK_FLAT, "Wenige flache Grautöne");
        ko(LOOK_FLAT, "몇 가지 단색 회색");
        it(LOOK_FLAT, "Pochi grigi piatti");

        ja(LOOK_TONES, "スクリーントーン");
        zh(LOOK_TONES, "网点纸");
        fr(LOOK_TONES, "Trame");
        es(LOOK_TONES, "Trama de puntos");
        de(LOOK_TONES, "Rasterfolie");
        ko(LOOK_TONES, "스크린톤");
        it(LOOK_TONES, "Retino");

        ja(LOOK_INK, "白と黒のみ");
        zh(LOOK_INK, "仅黑与白");
        fr(LOOK_INK, "Noir et blanc seulement");
        es(LOOK_INK, "Solo blanco y negro");
        de(LOOK_INK, "Nur Schwarz und Weiß");
        ko(LOOK_INK, "검정과 흰색만");
        it(LOOK_INK, "Solo bianco e nero");

        ja(BRIGHTNESS, "明るさ");
        zh(BRIGHTNESS, "亮度");
        fr(BRIGHTNESS, "Luminosité");
        es(BRIGHTNESS, "Brillo");
        de(BRIGHTNESS, "Helligkeit");
        ko(BRIGHTNESS, "밝기");
        it(BRIGHTNESS, "Luminosità");

        ja(CONTRAST, "コントラスト");
        zh(CONTRAST, "对比度");
        fr(CONTRAST, "Contraste");
        es(CONTRAST, "Contraste");
        de(CONTRAST, "Kontrast");
        ko(CONTRAST, "대비");
        it(CONTRAST, "Contrasto");

        ja(SHADES, "階調の数");
        zh(SHADES, "灰阶数");
        fr(SHADES, "Nuances");
        es(SHADES, "Tonos");
        de(SHADES, "Abstufungen");
        ko(SHADES, "단계 수");
        it(SHADES, "Sfumature");

        ja(DOT_SIZE, "網点の大きさ");
        zh(DOT_SIZE, "网点大小");
        fr(DOT_SIZE, "Taille des points");
        es(DOT_SIZE, "Tamaño de los puntos");
        de(DOT_SIZE, "Größe der Punkte");
        ko(DOT_SIZE, "점 크기");
        it(DOT_SIZE, "Dimensione dei punti");

        ja(CONVERT, "変換");
        zh(CONVERT, "转换");
        fr(CONVERT, "Convertir");
        es(CONVERT, "Convertir");
        de(CONVERT, "Umwandeln");
        ko(CONVERT, "변환");
        it(CONVERT, "Converti");

        ja(PICTURE_CANT_BE_READ, "この画像の形式は変換できません。PNGかJPEGでアップロードしてください。");
        zh(PICTURE_CANT_BE_READ, "此图片的格式无法转换。请以 PNG 或 JPEG 上传。");
        fr(PICTURE_CANT_BE_READ, "Le format de cette image ne peut pas être converti. Envoie-la en PNG ou en JPEG.");
        es(PICTURE_CANT_BE_READ, "El formato de esta imagen no se puede convertir. Súbela como PNG o JPEG.");
        de(PICTURE_CANT_BE_READ, "Das Format dieses Bilds lässt sich nicht umwandeln. Lade es als PNG oder JPEG hoch.");
        ko(PICTURE_CANT_BE_READ, "이 그림의 형식은 변환할 수 없습니다. PNG나 JPEG로 올려 주세요.");
        it(PICTURE_CANT_BE_READ, "Il formato di questa immagine non si può convertire. Caricala come PNG o JPEG.");

        ja(UNDO_THE_LAST_MARK, "最後の塗りを取り消す");
        zh(UNDO_THE_LAST_MARK, "撤销上一笔");
        fr(UNDO_THE_LAST_MARK, "Annuler la dernière marque");
        es(UNDO_THE_LAST_MARK, "Deshacer la última marca");
        de(UNDO_THE_LAST_MARK, "Letzte Markierung rückgängig machen");
        ko(UNDO_THE_LAST_MARK, "마지막 표시 취소");
        it(UNDO_THE_LAST_MARK, "Annulla l’ultimo segno");

        ja(WHAT_IS_TO_BE_THERE, "そこに描くもの");
        zh(WHAT_IS_TO_BE_THERE, "那里应该是什么");
        fr(WHAT_IS_TO_BE_THERE, "Ce qui doit s’y trouver");
        es(WHAT_IS_TO_BE_THERE, "Lo que debe haber ahí");
        de(WHAT_IS_TO_BE_THERE, "Was dort sein soll");
        ko(WHAT_IS_TO_BE_THERE, "그곳에 있어야 할 것");
        it(WHAT_IS_TO_BE_THERE, "Che cosa deve esserci");

        ja(WHAT_IS_TO_BE_THERE_HELP, "例: 彼の手が木の手すりに置かれている。今ある場所と、描きたい場所の両方を塗ってください。");
        zh(WHAT_IS_TO_BE_THERE_HELP, "例如：他的手放在木栏杆上。请同时标记它现在的位置和应在的位置。");
        fr(WHAT_IS_TO_BE_THERE_HELP, "Par exemple : sa main est posée sur la rambarde en bois. Marquez l’endroit où elle est et celui où elle doit être.");
        es(WHAT_IS_TO_BE_THERE_HELP, "Por ejemplo: su mano descansa en la barandilla de madera. Marca tanto el lugar donde está ahora como el lugar donde debe estar.");
        de(WHAT_IS_TO_BE_THERE_HELP, "Zum Beispiel: Seine Hand liegt auf dem Holzgeländer. Markiere die Stelle, an der sie jetzt ist, und die, an der sie sein soll.");
        ko(WHAT_IS_TO_BE_THERE_HELP, "예: 그의 손이 나무 난간 위에 놓여 있다. 지금 있는 곳과 있어야 할 곳을 모두 표시하세요.");
        it(WHAT_IS_TO_BE_THERE_HELP, "Per esempio: la sua mano è appoggiata sulla ringhiera di legno. Segna sia il punto in cui si trova ora sia quello in cui deve stare.");

        ja(MARK_A_PART_FIRST, "先に画像の一部を塗ってください。");
        zh(MARK_A_PART_FIRST, "请先标记图片的一部分。");
        fr(MARK_A_PART_FIRST, "Marquez d’abord une partie de l’image.");
        es(MARK_A_PART_FIRST, "Marca primero una parte de la imagen.");
        de(MARK_A_PART_FIRST, "Markiere zuerst einen Teil des Bildes.");
        ko(MARK_A_PART_FIRST, "먼저 그림의 일부를 표시하세요.");
        it(MARK_A_PART_FIRST, "Segna prima una parte dell’immagine.");

        ja(POSES, "ポーズ");
        zh(POSES, "姿势");
        fr(POSES, "Poses");
        es(POSES, "Poses");
        de(POSES, "Posen");
        ko(POSES, "포즈");
        it(POSES, "Pose");

        ja(POSES_TOOLTIP, "キャラクターを棒人間で配置すると、それに合わせてコマが描かれます");
        zh(POSES_TOOLTIP, "用火柴人摆放角色，画格会照此绘制");
        fr(POSES_TOOLTIP, "Placez les personnages sous forme de bonshommes bâtons ; la case est dessinée d’après eux");
        es(POSES_TOOLTIP, "Coloca a los personajes como monigotes; la viñeta se dibuja según ellos");
        de(POSES_TOOLTIP, "Platziere die Figuren als Strichmännchen; das Panel wird danach gezeichnet");
        ko(POSES_TOOLTIP, "캐릭터를 막대 인간으로 배치하면 컷이 그에 맞춰 그려집니다");
        it(POSES_TOOLTIP, "Disponi i personaggi come omini stilizzati; la vignetta viene disegnata in base a loro");

        ja(POSES_HELP, "関節をドラッグしてください。首を動かすと全体が、ひじやひざを動かすとその先も一緒に動きます。枠の外にある部分は絵では切れます。薄い色の腕と脚が左です。");
        zh(POSES_HELP, "拖动关节。拖动脖子会移动整个人物，拖动手肘或膝盖会带动其后的部分。框外的部分在画面中会被裁掉。颜色较浅的手臂和腿是左侧的。");
        fr(POSES_HELP, "Faites glisser les articulations. Le cou déplace toute la figure, un coude ou un genou entraîne ce qui y est attaché. Ce qui sort du cadre est coupé dans l’image. Le bras et la jambe plus pâles sont ceux de gauche.");
        es(POSES_HELP, "Arrastra las articulaciones. El cuello mueve toda la figura; un codo o una rodilla arrastra lo que cuelga de él. Lo que queda fuera del marco se corta en la imagen. El brazo y la pierna más tenues son los izquierdos.");
        de(POSES_HELP, "Ziehe die Gelenke. Der Hals bewegt die ganze Figur, ein Ellbogen oder ein Knie nimmt mit, was daran hängt. Was außerhalb des Rahmens liegt, ist im Bild abgeschnitten. Der blassere Arm und das blassere Bein sind die linken.");
        ko(POSES_HELP, "관절을 끌어 옮기세요. 목은 인물 전체를 움직이고, 팔꿈치나 무릎은 그 아래 부분도 함께 움직입니다. 틀 밖에 있는 부분은 그림에서 잘립니다. 더 흐린 팔과 다리가 왼쪽입니다.");
        it(POSES_HELP, "Trascina le articolazioni. Il collo sposta tutta la figura, un gomito o un ginocchio porta con sé ciò che vi è attaccato. Ciò che sta fuori dalla cornice viene tagliato nell’immagine. Il braccio e la gamba più chiari sono quelli sinistri.");

        ja(SUGGEST_POSES, "ポーズを提案");
        zh(SUGGEST_POSES, "建议姿势");
        fr(SUGGEST_POSES, "Proposer des poses");
        es(SUGGEST_POSES, "Sugerir poses");
        de(SUGGEST_POSES, "Posen vorschlagen");
        ko(SUGGEST_POSES, "포즈 제안");
        it(SUGGEST_POSES, "Suggerisci pose");

        ja(SUGGEST_POSES_HELP, "計画モデルがコマの指示に合わせて配置します。今の配置は置き換えられます");
        zh(SUGGEST_POSES_HELP, "规划模型按画格的说明摆放人物；这里现有的人物会被替换");
        fr(SUGGEST_POSES_HELP, "Le modèle de planification place les figures selon la consigne de la case ; celles d’ici sont remplacées");
        es(SUGGEST_POSES_HELP, "El modelo de planificación coloca las figuras según el encargo de la viñeta; las actuales se sustituyen");
        de(SUGGEST_POSES_HELP, "Das Planungsmodell platziert die Figuren nach dem Auftrag des Panels; die Figuren hier werden ersetzt");
        ko(SUGGEST_POSES_HELP, "계획 모델이 컷의 지시에 맞춰 인물을 배치합니다. 지금의 인물은 교체됩니다");
        it(SUGGEST_POSES_HELP, "Il modello di pianificazione dispone le figure secondo l’ordine della vignetta; quelle presenti vengono sostituite");

        ja(LOOKING_FOR_POSES, "ポーズを考えています…");
        zh(LOOKING_FOR_POSES, "正在构思姿势…");
        fr(LOOKING_FOR_POSES, "Recherche de poses…");
        es(LOOKING_FOR_POSES, "Buscando poses…");
        de(LOOKING_FOR_POSES, "Posen werden gesucht …");
        ko(LOOKING_FOR_POSES, "포즈를 찾는 중…");
        it(LOOKING_FOR_POSES, "Ricerca delle pose…");

        ja(WITHOUT_POSES, "ポーズなし");
        zh(WITHOUT_POSES, "不使用姿势");
        fr(WITHOUT_POSES, "Sans poses");
        es(WITHOUT_POSES, "Sin poses");
        de(WITHOUT_POSES, "Ohne Posen");
        ko(WITHOUT_POSES, "포즈 없이");
        it(WITHOUT_POSES, "Senza pose");

        ja(SAVE_AND_DRAW, "保存して描く");
        zh(SAVE_AND_DRAW, "保存并绘制");
        fr(SAVE_AND_DRAW, "Enregistrer et dessiner");
        es(SAVE_AND_DRAW, "Guardar y dibujar");
        de(SAVE_AND_DRAW, "Speichern und zeichnen");
        ko(SAVE_AND_DRAW, "저장하고 그리기");
        it(SAVE_AND_DRAW, "Salva e disegna");

        ja(ADD_A_FIGURE, "人物を追加");
        zh(ADD_A_FIGURE, "添加人物");
        fr(ADD_A_FIGURE, "Ajouter une figure");
        es(ADD_A_FIGURE, "Añadir una figura");
        de(ADD_A_FIGURE, "Figur hinzufügen");
        ko(ADD_A_FIGURE, "인물 추가");
        it(ADD_A_FIGURE, "Aggiungi una figura");

        ja(START_FROM_A_POSTURE, "姿勢から始める");
        zh(START_FROM_A_POSTURE, "从某个姿态开始");
        fr(START_FROM_A_POSTURE, "Partir d’une posture");
        es(START_FROM_A_POSTURE, "Partir de una postura");
        de(START_FROM_A_POSTURE, "Von einer Haltung ausgehen");
        ko(START_FROM_A_POSTURE, "자세에서 시작");
        it(START_FROM_A_POSTURE, "Parti da una postura");

        ja(LOOKS_TO, "顔の向き");
        zh(LOOKS_TO, "朝向");
        fr(LOOKS_TO, "Regarde vers");
        es(LOOKS_TO, "Mira hacia");
        de(LOOKS_TO, "Blickt nach");
        ko(LOOKS_TO, "바라보는 방향");
        it(LOOKS_TO, "Guarda verso");

        ja(LARGER, "大きく");
        zh(LARGER, "放大");
        fr(LARGER, "Plus grand");
        es(LARGER, "Más grande");
        de(LARGER, "Größer");
        ko(LARGER, "크게");
        it(LARGER, "Più grande");

        ja(SMALLER, "小さく");
        zh(SMALLER, "缩小");
        fr(SMALLER, "Plus petit");
        es(SMALLER, "Más pequeño");
        de(SMALLER, "Kleiner");
        ko(SMALLER, "작게");
        it(SMALLER, "Più piccolo");

        ja(TURN_TO_THE_OTHER_SIDE, "反対向きにする");
        zh(TURN_TO_THE_OTHER_SIDE, "转向另一侧");
        fr(TURN_TO_THE_OTHER_SIDE, "Tourner de l’autre côté");
        es(TURN_TO_THE_OTHER_SIDE, "Girar hacia el otro lado");
        de(TURN_TO_THE_OTHER_SIDE, "Zur anderen Seite drehen");
        ko(TURN_TO_THE_OTHER_SIDE, "반대쪽으로 돌리기");
        it(TURN_TO_THE_OTHER_SIDE, "Gira dall’altro lato");

        ja(REMOVE_THE_FIGURE, "人物を外す");
        zh(REMOVE_THE_FIGURE, "移除人物");
        fr(REMOVE_THE_FIGURE, "Retirer la figure");
        es(REMOVE_THE_FIGURE, "Quitar la figura");
        de(REMOVE_THE_FIGURE, "Figur entfernen");
        ko(REMOVE_THE_FIGURE, "인물 제거");
        it(REMOVE_THE_FIGURE, "Rimuovi la figura");

        ja(POSTURE_STANDING, "立っている");
        zh(POSTURE_STANDING, "站立");
        fr(POSTURE_STANDING, "Debout");
        es(POSTURE_STANDING, "De pie");
        de(POSTURE_STANDING, "Stehend");
        ko(POSTURE_STANDING, "서 있음");
        it(POSTURE_STANDING, "In piedi");

        ja(POSTURE_WALKING, "歩いている");
        zh(POSTURE_WALKING, "行走");
        fr(POSTURE_WALKING, "En marche");
        es(POSTURE_WALKING, "Caminando");
        de(POSTURE_WALKING, "Gehend");
        ko(POSTURE_WALKING, "걷는 중");
        it(POSTURE_WALKING, "Che cammina");

        ja(POSTURE_SITTING, "座っている");
        zh(POSTURE_SITTING, "坐着");
        fr(POSTURE_SITTING, "Assis");
        es(POSTURE_SITTING, "Sentado");
        de(POSTURE_SITTING, "Sitzend");
        ko(POSTURE_SITTING, "앉아 있음");
        it(POSTURE_SITTING, "Seduto");

        ja(POSTURE_KNEELING, "ひざまずいている");
        zh(POSTURE_KNEELING, "跪着");
        fr(POSTURE_KNEELING, "À genoux");
        es(POSTURE_KNEELING, "De rodillas");
        de(POSTURE_KNEELING, "Kniend");
        ko(POSTURE_KNEELING, "무릎 꿇음");
        it(POSTURE_KNEELING, "In ginocchio");

        ja(POSTURE_CROUCHING, "しゃがんでいる");
        zh(POSTURE_CROUCHING, "蹲着");
        fr(POSTURE_CROUCHING, "Accroupi");
        es(POSTURE_CROUCHING, "En cuclillas");
        de(POSTURE_CROUCHING, "Hockend");
        ko(POSTURE_CROUCHING, "쪼그려 앉음");
        it(POSTURE_CROUCHING, "Accovacciato");

        ja(POSTURE_LYING, "横になっている");
        zh(POSTURE_LYING, "躺着");
        fr(POSTURE_LYING, "Allongé");
        es(POSTURE_LYING, "Tumbado");
        de(POSTURE_LYING, "Liegend");
        ko(POSTURE_LYING, "누워 있음");
        it(POSTURE_LYING, "Sdraiato");

        ja(FACING_FRONT, "正面");
        zh(FACING_FRONT, "面向观者");
        fr(FACING_FRONT, "Vers le spectateur");
        es(FACING_FRONT, "Al espectador");
        de(FACING_FRONT, "Zum Betrachter");
        ko(FACING_FRONT, "정면");
        it(FACING_FRONT, "Verso chi guarda");

        ja(FACING_FRONT_LEFT, "左前");
        zh(FACING_FRONT_LEFT, "左前方");
        fr(FACING_FRONT_LEFT, "Vers l’avant gauche");
        es(FACING_FRONT_LEFT, "Al frente a la izquierda");
        de(FACING_FRONT_LEFT, "Nach vorne links");
        ko(FACING_FRONT_LEFT, "왼쪽 앞");
        it(FACING_FRONT_LEFT, "Avanti a sinistra");

        ja(FACING_LEFT, "左");
        zh(FACING_LEFT, "左侧");
        fr(FACING_LEFT, "Vers la gauche");
        es(FACING_LEFT, "A la izquierda");
        de(FACING_LEFT, "Nach links");
        ko(FACING_LEFT, "왼쪽");
        it(FACING_LEFT, "A sinistra");

        ja(FACING_BACK_LEFT, "左奥");
        zh(FACING_BACK_LEFT, "左后方");
        fr(FACING_BACK_LEFT, "Vers l’arrière gauche");
        es(FACING_BACK_LEFT, "Al fondo a la izquierda");
        de(FACING_BACK_LEFT, "Nach hinten links");
        ko(FACING_BACK_LEFT, "왼쪽 뒤");
        it(FACING_BACK_LEFT, "Indietro a sinistra");

        ja(FACING_BACK, "後ろ向き");
        zh(FACING_BACK, "背对观者");
        fr(FACING_BACK, "Dos au spectateur");
        es(FACING_BACK, "De espaldas");
        de(FACING_BACK, "Vom Betrachter weg");
        ko(FACING_BACK, "뒤쪽");
        it(FACING_BACK, "Di spalle");

        ja(FACING_BACK_RIGHT, "右奥");
        zh(FACING_BACK_RIGHT, "右后方");
        fr(FACING_BACK_RIGHT, "Vers l’arrière droit");
        es(FACING_BACK_RIGHT, "Al fondo a la derecha");
        de(FACING_BACK_RIGHT, "Nach hinten rechts");
        ko(FACING_BACK_RIGHT, "오른쪽 뒤");
        it(FACING_BACK_RIGHT, "Indietro a destra");

        ja(FACING_RIGHT, "右");
        zh(FACING_RIGHT, "右侧");
        fr(FACING_RIGHT, "Vers la droite");
        es(FACING_RIGHT, "A la derecha");
        de(FACING_RIGHT, "Nach rechts");
        ko(FACING_RIGHT, "오른쪽");
        it(FACING_RIGHT, "A destra");

        ja(FACING_FRONT_RIGHT, "右前");
        zh(FACING_FRONT_RIGHT, "右前方");
        fr(FACING_FRONT_RIGHT, "Vers l’avant droit");
        es(FACING_FRONT_RIGHT, "Al frente a la derecha");
        de(FACING_FRONT_RIGHT, "Nach vorne rechts");
        ko(FACING_FRONT_RIGHT, "오른쪽 앞");
        it(FACING_FRONT_RIGHT, "Avanti a destra");

        ja(POSES_WHERE_NEEDED, "必要なコマで棒人間を使う");
        zh(POSES_WHERE_NEEDED, "在需要的地方使用火柴人");
        fr(POSES_WHERE_NEEDED, "Bonshommes bâtons là où il en faut");
        es(POSES_WHERE_NEEDED, "Monigotes donde hagan falta");
        de(POSES_WHERE_NEEDED, "Strichmännchen, wo sie nötig sind");
        ko(POSES_WHERE_NEEDED, "필요한 곳에 막대 인간 사용");
        it(POSES_WHERE_NEEDED, "Omini stilizzati dove servono");

        ja(POSES_WHERE_NEEDED_HELP, "両手で手すりを握るなど、言葉では足りないコマと、ポーズを間違えて描かれたコマで、計画モデルがキャラクターを配置します");
        zh(POSES_WHERE_NEEDED_HELP, "在文字不够用的画格（例如双手扶着栏杆）以及姿势画错的画格中，由规划模型摆放角色");
        fr(POSES_WHERE_NEEDED_HELP, "Le modèle de planification place les personnages d’une case là où les mots ne suffisent pas, par exemple les deux mains sur une rambarde, et d’une case dessinée avec une mauvaise pose");
        es(POSES_WHERE_NEEDED_HELP, "El modelo de planificación coloca a los personajes de una viñeta donde las palabras no bastan, por ejemplo con ambas manos en una barandilla, y los de una viñeta dibujada con una pose equivocada");
        de(POSES_WHERE_NEEDED_HELP, "Das Planungsmodell platziert die Figuren eines Panels, wo Worte nicht reichen, etwa beide Hände auf einem Geländer, und die eines Panels, das mit einer falschen Pose gezeichnet wurde");
        ko(POSES_WHERE_NEEDED_HELP, "양손으로 난간을 잡는 것처럼 말로는 부족한 컷과 포즈가 잘못 그려진 컷에서 계획 모델이 캐릭터를 배치합니다");
        it(POSES_WHERE_NEEDED_HELP, "Il modello di pianificazione dispone i personaggi di una vignetta dove le parole non bastano, per esempio con entrambe le mani su una ringhiera, e quelli di una vignetta disegnata con una posa sbagliata");
    }
}
