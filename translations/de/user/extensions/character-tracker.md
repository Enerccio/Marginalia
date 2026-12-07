---
label: Figuren-Tracker
order: 19
---

# Figuren-Tracker

Die Figuren deines Buchs in der Seitenleiste: eine Liste der Figuren mit Kurzbeschreibung, Notiz, Symbol und Farbe, die
Beziehungen zwischen ihnen und eine Karte dieser Beziehungen.

<a id="the-characters-tab"></a>

## Der Tab „Characters“

Die linke Seitenleiste des [Story-Editors](../books/story-editor.md) erhält neben *Outline* einen Tab **Characters**. Über der
Liste befindet sich eine Zeile mit Schaltflächen: **Add** (eine neue Figur), ein Menü mit dem Import von Lore-Einträgen, die **Relationship map**
und eine Sprechblasen-Schaltfläche für den Prompt (fahre mit der Maus darüber, um die Namen zu sehen).

Die Sprechblasen-Schaltfläche öffnet ein Popover mit **In prompt**, **Depth** und einer Rolle, wie bei der [Author's Note](authors-note.md);
die Schaltfläche ist grün, solange die Figuren im Prompt enthalten sind. Ist *In prompt* angehakt, bekommt jede Generierung die Figuren als Nachricht: für jede Figur eine Zeile mit dem Namen, der Kurzbeschreibung in Klammern
und der Notiz, dazu eine Liste der Beziehungen (`Mara -> Tomas: employs`, `<->`, wenn sie in beide
Richtungen geht). *Depth* ist die Anzahl der Nachrichten, die danach folgen (`0` ganz am Ende, nach deinen Anweisungen, `1` direkt davor), und
die Rolle ist *System*, *Assistant* oder *User*. Die Tokens für den Text gehen von dem Platz ab, der für die Geschichte zur Verfügung steht. Solange das Buch keine Figuren hat,
wird nichts eingefügt. Die Einstellungen werden mit dem Buch gespeichert.

Die Zauberstab-Schaltfläche dazwischen hat die Menüpunkte **Import lore entries as characters** und **Import characters from lore
with AI**, siehe [unten](#importing-characters-from-the-lorebook).

Die Liste ist nach Namen sortiert. Jede Figur ist mit ihrer eigenen Farbe hinterlegt und zeigt ihren **Namen**, darunter in
kleinerer Schrift die **Kurzbeschreibung** (höchstens zwei Zeilen). Die Schaltflächen einer Figur:

| Schaltfläche | |
|---|---|
| Pfeil | Klappt die Figur auf und zeigt ihr **Symbol** und ihre **Notiz**. |
| Stift | Öffnet die Figur im Dialog. |
| Papierkorb | Löscht die Figur und alle ihre Beziehungen, nach einer Bestätigung. |

Figuren werden mit dem Buch gespeichert, sobald du sie änderst, und sind daher in seinen Sicherungen enthalten.

![Der Tab „Characters“](../../images/plugin-charactertracker-tab.png)

<a id="picking-characters-for-a-turn"></a>

## Figuren für einen Zug auswählen

Das Formular für einen [neuen Zug](../books/story-editor.md) hat die Felder **POV character** und **Present characters**. Sie bleiben
freie Textfelder, aber jedes hat am Ende eine Schaltfläche mit einem Personensymbol, die die Figuren des Buchs nach Namen sortiert auflistet.
Ein Name, den du in der Liste von **POV character** wählst, ersetzt den Inhalt des Felds; ein Name, den du in der Liste von
**Present characters** wählst, wird nach einem Komma am Ende angefügt, sofern er dort nicht schon steht. Die Liste wird beim Öffnen eingelesen,
sodass auch eine gerade eben hinzugefügte Figur darin steht. Du kannst weiterhin jeden beliebigen Namen eintippen, und ein Name im Feld muss keine
Figur des Buchs sein.

<a id="the-character-dialog"></a>

## Der Figurendialog

**Add** (die Schaltfläche mit dem Plus; ihr Tooltip lautet *Add new character*) und der Stift öffnen denselben Dialog:

| Feld | |
|---|---|
| **Name** | Pflichtfeld. |
| **Tagline** | Ein paar Worte über die Figur, die in der Liste und in der Karte angezeigt werden. |
| **Note** | Alles, was du dir merken möchtest. |
| **Icon** | Lade ein PNG, JPEG oder GIF hoch. Es wird auf höchstens 200 x 200 Pixel verkleinert, die Proportionen bleiben erhalten. |
| **Color** | Hintergrund der Figur in der Liste und in der Karte. |

Die Felder werden mit **Save** übernommen.

![Eine Figur mit ihren Beziehungen](../../images/plugin-charactertracker-dialog.png)

Wenn du **Cancel** (oder Esc) drückst, während es ungespeicherte Änderungen gibt, wozu auch eine
ausgefüllte, aber noch nicht hinzugefügte Beziehung zählt, wirst du gefragt, ob du sie verwerfen möchtest.

![Die Rückfrage beim Abbrechen einer Figur mit ungespeicherten Änderungen](../../images/plugin-charactertracker-unsaved.png)

<a id="relationships"></a>

### Beziehungen

Wenn du eine vorhandene Figur öffnest, listet der Dialog auch ihre Beziehungen auf: die, die von der Figur ausgehen (`→`),
die, die auf sie zeigen (`←`), und die ungerichteten (`↔`), jeweils mit Name und Kurzbeschreibung. Die Papierkorb-Schaltfläche
löscht eine Beziehung.

Um eine hinzuzufügen, suche die andere Figur, wähle die **Direction** (*this character → other*, *other → this
character* oder *both ways*), gib einen **Name** ein (z. B. *beschäftigt*, *befreundet*) und optional eine **Tagline**, und drücke **Add
relationship** (die Schaltfläche befindet sich über diesen Feldern). Beziehungen werden sofort gespeichert. Eine neue Figur kann Beziehungen bekommen,
nachdem sie gespeichert wurde.

<a id="importing-characters-from-the-lorebook"></a>

## Figuren aus dem Lorebook importieren

Wenn deine Figuren bereits im Lorebook stehen, legt das Zauberstab-Menü sie für dich an. **Import lore entries as
characters** öffnet einen Dialog mit den Einträgen des Lorebooks des Buchs und aller seiner Unter-Lorebooks, sortiert nach ihrer
*order*. Jeder Eintrag zeigt seinen Namen, ein Kontrollkästchen und ein **i**-Symbol, das den Inhalt des Eintrags in einem Popover anzeigt, damit du kurz
hineinschauen kannst, bevor du dich entscheidest; das Kontrollkästchen in der Kopfzeile der Liste hakt alle an oder ab. **Import** legt für jeden angehakten Eintrag
eine Figur mit dessen Namen an (Kurzbeschreibung, Notiz, Symbol und Farbe bleiben leer, damit du sie ausfüllen kannst), **Close** schließt den Dialog,
ohne etwas zu importieren.

Die Einträge werden nicht mit den bereits vorhandenen Figuren verglichen: Importierst du denselben Eintrag zweimal, entstehen zwei Figuren.

![Figuren aus dem Lorebook importieren](../../images/plugin-charactertracker-import.png)

<a id="with-a-model"></a>

### Mit einem Modell

**Import characters from lore with AI** lässt ein Modell das Lorebook lesen und die Figuren für dich schreiben: ihren Namen,
ihre Kurzbeschreibung, ihre Notiz und eine passende Farbe sowie, wenn du möchtest, die Beziehungen zwischen ihnen. Es liest jeden Eintrag des
Lorebooks des Buchs und seiner Unter-Lorebooks, auch die Einträge über Orte oder Ereignisse, denn eine Figur wird vielleicht nur im
Eintrag über etwas anderes erwähnt.

| Feld | |
|---|---|
| Modell | Das zu verwendende Modell und Protokoll; zunächst das Modell des Buchs (dein Standardmodell, wenn das Buch keines hat). |
| **Also import the relationships between the characters** | Das Modell schreibt auch die Beziehungen auf, die es in der Lore findet (*Vater von*, *beschäftigt*, *befreundet*...). Der Dialog merkt sich deine Wahl. |
| **Extra instructions** | Wird nur für diesen Import an den Prompt angehängt, zum Beispiel *nur die Hauptfiguren* oder *schreibe die Notizen auf Englisch*. |

**Read the lore** (oder <kbd>Ctrl/Cmd+Enter</kbd> in *Extra instructions*) startet den Vorgang. Ein großes Lorebook wird in mehreren
Anfragen gesendet, jeweils so viel davon, wie in das Modell passt; jede Anfrage bekommt außerdem die Liste deiner Figuren und der
bisher gefundenen, damit das Modell dieselben Namen verwendet und keine Figur doppelt aufführt. Der Dialog zeigt, welche Anfrage
gerade läuft und wie viele Figuren das Modell geschrieben hat; die Schaltfläche wird zu **Stop**, womit du den Import beendest und behältst,
was bis dahin gefunden wurde. Eine Anfrage, die fehlschlägt oder deren Antwort nicht gelesen werden kann, wird unter der Schaltfläche gemeldet.

Danach listet der Dialog auf, was er gefunden hat, alles angehakt:

- **Characters**: die neuen (*New*) und die bereits vorhandenen, deren Kurzbeschreibung oder Notiz noch leer ist oder deren Farbe
  die Standardfarbe ist (*Fills empty fields*). Eine Figur wird anhand ihres Namens zugeordnet, Groß- und Kleinschreibung sowie Leerzeichen spielen keine Rolle. Bei deinen Figuren werden nur
  die leeren Felder ausgefüllt, eine von dir geschriebene Kurzbeschreibung oder Notiz wird nie geändert. Figuren, die schon im
  Tracker stehen und bei denen es nichts zu ergänzen gibt, werden nicht aufgeführt, die Zeile über der Liste zählt sie. Fahre mit der Maus über eine Notiz, um sie ganz zu lesen.
- **Relationships** (wenn du sie angefordert hast): die Beziehungen, die das Buch noch nicht hat, jeweils mit ihren Figuren
  (`→` von der einen zur anderen, `↔` in beide Richtungen), ihrem Namen und ihrer Kurzbeschreibung.

![Der Import aus der Lore: die vom Modell gefundenen Figuren, neue und solche, die es ergänzt](../../images/plugin-charactertracker-lore-import.png)

Entferne die Haken bei allem, was du nicht möchtest, und drücke **Import**. Eine Beziehung einer neuen Figur, die du abgewählt hast, wird nicht importiert. Wenn du
den Import später erneut ausführst, wird nur Neues hinzugefügt.

Der Prompt ist **Prompt of the import from lore** unter *Settings → Extension Settings → Character Tracker*; lass ihn leer,
um den eingebauten zu verwenden (er wird im Feld angezeigt). Er sagt dem Modell, wonach es suchen soll; das Plugin fügt danach das Format der Antwort
an, sodass dein Prompt das JSON nicht beschreiben muss. Das Modell antwortet in JSON mit einem Schema; ein Modell, dessen
Anbieter kein Schema annimmt, erfährt das Format allein aus dem Prompt.

**Tokens of lore per request** daneben begrenzt, wie viel vom Lorebook in eine Anfrage kommt. Ist das Feld leer, wird so viel gesendet, wie der
Kontext des Modells fasst (seine Größe und die der Antwort aus den Einstellungen der KI; wenn die KI keine Kontextgröße hat, etwa 8000
Tokens). Eine kleinere Zahl führt zu mehr Anfragen mit kürzeren Antworten, was einem Modell hilft, das bei einer langen Liste den Überblick verliert.
<a id="the-relationship-map"></a>

## Die Beziehungskarte

**Relationship map** zeigt alle Beziehungen des Buchs als Graph. Jede Figur, die eine Beziehung hat, ist ein
Kreis mit ihrem Symbol (oder ein Kasten, wenn sie keines hat) in ihrer Farbe, mit Namen und Tagline; jede Beziehung ist ein Pfeil
zwischen zwei Figuren mit Namen und Tagline. Ein Pfeil zeigt auf das Ziel; eine unidirektionale Beziehung hat an
beiden Enden eine Pfeilspitze. Figuren ohne Beziehungen erscheinen nicht in der Karte.

![Die Beziehungskarte](../../images/plugin-charactertracker-map.png)

Die Figuren sind in Ringen um eine Figur angeordnet – anfangs um die mit den meisten Beziehungen: Die
Figuren, mit denen sie in Beziehung steht, liegen auf dem ersten Ring, deren Beziehungen auf dem zweiten und so weiter. **Doppelklicke auf eine Figur**, um
die Karte um sie herum anzuordnen. Du kannst die Figuren auch ziehen, die Karte verschieben und mit dem Mausrad zoomen.

<a id="commands"></a>

## Befehle

Die Figuren gibt es auch als [Befehle](../commands/index.md), für die Befehlszeile und für [Agenten](../agents.md). Sie arbeiten mit
dem Buch, das geöffnet ist (ein Agent: mit seiner Arbeitskopie), und ein geöffneter Tab Characters zeigt die Änderung sofort. Eine Figur wird
über ihren **Namen** angegeben (Groß- und Kleinschreibung spielen keine Rolle) oder über ihre **Nummer** in `/list-characters` (die Reihenfolge der Namen), wenn zwei
Figuren denselben Namen haben. Eine Beziehung wird über ihre Nummer in `/list-character-relations` angegeben. Ein Befehl, der eine
Figur ändert, übernimmt nur die Felder, die du ihm mitgibst; ein leerer Text löscht eine Tagline oder eine Notiz. Das Symbol lässt sich nur im
Dialog festlegen.

| Befehl | Was er tut |
|---|---|
| `/list-characters` | Die Figuren, nach Namen geordnet: Tagline, Farbe, ob es eine Notiz gibt, Anzahl der Beziehungen. Liest nur. |
| `/get-character character` | Eine Figur mit ihrer Notiz und ihren Beziehungen. Liest nur. |
| `/create-character name [tagline [note [color]]]` | Fügt eine Figur hinzu. `color` ist `#rrggbb`. |
| `/update-character character [name [tagline [note [color]]]]` | Ändert eine Figur. |
| `/delete-character character` | Löscht eine Figur mitsamt ihren Beziehungen, nach einer Bestätigung. |
| `/list-character-relations [character]` | Die Beziehungen oder die einer einzelnen Figur. Liest nur. |
| `/add-character-relation source target name [tagline [bidirectional]]` | Fügt eine Beziehung von `source` zu `target` hinzu (*beschäftigt*), oder mit `bidirectional` `true` eine, in der beide gleichgestellt sind (*befreundet*). |
| `/update-character-relation relationship [name [tagline]]` | Ändert den Namen oder die Tagline einer Beziehung. |
| `/delete-character-relation relationship` | Löscht eine Beziehung, nach einer Bestätigung. |
| `/character-tracker-map` | Die Figuren und ihre Beziehungen als der Text, den der Prompt erhält. Liest nur. |

`character-tracker-map` ist für das [Makro {%{`{{command::character-tracker-map}}`}%}](../templates/macros.md#commands) gedacht: Setze es in das
Master-Template, den User-Prompt oder einen Lorebook-Eintrag, um die Figuren an der gewünschten Stelle im Prompt zu platzieren, anstelle der (oder
zusätzlich zur) automatischen Einfügung des Tabs Characters. Es entspricht immer dem aktuellen Stand der Figuren, unabhängig davon, ob die
Einfügung eingeschaltet ist.

Hinzufügen und Ändern ist nicht destruktiv; nur die `delete`-Befehle sind es, und bei diesen kann ein Agent so eingestellt werden, dass er vorher bei dir nachfragt.

Der [Plot-Assistent](arc-outline.md) der Arc Outline verwendet dieselben Befehle, wenn du seine **Characters**-Werkzeuge ankreuzt, sodass du die Besetzung entwickeln kannst, während du über den Plot sprichst.

<a id="phone"></a>

## Smartphone

Der Tab befindet sich in der seitlichen Schublade der Geschichte, neben der Gliederung, wie die [Author's Note](authors-note.md). Die Schaltflächen für die
POV-Figur und die anwesenden Figuren gibt es auch im Formular für einen neuen Zug auf dem Smartphone.
