package com.github.enerccio.marginalia.ui.shortcuts;

import com.github.enerccio.llm.commons.loc.L;
import com.github.enerccio.llm.commons.ui.shortcuts.ShortcutAction;
import com.github.enerccio.llm.commons.ui.shortcuts.ShortcutActions;
import com.github.enerccio.llm.commons.ui.shortcuts.ShortcutRegistry;
import com.github.enerccio.marginalia.loc.M_L;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

/**
 * Marginalia's actions that can be bound to a key (the ids are the keys of the key bindings): the editor of a book and
 * the Organise window. {@link #install()} registers them with the platform's {@link ShortcutRegistry} when the Spring
 * context starts (the bean's init method); the ones of the menu items are added by the menu registry.
 */
public final class MarginaliaShortcuts {

    /** Opens the new turn popover of the editor. */
    public static final String STORY_NEW_TURN = "story.newTurn";

    /** Generates from the new turn popover (while it is open). */
    public static final String STORY_GENERATE = "story.generate";

    /** Stops the generation that runs. */
    public static final String STORY_STOP = "story.stop";

    /** Generates another version of the last part. */
    public static final String STORY_SWIPE = "story.swipe";

    /** Generates the last part again. */
    public static final String STORY_REGENERATE = "story.regenerate";

    /** Opens the editor of the item that is selected, else the most visible one. */
    public static final String STORY_EDIT = "story.edit";

    /** Saves the item that is being edited (works while the cursor is in its editor). */
    public static final String STORY_SAVE_EDIT = "story.saveEdit";

    /** Puts the cursor into the command bar of the editor. */
    public static final String STORY_COMMAND_BAR = "story.commandBar";

    /** Opens the outline and puts the cursor into the search of the branch. */
    public static final String STORY_SEARCH = "story.search";

    /** Makes a note about the text selected in a part. */
    public static final String STORY_ANNOTATE_SELECTION = "story.annotateSelection";

    /** Opens the search and replace of the open document. */
    public static final String STORY_SEARCH_REPLACE = "story.searchReplace";

    /** Copies what is marked in the active pane of the Organise window into the other pane. */
    public static final String ORGANISE_COPY = "organise.copy";

    /** Moves what is marked in the active pane of the Organise window into the other pane. */
    public static final String ORGANISE_MOVE = "organise.move";

    /** Changes the active pane of the Organise window, like Left / Right do. */
    public static final String ORGANISE_SWITCH_PANE = "organise.switchPane";

    /** Makes a folder in the folder of the active pane of the Organise window. */
    public static final String ORGANISE_NEW_FOLDER = "organise.newFolder";

    /** Renames the folder or item under the cursor of the Organise window. */
    public static final String ORGANISE_RENAME = "organise.rename";

    /** Deletes the folder or item under the cursor of the Organise window. */
    public static final String ORGANISE_DELETE = "organise.delete";

    /** Opens the settings of the folder under the cursor of the Organise window. */
    public static final String ORGANISE_FOLDER_SETTINGS = "organise.folderSettings";

    /** Opens the mass change of the model and protocol for the marked items of the Organise window (or the folder of the active pane). */
    public static final String ORGANISE_MODEL_PROTOCOL = "organise.modelProtocol";

    /** Opens the mass change of the language for the marked items of the Organise window (or the folder of the active pane). */
    public static final String ORGANISE_LANGUAGE = "organise.language";

    /** Opens the mass rename of the marked items of the Organise window (or the items of the folder of the active pane). */
    public static final String ORGANISE_MASS_RENAME = "organise.massRename";

    /** Opens the tagging of the marked items of the Organise window (or the items of the folder of the active pane). */
    public static final String ORGANISE_TAG_BOOKS = "organise.tagBooks";

    /** Opens the advanced search in the folder of the active pane of the Organise window. */
    public static final String ORGANISE_SEARCH = "organise.search";

    /** Closes the Organise window and shows the folder of its active pane in the list of items. */
    public static final String ORGANISE_SHOW_IN_LIST = "organise.showInList";

    /** Registers the actions with their default keys. */
    public void install() {
        register();
    }

    /** Registers the actions with their default keys (again: an action with the same id is replaced). */
    public static void register() {
        // the tabs of the dock (the platform's) stay after the editor's actions in the key bindings table
        List<ShortcutAction> dock = Stream.of(ShortcutActions.DOCK_NEXT_TAB, ShortcutActions.DOCK_PREVIOUS_TAB)
                .map(ShortcutRegistry::get).filter(Objects::nonNull).toList();
        dock.forEach(action -> ShortcutRegistry.unregister(action.getId()));
        ShortcutRegistry.register(new ShortcutAction(STORY_NEW_TURN, loc -> loc.getValue(M_L.LABEL_OPEN_NEW_TURN_FORM), "+", null));
        ShortcutRegistry.register(new ShortcutAction(STORY_GENERATE, loc -> loc.getValue(M_L.LABEL_GENERATE_FROM_NEW_TURN_FORM), "Ctrl+Enter", null));
        ShortcutRegistry.register(new ShortcutAction(STORY_STOP, loc -> loc.getValue(L.LABEL_STOP), "Ctrl+.", null));
        ShortcutRegistry.register(new ShortcutAction(STORY_SAVE_EDIT, loc -> loc.getValue(M_L.LABEL_SAVE_EDITED_PART), "Ctrl+s", null));
        ShortcutRegistry.register(new ShortcutAction(STORY_COMMAND_BAR, loc -> loc.getValue(L.LABEL_FOCUS_COMMAND_BAR), "/", null));
        ShortcutRegistry.register(new ShortcutAction(STORY_SEARCH, loc -> loc.getValue(M_L.LABEL_SEARCH_THIS_BRANCH), "Ctrl+Shift+f", null));
        // no function keys (a Mac keeps them for the media keys, the browsers for themselves: F5 reloads, F7 is caret browsing) and no Alt
        // with a letter (it types a character on a Mac): plain keys, which the Organise window gets only while no input has the focus
        ShortcutRegistry.register(new ShortcutAction(ORGANISE_COPY, loc -> loc.getValue(L.LABEL_ORGANISE) + ": " + loc.getValue(L.LABEL_COPY), "c", null));
        ShortcutRegistry.register(new ShortcutAction(ORGANISE_MOVE, loc -> loc.getValue(L.LABEL_ORGANISE) + ": " + loc.getValue(L.LABEL_MOVE), "m", null));
        ShortcutRegistry.register(new ShortcutAction(ORGANISE_SWITCH_PANE, loc -> loc.getValue(L.LABEL_ORGANISE) + ": " + loc.getValue(L.LABEL_SWITCH_PANE), "Tab", null));
        // plain r is the regeneration of a turn
        ShortcutRegistry.register(new ShortcutAction(ORGANISE_NEW_FOLDER, loc -> loc.getValue(L.LABEL_ORGANISE) + ": " + loc.getValue(L.LABEL_NEW_FOLDER), "n", null));
        ShortcutRegistry.register(new ShortcutAction(ORGANISE_RENAME, loc -> loc.getValue(L.LABEL_ORGANISE) + ": " + loc.getValue(L.LABEL_RENAME), "Shift+r", null));
        ShortcutRegistry.register(new ShortcutAction(ORGANISE_DELETE, loc -> loc.getValue(L.LABEL_ORGANISE) + ": " + loc.getValue(L.LABEL_DELETE), "Delete", null));
        ShortcutRegistry.register(new ShortcutAction(ORGANISE_FOLDER_SETTINGS, loc -> loc.getValue(L.LABEL_ORGANISE) + ": " + loc.getValue(L.LABEL_FOLDER_SETTINGS), "i", null));
        ShortcutRegistry.register(new ShortcutAction(ORGANISE_MODEL_PROTOCOL, loc -> loc.getValue(L.LABEL_ORGANISE) + ": " + loc.getValue(L.LABEL_MASS_CHANGE_MODEL_PROTOCOL), "p", null));
        ShortcutRegistry.register(new ShortcutAction(ORGANISE_LANGUAGE, loc -> loc.getValue(L.LABEL_ORGANISE) + ": " + loc.getValue(L.LABEL_MASS_CHANGE_LANGUAGE), "l", null));
        ShortcutRegistry.register(new ShortcutAction(ORGANISE_MASS_RENAME, loc -> loc.getValue(L.LABEL_ORGANISE) + ": " + loc.getValue(L.LABEL_MASS_RENAME), "Shift+n", null));
        ShortcutRegistry.register(new ShortcutAction(ORGANISE_TAG_BOOKS, loc -> loc.getValue(L.LABEL_ORGANISE) + ": " + loc.getValue(M_L.LABEL_TAG_BOOKS), "t", null));
        ShortcutRegistry.register(new ShortcutAction(ORGANISE_SEARCH, loc -> loc.getValue(L.LABEL_ORGANISE) + ": " + loc.getValue(L.LABEL_ADVANCED_SEARCH), "f", null));
        ShortcutRegistry.register(new ShortcutAction(ORGANISE_SHOW_IN_LIST, loc -> loc.getValue(L.LABEL_ORGANISE) + ": " + loc.getValue(L.LABEL_SHOW_FOLDER_IN_LIST), "o", null));
        dock.forEach(ShortcutRegistry::register);
    }
}
