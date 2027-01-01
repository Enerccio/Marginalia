---
label: After the part
order: 65
verified: 27bd28097
covers:
  - marginalia/src/main/java/com/github/enerccio/marginalia/domain/service/impl/generation/AfterPart.java
  - marginalia/src/main/java/com/github/enerccio/marginalia/domain/service/impl/AfterPartPhase.java
  - marginalia/src/main/java/com/github/enerccio/marginalia/ui/dialogs/story/AutoAnnotateSteps.java
  - marginalia/src/main/java/com/github/enerccio/marginalia/ui/dialogs/story/AutoAnnotate.java
---

# After the part

What a book does with a part once it was generated (notes, a redraft, a translation, the knowledge, audio) is the **second phase of
the generation**: when a generation of the author completed (from the page or the command bar; never for an agent, which does these
steps by its own commands), the engine goes through the **stages** of `AfterPart` on the server, with no page needed, and every step
bound to a stage runs in its turn. A plugin binds a step instead of decorating `AutoAnnotate.finished` (deprecated).

```java
@Autowired
private StoryGenerationService storyGenerationService;
private Registration afterPart;

// onExtensionLoad
afterPart = storyGenerationService.addAfterPartBinding(new AfterPart.Binding(KEY + ".translate",
        () -> T.localized(TRANSLATE), AfterPart.Stage.TRANSFORM, AfterPart.Mode.SEQUENTIAL, new AfterPart.Handler() {
    @Override
    public boolean appliesTo(Manuscript book) throws Exception {
        return settings(book).isAuto();               // the automatic switch of the book
    }

    @Override
    public void run(AfterPart.Context context) throws Exception {
        RunProgress progress = new RunProgress();
        context.onStop(progress::stop);
        Outcome outcome = translate(context.getManuscript(), context.getPart(), progress);   // blocks until it is done
        if (outcome.wroteSomething()) {
            context.changed();                        // the page that generated shows the part again
        }
    }
}));

// onExtensionUnload
afterPart.unregister();
```

## Stages and modes

| Stage | For | Bound in the application |
|---|---|---|
| `REVIEW` | notes on the new text | the automatic annotation, then the phrase watch list (`AutoAnnotateSteps`, ids `annotate` and `phraseWatch`; the hits count as notes for the redraft) |
| `REWRITE` | the text is written again; **a new generation of the book is refused while it runs** | the automatic redraft (`AutoAnnotateSteps`; runs when the automatic annotation or the phrase watch list of the book is on, with its redraft switches, and notes were added or the part has an open note that is given to the model) |
| `TRANSFORM` | passages of the final text are replaced | Real Language and Conlang translators (sequential) |
| `EXTRACT` | data is read out of the final text | Knowledge Tracker, State Tracker and Character Tracker (parallel) |
| `MEDIA` | what is made of the final text | Audiobook (parallel) |

The stages run in this order, so what changes the text comes before what reads it. Inside a stage the `SEQUENTIAL` steps run one after
another in the order they were bound, each seeing what the one before left; then the `PARALLEL` ones start together and the stage ends
when all are done. A parallel step must not change the text of the part: its thread is marked `Runs.readingOnly()`, and a change through `ChatMessageService` there throws `IllegalStateException` (the step fails, which stops the phase). On a model with one connection parallel steps
take turns anyway: every request waits for a connection of its AI.

## The handler

`waitsForAuthor(book)` (default false) says whether the step, as the book sets it, may stop for a decision of the author
(`waitForAuthor`): the core's annotation when the book does not add its notes without asking, its redraft when the book does not
apply it without asking. `StoryGenerationService.afterPartStepsWaitingForAuthor(book)` names the steps that apply and may wait; the
automatic run of the planner does not start while there are any. A step that may wait must say so.

`run(context)` is plain blocking code on a worker thread, in the request scope of the user who generated, with the run of the phase
bound: the requests it makes to a model show in the panel of the runs, and a run of the registry it starts (`PartRuns.run`, a
`TrackerRun` of the trackers) is a part of the phase's entry (its text goes there, the phase's Stop stops it). `appliesTo(book)` says whether the
book uses the step (its switch); a step that does not apply is not shown. The context gives:

| | |
|---|---|
| `getManuscript()`, `getPart()` | the book and the part **as stored when the step starts**, with what the steps before did |
| `getRequest()`, `getAi()`, `getProtocol()`, `getInput()` | what the generation was: a new part, a swipe or a regeneration, its model, the turn |
| `getProperties()` | a copy of the generation's properties, shared by the steps of the phase (prefix your keys) |
| `onStop(action)`, `isStopped()` | stop your work when the phase is stopped (the author's Stop, a failure of another step, a regeneration of the part) |
| `await(future)` | waits for asynchronous work; throws `AfterPart.Stopped` when the phase is stopped meanwhile (the future is cancelled) |
| `changed()` | the part changed: the page that generated shows it again |
| `skip()` | nothing to do (no speech to translate): the panel does not tick the step |
| `waitForAuthor(open)` | the step waits for a decision: the panel says so and its **Review** runs `open` in the page of the click; `null` ends it |
| `stop()` | stops the phase as the Stop of the panel (the author closed the window of the step without taking its result) |
| `accessUI(action)` | runs in the page that generated, false when it is gone: for a notification there |

Throw to fail. **A failure is a Stop**: the phase ends where it is, the other steps of a parallel stage are stopped, what was applied
stays, and the author is told the step and the steps that did not run (`onWarning` of the generation's listener). There is **no
resume**: after a Stop the author does the rest by hand, so every binding needs a manual action for one part (and a command for an
agent). Do not call `Notification` from the handler: there is no page on its thread; use `accessUI`.

## Waiting for the end of the phase

The listener of the generation is told when the phase is over: `GenerationListener.onAfterPartEnded(part, outcome)` (`FINISHED`,
`STOPPED`, `FAILED`), once for every completed generation that has a part and was started with `afterPart` (also when no step
applies: `FINISHED` at once), on the thread of the phase. A cancelled or failed generation has no phase and ends with `onCancelled`
/ `onError`. A listener that wraps another forwards it (`FailureTrackingListener`, the listener of the generation commands).

The planner's automatic run (`PlannerRunService`, `PlannerRunServiceImpl`) is the user: it generates a scene with the story of the
page as the view of the generation (`GenerationView`, as a command of the bar), waits for `onComplete` and then for
`onAfterPartEnded`, ticks the scene and summarizes the book when the parts without a summary are over the limit
(`SummaryService.planSummaries` with `SummaryPlanner.Mode.TOKENS`, up to the last part that leaves the tokens to keep, then
`createSummaries`), and goes on with the next scene. Its run of the registry (source `planner-run`) is bound to its virtual thread
for the whole run; its Stop cancels the generation, stops the phase of the part in hand and the summaries.

## The phase as a run

The phase is one run of the registry, `Runs.AFTER_PART` (*After part 14: Annotate ✓ · Redraft … · Translate*): it holds the part in
`STRUCTURE` until the end of `TRANSFORM` (no delete, no move; the translators' `WRITE` runs are allowed), then in `READ`; it
`setBlocksGeneration(true)` during `REWRITE`. Its end has the outcome (`FINISHED`, `STOPPED`, `FAILED`). A regeneration of the part
stops it. The deprecated hook `AutoAnnotate.finished` is still called, in the page that generated, when the text-changing stages are
over (the listener's `onPartFinal`), not when they were stopped or failed.

## The pause

The phase's run is **pausable** (`Runs.Builder.pausable`, the timeout is the user's `UserSetting.pauseTimeout()`: `pauseMinutes`,
null is `DEFAULT_PAUSE_MINUTES` = 15, 0 waits until Resume, read when the phase holds). Before every sequential step and before the
parallel steps of a stage the phase calls `Run.awaitResume()`: while the author paused it (**Pause** in the panel) the step in hand
finishes and the next one waits there, until **Resume**, **Stop**, the end of the run or the timeout. A step needs nothing for it: it
is never paused in the middle. The gate runs on the phase's worker, which stays bound to the run, so the sweeper leaves a held phase alone.

The planner's run is pausable too: it calls `awaitResume()` before every scene and before the summaries, and it generates with
`GenerationOptions.withPausedWith(run)`, so the phase of its part is `pausedWith` the planner's run: a pause of the planner also
holds that phase before its next step (the author looks at the scene before its annotation, or at the notes before the redraft).
**Resume** on either entry resumes both; the timeout of a gate ends the pause of both, as a Resume would.

See [Generation pipeline → After the part](../generation-pipeline.md#after-the-part) and
[the runs](../services.md#the-runs-and-what-they-hold).
