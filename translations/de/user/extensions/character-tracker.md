---
label: Figuren-Tracker
order: 19
---

# Figuren-Tracker

Die Besetzung deines Buches in der Seitenleiste: eine Liste von Figuren mit Kurzbeschreibung, Notiz, Symbol und Farbe, die Beziehungen zwischen ihnen und eine Karte dieser Beziehungen. Ein Modell kann die Beziehungen anhand des Geschichtstextes aktuell halten.

<a id="the-characters-tab"></a>

## Der Tab „Figuren"

Die linke Seitenleiste des [Story-Editors](../books/story-editor.md) erhält neben *Outline* einen Tab **Figuren**. Über der
Liste befindet sich eine Zeile mit Schaltflächen: **Hinzufügen** (eine neue Figur), ein Menü mit dem Import von Lore-Einträgen, die **Beziehungskarte**,
eine Sprechblasen-Schaltfläche für den Prompt und ein Zahnrad mit den Einstellungen für das [Verfolgen der Geschichte](#following-the-story) (fahre mit der Maus darüber, um die
Namen zu sehen). Darunter zeigt **Beziehungen aus der Geschichte** an, wie weit die Geschichte für die Beziehungen gelesen wurde; klicke darauf, um das
Panel zu öffnen. Es ist vorhanden, wenn das Buch zwei oder mehr Figuren hat.

Die Sprechblasen-Schaltfläche öffnet ein Popover mit **Im Prompt**, **Tiefe** und einer Rolle, ähnlich wie bei der [Autorennotiz](authors-note.md);
die Schaltfläche ist grün, solange die Figuren im Prompt enthalten sind. Ist *Im Prompt* angehakt, bekommt jede Generierung die Figuren als Nachricht: pro Figur eine Zeile mit dem Namen, der Kurzbeschreibung in Klammern
und der Notiz, dazu eine Liste der Beziehungen (`Mara -> Tomas: employs`, `<->`, wenn sie in beide Richtungen gilt). *Tiefe* ist die Anzahl der Nachrichten danach (`0` ist ganz am Ende, nach deinen Anweisungen, `1` direkt davor) und
die Rolle ist *System*, *Assistent* oder *Benutzer*. Der Text beansprucht seine Tokens aus dem Platz für die Geschichte. Solange das Buch keine Figuren hat, wird nichts
eingefügt. Die Einstellungen werden mit dem Buch gespeichert.

Die Zauberstab-Schaltfläche dazwischen enthält die Menüpunkte **Lore-Einträge als Figuren importieren** und **Import characters from lore
with AI**, siehe [unten](#importing-characters-from-the-lorebook).

Die Liste ist nach Namen sortiert. Jede Figur hat ihre eigene Farbe und zeigt ihren **Namen** mit der **Kurzbeschreibung** darunter in
kleinerer Schrift (höchstens zwei Zeilen). Die Schaltflächen einer Figur:

| Schaltfläche | |
|---|---|
| Chevron | Klappt die Figur auf und zeigt ihr **Symbol** und ihre **Notiz**. |
| Stift | Öffnet die Figur im Dialog. |
| Papierkorb | Löscht die Figur und alle ihre Beziehungen nach einer Bestätigung. |

Figuren werden mit dem Buch gespeichert, sobald du sie änderst, und sind daher in seinen Backups enthalten.

![Der Tab „Figuren"](../../images/plugin-charactertracker-tab.png)

<a id="picking-characters-for-a-turn"></a>

## Figuren für einen Abschnitt auswählen

Das Formular für einen [neuen Abschnitt](../books/story-editor.md) hat die Felder **POV-Figur** und **Anwesende Figuren**. Sie bleiben
Freitextfelder, aber jedes hat am Ende eine Schaltfläche mit einem Personen-Symbol, die die Figuren des Buches nach Namen sortiert auflistet.
Ein Name, den du in der Liste der **POV-Figur** auswählst, ersetzt den Inhalt des Feldes; ein Name aus der Liste der
**Anwesenden Figuren** wird nach einem Komma am Ende angefügt, sofern er nicht schon dort steht. Die Liste wird beim Öffnen gelesen,
eine Figur, die du eben erst hinzugefügt hast, ist also schon enthalten. Du kannst weiterhin jeden beliebigen Namen eintippen, und ein Name im Feld muss nicht
zu einer Figur des Buches gehören.

<a id="the-character-dialog"></a>

## Der Figuren-Dialog

**Hinzufügen** (die Schaltfläche mit dem Plus; ihr Tooltip lautet *Neue Figur hinzufügen*) und der Stift öffnen denselben Dialog:

| Feld | |
|---|---|
| **Name** | Pflichtfeld. |
| **Kurzinfo** | Ein paar Worte über die Figur, angezeigt in der Liste und auf der Karte. |
| **Notiz** | Alles, was du dir merken möchtest. |
| **Symbol** | Lade ein PNG, JPEG oder GIF hoch. Es wird auf höchstens 200 x 200 Pixel verkleinert, das Seitenverhältnis bleibt erhalten. |
| **Farbe** | Hintergrund der Figur in der Liste und auf der Karte. |

Die Felder werden mit **Speichern** übernommen.

![Eine Figur mit ihren Beziehungen](../../images/plugin-charactertracker-dialog.png)

Wenn du **Abbrechen** (oder Esc) drückst, während es ungespeicherte Änderungen gibt, einschließlich einer
Beziehung, die du ausgefüllt, aber noch nicht hinzugefügt hast, wirst du gefragt, ob sie verworfen werden sollen.

![Die Rückfrage beim Abbrechen einer Figur mit ungespeicherten Änderungen](../../images/plugin-charactertracker-unsaved.png)

<a id="relationships"></a>

### Beziehungen

Wenn du eine bestehende Figur öffnest, listet der Dialog auch ihre Beziehungen auf: die, auf die die Figur zeigt (`→`),
die, die auf sie zeigen (`←`), und die einseitigen (`↔`), jeweils mit Name und Kurzbeschreibung. Bei einer Beziehung, die das Modell
aus der Geschichte gelesen hat, wird zusätzlich der Abschnitt angezeigt, aus dem sie stammt.

| Schaltfläche | |
|---|---|
| Schloss | Sperrt die Beziehung: Das [Aufräumen](#tidying-the-relationships) lässt sie unangetastet. |
| Stift | Korrigiert den Namen, die Kurzbeschreibung oder die Richtung. Was du korrigierst, gehört dir: Wird der Abschnitt erneut gelesen, wird es nicht zurückgenommen. |
| × | Stimmt nicht mehr: Die Beziehung wandert in den Verlauf und verschwindet aus der Karte und dem Prompt. |

Der **Verlauf** listet die Beziehungen auf, die ersetzt, entfernt oder aufgeräumt wurden, mit dem Abschnitt, in dem die Geschichte sie beendet hat. Mit dem Pfeil wird eine davon wieder
aktuell, der Papierkorb löscht sie endgültig.

Um eine hinzuzufügen, suche die andere Figur, wähle die **Richtung** (*diese Figur → andere*, *andere → diese
Figur* oder *in beide Richtungen*), gib einen **Namen** ein (z. B. *beschäftigt*, *befreundet*) und optional eine **Kurzinfo**, und drücke **Beziehung
hinzufügen** (die Schaltfläche befindet sich über diesen Feldern). Beziehungen werden sofort gespeichert. Eine neue Figur kann Beziehungen erhalten,
nachdem sie gespeichert wurde.
<a id="following-the-story"></a>

## Der Geschichte folgen

Mit dem Bereich **Beziehungen aus der Geschichte** kann ein Modell die Geschichte lesen und herausfinden, was sich zwischen den Figuren verändert hat:
Fremde, die zu Freunden wurden, eine aufgelöste Verlobung, ein neuer Arbeitgeber, Vertrauen, das in Misstrauen umschlug. Es liest die Teile
des aktiven Zweigs der Reihe nach, ab dem **Start point** (standardmäßig der Anfang des Buches; Teile davor werden nie gelesen), und
merkt sich, wie weit es gekommen ist.

- **Process now** liest die Teile, die noch nicht verarbeitet sind, **Process next part** nur den nächsten. Bei einer langen Reihe wird zuerst gefragt, wie viele
  Anfragen nötig sind. **Aus der Geschichte aktualisieren** in der [Beziehungskarte](#the-relationship-map) macht dasselbe wie *Process now*, und
  die Karte zeigt die Änderungen, während sie angewendet werden.
- Das Modell erhält alle Figuren des Buches mit ihren Taglines, die aktuellen Beziehungen und die Teile und antwortet mit dem, was hinzugefügt,
  geändert oder beendet werden soll. Nur Figuren aus der Liste bekommen Beziehungen: Füge zuerst eine Figur hinzu, wenn die Geschichte eine neue einführt. Jede Änderung braucht
  ein Zitat aus dem Teil. Änderungen, die nicht passen (eine unbekannte Figur, eine Beziehung, die es schon gibt), werden weggelassen. Teile, in denen
  keine Figur aus der Liste vorkommt, werden nicht gesendet.
- Es sucht nach dem, was Bestand hat (Familie, Liebe, Freundschaft, Feindschaft, Arbeit, Rang, Schulden, Versprechen, Vertrauen), nicht nach einem Streit oder einer Stimmung.
- Ein Bereich zeigt den Fortschritt und das, was das Modell gerade schreibt; du kannst währenddessen weiterlesen und weiterschreiben. Ist **Ask before applying** eingeschaltet
  (die Standardeinstellung), wartet der Durchlauf auf dich: **Änderungen prüfen** zeigt die Änderungen für je zwei Figuren, wobei die endende Beziehung durchgestrichen
  ist, dazu den neuen Namen und die neue Tagline, die du korrigieren kannst, und das Zitat. Entferne den Haken bei dem, was falsch ist, und klicke auf **Anwenden**; **Abbrechen** lässt
  alles, wie es war, und dieselben Teile werden beim nächsten Mal erneut vorgeschlagen.
- Eine Beziehung, die sich ändert, wird nicht überschrieben: Die alte, auch eine selbst geschriebene, kommt in den **Verlauf** im Dialog ihrer Figuren,
  wo du sie wiederherstellen kannst.
- **Processed parts** listet die Teile auf, die gelesen wurden; **Reprocess from here** nimmt alles zurück, was ab diesem und aus den späteren Teilen gelesen wurde
  (selbst geschriebene oder korrigierte Beziehungen bleiben) und liest sie erneut. Tu das, nachdem du einen früheren Teil umgeschrieben hast. Ein neu generierter Teil, ein Swipe oder
  ein anderer Zweig nehmen von selbst zurück, was aus den Teilen stammte, die es nicht mehr gibt, und bringen zurück, was diese Teile beendet hatten.

<a id="the-log-of-automatic-changes"></a>

### Das Protokoll der automatischen Änderungen

Was ohne Prüfung angewendet wird (ein Durchlauf mit ausgeschaltetem **Ask before applying**, das automatische Aufräumen, ein Befehl ohne `ask`), wird im Bereich
**Applied automatically** festgehalten: welche Figuren, aus welchem Teil (oder *aufgeräumt*) und was sich geändert hat (*Freunde → Rivalen*). Mit **Revert**
nimmst du eine Änderung zurück, als hättest du sie bei der Prüfung abgewählt. Eine Zeile bleibt unangetastet, wenn du die Beziehung seitdem von Hand geändert hast.

<a id="returning-to-an-earlier-point"></a>

### Zu einem früheren Zeitpunkt zurückkehren

Vor jedem Durchlauf, der Änderungen anwendet, legt das Plugin einen **Checkpoint** der Beziehungen und der Stelle an, bis zu der es gelesen hatte.
**Checkpoints** im Bereich listet die des aktiven Zweigs auf, die neuesten zuerst. **Return to this point** macht diesen Durchlauf und alles danach rückgängig,
auch die Änderungen, die du seitdem von Hand an Beziehungen vorgenommen hast; was du vorher hattest, bleibt als Checkpoint erhalten. Die Figuren selbst und die
Einstellungen bleiben, wie sie jetzt sind. Die letzten 20 Checkpoints eines Buches werden bei deinen Dateien (*Ressourcen*) aufbewahrt, nicht im Buch, sodass Backups und
Kopien des Buches sie nicht enthalten.

<a id="tidying-the-relationships"></a>

### Die Beziehungen aufräumen

Die Karte wird Teil für Teil gefüllt, deshalb kann sie dasselbe zweimal sagen oder festhalten, was die Geschichte längst hinter sich gelassen hat. **Beziehungen aufräumen** fragt das
Modell nach den Beziehungen der Figuren, die in den zuletzt verarbeiteten Teilen vorkommen. Es kann eine Beziehung **entfernen**, die vorbei ist oder nie eine
Beziehung war, eine **aktualisieren**, die sich weiterentwickelt hat oder schlecht formuliert ist, und die Beziehungen derselben zwei Figuren **zusammenführen**, die dasselbe aussagen. Jede
Änderung kommt mit einer Begründung und wird wie jede andere geprüft. Gesperrte Beziehungen bleiben bestehen, ebenso die von Figuren, die in den letzten
Teilen nicht vorkommen. Was das Aufräumen beendet, kommt als *aufgeräumt* in den Verlauf; eine Beziehung, die es schreibt, wird mit *by the tidy* gekennzeichnet.

<a id="settings"></a>

### Einstellungen

Das Zahnrad enthält die Einstellungen des Buches:

- **Process new parts automatically** (standardmäßig aus): Wenn ein Teil final ist, liest das Modell ihn (spätestens vor der nächsten Generierung), als
  einen Schritt dessen, [was auf den Teil folgt](../books/story-editor.md#what-follows-a-generated-part). Ist **Ask before applying** eingeschaltet, wird die Geschichte nur
  gelesen, wenn du auf **Process now** klickst: Eine Prüfung wird dir mitten im Schreiben nie aufgezwungen. Schalte also *Ask before applying* aus, damit die Karte
  von selbst aktuell gehalten wird.
- **Ask before applying**: Ist es aus, werden die Änderungen sofort angewendet und im Protokoll festgehalten.
- **Parts per run**: wie viele Teile eine Anfrage liest.
- **Tidy automatically** und **Tidy after this many parts**: Das Aufräumen läuft auch von selbst am Ende eines Durchlaufs, der seine Änderungen ohne
  Nachfrage anwendet, sobald seit dem letzten Mal so viele Teile gelesen wurden. Es liest so viele der letzten Teile.
- **Lorebook for the model**: die Einträge, die die Teile aktivieren (Standard), das ganze Lorebook oder keines.
- **Model for the extraction** und **Protocol for the extraction**: Leer bedeutet das Modell des Buches.
- **Use these settings for new books** speichert sie als die Einstellungen, mit denen ein Buch beginnt, in dem der Character Tracker nie benutzt wurde; **Forget the
  settings for new books** kehrt zu den eingebauten zurück. Bücher, die Figuren haben, behalten ihre eigenen Einstellungen.

### Prompts

Die Systemnachrichten für das Lesen (**Prompt der Beziehungen**) und für das Aufräumen (**Prompt für das Aufräumen der Beziehungen**) sind
[vererbte Einstellungen](../books/prompts.md#inherited-settings): Ein Buch verwendet seine eigene, sonst den nächsten Ordner darüber, der eine festlegt, sonst deine eigene,
sonst den eingebauten Text in deiner Prompt-Sprache. Lege sie im Tab *Prompts* des Buches unter *Einstellungen der Erweiterung* fest, im Dialog eines Ordners
oder für alle deine Bücher unter *Settings → Einstellungen der Erweiterung → Character Tracker*. Behalte das JSON-Antwortformat des eingebauten Textes bei: Das Plugin liest
die Antwort danach.
<a id="importing-characters-from-the-lorebook"></a>

## Figuren aus dem Lorebook importieren

Wenn deine Figuren bereits im Lorebook stehen, legt das Zauberstab-Menü sie für dich an. **Import lore entries as characters** öffnet einen Dialog mit den Einträgen des Lorebooks des Buches und aller seiner Unter-Lorebooks, sortiert nach ihrer *Reihenfolge*. Jeder Eintrag zeigt seinen Namen und ein Kontrollkästchen sowie ein **i**-Symbol, das den Inhalt des Eintrags in einem Popover anzeigt, für einen kurzen Blick, bevor du dich entscheidest; das Kontrollkästchen in der Kopfzeile der Liste wählt alle Einträge aus oder ab. **Importieren** legt für jeden ausgewählten Eintrag eine Figur mit dem Namen des Eintrags an (Tagline, Notiz, Symbol und Farbe bleiben leer, damit du sie ausfüllen kannst), **Schließen** verlässt den Dialog ohne Import.

Die Einträge werden nicht mit den Figuren verglichen, die du schon hast: Wenn du denselben Eintrag zweimal importierst, entstehen zwei Figuren.

![Figuren aus dem Lorebook importieren](../../images/plugin-charactertracker-import.png)

<a id="with-a-model"></a>

### Mit einem Modell

**Figuren mit KI aus der Lore importieren** lässt ein Modell das Lorebook lesen und die Figuren für dich schreiben: ihren Namen, ihre Tagline, ihre Notiz und eine passende Farbe und, wenn du möchtest, die Beziehungen zwischen ihnen. Es liest jeden Eintrag des Lorebooks des Buches und seiner Unter-Lorebooks, auch die Einträge zu Orten oder Ereignissen, denn eine Figur wird manchmal nur im Eintrag zu etwas anderem erwähnt.

| Feld | |
|---|---|
| Modell | Das Modell und das Protokoll, die verwendet werden; zunächst das Modell des Buches (dein Standardmodell, wenn das Buch keines hat). |
| **Auch die Beziehungen zwischen den Figuren importieren** | Das Modell schreibt auch die Beziehungen, die es in der Lore findet (*Vater von*, *beschäftigt*, *befreundet*...). Der Dialog merkt sich deine Wahl. |
| **Zusätzliche Anweisungen** | Werden dem Prompt nur für diesen Import hinzugefügt, zum Beispiel *nur die Hauptfiguren* oder *schreibe die Notizen auf Englisch*. |

**Lore lesen** (oder <kbd>Ctrl/Cmd+Enter</kbd> in *Zusätzliche Anweisungen*) startet den Import. Ein großes Lorebook wird in mehreren Anfragen gesendet, jeweils so viel davon, wie in das Modell passt; jede Anfrage enthält außerdem die Liste der Figuren, die du hast, und der bisher gefundenen, damit das Modell dieselben Namen verwendet und keine Figur doppelt aufführt. Der Dialog zeigt, welche Anfrage gerade läuft und wie viele Figuren das Modell bisher geschrieben hat; die Schaltfläche wird zu **Stopp**, die den Import beendet und das behält, was bis dahin gefunden wurde. Eine Anfrage, die fehlschlägt oder deren Antwort nicht gelesen werden kann, wird unter der Schaltfläche gemeldet.

Danach listet der Dialog auf, was er gefunden hat, alles ausgewählt:

- **Figuren**: die neuen (*Neu*) und diejenigen, die du schon hast und deren Tagline oder Notiz noch leer ist oder deren Farbe die Standardfarbe ist (*Füllt leere Felder*). Eine Figur wird über ihren Namen zugeordnet, Groß- und Kleinschreibung und Leerzeichen spielen keine Rolle. Nur die leeren Felder deiner Figuren werden gefüllt, eine Tagline oder Notiz, die du geschrieben hast, wird nie geändert. Figuren, die im Tracker stehen und nichts hinzuzufügen haben, werden nicht aufgelistet; die Zeile über der Liste zählt sie. Fahre mit der Maus über eine Notiz, um sie ganz zu lesen.
- **Beziehungen** (wenn du sie angefordert hast): die Beziehungen, die das Buch noch nicht hat, jeweils mit ihren Figuren (`→` von der einen zur anderen, `↔` in beide Richtungen), ihrem Namen und ihrer Tagline.

![Der Import aus der Lore: die Figuren, die das Modell gefunden hat, neue und solche, die es füllt](../../images/plugin-charactertracker-lore-import.png)

Entferne die Auswahl bei dem, was du nicht möchtest, und klicke auf **Importieren**. Eine Beziehung einer neuen Figur, deren Auswahl du entfernt hast, wird nicht importiert. Wenn du den Import später erneut ausführst, wird nur hinzugefügt, was neu ist.

Der Prompt heißt **Prompt des Imports aus der Lore** und steht unter *Settings → Extension Settings → Character Tracker*; lass ihn leer für den eingebauten Prompt (er wird im Feld angezeigt). Er sagt dem Modell, wonach es suchen soll; das Plugin hängt das Format der Antwort dahinter an, dein Prompt muss also das JSON nicht beschreiben. Das Modell antwortet in JSON mit einem Schema; ein Modell, dessen Anbieter kein Schema annimmt, bekommt das Format allein aus dem Prompt.

**Lore-Tokens pro Anfrage** begrenzt daneben, wie viel vom Lorebook in eine Anfrage geht. Leer sendet so viel, wie der Kontext des Modells aufnimmt (seine Größe und die seiner Antwort stammen aus den Einstellungen der KI; wenn die KI keine Kontextgröße hat, etwa 8000 Tokens). Eine kleinere Zahl führt zu mehr Anfragen mit kürzeren Antworten, was einem Modell hilft, das bei einer langen Liste den Überblick verliert.

<a id="the-relationship-map"></a>

## Die Beziehungskarte

Die **Beziehungskarte** zeigt alle Beziehungen des Buches als Graph. Jede Figur, die eine Beziehung hat, ist ein Kreis mit ihrem Symbol (oder ein Kasten ohne Symbol) in ihrer Farbe, mit ihrem Namen und ihrer Tagline; jede Beziehung ist ein Pfeil zwischen zwei Figuren mit ihrem Namen und ihrer Tagline. Ein Pfeil zeigt auf das Ziel; eine unidirektionale Beziehung hat an beiden Enden einen Pfeil. Figuren ohne Beziehungen sind nicht in der Karte. **Aus der Geschichte aktualisieren** liest die noch nicht verarbeiteten Teile auf Änderungen, siehe [Der Geschichte folgen](#following-the-story).

![Die Beziehungskarte](../../images/plugin-charactertracker-map.png)

Die Figuren sind in Ringen um eine Figur angeordnet – zunächst um die mit den meisten Beziehungen: Die Figuren, mit denen sie in Beziehung steht, liegen auf dem ersten Ring, deren Beziehungspartner auf dem zweiten und so weiter. **Doppelklicke auf eine Figur**, um die Karte um sie herum anzuordnen. Du kannst die Figuren auch ziehen, die Karte verschieben und mit dem Mausrad zoomen.

<a id="commands"></a>

## Befehle

Die Figuren sind auch [Befehle](../commands/index.md), für die Befehlszeile und für [Agenten](../agents.md). Sie wirken auf das geöffnete Buch (bei einem Agenten: auf seine Arbeitskopie), und ein geöffneter Tab „Figuren“ zeigt die Änderung sofort. Eine Figur wird über ihren **Namen** angegeben (Groß- und Kleinschreibung spielen keine Rolle) oder über ihre **Nummer** in `/list-characters` (die Reihenfolge der Namen), wenn zwei Figuren denselben Namen haben. Eine Beziehung wird über ihre Nummer in `/list-character-relations` angegeben. Ein Befehl, der eine Figur ändert, nimmt nur die Felder, die du ihm gibst; ein leerer Text leert eine Tagline oder eine Notiz. Das Symbol kann nur im Dialog gesetzt werden.

| Befehl | Was er tut |
|---|---|
| `/list-characters` | Die Figuren nach Namen geordnet: Tagline, Farbe, ob es eine Notiz gibt, Anzahl der Beziehungen. Liest nur. |
| `/get-character character` | Eine Figur mit ihrer Notiz und ihren Beziehungen. Liest nur. |
| `/create-character name [tagline [note [color]]]` | Fügt eine Figur hinzu. `color` ist `#rrggbb`. |
| `/update-character character [name [tagline [note [color]]]]` | Ändert eine Figur. |
| `/delete-character character` | Löscht eine Figur mit ihren Beziehungen, nach einer Bestätigung. |
| `/list-character-relations [character]` | Die Beziehungen oder die einer Figur. Liest nur. |
| `/add-character-relation source target name [tagline [bidirectional]]` | Fügt eine Beziehung von `source` zu `target` hinzu (*beschäftigt*) oder mit `bidirectional` `true` eine, in der beide gleichgestellt sind (*befreundet*). |
| `/update-character-relation relationship [name [tagline]]` | Ändert den Namen oder die Tagline einer Beziehung. |
| `/delete-character-relation relationship` | Löscht eine Beziehung, nach einer Bestätigung. |
| `/character-relations-status` | Wie die Beziehungen der Geschichte folgen: die Einstellungen, wie weit gelesen wurde. Liest nur. |
| `/character-relations-process [parts [ask]]` | Liest die noch nicht verarbeiteten Teile (höchstens `parts`) und übernimmt, was sich geändert hat. Mit `ask` `true` gibt er die Änderungen stattdessen als nummerierte Liste zurück. |
| `/apply-character-relation-changes [changes]` | Übernimmt die Änderungen, die auf eine Prüfung warten, alle oder die Nummern, die du angibst (`1,3`). |
| `/character-relations-tidy [ask]` | [Räumt](#tidying-the-relationships) die Beziehungen auf. |
| `/character-relations-reprocess part` | Nimmt zurück, was aus dem Teil und den späteren gelesen wurde, nach einer Bestätigung. |
| `/character-relations-set-start [part]` | Setzt den Startpunkt; ohne Teil den Anfang des Buches. |
| `/character-tracker-map` | Die Figuren und ihre Beziehungen als der Text, den der Prompt erhält. Liest nur. |

`character-tracker-map` ist für das [Makro {%{`{{command::character-tracker-map}}`}%}](../templates/macros.md#commands) gedacht: Setze es in das Master-Template, den User-Prompt oder einen Lorebook-Eintrag, um die Figuren dort im Prompt zu platzieren, wo du sie haben möchtest, anstelle der automatischen Einfügung des Tabs „Figuren“ (oder zusätzlich dazu). Es ist immer der aktuelle Stand der Figuren, ganz gleich, ob die Einfügung eingeschaltet ist oder nicht.

Hinzufügen und Ändern ist nicht destruktiv; nur die Befehle `delete` und die erneute Verarbeitung sind es, bei denen ein Agent so eingestellt werden kann, dass er dich fragt.

Der [Plot-Assistent](arc-outline.md) der Arc Outline verwendet dieselben Befehle, wenn du seine Werkzeuge unter **Figuren** ankreuzt, sodass du die Besetzung weiterentwickeln kannst, während ihr über den Plot sprecht.

<a id="phone"></a>

## Smartphone

Der Tab befindet sich in der Schublade der Geschichte, neben der Gliederung, wie die [Notiz des Autors](authors-note.md). Die Schaltflächen für die POV- und die anwesenden Figuren sind auch im Formular für den neuen Zug auf dem Smartphone enthalten.
