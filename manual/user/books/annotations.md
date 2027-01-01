---
label: Annotations
order: 95
---

# Annotations

An **annotation** is a note for you about a passage of a part: *weak scene*, *timeline is wrong*, *revisit*. It works like
a comment in a word processor: the text of the story stays clean, the passage is only marked, and the note lives next to
it. Notes can also come from a model or from an [extension](../extensions/index.md) that checks the story.

An annotation is **for the author**. It is not sent to the model unless you say so for that note, see
[Giving a note to the model](#giving-a-note-to-the-model).

## What an annotation is

| | |
|---|---|
| **Passage** | The words the note is about, or the **whole part**. |
| **Note** | What you want to remember. |
| **Type** | An optional word you choose (*continuity*, *style*, *pacing*...). |
| **Source** | Who wrote it: you, a model (*AI*), an *agent* or an *extension*. The mark in the text has a different colour for each. |
| **Status** | *Open*, *Resolved*, *Dismissed* or *Orphaned*. Only open notes are marked in the text. |

A part can have any number of annotations, also on overlapping passages.

## Making an annotation

**On a passage.** Select the words in the text of the part (they can have formatting, the selection does not have to be
exact), then **right click** it (a long press on a phone) and choose **Annotate selection**, or press its [key](story-editor.md#keyboard-shortcuts) (`a`). The window shows the passage; write the note, an
optional type, and whether the model gets the note, and **Save**. The menu (☰) of the part has no such item: opening it takes the selection away. The right click menu has **Annotate selection**, [**Redraft selection**](story-editor.md#redrafting-only-a-passage) and **Copy**, and replaces
the one of the browser on the text of a part, so it has **Copy** too. While the part is being edited, the selection in the
editor is used: the edit is saved first.

**On the whole part.** Choose **Annotate part** in the menu of the part.

**With a model.** Choose **Annotate with AI**, see [below](#letting-a-model-annotate).

**From the command line** (and for extensions): [`/create-annotation`](../commands/index.md#annotations).

![The right click menu of the text of a part](../../images/story-text-menu.png)

![The window of a new annotation](../../images/annotation-dialog.png)

## Reading the annotations

A passage with an open note is underlined with a **wavy line**, coloured by who wrote the note (blue you, orange a
model, green an agent, red an extension). A note inside another one is underlined lower, so both can be seen.

![The note of an underlined passage, opened at the mark](../../images/annotation-popover.png)

- **Click the underlined text** to see the notes that cover that point (all of them where passages overlap). They open
  next to the text; on a phone tap the passage.
- A **speech bubble with a number** in the header of a part counts the notes of the part that need a look. Click it to
  see them all, also the ones about the whole part and the ones that lost their passage.
- In the **margin** (the cogs menu of the story, **Annotations in the margin**; desktop only, and remembered for you) the notes of every part stand in a column
  left of its text, in the order of their passages, instead of in the popover. The note under the pointer and its underlined passage light up together, and a click on
  a passage brings its note into view. The notes are the same ones (resolve, edit...); resolved and dismissed notes are not shown there, as they are not underlined.
- The **Annotations** tab lists the notes of the whole book, grouped by part in the order of the story, with a filter
  (*Need a look*, *Closed*, *All*). **Show in story** (or the number of the part) takes you to the part.

![The notes in the margin of a part](../../images/annotations-margin.png)

![The Annotations tab](../../images/annotations-tab.png)

Each note shows who wrote it, its type, its status, the passage, the note and these actions:

| | |
|---|---|
| ✓ **Resolve** | The problem is dealt with. The note leaves the text and stays in the list. |
| ✗ **Dismiss** | The note is not worth dealing with. Same. |
| ↶ **Reopen** | Brings a closed note back. |
| ✎ **Edit** | Changes the note and the type. |
| 🗑 **Delete** | Deletes the note; it can be restored from the [trash](../trash.md). |
| **Give to the model with the part** | See below. |
| **Attach to selection** | For a note without a passage: select text in the part, then click it. |

## Annotations follow the text

You do not have to care where a note is when you edit. Marginalia keeps the passage of each note with the words it
was about:

- text added or removed **before** the passage moves it;
- an edit **inside** the passage makes it longer or shorter;
- words you type **right at the start or end** of the passage are outside of it;
- fixing a typo in a one word passage keeps the note on that word.

When the passage is **deleted** or rewritten so that it can't be found, the note becomes **Orphaned**. It is kept: attach
it to another passage (**Attach to selection**), dismiss it, or delete it. If you bring the words back (undo), the note
finds its passage again.

When a part is **generated again** the text is new, so the notes find their passages again by the words they quoted;
the ones whose words are gone are orphaned. When two parts are [merged](story-editor.md#merging-a-part-into-the-previous-one), the notes of the later one move to
the merged part. A **branch** of a part copies its notes. Notes are part of [backups](backups.md), copies of a book and
exports of a backup.

## Letting a model annotate

**Annotate with AI** in the menu of a part asks a model to review it. You say what to look for (*flag continuity errors*,
*weak dialogue*, *contradicts the lore*; empty uses what the book, its folder or your settings
[set once](prompts.md#annotate-prompt), else the task of the prompt), choose the model, and **Annotate**.

The model reads the part like the [redraft](story-editor.md#redrafting-a-part) does: the part, the story before it (older
story as [summaries](summaries.md)), as much of the story after it as fits, the lore and the style of the book, and the
notes the part already has so it does not repeat them. It never gives positions: it **quotes** the passage, and Marginalia
finds the quote in the text. A quote that is not found is not lost: the note is proposed as a note about the whole part,
marked *not found in the text*.

**Nothing is added to the book until you accept.** The notes the model proposes are listed with a check box each (all
checked); uncheck the ones you do not want and choose **Add the selected annotations**.

The window does not block the story on a computer, and it can be folded into the corner of the page while the model works, see
[Working beside the window](story-editor.md#working-beside-the-redraft-and-annotation-windows).

| Option | |
|---|---|
| **Model** | The model that reviews. Empty is the **Default model for annotating** from your [settings](../account.md#general-settings), else the model of the book. Reviewing is analysis, so this is often not the model that writes the prose. |
| **Answer format** | *Automatic* (structured, when the model can answer in JSON), *Structured (JSON)*, *Text blocks* (for models that do not keep to a format) or *Free critique, then extraction* (the model writes a free review, a second model, usually a cheaper one, turns it into notes: choose it under **Model that extracts the notes**). |

![The notes a model proposes for a part](../../images/annotate-ai-proposals.png)

**A range of parts (batch).** **Annotate with AI** in the menu of a part reviews that part only. To review several, open the
settings menu (⚙) of the story and choose **Annotate a range of parts with AI** (on a phone too). It is the same window with
**From part** and **To part** to choose (both are required, **Annotate** waits for them; it does not matter which
is the earlier; only parts with a text are listed). **Annotate** then reviews the parts of the range one after another, with the same instructions, answer
format and model, each read with the story around it like a single part. The proposals are listed under the number of
their part, all checked, and **Add the selected annotations** adds each to its own part. **Stop** stops the part in progress
and starts no more; what was found until then stays in the list. A part whose answer can't be read or that does
not fit the context of the model is skipped (the window says which) and the run goes on; a failure of the model ends the run.
Every part is a request to the model, so a long range costs as many requests (and tokens).

![Annotating a range of parts: the proposals are listed under the number of their part](../../images/annotate-ai-batch.png)

**Facts from extensions.** An [extension](../extensions/index.md) that knows more about the story than its text says can give that to the
reviewer, which then marks the passages that contradict it as continuity errors. The [Knowledge Tracker](../extensions/knowledge-tracker.md#annotating-with-what-the-characters-know)
does: it tells the model what each tracked character of the part knew when the part begins, so a character who uses a name they never
heard is noted. The facts are in the built-in [annotate prompt](prompts.md#annotate-prompt) (a prompt of your own has to use
`{%{{{facts}}}%}`); with no such extension the prompt is as it was.

If an answer can't be read, Marginalia tells the model what is wrong and asks again, as many times as the
**Retries** of the AI (2 unless you changed it, see [models](../inference-providers.md)); if it still can't be read, the
model's answer is shown so the work is not lost. The prompt is the [annotate prompt](prompts.md#annotate-prompt).

### Annotating every new part automatically

The settings menu (⚙) of the story has **Automatic annotation** (on a phone too; a check mark shows that it is on). It makes the
book review each part right after it was generated, and optionally redraft it. The settings are stored with the book:

| Option | |
|---|---|
| **Model**, **Protocol** | The model that reviews. Empty is the model of the book (not the **Default model for annotating** of your settings, which the window you open yourself starts with). |
| **What to look for** | The instructions, as in **Annotate with AI**. Empty uses what the book inherits (see [Annotate prompt](prompts.md#annotate-prompt)), else the task of the prompt; when you start with it empty, the field then shows the text that was used. |
| **Annotate every generated part automatically** | Turns it on. After a part was generated (a new part, a swipe or a regeneration; not one that was stopped or failed) the model reviews it **at once**, without a window: the [panel of the runs](story-editor.md#the-panel-of-the-runs) shows it as a step of [what follows the part](story-editor.md#what-follows-a-generated-part). |
| **Add the annotations without asking** | When the model is done, the notes it found are added. Without it the annotation window opens with the proposals (in the page you generated in; from **Review** in the panel in any page) and waits for you to choose them, as when you start it yourself. |
| **Then redraft the part to address the annotations** | Only with the one above. After notes were added the model [redrafts](story-editor.md#redrafting-a-part) the part, with the open annotations of the part and no instructions of its own. It writes with the model of the book and does not touch summaries: the part is new, no summary describes it. When the model found nothing, the part is redrafted only if it has an open note with **Give to the model with the part** checked, such as one you wrote while the model was reading. |
| **Apply the redraft without asking** | Only with the redraft. When the model is done the redraft replaces the text of the part and the notes it dealt with are marked resolved. Without it, or when you changed the part while the model wrote, the redraft window opens with the result and waits for you. |

The redraft window that waits for you has two tabs: **Redrafted text** (the text, its reasoning and the differences against the part) and **Original text with annotations** (the part as it was, with the passages of the open notes marked as in the story, and the notes under it; click a mark to jump to its note, or point at either to light up both). Look at the original to see what the model was asked to deal with, change the text or apply it.

![The settings of the automatic annotation](../../images/annotate-auto.png)

**Closing a window that waits for you, or Stop in the panel, ends what follows the part.** Nothing more is added or applied, and
the later steps (a translation, the audio) are not run; the panel's message names them, so you can do them by hand. What was already
added or applied stays. While the redraft runs, a new part can't be generated (it would continue from the old text); while the notes
are being made, it can.

Every generated part costs at least one more request to the model (two with the redraft). If you generate with a local server that keeps only one prompt in its cache,
the review replaces the story in it and the next generation has to read the story again: choose another **Model** for the review, or
a second server.

## Watching for phrases

A **phrase watch list** names the words you don't want in the prose: clichés (*a shiver ran down her spine*, *tapestry*), the tics of
a model, a name you dropped. A part is checked for them **without a model**, and every place a phrase is found becomes an annotation of
that passage (its source is *Phrase watch list*, and the entry it matched is named with it). From there it is a note like any other:
let the [redraft](#redrafting-to-address-the-notes) deal with it, or **Dismiss** a hit that is fine (in dialogue, say).

![The phrase watch list of a book](../../images/phrase-watch-dialog.png)

The phrases are not banned from the model's output. A ban would only stop a phrase after it has started and would push the model to the
nearest synonym; a note on the finished text lets the passage be rewritten as a whole.

**Where the lists are.** Your settings have a tab **Phrase watch list** with your list, which every book uses; a
[folder](folders.md#folder-settings) adds a list for the books in it and the folders below it, and a book its own, in **Phrase watch
list** of the settings menu (⚙) of the story. The lists add up. An entry with the same phrase as an inherited one replaces it (to give it
another template, say), and one marked **Off here** takes it out for that folder or book; the inherited phrases are listed under your own,
each with **Switch off here**.

**How a phrase is found.** Without regard to case and only as whole words (*tapestry* is not found in *tapestries*); any space or line
break matches any other, and straight and curly quotes and apostrophes match each other. Check **Regular expression** to write a
[regular expression](../regular-expressions.md) instead, also without regard to case. An expression that can't be used is refused when
you save. At most 100 notes are made in one part.

**Annotation templates.** What a note says is an **annotation template** of your settings (the same tab): a name, the **Note**, where
`{%{{{match}}}%}` is the words found and `{%{{{phrase}}}%}` the entry of the list, a **Type** (the colour of the mark) and **Give to the model
with the part** (see [Giving a note to the model](#giving-a-note-to-the-model)). Each entry of a list picks one; an entry without one
gets a built-in note (*Watched phrase: "…"*), with no type, not given to the model.

**When the parts are checked.** In **Phrase watch list** of the book:

| Option | |
|---|---|
| **Annotate the watched phrases in every generated part** | After a part was generated, it is checked right after the [automatic annotation](#annotating-every-new-part-automatically) (a step of [what follows the part](story-editor.md#what-follows-a-generated-part), whether the automatic annotation is on or not). When the book also redrafts automatically (**Add the annotations without asking** and **Then redraft the part…** of the automatic annotation), the redraft deals with these notes too; a redraft applied without asking is checked again, and when it wrote a phrase back in it is redrafted again, three times at most (the hits of the last one stay as notes for you). The parts an [agent](../agents.md) writes are checked too. |
| **Save and scan the story** | Saves the list and checks the parts of the active branch now, for a book that is already written: all of them, or the ones from **From part** to **To part** (the numbers of the parts on the branch). The command `/scan-phrases [from to]` does the same. |

A place that already has a note of the list for the same phrase gets no second one, also when you dismissed it, so the story can be
scanned again after it changed. A resolved note does not count: when the phrase is still there (a redraft wrote it back in), it gets
a new note. The annotation templates belong to your settings: a book exported with what it inherits takes
the phrases along, and on another installation their notes are the built-in one.

## Giving a note to the model

Check **Give to the model with the part** on a note and it becomes a note to the model too: the notes of the parts that are
in the prompt go into the master template as `{%{{{annotations}}}%}` (the built-in template has a block *Author's notes on the
story*; a template of your own has to use the variable). Only **open** notes with this check are given, and only for the
parts that fit into the prompt. Use it for what the model should keep in mind while it continues (*this character is hiding
the letter*), not for editing remarks.

## Redrafting to address the notes

When a part has open notes, the [redraft](story-editor.md#redrafting-a-part) window has a check box **Deal with the open
annotations of the part**. Checked, the model gets the notes (the passage and the note) together with your instructions and
rewrites the part to deal with them; when you **Apply** the redraft, those notes are marked resolved. In the
[redraft of a selection](story-editor.md#redrafting-only-a-passage) only the notes whose passage overlaps the selection are
given.

## Commands

[`/list-annotations`](../commands/index.md#annotations), `/get-annotation`, `/create-annotation`, `/update-annotation`,
`/resolve-annotation`, `/reattach-annotation` and `/delete-annotation` work with the notes from the command line.
Extensions can use the same commands. [`/generate-annotation <part>`](../commands/index.md#annotations) is **Annotate with AI** as a command: the model reviews the part with the model of the book
(an agent uses its own model when *Write the book with the model of the agent* is on; `profile` picks another model profile of the agent), with the instructions, answer format and prompt of the book, and every note it finds is added at once,
since there is nobody to pick them. It is one request to the model, so it runs alone and costs tokens.

## Annotations and agents

An [agent](../agents.md) reads and writes annotations with the same commands: it can annotate a whole book (*continuity*, *style*...), resolve notes it dealt with, edit
or delete them. It works on a copy of the book, so nothing reaches your notes until you [review the result](../agents.md#reviewing-the-result):

- A note the agent made is a line **Annotation - Added**, one it resolved, dismissed or rewrote is **Changed** (with the note, type, status and *give to the model* as the
  fields, each with its own **Take this change** box), one it deleted is **Deleted**. The notes of a part the agent deleted go with the part and have no lines.
- The line says in which part the note is (`3: ` and the start of the note); **Show in the copy** opens the part in the agent's copy. A note on a part the agent wrote needs
  that part: ticking the note ticks the part too.
- **Only annotations** above the list ticks the notes alone. The passage of a taken note is the same one when the text of the part is the same; when you take the
  agent's new text of the part, or your own text differs, the note finds its words again in the text of your book and, when it can't, becomes a note about the whole part.
- A note you wrote while the agent was paused comes into its copy when it resumes (and a note you resolved is resolved there), so it knows about it; a note you and the agent
  both changed is a conflict like any other.
