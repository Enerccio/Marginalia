---
label: Inference providers from a plugin
order: 62
covers:
  - marginalia/platform/src/main/java/com/github/enerccio/llm/commons/extensions/ExtensionAIFactory.java
  - marginalia/platform/src/main/java/com/github/enerccio/llm/commons/extensions/ExtensionAIForm.java
  - marginalia/platform/src/main/java/com/github/enerccio/llm/commons/domain/model/impl/ExtensionAI.java
  - marginalia/platform/src/main/java/com/github/enerccio/llm/commons/domain/service/InferenceServices.java
  - marginalia/platform/src/main/java/com/github/enerccio/llm/commons/domain/service/InferenceSession.java
  - marginalia/platform/src/main/java/com/github/enerccio/llm/commons/domain/service/UsageContext.java
  - marginalia/platform/src/main/java/com/github/enerccio/llm/commons/domain/service/impl/InferenceServicesImpl.java
  - marginalia/platform/src/main/java/com/github/enerccio/llm/commons/ui/dialogs/AIDialog.java
  - marginalia/platform/src/main/java/com/github/enerccio/llm/commons/utils/AITypes.java
  - marginalia/src/main/resources/migration/V14__extension_ai.sql
  - marginalia/commons-extensions
verified: f3b2ecb3b
---

# Inference providers from a plugin

A plugin can bring a model API of its own. The user then creates an AI of the type **Extension**, chooses the
provider of the plugin in the AI dialog, and the AI works like an OpenAI-compatible one: books use it, it is shared and
limited, its usage is counted. The
[Google Gemini](https://github.com/Enerccio/llm-vaadin-commons-extensions/tree/master/google-genai) extension (in llm-vaadin-commons-extensions, the submodule
`marginalia/commons-extensions`; it needs only the platform) is the
worked example, [Anthropic Claude](#the-anthropic-claude-plugin) a second one and [xAI Grok](#the-xai-grok-plugin) a third, without an SDK.

```mermaid
flowchart LR
    Plugin["plugin<br/>ExtensionAIFactory"] -->|registerExtensionFactory| IS["InferenceServices"]
    Dialog["AIDialog<br/>type Extension"] -->|getExtensionFactories| IS
    Dialog -->|createForm| Form["ExtensionAIForm<br/>(tab of the dialog)"]
    Form -->|apply| AI["ExtensionAI<br/>extensionId + settings"]
    Gen["generation, summaries..."] -->|forAI| IS
    IS -->|createInferenceService| Plugin
    Plugin --> Svc["InferenceService<br/>(cached in the AI)"]
```

## The pieces

| Piece | What it is |
|---|---|
| `AIType.EXTENSION` | The type of such an AI. Stored as an ordinal like the others (1), so it must stay the last value. |
| `ExtensionAI` (`ais_extension`) | An `AI` subclass with **one column**, `extensionId`. Everything else the provider needs lives in `getSettings()`: the object under the key `extensionId` of the [dynamic attributes](extended-attributes.md), so there is no migration for it and it travels with the AI. |
| `ExtensionAIFactory` | What the plugin registers: its `getExtensionId()`, a `getName()` for the user, `createInferenceService(ExtensionAI)` and `createForm(ExtensionAI)`. |
| `ExtensionAIForm` | The settings of the provider in the *Per Type Settings* tab of the dialog: `getComponent()`, `validate()` and `apply(ExtensionAI)`. |
| `InferenceServices` | `registerExtensionFactory` / `unregisterExtensionFactory`, `getExtensionFactory(id)` and `getExtensionFactories()`, and `forAI(ai)`, which asks the factory of an `ExtensionAI`. |

The extension id is stored in every AI of the provider and never changes: use the symbolic name of the bundle
(the Google plugin uses `google-genai`).

## Registering

Register the factory in `onExtensionLoad` and take it back in `onExtensionUnload`, like the other registrations
(see [Plugin basics](overview.md)):

```java
@Configurable
public class MyExtension implements ApplicationExtension {

    @Autowired
    private InferenceServices inferenceServices;

    private MyFactory factory;

    @Override
    public void onExtensionLoad(Bundle bundle, OsgiService parentService, ExtensionService extensionService) {
        factory = new MyFactory(inferenceServices, parentService.createLogger(bundle));
        inferenceServices.registerExtensionFactory(factory);   // IllegalStateException when the id is taken
    }

    @Override
    public void onExtensionUnload(Bundle bundle, OsgiService parentService, ExtensionService extensionService) {
        inferenceServices.unregisterExtensionFactory(factory);
        factory.close();                                        // HTTP clients, threads
    }
}
```

## The settings form

`createForm` is called by the AI dialog each time the user picks the provider (and when an existing AI is edited), with
the `ExtensionAI` being edited, or a new one that only has the extension id. The form reads the AI's
`getSettings()` and builds its fields (a `FormLayout` is the usual root; use `@Configurable(preConstruction = true)` to
get `Localization` into the constructor). The dialog:

- calls `validate()` before it saves or tests, and does not go on when it returns `false` - the form tells the user
  why (a notification);
- calls `apply(ai)` on the AI it saves, and on a throw-away copy (a deep copy of the attributes with the values of the
  dialog, no id) when the user clicks **Test Connection**, which runs `testConnection()` of the service the factory
  creates for the copy. A form that lists models (a **Refresh** button) can create a service for such a copy itself and
  close it afterwards.

The general settings of the AI (name, context and response size, jailbreak, reasoning) stay with the dialog; the
service reads them from the `AI` (`getMaxContext()`, `getEnabledReasoning()`, `getReasoningEffort()`...) and the
protocol (`TokenLimits`).

### Secrets

The attributes are **not encrypted**. Keep an API key with `inferenceServices.protectSecret(key)` (AES with the
installation key, the same as the API key column of an OpenAI-compatible AI) and read it with `revealSecret`, which
returns `null` for a key from another installation. Never show a stored key: disable the field and offer a **Reset**
button, as the bundled forms do.

## The inference service

`createInferenceService(ai)` returns an `InferenceService`. `InferenceServices.forAI` calls it **once** and keeps the
service in the AI (`ExtensionAI.getInferenceServiceFactory()` remembers which factory made it), exactly as for an
OpenAI-compatible AI. Saving the AI in the dialog clears the cache (`setAiType`), so new settings reach the next service.
Read the settings in the constructor: the service is not rebuilt per request.

The core calls a service for many things (the generation, summaries, other plugins), so implement all of
`InferenceService` that your API can do and throw `UnsupportedOperationException` for the rest, as the defaults do.
What a service has to take care of itself, because nothing above it does:

| | |
|---|---|
| **Limits** | Call `AILimitService.check(ai, promptTokens, responseTokens)` at the start of `stream` and `infer`, in the caller's thread: it throws `InferenceException` (`NOT_AVAILABLE`, `LIMIT_REACHED`) when an administrator's limit for the user forbids the request. |
| **Unmetered requests** | Read `UnmeteredScope.isActive()` once, in the caller's thread, when the request starts. When it is true the application asks on its own account (the help assistant with an AI that is not shared or has no *Apply limits*): skip `AILimitService.check` and do not call `UsageService.record` for that request, however many rounds and threads it takes. |
| **Book of the request** | Read `UsageContext.current()` once, in the caller's thread, when the request starts (the id of the book the caller opened with `UsageContext.open(book)`, null for none) and keep it with the request; where the service calls `UsageService.record` in its own threads, open `UsageContext.open(book)` around the call, so the tokens count for the book (its writing statistics) as well as for the user and the AI. The plugin of a feature that asks a model about a book opens the scope itself around its call. |
| **Generation time** | The same book id decides the time of the book's generation (the writing statistics): around each request, from before it is sent to the end of the answer, the stop or the failure, take `ActivityTracker.generate(book)` and close it (try-with-resources for a call that returns the whole answer; for a stream, close it in the one place every ending goes through, where the usage is recorded). Only when the request is metered; `ActivityTracker.NONE` registers nothing, and the field can be `null` in a test without the application. The `anthropic` and `google-genai` plugins do it on every request path. |
| **Session id** | Call `InferenceServices.currentSessionId()` once, in the caller's thread, when the request starts (the [`InferenceSession`](../services.md#models) the caller opened is that thread's) and send a non-null answer in the header `InferenceSession.HEADER` (`X-Session-ID`) with every round of the request; the Anthropic plugin puts it on the request params, the Google plugin in the `HttpOptions` of the call. It is a hash of the user and the kind of work that a server or proxy with a prompt cache can use, and ignored by one that does not. The factory hands `inferenceServices::currentSessionId` to the service. |
| **Usage** | Call `UsageService.record(ai, prefill, generated)` once per request, whichever way it ends, with the numbers the API reported (otherwise your own estimate - `TokenizerService.countTokensApprox`). It needs the user: capture `ThreadCopyRequestAttributes.create()` in the thread that calls `stream`/`infer` and run the recording in `InRequestScope`. |
| **Errors** | Fail with `InferenceException` and the right `Type` (authentication, rate limit, context overflow...): the application has a localized text for each and `InferenceErrors.describe` adds the provider's message. Anything else is shown as an internal error. |
| **Agents** | The runner of an [agent](../agents.md) asks with `InferenceService.round(payload, protocol, functions, callback)`: one request, the text, the reasoning and the calls the model wants made handed to `onRound` (they are **not** called) with a `RoundUsage` (tokens, and a `RoundStats` of what is known: the cache, the reasoning, the time, why it ended; -1 or null for what the provider does not tell). The default throws `UnsupportedOperationException`, so a service that does not implement it can not be given to an agent. |
| **Callbacks** | `stream` hands chunks one at a time: call `onChunk(controller, type, text)` and wait for `controller.continueInference()` before the next, then `onCompletion()`. `ChunkType.REASONING` is the thinking, shown apart from the answer. Check `callback.isDead()` and the `CancellationToken` between chunks and end with `onCancel()`. Cut a blocked read short by cancelling the HTTP call when the token is cancelled (the Google plugin does it with an OkHttp interceptor). |
| **Thinking sent back** | The setting **Send the thinking back** (`OpenAICompatible.reasoningPassthrough`) belongs to the OpenAI-compatible provider and is not shown for the type Extension: `OpenAICompatibleInferenceService` adds the `reasoning` of an assistant `LLMChatMessage` to the request as `reasoning_content` (`reasoningInTurn` says the answer is of the current turn, which `Between tool calls` needs). A provider of a plugin decides for itself what its API wants back: the Anthropic and Google plugins send the signed thinking blocks and thought signatures, which travel with the calls in `LLMToolCall`'s signature. |
| **Listeners** | While a listener watches the requests (`InferenceSession.addListener`, see [Models](../services.md#models); the job log of the application installs one at startup, so always), `InferenceServices.forAI` returns your service wrapped in `ObservedInferenceService`, in `PlacedInferenceService` when the AI places parts of the request (`PromptPlacements.needed`: images before the text, function definitions or a rule, consecutive messages of one role merged, see [Services](../services.md#models); the payload you get is a copy with them in place), and always in `GatedInferenceService` (the connections of the AI, see `AIGate` in [Services](../services.md#models), and the [GPU lock](gpu-locks.md) of the AI, `AI.gpuLock`, which it takes after the connection; the AI dialog shows the lock for an extension AI too); a service has nothing to do for either, but must not rely on `forAI` returning its own class: `forAI(ai).unwrap(MyService.class)` reaches it (the token counting of `anthropic` and `google-genai` does). A request of yours may be sent later, from another thread, with the caller's request scope, usage, session and job restored; a tool loop inside your `stream` must call the functions through `FunctionSet.call` (it gives the connection back while they run). |
| **Functions** | When a `FunctionSet` is passed, offer its definitions, run the calls the model makes with `FunctionSet.call(...)` (asynchronously, in the request scope), report each with `onFunctionCall`, ask again with the results, up to `MAX_FUNCTION_ROUNDS`. See `callFunctions` in the Google plugin. |
| **Tokens** | `countTokens` is called very often (every part of the prompt): do not make a request for it per call. `TokenizerService.countTokensApprox` is local. A provider with real tokenizers (several, or a different one per URL) overrides `ExtensionAIFactory.createTokenizerResolver()` and calls `TokenizerService.countTokens(ai, text)` from `countTokens`. The `TokenizerResolver` gives each of its AIs a `TokenizerKey` (`TokenizerKey.of(id)` or `TokenizerKey.of(id, secret)`, which keeps only an HMAC fingerprint of the secret; AIs with an equal key share the tokenizer that worked) and the `TokenizerStrategy` list to try for it; a provider whose API counts images too returns `ImageTokenizer`s from `imageChain` (default none: the application estimates images by their pixels, `TokenizerService.countImageTokens`), each may throw to fall back to the estimate. It is asked for the AIs of the provider only, once per registered factory. `countTokens` is also called inside read-write transactions (they hold the database write lock): `TokenizerService` counts approximately there, a provider that does not use it must not make a slow request in `countTokens`. |

**Images of the lore.** A multimodal AI (`isMultimodal()`) gets the images of the activated lorebook entries as image
attachments (`LLMAttachment`): of a user message of their own after the system prompt (answered by a short assistant
message) or of the final user message, see [Generation pipeline](../generation-pipeline.md). A provider needs nothing
for it beyond sending the image attachments of any message, in the order the message gives: the parts of
`LLMChatMessage.getAttachmentsBeforeText()`, the text, then `getAttachmentsAfterText()` (the images come first when the AI's
*Image placement* is *Before the text*; the `anthropic`, `google-genai` and `grok` plugins do it). Only the OpenAI-compatible
service also writes the attachments of a *system* message (`AI.getImagePlacement()` `SYSTEM`, `toSystemMessage`); the AI
dialog offers that placement for the OpenAI-compatible type only, so an extension provider never gets it.

**Function definitions and the rule.** The AI settings *Function definitions* and *Function call rule* are applied before your
service sees the request (`PlacedInferenceService`, see Listeners): the definitions written into the latest user message and the
rule are already in the text of the messages. Send the `FunctionSet` as tools as always.

## Tokenizers for OpenAI-compatible AIs

A plugin that is not a provider can still bring a tokenizer for the AIs of the type OpenAI-compatible (a custom endpoint, a
model whose vocabulary tiktoken does not know). Implement `ExtensionTokenizer` (`getId`, `getName`, `countTokens(TokenizerKey,
String)`, optionally `accepts(TokenizerKey)`) and call `TokenizerService.registerTokenizer` in `onExtensionLoad`,
`unregisterTokenizer` in `onExtensionUnload`.

- The tokenizer is listed in the **Tokenizer** selector of the AI dialog (`TokenizerService.getChoices`, id `ext:<id>`) and
  is used by the AIs whose user chose it (`OpenAICompatible.tokenizer`, an extended attribute; null is automatic). Nothing
  is ever sent to it for an AI that did not choose it.
- It sees the `TokenizerKey` only: `key.id()` is the normalized endpoint and the model (`http://host:8080#model`), the API
  key and the other settings of the AI never reach it.
- `accepts(key)` is only a suggestion: the dialog preselects the first accepting tokenizer when the user creates an AI and
  has not chosen one. Existing AIs are never changed by it.
- An exception from `countTokens` makes the application count by the local estimate for that call. It is called often and
  in the middle of the work, so keep it quick. Inside a read-write transaction `TokenizerService` does not call it at all
  (it counts approximately, the transaction holds the database write lock).
- When the plugin is unloaded, the AIs that chose it keep the choice (the dialog shows it as *not loaded*) and count by the
  local estimate until it is loaded again.

A plugin that provides AIs does not use this: it counts in its `InferenceService`, or gives the application its own
resolver with `ExtensionAIFactory.createTokenizerResolver()` (see *Tokens* above).

## When the plugin is not loaded

AIs are rows in the database: the AI of an unloaded plugin stays in the list (`AITypes.label` shows its provider name, or
`Extension: <id>`) and works again when the plugin is loaded. In between:

- `InferenceServices.forAI(ai)` returns `null` and drops a service cached from the unloaded plugin; so it does when
  the plugin was loaded again meanwhile, because the cached service was made by the old factory: the next call asks
  the new one.
- `forAIOrThrow(ai)` throws `InferenceException` of the type `EXTENSION_UNAVAILABLE` ("The extension that provides this AI
  is not loaded...") and is what the generation steps and the summaries call. Code that has a sensible fallback (the
  token count in `StorySupport`) keeps using `forAI` and its `null`.
- The AI dialog opens such an AI with a notice instead of the form, saves the general settings and leaves the settings
  of the plugin untouched.

Unregistering does not stop the services that exist. Close what they hold in `onExtensionUnload` (the Google factory
keeps its services in a weak set and closes their clients) and let a closed service fail with
`EXTENSION_UNAVAILABLE`.

## The AI dialog

`AIDialog` offers the type **Extension** only while a factory is registered (or when the AI being edited is one).
The type of an existing AI cannot be changed, because the type decides the entity class. For the type Extension the
dialog shows a **Provider** selector - preselected when only one plugin provides AIs, read-only when editing - and, under
it, the form of the chosen provider and the **Test Connection** button. The methods that do this
(`addExtensionSettings`, `currentExtensionAI`, `testExtensionConnection`...) are `@PublicAPI` like the rest of the dialog.

## The Google Gemini plugin

`marginalia/commons-extensions/google-genai` uses the
[Google Gen AI Java SDK](https://github.com/googleapis/java-genai):

| Class | Role |
|---|---|
| `GoogleGenAiActivator`, `GoogleGenAiExtension` | Bundle start; the extension registers `GoogleGenAiFactory` and closes it on unload. |
| `GoogleGenAiFactory` | `google-genai`, "Google Gemini"; creates the services and keeps them (weakly) to close their clients. Its `createTokenizerResolver()` gives the AIs a `TokenizerKey` (`google-genai#<endpoint>#<model>` + the API key fingerprint) and one strategy that asks the service of the AI for `countTokensOnline`; `GoogleGenAiInferenceService.countTokens` goes through `TokenizerService.countTokens`, so the application's estimate takes over inside write transactions. The service remembers the answers (by the hash of the text) and stops asking Google for a minute after a failure. Its `imageChain` (`GOOGLE_COUNT_IMAGE_TOKENS`) counts an image with `countImageTokensOnline` (`models.countTokens` of a content with the image part alone), cached by the bytes, with the same pause. |
| `GoogleGenAiSettings` | The settings of an AI (`apiKey` encrypted, `model`, `baseUrl`, `requestTimeoutSeconds`, `maxRetries`, `safetyFiltersOff`) read from `ExtensionAI.getSettings()`. |
| `GoogleGenAiForm` | The fields, **Refresh** for the model list, validation, `apply`. |
| `GoogleGenAiInferenceService` | `stream`, `infer`, `round` (one request for an agent: not streamed, the calls are handed back and not made), function calls, JSON schema (`responseJsonSchema`), usage, limits, thinking (`ThinkingConfig`: a level for `gemini-3*`, a token budget for the others), safety settings, cancellation. |
| `GoogleGenAiMessages` | The payload as Gemini `Content`s: leading system messages are the system instruction, system messages later in the conversation become user messages, neighbouring messages of one role are one content, the results of the calls of one message are one content. |
| `GoogleGenAiErrors` | `ApiException` and IO failures as `InferenceException`. |

Two things in it are worth copying:

- **Thought signatures.** Gemini 3 refuses the next round of a function call unless the model's previous answer comes
  back with its thought signatures. The service therefore keeps the model's own `Content` (with the signature parts, without
  the thinking summaries) and puts it in front of the results of the calls, instead of rebuilding the turn from the
  `LLMToolCall`s.
- **Cancellation.** The SDK hides its HTTP call. Every request carries a header with the id of the run, an OkHttp interceptor
  stores the `Call` under it (and removes the header before the request leaves), and the `CancellationToken` cancels that
  call, so a generation stops at once even if Google is slow to send the next chunk.

### Packaging a library only the plugin needs

The SDK is not a dependency of the application. The plugin's `pom.xml` lists it as a normal dependency and embeds it:

```xml
<Embed-Dependency>*;scope=compile|runtime;inline=false</Embed-Dependency>
<Embed-Transitive>true</Embed-Transitive>
<Import-Package>!com.github.enerccio.llmc.extensions.googlegenai.*</Import-Package>
```

`maven-bundle-plugin` puts the JARs inside the bundle and adds them to `Bundle-ClassPath`. The framework is started with
`org.osgi.framework.bootdelegation=*` and the application's class loader as the parent, so **a class the application
has wins over an embedded copy** (the bundle looks in its own JARs only for what the application does not have). Hence:

- libraries the application ships already (OkHttp, Jackson, Kotlin, Gson, slf4j, jspecify) are `exclusions` of the SDK and
  `provided` for compiling - the SDK then runs on the application's versions (OkHttp 4.12, Jackson 2.22), which must stay
  compatible with the ones the SDK was built for;
- nothing is imported (`Import-Package` lists only the negated own package), so no package of an embedded library has to be
  exported by the application;
- the JAR is large (about 14 MB: the SDK, Guava, Protobuf, google-auth).

A provider that sends the story to a service somebody else runs should say so where the administrator and the users read: the
README of the plugin (and its user page) states that the story text, the lore, the summaries and the files of agents go to
Google's servers, under Google's terms, and that sharing such an AI sends the text of everybody who uses it.

The plugin has unit tests for the pure parts (`GoogleGenAiMessagesTest`, `GoogleGenAiErrorsTest`,
`GoogleGenAiSettingsTest`); the core has `ExtensionAIFactoryTest`, `ExtensionAICrudTest`, `ExtensionAIGenerationTest` and
`AIDialogExtensionTest` with a fake factory, which is the way to test your own provider's contract without a plugin.

## The Anthropic Claude plugin

`marginalia/commons-extensions/anthropic` uses the [Anthropic Java SDK](https://github.com/anthropics/anthropic-sdk-java) and has the
same classes as the Google plugin (`AnthropicActivator`, `AnthropicExtension`, `AnthropicFactory`, `AnthropicSettings`,
`AnthropicForm`, `AnthropicInferenceService`, `AnthropicMessages`, `AnthropicErrors`). It is packaged the same way: the SDK
(`anthropic-java`, about 36 MB with the model classes) is embedded, and what the application has (OkHttp, Jackson, Kotlin, the JSON
schema generator, slf4j) is excluded. Only the OpenTelemetry API and Standard Webhooks, which the SDK needs and the application
does not, come along. Where it differs from the Google plugin:

- **Cancellation needs no interceptor.** The SDK closes the HTTP call when the `StreamResponse` is closed, also while another
  thread waits in a read, so the `CancellationToken` closes the stream of the run.
- **Everything is streamed**, `infer` and `round` too (the SDK refuses a long non-streamed request); the pieces of a `round`
  are shown through `InferenceRoundCallback.onChunk` while it is written.
- **Signed thinking.** The next round of a function call has to carry the thinking blocks of the answer with their signatures.
  Inside one request the service sends the whole `Message` back (`ContentBlock.toParam()`); an agent rebuilds its history from the
  calls, so the blocks are encoded into the `LLMToolCall` signature of the first call (`AnthropicMessages.encodeThinking`) and put
  back in front of the text when the history is sent again.
- **No sampling parameters.** The API version the SDK sends refuses `temperature`, `top_p` and `top_k`; the protocol's values are
  ignored. Thinking is `adaptive` with a summarized display for Claude 4.6 and later, a token budget for the earlier models
  (`AnthropicInferenceService.BUDGET_THINKING`), and `output_config.effort` carries the effort. With reasoning off no `thinking`
  parameter is sent, because some models refuse `disabled`. A *Custom* effort of the AI (`ReasoningEffort.CUSTOM`, text sent as
  written only by OpenAI-compatible AIs) gives a budget model the middle budget and an adaptive one no effort; the Google plugin lets
  the model think at its default and Grok sends no effort.
- **Prompt caching.** The setting `promptCache` (5 minutes by default, 1 hour, off) marks the request with an automatic
  `cache_control`, so the prompt the next request repeats is read from Anthropic's cache.
- **Conversation shape.** System messages in the middle become user messages; results of calls come first in their user
  message; the payload has to start and end with the user, because the models after Claude 4.5 refuse a prefill. Anything else is
  an `InferenceException` of the type `BAD_REQUEST` thrown before the request is sent, nothing is added to the prompt.
- **Tests.** `AnthropicServiceTest` runs the real SDK against `FakeAnthropicServer` (a JDK `HttpServer` that streams scripted
  server-sent events): chunks, usage, the request bodies, the function loop with signed thinking, `infer` with a schema, `round`,
  the error statuses, and a stalled stream that is cancelled. That is the way to test a provider without an API key.

## The xAI Grok plugin

`marginalia/commons-extensions/grok` has the same classes as the other two (`GrokActivator`, `GrokExtension`, `GrokFactory`, `GrokSettings`,
`GrokForm`, `GrokInferenceService`, `GrokMessages`, `GrokErrors`) and embeds nothing: the xAI API is OpenAI-shaped REST, so
`GrokClient` talks to it with the OkHttp and Jackson of the application (provided, boot-delegated). Where it differs:

- **Own HTTP client.** `GrokClient` sends JSON, retries 408/409/429/5xx and connection errors with growing waits, and reads the
  streamed answer as server-sent events (`GrokClient.Stream`: `data:` lines up to `[DONE]`). Cancelling the OkHttp `Call` (the
  `CancellationToken` of the run) fails a read that waits for the next chunk. A body that ends without `[DONE]` or a
  `finish_reason` is a cut connection (`Type.CONNECTION`).
- **Usage.** xAI reports `reasoning_tokens` apart from `completion_tokens` and bills both, so `TokenUsage.of` adds them (when
  `total_tokens` says they are not already inside).
- **Reasoning effort** is `reasoning_effort`, which only `grok-3-mini` takes (`GrokSettings.EffortMode`: auto / always / never).
- **Tokens** are counted by `POST /tokenize-text` through the `TokenizerResolver` (`GROK_TOKENIZE_TEXT`), cached per text, with a
  one minute pause on the estimate after a failure.
- **Tests.** `GrokServiceTest` runs the service against `FakeGrokServer` (a JDK `HttpServer` with scripted SSE chunks).
