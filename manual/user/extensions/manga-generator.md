---
label: Manga Generator
order: 8
---

# Manga Generator

Turn your story into a manga: the model adapts parts of the book into a script of pages and panels, and then writes image
generation tags for every panel - ready for Stable Diffusion, Forge, Midjourney and the like. It can also translate the script
into another language, and [draw the pages](#drawing-pages): panels by image models, with frames and speech bubbles. It is a port of the
[MangaGenerator](https://github.com/Enerccio/SillyTavern-MangaGenerator) extension of SillyTavern.

## Opening it

Choose **Manga Generator** in the settings menu (⚙) of the [story editor](../books/story-editor.md). One large window opens;
nothing is added to the story screen itself. You can drag the window and resize it.

## Mangas

A book can have several mangas, shown as tabs at the top of the window. The buttons next to the tabs add a manga (+),
rename it, move it to the left or right and delete it. A manga is kept with the book, so it is in the book's backups and
copies.

Below the tabs are the settings of the open manga:

| Setting | What it does |
|---|---|
| Model and protocol | What the requests go to. The book's own by default; the last choice is remembered. |
| Token budget | How long a script the model is asked for (`{{tokenBudget}}` in the prompt). |
| Pages per section | How many pages the model is recommended to make of a section (`{{pageCount}}` in the prompt). Empty is *Automatic*: as many as the parts of the section fill, no more than the token budget has room for. |
| Parts per section | How many parts of the story a new section adapts. |
| Context before / after | How many more parts before and after those a new section gives the model as the background. |
| Script prompt, Tags prompt | Replace the built-in prompts of this manga. **Reset to default** brings the built-in text back. |
| Additional rules | Put in place of `{{additionalRules}}` in the script prompt, for rules of your own (no sound effects, a style...). |
| Translation | The language the scripts are translated into, what is translated, your requirements, *Auto-translate* and the translation prompt, see [Translation](#translation). |
| Copy all | Copies every script of the manga, then every translation, then every tags text, to the clipboard. |
| Continuous mode | Generates the manga on its own, see [Continuous mode](#continuous-mode). |

## Settings

*Settings → Extension Settings → Manga Generator Settings* holds what a **new** manga starts with: the token budget, the pages and parts
per section, the context before and after, the script prompt, the tags prompt and the additional rules, the translation settings
(target language, what to translate, translation requirements, *Auto-translate* and the translation prompt) - and a text put before every
request, for instructions that hold for all of your mangas. A prompt left empty, or unchanged, is the built-in one. A manga you made
already keeps its own settings. It also holds the [drawing profiles](#drawing-profiles). The panel is saved with the **Save** button of the *Settings* page.

### Prompts are templates

The prompts of the script, the tags and the translation, also those of one manga or one section, and the prompts of the [drawing profiles](#drawing-profiles) are templates like those of the
[prompts of a book](../templates/index.md), with conditions such as `{%{{{#if additionalRules}}}%}` and the macros. The info icon of a field lists the variables of that prompt and the macros, and puts the text that
is used without your own into the field. A name the prompt doesn't know is named under the field, a mistake in the template is marked, and a request with such a prompt tells the mistake and is not sent.

## Sections

**Add section** adds a section for the parts of the story that follow the last section (the first one starts with part 1).
Parts are numbered from 1 like in the outline. A section shows:

- **Adapt from part / to part** - the parts the model turns into panels,
- **Context from part / to part** - the parts the model reads; the ones outside the adapted range are only the background
  (earlier events, or what comes next), and the model is told not to adapt them. Change any of the four numbers whenever
  you want a different slice.
- **Pages** - the recommended number of pages of this section; empty takes the one of the manga. The next script you generate
  uses it. It is a recommendation: the model may make a few more or fewer.

Each section has three views, **Script**, **Tags** and **Translation**:

1. **Generate script** streams the script into the section. A reasoning model's thinking is shown above it
   (*Thought for 12.3 s*). The script continues the page numbers of the section before it and does not repeat what that
   script already covers.
2. Switch to **Tags** and **Generate tags**: for each panel of the script, tags for the characters and the scene.
3. Switch to **Translation** and **Translate**: the script in the language of the manga, see [Translation](#translation).

![The Manga Generator window with the script of a section](../../images/plugin-manga.png)

Each text can be **edited** by hand (the pen), **copied**, and a generation can be stopped with **Abort** - what the model
wrote so far is kept. Sections generate independently, so you can start several; while any model is writing, sections
cannot be deleted and mangas cannot be changed.

![The same section on the Tags view](../../images/plugin-manga-tags.png)

**Override** gives one section its own script prompt, tags prompt or additional rules, or a **Rules addendum** that is added to
the rules of the manga instead of replacing them. The eye shows the exact request the model would get, with its size.

## Translation

The translation is a pass of its own: it reads the script of a section (as it is now, also when you edited it) and writes it again in
another language. The tags are not translated - image generators read English tags. **Translation** in the settings of the manga
sets:

![The translation of a manga: German, dialogue only, with requirements](../../images/plugin-manga-translation-settings.png)

| Setting | What it does |
|---|---|
| Target language | The language the translation is written in, named as the model should read it: *English*, *Brazilian Portuguese*, *Japanese*... Nothing is translated while it is empty. |
| What to translate | **Dialogue only** - the lines the characters say aloud; **Everything on the page** - the dialogue, the thoughts, the captions, the signs and the sound effects, what a reader sees lettered on the page; **The whole script** - also the page titles, the labels, the layout and camera notes and the descriptions of the panels. What is not translated stays as the script has it. |
| Translation requirements | Your own requirements, put in place of `{{translationRules}}` in the translation prompt: how to translate the names (keep them, transcribe them, use a given form), whether to keep honorifics like *-san*, how to render a term of the world. |
| Auto-translate | When it is on, the translation runs by itself right after a script is generated (by *Generate script* or by the continuous mode). When it is off, you translate a section with **Translate** in its *Translation* view. |
| Translation prompt | Replaces the built-in prompt of the translation for this manga. `{{targetLanguage}}`, `{{translationScope}}` (the instructions of *What to translate*) and `{{translationRules}}` are replaced. |

The request of the translation has the script of the section and the translation of the section before it, so that the names and
terms are translated the same way all through the manga; it has no story text and no lore. A section is translated with the model
and protocol of the manga. The translation can be edited, copied and stopped like the script, and the eye shows its request.

![The Translation view of a section: its dialogue in German](../../images/plugin-manga-translation.png)

## Continuous mode

**Continuous mode** (next to *Add section*) lets the manga write itself, one kind of text at a time, so the model gets the same prompt
again and again (and a server that keeps a prompt cache can reuse it: the script, the tags and the translation each have a
[session id](../prompt-cache.md) of their own). Choose what it generates in the box next to the button:

- **Scripts only** - it goes through the sections in order and generates the script of every section that has none (a section with a
  script is left as it is). When all of them have one it adds a section for the next parts of the story - as *Add section* does, with
  the *Parts per section* and the context of the manga - generates its script, and goes on, until the story has no part left for another
  section.
- **Tags only** - it generates the tags of every section that has a script but no tags. It adds no section; it ends when every script has
  its tags.
- **Translations only** - it translates the script of every section that has a script but no translation, like *Tags only*. It needs the
  target language.

With *Auto-translate* on, *Scripts only* translates every script it writes before it goes on to the next section.

In each of them it ends when you press **Stop continuous mode** (the button turns into it; what the model has written so far is kept). A failure
of the model, a section with no text in its parts, or an empty answer stops it too, with a message. While it runs the sections cannot
be generated or changed by hand, and the mangas cannot be changed. Closing the window while it runs folds it into the [panel of the runs](../books/story-editor.md#the-panel-of-the-runs) and it goes on; closing it there stops it. Each section it works on is scrolled
into view. To get the scripts and the tags, run *Scripts only* first and *Tags only* after it.

## Drawing pages

**Draw pages** opens a second window that makes finished pages from the scripts of the manga. The work is shared:

| Who | Does |
|---|---|
| The planning model | writes the order of every panel from the script, finds the characters, and places the bubbles when it reads images |
| The image model of the sheets | draws the first **character sheet** of each character, from text |
| The image model of the panels | draws every panel after the sheets of its characters and the panel before it at the same place, and the sheets of further outfits |
| The checking model | compares each panel with the sheets and the order, and each sheet with the description of the character; it has to read images |
| Marginalia | numbers the reference pictures, repeats the fixed descriptions, lays out the page, draws the frames, bubbles and letters |

### Setting it up

1. Load the [Image Generator](image-generator.md) extension. Its settings hold the servers that draw. Add a backend of the type **ComfyUI** for each
   image model you want to use: at least one that draws from text for the sheets, and one whose workflow takes
   [reference pictures](image-generator.md#reference-pictures) for the panels. One workflow can do both.
2. Workflows to start with are in the folder
   [`workflows`](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/manga-generator/workflows) of the plugin;
   [Image models](#image-models) compares them. Change the file
   names of the models to yours; the number of steps is in the workflow too. Read the licence of a model before you publish what it draws.
3. Press **Drawing settings** and choose the backend of the sheets and the one of the panels. Single panels can use [another one](#another-model-for-one-panel).

| Setting | What it does |
|---|---|
| Planning model | The model of the scripts when nothing is chosen. A protocol can be chosen for it too. |
| Checking model | The planning model when nothing is chosen. A model that does not read images checks nothing. |
| Check the panels and the sheets | Turns the check off. |
| Correction rounds | How often a panel, or a sheet, with a mistake is made again before it is left to you. The best of the tries stays. A small mistake, such as the wrong shoes, is corrected once; what is left of it is a note, and the picture counts as good. |
| Keep a log | Keeps every try of a panel and a sheet with its picture; see [The log](#the-log). |
| Finish a panel before the next one of its place | A panel is checked and corrected before the next one is drawn after it. Mistakes are not handed on, but the language model and the image model take turns more often, which is slow when they share a GPU. |
| Stick figures where they are needed | The planning model places the characters where words are not enough; see [Poses](#poses). |
| Sizes | The pictures of a panel over the whole page, of one over half of it, and of a sheet. |

### Drawing profiles

A drawing profile is a way to draw: the drawing style, the prompts and the LoRAs. The **Default** is a colour manga, and there are a **Black and white manga** and
a **Western comic**. You find them in the **Drawing settings** and in *Settings → Extension Settings → Manga Generator Settings*; both change the same profiles.

- The **Default** is for every book that has no other profile. What you change there holds for all your mangas.
- Another profile uses the Default for every text that you leave empty or unchanged, and for a LoRA that is the same.
- Add a profile, or duplicate one and change what differs.
- A book chooses its profile on the tab [Characters and look](#characters-and-places); all its mangas use it, because they share the sheets.

The texts of a profile:

| Text | What it does |
|---|---|
| Drawing style | Put behind every order. A book can have its own style, on the tab *Characters and look*. |
| LoRA of the sheets, LoRA of the panels | A LoRA for each of the two image models and its strength, usually for a style; see [LoRAs](#loras). |
| Prompts | Find characters, the sheets and their check, the planning and the check of the panels. They are [templates](#prompts-are-templates). A text of the Default left empty, or unchanged, is the built-in one. |

Draw the sheets again after you change the profile: the panels take the drawing style of the sheets, so colour sheets lead to colour panels. Pictures that are there can lose their colours without being drawn again, see [To monochrome](#to-monochrome).

### Image models

No image model is the best for every panel, so the extension comes with a workflow for each of these. Add the ones you want as backends of the Image Generator,
choose one for the sheets and one for the panels, and give single panels [another one](#another-model-for-one-panel).

| Workflow | For | Good at | Weak at |
|---|---|---|---|
| `character-sheets-krea2.json` (Krea 2) | Sheets | A flat anime look | Often draws more or fewer than the two figures it is asked for |
| `sheets-and-panels-minimax-h3.json` (MiniMax H3) | Sheets and panels | Keeps who stands where, faces and clothes, also with four people; an even anime look; two clean figures on a sheet | The slowest; can't correct a part of a picture |
| `panels-flux3-klein.json` (FLUX.3 klein) | Panels | Close to the order; the best at adding one person after the other | Backgrounds look like photos; changes small things in the clothes |
| `panels-qwen-image-2.1.json` (Qwen Image 2.1) | Panels | Faces and clothes stay right | Backgrounds look like photos; poses are stiff and sometimes not the ones of the order |
| `panels-qwen-image-2.1-turbo.json` (the same with 8 steps) | Panels | Nearly as good in a third of the time | As above |
| `panels-moss-image.json` (MOSS Image) | Panels | An expressive drawing style | Often mixes up people and clothes; can't draw a panel without a reference picture |
| `panels-qwen-image-edit-2511.json` (Qwen Image Edit 2511) | Panels | Fast, a flat anime look, follows stick figures | Takes three reference pictures, so more people are drawn [in steps](#three-and-more-characters); often misses who stands where |

How long they take and how much memory of the graphics card they use, measured on one card with 32 GB with the model already loaded:

| Model | A panel | Memory at the peak |
|---|---|---|
| Qwen Image 2.1, 8 steps | 16 s | 31 GB |
| Qwen Image Edit 2511 | 18 s | 31 GB |
| FLUX.3 klein | 36 s | 26 GB |
| Qwen Image 2.1, 40 steps | 46 s | 30 GB |
| MOSS Image | 55 s | 30 GB |
| MiniMax H3 | 1 to 2 minutes, longer with more people | 31 GB |

With a smaller card ComfyUI moves parts of a model to the main memory, which takes longer. The first picture after a change of the model takes longer too.

The same three panels, each drawn by every model from the same sheets, the same order and the same seed. One picture each, so another try can turn out better or worse.

Four people in a row: the captain salutes, the girl holds her satchel with both hands, the man scratches his head, the woman stands with her arms by her sides.

![Four people in a row, drawn by six image models](../../images/plugin-manga-models-four.jpg)

Somebody behind another: the man stands behind the girl, half hidden by her, and looks over her shoulder; the captain stands on the left and looks at her.

![A man half hidden behind a girl, drawn by six image models](../../images/plugin-manga-models-behind.jpg)

Three people on a bench: the captain and the woman look at the girl in the middle, who laughs.

![Three people on a bench, drawn by six image models](../../images/plugin-manga-models-bench.jpg)

A model with photo-like backgrounds keeps them even when the drawing style asks for a flat one. If the look of the pages is to be even, draw the panels of a place with the same model.

### LoRAs

A LoRA is a small add-on to an image model. The example workflows have a place for one, with `{{lora}}` as its file and `{{lora_strength}}` as its
strength; [Choosing a LoRA](image-generator.md#choosing-a-lora) tells how to write them into a workflow of your own.

- The list has the files of the `models/loras` folder of ComfyUI. While ComfyUI does not run, the list of the last time is offered. The button next to it starts
  ComfyUI, as for an image, and reads the list; you can also type the name of a file.
- A LoRA works only with the model it was made for, and ComfyUI does not tell which one that is. Folders help, for example `krea` and `qwen`: they
  are part of the names in the list.
- The look of the pages comes mostly from the model of the panels.
- Some of the workflows also have a LoRA of their own, for example the one that draws in 4 steps. It stays whatever you choose here.
- A panel with [another model](#another-model-for-one-panel) than the one of the settings is drawn with the LoRA you last chose for that backend in the window of the Image Generator.

### Characters and places

The tab **Characters and look** belongs to the book: all its mangas and pages use the same characters, sheets and places.

- **Find characters** has the planning model list the characters and outfits of the scripts that are missing, described from the scripts and the lore. When a scene needs
  other clothes and nobody says which, as at a lake, at night or at a ball, the model chooses fitting ones; change them before you draw the sheets. Your own rules, for
  example *always say the colour of the eyes* or *no outfits for the night*, go into its prompt in the **Drawing settings**.
  You can also add one by hand. The **look** is English and goes into every panel word for word, so write what is always true: age, build,
  hair, eyes, accessories.
- The arrows next to the name put the characters into another order; it changes nothing in the pictures.
- **Export** saves a character as a ZIP file, and **Import a character** adds it to another book. See [Characters as files](#characters-as-files).
- **Outfits**: what a character wears, with the colours, and a sheet for each. Every character has a usual one; **Add an outfit** for a uniform, an
  evening dress or a costume, also for a haircut or an injury that lasts. Give it a clear name: the planning model chooses the outfit of every panel by
  it, and keeps it until the script changes it, also on the next page. You can choose another one for a panel on the tab **Panels**.
  The arrows change the order. The first outfit is the usual one: it is worn when the script says nothing else, and the sheets of the others are
  drawn after its sheet, so put one there that shows the face, the hair and the build well, without a hood or a heavy coat. The panels that are there keep their outfits.
- **Draw the sheet** draws the first sheet of a character from the look and the clothes; do it again until you like it, or upload a picture of your
  own. The sheets of the other outfits are drawn after it by the image model of the panels, so the face stays the same. When you draw the usual
  one again, draw the others again too. An outfit without a sheet looks different in every panel, so you are asked before such a page is drawn.
  The panels are drawn after the first whole figure on the sheet, the front view. Name what only the other views show, such as a bag on the back, in the clothes. In a picture of your
  own, put the front view on the left, on a plain background.
- **Sheets are checked** like the panels: the checking model compares a sheet with the description, and the sheet of a further outfit also with the
  first one. A wrong detail is corrected in the picture, anything else is drawn again, and the best try stays. The sheets of the other outfits wait until
  the first one is finished. See [Correcting a sheet](#correcting-a-sheet) for what you can do yourself.
- **Upload a reference picture** when you have a picture of the character that is no sheet: the sheet is drawn after it. See [A picture to start from](#a-picture-to-start-from).
- **Draw the back** adds a view from behind to an outfit, for what the sheet does not show: an emblem on a jacket, a backpack, a braid. Write it into **On the back** first, in
  English. The image model of the panels draws the back after the sheet; you can also upload one. See [Characters from behind](#characters-from-behind).
- The **Drawing profile** is the way the book is drawn, see [Drawing profiles](#drawing-profiles).
- **Places** are added by the planning. Their words, with the light, go into every panel there.
- **Read from right to left** puts the first panel of a pair on the right.

#### A picture to start from

A portrait, a scene or a photo in any pose can be the **reference picture** of an outfit. The panels are not drawn after it, because an image model would copy its pose and
background too; the sheet is:

1. **Upload a reference picture** on the outfit. One person who is seen well is best.
2. **Describe it** has the checking model write the look and the clothes from the picture. You can change both before you save them, and you see what the picture does not show and
   the model chose, such as the shoes. The look counts for all outfits of the character. The words go into every panel and into the checks, so they should fit to the picture.
3. **Draw the sheet** draws the person of the picture as a sheet, with the image model of the panels and in the style of the book. The check compares the sheet with the
   picture too. Where your words and the picture differ, the words count.

The reference picture of a further outfit gives only the clothes when the character has a sheet already: the face comes from that sheet. This needs an image model that takes two
pictures; with one that takes a single picture, the sheet is drawn after the reference picture alone.

With an image model for the panels that takes no pictures, the sheet is drawn from the description only. When you have a picture that is almost a sheet, the whole person from the front on
a plain background, **Upload a sheet** uses it as it is.

Use only pictures you may use for this, above all of real people.

#### Characters as files

The ZIP file of a character has the sheets, the back views and the reference pictures, and `character.json` with the rest: the name, the look, the outfits in their order
with their clothes and what is on the back, and what the check said about each picture. The pictures before (**Previous picture**) are not in it.

An imported character is always a new one. When the book has a character of the same name, the new one gets a number behind it: rename it, or delete the other,
because the scripts call the characters by their names. You can change the file yourself; the JSON names the picture of each outfit.

### Making a page

1. **Add pages** takes pages of the scripts over: a page starts with a heading like `# PAGE 1`, its panels with `## PANEL 1`. You can take the
   translated scripts instead, then the bubbles are in that language. A page keeps the script it was added with.
2. **Plan the page** writes the orders, one for each panel of the script. Look at them on the tab **Panels** and change what you like: what
   is seen (English, characters in square brackets), the characters and their outfits, the place, the texts. Everybody in square brackets is drawn after their sheet, so
   describe a person who is not in the picture without brackets.
3. **Draw the page** does everything that is left to do: it plans when there is no plan, draws the panels, checks them, corrects a wrong
   detail in the picture or draws a wrong pose again, and places the bubbles. **Draw all pages** does it for all pages, first all plans,
   then all drawings, then all checks.

**Stop** ends the work; *Draw the page* goes on where it was. Closing the window while it works folds it into the
[panel of the runs](../books/story-editor.md#the-panel-of-the-runs).

On the tab **Panels** each picture has what the check said, and you decide:

| Button | What it does |
|---|---|
| Accept | The picture is good, whatever the check said. |
| Draw again | A new picture from the order, for a wrong pose or composition. Change the order first when it was not clear. |
| Correct | Changes one thing in this picture and keeps the rest: a colour, an accessory, a detail. |
| Correct a part | You paint over a part of the picture and say what is to be there; only that part is drawn again. See [below](#correcting-a-part). |
| Poses | You place the characters as stick figures, and the panel is drawn after them. See [below](#poses). |
| Check again | Asks the checking model once more. |
| To monochrome | Takes the colours out of the picture. See [below](#to-monochrome). |
| Previous picture | Goes back to the picture before. |
| Refine with a note | Stops the work that is going on, and goes on with this picture and what you tell the models. See [below](#stepping-in). |
| Log | Shows every step with its pictures, and lets you use the picture of an earlier one. See [below](#the-log). |

#### Correcting a sheet

A mistake on a sheet gets into every panel, so look at the sheets before you draw pages. Under each sheet and each back view is what the check said,
and the buttons of the panels:

| Button | What it does |
|---|---|
| Accept | The sheet is good, whatever the check said. |
| Correct | Changes one thing in the sheet and keeps the rest. Say it for all the figures: *Make the shoes of both figures brown.* |
| Correct a part | You paint over a part and say what is to be there; only that part is drawn again. See [below](#correcting-a-part). |
| Check again | Asks the checking model. What it finds is corrected or drawn again, also in a sheet you uploaded. |
| To monochrome | Takes the colours out of the sheet. See [below](#to-monochrome). |
| Previous picture | Goes back to the picture that was there before the last work, also to an uploaded one. |
| Refine with a note | Stops the work that is going on, and goes on with this picture and what you tell the models. See [below](#stepping-in). |
| Log | Shows every step with its pictures, and lets you use the picture of an earlier one. See [below](#the-log). |

After *Correct* and *Correct a part* the check only says what it sees; nothing is made again by itself. Both are done by the image model of the panels,
which has to take reference pictures. The panels that are there stay as they are; draw them again when they show the old sheet.

#### Stepping in

While the models check and correct a picture, you can step in with **Refine with a note** on a panel, a sheet or a back view:

1. The work stops. The last finished picture stays.
2. Write what is still wrong, or what may stay as it is although the check does not like it, for example *The hair is fine. Make the coat green.* English works best, as the
   image model may read the note too.
3. **Continue** checks the picture with your note, and corrects it or draws it again, with as many tries as at the start.

The note counts more than the description, for every check and every new try, until you change it: it stands on the panel or the sheet, and an empty one removes it. Without a note
the work just goes on. You can also refine a picture when nothing is running. To tell the image model one change and no more, use **Correct**.

The whole run stops, not only this picture. The other panels of the open page go on with it; for sheets that are not drawn yet press **Draw missing sheets**. When no checking model looks
at the pictures, or the check of the panels is off, the note goes to the image model as one correction.

#### To monochrome

**To monochrome** on a panel, a sheet or a back view turns this picture into one without colours. It is not drawn again: the lines, the bubbles and what the check
said stay. The window shows the picture and what comes out of it, and follows the settings:

| Setting | What it does |
|---|---|
| Look: All greys | Every colour becomes its shade of grey. The best one for sheets, because the image model still sees the shading. |
| Look: A few flat greys | Only as many shades as **Shades** says, in flat areas. |
| Look: Screentone | Black dots on white, like a printed manga; **Size of the dots** makes them finer or coarser. Lines stay solid. |
| Look: Only black and white | No shades. **Brightness** decides what becomes white. |
| Brightness, Contrast | Applied before the look. |

The settings are kept with the book, so the next picture is converted the same way. **Previous picture** brings the colours back.

The image model copies the style of its reference pictures, so panels drawn after grey sheets tend to be grey too. To draw a whole book without colours, choose the
[profile](#drawing-profiles) for black and white manga.

#### The log

**Log** on a panel, a sheet or a back view shows step by step how the picture came about, also while it is being drawn:

- **Drawings and corrections**: the picture, the pictures that were sent along, the marked part, the order, the image model, the size and the seed.
- **Checks**: the picture that was looked at, what was wrong with it, and what followed: corrected, drawn again, left to you, or an earlier picture stays.
- **The other questions to a language model**: the plan of the page, the poses, the orders of the steps, the places of the texts, the description of a reference picture.

For every question to a language model you see its **Reasoning** and its **Answer** in boxes of their own, also of an answer that could not be used, and what
it was sent. A model that does not show its reasoning, or is set to answer without it, leaves that box empty.

**Use this picture** makes the picture of any step the one of the panel or the sheet again, with what its check said. The picture it replaces stays in the log,
also an uploaded or converted one, so you can change your mind. The bubbles of a panel have to be placed again: drag them, or press **Draw the page**.

The last 60 steps of each panel and sheet are kept. The pictures take space, one or two megabytes each: **Clear the log** deletes the steps of this panel or sheet
and the pictures nothing else uses, and **Keep a log** in the **Drawing settings** turns the log off. The log is not in an exported character.

#### Characters from behind

An outfit can have a back view and a few words for what is **On the back**, on the tab **Characters and look**. They are used only in the panels that show the character from
behind, and the sheet is used there too. The planning says for every panel who that is. To change it, choose the characters in **Seen from behind** on the panel; the
choice is there when a character of the panel has something on the back. Then press **Draw again**.

The words alone put the emblem on the back, but a different one in every panel. With the back view it stays the same one.

Most outfits need none: a plain back comes out right from the sheet alone. When you draw the sheet again, draw the back again too.

The back view is one more reference picture of the panel. The sheets and the stick figures come first, then the back views, then the last panel of the same place. When there
is no room for it, as in a panel with three characters and a workflow that takes three pictures, only the words are used.

Qwen Image Edit 2511 can mix up the clothes when a panel has two characters and a back view: the other one gets the shoes, for example. Choose
[another model](#another-model-for-one-panel) for such a panel; MiniMax H3 and FLUX.3 klein keep them apart.

#### Another model for one panel

One model is better at a crowd, another one at a pose, a third one is faster. **Image model** on a panel chooses the backend that draws and corrects this panel; the
others keep the one of the **Drawing settings**. It counts from the next picture on, so press **Draw again** to see the difference, and **Previous picture** to
go back. The choice is there when the Image Generator has more than one backend. The panels are drawn one backend after the other, so that no model has to be loaded for each panel anew.

#### Poses

Some things are hard to say in words: both hands on a railing, who stands on which side, how large somebody is. **Poses** shows the characters of the
panel as stick figures over its picture, if it has one.

- Drag the joints. The neck moves the whole figure; an elbow or a knee takes along what hangs on it. The fainter arm and leg are the left ones.
- What lies outside of the frame is cut off in the picture, so a close-up is a large figure whose legs are far below the frame.
- **Start from a posture** (standing, walking, sitting, kneeling, crouching, lying) gives a figure with the proportions of a body, seen from the side it looks to.
  Choose first where the character looks, then the posture.
- Buttons make a figure larger or smaller, turn it to the other side or remove it. A character without a figure is drawn as the order says.
- **Suggest poses** asks the planning model for the figures. It is a start: look at the hands before you draw.

**Save and draw** draws the panel again after the figures. They stay with the panel for its next pictures until you press **Without poses**.

Marginalia also places figures by itself, in three cases:

- The plan says that words are not enough: both hands on the same thing, such as a railing, or two people who touch or hold the same thing.
- The panel has more people than the workflow can draw at once, so it is drawn [in steps](#three-and-more-characters).
- The check finds a wrong pose. The next try is drawn after figures.

When the pose is still wrong with the figures Marginalia made, the next try goes without them.

The button **Poses** shows how many figures a panel has, and you can change them like your own. When you change the order of the panel, the figures Marginalia made are made
anew; yours stay. A panel you set to **Without poses** gets none. To draw all panels from their words alone, turn off **Stick figures where they are needed** in **Drawing settings**.

The figures are one of the reference pictures of the panel, so they need a place among them. A workflow that takes three pictures, as the one for Qwen Image Edit does, has room for:

| Characters in the panel | What the panel is drawn after |
|---|---|
| One | the sheet, the figure and the last panel of the same place |
| Two | both sheets and the figures; the place comes only from its description, so it can look somewhat different |
| Three and more | the panel is drawn in steps, see below |

The workflows that take more pictures draw three or four characters at once.

The image model has to know OpenPose skeletons, as Qwen Image Edit does.

##### Three and more characters

When the sheets of the characters leave no place for the figures, the panel is drawn in steps:

1. The planning model places everybody as figures and writes an order for each step.
2. The first picture shows only two characters, after their sheets and figures: the two who touch or stand closest together.
3. Every other character is drawn into this picture, after the own sheet and figure. Only the part around the new figure is drawn; the rest of the picture stays as it is.

Then the whole picture is checked like any other. Each further character takes about as long as one more picture. In the part around the new figure
the others are drawn again too, except for their faces, so an arm or a hand there can change.

The panel is drawn at once, after as many sheets as there is place for, when:

- the workflow can't draw a part of a picture, takes fewer than three reference pictures, or says that its model is [bad at steps](image-generator.md#what-a-workflow-says-about-its-model),
- several of the characters sit, kneel or lie, and all their sheets fit: people on one bench come out better in one picture,
- a character has no figure, because you removed it or chose **Without poses**,
- **Stick figures where they are needed** is off and you placed no figures.

#### Correcting a part

**Correct a part** opens the picture with a brush. Paint over what is wrong, write what is to be there instead ("his hand rests on the wooden
railing"), and press **Correct**. Everything you did not mark stays exactly as it is, and so do the bubbles.

- It is for hands, shoes, objects and things that do not belong there. For another composition use **Draw again**.
- When something is to move, mark both the place where it is and the place where it is to be.
- You need not say where it is: the image model is told in which part of the picture the marks are.
- Mark all of what is to change: rain that goes on around the marks is drawn inside them too.
- A panel that was good stays good. In another one the checking model looks at the result and says what it sees. Nothing is made again by itself. **Previous picture** brings the old one back.

The button is there when the workflow that draws the panel can do it ([what it needs](image-generator.md#reference-pictures)). All the
workflows for panels that come with the extension can, except the one for MiniMax H3; choose [another model](#another-model-for-one-panel) for the panel to correct a part of its picture.

On the tab **Page** you see the page as it is printed. Choose its **layout** (how many panels are in each row), drag a bubble to move it and
the tip of its tail to point it somewhere else. The letters use a comic font of your computer when it has one. **Download the page** and
**Download all pages** save PNG files.

The pictures are kept with the book, so they are in its backups.

## The lore and the size of the context

The model gets the text of the section's parts, and with it the lore the text calls for: entries of the book's lorebook (and its
sub lorebooks) whose filters appear in that text, found like in a generation, including the scan depth. Entries that are
always on come too. So the characters and places of those parts reach the model with their descriptions, which the image tags
need.

All of it has to fit the **context size** of the model - the context of the AI and the protocol, minus the room for the
reply. When the entries do not fit, the later ones are left out (a notice tells how many; the eye shows it too) - make the section
smaller, or the lore shorter. A request that does not fit even without the lore is still sent, with a warning.

## What is different from SillyTavern

- A chat message is a **part** of the story; there are no names in front of messages, no persona and no character card -
  characters come from the lorebook.
- The world info "trigger" of the extension is not needed: the lore is activated by the text itself.
- The context size is taken from the AI and the protocol, there is no setting for it.
- A new section takes 3 parts with 1 part of context on each side, as a part of a story is far longer than a chat message.
  Change this in the settings (below).
- Tabs are moved with the arrow buttons, not by dragging.
