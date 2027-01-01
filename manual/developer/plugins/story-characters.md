---
label: Characters of a book
order: 68
covers:
  - marginalia/src/main/java/com/github/enerccio/marginalia/extensions/StoryCharactersRegistry.java
  - marginalia/src/main/java/com/github/enerccio/marginalia/domain/service/CharacterNamesService.java
  - marginalia/src/main/java/com/github/enerccio/marginalia/domain/service/impl/CharacterNamesServiceImpl.java
  - marginalia/src/main/java/com/github/enerccio/marginalia/ui/dialogs/CharacterNamesDialog.java
verified: 3980289ff
---

# Characters of a book

The application keeps no characters of its own. An extension that does offers them through `StoryCharactersRegistry`, so the application and
other extensions know their **exact names**. The Character Tracker is the provider; the Planner, the turn details of the Converter and the
prompt of its wand use them.

## Offering the characters

```java
@Autowired
private StoryCharactersRegistry storyCharacters;

public void onExtensionLoad(Bundle bundle, OsgiService parentService, ExtensionService extensionService) {
    storyCharacters.register(bundle.getSymbolicName(), book ->
            List.of(new StoryCharactersRegistry.StoryCharacter("Anya of the Silent Radiance", "a priestess who lost her voice")));
}

public void onExtensionUnload(Bundle b, OsgiService parentService, ExtensionService extensionService) {
    storyCharacters.unregisterAll(b.getSymbolicName());
}
```

The description says in a line who the character is, so that a model can tell two similar names apart; it may be empty. A provider that throws
is logged and left out.

## Using them

| Method | |
|---|---|
| `isActive()` | Whether a provider is registered. What needs characters is not offered otherwise. |
| `characters(book)` | The characters in the order of the registrations, each name once (the first wins), texts in one line, blank names left out. |
| `describe(book)` | The same as lines for a prompt, `- name: description`; empty when there are none. |

## Matching names with a model

`CharacterNamesService` lets a model rewrite the point of view and present characters of scenes to these names. A `Scene` is an id of the
caller, a title for the author and the two fields; `match(book, scenes, ai, protocol, namesOnly, instructions, callback)` sends only the
`unmatched` ones, 20 in a request, one request after another, and asks for a structured answer (an answer that does not fit the schema is asked for
again as often as the AI's retries say). With `namesOnly` the notes around the names are dropped, otherwise they stay. The result is a list of
`Change`s: a field that was empty stays empty, one the model emptied stays as it was, a scene that was not asked for is ignored. Stopping it or
a failure keeps what was found until then. Nothing is saved by the service.

`CharacterNamesDialog.open(loc, book, scenes, model, apply)` is the whole window for it (the model, *Keep only the names*, extra instructions,
the progress, the table of the changes); `apply` gets the changes the author left ticked and returns how many it made. An extension can open it for
its own scenes. The registry is one bean for the whole JVM: **tests that register a provider must unregister it**.
