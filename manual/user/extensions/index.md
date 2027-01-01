---
label: Extensions
order: 930
icon: plug
---

# Extensions

Extensions add features to Marginalia without changing the application itself. Thirty extensions come with Marginalia:

| Extension | What it adds |
|---|---|
| [xAI Grok](grok.md) | xAI's Grok models as an inference provider, over xAI's own API, with the reasoning shown apart from the answer. |
| [Arc Outline](arc-outline.md) | The arcs of the book and their chapters, with their state, in the sidebar; the model can write an arc for you. |
| [Anthropic Claude](anthropic.md) | Anthropic's Claude models as an inference provider, over Anthropic's own API, with the thinking summaries shown as reasoning. |
| [Audiobook](audiobook.md) | Turns a book into an audiobook with a speech server: a voice for the narrator and each character, a studio for the final version, export as mp3 with chapter marks or a video with subtitles, also translated into another language. [Setting up the speech server](audiobook-server.md). |
| [Author's Note](authors-note.md) | A note to the model, inserted into every generation of the book. |
| [Beta Readers](beta-readers.md) | Readers you invent (personas) and a chat with them about the book, alone or in a group. |
| [Book Description Generator](book-description-generator.md) | Writes the name and the description of the book with the model from a range of its story, with the About tab's button. |
| [Chapter Marker](chapter-marker.md) | Chapter titles in the story outline, from Markdown headings in the parts. |
| [Character Tracker](character-tracker.md) | The characters of the book with their relationships, which a model can update from the story, and a map of them. |
| [Conlang Translator](conlang-translator.md) | The speech of your characters in a constructed language you describe, with the English kept behind it for the models and a click for the reader. |
| [Forms of Address](forms-of-address.md) | What the characters call each other (first name, nickname, title, *-san*), for every pair, put into the prompt so the model keeps to it. |
| [Gemma 4 tools fix](gemma-4-tools-fix.md) | Makes function calling work with old Gemma 4 models whose API wants another role for tool results; not needed with a current chat template. |
| [Google Gemini](google-genai.md) | Google's Gemini models as an inference provider, over Google's own API, with the thinking summaries shown as reasoning. |
| [Image Generator](image-generator.md) | Makes an image for a part of the story: the model writes the prompt, ComfyUI or an OpenAI-style images API draws it, you reroll and accept it. |
| [Prompt History](prompt-history.md) | Keeps the last 20 requests sent to the models in your session (and per agent run), with the answers and the reasoning, for debugging plugins and checking prompts; opened from Settings → Extension Settings or the console of an agent. |
| [Prompt Inspector](prompt-inspector.md) | Shows the prompt of a generation and asks before it is sent to the model; switched on and off in the settings menu of the story. |
| [Instruction Exporter](instruction-exporter.md) | Copies the instructions, scene settings and characters of the story to the clipboard. |
| [Knowledge Tracker](knowledge-tracker.md) | What each tracked character knows and does not know, put into the prompt so the model stops giving characters knowledge they cannot have. |
| [Lore Generator](lore-generator.md) | Writes the content of a lorebook entry with the model, from the lore you already have. |
| [Lore Updater](lore-updater.md) | Versions of lore entries in one book, as its story changes them: the turns use the version that holds at their part, the Lore tab edits it, a model can read the story and propose new versions, and a version can be written into the entry. |
| [Lorebook VCS](lorebook-vcs.md) | Revision history for lorebook entries. |
| [Manga Generator](manga-generator.md) | Turns parts of the story into a manga script of pages and panels, and into image generation tags, and draws the pages with speech bubbles. |
| [Tools for the model](tools.md) | The **Tools** button of the generators: which tool suites (names, places) the model may use, and which of their categories. |
| [Name generator](name-generator.md) | Names for the model to use instead of inventing them: about 1270 lists of names, as Markov chains. |
| [Name provider](name-provider.md) | Real names for the model to pick from: forenames and surnames of about 100 countries, with the original spelling. |
| [Place provider](place-provider.md) | Real places for the model to look up: cities, seas, bays, rivers, mountains and more with coordinates and countries, what is around a place and the distance of two. |
| [Real Language Translator](real-language-translator.md) | The speech of your characters in a real language (Japanese for a story set in Japan), with the English kept behind it for the models and a click for the reader. |
| [Reviewer](reviewer.md) | Reviews of story parts written by the model - reader reactions, critique. |
| [Side Query](side-query.md) | A chat with the model about your book, next to the story. |
| [Converter](sillytavern-converter.md) | A SillyTavern chat next to the story and turn details the model prepares from it, to rewrite the chat as a story; or the parts of an older book (from a backup or the book itself) with their instructions, to redraft it. |
| [State Tracker](state-tracker.md) | The current state of tracked characters (clothes, what they carry, the weapon at hand, injuries, mood, or your own categories), put into the prompt so the model keeps to it. |
| [Story Notes](story-notes.md) | A small wiki of your own pages (tags, links between them) in the sidebar, for plots, ideas and rules of the world; the plot wizard and agents can read and change the pages you allow. |
| [Storyboard](storyboard.md) | Turns scenes of the story into a script and short clips with prompts for a video model, and plays the finished videos in order. |
| [Temporary NPCs](temporary-npcs.md) | Minor characters as a name and a text, kept for all your books, a folder or one book, with a check box that puts them into the prompt of the book's turns; the Lore Generator can write them. |
| [Read Aloud](tts-reader.md) | Reads a published book aloud in the viewer, with the voice of your device. |
| [Chinese localization](chinese-localization.md) | Simplified Chinese as a language of the user interface. |

## Installing

Extensions are installed by an **administrator** for the whole Marginalia installation, in *Admin → Extensions*:
they are JAR files, uploaded with **Load Extension (.jar)**. See [Managing extensions](../administration/extensions.md)
for the details.

Once installed, an extension is available to every user. An extension loaded while Marginalia runs shows up in
windows opened afterwards: close and reopen a book (or reload the page) to see it.

!!!warning Use matching versions
Extensions hook into the user interface of one Marginalia version. An extension built for a different version may stop
working or break parts of the application. Use the extensions that come with your version of Marginalia.
!!!

The extensions above are part of the Marginalia source code (`marginalia/plugins`) and are built separately;
see the [plugins README](https://github.com/Enerccio/Marginalia/blob/master/marginalia/plugins/README.md).

## Extensions on a phone

The [phone layout](../phone.md) has its own classes, so an extension has to support it. Arc Outline, Author's Note, Beta Readers, Chapter Marker,
Character Tracker, Instruction Exporter and Reviewer do; Side Query, Lore Generator and Lorebook VCS add nothing on a phone (see [Using Marginalia on a phone](../phone.md#extensions)). Name generator, Name provider, Place provider, Gemma 4 tools fix and Google Gemini have no screens of their own (Google Gemini only adds a provider to the model dialog, which a phone has as well), and Chinese localization is in the language selector of the phone menu. Extensions are installed from the Admin page,
which a phone doesn't have.

## Extension settings

Extensions with settings add a section to **Settings → Extension Settings** (the third tab of the *Settings* page).
These settings belong to your account, like the rest of *Settings*, and are saved with its **Save** button.

## Where extension data is kept

Extensions keep their data together with the data it belongs to - reviews with the story part, conversations with the
book, revisions with the lorebook - so it is included in [database backups](../administration/database-backups.md).
Whether it is also part of [book backups](../books/backups.md) and exports is described on each extension's page.

Uninstalling an extension doesn't delete its data: installing it again brings it back.
