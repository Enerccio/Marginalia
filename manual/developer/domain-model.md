---
label: Domain model
order: 960
verified: 4e97d6fa7
covers:
  - marginalia/src/main/java/com/github/enerccio/marginalia/domain/model
  - marginalia/src/main/java/com/github/enerccio/marginalia/domain/traits
  - marginalia/platform/src/main/java/com/github/enerccio/llm/commons/domain/listener
  - marginalia/platform/src/main/java/com/github/enerccio/llm/commons/domain/security/model
  - marginalia/src/main/java/com/github/enerccio/marginalia/domain/service/impl/SummaryServiceImpl.java
  - marginalia/platform/src/main/java/com/github/enerccio/llm/commons/domain/service/impl/CleanupServiceImpl.java
  - marginalia/src/main/java/com/github/enerccio/marginalia/domain/service/impl/BackupServiceImpl.java
---

# Domain model

The entities Marginalia stores, how they relate, and the rules every entity follows: identity, ownership, soft
delete, extended attributes and cleanup. Entities are in `domain/model/` (base classes), `domain/model/impl/` and
`domain/security/model/User.java`. How the tables are created and changed is in [Database & migrations](database.md).

## Names in code and UI

Some entities kept their early names. The UI and this manual use the names on the right:

| Class | Table | In the UI |
|---|---|---|
| `Manuscript` | `manuscripts` | Book |
| `ChatMessage` | `messages` | Part (of the story) |
| `Summary` | `summaries` | Summary |
| `Annotation` | `annotations` | Annotation (a note on a passage of a part); a subclass of `AnchoredPassage`, the same table holds the passages of the extensions |
| `AnchoredPassage` | `annotations` | A passage of a part (range and quote) with a kind of an extension; see [`AnchoredPassage`](#anchoredpassage) |
| `MessagePrompt` | `message_prompts` | Prompt of a part (*Show Prompt*) |
| `MessageRevision` | `message_revisions` | A version of the text of a part (*History*), see [Version history](version-history.md) |
| `Lorebook`, `LorebookEntry` | `lorebooks`, `entries` | Lorebook, entry |
| `AI`, `OpenAICompatible`, `ExtensionAI` | `ais`, `ais_openaicompat`, `ais_extension` | Inference provider |
| `Usage` | `usages` | Tokens sent / generated column of the Inference Providers tab |
| `ManuscriptStatistic`, `ActivityInterval`, `ManuscriptSize` | `manuscript_statistics`, `activity_intervals`, `manuscript_sizes` | The writing statistics of a book per day: counts, time, size, see [Writing statistics](#writing-statistics-manuscriptstatistic-activityinterval-manuscriptsize) |
| `Protocol`, `ChatCompletionProtocol` | `protocols`, `protocols_chatcompletion` | Protocol |
| `Tag`, `TagRelation` | `tags`, `t2e` | Tag |
| `Setting`, `AppSettings`, `UserSetting`, `StylesSetting`, `ExportSettings`, `NotificationSettings` | `settings` | Settings page, admin settings; `StylesSetting` holds the text styles of a user (see [Text styles](ui.md#text-styles)); `ExportSettings` the style and the changed templates of each export format (see [Story export](services.md#story-export)); `NotificationSettings` the switch and the chosen entries of the desktop notifications (see [Desktop notifications](plugins/notifications.md)) |
| `User` | `users` | User |
| `Permission` | `permissions` | What an administrator allowed a user to do, see [Permission](#permission-what-a-user-was-allowed) |
| `Agent`, `AgentRun`, `AgentMessage` | `agents`, `agent_runs`, `agent_messages` | Agents, see [Agent and AgentRun](#agent-and-agentrun-agents) |
| `AgentRunPair` | `agent_run_pairs` | A plain entity (not a `BaseEntity`): which item of the working copy of a run is which item of the original, see [Agent and AgentRun](#agent-and-agentrun-agents) |
| `Resource` | `resources` | Resources tab, image attachments of a part (story editor, exports) |

## Overview

```mermaid
erDiagram
    User ||--o{ Manuscript : owns
    User ||--o{ Lorebook : owns
    User ||--o{ AI : owns
    AI ||--o{ Usage : "used by users"
    User ||--o{ Usage : owns
    User ||--o{ Protocol : owns
    User ||--o| UserSetting : has
    User ||--o{ Folder : owns
    Folder |o--o{ Folder : "parent / children"
    Folder |o--o{ Manuscript : contains

    Manuscript }o--o| AI : "generates with"
    Manuscript }o--o| Protocol : "generates with"
    Manuscript }o--o| Lorebook : "uses"
    Manuscript ||--o{ ChatMessage : "story parts"
    Manuscript |o--o| ChatMessage : "activeLeaf"

    ChatMessage |o--o{ ChatMessage : "parent / children"
    ChatMessage |o--o| Summary : "summary"

    Lorebook ||--o{ LorebookEntry : entries
    Lorebook }o--o{ Lorebook : "subbooks"

    Tag ||--o{ TagRelation : ""
    TagRelation }o--|| Manuscript : "objectId + clazz"
    TagRelation }o--|| Lorebook : "objectId + clazz"
    TagRelation }o--|| LorebookEntry : "objectId + clazz"
    TagRelation }o--|| Folder : "objectId + clazz"
```

Every entity except `User` and the [GPUs](#gpus-gpu-gpulock-gpustep) of the installation has an owner (the [job log](#the-job-log-job-jobcall) is the one place where it can be empty), so each user has a separate set of books, lorebooks, providers, protocols
and settings. The relationships between them never cross users: a book can only use the owner's provider, protocol
and lorebook.

## Base classes

```mermaid
classDiagram
    class BaseEntity {
        Long id
        String uuid
        boolean deleted
        Date creation
        Date modification
    }
    class OwnedEntity {
        User owner
    }
    class ExtendableEntity {
        byte[] extendedContent
        String _fulltext
        JsonObject attributes
    }
    BaseEntity <|-- User
    BaseEntity <|-- OwnedEntity
    OwnedEntity <|-- ExtendableEntity
    ExtendableEntity <|-- Manuscript
    ExtendableEntity <|-- ChatMessage
    ExtendableEntity <|-- Summary
    ExtendableEntity <|-- Lorebook
    ExtendableEntity <|-- LorebookEntry
    ExtendableEntity <|-- Resource
    OwnedEntity <|-- Usage
    OwnedEntity <|-- ManuscriptStatistic
    OwnedEntity <|-- ActivityInterval
    OwnedEntity <|-- ManuscriptSize
    ExtendableEntity <|-- AI
    ExtendableEntity <|-- Protocol
    ExtendableEntity <|-- Tag
    ExtendableEntity <|-- TagRelation
    ExtendableEntity <|-- Setting
    AI <|-- OpenAICompatible
    AI <|-- ExtensionAI
    Protocol <|-- ChatCompletionProtocol
    Setting <|-- AppSettings
    Setting <|-- UserSetting
```

### `BaseEntity` - identity and soft delete

| Field | Column | |
|---|---|---|
| `id` | `id` | Database key, generated by Hibernate (`GenerationType.AUTO`, a `<table>_SEQ` table per hierarchy). Used for relations and inside one installation only. |
| `uuid` | `uuid` (unique) | Stable identity, set on the first save. Used wherever an entity leaves the database or must be found again: URLs (`/view/<uuid>`), backups, exports, imports, extension data. |
| `deleted` | `is_deleted` | Soft delete flag. |
| `creation`, `modification` | | Set by the repository on save. Siblings in the story tree are ordered by `creation`. |

`equals` and `hashCode` use the `id`, so don't put unsaved entities into hash-based collections.

**Soft delete.** `delete(entity, false)` - the normal delete - only sets `deleted = true`. All finder queries skip
deleted rows, so to the application the entity is gone, but the row stays and other rows can still point at it. The
administrator's *Cleanup* page later purges deleted rows that nothing needs any more (see [Cleanup references](#cleanup-references)).
`delete(entity, true)` removes the row right away; it is used where nothing can reference the row, e.g. replaced
messages during a backup restore.

**A soft delete takes the dependent rows with it.** The services whose entities own other rows override `delete` and,
when it is not a hard delete, soft delete those rows first (the `OWNED_BY` / `OWNS` rows of the
[cleanup references](#cleanup-references)), so the trash and the cleanup see the whole group deleted:

| Deleted | Also deleted |
|---|---|
| `Manuscript` | all its `ChatMessage`s and their `Summary`s (`ChatMessageService.softDeleteForManuscript`), its `TagRelation`s |
| `ChatMessage` | its `Summary`, its `Annotation`s, its `MessageRevision`s (`MessageRevisionService.softDeleteForParts`) and all messages below it (children, their children...) |
| `Lorebook` | its `LorebookEntry`s (through `LorebookEntryService.delete`, so with their tag relations), its `TagRelation`s |
| `LorebookEntry` | its `TagRelation`s (positive and negative) |
| `AI` | its `Usage`s |
| `Tag` | its `TagRelation`s |

A book has thousands of messages, so the messages and summaries are soft deleted with one bulk `UPDATE` per kind
(`softDeleteByManuscript`, `softDeleteByIds`; `deleted = true, modification = now`): the rows are not loaded, no entity
listener or event runs and `extendedContent` stays as it is. The rest goes through the services' `delete`. Objects that
only *reference* the deleted one (a book using a deleted provider or lorebook, a lorebook that includes the deleted one
as a subbook) are not deleted. A hard delete does not cascade. Code that adds an entity owned by another one has to add
it to the cascade, or the owned rows stay live while their owner is in the trash.

### `OwnedEntity` - ownership

`owner` (column `userId`) is the user the entity belongs to; `null` for installation-wide rows (`AppSettings`).
`OwnedServiceImpl.save` fills it with the current user when a new entity has no owner. Lookups that start from
user input go through the owner-aware finders:

| Method | Returns |
|---|---|
| `findAllForUser()`, `findAllIdsForUser()` | Non-deleted entities of the current user. |
| `findForUser(uuid)` | The entity with this uuid if it belongs to the current user and isn't deleted, otherwise `null`. |
| `find(id)` | Any entity, regardless of owner and `deleted` - only for ids taken from the user's own data. |

### `ExtendableEntity` - extended attributes

Most of an entity's data is not in table columns but in one JSON document stored in the `extendedContent` blob. Two
kinds of fields end up there:

- fields annotated `@ExtendedAttribute` (they are also `@Transient`, so Hibernate ignores them), and
- `attributes`, a free-form `JsonObject` for extensions. Its keys are stored with the prefix `attributes_` next to
  the other fields.

```json
{
  "instructions": "Mara finds the lighthouse logbook.",
  "response": "The logbook was heavier than she expected...",
  "modelUsed": "gpt-4.1",
  "request": "2026.10.08Z14:03:11.512",
  "attributes_reviewer": { "reviews": [ ... ] }
}
```

`ExtendableEntityListener` converts between the fields and the document:

- **Load** (`@PostLoad`): the JSON is parsed and the fields are set. Supported field types are `String`, numbers,
  `Boolean`, `Date` (ISO-8601 instant in UTC, e.g. `2026-10-09T08:15:30.123Z`; values in the old `yyyy.MM.dd'Z'HH:mm:ss.SSS` format, written in the server's time zone, are still read), enums (by name) and any type for `inject = true`: a `JsonObject` has its keys stored flat as `<injectPrefix>_<key>`, any other type is converted with Gson (object-shaped results are flattened the same way, lists and scalars are stored under the plain `injectPrefix` key).
- **Types**: the values are written with `toString()`, so a field can't be a collection. A list is kept as a JSON string
  in a `String` field with typed accessors, like `ChatMessage.imageAttachments` (`getImages()` / `setImages(...)`, a JSON
  array of `ImageAttachment(resource uuid, caption, anchor, wrap, width)`: the 3x3 `ImageAnchor` of the image (null: after the text, centered), whether the text flows around it (beside it at the left or the right, in two columns on both sides of one in the middle) and its width in percent of the text (null: its size, 30 for one with text on both sides); old values without the last three keep the look they had, and the viewer and the exports place the images with `PartLayout`).
- **Save**: `JpaExtendableRepository.save` serializes the fields into `extendedContent` before the entity is written.

**Compression.** The document is mostly text, and an entity keeps it next to the fields made from it, so
`ExtendableEntity` stores it gzipped when it is 256 bytes or more: `setExtendedContent` compresses and
`getExtendedContent` gives the plain JSON, so only the field of the column is compressed and the code that works with
the bytes doesn't change. A row stored plain (before app version 6) still reads - a gzip stream starts with `1f 8b`,
which no JSON or text does - and is compressed when it is saved again; `ExtendedContentMigration` does it for all of them
once. What reads the column without the entity (`SELECT e.extendedContent`, the trash viewer) must call
`ExtendableEntity.plain(bytes)`.

Because the fields are `@Transient`, Hibernate's dirty checking doesn't see them. **A change to an extended attribute
is only stored by calling the service's `save`.** Changing it on a managed entity and letting the transaction commit
does nothing.

`saveWithoutEvent` writes `extendedContent` as it is, without serializing the fields first. It is used when
`extendedContent` was set directly - copying the JSON of a backup into a restored entity - and must not be overwritten
by the (empty) fields. The repository then reads the fields back from the JSON and rebuilds `_fulltext` from them.

### Full-text column

Every `ExtendableEntity` table has a `_fulltext` text column (`clob`, `@Lob String`) next to `extendedContent`: the text of the entity that a search
should find, in one place, even when the text is spread over columns and JSON. Fields annotated `@Fulltextable`
(a column such as `LorebookEntry.name` or an `@ExtendedAttribute`) are collected by `ExtendableEntityListener`:

- `serialize` (called by every `save`) writes `_fulltext` right after `extendedContent`: the string value of each
  marked field (`toString()`, dates as ISO-8601), empty ones skipped, joined by a newline in declaration order.
  An entity without marked fields, or with all of them empty, has `NULL`.
- `updateFulltext` rebuilds only `_fulltext`, from the fields as they are. `saveWithoutEvent` uses it after reading the
  fields from the restored JSON, and `FulltextMigration` uses it to fill existing rows.

| Entity | Fields in `_fulltext` |
|---|---|
| `Manuscript` | `name`, `description` |
| `Lorebook` | `name` |
| `LorebookEntry` | `name`, `payload` (an entry not yet converted), `sections` (the text of the sections, `LoreSections.toString`), `comment` |
| `ChatMessage` | `response` |
| `Summary` | `summary` |

### Full-text search

The searches over `_fulltext` are `ChatMessageService.searchFulltext(manuscript, query)`, used by the search of
the story tree. `FulltextQuery.parse` splits the query into words (double quotes make a phrase); a part matches when its
text contains every word. In SQL (`ChatMessageRepository.findFulltexts`) each word is a
`_fulltext LIKE :pattern ESCAPE '\'`, built like the name filter of the book list (`LikePatterns.fromWildcards`): `*`
becomes `%`, and `\`, `_` and `%` are escaped so they are searched as typed. Only the id and `_fulltext` of the
messages are read, never the whole entity. SQLite's `LIKE` ignores case only for A-Z, so every word is also tried in
lower case, upper case and capitalized (`FulltextQuery.likePatterns`), which covers accented letters in the usual
spellings; a word written in mixed case in the text (`ŽlutÝ`) is not found by a differently cased query. The snippet
shown with a hit is cut from the text by `FulltextQuery.snippet`. The service checks that the book belongs to the
current user. The advanced search of the book list uses the same `LIKE`s over all the candidate books at once
(`ChatMessageRepository.findFulltextHits`, ids only) and, unless it searches all branches, keeps the books whose hit lies on
the branch of the active part (`findActiveBranchIds`, a walk up the parent links).

Like `extendedContent`, the column is invisible to dirty checking of the fields, so it is only current after a
service `save`. Marking a field of an entity that already has rows (or changing which fields are marked) leaves old
rows out of date: add an app migration that calls `updateFulltext` for the entity, as `FulltextMigration` does (see
[Database & migrations](database.md#startup-migrate-then-validate)).

Why most fields live in JSON:

- Adding or removing a field needs no database migration.
- Extensions can store data on any entity (`getAttributes().add("myplugin", ...)`) without their own tables.
- Book backups copy `extendedContent` as a whole, so extension data and new fields of books and parts travel with
  them; lorebook exports and the lorebooks in a backup carry the `attributes` of lorebooks and entries (see
  [Backups and copies](#backups-and-copies)).

The price is that extended attributes can't be queried or indexed in SQL. Anything the application filters, sorts or
joins on is a real column: relations, `name`, `enabled`, `ordinal`, `published`, `lastOpened`, `tokenCount`,
`wordCount`...

## Books and the story

### `Manuscript` (book)

| Field | Stored | |
|---|---|---|
| `name` | column | Title. |
| `description` | JSON | Description shown in the book list. Also `@Fulltextable`. It used to be a column as well; V9 moved what only the column had into the JSON and dropped the column. |
| `ai`, `protocol` | FK columns | Inference provider and protocol used for generation. |
| `lorebook` | FK column | The book's lorebook (with its sub-lorebooks). |
| `folder` | FK column `folder_id` | The [folder](folders.md) the book is in, null is the top level. `@CleanupReference(WEAK)`: purging the folder unlinks a living book. A working copy of an agent is put in the folder of its original. |
| `activeLeaf` | FK column | The last part of the branch currently shown and continued. |
| `published` | column | Readable by everyone at `/view/<uuid>`. |
| `agentic` | column | The working copy of an agent. The lists of the UI leave these books out (`ManuscriptService.findAllRegularForUser`, `searchRegularManuscripts`); `findAllAgenticForUser` and `searchAgenticManuscripts` return only them, `findAllForUser` and `searchManuscripts` both kinds. |
| `lastOpened` | column | When the owner last opened the book; orders the book lists. |
| `template`, `pov`, `tense`, `style`, `userPrompt`, `summaryPrompt`, `metaSummaryPrompt`, `redraftSystemPrompt`, `redraftPrompt`, `redraftShorter`, `redraftLonger`, `annotateSystemPrompt`, `annotatePrompt`, `annotateInstructions`, `impersonatePrompt` | JSON | The book's prompt overrides (*Prompts* tab); empty means inherited: the folders above the book, then the user's defaults from `UserSetting`, then `Defaults` (see [Folders](folders.md#resolving-a-setting)). |
| `language` | JSON | Language of the story (`Language`; null is inherited from the folders, English at the end of the chain; `getLanguage()` still says English then and `getOwnLanguage()` null): the `lang` of the story views, which the browser uses for hyphenation and justification, and the language of the exports. |
| `showBookStyles` | JSON | Legacy story display option (the Book style on or off). Read only while `partStyle` is not set, never written any more. |
| `partStyle` | JSON | The id of the text style the author chose for this book (a built in style or one of the user, see [Text styles](ui.md#text-styles)); empty follows the default style of the user. |
| `autoAnnotate`, `autoAnnotateInstructions`, `autoAnnotateModel`, `autoAnnotateProtocol`, `autoAnnotateAccept`, `autoAnnotateRedraft`, `autoAnnotateAcceptRedraft` | JSON | The automatic annotation of a generated part (Tools menu of the story, `AutoAnnotateDialog`; run by `AutoAnnotate`). The getters of the flags return `false` when unset. The model and the protocol are the **uuids** of an AI and a protocol, not ids (a restored backup can't point at somebody else's model: they are looked up among the ones the user can use, `AutoAnnotate.byUuid`, and an unknown or deleted one means the model of the book). |
| `watchedPhrases`, `phraseWatch` | JSON | The book's own [phrase watch list](services.md) (`List<WatchedPhrase>`, `domain.model`: `phrase`, `regex`, `template` (uuid of an `AnnotationTemplate` of the user settings, null is the built-in note), `disabled`; a list is stored as one JSON value) and whether the parts generated in it are scanned (`getPhraseWatch()` is `false` when unset). The same list is on `Folder` and `UserSetting`; `PhraseWatchService.resolve` adds them up. |
| `showImagesToReaders` | Boolean | Whether the readers of the published book see the images of its parts (the owner always does); not set means yes. The check box *Show the images to readers* of the *About* tab. |
| `backupStrategy`, `backupStrategyValue`, `backupStrategyCurrentValue` | JSON | Per-book backup override and its progress counter. |

Tags of a book are `TagRelation`s (see [Tags](#tags)).

`plan` (JSON, a list of `PlannedScene`) holds the planner of the book, see [`PlannedScene`](#plannedscene-the-planner-of-a-book).

### `PlannedScene` (the planner of a book)

A scene the author plans to write: `uuid`, `title`, `sceneSetting`, `povCharacter`, `presentCharacters`, `instructions` (the fields of the new turn form), `narrativePov` (another point of view for the scene, `null` for the one of the book) and `done`. The list is
the extended attribute `Manuscript.plan` (`@ExtendedAttribute(inject = true, injectPrefix = "plan")`: a list can't be flattened into keys, so it is stored as one JSON value), so there
is no table and no migration, and the scenes are in the backups and copies of the book. `Manuscript.getPlan()` never returns null; a list that is changed on the entity is stored only
when the book is saved, so changes go through `PlannerService`, which reads the book again (`ManuscriptService.update`), changes a copy of the list, saves it and tells the listeners
(`onChange`, by the uuid of the book: the Planner tab and the plot wizard use it). The order of the list is the order of the planner. The tab is `ui.dialogs.story.PlannerPanel`
(`PlannedSceneDialog` edits a scene), added to the story editor by `createPlannerTab` of `ManuscriptStoryPart` and to the drawer of the phone story part; a click puts the scene into
`NewTurnForm.restoreState` (`PlannerPanel.toFormState`) and opens the popover of the form.

### `Folder`

A group of books, nested through `parent` (a column, `OWNED_BY` for the cleanup), with a `name` (column), a `description` and the same thirteen text settings and the language as a book, all extended attributes where null means inherit; tags like a book. Its `watchedPhrases` (the phrase watch list of the books below it) are added to the user's and the book's, not inherited like a text; the folder backup carries them (`BackupFolders.PHRASES`). Described in [Folders](folders.md). Migration V21.

### `Page` (the notes)

A page of a user's notes, a small wiki (table `pages`, migration V35): `title` (column, unique in its namespace ignoring the
case, at most 120 characters without brackets, a bar or a line break), `objectUuid` (column, the namespace: `null` for the
user's global notes, else the uuid of the object the pages belong to, a book for the Story Notes), `root` (column, the main
page of the namespace, created on demand by `PageService.root` and never deleted) and the extended attributes `content`
(Markdown, at most 100,000 characters), `tags`, `aiVisible` (null means visible) and `changedByCommand`. The title and the
content are in the full-text column. Indexed by `(userId, objectUuid, is_deleted, title)`.

`PageService` (`PageServiceImpl`) cleans the values (`domain.service.pages.PageTexts`), keeps the titles unique, lists a
namespace in pages (`list`/`count`, the lazy grid), searches all the user's pages (`FulltextQuery`: a SQL prefilter, then the
query on the text), finds the backlinks, renames with the links (`rename` changes every `[[link]]` to the page in all
namespaces) and tells listeners of a namespace (`onChange`/`changed`). Links are `PageLinks`: `[[Title]]` in the same
namespace, `[[global:Title]]`, `[[<uuid>:Title]]`, each with an optional `|shown text`; `linkify` turns them into Markdown links
`#page:<global|uuid>/<title>`. A page lists the images uploaded to it (`images`, uuids of image resources; `uploadImage`, saving links them to the page, so the cleanup purges them with it; `dropImages` deletes those the page no longer lists or shows); the text shows one as `![caption](resource:<uuid>)` (`LoreImages`), `PageImages` turns that into an address of the session for the reader, and a book backup carries them (`BackupResources` walks `pages[]`). `suggestLinks` gives what fits a link being typed (pages, the global notes, books with their folder path; after a prefix the pages of that namespace), which `PageLinkHelper` shows in a popover under the text (`JavascriptLibrary.watchOpenToken` reports what follows `[[`, `replaceTextAreaRange` puts the choice in). The UI is `ui.components.pages.PagesBrowser` (read, edit, all pages, search), shown by
`GlobalNotesWidget` (the drawer of the global notes, added by `Main`) and by the Story Notes plugin for a book.

The pages of a book are in its backups and copies (`BackupPages`, the key `pages`: `PageService.exportNamespace` and
`importNamespace`, which renames the namespace in the links), and the cleanup purges them with the book (`PageServiceImpl` is a
`CleanupContributor`). A namespace that is not a book has no such link: an extension that keeps pages for its own objects
deletes them itself (`deleteNamespace`).

### `ChatMessage` (part) and the story tree

The story is a **tree** of parts. Each part points to its `parent` (`null` for the first part) and to its book
(`parentScript`). The book's `activeLeaf` selects one path from the root - the branch the user sees.

```mermaid
flowchart LR
    P1["#1"] --> P2["#2"] --> P3["#3"] --> P4a["#4"] --> P5a["#5 ★ activeLeaf"]
    P3 --> P4b["#4 (swipe)"]
    P3 --> P4c["#4 (swipe)"] --> P5c["#5"]
```

| Action in the UI | In the tree |
|---|---|
| Generate the next part | New child of the active leaf, which becomes the new active leaf. |
| Swipe | New sibling of the last part (another child of its parent). Moving between swipes sets `activeLeaf` to the deepest last descendant of the chosen sibling (`ChatMessageService.swipeTo`). |
| Regenerate | Replaces the text of the last part in place. |
| Branch story | Copies a part as a new sibling (`ChatMessageService.branch`), so the story can continue differently from there. |
| Merge into previous part | The text, original text, reasoning and images of the part are appended to its parent, the prompt fields and `attributes` are the ones the author reviewed (`PartMerge`), then the part is deleted like below (`ChatMessageService.mergeIntoPrevious`). Refused for a root and for a parent with other children. |
| Delete a part | Its children are re-attached to its parent, then it is deleted (`deleteNodeAndMigrateChildren`). |

Siblings are ordered by `creation`. The branch from the root to a leaf is read with a recursive SQL query
(`JpaChatMessageRepository.findBranchFromLeaf`).

| Field | Stored | |
|---|---|---|
| `parent`, `parentScript` | FK columns | Tree position and book. |
| `summary` | FK column | Summary covering this part and the parts before it (see below). |
| `tokenCount`, `wordCount` | columns | Size of the text, summed for the book statistics. |
| `response` | JSON | The text of the part. |
| `originalResponse` | JSON | The text as the LLM produced it: filled chunk by chunk by `InferenceStep`, cleared by `GenerateNewMessageStep` (regenerate), never changed by editing; `null` for a part that was not generated. The authorship (*Highlight Generated Text*, the ratio, the export statement) is not read from it but from the versions of the history, see [Version history](version-history.md#who-wrote-the-words); it only stands in for a part whose history is switched off. The column `edited` was dropped (V27): the history tells what was edited. Existing parts got a copy of `response` from `OriginalResponseMigration`. |
| `responseReasoning` | JSON | Reasoning of a reasoning model. |
| `instructions`, `sceneSetting`, `povCharacter`, `presentCharacters` | JSON | The instruction panel it was generated from (`TurnInput`). |
| `narrativePov` | JSON | How this one part is told instead of the point of view of the book, `null` for the one of the book. `ManuscriptService.getPov(book, part)` gives the one that counts. |
| `builtPromptTokens` | JSON | Tokens of the full prompt sent to the model. The prompt itself and the activated lore (*Show Prompt*) are not in the part, see [`MessagePrompt`](#messageprompt). |
| `tokenBreakdown` | JSON | Token counts of the prompt (`PromptTokenBreakdown`, JSON in an extended attribute); `null` for parts generated before it was recorded. |
| `modelUsed`, `protocolUsed`, `promptTokens`, `tokenReasoningCount` | JSON | Generation metadata. |
| `request`, `ttft`, `reasoningEnd` | JSON | Timestamps for the timing metrics. |

Template variables are stored when a part is generated (`GenerateNewMessageStep`): local ones (`setvar`), which
follow the branch, in the new part's `attributes`, global ones (`setglobalvar`) in the book's `attributes`.

The answers of {%{`{{command::...}}`}%} macros are kept in the `attributes` of the part a generation continues from, under
`commandMacroCache` (an object: the name and arguments of the call are the key), so that every render of a generation, and a
later generation from the same part, read the answer instead of running the command again; a regenerate or a swipe drops them
(see [Templating & macros](templating.md#macros-that-run-commands)).

### `MessagePrompt`

What a part was written from: the built prompt (the payload sent to the model as JSON, 100-200 KB for a long story)
and the lore that was in it. It is a row of its own (`message_prompts`, one per part at most, owned by the user of the
part) and not a part of `ChatMessage`, because the parts of a branch are loaded together and a story view holds them as
long as it is open: with the prompt in the part, a book of 50 parts weighed tens of megabytes per load. The parts have
only `builtPromptTokens`; whoever needs the text asks `MessagePromptService`:

| Method | |
|---|---|
| `getBuiltPrompt(part)`, `getBackgroundLore(part)` | The texts, `null` when the part has none (it was typed by the author, or made before prompts were kept). One query each; the impersonate service reads the lore this way, the summary, redraft and annotate services only when the book has no lorebook (otherwise they ask `LorebookActivationService.currentBackgroundLore`, the lore as the lorebooks are now, not the one the part was written with), the story editor, `/show-prompt` and the reviewer the prompt. |
| `store(part, prompt, lore, loreUsage)` | Replaces the prompt of the part (`store(part, prompt, lore)` is the same with no usage); two empty texts and no usage remove it. Called by `GenerateNewMessageStep` after the part is saved (a regenerated part gets the new prompt; the old one is kept in the `ORIGINAL_PROMPT` property, which `CleanupStep` puts back with `ORIGINAL_MESSAGE` when no text arrived). |
| `getLoreUsage(part)` | The lore entries the generation of the part used (`LoreUsage`), `null` when none was recorded. See below. |
| `copy(from, to)` | Branching a part (`ChatMessageService.branch`) and creating a part in the book from a working copy of an agent (`AgentMergeService`) copy the prompt with it. `ChatMessage.copyOf` / `loadFrom` do not. |
| `findAllFor(parts)` | The prompts of many parts in one query, for the backup. |

**Lore usage.** `MessagePrompt` is an `ExtendableEntity` (V24) and has one extended attribute, `loreUsage`: the JSON of a `LoreUsage`, the lore entries the prompt used, each with its uuid, the tokens of its text and of the images it sent (an image counted once, with the first entry that shows it) and the pass of the scan depth that used it (0 = the prompt). `ProcessLorebookStep` builds it from the activated entries (tokens counted with the model of the book) and puts it into `PrePromptData.loreUsage`; `GenerateNewMessageStep` stores it with the prompt. Only the entries that were used are in it (the others are the entries of the lorebooks minus these). `null` means not recorded: the part was made before V24, or the book has no lorebook; an empty list means the lorebook used nothing. It lives here and not in the part so that loading a branch does not carry it; the lore usage report ([`LoreUsageService`](services.md)) reads it with `MessagePromptService.findLoreUsage`, a query for the `extendedContent` column only, without the texts.

The texts are stored deflated (`byte[]` columns, the accessors of the entity take and give plain text). Deleting a part
deletes its prompt with it (`softDeleteForParts`, `hardDeleteForParts`, `softDeleteForManuscript`, like the annotations),
restoring the part from the trash brings it back, and a permanent delete takes it (`CleanupServiceImpl.OWNED_ON_DELETE`).

**Backups.** A backup of a book still has the prompt in the `extendedContent` of the message (`builtPrompt`,
`backgroundLore`, and `loreUsage` when there is one), as it did before the row existed, so backups of all versions have the same format:
`ManuscriptServiceImpl.createBackup` puts the prompt back there and `restoreMessages` takes it out again and stores the row.
The data was moved by `ExtendedContentMigration` (app version 6, see [Database](database.md#startup-migrate-then-validate)).

### `Summary`

A summary belongs to one part and covers that part and all earlier parts back to the previous part with a summary
(see [Summaries](../user/books/summaries.md)). A **meta summary** (`summaryType` = `META_SUMMARY`) stands in for a
range of summaries: it is stored on the part of the newest of them, in place of the summary that part had.

| Field | |
|---|---|
| `summary`, `summaryTokens` | The text and its size. |
| `reasoning`, `reasoningTokens` | Reasoning of a reasoning model. |
| `summaryMessageHash` | SHA-512 of the **block** the summary stands for, see [below](#the-summary-chain). When the story in it changes (edit, regenerate), the hash no longer matches and the generation drops the summary as outdated. |
| `summaryType` | `SummaryType`: `SUMMARY` or `META_SUMMARY`. Missing (null) in data from before meta summaries, `getSummaryType()` returns `SUMMARY` then. |
| `nextSummaryUuid` | Meta summary only: `uuid` of the summary where the merged summaries end, the chain continues with it. `null`: the meta summary reaches back to the root. |
| `replacedSummary` | Meta summary only: the extended content (JSON, as `ExtendableEntityListener` writes it) of the summary the meta summary replaced on its part. Deleting the meta summary can restore it. |

All of them are `@ExtendedAttribute` fields, so no migration was needed and they travel with backups.

A summary is owned by its part (`@CleanupReference(OWNS)`); branching a part copies its summary (all of the fields
above).

#### The summary chain

The summaries of a branch are walked from the newest part to the root (`SummaryService.collectBlocks`; the generation,
the invalidation check and the overview all use it):

- A part with a summary starts a **block**: the part and the parts after it (older), up to the next block.
- After a meta summary the summaries are skipped (they belong to its block) until the one whose `uuid` is its
  `nextSummaryUuid`, which starts the next block. The meta summary block's hash includes the text of the skipped
  summaries.
- The hash of a block is SHA-512 over, part by part: the text of the part, and the text of the summary of the part if
  it has one - except for the head of the block, whose own summary is what the hash checks (it didn't exist yet when
  the hash was made). A normal block has no other summaries in it, so its hash is that of the texts only.

The text of a summary in use can change without touching any hash (`SummaryService.updateSummaryText`, the pencil of the overview and
the import of an exported file, `exportSummaries` / `analyzeImport` / `applyImport`): the hash of a block is made of the texts of its
parts and of the summaries a meta summary stands in for, never of the text of the summary at its head. The summaries inside a meta
summary are the ones that must not be edited.

`SummaryService.resummarize` (*Resummarize all summaries* of the overview, [`ResummarizeDialog`](ui.md)) asks the model for every summary of the active branch again, oldest first, and meta summaries after the summaries they cover (inner ones first): each
summary keeps its `uuid` and its place, only its text and its hash are written, so a meta summary stays linked and an outdated summary is valid afterwards. A stop or an empty answer changes
nothing: the new texts are written together at the end, in one transaction.

Deleting a meta summary (`SummaryService.removeSummary(part, unwind)`) with `unwind` restores the summary from
`replacedSummary`: it is deserialized into a new `Summary`. Because that summary can be a meta summary with its own
`replacedSummary`, unwinding nests. A meta summary takes over the `uuid` of the summary it replaces
(`attachMetaSummary`), and the restored summary gets it back, so the `nextSummaryUuid` of other meta summaries stays
valid. Restoring a backup creates all summaries with new `uuid`s, so `ManuscriptServiceImpl.restoreMessages` rewrites
the `nextSummaryUuid` of the restored meta summaries (also inside `replacedSummary`) to the new ones.

### `AnchoredPassage`

A passage of a part: the range of offsets and what finds it again (`quote`, `contextBefore`, `contextAfter`, below), and nothing else. It
is the base of `Annotation` (migration V26: `SINGLE_TABLE`, table `annotations`, discriminator column `kind`: `EDITORIAL` for an `Annotation`,
`PASSAGE` for an `AnchoredPassage`; `status` and `source` are nullable because a passage has none). A **passage of an extension** is a row
of the base class itself: the column `passageKind` (the id of the `PassageKind` the extension registered, indexed) says whose it is, the extension keeps
its data in `getAttributes()` (nothing to migrate) and makes and finds its passages with `PassageService` (`create`, `createFromQuote`,
`listForPart`, `listForManuscript`, `reattach`, `remove`, `save`). A Java subclass is not possible for an extension (`persistence.xml` is the core's).
`part` is `@CleanupReference(OWNED_BY)`; the root of the hierarchy is `AnchoredPassage`, so the cleanup and the trash name it (`EntityKey(AnchoredPassage.class, id)`).

The anchoring is the same for every kind: `PassageService` does `shift` (an edit of the author), `relocate` (a part generated again),
`moveToPrevious` (a merge), `copyForBranch` (`AnchoredPassage.copy()`, with the extended data), the soft and hard deletes and the backup (`kind` and
`passageKind` are in the marshalled object; a backup without `kind` is an editorial note). `AnnotationService` has the same methods and calls
`PassageService`. A passage that lost its text is `orphan()`ed (`Annotation` through its status, another kind through the extended attribute
`orphaned`) and found again by its quote (`unorphan()`). The queries of the notes (`AnnotationRepository`) only return `Annotation`s, so **a passage is never
in the badge, the annotations tab or the margin**; `PassageKinds` is the registry of the kinds (see [Anchored passages](plugins/anchored-passages.md)).

### `Annotation`

A note of the author, a model, an agent or an extension about a passage of a part (see [Annotations](../user/books/annotations.md)).
A real table (`annotations`, migration V19: the story view, the panel and the cleanup ask by part and status), the rest is
extended content; since V26 the table is shared with [`AnchoredPassage`](#anchoredpassage), which `Annotation` extends. `part` is
`@CleanupReference(OWNED_BY)`: the part takes its annotations to the trash and the purge; the
column `part_id` is also mapped as `partId` (read only), so code without a session (the commands, the UI lists) can tell the
part without loading the lazy proxy.

| Field | |
|---|---|
| `part`, `partId` | The part (of `AnchoredPassage`). Moved by a merge (`AnnotationService.moveToPrevious`) and copied by a branch (`copyForBranch`). |
| `status` | `AnnotationStatus`: `OPEN`, `RESOLVED`, `DISMISSED`, `ORPHANED`. Only `OPEN` is marked in the text (`isMarked`); `ORPHANED` is set by the text (the author can not choose it, `setStatus` refuses it). |
| `source` | `AnnotationSource`: `AUTHOR`, `AI`, `AGENT`, `PLUGIN`, `PHRASE` (a hit of the phrase watch list, `PhraseWatchService`; the label is the entry of the list). |
| `start`, `end` | Columns `startOffset`, `endOffset`: the passage as offsets in the **source** text of the part (`ChatMessage.response`, markdown included), `end` exclusive. Both null: a note about the whole part (`hasRange()` is false), also an orphaned one. |
| `text` | The note. |
| `quote`, `contextBefore`, `contextAfter` | The passage as it was when the range was last set and `AnnotationService.CONTEXT_LENGTH` (60) characters around it: what finds the passage again when the offsets mean nothing. Kept up to date by every move of the range. |
| `type`, `label` | A free word, and who exactly (the extension, the agent, the model). |
| `sendToPrompt` | Open annotations with this flag go into the master template as `annotations`, see [Generation pipeline](generation-pipeline.md#4-prepare_content---preparecontentstep). |
| `notLocated` | Made from a quote that was not found: a note about the whole part. |

**The text carries no marker.** A marker in the stored text would leak into prompts, summaries, exports, search and extensions,
so the ranges are kept apart and **moved through every change of the text**. The pieces:

- `utils.TextAlignment` aligns an old and a new text token by token (`TextTokens`: white space, words, single characters; longest
  common subsequence after the common start and end are cut off, 4 million cells at most, an insertion or deletion block is slid to
  the latest place it can sit, so "hours. Then" to "hours. Very much. Then" keeps the full stop with the old sentence) and refines the
  gaps by letters (a typo in a word is the same word). `mapStart` / `mapEnd` move a range like the markers of a word processor: an
  edit before moves it, inside grows or shrinks it, text typed exactly at the start or the end is outside; `isPartlyRetained` is false
  when no letter of the range survived (it is gone), `isApproximate` when the texts were too different to align (then a range that is
  not inside a retained stretch is handled by the quote).
- `utils.QuoteFinder` finds a quote in a text: letter for letter (several places: the context around it and the hint decide), then
  ignoring case and white space, then the passage with the most words of the quote in order (70 %). The same finder serves the AI
  annotate, the commands and the selection of the browser.
- `AnnotationService.shift(book, part, oldText, newText)` is called after **every edit of the text by the author**:
  `ChatMessageServiceImpl.storeResponse` (so `updateResponse`, the redraft, the part edit commands, the agent merge of a text), the
  search and replace (`ManuscriptReplaceServiceImpl.apply`) and the agent merge that keeps the counts (`AgentMergeServiceImpl.storeResponse`).
  A text written another way needs its own call. `mergeIntoPrevious` calls `moveToPrevious` with the offset of the later text in the
  joined one, `branch` calls `copyForBranch` (a swipe is a new text and gets none), a generation of the same part (`REGENERATE`) calls
  `relocate` in `CleanupStep` (quote search only, the text is not an edit of the old one). An orphaned annotation whose quote is back
  (an undo) is found again by `shift`.
- `ChatMessageService.delete` soft deletes the annotations of the part (and of the parts below it), a hard delete removes them first
  (`hardDeleteForParts`: the foreign key), the delete of a book soft deletes them in bulk; the cleanup knows `Annotation` as owned by a
  part (`OWNED_ON_DELETE`).

**Backups.** A message of the backup JSON has `annotations`: an array of `{uuid, status, source, start, end, extendedContent}`
(`AnnotationService.marshalForManuscript` makes them for the whole book with one query, `restoreForPart` makes them again, with new
uuids; the overload with a `Collection<UuidPair>` also reports `ANNOTATION` pairs, the uuid in the backup and the new one, for the working copy of an agent). Everything that copies a book through the backup form (the clone, the restore, the working copy of an agent) copies them.

## Lorebooks

### `Lorebook`

| Field | |
|---|---|
| `name`, `enabled` | Columns. A disabled lorebook contributes nothing. |
| `agentic` | Column. The working copy of an agent; the lists of the UI use `LorebookService.findAllRegularForUser`, `findAllAgenticForUser` returns only these books, `findAllForUser` both kinds. |
| `subbooks` | Other lorebooks included in this one (join table `lorebooks_lorebooks`). A lorebook can be a sub-lorebook of several lorebooks. |
| `shared` | Column (`V25`, default `false`). Other users see the lorebook (with its sub lorebooks) in *Import from other user*: `LorebookService.findAllShared` (not the user's own, not deleted, not `agentic`, owner not deleted; `LorebookRepository.findAllShared` / `findShared`) and import a copy with `importShared`, which re-reads the lorebook by uuid and checks the flag (the object the caller passes is only an id), marshals the tree **without the sub lorebooks that are not shared** (and what is below them), gives every lorebook of it a new uuid and imports it with the decision `CREATE` for all. `findUnsharedSubbooks` lists the sub lorebooks (however deep) that are not shared, `share(lorebook, withSubbooks)` shares the lorebook and optionally them; the *Share* check box of `LorebookView` asks first when there are some. `LorebookPreview.setSubbookFilter` keeps the preview in *Import from other user* to the shared ones. The lorebook itself is never reachable for another user by `findForUser`; the copy is not shared. Not copied by clone, export, import or backups. |
| `description` | JSON (`@ExtendedAttribute`). One line shown under the header of the editor (`LorebookView`), the text next to the name in *Import from other user*. Copied by clone, export (`marshalLorebooks`, only when not blank), import and `importShared`. |
| `scanDepth` | JSON (`@ExtendedAttribute`). How many passes search the content of the entries that were used for the filters of the others, `0` = never (the default). The lorebook a book uses decides it for its entries and its sub lorebooks, unless a sub lorebook has `ownScanDepth`; `LorebookActivationService.scanDepth` clamps it to `MAX_SCAN_DEPTH`. Copied by clone, export and import. |
| `ownScanDepth` | JSON (`@ExtendedAttribute`). `Integer`, null = the scan depth of the lorebook the book uses (a negative value is stored as null): the depth for the entries of this lorebook while it is a sub lorebook, `0` = they are never found by the content of others. Copied by clone; exported (`ownScanDepth`, only when set) and imported. |
| `rating` | JSON (`@ExtendedAttribute`). `ContentRating`, null = general (`setRating(GENERAL)` stores null): how explicit the lorebook is; a model whose limit is lower is never sent it nor anything under it (`ContentGate`). Copied by clone and `/copy-lorebook`; exported (`rating`, only when set), imported and merged from an agent's copy. |
| `cachedEntries` | Transient; filled by `LorebookService.fillEntries` for generation and the editor. |

### `LorebookEntry`

| Field | Stored | |
|---|---|---|
| `lorebook` | FK column | |
| `name`, `enabled`, `ordinal` | columns | `ordinal` orders the entries in the prompt. |
| `sections` | JSON | The content: a `LoreSections` (a list of `LoreSection`: `name`, `rating`, `content`, a template), stored under the `sections` keys of `extendedContent`. An entry without sections has none; `setPayload(text)` makes the content one section `Unnamed` (`LoreSection.UNNAMED`). `getText(limit)` is the content a model with the limit gets (the visible sections joined by an empty line; `null`: all of them), `visibleAt(limit)` whether it gets the entry at all (its rating allowed and a visible section, or no sections), `ratingOf(section)` the higher of the section's rating and the entry's. `limitTo(limit)` drops the sections above the limit and marks the entry a limited view (`isLimitedView`), which `LorebookEntryService.save` refuses. |
| `payload` | JSON | The content of an entry from before sections; `getSections()` turns it into the section `Unnamed` and clears it. There is no getter: read the content with `getText`. |
| `rating` | JSON | `ContentRating` of the entry, null is general. |
| `comment` | JSON | Note for the author, never sent. |
| `filtering`, `filteringMode` | JSON | Activation filter: keywords separated by commas, a text to find, or a regular expression (`FilteringMode.KEYWORDS_OR` / `KEYWORDS_AND` / `TEXT` / `REGEX`). |
| `insertionMode` | JSON | `IN_LORE_BLOCK` or `BEFORE_USER_PROMPT`. |
| `activationContext`, `activationParts` | JSON | What the filter is looked for in: `ActivationContext.INSTRUCTIONS` (default, the rendered user prompt) or `INCLUDE_PARTS` (the user prompt and the newest `activationParts` parts of the story, at least 1; `partsInContext()` is 0 for `INSTRUCTIONS`). Copied by clone, export (`activationContext`, `activationParts`) and import; the Lorebook VCS plugin keeps both in its revisions. |
| `fromMessage`, `toMessage` | JSON | `Integer`, null = no limit (a value below 1 is stored as null): the entry is used only for the turns that create a part with a number in the range, both included, numbered like the outline (the first part of the branch is 1). `hasMessageRange()`, `inMessageRange(position)`. The check comes before tags and filter and gives `Reason.OUT_OF_RANGE`. Copied by clone, export (`fromMessage`, `toMessage`) and import; the Lorebook VCS plugin keeps both in its revisions (older ones have none). |
| `activationCondition` | JSON | `String`, null = no condition (blank is stored as null): a template rendered for the turn, the entry is used only when the result is true. Checked after the tags and before the filter, `Reason.CONDITION_FALSE` / `CONDITION_ERROR`; see [Generation pipeline](generation-pipeline.md). `hasActivationCondition()`. Copied by clone, export (`activationCondition`) and import; the Lorebook VCS plugin keeps it in its revisions (older ones have none). |
| `preventRecursion` | JSON | The content of the entry is not searched for the filters of other entries (see `Lorebook.scanDepth`); it can still be used itself. Copied by clone, export and import. |
| `recursionOnly` | JSON | The entry is never used because of the turn itself (`Reason.RECURSION_ONLY`), only when its filter is found in the content of an entry that was used. Copied by clone, export and import; the Lorebook VCS plugin keeps it in its revisions. |
| `activationSummaries` | JSON | The filter is also looked for in the summaries of the story so far (`StoryText.summaries`). Copied by clone, export and import; the Lorebook VCS plugin keeps it in its revisions. |
| `shortVersionEnabled`, `shortVersion`, `shortVersionOnMatch`, `shortVersionBasis` | JSON | The short version of the content: the switch, the text (`@Fulltextable`, blank is stored as null), whether it is sent also when the filter matches, and the fingerprint of the content it was written for. `writeShortVersion(text)` sets text and fingerprint, `confirmShortVersion()` only the fingerprint, `isShortVersionOutdated()` compares it with the content; `hasShortVersion()` (on and not blank), `isShortWhenUsed()` (and no filter, or `shortVersionOnMatch`). `copyShortVersionFrom(entry)` for whoever copies entries. Copied by clone, export (only with a text) and import, merged by the agents' merge; the Lorebook VCS plugin keeps it in its revisions. See [Generation pipeline](generation-pipeline.md). |
| `cachedTags`, `cachedNegativeTags` | transient | Filled by `fillEntries`: the entry's tags plus the tags of its lorebook, and the entry's negative tags. |

How entries are activated is described in [Lorebooks](../user/lorebooks/entries.md) and
[Generation pipeline](generation-pipeline.md).

## Tags

`Tag` is a value (`value`) owned by a user. `TagRelation` (table `t2e`) attaches a tag to any entity:

| Field | |
|---|---|
| `tag` | The tag. |
| `objectId`, `clazz` | The tagged entity: its id and its fully qualified class name. |
| `negative` | A negative tag (lorebook entries: the entry is *not* activated when the book has this tag). |

Books, lorebooks and lorebook entries are tagged. `TagRelationService` creates and removes relations and finds the
tags of an object (`getTagsForObject(entity)`, `getTagsForObject(entity, true)` for negative ones). Because the
relation is polymorphic, there is no foreign key from `t2e` to the tagged table; cleanup follows `objectId` / `clazz`
through `@CleanupReference(targetClassField = "clazz")`.

## Inference providers and protocols

Both use joined inheritance: a base table with the common fields and one table per type. `Protocol` has one type; `AI` has two, `OpenAICompatible` and `ExtensionAI`.

### `AI` / `OpenAICompatible` / `ExtensionAI` (inference provider)

| Field | Stored | |
|---|---|---|
| `aiType` | column (ordinal) | `AIType.OPEN_AI_COMPATIBLE` or `AIType.EXTENSION`. `InferenceServices` picks the implementation by this type. |
| `name` | column | |
| `maxContext`, `maxCompletionTokens` | columns | Context size and maximum response tokens of the model. A protocol can lower them, never raise them (`TokenLimits`). |
| `shared` | column (indexed with `deleted`) | An AI of an administrator that every user can use: `AIRepository`'s `findAll(user)`, `findAllIds(user)` and `findByUuid` return the user's own AIs and the shared ones, so `findAllForUser()` / `findForUser(uuid)` see them, as do backup restore and the model combos. Only the owner changes or deletes it and only an administrator sets the flag (`AIServiceImpl`, server side; the UI hides edit, delete and the API key from others). Real column because the lookups filter on it. |
| `enabledReasoning`, `reasoningEffort` | columns | Reasoning settings. |
| `needsJailbreak`, `jailbreak` | columns | Text put before the system prompt. |
| `uri`, `model`, `modelName`, `apiKey` | columns (`ais_openaicompat`) | Base URL, the model id sent to the API, its label in the model list, the API key (encrypted, see [Encrypted columns](database.md#encrypted-columns)). |
| `extensionId` | column (`ais_extension`, `ExtensionAI` only) | The extension that provides the AI, the id of its `ExtensionAIFactory`. The settings of the provider are in `getSettings()`, the object under that id in the dynamic attributes (`attributes_<id>`); secrets in it are encrypted with `InferenceServices.protectSecret`. See [Inference providers from a plugin](plugins/ai-providers.md). |
| `additionalParameters` | JSON (`additionalParameters_*`) | Extra fields added to every request; they win over the protocol's settings. |
| `maxConcurrentRequests` | JSON | The connections of the AI (the field *Connections*): how many requests of any kind and user may be on the way to it at once, the rest waits in order (`AIGate`, see [Services](services.md)). `getConnections()` is what applies: one when it is not set. |
| `reasoningBudgetEnabled`, `reasoningTokenBudget` | JSON | Whether the thinking of the model is limited, and to how many tokens (lower than `maxCompletionTokens`, checked by `AIDialog`). A request takes `TokenLimits.reasoningTokens(ai, protocol)`: 0 while reasoning or the limit is off, else the budget, lowered below a shorter reply of the protocol. |
| `gpuLock` | JSON | The uuid of the `GpuLock` every request to this AI takes (`GatedInferenceService`, after the connection of `AIGate`): the model runs on a GPU it shares with other AIs or servers. `null` (blank is stored as `null`) or a uuid that names no lock any more: no lock. See [GPU locks](plugins/gpu-locks.md). |
| `sendLoreImages`, `imagePlacement` (`loreImagesInSystem`) | JSON | *Multimodal (accepts images)*: whether the model takes images, so the application sends it the images of a request; in Marginalia the images in the content of the activated lorebook entries (`![caption](resource:<uuid>)`, see `LoreImages`) go with the lore. `sendLoreImages` keeps its old name, the key of the stored JSON; `isMultimodal()` reads it. *Image placement* (`PromptPlacement`, used only with the first): `SYSTEM` puts the images of the system prompt into the system message itself (OpenAI-compatible only, `PreparePayloadStep`), `BEFORE` puts the images of every message before its text (`PromptPlacements.forRequest` marks the copy that is sent, `LLMChatMessage.imagesFirst`), `AFTER` (stored as nothing) after it. `getImagePlacement()` reads the old checkbox `loreImagesInSystem` (`true` is `SYSTEM`) when the new field was never set; the setter clears it. `AIServiceImpl` copies them with the AI. See [Generation pipeline](generation-pipeline.md). |
| `functionsPlacement`, `functionRule`, `functionRulePlacement` | JSON | Where the function definitions and a rule about calls go in a request that offers functions (`PromptPlacement`; `SYSTEM` and `AFTER` when never set): `PromptPlacements.forRequest`, applied by `PlacedInferenceService` (see [Services](services.md#models)). The definitions in `SYSTEM` are only the `tools` of the request; `BEFORE` / `AFTER` also write them as JSON text into the latest user message. A blank rule is null. |
| `mergeConsecutiveRoles` | JSON | *Merge subsequent roles*: consecutive messages of one role are sent as one (`PromptPlacements.mergeConsecutive`, applied by `PlacedInferenceService` before the other placements); `isMergeConsecutiveRoles()`, stored only when on. `AIServiceImpl` copies it with the AI. |
| `requestTimeoutSeconds`, `maxRetries` | JSON | Wait for the API (read timeout) and retries of a request; `null` = the defaults of `OpenAICompatibleInferenceService` (300 s, 2 retries). |
| `reasoningPassthrough` | JSON (`OpenAICompatible` only) | `ReasoningPassthrough` (`domain.collections`): `NONE` (the default, stored as nothing), `TOOL_CALLS` or `ALWAYS`. Whether the thinking of an answer goes back to the model as `reasoning_content` of its message: with `TOOL_CALLS` only while the tool calls of one answer go on, with `ALWAYS` also with earlier answers that have it. Read by `OpenAICompatibleInferenceService.toAssistantMessage`; cloned with the AI; the AI dialog shows it in the per type tab. |

### `Usage` (tokens used with an AI)

One row per AI and user (`owner`), unique on `(ai_id, userId)`: a personal AI has one, a shared AI one for everybody who
uses it. Counts what the user used, and since the last reset for the user's limit on the AI (below).

| Field | Stored | |
|---|---|---|
| `ai` | column `ai_id` | `@ManyToOne`, `OWNED_BY` the AI for cleanup. Nullable (migration V13): the cleanup nulls the reference before it purges the AI. |
| `prefillTokens` | column | Tokens sent to the model (the prompt). |
| `generatedTokens` | column | Tokens the model generated, reasoning included. |
| `requests`, `lastUsed` | columns | Number of requests added up, time of the last one. |
| `periodPrefillTokens`, `periodGeneratedTokens` | columns | Tokens sent / generated since the last reset of the user's token limit. Counted only while the user has a `TOKEN_LIMIT` (otherwise set to 0); stale when `lastUsed` is before the start of the current period. |

All are real columns: they are added up in SQL (`UsageRepository.add`, `UPDATE ... SET x = x + :n`), not read and saved, so parallel
requests don't lose counts. `UsageService.record(ai, prefill, generated)` is the way to count: it adds to the row of the
current user, creating it on first use (under a lock held until the commit, so two first uses can't both insert), and
never throws. `findAllForAI(ai)` lists every user's usage for the owner of the AI or an administrator; `findAllUsages()` lists all of them, administrators only (the
**Usage per user** dialog of the Models tab). See
[Inference](generation-pipeline.md#usage-counting).

#### Limits of the users of a shared AI

`AI.limits` is an `@ExtendedAttribute` string holding a JSON object: the `AILimit` of each user under the user's uuid
(`strategy` `LimitStrategy` UNLIMITED / TOKEN_LIMIT / NOT_AVAILABLE, `resetStrategy` `ResetStrategy` DAILY / WEEKLY / MONTHLY,
and `prefillTokens`, `generatedTokens`, `totalTokens`, each null for unlimited). `AILimits` reads and writes it; a user
without an entry is not limited. These are only the *settings* and they are set by the owner (an administrator). What a user
*used* is not in this JSON on purpose: it changes with every request, from the thread of any user, and `AIService.save` is
for the owner and would lose parallel updates, so it is in the two `period*` columns of the user's `Usage`, added up in SQL
like the other counters.

The reset is lazy. `ResetStrategy.periodStart(now)` is the start of the calendar day / week (from Monday) / month in the
server's time zone. `UsageService.add` (under `record`) of a user with a `TOKEN_LIMIT` first runs
`UsageRepository.resetPeriod` (zeroes the period counters when `lastUsed` is before the period start) and then adds; for a
user without one it zeroes them. `AILimitService.getStatus` does not write: it reports 0 used when `lastUsed` is before the
period start. `LimitStatus.block(promptTokens)` is the first reached of the sent, generated and total limits, or NOT_AVAILABLE. The
prompt is known before the request, so a request is refused when the sent (or total) counter is at its limit or the
estimated prompt (`approximatePromptTokens`, our count) would take it over; the generated counter is only compared with its
limit, so the last response can go over - unless `AILimit.hardGeneratedLimit` is set: then the generated counter plus the
response the request reserves (`TokenLimits.responseTokens(ai, protocol)`, the `max_completion_tokens` it sends; 0 when
there is none) has to fit into the generated limit. The hard flag does not apply to the total limit. `AILimit.validate()` rejects negative numbers and, when all three are
set, sent plus generated below the total (the total could never be reached).

### Writing statistics (`ManuscriptStatistic`, `ActivityInterval`, `ManuscriptSize`)

What happened to a book, day by day (design and plan: `TODO.USAGE.MD`; not to be confused with `Usage`, which counts what a *user*
used of an *AI* and knows no book). Three `OwnedEntity`s of the owner of the book. **The book is a plain `bookUuid` column, not a
reference**, and none of them has a `@CleanupReference` to it: the trash and the purge of the book leave the rows, the user clears
them (`ManuscriptStatisticService.clearBook` / `clearAll`, a hard delete of all three tables; see **Privacy** below for the switches and the retention). So `bookName` and `folderPath` are
copied into every row, to show a book that is gone. The `day` is a `LocalDate` stored as ISO text (`LocalDateConverter`), the day
of the server's time zone (`ManuscriptStatisticService.today()`; a test sets the clock of `ManuscriptStatisticServiceImpl`).

| Entity | One row is | Notes |
|---|---|---|
| `ManuscriptStatistic` | a book, a day and a side (`agent` false: the author with the models they asked, true: the agents), unique on `(bookUuid, day, is_agent)` | The nine counters (`StatisticCounts`: tokens sent / generated, requests, words written / generated / removed, parts created / deleted, edits) are real columns added up in SQL (`ManuscriptStatisticRepository.add`, `x = x + :n`, like `Usage`). `reconstructed` marks a day rebuilt from the history, `lastChange` the last count. |
| `ActivityInterval` | a stretch of time of a `kind` (`ActivityKind`: `OPEN`, `EDIT`, `GENERATE`, `RUN`) in a book, inside one day | The time is recorded as it happened, per book, and combined only when shown (a union), so the length is `endTime - startTime` and `endTime` is moved forward while the stretch is open (`ActivityIntervalService.start` / `extend`). The kinds overlap and are never added to each other. |
| `ManuscriptSize` | a book and a day: the size at the end of the day | `bookWords` / `bookTokens` of the whole book, `branchWords` / `branchTokens` of the current branch (`leafUuid` is the leaf it was measured on), `baseline` (only says how big the book was when tracking began). A day without a change has no row: the size of that day is the latest earlier row (`ManuscriptSizeService.sizeAt`, `sizeBefore`). Tokens are never recounted. |

`ManuscriptStatisticService.count(book, [agent,] StatisticCounts)` is the way to count: it resolves the owner from the book (no
session needed, it runs on worker threads), reads the folder path from the folder chain (`FolderService.findChain`), updates the
row of the day and makes it on the first count; it never throws, a failure to count is logged and must not fail the work. The
writers go one at a time (a read-write transaction takes the SQLite write lock when it begins, see `ReadWriteRoutingDataSource`),
so nobody inserts the row between the update and the insert. The reads take a `StatisticFilter` (days, `StatisticSide`
`ALL` / `AUTHOR` / `AGENTS`, optionally a book) and only see the rows of the current user: `total`, `sumByDay`, `sumByBook`
(with the `BookStatistic.BookState` of every book: `PRESENT`, `TRASHED` for a book in the trash, `PURGED` for one that is gone) and
`sumByFolder`.

**Name and path.** The rows hold a copy of the name and the folder path of the book (`bookName`, `folderPath`) of the time they were written, and they are kept equal in all the rows of a book of all three tables. `ManuscriptStatisticService.refreshBook(book)` does it for a book (every `ManuscriptServiceImpl.save` of an existing book), `refreshBooks(books, folder)` for books that were moved into a folder (`moveToFolder` is a bulk update), and `refreshFolders()` for every book of the user that is not in the trash, after a folder was renamed, moved or deleted (its content moves up) or an Organise move: it reads the names and folders of the books and folders straight from the database (`findPlacements`), so it sees what a bulk update did. The updates are guarded to write only the rows that differ. A book in the trash, and what `deleteWithContent` of a folder takes with it, keeps its last name and path; deleting a book changes nothing. `noteBook(book, path)` is the safety net, called by the writers of the rows (`count`, `ActivityIntervalService.start`, `ManuscriptSizeService.set`): when the name or path differs from what the last writer told and from the stored book, the rows are corrected. Clones (duplicate, branch into a new book, `cloneFromBackup`), the imports, `restoreBackup` and the agent's working copy book nothing (their versions are `DUPLICATE` or flagged uncounted), and a backup carries no statistics.

**Size.** `ManuscriptSizeService.touch(book)` only notes that the book may have changed; one worker thread measures it 2 s after the last touch (so a burst of edits, the end of a generation or an import is one measurement; `touchNow` when a window is closed). It loads the book by id, skips an agent's hidden working copy and a book in the trash, adds up what the parts have saved (`getTotalWordCount`, `getTotalTokenCount`, `getActiveBranchSizes`: no tokenizer is called, so changing the model changes no stored number) and sets the row of today (nothing is written when nothing differs). The first row of a book that was made under tracking (`touch(book, true)`) is a normal row, so the growth from nothing is the first day's; any other book without a row gets a `baseline` row, which stays baseline for the rest of its day. `growth(book, from, to)` is the size at the end of the range minus the size before it (the latest earlier row, or 0 for a book born in the range, or the baseline row the book was first seen with); a day without a row carries the size before it, and a shrinking book has negative growth. The touches are in the choke points: `ChatMessageServiceImpl.save` / `delete`, `ManuscriptServiceImpl.save` (the active leaf moves with it), `cloneFromBackup`, `restoreBackup`, `MessageRevisionServiceImpl.append`, the restore and the permanent delete of the trash, and the open and close of a book window.

**Time.** The stretches are written only by the `ActivityTracker` (see [Services](services.md)): the registrations of a key (kind, book, side)
open together are one row, and the owner of a row is the owner of the book, read from it, never the current user. A row is cut at midnight of the server's zone
(two rows that meet at 00:00:00.000). Every time that is shown goes through `TimeUnion`: the stretches sorted by start, swept, the overlapping and touching
ones merged, so five agents running for 24 hours on five books are 24 hours in total and 24 hours each, and the four kinds are four numbers that are never
added (`ActivityTimes`: editing happens while the book is open). `ActivityIntervalService.times(filter)` is the union over the filter (the side `ALL` puts
the author's and the agents' stretches together before the union), `timesByDay` the union per day, `timesByBook` the own time of each book (they overlap, so they are not parts of the total).

**Showing it.** `StatisticReportService.report(filter)` reads the three tables for a filter and returns one `StatisticReport`: the counts and the time of the range, the days that have anything (`DayLine`), the size on every day (`SizeSeries.build`: a day without a row has the size of the last row before it, the growth of a day is the sum of the books' changes, a book first seen as a `baseline` has no growth that day, a book born in the range grows from nothing, a day with another active leaf is marked), the growth of the range (`SizeSeries.perBook`, the same rules as `ManuscriptSizeService.growth`) and, for all the books, a line per book (`BookLine`: the counts of `sumByBook`, the book's own time of `timesByBook`, its growth; a book that only has time or a size row is named from its size rows or the book). The windows (`StatisticsView`, see [User interface](ui.md)) and the commands only format it. `StatisticRange` (`TODAY`, `YESTERDAY`, `LAST_7_DAYS`, `LAST_30_DAYS`, `THIS_MONTH`, `ALL_TIME`, `CUSTOM`) resolves the presets to two days against the date of the server.

**Privacy.** The rows say when someone worked and keep the names of deleted books, so there are three controls, all in `StatisticsPolicyService` (see [Services](services.md)): the switch `statisticsRecording` and the retention `statisticsKeepMonths` of the installation (`AppSettings`, set by an administrator on the *Statistics* tab of the Admin page, `StatisticsPanel`) and the same two of the user (`UserSetting`, *Settings* → *General Settings*, `UserPart`). Both are `@ExtendedAttribute`s (no migration, `null` is on and keeps everything); recording is on only when both switches are, the shorter retention wins, and a user can never keep more than the administrator allows. The gate is checked by every writer (`ManuscriptStatisticService.count`, the size measuring and `ActivityTracker`); what was recorded stays until it is cleared or older than the retention. `prune` / `pruneAll` delete the days before the cutoff from the three tables (the last size row before the cutoff stays so the growth of the first kept day can be worked out), `StatisticsView` has *Clear the statistics of this book* / *Clear all statistics* and *Forget* for a deleted book (`clearBook` / `clearAll`), and the administrator can clear one user or everybody (`clearUser` / `clearEveryone`).

**Rebuilt history.** `StatisticsBackfillMigration` (app 8 → 9, see [Database & migrations](database.md)) writes the rows of the books that existed before the statistics, for the days before the day of the upgrade, with `reconstructed` true; the live counting is the only writer from that day on, and a book that has rows is not touched. `StatisticsReconstruction` holds the rules (the live ones, `StatisticCounts.ofVersion`): the first version of a part is a part created and its words written or generated, a later one is an edit whose change of the word count is written / generated or removed; a copy, a saved version, an import and a repair count nothing; a version of an agent, and the merge of its work, go to the agents' side; a part that was deleted is a delete with its words removed on the day of its last change (not for the parts of a book in the trash); a part without versions is rebuilt from the part itself. The tokens are an estimate: the tokens of the model's versions and the prompt tokens the part saved, on the day of its last generation. The size of the book at the end of each day on which a part changed (a row only when it differs from the day before) is the sum of the newest versions of the parts that existed and were not deleted, whole and along the branch of today's active leaf. The time is not rebuilt: `UserSetting.statisticsSince` (an extended attribute, an ISO date) is the day it is recorded from, `StatisticReport.timeSince` carries it and the windows show a dash for the days before it and leave them out of the chart; a rebuilt day is marked `~` and the notes under the totals say how many there are (`DayLine.reconstructed`). A size row measured live after a rebuilt one is not a baseline: its growth is against the rebuilt size.

**Days worked on, streaks and the goal.** Nothing of it is stored. `StatisticReportService.activity(bookUuid)` reads the author's side (counts per day, the `EDIT` stretches as a union per day, the last change of a count row or the end of the last stretch as the last activity) and returns a `WritingActivity`: the days that were *worked on*, which is `WritingActivity.worked` (words written, an edit, a part created or editing time; the agents' side, generated words alone and opening a book are not a day), the current and longest streak (today not yet worked on does not break the current one) and the shade of a day (`level`: by the goal when there is one, else by the busiest day shown; a day whose time was not recorded is only marked). The daily goal is `UserSetting.dailyGoalWords` / `dailyGoalMinutes` (extended attributes, no migration; the words the author wrote themselves and the minutes of editing, over all the books), read as a `WritingGoal` only for the request of all the books; a day reaches it when every goal that is set is reached, and `currentGoalStreak` / `longestGoalStreak` count those days.

### `Protocol` / `ChatCompletionProtocol`

| Field | Stored | |
|---|---|---|
| `name`, `protocolType` | columns | `ProtocolType.CHAT_COMPLETION`. |
| `maxTokens`, `replyTokens` | columns | Optional limits lower than the provider's context and response limits; `null` = use the provider's, a larger value is capped to the provider's (`TokenLimits`). |
| `temperature`, `topP`, `frequencyPenalty`, `presencePenalty` and their `...Enabled` flags | JSON | Sampling settings; a disabled setting is not sent. |
| `shared` | column (`V25`, default `false`) | Other users see the protocol in *Import from other user* (`ProtocolService.findAllShared`, `ProtocolRepository.findAllShared` / `findShared`: not the user's own, not deleted, owner not deleted) and import a copy with `importShared` (checks the flag on the stored protocol, like `cloneProtocol` copies the settings; the copy is private). Not copied by `cloneProtocol`. |

!!!warning Enum columns
`AI.aiType` and `Protocol.protocolType` are stored as **ordinals**: add new values only at the end of `AIType` and
`ProtocolType`, never reorder them. All other enums (`AI.reasoningEffort` as a column, `FilteringMode`,
`InsertionMode` and `BackupStrategy` in the JSON) are stored by **name**: renaming a value breaks existing data.
!!!

## Settings

`Setting` is one table (`settings`) for all settings classes, with the class name in `DTYPE` and in `key`. Almost all
values are extended attributes.

| Class | Owner | Contains |
|---|---|---|
| `AppSettings` | none (one per installation) | Data versions (`dbVersion`, `appVersion`), the database backup schedule (`backupScheduleEnabled`, `backupSchedule`, `backupKeep`, `lastScheduledBackup`, `backupScheduleChanged`), the writing statistics (`statisticsRecording`, `statisticsKeepMonths`, the instance side of the privacy controls, see [Writing statistics](#writing-statistics-manuscriptstatistic-activityinterval-manuscriptsize); extended attributes), the help assistant (`helpAiUuid`, `helpAdminData` (may it read the data of the Admin page for an administrator), and the prompts `helpPromptAdmin` / `helpPromptUser`, null = the default; the uuid, not the id; written only by `HelpAssistantService.saveSettings`). The switches `userAisAllowed` and `helpEnabled` and the settings `helpApplyLimits` and `helpInteractions` are replaced by the permissions `CREATE_AI` and `HELPER` with the attributes `helperApplyLimits` and `helperInteractions` (V15 / app version 5); the fields stay, deprecated, only for `PermissionsMigration`. |
| `UserSetting` | each user | Default model and protocol (ids, `@CleanupReference(WEAK)`), default prompts (`masterTemplate`, `defaultPov`, `defaultTense`, `defaultStyle`, `defaultUserPrompt`, `defaultSummaryPrompt`, `defaultMetaSummaryPrompt`, `defaultRedraftSystemPrompt`, `defaultRedraftPrompt`, `defaultRedraftShorter`, `defaultRedraftLonger`, `defaultAnnotateSystemPrompt`, `defaultAnnotatePrompt`, `defaultAnnotateInstructions`, `defaultImpersonatePrompt`), default book backup strategy, how many parts the story and the viewer load at a time (`storyPartsLimit`, empty loads all), the code of the language of the UI (`language`, see [Localization](architecture.md#localization)), the code of the language of the built-in prompts (`promptLanguage`, null is English, see [Templating](templating.md#the-built-in-prompts-and-their-languages)), where the user left the workspace (`workspaceState`, a JSON object written by the workspace autosave, see [User interface](ui.md#remembering-where-the-user-was)), the favorite books (`favoriteBooks`, uuids), the default arrangement of the story tabs (`defaultStoryLayout`), the user's phrase watch list (`watchedPhrases`) and the annotation templates its entries name (`annotationTemplates`, `List<AnnotationTemplate>`: `uuid`, `name`, `text` with `{{match}}` / `{{phrase}}`, `type`, `sendToPrompt`), whether the help assistant may look at the books (`helpAssistantBooks`, false by default) and the user's side of the statistics privacy controls (`statisticsRecording`, `statisticsKeepMonths`, extended attributes), and how many minutes a paused run waits before it goes on (`pauseMinutes`, extended attribute; null is `DEFAULT_PAUSE_MINUTES`, 15, zero waits until Resume; `pauseTimeout()` gives the `Duration`). |

The settings the platform reads (`defaultModel`, `defaultProtocol`, `themeMode`, `language`, `promptLanguage`,
`workspaceState`, `keyBindings`) are declared in `BaseUserSetting`, a `@MappedSuperclass` between `Setting` and
`UserSetting`; the rest of `UserSetting` is Marginalia's. All are extended attributes in the same row, so a field can move
between the two without a migration. Platform code (`LanguageSelector`, `ThemeSwitch`, `KeyBindings`, the API) calls
`SettingService.getUserSetting()`, which returns the class set as `userSettingClass` of the `SettingServiceImpl` bean.
`SettingService.getOrCreate(UserSetting.class)` returns the current user's settings, creating them on first use;
`getOrCreateApp(AppSettings.class)` the installation's. A function that only reads uses `findOrBlank(cls, user)` instead (a missing setting is a blank one that is not stored, so a read-only transaction does not write: creating the row there fails with `SQLITE_BUSY` when another connection wrote in between; `find` returns `null`). Extensions keep their settings in the `attributes` of
`UserSetting` (Reviewer and Side Query profiles do).

The prompt used for a book is resolved in four levels: the book's value (`Manuscript.template`...), else the nearest
[folder](folders.md#resolving-a-setting) above it that sets one, else the user's default (`UserSetting.masterTemplate`...), else
the built-in default (`Defaults`).

## Users

`User` extends `BaseEntity` directly - it has no owner and no extended attributes.

| Field | |
|---|---|
| `login` | Unique login name. |
| `fullName` | Display name. |
| `passwordHash` | Password hash (`UserServiceImpl`). |
| `savedLogins` | The *Save login* tokens as text, one `identifier;hashedSecret;created;lastAccess` entry per login, separated by `\|` (`PersistedLoginInfo`, read and written by `UserServiceImpl`). |
| `isAdmin` | Administrator. |
| `failedLogins`, `lockedUntil` | Login back-off: consecutive failed logins and the time (epoch milliseconds, `0` = not locked) until which the account refuses logins. Real columns (V7), reset by a successful login, a password change or clear and the administrator's unlock. A separate, in-memory limit per client address is kept by `UserServiceImpl`, not on the entity. |

The current user of a session is the session-scoped `user` bean (see [Architecture](architecture.md#spring-wiring)),
which holds a copy of the logged-in user's id, login and name - load the entity through `UserService` when you need
more.

### `ApiKey` (a key of the HTTP API)

`ApiKey` (`domain.security.model`; table `api_keys`, V31) extends `ExtendableEntity`: a bearer key of the [HTTP API](api.md), owned by the
user it acts as (`OwnedEntity.owner`, purged with them). A revoked key is deleted (soft).

| Field | |
|---|---|
| `name` | What the user called it. |
| `keyPrefix` | The public start of the key it is looked up by (unique). |
| `secretHash` | SHA-256 of the secret: the key itself is shown once and never stored. |
| `scopes` | Extended attribute: the `ApiScope`s (`domain.security.model`) by name, separated by commas (`getScopes()` / `setScopes(...)` normalize them). |
| `expires` | Extended attribute: when the key stops working, null for never. |
| `lastUsed` | Extended attribute: when it was last used, written at most once a minute. |

### `Permission` (what a user was allowed)

`Permission` (`domain.security.model`, with `PermissionType` in `domain.security.permissions`; table `permissions`, V15) extends `ExtendableEntity`. There is at most one live row per
holder and `PermissionType`; a user without one does not have the permission.

| Field | |
|---|---|
| `permissionType` | `PermissionType`, stored by name (`@Enumerated(STRING)`): `HELPER` (use the help assistant), `CREATE_AI` (create their own AIs), `AGENTS` (create and run agents), `NOTIFICATIONS` (messages of the server to the user's webhook), `VERSION_HISTORY` (the versions kept per part), `API` (keys of the [HTTP API](api.md)). Never rename a constant. |
| `permissionHolder` | Column `holder_id`, the `User` who has (or has not) the permission. `@CleanupReference(OWNED_BY)`: purged with the user; nullable because the cleanup nulls the reference before it purges the user. |
| `granted` | Whether it is given; `false` keeps the row as an explicit refusal. |
| `helperApplyLimits`, `helperInteractions` | Extended attributes of the type `HELPER` (booleans, off by default): do the limits of the user apply to their questions to the help assistant, may the assistant move through the interface for them (they were application settings before). Edited in `PermissionsDialog`. |
| `agentsMaxConcurrentRuns`, `agentsRunTokenBudget`, `agentsMaxAgents` | Extended attributes of the type `AGENTS`: how many runs of the user can work at once (1 when not set), the most tokens one run can spend (none or 0 is no limit) and how many agents the user can have, clones included (5 when not set). Read by `AgentService.getGrant`; `AgentsPermissionComponent` edits them in the permissions dialog. |
| `notificationsAllowLocal` | Extended attribute of the type `NOTIFICATIONS` (boolean, off by default): the messages may go to the machine of the server and to private networks. Counts only while `granted` (`AgentWebhookService.mayUseLocalAddresses`); `NotificationsPermissionComponent` greys the box out without the permission and `component2model` clears it. |
| `owner` | Inherited from `OwnedEntity`: the administrator who gave it, `null` for the ones the migration created. It plays no part when a permission is looked up, see [Permissions](services.md#permissions). |

## Agents

An agent is an LLM that works on one manuscript on its own and calls commands as its tools; what it does is a run. Both
extend `ExtendableEntity`. The services are in [Services](agents.md#the-services).

### `Agent` and `AgentRun` (agents)

`Agent` (table `agents`, V16) is the definition.

| Field | |
|---|---|
| `name`, `enabled` | Real columns. A disabled agent can't start a run. |
| `manuscript` | Column `manuscript_id`, `@CleanupReference(OWNED_BY)` and nullable (the cleanup nulls it before the purge). A manuscript has at most one agent (checked by `AgentService.save`) and the manuscript of an agent is not changed. |
| `lorebook` | Column `lorebook_id` (V36), `OWNED_BY`, nullable: a **lorebook agent** (`isLorebookAgent()`) works on the lorebook and its subbooks instead of a book. An agent has either a manuscript or a lorebook, never both; a lorebook has at most one agent, which is not moved to another lorebook. |
| `modelProfiles` | Extended attribute (a JSON array, `inject`): `AgentModelProfile` (`role`, `aiUuid`, `protocolUuid`, `description`, `tools`, `contextCap`, `concurrency`). The first one is the main model, the others are what it can delegate to. The AI and protocol are named by uuid and looked up when the agent runs (`AgentService.resolveProfile`, only the AIs and protocols the user can use), nothing keeps an AI from being purged while a profile names it. |
| `systemPrompt`, `instructions` | Extended attributes. The instructions ("agents.md") are written by the user and are capped (`AgentService.MAX_INSTRUCTIONS_LENGTH`). |
| `allowedCommands` | Extended attribute: the names of the commands the agent is offered, nothing else. |
| `destructiveMode` | `DestructiveCommandMode` (`AUTO`, `ASK`, `DENY`), `ASK` when not set. |
| `maxRounds`, `tokenBudget`, `contextCap` | Extended attributes, limits of a run; `null` is no limit of the agent. |

`AgentRun` (table `agent_runs`, V16) is one execution, the whole job.

| Field | |
|---|---|
| `agent` | Column `agent_id`, `OWNED_BY`, nullable like the one above. |
| `status`, `statusReason` | `AgentRunStatus`, stored by name; `AgentRunStatus.next()` is the table of the allowed changes, `isActive()` (a runner is busy), `isTerminal()`, `isUnfinished()` (blocks the agent), `isResumable()`, `holdsLock()` (the manuscript of the agent is locked, see [Services](agents.md#the-services)). |
| `workingCopy` | Column `workingCopy_id`, the hidden copy of the manuscript the agent works on, `@CleanupReference(OWNS)`: deleted for good when the run ends (`DONE`, `FAILED`, `STOPPED_DISCARDED`, `APPLIED`) and purged with the run. Eager (the runner takes the book from it on its own threads). Made by `AgentRunService.start`; null only after it ended or before a resumed old run gets one. |
| `prefillTokens`, `generatedTokens`, `rounds` | What the run spent, all its threads. |
| `startedAt`, `finishedAt` | `finishedAt` is set when the run stops working (done, stopped, failed) and cleared when it is resumed. |
| `language`, `interactive` | Extended attributes: the language of the texts the agent sees (the language of the book when the run started) and whether the run is a conversation (`AgentRunService.start(agent, true)`, from the console: `finish` makes the run `IDLE` with the report, only `AgentRunService.finish` ends it). |

The columns `status`, `statusReason`, the counters and `finishedAt` are **not `updatable`** in the mapping: they are changed
only by the SQL updates of `AgentRunRepository` (through `AgentRunService`), so a `save` of a stale copy of the run (what a
runner thread or the UI holds) never writes them back. Their setters work for a new run only. The run folder on the disk
is derived from the uuid (`<application folder>/agent-runs/<uuid>`), no path is stored. One partial unique index keeps at most one run
per agent that is not over, see [Database](database.md#migrations).

`AgentMessage` (table `agent_messages`, V16) is a row of the transcript of a run: `run` (column `run_id`, `OWNED_BY`), `ordinal` (the place in the transcript) and the
`LLMChatMessage` as JSON in the extended attribute `message` (`toChatMessage`/`setChatMessage`). Rows are only appended; the system prompt is not stored. The answer of the model also
carries the extended attribute `contextTokens` (the tokens of the request and the answer, `AgentMessageService.appendAnswer`); and `reasoning` (what the provider sent as the reasoning of the round, kept beside the answer for the console and the download, never sent back to the model); the last `contextTokens` is the current context of the run
(`getContextTokens`, shown by the console), kept on the row and not on the run because an extended attribute of a row that is never updated needs no SQL update and no migration.
The column `thread` (V18) is the handle of the sub-agent whose conversation the row belongs to (`sub1`...), null for the agent's own; the `ordinal` counts per thread and the queries of the agent's transcript read
`thread IS NULL`. The first row of a conversation has the extended attributes `threadTask` and `threadCall` (the id of the `spawn_agent` call), the row that ends it `threadEnd` (`DONE`, `FAILED`,
`CANCELLED`); a conversation without one was only paused. See [Sub-agents](agents.md#sub-agents).

`AgentRunPair` (table `agent_run_pairs`, V17) is **not a `BaseEntity`**: a row says which item of the working copy of a run is which item of the original, and a
book of thousands of parts is thousands of rows that are only looked up by the run, so there is no uuid, no soft delete, no extended content and no owner. Columns:
`runId` (`run_id`, the id of the run, not a reference), `kind` (`AgentRunPairKind`: `MESSAGE`, `SUMMARY`, `LOREBOOK`, `ENTRY`), `copyUuid` (unique in the run),
`originalUuid` (null for an item the agent made) and `handle` (unique in the run, null until the agent is given one). The cleanup does not see it, so the rows are deleted
by `AgentRunPairService.deleteForRun` when the run lets go of its copy. Reach them through the service, which checks that the run is the user's.

A soft deleted manuscript takes its agent with it, and a soft deleted agent its runs (`ManuscriptService.delete`,
`AgentService.delete`); a run that is deleted while it is not over is discarded first. All three are in the trash and
restored together.

Besides the rows an agent has files: its **workspace** (`<application folder>/agent-workspaces/<agent uuid>`, notes that stay between the runs)
and, for each run, a folder (`agent-runs/<run uuid>`). They are not rows and not in the backups of the database; the cleanup, deleting
for good and cloning an agent take care of them, see [Files of an agent](agents.md#files-of-an-agent).

## The job log (`Job`, `JobCall`)

`Job` (`jobs`, an `OwnedEntity`) is one unit of work that talked to an external AI and `JobCall` (`job_calls`, a
`BaseEntity`) one call it made: a request to a model, to a speech or an image server. Metadata only, never the text.
They are the administrator's log (*Admin → Jobs*), see `Jobs` and `JobService` in [Services](services.md): a running job
is in memory only, the rows are written by the writer thread of `JobServiceImpl` when the job ends.

| Field | |
|---|---|
| `Job.owner`, `ownerLogin` | The user the job ran for and their login at that time, which stays readable when the user is renamed or purged. Both are `null` for a job of a thread without a user. |
| `Job.kind`, `label` | What it was: the kind of the `InferenceSession` (`generation`, `summary`, `agent`..., `untagged`) or the kind the caller gave (`audiobook`), and a text for the list. |
| `status` (both) | `JobStatus` by name: `COMPLETED`, `FAILED` or `CANCELLED` once written (`RUNNING` only in memory). |
| `startedAt`, `endedAt` (both) | Start and end. |
| `Job.callCount`, `failedCalls` | All calls the job made and how many failed; a job with more than `Jobs.MAX_KEPT_CALLS` calls (5000) keeps only the first ones as rows. |
| `JobCall.job` | The job (`OWNED_BY`). |
| `JobCall.callType` | `JobCallType` by name (`LLM`, `AUDIO`, `IMAGE`, `OTHER`). |
| `JobCall.backend`, `model` | The name of the AI, or the host of the speech or image server (never the path or the query), and the model id. |
| `JobCall.error` | The message of a failure, cut to 300 characters. |

Neither is an `ExtendableEntity` and neither is part of a backup of a book. The rows are not soft deleted:
`JobService.purge(JobFilter)` deletes the jobs of a filter and their calls for good, and nothing else ever deletes
them, except the cleanup of a purged user, which takes the user's jobs along (`owner` is `OWNED_BY`).

## GPUs (`Gpu`, `GpuLock`, `GpuStep`)

The GPUs of the installation and the ways to use them, set up by the administrator (*Admin → GPUs*) and picked by every user for an AI
(`AI.gpuLock`) or a backend of an extension. All three are `BaseEntity`, not owned by a user and not part of a backup (migrations V29, V30):
`Gpu` (a name, `usedOutside`), `GpuStep` (an HTTP request with encrypted headers) and `GpuLock` (a GPU, `maxConcurrent`, the ordered acquire
and release steps). Deletes are hard. The fields and the turns are described in [GPU locks](https://enerccio.github.io/llm-vaadin-commons/gpu-locks/#the-model).

## Resources

`Resource` (`resources`, an `ExtendableEntity` since V33, before an `OwnedEntity`) is an uploaded file: the images attached to parts
(`ChatMessage.getImages()`, see [Extended attributes](#extendableentity---extended-attributes)) and the files that extensions keep with a part (the audio of the Audiobook, linked to the part). A backup
carries the uuids of both and the export packs the files, see *Resources in backups* under [Books and the story](services.md#books-and-the-story).

| Field | |
|---|---|
| `path` | File name in the user's `images` folder (images) or `resources` folder (other files) of the data folder. The files are stored by content: uploading the same bytes again reuses the file. For an external file `<id of the storage location>/<path in it>`, never an absolute path. |
| `hash` | Hash of the content; with the owner it is the key for that deduplication (`ix_resources_user_hash`). |
| `external` | `@ExtendedAttribute`, off by default: the file is in a storage location of the administrator (`StorageLocationService`), see [External files](plugins/external-files.md). Such a resource has no `hash`, so it never takes part in the deduplication. |
| `mimeType`, `originalName` | Detected content type and the name the file was uploaded with. |
| `objectId`, `clazz` | Loose link to the object that uses the file (class name and id, like `TagRelation`). Bookkeeping for the Resources tab (which groups the files by it) - not a cleanup reference, the object may be gone. The cleanup uses it for *unused resources* (see [Cleanup references](#cleanup-references)). |
| `attributes` | The data of extensions about the file, under their own keys (`ExtendableEntity.getAttributes()`; `_fulltext` stays empty). Changed only through `ResourceService.save`. `ResourceService.copy` copies it (a cloned lorebook or book), the book backup (`resources.json`, `attributes` of each file) and the lorebook file (`images`, `attributes`) carry it and set it on the restored file with `ResourceService.withAttributes`; a copy of somebody else's shared lorebook or published book does not get it (`copyImageOf`). |
| `servedFrom` | Not stored. Set by `ResourceService` on a file it gives to a reader of somebody else's published book: the owner, whose folder holds the file (`findImageForReader`, `readForReader`). |

Deleting a resource is a soft delete like any other; files are never deleted from disk.

## Cleanup references

Soft-deleted rows are purged by `CleanupService` (*Admin → Cleanup*, administrators only: every method calls `AdminGuard.requireAdmin()`). Before purging, it builds a graph of all
references between rows and decides what may go. Each reference has a policy (`@CleanupReference`, in
`domain/traits/`):

| Policy | Meaning | Used for |
|---|---|---|
| `STRONG` (default) | The referenced row can't be purged while the reference exists. | `Manuscript.ai`, `.protocol`, `.lorebook`, `.activeLeaf` |
| `OWNED_BY` | The referencing row belongs to the referenced one and is purged with it. | `ChatMessage.parentScript`, `.parent`; `Folder.parent`; `LorebookEntry.lorebook`; `TagRelation.tag`, `.objectId`; `JobCall.job`; every `owner` |
| `OWNS` | The referenced row belongs to the referencing one and is purged with it, unless referenced elsewhere. | `ChatMessage.summary` |
| `WEAK` | The reference doesn't block the purge; it is cleared when the referenced row goes. | `Lorebook.subbooks`, `Manuscript.folder`, `UserSetting.defaultModel`, `.defaultProtocol` |

JPA associations are found automatically from the Hibernate metamodel and default to `STRONG`. Plain id fields
pointing to other entities ("soft references", including extended attributes) are only seen when annotated with
`target = SomeEntity.class` or, for polymorphic ones, `targetClassField = "clazz"`. On an entity class,
`field = "..."` sets the policy of an inherited field (`OwnedEntity` makes `owner` `OWNED_BY`, so a deleted user
is purged together with everything they own).

### Unused resources

A `Resource` that is not deleted is purged too when nothing uses it any more (`CleanupServiceImpl.unusedResources`, after the
plan of the deleted rows is made): its loose link (`clazz`, `objectId`) names an entity that is no longer in the database or
that the plan purges, and no other row names its uuid. The rows are read in chunks: every `String` and `byte[]` column of every
entity (the `extendedContent` unzipped, where the `imageAttachments` of a part and the `attributes` of extensions are; not `uuid`
and `_fulltext`, not the resources themselves), the uuids found by `BackupResources.uuidsIn`, case ignored. Rows in the trash
count (restoring them keeps their files), rows the plan purges do not. A branch made from a part has the same pictures and clips,
a lorebook entry names its images, so the link alone is never enough. A resource linked to nothing or to a class that is not an
entity stays. Contributors can keep one (`collectReferences`, the candidates are `EntityKey(Resource.class, id)`); it is then
left out without being listed as blocked. The purged resources count in *To purge* of `Resource` (`EntityStats.purgeable`), not
in *Deleted*. The files stay on disk, as for a deleted resource, until *Resource Files* removes them.

### Trash

The same reference model drives the trash (`TrashService`, implemented by `CleanupServiceImpl`; *Trash* tab and
*Admin → Cleanup*). It lists the soft-deleted rows of every root entity that is an `OwnedEntity` (`Protocol` stands for
its subclasses) with narrow projections - the `extendedContent` blob is only read by `getExtendedContent`, which
pretty-prints it - and restores them with a bulk `UPDATE ... SET deleted = false, modification = now`, so no entity
listener runs and extended attributes stay untouched. Before it restores, it looks up the *parents* of the selected rows:

| Reference | Parent |
|---|---|
| `STRONG`, `OWNED_BY` held by the row | the referenced row (`Manuscript.ai`, `ChatMessage.parentScript`, `LorebookEntry.lorebook`, `owner`...) |
| `OWNS` held by another row | that row (the `ChatMessage` whose `summary` it is) |
| `WEAK` | none, purge clears it anyway |

When a parent is deleted and not part of the same selection, nothing is restored and the result lists the blockers.
A deleted owner counts as a parent, so the objects of a deleted user can't be restored.

The restore is the reverse of the [soft delete cascade](#baseentity---identity-and-soft-delete): the selection is first
extended with the deleted rows it owns (`OWNED_BY` rows pointing at a selected row, rows a selected row `OWNS`,
repeatedly), so restoring a book brings back its parts, summaries and tags, and `RestoreResult.getRestored()` counts
them too. It can't tell a row that was deleted together with its owner from one deleted on its own earlier, so the latter
comes back as well. A restored `ChatMessage` deleted by `deleteNodeAndMigrateChildren` does not get its children back:
they were moved to its parent when it was deleted.

`TrashService.deletePermanently` removes deleted rows for good, for the *Delete Permanently* button of `TrashGrid`. It is
limited to `getPermanentlyDeletableTypes()` (`ChatMessage`, `LorebookEntry`, given by the application's `TrashPolicy` bean
`BookTrashPolicy`; anything else raises `IllegalArgumentException`) so a user can't purge a whole book, and checks ownership like `restore`. It runs the purge of
the cleanup (`executePurge`) on the selection: the rows that go with it are only `Summary` and `TagRelation` rows, a
summary something else uses stays, and a block by a `CleanupContributor` (or any other row that would have to go) makes
the whole call return `DeleteResult.getBlocked()` and roll back. Before that, `BookTrashPolicy.beforePermanentDelete` (whose `permanentDeleteHint` / `permanentDeleteConfirmation` give the trash its texts about story parts and lorebook entries) moves the children
of the selected messages - deleted ones too, which the editor's `deleteNodeAndMigrateChildren` never sees - and the
`activeLeaf` of books to the nearest ancestor that is not selected, with bulk updates, so removing a chain of parts keeps
the parts below it connected.

So a deleted provider that a book still uses shows up as *blocked* on the Cleanup page until the book is switched to
another provider, while a deleted book takes its parts, their summaries and its tag relations with it.

Because the soft delete deletes the owned rows too, they are purge roots of their own. A root whose owner (`OWNED_BY`,
directly or through other rows) is blocked is *held back*: it stays, is not listed as blocked itself and is not
counted as purgeable, so a blocked lorebook that is still restorable keeps its entries.

## Backups and copies

Book backups (`BackupService`) serialize a book as JSON: its columns, its `extendedContent` as is, its tags, all
parts (with `extendedContent` and summaries) and references to its provider, protocol and lorebook by uuid and name.
The pages of the book are under the optional key `pages` (`BackupPages`; a backup without it leaves the pages as they are). The backup also names the folders the book was in (the optional key `folder`, written by `takeBackup`, read by `BackupFolders`; see [Folders](folders.md#other-places-that-know-about-folders)). Restoring or cloning creates new rows (new ids and uuids for the parts) and copies `extendedContent` unchanged, so
extended attributes and extension data come back exactly as they were. Linked entities are resolved among the
current user's own entities, first by uuid, then by name.

Lorebooks list their fields one by one (`name`, `payload`, `comment`, `filtering`...) in `LorebookService.marshalLorebooks`,
which the lorebook export (`exportLorebook`), the lorebooks inside a book backup and the copy of the lorebooks for an agent
share. It adds the `attributes` of lorebooks and entries under `attributes` (when there are any), and the import
(`unmarshalContent`, `importLorebooks`) sets them on the new lorebooks and entries, so extension data such as the Lorebook
VCS history travels too. A field that is a real column, or an `@ExtendedAttribute` field that is not listed there, does not
(add it to the marshalling). Imported entries have new uuids (the format has none), so data that refers to an entry by its
uuid does not find it.

Keep this in mind when adding data: for books and parts anything in `extendedContent` is backed up automatically,
while a new column has to be added to the backup and restore code (`BackupServiceImpl`,
`ManuscriptServiceImpl.restoreBackup` / `restoreMessages`); a new column or `@ExtendedAttribute` field of a lorebook or
entry has to be added to `marshalLorebooks` and `unmarshalContent`, data in the `attributes` goes along by itself.

## Adding a field or an entity

**A field on an existing entity:**

1. Decide where it lives. Prefer an extended attribute (`@ExtendedAttribute @Transient`) - no migration, backed up
   automatically. Use a column only when you need to query, sort or join on it.
2. For a column: add a Flyway migration (see [Database & migrations](database.md)); Hibernate validates the schema on
   start. Extend the backup / restore code if the value should survive a backup.
3. For a reference to another entity: think about its cleanup policy and annotate it if `STRONG` isn't right.
   Soft references (ids) must be annotated with `target` or `targetClassField`, otherwise cleanup may purge the
   referenced row.
4. Save it through the service's `save` (not `saveWithoutEvent`).
5. If its text should be found by a search, annotate it `@Fulltextable` (see [Full-text column](#full-text-column))
   and add an app migration that refills `_fulltext` of the existing rows.

**A new entity:**

1. Extend `ExtendableEntity` (or `OwnedEntity` if it never needs extended data) and annotate the references.
2. List the class in `src/main/webapp/config/persistence.xml` - unlisted classes are ignored.
3. Write a Flyway migration creating the table, its `<table>_SEQ` table and indexes.
4. Add a repository (`JpaExtendableRepository` subclass) and a service (`ExtendableServiceImpl` subclass), and
   define both beans in `services-config.xml`.
5. Add a CRUD test based on `ExtendableCrudContract` (see [Testing](testing.md)).
6. Decide whether it belongs in book backups or lorebook exports.
