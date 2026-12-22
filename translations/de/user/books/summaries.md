---
label: Zusammenfassungen
order: 60
---

# Zusammenfassungen

Ein Modell kann immer nur eine begrenzte Menge Text auf einmal lesen (seinen Kontext). Wächst ein Buch darüber hinaus, lässt Marginalia die ältesten Teile weg, und das Modell vergisst, was in ihnen geschah. **Zusammenfassungen** halten diese Vorgeschichte in verdichteter Form im Prompt.

<a id="how-summaries-work"></a>

## So funktionieren Zusammenfassungen

Eine Zusammenfassung gehört zu einem Teil und deckt **diesen Teil und alle Teile davor** ab, zurück bis zum vorherigen Teil mit einer Zusammenfassung:

```
#1  #2  #3  #4  #5  #6  #7  #8  #9  #10
            [S1]            [S2]
└──── S1 ────┘└──── S2 ──────┘ sent in full ...
```

Hier deckt *S1* (an Teil #4) die Teile #1-#4 ab und *S2* (an Teil #8) die Teile #5-#8.

Wenn der nächste Teil generiert wird:

- gehen alle Zusammenfassungen des aktiven Zweigs in das Master-Template, die älteste zuerst, in den
  Block `{%{{{summaries}}}%}` (*Summary of story so far* im Standard-Template);
- die Teile, die von Zusammenfassungen abgedeckt werden, werden **nicht** mehr gesendet;
- die Teile nach der neuesten Zusammenfassung (oben #9 und #10) werden vollständig gesendet, so viele wie hineinpassen.

Zusammenfassungen entstehen nur, wenn du sie anforderst; Marginalia fasst nicht von selbst zusammen.

<a id="creating-a-summary"></a>

## Eine Zusammenfassung erstellen

1. Wähle den Teil, der einen Abschnitt der Geschichte abschließt, den du verdichten möchtest, zum Beispiel den letzten Teil eines Kapitels.
2. Wähle in seinem Menü (☰) **Zusammenfassung generieren**.
3. Der Dialog zeigt die Zusammenfassung, während das Modell sie schreibt (bei Reasoning-Modellen auch dessen Überlegungen). **Stopp** bricht sie ab und verwirft die Zusammenfassung. Der Dialog blockiert die Geschichte nicht: Mit **Schließen** während des Schreibens wird er in das [Panel der Läufe](story-editor.md#the-panel-of-the-runs) eingeklappt, und die Zusammenfassung läuft weiter (der Teil kann in der Zwischenzeit nicht gelöscht oder weggemergt werden); öffne ihn dort erneut, um sie zu lesen.
4. Wenn sie fertig ist, schließe den Dialog mit **Beenden**.

![Eine Zusammenfassung wird generiert](../../images/summary-dialog.png)

Das Teilmenü enthält jetzt **Zusammenfassung anzeigen**, womit du die Zusammenfassung wieder öffnest, und **Zusammenfassung löschen**, womit du sie entfernst. Um eine Zusammenfassung zu ändern, bearbeite sie in der [Übersicht der Zusammenfassungen](#the-summaries-overview) oder lösche sie und generiere sie neu, gegebenenfalls mit einem anderen [Prompt für Zusammenfassungen](#the-summary-prompt).

Die Zusammenfassung wird vom Modell des Buchs mit dem [Protokoll](../protocols.md) des Buchs geschrieben und muss zusammen mit dem Text der Teile, die sie abdeckt, in das [Kontextlimit](../protocols.md#limits) passen. Um einen langen Abschnitt mit einem kleinen Modell zusammenzufassen, fasse in kleineren Schritten zusammen.
<a id="the-summaries-overview"></a>

## Die Zusammenfassungen-Übersicht

Die Schaltfläche **Summaries** (das Listensymbol, links neben dem Einstellungsmenü ⚙) in der unteren Leiste des Story-Editors öffnet die
Übersicht aller Zusammenfassungen des aktiven Zweigs. Fahre mit der Maus über die Schaltfläche, um zu sehen, wie viele Tokens die verwendeten Zusammenfassungen
im Prompt belegen.

![Die Schaltfläche Summaries mit den Tokens der verwendeten Zusammenfassungen](../../images/summaries-menu-button.png)

Der Dialog listet die Zusammenfassungen auf, die bei der nächsten Generierung gesendet werden, die älteste zuerst, und oben die Summe ihrer Tokens.

![Die Zusammenfassungen-Übersicht](../../images/summaries-dialog.png)

| Spalte | |
|---|---|
| **ID** | Datenbank-ID der Zusammenfassung. Ein `-` kennzeichnet eine Zusammenfassung, die durch eine Meta-Zusammenfassung [ersetzt](#meta-summaries) wurde. |
| **Nachrichten-ID** | Datenbank-ID des Abschnitts, zu dem die Zusammenfassung gehört (dieselbe Nummer, die die Gliederung des Story-Editors als *DB ID* anzeigt). |
| **Reihenfolge** | Position dieses Abschnitts im Zweig, `1` ist der erste Abschnitt. |
| **Inhalt** | Die Überlegungen des Modells (eingeklappt, falls es ein Reasoning-Modell war) und der Text der Zusammenfassung, in einem scrollbaren Bereich, der für jede Zusammenfassung gleich hoch ist. |
| **Tokens** | Größe des Zusammenfassungstexts. |
| **Auswählen** | Markiert die Zusammenfassung für eine [Meta-Zusammenfassung](#creating-a-meta-summary). |
| Papierkorb-Symbol | Löscht die Zusammenfassung. |

Zusammenfassungen, die zu einer Meta-Zusammenfassung zusammengeführt wurden, werden darunter angezeigt, siehe [unten](#meta-summaries). Sie haben kein
Feld **Auswählen**, kein Papierkorb-Symbol und keinen Stift: Nur die Zusammenfassungen, die verwendet werden, lassen sich ändern.

Die Menüleiste über dem Raster enthält **Search and Replace** (siehe [unten](#search-and-replace-in-the-summaries)), **Zusammenfassungen erstellen...** (siehe [unten](#create-summaries)), **Alle Zusammenfassungen neu zusammenfassen** (siehe [unten](#resummarize-all-summaries)), **Zusammenfassungen exportieren** und **Zusammenfassungen importieren** (siehe [Export und Import](#export-and-import-of-the-summaries)); [Erweiterungen](../extensions/index.md) können ihr Werkzeuge hinzufügen.

<a id="editing-a-summary"></a>

### Eine Zusammenfassung bearbeiten

Klicke auf den Stift rechts neben dem Inhalt einer Zusammenfassung. Der Text wird zu einem Textfeld derselben Größe. Klicke
auf das grüne Häkchen, um die Änderung zu speichern, oder auf das rote Papierkorb-Symbol, um sie zu verwerfen. Die Anzahl der Tokens wird
nach dem Speichern neu berechnet.

![Eine Zusammenfassung bearbeiten](../../images/summary-edit.png)

Das Bearbeiten einer Zusammenfassung ändert nur, was das Modell erhält, sonst nichts: Die Zusammenfassung bleibt gültig. Nur der Text lässt sich bearbeiten,
nicht die Überlegungen des Modells.

<a id="search-and-replace-in-the-summaries"></a>

### Suchen und Ersetzen in den Zusammenfassungen

**Search and Replace** in der Menüleiste der Übersicht ändert einen Namen oder eine Wendung nur in den Zusammenfassungen, zum Beispiel
wenn eine Figur umbenannt wurde, und lässt die Geschichte unverändert. Es ist das [Suchen und Ersetzen der Geschichte](story-editor.md#search-and-replace)
mit denselben Feldern und Optionen, nur dass es kein **In Zusammenfassungen suchen** gibt (die Zusammenfassungen sind ohnehin alles, was durchsucht wird).
Die Tabelle listet jede Zusammenfassung mit einem Treffer auf, und die Treffer darin.

Es durchsucht auch die Zusammenfassungen, die eine Meta-Zusammenfassung vertritt, und die Zusammenfassung, die eine Meta-Zusammenfassung ersetzt hat (sie werden
unter der Meta-Zusammenfassung angezeigt und kommen zurück, wenn sie [aufgelöst](#unwinding-a-meta-summary) wird): Ein Treffer darin wird mit der
Meta-Zusammenfassung aufgeführt, die sie enthält.

Der Text der zusammengeführten Zusammenfassungen gehört dazu, was eine Meta-Zusammenfassung gültig macht, deshalb berechnet das Ersetzen den Prüfwert
dieser Meta-Zusammenfassungen neu, und sie bleiben gültig. **Alle Zusammenfassungen neu validieren** (standardmäßig aktiviert) macht das für jede Zusammenfassung
des Buchs, auch für die, die das Ersetzen nicht berührt hat, und für die, die schon vorher veraltet waren, siehe
[die Suche in der Geschichte](story-editor.md#search-and-replace). Ist die Option ausgeschaltet, würde eine Meta-Zusammenfassung in einem Zweig, der nicht durchsucht wird
(**In allen Zweigen suchen** aus), veralten, und das Fenster sagt dir, wie viele es sind, und fragt, ob du fortfahren möchtest.

<a id="create-summaries"></a>

### Zusammenfassungen erstellen

**Zusammenfassungen erstellen...** (auch im Einstellungsmenü ⚙ der Geschichte unter **Analyse**, und nach einem [Import](story-editor.md#after-an-import) angeboten)
schreibt die Zusammenfassungen einer langen Geschichte in einem Durchgang, zum Beispiel für ein importiertes Buch: Es unterteilt die Geschichte in Blöcke und erstellt für
jeden eine Zusammenfassung, nacheinander, die älteste zuerst. Eine Zusammenfassung deckt die Abschnitte bis zu dem Abschnitt nach der vorherigen Zusammenfassung ab, wie
die Zusammenfassung eines einzelnen Abschnitts, sodass die Blöcke lückenlos aufeinander folgen.

- **Wo es beginnt.** Nur die Abschnitte **nach der neuesten Zusammenfassung** bekommen Zusammenfassungen (die ganze Geschichte, wenn es keine gibt). Die vorhandenen Zusammenfassungen
  werden ignoriert: Sie werden nicht neu geschrieben, nicht geändert und bestimmen nicht, wo die neuen Blöcke enden. Um ältere
  neu zu schreiben, verwende [Alle Zusammenfassungen neu zusammenfassen](#resummarize-all-summaries).
- **Die Geschichte unterteilen nach** legt fest, wo ein Block endet:
  - **Anzahl der Tokens**: nach dem Abschnitt, der den Block auf **Tokens je Zusammenfassung** bringt (der Schnitt wird auf das Ende dieses Abschnitts gerundet,
    ein Block hat mindestens so viele Tokens, so viele Abschnitte wie nötig).
  - **Kapitel**: vor einem Abschnitt, der ein Kapitel beginnt, sodass die Zusammenfassung bis zum Abschnitt davor reicht. Ein Kapitel ist ein Abschnitt, der mit
    einer Überschrift beginnt (die höchste Überschriftenebene, mit der ein Abschnitt beginnt: `#` in einem Buch, das durch den [Import](managing-books.md#importing-a-finished-manuscript) entstanden ist).
    **Mindestanzahl Tokens, bevor ein Kapitel eine Zusammenfassung beendet** verhindert, dass kurze Kapitel eine eigene Zusammenfassung bekommen: Hat der bisherige Block
    weniger Tokens, beendet das beginnende Kapitel ihn nicht und wird zusammen mit dem nächsten zusammengefasst.
  - **Anzahl der Abschnitte**: nach jeweils **Abschnitte je Zusammenfassung** Abschnitten.
- **Bis Abschnitt** beendet den Bereich bei einem Abschnitt (leer bedeutet bis zum Ende der Geschichte). **Den Rest am Ende ebenfalls zusammenfassen** gibt den
  Abschnitten nach dem letzten Schnitt, die weniger als einen Block ausmachen, eine Zusammenfassung (bei Kapiteln nur, wenn sie die Mindestanzahl an Tokens erreichen); schalte es aus, um
  die neuesten Abschnitte ohne Zusammenfassung zu lassen, wie sie es beim Schreiben sind.
- Ein Block wird nie länger, als das Modell lesen kann (80 % des Kontexts ohne die Antwort): Er endet vor dem Abschnitt, der ihn
  darüber hinausbringen würde. Ein einzelner Abschnitt, der länger ist, schlägt mit der üblichen Fehlermeldung fehl.

![Zusammenfassungen erstellen: nach Kapiteln, mit mindestens 500 Tokens](../../images/summaries-create.png)

Eine Zeile unter den Optionen sagt, wie viele Zusammenfassungen geschrieben werden, für wie viele Abschnitte und Tokens. **Starten** öffnet das Fenster mit der Nummer
der Zusammenfassung, die gerade geschrieben wird, und ihrem Text, während er eintrifft. Das Fenster schließt sich, wenn die letzte geschrieben ist.

![Das Fenster, während die Zusammenfassungen geschrieben werden](../../images/summaries-create-progress.png)

Jede Zusammenfassung wird gespeichert, sobald sie geschrieben ist: **Stopp** oder eine fehlschlagende Anfrage lässt
die vorherigen Zusammenfassungen bestehen, und **Zusammenfassungen erstellen** macht beim nächsten Mal dort weiter (es beginnt nach der neuesten Zusammenfassung). Das Buch darf nicht
von einem [Agenten](../agents.md#the-book-is-locked) gesperrt sein; jede Zusammenfassung ist eine Anfrage an das Modell des Buchs.

<a id="resummarize-all-summaries"></a>

### Alle Zusammenfassungen neu zusammenfassen

Wenn du den Prompt für Zusammenfassungen (oder den Prompt für Meta-Zusammenfassungen) änderst, folgen die vorhandenen Zusammenfassungen noch dem alten.
**Alle Zusammenfassungen neu zusammenfassen** schreibt alle mit dem Modell des Buchs neu, sodass sie alle einheitlich aussehen. Es fragt vorher nach
und nennt, wie viele Zusammenfassungen es schreiben wird: eine Anfrage je Zusammenfassung.


![Die Rückfrage, bevor die Zusammenfassungen neu geschrieben werden](../../images/summaries-resummarize-confirm.png)

- Es beginnt mit der **ältesten** Zusammenfassung und geht bis zur neuesten weiter.
- Eine **Meta-Zusammenfassung** wird nach den Zusammenfassungen geschrieben, die sie vertritt (den darunter angezeigten, die inneren Meta-Zusammenfassungen
  vor den äußeren), aus deren **neuen** Texten, sodass eine Meta-Zusammenfassung nie aus altem Text entsteht.
- Jede Zusammenfassung behält ihren Platz an ihrem Abschnitt. Der Prüfwert jeder einzelnen wird aus der Geschichte, wie sie jetzt ist, neu berechnet, sodass eine
  Zusammenfassung, die **veraltet** war, danach gültig ist (das Modell hat den aktuellen Text der Abschnitte gelesen).
- Das Fenster zeigt die Nummer der Zusammenfassung, die gerade geschrieben wird, und den Text, während er eintrifft. Die neuen Texte werden erst gespeichert, wenn
  die **letzte** fertig ist: Wenn du **Stopp** drückst oder eine Anfrage fehlschlägt (der Prompt passt nicht in den Kontext, das Modell
  antwortet nichts), bleibt jede Zusammenfassung, wie sie war.

![Das Fenster, während die Zusammenfassungen geschrieben werden](../../images/summaries-resummarize.png)

Die Zusammenfassungen anderer Zweige werden nicht geändert. Stelle sicher, dass das Modell nicht beschäftigt ist und dass kein
Agent am Buch arbeitet. Die Änderungen, die du von Hand an den Texten vorgenommen hast, werden ersetzt; exportiere die Zusammenfassungen vorher, wenn du sie behalten möchtest.

<a id="export-and-import-of-the-summaries"></a>

### Export und Import der Zusammenfassungen

**Zusammenfassungen exportieren** lädt die verwendeten Zusammenfassungen des aktiven Zweigs als eine Textdatei (`<book>-summaries.md`) herunter, die älteste
zuerst, jeweils unter einer Zeile wie `<!-- summary part="..." order="3" -->`. Bearbeite die Texte in einem beliebigen Editor, lass die Kopfzeilen unverändert und
bringe die Datei mit **Zusammenfassungen importieren** zurück: Wähle die Datei, die Tabelle zeigt, was mit jeder Zusammenfassung geschehen würde, und nichts
wird geschrieben, bis du **Importieren** drückst.

| Status | |
|---|---|
| **Wird geändert** | Der Abschnitt, den die Kopfzeile nennt, hat eine verwendete Zusammenfassung, und ihr Text weicht ab. |
| **Wird geändert (nach Position)** | Siehe unten. |
| **Unverändert** | Der Text ist der, den die Zusammenfassung hat. |
| **Abschnitt nicht gefunden** | Der Zweig hat keine verwendete Zusammenfassung für die Kopfzeile. |
| **Leerer Text** | Der Text unter der Kopfzeile ist leer; ein Import leert nie eine Zusammenfassung. |

![Das Importfenster mit einer bearbeiteten Datei](../../images/summaries-import.png)

Eine Kopfzeile nennt den Abschnitt über seine ID, daher bringt eine Datei die Zusammenfassungen in das Buch zurück, aus dem sie stammt. Um die Zusammenfassungen in
ein anderes Buch zu übertragen (eine Kopie hat Abschnitte mit anderen IDs), setze ein Häkchen bei **Nach Position zuordnen**: Eine Zusammenfassung, deren Abschnitt nicht in diesem Zweig ist, geht
an die Zusammenfassung des Abschnitts an derselben Position (das `order` der Kopfzeile, die Wurzel ist 1). Prüfe zuerst die Tabelle: Eine
Position passt nur, wenn die beiden Geschichten dieselbe Form haben.

Die Datei enthält die Zusammenfassungen, die die Generierung verwendet, eine Meta-Zusammenfassung gehört dazu. Die Zusammenfassungen, die eine Meta-Zusammenfassung vertritt, sind
nicht darin und werden nie geändert: Ihr Text gehört dazu, was die Meta-Zusammenfassung gültig macht (siehe
[Meta-Zusammenfassungen](#meta-summaries)), eine Änderung würde sie also veralten lassen. Ein Import ändert nur den Text und die Anzahl der Tokens
einer Zusammenfassung, genau wie der Stift, sodass dadurch keine Zusammenfassung veraltet. Er wird abgelehnt, solange ein Agent am
Buch arbeitet.

<a id="deleting-a-summary"></a>

### Eine Zusammenfassung löschen

Das Papierkorb-Symbol einer Zusammenfassung bewirkt dasselbe wie **Zusammenfassung löschen** im Abschnittsmenü. Bei einer Meta-Zusammenfassung fragt es, was
zu tun ist, siehe [Eine Meta-Zusammenfassung auflösen](#unwinding-a-meta-summary).
<a id="meta-summaries"></a>

## Metazusammenfassungen

Zusammenfassungen bleiben dauerhaft im Prompt, sodass ein langes Buch den Kontext mit ihnen füllt. Eine **Metazusammenfassung** verdichtet mehrere Zusammenfassungen zu einer: Sie ist eine Zusammenfassung von Zusammenfassungen.

```
#1  #2  #3  #4  #5  #6  #7  #8  #9  #10
        [S1]        [S2]        [S3]
        └─────────── M ─────────────┘
```

Hier fasst *M* die Zusammenfassungen *S1*, *S2* und *S3* zusammen. Sie gehört zu dem Teil der neuesten zusammengefassten Zusammenfassung (oben #9, die *S3* hatte) und ersetzt diese Zusammenfassung an dem Teil. Ab dann gilt:

- Nur *M* kommt in den Block `{%{{{summaries}}}%}`, statt *S1*, *S2* und *S3*;
- *S1* und *S2* bleiben an ihren Teilen, werden aber nicht gesendet. Sie werden in der Übersicht unter *M* angezeigt;
- *S3*, die Zusammenfassung, die *M* ersetzt hat, wird in *M* aufbewahrt und unter ihr mit dem Hinweis **Ersetzt** angezeigt.

Die Teile, die von den zusammengefassten Zusammenfassungen abgedeckt werden, werden weiterhin nicht vollständig gesendet; eine Metazusammenfassung ändert nichts daran, was die Zusammenfassungen abdecken, sondern nur daran, wie lang der Text dafür ist.

<a id="creating-a-meta-summary"></a>

### Eine Metazusammenfassung erstellen

1. Öffne die [Zusammenfassungsübersicht](#the-summaries-overview).
2. Setze das Häkchen bei **Auswählen** für die Zusammenfassungen, die zusammengeführt werden sollen. Es müssen mindestens zwei sein. Du kannst nur die verwendeten Zusammenfassungen anhaken (die auf der obersten Ebene der Tabelle).
3. Klicke auf **Metazusammenfassung erstellen**.

Marginalia fasst alles von der neuesten bis zur ältesten angehakten Zusammenfassung zusammen, einschließlich der dazwischenliegenden Zusammenfassungen, die nicht angehakt waren. Der Dialog der Metazusammenfassung funktioniert wie der Zusammenfassungsdialog: Er zeigt den Text so, wie das Modell ihn schreibt, und **Stopp** bricht den Vorgang ab und ändert nichts. Wenn er fertig ist, schließe den Dialog mit **Beenden**, und die Übersicht zeigt das Ergebnis.

![Angehakte Zusammenfassungen und die Metazusammenfassung während der Erzeugung](../../images/meta-summary-create.png)

Eine Metazusammenfassung kann auch Metazusammenfassungen zusammenführen: Hake sie wie jede andere Zusammenfassung an. Die zusammengeführten werden unter der neuen angezeigt, mit ihren eigenen zusammengeführten Zusammenfassungen darunter.

Die zusammenzuführenden Zusammenfassungen und die Anfrage an das Modell müssen in das [Kontextlimit](../protocols.md#limits) passen. Führe daher bei einem kleinen Modell jeweils nur wenige Zusammenfassungen auf einmal zusammen.

<a id="unwinding-a-meta-summary"></a>

### Eine Metazusammenfassung zurückspulen

Wenn du eine Metazusammenfassung löschst (das Papierkorb-Symbol in der Übersicht oder **Zusammenfassung löschen** im Teilemenü), erscheint eine Rückfrage:

| Schaltfläche | |
|---|---|
| **Zurückspulen** | Entfernt die Metazusammenfassung und setzt die Zusammenfassung, die sie ersetzt hat, wieder an den Teil. Zusammenfassungen, die in eine aus Metazusammenfassungen bestehende Metazusammenfassung eingeflossen waren, kommen Ebene für Ebene zurück, so wie sie erstellt wurden. |
| **Löschen** | Entfernt die Metazusammenfassung und lässt den Teil ohne Zusammenfassung. Die zusammengeführten Zusammenfassungen sind wieder in Gebrauch (die ersetzte ist aber weg). |
| **Abbrechen** | Tut nichts. |

Nach dem Zurückspulen sind die zusammengeführten Zusammenfassungen wieder in Gebrauch, und die Übersicht zeigt sie auf der obersten Ebene.

![Eine Metazusammenfassung löschen](../../images/meta-summary-delete.png)

<a id="the-meta-summary-prompt"></a>

### Der Metazusammenfassungsprompt

Die Anfrage für eine Metazusammenfassung ist der **Standard-Metazusammenfassungsprompt** des Buches (auf dem Tab [Prompts](prompts.md) oder der Standard aus *Settings → Templates*). Er erhält zwei Variablen:

| Variable | |
|---|---|
| `{%{{{summaryBlocks}}}%}` | Die zusammenzuführenden Zusammenfassungen, die älteste zuerst, durch eine Leerzeile getrennt. |
| `{%{{{backgroundLore}}}%}` | Die Lorebook-Einträge, die aktiv waren, als der Teil der Metazusammenfassung geschrieben wurde. |

Der eingebaute Prompt verlangt, die Ereignisse zu kürzeren Einträgen zu verketten - etwa halb so groß -, ohne Namen, Gegenstände, Vereinbarungen oder offene Handlungsfäden zu verlieren und ohne etwas Neues hinzuzufügen.

<a id="when-summaries-become-outdated"></a>

## Wenn Zusammenfassungen veralten

Eine Zusammenfassung ist nur für genau den Text gültig, aus dem sie erstellt wurde. Wenn du einen Teil, der von einer Zusammenfassung abgedeckt wird, [bearbeitest](story-editor.md#editing-the-text) oder [löschst](story-editor.md#deleting-a-part), passt die Zusammenfassung nicht mehr.

Veraltete Zusammenfassungen werden nicht an das Modell gesendet. Marginalia prüft das, wenn es den nächsten Teil erzeugt, und fragt: *The summaries of the messages with IDs: [...] are outdated ... Continue generation and delete them?* Antworte mit **Ja**, um sie zu löschen und zu generieren; die Teile, die sie abgedeckt haben, werden dann wieder vollständig gesendet (soweit sie passen), bis du sie erneut zusammenfasst. Antworte mit **Nein**, um abzubrechen: Es wird nichts gelöscht, und du kannst dich zuerst um die Zusammenfassungen kümmern.

In der [Zusammenfassungsübersicht](#the-summaries-overview) hat eine veraltete Zusammenfassung einen **roten Hintergrund** und die Kennzeichnung **Veraltet**, und ihre Tokens werden in der Summe oben nicht mitgezählt. Wenn sie noch das Richtige aussagt (etwa weil du einen Tippfehler korrigiert hast), drücke die Schaltfläche **check** in ihrer Zeile, um sie **neu zu validieren**, oder wähle **Alle Zusammenfassungen neu validieren** in der Menüleiste, um alle veralteten auf einmal neu zu validieren. Andernfalls lösche sie oder erzeuge sie neu. Eine Metazusammenfassung wird wie jede Zusammenfassung geprüft; die Zusammenfassungen, die sie zusammengeführt hat, sind Teil von ihr und veralten nie von selbst. Das Neuvalidieren wird abgelehnt, solange ein Agent am Buch arbeitet.

Wenn du die [Bearbeitung eines Teils](story-editor.md#editing-the-text) speicherst, durch die Zusammenfassungen veralten würden, warnt dich Marginalia zuerst und lässt dich zur Bearbeitung zurückkehren, trotzdem speichern oder speichern und die Zusammenfassungen neu validieren.

![Die Rückfrage, wenn ein Speichern Zusammenfassungen veralten lässt](../../images/summaries-save-warning.png)

Nach **Trotzdem speichern** zeigt die Zusammenfassungsübersicht die Zusammenfassung als veraltet an (rot, mit der Kennzeichnung **Veraltet**, und nicht in der Summe oben mitgezählt):

![Eine veraltete Zusammenfassung in der Übersicht](../../images/summaries-outdated.png)

Eine [Suchen und Ersetzen](story-editor.md#search-and-replace)-Aktion in der Geschichte hält die Zusammenfassungen, die sie abdeckt, gültig und warnt vor denen, die veralten würden. Das [Suchen und Ersetzen der Zusammenfassungen](#search-and-replace-in-the-summaries) hält die Metazusammenfassungen gültig.

Eine Metazusammenfassung veraltet, wenn ein Teil, den sie abdeckt, bearbeitet oder gelöscht wird, aber auch, wenn eine Zusammenfassung, die sie zusammengeführt hat, gelöscht wird. (Deshalb lassen sich die zusammengeführten Zusammenfassungen nicht einzeln bearbeiten: Die Änderung würde die Metazusammenfassung veralten lassen. Das [Suchen und Ersetzen](#search-and-replace-in-the-summaries) berechnet den Prüfwert der Metazusammenfassung neu.) Das Entfernen einer veralteten Metazusammenfassung ist dasselbe wie sie zurückzuspulen: Die Zusammenfassung, die sie ersetzt hat, kommt zurück und wird ebenfalls geprüft. Ist sie auch veraltet, wird sie auf dieselbe Weise entfernt.

Wenn du von einem Teil mit einer Zusammenfassung aus [verzweigst](branches-and-story-tree.md#branching-from-an-earlier-part), erhält der neue Zweig eine Kopie der Zusammenfassung. Eine kopierte Metazusammenfassung behält, was sie ersetzt hat, sodass sie im neuen Zweig zurückgespult werden kann.

<a id="the-summary-prompt"></a>

## Der Zusammenfassungsprompt

Die Anfrage für eine Zusammenfassung ist der **Standard-Zusammenfassungsprompt** des Buches (auf dem Tab [Prompts](prompts.md) oder der Standard aus *Settings → Templates*). Er erhält zwei Variablen:

| Variable | |
|---|---|
| `{%{{{text}}}%}` | Der Text der zusammenzufassenden Teile, der älteste zuerst. |
| `{%{{{backgroundLore}}}%}` | Die Lorebook-Einträge, die aktiv waren, als der zusammengefasste Teil geschrieben wurde. |

Der eingebaute Prompt verlangt ein kompaktes Ereignisprotokoll, nach Orten gruppiert: unter einer Überschrift `[LOCATION / SCENE: Name]` ein Ereignis pro Zeile als *wer tut was -> was folgt daraus* (die Absicht nur, wenn der Text sie zeigt), ohne Titel, Nummern oder IDs für die Ereignisse und ohne die Atmosphäre. Er ist für das Modell gedacht, nicht für Leser, und umfasst etwa ein Viertel der Größe des Textes, den er ersetzt. Der Metazusammenfassungsprompt erwartet dasselbe Format und fasst benachbarte Zeilen zu Kausalketten zusammen. Ersetze ihn, wenn du ein anderes Format oder eine andere Länge bevorzugst; eine Zusammenfassung, die vor der Änderung des Prompts erstellt wurde, behält ihre alte Form, bis du sie neu erstellst.

<a id="tips"></a>

## Tipps

- Fasse an natürlichen Einschnitten zusammen: am Ende eines Kapitels oder einer Szene.
- Wenn die Zusammenfassungen anfangen, zu viel vom Kontext zu beanspruchen (der Tooltip der Schaltfläche **Zusammenfassungen** zeigt, wie viel), führe die ältesten zu einer Metazusammenfassung zusammen. Wiederhole das später mit der Metazusammenfassung und den Zusammenfassungen danach.
- Zusammenfassungen bleiben dauerhaft im Prompt. Bei vielen davon kann der Prompt den Kontext allein füllen, und die Generierung stoppt mit *Das Kontextlimit reicht nicht aus.* Kürze sie dann (ein knapperer Zusammenfassungsprompt), führe sie zu [Metazusammenfassungen](#meta-summaries) zusammen oder erhöhe das Kontextlimit.
- Bewahre Fakten, die nie vergessen werden dürfen (Namen, Beziehungen, Regeln der Welt), im [Lorebook](../lorebooks/index.md) auf, statt dich auf Zusammenfassungen zu verlassen.
- Prüfe mit **Prompt anzeigen** beim nächsten Teil, was das Modell erhalten hat.
