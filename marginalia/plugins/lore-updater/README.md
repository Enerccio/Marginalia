# Lore Updater

A book keeps its own versions of lore entries that its story changed: the king died, the city fell, a secret is out. The
entry itself is not changed (other books use the same lorebook); the turns of the book use the version that holds at their
place in the story, the book's Lore tab shows it and edits it, and a version can be written into the entry when the change
should hold for every book.

## Versions

The data is `LoreLayer`, a JSON object in the attributes of the book under `com.github.enerccio.marginalia.extensions.loreupdater`:
an `EntryLayer` per entry the book keeps versions of (the entry's uuid, its lorebook, its name) with a list of `LoreVersion`s.
A version holds the whole text of the entry, the part after which it holds (`null`: from the start of the book), who wrote it
(`EDIT` or `MODEL`), the model's reason and the time.

A turn written after a branch uses the version of the latest part of that branch that has one, the newest of them when a part
has more, or the entry's own text when none does (`Versions.effective`). Versions of parts that are not on the branch (another
swipe, another branch) are kept and shown apart; they hold again when their branch is active.

## The prompt

A listener of `PROCESS_ACTIVATED_ENTRIES` replaces every activated entry that has a version on the branch with a copy that
carries the version's text (`LoreUpdaterService.substitute`); the copies are never stored. The branch is the active one, cut
before the part a regenerate or a swipe replaces. Activation still reads the entry's own filter and fields; the scan of the
content of activated entries for other entries reads the entry's own text.

## The Lore tab

`ManuscriptLorebookPart.create` and `PhoneManuscriptLorebookPart.create` are decorated: the lorebook view of a book learns its
book. `createEntryDetailLayout` (desktop and phone) gets `LoreFacade` above the text: for an entry the book keeps versions of,
the text field shows the version that holds at the end of the active branch, and `saveEntry` (decorated on enter) takes a
changed text into the book's versions (a new version at the last part of the branch, or a change of the version that is
already there) and stores the entry with its own text. The bar switches the field to the entry's own text (all books) and back;
for another entry it has *Keep versions in this book*. The Lorebooks page of the workspace is not touched: it has no book.

## The Lore updates tab

`LoreUpdatesView`, a tab of the story sidebar (the decorators of both story parts' `renderStoryContent`): the entries with
versions; for each, the entry's own text and the versions on the branch (newest first, the one that holds in bold) with *Show*,
*Difference from the previous version*, *Difference from the entry's own text* (the platform's `WordDiffView`), *Edit*,
*Write into the entry* and *Delete*; the versions of other branches; *New version here* and *Stop keeping versions*. A combo box
picks an entry of the book's lorebook (and its sub lorebooks) to keep versions of.

## Reading the story

*Read the story* sends the parts after the last one read (`LoreLayer.checkedUntil`), as many as about 45 % of the model's
context takes (the answer repeats whole entries), with the entries those parts used (`LoreUsageService.forPart`, the lore usage
the generations recorded) as they hold before the first of them. The system message is the inherited setting
`loreupdater.prompt` (book → folders → the built-in text `UpdatePrompt.DEFAULT_SYSTEM`), followed by the JSON schema of
`UpdateAnswer`; the model returns the entries whose text changed, with the whole new text in the same style, the part and a
reason. In the request each entry is between `<entry id="e1" name="...">` and `</entry>` tags, so the markdown headings of the
entries' own texts are not taken for the request's; a heading or tag the model copies into the text anyway is stripped
(`UpdatePrompt.clean`). The model is the one chosen in the tab's settings, else the book's (`TrackerModels` of `story-tracker-common`). The
proposals go through the library's `ReviewDialog` (each with its difference and an editable text); *Apply* stores the checked
ones as `MODEL` versions at their parts and moves `checkedUntil` past the parts read, whatever was checked.

## Taking changes back

Like the trackers (`story-tracker-common`): every change of the versions (added, changed, deleted, written into the entry) is
a `LayerLogEntry` of the change log (`TrackerChangeLog`, the last 200), and `ChangeLogPanel` takes one back while things are
as it left them (`LayerUndo`). Before a reading's versions are stored, the layer as it was is a checkpoint
(`TrackerCheckpoints`, resource files of the book); `CheckpointsPanel` returns to it (the model and the protocol stay), and
the state it replaces is kept as a checkpoint too.

## Writing a version into the entry

*Write into the entry* stores the version's text as the entry's own text, and the book keeps no versions of the entry any
more (the log can take it back while the entry still has that text). When the Lorebook VCS plugin is loaded, the text before
is kept as a revision of the entry and the new text becomes its current revision: `VcsBridge` finds
`LorebookVCSExtension` among the loaded extensions by class name and calls its `keepCurrentRevision(Lorebook, LorebookEntry)`
and `addRevision(Lorebook, LorebookEntry)` by reflection, so neither bundle imports the other.

## Building

Embeds `story-tracker-common` (`mvn install -DskipTests` in `marginalia/libs/story-tracker-common` first when the plugin is
built on its own). `mvn package` here, then load `target/lore-updater-<version>.jar` in Admin → Extensions.
