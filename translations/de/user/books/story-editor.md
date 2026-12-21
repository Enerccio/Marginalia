---
label: Geschichteneditor
order: 90
---

# Geschichteneditor

Im Tab **Geschichte** eines Buches schreiben Sie. Er zeigt die Abschnitte des [aktiven Zweigs](branches-and-story-tree.md)
vom Anfang bis zum Ende.

![Der Geschichteneditor](../../images/hero-story-editor.png)

Diese Seite beschreibt das Layout am Desktop. Auf dem Smartphone ist die Geschichte eine einzige Spalte, die Gliederung liegt in einer ausklappbaren Seitenleiste, siehe
[Marginalia auf dem Smartphone verwenden](../phone.md#the-story).

| Bereich | |
|---|---|
| **Gliederung** (links) | Ein Eintrag pro Abschnitt, `#1`, `#2`... mit der Datenbank-ID des Abschnitts. Ein Klick auf einen Eintrag scrollt zum Abschnitt (ist er noch nicht geladen, werden zuerst die Abschnitte davor geladen). Die Kopfzeile zeigt, wie viele Abschnitte der Zweig hat. Ein Abschnitt, der eine [Zusammenfassung](summaries.md) hat, trägt hinter seinem Eintrag ein kleines Dokumentsymbol. Die Erweiterung [Chapter Marker](../extensions/chapter-marker.md) zeigt hier die Kapiteltitel an. |
| **Lorebook** (links, neben der Gliederung) | Ein Blick in die Lore des Buches, mit einem Suchfeld und einer schnellen Bearbeitung des Textes eines Eintrags, siehe [Der Tab „Lorebook“](#the-lorebook-tab). |
| **Anmerkungen** (links, neben der Gliederung) | Die [Notizen](annotations.md) zu Textstellen der Geschichte, für das ganze Buch. |
| **Planer** (links, neben der Gliederung) | Die Szenen, die Sie noch schreiben wollen, eine Liste, die Sie von Hand füllen, siehe [Der Tab „Planer“](#the-planner-tab). |
| **Geschichte** (Mitte) | Der Text jedes Abschnitts, mit seinem Menü (☰) und seinen Metadaten rechts, und darunter die untere Leiste. |
| **Untere Leiste** | Links die Schaltfläche **Zusammenfassungen** (Listensymbol) und das Einstellungsmenü (⚙), dann die Befehlszeile und rechts die Schaltfläche **+**. |

So sieht ein neues Buch aus. All das sind Tabs, die Sie nach Belieben anordnen können, auch die Geschichte selbst, siehe
[Die Tabs anordnen](#arranging-the-tabs). Die Trennlinie zwischen Seitenleiste und Geschichte lässt sich ziehen, und Marginalia
merkt sich, wo Sie sie gelassen haben (wird mit dem Buch gespeichert), und stellt diese Position wieder her, wenn Sie das Buch erneut öffnen.

Die Geschichte öffnet sich immer ganz unten, beim neuesten Abschnitt. Ein langes Buch wird nicht auf einmal dargestellt: Nur die letzten Abschnitte werden
geladen, und die früheren kommen oben hinzu, während Sie nach oben scrollen, ohne dass sich der Abschnitt, den Sie gerade lesen, verschiebt. Die Abschnitte am
anderen Ende werden wieder entfernt, sodass nie mehr geladen bleiben, als in der Einstellung **Auf einmal geladene Abschnitte in der Geschichte** Ihres
[Kontos](../account.md) festgelegt ist (ist das Feld leer, werden alle geladen). Wenn Sie schneller scrollen, als die Abschnitte eintreffen, zeigt eine Markierung *Loading
earlier parts* (oder *later parts*) am Rand, dass noch mehr folgt. Ein Klick auf einen Abschnitt in der Gliederung oder ein Treffer
bei der Suche lädt die Abschnitte ringsum, und wenn Sie einen neuen Abschnitt beginnen, landen Sie wieder am Ende der Geschichte.

<a id="searching-the-story"></a>

### Die Geschichte durchsuchen

Über der Gliederung gibt es ein Suchfeld für den Text des **Zweigs, auf dem Sie sich befinden** (die Suche im Geschichtenbaum
durchsucht alle Zweige). Weil ein langes Buch nicht auf einmal geladen wird, kann die Suche des Browsers (Ctrl+F) keinen
Text in den Abschnitten finden, die nicht geladen sind; diese Suche kann das.

- Geben Sie ein, was Sie suchen; die Suche startet, sobald Sie zu tippen aufhören. Mehrere Wörter müssen alle im selben Abschnitt vorkommen, eine Wortfolge
  steht in doppelten Anführungszeichen (`"old key"`), und `*` steht für beliebige Zeichen (`light*house`). Groß- und Kleinschreibung spielt keine Rolle.
- Jede Stelle, an der ein Wort steht, ist ein Treffer, und die Treffer sind durch den ganzen Zweig nummeriert. Unter dem Feld sehen Sie
  *Match 3 of 27, in part #5* und einen Balken, der anzeigt, wie weit Sie sind. Die Geschichte scrollt zum Treffer und lädt die Abschnitte ringsum,
  falls sie noch nicht geladen sind.
- Die Schaltflächen **nach oben** und **nach unten** springen zum vorherigen und zum nächsten Treffer (nach dem letzten geht es wieder beim ersten weiter).
  **Enter** im Feld bewirkt dasselbe wie die Schaltfläche nach unten, **Shift+Enter** dasselbe wie die Schaltfläche nach oben.
- Alle Treffer in den geladenen Abschnitten werden im Text hervorgehoben, der aktuelle Treffer in einer kräftigeren Farbe. Leeren Sie das
  Feld, um die Hervorhebung zu entfernen.

Auf dem Smartphone befindet sich die Suche in der Seitenleiste mit der Gliederung; die Leiste schließt sich, wenn sie einen Treffer anzeigt. Öffnen Sie sie erneut für den nächsten.

<a id="the-lorebook-tab"></a>

### Der Tab „Lorebook“

Der Tab **Lorebook** in der Seitenleiste zeigt die Lore aus dem Lorebook des Buches, ohne dass Sie die Geschichte verlassen müssen. So brauchen Sie
nicht den Tab zu wechseln, um nachzusehen, was in einem Eintrag steht, oder um ein Wort darin zu korrigieren. Er wird jedes Mal neu eingelesen, wenn Sie zum Tab *Geschichte* zurückkehren,
sodass Änderungen, die Sie im Tab *Lorebook* des Buches vorgenommen haben, sofort sichtbar sind.

- Das **Suchfeld** oben zeigt nur die Einträge, die den Text in Name, Inhalt, Notiz oder Filter enthalten (Groß- und Kleinschreibung spielt keine Rolle).
- Der **Stift** eines Eintrags öffnet ein kleines Fenster mit seinem Namen, der Angabe, ob er verwendet wird, dem Filter und wie nach ihm gesucht wird, seiner
  Inhaltseinstufung, dem Inhalt (mit seinen [Abschnitten](../lorebooks/entries.md#sections), jeweils einer nach dem anderen) und der Notiz; **Speichern** schreibt sie (die Tags, die Reihenfolge und die Aktivierungseinstellungen werden im Tab *Lorebook* des Buches geändert). Solange
  ein Agent am Lorebook arbeitet, lässt sich nichts ändern.
- Die **Schaltfläche zum Vergrößern** (⤢) öffnet den [Lorebook-Editor im Vollbild](../lorebooks/lorebooks.md#editing-in-full-screen) (nur am Desktop): die
  neben dem Suchfeld beim Lorebook, die eines Eintrags bei diesem Eintrag, die eines Unter-Lorebooks (mit *Unter-Lorebooks einbeziehen*) bei
  diesem Lorebook. Der Tab wird neu geladen, wenn Sie den Editor schließen.

- Jeder Eintrag ist eine Zeile mit seinem Namen und dem Stift; der Pfeil klappt ihn auf und zeigt seinen **Inhalt** (als Markdown dargestellt) und den **Text, der ihn aktiviert** (das
  *Filtertext/-muster*, mit einem Hinweis, wenn es ein regulärer Ausdruck ist). Ein Eintrag mit
  [Abschnitten](../lorebooks/entries.md#sections) zeigt jeden einzelnen unter seinem Namen und seiner Inhaltseinstufung, und ein eingestufter Eintrag seine
  **Inhaltseinstufung**.
- **Unter-Lorebooks einbeziehen** zeigt das Lorebook und jedes seiner Unter-Lorebooks (und deren Unter-Lorebooks, egal wie tief) als eigene Zeilen, mit ihren Einträgen
  darunter; klicken Sie auf den Pfeil eines Lorebooks, um seine Einträge auszublenden. Ohne diese Option werden nur die Einträge des Lorebooks des Buches aufgelistet.
- Einträge und Lorebooks, die ausgeschaltet sind (sie werden für die Geschichte nicht verwendet), werden abgeblendet angezeigt.
- Bei einem Buch ohne Lorebook erscheint stattdessen ein Hinweis.

![Der Tab „Lorebook“ mit zwei aufgeklappten Einträgen](../../images/story-lorebook-tab.png)

![Ein Eintrag mit zwei Abschnitten im Tab „Lorebook“: Unnamed und Diary, als Mature eingestuft](../../images/lorebook-tab-sections.png)

Wie jeden Tab des Editors können Sie ihn in einen eigenen Bereich herausziehen, siehe unten.
<a id="the-planner-tab"></a>

### Der Tab „Planer“

Der Tab **Planer** ist eine Liste der Szenen, die die Geschichte durchlaufen soll, in der Reihenfolge, in der du sie haben willst. Jede Szene enthält die Angaben zu einem Zug,
der sie schreibt: einen **Titel** für die Liste, den **Schauplatz der Szene**, die **POV-Figur**, die **anwesenden Figuren** und die **Anweisungen**, also dieselben vier
Felder wie im Formular für einen neuen Zug.

![Der Tab „Planer“ mit vier Szenen, die erste davon geschrieben](../../images/planner-tab.png)

- **Szene hinzufügen** öffnet ein Formular für eine neue Szene; sie kommt ans Ende der Liste. Der Stift bearbeitet eine Szene, die Pfeile verschieben sie nach oben oder unten, der Papierkorb löscht sie.
- Das **+** in der Zeile einer Szene **fügt eine neue Szene** direkt darunter ein, zwischen dieser Szene und der nächsten.
- Die Schaltfläche zum Zusammenführen an einer Szene **führt sie mit der nächsten zusammen**: Es öffnet sich ein Formular, in dem die Angaben beider Szenen bereits verbunden sind (die beiden Titel, die Schauplätze
  und die Anweisungen untereinander, die anwesenden Figuren beider Szenen, die POV-Figur der ersten; hat die zweite Szene eine andere, nennt das Formular
  sie). Ändere, was nicht passt, und drücke **Zusammenführen** (oder <kbd>Ctrl/Cmd+Enter</kbd>): Aus den zwei Szenen wird eine, an der Stelle der ersten. Sie ist
  nur dann erledigt, wenn beide es waren.
- **Aus dem Zweig importieren** legt für jeden Teil des Zweigs, auf dem sich das Buch befindet (vom ersten Teil bis zum neuesten), eine Szene an, sofern er Angaben zum Zug hat: dessen
  Schauplatz, POV-Figur, anwesende Figuren und Anweisungen, mit der ersten Zeile der Anweisungen als Titel. Teile ohne Angaben zum Zug
  werden ausgelassen, und die neuen Szenen stehen hinter denen, die du schon hast, als nicht erledigt. Nutze das, um die Neufassung einer bereits geschriebenen Geschichte zu planen: Importiere, führe die Züge zusammen,
  die zusammengehören, füge ein, was fehlt, und schreibe die Szenen dann auf einem neuen Zweig oder in einer Kopie des Buchs.
- Das Kästchen vor einer Szene zeigt an, dass sie **erledigt** (geschrieben) ist: Der Titel wird durchgestrichen und die Szene abgeblendet. Nichts prüft das für dich, hake sie ab,
  wenn du die Szene geschrieben hast. Die Zeile über der Liste zählt, wie viele erledigt sind.
- **Klicke auf eine Szene**, um ihre Angaben in das **Formular für einen neuen Zug** zu übernehmen (das Formular öffnet sich mit Schauplatz, POV-Figur, anwesenden Figuren und Anweisungen der
  Szene; was vorher darin stand, wird ersetzt), und drücke **Generieren**, wenn du damit zufrieden bist. Auf dem Smartphone schließt sich zuerst die Schublade.
- **Automatisch schreiben** schreibt die nächsten noch nicht erledigten Szenen nacheinander in ihrer Reihenfolge, ohne dass du
  etwas anklicken musst. Wähle, wie viele (standardmäßig alle). Jede Szene durchläuft den ganzen Ablauf eines Teils, den du generierst: Der Teil wird
  aus den Angaben der Szene generiert, dann läuft, [was auf einen generierten Teil folgt](#what-follows-a-generated-part) (die automatische
  Annotation und Überarbeitung, die Übersetzer, die Tracker, das Audio, so wie es im Buch eingerichtet ist), die Szene wird als erledigt abgehakt, und die nächste
  beginnt.
  - **Beim Schreiben zusammenfassen** (standardmäßig aktiviert) sorgt dafür, dass der Prompt die älteren Szenen nicht verliert: Wenn nach einer Szene die Teile
    ohne [Zusammenfassung](summaries.md) zusammen mehr ergeben als **Summarize when the text without a summary is over**, werden sie
    zusammengefasst, wobei mindestens **Keep the newest text without a summary** unverändert bleibt. Die Zusammenfassungen enden immer am Ende eines
    Teils. Alte Zusammenfassungen zu [Meta-Zusammenfassungen](summaries.md#meta-summaries) zu verbinden, bleibt weiterhin dir überlassen.
  - **Pausieren** an seinem Eintrag im [Panel der Läufe](#the-panel-of-the-runs) lässt die laufende Arbeit zu Ende gehen (die Szene oder den Schritt
    nach ihrem Teil) und hält dann vor dem nächsten Schritt oder der nächsten Szene an; **Fortsetzen** macht weiter. Angehalten wird auch, was auf den Teil der Szene folgt: Pausiere,
    während eine Szene geschrieben wird, um sie vor ihrer Annotation anzusehen, oder während der Annotation, um die Anmerkungen vor der Überarbeitung zu korrigieren.
    Ein **Fortsetzen** an einem der beiden Einträge lässt beide weiterlaufen.
  - Es startet nicht, solange ein Schritt nach einem Teil auf dich warten würde: die automatische Annotation, die vor dem Hinzufügen ihrer Anmerkungen fragt,
    oder eine Überarbeitung, die vor dem Übernehmen fragt. Lass das Buch beides zuerst ohne Rückfrage übernehmen (oder schalte die Schritte aus); die Meldung nennt
    die betreffenden Schritte.
  - Der Lauf ist ein Eintrag im [Panel der Läufe](#the-panel-of-the-runs), *Planned scene 2 of 5: …*, und sein **Stopp** beendet ihn
    an der Stelle, an der er gerade ist: Die bis dahin geschriebenen Szenen bleiben abgehakt, die gerade bearbeitete Szene wird nicht abgehakt (ihr Teil bleibt in der Geschichte). Auch das Schließen der
    Seite beendet ihn, ebenso ein fehlgeschlagener Schritt; eine Meldung sagt, wie viele Szenen geschrieben wurden.

  ![Automatisch schreiben: wie viele Szenen, und die Zusammenfassungen unterwegs](../../images/planner-write-automatically.png)
- Die Szenen werden mit dem Buch gespeichert und sind daher auch in seinen Sicherungen und Kopien enthalten. Auch ein Modell kann Szenen hinzufügen: Der [Plot-Assistent](../extensions/arc-outline.md#developing-the-plot-in-a-conversation)
  der Erweiterung Arc Outline und ein [Agent](../agents.md) können den Planer mit [Befehlen](../commands/index.md#the-planner) lesen und ändern; die Liste
  zeigt sofort, was sie hinzugefügt haben.

![Das Formular für eine neue Szene](../../images/planner-scene-dialog.png)

![Ein Klick auf eine Szene füllt das Formular für einen neuen Zug mit ihren Angaben](../../images/planner-new-turn.png)

Wie jeder Tab des Editors lässt er sich in ein eigenes Panel herausziehen, siehe unten.

<a id="arranging-the-tabs"></a>

### Die Tabs anordnen

Der Editor besteht aus mehreren Tabs: der **Geschichte** selbst (den Teilen und der unteren Leiste darunter), der **Gliederung**, dem **Lorebook** und den
Tabs, die [Erweiterungen](../extensions/index.md) hinzufügen (Characters, Arcs, Side Query...). Ziehe einen Tab an seiner Kopfzeile, um die Tabs neu
anzuordnen (nur am Desktop, auf dem Smartphone bleibt es bei einer Spalte mit der Gliederung in einer Schublade). Ein neues Buch hat die Gliederung und das Lorebook in einem Panel
links und die Geschichte in einer eigenen Spalte rechts; du kannst die Geschichte überall hinlegen, zum Beispiel in die Mitte mit der
Gliederung auf der einen und den Lore-Einträgen auf der anderen Seite, oder über die Gliederung:

- Lege ihn auf einem der gestrichelten Streifen ab, die über, zwischen und unter den Panels einer Spalte erscheinen, um ihn in ein
  eigenes Panel in dieser Spalte **abzulösen**; die Panels einer Spalte liegen untereinander.
- Lege ihn auf einem der hohen Streifen links, rechts oder zwischen den Spalten ab, um ihn **zur Seite abzulösen**: Er bekommt eine
  eigene Spalte neben den anderen. Verbreitere den Editor mit den Trennlinien, um Platz für weitere Spalten zu schaffen.

Die Panels und Spalten sind durch Teiler getrennt: Ziehe sie, um jedem Panel den Platz zu geben, den du brauchst. Die Größen werden
zusammen mit der Anordnung gespeichert.

![Die Seitenleiste mit Characters in einer eigenen Spalte und Side Query darunter](../../images/story-editor-tabs.png)

- Lege ihn auf der Tab-Kopfzeile oder auf dem Inhalt eines anderen Panels ab, um ihn diesem Panel **hinzuzufügen** (wird er auf einem Tab abgelegt, kommt er vor diesen
  Tab, wird er auf dem Inhalt abgelegt, kommt er ans Ende). Ein Panel, das seinen letzten Tab verliert, verschwindet, ebenso eine Spalte ohne Panels.

Die Anordnung und die Größen werden mit dem Buch gespeichert, sodass sie beim nächsten Öffnen und in jedem Browser gleich sind, ebenso der Tab, den jedes
Panel gerade zeigt. Ein Tab einer Erweiterung, die nicht geladen ist, behält seinen Platz für den Fall, dass
die Erweiterung wieder da ist.

Die Geschichte ist immer irgendwo: Ihr Tab kann nicht geschlossen werden, und ein Tab, der sich mit anderen Tabs ein Panel teilt, ist verborgen,
solange ein anderer ausgewählt ist. Alles, was einen Teil anzeigt, holt die Geschichte zurück: Ein Klick auf einen Eintrag der Gliederung, auf einen Treffer der
Suche, die Wahl eines Zweigs im [Story-Baum](branches-and-story-tree.md) und der Start einer Generierung wählen zuerst den Tab **Geschichte**
aus. Während eine Generierung ihren Prompt vorbereitet (meist ein paar Sekunden), sind die anderen Tabs deaktiviert; sobald das Modell schreibt, sind sie
wieder nutzbar, siehe [unten](#while-a-part-is-generated).
<a id="minimizing-tabs"></a>

### Tabs minimieren

Jeder Tab außer der Geschichte hat neben seinem Namen eine kleine Schaltfläche **⌄** (Chevron). Sie **minimiert** den Tab: Der Tab verlässt seinen Bereich (ein Bereich, dessen Tabs alle minimiert sind, verschwindet vorübergehend), und ein rundes Symbol dafür, ein farbiger Kreis mit einer Zeichnung (eine Liste für die Gliederung, ein Buch für das Lorebook, eine Sprechblase für die Anmerkungen, eine Lupe für Side Query und so weiter; ein Tab einer Erweiterung ohne Zeichnung bekommt einen oder zwei Buchstaben), erscheint in einer Leiste am Rand des Editors. Fahren Sie mit der Maus über das Symbol, um zu sehen, um welchen Tab es sich handelt. Nichts wird geschlossen, der Tab behält, was er angezeigt hat. Klicken Sie auf das Symbol, und der Tab kehrt in den Bereich und an die Stelle zwischen den Tabs zurück, an der er war, und wird angezeigt.

Die Leiste ist da, solange irgendein Tab minimiert ist. Die Schaltfläche an ihrem oberen Ende (die kreisenden Pfeile) schickt die Leiste im Uhrzeigersinn an die nächste Seite des Editors: links, oben, rechts, unten. Die Geschichte lässt sich nicht minimieren, sodass immer etwas auf dem Bildschirm ist.

![Minimierte Tabs in der Leiste am Rand des Editors](../../images/story-minimized-tabs.png)

Die Symbole stehen in der alphabetischen Reihenfolge der Tabnamen, bis Sie diese ändern: Ziehen Sie ein Symbol auf ein anderes, und es nimmt dessen Platz ein. Welche Tabs minimiert sind, wo sich die Leiste befindet und in welcher Reihenfolge die Symbole stehen, wird mit dem Buch gespeichert, zusammen mit der Anordnung und den Größen.

<a id="maximizing-a-tab"></a>

### Einen Tab maximieren

**Doppelklicken** Sie auf den Namen eines Tabs, und er füllt den ganzen Editor allein aus: Die anderen Tabs, die anderen Bereiche und die Leiste der minimierten Tabs werden vorübergehend ausgeblendet. Doppelklicken Sie erneut darauf, und alles kommt so zurück, wie es war, mit denselben Bereichen, Größen und angezeigten Tabs. Auch das Öffnen eines anderen Tabs (aus dem Menü oder mit einem Tastaturkürzel) bringt alles zurück. Das Maximieren wird nicht mit dem Buch gespeichert: Ein erneut geöffnetes Buch zeigt alle seine Bereiche.

<a id="the-default-arrangement"></a>

### Die Standardanordnung

Ein neues Buch öffnet sich mit der Standardanordnung (die Gliederung, das Lorebook und die Anmerkungen links, die Geschichte rechts). Um Ihre eigene Anordnung zur Standardanordnung zu machen, richten Sie die Tabs so ein, wie Sie sie mögen (Bereiche, Größen, minimierte Tabs, die Seite der Leiste), und wählen Sie **Layout als meinen Standard speichern** im Einstellungsmenü (⚙) der Geschichte. Jedes Buch, das keine eigene Anordnung hat (ein Buch, das Sie nicht umgeordnet haben), öffnet sich dann damit; ein Buch, das Sie angeordnet haben, behält seine Anordnung. Der Standard wird in Ihren Benutzereinstellungen gespeichert.

Um zur Standardanordnung zurückzukehren, wählen Sie **Standardlayout wiederherstellen** im Einstellungsmenü (⚙) der Geschichte und bestätigen Sie. Das ist die von Ihnen gespeicherte Anordnung oder die ursprüngliche, wenn Sie keine gespeichert haben. Dabei werden nur die Tabs zurückverschoben (und die Größen sowie das Minimierte vergessen): Ihre Texte, der Tab, den jeder Bereich anzeigt, und die Tabs von Erweiterungen bleiben erhalten, Letztere im ersten Bereich.

<a id="writing-the-next-part"></a>

## Den nächsten Teil schreiben

1. Klicken Sie auf **+** in der rechten unteren Ecke. Der Bereich *Anweisungen für den neuen Zug* öffnet sich.
2. Füllen Sie die Felder aus. Alle sind optional, aber das Modell braucht zumindest eine Richtung:

   | Feld | |
   |---|---|
   | **Schauplatz der Szene** | Wo und wann der Teil spielt, z. B. *Der Leuchtturm, eine stürmische Nacht im Spätherbst*. |
   | **POV-Figur** | Aus wessen Perspektive der Teil geschrieben wird. |
   | **Anwesende Figuren** | Wer in der Szene ist und in welchem Zustand. |
   | **Anweisungen** | Was in diesem Teil passieren soll. |

   *Schauplatz der Szene*, *POV-Figur* und *Anwesende Figuren* werden aus dem letzten Teil übernommen, sodass Sie nur ändern, was anders ist. *Anweisungen* ist jedes Mal zunächst leer.
3. Klicken Sie auf **Generieren**.

![Der Bereich „Anweisungen für den neuen Zug“](../../images/new-turn-instructions.png)

Der neue Teil erscheint am Ende und füllt sich, während das Modell ihn schreibt. Bei [Reasoning-Modellen](../inference-providers.md#reasoning-models) erscheint zuerst das Reasoning unter **Reasoning anzeigen**.

Während ein Teil generiert wird, wird die Schaltfläche **+** zu einer roten Schaltfläche **Stopp**. Beim Stoppen bleibt der bis dahin geschriebene Text als Teil erhalten.

<a id="while-a-part-is-generated"></a>

### Während ein Teil generiert wird

In den ersten Sekunden, während der Prompt aus dem Buch zusammengesetzt wird, wartet das ganze Buchfenster. Sobald das Modell zu schreiben beginnt, sind nur der neue Teil und die Teile davor gesperrt:

- **Der neue Teil** kann erst angefasst werden, wenn er fertig ist: keine Bearbeitung, kein Menü.
- **Die Teile davor** bleiben, wo sie sind: Sie können sie bearbeiten, mit Anmerkungen versehen und neu entwerfen, aber nicht löschen, zusammenführen oder verzweigen, und die Geschichte bleibt auf ihrem Zweig (kein Swipe, kein Wechsel des Zweigs). Eine Änderung an einem früheren Teil oder an der Lore erreicht den Teil, der gerade geschrieben wird, nicht: Sein Prompt war bereits zusammengesetzt. Sie zählt für das, was danach kommt.
- **Alles andere ist frei**: die Lore, die Einstellungen und der Prompt des Buchs, die Tabs der linken Leiste (Side Query, Handlungsbogen-Gliederung, Notizen ...), die Befehlsleiste. Eine Anfrage an das Modell wartet auf eine freie Verbindung des Modells, wenn die Generierung die einzige belegt.
- **Wartet**: ein zweiter Zug, Suchen und Ersetzen, ein Import in das Buch und das Massenlöschen. Die Tabs für den Baum und die Sicherungen warten ebenfalls.

Was das Fenster ausgraut, wird auch abgelehnt, wenn ein Befehl, ein Agent oder eine Erweiterung danach fragt: Marginalia nennt, was im Weg ist (*This is in use: …*).

**Das Verlassen des Buchs stoppt die Generierung.** Die Schaltfläche zum Verlassen fragt zuerst nach; *Ja* ist dasselbe wie **Stopp**: Was angekommen ist, bleibt erhalten. Das Schließen des Browser-Tabs bewirkt dasselbe, und der Browser fragt nach, bevor der Tab geschlossen oder neu geladen wird, während ein Teil generiert wird. Ein kurzer Netzwerkausfall oder ein für eine Minute zugeklappter Laptop gilt nicht als Verlassen: Die Seite kommt zurück und zeigt, was inzwischen angekommen ist.

Wenn das Modell einen Fehler zurückgibt (Server nicht erreichbar, falscher API-Schlüssel, Kontext zu lang ...), wird der Fehler angezeigt. Ist noch kein Text angekommen, bleibt die Geschichte, wie sie war: Ein neuer Teil oder Swipe wird entfernt, und ein neu generierter Teil bekommt seinen früheren Text zurück. Text, der bereits vor dem Fehler angekommen ist, bleibt erhalten, wie bei **Stopp**. Beheben Sie das Problem und generieren Sie erneut.

Wie die Felder in den Prompt gelangen, legt der [User Prompt](prompts.md#user-prompt) des Buchs fest. Mit dem Standard-User-Prompt erhält das Modell sie als *Current Location & Time*, *Point of View Character*, *Characters Currently Present / State* und *Plot Specifications for the Next Part*.

!!!
Der Text wird in Markdown geschrieben: `*italics*`, `**bold**`, `# Heading` und so weiter werden formatiert angezeigt. Ein Teil mit einer Überschrift `#` ist ein Kapitel für die Erweiterung [Chapter Marker](../extensions/chapter-marker.md).
!!!

<a id="drafting-the-instructions"></a>

### Die Anweisungen entwerfen

Sie wissen nicht, was als Nächstes passieren soll? **Anweisungen entwerfen** unter dem Feld *Anweisungen* des Bereichs lässt das Modell die Anweisungen an Ihrer Stelle schreiben, so wie Sie es tun würden. Es öffnet sich ein Fenster mit:

| | |
|---|---|
| **Vorgabe** | Worum es in dem Teil gehen soll: eine grobe Idee, eine Richtung („sie stellt ihn wegen des Briefs zur Rede“) oder gar nichts, dann führt das Modell die Geschichte dorthin weiter, wohin sie führt. Es beginnt mit dem, was Sie bereits in *Anweisungen* eingetippt haben. |
| **Plan der Geschichte** | Nur wenn etwas einen liefert. Die [Arc Outline](../extensions/arc-outline.md#drafting-the-instructions-for-the-current-chapter) tut das, mit den Daten des aktuellen Kapitels. Nur lesbar; das Modell folgt ihm. |

**Anweisungen entwerfen** startet das Modell und überträgt die Antwort fortlaufend in **Entworfene Anweisungen**, die Sie ändern oder leeren können, bevor Sie weitermachen; **Erneut entwerfen** versucht es noch einmal, **Stopp** behält, was angekommen ist. Nichts wird geändert, bis Sie auf **Als Anweisungen verwenden** klicken: Der Text ersetzt dann die *Anweisungen* des Bereichs (die anderen Felder werden nicht angerührt), und der Bereich öffnet sich wieder, bereit für **Generieren**.

Das Modell erhält die bisherige Geschichte (die ältere Geschichte als [Zusammenfassungen](summaries.md), wie bei einer Generierung), den Schauplatz der Szene, die POV-Figur und die anwesenden Figuren, die im Bereich stehen, die Lore des letzten Teils, Ihre letzten Anweisungen als Beispiele dafür, wie Sie sie schreiben, Ihre Vorgabe und den Plan. Es sieht nicht Ihre Lorebook-Einträge, die ein neuer Zug aktivieren würde. Die Anfrage ist der [Impersonate-Prompt](prompts.md#impersonate-prompt). Das Modell ist das des Buchs; das Entwerfen kostet Tokens wie jede Anfrage.

![Die Anweisungen des nächsten Zugs entwerfen](../../images/impersonate-dialog.png)

Dasselbe leistet der Befehl [`/impersonate`](../commands/index.md), der den Text zurückgibt. [Agenten](../agents.md) erhalten ihn nicht, sie schreiben die Geschichte mit eigenen Anweisungen.
<a id="the-settings-menu"></a>

## Das Einstellungsmenü

Das Einstellungsmenü (⚙) in der unteren Leiste fasst zusammen, was auf die ganze Geschichte wirkt. **Suchen und Ersetzen** steht ganz oben, der Rest befindet sich in Untermenüs
(auch auf dem Smartphone, abgesehen von den Einträgen, die es nur am Desktop gibt):

| Untermenü | Einträge |
|---|---|
| **Darstellung** | **Stile für Text ändern**, **Generierten Text hervorheben** und **Anmerkungen am Rand** (nur am Desktop, der letzte) |
| **Analyse** | **Einen Bereich von Abschnitten mit KI kommentieren**, **Zusammenfassungen erstellen**, **Lore-Notizen mit einem Agenten anfertigen**, **Automatische Anmerkungen**, **Phrasen-Beobachtungsliste**, **Tokens des Zweigs**, **Lore-Nutzung**, **Statistik** |
| **Import & Export** | **Importieren**, **Geschichte exportieren** (und die Einträge von Erweiterungen, die importieren oder exportieren, etwa **Anweisungen exportieren**) |
| **Bereinigung** | **Verlauf des Buchs löschen**, **Papierkorb des Verlaufs leeren**, **Massenlöschung** |
| **Layout** (nur am Desktop) | **Layout als meinen Standard speichern**, **Standardlayout wiederherstellen** |

Einträge, die [Erweiterungen](../extensions/index.md) mitbringen, stehen im passenden Untermenü oder am Ende des Menüs. Die Tasten für die Einträge findest du unter
*Settings → Keyboard shortcuts*, wo jeder Eintrag zusammen mit seinem Untermenü genannt wird (*Analyse › Statistik*). Die folgenden Abschnitte beschreiben, wo sich jeder Eintrag befindet.

<a id="the-part-menu"></a>

## Das Abschnittsmenü

Jeder Abschnitt hat oben rechts ein Menü (☰). **Bearbeiten**, **Änderungen verwerfen**, **Neu generieren**, **Variante**, **Überarbeiten**, **Verlauf** und **Bilder** stehen
direkt im Menü, **Löschen** ist der letzte Eintrag, und der Rest verteilt sich auf vier Untermenüs: **Anmerkungen** (*Abschnitt kommentieren*, *Mit KI kommentieren*), **Zusammenfassung**
(*Zusammenfassung generieren* / *Zusammenfassung anzeigen*, *Zusammenfassung löschen*), **Untersuchen** (*Prompt anzeigen*, *Prompts vergleichen*, *Token-Verbrauch*, *Lore-Nutzung*) und **Verzweigen & Zusammenführen** (*Geschichte verzweigen*,
*Mit dem vorherigen Abschnitt zusammenführen*). Ein Untermenü, das für den Abschnitt nichts enthält, wird nicht angezeigt. Der Reviewer fügt nach *Zusammenfassung* sein Untermenü **Prüfen** hinzu. Die Einträge:

| Eintrag | |
|---|---|
| **Bearbeiten** | Macht aus dem Text ein bearbeitbares Feld. **Speichern** (derselbe Menüeintrag) speichert ihn. Auch wenn du eine Generierung startest oder den Tab verlässt, werden offene Änderungen gespeichert. |
| **Änderungen verwerfen** | Nur während der Text bearbeitet wird: schließt das Feld, ohne zu speichern, und der Abschnitt behält den zuletzt gespeicherten Text. Wenn du den Text geändert hast, wirst du vorher gefragt. |
| **Neu generieren** | Schreibt den letzten Abschnitt neu und ersetzt dabei seinen Text. Nur beim letzten Abschnitt. |
| **Variante** | Schreibt eine weitere Version des letzten Abschnitts und behält die alte als eigenen Zweig. Nur beim letzten Abschnitt. Siehe [Zweige & Story-Baum](branches-and-story-tree.md#trying-another-version-of-the-last-part). |
| **Überarbeiten** | Lässt das Modell diesen Abschnitt nach deinen Anweisungen neu schreiben, bei jedem beliebigen Abschnitt, siehe [unten](#redrafting-a-part). Nicht während der Text bearbeitet wird. |
| **Verlauf (n)** | Die [Versionen des Textes](version-history.md) des Abschnitts, mit der Anzahl der Versionen: Vergleiche sie, stelle eine wieder her oder gib einer einen Namen. Nicht während der Text bearbeitet wird. |
| **Abschnitt kommentieren** | Legt eine [Notiz](annotations.md#making-an-annotation) zum ganzen Abschnitt an. Um einzelne Wörter zu kommentieren, markiere sie und klicke mit der rechten Maustaste (**Auswahl kommentieren**). |
| **Mit KI kommentieren** | Lässt ein Modell [den Abschnitt prüfen](annotations.md#letting-a-model-annotate) und Notizen vorschlagen. Nicht während der Text bearbeitet wird. Für mehrere Abschnitte auf einmal nutze **Einen Bereich von Abschnitten mit KI kommentieren** im Einstellungsmenü (⚙), und für jeden neuen Abschnitt **Automatische Anmerkungen** (siehe [Anmerkungen](annotations.md#annotating-every-new-part-automatically)). |
| **Geschichte verzweigen** | Beginnt ab diesem Abschnitt einen neuen Zweig, siehe [Zweige & Story-Baum](branches-and-story-tree.md#branching-from-an-earlier-part). |
| **Mit dem vorherigen Abschnitt zusammenführen** | Hängt den Text dieses Abschnitts an den davor an, siehe [unten](#merging-a-part-into-the-previous-one). Nicht beim ersten Abschnitt. |
| **Prompt anzeigen** | Zeigt genau den Prompt, der für diesen Abschnitt an das Modell gesendet wurde, in den Tabs *YAML*, *JSON* und *Roh*. |
| **Token-Verbrauch** | Zeigt, wie der Kontext des Modells für diesen Abschnitt genutzt wurde: ein Diagramm der Bereiche des Prompts (Anweisungen des Modells, Lore, die Bilder der Lore, Zusammenfassungen, bisherige Geschichte, deine Anweisungen, für die Antwort freigehaltener Platz) und die Größe jeder an das Modell gesendeten Nachricht. Wenn ein Teil der Geschichte nicht hineingepasst hat, steht dort, wie viele Abschnitte weggelassen wurden. Abschnitte, die geschrieben wurden, bevor dies erfasst wurde, haben kein Diagramm. |
| **Lore-Nutzung** | Listet die Einträge des [Lorebooks](../lorebooks/index.md) auf, die in den Prompt dieses Abschnitts eingeflossen sind, mit den Tokens, die jeder gekostet hat, und dem, wodurch er gefunden wurde (durch den Prompt oder durch den Inhalt eines anderen Eintrags, wenn das Lorebook tiefer sucht). Bei Abschnitten, die von Hand getippt, vor Einführung dieser Erfassung oder für ein Buch ohne Lorebook geschrieben wurden, steht dort, dass nichts erfasst wurde. Für das ganze Buch nutze **Lore-Nutzung** im Einstellungsmenü (⚙), siehe [unten](#which-lore-entries-were-used). |
| **Bilder** | Fügt dem Abschnitt Bilder hinzu, siehe [Bilder](#images). |
| **Zusammenfassung generieren** / **Zusammenfassung anzeigen** | Fasst die Geschichte bis zu diesem Abschnitt zusammen oder zeigt die Zusammenfassung an, siehe [Zusammenfassungen](summaries.md). |
| **Zusammenfassung löschen** | Entfernt die Zusammenfassung dieses Abschnitts. Bei einer [Meta-Zusammenfassung](summaries.md#meta-summaries) wirst du gefragt, ob sie aufgelöst oder vollständig gelöscht werden soll. |
| **Löschen** | Löscht den Abschnitt, siehe [unten](#deleting-a-part). |

*Neu generieren* und *Variante* verwenden die Details des Zugs des letzten Abschnitts (siehe [unten](#turn-details)). Wenn etwas anderes
passieren soll, bearbeite diese zuerst.

![Das Menü eines Abschnitts mit geöffnetem Untermenü Untersuchen](../../images/story-part-menu.png)

![Token-Verbrauch eines Abschnitts](../../images/token-usage.png)

<a id="part-metadata"></a>

## Metadaten eines Abschnitts

Neben jedem Abschnitt:

| | |
|---|---|
| **Order #n \| DB ID: m** | Die Position des Abschnitts im Zweig und seine ID in der Datenbank. |
| **Modell** | Der Inferenzanbieter, der den Abschnitt geschrieben hat. |
| **Tokens: x (y)** | `x` Tokens Text im Abschnitt, `y` Tokens in dem Prompt, der ihn erzeugt hat. |
| **Wörter** | Wörter im Abschnitt. |
| **Details des Zugs** | Die Anweisungen, nach denen der Abschnitt geschrieben wurde. |

<a id="turn-details"></a>

### Details des Zugs

**Details des Zugs** öffnet *Schauplatz der Szene*, *POV-Figur*, *Anwesende Figuren* und *Anweisungen*, nach denen der Abschnitt
geschrieben wurde. Beim letzten Abschnitt kannst du sie ändern (Änderungen werden sofort gespeichert), und sie werden von *Neu generieren* und
*Variante* verwendet. Bei früheren Abschnitten sind sie schreibgeschützt.

![Details des Zugs eines Abschnitts](../../images/turn-details.png)

<a id="editing-the-text"></a>

## Den Text bearbeiten

Generierten Text darfst du beliebig ändern. Wähle **Bearbeiten** im Abschnittsmenü, ändere den Text und wähle **Speichern**. Bearbeitete
Abschnitte werden so an das Modell gesendet, wie du sie bearbeitet hast.

Wenn du einen Abschnitt bearbeitest, den eine [Zusammenfassung](summaries.md) abdeckt, ist diese Zusammenfassung danach veraltet; Marginalia bemerkt das bei der nächsten
Generierung und verwirft die Zusammenfassung. Damit dich das nicht überrascht, prüft **Speichern** zuerst den neuen Text: Würde
er Zusammenfassungen veralten lassen, nennt ein Fenster deren Anzahl und bietet **Zurück zur Bearbeitung** an (nichts wird gespeichert, der Editor bleibt
mit deinem Text geöffnet), **Trotzdem speichern** (die Zusammenfassungen veralten) und **Speichern und Zusammenfassungen neu validieren** (der Text wird
gespeichert und die Zusammenfassungen bleiben gültig, für Änderungen, die nichts an deren Aussage ändern, etwa bei einem Tippfehler). Geprüft wird bei
**Speichern** (Menü, Tastenkürzel und Schaltfläche des Editors); beim automatischen Speichern, zum Beispiel wenn du eine Generierung
bei geöffnetem Editor startest, wird nicht nachgefragt.

<a id="keyboard-shortcuts"></a>

## Tastenkürzel

An einem Computer (das [Smartphone-Layout](../phone.md) hat keine) lässt sich der Schreibablauf mit der Tastatur steuern:

| Taste | |
|---|---|
| `+` | Öffnet das Panel *Anweisungen für den neuen Zug* mit dem Cursor in *Anweisungen*. |
| `Ctrl+Enter` | Generiert aus dem geöffneten Panel. `Esc` schließt es; die Tastatur wirkt dann wieder auf die Geschichte. |
| `Ctrl+.` | Stoppt die laufende Generierung. |
| `s` / `r` | **Variante** / **Neu generieren** für den letzten Abschnitt. |
| `e` | Öffnet den Editor des Abschnitts, der auf dem Bildschirm am besten sichtbar ist (den letzten Abschnitt, wenn keiner sichtbar ist). |
| `Ctrl+S` | Speichert den Abschnitt, der gerade bearbeitet wird (auch während der Cursor in seinem Text steht). |
| `/` | Setzt den Cursor in die Befehlsleiste (vorher wird der Tab mit der Geschichte angezeigt). |
| `Ctrl+Shift+F` | Öffnet den Tab *Gliederung* und setzt den Cursor in die Suche des Zweigs (`Enter` / `Shift+Enter` springen zum nächsten / vorherigen Treffer). |
| `Ctrl+Shift+H` | Öffnet das Fenster *Suchen und Ersetzen* des Buchs. |
| `a` | **Auswahl kommentieren**: legt eine Notiz zu dem in einem Abschnitt markierten Text an. |
| `Alt+PageDown` / `Alt+PageUp` | Zeigt den nächsten / vorherigen Tab; dabei werden die Tabs aller Bereiche in der Reihenfolge des Layouts durchlaufen und danach wieder von vorn. |

Eine Taste ohne `Ctrl`, `Alt` oder `Meta` (etwa `+`, `s`, `r`, `e`, `a`, `/`) wirkt nur, wenn kein Textfeld den Fokus hat, sodass sie
dir nie beim Tippen in die Quere kommt. Die Tastenkürzel funktionieren im Story-Tab des geöffneten Buchs und nicht, solange ein anderes Fenster
darüber geöffnet ist. Die Schaltflächen zeigen ihre Taste im Tooltip, und das Menü des letzten Abschnitts zeigt sie hinter *Bearbeiten*, *Neu generieren* und *Variante*. Auf einem Mac funktioniert `Cmd` dort, wo eine Taste `Ctrl` angibt (sofern du diese `Cmd`-Taste nicht einer anderen Aktion zugewiesen hast). Du kannst jede Taste unter
[Settings → Keyboard shortcuts](../account.md#keyboard-shortcuts) ändern.
<a id="deleting-a-part"></a>

## Einen Abschnitt löschen

**Löschen** entfernt den Abschnitt aus der Geschichte. Die Abschnitte, die auf ihn folgten, bleiben erhalten und schließen an den Abschnitt davor an. Löschst du also einen Abschnitt mitten in der Geschichte, wird er einfach herausgenommen. Löschst du den letzten Abschnitt, wird der Abschnitt davor zum neuen Ende des Zweigs.

<a id="deleting-many-parts-at-once"></a>

### Viele Abschnitte auf einmal löschen

Im Einstellungsmenü (⚙) findest du **Massenlöschung**. Schaltest du sie ein, erscheint links an jedem Abschnitt ein Kontrollkästchen und unter der Geschichte eine Leiste mit der Anzahl der angehakten Abschnitte und der Schaltfläche **Löschen**. Hake die Abschnitte an, die du loswerden möchtest (die Häkchen bleiben beim Scrollen erhalten, denn die Geschichte lädt immer nur einen Ausschnitt der Abschnitte). Ein **Shift + Klick** auf ein Kontrollkästchen hakt alle Abschnitte zwischen diesem und dem zuvor angeklickten an (oder ab). Ein angehakter Abschnitt ist rot getönt. Drücke dann **Löschen**: Nach einer Bestätigung werden die Abschnitte nacheinander gelöscht, begleitet von einem Fortschrittsbalken, der sich nicht anhalten lässt. Sie werden genauso gelöscht wie ein einzelner Abschnitt: Die Abschnitte, die auf einen gelöschten folgten, schließen an den Abschnitt davor an, und die gelöschten Abschnitte wandern in den Papierkorb. Danach wird die Geschichte wieder angezeigt und die Massenlöschung ist ausgeschaltet. **Abbrechen** in der Leiste oder ein erneutes Wählen von **Massenlöschung** schaltet sie aus, ohne etwas zu löschen. Auch das Starten einer Generierung schaltet sie aus. Ein angehakter Abschnitt, an dem gerade ein Fenster oder eine Übersetzung arbeitet, bleibt in der Geschichte, und Marginalia sagt dir, was ihn belegt.

![Massenlöschung mit einigen angehakten Abschnitten](../../images/story-mass-delete.png)

<a id="redrafting-a-part"></a>

## Einen Abschnitt überarbeiten

**Neu generieren** und **Variante** wirken nur auf den letzten Abschnitt und schreiben ihn von Grund auf neu. **Überarbeiten** funktioniert bei jedem Abschnitt, auch bei einem alten mitten in der Geschichte, und behält bei, was du nicht ändern lassen möchtest. Wähle **Überarbeiten** im Menü des Abschnitts:

1. Schreibe in **Anweisungen für die Überarbeitung**, was sich ändern soll: *mehr Dialog zwischen den beiden einfügen*, *den Kampf länger machen*, *die Erklärung der Karte entfernen*, *das Ende so lassen, wie es ist*. Bleiben die Anweisungen leer, wird der Abschnitt mit denselben Ereignissen neu geschrieben.
2. Wähle **Länge**, wenn der Abschnitt **Kürzer** oder **Länger** werden soll (voreingestellt ist **Gleiche Länge**): Hinter deine Anweisungen wird dann ein Satz gesetzt, der das verlangt (siehe [Redraft Shorter Prompt und Redraft Longer Prompt](prompts.md#redraft-shorter-and-longer)).
   Wähle **Überarbeiten**. Der Text läuft nach und nach in **Überarbeiteter Text** ein; **Stopp** beendet das vorzeitig. Wähle **Erneut überarbeiten** für einen weiteren Versuch, gern auch mit anderen Anweisungen. **Unterschiede** zeigt Wort für Wort, was sich gegenüber dem Abschnitt geändert hat.
   Hat der Abschnitt offene [Anmerkungen](annotations.md), gibt **Deal with the open annotations of the part** (anfangs angehakt) diese ebenfalls an das Modell weiter, und **Anwenden** markiert sie als erledigt.
3. Der überarbeitete Text ist ein Feld, das du noch bearbeiten kannst (über das Symbol in seiner Ecke wächst es, bis der ganze Text hineinpasst), und **Unterschiede** berücksichtigt deine Änderungen. **Anwenden** ersetzt den Text des Abschnitts durch ihn; **Schließen** verwirft ihn. Vor **Anwenden** ändert sich nichts am Buch.

![Das Überarbeitungsfenster: die Anweisungen, der neue Text und die Unterschiede](../../images/redraft-dialog.png)

Das Modell erhält die [Überarbeitungs-Prompts](prompts.md#redraft-prompt): den Abschnitt, deine Anweisungen, die Geschichte vor dem Abschnitt (die ältere Geschichte als [Zusammenfassungen](summaries.md), wo es gültige gibt, den Rest als Text, wobei der neueste Teil Vorrang hat, wenn nicht alles hineinpasst), so viel von der Geschichte nach dem Abschnitt, wie hineinpasst (bis zu einem Viertel des Platzes), das Hintergrundwissen, das die Lorebooks diesem Abschnitt jetzt geben (für den Zug des Abschnitts neu ermittelt, sodass die Änderung eines Eintrags in die Überarbeitung einfließt; das Wissen, mit dem der Abschnitt geschrieben wurde, wird nur verwendet, wenn das Buch kein Lorebook hat), Erzählperspektive, Zeitform und Stil des Buches sowie Schauplatz, Perspektivfigur, anwesende Figuren und Anweisungen des Zugs, aus dem der Abschnitt stammt. Die Geschichte nach dem Abschnitt ist dabei, damit der neue Text weiterhin in sie hineinführt: Ereignisse, auf die sich die folgenden Abschnitte stützen, sollten erhalten bleiben.

Der Abschnitt behält seinen Platz, seine Zusammenfassung, seine Bilder und die Angaben dazu, wie er generiert wurde; der Text, seine Wörter und Tokens werden ersetzt, und der Abschnitt gilt als bearbeitet. Die Überarbeitung anzuwenden ist eine Bearbeitung wie **Speichern** im Editor. [Zusammenfassungen](summaries.md), die den alten Text beschreiben, sind danach also veraltet, und Marginalia sagt dir, wie viele es sind. Eine Zusammenfassung am Abschnitt selbst gehört dazu.

Wenn eine Zusammenfassung den Abschnitt beschreibt (der Abschnitt hat eine, oder ein neuerer Abschnitt des Zweigs), bietet das Fenster das Kontrollkästchen **Revalidate the summaries this redraft makes outdated**, das anfangs nicht angehakt ist. Hake es an, wenn die Zusammenfassungen noch das Richtige aussagen (die Überarbeitung hat die Formulierung geändert, nicht das Geschehen): **Anwenden** berechnet dann ihren Hash neu, und sie bleiben gültig. Lass es frei, wenn sich die Ereignisse geändert haben, und erstelle die Zusammenfassungen neu.

Das Fenster blockiert die Geschichte nicht, siehe [Neben dem Fenster arbeiten](#working-beside-the-redraft-and-annotation-windows).

<a id="working-beside-the-redraft-and-annotation-windows"></a>

### Neben den Fenstern für Überarbeitung und Anmerkungen arbeiten

Am Computer stehen die Fenster **Überarbeiten** und **Mit KI kommentieren** rechts neben der Geschichte, und diese bleibt benutzbar: Du kannst lesen, scrollen und die Geschichte bearbeiten, während das Modell schreibt. Ziehe ein Fenster an seiner Titelleiste, um es zu verschieben, oder an seinem Rand, um seine Größe zu ändern. Der Pfeil (⌄) in der Titelleiste klappt ein Fenster in das [Feld der laufenden Vorgänge](#the-panel-of-the-runs) unten links auf der Seite ein: Das Modell arbeitet weiter, **Öffnen** (oder ein Klick auf den Eintrag) holt das Fenster zurück, und **Stopp** hält das Modell an (sobald es fertig ist, schließt **Schließen** das Fenster). Auf dem Smartphone verdecken die Fenster weiterhin die Geschichte, lassen sich aber genauso einklappen.

![Das Überarbeitungsfenster neben der Geschichte, während das Modell schreibt, und der Vorgang im Feld unten links](../../images/redraft-beside-story.png)

**Schließen und Stopp sind zweierlei.** Das **Stopp** im Fenster selbst hält das Modell an, und das Fenster bleibt mit dem, was angekommen ist, stehen. **Schließen**, während das Modell arbeitet, hält es nicht an: Das Fenster klappt in das Feld ein, und das Modell arbeitet in seiner Warteschlange weiter; seine Antwort steht im Fenster, wenn du es wieder öffnest. Schließt du ein Fenster, dessen Modell fertig ist, oder wählst du dafür im Feld **Schließen**, ist es weg; wenn du das Buch oder den Browser-Tab schließt, wird auch ein eingeklapptes Fenster angehalten. Dasselbe gilt für die anderen Fenster, die auf ein Modell warten: eine **Zusammenfassung** (sowie *Zusammenfassungen erstellen*, *Rewrite all summaries*), den [Reviewer](../extensions/reviewer.md), die Buchbeschreibung, die Generatoren für Hintergrundwissen und Gliederung, die Bild- und Manga-Generatoren und den Persona-Schreiber von Beta Readers. Die Fenster *Studio* und *Convert* des Hörbuchs blockieren die Seite ebenfalls nicht; sie zu schließen hat die Umwandlung noch nie angehalten.

Solange ein Fenster zu einem Abschnitt geöffnet (oder eingeklappt) ist, zeigt der Abschnitt neben seinem Menü an, was gerade mit ihm geschieht (*Redrafting · The book*), und **Neu generieren**, **Variante**, **Überarbeiten**, **Mit KI kommentieren**, **Merge into previous** und **Löschen** sind für diesen Abschnitt abgeschaltet, damit dem Fenster sein Abschnitt nicht verloren geht. Den Abschnitt zu bearbeiten bleibt möglich. Wenn du das Buch schließt, werden seine Fenster geschlossen und deren Modelle angehalten. Ein Abschnitt, an dem ein [Übersetzer](../extensions/real-language-translator.md) arbeitet, zeigt auf dieselbe Weise *Die Rede des Abschnitts wird übersetzt ...* an, und zwei Übersetzer arbeiten nie gleichzeitig an einem Abschnitt: Der zweite meldet, dass der Abschnitt gerade in Benutzung ist.

- Wenn du eine Überarbeitung des ganzen Abschnitts **anwendest** und der Abschnitt nach dem Öffnen des Fensters geändert wurde (du hast ihn inzwischen bearbeitet), fragt Marginalia zuerst nach: **Unterschiede** vergleicht dann den Abschnitt in seinem jetzigen Zustand mit der Überarbeitung, sodass du siehst, was das Anwenden ersetzen würde; wähle **Trotzdem anwenden** oder **Abbrechen**. Eine Überarbeitung, die [sich selbst anwendet](annotations.md#annotating-every-new-part-automatically), tut das nicht, wenn der Abschnitt geändert wurde: Stattdessen wartet das Fenster auf dich.
- Wurde der Abschnitt gelöscht, bevor du die Überarbeitung **anwendest** oder die Anmerkungen hinzufügst, teilt das Fenster dir das mit, schreibt nichts und schließt sich.
<a id="the-panel-of-the-runs"></a>

### Das Panel der Läufe

Alles, was gerade mit einem Modell an Ihren Büchern arbeitet, wird unten links auf jeder Seite aufgelistet: eine Generierung, eine
Überarbeitung oder eine Annotation, eine Übersetzung durch den Übersetzer [Real Language](../extensions/real-language-translator.md) oder
[Conlang](../extensions/conlang-translator.md), eine Neufassung der Zusammenfassungen, der Knowledge Tracker beim Lesen der Geschichte, eine [Audiobook](../extensions/audiobook.md)-Umwandlung, ein Befehl der
Befehlsleiste, der eine Weile dauert (*Anweisungen entwerfen*, eine Zusammenfassung ...: Sein Fenster steht an der Seite und lässt sich wie die anderen einklappen), ein
[Agent](../agents.md) bei der Arbeit. Auch die
Fenster, in denen Sie auf eine Antwort warten, werden aufgeführt, solange das Modell antwortet: **Impersonate**, der Hilfe-Assistent, eine schnelle
Übersetzung, der Conlang-Designer, ein Chat von Side Query (und das Benennen seines Tabs), Beta Readers oder der Plot-Assistent. Das Panel listet Ihre
Läufe von **allen Ihren offenen Seiten** auf (ein anderer Tab, das Telefon), nicht nur die auf dieser Seite gestarteten. Läuft nichts, wird nichts angezeigt.
Das Fenster der Knowledge und State Tracker ist ebenfalls ein Eintrag des Panels: Wird es geschlossen, während das Modell arbeitet, klappt es sich dort ein.

![Das geöffnete Panel der Läufe: die darin eingeklappte Überarbeitung, mit dem Ende des Modelltextes, Öffnen und Stopp](../../images/runs-panel.png)

- **Zugeklappt** ist es eine kleine Leiste: der erste Lauf, wie viele weitere es gibt (*Translating the speech of the part... · 2 more*) und ein laufender Balken,
  während ein Modell arbeitet. Klicken Sie darauf, um die Liste zu öffnen; sie öffnet sich von selbst, wenn Sie ein Fenster darin einklappen.
- **Aufgeklappt** zeigt jeder Lauf, was er tut, das Buch, wie lange er schon läuft, worauf er wartet und das Ende dessen, was das Modell schreibt:
  - *Waiting for the model: 2 requests before this one*, wenn das Modell mit anderen Anfragen beschäftigt ist (siehe
    *Verbindungen* unter [Inference providers](../inference-providers.md));
  - *Das Modell denkt nach ...* oder *Das Modell schreibt ...*, darunter das Ende seiner Überlegungen oder seiner Antwort;
  - *Wartet auf dich*, wenn der Lauf auf eine Entscheidung von Ihnen wartet (eine Überarbeitung zum Anwenden, ein Vorschlag des Knowledge Tracker zum Prüfen,
    die Frage des Prompt Inspector vor einer Generierung, ein Befehl des Plot-Assistenten, den Sie erlauben müssen).
- **Pausieren** (bei dem, [was auf einen generierten Teil folgt](#what-follows-a-generated-part), und beim **Automatisch schreiben** des Planers) lässt
  den laufenden Schritt zu Ende gehen und hält den Lauf dann vor dem nächsten Schritt an: *Pausiert nach diesem Schritt*, solange der Schritt arbeitet, danach
  *Paused, goes on at ...* (oder *Pausiert, bis Sie fortsetzen*). **Fortsetzen** lässt ihn weiterlaufen.

  ![Ein pausierter Lauf von Automatisch schreiben im Panel der Läufe, mit Fortsetzen und Stopp](../../images/runs-panel-paused.png)
- **Stopp** bricht den Lauf ab, wo auch immer er gestartet wurde. **Öffnen** oder ein Klick auf den Eintrag zeigt ein eingeklapptes Fenster wieder an (nur auf der
  Seite, auf der es geöffnet wurde) oder den Lauf selbst; wartet der Lauf auf Sie, heißt die Schaltfläche **Prüfen**. Ein Lauf des Knowledge Tracker öffnet sein
  Buch auf dieser Seite (wenn hier kein anderes Buch offen ist; andernfalls werden Sie gebeten, dieses zuerst zu schließen), wechselt zum Tab Wissen
  und zeigt die Prüfung an. Das **Stopp** eines Agenten pausiert ihn. **Schließen** schließt ein Fenster endgültig (und stoppt sein Modell).
- **Was beendet ist**, bleibt zwei Stunden lang in der Liste, unterhalb der laufenden Einträge, mit dem Ergebnis (*Abgeschlossen*, *Fehlgeschlagen*) und der Dauer: eine
  Übersetzung, Zusammenfassungen, was auf einen Teil gefolgt ist, die Sitzung eines Agenten, ein Import, Arbeit, die weiterlief, nachdem Sie ihre Seite verlassen hatten. **Schließen**
  entfernt den Eintrag aus der Liste. Eine Generierung der Geschichte und die von Ihnen gestoppten Läufe werden nicht aufbewahrt.
- Am Computer können Sie das Panel an seinem Griff (⋮ links) verschieben; es bleibt in diesem Browser dort, wo Sie es lassen. In der unteren Hälfte
  der Seite wächst es beim Öffnen nach oben, wie in seiner Ecke, und es bleibt immer innerhalb der Seite. Steht es dort, wo sich der runde
  Knopf des [Hilfe-Assistenten](../administration/help-assistant.md) befindet (bei einem geöffneten Buch sind beide in der unteren linken Ecke), weicht der Knopf zur Seite
  und kehrt zurück, sobald der Platz frei ist.

Wenn ein von Ihnen gestarteter Lauf endet, nachdem seine Seite geschlossen wurde, sendet eine andere Ihrer offenen Seiten seine [Benachrichtigung](../account.md#notifications)
(bei den Läufen, die eine haben, etwa bei der Neufassung der Zusammenfassungen).

**Was abgelehnt wird, während etwas läuft.** Der nächste Teil wird nicht generiert, solange ein Fenster zur [Überarbeitung](#redrafting-a-part) des Buches
offen ist (schließen Sie es oder wenden Sie die Überarbeitung zuerst an) oder während ein Befehl der Befehlsleiste gleich etwas generiert. Ein Teil wird nicht mit dem Teil
davor zusammengeführt, während ein Fenster oder eine Übersetzung an diesem arbeitet, und Suchen und Ersetzen lässt den Teil aus, den eine Generierung gerade schreibt (er wird
als übersprungen gezählt). Ein [Agent](../agents.md) startet nicht auf einem Buch, das in einem Fenster geöffnet ist oder an dem etwas anderes arbeitet. Wenn
mehrere Läufe auf ein Modell warten, kommt Ihre nächste Generierung vor der Annotation, der Übersetzung oder dem Audio des Teils davor an die Reihe.

<a id="redrafting-only-a-passage"></a>

### Nur eine Passage überarbeiten

Um einige Sätze neu zu schreiben und den Rest des Teils unverändert zu lassen, markieren Sie sie im Text des Teils und **klicken Sie mit der rechten Maustaste** (auf
dem Telefon: lange drücken): Das Menü enthält **Auswahl überarbeiten**. (Das Menü ☰ des Teils bietet diese Funktion nicht an, da beim Öffnen in
manchen Browsern die Markierung verloren gehen kann.) Das Fenster funktioniert wie oben, mit zwei Unterschieden: Es zeigt den **Ausgewählter Text**, und die
Überarbeitung ist nur der Text, der ihn ersetzt. Das Modell erhält den ganzen Teil mit markierter Auswahl sowie die Geschichte und die Lore
darum herum, sodass sich die neue Passage an die Sätze davor und danach anfügt. **Unterschiede** vergleicht die Auswahl mit dem
überarbeiteten Text; **Anwenden** setzt den überarbeiteten Text an die Stelle der Auswahl und behält den Rest des Teils bei, einschließlich des
Leerzeichens oder Zeilenumbruchs an den Rändern der Auswahl. Bei offenen [Annotationen](annotations.md) bietet das Kontrollkästchen nur diejenigen an,
deren Passage sich mit der Auswahl überschneidet. Wurde der Teil geändert, nachdem Sie den Text markiert haben (in einem anderen Fenster), verweigert **Anwenden** die Übernahme,
und Sie markieren ihn erneut. Während der Teil bearbeitet wird, wird die Auswahl im Editor verwendet, und die Bearbeitung wird zuerst gespeichert.


<a id="what-follows-a-generated-part"></a>

### Was auf einen generierten Teil folgt

Wenn ein von Ihnen generierter Teil (von der Seite oder der Befehlsleiste aus) fertig ist, kann das Buch von selbst noch mehr damit tun, in dieser Reihenfolge:

1. **Kommentieren**: Die [automatische Annotation](annotations.md#annotating-every-new-part-automatically) prüft den Teil.
2. **Phrasen markieren**: Die [Beobachtungsliste für Phrasen](annotations.md#watching-for-phrases) annotiert die Phrasen, die sie findet (ohne Modell).
3. **Überarbeiten**: Der Teil wird neu geschrieben, um die Anmerkungen zu berücksichtigen.
4. **Übersetzen**: Die Übersetzer [Real language](../extensions/real-language-translator.md) und [Conlang](../extensions/conlang-translator.md) übersetzen seine wörtliche Rede.
5. **Wissen** und **Zustand**: Der [Knowledge Tracker](../extensions/knowledge-tracker.md) und der [State Tracker](../extensions/state-tracker.md) lesen ihn, beide gleichzeitig.
6. **Audio**: [Audiobook](../extensions/audiobook.md) macht daraus Audio.

Es laufen nur die Schritte, die im Buch eingeschaltet sind. Sie laufen auf dem Server, sodass die Seite geschlossen werden kann, und sie bilden einen Eintrag im
[Panel der Läufe](#the-panel-of-the-runs): *After part 14: Kommentieren ✓ · Überarbeiten … · Übersetzen*, mit dem Text des Modells und einem
**Stopp**. Was den Text ändert, kommt zuerst, damit der Tracker und das Audio den endgültigen Text erhalten. Ein Schritt, der auf Sie wartet (Anmerkungen oder eine Überarbeitung
zur Auswahl), öffnet sein Fenster, und der Eintrag hat **Prüfen**, um es auf einer anderen Seite zu öffnen.

- **Pausieren** am Eintrag lässt den laufenden Schritt zu Ende gehen und hält den nächsten zurück, zum Beispiel um nach der
  Annotation Anmerkungen zu korrigieren oder hinzuzufügen, bevor die Überarbeitung läuft. Der Eintrag zeigt *Paused, goes on at ...*; **Fortsetzen** lässt ihn sofort weiterlaufen. Nach den
  Minuten von **Minuten, die ein pausierter Lauf wartet** in [Ihren Einstellungen](../account.md#general-settings) (15, sofern Sie das nicht ändern) läuft er von
  selbst weiter; bei 0 wartet er, bis Sie **Fortsetzen** drücken. **Stopp** funktioniert auch während der Pause, und die Pause gilt wie alles Übrige auf dem Server:
  Das Schließen der Seite ändert nichts.
- **Stopp**, das Schließen eines Fensters, das auf Sie wartet, oder ein fehlgeschlagener Schritt beendet die Abfolge an dieser Stelle: Was erledigt ist, bleibt, der Rest wird nicht ausgeführt, und eine
  Meldung nennt, was noch offen ist und von Hand zu erledigen wäre (jeder Schritt hat eine eigene Aktion am Teil).
- Während die **Überarbeitung** läuft, kann der nächste Teil nicht generiert werden (Sie erfahren, welcher Lauf das verhindert); während die anderen Schritte laufen, ist es möglich.
- Der Teil kann erst gelöscht werden, wenn sein Text endgültig ist; wird er erneut generiert, endet, was auf seine frühere Fassung folgte.
- Ein [Agent](../agents.md) führt diese Schritte mit seinen eigenen Befehlen aus: Auf einen von einem Agenten generierten Teil folgt nichts.
<a id="merging-a-part-into-the-previous-one"></a>

## Einen Abschnitt mit dem vorherigen zusammenführen

Ein Modell, das mitten im Satz aufgehört hat (Antwortlimit, abgebrochene Verbindung), lässt sich nicht zuverlässig anweisen, denselben Text „fortzusetzen“. Schreiben Sie stattdessen den nächsten Abschnitt (*mach dort weiter, wo der letzte Abschnitt aufgehört hat*) und verbinden Sie die beiden mit **Mit dem vorherigen Abschnitt zusammenführen** im Menü des zweiten. Daraufhin öffnet sich eine Überprüfung:

- **Texte verbinden mit**: eine Leerzeile, ein Zeilenumbruch, ein Leerzeichen oder nichts. Die Vorauswahl richtet sich nach dem Ende des vorherigen Textes: ein neuer Absatz nach einem Text, der mit einem vollständigen Satz endet, ein Leerzeichen nach einem abgeschnittenen.
- Die **scene setting**, **POV-Figur**, **present characters** und **instructions** beider Züge, zusammengefasst in Feldern, die Sie bearbeiten können. Was die beiden Züge am Anfang gemeinsam haben, bleibt nur einmal erhalten („Schreib das Duell. Fasse dich kurz“ und „Schreib das Duell. Lass es regnen“ ergeben den ersten Text und in der nächsten Zeile „Lass es regnen“).
- **Daten**: was die beiden Abschnitte speichern, Wert für Wert (zum Beispiel die [Variablen](../templates/macros.md) der Geschichte und die Daten von Erweiterungen), jeweils mit der Angabe, ob der Wert gleich oder verschieden ist oder nur bei einem der Abschnitte vorkommt. Der zusammengeführte Abschnitt behält den Wert des **späteren Abschnitts** (dort steht die Geschichte jetzt), sofern Sie nicht den Wert des vorherigen Abschnitts wählen oder den Wert weglassen. Gleiche Werte sind ausgeblendet, solange Sie sie nicht anzeigen lassen.

![Die Überprüfung, bevor ein Abschnitt mit dem vorherigen zusammengeführt wird](../../images/part-merge-dialog.png)

Der vorherige Abschnitt behält seinen Platz, seine Zusammenfassung und die Angaben dazu, wie er generiert wurde (Prompt, Modell, Zeiten). Er erhält den verbundenen Text sowie die verbundenen Überlegungen und Bilder, und seine Wörter und Tokens werden neu gezählt. Der eingegliederte Abschnitt wird gelöscht (er liegt im [Papierkorb](../trash.md)), und was auf ihn folgte, schließt nun an den vorherigen Abschnitt an. Zusammenfassungen, die beide Abschnitte abdecken, sind danach veraltet, wie nach einer Bearbeitung. Der [Verlauf](version-history.md#backups-copies-and-the-trash) des eingegliederten Abschnitts wird entfernt, und der verbleibende Abschnitt führt den verbundenen Text als Version **Zusammengeführt**. Ein Abschnitt kann nicht zusammengeführt werden, wenn er der erste Abschnitt des Buches ist oder wenn der Abschnitt davor noch andere Fortsetzungen hat (Varianten des Abschnitts): Löschen Sie diese oder machen Sie daraus zuerst einen Zweig.

<a id="images"></a>

## Bilder

Ein Abschnitt kann Bilder enthalten: eine Karte, ein Figurenporträt, eine Illustration. Wählen Sie im Menü des Abschnitts **Bilder**, um die Liste seiner Bilder zu öffnen.

![Der Dialog „Bilder“ eines Abschnitts](../../images/images-dialog.png)

- **Bild hinzufügen** (oder eine Datei darauf ziehen) lädt ein PNG-, JPEG-, GIF- oder WebP-Bild mit bis zu 10 MB hoch. WebP-Bilder werden beim Hochladen in PNG umgewandelt, weil Word- und PDF-Dateien kein WebP enthalten können.
- **Bildunterschrift** wird unter dem Bild angezeigt. Sie kann leer bleiben.
- **Position im Abschnitt** ist ein 3x3-Raster. Die Spalte steht für die Seite des Textes (links, Mitte, rechts), die Zeile für die Stelle darin: Oben bedeutet vor dem Text, Mitte mitten im Text, unten nach dem Text. Klicken Sie zur Auswahl auf ein Feld.
- **Text umfließt das Bild** lässt den Text um das Bild herumlaufen statt nur darüber und darunter. Links oder rechts läuft der Text neben dem Bild. In der mittleren Spalte steht der Text auf beiden Seiten: Einige Textblöcke (etwa 400 Zeichen, mindestens zwei Blöcke) in dieser Zeile werden zu zwei Spalten, der erste Teil links vom Bild und der Rest rechts, sodass man den Text in der linken Spalte nach unten liest und in der rechten weiterliest. Zwei Bilder an derselben Stelle stehen übereinander zwischen den Spalten. Wenn der Text keinen Platz für zwei Spalten bietet (nur ein Absatz, oder die Blöcke sind schon durch den Bereich darüber belegt), steht das Bild zentriert als eigener Block.
- **Breite** ist die Breite des Bildes in Prozent der Textbreite. **Automatisch** behält die Größe des Bildes bei (nie breiter als der Text; ein Bild mit Text auf beiden Seiten hat 30 %). Ein Bild, neben dem der Text läuft, ist höchstens 60 % breit, eines mit Text auf beiden Seiten höchstens 40 %, damit dem Text etwas Platz bleibt. Die Höhe richtet sich nach den Proportionen des Bildes.
- Die Schaltfläche mit dem Papierkorb entfernt das Bild aus dem Abschnitt.

![Die Position eines Bildes: in der Mitte, vom Text umflossen](../../images/images-position.png)

**Vorschau wie im Viewer** (eine Schaltfläche im Dialog und derselbe Eintrag im Menü des Abschnitts, wenn dieser Bilder hat) zeigt den Abschnitt so, wie der [Viewer](publishing.md) ihn darstellt, mit dem Textstil des Buches: die Bilder dort, wo Sie sie platziert haben, und dazu ein Umschalter zwischen breitem und schmalem Bildschirm (Smartphone). Verwendet wird der Text so, wie er gerade im Editor steht, ob gespeichert oder nicht.

![Die Vorschau: der Text in zwei Spalten mit dem Bild dazwischen](../../images/images-preview.png)

Der Editor der Geschichte selbst berücksichtigt die Position nicht: Er zeigt die Bilder als Liste unter dem Text des Abschnitts. Die Position wird vom Viewer und von den [Exporten](export.md#images) verwendet.

Wo im Text ein Bild landet, hängt nicht von Zahlen ab, die mit ihm gespeichert werden: Der Text wird zwischen seinen Blöcken geteilt (Absätze, Listen, Zitate und Codeblöcke werden nie zerschnitten), sodass die Bilder auch dann an ihrem Platz bleiben, wenn Sie den Text bearbeiten. Die Mitte ist die Stelle zwischen zwei Blöcken, die der Mitte des Textes am nächsten liegt. Ein Bild, das unten vom Text umflossen wird, kommt vor den letzten Block, damit mindestens dieser Block daneben läuft. Bilder an derselben Stelle behalten die Reihenfolge der Liste. Stehen sie in der Liste nebeneinander, haben dieselbe Stelle und lassen den Text nicht um sich herumfließen, werden sie in einer Reihe angeordnet, sofern sie hineinpassen. PDF und Word tun das bei Bildern mit festgelegter Breite.

Bilder sind **kein Teil des Textes**. Das Modell sieht sie nie, sie stehen nicht im Prompt, zählen nicht als Tokens und ändern die [Zusammenfassungen](summaries.md) nicht. Sie sind auch kein Markdown: Ein im Text geschriebener `![](...)`-Link ist kein Bild des Abschnitts, verwenden Sie stattdessen **Bilder**.

Gut zu wissen:

- **Neu generieren** behält die Bilder des Abschnitts, auch wenn die Generierung fehlschlägt. **Variante** schreibt einen neuen Abschnitt (eine neue Version neben der alten), der zunächst keine Bilder hat. **Geschichte verzweigen** kopiert die Bilder in den neuen Abschnitt.
- Bilder gehören zu Ihrem Konto. Im [Viewer](publishing.md) sehen auch die Leser eines veröffentlichten Buches die Bilder, sofern Sie nicht im Tab *Info / Über* des Buches den Haken bei **Die Bilder den Lesern zeigen** entfernen.
- Eine [Sicherung](backups.md) merkt sich, welche Bilder ein Abschnitt hat, enthält aber nicht die Bilddateien. Wird eine Sicherung in einem anderen Konto oder einer anderen Installation wiederhergestellt, fehlen den Abschnitten die Bilder.
- Wenn Sie ein Bild aus einem Abschnitt entfernen, wird es nur vom Abschnitt gelöst. Die Datei bleibt erhalten und wird weiterhin unter [Resources](../resources.md) aufgeführt, wo Sie sie herunterladen, ersetzen oder löschen können. Löschen Sie sie dort, verschwindet sie aus jedem Abschnitt, der sie verwendet. Die Datei selbst bleibt im Datenordner.

<a id="summaries"></a>

## Zusammenfassungen

Die Schaltfläche **Zusammenfassungen** in der unteren Leiste (links vom Einstellungsmenü ⚙) öffnet die Übersicht über die Zusammenfassungen des Zweigs, wo Sie diese bearbeiten, löschen und zu Meta-Zusammenfassungen zusammenführen können. Der Tooltip der Schaltfläche zeigt, wie viele Tokens die verwendeten Zusammenfassungen im Prompt belegen. Siehe [Zusammenfassungen](summaries.md#the-summaries-overview).

<a id="how-much-of-the-context-the-story-takes"></a>

## Wie viel vom Kontext die Geschichte belegt

Im Einstellungsmenü (⚙) finden Sie **Tokens des Zweigs**. Dort sehen Sie, noch bevor Sie etwas generieren, wie viel die Geschichte des aktiven Zweigs im Prompt belegt: einen Balken für die Geschichte **ohne Zusammenfassungen** (alle Abschnitte) und **mit Zusammenfassungen** (die Zusammenfassungen und die Abschnitte nach der neuesten) sowie eine Tabelle mit den Abschnitten, den Tokens und dem Anteil am **Prompt-Budget** (Kontext des Modells des Buches abzüglich des Platzes für die Antwort). Gezählt werden nur Zusammenfassungen, die die Geschichte noch richtig beschreiben. Die nicht mehr passenden werden benannt und beim Generieren eines Abschnitts weggelassen. Die Lore, die Systemvorlage und die Anweisungen des Zuges beanspruchen Platz aus demselben Budget. Ohne ein Modell mit angegebener Kontextgröße enthält die Tabelle keine Anteile.

![Tokens des Zweigs](../../images/branch-tokens.png)
<a id="which-lore-entries-were-used"></a>

## Welche Lore-Einträge verwendet wurden

**Lore-Nutzung** im Einstellungsmenü (⚙, **Analyse**) zeigt, welche Einträge aus dem Lorebook des Buchs bei den Generierungen verwendet wurden und welche nie.
So kannst du ein Lorebook danach ausdünnen, was es tatsächlich bewirkt, statt zu raten. Jede Generierung hält fest, welche Einträge in ihren Prompt eingeflossen sind
(und wie viele Tokens jeder davon belegt hat); das Fenster zählt das über die Abschnitte zusammen:

- **Abschnitte** legt fest, was gezählt wird: der **Aktiver Zweig** oder **Alle Zweige**, also jeder Zweig und jeder Swipe des Buchs.
- **Ab Abschnitt** und **Bis Abschnitt** begrenzen den Bereich, nummeriert wie in der Gliederung (der erste Abschnitt eines Zweigs ist 1, bei allen Zweigen gibt die Zahl an, wie
  tief der Abschnitt im Baum liegt); lässt du sie leer, gilt Anfang bzw. Ende.
- **Anzeigen** behält die Einträge, die in den gezählten Abschnitten **Nie verwendet**, **Manchmal verwendet** oder **Immer verwendet** wurden.

![Das Fenster Lore-Nutzung](../../images/lore-usage.png)

Die Tabelle hat für jeden Eintrag der Lorebooks des Buchs eine Zeile, die am häufigsten verwendeten zuerst: sein Lorebook, ob er nie, manchmal oder immer
verwendet wurde, in wie vielen Abschnitten (von den Abschnitten mit Aufzeichnung, mit Prozentangabe), wie viele Tokens er in allen zusammen und je Verwendung gekostet hat sowie den ersten und
den letzten Abschnitt, der ihn verwendet hat. Klicke auf eine Spaltenüberschrift, um zu sortieren. Ein Eintrag, der früher verwendet wurde, aber jetzt nicht mehr in den Lorebooks des Buchs steht (gelöscht, verschoben oder
sein Lorebook ist ausgeschaltet oder gehört nicht mehr zum Buch), bleibt mit der Markierung *derzeit nicht im Lorebook* in der Liste; ein gelöschter Eintrag hat keinen Namen.

Gezählt werden nur die Abschnitte mit Aufzeichnung: Ein Abschnitt, der von Hand getippt wurde, der entstanden ist, bevor Marginalia diese Aufzeichnung geführt hat, oder der geschrieben wurde, als das Buch kein
Lorebook hatte, hat keine, und das Fenster gibt an, wie viele das sind. Einträge unter *Immer verwendet* könnten konstante Einträge sein, solche unter *Nie verwendet* sind Kandidaten zum Entfernen oder
für einen besseren Filter; [**Aktivierung in der Vorschau anzeigen**](../lorebooks/entries.md#preview-activation) im Lorebook-Editor zeigt, warum ein Eintrag gerade nicht auslöst.

<a id="text-styles"></a>

## Textstile

Das Einstellungsmenü (⚙) in der unteren Leiste enthält **Appearance → Stile für Text ändern**, ein Menü mit einem Eintrag je Stil, nach Namen sortiert.
Wie du einen Stil anlegst, steht in der [Anleitung zur Gestaltung](styling-guide.md).
Ein Stil bestimmt, wie der Text der Abschnitte aussieht: Schrift, Größe, Farben, Ausrichtung, Überschriften... Die Anwendung bringt zwei
Stile mit, die sich nicht ändern lassen: **Normal** (das Aussehen der Anwendung) und **Buch** (ein Lesestil wie in einem Buch, den auch der
[Viewer](publishing.md) verwendet), und unter [Settings → Styles](../account.md#styles) kannst du eigene erstellen.

- Der erste Eintrag, **Standard (...)**, folgt deinem *Standardstil* (dem unter *Settings → Styles* markierten, oder Normal, wenn du
  keinen gewählt hast). Ein neues Buch hat keinen eigenen Stil und zeigt diesen an.
- Wählst du einen anderen Eintrag, wird der Stil **im Buch** gespeichert und hat damit nur für dieses Buch Vorrang vor dem Standard; der angehakte Eintrag ist
  der, den das Buch gerade hat. **Standard** nimmt die Wahl zurück.
- Löschst du einen Stil, fallen die Bücher, die ihn verwendet haben, auf deinen Standard zurück.

![Appearance, Stile für Text ändern: die wählbaren Stile](../../images/story-style-menu.png)

Im Stil **Buch** werden Absätze im Blocksatz gesetzt und lange Wörter automatisch getrennt, und zwar mit dem Wörterbuch für die
**Sprache** des Buchs (einzustellen im [Tab About](managing-books.md#the-about-tab)). Die Silbentrennung übernimmt der Browser;
für einige seltene Sprachen hat er kein Wörterbuch, und der Text wird dann einfach nicht getrennt.

Bücher, bei denen der alte Schalter *Stile für Text ändern* eingeschaltet war, werden weiterhin im Stil Buch angezeigt, bis du einen anderen Eintrag wählst.

<a id="highlighting-generated-text"></a>

## Generierten Text hervorheben

Im Einstellungsmenü (⚙) gibt es außerdem den ankreuzbaren Eintrag **Generierten Text hervorheben**. Solange er aktiv ist, werden in jedem Abschnitt die Wörter hervorgehoben,
die ein Modell geschrieben hat, sodass auffällt, was du hinzugefügt oder umgeschrieben hast. Marginalia verfolgt den Text durch die
[Versionen des Abschnitts](version-history.md): Jede Version wird über die vorherige gelegt, und die Wörter, die beide gemeinsam haben, behalten
ihren Urheber. Ein Satz, den du in einen generierten Text getippt hast, bleibt also deiner, egal wie oft das Modell den Rest umschreibt. Ein Abschnitt,
den du nie bearbeitet hast, wird vollständig hervorgehoben; in einem Abschnitt, den du selbst geschrieben hast, ist nichts hervorgehoben. Was ein Agent geschrieben hat, zählt als Text des
Modells. Der Schalter wird nicht gespeichert: Wird die Seite neu geöffnet, ist er wieder aus.

Ein Abschnitt, dessen [Verlauf ausgeschaltet ist](version-history.md), hat keine Versionen, denen man folgen könnte: Er wird mit dem Text verglichen, den das Modell
zuerst generiert hat. Die Hervorhebung funktioniert auch auf dem [Smartphone](../phone.md).

Dieselbe Zählung liefert auch das Verhältnis: Der Tab **Info** des Buchs enthält **Urheberschaft des Zweigs** mit der Schaltfläche **Berechnen**, die angibt,
wie viel Prozent der Wörter im aktiven Zweig du geschrieben hast und wie viel ein Modell generiert hat, und
[der Export](export.md) kann die Datei mit einer Angabe dazu abschließen.

![Hervorgehobener generierter Text und das Einstellungsmenü](../../images/highlight-generated.png)

<a id="commands"></a>

## Befehle

Neben dem Menü unter der Geschichte befindet sich eine **Befehlszeile**: Tippe `/` ein, um die Befehle zu sehen, wähle einen aus und drücke **Enter**
(oder die Wiedergabe-Schaltfläche), um ihn auszuführen. Was ein Befehl zurückgibt, erscheint in einem kleinen Fenster über der Zeile. Unter
[Befehle](../commands/index.md) steht, wie man Argumente schreibt, was die Hilfe anzeigt und wie man einen Befehl abbricht, der eine
Weile dauert. Bisher gibt es die Befehlszeile nur im Story-Tab des Desktop-Layouts.
<a id="search-and-replace"></a>

## Suchen und Ersetzen

Das Einstellungsmenü (⚙) enthält auch **Verlauf des Buchs löschen** und **Papierkorb des Verlaufs leeren**, siehe [Version history](version-history.md#deleting-versions).

Das Einstellungsmenü (⚙) enthält auch **Suchen und Ersetzen**. Damit änderst du ein Wort, einen Namen oder eine Wendung in der ganzen Geschichte auf einmal. Das Fenster hat die Felder **Suchen nach** und **Ersetzen durch** sowie diese Optionen:

![Das Einstellungsmenü mit Suchen und Ersetzen](../../images/story-settings-menu.png)

![Das Fenster Suchen und Ersetzen mit eingegebenem Suchbegriff](../../images/search-replace-dialog.png)

| Option | Standard | Bedeutung |
|---|---|---|
| **Per Regex suchen** | aus | Der Suchtext ist ein [regulärer Ausdruck](../regular-expressions.md), und die Ersetzung kann dessen Gruppen verwenden (`$1`). Andernfalls wird der Text so gesucht, wie er eingegeben wurde. |
| **Groß-/Kleinschreibung beachten** | an | Ein Text wird nur in der Schreibweise gefunden, die du eingegeben hast (*John* findet *john* nicht). Aus: Groß- und Kleinschreibung spielen keine Rolle. Gesperrt, solange **Per Regex suchen** eingeschaltet ist. |
| **In Zusammenfassungen suchen** | an | Auch die [Zusammenfassungen](summaries.md) werden durchsucht und geändert. |
| **In allen Zweigen suchen** | aus | Alle [Zweige](branches-and-story-tree.md) werden durchsucht, sonst nur der aktive. |
| **Alle Zusammenfassungen neu validieren** | an | Nach dem Ersetzen ist jede [Zusammenfassung](summaries.md) des Buchs wieder gültig, siehe unten. |

Bei einem regulären Ausdruck wird die Groß- und Kleinschreibung immer so genommen, wie du sie eingibst. Beginne ihn mit `(?i)`, um sie zu ignorieren. Drücke **Suchen** (die Schaltfläche rechts neben den Feldern; auf dem Handy darunter). Der Fortschrittsbalken zeigt, wie weit die Suche ist, und **Stopp** daneben bricht sie ab. Eine Suche ändert nichts.

Die Tabelle listet jeden Abschnitt der Geschichte und jede Zusammenfassung mit einem Treffer auf, mit Typ und ID. Öffne eine Zeile, um die Treffer darin zu sehen: den Text rund um den Treffer, wie er ist und wie er nach dem Ersetzen sein wird. Ein Treffer oder eine Ersetzung, die zu lang zum Anzeigen ist, wird als *[gesuchter Text]* oder *[Ersatztext]* dargestellt.

![Die Treffer einer Suche, der erste Abschnitt geöffnet](../../images/search-replace-found.png)

Wenn du im Feld **Suchen nach** oder **Ersetzen durch** die Taste **Enter** drückst, geschieht dasselbe wie bei **Suchen**.

Ist die Suche abgeschlossen, sind die Felder und Optionen gesperrt und die Schaltfläche **Ersetzen** ist aktiv. **Erneut suchen** verwirft die Treffer und entsperrt das Fenster, sodass du die Suche ändern kannst. **Ersetzen** ändert die Geschichte: Das Fenster ist vollständig eingefroren (auch **Stopp** funktioniert nicht), bis der Vorgang fertig ist, und danach ist es wieder leer. Abschnitte mit Ersetzungen werden als bearbeitet markiert, so als hättest du sie selbst bearbeitet.

Eine Ersetzung in dem Text, den eine [Zusammenfassung](summaries.md#when-summaries-become-outdated) beschreibt, würde die Zusammenfassung veralten lassen. Ist **Alle Zusammenfassungen neu validieren** eingeschaltet, berechnet Marginalia den Prüfwert jeder Zusammenfassung des Buchs neu (auch derjenigen aller Zweige, derjenigen, die das Ersetzen nicht berührt hat, und derjenigen, die schon vorher veraltet waren), sodass danach alle gültig sind. Dadurch wird auch eine veraltete Zusammenfassung gültig, ohne dass ihr Text angesehen wird. Verwende die Option also, wenn du weißt, dass die Zusammenfassungen noch das Richtige sagen.

Ist die Option ausgeschaltet, werden nur die Zusammenfassungen aktualisiert, die die Suche erfasst. Diejenigen, die sie nicht erfasst (Zusammenfassungen von Zweigen, die nicht durchsucht werden und ihre früheren Abschnitte mit dem aktiven Zweig teilen; oder alle, wenn die Zusammenfassungen nicht durchsucht werden), werden veraltet. Gibt es solche Zusammenfassungen, sagt dir Marginalia, wie viele es sind, und fragt, ob es weitermachen soll. Eine Zusammenfassung, die bereits veraltet war, bleibt es.

![Die Warnung vor Zusammenfassungen, die veralten würden](../../images/search-replace-warning.png)

Im [Handy-Layout](../phone.md) sind in demselben Fenster die Felder und Schaltflächen untereinander angeordnet, und die Tabelle hat eine Spalte, die Typ und ID zeigt und darunter den Treffer und die Ersetzung.

Die [Übersicht der Zusammenfassungen](summaries.md#search-and-replace-in-the-summaries) hat dasselbe Fenster nur für die Zusammenfassungen.

Dasselbe Suchen und Ersetzen lässt sich über die [Befehlszeile](../commands/index.md#commands-that-come-with-marginalia) mit `/search-replace-parts` ausführen; es fragt nach, bevor es ersetzt.

<a id="importing-into-the-book"></a>

## In das Buch importieren

Das Einstellungsmenü (⚙) enthält **Importieren** (unter **Import & Export**). Es ist das Fenster des Tabs Books, das aus einer Datei ein neues Buch macht (siehe [Bücher verwalten](managing-books.md#creating-a-book)), hier für das Buch, in dem du dich befindest: Die Abschnitte werden stattdessen **an die Geschichte angefügt**. Die **Source** ist eines von Folgendem: das ZIP-Archiv mit `.md`-Dateien, ein Dokument (Word, LibreOffice, RTF, Markdown, reiner Text, EPUB), das ZIP eines Obsidian-Vaults oder das ZIP eines Scrivener-Projekts. Jede hat denselben Text und dieselben Optionen wie dort (die Wörter pro Abschnitt und die Überschriftenebene der Kapitel), und eine Zeile sagt dir, was der Import erzeugen wird. Die Chats von SillyTavern und LM Studio werden nicht angeboten: Sie sind ein Baum aus Zweigen, für den mitten in einer Geschichte kein Platz ist.

**Die Abschnitte platzieren** legt fest, wohin sie kommen:

- **Am Ende der Geschichte**: nach dem letzten Abschnitt des aktiven Zweigs (bei einem leeren Buch als erster Abschnitt).
- **Vor einem Abschnitt** oder **Nach einem Abschnitt**: Wähle den Abschnitt aus der Liste (die Nummern sind die Positionen im aktiven Zweig, dazu der Anfang des Textes). Die Abschnitte werden zwischen zwei Abschnitte gesetzt: Alles, was auf die Stelle folgte, mit allen seinen Zweigen, folgt auf die neuen Abschnitte, und kein Abschnitt wird verändert oder neu erzeugt. Das Ende der Geschichte bleibt, wo es war (die Geschichte ist um so viele Abschnitte länger). Die Zusammenfassungen, die die Stelle abdecken, sind veraltet, da sie die Geschichte ohne die neuen Abschnitte beschreiben: Das Fenster der [Zusammenfassungen](summaries.md) zeigt sie an und erstellt sie neu.

![Das Importfenster eines Buchs](../images/book-import-into.png)

Die Abschnitte eines Archivs sind die Dateien in der Reihenfolge ihrer Namen, wobei Zahlen in den Namen als Zahlen verglichen werden (`2.md` vor `10.md`), auch in Ordnern des Archivs. Ordner, versteckte Dateien (`.name`), der Ordner `__MACOSX` und Dateien, die nicht `.md` sind, werden übersprungen. Die Datei ist der Text des Abschnitts, so wie er ist. Er wird nicht an das Modell gesendet und nicht verändert; alle Abschnitte gelten als von dir geschrieben.

Der Import zeigt einen Fortschrittsbalken mit der Anzahl der erledigten Abschnitte. **Stopp** beendet ihn nach dem Abschnitt, der gerade gespeichert wird: Die bereits angefügten Abschnitte bleiben in der Geschichte (der Import wird nicht rückgängig gemacht), und eine Meldung sagt, wie viele importiert wurden.

<a id="after-an-import"></a>

### Nach einem Import

Sind die Abschnitte im Buch, bietet ein Fenster **Import abgeschlossen** die beiden Dinge an, die das Weiterschreiben an einer langen Geschichte erleichtern (ein Buch, das gerade als neues importiert wurde, wird zuerst geöffnet, und das Fenster liegt davor). Beide findest du auch im Einstellungsmenü (⚙, **Analyse**), du kannst sie also später oder erneut ausführen:

- **Create summaries...** schreibt die Zusammenfassungen des Importierten, siehe [Zusammenfassungen erstellen](summaries.md#create-summaries). Mach das zuerst: Ein Agent sperrt das Buch, während er arbeitet.
- **Take lore notes with an agent...** startet einen [Agenten](../agents.md), der die Geschichte liest und die Figuren, Orte, Dinge und Begriffe, die er findet, als Einträge in das Lorebook des Buchs schreibt, siehe [Lore-Notizen](../agents.md#lore-notes-of-an-imported-book).

**Nicht jetzt** schließt das Fenster und tut keines von beidem.

![Das Fenster nach einem Import](../../images/import-finished.png)

Derselbe Import in ein Lorebook ist unter [Import & Export](../lorebooks/import-export.md#importing-an-archive-of-text-files) beschrieben.

<a id="exporting-the-story"></a>

## Die Geschichte exportieren

Das Einstellungsmenü (⚙) enthält auch **Geschichte exportieren**, das den aktiven Zweig als Text-, Markdown-, HTML-, Word-, PDF- oder EPUB-Datei speichert. Siehe [Ein Buch exportieren](export.md).

<a id="what-the-model-gets"></a>

## Was das Modell bekommt

Für jeden neuen Abschnitt sendet Marginalia:

1. Das **master template** als Systemnachricht: Rolle, [Lorebook](../lorebooks/index.md)-Einträge, Erzählperspektive, Zeitform, Stil und [Zusammenfassungen](summaries.md). Der Jailbreak-Prompt des [Inferenzanbieters](../inference-providers.md#general-settings) steht, falls aktiviert, an erster Stelle.
2. Die vorherigen Abschnitte des aktiven Zweigs als frühere Antworten des Modells selbst – so viele, wie in das [Kontextlimit](../protocols.md#limits) passen, die neuesten zuerst. Ältere Abschnitte, die nicht passen, werden weggelassen (außer eine [Zusammenfassung](summaries.md) deckt sie ab).
3. Den **user prompt** mit den Anweisungen für den neuen Abschnitt.

*Prompt anzeigen* bei einem beliebigen Abschnitt zeigt genau, was gesendet wurde. Zu den Vorlagen siehe [Buch-Prompts](prompts.md).
