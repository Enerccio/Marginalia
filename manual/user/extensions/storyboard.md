---
label: Storyboard
order: 32
---

# Storyboard

Turn scenes of your story into video clips. The model writes a script from the parts you choose, then divides it into clips of up
to about five seconds, each with a prompt for a video model. Storyboard does not make the videos: you take the prompts to the program that does
(ComfyUI, an online service), and bring the finished videos back to see the scene in order.

Choose **Storyboard** in the settings menu (⚙) of the [story editor](../books/story-editor.md). The storyboard is kept with the book, so it
is in the book's [backups](../books/backups.md) and copies.

At the top you choose the language model and protocol that write the texts, and the **Video model** that will make the videos: the prompts
are written in the style it understands. *General* fits most models; *LTX-2* and *Wan 2.2* have their own style and number of frames.

## Scenes and the script

1. **New scene** adds a scene. Give it a title and the first and the last part of the story it shows.
2. **Context before** and **Context after** are more parts that the model reads as the background but does not show.
3. Describe the scene if you like: what to show, the mood, the pace, what to leave out. The description may pick only a passage of the
   parts.
4. **Write the script** streams the script: the setting, who is present, and numbered beats, each with its action, dialogue and
   length in seconds (0.5 to 5). A beat usually becomes one clip of that length. Edit the script as you like, everything after it is
   made from it.

![The script of a scene](../../images/plugin-storyboard-script.png)

The lore of the book that the scene activates is given to the model too. The eye button shows the whole request.

When you edit a part of the story later, the scene tells you which parts changed since the script was written. Nothing is written anew by
itself: write the script again, or click **It still fits**.

## Cast and look

A video model does not know your characters, and every clip is made on its own. **Cast and look** keeps how each character and place looks, for
the whole book. **Draft from the scene** lets the model describe those of the script that are not there yet; you can edit them and add your own.

![Cast and look](../../images/plugin-storyboard-cast.png)

A prompt names them in square brackets, for example `[Mizuki] opens the door`. The video model gets the **Look** instead of the name, and the
**Short label** when the name comes again in the same prompt. So a change of the look reaches every prompt at once. A **Reference image** is for
video models that take one; it is in the ZIP of the export.

## Clips

**Make clips** divides the script into clips. They appear one by one while the model writes. Select one to edit it: its length, shot, camera,
action, light, characters, place, dialogue and sound, how it ends, and the prompt. Below the prompt is what the video model gets.

![The clips of a scene, one of them open](../../images/plugin-storyboard-clips.png)

| Action | What it does |
|---|---|
| **Rewrite** | The model writes the clip anew after your instruction ("closer", "she does not smile"). |
| **Split** | Makes two clips of one. |
| **Merge with the next** | Makes one clip of two. The videos of both stay. |
| **Insert after** | Writes a new clip between this one and the next. |
| **Rewrite the prompt** | Writes the prompt anew from the fields, which stay as they are. |
| **Undo** | Takes back the last change by the model or the last deletion. A second click brings it back. |

Drag the clips, or use the arrows, to change their order. A **Locked** clip is not changed by the model, and stays when you make the
clips anew.

The list marks what no longer fits together: the script changed after the clip was made, a field changed after the prompt was written, a
clip continues another one that is no longer before it, the dialogue is too long for the clip, or the video was made from another prompt.

### Clips that continue each other

A clip can go on from the last frame of the clip before. When that clip has a video, **Last frame of the clip before** makes the
frame the **Start image** of this one, for a video model that starts from an image. You can upload a start image too.

## Taking the prompts out

**Copy the prompt** copies the prompt of one clip. **Export** has all of them, for the open scene or all scenes: to the clipboard, as a
shot list to read (Markdown), as JSON for your scripts and workflows, or as a ZIP with both and the images.

Every clip has a short **code**, such as `k7f3`. Keep it in the name of the video file: the video then finds its clip. The export suggests a
file name with the code.

## Bringing the videos back

Drop the videos on the **Clips** tab, or click **Add videos** (MP4, MOV, WebM or MKV). A video with the code of a clip in its name goes to that
clip; for the others you choose the clip. A clip can have several videos: choose the one that is used, and delete the others when you
don't need them.

Storyboard keeps a small preview of each video. **Play the scene** plays the clips in order; a clip without a video shows its text for as
long as the clip is. A click goes to the next clip.

If your administrator set a place for the full videos, the original is kept too and **Play the original** shows it. With a linked folder,
**Look for new videos** takes in the videos that have appeared there with the code of a clip in their names.

## Settings

*Settings → Extension Settings → Storyboard Settings* has:

- a text put before every request,
- the language of the prompts: English by default, which most video models understand best. The dialogue stays in the language of the story,
- the prompts of the script, the cast, the clips and the changes of a clip,
- for each video model its frame rate, the numbers of frames it can make, the size, whether it makes sound, and how it wants its prompt.

### For administrators

The same page has the storage of the videos, for everyone on the installation. Add the
[storage locations](../administration/storage-locations.md) first, with the users who may use them.

| Setting | |
|---|---|
| **Store uploaded videos in** | A managed location for the full videos. Without one only the preview is kept. |
| **Look for new videos in** | A linked location, for example the output folder of ComfyUI, and optionally a folder in it. |

The previews need the program **ffmpeg** on the server, in the `PATH` or named by the environment variable `MARGINALIA_FFMPEG`. Without it there are no small previews and
last frames; a video is then kept as it is when a storage location is set, or when it is not larger than 10 MB.
