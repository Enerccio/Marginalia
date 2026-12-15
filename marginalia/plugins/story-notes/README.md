# Story Notes

A small wiki per book in the story sidebar: pages with a title, tags and Markdown text, `[[links]]` between them (`[[Title]]`, or `[[Title|shown text]]` to show other words in the preview) with the
pages that link back and a search. The pages are the author's own thinking about plots, ideas and rules of
the world. They are **not** sent with a generation; assistants (agents, macros, the plot wizard of the
[Arc Outline](../arc-outline/README.md)) reach them through commands, and a page can be hidden from them.

![The Notes tab](../../../manual/images/plugin-storynotes-tab.png)

User manual: `manual/user/extensions/story-notes.md`.

## Usage

The story view gets a *Notes* tab in its left sidebar (next to the outline): the application's page browser
(`ui.components.pages.PagesBrowser`, the same wiki as the global notes) on the pages of the book. A page is shown read only,
its links can be followed; the tabs *Edit*, *All pages* and *Search* (all the user's pages) and the buttons back, main page and
new page are the browser's. The plugin only adds the tab, the commands and the sources below.

## Commands

For the command bar, agents and the plot wizard. A page is addressed by its title (unique, the case does not matter).

| Command | |
|---|---|
| `list-notes [tag]`, `get-note note`, `search-notes query` | Read; `get-note` gives the text, the links (and whether they exist) and the backlinks. |
| `create-note title [content [tags]]`, `append-to-note note text` | Add (`NON_DESTRUCTIVE`). |
| `update-note note [title [content [tags]]]`, `edit-note note find replace [all]` | Change text that exists (`DESTRUCTIVE`, so an agent or the wizard asks first when it is set to). `edit-note` replaces `find` (exact, the case matters), which must occur once unless `all` is true, then every occurrence is replaced (`NoteBook.replace`); the answer has the number of pieces replaced. |
| `delete-note note` | `DESTRUCTIVE`, confirms. Not offered to the wizard. |
| `note-text note` | For macros: `{{command::note-text::Title}}`. |

**A page with *Visible to assistants* switched off does not exist for any of these commands** (not listed, found, read,
linked as existing or changed; a title only it has is refused like any unusable title). The `[[links]]` that other pages
have to it are shown to assistants as links to a page that does not exist.

## For other extensions

`IPCService` sources of the bundle `story-notes`: `notes-index` (the titles, tags and first lines of the visible pages) and
`notes` (their full text). The Arc Outline asks for them by these names; they are a contract, don't rename them. Other plugins
can call the commands by name (the plot wizard does) without importing this one, see *Plugin development → Sharing data between
extensions*.

## Storage

The pages are the application's pages (`Page`, `PageService`) in the namespace of the book (its uuid), so they are in book
backups and copies and go when the book is purged. A link may name a page of another book (`[[<book uuid>:Title]]`) or of
the global notes (`[[global:Title]]`). The commands work on them through `StoryNotesService.update`: the pages are read,
changed as a `NoteBook` and what changed is stored under a lock per book, so two commands do not overwrite each other. The
editor remembers when the page was last changed as it opened it and asks before it overwrites a change made since. Open tabs
read the pages again when they are stored (`PageService.onChange`).

A book whose notes are still in its attributes (`com.github.enerccio.marginalia.extensions.storynotes`, how the plugin kept
them before the application had pages) gets them as pages the first time it is opened or a command reads them
(`StoryNotesService.convert`); the attribute is then removed.

The text of a page is at most 100,000 characters, a title 120 (no brackets, bar or line break: a link could not name it), a page has at most 20 tags of 40.

[TODO.md](TODO.md) has what is open.
