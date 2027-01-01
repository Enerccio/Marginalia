# Manga Generator

Turns the story into a manga: the model adapts parts of the book into a script of pages and panels, then writes image
generation tags (Danbooru style) for every panel, and can translate the script into another language. A port of the SillyTavern extension
[MangaGenerator](https://github.com/Enerccio/SillyTavern-MangaGenerator).

## Usage

Choose **Manga Generator** in the settings (⚙) menu of the story. One large window opens:

- the **mangas** of the book are tabs - add (+), rename, move left or right, delete. A book can have several, each with its
  own settings and sections.
- the settings of the open manga: the **model** and protocol the requests go to (by default the book's; the last choice is
  remembered), the **token budget** (the length of script asked for), **parts per section** (how many parts of the story a
  new section adapts) and **context before / after** (how many more parts around them the model gets as the background).
  **Script prompt**, **Tags prompt** and **Additional rules** edit the prompts of the manga; **Translation** sets the translation (below);
  **Copy all** copies every script, then every translation, then every tags text. What a new manga starts with (these settings, the prompts, a text put before every request) is set in
  *Settings → Extension Settings → Manga Generator Settings*.
- **Add section** adds a section for the next parts of the story, after the last section. A section has the parts it adapts, the
  parts it gets as the context (all editable, numbered from 1 like in the outline) and three views: **Script**, **Tags** and
  **Translation**.
  **Generate script** streams the script of the parts (the thinking of a reasoning model is shown, with the time it took);
  **Generate tags** writes the tags of every panel of the script; **Translate** writes the script in the language of the manga. All three
  can be edited by hand, copied, or stopped
  (**Abort** - what came in is kept). **Override** gives a section its own prompts and rules, or adds a rules addendum to the
  rules of the manga. The eye shows the exact request the model gets, with its size.

**Continuous mode** generates one kind of text at a time (the box next to the button): *Scripts only* writes the script of the sections that
have none, then keeps adding a section for the next parts of the story and writing its script, until the story has no part left; *Tags only*
writes the tags of the sections that have a script but no tags; *Translations only* translates the scripts that have no translation. It runs until it is finished or stopped (the same button, **Stop continuous mode**).

### Translation

The translation is a pass of its own, run after the script. **Translation** in the settings of the manga (the defaults of a new manga are
in the settings panel) has:

- **Target language** - the language of the translation, named for the model (empty: nothing is translated),
- **What to translate** - *Dialogue only* (the spoken lines), *Everything on the page* (the dialogue, the thoughts, the captions, the
  signs and the sound effects) or *The whole script* (also the titles, the labels, the layout and camera notes and the descriptions);
  the rest stays as the script has it. The tags are never translated,
- **Translation requirements** - free text put in place of `{{translationRules}}`: how to translate the names, honorifics, terms,
- **Auto-translate** - the translation runs by itself after a script is generated (by the button or the continuous mode); when it is
  off, **Translate** in the *Translation* view of a section runs it,
- **Translation prompt** - the prompt of the manga's translation (`{{targetLanguage}}`, `{{translationScope}}`, `{{translationRules}}`).

The request has the script of the section and the translation of the section before it (so names are translated the same way), no story
text and no lore.

Sections of one manga can generate side by side. While a model writes, mangas and sections cannot be changed.

### What the model gets

- the text of the parts of the section (the context range), each under its number,
- the lore the text activates: the entries of the book's lorebook and its sub lorebooks whose filters are found in that text (scan
  depth included), as in a generation. Only as many entries as fit into the context of the model next to the rest of the request
  (the context size and the reply size of the AI and the protocol) are put in; the others are left out and the eye says how many,
- the script of the previous section, for the script of the next one (so the page numbers go on and nothing is adapted twice),
- the prompt. `{{tokenBudget}}` and `{{additionalRules}}` in it are replaced; the built-in prompts are in
  `service/Defaults.java`.

Each pass is its own kind of work for a server's prompt cache: the requests send the `X-Session-ID` of the scope
`manga-generator/script`, `manga-generator/tags` or `manga-generator/translation` (`MangaPass`, `MangaService.openSession`).

### Differences from the SillyTavern extension

- the chat messages are the **parts** of the story; the names of the characters in front of the messages, the persona and the
  character card do not exist here (the lore replaces them),
- the world info trigger is gone - the lore is activated by the text of the section, with the rules of the book,
- the size of the context comes from the AI and the protocol, there is no setting for it,
- tabs are reordered with arrow buttons instead of dragging,
- a new section adapts 3 parts and gets 1 part of context on each side by default (a part of a story is much longer than a chat
  message).

![The Manga Generator window](../../../manual/images/plugin-manga.png)

![The Tags view of a section](../../../manual/images/plugin-manga-tags.png)

## Drawing pages

**Draw pages** opens `comic/ui/ComicDialog`: the pages taken over from the scripts, planned by the model, drawn by the backends of the
[Image Generator](../image-generator/README.md), checked by a model that reads images, and lettered in the browser. How to use it is in the
user manual (*Extensions / Manga Generator / Drawing pages*). The parts, package `comic`:

- `logic`: `ScriptPages` (a script into pages), `PageLayout` (rows of one or two panels), `PanelOrder` (what the image model gets: it
  knows no names, so `[Anna]` becomes *the person from image 1* with the fixed description; the references are the sheets of the outfits they wear, then the latest
  panel of the same place that was not found wrong; `seen` is everybody the panel lists or its prompt names in brackets), `BubbleSize` (about how big
  a text is: told to the model that places the bubbles, and used to keep them beside the face of the speaker).
- `model`: a `ComicCharacter` has the look that never changes and a list of `ComicOutfit` (name, clothes, sheet; the first is the usual one). A `ComicPanel`
  keeps the outfit of each character by its id. The model of the planning chooses it by name; when it names none, the character keeps what they wore last
  (`PanelOrder.wornLast`). A further outfit's sheet is an edit of a sheet the character has. The panel's model gets only the first whole figure of a sheet
  (`FrontView`): it draws everybody it sees, so all the views would put the same person into the panel twice. The checking model gets the whole sheet.
- An outfit can have a back view (`ComicOutfit.back`, drawn by `ComicRunner.drawBacks` after the front view of the sheet) and words for it (`backLook`). They go only into the
  panels whose `ComicPanel.fromBehind` names the character; the planning fills it (`Worn.fromBehind`, when its prompt explains it). In `PanelOrder.draw` the back views come
  after the sheets and the figures and before the panel of the same place, and the sheet stays a reference: with the back view alone the model misses more of the order. Without
  room, and in the steps of a panel, only the words are used.
- `service/ComicRunner`: the work, on a thread of its own, in batches of one kind (plans, drawings, checks, bubbles), stored after each
  step. It knows only its interfaces `Models`, `Drawing` and `Store`, so `ComicRunnerTest` runs it without a server. A wrong detail is an
  edit of the picture, once; anything else is drawn again with a new seed, until the rounds are used up. The try with the
  least weight stays (`ComicPanel.best`: the wrong people weigh more than a wrong pose, that more than a detail); a detail that is left is a note.
  The poses of a panel (`ComicPanel.figures`, `ui/PoseDialog`) are a reference picture in the colours of OpenPose (`logic/PoseSketch`, `PanelOrder.POSE`). `logic/Poses`
  builds the figures: a language model gives bad joints, so for **Suggest poses** it chooses only the posture, the direction, the height, the neck and the hands (`service/PosePlanner`).
  `ComicRunner.placeCharacters` does the same before a panel is drawn when `ComicPanel.wantsFigures` is set: by the plan (`ComicAnswers.Panel.bodies`, explained in the prompt: the descriptions in the form of the answer may not reach the model, so the answer counts only when the planning prompt asks for it) or after a check
  that found a wrong pose. Not when the author placed figures or wants none, or when `ComicSettings.poses` is off.
  Suggested figures with which the pose is wrong again are dropped for the next try.
  When the sheets leave no place for the figures (`PanelOrder.canBeSteps`: more than two characters, a backend with a mask and three references whose workflow does not say `"steps": false`) the panel always gets figures and is drawn in
  steps: `ComicRunner.writeSteps` asks for the orders (`ComicPrompts.steps`), `nextStep` draws the two who are nearest to each other and then adds each other person (`PanelOrder.add`) with the
  picture so far, the sheet and **only this person's** figure as references and `logic/PersonMask` as the mask. The order of such a step is about the new person alone, and names somebody who is there only for a touch or an overlap, by the place: with
  their clothes in it, or with all the figures in the reference, the new person gets their clothes or is one of them again. The model gets only the strip around the new person (`logic/PictureStrip`): it copies whoever else it sees. The strip is drawn in about a million pixels, the size the model scales its references to, as everything gets too large in a smaller one. The picture so far has to stay a reference, or somebody who is
  in front of the new person is not kept. The mask leaves out only the middle of the other faces, as a larger part leaves a rim of the old background. People who sit
  together are drawn at once while their sheets fit (`PanelOrder.sitTogether`): a seat for two does not grow well. The steps and the
  pictures between are only in memory; a run that is stopped begins the panel anew.
  A part the author marked (`ui/PartDialog`, `ComicPanel.mask`) is drawn with a noise mask, and `logic/MarkedPart` puts only that part into the old picture.
- `service/ComicService`: the settings and what the runner needs of the application; `ComicStore`: the pages in the attributes of the book, each change
  applied to what is stored; `ImageBridge`: the Image Generator, by reflection.
- `ui/ComicCanvas`: the script that draws the page, its bubbles and letters on a canvas, for the window and the PNG.

`workflows/` has ComfyUI workflows: for the sheets (Krea 2), for the panels (Qwen Image Edit 2511, Qwen Image 2.1 with 40 steps and turbo, FLUX.3 klein, MOSS Image) and for both
(MiniMax H3 Image). All take a LoRA (`{{lora}}`), chosen in the drawing settings (`LoraFields`). What is different about a model is in its file, in the `marginalia` object the Image Generator reads
(its README). `ComicPanel.backend` is the backend of one panel, null for the one of the settings: `ComicRunner` asks its `Drawing` for the references and the steps of each panel, and draws one backend after the other. They name the model files only; the models have
licences of their own.

## Storage

The mangas are stored with the book (its attributes), so they are included in book backups and copies. The defaults and the
last chosen model are stored in your user settings. The drawn pages, characters and places have a key of their own in the book
(`….mangagenerator.comic`), their pictures are resources of the book; how pages are drawn is in the user settings under the same key.
