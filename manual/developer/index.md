---
label: Developer guide
icon: code
expanded: true
order: 800
verified: 27bd28097
covers:
  - marginalia/pom.xml
  - Dockerfile
  - docker-compose.yml
---

# Developer guide

This part of the manual is for people who want to change Marginalia itself, write an extension for it, or just
understand how it works inside. If you only want to install and use Marginalia, see the [User guide](../user/index.md).

Marginalia is a single Java web application. The browser UI is written in Java with [Vaadin Flow](https://vaadin.com/flow),
the services are plain Spring beans wired in XML, the data lives in one SQLite file accessed through Hibernate, and
extensions are OSGi bundles that hook into the UI at runtime. The same WAR runs on a server (Docker, Jetty) and inside
the desktop app.

The classes without a story concept (users, models, settings, extensions, commands, the shared widgets) are the library
[LLM Vaadin Commons](https://enerccio.github.io/llm-vaadin-commons/) (the submodule `marginalia/platform`), which has
its own developer documentation and [Javadoc](https://enerccio.github.io/llm-vaadin-commons/javadoc/).

## Technology

| Area | Used |
|---|---|
| Language, build | Java 25, Maven 3.9 |
| User interface | Vaadin Flow 25 (server-side Java components, Lumo theme, server push over WebSocket) |
| Application framework | Spring 7 (XML configuration, no Spring Boot), AspectJ compile-time weaving for `@Configurable` and `@Transactional` |
| Persistence | Hibernate 7 (JPA), SQLite (`sqlite-jdbc`, WAL mode), Flyway migrations |
| LLM access | [openai-java](https://github.com/openai/openai-java) against any OpenAI-compatible API, JTokkit and server tokenizers for token counts, victools and networknt json-schema-validator for structured answers |
| Templates | Handlebars.java with SillyTavern-compatible macros |
| Extensions | Apache Felix (OSGi), bytecode instrumentation of `@Extendable` classes with ByteBuddy (at build time; an agent in development runs) |
| Server | Any Jakarta EE 11 servlet container (Servlet 6.1) - Jetty 12 in Docker and in the desktop app |
| Tests | JUnit 6, AssertJ, Spring Test, a fake OpenAI-compatible server |
| Manual | [Retype](https://retype.com) (sources in `manual/`, generated site in `docs/`, not in the repository) |

## Repository at a glance

```
Marginalia/
├── marginalia/            the application (Maven project, WAR packaging)
│   ├── src/main/java      application code (com.github.enerccio.marginalia)
│   ├── src/main/resources Spring XML, Flyway migrations, logging
│   ├── src/main/webapp    configuration.properties, persistence.xml
│   ├── src/main/frontend  Marginalia's CSS for the Vaadin frontend (the platform's CSS and JS are in its JAR)
│   ├── src/desktop        desktop launcher (tray icon, starts Jetty) and launch scripts
│   ├── src/test           tests
│   ├── libs/              code that plugins share, embedded in their bundles (`translator-common`, `story-tracker-common`, `http-hooks`)
│   ├── plugins/           the twenty-seven bundled extensions, each a separate Maven project
│   └── commons-extensions/ git submodule llm-vaadin-commons-extensions: the extensions that need only the platform (Anthropic, Gemini, Grok, Gemma 4 tools fix)
├── manual/                this manual (Retype sources); manual/user and its translations are also packed into the WAR for the help assistant
├── Dockerfile, docker-compose.yml
└── .github/workflows/     CI (desktop builds and releases)
```

[Project structure](project-structure.md) describes the packages and files in detail.

## Getting started

1. **[Building from source](building.md)** - requirements, building the WAR, running Marginalia from your IDE or a
   local Jetty, running the tests, building the plugins.
2. **[Architecture](architecture.md)** - how the pieces fit together: startup, Spring wiring, the UI, services and
   data, generation, extensions.
3. Then read the page about the area you want to change.

The shortest path from a fresh clone to a running instance:

```sh
git clone --recurse-submodules https://github.com/Enerccio/Marginalia.git
cd Marginalia
mvn package -DskipTests -pl marginalia -am  # the platform, then marginalia/target/marginalia-<version>.war
```

Deploy `marginalia/target/marginalia-<version>.war` (or the exploded `marginalia/target/marginalia-<version>/` folder) to Tomcat 11 or Jetty 12,
or use `docker compose up --build` from the repository root. [Building from source](building.md#running-locally) has
the details.

## Pages in this guide

| Page | What it covers |
|---|---|
| [Building from source](building.md) | Requirements, Maven builds, running locally, tests, plugins, the manual. |
| [Architecture](architecture.md) | The big picture: layers, startup, wiring, threading, extension mechanism. |
| [Project structure](project-structure.md) | Packages, resources and what lives where. |
| [Domain model](domain-model.md) | Entities (books, parts, lorebooks, providers, protocols...), ownership, soft delete. |
| [Database & migrations](database.md) | SQLite, Flyway migrations, adding an entity or a column. |
| [Services](services.md) | Service and repository layer, transactions, the current user. |
| [Folders](folders.md) | Folders of books and the settings they pass down: data, resolution, services, windows, backups, agents. |
| [Version history](version-history.md) | The versions of the text of a part: data, recording, limit and pruning, restoring, search, backups, migrations, windows. |
| [Generation pipeline](generation-pipeline.md) | How a story part is generated, step by step. |
| [Agents](agents.md) | How agents work inside: runs and their states, the runner, the tools, references, the files, the screens. |
| [HTTP API](api.md) | Bearer keys, the request context of a call, the calls (commands, runs, update, extensions), installing plugins without a full update. |
| [Templating & macros](templating.md) | Prompt templates, template data, the macro translator. |
| [User interface](ui.md) | Routes, workspace, dialogs, push and background threads. |
| [Custom components](custom-components.md) | The components that draw with a JavaScript library (story tree, charts, graphs), how they work and how to add one. |
| [Plugin development](plugins/index.md) | Writing extensions: bundles, `@Extendable` hooks, extended attributes, UI extensions. |
| [Testing](testing.md) | Running tests, test bases, the fake LLM server, CRUD contracts, writing tests. |
| [Packaging & releases](packaging.md) | WAR, Docker image, desktop app, CI, making a release. |
| [Contributing](contributing.md) | Reporting bugs, workflow, commits, pull requests, code style, documentation. |

!!!
The code is the final reference - when a page and the code disagree, the code wins, and an issue or pull request
fixing the page is welcome (see [Contributing](contributing.md)).
!!!

## Conventions used in this guide

- Paths like `ui/workspace/Workspace.java` are relative to `marginalia/src/main/java/com/github/enerccio/marginalia/`
  unless they start with `marginalia/` or another top-level folder.
- *Book* and *part* are the user-facing names of `Manuscript` and `ChatMessage` - the code still uses the old names.
  Likewise *inference provider* is `AI`, *protocol* is `Protocol`.
- Commands are run from the `marginalia/` folder unless said otherwise.
