---
label: Book prompts
order: 70
---

# Book prompts

The **Prompts** tab of a book holds the texts Marginalia builds the prompt from: two templates, the narrative settings
and the summary and redraft prompts. They decide the voice of the book far more than the model settings do.

![The Prompts tab](../../images/book-prompts.png)

## Defaults and book values

Every field is optional. An empty field is inherited: from the nearest [folder](folders.md) above the book that sets it, else
from the default in **Settings → Templates** (see [Account & settings](../account.md)), and when that is empty too, the
built-in default, in the [prompt language](../account.md#prompt-language) of your settings. The value it inherits is shown in grey in the empty field.

So set what all your books share in *Settings*, what a series shares in its folder, and only what is special to a book on its
*Prompts* tab. Changes are saved as you type.

### Inherited settings

Under an empty field a line says where its value comes from, so it is clear why the book writes the way it does:

- *Inherited from the folder "Sci-fi"* - a [folder](folders.md#where-the-settings-of-a-book-come-from) sets it (the nearest one
  above the book is named),
- *Inherited from your settings* - the value of *Settings → Templates*,
- *Built-in default* - nothing sets it.

![The Prompts tab of a book in a folder](../../images/book-prompts-inherited.png)

The same fields are in the settings of a folder, with the same lines. A blank text counts as not set. Because the lookup is
done when the prompt is built, moving the book to another folder, or changing the folder, changes the next part you
generate.

### Settings of extensions

An [extension](../extensions/index.md) can add settings that books and folders inherit the same way (for example the medium a
chat about the book treats it as). They are in an **Extension Settings** section below the prompts, in the *Prompts* tab of a book
and in the settings of a folder, one **collapsible panel per extension** (all closed, except the first one that has something set, so a value you put in is not hidden). They work like the fields above: an empty field is inherited from the
folders above the book, then from the extension's own settings in *Settings → Extension Settings*, then from its default, and the
line under the field says which. The templates of the [export formats](export.md#title-page-template) (title page, front matter, authorship statement) are in the same section,
one panel per format. A value you set for an extension stays with the book or the folder when the extension is not loaded.

Each field has a hints popover with **Insert Default Template**, which copies the default into the field as a starting
point for your own version. The template fields also list the **Available Template Variables** and the
**Available Macros**.

![The hints popover of a template field](../../images/template-hints.png)

## The fields

| Field | Used in | |
|---|---|---|
| **Master Template** | system message | The frame of the prompt: the model's role, and where the lore, narrative settings and summaries go. A template. |
| **Point of View (POV)** | master template | The narrative voice, e.g. *First person*, *Third-Person Limited*. Plain text. A single part can have [another one](story-editor.md#another-point-of-view-for-one-part). |
| **Tense** | master template | e.g. *Past Tense*, *Present Tense*. Plain text. |
| **Style** | master template | Style and tone guidelines for the prose. Plain text. |
| **Default User Prompt** | last message | The request for the next part, built from the [turn instructions](story-editor.md#writing-the-next-part). A template. |
| **Default Summary Prompt** | summaries | The request for a [summary](summaries.md). A template. |
| **Default Meta Summary Prompt** | meta summaries | The request for a [meta summary](summaries.md#meta-summaries), which merges summaries. A template. |
| **Redraft System Prompt** | redrafts | The system message of a [redraft](story-editor.md#redrafting-a-part): the directives, the narration and the summaries. A template. |
| **Redraft Prompt** | redrafts | The last message of a redraft, the request itself: the lore the lorebooks give the part now (so an edit of an entry reaches the redraft; the lore the part was written with only when the book has no lorebook), the story after the part, the part and the instructions. A template. |
| **Redraft Shorter Prompt**, **Redraft Longer Prompt** | redrafts | The sentence added after your instructions when the [redraft](story-editor.md#redrafting-a-part) window is set to **Shorter** or **Longer**. Plain text, not a template. Empty is the built-in text. |
| **Annotate System Prompt** | annotating | The system message of a request for a model to [annotate](annotations.md#letting-a-model-annotate) a part. A template. |
| **Annotate Prompt** | annotating | The last message of the request to annotate. A template. |
| **Annotate Instructions** (*What to look for*) | annotating | What the model looks for when it annotates (*flag continuity errors*, *weak dialogue*), the text of `{%{{{annotateInstructions}}}%}` of the annotate prompt. Plain text. Set it here, in a folder or in *Settings → Templates*, and the *Annotate with AI* window starts with it. |
| **Impersonate Prompt** | drafting instructions | The request for a model to [draft the instructions](story-editor.md#drafting-the-instructions) of the next turn in your place. A template. |

*Point of View*, *Tense* and *Style* are inserted into the master template as they are; macros don't work in them.

A template with a syntax error is not saved; a warning shows the error.

## Templates

Templates are text with placeholders in double curly braces. Each template gets its own variables:

| Template | Variables |
|---|---|
| Master Template | `{%{{{backgroundLore}}}%}` (activated lorebook entries), `{%{{{narrativePov}}}%}`, `{%{{{narrativeTense}}}%}`, `{%{{{style}}}%}`, `{%{{{summaries}}}%}`, `{%{{{annotations}}}%}` (the notes you gave to the model) |
| User Prompt | `{%{{{sceneSetting}}}%}`, `{%{{{povCharacter}}}%}`, `{%{{{presentCharacters}}}%}`, `{%{{{instructions}}}%}`, `{%{{{narrativePovOverride}}}%}` (the [point of view of this part](story-editor.md#another-point-of-view-for-one-part), empty when it is the one of the book) |
| Summary Prompt | `{%{{{backgroundLore}}}%}` (the lore the lorebooks give the part now), `{%{{{text}}}%}` (the parts to summarize) |
| Meta Summary Prompt | `{%{{{backgroundLore}}}%}` (as above), `{%{{{summaryBlocks}}}%}` (the summaries to merge) |
| Redraft System Prompt, Redraft Prompt | `{%{{{text}}}%}` (the part), `{%{{{redraftInstructions}}}%}` (what you want changed), `{%{{{previousStory}}}%}`, `{%{{{summaries}}}%}`, `{%{{{followingStory}}}%}`, `{%{{{backgroundLore}}}%}`, `{%{{{narrativePov}}}%}`, `{%{{{narrativeTense}}}%}`, `{%{{{style}}}%}`, and the turn the part was written from: `{%{{{sceneSetting}}}%}`, `{%{{{povCharacter}}}%}`, `{%{{{presentCharacters}}}%}`, `{%{{{instructions}}}%}`, and `{%{{{annotations}}}%}` (your open notes on the part, empty unless you ask for them in the redraft window), and for the [redraft of a selection](story-editor.md#redrafting-only-a-passage) `{%{{{selection}}}%}` (the selected text; empty when the whole part is redrafted), `{%{{{selectionBefore}}}%}` and `{%{{{selectionAfter}}}%}` (the text of the part around it) |
| Impersonate Prompt | `{%{{{impersonateInstructions}}}%}` (your guidance), `{%{{{outline}}}%}` (the plan of the story a caller gives, e.g. the current chapter of the Arc Outline), `{%{{{previousStory}}}%}`, `{%{{{summaries}}}%}`, `{%{{{backgroundLore}}}%}` (the lore of the last part), `{%{{{instructionExamples}}}%}` (your instructions of the last three parts, oldest first), `{%{{{narrativePov}}}%}`, `{%{{{narrativeTense}}}%}`, `{%{{{style}}}%}`, and the turn the instructions are for: `{%{{{sceneSetting}}}%}`, `{%{{{povCharacter}}}%}`, `{%{{{presentCharacters}}}%}` |
| Annotate System Prompt, Annotate Prompt | The variables of the redraft prompts, with `{%{{{annotateInstructions}}}%}` (what you want looked at) instead of `{%{{{redraftInstructions}}}%}`, `{%{{{annotations}}}%}` (the notes the part already has), `{%{{{facts}}}%}` (what extensions know about the story at the part, for example what the characters know; empty without such an extension) and `{%{{{outputFormat}}}%}` (how the model is told to answer) |

A section prints its content only when the variable is not empty, so the prompt has no empty headings:

{%{
```handlebars
{{#sceneSetting}}Current Location & Time: {{.}}{{/sceneSetting}}
```
}%}

`{%{{{.}}}%}` inside a section is the variable's value. With an empty *Scene Setting* the whole line is left out.

All templates can also use the SillyTavern-compatible **macros**, such as `{%{{{user}}}%}` (the point of view
character), `{%{{{description}}}%}` (the book's description), `{%{{{random::a::b}}}%}`, `{%{{{getvar::name}}}%}` and
`{%{{{setvar::name::value}}}%}`. See [Templates & macros](../templates/index.md) for the full syntax and the macro
reference.

## Master template

The master template becomes the **system message**, the first message of the prompt. The built-in default has these
blocks:

1. **System role** - the model is an author continuing the story.
2. **World & lore context** - the activated [lorebook](../lorebooks/index.md) entries (`backgroundLore`).
3. **Writing style & mechanics** - point of view, tense, style, and general prose rules.
4. **Summary of story so far** - the [summaries](summaries.md).
5. **Author's notes on the story** - only when you gave [notes to the model](annotations.md#giving-a-note-to-the-model).

If the [inference provider](../inference-providers.md#general-settings) has a jailbreak prompt enabled, it is put
before the master template.

## User prompt

The user prompt is the **last message** of the prompt: the request for the part to write. It is filled from the
*New Turn Instructions* (or the *Turn Details* for *Regenerate* and *Swipe*). The built-in default asks for the next
section with the point of view character, location, characters present and the plot instructions, followed by rules:
no new characters unless requested, follow the instructions, keep the continuity, and output only the story text.

Lorebook entries with the insertion mode *Before User Prompt* are put right before it; see
[Entries & activation](../lorebooks/entries.md).

## Redraft prompt

The [redraft](story-editor.md#redrafting-a-part) of a part is one request made of two prompts: the **Redraft System Prompt** is the
system message, the story before the part follows it as the earlier messages of the conversation (the parts as the answers of the
model, like a generation sends them), and the **Redraft Prompt** is the last message from the user. The built-in default tells the
model to apply your instructions, keep what you did not ask to change, stay consistent with the story before and after the part,
keep the voice, and answer with the redrafted part only. Both prompts have the same variables; `{%{{{previousStory}}}%}` is only a
note that the story follows as messages. Keep in the system prompt what stays the same from one redraft to the next and in the
last prompt what changes (the lore, which is not the same for every part, the story after the part, the part, the instructions): a server that remembers the prompt it read can then
reuse most of it. Your own version of the last prompt should keep the variables it needs: without `{%{{{text}}}%}` the model does
not see the part. Each prompt follows the rule of all prompts: the book's field, else the one in *Settings → Templates*, else the
built-in one.

When you redraft only a [selected passage](story-editor.md#redrafting-only-a-passage), the same prompt is used with
`{%{{{selection}}}%}` filled: the built-in default then shows the part with the passage between `[[PASSAGE TO REDRAFT]]` and
`[[/PASSAGE TO REDRAFT]]` and tells the model to answer with the text that replaces the passage only. A prompt of your own
that does not know `{%{{{selection}}}%}` makes the model answer with the whole part, and the whole answer then replaces the
selection; add a `{%{{#selection}}%}...{%{{{/selection}}}%}` block (and `{%{{{^selection}}}%}` for the other case) to handle it.

## Redraft shorter and longer

The **Length** choice of the [redraft](story-editor.md#redrafting-a-part) window (**Same length**, **Shorter**, **Longer**) does not
touch the redraft prompts: for **Shorter** the text of **Redraft Shorter Prompt** (for **Longer** the one of **Redraft Longer
Prompt**) is added after what you wrote in *Instructions for the redraft*, in the place of `{%{{{redraftInstructions}}}%}`, so it also works with a redraft prompt of your
own. With empty instructions it is the only instruction. The two texts follow the rule of all prompts: the book's field, else the
nearest folder above it that sets one, else the one in *Settings → Templates*, else the built-in text, which asks for roughly a third to a half
less (more: half again to twice as long) without changing what happens.

## Annotate prompt

When a model [annotates a part](annotations.md#letting-a-model-annotate) it gets the same kind of request as a redraft: the
**Annotate System Prompt** as the system message, the story before the part as earlier messages and the **Annotate Prompt** as the
last message. The built-in default makes the model an editor: it finds the passages that have a problem in the sense of your
instructions, quotes each one letter for letter, and writes a short note for you, without praise or filler and without
repeating the notes the part already has. When an extension gives [facts about the story](annotations.md#letting-a-model-annotate) (the
Knowledge Tracker: what the characters know), the default prompt shows them as *Established facts* and the editor flags what contradicts
them. The prompt has the variable `{%{{{outputFormat}}}%}` where the way of answering is
described (JSON, text blocks or a free review, it depends on the answer format you choose); keep it in a prompt of your own, or the
model is not told how to answer. Both annotate prompts follow the rule of all prompts: the book's field, else the one in
*Settings → Templates*, else the built-in one.

**What to look for** (*Annotate Instructions*) follows the same rule, so you can set it once: in *Settings → Templates* for all your
books, in a folder for the books in it, or in the *Prompts* tab for one book. The *Annotate with AI* window shows what applies as the
grey text of its field and says where it comes from; leave the field empty to use it, type something to replace it for that
run, or click the info icon of the field and **Fill default** to copy what applies into the field and edit it for that run. Nothing set anywhere is the default task of the prompt. The same goes for the automatic annotation and the
`/generate-annotation` command.

## Impersonate prompt

When a model [drafts the instructions](story-editor.md#drafting-the-instructions) of the next turn it gets one request, sent as the only
message like the redraft. The built-in default asks the model to write what you would type into *Instructions*: a plot
specification of the next part (what happens, who does what, where the part stops) that develops your guidance and follows the plan,
continues the story from where it ended, is written like your own earlier instructions, and is not the prose itself. Without guidance
it continues the story where it leads. Your guidance is where the prompt puts `{%{{{impersonateInstructions}}}%}`; keep it in a prompt of
your own. The impersonate prompt follows the rule of all prompts: the book's field, else the *Impersonate Prompt* in *Settings →
Templates*, else the built-in one.

## How the prompt is put together

```
system     jailbreak (if enabled) + master template
user       [ Generate story. ]
assistant  part #1
user       [ Generate more story. ]
assistant  part #2
...        (as many earlier parts as fit)
user       lore "Before User Prompt" + user prompt
```

Earlier parts are sent as the model's own answers, so it continues them in the same voice. When the story is longer
than the [context limit](../protocols.md#limits), the oldest parts are left out first; [summaries](summaries.md)
keep them in the story in condensed form.

**Show Prompt** in the menu of any part shows the exact prompt that part was written from. **Compare Prompt** puts it next to
the prompt of an earlier part and shows where they first differ, which is where a server's [prompt cache](../prompt-cache.md#compare-prompt) ends.

## Tips

- Put rules that apply to every part (no new characters, length, formatting) into the user prompt: being the last
  message, it has the strongest effect.
- Put lasting facts about the world and characters into the [lorebook](../lorebooks/index.md), not into *Style*.
- Ask for a length in the instructions ("about 800 words") rather than relying on the response limit, which cuts the
  text off.
- After changing a template, generate a part and check it with **Show Prompt**.
