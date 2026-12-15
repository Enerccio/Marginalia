---
label: Desktop-App
order: 100
---

# Desktop-App

Die Desktop-App ist eine eigenständige Version von Marginalia für einen einzelnen Computer. Sie bringt ihre eigene Java-Laufzeitumgebung und
einen eigenen Server mit, lauscht nur auf Ihrem Computer und öffnet sich in Ihrem Standardbrowser.

## Download

Laden Sie das Installationsprogramm oder das Archiv für Ihr System von der
[Releases-Seite](https://github.com/Enerccio/Marginalia/releases) herunter. Für jedes System werden vier Varianten veröffentlicht:

| Datei | Inhalt |
|---|---|
| `marginalia-<version>-<os>-<arch>.deb` / `.dmg` / `.msi` | Das Installationsprogramm: `.deb` unter Linux (Debian, Ubuntu und Abkömmlinge), `.dmg` unter macOS, `.msi` unter Windows |
| `marginalia-<version>-<os>-<arch>-full.deb` / `.dmg` / `.msi` | Dasselbe Installationsprogramm **mit allen mitgelieferten [Plugins](../extensions/index.md)**, die bereits installiert sind (siehe unten) |
| `marginalia-<version>-<os>-<arch>-app` | Die App: `Marginalia.app` unter macOS, `Marginalia.exe` unter Windows, `bin/Marginalia` unter Linux |
| `marginalia-<version>-<os>-<arch>` | Ein portabler Ordner, der mit einem Skript gestartet wird, mit [Optionen](#options) für die Befehlszeile |

Es gibt Builds für Windows x64, macOS (Apple Silicon und Intel) und Linux (x64 und arm64). `<arch>` im
Dateinamen steht für `x86_64` bei 64-Bit-Prozessoren von Intel und AMD (Windows, macOS Intel, Linux) und für `aarch64` bei ARM
(Apple Silicon, Linux arm64).

**Einen Download prüfen (optional).** Jede Datei ist von GitHub beglaubigt: ein signierter Nachweis, dass der eigene
Build des Marginalia-Repositorys sie erzeugt hat, und aus welchem Commit. Mit dem [GitHub-Befehlszeilenwerkzeug](https://cli.github.com/):

```sh
gh attestation verify marginalia-1.12.0-linux-x86_64.deb --repo Enerccio/Marginalia
```

Für eine Datei, die genau dem Ergebnis des Builds entspricht, meldet es *Verification succeeded*; bei einer veränderten Datei schlägt die Prüfung fehl.

<a id="install-and-start"></a>

## Installieren und starten

+++ macOS
Mit dem Installationsprogramm: Öffnen Sie die `.dmg` und ziehen Sie *Marginalia* in den Ordner *Programme*. Mit dem Archiv:

1. Entpacken Sie das Archiv und verschieben Sie `Marginalia.app` in den Ordner *Programme*.
2. Öffnen Sie die App. Sie ist vom Entwickler signiert. Ist ein Release zusätzlich von Apple notarisiert, öffnet sich seine `.dmg` ohne
   Rückfrage. Andernfalls (bei einem älteren oder nicht notarisierten Release) weigert sich macOS, sie beim ersten Mal zu öffnen: Öffnen Sie
   *Systemeinstellungen → Datenschutz & Sicherheit*, scrollen Sie zur Meldung über Marginalia und klicken Sie auf *Dennoch öffnen*, oder
   führen Sie aus:

   ```sh
   xattr -dr com.apple.quarantine /Applications/Marginalia.app
   ```
+++ Windows
Mit dem Installationsprogramm: Führen Sie die `.msi` aus. Es installiert für Ihren Benutzer (keine Administratorrechte nötig), legt Marginalia im Startmenü und auf dem Desktop ab, und eine neuere `.msi` aktualisiert die installierte Version (Ihre Daten bleiben in `.marginalia`). Mit dem Archiv:

1. Entpacken Sie das Archiv.
2. Führen Sie `Marginalia\Marginalia.exe` aus.
3. SmartScreen warnt möglicherweise vor einem unbekannten Herausgeber. Klicken Sie auf *Weitere Informationen* → *Trotzdem ausführen*.
+++ Linux
Mit der `.deb` (Debian, Ubuntu und Abkömmlinge):

```sh
sudo apt install ./marginalia-<version>-linux-<arch>.deb
```

Sie installiert nach `/opt/marginalia` und fügt *Marginalia* dem Anwendungsmenü hinzu; `sudo apt remove marginalia` entfernt sie wieder (Ihre Daten in `~/.marginalia` bleiben erhalten). Mit dem Archiv:

1. Entpacken Sie das Archiv.
2. Führen Sie `Marginalia/bin/Marginalia` aus.
+++ Portabler Ordner
1. Entpacken Sie das Archiv.
2. Führen Sie `bin/marginalia` aus (unter Windows `bin\marginalia.bat`).
+++

Der Start dauert einige Sekunden. Danach öffnet sich Marginalia in Ihrem Browser unter `http://127.0.0.1:8765` und zeigt den Dialog
[erster Start](first-start.md).

<a id="installer-with-the-plugins"></a>

### Installationsprogramm mit den Plugins

Das **vollständige** Installationsprogramm (`-full` im Dateinamen) ist dieselbe App und bringt jedes Plugin mit, das zu Marginalia gehört
(die Anbieter Anthropic und Google, Reviewer, Beta Readers, Side Query, Arc Outline, die Generatoren und die übrigen). Beim
ersten Start von Marginalia werden die Plugins nach `~/.marginalia/extensions` kopiert und erscheinen unter *Admin → Extensions*;
beim einfachen Installationsprogramm installieren Sie sie dort selbst, eines nach dem anderen.

- Ein Plugin wird nur einmal installiert. Wenn Sie es unter *Admin → Extensions* entfernen, bleibt es auch nach einem Update auf eine
  neuere Version von Marginalia entfernt (diese bringt die neueren Plugins mit und legt sie neben die alten; Marginalia verwendet die
  neuesten und behält die älteren JARs in `extensions/old-versions`). Ein Plugin, das mit einem Update neu hinzukommt, wird installiert.
- Wenn Sie das vollständige Installationsprogramm über das einfache installieren (oder umgekehrt), bleiben Ihre Daten und Einstellungen erhalten, ebenso bei
  jedem Update.
- Das einfache Installationsprogramm entfernt keine Plugins. Plugins, die Sie selbst installiert haben, werden nie angetastet.

<a id="tray-icon"></a>

## Tray-Symbol

Solange Marginalia läuft, zeigt es sein Symbol (eine Manuskriptseite mit einem kleinen verzweigten Baum am Rand) im Infobereich der Taskleiste (unter macOS in der Menüleiste). Sein Menü hat zwei
Einträge:

- **Open Marginalia** - öffnet Marginalia erneut im Browser, zum Beispiel nachdem Sie den Tab geschlossen haben.
- **Quit Marginalia** - beendet den Server. Das Schließen des Browser-Tabs beendet Marginalia nicht.

Wenn Sie die App ein zweites Mal starten, während sie schon läuft, wird sie nur im Browser geöffnet.

![Das Tray-Symbol und sein Menü](../../images/desktop-tray.png)

<a id="where-your-data-is"></a>

## Wo Ihre Daten liegen

| Was | Wo |
|---|---|
| Datenbank, Backups, Erweiterungen | `~/.marginalia` (unter Windows `%USERPROFILE%\.marginalia`) |
| Logs | `~/.marginalia/desktop/logs/marginalia.log` (der vorherige Lauf bleibt als `marginalia.log.1` erhalten) |

Um Marginalia auf einen anderen Computer umzuziehen, beenden Sie es und kopieren den Ordner `.marginalia` (mit `secret.key`, die
die gespeicherten API-Schlüssel entschlüsselt). Vor größeren Änderungen erstellen Sie ein
[Datenbank-Backup](../administration/database-backups.md).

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
Mit `--host 0.0.0.0` (oder einer anderen Adresse) ist Marginalia aus Ihrem Netzwerk über unverschlüsseltes HTTP erreichbar. Für den Zugriff von
anderen Geräten verwenden Sie stattdessen den [Server](docker-server.md) hinter HTTPS.
!!!

<a id="updating"></a>

## Aktualisieren

Beenden Sie Marginalia, ersetzen Sie die App (oder den portablen Ordner) durch die neue Version und starten Sie sie erneut. Ihre Daten bleiben in
`.marginalia` und werden beim ersten Start automatisch aktualisiert; bevor sich die Struktur der Datenbank ändert,
speichert Marginalia eine [Kopie davon](../administration/database-backups.md#copy-before-an-upgrade) in `db-backups`. Erweiterungen sind für eine bestimmte Marginalia-Version gebaut, aktualisieren
Sie sie also gleichzeitig (siehe [Erweiterungen verwalten](../administration/extensions.md)).

<a id="uninstalling"></a>

## Deinstallieren

Löschen Sie die App oder den Ordner. Um auch Ihre Daten zu entfernen, löschen Sie den Ordner `.marginalia`.
