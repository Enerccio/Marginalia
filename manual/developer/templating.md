---
label: Templating & macros
order: 920
verified: 76e577a65
covers:
  - marginalia/src/main/java/com/github/enerccio/marginalia/domain/templates
  - marginalia/src/main/java/com/github/enerccio/marginalia/Defaults.java
  - marginalia/src/main/java/com/github/enerccio/marginalia/DefaultsJA.java
  - marginalia/src/main/java/com/github/enerccio/marginalia/DefaultsFR.java
  - marginalia/src/main/java/com/github/enerccio/marginalia/DefaultsES.java
  - marginalia/src/main/java/com/github/enerccio/marginalia/DefaultsDE.java
  - marginalia/src/main/java/com/github/enerccio/marginalia/DefaultsIT.java
  - marginalia/src/main/java/com/github/enerccio/marginalia/DefaultsKO.java
  - marginalia/platform/src/main/java/com/github/enerccio/llm/commons/domain/service/impl/TemplateServiceImpl.java
---

{%{
# Templating & macros

Every prompt Marginalia sends is rendered from a template: the master template, the user prompt, lorebook entries
and the summary prompt. Templates are [Handlebars](https://github.com/jknack/handlebars.java) with
SillyTavern-compatible macros on top. This page explains how that is implemented and how to add variables and macros.
What users can write is documented in the user guide: [Prompt templates](../user/templates/templates.md) and the
[Macro reference](../user/templates/macros.md).

The texts of the [agents](agents.md) are the exception: the system prompt, the compaction prompt and the instructions of an
agent (`Defaults.agentPrompt()` and the others around it) are plain text, put into the request as they are, with no
Handlebars and no macros.

## The built-in prompts and their languages

The built-in templates (what an empty field of a book, a folder and the settings stands for) are the methods of `Defaults`
(`masterTemplate()`, `userPrompt()`, `summaryPrompt()`, `redraftSystemPrompt()`, `agentRunnerNote()`...). `Defaults` is an
object, not a set of constants: the English texts, with `DefaultsJA`, `DefaultsFR`, `DefaultsES`, `DefaultsDE`, `DefaultsIT` and `DefaultsKO` overriding every text method. Italian and Korean exist only as prompt languages, the interface has no bundle for them; the plugins with prompts translate all of them (`PluginLocalizationBundle.ES`, `DE`, `IT`, `KO` as keys of `forPromptLanguage`).
An extension can bring more languages: `ExtensionHasLocalizedPrompts.getPromptDefaults()` returns its `Defaults` subclasses,
which `ExtensionPromptsRegistrar` (a listener of the extensions) registers with `MarginaliaLocalization.registerDefaults` when the extension is loaded and removes on unload (the
Chinese localization plugin brings `DefaultsZH` this way; a language that already has prompts is refused, the ones of the
application can't be removed). `MarginaliaLocalization.getDefaults()` returns the one of the **prompt language** of the session,
`getDefaults(language)` the one of a language (English when it has none). `Defaults.builtIn()` lists the application's own,
`Defaults.all()` every language there is now (a snapshot replaced when an extension adds or removes one) for code that has to
recognize a text in any language (`AgentDiagnostics` rebuilds its patterns when the snapshot changes,
`AgentTranscriptRenderer`).

The prompt language is the user's setting `UserSetting.promptLanguage` (null is English; the combo box *Prompt language*
of the Templates tab, `UserPart.showDefaultPrompts` puts the texts of the chosen language into the placeholders before it is
saved). It is independent of the language of the interface: `Main.proceedWithLogin` and `UserPart.save` copy it into
`SessionPoint.promptLanguage`, which `LocalizationImpl.getPromptLanguage()` reads (English without a session or for a language
without texts). An agent run puts the language of its agent there instead (`AgentRequestAttributes`); the runner and
`CheckpointServiceImpl` (rewind from the interface) ask for the language of the run explicitly. `PromptField.fallback(Defaults)`
takes the texts, so `ManuscriptService.resolve` falls back to `fallback(loc.getDefaults())`.

A translation keeps every Handlebars tag of the English text (the sections in the same order, the variables may move with
the word order) and every `String.format` placeholder of the agent texts, and the notices of a run start with its
`agentNoticePrefix()`: `DefaultsTranslationTest` checks all of it and that every text method is overridden, and
`DefaultTemplatesTest` validates the templates of every language against their data classes. A new text is a method of
`Defaults` plus its override in both translations. The plugins do the same with their own defaults object, see
[Texts in several languages](plugins/ui-extensions.md#texts-in-several-languages).

The code is in `domain/templates/` (data objects, context, variables), `domain/templates/macros/` (translator,
helpers, macro registry) and `domain/service/impl/TemplateServiceImpl.java`.

## Rendering in one picture

```mermaid
flowchart LR
    T["template text<br/>(SillyTavern macros<br/>+ Handlebars)"] --> MT["MacroTranslator"]
    MT --> HB["pure Handlebars source<br/>+ literal table"]
    HB --> C["Handlebars.compileInline<br/>(cached)"]
    C --> R["apply(Context)"]
    D["TemplateData<br/>+ TemplateContext"] --> R
    H["MacroHelpers<br/>st_* helpers"] --> R
    R --> P["postProcess<br/>({{trim}})"]
    P --> O["prompt text"]
```

`TemplateService.processTemplate(template, name, data)`:

1. **Translate** the SillyTavern syntax into plain Handlebars (`MacroTranslator.translate`).
2. **Compile** the result with Handlebars. Compiled templates are cached by template text (Caffeine, 500 entries,
   24 h after last access), so a lorebook entry is parsed once, not on every generation.
3. **Render** it against a Handlebars `Context` built from the `TemplateData` (`MacroHelpers.createContext`).
4. **Post-process** the output: `{{trim}}` markers are removed together with the newlines around them.

Handlebars runs with `EscapingStrategy.NOOP` - the output is a prompt, not HTML, so quotes, `&` and `<` stay as
they are.

`isValidTemplate(template, name)` only does steps 1-2, so it catches syntax errors. `isValidTemplate(template, name,
dataClass)` also walks the compiled template (`Template.collect` of variables and sections, in all branches) and
reports names that would end in *helperMissing* (see [Where templates are rendered](#where-templates-are-rendered): the data class of each template) in
`ValidationResult.unknownNames()`. They are warnings, `isValid()` stays true; the UI shows them as the field's helper
text (`TemplateHints.showWarnings`). Names relative to the current context (`this`, `.`, `../x`, `@index`) and
parameters (`{{#if name}}`) are not checked.

## Where templates are rendered

| Template | Rendered in | Data class | Its own variables |
|---|---|---|---|
| User prompt | `PrepareConstantsStep` | `UserPromptData` | `povCharacter`, `sceneSetting`, `presentCharacters`, `instructions`, `narrativePovOverride` (`TurnInput.narrativePov`, empty when the part is told the way of the book) |
| Lorebook entry payload | `ProcessLorebookStep` (one data object for all active entries) | `LorebookTemplateData` | the four above + `narrativePov`, `narrativeTense`, `style` |
| Condition of a lorebook entry | `LoreConditions` (`domain.components`), before the filter of the entry | a `LorebookTemplateData.fork()` | the same variables as the payload; the context is a fork, so a `setvar` in a condition changes nothing, and the result is read as true or false ([A condition for an entry](../user/lorebooks/entries.md#a-condition-for-an-entry)) |
| Master template | `PrepareContentStep` (twice: token estimate on a fork, then for real) | `MasterTemplateData` | `backgroundLore`, `narrativePov`, `narrativeTense`, `style`, `summaries`, `annotations` (the open annotations marked `sendToPrompt` of the parts in the prompt; only the final render has them) |
| Summary prompt | `SummaryServiceImpl.createSummaryPayload` | `SummaryTemplateData` | `backgroundLore`, `text` (the parts to summarize) |
| Meta summary prompt | `SummaryServiceImpl.createMetaSummaryPayload` | `MetaSummaryTemplateData` | `backgroundLore`, `summaryBlocks` (the summaries to merge, oldest first) |
| Redraft system prompt and redraft prompt | `RedraftServiceImpl.createPayload` (an estimation render of both on a fork, then for real: the system prompt is the system message, the story before the part follows as the earlier messages, the redraft prompt is the last message) | `RedraftTemplateData` | `text` (the part), `redraftInstructions` (with the snippet of the setting *Make it shorter* / *Make it longer* after them when the author asked for another length: plain text, `ManuscriptService.getRedraftShorter` / `getRedraftLonger`, inherited from the folder and the user, `Defaults.redraftShorter()` / `redraftLonger()`), `previousStory` (only a note that the story follows as messages), `summaries`, `followingStory`, `backgroundLore` (stored on the part), `narrativePov`, `narrativeTense`, `style`, and the turn of the part: `povCharacter`, `sceneSetting`, `presentCharacters`, `instructions`, `annotations` (the open annotations of the part when the redraft is asked to deal with them), and for the redraft of a passage `selection`, `selectionBefore`, `selectionAfter` (all `null` for the whole part, so `{{#selection}}` tells the cases apart) |
| Impersonate prompt | `ImpersonateServiceImpl.createPayload` (an estimation render on a fork, then for real) | `ImpersonateTemplateData` | `impersonateInstructions` (the guidance of the author), `outline` (the plan a caller gives), `previousStory`, `summaries`, `backgroundLore` (stored on the last part), `instructionExamples` (the instructions of the last three parts that have some, oldest first), `narrativePov`, `narrativeTense`, `style`, `sceneSetting`, `povCharacter`, `presentCharacters` (of the request, else of the last part) |
| Annotate system prompt and annotate prompt | `AnnotateServiceImpl.createPayload` (as the redraft) | `AnnotateTemplateData` | the variables of the redraft prompts with `annotateInstructions` instead of `redraftInstructions`, `annotations` (the open ones the part has), `facts` (what extensions know about the story at the part, from the `AnnotationFactsRegistry`, see [Facts for the annotation](plugins/annotation-facts.md); empty without a provider) and `outputFormat` (the description of the answer of the mode; the service writes it, a prompt of the author has to print it) |
| Title page and front matter of an export | `ExporterBase` (the title page of every format that has one, `DEFAULT_EXPORT_HEADER_TEMPLATE`, and the YAML block of *Markdown with front matter* and the Obsidian vault, `DEFAULT_EXPORT_FRONT_MATTER_TEMPLATE`; the text is the text of the book, a folder above it, the user's own from *Settings → Exports* or the default, see [Services](services.md)) | `ExportHeaderTemplateData` / `ExportFrontMatterTemplateData` | the title page: `title`, `author`; the front matter: `title`, `author`, `language` and `exportDate`. Not part of a generation: no context, no macros of the story |
| Authorship statement of an export | `ExporterBase` (the end of every format that `usesAuthorship()`, `DEFAULT_EXPORT_AUTHORSHIP_TEMPLATE`, when *Include authorship statement* is on; the user's own from *Settings → Exports*, or the book's or a folder's, see [Services](services.md)) | `ExportAuthorshipTemplateData` | `title`, `author`, `totalWords`, `writtenWords`, `generatedWords`, `writtenPercent`, `generatedPercent` and `models` (the models of the generated parts, comma separated). Not part of a generation either |

The order of the [generation pipeline]
## The story in the templates

The platform's `TemplateContext` and `TemplateData` know no story: its {%{`{{char}}`}%}, {%{`{{group}}`}%},
{%{`{{scenario}}`}%}, {%{`{{summary}}`}%} render empty. Every data class of Marginalia and of the plugins extends
`StoryTemplateData` (`domain.templates`), whose context is a `StoryTemplateContext`: the point of view character, the present
characters, the scene, the narrative settings, the book, the latest summary and `summaryLookup`, and the properties
({%{`{{povCharacter}}`}%}, {%{`{{sceneSetting}}`}%}, `manuscriptName`...) that every template falls back to. `story()` (or
`StoryTemplateContext.of(context)`) gives the story context; code that builds a context creates a `StoryTemplateContext`.
`StoryMacros` (a bean, `install`) gives the hints of the macros the descriptions of a book (`Macros.describe`).

## Template values of extensions

An extension adds a variable to every template of a book with `TemplatePropertyRegistry.register(owner, name, description,
provider)` (`extensions` package; static, like the macros, since contexts are created with `new`) and removes its names with
`unregister(owner)` when it unloads. The name is a letter followed by letters, digits, `-` and `_`
({%{`{{temporary-npcs}}`}%} of the Temporary NPCs plugin). `StoryTemplateContext.property` falls back to the registry after
its own properties: the `Provider` gets the book of the context (`getManuscript()`, set wherever the context gets the
book's name: the generation, the summaries, the lore activation and its preview) and its value is kept in the context for the
rest of the render (a `fork()` shares it, so the estimation render and the real one agree). A context without a book, or a
provider that throws, gives an empty text (the failure is logged). Because the property resolves, the check of a template
(`TemplateService.isValidTemplate`) does not list the name as unknown; the hints of a template field list it with its
description through `TemplateContext.extraPropertyHints()` (platform; texts already in the language of the user, since an
extension's texts are no keys of a bundle).

## Closest parts and summaries

`closest-message::n`, `closest-summary::n` and `current-message` (`TemplateData.closestMessage` / `closestSummary` /
`currentMessage`) read the context: the messages (`getMessages()`, the position counts back from the end), `summaryLookup` (of
the `StoryTemplateContext`, an
`IntFunction` set by `GenerationStepBase.createTemplateContext`, it walks the branch from its end and reads the n-th summary only
when a template asks, a long branch has many) and `currentMessage` (the stored text of `GenerationRequest.getNode()`, set for a
regenerate and a swipe only). Their argument may be a macro: the translator turns the nested macro into a sub-expression
before the helper is called.

## Macros that run commands

`{{command::name::arg::arg}}` (`Macros`, `TemplateData.command`) runs a [command](commands/writing-commands.md#commands-in-macros)
that is declared `readOnly` and `availableInMacros`; the macro is static, so templates compiled (and cached) before an extension
brought the command keep working. `TemplateData.command` hands the call to the `CommandMacroRunner` of the
`TemplateContext`; a render without one (the summaries, the exports) leaves the macro empty. A name that is not such a command
renders as `Error`, like a variable that does not exist.

The generation sets a `CommandMacros` (`domain/service/impl/generation`) in `GenerationStepBase.createTemplateContext`. It
runs the command lazily, when the helper is reached, with `CommandService.executePositional` in the scope
`CommandScopes.forManuscript(book)` and waits for the answer on the worker thread of the generation (120 seconds at most; a
command that fails or runs out of time renders nothing and is not kept). The answers are kept in the attributes of the part the
generation continues from (the last part of the branch before the new one, `commandMacroCache`: an object with
`name`+arguments as the key), so the estimation render of the master template, the real one, the lorebook entries and a second
generation from the same part run the command once. A regenerate and a swipe (`GenerationRequestType`) do not read what is
kept, and the first answer they get replaces everything kept before; the first part of a book has nothing to keep it with
(the answers live for that generation only). Saving the answer is best effort, a failure is logged and the generation goes on.
`TemplateContext.fork` shares the runner, so a dry render does not run the commands twice.

## Expressions

`{{eval::expression}}` (`Macros`, `TemplateData.eval`) gives `true` or `false` for a small expression language, parsed and evaluated by
`ExpressionEvaluator` (`domain.templates.macros`): `or` / `||`, `and` / `&&`, `not` / `!`, parentheses, the comparisons `== != < <= > >= ~=
contains has` and operands that are quoted texts, numbers, `true` / `false`, names, `.local` and `$global` variables. The whole expression
is read before anything is evaluated and every name is checked then (`Environment.knows`), so an unknown name is an error also in an
`and` / `or` branch that is not reached. `TemplateData.ExpressionEnvironment` answers the names: a property of the data or of the
`TemplateContext` (`hasProperty` / `resolveProperty`), else a macro with no arguments (`Macros.find`, `minArgs == 0`, not `if`), and
the variables through `getVar`. A text is only ever in quotes, on purpose: unlike the plain text of `{{if text}}` (always true), a word
that is not a name cannot turn a typo into a true result. An `ExpressionException` (syntax, unknown name) is logged at debug level and the
macro renders `MacroHelpers.MISSING_VALUE` (`Error`), like any name that is not defined; the lorebook condition (`activationCondition`) takes a
result of `Error` as `CONDITION_ERROR`. `==` / `!=` / `~=` compare numbers by value when both sides are numbers (`BigDecimal`), the
ordering operators are false for a side that is not a number, `has` splits the list at `,` `;` and line breaks. It is not
a `Macros.IF` condition: `{{if {{eval::...}} }}` is the way to use it there.

## Joining texts

`{{join::separator::a::b::c}}` (`Macros`, `TemplateData.join`) puts the separator between the texts that follow it, any number of
them (macros included, they are evaluated first like every argument). Empty texts are left out, so an optional macro such as
`{{getvar::missing}}` leaves no stray separator; a single text gives itself, a separator alone gives nothing.
