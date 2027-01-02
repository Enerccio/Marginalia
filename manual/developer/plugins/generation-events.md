---
label: Generation events
order: 65
verified: 4e97d6fa7
covers:
  - marginalia/src/main/java/com/github/enerccio/marginalia/domain/service/impl/generation
  - marginalia/plugins/authorsnote
---

# Generation events

`@Extendable` hooks change what the user sees; **generation events** change what the model sees. A plugin registers
listeners with `StoryGenerationService.addEventListener(...)` and the generation calls them at fixed points of the
pipeline - with the lore, the summaries, the prompt data, the payload and the streamed answer at hand, all of which
the listener may read and replace.

The full list of events, what each one makes available and the rules for listeners are in
[Generation pipeline → Events for extensions](../generation-pipeline.md#events-for-extensions). This page shows how
to use them on the bundled
[Author's Note](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/authorsnote) plugin, which
inserts a per-book note into the prompt of every generation.

## Author's Note

The plugin has these parts:

| Part | Class | Mechanism |
|---|---|---|
| The note, stored with the book | `AuthorsNoteData` in `Manuscript.attributes`, under the package name | [Extended attributes](extended-attributes.md) |
| An *Author's Note* tab next to the story outline | `AuthorsNoteView`, added on leave of `ManuscriptStoryPart.renderStoryContent` | [@Extendable hooks](extendable.md), [A tab next to the story](ui-extensions.md#a-tab-next-to-the-story) |
| Reserving room for the note in the context | a listener on `Events.BEFORE_PREPARE_CONTENT` | generation events (this page) |
| Inserting the note into the prompt | a listener on `Events.AFTER_PREPARE_PAYLOAD` | generation events (this page) |
| The note as a macro | `AuthorsNoteCommands` (the read only command `authors-note`, `availableInMacros`), registered with `CommandService.registerCommands` when the extension loads and unregistered when it unloads | [Commands in macros](../commands/writing-commands.md#commands-in-macros) |

The data is a plain class serialized with Gson:

```java
public class AuthorsNoteData {
    public static final String KEY = "com.github.enerccio.marginalia.extensions.authorsnote";

    private boolean enabled = false;        // insert the note at all
    private String note = "";               // sent to the model
    private String privateNote = "";        // for the author only, never sent
    private int depth = 1;                  // number of messages after the note
    private LLMRole role = LLMRole.SYSTEM;  // role of the inserted message (system, assistant or user)
    ...
}
```

### Registering the listeners

The listeners are registered in `onExtensionLoad`, next to the decorator, and kept so they can be removed on unload.
`StoryGenerationService` is injected into the `@Configurable` extension:

```java
@Configurable
public class AuthorsNoteExtension implements ApplicationExtension {

    @Autowired
    private StoryGenerationService storyGenerationService;

    private Registration reserveRegistration;
    private Registration payloadRegistration;

    @Override
    public void onExtensionLoad(Bundle bundle, OsgiService parentService, ExtensionService extensionService) {
        ...
        // the context budget is computed in PREPARE_CONTENT - reserve room for the note before it
        reserveRegistration = storyGenerationService.addEventListener(Events.BEFORE_PREPARE_CONTENT,
                this::reserveAuthorsNote);
        // the payload is complete after PREPARE_PAYLOAD, what the listener sets is sent to the model
        payloadRegistration = storyGenerationService.addEventListener(Events.AFTER_PREPARE_PAYLOAD,
                this::insertAuthorsNote);
    }

    @Override
    public void onExtensionUnload(Bundle b, OsgiService osgiService, ExtensionService extensionService) {
        ...
        if (reserveRegistration != null) {
            reserveRegistration.unregister();
            reserveRegistration = null;
        }
        if (payloadRegistration != null) {
            payloadRegistration.unregister();
            payloadRegistration = null;
        }
    }
}
```

### Choosing the events

The note has to end up among the chat messages sent to the model, so it is inserted in `AFTER_PREPARE_PAYLOAD`: at
that point `PreparePayloadStep` has built the final list of `LLMChatMessage`s and whatever `event.setPayload(...)`
sets is what inference sends. The payload looks like this:

| # | Role | Content |
|---|---|---|
| 0 | `SYSTEM` | jailbreak + system prompt (template, lore, summaries) |
| 1, 2 | `USER`, `ASSISTANT` | `[ Generate story. ]`, story part 1 |
| … | `USER`, `ASSISTANT` | `[ Generate more story. ]`, story part *n* |
| last | `USER` | the rendered user prompt with the instructions for this turn |

Before `AFTER_PREPARE_PAYLOAD` there is no payload (a listener could only change the system prompt or the story text
in `GenerationProperties`), after `BEFORE_INFERENCE` the request is already on its way.

But how much of the story fits into the context is decided earlier, in step 4 (`PrepareContentStep`), and the note
must be counted there - otherwise a long note pushes the prompt over the model's context. So the plugin also listens
to `BEFORE_PREPARE_CONTENT` and reserves the tokens the note will take, see [Reserving tokens](#reserving-tokens).

### Reserving tokens

`PrePromptData.reservedTokens` is the room extensions need for text they add after the budget is computed. Step 4
takes it out of the room for the story: fewer story parts are sent, and when not even the rest of the prompt fits,
the generation stops with *Contextual limit not sufficient*, like for a too long template.

```java
private void reserveAuthorsNote(GenerationControllerEvent event, EventChain chain) {
    try {
        // listeners are global - every generation of every user comes here, the note is per book
        Manuscript manuscript = event.getManuscript();
        if (manuscript != null && event.getPrePromptData() != null) {
            AuthorsNoteData data = authorsNoteService.loadCurrent(manuscript);
            // the same note is inserted later, even if the user edits it during the generation
            event.getProperties().put(AuthorsNoteData.KEY, data);
            long tokens = authorsNoteService.countTokens(manuscript, data);
            event.getPrePromptData().setReservedTokens(event.getPrePromptData().getReservedTokens() + tokens);
        }
    } catch (Exception e) {
        // the note is then not inserted either - nothing is in the properties
        log.warn("Failed to reserve tokens for the author's note: {}", e.getMessage(), e);
    } finally {
        chain.next();
    }
}
```

`countTokens` counts the note with the model of the generation (`inferenceServices.forAI(event.getAi()).countTokens(...)`, which is not always the book's model)
and adds 100 tokens for the message headers, like the budget does for every story part. 0 when the note is off.

- **Add, don't overwrite.** Several extensions may reserve tokens in one generation:
  `setReservedTokens(getReservedTokens() + mine)`.
- **Reserve in time.** `PrePromptData` exists from `AFTER_STATIC_TEMPLATE_DATA`; the budget reads the reservation
  during `BEFORE_SUMMARIES`' continuation. `BEFORE_PREPARE_CONTENT` is the natural place - lore and the rendered user
  prompt are known by then. (A listener replacing `PrePromptData` in `AFTER_STATIC_TEMPLATE_DATA` starts with 0.)
- **Count what you insert.** The plugin stores the note it counted in the generation's properties, under its package
  name, and inserts exactly that one - a note edited while the generation runs can't exceed the reservation.

#### When the size isn't known in advance

A reservation has to be made before the payload exists. When what an extension adds depends on the payload itself -
on the story parts that made it in, on the final messages - it can skip the reservation and make room in
`AFTER_PREPARE_PAYLOAD` instead: build its text, then remove the oldest story messages (the `USER` / `ASSISTANT`
pairs right after the system prompt) from the payload until the whole payload fits into
`TokenLimits.promptTokens(ai, protocol)` again. Count with the book's `InferenceService` and set the shortened list with
`event.setPayload(...)`. The two can be combined: reserve an estimate, trim if the real text is longer.

### Changing the payload

```java
private void insertAuthorsNote(GenerationControllerEvent event, EventChain chain) {
    try {
        // only a note that was counted in the context budget is inserted
        AuthorsNoteData data = event.getProperty(AuthorsNoteData.KEY);
        if (data != null) {
            event.setPayload(authorsNoteService.insertNote(event.getPayload(), data));
        }
    } catch (Exception e) {
        // generate without the note rather than fail the generation
        log.warn("Failed to insert the author's note: {}", e.getMessage(), e);
    } finally {
        chain.next();
    }
}
```

and in `AuthorsNoteService`:

```java
public List<LLMChatMessage> insertNote(List<LLMChatMessage> payload, AuthorsNoteData data) {
    if (payload == null || !isInserted(data)) {     // enabled and not blank
        return payload;
    }
    int min = !payload.isEmpty() && payload.getFirst().getRole() == LLMRole.SYSTEM ? 1 : 0;
    int index = Math.clamp(payload.size() - Math.max(0, data.getDepth()), min, payload.size());

    List<LLMChatMessage> result = new ArrayList<>(payload);
    result.add(index, LLMChatMessage.of(data.getRole(), data.getNote().trim()));
    return result;
}
```

Points worth copying:

- **`chain.next()` in `finally`.** The generation waits until every listener calls it; a listener that throws before
  calling it would leave the generation hanging.
- **Listeners are global.** The same listener gets the events of every generation of every user. The plugin acts only
  on data of the book being generated (`event.getManuscript()`), which belongs to the user who started it.
- **Reload what the user may have changed.** `event.getManuscript()` is the book as it was when the generation started.
  The note is edited in the sidebar and saved right away, so `loadCurrent` reads it again with
  `ManuscriptService.find(...)` - services work in listeners, they run in the user's request scope.
- **Carry state between events in the properties.** `event.getProperties()` belongs to one generation; keys prefixed
  with the plugin's package don't clash with other plugins.
- **The prompt of a part is not on the part.** The payload and the lore that were built for a part are a `MessagePrompt` row (`MessagePromptService.getBuiltPrompt(message)`, `getBackgroundLore(message)`), not a field of `ChatMessage` any more. A regeneration keeps the row it replaces in the property `GenerationProperties.ORIGINAL_PROMPT` next to `ORIGINAL_MESSAGE`; cleanup puts it back when generation ends before any text arrived.
- **The generated text is a version in the history of the part.** The cleanup step records it (`MessageRevisionService.record`, `GENERATE` or `REGENERATE`, with the model, the protocol and the reasoning) after `BEFORE_CLEANUP` and before `AFTER_CLEANUP`, so a listener of `AFTER_CLEANUP` finds the version with `MessageRevisionService.findLatest(part)`. A listener that rewrites the text of the part should do it through `ChatMessageService.storeResponse(..., RevisionOrigin)`, see [Version history](../version-history.md#for-extensions).
- **Replace, don't mutate.** The listener builds a new list and calls `event.setPayload(...)`. Another listener may
  have set an immutable list, and the new list makes it obvious what the plugin sends.
- **Don't break the generation.** A failure is logged and the story is generated without the note.
- **Keep the system prompt first.** Some providers accept a system message only at the start, so the depth is clamped
  to keep the note after it.

### Other things listeners can do

| Goal | Event | How |
|---|---|---|
| Add text to the system prompt | `AFTER_PREPARE_CONTENT` | change `PrePromptData.systemPrompt` |
| Hide or add lore | `PROCESS_ACTIVATED_ENTRIES` | modify the `ACTIVATED_LOREBOOK_ENTRIES` list |
| Send a lore entry in full or in short | `PROCESS_ACTIVATED_ENTRIES` | the `SHORT_LOREBOOK_ENTRIES` property (a set of entry uuids): the entries of the list that go in with their short version. Take a uuid out for the full entry; one put in needs an entry with a short version |
| Know how a generation ended (notify, count, clean up) | `AFTER_CLEANUP` | read `OUTCOME` (`COMPLETED` / `CANCELLED` / `FAILED`) and `FAILURE`; the event is emitted for every generation and its listeners run also when the user stopped it, `getMessage()` is the part (`null` when it was removed). Tell the data of generations that run at the same time apart by `RUN_ID` |
| Force a lore entry in or out | `PROCESS_LOREBOOK_ENTRY` | replace the `LOREBOOK_VERDICT` property (the activation's `Verdict` for the `LOREBOOK_ENTRY`) with `new Verdict(Reason.EXTENSION_ACTIVATED or EXTENSION_SKIPPED, why)`; the entry is used by the verdict that is left. The event comes again, with `LOREBOOK_SCAN_DEPTH` n > 0 and a `LORE_MATCHED` verdict, for an entry the content of the used entries brought in (the scan depth of the lorebook); replacing that verdict with `EXTENSION_SKIPPED` keeps it out, and then its own content is not searched |
| See why lore entries were used or left out | `PROCESS_ACTIVATED_ENTRIES` | read the `LOREBOOK_VERDICTS` property (`LorebookEntryVerdict`: the entry, its final `Verdict` with the `Reason` and detail, and the `depth` (the scan pass that found it, 0 for the prompt), for every evaluated entry); it is a record, removing entries from `ACTIVATED_LOREBOOK_ENTRIES` does not change it |
| Read or change the images of the lore | `AFTER_PROCESS_LOREBOOK` (set), `AFTER_PREPARE_PAYLOAD` (the messages) | the `LORE_IMAGES` property (`List<LoreImage>`: entry name, caption, resource uuid, insertion mode, in the order of the entries) is filled only when the AI has `sendLoreImages`, else it is empty; the payload step reads it back and sends the images with the lore (see [Generation pipeline](../generation-pipeline.md)). The text of the entries the model reads has the image markup stripped (`LoreImages.strip`) |
| Reserve room for text added later | `BEFORE_PREPARE_CONTENT` | add to `PrePromptData.reservedTokens` |
| Shorten the story sent to the model | `AFTER_MANUSCRIPT_CONCATENATION` | replace `MANUSCRIPT_CHRONICLE` |
| Change the instructions of the turn | `AFTER_PREPARE_CONSTANT_DATA` | change the processed user prompt in `PrePromptData` |
| Read how the context was spent | `AFTER_PREPARE_CONTENT` | read the `TOKEN_BREAKDOWN` property (`PromptTokenBreakdown`: tokens of each section and of what was cut); the tokens of the payload messages are added when the part is created, so changes made in `AFTER_PREPARE_PAYLOAD` are counted |
| Post-process the answer as it streams | `CHUNK_RECEIVED` | replace the `CHUNK` property |
| Only watch the answer as it streams (live counter, mirror, log) | `CHUNK_RECEIVED`, `REASONING_CHUNK_RECEIVED` | an observer: `storyGenerationService.addEventObserver(event, observation -> ...)` runs synchronously on the stream's thread with no hop and no `chain.next()`, gets a read-only `GenerationObservation` and cannot change anything; keep it fast and hand slow work to another thread |
| Act on the finished part | `AFTER_INFERENCE` | read `event.getMessage()` |
| Show the user something and let them stop the generation | `BEFORE_INFERENCE` | `event.accessUI(ui -> ...)` runs the action bound to the UI that started the generation (`ui.access` and a push), so the listener can open its own dialog; it returns `false`, and never runs the action, when the generation has no UI (an agent or a command started it), then do not wait. The chain waits for the user: `chain.next()` when they answered, and to stop the generation `event.getCancellationToken().cancel()` and then `chain.next()` - the request is not sent and the part started for it is removed. Also go on when the token is cancelled some other way (`getCancellationToken().onCancel(...)`), or the generation waits for ever; the same when the user's page goes away with the question open (treat the dialog being detached unanswered as a refusal, see the walkthrough on the [plugin development page](index.md#asking-the-user-in-the-middle-of-a-generation)). The action runs on the thread of the UI: do the work through the chain. The [Prompt Inspector](https://github.com/Enerccio/Marginalia/tree/master/marginalia/plugins/prompt-inspector) plugin is the example |

`GenerationProperties` documents each property and when it is available.
