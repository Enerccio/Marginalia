---
label: Extended attributes
order: 80
verified: 27bd28097
covers:
  - marginalia/src/main/java/com/github/enerccio/marginalia/domain/traits
  - marginalia/platform/src/main/java/com/github/enerccio/llm/commons/domain/listener
  - marginalia/src/main/java/com/github/enerccio/marginalia/domain/model
---

# Extended attributes

Plugins can't add tables or columns - there is no way to run their own Flyway migrations. Instead, every data entity
carries a JSON object where a plugin can keep whatever it needs: `ExtendableEntity.attributes`. It is saved with the
entity, loaded with it, and travels with it into backups.

## Where attributes are

All data entities extend `ExtendableEntity` ([Domain model](../domain-model.md)):

| Entity | Typical plugin data |
|---|---|
| `Manuscript` (book) | Per-book state and settings - Side Query keeps its chat sessions here. (Marginalia itself keeps the scenes of the planner in its `@ExtendedAttribute` field `plan`, a list of `PlannedScene`, see [Domain model](../domain-model.md), and its phrase watch list in `watchedPhrases` and `phraseWatch`.) |
| `ChatMessage` (story part) | Data about one part - Reviewer keeps the reviews of the part here. |
| `Folder` | A folder of books: its own data goes in its `attributes`. Marginalia keeps the description, the settings the books below inherit and the phrase watch list (`watchedPhrases`) in `@ExtendedAttribute` fields, see [Folders](../folders.md#the-data). |
| `MessageRevision` | A version of the text of a part: its `response` and `responseReasoning` are `@ExtendedAttribute` fields (gzipped with the rest), see [Version history](../version-history.md). Marginalia also keeps `historyMaxVersions` (the limit of the history) as an `@ExtendedAttribute` of `Manuscript`, `Folder`, `UserSetting` and `Permission`. |
| `Summary` | Data about a summary. |
| `MessagePrompt` | The prompt a part was generated from: Marginalia keeps the lore entries it used (`loreUsage`) in its `@ExtendedAttribute` fields, see [Domain model](../domain-model.md#messageprompt). |
| `Lorebook`, `LorebookEntry` | Lore metadata - Lorebook VCS keeps the revision history in the lorebook. (Marginalia itself keeps the condition of an entry in its `@ExtendedAttribute` field `activationCondition`, the content rating of a lorebook and of an entry in `rating`, and the content of an entry as a list of sections in `sections`, see [Domain model](../domain-model.md#lorebookentry).) |
| `Page` | A page of the notes (the global notes, a book's notes, the pages a plugin keeps for its objects): its data goes in its `attributes`. Marginalia keeps the text, the tags, the images and whether the assistants see it in `@ExtendedAttribute` fields, see [Domain model](../domain-model.md#page-the-notes). |
| `Annotation`, `AnchoredPassage` | A passage of a part that an extension attached data to (a `passageKind` of its own): the data is in `getAttributes()`, see [Anchored passages](anchored-passages.md). |
| `AI` (inference provider), `Protocol`, `Tag` | Per-provider or per-protocol options. (Marginalia itself keeps the per-user limits of a shared AI in the `@ExtendedAttribute` field `AI.limits`, see [Domain model](../domain-model.md#limits-of-the-users-of-a-shared-ai), whether an OpenAI-compatible AI gets its thinking back in `OpenAICompatible.reasoningPassthrough` and the [GPU lock](gpu-locks.md) of its requests in `AI.gpuLock`.) |
| `UserSetting` | Per-user plugin settings - Reviewer and Side Query keep theirs here. (Marginalia itself keeps the autosaved state of the workspace in its `@ExtendedAttribute` field `workspaceState`, the favorite books in `favoriteBooks`, the default arrangement of the story in `defaultStoryLayout` and the opt-in of the help assistant in `helpAssistantBooks`, the day the time of the statistics is recorded from in `statisticsSince` the daily goals of the calendar in `dailyGoalWords` and `dailyGoalMinutes`, the phrase watch list and its annotation templates in `watchedPhrases` and `annotationTemplates`, lists of `WatchedPhrase` and `AnnotationTemplate` of `domain.model`, and the minutes a paused run waits in `pauseMinutes`.) |
| `AppSettings` | Settings for the whole installation (administrators). (Marginalia itself keeps the switch and the retention of the writing statistics in its `@ExtendedAttribute` fields `statisticsRecording` and `statisticsKeepMonths`, the user has the same two in `UserSetting`, see [Domain model](../domain-model.md#writing-statistics-manuscriptstatistic-activityinterval-manuscriptsize).) |
| `StylesSetting`, `ExportSettings`, `NotificationSettings` | One row of the settings table for each user, with their text styles, their export styles and templates, and whether a desktop notification is on and for which runs. Marginalia keeps all of it in `@ExtendedAttribute` fields (`NotificationSettings`: `enabled` and the `chosen` sources, read and written through `NotificationService`); an extension adds its own notification source with `NotificationService`, not with a field here, see [Notifications](notifications.md). |
| `Agent`, `AgentRun`, `AgentMessage` | The agents, their runs and the messages of a run: the data an extension wants to keep with one of them. Marginalia keeps the settings of the agent itself in `@ExtendedAttribute` fields (the models for sub-agents, the allowed commands, the prompts...), see [Agents](../agents.md). |

`User`, `Resource`, `Usage`, `AgentRunPair` and the GPU entities (`Gpu`, `GpuLock`, `GpuStep`) are not extendable.

```java
JsonObject attributes = entity.getAttributes();       // never null after loading; a new entity starts with {}
```

## Storing and reading data

Use one top-level key per plugin, named after the plugin's package, and put a JSON tree of your own model classes
under it. The bundled plugins all follow this pattern:

```java
public class ReviewerSettings {
    public static final String KEY = "com.github.enerccio.marginalia.extensions.reviewer";
    ...
}

public ReviewData getReviewData(ChatMessage message) {
    JsonObject attrs = message.getAttributes();
    if (attrs != null && attrs.has(ReviewerSettings.KEY)) {
        return gson.fromJson(attrs.get(ReviewerSettings.KEY), ReviewData.class);
    }
    return null;
}

public ChatMessage saveReviewData(ChatMessage message, ReviewData data) throws Exception {
    return chatMessageService.update(message, current -> {
        JsonObject attrs = current.getAttributes();
        if (attrs == null) {
            attrs = new JsonObject();
            current.setAttributes(attrs);
        }
        attrs.add(ReviewerSettings.KEY, gson.toJsonTree(data));
    });
}
```

Rules:

- **Save through the entity's service** - `save(...)`, not `saveWithoutEvent(...)`. See
  [How attributes are stored](#how-attributes-are-stored) for why.
- **Change the stored row, not your copy.** Entities held by the UI are detached copies, and the one you got from a
  decorator may be older than the database. Saving an old copy writes the whole row back as it was read: the data
  other plugins saved since, the text of the part, the settings of the book. For a book or a part use
  `ManuscriptService.update(book, change)` / `ChatMessageService.update(part, change)`: it loads the row and applies
  your change to it, and saves it, in one write transaction (SQLite takes the write lock at its start, so two updates
  of one row run one after the other and neither loses the other's change; no lock of your own is needed). Use the
  returned object from then on. The change runs inside the transaction: keep it short, never call a model in it.
  It throws `IllegalStateException` when the row is gone. For other entities read the row again right before the
  change and save it (Lorebook VCS's `saveVCSData`):

  ```java
  Lorebook fresh = lorebookService.find(lorebook);
  fresh.getAttributes().add(LorebookVCSData.KEY, gson.toJsonTree(data));
  Lorebook saved = lorebookService.save(fresh);
  ```

  The same goes for the plugin's own data: when several components edit parts of one JSON tree, each change should
  write only its part into the stored tree (the Audiobook's `ResourceAudioStore.writeIndex`, Lorebook VCS's
  `updateEntryData`), not save a copy of the whole tree loaded earlier.

- **Stale saves are reported.** `JpaBaseRepository` compares the `modification` of a detached copy with the one the
  last save of the row wrote (`StaleSaves`, kept in memory for the rows saved since the start, for each database: the ids of two databases are the same numbers). A copy that is older
  logs a warning with the caller; in the tests of the build (`-Dtest.staleSaves=fail`, the default of the pom) the
  save fails with `StaleSaveException`. A copy older only than a bulk *touch* (a saved part touches its book) is not
  stale.

- **Version your data.** There are no migrations; if the format changes, read old formats too (a `version` field in
  your JSON tree makes this easy) and never fail on data you don't understand.
- **Keep it small.** The whole JSON object is serialized on every save of the entity, and some entities are saved
  often - a story part is saved up to every 250 ms while it's generated. Megabytes of history in a part's attributes
  slow generation down. Lorebook VCS stores the history once per lorebook, not per entry, for this reason.

### Settings

- Per user: `settingService.getOrCreate(UserSetting.class)` returns the current user's settings; store under your
  key, save with `settingService.save(userSetting)`. To only read them (in a read-only transaction) use
  `findOrBlank(UserSetting.class, user)`, which does not create the row. To add the settings to the *Settings* screen, see
  [Extending the UI → Settings panels](ui-extensions.md#settings-panels).
- Whole installation: `AppSettings` the same way, only administrators should change it.

### Keys used by the application

The application itself uses `attributes` too. Don't use these keys:

| Key | Entity | Content |
|---|---|---|
| `templateVariables` | `ChatMessage`, `Manuscript` | Template variables set by macros (`setvar`, `setglobalvar`...) - local ones on the part, global ones on the book. |

## How attributes are stored

```mermaid
flowchart LR
    subgraph Entity["Entity in memory"]
        A["attributes<br/>{ &quot;com.example.x&quot;: {...} }"]
        F["@ExtendedAttribute fields<br/>e.g. ChatMessage.sceneSetting"]
    end
    Col[("extendedContent<br/>BLOB column")]
    Entity -->|"JpaExtendableRepository.save<br/>ExtendableEntityListener.serialize"| Col
    Col -->|"@PostLoad<br/>ExtendableEntityListener.deserialize"| Entity
```

`attributes` is not a column. The entity has one `extendedContent` column (bytes, UTF-8 JSON), and
`ExtendableEntityListener` converts between the two:

- **On save** (`JpaExtendableRepository.save`) it builds one JSON object: each `@ExtendedAttribute` field of the
  entity under its field name, as a string, and each key of `attributes` with the prefix `attributes_`.
- **On load** (`@PostLoad`) and after every save it fills the fields and `attributes` back from that JSON.
- It reads and writes the fields by reflection, so it always works on the entity behind a lazy Hibernate proxy
  (`Hibernate.unproxy`): the fields of a proxy are its own, empty ones. A book read by id in a transaction that had loaded
  one of its parts is the proxy of the part's `parentScript`; serialized from the proxy it was saved without its
  description and attributes.
- A save that drops several attributes at once and keeps none (the content the entity holds has two or more
  `attributes_` keys, the new one has none) is logged as an error with the stack of the caller; the save goes on. A
  plugin removes its own key, never all of them together, so the log points at code that saves an object whose fields
  were not read from its content.

The column is gzipped when the content is 256 bytes or more (`ExtendableEntity.setExtendedContent`; `getExtendedContent` returns the plain JSON). Rows saved before that are still read and are compressed when the entity is saved again (the application migration `ExtendedContentMigration` does it for all of them). Code that reads the column with SQL gets bytes that are not JSON.

The column of a story part looks like this:

```json
{
  "sceneSetting": "The lighthouse at night",
  "response": "The lamp turned...",
  "attributes_templateVariables": { "mood": "grim" },
  "attributes_com.github.enerccio.marginalia.extensions.reviewer": { "reviews": [ ... ], "current": 0 }
}
```

Two things follow from this:

- `saveWithoutEvent` (used by backup restore, which writes `extendedContent` directly) **does not serialize**:
  changes to `attributes` saved that way are lost. Always use `save`.
- The `_fulltext` column that is written next to `extendedContent` is built only from the application's
  `@Fulltextable` fields (see [Domain model](../domain-model.md#full-text-column)). A plugin's `attributes` are not in
  it and can't be added to it.
- `@ExtendedAttribute` is the application's own way of adding fields to an entity without a migration - many fields
  of `ChatMessage`, `Manuscript`, `Protocol` and the settings are stored like this. It works for `String`, the
  numeric types, `boolean`, `Date` and enums, stored as strings (dates as ISO-8601 instants in UTC).
  `@ExtendedAttribute(inject = true, injectPrefix = ...)` on a `JsonObject` field spreads its keys with that prefix,
  which is how `attributes` itself is declared; a field of any other type (POJO with nested objects and lists, a list)
  is converted with Gson, an object spread the same way, a list or scalar stored under the plain prefix. This is for application code: a plugin can't add fields to an entity
  class, it uses `attributes`.

## Where the data goes

| Operation | Attributes |
|---|---|
| Database backup / restore (*Admin → Database Backups*) | Included - it's the whole database file. |
| Book backup, export, restore, clone | Included for the book, its parts and their summaries (the `extendedContent` of each). |
| Branch Story | The part's attributes are copied to the new branch. |
| Regenerate | The part is reused: its attributes stay, also data that described the old text. If the request fails before any text arrived, the part is restored with the attributes it had before. |
| Swipe | A new part - starts with no plugin data. |
| Lorebook export / import | Included - the `attributes` of the lorebooks and of the entries are in the file and are set on what the import creates. The entries are new ones with new uuids, so data that names an entry by its uuid (Lorebook VCS) does not find it; Lorebook VCS has its own history export for this reason. |
| Lorebooks inside a book backup | Included, same as lorebook export. |
| Clone of a book | The book and its parts as in a backup; the lorebook is shared, not copied. |
| Working copy of an [agent](../agents.md) | Included for the book, its parts, summaries, lorebooks and entries; the review merges the data of extensions place by place (`Type.JSON`), see [Merge and apply](../agents.md#merge-and-apply). |

Plan for the cases where your data does not follow: data that describes a part's text (a review) may be stale after
*Regenerate*; data stored on a lorebook comes back after an export and import, but not attached to the old entries (their uuids are new).

## References to other entities

If your data refers to another entity, store its `uuid` (or `id`). The *Cleanup* page of the administration purges
soft-deleted rows ([Domain model](../domain-model.md)), and it knows only the references the application declares
(`@CleanupReference`) - ids inside a plugin's attributes are invisible to it. Two consequences:

- A deleted entity your data points to can be purged. Always handle a reference that resolves to nothing or to a
  deleted entity. Reviewer falls back to the book's provider when the configured one is missing or deleted:

  ```java
  AI configuredAi = aiService.find(setting.getSelectedAiId());
  if (configuredAi != null && !configuredAi.isDeleted()) {
      return configuredAi;
  }
  return aiService.find(manuscript.getAi());
  ```

- If a reference must keep its target alive, or must be cleared when the target is purged, register a
  `CleanupService.CleanupContributor`:

  ```java
  cleanupContributor = new CleanupService.CleanupContributor() {
      @Override
      public void collectReferences(Set<CleanupService.EntityKey> candidates, CleanupService.BlockSink sink) {
          // during Analyze / Purge: block candidates the plugin still references
          for (Long aiId : idsOfProvidersMyPluginUses()) {
              CleanupService.EntityKey key = new CleanupService.EntityKey(AI.class, aiId);
              if (candidates.contains(key)) {
                  sink.block(key, "used by My Plugin");      // shown as the reason on the Cleanup page
              }
          }
      }

      @Override
      public void beforePurge(Set<CleanupService.EntityKey> purged) {
          // in the purge transaction, before the rows are removed: drop references to them
      }
  };
  cleanupService.registerContributor(cleanupContributor);    // onExtensionLoad
  cleanupService.unregisterContributor(cleanupContributor);  // onExtensionUnload
  ```

  `EntityKey` uses the root entity class of a hierarchy (`AI`, not `OpenAICompatible`). Cleanup runs for the whole
  installation, not for one user - don't use `currentUser` in a contributor.

When resolving anything that came from data the user can edit or import, use `findForUser(uuid)` so that one user's
data can't point a plugin at another user's entity.
