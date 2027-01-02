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

The thread uses the same model, protocol and story context as a review (see below), with the profile's **Thread request**
instead of the review request. The plugin adds the format of the answer (JSON of the post and the comments) after it, so the
request only says what the thread is about: the readers, their mood, what they discuss. The model must be able to write
JSON; a provider that takes a JSON schema is asked to follow it.

## What the model gets

A review has a prompt of its own, put together from the five [templates](#the-templates) of the profile:

1. the **system prompt**: what the model is to do with a story, and the lore when it is sent;
2. the **summaries** of the story before the part, as a user message;
3. the **story**: the parts after the newest summary, then the part under review in a section of its own, as a user message;
4. the **review request** or, for a thread, the **thread request**, as the last user message.

The part under review is always sent whole. Of the parts before it, as many of the latest are sent as have room in the context of
the model next to everything else. A message whose template gives no text (no summaries yet, for example) is left out.

The messages are sent one by one. For a model that takes only one user message in a row, check **Merge subsequent roles** in its
[provider](../inference-providers.md).

## Advanced options

| Option | |
|---|---|
| **Prompt Override** | A different request for this review, a template like the one of the profile. Starts with the request of the profile. |
| **Use standard prompt info** | On: the model gets the prompt the part was written from (the system prompt of the book with the lore and summaries, and the earlier parts), then the part itself, and the system prompt and the request of the profile as the last message. A server that caches prompts can go on from the generation of the part, but the model also reads the instructions for writing the story. Off (the default): the templates of the profile, with the options below. When the model of the review has a [content rating limit](../lorebooks/lorebooks.md#content-ratings) below some lorebooks of the book, the prompt of the part is not sent, as it may hold their lore. |
| **Include Lorebook** | Sends the lore that is active for the part (`{{lore}}`), without what the content rating limit of the model hides. Starts with the setting of the profile. |
| **With summaries** | Sends the [summaries](../books/summaries.md) of the story, then the parts after the newest summary, the way a generation does: the part with the newest summary and everything before it are represented by the summaries. A summary whose story was changed after it was made is not sent (the review does not remove it). Off: no summaries, as many of the latest parts as fit. Starts with the setting of the profile. |
| **Send original text** | Shown only when a translator ([Real Language Translator](real-language-translator.md), [Conlang Translator](conlang-translator.md)) is loaded. Off: the review reads the English behind the translated speech, as every model does. On: the reviewed part (and, with *Use standard prompt info* off, the earlier parts) is sent as it is stored, with the speech in the translation. The prompt the part was written from (*Use standard prompt info* on) was built from the English and stays so. |
| **Token Limit** | How many tokens the whole request may have; only the parts before the reviewed one are cut for it, oldest first. Starts with the room for the prompt of the model. |
| **Comments in a new thread**, **Comments per request** | (threads only) As in the [profile](#profiles), for this thread. |

With *Use standard prompt info* off, the dialog shows the size of the request (*Total tokens*). **Generate** writes a new
review with these options; further reviews generated in that dialog use them too. For a thread, the prompt
override replaces the thread request and *Generate* writes a new thread.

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
| **Include Lorebook** | Sends the lore of the part. Off by default: lore can hold secrets a reader does not know yet, and a simulated reader would give them away. Turn it on for an editor or a continuity check. |
| **With summaries** | Sends the summaries in place of the story they cover (on by default), see [advanced options](#advanced-options). |
| **System prompt**, **Summaries**, **Story**, **Review request**, **Thread request** | The [templates](#the-templates) of the prompt. |
| **Comments in a new thread** | How many comments a new thread gets (30 by default). |
| **Comments per request** | How many comments one request asks for (10 by default), and how many **Generate more** adds. |

Click **Save** at the top of the *Settings* page to keep the changes.

### The templates

The fields are templates like those of the [prompts of a book](../templates/index.md). An empty field uses the built-in text, shown in
gray; the info icon lists the variables and macros and puts the built-in text into the field to change it. A template with a mistake is marked,
and so are names it uses that do not exist.

| Variable | |
|---|---|
| `{{part}}` | The part under review. |
| `{{story}}` | The parts before it that are sent. |
| `{{summaries}}` | The summaries of the story before, empty when there are none or they are not sent. |
| `{{lore}}` | The lore of the part, empty when it is not sent. |

Put what depends on a variable into a section, so that it disappears with it: `{{#if lore}}The world: {{lore}}{{/if}}`. The name and
description of the book are `{{manuscriptName}}` and `{{manuscriptDescription}}`.

Keep the role of the reviewer and its rules in the system prompt, and what you want this time in the request: a review and a thread of the same
part then share everything but the last message.

The built-in review request simulates a discussion on a story forum: a made-up thread with thirty comments from different
readers, positive and negative. When the lore is sent, the built-in requests also say how the made-up readers may use it: for their
theories and guesses, but never as something they know. Say the same in a request of your own, inside `{{#if lore}}…{{/if}}`. Other ideas:

- *List continuity errors in the part under review compared to the earlier story. Quote the passages.*
- *As a line editor, point out clichés, repetitions and weak verbs in the part under review, with suggestions.*
- *Describe how a first-time reader would feel at the end of this part, and what they expect next.*

Create a profile for each kind of review and select the one you want before reviewing. A cheaper model for reviews
saves cost: set it as the profile's *Reviewer Model*.

## Storage

Reviews and threads are stored with the story part, so they are part of [book backups](../books/backups.md) and copies.
[Branch Story](../books/branches-and-story-tree.md#branching-from-an-earlier-part) doesn't copy them. Profiles are
stored in your user settings.
