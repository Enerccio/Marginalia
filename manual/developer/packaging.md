---
label: Packaging & releases
order: 880
verified: 59d246414
covers:
  - pom.xml
  - Dockerfile
  - docker-compose.yml
  - docker-entrypoint.sh
  - marginalia/plugins/docker-compose.yml
  - rebuild.sh
  - rebuild.bat
  - tools/update-watcher
  - marginalia/platform/src/main/java/com/github/enerccio/llm/commons/domain/service/impl/UpdateServiceImpl.java
  - .github
  - marginalia/src/desktop
  - marginalia/pom.xml
  - retype.yml
  - tools/retype_build.sh
---

# Packaging & releases

Marginalia is built once as a WAR and then shipped in two forms: a **Docker image** for servers and a **desktop app**
with its own Java runtime and Jetty. This page describes how each is built, what CI does, and how a release is made.
For everyday builds see [Building from source](building.md).

```mermaid
flowchart LR
    src["marginalia/ sources"] --> war["marginalia-<version>.war"]
    war --> docker["Docker image<br/>Jetty 12 + WAR"]
    war --> desktop["Desktop distribution<br/>jlink runtime + Jetty + WAR + launcher"]
    desktop --> portable["portable archive<br/>marginalia-&lt;v&gt;-&lt;os&gt;-&lt;arch&gt;"]
    desktop --> appimage["native app image<br/>marginalia-&lt;v&gt;-&lt;os&gt;-&lt;arch&gt;-app"]
    appimage --> installer["installer<br/>.deb / .dmg / .msi"]
    plugins["plugin JARs"] --> full["full installer<br/>-full.deb / .dmg / .msi"]
    desktop --> full
    src -.-> plugins["plugin JARs<br/>(built separately)"]
```

| Artifact | Built by | Where it goes |
|---|---|---|
| WAR | `mvn package` | Input of the other two; can be deployed to any Servlet 6.1 container. Attached to GitHub releases for `v*` tags. |
| Docker image | `Dockerfile`, `docker compose build`, `.github/workflows/server.yml` | `ghcr.io/enerccio/marginalia` (amd64 + arm64) for `master` and `v*` tags; or built from source with compose. |
| Desktop archives and installers | `mvn package -Pdesktop`, `.github/workflows/desktop.yml` | Attached to GitHub releases for `v*` tags. |
| Plugin JARs | `mvn package` in `marginalia/plugins/<plugin>`, `.github/workflows/server.yml` | Attached to GitHub releases for `v*` tags. |
| Manual | `tools/retype_build.sh`, `.github/workflows/manual.yml` | The site on GitHub Pages, for `master`. |

## The WAR

`mvn package` in `marginalia/` produces `target/marginalia-<version>.war` (see
[Building the application](building.md#building-the-application)). The WAR always runs in Vaadin production mode:
`build-frontend` writes the production `flow-build-info.json` into it, and a development one left in
`src/main/resources` is never packaged (see [Development and production mode](building.md#development-and-production-mode)).

One resource differs between a development build and a release build:

| File | Development | Release |
|---|---|---|
| `logback.xml` | `src/main/resources/` - `com.github.enerccio` at `DEBUG` | `src/main/resources-release/` - everything at `INFO`, no story content in the log |

The build decides, not the packaging: IDE runs and `mvn jetty:run` use `target/classes`, which has the development
file. The WAR plugin adds `src/main/resources-release/` to `WEB-INF/classes` and leaves the development file out, so
every WAR from `mvn package` - the Docker image, the `desktop` profile, a WAR deployed by hand - logs at `INFO`.

The user manual is packed too: `<resources>` in `marginalia/pom.xml` copies the Markdown pages of `manual/user` (no
pictures, never filtered) to `classpath:/manual/`, where `ManualService` reads them (see
[Services](services.md#the-manual)). The source folder is outside `marginalia/`, so a build that copies only
`marginalia/src` must copy `manual/user` as well, as the `Dockerfile` does (`/build/manual/user`); without it the WAR
builds, with an empty manual. The same for the translations of the manual (`translations/<language>/user`, copied to
`classpath:/manual-translations/<language>/user/`, read when the help assistant is asked in that language): the Dockerfile copies
`translations` (`/build/translations`), and without it the help is English only.

The build also needs the Git history: `git-commit-id-plugin` writes the commit id and the closest tag into
`git.properties`, and the WAR filters them into its build info. Build from a clone, not from a source archive.

## Docker image

The `Dockerfile` in the repository root builds the image and, in two more stages, the
[plugins](#building-the-plugins-in-docker); the image is its last stage, the default target:

1. **poms** (`alpine`): the root `pom.xml` and the `marginalia` folder with every file but the `pom.xml` files deleted,
   so the POMs of the platform, the application, the libraries, the plugins and the extensions in their folders (a
   `COPY` with a wildcard can't keep the folders without BuildKit). As long as no POM changes, its result is the same
   files and the `COPY --from` of the builder stays cached.
2. **builder** (`maven:3.9-eclipse-temurin-26`)
   - copies the POMs of the `poms` stage and runs `mvn dependency:go-offline` on the root reactor: the libraries and the
     Maven plugins of all the modules (the reactor's own modules left out), so the dependency layer is cached while only the
     sources change and neither the application's nor the plugins' build downloads anything else from Maven (Node.js and the
     npm packages of the frontend are still fetched by the build; that Node.js needs `libatomic1`, which the stage installs);
   - copies the sources of the platform and its protocol, `marginalia/src`, `manual/user` (the manual packed into the WAR),
     `translations` and `.git` (for `git-commit-id-plugin`);
   - runs `mvn clean install -DskipTests -pl marginalia -am` on the root reactor (the parent POM, the protocol, the platform,
     the application): the WAR for the image, and the platform JAR, the classes JAR and the parent POM in the local Maven
     repository for the plugin stages. The same step then deletes
     what no later stage needs (`node_modules`, Node.js in `~/.vaadin`, the npm cache, `target/` except the WAR, the
     WAR's copy in `~/.m2`): otherwise these tens of thousands of files end up in the layer, and the classic builder
     (no BuildKit) pauses for a long time after the build while it writes them.
3. **plugins-build** and **plugins**, used only by the plugin build (see below); BuildKit skips them when it builds the
   image, the classic builder builds them too.
4. **runtime** (`jetty:12-jdk25-eclipse-temurin`)
   - creates a Jetty base with the modules `server, http, ee11-deploy, ee11-websocket-jakarta, ee11-webapp,
     ee11-jsp` (the WebSocket module is required for Vaadin push);
   - deploys the WAR as `webapps/ROOT.war`, so Marginalia is at `/`;
   - creates `/var/marginalia/.marginalia` for the data, owned by the `jetty` user;
   - declares a `HEALTHCHECK` (every 30 s, 120 s start period): the image has no `curl`, so `bash` opens a socket to
     `127.0.0.1:8080`, sends `GET /health` and the container is healthy when the status line is 200 (the
     application context is up and the database answers, see [Architecture](architecture.md)). Docker only reports the
     state, it does not restart the container;
   - starts with `docker-entrypoint.sh` (as `marginalia-entrypoint.sh`) as root: it creates the data folder if
     needed and, when it isn't owned by `jetty` - a `./data` bind mount that Docker created on a Linux host is owned
     by root - changes its owner to `jetty` (recursively, only then). It then runs the Jetty image's own
     `/docker-entrypoint.sh` and Jetty as `jetty` (`setpriv`), on port 8080. Started with another user
     (`--user`, compose `user:`), it changes nothing and the folder must already be writable for that user.

Tests are skipped in the image build - they run in CI. `.dockerignore` keeps `marginalia/target/`, `.idea/`, the
server's `data/` folder, `marginalia/node_modules/` and the plugin `target/` and `build/` folders out of the build context
(the plugin sources are in it, because the [plugin image](#building-the-plugins-in-docker) is built from the same
Dockerfile).

`docker-compose.yml` builds the image and sets the runtime configuration:

| Setting | |
|---|---|
| `volumes: ./data:/var/marginalia/.marginalia` | The data folder (database, backups, extensions) on the host. |
| `JAVA_TOOL_OPTIONS=-Duser.home=/var/marginalia ...` | Marginalia keeps its data in `${user.home}/.marginalia`, so this points it to the volume. Also the heap size and a heap dump on out-of-memory errors. |
| `ports: 8080:8080` | Jetty's HTTP port. |

`server.yml` publishes the image to the GitHub Container Registry (see [Continuous integration](#continuous-integration)),
users can also build it with `docker compose up -d --build` from a clone (see
[Server (Docker)](../user/getting-started/docker-server.md)). A published image is used with the same data volume and
`JAVA_TOOL_OPTIONS` as in `docker-compose.yml`.

To try a change in the image:

```sh
docker compose build
docker compose up        # foreground, logs in the terminal; Ctrl+C stops it
```

Use a different `./data` folder (edit the volume) when testing, so you don't touch a real installation's data.

## Desktop app

The `desktop` Maven profile turns the WAR into a self-contained application for the operating system and CPU it is
built on:

```sh
cd marginalia
mvn package -Pdesktop -DskipTests
```

It needs a full JDK 25 (with `jlink` and `jpackage`) and, on Windows, `tar.exe` from `System32` (present on Windows 10
and later).

### What the profile does

In `prepare-package`:

- downloads `jetty-home` (version `desktop.jetty.version`) into `target/desktop/download/`.

In `package` (after the WAR is built):

1. compiles `src/desktop/java` (`DesktopLauncher`, JDK only) into `app/marginalia-launcher.jar`;
2. copies the WAR to `server/marginalia.war` and unpacks `jetty-home` into `server/jetty-home/`;
3. builds a trimmed Java runtime with `jlink` (the modules in `desktop.modules`) into `runtime/`;
4. copies the launch scripts from `src/desktop/bin/` into `bin/`;
5. builds a native app image with `jpackage --type app-image` (no installer), with the runtime, the launcher JAR and
   the `server/` folder as app content;
6. packs both into archives;
7. (second execution, `desktop-installer`) wraps the app image into an installer with `jpackage --type deb|dmg|msi
   --app-image` and names it like the archives. Windows installs per user (no administrator rights) with a fixed upgrade
   UUID (`--win-upgrade-uuid`) so a newer `.msi` replaces the older one; Linux installs to `/opt/marginalia` with a menu
   entry and the `LICENSE` as the copyright file. jpackage needs `dpkg-deb` and `fakeroot` (Linux), `hdiutil` (macOS) or
   WiX Toolset 3 (Windows). A machine without them prints a warning and goes on, unless `-Ddesktop.installerRequired=true`
   (CI sets it); `-Ddesktop.skipInstaller=true` leaves the installer out. The installer steps live in
   `src/desktop/installer.xml` (targets `plain` and `full`), called from the antrun executions `desktop-installer` and
   `desktop-full-installer`;
8. (`desktop-full-installer`, off unless `-Ddesktop.skipFull=false`) the **full** installer: a second app image made
   with the plugin JARs of `desktop.pluginsDir` (default `target/desktop-plugins`, the build fails when it is empty) as
   extra `--app-content` (`plugins/` next to `server/`), and an installer of that image named `…-full.deb|dmg|msi`. It has the
   same name, package name and Windows upgrade UUID as the plain one, so they replace each other.

Outputs in `target/desktop/`:

| Path | |
|---|---|
| `marginalia-<version>/` | The portable folder: `bin/marginalia`, `bin/marginalia.bat`, `app/`, `server/`, `runtime/`. |
| `package/` | The app image: `Marginalia.app` (macOS), `Marginalia/Marginalia.exe` (Windows), `Marginalia/bin/Marginalia` (Linux). |
| `marginalia-<version>-<os>-<arch>.tar.gz` / `.zip` | Archive of the portable folder (`.zip` on Windows). |
| `marginalia-<version>-<os>-<arch>-app.tar.gz` / `.zip` | Archive of the app image. |
| `marginalia-<version>-<os>-<arch>.deb` / `.dmg` / `.msi` | The installer: `.deb` on Linux, `.dmg` on macOS, `.msi` on Windows. |
| `marginalia-<version>-<os>-<arch>-full.deb` / `.dmg` / `.msi` | The installer with the plugins (only when `desktop.skipFull=false`). |

`<os>` is `linux`, `macos` or `windows`, `<arch>` is Java's `os.arch` (`aarch64`...), except that `amd64` is written `x86_64` on every system. Archives are made with
`tar` so the executable bits of the launchers survive.

### The launcher

`DesktopLauncher` is the main class of the app image and of the portable scripts. It depends on the JDK only and
starts Jetty in its own JVM by loading `start.jar` through a class loader, so it never needs Jetty on the classpath
and never ends up in the WAR. On start it:

1. resolves the data folder `<home>/.marginalia` (`--home` sets `user.home`) and redirects its output to
   `.marginalia/desktop/logs/`;
2. finds `server/` next to or above the launcher JAR (jpackage places app content differently per OS);
3. checks the port (default 8765): if Marginalia already runs there, it just opens the browser; if another program
   uses it, it picks a free port (unless `--port` was given);
4. writes a Jetty base into `.marginalia/desktop/jetty-base/` (modules `ee11-*`, `webapps/ROOT.xml` pointing to the
   WAR, a persistent work folder) - so the installation itself can stay read-only, e.g. inside a signed app bundle;
5. starts Jetty on `127.0.0.1`, waits up to three minutes for the start page, then shows the tray icon (or a small
   window where there is no system tray) and opens the browser.

**Bundled plugins.** In a full build the plugin JARs are in `plugins/` next to `server/` (`Contents/plugins` in the
macOS bundle). `BundledPlugins` (JDK only, with unit tests in `BundledPluginsTest`, the launcher sources are a test source
root) copies them into `<home>/.marginalia/extensions` before Jetty starts: once per JAR file (the names copied are kept
in `.marginalia/desktop/bundled-plugins.txt`), never a plugin that was copied earlier and is gone from the folder (removed
by the administrator), a newer version of an installed plugin next to the old JAR (`OsgiService` keeps the newest and moves
the older ones to `old-versions/`), never over a JAR of the same name. A failure is logged and does not stop the start.
`-Dmarginalia.pluginsDir` overrides the folder.

The icon is `src/desktop/icons/marginalia.{icns,ico,png}` (made from `src/main/webapp/icons/icon.svg`): the antrun step
picks the file for the OS (`desktop.icon`) for `jpackage --icon`, and copies the PNG into the launcher jar for the tray
icon. The browser favicon is `AppShellConfig` (SVG) plus the PNG that Vaadin's `@PWA` reads from `icons/icon.png`.

The JVM option `--enable-native-access=ALL-UNNAMED` (for SQLite) is passed by `jpackage --java-options` and by the
scripts in `bin/`. No agent options are passed: the `@Extendable` classes of the WAR
are woven by the build and the packaged application installs no agent (the modules `jdk.attach` and
`java.instrument` stay in the runtime image for `-Dmarginalia.extendable.agent=true`, see
[@Extendable hooks](plugins/extendable.md#instrumentation)). The scripts add `MARGINALIA_JAVA_OPTS`. Keep the three places in sync - the `desktop.javaOptions` property
and both scripts. On macOS, `-Dapple.awt.UIElement=true` keeps the app out of the Dock; it lives only in the tray.

Command-line options are described in [Desktop app](../user/getting-started/desktop-app.md#options).

### Cross-platform builds

`jlink` and `jpackage` only build for the platform they run on, so each operating system and CPU is built on its own
machine. CI does this with a build matrix (below). Locally you get only your own platform.

If you add a dependency that needs a JDK module not in `desktop.modules` (a `ClassNotFoundException` or
`NoClassDefFoundError` for a `java.*` / `javax.*` / `jdk.*` class in the desktop log only), add the module to the
list. `jdeps --print-module-deps` on the WAR's libraries helps to find it.

### Signing

**macOS.** With a signing identity the desktop build signs everything a Mac user downloads with the **Developer ID
Application** certificate of the team `UN7458WJ4G`:

```sh
mvn -Pdesktop -DskipTests package -pl marginalia -am \
    "-Ddesktop.macSignIdentity=Developer ID Application: Peter Vanusanik (UN7458WJ4G)"
# -Ddesktop.macKeychain=<path>: when the identity is not in the default keychains (CI)
```

| What | How |
|---|---|
| Native libraries in the JARs (SQLite, JNA, Brotli, the Netty of Copilot), also in the JARs of the WAR and in the plugins of the full build | `src/desktop/macos/sign-natives.sh` (target `sign-natives` of `src/desktop/installer.xml`), before `jpackage`: the notary looks into archives and refuses an unsigned Mach-O file there. A signed JAR (`META-INF/*.SF`) is left alone. |
| The app images (`Marginalia.app`, plain and full) | `jpackage --mac-sign --mac-app-image-sign-identity ... --mac-entitlements src/desktop/macos/entitlements.plist`: the runtime, the launcher and the bundle, with the hardened runtime. The entitlements let the JVM compile code (`allow-jit`, `allow-unsigned-executable-memory`) and load the native libraries the JARs unpack (`disable-library-validation`). |
| The dmgs | `codesign` after `jpackage` (target `sign-dmg`). |

Without `desktop.macSignIdentity` (or empty, or not on macOS) nothing is signed; the portable folder is never
signed as a whole (its WAR has the signed libraries). The conditions are in two places, the `desktop-distribution`
execution of `pom.xml` and the `init` target of `installer.xml`: keep them in sync.

**Notarization** is a step of its own after the build: `src/desktop/macos/notarize.sh <dmg>...` submits each dmg
(`xcrun notarytool submit`, all of them first so Apple checks them at the same time, then `notarytool wait`, up to `NOTARY_TIMEOUT`, 2 hours by default: it usually takes minutes, the first submissions of a team took hours), prints Apple's log when it is refused, and staples the ticket (`xcrun stapler`), so
Gatekeeper opens the app without asking, also offline. Its credentials come from the environment: `NOTARY_PROFILE` (a
profile saved with `xcrun notarytool store-credentials`), or `NOTARY_KEY`, `NOTARY_KEY_ID` and `NOTARY_ISSUER` (an App
Store Connect API key). The archive of the app image (`-app.tar.gz`) is not stapled: Gatekeeper looks up its ticket
online. A signed but not notarized app is still refused by Gatekeeper on the first start (*Open Anyway* in *Privacy &
Security*), only the dmg of a notarized build opens at once.

In CI (`desktop.yml`, below) the macOS jobs import CI's own certificate (the secrets `MACOS_SIGNING_P12` and
`MACOS_SIGNING_P12_PASSWORD`, the variable `MACOS_SIGNING_IDENTITY`) into a keychain of the run and pass it to the
build; they notarize for `v*` tags and manual runs when the secrets `MACOS_NOTARY_KEY` (the `.p8`, base64),
`MACOS_NOTARY_KEY_ID` and `MACOS_NOTARY_ISSUER` are set. Without the secrets (a pull request from a fork) the build is
unsigned; without the notary secrets it is signed and not notarized. The keys never go into the repository.

**Every platform: build provenance.** The `desktop` job attests every file it uploads
(`actions/attest-build-provenance`, the job has `id-token: write` and `attestations: write`; not in pull requests, a
fork gets no token): a statement signed with the workflow's identity (Sigstore, no key of ours) that this workflow
built the file from a commit, stored with the repository. `gh attestation verify <file> --repo Enerccio/Marginalia`
checks a download. It is the only check a Linux download has: a `.deb` installed from a file is not checked by
anything (apt trusts the GPG-signed index of a repository, and Marginalia has none).

**Windows.** The installers and `Marginalia.exe` are not signed; SmartScreen warns about an unknown publisher on the
first start, the [Desktop app](../user/getting-started/desktop-app.md) page tells users how to get past it. Signing would
be a `signtool` step in CI.

## Plugins

Each plugin in `marginalia/plugins/` is a Maven project with `bundle` packaging (Apache Felix
`maven-bundle-plugin`) that depends on the application's classes JAR with `provided` scope. The parent POM gives every module the servlet API (`provided`): a provided
dependency of the application does not pass to the plugins, and their AspectJ compiler needs the servlet types the Vaadin classes refer to. They are built against
one exact version of the application:

```sh
mvn -N install                            # the parent POM in the repository root
cd marginalia && mvn install -DskipTests
cd plugins/reviewer && mvn package        # target/reviewer-<version>.jar
```

A plugin that uses a shared library (the two translators, which embed `translator-common`; the Knowledge Tracker, the State Tracker, the Character Tracker, the Lore Updater and Forms of Address, which embed `story-tracker-common`; the Image Generator and the Audiobook, which embed `http-hooks`) needs the library installed first:
`cd marginalia/libs/translator-common && mvn install -DskipTests`. The workflows do that for every folder of `marginalia/libs/`
before they build the plugins; the `plugins-build` stage of the `Dockerfile` builds the libraries and the plugins in one reactor, which puts each library before its plugins ([Libraries for plugins](plugins/libraries/index.md)).

`server.yml` builds all the plugins against the freshly installed application and attaches the JARs to the release
of a `v*` tag; the Docker image doesn't contain them (server users put them into `<data folder>/extensions` or install
them in Admin → Extensions). When you change application classes that a plugin
uses (decorated `@Extendable` methods, UI classes, services), rebuild the plugin and test it against the new
application. See [Plugin development](plugins/index.md).

### Building the plugins in Docker

The plugins are built by the stages `plugins-build` and `plugins` of the root `Dockerfile`, used by servers that
build from source (and by anyone without a local JDK/Maven). `plugins-build` starts from the `builder` stage of the
image, whose application is already installed into the local Maven repository, and builds the libraries of
`marginalia/libs`, every plugin and the extensions of `marginalia/commons-extensions` in one Maven run of the root reactor
without the platform and the application (`mvn package -Dmaven.test.skip=true -pl '!marginalia/platform/protocol,!marginalia/platform,!marginalia'`:
the tests are neither compiled nor run in the image). One run takes about a third of the time of a Maven run per plugin. It is
not parallel (`-T`): the plugins weave with AspectJ, which needs much memory, a thread per CPU ran out of heap and fewer
threads saved no time; `plugins` is a small Alpine image that holds the JARs in `/jars`. Its command copies them to `/output`,
replacing the `*.jar` files there, so the compose file (`marginalia/plugins/docker-compose.yml`, build context `../..`,
target `plugins`) mounts `marginalia/plugins/build` as `/output`. Because the image and the plugins share the `builder`
stage, a host that builds both (as `rebuild.sh` does) compiles the application once: the second build takes the stage
from Docker's build cache (same instructions, same files, `.git` included). Building only the plugins therefore builds
the whole application, frontend included. None of the plugins needs another one installed first (the Conlang Translator finds the Name generator at run time, not at build time); only the libraries come before them. The Name
generator's build (in `commons-extensions`) clones the sources of its names from GitHub (the Maven image has `git`); without network it keeps the tables
committed in the repository, see its [README](https://github.com/Enerccio/llm-vaadin-commons-extensions/tree/master/name-generator):

```sh
docker compose -f marginalia/plugins/docker-compose.yml build
docker compose -f marginalia/plugins/docker-compose.yml run --rm plugins
```

The JARs are not copied while the image is built, because a bind mount exists only when a container runs.

`rebuild.sh` (Linux, macOS) and `rebuild.bat` (Windows) in the repository root update a Docker server: when the
upstream of the checked out branch (`@{u}`, never a fixed branch name) has new commits they `git pull`, build the
plugins as above and the image (`docker compose build`) while the old container still runs, then `docker compose
down`, copy the JARs into `data/extensions` (overwriting the installed ones; extensions load on start) and
`docker compose up -d`. `--force` skips the check for new commits, `--stop-first` stops the container before the
build (the old order, for a host short of memory). The commit the running container was built from is kept in
`.rebuild-deployed` (ignored by Git), written before the pull and after a successful start: a run that failed after
the pull leaves it behind the checkout, so the next run builds again although there is nothing to pull. As root in a
checkout of another user `rebuild.sh` runs git as the owner of the checkout (`runuser`). A pull that changes the script
starts it again with the same arguments (`exec` in `rebuild.sh`; in `rebuild.bat` the pull and the restart are one
parenthesized block, because cmd reads a batch file line by line as it runs), so a change of the script takes effect in
the update that brings it. The two scripts must be kept in step; `.gitattributes` keeps the shell script on LF and the batch file on CRLF.

### Update from the application

Admin → Update ([user manual](../user/administration/updates.md)) updates a Docker server without giving the
container access to Docker or to the checkout. The two sides only share files in `<data folder>/update`:

| File | Written by | |
|---|---|---|
| `request` | the application (`UpdateService.requestUpdate`, administrators only) | Asks for an update; the content (login, time) is only printed to the log. |
| `status.properties` | the watcher | `state` (`idle`, `running`), `branch`, `upstream`, `local`, `remote` (commits), `fetchFailed`, `checked`, `lastRun` (seconds since 1970), `lastResult` (`ok`, `failed`). Replaced atomically. |
| `update.log` | the watcher | The output of the last `rebuild.sh`. |

`tools/update-watcher/watch.sh` runs on the host (the systemd units written by `install.sh` next to it: a `.path`
unit on `request` and a 15 minute `.timer`, both starting one oneshot `.service`; or cron). When `request` is there
it removes it, writes `state=running` and runs `rebuild.sh --force` (`MARGINALIA_REBUILD_ARGS`); then, and on every
run of the timer, it fetches and writes the status. A request older than an hour is dropped. `UpdateServiceImpl`
treats a status older than an hour (three while `running`) as no watcher, and reports an update when `remote` is not
the commit of the running build (`BuildInfo`), so the application never names a branch. `UpdatePanel` is the tab.

## Continuous integration

Four workflows: `desktop.yml` (tests and the desktop archives), `server.yml` (WAR, plugins, Docker image),
`manual.yml` (the manual, see [Publishing the manual](#publishing-the-manual)) and `health.yml` (a weekly vulnerability scan and coverage
report, see [health.yml](#healthyml)). The first two run
on pushes to `master`, on `v*` tags, on pull requests that change `marginalia/**` or the workflow, and by hand
(*workflow_dispatch*). A newer run on the same ref cancels the running one.

### desktop.yml

```mermaid
flowchart LR
    test["test<br/>mvn test (ubuntu)"] --> matrix
    plugins["plugins<br/>plugin JARs (ubuntu)"] --> matrix
    subgraph matrix["desktop (matrix)"]
        l64[linux-x64]
        la64[linux-arm64]
        w64[windows-x64]
        ma[macos-arm64]
        mx[macos-x64]
    end
    matrix --> release["release<br/>(v* tags only)"]
```

| Job | Runs on | Does |
|---|---|---|
| `test` | `ubuntu-latest` | For `v*` tags, checks that the tag matches the POM version; `mvn test`; uploads `surefire-reports/` when a test fails. |
| `plugins` | `ubuntu-latest` | Installs the application (`-Dvaadin.skip=true`: the plugins need only its classes JAR), installs the libraries of `marginalia/libs` and builds every plugin; runs the [plugin smoke test](testing.md#the-plugin-smoke-test) on the JARs (each verifies, loads and unloads without leaving anything behind; `surefire-reports/` are uploaded when it fails); uploads the JARs, which are the same on every platform (kept 14 days). |
| `desktop` | one runner per platform | downloads the plugin JARs to `target/desktop-plugins`; on macOS imports the signing certificate into a keychain of the run ([Signing](#signing)); `mvn -Pdesktop -DskipTests -Ddesktop.installerRequired=true -Ddesktop.skipFull=false package` (with the signing identity on macOS); on macOS checks the signatures (`codesign --verify --strict`); a smoke test; on macOS for `v*` tags and manual runs notarizes and staples the dmgs; except in pull requests attests the build provenance of every file (`actions/attest-build-provenance`, after the notarization, which changes the dmgs); uploads the archives and the installer (kept 14 days). |
| `release` | `ubuntu-latest`, `v*` tags only | Downloads all archives and attaches them to the GitHub release of the tag. |

All jobs use Temurin JDK 25 with the Maven cache and check out the full history (`fetch-depth: 0`) for
`git-commit-id-plugin`.

The **smoke test** starts the native app (and on Linux and macOS also the portable `bin/marginalia`) with a temporary
`--home`, a fixed port, `--no-browser --no-tray`, and waits up to three minutes until the start page contains
`<title>Marginalia</title>`. On Linux it also installs the `.deb` (the package registers its menu entry with `xdg-desktop-menu`, which fails on a runner without a desktop, so the step first creates `/usr/share/desktop-directories`, `/usr/share/applications` and `/etc/xdg/menus/applications-merged`) and then the full `.deb` and starts the installed `/opt/marginalia/bin/Marginalia` each time; the plain package must install no plugin, the full one must have copied its plugins into the extensions folder. It fails and prints the launcher log otherwise. It catches broken packaging - a missing
JDK module, a launcher that can't find `server/`, a WAR that doesn't deploy - but doesn't test any feature.

### health.yml

Weekly (Monday morning) and by hand, never on a push: what no build waits for. Neither job fails on a finding or a low number, only when it could not
write its report.

| Job | Does |
|---|---|
| `scan` | `mvn -DskipTests -Dvaadin.skip=true install` in the root (the application, the libraries, the plugins), then OWASP Dependency-Check (`dependency-check-maven`, `aggregate`) over all of them: the JARs the WAR and the plugin bundles carry. The findings by severity go into the job summary, the HTML and JSON report is an artifact (30 days). The database of the National Vulnerability Database is cached between runs; without the repository secret `NVD_API_KEY` (free from the NVD) its download takes an hour or more, with it a few minutes. The npm packages are not scanned: Vaadin's are generated, the screenshot tooling is not shipped. |
| `coverage` | `mvn -Pcoverage -Dmaven.test.failure.ignore=true test` in `marginalia/` (see [Coverage](testing.md#coverage)): the line and branch numbers into the summary, the JaCoCo report as an artifact. A failing test is the Desktop workflow's to report. |

**Dependabot** (`.github/dependabot.yml`) opens the update pull requests once a week: Maven from the root `pom.xml` (it is the parent and aggregator of the
application, the libraries and every plugin; Vaadin, Spring, Hibernate, Jetty, the Maven plugins and the other patch updates each in one group), the GitHub
Actions, the base images of the `Dockerfile` and the npm packages of `screenshots/`. `marginalia/package.json` is left out: Vaadin writes it from the Java
dependencies.

### server.yml

```mermaid
flowchart LR
    build["build<br/>WAR + plugins"] --> publish
    docker["docker (amd64, arm64)<br/>build, smoke test, push by digest"] --> publish["publish<br/>multi-platform manifest"]
    publish --> release["release<br/>(v* tags only)"]
```

| Job | Runs on | Does |
|---|---|---|
| `build` | `ubuntu-latest` | For `v*` tags, checks the tag against the POM version; `mvn -DskipTests install` (tests run in `desktop.yml`), then `mvn install` in every folder of `marginalia/libs`, then `mvn package` in every plugin; uploads the WAR and the plugin JARs (kept 14 days). |
| `docker` | one native runner per platform | Builds the image from the `Dockerfile` (natively, because the Maven stage is too slow under emulation), starts a container with a root-owned bind-mounted data folder and waits for the start page, then (not for pull requests) pushes the image by digest. |
| `publish` | `ubuntu-latest`, not for pull requests | Joins both digests into one multi-platform manifest and tags it: `edge` for `master`, `<version>`, `<major>.<minor>` and `latest` for `v*` tags. |
| `release` | `ubuntu-latest`, `v*` tags only | Attaches the WAR and the plugin JARs to the GitHub release of the tag. |

The image is `ghcr.io/<owner>/marginalia` and is pushed with the workflow's `GITHUB_TOKEN`. The package is private
the first time it is pushed; make it public in the package settings on GitHub so that users can pull it without logging in.

## Making a release

1. **Version.** Set the new version in the parent `pom.xml` in the repository root and in the `<parent>` of the
   application and the plugin POMs - `mvn versions:set -DnewVersion=<version> -DgenerateBackupPoms=false` in the root
   does all of it (the plugins' `marginalia` dependency follows `${project.version}`). The archive names and the app version shown by the OS
   come from the POM; on a build of a `v*` tag every job that builds first runs `tools/version_from_tag.sh`, which sets every POM to
   the tag's version (`versions:set` over the modules of the root POM), so the release is named by its tag. A POM that says another
   version only gets a warning in the run, so set it before tagging anyway: the builds of `master` and the changelog use it. A tag
   that is not `v<major>.<minor>.<patch>[-suffix]` fails the job. `jpackage` on macOS
   requires a version of the form `x.y.z` with `x` ≥ 1.
2. **Database.** If the release changes the schema, check that the migrations upgrade a database of the previous
   release (keep a copy of one around) - `FlywayMigrationTest` covers only the migrations themselves.
3. **Manual.** Update the manual for user-visible changes and check it with `tools/retype_build.sh`; it is published
   when the release reaches `master`.
4. **Test.** `mvn test`, and `mvn package -Pdesktop` on at least your own platform; start the app and generate a part
   against a real model.
5. **Tag.** Commit, then create and push the tag:

   ```sh
   git tag v<version>
   git push origin master v<version>
   ```

6. **Release.** Create the GitHub release for the tag (by hand or `gh release create v<version> --notes-file <the version's CHANGELOG section>`) with the
   release notes: the section of the version in `CHANGELOG.MD`. `desktop.yml` attaches the desktop archives and installers (twenty files) when its matrix finishes, `server.yml` the WAR and the
   plugin JARs and pushes the Docker image - whichever finishes first creates the release if it doesn't exist yet
   (`softprops/action-gh-release`).
7. **Plugins.** The plugin versions must match the application version (point 1); the JARs are attached
   automatically.
8. **Announce upgrades.** Docker users update with `docker compose pull && docker compose up -d` (published image) or
   `git pull && docker compose up -d --build` (built from source), desktop users replace the app. Remind them to make a [database backup](../user/administration/database-backups.md) first when the
   schema changed.

## Publishing the manual

The sources of the manual are part of the repository, the generated site is not: Retype reads `manual/` and writes
the static site to `docs/` (configured in `retype.yml`), which git ignores.

The workflow `manual.yml` publishes it. It runs on a push to `master` that changes `manual/**`, `translations/**`, `retype.yml`, the root
`pom.xml` (the version in the label), `tools/retype_build.sh`, `tools/manual_i18n.py` or the workflow, and by hand (*workflow_dispatch*):

| Job | Does |
|---|---|
| `build` | Installs Retype (the version in `RETYPE_VERSION`, the one the manual is written with), runs `tools/retype_build.sh` (the English site in `docs/` and a site `docs/<language>` for every language that has translated pages, see [Translating the manual](translating-the-manual.md#the-site); every `retype build` runs on one processor (`DOTNET_PROCESSOR_COUNT=1`, Retype's parallel writer sometimes fails a page) and is tried up to 3 times) and uploads `docs/` as a Pages artifact. |
| `deploy` | Publishes the artifact to GitHub Pages (environment `github-pages`). Not for pull requests: those only build, as a check. |

So the published manual changes when a commit with a changed manual reaches `master`, nothing has to be rebuilt or
committed by hand. This needs *Settings → Pages → Source: GitHub Actions* in the repository. Retype needs no key
(the free version has no page limit); with a secret `RETYPE_KEY` the build uses it.

The checkout must not contain a `docs/` folder: on the runner Retype fails to write over one that came from the
repository ("Failed to deploy" for a part of the files), which is one more reason it is not committed. To read the
manual locally see [Building the manual](building.md#building-the-manual).
