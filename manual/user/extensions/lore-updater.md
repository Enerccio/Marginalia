---
label: Lore Updater
order: 31
---

# Lore Updater

Lore entries describe the world as it was when you wrote them. When the story changes it - the king dies, the city falls,
a secret becomes known - the entry is out of date, but changing it would change every other book that uses the same
lorebook. The Lore Updater keeps **versions** of an entry in one book instead: the turns of the book use the version that
holds at their place in the story, and the entry itself stays as it is until you decide to write a version into it.

## How versions hold

A version belongs to the part after which it holds. A turn uses the newest version of the latest part before it, so a
version made at part 12 is used from part 13 on, and a turn written after part 8 still uses the older text. A version
can also hold from the start of the book.

Versions follow the [branches](../books/branches-and-story-tree.md) of the story: a version made at a part of another
branch or another swipe is kept, but holds only while that part is on the active branch. A regenerate or a swipe uses
the versions of the parts before the part it replaces. An entry without a version uses its own text.

The [short version](../lorebooks/entries.md#short-versions) of an entry is the entry's own and has no versions; when the model opens the entry, it
gets the version of the book.

Only the text of the entry has versions: of an entry with [sections](../lorebooks/entries.md#sections), the text of its first
section. Whether an entry is used (its filter, its tags, the range of parts) still
follows the entry's own settings, and a search of the content of used entries for other entries reads the entry's own
text.

## In the Lore tab of the book

The [Lore tab](../lorebooks/entries.md#entry-details) of a book shows, above the text of an opened entry, whether the book
keeps versions of it (with sections, while the first section is open):

- For an entry with versions, the text field shows the version that holds at the end of the active branch. Changing it
  changes the book's version, not the entry: the change becomes a version of the last part of the branch (or changes the
  version that part already has). **Edit the entry itself** switches the field to the entry's own text, which every book
  uses; **Edit the book's version** switches back.
- For any other entry, **Keep versions in this book** starts keeping versions of it. Until you change its text in this
  book, the turns still use the entry's own text.

The Lorebooks page of the workspace always edits the entries themselves.

![An entry with a version in the book's Lore tab](../../images/plugin-loreupdater-lore-tab.png)

## The Lore updates tab

The left sidebar of the [story editor](../books/story-editor.md) gets a **Lore updates** tab (in the drawer of the story
on a phone). It lists the entries the book keeps versions of. Opening one shows the entry's own text and its versions
on the active branch, the newest first; the one the turns use now is in bold. Each version shows its part, whether you
or the model wrote it, and the model's reason.

| Button | |
|---|---|
| **Show** | The whole text of the version (or of the entry). |
| **Difference from the previous version** | What changed against the version before it on this branch (or the entry's own text for the first one), word by word. |
| **Difference from the entry's own text** | What changed against the entry itself. |
| **Edit** | Changes the text of the version. |
| **Write into the entry** | Makes the version the entry's own text, for every book that uses the entry; this book stops keeping versions of it. With the [Lorebook VCS](lorebook-vcs.md) extension installed, the text before is kept in the entry's history. |
| **Delete** | Deletes the version. |
| **New version here** | A new version that holds after the last part of the active branch, starting from the text that holds now. |
| **Stop keeping versions** | Deletes the versions of the entry in this book; the turns use the entry's own text again. |

The versions made on other branches are under **On other branches**. The box at the top of the tab picks an entry of the
book's lorebook (and its sub lorebooks) to keep versions of.

![The Lore updates tab with the versions of an entry](../../images/plugin-loreupdater.png)

![The difference of a version from the entry's own text](../../images/plugin-loreupdater-diff.png)

## Reading the story

**Read the story** lets a model read the parts it has not read yet, with the lore entries those parts used, and propose
new versions of the entries the story changed. It writes the whole new text of an entry in the entry's own style and keeps
what is still true; scenes that change nothing lasting (clothes, moods, where someone stands) change no entry. The tab
shows how many parts of the active branch have been read and the answer while it is written; **Stop** cancels it.

The proposals open for review: each shows the difference from the text that held before, the model's reason and the part.
You can edit a text before you apply it, and uncheck what you do not want. **Apply** stores the checked texts as versions
of their parts. The parts count as read either way, so the next reading goes on after them; when the story is long, one
reading takes as many parts as the model can read at once, and the tab says how many are left.

![The review of the new versions a reading proposes](../../images/plugin-loreupdater-review.png)

Only entries the generations of the parts used are read: parts you wrote yourself, or written before the book recorded its
lore usage, bring no entries.

**Settings** in the tab chooses the model and the protocol of the reading (empty: the book's own) and has **Read from
the start**, which makes the next reading start at the first part again. The instructions the model follows are the
**Lore update prompt** of the extension settings of a book or a [folder](../books/folders.md#where-the-settings-of-a-book-come-from)
(the book's Prompts tab); empty, it uses the built-in one.

## Taking changes back

Every change of the versions - one you made, one the model made, a version written into the entry - is listed in the
**change log** at the bottom of the tab, and **Revert** takes it back while the text is still as the change left it.
Each reading also leaves a **checkpoint**: going back to it returns all the versions of the book to what they were before
that reading (what they are now is kept as a checkpoint too).

## Storage

The versions, the log and how far the model has read are kept with the book (and go into its backups); the checkpoints
are files of the book.
