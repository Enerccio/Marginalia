---
label: Story Notes
order: 27
---

# Story Notes

A small wiki for your book, in the sidebar: pages for the plot you are planning, an idea you are not ready to use, the
rules of a magic system, what the villain really wants. They are your own thinking, in your own words, with tags and
links between the pages. Unlike the [Author's Note](authors-note.md), which is one text sent with every generation, the
notes are not sent to the model on their own. The [plot wizard](arc-outline.md#developing-the-plot-in-a-conversation) and
agents can read them, and change them if you let them.

## The Notes tab

The left sidebar of the [story editor](../books/story-editor.md) gets a **Notes** tab next to *Outline*. It shows the pages of
the book the way your [global notes](../notes.md) are shown: a page to read with its `[[links]]` to follow, the pages that
link to it, and the tabs **Edit**, **All pages** and **Search**. The first page is the book's **Notes** page. Everything about
reading, writing and linking pages is on the [Notes](../notes.md) page; a link from a book's page to your global notes is
`[[global:Title]]`.

![A page in the Notes tab: its links, and the page that links to it](../../images/plugin-storynotes-tab.png)

A page shows its tags under the title, and a line when the last change came from a command, not from you. That line goes when
you save the page yourself. **Visible to assistants** is in the *Edit* tab (see below).

The pages are stored with your account in the book's namespace, so they are in the book's backups and copies. A book whose
notes were written with an older version of the extension gets them as pages the first time it is opened.

## What assistants can see

"Assistants" are the commands the notes bring, which agents, macros and the plot wizard use. A page with **Visible to
assistants** switched off does not exist for them: it is not listed, found, read or changed, and a title only it has is
refused when they try to create it. Switch it off for what only you should see. Pages you have switched off are still in
your backups.

The commands (for the command bar and for agents; the title is the address of a page):

| Command | |
|---|---|
| `/list-notes [<tag>]`, `/get-note <note>`, `/search-notes <query>` | The pages, one page with its text, its links and the pages that link to it, and a search. |
| `/create-note <title> [<content> [<tags>]]` | Adds a page. |
| `/append-to-note <note> <text>` | Adds a paragraph at the end of a page. |
| `/update-note <note> [<title> [<content> [<tags>]]]`, `/edit-note <note> <find> <replace> [<all>]` | Change a page, or replace a piece of its text: `find` must be in the page exactly as written (the case matters) and, unless `all` is `true`, exactly once; with `all` every occurrence is replaced, for a name or a term all through the page. The answer says how many pieces were replaced. These change text that exists, so they are *destructive*: an agent set to ask asks you first. |
| `/delete-note <note>` | Deletes a page, after a confirmation. |
| `/note-text <note>` | The text of a page, made for macros: {%{`{{command::note-text::Magic}}`}%} puts it into a template. Empty for a page that does not exist or is hidden. |

A page a command changed is marked with the wand until you save it yourself.

## With the plot wizard

When this extension is installed, the [plot wizard](arc-outline.md#developing-the-plot-in-a-conversation) of the Arc Outline has
a **Send the notes** option (the titles with their first lines, the full text, or nothing) and a **Notes** group of tools:
the model can search and read the pages, follow their links, add a page or add to one when you ask it to keep something, and
change text in one. Changing the text of a page is asked first while *Ask me before it changes or deletes something* is
on; the wizard cannot delete a page. See the option and the group in the table of the wizard.

![The plot wizard with the Notes tools: it read a page and added the open question to it](../../images/plugin-storynotes-wizard.png)

## Other extensions

The extension offers two sources of text to other extensions (the [Side Query](side-query.md) can attach them from its plug
button): **Story notes (titles)** and **Story notes (all)**. Both leave out the hidden pages.
