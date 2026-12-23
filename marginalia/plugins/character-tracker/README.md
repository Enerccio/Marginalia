# Character Tracker

A list of the characters of the book, with the relationships between them and a map of those relationships, in the
story sidebar.

![The Characters tab](../../../manual/images/plugin-charactertracker-tab.png)

## Usage

The story view gets a *Characters* tab in its left sidebar (next to the outline). It has:

- **Add new character** - a dialog with *Name*, *Tagline*, *Note*, *Icon* and *Color*. The same dialog edits a
  character (the pen). An uploaded icon is scaled down to at most 200 x 200 pixels (the proportions are kept, smaller
  images stay as they are) and stored in the book as a base64 PNG.
- A button with a speech-bubble icon in the top bar opens a popover with **In prompt**, **Depth** and a role (the button is green while it is on): when checked, every generation gets the characters
  (name, tagline in brackets and note of each, then the relationships as `A -> B: name, tagline`, `<->` when both ways)
  as one message, `Depth` messages before the end of the prompt like the Author's Note (`0` the very end, `1` right
  before the instructions), as a system, assistant or user message. Its tokens are reserved from the room for the story.
- The wand menu next to it, with **Import lore entries as characters**: a dialog lists the entries of the book's
  lorebook and of its sub lorebooks, sorted by their order, each with a checkbox and an (i) icon that shows the entry's content in a popover (the checkbox in the header checks all); *Import*
  creates a character with the name of every checked entry. **Import characters from lore with AI** (`LoreImportDialog`):
  a model reads all the entries and writes the characters (name, tagline, note, color) and, when *Also import the
  relationships* is checked, the relationships between them; the result is listed for review (new characters, existing ones
  whose empty fields it fills, new relationships, each with a checkbox) and *Import* adds the checked ones. See below.
- **Relationship map** - all relationships as a tree, see below.
- The list of the characters, ordered by name. Each shows its name and, in small letters (two lines at most), its
  tagline, on the color of the character. The chevron expands the character to show its icon and note, the pen edits
  it, the trash deletes it with all its relationships.

### Characters in the new turn form

The *POV character* and *Present characters* fields of the new turn form get a button with a person icon that lists the
characters of the book by name: a click on a name puts it into *POV character* (replacing the text) or adds it to
*Present characters* (after a comma, not twice). The list is read when it opens. The fields stay free text.

### Relationships

The dialog of an existing character lists the relationships it is part of: those it points to (`→`), those that point
to it (`←`) and the unidirectional ones (`↔`), each with a name and a tagline, the part it was read in, and buttons to lock it, correct
it (`RelationDialog`) and move it to the history; the *History* below restores one or deletes it for good.
**Add relationship** searches for the other character, takes the direction (this → other, other → this, both ways), a
name and a tagline. Relationships are saved at once; the fields of the character itself when you press *Save*. A new
character can get relationships after it has been saved.

### Relationship map

A graph (Cytoscape.js, the application's `GraphView`): a node for every character that has a relationship, with its
icon, name and tagline on its color, and an arrow for every relationship, with its name and tagline (an arrow at both
ends when it is unidirectional). The characters are arranged in rings around the character with the most
relationships. **Double-click a character** to arrange the map around it. Drag to move characters, scroll to zoom.
Characters without relationships are not in the map.

### Screenshots

![A character with its relationships](../../../manual/images/plugin-charactertracker-dialog.png)

![Cancelling a character with unsaved changes](../../../manual/images/plugin-charactertracker-unsaved.png)

![The relationship map](../../../manual/images/plugin-charactertracker-map.png)

![Importing characters from the lorebook](../../../manual/images/plugin-charactertracker-import.png)

## Commands

`CharacterTrackerCommands` registers `/list-characters`, `/get-character`, `/create-character`, `/update-character`,
`/delete-character`, `/list-character-relations`, `/add-character-relation`, `/update-character-relation` and
`/delete-character-relation` for the command bar and for agents (see the user manual for the arguments). They work on
`CommandContext.getScope().getManuscript()` (the open book, or the working copy of an agent). A character is addressed by its
name (or its number in the list), a relationship by its number; no uuid leaves the plugin. They change the book with
`CharacterTrackerService.edit`, which tells the open `CharacterTrackerView` of the book to read the characters again
(`onChange`). Deleting (and reprocessing) is the only `DESTRUCTIVE` kind and asks `context.confirm`.

`/character-relations-status`, `-process`, `-tidy`, `-reprocess`, `-set-start` and `/apply-character-relation-changes` follow the story, see
below.

## Following the story

The relationships are kept up to date by a model the way the State Tracker keeps its state, on the shared library
[`story-tracker-common`](../../libs/story-tracker-common/README.md), embedded in the bundle.

- **State.** `CharacterBook` is the `TrackerProgress`. `relations` holds the current relationships only (other plugins and older versions read
  it), `pastRelations` the replaced, removed and tidied ones, `RelationTracking` (`tracking`) the settings (`RunSettings`), the start point, the
  cursor, the processed parts and the log; it is missing in a book that never used it, which then has the built-in settings. A relationship
  knows the part it was read in (`sourceMessage`) and the one that ended it (`endedBy`, `endReason`, `replacedBy`). An edit by the author
  clears `sourceMessage`, so `rewind` never takes it back, and what such a relationship replaced stays in the history.
- **Reading.** `RelationExtractionService.propose` / `commit` (and `proposeTidy` / `commitTidy`): `relations.RelationPrompt` writes the request
  (the cast, the numbered relationships, the parts), `RelationChangeBuilder` and `RelationTidyBuilder` check the answer
  (`RelationAnswer`, `RelationTidyAnswer`) into `RelationChange`s, `RelationApplier` applies them, `RelationLog` reverts what was applied
  without a review. A change of a relationship the author changed since the request is skipped. `Cast` finds who a name means and who is
  mentioned in a part; without anybody of the map in the parts the model is not asked, the cursor moves on.
- **Runs.** `RelationSteps` is what a `TrackerRun` does here, `StoryFollower` binds it to the generation (after a part, before a prompt, after a
  regenerate), `RelationRunScreens` is the review, `RelationTracker` what the library's `ProcessingPanel` and `RunSettingsForm` need.
- **Storing.** Every change of the characters goes through `CharacterTrackerService.edit(manuscript, change)`: it loads what is stored now,
  changes it, stores it under the lock of the book (the one of the runs) and tells the open views, so a view that shows an older copy never
  overwrites a run. The dialogs get a `BookEditor`, not the book.
- **Checkpoints** hold the relationships and the tracking, not the characters (their icons are large).
- **Prompts.** `RelationDefaults` with a subclass per prompt language; the inherited settings `charactertracker.relationsPrompt` and
  `charactertracker.relationsTidyPrompt` (`RelationInherited`), their user level in `CharacterTrackerSettings`.

**The prompts on a real model** (`tools/LocalLlm.java`, `gemma-4-31b-it-MTP-MM`, the English prompts, invented scenes, 263 to 1959
completion tokens with the reasoning, 16 s to 2 min 16 s): two parts with a broken engagement, distrust that turned into trust and a new
guardianship, next to a passing quarrel and a plan: 2 of 2 samples gave exactly the three changes. A part in which nothing lasting changes: 2 of 2
gave none. A tidy with a duplicate, an outdated and a momentary relationship: 2 of 2 merged, updated and dropped the right ones. The prompts of
the other languages were not tried on a model.

## How it works

In the `BEFORE_PREPARE_CONTENT` generation event the plugin reads the characters from the book and, when *In prompt* is
on, reserves the tokens of their text (`PrePromptData.reservedTokens`); in `AFTER_PREPARE_PAYLOAD` it inserts the message
into the payload (`CharacterTrackerService.promptInsertion` / `insert`). The text kept in the event is the one that was
counted, even if the characters change during the generation.

The plugin decorates `renderStoryContent` of `ManuscriptStoryPart` and `PhoneManuscriptStoryPart` and adds the tab to
their `leftBar`; in the same place it reads their `newTurnForm` and gives its POV and present characters fields a suffix
button (`TurnCharacterPicker`, a `ContextMenu` filled when it opens) that calls `NewTurnForm.setPovCharacter` /
`setPresentCharacters`. The tab shows a copy of the stored characters (`CharacterBook`) and reads it again after every change.

## Import from the lore with a model

`lore.LoreCharacterImport` holds the logic, `ui.LoreImportDialog` the UI.

- **Requests.** `CharacterTrackerService.collectLoreTexts` gives the entries (name and content) of the book's lorebook and its
  sub lorebooks; `split` packs them into parts of at most `entryBudget(maxContext, maxCompletionTokens, limit)` tokens (the model's
  context without its answer and 3000 tokens of prompt, at least 1000, at most the user's `importTokensPerRequest` when set;
  8000 when the AI has no context size and no limit is set; `countTokensApprox` of the model), one request
  each, one after another. The system message is the user's prompt (`CharacterTrackerSettings.importPrompt`, else
  `DEFAULT_PROMPT`), the extra instructions of the dialog, then `FORMAT` (and `RELATIONS_FORMAT`); the user message lists the
  known characters (the tracker's and those of the earlier requests, `Findings.known`) and the entries as `### name` blocks.
- **Answers.** JSON of `ExtractedCast` / `ExtractedCastWithRelations` (`ExtractedCharacter`: name, tagline, note, color;
  `ExtractedRelation`: source and target by name, `mutual`, name, tagline): `InferenceService.stream(payload, protocol,
  schema, null, cb)` with `StructuredOutputs.schemaOf`, and the plain `stream` when the provider throws
  `UnsupportedOperationException`. `read` uses `StructuredOutputs.parse` (it also counts the characters of an answer that is
  still streaming). An answer that can't be read is reported and the next part is sent.
- **Merging.** `Findings` keeps each character once by `key(name)` (lower case, spaces normalized): a character found again
  keeps its first tagline and color and gets a note that adds something; a color that is not `#rrggbb` is dropped. A
  relationship is kept once per ends, direction and name (`mutual` ones in either order), never to itself.
  `propose(book, findings)` compares them with the book: `Kind.NEW`, `UPDATE` (an existing character with an empty tagline or
  note, or the default color, that the finding fills) or `UNCHANGED` (only counted); a relationship is offered when both ends
  are in the book or found and the book has no relationship with the same ends, direction and name. `apply` creates the chosen
  new characters, fills only the empty fields of the existing ones, and adds the chosen relationships whose ends are in the
  book afterwards (`RelationDirection.UNIDIRECTIONAL` for `mutual`).
- **Settings.** `CharacterTrackerSettings` in the user settings (key `...charactertracker.settings`): `importPrompt` and
  `importRelations` (the last choice of the checkbox), the user level of the prompts of the relationships and `bookDefaults`; the prompt is the panel `CharacterTrackerSettingsForm` of *Settings →
  Extension Settings* (`UserExtensionContainer`, `UserSettingsForm`).

**The default prompt on a real model** (`tools/LocalLlm.java`, `gemma-4-31b-it-MTP-MM`, the system and user messages and the
schema made by the plugin's own code, a test lorebook of 10 entries: 6 people, a cat, a place, a guild, an event, a sea;
about 970 prompt tokens, 1 800 to 3 200 completion tokens with the reasoning, 40 s to 6 min): in 3 of 3 samples with
relationships and 1 of 1 without, the same 8 characters (the 6 people, the cat, and a character who is only mentioned in
another entry), no place, guild or event; taglines and notes only from the lore, valid `#rrggbb` colors. Relationships:
7 or 8 per sample, all from the lore (mother of, employs, mentor of, owes a debt to, enemies...). One sample named a
`mutual` relationship one way (*wife of*); `RELATIONS_FORMAT` asks for names that read the same both ways, and with it
2 of 2 further samples had the same 8 characters and *spouses*, *lovers* for the mutual ones.

## Storage

Characters and relationships are stored with the book (`com.github.enerccio.marginalia.extensions.charactertracker` in
its attributes: `characters`, `relations`, `pastRelations` and `tracking`, and `promptEnabled`, `promptDepth`, `promptRole`), so they are included in book backups and copies. A relationship refers
to its characters by `sourceUuid` and `targetUuid`.
