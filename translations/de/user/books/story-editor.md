---
label: Story-Editor
order: 90
---

# Story-Editor

Im Tab **Geschichte** eines Buches schreiben Sie. Er zeigt die Abschnitte des [aktiven Zweigs](branches-and-story-tree.md)
vom Anfang bis zum Ende.

![Der Story-Editor](../../images/hero-story-editor.png)

Diese Seite beschreibt das Desktop-Layout. Auf dem Smartphone besteht die Geschichte aus einer einzigen Spalte, und die Gliederung liegt in einer Schublade, siehe
[Marginalia auf dem Smartphone verwenden](../phone.md#the-story).

| Bereich | |
|---|---|
| **Gliederung** (links) | Ein Eintrag pro Abschnitt, `#1`, `#2` ... mit der Datenbank-ID des Abschnitts. Klicken Sie auf einen Eintrag, um zum Abschnitt zu springen (die Abschnitte davor werden zuerst geladen, falls er noch nicht geladen ist). Die Kopfzeile zeigt, wie viele Abschnitte der Zweig hat. Ein Abschnitt mit einer [Zusammenfassung](summaries.md) hat hinter seinem Eintrag ein kleines Dokument-Symbol. Die Erweiterung [Chapter Marker](../extensions/chapter-marker.md) zeigt hier Kapiteltitel an. |
| **Lorebook** (links, neben der Gliederung) | Ein Blick auf das Lore des Buches, mit Suchfeld und schneller Bearbeitung des Textes eines Eintrags, siehe [Der Lorebook-Tab](#the-lorebook-tab). |
| **Anmerkungen** (links, neben der Gliederung) | Die [Notizen](annotations.md) zu Textstellen der Geschichte, für das ganze Buch. |
| **Planer** (links, neben der Gliederung) | Die Szenen, die Sie schreiben wollen, eine Liste, die Sie von Hand füllen, siehe [Der Planer-Tab](#the-planner-tab). |
| **Geschichte** (Mitte) | Der Text jedes Abschnitts, mit seinem Menü (☰) und seinen Metadaten rechts, darunter die untere Leiste. |
| **Untere Leiste** | Links die Schaltfläche **Zusammenfassungen** (Listen-Symbol) und das Einstellungsmenü (⚙), dazu die Befehlszeile, rechts die Schaltfläche **+**. |

So sieht ein neues Buch aus. Alle diese Bereiche sind Tabs, die Sie beliebig anordnen können, auch die Geschichte, siehe
[Tabs anordnen](#arranging-the-tabs). Die Trennlinie zwischen der Seitenleiste und der Geschichte lässt sich verschieben, und Marginalia
merkt sich, wo Sie sie gelassen haben (mit dem Buch gespeichert), und stellt sie wieder her, wenn Sie das Buch erneut öffnen.

Die Geschichte öffnet sich immer am unteren Ende, beim neuesten Abschnitt. Ein langes Buch wird nicht auf einmal aufgebaut: Nur die letzten Abschnitte
werden geladen, die früheren kommen beim Hochscrollen oben hinzu, ohne dass der Abschnitt verrutscht, den Sie gerade lesen. Die Abschnitte am
anderen Ende werden wieder entfernt, sodass nie mehr als die Anzahl aus der Einstellung **Auf einmal geladene Abschnitte in der Geschichte** Ihres
[Kontos](../account.md) geladen bleibt (leer bedeutet: alle laden). Wenn Sie schneller scrollen, als die Abschnitte eintreffen, weist am Rand ein Hinweis *Frühere Abschnitte werden geladen* (oder *Spätere Abschnitte*) darauf hin, dass es mehr gibt. Wenn Sie in der Gliederung auf einen Abschnitt klicken oder mit der Suche einen finden, werden die Abschnitte um ihn herum geladen, und wenn Sie einen neuen Abschnitt beginnen, kehren Sie ans Ende der Geschichte zurück.

<a id="searching-the-story"></a>

### Die Geschichte durchsuchen

Über der Gliederung befindet sich ein Suchfeld für den Text des **Zweigs, auf dem Sie sich befinden** (die Suche im Geschichtsbaum
durchsucht alle Zweige). Da ein langes Buch nicht auf einmal geladen wird, kann die Suche des Browsers (Ctrl+F) Text
in nicht geladenen Abschnitten nicht finden; diese Suche kann es.

- Geben Sie ein, wonach Sie suchen; die Suche beginnt, wenn Sie aufhören zu tippen. Mehrere Wörter müssen alle im selben Abschnitt vorkommen, eine Wortfolge
  steht in doppelten Anführungszeichen (`"old key"`), und `*` steht für beliebige Zeichen (`light*house`). Groß- und Kleinschreibung spielen keine Rolle.
- Jede Stelle, an der ein Wort steht, ist ein Treffer, und die Treffer sind durch den ganzen Zweig durchnummeriert. Unter dem Feld sehen Sie
  *Treffer 3 von 27, in Abschnitt #5* und einen Balken, der zeigt, wie weit Sie sind. Die Geschichte scrollt zum Treffer und lädt die Abschnitte darum herum,
  falls sie nicht geladen sind.
- Die Schaltflächen **nach oben** und **nach unten** springen zum vorherigen und zum nächsten Treffer (nach dem letzten geht es zum ersten zurück).
  **Enter** im Feld bewirkt dasselbe wie die Schaltfläche nach unten, **Shift+Enter** dasselbe wie die Schaltfläche nach oben.
- Alle Treffer in den geladenen Abschnitten sind im Text hervorgehoben, der Treffer, an dem Sie gerade sind, in einer kräftigeren Farbe. Leeren Sie das
  Feld, um die Hervorhebung zu entfernen.

Auf dem Smartphone befindet sich die Suche in der Gliederungsschublade; die Schublade schließt sich, wenn sie einen Treffer zeigt, öffnen Sie sie für den nächsten erneut.

<a id="the-lorebook-tab"></a>

### Der Lorebook-Tab

Der Tab **Lorebook** der Seitenleiste zeigt das Lore des Lorebooks des Buches, ohne die Geschichte zu verlassen. So müssen Sie nicht
den Tab wechseln, um nachzusehen, was ein Eintrag sagt, oder um ein Wort darin zu korrigieren. Er wird jedes Mal neu gelesen, wenn Sie zum Tab *Geschichte* zurückkehren, sodass
Änderungen, die Sie im Tab *Lorebook* des Buches vorgenommen haben, sofort sichtbar sind.

- Das **Suchfeld** oben zeigt nur die Einträge, die den Text in ihrem Namen, Inhalt, ihrer Notiz oder ihrem Filter haben (Groß- und Kleinschreibung spielen keine Rolle).
- Der **Stift** eines Eintrags öffnet ein kleines Fenster mit seinem Namen, der Angabe, ob er verwendet wird, dem Filter und der Art, wie danach gesucht wird, seiner Inhaltseinstufung,
  dem Inhalt (mit seinen [Abschnitten](../lorebooks/entries.md#sections), jeweils einer) und der Notiz; **Speichern** schreibt sie (die Tags, die Reihenfolge und die Aktivierungseinstellungen ändern Sie im Tab *Lorebook* des Buches). Solange ein Agent am Lorebook arbeitet, kann nichts
  geändert werden.
- Die **Erweitern-Schaltfläche** (⤢) öffnet den [Lorebook-Editor im Vollbild](../lorebooks/lorebooks.md#editing-in-full-screen) (nur Desktop): die
  neben dem Suchfeld beim Lorebook, die eines Eintrags bei diesem Eintrag, die eines Unter-Lorebooks (mit *Unter-Lorebooks einbeziehen*) bei
  diesem Lorebook. Der Tab wird neu geladen, wenn Sie den Editor schließen.

- Jeder Eintrag ist eine Zeile mit seinem Namen und dem Stift; mit dem Pfeil öffnen Sie ihn, um seinen **Inhalt** (als Markdown dargestellt) und den **Text, der ihn aktiviert** (den
  *Filtertext/-muster*, mit einem Hinweis, wenn es ein regulärer Ausdruck ist), zu sehen. Ein Eintrag mit
  [Abschnitten](../lorebooks/entries.md#sections) zeigt jeden unter seinem Namen und seiner Inhaltseinstufung, und ein eingestufter Eintrag seine
  **Inhaltseinstufung**.
- **Unter-Lorebooks einbeziehen** zeigt das Lorebook und jedes seiner Unter-Lorebooks (und deren, beliebig tief) als eigene Zeilen, mit ihren Einträgen
  darunter; klicken Sie auf den Pfeil eines Lorebooks, um seine Einträge auszublenden. Ohne diese Option werden nur die Einträge des Lorebooks des Buches aufgelistet.
- Einträge und Lorebooks, die ausgeschaltet sind (sie werden für die Geschichte nicht verwendet), werden abgedunkelt angezeigt.
- Ein Buch ohne Lorebook zeigt stattdessen einen Hinweis.

![Der Lorebook-Tab mit zwei geöffneten Einträgen](../../images/story-lorebook-tab.png)

![Ein Eintrag mit zwei Abschnitten im Lorebook-Tab: Unnamed und Diary, eingestuft als Mature](../../images/lorebook-tab-sections.png)

Wie jeder Tab des Editors lässt er sich in ein eigenes Panel herausziehen, siehe unten.
<a id="the-planner-tab"></a>

### Der Tab „Planer"

Der Tab **Planer** ist eine Liste der Szenen, die die Geschichte durchlaufen soll, in der gewünschten Reihenfolge. Jede Szene enthält die Angaben zu einem Zug, der sie
schreibt: einen **Titel** für die Liste, das **Szenensetting**, die **POV-Figur**, die **anwesenden Figuren** und die **Anweisungen**, also dieselben vier
Felder wie im Formular für einen neuen Zug.

![Der Tab „Planer" mit vier Szenen, von denen die erste geschrieben ist](../../images/planner-tab.png)

- **Szene hinzufügen** öffnet ein Formular für eine neue Szene; sie kommt ans Ende der Liste. Mit dem Stift bearbeitest du eine Szene, mit den Pfeilen verschiebst du sie nach oben oder unten, mit dem Papierkorb löschst du sie.
- Das **+** in der Zeile einer Szene **fügt direkt darunter eine neue Szene ein**, zwischen dieser Szene und der nächsten.
- Die Schaltfläche „Zusammenführen" einer Szene **führt sie mit der nächsten zusammen**: Es öffnet sich ein Formular, in dem die Angaben beider Szenen bereits vereint sind (die beiden Titel, die Szenensettings
  und die Anweisungen untereinander, die anwesenden Figuren beider Szenen, die POV-Figur der ersten; hat die zweite Szene eine andere, weist das Formular
  darauf hin). Ändere, was nicht passt, und drücke **Zusammenführen** (oder <kbd>Ctrl/Cmd+Enter</kbd>): Die beiden Szenen werden zu einer, an der Stelle der ersten. Sie gilt
  nur dann als erledigt, wenn beide es waren.
- **Aus dem Zweig importieren** fügt für jeden Teil des Zweigs, auf dem sich das Buch befindet (vom ersten Teil bis zum neuesten), der Angaben zum Zug hat, eine Szene hinzu: mit
  Szenensetting, POV-Figur, anwesenden Figuren und Anweisungen, wobei die erste Zeile der Anweisungen als Titel dient. Teile ohne Zugangaben
  werden übergangen, und die Szenen werden hinter den vorhandenen eingefügt, nicht als erledigt markiert. Nutze das, um das Umschreiben einer bereits geschriebenen Geschichte zu planen: importieren, zusammengehörige Züge
  zusammenführen, Fehlendes einfügen und dann die Szenen auf einem neuen Zweig oder in einer Kopie des Buchs schreiben.
- Das Kästchen vor einer Szene zeigt an, dass sie **erledigt** (geschrieben) ist: Der Titel wird durchgestrichen und die Szene abgedunkelt. Nichts prüft das für dich, hake
  es ab, wenn du die Szene geschrieben hast. Die Zeile über der Liste zählt, wie viele erledigt sind.
- **Klicke auf eine Szene**, um ihre Angaben in das **Formular für einen neuen Zug** zu übernehmen (das Formular öffnet sich mit Szenensetting, POV, anwesenden Figuren und Anweisungen der
  Szene; was vorher darin stand, wird ersetzt), und drücke **Generieren**, wenn du zufrieden bist. Auf dem Smartphone schließt sich zuerst die Seitenleiste.
- **Automatisch schreiben** schreibt die nächsten Szenen, die noch nicht erledigt sind, nacheinander und in ihrer Reihenfolge, ohne dass du
  etwas anklicken musst. Wähle, wie viele (standardmäßig alle). Jede Szene durchläuft den ganzen Ablauf eines Teils, den du generierst: Der Teil wird
  aus den Angaben der Szene generiert, dann läuft [was auf einen generierten Teil folgt](#what-follows-a-generated-part) (die automatische
  Annotation und Überarbeitung, die Übersetzer, die Tracker, das Audio, je nachdem, wie das Buch sie eingerichtet hat), die Szene wird als erledigt abgehakt, und die nächste
  beginnt.
  - **Beim Schreiben zusammenfassen** (standardmäßig aktiviert) sorgt dafür, dass dem Prompt die älteren Szenen nicht verloren gehen: Nach einer Szene werden die Teile
    ohne [Zusammenfassung](summaries.md), wenn sie zusammen mehr als **Zusammenfassen, wenn der Text ohne Zusammenfassung größer ist als** ausmachen,
    zusammengefasst, mindestens aber bleibt **Neuesten Text ohne Zusammenfassung behalten** unverändert. Die Zusammenfassungen enden immer am Ende eines
    Teils. Das Zusammenführen alter Zusammenfassungen zu [Meta-Zusammenfassungen](summaries.md#meta-summaries) bleibt weiterhin dir überlassen.
  - **Pausieren** am zugehörigen Eintrag im [Panel der Läufe](#the-panel-of-the-runs) lässt die laufende Arbeit zu Ende gehen (die Szene oder den Schritt
    nach ihrem Teil) und hält dann vor dem nächsten Schritt oder der nächsten Szene an; mit **Fortsetzen** geht es weiter. Das gilt auch für alles, was auf den Teil der Szene folgt: Pausiere
    während eine Szene geschrieben wird, um sie vor ihrer Annotation anzusehen, oder während der Annotation, um die Notizen vor der Überarbeitung zu korrigieren.
    Ein **Fortsetzen** an einem der beiden Einträge lässt beide weiterlaufen.
  - Der Lauf startet nicht, solange ein Schritt nach einem Teil auf dich warten würde: die automatische Annotation, die vor dem Hinzufügen ihrer Notizen nachfragt,
    oder eine Überarbeitung, die vor dem Übernehmen nachfragt. Lass das Buch sie zuerst ohne Nachfrage übernehmen (oder schalte sie aus); die Meldung nennt
    die Schritte.
  - Der Lauf ist ein Eintrag im [Panel der Läufe](#the-panel-of-the-runs), *Geplante Szene 2 von 5: …*, und mit **Stopp** hältst du ihn
    an der aktuellen Stelle an: Die bisher geschriebenen Szenen bleiben abgehakt, die gerade bearbeitete Szene wird nicht abgehakt (ihr Teil bleibt in der Geschichte). Auch das Schließen der
    Seite beendet den Lauf, ebenso ein Schritt, der fehlschlägt; eine Meldung nennt, wie viele Szenen geschrieben wurden.

  ![Automatisch schreiben: wie viele Szenen, und die Zusammenfassungen unterwegs](../../images/planner-write-automatically.png)
- Die Szenen werden mit dem Buch gespeichert und sind daher in seinen Backups und Kopien enthalten. Auch ein Modell kann Szenen hinzufügen: Der [Plot-Assistent](../extensions/arc-outline.md#developing-the-plot-in-a-conversation)
  der Erweiterung Arc Outline und ein [Agent](../agents.md) können den Planer mit [Befehlen](../commands/index.md#the-planner) lesen und ändern; die Liste
  zeigt sofort, was sie hinzugefügt haben.

![Das Formular für eine neue Szene](../../images/planner-scene-dialog.png)

![Ein Klick auf eine Szene füllt das Formular für einen neuen Zug mit ihren Angaben](../../images/planner-new-turn.png)

Wie jeder Tab des Editors lässt er sich in ein eigenes Panel herausziehen, siehe unten.

<a id="arranging-the-tabs"></a>

### Die Tabs anordnen

Der Editor besteht aus mehreren Tabs: der **Geschichte** selbst (die Teile und die untere Leiste darunter), der **Gliederung**, dem **Lorebook** und den
Tabs, die [Erweiterungen](../extensions/index.md) hinzufügen (Characters, Arcs, Side Query ...). Ziehe einen Tab an seiner Kopfzeile, um sie neu anzuordnen
(nur am Desktop; das Smartphone behält eine Spalte mit der Gliederung in einer Seitenleiste). Ein neues Buch hat die Gliederung und das Lorebook in einem Panel
links und die Geschichte in einer eigenen Spalte rechts; du kannst die Geschichte beliebig platzieren, zum Beispiel in die Mitte, mit der
Gliederung auf der einen und dem Lore auf der anderen Seite, oder über die Gliederung:

- Lege ihn auf einem der gestrichelten Streifen ab, die über, zwischen und unter den Panels einer Spalte erscheinen, um ihn in ein
  eigenes Panel in dieser Spalte **herauszulösen**; die Panels einer Spalte liegen übereinander.
- Lege ihn auf einem der hohen Streifen links, rechts oder zwischen den Spalten ab, um ihn **seitlich herauszulösen**: Er bekommt eine
  eigene Spalte neben den anderen. Vergrößere den Editor mit den Trennlinien, um Platz für weitere Spalten zu schaffen.

Die Panels und die Spalten sind durch Trennlinien getrennt: Ziehe sie, um jedem Panel den Platz zu geben, den du brauchst. Die Größen werden
mit der Anordnung gespeichert.

![Die Seitenleiste mit Characters in einer eigenen Spalte und Side Query darunter](../../images/story-editor-tabs.png)

- Lege ihn auf der Kopfzeile oder dem Inhalt eines anderen Panels ab, um diesem Panel **beizutreten** (auf einem Tab abgelegt, kommt er vor diesen
  Tab, auf dem Inhalt abgelegt, kommt er ans Ende). Ein Panel, das seinen letzten Tab verliert, verschwindet, ebenso eine Spalte ohne Panels.

Die Anordnung und die Größen werden mit dem Buch gespeichert, sie sind also beim nächsten Öffnen und in jedem Browser dieselben, und ebenso der Tab, den jedes
Panel anzeigt. Der Tab einer Erweiterung, die nicht geladen ist, behält seinen Platz für den Fall, dass
die Erweiterung wieder da ist.

Die Geschichte ist immer irgendwo: Ihr Tab lässt sich nicht schließen, und ein Tab, der zusammen mit anderen Tabs in einem Panel liegt, wird verborgen,
solange ein anderer ausgewählt ist. Alles, was einen Teil zeigt, holt die Geschichte zurück: ein Klick auf einen Eintrag der Gliederung, ein Treffer der
Suche, die Wahl eines Zweigs im [Geschichtsbaum](branches-and-story-tree.md) und das Starten einer Generierung wählen zuerst den Tab **Geschichte**
aus. Während eine Generierung ihren Prompt vorbereitet (meist ein paar Sekunden), sind die anderen Tabs deaktiviert; sobald das Modell schreibt, sind sie
wieder nutzbar, siehe [unten](#while-a-part-is-generated).
<a id="minimizing-tabs"></a>

### Tabs minimieren

Jeder Tab außer der Geschichte hat neben seinem Namen eine kleine Schaltfläche **⌄** (Chevron). Sie **minimiert** den Tab: Der Tab verlässt sein Panel (ein Panel, dessen Tabs alle minimiert sind, verschwindet vorübergehend), und ein rundes Symbol des Tabs, ein farbiger Kreis mit einer Zeichnung (eine Liste für die Gliederung, ein Buch für das Lorebook, eine Sprechblase für die Anmerkungen, eine Lupe für Side Query und so weiter; ein Tab einer Erweiterung ohne Zeichnung erhält einen oder zwei Buchstaben), erscheint in einer Leiste am Rand des Editors. Fahren Sie mit der Maus über das Symbol, um zu sehen, um welchen Tab es sich handelt. Nichts wird geschlossen, der Tab behält, was er angezeigt hat. Klicken Sie auf das Symbol, und der Tab kehrt in das Panel zurück, an seinen früheren Platz unter den Tabs, und wird angezeigt.

Die Leiste ist vorhanden, solange irgendein Tab minimiert ist. Die Schaltfläche an ihrem oberen Ende (die kreisenden Pfeile) setzt die Leiste im Uhrzeigersinn an die nächste Seite des Editors: links, oben, rechts, unten. Die Geschichte kann nicht minimiert werden, sodass immer etwas auf dem Bildschirm zu sehen ist.

![Minimierte Tabs in der Leiste am Rand des Editors](../../images/story-minimized-tabs.png)

Die Symbole stehen in alphabetischer Reihenfolge der Tab-Namen, bis Sie sie ändern: Ziehen Sie ein Symbol auf ein anderes, und es nimmt dessen Platz ein. Welche Tabs minimiert sind, wo die Leiste steht und die Reihenfolge der Symbole werden zusammen mit der Anordnung und den Größen im Buch gespeichert.

<a id="maximizing-a-tab"></a>

### Einen Tab maximieren

**Doppelklicken** Sie auf den Namen eines Tabs, und er füllt allein den ganzen Editor: Die anderen Tabs, die anderen Panels und die Leiste der minimierten Tabs werden vorübergehend ausgeblendet. Doppelklicken Sie erneut, und alles kehrt so zurück, wie es war, mit denselben Panels, Größen und angezeigten Tabs. Auch das Öffnen eines anderen Tabs (über das Menü oder mit einem Tastaturkürzel) bringt alles zurück. Das Maximieren wird nicht im Buch gespeichert: Ein erneut geöffnetes Buch zeigt alle seine Panels.

<a id="the-default-arrangement"></a>

### Die Standardanordnung

Ein neues Buch öffnet sich mit der Standardanordnung (die Gliederung, das Lorebook und die Anmerkungen links, die Geschichte rechts). Um Ihre eigene Anordnung zur Standardanordnung zu machen, richten Sie die Tabs nach Ihren Wünschen ein (Panels, Größen, minimierte Tabs, die Seite der Leiste) und wählen Sie im Einstellungsmenü (⚙) der Geschichte **Layout als meinen Standard speichern**. Jedes Buch ohne eigene Anordnung (ein Buch, das Sie nicht umgeordnet haben) öffnet sich dann damit; ein Buch, das Sie angeordnet haben, behält seine Anordnung. Der Standard wird in Ihren Benutzereinstellungen gespeichert.

Um zur Standardanordnung zurückzukehren, wählen Sie im Einstellungsmenü (⚙) der Geschichte **Standardlayout wiederherstellen** und bestätigen Sie. Das ist die Anordnung, die Sie gespeichert haben, oder die Standardanordnung, wenn Sie keine gespeichert haben. Dabei werden nur die Tabs zurückgesetzt (und die Größen sowie die minimierten Tabs vergessen): Ihre Texte, der Tab, den jedes Panel anzeigt, und die Tabs von Erweiterungen bleiben erhalten, Letztere im ersten Panel.

<a id="writing-the-next-part"></a>

## Den nächsten Teil schreiben

1. Klicken Sie unten rechts auf **+**. Das Panel *Anweisungen für den neuen Zug* öffnet sich.
2. Füllen Sie die Felder aus. Alle sind optional, aber das Modell braucht zumindest eine gewisse Richtung:

   | Feld | |
   |---|---|
   | **Schauplatz der Szene** | Wo und wann der Teil spielt, z. B. *Der Leuchtturm, eine stürmische Nacht im Spätherbst*. |
   | **POV-Figur** | Aus wessen Perspektive der Teil geschrieben wird. |
   | **Anwesende Figuren** | Wer in der Szene ist und in welchem Zustand. |
   | **Anweisungen** | Was in diesem Teil geschehen soll. |

   *Schauplatz der Szene*, *POV-Figur* und *Anwesende Figuren* werden aus dem letzten Teil übernommen, sodass Sie nur ändern müssen,
   was anders ist. *Anweisungen* beginnt jedes Mal leer.
3. Klicken Sie auf **Generieren**.

![Das Panel „Anweisungen für den neuen Zug“](../../images/new-turn-instructions.png)

Der neue Teil erscheint am Ende und füllt sich, während das Modell ihn schreibt. Bei [Reasoning-Modellen](../inference-providers.md#reasoning-models) erscheint zuerst das Reasoning unter **Reasoning anzeigen**.

Während ein Teil generiert wird, verwandelt sich die Schaltfläche **+** in eine rote Schaltfläche **Stopp**. Wenn Sie stoppen, bleibt der bisher geschriebene Text als Teil erhalten.

<a id="while-a-part-is-generated"></a>

### Während ein Teil generiert wird

In den ersten Sekunden, in denen der Prompt aus dem Buch zusammengestellt wird, wartet das gesamte Buchfenster. Sobald das Modell zu schreiben beginnt, sind nur der neue Teil und die Teile davor gesperrt:

- **Der neue Teil** kann bis zu seiner Fertigstellung nicht angefasst werden: keine Bearbeitung, kein Menü.
- **Die Teile davor** bleiben, wo sie sind: Sie können sie bearbeiten, mit Anmerkungen versehen und neu entwerfen, aber nicht löschen, zusammenführen oder verzweigen, und die Geschichte bleibt auf ihrem Zweig (kein Swipe, kein Wechsel des Zweigs). Eine Änderung an einem früheren Teil oder am Lore erreicht den Teil, der gerade geschrieben wird, nicht: Sein Prompt wurde bereits zusammengestellt. Die Änderung gilt für das, was danach kommt.
- **Alles andere ist frei**: das Lore, die Einstellungen und der Prompt des Buchs, die Tabs der linken Leiste (Side Query, Handlungsbogen-Gliederung, Notizen ...), die Befehlsleiste. Eine Anfrage an das Modell wartet auf eine freie Verbindung des Modells, wenn die Generierung die einzige belegt.
- **Wartend**: ein zweiter Zug, Suchen und Ersetzen, ein Import in das Buch und das Massenlöschen. Auch die Tabs für den Baum und die Sicherung warten.

Was das Fenster ausgraut, wird auch abgelehnt, wenn ein Befehl, ein Agent oder eine Erweiterung es verlangt: Marginalia nennt, was im Weg ist (*This is in use: …*).

**Das Verlassen des Buchs beendet die Generierung.** Die Schaltfläche zum Verlassen fragt zuerst nach; *Ja* entspricht **Stopp**: Was angekommen ist, bleibt erhalten. Das Schließen des Browser-Tabs bewirkt dasselbe, und der Browser fragt nach, bevor der Tab geschlossen oder neu geladen wird, während ein Teil generiert wird. Ein kurzer Netzwerkausfall oder ein für eine Minute zugeklappter Laptop gilt nicht als Verlassen: Die Seite kommt zurück und zeigt, was in der Zwischenzeit angekommen ist.

Wenn das Modell einen Fehler zurückgibt (Server nicht erreichbar, falscher API-Schlüssel, Kontext zu lang ...), wird der Fehler angezeigt. Ist noch kein Text angekommen, bleibt die Geschichte, wie sie war: Ein neuer Teil oder Swipe wird entfernt, und ein neu generierter Teil erhält seinen vorherigen Text zurück. Text, der vor dem Fehler bereits angekommen ist, bleibt erhalten, wie bei **Stopp**. Beheben Sie das Problem und generieren Sie erneut.

Wie die Felder in den Prompt gelangen, legt der [User-Prompt](prompts.md#user-prompt) des Buchs fest. Beim Standard-User-Prompt erhält das Modell sie als *Current Location & Time*, *Point of View Character*, *Characters Currently Present / State* und *Plot Specifications for the Next Part*.

!!!
Der Text wird in Markdown geschrieben: `*italics*`, `**bold**`, `# Heading` und so weiter werden formatiert dargestellt. Ein Teil mit einer Überschrift `#` ist ein Kapitel für die Erweiterung [Chapter Marker](../extensions/chapter-marker.md).
!!!

<a id="drafting-the-instructions"></a>

### Die Anweisungen entwerfen

Sie wissen nicht, was als Nächstes geschehen soll? Mit **Anweisungen entwerfen** unter dem Feld *Anweisungen* des Panels lassen Sie das Modell die Anweisungen an Ihrer Stelle schreiben, so wie Sie es tun würden. Es öffnet sich ein Fenster mit:

| | |
|---|---|
| **Vorgabe** | Worum es in dem Teil gehen soll: eine grobe Idee, eine Richtung („sie stellt ihn wegen des Briefes zur Rede“) oder gar nichts, und das Modell führt die Geschichte dorthin, wohin sie sich entwickelt. Das Feld beginnt mit dem, was Sie bereits in *Anweisungen* eingegeben haben. |
| **Plan der Geschichte** | Nur wenn etwas einen liefert. Die [Arc Outline](../extensions/arc-outline.md#drafting-the-instructions-for-the-current-chapter) tut das, mit den Daten des aktuellen Kapitels. Nur lesbar; das Modell folgt ihm. |

**Anweisungen entwerfen** startet das Modell und streamt die Antwort in **Entworfene Anweisungen**, die Sie ändern oder leeren können, bevor Sie fortfahren; **Erneut entwerfen** versucht es noch einmal, **Stopp** behält, was angekommen ist. Nichts wird geändert, bis Sie auf **Als Anweisungen verwenden** klicken: Der Text ersetzt dann die *Anweisungen* des Panels (die anderen Felder bleiben unberührt), und das Panel öffnet sich wieder, bereit für **Generieren**.

Das Modell erhält die bisherige Geschichte (die ältere Geschichte als [Zusammenfassungen](summaries.md), wie bei einer Generierung), den Schauplatz der Szene, die POV-Figur und die anwesenden Figuren, die im Panel stehen, das Lore des letzten Teils, Ihre letzten Anweisungen als Beispiele dafür, wie Sie sie formulieren, Ihre Vorgabe und den Plan. Es sieht nicht die Lorebook-Einträge, die ein neuer Zug aktivieren würde. Die Anfrage ist der [Impersonate-Prompt](prompts.md#impersonate-prompt). Das Modell ist das des Buchs; das Entwerfen kostet Tokens wie jede Anfrage.

![Die Anweisungen des nächsten Zugs entwerfen](../../images/impersonate-dialog.png)

Dasselbe leistet der Befehl [`/impersonate`](../commands/index.md), der den Text zurückgibt. [Agenten](../agents.md) erhalten ihn nicht, sie schreiben die Geschichte mit eigenen Anweisungen.
<a id="the-settings-menu"></a>

## Das Einstellungsmenü

Das Einstellungsmenü (⚙) in der unteren Leiste fasst alles zusammen, was sich auf die ganze Geschichte auswirkt. **Suchen und Ersetzen** steht ganz oben; der Rest liegt in Untermenüs
(auch auf dem Smartphone, abgesehen von den Einträgen, die es nur am Desktop gibt):

| Untermenü | Einträge |
|---|---|
| **Darstellung** | **Stile für Text ändern**, **Generierten Text hervorheben** und **Anmerkungen am Rand** (nur am Desktop, der letzte Eintrag) |
| **Analyse** | **Einen Bereich von Abschnitten mit KI kommentieren**, **Zusammenfassungen erstellen**, **Lore-Notizen mit einem Agenten anfertigen**, **Automatische Anmerkungen**, **Phrasen-Beobachtungsliste**, **Tokens des Zweigs**, **Lore-Nutzung**, **Statistik** |
| **Import & Export** | **Importieren**, **Geschichte exportieren** (und die Einträge von Erweiterungen, die importieren oder exportieren, etwa **Anweisungen exportieren**) |
| **Bereinigung** | **Verlauf des Buchs löschen**, **Papierkorb des Verlaufs leeren**, **Massenlöschung** |
| **Layout** (nur am Desktop) | **Layout als meinen Standard speichern**, **Standardlayout wiederherstellen** |

Einträge, die [Erweiterungen](../extensions/index.md) mitbringen, stehen im passenden Untermenü oder am Ende des Menüs. Die Tastenkürzel der Einträge findest du unter
*Settings → Keyboard shortcuts*; dort wird ein Eintrag mit seinem Untermenü genannt (*Analyse › Statistik*). In den folgenden Abschnitten steht jeweils, wo sich ein Eintrag befindet.

<a id="the-part-menu"></a>

## Das Abschnittsmenü

Jeder Abschnitt hat oben rechts ein Menü (☰). **Bearbeiten**, **Änderungen verwerfen**, **Neu generieren**, **Variante**, **Überarbeiten**, **Verlauf** und **Bilder** stehen direkt im
Menü, **Löschen** ist der letzte Eintrag, und der Rest verteilt sich auf vier Untermenüs: **Anmerkungen** (*Abschnitt kommentieren*, *Mit KI kommentieren*), **Zusammenfassung**
(*Zusammenfassung generieren* / *Zusammenfassung anzeigen*, *Zusammenfassung löschen*), **Untersuchen** (*Prompt anzeigen*, *Prompts vergleichen*, *Token-Verbrauch*, *Lore-Nutzung*) und **Verzweigen & Zusammenführen** (*Geschichte verzweigen*,
*Mit dem vorherigen Abschnitt zusammenführen*). Ein Untermenü, das für den Abschnitt nichts enthält, wird nicht angezeigt. Der Reviewer fügt nach *Zusammenfassung* sein Untermenü **Prüfen** hinzu. Die Einträge:

| Eintrag | |
|---|---|
| **Bearbeiten** | Verwandelt den Text in ein bearbeitbares Feld. **Speichern** (derselbe Menüeintrag) speichert ihn. Auch wenn du eine Generierung startest oder den Tab verlässt, werden offene Änderungen gespeichert. |
| **Änderungen verwerfen** | Nur während der Text bearbeitet wird: schließt das Feld ohne zu speichern, der Abschnitt behält den Text, mit dem er zuletzt gespeichert wurde. Wenn du den Text geändert hast, wirst du vorher gefragt. |
| **Neu generieren** | Schreibt den letzten Abschnitt noch einmal und ersetzt seinen Text. Nur beim letzten Abschnitt. |
| **Variante** | Schreibt eine andere Fassung des letzten Abschnitts und behält die alte als eigenen Zweig. Nur beim letzten Abschnitt. Siehe [Zweige & Geschichtsbaum](branches-and-story-tree.md#trying-another-version-of-the-last-part). |
| **Überarbeiten** | Lässt das Modell diesen Abschnitt nach deinen Anweisungen neu schreiben, bei jedem beliebigen Abschnitt, siehe [unten](#redrafting-a-part). Nicht, während der Text bearbeitet wird. |
| **Verlauf (n)** | Die [Fassungen des Textes](version-history.md) des Abschnitts, mit der Anzahl der Fassungen: Du kannst sie vergleichen, eine zurückholen oder eine benennen. Nicht, während der Text bearbeitet wird. |
| **Abschnitt kommentieren** | Legt eine [Notiz](annotations.md#making-an-annotation) zum ganzen Abschnitt an. Um einzelne Wörter zu kommentieren, markiere sie und klicke mit der rechten Maustaste (**Auswahl kommentieren**). |
| **Mit KI kommentieren** | Lässt ein Modell den [Abschnitt prüfen](annotations.md#letting-a-model-annotate) und Notizen vorschlagen. Nicht, während der Text bearbeitet wird. Für mehrere Abschnitte auf einmal nutze **Einen Bereich von Abschnitten mit KI kommentieren** im Einstellungsmenü (⚙), für jeden neuen Abschnitt **Automatische Anmerkungen** (siehe [Anmerkungen](annotations.md#annotating-every-new-part-automatically)). |
| **Geschichte verzweigen** | Beginnt von diesem Abschnitt aus einen neuen Zweig, siehe [Zweige & Geschichtsbaum](branches-and-story-tree.md#branching-from-an-earlier-part). |
| **Mit dem vorherigen Abschnitt zusammenführen** | Hängt den Text dieses Abschnitts an den Abschnitt davor an, siehe [unten](#merging-a-part-into-the-previous-one). Nicht beim ersten Abschnitt. |
| **Prompt anzeigen** | Zeigt den genauen Prompt, der für diesen Abschnitt an das Modell geschickt wurde, in den Tabs *YAML*, *JSON* und *Roh*. |
| **Token-Verbrauch** | Zeigt, wie der Kontext des Modells für diesen Abschnitt genutzt wurde: ein Diagramm der Teile des Prompts (Anweisungen des Modells, Lore, die Bilder der Lore, Zusammenfassungen, bisherige Geschichte, deine Anweisungen, für die Antwort freigehaltener Platz) und die Größe jeder Nachricht, die an das Modell ging. Wenn ein Teil der Geschichte nicht hineinpasste, steht dort, wie viele Abschnitte ausgelassen wurden. Abschnitte, die geschrieben wurden, bevor dies aufgezeichnet wurde, haben kein Diagramm. |
| **Lore-Nutzung** | Listet die Einträge des [Lorebooks](../lorebooks/index.md) auf, die in den Prompt dieses Abschnitts eingegangen sind, mit den Tokens, die jeder gekostet hat, und dem, was ihn gefunden hat (der Prompt oder der Inhalt eines anderen Eintrags, wenn das Lorebook tiefer durchsucht). Bei Abschnitten, die von Hand getippt, vor der Aufzeichnung geschrieben oder für ein Buch ohne Lorebook geschrieben wurden, steht, dass nichts aufgezeichnet wurde. Für das ganze Buch nutze **Lore-Nutzung** im Einstellungsmenü (⚙), siehe [unten](#which-lore-entries-were-used). |
| **Bilder** | Hängt Bilder an den Abschnitt, siehe [Bilder](#images). |
| **Zusammenfassung generieren** / **Zusammenfassung anzeigen** | Fasst die Geschichte bis zu diesem Abschnitt zusammen oder zeigt die Zusammenfassung, siehe [Zusammenfassungen](summaries.md). |
| **Zusammenfassung löschen** | Entfernt die Zusammenfassung dieses Abschnitts. Bei einer [Meta-Zusammenfassung](summaries.md#meta-summaries) wird gefragt, ob sie aufgelöst oder ganz gelöscht werden soll. |
| **Löschen** | Löscht den Abschnitt, siehe [unten](#deleting-a-part). |

*Neu generieren* und *Variante* verwenden die Details des Zugs des letzten Abschnitts (siehe [unten](#turn-details)). Um zu ändern, was
geschehen soll, bearbeite sie zuerst.

![Das Menü eines Abschnitts mit geöffnetem Untermenü „Untersuchen“](../../images/story-part-menu.png)

![Token-Verbrauch eines Abschnitts](../../images/token-usage.png)

<a id="part-metadata"></a>

## Metadaten des Abschnitts

Neben jedem Abschnitt:

| | |
|---|---|
| **Order #n \| DB ID: m** | Die Position des Abschnitts im Zweig und seine ID in der Datenbank. |
| **Modell** | Der Inferenzanbieter, der den Abschnitt geschrieben hat. |
| **Tokens: x (y)** | `x` Tokens Text im Abschnitt, `y` Tokens im Prompt, der ihn erzeugt hat. |
| **Wörter** | Wörter im Abschnitt. |
| **Details des Zugs** | Die Anweisungen, nach denen der Abschnitt geschrieben wurde. |

<a id="turn-details"></a>

### Details des Zugs

**Details des Zugs** öffnet den *Schauplatz der Szene*, die *POV-Figur*, die *Anwesenden Figuren* und die *Anweisungen*, nach denen der Abschnitt
geschrieben wurde. Beim letzten Abschnitt lassen sie sich ändern (Änderungen werden sofort gespeichert) und werden von *Neu generieren* und
*Variante* verwendet. Bei früheren Abschnitten sind sie schreibgeschützt.

![Details des Zugs eines Abschnitts](../../images/turn-details.png)

<a id="editing-the-text"></a>

## Den Text bearbeiten

Generierter Text gehört dir, du kannst ihn ändern. Wähle im Abschnittsmenü **Bearbeiten**, ändere den Text und wähle **Speichern**. Bearbeitete
Abschnitte werden so an das Modell geschickt, wie du sie bearbeitet hast.

Wenn du einen Abschnitt bearbeitest, den eine [Zusammenfassung](summaries.md) abdeckt, wird diese Zusammenfassung veraltet; Marginalia bemerkt das bei der nächsten
Generierung und verwirft die Zusammenfassung. Damit das nicht überraschend geschieht, prüft **Speichern** zuerst den neuen Text: Würden dadurch
Zusammenfassungen veralten, nennt ein Fenster ihre Anzahl und bietet **Zurück zur Bearbeitung** (nichts wird gespeichert, der Editor bleibt
mit deinem Text geöffnet), **Trotzdem speichern** (die Zusammenfassungen veralten) und **Speichern und Zusammenfassungen neu validieren** (der Text wird
gespeichert und die Zusammenfassungen bleiben gültig, für eine Änderung, die nicht verändert, was sie aussagen, etwa einen Tippfehler). Die Prüfung erfolgt bei
**Speichern** (Menü, Tastenkürzel und Schaltfläche im Editor); automatische Speicherungen, zum Beispiel wenn du bei geöffnetem Editor eine Generierung
startest, fragen nicht nach.

<a id="keyboard-shortcuts"></a>

## Tastenkürzel

Am Computer (das [Smartphone-Layout](../phone.md) hat keine) lässt sich der Schreibablauf mit der Tastatur steuern:

| Taste | |
|---|---|
| `+` | Öffnet das Fenster *Anweisungen für den neuen Zug* mit dem Cursor in *Anweisungen*. |
| `Ctrl+Enter` | Generiert aus dem geöffneten Fenster. `Esc` schließt es; die Tastatur steuert dann wieder die Geschichte. |
| `Ctrl+.` | Stoppt die laufende Generierung. |
| `s` / `r` | **Variante** / **Neu generieren** für den letzten Abschnitt. |
| `e` | Öffnet den Editor des Abschnitts, der auf dem Bildschirm am deutlichsten zu sehen ist (der letzte Abschnitt, wenn keiner zu sehen ist). |
| `Ctrl+S` | Speichert den Abschnitt, der gerade bearbeitet wird (auch während der Cursor in seinem Text steht). |
| `/` | Setzt den Cursor in die Befehlsleiste (zuerst wird der Geschichten-Tab angezeigt). |
| `Ctrl+Shift+F` | Öffnet den Tab *Gliederung* und setzt den Cursor in die Suche des Zweigs (`Enter` / `Shift+Enter` springen zum nächsten / vorherigen Treffer). |
| `Ctrl+Shift+H` | Öffnet das Fenster *Suchen und Ersetzen* des Buchs. |
| `a` | **Auswahl kommentieren**: legt eine Notiz zum Text an, der in einem Abschnitt markiert ist. |
| `Alt+PageDown` / `Alt+PageUp` | Zeigt den nächsten / vorherigen Tab und geht dabei in der Reihenfolge des Layouts durch die Tabs aller Bereiche, am Ende wieder von vorn. |

Eine Taste ohne `Ctrl`, `Alt` oder `Meta` (etwa `+`, `s`, `r`, `e`, `a`, `/`) funktioniert nur, wenn kein Textfeld den Fokus hat, sodass sie
beim Tippen nie stört. Die Tastenkürzel funktionieren im Geschichten-Tab des geöffneten Buchs und nicht, solange ein anderes Fenster
darüber geöffnet ist. Die Schaltflächen zeigen ihre Taste im Tooltip, und das Menü des letzten Abschnitts zeigt sie hinter *Bearbeiten*, *Neu generieren* und *Variante*. Auf dem Mac funktioniert `Cmd` dort, wo eine Taste `Ctrl` nennt (es sei denn, du hast diese `Cmd`-Taste einer anderen Aktion zugewiesen). Du kannst jede Taste unter
[Settings → Keyboard shortcuts](../account.md#keyboard-shortcuts) ändern.
<a id="deleting-a-part"></a>

## Einen Abschnitt löschen

**Löschen** entfernt den Abschnitt aus der Geschichte. Die nachfolgenden Abschnitte bleiben erhalten und setzen beim vorherigen Abschnitt an. Wenn Sie also einen Abschnitt mitten in der Geschichte löschen, wird er einfach herausgenommen. Wenn Sie den letzten Abschnitt löschen, wird der Abschnitt davor zum neuen Ende des Zweigs.

<a id="deleting-many-parts-at-once"></a>

### Viele Abschnitte auf einmal löschen

Das Einstellungsmenü (⚙) enthält **Massenlöschung**. Wenn Sie sie einschalten, erscheint links neben jedem Abschnitt ein Kontrollkästchen, und unter der Geschichte wird eine Leiste mit der Anzahl der markierten Abschnitte und einer Schaltfläche **Löschen** angezeigt. Markieren Sie die Abschnitte, die Sie loswerden möchten (die Markierungen bleiben beim Scrollen erhalten, denn die Geschichte lädt nur ein Fenster der Abschnitte). Mit **Shift + Klick** auf ein Kontrollkästchen markieren (oder entfernen) Sie alle Abschnitte zwischen diesem und dem zuvor angeklickten. Ein markierter Abschnitt wird rot eingefärbt. Drücken Sie dann **Löschen**: Nach einer Bestätigung werden die Abschnitte nacheinander gelöscht, begleitet von einem Fortschrittsbalken, der sich nicht anhalten lässt. Sie werden genauso gelöscht wie ein einzelner Abschnitt: Die Abschnitte, die auf einen gelöschten Abschnitt folgten, setzen beim vorherigen Abschnitt an, und die gelöschten Abschnitte landen im Papierkorb. Danach wird die Geschichte erneut angezeigt und die Massenlöschung ist ausgeschaltet. Mit **Abbrechen** in der Leiste oder indem Sie **Massenlöschung** erneut wählen, schalten Sie sie aus, ohne etwas zu löschen. Auch das Starten einer Generierung schaltet sie aus. Ein markierter Abschnitt, an dem gerade ein Fenster oder eine Übersetzung arbeitet, bleibt in der Geschichte erhalten, und Marginalia sagt Ihnen, was ihn belegt.

![Massenlöschung mit einigen markierten Abschnitten](../../images/story-mass-delete.png)

<a id="redrafting-a-part"></a>

## Einen Abschnitt überarbeiten

**Neu generieren** und **Variante** wirken nur auf den letzten Abschnitt und schreiben ihn von Grund auf neu. **Überarbeiten** funktioniert bei jedem Abschnitt, auch bei einem alten mitten in der Geschichte, und behält, was Sie nicht ändern lassen möchten. Wählen Sie **Überarbeiten** im Menü des Abschnitts:

1. Schreiben Sie in **Anweisungen für die Überarbeitung**, was sich ändern soll: *mehr Dialog zwischen den beiden*, *den Kampf länger machen*, *die Erklärung der Karte entfernen*, *das Ende so lassen, wie es ist*. Bei leeren Anweisungen wird der Abschnitt mit denselben Ereignissen noch einmal geschrieben.
2. Wählen Sie unter **Länge**, ob der Abschnitt **Kürzer** oder **Länger** werden soll (Standard ist **Gleiche Länge**): Ein Satz, der dies verlangt, wird hinter Ihre Anweisungen gesetzt (siehe [Redraft Shorter Prompt und Redraft Longer Prompt](prompts.md#redraft-shorter-and-longer)).
   Wählen Sie **Überarbeiten**. Der Text läuft in **Überarbeiteter Text** ein; **Stopp** beendet das vorzeitig. Wählen Sie **Erneut überarbeiten** für einen weiteren Versuch, wenn Sie möchten mit anderen Anweisungen. **Unterschiede** zeigt Wort für Wort, was sich gegenüber dem Abschnitt geändert hat.
   Wenn der Abschnitt offene [Kommentare](annotations.md) hat, übergibt **Deal with the open annotations of the part** (zunächst angehakt) diese ebenfalls an das Modell, und **Anwenden** markiert sie als erledigt.
3. Der überarbeitete Text ist ein Feld, das Sie weiter bearbeiten können (das Symbol in seiner Ecke lässt es auf den gesamten Text anwachsen), und **Unterschiede** folgt Ihren Änderungen. **Anwenden** ersetzt den Text des Abschnitts damit; **Schließen** verwirft ihn. Vor **Anwenden** ändert sich nichts im Buch.

![Das Überarbeitungsfenster: die Anweisungen, der neue Text und die Unterschiede](../../images/redraft-dialog.png)

Das Modell erhält die [Überarbeitungs-Prompts](prompts.md#redraft-prompt): den Abschnitt, Ihre Anweisungen, die Geschichte vor dem Abschnitt (die ältere Geschichte als [Zusammenfassungen](summaries.md), wo gültige vorhanden sind, den Rest als Text, wobei der neueste Abschnitt zuerst kommt, wenn nicht alles hineinpasst), so viel von der Geschichte nach dem Abschnitt, wie hineinpasst (bis zu einem Viertel des Platzes), das Wissen, das die Lorebooks diesem Abschnitt jetzt liefern (für den Zug des Abschnitts neu berechnet, sodass sich die Änderung eines Eintrags in der Überarbeitung niederschlägt; das Wissen, mit dem der Abschnitt geschrieben wurde, wird nur verwendet, wenn das Buch kein Lorebook hat), die Erzählperspektive, die Zeitform und den Stil des Buchs sowie die Szenerie, die Perspektivfigur, die anwesenden Figuren und die Anweisungen des Zugs, aus dem der Abschnitt stammt. Die Geschichte nach dem Abschnitt ist dabei, damit der neue Text weiterhin in sie übergeht: Ereignisse, auf die sich die folgenden Abschnitte stützen, sollten erhalten bleiben.

Der Abschnitt behält seinen Platz, seine Zusammenfassung, seine Bilder und die Angaben dazu, wie er generiert wurde; der Text, seine Wörter und Tokens werden ersetzt, und der Abschnitt gilt als bearbeitet. Das Anwenden der Überarbeitung ist eine Bearbeitung wie **Speichern** im Editor, daher werden [Zusammenfassungen](summaries.md), die den alten Text beschreiben, veraltet, und Marginalia sagt Ihnen, wie viele. Eine Zusammenfassung des Abschnitts selbst gehört dazu.

Wenn eine Zusammenfassung den Abschnitt beschreibt (der Abschnitt hat eine, oder ein neuerer Abschnitt des Zweigs hat eine), enthält das Fenster das Kontrollkästchen **Revalidate the summaries this redraft makes outdated**, zunächst nicht angehakt. Haken Sie es an, wenn die Zusammenfassungen noch das Richtige sagen (die Überarbeitung hat den Wortlaut geändert, nicht das Geschehen): **Anwenden** berechnet dann ihren Hash neu, und sie bleiben gültig. Lassen Sie es nicht angehakt, wenn sich die Ereignisse geändert haben, und erstellen Sie die Zusammenfassungen neu.

Das Fenster blockiert die Geschichte nicht, siehe [Neben dem Fenster arbeiten](#working-beside-the-redraft-and-annotation-windows).

<a id="working-beside-the-redraft-and-annotation-windows"></a>

### Neben den Fenstern zum Überarbeiten und Kommentieren arbeiten

Auf einem Computer stehen die Fenster **Überarbeiten** und **Mit KI kommentieren** rechts neben der Geschichte und lassen sie bedienbar: Sie können die Geschichte lesen, scrollen und bearbeiten, während das Modell schreibt. Ziehen Sie ein Fenster an seinem Titel, um es zu verschieben, oder an seinem Rand, um seine Größe zu ändern. Der Pfeil (⌄) im Titel klappt ein Fenster in das [Panel der Läufe](#the-panel-of-the-runs) unten links auf der Seite ein: Das Modell arbeitet weiter, **Öffnen** (oder ein Klick auf den Eintrag) holt das Fenster zurück, und **Stopp** hält das Modell an (ist es fertig, schließt **Schließen** das Fenster). Auf einem Smartphone verdecken die Fenster weiterhin die Geschichte, lassen sich aber ebenso einklappen.

![Das Überarbeitungsfenster neben der Geschichte, während das Modell schreibt, und der Lauf im Panel unten links](../../images/redraft-beside-story.png)

**Schließen und Stopp sind zwei verschiedene Dinge.** Das **Stopp** des Fensters hält das Modell an, und das Fenster bleibt mit dem, was bis dahin eingetroffen ist. **Schließen**, während das Modell arbeitet, hält es nicht an: Das Fenster klappt ins Panel ein, und das Modell arbeitet in seiner Warteschlange weiter; seine Antwort steht im Fenster, wenn Sie es wieder öffnen. Schließen Sie ein Fenster, dessen Modell fertig ist, oder wählen Sie im Panel **Schließen**, ist es weg; wenn Sie das Buch oder den Browser-Tab schließen, wird auch ein eingeklapptes Fenster beendet. Dasselbe gilt für die anderen Fenster, die auf ein Modell warten: eine **Zusammenfassung** (und *Zusammenfassungen erstellen*, *Rewrite all summaries*), den [Reviewer](../extensions/reviewer.md), die Buchbeschreibung, die Generatoren für Lore und Gliederung, die Bild- und Manga-Generatoren und den Persona-Schreiber der Beta Readers. Die Fenster *Studio* und *Convert* des Hörbuchs blockieren die Seite ebenfalls nicht; sie zu schließen hat die Konvertierung nie angehalten.

Solange ein Fenster zu einem Abschnitt geöffnet (oder eingeklappt) ist, zeigt der Abschnitt neben seinem Menü, was gerade geschieht (*Redrafting · The book*), und **Neu generieren**, **Variante**, **Überarbeiten**, **Mit KI kommentieren**, **Merge into previous** und **Löschen** sind für diesen Abschnitt ausgeschaltet, damit das Fenster seinen Abschnitt nicht verliert. Den Abschnitt zu bearbeiten bleibt möglich. Wenn Sie das Buch schließen, werden seine Fenster geschlossen und ihre Modelle angehalten. Ein Abschnitt, an dem ein [Übersetzer](../extensions/real-language-translator.md) arbeitet, zeigt auf dieselbe Weise *Die Rede des Abschnitts wird übersetzt ...*, und zwei Übersetzer arbeiten nie gleichzeitig an einem Abschnitt: Der zweite meldet, dass der Abschnitt belegt ist.

- Wenn Sie eine Überarbeitung des ganzen Abschnitts mit **Anwenden** übernehmen und der Abschnitt nach dem Öffnen des Fensters geändert wurde (Sie haben ihn inzwischen bearbeitet), fragt Marginalia zuerst nach: **Unterschiede** vergleicht dann den Abschnitt, wie er jetzt ist, mit der Überarbeitung, sodass Sie sehen, was das Anwenden ersetzen würde; wählen Sie **Trotzdem anwenden** oder **Abbrechen**. Eine Überarbeitung, die sich [selbst anwendet](annotations.md#annotating-every-new-part-automatically), tut das nicht, wenn der Abschnitt geändert wurde: Das Fenster wartet stattdessen auf Sie.
- Wenn der Abschnitt gelöscht wurde, bevor Sie die Überarbeitung mit **Anwenden** übernehmen oder die Kommentare hinzufügen, sagt das Fenster es Ihnen, schreibt nichts und schließt sich.
<a id="the-panel-of-the-runs"></a>

### Das Panel der Läufe

Alles, was gerade mit einem Modell an Ihren Büchern arbeitet, ist unten links auf jeder Seite aufgelistet: eine Generierung, eine Überarbeitung oder eine Annotation, eine Übersetzung durch den [Real-Language](../extensions/real-language-translator.md)- oder den [Conlang](../extensions/conlang-translator.md)-Übersetzer, eine Neufassung der Zusammenfassungen, der Knowledge Tracker beim Lesen der Geschichte, eine [Audiobook](../extensions/audiobook.md)-Umwandlung, ein Befehl der Befehlsleiste, der eine Weile dauert (*Anweisungen entwerfen*, eine Zusammenfassung ...: sein Fenster steht am Rand und lässt sich wie die anderen einklappen), ein [Agent](../agents.md) bei der Arbeit. Auch die Fenster, in denen Sie auf eine Antwort warten, werden aufgelistet, solange das Modell antwortet: **Impersonate**, der Hilfe-Assistent, eine schnelle Übersetzung, der Conlang-Designer, ein Chat von Side Query (und die Benennung des Tabs), Beta Readers oder der Plot-Assistent. Das Panel zeigt Ihre Läufe von **allen Ihren geöffneten Seiten** (einem anderen Tab, dem Smartphone), nicht nur die auf dieser Seite gestarteten. Läuft nichts, wird nichts angezeigt. Auch das Fenster des Knowledge Trackers und des State Trackers ist ein Eintrag des Panels: Wird es geschlossen, während das Modell arbeitet, klappt es sich dort ein.

![Das geöffnete Panel der Läufe: die Überarbeitung darin eingeklappt, mit dem Ende des Modelltextes, Öffnen und Stopp](../../images/runs-panel.png)

- **Abgeschlossen** (eingeklappt) ist es eine kleine Leiste: der erste Lauf, wie viele weitere es gibt (*Translating the speech of the part... · 2 more*) und ein bewegter Balken, solange ein Modell arbeitet. Klicken Sie darauf, um die Liste zu öffnen; sie öffnet sich von selbst, wenn Sie ein Fenster hineinklappen. Sind einige Läufe beendet, schließt das **×** (*Leeren*) alle auf einmal, ohne die Liste zu öffnen.
- **Geöffnet** zeigt jeder Lauf, was er tut, das Buch, wie lange er läuft, worauf er wartet und das Ende dessen, was das Modell schreibt:
  - *Waiting for the model: 2 requests before this one*, wenn das Modell mit anderen Anfragen beschäftigt ist (siehe *Verbindungen* in [Inference providers](../inference-providers.md));
  - *Das Modell denkt nach ...* oder *Das Modell schreibt ...*, darunter das Ende seines Denkens oder seiner Antwort;
  - *Wartet auf dich*, wenn der Lauf auf eine Entscheidung von Ihnen wartet (eine Überarbeitung zum Anwenden, ein Vorschlag des Knowledge Trackers zum Prüfen, die Frage des Prompt Inspectors vor einer Generierung, ein Befehl des Plot-Assistenten, den Sie erlauben müssen).
- **Pausieren** (bei [dem, was auf einen generierten Teil folgt](#what-follows-a-generated-part), und bei **Automatisch schreiben** des Planners) lässt den laufenden Schritt zu Ende gehen und hält den Lauf dann vor seinem nächsten Schritt an: *Pausiert nach diesem Schritt*, solange der Schritt arbeitet, danach *Paused, goes on at ...* (oder *Pausiert, bis Sie fortsetzen*). **Fortsetzen** lässt ihn weiterlaufen.

  ![Ein pausierter Lauf von Automatisch schreiben im Panel der Läufe, mit Fortsetzen und Stopp](../../images/runs-panel-paused.png)
- **Stopp** beendet den Lauf, wo auch immer er gestartet wurde. **Öffnen** oder ein Klick auf den Eintrag zeigt ein eingeklapptes Fenster wieder an (nur auf der Seite, auf der es geöffnet wurde) oder den Lauf selbst; es heißt **Prüfen**, wenn der Lauf auf Sie wartet. Ein Lauf des Knowledge Trackers öffnet sein Buch auf dieser Seite (wenn hier kein anderes Buch geöffnet ist; andernfalls werden Sie zuerst gebeten, dieses zu schließen), wechselt zum Tab Wissen und zeigt die Prüfung. Das **Stopp** eines Agenten pausiert ihn. **Schließen** schließt ein Fenster endgültig (und stoppt sein Modell).
- **Was beendet ist**, bleibt zwei Stunden lang unterhalb der laufenden Einträge in der Liste, mit dem Ergebnis (*Abgeschlossen*, *Fehlgeschlagen*) und der Dauer: eine Übersetzung, Zusammenfassungen, das, was auf einen Teil folgte, die Sitzung eines Agenten, ein Import, Arbeit, die weiterlief, nachdem Sie die Seite verlassen hatten. **Schließen** nimmt den Eintrag aus der Liste. Eine Generierung der Geschichte und die von Ihnen gestoppten Läufe werden nicht aufbewahrt.
- Auf einem Computer können Sie das Panel an seinem Griff (⋮ an der linken Seite) verschieben; es bleibt in diesem Browser dort, wo Sie es lassen. In der unteren Hälfte der Seite wächst es beim Öffnen nach oben, wie in seiner Ecke, und es bleibt immer innerhalb der Seite. Steht es dort, wo der runde Button der [globalen Notizen](../notes.md) oder des [Hilfe-Assistenten](../administration/help-assistant.md) sitzt (über einem Buch befinden sich alle in der linken unteren Ecke), weichen die Buttons aus und kommen zurück, sobald der Platz frei ist.

Wenn ein von Ihnen gestarteter Lauf endet, nachdem seine Seite geschlossen wurde, sendet eine andere geöffnete Seite von Ihnen ihre [Benachrichtigung](../account.md#notifications) (bei den Läufen, die eine haben, etwa die Neufassung der Zusammenfassungen).

**Was abgelehnt wird, solange etwas läuft.** Der nächste Teil wird nicht generiert, solange ein Fenster zum [Überarbeiten](#redrafting-a-part) des Buches geöffnet ist (schließen Sie es vorher oder wenden Sie es an) oder ein Befehl der Befehlsleiste kurz vor dem Generieren steht. Ein Teil wird nicht mit dem vorherigen Teil zusammengeführt, solange ein Fenster oder eine Übersetzung an diesem arbeitet, und Suchen und Ersetzen lässt den Teil aus, den eine Generierung gerade schreibt (er wird als übersprungen gezählt). Ein [Agent](../agents.md) startet nicht auf einem Buch, das in einem Fenster geöffnet ist oder an dem etwas anderes arbeitet. Warten mehrere Läufe auf ein Modell, kommt Ihre nächste Generierung vor der Annotation, Übersetzung oder dem Audio des vorherigen Teils an die Reihe.

<a id="redrafting-only-a-passage"></a>

### Nur eine Passage überarbeiten

Um ein paar Sätze neu zu schreiben und den Rest des Teils unangetastet zu lassen, markieren Sie sie im Text des Teils und klicken mit der **rechten Maustaste** (auf dem Smartphone: langes Drücken): Das Menü enthält **Auswahl überarbeiten**. (Das Menü ☰ des Teils wird dafür nicht angeboten, weil das Öffnen die Auswahl in manchen Browsern verlieren kann.) Das Fenster funktioniert wie oben, mit zwei Unterschieden: Es zeigt den **Ausgewählten Text**, und die Überarbeitung ist nur der Text, der ihn ersetzt. Das Modell erhält den ganzen Teil mit markierter Auswahl sowie die Geschichte und den Lore drumherum, sodass sich die neue Passage an die Sätze davor und danach anfügt. **Unterschiede** vergleicht die Auswahl mit dem überarbeiteten Text; **Anwenden** setzt den überarbeiteten Text an die Stelle der Auswahl und behält den Rest des Teils bei, einschließlich des Leerzeichens oder Zeilenumbruchs an den Rändern der Auswahl. Bei geöffneten [Annotationen](annotations.md) bietet das Kontrollkästchen nur diejenigen an, deren Passage sich mit der Auswahl überschneidet. Wurde der Teil geändert, nachdem Sie den Text markiert haben (in einem anderen Fenster), lehnt **Anwenden** ab, und Sie markieren ihn erneut. Solange der Teil bearbeitet wird, gilt die Auswahl im Editor, und die Bearbeitung wird zuvor gespeichert.


<a id="what-follows-a-generated-part"></a>

### Was auf einen generierten Teil folgt

Wenn ein von Ihnen generierter Teil (von der Seite oder der Befehlsleiste aus) vollständig ist, kann das Buch von selbst noch mehr damit tun, in dieser Reihenfolge:

1. **Kommentieren**: Die [automatische Annotation](annotations.md#annotating-every-new-part-automatically) prüft den Teil.
2. **Phrasen markieren**: Die [Phrasen-Beobachtungsliste](annotations.md#watching-for-phrases) annotiert die Phrasen, die sie findet (kein Modell).
3. **Überarbeiten**: Der Teil wird neu geschrieben, um die Anmerkungen zu berücksichtigen.
4. **Übersetzen**: Die [Real-Language](../extensions/real-language-translator.md)- und die [Conlang](../extensions/conlang-translator.md)-Übersetzer übersetzen seine Reden.
5. **Wissen** und **Zustand**: Der [Knowledge Tracker](../extensions/knowledge-tracker.md) und der [State Tracker](../extensions/state-tracker.md) lesen ihn, beide gleichzeitig.
6. **Audio**: Das [Audiobook](../extensions/audiobook.md) macht daraus Audio.

Es laufen nur die Schritte, die das Buch eingeschaltet hat. Sie laufen auf dem Server, die Seite darf also geschlossen werden, und sie sind ein Eintrag im [Panel der Läufe](#the-panel-of-the-runs): *After part 14: Annotate ✓ · Redraft … · Translate*, mit dem Text des Modells und einem **Stopp**. Was den Text verändert, kommt zuerst, damit der Tracker und das Audio den endgültigen Text erhalten. Ein Schritt, der auf Sie wartet (Anmerkungen oder eine Überarbeitung zur Auswahl), öffnet sein Fenster, und der Eintrag hat **Prüfen**, um es auf einer anderen Seite zu öffnen.

- **Pausieren** am Eintrag lässt den laufenden Schritt zu Ende gehen und hält den nächsten an, zum Beispiel um nach der Annotation Anmerkungen zu korrigieren oder zu ergänzen, bevor die Überarbeitung läuft. Der Eintrag zeigt *Paused, goes on at ...*; **Fortsetzen** lässt ihn sofort weiterlaufen. Nach den Minuten, die bei **Minuten, die ein pausierter Lauf wartet** in [Ihren Einstellungen](../account.md#general-settings) stehen (15, wenn Sie nichts ändern), läuft er von selbst weiter; bei 0 wartet er, bis Sie **Fortsetzen** drücken. **Stopp** funktioniert auch während der Pause und gilt wie alles andere auf dem Server: Das Schließen der Seite ändert nichts.
- **Stopp**, das Schließen eines Fensters, das auf Sie wartet, oder ein fehlgeschlagener Schritt beendet den Ablauf an dieser Stelle: Was getan wurde, bleibt, der Rest läuft nicht, und eine Meldung nennt, was übrig ist und von Hand erledigt werden muss (jeder Schritt hat seine eigene Aktion am Teil).
- Solange die **Überarbeitung** läuft, kann der nächste Teil nicht generiert werden (Ihnen wird gesagt, durch welchen Lauf); während die anderen Schritte laufen, geht es.
- Der Teil kann nicht gelöscht werden, bis sein Text endgültig ist; wird er erneut generiert, endet, was auf seine frühere Version folgte.
- Ein [Agent](../agents.md) führt diese Schritte mit seinen eigenen Befehlen aus: Auf einen von einem Agenten generierten Teil folgt nichts.
<a id="merging-a-part-into-the-previous-one"></a>

## Einen Abschnitt mit dem vorherigen zusammenführen

Ein Modell, das mitten im Satz aufgehört hat (Antwortlimit, unterbrochene Verbindung), lässt sich nicht zuverlässig dazu bringen, denselben Text einfach „fortzusetzen“. Schreiben Sie stattdessen den nächsten Abschnitt (*dort weiterschreiben, wo der letzte Abschnitt aufgehört hat*) und verbinden Sie die beiden mit
**Mit dem vorherigen Abschnitt zusammenführen** im Menü des zweiten Abschnitts. Es öffnet sich eine Übersicht zur Prüfung:

- **Texte verbinden mit**: eine Leerzeile, ein Zeilenumbruch, ein Leerzeichen oder nichts. Die Vorauswahl richtet sich nach dem Ende des vorherigen Textes: ein Absatz nach einem Text, der mit einem vollständigen Satz endete, ein Leerzeichen nach einem abgebrochenen.
- **Szenerie**, **POV-Figur**, **anwesende Figuren** und **Anweisungen** beider Durchgänge, zusammengefasst in Feldern, die Sie bearbeiten können. Was beide Durchgänge am Anfang gemeinsam haben, bleibt nur einmal erhalten („Schreibe das Duell. Fasse dich kurz“ und „Schreibe das Duell. Füge Regen hinzu“ ergeben das erste, und „Füge Regen hinzu“ in der nächsten Zeile).
- **Daten**: was die beiden Abschnitte speichern, Wert für Wert (zum Beispiel die [Variablen](../templates/macros.md) der Geschichte und die Daten von Erweiterungen), mit der Angabe, ob der Wert gleich, verschieden oder nur in einem der Abschnitte vorhanden ist. Der zusammengeführte Abschnitt behält den Wert des **späteren Abschnitts** (dort steht die Geschichte jetzt), es sei denn, Sie wählen dafür den Wert des vorherigen Abschnitts oder lassen den Wert weg. Gleiche Werte sind ausgeblendet, solange Sie sie nicht anzeigen lassen.

![Die Übersicht, bevor ein Abschnitt mit dem vorherigen zusammengeführt wird](../../images/part-merge-dialog.png)

Der vorherige Abschnitt behält seinen Platz, seine Zusammenfassung und die Angaben dazu, wie er generiert wurde (Prompt, Modell, Zeiten); er erhält den verbundenen Text, das verbundene Reasoning und die Bilder, und seine Wörter und Tokens werden neu gezählt. Der Abschnitt, den Sie zusammengeführt haben, wird gelöscht (er liegt im [Papierkorb](../trash.md)), und was auf ihn folgte, setzt sich vom vorherigen Abschnitt aus fort. Zusammenfassungen, die die beiden Abschnitte abdecken, werden veraltet, wie nach einer Bearbeitung. Der [Verlauf](version-history.md#backups-copies-and-the-trash) des zusammengeführten Abschnitts wird entfernt, und der bestehende Abschnitt hat den verbundenen Text als Version **Zusammengeführt**. Der Abschnitt lässt sich nicht zusammenführen, wenn er der erste Abschnitt des Buches ist oder wenn der Abschnitt davor weitere Fortsetzungen hat (Varianten des Abschnitts): Löschen Sie diese oder machen Sie sie zuerst zu einem Zweig.

<a id="images"></a>

## Bilder

Ein Abschnitt kann Bilder haben: eine Karte, ein Figurenporträt, eine Illustration. Wählen Sie im Abschnittsmenü **Bilder**, um die Liste der Bilder des Abschnitts zu öffnen.

![Der Dialog „Bilder“ eines Abschnitts](../../images/images-dialog.png)

- **Bild hinzufügen** (oder eine Datei darauf ziehen) lädt ein Bild im Format PNG, JPEG, GIF oder WebP mit bis zu 10 MB hoch. WebP-Bilder werden beim Hochladen in PNG umgewandelt, weil Word- und PDF-Dateien kein WebP enthalten können.
- Die **Bildunterschrift** wird unter dem Bild angezeigt. Sie kann leer bleiben.
- **Position im Abschnitt** ist ein 3x3-Raster. Die Spalte ist die Seite des Textes (links, Mitte, rechts), die Zeile ist die Stelle darin: oben ist vor dem Text, in der Mitte ist mitten im Text, unten ist nach dem Text. Klicken Sie auf ein Feld, um es zu wählen.
- **Text umfließt das Bild** lässt den Text um das Bild herumlaufen, statt darüber und darunter zu stehen. Links oder rechts läuft der Text neben dem Bild. In der mittleren Spalte steht der Text auf beiden Seiten: Einige Textblöcke (etwa 400 Zeichen, mindestens zwei Blöcke) in dieser Zeile werden zu zwei Spalten, der erste Teil links vom Bild und der Rest rechts, sodass der Text in der linken Spalte nach unten läuft und in der rechten weitergeht. Zwei Bilder an derselben Stelle stehen übereinander zwischen den Spalten. Wenn der Text keinen Platz für zwei Spalten hat (nur ein Absatz, oder die Blöcke sind schon vom Bereich darüber belegt), steht das Bild als eigener Block zentriert.
- **Breite** ist die Breite des Bildes in Prozent der Textbreite. **Automatisch** behält die Größe des Bildes bei (nie breiter als der Text; ein Bild mit Text auf beiden Seiten hat 30 %). Ein Bild, neben dem der Text läuft, ist höchstens 60 % breit, eines mit Text auf beiden Seiten höchstens 40 %, damit dem Text etwas Platz bleibt. Die Höhe folgt den Proportionen des Bildes.
- Mit dem Papierkorb-Button entfernen Sie das Bild aus dem Abschnitt.

![Die Position eines Bildes: in der Mitte, mit dem Text darum herum](../../images/images-position.png)

**Vorschau wie im Viewer** (ein Button des Dialogs und derselbe Eintrag im Abschnittsmenü, wenn der Abschnitt Bilder hat) zeigt den Abschnitt so, wie der [Viewer](publishing.md) ihn darstellt, mit dem Textstil des Buches: die Bilder an den Stellen, an die Sie sie gesetzt haben, und einen Schalter für einen breiten oder einen schmalen (Smartphone-)Bildschirm. Sie verwendet den Text im Editor so, wie er jetzt ist, gespeichert oder nicht.

![Die Vorschau: der Text in zwei Spalten mit dem Bild dazwischen](../../images/images-preview.png)

Der Geschichten-Editor selbst verwendet die Position nicht: Er zeigt die Bilder als Liste unter dem Text des Abschnitts. Die Position wird vom Viewer und von den [Exporten](export.md#images) verwendet.

Wo im Text ein Bild steht, hängt nicht von mitgespeicherten Zahlen ab: Der Text wird zwischen seinen Blöcken geteilt (Absätze, Listen, Zitate und Codeblöcke werden nie zerschnitten), sodass die Bilder an ihrem Platz bleiben, wenn Sie den Text bearbeiten. Die Mitte ist die Stelle zwischen Blöcken, die der Mitte des Textes am nächsten liegt; ein Bild, das der Text unten umfließt, wird vor den letzten Block gesetzt, damit zumindest dieser Block neben ihm läuft. Bilder an derselben Stelle bleiben in der Reihenfolge der Liste; Bilder, die an derselben Stelle nebeneinander liegen (und die der Text nicht umfließt), stehen in einer Reihe, wenn sie hineinpassen. PDF und Word tun das für Bilder, die eine Breite haben.

Bilder sind **nicht Teil des Textes**. Das Modell sieht sie nie, sie stehen nicht im Prompt, sie zählen nicht als Tokens und sie verändern die [Zusammenfassungen](summaries.md) nicht. Sie sind auch kein Markdown: Ein im Text geschriebener Link `![](...)` ist kein Bild des Abschnitts, verwenden Sie stattdessen **Bilder**.

Gut zu wissen:

- **Neu generieren** behält die Bilder des Abschnitts, auch wenn die Generierung fehlschlägt. Eine **Variante** schreibt einen neuen Abschnitt (eine neue Version neben der alten), der ohne Bilder beginnt. **Geschichte verzweigen** kopiert die Bilder in den neuen Abschnitt.
- Bilder gehören zu Ihrem Konto. Im [Viewer](publishing.md) sehen Leser eines veröffentlichten Buches sie ebenfalls, es sei denn, Sie deaktivieren **Die Bilder den Lesern zeigen** im Tab *Info* des Buches.
- Ein [Backup](backups.md) merkt sich, welche Bilder ein Abschnitt hat, aber nicht die Bilddateien. Wenn Sie ein Backup in ein anderes Konto oder in eine andere Installation zurückspielen, erhalten Sie Abschnitte ohne ihre Bilder.
- Ein Bild aus einem Abschnitt zu entfernen, nimmt es nur vom Abschnitt weg. Die Datei bleibt erhalten und steht weiterhin in den [Ressourcen](../resources.md), wo Sie sie herunterladen, ersetzen oder löschen können. Wenn Sie sie dort löschen, wird sie aus jedem Abschnitt entfernt, der sie verwendet. Die Datei selbst bleibt im Datenordner.

<a id="summaries"></a>

## Zusammenfassungen

Der Button **Zusammenfassungen** in der unteren Leiste (links vom Einstellungsmenü ⚙) öffnet die Übersicht der Zusammenfassungen des Zweigs, in der sie bearbeitet, gelöscht und zu Meta-Zusammenfassungen zusammengeführt werden können. Der Tooltip des Buttons zeigt, wie viele Tokens die verwendeten Zusammenfassungen im Prompt belegen. Siehe [Zusammenfassungen](summaries.md#the-summaries-overview).

<a id="how-much-of-the-context-the-story-takes"></a>

## Wie viel vom Kontext die Geschichte belegt

Das Einstellungsmenü (⚙) enthält **Tokens des Zweigs**. Es zeigt, noch bevor Sie etwas generieren, wie viel vom Prompt die Geschichte des aktiven Zweigs belegt: ein Balken für die Geschichte **ohne Zusammenfassungen** (alle Abschnitte) und **mit Zusammenfassungen** (die Zusammenfassungen und die Abschnitte nach der neuesten), sowie eine Tabelle mit den Abschnitten, den Tokens und dem Anteil am **Prompt-Budget** (der Kontext des Modells des Buches abzüglich des Platzes für die Antwort). Nur Zusammenfassungen, die die Geschichte noch beschreiben, werden mitgezählt; die, die nicht mehr passen, werden genannt und beim Generieren eines Abschnitts weggelassen. Das Lore, die System-Vorlage und die Anweisungen des Durchgangs beanspruchen Platz aus demselben Budget. Ohne ein Modell mit Kontextgröße hat die Tabelle keine Anteile.

![Tokens des Zweigs](../../images/branch-tokens.png)
<a id="which-lore-entries-were-used"></a>

## Welche Lore-Einträge verwendet wurden

**Lore-Nutzung** im Einstellungsmenü (⚙, **Analyse**) zeigt, welche Einträge des Lorebooks des Buches in den Generierungen verwendet wurden und welche nie,
sodass sich ein Lorebook danach ausmisten lässt, was es tatsächlich leistet, und nicht nach Gefühl. Jede Generierung hält fest, welche Einträge in ihren Prompt eingegangen sind
(und wie viele Tokens jeder davon umfasst); das Fenster rechnet das über die Abschnitte hinweg zusammen:

- **Abschnitte** legt fest, was gezählt wird: der **Aktive Zweig** oder **Alle Zweige**, also jeder Zweig und jeder Swipe des Buches.
- **Ab Abschnitt** und **Bis Abschnitt** begrenzen den Bereich, nummeriert wie in der Gliederung (der erste Abschnitt eines Zweigs ist 1; bei allen Zweigen entspricht die Nummer der Tiefe des Abschnitts im Baum); lassen Sie sie leer, gilt der Anfang bzw. das Ende.
- **Anzeigen** behält die Einträge, die in den gezählten Abschnitten **Nie verwendet**, **Manchmal verwendet** oder **Immer verwendet** wurden.

![Das Fenster Lore-Nutzung](../../images/lore-usage.png)

Die Tabelle enthält eine Zeile für jeden Eintrag der Lorebooks des Buches, die am häufigsten verwendeten zuerst: sein Lorebook, ob er nie, manchmal oder immer
verwendet wurde, in wie vielen Abschnitten (von den Abschnitten, für die es eine Aufzeichnung gibt, mit Prozentangabe), die Tokens, die er insgesamt und pro Verwendung gekostet hat, sowie den ersten und
letzten Abschnitt, der ihn verwendet hat. Zum Sortieren klicken Sie auf eine Spaltenüberschrift. Ein Eintrag, der früher verwendet wurde, aber jetzt nicht mehr in den Lorebooks des Buches ist (gelöscht, verschoben oder
sein Lorebook ist abgeschaltet oder gehört nicht mehr zum Buch), bleibt in der Liste und ist mit *derzeit nicht im Lorebook* markiert; ein gelöschter hat keinen Namen.

Gezählt werden nur die Abschnitte, für die es eine Aufzeichnung gibt: Ein von Hand getippter Abschnitt, ein Abschnitt, der geschrieben wurde, bevor Marginalia diese Aufzeichnung geführt hat, oder einer, der entstand, als das Buch kein
Lorebook hatte, hat keine, und das Fenster sagt, wie viele das sind. *Immer verwendet*e Einträge könnten konstante Einträge sein, *nie verwendete* sind Kandidaten zum Entfernen oder für
einen besseren Filter; [**Aktivierung in der Vorschau anzeigen**](../lorebooks/entries.md#preview-activation) im Lorebook-Editor zeigt, warum ein Eintrag jetzt nicht ausgelöst wird.

<a id="text-styles"></a>

## Textstile

Das Einstellungsmenü (⚙) in der unteren Leiste enthält **Appearance → Stile für Text ändern**, ein Menü mit einem Eintrag pro Stil, nach Namen sortiert.
Wie man einen Stil erstellt, steht in der [Anleitung zu Stilen](styling-guide.md).
Ein Stil bestimmt, wie der Text der Abschnitte aussieht: Schriftart, Größe, Farben, Ausrichtung, Überschriften ... Die Anwendung bringt zwei
Stile mit, die sich nicht ändern lassen: **Normal** (das Aussehen der Anwendung) und **Book** (ein buchähnlicher Lesestil, den der
[Viewer](publishing.md) verwendet); eigene Stile können Sie unter [Settings → Styles](../account.md#styles) erstellen.

- Der erste Eintrag, **Standard (...)**, folgt Ihrem *Standardstil* (dem in *Settings → Styles* markierten, Normal, wenn Sie
  keinen gewählt haben). Ein neues Buch hat keinen eigenen Stil und zeigt diesen.
- Wenn Sie einen anderen Eintrag wählen, wird der Stil **im Buch** gespeichert und überschreibt damit den Standard nur für dieses Buch; der Eintrag mit Häkchen ist
  der, den das Buch gerade hat. **Standard** nimmt die Wahl zurück.
- Ein Stil, den Sie löschen, fällt in den Büchern, die ihn verwendet haben, auf Ihren Standard zurück.

![Appearance, Stile für Text ändern: die zur Auswahl stehenden Stile](../../images/story-style-menu.png)

Im Stil **Book** sind Absätze im Blocksatz gesetzt, und lange Wörter werden automatisch getrennt, und zwar mit dem Wörterbuch der
**Sprache** des Buches (festgelegt auf dem [Tab „About“](managing-books.md#the-about-tab)). Die Silbentrennung übernimmt der Browser;
für einige seltene Sprachen gibt es dort kein Wörterbuch, und der Text wird dann einfach nicht getrennt.

Bücher, bei denen der alte Schalter *Change Styles For Text* eingeschaltet war, zeigen weiterhin den Stil Book, bis Sie einen anderen Eintrag wählen.

<a id="highlighting-generated-text"></a>

## Generierten Text hervorheben

Das Einstellungsmenü (⚙) enthält außerdem die Option **Generierten Text hervorheben**, die sich ankreuzen lässt. Solange sie eingeschaltet ist, werden die Wörter, die ein Modell geschrieben hat,
in jedem Abschnitt hervorgehoben, sodass auffällt, was Sie hinzugefügt oder umgeschrieben haben. Marginalia verfolgt den Text durch die
[Versionen des Abschnitts](version-history.md): Jede Version wird über die vorherige gelegt, und die Wörter, die sie gemeinsam haben, behalten
ihren Urheber, sodass ein Satz, den Sie in einen generierten Text getippt haben, Ihrer bleibt, wie oft das Modell den Rest auch umschreibt. Ein Abschnitt,
den Sie nie bearbeitet haben, wird ganz hervorgehoben; bei einem Abschnitt, den Sie selbst geschrieben haben, ist nichts hervorgehoben. Was ein Agent geschrieben hat, zählt als
Text des Modells. Der Schalter wird nicht gespeichert: Beim erneuten Öffnen der Seite ist er wieder aus.

Ein Abschnitt, dessen [Verlauf abgeschaltet ist](version-history.md), hat keine Versionen, denen man folgen könnte: Er wird mit dem Text verglichen, den das Modell
zuerst generiert hat. Die Hervorhebung funktioniert auch auf dem [Smartphone](../phone.md).

Dieselbe Zählung liefert das Verhältnis: Der Tab **Info** des Buches hat **Urheberschaft des Zweigs** mit einer Schaltfläche **Berechnen**, die angibt,
wie viel Prozent der Wörter des aktiven Zweigs Sie geschrieben haben und wie viele ein Modell generiert hat, und
[der Export](export.md) kann die Datei mit einer entsprechenden Angabe abschließen.

![Hervorgehobener generierter Text und das Einstellungsmenü](../../images/highlight-generated.png)

<a id="commands"></a>

## Befehle

Neben dem Menü unter der Geschichte gibt es eine **Befehlszeile**: Geben Sie `/` ein, um die Befehle zu sehen, wählen Sie einen aus und drücken Sie **Enter**
(oder die Wiedergabetaste), um ihn auszuführen. Was ein Befehl zurückgibt, wird in einem kleinen Fenster über der Zeile angezeigt. Unter
[Befehle](../commands/index.md) steht, wie man Argumente schreibt, was die Hilfe anzeigt und wie man einen Befehl anhält, der eine
Weile dauert. Die Befehlszeile gibt es bisher nur im Tab „Story“ des Desktop-Layouts.
<a id="search-and-replace"></a>

## Suchen und Ersetzen

Das Einstellungsmenü (⚙) enthält außerdem **Verlauf des Buchs löschen** und **Papierkorb des Verlaufs leeren**, siehe [Versionsverlauf](version-history.md#deleting-versions).

Das Einstellungsmenü (⚙) enthält außerdem **Suchen und Ersetzen**, womit sich ein Wort, ein Name oder eine Wendung in der ganzen Geschichte auf einmal ändern lässt. Das Fenster hat ein Feld **Suchen nach** und ein Feld **Ersetzen durch** sowie diese Optionen:

![Das Einstellungsmenü mit Suchen und Ersetzen](../../images/story-settings-menu.png)

![Das Fenster „Suchen und Ersetzen“ mit einem eingegebenen Suchtext](../../images/search-replace-dialog.png)

| Option | Standard | Bedeutung |
|---|---|---|
| **Per Regex suchen** | aus | Der Suchtext ist ein [regulärer Ausdruck](../regular-expressions.md), und der Ersatztext kann dessen Gruppen verwenden (`$1`). Andernfalls wird der Text so gesucht, wie er eingegeben wurde. |
| **Groß-/Kleinschreibung beachten** | an | Ein Text wird nur in der Schreibweise gefunden, in der Sie ihn eingegeben haben (*John* findet nicht *john*). Aus: Die Groß- und Kleinschreibung spielt keine Rolle. Gesperrt, solange **Per Regex suchen** an ist. |
| **In Zusammenfassungen suchen** | an | Die [Zusammenfassungen](summaries.md) werden ebenfalls durchsucht und geändert. |
| **In allen Zweigen suchen** | aus | Es werden alle [Zweige](branches-and-story-tree.md) durchsucht, sonst nur der aktive. |
| **Alle Zusammenfassungen neu validieren** | an | Nach dem Ersetzen ist jede [Zusammenfassung](summaries.md) des Buchs wieder gültig, siehe unten. |

Bei einem regulären Ausdruck wird die Groß- und Kleinschreibung immer so genommen, wie sie eingegeben wurde; beginnen Sie ihn mit `(?i)`, um sie zu ignorieren. Drücken Sie **Suchen** (die Schaltfläche rechts neben den Feldern; auf dem Smartphone darunter). Der Fortschrittsbalken zeigt, wie weit die Suche ist, und **Stopp** daneben bricht sie ab. Eine Suche ändert nichts.

Die Tabelle listet jeden Abschnitt der Geschichte und jede Zusammenfassung mit einem Treffer auf, mit Typ und ID. Öffnen Sie eine Zeile, um die Treffer darin zu sehen: den Text um den Treffer herum, wie er jetzt ist und wie er nach dem Ersetzen sein wird. Ein Treffer oder ein Ersatztext, der zu lang für die Anzeige ist, wird als *[gesuchter Text]* beziehungsweise *[Ersatztext]* geschrieben.

![Die Treffer einer Suche, der erste Abschnitt ist geöffnet](../../images/search-replace-found.png)

Wenn Sie im Feld **Suchen nach** oder **Ersetzen durch** **Enter** drücken, hat das dieselbe Wirkung wie **Suchen**.

Ist die Suche beendet, sind die Felder und Optionen gesperrt, und die Schaltfläche **Ersetzen** ist aktiviert. **Erneut suchen** verwirft die Ergebnisse und entsperrt das Fenster, sodass Sie die Suche ändern können. **Ersetzen** ändert die Geschichte: Das Fenster ist vollständig gesperrt (auch **Stopp** funktioniert nicht), bis der Vorgang abgeschlossen ist, und ist danach wieder leer. Ersetzte Abschnitte werden als bearbeitet markiert, so als hätten Sie sie selbst bearbeitet.

Ein Ersetzen in dem Text, den eine [Zusammenfassung](summaries.md#when-summaries-become-outdated) beschreibt, würde die Zusammenfassung veraltet machen. Ist **Alle Zusammenfassungen neu validieren** an, berechnet Marginalia den Prüfwert jeder Zusammenfassung des Buchs neu (auch die aller Zweige, die das Ersetzen nicht berührt hat, und die, die vorher schon veraltet waren), sodass danach alle gültig sind. Dadurch wird auch eine veraltete Zusammenfassung gültig, ohne dass ihr Text angesehen wurde. Nutzen Sie die Option daher, wenn Sie wissen, dass die Zusammenfassungen weiterhin das Richtige sagen.

Ist die Option aus, werden nur die Zusammenfassungen aktualisiert, die von der Suche erfasst werden. Die, die sie nicht erfasst (Zusammenfassungen von Zweigen, die nicht durchsucht werden und ihre früheren Abschnitte mit dem aktiven Zweig teilen; oder alle, wenn Zusammenfassungen nicht durchsucht werden), werden veraltet. Gibt es solche Zusammenfassungen, sagt Marginalia Ihnen, wie viele es sind, und fragt, ob es fortfahren soll. Eine Zusammenfassung, die schon veraltet war, bleibt es.

![Die Warnung vor Zusammenfassungen, die veralten würden](../../images/search-replace-warning.png)

Im [Smartphone-Layout](../phone.md) stehen die Felder und Schaltflächen des Fensters untereinander, und die Tabelle hat eine Spalte, die Typ und ID zeigt, darunter den Treffer und den Ersatz.

Die [Übersicht der Zusammenfassungen](summaries.md#search-and-replace-in-the-summaries) hat dasselbe Fenster nur für die Zusammenfassungen.

Dasselbe Suchen und Ersetzen lässt sich über die [Befehlszeile](../commands/index.md#commands-that-come-with-marginalia) mit `/search-replace-parts` ausführen; vor dem Ersetzen wird nachgefragt.

<a id="importing-into-the-book"></a>

## In das Buch importieren

Das Einstellungsmenü (⚙) enthält **Importieren** (unter **Import & Export**). Es ist das Fenster des Tabs „Books“, das aus einer Datei ein neues Buch macht (siehe [Bücher verwalten](managing-books.md#creating-a-book)), hier für das Buch, in dem Sie sich befinden: Die Abschnitte werden stattdessen **der Geschichte hinzugefügt**. Die **Source** ist entweder das Zip-Archiv mit `.md`-Dateien, ein Dokument (Word, LibreOffice, RTF, Markdown, reiner Text, EPUB), das Zip eines Obsidian-Vaults oder das Zip eines Scrivener-Projekts; jede Quelle hat denselben Text und dieselben Optionen wie dort (die Wörter pro Abschnitt und die Überschriftenebene der Kapitel), und eine Zeile sagt, was der Import erzeugen wird. Die Chats von SillyTavern und LM Studio werden nicht angeboten: Sie sind ein Baum aus Zweigen, der mitten in einer Geschichte keinen Platz hat.

**Die Abschnitte platzieren** legt fest, wohin sie kommen:

- **Am Ende der Geschichte**: nach dem letzten Abschnitt des aktiven Zweigs (bei einem leeren Buch der erste Abschnitt).
- **Vor einem Abschnitt** oder **Nach einem Abschnitt**: Wählen Sie den Abschnitt aus der Liste (die Zahlen sind die Stellen im aktiven Zweig, mit dem Textanfang). Die Abschnitte werden zwischen zwei Abschnitte gesetzt: Alles, was auf die Stelle folgte, mit allen seinen Zweigen, folgt den neuen Abschnitten, und kein Abschnitt wird verändert oder neu erzeugt. Das Ende der Geschichte bleibt, wo es war (die Geschichte ist um so viele Abschnitte länger).
  Die Zusammenfassungen, die die Stelle abdecken, sind veraltet, da sie die Geschichte ohne die neuen Abschnitte beschreiben: Das Fenster der [Zusammenfassungen](summaries.md) zeigt sie an und erstellt sie neu.

![Das Importfenster eines Buchs](../images/book-import-into.png)

Die Abschnitte eines Archivs sind die Dateien in der Reihenfolge ihrer Namen, wobei Zahlen in den Namen als Zahlen verglichen werden (`2.md` vor `10.md`), auch in Ordnern des Archivs. Ordner, versteckte Dateien (`.name`), der Ordner `__MACOSX` und Dateien, die keine `.md` sind, werden übersprungen. Die Datei ist der Text des Abschnitts, so wie sie ist; sie wird nicht an das Modell gesendet und nicht verändert. Alle Abschnitte gelten als von Ihnen geschrieben.

Der Import zeigt einen Fortschrittsbalken mit der Anzahl der fertigen Abschnitte. **Stopp** beendet ihn nach dem Abschnitt, der gerade gespeichert wird: Die bereits hinzugefügten Abschnitte bleiben in der Geschichte (der Import wird nicht rückgängig gemacht), und eine Meldung nennt, wie viele importiert wurden.

<a id="after-an-import"></a>

### Nach einem Import

Sind die Abschnitte im Buch, bietet ein Fenster **Import abgeschlossen** die beiden Dinge an, die das Weiterschreiben an einer langen Geschichte erleichtern (ein Buch, das gerade als neues importiert wurde, wird zuerst geöffnet, und das Fenster liegt davor). Beide stehen auch im Einstellungsmenü (⚙, **Analyse**), sodass man sie später oder erneut ausführen kann:

- **Create summaries...** schreibt die Zusammenfassungen des Importierten, siehe [Zusammenfassungen erstellen](summaries.md#create-summaries). Tun Sie das zuerst: Ein Agent sperrt das Buch, solange er arbeitet.
- **Take lore notes with an agent...** startet einen [Agenten](../agents.md), der die Geschichte liest und die Figuren, Orte, Dinge und Begriffe, die er findet, als Einträge des Lorebooks des Buchs aufschreibt, siehe [Lore-Notizen](../agents.md#lore-notes-of-an-imported-book).

**Nicht jetzt** schließt das Fenster und tut keins von beidem.

![Das Fenster nach einem Import](../../images/import-finished.png)

Derselbe Import in ein Lorebook wird unter [Import & Export](../lorebooks/import-export.md#importing-an-archive-of-text-files) beschrieben.

<a id="exporting-the-story"></a>

## Die Geschichte exportieren

Das Einstellungsmenü (⚙) enthält außerdem **Geschichte exportieren**, was den aktiven Zweig als Text-, Markdown-, HTML-, Word-, PDF- oder EPUB-Datei speichert. Siehe [Ein Buch exportieren](export.md).

<a id="what-the-model-gets"></a>

## Was das Modell erhält

Für jeden neuen Abschnitt sendet Marginalia:

1. Das **Master-Template** als Systemnachricht: Rolle, Einträge des [Lorebooks](../lorebooks/index.md), Erzählperspektive, Zeitform, Stil und [Zusammenfassungen](summaries.md). Der Jailbreak-Prompt des [Inferenz-Anbieters](../inference-providers.md#general-settings), falls aktiviert, steht an erster Stelle.
2. Die vorherigen Abschnitte des aktiven Zweigs als frühere Antworten des Modells selbst - so viele, wie in das [Kontextlimit](../protocols.md#limits) passen, die neuesten zuerst. Ältere Abschnitte, die nicht mehr hineinpassen, bleiben weg (es sei denn, eine [Zusammenfassung](summaries.md) deckt sie ab).
3. Den **User-Prompt** mit den Anweisungen für den neuen Abschnitt.

*Prompt anzeigen* bei einem beliebigen Abschnitt zeigt genau, was gesendet wurde. Siehe [Buch-Prompts](prompts.md) für die Templates.
