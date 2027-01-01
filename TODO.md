# Marginalia — TODO

Ordered from most to least important. Each item says **why** it matters and **where** to look.
Items marked 🧩 are good candidates for an extension (OSGi plugin) instead of core.

---

## P0 — Must fix before release (security / data loss)

1. ~~**Viewer exposes other users' books.**~~ ✅ Done — `/view/<uuid>` accepts only uuid and resolves through
   `ManuscriptService.findViewable` (owner or `published`, never deleted). Anything else shows a generic "Book not
   found". Opening no longer re-saves: the UI calls `markOpened` (sets `lastOpened` with a bulk update, owner only)
   before navigating, and the reader list sorts by last opened.

2. ~~**Ownership is not enforced in the service layer.**~~ ✅ Done — `OwnedService.findForUser(uuid)` returns
   only non-deleted entities owned by the current user (others are treated as not found → `null`). Backup
   restore/clone and lorebook import analysis use it; the story tree resolves a clicked node only among messages of
   the open manuscript. The Viewer keeps `findViewable` (owner or published).
   Remaining by-id lookups follow references inside the user's own data. `UserSetting` ids and plugin settings are
   only written from the user's own pick-lists and are never exported, so they need no change.

3. ✅ **No automated tests.** `src/test` doesn't exist. Minimum set:
   - ~~template/macro rendering (`TemplateServiceImpl`, `domain/templates/macros`)~~ ✅ `templates/*Test` (incl. the `macro-test.json` lorebook fixture) and `TemplateHelpersTest`
   - ~~lorebook activation (tags, negative tags, filtering modes, insertion modes, sub-lorebooks, disabled/deleted)~~ ✅ `generation/LorebookActivationTest` (real generations via `GenerationTestBase`)
   - ~~backup round trip incl. lorebook resolution (same uuid / same name / not found)~~ ✅ `backup/*Test` (copy, full and messages-only restore, AI/protocol/lorebook resolution, backup files)
   - ~~lorebook export/import (v1 + v2), SillyTavern import~~ ✅ `lorebook/LorebookImportExportTest`
   - ~~cleanup planner (`CleanupServiceImpl`) on a fixture DB: blocked, cascaded, cycles, weak references~~ ✅ `cleanup/CleanupServiceTest`
   - ~~Flyway migrations on an empty DB and on a V1 DB, plus `hbm2ddl=validate`~~ ✅ `FlywayMigrationTest`
   - ~~user service: auth, remember-me cookies, deleted users can't log in, last admin protection~~ ✅ `UserCrudTest`
   - ✅ `@Extendable` instrumentation: `instruct/ExtendableMethodVisitorTest` (ASM + JVM verification, schema kept for
     retransformation, behaviour equal to the original, hooks/arguments/locals) and `RuntimeInstrumentationTest` (real agent)
   - ✅ CRUD for every entity (`crud/*CrudTest` via `OwnedCrudContract`/`ExtendableCrudContract`: identity, update,
     soft/hard delete, owner isolation, `@ExtendedAttribute` fields and `attributes` persistence) and
     `ExtendableEntityListenerTest` for the extended-content serializer
   ✅ Test base done: `MarginaliaTestBase` (production Spring XML minus OSGi/instrumentation, SQLite in
   `target/test-home/ctx-*`, mock request/session per test, `loginAs`/`createUser`/`createAI` helpers) and
   `MockLLMServer` — an OpenAI-compatible fake whose responses are programmed per test; the path segment before `/v1`
   selects the test's scenario (`llm.baseUrl()`).

4. ~~**Scheduled database backups.**~~ ✅ Cron schedule + "keep last N" rotation of scheduled backups in
   `AppSettings`, edited in Admin → Database Backups; cron job restarted on change, missed run caught up after start
   (`DatabaseBackupServiceImpl`).

5. ~~**Login brute-force protection.**~~ ✅ `UserServiceImpl.authenticate` does constant-work hashing (also for unknown
   users / missing passwords) and counts consecutive failures on `User` (`failedLogins`, `lockedUntil`): 10 free
   attempts, then 1s, 2s, 4s ... capped at 15 min; reset on success or password change/clear. Failures are logged.
   Per-IP throttling is in memory only (`UserServiceImpl`, 30 free failures per address, same back-off, logged; a
   restart clears it; the address comes from `UIUtils.clientAddress()` / `ClientAddressResolver`, which believes
   `X-Forwarded-For` only from the proxies named in `-DtrustedProxies`).

---

## P1 — Needed for a usable public release

6. ✅ **README + user documentation** (`manual/user`).
   - ✅ README (description, features, desktop/Docker/source installation, first start, data location, extensions,
     license) and plugin READMEs in `marginalia/plugins`. Upgrade notes are in the README; no
     screenshots are outstanding (`TODO.IMAGES.md`).
   - ✅User guide: books, story editor (generate / regenerate / swipe / branches / summaries / chapters),
     protocols vs. inference providers, lorebooks (tags, filtering, insertion modes, sub-lorebooks), macro
     reference (the `DESC_MACRO_*` texts already exist and can be used to generate it), backups, admin pages.
   - ✅ Deployment: reverse proxy + HTTPS (the app sets remember-me cookies, so it must not be exposed over plain
     HTTP), memory settings, where plugins go.

7. ✅ **Developer documentation.**
   - ✅ Architecture overview: Spring XML wiring, `@Configurable` UI, `@Extendable` + bytecode instrumentation,
     generation pipeline steps (`StoryGenerationServiceImpl.installedSteps`), extended attributes, localization.
   - ✅ **Plugin authoring guide**: bundle layout, `MarginaliaExtension`, `ExtensionService.registerDecorator`,
     `CleanupService.registerContributor`, the context-variable API, and the 4 existing plugins as examples.
   - ✅ How to add an entity (persistence.xml, Flyway migration, `@CleanupReference`, backup/export impact).

8. ✅ **Build & CI.** Done (every point below), apart from signing, which is not planned.
   - ✅ No CI. Add a GitHub Actions workflow: build core + all plugins, run tests, build the Docker image.
   - ✅ Parent/aggregator POM: plugins are separate projects depending on `marginalia:1.2.0` and are **not built or
     shipped by the Dockerfile**. Make a multi-module build, and decide whether bundled plugins ship preinstalled.
     Partly eased: `marginalia/plugins/Dockerfile` + `docker-compose.yml` build all plugins in a container (JARs in
     `marginalia/plugins/build`), and `rebuild.sh` / `rebuild.bat` pull, rebuild the plugins into `data/extensions`
     and restart the compose stack. The root `pom.xml` is the aggregator and parent POM (since 1.1.0); still no
     preinstalled plugins in the image.
   - ✅ `target/` folders are not in `.gitignore` (root and `plugins/*/target`).
   - ✅ Versioning: everything is `1.2.0`. `AppSettings.appVersion/dbVersion` and `ApplicationInitializer` are hard-coded `1`.
     Use the Maven version + git info (git-commit-id plugin is already present) and show it in the admin page.
   - ✅ Release artifacts: WAR + plugin JARs attached to a GitHub release and the Docker image (amd64 + arm64) pushed to
     `ghcr.io` by `.github/workflows/server.yml` (the desktop archives come from `desktop.yml`).
   - ✅ Desktop distribution: `mvn package -Pdesktop` (jlink runtime + jetty-home + launcher with tray icon, jpackage
     app image, archives). Built by `.github/workflows/desktop.yml` on Linux x64/arm64, Windows x64 and macOS
     arm64/x64 (tests once, smoke test per platform, archives attached to `v*` releases). Signing / notarization
     (macOS Gatekeeper, Windows SmartScreen) is deliberately not planned: it costs money and nobody pays for it, so
     users get the unsigned archives and the manual explains the warnings. ✅ App icon (`src/desktop/icons`: `.icns`,
     `.ico`, `.png` for jpackage, the tray icon and the browser favicon / PWA icon). ✅ Installers (`.deb`, `.dmg`, `.msi`,
     `desktop-installer` execution, attached to releases) and the `-full` ones with all built-in plugins. ✅ The release version is the tag: a `v*` build sets every POM to
     it first (`tools/version_from_tag.sh`, every building job of `desktop.yml` and `server.yml`; a `pom.xml` that says another
     version only warns). Not planned: signing; an `.rpm`/AppImage if somebody asks.

9. ✅ **WAR size / dependency hygiene.** The WAR was ~200 MB. `tika-parsers-standard-package` + `tika-async-cli`
   were unused and are removed (the WAR is ~185 MB; the export tests declare PDFBox themselves). `Resource` is now used for the image attachments of parts (story editor, exports) and listed in the Resources tab. Logging moved from `slf4j-log4j12` + `reload4j` to logback (`log4j-to-slf4j` for the `log4j-api` of POI). ✅ Done.

10. ✅ **Story export.** The active branch (range of messages) is exported from the settings menu of the story editor
    as TXT / Markdown / HTML / DOCX / PDF / EPUB, optionally with a title page (`ExporterService`, `ExportDialog`). Missing:
    export of a chosen leaf (other than the active one), chapter headings from `chaptermarker`, an editable title
    page template.

11. ✅ **Inference robustness** (`OpenAICompatibleInferenceService`).
    - ✅ Configurable timeout and retries (extended attributes of `OpenAICompatible`, edited in `AIDialog`); the client
      retries 429/5xx/connection errors with backoff.
    - ✅ Human-readable error mapping (`InferenceException`, `InferenceErrors`): bad key, wrong URL, model not found,
      context overflow, rate limit, timeout... shown as a notification; used by the story editor, summaries and the
      reviewer / sidequery plugins.
    - ✅ "Test Connection" button in `AIDialog` (list models + 1-token completion).
    - ✅ Warning before sending when the prompt plus the response limit exceed the context (`onWarning`).

12. ✅ ~~**Trash / restore UI.** Everything is soft deleted, but users can't undo a delete. Add a "Recently deleted"
    view per user (books, lorebooks, entries, providers, protocols) with restore. Show its contents in the cleanup
    page so admins know what a purge removes.~~ The *Trash* tab (`TrashPart`, widget `TrashGrid`, service
    `TrashService` implemented by `CleanupServiceImpl`): users restore their own deleted objects, administrators see
    all users' (filter by user) and restore any. Filter by type (`Localization.localizeDomainObject`), a link shows the
    extended content as JSON. Restore is refused while a deleted parent (owner, book, lorebook, strong reference) is not
    restored with it. The same widget is in *Admin → Cleanup*. Not done: a restored story part does not get its
    former children back (they were moved to its parent when it was deleted). Since 1.2.0 deleting an object takes what
    belongs to it along (book -> parts, summaries, tags; lorebook -> entries...) and the Trash restores them together,
    and **Delete Permanently** removes deleted story parts and lorebook entries right away (`TrashService.deletePermanently`).

13. ✅ ~~**Deleted users' data policy.** Cleanup never purges a deleted user while they own data (`owner` is STRONG).
    Decide: admin action "delete user and all their data" (mark owned data deleted, then cleanup), or
    transfer ownership to another user. Also user data folders (`~/.marginalia/data/<login>`) are keyed by
    login, which is renamed on delete, so the folder is orphaned.~~ `owner` is `OWNED_BY` (BUG-26), the data
    folder is renamed to `<login>-deleted`.

14. ~~**Admin-only operations should be checked server side.** `AdminPart` is only hidden in the UI. Services like
    `UserService.deleteUser`, `DatabaseBackupService`, `CleanupService`, `OsgiService.installPackage` should
    check `currentUser.isAdmin()` themselves. Installing an OSGi bundle runs arbitrary code, so this is the most
    sensitive one.~~ ✅ Done — `AdminGuard.requireAdmin()` is called in `UserServiceImpl` (admin methods), `DatabaseBackupServiceImpl`,
    `CleanupServiceImpl` and `OsgiServiceImpl`; tests call them as a non-admin.

---

## P2 — Expected features (feature parity with similar tools)

15. ✅ **Merge into previous part** (instead of a "continue" request type) — chat completion has no reliable "continue":
    prefilling a trailing assistant message is ignored or rejected by many OpenAI-compatible backends and reasoning
    models, and tends to repeat the text. A new turn ("continue from where the last part stopped") already works;
    what is missing is joining the result. Add a part action that appends the selected part's text to the part before
    it, recounts words/tokens and removes the emptied part. Decide: which part's `attributes` (variables, extension
    data) win, what happens if the previous part has other children (branches), and invalidating a summary that
    covered either part. Optional helper: pre-fill the next turn's instructions with a "continue" text when the last
    part ended on a length cutoff. Separately: "impersonate/draft instructions for me".
    Done: *Merge into previous part* in the part menu (`ChatMessageService.mergeIntoPrevious`, review in `PartMergeDialog`: join of the
    texts, prompt fields combined without their shared start, `attributes` value by value with the choice which wins; refused for a
    first part and for a part with swipes). A pre-filled "continue" instruction after a length cutoff is deliberately not planned:
    the author cuts the last unfinished sentence and writes a new turn that follows from the unfinished event.
    "Impersonate/draft instructions for me" is done in 1.5.0: **Draft Instructions** in the new turn panel (`ImpersonateDialog`,
    `ImpersonateService`, the *Impersonate Prompt* template, the `/impersonate` command that agents do not get) and, in the Arc Outline
    plugin, the same with the data of the current chapter as its plan. Not done: an `/impersonate-chapter` command in the plugin.
16. ~~**Search inside a book**~~ ✅ Done — the box above the branch tree searches the messages of all branches (`_fulltext`,
    `FulltextQuery`) and jumps to a found part; the outline of the story tab searches the active branch by occurrence
    (previous/next, progress, highlighted matches; `StoryBranchSearch`); the book list has an advanced search (`ManuscriptSearchDialog`:
    name, tags to include/exclude with all/any, created/modified range, number of parts, text in the active branch or in all
    branches, results with name and tags). Global search across books' contents in one list (text hits per part) was left out.

17. ~~**Duplicate actions**~~ ✅ Done — duplicate book (`ManuscriptCloneDialog`, `BackupService.cloneManuscript`, optionally only
    the current branch), lorebook (`LorebookService.cloneLorebook`: entries, tags, attributes, subbooks stay linked),
    protocol (`ProtocolService.cloneProtocol`) and provider (`AIService.cloneAI`: API key / extension settings and
    attributes, not shared, only the owner), each with a name dialog (`CloneNameDialog`).

18. **More provider types.** `AIType.OPEN_AI_COMPATIBLE` plus the extension AIs (`AIType.EXTENSION`, `ExtensionAIFactory`,
    see `manual/developer/plugins/ai-providers.md`); the only protocol type is `ProtocolType.CHAT_COMPLETION`.
    - ✅ Native Gemini client: the `google-genai` plugin (Google Gen AI SDK embedded in the plugin only).
    - ✅ Native Anthropic client: the `anthropic` plugin (Anthropic Java SDK embedded in the plugin only, same shape as `google-genai`).
    - ~~Text completion protocol (llama.cpp / KoboldCpp raw prompt with instruct templates)~~ Scratched, not planned.
      Marginalia is structured (turns with instructions, lorebook, summaries, templates) and relies on lore injection,
      which a raw text prompt cannot use well; the one place plain completion could work, inline editing, would be
      spoiled by the lore as well. The hosted APIs have dropped raw completion, and the prompt pipeline is built around
      chat messages. Extra body parameters (samplers) on the chat protocol cover the real need more cheaply.

19. ✅ **Context / token budget view.** `PromptTokenBreakdown` (`domain.components`) records the raw tokens of every
    prompt section (jailbreak, template, lore, summaries, story, user lore, user prompt, reserved), the budget, the
    story parts that were cut and the tokens of each payload message; it is stored with the part
    (`ChatMessage.tokenBreakdown`, `null` for older parts) and *Token Usage* in the part menu shows it with Chart.js
    (`ChartJs` widget, `TokenUsageDialog`). *Branch Tokens* in the settings menu of the story shows the budget of the whole active
    branch before generating, with and without summaries (`ChatMessageService.getBranchTokens`, `BranchTokensDialog`).

20. ✅ **Lorebook improvements.**
    - ✅ Edit lorebook-level tags in `LorebookView` (generation reads them in `fillEntries`, but there's no UI).
    - Bulk edit: ✅ *Mass edit* (`LorebookMassEditDialog`: all entries of the lorebook and its subbooks in one table, move
      to another lorebook) and *Tag entries* (`MultiTagDialog`). ✅ entry search (name, content, note, filter), a filter by tag and by status (`LorebookEntryFilter`, desktop and phone) and bulk delete
      (selection column, *Delete selected*; the mass edit has *Delete checked*; the phone has *Select entries* in the **⋮** menu) in the entry grid.
    - ✅ SillyTavern **export** (`LorebookService.exportToSillytavern`: sub lorebooks merged, filters as keys, tags as the character filter).
    - ✅ Recursive activation / scan depth (`Lorebook.scanDepth`, 0-5, the raw content of used entries is searched for the
      filters of the others; `LorebookEntry.preventRecursion`) and ✅ activation preview (`LorebookActivationPreviewDialog`,
      `LorebookActivationService.evaluateAll`). ✅ `LorebookEntry.recursionOnly` (`Reason.RECURSION_ONLY`) and a scan depth per lorebook of the tree
      (`Lorebook.ownScanDepth`, empty = the root's). The flags are in the agent commands (`/set-lore-entry-activation`, `/get-lore-entry`).
    - ✅ Activation context (`LorebookEntry.activationContext`: `INSTRUCTIONS`, the default, or `INCLUDE_PARTS` with
      `activationParts` ≥ 1): the filter is also looked for in the newest N parts of the branch; the generation step reads
      only as many parts as the enabled entries need (`partsNeeded`, `recentParts`). Agent commands: `/set-lore-entry-activation`. ✅ The context and the parts are columns of the mass edit, and `LorebookEntry.activationSummaries`
      searches the summaries in use (`LorebookActivationService.storyText`). Not done: searching the notes of the parts (a part has no note of
      its own; the annotations are for the author and never sent).
    - ✅ Range of parts (`LorebookEntry.fromMessage` / `toMessage`, the numbers of the outline, both included): the entry is
      used only for the turns that create a part inside it (`Reason.OUT_OF_RANGE`, `LorebookActivationService.turnPosition`).
      Agent commands: `/set-lore-entry-activation`; the range is in the mass edit.
    - ✅ The *Lorebook* tab in the story editor (desktop, and the drawer of the phone story) shows the lorebook of the story without leaving it:
      entries with their activation text and Markdown content, optionally with the sub lorebooks (`LorebookPreview`), with a search box and
      a pen that edits the text of an entry (`LorebookEntryEditDialog`: name, enabled, filter, content, note). Not done: the tags, the order and the
      activation settings from there (the book's *Lorebook* tab has them).

21. **Character / persona management.** POV and present characters are free text per turn. A character card
    entity (name, description, avatar via the `Resource` entity (`ResourceService.uploadImage`), linked lorebook entries) with
    pick-lists in the turn editor. SillyTavern character card import. 🧩 possible extension.
    - ✅ Characters per book (name, tagline, note, icon scaled to 200 x 200, colour), relationships between them and a
      relationship map, in the story sidebar; characters can be created from lorebook entries. The **Character
      Tracker** plugin (`marginalia/plugins/character-tracker`) keeps them in the book's attributes, not in an entity.
    - ✅ The Character Tracker can insert the characters and their relationships into the prompt (*In prompt*, depth and role, like the Author's Note).
    - Link characters to lorebook entries (the import only copies the names).
    - ✅ Pick-lists of the characters for the POV and present characters of a turn: the Character Tracker puts a button
      at the end of both fields (`TurnCharacterPicker`) that copies a name into the field; the fields stay free text.
    - SillyTavern character card import.

22. **Sharing between users.** Everything is private except inference providers: ✅ since 1.2.0 an administrator can
    share a provider with all users (read-only for them, the key stays hidden), with per-user token limits and usage
    numbers (`AIService`, `AILimitService`, `UsageService`, migrations `V10`-`V12`). ✅ Since 1.7.0 lorebooks and protocols have a
    *Share with other users* flag (migration `V25`); other users read them in *Import from other user* (name, author, description,
    the entries or settings as text) and import a private copy (`LorebookService.importShared`, `ProtocolService.importShared`,
    `SharedImportDialog`; protocols on the phone too). Not done: the phone lorebook view (no check box, no import, no description line), sharing with chosen users
    only, updating a copy when the original changes, an admin-managed "global" library, plus public read-only links for the Viewer
    (after fixing item 1).

23. ✅ **Localization.** Per-user UI language: `Localization` (`LocalizationImpl`) holds one `LocalizationBundle`
    per `Language` and reads the language of the session from `SessionPoint`; it is set from `UserSetting.language`
    when the workspace opens and changed with the `LanguageSelector` in the workspace footer (saves, then reloads every
    page of the user). Bundles: `LocalizationBundleEN` (default, must be complete), `LocalizationBundleJP`, and
    extensions can add languages (`ExtensionHasLocalization`; example plugin `chineselocalization`). A bundle may lack
    keys (the English text is shown). The hard-coded UI strings found in a sweep (tree node cards, bundle states,
    error dialog, prompt format list, login description) are now keys. The plugins' own UI texts are translated
    (`PluginLocalizationBundle`), the user manual is translated (`translations/<language>/user`), the login page takes the
    browser's language (`Accept-Language`, kept after the login until the user picks one), and what an export writes
    itself (the contents title, the Obsidian headings and fallback names) is in the book's language; the names an import
    gives and the names of the export formats and templates are keys. Dates follow the language (one pattern per
    language), deliberately with no separate per-user format. Left in English on purpose: the descriptions of commands
    and functions (texts for the model), exception messages meant for developers, and the folder names inside an
    Obsidian vault (paths the links are built from).

24. ✅ **Generation events for extensions** (groundwork for a 🧩 *Generation Inspector* plugin: per-message timeline,
    lorebook activation with skip reasons, context budget, exact payload).
    - ✅ Done: listeners get the generation context through `GenerationControllerEvent` (`getProperties()`,
      `getProperty(key)`, `getRequest()`, `getInput()`, `get/setPrePromptData()`, `get/setPayload()`). Property keys
      are public in `GenerationProperties`, which documents each key's type and the first event it's available in.
    - ✅ Lorebook entry verdicts: `LOREBOOK_VERDICT` (per entry, a listener can replace it and the pipeline reads it back) and
      `LOREBOOK_VERDICTS` (the final record, `LorebookEntryVerdict`: entry + `Verdict`).
    - ✅ Terminal event `AFTER_CLEANUP` for every generation (also stopped and failed ones), with `OUTCOME` and `FAILURE`.
    - ✅ Lightweight read-only observers (synchronous, no executor hop): `StoryGenerationService.addEventObserver`, `GenerationObserver`.
    - ✅ Generation run id: `GenerationProperties.RUN_ID`.

25. **Extension management polish.** ✅ A JAR is verified before it is installed and again after an update, and an
    extension built for another core version is refused (`ExtensionVerifier`, *Verification* column). Extensions can be stopped and
    started without uninstalling (`.STOPPED` flag file next to the JAR) and log into their own file, shown in the *Log*
    dialog (`OsgiService.createLogger`, `ExtensionLogDialog`). A red bar at the top of the workspace tells everybody (the
    administrator which ones, with a tooltip) that installed extensions are invalid and not running
    (`InvalidExtensionsWarning`, `OsgiService.getInvalidExtensions`); it is built at login, so it does not appear for an
    extension that turns invalid while the page is open; for an administrator a click opens *Admin → Extensions*. Still missing:
    show bundle errors and dependencies. The plugin API is not frozen in 1.0.
    ✅ Extensions can add settings that books and folders inherit (`InheritedSettingRegistry`: a line, a text area or a choice;
    shown as *Extension Settings* in the *Prompts* tab and in the folder window, resolved book -> folders -> user settings -> default;
    carried by backups; used by Reviewer, Arc Outline, Manga Generator and Beta Readers), and the *Extension Settings* of the user
    settings are no longer lost when *Settings* is saved (`AttributeMerge`).

26. **Summaries overview tools** — the *Summaries* dialog (`SummariesDialog`, `@Extendable`) has a menu bar:
    - ✅ Search and replace in the summaries (*Search and Replace*, `ManuscriptSearchReplaceDialog` with `summariesOnly`,
      `ManuscriptReplaceService.Options.summariesOnly`): the summaries only, also the ones inside a meta summary, the hashes
      of the meta summaries are worked out again (and, with *Revalidate all summaries*, those of every summary of the book).
    - ✅ Export and import of the summaries of a branch (*Export Summaries* downloads them as a Markdown file with a
      `<!-- summary part="uuid" order="n" -->` line before each text, *Import Summaries* shows what would change and then
      writes the texts; `SummaryService.exportSummaries` / `analyzeImport` / `applyImport`, `utils.SummaryTransfer`,
      `SummariesImportDialog`). Parts are matched by uuid, optionally by position (a copy has other uuids). Only the
      summaries in use are exported; the ones a meta summary stands in for are part of its hash and are never changed, so
      no hash has to be worked out.

---

## P3 — Nice to have

27. ✅ **Icons for tabs, minimizing** — every tab but the story has a minimize button, a minimized tab is a round icon (circle with one or two letters, SVG) in a bar that the user moves to any side of the editor; click restores it where it was. Minimized tabs and the side are saved with the book; *Save layout as my default* (settings menu of the story) stores the arrangement in the user settings for books that have none of their own.
28. ✅ **Redraft a book** — done in the `sillytavern-converter` plugin, not as a core feature: the source of its tab can be the parts of another book (picked from the user's books, or read from a backup file: the JSON, the archive with the images, or the file stored with a book). The branch the book is on (`activeLeafUuid` up the `parentUuid` chain, or `ChatMessageService.getBranchFromLeaf` for a live book) is stripped to instructions, scene setting, POV, present characters and text (`BookSource`, a versioned JSON stored as a resource); the list shows the text, the turn details are the instructions of the parts, a click puts them into the new turn form, both lists have the ticks. No wand. One source at a time (remove it to load another). Not done: choosing another branch than the active one, an automated test of the tab or of the service with the book (the stripping has unit tests in `BookSourceReaderTest`).
29. ✅ **Writing statistics** — done in core (not a plugin), migration `V23`, design notes in `TODO.USAGE.MD`. Per book and day (the author's and the
    agents' side apart): tokens, words written / generated / removed, parts, edits (`ManuscriptStatistic`), the time as recorded stretches of the clock
    combined by a union so that parallel work counts once (`ActivityInterval`, `ActivityTracker`), and the size of the book at the end of each day, whole and
    of the branch (`ManuscriptSize`). The rows hold the book by uuid and outlive it. The history of existing books is rebuilt at the first start
    (`StatisticsBackfillMigration`, shown marked `~`; the time cannot be rebuilt). *Statistics* in the settings menu of the story and in the book list (desktop
    and phone, `StatisticsDialog`, `GlobalStatisticsDialog` and the phone twins): ranges, All / Me / Agents, a grid by day, charts, a list and a chart by book,
    a *Calendar* tab with streaks and the daily goals (words written, minutes of editing; set in the user settings). Commands `get-book-statistics` and
    `get-statistics` (agents may use them). Plugins that ask a model about a book open `UsageContext`. The privacy side is done (*Clear statistics* and *Forget* for the user, a switch to turn recording off and a limit of months to keep per user and per instance, an administrator action to clear a user or everybody; `StatisticsPolicyService`). Not done: losing the name of a purged book in the rows; the per-book backup does not carry the statistics (the database
    backup does); compacting `activity_intervals` if the *All time* union gets slow; a goal per book; the price of the tokens (see 65).
30. ✅ **Undo for edits** — done in 1.6.0 as the *version history of a part* (`MessageRevision`, migration `V22`; *History (n)* in the part menu, desktop and
    phone): every text of a part is kept with who wrote it (model with reasoning, author, mass action, agent, extension, merge, restore), versions can be compared
    word by word, restored on top or rolled back to, named (a named version is never removed), trashed and deleted; the number kept per part is a setting of the
    book, the folder and the user (50 by default, ceiling set by an administrator); old versions are searchable and can travel in backups. (*Discard Changes*
    in the part menu still drops an edit that is not saved yet.) Not done: a plugin version of it, like `lorebookvcs` for lorebooks.
31. ✅ **Keyboard shortcuts** in the story editor, desktop layout only (no phone twin). `+` opens the new turn popover (cursor in the instructions), `Ctrl+Enter` generates, Esc closes it
    and the focus goes back to the story, `Ctrl+.` stops, `s` swipes, `r` regenerates, `e` edits the last part, `Ctrl+S`
    saves the edited part; a key without Ctrl/Alt/Meta fires only when no input has the focus, the shortcuts fire only in the
    visible story tab with no dialog above it, the round button and the generate button show the key in their tooltip. The
    user changes the keys in *Settings → Keyboard shortcuts* (`KeyBindingsEditor`: table, record, reset, clear, warnings for
    duplicates, browser keys and Alt+letter; `UserSetting.keyBindings`), plugins register their actions with
    `ShortcutRegistry` (`ui.shortcuts`). The first defaults were tried in real browsers; also bound: the command bar (`/`), the search of the branch
    (`Ctrl+Shift+F`), the search and replace window (`Ctrl+Shift+H`), *Annotate selection* (`a`) and the next / previous tab (`Alt+PageDown` / `Alt+PageUp`), and the menus of the story (settings, part, text) show the
    keys, built from the `StoryMenuRegistry` where every item is a shortcut action. Done: trying those six keys in Chrome, Firefox and Safari (`Ctrl+Shift+F`, `Ctrl+Shift+H`, `Alt+PageDown`, and the `a` over a text
    selection are the ones to check); the phone layout needs none.
32. ✅ **Mobile layout** — below 768 px (decided once, at page load) the app uses `PhoneWorkspace`: a drawer instead of
    the tab bar and phone twins of the parts (`workspace/phone/parts`) and of the book window
    (`PhoneManuscriptDialog`, tabs in `dialogs/phone/manuscript`), documented in `manual/user/phone.md`. Not done: the
    layout does not switch on resize/rotation without a reload; the lorebook editor is reduced (entry content only);
    *Resources* and the provider/protocol dialogs are the desktop ones; no admin pages on a phone; an extension must
    register its decorators for the phone twins too (`PhoneManuscriptStoryPart`, see `plugins/extendable.md`).
    The story twins share their helpers in `ui.dialogs.story` (generation listener, cards registry, new turn form,
    backup...); the other twins (tree, info, prompt, backup, lorebook parts) still duplicate the desktop classes: move
    shared code out when either is touched next.
33. ✅ **Theming** — light/dark toggle per user (`ThemeSwitch` next to the language selector, `UserSetting.themeMode`, Vaadin
    `Page.setColorScheme`). Font and size of the text are settings of the text styles (74, the *Styles* tab of the settings).
    Open pages of the user's other sessions change on reload only.
34. **Import from other tools** — NovelAI/KoboldAI stories still to do. 🧩
    - ✅ SillyTavern chats → book (*Import from SillyTavern* in the book list, `SillyTavernImportService`, `utils.SillyTavernChats`):
      several `.jsonl` files are joined into one tree by their common beginning (branches, checkpoints), swipes become sibling
      parts, the checkbox merges a user message and the answer after it into one part (instructions + text).
      Group chats (same `.jsonl` format) import, but a part does not keep who spoke (the converter plugin does show the names).
      Not done: appending to an existing book, SillyTavern's other chat formats (Kobold, CAI, Risu, Agnai, Ooba), the character card and the lorebook of the chat, importing the `extra`
      data of other SillyTavern extensions.
    - ✅ **SillyTavern Converter** plugin (`marginalia/plugins/sillytavern-converter`): a chat kept with the book to rewrite by hand,
      checkboxes for what was gone through, and turn details prepared by the model for a range (copied into the new turn form
      with a click). Works on a phone since 1.6.0 (a tab in the story drawer, the range chosen with two taps). Not done: editing the turn details in the tab, the converter wand as a command for the
      command bar and agents, running the wand on a long chat in chunks automatically, an automated test of the tab (only the
      logic has unit tests, the UI was checked by hand).
35. **Image generation / illustrations** for scenes. 🧩 ✅ Partly: the `image-generator` plugin makes an image for a part (the model writes the prompt, ComfyUI and OpenAI images API, hooks around the images for a single GPU, reroll, accept as an image of the part; not done there: a generic HTTP template backend for other hosted services, manga tags as the prompt source; the gate that shares one GPU between users is shared by name across extensions (`SharedGate`, `GpuGate.forBackend`), so the Image Generator and the Audiobook on one GPU wait for each other; the address guard resolves the host twice, protected only by the JVM's lookup cache). Attaching images by hand is done, see
    *Images* in the part menu; agents can look at images (`view_image`). Not done: sending the images of the story to vision models in a
    generation, and showing them to the readers of a
    published book in the Viewer (the Viewer deliberately shows them to the owner only). Files of deleted
    resources and of replaced content stay in the data folder until the administrator removes them in *Admin → Resource Files*
    (garbage collection: scan, ZIP download, delete; done). 🧩
36. **Text-to-speech read-aloud** in the Viewer. 🧩 ✅ Partly: the `tts-reader` plugin reads with the browser's speech synthesis (play / pause / stop, voice, speed and pitch in the browser). Missing: a server side engine (an OpenAI-compatible `/audio/speech`, Kokoro, Piper) with cached audio, highlighting the sentence that is read. The server side one with several voices is the `audiobook` plugin (Chatterbox through a TTS server, cast, studio, player, export; sound effects and other engines not done, see its `TODO.md`).
37. **Health and metrics endpoint.** ✅ `GET /health` (`HealthServlet`, no login): 200 when the context runs and the database
    answers, else 503; the Dockerfile `HEALTHCHECK` uses it. ✅ Tokens per provider and user are counted since 1.2.0 (`Usage`,
    Inference Providers tab and *Usage per user* in the administration). Tokens per book and day are counted
    since 1.6.0 (the *Statistics* windows, 29). Missing: other metrics (requests per time, a Prometheus endpoint).
38. ✅ **Configuration via environment variables** — `MARGINALIA_DATA`, `MARGINALIA_DEFAULT_LANGUAGE`,
    `MARGINALIA_ALLOW_PERSISTENT_LOGIN`, `MARGINALIA_PERSISTENT_LOGIN_TTL`, `MARGINALIA_TRUSTED_PROXIES` (or the same as
    `-Dmarginalia.*`), over `configuration.properties`; documented in the Docker server page and `architecture.md`. Not done:
    the other `-D` options and the extensions folder (`MARGINALIA_EXTENSIONS` only exists in `install-plugins.sh`).
38a. ✅ **Folders for books** (desktop, phone and the Viewer list). Nested folders with their own description, tags, language and the
    text settings of a book (master template, POV, tense, style, prompts); a book resolves each setting through its own value, the
    nearest folder above it, the user settings and the built-in default. Backups carry the folders of a book and what it inherits
    (optional in the export), agents write with the settings of the folders of their book, *Mass changes* of books (model / protocol).
38b. ✅ **Beta Readers** (plugin `beta-readers`, 🧩). Persona chats about the book kept with it: one persona or a group, mediums,
    scene, spoiler limit and start part, summaries, regenerate / edit / delete, personas joining and leaving, personas written by the
    model, inherited settings for prompts / model / protocol (38a). Desktop sidebar tab and the phone drawer.

---

## P4 — Ideas (niche, unplanned)

Not committed work: things that fit the architecture and would set Marginalia apart from a generic chat front end.
Most are 🧩 plugin-sized; the ones that need a core hook say so.

### Long-form continuity

39. 🧩 **Plot-thread ledger ("Chekhov's gun" tracker).** A per-book list of open promises (a locked door, a debt, an
    unanswered letter) with the part that opened it. Threads untouched for N parts are injected into the prompt as a
    reminder; closing one is a button or a side-query verdict ("did this part resolve thread X?"). Stored in the book's
    `attributes`, shown next to the story tree.
40. 🧩 **Story state panel (in-world clock, place, inventory).** `setvar` already keeps local variables per part. Add a
    structured, editable panel over them (date/time, location, who is present, injuries, inventory) that a side query
    updates after each part, plus a timeline view across the branch. Catches "it was night, now it is noon" and items
    that vanish.
    ✅ Mostly: the **State Tracker** plugin (1.9.0) keeps what the characters wear, carry and hold, injuries and mood, proposed by the
    model after each part, and its **story clock** follows the time of the story. Open: the place and who is present as state, and
    the timeline view (106).
41. ✅ **Continuity checker.** Done by the annotations (54): *Annotate with AI* (menu of a part), the batch over a range of parts and
    `/generate-annotation` check a part against the story around it, the lore and the existing notes with an instruction like
    "flag continuity errors", and the findings are notes, not edits (*Redraft* then fixes the accepted ones). Since 1.5.0 the
    *Automatic annotation* item of the tools menu (`AutoAnnotateDialog`, `AutoAnnotate`) does it after every completed generation, per
    book: the model (none is the one of the book), the instructions, on / off, adding the notes without asking, redrafting the part to
    address them and applying that redraft without asking; the windows open and start by themselves, closing one ends the run. The
    check is a separate request, so it evicts the prompt cache only when it shares a server slot with the generation (local llama.cpp
    with one slot): choose another model for it. Not done: a continuity preset for the instructions (free text now), a run after a
    generation made by a command or an agent, a check of the windows on a phone. Not verified: whether the annotate context includes
    the summaries.
42. ✅ **Time-scoped lorebook entries.** Done: a range of parts per entry (*From message* / *To message*, the numbers of the outline,
    both included; `Reason.OUT_OF_RANGE`) and, for anything else that depends on the turn or the story so far, the **condition** of an
    entry (a template that has to give a true value, `activationCondition`, `CONDITION_FALSE` / `CONDITION_ERROR`; it reads the POV, the
    present characters, the instructions and the variables, so "the secret is public after the reveal" is a variable set by the reveal
    part and read by `{{getvar::revealed}}`). Not done: variants of one entry per story phase (use several entries with ranges or conditions).
43. ✅ **Knowledge-aware lore ("who knows this").** Done without a core change to the activation: the **Knowledge Tracker** plugin puts
    what each tracked character knows and does not know into the prompt (closed world), and an entry can be gated by the POV or the
    present characters with a condition, e.g. `{{eval::povCharacter == "Fiora" or presentCharacters has "Fiora"}}` (the `{{eval}}` macro,
    comparisons `== != ~= contains has`, `and` / `or` / `not`). Not done: a list of knowers on the entry itself (the condition is the
    place for it) and the separators of the characters set per book, which the Knowledge Tracker reads (`has` splits at `,` `;` and line breaks).
44. ✅ Partly: **Beat sheet / outline mode.** Done in core by the **Planner** tab of the story editor (`PlannerService`, `PlannedScene`, stored
    in the book's `plan` attribute, so backups and copies carry it): the scenes the author plans, reorderable, each with the turn details
    (scene setting, POV, present characters, instructions) and a *written* flag; a click puts a scene into the new turn form. A scene can be
    inserted between two, two scenes merged in a form (`MergeTurnsDialog`), and the parts of the current branch imported as scenes. Commands
    `/get-planned-scenes`, `/add-planned-scene`, `/update-planned-scene`, `/set-planned-scene-done`, `/move-planned-scene` and
    `/delete-planned-scene` let agents, the command bar and the plot wizard of the Arc Outline plugin use it; on the phone it is in the
    drawer. Not done: the flag is ticked by hand ("nothing checks it for you"), the next open scene is not fed to a turn by itself, no side
    query ticks a scene off when the generated part covered it or flags drift, and the planner command is not `availableInMacros`, so a
    template cannot pull the next open scene yet.

### Prose quality

45. ✅ **Repetition and cliché radar.** Done by the annotations (54, like 41) instead of a detector: *Annotate with AI*, the batch over a range
    and the *Automatic annotation* after every completed generation (`AutoAnnotate`) take an instruction such as "flag repeated phrases and
    clichés (shivers down her spine, a mix of X and Y)" and a list of your own offenders can be written into it; the findings are wavy-underlined
    notes in the editor, and *Redraft* (also automatic) rewrites the part to address the accepted ones. Not done, deliberately left to the model:
    a deterministic n-gram detector across the last N parts, a stored per-book / per-user blacklist, and an "avoid" block put into the next
    prompt (`RepeatDetector` is only for agents that loop).
46. 🧩 **Swipe feedback loop.** Record why a swipe was rejected (one-click tags: too long, out of character, purple,
    repeats) and which one was kept. The tags build the "avoid" block of the next prompt, and the accept rate per
    protocol/template/model (sampler values are on the protocol) answers "is this prompt actually better".
47. 🧩 **Style fingerprint.** Compute simple metrics for the passages the author wrote or edited (sentence length,
    dialogue ratio, adverb density, paragraph length) and compare them with the generated parts; show the drift and
    offer to draft the book's *Style* text from the author's own writing.
48. ✅ **Inline rewrite.** Select a passage in a part and give an instruction (shorter, darker, show don't tell);
    the answer is a diff to accept or reject. Done in 1.5.0 as *Redraft selection* in the right click menu of the text
    (`RedraftService.Passage`, `RedraftDialog`): the model gets the whole part with the passage marked plus the story and
    lore around it (not only the paragraph), writes the replacement alone, and the notes whose passage overlaps the
    selection can be given to it. Not done: the `/redraft-part` command and the agent tools take no passage, and the
    menu ☰ of the part does not offer it (it loses the selection). The right click menu was verified in real browsers.
49. ✅ **Authorship provenance.** Done (1.7.0): which words of a part a model wrote and which the author did is worked out from the version history
    (`MessageRevisionService.authorship`, the versions are laid over each other like a merge, `AuthorshipTracker`), not from a flag: `ChatMessage.edited`
    is gone (V27). Used by *Highlight Generated Text* (desktop and phone), the ratio of the active branch in the Info tab (**Calculate**) and the
    check box *Include authorship statement* of the export (a template, ends the file with the words written / generated and the models). Not done: colouring
    the generated text in the exported file, the ratio of the whole book (all branches) and per chapter, a stored (cached) result for very long books.

### Story tree and editing

50. **Branch tools.** Diff two leaves (shared prefix collapsed, divergent tails side by side), colour/label/bookmark
    branches, mark one path as canon, collapse abandoned swipes, and "prune dead branches" (soft-delete a subtree after
    a preview of what the trash will contain). Fits next to the `TreantTree` tree view.
51. **Rewrite from here.** Place the cursor inside a part, cut the rest and continue as a new turn from that point;
    the cut tail stays as a sibling branch. A cheaper cousin of item 15 that does not need joining logic.
52. **Side-by-side model comparison.** Fan the same turn out to 2-3 providers/protocols in parallel and show the
    results as swipes in columns; the pick is recorded (feeds 46). Needs the generation engine to run several children
    of one prompt without re-running the lorebook step.
53. ✅ Partly: **Autopilot batch.** Done by the agents (`manual/user/agents.md`): the *Drafter* preset writes the next turns with `/next` and
    `/swipe` unattended in a **working copy** of the book, with limits (rounds, token budget, context cap), loop detection, pause / resume,
    and a review of the changes before they are merged into the book (the unwanted ones are left out); the terminal events of 24 exist.
    Not done: it is a book copy and a review, not a new branch of the book; no judge ("the scene ended") and no word-count stop condition of
    its own; a plain "write N parts with these instructions" dialog without an agent.
54. ✅ **Annotations (notes anchored to a passage of a part).** Done in 1.5.0 (see the CHANGELOG), also the *margin notes* mode and the annotations
    of agents (review, sync, handles); open: aligning each margin note with the line of its passage (client-side layout, now the notes are stacked in text
    order), (*Annotate selection* has a shortcut, `a`). The marks, the popover, the right click menu, the margin and the selection were verified in
    real browsers (the scripts of `JavascriptLibrary` are not unit tested). Notes for the author ("weak scene", "timeline wrong",
    "revisit"), like comments in Word, plus findings of AI and agents. Core feature (anchoring, backups and the editor
    need hooks); checkers stay plugins (41 posts its findings as annotations, 48 can read them). Decided design:
    - **Entity** `Annotation` (a real table + Flyway migration, the sidebar queries by book / status / part): part,
      `start`, `end` (offsets in the *source* text of `ChatMessage.response`), the quoted text and a little context
      before and after, text, status (open / resolved / dismissed / orphaned), source (author, AI, agent, plugin),
      type/colour, and a *send to prompt* flag (off by default, annotations are author-facing). Owned, soft deleted,
      `@CleanupReference(OWNED_BY)` the part, in backups and exports. Overlapping annotations are separate rows.
    - **Anchoring, not inline markers.** The text stays clean (markers in the stored text would leak into prompts,
      summaries, exports, search and plugins). On every save of a part the offsets are shifted through a diff of the old
      and the new text, like Word's range markers: an edit inside the range grows or shrinks it, before it moves it,
      text typed exactly at a boundary lands outside, a range that is deleted completely becomes `orphaned` (kept, the
      author can re-attach or dismiss it). After a wholesale replace (the diff means nothing) the quote is searched
      with its context, fuzzy; no match = orphaned. The same quote finder serves the AI annotate (below).
    - **Where the re-anchoring goes** (the code was read, not changed). `ChatMessageServiceImpl.storeResponse` is the
      choke point of the author's edits (`updateResponse`, the redraft dialog, `PartEditCommands`, `RedraftCommands`,
      the agent merge all end there). Not through it, to handle each: `mergeIntoPrevious` (sets the response itself: the
      annotations of the later part move to the earlier one, offsets + length of the earlier text + the join),
      `AgentMergeServiceImpl` (`message.setResponse` next to its own `storeResponse`), the search-and-replace service
      over a book (`EntityTextSearch` writes `@Fulltextable` fields; verify whether it calls `storeResponse`), a
      regeneration of the part (`restartStreaming` clears the text, then the stream fills it: the quote search after
      the generation), and `branch()` (copies the part: copy the annotations; a swipe is a new text, no copy). Put the
      shifting in one place (an `AnnotationAnchors` helper called from `storeResponse`) and cover every path above with
      a test. `utils.TextDiff` is sentence-level and has no offsets, no use for this; `GeneratedTextHighlighter`
      already has an offset-preserving word tokenizer + LCS (`matchGenerated`): extract that into a utility that maps an
      old offset to the new one, and share it.
    - **Showing them.** The part is a `Markdown` component fed a markdown *source* string that is pre-processed with
      inline `<mark class>` (generated-text diff in `GeneratedTextHighlighter`, search hits in `StoryBranchSearch.mark`),
      so source offsets fit the rendering. The three layers cannot be chained (annotation offsets would be shifted by
      the HTML of the earlier layer, and the generated-text diff would see the tags): collect all ranges in raw offsets
      and emit once (a small `MarkupInserter`, with the per-line wrapping and the markdown line-prefix rule of
      `GeneratedTextHighlighter.appendRun`). Spike first: whether the `Markdown` sanitizer keeps `data-*` attributes
      (else a class per annotation) and a click on a mark (script in `JavascriptLibrary`, an event to the server, like
      `fireChipClickEvent`). A gutter badge with the count per part, a side panel listing the open annotations of the
      book (click = jump to the part), and *Annotate selection*.
    - **Display modes.** Default: the text keeps its full width, the annotated range is only marked and the note
      opens in a **popover** on click (tap on the phone). The mark is a wavy underline (a block would clash with the
      background of the generated-text `<mark>`; a block is only the hover / active state), coloured by type or source;
      overlapping ranges differ in colour or thickness. Resolved annotations leave the text and stay in the panel
      (a *show resolved* switch), orphaned and part-level ones have no range: the badge and the panel only. A click on an overlap lists every annotation that covers the
      point. Optional: **notes in the left margin**, next to the text, switched like the text style
      (`Manuscript.partStyle` puts the `part-style-<id>` class on `mainLayout` in `applyBookStyles`, see item 74):
      a toggle in the story settings menu that picks a class; decide whether it is per book (like the style) or per
      user (it is a reading preference, closer to the theme switch). The phone has no room for a margin: popover only.
      Both modes show the same `AnnotationView` component (text, source, status, resolve / edit / delete, *send to
      prompt*, *redraft with this*), which the side panel lists too. Notes: the marks are HTML inside the `Markdown`
      content, not Vaadin components, and a `Popover` needs a component as its target: one popover per card whose
      target is a small anchor element moved to the rectangle of the clicked mark (`JavascriptLibrary.getPositionAndSize`
      is the precedent) - part of the spike. The margin is a real layout change, not only CSS: first version a column
      per card with the notes of the part in text order, hovering a note or its mark lights up the other; aligning each
      note with the line of its mark (client-side layout, stacked down on overlaps, redone on resize and re-render) later.
      A count badge in the header bar of each card shows in both modes and takes no width from the text.
    - **Creating from a selection.** In the editor (`TextArea`) `selectionStart/End` are exact source offsets. In the
      rendered view the selection is rendered text: send the selected text and the text around it from the DOM and find
      it in the source with the quote finder (ambiguous = ask to select more or use the editor). The desktop story tab
      (`ManuscriptStoryPart`) and the phone one (`PhoneManuscriptStoryPart`) each have their own card: both, with the
      `@PublicAPI` annotations (`PublicAPISignatureTest`).
    - **Commands.** A suite `annotation-create / -list / -update / -resolve / -delete` in
      `commands/manuscript/write` (and a read one): the command bar, agents (tools by the `@Command` metadata) and plugins
      get the API for free. They save directly, no review (the caller is the reviewer; an agent can annotate a whole book
      alone, an alternative to `report`).
    - **AI annotate** (`AnnotateService`, shaped like `RedraftService`). Input: the part, an instruction ("flag
      continuity errors", "weak dialogue", "contradicts the lore"), optionally an AI and a protocol (`GenerationOptions`,
      as redraft); the context is the one of the redraft (story before, summaries, story after, lore) and an
      `annotatePrompt` template with the usual fallback (book, Settings → Templates, built-in). Own default AI +
      protocol in the user's settings (annotating is analysis, usually not the prose model), overridable per run.
      Nothing is stored: the proposals go to a **review list** (accept / reject each) and only the accepted ones are
      saved (UI only). The model never gives offsets (it cannot count): it *quotes* the passage, and the quote finder
      anchors it; a quote that is not found becomes a part-level annotation marked *could not locate*, not dropped.
      Output modes, chosen per call: (1) structured, `InferenceService.infer(..., Class<T>)` with a schema and
      `SchemaCheck` when the AI supports it; (2) delimited text (`> quoted passage` + the note) with a lenient parser for
      prose models; (3) two-stage: the prose model writes a free critique, a second (cheaper) AI + protocol extracts the
      annotations. Default: (1) when the AI supports it, else (2). One retry on a parse or schema failure, then the raw
      answer is shown so the work is not lost. Scope: one part; a branch-wide run is a loop (the plugins).
    - **Redraft link.** A `{{annotations}}` variable (the open annotations of the part: quote + note) in the redraft
      prompt, so *redraft to address the open annotations* is one step; resolved on accept.
    - **Build order:** (1) entity, migration, service, backup/export, re-anchoring + tests (the risky part); (2) the
      command suite; (3) UI: highlight, gutter, panel, create from selection (after the spike); (4) `AnnotateService`,
      prompt, default AI setting, review dialog; (5) redraft variable, localization EN/JP/ZH, manual (user + developer),
      CHANGELOG.
    - **Depends on item 55** (the story as a dock tab): the annotation panel is then one more dock tab the user places
      beside the story, which may make the margin mode unnecessary. Do 55 first.
55. ✅ **The story as a tab of the dock (free layout of the desktop story editor).** Done in 1.5.0 (see the CHANGELOG);
    the per-user default layout below is done too (1.6.0: *Save layout as my default*, *Restore default layout*). Today `ManuscriptStoryPart` has a
    fixed `SplitLayout`: the `TabDock` (`leftBar`) on the left (20 %, `$desktopManuscriptStoryPartSplitPosition`) and the
    story pane (card `ScrollPanel` + bottom controls) on the right, the one thing the user cannot move. Make the story
    pane a tab of the dock, so the whole screen is the user's layout (story in the middle with the outline and the
    lore around it, story above a lorebook, a narrow story on a wide monitor), one layout model and one stored config.
    - **Tab.** Id `story` (a constant like `CHAPTERS_TAB` / `LOREBOOK_TAB`), content = the whole pane (`centerLayout`:
      the cards *and* the bottom controls: menu bar, command bar and its result, the action button; the new-turn popover
      follows its button). It cannot be closed or lost; the layout code always puts it somewhere. A story alone in its
      column keeps a thin tab strip (the drag handle), one row of height, for consistency with the other tabs.
    - **Migration.** `TabDock.setLayout` puts a tab the layout does not know into the first sheet, which would stack
      the story behind the outline of every existing book. On load, a stored layout without `story` is turned into
      the old arrangement: its columns scaled to the old splitter share (`SPLIT_POSITION_ATTRIBUTE`, default 20 %), plus
      a story column with the rest; then the split-position attribute is no longer written (read once, removed with the
      next save). `TabDockTest.storyPartKeepsTheSplitPositionInTheManuscript` is rewritten for this. A book with no
      stored layout gets the default layout: the old arrangement (outline and lorebook sheets 20 %, story 80 %).
    - **Restore default layout.** A menu item in the options (cogs) menu of the story editor (`createCogsMenuItem`,
      desktop only) resets the dock to the default layout after a confirmation. It resets the layout only: the
      selected tabs, the contents and the plugin tabs stay (those are placed by the same rule as a new tab).
    - **Layout per user (optional, can come after the first version).** The layout is stored per book, and once it is
      the whole screen, rearranging it for every new book is tedious: a per-user default layout (a user setting) used
      for books that have none, with *Use this layout for all books* in the options menu. *Restore default layout*
      then restores that default (and the built-in one when there is none).
    - **Careful about.** (1) A story tab stacked behind another tab is `display:none` and measures as zero: the lazy
      loader (`StoryLazyLoader`), the stay-at-bottom logic while streaming (`scrollToBottomIfAtBottom`), `watchEdge`,
      `rememberReaderPosition` and the scroll-to-part code assume a visible, measurable panel; test a generation that
      streams into a hidden story and the return to it. (2) The things attached to `mainLayout` move to the new root:
      the shortcut events (`installShortcuts`, `fireShortcutEvents`), the `part-style-<id>` class
      (`applyBookStyles`, `PartStyleApplier`) and the `lang` attribute (`applyLanguage`). (3) Plugins (`character-tracker`, `arc-outline`,
      ...) read the field `leftBar` by reflection and add their tabs to it: keep the field name (`@PublicAPI` does not
      cover field names) or rename it together with the plugins. (4) A minimum width for the story cell, so a splitter
      cannot squeeze it to nothing. (5) `@PublicAPI` of the changed `ManuscriptStoryPart` / `TabDock` methods
      (`PublicAPISignatureTest`), the user manual page of the story editor and `manual/developer/ui.md` (the `TabDock`
      section), CHANGELOG (*Changed*: the layout of the story editor, with the migration). The phone editor
      (`TabDock(false)`) is not touched.

### Lorebooks and retrieval

56. **Semantic lore activation.** Keyword/tag activation misses paraphrases. Embed entries (and, optionally, older
    story parts that fell out of context and have no summary) through an OpenAI-compatible `/embeddings` endpoint and
    activate by similarity next to the existing modes; show the score in the activation preview (20). Storage: a blob
    column or `sqlite-vec`; re-embed on change (hash of the content, like the meta summaries).
57. ✅ **Lore usage report.** Done in 1.7.0: *Lore Usage* in the settings menu of the story (the report of the book over the active branch or all branches and a range of part numbers, with a status filter) and in the *Inspect* part menu (the entries of one part); the generation records the used entries with the prompt of the part (`MessagePrompt.loreUsage`, migration V24). Not done: a command for agents, a link from a row to the entry, why an entry that never fires does not (the activation preview answers that), the tokens of the instruction block. Original idea: Per entry: how often it fired in this book, last activation, tokens it cost, and the entries
    that never fire or always fire (dead weight). Needs the skip reasons from 24. Turns lorebook pruning from guesswork
    into a list.
58. 🧩 **Lore suggestions from the story.** Scan the branch for proper nouns and recurring noun phrases with no entry and
    propose stubs; a click hands one to the Lore Generator. Also the reverse: entries whose name never appears in the
    book.
59. 🧩 **Relationship graph.** Draw the lorebook as a graph (entries as nodes, mentions/links as edges, tag colours) to
    see orphans and hubs; clicking opens the entry. The widget exists (`GraphView`, Cytoscape, used by the relationship map of the
    Character Tracker); the lorebook graph itself is not made.
60. 🧩 **Markdown vault mirror.** Two-way sync of a lorebook (and optionally chapters) with a folder of Markdown files with
    front matter (name, tags, mode), so it can live in Obsidian or git. Complements `lorebookvcs`, which versions inside
    the database. The one-way part exists: the Obsidian vault export (67); the two-way sync is not done.
102. **Lorebook editor (full-screen, tabbed; desktop only).** The entries are edited in the expanding rows of the
     `LorebookView` grid (`createEntryDetailLayout`: a 160 px content area, the activation settings, the condition, the
     note), cramped for a long entry and one entry at a time. **First version done (2026-11-12, tried in a browser 2026-11-13):**
     `TabDock` closable tabs (`setClosable`, `close`, `setOnClose`, `setCaption`, `getCurrentId`), `LorebookEditorDialog`
     (list tab, entry tabs, Open / Open in new tab / Delete, header tokens and search and replace), `LorebookEntryEditor`,
     the `MarkdownEditor` wrapper (4.1.2, our toolbar, debounced value), `LorebookTokens` shared with the view, the
     **Full-screen editor** button of `LorebookView`, the layout and the open entries kept in the lorebook
     (`$lorebookEditor`), *Open in the full-screen editor* on the rows of the view, mass edit / tag entries / activation preview
     (also per entry, `focus`) from the editor, opening it from the book's *Lorebook* tab (the same view) with the book for the Lore Generator, the
     Lore Generator and Lorebook VCS hooks, per-field saves with a content/note conflict that asks, read only during an agent run,
     open tabs and the list reloaded at once on changes of agents and other windows (`LoreChanges`, after the commit, pushed),
     the expand buttons of the story's `LorebookPreview` (desktop; opened without origin, so the Lore Generator there has no book),
     a dense window (`compact-sizes`: the list without tags and filter columns, icon tools, settings in two wrapping rows),
     the mode of the Markdown editor kept per tab, a new tab placed right of the list or beside the tab used last
     (`TabDock.place`), a reload that updates the fields in place instead of building the tab again.
     Then: the entries of the sub lorebooks in the list (*Include sub lorebooks*, *Add Entry* into a picked lorebook), the
     toolbar tooltips localized (`MarkdownEditor.localize`), the story's book handed to the editor for the Lore Generator.
     Then (2026-11-13): jumping between entries (`LoreMentions`: Ctrl/Cmd+click in the content or the preview, *Mentioned in* in
     the footer); images in entries (`LoreImages`, `![caption](resource:<uuid>)`: paste, drop and the image button of
     `MarkdownEditor`, the preview, *Send lore images* and *Images in the system message* per AI, the lore block's images in an
     answered user message after the system prompt, copied with clones, shared copies, lorebook files and book backups).
     Then (2026-11-28): the images in the generation budget, the Token Usage and the lore usage report (`ImageTokenizer`, `TokenizerService.countImageTokens`, online in the anthropic and google-genai plugins). the same estimate of the images in the lorebook editor, the lorebook view and the activation preview (`LorebookTokens`). Not done yet: screenshots for the manual (before the release). A full-screen dialog, opened from the *Lorebook* view of the
     workspace and from the book's *Lorebook* tab (`ManuscriptLorebookPart`); the phone keeps `PhoneLorebookView`.
     - **Dock:** a detachable `TabDock` (like the story editor's). One fixed tab (not closable, not minimizable) with the
       list of entries: text only (name, enabled, order, tags, filter; the search, `LorebookEntryFilter` and sub
       lorebooks of the view), per row *Open*, *Open in new tab* and *Delete*, and *New entry* above the list. *Open*
       (also a double-click) **reuses the last opened entry tab** (shows the entry there; a new tab only when none is
       open), *Open in new tab* (also a middle-click/Ctrl+click if the grid can tell) adds a tab, so any number of entries
       can be open, **each at most once**: opening an entry that already has a tab selects that tab (*Delete* closes it).
       *New entry* follows *Open* (the reused tab). "Last opened" is the tab most recently opened or selected by the user,
       kept with the open tabs. The tabs can be moved and split side by side or stacked like in the story editor.
       Needs in `TabDock`: **closable tabs**
       per tab, next to the existing per-tab `setMinimizable` (`setClosable(id, true)`: an ✕ instead of the minimize
       button; closing removes the tab and its content and drops its place from the layout, unlike a minimized one;
       an `onClose(id)` callback so the editor updates its open entries), so the editor makes the entry tabs closable and
       nothing minimizable and the bar of minimized tabs never shows (it is hidden while empty); and a tab caption that
       follows a rename. The dock layout and the open entries are kept per lorebook (user setting, like
       `StoryDockLayout`), so the editor reopens as it was left.
     - **Dialog header:** the lorebook, its token total as in the *Lorebook* view (the enabled entries, and the
       *Count with subbooks* button and its total, `updateLorebookTokens`/`countTokensWithSubbooks`), updated when an
       entry's content or *Enabled* changes; move that counting out of `LorebookView` into one helper both use, so the
       numbers agree. *Search and replace* (`LorebookSearchReplaceDialog`, whose `onReplaced` the grid
       already uses to refresh) reloading the list and every open entry tab after a replace.
     - **Entry tab**, top to bottom: a header row with the name, *Enabled* and the order (`ordinal`); a details panel
       (`Details`, expanded by default) with the rest of the settings of today's row (filtering mode and filter,
       insertion mode, tags and negative tags, activation context and parts, range from/to, recursion flags, summaries,
       the condition); then the content and the note side by side, filling the rest of the height, the note hidden
       until a *Show note* checkbox shows it (the content takes the full width then); and a footer with the entry's
       token estimate (`~N tokens`, `tokenizerService.countTokensApprox` of the content), updated as the content is
       saved.
     - **Saving is immediate**, like the grid rows (`saveEntry` on every change, `validatePayload` on the content): no
       Save button, so no Ctrl+Enter question. To check: the content editor sends its value on a debounce, not per
       keystroke; the entry open in the dialog and in the workspace grid (or by two users): last write wins, and the
       other view should at least refresh when it is shown again; the agent lock (`showLocked`) covers the dialog too.
     - **Lore Generator** (plugin `lore-generator`): today it decorates `LorebookView.create` and adds a column with the
       wand to the grid (`addGenerateColumn`). In the editor: the wand on the list tab (a new entry) and in the header of
       an entry tab (rewrite/extend this entry); the dialog gets `@Extendable` hooks for both and the plugin registers
       them, the generated text lands in the open tab.
     - ✅ **Images in entries:** upload or paste an image into the content; it is stored as a `Resource` (`ResourceService`,
       `objectId`/`clazz` = the entry) and referenced in the content (a Markdown image with a resource link, shown in the
       preview). In a generation the text goes into the prompt without the image markup, and the images (`LLMAttachment`,
       scaled by `ImageFiles.prepare`) go to the message where the entry's text lands: `BEFORE_USER_PROMPT` and a lore
       block rendered into the user message → that user message; a lore block in the system prompt → the system side.
       Catch: the system side cannot carry images. The OpenAI API takes text parts only in a system message, Anthropic's
       `system` is text only, and our `buildParams` sends a system message's `getContent()` alone and silently drops its
       attachments. So "system" means an extra user message right after the system prompt (images only, maybe a
       one-line caption naming the entries), and that has to be decided once for all providers (`LLMChatMessage` stays the
       one place, the plugins `anthropic` and `google-genai` map it the same).
       Whether to send them is an **option**, not an AI capability: nothing filters images today, the Lore Generator and
       the agents send what the user attaches. Providers do not drop them quietly: a model without vision answers with an
       error (llama-server without `mmproj` refuses the request, the OpenAI API rejects it), so a turn would fail because
       of a lore entry. The option: *Send lore images* (per book or in the generation settings, off by default),
       and maybe a per-entry *send image* flag. Also: the images in the token count/budget, the activation preview and the
       lore usage report; the lorebook exports and backups (archive export, `.zip` backups, sharing a lorebook, cloning:
       the resources must travel; SillyTavern export drops them). Upload in the editor: paste, drop and an image button of
       our editor wrapper (below).
     - **The content editor:** our own thin wrapper of `@uiw/react-md-editor` (4.2.x, MIT; a `ReactAdapterComponent`
       plus one `.tsx`, the `nohighlight` build, `rehype-sanitize` in the preview). Spike of 2026-11-12 (source reading,
       nothing built yet) against **FlowingCode MarkdownEditor** 2.0.3 (`markdown-editor-addon`, the last release, 2025-12-01):
       its Java side has only content, placeholder and max length, the toolbar is the editor's default and cannot be
       changed (hiding a button by CSS, `data-name`, keeps its shortcut; only the React `commands`/`commandsFilter`
       drop both); the image button only types `![image](url)` (no upload); every keystroke is a server round trip and a
       value change (no debounce: with immediate saving one save per key); it always bundles `mermaid` 11.2.1; it pins
       the editor at 4.0.4; Tab indents instead of moving the focus; `getMaxLength()` throws when never set. What works:
       the light/dark sync (it watches `theme` on `<html>`, which `ColorScheme.Value.DARK` still writes), the sanitized
       preview leaves `{{macros}}` as text, React and `ReactAdapter` are in our frontend already. The wrapper:
       - commands: bold, italic, strikethrough, hr, headings, quote, inline code, code block, table, bullet, numbered
         and check list (plain Markdown, fine for the model), edit/split/preview modes, and our own image button; left
         out: link (Ctrl+L), image (Ctrl+K, markup only), comment (Ctrl+/; an HTML comment would reach the model), help (a
         link to GitHub), fullscreen (Ctrl+0, the dialog is full screen);
       - shortcuts are not hard-coded: each command carries its own `shortcuts` string and the editor builds the key
         map from the command list it gets, so the wrapper sets or clears them per command (`{...title1, shortcuts:
         undefined}`). They act only while the textarea has the focus and `preventDefault` the browser's key; `ctrlcmd`
         is Ctrl or Cmd; matching is loose (a command fires when all its keys are among those pressed: Ctrl+Shift+B is
         bold too). Drop the heading ones (Ctrl/Cmd+1-6 switch browser tabs), keep the rest; Ctrl+Enter is free;
       - `defaultTabEnable` (Tab moves the focus); the value sent after a pause in typing, not per key; no `mermaid`;
       - image upload: `onPaste`/`onDrop` of the textarea and our image button call one server method (the element's
         `$server`) that stores the `Resource` and gets the link inserted at the cursor, no `executeJs`.
       Still to check by building it: Vite 8, the bundle size, Lumo look in a dialog. Fallback: our `TextArea` at full
       height with the `Markdown` preview in a split. Using it for the other long text areas (book description, notes,
       prompt templates) is not decided.
     - **Lorebook VCS** (plugin `lorebookvcs`) binds to the editor like it does to the view: today it decorates
       `LorebookView.create` (the *Lorebook Revisions* panel of the toolbar: export/import of the history) and
       `createEntryDetailLayout` (the revision bar of an entry: `+`, `‹ ›`, `−`). In the editor the panel goes to the
       list tab (or the header) and the revision bar to the entry tab (above the details); switching a revision reloads
       that tab (the plugin's `refreshEntryRow` does it for the grid row). Also the undo of the editor: immediate save
       has none beyond the browser's, and a revision is the way back.
     - ✅ **Jump between entries:** Ctrl+click on the name of another entry in the content opens it (in the reused tab,
       Ctrl+Shift in a new one), and a *Mentioned in* list in the footer (the entries whose content names this one, what
       recursion would follow) with the same links.
     - **Test from the tab:** *Activation preview* on the entry tab (`LorebookActivationPreviewDialog` for this entry
       against a chosen book: why it does or does not fire, while the filter is being edited); *Mass edit* and *Tag
       entries* on the list tab (`LorebookMassEditDialog`, `MultiTagDialog`, refreshing the open tabs).
     - **Invalid template:** `validatePayload` flags broken Handlebars. Keep the immediate save and show the error in the
       footer, unless the grid blocks the save today (check, and do the same in both).
     - **Changes from elsewhere:** an agent (`/set-lore-entry-*`), the Lore Generator, search and replace, the mass edit
       or the workspace grid can change an open entry: the tab reloads (or says *changed elsewhere* while its editor has
       the focus), an entry deleted elsewhere closes its tab, and entries gone since the layout was stored are skipped
       when it is restored.
     - **Sub lorebooks:** the list can show the entries of the sub lorebooks; an entry tab of another lorebook names
       it in its caption or header, and *New entry* goes to the lorebook selected in the list.
     - **Open on an entry:** *Open in editor* on the rows of `LorebookView` (and later the pen of `LorebookPreview` in
       the story) opens the dialog with that entry in a tab.
     - `@Extendable` + `@PublicAPI` on the new classes.

### Prompt engineering

61. **Prompt dry run and diff.** Build the exact payload of the next turn without sending it, and diff it against the
    payload of any earlier part (what changed: which entries joined, which part was cut, which summary swapped).
    Groundwork exists (`PromptTokenBreakdown`, 24); this is the "why did the model suddenly forget X" tool. It should
    also show where the payload first differs from the previous turn's (providers and llama.cpp reuse the longest
    identical prefix) and why: the active lore set changed, the context window slid, a summary or a note changed.
    ✅ Partly (1.6.0): *Compare Prompt* in the part menu (`PromptComparisonDialog`, `PromptComparison`) diffs the stored prompt of a
    part with an earlier part or a swipe, marks the first differing message and says why (system message, story shifted, edited
    part, last message only). ✅ Partly (1.7.0): the **Prompt Inspector** plugin shows the final payload of a generation and asks before it is
    sent (*No* stops the generation, `GenerationControllerEvent.askQuestion`); it is not a dry run, the pipeline runs up to the request (a
    part is started and removed again; no request to a model is made). Open: the dry run (building the next payload without sending it), a word diff inside the message
    (now both texts are shown from the first difference), naming which block of the system message changed (lore / summaries /
    notes; the system message is one text), a `/compare-prompts` command, and the model, tools and sampler (not in the stored prompt).
62. ~~**Cache-friendly prompt ordering.**~~ Scratched, not planned. A prefix cache miss is inherent to lore chosen per
    turn: the set of active entries follows the instructions of the turn, and the sliding context window moves the start
    of the story as well. The ordering choice already exists per entry (`BEFORE_USER_PROMPT` puts the lore after the
    story and leaves the prefix alone, `IN_LORE_BLOCK` puts it in the system message); the diagnostic is part of 61.
63. **Template playground.** Render a template against a chosen part with the context variables listed, errors with
    line numbers, and macro autocomplete (the `DESC_MACRO_*` texts exist). Optional saved cases that run as tests
    when the template is edited.
64. **Per-turn sampler override.** Quick preset switch for one turn (dialogue: higher temperature; action: lower)
    without editing the protocol, remembered as a per-book list of named presets.
65. **Cost and budget ledger.** Partly done in 1.2.0: tokens per provider and user, and per-user limits (unlimited / token
    limit / not available, daily, weekly or monthly reset) on shared providers. Tokens per book and day are in the
    *Statistics* windows (29, since 1.6.0). Open: price per million tokens on the
    provider, tokens per book/month as money, a soft cap for the own providers that warns or blocks, and the cost of the current
    book in its info tab.

### Reading, publishing, exporting

66. **Serial publishing.** Drip-publish a book to the Viewer on a schedule (one chapter a day), an Atom feed per
    published book, and reading position per reader. Uses the cron setup of the scheduled backups.
67. ~~**Export targets.**~~ ✅ Done — HTML for AO3 (the chapter text between comments; no work skin), Markdown with front
    matter, a SillyTavern chat (`.jsonl`) and an Obsidian vault (ZIP, chapters and lore linked). Item 10 covers the
    missing pieces of the current exporters.
68. 🧩 **Translate a branch.** Translate the active branch into another language into a new book, with the lorebook
    names as a glossary so character and place names stay consistent. The book language is already a separate setting.
69. **Dictation in the turn editor.** The browser's speech recognition filling the instruction box (phone and
    desktop), the input side of item 36.

### Operations and integration

70. ✅ Partly: **Notifications when a generation ends.** Slow local models take minutes. Done: browser desktop notifications when a
    run ends (generation, annotate, redraft, impersonate, summaries, help assistant, plugin runs; *Notifications* tab of the settings,
    `NotificationService`, plugins register sources) and a webhook (ntfy, Gotify, Discord) for agents only (`AgentWebhookService`).
    Not done: the same webhook for generations and other runs, a tray notification in the desktop app (`DesktopLauncher`).
71. 🧩 **MCP server.** Expose lore search, summaries and the active branch read-only (write behind a per-user token) to
    other tools such as an editor agent or a coding assistant, without adding a REST API to the core.
72. **Off-site backup target.** Scheduled database backups can only stay in the data folder. Add an upload step (S3,
    WebDAV, or a post-backup shell hook) with optional encryption, and a restore-test button that opens the newest
    backup in a scratch database and reports row counts.

### Development

73. ~~**Test speed on other machines (the Mac).**~~ ✅ Measured 2026-10-21 on the Apple M4 (10 cores, 16 GB, JDK 26):
    2:20 min on one JVM, 1:27 min on the default 3 JVMs, 1.8 GB peak for the 3 JVMs, all 2,558 tests passed (so no test
    counts on an empty database or on the order of the classes there). The row is in `manual/developer/testing.md`.
    Still unmeasured: `-Dtest.forks=2` or `0.25C` on a laptop (not needed with 1.8 GB), caching the encoding that
    `JavaTokkitStrategy` loads for every test (about 8% of the samples of one profile) and the cost of a context rebuilt
    by `@DirtiesContext` in a warm JVM.

### Reading experience

74. ✅ **Text styles (fonts and looks of the parts) you can edit.** Done (see the CHANGELOG, *Unreleased*): the book style is
    code (`PartStyle`, `PartStyleOption`, built in `normal` and `book` in `PartStyleRegistry`), the styles and the default are
    kept in `StylesSetting` (`PartStyleService`), the **Styles** tab of the settings (`PartStyleEditor`, saved and discarded
    with the page) duplicates, deletes, sets the default and edits options and custom CSS with a live preview, and *Change
    Styles For Text* is a menu of the styles that stores the choice in the book (`Manuscript.partStyle`). Left over:
    - **A default per folder.** Folders already hand down language, template and prompts (`FolderService.findChain`); a
      style id could travel the same way (book, folders, user default, Normal), with *Inherit* shown in the menu.
    - **A published book carries the author's style.** The reader chooses among their own styles only (cookie
      `marginalia_reader_style`, see the CHANGELOG), the author's choice is never seen. If the author's look should be
      offered, it has to be a copy that the book publishes (not an id resolved through the author's setting).
    - **More options.** ✅ First-line indent, drop cap, word spacing, text width, background, link color, code font and
      heading size are done. Still open: a monospace dialogue font, a paragraph-gap-vs-indent switch, a colour picker
      (the Vaadin one is a paid component, so a small own widget or the browser's `<input type=color>`), a choice of
      fonts from the ones installed (or uploaded as a `Resource`, with `@font-face`).
    - **Export settings.** ✅ A default print style per format and the title page template per format are in **Settings → Exports**
      (`ExportSettings`, `ExportSettingsService`). Templates other than the title page (HTML `<head>` and metadata, the EPUB
      stylesheet and package file, the Word/PDF page setup) are not changeable yet; an exporter can already list them in
      `Exporter.getTemplates()`.
    - **Print style, the rest.** ✅ Done for HTML, EPUB, PDF and Word (the *Print style* choice of the export dialog, styles *for exports*
      with the looks of the formats as built-in ones).
      Missing there: drop caps, small capitals, the background and the custom CSS in PDF and Word; the page size, the
      margins and running heads as style options; fonts of the style embedded in PDF (only the Liberation families are).
    - **Share styles.** Export and import a style as JSON (the stored form is already a small JSON), and styles registered
      by extensions (`PartStyleRegistry.register`) such as a sepia or high-contrast set 🧩.
    - **Summaries, annotations and the history use the style too.** Only the parts of the story and the reader do now
      (`.chat-message-markdown` inside the element that carries the class); the summaries dialog and the history view show
      the plain look.

75. ✅ **Shorter menus.** Done (see the CHANGELOG, *Unreleased*): the registry (`StoryMenuRegistry`) has paths (`Whatever/Is`, groups made from
    the segments, `StoryMenuRegistry.group` for a translated text and an icon), positions (`MenuPosition`: first, last, index, before / after,
    resolved when the menu is built, `children` / `positionOf` to find a place) and separators (`separatorAfter`); the settings menu is
    grouped into Appearance, Analysis, Import & export, Cleanup and Layout, the menu of a part into Annotations, Summary, Inspect and
    Branch & merge. Left over:
    - ✅ **The header of the book list.** `ManuscriptPart` has *Search*, the *Manage* menu (Organise, Tag books, Statistics, and
      Mass changes below a line), the *Import* menu (from archive, from SillyTavern), *New folder* and *Add book*. The phone list
      (`PhoneManuscriptPart`) keeps its icon buttons (it has no Organise or Mass changes).
    - **Screenshots.** `history-part-menu.png`, `history-menu.png` and `story-settings-menu.png` show the menus before the grouping.
      Deliberately left for the pre-release screenshot update (the screenshots are retaken in one go before a release, then
      `tools/retype_build.sh`).
    - ✅ **A look in a browser.** The grouped menus, the lines, the nested *Change Styles For Text* and the *Manage* / *Import* menus of
      the book list were checked in Chrome, Firefox and Safari.
76. **Plugin data off the entity: a 1-N "resource" for the extended content.** Now a plugin keeps its data in `ExtendableEntity.attributes`, which is a part
    of the gzipped `extendedContent` column of the entity: every load of a `Manuscript` (lists, the workspace, each generation, each `find` of a command)
    reads and parses the data of every plugin, and saving one note rewrites the row that a generation writes too (`activeLeaf`). Idea: an entity that holds
    only `extendedContent` (+ `attributes`), keyed by owner type, owner uuid and a plugin key, mapped to any entity and loaded only when asked, one per
    plugin or per item (a page of the Story Notes). Before it can replace the attributes it has to be part of everything that now works because the data is
    inside the entity: backups and exports, copies of a book, the working copy an agent runs its commands on, soft delete and `@CleanupReference`, ownership,
    `@PublicAPI` for plugins and a Flyway migration. `StoryNotesService.read` / `update` are the only place the Story Notes touch the storage, so it can move
    there first. Measure before: the size of the plugin data of the biggest books and the time of a `Manuscript` load.

---

## Proposed 2026-11-10 (not reviewed by the author yet)

Suggestions added in one pass over this file, `EVALUATION.MD` and the code. Each was checked with a grep to be absent,
not with a full read; delete or renumber freely. The *Hardening* block is P1 by importance (it sits here only to keep the
numbers of the older items stable), the rest is P3/P4.

### Hardening and project health (P1; from `EVALUATION.MD` §6 and §11, none of it was tracked here)

77. ~~**Password hash cost.**~~ ✅ Done — 600,000 rounds, `pbkdf2-sha256$<rounds>$<salt>$<hash>`, upgrade at login (`UserServiceImpl`, `PasswordHashTest`, `UserCrudTest`). Original text: `UserServiceImpl.ITERATIONS` is 65,536 (PBKDF2-HMAC-SHA256); the current OWASP figure for this
    construction is 600,000. Store the count with the hash (a versioned format), verify old hashes with their own count and
    rehash at the next successful login. Test: an old hash still logs in and is upgraded. Mind the constant-work path for
    unknown users (it must cost the same as the new count) and the login time on a small server.
78. ~~**`secret.key` is created with the default permissions.**~~ ✅ Done (low priority in the end: a single-user desktop gains
    little) - the key is created mode 600 (`Configuration.createOwnerOnly`, `SecretKeyPermissionsTest`), a group/world
    readable existing one logs a warning. The data folder is left alone on purpose: in Docker it is a bind mount that the
    host user must open (backups). Original text: no `PosixFilePermission` anywhere in the core, so on a shared Linux host
    the key was world-readable under the usual umask.
79. ~~**One outbound address guard, resolved once.**~~ ✅ Done — `OutboundAddressGuard` (`domain.security`, plain JDK, plugins see it):
    one `isPrivate` for the webhook and `http-hooks` (the webhook's lacked the IPv4-in-IPv6 cases), and `publicOnly(HttpClient.Builder)`, a proxy selector
    that looks the host up once at the connection, refuses a private answer and for `http` connects to exactly that address (named as the proxy: the
    request line carries the URL, the `Host` header stays). `https` is connected directly; the certificate check stands for the second lookup. The
    webhook sends with it for users without local addresses, `Http.send` for every URI `UrlGuard.check(url, false)` passed. Tests:
    `security/OutboundAddressGuardTest` (rebinding with a lookup the test controls), `UrlGuardTest`. The `new Html(...)` audit found nothing open: the
    dialogs and the story tree escape, `HtmlText` (markup) is only used by `Notification`, which escapes unless told not to and no caller does; both
    say so in their Javadoc now. Not done: a URI built anew after the check (not equal to the one `UrlGuard.check` returned) is sent by the plain
    client, so a plugin must send what the guard returned.

80. ✅ **CI: dependency updates, vulnerability scan, coverage.** Done — `.github/dependabot.yml` (Maven from the root pom, grouped; Actions;
    the Docker base images; the npm of `screenshots/`), `.github/workflows/health.yml` (weekly and by hand: OWASP Dependency-Check `aggregate` over the
    application, libraries and plugins, the findings by severity in the summary, never failing; the `coverage` profile of `marginalia/pom.xml`,
    JaCoCo as a report only, the line and branch numbers in the summary). Not done: the repository secret `NVD_API_KEY` must be set by the owner (without
    it the first database download takes an hour or more); the first runs on GitHub are still to be watched (the scan has not run there yet).

81. ✅ **A smoke test for every plugin.** Done — `extensions/smoke/PluginSmokeTest` (only with `-Dmarginalia.plugins=<folder of JARs | plugins>`): the
    JARs on a real Felix framework inside the test context (`OsgiServiceImpl` made by the context), each must verify (`verifyExtension`: the decorators
    against the `@Extendable` methods, their arguments, locals, fields and returns), load, and unload without anything of the application still
    pointing into its class loader (`PluginLeakFinder`: the singletons, their statics, collections, maps, arrays). Run by the `plugins` job of
    `desktop.yml`. The plugins without their own tests are down to three (`chaptermarker`, `instructionexporter`, `tts-reader`); the smoke test
    covers their loading only.

82. **A few browser flows in CI.** The UI tests run on server-side components; everything in `JavascriptLibrary` (marks,
    selection, popovers, scroll, lazy loading) is checked by hand. The screenshot pipeline already drives the real app with
    Playwright and a fake model: reuse it for a handful of asserting flows (log in, generate with streaming, swipe, edit and
    save, annotate a selection, phone width) as a separate, slower workflow.
83. **Plugin API: a promise and a generated diff.** (The tool is done: `tools/plugin_api_diff.py <tag> [<tag>]`, see
    `extendable.md`, and it covers the fields plugins read, declared with `@PublicAPI(from, type)`; what is left is the rule.) `@PublicAPI(from = ...)` already records when a method changed. A small
    tool that prints the API changes between two tags (methods added / changed / removed per `@Extendable` class) would
    write the *plugin-visible changes* part of the CHANGELOG and make a rule possible: nothing is removed inside a minor
    version without one release of deprecation. Decide the rule first (25: "not frozen").
84. **Split `AgentRunnerImpl`** (about 3,800 lines, a `Worker` inner class of about 1,500): context building, compaction,
    tool dispatch, approvals and sub-agents as collaborators, the agent tests as the net. No behaviour change, so no
    CHANGELOG entry, but the class is where agent bugs will keep landing.
85. ✅ **A plan for the day dynamic agent attach is refused.** Done: the hooks of `@Extendable` classes are woven at build
    time (`BuildTimeWeaver`, `process-classes`, the class gets `@Woven`), the packaged application installs no agent and
    needs no JVM option. The self-attached ByteBuddy agent stays as the fallback of development runs (classes compiled by
    the IDE or hot-swapped), where a refused attach is only an error in the log. The decision is in `architecture.md`.
    Not done: weaving the `@Extendable` classes of a third-party extension at its build (they need
    `-Dmarginalia.extendable.agent=true`; no built-in plugin has such a class).
86. **Account security for an instance on the internet.** Not in the code: TOTP as a second factor (per user, recovery
    codes, the admin can clear it like a password), a list of the user's remember-me sessions (✅ *Log out everywhere else* in *Change Password* ends all of them and the other open sessions at once, `UserService.logoutEverywhere`; an administrator can clear a user's saved logins; what is missing is the list, to see them and end one),
    an audit log of admin actions (extension install, user delete / unlock, backup restore, limits) in *Admin*, and login by
    a trusted header from the reverse proxy (`trustedProxies` exists) for people who already run Authelia / Authentik,
    which is far less work than OIDC in the app.

101. ✅ **Concurrency of long operations (one model for the story, for the translators, for the annotation).** Done (the analysis,
    the design and what was built step by step are in `TODO.CONCURRENCY.md`; the browser check passed 2026-11-12): the registry of
    runs (`Runs`: what runs on which book and part, who started it, its Stop, what it holds), the refusals with the name of the run
    (delete, regenerate, a second generation, merge, a part inserted after a written one), one window per book, the connections of an
    AI as the queue of every request, the panel of the runs on every page (the live text of the model, the place in the queue, Stop,
    Open / Review, the end notified from another page), the model windows of the core and the plugins not modal (they fold into the
    panel and go on), the strict modal of the Real Language Translator removed, the story usable during a generation (only the written
    part held), and what follows a part (annotate, redraft, translate, knowledge, audio) as one ordered phase on the server. Finished
    2026-11-17: a save of the part a generation writes is refused unless it comes from the generation's own threads (`Runs.saving`; its
    event listeners and continuations are bound now); an agent's work session is a run (panel, `/jobs`, Stop pauses) and an agent does
    not start on a book any run works on (`START_AGENT`; the lock itself stays the status of the agent run, it outlives the worker);
    `importTree` holds its book and search and replace skips a part being generated; the sweeper (`Runs.sweep`, every minute: a
    window whose page is gone, any other run nothing worked for in an hour); finished runs in the panel (`Runs.finishedOfUser`, two
    hours, closed by the author); `/jobs` names the book of a job and stops its run; a command of the bar holds its book until its
    generation starts (`GENERATION_COMMAND`); the author's generation goes before the requests of what follows a part at the model's
    queue; a parallel step can not write the text of the part (`Runs.readingOnly`); the redraft window blocks the next generation (so a
    generation is told about an open redraft); a merge into a part a run works on is refused; Side Query's tab name is a run; the
    trackers' `ProgressPanel` is a `FloatingWindow` that follows its run. Not done:
    - **(check)** on a phone, what a browser in the background reports (not tested on a device);
    - **(check)** in a real browser: the finished list, the tracker panel folding into the corner, the agent's entry and its Stop;
    - a notification for the end of a run whose page is gone exists only for the runs that declare one (the resummary, the summaries);
    - the developer docs flagged by `tools/check_dev_docs.py` are to be stamped.

### Writing workflow

87. **Import a finished manuscript.** 34 covers chats; ✅ *Import from a document* (Word `.docx`, LibreOffice `.odt`, `.rtf`, a single Markdown file, plain text, EPUB) and the zips of an Obsidian vault and of a Scrivener project in the
    one import window of the book list (`BookImportDialog`, a source selector with its own options): headings start chapters,
    the text is cut at a word target (`PartSplitter`; a chapter's short end stays with the part before it), all marked as
    written by the author (49 stays right); ✅ the same import into an existing book (settings menu, *Import*) at the end or before or
    after a part; ✅ after an import (into a book or as a new book, which is opened) the window *Import finished* offers
    *Create summaries* (by tokens, by chapters with a minimum, or by parts, only after the newest summary) and an agent that
    takes the lore notes (a *Lore notes* agent that reads the story and writes lorebook entries, reviewed as any agent's
    result); both are in the settings menu too. Not done: the lore suggestions of 58 (the agent is its own take on them),
    a "do not ask again" setting for the window, and chats (SillyTavern, LM Studio) into an existing book (a tree of
    branches: they would need a part to hang from).
88. **"Where was I" card.** `lastOpened` is stored. When a book was not opened for N days, show a card above the story:
    the newest summary, the next open planner scenes (44), the open annotations and the last instructions. No model call
    in the first version; a *Write me a recap* button (summaries as the input) later. Cheap, and it uses four features
    that already keep the data.
89. **Structure view from data that is already stored.** Deterministic charts (`ChartJs` exists), no model: words per
    chapter, POV per part as a strip, a grid of present characters by part (who vanished for ten parts), parts per day,
    lore entries per part (57 records them). The Character Tracker could add its colours. Complements 47 (style), and
    answers "is the middle sagging" at a glance.
90. 🧩 **Spelling and grammar as annotations.** A plugin that sends a part to a LanguageTool server (self-hosted, the
    book language is known) and posts the findings as annotations (54) of source *plugin*, with *apply suggestion* where
    there is exactly one. Deterministic, fast, no tokens, and the names of the lorebook entries become its ignore list.
91. 🧩 **Lore that keeps up with the story.** 58 proposes entries that are missing; nothing proposes changes to the ones
    that exist (a character lost an arm, a city fell). After a chapter, a side query gets the chapter and the entries that
    were active in it (57) and answers with proposed edits, shown as a diff per entry to accept (`lorebookvcs` keeps the old
    text). With 42, an accepted change could become a second entry with a range instead of an overwrite.
92. **A prompt bench.** 52 compares models on one live turn and 63 renders a template; neither answers "is my new
    template / protocol / model better" over a set. Save turns as cases (book, part, instructions: the stored prompt of a
    part has all of it), run a case set against a chosen template + protocol + AI as a job, and show the answers next to
    the kept text, with a blind pick. Results are few samples of one model: show counts, not rates.

### Providers and jobs

93. **A fallback provider.** The client retries 429 / 5xx / connection errors (11) and then fails. A second AI on the
    provider (*If this fails, use...*), tried once after the retries, matters most for unattended work: agents, automatic
    annotation, re-summary runs, the audiobook labelling. The part records which model answered (it already keeps the
    model), and shared-AI limits are checked for the fallback too (`AILimitService.check`).
94. **Read the context size from the server.** The context of an AI is typed by hand, and a wrong number gives a cut
    prompt or an overflow error. *Test Connection* could ask the server (llama.cpp `/props`, the `context_length` /
    `max_model_len` fields that OpenRouter, vLLM and LM Studio put into `/v1/models`) and offer the value; never silently
    overwrite, the user may want a smaller budget.
95. **A queue and a time window for long jobs.** Jobs are logged now (`/jobs`), and `SharedGate` shares one GPU between
    extensions, but a long run starts when it is clicked. *Run tonight* / *run when the GPU is free* for the batch jobs
    (re-summary, annotate a range, audiobook conversion, image batches), with the order visible in the job list and one
    notification at the end (70). Needs the batch dialogs to describe their run as data that can wait, not as an open
    window: check which of them can before promising it.
96. **Keep what is typed.** `WorkspaceAutosave` restores the open tabs, not text. The instructions of a new turn and an
    unsaved edit of a part are lost on a reload, a session timeout or a server restart, and a long instruction is the
    costly thing to lose. Keep them per book in the browser (`localStorage`, through `JavascriptLibrary`) and offer them
    back; the phone needs it more than the desktop.

### Sharing and distribution

97. **Reader feedback on a published book.** The Viewer is read-only. Logged-in readers could leave a reaction or a
    comment on a chapter or a selected passage; the author sees them as annotations of source *reader* (54 has the
    anchoring, the panel and the statuses). Off by default per book. Goes with 66 (serial publishing) and the reading
    position per reader.
98. **Extension catalog in Admin → Extensions.** The plugin JARs are attached to every GitHub release. List the ones of
    the running version with their README line, *Install* and *Update all*, behind the existing `ExtensionVerifier`; an
    instance without internet access keeps the upload. The address of the catalog is a setting, so a fork or a private
    set works too. It also answers "which plugins exist" without leaving the app.
99. **Move a whole account.** Backups are per book. One archive with all books, folders, lorebooks, protocols, templates,
    styles and settings of a user (never the API keys unless asked, then encrypted with a passphrase) and its import on
    another instance: the path from the desktop app to a server and back, and the honest answer to "can I leave".
100. **Accessibility pass.** Not looked at so far beyond what Vaadin gives: the story tree and the dock by keyboard,
     `aria-live` for a streaming part (politely, not every token), names for the icon-only buttons, the contrast of the
     marks (generated text, search hits, annotation underlines) in both themes, and `prefers-reduced-motion`. A check
     list in `manual/developer/ui.md` keeps new widgets honest.


## Proposed 2026-11-16 (not reviewed by the author yet)

From a look over the feature list for what a writer would miss. Numbers continue the list above.

### Prose quality

103. ✅ **Phrase watch list (clichés as annotations, not banned tokens).** Done in core (see the CHANGELOG): lists in the user settings, folders and books (added up, an entry can replace or switch off an inherited one), annotation templates in the user settings, a step after the automatic annotation and *Save and scan the story* for the active branch. Finished 2026-11-17: a range of the active branch in the dialog, the command `/scan-phrases [from to]`, the parts an agent generates are scanned (the answer of its command says how many notes), and an automatic redraft applied without asking is scanned again and redrafted again for new hits, three rounds at most (`AutoAnnotateSteps.REDRAFT_ROUNDS`; a resolved note whose phrase is still there no longer keeps the hit from a new note). Open: nothing. A list of phrases and regular expressions per
     book or folder (inherited like the prompts, `FolderService.findChain`), matched against every finished part with no
     model call; every hit becomes an annotation of source *extension* (54, `/create-annotation`). The rest is what the
     annotations already do: *Redraft to address the notes* rewrites only those passages, *Apply the redraft without
     asking* makes it hands-off, *Dismiss* keeps a hit that is fine (in dialogue, say). A command scans a range of parts
     of a book that is already written. The note is not given to the model on later generations by default (naming the
     phrase in the prompt primes it), and a hands-off redraft needs a retry cap.
     **Not** as banned tokens / `logit_bias`, and not as an option either:
     - A phrase is known to be that phrase only after its first tokens are out. The ban then hits in the middle of a
       cliché that has already begun, and the model has to bend the sentence to end it some other way, which reads worse
       than the cliché. A check of the finished part rewrites the whole passage instead.
     - A phrase is not a token: a ban takes its words out everywhere, or only its first token and the model writes the
       nearest synonym.
     - Token ids differ per model and `logit_bias` support differs per server, so a list would not survive a switch of
       the model.
104. 🧩 **Style samples.** A few passages of the author's own prose (per book or folder) put into the prompt as the
     reference for the voice, the way Author's Note puts in a note. The useful half of 47 (style fingerprint) without
     the metrics; the passages could be offered from the parts the author wrote or edited most (49 knows which).

### Long-form continuity

105. **Series: the next book knows the previous one.** Folders hand down the style and the prompts of a series and tags
     its lore, but nothing carries the story over. A *previous book* link on a book: its summaries (or one meta summary
     of the whole book) go into the prompt before the summaries of this one, and the trackers (knowledge, state,
     characters) can start from where that book ended. Decide what is copied once and what is read live (a later edit of
     book 1).
106. 🧩 **Story timeline.** The State Tracker knows the state now and 40 proposes an in-world clock; nothing shows the
     events in the order of story time. A date or offset per part (typed, or proposed by the model with the trackers'
     batch), a timeline view over the active branch, and the current date and "how long ago" facts offered to the prompt
     and to the annotation reviewer (`{{{facts}}}`): travel times, ages and "three days ago" are where long books break.
     ✅ Partly: the State Tracker's story clock gives every processed part its story time (`set-story-time` fixes one by hand),
     values remember their story day, and the prompt gets the current time. Open: the timeline view and "how long ago" facts for
     the annotation reviewer.

### Sharing and distribution

107. **Writing one book together.** 22 shares copies and the published view is read-only. Two users on one book, at
     least by turns: the owner invites a user, both see the same tree, a part records who wrote its instructions, and
     generation uses the AI of the one who asks (limits and usage stay per user). Ownership (`OwnedEntity`,
     `findForUser`) is the hard part, so check what a second writer of one book means there before promising it.

## Proposed 2026-12-01 (not reviewed by the author yet)

### Sharing one GPU with other programs

108. ✅ **A GPU lock held over a socket, shared by programs.** Done 2026-12-01 as proposed below: gpu-control's WebSocket
     `/gpu/lease` (FIFO, the switch done by gpu-control, `release_requested`, the open connection is the lease, pings drop a silent
     one), the platform's card arbiter of a GPU (`CardArbiterEndpoint`, `CardNeed`, `WebSocketCardLeaseClient`, `GpuArbiter.takeCard`)
     and the lock's *Models / Containers on the card*. Not done: a priority (the voice before a batch); Joi's side (its GPU settings
     must name the arbiter and the needs too); a short grace before letting go, for agents that call functions between requests.
     Found in Joi (2026-12-01). Marginalia and Joi share one card
     (a `llama-server` router, Chatterbox and ComfyUI in containers) and each keeps its GPU locks in its own database. A lock
     of a GPU *used outside* checks the card only at the start of a job (*steps before every job*: `tools/gpu-control`'s
     `POST /llama/unload` with `keep`, `/<container>/ensure`), and nothing holds it while the job runs. So:
     - one program's `unload keep [mine]` unloads the other's model **in the middle of a generation** (gpu-control's
       `LLAMA_LOCK` keeps two unloads apart, not an unload and a running request);
     - `{{last_text_model}}` is empty after a restart, so a speech job that runs first unloads every model, the other's too;
     - `keep` knows only the router's models: a container (Chatterbox, 5.9 GB) stays next to the other program's big model, or
       is stopped and costs about 60 s on the next `ensure`;
     - an unload slower than `UNLOAD_TIMEOUT` fails the job and leaves the lock unknown.

     **Proposal:** gpu-control becomes the arbiter of the card, over a WebSocket (`/gpu/lease`; TLS, the token; directly, not
     through LiteLLM, which does not pass WebSockets on). **The open connection is the lease:** a program that crashes or loses
     the network closes it and the card is free, no timeouts or heartbeats (a ping keeps proxies from closing it).
     1. A program connects and asks with what it needs: `{"owner": "joi", "lock": "Lifeforce", "models": ["gemma-12b"],
        "containers": ["chatterbox"]}`.
     2. gpu-control queues the askers (FIFO); on a program's turn it **does the switch itself** (unloads the other models,
        stops the other containers, ensures the ones asked for) and answers `granted`. It alone changes the card, so it knows
        what the card holds: no `keep` guesses.
     3. The holder keeps the lease between its jobs (a warm model, as a loaded lock now). When someone waits, gpu-control
        sends `release requested`: the holder finishes its running jobs, starts no new one, and lets go (or closes).
     4. Several jobs of one holder run side by side, as the jobs of one lock do now.

     **In the platform:** a GPU marked *used outside* hands its arbiter to the socket (`GpuArbiter`: the switch's release is
     letting go of the lease, the acquire is waiting for `granted`); the lock's steps become the declaration of what it needs.
     A long batch (audiobook, images) lets go between its jobs when someone waits. **Costs:** a reply of the other program
     waits for the running job and the switch (about 20 s to reload a 12B); a priority (the voice before a batch) can come
     later. Touches `tools/gpu-control`, llm-vaadin-commons (`domain/service/gpu`) and the GPU settings of both programs.
     A smaller step first, if wanted: `/llama/unload` waits until a model it would unload has no running request (the
     router's slots), which stops the mid-generation unloads without the platform changing.

## Proposed 2026-12-21 (not reviewed by the author yet)

109. **Content ratings: what is next.** The core and the plugins send lore through `ContentGate` (done 2026-12-21);
     entries have a rating and rated sections (done 2026-12-21). Next: a rating on story parts and chapters (the story text itself goes to
     the model too), and an auto-rating command for a local model.

## Asked by the author 2026-12-31

110. **Manga pages: stick figures for the poses: what is next.** Built 2026-12-31 (**Poses** of a panel; the plan and the check ask for figures by themselves). Panels with
     three and more characters are drawn in steps. Open there: an added person seen
     from the side with a raised hand can face the other way and is then cut off at the back (3 of 3 in the last test); who of the first two lays a hand on whom can be the wrong way
     round; a hand of somebody who is there is drawn badly when the new person is behind it. Speech bubbles can cover the faces of a panel with three people (2 of 4 such panels):
     the heads of the figures are known and could be kept free. The plan can miss a panel although its order says "both hands" (1 of 52
     panels in the test): a check of the text could mark it too, but only with a fixed thing (rail, wheel, table), as figures spoil a panel where somebody pours tea.
