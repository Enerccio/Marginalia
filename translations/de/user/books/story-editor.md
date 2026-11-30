---
label: Story-Editor
order: 90
---

# Story-Editor

Im Tab **Story** eines Buchs schreibst du. Er zeigt die Teile des [aktiven Zweigs](branches-and-story-tree.md)
vom Anfang bis zum Ende.

![Der Story-Editor](../../images/hero-story-editor.png)

Diese Seite beschreibt das Layout am Desktop. Auf dem Smartphone besteht die Story aus einer einzigen Spalte, die Outline liegt in einer ausklappbaren Seitenleiste, siehe
[Marginalia auf dem Smartphone verwenden](../phone.md#the-story).

| Bereich | |
|---|---|
| **Outline** (links) | Ein Eintrag pro Teil, `#1`, `#2`... mit der Datenbank-ID des Teils. Klicke auf einen Eintrag, um zu dem Teil zu scrollen (ist er noch nicht geladen, werden zuerst die Teile davor geladen). Die Kopfzeile zeigt, wie viele Teile der Zweig hat. Ein Teil mit einer [Zusammenfassung](summaries.md) hat hinter seinem Eintrag ein kleines Dokumentsymbol. Die Erweiterung [Chapter Marker](../extensions/chapter-marker.md) zeigt hier Kapitelüberschriften an. |
| **Lorebook** (links, neben der Outline) | Ein Blick auf die Lore des Buchs, mit einem Suchfeld und einer Schnellbearbeitung für den Text eines Eintrags, siehe [Der Lorebook-Tab](#the-lorebook-tab). |
| **Annotations** (links, neben der Outline) | Die [Notizen](annotations.md) zu Textstellen der Story, für das ganze Buch. |
| **Planner** (links, neben der Outline) | Die Szenen, die du schreiben möchtest, als Liste, die du von Hand füllst, siehe [Der Planner-Tab](#the-planner-tab). |
| **Story** (Mitte) | Der Text jedes Teils, rechts davon sein Menü (☰) und seine Metadaten, und darunter die untere Leiste. |
| **Untere Leiste** | Links die Schaltfläche **Summaries** (Listensymbol) und das Einstellungsmenü (⚙), dann die Befehlszeile und rechts die Schaltfläche **+**. |

So sieht ein neues Buch aus. All das sind Tabs, die du beliebig anordnen kannst, auch die Story selbst, siehe
[Die Tabs anordnen](#arranging-the-tabs). Die Trennlinie zwischen der Seitenleiste und der Story lässt sich ziehen. Marginalia
merkt sich, wo du sie gelassen hast (wird mit dem Buch gespeichert), und stellt diese Position wieder her, wenn du das Buch erneut öffnest.

Die Story öffnet sich immer ganz unten, beim neuesten Teil. Ein langes Buch wird nicht auf einmal dargestellt: Geladen
sind nur die letzten Teile, und die früheren werden oben ergänzt, während du nach oben scrollst, ohne dass sich der Teil verschiebt, den du gerade liest. Die Teile am
anderen Ende werden wieder verworfen, sodass nie mehr Teile geladen bleiben, als in der Einstellung **Parts loaded at once in the story** deines
[Kontos](../account.md) angegeben ist (ist das Feld leer, werden alle geladen). Wenn du schneller scrollst, als die Teile eintreffen, zeigt eine Markierung *Loading
earlier parts* (oder *later parts*) am Rand an, dass noch mehr kommt. Ein Klick auf einen Teil in der Outline oder ein Treffer
der Suche lädt die Teile rundherum, und wenn du einen neuen Teil beginnst, kommst du zurück ans Ende der Story.

<a id="searching-the-story"></a>

### Die Story durchsuchen

Über der Outline gibt es ein Suchfeld für den Text des **Zweigs, auf dem du dich befindest** (die Suche im Story-Baum
durchsucht alle Zweige). Da ein langes Buch nicht auf einmal geladen wird, kann die Suche des Browsers (Ctrl+F) keinen
Text in den nicht geladenen Teilen finden; diese Suche kann es.

- Gib ein, wonach du suchst; die Suche beginnt, sobald du aufhörst zu tippen. Mehrere Wörter müssen alle im selben Teil vorkommen, eine Wortgruppe
  setzt du in doppelte Anführungszeichen (`"old key"`), und `*` steht für beliebige Zeichen (`light*house`). Groß- und Kleinschreibung spielt keine Rolle.
- Jede Stelle, an der ein Wort steht, ist ein Treffer, und die Treffer sind über den ganzen Zweig durchnummeriert. Unter dem Feld siehst du
  *Match 3 of 27, in part #5* und einen Balken, der zeigt, wie weit du bist. Die Story scrollt zum Treffer und lädt die Teile rundherum,
  falls sie noch nicht geladen sind.
- Die Schaltflächen **up** und **down** springen zum vorherigen und zum nächsten Treffer (nach dem letzten geht es wieder beim ersten weiter).
  **Enter** im Feld bewirkt dasselbe wie die Schaltfläche nach unten, **Shift+Enter** dasselbe wie die Schaltfläche nach oben.
- Alle Treffer in den geladenen Teilen sind im Text hervorgehoben, der aktuelle Treffer in einer kräftigeren Farbe. Leere das
  Feld, um die Hervorhebung zu entfernen.

Auf dem Smartphone befindet sich die Suche in der ausklappbaren Seitenleiste mit der Outline; die Leiste schließt sich, wenn sie einen Treffer anzeigt. Öffne sie erneut für den nächsten.

<a id="the-lorebook-tab"></a>

### Der Lorebook-Tab

Der Tab **Lorebook** der Seitenleiste zeigt die Lore aus dem Lorebook des Buchs, ohne dass du die Story verlassen musst. So brauchst du nicht
den Tab zu wechseln, um nachzusehen, was in einem Eintrag steht, oder um darin ein Wort zu korrigieren. Er wird jedes Mal neu eingelesen, wenn du zum Tab *Story* zurückkehrst, sodass
Änderungen, die du im Tab *Lorebook* des Buchs vorgenommen hast, sofort sichtbar sind.

- Das **Suchfeld** oben zeigt nur die Einträge, bei denen der Text im Namen, im Inhalt, in der Notiz oder im Filter vorkommt (Groß- und Kleinschreibung spielt keine Rolle).
- Der **Stift** eines Eintrags öffnet ein kleines Fenster mit seinem Namen, der Angabe, ob er verwendet wird, dem Filter und der Art, wie nach diesem gesucht wird, dem Inhalt
  und der Notiz; **Save** speichert das Ganze (die Tags, die Reihenfolge und die Einstellungen zur Aktivierung änderst du im Tab *Lorebook* des Buchs). Solange
  ein Agent am Lorebook arbeitet, kann nichts geändert werden.
- Die **Schaltfläche zum Vergrößern** (⤢) öffnet den [Lorebook-Editor im Vollbild](../lorebooks/lorebooks.md#editing-in-full-screen) (nur am Desktop): die
  neben dem Suchfeld beim Lorebook, die eines Eintrags bei diesem Eintrag, die eines Unter-Lorebooks (mit *Include sub lorebooks*) bei
  diesem Lorebook. Der Tab wird neu geladen, wenn du den Editor schließt.

- Jeder Eintrag ist eine Zeile mit seinem Namen und dem Stift; der Pfeil klappt ihn auf und zeigt seinen **Inhalt** (als Markdown dargestellt) und den **Text, der ihn aktiviert** (das
  *Filtering Text/Pattern*, mit einem Hinweis, wenn es ein regulärer Ausdruck ist).
- **Include sub lorebooks** zeigt das Lorebook und jedes seiner Unter-Lorebooks (und deren Unter-Lorebooks, egal wie tief) als eigene Zeilen, mit ihren Einträgen
  darunter; klicke auf den Pfeil eines Lorebooks, um seine Einträge auszublenden. Ohne diese Option werden nur die Einträge im Lorebook des Buchs aufgelistet.
- Einträge und Lorebooks, die ausgeschaltet sind (sie werden für die Story nicht verwendet), werden abgeblendet angezeigt.
- Bei einem Buch ohne Lorebook erscheint stattdessen ein Hinweis.

![Der Lorebook-Tab mit zwei aufgeklappten Einträgen](../../images/story-lorebook-tab.png)

Wie jeder Tab des Editors kann er in ein eigenes Panel herausgezogen werden, siehe unten.
<a id="the-planner-tab"></a>

### Der Tab „Planner“

Der Tab **Planner** ist eine Liste der Szenen, die deine Geschichte durchlaufen soll, in der Reihenfolge, in der du sie haben willst. Jede Szene besteht aus den Angaben zu einem Zug, der sie schreibt: einem **Titel** für die Liste, der **Szenenbeschreibung**, der **POV-Figur**, den **anwesenden Figuren** und den **Anweisungen**, also denselben vier Feldern wie im Formular für einen neuen Zug.

![Der Tab Planner mit vier Szenen, von denen die erste geschrieben ist](../../images/planner-tab.png)

- **Add scene** öffnet ein Formular für eine neue Szene; sie wird ans Ende der Liste gesetzt. Der Stift bearbeitet eine Szene, die Pfeile verschieben sie nach oben oder unten, der Papierkorb löscht sie.
- Das **+** in der Zeile einer Szene **fügt eine neue Szene** direkt darunter ein, zwischen dieser Szene und der nächsten.
- Die Schaltfläche zum Zusammenführen **verbindet eine Szene mit der nächsten**: Es öffnet sich ein Formular, in dem die Angaben beider bereits zusammengefügt sind (die beiden Titel, die Szenenbeschreibungen und die Anweisungen untereinander, die anwesenden Figuren beider, die POV-Figur der ersten; hat die zweite Szene eine andere, weist das Formular darauf hin). Ändere, was nicht passt, und drücke **Merge** (oder <kbd>Ctrl/Cmd+Enter</kbd>): Aus den zwei Szenen wird eine, an der Stelle der ersten. Als erledigt gilt sie nur, wenn beide es waren.
- **Import from the branch** legt für jeden Teil des Zweigs, auf dem sich das Buch befindet (vom ersten bis zum neuesten Teil), der Angaben zum Zug hat, eine Szene an: mit seiner Szenenbeschreibung, POV-Figur, den anwesenden Figuren und den Anweisungen, wobei die erste Zeile der Anweisungen als Titel dient. Teile ohne Angaben zum Zug werden ausgelassen, und die Szenen kommen hinter die, die du schon hast, und gelten als nicht erledigt. Nutze das, um die Überarbeitung einer bereits geschriebenen Geschichte zu planen: importieren, die zusammengehörigen Züge zusammenführen, Fehlendes einfügen und dann die Szenen auf einem neuen Zweig oder in einer Kopie des Buchs schreiben.
- Das Kästchen vor einer Szene besagt, dass sie **erledigt** (geschrieben) ist: Der Titel wird durchgestrichen und die Szene abgeblendet. Nichts prüft das für dich, hake sie ab, wenn du die Szene geschrieben hast. Die Zeile über der Liste zählt, wie viele erledigt sind.
- **Klicke auf eine Szene**, um ihre Angaben in das **Formular für einen neuen Zug** zu übernehmen (das Formular öffnet sich mit Szenenbeschreibung, POV, anwesenden Figuren und Anweisungen der Szene; was vorher darin stand, wird ersetzt), und drücke **Generate**, wenn du damit zufrieden bist. Auf dem Smartphone schließt sich zuerst die Seitenleiste.
- Die Szenen werden mit dem Buch gespeichert, sind also in seinen Sicherungen und Kopien enthalten. Auch ein Modell kann Szenen hinzufügen: Der [Plot-Assistent](../extensions/arc-outline.md#developing-the-plot-in-a-conversation) der Erweiterung Arc Outline und ein [Agent](../agents.md) können den Planner mit [Befehlen](../commands/index.md#the-planner) lesen und ändern; die Liste zeigt sofort an, was sie hinzugefügt haben.

![Das Formular für eine neue Szene](../../images/planner-scene-dialog.png)

![Ein Klick auf eine Szene füllt das Formular für einen neuen Zug mit ihren Angaben](../../images/planner-new-turn.png)

Wie jeden Tab des Editors kann man ihn in ein eigenes Panel herausziehen, siehe unten.

<a id="arranging-the-tabs"></a>

### Die Tabs anordnen

Der Editor besteht aus mehreren Tabs: der **Story** selbst (die Teile und die untere Leiste darunter), dem **Outline**, dem **Lorebook** und den Tabs, die [Erweiterungen](../extensions/index.md) hinzufügen (Characters, Arcs, Side Query...). Ziehe einen Tab an seiner Kopfzeile, um die Tabs neu anzuordnen (nur am Desktop, auf dem Smartphone bleibt es bei einer Spalte, mit dem Outline in einer Seitenleiste). Bei einem neuen Buch liegen Outline und Lorebook in einem Panel links und die Story in einer eigenen Spalte rechts; du kannst die Story überall hinlegen, zum Beispiel in die Mitte, mit dem Outline auf der einen und der Lore auf der anderen Seite, oder über das Outline:

- Lege einen Tab auf einem der gestrichelten Streifen ab, die über, zwischen und unter den Panels einer Spalte erscheinen, um ihn in ein eigenes Panel in dieser Spalte **abzulösen**; die Panels einer Spalte werden untereinander gestapelt.
- Lege ihn auf einem der hohen Streifen links, rechts oder zwischen den Spalten ab, um ihn **zur Seite abzulösen**: Er bekommt eine eigene Spalte neben den anderen. Verbreitere den Editor mit den Trennlinien, um Platz für weitere Spalten zu schaffen.

Die Panels und die Spalten sind durch Trennleisten voneinander abgegrenzt: Ziehe sie, um jedem Panel den Platz zu geben, den du brauchst. Die Größen werden mit der Anordnung gespeichert.

![Die Seitenleiste mit Characters in einer eigenen Spalte und Side Query darunter](../../images/story-editor-tabs.png)

- Lege einen Tab auf der Tab-Kopfzeile oder auf der Fläche eines anderen Panels ab, um ihn mit diesem Panel zu **vereinen** (beim Ablegen auf einem Tab wird er vor diesem Tab eingefügt, beim Ablegen auf der Fläche kommt er ans Ende). Ein Panel, das seinen letzten Tab verliert, verschwindet, ebenso eine Spalte ohne Panels.

Die Anordnung und die Größen werden mit dem Buch gespeichert, sodass alles beim nächsten Öffnen und in jedem Browser gleich ist; das gilt auch für den Tab, den jedes Panel gerade zeigt. Ein Tab einer Erweiterung, die nicht geladen ist, behält seinen Platz für den Fall, dass die Erweiterung zurückkehrt.

Die Story ist immer irgendwo: Ihr Tab lässt sich nicht schließen, und ein Tab, der sich mit anderen Tabs ein Panel teilt, ist verborgen, solange ein anderer ausgewählt ist. Alles, was einen Teil anzeigt, holt die Story zurück: Ein Klick auf einen Eintrag im Outline oder auf einen Suchtreffer, die Wahl eines Zweigs im [Story-Baum](branches-and-story-tree.md) und der Start einer Generierung wählen zuerst den Tab **Story** aus. Während eine Generierung ihren Prompt vorbereitet (meist ein paar Sekunden), sind die anderen Tabs deaktiviert; sobald das Modell schreibt, kannst du sie wieder benutzen, siehe [unten](#while-a-part-is-generated).

<a id="minimizing-tabs"></a>

### Tabs minimieren

Jeder Tab außer der Story hat neben seinem Namen eine kleine Schaltfläche **⌄** (Winkel). Sie **minimiert** den Tab: Der Tab verlässt sein Panel (ein Panel, dessen Tabs alle minimiert sind, verschwindet vorübergehend), und in einer Leiste am Rand des Editors erscheint ein rundes Symbol dafür, ein farbiger Kreis mit einer Zeichnung (eine Liste für das Outline, ein Buch für das Lorebook, eine Sprechblase für die Anmerkungen, eine Lupe für Side Query und so weiter; ein Tab einer Erweiterung ohne Zeichnung bekommt ein oder zwei Buchstaben). Fahre mit der Maus über das Symbol, um zu sehen, welcher Tab es ist. Nichts wird geschlossen, der Tab behält, was er angezeigt hat. Klicke auf das Symbol, und der Tab kehrt in das Panel und an die Stelle unter den Tabs zurück, wo er war, und wird angezeigt.

Die Leiste ist da, solange irgendein Tab minimiert ist. Die Schaltfläche an ihrem oberen Ende (die kreisenden Pfeile) schickt die Leiste im Uhrzeigersinn an die nächste Seite des Editors: links, oben, rechts, unten. Die Story kann nicht minimiert werden, es ist also immer etwas auf dem Bildschirm.

![Minimierte Tabs in der Leiste am Rand des Editors](../../images/story-minimized-tabs.png)

Die Symbole stehen in der alphabetischen Reihenfolge der Tab-Namen, bis du sie änderst: Ziehe ein Symbol auf ein anderes, und es nimmt dessen Platz ein. Welche Tabs minimiert sind, wo die Leiste liegt und in welcher Reihenfolge die Symbole stehen, wird zusammen mit der Anordnung und den Größen mit dem Buch gespeichert.

<a id="the-default-arrangement"></a>

### Die Standardanordnung

Ein neues Buch öffnet sich mit der Standardanordnung (Outline, Lorebook und Anmerkungen links, die Story rechts). Um deine eigene Anordnung zum Standard zu machen, richte die Tabs so ein, wie es dir gefällt (Panels, Größen, minimierte Tabs, die Seite der Leiste), und wähle **Save layout as my default** im Einstellungsmenü (⚙) der Story. Jedes Buch ohne eigene Anordnung (also ein Buch, das du nicht umgestellt hast) öffnet sich dann damit; ein Buch, das du eingerichtet hast, behält seine Anordnung. Der Standard wird in deinen Benutzereinstellungen gespeichert.

Um zur Standardanordnung zurückzukehren, wähle **Restore default layout** im Einstellungsmenü (⚙) der Story und bestätige. Das ist die Anordnung, die du gespeichert hast, oder die Standardanordnung, wenn du keine gespeichert hast. Dabei werden nur die Tabs zurückverschoben (und die Größen sowie die Minimierungen vergessen): Deine Texte, der Tab, den jedes Panel zeigt, und die Tabs von Erweiterungen bleiben erhalten, Letztere im ersten Panel.
<a id="writing-the-next-part"></a>

## Den nächsten Teil schreiben

1. Klicken Sie unten rechts auf **+**. Das Panel *New Turn Instructions* öffnet sich.
2. Füllen Sie die Felder aus. Alle sind optional, aber das Modell braucht zumindest eine grobe Richtung:

   | Feld | |
   |---|---|
   | **Scene Setting** | Wo und wann der Teil spielt, z. B. *Der Leuchtturm, eine stürmische Nacht im Spätherbst*. |
   | **POV Character** | Aus wessen Perspektive der Teil geschrieben wird. |
   | **Present Characters** | Wer in der Szene ist und in welcher Verfassung. |
   | **Instructions** | Was in diesem Teil passieren soll. |

   *Scene Setting*, *POV Character* und *Present Characters* werden aus dem letzten Teil übernommen, Sie ändern also nur,
   was anders ist. *Instructions* ist jedes Mal zunächst leer.
3. Klicken Sie auf **Generate**.

![Das Panel New Turn Instructions](../../images/new-turn-instructions.png)

Der neue Teil erscheint am Ende und füllt sich, während das Modell ihn schreibt. Bei [Reasoning-Modellen](../inference-providers.md#reasoning-models)
erscheint zuerst die Überlegung unter **View Reasoning**.

Während ein Teil generiert wird, verwandelt sich die Schaltfläche **+** in eine rote Schaltfläche **Stop**. Beim Stoppen bleibt der bis dahin
geschriebene Text als Teil erhalten.

<a id="while-a-part-is-generated"></a>

### Während ein Teil generiert wird

In den ersten Sekunden, während der Prompt aus dem Buch zusammengestellt wird, wartet das gesamte Buchfenster. Sobald das Modell zu
schreiben beginnt, sind nur noch der neue Teil und die Teile davor gesperrt:

- **Der neue Teil** kann nicht angefasst werden, bis er fertig ist: keine Bearbeitung, kein Menü.
- **Die Teile davor** bleiben, wo sie sind: Sie können sie bearbeiten, annotieren und neu entwerfen, aber nicht löschen, zusammenführen oder verzweigen, und die
  Geschichte bleibt auf ihrem Zweig (kein Swipe, kein Wechsel des Zweigs). Eine Änderung an einem früheren Teil oder an der Lore erreicht den
  Teil, der gerade geschrieben wird, nicht mehr: Sein Prompt wurde bereits zusammengestellt. Sie zählt für das, was danach kommt.
- **Alles andere ist frei**: die Lore, die Einstellungen und der Prompt des Buchs, die Tabs der linken Leiste (Nebenfrage, Handlungsbogen, Notizen ...),
  die Befehlsleiste. Eine Anfrage an das Modell wartet auf eine freie Verbindung des Modells, falls die Generierung die einzige belegt.
- **Warten müssen**: ein zweiter Zug, Suchen und Ersetzen, ein Import in das Buch und das Massenlöschen. Auch die Tabs für den Baum und die Backups warten.

Was das Fenster ausgraut, wird auch verweigert, wenn ein Befehl, ein Agent oder eine Erweiterung danach verlangt: Marginalia nennt, was im Weg ist
(*This is in use: …*).

**Das Verlassen des Buchs stoppt die Generierung.** Die Schaltfläche zum Verlassen fragt vorher nach; *Yes* ist dasselbe wie **Stop**: Was angekommen ist, bleibt erhalten. Das Schließen
des Browser-Tabs bewirkt dasselbe, und der Browser fragt nach, bevor der Tab geschlossen oder neu geladen wird, während ein Teil generiert wird. Ein kurzer Ausfall
des Netzwerks oder ein für eine Minute zugeklappter Laptop zählt nicht als Verlassen: Die Seite ist wieder da und zeigt, was inzwischen angekommen ist.

Wenn das Modell einen Fehler zurückgibt (Server nicht erreichbar, falscher API-Schlüssel, Kontext zu lang ...), wird der Fehler angezeigt.
Ist noch kein Text angekommen, bleibt die Geschichte, wie sie war: Ein neuer Teil oder Swipe wird entfernt, und ein neu generierter Teil erhält seinen
vorherigen Text zurück. Text, der vor dem Fehler bereits angekommen ist, bleibt erhalten, wie bei **Stop**. Beheben Sie das Problem und
generieren Sie erneut.

Wie die Felder in den Prompt gelangen, legt der [User Prompt](prompts.md#user-prompt) des Buchs fest. Mit dem standardmäßigen User
Prompt erhält das Modell sie als *Current Location & Time*, *Point of View Character*,
*Characters Currently Present / State* und *Plot Specifications for the Next Part*.

!!!
Der Text wird in Markdown geschrieben: `*italics*`, `**bold**`, `# Heading` und so weiter werden formatiert angezeigt. Ein Teil mit einer
`#`-Überschrift ist ein Kapitel für die Erweiterung [Chapter Marker](../extensions/chapter-marker.md).
!!!

<a id="drafting-the-instructions"></a>

### Die Anweisungen entwerfen lassen

Sie wissen nicht, was als Nächstes passieren soll? Mit **Draft Instructions** unter dem Feld *Instructions* des Panels schreibt das Modell
die Anweisungen an Ihrer Stelle, so wie Sie es tun würden. Es öffnet sich ein Fenster mit:

| | |
|---|---|
| **Guidance** | Worum es in dem Teil gehen soll: eine grobe Idee, eine Richtung („sie stellt ihn wegen des Briefs zur Rede“) oder gar nichts, dann führt das Modell die Geschichte dorthin weiter, wohin sie führt. Das Feld enthält zunächst das, was Sie bereits in *Instructions* eingegeben haben. |
| **Plan of the Story** | Nur wenn etwas einen Plan liefert. Das tut der [Arc Outline](../extensions/arc-outline.md#drafting-the-instructions-for-the-current-chapter) mit den Daten des aktuellen Kapitels. Schreibgeschützt; das Modell folgt ihm. |

**Draft Instructions** startet das Modell und streamt die Antwort in **Drafted Instructions**, wo Sie sie ändern oder leeren können,
bevor Sie fortfahren; **Draft Again** versucht es noch einmal, **Stop** behält, was angekommen ist. Nichts wird geändert, bis Sie auf
**Use as Instructions** klicken: Dann ersetzt der Text die *Instructions* des Panels (die anderen Felder bleiben unberührt), und das Panel öffnet sich
wieder, bereit für **Generate**.

Das Modell erhält die bisherige Geschichte (die ältere Handlung als [Zusammenfassungen](summaries.md), wie bei einer Generierung), den Schauplatz der Szene, die POV-Figur und die
anwesenden Figuren, die im Panel stehen, die Lore des letzten Teils, Ihre letzten Anweisungen als Beispiele dafür, wie Sie diese schreiben, Ihre
Guidance und den Plan. Ihre Lorebook-Einträge, die ein neuer Zug aktivieren würde, sieht es nicht. Die Anfrage ist der
[Impersonate-Prompt](prompts.md#impersonate-prompt). Das Modell ist das des Buchs; das Entwerfen kostet Tokens wie jede Anfrage.

![Die Anweisungen für den nächsten Zug entwerfen lassen](../../images/impersonate-dialog.png)

Dasselbe leistet der Befehl [`/impersonate`](../commands/index.md), der den Text zurückgibt. [Agenten](../agents.md) erhalten ihn nicht, sie schreiben
die Geschichte mit eigenen Anweisungen.

<a id="the-settings-menu"></a>

## Das Einstellungsmenü

Das Einstellungsmenü (⚙) in der unteren Leiste bündelt, was auf die gesamte Geschichte wirkt. **Search and replace** steht ganz oben; der Rest befindet sich in Untermenüs
(auch auf dem Telefon, mit Ausnahme der Einträge, die es nur auf dem Desktop gibt):

| Untermenü | Einträge |
|---|---|
| **Appearance** | **Change Styles For Text**, **Highlight Generated Text** und **Annotations in the margin** (der letzte nur auf dem Desktop) |
| **Analysis** | **Annotate a range of parts with AI**, **Create summaries**, **Take lore notes with an agent**, **Automatic annotation**, **Phrase watch list**, **Branch Tokens**, **Lore Usage**, **Statistics** |
| **Import & export** | **Import**, **Export story** (sowie die Einträge von Erweiterungen, die importieren oder exportieren, etwa **Export instructions**) |
| **Cleanup** | **Clear history of the book**, **Empty trash of the history**, **Mass delete** |
| **Layout** (nur Desktop) | **Save layout as my default**, **Restore default layout** |

Einträge, die [Erweiterungen](../extensions/index.md) mitbringen, stehen im passenden Untermenü oder am Ende des Menüs. Die Tasten für die Einträge finden Sie unter
*Settings → Keyboard shortcuts*, wo ein Eintrag zusammen mit seinem Untermenü benannt ist (*Analysis › Statistics*). Die folgenden Abschnitte sagen, wo sich jeder Eintrag befindet.
<a id="the-part-menu"></a>

## Das Menü eines Teils

Jeder Teil hat oben rechts ein Menü (☰). **Edit**, **Discard Changes**, **Regenerate**, **Swipe**, **Redraft**, **History** und **Images** stehen direkt im
Menü, **Delete** ist der letzte Eintrag, und der Rest befindet sich in vier Untermenüs: **Annotations** (*Annotate part*, *Annotate with AI*), **Summary**
(*Generate summary* / *View summary*, *Delete summary*), **Inspect** (*Show Prompt*, *Compare Prompt*, *Token Usage*, *Lore Usage*) und **Branch & merge** (*Branch Story*,
*Merge into previous part*). Ein Untermenü, das für den Teil nichts enthält, wird nicht angezeigt. Der Reviewer fügt sein Untermenü **Review** nach *Summary* ein. Die Einträge:

| Eintrag | |
|---|---|
| **Edit** | Macht aus dem Text ein bearbeitbares Feld. **Save** (derselbe Menüeintrag) speichert ihn. Auch wenn du eine Generierung startest oder den Tab verlässt, werden offene Änderungen gespeichert. |
| **Discard Changes** | Nur während der Text bearbeitet wird: schließt das Feld ohne zu speichern, der Teil behält den Text, mit dem er zuletzt gespeichert wurde. Wenn du den Text geändert hast, wirst du vorher gefragt. |
| **Regenerate** | Schreibt den letzten Teil neu und ersetzt dabei seinen Text. Nur beim letzten Teil. |
| **Swipe** | Schreibt eine weitere Version des letzten Teils und behält die alte als eigenen Zweig. Nur beim letzten Teil. Siehe [Zweige & Story-Baum](branches-and-story-tree.md#trying-another-version-of-the-last-part). |
| **Redraft** | Lässt das Modell diesen Teil nach deinen Anweisungen neu schreiben, bei jedem beliebigen Teil, siehe [unten](#redrafting-a-part). Nicht während der Text bearbeitet wird. |
| **History (n)** | Die [Versionen des Textes](version-history.md) dieses Teils, mit der Anzahl der Versionen: vergleiche sie, stelle eine wieder her oder gib einer einen Namen. Nicht während der Text bearbeitet wird. |
| **Annotate part** | Erstellt eine [Notiz](annotations.md#making-an-annotation) zum ganzen Teil. Um einzelne Wörter zu annotieren, markiere sie und klicke mit der rechten Maustaste (**Annotate selection**). |
| **Annotate with AI** | Lässt ein Modell [den Teil prüfen](annotations.md#letting-a-model-annotate) und Notizen vorschlagen. Nicht während der Text bearbeitet wird. Für mehrere Teile auf einmal nutze **Annotate a range of parts with AI** im Einstellungsmenü (⚙), und für jeden neuen Teil **Automatic annotation** (siehe [Annotationen](annotations.md#annotating-every-new-part-automatically)). |
| **Branch Story** | Beginnt ab diesem Teil einen neuen Zweig, siehe [Zweige & Story-Baum](branches-and-story-tree.md#branching-from-an-earlier-part). |
| **Merge into previous part** | Hängt den Text dieses Teils an den vorherigen Teil an, siehe [unten](#merging-a-part-into-the-previous-one). Nicht beim ersten Teil. |
| **Show Prompt** | Zeigt genau den Prompt, der für diesen Teil an das Modell gesendet wurde, in den Tabs *YAML*, *JSON* und *Raw*. |
| **Token Usage** | Zeigt, wie der Kontext des Modells für diesen Teil genutzt wurde: ein Diagramm der Abschnitte des Prompts (Anweisungen des Modells, Lore, die Bilder der Lore, Zusammenfassungen, bisherige Geschichte, deine Anweisungen, für die Antwort freigehaltener Platz) und die Größe jeder an das Modell gesendeten Nachricht. Falls ein Teil der Geschichte nicht hineingepasst hat, wird angegeben, wie viele Teile ausgelassen wurden. Teile, die geschrieben wurden, bevor dies erfasst wurde, haben kein Diagramm. |
| **Lore Usage** | Listet die [Lorebook](../lorebooks/index.md)-Einträge auf, die in den Prompt dieses Teils eingeflossen sind, mit den Tokens, die jeder gekostet hat, und dem, wodurch er gefunden wurde (durch den Prompt oder durch den Inhalt eines anderen Eintrags, wenn das Lorebook tiefer sucht). Bei Teilen, die von Hand getippt wurden, die vor dieser Erfassung geschrieben wurden oder die zu einem Buch ohne Lorebook gehören, steht dort, dass nichts erfasst wurde. Für das ganze Buch nutze **Lore Usage** im Einstellungsmenü (⚙), siehe [unten](#which-lore-entries-were-used). |
| **Images** | Hängt Bilder an den Teil an, siehe [Bilder](#images). |
| **Generate summary** / **View summary** | Fasst die Geschichte bis zu diesem Teil zusammen oder zeigt die Zusammenfassung an, siehe [Zusammenfassungen](summaries.md). |
| **Delete summary** | Entfernt die Zusammenfassung dieses Teils. Bei einer [Meta-Zusammenfassung](summaries.md#meta-summaries) wirst du gefragt, ob sie aufgelöst oder vollständig gelöscht werden soll. |
| **Delete** | Löscht den Teil, siehe [unten](#deleting-a-part). |

*Regenerate* und *Swipe* verwenden die Turn Details des letzten Teils (siehe [unten](#turn-details)). Um zu ändern, was
passieren soll, bearbeite diese zuerst.

![Das Menü eines Teils mit geöffnetem Untermenü Inspect](../../images/story-part-menu.png)

![Token Usage eines Teils](../../images/token-usage.png)

<a id="part-metadata"></a>

## Metadaten eines Teils

Neben jedem Teil:

| | |
|---|---|
| **Order #n \| DB ID: m** | Die Position des Teils im Zweig und seine ID in der Datenbank. |
| **Model** | Der Inferenzanbieter, der den Teil geschrieben hat. |
| **Tokens: x (y)** | `x` Tokens Text im Teil, `y` Tokens im Prompt, der ihn erzeugt hat. |
| **Words** | Wörter im Teil. |
| **Turn Details** | Die Anweisungen, nach denen der Teil geschrieben wurde. |

### Turn Details

**Turn Details** öffnet *Scene Setting*, *POV Character*, *Present Characters* und *Instructions*, nach denen der Teil
geschrieben wurde. Beim letzten Teil lassen sie sich ändern (Änderungen werden sofort gespeichert) und werden von *Regenerate* und
*Swipe* verwendet. Bei früheren Teilen sind sie schreibgeschützt.

![Turn Details eines Teils](../../images/turn-details.png)

<a id="editing-the-text"></a>

## Den Text bearbeiten

Den generierten Text darfst du nach Belieben ändern. Wähle **Edit** im Menü des Teils, ändere den Text und wähle **Save**. Bearbeitete
Teile werden so an das Modell gesendet, wie du sie bearbeitet hast.

Wenn du einen Teil bearbeitest, den eine [Zusammenfassung](summaries.md) abdeckt, ist diese Zusammenfassung veraltet; Marginalia bemerkt das bei der nächsten
Generierung und verwirft die Zusammenfassung. Damit das nicht überraschend geschieht, prüft **Save** zuerst den neuen Text: Würden dadurch
Zusammenfassungen veralten, zeigt ein Fenster an, wie viele es sind, und bietet **Back to editing** (nichts wird gespeichert, der Editor bleibt
mit deinem Text geöffnet), **Save anyway** (die Zusammenfassungen veralten) und **Save and revalidate summaries** (der Text wird
gespeichert und die Zusammenfassungen bleiben gültig, für eine Änderung, die nichts an ihrer Aussage ändert, etwa einen Tippfehler). Die Prüfung erfolgt bei
**Save** (Menü, Tastenkürzel und Schaltfläche des Editors); die automatischen Speicherungen, zum Beispiel wenn du bei geöffnetem Editor eine Generierung
startest, fragen nicht nach.

<a id="keyboard-shortcuts"></a>

## Tastenkürzel

Am Computer (das [Smartphone-Layout](../phone.md) hat keine) funktioniert der Schreibablauf über die Tastatur:

| Taste | |
|---|---|
| `+` | Öffnet das Panel *New Turn Instructions* mit dem Cursor in *Instructions*. |
| `Ctrl+Enter` | Generiert aus dem geöffneten Panel. `Esc` schließt es; die Tastatur wirkt dann wieder auf die Geschichte. |
| `Ctrl+.` | Stoppt die laufende Generierung. |
| `s` / `r` | **Swipe** / **Regenerate** für den letzten Teil. |
| `e` | Öffnet den Editor des Teils, der auf dem Bildschirm am besten sichtbar ist (den des letzten Teils, wenn keiner sichtbar ist). |
| `Ctrl+S` | Speichert den Teil, der gerade bearbeitet wird (auch während der Cursor in seinem Text steht). |
| `/` | Setzt den Cursor in die Befehlsleiste (zuerst wird der Story-Tab angezeigt). |
| `Ctrl+Shift+F` | Öffnet den Tab *Outline* und setzt den Cursor in die Suche des Zweigs (`Enter` / `Shift+Enter` springen zum nächsten / vorherigen Treffer). |
| `Ctrl+Shift+H` | Öffnet das Fenster *Search and replace* des Buchs. |
| `a` | **Annotate selection**: erstellt eine Notiz zu dem Text, der in einem Teil markiert ist. |
| `Alt+PageDown` / `Alt+PageUp` | Zeigt den nächsten / vorherigen Tab und geht dabei die Tabs aller Sheets in der Reihenfolge des Layouts durch und wieder von vorn. |

Eine Taste ohne `Ctrl`, `Alt` oder `Meta` (wie `+`, `s`, `r`, `e`, `a`, `/`) funktioniert nur, wenn kein Textfeld den Fokus hat, sodass sie
beim Tippen nie stört. Die Tastenkürzel funktionieren im Story-Tab des geöffneten Buchs und nicht, solange ein anderes Fenster
darüber geöffnet ist. Die Schaltflächen zeigen ihre Taste im Tooltip an, und das Menü des letzten Teils zeigt sie hinter *Edit*, *Regenerate* und *Swipe*. Auf einem Mac funktioniert `Cmd` dort, wo bei einer Taste `Ctrl` steht (es sei denn, du hast diese `Cmd`-Taste einer anderen Aktion zugewiesen). Du kannst jede Taste unter
[Settings → Keyboard shortcuts](../account.md#keyboard-shortcuts) ändern.
<a id="deleting-a-part"></a>

## Einen Teil löschen

**Delete** entfernt den Teil aus der Geschichte. Die darauf folgenden Teile bleiben erhalten und schließen an den Teil davor an. Löschst du also einen Teil mitten in der Geschichte, wird er einfach herausgenommen. Löschst du den letzten Teil, wird der Teil davor zum neuen Ende des Zweigs.

<a id="deleting-many-parts-at-once"></a>

### Viele Teile auf einmal löschen

Das Einstellungsmenü (⚙) enthält **Mass delete**. Wenn du es einschaltest, erscheint links an jedem Teil ein Kontrollkästchen, und unter der Geschichte wird eine Leiste mit der Anzahl der angehakten Teile und einem Button **Delete** angezeigt. Hake die Teile an, die du loswerden willst (die Häkchen bleiben beim Scrollen erhalten, auch wenn die Geschichte immer nur einen Ausschnitt der Teile lädt). **Shift + Klick** auf ein Kontrollkästchen hakt alle Teile zwischen diesem und dem zuvor angeklickten an (oder entfernt ihre Häkchen); ein angehakter Teil ist rot getönt. Drücke dann **Delete**: Nach einer Bestätigung werden die Teile nacheinander gelöscht, begleitet von einem Fortschrittsbalken, der sich nicht anhalten lässt. Sie werden genauso gelöscht wie ein einzelner Teil: Die Teile, die auf einen gelöschten Teil folgten, schließen an den Teil davor an, und die gelöschten Teile wandern in den Papierkorb. Danach wird die Geschichte wieder angezeigt, und das Massenlöschen ist ausgeschaltet. **Cancel** in der Leiste oder eine erneute Wahl von **Mass delete** schaltet es aus, ohne etwas zu löschen. Auch das Starten einer Generierung schaltet es aus. Ein angehakter Teil, an dem gerade ein Fenster oder eine Übersetzung arbeitet, bleibt in der Geschichte, und Marginalia sagt dir, was ihn belegt.

![Massenlöschen mit einigen angehakten Teilen](../../images/story-mass-delete.png)

<a id="redrafting-a-part"></a>

## Einen Teil überarbeiten

**Regenerate** und **Swipe** wirken nur auf den letzten Teil und schreiben ihn von Grund auf neu. **Redraft** funktioniert bei jedem Teil, auch bei einem alten mitten in der Geschichte, und behält alles bei, was du nicht ändern lassen willst. Wähle **Redraft** im Menü des Teils:

1. Schreibe in **Instructions for the redraft**, was sich ändern soll: *mehr Dialog zwischen den beiden einfügen*, *den Kampf länger machen*, *die Erklärung der Karte streichen*, *das Ende so lassen, wie es ist*. Bleiben die Anweisungen leer, wird der Teil mit denselben Ereignissen neu geschrieben.
2. Wähle **Length**, wenn der Teil **Shorter** oder **Longer** werden soll (Standard ist **Same length**): Ein Satz, der darum bittet, wird hinter deine Anweisungen gesetzt (siehe [Redraft Shorter Prompt und Redraft Longer Prompt](prompts.md#redraft-shorter-and-longer)).
   Wähle **Redraft**. Der Text läuft nach und nach in **Redrafted text** ein; **Stop** beendet das vorzeitig. Wähle **Redraft again** für einen weiteren Versuch, wenn du magst mit anderen Anweisungen. **Differences** zeigt Wort für Wort, was sich gegenüber dem Teil geändert hat.
   Hat der Teil offene [Anmerkungen](annotations.md), gibt **Deal with the open annotations of the part** (anfangs angehakt) auch diese an das Modell weiter, und **Apply** markiert sie als erledigt.
3. Der überarbeitete Text steht in einem Feld, das du noch bearbeiten kannst (über das Symbol in seiner Ecke wächst es so weit, dass der ganze Text hineinpasst), und **Differences** berücksichtigt deine Änderungen. **Apply** ersetzt damit den Text des Teils; **Close** verwirft ihn. Vor **Apply** ändert sich nichts im Buch.

![Das Redraft-Fenster: die Anweisungen, der neue Text und die Unterschiede](../../images/redraft-dialog.png)

Das Modell erhält die [Redraft-Prompts](prompts.md#redraft-prompt): den Teil, deine Anweisungen, die Geschichte vor dem Teil (die ältere Geschichte als [Zusammenfassungen](summaries.md), wo es gültige gibt, den Rest als Text, wobei der neueste Teil Vorrang hat, wenn nicht alles hineinpasst), so viel von der Geschichte nach dem Teil, wie hineinpasst (bis zu einem Viertel des Platzes), die Lore, die die Lorebooks diesem Teil jetzt geben (für den Zug des Teils neu ermittelt, sodass die Änderung eines Eintrags in die Überarbeitung einfließt; die Lore, mit der der Teil geschrieben wurde, wird nur verwendet, wenn das Buch kein Lorebook hat), Erzählperspektive, Zeitform und Stil des Buchs sowie Szenenschauplatz, Perspektivfigur, anwesende Figuren und Anweisungen des Zugs, aus dem der Teil stammt. Die Geschichte nach dem Teil ist dabei, damit der neue Text weiterhin zu ihr hinführt: Ereignisse, auf die sich die folgenden Teile stützen, sollten erhalten bleiben.

Der Teil behält seinen Platz, seine Zusammenfassung, seine Bilder und die Angaben dazu, wie er generiert wurde; der Text, seine Wörter und Tokens werden ersetzt, und der Teil gilt als bearbeitet. Das Übernehmen der Überarbeitung ist eine Änderung wie **Save** im Editor. [Zusammenfassungen](summaries.md), die den alten Text beschreiben, sind danach also veraltet, und Marginalia sagt dir, wie viele es sind. Eine Zusammenfassung am Teil selbst gehört dazu.

Wenn eine Zusammenfassung den Teil beschreibt (der Teil hat eine, oder ein neuerer Teil des Zweigs hat eine), zeigt das Fenster das Kontrollkästchen **Revalidate the summaries this redraft makes outdated**, das anfangs nicht angehakt ist. Hake es an, wenn die Zusammenfassungen weiterhin das Richtige aussagen (die Überarbeitung hat die Formulierungen geändert, nicht die Handlung): **Apply** berechnet dann ihren Hash neu, und sie bleiben gültig. Lass es ohne Häkchen, wenn sich die Ereignisse geändert haben, und erstelle die Zusammenfassungen neu.

Das Fenster blockiert die Geschichte nicht, siehe [Neben dem Fenster arbeiten](#working-beside-the-redraft-and-annotation-windows).

<a id="working-beside-the-redraft-and-annotation-windows"></a>

### Neben den Fenstern für Überarbeitung und Anmerkungen arbeiten

Am Computer stehen die Fenster **Redraft** und **Annotate with AI** rechts neben der Geschichte und lassen sie benutzbar: Du kannst die Geschichte lesen, scrollen und bearbeiten, während das Modell schreibt. Ziehe ein Fenster an seiner Titelleiste, um es zu verschieben, oder an seinem Rand, um seine Größe zu ändern. Der Pfeil (⌄) in der Titelleiste klappt ein Fenster in das [Panel der Läufe](#the-panel-of-the-runs) unten links auf der Seite ein: Das Modell arbeitet weiter, **Open** (oder ein Klick auf den Eintrag) holt das Fenster zurück, und **Stop** hält das Modell an (sobald es fertig ist, schließt **Close** das Fenster). Auf dem Smartphone verdecken die Fenster die Geschichte weiterhin, lassen sich aber auf dieselbe Weise einklappen.

![Das Redraft-Fenster neben der Geschichte, während das Modell schreibt, und der Lauf im Panel unten links](../../images/redraft-beside-story.png)

**Close und Stop sind zwei verschiedene Dinge.** Das fenstereigene **Stop** hält das Modell an, und das Fenster bleibt mit dem, was bereits angekommen ist, bestehen. **Close**, während das Modell arbeitet, hält es nicht an: Das Fenster klappt in das Panel ein, und das Modell arbeitet in seiner Warteschlange weiter; seine Antwort steht im Fenster, wenn du es wieder öffnest. Schließt du ein Fenster, dessen Modell fertig ist, oder wählst du dafür **Close** im Panel, ist es weg; auch das Schließen des Buchs oder des Browser-Tabs hält ein eingeklapptes Fenster an. Dasselbe gilt für die anderen Fenster, die auf ein Modell warten: eine **summary** (sowie *Create summaries* und *Rewrite all summaries*), den [Reviewer](../extensions/reviewer.md), die Buchbeschreibung, die Generatoren für Lore und Gliederung, die Bild- und Manga-Generatoren und den Persona-Schreiber von Beta Readers. Die Fenster *Studio* und *Convert* des Hörbuchs blockieren die Seite ebenfalls nicht; sie zu schließen hat die Umwandlung noch nie angehalten.

Solange ein Fenster zu einem Teil geöffnet (oder eingeklappt) ist, zeigt der Teil neben seinem Menü an, was er gerade tut (*Redrafting · The book*), und **Regenerate**, **Swipe**, **Redraft**, **Annotate with AI**, **Merge into previous** und **Delete** sind für diesen Teil deaktiviert, damit das Fenster seinen Teil nicht verliert. Den Teil zu bearbeiten bleibt möglich. Wird das Buch geschlossen, werden auch seine Fenster geschlossen und ihre Modelle angehalten. Ein Teil, an dem ein [Übersetzer](../extensions/real-language-translator.md) arbeitet, zeigt auf dieselbe Weise *Translating the speech of the part...* an, und zwei Übersetzer arbeiten nie gleichzeitig an einem Teil: Der zweite meldet, dass der Teil gerade in Benutzung ist.

- Wenn du eine Überarbeitung des ganzen Teils mit **Apply** übernehmen willst und der Teil nach dem Öffnen des Fensters geändert wurde (du hast ihn inzwischen bearbeitet), fragt Marginalia zuerst nach: **Differences** vergleicht dann den Teil in seinem jetzigen Zustand mit der Überarbeitung, sodass du siehst, was beim Übernehmen ersetzt würde; wähle **Apply anyway** oder **Cancel**. Eine Überarbeitung, die [sich selbst übernimmt](annotations.md#annotating-every-new-part-automatically), tut das nicht, wenn der Teil geändert wurde: Stattdessen wartet das Fenster auf dich.
- Wurde der Teil gelöscht, bevor du die Überarbeitung mit **Apply** übernimmst oder die Anmerkungen hinzufügst, sagt das Fenster dir das, schreibt nichts und schließt sich.
<a id="the-panel-of-the-runs"></a>

### Das Panel der Vorgänge

Alles, was gerade mit einem Modell an Ihren Büchern arbeitet, ist unten links auf jeder Seite aufgelistet: eine Generierung, eine Überarbeitung oder eine Annotation, eine Übersetzung durch den [Real-Language](../extensions/real-language-translator.md)- oder den [Conlang](../extensions/conlang-translator.md)-Übersetzer, eine Neufassung der Zusammenfassungen, der Knowledge Tracker beim Lesen der Geschichte, eine [Audiobook](../extensions/audiobook.md)-Umwandlung, ein Befehl der Befehlsleiste, der eine Weile dauert (*Draft instructions*, eine Zusammenfassung ...: sein Fenster steht an der Seite und lässt sich wie die anderen einklappen), ein [Agent](../agents.md) bei der Arbeit. Auch die Fenster, in denen Sie auf eine Antwort warten, sind aufgelistet, solange das Modell antwortet: **Impersonate**, der Hilfe-Assistent, eine Schnellübersetzung, der Conlang-Designer, ein Chat von Side Query (und das Benennen seines Tabs), Beta Readers oder der Plot-Assistent. Aufgelistet werden Ihre Vorgänge von **allen Ihren geöffneten Seiten** (ein anderer Tab, das Telefon), nicht nur die auf dieser Seite gestarteten. Läuft nichts, wird nichts angezeigt. Auch das Fenster der Knowledge und State Tracker ist ein Eintrag des Panels: Wird es geschlossen, während das Modell arbeitet, klappt es sich dort ein.

![Das geöffnete Panel der Vorgänge: die darin eingeklappte Überarbeitung mit dem Ende des Modelltextes, Open und Stop](../../images/runs-panel.png)

- **Geschlossen** ist es eine kleine Leiste: der erste Vorgang, wie viele weitere es gibt (*Translating the speech of the part... · 2 more*) und ein sich bewegender Balken, solange ein Modell arbeitet. Klicken Sie darauf, um die Liste zu öffnen; sie öffnet sich von selbst, wenn Sie ein Fenster hineinklappen.
- **Geöffnet** zeigt jeder Vorgang, was er tut, das Buch, wie lange er schon läuft, worauf er wartet und das Ende dessen, was das Modell schreibt:
  - *Waiting for the model: 2 requests before this one*, wenn das Modell mit anderen Anfragen beschäftigt ist (siehe *Connections* in [Inference-Anbieter](../inference-providers.md));
  - *The model is thinking...* oder *The model is writing...*, darunter das Ende seiner Überlegungen oder seiner Antwort;
  - *Waits for you*, wenn der Vorgang auf eine Entscheidung von Ihnen wartet (eine Überarbeitung, die übernommen werden soll, ein Vorschlag des Knowledge Tracker, den Sie prüfen sollen, die Frage des Prompt Inspector vor einer Generierung, ein Befehl des Plot-Assistenten, den Sie erlauben sollen).
- **Stop** hält den Vorgang an, egal wo er gestartet wurde. **Open** oder ein Klick auf den Eintrag zeigt ein eingeklapptes Fenster wieder an (nur auf der Seite, auf der es geöffnet wurde) oder den Vorgang selbst; wenn der Vorgang auf Sie wartet, heißt es **Review**. Ein Vorgang des Knowledge Tracker öffnet sein Buch auf dieser Seite (sofern hier kein anderes Buch geöffnet ist; andernfalls werden Sie gebeten, dieses zuerst zu schließen), wechselt zum Tab Knowledge und zeigt die Prüfung an. Das **Stop** eines Agenten pausiert ihn. **Close** schließt ein Fenster endgültig (und stoppt sein Modell).
- **Was beendet ist**, bleibt zwei Stunden lang in der Liste, unterhalb dessen, was läuft, mit dem Ausgang (*Completed*, *Failed*) und der Dauer: eine Übersetzung, Zusammenfassungen, was auf einen Teil folgte, die Sitzung eines Agenten, ein Import, Arbeit, die weiterlief, nachdem Sie ihre Seite verlassen hatten. **Close** entfernt den Eintrag aus der Liste. Eine Generierung der Geschichte und die Vorgänge, die Sie angehalten haben, werden nicht aufbewahrt.
- Am Computer können Sie das Panel an seinem Griff (⋮ an seiner linken Seite) verschieben; es bleibt in diesem Browser dort, wo Sie es ablegen. In der unteren Hälfte der Seite wächst es beim Öffnen nach oben, wie in seiner Ecke, und es bleibt immer innerhalb der Seite. Steht es dort, wo sich der runde Knopf des [Hilfe-Assistenten](../administration/help-assistant.md) befindet (über einem Buch sind beide in der linken unteren Ecke), weicht der Knopf zur Seite und kommt zurück, wenn der Platz wieder frei ist.

Wenn ein von Ihnen gestarteter Vorgang endet, nachdem seine Seite geschlossen wurde, sendet eine andere Ihrer geöffneten Seiten seine [Benachrichtigung](../account.md#notifications) (für die Vorgänge, die eine haben, etwa die Neufassung der Zusammenfassungen).

**Was abgelehnt wird, während etwas läuft.** Der nächste Teil wird nicht generiert, solange ein [Überarbeitungs](#redrafting-a-part)-Fenster des Buches geöffnet ist (schließen Sie es oder übernehmen Sie es zuerst) oder solange ein Befehl der Befehlsleiste kurz davor ist, etwas zu generieren. Ein Teil wird nicht mit dem vorherigen Teil zusammengeführt, solange ein Fenster oder eine Übersetzung an diesem arbeitet, und Suchen und Ersetzen lässt den Teil aus, den eine Generierung gerade schreibt (er wird als übersprungen gezählt). Ein [Agent](../agents.md) startet nicht für ein Buch, das in einem Fenster geöffnet ist oder an dem etwas anderes arbeitet. Wenn mehrere Vorgänge auf ein Modell warten, kommt Ihre nächste Generierung vor der Annotation, der Übersetzung oder dem Audio des vorherigen Teils an die Reihe.

<a id="redrafting-only-a-passage"></a>

### Nur eine Passage überarbeiten

Um ein paar Sätze neu zu schreiben und den Rest des Teils unverändert zu lassen, markieren Sie sie im Text des Teils und machen Sie einen **Rechtsklick** (am Telefon ein langes Drücken): Das Menü enthält **Redraft selection**. (Das Menü ☰ des Teils bietet dies nicht an, denn beim Öffnen kann in manchen Browsern die Markierung verloren gehen.) Das Fenster funktioniert wie oben, mit zwei Unterschieden: Es zeigt den **Selected text**, und die Überarbeitung ist nur der Text, der ihn ersetzt. Das Modell erhält den ganzen Teil mit markierter Auswahl sowie die Geschichte und die Lore drumherum, sodass sich die neue Passage an die Sätze davor und danach anschließt. **Differences** vergleicht die Auswahl mit dem überarbeiteten Text; **Apply** setzt den überarbeiteten Text an die Stelle der Auswahl und behält den Rest des Teils bei, einschließlich des Leerzeichens oder Zeilenumbruchs an den Rändern der Auswahl. Bei offenen [Annotationen](annotations.md) bietet das Kontrollkästchen nur diejenigen an, deren Passage sich mit der Auswahl überschneidet. Wurde der Teil geändert, nachdem Sie den Text markiert hatten (in einem anderen Fenster), verweigert **Apply** die Übernahme, und Sie markieren den Text erneut. Während der Teil bearbeitet wird, wird die Markierung im Editor verwendet, und die Bearbeitung wird zuerst gespeichert.


<a id="what-follows-a-generated-part"></a>

### Was auf einen generierten Teil folgt

Wenn ein Teil, den Sie generiert haben (über die Seite oder die Befehlsleiste), fertig ist, kann das Buch von selbst noch mehr damit tun, in dieser Reihenfolge:

1. **Annotate**: Die [automatische Annotation](annotations.md#annotating-every-new-part-automatically) prüft den Teil.
2. **Mark phrases**: Die [Beobachtungsliste für Phrasen](annotations.md#watching-for-phrases) annotiert die Phrasen, die sie findet (ohne Modell).
3. **Redraft**: Der Teil wird neu geschrieben, um die Anmerkungen zu berücksichtigen.
4. **Translate**: Die Übersetzer [Real language](../extensions/real-language-translator.md) und [Conlang](../extensions/conlang-translator.md) übersetzen seine wörtliche Rede.
5. **Knowledge**: Der [Knowledge Tracker](../extensions/knowledge-tracker.md) liest ihn.
6. **Audio**: Das [Audiobook](../extensions/audiobook.md) macht daraus Audio.

Es laufen nur die Schritte, die im Buch eingeschaltet sind. Sie laufen auf dem Server, sodass die Seite geschlossen werden kann, und sie bilden einen einzigen Eintrag im [Panel der Vorgänge](#the-panel-of-the-runs): *After part 14: Annotate ✓ · Redraft … · Translate*, mit dem Text des Modells und einem einzigen **Stop**. Was den Text verändert, kommt zuerst, damit der Tracker und das Audio den endgültigen Text erhalten. Ein Schritt, der auf Sie wartet (Anmerkungen oder eine Überarbeitung zur Auswahl), öffnet sein Fenster, und der Eintrag hat **Review**, um es auf einer anderen Seite zu öffnen.

- **Stop**, das Schließen eines Fensters, das auf Sie wartet, oder ein fehlschlagender Schritt beendet die Abfolge an dieser Stelle: Was erledigt wurde, bleibt erhalten, der Rest wird nicht ausgeführt, und eine Meldung nennt, was noch offen ist und von Hand erledigt werden muss (jeder Schritt hat seine eigene Aktion am Teil).
- Während die **Überarbeitung** läuft, kann der nächste Teil nicht generiert werden (Sie erfahren, welcher Vorgang das verhindert); während die anderen Schritte laufen, ist es möglich.
- Der Teil kann erst gelöscht werden, wenn sein Text endgültig ist; wird er erneut generiert, endet das, was auf seine frühere Version folgte.
- Ein [Agent](../agents.md) führt diese Schritte mit seinen eigenen Befehlen aus: Auf einen Teil, den ein Agent generiert hat, folgt nichts.
<a id="merging-a-part-into-the-previous-one"></a>

## Einen Teil mit dem vorherigen zusammenführen

Einem Modell, das mitten im Satz aufgehört hat (Längenbegrenzung der Antwort, abgebrochene Verbindung), kann man nicht verlässlich sagen, es solle denselben Text „fortsetzen“. Schreiben Sie stattdessen den nächsten Teil (*mach dort weiter, wo der letzte Teil aufgehört hat*) und verbinden Sie die beiden mit **Merge into previous part** im Menü des zweiten Teils. Es öffnet sich eine Überprüfung:

- **Join the texts with**: eine Leerzeile, ein Zeilenumbruch, ein Leerzeichen oder nichts. Die Vorauswahl richtet sich nach dem Ende des vorherigen Textes: ein neuer Absatz nach einem Text, der mit einem vollständigen Satz endet, ein Leerzeichen nach einem abgeschnittenen.
- Die **Szenerie**, die **POV-Figur**, die **anwesenden Figuren** und die **Anweisungen** beider Durchgänge, zusammengefasst in Feldern, die Sie bearbeiten können. Was die beiden Durchgänge am Anfang gemeinsam haben, bleibt nur einmal erhalten („Schreib das Duell. Fass dich kurz“ und „Schreib das Duell. Lass es regnen“ ergeben den ersten Text und „Lass es regnen“ in der nächsten Zeile).
- **Data**: was die beiden Teile gespeichert haben, Wert für Wert (zum Beispiel die [Variablen](../templates/macros.md) der Geschichte und die Daten von Erweiterungen), jeweils mit der Angabe, ob der Wert gleich oder verschieden ist oder nur bei einem der Teile vorkommt. Der zusammengeführte Teil behält den Wert des **späteren Teils** (dort steht die Geschichte jetzt), außer Sie wählen dafür den Wert des vorherigen Teils oder lassen den Wert weg. Gleiche Werte sind ausgeblendet, solange Sie sie nicht anzeigen lassen.

![Die Überprüfung, bevor ein Teil mit dem vorherigen zusammengeführt wird](../../images/part-merge-dialog.png)

Der vorherige Teil behält seinen Platz, seine Zusammenfassung und die Angaben dazu, wie er erzeugt wurde (Prompt, Modell, Zeiten). Er erhält den verbundenen Text, die verbundenen Überlegungen des Modells und die Bilder, und seine Wörter und Tokens werden neu gezählt. Der Teil, den Sie zusammengeführt haben, wird gelöscht (er liegt im [Trash](../trash.md)), und was auf ihn folgte, schließt nun an den vorherigen Teil an. Zusammenfassungen, die die beiden Teile abdecken, gelten wie nach einer Bearbeitung als veraltet. Der [Verlauf](version-history.md#backups-copies-and-the-trash) des zusammengeführten Teils wird entfernt, und der verbleibende Teil hat den verbundenen Text als Version **Merged**. Ein Teil kann nicht zusammengeführt werden, wenn er der erste Teil des Buches ist oder wenn der Teil davor weitere Fortsetzungen hat (Swipes des Teils): Löschen Sie diese oder machen Sie daraus zuerst einen Zweig.

<a id="images"></a>

## Bilder

Ein Teil kann Bilder haben: eine Karte, das Porträt einer Figur, eine Illustration. Wählen Sie **Images** im Menü des Teils, um die Liste seiner Bilder zu öffnen.

![Der Dialog Images eines Teils](../../images/images-dialog.png)

- **Add image** (oder eine Datei darauf ziehen) lädt ein PNG-, JPEG-, GIF- oder WebP-Bild von bis zu 10 MB hoch. WebP-Bilder werden beim Hochladen in PNG umgewandelt, weil Word- und PDF-Dateien kein WebP enthalten können.
- **Caption** wird unter dem Bild angezeigt. Das Feld darf leer bleiben.
- **Position in the part** ist ein 3x3-Raster. Die Spalte steht für die Seite des Textes (links, Mitte, rechts), die Zeile für die Stelle darin: Oben ist vor dem Text, die Mitte ist mitten im Text, unten ist nach dem Text. Klicken Sie zur Auswahl auf ein Quadrat.
- **Text flows around the image** lässt den Text um das Bild herumlaufen statt darüber und darunter. Links oder rechts läuft der Text neben dem Bild. In der mittleren Spalte steht der Text auf beiden Seiten des Bildes: Einige Blöcke des Textes (etwa 400 Zeichen, mindestens zwei Blöcke) in dieser Zeile werden zu zwei Spalten, der erste Teil links vom Bild und der Rest rechts, sodass man die linke Spalte hinunterliest und in der rechten weiterliest. Zwei Bilder an derselben Stelle stehen übereinander zwischen den Spalten. Wenn der Text keinen Platz für zwei Spalten bietet (nur ein Absatz, oder die Blöcke sind schon durch den darüberliegenden Abschnitt belegt), bildet das Bild einen eigenen, zentrierten Block.
- **Width** ist die Breite des Bildes in Prozent der Textbreite. **Automatic** behält die Größe des Bildes bei (nie breiter als der Text; ein Bild mit Text auf beiden Seiten ist 30 % breit). Ein Bild, neben dem der Text läuft, ist höchstens 60 % breit, eines mit Text auf beiden Seiten höchstens 40 %, damit dem Text etwas Platz bleibt.
  Die Höhe folgt den Proportionen des Bildes.
- Die Schaltfläche mit dem Papierkorb entfernt das Bild aus dem Teil.

![Die Position eines Bildes: in der Mitte, mit umlaufendem Text](../../images/images-position.png)

**Preview as in the viewer** (eine Schaltfläche im Dialog und derselbe Eintrag im Menü des Teils, wenn der Teil Bilder hat) zeigt den Teil so, wie ihn der [Viewer](publishing.md) darstellt, mit dem Textstil des Buches: die Bilder dort, wo Sie sie platziert haben, und mit einem Umschalter zwischen einem breiten und einem schmalen Bildschirm (Smartphone). Verwendet wird der Text, wie er gerade im Editor steht, ob gespeichert oder nicht.

![Die Vorschau: der Text in zwei Spalten mit dem Bild dazwischen](../../images/images-preview.png)

Der Story-Editor selbst berücksichtigt die Position nicht: Er zeigt die Bilder als Liste unter dem Text des Teils. Die Position wird vom Viewer und von den [Exporten](export.md#images) verwendet.

Wo im Text ein Bild landet, hängt nicht von Zahlen ab, die mit ihm gespeichert werden: Der Text wird zwischen seinen Blöcken geteilt (Absätze, Listen, Zitate und Codeblöcke werden nie zerschnitten), sodass die Bilder dort bleiben, wo sie hingehören, wenn Sie den Text bearbeiten. Die Mitte ist die Stelle zwischen zwei Blöcken, die der Textmitte am nächsten liegt. Ein Bild unten, um das der Text fließt, wird vor den letzten Block gesetzt, damit zumindest dieser Block neben ihm läuft. Bilder an derselben Stelle behalten die Reihenfolge der Liste. Folgen sie an derselben Stelle aufeinander (und lassen den Text nicht um sich herumfließen), stehen sie in einer Reihe, sofern sie hineinpassen. PDF und Word tun das bei Bildern, die eine Breite haben.

Bilder sind **nicht Teil des Textes**. Das Modell sieht sie nie, sie stehen nicht im Prompt, sie zählen nicht als Tokens und sie ändern die [Zusammenfassungen](summaries.md) nicht. Sie sind auch kein Markdown: Ein im Text geschriebener Link `![](...)` ist kein Bild des Teils, verwenden Sie stattdessen **Images**.

Gut zu wissen:

- **Regenerate** behält die Bilder des Teils, auch wenn die Generierung fehlschlägt. **Swipe** schreibt einen neuen Teil (eine neue Version neben der alten), der ohne Bilder beginnt. **Branch Story** kopiert die Bilder in den neuen Teil.
- Bilder gehören zu Ihrem Konto. Im [Viewer](publishing.md) sehen auch die Leser eines veröffentlichten Buches die Bilder, außer Sie deaktivieren **Show the images to readers** im Tab *About* des Buches.
- Eine [Sicherung](backups.md) merkt sich, welche Bilder ein Teil hat, aber nicht die Bilddateien. Wird eine Sicherung in einem anderen Konto oder einer anderen Installation wiederhergestellt, entstehen Teile ohne ihre Bilder.
- Wenn Sie ein Bild aus einem Teil entfernen, wird es nur vom Teil gelöst. Die Datei bleibt erhalten und ist weiterhin unter [Resources](../resources.md) aufgeführt, wo Sie sie herunterladen, ersetzen oder löschen können. Wird sie dort gelöscht, verschwindet sie aus jedem Teil, der sie verwendet. Die Datei selbst bleibt im Datenordner.

<a id="summaries"></a>

## Zusammenfassungen

Die Schaltfläche **Summaries** in der unteren Leiste (links neben dem Einstellungsmenü ⚙) öffnet die Übersicht über die Zusammenfassungen des Zweigs, wo Sie diese bearbeiten, löschen und zu Meta-Zusammenfassungen zusammenführen können. Der Tooltip der Schaltfläche zeigt, wie viele Tokens die verwendeten Zusammenfassungen im Prompt belegen. Siehe [Zusammenfassungen](summaries.md#the-summaries-overview).

<a id="how-much-of-the-context-the-story-takes"></a>

## Wie viel vom Kontext die Geschichte belegt

Das Einstellungsmenü (⚙) enthält **Branch Tokens**. Dort sehen Sie, noch bevor Sie etwas generieren, wie viel die Geschichte des aktiven Zweigs vom Prompt belegt: einen Balken für die Geschichte **ohne Zusammenfassungen** (alle Teile) und **mit Zusammenfassungen** (die Zusammenfassungen und die Teile nach der neuesten davon) sowie eine Tabelle mit den Teilen, den Tokens und dem Anteil am **Prompt-Budget** (der Kontext des Modells des Buches abzüglich des Platzes für die Antwort). Es zählen nur Zusammenfassungen, die die Geschichte noch richtig beschreiben. Diejenigen, die nicht mehr passen, werden benannt; sie werden verworfen, wenn ein Teil generiert wird. Die Lore, das System-Template und die Anweisungen des Durchgangs beanspruchen Platz aus demselben Budget. Ohne ein Modell mit angegebener Kontextgröße enthält die Tabelle keine Anteile.

![Branch Tokens](../../images/branch-tokens.png)
<a id="which-lore-entries-were-used"></a>

## Welche Lore-Einträge verwendet wurden

**Lore Usage** im Einstellungsmenü (⚙, **Analysis**) zeigt, welche Einträge im Lorebook des Buchs bei den Generierungen verwendet wurden und welche nie, sodass du ein Lorebook danach ausdünnen kannst, was es tatsächlich tut, und nicht nach Vermutungen. Jede Generierung hält fest, welche Einträge in ihren Prompt eingeflossen sind (und die Tokens jedes einzelnen); das Fenster addiert das über die Teile:

- **Parts** legt fest, was gezählt wird: der **Active branch** oder **All branches**, also jeder Zweig und jeder Swipe des Buchs.
- **From part** und **To part** begrenzen den Bereich, nummeriert wie in der Gliederung (der erste Teil eines Zweigs ist 1; bei allen Zweigen gibt die Zahl an, wie tief der Teil im Baum liegt); lass sie für Anfang und Ende leer.
- **Show** behält die Einträge, die in den gezählten Teilen **Never used**, **Sometimes used** oder **Always used** waren.

![Das Fenster Lore Usage](../../images/lore-usage.png)

Die Tabelle hat eine Zeile für jeden Eintrag der Lorebooks des Buchs, die am häufigsten verwendeten zuerst: sein Lorebook, ob er nie, manchmal oder immer verwendet wurde, in wie vielen Teilen (von den Teilen, die eine Aufzeichnung haben, mit Prozentangabe), die Tokens, die er in allen zusammen und pro Verwendung gekostet hat, sowie den ersten und den letzten Teil, der ihn verwendet hat. Klicke auf eine Spaltenüberschrift, um zu sortieren. Ein Eintrag, der früher verwendet wurde, aber jetzt nicht mehr in den Lorebooks des Buchs steht (gelöscht, verschoben, oder sein Lorebook ist abgeschaltet oder gehört nicht mehr zum Buch), bleibt in der Liste und ist mit *not in the lorebook now* markiert; ein gelöschter hat keinen Namen.

Gezählt werden nur die Teile, die eine Aufzeichnung haben: Ein Teil, der von Hand getippt wurde, der entstanden ist, bevor Marginalia diese Aufzeichnung führte, oder der geschrieben wurde, als das Buch kein Lorebook hatte, hat keine, und das Fenster gibt an, wie viele das sind. Einträge unter *Always used* könnten konstante Einträge sein, die unter *never used* sind Kandidaten zum Entfernen oder für einen besseren Filter; [**Preview activation**](../lorebooks/entries.md#preview-activation) im Lorebook-Editor zeigt, warum ein Eintrag jetzt nicht auslöst.

<a id="text-styles"></a>

## Textstile

Das Einstellungsmenü (⚙) in der unteren Leiste enthält **Appearance → Change Styles For Text**, ein Menü mit einem Eintrag pro Stil, nach Namen sortiert.
Wie du einen Stil erstellst, steht in der [Anleitung zu Stilen](styling-guide.md).
Ein Stil bestimmt, wie der Text der Teile aussieht: Schriftart, Größe, Farben, Ausrichtung, Überschriften... Die Anwendung bringt zwei Stile mit, die nicht geändert werden können: **Normal** (das Aussehen der Anwendung) und **Book** (ein Lesestil wie in einem Buch, den auch der [Viewer](publishing.md) verwendet), und eigene kannst du unter [Settings → Styles](../account.md#styles) erstellen.

- Der erste Eintrag, **Default (...)**, folgt deinem *Standardstil* (dem, der unter *Settings → Styles* markiert ist, bzw. Normal, wenn du keinen gewählt hast). Ein neues Buch hat keinen eigenen Stil und zeigt diesen an.
- Wählst du einen anderen Eintrag, wird der Stil **im Buch** gespeichert und überschreibt damit den Standard nur für dieses Buch; der angehakte Eintrag ist der, den das Buch gerade hat. **Default** nimmt die Wahl zurück.
- Ein Stil, den du löschst, fällt in den Büchern, die ihn verwendet haben, auf deinen Standard zurück.

![Appearance, Change Styles For Text: die Stile zur Auswahl](../../images/story-style-menu.png)

Im Stil **Book** werden Absätze im Blocksatz gesetzt und lange Wörter automatisch getrennt, und zwar mit dem Wörterbuch der **Language** des Buchs (festgelegt im [Tab About](managing-books.md#the-about-tab)). Die Silbentrennung übernimmt der Browser; für einige seltene Sprachen hat er kein Wörterbuch, und der Text wird dann einfach nicht getrennt.

Bücher, bei denen der alte Schalter *Change Styles For Text* eingeschaltet war, zeigen weiterhin den Stil Book, bis du einen anderen Eintrag wählst.

<a id="highlighting-generated-text"></a>

## Generierten Text hervorheben

Im Einstellungsmenü (⚙) gibt es außerdem die ankreuzbare Option **Highlight Generated Text**. Solange sie eingeschaltet ist, werden in jedem Teil die Wörter hervorgehoben, die ein Modell geschrieben hat, sodass sich abhebt, was du hinzugefügt oder umgeschrieben hast. Marginalia verfolgt den Text durch die [Versionen des Teils](version-history.md): Jede Version wird über die vorherige gelegt, und die Wörter, die beide gemeinsam haben, behalten ihren Urheber. Ein Satz, den du in einen generierten Text getippt hast, bleibt also deiner, egal wie oft das Modell den Rest umschreibt. Ein Teil, den du nie bearbeitet hast, wird vollständig hervorgehoben; in einem Teil, den du selbst geschrieben hast, ist nichts hervorgehoben. Was ein Agent geschrieben hat, zählt als Text des Modells. Der Schalter wird nicht gespeichert: Wird die Seite neu geöffnet, ist er wieder aus.

Ein Teil, dessen [Verlauf abgeschaltet ist](version-history.md), hat keine Versionen, denen man folgen könnte: Er wird mit dem Text verglichen, den das Modell zuerst generiert hat. Die Hervorhebung funktioniert auch auf dem [Smartphone](../phone.md).

Dieselbe Zählung liefert das Verhältnis: Der Tab **Info** des Buchs enthält **Authorship of the branch** mit einer Schaltfläche **Calculate**, die angibt, wie viel Prozent der Wörter im aktiven Zweig du geschrieben hast und wie viel Prozent ein Modell generiert hat, und [der Export](export.md) kann die Datei mit einer Angabe dazu abschließen.

![Hervorgehobener generierter Text und das Einstellungsmenü](../../images/highlight-generated.png)

<a id="commands"></a>

## Befehle

Neben dem Menü unterhalb der Geschichte befindet sich eine **Befehlszeile**: Tippe `/`, um die Befehle zu sehen, wähle einen aus und drücke **Enter** (oder die Wiedergabe-Schaltfläche), um ihn auszuführen. Was ein Befehl zurückgibt, wird in einem kleinen Fenster über der Zeile angezeigt. Unter [Befehle](../commands/index.md) erfährst du, wie man Argumente schreibt, was die Hilfe anzeigt und wie man einen Befehl abbricht, der eine Weile braucht. Die Befehlszeile gibt es bisher nur im Tab der Geschichte im Desktop-Layout.
<a id="search-and-replace"></a>

## Suchen und Ersetzen

Das Einstellungsmenü (⚙) enthält auch **Clear history of the book** und **Empty trash of the history**, siehe [Versionsverlauf](version-history.md#deleting-versions).

Das Einstellungsmenü (⚙) enthält auch **Search and replace**, womit sich ein Wort, ein Name oder eine Wendung in der ganzen Geschichte auf einmal ändern lässt. Das Fenster hat ein Feld **Search for**, ein Feld **Replace with** und diese Optionen:

![Das Einstellungsmenü mit Search and replace](../../images/story-settings-menu.png)

![Das Fenster Search and replace mit eingegebenem Suchtext](../../images/search-replace-dialog.png)

| Option | Standard | Bedeutung |
|---|---|---|
| **Search by regex** | aus | Der Suchtext ist ein [regulärer Ausdruck](../regular-expressions.md), und die Ersetzung kann dessen Gruppen verwenden (`$1`). Andernfalls wird der Text so gesucht, wie er eingegeben wurde. |
| **Case sensitive** | an | Ein Text wird nur in der Groß- und Kleinschreibung gefunden, in der Sie ihn eingegeben haben (*John* findet nicht *john*). Aus: Die Groß- und Kleinschreibung spielt keine Rolle. Gesperrt, solange **Search by regex** eingeschaltet ist. |
| **Search in summaries** | an | Auch die [Zusammenfassungen](summaries.md) werden durchsucht und geändert. |
| **Search in all branches** | aus | Alle [Zweige](branches-and-story-tree.md) werden durchsucht, andernfalls nur der aktive. |
| **Revalidate all summaries** | an | Nach dem Ersetzen ist jede [Zusammenfassung](summaries.md) des Buchs wieder gültig, siehe unten. |

Bei einem regulären Ausdruck wird die Groß- und Kleinschreibung immer so genommen, wie sie eingegeben wurde; beginnen Sie ihn mit `(?i)`, um sie zu ignorieren. Drücken Sie **Search** (die Schaltfläche rechts neben den Feldern, auf dem Telefon darunter). Der Fortschrittsbalken zeigt, wie weit die Suche ist, und **Stop** daneben bricht sie ab. Durch eine Suche wird nichts geändert.

Die Tabelle führt jeden Teil der Geschichte und jede Zusammenfassung mit einem Treffer auf, jeweils mit Typ und ID. Öffnen Sie eine Zeile, um die Treffer darin zu sehen: den Text rund um den Treffer, wie er ist und wie er nach der Ersetzung sein wird. Ein Treffer oder eine Ersetzung, die zu lang zum Anzeigen ist, erscheint als *[searched text]* oder *[replace text]*.

![Die Treffer einer Suche, der erste Teil geöffnet](../../images/search-replace-found.png)

Ein Druck auf **Enter** im Feld **Search for** oder **Replace with** bewirkt dasselbe wie **Search**.

Wenn die Suche abgeschlossen ist, sind die Felder und Optionen gesperrt und die Schaltfläche **Replace** ist aktiviert. **Search again** verwirft das Gefundene und entsperrt das Fenster, sodass Sie die Suche ändern können. **Replace** ändert die Geschichte: Das Fenster ist vollständig eingefroren (selbst **Stop** funktioniert nicht), bis der Vorgang abgeschlossen ist, und danach ist es wieder leer. Ersetzte Teile werden als bearbeitet markiert, so als hätten Sie sie selbst bearbeitet.

Eine Ersetzung in dem Text, den eine [Zusammenfassung](summaries.md#when-summaries-become-outdated) beschreibt, würde die Zusammenfassung veralten lassen. Ist **Revalidate all summaries** eingeschaltet, berechnet Marginalia den Prüfwert jeder Zusammenfassung des Buchs neu (auch den der Zusammenfassungen aller Zweige, derjenigen, die von der Ersetzung nicht berührt wurden, und derjenigen, die schon vorher veraltet waren), sodass danach alle gültig sind. Dadurch wird auch eine veraltete Zusammenfassung gültig, ohne dass ihr Text angesehen wird. Nutzen Sie die Option also dann, wenn Sie wissen, dass die Zusammenfassungen noch das Richtige aussagen.

Ist die Option ausgeschaltet, werden nur die Zusammenfassungen auf den neuesten Stand gebracht, die von der Suche erfasst werden. Die nicht erfassten (Zusammenfassungen von Zweigen, die nicht durchsucht werden und ihre früheren Teile mit dem aktiven Zweig gemeinsam haben, oder alle, wenn Zusammenfassungen nicht durchsucht werden) veralten. Gibt es solche Zusammenfassungen, teilt Marginalia Ihnen mit, wie viele es sind, und fragt, ob fortgefahren werden soll. Eine Zusammenfassung, die bereits veraltet war, bleibt es.

![Die Warnung zu Zusammenfassungen, die veralten würden](../../images/search-replace-warning.png)

In der [Telefonansicht](../phone.md) stehen die Felder und Schaltflächen desselben Fensters untereinander, und die Tabelle hat eine Spalte, die Typ und ID zeigt und darunter den Treffer und die Ersetzung.

Die [Übersicht der Zusammenfassungen](summaries.md#search-and-replace-in-the-summaries) hat dasselbe Fenster nur für die Zusammenfassungen.

Dasselbe Suchen und Ersetzen lässt sich mit `/search-replace-parts` von der [Befehlszeile](../commands/index.md#commands-that-come-with-marginalia) aus ausführen; vor dem Ersetzen wird nachgefragt.

<a id="importing-into-the-book"></a>

## In das Buch importieren

Das Einstellungsmenü (⚙) enthält **Import** (unter **Import & export**). Es ist das Fenster des Tabs Books, das aus einer Datei ein neues Buch erstellt (siehe [Bücher verwalten](managing-books.md#creating-a-book)), hier für das Buch, in dem Sie sich befinden: Die Teile werden stattdessen **zur Geschichte hinzugefügt**. Als **Source** stehen zur Wahl: das Zip-Archiv mit `.md`-Dateien, ein Dokument (Word, LibreOffice, RTF, Markdown, reiner Text, EPUB), das Zip eines Obsidian-Vaults oder das Zip eines Scrivener-Projekts. Jede hat denselben Text und dieselben Optionen wie dort (die Wörter pro Teil und die Überschriftenebene der Kapitel), und eine Zeile gibt an, was der Import erzeugen wird. Die Chats von SillyTavern und LM Studio werden nicht angeboten: Sie sind ein Baum aus Zweigen, für den mitten in einer Geschichte kein Platz ist.

**Put the parts** legt fest, wohin die Teile kommen:

- **At the end of the story**: nach dem letzten Teil des aktiven Zweigs (als erster Teil eines leeren Buchs).
- **Before a part** oder **After a part**: Wählen Sie den Teil aus der Liste (die Nummern sind die Positionen im aktiven Zweig, mit dem Anfang des Textes). Die neuen Teile werden zwischen zwei Teile gesetzt: Alles, was auf diese Stelle folgte, mit all seinen Zweigen, folgt nun auf die neuen Teile, und kein Teil wird geändert oder neu erzeugt. Das Ende der Geschichte bleibt, wo es war (die Geschichte ist um entsprechend viele Teile länger). Die Zusammenfassungen, die diese Stelle abdecken, sind veraltet, da sie die Geschichte ohne die neuen Teile beschreiben: Das Fenster der [Zusammenfassungen](summaries.md) zeigt sie an und erstellt sie neu.

![Das Importfenster eines Buchs](../images/book-import-into.png)

Die Teile eines Archivs sind die Dateien in der Reihenfolge ihrer Namen, wobei Zahlen innerhalb der Namen als Zahlen verglichen werden (`2.md` vor `10.md`), auch in Ordnern des Archivs. Ordner, versteckte Dateien (`.name`), der Ordner `__MACOSX` und Dateien, die nicht `.md` sind, werden übersprungen. Die Datei ist unverändert der Text des Teils; sie wird nicht an das Modell geschickt und nicht geändert. Alle Teile zählen als von Ihnen geschrieben.

Der Import zeigt einen Fortschrittsbalken mit der Anzahl der erledigten Teile. **Stop** beendet ihn nach dem Teil, der gerade gespeichert wird: Die bereits hinzugefügten Teile bleiben in der Geschichte (der Import wird nicht rückgängig gemacht), und eine Meldung gibt an, wie viele importiert wurden.

<a id="after-an-import"></a>

### Nach einem Import

Wenn die Teile im Buch sind, bietet ein Fenster **Import finished** die zwei Dinge an, die das Weiterschreiben an einer langen Geschichte erleichtern (ein Buch, das gerade als neues importiert wurde, wird zuerst geöffnet, und das Fenster liegt davor). Beide finden sich auch im Einstellungsmenü (⚙, **Analysis**), sodass sie später oder erneut ausgeführt werden können:

- **Create summaries...** schreibt die Zusammenfassungen des Importierten, siehe [Zusammenfassungen erstellen](summaries.md#create-summaries). Tun Sie das zuerst: Ein Agent sperrt das Buch, während er arbeitet.
- **Take lore notes with an agent...** startet einen [Agenten](../agents.md), der die Geschichte liest und die Figuren, Orte, Dinge und Begriffe, die er findet, als Einträge in das Lorebook des Buchs schreibt, siehe [Lore-Notizen](../agents.md#lore-notes-of-an-imported-book).

**Not now** schließt das Fenster und tut keines von beidem.

![Das Fenster nach einem Import](../../images/import-finished.png)

Derselbe Import in ein Lorebook ist unter [Import und Export](../lorebooks/import-export.md#importing-an-archive-of-text-files) beschrieben.

<a id="exporting-the-story"></a>

## Die Geschichte exportieren

Das Einstellungsmenü (⚙) enthält auch **Export story**, womit sich der aktive Zweig als Text-, Markdown-, HTML-, Word-, PDF- oder EPUB-Datei speichern lässt. Siehe [Ein Buch exportieren](export.md).

<a id="what-the-model-gets"></a>

## Was das Modell erhält

Für jeden neuen Teil sendet Marginalia:

1. Das **Master-Template** als Systemnachricht: Rolle, Einträge des [Lorebooks](../lorebooks/index.md), Erzählperspektive, Zeitform, Stil und [Zusammenfassungen](summaries.md). Der Jailbreak-Prompt des [Inferenzanbieters](../inference-providers.md#general-settings) steht, falls aktiviert, an erster Stelle.
2. Die vorherigen Teile des aktiven Zweigs als frühere Antworten des Modells selbst – so viele, wie in das [Kontextlimit](../protocols.md#limits) passen, die neuesten zuerst. Ältere Teile, die nicht hineinpassen, werden weggelassen (es sei denn, eine [Zusammenfassung](summaries.md) deckt sie ab).
3. Den **User-Prompt** mit den Anweisungen für den neuen Teil.

*Show Prompt* bei einem beliebigen Teil zeigt genau, was gesendet wurde. Zu den Vorlagen siehe [Prompts des Buchs](prompts.md).
