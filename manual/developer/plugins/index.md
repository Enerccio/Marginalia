---
label: Plugin development
icon: plug
order: 900
verified: 4ef343cf0
covers:
  - marginalia/plugins
---

# Plugin development

A Marginalia plugin (the user interface calls them *extensions*) is an OSGi bundle - a JAR with a few extra manifest
headers - that Marginalia loads at runtime, without a restart. A plugin can add menu items, tabs, panels and settings
to the user interface, keep its own data on books, story parts, lorebooks and user settings, call the model, and take
part in generation.

This part of the developer guide explains how plugins work and how to write one. It assumes you can build Marginalia
from source ([Building from source](../building.md)) and know a little Vaadin Flow ([User interface](../ui.md)).

## How a plugin plugs in

```mermaid
flowchart LR
    subgraph Bundle["Plugin JAR (OSGi bundle)"]
        Act["BundleActivator"] -->|registers| Ext["ApplicationExtension"]
        Ext --> Dec["ExtensionDecorators"]
        Ext --> Lis["generation listeners"]
    end
    subgraph App["Marginalia"]
        Osgi["OsgiService<br/>(Apache Felix)"]
        ES["ExtensionService"]
        UI["@Extendable UI classes<br/>(instrumented)"]
        Gen["StoryGenerationService"]
        Ent["entities<br/>attributes JSON"]
    end
    Osgi -->|onExtensionLoad| Ext
    Dec -->|registerDecorator| ES
    UI -->|method enter / leave| ES
    ES -->|onMethodEnter / onMethodLeave| Dec
    Lis -->|addEventListener| Gen
    Dec -.->|read / write| Ent
```

There is no plugin API in the usual sense - no list of extension points with stable signatures. Instead, a plugin
gets general mechanisms and the whole application to use them on:

| Mechanism | What it gives you | Page |
|---|---|---|
| **Bundles** | Loading, unloading, the `ApplicationExtension` lifecycle, access to every Spring service through `@Configurable`. | [Plugin basics](overview.md) |
| **`@Extendable` hooks** | Code that runs before and after *any* method of an instrumented UI class, with access to its arguments, local variables and fields, and the possibility to replace the return value. | [@Extendable hooks](extendable.md) |
| **Extended attributes** | A JSON object on every data entity where a plugin keeps its data - saved with the entity, included in backups, no schema change. | [Extended attributes](extended-attributes.md) |
| **Desktop notifications** | List a run of the plugin in *Settings → Notifications* (`NotificationService.register`) and tell the user in the browser when it is over (`DesktopNotifier.finished` / `failed`), with a separate entry for a run that starts by itself. | [Desktop notifications](notifications.md) |
| **Inherited settings** | A setting of the plugin that books and folders inherit like the prompts: a field in the *Prompts* tab and the folder dialog, `ManuscriptService.resolveExtension` for the value (`InheritedSettingRegistry`). | [Inherited settings](inherited-settings.md) |
| **The text a model reads** | Give the model another form of the story than the one that is stored (a translation, a redaction): a transformer in the `PartTextRegistry`, the offset map of `ModelText`, `ChatMessageService.replaceText` to store the other form. | [The text a model reads](part-text.md) |
| **The text of an export** | Change what the export of a book holds for a passage (the English instead of a translation, a footnote with the other text) without touching the exporters, together with other plugins: a contributor in the `ExportTextRegistry`, edits as ranges of the stored text. | [The text of an export](export-text.md) |
| **Facts for the annotation** | Hand what the plugin knows about the story (what the characters know, a timeline) to the model that annotates a part, so it can mark continuity errors no text shows: a provider in the `AnnotationFactsRegistry`. | [Facts for the annotation](annotation-facts.md) |
| **Characters of a book** | Offer the characters the plugin keeps, with their exact names, or use those of another one: `StoryCharactersRegistry`, and the dialog that matches names with a model. | [Characters of a book](story-characters.md) |
| **Anchored passages** | Attach your own data to a passage of a part that follows the text (edits, regenerate, merge, branch, backups): `PassageService`, a `PassageKind` in `PassageKinds` with the mark, the click and the flags for the viewer and the exports. | [Anchored passages](anchored-passages.md) |
| **Libraries** | Share code between plugins: a plain jar in `marginalia/libs` that each plugin embeds in its bundle; the translator library is the example. | [Libraries for plugins](libraries/index.md) |
| **Other extensions** | Offer text about a book or a story part to other extensions or ask them for it (`IPCService`), offer a suite of tools for the model with a human name, items and commands (`ToolService`), or call one particular extension by reflection, without importing its classes. | [Sharing data between extensions](ipc.md) |
| **External files** | Keep big files (videos) outside the data folder, in the storage locations of the administrator (`StorageLocationService`), and play them with seeking (`ResourceStreamHandler`). | [External files](external-files.md) |
| **A stored model** | Take part when the user replaces one model by another everywhere: a callback with the old and the new model (`ModelReplacers`). | [Replacing a model](model-replacement.md) |
| **A shared GPU** | Let the backend of the plugin take turns on a graphics card with the language model and other servers: a GPU lock picked in its settings (`GpuLockSelect`) and taken for each job (`GpuService.acquire`). | [GPU locks](gpu-locks.md) |
| **Inference providers** | A model API of the plugin's own: its settings form in the AI dialog and the inference service of its AIs (`ExtensionAIFactory`). | [Inference providers from a plugin](ai-providers.md) |
| **Generation events** | Listeners that read and change the prompt, the lore, the summaries and the streamed answer while a story part is generated. | [Generation events](generation-events.md), [Generation pipeline](../generation-pipeline.md#events-for-extensions) |
| **A run in the panel** | A request the author waits for in a window of the plugin (a chat, a quick answer) shown in the panel of the runs of every page of the user, with its place in the queue of the model, what the model writes and a Stop: `WindowRun.of(window, source, label)`, `start(stop)` around the request, `finished()` at its end. | [The runs](../services.md#the-runs-and-what-they-hold) |
| **Work on the server as a run** | Work that goes on without a window (a batch, a reading of the story, a conversion) shown in the panel of the runs of every page with Stop, and refused or refusing others by what it holds: `Runs.run(source, label).container(book)` (or `.owner(userId)` without a book), `.hold(entity, mode)`, `.onStop(stop)`, `.start()`; `run.bind()` on the worker thread (the requests made there report what the model writes), `setWaitingForUser(true)` while a result waits, `setOnOpen(action)` for the panel's *Open* / *Review* (run in the page of the click), `end(Outcome)` at its end. Examples: the `TrackerRun` of `story-tracker-common` (Knowledge Tracker, State Tracker), the Audiobook's queue (`ConversionQueue.setRunWatch`). | [The runs](../services.md#the-runs-and-what-they-hold) |
| **Open a book** | Show something of a book from outside its window (the panel's *Review* of a run): `BookWindows.openHere(book, window -> ...)` opens it in the current page the way the book list does (the agent lock, the question when it is open in another page) and runs the action with its window; `false`, with a message, when another book is open in the page. | [UI](../ui.md) |
| **A window beside the story** | A window of the plugin in which the model works (a generator, a review): not modal on the desktop, folded into the panel of the runs by its ⌄ or by *Close* while the model works (the request goes on in the queue of the model; *Stop* is the window's own), opened again from the panel: `new FloatingWindow(dialog, source, label, stop)`, `setRunning(true/false)`, `bind()` (or `getRun()` for a worker thread) around the request, `closeForGood()` for a window that closes itself. A folded dialog is detached: work stopped in `onDetach` checks `isMinimised()`. | [UI](../ui.md) |
| **After the part** | A step that runs after a generated part (annotate, redraft, translate, read, make audio), in a fixed order of stages, on the server, as one entry of the panel of the runs with one Stop. | [After the part](after-part.md) |
| **Commands** | Commands for the command bar and for agents: `commandService.registerCommands(...)` with `@Command` methods (a suite object), unregistered on unload. Arc Outline, Author's Note, Character Tracker, Knowledge Tracker, Lore Generator, Name Generator, Name Provider and Place Provider bring theirs. A read only command with `availableInMacros = true` can also be run by a template with {%{`{{command::name}}`}%} (Author's Note, Character Tracker and Knowledge Tracker have one). | [Writing commands](../commands/writing-commands.md) |

[Extending the UI](ui-extensions.md) puts the first three together: adding components, settings panels, threads and
cleaning up on unload. [Generation events](generation-events.md) shows how a plugin changes the prompt sent to the
model, on the bundled Author's Note. [Example plugin](example.md) builds a small plugin from scratch and walks through
the bundled Chapter Marker and Author's Note.

!!!warning Plugins are tied to one version of Marginalia
Hooks are attached by class and method *name* and read local variables and fields by name. Renaming a method or a
variable in the application silently disables the part of a plugin that used it (a warning is logged). Build plugins
from the same source tree as the application they run in, and test them after every update. Marginalia itself
[verifies](extendable.md#verification-before-loading) the decorators of an extension before it starts it and refuses
ones that ask for classes, methods, arguments, locals or fields that don't exist.
!!!

## The bundled plugins

The twenty-six plugins in `marginalia/plugins/` are complete, working examples (the nine that need only the platform are in [llm-vaadin-commons-extensions](https://github.com/Enerccio/llm-vaadin-commons-extensions), the submodule `marginalia/commons-extensions`). Each is a separate Maven project.

| Plugin | What it adds | Shows how to |
|---|---|---|
| [Anthropic Claude](https://github.com/Enerccio/llm-vaadin-commons-extensions/tree/master/anthropic) | Anthropic's Claude models as an inference provider, over the Anthropic Java SDK. | Add a provider (`ExtensionAIFactory`) the same way as the Google plugin, with thinking blocks that must travel with the calls and a stream that is cancelled by closing it. |
| [xAI Grok](https://github.com/Enerccio/llm-vaadin-commons-extensions/tree/master/grok) | xAI's Grok models as an inference provider, over the xAI REST API. | Add a provider (`ExtensionAIFactory`) with no SDK: plain HTTP with the application's OkHttp and Jackson, a streamed SSE answer cancelled by cancelling the call. |
| [Arc Outline](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/arc-outline) | The arcs of the book and their chapters, each planned, current or finished, in the story sidebar (a chapter can show its note under the description); the model can write an arc from the lore, the chapters of an arc, or an arc with chapters from a range of the active branch of the story; a chat about the plot (the plot wizard) in which the model may also read and change the planner, the lorebook and the outline through commands; the headings of the chapters can be written into the story and the parts linked to a chapter pinned. | Add a tab to the story editor and a section to the user settings, keep a tree in a book's attributes, run a chat in which the model calls the commands of the application as functions (`CommandFunctions` with an approval before it changes something, `FunctionSet.whenCalled` to show a call when it starts, the thinking sent back with the calls), stream a structured (JSON schema) answer into the UI with `PartialJson`, read the messages of the active branch (`ChatMessageService.getBranchFromLeaf`) and show how many tokens a prompt has (`TokenizerService.countTokensApprox`, `TokenLimits`), name tools from another plugin ([call it directly](ipc.md#calling-another-extension-directly)), offer data to other plugins with `IPCService`, plugin-only CSS classes. |
| [Audiobook](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/audiobook) | Turns a book into an audiobook, part by part, with a speech server (Chatterbox, or Higgs and DramaBox through ComfyUI): the language model labels who speaks each piece and how (the instruction is a template of the book, a folder or the user), a cast of voices (a library of clips with folders and versions, trimmed in the application; shifted variations for unnamed speakers), a studio for the script, a queue of jobs, the audio kept as resources, the loudness levelled with ffmpeg, export as mp3 with chapters or m4b, a player in the viewer. | Share the calls to a server with the `http-hooks` library and a GPU with a GPU lock of `GpuService`, keep generated files as `Resource`s linked to the part, a worker thread with the request context of the user (`ConversionQueue`), an inherited setting that holds a template, an `AudioStore` the queue knows only as an interface, decorators of the viewer and of the export dialog, a `PluginLocalizationBundle`. |
| [Author's Note](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/authorsnote) | A per-book note inserted into the prompt of every generation, at a chosen depth and role. | Listen to generation events and change the payload sent to the model; add a tab to the story editor. |
| [Beta Readers](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/beta-readers) | Personas and a chat about the book with them, alone or in a group. | Add a tab to the story editor and its phone twin; register [inherited settings](inherited-settings.md); read a model's reply while it streams (`InferenceService.stream` with a JSON schema); keep per-book data in the `attributes` of the book. |
| [Chapter Marker](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/chaptermarker) | Story parts that start with a Markdown heading are shown as chapters in the story sidebar. | Read method arguments and locals, change a component the method built. The smallest one - start here. |
| [Character Tracker](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/character-tracker) | The characters of the book with their relationships, imported from lore entries if wanted (by name, or read by a model with structured output), and a relationship map, in the story sidebar. | Add a tab to the story editor, add a button to the fields of the new turn form (reading fields of an `@Extendable` object through the one the decorator gets), keep a list in a book's attributes, draw a graph with the application's `GraphView` ([Custom components](../custom-components.md)), upload and scale images, ask a model for JSON with a schema (`StructuredOutputs`) in requests cut to the model's context, a prompt in a panel of Extension Settings; the relationships follow the story with the shared library [`story-tracker-common`](libraries/story-tracker-common.md) (`TrackerProcess`, `StoryFollower`, `ProcessingPanel`: the smallest example of a tracker). |
| [Gemma 4 tools fix](https://github.com/Enerccio/llm-vaadin-commons-extensions/tree/master/gemma4toolsfix) | Sends the results of function calls to Gemma 4 models with the role `tool_responses`. | Change how a service talks to the model without UI code: register an `InferenceServices.ToolRoleResolver` on load, remove it on unload. |
| [Google Gemini](https://github.com/Enerccio/llm-vaadin-commons-extensions/tree/master/google-genai) | Google's Gemini models as an inference provider, over the Google Gen AI Java SDK. | Add a provider (`ExtensionAIFactory`), embed a library only the plugin needs, stream with cancellation, call functions. |
| [Forms of Address](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/forms-of-address) | What the characters call each other, a matrix in the sidebar stored in the book's attributes, inserted into the prompt like the Author's Note or as the macro `{{command::forms-of-address}}`; imports the characters of the Character Tracker and the lorebooks. |
| [Image Generator](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/image-generator) | Makes an image for a part of the story: the model writes the prompt, a backend (ComfyUI workflow, OpenAI-style images API) draws it, the user rerolls and accepts it; prompt forms, and style settings a book inherits from its folders and the user. | Add an item to the menu of a part (`StoryMenuItem.card`), a settings panel on `UserPart`, settings inherited like the core's (`InheritedSettingRegistry`), a GPU lock of `GpuService` around each image, a dialog that streams from the model and works in a thread of its own, store images with `ResourceService`, call HTTP servers around the work (hooks), keep a secret with `protectSecret`. |
| [Prompt History](https://github.com/Enerccio/llm-vaadin-commons-extensions/tree/master/prompt-history) | Keeps the last requests sent to the models, with the answers and the reasoning, in each user's session. | Watch every request with `InferenceSession.addListener` (`InferenceListener`, the answer streamed into a dialog with `ui.access`), keep per-session data in `SessionPoint.getPluginData`, add a panel to the Extension Settings of `UserPart` and a button to the footer of `AgentConsoleDialog`. |
| [Prompt Inspector](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/prompt-inspector) | Shows the prompt of a generation and asks before it is sent to the model. | Add a check box item to the settings menu, keep a per-user switch in the attributes of the user settings, listen to `BEFORE_INFERENCE` and ask the user from the listener: open a dialog on the user's page with `GenerationControllerEvent.accessUI` while the generation waits ([below](#asking-the-user-in-the-middle-of-a-generation)). |
| [Instruction Exporter](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/instructionexporter) | Copies the instructions, scene settings and characters of the active branch to the clipboard, from the story settings menu. | Add an item to the settings menu of the story editor, read the story through a service, write to the clipboard. |
| [Book Description Generator](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/book-description-generator) | Writes the name and the description of a book with the model from a range of its story, notes first when the range is longer than the context. | Add a button to the About tab of the book window (desktop and phone) and copy the result into its fields; register two [inherited settings](inherited-settings.md) (the prompts); run several requests in a row on a worker thread (`InRequestScope`) and read a JSON or Markdown answer; use the summaries of the story (`SummaryService.collectBlocks`). |
| [Knowledge Tracker](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/knowledge-tracker) | Tracks what chosen characters know and do not know and puts it into the prompt; follows the active branch with a cursor. | Add a sidebar tab, insert a message into the payload (`BEFORE_PREPARE_CONTENT` reserves the tokens, `AFTER_PREPARE_PAYLOAD` inserts), listen to `AFTER_CLEANUP` for a regenerate, a read-only command for the {%{`{{command::...}}`}%} macro (`availableInMacros`), commands that ask the user (`async = true`), keep state in a book's attributes and settings in the user settings, stream a request to read the model's reasoning (`InferenceService.stream`, `infer` drops it), decorate the new `AutoAnnotate.finished` hook, a pure logic layer with plain unit tests, the shared library [`story-tracker-common`](libraries/story-tracker-common.md) (the processor over the branch, embedded in the bundle).
| [Conlang Translator](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/conlang-translator) | Writes the direct speech of the characters in a constructed language and keeps the English as the source the models read; a click shows it, in the story, the viewer and the exports. | Register a [passage kind](anchored-passages.md) (an `AnchoredPassage` with the plugin's data in its attributes, a mark and a click), a [`PartTextRegistry`](part-text.md) transformer that turns the stored text back into what a model reads, [inherited settings](inherited-settings.md) of a book and a folder, a panel in the Settings screen (decorators of `UserPart.refresh` / `save`), items of the story menu (`StoryMenuItem` tools and card), decorators of the viewer (`Viewer.createPart` with `PartView.setContent`), a field in the export dialog (`createExtensionFields`) and an [`ExportTextRegistry`](export-text.md) contributor for what the export holds, facts for the model that annotates a part ([`AnnotationFactsRegistry`](annotation-facts.md): the characters that do not follow a language), categories of names for the Name generator (`NameGeneratorBridge`: the other extension is found among the loaded ones and called by reflection), the shared library [`translator-common`](libraries/translator-common.md) (the edit of the source of a speech and the search and replace over the sources, which call back `PassageKind.textReplaced`), `StoryEditor.reloadStory`, workers that carry the session of the user (`ThreadCopyRequestAttributes`), command suites (`CommandService.registerCommands`) with the data of an agent run kept in the attributes of the working copy of the book (`LanguageAccess`), a `PluginLocalizationBundle` with a test that every text has its translations, pure logic layers with plain unit tests. |
| [Real Language Translator](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/reallang-translator) | The sibling of the Conlang Translator for a real language (Japanese for a story set in Japan): the dialogue is translated into kana and kanji or romaji, the English stays behind it. No lexicon; a short set of rules per language (script, honorifics, politeness, names) with presets, a script check, a reading line, the same screens, commands and export as the Conlang Translator, and a **glossary** of the names and special words of the story at three levels (the language, the folders of the book, the book) that the translation is checked against, filled by hand or by a model that reads a range of parts (the word extraction, with a library of prompts in the user's settings). | Shares the library [`translator-common`](libraries/translator-common.md) with the Conlang Translator, **embedded** in each bundle (`Embed-Dependency ...;inline=true`; plugins do not see each other's classes, so the library is shared source, not shared runtime), its own passage kind and CSS, a `PartTextRegistry` transformer. |
| [Lore Generator](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/lore-generator) | Writes a lorebook entry with the model from the existing lore: a generation, then a compaction, optional attachments. | Add a column to a grid, open a dialog that streams from the model (with `LLMAttachment`s), keep prompts in the user settings, give the model the functions of another extension ([a direct call](ipc.md#calling-another-extension-directly)), let the user choose the model with `ModelProtocolPicker`. |
| [Lore Updater](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/lore-updater) | Versions of lore entries kept per book, as the story changes them. | A generation listener (`PROCESS_ACTIVATED_ENTRIES`, replaces activated entries with detached copies that carry the version's text in their first section, the others as the model may get them), decorators of `ManuscriptLorebookPart`/`PhoneManuscriptLorebookPart.create`, `LorebookView`/`PhoneLorebookView.createEntryDetailLayout` and `saveEntry` (the facade in the book's Lore tab, only while the first section is open, edits caught before the save), a sidebar tab, an inherited setting (the prompt), data in the attributes of `Manuscript`, `story-tracker-common` for the model, the review, the change log and the checkpoints, and the Lorebook VCS history through `LorebookVCSExtension.keepCurrentRevision`/`addRevision` by reflection. |
| [Lorebook VCS](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/lorebookvcs) | Revision history of lorebook entries, export and import of the history. | Insert panels into a view, store data in a lorebook's attributes, replace a field of the view. |
| [Manga Generator](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/manga-generator) | Adapts parts of the story into a manga script, image tags and a translation of the script, in one large window opened from the story settings menu, and draws the pages of the script with the backends of the Image Generator. | Add an item to the settings menu of the story editor that opens a dialog, activate lore for arbitrary text with `LorebookActivationService.evaluateAll`, fit it to the context with `TokenLimits`, stream several answers side by side, give each pass its own session id (`InferenceSession`) so their prompt caches don't mix, keep data in a book's attributes, call another extension by reflection for its backends, a long run of several models behind interfaces that tests replace. |
| [Name generator](https://github.com/Enerccio/llm-vaadin-commons-extensions/tree/master/name-generator) | `list_name_categories` and `generate_names`: names from Markov chains trained at build time on lists of names. | Write functions for the model (`@LLMFunction`), train data at build time with Java programs run by `exec-maven-plugin`, ship it as a resource. |
| [Name provider](https://github.com/Enerccio/llm-vaadin-commons-extensions/tree/master/name-provider) | `list_real_name_lists` and `pick_real_names`: real forenames and surnames of countries picked at random, as pairs of the romanized and the original name. | Write functions for the model whose answer is a list of records, ship data imported at build time (a CSV of a repository, cloned and converted by a Java program) as a resource. |
| [Place provider](https://github.com/Enerccio/llm-vaadin-commons-extensions/tree/master/place-provider) | `list_place_types`, `search_places`, `places_near` and `distance_between` (also as commands): real places from Natural Earth by name, type and country, around a point, and the distance of two. | Ship a dataset reduced at build time by a Maven profile (`-Pimport-places`, committed result), write functions and commands over an in-memory index. |
| [Reviewer](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/reviewer) | AI reviews of a story part with configurable reviewer profiles (a book can pick its own profile), also written as a forum thread. | Add a sub-menu to every part, add a settings panel, stream an answer from the model, read a partial JSON answer while it streams and continue it in more requests, plugin CSS (`ExtensionHasCss`). |
| [Side Query](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/sidequery) | A chat panel next to the story for questions about the book. | Add a tab to the story editor, keep per-book sessions, build a prompt from lore and parts, use the data other extensions offer through `IPCService` ([Sharing data](ipc.md)). |
| [Converter](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/sillytavern-converter) | A tab next to the story with a SillyTavern chat, or the parts of another book (a backup, or a book picked from the list), and the turn details the model prepares from it. | Add a tab to the story editor, keep data in a book's attributes, stream a structured (JSON schema) answer, fill the new turn form of the story with `NewTurnForm.restoreState`, list turn details with `TurnRow`, match the names in them with the characters of the book (`CharacterNamesDialog`). |
| [State Tracker](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/state-tracker) | The current state of chosen characters (clothes, inventory, the weapon at hand, injuries, mood) in categories the user defines, put into the prompt. | Categories in the user settings that a book copies into its own state (a catalog with built-in defaults, a section of the Settings screen through decorators of `UserPart.refresh` / `save`), a sidebar tab, a block inserted into the payload, a macro command, the shared library [`story-tracker-common`](libraries/story-tracker-common.md). |
| [Story Notes](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/story-notes) | A small wiki per book in the story sidebar: pages with tags and `[[links]]`, a search, backlinks, and a switch that hides a page from assistants. Commands (`list-notes`, `get-note`, `create-note`, ...) let agents and the plot wizard of the Arc Outline read and change the pages. | Keep pages of the application (`PageService`) in the namespace of a book and show them with the application's `PagesBrowser` in a sidebar tab, a read-change-store `update` under a lock (two commands do not overwrite each other), converting data kept in the book's attributes by an older version, commands with several signatures and `DESTRUCTIVE` ones that agents ask about, sources for `IPCService`, commands named (not imported) by another plugin. |
| [Storyboard](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/storyboard) | Turns scenes of the story into a script and clips with prompts for a video model; finished videos come back and are played in order. | Keep big files in a storage location (`StorageLocationService`: a managed one for uploads, a linked one that is searched for new files) and play them with `ResourceStreamHandler`; structured output shown while it streams; changes applied to the stored book with `ManuscriptService.update`; work on a thread of its own with the session of the user. |
| [Temporary NPCs](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/temporary-npcs) | Minor characters as a name and a text at three levels (user settings, folders, book), checked per book into the prompt. | A sidebar tab (decorators of both story parts' `renderStoryContent`), a generation listener (`AFTER_PROCESS_LOREBOOK`, appends to the background lore or the user prompt), the template value `{{temporary-npcs}}` through `TemplatePropertyRegistry`, data in the attributes of `UserSetting`, `Folder` and `Manuscript`, and the Lore Generator's window through `LoreGeneratorExtension.openGenerator` by reflection, with no bundle dependency. |
| [Read Aloud](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/tts-reader) | Reads a published book aloud in the viewer. | Add a control to the reader with a decorator of `Viewer.renderManuscriptReadingView` (the locals `container`, `scrollPanel`, `contentWrapper`), a script of its own run by `executeJs` that drives the browser's speech synthesis and reads the parts from the DOM, `ExtensionHasCss` for the Viewer only, a `PluginLocalizationBundle`. No server state: the settings stay in the browser. |
| [Chinese localization](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/chineselocalization) | Marginalia's texts and prompts in Simplified Chinese; the language and the platform's texts are [chinese-localization](https://github.com/Enerccio/llm-vaadin-commons-extensions/tree/master/chinese-localization). | Add a language with `ExtensionHasLocalization` - no UI code at all. |

Users install them as described in [Managing extensions](../../user/administration/extensions.md).

## Asking the user in the middle of a generation

A generation listener can stop the generation and show the user a dialog, and the generation goes on, or ends, by what the
user answers. The bundled [Prompt Inspector](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/prompt-inspector)
does exactly this: with its check box on, every generation of the user stops just before the request with a dialog that
shows the messages about to be sent, and *Send* sends them while *Cancel* ends the generation. Three things make it work:

* **The chain waits for you.** A listener gets `(event, chain)` and the generation does not go on until it calls
  `chain.next()`. Nothing blocks a thread while it waits, so a listener can start something, return, and call `chain.next()`
  later from wherever the answer arrives. It must call it exactly once.
* **`event.accessUI(action)` runs the action on the user's page.** The generation runs on a worker thread; `accessUI` is
  the way back to the UI that started it (`ui.access` and a push), and the `UI` it hands over is the one to open the dialog on.
  It returns `false`, and never runs the action, when the generation has no UI (an agent or a command started it): then
  nobody can be asked and the listener goes on at once.
* **Stopping is cancelling the token.** `event.getCancellationToken().cancel()` and then `chain.next()`: the generation
  jumps to its cleanup, the request is not sent and the part started for it is removed.

Listeners are global (the generations of all users come through them), so the first thing the listener does is look
whether *this* user wants to be asked - the Prompt Inspector keeps a boolean in the attributes of the user settings and
reads it with `settingService.find(UserSetting.class, currentUser)`, which works on the generation's thread. The listener,
trimmed:

```java
// onExtensionLoad / onExtensionUnload
inferenceRegistration = storyGenerationService.addEventListener(Events.BEFORE_INFERENCE, this::inspect);
inferenceRegistration.unregister();

private void inspect(GenerationControllerEvent event, EventChain chain) {
    boolean asked = false;
    try {
        if (event.getPayload() != null && isEnabled()) {          // this user switched it on
            asked = GenerationQuestion.ask(event, chain, log,
                    (send, cancel) -> new PromptInspectorDialog(format(event.getPayload()), send, cancel));
        }
    } catch (Exception e) {
        log.warn("Failed to show the prompt: {}", e.getMessage(), e);   // generate without asking rather than fail
    } finally {
        if (!asked) {
            chain.next();                                         // nobody was asked: go on
        }
    }
}
```

The asking is a class of its own, `GenerationQuestion`, so that it can be tested without a browser (a fake dialog and a fake
page stand in for the real ones, `GenerationQuestionTest`). Trimmed, it is:

```java
static boolean ask(GenerationControllerEvent event, EventChain chain, Logger log, ViewFactory factory) {
    AtomicBoolean answered = new AtomicBoolean();
    AtomicReference<View> view = new AtomicReference<>();
    // whatever answers first - Send, Cancel, a stop from elsewhere, the page going away - lets the generation go on, once
    Runnable proceed = () -> {
        if (answered.compareAndSet(false, true)) {
            chain.next();
        }
    };
    Runnable stop = () -> {                                       // a refusal: stop before the request
        event.getCancellationToken().cancel();
        proceed.run();
    };
    // the generation was stopped from another window while the question is open: go on, then close it
    Runnable unsubscribe = event.getCancellationToken().onCancel(() -> {
        try { proceed.run(); } finally { closeQuietly(event, view, log); }
    });
    if (answered.get()) {
        return true;                                              // it was cancelled already: the chain has gone on
    }

    boolean scheduled = event.accessUI(ui -> {                    // runs on the thread of the user's page
        try {
            View shown = factory.create(proceed, stop);           // Send -> proceed, Cancel -> stop
            view.set(shown);
            shown.whenDetached(() -> {                            // the page was closed or expired with the question open
                if (!answered.get()) {
                    stop.run();
                }
            });
            shown.open();
        } catch (RuntimeException e) {
            log.warn("Could not show the question: {}", e.getMessage(), e);
            proceed.run();                                        // go on unasked rather than wait for ever
        }
    });
    if (!scheduled) {                                             // an agent or a command: no page to ask
        unsubscribe.run();
        return answered.get();
    }
    return true;                                                  // the dialog is out, the answer calls chain.next()
}
```

The dialog is a plain Vaadin `Dialog` that is given two `Runnable`s (and implements `View`, which adds `whenDetached`
over `addDetachListener`). It is modal and does not close on *Esc* or a click outside, because the generation is waiting for the
answer; each button runs its callback first and then closes, so that the closing, which detaches the dialog, finds the
question answered.

What to keep in mind when you write one:

* **Always release the chain.** Every path out of the listener must end in exactly one `chain.next()`: the `finally`, the
  answer, the cancellation. Guard it with an `AtomicBoolean` when several things can answer.
* **Give a question that nobody answers a way out.** While the question is open the generation is not a thread that
  waits but a callback nobody has called yet, so there is nothing to interrupt: if the page is closed or expires with the
  dialog open, no button is ever pressed and the generation would stay parked for ever (its placeholder part in the book,
  its closures in memory). Treat the dialog going away unanswered as a refusal (a detach listener that cancels the token and
  releases the chain), and release the chain when the token is cancelled some other way
  (`getCancellationToken().onCancel(...)`, which also returns a `Runnable` that removes the listener again). The server
  notices that a page is gone only after a while, so this is not instant.
* **Nothing in the way out may throw.** `CancellationToken.cancel()` runs its listeners one after the other and a listener
  that throws keeps the rest from running; `accessUI` throws `UIDetachedException` when the page is gone. Release the chain
  first, then close the dialog, and catch what closing throws.
* **The action and the dialog run on the thread of the UI, not in the request scope of the generation.** Keep them to
  showing the dialog and reporting the answer; hand the work on through the chain and do it in the listener.
* **Check that someone can see it.** `accessUI` returning `false` means no dialog was shown - do not wait. It throws
  `UIDetachedException` when the user has closed the page: treat it like a failure and go on or cancel.
* **Ask as late as you can.** `BEFORE_INFERENCE` is the last event before the request, so what the user sees is what
  the model gets after every other extension has changed it.

The other events and what they carry are in [Generation events](generation-events.md#other-things-listeners-can-do).

## Reading order

1. [Plugin basics](overview.md) - project layout, the activator and the extension, building and loading.
2. [Example plugin](example.md) - build one, load it, see it work.
3. [@Extendable hooks](extendable.md) - the decorator API in detail and its limits.
4. [Extended attributes](extended-attributes.md) - storing data.
5. [Extending the UI](ui-extensions.md) - patterns for menus, tabs and settings, threads and unloading.
6. [Generation events](generation-events.md) - changing the prompt and the answer during generation.
7. [Sharing data between extensions](ipc.md) - `IPCService`, `ToolService` and calling another extension directly.
8. [Inference providers from a plugin](ai-providers.md) - bringing a model API: factory, settings form, inference service.
9. [Inherited settings](inherited-settings.md) - settings of a plugin that books and folders inherit.
10. [The text a model reads](part-text.md) and [anchored passages](anchored-passages.md) - keeping the story in one form and giving a model another.
11. [The text of an export](export-text.md) - what an export of a book holds for such a passage.
12. [Facts for the annotation](annotation-facts.md) - offering what a plugin knows to the model that reviews a part. [Characters of a book](story-characters.md) - offering or using the characters a plugin keeps.
13. [Libraries for plugins](libraries/index.md) and [translator-common](libraries/translator-common.md), [story-tracker-common](libraries/story-tracker-common.md) and [http-hooks](libraries/http-hooks.md) - sharing code between plugins.
