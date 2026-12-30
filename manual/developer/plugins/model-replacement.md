---
label: Replacing a model
order: 64
covers:
  - marginalia/src/main/java/com/github/enerccio/marginalia/domain/service/ModelReferenceService.java
  - marginalia/src/main/java/com/github/enerccio/marginalia/domain/service/impl/ModelReferenceServiceImpl.java
  - marginalia/src/main/java/com/github/enerccio/marginalia/domain/service/impl/BookModelScope.java
  - marginalia/src/main/java/com/github/enerccio/marginalia/domain/service/impl/AgentModelScope.java
  - marginalia/platform/src/main/java/com/github/enerccio/llm/commons/extensions/ModelReplacers.java
  - marginalia/platform/src/main/java/com/github/enerccio/llm/commons/domain/components/ModelReplacement.java
  - marginalia/platform/src/main/java/com/github/enerccio/llm/commons/domain/service/ModelReplacementService.java
verified: ab4dcd26d
---

# Replacing a model

**Replace a model** on the *Inference Providers* tab (`ReplaceModelDialog` of the platform) puts another model everywhere the user has the
first one. A plugin that stores a model of its own takes part with a callback that gets the old and the new model; the plugins of the
application all do.

## The callback

Register a `Replacer` with `ModelReplacers` in `onExtensionLoad`; it goes with the extension when that is unloaded. A plugin that
keeps the model in the `attributes` of the user settings, of the books or of the folders lets `ModelReferenceService` do the work:

```java
@Autowired
private ModelReplacers modelReplacers;

@Autowired
private ModelReferenceService modelReferences;

@Override
public void onExtensionLoad(Bundle bundle, OsgiService parentService, ExtensionService extensionService) {
    modelReplacers.register(bundle.getSymbolicName(), new ModelReplacers.Replacer(bundle.getSymbolicName(), () -> T.localized(BETA_READERS),
            replacement -> modelReferences.replace(replacement, new ModelReferenceService.Places(
                    Set.of(BetaReadersSettings.KEY, BookData.KEY),       // the plugin's objects in the attributes
                    Set.of("ai"),                                        // the members that hold a model, at any depth
                    Set.of(BetaReadersInherited.AI)))));                 // its inherited settings that hold a model
}
```

A member may hold the uuid of the model (a text) or its id (a number); it keeps its kind. The
[inherited settings](inherited-settings.md) are those of the books and the folders.

A plugin that stores the model somewhere else does it itself: `replacement.matches(uuid)`, `matches(id)` and
`replaceIn(json, fields)` find the old model, `getTo()` is the new one. The callback runs on the thread of the user in the transaction of the
whole replacement. It changes only what the current user owns, saves it without a new date (`saveWithoutModification`) and returns
how many references it replaced. An exception takes back the whole replacement, also in the other areas.

An open window of a plugin that shows a chosen model must not write the old one back when it saves something else: set the model only
when the user picked another one.

## The areas

| Area (`ModelScope`) | What is replaced | In use when |
|---|---|---|
| `BookModelScope` | `Manuscript.ai` and `autoAnnotateModel` of every book, also the working copies of the agents; `UserSetting.defaultModel` and `defaultAnnotateModel` | an agent holds the lock of a book with the model, or a generation runs for it |
| `AgentModelScope` | `aiUuid` of the model profiles of every agent; for an administrator `AppSettings.helpAiUuid`, when the new model is their own | the run of an agent with the model holds its lock (`AgentRunStatus.holdsLock`) |
| `ExtensionModelScope` (platform) | what the replacers of the loaded extensions replace | |

`ModelReplacementService` (platform) refuses a model in use with a `ModelInUseException`, whatever areas are chosen: besides the uses of the
areas, a request on its way or waiting at the `AIGate`, and a run that asked the model and still works. A book in which a model is
replaced is saved with `ModelReferenceService.saveBook`, which refuses a book an agent works on and leaves its date.
