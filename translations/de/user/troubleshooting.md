---
label: Fehlerbehebung & FAQ
order: 900
icon: question
---

# Fehlerbehebung & FAQ

<a id="where-are-the-logs"></a>

## Wo finde ich die Logs?

Die meisten Probleme hinterlassen eine Spur im Log:

| Installation | Log |
|---|---|
| Desktop-App | `~/.marginalia/desktop/logs/marginalia.log` (`%USERPROFILE%\.marginalia\desktop\logs` unter Windows); der vorherige Lauf steht in `marginalia.log.1` |
| Docker | `docker compose logs -f marginalia` |

Fehlerdialoge in der Anwendung (*Interner Serverfehler*) zeigen den Fehler ebenfalls an; das Log enthält alle Details.

Wenn du ein Problem meldest, gib bitte den Versionstext in der linken unteren Ecke der Seite an (zum Beispiel
`Marginalia 1.5.0 (93ec118)`: die Version und der Git-Commit des Builds).

<a id="installing-and-starting"></a>

## Installieren und Starten

**macOS meldet, die App sei „beschädigt“ oder „könne nicht geöffnet werden“.**
Die App ist noch nicht signiert. Klicke sie mit der rechten Maustaste an und wähle *Öffnen*, oder führe
`xattr -dr com.apple.quarantine /Applications/Marginalia.app` aus. Siehe [Desktop-App](getting-started/desktop-app.md).

**Windows SmartScreen blockiert die App.**
Klicke auf *Weitere Informationen* → *Trotzdem ausführen*.

**Der Browser öffnet einen anderen Port als 8765.**
Port 8765 war belegt, deshalb hat die Desktop-App einen freien Port gewählt. Verwende **Open Marginalia** im Tray-Menü, oder starte die App mit
`--port`, um den Port festzulegen.

**„Marginalia did not start in time“.**
Die Desktop-App konnte ihren Server nicht starten. Das Log nennt den Grund – oft hält ein anderes Programm die Dateien fest, oder eine defekte
Erweiterung ist schuld (siehe [unten](#extensions)).

**Docker: Port 8080 wird bereits verwendet.**
Ändere die linke Seite der Port-Zuordnung in `docker-compose.yml`, z. B. `"8081:8080"`, und öffne Port 8081.

**Marginalia ist langsam oder bricht mit „OutOfMemoryError“ ab.**
Erhöhe den Arbeitsspeicher: `-Xmx2g` (oder mehr) in `JAVA_TOOL_OPTIONS` in `docker-compose.yml`.

<a id="logging-in"></a>

## Anmelden

**„Save login“ hält mich nicht angemeldet.**
Gespeicherte Anmeldungen benötigen auf einem Server HTTPS. Stelle Marginalia hinter einen Reverse-Proxy mit HTTPS, siehe
[Server (Docker)](getting-started/docker-server.md#https-and-reverse-proxy).

**Ich habe mein Passwort vergessen.**
Ein Administrator kann ein neues Passwort setzen oder es löschen, sodass du dich mit einem leeren Passwort anmelden und selbst ein neues festlegen kannst,
unter *Admin → Users* (siehe [Ein vergessenes Passwort zurücksetzen](administration/users.md#resetting-a-forgotten-password)).
Ein Zurücksetzen des Passworts per E-Mail gibt es nicht.

**Niemand kann sich mehr als Administrator anmelden.**
Ohne Administrator lässt sich das Passwort nur in der Datenbank zurücksetzen:

1. Beende Marginalia und kopiere `marginalia.sqlite` aus dem [Datenordner](administration/index.md#the-data-folder) als
   Sicherung.
2. Entferne das Passwort des Administrators mit dem Werkzeug `sqlite3`:
   ```sh
   sqlite3 marginalia.sqlite "UPDATE users SET passwordHash = NULL WHERE login = 'admin';"
   ```
   (verwende den richtigen Benutzernamen).
3. Starte Marginalia, melde dich mit diesem Benutzernamen und einem **leeren** Passwort an und lege sofort mit
   **Passwort ändern** ein neues Passwort fest.

**„Server connection lost“ oder die Seite lädt ständig neu.**
Hinter einem Reverse-Proxy muss der Proxy WebSockets weiterleiten und lange Anfragen zulassen – siehe das nginx-Beispiel unter
[Server (Docker)](getting-started/docker-server.md#https-and-reverse-proxy). Bei der Desktop-App wurde die App vermutlich
beendet; starte sie erneut.

**Der Arbeitsbereich lässt den Browser beim Öffnen einfrieren.**
Marginalia öffnet wieder, was du beim letzten Verlassen geöffnet hattest. Ein sehr langes Buch (zum Beispiel eines, das aus einem
Archiv importiert wurde) kann die Seite daher einfrieren, bevor du etwas ändern kannst. Öffne `/reset` an deiner Marginalia-Adresse (zum Beispiel
`https://marginalia.example.com/reset`) und melde dich an: Der gespeicherte Zustand des Arbeitsbereichs (geöffnete Bücher, ausgewählte Tabs,
Filter) wird vergessen, und du landest in einem leeren Arbeitsbereich. Stelle dann **Auf einmal geladene Abschnitte in der Geschichte** in deinem
[Konto](account.md) ein, bevor du das Buch wieder öffnest.

<a id="models-and-generation"></a>

## Modelle und Generierung

**„Failed to download model list“.**
Prüfe, ob die URL auf `/v1` endet, der API-Schlüssel stimmt und der Modellserver läuft. Manche Dienste listen ihre
Modelle nicht auf – gib dann stattdessen die Modell-ID ein. Siehe [Inference-Anbieter](inference-providers.md#per-type-settings).

**Docker: Ein Modellserver auf demselben Rechner ist nicht erreichbar.**
Innerhalb des Containers ist `localhost` der Container selbst. Verwende `http://host.docker.internal:<port>/v1` und stelle den Modellserver so ein, dass er auf allen Adressen lauscht, siehe [Modelle auf demselben Rechner](getting-started/docker-server.md#models-on-the-same-machine).

**„Book is missing model.“ / „Book is missing protocol.“**
Wähle sie im Tab *About* des Buches aus. Lege *Standardmodell* und *Standardprotokoll* unter *Einstellungen* fest, damit neue Bücher sie erhalten.

**„Contextual limit not sufficient.“**
Der Prompt ohne jede Geschichte ist bereits größer als der Platz, den der Kontext nach der Antwort übrig lässt. Erhöhe
*Maximale Kontextgröße* des Anbieters (oder *Maximale Kontext-Tokens* des Protokolls), senke *Maximale Antwort-Tokens* oder kürze
die Templates, Lorebook-Einträge und Zusammenfassungen. Siehe [Limits](protocols.md#limits).

**Das Modell meldet, der Kontext sei zu lang.**
Die Token-Zählung von Marginalia weicht bei manchen Modellen etwas ab. Senke *Maximale Kontextgröße* um ein paar hundert Tokens. Eine Warnung
vor der Anfrage nennt die geschätzten Größen, wenn der Prompt bereits zu groß wirkt.

**„The provider did not answer in time“, „The provider is limiting requests“, „The provider rejected the API key“ ...**
Marginalia erklärt Fehler der Modell-API in verständlichen Worten, siehe
[Fehlermeldungen](inference-providers.md#error-messages). *Verbindung testen* im Anbieterdialog prüft URL, Schlüssel und
Modell ohne ein Buch. Timeout und Wiederholungsversuche werden pro Anbieter eingestellt.

**Der Text bricht mitten im Satz ab.**
Das Antwortlimit wurde erreicht. Erhöhe *Maximale Antwort-Tokens* (oder *Maximale Antwort-Tokens* des Protokolls) – Reasoning-Modelle
brauchen deutlich mehr, weil das Reasoning ebenfalls mitzählt.

**Anfragen schlagen fehl, wenn Reasoning aktiviert ist.**
Die API unterstützt `reasoning_effort` nicht. Schalte *Reasoning aktivieren* beim Anbieter aus.

**„The summaries of the messages with IDs ... are outdated ... Continue generation and delete them?“**
Ein Abschnitt, der von einer Zusammenfassung abgedeckt wird, wurde bearbeitet oder gelöscht. Antworte mit *Ja*, um die veralteten Zusammenfassungen zu löschen und fortzufahren, und erzeuge dann neue. Antworte mit *Nein*, um abzubrechen und sie zu behalten: Sie sind in der Zusammenfassungsübersicht markiert, wo du die erneut bestätigen kannst,
die noch das Richtige aussagen. Siehe [Wenn Zusammenfassungen veralten](books/summaries.md#when-summaries-become-outdated).

**Der Prompt enthält das Wort „Error“.**
Ein Template verwendet eine Variable oder ein Makro, die bzw. das nicht existiert, oft ein Tippfehler wie `instruction` statt `instructions`.
Das Template-Feld listet solche Namen darunter auf. Siehe [Tippfehler](templates/templates.md#typos).

## Lorebooks

**Ein Eintrag wird nicht verwendet.** Gehe die Bedingungen unter [Aktivierung](lorebooks/entries.md#activation) durch:

- Ist der Eintrag aktiviert? Ist sein Lorebook aktiviert – und jedes Unter-Lorebook auf dem Weg dorthin?
- Hat er Tags? Dann braucht das Buch eines davon (Buch-Tags stehen im Tab *About*). Negative Tags schließen ihn aus.
- Hat das Lorebook selbst **Tags**? Sie gelten für alle seine Einträge.
- Hat er einen Filter? Filter sehen nur die **Anweisungen des Abschnitts, der gerade geschrieben wird**, nicht die frühere Geschichte –
  erwähne die Figur unter *Anwesende Figuren* oder in den Anweisungen.
- Ist der Filter ein regulärer Ausdruck? Ein ungültiger passt nie.

**Prompt anzeigen** bei einem generierten Abschnitt zeigt, welches Lore gesendet wurde.

<a id="prompts-and-settings"></a>

## Prompts und Einstellungen

**Ich kann nicht zu einem anderen Tab wechseln.**
Der Tab *Einstellungen* hat ungespeicherte Änderungen. Klicke auf **Speichern** oder **Änderungen verwerfen**.

**Mein Zusammenfassungsprompt wird nicht verwendet.**
Der eigene Zusammenfassungsprompt eines Buches (Tab *Prompts*) hat Vorrang vor dem *Standard-Zusammenfassungsprompt* unter *Einstellungen*; leere das Feld des Buches,
um den Standard zu verwenden. Metazusammenfassungen haben ihren eigenen Prompt, den *Standard-Metazusammenfassungsprompt*.

**Makros in Style, Point of View oder Tense funktionieren nicht.**
Diese Felder sind reiner Text; nur Templates verarbeiten Makros. Setze das Makro in das Master-Template oder den User-Prompt.

## Backups

**Ich habe ein Datenbank-Backup wiederhergestellt, aber nichts hat sich geändert.**
Eine Wiederherstellung wird beim nächsten Start angewendet. Starte Marginalia neu. Siehe [Wiederherstellen](administration/database-backups.md#restoring).

**Nach dem Umzug auf einen anderen Rechner fehlen die Buch-Backups.**
Buch-Backups sind Dateien und nicht Teil der Datenbank. Kopiere auch den Ordner `data`, siehe
[Der Datenordner](administration/index.md#the-data-folder).

<a id="extensions"></a>

## Erweiterungen

**Eine installierte Erweiterung wird nicht angezeigt.**
Schließe das Buch und öffne es erneut, oder lade die Seite neu.

**Eine Erweiterung lässt sich nicht laden und steht nicht unter Admin → Extensions.**
Beende Marginalia, lösche ihre JAR-Datei aus dem Ordner `extensions` und starte neu. Siehe
[Wenn eine Erweiterung fehlschlägt](administration/extensions.md#when-an-extension-fails).

**Eine Erweiterung wurde abgelehnt oder funktioniert nach einem Update von Marginalia nicht mehr.**
Erweiterungen werden für eine bestimmte Version von Marginalia gebaut und beim Laden geprüft. Öffne den Bericht
(Admin → Extensions → *Überprüfung*) und lade die Version der Erweiterung, die zu deinem Marginalia passt. Siehe
[Wenn eine Erweiterung fehlschlägt](administration/extensions.md#when-an-extension-fails).

**Nach dem Update einer Erweiterung läuft noch die alte Version.**
Entlade zuerst die alte Version und lade dann die neue – oder starte Marginalia neu.
## FAQ

**Wird mein Text irgendwohin gesendet?**
Nur an die Inferenzanbieter, die du konfiguriert hast: Der Prompt für jeden Abschnitt (und Anfragen zur Token-Zählung) geht an die API dieses Anbieters. Bei einem Modell, das auf deinem eigenen Computer läuft, verlässt nichts diesen Rechner. Marginalia hat keine Telemetrie.

**Welches Modell sollte ich verwenden?**
Jedes Modell, das gute Fiktion schreibt und einen ausreichend großen Kontext hat; ein Kontext von 32 000 Token oder mehr ist für lange Bücher komfortabel. Probiere ein paar Modelle mit demselben Buch aus – den Anbieter zu wechseln ist ein Klick auf dem Tab *Info / Über*.

**Können mehrere Personen an einem Buch arbeiten?**
Nein. Jedes Buch gehört einem Benutzer. Andere Benutzer können es lesen, wenn es [veröffentlicht](books/publishing.md) ist.

**Kann ich Marginalia offline verwenden?**
Ja, mit einem lokal laufenden Modell (llama.cpp, LM Studio, Ollama ...). Marginalia selbst benötigt keine Internetverbindung.

**Wie bekomme ich mein Buch aus Marginalia heraus?**
[Exportiere die Geschichte](books/export.md) als Text, HTML, Word, PDF oder EPUB über das Einstellungsmenü (⚙) des Tabs *Geschichte*.
Um alles inklusive aller Verzweigungen zu sichern, [exportiere eine Buchsicherung](books/backups.md#exporting-and-importing) (JSON).
Du kannst es auch im [Viewer](books/publishing.md) lesen.

**Funktioniert es auf dem Smartphone?**
Der [Viewer](books/publishing.md) ist für Smartphones gemacht, und Marginalia kann wie eine App zum Startbildschirm hinzugefügt werden (*Install app* / *Add to Home Screen* im Browsermenü). Der Editor hat ein [Smartphone-Layout](phone.md), wenn das Browserfenster schmaler als 768 Pixel ist. Er hat keine Admin-Seite, einen reduzierten Lorebook-Editor und nicht alle Erweiterungen, deshalb eignet er sich am besten zum Schreiben und Lesen; Einrichtung und Verwaltung gehen auf einem größeren Bildschirm leichter von der Hand.

**Gibt es ein helles Design oder eine andere Sprache?**
Ja, beides: Die Schaltfläche mit Sonne / Mond neben der Sprachauswahl wechselt das Design (standardmäßig dunkel), und die Sprachauswahl bietet Japanisch und die Sprachen, die Erweiterungen mitbringen (siehe [Konto](account.md#theme)).
