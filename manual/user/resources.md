---
label: Resources
order: 960
icon: image
---

# Resources

The **Resources** tab lists the files you have uploaded to Marginalia: the
[pictures of the parts](books/story-editor.md#images) of your books and the audio that extensions such as the
[Audiobook](extensions/audiobook.md) store with them. The tab is the place to find a file again, to listen to audio,
to download it, to swap it for a better one without touching the books that use it, and to throw away what you no
longer need.

![The Resources tab](../images/resources-tab.png)

The files are grouped by what uses them: each row of the table is an object (for example a part of a book,
`ChatMessage #123`) with the number of its files, their total size and the date of the newest. Click the arrow in the
row to open the object and see its files. The table loads as you scroll and as you open a group, so it stays fast
with thousands of files. Click a column header to sort by it, the groups and the files in them follow; the newest
are first by default.

| Row / column | |
|---|---|
| **Used by** | The object the files were added to. *nothing* groups the files that are not used by anything. *(gone)* behind the name means that the object was deleted or no longer exists, the files are probably not needed any more: the [cleanup](administration/cleanup.md) of the administrator removes them once nothing else uses them. Inside a group: a small preview of an image and the name of the file as it was uploaded. |
| **Type** | The type of the file, e.g. `image/png`. *External file* marks a file that is not in the data folder but in a [storage location](administration/storage-locations.md) of the administrator; it can't be opened while that disk is not there. |
| **Size** | The size of the file, for a group the sum of its files. |
| **Created** | When the file was uploaded, for a group the newest file. |

This is a note kept for you. A picture still works after the part it was added to is gone, and the same picture can
be used by more parts (for example after you [branch](books/branches-and-story-tree.md)
the story, the branch has the same pictures as the part it was made from); the cleanup keeps a file while any part
still uses it.

## Play

A file of an audio type (`audio/mpeg`, `audio/wav`...) has a **Play** button (triangle) in front of the other buttons.
It plays the file in the page; the button turns into **Pause** while it plays and back into Play when you stop it or
the audio ends. Only one file plays at a time: starting another stops the one that was playing.

## Download

The download button (arrow down) in the row saves the file to your computer.

## Replace the content

The upload button in the row opens a dialog where you choose a new file. The new content is saved as a new file and
the entry now points to it, so **everything that uses the entry shows the new content**; you don't have to change
the parts. Use it to swap a picture for a better version or to fix a wrong upload.

- A picture can be replaced only by a picture (PNG, JPEG, GIF or WebP, up to 10 MB, as when
  [adding images](books/story-editor.md#images)).
- The name of the entry becomes the name of the new file.
- The previous file is not deleted from the data folder, see [below](#what-delete-does).
- The new file of an external one is stored in the data folder; the external file is left as it is.

![Replacing the content of a resource](../images/resources-replace.png)

## Deleting

The trash button in the row deletes one file. To delete several, tick them in the first column and choose
**Delete selected** above the table. Ticking a group (a row of an object) deletes all its files. The tick box in the header selects all groups. Marginalia asks before it deletes.

### What delete does

- The file disappears from the table and from the parts that use it: a part simply shows no picture any more. Text,
  summaries and exports of the part are not changed.
- The entry is only **marked as deleted**. The [cleanup](administration/cleanup.md) in the administration removes it
  from the database for good.
- **The file stays in the data folder** (`data/<your login>/images`), also after cleanup. Deleting a resource
  does not free disk space by itself: an administrator removes the files nothing uses any more in the
  [Resource Files](administration/resource-files.md) tab of the administration.
- Until the cleanup removes the entry, you can bring it back from the [Trash](trash.md): the file is still in the data folder,
  so the picture works again. After the cleanup only a [backup of the whole database](administration/database-backups.md)
  made before contains the entry; the file itself is still in the folder.
