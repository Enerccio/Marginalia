---
label: Notes
order: 950
icon: note
---

# Notes

Your notes are a small wiki of your own: pages with a title, tags and Markdown text, linked to each other like the pages of
Wikipedia. The **global notes** belong to you, not to a book, and can be opened from anywhere in the application. A book can
have pages of its own too (the [Story Notes](extensions/story-notes.md) extension shows them in the story editor); both are
browsed and written the same way, and a link can lead from one to the other.

## Opening the global notes

The round button with the sticky note opens your global notes beside whatever you are doing: the book list, the story
editor, a settings dialog. The page and its dialogs make room for them, so you can read a note and write at the same time.
The same button closes them again. Drag the edge of the notes to make them wider or narrower; the width is remembered in
your browser. On a phone the notes slide up from the bottom of the screen, and the button is hidden while the drawer with the tabs is open.

The first time you open them you see the **Main page**, which is created empty for you: a good place for links to the pages
you use most.

## Reading and browsing

A page is shown as you would read it: its title, its tags and its text. Every `[[link]]` in the text can be clicked and opens
the page it names; a link to a page that does not exist yet opens a placeholder with **Create**, which starts that page.
Under the text are the pages that **link here**.

The buttons next to the tabs go **back** to the page you came from, to the **main page**, and start a **new page**.

| Tab | |
|---|---|
| **Read** | The page as described above. |
| **Edit** | The title, the tags (separated by commas), the text in Markdown and *Visible to assistants*. **Save** stores it, **Cancel** goes back to reading, **Delete page** removes it (the main page can't be deleted). Leaving a changed page asks before it discards the changes. |
| **All pages** | Every page of these notes by title, with the first line of the text and the tags; more are loaded as you scroll. Click one to read it. |
| **Search** | Searches the titles, the tags and the text of **all** your pages, the global ones and those of every book; a result from elsewhere says where it is. The words of the query must all be in a page; `"two words"` looks for the words together and `drag*` for words that start with *drag*. |

A title is unique among the pages of the same notes (the case does not matter) and can't contain brackets, a bar (`|`) or a
line break: a link could not name it. Renaming a page changes the links to it in your other pages.

## Links

| Written | Leads to |
|---|---|
| `[[Title]]` | The page *Title* of the same notes (the global ones, or the same book). |
| `[[Title\|other words]]` | The same page, showing *other words*. |
| `[[global:Title]]` | The page *Title* of your global notes, from a book's notes. |
| `[[<book uuid>:Title]]` | The page *Title* of a book's notes. |

**Images.** In Edit, **Add image** uploads a picture to the page (or drop it there). The page's images are listed under its
text: click one to put it into the text where the cursor is (as `![name](resource:…)`), and the cross removes it from the page
when you save. The copy button copies the picture to the clipboard, to paste it into another program (browsers allow this only on
a page served over HTTPS or from your own computer). An image the text still shows stays. The images go along when the book is copied or backed up.

You don't have to remember titles or ids: while you type `[[` in the text, a list under it suggests what fits what you
typed so far: the pages of these notes, your **global notes** and your **books** (with the folders they are in). Click one,
or pick it with the arrow keys and Enter. A page finishes the link. The global notes or a book put in their prefix
(`global:`, the book's uuid), and the list then shows their pages. Escape hides the list until you type on.

A page of another book or of the global notes opens in the same place, with a line that says whose page it is.

## Where they are kept

The pages are stored in the database with your account; other users never see them. The pages of a book are in its
[backups](books/backups.md) and copies and come back with them; they are deleted for good when the book is deleted for good.
The global notes are kept with the rest of your data in the database backups of the administrator.
