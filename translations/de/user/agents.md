---
label: Agenten (experimentell)
order: 958
icon: cpu
---

# Agenten (experimentell)

!!!warning Experimentell
Agenten sind neu in 1.4.0 und wurden noch wenig mit echten Modellen genutzt. Rechne mit Ecken und Kanten: Tool-Aufrufe, die ein schwaches Modell falsch macht,
Läufe, die mehr Token kosten, als du dachtest, ein Prüfbildschirm, der mehr Arbeit macht, als er sollte, und Verhalten, das sich
zwischen den Versionen ändert. Dein Buch ist geschützt (der Agent arbeitet an einer Kopie, das Ergebnis wird geprüft und vor der
Übernahme wird ein Backup angelegt), aber **lege selbst ein Backup eines Buches an, bevor du das Ergebnis eines Agenten übernimmst**, setze ein Token-Budget und beobachte die
ersten Läufe in der [Konsole](#the-console). Berichte darüber, was schiefgelaufen ist, sind willkommen.
!!!

Ein **Agent** ist ein Modell, das lange und selbstständig an einem deiner Bücher arbeitet und dabei die [Befehle](commands/index.md), die du ihm erlaubst, als seine Werkzeuge aufruft: Er kann die Geschichte lesen, sie mit dem Lorebook abgleichen und dir Bericht erstatten. Im Tab **Buch-Agenten** legst du sie an, bestimmst, was jeder darf, startest und stoppst ihre Läufe, sprichst in der [Konsole](#the-console) mit ihnen und klonst sie.
Der Tab **Lorebook-Agenten** ist dasselbe für Agenten, die an einem Lorebook statt an einem Buch arbeiten, siehe [Lorebook-Agenten](#lorebook-agents).

**Starten** lässt den Agenten laufen: Er arbeitet im Hintergrund, eine Runde nach der anderen, und ruft die Befehle auf, die du erlaubt hast, sowie seine eigenen Datei-Werkzeuge, bis er fertig ist, dir eine Frage stellt, eine Grenze erreicht oder du ihn pausierst oder stoppst (siehe [Ein Lauf](#a-run)). Er arbeitet an einer verborgenen [Kopie](#the-working-copy) des
Buches, dein Buch wird also nie angetastet, solange er arbeitet (das Buch selbst ist [gesperrt](#the-book-is-locked)); wenn er fertig ist,
[prüfst du sein Ergebnis](#reviewing-the-result) und übernimmst, was du möchtest.

Die Tabs sind nur sichtbar, wenn dir ein Administrator die [Berechtigung](administration/permissions.md) **Agenten** gegeben hat (Administratoren haben sie immer, aber es gelten dieselben Limits wie für alle anderen: die Standardwerte, solange sie nicht die Einstellungen ihrer eigenen Berechtigung ausfüllen; ein Administrator, der mehr Agenten, Läufe oder Platz im Arbeitsbereich braucht, stellt das dort ein; ein geändertes Limit erreicht einen laufenden Lauf, wenn er pausiert und fortgesetzt wird). Auf dem Smartphone ist jeder Agent eine Karte mit denselben Schaltflächen, siehe [Auf dem Smartphone](#on-a-phone).

<a id="the-table"></a>

## Die Tabelle

| Spalte | |
|---|---|
| **Agenten-ID** | Die Kennung des Agenten. |
| **Name** | Der Name, den du ihm gegeben hast. |
| **Buch** | Das Buch, an dem der Agent arbeitet. |
| **Status** | Was sein Lauf gerade macht: *Läuft*, *Wartet auf dich*, *Wartet auf Zustimmung*, *Wird pausiert*, *Pausiert*, *Wird gestoppt*, *Gestoppt, Ergebnis behalten*, *Fertig, wartet auf die Prüfung*, *Angewendet*. Ein Agent ohne Lauf zeigt *Läuft nicht*, oder *Deaktiviert*, wenn er ausgeschaltet ist. |
| **Letzter Lauf** | Wann der neueste Lauf des Agenten gestartet wurde, *nie* bei einem Agenten ohne Lauf. |

![Der Tab „Agenten“](../images/agents-tab.png)

Über der Tabelle grenzen zwei Felder die Liste ein: **Name** und **Buch** zeigen nur die Agenten, in deren Namen oder im Namen von deren Buch alle eingegebenen Wörter vorkommen, in beliebiger Reihenfolge und unabhängig von der Groß- und Kleinschreibung. Die Spaltenköpfe **Name**, **Buch**, **Status** und **Letzter Lauf** sortieren die Tabelle (erneutes Klicken kehrt die Reihenfolge um; die Agenten, die nie gelaufen sind, stehen bei aufsteigendem letztem Lauf zuerst). Auf dem Smartphone ordnet eine Auswahl **Sortieren nach** über den Karten sie nach Name, Status oder nach dem neuesten Lauf zuerst.

Die Schaltflächen am Ende einer Zeile hängen vom Lauf ab:

| Schaltfläche | |
|---|---|
| **Starten** | Öffnet ein Menü. **Sofort starten**: Der Agent arbeitet selbstständig an seiner Aufgabe (seinen Anweisungen), und du hörst von ihm, wenn er etwas fragt oder fertig ist. **In der Konsole starten**: öffnet die [Konsole](#the-console) und weist den Agenten an, noch nicht zu arbeiten, sondern dich sofort zu fragen, was er tun soll; der Lauf ist dann ein [Gespräch](#a-run), das weitergeht, bis du **Beenden / Abschließen** drückst. |
| **Fortsetzen** | Setzt einen pausierten oder gestoppten Lauf fort (wird statt **Starten** angezeigt). Es fragt nach einer optionalen Notiz an den Agenten, siehe [Einen Lauf fortsetzen](#resuming-a-run). |
| **Pausieren** | Pausiert einen Lauf, der arbeitet oder auf dich wartet. |
| **Jetzt pausieren** | Wird angezeigt, während der Agent arbeitet: pausiert ihn, ohne das Ende der Runde abzuwarten, siehe [Pausieren und Stoppen](#a-run). |
| **Konsole** | Öffnet die [Konsole](#the-console) des Agenten. |
| **Stopp** | Fragt, ob das **Ergebnis behalten** werden soll (der Lauf kann später fortgesetzt werden) oder ob es **verworfen** wird. |
| **Bearbeiten** | Öffnet den Agenten. |
| **Clone** | Kopiert den Agenten, siehe [Klonen](#cloning). |
| **Löschen** | Verschiebt den Agenten samt seinen Läufen in den [Papierkorb](trash.md). |

Das Starten wird mit Angabe des Grundes abgelehnt, wenn der Agent deaktiviert ist, kein Modell hat oder du bereits so viele Läufe gleichzeitig laufen hast, wie du darfst.

![Das Menü der Schaltfläche „Starten“](../images/agent-start-menu.png)

Ein Agent hat höchstens einen Lauf, der nicht beendet ist, und ein Buch hat höchstens einen Agenten.
<a id="a-run"></a>

## Ein Lauf

Ein Lauf ist die Aufgabe des Agenten. Er arbeitet in Runden: Das Modell wird einmal gefragt, es antwortet mit Text und/oder mit Aufrufen seiner Werkzeuge, die Ergebnisse gehen zurück, und so weiter.
Jede Runde wird gespeichert, sodass ein Lauf pausiert und später fortgesetzt werden kann, auch nach einem Neustart des Servers. Der Agent hat die Befehle, die du erlaubt hast, und
diese eigenen:

| Werkzeug | |
|---|---|
| Dateien | `list_files`, `read_file`, `write_file`, `append_file`, `replace_in_file`, `regex_replace_in_file`, `grep_files`, `move_file`, `copy_file`, `merge_files`, `unzip_file`, `delete_file` in seinem eigenen Arbeitsbereich (Notizen, die er zwischen den Läufen behält). Neben dem Arbeitsbereich sieht er die schreibgeschützte Datei `/AGENTS.md`, deine Anweisungen so, wie sie beim Start des Laufs lauteten; er kann sie jederzeit erneut lesen und nie ändern. `list_files` und `grep_files` nehmen ein Namensmuster (`glob`, zum Beispiel `*.md` oder `chapters/*.md`), `copy_file` kopiert einen Ordner samt Inhalt (eine schnelle Möglichkeit, eine Version der Notizen aufzubewahren), `merge_files` fügt mehrere Dateien zu einer zusammen, ohne dass der Text durch das Modell läuft (der letzte Name eines Pfads darf ein Muster wie `/chapters/*.md` sein), `unzip_file` entpackt eine [ZIP-Datei](#unpacking-a-zip-file) des Arbeitsbereichs in einen neuen Ordner. `replace_in_file` und `regex_replace_in_file` nehmen auch einen **Ordner** als Pfad: Sie ändern jedes Vorkommen in allen Textdateien darunter (nur in den Dateien, deren Name zu `glob` passt, wenn angegeben) und melden `path: n replacements` für jede Datei. Das ist ein **Probelauf** (nichts wird geschrieben, der Bericht sagt, was sich ändern würde), solange der Agent nicht `dry_run` false übergibt; es gilt ganz oder gar nicht (kann eine Datei nicht geschrieben werden, wird keine geändert) und wird abgelehnt, ohne dass etwas geändert wird, wenn mehr als `max_files` (100, sofern der Agent nicht mehr angibt) Dateien betroffen wären. Auch bei einer einzelnen Datei ist ein Probelauf möglich. `list_command_results` und `save_command_result` bewahren das lange Ergebnis eines Befehls auf, ohne dass der Agent es noch einmal ausschreiben muss: Die letzten zehn Ergebnisse bleiben vollständig erhalten (der Agent sieht ein langes abgeschnitten), und eines wird anhand seiner Nummer in einer Datei gespeichert, ohne Angabe das neueste; die Datei gibt er dann als `@file:/path` weiter. |
| `@file:/path` | Kein Werkzeug, sondern eine Art, eines aufzurufen: Ein Textargument eines Befehls, das genau `@file:/notes/chapter.md` lautet, wird durch den Inhalt dieser Datei im Arbeitsbereich des Agenten ersetzt. So kann der Agent einen langen Text einmal in eine Datei schreiben, prüfen und an einen Befehl übergeben (das Ergebnis zeigt im Aufruf den kurzen Verweis, der Befehl erhält den Text). `write_file` und `append_file` nehmen es ebenfalls als Inhalt, was eine Datei kopiert oder an eine andere anhängt: Eine lange Datei kann in Teilen geschrieben werden, jeder Teil innerhalb der längsten Antwort des Modells, und auf diese Weise zusammengesetzt werden. |
| `@result` | Wie `@file:`, für das Ergebnis eines Befehls: Ein Textargument, das genau `@result` lautet, wird durch das gesamte Ergebnis des zuletzt aufgerufenen Befehls des Agenten ersetzt, `@result:3` durch das Ergebnis mit dieser Nummer (`list_command_results` zeigt die Nummern). Ein erzeugter Text wandert von einem Befehl zum nächsten oder in `write_file` und `append_file`, ohne dass der Agent ihn ausschreibt. |
| `search_manual`, `read_manual_page` | Etwas im Marginalia-Benutzerhandbuch nachschlagen (dieselben Seiten, die der Hilfeassistent liest): wie eine Prompt-Vorlage oder ein Makro funktioniert, was eine Lorebook-Einstellung bewirkt. Nur lesend; jeder Agent hat sie. |
| `view_image` | Betrachtet eine Bilddatei seines Arbeitsbereichs (PNG, JPEG, GIF oder WebP): Das Bild wird dem Modell in der nächsten Nachricht gezeigt. Nur ein Agent, dessen Modell als bildsehend markiert ist (**Das Modell sieht Bilder** im Agenten), hat es. Ein großes Bild wird vor dem Senden verkleinert, ein GIF zeigt sein erstes Bild, und nur die neuesten vier Bilder bleiben vor dem Modell (ein älteres wird zu einer Notiz, und der Agent kann noch einmal hinsehen). Die Bilder kommen von dir (**Datei hochladen** oder [an eine Nachricht angehängt](#the-console)); der Agent kann keines erzeugen. |
| Bilder für Befehle | Ein Befehl, der Bilder an ein eigenes Modell schickt, etwa [`generate-lore-entry`](extensions/lore-generator.md#commands), nimmt einen Parameter `images` entgegen: eine Liste von Pfaden zu Bilddateien des Arbeitsbereichs (höchstens 8). Es muss das Modell des Befehls sehen können, nicht das des Agenten; deshalb kann der Agent Bilder übergeben, auch wenn sein eigenes Modell keine Bilder sieht. |
| `update_plan` | Seine To-do-Liste. |
| `report` | Ein Befund für dich (was er gefunden hat, wo und wie schwerwiegend: *Notiz*, *Warnung* oder *Problem*). Der Agent arbeitet danach weiter; du liest die Befunde in der [Konsole](#the-console) und in der [Durchsicht](#reviewing-the-result), getrennt von seinem Abschlussbericht. Ein Befund pro Aufruf, höchstens 200 pro Lauf. |
| `get_run_status` | Wie viele Runden und Token er verbraucht hat, wie viel Kontext, und die längste Antwort, die er schreiben kann; sein Plan; und seine Unter-Agenten: eine Zeile für jeden mit Zustand, Runde, Token, dem Letzten, was er getan hat, und seiner Aufgabe. Dem Agenten werden diese Grenzen seines Modells auch in seinem Prompt mitgeteilt, damit er einen langen Text in Teilen schreibt. |
| `checkpoint`, `checkpoint_list`, `checkpoint_diff`, `checkpoint_restore`, `checkpoint_delete` | Seine [Checkpoints](#checkpoints): speichert einen Wiederherstellungspunkt der Arbeitskopie und seines Arbeitsbereichs (mit einer Bezeichnung), listet sie auf, zeigt, was sich seit einem geändert hat (die Einstellungen, Teile, Lorebooks und Einträge des Buches, die hinzugefügt, geändert oder gelöscht wurden, und die Dateien des Arbeitsbereichs; mit einem Pfad nur diese Datei oder dieser Ordner, und bei einer Textdatei die Sätze, die sich unterscheiden), kehrt zu einem zurück (wenn die Runde endet) und löscht einen, den er nicht braucht. |
| `get_sync_report` | Nur nach einer Fortsetzung, die Änderungen von dir übernommen hat: listet noch einmal auf, was du im Buch geändert hast, während der Lauf pausiert war, und was davon in die Kopie des Agenten gekommen ist, siehe [Einen Lauf fortsetzen](#resuming-a-run). |
| `request_compaction` | Verdichtet seinen eigenen Kontext: Wenn die Runde endet, schreibt er die Zusammenfassung seiner bisherigen Arbeit, wie bei `/compact`. Ihm wird gesagt, zuerst seine Notizen in einer Datei zu sichern. Siehe [Wenn der Kontext sich füllt](#running-a-command-yourself). |
| `ask_user` | Eine Frage an dich. Der Lauf wartet (*Wartet auf dich*). |
| `finish` | Sein Bericht: Der Lauf ist *Erledigt*. Der Bericht wird als Begründung des Status angezeigt. |

Wie ein Lauf einen Arbeitsabschnitt beendet:

- **Wartet auf dich:** Der Agent hat ohne Werkzeugaufruf geantwortet oder dir etwas gefragt. Antworte in der [Konsole](#the-console).
- **Erledigt:** Der Agent hat `finish` aufgerufen (in einem Lauf, den du *sofort* gestartet hast). Ein Lauf, den du *in der Konsole* gestartet hast, ist ein Gespräch: Der Bericht des Agenten kommt wie eine Frage zu dir, der Lauf wartet auf deine nächste Nachricht, und erst **Abschließen** in der Konsole (oder **Stopp**) beendet ihn. Das Ergebnis eines *erledigten* Laufs wartet auf deine [Durchsicht](#reviewing-the-result).
- **Pausiert**, mit dem Grund: Das Rundenlimit, das Token-Budget oder das Kontextlimit ist erreicht, das Modell konnte nicht gefragt werden (ein Fehler
  des Anbieters, dein Limit für die KI), oder der Server wurde neu gestartet. **Fortsetzen** macht ab der letzten vollständigen Runde weiter, siehe [Wenn der Server stoppt](#when-the-server-stops).
- **Failed:** Der Runner selbst ist abgestürzt; der Grund sagt, was passiert ist.

**Pausieren** wirkt zwischen zwei Runden: Die Anfrage an das Modell und die laufenden Aufrufe werden zuerst beendet. Das kann
lange dauern (ein langsames Modell, eine lange Generierung), deshalb gibt es **Jetzt pausieren**: Es bricht die Anfrage an das Modell ab, dessen Antwort verworfen wird, und den laufenden
Aufruf, beantwortet die Aufrufe der Runde, die nicht mehr ausgeführt wurden, entsprechend, und der Lauf ist gleich darauf *Pausiert*. Was die verworfene Anfrage
gekostet hätte, ist verloren; setze wie gewohnt fort. **Stopp** tut dasselbe: Es wartet nicht auf die Anfrage oder den laufenden Aufruf, sie werden abgebrochen, und der Lauf endet sofort
(behalten oder verworfen, wie du gewählt hast).

![Die Frage, wenn ein Lauf gestoppt wird](../images/agent-stop.png)

Einem laufenden Befehl wird gesagt, dass er anhalten soll, und ein Befehl, der zum Anhalten geschrieben ist (die, die mit einem Modell schreiben, suchen und ersetzen), endet sofort und lässt, was er bis dahin
getan hat. Einer, der sich nicht anhalten lässt, wird vielleicht trotzdem fertig; in beiden Fällen wird dem Agenten gesagt, dass nicht bekannt ist, ob der Aufruf ausgeführt wurde, und er prüft den Zustand mit einem Lese-
befehl, wenn er weitermacht. Die Befehle der Unter-Agenten werden auf dieselbe Weise abgebrochen, wenn der Lauf pausiert, gestoppt oder ihm sofort eine Nachricht gesendet wird.

Solange der Agent auf einen freien Platz bei seinem Modell wartet (siehe [Ein Modell, mehrere Agenten](#one-model-several-agents)), *läuft* er; ein **Pausieren** oder **Stopp** beendet dieses Warten sofort.
<a id="the-console"></a>

## Die Konsole

**Konsole** öffnet ein Fenster für den neuesten Lauf des Agenten mit acht Tabs: **Lauf**, **Läufe**, **Arbeitsbereich**, **Checkpoints**, **Kontext**, **Buchkopie**, **Unteragenten** und **Diagnose**.

![Ein in der Konsole gestarteter Lauf: Der Agent fragt, was zu tun ist](../images/agent-console-start.png)

**Lauf** zeigt das *Transkript*: was du dem Agenten gesagt hast, was er geantwortet hat (beides als [Markdown](https://commonmark.org/help/), sodass Listen, Überschriften und Hervorhebungen als solche dargestellt werden) und jeden Befehl und jedes Dateiwerkzeug, das er aufgerufen hat, auf eine Zeile mit den Argumenten zusammengeklappt (klicke darauf, um sie und das Ergebnis als reinen Text zu sehen). Wenn das Modell sein **Reasoning** sendet (das, was es gedacht hat, bevor es geantwortet hat), zeigt ein zugeklappter Block *Reasoning* es vor der Antwort an, und der Download enthält es ebenfalls. Ob du welches bekommst, hängt vom Modell und vom Server ab: Er muss es melden, und bei deiner KI muss das Reasoning eingeschaltet sein. Solange eine Anfrage läuft, zeigt die Konsole am Ende des Transkripts, über den wartenden Nachrichten, in einem mit *Arbeitet ...* markierten Block, was das Modell bisher geschrieben hat (sein Reasoning, aufgeklappt, damit du folgen kannst, und seinen Text); er wird durch die echten Blöcke ersetzt, wenn die Runde vorbei ist. Solange er angezeigt wird, liest die Konsole den Lauf zweimal pro Sekunde, sonst alle zwei Sekunden. Auf diese Weise wird nur der Agent selbst angezeigt, nicht seine Unteragenten, und was das Modell innerhalb eines Aufrufs schreibt (zum Beispiel eine lange Datei), erscheint erst, wenn die Runde vorbei ist. Jede Nachricht trägt rechts in ihrer ersten Zeile die Uhrzeit, zu der sie geschrieben wurde (die Tageszeit, mit dem Datum, wenn es ein anderer Tag war; fahre mit der Maus darüber, um die vollständige Zeit zu sehen), sodass du erkennst, wie lange der Agent gearbeitet hat und wann er aufgehört hat. Der Zustand des Laufs, der **Kontext** (wie viele Token die letzte Anfrage vom Limit des Modells verbraucht hat, sodass du siehst, wie nah der Lauf an einer Pause ist), die Runden und Token, die er verbraucht hat (und das Token-Budget, falls es eines gibt), bleiben darüber und das Feld für deine Nachricht darunter, während das Transkript scrollt. Worauf der Agent wartet, steht im Transkript an der Stelle, wo es geschrieben wurde, als eigene Blase, die dort bleibt, wenn der Lauf weitergeht:

![Die Konsole, während der Agent arbeitet: Eine Nachricht des Autors wartet in der Warteschlange](../images/agent-console-run.png)

- eine **Frage des Agenten**, wenn der Lauf *Wartet auf dich*; schreibe die Antwort in das Feld und drücke **Senden** (oder **Ctrl+Enter**), und der Agent macht weiter;
- ein **Bericht des Agenten**, wenn er `finish` aufgerufen hat.

![Die Frage eines Agenten mit den Antworten, die er vorschlägt](../images/agent-console-question.png)

![Der Bericht des Agenten am Ende eines Gesprächs](../images/agent-console-report.png)

![Die Frage eines Agenten mit den Antworten, die er vorschlägt](../images/agent-console-question.png)

![Der Bericht des Agenten am Ende eines Gesprächs](../images/agent-console-report.png)

Die Zeile über dem Transkript zeigt den Zustand des Laufs und seine Zahlen: die Runden, die Größe des Kontexts im Verhältnis zu seiner Obergrenze, das **Antwortlimit** (die meisten Token, die das Modell des Agenten in einer Antwort schreiben kann; ein Aufruf, der mehr braucht, wird abgeschnitten, deshalb schreibt der Agent lange Texte in Teilen) und die Token insgesamt. Wenn der Agent einen Plan gemacht hat (`update_plan`), erscheint dort eine Schaltfläche **Plan** mit den erledigten Schritten von allen (**Plan 2/5**); sie öffnet die Schritte in einem Popover, jeweils mit einer Markierung für *Erledigt*, *In Arbeit* oder *Offen*. Wenn er Erkenntnisse gemeldet hat (`report`), öffnet eine Schaltfläche **Erkenntnisse** mit ihrer Anzahl (**Erkenntnisse 3**) sie auf dieselbe Weise, jeweils mit ihrem Schweregrad. Die Erkenntnisse werden mit dem Lauf gespeichert, sodass sie nach einer Pause, nach einem Neustart und beim Ansehen eines älteren Laufs im Verlauf noch da sind; die Markdown-Datei eines Laufs (**Herunterladen**) enthält sie in einem Abschnitt **Erkenntnisse**.

![Der Plan des Agenten](../images/agent-console-plan.png)

![Die Erkenntnisse des Agenten](../images/agent-console-findings.png)

In einem Gespräch kannst du auch schreiben, während der Agent **arbeitet**. Die Nachricht wird **in die Warteschlange gestellt**: Sie erscheint als gestrichelte Blase am Ende des Transkripts, und der Agent liest sie, sobald die Runde, in der er sich befindet, vorbei ist: Die Anfrage an das Modell, die unterwegs ist, und die Aufrufe, die er gemacht hat, werden zuerst beendet, und die nächste Anfrage enthält bereits deine Nachricht (mehrere Nachrichten in der Warteschlange gehen zusammen als eine). Wenn er nicht einmal darauf warten soll, drücke auf der Blase die kleine Schaltfläche **Jetzt senden** (Blitz): Der Agent verwirft die Runde, in der er sich befindet (die Anfrage an das Modell wird abgebrochen, ein Befehl, der auf deine Freigabe wartete, wird abgelehnt, Aufrufe, die nicht ausgeführt wurden, werden als übersprungen markiert) und liest als Nächstes deine Nachricht. Die Schaltfläche **Papierkorb** daneben nimmt die Nachricht zurück, solange der Agent sie noch nicht gelesen hat (ebenso bei einem Befehl in der Warteschlange). Befehle, die bereits ausgeführt wurden, bleiben erledigt. Nachrichten und Befehle in der Warteschlange bleiben bei einem Neustart des Servers erhalten (sie werden gelesen, wenn du fortsetzt), und ein Lauf, der kein Gespräch ist (*sofort* gestartet), nimmt keine Nachrichten an, während er arbeitet.
<a id="running-a-command-yourself"></a>

### Einen Befehl selbst ausführen

Unter dem Transkript befindet sich die Befehlszeile der Anwendung (dieselbe wie im Tab der Geschichte: Tippe `/`, dann erscheinen darüber die Liste und die Hilfe zum Befehl), mit der du Folgendes beim Agenten ausführen kannst: `/compact`, `/clear-workspace` und die
[Befehle, die der Agent aufrufen darf](#allowed-commands) und die nur Daten lesen oder hinzufügen (ein Befehl, der Daten ändert oder entfernt, wird nicht angeboten; er würde dich um eine Bestätigung
in einem Fenster des Buches bitten, das ein Lauf nicht hat). Du führst den Befehl aus, nicht der Agent: Ihm wird in einer Nachricht von dir mitgeteilt, dass du ihn ausgeführt hast und was er geantwortet hat
(und dass das, was er zuvor gelesen hat, veraltet sein kann, wenn der Befehl die Arbeitskopie geändert hat). So glaubt er nie, einen Aufruf selbst gemacht zu haben, den er nicht gemacht hat. Der Befehl funktioniert wie eine Nachricht:
Wartet der Lauf (*Wartet auf dich*) oder ist er *Pausiert*, wird der Befehl sofort ausgeführt, und der Lauf bleibt, wie er ist. Arbeitet gerade eine [Unterhaltung](#the-console), wird der Befehl
eingereiht, als gestrichelte Blase mit der Markierung *Befehl*, und am Ende des Zuges des Agenten ausgeführt, dort, wo der Agent gewartet hätte (der Agent macht deswegen nicht weiter).
Die kleine Schaltfläche **Jetzt ausführen** an der Blase verwirft die Runde, in der sich der Agent gerade befindet, führt den Befehl aus und lässt den Agenten von dort aus weitermachen. Ein Befehl, der lange dauert,
blockiert das Feld: Warte auf ihn, bevor du dem Agenten schreibst.

![Ein Befehl des Autors in der Konsole: /compact](../images/agent-console-command.png)

**`/compact [what to stress]`** schafft Platz im Kontext. Der Agent wird gebeten, alles bisher Geschehene zu lesen und eine Zusammenfassung zu schreiben (was du verlangt hast, was erledigt ist, was er gefunden hat,
seine Notizen und sein Plan, was er als Nächstes tun wollte). Diese Zusammenfassung ersetzt in dem, was das Modell liest, alles davor. Im Transkript siehst du weiterhin alles,
und die Zusammenfassung als eingeklappten Block, **Zusammenfassung der bisherigen Arbeit**; der Export enthält sie ebenfalls. Der Text nach dem Befehl, falls vorhanden, ist das, was die Zusammenfassung betonen soll.
Die Anfrage ist die des Agenten selbst, und ihre Tokens werden auf den Lauf angerechnet. Die Frage, die dem Agenten gestellt wird, ist sein **Verdichtungsprompt**: der des Agenten, sonst dein
Standard in den [Einstellungen](account.md#templates), sonst der des Administrators, sonst der eingebaute. Ist der Kontext schon so voll, dass die Anfrage
nicht hineinpasst, werden die ältesten Nachrichten weggelassen (die Zusammenfassung nennt die Anzahl). Tu es, bevor der Kontext voll ist; die Verbrauchszeile zeigt, wie nah er daran ist. Direkt nach der Verdichtung ist der angezeigte Kontext eine Schätzung dessen, was die nächste Anfrage enthalten wird (die Zusammenfassung, der System-Prompt und die Definitionen der Werkzeuge); die erste Antwort des Modells danach ersetzt sie durch die tatsächliche Zahl.

**Der Kontext füllt sich.** Sobald der Kontext des Modells 75 % seiner Obergrenze überschreitet, erhält der Agent nach jeder Runde einen Hinweis (eine Nachricht des Laufs, du siehst sie im
Transkript): wie voll der Kontext ist und dass er sichern soll, was er nicht verlieren darf, in einer Datei seines Arbeitsbereichs, seinen Plan aktualisieren und `request_compaction` aufrufen. Ab 90 % sagt der Hinweis, dass der Lauf
stoppt, wenn der Kontext voll ist. Verdichtet der Agent nicht, bevor der Kontext den Anteil **Compact at** seiner Definition überschreitet (90 %, sofern du nichts anderes festlegst), erledigt der Lauf das selbst: dieselbe Verdichtung, die Zusammenfassung beginnt mit „compacted automatically“, und der Agent wird nicht zusätzlich gewarnt. Eine Verdichtung, die fehlschlägt, ändert nichts, der Agent wird informiert, und der Lauf versucht es erst einige Runden später erneut. Die Verdichtung, die der Agent anfordert, ist dieselbe wie deine (sein **Verdichtungsprompt**, siehe [Einen Agenten erstellen und bearbeiten](#creating-and-editing-an-agent); ihre Tokens werden auf den Lauf angerechnet); schlägt sie fehl, wird nichts geändert, und der Agent wird informiert.
Die Hinweise setzen eine Kontext-Obergrenze voraus: die niedrigste aus der Obergrenze des Agenten und den Grenzen seines Modells.

**Ein Aufruf, den der Modellserver nicht lesen konnte.** Schreibt ein Modell einen langen Text in einen Aufruf, kann seine Antwort mitten im Text enden (das Limit *einer Antwort*, die **reply tokens** des Protokolls oder die **max completion tokens** der KI, ist erreicht, ein Standardwert des Servers greift, wenn keines von beiden gesetzt ist, oder das Modell hört einfach auf; der Kontext, so voll er auch sein mag, ist ein anderes Limit), und der Server lehnt den unvollständigen Aufruf ab („Failed to parse tool call arguments as JSON“). Dieselbe Unterhaltung erneut zu senden, würde denselben Fehler erzeugen, deshalb pausiert der Lauf nicht einfach: Dem Agenten wird im Transkript mitgeteilt, dass seine letzte Antwort nicht verwendet werden konnte und dass nichts ausgeführt wurde, und dass er langen Text in mehreren kleineren Schritten in eine Datei seines Arbeitsbereichs schreiben soll; danach wird er erneut gefragt, bis zu dreimal hintereinander. Scheitert er weiterhin, pausiert der Lauf, und was ihm gesagt wurde, bleibt im Transkript, sodass **Fortsetzen** eine andere Frage stellt als die, die gescheitert ist. Dasselbe gilt für einen Sub-Agenten.

Ein Aufruf, der abgeschnitten wurde, aber die Anwendung erreicht hat (das Aufrufergebnis lautet „not valid JSON ... cut off in the middle“), bleibt im Transkript so, wie das Modell ihn geschrieben hat, sodass du ihn lesen kannst, wird aber mit leeren Argumenten an das Modell zurückgeschickt: Ein Server, der die früheren Aufrufe erneut liest, würde sonst jede folgende Anfrage ablehnen, und der Lauf könnte ohne einen Rücklauf nicht weitergehen.

**Ausufernde Aufrufe.** Ein Modell kann in eine Schleife geraten und in einer Antwort hunderte Male denselben Aufruf schreiben; die Ergebnisse würden den Kontext füllen, bevor die nächste Anfrage kommt. Der Lauf führt höchstens 32 Aufrufe einer Antwort aus, und die Wiederholung eines Aufrufs, der nur liest (dasselbe Werkzeug mit denselben Argumenten, in derselben Antwort), wird nur einmal ausgeführt. Die ausgelassenen Aufrufe stehen nicht im Transkript, und der Agent erhält einen Hinweis, der das mitteilt.

**Auf der Stelle treten.** Ein Modell kann sich auch über viele Antworten hinweg wiederholen: dieselbe Abfrage (Dateien auflisten, Lorebooks auflisten ...) mit demselben Ergebnis, Runde um Runde, ohne voranzukommen. Der Lauf achtet darauf. Macht der Agent Runden, die nur schauen, nichts ändern und früheren gleichen (gleiche Aufrufe, gleiche Ergebnisse), wird ihm bei der dritten mitgeteilt, dass sich nichts geändert hat. Macht er weiter, werden ihm bei der fünften seine Werkzeuge für eine Anfrage weggenommen: Er muss in einfachem Text antworten, was er getan hat und was ihn blockiert, und der Lauf **pausiert** mit dieser Antwort als letzter Nachricht, sodass du siehst, warum er feststeckte, statt für weitere hundert Runden zu zahlen. **Fortsetzen** (oder eine Nachricht an ihn) gibt die Werkzeuge zurück und beginnt das Zählen von vorn. Eine Runde, in der sich etwas geändert hat, oder während Sub-Agenten arbeiten, wird nicht mitgezählt. Ein Sub-Agent, der sich wiederholt, wird auf dieselbe Weise gestoppt, und was er gesagt hat, ist seine Antwort an den Agenten, der ihn gestartet hat.

**`/clear-workspace [what to keep]`** löscht die Dateien und alle Ordner im [Arbeitsbereich](#the-working-copy) des Laufs (nachdem du bestätigt hast, wie bei der Schaltfläche des Arbeitsbereichs). Nenne danach, was
behalten werden soll, durch Leerzeichen getrennt: Dateien, Ordner (mit allem darin) oder Muster wie `*.md` oder `chapters/*.md`, einen Pfad mit Leerzeichen in doppelten Anführungszeichen
(`/clear-workspace /notes.md "/my drafts" *.png`). Die Ordner über einer behaltenen Datei bleiben. Ist etwas Genanntes nicht vorhanden, wird nichts gelöscht. `/AGENTS.md` und die Checkpoints gehören nicht
zum Arbeitsbereich und werden nie angetastet. Der Agent erfährt, was gelöscht und was behalten wurde. Im Transkript ist ein Befehl, den du ausgeführt hast, eine Blase mit dem Befehl und dem, was er geantwortet hat.

Sieht das Modell des Agenten Bilder (siehe [Einen Agenten erstellen und bearbeiten](#creating-and-editing-an-agent)), steht **Bild anhängen** neben **Senden**: Wähle eine PNG-, JPEG-, GIF- oder WebP-Datei aus oder füge ein Bild aus der Zwischenablage
in das Nachrichtenfeld ein (**Ctrl+V**), und es wartet über dem Feld (das Kreuz nimmt es zurück), bis du sendest. Bis zu acht Bilder gehen mit einer Nachricht mit; der Text darf leer sein.
Die Bilder werden im Ordner **uploads** des Arbeitsbereichs gespeichert (ein bereits vergebener Name bekommt eine Nummer: `map-2.png`), innerhalb der Grenzen und Regeln des Arbeitsbereichs,
und dem Modell werden sie mit deiner Nachricht gezeigt. Lösche sie im Tab **Arbeitsbereich**, wenn du sie nicht mehr brauchst.

Die Schaltflächen unten sind **Pausieren**, **Fortsetzen** und **Stopp**, die tun, was sie in der Tabelle tun, und **Beenden**, das einen Lauf beendet, der auf dich wartet (seine Arbeit ist getan, *Erledigt*).

Das Fenster prüft den Lauf alle zwei Sekunden, solange es geöffnet ist; **Aktualisieren** tut das sofort. Der Tab **Lauf** zeigt den neuesten Lauf, der nicht verworfen wurde, sodass ein beendeter oder fehlgeschlagener Lauf dort noch gelesen werden kann, bis der Agent einen neuen Lauf startet; ältere Läufe stehen unter **Läufe**.

**Läufe** ist der Verlauf des Agenten: jeder Lauf, den er hatte, der neueste zuerst, mit Datum, Status, Runden, Tokens und Ergebnis. Mit dem Auge **öffnest** du einen
Lauf im Tab **Lauf** und liest seine Schritte und seinen Bericht erneut (der geöffnete Lauf bleibt dort, bis du einen anderen öffnest), mit dem Pfeil
**lädst** du sein Transkript als Markdown-Datei **herunter** (was gesagt wurde und wann, jeder Befehl mit seinen Argumenten und seinem Ergebnis, der Bericht, die Unterhaltungen der Sub-Agenten), und mit dem Papierkorb **löschst** du ihn.
Ein gelöschter Lauf landet im [Papierkorb](trash.md). Ein Lauf, der noch läuft, kann nicht gelöscht werden; stoppe ihn zuerst. Läufe, die du gestoppt und **verworfen** hast, stehen ebenfalls in der Liste,
sodass du lesen kannst, was sie getan haben, oder sie löschen kannst; der Tab **Lauf** zeigt sie nur, wenn du sie öffnest.

![Der Tab Läufe](../images/agent-runs.png)

**Arbeitsbereich** zeigt die Dateien des Agenten: seine Notizen und Berichte, die er zwischen den Läufen aufbewahrt. Klicke auf einen Ordner, um hineinzugehen (**Nach oben** geht zurück), klicke auf eine
Textdatei, um sie zu lesen, lade eine Datei mit den Pfeilen herunter oder lösche sie mit dem Papierkorb, und **Leeren** löscht alles (veraltete Notizen führen einen frischen Lauf in die Irre).
**Neuer Ordner** erstellt einen Ordner im geöffneten, und **Datei hochladen** legt dort eine Datei von deinem Computer ab, sodass du dem Agenten
ein Briefing, einen Stilleitfaden oder einen Entwurf mitgeben kannst. Es gelten dieselben Regeln wie für die eigenen Dateien des Agenten: Namen dürfen kein `\ < > : " | ? *` enthalten, keinen Punkt
oder kein Leerzeichen am Ende haben und nicht zu lang oder zu tief verschachtelt sein, die Grenzen für Dateigröße und Dateianzahl gelten, und eine hochgeladene Datei muss Text (UTF-8) sein,
denn der Agent kann nur Text lesen, ein Bild (PNG, JPEG, GIF oder WebP, erkannt am Inhalt der Datei, nicht an ihrem Namen;
bis zu 5 MB, und es zählt wie jede Datei auf die Gesamtgröße und die Dateianzahl) oder eine Zip-Datei (bis zu 10 MB, unverändert gespeichert; der Agent entpackt sie, siehe [unten](#unpacking-a-zip-file)). Eine Datei wird durch einen Upload nie ersetzt: Lösche zuerst die alte.
Dateien können nicht geändert werden, während der Agent arbeitet; pausiere ihn zuerst. Der Arbeitsbereich hat eine Grenze für Größe, Dateigröße und Dateianzahl, die dein Administrator in deiner [Berechtigung](administration/permissions.md#settings-of-a-permission) festlegen kann; die Zeile
unter der Tabelle zeigt, wie viel belegt ist. Der Name `AGENTS.md` ganz oben ist durch deine Anweisungen belegt, die der Agent dort sieht (die Datei kann nicht geschrieben oder gelöscht werden).

![Der Tab Arbeitsbereich](../images/agent-console-workspace.png)
<a id="unpacking-a-zip-file"></a>

### Eine Zip-Datei entpacken

Lade im Tab **Arbeitsbereich** (**Datei hochladen**) eine Zip-Datei hoch, wenn der Agent mit vielen Dateien auf einmal arbeiten soll, zum Beispiel mit den Kapiteln eines Entwurfs, und bitte ihn, sie zu entpacken: Der Agent hat das Werkzeug `unzip_file`, das `/uploads/draft.zip` in den neuen Ordner `/uploads/draft` entpackt (oder in einen angegebenen Ordner; der Ordner darf noch nicht existieren). Das Entpacken gilt ganz oder gar nicht, und einem Archiv wird nie vertraut:

- Nur Textdateien (UTF-8), Bilder (PNG, JPEG, GIF, WebP) und Zip-Dateien werden behalten. Die übrigen Einträge werden ausgelassen und in der Antwort an den Agenten genannt. Eine Zip-Datei im Archiv wird gespeichert, aber nie von selbst entpackt.
- Die Dateien müssen in den Arbeitsbereich passen (Größe, Dateigröße, Anzahl der Dateien), sonst wird nichts entpackt.
- Ein Archiv mit einem Eintrag, der über den Ordner hinausführt (`../x`) oder mit `/` beginnt, wird vollständig abgelehnt. Das gilt auch für eines mit demselben Namen zweimal (auch bei Unterschieden in der Groß- und Kleinschreibung), einem Namen, der zugleich Datei und Ordner ist, mehr als 5 000 Einträgen oder einem verschlüsselten oder beschädigten Archiv.
- Eine Zip-Bombe wird abgelehnt: ein Archiv, das zu mehr entpackt, als der Arbeitsbereich fassen kann, oder zu mehr als dem 100-Fachen der eigenen Größe.

<a id="sub-agents"></a>

## Unteragenten

Ein Agent kann eine Aufgabe an einen **Unteragenten** übergeben: einen Helfer mit eigener Unterhaltung, der eine Aufgabe erledigt und mit einem Text antwortet. Er hat die Befehle und Dateien des Agenten (oder des Modells, auf dem er läuft, siehe [unten](#models-for-sub-agents)) und arbeitet in derselben Arbeitskopie und im selben Arbeitsbereich (was er im Buch ändert, bleibt bestehen), aber er kennt die Unterhaltung des Agenten nicht, deshalb muss der Agent in der Aufgabe alles sagen. Der Sinn ist, dass das, was der Unteragent liest und ausprobiert, aus dem Kontext des Agenten herausbleibt: ein Kapitel prüfen, die Namen durchsehen, einen Abschnitt entwerfen.

Stelle **Maximale Anzahl Unteragenten** im [Agenten](#creating-and-editing-an-agent) auf die Zahl ein, wie viele gleichzeitig arbeiten dürfen. Null (der Standard) bedeutet keine: Dem Agenten wird nicht einmal gesagt, dass es sie gibt.

- Bei **eins** startet der Agent einen Unteragenten und wartet (er ist *geparkt*), bis der Unteragent fertig ist; der Aufruf liefert dessen Antwort zurück.
- Bei **mehr** kehrt der Start eines Unteragenten sofort zurück, und der Agent kann weitermachen, weitere starten, sie ansehen (`agent_status`), auf eine Antwort warten (`await_agent`) oder einen beenden (`cancel_agent`). Der Aufruf, der das Limit erreicht, wartet, bis einer von ihnen fertig ist, und liefert zurück, was beendet wurde.

Regeln, die in beiden Fällen gelten:

- Ein Unteragent **liest den ganzen Arbeitsbereich, schreibt aber nur in einen eigenen Ordner**, `/tmp/sub1`, `/tmp/sub2` ... (er wird angelegt, wenn der Unteragent startet, und was ein früherer Lauf in einem Ordner desselben Namens hinterlassen hat, wird gelöscht). Seine Antwort wird dort als `result.md` gespeichert. Wird eine lange Antwort gekürzt angezeigt, liest der Agent sie also vollständig aus dieser Datei. Du findest die Dateien im Tab **Arbeitsbereich**; sie zählen zum Kontingent des Arbeitsbereichs und bleiben, bis du es leerst.
- Ein Unteragent läuft auf dem Hauptmodell des Agenten, es sei denn, der Agent verlangt ein anderes, siehe [Modelle für Unteragenten](#models-for-sub-agents).
- Ein Befehl eines Unteragenten, der Daten ändert, folgt der Einstellung **Destruktive Befehle** des Agenten: Bei *Erst fragen* fragt dich dasselbe [Fenster](#asking-you), und dieser Unteragent wartet auf deine Antwort (ein Pausieren des Laufs lehnt sie ab).
- Ein Unteragent kann **keine Unteragenten starten**, den Lauf nicht beenden, dich nichts fragen und keine Checkpoints anlegen; er endet, indem er mit einem Text antwortet.
- Alles zählt zum **einen Budget des Laufs**: Runden, Tokens, die Limits des Modells. Ein Unteragent, der ein Limit erreicht, scheitert und sagt das; der Agent stößt dann an dasselbe Limit.
- Wie viele Anfragen gleichzeitig zum Modell unterwegs sind, bestimmen die **Requests to the model at once**, die dir dein Administrator zugewiesen hat (eine, wenn nichts eingestellt ist): Bei einer wechseln sich der Agent und sein Unteragent ab.
- Aufrufe, die das Buch oder den Arbeitsbereich ändern, werden nacheinander ausgeführt, egal wer sie macht, sodass zwei Unteragenten nie im selben Augenblick schreiben. Trotzdem solltest du nicht zwei von ihnen anweisen, denselben Teil zu ändern.
- **Das Pausieren des Laufs pausiert auch die Unteragenten.** Sie halten an ihrem nächsten stabilen Punkt an (zwischen zwei Anfragen oder zwei Aufrufen, sofort, wenn du sofort pausierst), und was sie gesagt und getan haben, bleibt mit dem Lauf erhalten. Ein **Fortsetzen** macht also dort weiter, wo alles stand: Die Unteragenten setzen ihre Unterhaltung fort, und ein Aufruf des Agenten, der auf einen gewartet hat (`await_agent` oder `spawn_agent` bei einem Limit von eins), wartet erneut, als wäre nichts geschehen. Ein Unteragent, der vor der Pause schon fertig war, ist weiterhin da, sodass der Agent ihn befragen kann. Einen Lauf zu stoppen und zu behalten bewirkt dasselbe; ihn zu verwerfen, einen Checkpoint wiederherzustellen (das Buch, in dem die Unteragenten gearbeitet haben, wird ersetzt) und dass der Agent endet oder dich etwas fragt, beendet sie endgültig. Ein Agent, der seinen Zug beendet, während Unteragenten noch arbeiten, wird einmal darauf hingewiesen; tut er es noch einmal, werden sie gestoppt.
- Ihre Unterhaltungen stehen nicht im Tab **Lauf**. Der Tab **Unteragenten** der Konsole zeigt sie: Wähle oben einen aus, um zu lesen, was der Agent ihm gesagt hat, was er gesagt hat, welche Befehle er mit welchen Ergebnissen aufgerufen hat und wie er geendet hat (die Antwort, die er gegeben hat, oder warum er gescheitert ist oder abgebrochen wurde), in denselben Blöcken wie im Transkript. Er folgt dem Lauf, während dieser arbeitet, und zeigt auch die Unteragenten eines älteren Laufs (wähle diesen Lauf zuerst im Tab **Läufe**). Ein Aufruf von `spawn_agent` im Tab **Lauf** hat eine Schaltfläche **Unteragent**, die seine Unterhaltung öffnet. Eine Unterhaltung, die der Agent noch einmal durchgegangen ist (ein Rewind), wird grau dargestellt und mit *vom Agenten vergessen* markiert. Der **Download** des Laufs (im Tab **Läufe**) enthält für jeden Unteragenten einen Abschnitt mit seiner Aufgabe, seinem Zustand und jeder Nachricht und jedem Aufruf.

![Der Tab „Unteragenten“](../images/agent-subagents.png)

<a id="models-for-sub-agents"></a>

### Modelle für Unteragenten

Der Agent hat ein **Hauptmodell**, das oben im Dialog ausgewählt wird. Unter **Modelle für Unteragenten** kannst du weitere hinzufügen, zum Beispiel ein günstiges Modell, das nur liest, oder ein gewandtes, das Entwürfe schreibt. Jedes hat eine **Rolle** (sein Name), eine **Beschreibung** (wann man es verwendet: Der Agent liest sie, um zu wählen), seine KI und sein Protokoll, ein optionales **Kontextlimit** und das, was es verwenden darf:

![Ein Modell für Unteragenten](../images/agent-models.png)

- **Kann Befehle und Werkzeuge verwenden.** Ist das ausgeschaltet, antwortet ein Unteragent auf diesem Modell nur mit Text: Er bekommt keine Befehle und keine Werkzeuge.
- **Befehle einschränken.** Ist das ausgeschaltet, hat ein Unteragent auf diesem Modell die Befehle des Agenten. Ist es eingeschaltet, hat er nur die, die du ankreuzt, und von diesen nur die, die der Agent verwenden darf (die erlaubten Befehle des Agenten bleiben die Obergrenze). Die Werkzeuge für Dateien sind keine Befehle, deshalb hat sie jeder Unteragent. Das Hauptmodell hat dieselbe Einstellung für die Unteragenten, die darauf laufen (die Schaltfläche **Bearbeiten** in seiner Zeile).

Dem Agenten werden die Rollen, die Beschreibungen und die Befehle jedes Modells mitgeteilt, und er startet einen Unteragenten auf einem davon mit dem `profile` von `spawn_agent`; lässt er es weg, ist sein eigenes Modell gemeint. Das Kontrollkästchen **Unteragenten dürfen auf dem Hauptmodell laufen** (standardmäßig eingeschaltet) schaltet diese letzte Möglichkeit ab: Der Agent muss dann ein anderes Modell nennen, und ohne ein solches bekommt er überhaupt keine Werkzeuge für Unteragenten. Ein Unteragent hat die Limits seines eigenen Modells (wie viel er lesen kann und wie lang seine Antwort sein darf), und der Tab **Unteragenten** und die Diagnose zeigen, auf welchem Modell jeder lief.

<a id="one-model-several-agents"></a>

## Ein Modell, mehrere Agenten

Ein lokaler Server hat oft nur einen Slot (eine GPU): Fordert man zwei Antworten gleichzeitig an, werden beide quälend langsam oder laufen in ein Timeout. Die **Verbindungen** des [Modells](inference-providers.md#general-settings) (1, wenn du nicht mehr einstellst) lassen jede Anfrage an das Modell der Reihe nach drankommen, in der Reihenfolge ihres Eintreffens: die Anfragen deiner Agenten, der Agenten anderer Nutzer und dein eigenes Schreiben im Geschichtsfenster. Ein Lauf, der wartet, bleibt *Läuft*, und ein **Pausieren** oder **Stopp** beendet das Warten sofort. Zwischen zwei Antworten des Modells hält ein Agent keine Verbindung, sodass deine Generierung dazwischenpassen kann.
<a id="when-you-are-not-there"></a>

## Wenn du nicht da bist

Ein Agent, der dich braucht, fertig wird oder fehlschlägt, meldet das den geöffneten Bildschirmen der Anwendung (das Abzeichen am Tab, ein Hinweis). Ist kein Bildschirm von dir geöffnet, kann er auch eine kurze Nachricht an eine Adresse senden, die du in den [Einstellungen](account.md) angibst, wenn ein Administrator dir die [Berechtigung *Benachrichtigungen*](administration/permissions.md) gegeben hat (Administratoren haben sie) („Nachricht an eine URL, wenn ein Agent dich braucht“): dein **ntfy**-Topic (die ntfy-App auf dem Handy zeigt es sofort an), eine **Gotify**-Nachrichten-URL oder ein **Discord**-Webhook; wähle das **Format**, das der Dienst verlangt. **Testnachricht senden** probiert es mit dem aus, was in den Feldern steht. Die Nachricht nennt den Agenten und sagt, was er will („wartet auf dich“, „fertig“, „bittet um die Genehmigung des Befehls ...“, „fehlgeschlagen“, „wurde pausiert: Grund“), und zwar in deiner Sprache. **Auch wenn die Anwendung geöffnet ist** sendet sie auf jeden Fall.

Der Server ruft die Adresse auf, deshalb kann ein Administrator das für alle ausschalten (Admin, *Agenten*), und es werden nur Adressen im Internet aufgerufen, es sei denn, der Administrator hat in deiner Berechtigung auch **Adressen auf diesem Rechner und in privaten Netzwerken erlauben** angehakt: Frag danach, wenn du ein ntfy oder Gotify auf demselben Rechner oder in deinem eigenen Netzwerk nutzen willst. Die Testnachricht sagt, wenn die Adresse abgelehnt wird. Behandle die Adresse wie ein Passwort, wenn sie ein Geheimnis enthält: Jeder, der sie kennt, kann lesen, was gesendet wird. Der Server schreibt sie nie in sein Protokoll, Weiterleitungen werden nicht verfolgt, und aufgerufen werden nur `http` und `https`.

<a id="asking-you"></a>

## Dich fragen

Wenn der Agent dich braucht, wirst du darüber informiert, wo auch immer du in der App bist:

- eine **Zahl am Tab Agenten** zählt die Agenten, die auf dich warten, und die Schaltfläche **Konsole** eines solchen Agenten ist hervorgehoben;
- ein **Hinweis** erscheint mit einer Schaltfläche **Öffnen**, die die Konsole dieses Agenten öffnet.

Der Agent braucht dich, wenn er *dich etwas fragt oder auf deine nächste Nachricht wartet*, dich bittet, einen **Befehl zu genehmigen**, *fertig ist*, *fehlgeschlagen ist* oder
*von selbst pausiert wurde* (ein Limit ist erreicht, das Modell ließ sich nicht abfragen, der Server wurde neu gestartet). Eine Pause, um die du gebeten hast, zählt nicht.

Agenten arbeiten, während du weg bist, deshalb hängt das nicht davon ab, ob die App geöffnet ist: Die Zahl ist da, wenn du dich wieder anmeldest, und jedes Browserfenster, das du geöffnet hast, bekommt den Hinweis. Öffnest du die Konsole des Agenten, verschwindet er (die anderen Fenster werden aktualisiert).

Ist der Agent auf **Erst fragen** eingestellt und will einen Befehl ausführen, der Daten ändert oder löscht, hält der Lauf in *Wartet auf Zustimmung* an, und ein Fenster
erscheint über der Konsole mit dem Befehl und seinen Argumenten. **Genehmigen** lässt ihn laufen, **Ablehnen** teilt dem Agenten mit, dass du es verweigert hast, und er macht weiter.
Den Lauf zu pausieren oder zu stoppen (oder den Server zu stoppen) gilt nicht als Ablehnung: Der Agent erfährt nichts, und wenn du **Fortsetzen** wählst, erscheint das Fenster erneut für denselben Befehl. Der Befehl wirkt weiterhin nur auf der [Kopie](#the-working-copy) des Buches. Ist die Konsole
geschlossen, ist das Fenster da, sobald du sie öffnest.

![Das Fenster, das um die Genehmigung eines Befehls bittet](../images/agent-approval.png)

<a id="when-the-server-stops"></a>

## Wenn der Server stoppt

Beim Stoppen des Servers werden zuerst die laufenden Läufe pausiert, so wie bei **Jetzt pausieren** (der Server bekommt dafür ein paar Sekunden): Die Anfrage und der Aufruf, die gerade laufen, werden aufgegeben, der Lauf ist *Pausiert* mit dem Grund „The server was stopped“, und mit **Fortsetzen** geht es weiter. Wird der Server stattdessen abgebrochen oder stürzt er ab, pausiert der nächste Start die Läufe, die er als arbeitend vorfindet („Interrupted by a restart of the server“). Alles, was der Lauf getan hat, bleibt erhalten: die gespeicherten Runden, die Kopie, der Arbeitsbereich sowie die Nachrichten und Befehle, die du in die Warteschlange gestellt hattest. Verloren geht die Runde, die nicht abgeschlossen war. Beim Fortsetzen wird der Aufruf, in dem der Lauf war, so behandelt:

- Ein Aufruf, der **noch nicht begonnen hatte** (er wartete auf deine Genehmigung oder darauf, nach einem anderen Aufruf an die Reihe zu kommen), wird erneut ausgeführt, sodass ein Befehl, der deine Genehmigung braucht, dich noch einmal fragt. Ein Aufruf, der nur liest, wird ebenfalls erneut ausgeführt.
- Ein Aufruf, der **schon begonnen hatte, etwas zu ändern**, ist möglicherweise nur teilweise ausgeführt: Dem Agenten wird gesagt, dass sein Ergebnis unbekannt ist, und er prüft es mit einem Lese-Werkzeug, bevor er ihn wiederholt; die Aufrufe danach werden als nicht ausgeführt markiert.
- Ein Befehl von dir, der lief, als der Server stoppte, wird fortgesetzt, wenn der Lauf fortgesetzt wird. `/compact` und `/clear-workspace` werden erneut ausgeführt; jeder andere Befehl, der begonnen hatte, wird **nicht** erneut ausgeführt (er ist vielleicht nur teilweise erledigt): Dem Agenten wird das gesagt, und er prüft es. Die Nachrichten und Befehle, die danach kamen, werden wie gewohnt zugestellt.
- Der Plan des Agenten und die Ergebnisse seiner Befehle (`list_command_results`, `@result`) bleiben ebenfalls erhalten, sodass der Agent sie nach dem Neustart hat.
- Die Aufrufe eines Sub-Agenten, die in der Schwebe waren, werden wie die des Agenten behandelt: Die, die nicht begonnen hatten, werden ausgeführt, der, der begonnen hatte, wird ihm als „outcome unknown“ gemeldet, und ein Sub-Agent, der auf deine Genehmigung wartete, fragt erneut.
- Wird der Server **abgebrochen** (`kill -9`, ein Stromausfall), während ein Befehl läuft, stirbt der Befehl mit ihm; was er getan hat, ist wie oben beschrieben.

<a id="the-working-copy"></a>

## Die Arbeitskopie

Jeder Lauf arbeitet auf einer **Kopie deines Buches** und seiner Lorebooks, die die App beim Start des Laufs anlegt: die Nachrichten, Zusammenfassungen, Tags und Einstellungen
so, wie sie in diesem Moment sind, und das Lorebook mit seinen Unter-Lorebooks. Die Kopie ist versteckt: Sie steht nicht in den Listen der Bücher und Lorebooks. Was auch immer der
Agent tut, tut er an der Kopie; dein Buch bleibt, wie es war.

Ist bei dem Agenten **Das Buch mit dem Modell des Agenten schreiben** eingeschaltet (die Voreinstellung), bekommt die Kopie außerdem das **Modell des Agenten** (die KI und das Protokoll seines Haupt-Modellprofils) anstelle der KI und des Protokolls deines Buches, jedes Mal wenn der Lauf startet oder
fortgesetzt wird. So verwenden die Befehle, die mit einem Modell schreiben (`/next`, `/swipe`, `/regenerate`, `/redraft-part`, `/generate-annotation`, die Zusammenfassungen), und die Modell-Befehle von Erweiterungen (der Lore Generator, der Arc Outline) das Modell des Agenten, auch wenn dein Buch auf ein anderes oder auf keines eingestellt ist;
ein im Aufruf genanntes `profile` gilt weiterhin vorrangig. Bei ausgeschalteter Einstellung verwenden sie das Modell des Buches. Das ist keine Änderung an deinem Buch: Die Durchsicht listet sie nicht auf, und das Übernehmen des Ergebnisses lässt die KI und das Protokoll deines Buches, wie sie sind.

Die Kopie wird in den [Ordner](books/folders.md) deines Buches gelegt, sodass der Agent mit den Einstellungen schreibt, die die Ordner festlegen (Sprache,
Vorlagen, Erzählperspektive, Zeitform, Stil und die Prompts), wie es das Buch tut. Die Kopie ist kein Inhalt des Ordners: Sie wird dort nicht
mitgezählt, und die Arbeit an ihr ändert nicht das *Last modified* des Ordners. Die Kopie folgt dem Buch, wenn du es verschiebst, während der Lauf pausiert ist.
Das Übernehmen des Ergebnisses verschiebt dein Buch nie.

Ein pausierter Lauf behält seine Kopie und arbeitet wieder an ihr, wenn du ihn fortsetzt. Ein Lauf, der *Fertig* ist oder den du gestoppt und behalten hast, behält sie, bis du
[sein Ergebnis übernimmst oder verwirfst](#reviewing-the-result). Ist der Lauf *Fehlgeschlagen*, verwirfst du sein Ergebnis oder werden seine Änderungen übernommen, wird die Kopie endgültig gelöscht, und der nächste Lauf
legt eine neue aus dem Buch an, wie es dann ist.
<a id="resuming-a-run"></a>

## Einen Lauf fortsetzen

Ein pausierter oder beibehaltener Lauf hält die Sperre auf dein Buch nicht, du kannst das Buch also in der Zwischenzeit bearbeiten. Wenn du den Lauf mit **Fortsetzen** wieder aufnimmst, holt seine Arbeitskopie nach, was du getan hast:

- Was du geändert hast und der Agent nicht (ein Teil, ein Lorebook-Eintrag, eine Einstellung, ein Tag ...), kommt in die Kopie. Ein Teil, den du hinzugefügt hast, kommt ebenfalls hinein, und der Agent kann darauf aufbauen; was du gelöscht hast, wird aus der Kopie gelöscht.
- Was du und der Agent beide zu unterschiedlichen Texten geändert habt, **bleibt so, wie der Agent es hat**: Nichts von dem, was der Agent getan hat, geht verloren. Das ist ein [Konflikt](#reviewing-the-result), den du beim Prüfen des Ergebnisses auflöst, mit beiden Texten vor dir.
- Was du geändert und der Agent gelöscht hat, bleibt gelöscht, und was du gelöscht und der Agent geändert hat, bleibt in der Kopie; die Prüfung zeigt beides.

Du musst nichts anklicken: Der Abgleich ist Teil des Fortsetzens und dauert einen Moment (einige Sekunden, wenn du hunderte Elemente geändert hast). Der Zustand der Kopie davor wird als automatischer [Checkpoint](#checkpoints) gespeichert. Der Agent erfährt, was passiert ist, unter den Namen, unter denen er die Elemente kennt, in einer Nachricht, wenn er weitermacht („While the run was paused the user changed the book ...“), und kann mit `get_sync_report` erneut nachfragen.

**Ein Konflikt verschwindet nicht von selbst.** Jedes Fortsetzen vergleicht die Kopie erneut mit dem Buch. Deshalb wird ein Konflikt bei jedem Fortsetzen erneut gemeldet, und der Agent erfährt jedes Mal erneut davon, bis du ihn auflöst: indem du deine Seite des Buchs änderst (auf den Text des Agenten oder zurück auf den früheren Stand) oder in der Prüfung.

**Eine Notiz beim Fortsetzen.** **Fortsetzen** öffnet ein kleines Fenster mit dem Feld *Notiz für den Agenten (optional)*. Was du dort schreibst, liest der Agent als Erstes, wenn er weitermacht, nach dem Bericht über die Änderungen, die du am Buch vorgenommen hast. Sie ist für einen Richtungswechsel gedacht („Lass das Lorebook in Ruhe“, „Beginne mit Kapitel 3“) und funktioniert, anders als eine Nachricht an eine Unterhaltung, bei jedem Lauf, auch bei einem, der nicht auf deine Nachrichten wartet. Lass das Feld leer, um wie bisher fortzusetzen.

![Einen Lauf mit einer Notiz fortsetzen](../images/agent-resume.png)

<a id="reviewing-the-result"></a>

## Das Ergebnis prüfen

Wenn ein Lauf *Erledigt* ist (oder du ihn mit **Stoppen und das Ergebnis behalten** angehalten hast), haben die Agentenzeile und die Konsole eine Schaltfläche **Änderungen prüfen**. Sie öffnet ein Fenster mit allem, was der Agent geändert hat, verglichen mit deinem Buch **so, wie es jetzt ist**, je eine Zeile pro Änderung. Wenn der Agent Befunde gemeldet hat, stehen sie über den Änderungen (**Findings (3)**), sodass eine Prüfung, die nichts geändert hat, trotzdem etwas vorzuweisen hat:

![Das Ergebnis eines Laufs prüfen](../images/agent-review.png)

- **Book:** sein Name, seine Beschreibung, Sprache, Erzählperspektive, Zeitform, sein Stil, die Vorlagen, die Anzahl der aufbewahrten Versionen pro Teil, seine Tags und die Daten, die eine Erweiterung im Buch ablegt (eine Handlungsbogen-Gliederung, der Figuren-Tracker).
- **Part:** ein Teil, dessen Text, Anweisungen, Szenenbeschreibung, Perspektivfigur, anwesende Figuren oder Zusammenfassung der Agent geändert hat, ein Teil, den er geschrieben hat, ein Teil, den er gelöscht hat. Die Variablen, die eine Generierung bei einem Teil ablegt (und die Daten von Erweiterungen), werden mit dem Teil übernommen, als Feld **Daten**.
- **Lorebook** und **Entry:** ein Lorebook oder ein Eintrag, den der Agent angelegt, geändert (auch verschoben, umbenannt oder mit anderen Tags oder anderen Unterbüchern) oder gelöscht hat.
- **Annotation:** eine [Notiz](books/annotations.md#annotations-and-agents) zu einer Textstelle in einem Teil, die der Agent angelegt, geändert (die Notiz, der Typ, der Status) oder gelöscht hat.

Hake die gewünschten Zeilen an und klicke dann auf **Die gewählten Änderungen anwenden**. Die Schaltflächen über der Liste haken **alle** an, **keine**, **nur neue Teile** (den neuen Zweig, den der Agent geschrieben hat, sonst nichts), **nur Annotationen** oder alles **ohne Konflikte**. Eine Zeile, die eine andere braucht (ein neuer Teil braucht den Teil, auf den er folgt, wenn dieser ebenfalls neu ist), zieht diese beim Anhaken mit und verliert ihre Nachfolger, wenn du den Haken entfernst. Klicke auf eine Zeile, um sie rechts zu sehen: den Text deines Buchs jetzt und den Text, der geschrieben wird, **den du vor dem Anwenden bearbeiten kannst**. Wenn du nichts schreibst, wird der Text des Agenten angewendet.

Dein Buch kann sich seit dem Start des Laufs geändert haben (du kannst es bearbeiten, sobald der Lauf nicht arbeitet). Was nur du geändert hast, steht nicht in der Liste und bleibt. Was ihr beide zu demselben geändert habt, ist keine Änderung. Was ihr beide zu **unterschiedlichen** Texten geändert habt, ist ein **Konflikt**: Er beginnt ohne Haken, und wenn du ihn anhakst, ersetzt der Text, den du rechts siehst, den Text des Buchs. **Die Version des Buchs verwenden** setzt den Text des Buchs in das Feld (die Zeile ändert dann für dieses Feld nichts), **Die Version des Agenten verwenden** setzt den des Agenten wieder ein; oder schreibe das Ergebnis selbst. Eine Zeile, die nicht übernommen werden kann (der Teil, auf den sie folgt, oder das Lorebook, in dem sie liegt, wurde aus deinem Buch gelöscht), sagt das und kann nicht angehakt werden.

![Ein Konflikt in der Prüfung](../images/agent-review-conflict.png)

Unter den Texten zeigt **Unterschiede**, was sich **Wort für Wort** ändert: was jetzt nur im Buch steht, rot durchgestrichen, was nur im anzuwendenden Text steht, grün (es folgt dem, was du in das Feld schreibst). Bei einem Konflikt zeigt es außerdem, was der Agent und was du seit dem Start des Laufs geändert habt, jeweils vom Buch, wie es damals war, sodass du siehst, wer was getan hat. Eine Zeile, in der der Agent mehr als eine Sache geändert hat (ein Teil, dessen Text und Szenenbeschreibung sich geändert haben, ein Eintrag mit neuem Inhalt und neuer Notiz), hat neben jeder Änderung ein Kästchen **Diese Änderung übernehmen**: Entferne bei einer den Haken, um die Zeile ohne sie anzuwenden; das Buch behält dann seinen eigenen Wert dieses Feldes. Die Position eines Teils in der Geschichte gehört zum Teil und hat kein Kästchen, und was der Agent angelegt oder gelöscht hat, wird als Ganzes übernommen oder gelassen. **In der Kopie anzeigen** (bei einer Zeile, die der Agent angelegt oder geändert hat) öffnet die [Kopie des Buchs](#the-copy-of-the-book) an diesem Teil oder Eintrag, um ihn an seiner Stelle zu lesen.

![Die Unterschiede eines Konflikts, Wort für Wort](../images/agent-review-differences.png)
<a id="data-that-extensions-keep-json"></a>

### Daten, die Erweiterungen speichern (JSON)

Erweiterungen speichern ihre eigenen Daten in einem Buch, in dessen Teilen, Lorebooks und Einträgen (eine Handlungsbogen-Gliederung, der Figuren-Tracker, die Variablen einer Generierung). Es handelt sich um JSON, und die Prüfung zeigt es **formatiert** an, mit der Zeile
**JSON-Daten zusammenführen** neben dem Text, der angewendet wird. Die Daten werden nicht als Ganzes übernommen: Was nur der Agent geändert hat, wird vom Agenten übernommen, was nur dein Buch geändert hat, bleibt bestehen, und was beide an **verschiedenen
Stellen** geändert haben, wird Stelle für Stelle zusammengesetzt. Ein Konflikt entsteht nur dort, wo beide dieselbe Stelle auf unterschiedliche Werte geändert haben (die Reihenfolge der Schlüssel spielt keine Rolle); bis du entscheidest, wird dort die Version des Agenten verwendet.

**JSON-Daten zusammenführen** öffnet ein Fenster, in dem die Daten der drei Versionen als Baum übereinandergelegt sind: *Beim Start des Laufs*, *Jetzt im Buch*, der *Agent* und das *Ergebnis* in je einer Spalte, mit einer Markierung dafür, was sich geändert hat
und wo (der Agent, das Buch, beide, ein Konflikt). Es werden nur die Stellen angezeigt, die sich geändert haben (entferne das Häkchen bei **Nur das Geänderte**, um alle zu sehen); eine Stelle wird erst geöffnet, wenn du sie öffnest, deshalb ist ein großes Dokument kein Problem.

![Die Daten einer Erweiterung übereinandergelegt](../images/agent-json-merge.png)

- Wähle eine Stelle aus und übernimm ihre Daten aus einer Version (**Die Version des Agenten verwenden**, **Die Version des Buchs verwenden**, **Die vom Start des Laufs verwenden**), wähle **Weglassen** (der Schlüssel oder das Element ist nicht im Ergebnis enthalten) oder **Put together from
  inside** (die Stellen darin entscheiden, jede für sich). Ein Schlüssel oder ein Element, das nur eine Version hat, wird ins Ergebnis kopiert, indem du es aus dieser Version übernimmst. Wenn du ein ganzes Objekt oder eine ganze Liste aus einer Version übernimmst, setzt das deine Auswahl darin außer Kraft, aber nicht endgültig: Setze es erneut aus dem Inneren zusammen, und deine Auswahl ist wieder da.
- Die Elemente einer **Liste** haben keine Namen, daher werden sie danach zugeordnet, was sie sind: zuerst dieselben Daten, dann dasselbe `uuid`, `id` oder `name`, dann die, die sich am ähnlichsten sehen, und was in gleicher Anzahl und
  gleicher Art übrig bleibt, gilt als geändert. Wenn die Vermutung falsch ist, kannst du ein Element in die Elemente der einzelnen Versionen **Aufteilen** oder es einem anderen Element **Zuordnen zu …**, mit dem das erste keine Version gemeinsam hat.
- **Öffnen** (oder ein Doppelklick) arbeitet mit einer einzelnen Stelle: Der Pfad über dem Baum führt dich wieder nach oben.
- Der Tab **Text** zeigt die Daten der geöffneten Stelle als Text: Die Daten des Agenten kannst du **bearbeiten**, die anderen nur lesen (das Buch, den Start des Laufs, das Ergebnis), und **Den Unterschied zu folgendem anzeigen** markiert Abweichungen Wort
  für Wort. Was du schreibst, wird als JSON geprüft, wenn du zum Baum zurückgehst, änderst, was angezeigt wird, eine andere Stelle öffnest oder das Ergebnis übernimmst; ist es kein gültiges JSON, bleibst du, wo du bist, und erfährst, was falsch ist, und nichts wird
  geändert. Gültiger Text ersetzt die Daten des Agenten an dieser Stelle, und alles darin wird erneut verglichen.
- **Von vorn beginnen** verwirft, was du entschieden und geschrieben hast; **Das Ergebnis übernehmen** gibt das Ergebnis an die Prüfung weiter, wo es der Text ist, der angewendet wird (die Zeile bleibt so, wie du sie verlassen hast, solange die Prüfung geöffnet ist).

Die Prüfung hat für ein solches Feld auch **Die Version des Agenten verwenden** und **Die Version des Buchs verwenden**, um eine der beiden unverändert zu übernehmen, sowie **Von vorn beginnen**, um zu den zusammengesetzten Daten zurückzukehren.

![Die Daten der Handlungsbogen-Gliederung in der Prüfung, mit JSON-Daten zusammenführen](../images/agent-review-json.png)

Ein Lorebook, das andere Bücher verwenden, ist als **Geteilt** markiert: Die Änderung geht in das Lorebook selbst ein, sodass die anderen Bücher sie ebenfalls erhalten. Das Häkchen ist zunächst nicht gesetzt.

Das Anwenden geschieht **direkt im** Buch: Die Teile behalten ihre Adressen, andere Bücher behalten ihre Verknüpfungen zu einem Lorebook, und was der Agent gelöscht hat, landet im Papierkorb. Zuvor wird eine **Sicherung des Buchs im bisherigen Zustand** angelegt
(sie befindet sich bei den Sicherungen des Buchs, mit seinen Lorebooks), und die Änderungen werden alle zusammen oder gar nicht vorgenommen. **Den Zweig anzeigen, auf dem der Agent geendet hat** schaltet das Buch außerdem auf den Zweig um, auf dem der Agent war, wenn er
unter dem ist, was du angewendet hast. Die Zusammenfassungen bearbeiteter Teile gelten als veraltet, wie nach einer Bearbeitung von Hand; die eigenen Zusammenfassungen des Agenten werden unverändert übernommen.

Sobald die Änderungen angewendet sind, hat der Lauf den Status *Angewendet*, und seine Kopie und seine Kontrollpunkte werden gelöscht. **Das Ergebnis verwerfen** wirft die Kopie weg und lässt das Buch, wie es ist. Solange du keines von beidem tust, hat der Agent einen unfertigen Lauf und
kann keinen weiteren starten.

<a id="the-copy-of-the-book"></a>

### Die Kopie des Buchs

Der Tab **Buchkopie** zeigt das Buch, an dem der Agent arbeitet, zum Lesen: die **Geschichte**, jeweils einen Zweig (wähle den Zweig oben aus; jeder Teil mit seiner Nummer, dem Swipe, der er unter den anderen nach demselben Teil ist, seinen Wörtern, der Szenerie,
der Erzählperspektive und, eingeklappt, seinen Anweisungen und seiner Zusammenfassung) und die **Lorebooks** mit ihren Einträgen (wähle einen aus, um seinen Inhalt, seine Notiz, seine Tags und seine Einstellungen zu sehen). Es ist kein Fenster auf dein Buch: Nichts darin lässt sich ändern, von der Kopie wird keine Sicherung
angelegt, und keine Erweiterung sieht ein geöffnetes Buch. Sie wird gelesen, wenn du den Tab öffnest und wenn du auf **Aktualisieren** drückst, auch während der Agent arbeitet, sodass sie zeigt, was der Agent bisher geschrieben hat. Sie ist vorhanden, solange der Lauf seine Kopie hat
(nicht mehr, nachdem das Ergebnis angewendet oder verworfen wurde).

![Der Tab Buchkopie](../images/agent-book-copy.png)

<a id="diagnostics"></a>

### Diagnose

Der Tab **Diagnose** zählt anhand des Protokolls, was der Lauf getan hat, um herauszufinden, was ein Agent von seinen Werkzeugen und seinem Prompt braucht. Er funktioniert für jeden Lauf, auch für einen alten (wähle ihn zuerst unter **Läufe** aus), und wird erstellt, wenn du den Tab öffnest und wenn du auf **Aktualisieren** drückst.

![Der Tab Diagnose](../images/agent-diagnostics.png)

- **Übersicht**: Runden und Aufrufe, wie viele Aufrufe fehlgeschlagen sind, die Zeit des Modells, der Aufrufe und der Pausen (eine Lücke von 30 Minuten oder mehr zwischen zwei Schritten gilt als Pause, nicht als Arbeit), der Kontext auf dem Höhepunkt und am Ende, die Tokens, Verdichtungen, deine Nachrichten und die Hinweise, die der Runner dem Agenten gegeben hat (ein unlesbarer Aufruf, zu viele Aufrufe, ein voller Kontext).
- **Tools**: für jedes Tool die Aufrufe, die Fehler, die Ergebnisse, die abgeschnitten wurden, wie oft es der einzige Aufruf einer Runde war, die Zeichen, die der Agent geschrieben hat, wie viele Aufrufe einen Text als `@file:` oder `@result` übergeben haben, wie viele einen langen Text (300 Zeichen oder mehr) ausgeschrieben haben und wie viele davon ihn aus einem Ergebnis kopiert haben, das der Agent gerade erhalten hatte, die Tokens seiner Ergebnisse (ungefähr, aus den Zeichen), der Anteil an allen Ergebnissen, das längste Ergebnis und die Zeit.
- **Was die Anfragen gemeldet haben**: wird aufgezeichnet, während der Lauf arbeitet, daher nur für Läufe, die nach der Einführung dieser Funktion gemacht wurden (ein älterer Lauf meldet, dass er keine hat): wie lange die Anfragen auf das erste Wort gewartet haben (der Server liest den Prompt, eine kurze Zeit bedeutet also, dass sein Cache warm war), wie lange das Schreiben der Antworten gedauert hat und wie viele Tokens pro Sekunde, wie viel vom Prompt der Server nicht erneut gelesen hat (der Cache; llama.cpp und OpenAI melden ihn), wie viel von den Antworten Reasoning war, warum die Antworten endeten (`length` bedeutet, dass das Limit einer Antwort sie abgeschnitten hat), die Aufrufe, die das Modell geschrieben hat und die nicht ausgeführt wurden (Wiederholungen, die Limits, die Batch-Richtlinien), die Zeit, die die Anfragen auf einen Platz gewartet haben, die geschriebenen Zusammenfassungen und was sie gekostet haben, und dasselbe für jeden Block von 25 Runden.
- **Was das Modell geschrieben hat**: die Zeichen der Argumente, des Textes neben den Aufrufen und des Reasonings, insgesamt und für jeden Block von 25 Runden mit der Zeit des Modells, um zu sehen, wohin seine Ausgabe geht und ob es irgendwann aufgehört hat, `@file` zu verwenden. **Längste Argumente** zeigt den Anfang der größten Aufrufe, mit dem Pfad eines Datei-Tools.
- **Durch ein Muster verlorene Runden**: dasselbe Tool, Runde für Runde aufgerufen (dreimal oder öfter), markiert, wenn direkt davor eine Suche stattfand; und die Aufrufe, die mit denselben Argumenten erneut gemacht wurden. Sie zeigen, wo ein Tool, das viele Elemente aufnimmt, oder mehr Aufrufe in einer Antwort Runden sparen würden.
- **Fehler** mit den Argumenten des ersten Aufrufs, der jede Meldung erhalten hat (um zu sehen, was das Modell gesendet hat, als ein Aufruf fehlschlug), die **größten Ergebnisse**, die **langsamsten Runden**, die **Verdichtungen** und die **Sub-Agenten** mit den Tools, die jeder aufgerufen hat.

**Herunterladen** gibt den Bericht als Markdown, **JSON herunterladen** als JSON, **Kopieren** legt das Markdown in die Zwischenablage. Die Zeiten sind die Abstände zwischen den gespeicherten Zeilen, sie sind also ungefähr: Die Zeit einer Antwort schließt das Warten auf einen freien Platz beim Modell ein.
<a id="the-context"></a>

### Der Kontext

Der Tab **Kontext** zeigt, was das Modell bei seiner **nächsten Anfrage** liest, in seine Bestandteile zerlegt, damit du sehen kannst, wohin die Tokens gehen, und einen Agenten untersuchen kannst, der sich seltsam verhält. Die Ansicht wird erstellt, wenn du den Tab öffnest und wenn du auf **Aktualisieren** klickst (nicht, während der Lauf arbeitet: Es werden die Tokens jedes Teils gezählt).

- Drei Diagramme: die **Arten der Teile** im Verhältnis zum Limit des Kontexts (der Prompt des Agenten, deine Anweisungen, die Hinweise des Runners, die Tool-Definitionen, die Zusammenfassung einer Verdichtung, deine Nachrichten, die Antworten des Agenten, die Ergebnisse seiner Aufrufe und der freie Platz), **jeder Teil in der Reihenfolge, in der er gesendet wird** (ein Balken für jeden, in der Farbe seiner Art: Ein Tool mit riesiger Beschreibung oder ein Ergebnis, das den Kontext füllt, fällt sofort auf) und der **Kontext bei jeder Antwort des Modells**: ein gestapelter Balken dessen, woraus er bestand (dieselben Arten, geschätzt), die Größe, die das Modell **gemeldet** hat, als Linie und das Limit als gestrichelte Linie. Liegt die Linie über den Balken, hat das Modell mehr gezählt als geschätzt (Bilder, das Format des Anbieters); ein Balken, der abfällt, ist eine Verdichtung oder ein Zurückspulen.
- Eine **Tabelle der Teile** mit Art, Name, Tokens und Anteil am Kontext. Wähle eine Zeile, um **genau den Text zu lesen, der dem Modell gesendet wird**, und zwar für diesen Teil: einen Abschnitt der Systemnachricht, die Beschreibung und die Parameter eines Tools, eine Nachricht, die Argumente eines Aufrufs oder das Ergebnis eines Aufrufs.
- **Herunterladen** gibt den gesamten Kontext als eine Markdown-Datei aus (die Systemnachricht mit ihren Abschnitten, jedes Tool mit Beschreibung und Schema, die Unterhaltung Nachricht für Nachricht, jeder Text in einem Code-Block), **Kopieren** legt denselben Text in die Zwischenablage.

![Der Tab Kontext](../images/agent-context.png)

Die Größen der Teile sind Schätzungen; die Zahl, die das Modell gemeldet hat, ist die tatsächliche (die Anfrage und ihre Antwort). Im Diagramm der Antworten sind der Prompt, die Anweisungen und die Tools so, wie sie jetzt sind (eine ältere Antwort kann andere gehabt haben, wenn du sie geändert hast), die Unterhaltung ist so, wie sie damals war: Eine Zusammenfassung hat ersetzt, was vor ihr lag, und was ein Zurückspulen übersprungen hat, fehlt in den Antworten danach (eine Verdichtung, die selbst zurückgespult wurde, kommt nicht wieder, die Balken danach sind etwas zu klein). Die Systemnachricht und die Tools sind diejenigen, die die nächste Anfrage verwenden würde, sodass sich eine Änderung des Prompts, der Anweisungen oder der erlaubten Befehle sofort zeigt. Die Nachrichten sind das Transkript, wie es gespeichert ist, ohne das, was ein Fortsetzen hinzufügt (ein „Mach weiter", die Antworten auf Aufrufe, die eine Unterbrechung offen gelassen hat). Das Reasoning gehört nicht zum Kontext (das Modell bekommt es nicht zurückgeschickt) und Bilder erscheinen als ihre Dateinamen. Was eine Verdichtung ersetzt hat, ist ebenfalls nicht im Kontext; der Tab **Lauf** und der Download **Läufe** haben es noch.

## Checkpoints

Ein **Checkpoint** ist ein Wiederherstellungspunkt der Arbeitskopie des Laufs (die Teile, Zusammenfassungen, Lorebooks und die Daten der Erweiterungen, mit den Handles, die der Agent bekommen hat) und des
Arbeitsbereichs des Agenten, damit eine Arbeit, die schiefgegangen ist, rückgängig gemacht werden kann: Der Agent geht mit `checkpoint_restore` zurück, oder du tust es im Tab **Checkpoints** der Konsole. Wer sie erstellt:

- **Start des Laufs**, erstellt, wenn der Lauf beginnt. Er wird nie überschrieben.
- **Automatisch**, erstellt vom Lauf vor einer Runde, in der der Agent etwas aufruft, das das Buch oder den Arbeitsbereich ändern kann (ein Befehl, der nicht bloß liest, oder ein Datei-Tool, das schreibt), und nur, wenn sich seit dem letzten Checkpoint etwas
  geändert hat. Die letzten fünf werden behalten; der älteste verschwindet, wenn ein neuer erstellt wird.
- **Absichtlich erstellt**, vom Agenten mit `checkpoint` (ihm wird gesagt, vor einem riskanten Schritt einen zu erstellen) oder von dir mit **Einen Checkpoint speichern**. Sie bleiben, bis sie gelöscht werden.

![Der Tab Checkpoints](../images/agent-checkpoints.png)

Alle Checkpoints eines Laufs teilen sich ein **Kontingent**, das der Administrator in der [Berechtigung](administration/permissions.md#settings-of-a-permission) festlegt (100 MB, wenn es leer ist). Ein Teil davon ist für die automatischen reserviert, damit der
Agent nicht alles aufbrauchen kann; ein absichtlich erstellter Checkpoint, der nicht hineinpasst, wird **abgelehnt**, es wird nichts hinter dem Rücken dessen gelöscht, der ihn angefordert hat. Der Agent bekommt dann die Liste und löscht, was er nicht braucht
(nicht den Checkpoint des Starts und nicht den neuesten); du kannst im Tab jeden löschen. Jeder ist ein Archiv (ein ZIP mit dem Buch als JSON, den Paaren und den Dateien des Arbeitsbereichs), das du **herunterladen** kannst.

**Wiederherstellen** erstellt die Arbeitskopie aus dem Checkpoint neu: Es ist eine neue Kopie, die alte wird gelöscht, der Arbeitsbereich ist der gespeicherte (Dateien, die danach geschrieben wurden, sind weg) und die Handles des Agenten für die Elemente,
die dort waren, funktionieren weiter. Der Zustand davor wird zuerst als automatischer Checkpoint gespeichert, wenn Platz ist, sodass ein Wiederherstellen zurückgenommen werden kann. Ein Wiederherstellen dauert etwa so lang wie der Start eines Laufs (eine halbe Minute bei einem Buch
mit zweitausend Teilen). Du kannst wiederherstellen, solange der Agent nicht arbeitet; der Agent stellt sich zwischen zwei Runden selbst wieder her und erfährt, was zurückgekommen ist. Die Checkpoints verschwinden, wenn der Lauf seine Kopie freigibt.

**Zurückspulen** ist ein Wiederherstellen, das auch die *Unterhaltung* zurücksetzt. Ein Wiederherstellen allein lässt den Agenten sich an Arbeit erinnern, die nicht mehr im Buch ist; ein Lauf, den du in eine andere Richtung schicken willst, braucht also ein Zurückspulen: Die Arbeitskopie und der Arbeitsbereich gehen zum Checkpoint zurück, die Nachrichten nach der Stelle, an der der Checkpoint erstellt wurde, werden im Transkript ausgegraut (du kannst sie weiterhin lesen, und der Export enthält sie) und der Agent liest sie nicht mehr, und ein Hinweis sagt dem Agenten, was geschehen ist, damit er die Arbeit erneut macht, falls sie noch gebraucht wird. Der Lauf muss pausiert oder gestoppt sein (pausiere zuerst einen Agenten, der auf dich wartet); danach klickst du auf **Fortsetzen**, und er macht beim Hinweis weiter. Auf einen Checkpoint kann nur zurückgespult werden, solange seine Stelle in der Unterhaltung noch ein Teil von ihr ist: Nach einem Zurückspulen auf einen früheren Checkpoint können die späteren (der Unterhaltung, die rückgängig gemacht wurde) nur wiederhergestellt werden. Ein Checkpoint, der vor der Einführung des Zurückspulens erstellt wurde, kennt seine Stelle nicht und kann nur wiederhergestellt werden. Was eine Verdichtung nach dem Checkpoint getan hat, wird mit dem Zurückspulen rückgängig gemacht; der Agent liest die Nachrichten, die die Verdichtung ersetzt hatte, wieder.

**Zu einer Nachricht zurückgehen.** Du musst keinen Checkpoint auswählen: Unter jeder Nachricht, die du an den Agenten geschrieben hast, steht im Transkript des Tabs **Lauf** eine Schaltfläche **Zurückspulen**. Sie setzt die Unterhaltung auf den Stand vor dieser Nachricht zurück: Der Agent vergisst die Nachricht und alles danach, und die Arbeitskopie und der Arbeitsbereich gehen zum neuesten Checkpoint zurück, der vor ihr erstellt wurde (der Runner erstellt vor jeder Runde, die etwas ändert, einen, daher passt das meist genau an der Nachricht). Der Zustand eines Laufs ist nur an seinen Checkpoints bekannt; ist der nächstliegende älter als die Nachricht, werden die Nachrichten zwischen diesem Checkpoint und deiner ebenfalls vergessen; die Bestätigung nennt, um welchen Checkpoint es sich handelt und wie viele Nachrichten wegfallen. Die vergessenen Nachrichten bleiben ausgegraut im Transkript. Die Schaltfläche funktioniert, während der Agent auf dich wartet (er wird dafür pausiert), pausiert ist oder gestoppt und behalten wurde; während der Agent arbeitet, ist sie deaktiviert. Danach klickst du auf **Fortsetzen**, und der Lauf macht beim Hinweis weiter.
<a id="creating-and-editing-an-agent"></a>

## Einen Agenten erstellen und bearbeiten

**New agent** öffnet dasselbe Fenster wie **Edit**:

![Das Fenster eines neuen Agenten](../images/agent-dialog.png)

| Feld | |
|---|---|
| **Name** | Pflichtfeld. |
| **Aktiviert** | Ein deaktivierter Agent kann nicht gestartet werden; seine bereits vorhandenen Läufe bleiben unberührt. |
| **Buch** | Das Buch, an dem der Agent arbeitet, Pflichtfeld. Es werden nur Bücher angeboten, die noch keinen Agenten haben, und das Buch eines Agenten lässt sich später nicht mehr ändern. Ein [Lorebook-Agent](#lorebook-agents) hat hier stattdessen **Lorebook**, mit denselben Regeln. |
| **Modell**, **Protokolle** | Das Modell und das Protokoll, mit denen der Agent kommuniziert. Entweder beides oder keines; ein Agent ohne diese Angaben kann nicht gestartet werden. |
| **Das Buch mit dem Modell des Agenten schreiben** | Aktiviert (Standard): Die Befehle, die ein Modell haben und etwas schreiben – die nächste Runde, Swipes, Zusammenfassungen und die Befehle von Erweiterungen wie dem Lore Generator und dem Arc Outline –, verwenden das oben gewählte Modell, egal welches Modell dein Buch hat. Deaktiviert: Sie verwenden das Modell deines Buchs (ein Erweiterungsbefehl greift auf dein Standardmodell aus den [Einstellungen](account.md) zurück, wenn das Buch keines hat). So kannst du Modelle mischen: ein starkes, das denkt, und ein günstigeres oder sprachgewandteres, das schreibt. Ein Befehl kann trotzdem ein anderes Modellprofil des Agenten angeben. |
| **Aufrufe in einer Antwort** | Wie viele der Aufrufe, die der Agent in einer Antwort schreibt, ausgeführt werden. *Alle zusammen, Stapelrichtlinien ignorieren*: jeder Aufruf (am schnellsten). *Zusammen, als „Allein“ markierte Befehle für sich* (Standard): Die Aufrufe werden zusammen ausgeführt, aber ein Befehl, dessen Spalte **Stapel** *Allein* anzeigt, weil er ein Modell aufruft, wird in einer eigenen Antwort ausgeführt, und der Agent wird darüber informiert. *Ein Aufruf je Antwort*: Nur der erste Aufruf wird ausgeführt, und der Agent schreibt den nächsten, nachdem er das Ergebnis gelesen hat; langsamer (jeder Aufruf ist eine eigene Runde, mit dem Nachdenken des Modells), aber er kann auf jedes Ergebnis reagieren. Ein **Fehler beendet die Antwort immer**, in jedem Modus: Die Aufrufe nach dem fehlgeschlagenen werden nicht ausgeführt (sie werden mit „nicht ausgeführt, weil ein früherer Aufruf fehlgeschlagen ist“ beantwortet), und der Agent liest zuerst den Fehler. |
| **Das Modell sieht Bilder** | Setze den Haken, wenn das Modell Bilder verarbeiten kann (die API des Modells sagt das nicht, also sagst du es). Der Agent hat dann `view_image`, und du kannst deinen Nachrichten Bilder anhängen; ohne diese Option bekommt er nie ein Bild. |
| **Sprache** | Die Sprache von allem, was der Agent liest: die Beschreibungen seiner Befehle, deren Ergebnisse und Fehler sowie die eingebauten Texte des Laufs (sein Standard-Systemprompt, die Hinweise des Laufs, der Verdichtungsprompt), sofern es sie in dieser Sprache gibt (Englisch, Japanisch, Chinesisch); die [Promptsprache](account.md#prompt-language) deiner Einstellungen gilt nicht für Agenten. Englisch ist der Standard und die sicherste Wahl, weil die Befehle und ihre Parameter unabhängig von der Sprache englisch sind (die Beschreibungen in einer anderen Sprache mischen beides) und Modelle, vor allem kleine, Werkzeuge so zuverlässiger nutzen. Die Liste enthält die in der Anwendung installierten Sprachen (eine Erweiterung kann eine hinzufügen, etwa die chinesische Lokalisierung). Sie hat **nichts mit der Sprache des Buchs zu tun**: Der Agent soll den Text des Buchs in der Sprache des Buchs schreiben, die er mit `get-book-info` lesen kann. Ein Lauf behält die Sprache, mit der er gestartet wurde; eine Änderung gilt für den nächsten Lauf. |
| **Destruktive Befehle** | Was passiert, wenn der Agent einen Befehl verwenden will, der Daten ändert oder entfernt: *Ausführen*, *Erst fragen* (ein [Fenster](#asking-you) bittet dich um Zustimmung) oder *Ablehnen*. |
| **Maximale Runden**, **Token-Budget eines Laufs**, **Context limit** | Optionale Grenzen für einen Lauf. Die Grenze, die dir dein Administrator gesetzt hat, gilt in jedem Fall. |
| **Maximale Anzahl Unteragenten** | Wie viele [Unteragenten](#sub-agents) der Agent gleichzeitig arbeiten lassen kann, 0 bis 10. Leer oder null bedeutet keine. |
| **Modelle für Unteragenten** | Die [Modelle](#models-for-sub-agents), auf denen ein Unteragent laufen kann, und ob er auf dem Hauptmodell laufen darf. |
| **Compact at (% of context)** | Wenn der Kontext des Modells diesen Anteil seiner Grenze überschreitet und der Agent seine Arbeit nicht selbst [verdichtet](#running-a-command-yourself) hat, übernimmt das der Lauf: Der Agent schreibt die Zusammenfassung seiner bisherigen Arbeit, die diese ersetzt. Leer bedeutet 90, null bedeutet nie (der Lauf hält dann an, wenn der Kontext voll ist), sonst 50 bis 99. |
| **Systemprompt** | Was der Agent sein soll. Lässt du das Feld leer, folgt der Agent dem Standard – deinem aus den [Einstellungen](account.md#templates), sonst dem deines Administrators, sonst dem eingebauten –, der grau angezeigt wird. Das Info-Symbol enthält **Standardvorlage einfügen**, womit der Standard eingetragen wird, sodass du eine Kopie davon bearbeiten kannst; leere das Feld wieder, um dem Standard zu folgen. |
| **Verdichtungsprompt** | Was der Agent gefragt wird, wenn du ihn [`/compact`](#running-a-command-yourself): die Zusammenfassung zu schreiben, die seine bisherige Arbeit ersetzt. Leer folgt dem Standard, wie beim Systemprompt, mit demselben Info-Symbol. |
| **Anweisungen (agents.md)** | Deine Anweisungen an den Agenten, die in jedem Lauf zu seinem Prompt hinzugefügt werden. Der Agent kann sie lesen, aber nie ändern. Leer folgt deinem Standard aus den [Einstellungen](account.md#templates), falls du einen hast (er wird grau angezeigt), sonst gibt es keine. Das Info-Symbol enthält **Standardvorlage einfügen**, womit dein Standard eingetragen wird, sodass du eine Kopie davon bearbeiten kannst. Darunter nennt eine Zeile, was der Prompt, die Anweisungen und die angehakten Befehle bei **jeder Anfrage** wiegen, in Token (eine Schätzung, zuzüglich der Werkzeuge für Dateien und für den Lauf und der Hinweise des Runners). |
| **Erlaubte Befehle** | Siehe unten. |

![Die Prompts des Agenten und die Hinweise der Standardvorlage](../images/agent-dialog-prompts.png)

<a id="allowed-commands"></a>

### Erlaubte Befehle

Dem Agenten werden nur die Befehle angeboten, die du ankreuzt. Die Tabelle listet jeden Befehl mit seiner Wirkung auf (*Destruktiv* ändert oder entfernt
Daten, *Nicht destruktiv* liest nur oder fügt hinzu). Das Feld **Auswahl** hakt viele auf einmal an: **Alle**, **Keine** oder **Alle nicht destruktiven**
(der Standard für einen neuen Agenten) oder eine Rolle; wenn du selbst einen Befehl anhakst, wird die Auswahl zu *Benutzerdefiniert*. Das Feld **Befehle suchen** über der Tabelle zeigt nur die Befehle, die alle eingegebenen Wörter enthalten (in beliebiger Reihenfolge, im Namen oder in der Beschreibung); die Auswahl gilt weiterhin für alle Befehle, auch für die ausgeblendeten. Befehle, die eine Erweiterung mitbringt, bleiben erlaubt,
wenn die Erweiterung nicht geladen ist, du siehst sie nur nicht. Die Spalte **Stapel** gibt an, ob der Befehl *Zusammen* mit anderen Aufrufen in einer Antwort verwendet wird oder *Allein* (ein Befehl, der ein Modell aufruft, wie `next`, `swipe`, `regenerate`, `redraft-part`, `generate-annotation` oder die Verdichtung, ist allein; siehe **Aufrufe in einer Antwort** unten). Die Größe aller Spalten lässt sich ändern. Die Spalte **Tokens** zeigt, was die Definition des Befehls (sein Name, seine Beschreibung und seine Parameter) jeder Anfrage des Agenten hinzufügt, und
die Zeile unter den Anweisungen addiert die angehakten: Der ganze Satz umfasst etwa 20 000 Token, daher lässt eine kleinere Auswahl (eine Rolle) mehr Platz im Kontext für die Arbeit.

![Die erlaubten Befehle, mit den Rollen des Felds Auswahl](../images/agent-commands.png)

Die Rollen sind Befehlssätze für eine Aufgabe. Alle können das Buch und die Lorebooks lesen (jeden Befehl, der nur liest, auch die von Erweiterungen), und keine kann Daten entfernen:

| Rolle | Zusätzlich zum Lesen |
|---|---|
| **Auditor** | Nichts: Kontinuitätsprüfungen, Prüfungen von Namen und Begriffen, Berichte. |
| **Lore-Hüter** | Erstellt und aktualisiert Lorebook-Einträge und Lorebooks, deren Tags und Unter-Lorebooks. |
| **Lektor** | Bearbeitet Teile und hängt Text an sie an, setzt ihre Felder, pflegt die Zusammenfassungen (lässt sie auch vom Modell neu schreiben) sowie die Buchinformationen und Tags. |
| **Entwerfer** | Fügt Teile und Verzweigungen hinzu, bearbeitet und hängt an, lässt das Modell die nächste Runde schreiben (`/next`, `/swipe`), pflegt die Zusammenfassungen, erstellt und aktualisiert Lorebook-Einträge für das, was es erfindet. |

Jeder angehakte Befehl fügt seine Definition jeder Anfrage hinzu, daher ist eine Rolle auch der günstigste Weg zu einem kleinen Prompt für ein schwaches Modell.
<a id="on-a-phone"></a>

## Auf dem Smartphone

Das Smartphone-Layout hat die Tabs **Buch-Agenten** und **Lorebook-Agenten** in der Seitenleiste, für Nutzer, die Agenten verwenden dürfen, mit der Anzahl der Agenten, die dich brauchen, neben ihren Namen. Jeder Agent ist eine Karte mit seinem Namen, seinem Zustand und den Schaltflächen der Tabelle (sie werden auf mehrere Zeilen umgebrochen). Die Fenster - die Konsole, die Prüfung, die Einstellungen des Agenten - füllen den Bildschirm, und die Prüfung zeigt die Tabelle über dem Detail des Eintrags. Alles funktioniert wie am Desktop, nur kleiner. Die Konsole ist für den Daumen gestaltet:

![Der Agenten-Tab auf einem Smartphone](../images/phone-agents.png)

![Die Konsole auf einem Smartphone](../images/phone-agent-console.png)

![Der Agenten-Tab auf einem Smartphone](../images/phone-agents.png)

![Die Konsole auf einem Smartphone](../images/phone-agent-console.png)

- **Die Tabs sind Symbole** (Lauf, Läufe, Arbeitsbereich, Checkpoints, Kontext, Buchkopie, Sub-Agenten, Diagnose); der Titel des Fensters nennt den Tab, der gerade geöffnet ist.
- **Pause, Pause now, Resume, Finish und Stop sind Symbolschaltflächen am unteren Rand, und es werden nur die angezeigt, die gerade benutzt werden können**; **Review changes** behält seine Worte, denn darauf wartet ein beendeter Lauf. **Refresh** und **Close** sind Symbole in der Kopfzeile.
- **Das Nachrichtenfeld ist einzeilig**, mit den Symbolen **Senden** und **Bild anhängen** daneben. Die **Befehlszeile** (das Terminal-Symbol) bleibt verborgen, bis du sie öffnest, damit die Tastatur nicht unnötig das Protokoll verdeckt. Die Nachrichten des Protokolls nutzen die ganze Breite.
- **Tabellen sind Listen aus Karten**: Ein Lauf, ein Checkpoint, ein Befehl aus den Einstellungen des Agenten und ein Eintrag der Prüfung zeigen jeweils ihren Namen und Zustand, darunter die Details und darunter ihre Schaltflächen, statt in Spalten. Die Dateien des Arbeitsbereichs zeigen ihre Größe unter dem Namen, und die Werkzeugleiste des Arbeitsbereichs besteht aus Symbolen. Die Kontexttabelle behält Nummer, Name und Tokens; der Typ und der Anteil eines Teils stehen unter dem Text des Teils, den du auswählst.

- **Die obere Leiste zeigt, wer auf dich wartet.** Solange die Seitenleiste geschlossen ist, zählt eine rote Zahl in der oberen Leiste (neben dem Titel des geöffneten Bereichs) die Agenten, die dich brauchen, so wie es die Badges an den Tabs **Buch-Agenten** und **Lorebook-Agenten** in der Seitenleiste tun; tippe darauf, um zum Tab der wartenden Agenten zu gelangen (zuerst die Buch-Agenten). Sie ist ausgeblendet, wenn niemand wartet, solange die Seitenleiste geöffnet ist und in den beiden Tabs selbst.
- **Wische zwischen den Bereichen.** Ein Wisch zur Seite über dem Inhalt wechselt zum nächsten Bereich der Seitenleiste (Wisch nach links) oder zum vorherigen (nach rechts). Er bewirkt nichts bei geöffneter Seitenleiste oder solange die Anwendung die Navigation sperrt, und eine Berührung, die in einem Textfeld, einer Tabelle oder etwas seitlich Scrollbarem beginnt, bleibt diesem überlassen.

Für längere Arbeit mit dem Protokoll oder der Prüfung ist ein größerer Bildschirm trotzdem bequemer.

<a id="cloning"></a>

## Klonen

**Clone** fragt nach einem Namen und einem Buch, das keinen Agenten hat (bei einem Lorebook-Agenten nach einem Lorebook, das keinen hat), und kopiert die Definition des
Agenten und seine Dateien (nicht seine Läufe) in einen neuen Agenten dieses Buchs. Du kannst so viele Agenten haben, Klone eingeschlossen, wie dein Administrator erlaubt (fünf, wenn er keine andere Zahl festlegt);
an der Grenze sind **Neuer Agent** und **Clone** deaktiviert und nennen den Grund.

![Einen Agenten klonen](../images/agent-clone.png)

<a id="lorebook-agents"></a>

## Lorebook-Agenten

Ein **Lorebook-Agent** arbeitet an einem deiner Lorebooks und dessen Unter-Lorebooks, nicht an einem Buch: Er räumt das Lore auf, führt Einträge zum
gleichen Thema zusammen, teilt solche, die mehrere Themen vermischen, ergänzt, was fehlt, anhand dessen, was du ihm sagst, kopiert ein Lorebook, um eine Variante zu beginnen, und
so weiter. Du legst ihn auf dem Tab **Lorebook-Agenten** an und startest ihn dort, und alles Weitere ist wie bei einem Agenten eines Buchs: der Lauf, die
[Konsole](#the-console), die [Checkpoints](#checkpoints), die [Prüfung](#reviewing-the-result) und die [Sperre](#the-book-is-locked).

- **Sein Lorebook.** Ein Lorebook hat höchstens einen Agenten, und das Lorebook eines Agenten lässt sich später nicht ändern. Es kann das Lorebook eines Buchs,
  ein Unter-Lorebook davon oder ein Lorebook sein, das kein Buch verwendet; der Agent arbeitet daran und an allen seinen Unter-Lorebooks. Ein Buch-Agent eines Buchs, das
  das Lorebook verwendet, und der Lorebook-Agent können nicht gleichzeitig laufen: Der zweite wird abgewiesen, solange der erste es sperrt.
- **Seine Kopie.** Der Lauf arbeitet an einer verborgenen Kopie des Lorebooks und seiner Unter-Lorebooks. Es enthält keine Geschichte: Der Tab
  **Lorebook-Kopie** der Konsole zeigt nur die Lorebooks.
- **Seine Befehle.** Ihm werden die Befehle der Lorebook-Agenten angeboten: standardmäßig die der Lorebooks (Einträge und Lorebooks auflisten, lesen, durchsuchen,
  anlegen, aktualisieren, verschieben, kopieren, zusammenführen und löschen, dazu ihre Tags und Unter-Lorebooks) und die Lorebook-Befehle
  von Erweiterungen (etwa die des Lore Generators). Ein Administrator kann weitere hinzufügen, die ohne Geschichte funktionieren, etwa
  die Namensgeneratoren, unter Admin → [Agent commands](administration/index.md). Die Liste der **Erlaubten Befehle** in seinem Fenster enthält nur diese.
- **Sein Prompt.** Ein leerer System-Prompt folgt einem eingebauten Prompt, der für Lorebooks geschrieben wurde (die Standard-Prompts deiner Einstellungen und die des
  Administrators sind für Buch-Agenten gedacht und gelten daher nicht); auch deine Standardanweisungen gelten nicht. Er schreibt die Einträge in der
  Sprache der vorhandenen Einträge.
- **Das Ergebnis übernehmen.** Die Prüfung listet die Lorebooks und Einträge auf, die er geändert, hinzugefügt und gelöscht hat, und du übernimmst, was du
  willst, ins Lorebook. Es wird keine Sicherung eines Buchs angelegt: Ein gelöschter Eintrag oder ein gelöschtes Lorebook landet im Papierkorb.
- **Das Löschen des Lorebooks** löscht seinen Agenten.

<a id="content-ratings"></a>

## Inhaltseinstufungen

Ein Agent erhält nur das Lore, das jedes Modell, mit dem er sprechen darf, bekommen darf: seine Modelle (das Hauptmodell und die seiner
[Sub-Agenten](#sub-agents)) und das Modell des Buchs, wenn es kein eigenes verwendet. Die strengste
**Grenze der Inhaltseinstufung** unter ihnen entscheidet (siehe [Inhaltseinstufungen](lorebooks/lorebooks.md#content-ratings)). Die
Lorebooks mit einer höheren Einstufung bleiben unverändert in der Arbeitskopie, aber der Agent sieht sie nicht: Er kann sie nicht auflisten, lesen,
durchsuchen, ändern oder löschen, und die Prüfung zeigt keine Änderung an ihnen. Ein Agent, dessen Modelle keine Grenze haben, sieht
alles.

Dasselbe gilt für Einträge und [Abschnitte](lorebooks/entries.md#sections) mit einer Einstufung über der Grenze: Der Agent liest und
ändert nur die Abschnitte, die er sieht (`set-lore-section`, `rename-lore-section`, `delete-lore-section`; bei einem sichtbaren
Abschnitt auch `update-lore-entry`), die übrigen bleiben unverändert, und er kann keinen Eintrag löschen, der Abschnitte hat, die er
nicht sieht. Wenn du die Änderungen übernimmst, ist jeder Abschnitt eines geänderten Eintrags ein eigenes Feld (sein Text und seine
Einstufung), sodass du manche Abschnitte übernehmen und andere auslassen kannst.

<a id="lore-notes-of-an-imported-book"></a>

## Lore-Notizen eines importierten Buchs

Nachdem du ein Manuskript [importiert](books/story-editor.md#after-an-import) hast, bietet die Anwendung einen Agenten an, der das Lore des Buchs übernimmt:
**Take lore notes with an agent...** (derselbe Eintrag befindet sich im Einstellungsmenü ⚙ einer Geschichte unter **Analyse**). Zuerst fragt er nach:

![Die Frage, bevor der Agent startet](../images/lore-notes-confirm.png)

Dann legt er einen Agenten namens **Lore notes** für das Buch an, mit dem Modell und dem Protokoll des Buchs, und startet ihn (seine Konsole öffnet sich).

- Er liest die Geschichte vom ersten bis zum letzten Teil, jeweils einige Teile auf einmal, und hält seine Notizen in den Dateien seines Arbeitsbereichs fest
  (Figuren, Orte, Dinge, Begriffe), damit er nach einer Pause weitermachen kann. Die Zusammenfassungen helfen ihm, sich zurechtzufinden, die Teile sind seine Quelle.
- Danach schreibt er für jede Figur, jeden Ort, jedes Ding, jede Gruppe und jeden Begriff einen Eintrag in das Lorebook des Buchs (ein Lorebook wird für das Buch angelegt,
  wenn es keins hat), mit den Namen, die die Geschichte verwendet, als Filter, in der Sprache des Buchs. Er ergänzt Fakten in einem vorhandenen Eintrag und schreibt
  nichts doppelt.
- Er darf die Geschichte und die Lorebooks lesen und Einträge schreiben; er kann die Geschichte nicht ändern und nichts löschen.

Er ist ein Agent wie jeder andere: Das Buch ist [gesperrt](#the-book-is-locked), solange er arbeitet, er arbeitet an einer [Kopie](#the-working-copy), und was
er geschrieben hat, gehört erst dir, nachdem du es [geprüft](#reviewing-the-result) und übernommen hast. Lies die Einträge, bevor du das tust: Er weiß nur, was der
Text sagt, und ein langes Buch kostet viele Anfragen. Die Anweisungen sind die des Agenten (**Bearbeiten** zeigt sie, du kannst sie ändern, bevor du ihn erneut startest).
Er wird abgewiesen, wenn du keine Agenten verwenden darfst, wenn das Buch kein Modell hat und wenn das Buch bereits einen Agenten hat (ein Buch hat einen).
<a id="the-book-is-locked"></a>

## Das Buch ist gesperrt

Solange ein Durchlauf eines Agenten arbeitet oder auf dich wartet, ist **sein Buch gesperrt**: Du kannst es lesen, aber nichts verändert es, sodass der Agent nie mit Text arbeitet, der sich unter ihm bewegt. Die Bücherliste öffnet ein gesperrtes Buch nicht, sie sagt dir, welcher Agent es hält, und Generieren, Bearbeiten, Suchen und Ersetzen, Zusammenfassungen und das Löschen des Buchs werden abgelehnt. Mit **Pausieren** oder **Stopp** hältst du den Durchlauf an, um das Buch wieder zu bearbeiten; ein pausierter, gestoppter oder beendeter Durchlauf sperrt es nicht.

![Ein Buch, an dem ein Agent arbeitet, in der Bücherliste](../images/agent-locked-book.png)

Die **Lorebooks des Buchs** werden mit ihm gesperrt: das Lorebook, das das Buch verwendet, und seine Unter-Lorebooks. Im Tab „Lorebooks" wird ein solches Lorebook so angezeigt wie auf einem Smartphone, als reiner Text und ohne jede Bearbeitung, mit einem Hinweis, welcher Agent es hält; **Aktualisieren** zeigt es wieder zum Bearbeiten an, nachdem du den Durchlauf pausiert oder gestoppt hast. Andere Lorebooks sind nicht betroffen. Der Durchlauf eines [Lorebook-Agenten](#lorebook-agents) sperrt sein Lorebook und dessen Unter-Lorebooks auf dieselbe Weise.

<a id="agents-and-folders"></a>

### Agenten und Ordner

Ein Buch in einem [Ordner](books/folders.md), an dem ein Agent arbeitet, behält seinen Platz und seine Einstellungen: Einen darüberliegenden Ordner zu verschieben oder zu löschen sowie eine Einstellung zu ändern, die ein solcher Ordner weitergibt (Sprache, Vorlagen, Erzählperspektive, Zeitform, Stil, Prompts), wird unter Nennung des Buchs und des Agenten abgelehnt. Das Umbenennen eines Ordners oder das Ändern seiner Beschreibung wird nicht abgelehnt. Ein pausierter, gestoppter oder beendeter Durchlauf gibt das Buch wieder frei.

![Das Lorebook eines Buchs, an dem ein Agent arbeitet](../images/agent-locked-lorebook.png)
