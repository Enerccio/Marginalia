---
label: Desktop-App
order: 100
---

# Desktop-App

Die Desktop-App ist eine eigenständige Version von Marginalia für einen einzelnen Computer. Sie bringt ihre eigene Java-Laufzeitumgebung und einen eigenen Server mit, lauscht nur auf deinem Computer und öffnet sich in deinem Standardbrowser.

## Download

Lade den Installer oder das Archiv für dein System von der
[Releases-Seite](https://github.com/Enerccio/Marginalia/releases) herunter. Für jedes System werden vier Varianten veröffentlicht:

| Datei | Inhalt |
|---|---|
| `marginalia-<version>-<os>-<arch>.deb` / `.dmg` / `.msi` | Der Installer: `.deb` unter Linux (Debian, Ubuntu und Abkömmlinge), `.dmg` unter macOS, `.msi` unter Windows |
| `marginalia-<version>-<os>-<arch>-full.deb` / `.dmg` / `.msi` | Derselbe Installer **mit allen integrierten [Plugins](../extensions/index.md)**, die bereits installiert sind (siehe unten) |
| `marginalia-<version>-<os>-<arch>-app` | Die App: `Marginalia.app` unter macOS, `Marginalia.exe` unter Windows, `bin/Marginalia` unter Linux |
| `marginalia-<version>-<os>-<arch>` | Ein portabler Ordner, der mit einem Skript gestartet wird, mit [Optionen](#options) für die Kommandozeile |

Builds gibt es für Windows x64, macOS (Apple Silicon und Intel) und Linux (x64 und arm64). `<arch>` im Dateinamen steht
für `x86_64` bei 64-Bit-Prozessoren von Intel und AMD (Windows, macOS Intel, Linux) und für `aarch64` bei ARM
(Apple Silicon, Linux arm64).

**Einen Download prüfen (optional).** Jede Datei ist von GitHub beglaubigt: ein signierter Nachweis, dass sie vom
Build des Marginalia-Repositorys erzeugt wurde, und zwar aus welchem Commit. Mit dem [GitHub-Kommandozeilenwerkzeug](https://cli.github.com/):

```sh
gh attestation verify marginalia-1.13.0-linux-x86_64.deb --repo Enerccio/Marginalia
```

Bei einer Datei, die genau dem Ergebnis des Builds entspricht, erscheint *Verification succeeded*; bei einer veränderten Datei schlägt die Prüfung fehl.

<a id="install-and-start"></a>

## Installieren und starten

+++ macOS
Mit dem Installer: Öffne das `.dmg` und ziehe *Marginalia* nach *Programme*. Mit dem Archiv:

1. Entpacke das Archiv und verschiebe `Marginalia.app` nach *Programme*.
2. Öffne die App. Sie ist von ihrem Entwickler signiert. Wenn ein Release zusätzlich von Apple notarisiert ist, öffnet sich
   `.dmg` ohne Rückfrage. Andernfalls (bei einem älteren oder nicht notarisierten Release) weigert sich macOS beim ersten Mal, sie zu öffnen: Öffne
   *Systemeinstellungen → Datenschutz & Sicherheit*, scrolle nach unten zur Meldung zu Marginalia und klicke auf *Dennoch öffnen*, oder
   führe aus:

   ```sh
   xattr -dr com.apple.quarantine /Applications/Marginalia.app
   ```
+++ Windows
Mit dem Installer: Starte `.msi`. Er installiert für deinen Benutzer (keine Administratorrechte nötig), legt Marginalia im Startmenü und auf dem Desktop ab, und ein neueres `.msi` aktualisiert die installierte Version (deine Daten bleiben in `.marginalia`). Mit dem Archiv:

1. Entpacke das Archiv.
2. Starte `Marginalia\Marginalia.exe`.
3. SmartScreen warnt möglicherweise vor einem unbekannten Herausgeber. Klicke auf *Weitere Informationen* → *Trotzdem ausführen*.
+++ Linux
Mit dem `.deb` (Debian, Ubuntu und Abkömmlinge):

```sh
sudo apt install ./marginalia-<version>-linux-<arch>.deb
```

Er installiert nach `/opt/marginalia` und fügt *Marginalia* dem Anwendungsmenü hinzu; `sudo apt remove marginalia` entfernt es (deine Daten in `~/.marginalia` bleiben erhalten). Mit dem Archiv:

1. Entpacke das Archiv.
2. Starte `Marginalia/bin/Marginalia`.
+++ Portable folder
1. Entpacke das Archiv.
2. Starte `bin/marginalia` (`bin\marginalia.bat` unter Windows).
+++

Der Start dauert einige Sekunden. Danach öffnet sich Marginalia in deinem Browser unter `http://127.0.0.1:8765` und zeigt den Dialog zum
[ersten Start](first-start.md).

<a id="installer-with-the-plugins"></a>

### Installer mit den Plugins

Der **vollständige** Installer (`-full` im Dateinamen) ist dieselbe App und bringt alle Plugins mit, die zu Marginalia gehören
(die Anthropic- und Google-Anbieter, Reviewer, Beta Readers, Side Query, Arc Outline, die Generatoren und den Rest). Beim
ersten Start von Marginalia werden die Plugins nach `~/.marginalia/extensions` kopiert und erscheinen unter *Admin → Extensions*;
beim einfachen Installer installierst du sie dort selbst, eines nach dem anderen.

- Ein Plugin wird nur einmal installiert. Wenn du es unter *Admin → Extensions* entfernst, bleibt es auch nach dem Update auf eine
  neuere Version von Marginalia entfernt (die neuere Plugins mitbringt und neben die alten legt; Marginalia verwendet die
  neueste und behält die älteren JARs in `extensions/old-versions`). Ein Plugin, das mit einem Update neu hinzukommt, wird installiert.
- Wenn du den vollständigen Installer über den einfachen installierst (oder umgekehrt), bleiben deine Daten und Einstellungen erhalten, ebenso bei
  jedem Update.
- Der einfache Installer entfernt keine Plugins. Plugins, die du selbst installiert hast, werden nie angerührt.

<a id="tray-icon"></a>

## Tray-Symbol

Solange Marginalia läuft, zeigt es sein Symbol (eine Manuskriptseite mit einem kleinen verzweigten Baum am Rand) im Infobereich der Taskleiste (unter macOS in der Menüleiste). Sein Menü hat zwei
Einträge:

- **Open Marginalia** - öffnet Marginalia erneut im Browser, zum Beispiel nachdem du den Tab geschlossen hast.
- **Quit Marginalia** - beendet den Server. Das Schließen des Browser-Tabs beendet Marginalia nicht.

Wenn du die App ein zweites Mal startest, während sie bereits läuft, wird sie nur im Browser geöffnet.

![Das Tray-Symbol und sein Menü](../../images/desktop-tray.png)

<a id="where-your-data-is"></a>

## Wo deine Daten liegen

| Was | Wo |
|---|---|
| Datenbank, Backups, Erweiterungen | `~/.marginalia` (`%USERPROFILE%\.marginalia` unter Windows) |
| Logs | `~/.marginalia/desktop/logs/marginalia.log` (der vorherige Lauf wird als `marginalia.log.1` aufbewahrt) |

Um Marginalia auf einen anderen Computer umzuziehen, beende es und kopiere den Ordner `.marginalia` (mit `secret.key`, die
die gespeicherten API-Schlüssel entschlüsselt). Erstelle vor größeren Änderungen ein
[Datenbank-Backup](../administration/database-backups.md).

<a id="options"></a>

## Optionen

Der portable Launcher akzeptiert diese Optionen:

```
marginalia --port 8765        # port to listen on; a free one is picked when 8765 is taken
marginalia --host 127.0.0.1   # address to listen on
marginalia --home /path       # directory that holds the .marginalia folder (default: your home directory)
marginalia --no-browser       # don't open the browser
marginalia --no-tray          # no tray icon; stop with Ctrl+C
marginalia --help
```

!!!warning Andere Adressen
Mit `--host 0.0.0.0` (oder einer anderen Adresse) ist Marginalia aus deinem Netzwerk über unverschlüsseltes HTTP erreichbar. Für den Zugriff von
anderen Geräten nutze stattdessen den [Server](docker-server.md) hinter HTTPS.
!!!

<a id="updating"></a>

## Aktualisieren

Beende Marginalia, ersetze die App (oder den portablen Ordner) durch die neue Version und starte sie erneut. Deine Daten bleiben in
`.marginalia` und werden beim ersten Start automatisch aktualisiert; bevor sich die Struktur der Datenbank ändert,
speichert Marginalia eine [Kopie davon](../administration/database-backups.md#copy-before-an-upgrade) in `db-backups`. Erweiterungen sind für jeweils eine Marginalia-Version gebaut,
aktualisiere sie also gleichzeitig (siehe [Erweiterungen verwalten](../administration/extensions.md)).

<a id="uninstalling"></a>

## Deinstallieren

Lösche die App oder den Ordner. Um auch deine Daten zu entfernen, lösche den Ordner `.marginalia`.
