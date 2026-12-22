---
label: Figurentracker
order: 19
---

# Figurentracker

Die Besetzung deines Buchs in der Seitenleiste: eine Liste von Figuren mit Kurzbeschreibung, Notiz, Symbol und Farbe, die Beziehungen zwischen ihnen und eine Karte dieser Beziehungen.

<a id="the-characters-tab"></a>

## Der Tab „Figuren"

Die linke Seitenleiste des [Story-Editors](../books/story-editor.md) erhält neben *Gliederung* einen Tab **Figuren**. Über der Liste befindet sich eine Zeile mit Buttons: **Hinzufügen** (eine neue Figur), ein Menü mit dem Import von Lore-Einträgen, die **Beziehungskarte** und ein Sprechblasen-Button für den Prompt (die Namen siehst du, wenn du mit der Maus darüberfährst).

Der Sprechblasen-Button öffnet ein Popover mit **Im Prompt**, **Tiefe** und einer Rolle, wie bei der [Author's Note](authors-note.md); der Button ist grün, solange die Figuren im Prompt enthalten sind. Ist *Im Prompt* aktiviert, bekommt jede Generierung die Figuren als Nachricht: eine Zeile mit dem Namen, der Kurzbeschreibung in Klammern und der Notiz jeder Figur sowie eine Liste der Beziehungen (`Mara -> Tomas: employs`, `<->`, wenn sie in beide Richtungen gilt). *Tiefe* ist die Anzahl der Nachrichten dahinter (`0` ganz am Ende, nach deinen Anweisungen, `1` direkt davor), und die Rolle ist *System*, *Assistent* oder *Benutzer*. Die Tokens für den Text werden vom Platz für die Geschichte abgezogen. Solange das Buch keine Figuren hat, wird nichts eingefügt. Die Einstellungen werden mit dem Buch gespeichert.

Der Zauberstab-Button dazwischen hat die Menüpunkte **Lore-Einträge als Figuren importieren** und **Figuren mit KI aus der Lore importieren**, siehe [unten](#importing-characters-from-the-lorebook).

Die Liste ist nach Namen sortiert. Jede Figur hat ihre eigene Farbe und zeigt ihren **Namen** mit der **Kurzinfo** darunter in kleinerer Schrift (höchstens zwei Zeilen). Die Buttons einer Figur:

| Button | |
|---|---|
| Chevron | Klappt die Figur auf und zeigt ihr **Symbol** und ihre **Notiz**. |
| Stift | Öffnet die Figur im Dialog. |
| Papierkorb | Löscht die Figur und alle ihre Beziehungen, nach einer Bestätigung. |

Figuren werden gespeichert, sobald du sie änderst, und sind daher in den Backups des Buchs enthalten.

![Der Tab „Figuren"](../../images/plugin-charactertracker-tab.png)

<a id="picking-characters-for-a-turn"></a>

## Figuren für einen Abschnitt auswählen

Das Formular für einen [neuen Abschnitt](../books/story-editor.md) hat die Felder **POV-Figur** und **Anwesende Figuren**. Sie bleiben freie Textfelder, haben aber am Ende jeweils einen Button mit einem Personensymbol, der die Figuren des Buchs nach Namen sortiert auflistet. Ein Name, den du in der Liste der **POV-Figur** auswählst, ersetzt den Inhalt des Felds; ein Name aus der Liste der **Anwesenden Figuren** wird am Ende nach einem Komma hinzugefügt, sofern er nicht schon dort steht. Die Liste wird beim Öffnen gelesen, daher ist auch eine Figur dabei, die du gerade erst hinzugefügt hast. Du kannst weiterhin jeden beliebigen Namen eintippen, und ein Name im Feld muss keine Figur des Buchs sein.

<a id="the-character-dialog"></a>

## Der Figuren-Dialog

**Hinzufügen** (der Button mit dem Plus; sein Tooltip lautet *Neue Figur hinzufügen*) und der Stift öffnen denselben Dialog:

| Feld | |
|---|---|
| **Name** | Pflichtfeld. |
| **Kurzinfo** | Ein paar Worte über die Figur, angezeigt in der Liste und in der Karte. |
| **Notiz** | Alles, was du dir merken möchtest. |
| **Symbol** | Lade ein PNG, JPEG oder GIF hoch. Es wird auf höchstens 200 x 200 Pixel verkleinert, die Proportionen bleiben erhalten. |
| **Farbe** | Hintergrund der Figur in der Liste und in der Karte. |

Die Felder werden mit **Speichern** übernommen.

![Eine Figur mit ihren Beziehungen](../../images/plugin-charactertracker-dialog.png)

Wenn du **Abbrechen** (oder Esc) drückst, während es ungespeicherte Änderungen gibt, auch eine Beziehung, die du ausgefüllt, aber noch nicht hinzugefügt hast, wirst du gefragt, ob du sie verwerfen möchtest.

![Die Rückfrage, wenn eine Figur mit ungespeicherten Änderungen abgebrochen wird](../../images/plugin-charactertracker-unsaved.png)

<a id="relationships"></a>

### Beziehungen

Wenn du eine bestehende Figur öffnest, listet der Dialog auch ihre Beziehungen auf: die, auf die die Figur zeigt (`→`), die, die auf sie zeigen (`←`), und die unidirektionalen (`↔`), jeweils mit Name und Kurzinfo. Der Papierkorb-Button löscht eine Beziehung.

Um eine hinzuzufügen, suche die andere Figur, wähle die **Richtung** (*diese Figur → andere*, *andere → diese Figur* oder *in beide Richtungen*), gib einen **Name** ein (z. B. *beschäftigt*, *befreundet*) und optional eine **Kurzinfo** und drücke **Beziehung hinzufügen** (der Button befindet sich oberhalb dieser Felder). Beziehungen werden sofort gespeichert. Eine neue Figur kann Beziehungen erhalten, nachdem sie gespeichert wurde.

<a id="importing-characters-from-the-lorebook"></a>

## Figuren aus dem Lorebook importieren

Wenn deine Figuren bereits im Lorebook stehen, legt das Zauberstab-Menü sie für dich an. **Lore-Einträge als Figuren importieren** öffnet einen Dialog mit den Einträgen des Lorebooks des Buchs und all seiner Unter-Lorebooks, sortiert nach ihrer *Reihenfolge*. Jeder zeigt seinen Namen und eine Checkbox sowie ein **i**-Symbol, das den Inhalt des Eintrags in einem Popover anzeigt, für einen schnellen Blick, bevor du dich entscheidest; die Checkbox in der Kopfzeile der Liste markiert alle oder hebt alle Markierungen auf. **Importieren** legt für jeden markierten Eintrag eine Figur mit dem Namen des Eintrags an (Kurzinfo, Notiz, Symbol und Farbe bleiben leer, damit du sie ausfüllen kannst), **Schließen** verlässt den Dialog ohne Import.

Die Einträge werden nicht mit den Figuren verglichen, die du schon hast: Importierst du denselben Eintrag zweimal, entstehen zwei Figuren.

![Figuren aus dem Lorebook importieren](../../images/plugin-charactertracker-import.png)

<a id="with-a-model"></a>

### Mit einem Modell

**Figuren mit KI aus der Lore importieren** lässt ein Modell das Lorebook lesen und die Figuren für dich schreiben: ihren Namen, ihre Kurzinfo, ihre Notiz und eine passende Farbe sowie, wenn du möchtest, die Beziehungen zwischen ihnen. Es liest jeden Eintrag des Lorebooks des Buchs und seiner Unter-Lorebooks, auch die Einträge über Orte oder Ereignisse, denn eine Figur wird manchmal nur im Eintrag zu etwas anderem erwähnt.

| Feld | |
|---|---|
| Modell | Das Modell und das Protokoll, die verwendet werden sollen; zunächst das Modell des Buchs (dein Standardmodell, wenn das Buch keines hat). |
| **Auch die Beziehungen zwischen den Figuren importieren** | Das Modell schreibt auch die Beziehungen, die es in der Lore findet (*Vater von*, *beschäftigt*, *befreundet* ...). Der Dialog merkt sich deine Wahl. |
| **Zusätzliche Anweisungen** | Werden nur für diesen Import dem Prompt hinzugefügt, zum Beispiel *nur die Hauptfiguren* oder *schreibe die Notizen auf Englisch*. |

**Lore lesen** (oder <kbd>Ctrl/Cmd+Enter</kbd> in *Zusätzliche Anweisungen*) startet den Import. Ein großes Lorebook wird in mehreren Anfragen gesendet, jeweils so viel auf einmal, wie ins Modell passt; jede Anfrage enthält außerdem die Liste der Figuren, die du hast, und der bisher gefundenen, damit das Modell dieselben Namen verwendet und keine Figur doppelt aufführt. Der Dialog zeigt, welche Anfrage läuft und wie viele Figuren das Modell bisher geschrieben hat; der Button wird zu **Stopp**, der den Import beendet und behält, was bis dahin gefunden wurde. Eine Anfrage, die fehlschlägt oder deren Antwort sich nicht lesen lässt, wird unter dem Button gemeldet.

Danach listet der Dialog auf, was er gefunden hat, alles markiert:

- **Figuren**: die neuen (*Neu*) und die, die du schon hast und deren Kurzinfo oder Notiz noch leer ist oder deren Farbe die Standardfarbe ist (*Füllt leere Felder*). Eine Figur wird über ihren Namen zugeordnet, Groß- und Kleinschreibung und Leerzeichen spielen keine Rolle. Nur die leeren Felder deiner Figuren werden gefüllt, eine Kurzinfo oder Notiz, die du geschrieben hast, wird nie geändert. Figuren, die im Tracker stehen und zu denen nichts hinzuzufügen ist, werden nicht aufgeführt, die Zeile über der Liste zählt sie. Fahre mit der Maus über eine Notiz, um sie vollständig zu lesen.
- **Beziehungen** (wenn du sie angefordert hast): die Beziehungen, die das Buch noch nicht hat, jeweils mit ihren Figuren (`→` von einer zur anderen, `↔` in beide Richtungen), ihrem Namen und ihrer Kurzinfo.

![Der Import aus der Lore: die vom Modell gefundenen Figuren, neue und solche, die es ergänzt](../../images/plugin-charactertracker-lore-import.png)

Entferne die Markierung bei allem, was du nicht möchtest, und drücke **Importieren**. Eine Beziehung einer neuen Figur, deren Markierung du entfernt hast, wird nicht importiert. Wenn du den Import später erneut ausführst, wird nur hinzugefügt, was neu ist.

Der Prompt heißt **Prompt des Imports aus der Lore** und steht unter *Settings → Extension Settings → Character Tracker*; lass ihn leer, um den eingebauten zu verwenden (im Feld angezeigt). Er sagt dem Modell, wonach es suchen soll; das Plugin fügt das Format der Antwort danach an, sodass dein Prompt das JSON nicht beschreiben muss. Das Modell antwortet in JSON mit einem Schema; ein Modell, dessen Anbieter kein Schema akzeptiert, bekommt das Format allein aus dem Prompt.

**Lore-Tokens pro Anfrage** daneben begrenzt, wie viel vom Lorebook in eine Anfrage geht. Bleibt das Feld leer, wird so viel gesendet, wie der Kontext des Modells aufnimmt (seine Größe und die seiner Antwort aus den Einstellungen der KI; hat die KI keine Kontextgröße, etwa 8000 Tokens). Eine kleinere Zahl erzeugt mehr Anfragen mit kürzeren Antworten, was einem Modell hilft, das bei einer langen Liste den Überblick verliert.
<a id="the-relationship-map"></a>

## Die Beziehungskarte

Die **Beziehungskarte** zeigt alle Beziehungen des Buches als Graph. Jede Figur, die eine Beziehung hat, ist ein Kreis mit ihrem Symbol (oder ein Kasten ohne Symbol) auf ihrer Farbe, mit ihrem Namen und ihrer Kurzbeschreibung; jede Beziehung ist ein Pfeil zwischen zwei Figuren mit ihrem Namen und ihrer Kurzbeschreibung. Ein Pfeil zeigt auf das Ziel; eine unidirektionale Beziehung hat an beiden Enden einen Pfeil. Figuren ohne Beziehungen sind nicht in der Karte.

![Die Beziehungskarte](../../images/plugin-charactertracker-map.png)

Die Figuren sind in Ringen um eine Figur angeordnet – zunächst um die mit den meisten Beziehungen: Die Figuren, mit denen sie in Beziehung steht, liegen auf dem ersten Ring, deren Beziehungen auf dem zweiten und so weiter. **Doppelklicke eine Figur**, um die Karte um sie herum anzuordnen. Du kannst die Figuren auch ziehen, die Karte verschieben und mit dem Mausrad zoomen.

<a id="commands"></a>

## Befehle

Die Figuren sind auch [Befehle](../commands/index.md), für die Befehlszeile und für [Agenten](../agents.md). Sie arbeiten mit dem Buch, das geöffnet ist (bei einem Agenten: mit dessen Arbeitskopie), und ein geöffneter Tab „Figuren" zeigt die Änderung sofort. Eine Figur wird über ihren **Namen** angegeben (Groß- und Kleinschreibung spielen keine Rolle) oder über ihre **Nummer** in `/list-characters` (die Reihenfolge der Namen), wenn zwei Figuren denselben Namen haben. Eine Beziehung wird über ihre Nummer in `/list-character-relations` angegeben. Ein Befehl, der eine Figur ändert, übernimmt nur die Felder, die du ihm gibst; ein leerer Text löscht eine Kurzbeschreibung oder eine Notiz. Das Symbol lässt sich nur im Dialog festlegen.

| Befehl | Was er tut |
|---|---|
| `/list-characters` | Die Figuren nach Namen geordnet: Kurzbeschreibung, Farbe, ob es eine Notiz gibt, Anzahl der Beziehungen. Liest nur. |
| `/get-character character` | Eine Figur mit ihrer Notiz und ihren Beziehungen. Liest nur. |
| `/create-character name [tagline [note [color]]]` | Fügt eine Figur hinzu. `color` ist `#rrggbb`. |
| `/update-character character [name [tagline [note [color]]]]` | Ändert eine Figur. |
| `/delete-character character` | Löscht eine Figur mit ihren Beziehungen, nach einer Bestätigung. |
| `/list-character-relations [character]` | Die Beziehungen, oder die einer einzelnen Figur. Liest nur. |
| `/add-character-relation source target name [tagline [bidirectional]]` | Fügt eine Beziehung von `source` zu `target` hinzu (*beschäftigt*), oder mit `bidirectional` `true` eine, in der beide gleichgestellt sind (*Freunde*). |
| `/update-character-relation relationship [name [tagline]]` | Ändert den Namen oder die Kurzbeschreibung einer Beziehung. |
| `/delete-character-relation relationship` | Löscht eine Beziehung, nach einer Bestätigung. |
| `/character-tracker-map` | Die Figuren und ihre Beziehungen als der Text, den der Prompt erhält. Liest nur. |

`character-tracker-map` ist für das [Makro {%{`{{command::character-tracker-map}}`}%}](../templates/macros.md#commands) gedacht: Setze es in das Master-Template, den User-Prompt oder einen Lorebook-Eintrag, um die Figuren an der gewünschten Stelle im Prompt zu platzieren, anstelle der automatischen Einfügung des Tabs „Figuren" (oder zusätzlich dazu). Es entspricht immer dem aktuellen Stand der Figuren, egal ob die Einfügung eingeschaltet ist oder nicht.

Hinzufügen und Ändern ist nicht destruktiv; nur die `delete`-Befehle sind es, bei denen ein Agent so eingestellt werden kann, dass er vorher bei dir nachfragt.

Der [Plot-Assistent](arc-outline.md) der Arc Outline verwendet dieselben Befehle, wenn du seine Werkzeuge unter **Figuren** ankreuzt, sodass du die Besetzung weiterentwickeln kannst, während ihr über die Handlung sprecht.

<a id="phone"></a>

## Telefon

Der Tab befindet sich in der Schublade der Geschichte, neben der Gliederung, wie die [Autorennotiz](authors-note.md). Die Schaltflächen für die Erzählperspektive und die anwesenden Figuren gibt es auch im Formular für einen neuen Zug auf dem Telefon.
