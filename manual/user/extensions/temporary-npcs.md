---
label: Temporary NPCs
order: 30
---

# Temporary NPCs

Minor characters for the next scenes - an innkeeper, a guard, the captain of a ship - written down as a name and a text,
like small lorebook entries. You check the ones the model should know about now; checked NPCs go into the prompt of every
turn of the book until you uncheck them, without lorebook keywords or activation rules.

## The Temporary NPCs tab

The left sidebar of the [story editor](../books/story-editor.md) gets a **Temporary NPCs** tab (in the drawer of the story
on a phone). It lists every NPC the book can use:

- the NPCs of **all my books**, shared by every book you write,
- the NPCs of each **folder** the book is in (and of the folders above it), shared by the books of that folder,
- the NPCs of **this book**.

Each row shows the name, the beginning of the text and where the NPC is kept. The check box in front of it puts the NPC
into the prompt of this book's turns. The check is kept per book: an NPC of all my books can be checked in one book and not
in another.

| Control | |
|---|---|
| **Insertion** | Where the checked NPCs go into the prompt, see [below](#where-they-go). Kept per book. |
| **Search** | Shows only the NPCs whose name or text contains every word you type. |
| **Add** | A new NPC. Choose where it is kept (**Kept for**), give it a name and a text. |
| **Edit** | Changes the selected NPC (or double-click it). Changing **Kept for** moves it to that level. |
| **Delete** | Deletes the selected NPC. An NPC of all my books or of a folder is gone for the other books too. |
| **Move to** | Moves the selected NPC to all my books, to one of the book's folders or to this book. It stays checked. |
| **Uncheck all** | Takes all the NPCs out of the prompt of this book. |

Under **Insertion** the tab shows how many NPCs are checked and about how many tokens they take.

## Writing an NPC with the Lore Generator

When the [Lore Generator](lore-generator.md) is installed, the NPC dialog has a **Write with the Lore Generator** button. It
opens the Lore Generator window for the NPC, with everything it has for a lore entry: your saved generation prompts, the
tools, the model, the generation and the compaction. The model reads all the lore of the book. **Use the text** at the bottom
of the window puts the compacted text into the **Text** of the NPC and closes the window; **Save** the NPC to keep it. The
book needs a lorebook for this.

## Where they go

The checked NPCs are written one after another, each as its name on a line of its own (`### Name`) followed by its text.

| Insertion | |
|---|---|
| **With the lore** | Added after the activated lorebook entries, so they are part of {%{`{{backgroundLore}}`}%} of the master template. The default. |
| **Before the instructions of the turn** | Put in front of the user prompt, like a lorebook entry inserted *Before User Prompt*. |
| **Only where a template has {%{`{{temporary-npcs}}`}%}** | Not inserted by themselves: you place them with the template variable. |

The variable {%{`{{temporary-npcs}}`}%} prints the checked NPCs of the book in any [template](../templates/templates.md) -
the master template, the user prompt, a lorebook entry, the summary prompts - whatever **Insertion** is chosen. When you
use it with *With the lore* or *Before the instructions*, the model gets the NPCs twice, so choose *Only where a template
has it* then. Unchecked NPCs are never sent.

## Storage

The NPCs of all my books are kept in your user settings, those of a folder with the folder, those of a book (with the
checks and the insertion) with the book, so each goes into the backups of its own.
