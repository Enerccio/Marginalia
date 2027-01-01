# Reviewer

Lets the model review what you've written - get reader reactions, critique or anything else you prompt it for, right
next to the story.

![Message review](../../../manual/images/plugin-reviewer.png)

## Usage

Every story part gets a **Review** item in its menu:

- **View / Generate Review** opens the review dialog. *Generate* writes a new review of the part (it can be stopped
  while generating); a part can have several reviews and you can page through them.
- **Advanced Options** changes how this part is reviewed:
  - *Prompt from Profile* - fills the prompt override with the review prompt of one of your profiles (only its
    prompt - the model and protocol are not changed),
  - *Prompt Override* - a different review prompt for this part,
  - *Use standard prompt info* - send the prompt the part was written from and the request after it, instead of the
    templates of the profile (off by default),
  - *Include Lorebook* and *With summaries* - as in the profile, for this review,
  - *Send original text* - (only when a translator plugin is loaded) send the story as it is stored, with the speech in the
    translated or constructed language, instead of the English a model reads,
  - *Token Limit* - how many tokens the request may have; the parts before the reviewed one are cut for it.
- **Delete Review** removes the reviews of the part.
- **View / Generate Thread** shows the review as a forum thread: the post and nested comments (username, score, flair,
  text from the model; avatars, times and buttons drawn by the plugin). A new thread is written in requests of a few
  comments, shown as they arrive; **Generate more** sends the thread so far back to the model and asks for more comments
  or replies anywhere in it, marked as new. **Thread: Advanced Options** are the advanced options for a new thread (and
  its counts), **Delete Threads** removes the threads of the part.

### Screenshots

![Advanced review options](../../../manual/images/plugin-reviewer-advanced.png)

![The Reviewer settings](../../../manual/images/plugin-reviewer-settings.png)

## Settings

Reviewer profiles are configured on the *Settings* page. A profile has:

- five templates the prompt is put together from: *System prompt* (with the lore), *Summaries*, *Story* (the earlier parts and the
  part under review), *Review request* and *Thread request* (the plugin adds the JSON format of the answer after it). Variables:
  `{{part}}`, `{{story}}`, `{{summaries}}`, `{{lore}}`; an empty field uses the built-in text,
- *Include Lorebook* (off by default) and *With summaries* (on by default),
- *Comments in a new thread* and *Comments per request*,
- the model and protocol to use - by default the book's own.

Create several profiles (a strict editor, enthusiastic readers...) and pick the default one.

A book can use a different profile: choose it in *Reviewer Profile* on the book's info tab, under the protocol. It
takes priority over the default one; clear it to use the default again. If the chosen profile is deleted, the default
one is used.

## Storage

Reviews and threads are stored with the story part (threads under the key
`com.github.enerccio.marginalia.extensions.reviewer.threads`), so they are included in book backups and copies. Profiles are stored in
your user settings (included in database backups). The profile chosen for a book is stored with the book (by the id
of the profile, so renaming it keeps the choice).
