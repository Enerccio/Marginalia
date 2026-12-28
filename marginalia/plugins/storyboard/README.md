# Storyboard

Turns scenes of the story into a script and then into clips of up to about five seconds with prompts for a video model. The plugin does not run the
video model: the prompts are exported, the finished videos are brought back and shown in order.

## Usage

Choose **Storyboard** in the settings (⚙) menu of the story. The window has the scenes of the book on the left and three tabs:

- **Script** - the parts of the story, a description of the scene, and the script the model writes from them,
- **Clips** - the clips of the scene: make, edit, lock, reorder, rewrite with an instruction, split, merge, insert, undo; the videos of the
  clip, and the scene played in order,
- **Cast and look** - how the characters and places look. `[Name]` in a prompt becomes the look, so they are the same in every clip.

**Export** gives the prompts as text, Markdown, JSON or a ZIP with the images. Each clip has a code (`k7f3`); a video with the code in its file
name finds its clip.

The prompts, the target profiles (General, LTX-2, Wan 2.2, custom) and, for administrators, the storage locations of the full videos are in
*Settings → Extension Settings → Storyboard Settings*. Small previews need `ffmpeg` on the server (`PATH` or `MARGINALIA_FFMPEG`).

The user manual has a [page](../../../manual/user/extensions/storyboard.md) about it; [TODO.md](TODO.md) has the design.

## Code

| Package | What is in it |
|---|---|
| `model` | The storyboard as it is stored in the attributes of the book (Gson), the settings of the user and of the installation |
| `logic` | Plain functions with tests: links to parts, codes, lists of clips, the prompt with the looks, the export, the answer while it streams |
| `service` | `StoryboardService` (requests, videos, export), `StoryboardStore` (changes of the stored storyboard), `VideoFiles` (ffmpeg), the built-in prompts |
| `ui` | The window, its three tabs, the editor of a clip and the settings |

A change is always applied to the storyboard as it is stored (`StoryboardStore.update`), never by writing back what the window shows. The files
no scene names any more are deleted with the change.

## Build

`mvn install` in `marginalia/` first, then here:

```sh
mvn clean package
```
