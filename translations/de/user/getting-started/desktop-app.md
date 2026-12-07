---
label: Desktop-App
order: 100
---

# Desktop-App

Die Desktop-App ist eine eigenständige Version von Marginalia für einen einzelnen Computer. Sie bringt ihre eigene Java-Laufzeitumgebung und ihren eigenen Server mit, ist nur auf deinem Computer erreichbar und öffnet sich in deinem Standardbrowser.

<a id="download"></a>

## Herunterladen

Lade das Installationsprogramm oder das Archiv für dein System von der
[Release-Seite](https://github.com/Enerccio/Marginalia/releases) herunter. Für jedes System werden vier Varianten veröffentlicht:

| Datei | Inhalt |
|---|---|
| `marginalia-<version>-<os>-<arch>.deb` / `.dmg` / `.msi` | Das Installationsprogramm: `.deb` unter Linux (Debian, Ubuntu und Ableger), `.dmg` unter macOS, `.msi` unter Windows |
| `marginalia-<version>-<os>-<arch>-full.deb` / `.dmg` / `.msi` | Dasselbe Installationsprogramm, **bei dem alle mitgelieferten [Plugins](../extensions/index.md)** bereits installiert sind (siehe unten) |
| `marginalia-<version>-<os>-<arch>-app` | Die App: `Marginalia.app` unter macOS, `Marginalia.exe` unter Windows, `bin/Marginalia` unter Linux |
| `marginalia-<version>-<os>-<arch>` | Ein portabler Ordner, der über ein Skript gestartet wird, mit [Optionen](#options) für die Befehlszeile |

Es gibt Versionen für Windows x64, macOS (Apple Silicon und Intel) und Linux (x64 und arm64). `<arch>` im Dateinamen steht für `x86_64` bei 64-Bit-Prozessoren von Intel und AMD (Windows, macOS Intel, Linux) und für `aarch64` bei ARM (Apple Silicon, Linux arm64).

**Einen Download prüfen (optional).** Jede Datei wird von GitHub bescheinigt: mit einem signierten Nachweis, dass der Build des Marginalia-Repositorys selbst sie erzeugt hat und aus welchem Commit. Mit dem [Befehlszeilenwerkzeug von GitHub](https://cli.github.com/):

```sh
gh attestation verify marginalia-1.11.0-linux-x86_64.deb --repo Enerccio/Marginalia
```

Es meldet *Verification succeeded* für eine Datei, die genau dem entspricht, was der Build erzeugt hat, und schlägt bei einer veränderten Datei fehl.

<a id="install-and-start"></a>

## Installieren und starten

+++ macOS
Mit dem Installationsprogramm: Öffne die `.dmg` und ziehe *Marginalia* nach *Applications*. Mit dem Archiv:

1. Entpacke das Archiv und verschiebe `Marginalia.app` nach *Applications*.
2. Öffne die App. Sie ist von ihrem Entwickler signiert. Wenn ein Release auch von Apple notarisiert ist, öffnet sich dessen `.dmg` ohne Rückfrage. Andernfalls (ein älteres Release oder eines ohne Notarisierung) weigert sich macOS beim ersten Mal, die App zu öffnen: Öffne *System Settings → Privacy & Security*, scrolle nach unten zur Meldung über Marginalia und klicke auf *Open Anyway*, oder führe Folgendes aus:

   ```sh
   xattr -dr com.apple.quarantine /Applications/Marginalia.app
   ```
+++ Windows
Mit dem Installationsprogramm: Führe die `.msi` aus. Sie installiert für deinen Benutzer (ohne Administratorrechte), fügt Marginalia zum Startmenü und zum Desktop hinzu, und eine neuere `.msi` aktualisiert die installierte Version (deine Daten bleiben in `.marginalia`). Mit dem Archiv:

1. Entpacke das Archiv.
2. Führe `Marginalia\Marginalia.exe` aus.
3. SmartScreen warnt möglicherweise vor einem unbekannten Herausgeber. Klicke auf *More info* → *Run anyway*.
+++ Linux
Mit dem `.deb` (Debian, Ubuntu und Ableger):

```sh
sudo apt install ./marginalia-<version>-linux-<arch>.deb
```

Es installiert nach `/opt/marginalia` und fügt *Marginalia* zum Anwendungsmenü hinzu; `sudo apt remove marginalia` entfernt es wieder (deine Daten in `~/.marginalia` bleiben erhalten). Mit dem Archiv:

1. Entpacke das Archiv.
2. Führe `Marginalia/bin/Marginalia` aus.
+++ Portabler Ordner
1. Entpacke das Archiv.
2. Führe `bin/marginalia` aus (`bin\marginalia.bat` unter Windows).
+++

Der Start dauert ein paar Sekunden. Danach öffnet sich Marginalia in deinem Browser unter `http://127.0.0.1:8765` und zeigt den Dialog für den
[ersten Start](first-start.md).

<a id="installer-with-the-plugins"></a>

### Installationsprogramm mit den Plugins

Das **vollständige** Installationsprogramm (`-full` im Dateinamen) enthält dieselbe App und bringt jedes Plugin mit, das zu Marginalia gehört (die Anbieter Anthropic und Google, Reviewer, Beta Readers, Side Query, Arc Outline, die Generatoren und den Rest). Beim ersten Start von Marginalia werden die Plugins nach `~/.marginalia/extensions` kopiert und erscheinen unter *Admin → Extensions*; beim einfachen Installationsprogramm installierst du sie dort selbst, eines nach dem anderen.

- Ein Plugin wird nur einmal installiert. Wenn du es unter *Admin → Extensions* entfernst, bleibt es entfernt, auch nachdem du auf eine neuere Version von Marginalia aktualisiert hast (diese bringt die neueren Plugins mit und legt sie neben die alten; Marginalia verwendet das neueste und behält die älteren JARs in `extensions/old-versions`). Ein Plugin, das mit einem Update neu hinzukommt, wird installiert.
- Wenn du das vollständige Installationsprogramm über das einfache installierst (oder umgekehrt), bleiben deine Daten und Einstellungen erhalten, ebenso bei jedem Update.
- Das einfache Installationsprogramm entfernt keine Plugins. Plugins, die du selbst installiert hast, werden nie angetastet.

<a id="tray-icon"></a>

## Symbol im Infobereich

Solange Marginalia läuft, zeigt es sein Symbol (eine Manuskriptseite mit einem kleinen verzweigten Baum am Rand) im Infobereich der Taskleiste (unter macOS in der Menüleiste). Sein Menü hat zwei Einträge:

- **Open Marginalia** - öffnet Marginalia erneut im Browser, zum Beispiel nachdem du den Tab geschlossen hast.
- **Quit Marginalia** - beendet den Server. Das Schließen des Browser-Tabs beendet Marginalia nicht.

Wenn du die App ein zweites Mal startest, während sie schon läuft, wird sie nur im Browser geöffnet.

![Das Symbol im Infobereich und sein Menü](../../images/desktop-tray.png)

<a id="where-your-data-is"></a>

## Wo deine Daten liegen

| Was | Wo |
|---|---|
| Datenbank, Sicherungen, Erweiterungen | `~/.marginalia` (`%USERPROFILE%\.marginalia` unter Windows) |
| Protokolle | `~/.marginalia/desktop/logs/marginalia.log` (der vorherige Lauf wird als `marginalia.log.1` aufbewahrt) |

Um Marginalia auf einen anderen Computer umzuziehen, beende es und kopiere den Ordner `.marginalia` (mit `secret.key`, womit die gespeicherten API-Schlüssel entschlüsselt werden). Erstelle vor größeren Änderungen eine
[Datenbanksicherung](../administration/database-backups.md).

<a id="options"></a>

## Optionen

Der portable Starter akzeptiert diese Optionen:

```
marginalia --port 8765        # port to listen on; a free one is picked when 8765 is taken
marginalia --host 127.0.0.1   # address to listen on
marginalia --home /path       # directory that holds the .marginalia folder (default: your home directory)
marginalia --no-browser       # don't open the browser
marginalia --no-tray          # no tray icon; stop with Ctrl+C
marginalia --help
```

!!!warning Andere Adressen
Mit `--host 0.0.0.0` (oder einer anderen Adresse) ist Marginalia aus deinem Netzwerk über unverschlüsseltes HTTP erreichbar. Für den Zugriff von anderen Geräten verwende stattdessen den [Server](docker-server.md) hinter HTTPS.
!!!

<a id="updating"></a>

## Aktualisieren

Beende Marginalia, ersetze die App (oder den portablen Ordner) durch die neue Version und starte sie wieder. Deine Daten bleiben in `.marginalia` und werden beim ersten Start automatisch aktualisiert; bevor sich die Struktur der Datenbank ändert, speichert Marginalia eine [Kopie davon](../administration/database-backups.md#copy-before-an-upgrade) in `db-backups`. Erweiterungen sind für jeweils eine bestimmte Marginalia-Version gebaut, aktualisiere sie also gleichzeitig (siehe [Erweiterungen verwalten](../administration/extensions.md)).

<a id="uninstalling"></a>

## Deinstallieren

Lösche die App oder den Ordner. Um auch deine Daten zu entfernen, lösche den Ordner `.marginalia`.
