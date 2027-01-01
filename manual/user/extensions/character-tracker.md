---
label: Character Tracker
order: 19
---

# Character Tracker

The cast of your book in the sidebar: a list of characters with a tagline, a note, an icon and a color, the
relationships between them, and a map of those relationships. A model can keep the relationships up to date from the text of the story.

## The Characters tab

The left sidebar of the [story editor](../books/story-editor.md) gets a **Characters** tab next to *Outline*. Above the
list is one line of buttons: **Add** (a new character), a menu with the import of lore entries, the **Relationship map**,
a speech-bubble button for the prompt and a gear with the settings of [following the story](#following-the-story) (hover for the
names). Below them, **Relationships from the story** says how far the story was read for the relationships; click it to open the
panel. It is there when the book has two or more characters.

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
**Present characters** is added at the end, after a comma, unless it is there already. <kbd>Ctrl</kbd>+click (<kbd>Cmd</kbd>+click on a Mac) adds the name in both fields and leaves the list
open, so you can pick several characters one after the other, also several POV characters. The list is read when you open it,
so a character you added a moment ago is in it. You can still type any name, and a name in the field does not have to be
a character of the book.

The same lists are in the [turn details](../books/story-editor.md#turn-details) of the last part of the branch; a chosen name is saved with the
part right away.

Scenes that already have names written in another way can be corrected by a model: **Match character names** in
[the planner](../books/story-editor.md#the-planner-tab) and in the turn details of the [Converter](sillytavern-converter.md#turn-details), whose wand
also uses the names of these characters.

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
the ones that point to it (`←`) and the unidirectional ones (`↔`), each with a name and a tagline. A relationship the model read
from the story also shows the part it came from.

| Button | |
|---|---|
| lock | Locks the relationship: the [tidy](#tidying-the-relationships) leaves it alone. |
| pen | Corrects the name, the tagline or the direction. What you correct is yours: reading the part again does not take it back. |
| × | Not true any more: the relationship goes to the history, out of the map and the prompt. |

**History** lists the relationships that were replaced, removed or tidied, with the part the story ended them in. The arrow makes one
current again, the trash deletes it for good.

To add one, search for the other character, choose the **Direction** (*this character → other*, *other → this
character* or *both ways*), enter a **Name** (e.g. *employs*, *friends*) and optionally a **Tagline**, and press **Add
relationship** (the button is above these fields). Relationships are saved at once. A new character can get relationships
after it has been saved.

## Following the story

The **Relationships from the story** panel lets a model read the story and work out what changed between the characters:
strangers who became friends, an engagement that was broken off, a new employer, trust that turned into suspicion. It reads the parts
of the active branch in order, from the **Start point** (the start of the book by default; parts before it are never read), and
remembers how far it got.

- **Process now** reads the parts that are not processed yet, **Process next part** only the next one. A long series asks first how many
  requests it will take. **Update from the story** in the [relationship map](#the-relationship-map) does the same as *Process now*, and
  the map shows the changes as they are applied.
- The model gets all characters of the book with their taglines, the current relationships and the parts, and answers with what to add,
  change or end. Only characters of the list get relationships: add a character first when the story brings a new one. Every change needs
  a quote from the part. Changes that do not fit (an unknown character, a relationship that is there already) are left out. Parts in which
  no character of the list is mentioned are not sent.
- It looks for what lasts (family, love, friendship, enmity, work, rank, debts, promises, trust), not for a quarrel or a mood.
- A panel shows the progress and what the model writes while it writes; you can go on reading and writing. With **Ask before applying** on
  (the default) the run waits for you: **Review changes** shows the changes for each two characters, with the relationship that ends struck
  through and the new name and tagline, which you can correct, and the quote. Untick what is wrong and press **Apply**; **Cancel** leaves
  everything as it was, and the same parts are proposed again next time.
- A relationship that changes is not overwritten: the old one, also one you wrote, goes to the **History** in the dialog of its characters,
  where you can restore it.
- **Processed parts** lists the parts that were read; **Reprocess from here** takes back everything read from that part and the later ones
  (relationships you wrote or corrected stay) and reads them again. Do it after you rewrote an earlier part. Switching to another swipe or
  branch takes back what came from the parts that are no longer there by itself, and brings back what those parts had ended.
- When you **regenerate** or **swipe** a part, what was read from its old text is undone before the new text is written, so the model does not
  see it: the relationships, a tidy done since and the log are as they were before the part was read. When you changed a relationship by hand
  since, your changes stay and only what came from the part itself is taken back. When the generation is stopped or fails and the old text
  stays, what was undone comes back.

### The log of automatic changes

What is applied without a review (a run with **Ask before applying** off, the automatic tidy, a command without `ask`) is written to
**Applied automatically** in the panel: which characters, from which part (or *tidied*) and what changed (*friends → rivals*). **Revert**
takes a change back as if you had unticked it in the review. A row is left alone when you changed the relationship by hand since.

### Returning to an earlier point

Before every run that applies changes the plugin takes a **checkpoint** of the relationships and of the place it had read up to.
**Checkpoints** in the panel lists those on the active branch, newest first. **Return to this point** undoes that run and everything after
it, the changes you made to relationships by hand since then too; what you had is kept as a checkpoint. The characters themselves and the
settings stay as they are now. The last 20 checkpoints of a book are kept among your files (*Resources*), not in the book, so backups and
copies of the book do not include them.

### Tidying the relationships

The map is filled part by part, so it can say the same thing twice or keep what the story has moved past. **Tidy the relationships** asks the
model about the relationships of the characters who are mentioned in the last processed parts. It can **drop** one that is over or was never a
relationship, **update** one that moved on or is worded badly, and **merge** those of the same two characters that say the same thing. Each
change comes with a reason and is reviewed like any other. Locked relationships stay, and so do those of characters who are not in the last
parts. What the tidy ends goes to the history as *tidied*; a relationship it writes is marked *by the tidy*.

### Settings

The gear holds the settings of the book:

- **Process new parts automatically** (off by default): when a part is final, the model reads it (at the latest before the next generation), as
  a step of [what follows the part](../books/story-editor.md#what-follows-a-generated-part). With **Ask before applying** on, the story is read
  only when you press **Process now**: a review is never forced on you in the middle of writing. So switch *Ask before applying* off to have
  the map kept up to date by itself.
- **Ask before applying**: off, the changes are applied at once and written to the log.
- **Parts per run**: how many parts one request reads.
- **Tidy automatically** and **Tidy after this many parts**: the tidy also runs by itself at the end of a run that applies its changes without
  asking, once that many parts have been read since the last one. It reads that many of the last parts.
- **Lorebook for the model**: the entries the parts activate (default), the whole lorebook, or none.
- **Model for the extraction** and **Protocol for the extraction**: empty means the model of the book.
- **Use these settings for new books** saves them as the ones a book starts with where the Character Tracker was never used; **Forget the
  settings for new books** goes back to the built-in ones. Books that have characters keep their own settings.

### Prompts

The system messages of the reading (**Prompt of the relationships**) and of the tidy (**Prompt of the tidy of the relationships**) are
[inherited settings](../books/prompts.md#inherited-settings): a book uses its own, else the nearest folder above it that sets one, else yours,
else the built-in text in your prompt language. Set them in the *Prompts* tab of the book, under *Extension Settings*, in the dialog of a folder,
or for all your books in *Settings → Extension Settings → Character Tracker*. Keep the JSON answer format of the built-in text: the plugin reads
the answer by it.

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

When the model sends its reasoning, **Reasoning** shows it while it is written, of every request of the import. It closes when
the results are there; open it again to read why the model listed what it did.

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
arrow at both ends. Characters without relationships are not in the map. **Update from the story** reads the parts that are not processed
yet for changes, see [Following the story](#following-the-story).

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
| `/character-relations-status` | How the relationships follow the story: the settings, how far it was read. Reads only. |
| `/character-relations-process [parts [ask]]` | Reads the parts that are not processed yet (at most `parts`) and applies what changed. With `ask` `true` it returns the changes as a numbered list instead. |
| `/apply-character-relation-changes [changes]` | Applies the changes that wait for a review, all or the numbers you give (`1,3`). |
| `/character-relations-tidy [ask]` | [Tidies](#tidying-the-relationships) the relationships. |
| `/character-relations-reprocess part` | Takes back what was read from the part and the later ones, after a confirmation. |
| `/character-relations-set-start [part]` | Sets the start point; without a part, the start of the book. |
| `/character-tracker-map` | The characters and their relationships as the text the prompt gets. Reads only. |

`character-tracker-map` is made for the [{%{`{{command::character-tracker-map}}`}%} macro](../templates/macros.md#commands): put it into the
master template, the user prompt or a lorebook entry to place the characters where you want them in the prompt, instead of (or
besides) the automatic insertion of the Characters tab. It is always the current state of the characters, whether or not the
insertion is switched on.

Adding and changing is not destructive; only the `delete` commands and the reprocess are, which an agent may be set to ask you about.

The [plot wizard](arc-outline.md) of the Arc Outline uses the same commands when you tick its **Characters** tools, so you can develop the cast while you talk about the plot.

## Phone

The tab is in the drawer of the story, next to the outline, like the [Author's Note](authors-note.md). The buttons for the
POV and present characters are in the new turn form and the turn details of the phone too.
