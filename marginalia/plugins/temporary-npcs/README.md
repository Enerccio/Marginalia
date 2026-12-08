# Temporary NPCs

Minor characters for the next scenes, written down as a name and a text like small lore entries, and checked per book to go
into the prompt of its turns - no keywords, no activation rules.

## Usage

The story view gets a *Temporary NPCs* tab in its left sidebar (the drawer on a phone) with every NPC the book sees: those of
the user (*All my books*), of each folder above the book and of the book. Each row has a check box: checked NPCs go into the
prompt of the book's turns until they are unchecked. The tab has a search (every word in the name or the text), *Add*, *Edit*,
*Delete*, *Move to* (another level; the NPC keeps its id, so it stays checked) and *Uncheck all*, and shows the number of
checked NPCs with an estimate of their tokens.

*Insertion* (per book) says where the checked NPCs go:

- *With the lore* (default): appended to the activated lorebook entries in `AFTER_PROCESS_LOREBOOK`
  (`PrePromptData.backgroundLore`, its tokens counted again), so they are part of `{{backgroundLore}}`,
- *Before the instructions of the turn*: put in front of `PrePromptData.userPromptProcessed`, like a lore entry inserted
  *Before User Prompt*,
- *Only where a template has `{{temporary-npcs}}`*: nothing is inserted.

Each NPC is rendered as `### Name`, a new line and its text; NPCs are separated by a blank line (`NpcText.render`).

## The template value

The plugin registers `{{temporary-npcs}}` with the application's `TemplatePropertyRegistry`: every template of a book (master
template, user prompt, lore entries, summary prompts) can print the checked NPCs, whatever the insertion. The template editors
know the name (no *Unknown names* warning) and list it in their hints.

## The Lore Generator

When the [Lore Generator](../lore-generator/README.md) is loaded, the NPC dialog has *Write with the Lore Generator*. It opens
the window of the Lore Generator for the NPC (`LoreGeneratorExtension.openGenerator(book, name, text, onText)`): the whole lore of
the book, the saved generation prompts, the tools, the model choice, the generation and the compaction as for a lore entry, with
*Use the text* in place of *Copy to Lore Entry*. That hands the compacted text back and closes the window; the dialog puts it into
the text field (nothing is saved until *Save*). `LoreGeneratorBridge` finds the Lore Generator among
`OsgiService.getLoadedExtensions()` by the name of its class at every call and calls the method by reflection, so neither bundle
imports the other. A book without a lorebook gets a warning instead.

## Storage

Under the key `com.github.enerccio.marginalia.extensions.temporarynpcs` in the attributes of each level:

- the user settings (`UserSetting`) and every folder: `NpcRegistry` (`npcs`: id, name, text),
- the book: `BookNpcs` (its own `npcs`, `included` - the ids of the checked NPCs of any level - and `insertion`).

So each level goes into its own backups. Deleting a shared NPC removes it for every book; the checks of the other books that
named it stay unused.
