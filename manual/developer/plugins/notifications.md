---
label: Desktop notifications
order: 70
covers:
  - marginalia/src/main/java/com/github/enerccio/marginalia/domain/service/impl/MarginaliaNotificationService.java
  - marginalia/src/main/java/com/github/enerccio/marginalia/domain/service/StoryNotifications.java
verified: f6aedd0b0
---

# Desktop notifications

A user who starts a long run of a model can ask the browser to tell them when it is over (*Settings → Notifications*, see the
[user manual](../../user/account.md#notifications)). How a plugin registers a source and reports the end of a run is described in
the documentation of LLM Vaadin Commons, **[Desktop notifications](https://enerccio.github.io/llm-vaadin-commons/extensions/notifications/)**. The id of a plugin's source is
the key of the plugin (the `KEY` constant of its data, `com.github.enerccio.marginalia.extensions.reviewer`) plus the run,
`KEY + ".review"`, kept in a `public static final String NOTIFY_...` of the extension class; the name is
`() -> T.localized(NAME)` ([Plugin localization](ui-extensions.md)).

Marginalia registers its own sources as built in in `MarginaliaNotificationService` (a subclass of the platform's
`NotificationServiceImpl`, ids in `StoryNotifications`), before the platform's.

## The sources of the application

| Id | Run | Automatic run |
|---|---|---|
| `generation` | The next part of the story (`StoryGenerationListener`, desktop and phone) | |
| `annotate` | `AnnotateDialog` | the annotation of `AutoAnnotate` |
| `redraft` | `RedraftDialog` | the redraft that follows the automatic annotation |
| `impersonate` | `ImpersonateDialog` (Draft Instructions) | |
| `summary` (the platform's) | `SummaryDialog` | |
| `resummarize` (the platform's) | `ResummarizeDialog` | |
| `help-assistant` (the platform's) | `HelpAssistantWidget` | |

## The sources of the plugins

The ids are the key of the plugin plus the suffix. The name in the list starts with the plugin (*Reviewer: generate a review*).

| Plugin | Suffix | Run | Automatic run |
|---|---|---|---|
| Arc Outline | `.arc`, `.chapters`, `.import` | the three generators (`GeneratorDialog`, which asks its subclass for `notificationSource()`) | |
| Arc Outline | `.wizard` | an answer of the plot wizard | |
| Beta Readers | `.chat` | a reply in a chat (`ChatPanel`) | |
| Beta Readers | `.persona` | *Write with the model* in the persona dialog | |
| Book Description Generator | `.generate` | the description (the key is the package of the plugin, its settings key ends in `.settings`) | |
| Image Generator | `.prompt`, `.image` | the model writes the prompt; the backend makes the image | |
| Knowledge Tracker | `.extract` | a run the user starts in the tab (told when it waits for the review, is done or failed) | the runs the extension starts by itself while a part is generated are not told |
| Lore Generator | `.generate`, `.compact` | the generation and the compaction of the dialog | |
| Manga Generator | `.script`, `.tags`, `.pages` | one section; the drawing of pages | the continuous mode, told when it ran out of work or a step failed |
| Storyboard | `.script`, `.clips` | the script or the clips of one scene | |
| Reviewer | `.review` | a review of a part | |
| Side Query | `.query` | an answer of the tab | |
| SillyTavern Converter | `.convert` | one request, or the whole automatic conversion | |

The two translators (Conlang and Real language) run from commands and the command bar, which have no source.
