---
label: Character Tracker
order: 19
---

# Character Tracker

The cast of your book in the sidebar: a list of characters with a tagline, a note, an icon and a color, the
relationships between them, and a map of those relationships.

## The Characters tab

The left sidebar of the [story editor](../books/story-editor.md) gets a **Characters** tab next to *Outline*. Above the
list is one line of buttons: **Add** (a new character), a menu with the import of lore entries, the **Relationship map**
and a speech-bubble button for the prompt (hover for the names).

The speech-bubble button opens a popover with **In prompt**, **Depth** and a role, like the [Author's Note](authors-note.md);
the button is green while the characters are in the prompt. When *In prompt* is checked, every generation gets the characters as a message: a line with the name, the tagline in brackets
and the note of each character, and a list of the relationships (`Mara -> Tomas: employs`, `<->` when it goes both
ways). *Depth* is the number of messages after it (`0` the very end, after your instructions, `1` right before them) and
the role is *System*, *Assistant* or *User*. The text takes its tokens from the room for the story. Nothing is inserted
while the book has no characters. The settings are saved with the book.

The wand button between them has the menu items **Import lore entries as characters** and **Import characters from lore
with AI**, see [below](#importing-characters-from-the-lorebook).

The list is ordered by name. Every character is on its own color and shows its **name** with the **tagline** below it in
smaller letters (two lines at most). The buttons of a character:

| Button | |
|---|---|
| chevron | Expands the character to show its **icon** and **note**. |
| pen | Opens the character in the dialog. |
| trash | Deletes the character and all its relationships, after a confirmation. |

Characters are saved with the book as soon as you change them, so they are included in its backups.

![The Characters tab](../../images/plugin-charactertracker-tab.png)

## Picking characters for a turn

The [new turn](../books/story-editor.md) form has the fields **POV character** and **Present characters**. They stay
free text, but each has a button with a person icon at its end that lists the characters of the book, ordered by name.
A name chosen in the list of the **POV character** replaces what is in the field; a name chosen in the list of
**Present characters** is added at the end, after a comma, unless it is there already. The list is read when you open it,
so a character you added a moment ago is in it. You can still type any name, and a name in the field does not have to be
a character of the book.

## The character dialog

**Add** (the button with the plus; its tooltip reads *Add new character*) and the pen open the same dialog:

| Field | |
|---|---|
| **Name** | Required. |
| **Tagline** | A few words about the character, shown in the list and in the map. |
| **Note** | Anything you want to remember. |
| **Icon** | Upload a PNG, JPEG or GIF. It is scaled down to at most 200 x 200 pixels, the proportions are kept. |
| **Color** | Background of the character in the list and in the map. |

The fields are applied with **Save**.

![A character with its relationships](../../images/plugin-charactertracker-dialog.png)

If you press **Cancel** (or Esc) while there are unsaved changes, including a
relationship you filled in but did not add yet, you are asked whether to discard them.

![The question when a character with unsaved changes is cancelled](../../images/plugin-charactertracker-unsaved.png)

### Relationships

When you open an existing character, the dialog also lists its relationships: the ones the character points to (`→`),
the ones that point to it (`←`) and the unidirectional ones (`↔`), each with a name and a tagline. The trash button
deletes a relationship.

To add one, search for the other character, choose the **Direction** (*this character → other*, *other → this
character* or *both ways*), enter a **Name** (e.g. *employs*, *friends*) and optionally a **Tagline**, and press **Add
relationship** (the button is above these fields). Relationships are saved at once. A new character can get relationships
after it has been saved.

## Importing characters from the lorebook

If your characters are already in the lorebook, the wand menu creates them for you. **Import lore entries as
characters** opens a dialog with the entries of the book's lorebook and of all its sub lorebooks, sorted by their
*order*. Each shows its name and a checkbox, and an **i** icon that shows the content of the entry in a popover, for a quick look
before you decide; the checkbox in the header of the list checks or clears all of them. **Import** creates a character
with the name of every checked entry (the tagline, note, icon and color stay empty for you to fill in), **Close** leaves
without importing.

Entries are not compared with the characters you already have: importing the same entry twice creates two characters.

![Importing characters from the lorebook](../../images/plugin-charactertracker-import.png)

### With a model

**Import characters from lore with AI** lets a model read the lorebook and write the characters for you: their name,
tagline, note and a color that suits them, and, if you want, the relationships between them. It reads every entry of the
book's lorebook and of its sub lorebooks, also the entries about places or events, since a character may only be mentioned
in the entry of something else.

| Field | |
|---|---|
| model | The model and protocol to use; the book's model at first (your default model when the book has none). |
| **Also import the relationships between the characters** | The model also writes the relationships it finds in the lore (*father of*, *employs*, *friends*...). The dialog remembers your choice. |
| **Extra instructions** | Added to the prompt for this import only, for example *only the main characters* or *write the notes in English*. |

**Read the lore** (or <kbd>Ctrl/Cmd+Enter</kbd> in *Extra instructions*) starts it. A large lorebook is sent in several
requests, as much of it at a time as fits the model; each request also gets the list of the characters you have and the
ones found so far, so the model uses the same names and does not list a character twice. The dialog shows which request
runs and how many characters the model has written; the button turns into **Stop**, which ends the import and keeps
what was found until then. A request that fails or whose answer can't be read is reported under the button.

Then the dialog lists what it found, everything checked:

- **Characters**: the new ones (*New*) and the ones you already have whose tagline or note is still empty, or whose color is
  the default one (*Fills empty fields*). A character is matched by its name, the case and the spaces do not matter. Only the
  empty fields of your characters are filled, a tagline or a note you wrote is never changed. Characters that are in the
  tracker with nothing to add are not listed, the line above the list counts them. Hover over a note to read it whole.
- **Relationships** (when you asked for them): the relationships the book does not have yet, each with its characters
  (`→` from one to the other, `↔` both ways), its name and tagline.

![The import from the lore: the characters the model found, new ones and ones it fills](../../images/plugin-charactertracker-lore-import.png)

Uncheck what you don't want and press **Import**. A relationship of a new character you unchecked is not imported. Running
the import again later adds only what is new.

The prompt is **Prompt of the import from lore** in *Settings → Extension Settings → Character Tracker*; leave it empty
for the built-in one (shown in the field). It tells the model what to look for; the plugin adds the format of the answer
after it, so your prompt does not have to describe the JSON. The model answers in JSON with a schema; a model whose
provider takes no schema gets the format from the prompt alone.

**Tokens of lore per request**, next to it, caps how much of the lorebook goes into one request. Empty sends as much as the
model's context takes (its size and its answer's from the AI's settings; when the AI has no context size, about 8000
tokens). A smaller number makes more requests with shorter answers, which helps a model that loses track of a long list.

## The relationship map

**Relationship map** shows all relationships of the book as a graph. Every character that has a relationship is a
circle with its icon (or a box without one) on its color, with its name and tagline; every relationship is an arrow
between two characters with its name and tagline. An arrow points at the target; a unidirectional relationship has an
arrow at both ends. Characters without relationships are not in the map.

![The relationship map](../../images/plugin-charactertracker-map.png)

The characters are arranged in rings around one character - at first the one with the most relationships: the
characters it is related to are on the first ring, theirs on the second and so on. **Double-click a character** to
arrange the map around it. You can also drag the characters, move the map and zoom with the mouse wheel.

## Commands

The characters are also [commands](../commands/index.md), for the command line and for [agents](../agents.md). They work on
the book that is open (an agent: on its working copy), and an open Characters tab shows the change at once. A character is
given by its **name** (the case does not matter), or by its **number** in `/list-characters` (the order of the names) when two
characters have the same name. A relationship is given by its number in `/list-character-relations`. A command that changes a
character takes only the fields you give it; an empty text clears a tagline or a note. The icon can only be set in the
dialog.

| Command | What it does |
|---|---|
| `/list-characters` | The characters ordered by name: tagline, color, whether there is a note, number of relationships. Reads only. |
| `/get-character character` | One character with its note and its relationships. Reads only. |
| `/create-character name [tagline [note [color]]]` | Adds a character. `color` is `#rrggbb`. |
| `/update-character character [name [tagline [note [color]]]]` | Changes a character. |
| `/delete-character character` | Deletes a character with its relationships, after a confirmation. |
| `/list-character-relations [character]` | The relationships, or those of one character. Reads only. |
| `/add-character-relation source target name [tagline [bidirectional]]` | Adds a relationship from `source` to `target` (*employs*), or with `bidirectional` `true` one in which they are equal (*friends*). |
| `/update-character-relation relationship [name [tagline]]` | Changes the name or the tagline of a relationship. |
| `/delete-character-relation relationship` | Deletes a relationship, after a confirmation. |
| `/character-tracker-map` | The characters and their relationships as the text the prompt gets. Reads only. |

`character-tracker-map` is made for the [{%{`{{command::character-tracker-map}}`}%} macro](../templates/macros.md#commands): put it into the
master template, the user prompt or a lorebook entry to place the characters where you want them in the prompt, instead of (or
besides) the automatic insertion of the Characters tab. It is always the current state of the characters, whether or not the
insertion is switched on.

Adding and changing is not destructive; only the `delete` commands are, which an agent may be set to ask you about.

The [plot wizard](arc-outline.md) of the Arc Outline uses the same commands when you tick its **Characters** tools, so you can develop the cast while you talk about the plot.

## Phone

The tab is in the drawer of the story, next to the outline, like the [Author's Note](authors-note.md). The buttons for the
POV and present characters are in the new turn form of the phone too.
