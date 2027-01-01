# Marginalia plugins

Optional extensions for Marginalia. Each plugin is an OSGi bundle (a JAR) that Marginalia loads at runtime, without
a restart.

The extensions that need only the platform (Anthropic Claude, Google Gemini, xAI Grok, the Gemma 4 tools fix, the Name
generator, the Name provider, the Place provider, Prompt History and the platform's half of the Chinese localization,
`chinese-localization`) are in
[llm-vaadin-commons-extensions](https://github.com/Enerccio/llm-vaadin-commons-extensions), the submodule
`marginalia/commons-extensions` (its own parent POM and version): `mvn package -f marginalia/commons-extensions/pom.xml`
after the platform is installed, or `mvn package` in the repository root. Docker, the scripts and the workflows build them
with the plugins.

| Plugin | What it adds |
|---|---|
| [Arc Outline](arc-outline/README.md) | The arcs of the book and their chapters, each planned, current or finished, in the story sidebar; the model can write an arc from the lore. |
| [Audiobook](audiobook/README.md) | Stub. Will turn a book into an audiobook part by part with a text-to-speech server and a voice per character. |
| [Author's Note](authorsnote/README.md) | A per-book note inserted into the prompt of every generation, at a chosen depth and role. |
| [Beta Readers](beta-readers/README.md) | Personas you define and a chat about the book with them, alone or in a group: replies that stream, the story sent as it changes, a spoiler limit. |
| [Book Description Generator](book-description-generator/README.md) | Writes the name and the description of a book with the model from a range of its story (notes first when it is too long, optional summaries), from a button on the About tab. |
| [Chapter Marker](chaptermarker/README.md) | Story parts starting a chapter (a Markdown `#` heading) are shown as chapters in the story sidebar. |
| [Character Tracker](character-tracker/README.md) | The characters of the book with their relationships, which a model can update from the story, and a map of the relationships, in the story sidebar. Shares the library `story-tracker-common` with the Knowledge Tracker and the State Tracker. |
| [Chinese localization](chineselocalization/README.md) | Marginalia's texts and built-in prompts in Simplified Chinese, with [chinese-localization](https://github.com/Enerccio/llm-vaadin-commons-extensions/tree/master/chinese-localization) (the language, the platform's texts); the example for adding a language. |
| [Conlang Translator](conlang-translator/README.md) | The speech of the characters in a constructed language (rules and a lexicon, edited with the model's help), the English kept as the source every model reads; a click shows it in the story and in the viewer, the exports can print it as footnotes. |
| [Forms of Address](forms-of-address/README.md) | What the characters call each other, as a matrix of speakers and the ones they speak to, in the story sidebar; inserted into the prompt at a chosen depth or as `{{command::forms-of-address}}`. |
| [Image Generator](image-generator/README.md) | "Generate image" in the menu of a part: the model writes the prompt, ComfyUI or an OpenAI-style images API makes the picture, you reroll and accept it as an image of the part. Hooks free the GPU memory around it (shared by the users of one GPU); the HTTP code is the library `http-hooks`. |
| [Instruction Exporter](instructionexporter/README.md) | "Export instructions" in the story settings menu: copies the instructions, scene settings and characters of the active branch to the clipboard. |
| [Knowledge Tracker](knowledge-tracker/README.md) | What the characters you choose know and do not know, tracked per part and put into the prompt (and given to the annotation as facts), so the model stops giving them knowledge they cannot have; the Knowledge tab of the story sidebar. |
| [Lore Generator](lore-generator/README.md) | Writes the content of a lorebook entry with the model from the existing lore (generation, compaction, attachments), from a button in the lorebook editor. |
| [Lore Updater](lore-updater/README.md) | Versions of lore entries per book, branch-aware, put into the prompt in place of the entry's text; the book's Lore tab shows and edits them; a model reading of the story proposes new versions for review; differences, change log, checkpoints, and writing a version into the entry (through the Lorebook VCS history when it is loaded). |
| [Lorebook VCS](lorebookvcs/README.md) | Revision history for lorebook entries: snapshots, browsing and restoring old versions, export/import. |
| [Manga Generator](manga-generator/README.md) | Turns parts of the story into a manga script of pages and panels and into image generation tags, from the story settings menu. |
| [Prompt Inspector](prompt-inspector/README.md) | "Inspect prompt before sending" in the story settings menu: shows the prompt of a generation and asks before it is sent to the model. |
| [Real Language Translator](reallang-translator/README.md) | The speech of the characters in a real language (Japanese for a story set in Japan; rules for the script, honorifics, politeness and names, no lexicon), the English kept as the source every model reads; shares the library `translator-common` with the Conlang Translator. |
| [Reviewer](reviewer/README.md) | AI-written reviews of a story part, with configurable reviewer profiles. |
| [Side Query](sidequery/README.md) | A chat panel next to the story for asking the model questions about the book, its lore and recent parts. |
| [SillyTavern Converter](sillytavern-converter/README.md) | A tab next to the story with a SillyTavern chat to review and the turn details the model prepares from it, to put into the new turn form. |
| [State Tracker](state-tracker/README.md) | The current state of the characters you choose (clothes, inventory, the weapon at hand, injuries, mood) in categories you define in your settings, kept per book and put into the prompt; the State tab of the story sidebar. Shares the library `story-tracker-common` with the Knowledge Tracker. |
| [Story Notes](story-notes/README.md) | A small wiki in the story sidebar: pages with tags and `[[links]]` for plots, ideas and rules of the world, that commands, agents and the plot wizard of the Arc Outline can read and change (pages can be hidden from them). |
| [Storyboard](storyboard/README.md) | Turns scenes of the story into a script and then into short clips with prompts for a video model; the finished videos are brought back and played in order. From the story settings menu. |
| [Temporary NPCs](temporary-npcs/README.md) | Minor characters as a name and a text, kept for the user, a folder or a book, checked per book into the prompt (with the lore, before the instructions or as `{{temporary-npcs}}`); the Lore Generator can write them. |
| [Read Aloud](tts-reader/README.md) | Reads a published book aloud in the viewer, with the speech synthesis of the browser. |

## Installing

1. Get the plugin JAR (`<plugin>/target/<plugin>-<version>.jar`, see *Building*).
2. In Marginalia, as an administrator, open *Admin → Extensions* and use *Load Extension (.jar)*.

The JAR is stored in `~/.marginalia/extensions` and loaded on every start. JARs can also be copied into that folder
directly - they are picked up on the next start. Load a new build the same way to update a plugin, uninstall it from
the same page.

Plugins are built for one Marginalia version: they extend parts of the user interface, so a plugin built for a
different version may stop working. Use plugins built from the same source tree as the application.

## Building

Plugins compile against the Marginalia application, which has to be installed in the local Maven repository first:

```sh
mvn -N install                   # in the repository root: installs the parent POM (holds the version)

cd marginalia
mvn install -DskipTests          # installs the application (and its classes JAR used by plugins)

cd plugins/chaptermarker          # or arc-outline, audiobook, authorsnote, beta-readers, book-description-generator, character-tracker, chineselocalization, conlang-translator, forms-of-address, image-generator, instructionexporter, knowledge-tracker, lore-generator, lore-updater, lorebookvcs, manga-generator, prompt-inspector, reallang-translator, reviewer, sidequery, sillytavern-converter, state-tracker, story-notes, storyboard, temporary-npcs, tts-reader
mvn package                       # target/chaptermarker-1.4.0.jar
```

`mvn package` in the repository root builds the application, the shared libraries (`marginalia/libs`, embedded by the plugins that use them; install a library with `mvn install -DskipTests` in its folder before building a plugin on its own) and all plugins in one go. Requirements are the same as for
the application: JDK 25+ and Maven 3.9+.

### Building in Docker

Without a local JDK and Maven, `docker-compose.yml` in this folder builds the application and all plugins in a
container and copies the JARs into `build/` (ignored by Git):

```sh
docker compose -f marginalia/plugins/docker-compose.yml build
docker compose -f marginalia/plugins/docker-compose.yml run --rm plugins
```

Run both from the repository root. The image is the stage `plugins` of the root `Dockerfile`, which shares the
application build with the application image. `rebuild.sh` / `rebuild.bat` in the root use this to update a Docker
server and copy the JARs into `data/extensions`, and the application is compiled once for both.

## Writing a plugin

A plugin is a Maven project with `bundle` packaging (`maven-bundle-plugin`) that depends on
`io.github.enerccio:marginalia` (classifier `classes`, scope `provided`). Its bundle activator registers a
`ApplicationExtension` service; Marginalia calls `onExtensionLoad` / `onExtensionUnload` with the `ExtensionService`.

Through `ExtensionService.registerDecorator(decorator, className, methodName)` a plugin runs code before and after
any method of a UI class annotated `@Extendable`, with access to the method's arguments and local variables -
that's how these plugins add menu items, panels and settings. Through
`StoryGenerationService.addEventListener(event, listener)` a plugin takes part in generation - it can change the
lore, the prompt and the answer; [Author's Note](authorsnote) inserts its note into the payload this way. Plugin data is usually kept in the `attributes` of
existing entities (book, story part, lorebook, user settings), so it's included in backups and exports.

The plugins here are complete examples, [Chapter Marker](chaptermarker) is the smallest one.
