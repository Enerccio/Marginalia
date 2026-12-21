---
label: Reviewer
order: 2
---

# Reviewer

Lets the model review what you've written: reader reactions, an editor's critique, a continuity check - whatever you
prompt it for. Reviews are kept with the part, next to the story, and never become part of the book.

![A review of a story part](../../images/plugin-reviewer.png)

## Reviewing a part

The menu (☰) of every part in the [story editor](../books/story-editor.md) gets a **Review** submenu:

| Item | |
|---|---|
| **View / Generate Review** | Opens the review dialog. When the part has no review yet, one is generated right away. |
| **Advanced Options** | Opens the [advanced options](#advanced-options), then generates a review with them. |
| **Delete Review** | Removes all reviews of the part. |
| **View / Generate Thread** | Opens the [review thread](#review-threads) of the part. When the part has none yet, one is written right away. |
| **Thread: Advanced Options** | The [advanced options](#advanced-options) of a thread, then writes a new thread with them. |
| **Delete Threads** | Removes all threads of the part. |

In the review dialog:

- **‹** / **›** page through the reviews of the part; **›** on the last review generates a new one;
- **Stop generating** interrupts the review being written;
- click the text of a review to edit it; it is saved when you click outside the field;
- *Thinking Process* shows the reasoning of [reasoning models](../inference-providers.md#reasoning-models);
- **Close** closes the dialog.

## Review threads

A review thread is the review as a forum discussion, drawn like one: the post of the author asking for feedback, then the
comments of the readers, replies nested under the comments they answer, with usernames, scores and flairs. The model
writes only the names, scores, flairs and texts; the avatars, the times and the buttons are made up by the plugin (only
the **−** button and the line left of a comment do something: they fold the comment and its replies).

![A review thread: the author's post and the nested comments of the readers](../../images/plugin-reviewer-thread.png)

A new thread is written in requests of a few comments (*Comments per request*) until it has *Comments in a new thread*;
the dialog shows the comments as they are written. Then:

- **Generate more** asks for one more request: the model gets the thread so far and writes new comments on the post or
  replies to any comment, deep in a discussion too. The comments it adds are marked as **new** until the next request;
- **‹** / **›** page through the threads of the part; **›** on the last one writes a new thread;
- **Stop generating** stops the request; what it was writing is dropped and the thread stays as it was.

The thread uses the same model, protocol and story context as a review (see below), with the profile's **Thread Prompt**
as the request. The plugin adds the format of the answer (JSON of the post and the comments) after the prompt, so the
prompt only says what the thread is about: the readers, their mood, what they discuss. The model must be able to write
JSON; a provider that takes a JSON schema is asked to follow it.

## What the model gets

By default the review uses the **same prompt the part was written from** (*Use standard prompt info*): the system
prompt with the lore and summaries, the earlier parts, then the part itself, and finally the review prompt. The model
reviews the part with the full context of the story.

The **pre-prompt** of the profile, if set, comes first as a system message.

## Advanced options

| Option | |
|---|---|
| **Prompt Override** | A different review prompt for this review. Starts with the prompt of the profile. |
| **Use standard prompt info** | On: the prompt the part was written from, as above. Off: only the story parts, with the options below. When the model of the review has a [content rating limit](../lorebooks/lorebooks.md#content-ratings) below some lorebooks of the book, the stored prompt is not sent (it may hold their lore): turn this off, and the review gets only the lore the model may get. |
| **Include Lorebook** | (off only) Adds the lore that was active when the part was written. |
| **With summaries** | (off only) Sends the [summaries](../books/summaries.md) of the story first, then the parts after the newest summary, the way a generation does: the part with the newest summary and everything before it are represented by the summaries. The summaries take their room from the token limit first, the parts get the rest, newest first. A summary whose story was changed after it was made is not sent (the review does not remove it). Off: no summaries, as many of the latest parts as fit. |
| **Send original text** | Shown only when a translator ([Real Language Translator](real-language-translator.md), [Conlang Translator](conlang-translator.md)) is loaded. Off: the review reads the English behind the translated speech, as every model does. On: the reviewed part (and, with *Use standard prompt info* off, the earlier parts) is sent as it is stored, with the speech in the translation. The prompt the part was written from (*Use standard prompt info* on) was built from the English and stays so. |
| **Token Limit** | (off only) How many tokens of story to send: the parts up to and including the reviewed one, newest first, as many as fit. Starts with the room for the prompt of the model. |
| **Comments in a new thread**, **Comments per request** | (threads only) As in the [profile](#profiles), for this thread. |

With *Use standard prompt info* off, the dialog shows the size of the request (*Total tokens*). **Generate** opens the
review dialog with these options; further reviews generated in that dialog use them too. For a thread, the prompt
override replaces the thread prompt and *Generate* writes a new thread.

![Advanced review options](../../images/plugin-reviewer-advanced.png)

## Profiles

Reviewer settings are in **Settings → Extension Settings → Reviewer Settings**. They are organized in **profiles**:

![The Reviewer settings](../../images/plugin-reviewer-settings.png)

| Field | |
|---|---|
| **Profile** | The profile to edit - and the one used for all reviews. |
| **New**, **Rename**, **Delete** | Manage profiles. The *_Default* profile can't be renamed or deleted. |
| **Reviewer Model** | The [inference provider](../inference-providers.md) that writes reviews. Empty: the book's model. |
| **Reviewer Protocol** | The [protocol](../protocols.md). Empty: the book's protocol. |
| **Review Pre-Prompt (System)** | A system message sent first, e.g. *You are a demanding fiction editor.* |
| **Review Post-Prompt (User)** | The request for the review, sent last. |
| **Thread Prompt (User)** | The request for a [review thread](#review-threads); the format of the answer is added after it. |
| **Comments in a new thread** | How many comments a new thread gets (30 by default). |
| **Comments per request** | How many comments one request asks for (10 by default), and how many **Generate more** adds. |

Click **Save** at the top of the *Settings* page to keep the changes.

The default post-prompt simulates a discussion on a story forum: a made-up thread with thirty replies from different
readers, positive and negative. Other ideas:

- *List continuity errors in the last part compared to the earlier story. Quote the passages.*
- *As a line editor, point out clichés, repetitions and weak verbs in the last part, with suggestions.*
- *Describe how a first-time reader would feel at the end of this part, and what they expect next.*

Create a profile for each kind of review and select the one you want before reviewing. A cheaper model for reviews
saves cost: set it as the profile's *Reviewer Model*.

## Storage

Reviews and threads are stored with the story part, so they are part of [book backups](../books/backups.md) and copies.
[Branch Story](../books/branches-and-story-tree.md#branching-from-an-earlier-part) doesn't copy them. Profiles are
stored in your user settings.
