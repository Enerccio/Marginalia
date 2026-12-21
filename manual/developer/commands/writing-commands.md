---
label: Writing commands
order: 90
covers:
  - marginalia/src/main/java/com/github/enerccio/marginalia/domain/traits
  - marginalia/src/main/java/com/github/enerccio/marginalia/domain/service/impl/commands
  - marginalia/src/main/java/com/github/enerccio/marginalia/utils/CommandUtils.java
  - marginalia/src/main/java/com/github/enerccio/marginalia/domain/service/command/CommandScope.java
  - marginalia/src/main/java/com/github/enerccio/marginalia/domain/service/CommandScopes.java
  - marginalia/src/test/java/com/github/enerccio/marginalia/command
verified: e0da0ccf9
---

# Writing commands

This page shows how to add commands, in the application and in a plugin. Read [Commands](index.md) first for the model.

## A suite

A suite is a plain class (no interface, no base class) with public methods annotated with `@Command`:

```java
public class DiceCommands {

    @Command(commandName = "roll", humanNameText = "Roll a die",
            descriptionText = "Rolls a die with the given number of sides (6 when omitted).",
            llmDescriptionText = "Returns a random integer from 1 to the number of sides. No side effects.",
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            signature = @CommandParameterSignature(
                    @CommandParameter(name = "sides", type = Integer.class, descriptionText = "Number of sides")),
            returns = @CommandReturn(name = "result", type = Integer.class, descriptionText = "The number rolled"))
    public void roll(CommandContext context) {
        int sides = context.get("sides", Integer.class);
        context.setReturn(ThreadLocalRandom.current().nextInt(sides) + 1);
    }

    @Command(commandName = "roll", humanNameText = "Roll a die",
            descriptionText = "Rolls a die with the given number of sides (6 when omitted).",
            llmDescriptionText = "Returns a random integer from 1 to the number of sides. No side effects.",
            dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
            signature = @CommandParameterSignature,
            returns = @CommandReturn(name = "result", type = Integer.class, descriptionText = "The number rolled"))
    public void rollSix(CommandContext context) {
        context.setReturn(ThreadLocalRandom.current().nextInt(6) + 1);
    }
}
```

`/roll` and `/roll 20` now work. The two methods are two forms of the command `roll`: the same name and human name, a
different signature. Typing `/roll 20` is text; because the parameter is `Integer.class` the text is converted, and
`/roll many` fails with a notification instead of calling the method.

Rules to remember:

- The method is `public void` and takes only the `CommandContext`. Anything else makes `registerCommands` throw.
- Fill in `description` (for the user, shown in the list and the help) and `llmDescription` (for an agent: what it does,
  when to use it, whether it has side effects). See [Texts](#texts) for how they are given.
- Declare `returns`. The help shows it. `void.class` is the default.
- Declare `dataSeverity`, see [Data severity](#data-severity). The default is `DESTRUCTIVE`; a command that does not change
  or remove anything that exists says `NON_DESTRUCTIVE`.
- No signature means **any arguments**: the objects are in `context.getPositional()`. Use it for commands like echo, or when
  the arguments are truly free-form. A declared signature that fits always wins over the any-form.
- An argument of type `Object.class` is "any" and also accepts a list of objects, passed as one argument.
- A parameter can say more for an agent (it is the schema of the function, see [Commands as functions](../agents.md#commands-as-functions)):
  `optional = true` (it may be left out), `defaultValue = "0"` (text, converted to the type), `allowed = {"short", "long"}` (an enum type needs
  none, its constants are the values) and, for a number, `min = "1"` and `max = "200"` (text too; they are the `minimum` and `maximum` of the schema, and a value outside them
  is refused with a message that names the limit - say them when the command would clamp or fail on such a value). Give a parameter a `defaultValue` when the command reads it as a primitive or
  would fail on `null`: the form an agent calls is the shortest one that has all the arguments it passed, so a parameter it left out of a longer form is `null` unless it has a default. Without `optional` a parameter is required when every form of the command has it, so with a ladder of forms
  that each add a parameter only the first ones are required. The command line ignores all of them.
- A parameter of the type `LLMAttachment[]` takes **images** for the model the command talks to (the Lore Generator's `generate-lore-entry` has one, `images`).
  An agent passes paths of image files of its workspace and the command gets the attachments (see [Images](../agents.md#images)); the command line can't
  convert text to attachments, so keep such a parameter in a form of its own at the end of the ladder, `optional = true`.
- The suite is **stateless**. Do not keep the book, the user or the result in a field. See [Statelessness](index.md#statelessness).

## Texts

Every text a command shows is given in two ways: as a localization key, resolved in the language of the user every time
it is shown (`CommandText.get(loc)`), or as a plain text, for an extension that brings no translations and shown as it is.

| Localized (text annotation)        | Plain text                          | Used for                                                     |
|------------------------------------|-------------------------------------|--------------------------------------------------------------|
| `humanName`                        | `@Command.humanNameText`            | Name shown to the user (required: one of the two)            |
| `description`                      | `@Command.descriptionText`          | What the command does, for the user                          |
| `llmDescription`                   | `@Command.llmDescriptionText`       | What it does and when to use it, for an agent                |
| `parameters` (by parameter name)   | `@CommandParameter.descriptionText` | What the parameter is, in the help                           |
| `returns`                          | `@CommandReturn.descriptionText`    | What the returned value is, in the help                      |

The plain texts are elements of `@Command` and its nested annotations. The keys are in a second annotation on the same
method, a **text annotation**: an annotation element holds one enum type, so each layer has its own, typed with its own
key enum and marked with `@CommandTextSource`, and the registry finds it by that mark and reads its elements by name.
The application's commands use `@MarginaliaCommandTexts` (`M_L` keys, a parameter's text is a
`@MarginaliaParameterText`), the platform's `@CommandTexts` (`L` keys, `@CommandParameterText`):

```java
@Command(commandName = "scan-phrases", async = true, dataSeverity = CommandDataSeverity.NON_DESTRUCTIVE,
        signature = @CommandParameterSignature({@CommandParameter(name = "from", type = String.class),
                @CommandParameter(name = "to", type = String.class)}),
        returns = @CommandReturn(name = "result", type = String.class))
@MarginaliaCommandTexts(humanName = M_L.LABEL_COMMAND_SCAN_PHRASES,
        description = M_L.DESC_COMMAND_SCAN_PHRASES,
        llmDescription = M_L.DESC_COMMAND_SCAN_PHRASES_LLM,
        parameters = {@MarginaliaParameterText(name = "from", description = M_L.DESC_COMMAND_SCAN_PHRASES_FROM_PARAM),
                @MarginaliaParameterText(name = "to", description = M_L.DESC_COMMAND_SCAN_PHRASES_TO_PARAM)},
        returns = M_L.DESC_COMMAND_SCAN_PHRASES_RETURN)
public void scanPhrases(CommandContext context) { ... }
```

The keys go to `M_L` and the `MarginaliaLocalizationBundle*` classes as usual. A layer above the platform that has
commands declares its own text annotation the same way: the elements `humanName`, `description`, `llmDescription`,
`returns` (arrays of its keys) and `parameters` (an array of an annotation with `String name()` and a `description()`
array of keys), and `@CommandTextSource` on the annotation type. The identifiers (`commandName`, a parameter's `name`,
the return `name`) are not texts and stay strings.

The elements are arrays only so that "not given" can be told from "given" (the default is the empty array); write the value
alone: `humanName = M_L.LABEL_X`, `humanNameText = "X"`. The human name needs one of the two; the other texts are optional.
`registerCommands` throws `IllegalArgumentException` naming the method for: both texts of a pair, more than one element,
none for the human name, two text annotations on one method, a text annotation without one of the elements, a
parameter text whose name is not in the signature, or a parameter described twice. The registry keeps each text as a
`CommandText` (`key()`, any `LocalizationKey`, or `text()`, `isEmpty()`, `get(...)`); an annotation element needs an
enum constant, so use `M_L.X` directly there, not a constant that holds it.

The variables of a template's data are described the same way: `@MarginaliaTemplateDescription(loc = M_L.X)` on the
field or its getter (`@LocalizedTemplateDescription` with an `L` key for the platform's), both marked
`@TemplateDescriptionSource` and read by `LocalizedAnnotations.templateDescription`.

## Data severity

`dataSeverity` tells the user, and later an agent, whether the command changes or removes data that exists:
`CommandDataSeverity.DESTRUCTIVE` (the default, also for a command that says nothing) or `NON_DESTRUCTIVE`.

- Use `NON_DESTRUCTIVE` for commands that read, compute or only **add** (a backup, a new entry). Nothing that was there
  before changes.
- Leave `DESTRUCTIVE` for everything that replaces, deletes, overwrites or moves existing data (search and replace, delete,
  restore, import over a book). When in doubt it is destructive: the safe assumption costs only a red label.
- All forms of one command share the value; `registerCommands` throws when they differ.
- It is information. The service does not ask or refuse because of it, so a destructive command that has no preview still
  asks itself, see [Asking the user](#asking-the-user).

### Read only commands

`@Command(readOnly = true)` declares that the command changes nothing (no book, lorebook, or data of an extension); the default is `false`, so a command that does not say is taken to change data. The runner of an agent takes an
automatic checkpoint before a round in which a call may change something, and a round of read only commands needs none. All forms of one command share the value (`registerCommands` throws when they differ),
`CommandDefinition.readOnly()` returns it. All the read commands of the app and the `get-` / `list-` commands of the Arc Outline and the Character Tracker declare it.

### Commands in macros

`@Command(availableInMacros = true)` lets a template run the command with the {%{`{{command::name::argument}}`}%} macro (see
[Templating & macros](../templating.md#macros-that-run-commands)). It is a promise that the command only reads and answers
at once with text, so `registerCommands` refuses it unless `readOnly` is set too: a template can come from an imported
lorebook and must never change data. All forms of one command share the value, `CommandDefinition.availableInMacros()`
returns it. The command gets the book of the generation as its scope (`CommandScopes.forManuscript`, nothing can be asked: a
`confirm` answers no), and what it sets with `setReturn` is the text of the macro (a JSON element is printed as it is; `null`
prints nothing). An `async` command is waited for, up to two minutes. The Character Tracker's `character-tracker-map` is the
example.

### Batch policy

`@Command(batch = BatchPolicy.SINGLE)` says that an agent should call the command **alone** in its answer: the calls after it
are not made, and one that comes after other calls waits for an answer of its own. Use it for a command that is long or costly
(one that makes a call to a model: `next`, `swipe`, the generators of extensions) or whose result the agent should read before it
goes on. The default is `BatchPolicy.BATCHABLE`. It is advice about use, not a claim about what the command does (that is
`readOnly`); the runner follows it unless the agent is set to *All together, ignore the batch policies*. Declare it the same on all
forms of a command (unlike `readOnly`, `registerCommands` does not compare it), and `@LLMFunction(batch = ...)` does the same for the tools of the application itself. The user sees it as the **Batch**
column (*Together* / *Alone*) in the commands of an agent.

### Available for agents

`@Command(availableForAgent = false)` keeps a command from agents (the default is `true`). Use it for a command that only
makes sense for the user at the book window, such as `/take-backup`, which backs up the book the user has open: an agent works on
a copy, and its backups are the checkpoints. A command that is not available is not in the allowlist editor of the agent dialog,
is never turned into a function for the model (`CommandFunctions`, even when the allowlist of an older agent names it) and is not
offered in the command box of the console; the user still runs it from the command bar. All forms of one command share the value
(`registerCommands` throws when they differ), `CommandDefinition.availableForAgent()` returns it. It is independent of the
severity, and such a command needs no `llmDescription`.

### Linked commands

`@Command(linkedCommand = {"generate-names", "other"})` names the commands that only make sense together with this one, such as a
`list-...` command whose result the other command accepts. Any number can be given, as an array or as one text with the names
separated by commas (`linkedCommand = "a, b"`). Declare the link on both sides to have the commands always together (the Name
Generator and the Name Provider do: `list-name-categories` and `generate-names`, `list-real-name-lists` and `pick-real-names`). An agent
gets a command only with all its linked commands: `CommandLinks.close` completes an allowlist with them (the allowlist editor ticks
and clears them together, and an agent saved before the link existed gets them when its list is read, so nothing has to be migrated),
and `CommandLinks.resolve` also drops a command whose linked command is not registered or not available for agents. `CommandFunctions`,
the console commands and the commands of a model profile go through `resolve`. The link is the same for all the forms of a command
(`registerCommands` throws when they differ), a command can't link itself, and `CommandDefinition.linkedCommands()` returns the names.
For the functions of `@LLMFunction` the same is `linkedTool` (by function name): a `FunctionSet` offers a function only while all its linked
tools are in the set, and they appear when the set with them is added with `and`.

The label is shown by the command bar in the list and in the help, with an explanation as its tooltip; the texts are the keys
`LABEL_COMMAND_DESTRUCTIVE`, `LABEL_COMMAND_NON_DESTRUCTIVE`, `HELP_COMMAND_DESTRUCTIVE` and `HELP_COMMAND_NON_DESTRUCTIVE`,
carried by `CommandDataSeverity.getLabel()`/`getDescription()`.

## Reading the current state

```java
@Command(commandName = "book-title", humanNameText = "Title of the open book", returns = @CommandReturn(name = "title", type = String.class))
public void title(CommandContext context) {
    Manuscript book = CommandScope.of(context).getManuscript();
    if (book == null) {
        context.fail(new IllegalStateException("No book is open"));
        return;
    }
    context.setReturn(book.getName());
}
```

`CommandScope.of(context)` is the scope of the book (`context.getScope()` itself is the platform's `BaseCommandScope`, which only knows `isAgent()` and `confirm`). `getManuscript()` returns `null` when nothing is open (no workspace yet, no book). The same code works in the desktop and in
the phone layout and for an agent, whose scope is its working copy (see [The scope](index.md#the-scope)); a command that must work for
agents takes the book from the scope and does not go through the workspace or the open window itself. An item that is given to the command
(a part, a lorebook, an entry) is found with `CommandScope.of(context).resolveMessage(uuid)` and its siblings, which keep the command inside the book.
Use the services for data; they check ownership of the current user.

A command that reads or writes lore keeps to the content rating limit of its caller, `CommandScope.of(context).getRatingLimit()`
(`null` for the user at the command bar): the lorebooks above it are not there for it (`ContentGate.visible`), of the entries it reads
only those `visibleAt(limit)` and their text `getText(limit)`, and it writes a section by its name and leaves the sections it does not
see as they are. The lorebook commands of the application do this in `LorebookReadSupport` / `LorebookWriteSupport` (the `Lore` of a
call), see [The scope](index.md#the-scope).

## Failing

A synchronous command can throw; the caller gets a `CommandException` with the exception as its cause. `fail` does the same
and is the way for code on another thread. A message intended for the user goes into the exception message – the command
bar shows it in a notification.

## Asynchronous commands

Set `async = true` when the command takes time or waits for something. Such a command:

- runs on a worker thread, never blocks the UI,
- may answer later, from any thread, with `setReturn` (or `fail`),
- **must check `context.isTerminated()`** in its loops and return at once when it is true, because the user can press
  **Stop** in the progress window.

```java
@Command(commandName = "slow", humanNameText = "Slow job", async = true)
public void slow(CommandContext context) {
    for (int i = 0; i < 100; i++) {
        if (context.isTerminated() || Thread.currentThread().isInterrupted()) {
            return;
        }
        doOneStep(i);
    }
    context.setReturn("done");
}
```

A part of the work that can't be abandoned (a transaction that is being written) is marked with
`context.setUninterruptable(true)`; the **Stop** button is disabled and cancelling does nothing until you set it back to
`false`. See [Uninterruptable runs](index.md#uninterruptable-runs).

Tell the user what is going on with `context.setStatus("Taking a backup of Dune")` (the main line) and
`context.setSubStatus("Chapter 3 of 12")` (the detail under it); they appear in the progress window. Set them as the work
advances, `null` clears a line.

`progressInStory = true` is for a command that generates a part of the story and shows it there itself, through
`CommandScope.of(context).getGenerationView()` (see [The command bar](command-bar.md#running-and-asynchronous-commands)): the bar of the
story then opens no progress window for it. Only the core's `next`, `swipe` and `regenerate` use it; it requires `async`.

Blocking calls (`Thread.sleep`, a network call) are interrupted when the run is cancelled; let the `InterruptedException`
end the command or set the interrupt flag again and return. A command that is stopped should not call `setReturn`; if it
does, the call is ignored.

## Registering

### The application

Add the suite in `impl.commands.BuiltInCommands.install` (a bean of the application; the command framework itself registers nothing):

```java
commandService.registerCommands(new BackupCommands());
```

The application's suites are plain objects, not Spring beans, and are created with `new`; one that needs services is
`@Configurable` and gets them `@Autowired`, like the UI classes (`BackupCommands`). Keep the logic in services and
make the command a thin adapter that reads the current state through `CommandUtils`.

### A plugin

The plugin gets the `CommandService` injected into its (`@Configurable`) extension and registers the suite in
`onExtensionLoad`:

```java
@Configurable
public class DiceExtension implements ApplicationExtension {

    @Autowired
    private CommandService commandService;

    private final DiceCommands commands = new DiceCommands();

    @Override
    public void onExtensionLoad(Bundle bundle, OsgiService parentService, ExtensionService extensionService) {
        commandService.registerCommands(commands);
    }

    @Override
    public void onExtensionUnload(Bundle bundle, OsgiService osgiService, ExtensionService extensionService) {
        commandService.unregisterCommands(commands);
    }
}
```

Keep the suite instance in a field: `unregisterCommands` takes the registered object. Unregistering in
`onExtensionUnload` is required – the service does not track bundles, and a command left behind would keep the class
loader of the unloaded bundle alive. `registerCommands` throws when a name is taken, so give plugin commands a prefix
(`dice-roll`) unless the name is meant to be shared.

## Running a command from code

```java
CommandRun result = commandService.executeLine("/roll 20");   // a CompletableFuture<Object>; also getStatus()
Object value = result.get();                         // blocks; fine for a synchronous command
commandService.execute("roll", Map.of("sides", 20)); // by name
commandService.executePositional("roll", List.of(20));
```

Add `true` as the last argument (`executeLine("/x", true)`) to start the run uninterruptable; a command that is
uninterruptable and calls another asynchronous one passes `context.isUninterruptable()`.

Do not block the UI thread on an `async` command: use `whenComplete` and `ui.access(...)`. To stop it, cancel the future.

## Testing

Commands are plain classes, so they are tested without the application: create a `CommandServiceImpl`, register the
suite and run it (see `CommandServiceTest` and `CommandDispatchTest` in `src/test/.../command`).

```java
CommandServiceImpl commands = new CommandServiceImpl();
commands.registerCommands(new DiceCommands());
assertThat(commands.executeLine("/roll 1").get()).isEqualTo(1);
commands.destroy();   // stops the worker pool
```

Test the dispatch (every form), the failure of a bad argument, and for an `async` command that cancelling the future ends
the work: assert `isTerminated()` becomes true and the worker returns. `CommandUtils` returns `null` outside a session, so
a test of a command that reads the workspace needs the request attributes (see `CommandUtilsTest`).

## Asking the user

A command that changes data without a preview asks first. `context.confirm(question)` asks whoever called the command: the user gets a
yes/no dialog in the UI of the book window, on top of the progress window (so over its Stop button), the command waits on the worker thread
and gets `false` for no, when the run is stopped meanwhile or when there is no window; an agent is not asked again and gets yes (the
[destructive mode](../agents.md) of the agent decided when it called the command). Declare the command uninterruptable
only after the answer. `/search-replace-parts` and `/search-replace-lore-entries` (`SearchReplaceChatMessageCommand`,
`SearchReplaceLoreEntryCommand`) are the examples; their `confirm` method is a hook that tests override.

![The question of /search-replace-parts](../../images/command-confirm.png)

## Checklist

- [ ] Each form has `description`, `llmDescription` (as keys of the text annotation when the texts are translated), `signature`, `returns`.
- [ ] Each command declares `dataSeverity` (`NON_DESTRUCTIVE` only when nothing that exists is changed or removed).
- [ ] The suite has no state of a run or a user in fields.
- [ ] `async` commands look at `isTerminated()`.
- [ ] A plugin unregisters its suites in `onExtensionUnload`.
- [ ] The user guide or the plugin's documentation lists the command and its arguments.
- [ ] `CHANGELOG.MD` mentions new commands.
