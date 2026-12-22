---
label: Datenbanksicherungen
order: 90
---

# Datenbanksicherungen

Eine Datenbanksicherung ist eine vollständige Kopie der Marginalia-Datenbank: alle Benutzer mit all ihren Büchern, Lorebooks, Einstellungen und Erweiterungsdaten. Nutze sie, um die Installation gegen Fehler und Ausfälle zu schützen und um sie auf einen anderen Computer zu übertragen. Um ein einzelnes Buch zu sichern, haben Benutzer die [Buchsicherungen](../books/backups.md).

![Der Tab Datenbanksicherungen](../../images/admin-database-backups.png)

<a id="creating-a-backup"></a>

## Eine Sicherung erstellen

Klicke auf dem Tab **Datenbanksicherungen** auf **Sicherung erstellen**. Die Kopie wird erstellt, während Marginalia läuft, und ist auch dann konsistent, wenn gerade jemand schreibt. Sie erscheint in der Liste mit ihrem **Name**n, dem Datum unter **Erstellt**, dem **Typ** (*Manuell* oder *Geplant*) und der **Größe**. Die Symbolleiste zeigt die aktuelle Größe der Datenbank an.

Jede Sicherung hat:

| Schaltfläche | |
|---|---|
| **Herunterladen** | Lädt die Sicherungsdatei (`.sqlite`) herunter – bewahre eine Kopie außerhalb des Servers auf. |
| **Beim Neustart wiederherstellen** | Stellt die Sicherung wieder her, siehe [unten](#restoring). |
| Papierkorb | Löscht die Sicherung. |

Mit **Sicherung hochladen** fügst du der Liste eine Sicherungsdatei (`.sqlite` oder `.db`) hinzu, zum Beispiel eine, die du von einer anderen Installation heruntergeladen hast. Die Datei wird zuerst geprüft und mit *The database can't be restored: ...* samt Begründung abgelehnt, wenn sie keine SQLite-Datenbank ist, beschädigt ist, keine Marginalia-Datenbank ist (die Datenbank einer anderen Anwendung) oder von einer neueren Marginalia-Version stammt als der laufenden.

!!!warning Sicherungen enthalten Geheimnisse
Eine Datenbanksicherung enthält alles, auch die Passwort-Hashes aller Benutzer und ihre API-Schlüssel. Die API-Schlüssel sind mit der Datei `secret.key` im [Datenordner](index.md#the-data-folder) verschlüsselt, die nicht Teil der Sicherung ist – aber jeder, der die Sicherung und `secret.key` besitzt, kann sie lesen. Bewahre heruntergeladene Sicherungen so sicher auf wie den Server selbst.
!!!

Die Dateien liegen im Ordner `db-backups` des [Datenordners](index.md#the-data-folder). Kopien, die Marginalia selbst anlegt – `pre-restore-...` vor einer [Wiederherstellung](#restoring) und `pre-migration-...` vor einem [Upgrade](#copy-before-an-upgrade) –, stehen ebenfalls in der Liste und werden als *Manuell* angezeigt, sodass sie von der Rotation der geplanten Sicherungen nie gelöscht werden. Buchsicherungen und Erweiterungs-JARs sind eigene Dateien und nicht Teil einer Datenbanksicherung.

**Hochgeladene Dateien (die [Bilder der Abschnitte](../books/story-editor.md#images)) sind ebenfalls nicht Teil einer Datenbanksicherung.** Die Datenbank kennt sie nur als Einträge des Tabs [Resources](../resources.md); die Dateien liegen im Ordner `data/<login>/images` des Datenordners. Das ist in Ordnung: Nach einer Wiederherstellung sind die Einträge die vom Zeitpunkt der Sicherung, und die Bilder, die sie verwenden, liegen weiterhin im Ordner. Dateien von Bildern, die nach der Sicherung hinzugefügt wurden, bleiben einfach übrig (nichts verweist auf sie) und belegen Speicherplatz. Um die Bilder zu sichern, nimm den gesamten Datenordner in deine eigenen Sicherungen auf oder packe sie in eine [Buchsicherung](../books/backups.md#pictures-in-a-backup).

Wenn du eine Sicherung auf einer **anderen Installation** wiederherstellst, kopiere auch `secret.key` von der ursprünglichen Installation (bei beendetem Marginalia). Andernfalls lassen sich die gespeicherten API-Schlüssel nicht entschlüsseln, und jeder Benutzer muss sie neu eingeben.

<a id="scheduled-backups"></a>

## Geplante Sicherungen

Der Bereich **Geplante Sicherungen** erstellt Sicherungen automatisch:

| Feld | |
|---|---|
| **Sicherungen automatisch erstellen** | Schaltet geplante Sicherungen ein. |
| **Zeitplan (Cron)** | Wann sie erstellt werden, siehe [unten](#schedule-syntax). Die nächsten drei Zeitpunkte werden unter dem Feld angezeigt. |
| **Geplante Sicherungen aufbewahren** | Wie viele geplante Sicherungen aufbewahrt werden; ältere werden gelöscht. `0` behält alle. Manuelle und hochgeladene Sicherungen werden nie gelöscht. |

Klicke auf **Zeitplan speichern**, um ihn zu übernehmen. Die Statuszeile zeigt, wann die letzte geplante Sicherung erstellt wurde und wann die nächste fällig ist.

Wenn Marginalia zum geplanten Zeitpunkt nicht lief – typisch für die Desktop-App, die nur läuft, solange du schreibst –, holt es die verpasste Sicherung etwa 30 Sekunden nach dem nächsten Start nach. Wenn du den Zeitplan in diesen 30 Sekunden ausschaltest oder änderst, wird diese Sicherung abgebrochen.

<a id="schedule-syntax"></a>

### Zeitplan-Syntax

Der Zeitplan ist ein Cron-Ausdruck mit fünf Feldern, `minute hour day-of-month month day-of-week`:

| Ausdruck | Läuft |
|---|---|
| `0 3 * * *` | jeden Tag um 3:00 Uhr |
| `0 */6 * * *` | alle 6 Stunden |
| `30 2 * * 1` | montags um 2:30 Uhr (Wochentag: `0` oder `7` ist Sonntag, `1` Montag ...) |
| `0 12 1 * *` | am 1. jedes Monats um 12:00 Uhr mittags |
| `@daily`, `@weekly`, `@monthly` | einmal pro Tag / Woche / Monat um Mitternacht (`@hourly`, `@yearly` funktionieren ebenfalls) |

Die Zeiten gelten in der Zeitzone des Servers (in Docker stellst du sie mit der Umgebungsvariable `TZ` ein).

!!!
Um geplante Sicherungen auszuschalten, entferne das Häkchen bei *Sicherungen automatisch erstellen* und klicke auf *Zeitplan speichern*. Der Ausdruck bleibt erhalten, sodass du die Sicherungen später wieder einschalten kannst. Er wird weiterhin geprüft – ein ungültiger Ausdruck wird nie gespeichert –, aber solange die Sicherungen ausgeschaltet sind, darf das Feld auch leer sein.
!!!

<a id="restoring"></a>

## Wiederherstellen

Eine Datenbank kann nicht ersetzt werden, während Marginalia sie verwendet. Deshalb findet eine Wiederherstellung beim **nächsten Start** statt:

1. Klicke neben der Sicherung auf **Beim Neustart wiederherstellen** und bestätige.
   Der Tab zeigt *Database restore is scheduled. Restart the application to apply it.* – mit **Wiederherstellung abbrechen** machst du das rückgängig.
2. Starte Marginalia neu: Beende die [Desktop-App](../getting-started/desktop-app.md) und starte sie wieder, oder führe auf dem [Server](../getting-started/docker-server.md) `docker compose restart` aus.

Beim Start wird die aktuelle Datenbank nach `db-backups/pre-restore-<time>-marginalia.sqlite` verschoben – sie erscheint in der Liste, sodass sich eine Wiederherstellung rückgängig machen lässt, indem du diese Datei wiederherstellst –, und die Sicherung tritt an ihre Stelle. Eine Sicherung aus einer älteren Marginalia-Version wird automatisch aktualisiert.

Die Sicherung wird vor dem Austausch erneut geprüft (dieselben Prüfungen wie bei *Upload Backup*; auch *Restore on restart* lehnt eine Sicherung ab, die sie nicht besteht). Besteht sie die Prüfung nicht oder schlägt ihre Aktualisierung fehl, behält Marginalia die aktuelle Datenbank (oder stellt sie wieder her) und startet normal; die abgelehnte Datei wird nach `db-backups/rejected-restore-<time>-marginalia.sqlite` verschoben, und das Protokoll nennt den Grund.

Alles, was nach der Sicherung entstanden ist, geht verloren: Bücher, Abschnitte und Einstellungen, die seitdem erstellt wurden. Angemeldete Benutzer müssen sich erneut anmelden, wenn sich ihr Konto geändert hat.

<a id="copy-before-an-upgrade"></a>

## Kopie vor einem Upgrade

Wenn eine neue Version von Marginalia die Struktur einer bestehenden Datenbank ändern wird, speichert sie zuvor eine Kopie als `db-backups/pre-migration-<time>-V<version>-marginalia.sqlite`, wobei die Version diejenige ist, auf der die Datenbank stand. Die Kopie steht in der Liste der Sicherungen, sodass sich ein Upgrade rückgängig machen lässt, indem du die alte Version von Marginalia installierst und diese Kopie [wiederherstellst](#restoring). Die letzten drei Kopien werden aufbewahrt. Eine neue Installation hat nichts zu kopieren, und wenn die Kopie nicht erstellt werden kann (zum Beispiel weil der Datenträger voll ist), steht das im Protokoll, und das Upgrade läuft weiter.

Eine Migration, die auf halbem Weg fehlschlägt, wird von selbst zurückgerollt, und Marginalia startet nicht; die Kopie ist für ein Upgrade gedacht, das durchgelaufen ist, aber etwas bewirkt hat, das du nicht willst.

<a id="moving-to-another-computer"></a>

## Auf einen anderen Computer umziehen

1. Erstelle eine Sicherung und lade sie mit **Herunterladen** herunter.
2. Installiere Marginalia auf dem neuen Computer und lege beim ersten Start einen temporären Administrator an.
3. **Sicherung hochladen**, **Beim Neustart wiederherstellen**, neu starten.
4. Melde dich mit den Konten aus der Sicherung an.

Kopiere auch den Ordner `data` (Buchsicherungen und die Bilder der Abschnitte) und den Ordner `extensions` aus dem alten [Datenordner](index.md#the-data-folder). Oder beende einfach Marginalia und kopiere den gesamten Ordner `.marginalia`.
