---
label: story-tracker-common
order: 45
covers:
  - marginalia/libs/story-tracker-common
verified: 4ace881ba
---

# story-tracker-common

`marginalia/libs/story-tracker-common` is what the plugins that **follow the story** share: the **Knowledge Tracker**, the **State Tracker**, the
**Character Tracker** (for the relationships of the characters) and the **Lore Updater**, which uses the branch, the model selection and call, the review dialog, the change log and the checkpoints. **Forms of Address** follows nothing, it takes the names, the insertion into the prompt and the characters of the Character Tracker from it. Read [Libraries for plugins](index.md) first for how a library is embedded and what that implies (a copy per
plugin, no shared state, parameters instead of constants).

## The idea

A tracker keeps a **state per book** (saved in the book's attributes, so it travels with backups) and reads the parts of the **active branch** in order, from a
start point; a **cursor** says how far it got. Everything it takes from a part remembers that part (its uuid), so the story can change under it: a swipe, another
branch, a regenerate or a reprocess take back what came from the parts that are no longer read, and the cursor goes back to the last part both branches share.
Only the parts that are **settled** are read (the last part may still be redrafted).

```mermaid
flowchart LR
    B[StoryBranch.read] -->|List of Part| P[BranchProcessor]
    S[(state of the tracker<br/>implements TrackerProgress)] <--> P
    P -->|read part| S
    P -->|pending parts| M[the tracker's model step]
```

## Packages

| Package | Classes | What they are for |
|---|---|---|
| `process` | `Part`, `StoryBranch` | A part as a tracker sees it (uuid, POV and present characters fields, the text the model reads, the id); `StoryBranch.read` loads the active branch of a book with the services the plugin has. |
| `process` | `TrackerProgress` | What the tracker's state offers the processor: start point, cursor, the list of `ProcessedPart`s, `rewind(dropped)` (take back what came from those parts, keep what the user made by hand) and `read(part, separators)`, what the tracker notes without a model (the Knowledge Tracker's "has met" pass; nothing by default). |
| `process` | `BranchProcessor` | Pure logic, no Spring: `align` (in line with the branch), `process` (read the settled parts after the cursor), `pending` (what the next run would read), `readRun` (the commit of a run: the cursor over the parts the model read; `false` when they are not the next in line any more), `reprocessFrom`, `changedSinceProcessed` (by the `TextHash` of the text the model read, so a part edited during the review is named too), `settledCount`, `cursorPosition`. |
| `process` | `TrackerProcess`, `TrackerStore`, `RunSettings`, `StaleProposalException` | The service around the processor, which a tracker extends: the lock of a book (`lockOf`), `process`, `align`, `dropFrom` (reprocess), `undoReplaced` and `putBack` (a part that is generated again, see [below](#a-part-that-is-generated-again)), `setStart`, `status`, `estimate`, `revertChange` and the checkpoints, over the tracker's `TrackerStore` (`load`, `save`, `changed`, `toJson`, `restored`). The settings of the reading every tracker has (automatic, ask, parts per run, tidy, lorebook, model); a tracker with more extends them. What a commit throws when the story changed during the review. |
| `process` | `RunEstimate`, `PartReader` | The cost of a series of runs before it starts; what a model may read of the earlier parts during a request (a function the plugin registers with its own description). |
| `scene` | `PresentCharacters`, `SeparatorText` | The lenient reading of the present characters field (brackets and notes dropped, separators of the user and the book, accents and case ignored); the separators as the user edits them. |
| `block` | `PayloadInsertion` | Puts the tracker's block into the messages of the prompt at a depth, like the Author's Note, never before the leading system prompt. |
| `process` | `Evidence` | Whether a quote the model gave is in the text of a part (case, spacing, quotation marks and "..." do not matter). |
| `llm` | `TrackerModels`, `ModelCall`, `StoryLore`, `Live`, `LoreMode` | Which model a tracker asks (its settings, else the book's, else the user's defaults) and how much of the context a request may take; one streamed request with the reasoning kept, an optional function to read earlier parts (`Reading`: the plugin gives the interface with its own descriptions); `askAndRead` with a `Reader` asks again when the answer can't be read (the reader throws), as many times as the AI's `maxRetries` (2 by default), but never after a failed or stopped request; the lorebook text of a run (the entries the parts activate, or the whole lorebook when it fits; `StoryLore.lore` takes the AI it goes to and leaves out the lorebooks above its content rating limit, `ContentGate`); what the model writes while it writes. |
| `run` | `TrackerRun`, `TrackerRuns` | One run of a book on a worker thread: a series of requests of N parts, each reviewed by the user (guided) or applied at once, the automatic tidy at the end, cancel, the live text and the thoughts of every request, the entry in the core's panel of the runs. What the tracker proposes and applies is its `TrackerRun.Steps` (and its `Proposal`); `TrackerRuns` keeps one run per book and a proposal a command holds for an agent. |
| `run` | `StoryFollower` | How a tracker follows the generation by itself: `afterPart` (the `EXTRACT` step to bind with `addAfterPartBinding`), `beforePrompt` (from the tracker's `BEFORE_PREPARE_CONTENT` listener: what came from a part that is replaced is undone, in line with the branch, then what waits is read), `dropRegenerated` (the listener of `AFTER_CLEANUP`: the undone is put back when the old text stayed, else what was still read from it is taken back). The tracker's `Book` says whether a book is tracked and reads by itself. |
| `ui` | `ProcessingPanel`, `RunSettingsForm` | The whole Processing panel (process, tidy, start point, processed parts, log, checkpoints, the run and the held review) and the fields of `RunSettings` with the settings for new books; all three trackers use them and give their texts and actions (`Tracker`). The panel is folded to a line (Character Tracker) or always open (`folds()`); optional methods add what one tracker has: a line and the time of a part (`extraLine`, `decorate`: the story clock), the reading without the model (`readsWithModel`, `readWithoutModel`, `reprocessWithoutModel`: the Knowledge Tracker). `dockInto(bar, scroller)` shows icon copies of the buttons in the bar of the tab while the panel is scrolled away; `setReload` is what the view does when the panel changed the state. Extra settings go among the shared ones with `insertAfter`. Keep the panel in the page when the view rebuilds its list: detaching it closes the window of its run. |
| `ui` | `ProgressPanel`, `ReviewDialog`, `StoryTrackerStyles`, `StoryTrackerLocalization` | The non-modal progress panel of a run (the plugin gives its texts for done and stopped, and makes the review); the review of the changes, grouped by character, a row per change whose body the plugin makes (`ReviewDialog.Row`); their CSS (`storytracker.css`, the plugin returns it from `getCss` with its own) and texts. |
| `log` | `LogEntry`, `TrackerChangeLog` | The log of what runs applied without asking: the shared fields of an entry (character, item, text, part, quote, reverted; a tracker extends it, stored with Gson in its state), `add` (the newest `KEEP` = 200), `canRevert` and `revert` (once, and only when the tracker's `Undo.check` says the state is still as the run left it; `Undo.undo` does it). |
| `ui` | `ChangeLogPanel` | The collapsible *Applied automatically* list of the Processing panel: the newest 30 entries, each with the line the tracker writes and a revert button (enabled when it can still be reverted) or *Reverted*. |
| `checkpoint` | `Checkpoint`, `TrackerCheckpoints`, `CheckpointFiles`, `ResourceCheckpointFiles` | Checkpoints: the whole state of a tracker in a book as a run found it, to undo the run and read its parts again (see [Checkpoints](#checkpoints)). |
| `ui` | `CheckpointsPanel` | The collapsible *Checkpoints* list of the Processing panel: the checkpoints on the active branch, newest first, each with *Return to this point* behind a confirmation; `restoredMessage` is the notification of a restore. |
| `characters` | `CharacterTrackerCharacters` | The characters of the Character Tracker plugin in a book (name, tagline, the names it is related to), read as plain JSON from the book's attributes, so a tracker imports them without depending on that plugin. |
| `ui` | `ImportCharactersDialog` | *Import from the Character Tracker*: the characters the book does not track yet, all checked, with the tracker's own options below (the Knowledge Tracker's relationships as meetings, the State Tracker's categories) and a check that they allow the import. |
| `ui` | `UiAccess` | Changes a component from a worker thread through `ui.access` and a push; `coalesced` never queues more than one update. |

## Using it in a tracker

1. The plugin's state implements `TrackerProgress` (with Gson, the fields `startMessage`, `cursor`, `processed` are plain fields of the state).
2. The service that stores the state implements `TrackerStore`; a subclass of `TrackerProcess` (`@Configurable` itself) keeps it in line with the branch
   under a lock per book. When the author edits the same data, the edits take the same lock (`lockOf`, see `CharacterTrackerService.edit`).
3. The model step reads `BranchProcessor.pending(...)`, asks the model and commits: move the cursor over the run first (`BranchProcessor.readRun`), then apply the changes, so the alignment does not take them back (the Knowledge Tracker's `RunCommit`).
4. The extension makes the `TrackerRuns` and a `StoryFollower`, and binds its three hooks.

## A part that is generated again

A regenerate or a swipe undoes what came from the part it replaces **before** the prompt is built (`StoryFollower.beforePrompt` →
`TrackerProcess.undoReplaced`), in every book, tracked automatically or not.

- `RecentStates` is a temporary buffer in memory: the state before and after the last four steps of a book (`process`, and every commit that calls
  `checkpoint`, so a run and its tidy). The steps are a chain, each starts from the state the one before it left.
- When the state is still the one the last step left (what the author set up does not count, see `TrackerStore.restored`), the tracker returns to the
  state from before the part was read: the tidy and the log are undone too. A run that read earlier parts as well keeps those; its state from after
  the run is rewound instead.
- When something else changed the state (an edit by hand, a restart that emptied the buffer), `BranchProcessor.reprocessFrom` takes back what is noted
  as coming from the part and the later ones, and the author's changes stay.
- `putBack`, at the end of the generation, restores what was undone when the part is still on the branch with its old text and the state was not
  changed meanwhile.
- A run that is going on is told with `TrackerRun.leave`: an answer about the replaced part is dropped and asked again without it; a proposal with the
  part that waits for review ends the run.

## Checkpoints

The per-entry undo of the log cannot move the cursor back, and it only reverts items still as the run left them. A **checkpoint** is the whole state of
the tracker in the book (as the tracker serializes it with Gson for the book's attributes, cursor and processed parts included) **as a run found it**,
taken when the run commits and keyed by the uuid of the cursor's part, `TrackerCheckpoints.START` when the state had read nothing. Restoring it undoes
that run: the run's parts are after the cursor again. (A checkpoint taken after its run would be the state the tracker is already in, the newest one
would undo nothing and the first run could never be undone.) `TrackerCheckpoints` (one per tracker, named after it, `KEEP` = 20 per book):

- `take(files, state, cursor, kind, added, retracted[, runStart])` stores `{"part", "state"}` gzipped and drops the oldest over the limit. It never
  throws (a failure is logged; the run stays committed); a `null` cursor is `START`. `Kind` is `RUN`, `TIDY`, `READ` (without the model) or `RESTORE`.
  `runStart` marks the state before a whole run (`Checkpoint.runStart`): the retention keeps the newest such checkpoint even when it is older than the
  last `KEEP` (then one file more than the limit), so a run of more requests than the limit, each with its checkpoint, can always be undone as a whole.
  `CheckpointsPanel` labels that row (*the latest run starts here*).
- The metadata is in the file name, `<tracker>.checkpoint.<kind>.<added>.<retracted>.<part uuid>.before[.start].json.gz` (`.start` for `runStart`), so `list` (newest first) opens no
  file and ignores the other files of the book. Files without `.before` (written by older versions of the plugins) hold the state after their run, `Checkpoint.before`
  is `false` for them. `onBranch` keeps those whose part is on the active branch, with its position (0 for `START`, on every branch).
- `restore(files, id, branch, current, currentCursor, restorer)`: `GONE` (no such checkpoint, or the file is unreadable or does not name the part),
  `NOT_ON_BRANCH`, else it stores `current` as a `RESTORE` checkpoint (so the return can be undone), hands the stored state to the tracker's
  `Restorer` and returns `RESTORED`. The tracker holds its lock of the book around it. The overload without `current` keeps nothing.

`CheckpointFiles` is where they live: `ResourceCheckpointFiles` keeps them as resources of the current user linked to the book (`ResourceService.link`
with `Manuscript` and the book's id, listed with `findPageOfGroupForUser`). Nothing in the book names them, so a book save stays small and
`BackupResources.collect` (which follows the uuids in the book's JSON) never puts them into a backup or copy; the user sees them in *Resources*.
Tests use an in-memory implementation.

The tracker side: the commits of its runs copy the state right after loading it (`before(state)`: its JSON and cursor, a `Before` record) and call
`take` with that copy after the save, when the counts are known, inside the lock (the Knowledge Tracker in `ExtractionService.commit`/`commitTidy`
and in `KnowledgeProcessService.process` when the book reads without the model; the State Tracker in `StateExtractionService.commit`/`commitTidy`).
`Steps.commit(proposal, logged, runStart)` and `commitTidy(..., runStart)` pass the mark on: `TrackerRun` sets it on the first commit of a series and
on a tidy run of its own, not on the later requests nor on the automatic tidy at the end of a run; the service overloads without it (a command, a
held review, a reading without the model) are a whole run each and set it.
The restore reads the checkpoint's state, lets it keep the current setup (`KnowledgeState.keepSetupOf`: settings and start point; `StateBook.keepSetupOf`:
also the categories, adding back those the values use, and the settings of the clock while the marks come from the checkpoint), aligns it with the
branch and saves it (`KnowledgeProcessService.restore`, `StateProcessService.restore`).

## A run with the model

```mermaid
sequenceDiagram
    participant V as the plugin's view
    participant R as TrackerRuns / TrackerRun
    participant S as the plugin's Steps
    participant M as ModelCall
    V->>R: start(book, guided, ...)
    loop N parts per request, until nothing waits
        R->>S: propose(N, live)
        S->>M: ask(system, user)
        M-->>S: answer + reasoning
        S-->>R: Proposal (checked changes)
        alt guided and there are changes
            R-->>V: phase REVIEW (ProgressPanel shows "Review changes")
            V->>R: apply() or cancel()
        end
        R->>S: commit(proposal, runStart = first commit)
    end
    R->>S: tidyDue? proposeTidy / commitTidy
```

The plugin's `Steps` is the only place that knows its state: the Knowledge Tracker's `KnowledgeSteps` reads what the characters learned (or, without
the model, who has met whom), the State Tracker's `StateSteps` what changed in their state. Every step runs on the worker thread in the request context
of the user who started the run (or who applied the review).
