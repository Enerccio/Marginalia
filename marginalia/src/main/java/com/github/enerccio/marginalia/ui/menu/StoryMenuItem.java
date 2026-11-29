package com.github.enerccio.marginalia.ui.menu;

import com.github.enerccio.llm.commons.loc.Localization;
import com.github.enerccio.llm.commons.loc.LocalizationKey;
import com.github.enerccio.llm.commons.ui.menu.MenuItemDefinition;
import com.github.enerccio.marginalia.ui.dialogs.story.StoryCard;
import com.github.enerccio.marginalia.ui.dialogs.story.StoryEditor;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * The definition of an item of one of the menus of the story editor (see {@link MenuKind}), registered in the
 * {@link StoryMenuRegistry}; the builder methods (when it is shown, its icon, its group, its key...) are the platform's
 * {@link MenuItemDefinition}.
 * <p>
 * The callbacks take the story editor ({@link StoryEditor}: the desktop or the phone story tab) and, for the menus of a part, the
 * card of the part ({@link StoryCard}, null in the settings menu).
 */
public final class StoryMenuItem extends MenuItemDefinition<MenuKind, StoryEditor, StoryCard, StoryMenuItem> {

    private StoryMenuItem(String key, MenuKind kind, Function<Localization, String> label,
                          Consumer<StoryEditor> toolsAction, BiConsumer<StoryEditor, StoryCard> cardAction) {
        super(key, kind, label, toolsAction, cardAction);
    }

    @Override
    protected StoryMenuItem self() {
        return this;
    }

    /**
     * An item of the settings menu of the story.
     *
     * @param key    identifies the item, a plugin prefixes it with its name
     * @param action does what the item says, null for an item that only holds a sub menu
     */
    public static StoryMenuItem tools(String key, Function<Localization, String> label, Consumer<StoryEditor> action) {
        return new StoryMenuItem(key, MenuKind.TOOLS, label, action, null);
    }

    public static StoryMenuItem tools(String key, LocalizationKey label, Consumer<StoryEditor> action) {
        return tools(key, loc -> loc.getValue(label), action);
    }

    /**
     * An item whose text is the last name of the path, not translated: {@code "Whatever/Is/Plugin"} is the item Plugin in the group Is
     * of the group Whatever (see {@link #path}); a slash in a name is written {@code \/}. For an extension that has no translations;
     * the application and the extensions that translate their texts give the group in {@link #path} and the text as a label.
     */
    public static StoryMenuItem tools(String key, String name, Consumer<StoryEditor> action) {
        String[] split = splitName(key, name);
        return tools(key, loc -> split[0], action).path(split[1]);
    }

    /**
     * An item of the menu of a part.
     *
     * @param action does what the item says, null for an item that only holds a sub menu
     */
    public static StoryMenuItem card(String key, Function<Localization, String> label, BiConsumer<StoryEditor, StoryCard> action) {
        return new StoryMenuItem(key, MenuKind.CARD, label, null, action);
    }

    public static StoryMenuItem card(String key, LocalizationKey label, BiConsumer<StoryEditor, StoryCard> action) {
        return card(key, loc -> loc.getValue(label), action);
    }

    /**
     * An item of the menu of a part whose text is the last name of the path, see {@link #tools(String, String, Consumer)}.
     */
    public static StoryMenuItem card(String key, String name, BiConsumer<StoryEditor, StoryCard> action) {
        String[] split = splitName(key, name);
        return card(key, loc -> split[0], action).path(split[1]);
    }

    /**
     * An item of the menu of the text of a part (right click).
     */
    public static StoryMenuItem text(String key, Function<Localization, String> label, BiConsumer<StoryEditor, StoryCard> action) {
        return new StoryMenuItem(key, MenuKind.TEXT, label, null, action);
    }

    public static StoryMenuItem text(String key, LocalizationKey label, BiConsumer<StoryEditor, StoryCard> action) {
        return text(key, loc -> loc.getValue(label), action);
    }

    /**
     * An item of the menu of the text whose text is the last name of the path, see {@link #tools(String, String, Consumer)}.
     */
    public static StoryMenuItem text(String key, String name, BiConsumer<StoryEditor, StoryCard> action) {
        String[] split = splitName(key, name);
        return text(key, loc -> split[0], action).path(split[1]);
    }
}
