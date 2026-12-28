# Storyboard: design and build steps

Turns story text into a script and then into descriptions of clips of up to about 5 seconds for a video model. The plugin does not run the
video diffusion: prompts go out, finished videos come back in.

Status: built, tried with real language models, not yet with a video model. The answers marked *(recommended)* were proposed to the user, who asked for the build without
answering them one by one.

## Scope of the first version

- Selected scenes, not a run over the whole book *(recommended)*.
- Text-to-video first; an optional reference image for each cast entry and an optional start image for each clip *(recommended)*.
- Name: Storyboard *(recommended)*.

Left out: running the diffusion, joining clips into a film, a continuous mode for the whole book, translation of prompts, previews for
the readers of a published book, commands for agents, a phone layout.

## Workflow

1. **New scene**: choose the parts (from, to) and optionally describe the scene: what to show, the mood, what to skip. The description
   can pick out a passage of the parts.
2. **Write script**: the model streams a readable script (setting, who is present, numbered beats with action and dialogue). The
   author edits it freely.
3. **Cast & look**: the model drafts a fixed look for each character and place from the lore and the text. It is kept for the book.
4. **Make clips**: the model turns the script and its parts into clips, shown one by one as they arrive.
5. **Single clips**: edit, lock, reorder, duplicate, delete, rewrite with an instruction, split, merge with the next, insert after. A
   change made by the model can be undone one step.
6. **Export** the prompts.
7. **Bring videos back** and play the scene in order; a clip without a video shows a text card.

## Data

Stored in the attributes of the book under the plugin's key, with a `version`. Every change goes through `ManuscriptService.update` and
writes only its own scene, clip or cast entry. The reasoning of the model is not stored.

- **Scene**: id, title, description, part links, script, clips, the clips before the last model change or deletion (undo).
- **Part link**: uuid, hash of the text, number. A restored or copied book gives its parts new uuids, so a link is resolved by uuid,
  then by hash on the active branch (the nearest number when several match), then by number with a "check this" mark.
- **Cast entry**: id, name, kind (character or place), full look, short label, optional reference image.
- **Clip**: permanent short code, title, script beat, duration, shot size and angle, one camera move, one main action, light and mood,
  cast and place, what differs from the look here, dialogue (speaker, line, delivery), other sound, *cut* or *continues the clip
  before*, state at the end, prompt, negative prompt, locked, takes, the chosen take.
- **Take**: preview, poster, last frame, the full video when a location is set, original file name, size and hash, hash of the prompt it
  was made from.

Nothing is regenerated or deleted by itself. A changed part marks its scene, a changed script marks its clips, changed fields mark the
prompt, a changed prompt marks its takes. Reordering marks a broken *continues* link.

## Prompts

- The model writes the final prompt with the fields, in one structured answer. **Rewrite prompt** updates it after the fields change.
- A prompt names cast as `[Name]`. The plugin puts the full look at the first mention and the short label after it, because a video
  model does not know the names. A changed look so reaches every prompt without a call of the model.
- A warning shows when the dialogue is too long for the clip (about 2.5 words a second).
- **Target profiles** (editable): prompt style, frame rate, frame rule, sound. Built in: General; LTX-2 style (one present-tense
  paragraph, quoted dialogue and sound, 8n+1 frames, 121 at 24 fps); Wan 2.2 style (80 to 120 words, no sound, 81 frames at 16 fps).
  The numbers come mostly from third-party guides: check them against the model that is used.

## Export and import

- Copy one prompt, copy all, a Markdown shot list, JSON (code, file name, prompt, negative prompt, frames, fps, size, start image).
- A clip's file name carries its code (`duel-k7f2`). Dropped files go to their clips by the code, the rest are assigned by hand.

## Videos

- **Full videos** are external attachments of the platform (`Resource` with the external flag, in a storage location of the
  administrator). The plugin's administrator settings choose the managed location and, optionally, a linked folder in which new files
  are found by their code.
- **Preview**, always kept as a normal resource: ffmpeg, H.264/AAC MP4, longest side 640 px, at most about 400 kbit/s (about 300 KB for
  5 seconds), with a poster and the full-size last frame.
- Without a location only the preview is kept. Without ffmpeg a small MP4 or WebM (up to 10 MB) is stored as it is.

## Screens

One large window from the tools menu of the story: scenes on the left; the tabs Script, Clips and Cast & look. Clips has the list with
posters, the editor with the player, and *Play scene*.

## Reuse

- Manga Generator: requests (parts, context, activated lore, the script before), streaming, the view of the request, prompt overrides,
  defaults in every language.
- Audiobook: list and editor, locked items, takes, text hashes, running ffmpeg.

## Build steps

- [x] 0. Platform: external attachments, storage locations, range streaming (session `external-attachments`)
- [x] 1. Project, activator, extension, menu item, localization, settings
- [x] 2. Model, storage, part links and marks, with tests
- [x] 3. Script and cast requests, Script and Cast & look tabs
- [x] 4. Clip request (structured, clips shown as they arrive), prompt expansion, target profiles
- [x] 5. Clips tab: editing and the model actions, undo
- [x] 6. Export
- [x] 7. Import, previews, full videos, linked folder, Play scene
- [x] 8. User manual, README, plugin lists, changelog, translations

## Tried so far

- In the application with a fake model: script, cast, clips, split, insert, undo, a stop, an answer of a wrong form, a locked clip while
  the clips are made anew, drag, duplicate, upload by code and by hand, a managed and a linked location, the preview and the original, the
  export files.
- The requests on real models (the test story of `screenshots/dataset`, two parts, English prompts), sent by a small program with the plugin's
  prompts, schemas and code for the answers, not through the windows. Gemma 4 31B with the LTX-2 profile: four rounds while the prompts were
  changed, the five edits of a clip in three of them. Qwen4 35B A3B with Wan 2.2: three rounds, the edits in one. Every answer had the right
  form. About 1 minute for a script, half a minute for the cast, 3 minutes for 22 to 26 clips and half a minute for an edit on Gemma; Qwen is
  two to three times faster.
- A beat of the script has three to five sentences and a length of 0.5 to 5 seconds (`1. [3.5 s] ...`), and is usually one clip of that length:
  22 beats gave 24 clips on Gemma (two were cut in two, with half the length each) and 8 gave 8 on Qwen. The number of sentences has to stand in the template of the answer: as a rule above it
  Gemma wrote one or two. Qwen puts more than one action into a beat (8 beats where Gemma writes 22). A few long lines still get too few
  seconds; the clip shows the warning.
- What the rounds changed: the scene description stands again after the instruction of the script (without it Qwen wrote the whole parts, with
  it 4 of 4 answers began at the passage), the cast is listed by kind, a part of a name is enough in the brackets, a possessive gets the short label.
- Unit tests of `logic`, the prompts in every language, and `VideoFiles` with ffmpeg.

## Open

- Quality of the clips on LTX-2 and Wan 2.2.
- Qwen4 35B A3B describes a character again next to the name in brackets, so the look is in the prompt twice. Gemma does not.
- Both models leave the camera still in most clips. The test scene was quiet; try a livelier one.
- The prompts in the other seven languages are translated and not tried on a model.
- The numbers of the target profiles come from guides, see above.
- Ctrl+Enter does not send the instruction of a clip while the story is open below: the platform's shortcut handler
  (`JavascriptLibrary.fireShortcutEvents`) looks for `vaadin-dialog-overlay` elements in the page to see whether a dialog is above, and does
  not find the open `vaadin-dialog`; the shortcut of the story takes the key. It is the same for every dialog above the story.
- A picture for the manual page.
