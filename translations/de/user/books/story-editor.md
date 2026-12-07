---
label: Story-Editor
order: 90
---

# Story-Editor

Im Tab **Story** eines Buches schreibst du. Er zeigt die Teile des [aktiven Zweigs](branches-and-story-tree.md)
vom Anfang bis zum Ende.

![Der Story-Editor](../../images/hero-story-editor.png)

Diese Seite beschreibt das Layout auf dem Desktop. Auf dem Smartphone ist die Geschichte eine einzige Spalte, und die Gliederung steckt in einer ausklappbaren Seitenleiste, siehe
[Marginalia auf dem Smartphone verwenden](../phone.md#the-story).

| Bereich | |
|---|---|
| **Outline** (links) | Ein Eintrag pro Teil, `#1`, `#2`... mit der Datenbank-ID des Teils. Klicke auf einen Eintrag, um zu dem Teil zu scrollen (ist er noch nicht geladen, werden zuerst die Teile davor geladen). Die Kopfzeile zeigt, wie viele Teile der Zweig hat. Ein Teil mit einer [Zusammenfassung](summaries.md) hat hinter seinem Eintrag ein kleines Dokumentsymbol. Die Erweiterung [Chapter Marker](../extensions/chapter-marker.md) zeigt hier Kapitelüberschriften an. |
| **Lorebook** (links, neben der Outline) | Ein Blick in die Lore des Buches, mit einem Suchfeld und der Möglichkeit, den Text eines Eintrags schnell zu bearbeiten, siehe [Der Lorebook-Tab](#the-lorebook-tab). |
| **Annotations** (links, neben der Outline) | Die [Notizen](annotations.md) zu Textstellen der Geschichte, für das ganze Buch. |
| **Planner** (links, neben der Outline) | Die Szenen, die du schreiben möchtest, als Liste, die du selbst füllst, siehe [Der Planner-Tab](#the-planner-tab). |
| **Story** (Mitte) | Der Text jedes Teils, rechts davon sein Menü (☰) und seine Metadaten, und darunter die untere Leiste. |
| **Untere Leiste** | Links die Schaltfläche **Summaries** (Listensymbol) und das Einstellungsmenü (⚙), dann die Befehlszeile und rechts die Schaltfläche **+**. |

So sieht ein neues Buch aus. All das sind Tabs, die du nach Belieben anordnen kannst, auch die Geschichte selbst, siehe
[Die Tabs anordnen](#arranging-the-tabs). Die Trennlinie zwischen Seitenleiste und Geschichte lässt sich ziehen. Marginalia
merkt sich, wo du sie gelassen hast (die Position wird mit dem Buch gespeichert), und stellt sie wieder her, wenn du das Buch erneut öffnest.

Die Geschichte öffnet sich immer ganz unten, beim neuesten Teil. Ein langes Buch wird nicht auf einmal dargestellt: Nur die letzten Teile werden
geladen, und die früheren kommen oben hinzu, während du nach oben scrollst, ohne dass sich der Teil verschiebt, den du gerade liest. Die Teile am
anderen Ende werden wieder entfernt, sodass nie mehr geladen bleiben, als in der Einstellung **Parts loaded at once in the story** deines
[Kontos](../account.md) festgelegt ist (bleibt sie leer, werden alle geladen). Wenn du schneller scrollst, als die Teile eintreffen, zeigt dir eine Markierung *Loading
earlier parts* (oder *later parts*) am Rand, dass noch mehr folgt. Ein Klick auf einen Teil in der Gliederung oder ein Treffer
der Suche lädt die Teile in dessen Umgebung, und wenn du einen neuen Teil beginnst, kommst du zurück ans Ende der Geschichte.

<a id="searching-the-story"></a>

### Die Geschichte durchsuchen

Über der Gliederung gibt es ein Suchfeld für den Text des **Zweigs, auf dem du dich befindest** (die Suche im Story-Baum
durchsucht alle Zweige). Weil ein langes Buch nicht auf einmal geladen wird, kann die Suche des Browsers (Ctrl+F) keinen
Text in Teilen finden, die nicht geladen sind; diese Suche kann es.

- Gib ein, was du suchst; die Suche startet, sobald du aufhörst zu tippen. Mehrere Wörter müssen alle im selben Teil stehen, eine Wortfolge
  setzt du in doppelte Anführungszeichen (`"old key"`), und `*` steht für beliebige Zeichen (`light*house`). Groß- und Kleinschreibung spielen keine Rolle.
- Jede Stelle, an der ein Wort steht, ist ein Treffer, und die Treffer werden durch den ganzen Zweig hindurch nummeriert. Unter dem Feld siehst du
  *Match 3 of 27, in part #5* und einen Balken, der zeigt, wie weit du bist. Die Geschichte scrollt zum Treffer und lädt die Teile in seiner Umgebung,
  falls sie noch nicht geladen sind.
- Die Schaltflächen **nach oben** und **nach unten** springen zum vorherigen und zum nächsten Treffer (nach dem letzten geht es wieder beim ersten weiter).
  **Enter** im Feld bewirkt dasselbe wie die Schaltfläche nach unten, **Shift+Enter** dasselbe wie die Schaltfläche nach oben.
- Alle Treffer in den geladenen Teilen werden im Text hervorgehoben, der aktuelle Treffer in einer kräftigeren Farbe. Leere das
  Feld, um die Hervorhebung zu entfernen.

Auf dem Smartphone befindet sich die Suche in der Seitenleiste mit der Gliederung; die Leiste schließt sich, wenn sie einen Treffer anzeigt. Öffne sie erneut, um zum nächsten zu gelangen.

<a id="the-lorebook-tab"></a>

### Der Lorebook-Tab

Der Tab **Lorebook** in der Seitenleiste zeigt die Lore aus dem Lorebook des Buches, ohne dass du die Geschichte verlassen musst. So brauchst du nicht
den Tab zu wechseln, um nachzusehen, was in einem Eintrag steht, oder um darin ein Wort zu korrigieren. Er wird jedes Mal neu eingelesen, wenn du zum Tab *Story* zurückkehrst, sodass
Änderungen, die du im Tab *Lorebook* des Buches vorgenommen hast, sofort sichtbar sind.

- Das **Suchfeld** oben zeigt nur die Einträge, bei denen der Text im Namen, im Inhalt, in der Notiz oder im Filter vorkommt (Groß- und Kleinschreibung spielen keine Rolle).
- Der **Stift** eines Eintrags öffnet ein kleines Fenster mit seinem Namen, der Angabe, ob er verwendet wird, dem Filter und der Art, wie danach gesucht wird, dem Inhalt
  und der Notiz; **Save** speichert diese Angaben (die Tags, die Reihenfolge und die Aktivierungseinstellungen änderst du im Tab *Lorebook* des Buches). Solange
  ein Agent am Lorebook arbeitet, lässt sich nichts ändern.
- Die **Schaltfläche zum Vergrößern** (⤢) öffnet den [Lorebook-Editor im Vollbild](../lorebooks/lorebooks.md#editing-in-full-screen) (nur auf dem Desktop): die neben
  dem Suchfeld beim Lorebook, die eines Eintrags bei diesem Eintrag, die eines Unter-Lorebooks (mit *Include sub lorebooks*) bei
  diesem Lorebook. Der Tab wird neu geladen, wenn du den Editor schließt.

- Jeder Eintrag ist eine Zeile mit seinem Namen und dem Stift; der Pfeil klappt ihn auf und zeigt seinen **Inhalt** (als Markdown dargestellt) und den **Text, der ihn aktiviert** (den
  *Filtering Text/Pattern*, mit einem Hinweis, wenn es sich um einen regulären Ausdruck handelt).
- **Include sub lorebooks** zeigt das Lorebook und jedes seiner Unter-Lorebooks (und deren Unter-Lorebooks, egal wie tief) als eigene Zeilen, mit ihren Einträgen
  darunter; klicke auf den Pfeil eines Lorebooks, um seine Einträge auszublenden. Ohne diese Option werden nur die Einträge des Lorebooks des Buches aufgelistet.
- Einträge und Lorebooks, die ausgeschaltet sind (sie werden für die Geschichte nicht verwendet), werden abgeblendet dargestellt.
- Bei einem Buch ohne Lorebook erscheint stattdessen ein Hinweis.

![Der Lorebook-Tab mit zwei aufgeklappten Einträgen](../../images/story-lorebook-tab.png)

Wie jeden Tab des Editors kannst du ihn in ein eigenes Panel herausziehen, siehe unten.
<a id="the-planner-tab"></a>

### Der Tab „Planner“

Der Tab **Planner** ist eine Liste der Szenen, die deine Geschichte durchlaufen soll, in der Reihenfolge, in der du sie haben willst. Jede Szene besteht aus den Angaben für den Zug, der sie schreibt: einem **Titel** für die Liste, dem **Schauplatz der Szene**, der **POV-Figur**, den **anwesenden Figuren** und den **Anweisungen**, also denselben vier Feldern wie im Formular für einen neuen Zug.

![Der Tab „Planner“ mit vier Szenen, die erste davon geschrieben](../../images/planner-tab.png)

- **Add scene** öffnet ein Formular für eine neue Szene; sie kommt ans Ende der Liste. Mit dem Stift bearbeitest du eine Szene, mit den Pfeilen verschiebst du sie nach oben oder unten, mit dem Papierkorb löschst du sie.
- Das **+** in der Zeile einer Szene **fügt eine neue Szene** direkt darunter ein, zwischen dieser Szene und der nächsten.
- Die Schaltfläche zum Zusammenführen **führt eine Szene mit der nächsten zusammen**: Es öffnet sich ein Formular, in dem die Angaben beider Szenen schon vereint sind (die beiden Titel, die Schauplätze und die Anweisungen untereinander, die anwesenden Figuren beider, die POV-Figur der ersten; hat die zweite Szene eine andere, nennt das Formular sie). Ändere, was nicht passt, und drücke **Merge** (oder <kbd>Ctrl/Cmd+Enter</kbd>): Aus den beiden Szenen wird eine, an der Stelle der ersten. Sie gilt nur dann als erledigt, wenn es beide waren.
- **Import from the branch** legt für jeden Teil des Zweigs, auf dem sich das Buch befindet (vom ersten bis zum neuesten Teil), der Angaben zum Zug hat, eine Szene an: mit seinem Schauplatz, seiner POV-Figur, seinen anwesenden Figuren und seinen Anweisungen, wobei die erste Zeile der Anweisungen zum Titel wird. Teile ohne Angaben zum Zug werden ausgelassen, und die Szenen kommen hinter die schon vorhandenen, als nicht erledigt. Nutze das, um die Überarbeitung einer bereits geschriebenen Geschichte zu planen: Importiere, führe die Züge zusammen, die zusammengehören, füge ein, was fehlt, und schreibe die Szenen dann auf einem neuen Zweig oder in einer Kopie des Buchs.
- Das Kästchen vor einer Szene zeigt an, dass sie **erledigt** (geschrieben) ist: Der Titel wird durchgestrichen und die Szene abgeblendet. Nichts prüft das für dich, hake die Szene ab, wenn du sie geschrieben hast. Die Zeile über der Liste zählt, wie viele erledigt sind.
- **Klicke auf eine Szene**, um ihre Angaben in das **Formular für den neuen Zug** zu übernehmen (das Formular öffnet sich und enthält Schauplatz, POV, anwesende Figuren und Anweisungen der Szene; was vorher darin stand, wird ersetzt), und drücke **Generate**, wenn du damit zufrieden bist. Auf dem Smartphone schließt sich zuerst die ausklappbare Seitenleiste.
- **Write automatically** schreibt die nächsten nicht erledigten Szenen nacheinander in ihrer Reihenfolge, ohne dass du etwas anklicken musst. Wähle, wie viele es sein sollen (standardmäßig alle). Jede Szene durchläuft den gesamten Zyklus eines Teils, den du generierst: Der Teil wird aus den Angaben der Szene generiert, dann läuft ab, [was auf einen generierten Teil folgt](#what-follows-a-generated-part) (die automatische Annotation und Neufassung, die Übersetzer, die Tracker, die Audioausgabe, je nachdem, was das Buch eingerichtet hat), die Szene wird als erledigt abgehakt, und die nächste beginnt.
  - **Summarize while writing** (standardmäßig eingeschaltet) verhindert, dass die älteren Szenen aus dem Prompt herausfallen: Wenn nach einer Szene die Teile ohne [Zusammenfassung](summaries.md) zusammen mehr ergeben als **Summarize when the text without a summary is over**, werden sie zusammengefasst, wobei aber mindestens **Keep the newest text without a summary** unverändert bleibt. Die Zusammenfassungen enden immer am Ende eines Teils. Alte Zusammenfassungen zu [Meta-Zusammenfassungen](summaries.md#meta-summaries) zu vereinen, bleibt weiterhin dir überlassen.
  - **Pause** an seinem Eintrag im [Panel der Läufe](#the-panel-of-the-runs) lässt die laufende Arbeit zu Ende gehen (die Szene oder den Schritt nach ihrem Teil) und hält dann vor dem nächsten Schritt oder der nächsten Szene an; **Resume** macht weiter. Angehalten wird auch, was auf den Teil der Szene folgt: Pausiere, während eine Szene geschrieben wird, um sie vor ihrer Annotation anzusehen, oder während der Annotation, um die Notizen vor der Neufassung zu korrigieren. Ein **Resume** an einem der beiden Einträge lässt beide weiterlaufen.
  - Der Lauf startet nicht, solange ein Schritt nach einem Teil auf dich warten würde: die automatische Annotation, die nachfragt, bevor sie ihre Notizen hinzufügt, oder eine Neufassung, die nachfragt, bevor sie übernommen wird. Stelle das Buch zuerst so ein, dass es sie ohne Nachfrage übernimmt (oder schalte sie aus); die Meldung nennt die betreffenden Schritte.
  - Der Lauf ist ein einziger Eintrag im [Panel der Läufe](#the-panel-of-the-runs), *Planned scene 2 of 5: …*, und sein **Stop** bricht ihn an der aktuellen Stelle ab: Die bisher geschriebenen Szenen bleiben abgehakt, die gerade bearbeitete Szene wird nicht abgehakt (ihr Teil bleibt in der Geschichte). Auch das Schließen der Seite bricht ihn ab, ebenso ein Schritt, der fehlschlägt; eine Meldung sagt, wie viele Szenen geschrieben wurden.

  ![Write automatically: wie viele Szenen, und die Zusammenfassungen unterwegs](../../images/planner-write-automatically.png)
- Die Szenen werden mit dem Buch gespeichert und sind daher auch in seinen Backups und Kopien enthalten. Auch ein Modell kann Szenen hinzufügen: Der [Plot-Assistent](../extensions/arc-outline.md#developing-the-plot-in-a-conversation) der Erweiterung Arc Outline und ein [Agent](../agents.md) können den Planner mit [Befehlen](../commands/index.md#the-planner) lesen und ändern; die Liste zeigt sofort, was sie hinzugefügt haben.

![Das Formular für eine neue Szene](../../images/planner-scene-dialog.png)

![Ein Klick auf eine Szene füllt das Formular für den neuen Zug mit ihren Angaben](../../images/planner-new-turn.png)

Wie jeden Tab des Editors kannst du auch diesen in ein eigenes Panel herausziehen, siehe unten.

<a id="arranging-the-tabs"></a>

### Die Tabs anordnen

Der Editor besteht aus mehreren Tabs: der **Story** selbst (den Teilen und der unteren Leiste darunter), der **Outline**, dem **Lorebook** und den Tabs, die [Erweiterungen](../extensions/index.md) hinzufügen (Characters, Arcs, Side Query...). Ziehe einen Tab an seiner Kopfzeile, um die Anordnung zu ändern (nur am Desktop, das Smartphone behält eine Spalte mit der Outline in einer ausklappbaren Seitenleiste). Ein neues Buch hat die Outline und das Lorebook in einem Panel links und die Story in einer eigenen Spalte rechts; du kannst die Geschichte überall platzieren, zum Beispiel in der Mitte mit der Outline auf der einen und der Lore auf der anderen Seite, oder über der Outline:

- Lege einen Tab auf einem der gestrichelten Streifen ab, die über, zwischen und unter den Panels einer Spalte erscheinen, um ihn als eigenes Panel in dieser Spalte **abzulösen**; die Panels einer Spalte werden untereinander gestapelt.
- Lege ihn auf einem der hohen Streifen links, rechts oder zwischen den Spalten ab, um ihn **zur Seite abzulösen**: Er bekommt eine eigene Spalte neben den anderen. Verbreitere den Editor mit den Trennlinien, um Platz für weitere Spalten zu schaffen.

Die Panels und Spalten sind durch Trennbalken voneinander getrennt: Ziehe sie, um jedem Panel den Platz zu geben, den du brauchst. Die Größen werden zusammen mit der Anordnung gespeichert.

![Die Seitenleiste mit Characters in einer eigenen Spalte und Side Query darunter](../../images/story-editor-tabs.png)

- Lege ihn auf der Tab-Leiste oder auf der Fläche eines anderen Panels ab, um ihn diesem Panel **anzuschließen** (auf einem Tab abgelegt, kommt er vor diesen Tab, auf der Fläche abgelegt, ans Ende). Ein Panel, das seinen letzten Tab verliert, verschwindet, ebenso eine Spalte ohne Panels.

Die Anordnung und die Größen werden mit dem Buch gespeichert, sodass alles beim nächsten Öffnen und in jedem Browser gleich aussieht, und das gilt auch für den Tab, den jedes Panel gerade anzeigt. Ein Tab einer Erweiterung, die nicht geladen ist, behält seinen Platz, bis die Erweiterung wieder da ist.

Die Geschichte ist immer irgendwo: Ihr Tab lässt sich nicht schließen, und ein Tab, der sich ein Panel mit anderen Tabs teilt, ist verborgen, solange ein anderer ausgewählt ist. Alles, was einen Teil anzeigt, holt die Geschichte zurück: Ein Klick auf einen Eintrag der Outline oder auf einen Treffer der Suche, die Wahl eines Zweigs im [Story-Baum](branches-and-story-tree.md) und der Start einer Generierung wählen zuerst den Tab **Story** aus. Während eine Generierung ihren Prompt vorbereitet (meist ein paar Sekunden), sind die anderen Tabs deaktiviert; sobald das Modell schreibt, kannst du sie wieder benutzen, siehe [unten](#while-a-part-is-generated).
<a id="minimizing-tabs"></a>

### Tabs minimieren

Jeder Tab außer der Geschichte hat neben seinem Namen eine kleine Schaltfläche **⌄** (Winkelpfeil). Sie **minimiert** den Tab: Der Tab verlässt seinen Bereich (ein Bereich, dessen Tabs alle minimiert sind, verschwindet vorübergehend), und in einer Leiste am Rand des Editors erscheint ein rundes Symbol dafür, ein farbiger Kreis mit einer Zeichnung (eine Liste für die Gliederung, ein Buch für das Lorebook, eine Sprechblase für die Anmerkungen, eine Lupe für Side Query und so weiter; ein Tab einer Erweiterung ohne eigene Zeichnung bekommt ein oder zwei Buchstaben). Fahren Sie mit der Maus über das Symbol, um zu sehen, welcher Tab es ist. Nichts wird geschlossen, der Tab behält, was er angezeigt hat. Klicken Sie auf das Symbol, und der Tab kehrt in den Bereich und an die Stelle zwischen den Tabs zurück, an der er war, und wird angezeigt.

Die Leiste ist da, solange irgendein Tab minimiert ist. Die Schaltfläche an ihrem oberen Ende (die kreisenden Pfeile) schickt die Leiste im Uhrzeigersinn an die nächste Seite des Editors: links, oben, rechts, unten. Die Geschichte lässt sich nicht minimieren, sodass immer etwas auf dem Bildschirm zu sehen ist.

![Minimierte Tabs in der Leiste am Rand des Editors](../../images/story-minimized-tabs.png)

Die Symbole stehen in der alphabetischen Reihenfolge der Tabnamen, bis Sie diese ändern: Ziehen Sie ein Symbol auf ein anderes, und es nimmt dessen Platz ein. Welche Tabs minimiert sind, wo sich die Leiste befindet und die Reihenfolge der Symbole werden zusammen mit der Anordnung und den Größen mit dem Buch gespeichert.

<a id="maximizing-a-tab"></a>

### Einen Tab maximieren

**Doppelklicken** Sie auf den Namen eines Tabs, und er füllt allein den gesamten Editor aus: Die anderen Tabs, die anderen Bereiche und die Leiste der minimierten Tabs werden vorübergehend ausgeblendet. Doppelklicken Sie erneut darauf, und alles kehrt so zurück, wie es war, mit denselben Bereichen, Größen und angezeigten Tabs. Auch das Öffnen eines anderen Tabs (über das Menü oder mit einem Tastaturkürzel) bringt alles zurück. Das Maximieren wird nicht mit dem Buch gespeichert: Ein erneut geöffnetes Buch zeigt alle seine Bereiche.

<a id="the-default-arrangement"></a>

### Die Standardanordnung

Ein neues Buch öffnet sich mit der üblichen Anordnung (Gliederung, Lorebook und Anmerkungen links, die Geschichte rechts). Um Ihre eigene Anordnung zum Standard zu machen, richten Sie die Tabs so ein, wie Sie sie mögen (Bereiche, Größen, minimierte Tabs, die Seite der Leiste), und wählen Sie im Einstellungsmenü (⚙) der Geschichte **Save layout as my default**. Jedes Buch, das keine eigene Anordnung hat (ein Buch, das Sie nicht umgeräumt haben), öffnet sich dann damit; ein Buch, das Sie angeordnet haben, behält seine Anordnung. Der Standard wird in Ihren Benutzereinstellungen gespeichert.

Um zur Standardanordnung zurückzukehren, wählen Sie im Einstellungsmenü (⚙) der Geschichte **Restore default layout** und bestätigen Sie. Das ist die Anordnung, die Sie gespeichert haben, oder die übliche, wenn Sie keine gespeichert haben. Dabei werden nur die Tabs zurückverschoben (und die Größen sowie die Minimierungen vergessen): Ihre Texte, der Tab, den jeder Bereich anzeigt, und die Tabs von Erweiterungen bleiben erhalten, Letztere im ersten Bereich.

<a id="writing-the-next-part"></a>

## Den nächsten Teil schreiben

1. Klicken Sie unten rechts auf **+**. Der Bereich *New Turn Instructions* öffnet sich.
2. Füllen Sie die Felder aus. Alle sind optional, aber das Modell braucht zumindest etwas Orientierung:

   | Feld | |
   |---|---|
   | **Scene Setting** | Wo und wann der Teil spielt, z. B. *Der Leuchtturm, eine stürmische Nacht im Spätherbst*. |
   | **POV Character** | Aus wessen Perspektive der Teil geschrieben wird. |
   | **Present Characters** | Wer in der Szene ist und in welchem Zustand. |
   | **Instructions** | Was in diesem Teil geschehen soll. |

   *Scene Setting*, *POV Character* und *Present Characters* werden aus dem letzten Teil übernommen, sodass Sie nur ändern, was anders ist. *Instructions* ist jedes Mal zunächst leer.
3. Klicken Sie auf **Generate**.

![Der Bereich New Turn Instructions](../../images/new-turn-instructions.png)

Der neue Teil erscheint am Ende und füllt sich, während das Modell ihn schreibt. Bei [Reasoning-Modellen](../inference-providers.md#reasoning-models) erscheinen zuerst die Überlegungen unter **View Reasoning**.

Während ein Teil generiert wird, verwandelt sich die Schaltfläche **+** in eine rote Schaltfläche **Stop**. Beim Stoppen bleibt der bis dahin geschriebene Text als Teil erhalten.

<a id="while-a-part-is-generated"></a>

### Während ein Teil generiert wird

In den ersten Sekunden, während der Prompt aus dem Buch zusammengestellt wird, wartet das gesamte Buchfenster. Sobald das Modell zu schreiben beginnt, sind nur noch der neue Teil und die Teile davor gesperrt:

- **Der neue Teil** kann nicht angefasst werden, bis er fertig ist: kein Bearbeiten, kein Menü.
- **Die Teile davor** bleiben, wo sie sind: Sie können sie bearbeiten, mit Anmerkungen versehen und überarbeiten, aber nicht löschen, zusammenführen oder verzweigen, und die Geschichte bleibt auf ihrem Zweig (kein Swipe, kein Wechsel des Zweigs). Eine Änderung an einem früheren Teil oder an der Lore erreicht den gerade entstehenden Teil nicht: Sein Prompt wurde bereits zusammengestellt. Sie gilt für alles, was danach kommt.
- **Alles andere ist frei**: die Lore, die Einstellungen und der Prompt des Buchs, die Tabs der linken Leiste (Side Query, Arc Outline, Notizen ...), die Befehlsleiste. Eine Anfrage an das Modell wartet auf eine freie Verbindung zum Modell, falls die Generierung die einzige belegt.
- **Warten müssen**: ein zweiter Zug, Suchen und Ersetzen, ein Import in das Buch und das Massenlöschen. Auch die Tabs für den Baum und die Sicherungen warten.

Was das Fenster ausgraut, wird auch abgelehnt, wenn ein Befehl, ein Agent oder eine Erweiterung danach fragt: Marginalia nennt, was im Weg ist (*This is in use: …*).

**Das Verlassen des Buchs stoppt die Generierung.** Die Schaltfläche zum Verlassen fragt vorher nach; *Yes* entspricht **Stop**: Was angekommen ist, bleibt erhalten. Das Schließen des Browser-Tabs bewirkt dasselbe, und der Browser fragt nach, bevor der Tab geschlossen oder neu geladen wird, während ein Teil generiert wird. Ein kurzer Netzwerkausfall oder ein für eine Minute zugeklappter Laptop gilt nicht als Verlassen: Die Seite meldet sich zurück und zeigt, was inzwischen angekommen ist.

Wenn das Modell einen Fehler zurückgibt (Server nicht erreichbar, falscher API-Schlüssel, Kontext zu lang ...), wird der Fehler angezeigt. Ist noch kein Text angekommen, bleibt die Geschichte, wie sie war: Ein neuer Teil oder Swipe wird entfernt, und ein neu generierter Teil bekommt seinen vorherigen Text zurück. Text, der schon vor dem Fehler angekommen ist, bleibt erhalten, wie bei **Stop**. Beheben Sie das Problem und generieren Sie erneut.

Wie die Felder in den Prompt gelangen, legt der [User Prompt](prompts.md#user-prompt) des Buchs fest. Mit dem Standard-User-Prompt erhält das Modell sie als *Current Location & Time*, *Point of View Character*, *Characters Currently Present / State* und *Plot Specifications for the Next Part*.

!!!
Der Text wird in Markdown geschrieben: `*italics*`, `**bold**`, `# Heading` und so weiter werden formatiert angezeigt. Ein Teil mit einer `#`-Überschrift ist für die Erweiterung [Chapter Marker](../extensions/chapter-marker.md) ein Kapitel.
!!!

<a id="drafting-the-instructions"></a>

### Die Anweisungen entwerfen lassen

Sie wissen nicht, was als Nächstes passieren soll? Mit **Draft Instructions** unter dem Feld *Instructions* des Bereichs schreibt das Modell die Anweisungen an Ihrer Stelle, so wie Sie es tun würden. Es öffnet sich ein Fenster mit:

| | |
|---|---|
| **Guidance** | Worum es im Teil gehen soll: eine grobe Idee, eine Richtung („sie stellt ihn wegen des Briefs zur Rede“) oder gar nichts, dann führt das Modell die Geschichte dorthin weiter, wohin sie führt. Zu Beginn steht hier, was Sie bereits in *Instructions* eingegeben haben. |
| **Plan of the Story** | Nur, wenn etwas einen Plan liefert. Das tut die [Arc Outline](../extensions/arc-outline.md#drafting-the-instructions-for-the-current-chapter) mit den Daten des aktuellen Kapitels. Nur lesbar; das Modell folgt ihm. |

**Draft Instructions** startet das Modell und lässt die Antwort fortlaufend in **Drafted Instructions** einfließen, wo Sie sie ändern oder löschen können, bevor Sie weitermachen; **Draft Again** versucht es noch einmal, **Stop** behält, was angekommen ist. Nichts wird geändert, bis Sie auf **Use as Instructions** klicken: Dann ersetzt der Text die *Instructions* des Bereichs (die anderen Felder bleiben unberührt), und der Bereich öffnet sich wieder, bereit für **Generate**.

Das Modell erhält die bisherige Geschichte (die ältere Handlung als [Zusammenfassungen](summaries.md), wie bei einer Generierung), Schauplatz, POV und anwesende Figuren aus dem Bereich, die Lore des letzten Teils, Ihre letzten Anweisungen als Beispiele dafür, wie Sie sie schreiben, Ihre Vorgabe und den Plan. Es sieht nicht die Lorebook-Einträge, die ein neuer Zug aktivieren würde. Die Anfrage ist der [Impersonate-Prompt](prompts.md#impersonate-prompt). Als Modell wird das des Buchs verwendet; das Entwerfen kostet Tokens wie jede Anfrage.

![Die Anweisungen für den nächsten Zug entwerfen](../../images/impersonate-dialog.png)

Dasselbe leistet der Befehl [`/impersonate`](../commands/index.md), der den Text zurückgibt. [Agenten](../agents.md) bekommen ihn nicht, sie schreiben die Geschichte mit eigenen Anweisungen.
<a id="the-settings-menu"></a>

## Das Einstellungsmenü

Das Einstellungsmenü (⚙) in der unteren Leiste fasst alles zusammen, was auf die ganze Geschichte wirkt. **Search and replace** steht ganz oben, der Rest ist in Untermenüs
(auch auf dem Smartphone, mit Ausnahme der Einträge, die es nur am Desktop gibt):

| Untermenü | Einträge |
|---|---|
| **Appearance** | **Change Styles For Text**, **Highlight Generated Text** und **Annotations in the margin** (der letzte nur am Desktop) |
| **Analysis** | **Annotate a range of parts with AI**, **Create summaries**, **Take lore notes with an agent**, **Automatic annotation**, **Phrase watch list**, **Branch Tokens**, **Lore Usage**, **Statistics** |
| **Import & export** | **Import**, **Export story** (und die Einträge von Erweiterungen, die importieren oder exportieren, etwa **Export instructions**) |
| **Cleanup** | **Clear history of the book**, **Empty trash of the history**, **Mass delete** |
| **Layout** (nur am Desktop) | **Save layout as my default**, **Restore default layout** |

Einträge, die [Erweiterungen](../extensions/index.md) mitbringen, stehen im passenden Untermenü oder am Ende des Menüs. Die Tastenkürzel der Einträge findest du unter
*Settings → Keyboard shortcuts*, wo ein Eintrag zusammen mit seinem Untermenü genannt wird (*Analysis › Statistics*). Die folgenden Abschnitte sagen, wo sich jeder Eintrag befindet.

<a id="the-part-menu"></a>

## Das Abschnittsmenü

Jeder Abschnitt hat oben rechts ein Menü (☰). **Edit**, **Discard Changes**, **Regenerate**, **Swipe**, **Redraft**, **History** und **Images** stehen direkt im
Menü, **Delete** ist der letzte Eintrag, und der Rest verteilt sich auf vier Untermenüs: **Annotations** (*Annotate part*, *Annotate with AI*), **Summary**
(*Generate summary* / *View summary*, *Delete summary*), **Inspect** (*Show Prompt*, *Compare Prompt*, *Token Usage*, *Lore Usage*) und **Branch & merge** (*Branch Story*,
*Merge into previous part*). Ein Untermenü, das für den Abschnitt nichts enthält, wird nicht angezeigt. Der Reviewer fügt nach *Summary* sein Untermenü **Review** hinzu. Die Einträge:

| Eintrag | |
|---|---|
| **Edit** | Macht aus dem Text ein bearbeitbares Feld. **Save** (derselbe Menüeintrag) speichert ihn. Auch wenn du eine Generierung startest oder den Tab verlässt, werden offene Bearbeitungen gespeichert. |
| **Discard Changes** | Nur während der Text bearbeitet wird: Schließt das Feld ohne zu speichern, der Abschnitt behält den zuletzt gespeicherten Text. Wenn du den Text geändert hast, wirst du vorher gefragt. |
| **Regenerate** | Schreibt den letzten Abschnitt neu und ersetzt dabei seinen Text. Nur beim letzten Abschnitt. |
| **Swipe** | Schreibt eine weitere Version des letzten Abschnitts und behält die alte als eigenen Zweig. Nur beim letzten Abschnitt. Siehe [Zweige & Story-Baum](branches-and-story-tree.md#trying-another-version-of-the-last-part). |
| **Redraft** | Lässt das Modell diesen Abschnitt nach deinen Anweisungen neu schreiben, bei jedem beliebigen Abschnitt, siehe [unten](#redrafting-a-part). Nicht, während der Text bearbeitet wird. |
| **History (n)** | Die [Versionen des Textes](version-history.md) des Abschnitts, mit der Anzahl der Versionen: vergleichen, eine wiederherstellen, eine benennen. Nicht, während der Text bearbeitet wird. |
| **Annotate part** | Erstellt eine [Notiz](annotations.md#making-an-annotation) zum ganzen Abschnitt. Um einzelne Wörter zu annotieren, markiere sie und klicke mit der rechten Maustaste (**Annotate selection**). |
| **Annotate with AI** | Lässt ein Modell [den Abschnitt prüfen](annotations.md#letting-a-model-annotate) und Notizen vorschlagen. Nicht, während der Text bearbeitet wird. Für mehrere Abschnitte auf einmal nutze **Annotate a range of parts with AI** im Einstellungsmenü (⚙), und für jeden neuen Abschnitt **Automatic annotation** (siehe [Annotationen](annotations.md#annotating-every-new-part-automatically)). |
| **Branch Story** | Beginnt ab diesem Abschnitt einen neuen Zweig, siehe [Zweige & Story-Baum](branches-and-story-tree.md#branching-from-an-earlier-part). |
| **Merge into previous part** | Hängt den Text dieses Abschnitts an den vorherigen Abschnitt an, siehe [unten](#merging-a-part-into-the-previous-one). Nicht beim ersten Abschnitt. |
| **Show Prompt** | Zeigt genau den Prompt, der für diesen Abschnitt an das Modell gesendet wurde, in den Tabs *YAML*, *JSON* und *Raw*. |
| **Token Usage** | Zeigt, wie der Kontext des Modells für diesen Abschnitt genutzt wurde: ein Diagramm der Bereiche des Prompts (Anweisungen des Modells, Lore, die Bilder der Lore, Zusammenfassungen, bisherige Geschichte, deine Anweisungen, für die Antwort freigehaltener Platz) und die Größe jeder an das Modell gesendeten Nachricht. Wenn ein Teil der Geschichte nicht hineingepasst hat, steht dort, wie viele Abschnitte weggelassen wurden. Abschnitte, die geschrieben wurden, bevor dies erfasst wurde, haben kein Diagramm. |
| **Lore Usage** | Listet die Einträge des [Lorebooks](../lorebooks/index.md) auf, die in den Prompt dieses Abschnitts eingeflossen sind, mit den Tokens, die jeder gekostet hat, und dem, wodurch er gefunden wurde (durch den Prompt oder durch den Inhalt eines anderen Eintrags, wenn das Lorebook tiefer sucht). Bei Abschnitten, die von Hand getippt, vor Beginn dieser Erfassung oder für ein Buch ohne Lorebook geschrieben wurden, steht, dass nichts erfasst wurde. Für das ganze Buch nutze **Lore Usage** im Einstellungsmenü (⚙), siehe [unten](#which-lore-entries-were-used). |
| **Images** | Fügt dem Abschnitt Bilder hinzu, siehe [Bilder](#images). |
| **Generate summary** / **View summary** | Fasst die Geschichte bis zu diesem Abschnitt zusammen oder zeigt die Zusammenfassung an, siehe [Zusammenfassungen](summaries.md). |
| **Delete summary** | Entfernt die Zusammenfassung dieses Abschnitts. Bei einer [Meta-Zusammenfassung](summaries.md#meta-summaries) wirst du gefragt, ob sie aufgelöst oder vollständig gelöscht werden soll. |
| **Delete** | Löscht den Abschnitt, siehe [unten](#deleting-a-part). |

*Regenerate* und *Swipe* verwenden die Angaben zum Zug des letzten Abschnitts (siehe [unten](#turn-details)). Wenn du ändern willst, was
passieren soll, bearbeite diese zuerst.

![Das Menü eines Abschnitts mit geöffnetem Untermenü Inspect](../../images/story-part-menu.png)

![Token Usage eines Abschnitts](../../images/token-usage.png)

<a id="part-metadata"></a>

## Metadaten eines Abschnitts

Neben jedem Abschnitt:

| | |
|---|---|
| **Order #n \| DB ID: m** | Die Position des Abschnitts im Zweig und seine ID in der Datenbank. |
| **Model** | Der Inferenzanbieter, der den Abschnitt geschrieben hat. |
| **Tokens: x (y)** | `x` Tokens Text im Abschnitt, `y` Tokens in dem Prompt, der ihn erzeugt hat. |
| **Words** | Wörter im Abschnitt. |
| **Turn Details** | Die Anweisungen, nach denen der Abschnitt geschrieben wurde. |

<a id="turn-details"></a>

### Angaben zum Zug

**Turn Details** öffnet *Scene Setting*, *POV Character*, *Present Characters* und *Instructions*, nach denen der Abschnitt
geschrieben wurde. Beim letzten Abschnitt kannst du sie ändern (Änderungen werden sofort gespeichert), und sie werden von *Regenerate* und
*Swipe* verwendet. Bei früheren Abschnitten sind sie schreibgeschützt.

![Angaben zum Zug eines Abschnitts](../../images/turn-details.png)

<a id="editing-the-text"></a>

## Den Text bearbeiten

Den generierten Text kannst du ändern, wie du willst. Wähle **Edit** im Abschnittsmenü, ändere den Text und wähle **Save**. Bearbeitete
Abschnitte werden so an das Modell gesendet, wie du sie bearbeitet hast.

Wenn du einen Abschnitt bearbeitest, den eine [Zusammenfassung](summaries.md) abdeckt, ist diese Zusammenfassung veraltet; Marginalia bemerkt das bei der nächsten
Generierung und verwirft sie. Damit dich das nicht überrascht, prüft **Save** zuerst den neuen Text: Würde er
Zusammenfassungen veralten lassen, zeigt ein Fenster an, wie viele es sind, und bietet **Back to editing** (nichts wird gespeichert, der Editor bleibt
mit deinem Text offen), **Save anyway** (die Zusammenfassungen sind dann veraltet) und **Save and revalidate summaries** (der Text wird
gespeichert und die Zusammenfassungen bleiben gültig, für eine Änderung, die nichts an ihrer Aussage ändert, wie ein Tippfehler) an. Diese Prüfung erfolgt bei
**Save** (über das Menü, das Tastenkürzel und die Schaltfläche im Editor); beim automatischen Speichern, etwa wenn du bei geöffnetem Editor
eine Generierung startest, wird nicht nachgefragt.

<a id="keyboard-shortcuts"></a>

## Tastenkürzel

Am Computer (das [Smartphone-Layout](../phone.md) hat keine) lässt sich der Schreibablauf mit der Tastatur steuern:

| Taste | |
|---|---|
| `+` | Öffnet das Feld *New Turn Instructions* mit dem Cursor in *Instructions*. |
| `Ctrl+Enter` | Generiert aus dem geöffneten Feld. `Esc` schließt es; die Tastatur wirkt dann wieder auf die Geschichte. |
| `Ctrl+.` | Stoppt die laufende Generierung. |
| `s` / `r` | **Swipe** / **Regenerate** für den letzten Abschnitt. |
| `e` | Öffnet den Editor des Abschnitts, der auf dem Bildschirm am besten sichtbar ist (des letzten Abschnitts, wenn keiner sichtbar ist). |
| `Ctrl+S` | Speichert den Abschnitt, der gerade bearbeitet wird (auch während der Cursor in seinem Text steht). |
| `/` | Setzt den Cursor in die Befehlsleiste (zuerst wird der Tab mit der Geschichte angezeigt). |
| `Ctrl+Shift+F` | Öffnet den Tab *Outline* und setzt den Cursor in die Suche des Zweigs (`Enter` / `Shift+Enter` springen zum nächsten / vorherigen Treffer). |
| `Ctrl+Shift+H` | Öffnet das Fenster *Search and replace* des Buchs. |
| `a` | **Annotate selection**: erstellt eine Notiz zu dem Text, der in einem Abschnitt markiert ist. |
| `Alt+PageDown` / `Alt+PageUp` | Zeigt den nächsten / vorherigen Tab an, wobei die Tabs aller Blätter in der Reihenfolge des Layouts durchlaufen werden, und dann wieder von vorn. |

Eine Taste ohne `Ctrl`, `Alt` oder `Meta` (etwa `+`, `s`, `r`, `e`, `a`, `/`) funktioniert nur, wenn kein Textfeld den Fokus hat, sodass sie
dir beim Tippen nie in die Quere kommt. Die Tastenkürzel funktionieren im Tab mit der Geschichte des geöffneten Buchs und nicht, während darüber ein anderes Fenster
geöffnet ist. Die Schaltflächen zeigen ihre Taste im Tooltip an, und das Menü des letzten Abschnitts zeigt sie hinter *Edit*, *Regenerate* und *Swipe*. Auf einem Mac funktioniert `Cmd` überall dort, wo bei einem Kürzel `Ctrl` steht (es sei denn, du hast diese `Cmd`-Taste einer anderen Aktion zugewiesen). Du kannst jede Taste unter
[Settings → Keyboard shortcuts](../account.md#keyboard-shortcuts) ändern.
<a id="deleting-a-part"></a>

## Einen Abschnitt löschen

**Delete** entfernt den Abschnitt aus der Geschichte. Die Abschnitte, die auf ihn folgten, bleiben erhalten und schließen an den Abschnitt davor an. Wenn du also einen Abschnitt mitten in der Geschichte löschst, wird er einfach herausgenommen. Löschst du den letzten Abschnitt, wird der Abschnitt davor zum neuen Ende des Zweigs.

<a id="deleting-many-parts-at-once"></a>

### Viele Abschnitte auf einmal löschen

Im Einstellungsmenü (⚙) findest du **Mass delete**. Wenn du es einschaltest, erscheint links neben jedem Abschnitt ein Kontrollkästchen und unter der Geschichte eine Leiste mit der Anzahl der angehakten Abschnitte und einer Schaltfläche **Delete**. Hake die Abschnitte an, die du loswerden willst (die Häkchen bleiben beim Scrollen erhalten, denn die Geschichte lädt immer nur einen Ausschnitt der Abschnitte). **Shift + Klick** auf ein Kontrollkästchen hakt alle Abschnitte zwischen diesem und dem zuvor angeklickten an (oder entfernt ihre Häkchen). Ein angehakter Abschnitt ist rot hinterlegt. Drücke dann **Delete**: Nach einer Bestätigung werden die Abschnitte einer nach dem anderen gelöscht, begleitet von einem Fortschrittsbalken, der sich nicht anhalten lässt. Sie werden genauso gelöscht wie ein einzelner Abschnitt: Die Abschnitte, die auf einen gelöschten Abschnitt folgten, schließen an den Abschnitt davor an, und die gelöschten Abschnitte wandern in den Papierkorb. Danach wird die Geschichte wieder angezeigt, und das Massenlöschen ist ausgeschaltet. **Cancel** in der Leiste oder die erneute Auswahl von **Mass delete** schaltet es aus, ohne etwas zu löschen. Auch der Start einer Generierung schaltet es aus. Ein angehakter Abschnitt, an dem gerade ein Fenster oder eine Übersetzung arbeitet, bleibt in der Geschichte, und Marginalia sagt dir, was ihn belegt.

![Massenlöschen mit einigen angehakten Abschnitten](../../images/story-mass-delete.png)

<a id="redrafting-a-part"></a>

## Einen Abschnitt überarbeiten

**Regenerate** und **Swipe** wirken nur auf den letzten Abschnitt und schreiben ihn von Grund auf neu. **Redraft** funktioniert bei jedem Abschnitt, auch bei einem alten mitten in der Geschichte, und behält alles bei, was du nicht ändern lassen willst. Wähle **Redraft** im Menü des Abschnitts:

1. Schreibe in **Instructions for the redraft**, was sich ändern soll: *füge mehr Dialog zwischen den beiden ein*, *mach den Kampf länger*, *streiche die Erklärung zur Karte*, *lass das Ende, wie es ist*. Bleiben die Anweisungen leer, wird der Abschnitt mit denselben Ereignissen neu geschrieben.
2. Wähle bei **Length**, ob der Abschnitt **Shorter** oder **Longer** werden soll (Standard ist **Same length**): Nach deinen Anweisungen wird dann ein Satz angefügt, der das verlangt (siehe [Redraft Shorter Prompt und Redraft Longer Prompt](prompts.md#redraft-shorter-and-longer)).
   Wähle **Redraft**. Der Text läuft nach und nach in **Redrafted text** ein; **Stop** beendet das vorzeitig. Wähle **Redraft again** für einen weiteren Versuch, auf Wunsch mit anderen Anweisungen. **Differences** zeigt Wort für Wort, was sich gegenüber dem Abschnitt geändert hat.
   Hat der Abschnitt offene [Anmerkungen](annotations.md), gibt **Deal with the open annotations of the part** (anfangs angehakt) auch diese an das Modell weiter, und **Apply** markiert sie als erledigt.
3. Der überarbeitete Text steht in einem Feld, das du noch bearbeiten kannst (mit dem Symbol in der Ecke wächst es so weit, dass der ganze Text hineinpasst), und **Differences** berücksichtigt deine Änderungen. **Apply** ersetzt den Text des Abschnitts durch ihn; **Close** verwirft ihn. Vor **Apply** ändert sich nichts im Buch.

![Das Fenster zum Überarbeiten: die Anweisungen, der neue Text und die Unterschiede](../../images/redraft-dialog.png)

Das Modell erhält die [Prompts zum Überarbeiten](prompts.md#redraft-prompt): den Abschnitt, deine Anweisungen, die Geschichte vor dem Abschnitt (die ältere Geschichte als [Zusammenfassungen](summaries.md), wo es gültige gibt, den Rest als Text, wobei der neueste Abschnitt Vorrang hat, wenn nicht alles hineinpasst), so viel von der Geschichte nach dem Abschnitt, wie hineinpasst (bis zu einem Viertel des Platzes), die Lore, die die Lorebooks diesem Abschnitt jetzt geben (sie wird für den Zug des Abschnitts neu ermittelt, sodass die Änderung eines Eintrags auch in der Überarbeitung ankommt; die Lore, mit der der Abschnitt geschrieben wurde, wird nur verwendet, wenn das Buch kein Lorebook hat), die Erzählperspektive, die Zeitform und den Stil des Buchs sowie den Schauplatz der Szene, die Perspektivfigur, die anwesenden Figuren und die Anweisungen des Zugs, aus dem der Abschnitt stammt. Die Geschichte nach dem Abschnitt ist dabei, damit der neue Text weiterhin zu ihr hinführt: Ereignisse, auf die sich die folgenden Abschnitte stützen, sollten erhalten bleiben.

Der Abschnitt behält seinen Platz, seine Zusammenfassung, seine Bilder und die Angaben dazu, wie er generiert wurde; der Text sowie seine Wörter und Tokens werden ersetzt, und der Abschnitt gilt als bearbeitet. Eine Überarbeitung anzuwenden ist eine Bearbeitung wie **Save** im Editor. [Zusammenfassungen](summaries.md), die den alten Text beschreiben, sind danach also veraltet, und Marginalia sagt dir, wie viele es sind. Eine Zusammenfassung am Abschnitt selbst gehört dazu.

Wenn eine Zusammenfassung den Abschnitt beschreibt (der Abschnitt hat selbst eine oder ein neuerer Abschnitt des Zweigs), hat das Fenster das Kontrollkästchen **Revalidate the summaries this redraft makes outdated**, das anfangs nicht angehakt ist. Hake es an, wenn die Zusammenfassungen noch stimmen (die Überarbeitung hat die Formulierungen geändert, nicht das Geschehen): **Apply** berechnet dann ihren Hash neu, und sie bleiben gültig. Lass es leer, wenn sich die Ereignisse geändert haben, und erstelle die Zusammenfassungen neu.

Das Fenster blockiert die Geschichte nicht, siehe [Neben dem Fenster arbeiten](#working-beside-the-redraft-and-annotation-windows).

<a id="working-beside-the-redraft-and-annotation-windows"></a>

### Neben den Fenstern zum Überarbeiten und Anmerken arbeiten

Am Computer stehen die Fenster **Redraft** und **Annotate with AI** rechts neben der Geschichte und lassen sie benutzbar: Du kannst die Geschichte lesen, scrollen und bearbeiten, während das Modell schreibt. Ziehe ein Fenster an seiner Titelzeile, um es zu verschieben, oder an seinem Rand, um seine Größe zu ändern. Der Pfeil (⌄) in der Titelzeile klappt ein Fenster in das [Feld der Läufe](#the-panel-of-the-runs) unten links auf der Seite ein: Das Modell arbeitet weiter, **Open** (oder ein Klick auf den Eintrag) holt das Fenster zurück, und **Stop** hält das Modell an (sobald es fertig ist, schließt **Close** das Fenster). Auf dem Smartphone verdecken die Fenster die Geschichte weiterhin, lassen sich aber auf dieselbe Weise einklappen.

![Das Fenster zum Überarbeiten neben der Geschichte, während das Modell schreibt, und der Lauf im Feld unten links](../../images/redraft-beside-story.png)

**Close und Stop sind zwei verschiedene Dinge.** Das **Stop** im Fenster selbst hält das Modell an, und das Fenster bleibt mit dem offen, was angekommen ist. **Close**, während das Modell arbeitet, hält es nicht an: Das Fenster klappt in das Feld ein, und das Modell arbeitet in seiner Warteschlange weiter; seine Antwort steht im Fenster, wenn du es wieder öffnest. Schließt du ein Fenster, dessen Modell fertig ist, oder wählst du im Feld **Close**, ist es weg; wenn du das Buch oder den Browser-Tab schließt, wird auch ein eingeklapptes Fenster angehalten. Dasselbe gilt für die anderen Fenster, die auf ein Modell warten: eine **Zusammenfassung** (sowie *Create summaries* und *Rewrite all summaries*), den [Reviewer](../extensions/reviewer.md), die Buchbeschreibung, die Generatoren für Lore und Gliederung, die Bild- und Manga-Generatoren und den Persona-Schreiber von Beta Readers. Die Fenster *Studio* und *Convert* des Hörbuchs blockieren die Seite ebenfalls nicht; sie zu schließen hat die Umwandlung noch nie angehalten.

Solange auf einem Abschnitt ein Fenster offen (oder eingeklappt) ist, zeigt der Abschnitt neben seinem Menü an, was es gerade tut (*Redrafting · The book*), und **Regenerate**, **Swipe**, **Redraft**, **Annotate with AI**, **Merge into previous** und **Delete** sind für diesen Abschnitt ausgeschaltet, damit das Fenster seinen Abschnitt nicht verliert. Den Abschnitt zu bearbeiten bleibt möglich. Wenn du das Buch schließt, werden seine Fenster geschlossen und deren Modelle angehalten. Ein Abschnitt, an dem ein [Übersetzer](../extensions/real-language-translator.md) arbeitet, zeigt auf dieselbe Weise *Translating the speech of the part...* an, und zwei Übersetzer arbeiten nie gleichzeitig an einem Abschnitt: Der zweite meldet, dass der Abschnitt gerade in Benutzung ist.

- Wenn du mit **Apply** eine Überarbeitung des ganzen Abschnitts anwendest und der Abschnitt nach dem Öffnen des Fensters geändert wurde (du hast ihn inzwischen bearbeitet), fragt Marginalia zuerst nach: **Differences** vergleicht dann den Abschnitt in seinem jetzigen Zustand mit der Überarbeitung, sodass du siehst, was das Anwenden ersetzen würde; wähle **Apply anyway** oder **Cancel**. Eine Überarbeitung, die [sich selbst anwendet](annotations.md#annotating-every-new-part-automatically), tut das nicht, wenn der Abschnitt geändert wurde: Stattdessen wartet das Fenster auf dich.
- Wenn der Abschnitt gelöscht wurde, bevor du mit **Apply** die Überarbeitung anwendest oder die Anmerkungen hinzufügst, sagt das Fenster dir das, schreibt nichts und schließt sich.
<a id="the-panel-of-the-runs"></a>

### Das Panel der Läufe

Alles, was gerade mit einem Modell an deinen Büchern arbeitet, ist auf jeder Seite unten links aufgelistet: eine Generierung, eine Überarbeitung oder eine Annotation, eine Übersetzung durch den Übersetzer [Real Language](../extensions/real-language-translator.md) oder [Conlang](../extensions/conlang-translator.md), ein Neuschreiben der Zusammenfassungen, der Knowledge Tracker beim Lesen der Geschichte, eine Umwandlung durch [Audiobook](../extensions/audiobook.md), ein Befehl der Befehlsleiste, der eine Weile dauert (*Draft instructions*, eine Zusammenfassung...: sein Fenster steht an der Seite und lässt sich wie die anderen einklappen), ein [Agent](../agents.md) bei der Arbeit. Auch die Fenster, in denen du auf eine Antwort wartest, werden aufgelistet, solange das Modell antwortet: **Impersonate**, der Hilfe-Assistent, eine schnelle Übersetzung, der Conlang-Designer, ein Chat von Side Query (und das Benennen seines Tabs), Beta Readers oder der Plot-Assistent. Das Panel listet deine Läufe von **allen deinen offenen Seiten** auf (ein anderer Tab, das Telefon), nicht nur die, die auf dieser Seite gestartet wurden. Läuft nichts, wird nichts angezeigt. Auch das Fenster des Knowledge Tracker und des State Tracker ist ein Eintrag im Panel: Schließt du es, während das Modell arbeitet, klappt es sich dort ein.

![Das geöffnete Panel der Läufe: die darin eingeklappte Überarbeitung, mit dem Ende des Modelltexts, Open und Stop](../../images/runs-panel.png)

- **Geschlossen** ist es eine kleine Leiste: der erste Lauf, wie viele weitere es gibt (*Translating the speech of the part... · 2 more*) und ein sich bewegender Balken, während ein Modell arbeitet. Klicke darauf, um die Liste zu öffnen; sie öffnet sich von selbst, wenn du ein Fenster darin einklappst.
- **Geöffnet** zeigt jeder Lauf, was er tut, das Buch, wie lange er schon läuft, worauf er wartet und das Ende dessen, was das Modell schreibt:
  - *Waiting for the model: 2 requests before this one*, wenn das Modell mit anderen Anfragen beschäftigt ist (siehe *Connections* unter [Inferenzanbieter](../inference-providers.md));
  - *The model is thinking...* oder *The model is writing...*, darunter das Ende seiner Überlegungen oder seiner Antwort;
  - *Waits for you*, wenn der Lauf auf eine Entscheidung von dir wartet (eine Überarbeitung zum Übernehmen, ein Vorschlag des Knowledge Tracker zum Prüfen, die Frage des Prompt Inspector vor einer Generierung, ein Befehl des Plot-Assistenten, den du erlauben musst).
- **Pause** (bei dem, [was auf einen generierten Teil folgt](#what-follows-a-generated-part), und bei **Write automatically** des Planers) lässt den laufenden Schritt zu Ende gehen und hält den Lauf dann vor dem nächsten Schritt an: *Pauses after this step*, während der Schritt arbeitet, danach *Paused, goes on at ...* (oder *Paused until you resume it*). Mit **Resume** läuft er weiter.

  ![Ein pausierter Lauf von Write automatically im Panel der Läufe, mit Resume und Stop](../../images/runs-panel-paused.png)
- **Stop** bricht den Lauf ab, ganz gleich, wo er gestartet wurde. **Open** oder ein Klick auf den Eintrag zeigt ein eingeklapptes Fenster wieder an (nur auf der Seite, auf der es geöffnet wurde) oder den Lauf selbst; wenn der Lauf auf dich wartet, heißt die Schaltfläche **Review**. Ein Lauf des Knowledge Tracker öffnet sein Buch auf dieser Seite (wenn hier kein anderes Buch geöffnet ist; andernfalls wirst du gebeten, dieses zuerst zu schließen), wechselt zum Tab Knowledge und zeigt die Prüfansicht. **Stop** bei einem Agenten pausiert ihn. **Close** schließt ein Fenster endgültig (und stoppt sein Modell).
- **Was beendet ist**, bleibt zwei Stunden lang in der Liste, unterhalb dessen, was läuft, mit dem Ergebnis (*Completed*, *Failed*) und der Dauer: eine Übersetzung, Zusammenfassungen, das, was auf einen Teil folgte, die Sitzung eines Agenten, ein Import, Arbeit, die weiterlief, nachdem du ihre Seite verlassen hattest. **Close** entfernt den Eintrag aus der Liste. Eine Generierung der Geschichte und die Läufe, die du gestoppt hast, werden nicht aufbewahrt.
- Am Computer kannst du das Panel an seinem Griff (⋮ an seiner linken Seite) verschieben; es bleibt in diesem Browser dort, wo du es ablegst. In der unteren Hälfte der Seite wächst es beim Öffnen nach oben, so wie in seiner Ecke, und es bleibt immer innerhalb der Seite. Wenn es dort steht, wo sich der runde Knopf des [Hilfe-Assistenten](../administration/help-assistant.md) befindet (über einem Buch sitzen beide in der linken unteren Ecke), weicht der Knopf zur Seite und kommt zurück, sobald der Platz wieder frei ist.

Wenn ein von dir gestarteter Lauf endet, nachdem seine Seite geschlossen wurde, sendet eine andere deiner offenen Seiten seine [Benachrichtigung](../account.md#notifications) (bei den Läufen, die eine haben, etwa beim Neuschreiben der Zusammenfassungen).

**Was abgelehnt wird, während etwas läuft.** Der nächste Teil wird nicht generiert, solange ein Fenster zur [Überarbeitung](#redrafting-a-part) des Buchs geöffnet ist (schließe es zuerst oder übernimm die Überarbeitung) oder während ein Befehl der Befehlsleiste im Begriff ist zu generieren. Ein Teil wird nicht mit dem vorherigen Teil zusammengeführt, solange ein Fenster oder eine Übersetzung an diesem arbeitet, und Suchen und Ersetzen lässt den Teil aus, den eine Generierung gerade schreibt (er wird als übersprungen gezählt). Ein [Agent](../agents.md) startet nicht bei einem Buch, das in einem Fenster geöffnet ist oder an dem etwas anderes arbeitet. Wenn mehrere Läufe auf ein Modell warten, kommt deine nächste Generierung vor der Annotation, der Übersetzung oder dem Audio des vorherigen Teils an die Reihe.

<a id="redrafting-only-a-passage"></a>

### Nur eine Textstelle überarbeiten

Um ein paar Sätze neu zu schreiben und den Rest des Teils unverändert zu lassen, markiere sie im Text des Teils und **klicke mit der rechten Maustaste** (am Telefon: lange drücken): Das Menü enthält **Redraft selection**. (Im Menü ☰ des Teils wird das nicht angeboten, denn beim Öffnen kann in manchen Browsern die Markierung verloren gehen.) Das Fenster funktioniert wie oben beschrieben, mit zwei Unterschieden: Es zeigt den **Selected text**, und die Überarbeitung ist nur der Text, der ihn ersetzt. Das Modell erhält den ganzen Teil mit markierter Auswahl sowie die Geschichte und die Lore drumherum, sodass sich die neue Passage an die Sätze davor und danach anfügt. **Differences** vergleicht die Auswahl mit dem überarbeiteten Text; **Apply** setzt den überarbeiteten Text an die Stelle der Auswahl und behält den Rest des Teils bei, einschließlich des Leerzeichens oder Zeilenumbruchs an den Rändern der Auswahl. Bei offenen [Annotationen](annotations.md) bietet das Kontrollkästchen nur diejenigen an, deren Textstelle sich mit der Auswahl überschneidet. Wenn der Teil geändert wurde, nachdem du den Text markiert hast (in einem anderen Fenster), verweigert **Apply** die Übernahme, und du musst den Text erneut markieren. Während der Teil bearbeitet wird, gilt die Markierung im Editor, und die Bearbeitung wird zuerst gespeichert.


<a id="what-follows-a-generated-part"></a>

### Was auf einen generierten Teil folgt

Wenn ein Teil, den du generiert hast (über die Seite oder die Befehlsleiste), fertig ist, kann das Buch von selbst noch mehr damit machen, und zwar in dieser Reihenfolge:

1. **Annotate**: Die [automatische Annotation](annotations.md#annotating-every-new-part-automatically) prüft den Teil.
2. **Mark phrases**: Die [Beobachtungsliste für Phrasen](annotations.md#watching-for-phrases) annotiert die Phrasen, die sie findet (ohne Modell).
3. **Redraft**: Der Teil wird neu geschrieben, um auf die Anmerkungen einzugehen.
4. **Translate**: Die Übersetzer [Real language](../extensions/real-language-translator.md) und [Conlang](../extensions/conlang-translator.md) übersetzen seine wörtliche Rede.
5. **Knowledge** und **State**: Der [Knowledge Tracker](../extensions/knowledge-tracker.md) und der [State Tracker](../extensions/state-tracker.md) lesen ihn, beide gleichzeitig.
6. **Audio**: [Audiobook](../extensions/audiobook.md) macht daraus eine Audiofassung.

Es laufen nur die Schritte, die im Buch eingeschaltet sind. Sie laufen auf dem Server, du kannst die Seite also schließen, und sie bilden einen einzigen Eintrag im [Panel der Läufe](#the-panel-of-the-runs): *After part 14: Annotate ✓ · Redraft … · Translate*, mit dem Text des Modells und einem **Stop**. Was den Text verändert, kommt zuerst, damit Tracker und Audio den endgültigen Text erhalten. Ein Schritt, der auf dich wartet (Anmerkungen oder eine Überarbeitung zur Auswahl), öffnet sein Fenster, und der Eintrag hat **Review**, um es auf einer anderen Seite zu öffnen.

- **Pause** am Eintrag lässt den laufenden Schritt zu Ende gehen und hält den nächsten zurück, zum Beispiel, um nach der Annotation Anmerkungen zu korrigieren oder hinzuzufügen, bevor die Überarbeitung läuft. Der Eintrag zeigt *Paused, goes on at ...*; mit **Resume** geht es sofort weiter. Nach den Minuten, die unter **Minutes a paused run waits** in [deinen Einstellungen](../account.md#general-settings) festgelegt sind (15, sofern du das nicht änderst), läuft er von selbst weiter; bei 0 wartet er, bis du **Resume** drückst. **Stop** funktioniert auch während der Pause, und die Pause wird wie alles andere auf dem Server gehalten: Die Seite zu schließen ändert nichts.
- **Stop**, das Schließen eines Fensters, das auf dich wartet, oder ein fehlgeschlagener Schritt beendet den Ablauf an dieser Stelle: Was erledigt ist, bleibt erhalten, der Rest wird nicht ausgeführt, und eine Meldung nennt, was noch offen ist und von Hand erledigt werden kann (jeder Schritt hat seine eigene Aktion am Teil).
- Während **Redraft** läuft, kann der nächste Teil nicht generiert werden (du erfährst, welcher Lauf das verhindert); während die anderen Schritte laufen, geht es.
- Der Teil kann nicht gelöscht werden, bevor sein Text endgültig ist; generierst du ihn erneut, endet das, was auf seine frühere Version folgte.
- Ein [Agent](../agents.md) führt diese Schritte mit seinen eigenen Befehlen aus: Auf einen von einem Agenten generierten Teil folgt nichts.
<a id="merging-a-part-into-the-previous-one"></a>

## Einen Teil mit dem vorherigen zusammenführen

Einem Modell, das mitten im Satz aufgehört hat (wegen des Antwortlimits oder einer abgebrochenen Verbindung), kann man nicht zuverlässig sagen, es solle denselben Text „fortsetzen“. Schreiben Sie stattdessen den nächsten Teil (*mach dort weiter, wo der letzte Teil aufgehört hat*) und verbinden Sie die beiden mit **Merge into previous part** im Menü des zweiten Teils. Es öffnet sich eine Überprüfung:

- **Join the texts with**: eine Leerzeile, ein Zeilenumbruch, ein Leerzeichen oder nichts. Die Vorauswahl richtet sich nach dem Ende des vorherigen Textes: ein neuer Absatz nach einem Text, der mit einem vollständigen Satz endet, ein Leerzeichen nach einem abgeschnittenen.
- Die **Szenenbeschreibung**, die **POV-Figur**, die **anwesenden Figuren** und die **Anweisungen** beider Züge, zusammengefasst in Feldern, die Sie bearbeiten können. Was die beiden Züge am Anfang gemeinsam haben, bleibt nur einmal erhalten („Write the duel. Keep it short“ und „Write the duel. Add rain“ ergeben den ersten Text und „Add rain“ in der nächsten Zeile).
- **Data**: was die beiden Teile gespeichert haben, Wert für Wert (zum Beispiel die [Variablen](../templates/macros.md) der Geschichte und die Daten von Erweiterungen), mit der Angabe, ob der Wert gleich oder verschieden ist oder nur bei einem der Teile vorkommt. Der zusammengeführte Teil behält den Wert des **späteren Teils** (denn dort steht die Geschichte jetzt), sofern Sie nicht den Wert des vorherigen Teils wählen oder den Wert weglassen. Gleiche Werte werden ausgeblendet, außer Sie lassen sie sich anzeigen.

![Die Überprüfung, bevor ein Teil mit dem vorherigen zusammengeführt wird](../../images/part-merge-dialog.png)

Der vorherige Teil behält seinen Platz, seine Zusammenfassung und die Angaben dazu, wie er erzeugt wurde (Prompt, Modell, Zeiten); er erhält den verbundenen Text sowie die zusammengeführten Überlegungen und Bilder, und seine Wörter und Tokens werden neu gezählt. Der eingefügte Teil wird gelöscht (er liegt im [Trash](../trash.md)), und was auf ihn folgte, schließt nun an den vorherigen Teil an. Zusammenfassungen, die die beiden Teile abdecken, gelten wie nach einer Bearbeitung als veraltet. Der [Verlauf](version-history.md#backups-copies-and-the-trash) des eingefügten Teils wird entfernt, und der verbleibende Teil hat den verbundenen Text als Version **Merged**. Ein Teil kann nicht zusammengeführt werden, wenn er der erste Teil des Buches ist oder wenn der Teil davor noch andere Fortsetzungen hat (Swipes des Teils): Löschen Sie diese zuerst oder machen Sie daraus einen Zweig.

<a id="images"></a>

## Bilder

Ein Teil kann Bilder haben: eine Karte, ein Figurenporträt, eine Illustration. Wählen Sie im Menü des Teils **Images**, um die Liste der Bilder dieses Teils zu öffnen.

![Der Dialog Images eines Teils](../../images/images-dialog.png)

- **Add image** (oder eine Datei darauf ziehen) lädt ein PNG-, JPEG-, GIF- oder WebP-Bild mit bis zu 10 MB hoch. WebP-Bilder werden beim Hochladen in PNG umgewandelt, weil Word- und PDF-Dateien kein WebP enthalten können.
- **Caption** wird unter dem Bild angezeigt. Das Feld kann leer bleiben.
- **Position in the part** ist ein 3x3-Raster. Die Spalte bestimmt die Seite des Textes (links, Mitte, rechts), die Zeile die Stelle darin: oben heißt vor dem Text, Mitte heißt in der Mitte des Textes, unten heißt danach. Klicken Sie zur Auswahl auf ein Feld.
- **Text flows around the image** lässt den Text um das Bild herumlaufen statt nur darüber und darunter. Links oder rechts läuft der Text neben dem Bild. In der mittleren Spalte steht der Text auf beiden Seiten des Bildes: Einige Blöcke des Textes (etwa 400 Zeichen, mindestens zwei Blöcke) in dieser Zeile werden zu zwei Spalten, der erste Teil links vom Bild und der Rest rechts, sodass man den Text die linke Spalte hinunter liest und in der rechten weiterliest. Zwei Bilder an derselben Stelle stehen übereinander zwischen den Spalten. Wenn im Text kein Platz für zwei Spalten ist (nur ein Absatz, oder die Blöcke sind schon durch den Bereich darüber belegt), steht das Bild als eigener Block zentriert.
- **Width** ist die Breite des Bildes in Prozent der Textbreite. **Automatic** behält die Größe des Bildes bei (nie breiter als der Text; ein Bild mit Text auf beiden Seiten hat 30 %). Ein Bild, neben dem der Text läuft, ist höchstens 60 % breit, eines mit Text auf beiden Seiten höchstens 40 %, damit dem Text etwas Platz bleibt. Die Höhe richtet sich nach den Proportionen des Bildes.
- Die Schaltfläche mit dem Papierkorb entfernt das Bild aus dem Teil.

![Die Position eines Bildes: in der Mitte, mit umlaufendem Text](../../images/images-position.png)

**Preview as in the viewer** (eine Schaltfläche des Dialogs und der gleichnamige Eintrag im Menü des Teils, wenn der Teil Bilder hat) zeigt den Teil so, wie ihn der [Viewer](publishing.md) anzeigt, mit dem Textstil des Buches: die Bilder dort, wo Sie sie platziert haben, und ein Umschalter für einen breiten oder schmalen Bildschirm (Smartphone). Verwendet wird der Text so, wie er gerade im Editor steht, ob gespeichert oder nicht.

![Die Vorschau: der Text in zwei Spalten mit dem Bild dazwischen](../../images/images-preview.png)

Der Story-Editor selbst berücksichtigt die Position nicht: Er zeigt die Bilder als Liste unter dem Text des Teils. Die Position wird vom Viewer und von den [Exporten](export.md#images) verwendet.

An welcher Stelle im Text ein Bild steht, hängt nicht von mit ihm gespeicherten Zahlen ab: Der Text wird zwischen seinen Blöcken geteilt (Absätze, Listen, Zitate und Codeblöcke werden nie zerschnitten), sodass die Bilder dort bleiben, wo sie hingehören, wenn Sie den Text bearbeiten. Die Mitte ist die Stelle zwischen zwei Blöcken, die der Mitte des Textes am nächsten liegt; ein Bild unten, um das der Text herumläuft, wird vor den letzten Block gesetzt, damit zumindest dieser Block neben ihm läuft. Bilder an derselben Stelle behalten die Reihenfolge der Liste; solche, die an derselben Stelle aufeinanderfolgen (und den Text nicht um sich herumlaufen lassen), stehen nebeneinander in einer Reihe, wenn sie hineinpassen. PDF und Word tun das bei Bildern, die eine Breite haben.

Bilder sind **nicht Teil des Textes**. Das Modell sieht sie nie, sie stehen nicht im Prompt, sie zählen nicht als Tokens und sie verändern die [Zusammenfassungen](summaries.md) nicht. Sie sind auch kein Markdown: Ein im Text geschriebener `![](...)`-Link ist kein Bild des Teils, verwenden Sie stattdessen **Images**.

Gut zu wissen:

- **Regenerate** behält die Bilder des Teils, auch wenn die Generierung fehlschlägt. **Swipe** schreibt einen neuen Teil (eine neue Version neben der alten), der ohne Bilder beginnt. **Branch Story** kopiert die Bilder in den neuen Teil.
- Bilder gehören zu Ihrem Konto. Im [Viewer](publishing.md) sehen auch die Leser eines veröffentlichten Buches die Bilder, sofern Sie nicht im Tab *About* des Buches das Häkchen bei **Show the images to readers** entfernen.
- Ein [Backup](backups.md) merkt sich, welche Bilder ein Teil hat, enthält aber nicht die Bilddateien. Wenn Sie ein Backup in einem anderen Konto oder einer anderen Installation wiederherstellen, erhalten Sie Teile ohne ihre Bilder.
- Wenn Sie ein Bild aus einem Teil entfernen, wird es nur von diesem Teil gelöst. Die Datei bleibt erhalten und wird weiterhin unter [Resources](../resources.md) aufgeführt, wo Sie sie herunterladen, ersetzen oder löschen können. Wenn Sie sie dort löschen, wird sie aus jedem Teil entfernt, der sie verwendet. Die Datei selbst bleibt im Datenordner.

<a id="summaries"></a>

## Zusammenfassungen

Die Schaltfläche **Summaries** in der unteren Leiste (links vom Einstellungsmenü ⚙) öffnet die Übersicht der Zusammenfassungen des Zweigs, wo Sie sie bearbeiten, löschen und zu Meta-Zusammenfassungen zusammenführen können. Der Tooltip der Schaltfläche zeigt, wie viele Tokens die verwendeten Zusammenfassungen im Prompt belegen. Siehe [Zusammenfassungen](summaries.md#the-summaries-overview).

<a id="how-much-of-the-context-the-story-takes"></a>

## Wie viel vom Kontext die Geschichte belegt

Das Einstellungsmenü (⚙) enthält **Branch Tokens**. Es zeigt, noch bevor Sie etwas generieren, wie viel die Geschichte des aktiven Zweigs im Prompt belegt: einen Balken für die Geschichte **ohne Zusammenfassungen** (alle Teile) und **mit Zusammenfassungen** (die Zusammenfassungen und die Teile nach der neuesten) sowie eine Tabelle mit den Teilen, den Tokens und dem Anteil am **Prompt-Budget** (der Kontext des Modells des Buches abzüglich des Platzes für die Antwort). Es zählen nur Zusammenfassungen, die die Geschichte noch zutreffend beschreiben; diejenigen, die nicht mehr passen, werden genannt und beim Generieren eines Teils weggelassen. Die Lore, die Systemvorlage und die Anweisungen des Zugs belegen Platz im selben Budget. Ohne ein Modell mit einer Kontextgröße zeigt die Tabelle keine Anteile.

![Branch Tokens](../../images/branch-tokens.png)
<a id="which-lore-entries-were-used"></a>

## Welche Lore-Einträge verwendet wurden

**Lore Usage** im Einstellungsmenü (⚙, **Analysis**) zeigt, welche Einträge des Lorebooks des Buches bei den Generierungen verwendet wurden und welche nie,
sodass du ein Lorebook danach ausdünnen kannst, was es tatsächlich bewirkt, statt zu raten. Jede Generierung hält fest, welche Einträge in ihren Prompt eingeflossen sind
(und die Tokens jedes einzelnen); das Fenster zählt das über die Teile zusammen:

- **Parts** legt fest, was gezählt wird: der **Active branch** oder **All branches**, also jeder Zweig und jeder Swipe des Buches.
- **From part** und **To part** begrenzen den Bereich, nummeriert wie in der Gliederung (der erste Teil eines Zweigs ist 1, bei allen Zweigen gibt die Nummer an, wie
  tief der Teil im Baum liegt); lass die Felder leer für Anfang und Ende.
- **Show** behält die Einträge, die in den gezählten Teilen **Never used**, **Sometimes used** oder **Always used** waren.

![Das Fenster Lore Usage](../../images/lore-usage.png)

Die Tabelle hat eine Zeile für jeden Eintrag der Lorebooks des Buches, die am häufigsten verwendeten zuerst: sein Lorebook, ob er nie, manchmal oder immer
verwendet wurde, in wie vielen Teilen (von den Teilen, die eine Aufzeichnung haben, mit Prozentangabe), die Tokens, die er in allen zusammen und pro Verwendung gekostet hat, sowie den ersten und
letzten Teil, der ihn verwendet hat. Klicke auf eine Spaltenüberschrift, um zu sortieren. Ein Eintrag, der früher verwendet wurde, aber jetzt nicht mehr in den Lorebooks des Buches ist (gelöscht, verschoben, oder
sein Lorebook ist ausgeschaltet oder gehört nicht mehr zum Buch), bleibt in der Liste und ist mit *not in the lorebook now* markiert; ein gelöschter hat keinen Namen.

Gezählt werden nur die Teile, die eine Aufzeichnung haben: Ein Teil, der von Hand getippt wurde, der entstanden ist, bevor Marginalia diese Aufzeichnung führte, oder als das Buch noch kein
Lorebook hatte, hat keine, und das Fenster sagt dir, wie viele es sind. *Always used*-Einträge könnten konstante Einträge sein, *never used*-Einträge sind Kandidaten zum Entfernen oder
für einen besseren Filter; [**Preview activation**](../lorebooks/entries.md#preview-activation) im Lorebook-Editor zeigt, warum ein Eintrag jetzt nicht auslöst.

<a id="text-styles"></a>

## Textstile

Das Einstellungsmenü (⚙) in der unteren Leiste enthält **Appearance → Change Styles For Text**, ein Menü mit einem Eintrag pro Stil, nach Namen sortiert.
Wie man einen Stil erstellt, steht in der [Anleitung zur Gestaltung](styling-guide.md).
Ein Stil bestimmt, wie der Text der Teile aussieht: Schriftart, Größe, Farben, Ausrichtung, Überschriften... Die Anwendung bringt zwei
Stile mit, die nicht geändert werden können: **Normal** (das Aussehen der Anwendung) und **Book** (ein buchähnlicher Lesestil, den auch der
[Viewer](publishing.md) verwendet), und du kannst unter [Settings → Styles](../account.md#styles) eigene erstellen.

- Der erste Eintrag, **Default (...)**, folgt deinem *Standardstil* (dem in *Settings → Styles* markierten, oder Normal, wenn du
  keinen gewählt hast). Ein neues Buch hat keinen eigenen Stil und zeigt diesen an.
- Wählst du einen anderen Eintrag, wird der Stil **im Buch** gespeichert und überschreibt den Standard nur für dieses Buch; der angehakte Eintrag ist
  der, den das Buch gerade hat. **Default** nimmt die Wahl zurück.
- Löschst du einen Stil, fallen die Bücher, die ihn verwendet haben, auf deinen Standard zurück.

![Appearance, Change Styles For Text: die Stile zur Auswahl](../../images/story-style-menu.png)

Im Stil **Book** werden Absätze im Blocksatz gesetzt und lange Wörter automatisch getrennt, und zwar mit dem Wörterbuch der
**Language** des Buches (einzustellen auf dem [Tab About](managing-books.md#the-about-tab)). Die Silbentrennung übernimmt der Browser;
für einige seltene Sprachen hat er kein Wörterbuch, dann wird der Text einfach nicht getrennt.

Bücher, bei denen der alte Schalter *Change Styles For Text* eingeschaltet war, zeigen weiterhin den Stil Book, bis du einen anderen Eintrag wählst.

<a id="highlighting-generated-text"></a>

## Generierten Text hervorheben

Das Einstellungsmenü (⚙) enthält auch den abhakbaren Eintrag **Highlight Generated Text**. Solange er aktiv ist, werden die Wörter, die ein Modell geschrieben hat,
in jedem Teil hervorgehoben, sodass das, was du ergänzt oder umgeschrieben hast, ins Auge fällt. Marginalia verfolgt den Text durch die
[Versionen des Teils](version-history.md): Jede Version wird über die vorherige gelegt, und die Wörter, die beide gemeinsam haben, behalten
ihren ursprünglichen Urheber. Ein Satz, den du in einen generierten Text getippt hast, bleibt also deiner, egal wie oft das Modell den Rest umschreibt. Ein Teil,
den du nie bearbeitet hast, wird vollständig hervorgehoben; in einem Teil, den du selbst geschrieben hast, wird nichts hervorgehoben. Was ein Agent geschrieben hat, zählt als
Text des Modells. Der Schalter wird nicht gespeichert: Beim erneuten Öffnen der Seite ist er wieder aus.

Ein Teil, dessen [Verlauf ausgeschaltet ist](version-history.md), hat keine Versionen, die verfolgt werden könnten: Er wird mit dem Text verglichen, den das Modell
zuerst generiert hat. Die Hervorhebung funktioniert auch auf dem [Telefon](../phone.md).

Dieselbe Zählung liefert auch das Verhältnis: Der Tab **Info** des Buches enthält **Authorship of the branch** mit einer Schaltfläche **Calculate**, die dir sagt,
wie viel Prozent der Wörter des aktiven Zweigs du geschrieben hast und wie viel ein Modell generiert hat, und
[der Export](export.md) kann die Datei mit einer Angabe dazu abschließen.

![Hervorgehobener generierter Text und das Einstellungsmenü](../../images/highlight-generated.png)

<a id="commands"></a>

## Befehle

Neben dem Menü unter der Geschichte befindet sich eine **Befehlszeile**: Tippe `/` ein, um die Befehle zu sehen, wähle einen aus und drücke **Enter**
(oder die Wiedergabe-Schaltfläche), um ihn auszuführen. Was ein Befehl zurückgibt, wird in einem kleinen Fenster über der Zeile angezeigt. Unter
[Befehle](../commands/index.md) erfährst du, wie man Argumente schreibt, was die Hilfe anzeigt und wie man einen Befehl abbricht, der eine Weile
dauert. Die Befehlszeile gibt es bisher nur im Story-Tab des Desktop-Layouts.
<a id="search-and-replace"></a>

## Suchen und Ersetzen

Das Einstellungsmenü (⚙) enthält auch **Clear history of the book** und **Empty trash of the history**, siehe [Versionsverlauf](version-history.md#deleting-versions).

Im Einstellungsmenü (⚙) findest du außerdem **Search and replace**. Damit änderst du ein Wort, einen Namen oder eine Wendung in der ganzen Geschichte auf einmal. Das Fenster hat ein Feld **Search for**, ein Feld **Replace with** und diese Optionen:

![Das Einstellungsmenü mit Search and replace](../../images/story-settings-menu.png)

![Das Fenster Search and replace mit eingetippter Suche](../../images/search-replace-dialog.png)

| Option | Standard | Bedeutung |
|---|---|---|
| **Search by regex** | aus | Der Suchtext ist ein [regulärer Ausdruck](../regular-expressions.md), und die Ersetzung kann dessen Gruppen verwenden (`$1`). Andernfalls wird der Text so gesucht, wie er eingetippt ist. |
| **Case sensitive** | an | Ein Text wird nur in der Groß- und Kleinschreibung gefunden, in der du ihn eingetippt hast (*John* findet nicht *john*). Aus: Die Groß- und Kleinschreibung spielt keine Rolle. Gesperrt, solange **Search by regex** eingeschaltet ist. |
| **Search in summaries** | an | Auch die [Zusammenfassungen](summaries.md) werden durchsucht und geändert. |
| **Search in all branches** | aus | Alle [Zweige](branches-and-story-tree.md) werden durchsucht, sonst nur der aktive. |
| **Revalidate all summaries** | an | Nach dem Ersetzen ist jede [Zusammenfassung](summaries.md) des Buches wieder gültig, siehe unten. |

Bei einem regulären Ausdruck wird die Groß- und Kleinschreibung immer wie eingetippt beachtet; beginne ihn mit `(?i)`, um sie zu ignorieren. Drücke **Search** (die Schaltfläche rechts neben den Feldern; auf dem Telefon darunter). Der Fortschrittsbalken zeigt, wie weit die Suche ist, und **Stop** daneben bricht sie ab. Eine Suche ändert nichts.

Die Tabelle listet jeden Teil der Geschichte und jede Zusammenfassung mit einem Treffer auf, jeweils mit Typ und ID. Öffne eine Zeile, um die Treffer darin zu sehen: den Text rund um den Treffer, wie er jetzt ist und wie er nach der Ersetzung sein wird. Ein Treffer oder eine Ersetzung, die zu lang zum Anzeigen ist, wird als *[searched text]* bzw. *[replace text]* dargestellt.

![Die Treffer einer Suche, der erste Teil geöffnet](../../images/search-replace-found.png)

Wenn du im Feld **Search for** oder **Replace with** die Taste **Enter** drückst, passiert dasselbe wie bei **Search**.

Ist die Suche abgeschlossen, sind die Felder und Optionen gesperrt und die Schaltfläche **Replace** ist aktiv. **Search again** verwirft das Gefundene und entsperrt das Fenster, sodass du die Suche ändern kannst. **Replace** ändert die Geschichte: Das Fenster ist vollständig eingefroren (selbst **Stop** funktioniert nicht), bis der Vorgang beendet ist, und danach ist es wieder leer. Ersetzte Teile werden als bearbeitet markiert, als hättest du sie selbst bearbeitet.

Eine Ersetzung in dem Text, den eine [Zusammenfassung](summaries.md#when-summaries-become-outdated) beschreibt, würde die Zusammenfassung veralten lassen. Ist **Revalidate all summaries** eingeschaltet, berechnet Marginalia den Prüfwert jeder Zusammenfassung des Buches neu (auch die aller Zweige, die von der Ersetzung nicht betroffenen und die, die schon vorher veraltet waren), sodass danach alle gültig sind. Dadurch wird auch eine veraltete Zusammenfassung wieder gültig, ohne dass jemand ihren Text angesehen hat. Nutze die Option also, wenn du weißt, dass die Zusammenfassungen noch das Richtige sagen.

Ist die Option ausgeschaltet, werden nur die Zusammenfassungen aktualisiert, die von der Suche erfasst werden. Die nicht erfassten (Zusammenfassungen nicht durchsuchter Zweige, die ihre früheren Teile mit dem aktiven Zweig gemeinsam haben; oder alle, wenn Zusammenfassungen nicht durchsucht werden) veralten. Gibt es solche Zusammenfassungen, sagt dir Marginalia, wie viele es sind, und fragt, ob es weitermachen soll. Eine Zusammenfassung, die bereits veraltet war, bleibt es.

![Die Warnung zu Zusammenfassungen, die veralten würden](../../images/search-replace-warning.png)

Im [Telefon-Layout](../phone.md) sind die Felder und Schaltflächen desselben Fensters untereinander angeordnet, und die Tabelle hat nur eine Spalte, die Typ und ID zeigt und darunter den Treffer und die Ersetzung.

Die [Übersicht der Zusammenfassungen](summaries.md#search-and-replace-in-the-summaries) hat dasselbe Fenster nur für die Zusammenfassungen.

Dasselbe Suchen und Ersetzen lässt sich auch über die [Befehlszeile](../commands/index.md#commands-that-come-with-marginalia) mit `/search-replace-parts` ausführen; dort wird vor dem Ersetzen nachgefragt.

<a id="importing-into-the-book"></a>

## In das Buch importieren

Im Einstellungsmenü (⚙) gibt es **Import** (unter **Import & export**). Es ist das Fenster aus dem Tab Books, das aus einer Datei ein neues Buch macht (siehe [Bücher verwalten](managing-books.md#creating-a-book)), hier für das Buch, in dem du gerade bist: Die Teile werden stattdessen **zur Geschichte hinzugefügt**. Als **Source** stehen zur Wahl: das Zip-Archiv mit `.md`-Dateien, ein Dokument (Word, LibreOffice, RTF, Markdown, reiner Text, EPUB), das Zip eines Obsidian-Vaults oder das Zip eines Scrivener-Projekts. Jede Quelle hat denselben Text und dieselben Optionen wie dort (die Wörter pro Teil und die Überschriftenebene der Kapitel), und eine Zeile sagt dir, was beim Import entstehen wird. Die Chats von SillyTavern und LM Studio werden nicht angeboten: Sie sind ein Baum aus Zweigen, der mitten in einer Geschichte keinen Platz hat.

**Put the parts** legt fest, wohin die Teile kommen:

- **At the end of the story**: nach dem letzten Teil des aktiven Zweigs (bei einem leeren Buch als erster Teil).
- **Before a part** oder **After a part**: Wähle den Teil aus der Liste (die Nummern sind die Positionen im aktiven Zweig, mit dem Anfang des Textes). Die Teile werden zwischen zwei Teile gesetzt: Alles, was auf die Stelle folgte, mit allen seinen Zweigen, folgt nun auf die neuen Teile, und kein Teil wird geändert oder neu erzeugt. Das Ende der Geschichte bleibt, wo es war (die Geschichte ist um so viele Teile länger). Die Zusammenfassungen, die die Stelle abdecken, sind veraltet, da sie die Geschichte ohne die neuen Teile beschreiben: Das Fenster der [Zusammenfassungen](summaries.md) zeigt sie an und erstellt sie neu.

![Das Importfenster eines Buches](../images/book-import-into.png)

Die Teile eines Archivs sind die Dateien in der Reihenfolge ihrer Namen, wobei Zahlen in den Namen als Zahlen verglichen werden (`2.md` vor `10.md`), auch in Ordnern des Archivs. Ordner, versteckte Dateien (`.name`), der Ordner `__MACOSX` und Dateien, die keine `.md`-Dateien sind, werden übersprungen. Die Datei ist unverändert der Text des Teils; sie wird nicht an das Modell gesendet und nicht verändert. Alle Teile gelten als von dir geschrieben.

Der Import zeigt einen Fortschrittsbalken mit der Anzahl der fertigen Teile. **Stop** beendet ihn nach dem Teil, der gerade gespeichert wird: Die bereits hinzugefügten Teile bleiben in der Geschichte (der Import wird nicht rückgängig gemacht), und eine Meldung sagt dir, wie viele importiert wurden.

<a id="after-an-import"></a>

### Nach einem Import

Sind die Teile im Buch, bietet ein Fenster **Import finished** die zwei Dinge an, die das Weiterschreiben an einer langen Geschichte erleichtern (ein Buch, das gerade als neues importiert wurde, wird zuerst geöffnet, und das Fenster liegt davor). Beides findest du auch im Einstellungsmenü (⚙, **Analysis**), du kannst es also später oder noch einmal erledigen:

- **Create summaries...** schreibt die Zusammenfassungen des Importierten, siehe [Zusammenfassungen erstellen](summaries.md#create-summaries). Mach das zuerst: Ein Agent sperrt das Buch, während er arbeitet.
- **Take lore notes with an agent...** startet einen [Agenten](../agents.md), der die Geschichte liest und die Figuren, Orte, Dinge und Begriffe, die er findet, als Einträge in das Lorebook des Buches schreibt, siehe [Lore-Notizen](../agents.md#lore-notes-of-an-imported-book).

**Not now** schließt das Fenster und tut keines von beiden.

![Das Fenster nach einem Import](../../images/import-finished.png)

Derselbe Import in ein Lorebook ist unter [Import und Export](../lorebooks/import-export.md#importing-an-archive-of-text-files) beschrieben.

<a id="exporting-the-story"></a>

## Die Geschichte exportieren

Im Einstellungsmenü (⚙) gibt es auch **Export story**, das den aktiven Zweig als Text-, Markdown-, HTML-, Word-, PDF- oder EPUB-Datei speichert. Siehe [Ein Buch exportieren](export.md).

<a id="what-the-model-gets"></a>

## Was das Modell bekommt

Für jeden neuen Teil sendet Marginalia:

1. Die **Master-Vorlage** als Systemnachricht: Rolle, [Lorebook](../lorebooks/index.md)-Einträge, Erzählperspektive, Zeitform, Stil und [Zusammenfassungen](summaries.md). Der Jailbreak-Prompt des [Inferenzanbieters](../inference-providers.md#general-settings) steht, sofern aktiviert, am Anfang.
2. Die vorherigen Teile des aktiven Zweigs als frühere eigene Antworten des Modells – so viele, wie in das [Kontextlimit](../protocols.md#limits) passen, die neuesten zuerst. Ältere Teile, die nicht hineinpassen, werden weggelassen (es sei denn, eine [Zusammenfassung](summaries.md) deckt sie ab).
3. Den **Benutzer-Prompt** mit den Anweisungen für den neuen Teil.

*Show Prompt* bei einem beliebigen Teil zeigt genau, was gesendet wurde. Zu den Vorlagen siehe [Buch-Prompts](prompts.md).
