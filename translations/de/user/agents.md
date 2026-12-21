---
label: Agenten (experimentell)
order: 958
icon: cpu
---

# Agenten (experimentell)

!!!warning Experimentell
Agenten sind neu in 1.4.0 und wurden mit echten Modellen bisher wenig erprobt. Rechne mit Ecken und Kanten: Tool-Aufrufe, die ein schwaches Modell falsch macht,
Läufe, die mehr Tokens kosten als gedacht, ein Prüfbildschirm, der mehr Arbeit macht als nötig, und Verhalten, das sich
zwischen Versionen ändert. Dein Buch ist geschützt (der Agent arbeitet an einer Kopie, das Ergebnis wird geprüft und vor dem
Übernehmen wird eine Sicherung angelegt), aber **bewahre eine eigene Sicherung eines Buchs auf, bevor du das Ergebnis eines Agenten übernimmst**, lege ein Token-Budget fest und beobachte die
ersten Läufe in der [Konsole](#the-console). Berichte darüber, was schiefgegangen ist, sind willkommen.
!!!

Ein **Agent** ist ein Modell, das selbstständig und über lange Zeit an einem deiner Bücher arbeitet und dabei die [Befehle](commands/index.md),
die du ihm erlaubst, als seine Tools aufruft: Er kann die Geschichte lesen, sie mit dem Lorebook abgleichen und dir berichten. Im Tab **Buch-Agenten**
legst du sie an, bestimmst, was jeder darf, startest und stoppst ihre Läufe, sprichst mit ihnen in der [Konsole](#the-console) und klonst sie.
Der Tab **Lorebook-Agenten** ist dasselbe für Agenten, die an einem Lorebook statt an einem Buch arbeiten, siehe [Lorebook-Agenten](#lorebook-agents).

**Starten** lässt den Agenten laufen: Er arbeitet im Hintergrund, Runde für Runde, und ruft die von dir erlaubten Befehle und seine eigenen Datei-Tools auf, bis er
fertig ist, dich etwas fragt, ein Limit erreicht oder du ihn pausierst oder stoppst (siehe [Ein Lauf](#a-run)). Er arbeitet an einer verborgenen [Kopie](#the-working-copy) des
Buchs, sodass dein Buch nie angerührt wird, während er arbeitet (das Buch selbst ist [gesperrt](#the-book-is-locked)); wenn er fertig ist,
[prüfst du sein Ergebnis](#reviewing-the-result) und übernimmst, was du möchtest.

Die Tabs gibt es nur, wenn dir ein Administrator die [Berechtigung](administration/permissions.md) **Agenten** erteilt hat (Administratoren haben
sie immer, aber die Limits sind für alle gleich: die Standardwerte, sofern sie nicht die Einstellungen ihrer eigenen Berechtigung ausfüllen. Ein Administrator, der mehr Agenten, Läufe oder Platz im Arbeitsbereich braucht, stellt das also dort ein; ein geändertes Limit erreicht einen arbeitenden Lauf, wenn er pausiert und fortgesetzt wird). Auf dem Smartphone ist jeder Agent eine Karte mit denselben Schaltflächen, siehe [Auf dem Smartphone](#on-a-phone).

<a id="the-table"></a>

## Die Tabelle

| Spalte | |
|---|---|
| **Agenten-ID** | Die Kennung des Agenten. |
| **Name** | Der Name, den du ihm gegeben hast. |
| **Buch** | Das Buch, an dem der Agent arbeitet. |
| **Status** | Was sein Lauf gerade tut: *Läuft*, *Wartet auf dich*, *Wartet auf Zustimmung*, *Wird pausiert*, *Pausiert*, *Wird gestoppt*, *Gestoppt, Ergebnis behalten*, *Fertig, wartet auf die Prüfung*, *Angewendet*. Ein Agent ohne Lauf zeigt *Läuft nicht* an, oder *Deaktiviert*, wenn er ausgeschaltet ist. |
| **Letzter Lauf** | Wann der neueste Lauf des Agenten gestartet ist, *nie* bei einem Agenten ohne Lauf. |

![Der Tab „Agenten“](../images/agents-tab.png)

Über der Tabelle grenzen zwei Felder die Liste ein: **Name** und **Buch** zeigen nur die Agenten, deren Name oder Buchname alle Wörter enthält, die du eingibst, in beliebiger Reihenfolge und unabhängig von Groß- und Kleinschreibung. Die Spaltenköpfe **Name**, **Buch**, **Status** und **Letzter Lauf** sortieren die Tabelle (erneutes Drücken kehrt die Reihenfolge um; die nie gelaufenen Agenten stehen zuerst, wenn der letzte Lauf aufsteigend sortiert ist). Auf dem Smartphone ordnet eine Auswahl **Sortieren nach** über den Karten diese nach Name, Status oder dem neuesten Lauf zuerst.

Die Schaltflächen am Ende einer Zeile hängen vom Lauf ab:

| Schaltfläche | |
|---|---|
| **Starten** | Öffnet ein Menü. **Sofort starten**: Der Agent arbeitet selbstständig an seiner Aufgabe (seinen Anweisungen), und du hörst von ihm, wenn er etwas fragt oder fertig ist. **In der Konsole starten**: öffnet die [Konsole](#the-console) und sagt dem Agenten, noch nicht zu arbeiten, sondern dich sofort zu fragen, was er tun soll; der Lauf ist dann ein [Gespräch](#a-run), das so lange weitergeht, bis du **Beenden** drückst. |
| **Fortsetzen** | Führt einen pausierten oder gestoppten Lauf weiter (wird anstelle von **Starten** angezeigt). Dabei wird nach einer optionalen Notiz an den Agenten gefragt, siehe [Einen Lauf fortsetzen](#resuming-a-run). |
| **Pausieren** | Pausiert einen Lauf, der arbeitet oder auf dich wartet. |
| **Jetzt pausieren** | Wird angezeigt, während der Agent arbeitet: pausiert ihn, ohne das Ende der Runde abzuwarten, siehe [Pausieren und Stoppen](#a-run). |
| **Konsole** | Öffnet die [Konsole](#the-console) des Agenten. |
| **Stopp** | Fragt, ob du **das Ergebnis behalten** (der Lauf kann später fortgesetzt werden) oder es **verwerfen** möchtest. |
| **Bearbeiten** | Öffnet den Agenten. |
| **Clone** | Kopiert den Agenten, siehe [Klonen](#cloning). |
| **Löschen** | Verschiebt den Agenten mitsamt seinen Läufen in den [Papierkorb](trash.md). |

Das Starten wird mit Angabe des Grundes abgelehnt, wenn der Agent deaktiviert ist, kein Modell hat oder du bereits so viele Läufe hast, wie du gleichzeitig bearbeiten lassen darfst.

![Das Menü der Schaltfläche „Starten“](../images/agent-start-menu.png)

Ein Agent hat höchstens einen Lauf, der noch nicht beendet ist, und ein Buch hat höchstens einen Agenten.
<a id="a-run"></a>

## Ein Lauf

Ein Lauf ist der Auftrag des Agenten. Er arbeitet in Runden: Das Modell wird einmal befragt, es antwortet mit Text und/oder Aufrufen seiner Werkzeuge, die Ergebnisse gehen zurück und so weiter.
Jede Runde wird gespeichert, sodass ein Lauf pausiert und später fortgesetzt werden kann, sogar nach einem Neustart des Servers. Der Agent hat die Befehle, die du erlaubt hast, und
diese eigenen:

| Werkzeug | |
|---|---|
| Dateien | `list_files`, `read_file`, `write_file`, `append_file`, `replace_in_file`, `regex_replace_in_file`, `grep_files`, `move_file`, `copy_file`, `merge_files`, `unzip_file`, `delete_file` in seinem eigenen Arbeitsbereich (Notizen, die er zwischen Läufen behält). Neben dem Arbeitsbereich sieht er die schreibgeschützte Datei `/AGENTS.md`, deine Anweisungen, wie der Lauf mit ihnen gestartet ist, die er jederzeit wieder lesen, aber nie ändern kann. `list_files` und `grep_files` nehmen ein Namensmuster entgegen (`glob`, zum Beispiel `*.md` oder `chapters/*.md`), `copy_file` kopiert einen Ordner mit allem darin (ein schneller Weg, eine Version der Notizen aufzubewahren), `merge_files` fügt mehrere Dateien zu einer zusammen, ohne dass der Text durch das Modell läuft (der letzte Name eines Pfads darf ein Muster wie `/chapters/*.md` sein), `unzip_file` entpackt eine [ZIP-Datei](#unpacking-a-zip-file) des Arbeitsbereichs in einen neuen Ordner. `replace_in_file` und `regex_replace_in_file` nehmen auch einen **Ordner** als Pfad entgegen: Sie ändern jedes Vorkommen in allen Textdateien darunter (nur in den Dateien, deren Name zu `glob` passt, wenn angegeben) und melden `path: n replacements` für jede Datei. Das ist ein **Probelauf** (nichts wird geschrieben, der Bericht sagt, was sich ändern würde), sofern der Agent nicht `dry_run` mit false übergibt; es gilt alles oder nichts (wenn eine Datei nicht geschrieben werden kann, wird keine geändert), und der Befehl wird abgelehnt, ohne etwas zu ändern, wenn sich mehr als `max_files` (100, sofern der Agent nicht mehr angibt) Dateien ändern würden. Auch bei einer einzelnen Datei ist ein Probelauf möglich. `list_command_results` und `save_command_result` bewahren das lange Ergebnis eines Befehls auf, ohne dass der Agent es noch einmal ausschreiben muss: Die letzten zehn Ergebnisse werden vollständig aufbewahrt (ein langes sieht der Agent gekürzt), und eines wird anhand seiner Nummer in einer Datei gespeichert, das neueste, wenn keine angegeben ist; die Datei gibt er dann als `@file:/path` weiter. |
| `@file:/path` | Kein Werkzeug, sondern eine Art, eines aufzurufen: Ein Textargument eines Befehls, das genau `@file:/notes/chapter.md` ist, wird durch den Inhalt dieser Datei aus dem Arbeitsbereich des Agenten ersetzt. So kann der Agent einen langen Text einmal in eine Datei schreiben, ihn prüfen und an einen Befehl übergeben (das Ergebnis zeigt den kurzen Verweis im Aufruf, der Befehl erhält den Text). `write_file` und `append_file` nehmen ihn auch als Inhalt entgegen, was eine Datei kopiert oder an eine andere anhängt: Eine lange Datei kann in Teilen geschrieben werden, jeder Teil innerhalb der längsten Antwort des Modells, und auf diese Weise zusammengesetzt werden. |
| `@result` | Wie `@file:`, aber für das Ergebnis eines Befehls: Ein Textargument, das genau `@result` ist, wird durch das gesamte Ergebnis des letzten Befehls ersetzt, den der Agent aufgerufen hat, `@result:3` durch das Ergebnis mit dieser Nummer (`list_command_results` zeigt die Nummern). Ein erzeugter Text geht so von einem Befehl zum nächsten oder in `write_file` und `append_file`, ohne dass der Agent ihn ausschreibt. |
| `search_manual`, `read_manual_page` | Etwas im Benutzerhandbuch von Marginalia nachschlagen (dieselben Seiten, die der Hilfe-Assistent liest): wie eine Prompt-Vorlage oder ein Makro funktioniert, was eine Lorebook-Einstellung bewirkt. Nur lesend; jeder Agent hat diese Werkzeuge. |
| `view_image` | Sieht sich eine Bilddatei seines Arbeitsbereichs an (PNG, JPEG, GIF oder WebP): Das Bild wird dem Modell in der nächsten Nachricht gezeigt. Nur ein Agent, dessen Modell als bildfähig markiert ist (**Das Modell sieht Bilder** beim Agenten), hat dieses Werkzeug. Ein großes Bild wird vor dem Senden verkleinert, von einem GIF wird das erste Einzelbild gezeigt, und nur die neuesten vier Bilder bleiben vor dem Modell (ein älteres wird zu einer Notiz, und der Agent kann es sich erneut ansehen). Die Bilder kommen von dir (**Datei hochladen** oder [an eine Nachricht angehängt](#the-console)); der Agent kann keine erstellen. |
| Bilder für Befehle | Ein Befehl, der Bilder an ein eigenes Modell sendet, wie [`generate-lore-entry`](extensions/lore-generator.md#commands), nimmt einen Parameter `images` entgegen: eine Liste von Pfaden zu Bilddateien des Arbeitsbereichs (höchstens 8). Sehen können muss sie das Modell des Befehls, nicht das des Agenten; der Agent kann also Bilder übergeben, auch wenn sein eigenes Modell keine Bilder sieht. |
| `update_plan` | Seine To-do-Liste. |
| `report` | Ein Befund für dich (was er gefunden hat, wo und wie schwerwiegend: *Notiz*, *Warnung* oder *Problem*). Der Agent macht danach weiter; du liest die Befunde in der [Konsole](#the-console) und in der [Überprüfung](#reviewing-the-result), getrennt von seinem Abschlussbericht. Ein Befund pro Aufruf, höchstens 200 pro Lauf. |
| `get_run_status` | Wie viele Runden und Tokens er verbraucht hat, wie viel Kontext und wie lang die längste Antwort ist, die er schreiben kann; sein Plan; und seine Unteragenten: für jeden eine Zeile mit Zustand, Runde, Tokens, dem, was er zuletzt getan hat, und seiner Aufgabe. Diese Grenzen seines Modells werden dem Agenten auch in seinem Prompt mitgeteilt, sodass er einen langen Text in Teilen schreibt. |
| `checkpoint`, `checkpoint_list`, `checkpoint_diff`, `checkpoint_restore`, `checkpoint_delete` | Seine [Kontrollpunkte](#checkpoints): speichert einen Wiederherstellungspunkt der Arbeitskopie und seines Arbeitsbereichs (mit einer Bezeichnung), listet die Punkte auf, zeigt, was sich seit einem davon geändert hat (die Einstellungen, Teile, Lorebooks und Einträge des Buchs, die hinzugefügt, geändert oder gelöscht wurden, und die Dateien des Arbeitsbereichs; mit einem Pfad nur diese Datei oder diesen Ordner und bei einer Textdatei die Sätze, die sich unterscheiden), kehrt zu einem zurück (wenn die Runde endet) und löscht einen, den er nicht braucht. |
| `get_sync_report` | Nur nach einem Fortsetzen, das Änderungen von dir übernommen hat: listet erneut auf, was du im Buch geändert hast, während der Lauf pausiert war, und was davon in die Kopie des Agenten gelangt ist, siehe [Einen Lauf fortsetzen](#resuming-a-run). |
| `request_compaction` | Verdichtet seinen eigenen Kontext: Wenn die Runde endet, schreibt er die Zusammenfassung seiner bisherigen Arbeit, wie bei `/compact`. Er wird angewiesen, vorher seine Notizen in einer Datei zu speichern. Siehe [Der Kontext füllt sich](#running-a-command-yourself). |
| `ask_user` | Eine Frage an dich. Der Lauf wartet (*Wartet auf dich*). |
| `finish` | Sein Bericht: Der Lauf ist *Erledigt*. Der Bericht wird als Begründung des Status angezeigt. |

So endet ein Arbeitsabschnitt eines Laufs:

- **Wartet auf dich:** Der Agent hat ohne Werkzeugaufruf geantwortet oder dich etwas gefragt. Antworte ihm in der [Konsole](#the-console).
- **Erledigt:** Der Agent hat `finish` aufgerufen (in einem Lauf, den du *sofort* gestartet hast). Ein Lauf, den du *in der Konsole* gestartet hast, ist ein Gespräch: Der Bericht des Agenten kommt wie eine Frage zu dir, der Lauf wartet auf deine nächste Nachricht, und nur **Beenden** in der Konsole (oder **Stopp**) beendet ihn. Das Ergebnis eines Laufs mit dem Status *Erledigt* wartet auf deine [Überprüfung](#reviewing-the-result).
- **Pausiert**, mit Begründung: Die Höchstzahl an Runden, das Token-Budget oder die Kontextgrenze ist erreicht, das Modell konnte nicht befragt werden (ein Fehler
  des Anbieters, dein Limit für die KI), oder der Server wurde neu gestartet. **Fortsetzen** macht bei der letzten vollständigen Runde weiter, siehe [Wenn der Server stoppt](#when-the-server-stops).
- **Failed:** Die Ausführungsumgebung selbst ist ausgefallen; die Begründung sagt, was passiert ist.

**Pausieren** wird zwischen zwei Runden wirksam: Die laufende Modellanfrage und die laufenden Aufrufe werden zuerst abgeschlossen. Das kann lange
dauern (ein langsames Modell, eine lange Generierung), deshalb gibt es **Jetzt pausieren**: Damit wird die Anfrage an das Modell abgebrochen, dessen Antwort verworfen wird, ebenso der laufende
Aufruf; die nicht ausgeführten Aufrufe der Runde werden entsprechend beantwortet, und der Lauf ist im Nu *Pausiert*. Was die verworfene Anfrage
gekostet hätte, ist verloren; setze wie gewohnt fort. **Stopp** macht dasselbe: Es wird nicht auf die laufende Anfrage oder den laufenden Aufruf gewartet, sie werden abgebrochen, und der Lauf endet sofort
(behalten oder verworfen, je nach deiner Wahl).

![Die Rückfrage beim Stoppen eines Laufs](../images/agent-stop.png)

Ein laufender Befehl wird zum Stoppen aufgefordert, und ein Befehl, der so geschrieben ist, dass er gestoppt werden kann (die Befehle, die mit einem Modell schreiben, Suchen und Ersetzen), endet sofort und lässt stehen, was er
bis dahin getan hat. Ein Befehl, der nicht gestoppt werden kann, wird möglicherweise noch zu Ende ausgeführt; in beiden Fällen wird dem Agenten gesagt, dass nicht bekannt ist, ob der Aufruf ausgeführt wurde, und er prüft den Zustand mit einem
Lesebefehl, wenn er weitermacht. Die Befehle der Unteragenten werden auf dieselbe Weise abgebrochen, wenn der Lauf pausiert, gestoppt oder ihm eine Nachricht zur sofortigen Zustellung geschickt wird.

Während der Agent auf einen freien Platz bei seinem Modell wartet (siehe [Ein Modell, mehrere Agenten](#one-model-several-agents)), ist er im Status *Läuft*; **Pausieren** oder **Stopp** beenden dieses Warten sofort.
<a id="the-console"></a>

## Die Konsole

**Konsole** öffnet ein Fenster für den neuesten Lauf des Agenten, mit acht Tabs: **Lauf**, **Läufe**, **Arbeitsbereich**, **Checkpoints**, **Kontext**, **Buchkopie**, **Unteragenten** und **Diagnose**.

![Ein in der Konsole gestarteter Lauf: Der Agent fragt, was zu tun ist](../images/agent-console-start.png)

**Lauf** zeigt das *Transkript*: was du dem Agenten gesagt hast, was er gesagt hat (beides als [Markdown](https://commonmark.org/help/), sodass Listen, Überschriften und Hervorhebungen auch so erscheinen) und jeden Befehl und jedes Datei-Werkzeug, das er aufgerufen hat, auf eine Zeile mit den
Argumenten eingeklappt (klicke darauf, um sie und das Ergebnis als reinen Text zu sehen). Wenn das Modell seine **Überlegungen** sendet (was es vor der Antwort gedacht hat), zeigt ein eingeklappter Block *Reasoning* sie vor der Antwort an, und auch der Download enthält sie. Ob du welche bekommst, hängt vom Modell und vom Server ab: Das Modell muss sie übermitteln, und bei deiner KI muss Reasoning eingeschaltet sein. Während eine Anfrage läuft, zeigt die Konsole in einem mit *Arbeitet ...* markierten Block am Ende des Transkripts, oberhalb der wartenden Nachrichten, was das Modell bisher geschrieben hat (seine Überlegungen, aufgeklappt, damit du ihnen folgen kannst, und seinen Text); wenn die Runde vorbei ist, wird er durch die echten Blöcke ersetzt. Solange er angezeigt wird, liest die Konsole den Lauf zweimal pro Sekunde, sonst alle zwei Sekunden. So wird nur der Agent selbst angezeigt, nicht seine Unteragenten, und was das Modell innerhalb eines Aufrufs schreibt (etwa eine lange Datei), erscheint erst, wenn die Runde vorbei ist. Bei jeder Nachricht steht rechts in der ersten Zeile, wann sie geschrieben wurde (die Uhrzeit, mit dem Datum, wenn es an einem anderen Tag war; fahre mit der Maus darüber, um den vollständigen Zeitpunkt zu sehen), sodass du erkennen kannst, wie lange der Agent gearbeitet und wann er aufgehört hat. Der Zustand des Laufs, der **Kontext** (wie viele Tokens die letzte Anfrage vom Limit des Modells verbraucht hat, damit du siehst, wie nah der Lauf an einer Pause ist), die Runden und verbrauchten Tokens (und das Token-Budget, falls es eines gibt) bleiben darüber stehen und das Feld für deine Nachricht darunter, während das Transkript scrollt. Worauf der Agent wartet, steht im Transkript an der Stelle, an der es geschrieben wurde, als eigene Sprechblase, die dort bleibt, wenn der Lauf weitergeht:

![Die Konsole, während der Agent arbeitet: Eine Nachricht des Autors wartet in der Warteschlange](../images/agent-console-run.png)

- eine **Frage des Agenten**, wenn beim Lauf *Wartet auf dich* steht; schreibe die Antwort in das Feld und drücke **Senden** (oder **Ctrl+Enter**), und der Agent macht weiter;
- einen **Bericht des Agenten**, wenn er `finish` aufgerufen hat.

![Die Frage eines Agenten mit den Antworten, die er vorschlägt](../images/agent-console-question.png)

![Der Bericht des Agenten am Ende einer Unterhaltung](../images/agent-console-report.png)

![Die Frage eines Agenten mit den Antworten, die er vorschlägt](../images/agent-console-question.png)

![Der Bericht des Agenten am Ende einer Unterhaltung](../images/agent-console-report.png)

Die Zeile über dem Transkript zeigt den Zustand des Laufs und seine Zahlen: die Runden, die Größe des Kontexts im Verhältnis zu seiner Obergrenze, das **Antwortlimit** (die höchste Zahl an Tokens, die das Modell des Agenten in einer Antwort schreiben kann; ein Aufruf, der mehr braucht, wird abgeschnitten, deshalb schreibt der Agent lange Texte in Teilen) und die Tokens insgesamt. Wenn der Agent einen Plan erstellt hat (`update_plan`), erscheint dort eine Schaltfläche **Plan** mit den erledigten Schritten von allen (**Plan 2/5**); sie öffnet die Schritte in einem Popover, jeden mit einer Markierung für *Erledigt*, *In Arbeit* oder *Offen*. Wenn er Erkenntnisse gemeldet hat (`report`), öffnet eine Schaltfläche **Erkenntnisse** mit deren Anzahl (**Erkenntnisse 3**) sie auf dieselbe Weise, jede mit ihrem Schweregrad. Die Erkenntnisse werden mit dem Lauf gespeichert, sie sind also auch nach einer Pause, nach einem Neustart und beim Ansehen eines älteren Laufs im Verlauf noch da; die Markdown-Datei eines Laufs (**Herunterladen**) enthält sie in einem Abschnitt **Erkenntnisse**.

![Der Plan des Agenten](../images/agent-console-plan.png)

![Die Erkenntnisse des Agenten](../images/agent-console-findings.png)

In einer Unterhaltung kannst du auch schreiben, während der Agent **arbeitet**. Die Nachricht wird **in die Warteschlange gestellt**: Sie erscheint als gestrichelte Sprechblase am Ende des Transkripts, und der Agent
liest sie, sobald die Runde, in der er gerade steckt, vorbei ist: Die Anfrage an das Modell, die unterwegs ist, und die Aufrufe, die es gemacht hat, werden zuerst abgeschlossen, und die nächste Anfrage enthält bereits
deine Nachricht (mehrere wartende Nachrichten gehen zusammen als eine). Wenn er nicht einmal darauf warten soll, drücke die
kleine Schaltfläche **Jetzt senden** (Blitz) an der Sprechblase: Der Agent bricht die Runde ab, in der er steckt (die Anfrage an das Modell wird abgebrochen, ein Befehl, der auf deine Freigabe gewartet hat,
wird abgelehnt, nicht ausgeführte Aufrufe werden als übersprungen markiert), und liest als Nächstes deine Nachricht. Die Schaltfläche mit dem **Papierkorb** daneben nimmt die Nachricht zurück, solange der Agent
sie noch nicht gelesen hat (dasselbe gilt für einen wartenden Befehl). Bereits ausgeführte Befehle bleiben ausgeführt. Wartende Nachrichten und Befehle bleiben über einen Neustart des Servers hinweg erhalten (sie werden gelesen, wenn du den Lauf fortsetzt), und
ein Lauf, der keine Unterhaltung ist (*sofort* gestartet), nimmt keine Nachrichten an, während er arbeitet.
<a id="running-a-command-yourself"></a>

### Selbst einen Befehl ausführen

Unter dem Protokoll befindet sich die Befehlszeile der Anwendung (die des Story-Tabs: Tippe `/`, die Liste und die Hilfe zum Befehl erscheinen darüber) mit dem, was du am Agenten ausführen kannst: `/compact`, `/clear-workspace` und die
[Befehle, die der Agent aufrufen darf](#allowed-commands), die nur Daten lesen oder hinzufügen (ein Befehl, der Daten ändert oder entfernt, wird nicht angeboten, denn er würde dich in einem Fenster des Buchs um Bestätigung bitten, das ein Lauf nicht hat). Den Befehl führst du aus, nicht der Agent: Ihm wird in einer Nachricht von dir mitgeteilt, dass du ihn ausgeführt hast und was er geantwortet hat (und dass das, was er zuvor gelesen hat, veraltet sein kann, falls der Befehl die Arbeitskopie geändert hat). So glaubt er nie, einen Aufruf gemacht zu haben, den er nicht gemacht hat. Das funktioniert wie eine Nachricht:
Wo der Lauf wartet (*Wartet auf dich*) oder *Pausiert* ist, wird der Befehl sofort ausgeführt, und der Lauf bleibt, wie er ist; wo eine [Konversation](#the-console) arbeitet, wird er
in die Warteschlange gestellt, als gestrichelte Sprechblase mit der Kennzeichnung *Befehl*, und am Ende des Zugs des Agenten ausgeführt, dort, wo der Agent gewartet hätte (der Agent macht deswegen nicht weiter).
Die kleine Schaltfläche **Jetzt ausführen** an der Sprechblase verwirft die Runde, in der sich der Agent befindet, führt den Befehl aus und lässt den Agenten von dort aus weitermachen. Ein Befehl, der lange dauert,
belegt das Eingabefeld: Warte auf ihn, bevor du dem Agenten schreibst.

![Ein Befehl des Autors in der Konsole: /compact](../images/agent-console-command.png)

**`/compact [what to stress]`** gibt den Kontext frei. Der Agent wird gebeten, alles bisher Geschehene zu lesen und eine Zusammenfassung zu schreiben (worum du gebeten hast, was erledigt ist, was er herausgefunden hat,
seine Notizen und sein Plan, was er gerade tun wollte); diese Zusammenfassung ersetzt alles davor in dem, was das Modell liest. Im Protokoll siehst du weiterhin alles
und die Zusammenfassung als eingeklappten Block, **Zusammenfassung der bisherigen Arbeit**; der Export behält sie ebenfalls. Der Text nach dem Befehl, falls vorhanden, gibt an, was die Zusammenfassung betonen soll.
Die Anfrage ist die des Agenten selbst, und ihre Tokens zählen zum Lauf. Die Frage, die dem Agenten gestellt wird, ist sein **Verdichtungsprompt**: der des Agenten, sonst dein
Standard in den [Einstellungen](account.md#templates), sonst der des Administrators, sonst der eingebaute. Ist der Kontext bereits so voll, dass die Anfrage
nicht hineinpasst, werden die ältesten Nachrichten weggelassen (die Zusammenfassung gibt an, wie viele). Tu es, bevor der Kontext voll ist; die Verbrauchszeile zeigt, wie nah er daran ist. Direkt nach der Verdichtung ist der angezeigte Kontext eine Schätzung dessen, was die nächste Anfrage enthalten wird (die Zusammenfassung, der Systemprompt und die Definitionen der Werkzeuge); die erste Antwort des Modells danach ersetzt sie durch die tatsächliche Zahl.

**Der Kontext füllt sich.** Sobald der Kontext des Modells 75 % seiner Obergrenze überschreitet, erhält der Agent nach jeder Runde einen Hinweis (eine Nachricht des Laufs, du siehst sie im
Protokoll): wie voll er ist, und dass er das, was er nicht verlieren darf, in einer eigenen Datei seines Arbeitsbereichs speichern, seinen Plan aktualisieren und `request_compaction` aufrufen soll. Über 90 % sagt der Hinweis, dass der Lauf
anhält, wenn der Kontext voll ist. Verdichtet der Agent nicht, bevor der Kontext den Anteil **Compact at** seiner Definition überschreitet (90 %, wenn du nichts anderes angibst), erledigt der Lauf das selbst: dieselbe Verdichtung, die Zusammenfassung beginnt mit „compacted automatically“, und der Agent wird nicht zusätzlich gewarnt. Eine fehlgeschlagene Verdichtung ändert nichts, der Agent wird informiert, und der Lauf versucht es erst einige Runden später wieder. Die Verdichtung, um die der Agent bittet, ist dieselbe wie deine (sein **Verdichtungsprompt**, siehe [Einen Agenten erstellen und bearbeiten](#creating-and-editing-an-agent), ihre Tokens zählen zum Lauf); schlägt sie fehl, wird nichts geändert, und der Agent wird informiert.
Die Hinweise benötigen eine Kontextobergrenze: die niedrigste aus der Obergrenze des Agenten und den Limits seines Modells.

**Ein Aufruf, den der Modellserver nicht lesen konnte.** Wenn ein Modell innerhalb eines Aufrufs einen langen Text schreibt, kann seine Antwort mitten im Text enden (das Limit für *eine Antwort*, die **reply tokens** des Protokolls oder die **max completion tokens** der KI, ist erreicht, ein Standardwert des Servers gilt, wenn keines von beiden gesetzt ist, oder das Modell hört einfach auf; der Kontext, so voll er auch ist, ist ein anderes Limit), und der Server weist den unvollständigen Aufruf zurück („Failed to parse tool call arguments as JSON“). Mit derselben Konversation erneut zu fragen, würde denselben Fehler hervorbringen, deshalb pausiert der Lauf nicht einfach: Dem Agenten wird im Protokoll mitgeteilt, dass seine letzte Antwort nicht verwendet werden konnte und nichts getan wurde, und dass er langen Text in mehreren kleineren Schritten in eine Datei seines Arbeitsbereichs schreiben soll; dann wird er erneut gefragt, bis zu dreimal hintereinander. Schlägt es weiterhin fehl, pausiert der Lauf, und das, was ihm gesagt wurde, bleibt im Protokoll, sodass ein **Fortsetzen** eine andere Frage stellt als die, die fehlgeschlagen ist. Dasselbe gilt für einen Unteragenten.

Ein Aufruf, der abgeschnitten wurde, aber die Anwendung erreicht hat (das Ergebnis des Aufrufs lautet „not valid JSON ... cut off in the middle“), bleibt so im Protokoll, wie das Modell ihn geschrieben hat, sodass du ihn lesen kannst, wird aber mit leeren Argumenten an das Modell zurückgeschickt: Ein Server, der die früheren Aufrufe erneut liest, würde sonst jede folgende Anfrage ablehnen, und der Lauf könnte ohne Zurückspulen nicht weitergehen.

**Ausufernde Aufrufe.** Ein Modell kann in eine Schleife geraten und in einer Antwort hunderte Male denselben Aufruf schreiben; die Ergebnisse würden den Kontext vor der nächsten Anfrage füllen. Der Lauf führt höchstens 32 Aufrufe einer Antwort aus, und eine Wiederholung eines Aufrufs, der nur liest (dasselbe Werkzeug mit denselben Argumenten in derselben Antwort), wird nur einmal ausgeführt. Die ausgelassenen Aufrufe stehen nicht im Protokoll, und der Agent erhält einen Hinweis, der das sagt.

**Sich im Kreis drehen.** Ein Modell kann sich auch über viele Antworten hinweg wiederholen: dieselbe Abfrage (Dateien auflisten, Lorebooks auflisten ...) mit demselben Ergebnis, Runde um Runde, ohne voranzukommen. Darauf achtet der Lauf. Macht der Agent Runden, in denen er nur nachsieht, nichts ändert und die früheren gleichen (dieselben Aufrufe, dieselben Ergebnisse), wird ihm bei der dritten mitgeteilt, dass sich nichts geändert hat. Macht er weiter, werden ihm bei der fünften für eine Anfrage seine Werkzeuge entzogen: Er muss in Klartext antworten, was er getan hat und was ihn blockiert, und der Lauf **pausiert** mit dieser Antwort als letzter Nachricht, sodass du siehst, warum er feststeckte, statt für weitere hundert Runden zu bezahlen. **Fortsetzen** (oder eine Nachricht an ihn) gibt die Werkzeuge zurück und beginnt von vorn zu zählen. Eine Runde, in der sich etwas geändert hat oder während Unteragenten arbeiten, wird nicht mitgezählt. Ein Unteragent, der sich wiederholt, wird auf dieselbe Weise angehalten, und was er gesagt hat, ist seine Antwort an den Agenten, der ihn gestartet hat.

**`/clear-workspace [what to keep]`** löscht die Dateien und alle Ordner des [Arbeitsbereichs](#the-working-copy) des Laufs (nachdem du bestätigt hast, wie bei der Schaltfläche des Arbeitsbereichs). Nenne danach,
was behalten werden soll, durch Leerzeichen getrennt: Dateien, Ordner (mit allem darin) oder Muster wie `*.md` oder `chapters/*.md`, einen Pfad mit Leerzeichen in doppelten Anführungszeichen
(`/clear-workspace /notes.md "/my drafts" *.png`). Die Ordner oberhalb einer behaltenen Datei bleiben erhalten. Ist etwas Genanntes nicht vorhanden, wird nichts gelöscht. `/AGENTS.md` und die Checkpoints sind nicht
Teil des Arbeitsbereichs und werden nie angerührt. Dem Agenten wird mitgeteilt, was gelöscht und was behalten wurde. Im Protokoll ist ein Befehl, den du ausgeführt hast, eine Sprechblase mit dem Befehl und dem, was er geantwortet hat.

Wenn das Modell des Agenten Bilder sieht (siehe [Einen Agenten erstellen und bearbeiten](#creating-and-editing-an-agent)), steht **Bild anhängen** neben **Senden**: Wähle eine PNG-, JPEG-, GIF- oder WebP-Datei aus oder füge ein Bild aus der Zwischenablage
in das Nachrichtenfeld ein (**Ctrl+V**), und es wartet über dem Feld (das Kreuz nimmt es zurück), bis du sendest. Bis zu acht Bilder können mit einer Nachricht gesendet werden; der Text darf leer sein.
Die Bilder werden im Ordner **uploads** des Arbeitsbereichs gespeichert (ein bereits vergebener Name erhält eine Nummer: `map-2.png`), innerhalb der Limits und Regeln des Arbeitsbereichs,
und dem Modell werden sie zusammen mit deiner Nachricht gezeigt. Lösche sie im Tab **Arbeitsbereich**, wenn du sie nicht mehr brauchst.

Die Schaltflächen unten sind **Pausieren**, **Fortsetzen** und **Stopp**, die das tun, was sie auch in der Tabelle tun, und **Beenden**, das einen Lauf beendet, der auf dich wartet (seine Arbeit ist vorbei, *Erledigt*).

Das Fenster sieht alle zwei Sekunden nach dem Lauf, solange es geöffnet ist; **Aktualisieren** tut das sofort. Der Tab **Lauf** zeigt den letzten Lauf, der nicht verworfen wurde, sodass ein abgeschlossener oder fehlgeschlagener Lauf dort weiterhin gelesen werden kann, bis der Agent einen neuen Lauf startet; ältere Läufe befinden sich unter **Läufe**.

**Läufe** ist der Verlauf des Agenten: jeder Lauf, den er hatte, der neueste zuerst, mit Datum, Status, Runden, Tokens und Ergebnis. Mit dem Auge **öffnest** du einen
Lauf im Tab **Lauf** und liest seine Schritte und seinen Bericht erneut (der geöffnete Lauf bleibt dort, bis du einen anderen öffnest), mit dem Pfeil **lädst** du
sein Protokoll als Markdown-Datei herunter (was wann gesagt wurde, jeder Befehl mit seinen Argumenten und seinem Ergebnis, der Bericht, die Konversationen der Unteragenten), und mit dem Papierkorb **löschst** du ihn.
Ein gelöschter Lauf wandert in den [Papierkorb](trash.md). Ein laufender Lauf kann nicht gelöscht werden, stoppe ihn zuerst. Läufe, die du gestoppt und **verworfen** hast, stehen ebenfalls in der Liste,
sodass du lesen kannst, was sie getan haben, oder sie löschen kannst; der Tab **Lauf** zeigt sie nur, wenn du sie öffnest.

![Der Tab „Läufe“](../images/agent-runs.png)

**Arbeitsbereich** zeigt die Dateien des Agenten: seine Notizen und Berichte, die er zwischen den Läufen behält. Klicke auf einen Ordner, um hineinzugehen (**Nach oben** geht zurück), klicke auf eine
Textdatei, um sie zu lesen, nutze die Pfeile, um eine Datei herunterzuladen, oder den Papierkorb, um sie zu löschen, und **Leeren** löscht alles (veraltete Notizen führen einen neuen Lauf in die Irre).
**Neuer Ordner** legt im geöffneten Ordner einen Ordner an, und **Datei hochladen** legt dort eine Datei von deinem Computer ab, sodass du dem Agenten
ein Briefing, einen Styleguide oder einen Entwurf geben kannst. Es gelten dieselben Regeln wie für die eigenen Dateien des Agenten: Namen dürfen kein `\ < > : " | ? *` und keinen Punkt
oder Leerzeichen am Ende haben und nicht zu lang oder zu tief verschachtelt sein, die Limits für Dateigröße und Anzahl der Dateien gelten, und eine hochgeladene Datei muss Text (UTF-8) sein,
weil der Agent nur Text lesen kann, ein Bild (PNG, JPEG, GIF oder WebP, erkannt am Inhalt der Datei, nicht an ihrem Namen;
bis zu 5 MB, und es zählt wie jede Datei zur Gesamtgröße und zur Anzahl der Dateien) oder eine Zip-Datei (bis zu 10 MB, wird unverändert aufbewahrt; der Agent entpackt sie, siehe [unten](#unpacking-a-zip-file)). Eine Datei wird durch einen Upload nie ersetzt: Lösche zuerst die alte.
Dateien können nicht geändert werden, während der Agent arbeitet, pausiere ihn zuerst. Der Arbeitsbereich hat ein Limit für Gesamtgröße, Dateigröße und Anzahl der Dateien, das dein Administrator in deiner [Berechtigung](administration/permissions.md#settings-of-a-permission) festlegen kann; die Zeile
unter der Tabelle zeigt an, wie viel belegt ist. Der Name `AGENTS.md` auf der obersten Ebene ist durch deine Anweisungen belegt, die der Agent dort sieht (die Datei kann weder geschrieben noch gelöscht werden).

![Der Tab „Arbeitsbereich“](../images/agent-console-workspace.png)
<a id="unpacking-a-zip-file"></a>

### Eine ZIP-Datei entpacken

Lade im Tab **Arbeitsbereich** eine ZIP-Datei hoch (**Datei hochladen**), wenn der Agent an vielen Dateien auf einmal arbeiten soll, zum Beispiel an den Kapiteln
eines Entwurfs, und bitte ihn, sie zu entpacken: Der Agent hat das Werkzeug `unzip_file`, das `/uploads/draft.zip` in den neuen Ordner
`/uploads/draft` entpackt (oder in einen Ordner, der ihm angegeben wird; der Ordner darf noch nicht existieren). Entpackt wird alles oder nichts, und einem Archiv wird nie vertraut:

- Nur Textdateien (UTF-8), Bilder (PNG, JPEG, GIF, WebP) und ZIP-Dateien werden behalten. Die übrigen Einträge werden ausgelassen und in der Antwort an den
  Agenten genannt. Eine ZIP-Datei im Inneren wird gespeichert, aber nie von selbst entpackt.
- Die Dateien müssen in das passen, wofür der Arbeitsbereich Platz hat (Gesamtgröße, Dateigröße, Anzahl der Dateien), sonst wird nichts entpackt.
- Ein Archiv mit einem Eintrag, der über den Ordner hinausführt (`../x`) oder mit `/` beginnt, wird als Ganzes abgelehnt, ebenso eines, das denselben Namen zweimal enthält (auch
  wenn er sich nur in der Groß- und Kleinschreibung unterscheidet), einen Namen, der zugleich Datei und Ordner ist, mehr als 5 000 Einträge, oder ein verschlüsseltes oder beschädigtes Archiv.
- Eine ZIP-Bombe wird abgelehnt: ein Archiv, das entpackt mehr ergibt, als der Arbeitsbereich fassen kann, oder mehr als das 100-Fache seiner eigenen Größe.

<a id="sub-agents"></a>

## Unteragenten

Ein Agent kann eine Aufgabe an einen **Unteragenten** abgeben: einen Helfer mit eigener Unterhaltung, der eine einzelne Aufgabe erledigt und mit einem Text antwortet. Er hat die Befehle und Dateien des Agenten (oder des Modells, auf dem er läuft, siehe [unten](#models-for-sub-agents)) und arbeitet in derselben Arbeitskopie und demselben Arbeitsbereich (was er am Buch ändert, bleibt erhalten), aber er kennt die Unterhaltung des Agenten nicht, daher muss der Agent alles in der Aufgabe sagen. Der Sinn dabei ist, dass das, was der Unteragent liest und ausprobiert, nicht in den Kontext des Agenten gelangt: ein Kapitel prüfen, die Namen kontrollieren, einen Teil entwerfen.

Stelle im [Agenten](#creating-and-editing-an-agent) unter **Maximale Anzahl Unteragenten** ein, wie viele gleichzeitig arbeiten dürfen. Null (die Voreinstellung) bedeutet keine: Dem Agenten wird nicht einmal gesagt, dass es sie gibt.

- Bei **einem** startet der Agent einen Unteragenten und wartet (er ist *geparkt*), bis der Unteragent fertig ist; der Aufruf liefert dessen Antwort.
- Bei **mehreren** kehrt der Start eines Unteragenten sofort zurück, und der Agent kann weitermachen, weitere starten, nach ihnen sehen (`agent_status`), auf eine Antwort warten (`await_agent`) oder einen anhalten (`cancel_agent`). Der Aufruf, mit dem die Grenze erreicht wird, wartet, bis einer von ihnen beendet ist, und liefert zurück, was zu Ende gegangen ist.

Regeln, die in beiden Fällen gelten:

- Ein Unteragent **liest den ganzen Arbeitsbereich, schreibt aber nur in einen eigenen Ordner**, `/tmp/sub1`, `/tmp/sub2`... (er wird beim Start des Unteragenten angelegt, und was ein früherer Lauf in einem gleichnamigen Ordner hinterlassen hat, wird gelöscht). Seine Antwort wird dort als `result.md` gespeichert, sodass der Agent eine lange Antwort, die abgeschnitten angezeigt wird, vollständig aus dieser Datei lesen kann. Du findest die Dateien im Tab **Arbeitsbereich**; sie belegen einen Teil des Speicherkontingents des Arbeitsbereichs und bleiben, bis du ihn leerst.
- Ein Unteragent läuft auf dem Hauptmodell des Agenten, sofern der Agent kein anderes verlangt, siehe [Modelle für Unteragenten](#models-for-sub-agents).
- Ein Befehl eines Unteragenten, der Daten ändert, folgt der Einstellung **Destruktive Befehle** des Agenten: Bei *Erst fragen* fragt dich dasselbe [Fenster](#asking-you), und dieser Unteragent wartet auf deine Antwort (wird der Lauf pausiert, gilt der Befehl als abgelehnt).
- Ein Unteragent kann **keine Unteragenten starten**, den Lauf nicht beenden, dich nichts fragen und keine Checkpoints anlegen; er endet, indem er mit einem Text antwortet.
- Alles zählt zum **einen Budget des Laufs**: Runden, Tokens, die Grenzen des Modells. Ein Unteragent, der an eine Grenze stößt, scheitert und sagt das; der Agent stößt dann an dieselbe Grenze.
- Wie viele Anfragen gleichzeitig zum Modell unterwegs sind, bestimmt der Wert **Requests to the model at once**, den dir dein Administrator gegeben hat (eine, wenn nichts eingestellt ist): Bei einer wechseln sich der Agent und sein Unteragent ab.
- Aufrufe, die das Buch oder den Arbeitsbereich ändern, werden einer nach dem anderen ausgeführt, egal von wem sie kommen, sodass zwei Unteragenten nie im selben Augenblick schreiben. Sag trotzdem nicht zweien von ihnen, dass sie denselben Teil ändern sollen.
- **Wird der Lauf pausiert, pausieren auch die Unteragenten.** Sie halten an ihrem nächsten stabilen Punkt an (zwischen zwei Anfragen oder zwei Aufrufen, sofort, wenn du sofort pausierst), und was sie gesagt und getan haben, wird mit dem Lauf aufbewahrt, sodass **Fortsetzen** dort weitermacht, wo alles stand: Die Unteragenten setzen ihre Unterhaltung fort, und ein Aufruf des Agenten, der auf einen gewartet hat (`await_agent` oder, bei einer Grenze von einem, `spawn_agent`), wartet wieder, als wäre nichts geschehen. Ein Unteragent, der schon vor der Pause beendet war, ist noch da, sodass der Agent nach ihm fragen kann. Einen Lauf zu stoppen und zu behalten bewirkt dasselbe; ihn zu verwerfen, das Wiederherstellen eines Checkpoints (das Buch, in dem die Unteragenten gearbeitet haben, wird ersetzt) sowie ein Agent, der fertig ist oder dich etwas fragt, beenden sie endgültig. Einem Agenten, der seinen Zug beendet, während noch Unteragenten arbeiten, wird das einmal gesagt; tut er es erneut, werden sie angehalten.
- Ihre Unterhaltungen stehen nicht im Tab **Lauf**. Der Tab **Unteragenten** der Konsole zeigt sie: Wähle oben einen aus, um zu lesen, was der Agent ihm gesagt hat, was er gesagt hat, die Befehle, die er aufgerufen hat, mit ihren Ergebnissen und wie er geendet hat (die Antwort, die er gegeben hat, oder warum er gescheitert ist oder abgebrochen wurde), in denselben Blöcken wie im Transkript. Die Anzeige folgt dem Lauf, während er arbeitet, und zeigt auch die Unteragenten eines älteren Laufs (wähle diesen Lauf zuerst im Tab **Läufe** aus). Ein Aufruf `spawn_agent` im Tab **Lauf** hat eine Schaltfläche **Unteragent**, die dessen Unterhaltung öffnet. Eine Unterhaltung, hinter die der Agent zurückgegangen ist (ein Zurückspulen), ist ausgegraut und als *vom Agenten vergessen* markiert. Der **Download** des Laufs (im Tab **Läufe**) enthält einen Abschnitt für jeden Unteragenten, mit seiner Aufgabe, seinem Zustand und jeder Nachricht und jedem Aufruf.

![Der Tab „Unteragenten“](../images/agent-subagents.png)

<a id="models-for-sub-agents"></a>

### Modelle für Unteragenten

Der Agent hat ein **Hauptmodell**, das oben im Dialog ausgewählt wird. Unter **Modelle für Unteragenten** kannst du weitere hinzufügen, zum Beispiel ein günstiges Modell, das nur liest, oder ein sprachgewandtes, das entwirft. Jedes hat eine **role** (seinen Namen), eine **description** (wann es eingesetzt werden soll: Der Agent liest sie, um zu wählen), seine KI und sein Protokoll, ein optionales **context limit** und das, was es verwenden darf:

![Ein Modell für Unteragenten](../images/agent-models.png)

- **Can use commands and tools.** Ist dies ausgeschaltet, antwortet ein Unteragent auf diesem Modell nur mit Text: Er bekommt keine Befehle und keine Werkzeuge.
- **Limit the commands.** Ist dies ausgeschaltet, hat ein Unteragent auf diesem Modell die Befehle des Agenten. Ist es eingeschaltet, nur die, die du ankreuzt, und von diesen nur die, die dem Agenten erlaubt sind (die erlaubten Befehle des Agenten bleiben die Obergrenze). Die Werkzeuge für Dateien sind keine Befehle, daher hat jeder Unteragent sie. Das Hauptmodell hat dieselbe Einstellung für die Unteragenten, die darauf laufen (die Schaltfläche **Bearbeiten** in seiner Zeile).

Dem Agenten werden die Rollen, die Beschreibungen und die Befehle jedes Modells mitgeteilt, und er startet einen Unteragenten auf einem davon mit dem `profile` von `spawn_agent`; lässt er es weg, ist sein eigenes Modell gemeint. Das Kontrollkästchen **Unteragenten dürfen auf dem Hauptmodell laufen** (standardmäßig eingeschaltet) schaltet diese letzte Möglichkeit ab: Der Agent muss dann ein anderes Modell nennen, und wenn es keines gibt, bekommt er überhaupt keine Werkzeuge für Unteragenten. Ein Unteragent hat die Grenzen seines eigenen Modells (wie viel er lesen kann und wie lang seine Antwort sein darf), und der Tab **Unteragenten** und die Diagnose geben an, auf welchem Modell jeder gelaufen ist.

<a id="one-model-several-agents"></a>

## Ein Modell, mehrere Agenten

Ein lokaler Server hat oft nur einen Slot (eine GPU): Verlangt man von ihm zwei Antworten gleichzeitig, kriechen beide oder laufen in eine Zeitüberschreitung. Die **Verbindungen** des [Modells](inference-providers.md#general-settings) (1, sofern du nicht mehr einstellst) sorgen dafür, dass sich alle Anfragen an das Modell abwechseln, in der Reihenfolge, in der sie eingetroffen sind: die Anfragen deiner Agenten, die der Agenten anderer Benutzer und dein eigenes Schreiben im Story-Fenster. Ein Lauf, der wartet, bleibt auf *Läuft*, und **Pausieren** oder **Stopp** beendet das Warten sofort. Zwischen zwei Antworten des Modells belegt ein Agent keine Verbindung, sodass deine Generierung dazwischen drankommen kann.
<a id="when-you-are-not-there"></a>

## Wenn du nicht da bist

Ein Agent, der dich braucht, fertig ist oder fehlschlägt, informiert die geöffneten Ansichten der Anwendung (das Abzeichen am Tab, ein Hinweis). Ist keine Ansicht von dir geöffnet, kann er außerdem eine kurze Nachricht an eine Adresse senden, die du in den [Einstellungen](account.md) angibst, sofern dir ein Administrator die [Berechtigung *Benachrichtigungen*](administration/permissions.md) erteilt hat (Administratoren haben sie) („Message to a URL when an agent needs you“): dein **ntfy**-Thema (die ntfy-App auf dem Handy zeigt sie sofort an), eine Nachrichten-URL von **Gotify** oder ein **Discord**-Webhook; wähle das **Format**, das der Dienst erwartet. **Testnachricht senden** probiert es mit dem aus, was in den Feldern steht. Die Nachricht nennt den Agenten und sagt in deiner Sprache, was er will („wartet auf dich“, „ist fertig“, „bittet um die Genehmigung des Befehls ...“, „ist fehlgeschlagen“, „wurde pausiert: Grund“). **Auch wenn die Anwendung geöffnet ist** sendet sie in jedem Fall.

Der Server ruft die Adresse auf, deshalb kann ein Administrator das für alle abschalten (Admin, *Agenten*), und es werden nur Adressen im Internet aufgerufen, außer der Administrator hat in deiner Berechtigung zusätzlich **Adressen auf diesem Rechner und in privaten Netzwerken erlauben** angehakt: Für ein ntfy oder Gotify auf demselben Rechner oder in deinem eigenen Netzwerk musst du darum bitten. Die Testnachricht meldet, wenn die Adresse abgelehnt wird. Behandle die Adresse wie ein Passwort, wenn sie ein Geheimnis enthält: Wer sie kennt, kann lesen, was gesendet wird. Der Server schreibt sie nie in sein Protokoll, Weiterleitungen wird nicht gefolgt, und nur `http` und `https` werden aufgerufen.

<a id="asking-you"></a>

## Rückfragen an dich

Wenn der Agent dich braucht, erfährst du es, egal wo du dich in der App befindest:

- eine **Zahl am Tab Agenten** zählt die Agenten, die auf dich warten, und die Schaltfläche **Konsole** eines solchen Agenten ist hervorgehoben;
- ein **Hinweis** erscheint mit einer Schaltfläche **Öffnen**, die die Konsole dieses Agenten öffnet.

Der Agent braucht dich, wenn er *dich etwas fragt oder auf deine nächste Nachricht wartet*, dich bittet, **einen Befehl zu genehmigen**, *fertig ist*, *fehlgeschlagen ist* oder
*von selbst pausiert wurde* (ein Limit ist erreicht, das Modell konnte nicht angefragt werden, der Server wurde neu gestartet). Eine Pause, die du selbst verlangt hast, zählt nicht.

Agenten arbeiten, während du weg bist, deshalb hängt das nicht davon ab, ob die App geöffnet ist: Die Zahl ist da, wenn du dich wieder anmeldest, und jedes
geöffnete Browserfenster erhält den Hinweis. Wenn du die Konsole des Agenten öffnest, verschwindet die Markierung (die anderen Fenster werden aktualisiert).

Wenn der Agent auf **Erst fragen** eingestellt ist und einen Befehl ausführen will, der Daten ändert oder entfernt, hält der Lauf im Zustand *Wartet auf Zustimmung* an, und über der Konsole
erscheint ein Fenster mit dem Befehl und seinen Argumenten. **Genehmigen** lässt ihn laufen, **Ablehnen** teilt dem Agenten mit, dass du abgelehnt hast, und er macht weiter.
Den Lauf zu pausieren oder zu stoppen (oder den Server zu stoppen) zählt nicht als Ablehnung: Dem Agenten wird nichts mitgeteilt, und wenn du auf **Fortsetzen** klickst, erscheint das Fenster erneut für denselben Befehl. Der Befehl wirkt weiterhin auf die [Kopie](#the-working-copy) des Buchs. Ist die Konsole
geschlossen, ist das Fenster da, sobald du sie öffnest.

![Das Fenster, das um die Genehmigung eines Befehls bittet](../images/agent-approval.png)

<a id="when-the-server-stops"></a>

## Wenn der Server stoppt

Wird der Server gestoppt, pausiert er zuerst die arbeitenden Läufe, wie es **Jetzt pausieren** tut (er gibt dem Server ein paar Sekunden Zeit): Die laufende Anfrage und der laufende Aufruf werden aufgegeben, der Lauf ist *Pausiert* mit dem Grund „The server was stopped“, und mit **Fortsetzen** geht es weiter. Wird der Server stattdessen abgeschossen oder stürzt er ab, pausiert der nächste Start die Läufe, die er als arbeitend vorfindet („Interrupted by a restart of the server“). Alles, was der Lauf getan hat, bleibt erhalten: die gespeicherten Runden, die Kopie, der Arbeitsbereich sowie die Nachrichten und Befehle, die du in die Warteschlange gestellt hattest. Verloren geht die Runde, die nicht abgeschlossen war. Beim Fortsetzen wird der Aufruf behandelt, in dem sich der Lauf befand:

- Ein Aufruf, der **noch nicht begonnen hatte** (er wartete auf deine Genehmigung oder darauf, nach einem anderen Aufruf an die Reihe zu kommen), wird erneut ausgeführt, sodass ein Befehl, der deine Genehmigung braucht, dich noch einmal fragt. Ein Aufruf, der nur liest, wird ebenfalls erneut ausgeführt.
- Ein Aufruf, der **begonnen hatte, etwas zu ändern**, ist möglicherweise teilweise ausgeführt: Dem Agenten wird mitgeteilt, dass das Ergebnis unbekannt ist, und er prüft es mit einem Lesewerkzeug, bevor er den Aufruf wiederholt; die Aufrufe danach werden als nicht ausgeführt markiert.
- Ein Befehl von dir, der gerade lief, als der Server stoppte, läuft weiter, sobald der Lauf weiterläuft. `/compact` und `/clear-workspace` werden erneut ausgeführt; jeder andere Befehl, der begonnen hatte, wird **nicht** erneut ausgeführt (er ist möglicherweise teilweise ausgeführt): Dem Agenten wird das mitgeteilt, und er prüft es nach. Die Nachrichten und Befehle, die danach kamen, werden wie gewohnt zugestellt.
- Der Plan des Agenten und die Ergebnisse seiner Befehle (`list_command_results`, `@result`) bleiben ebenfalls erhalten, sodass der Agent sie nach dem Neustart noch hat.
- Die Aufrufe eines Unteragenten, die noch in der Luft hingen, werden wie die des Agenten behandelt: Diejenigen, die noch nicht begonnen hatten, werden ausgeführt, der begonnene wird ihm als „outcome unknown“ gemeldet, und ein Unteragent, der auf deine Genehmigung wartete, fragt erneut.
- Wird der Server **abgeschossen** (`kill -9`, ein Stromausfall), während ein Befehl läuft, stirbt der Befehl mit ihm; für das, was er bereits getan hat, gilt das oben Beschriebene.

<a id="the-working-copy"></a>

## Die Arbeitskopie

Jeder Lauf arbeitet an einer **Kopie deines Buchs** und seiner Lorebooks, die die App beim Start des Laufs anlegt: die Nachrichten, Zusammenfassungen, Tags und Einstellungen,
wie sie in diesem Moment sind, und das Lorebook mit seinen Unter-Lorebooks. Die Kopie ist verborgen: Sie steht nicht in den Listen der Bücher und Lorebooks. Was auch immer der
Agent tut, er tut es an der Kopie; dein Buch bleibt, wie es war.

Wenn beim Agenten **Das Buch mit dem Modell des Agenten schreiben** eingeschaltet ist (die Voreinstellung), erhält die Kopie außerdem das **Modell des Agenten** (die KI und das Protokoll seines Hauptmodellprofils) anstelle der KI und des Protokolls deines Buchs, und zwar jedes Mal, wenn der Lauf gestartet oder
fortgesetzt wird. So verwenden die Befehle, die mit einem Modell schreiben (`/next`, `/swipe`, `/regenerate`, `/redraft-part`, `/generate-annotation`, die Zusammenfassungen), und die Modellbefehle von Erweiterungen (der Lore Generator, die Arc Outline) das Modell des Agenten, selbst wenn dein Buch auf ein anderes oder auf keines eingestellt ist;
ein im Aufruf genanntes `profile` hat weiterhin Vorrang. Ist die Einstellung ausgeschaltet, verwenden sie das Modell des Buchs. Das ist keine Änderung an deinem Buch: Die Überprüfung führt sie nicht auf, und beim Übernehmen des Ergebnisses bleiben die KI und das Protokoll deines Buchs unverändert.

Die Kopie wird in den [Ordner](books/folders.md) deines Buchs gelegt, sodass der Agent mit den Einstellungen schreibt, die die Ordner festlegen (Sprache,
Vorlagen, Erzählperspektive, Zeitform, Stil und die Prompts), genau wie das Buch. Die Kopie gehört nicht zum Inhalt des Ordners: Sie wird dort nicht
mitgezählt, und die Arbeit darin ändert das *Last modified* des Ordners nicht. Die Kopie folgt dem Buch, wenn du es verschiebst, während der Lauf pausiert ist.
Das Übernehmen des Ergebnisses verschiebt dein Buch nie.

Ein pausierter Lauf behält seine Kopie und arbeitet wieder daran, wenn du ihn fortsetzt. Ein Lauf, der *Fertig* ist oder den du gestoppt und behalten hast, behält sie, bis du
[sein Ergebnis übernimmst oder verwirfst](#reviewing-the-result). Wenn der Lauf *Fehlgeschlagen* ist, du sein Ergebnis verwirfst oder seine Änderungen übernommen werden, wird die Kopie endgültig gelöscht, und der nächste Lauf
erstellt eine neue aus dem Buch, wie es dann ist.
<a id="resuming-a-run"></a>

## Einen Durchlauf fortsetzen

Ein pausierter oder behaltener Durchlauf sperrt Ihr Buch nicht, Sie können es also währenddessen bearbeiten. Wenn Sie den Durchlauf **Fortsetzen**, zieht seine Arbeitskopie nach, was Sie getan haben:

- Was Sie geändert haben und der Agent nicht (ein Teil, ein Lorebook-Eintrag, eine Einstellung, ein Tag ...), wird in die Kopie übernommen. Auch ein von Ihnen hinzugefügter Teil kommt hinein, und der Agent kann darauf aufbauen; was Sie gelöscht haben, wird aus der Kopie gelöscht.
- Was Sie und der Agent beide zu unterschiedlichen Texten geändert haben, **bleibt so, wie der Agent es hat**: Nichts, was der Agent getan hat, geht verloren. Es ist ein [Konflikt](#reviewing-the-result), den Sie beim Prüfen des Ergebnisses auflösen, mit beiden Texten vor sich.
- Was Sie geändert haben und der Agent gelöscht hat, bleibt gelöscht, und was Sie gelöscht haben und der Agent geändert hat, bleibt in der Kopie; die Prüfung zeigt beides.

Sie müssen dafür nichts anklicken: Der Abgleich gehört zum Fortsetzen und dauert einen Moment (ein paar Sekunden, wenn Sie Hunderte von Elementen geändert haben). Der Stand der Kopie davor wird als automatischer [Prüfpunkt](#checkpoints) gespeichert. Der Agent erfährt, was passiert ist, unter den Namen, unter denen er
die Elemente kennt, in einer Nachricht, wenn er weitermacht („While the run was paused the user changed the book...“), und kann mit `get_sync_report` erneut nachfragen.

**Ein Konflikt verschwindet nicht von selbst.** Jedes Fortsetzen vergleicht die Kopie erneut mit dem Buch, sodass ein Konflikt bei jedem Fortsetzen wieder gemeldet wird und der Agent erneut davon erfährt, bis Sie ihn auflösen: indem Sie Ihre Seite des Buchs ändern (auf den Text des Agenten oder zurück auf den früheren Stand) oder in der Prüfung.

**Eine Notiz beim Fortsetzen.** **Fortsetzen** öffnet ein kleines Fenster mit einem Feld *Notiz für den Agenten (optional)*. Was Sie dort schreiben, liest der Agent beim Weitermachen als Erstes, nach dem Bericht über die Änderungen, die Sie am Buch vorgenommen haben. Das Feld ist für einen Richtungswechsel gedacht („lass das Lorebook in Ruhe“, „beginne mit Kapitel 3“) und funktioniert, anders als eine Nachricht in einer Unterhaltung, bei jedem Durchlauf, auch bei einem, der nicht auf Ihre Nachrichten wartet. Lassen Sie es leer, um wie bisher fortzusetzen.

![Einen Durchlauf mit einer Notiz fortsetzen](../images/agent-resume.png)

<a id="reviewing-the-result"></a>

## Das Ergebnis prüfen

Wenn ein Durchlauf *Fertig* ist (oder Sie ihn mit **Stoppen und das Ergebnis behalten** beendet haben), haben die Zeile des Agenten und die Konsole eine Schaltfläche **Änderungen prüfen**. Sie öffnet ein Fenster mit
allem, was der Agent geändert hat, verglichen mit Ihrem Buch, **wie es jetzt ist**, je eine Zeile. Wenn der Agent Befunde gemeldet hat, stehen sie über den Änderungen (**Findings (3)**), sodass auch eine Prüfung, die nichts geändert hat, noch etwas zu zeigen hat:

![Das Ergebnis eines Durchlaufs prüfen](../images/agent-review.png)

- **Book:** Name, Beschreibung, Sprache, Erzählperspektive, Zeitform, Stil, Vorlagen, die Anzahl der pro Teil aufbewahrten Versionen, die Tags und die Daten, die eine Erweiterung im Buch speichert (ein Handlungsbogen-Entwurf, der Figuren-Tracker).
- **Part:** ein Teil, dessen Text, Anweisungen, Szenenbeschreibung, Perspektivfigur, anwesende Figuren oder Zusammenfassung der Agent geändert hat, ein Teil, den er geschrieben hat, ein Teil, den er gelöscht hat. Die Variablen, die eine Generierung bei einem Teil speichert (und die Daten von Erweiterungen), werden mit ihm übernommen, als Feld **Daten**.
- **Lorebook** und **Entry:** ein Lorebook oder ein Eintrag, den der Agent erstellt, geändert (auch verschoben, umbenannt oder mit anderen Tags oder anderen Unterbüchern versehen) oder gelöscht hat.
- **Annotation:** eine [Notiz](books/annotations.md#annotations-and-agents) zu einer Textstelle eines Teils, die der Agent erstellt, geändert (Notiz, Typ, Status) oder gelöscht hat.

Haken Sie die gewünschten Zeilen an und klicken Sie dann auf **Die gewählten Änderungen anwenden**. Die Schaltflächen über der Liste haken **all** an (alle), **none** (keine), **only new parts** (nur den neuen Zweig, den der Agent geschrieben hat, sonst nichts), **only annotations** oder alles
**without conflicts**. Eine Zeile, die eine andere braucht (ein neuer Teil braucht den Teil, auf den er folgt, wenn auch dieser neu ist), bringt sie beim Anhaken mit und verliert ihre Nachfolger, wenn Sie den Haken entfernen. Klicken Sie auf eine Zeile, um sie
rechts zu sehen: den Text Ihres Buchs, wie er jetzt ist, und den Text, der geschrieben wird, **den Sie bearbeiten können**, bevor Sie ihn anwenden. Wenn Sie nichts schreiben, wird der Text des Agenten angewendet.

Ihr Buch kann sich seit Beginn des Durchlaufs geändert haben (Sie können es bearbeiten, sobald der Durchlauf nicht mehr arbeitet). Was nur Sie geändert haben, steht nicht in der Liste und bleibt erhalten. Was Sie beide an derselben Sache gleich geändert haben, ist keine
Änderung. Was Sie beide zu **unterschiedlichen** Texten geändert haben, ist ein **Konflikt**: Er ist zunächst nicht angehakt, und wenn Sie ihn anhaken, ersetzt der Text, den Sie rechts sehen, den Text des Buchs. **Die Version des Buchs verwenden** setzt den Text des Buchs
in das Eingabefeld (die Zeile ändert dann für dieses Feld nichts), **Die Version des Agenten verwenden** setzt den Text des Agenten wieder ein; oder Sie schreiben das Ergebnis selbst. Eine Zeile, die nicht übernommen werden kann (der Teil, auf den sie folgt, oder das Lorebook, in dem sie
liegt, wurde aus Ihrem Buch gelöscht), weist darauf hin und lässt sich nicht anhaken.

![Ein Konflikt in der Prüfung](../images/agent-review-conflict.png)

Unter den Texten zeigt **Unterschiede**, was sich **Wort für Wort** ändert: was nur jetzt im Buch steht, ist rot durchgestrichen, was nur im anzuwendenden Text steht, ist grün (die Anzeige folgt dem, was Sie in das Eingabefeld schreiben). Bei einem Konflikt zeigt es
außerdem, was der Agent und was Sie seit Beginn des Durchlaufs geändert haben, jeweils ausgehend vom damaligen Stand des Buchs, sodass Sie sehen können, wer was getan hat. Eine Zeile, in der der Agent mehr als eine Sache geändert hat (ein Teil, dessen Text und Szenenbeschreibung sich
geändert haben, ein Eintrag mit neuem Inhalt und neuer Notiz), hat neben jeder davon ein Kästchen **Diese Änderung übernehmen**: Entfernen Sie den Haken bei einer, um die Zeile ohne sie anzuwenden; das Buch behält dann seinen eigenen Wert für dieses Feld. Die Position eines Teils in der Geschichte gehört zum Teil und hat kein Kästchen,
und was der Agent erstellt oder gelöscht hat, wird als Ganzes übernommen oder belassen. **In der Kopie anzeigen** (in einer Zeile, die der Agent erstellt oder geändert hat) öffnet die [Kopie des Buchs](#the-copy-of-the-book) bei diesem Teil oder Eintrag, damit Sie ihn an seinem Platz lesen können.

![Die Unterschiede eines Konflikts, Wort für Wort](../images/agent-review-differences.png)
<a id="data-that-extensions-keep-json"></a>

### Daten, die Erweiterungen speichern (JSON)

Erweiterungen speichern ihre eigenen Daten in einem Buch, in seinen Teilen, Lorebooks und Einträgen (eine Handlungsbogen-Gliederung, den Figuren-Tracker, die Variablen einer Generierung). Es handelt sich um JSON, und die Prüfansicht zeigt es **übersichtlich formatiert** an, mit der Zeile
**JSON-Daten zusammenführen** neben dem Text, der angewendet wird. Die Daten werden nicht als Ganzes übernommen: Was nur der Agent geändert hat, wird vom Agenten übernommen, was nur dein Buch geändert hat, bleibt erhalten, und was beide an **verschiedenen
Stellen** geändert haben, wird Stelle für Stelle zusammengesetzt. Ein Konflikt entsteht nur dort, wo beide **dieselbe** Stelle auf unterschiedliche Werte geändert haben (die Reihenfolge der Schlüssel spielt keine Rolle); bis du entscheidest, wird dort die Version des Agenten verwendet.

**JSON-Daten zusammenführen** öffnet ein Fenster, in dem die Daten der drei Versionen als Baum übereinandergelegt sind: *Beim Start des Laufs*, *Jetzt im Buch*, der *Agent* und das *Ergebnis* jeweils in einer eigenen Spalte, mit einer Markierung dafür, was sich geändert hat
und wo (beim Agenten, im Buch, bei beiden, ein Konflikt). Angezeigt werden nur die geänderten Stellen (entferne den Haken bei **Nur das Geänderte**, um alle zu sehen); eine Stelle wird erst geöffnet, wenn du sie öffnest, sodass auch ein großes Dokument kein Problem ist.

![Die übereinandergelegten Daten einer Erweiterung](../images/agent-json-merge.png)

- Wähle eine Stelle aus und übernimm ihre Daten aus einer Version (**Die Version des Agenten verwenden**, **Die Version des Buchs verwenden**, **Die vom Start des Laufs verwenden**), wähle **Weglassen** (der Schlüssel oder das Element ist nicht im Ergebnis) oder **Put together from
  inside** (die Stellen im Inneren entscheiden, jede für sich). Ein Schlüssel oder ein Element, das nur eine Version hat, wird ins Ergebnis kopiert, indem du es aus dieser Version übernimmst. Wenn du ein ganzes Objekt oder eine ganze Liste aus einer Version übernimmst, setzt das außer Kraft, was du darin gewählt
  hast, aber nicht endgültig: Setze es wieder aus dem Inneren zusammen, und deine Auswahl ist zurück.
- Die Elemente einer **Liste** haben keine Namen, deshalb werden sie anhand dessen zugeordnet, was sie sind: zuerst gleiche Daten, dann dasselbe `uuid`, `id` oder `name`, dann die, die sich am ähnlichsten sehen, und was in gleicher Anzahl und
  von gleicher Art übrig bleibt, gilt als geändert. Wenn die Vermutung falsch ist, kannst du ein Element in die Elemente der einzelnen Versionen **Aufteilen / Geteilt** oder es mit **Zuordnen zu …** einem anderen Element zuordnen, mit dem das erste keine gemeinsame Version hat.
- **Öffnen / Offen** (oder ein Doppelklick) arbeitet mit einer einzelnen Stelle: Über den Pfad oberhalb des Baums gelangst du wieder nach oben.
- Der Tab **Text** zeigt die Daten der geöffneten Stelle als Text: Die Daten des Agenten kannst du **bearbeiten**, die anderen nur lesen (das Buch, den Start des Laufs, das Ergebnis), und **Den Unterschied zu folgendem anzeigen** markiert Wort für Wort,
  was abweicht. Was du schreibst, wird als JSON geprüft, wenn du zum Baum zurückkehrst, die Anzeige änderst, eine andere Stelle öffnest oder das Ergebnis übernimmst; ist es kein gültiges JSON, bleibst du, wo du bist, erfährst, was falsch ist, und nichts wird
  geändert. Gültiger Text ersetzt die Daten des Agenten an dieser Stelle, und alles darin wird erneut verglichen.
- **Von vorn beginnen** verwirft, was du entschieden und geschrieben hast; **Das Ergebnis übernehmen** übergibt das Ergebnis an die Prüfansicht, wo es der anzuwendende Text ist (die Zeile bleibt so, wie du sie hinterlassen hast, solange die Prüfansicht geöffnet ist).

Die Prüfansicht bietet für ein solches Feld außerdem **Die Version des Agenten verwenden** und **Die Version des Buchs verwenden**, um eine der beiden unverändert zu übernehmen, und **Von vorn beginnen**, um zu den zusammengesetzten Daten zurückzukehren.

![Die Daten der Handlungsbogen-Gliederung in der Prüfansicht, mit JSON-Daten zusammenführen](../images/agent-review-json.png)

Ein Lorebook, das auch andere Bücher verwenden, ist als **Geteilt** markiert: Die Änderung geht in das Lorebook selbst, sodass die anderen Bücher sie ebenfalls erhalten. Es ist anfangs nicht angehakt.

Das Anwenden erfolgt **direkt im Buch**: Die Teile behalten ihre Adressen, andere Bücher behalten ihre Verknüpfungen zu einem Lorebook, und was der Agent gelöscht hat, wandert in den Papierkorb. Zuerst wird eine **Sicherung des Buchs, wie es war,** angelegt
(sie befindet sich bei den Sicherungen des Buchs, mit seinen Lorebooks), und die Änderungen werden entweder alle zusammen oder gar nicht vorgenommen. **Den Zweig anzeigen, auf dem der Agent geendet hat** schaltet das Buch außerdem auf den Zweig um, auf dem der Agent war, sofern er
zu dem gehört, was du angewendet hast. Die Zusammenfassungen bearbeiteter Teile sind veraltet, wie nach einer Bearbeitung von Hand; die eigenen Zusammenfassungen des Agenten werden unverändert übernommen.

Wenn die Änderungen angewendet sind, ist der Lauf *Angewendet*, und seine Kopie und seine Kontrollpunkte werden gelöscht. **Das Ergebnis verwerfen** wirft die Kopie weg und lässt das Buch, wie es ist. Solange du keines von beiden getan hast, hat der Agent einen unabgeschlossenen Lauf und
kann keinen weiteren starten.

<a id="the-copy-of-the-book"></a>

### Die Kopie des Buchs

Der Tab **Buchkopie** zeigt das Buch, an dem der Agent arbeitet, zum Lesen: die **Geschichte**, jeweils ein Zweig (wähle den Zweig oben; jeder Teil mit seiner Nummer, dem Swipe, der er unter den anderen nach demselben Teil ist, seinen Wörtern, Szenensetting,
Erzählperspektive und, eingeklappt, seinen Anweisungen und seiner Zusammenfassung), und die **Lorebooks** mit ihren Einträgen (wähle einen aus, um Inhalt, Notiz, Tags und Einstellungen zu sehen). Er ist kein Fenster deines Buchs: Nichts darin lässt sich ändern, von der Kopie wird keine Sicherung
angelegt, und keine Erweiterung sieht ein geöffnetes Buch. Er wird gelesen, wenn du den Tab öffnest und wenn du auf **Aktualisieren** klickst, auch während der Agent arbeitet, und zeigt daher, was der Agent bis dahin geschrieben hat. Er ist da, solange der Lauf seine Kopie hat
(nicht mehr, nachdem das Ergebnis angewendet oder verworfen wurde).

![Der Tab Buchkopie](../images/agent-book-copy.png)

<a id="diagnostics"></a>

### Diagnose

Der Tab **Diagnose** zählt anhand des Protokolls, was der Lauf getan hat, um herauszufinden, was ein Agent von seinen Werkzeugen und seinem Prompt braucht. Er funktioniert für jeden Lauf, auch für einen alten (wähle ihn zuerst unter **Läufe** aus), und wird erstellt, wenn du den Tab öffnest und wenn du auf **Aktualisieren** klickst.

![Der Tab Diagnose](../images/agent-diagnostics.png)

- **Übersicht**: Runden und Aufrufe, wie viele Aufrufe fehlgeschlagen sind, die Zeit des Modells, der Aufrufe und der Pausen (eine Lücke von 30 Minuten oder mehr zwischen zwei Schritten gilt als Pause, nicht als Arbeit), der Kontext an seinem Höchststand und am Ende, die Tokens, Verdichtungen, deine Nachrichten und die Hinweise, die der Runner dem Agenten gegeben hat (ein unlesbarer Aufruf, zu viele Aufrufe, ein voller Kontext).
- **Tools**: für jedes Werkzeug die Aufrufe, die Fehler, die gekürzten Ergebnisse, wie oft es der einzige Aufruf einer Runde war, die vom Agenten geschriebenen Zeichen, wie viele Aufrufe einen Text als `@file:` oder `@result` übergeben haben, wie viele einen langen Text (300 Zeichen oder mehr) ausgeschrieben haben und wie viele davon ihn aus einem Ergebnis kopiert haben, das der Agent gerade erhalten hatte, die Tokens seiner Ergebnisse (ungefähr, aus den Zeichen berechnet), der Anteil an allen Ergebnissen, das längste Ergebnis und die Zeit.
- **What the requests reported**: wird aufgezeichnet, während der Lauf arbeitet, also nur für Läufe, die nach Einführung dieser Funktion entstanden sind (ein älterer Lauf meldet, dass er nichts davon hat): wie lange die Anfragen auf das erste Wort gewartet haben (der Server liest den Prompt, eine kurze Zeit bedeutet also, dass sein Cache warm war), wie lange das Schreiben der Antworten gedauert hat und wie viele Tokens pro Sekunde, wie viel vom Prompt der Server nicht erneut gelesen hat (der Cache; llama.cpp und OpenAI melden das), wie viel von den Antworten Reasoning war, warum die Antworten geendet haben (`length` bedeutet, dass das Limit einer Antwort sie abgeschnitten hat), die Aufrufe, die das Modell geschrieben hat und die nicht ausgeführt wurden (Wiederholungen, die Limits, die Batch-Richtlinien), die Zeit, die die Anfragen auf einen Platz gewartet haben, die geschriebenen Zusammenfassungen und was sie gekostet haben, und dasselbe für jeden Block von 25 Runden.
- **What the model wrote**: die Zeichen der Argumente, des Texts neben den Aufrufen und des Reasonings, insgesamt und für jeden Block von 25 Runden mit der Zeit des Modells, um zu sehen, wohin seine Ausgabe geht und ob es irgendwann aufgehört hat, `@file` zu verwenden. **Longest arguments** zeigt den Anfang der größten Aufrufe, bei einem Datei-Werkzeug mit dem Pfad.
- **Rounds lost to a pattern**: dasselbe Werkzeug, Runde für Runde aufgerufen (drei oder mehr), markiert, wenn unmittelbar davor eine Suche kam; und die Aufrufe, die mit denselben Argumenten erneut gemacht wurden. Diese zeigen, wo ein Werkzeug, das viele Elemente annimmt, oder mehr Aufrufe in einer Antwort Runden sparen würden.
- **Errors** mit den Argumenten des ersten Aufrufs, der die jeweilige Meldung erhalten hat (um zu sehen, was das Modell gesendet hat, als ein Aufruf fehlschlug), die **größten Ergebnisse**, die **langsamsten Runden**, die **Verdichtungen** und die **Sub-Agenten** mit den Werkzeugen, die jeder aufgerufen hat.

**Herunterladen** liefert den Bericht als Markdown, **JSON herunterladen** als JSON, **Kopieren** legt das Markdown in die Zwischenablage. Die Zeiten sind die Abstände zwischen den gespeicherten Zeilen und daher ungefähr: Die Zeit einer Antwort schließt das Warten auf einen freien Platz beim Modell ein.
<a id="the-context"></a>

### Der Kontext

Der Tab **Kontext** zeigt, in seine Teile zerlegt, was das Modell bei seiner **nächsten Anfrage** liest. So siehst du, wohin die Tokens gehen, und kannst einem Agenten auf die Spur kommen, der sich seltsam verhält. Die Ansicht wird erstellt, wenn du den Tab öffnest und wenn du auf **Aktualisieren** klickst (nicht, während der Lauf arbeitet: Sie zählt die Tokens jedes Teils).

- Drei Diagramme: die **Arten von Teilen** im Verhältnis zur Grenze des Kontexts (der Prompt des Agenten, deine Anweisungen, die Notizen des Runners, die Tool-Definitionen, die Zusammenfassung einer Komprimierung, deine Nachrichten, die Antworten des Agenten, die Ergebnisse seiner Aufrufe und was frei ist), **jeder Teil in der Reihenfolge, in der er gesendet wird** (ein Balken für jeden, in der Farbe seiner Art: Ein Tool mit riesiger Beschreibung oder ein Ergebnis, das den Kontext füllt, sticht heraus), und der **Kontext bei jeder Antwort des Modells**: ein gestapelter Balken, der zeigt, woraus er bestand (dieselben Arten, geschätzt), die vom Modell **gemeldete** Größe als Linie und die Grenze als gestrichelte Linie. Wo die Linie über den Balken liegt, hat das Modell mehr gezählt als die Schätzung (Bilder, das Format des Anbieters); ein Balken, der absinkt, ist eine Komprimierung oder ein Zurückspulen.
- Eine **Tabelle der Teile** mit Art, Name, Tokens und Anteil am Kontext. Wähle eine Zeile aus, um **genau den Text** zu lesen, **den das Modell** für diesen Teil **erhält**: einen Abschnitt der Systemnachricht, die Beschreibung und die Parameter eines Tools, eine Nachricht, die Argumente eines Aufrufs oder das Ergebnis eines Aufrufs.
- **Herunterladen** liefert den gesamten Kontext als eine einzige Markdown-Datei (die Systemnachricht mit ihren Abschnitten, jedes Tool mit Beschreibung und Schema, das Gespräch Nachricht für Nachricht, jeder Text in einem Codeblock), **Kopieren** legt denselben Text in die Zwischenablage.

![Der Tab „Kontext“](../images/agent-context.png)

Die Größen der Teile sind Schätzungen; die vom Modell gemeldete Zahl ist die tatsächliche (die Anfrage und ihre Antwort). Im Diagramm der Antworten sind der Prompt, die Anweisungen und die Tools so dargestellt, wie sie jetzt sind (eine ältere Antwort hatte vielleicht andere, falls du sie geändert hast), das Gespräch dagegen so, wie es damals war: Eine Zusammenfassung hat ersetzt, was vor ihr stand, und was beim Zurückspulen rückgängig gemacht wurde, fehlt in den Antworten danach (eine Komprimierung, die selbst zurückgespult wurde, wird nicht wiederhergestellt, die Balken danach sind etwas zu klein). Die Systemnachricht und die Tools sind die, die bei der nächsten Anfrage verwendet würden, sodass sich eine Änderung am Prompt, an den Anweisungen oder an den erlaubten Befehlen sofort zeigt. Die Nachrichten sind das Transkript in der gespeicherten Form, ohne das, was beim Fortsetzen hinzukommt (ein „mach weiter“, die Antworten auf Aufrufe, die durch eine Unterbrechung offen geblieben sind). Die Überlegungen (Reasoning) gehören nicht zum Kontext (sie werden nicht an das Modell zurückgeschickt), und Bilder erscheinen mit ihren Dateinamen. Was eine Komprimierung ersetzt hat, steht ebenfalls nicht im Kontext; im Tab **Lauf** und im Download unter **Läufe** ist es weiterhin vorhanden.

## Checkpoints

Ein **Checkpoint** ist ein Wiederherstellungspunkt der Arbeitskopie des Laufs (die Teile, Zusammenfassungen, Lorebooks und die Daten der Erweiterungen, mit den Handles, die der Agent erhalten hat) und des
Arbeitsbereichs des Agenten, damit sich eine schiefgelaufene Aufgabe rückgängig machen lässt: Der Agent kehrt mit `checkpoint_restore` zurück, oder du tust es im Tab **Checkpoints** der Konsole. So entstehen sie:

- **Start des Laufs**: wird erstellt, wenn der Lauf beginnt. Er wird nie verdrängt.
- **Automatisch**: wird vom Runner vor einer Runde erstellt, in der der Agent etwas aufruft, das das Buch oder den Arbeitsbereich ändern kann (ein Befehl, der nicht nur liest, oder ein Datei-Tool, das schreibt), und nur dann, wenn sich
  seit dem letzten Checkpoint etwas geändert hat. Die letzten fünf werden behalten; der älteste entfällt, wenn ein neuer erstellt wird.
- **Absichtlich erstellt**: vom Agenten mit `checkpoint` (er wird angewiesen, vor einem riskanten Schritt einen zu erstellen) oder von dir mit **Einen Checkpoint speichern**. Sie bleiben erhalten, bis sie gelöscht werden.

![Der Tab „Checkpoints“](../images/agent-checkpoints.png)

Alle Checkpoints eines Laufs teilen sich ein **Kontingent**, das der Administrator in der [Berechtigung](administration/permissions.md#settings-of-a-permission) festlegt (100 MB, wenn das Feld leer ist). Ein Teil davon ist für die automatischen reserviert, damit der
Agent nicht alles aufbrauchen kann; ein absichtlich erstellter Checkpoint, der nicht mehr hineinpasst, wird **abgelehnt**, und nichts wird hinter dem Rücken desjenigen gelöscht, der ihn angefordert hat. Der Agent erhält dann die Liste und löscht, was er nicht braucht
(nicht den Checkpoint vom Start und nicht den neuesten); du kannst im Tab jeden beliebigen löschen. Jeder ist ein Archiv (eine ZIP-Datei mit dem Buch als JSON, den Paaren und den Dateien des Arbeitsbereichs), das du **herunterladen** kannst.

**Wiederherstellen** baut die Arbeitskopie aus dem Checkpoint neu auf: Es entsteht eine neue Kopie, die alte wird gelöscht, der Arbeitsbereich ist der gespeicherte (später geschriebene Dateien sind weg), und die Handles des Agenten für die Elemente,
die damals vorhanden waren, funktionieren weiterhin. Der vorherige Stand wird zuerst als automatischer Checkpoint gespeichert, sofern Platz ist, sodass sich eine Wiederherstellung zurücknehmen lässt. Eine Wiederherstellung dauert etwa so lange wie der Start eines Laufs (eine halbe Minute bei einem Buch
mit zweitausend Teilen). Du kannst wiederherstellen, während der Agent nicht arbeitet; der Agent selbst stellt zwischen zwei Runden wieder her und erfährt, was zurückgekommen ist. Die Checkpoints verschwinden, wenn der Lauf seine Kopie freigibt.

**Zurückspulen** ist eine Wiederherstellung, die auch das *Gespräch* zurücknimmt. Nach einer bloßen Wiederherstellung erinnert sich der Agent an Arbeit, die nicht mehr im Buch steht. Ein Lauf, den du in eine andere Richtung lenken willst, muss daher zurückgespult werden: Die Arbeitskopie und der Arbeitsbereich kehren zum Checkpoint zurück, die Nachrichten nach der Stelle, an der der Checkpoint erstellt wurde, werden im Transkript ausgegraut (du kannst sie noch lesen, und der Export enthält sie) und vom Agenten nicht mehr gelesen, und ein Hinweis sagt dem Agenten, was passiert ist, damit er die Arbeit erneut erledigt, falls sie noch gebraucht wird. Der Lauf muss pausiert oder gestoppt sein (pausiere zuerst einen Agenten, der auf dich wartet); danach wählst du **Fortsetzen**, und er macht ab dem Hinweis weiter. Zu einem Checkpoint kann nur zurückgespult werden, solange seine Stelle im Gespräch noch Teil davon ist: Nach dem Zurückspulen zu einem früheren Checkpoint können die späteren (aus dem rückgängig gemachten Gespräch) nur noch wiederhergestellt werden. Ein Checkpoint, der erstellt wurde, bevor es das Zurückspulen gab, kennt seine Stelle nicht und kann nur wiederhergestellt werden. Was eine Komprimierung nach dem Checkpoint bewirkt hat, wird durch das Zurückspulen rückgängig gemacht; der Agent liest die Nachrichten, die die Komprimierung ersetzt hatte, wieder.

**Zurück zu einer Nachricht.** Du musst keinen Checkpoint auswählen: Unter jeder Nachricht, die du an den Agenten geschrieben hast, befindet sich im Transkript des Tabs **Lauf** eine Schaltfläche **Zurückspulen**. Sie setzt das Gespräch auf den Stand vor dieser Nachricht zurück: Der Agent vergisst die Nachricht und alles danach, und die Arbeitskopie und der Arbeitsbereich kehren zum neuesten Checkpoint zurück, der davor erstellt wurde (der Runner erstellt einen vor jeder Runde, die etwas ändert, sodass er normalerweise genau an der Nachricht liegt). Der Stand eines Laufs ist nur an seinen Checkpoints bekannt. Ist der nächstgelegene älter als die Nachricht, werden deshalb auch die Nachrichten zwischen diesem Checkpoint und deiner vergessen; die Bestätigungsabfrage nennt den Checkpoint und die Anzahl der Nachrichten, die wegfallen. Die vergessenen Nachrichten bleiben ausgegraut im Transkript. Die Schaltfläche funktioniert, während der Agent auf dich wartet (er wird dafür pausiert), pausiert ist oder gestoppt und behalten wurde; während der Agent arbeitet, ist sie deaktiviert. Danach wählst du für den Lauf **Fortsetzen**, und er macht ab dem Hinweis weiter.
<a id="creating-and-editing-an-agent"></a>

## Einen Agenten anlegen und bearbeiten

**Neuer Agent** öffnet dasselbe Fenster wie **Bearbeiten**:

![Das Fenster eines neuen Agenten](../images/agent-dialog.png)

| Feld | |
|---|---|
| **Name** | Pflichtfeld. |
| **Aktiviert** | Ein deaktivierter Agent kann nicht gestartet werden; seine vorhandenen Läufe bleiben unberührt. |
| **Buch** | Das Buch, an dem der Agent arbeitet, Pflichtfeld. Angeboten werden nur Bücher, die noch keinen Agenten haben, und das Buch eines Agenten lässt sich später nicht mehr ändern. Ein [Lorebook-Agent](#lorebook-agents) hat hier stattdessen **Lorebook**, mit denselben Regeln. |
| **Modell**, **Protokolle** | Das Modell und das Protokoll, über die der Agent spricht. Beides oder keines; ein Agent ohne diese Angaben kann nicht gestartet werden. |
| **Das Buch mit dem Modell des Agenten schreiben** | An (Standard): Die Befehle, bei denen ein Modell etwas schreibt – der nächste Zug, Swipes, Zusammenfassungen sowie die Befehle von Erweiterungen wie dem Lore Generator und dem Arc Outline –, verwenden das oben gewählte Modell, ganz gleich, welches Modell dein Buch hat. Aus: Sie verwenden das Modell deines Buchs (ein Erweiterungsbefehl greift auf dein Standardmodell aus den [Settings](account.md) zurück, wenn das Buch keines hat). So kombinierst du Modelle: ein starkes, das denkt, und ein günstigeres oder sprachlich flüssigeres, das schreibt. Ein Befehl kann trotzdem ein anderes Modellprofil des Agenten angeben. |
| **Aufrufe in einer Antwort** | Wie viele der Aufrufe, die der Agent in einer Antwort schreibt, ausgeführt werden. *Alle zusammen, Stapelrichtlinien ignorieren*: jeder Aufruf (am schnellsten). *Zusammen, als „Allein“ markierte Befehle für sich* (Standard): Die Aufrufe werden gemeinsam ausgeführt, aber ein Befehl, in dessen Spalte **Stapel** *Allein* steht, etwa einer, der ein Modell aufruft, wird in einer eigenen Antwort ausgeführt, und das wird dem Agenten mitgeteilt. *Ein Aufruf je Antwort*: Nur der erste Aufruf wird ausgeführt, und den nächsten schreibt der Agent, nachdem er das Ergebnis gelesen hat; das ist langsamer (jeder Aufruf ist eine eigene Runde, mit dem Nachdenken des Modells), aber er kann auf jedes Ergebnis reagieren. Ein **Fehler beendet die Antwort immer**, in jedem Modus: Die Aufrufe nach dem fehlgeschlagenen werden nicht ausgeführt (sie werden mit „not made because an earlier call failed“ beantwortet), und der Agent liest zuerst den Fehler. |
| **Das Modell sieht Bilder** | Setze den Haken, wenn das Modell Bilder verarbeiten kann (die API des Modells verrät das nicht, also tust du es). Der Agent hat dann `view_image`, und du kannst Bilder an deine Nachrichten anhängen; ohne den Haken bekommt er nie ein Bild. |
| **Sprache** | Die Sprache von allem, was der Agent liest: die Beschreibungen seiner Befehle, deren Ergebnisse und Fehler sowie die eingebauten Texte des Laufs (sein Standard-Systemprompt, die Hinweise des Laufs, der Verdichtungsprompt), sofern sie in dieser Sprache vorliegen (Englisch, Japanisch, Chinesisch); die [Promptsprache](account.md#prompt-language) aus deinen Einstellungen gilt nicht für Agenten. Englisch ist der Standard und die sicherste Wahl, weil die Befehle und ihre Parameter unabhängig von der Sprache englisch sind (bei Beschreibungen in einer anderen Sprache mischt sich beides) und Modelle, vor allem kleine, Werkzeuge so zuverlässiger nutzen. Die Liste enthält die in der Anwendung installierten Sprachen (eine Erweiterung kann eine hinzufügen, wie die chinesische Lokalisierung). Mit der **Sprache des Buchs hat das nichts zu tun**: Der Agent wird angewiesen, den Text des Buchs in der Sprache des Buchs zu schreiben, die er mit `get-book-info` lesen kann. Ein Lauf behält die Sprache, mit der er gestartet wurde; eine Änderung gilt ab dem nächsten Lauf. |
| **Destruktive Befehle** | Was passiert, wenn der Agent einen Befehl nutzen will, der Daten ändert oder entfernt: *Ausführen*, *Erst fragen* (ein [Fenster](#asking-you) bittet dich um deine Zustimmung) oder *Ablehnen*. |
| **Maximale Runden**, **Token-Budget eines Laufs**, **Context limit** | Optionale Grenzen für einen Lauf. Die Grenze, die dir dein Administrator gesetzt hat, gilt in jedem Fall. |
| **Maximale Anzahl Unteragenten** | Wie viele [Unteragenten](#sub-agents) der Agent gleichzeitig arbeiten lassen kann, 0 bis 10. Leer oder null bedeutet keine. |
| **Modelle für Unteragenten** | Die [Modelle](#models-for-sub-agents), auf denen ein Unteragent laufen kann, und ob er auf dem Hauptmodell laufen darf. |
| **Compact at (% of context)** | Wenn der Kontext des Modells diesen Anteil seiner Grenze überschreitet und der Agent [seine Arbeit nicht selbst verdichtet hat](#running-a-command-yourself), übernimmt das der Lauf: Der Agent schreibt die Zusammenfassung seiner bisherigen Arbeit, die diese ersetzt. Leer bedeutet 90, null nie (dann hält der Lauf an, wenn der Kontext voll ist), sonst 50 bis 99. |
| **Systemprompt** | Was für eine Rolle dem Agenten vorgegeben wird. Lässt du das Feld leer, folgt der Agent dem Standard – deinem aus den [Settings](account.md#templates), sonst dem deines Administrators, sonst dem eingebauten –, der grau angezeigt wird. Über das Info-Symbol erreichst du **Standardvorlage einfügen**, womit der Standard eingetragen wird, sodass du eine Kopie davon bearbeiten kannst; leere das Feld wieder, um dem Standard zu folgen. |
| **Verdichtungsprompt** | Worum der Agent gebeten wird, wenn du ihn [`/compact`](#running-a-command-yourself): die Zusammenfassung zu schreiben, die seine bisherige Arbeit ersetzt. Leer folgt dem Standard, wie beim Systemprompt, mit demselben Info-Symbol. |
| **Anweisungen (agents.md)** | Deine Anweisungen an den Agenten, die in jedem Lauf an seinen Prompt angehängt werden. Der Agent kann sie lesen, aber nie ändern. Leer folgt deinem Standard aus den [Settings](account.md#templates), falls du einen hast (er wird grau angezeigt), sonst gibt es keine. Über das Info-Symbol erreichst du **Standardvorlage einfügen**, womit dein Standard eingetragen wird, sodass du eine Kopie davon bearbeiten kannst. Darunter gibt eine Zeile an, wie viel der Prompt, die Anweisungen und die angehakten Befehle in **jeder Anfrage** ausmachen, in Tokens (eine Schätzung, hinzu kommen die Werkzeuge für Dateien und für den Lauf sowie die Notizen des Runners). |
| **Erlaubte Befehle** | Siehe unten. |

![Die Prompts des Agenten und die Hinweise der Standardvorlage](../images/agent-dialog-prompts.png)

<a id="allowed-commands"></a>

### Erlaubte Befehle

Dem Agenten werden nur die Befehle angeboten, die du anhakst. Die Tabelle listet jeden Befehl mit seiner Wirkung auf (*Destruktiv* ändert oder entfernt
Daten, *Nicht destruktiv* liest nur oder fügt hinzu). Das Feld **Auswahl** hakt viele auf einmal an: **Alle**, **Keine** oder **Alle nicht destruktiven**
(der Standard für einen neuen Agenten) oder eine Rolle; hakst du selbst einen Befehl an, wird die Auswahl zu *Benutzerdefiniert*. Das Feld **Befehle suchen** über der Tabelle zeigt nur die Befehle, die alle eingegebenen Wörter enthalten (in beliebiger Reihenfolge, im Namen oder in der Beschreibung); die Auswahl gilt weiterhin für alle Befehle, auch für die ausgeblendeten. Befehle, die eine Erweiterung mitbringt, bleiben erlaubt,
wenn die Erweiterung nicht geladen ist, du siehst sie nur nicht. Die Spalte **Stapel** gibt an, ob der Befehl *Zusammen* mit anderen Aufrufen in einer Antwort verwendet wird oder *Allein* (ein Befehl, der ein Modell aufruft, etwa `next`, `swipe`, `regenerate`, `redraft-part`, `generate-annotation` oder die Verdichtung, steht allein; siehe **Aufrufe in einer Antwort** weiter unten). Alle Spalten lassen sich in der Breite ändern. Die Spalte **Tokens** zeigt, was die Definition des Befehls (sein Name, seine Beschreibung und seine Parameter) zu jeder Anfrage des Agenten hinzufügt, und
die Zeile unter den Anweisungen zählt die angehakten zusammen: Der gesamte Satz umfasst etwa 20 000 Tokens, eine kleinere Auswahl (eine Rolle) lässt also mehr Platz im Kontext für die Arbeit.

![Die erlaubten Befehle mit den Rollen des Felds „Auswahl“](../images/agent-commands.png)

Die Rollen sind Befehlssätze für eine bestimmte Aufgabe. Alle können das Buch und die Lorebooks lesen (jeden Befehl, der nur liest, auch die von Erweiterungen), und keine kann Daten entfernen:

| Rolle | Neben dem Lesen |
|---|---|
| **Auditor** | Nichts: Kontinuitätsprüfungen, Prüfungen von Namen und Begriffen, Berichte. |
| **Lore-Hüter** | Legt Lorebook-Einträge und Lorebooks, deren Tags und Unter-Lorebooks an und aktualisiert sie. |
| **Lektor** | Bearbeitet Teile und hängt Text an sie an, setzt ihre Felder, pflegt die Zusammenfassungen (lässt sie auch vom Modell neu schreiben) sowie die Buchinformationen und Tags. |
| **Entwerfer** | Fügt Teile und Zweige hinzu, bearbeitet und ergänzt Text, lässt das Modell den nächsten Zug schreiben (`/next`, `/swipe`), pflegt die Zusammenfassungen und legt Lorebook-Einträge zu dem an, was er erfindet, und aktualisiert sie. |

Jeder angehakte Befehl fügt jeder Anfrage seine Definition hinzu, eine Rolle ist also auch der günstigste Weg zu einem kleinen Prompt für ein schwaches Modell.
<a id="on-a-phone"></a>

## Auf dem Smartphone

Das Smartphone-Layout hat in der Schublade einen Tab **Agenten** für Benutzer, die Agenten verwenden dürfen; neben seinem Namen steht die Anzahl der Agenten, die dich brauchen. Jeder Agent ist eine Karte mit seinem Namen, seinem Zustand und den Schaltflächen der Tabelle (sie brechen auf mehrere Zeilen um). Die Fenster – die Konsole, die Prüfung, die Einstellungen des Agenten – füllen den Bildschirm, und die Prüfung zeigt die Tabelle über den Details des Eintrags. Alles funktioniert wie auf dem Desktop, nur kleiner. Die Konsole ist für die Bedienung mit dem Daumen ausgelegt:

![Der Tab „Agenten“ auf einem Smartphone](../images/phone-agents.png)

![Die Konsole auf einem Smartphone](../images/phone-agent-console.png)

![Der Tab „Agenten“ auf einem Smartphone](../images/phone-agents.png)

![Die Konsole auf einem Smartphone](../images/phone-agent-console.png)

- **Tabs sind Symbole** (run, runs, workspace, checkpoints, context, book copy, sub-agents, diagnostics); der Titel des Fensters nennt den geöffneten Tab.
- **Pause, Pause now, Resume, Finish und Stop sind Symbolschaltflächen am unteren Rand, und nur die gerade verwendbaren werden angezeigt**; **Review changes** behält seine Beschriftung, denn darauf wartet ein abgeschlossener Lauf. **Refresh** und **Close** sind Symbole in der Kopfzeile.
- **Das Nachrichtenfeld ist eine Zeile hoch**, daneben stehen die Symbole **Senden** und **Bild anhängen**. Die **command line** (das Terminal-Symbol) ist ausgeblendet, bis du sie öffnest, damit die Tastatur das Protokoll nicht unnötig verdeckt. Die Nachrichten des Protokolls nutzen die ganze Breite.
- **Tabellen sind Listen von Karten**: Ein Lauf, ein Checkpoint, ein Befehl in den Einstellungen des Agenten, ein Eintrag der Prüfung zeigen jeweils Name und Zustand, darunter die Details und darunter die Schaltflächen, anstelle von Spalten. Die Dateien des Workspace zeigen ihre Größe unter dem Namen, und die Werkzeugleiste des Workspace besteht aus Symbolen. Die Kontexttabelle behält Nummer, Name und Tokens; Typ und Anteil eines Teils stehen unter dem Text des Teils, den du auswählst.

- **Die obere Leiste zeigt, wer auf dich wartet.** Solange die Schublade geschlossen ist, zählt eine rote Zahl in der oberen Leiste (neben dem Titel des geöffneten Teils) die Agenten, die dich brauchen, so wie es das Abzeichen am Tab **Agenten** in der Schublade tut; tippe darauf, um zum Tab **Agenten** zu gelangen. Sie ist ausgeblendet, wenn niemand wartet, solange die Schublade geöffnet ist und im Tab „Agenten“ selbst.
- **Wische zwischen den Teilen.** Ein seitliches Wischen über den Inhalt führt zum nächsten Teil der Schublade (nach links wischen) oder zum vorherigen (nach rechts). Bei geöffneter Schublade oder während die Anwendung die Navigation sperrt, bewirkt es nichts, und eine Berührung, die in einem Textfeld, einer Tabelle oder etwas seitlich Scrollbarem beginnt, bleibt diesem Element überlassen.

Für längeres Arbeiten mit dem Protokoll oder der Prüfung ist ein größerer Bildschirm trotzdem bequemer.

<a id="cloning"></a>

## Klonen

**Clone** fragt nach einem Namen und einem Buch, das noch keinen Agenten hat (bei einem Lorebook-Agenten nach einem Lorebook, das keinen hat), und kopiert die Definition des
Agenten und seine Dateien (nicht seine Läufe) in einen neuen Agenten für dieses Buch. Du kannst so viele Agenten haben, Klone eingeschlossen, wie dein Administrator erlaubt (fünf, sofern er keine andere Zahl festlegt);
ist die Grenze erreicht, sind **Neuer Agent** und **Clone** deaktiviert und nennen den Grund.

![Einen Agenten klonen](../images/agent-clone.png)

<a id="lorebook-agents"></a>

## Lorebook-Agenten

Ein **Lorebook-Agent** arbeitet an einem deiner Lorebooks und dessen Unter-Lorebooks, nicht an einem Buch: Er räumt die Lore auf, führt Einträge zum
selben Thema zusammen, teilt solche, die Themen vermischen, ergänzt Fehlendes aus dem, was du ihm sagst, kopiert ein Lorebook, um eine Variante zu beginnen, und so
weiter. Du erstellst und startest ihn im Tab **Lorebook-Agenten**, und alles andere ist wie bei einem Agenten für ein Buch: der Lauf, die
[Konsole](#the-console), die [Checkpoints](#checkpoints), die [Prüfung](#reviewing-the-result) und die [Sperre](#the-book-is-locked).

- **Sein Lorebook.** Ein Lorebook hat höchstens einen Agenten, und das Lorebook eines Agenten lässt sich später nicht ändern. Es kann das Lorebook eines Buchs,
  ein Unter-Lorebook davon oder ein Lorebook sein, das kein Buch verwendet; der Agent arbeitet daran und an allen seinen Unter-Lorebooks. Ein Buch-Agent eines Buchs, das
  das Lorebook verwendet, und der Lorebook-Agent können nicht gleichzeitig laufen: Der zweite wird abgewiesen, solange der erste es sperrt.
- **Seine Kopie.** Der Lauf arbeitet auf einer versteckten Kopie des Lorebooks und seiner Unter-Lorebooks. Es gibt darin keine Geschichte: Der Tab
  **Lorebook-Kopie** der Konsole zeigt nur die Lorebooks.
- **Seine Befehle.** Ihm werden nur die Befehle für Lorebooks angeboten: Einträge und Lorebooks auflisten, lesen, durchsuchen, erstellen, aktualisieren, verschieben, kopieren,
  zusammenführen und löschen, ihre Tags und Unter-Lorebooks sowie die Lorebook-Befehle von Erweiterungen (etwa die des
  Lore Generator). Die Liste **Erlaubte Befehle** in seinem Fenster enthält nur diese.
- **Sein Prompt.** Auf einen leeren System-Prompt folgt ein eingebauter, für Lorebooks geschriebener Prompt (die Standard-Prompts aus deinen Einstellungen und denen des
  Administrators sind für Buch-Agenten gedacht und gelten daher nicht); auch deine Standardanweisungen gelten nicht. Er schreibt die Einträge in der
  Sprache der vorhandenen Einträge.
- **Das Ergebnis übernehmen.** Die Prüfung listet die Lorebooks und die Einträge auf, die er geändert, hinzugefügt und gelöscht hat, und du übernimmst, was du
  willst, in das Lorebook. Es wird keine Sicherung eines Buchs angelegt: Ein gelöschter Eintrag oder ein gelöschtes Lorebook landet im Papierkorb.
- **Das Löschen des Lorebooks** löscht seinen Agenten.

<a id="content-ratings"></a>

## Inhaltseinstufungen

Ein Agent bekommt nur die Lore, die jedes Modell bekommen darf, mit dem er sprechen kann: seine Modelle (das Hauptmodell und die
seiner [Sub-Agenten](#sub-agents)) und das Modell des Buchs, wenn er kein eigenes verwendet. Die strengste
**Grenze der Inhaltseinstufung** unter ihnen entscheidet (siehe [Inhaltseinstufungen](lorebooks/lorebooks.md#content-ratings)). Die
darüber eingestuften Lorebooks bleiben in der Arbeitskopie, wie sie sind, aber der Agent sieht sie nicht: Er kann sie nicht auflisten, lesen,
durchsuchen, ändern oder löschen, und die Prüfung zeigt keine Änderung an ihnen. Ein Agent, dessen Modelle keine Grenze haben, sieht
alles.

Dasselbe gilt für Einträge und [Abschnitte](lorebooks/entries.md#sections), die über der Grenze eingestuft sind: Der Agent liest und
ändert nur die Abschnitte, die er sieht (`set-lore-section`, `rename-lore-section`, `delete-lore-section`; bei nur einem sichtbaren
Abschnitt auch `update-lore-entry`), die anderen bleiben, wie sie sind, und er kann keinen Eintrag löschen, der Abschnitte hat, die er
nicht sieht. Wenn du die Änderungen übernimmst, ist jeder Abschnitt eines geänderten Eintrags ein eigenes Feld (sein Text und seine
Einstufung), sodass du manche Abschnitte übernehmen und andere weglassen kannst.

<a id="lore-notes-of-an-imported-book"></a>

## Lore-Notizen zu einem importierten Buch

Nachdem du ein Manuskript [importiert](books/story-editor.md#after-an-import) hast, bietet die Anwendung einen Agenten an, der die Lore des Buchs aufnimmt:
**Take lore notes with an agent...** (derselbe Menüpunkt steht im Einstellungsmenü ⚙ einer Geschichte, **Analyse**). Zuerst fragt er nach:

![Die Rückfrage, bevor der Agent startet](../images/lore-notes-confirm.png)

Dann erstellt er einen Agenten
namens **Lore notes** für das Buch, mit dem Modell und dem Protokoll des Buchs, und startet ihn (seine Konsole öffnet sich).

- Er liest die Geschichte vom ersten bis zum letzten Teil, jeweils einige Teile auf einmal, und hält seine Notizen in den Dateien seines Workspace fest
  (Figuren, Orte, Dinge, Begriffe), damit er nach einer Pause weitermachen kann. Die Zusammenfassungen helfen ihm, sich zurechtzufinden, die Teile sind seine Quelle.
- Dann schreibt er für jede Figur, jeden Ort, jedes Ding, jede Gruppe und jeden Begriff einen Eintrag in das Lorebook des Buchs (hat das Buch keines,
  wird eines dafür angelegt), mit den Namen, die die Geschichte verwendet, als Filter, in der Sprache des Buchs. Er ergänzt Fakten in einem vorhandenen Eintrag und
  schreibt nichts doppelt.
- Er darf die Geschichte und die Lorebooks lesen und Einträge schreiben; er kann die Geschichte nicht ändern und nichts löschen.

Er ist ein Agent wie jeder andere: Das Buch ist [gesperrt](#the-book-is-locked), während er arbeitet, er arbeitet auf einer [Kopie](#the-working-copy), und was
er geschrieben hat, gehört erst dir, nachdem du es [geprüft](#reviewing-the-result) und übernommen hast. Lies die Einträge, bevor du das tust: Er weiß nur, was im
Text steht, und ein langes Buch kostet viele Anfragen. Die Anweisungen sind die des Agenten (**Bearbeiten** zeigt sie, du kannst sie ändern, bevor du ihn erneut startest).
Er wird abgewiesen, wenn du keine Agenten verwenden darfst, wenn das Buch kein Modell hat und wenn das Buch bereits einen Agenten hat (ein Buch hat nur einen).
<a id="the-book-is-locked"></a>

## Das Buch ist gesperrt

Solange ein Lauf eines Agenten arbeitet oder auf dich wartet, ist **sein Buch gesperrt**: Du kannst es lesen, aber nichts verändert es, sodass der Agent nie
an einem Text arbeitet, der sich unter ihm verschiebt. Die Bücherliste öffnet ein gesperrtes Buch nicht, sondern sagt dir, welcher Agent es hält, und
Generieren, Bearbeiten, Suchen und Ersetzen, Zusammenfassungen und das Löschen des Buchs werden abgelehnt. **Pausieren** oder **Stopp** beim Lauf erlaubt dir, das Buch wieder zu bearbeiten;
ein pausierter, gestoppter oder beendeter Lauf sperrt es nicht.

![Ein Buch in der Bücherliste, an dem ein Agent arbeitet](../images/agent-locked-book.png)

Die **Lorebooks des Buchs** sind mit ihm gesperrt: das Lorebook, das das Buch verwendet, und dessen Unter-Lorebooks. Auf dem Tab Lorebooks wird ein solches Lorebook
so angezeigt wie auf dem Smartphone, als reiner Text und ohne jede Bearbeitung, mit einem Hinweis, welcher Agent es hält; **Aktualisieren** zeigt es wieder
zum Bearbeiten an, nachdem du den Lauf pausiert oder gestoppt hast. Andere Lorebooks sind nicht betroffen. Ein Lauf eines [Lorebook-Agenten](#lorebook-agents) sperrt sein Lorebook und dessen Unter-Lorebooks auf dieselbe Weise.

<a id="agents-and-folders"></a>

### Agenten und Ordner

Ein Buch in einem [Ordner](books/folders.md), an dem ein Agent arbeitet, behält seinen Platz und seine Einstellungen: Das Verschieben oder Löschen eines darüberliegenden Ordners und
das Ändern einer Einstellung, die ein solcher Ordner weitergibt (Sprache, Vorlagen, Erzählperspektive, Zeitform, Stil, Prompts), werden mit dem Namen des Buchs
und des Agenten abgelehnt. Das Umbenennen eines Ordners oder das Ändern seiner Beschreibung wird nicht abgelehnt. Ein pausierter, gestoppter oder beendeter Lauf gibt alles frei.

![Das Lorebook eines Buchs, an dem ein Agent arbeitet](../images/agent-locked-lorebook.png)
