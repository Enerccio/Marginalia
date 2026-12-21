---
label: Agenten (experimentell)
order: 958
icon: cpu
---

# Agenten (experimentell)

!!!warning Experimentell
Agenten sind neu in 1.4.0 und wurden bisher kaum mit echten Modellen genutzt. Rechne mit Ecken und Kanten: Tool-Aufrufe, die ein schwächeres Modell falsch macht,
Läufe, die mehr Token kosten als gedacht, eine Prüfansicht, die mehr Arbeit macht, als sie sollte, und Verhalten, das sich
zwischen den Versionen ändert. Dein Buch ist geschützt (der Agent arbeitet an einer Kopie, das Ergebnis wird geprüft und vor der Übernahme wird eine Sicherung angelegt), aber **lege selbst eine Sicherung deines Buches an, bevor du das Ergebnis eines Agenten übernimmst**, setze ein Token-Budget und beobachte die
ersten Läufe in der [Konsole](#the-console). Berichte darüber, was schiefgelaufen ist, sind willkommen.
!!!

Ein **Agent** ist ein Modell, das eigenständig und über lange Zeit an einem deiner Bücher arbeitet. Dabei ruft es die [Befehle](commands/index.md) auf, die du ihm erlaubst, als seine Werkzeuge: Es kann die Geschichte lesen, sie mit dem Lorebook abgleichen und dir Bericht erstatten. Auf dem Tab **Buch-Agenten** legst du sie an, legst fest, was jeder darf, startest und stoppst ihre Läufe, sprichst in der [Konsole](#the-console) mit ihnen und klonst sie.
Der Tab **Lorebook-Agenten** funktioniert genauso für Agenten, die an einem Lorebook statt an einem Buch arbeiten, siehe [Lorebook-Agenten](#lorebook-agents).

**Starten** lässt den Agenten laufen: Er arbeitet im Hintergrund, Runde für Runde, und ruft die Befehle auf, die du erlaubt hast, sowie seine eigenen Dateiwerkzeuge, bis er fertig ist, dir eine Frage stellt, eine Grenze erreicht oder du ihn pausierst oder stoppst (siehe [Ein Lauf](#a-run)). Er arbeitet an einer versteckten [Kopie](#the-working-copy) des
Buches, dein Buch bleibt also unberührt, solange er arbeitet (das Buch selbst ist [gesperrt](#the-book-is-locked)); ist er fertig, [prüfst du sein Ergebnis](#reviewing-the-result) und übernimmst, was du willst.

Die Tabs gibt es nur, wenn dir ein Administrator die [Berechtigung](administration/permissions.md) **Agenten** gegeben hat (Administratoren haben sie immer,
aber es gelten dieselben Grenzen wie für alle anderen: die Standardwerte, solange sie nicht die Einstellungen ihrer eigenen Berechtigung ausfüllen. Ein Administrator, der mehr Agenten, Läufe oder Platz im Arbeitsbereich braucht, stellt das also dort ein; eine geänderte Grenze erreicht einen laufenden Lauf, wenn er pausiert und fortgesetzt wird). Auf dem Smartphone ist jeder Agent eine Karte mit denselben Schaltflächen, siehe [Auf dem Smartphone](#on-a-phone).

<a id="the-table"></a>

## Die Tabelle

| Spalte | |
|---|---|
| **Agenten-ID** | Die Kennung des Agenten. |
| **Name** | Der Name, den du ihm gegeben hast. |
| **Buch** | Das Buch, an dem der Agent arbeitet. |
| **Status** | Was sein Lauf gerade tut: *Läuft*, *Wartet auf dich*, *Wartet auf Zustimmung*, *Wird pausiert*, *Pausiert*, *Wird gestoppt*, *Gestoppt, Ergebnis behalten*, *Fertig, wartet auf die Prüfung*, *Angewendet*. Ein Agent ohne Lauf zeigt *Läuft nicht*, oder *Deaktiviert*, wenn er ausgeschaltet ist. |
| **Letzter Lauf** | Wann der neueste Lauf des Agenten gestartet wurde, *nie* bei einem Agenten ohne Lauf. |

![Der Tab Agenten](../images/agents-tab.png)

Über der Tabelle grenzen zwei Felder die Liste ein: **Name** und **Buch** zeigen nur die Agenten, deren Name bzw. der Name von deren Buch alle eingegebenen Wörter enthält, in beliebiger Reihenfolge und unabhängig von Groß- und Kleinschreibung. Die Spaltenköpfe **Name**, **Buch**, **Status** und **Letzter Lauf** sortieren die Tabelle (erneut drücken kehrt die Reihenfolge um; Agenten, die nie gelaufen sind, stehen bei aufsteigendem letzten Lauf zuerst). Auf dem Smartphone ordnet eine Auswahl **Sortieren nach** über den Karten diese nach Name, Status oder nach dem neuesten Lauf zuerst.

Die Schaltflächen am Ende einer Zeile hängen vom Lauf ab:

| Schaltfläche | |
|---|---|
| **Starten** | Öffnet ein Menü. **Sofort starten**: Der Agent arbeitet eigenständig an seiner Aufgabe (seinen Anweisungen), und du hörst von ihm, wenn er etwas fragt oder fertig ist. **In der Konsole starten**: Öffnet die [Konsole](#the-console) und weist den Agenten an, noch nicht zu arbeiten, sondern dich sofort zu fragen, was er tun soll; der Lauf ist dann ein [Gespräch](#a-run), das weitergeht, bis du **Beenden** drückst. |
| **Fortsetzen** | Setzt einen pausierten oder gestoppten Lauf fort (wird anstelle von **Starten** angezeigt). Es fragt nach einer optionalen Notiz an den Agenten, siehe [Einen Lauf fortsetzen](#resuming-a-run). |
| **Pausieren** | Pausiert einen Lauf, der arbeitet oder auf dich wartet. |
| **Jetzt pausieren** | Wird angezeigt, während der Agent arbeitet: pausiert ihn, ohne das Ende der Runde abzuwarten, siehe [Pausieren und Stoppen](#a-run). |
| **Konsole** | Öffnet die [Konsole](#the-console) des Agenten. |
| **Stopp** | Fragt, ob das **Ergebnis behalten** (der Lauf kann später fortgesetzt werden) oder **verworfen** werden soll. |
| **Bearbeiten** | Öffnet den Agenten. |
| **Klonen** | Kopiert den Agenten, siehe [Klonen](#cloning). |
| **Löschen** | Verschiebt den Agenten samt seinen Läufen in den [Papierkorb](trash.md). |

Das Starten wird abgelehnt, mit Angabe des Grundes, wenn der Agent deaktiviert ist, kein Modell hat oder du bereits so viele Läufe gleichzeitig laufen hast, wie du darfst.

![Das Menü der Schaltfläche Starten](../images/agent-start-menu.png)

Ein Agent hat höchstens einen Lauf, der nicht beendet ist, und ein Buch hat höchstens einen Agenten.
<a id="a-run"></a>

## Ein Lauf

Ein Lauf ist die Arbeit des Agenten. Er arbeitet in Runden: Das Modell wird einmal gefragt, es antwortet mit Text und/oder mit Aufrufen seiner Werkzeuge, die Ergebnisse gehen zurück an das Modell, und so weiter.
Jede Runde wird gespeichert, sodass ein Lauf pausiert und später fortgesetzt werden kann, auch nachdem der Server neu gestartet wurde. Der Agent hat die Befehle, die du erlaubt hast, und
diese eigenen:

| Werkzeug | |
|---|---|
| Dateien | `list_files`, `read_file`, `write_file`, `append_file`, `replace_in_file`, `regex_replace_in_file`, `grep_files`, `move_file`, `copy_file`, `merge_files`, `unzip_file`, `delete_file` in seinem eigenen Arbeitsbereich (Notizen, die er zwischen den Läufen behält). Neben dem Arbeitsbereich sieht er die schreibgeschützte Datei `/AGENTS.md`, deine Anweisungen in der Form, in der der Lauf sie beim Start erhalten hat; er kann sie jederzeit erneut lesen und nie ändern. `list_files` und `grep_files` nehmen ein Namensmuster (`glob`, zum Beispiel `*.md` oder `chapters/*.md`), `copy_file` kopiert einen Ordner samt Inhalt (eine schnelle Möglichkeit, eine Version der Notizen aufzubewahren), `merge_files` fügt mehrere Dateien zu einer zusammen, ohne dass der Text durch das Modell läuft (der letzte Name eines Pfads darf ein Muster wie `/chapters/*.md` sein), `unzip_file` entpackt eine [Zip-Datei](#unpacking-a-zip-file) des Arbeitsbereichs in einen neuen Ordner. `replace_in_file` und `regex_replace_in_file` akzeptieren als Pfad auch einen **Ordner**: Sie ändern jedes Vorkommen in allen Textdateien darunter (nur in den Dateien, deren Name zu `glob` passt, falls angegeben) und melden `path: n replacements` für jede Datei. Das ist ein **Probelauf** (nichts wird geschrieben, der Bericht sagt, was sich ändern würde), solange der Agent nicht `dry_run` false übergibt; es gilt ganz oder gar nicht (kann eine Datei nicht geschrieben werden, wird keine geändert) und es wird abgelehnt, ohne dass etwas geändert wird, wenn mehr als `max_files` Dateien (100, wenn der Agent keinen höheren Wert angibt) geändert würden. Auch bei einer einzelnen Datei kann es ein Probelauf sein. `list_command_results` und `save_command_result` bewahren das lange Ergebnis eines Befehls auf, ohne dass der Agent es noch einmal ausschreiben muss: Die letzten zehn Ergebnisse werden vollständig aufbewahrt (der Agent sieht ein langes nur gekürzt), und eines wird anhand seiner Nummer in einer Datei gespeichert, ohne Angabe das neueste; die Datei gibt der Agent dann als `@file:/path` weiter. |
| `@file:/path` | Kein Werkzeug, sondern eine Art, eines aufzurufen: Ein Textargument eines Befehls, das genau `@file:/notes/chapter.md` lautet, wird durch den Inhalt dieser Datei im Arbeitsbereich des Agenten ersetzt. So kann der Agent einen langen Text einmal in eine Datei schreiben, prüfen und an einen Befehl übergeben (das Ergebnis zeigt im Aufruf den kurzen Verweis, der Befehl erhält den Text). `write_file` und `append_file` akzeptieren es ebenfalls als ihren Inhalt, womit eine Datei kopiert oder an eine andere angehängt wird: Eine lange Datei kann in Teilen geschrieben werden, jeder Teil innerhalb der längsten Antwort des Modells, und auf diese Weise zusammengefügt werden. |
| `@result` | Wie `@file:`, nur für das Ergebnis eines Befehls: Ein Textargument, das genau `@result` lautet, wird durch das gesamte Ergebnis des zuletzt aufgerufenen Befehls des Agenten ersetzt, `@result:3` durch das Ergebnis mit dieser Nummer (`list_command_results` zeigt die Nummern). Ein erzeugter Text geht von einem Befehl zum nächsten oder in `write_file` und `append_file`, ohne dass der Agent ihn ausschreibt. |
| `search_manual`, `read_manual_page` | Etwas im Marginalia-Benutzerhandbuch nachschlagen (dieselben Seiten, die der Hilfe-Assistent liest): wie eine Prompt-Vorlage oder ein Makro funktioniert, was eine Lorebook-Einstellung bewirkt. Nur lesend; jeder Agent hat sie. |
| `view_image` | Betrachtet eine Bilddatei seines Arbeitsbereichs (PNG, JPEG, GIF oder WebP): Das Bild wird dem Modell in der nächsten Nachricht gezeigt. Nur ein Agent, dessen Modell als bildfähig markiert ist (**Das Modell sieht Bilder** im Agenten), hat es. Ein großes Bild wird vor dem Senden verkleinert, ein GIF zeigt sein erstes Bild, und nur die neuesten vier Bilder bleiben vor dem Modell (ein älteres wird zu einer Notiz, und der Agent kann erneut hinsehen). Die Bilder stammen von dir (**Datei hochladen** oder [an eine Nachricht angehängt](#the-console)); der Agent kann keines erzeugen. |
| Bilder für Befehle | Ein Befehl, der Bilder an ein eigenes Modell schickt, etwa [`generate-lore-entry`](extensions/lore-generator.md#commands), nimmt einen Parameter `images` entgegen: eine Liste von Pfaden zu Bilddateien des Arbeitsbereichs (höchstens 8). Das Modell des Befehls, nicht das des Agenten, muss sie sehen können; der Agent kann also Bilder übergeben, auch wenn sein eigenes Modell keine Bilder sieht. |
| `update_plan` | Seine To-do-Liste. |
| `report` | Ein Befund für dich (was er gefunden hat, wo und wie schwerwiegend: *Notiz*, *Warnung* oder *Problem*). Der Agent arbeitet danach weiter; die Befunde liest du in der [Konsole](#the-console) und in der [Durchsicht](#reviewing-the-result), getrennt von seinem Abschlussbericht. Ein Befund pro Aufruf, höchstens 200 pro Lauf. |
| `get_run_status` | Wie viele Runden und Tokens er verbraucht hat, wie viel Kontext, und die längste Antwort, die er schreiben kann; sein Plan; und seine Sub-Agenten: eine Zeile für jeden mit Zustand, Runde, Tokens, dem Letzten, was er getan hat, und seiner Aufgabe. Dem Agenten werden diese Grenzen seines Modells auch in seinem Prompt mitgeteilt, damit er einen langen Text in Teilen schreibt. |
| `checkpoint`, `checkpoint_list`, `checkpoint_diff`, `checkpoint_restore`, `checkpoint_delete` | Seine [Checkpoints](#checkpoints): speichert einen Wiederherstellungspunkt der Arbeitskopie und seines Arbeitsbereichs (mit einer Bezeichnung), listet sie auf, zeigt, was sich seit einem geändert hat (die Einstellungen, Teile, Lorebooks und Einträge des Buches, die hinzugefügt, geändert oder gelöscht wurden, und die Dateien des Arbeitsbereichs; mit einem Pfad nur diese Datei oder dieser Ordner, und bei einer Textdatei die Sätze, die sich unterscheiden), geht zu einem zurück (wenn die Runde endet) und löscht einen, den er nicht braucht. |
| `get_sync_report` | Nur nach einer Fortsetzung, die Änderungen von dir übernommen hat: listet noch einmal auf, was du im Buch geändert hast, während der Lauf pausiert war, und was davon in die Kopie des Agenten gelangt ist, siehe [Einen Lauf fortsetzen](#resuming-a-run). |
| `request_compaction` | Verdichtet seinen eigenen Kontext: Wenn die Runde endet, schreibt er die Zusammenfassung seiner bisherigen Arbeit, wie bei `/compact`. Ihm wird gesagt, zuerst seine Notizen in einer Datei zu sichern. Siehe [Der Kontext füllt sich](#running-a-command-yourself). |
| `ask_user` | Eine Frage an dich. Der Lauf wartet (*Wartet auf dich*). |
| `finish` | Sein Bericht: Der Lauf ist *Erledigt*. Der Bericht wird als Begründung des Status angezeigt. |

Wie ein Lauf einen Arbeitsabschnitt beendet:

- **Wartet auf dich:** Der Agent hat ohne Werkzeugaufruf geantwortet oder dir etwas gefragt. Antworte in der [Konsole](#the-console).
- **Erledigt:** Der Agent hat `finish` aufgerufen (in einem Lauf, den du *sofort* gestartet hast). Ein Lauf, den du *in der Konsole* gestartet hast, ist ein Gespräch: Der Bericht des Agenten kommt wie eine Frage zu dir, der Lauf wartet auf deine nächste Nachricht, und nur **Beenden** in der Konsole (oder **Stopp**) beendet ihn. Das Ergebnis eines Laufs, der *Erledigt* ist, wartet auf deine [Durchsicht](#reviewing-the-result).
- **Pausiert**, mit Grund: Das Rundenlimit, das Token-Budget oder das Kontextlimit ist erreicht, das Modell konnte nicht gefragt werden (ein Fehler des Anbieters, dein Limit für die KI), oder der Server wurde neu gestartet. **Resume** setzt ab der letzten vollständigen Runde fort, siehe [Wenn der Server anhält](#when-the-server-stops).
- **Failed:** Der Runner selbst ist ausgefallen; der Grund sagt, was passiert ist.

**Pausieren** wirkt zwischen zwei Runden: Die Anfrage an das Modell und die laufenden Aufrufe werden zuerst beendet. Das kann
lange dauern (ein langsames Modell, eine lange Generierung); deshalb gibt es **Jetzt pausieren**: Es bricht die Anfrage an das Modell ab, deren Antwort verworfen wird, und den laufenden Aufruf,
beantwortet die Aufrufe der Runde, die nicht mehr ausgeführt wurden, entsprechend, und der Lauf ist gleich darauf *Pausiert*. Was die verworfene Anfrage
gekostet hätte, ist verloren; setze wie gewohnt fort. **Stopp** macht dasselbe: Es wartet nicht auf die Anfrage oder den laufenden Aufruf, sie werden abgebrochen, und der Lauf endet sofort
(behalten oder verworfen, wie du gewählt hast).

![Die Rückfrage, wenn ein Lauf gestoppt wird](../images/agent-stop.png)

Ein laufender Befehl wird aufgefordert anzuhalten, und ein Befehl, der dafür geschrieben ist, angehalten zu werden (die, die mit einem Modell schreiben, suchen und ersetzen), endet sofort und lässt das, was er bis dahin
erledigt hat, stehen. Einer, der sich nicht anhalten lässt, wird möglicherweise noch fertig; in beiden Fällen wird dem Agenten gesagt, dass nicht bekannt ist, ob der Aufruf ausgeführt wurde, und er prüft den Zustand mit einem Lesebefehl,
wenn er weitermacht. Die Befehle der Sub-Agenten werden auf dieselbe Weise abgebrochen, wenn der Lauf pausiert, gestoppt oder ihm sofort eine Nachricht geschickt wird.

Solange der Agent auf einen freien Platz bei seinem Modell wartet (siehe [Ein Modell, mehrere Agenten](#one-model-several-agents)), ist er *Läuft*; ein **Pausieren** oder **Stopp** beendet dieses Warten sofort.
<a id="the-console"></a>

## Die Konsole

**Konsole** öffnet ein Fenster für den letzten Lauf des Agenten, mit acht Tabs: **Lauf**, **Läufe**, **Arbeitsbereich**, **Checkpoints**, **Kontext**, **Buchkopie**, **Unteragenten** und **Diagnose**.

![Ein in der Konsole gestarteter Lauf: Der Agent fragt, was er tun soll](../images/agent-console-start.png)

**Lauf** zeigt das *Transkript*: was du dem Agenten gesagt hast, was er geantwortet hat (beides als [Markdown](https://commonmark.org/help/), sodass Listen, Überschriften und Hervorhebungen als solche dargestellt werden) und jeden Befehl und jedes Datei-Werkzeug, das er aufgerufen hat, auf eine Zeile mit den Argumenten eingeklappt (klicke darauf, um die Argumente und das Ergebnis als reinen Text zu sehen). Wenn das Modell sein **Reasoning** sendet (was es vor der Antwort überlegt hat), zeigt ein eingeklappter Block *Reasoning* es vor der Antwort an, und der Download enthält es. Ob du welches bekommst, hängt vom Modell und vom Server ab: Sie müssen es melden, und bei deiner KI muss das Reasoning eingeschaltet sein. Während eine Anfrage läuft, zeigt die Konsole, was das Modell bisher geschrieben hat (sein Reasoning, aufgeklappt, damit du folgen kannst, und seinen Text), in einem Block mit der Markierung *Arbeitet ...* am Ende des Transkripts, über den wartenden Nachrichten; er wird durch die echten Blöcke ersetzt, wenn die Runde vorbei ist. Solange er angezeigt wird, liest die Konsole den Lauf zweimal pro Sekunde, sonst alle zwei Sekunden. Nur der Agent selbst wird so angezeigt, nicht seine Unteragenten, und was das Modell innerhalb eines Aufrufs schreibt (zum Beispiel eine lange Datei), erscheint erst, wenn die Runde vorbei ist. Jede Nachricht trägt rechts in ihrer ersten Zeile die Uhrzeit, zu der sie geschrieben wurde (die Tageszeit, mit dem Datum, wenn es ein anderer Tag war; fahre mit der Maus darüber für die vollständige Zeit), sodass du erkennst, wie lange der Agent gearbeitet hat und wann er aufgehört hat. Der Zustand des Laufs, der **Kontext** (wie viele Tokens die letzte Anfrage vom Limit des Modells verbraucht hat, sodass du siehst, wie nah der Lauf an einer Pause ist), die Runden und Tokens, die er verbraucht hat (und das Token-Budget, wenn es eines gibt), bleiben darüber und das Feld für deine Nachricht darunter stehen, während das Transkript scrollt. Worauf der Agent wartet, steht im Transkript an der Stelle, an der es geschrieben wurde, als eigene Sprechblase, die dort bleibt, wenn der Lauf weitergeht:

![Die Konsole, während der Agent arbeitet: Eine Nachricht des Autors wartet in der Warteschlange](../images/agent-console-run.png)

- eine **Frage des Agenten**, wenn der Lauf *Wartet auf dich*; schreibe die Antwort in das Feld und drücke **Senden** (oder **Ctrl+Enter**), und der Agent macht weiter;
- ein **Bericht des Agenten**, wenn er `finish` aufgerufen hat.

![Die Frage eines Agenten, mit den Antworten, die er vorschlägt](../images/agent-console-question.png)

![Der Bericht des Agenten am Ende eines Gesprächs](../images/agent-console-report.png)

![Die Frage eines Agenten, mit den Antworten, die er vorschlägt](../images/agent-console-question.png)

![Der Bericht des Agenten am Ende eines Gesprächs](../images/agent-console-report.png)

Die Zeile über dem Transkript zeigt den Zustand des Laufs und seine Zahlen: die Runden, die Größe des Kontexts im Verhältnis zu seiner Obergrenze, das **Antwortlimit** (die meisten Tokens, die das Modell des Agenten in einer Antwort schreiben kann; ein Aufruf, der mehr braucht, wird abgeschnitten, deshalb schreibt der Agent lange Texte in Teilen) und die Tokens insgesamt. Wenn der Agent einen Plan erstellt hat (`update_plan`), erscheint dort ein Button **Plan** mit den erledigten Schritten von allen (**Plan 2/5**); er öffnet die Schritte in einem Popover, jeden mit einer Markierung für *Erledigt*, *In Arbeit* oder *Offen*. Wenn er Erkenntnisse gemeldet hat (`report`), öffnet ein Button **Erkenntnisse** mit ihrer Anzahl (**Erkenntnisse 3**) sie auf dieselbe Weise, jede mit ihrem Schweregrad. Die Erkenntnisse werden mit dem Lauf gespeichert, sie sind also nach einer Pause, nach einem Neustart und beim Ansehen eines älteren Laufs im Verlauf noch da; die Markdown-Datei eines Laufs (**Herunterladen**) enthält sie in einem Abschnitt **Erkenntnisse**.

![Der Plan des Agenten](../images/agent-console-plan.png)

![Die Erkenntnisse des Agenten](../images/agent-console-findings.png)

In einem Gespräch kannst du auch schreiben, während der Agent **arbeitet**. Die Nachricht wird **eingereiht**: Sie erscheint als gestrichelte Sprechblase am Ende des Transkripts, und der Agent liest sie, sobald die Runde, in der er sich befindet, vorbei ist: Die Anfrage an das Modell, die unterwegs ist, und die Aufrufe, die er gemacht hat, werden zuerst beendet, und die nächste Anfrage enthält bereits deine Nachricht (mehrere eingereihte Nachrichten gehen zusammen als eine). Wenn es nicht einmal darauf warten soll, drücke den kleinen Button **Jetzt senden** (Blitz) an der Sprechblase: Der Agent verwirft die Runde, in der er sich befindet (die Anfrage an das Modell wird abgebrochen, ein Befehl, der auf deine Freigabe wartete, wird abgelehnt, Aufrufe, die nicht ausgeführt wurden, werden als übersprungen markiert) und liest als Nächstes deine Nachricht. Der **Papierkorb**-Button daneben nimmt die Nachricht zurück, solange der Agent sie noch nicht gelesen hat (dasselbe gilt für einen eingereihten Befehl). Befehle, die bereits gelaufen sind, bleiben erledigt. Eingereihte Nachrichten und Befehle bleiben bei einem Neustart des Servers erhalten (sie werden gelesen, wenn du fortsetzt), und ein Lauf, der kein Gespräch ist (*sofort* gestartet), nimmt keine Nachrichten an, während er arbeitet.
<a id="running-a-command-yourself"></a>

### Einen Befehl selbst ausführen

Unter dem Transkript befindet sich die Befehlszeile der Anwendung (dieselbe wie im Tab der Geschichte: Tippe `/`, dann erscheinen darüber die Liste und die Hilfe zum Befehl). Mit ihr kannst du am Agenten ausführen: `/compact`, `/clear-workspace` und die
[Befehle, die der Agent aufrufen darf](#allowed-commands) und die nur Daten lesen oder hinzufügen (ein Befehl, der Daten ändert oder entfernt, wird nicht angeboten; er würde dich in einem Fenster des Buches um eine Bestätigung bitten, und ein Lauf hat kein solches Fenster). Du führst den Befehl aus, nicht der Agent: Ihm wird in einer Nachricht von dir mitgeteilt, dass du ihn ausgeführt hast und was er geantwortet hat
(und dass das, was er früher gelesen hat, veraltet sein kann, wenn der Befehl die Arbeitskopie verändert hat). So glaubt er nie, einen Aufruf selbst gemacht zu haben, den er nicht gemacht hat. Der Befehl funktioniert wie eine Nachricht:
Wo der Lauf wartet (*Wartet auf dich*) oder *Pausiert* ist, wird der Befehl sofort ausgeführt und der Lauf bleibt, wie er ist; wo eine [Unterhaltung](#the-console) arbeitet, wird er
eingereiht, als gestrichelte Blase mit der Markierung *Befehl*, und am Ende des Zuges des Agenten ausgeführt, dort, wo der Agent gewartet hätte (der Agent macht dadurch nicht weiter).
Die kleine Schaltfläche **Jetzt ausführen** an der Blase bricht die Runde ab, in der sich der Agent gerade befindet, führt den Befehl aus und lässt den Agenten von dort aus weitermachen. Ein Befehl, der lange dauert,
blockiert das Eingabefeld: Warte auf ihn, bevor du dem Agenten schreibst.

![Ein Befehl der Autorin bzw. des Autors in der Konsole: /compact](../images/agent-console-command.png)

**`/compact [what to stress]`** schafft Platz im Kontext. Der Agent wird gebeten, alles bisher Geschehene zu lesen und eine Zusammenfassung zu schreiben (worum du gebeten hast, was erledigt ist, was er gefunden hat,
seine Notizen und sein Plan, was er als Nächstes tun wollte); diese Zusammenfassung ersetzt in dem, was das Modell liest, alles davor. Im Transkript siehst du weiterhin alles,
und die Zusammenfassung als eingeklappten Block, **Zusammenfassung der bisherigen Arbeit**; auch der Export enthält sie. Der Text nach dem Befehl, falls vorhanden, ist das, was die Zusammenfassung hervorheben soll.
Die Anfrage ist die des Agenten selbst, und ihre Tokens werden auf den Lauf angerechnet. Die Frage, die dem Agenten gestellt wird, ist sein **Verdichtungsprompt**: der des Agenten, sonst deine
Voreinstellung in den [Einstellungen](account.md#templates), sonst der des Administrators, sonst der eingebaute. Ist der Kontext schon so voll, dass die Anfrage
nicht hineinpasst, werden die ältesten Nachrichten weggelassen (die Zusammenfassung nennt, wie viele). Mach das, bevor der Kontext voll ist; die Verbrauchszeile zeigt, wie nah er daran ist. Direkt nach der Verdichtung ist der angezeigte Kontext eine Schätzung dessen, was die nächste Anfrage enthalten wird (die Zusammenfassung, der Systemprompt und die Definitionen der Werkzeuge); die erste Antwort des Modells danach ersetzt sie durch die tatsächliche Zahl.

**Der Kontext füllt sich.** Sobald der Kontext des Modells 75 % seiner Obergrenze überschreitet, erhält der Agent nach jeder Runde einen Hinweis (eine Nachricht des Laufs, du siehst sie im
Transkript): wie voll er ist und dass er sichern soll, was er nicht verlieren darf, in einer Datei seines Arbeitsbereichs, seinen Plan aktualisieren und `request_compaction` aufrufen soll. Ab 90 % weist der Hinweis darauf hin, dass der Lauf
stoppt, wenn der Kontext voll ist. Verdichtet der Agent nicht, bevor der Kontext den Anteil **Compact at** seiner Definition überschreitet (90 %, wenn du nichts anderes angibst), erledigt der Lauf das selbst: dieselbe Verdichtung, die Zusammenfassung beginnt mit „compacted automatically“, und der Agent wird nicht zusätzlich gewarnt. Eine Verdichtung, die fehlschlägt, ändert nichts, der Agent wird informiert, und der Lauf versucht es erst einige Runden später erneut. Die Verdichtung, um die der Agent bittet, ist dieselbe wie deine (sein **Verdichtungsprompt**, siehe [Einen Agenten erstellen und bearbeiten](#creating-and-editing-an-agent); ihre Tokens werden auf den Lauf angerechnet); schlägt sie fehl, bleibt alles unverändert, und der Agent wird informiert.
Die Hinweise setzen eine Kontextobergrenze voraus: den niedrigsten Wert aus der Obergrenze des Agenten und den Limits seines Modells.

**Ein Aufruf, den der Modellserver nicht lesen konnte.** Schreibt ein Modell einen langen Text in einen Aufruf, kann seine Antwort mitten im Text enden (das Limit für *eine Antwort*, die **reply tokens** des Protokolls oder die **max completion tokens** der KI, ist erreicht, ein Standardwert des Servers greift, wenn keines von beiden gesetzt ist, oder das Modell hört einfach auf; der Kontext, wie voll er auch sein mag, ist ein anderes Limit), und der Server lehnt den unvollständigen Aufruf ab („Failed to parse tool call arguments as JSON“). Dieselbe Unterhaltung noch einmal zu senden, würde denselben Fehler erzeugen, deshalb pausiert der Lauf nicht einfach: Der Agent erfährt im Transkript, dass seine letzte Antwort nicht verwendet werden konnte und dass nichts ausgeführt wurde, und dass er langen Text in mehreren kleineren Schritten in eine Datei seines Arbeitsbereichs schreiben soll; danach wird er erneut gefragt, bis zu dreimal hintereinander. Scheitert er weiterhin, pausiert der Lauf, und was ihm mitgeteilt wurde, bleibt im Transkript, sodass ein **Fortsetzen** eine andere Frage stellt als die, die gescheitert ist. Dasselbe gilt für einen Unter-Agenten.

Ein Aufruf, der abgeschnitten wurde, aber die Anwendung erreicht hat (das Aufrufergebnis lautet „not valid JSON ... cut off in the middle“), bleibt im Transkript so, wie das Modell ihn geschrieben hat, damit du ihn lesen kannst, wird aber mit leeren Argumenten an das Modell zurückgeschickt: Ein Server, der die früheren Aufrufe erneut liest, würde sonst jede weitere Anfrage ablehnen, und der Lauf könnte ohne einen Rücklauf nicht weitergehen.

**Ausufernde Aufrufe.** Ein Modell kann in eine Schleife geraten und denselben Aufruf hunderte Male in einer Antwort schreiben; die Ergebnisse würden den Kontext füllen, bevor die nächste Anfrage kommt. Der Lauf führt höchstens 32 Aufrufe einer Antwort aus, und die Wiederholung eines Aufrufs, der nur liest (dasselbe Werkzeug mit denselben Argumenten, in derselben Antwort), wird nur einmal ausgeführt. Die ausgelassenen Aufrufe stehen nicht im Transkript, und der Agent erhält einen Hinweis darauf.

**Sich im Kreis drehen.** Ein Modell kann sich auch über viele Antworten hinweg wiederholen: dieselbe Abfrage (Dateien auflisten, Lorebooks auflisten ...) mit demselben Ergebnis, Runde um Runde, ohne voranzukommen. Der Lauf achtet darauf. Macht der Agent Runden, die nur nachsehen, nichts ändern und früheren gleichen (gleiche Aufrufe, gleiche Ergebnisse), wird ihm bei der dritten mitgeteilt, dass sich nichts geändert hat. Macht er weiter, werden ihm bei der fünften seine Werkzeuge für eine Anfrage weggenommen: Er muss in einfachem Text antworten, was er getan hat und was ihn blockiert, und der Lauf **pausiert** mit dieser Antwort als letzter Nachricht, sodass du siehst, warum er feststeckte, statt für weitere hundert Runden zu zahlen. **Fortsetzen** (oder eine Nachricht an ihn) gibt die Werkzeuge zurück und beginnt das Zählen von Neuem. Eine Runde, in der sich etwas geändert hat, oder während Unter-Agenten arbeiten, wird nicht mitgezählt. Ein Unter-Agent, der sich wiederholt, wird auf dieselbe Weise gestoppt, und was er gesagt hat, ist seine Antwort an den Agenten, der ihn gestartet hat.

**`/clear-workspace [what to keep]`** löscht die Dateien und alle Ordner des [Arbeitsbereichs](#the-working-copy) des Laufs (nach deiner Bestätigung, wie bei der Schaltfläche des Arbeitsbereichs). Nenne danach, was
behalten werden soll, durch Leerzeichen getrennt: Dateien, Ordner (mit allem darin) oder Muster wie `*.md` oder `chapters/*.md`; ein Pfad mit Leerzeichen steht in doppelten Anführungszeichen
(`/clear-workspace /notes.md "/my drafts" *.png`). Die Ordner oberhalb einer behaltenen Datei bleiben bestehen. Ist etwas Genanntes nicht vorhanden, wird nichts gelöscht. `/AGENTS.md` und die Checkpoints gehören nicht
zum Arbeitsbereich und werden nie angerührt. Der Agent erfährt, was gelöscht und was behalten wurde. Im Transkript ist ein von dir ausgeführter Befehl eine Blase mit dem Befehl und seiner Antwort.

Sieht das Modell des Agenten Bilder (siehe [Einen Agenten erstellen und bearbeiten](#creating-and-editing-an-agent)), befindet sich **Bild anhängen** neben **Senden**: Wähle eine PNG-, JPEG-, GIF- oder WebP-Datei aus oder füge ein Bild aus der Zwischenablage
in das Nachrichtenfeld ein (**Ctrl+V**); es wartet über dem Feld (das Kreuz nimmt es zurück), bis du sendest. Bis zu acht Bilder gehen mit einer Nachricht mit; der Text darf leer sein.
Die Bilder werden im Ordner **uploads** des Arbeitsbereichs gespeichert (ein bereits vergebener Name bekommt eine Nummer: `map-2.png`), innerhalb der Limits und Regeln des Arbeitsbereichs,
und dem Modell werden sie zusammen mit deiner Nachricht gezeigt. Lösche sie im Tab **Arbeitsbereich**, wenn du sie nicht mehr brauchst.

Die Schaltflächen am unteren Rand sind **Pausieren**, **Fortsetzen** und **Stopp**, die tun, was in der Tabelle steht, und **Beenden**, das einen Lauf beendet, der auf dich wartet (seine Arbeit ist getan, *Erledigt*).

Das Fenster prüft den Lauf alle zwei Sekunden, solange es geöffnet ist; **Aktualisieren** tut das sofort. Der Tab **Lauf** zeigt den neuesten Lauf, der nicht verworfen wurde, sodass ein Lauf, der beendet wurde oder fehlgeschlagen ist, dort noch gelesen werden kann, bis der Agent einen neuen Lauf startet; ältere Läufe stehen unter **Läufe**.

**Läufe** ist der Verlauf des Agenten: jeder Lauf, den er hatte, der neueste zuerst, mit Datum, Status, Runden, Tokens und Ergebnis. Mit dem Auge **öffnest** du einen
Lauf im Tab **Lauf** und liest seine Schritte und seinen Bericht erneut (der Lauf, den du öffnest, bleibt dort, bis du einen anderen öffnest), mit dem Pfeil
**lädst du** sein Transkript als Markdown-Datei **herunter** (was gesagt wurde und wann, jeder Befehl mit seinen Argumenten und seinem Ergebnis, der Bericht, die Unterhaltungen der Unter-Agenten), und mit dem Papierkorb **löschst** du ihn.
Ein gelöschter Lauf kommt in den [Papierkorb](trash.md). Ein Lauf, der noch läuft, kann nicht gelöscht werden; stoppe ihn zuerst. Läufe, die du gestoppt und **verworfen** hast, stehen ebenfalls in der Liste,
sodass du lesen kannst, was sie getan haben, oder sie löschen kannst; der Tab **Lauf** zeigt sie nur, wenn du sie öffnest.

![Der Tab „Läufe“](../images/agent-runs.png)

**Arbeitsbereich** zeigt die Dateien des Agenten: seine Notizen und Berichte, die er zwischen den Läufen aufbewahrt. Klicke auf einen Ordner, um ihn zu öffnen (**Nach oben** geht zurück), klicke auf eine
Textdatei, um sie zu lesen, lade mit den Pfeilen eine Datei herunter oder lösche sie mit dem Papierkorb, und **Leeren** löscht alles (veraltete Notizen führen einen frischen Lauf in die Irre).
**Neuer Ordner** legt einen Ordner im geöffneten an, und **Datei hochladen** legt eine Datei von deinem Computer dort ab, sodass du dem Agenten
ein Briefing, einen Stilleitfaden oder einen Entwurf mitgeben kannst. Es gelten dieselben Regeln wie für die eigenen Dateien des Agenten: Namen dürfen kein `\ < > : " | ? *`, keinen Punkt am Ende
und kein Leerzeichen am Ende enthalten und nicht zu lang oder zu tief verschachtelt sein, die Limits für Dateigröße und Dateianzahl gelten, und eine hochgeladene Datei muss Text sein (UTF-8),
denn der Agent kann nur Text lesen, ein Bild (PNG, JPEG, GIF oder WebP, erkannt am Inhalt der Datei, nicht an ihrem Namen;
bis zu 5 MB, und es zählt wie jede Datei auf die Gesamtgröße und die Dateianzahl) oder eine Zip-Datei (bis zu 10 MB, unverändert aufbewahrt; der Agent entpackt sie, siehe [unten](#unpacking-a-zip-file)). Eine Datei wird durch einen Upload nie ersetzt: Lösche zuerst die alte.
Dateien können nicht geändert werden, während der Agent arbeitet; pausiere ihn zuerst. Der Arbeitsbereich hat ein Limit für Größe, Dateigröße und Dateianzahl, das dein Administrator in deiner [Berechtigung](administration/permissions.md#settings-of-a-permission) festlegen kann; die Zeile
unter der Tabelle zeigt, wie viel davon belegt ist. Der Name `AGENTS.md` ganz oben ist für deine Anweisungen reserviert, die der Agent dort sieht (die Datei kann weder beschrieben noch gelöscht werden).

![Der Tab „Arbeitsbereich“](../images/agent-console-workspace.png)
<a id="unpacking-a-zip-file"></a>

### Eine Zip-Datei entpacken

Lade im Tab **Arbeitsbereich** eine Zip-Datei hoch (**Datei hochladen**), wenn der Agent mit vielen Dateien auf einmal arbeiten soll, zum Beispiel mit den Kapiteln eines Entwurfs, und bitte ihn, sie zu entpacken: Der Agent hat das Werkzeug `unzip_file`, das `/uploads/draft.zip` in den neuen Ordner `/uploads/draft` entpackt (oder in einen angegebenen Ordner; der Ordner darf noch nicht existieren). Das Entpacken gilt ganz oder gar nicht, und einem Archiv wird nie vertraut:

- Nur Textdateien (UTF-8), Bilder (PNG, JPEG, GIF, WebP) und Zip-Dateien werden behalten. Die übrigen Einträge werden ausgelassen und in der Antwort an den Agenten genannt. Eine Zip-Datei im Archiv wird gespeichert, aber nie von selbst entpackt.
- Die Dateien müssen in das passen, was der Arbeitsbereich aufnehmen kann (Gesamtgröße, Dateigröße, Anzahl der Dateien), sonst wird nichts entpackt.
- Ein Archiv mit einem Eintrag, der über den Ordner hinausführt (`../x`) oder mit `/` beginnt, wird vollständig abgelehnt. Das Gleiche gilt für eines mit demselben Namen zweimal (auch bei Unterschieden nur in der Groß- und Kleinschreibung), mit einem Namen, der zugleich Datei und Ordner ist, mit mehr als 5 000 Einträgen oder für ein verschlüsseltes oder beschädigtes Archiv.
- Eine Zip-Bombe wird abgelehnt: ein Archiv, das zu mehr entpackt, als der Arbeitsbereich fassen kann, oder zu mehr als dem 100-Fachen seiner eigenen Größe.

<a id="sub-agents"></a>

## Unteragenten

Ein Agent kann eine Aufgabe an einen **Unteragenten** übergeben: einen Helfer mit einem eigenen Gespräch, der eine Aufgabe erledigt und mit einem Text antwortet. Er hat die Befehle und Dateien des Agenten (oder des Modells, auf dem er läuft, siehe [unten](#models-for-sub-agents)) und arbeitet in derselben Arbeitskopie und im selben Arbeitsbereich (was er im Buch ändert, bleibt bestehen), kennt aber das Gespräch des Agenten nicht, deshalb muss der Agent alles in der Aufgabe sagen. Der Sinn ist, dass das, was der Unteragent liest und ausprobiert, nicht in den Kontext des Agenten gelangt: ein Kapitel prüfen, die Namen durchsehen, einen Abschnitt entwerfen.

Stelle **Maximale Anzahl Unteragenten** im [Agenten](#creating-and-editing-an-agent) auf die Zahl ein, die gleichzeitig arbeiten dürfen. Null (die Voreinstellung) heißt keiner: Dem Agenten wird nicht einmal gesagt, dass es sie gibt.

- Bei **eins** startet der Agent einen Unteragenten und wartet (er ist *geparkt*), bis der Unteragent fertig ist; der Aufruf liefert dessen Antwort zurück.
- Bei **mehr** kehrt das Starten eines Unteragenten sofort zurück, und der Agent kann weitermachen, weitere starten, nach ihnen sehen (`agent_status`), auf eine Antwort warten (`await_agent`) oder einen beenden (`cancel_agent`). Der Aufruf, der die Grenze erreicht, wartet, bis einer von ihnen zu Ende ist, und liefert zurück, was beendet wurde.

Regeln, die in beiden Fällen gelten:

- Ein Unteragent **liest den ganzen Arbeitsbereich, schreibt aber nur in einen eigenen Ordner**, `/tmp/sub1`, `/tmp/sub2` ... (er wird beim Start des Unteragenten angelegt, und was ein früherer Lauf in einem Ordner gleichen Namens hinterlassen hat, wird gelöscht). Seine Antwort wird dort als `result.md` gespeichert. Wird eine lange Antwort abgeschnitten angezeigt, liest der Agent sie also vollständig aus dieser Datei. Du findest die Dateien im Tab **Arbeitsbereich**; sie zählen zum Kontingent des Arbeitsbereichs und bleiben, bis du es leerst.
- Ein Unteragent läuft auf dem Hauptmodell des Agenten, wenn der Agent nicht ein anderes verlangt, siehe [Modelle für Unteragenten](#models-for-sub-agents).
- Ein Befehl eines Unteragenten, der Daten ändert, folgt der Einstellung **Destruktive Befehle** des Agenten: Bei *Erst fragen* fragt dich dasselbe [Fenster](#asking-you), und dieser Unteragent wartet auf deine Antwort (wenn du den Lauf pausierst, wird der Befehl abgelehnt).
- Ein Unteragent kann **keine Unteragenten starten**, den Lauf nicht beenden, dich nichts fragen und keine Kontrollpunkte anlegen; er endet, indem er mit einem Text antwortet.
- Alles zählt zum **einen Budget des Laufs**: Runden, Tokens, die Grenzen des Modells. Ein Unteragent, der an eine Grenze stößt, scheitert und sagt das; der Agent stößt dann an dieselbe Grenze.
- Wie viele Anfragen gleichzeitig zum Modell unterwegs sind, bestimmt der Wert **Requests to the model at once**, den dir deine Administratorin oder dein Administrator gegeben hat (eins, wenn nichts eingestellt ist): Bei eins kommen der Agent und sein Unteragent abwechselnd dran.
- Aufrufe, die das Buch oder den Arbeitsbereich ändern, werden nacheinander ausgeführt, egal wer sie macht, sodass zwei Unteragenten nie im selben Augenblick schreiben. Trotzdem solltest du nicht zwei von ihnen auftragen, denselben Teil zu ändern.
- **Pausiert du den Lauf, werden auch die Unteragenten pausiert.** Sie halten an ihrem nächsten stabilen Punkt an (zwischen zwei Anfragen oder zwei Aufrufen, sofort, wenn du sofort pausierst), und was sie gesagt und getan haben, wird mit dem Lauf gespeichert. Ein **Fortsetzen** macht also dort weiter, wo alles stand: Die Unteragenten setzen ihr Gespräch fort, und ein Aufruf des Agenten, der auf einen gewartet hat (`await_agent` oder `spawn_agent` bei einer Grenze von eins), wartet wieder, als wäre nichts geschehen. Ein Unteragent, der vor der Pause schon fertig war, ist weiterhin da, sodass der Agent nach ihm fragen kann. Einen Lauf zu stoppen und zu behalten, bewirkt dasselbe; ihn zu verwerfen, einen Kontrollpunkt wiederherzustellen (das Buch, in dem die Unteragenten gearbeitet haben, wird ersetzt) und der Agent, der den Lauf beendet oder dich etwas fragt, beenden sie endgültig. Ein Agent, der seinen Zug beendet, während Unteragenten noch arbeiten, wird einmal darauf hingewiesen; tut er es noch einmal, werden sie gestoppt.
- Ihre Gespräche stehen nicht im Tab **Lauf**. Der Tab **Unteragenten** der Konsole zeigt sie: Wähle oben einen aus, um zu lesen, was der Agent ihm gesagt hat, was er geantwortet hat, welche Befehle er mit welchen Ergebnissen aufgerufen hat und wie er endete (die Antwort, die er gab, oder warum er scheiterte oder abgebrochen wurde), in denselben Blöcken wie im Protokoll. Er folgt dem Lauf, während dieser arbeitet, und zeigt auch die Unteragenten eines älteren Laufs (wähle diesen Lauf zuerst im Tab **Läufe**). Ein Aufruf `spawn_agent` im Tab **Lauf** hat eine Schaltfläche **Unteragent**, die sein Gespräch öffnet. Ein Gespräch, auf das der Agent zurückgegangen ist (ein Rücklauf), wird grau dargestellt und mit *vom Agenten vergessen* markiert. Der **Download** des Laufs (im Tab **Läufe**) hat für jeden Unteragenten einen Abschnitt mit seiner Aufgabe, seinem Zustand und jeder Nachricht und jedem Aufruf.

![Der Tab Unteragenten](../images/agent-subagents.png)

<a id="models-for-sub-agents"></a>

### Modelle für Unteragenten

Der Agent hat ein **Hauptmodell**, das oben im Dialog ausgewählt wird. Unter **Modelle für Unteragenten** kannst du weitere hinzufügen, zum Beispiel ein günstiges Modell, das nur liest, oder ein sprachgewandtes, das Entwürfe schreibt. Jedes hat eine **Rolle** (sein Name), eine **Beschreibung** (wann es einzusetzen ist: Der Agent liest sie, um zu wählen), seine KI und sein Protokoll, ein optionales **Kontextlimit** und das, was es verwenden darf:

![Ein Modell für Unteragenten](../images/agent-models.png)

- **Befehle und Werkzeuge verwenden.** Ist das ausgeschaltet, antwortet ein Unteragent auf diesem Modell nur mit Text: Er bekommt keine Befehle und keine Werkzeuge.
- **Befehle einschränken.** Ist das ausgeschaltet, hat ein Unteragent auf diesem Modell die Befehle des Agenten. Ist es eingeschaltet, hat er nur die, die du ankreuzt, und von diesen nur die, die der Agent verwenden darf (die erlaubten Befehle des Agenten bleiben die Obergrenze). Die Werkzeuge für Dateien sind keine Befehle, deshalb hat sie jeder Unteragent. Das Hauptmodell hat dieselbe Einstellung für die Unteragenten, die darauf laufen (die Schaltfläche **Bearbeiten** in seiner Zeile).

Dem Agenten werden die Rollen, die Beschreibungen und die Befehle jedes Modells mitgeteilt, und er startet einen Unteragenten auf einem davon mit dem `profile` von `spawn_agent`; lässt er es weg, ist sein eigenes Modell gemeint. Das Kontrollkästchen **Unteragenten dürfen auf dem Hauptmodell laufen** (standardmäßig eingeschaltet) schaltet diese letzte Möglichkeit aus: Der Agent muss dann ein anderes Modell nennen, und gibt es keines, bekommt er gar keine Werkzeuge für Unteragenten. Ein Unteragent hat die Grenzen seines eigenen Modells (wie viel er lesen kann und wie lang seine Antwort sein darf), und der Tab **Unteragenten** und die Diagnose zeigen, auf welchem Modell jeder lief.

<a id="one-model-several-agents"></a>

## Ein Modell, mehrere Agenten

Ein lokaler Server hat oft nur einen Slot (eine GPU): Bittet man ihn gleichzeitig um zwei Antworten, kriechen beide dahin oder laufen in eine Zeitüberschreitung. Die **Verbindungen** des [Modells](inference-providers.md#general-settings) (1, wenn du nicht mehr einstellst) lassen jede Anfrage an das Modell der Reihe nach drankommen, in der Reihenfolge ihres Eintreffens: die Anfragen deiner Agenten, der Agenten anderer Nutzer und dein eigenes Schreiben im Geschichtsfenster. Ein Lauf, der wartet, bleibt im Zustand *Läuft*, und ein **Pausieren** oder **Stopp** beendet das Warten sofort. Zwischen zwei Antworten des Modells hält ein Agent keine Verbindung, sodass deine Generierung dazwischenkommen kann.
<a id="when-you-are-not-there"></a>

## Wenn Sie nicht da sind

Ein Agent, der Sie braucht, fertig wird oder fehlschlägt, meldet das den geöffneten Bildschirmen der Anwendung (das Abzeichen am Tab, ein Hinweis). Ist keiner Ihrer Bildschirme geöffnet, kann er außerdem eine kurze Nachricht an eine Adresse senden, die Sie in den [Einstellungen](account.md) angeben, sofern ein Administrator Ihnen die [Berechtigung *Benachrichtigungen*](administration/permissions.md) gegeben hat (Administratoren haben sie) („Nachricht an eine URL, wenn ein Agent Sie braucht“): Ihr **ntfy**-Topic (die ntfy-App auf dem Telefon zeigt es sofort an), eine **Gotify**-Nachrichten-URL oder ein **Discord**-Webhook; wählen Sie das **Format**, das der Dienst erwartet. **Testnachricht senden** probiert es mit dem aus, was in den Feldern steht. Die Nachricht nennt den Agenten und sagt, was er möchte („wartet auf Sie“, „ist fertig“, „bittet um die Genehmigung des Befehls ...“, „ist fehlgeschlagen“, „wurde pausiert: Grund“), und zwar in Ihrer Sprache. **Auch wenn die Anwendung geöffnet ist** sendet sie in jedem Fall.

Der Server ruft die Adresse auf, deshalb kann ein Administrator das für alle abschalten (Admin, *Agenten*), und es werden nur Adressen im Internet aufgerufen, es sei denn, der Administrator hat in Ihrer Berechtigung zusätzlich **Adressen auf diesem Rechner und in privaten Netzwerken erlauben** angekreuzt: Für ein ntfy oder Gotify auf demselben Rechner oder in Ihrem eigenen Netzwerk bitten Sie darum. Die Testnachricht sagt, wenn die Adresse abgelehnt wird. Behandeln Sie die Adresse wie ein Passwort, wenn sie ein Geheimnis enthält: Jeder, der sie kennt, kann lesen, was gesendet wird. Der Server schreibt sie nie in sein Protokoll, Weiterleitungen werden nicht verfolgt, und nur `http` und `https` werden aufgerufen.

<a id="asking-you"></a>

## Sie um etwas bitten

Wenn der Agent Sie braucht, erfahren Sie es, wo auch immer Sie in der App sind:

- Eine **Zahl am Tab Agenten** zählt die Agenten, die auf Sie warten, und die Schaltfläche **Konsole** eines solchen Agenten ist hervorgehoben;
- ein **Hinweis** erscheint mit einer Schaltfläche **Öffnen**, die die Konsole dieses Agenten öffnet.

Der Agent braucht Sie, wenn er *Sie etwas fragt oder auf Ihre nächste Nachricht wartet*, Sie bittet, einen **Befehl zu genehmigen**, *fertig ist*, *fehlgeschlagen ist* oder
*von selbst pausiert wurde* (ein Limit ist erreicht, das Modell konnte nicht gefragt werden, der Server wurde neu gestartet). Eine Pause, um die Sie selbst gebeten haben, zählt nicht.

Agenten arbeiten, während Sie weg sind, daher hängt das nicht davon ab, dass die App geöffnet ist: Die Zahl ist da, wenn Sie sich wieder anmelden, und jedes Browserfenster, das Sie geöffnet haben, erhält den Hinweis. Wenn Sie die Konsole des Agenten öffnen, verschwindet er (die anderen Fenster werden aktualisiert).

Ist der Agent auf **Erst fragen** eingestellt und möchte einen Befehl ausführen, der Daten ändert oder entfernt, hält der Lauf in *Wartet auf Zustimmung* an, und über der Konsole erscheint ein Fenster mit dem Befehl und seinen Argumenten. **Genehmigen** lässt ihn laufen, **Ablehnen** teilt dem Agenten mit, dass Sie abgelehnt haben, und er macht weiter.
Den Lauf zu pausieren oder zu stoppen (oder den Server zu stoppen) gilt nicht als Ablehnung: Der Agent erfährt nichts, und wenn Sie **Fortsetzen**, erscheint das Fenster erneut für denselben Befehl. Der Befehl wirkt weiterhin auf der [Kopie](#the-working-copy) des Buches. Ist die Konsole
geschlossen, ist das Fenster da, sobald Sie sie öffnen.

![Das Fenster, das um die Genehmigung eines Befehls bittet](../images/agent-approval.png)

<a id="when-the-server-stops"></a>

## Wenn der Server anhält

Wenn der Server angehalten wird, pausiert er zuerst die Läufe, die arbeiten, so wie **Jetzt pausieren** es tut (er gibt dem Server ein paar Sekunden): Die Anfrage und der Aufruf, die gerade laufen, werden aufgegeben, der Lauf ist *Pausiert* mit dem Grund „Der Server wurde gestoppt“, und mit **Fortsetzen** geht es weiter. Wird der Server stattdessen beendet oder stürzt er ab, pausiert der nächste Start die Läufe, die er als arbeitend vorfindet („Durch einen Neustart des Servers unterbrochen“). Alles, was der Lauf getan hat, bleibt erhalten: die gespeicherten Runden, die Kopie, der Arbeitsbereich sowie die Nachrichten und Befehle, die Sie in die Warteschlange gestellt hatten. Verloren geht die Runde, die nicht abgeschlossen war. Beim Fortsetzen wird mit dem Aufruf, in dem der Lauf war, so verfahren:

- Ein Aufruf, der **noch nicht begonnen hatte** (er wartete auf Ihre Genehmigung oder darauf, nach einem anderen Aufruf an die Reihe zu kommen), wird erneut ausgeführt, sodass ein Befehl, der Ihre Genehmigung braucht, Sie erneut fragt. Ein Aufruf, der nur liest, wird ebenfalls erneut ausgeführt.
- Ein Aufruf, der **begonnen hatte, etwas zu ändern**, ist möglicherweise teilweise ausgeführt: Dem Agenten wird mitgeteilt, dass sein Ergebnis unbekannt ist, und er prüft es mit einem Lesewerkzeug, bevor er ihn wiederholt; die Aufrufe danach werden als nicht ausgeführt markiert.
- Ein Befehl von Ihnen, der lief, als der Server anhielt, wird fortgesetzt, wenn der Lauf fortgesetzt wird. `/compact` und `/clear-workspace` werden erneut ausgeführt; jeder andere Befehl, der begonnen hatte, wird **nicht** erneut ausgeführt (er ist möglicherweise teilweise erledigt): Dem Agenten wird das mitgeteilt, und er prüft es. Die Nachrichten und Befehle, die danach kamen, werden wie gewohnt zugestellt.
- Der Plan des Agenten und die Ergebnisse seiner Befehle (`list_command_results`, `@result`) bleiben ebenfalls erhalten, sodass der Agent sie nach dem Neustart hat.
- Die Aufrufe eines Subagenten, die in der Schwebe waren, werden wie die des Agenten behandelt: Die, die nicht begonnen hatten, werden ausgeführt, der, der begonnen hatte, wird ihm als „Ergebnis unbekannt“ gemeldet, und ein Subagent, der auf Ihre Genehmigung wartete, fragt erneut.
- Wird der Server **beendet** (`kill -9`, Stromausfall), während ein Befehl läuft, stirbt der Befehl mit ihm; was er getan hat, verhält sich wie oben beschrieben.

<a id="the-working-copy"></a>

## Die Arbeitskopie

Jeder Lauf arbeitet auf einer **Kopie Ihres Buches** und seiner Lorebooks, die die App beim Start des Laufs anlegt: die Nachrichten, Zusammenfassungen, Tags und Einstellungen
in dem Zustand, in dem sie in diesem Moment sind, und das Lorebook mit seinen Unter-Lorebooks. Die Kopie ist verborgen: Sie steht nicht in den Listen der Bücher und Lorebooks. Was auch immer der
Agent tut, tut er an der Kopie; Ihr Buch bleibt, wie es war.

Ist bei dem Agenten **Das Buch mit dem Modell des Agenten schreiben** eingeschaltet (die Standardeinstellung), erhält die Kopie außerdem das **Modell des Agenten** (die KI und das Protokoll seines Hauptmodellprofils) anstelle der KI und des Protokolls Ihres Buches, und zwar jedes Mal, wenn der Lauf gestartet oder
fortgesetzt wird. Die Befehle, die mit einem Modell schreiben (`/next`, `/swipe`, `/regenerate`, `/redraft-part`, `/generate-annotation`, die Zusammenfassungen), und die Modellbefehle von Erweiterungen (der Lore Generator, der Arc Outline) verwenden also das Modell des Agenten, auch wenn Ihr Buch auf ein anderes oder auf keines eingestellt ist;
ein im Aufruf genanntes `profile` hat weiterhin Vorrang. Ist die Einstellung aus, verwenden sie das Modell des Buches. Das ist keine Änderung Ihres Buches: Die Durchsicht listet sie nicht auf, und das Übernehmen des Ergebnisses lässt die KI und das Protokoll Ihres Buches unverändert.

Die Kopie wird in den [Ordner](books/folders.md) Ihres Buches gelegt, sodass der Agent mit den Einstellungen schreibt, die die Ordner festlegen (Sprache,
Vorlagen, Erzählperspektive, Zeitform, Stil und die Prompts), wie es das Buch tut. Die Kopie gehört nicht zum Inhalt des Ordners: Sie wird dort nicht mitgezählt, und die Arbeit an ihr ändert nicht das *Last modified* des Ordners. Die Kopie folgt dem Buch, wenn Sie es verschieben, während der Lauf pausiert ist.
Das Übernehmen des Ergebnisses verschiebt Ihr Buch nie.

Ein pausierter Lauf behält seine Kopie und arbeitet wieder an ihr, wenn Sie ihn fortsetzen. Ein Lauf, der *Fertig* ist oder den Sie gestoppt und behalten haben, behält sie, bis Sie
[sein Ergebnis übernehmen oder verwerfen](#reviewing-the-result). Ist der Lauf *Fehlgeschlagen*, verwerfen Sie sein Ergebnis oder werden seine Änderungen übernommen, wird die Kopie endgültig gelöscht, und der nächste Lauf
legt eine neue aus dem Buch an, wie es dann ist.
<a id="resuming-a-run"></a>

## Einen Lauf fortsetzen

Ein pausierter oder behaltener Lauf hält die Sperre für dein Buch nicht, du kannst das Buch also in der Zwischenzeit bearbeiten. Wenn du den Lauf mit **Fortsetzen** wieder aufnimmst, holt seine Arbeitskopie auf, was du getan hast:

- Was du geändert hast und der Agent nicht (ein Abschnitt, ein Lorebook-Eintrag, eine Einstellung, ein Tag ...), kommt in die Kopie. Ein Abschnitt, den du hinzugefügt hast, kommt ebenfalls hinein, und der Agent kann darauf aufbauen; was du gelöscht hast, wird in der Kopie gelöscht.
- Was du und der Agent beide zu unterschiedlichen Texten geändert habt, **bleibt so, wie der Agent es hat**: Nichts, was der Agent getan hat, geht verloren. Das ist ein [Konflikt](#reviewing-the-result), den du bei der Prüfung des Ergebnisses löst, mit beiden Texten vor Augen.
- Was du geändert hast und der Agent gelöscht hat, bleibt gelöscht, und was du gelöscht hast und der Agent geändert hat, bleibt in der Kopie; die Prüfung zeigt beides.

Dafür ist kein Klick nötig: Der Abgleich gehört zum Fortsetzen und dauert einen Moment (einige Sekunden, wenn du Hunderte von Elementen geändert hast). Der Zustand der Kopie davor wird als automatischer [Checkpoint](#checkpoints) gespeichert. Der Agent erfährt, was geschehen ist, unter den Namen, unter denen er die Elemente kennt, in einer Nachricht, wenn er weitermacht („Während der Lauf pausiert war, hat der Benutzer das Buch geändert ..."), und kann mit `get_sync_report` erneut danach fragen.

**Ein Konflikt verschwindet nicht von selbst.** Bei jedem Fortsetzen wird die Kopie erneut mit dem Buch verglichen, daher wird ein Konflikt bei jedem Fortsetzen erneut gemeldet, und auch der Agent wird erneut darüber informiert, bis du ihn löst: indem du deine Seite des Buchs änderst (auf den Text des Agenten oder zurück auf den früheren Stand) oder in der Prüfung.

**Eine Notiz beim Fortsetzen.** **Fortsetzen** öffnet ein kleines Fenster mit dem Feld *Notiz für den Agenten (optional)*. Was du dort schreibst, liest der Agent als Erstes, wenn er weitermacht, nach dem Bericht über die Änderungen, die du am Buch vorgenommen hast. Sie ist für einen Richtungswechsel gedacht („Lass das Lorebook in Ruhe", „Fang mit Kapitel 3 an") und funktioniert im Gegensatz zu einer Nachricht an eine Unterhaltung für jeden Lauf, auch für einen, der nicht auf deine Nachrichten wartet. Lass das Feld leer, um wie bisher fortzusetzen.

![Einen Lauf mit einer Notiz fortsetzen](../images/agent-resume.png)

<a id="reviewing-the-result"></a>

## Das Ergebnis prüfen

Wenn ein Lauf *Erledigt* ist (oder du ihn mit **Stoppen und das Ergebnis behalten** beendet hast), haben die Agentenzeile und die Konsole eine Schaltfläche **Änderungen prüfen**. Sie öffnet ein Fenster mit allem, was der Agent geändert hat, verglichen mit deinem Buch **so, wie es jetzt ist**, jeweils eine Zeile pro Änderung. Wenn der Agent Befunde gemeldet hat, stehen sie über den Änderungen (**Befunde (3)**), sodass auch eine Prüfung, die nichts geändert hat, etwas vorzuweisen hat:

![Das Ergebnis eines Laufs prüfen](../images/agent-review.png)

- **Buch:** sein Name, die Beschreibung, die Sprache, die Erzählperspektive, die Zeitform, der Stil, die Vorlagen, die Anzahl der aufbewahrten Versionen pro Abschnitt, seine Tags und die Daten, die eine Erweiterung im Buch ablegt (eine Handlungsbogen-Gliederung, der Figuren-Tracker).
- **Abschnitt:** ein Abschnitt, dessen Text, Anweisungen, Szenenbeschreibung, Perspektivfigur, anwesende Figuren oder Zusammenfassung der Agent geändert hat, ein Abschnitt, den er geschrieben hat, ein Abschnitt, den er gelöscht hat. Die Variablen, die eine Generierung zu einem Abschnitt speichert (und die Daten von Erweiterungen), werden mit ihm übernommen, als Feld **Daten**.
- **Lorebook** und **Eintrag:** ein Lorebook oder ein Eintrag, den der Agent angelegt, geändert (auch verschoben, umbenannt, mit anderen Tags oder anderen Unterbüchern) oder gelöscht hat.
- **Annotation:** eine [Notiz](books/annotations.md#annotations-and-agents) zu einer Textstelle eines Abschnitts, die der Agent angelegt, geändert (die Notiz, der Typ, der Status) oder gelöscht hat.

Hake die Zeilen an, die du willst, und wähle dann **Die gewählten Änderungen anwenden**. Die Schaltflächen über der Liste wählen **alle** aus, **keine**, **nur neue Abschnitte** (den neuen Zweig, den der Agent geschrieben hat, sonst nichts), **nur Annotationen** oder alles **ohne Konflikte**. Eine Zeile, die eine andere braucht (ein neuer Abschnitt braucht den Abschnitt, auf den er folgt, wenn dieser ebenfalls neu ist), nimmt sie mit, wenn du sie anhakst, und verliert ihre Nachfolger, wenn du den Haken entfernst. Klicke auf eine Zeile, um sie rechts zu sehen: den Text deines Buchs jetzt und den Text, der geschrieben wird, **den du vor dem Anwenden bearbeiten kannst**. Wenn du nichts schreibst, wird der Text des Agenten angewendet.

Dein Buch kann sich seit dem Start des Laufs geändert haben (du kannst es bearbeiten, sobald der Lauf nicht arbeitet). Was nur du geändert hast, steht nicht in der Liste und bleibt. Was ihr beide zu demselben Ergebnis geändert habt, ist keine Änderung. Was ihr beide zu **unterschiedlichen** Texten geändert habt, ist ein **Konflikt**: Er ist zunächst nicht angehakt, und wenn du ihn anhakst, ersetzt der Text, den du rechts siehst, den Text des Buchs. **Die Version des Buchs verwenden** setzt den Text des Buchs in das Feld (die Zeile ändert dann für dieses Feld nichts), **Die Version des Agenten verwenden** setzt den Text des Agenten wieder ein; oder schreibe das Ergebnis selbst. Eine Zeile, die nicht übernommen werden kann (der Abschnitt, auf den sie folgt, oder das Lorebook, in dem sie liegt, wurde aus deinem Buch gelöscht), weist darauf hin und kann nicht angehakt werden.

![Ein Konflikt in der Prüfung](../images/agent-review-conflict.png)

Unter den Texten zeigt **Unterschiede**, was sich **Wort für Wort** ändert: was jetzt nur im Buch steht, rot durchgestrichen, was nur im anzuwendenden Text steht, grün (es folgt dem, was du in das Feld schreibst). Bei einem Konflikt zeigt es außerdem, was der Agent geändert hat und was du seit dem Start des Laufs geändert hast, jeweils ausgehend vom Buch, wie es damals war, damit du sehen kannst, wer was getan hat. Eine Zeile, in der der Agent mehr als eine Sache geändert hat (ein Abschnitt, dessen Text und Szenenbeschreibung sich geändert haben, ein Eintrag mit neuem Inhalt und neuer Notiz), hat neben jeder Änderung ein Kästchen **Diese Änderung übernehmen**: Entferne bei einer den Haken, um die Zeile ohne sie anzuwenden; das Buch behält dann seinen eigenen Wert dieses Feldes. Die Stellung eines Abschnitts in der Geschichte gehört zum Abschnitt und hat kein Kästchen, und was der Agent angelegt oder gelöscht hat, wird als Ganzes übernommen oder gelassen. **In der Kopie anzeigen** (bei einer Zeile, die der Agent angelegt oder geändert hat) öffnet die [Kopie des Buchs](#the-copy-of-the-book) an diesem Abschnitt oder Eintrag, damit du ihn an seiner Stelle lesen kannst.

![Die Unterschiede eines Konflikts, Wort für Wort](../images/agent-review-differences.png)
<a id="data-that-extensions-keep-json"></a>

### Daten, die Erweiterungen speichern (JSON)

Erweiterungen speichern ihre eigenen Daten in einem Buch, in dessen Teilen, Lorebooks und Einträgen (eine Handlungsbogen-Gliederung, der Figurentracker, die Variablen einer Generierung). Es ist JSON, und die Überprüfung zeigt es **formatiert** an, mit der Zeile
**JSON-Daten zusammenführen** neben dem Text, der angewendet wird. Die Daten werden nicht als Ganzes übernommen: Was nur der Agent geändert hat, wird vom Agenten übernommen, was nur Ihr Buch geändert hat, bleibt, und was beide an **verschiedenen
Stellen** geändert haben, wird Stelle für Stelle zusammengesetzt. Ein Konflikt liegt nur dort vor, wo beide **dieselbe** Stelle auf unterschiedliche Werte geändert haben (die Reihenfolge der Schlüssel spielt keine Rolle); bis Sie entscheiden, wird dort die Version des Agenten verwendet.

**JSON-Daten zusammenführen** öffnet ein Fenster mit den Daten der drei Versionen, als Baum übereinandergelegt: *Beim Start des Laufs*, *Jetzt im Buch*, der *Agent* und das *Ergebnis* in je einer Spalte, mit einer Markierung dafür, was sich geändert hat
und wo (der Agent, das Buch, beide, ein Konflikt). Es werden nur die Stellen angezeigt, die sich geändert haben (entfernen Sie das Häkchen bei **Nur das Geänderte**, um alle zu sehen); eine Stelle wird erst geöffnet, wenn Sie sie öffnen, sodass auch ein großes Dokument kein Problem ist.

![Die Daten einer Erweiterung übereinandergelegt](../images/agent-json-merge.png)

- Wählen Sie eine Stelle aus und übernehmen Sie ihre Daten aus einer Version (**Die Version des Agenten verwenden**, **Die Version des Buchs verwenden**, **Die vom Start des Laufs verwenden**), wählen Sie **Weglassen** (der Schlüssel oder das Element ist nicht im Ergebnis) oder **Aus dem Inneren zusammensetzen** (die Stellen darin entscheiden, jede für sich). Ein Schlüssel oder ein Element, das nur eine Version hat, wird ins Ergebnis kopiert, indem Sie es aus dieser Version übernehmen. Wenn Sie ein ganzes Objekt oder eine ganze Liste aus einer Version übernehmen, setzt das Ihre Auswahl darin außer Kraft, aber nicht endgültig: Setzen Sie es erneut aus dem Inneren zusammen, und Ihre Entscheidungen sind wieder da.
- Die Elemente einer **Liste** haben keine Namen und werden deshalb danach zugeordnet, was sie sind: zuerst gleiche Daten, dann gleiches `uuid`, `id` oder `name`, dann die, die sich am ähnlichsten sehen, und was übrig bleibt, wird bei gleicher Anzahl und
  gleicher Art als geändert angenommen. Wenn die Vermutung falsch ist, können Sie ein Element in die Elemente jeder Version **Aufteilen** oder es einem anderen Element **Zuordnen zu …**, mit dem das erste keine Version gemeinsam hat.
- **Öffnen** (oder ein Doppelklick) arbeitet mit einer einzelnen Stelle: Der Pfad über dem Baum führt Sie wieder nach oben.
- Der Tab **Text** zeigt die Daten der geöffneten Stelle als Text: Die Daten des Agenten können Sie **bearbeiten**, die anderen nur lesen (das Buch, den Start des Laufs, das Ergebnis), und **Den Unterschied zu folgendem anzeigen** markiert, was sich Wort für Wort
  unterscheidet. Was Sie schreiben, wird als JSON geprüft, wenn Sie zum Baum zurückgehen, ändern, was angezeigt wird, eine andere Stelle öffnen oder das Ergebnis übernehmen; ist es kein gültiges JSON, bleiben Sie, wo Sie sind, und erfahren, was nicht stimmt, und nichts wird
  geändert. Gültiger Text ersetzt die Daten des Agenten an dieser Stelle, und alles darin wird erneut verglichen.
- **Von vorn beginnen** vergisst, was Sie entschieden und geschrieben haben; **Das Ergebnis übernehmen** übergibt das Ergebnis an die Überprüfung, wo es der Text ist, der angewendet wird (die Zeile bleibt so, wie Sie sie hinterlassen haben, solange die Überprüfung geöffnet ist).

Die Überprüfung hat für ein solches Feld außerdem **Die Version des Agenten verwenden** und **Die Version des Buchs verwenden**, um eine der beiden unverändert zu übernehmen, und **Von vorn beginnen**, um zu den zusammengesetzten Daten zurückzukehren.

![Die Daten der Handlungsbogen-Gliederung in der Überprüfung, mit JSON-Daten zusammenführen](../images/agent-review-json.png)

Ein Lorebook, das andere Bücher verwenden, ist als **Geteilt** markiert: Die Änderung geht an das Lorebook selbst, sodass die anderen Bücher sie ebenfalls erhalten. Es beginnt ohne Häkchen.

Das Anwenden geschieht am Buch **an Ort und Stelle**: Die Teile behalten ihre Adressen, andere Bücher behalten ihre Verknüpfungen zu einem Lorebook, und was der Agent gelöscht hat, kommt in den Papierkorb. Zuerst wird eine **Sicherung des Buchs, wie es war**, angelegt
(sie befindet sich unter den Sicherungen des Buchs, samt seinen Lorebooks), und die Änderungen werden alle zusammen oder gar nicht vorgenommen. **Den Zweig anzeigen, auf dem der Agent geendet hat** schaltet das Buch außerdem auf den Zweig um, auf dem der Agent war, wenn dieser
unter dem ist, was Sie angewendet haben. Die Zusammenfassungen von Teilen, die bearbeitet wurden, gelten als veraltet, wie nach einer Bearbeitung von Hand; die eigenen Zusammenfassungen des Agenten werden unverändert übernommen.

Wenn die Änderungen angewendet sind, hat der Lauf den Status *Angewendet*, und seine Kopie und seine Kontrollpunkte werden gelöscht. **Das Ergebnis verwerfen** wirft die Kopie weg und lässt das Buch, wie es ist. Solange Sie keines von beidem tun, hat der Agent einen unfertigen Lauf und
kann keinen weiteren starten.

<a id="the-copy-of-the-book"></a>

### Die Kopie des Buchs

Der Tab **Buchkopie** zeigt das Buch, an dem der Agent arbeitet, zum Lesen: die **Geschichte**, jeweils einen Zweig (wählen Sie den Zweig oben aus; jeder Teil mit seiner Nummer, der Variante, die er unter den anderen nach demselben Teil ist, seinen Wörtern, Szenenbeschreibung,
Erzählperspektive und, eingeklappt, seinen Anweisungen und seiner Zusammenfassung) und die **Lorebooks** mit ihren Einträgen (wählen Sie einen aus, um Inhalt, Notiz, Tags und Einstellungen zu sehen). Es ist kein Fenster auf Ihr Buch: Nichts darin lässt sich ändern, von der Kopie wird keine Sicherung
angelegt, und keine Erweiterung sieht ein geöffnetes Buch. Sie wird gelesen, wenn Sie den Tab öffnen und wenn Sie **Aktualisieren** drücken, auch während der Agent arbeitet, sodass sie zeigt, was der Agent bisher geschrieben hat. Sie ist vorhanden, solange der Lauf seine Kopie hat
(nicht mehr, nachdem das Ergebnis angewendet oder verworfen wurde).

![Der Tab Buchkopie](../images/agent-book-copy.png)

<a id="diagnostics"></a>

### Diagnose

Der Tab **Diagnose** zählt anhand des Protokolls, was der Lauf getan hat, um herauszufinden, was ein Agent von seinen Werkzeugen und seinem Prompt braucht. Er funktioniert für jeden Lauf, auch für einen alten (wählen Sie ihn zuerst unter **Läufe** aus), und wird erstellt, wenn Sie den Tab öffnen und wenn Sie **Aktualisieren** drücken.

![Der Tab Diagnose](../images/agent-diagnostics.png)

- **Übersicht**: Runden und Aufrufe, wie viele Aufrufe fehlgeschlagen sind, die Zeit des Modells, der Aufrufe und der Pausen (eine Lücke von 30 Minuten oder mehr zwischen zwei Schritten ist eine Pause, keine Arbeit), der Kontext auf dem Höchststand und am Ende, die Tokens, Verdichtungen, Ihre Nachrichten und die Hinweise, die der Runner dem Agenten gegeben hat (ein nicht lesbarer Aufruf, zu viele Aufrufe, ein voller Kontext).
- **Werkzeuge**: für jedes Werkzeug die Aufrufe, die Fehler, die Ergebnisse, die abgeschnitten wurden, wie oft es der einzige Aufruf einer Runde war, die Zeichen, die der Agent geschrieben hat, wie viele Aufrufe einen Text als `@file:` oder `@result` übergeben haben, wie viele einen langen Text (300 Zeichen oder mehr) ausgeschrieben haben und wie viele davon ihn aus einem Ergebnis kopiert haben, das der Agent gerade erhalten hatte, die Tokens seiner Ergebnisse (ungefähr, aus den Zeichen), der Anteil an allen Ergebnissen, das längste Ergebnis und die Zeit.
- **Was die Anfragen gemeldet haben**: wird aufgezeichnet, während der Lauf arbeitet, also nur für Läufe, die nach der Einführung dieser Funktion gemacht wurden (ein älterer Lauf meldet, dass er keine hat): wie lange die Anfragen auf das erste Wort gewartet haben (der Server liest den Prompt, eine kurze Zeit bedeutet also, dass sein Cache warm war), wie lange das Schreiben der Antworten gedauert hat und wie viele Tokens pro Sekunde, wie viel vom Prompt der Server nicht erneut gelesen hat (der Cache; llama.cpp und OpenAI melden ihn), wie viel von den Antworten Reasoning war, warum die Antworten endeten (`length` bedeutet, dass das Limit einer Antwort sie abgeschnitten hat), die Aufrufe, die das Modell geschrieben hat und die nicht ausgeführt wurden (Wiederholungen, die Limits, die Batch-Richtlinien), die Zeit, die die Anfragen auf einen Platz gewartet haben, die geschriebenen Zusammenfassungen und was sie gekostet haben, und dasselbe für jeden Block von 25 Runden.
- **Was das Modell geschrieben hat**: die Zeichen der Argumente, des Textes neben den Aufrufen und des Reasonings, insgesamt und für jeden Block von 25 Runden mit der Zeit des Modells, um zu sehen, wohin seine Ausgabe geht und ob es irgendwann aufgehört hat, `@file` zu verwenden. **Längste Argumente** zeigt den Anfang der größten Aufrufe, mit dem Pfad bei einem Dateiwerkzeug.
- **Durch ein Muster verlorene Runden**: dasselbe Werkzeug, das Runde für Runde aufgerufen wird (dreimal oder öfter), markiert, wenn direkt davor eine Suche stattfand; und die Aufrufe, die mit denselben Argumenten erneut gemacht wurden. Sie zeigen, wo ein Werkzeug, das viele Elemente aufnimmt, oder mehr Aufrufe in einer Antwort Runden sparen würden.
- **Fehler** mit den Argumenten des ersten Aufrufs, der die jeweilige Meldung erhalten hat (um zu sehen, was das Modell gesendet hat, als ein Aufruf fehlschlug), die **größten Ergebnisse**, die **langsamsten Runden**, die **Verdichtungen** und die **Unter-Agenten** mit den Werkzeugen, die jeder aufgerufen hat.

**Herunterladen** gibt den Bericht als Markdown, **JSON herunterladen** als JSON, **Kopieren** legt das Markdown in die Zwischenablage. Die Zeiten sind die Abstände zwischen den gespeicherten Zeilen und daher ungefähr: Die Zeit einer Antwort schließt das Warten auf einen freien Platz beim Modell ein.
<a id="the-context"></a>

### Der Kontext

Der Tab **Kontext** zeigt, was das Modell mit seiner **nächsten Anfrage** liest, in seine Bestandteile zerlegt. So sehen Sie, wohin die Token gehen, und können einen Agenten untersuchen, der sich seltsam verhält. Die Ansicht wird erstellt, wenn Sie den Tab öffnen und wenn Sie auf **Aktualisieren** drücken (nicht, während der Lauf arbeitet: Es werden die Token jedes Teils gezählt).

- Drei Diagramme: die **Arten von Teilen** im Verhältnis zur Grenze des Kontexts (der Prompt des Agenten, Ihre Anweisungen, die Notizen des Runners, die Werkzeugdefinitionen, die Zusammenfassung einer Verdichtung, Ihre Nachrichten, die Antworten des Agenten, die Ergebnisse seiner Aufrufe und der freie Platz), **jeder Teil in der Reihenfolge, in der er gesendet wird** (ein Balken für jeden, in der Farbe seiner Art: Ein Werkzeug mit riesiger Beschreibung oder ein Ergebnis, das den Kontext füllt, fällt sofort auf), und der **Kontext bei jeder Antwort des Modells**: ein gestapelter Balken dessen, woraus er bestand (dieselben Arten, geschätzt), die Größe, die das Modell **gemeldet** hat, als Linie und die Grenze als gestrichelte Linie. Wo die Linie über den Balken liegt, hat das Modell mehr gezählt als geschätzt (Bilder, das Format des Anbieters); ein Balken, der fällt, ist eine Verdichtung oder ein Zurückspulen.
- Eine **Tabelle der Teile** mit Art, Name, Token und Anteil am Kontext. Wählen Sie eine Zeile, um **genau den Text zu lesen, der dem Modell gesendet wird** für diesen Teil: einen Abschnitt der Systemnachricht, die Beschreibung und die Parameter eines Werkzeugs, eine Nachricht, die Argumente eines Aufrufs oder das Ergebnis eines Aufrufs.
- **Herunterladen** gibt den ganzen Kontext als eine Markdown-Datei aus (die Systemnachricht mit ihren Abschnitten, jedes Werkzeug mit Beschreibung und Schema, die Unterhaltung Nachricht für Nachricht, jeder Text in einem Codeblock), **Kopieren** legt denselben Text in die Zwischenablage.

![Der Tab Kontext](../images/agent-context.png)

Die Größen der Teile sind Schätzungen; die Zahl, die das Modell gemeldet hat, ist die tatsächliche (die Anfrage und ihre Antwort). Im Diagramm der Antworten sind der Prompt, die Anweisungen und die Werkzeuge so, wie sie jetzt sind (eine ältere Antwort kann andere gehabt haben, wenn Sie sie geändert haben); die Unterhaltung ist so, wie sie damals war: Eine Zusammenfassung ersetzte, was davor lag, und was ein Zurückspulen übersprungen hat, fehlt in den späteren Antworten (eine Verdichtung, die selbst zurückgespult wurde, kommt nicht wieder; die Balken danach sind etwas zu klein). Die Systemnachricht und die Werkzeuge sind die, die die nächste Anfrage verwenden würde, sodass sich eine Änderung des Prompts, der Anweisungen oder der erlaubten Befehle sofort zeigt. Die Nachrichten sind das Protokoll, wie es gespeichert ist, ohne das, was ein Fortsetzen hinzufügt (ein „weiter“, die Antworten auf Aufrufe, die eine Unterbrechung offen gelassen hat). Das Reasoning gehört nicht zum Kontext (es wird dem Modell nicht zurückgesendet), und Bilder erscheinen als ihre Dateinamen. Was eine Verdichtung ersetzt hat, gehört ebenfalls nicht zum Kontext; der Tab **Lauf** und der Download unter **Läufe** haben es noch.

## Checkpoints

Ein **Checkpoint** ist ein Wiederherstellungspunkt der Arbeitskopie des Laufs (die Teile, Zusammenfassungen, Lorebooks und die Daten der Erweiterungen, mit den Handles, die der Agent erhalten hat) und des
Arbeitsbereichs des Agenten, damit eine Aufgabe, die schiefgegangen ist, rückgängig gemacht werden kann: Der Agent geht mit `checkpoint_restore` zurück, oder Sie tun es im Tab **Checkpoints** der Konsole. Wer sie erstellt:

- **Start des Laufs**, erstellt, wenn der Lauf beginnt. Er wird nie überschrieben.
- **Automatisch**, erstellt vom Lauf vor einer Runde, in der der Agent etwas aufruft, das das Buch oder den Arbeitsbereich ändern könnte (ein Befehl, der nicht bloß liest, oder ein Dateiwerkzeug, das schreibt), und nur, wenn sich seit dem letzten Checkpoint etwas
  geändert hat. Die letzten fünf werden behalten; der älteste verschwindet, wenn ein neuer erstellt wird.
- **Absichtlich erstellt**, vom Agenten mit `checkpoint` (ihm wird gesagt, vor einem riskanten Schritt einen zu erstellen) oder von Ihnen mit **Einen Checkpoint speichern**. Sie bleiben, bis sie gelöscht werden.

![Der Tab Checkpoints](../images/agent-checkpoints.png)

Alle Checkpoints eines Laufs teilen sich eine **Quote**, die der Administrator in der [Berechtigung](administration/permissions.md#settings-of-a-permission) festlegt (100 MB, wenn leer). Ein Teil davon ist für die automatischen reserviert, damit der
Agent nicht alles aufbrauchen kann; ein absichtlich erstellter Checkpoint, der nicht hineinpasst, wird **abgelehnt**, es wird nichts hinter dem Rücken dessen gelöscht, der ihn angefordert hat. Der Agent erhält dann die Liste und löscht, was er nicht braucht
(nicht den Checkpoint vom Start und nicht den neuesten); Sie können im Tab jeden löschen. Jeder ist ein Archiv (ein ZIP des Buchs als JSON, der Paare und der Dateien des Arbeitsbereichs), das Sie **herunterladen** können.

**Wiederherstellen** erstellt die Arbeitskopie aus dem Checkpoint neu: Es ist eine neue Kopie, die alte wird gelöscht, der Arbeitsbereich ist der gespeicherte (Dateien, die danach geschrieben wurden, sind weg), und die Handles des Agenten für die Elemente,
die damals vorhanden waren, funktionieren weiter. Der Zustand davor wird zuerst als automatischer Checkpoint gespeichert, wenn Platz ist, sodass sich ein Wiederherstellen zurücknehmen lässt. Ein Wiederherstellen dauert ungefähr so lange wie der Start eines Laufs (eine halbe Minute bei einem Buch
mit zweitausend Teilen). Sie können wiederherstellen, solange der Agent nicht arbeitet; der Agent stellt sich zwischen zwei Runden selbst wieder her und erfährt, was zurückgekommen ist. Die Checkpoints verschwinden, wenn der Lauf seine Kopie freigibt.

**Zurückspulen** ist ein Wiederherstellen, das auch die *Unterhaltung* zurücknimmt. Ein Wiederherstellen allein lässt den Agenten sich an Arbeit erinnern, die nicht mehr im Buch ist; ein Lauf, den Sie in eine andere Richtung schicken wollen, braucht daher ein Zurückspulen: Die Arbeitskopie und der Arbeitsbereich gehen auf den Checkpoint zurück, die Nachrichten nach der Stelle, an der der Checkpoint erstellt wurde, werden im Protokoll grau dargestellt (Sie können sie weiterhin lesen, und der Export enthält sie) und der Agent liest sie nicht mehr, und ein Hinweis sagt dem Agenten, was geschehen ist, damit er die Arbeit erneut ausführt, falls sie noch nötig ist. Der Lauf muss pausiert oder gestoppt sein (pausieren Sie zuerst einen Agenten, der auf Sie wartet); danach setzen Sie ihn mit **Fortsetzen** fort, und er macht beim Hinweis weiter. Auf einen Checkpoint kann nur zurückgespult werden, solange seine Stelle in der Unterhaltung noch Teil von ihr ist: Nach einem Zurückspulen auf einen früheren Checkpoint können die späteren (der rückgängig gemachten Unterhaltung) nur wiederhergestellt werden. Ein Checkpoint, der vor der Einführung des Zurückspulens erstellt wurde, kennt seine Stelle nicht und kann nur wiederhergestellt werden. Was eine Verdichtung nach dem Checkpoint getan hat, wird mit dem Zurückspulen rückgängig gemacht; der Agent liest die Nachrichten, die die Verdichtung ersetzt hatte, wieder.

**Zu einer Nachricht zurückgehen.** Sie müssen keinen Checkpoint wählen: Jede Nachricht, die Sie an den Agenten geschrieben haben, hat im Protokoll des Tabs **Lauf** darunter eine Schaltfläche **Zurückspulen**. Sie nimmt die Unterhaltung auf den Stand vor dieser Nachricht zurück: Der Agent vergisst die Nachricht und alles danach, und die Arbeitskopie und der Arbeitsbereich gehen auf den neuesten Checkpoint zurück, der vor ihr erstellt wurde (der Runner erstellt vor jeder Runde, die etwas ändert, einen, daher liegt er meist direkt an der Nachricht). Der Zustand eines Laufs ist nur an seinen Checkpoints bekannt; ist der nächstgelegene älter als die Nachricht, werden auch die Nachrichten zwischen diesem Checkpoint und Ihrer vergessen; die Bestätigung nennt, um welchen Checkpoint es sich handelt und wie viele Nachrichten wegfallen. Die vergessenen Nachrichten bleiben grau im Protokoll. Die Schaltfläche funktioniert, während der Agent auf Sie wartet (er wird dafür pausiert), pausiert ist oder gestoppt und aufbewahrt wurde; solange der Agent arbeitet, ist sie deaktiviert. Danach setzen Sie den Lauf mit **Fortsetzen** fort, und er macht beim Hinweis weiter.
<a id="creating-and-editing-an-agent"></a>

## Einen Agenten erstellen und bearbeiten

**Neuer Agent** öffnet dasselbe Fenster wie **Bearbeiten**:

![Das Fenster eines neuen Agenten](../images/agent-dialog.png)

| Feld | |
|---|---|
| **Name** | Erforderlich. |
| **Aktiviert** | Ein deaktivierter Agent kann nicht gestartet werden; seine vorhandenen Läufe bleiben unberührt. |
| **Buch** | Das Buch, an dem der Agent arbeitet, erforderlich. Angeboten werden nur Bücher, die noch keinen Agenten haben, und das Buch eines Agenten lässt sich später nicht mehr ändern. Ein [Lorebook-Agent](#lorebook-agents) hat hier stattdessen **Lorebook**, mit denselben Regeln. |
| **Modell**, **Protokolle** | Das Modell und das Protokoll, mit denen der Agent spricht. Entweder beides oder keines; ein Agent ohne sie kann nicht gestartet werden. |
| **Das Buch mit dem Modell des Agenten schreiben** | Ein (Standard): Die Befehle, die ein Modell haben und etwas schreiben – die nächste Runde, Swipes, Zusammenfassungen und die Befehle von Erweiterungen wie dem Lore Generator und dem Arc Outline –, verwenden das oben genannte Modell, welches Modell Ihr Buch auch hat. Aus: Sie verwenden das Modell Ihres Buches (ein Befehl einer Erweiterung greift auf Ihr Standardmodell aus den [Einstellungen](account.md) zurück, wenn das Buch keines hat). So mischen Sie Modelle: ein starkes, das denkt, und ein günstigeres oder sprachgewandteres, das schreibt. Ein Befehl kann trotzdem ein anderes Modellprofil des Agenten nennen. |
| **Aufrufe in einer Antwort** | Wie viele der Aufrufe, die der Agent in einer Antwort schreibt, ausgeführt werden. *Alle zusammen, Stapelrichtlinien ignorieren*: jeder Aufruf (am schnellsten). *Zusammen, als „Allein“ markierte Befehle für sich* (Standard): Die Aufrufe werden zusammen ausgeführt, aber ein Befehl, dessen Spalte **Stapel** *Allein* anzeigt, weil er ein Modell aufruft, wird in einer eigenen Antwort ausgeführt, und der Agent wird darüber informiert. *Ein Aufruf je Antwort*: Nur der erste Aufruf wird ausgeführt, und der Agent schreibt den nächsten, nachdem er das Ergebnis gelesen hat; langsamer (jeder Aufruf ist eine eigene Runde, mit dem Denken des Modells), aber er kann auf jedes Ergebnis reagieren. Ein **Fehler beendet die Antwort immer**, in jedem Modus: Die Aufrufe nach dem fehlgeschlagenen werden nicht ausgeführt (sie werden mit „nicht ausgeführt, weil ein früherer Aufruf fehlgeschlagen ist“ beantwortet), und der Agent liest zuerst den Fehler. |
| **Das Modell sieht Bilder** | Haken Sie es an, wenn das Modell Bilder verarbeitet (die API des Modells verrät das nicht, also sagen Sie es). Der Agent hat dann `view_image`, und Sie können Ihren Nachrichten Bilder anhängen; ohne diese Option bekommt er nie ein Bild. |
| **Sprache** | Die Sprache von allem, was der Agent liest: die Beschreibungen seiner Befehle, deren Ergebnisse und Fehler sowie die eingebauten Texte des Laufs (sein Standard-Systemprompt, die Hinweise des Laufs, der Verdichtungsprompt), sofern es sie in dieser Sprache gibt (Englisch, Japanisch, Chinesisch); die [Prompt-Sprache](account.md#prompt-language) Ihrer Einstellungen gilt nicht für Agenten. Englisch ist der Standard und die sicherste Wahl, denn die Befehle und ihre Parameter sind unabhängig von der Sprache englisch (die Beschreibungen in einer anderen Sprache mischen beides), und Modelle, vor allem kleine, nutzen Werkzeuge auf diese Weise zuverlässiger. Die Liste enthält die in der Anwendung installierten Sprachen (eine Erweiterung kann eine hinzufügen, wie die chinesische Lokalisierung). Sie hat **nichts mit der Sprache des Buches zu tun**: Der Agent soll den Text des Buches in der Sprache des Buches schreiben, die er mit `get-book-info` lesen kann. Ein Lauf behält die Sprache, mit der er gestartet wurde; eine Änderung gilt für den nächsten Lauf. |
| **Destruktive Befehle** | Was geschieht, wenn der Agent einen Befehl will, der Daten ändert oder entfernt: *Ausführen*, *Erst fragen* (ein [Fenster](#asking-you) bittet Sie um Zustimmung) oder *Ablehnen*. |
| **Maximale Runden**, **Token-Budget eines Laufs**, **Context limit** | Optionale Grenzen eines Laufs. Die Grenze, die Ihr Administrator Ihnen gesetzt hat, gilt in jedem Fall. |
| **Maximale Anzahl Unteragenten** | Wie viele [Unteragenten](#sub-agents) der Agent gleichzeitig arbeiten lassen kann, 0 bis 10. Leer oder null bedeutet keine. |
| **Modelle für Unteragenten** | Die [Modelle](#models-for-sub-agents), auf denen ein Unteragent laufen kann, und ob er auf dem Hauptmodell laufen darf. |
| **Compact at (% of context)** | Wenn der Kontext des Modells diesen Anteil seiner Grenze überschreitet und der Agent [seine Arbeit](#running-a-command-yourself) nicht selbst verdichtet hat, übernimmt das der Lauf: Der Agent schreibt die Zusammenfassung seiner früheren Arbeit, die diese ersetzt. Leer entspricht 90, null heißt nie (der Lauf hält dann an, wenn der Kontext voll ist), sonst 50 bis 99. |
| **Systemprompt** | Was dem Agenten als Rolle vorgegeben wird. Lassen Sie das Feld leer, folgt der Agent dem Standard – Ihrem aus den [Einstellungen](account.md#templates), sonst dem Ihres Administrators, sonst dem eingebauten –, der grau angezeigt wird. Das Info-Symbol enthält **Standardvorlage einfügen**, das den Standard einträgt, damit Sie eine Kopie davon bearbeiten können; leeren Sie das Feld wieder, um dem Standard zu folgen. |
| **Verdichtungsprompt** | Was der Agent gefragt wird, wenn Sie ihn [`/compact`](#running-a-command-yourself): die Zusammenfassung zu schreiben, die seine frühere Arbeit ersetzt. Leer folgt dem Standard, wie beim Systemprompt, mit demselben Info-Symbol. |
| **Anweisungen (agents.md)** | Ihre Anweisungen an den Agenten, die in jedem Lauf seinem Prompt hinzugefügt werden. Der Agent kann sie lesen, aber nie ändern. Leer folgt Ihrem Standard aus den [Einstellungen](account.md#templates), falls Sie einen haben (er wird grau angezeigt), sonst gibt es keine. Das Info-Symbol enthält **Standardvorlage einfügen**, das Ihren Standard einträgt, damit Sie eine Kopie davon bearbeiten können. Darunter sagt eine Zeile, was der Prompt, die Anweisungen und die angehakten Befehle in **jeder Anfrage** wiegen, in Token (eine Schätzung, zusätzlich zu den Werkzeugen für Dateien und für den Lauf und den Hinweisen des Runners). |
| **Erlaubte Befehle** | Siehe unten. |

![Die Prompts des Agenten und die Hinweise der Standardvorlage](../images/agent-dialog-prompts.png)

<a id="allowed-commands"></a>

### Erlaubte Befehle

Dem Agenten werden nur die Befehle angeboten, die Sie anhaken. Die Tabelle listet jeden Befehl mit seiner Wirkung (*Destruktiv* ändert oder entfernt
Daten, *Nicht destruktiv* liest nur oder fügt hinzu). Das Feld **Auswahl** hakt viele auf einmal an: **Alle**, **Keine** oder **Alle nicht destruktiven**
(der Standard für einen neuen Agenten), oder eine Rolle; wenn Sie selbst einen Befehl anhaken, wird die Auswahl zu *Benutzerdefiniert*. Das Feld **Befehle suchen** über der Tabelle zeigt nur die Befehle, die alle eingegebenen Wörter enthalten (in beliebiger Reihenfolge, im Namen oder in der Beschreibung); die Auswahl gilt weiterhin für alle Befehle, auch die ausgeblendeten. Befehle, die eine Erweiterung mitbringt, bleiben erlaubt,
wenn die Erweiterung nicht geladen ist, Sie sehen sie nur nicht. Die Spalte **Stapel** gibt an, ob der Befehl *Zusammen* mit anderen Aufrufen in einer Antwort verwendet wird oder *Allein* (ein Befehl, der ein Modell aufruft, wie `next`, `swipe`, `regenerate`, `redraft-part`, `generate-annotation` oder die Verdichtung, ist allein; siehe **Aufrufe in einer Antwort** unten). Die Größe aller Spalten lässt sich ändern. Die Spalte **Tokens** gibt an, was die Definition des Befehls (sein Name, seine Beschreibung und seine Parameter) zu jeder Anfrage des Agenten beiträgt, und
die Zeile unter den Anweisungen addiert die angehakten: Der gesamte Satz umfasst etwa 20 000 Token, sodass eine kleinere Auswahl (eine Rolle) mehr Platz im Kontext für die Arbeit lässt.

![Die erlaubten Befehle, mit den Rollen des Feldes Auswahl](../images/agent-commands.png)

Die Rollen sind Befehlssätze für eine Aufgabe. Alle können das Buch und die Lorebooks lesen (jeden Befehl, der nur liest, auch die von Erweiterungen), und keine kann Daten entfernen:

| Rolle | Außer Lesen |
|---|---|
| **Auditor** | Nichts: Kontinuitätsprüfungen, Prüfungen von Namen und Begriffen, Berichte. |
| **Lore-Hüter** | Erstellt und aktualisiert Lorebook-Einträge und Lorebooks, ihre Tags und Unter-Lorebooks. |
| **Lektor** | Bearbeitet Teile und hängt Text an sie an, setzt ihre Felder, pflegt die Zusammenfassungen (lässt sie auch vom Modell neu schreiben) sowie die Buchinformationen und Tags. |
| **Entwerfer** | Fügt Teile und Verzweigungen hinzu, bearbeitet und hängt an, lässt das Modell die nächste Runde schreiben (`/next`, `/swipe`), pflegt die Zusammenfassungen, erstellt und aktualisiert Lorebook-Einträge zu dem, was es erfindet. |

Jeder angehakte Befehl fügt seine Definition zu jeder Anfrage hinzu, daher ist eine Rolle auch der günstigste Weg zu einem kleinen Prompt für ein schwaches Modell.
<a id="on-a-phone"></a>

## Auf dem Smartphone

Das Smartphone-Layout zeigt im Menü die Tabs **Buch-Agenten** und **Lorebook-Agenten**, für Nutzer, die Agenten verwenden dürfen, und neben ihren Namen die Anzahl der Agenten, die dich brauchen. Jeder Agent ist eine Karte mit seinem Namen, seinem Zustand und den Schaltflächen der Tabelle (sie werden auf mehrere Zeilen umgebrochen). Die Fenster – die Konsole, die Prüfung, die Einstellungen des Agenten – füllen den Bildschirm, und die Prüfung zeigt die Tabelle über den Details des Eintrags. Alles funktioniert wie am Desktop, nur kleiner. Die Konsole ist für den Daumen aufgebaut:

![Der Tab „Agenten“ auf dem Smartphone](../images/phone-agents.png)

![Die Konsole auf dem Smartphone](../images/phone-agent-console.png)

![Der Tab „Agenten“ auf dem Smartphone](../images/phone-agents.png)

![Die Konsole auf dem Smartphone](../images/phone-agent-console.png)

- **Die Tabs sind Symbole** (Lauf, Läufe, Arbeitsbereich, Checkpoints, Kontext, Buchkopie, Unter-Agenten, Diagnose); der Titel des Fensters nennt den geöffneten Tab.
- **Pause, Pause now, Resume, Finish und Stop sind Symbolschaltflächen am unteren Rand, und es werden nur die angezeigt, die gerade benutzt werden können**; **Review changes** behält seine Worte, denn darauf wartet ein beendeter Lauf. **Refresh** und **Close** sind Symbole in der Kopfzeile.
- **Das Nachrichtenfeld hat nur eine Zeile**, mit den Symbolen **Senden** und **Bild anhängen** daneben. Die **Befehlszeile** (das Terminal-Symbol) bleibt verborgen, bis du sie öffnest, damit die Tastatur nicht unnötig das Protokoll verdeckt. Die Nachrichten des Protokolls nutzen die ganze Breite.
- **Tabellen sind Listen aus Karten**: Ein Lauf, ein Checkpoint, ein Befehl in den Einstellungen des Agenten, ein Eintrag der Prüfung zeigen jeweils ihren Namen und Zustand, darunter die Details und ganz unten ihre Schaltflächen, statt Spalten. Die Dateien des Arbeitsbereichs zeigen ihre Größe unter dem Namen, und die Werkzeugleiste des Arbeitsbereichs besteht aus Symbolen. Die Kontexttabelle behält Nummer, Name und Tokens; Typ und Anteil eines Teils stehen unter dem Text des Teils, den du auswählst.

- **Die obere Leiste zeigt, wer auf dich wartet.** Solange das Menü geschlossen ist, zählt eine rote Zahl in der oberen Leiste (neben dem Titel des geöffneten Bereichs) die Agenten, die dich brauchen, so wie es die Markierungen an den Tabs **Buch-Agenten** und **Lorebook-Agenten** im Menü tun; tippe darauf, um zum Tab der wartenden Agenten zu gelangen (zuerst die Buch-Agenten). Sie ist verborgen, wenn niemand wartet, solange das Menü geöffnet ist und in den beiden Tabs selbst.
- **Zwischen den Bereichen wischen.** Ein Wischen zur Seite über dem Inhalt führt zum nächsten Bereich des Menüs (Wischen nach links) oder zum vorherigen (nach rechts). Es bewirkt nichts bei geöffnetem Menü oder solange die Anwendung die Navigation sperrt, und eine Berührung, die in einem Textfeld, einer Tabelle oder etwas seitlich Scrollbarem beginnt, wird diesem überlassen.

Für lange Arbeit mit dem Protokoll oder der Prüfung ist ein größerer Bildschirm trotzdem bequemer.

<a id="cloning"></a>

## Klonen

**Clone** fragt nach einem Namen und einem Buch, das keinen Agenten hat (bei einem Lorebook-Agenten nach einem Lorebook, das keinen hat), und kopiert die Definition des
Agenten und seine Dateien (nicht seine Läufe) in einen neuen Agenten dieses Buches. Du kannst so viele Agenten, Klone eingeschlossen, haben, wie dein Administrator erlaubt (fünf, sofern er keine andere Zahl festlegt);
an der Grenze sind **Neuer Agent** und **Clone** abgeschaltet und nennen den Grund.

![Einen Agenten klonen](../images/agent-clone.png)

<a id="lorebook-agents"></a>

## Lorebook-Agenten

Ein **Lorebook-Agent** arbeitet an einem deiner Lorebooks und dessen Unter-Lorebooks, nicht an einem Buch: Er räumt das Lore auf, führt Einträge zum
selben Thema zusammen, teilt solche, die mehrere Themen vermischen, ergänzt Fehlendes anhand deiner Angaben, kopiert ein Lorebook, um eine Variante zu beginnen, und
so weiter. Du erstellst und startest ihn im Tab **Lorebook-Agenten**, und alles Weitere ist wie bei einem Agenten eines Buches: der Lauf, die
[Konsole](#the-console), die [Checkpoints](#checkpoints), die [Prüfung](#reviewing-the-result) und die [Sperre](#the-book-is-locked).

- **Sein Lorebook.** Ein Lorebook hat höchstens einen Agenten, und das Lorebook eines Agenten lässt sich später nicht ändern. Es kann das Lorebook eines Buches,
  ein Unter-Lorebook davon oder ein Lorebook sein, das kein Buch verwendet; der Agent arbeitet daran und an allen seinen Unter-Lorebooks. Ein Buch-Agent eines Buches, das
  das Lorebook verwendet, und der Lorebook-Agent können nicht gleichzeitig laufen: Der zweite wird abgewiesen, solange der erste es sperrt.
- **Seine Kopie.** Der Lauf arbeitet an einer verborgenen Kopie des Lorebooks und seiner Unter-Lorebooks. Sie enthält keine Geschichte: Der Tab
  **Lorebook-Kopie** der Konsole zeigt nur die Lorebooks.
- **Seine Befehle.** Ihm werden die Befehle der Lorebook-Agenten angeboten: standardmäßig die der Lorebooks (Auflisten, Lesen, Suchen,
  Erstellen, Aktualisieren, Verschieben, Kopieren, Zusammenführen und Löschen von Einträgen und Lorebooks, ihrer Tags und Unter-Lorebooks) und die Lorebook-Befehle
  von Erweiterungen (etwa die des Lore Generators). Ein Administrator kann weitere hinzufügen, die ohne Geschichte funktionieren, etwa
  die Namensgeneratoren, unter Admin → [Agent commands](administration/index.md). Die Liste der **Erlaubten Befehle** in seinem Fenster enthält nur diese.
- **Sein Prompt.** Ein leerer System-Prompt folgt einem eingebauten Prompt, der für Lorebooks geschrieben wurde (die Standard-Prompts deiner Einstellungen und des
  Administrators sind für Buch-Agenten gedacht und gelten daher nicht); auch deine Standardanweisungen gelten nicht. Er schreibt die Einträge in der
  Sprache der vorhandenen Einträge.
- **Das Ergebnis übernehmen.** Die Prüfung listet die Lorebooks und Einträge auf, die er geändert, hinzugefügt und gelöscht hat, und du übernimmst, was du
  willst, in das Lorebook. Es wird keine Sicherung eines Buches angelegt: Ein gelöschter Eintrag oder ein gelöschtes Lorebook kommt in den Papierkorb.
- **Das Löschen des Lorebooks** löscht seinen Agenten.

<a id="content-ratings"></a>

## Inhaltseinstufungen

Ein Agent erhält nur das Lore, das jedes Modell, mit dem er sprechen darf, erhalten darf: seine Modelle (das Hauptmodell und die seiner
[Unter-Agenten](#sub-agents)) sowie das Modell des Buches, wenn es kein eigenes verwendet. Die strengste
**Grenze der Inhaltseinstufung** unter ihnen entscheidet (siehe [Inhaltseinstufungen](lorebooks/lorebooks.md#content-ratings)). Die
Lorebooks mit einer Einstufung darüber bleiben unverändert in der Arbeitskopie, aber der Agent sieht sie nicht: Er kann sie weder auflisten noch lesen,
durchsuchen, ändern oder löschen, und die Prüfung zeigt keine Änderung an ihnen. Ein Agent, dessen Modelle keine Grenze haben, sieht
alles.

Dasselbe gilt für Einträge und [Abschnitte](lorebooks/entries.md#sections) mit einer Einstufung über der Grenze: Der Agent liest und
ändert nur die Abschnitte, die er sieht (`set-lore-section`, `rename-lore-section`, `delete-lore-section`; bei einem sichtbaren
Abschnitt auch `update-lore-entry`), die anderen bleiben unverändert, und er kann keinen Eintrag löschen, der Abschnitte hat, die er
nicht sieht. Wenn du die Änderungen übernimmst, ist jeder Abschnitt eines geänderten Eintrags ein eigenes Feld (sein Text und seine
Einstufung), sodass du einige Abschnitte übernehmen und andere auslassen kannst.

<a id="lore-notes-of-an-imported-book"></a>

## Lore-Notizen eines importierten Buches

Nachdem du ein Manuskript [importiert](books/story-editor.md#after-an-import) hast, bietet die Anwendung einen Agenten an, der das Lore des Buches erfasst:
**Take lore notes with an agent...** (derselbe Eintrag steht im Einstellungsmenü ⚙ einer Geschichte, **Analyse**). Zuerst fragt er nach:

![Die Frage vor dem Start des Agenten](../images/lore-notes-confirm.png)

Dann legt er einen Agenten
namens **Lore notes** für das Buch an, mit dem Modell und dem Protokoll des Buches, und startet ihn (seine Konsole öffnet sich).

- Er liest die Geschichte vom ersten bis zum letzten Teil, jeweils einige Teile auf einmal, und hält seine Notizen in den Dateien seines Arbeitsbereichs fest
  (Figuren, Orte, Dinge, Begriffe), damit er nach einer Pause weitermachen kann. Die Zusammenfassungen helfen ihm bei der Orientierung, die Teile sind seine Quelle.
- Danach schreibt er für jede Figur, jeden Ort, jedes Ding, jede Gruppe und jeden Begriff einen Eintrag in das Lorebook des Buches (ein Lorebook wird für das Buch angelegt,
  wenn es keines hat), mit den Namen, die die Geschichte verwendet, als Filter, in der Sprache des Buches. Er ergänzt Fakten in einem vorhandenen Eintrag und schreibt
  nichts doppelt.
- Er darf die Geschichte und die Lorebooks lesen und Einträge schreiben; er kann die Geschichte nicht ändern und nichts löschen.

Er ist ein Agent wie jeder andere: Das Buch ist [gesperrt](#the-book-is-locked), solange er arbeitet, er arbeitet an einer [Kopie](#the-working-copy), und was
er geschrieben hat, gehört dir erst, nachdem du es [geprüft](#reviewing-the-result) und übernommen hast. Lies die Einträge, bevor du das tust: Er weiß nur, was der
Text sagt, und ein langes Buch kostet viele Anfragen. Die Anweisungen sind die des Agenten (**Bearbeiten** zeigt sie, du kannst sie ändern, bevor du ihn erneut startest).
Er wird abgewiesen, wenn du keine Agenten verwenden darfst, wenn das Buch kein Modell hat und wenn das Buch bereits einen Agenten hat (ein Buch hat einen).
<a id="the-book-is-locked"></a>

## Das Buch ist gesperrt

Während ein Lauf eines Agenten arbeitet oder auf dich wartet, ist **sein Buch gesperrt**: Du kannst es lesen, aber nichts verändert es, sodass der Agent nie an Text arbeitet, der sich unter ihm bewegt. Die Bücherliste öffnet ein gesperrtes Buch nicht, sie sagt dir, welcher Agent es hält, und Generieren, Bearbeiten, Suchen und Ersetzen, Zusammenfassungen und das Löschen des Buches werden abgelehnt. Wähle **Pausieren** oder **Stopp** für den Lauf, um das Buch wieder zu bearbeiten; ein pausierter, gestoppter oder beendeter Lauf sperrt es nicht.

![Ein Buch, an dem ein Agent arbeitet, in der Bücherliste](../images/agent-locked-book.png)

Die **Lorebooks des Buches** werden mit ihm gesperrt: das Lorebook, das das Buch verwendet, und seine Sub-Lorebooks. Auf dem Tab „Lorebooks“ wird ein solches Lorebook so angezeigt wie auf einem Smartphone, als reiner Text und ohne Bearbeitungsmöglichkeit, mit einem Hinweis, welcher Agent es hält; **Aktualisieren** zeigt es wieder zum Bearbeiten an, nachdem du den Lauf pausiert oder gestoppt hast. Andere Lorebooks sind nicht betroffen. Ein Lauf eines [Lorebook-Agenten](#lorebook-agents) sperrt sein Lorebook und dessen Sub-Lorebooks auf dieselbe Weise.

<a id="agents-and-folders"></a>

### Agenten und Ordner

Ein Buch in einem [Ordner](books/folders.md), an dem ein Agent arbeitet, behält seinen Platz und seine Einstellungen: Einen darüberliegenden Ordner zu verschieben oder zu löschen sowie eine Einstellung zu ändern, die ein solcher Ordner weitergibt (Sprache, Vorlagen, Erzählperspektive, Zeitform, Stil, Prompts), wird unter Nennung des Buches und des Agenten abgelehnt. Das Umbenennen eines Ordners oder das Ändern seiner Beschreibung wird nicht abgelehnt. Ein pausierter, gestoppter oder beendeter Lauf gibt das Buch wieder frei.

![Das Lorebook eines Buches, an dem ein Agent arbeitet](../images/agent-locked-lorebook.png)
