---
label: Story-Editor
order: 90
---

# Story-Editor

Im Tab **Geschichte** eines Buches schreibst du. Er zeigt die Abschnitte des [aktiven Zweigs](branches-and-story-tree.md)
vom Anfang bis zum Ende.

![Der Story-Editor](../../images/hero-story-editor.png)

Diese Seite beschreibt das Desktop-Layout. Auf einem Smartphone besteht die Geschichte aus einer einzigen Spalte, die Gliederung liegt in einer Seitenleiste, die du ein- und ausblenden kannst, siehe
[Marginalia auf dem Smartphone nutzen](../phone.md#the-story).

| Bereich | |
|---|---|
| **Gliederung** (links) | Ein Eintrag pro Abschnitt, `#1`, `#2` ... mit der Datenbank-ID des Abschnitts. Klicke auf einen Eintrag, um zum Abschnitt zu scrollen (die Abschnitte davor werden zuerst geladen, falls er noch nicht geladen ist). Die Kopfzeile zeigt, wie viele Abschnitte der Zweig hat. Ein Abschnitt, der eine [Zusammenfassung](summaries.md) hat, trägt hinter seinem Eintrag ein kleines Dokumentsymbol. Die Erweiterung [Chapter Marker](../extensions/chapter-marker.md) zeigt hier Kapitelüberschriften an. |
| **Lorebook** (links, neben der Gliederung) | Ein Blick auf das Lore des Buches mit einem Suchfeld und einer schnellen Bearbeitung des Textes eines Eintrags, siehe [Der Lorebook-Tab](#the-lorebook-tab). |
| **Anmerkungen** (links, neben der Gliederung) | Die [Notizen](annotations.md) zu Textstellen der Geschichte, für das ganze Buch. |
| **Planer** (links, neben der Gliederung) | Die Szenen, die du schreiben willst, eine Liste, die du von Hand füllst, siehe [Der Planer-Tab](#the-planner-tab). |
| **Geschichte** (Mitte) | Der Text jedes Abschnitts, mit seinem Menü (☰) und seinen Metadaten rechts, darunter die untere Leiste. |
| **Untere Leiste** | Links die Schaltfläche **Zusammenfassungen** (Listensymbol) und das Einstellungsmenü (⚙), dazu die Befehlszeile, rechts die Schaltfläche **+**. |

So sieht ein neues Buch aus. Alle diese Bereiche sind Tabs, die du nach Belieben anordnen kannst, auch die Geschichte, siehe
[Die Tabs anordnen](#arranging-the-tabs). Die Trennlinie zwischen der Seitenleiste und der Geschichte lässt sich verschieben, und Marginalia
merkt sich, wo du sie gelassen hast (mit dem Buch gespeichert), und stellt sie wieder her, wenn du das Buch erneut öffnest.

Die Geschichte öffnet sich immer am unteren Ende, beim neuesten Abschnitt. Ein langes Buch wird nicht auf einmal aufgebaut: Nur die letzten Abschnitte
werden geladen, und die früheren werden oben ergänzt, während du nach oben scrollst, ohne dass sich der Abschnitt verschiebt, den du gerade liest. Die Abschnitte am
anderen Ende werden wieder entfernt, sodass nie mehr geladen bleiben, als die Einstellung **Auf einmal geladene Abschnitte in der Geschichte** in deinem
[Konto](../account.md) erlaubt (leer lädt alle). Wenn du schneller scrollst, als die Abschnitte eintreffen, weist am Rand ein Hinweis *Loading
earlier parts* (oder *later parts*) darauf hin, dass es weitere gibt. Wenn du in der Gliederung auf einen Abschnitt klickst oder einen mit der Suche
findest, werden die Abschnitte um ihn herum geladen, und wenn du einen neuen Abschnitt beginnst, kehrst du zum Ende der Geschichte zurück.

<a id="searching-the-story"></a>

### Die Geschichte durchsuchen

Über der Gliederung befindet sich ein Suchfeld für den Text des **Zweigs, auf dem du dich befindest** (die Suche im Story-Baum
durchsucht alle Zweige). Da ein langes Buch nicht auf einmal geladen wird, kann die Suche des Browsers (Ctrl+F) Text
in den nicht geladenen Abschnitten nicht finden; diese hier schon.

- Gib ein, wonach du suchst; die Suche beginnt, wenn du aufhörst zu tippen. Mehrere Wörter müssen alle im selben Abschnitt vorkommen, eine Wortgruppe
  steht in doppelten Anführungszeichen (`"old key"`), und `*` steht für beliebige Zeichen (`light*house`). Groß- und Kleinschreibung spielen keine Rolle.
- Jede Stelle, an der ein Wort steht, ist ein Treffer, und die Treffer sind über den ganzen Zweig durchnummeriert. Unter dem Feld siehst du
  *Match 3 of 27, in part #5* und einen Balken, der zeigt, wie weit du bist. Die Geschichte scrollt zum Treffer und lädt die Abschnitte um ihn herum,
  falls sie nicht geladen sind.
- Die Schaltflächen **nach oben** und **nach unten** springen zum vorherigen und zum nächsten Treffer (nach dem letzten geht es wieder zum ersten).
  **Enter** im Feld bewirkt dasselbe wie die Schaltfläche nach unten, **Shift+Enter** dasselbe wie die Schaltfläche nach oben.
- Alle Treffer in den geladenen Abschnitten sind im Text hervorgehoben, der Treffer, bei dem du dich befindest, in einer kräftigeren Farbe. Leere das
  Feld, um die Hervorhebung zu entfernen.

Auf dem Smartphone befindet sich die Suche in der Seitenleiste der Gliederung; sie schließt sich, wenn sie einen Treffer zeigt, öffne sie wieder für den nächsten.

<a id="the-lorebook-tab"></a>

### Der Lorebook-Tab

Der Tab **Lorebook** der Seitenleiste zeigt das Lore des Lorebooks des Buches, ohne die Geschichte zu verlassen, sodass du nicht
den Tab wechseln musst, um nachzusehen, was ein Eintrag sagt, oder um ein Wort darin zu korrigieren. Er wird jedes Mal neu eingelesen, wenn du zum Tab *Story* zurückkehrst, sodass
Änderungen, die du im Tab *Lorebook* des Buches gemacht hast, sofort sichtbar sind.

- Das **Suchfeld** oben zeigt nur die Einträge, die den Text in ihrem Namen, Inhalt, ihrer Notiz oder ihrem Filter haben (Groß- und Kleinschreibung spielen keine Rolle).
- Der **Stift** eines Eintrags öffnet ein kleines Fenster mit seinem Namen, der Angabe, ob er verwendet wird, dem Filter und der Art, wie danach gesucht wird, seiner Inhaltseinstufung,
  dem Inhalt (mit seinen [Abschnitten](../lorebooks/entries.md#sections), einzeln) und der Notiz; **Speichern** schreibt sie (die Tags, die Reihenfolge und die Aktivierungseinstellungen werden im Tab *Lorebook* des Buches geändert). Solange ein Agent am Lorebook arbeitet, kann nichts
  geändert werden.
- Die **Schaltfläche zum Erweitern** (⤢) öffnet den [Lorebook-Editor im Vollbild](../lorebooks/lorebooks.md#editing-in-full-screen) (nur am Desktop): die
  neben dem Suchfeld beim Lorebook, die eines Eintrags bei diesem Eintrag, die eines Unter-Lorebooks (mit *Unter-Lorebooks einbeziehen*) bei
  diesem Lorebook. Der Tab wird neu geladen, wenn du den Editor schließt.

- Jeder Eintrag ist eine Zeile mit seinem Namen und dem Stift; der Pfeil öffnet ihn und zeigt seinen **Inhalt** (als Markdown dargestellt) und den **Text, der ihn aktiviert** (den
  *Filtertext/-muster*, mit einem Hinweis, wenn es ein regulärer Ausdruck ist). Ein Eintrag mit
  [Abschnitten](../lorebooks/entries.md#sections) zeigt jeden einzelnen unter seinem Namen und seiner Inhaltseinstufung, und ein eingestufter Eintrag seine
  **Inhaltseinstufung**.
- **Unter-Lorebooks einbeziehen** zeigt das Lorebook und jedes seiner Unter-Lorebooks (und deren, beliebig tief) als eigene Zeilen, mit ihren Einträgen
  darunter; klicke auf den Pfeil eines Lorebooks, um seine Einträge auszublenden. Ohne diese Option werden nur die Einträge des Lorebooks des Buches aufgelistet.
- Einträge und Lorebooks, die ausgeschaltet sind (sie werden für die Geschichte nicht verwendet), werden abgedunkelt dargestellt.
- Ein Buch ohne Lorebook zeigt stattdessen einen Hinweis.

![Der Lorebook-Tab mit zwei geöffneten Einträgen](../../images/story-lorebook-tab.png)

![Ein Eintrag mit zwei Abschnitten im Lorebook-Tab: Unnamed und Diary, eingestuft als Mature](../../images/lorebook-tab-sections.png)

Wie jeder Tab des Editors kann er in ein eigenes Panel herausgezogen werden, siehe unten.
<a id="the-planner-tab"></a>

### Der Tab „Planer“

Der Tab **Planer** ist eine Liste der Szenen, durch die die Geschichte laufen soll, in der Reihenfolge, die du dir wünschst. Jede Szene enthält die Angaben zu einem Abschnitt, der sie
schreibt: einen **Titel** für die Liste, die **Szenerie**, die **POV-Figur**, die **anwesenden Figuren** und die **Anweisungen**, also dieselben vier
Felder wie im Formular für einen neuen Abschnitt.

![Der Tab „Planer“ mit vier Szenen, von denen die erste geschrieben ist](../../images/planner-tab.png)

- **Szene hinzufügen** öffnet ein Formular für eine neue Szene; sie kommt ans Ende der Liste. Mit dem Stift bearbeitest du eine Szene, mit den Pfeilen verschiebst du sie nach oben oder unten, der Papierkorb löscht sie.
- Das **+** in der Zeile einer Szene **fügt direkt darunter eine neue Szene ein**, zwischen dieser Szene und der nächsten.
- Die Zusammenführen-Schaltfläche einer Szene **führt sie mit der nächsten zusammen**: Es öffnet sich ein Formular, in dem die Angaben beider Szenen bereits vereint sind (die beiden Titel, die Szenerien
  und die Anweisungen untereinander, die anwesenden Figuren beider Szenen, die POV-Figur der ersten; hat die zweite Szene eine andere, weist das Formular
  darauf hin). Ändere, was nicht passt, und klicke auf **Zusammenführen** (oder drücke <kbd>Ctrl/Cmd+Enter</kbd>): Aus den beiden Szenen wird eine, an der Stelle der ersten. Sie gilt
  nur dann als erledigt, wenn beide es waren.
- **Aus dem Zweig importieren** fügt für jeden Teil des Zweigs, auf dem sich das Buch befindet (vom ersten Teil bis zum neuesten), der Angaben zum Abschnitt hat, eine Szene hinzu: mit
  Szenerie, POV-Figur, anwesenden Figuren und Anweisungen, wobei die erste Zeile der Anweisungen als Titel dient. Teile ohne Angaben zum Abschnitt
  werden ausgelassen, und die Szenen kommen hinter die bereits vorhandenen und sind nicht erledigt. Nutze das, um die Überarbeitung einer bereits geschriebenen Geschichte zu planen: importieren, zusammengehörende Abschnitte
  zusammenführen, Fehlendes einfügen und die Szenen dann auf einem neuen Zweig oder in einer Kopie des Buchs schreiben.
- Das Kästchen vor einer Szene markiert sie als **erledigt** (geschrieben): Der Titel wird durchgestrichen und die Szene abgedunkelt. Nichts prüft das für dich, hake es ab,
  wenn du die Szene geschrieben hast. Die Zeile über der Liste zählt, wie viele erledigt sind.
- **Klicke auf eine Szene**, um ihre Angaben in das **Formular für einen neuen Abschnitt** zu übernehmen (das Formular öffnet sich, mit Szenerie, POV-Figur, anwesenden Figuren und Anweisungen der
  Szene; was vorher darin stand, wird ersetzt), und klicke auf **Generieren**, wenn du zufrieden bist. Auf dem Smartphone schließt sich zuerst die Seitenleiste.
- **Automatisch schreiben** schreibt die nächsten Szenen, die noch nicht erledigt sind, nacheinander in ihrer Reihenfolge, ohne dass du
  etwas anklicken musst. Wähle, wie viele (standardmäßig alle). Jede Szene durchläuft den ganzen Ablauf eines generierten Teils: Der Teil wird
  aus den Angaben der Szene generiert, dann läuft [was auf einen generierten Teil folgt](#what-follows-a-generated-part) (die automatische
  Annotation und Neufassung, die Übersetzer, die Tracker, das Audio, je nachdem, was das Buch hat), die Szene wird als erledigt abgehakt, und die nächste
  beginnt.
  - **Beim Schreiben zusammenfassen** (standardmäßig aktiviert) sorgt dafür, dass der Prompt die älteren Szenen nicht verliert: Wenn nach einer Szene die Teile
    ohne [Zusammenfassung](summaries.md) mehr ausmachen als bei **Zusammenfassen, wenn der Text ohne Zusammenfassung größer ist als** eingestellt, werden sie
    zusammengefasst, mindestens aber bleibt der in **Neuesten Text ohne Zusammenfassung behalten** eingestellte Umfang unverändert. Die Zusammenfassungen enden immer am Ende eines
    Teils. Alte Zusammenfassungen zu [Meta-Zusammenfassungen](summaries.md#meta-summaries) zusammenzuführen bleibt weiterhin deine Aufgabe.
  - **Pausieren** beim zugehörigen Eintrag im [Bereich der Läufe](#the-panel-of-the-runs) lässt die laufende Arbeit zu Ende gehen (die Szene oder den Schritt
    nach ihrem Teil) und hält dann vor dem nächsten Schritt oder der nächsten Szene an; **Fortsetzen** macht weiter. Es hält auch das an, was auf den Teil der Szene folgt: Pausiere
    während eine Szene geschrieben wird, um sie vor ihrer Annotation anzusehen, oder während der Annotation, um die Notizen vor der Neufassung zu korrigieren.
    **Fortsetzen** bei einem der beiden Einträge lässt beide weiterlaufen.
  - Es startet nicht, solange ein Schritt nach einem Teil auf dich warten würde: die automatische Annotation, die vor dem Hinzufügen ihrer Notizen nachfragt,
    oder eine Neufassung, die vor dem Übernehmen nachfragt. Lass das Buch sie ohne Nachfrage übernehmen (oder schalte sie aus), bevor du startest; die Meldung nennt
    die Schritte.
  - Der Lauf ist ein Eintrag im [Bereich der Läufe](#the-panel-of-the-runs), *Geplante Szene 2 von 5: …*, und mit **Stopp** hältst du ihn
    an der aktuellen Stelle an: Die bisher geschriebenen Szenen bleiben abgehakt, die Szene in Arbeit nicht (ihr Teil bleibt in der Geschichte). Auch das Schließen der
    Seite beendet den Lauf, ebenso ein Schritt, der fehlschlägt; eine Meldung nennt, wie viele Szenen geschrieben wurden.

  ![Automatisch schreiben: wie viele Szenen, und die Zusammenfassungen unterwegs](../../images/planner-write-automatically.png)
- Die Szenen werden mit dem Buch gespeichert, sie sind also in seinen Backups und Kopien enthalten. Auch ein Modell kann Szenen hinzufügen: Der [Plot-Assistent](../extensions/arc-outline.md#developing-the-plot-in-a-conversation)
  der Erweiterung Arc Outline und ein [Agent](../agents.md) können den Planer mit [Befehlen](../commands/index.md#the-planner) lesen und ändern; die Liste
  zeigt sofort, was sie hinzugefügt haben.

![Das Formular für eine neue Szene](../../images/planner-scene-dialog.png)

![Ein Klick auf eine Szene füllt das Formular für einen neuen Abschnitt mit ihren Angaben](../../images/planner-new-turn.png)

Wie jeder Tab des Editors lässt er sich in ein eigenes Panel herausziehen, siehe unten.

<a id="arranging-the-tabs"></a>

### Die Tabs anordnen

Der Editor besteht aus einer Reihe von Tabs: der **Geschichte** selbst (die Teile und die untere Leiste darunter), der **Gliederung**, dem **Lorebook** und den
Tabs, die [Erweiterungen](../extensions/index.md) hinzufügen (Characters, Arcs, Side Query ...). Ziehe einen Tab an seiner Kopfzeile, um sie neu anzuordnen
(nur am Desktop, das Smartphone behält eine Spalte, in der die Gliederung in einer Seitenleiste liegt). Ein neues Buch hat die Gliederung und das Lorebook in einem Panel
links und die Geschichte in einer eigenen Spalte rechts; du kannst die Geschichte beliebig platzieren, zum Beispiel in die Mitte, mit der
Gliederung auf der einen und dem Lore auf der anderen Seite, oder über die Gliederung:

- Lege ihn auf einem der gestrichelten Streifen ab, die oberhalb, zwischen und unterhalb der Panels einer Spalte erscheinen, um ihn in ein
  eigenes Panel in dieser Spalte zu **lösen**; die Panels einer Spalte liegen übereinander.
- Lege ihn auf einem der hohen Streifen links, rechts oder zwischen den Spalten ab, um ihn **seitlich zu lösen**: Er bekommt eine
  eigene Spalte neben den anderen. Verbreitere den Editor mit den Trennern, um Platz für weitere Spalten zu schaffen.

Die Panels und die Spalten sind durch Trenner getrennt: Ziehe sie, um jedem Panel den Platz zu geben, den du brauchst. Die Größen werden mit der Anordnung
gespeichert.

![Die Seitenleiste mit Characters in einer eigenen Spalte und Side Query darunter](../../images/story-editor-tabs.png)

- Lege ihn auf der Kopfzeile oder dem Inhalt eines anderen Panels ab, um diesem Panel **beizutreten** (auf einem Tab abgelegt, kommt er vor diesen
  Tab, auf dem Inhalt abgelegt, kommt er ans Ende). Ein Panel, das seinen letzten Tab verliert, verschwindet, ebenso eine Spalte ohne Panels.

Die Anordnung und die Größen werden mit dem Buch gespeichert, sie sind also beim nächsten Öffnen und in jedem Browser gleich, und ebenso der Tab, den jedes
Panel anzeigt. Der Tab einer Erweiterung, die nicht geladen ist, behält seinen Platz für den Fall, dass
die Erweiterung wieder da ist.

Die Geschichte ist immer irgendwo: Ihr Tab lässt sich nicht schließen, und ein Tab, der zusammen mit anderen Tabs in einem Panel liegt, ist verborgen,
solange ein anderer ausgewählt ist. Alles, was einen Teil anzeigt, holt die Geschichte zurück: Ein Klick auf einen Eintrag der Gliederung, ein Treffer der
Suche, die Wahl eines Zweigs im [Geschichtsbaum](branches-and-story-tree.md) und der Start einer Generierung wählen zuerst den Tab **Geschichte**
aus. Während eine Generierung ihren Prompt vorbereitet (meist ein paar Sekunden), sind die anderen Tabs deaktiviert; sobald das Modell schreibt, sind sie wieder
benutzbar, siehe [unten](#while-a-part-is-generated).
<a id="minimizing-tabs"></a>

### Tabs minimieren

Jeder Tab außer der Geschichte hat neben seinem Namen eine kleine **⌄**-Schaltfläche (Chevron). Sie **minimiert** den Tab: Der Tab verlässt sein Panel (ein Panel, dessen Tabs alle minimiert sind, verschwindet vorläufig), und ein rundes Symbol des Tabs, ein farbiger Kreis mit einer Zeichnung (eine Liste für die Gliederung, ein Buch für das Lorebook, eine Sprechblase für die Annotationen, eine Lupe für Side Query und so weiter; ein Tab einer Erweiterung ohne Zeichnung erhält ein oder zwei Buchstaben), erscheint in einer Leiste am Rand des Editors. Fahre mit der Maus über das Symbol, um zu sehen, um welchen Tab es sich handelt. Nichts wird geschlossen, der Tab behält, was er angezeigt hat. Klicke auf das Symbol, und der Tab kehrt in das Panel und an seine frühere Stelle unter den Tabs zurück und wird angezeigt.

Die Leiste ist vorhanden, solange irgendein Tab minimiert ist. Die Schaltfläche an ihrem oberen Ende (die kreisenden Pfeile) schiebt die Leiste im Uhrzeigersinn an die nächste Seite des Editors: links, oben, rechts, unten. Die Geschichte kann nicht minimiert werden, sodass immer etwas auf dem Bildschirm zu sehen ist.

![Minimierte Tabs in der Leiste am Rand des Editors](../../images/story-minimized-tabs.png)

Die Symbole stehen in der alphabetischen Reihenfolge der Tab-Namen, bis du sie änderst: Ziehe ein Symbol auf ein anderes, und es nimmt dessen Platz ein. Welche Tabs minimiert sind, wo die Leiste steht und die Reihenfolge der Symbole werden zusammen mit der Anordnung und den Größen im Buch gespeichert.

<a id="maximizing-a-tab"></a>

### Einen Tab maximieren

**Doppelklicke** auf den Namen eines Tabs, und er füllt allein den ganzen Editor: Die anderen Tabs, die anderen Panels und die Leiste der minimierten Tabs werden vorläufig ausgeblendet. Doppelklicke noch einmal darauf, und alles kehrt zurück, wie es war, mit denselben Panels, Größen und angezeigten Tabs. Auch wenn du einen anderen Tab öffnest (über das Menü oder mit einem Tastaturkürzel), kommt alles zurück. Das Maximieren wird nicht im Buch gespeichert: Ein erneut geöffnetes Buch zeigt alle seine Panels.

<a id="the-default-arrangement"></a>

### Das Standardlayout

Ein neues Buch öffnet sich mit der Standardanordnung (die Gliederung, das Lorebook und die Annotationen links, die Geschichte rechts). Um deine eigene Anordnung zum Standard zu machen, richte die Tabs so ein, wie du sie haben möchtest (Panels, Größen, minimierte Tabs, Seite der Leiste), und wähle im Einstellungsmenü (⚙) der Geschichte **Layout als meinen Standard speichern**. Jedes Buch, das keine eigene Anordnung hat (ein Buch, das du nicht umgeordnet hast), öffnet sich dann damit; ein Buch, das du angeordnet hast, behält seine Anordnung. Der Standard wird in deinen Benutzereinstellungen gespeichert.

Um zum Standardlayout zurückzukehren, wähle im Einstellungsmenü (⚙) der Geschichte **Standardlayout wiederherstellen** und bestätige. Das ist das Layout, das du gespeichert hast, oder die Standardanordnung, wenn du keines gespeichert hast. Dabei werden nur die Tabs zurückbewegt (und die Größen sowie das, was minimiert ist, vergessen): Deine Texte, der Tab, den jedes Panel anzeigt, und die Tabs von Erweiterungen bleiben erhalten, Letztere im ersten Panel.

<a id="writing-the-next-part"></a>

## Den nächsten Teil schreiben

1. Klicke unten rechts auf **+**. Das Panel *Anweisungen für den neuen Zug* öffnet sich.
2. Fülle die Felder aus. Alle sind optional, aber das Modell braucht zumindest eine gewisse Richtung:

   | Feld | |
   |---|---|
   | **Schauplatz der Szene** | Wo und wann der Teil spielt, z. B. *Der Leuchtturm, eine stürmische Nacht im Spätherbst*. |
   | **POV-Figur** | Aus wessen Blickwinkel der Teil geschrieben wird. |
   | **Anwesende Figuren** | Wer in der Szene ist und in welchem Zustand. |
   | **Anweisungen** | Was in diesem Teil geschehen soll. |

   *Schauplatz der Szene*, *POV-Figur* und *Anwesende Figuren* werden aus dem letzten Teil übernommen, sodass du nur ändern musst, was anders ist. *Anweisungen* ist jedes Mal zunächst leer.
3. Klicke auf **Generieren**.

![Das Panel „Anweisungen für den neuen Zug“](../../images/new-turn-instructions.png)

Der neue Teil erscheint am Ende und füllt sich, während das Modell ihn schreibt. Bei [Reasoning-Modellen](../inference-providers.md#reasoning-models) erscheint das Reasoning zuerst unter **Reasoning anzeigen**.

Während ein Teil generiert wird, verwandelt sich die Schaltfläche **+** in eine rote Schaltfläche **Stopp**. Wenn du stoppst, bleibt der bisher geschriebene Text als Teil erhalten.

<a id="while-a-part-is-generated"></a>

### Während ein Teil generiert wird

In den ersten Sekunden, während der Prompt aus dem Buch zusammengestellt wird, wartet das ganze Buchfenster. Sobald das Modell zu schreiben beginnt, sind nur der neue Teil und die Teile davor gesperrt:

- **Der neue Teil** kann nicht angefasst werden, bis er fertig ist: keine Bearbeitung, kein Menü.
- **Die Teile davor** bleiben, wo sie sind: Du kannst sie bearbeiten, annotieren und neu entwerfen, aber nicht löschen, zusammenführen oder verzweigen, und die Geschichte bleibt auf ihrem Zweig (kein Swipe, kein Wechsel des Zweigs). Eine Änderung an einem früheren Teil oder am Lore erreicht den Teil, der gerade geschrieben wird, nicht: Sein Prompt wurde bereits zusammengestellt. Sie gilt für das, was danach kommt.
- **Alles andere ist frei**: das Lore, die Einstellungen und der Prompt des Buchs, die Tabs der linken Leiste (Side Query, Arc Outline, Notizen ...), die Befehlsleiste. Eine Anfrage an das Modell wartet auf eine freie Verbindung des Modells, wenn die Generierung die einzige belegt.
- **Wartend**: ein zweiter Zug, Suchen und Ersetzen, ein Import in das Buch und das Massenlöschen. Auch die Tabs für Baum und Backup warten.

Was das Fenster ausgraut, wird auch abgelehnt, wenn ein Befehl, ein Agent oder eine Erweiterung es verlangt: Marginalia nennt, was im Weg ist (*This is in use: …*).

**Das Verlassen des Buchs stoppt die Generierung.** Die Schaltfläche zum Verlassen fragt zuerst nach; *Ja* entspricht **Stopp**: Was angekommen ist, bleibt erhalten. Das Schließen des Browser-Tabs bewirkt dasselbe, und der Browser fragt nach, bevor der Tab geschlossen oder neu geladen wird, während ein Teil generiert wird. Ein kurzer Netzwerkausfall oder ein für eine Minute zugeklappter Laptop gilt nicht als Verlassen: Die Seite kommt zurück und zeigt, was in der Zwischenzeit angekommen ist.

Wenn das Modell einen Fehler zurückgibt (Server nicht erreichbar, falscher API-Schlüssel, Kontext zu lang ...), wird der Fehler angezeigt. Ist noch kein Text angekommen, bleibt die Geschichte, wie sie war: Ein neuer Teil oder Swipe wird entfernt, und ein neu generierter Teil erhält seinen vorherigen Text zurück. Text, der vor dem Fehler schon angekommen ist, bleibt erhalten, wie bei **Stopp**. Behebe das Problem und generiere erneut.

Wie die Felder in den Prompt gelangen, bestimmt der [User Prompt](prompts.md#user-prompt) des Buchs. Beim Standard-User-Prompt erhält das Modell sie als *Current Location & Time*, *Point of View Character*, *Characters Currently Present / State* und *Plot Specifications for the Next Part*.

!!!
Der Text ist in Markdown geschrieben: `*italics*`, `**bold**`, `# Heading` und so weiter werden formatiert angezeigt. Ein Teil mit einer `#`-Überschrift ist ein Kapitel für die Erweiterung [Chapter Marker](../extensions/chapter-marker.md).
!!!

<a id="drafting-the-instructions"></a>

### Die Anweisungen entwerfen

Du weißt nicht, was als Nächstes geschehen soll? Mit **Anweisungen entwerfen** unter dem Feld *Anweisungen* des Panels lässt du das Modell die Anweisungen an deiner Stelle schreiben, so wie du es tun würdest. Es öffnet sich ein Fenster mit:

| | |
|---|---|
| **Vorgabe** | Worum es in dem Teil gehen soll: eine grobe Idee, eine Richtung („sie stellt ihn wegen des Briefs zur Rede“) oder gar nichts, dann führt das Modell die Geschichte dorthin weiter, wohin sie führt. Zu Beginn steht hier, was du bereits in *Anweisungen* eingegeben hast. |
| **Plan der Geschichte** | Nur wenn etwas einen liefert. Der [Arc Outline](../extensions/arc-outline.md#drafting-the-instructions-for-the-current-chapter) tut das, mit den Daten des aktuellen Kapitels. Nur lesbar; das Modell folgt ihm. |

**Anweisungen entwerfen** startet das Modell und streamt die Antwort in **Entworfene Anweisungen**, die du ändern oder leeren kannst, bevor du fortfährst; **Erneut entwerfen** versucht es noch einmal, **Stopp** behält, was angekommen ist. Nichts wird geändert, bis du auf **Als Anweisungen verwenden** klickst: Der Text ersetzt dann die *Anweisungen* des Panels (die anderen Felder bleiben unberührt), und das Panel öffnet sich wieder, bereit für **Generieren**.

Das Modell erhält die bisherige Geschichte (die ältere Geschichte als [Zusammenfassungen](summaries.md), wie bei einer Generierung), den Schauplatz der Szene, die POV-Figur und die anwesenden Figuren, die im Panel stehen, das Lore des letzten Teils, deine letzten Anweisungen als Beispiele dafür, wie du sie schreibst, deine Vorgabe und den Plan. Deine Lorebook-Einträge, die ein neuer Zug aktivieren würde, sieht es nicht. Die Anfrage ist der [Impersonate-Prompt](prompts.md#impersonate-prompt). Das Modell ist das des Buchs; das Entwerfen kostet Tokens wie jede Anfrage.

![Die Anweisungen des nächsten Zugs entwerfen](../../images/impersonate-dialog.png)

Dasselbe leistet der Befehl [`/impersonate`](../commands/index.md), der den Text zurückgibt. [Agents](../agents.md) erhalten ihn nicht, sie schreiben die Geschichte mit eigenen Anweisungen.
<a id="the-settings-menu"></a>

## Das Einstellungsmenü

Das Einstellungsmenü (⚙) in der unteren Leiste fasst zusammen, was auf die ganze Geschichte wirkt. **Suchen und Ersetzen** steht ganz oben; der Rest befindet sich in Untermenüs
(auch auf dem Smartphone, außer den Einträgen, die es nur am Desktop gibt):

| Untermenü | Einträge |
|---|---|
| **Darstellung** | **Stile für Text ändern**, **Generierten Text hervorheben** und **Anmerkungen am Rand** (nur am Desktop, der letzte Eintrag) |
| **Analyse** | **Einen Bereich von Abschnitten mit KI kommentieren**, **Zusammenfassungen erstellen**, **Lore-Notizen mit einem Agenten anfertigen**, **Automatische Anmerkungen**, **Phrasen-Beobachtungsliste**, **Tokens des Zweigs**, **Lore-Nutzung**, **Statistik** |
| **Import & Export** | **Importieren**, **Geschichte exportieren** (und die Einträge von Erweiterungen, die importieren oder exportieren, wie **Anweisungen exportieren**) |
| **Bereinigung** | **Verlauf des Buchs löschen**, **Papierkorb des Verlaufs leeren**, **Massenlöschung** |
| **Layout** (nur am Desktop) | **Layout als meinen Standard speichern**, **Standardlayout wiederherstellen** |

Einträge, die [Erweiterungen](../extensions/index.md) mitbringen, stehen im passenden Untermenü oder am Ende des Menüs. Die Tastenkürzel der Einträge findest du unter
*Settings → Keyboard shortcuts*; dort wird ein Eintrag mit seinem Untermenü benannt (*Analyse › Statistik*). Die folgenden Abschnitte sagen, wo sich welcher Eintrag befindet.

<a id="the-part-menu"></a>

## Das Abschnittsmenü

Jeder Abschnitt hat ein Menü (☰) in seiner oberen rechten Ecke. **Bearbeiten**, **Änderungen verwerfen**, **Neu generieren**, **Variante**, **Überarbeiten**, **Verlauf** und **Bilder** stehen direkt im
Menü, **Löschen** ist der letzte Eintrag, und der Rest befindet sich in vier Untermenüs: **Anmerkungen** (*Abschnitt kommentieren*, *Mit KI kommentieren*), **Zusammenfassung**
(*Zusammenfassung generieren* / *Zusammenfassung anzeigen*, *Zusammenfassung löschen*), **Untersuchen** (*Prompt anzeigen*, *Prompts vergleichen*, *Token-Verbrauch*, *Lore-Nutzung*) und **Verzweigen & Zusammenführen** (*Geschichte verzweigen*,
*Mit dem vorherigen Abschnitt zusammenführen*). Ein Untermenü, das für den Abschnitt keine Einträge hat, wird nicht angezeigt. Der Reviewer fügt nach *Zusammenfassung* sein Untermenü **Prüfen** hinzu. Die Einträge:

| Eintrag | |
|---|---|
| **Bearbeiten** | Verwandelt den Text in ein bearbeitbares Feld. **Speichern** (derselbe Menüeintrag) speichert ihn. Auch wenn du eine Generierung startest oder den Tab verlässt, werden offene Änderungen gespeichert. |
| **Änderungen verwerfen** | Nur während der Text bearbeitet wird: schließt das Feld ohne zu speichern, der Abschnitt behält den Text vom letzten Speichern. Wenn du den Text geändert hast, wirst du vorher gefragt. |
| **Neu generieren** | Schreibt den letzten Abschnitt noch einmal und ersetzt dabei seinen Text. Nur beim letzten Abschnitt. |
| **Variante** | Schreibt eine weitere Version des letzten Abschnitts und behält die alte als eigenen Zweig. Nur beim letzten Abschnitt. Siehe [Zweige & Geschichtsbaum](branches-and-story-tree.md#trying-another-version-of-the-last-part). |
| **Überarbeiten** | Lässt das Modell diesen Abschnitt nach deinen Anweisungen neu schreiben, bei jedem beliebigen Abschnitt, siehe [unten](#redrafting-a-part). Nicht, während der Text bearbeitet wird. |
| **Verlauf (n)** | Die [Versionen des Textes](version-history.md) des Abschnitts samt Anzahl der Versionen: Du kannst sie vergleichen, eine zurückholen oder eine benennen. Nicht, während der Text bearbeitet wird. |
| **Abschnitt kommentieren** | Legt eine [Notiz](annotations.md#making-an-annotation) zum ganzen Abschnitt an. Um einzelne Wörter zu kommentieren, markiere sie und klicke mit der rechten Maustaste (**Auswahl kommentieren**). |
| **Mit KI kommentieren** | Lässt ein Modell [den Abschnitt prüfen](annotations.md#letting-a-model-annotate) und Notizen vorschlagen. Nicht, während der Text bearbeitet wird. Für mehrere Abschnitte auf einmal verwendest du **Einen Bereich von Abschnitten mit KI kommentieren** im Einstellungsmenü (⚙), und für jeden neuen Abschnitt **Automatische Anmerkungen** (siehe [Anmerkungen](annotations.md#annotating-every-new-part-automatically)). |
| **Geschichte verzweigen** | Beginnt einen neuen Zweig ab diesem Abschnitt, siehe [Zweige & Geschichtsbaum](branches-and-story-tree.md#branching-from-an-earlier-part). |
| **Mit dem vorherigen Abschnitt zusammenführen** | Fügt den Text dieses Abschnitts dem davorliegenden Abschnitt hinzu, siehe [unten](#merging-a-part-into-the-previous-one). Nicht beim ersten Abschnitt. |
| **Prompt anzeigen** | Zeigt den genauen Prompt, der für diesen Abschnitt an das Modell geschickt wurde, in den Tabs *YAML*, *JSON* und *Roh*. |
| **Token-Verbrauch** | Zeigt, wie der Kontext des Modells für diesen Abschnitt genutzt wurde: ein Diagramm der Teile des Prompts (Anweisungen des Modells, Lore, die Bilder der Lore, Zusammenfassungen, bisherige Geschichte, deine Anweisungen, für die Antwort reservierter Platz) und die Größe jeder an das Modell gesendeten Nachricht. Wenn ein Teil der Geschichte nicht hineingepasst hat, steht dort, wie viele Abschnitte weggelassen wurden. Für Abschnitte, die geschrieben wurden, bevor das aufgezeichnet wurde, gibt es kein Diagramm. |
| **Lore-Nutzung** | Listet die Einträge des [Lorebooks](../lorebooks/index.md) auf, die in den Prompt dieses Abschnitts eingeflossen sind, mit den Tokens, die jeder gekostet hat, und dem, was ihn gefunden hat (der Prompt oder der Inhalt eines anderen Eintrags, wenn das Lorebook tiefer scannt). Wenn Einträge in ihrer [Kurzfassung](../lorebooks/entries.md#short-versions) gesendet wurden, steht das dort, ebenso welche davon das Modell geöffnet hat. Bei Abschnitten, die von Hand getippt oder geschrieben wurden, bevor das aufgezeichnet wurde, oder die für ein Buch ohne Lorebook geschrieben wurden, steht, dass nichts aufgezeichnet wurde. Für das ganze Buch verwendest du **Lore-Nutzung** im Einstellungsmenü (⚙), siehe [unten](#which-lore-entries-were-used). |
| **Bilder** | Hängt Bilder an den Abschnitt an, siehe [Bilder](#images). |
| **Zusammenfassung generieren** / **Zusammenfassung anzeigen** | Fasst die Geschichte bis zu diesem Abschnitt zusammen oder zeigt die Zusammenfassung, siehe [Zusammenfassungen](summaries.md). |
| **Zusammenfassung löschen** | Entfernt die Zusammenfassung dieses Abschnitts. Bei einer [Meta-Zusammenfassung](summaries.md#meta-summaries) wirst du gefragt, ob sie aufgelöst oder ganz gelöscht werden soll. |
| **Löschen** | Löscht den Abschnitt, siehe [unten](#deleting-a-part). |

*Neu generieren* und *Variante* verwenden die Details des Zugs des letzten Abschnitts (siehe [unten](#turn-details)). Um zu ändern, was
geschehen soll, bearbeite sie zuerst.

![Das Menü eines Abschnitts mit geöffnetem Untermenü Untersuchen](../../images/story-part-menu.png)

![Token-Verbrauch eines Abschnitts](../../images/token-usage.png)

<a id="part-metadata"></a>

## Metadaten eines Abschnitts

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
Abschnitte werden so an das Modell gesendet, wie du sie bearbeitet hast.

Wenn du einen Abschnitt bearbeitest, den eine [Zusammenfassung](summaries.md) abdeckt, wird diese Zusammenfassung veraltet; Marginalia bemerkt das bei der nächsten
Generierung und verwirft die Zusammenfassung. Damit dir das nicht unbemerkt passiert, prüft **Speichern** den neuen Text zuerst: Würden dadurch Zusammenfassungen veralten, nennt ein Fenster ihre Anzahl und bietet **Zurück zur Bearbeitung** (nichts wird gespeichert, der Editor bleibt
mit deinem Text geöffnet), **Trotzdem speichern** (die Zusammenfassungen veralten) und **Speichern und Zusammenfassungen neu validieren** (der Text wird
gespeichert und die Zusammenfassungen bleiben gültig, für eine Änderung, die nicht ändert, was sie aussagen, etwa einen Tippfehler). Die Prüfung findet bei
**Speichern** statt (Menü, Tastenkürzel und Schaltfläche im Editor); die automatischen Speicherungen, zum Beispiel wenn du bei geöffnetem Editor eine Generierung
startest, fragen nicht nach.
<a id="keyboard-shortcuts"></a>

## Tastenkürzel

Am Computer (das [Smartphone-Layout](../phone.md) hat keine) funktioniert der Schreibablauf mit der Tastatur:

| Taste | |
|---|---|
| `+` | Öffnet das Feld *Anweisungen für den neuen Zug* mit dem Cursor in *Anweisungen*. |
| `Ctrl+Enter` | Generiert aus dem geöffneten Feld. `Esc` schließt es; die Tastatur steuert dann wieder die Geschichte. |
| `Ctrl+.` | Stoppt die laufende Generierung. |
| `s` / `r` | **Variante** / **Neu generieren** für den letzten Abschnitt. |
| `e` | Öffnet den Editor des Abschnitts, der am besten auf dem Bildschirm zu sehen ist (der letzte Abschnitt, wenn keiner zu sehen ist). |
| `Ctrl+S` | Speichert den Abschnitt, der gerade bearbeitet wird (auch wenn der Cursor in seinem Text steht). |
| `/` | Setzt den Cursor in die Befehlsleiste (zuerst wird der Geschichten-Tab angezeigt). |
| `Ctrl+Shift+F` | Öffnet den Tab *Gliederung* und setzt den Cursor in die Suche des Zweigs (`Enter` / `Shift+Enter` springen zum nächsten / vorherigen Treffer). |
| `Ctrl+Shift+H` | Öffnet das Fenster *Suchen und Ersetzen* des Buches. |
| `a` | **Auswahl kommentieren**: Legt eine Notiz zum markierten Text in einem Abschnitt an. |
| `Alt+PageDown` / `Alt+PageUp` | Zeigt den nächsten / vorherigen Tab und geht dabei in der Reihenfolge des Layouts durch die Tabs aller Bereiche, am Ende wieder von vorn. |

Eine Taste ohne `Ctrl`, `Alt` oder `Meta` (etwa `+`, `s`, `r`, `e`, `a`, `/`) funktioniert nur, wenn kein Textfeld den Fokus hat, sodass sie
dir beim Tippen nie in die Quere kommt. Die Tastenkürzel funktionieren im Geschichten-Tab des geöffneten Buches und nicht, solange ein anderes Fenster
darüber geöffnet ist. Die Schaltflächen zeigen ihre Taste im Tooltipp, und das Menü des letzten Abschnitts zeigt sie hinter *Bearbeiten*, *Neu generieren* und *Variante*. Auf einem Mac funktioniert `Cmd` dort, wo eine Taste `Ctrl` nennt (es sei denn, du hast diese `Cmd`-Taste einer anderen Aktion zugewiesen). Du kannst jede Taste unter
[Settings → Keyboard shortcuts](../account.md#keyboard-shortcuts) ändern.

<a id="deleting-a-part"></a>

## Einen Abschnitt löschen

**Löschen** entfernt den Abschnitt aus der Geschichte. Die Abschnitte, die darauf folgten, bleiben erhalten und setzen beim vorherigen Abschnitt an, sodass
das Löschen eines Abschnitts mitten in der Geschichte ihn einfach herausnimmt. Wenn du den letzten Abschnitt löschst, wird der Abschnitt davor zum neuen
Ende des Zweigs.

<a id="deleting-many-parts-at-once"></a>

### Viele Abschnitte auf einmal löschen

Das Einstellungsmenü (⚙) enthält **Massenlöschung**. Wenn du sie einschaltest, erscheint links neben jedem Abschnitt ein Kontrollkästchen, und unter
der Geschichte wird eine Leiste mit der Anzahl der markierten Abschnitte und einer Schaltfläche **Löschen** angezeigt. Hake die Abschnitte an, die du loswerden willst (die Markierungen bleiben
beim Scrollen erhalten, denn die Geschichte lädt nur einen Ausschnitt der Abschnitte); **Shift + Klick** auf ein Kontrollkästchen markiert (oder entmarkiert) alle Abschnitte
zwischen diesem und dem zuvor angeklickten; ein markierter Abschnitt ist rot getönt. Drücke dann auf **Löschen**: Nach einer Bestätigung werden die Abschnitte
nacheinander hinter einem Fortschrittsbalken gelöscht, der sich nicht anhalten lässt. Sie werden so gelöscht wie ein einzelner Abschnitt: Die Abschnitte, die auf einen gelöschten
Abschnitt folgten, setzen beim vorherigen Abschnitt an, und die gelöschten Abschnitte landen im Papierkorb. Danach wird die Geschichte wieder angezeigt, und die Massenlöschung
ist ausgeschaltet. **Abbrechen** in der Leiste oder ein erneutes Auswählen von **Massenlöschung** schaltet sie aus, ohne etwas zu löschen. Auch das Starten einer
Generierung schaltet sie aus. Ein markierter Abschnitt, an dem ein Fenster oder eine Übersetzung arbeitet, bleibt in der Geschichte, und Marginalia sagt, was ihn
gerade verwendet.

![Massenlöschung mit einigen markierten Abschnitten](../../images/story-mass-delete.png)

<a id="redrafting-a-part"></a>

## Einen Abschnitt überarbeiten

**Neu generieren** und **Variante** wirken nur auf den letzten Abschnitt und schreiben ihn von Grund auf neu. **Überarbeiten** wirkt auf jeden Abschnitt, auch auf einen
alten mitten in der Geschichte, und behält, was du nicht ändern lässt. Wähle **Überarbeiten** im Menü des Abschnitts:

1. Schreibe in **Anweisungen für die Überarbeitung**, was sich ändern soll: *mehr Dialog zwischen den beiden*, *den Kampf
   länger machen*, *die Erklärung der Karte streichen*, *das Ende so lassen, wie es ist*. Leere Anweisungen schreiben den Abschnitt mit
   denselben Ereignissen neu.
2. Wähle **Länge**, wenn der Abschnitt **Kürzer** oder **Länger** werden soll (voreingestellt ist **Gleiche Länge**): Ein Satz, der das verlangt, wird
   hinter deinen Anweisungen eingefügt (siehe [Redraft Shorter Prompt und Redraft Longer Prompt](prompts.md#redraft-shorter-and-longer)).
   Wähle **Überarbeiten**. Der Text läuft in **Überarbeiteter Text** ein; **Stopp** beendet das vorzeitig. Wähle **Erneut überarbeiten** für
   einen weiteren Versuch, wenn du magst mit anderen Anweisungen. **Unterschiede** zeigt Wort für Wort, was sich gegenüber dem Abschnitt geändert hat.
   Wenn der Abschnitt offene [Anmerkungen](annotations.md) hat, gibt **Deal with the open annotations of the part** (zunächst angehakt)
   sie ebenfalls an das Modell weiter, und **Anwenden** markiert sie als erledigt.
3. Der überarbeitete Text ist ein Feld, das du weiter bearbeiten kannst (das Symbol in der Ecke lässt es auf die Größe des ganzen Textes wachsen), und **Unterschiede** folgt deinen Änderungen. **Anwenden** ersetzt den Text des Abschnitts damit; **Schließen** verwirft
   ihn. Im Buch ändert sich nichts vor **Anwenden**.

![Das Überarbeitungsfenster: die Anweisungen, der neue Text und die Unterschiede](../../images/redraft-dialog.png)

Das Modell erhält die [Prompts für die Überarbeitung](prompts.md#redraft-prompt): den Abschnitt, deine Anweisungen, die Geschichte vor
dem Abschnitt (die ältere Geschichte als [Zusammenfassungen](summaries.md), soweit gültige vorhanden sind, den Rest als Text, den neuesten Abschnitt zuerst,
wenn nicht alles hineinpasst), so viel von der Geschichte nach dem Abschnitt, wie hineinpasst (bis zu einem Viertel des Platzes), das Lore-Wissen, das die
Lorebooks diesem Abschnitt jetzt liefern (für den Zug des Abschnitts neu berechnet, sodass eine Änderung an einem Eintrag die Überarbeitung erreicht; das Lore-Wissen,
mit dem der Abschnitt geschrieben wurde, wird nur verwendet, wenn das Buch kein Lorebook hat), die Erzählperspektive, die Zeitform und den Stil des Buches sowie die Szenerie, die Perspektivfigur, die anwesenden
Figuren und die Anweisungen des Zuges, aus dem der Abschnitt stammt. Die Geschichte nach dem Abschnitt ist dabei, damit der neue Text weiterhin in sie
übergeht: Ereignisse, auf die sich die folgenden Abschnitte stützen, sollten erhalten bleiben.

Der Abschnitt behält seinen Platz, seine Zusammenfassung, seine Bilder und die Angaben dazu, wie er generiert wurde; der Text, seine Wörter und Tokens werden ersetzt,
und der Abschnitt gilt als bearbeitet. Das Anwenden der Überarbeitung ist eine Bearbeitung wie **Speichern** im Editor, sodass [Zusammenfassungen](summaries.md),
die den alten Text beschreiben, veralten, und Marginalia sagt, wie viele. Eine Zusammenfassung am Abschnitt selbst gehört dazu.

Wenn eine Zusammenfassung den Abschnitt beschreibt (der Abschnitt hat eine, oder ein neuerer Abschnitt des Zweigs hat eine), hat das Fenster das Kontrollkästchen
**Revalidate the summaries this redraft makes outdated**, zunächst nicht angehakt. Hake es an, wenn die Zusammenfassungen noch das
Richtige sagen (die Überarbeitung hat den Wortlaut geändert, nicht das Geschehen): **Anwenden** berechnet dann ihren Hash neu, und sie bleiben
gültig. Lass es nicht angehakt, wenn sich die Ereignisse geändert haben, und erstelle die Zusammenfassungen neu.

Das Fenster blockiert die Geschichte nicht, siehe [Neben dem Fenster arbeiten](#working-beside-the-redraft-and-annotation-windows).
<a id="working-beside-the-redraft-and-annotation-windows"></a>

### Neben den Fenstern zum Überarbeiten und Kommentieren arbeiten

Auf dem Computer stehen die Fenster **Überarbeiten** und **Mit KI kommentieren** rechts neben der Geschichte und lassen sie benutzbar: Du kannst die Geschichte lesen,
scrollen und bearbeiten, während das Modell schreibt. Ziehe ein Fenster an seinem Titel, um es zu verschieben, oder an seinem Rand, um die Größe zu ändern. Der Pfeil
(⌄) im Titel klappt ein Fenster in das [Panel der Läufe](#the-panel-of-the-runs) unten links auf der Seite: Das Modell
arbeitet weiter, **Öffnen** (oder ein Klick auf den Eintrag) holt das Fenster zurück und **Stopp** hält das Modell an (sobald es fertig ist, schließt **Schließen**
das Fenster). Auf dem Smartphone verdecken die Fenster weiterhin die Geschichte, lassen sich aber genauso einklappen.

![Das Überarbeiten-Fenster neben der Geschichte, während das Modell schreibt, und der Lauf im Panel unten links](../../images/redraft-beside-story.png)

**Schließen und Stopp sind zwei verschiedene Dinge.** Das **Stopp** des Fensters hält das Modell an, und das Fenster bleibt mit dem bisher Eingetroffenen stehen. **Schließen**,
während das Modell arbeitet, hält es nicht an: Das Fenster klappt in das Panel, und das Modell arbeitet in seiner Warteschlange weiter; seine Antwort steht
im Fenster, wenn du es wieder öffnest. Schließe ein Fenster, dessen Modell fertig ist, oder **Schließen** es im Panel, und es ist weg; wenn du das Buch oder den Browser-Tab schließt,
wird auch ein eingeklapptes Fenster beendet. Dasselbe gilt
für die anderen Fenster, die auf ein Modell warten: eine **Zusammenfassung** (und *Zusammenfassungen erstellen*, *Rewrite all summaries*), den
[Reviewer](../extensions/reviewer.md), die Buchbeschreibung, die Generatoren für Lore und Gliederung, die Bild- und Manga-Generatoren und
den Persona-Schreiber der Beta Readers. Die Fenster *Studio* und *Convert* des Hörbuchs blockieren die Seite ebenfalls nicht; sie zu schließen hat die Umwandlung nie
gestoppt.

Solange ein Fenster an einem Abschnitt geöffnet (oder eingeklappt) ist, zeigt der Abschnitt neben seinem Menü, was er gerade tut (*Redrafting · The book*), und
**Neu generieren**, **Variante**, **Überarbeiten**, **Mit KI kommentieren**, **Merge into previous** und **Löschen** sind für diesen Abschnitt deaktiviert, damit das
Fenster seinen Abschnitt nicht verliert. Den Abschnitt zu bearbeiten bleibt möglich. Wenn du das Buch schließt, werden seine Fenster geschlossen und ihre Modelle gestoppt. Ein Abschnitt, an dem ein
[Übersetzer](../extensions/real-language-translator.md) arbeitet, zeigt auf dieselbe Weise *Die Rede des Abschnitts wird übersetzt ...*, und
zwei Übersetzer arbeiten nie gleichzeitig an einem Abschnitt: Der zweite meldet, dass der Abschnitt in Benutzung ist.

- Wenn du ein Überarbeiten des ganzen Abschnitts **Anwenden**, der Abschnitt aber geändert wurde, nachdem das Fenster geöffnet wurde (du hast ihn in der Zwischenzeit bearbeitet),
  fragt Marginalia zuerst nach: **Unterschiede** vergleicht dann den Abschnitt, wie er jetzt ist, mit der Überarbeitung, sodass du siehst, was das Anwenden
  ersetzen würde; wähle **Trotzdem anwenden** oder **Abbrechen**. Eine Überarbeitung, die [sich selbst anwendet](annotations.md#annotating-every-new-part-automatically), tut
  das nicht, wenn der Abschnitt geändert wurde: Das Fenster wartet stattdessen auf dich.
- Wenn der Abschnitt gelöscht wurde, bevor du die Überarbeitung **Anwenden** oder die Kommentare hinzufügst, sagt das Fenster es dir, schreibt nichts und
  schließt sich.

<a id="the-panel-of-the-runs"></a>

### Das Panel der Läufe

Alles, was gerade mit einem Modell an deinen Büchern arbeitet, steht unten links auf jeder Seite: eine Generierung, eine
Überarbeitung oder ein Kommentieren, eine Übersetzung durch den [Real Language](../extensions/real-language-translator.md)- oder
[Conlang](../extensions/conlang-translator.md)-Übersetzer, ein Neuschreiben der Zusammenfassungen, der Knowledge Tracker beim Lesen der Geschichte, eine [Audiobook](../extensions/audiobook.md)-Umwandlung, ein Befehl
der Befehlsleiste, der eine Weile dauert (*Anweisungen entwerfen*, eine Zusammenfassung ...: sein Fenster steht seitlich und klappt wie die anderen ein), ein
[Agent](../agents.md) bei der Arbeit. Die
Fenster, in denen du auf eine Antwort wartest, werden ebenfalls aufgeführt, solange das Modell antwortet: **Impersonate**, der Hilfeassistent, eine schnelle
Übersetzung, der Conlang-Designer, ein Chat von Side Query (und die Benennung seines Tabs), Beta Readers oder der Plot-Assistent. Das Panel zeigt
deine Läufe von **allen deinen geöffneten Seiten** (ein anderer Tab, das Smartphone), nicht nur die auf dieser Seite gestarteten. Läuft nichts, wird nichts angezeigt.
Das Fenster der Knowledge, State und Character Tracker ist ebenfalls ein Eintrag des Panels: Wird es geschlossen, während das Modell arbeitet, klappt es in das Panel.

![Das geöffnete Panel der Läufe: die Überarbeitung darin eingeklappt, mit dem Ende des Modelltextes, Öffnen und Stopp](../../images/runs-panel.png)

- **Zugeklappt** ist es eine kleine Leiste: der erste Lauf, wie viele weitere (*Die Rede des Abschnitts wird übersetzt ... · 2 more*) und ein bewegter Balken,
  solange ein Modell arbeitet. Klicke darauf, um die Liste zu öffnen; sie öffnet sich von selbst, wenn du ein Fenster hineinklappst. Sind einige Läufe
  beendet, schließt das **×** (*Leeren*) alle auf einmal, ohne die Liste zu öffnen.
- **Aufgeklappt** zeigt jeder Lauf, was er tut, das Buch, wie lange er läuft, worauf er wartet und das Ende dessen, was das Modell schreibt:
  - *Waiting for the model: 2 requests before this one*, wenn das Modell mit anderen Anfragen beschäftigt ist (siehe
    *Verbindungen* in [Inference providers](../inference-providers.md));
  - *Das Modell denkt nach ...* oder *Das Modell schreibt ...*, darunter das Ende seines Nachdenkens oder seiner Antwort;
  - *Wartet auf dich*, wenn der Lauf auf eine Entscheidung von dir wartet (eine Überarbeitung zum Anwenden, ein Vorschlag des Knowledge Trackers zum Prüfen,
    die Frage des Prompt Inspectors vor einer Generierung, ein Befehl des Plot-Assistenten, der erlaubt werden muss).
- **Pausieren** (bei [dem, was auf einen generierten Abschnitt folgt](#what-follows-a-generated-part), und beim **Automatisch schreiben** des Planers) lässt
  den laufenden Schritt zu Ende gehen und hält den Lauf dann vor seinem nächsten Schritt an: *Pausiert nach diesem Schritt*, solange der Schritt arbeitet, dann
  *Paused, goes on at ...* (oder *Pausiert, bis du fortsetzt*). **Fortsetzen** lässt ihn weiterlaufen.

  ![Ein pausierter Lauf von Automatisch schreiben im Panel der Läufe, mit Fortsetzen und Stopp](../../images/runs-panel-paused.png)
- **Stopp** hält den Lauf an, wo auch immer er gestartet wurde. **Öffnen** oder ein Klick auf den Eintrag zeigt ein eingeklapptes Fenster wieder (nur auf der
  Seite, auf der es geöffnet wurde) oder den Lauf selbst; es heißt **Prüfen**, wenn der Lauf auf dich wartet. Ein Lauf des Knowledge Trackers öffnet sein
  Buch auf dieser Seite (wenn hier kein anderes Buch geöffnet ist; sonst wirst du gebeten, zuerst jenes zu schließen), wechselt zum Tab Knowledge
  und zeigt die Prüfung. Das **Stopp** eines Agenten pausiert ihn. **Schließen** schließt ein Fenster endgültig (und stoppt sein Modell).
- **Was beendet ist**, bleibt zwei Stunden in der Liste, unterhalb dessen, was läuft, mit dem Ergebnis (*Abgeschlossen*, *Fehlgeschlagen*) und der Dauer: eine
  Übersetzung, Zusammenfassungen, das, was auf einen Abschnitt folgte, die Sitzung eines Agenten, ein Import, Arbeit, die weiterlief, nachdem du ihre Seite verlassen hast. **Schließen**
  nimmt es aus der Liste. Eine Generierung der Geschichte und die Läufe, die du gestoppt hast, werden nicht aufbewahrt.
- Auf dem Computer kannst du das Panel an seinem Griff (⋮ links daneben) verschieben; es bleibt in diesem Browser dort, wo du es lässt. In der unteren Hälfte
  der Seite wächst es beim Öffnen nach oben, wie in seiner Ecke, und es bleibt immer innerhalb der Seite. Steht es dort, wo der runde
  Button der [globalen Notizen](../notes.md) oder des [Hilfeassistenten](../administration/help-assistant.md) ist (über einem Buch sind alle in der
  linken unteren Ecke), weichen die Buttons aus und kommen zurück, wenn der Platz frei ist.

Wenn ein von dir gestarteter Lauf endet, nachdem seine Seite geschlossen wurde, sendet eine andere geöffnete Seite von dir ihre [Benachrichtigung](../account.md#notifications)
(bei den Läufen, die eine haben, etwa das Neuschreiben der Zusammenfassungen).

**Was abgelehnt wird, während etwas läuft.** Der nächste Abschnitt wird nicht generiert, solange ein [Überarbeiten](#redrafting-a-part)-Fenster des Buches
geöffnet ist (schließe es zuerst oder wende es an) oder solange ein Befehl der Befehlsleiste kurz vor dem Generieren steht. Ein Abschnitt wird nicht mit dem Abschnitt
davor zusammengeführt, solange ein Fenster oder eine Übersetzung an diesem arbeitet, und Suchen und Ersetzen lässt den Abschnitt aus, den eine Generierung gerade schreibt (er wird
als übersprungen gezählt). Ein [Agent](../agents.md) startet nicht in einem Buch, das in einem Fenster geöffnet ist oder an dem etwas anderes arbeitet. Wenn
mehrere Läufe auf ein Modell warten, kommt deine nächste Generierung vor dem Kommentieren, Übersetzen oder der Audioausgabe des vorherigen Abschnitts.
<a id="redrafting-only-a-passage"></a>

### Nur eine Passage überarbeiten

Um ein paar Sätze neu zu schreiben und den Rest des Abschnitts unangetastet zu lassen, markierst du sie im Text des Abschnitts und klickst mit der **rechten Maustaste** (auf dem Smartphone: lange drücken): Das Menü enthält **Auswahl überarbeiten**. (Das Menü ☰ des Abschnitts bietet dies nicht an, weil das Öffnen die Markierung in manchen Browsern verlieren kann.) Das Fenster funktioniert wie oben, mit zwei Unterschieden: Es zeigt den **Ausgewählten Text**, und die Überarbeitung ist nur der Text, der ihn ersetzt. Das Modell erhält den ganzen Abschnitt mit der markierten Auswahl sowie die Geschichte und das Lore darum herum, sodass die neue Passage an die Sätze davor und danach anschließt. **Unterschiede** vergleicht die Auswahl mit dem überarbeiteten Text; **Anwenden** setzt den überarbeiteten Text an die Stelle der Auswahl und behält den Rest des Abschnitts bei, einschließlich des Leerzeichens oder Zeilenumbruchs an den Rändern der Auswahl. Bei offenen [Anmerkungen](annotations.md) bietet das Kontrollkästchen nur diejenigen an, deren Passage sich mit der Auswahl überschneidet. Wurde der Abschnitt geändert, nachdem du den Text markiert hast (in einem anderen Fenster), lehnt **Anwenden** ab, und du markierst den Text erneut. Solange der Abschnitt bearbeitet wird, gilt die Auswahl im Editor, und die Bearbeitung wird zuerst gespeichert.


<a id="what-follows-a-generated-part"></a>

### Was auf einen generierten Abschnitt folgt

Wenn ein Abschnitt, den du generiert hast (von der Seite oder der Befehlsleiste aus), fertig ist, kann das Buch von sich aus noch mehr damit tun, in dieser Reihenfolge:

1. **Kommentieren**: Die [automatische Annotation](annotations.md#annotating-every-new-part-automatically) prüft den Abschnitt.
2. **Phrasen markieren**: Die [Phrasen-Beobachtungsliste](annotations.md#watching-for-phrases) kommentiert die Phrasen, die sie findet (ohne Modell).
3. **Überarbeiten**: Der Abschnitt wird neu geschrieben, um auf die Anmerkungen einzugehen.
4. **Übersetzen**: Die Übersetzer für [Echte Sprache](../extensions/real-language-translator.md) und [Conlang](../extensions/conlang-translator.md) übersetzen seine Reden.
5. **Wissen** und **Zustand**: Der [Knowledge Tracker](../extensions/knowledge-tracker.md) und der [State Tracker](../extensions/state-tracker.md) lesen ihn, beide gleichzeitig.
6. **Audio**: Das [Hörbuch](../extensions/audiobook.md) macht daraus Audio.

Es laufen nur die Schritte, die das Buch eingeschaltet hat. Sie laufen auf dem Server, die Seite kann also geschlossen werden, und sie bilden einen Eintrag im [Panel der Läufe](#the-panel-of-the-runs): *Nach Abschnitt 14: Annotate ✓ · Redraft … · Translate*, mit dem Text des Modells und einem einzigen **Stopp**. Was den Text verändert, kommt zuerst, damit der Tracker und das Audio den endgültigen Text erhalten. Ein Schritt, der auf dich wartet (Anmerkungen oder eine Überarbeitung zur Auswahl), öffnet sein Fenster, und der Eintrag hat **Prüfen**, um es auf einer anderen Seite zu öffnen.

- **Pausieren** am Eintrag lässt den laufenden Schritt zu Ende laufen und hält den nächsten an, zum Beispiel um nach der Annotation Anmerkungen zu korrigieren oder zu ergänzen, bevor die Überarbeitung läuft. Der Eintrag zeigt *Pausiert, geht weiter um ...*; **Fortsetzen** lässt ihn sofort weiterlaufen. Nach den Minuten, die bei **Minuten, die ein pausierter Lauf wartet** in [deinen Einstellungen](../account.md#general-settings) stehen (15, wenn du sie nicht änderst), läuft er von selbst weiter; bei 0 wartet er, bis du **Fortsetzen** drückst. **Stopp** funktioniert auch während der Pause und gilt wie alles andere auf dem Server: Das Schließen der Seite ändert nichts.
- **Stopp**, das Schließen eines Fensters, das auf dich wartet, oder ein fehlgeschlagener Schritt beendet den Ablauf an dieser Stelle: Was getan wurde, bleibt, der Rest läuft nicht, und eine Meldung nennt, was noch übrig ist und von Hand erledigt werden muss (jeder Schritt hat seine eigene Aktion am Abschnitt).
- Solange die **Überarbeitung** läuft, kann der nächste Abschnitt nicht generiert werden (du erfährst, durch welchen Lauf); während die anderen Schritte laufen, geht es.
- Der Abschnitt kann nicht gelöscht werden, bevor sein Text endgültig ist; generierst du ihn erneut, endet, was auf seine frühere Version folgte.
- Ein [Agent](../agents.md) führt diese Schritte mit seinen eigenen Befehlen aus: Auf einen Abschnitt, den ein Agent generiert hat, folgt nichts.

<a id="merging-a-part-into-the-previous-one"></a>

## Einen Abschnitt mit dem vorherigen zusammenführen

Ein Modell, das mitten im Satz aufgehört hat (Antwortlimit, abgebrochene Verbindung), lässt sich nicht zuverlässig anweisen, denselben Text „fortzusetzen“. Schreibe stattdessen den nächsten Abschnitt (*setze dort fort, wo der letzte Abschnitt aufgehört hat*) und verbinde die beiden mit **Mit dem vorherigen Abschnitt zusammenführen** im Menü des zweiten. Es öffnet sich eine Prüfansicht:

- **Texte verbinden mit**: einer Leerzeile, einem Zeilenumbruch, einem Leerzeichen oder nichts. Die Vorauswahl richtet sich nach dem Ende des vorherigen Textes: ein Absatz nach einem Text, der einen Satz beendet hat, ein Leerzeichen nach einem abgeschnittenen.
- Die **Szenerie**, die **POV-Figur**, die **anwesenden Figuren** und die **Anweisungen** beider Durchgänge, kombiniert in Feldern, die du bearbeiten kannst. Was beide Durchgänge am Anfang gemeinsam haben, bleibt einmal erhalten („Schreibe das Duell. Fasse dich kurz“ und „Schreibe das Duell. Füge Regen hinzu“ ergeben das erste und „Füge Regen hinzu“ in der nächsten Zeile).
- **Daten**: was die beiden Abschnitte speichern, Wert für Wert (zum Beispiel die [Variablen](../templates/macros.md) der Geschichte und die Daten von Erweiterungen), mit der Angabe, ob der Wert gleich, verschieden oder nur in einem der Abschnitte vorhanden ist. Der zusammengeführte Abschnitt behält den Wert des **späteren Abschnitts** (dort steht die Geschichte jetzt), es sei denn, du wählst dafür den Wert des vorherigen Abschnitts oder lässt den Wert weg. Gleiche Werte sind ausgeblendet, solange du sie nicht anzeigen lässt.

![Die Prüfansicht, bevor ein Abschnitt mit dem vorherigen zusammengeführt wird](../../images/part-merge-dialog.png)

Der vorherige Abschnitt behält seinen Platz, seine Zusammenfassung und die Angaben dazu, wie er generiert wurde (Prompt, Modell, Zeiten); er erhält den verbundenen Text, das verbundene Reasoning und die verbundenen Bilder, und seine Wörter und Tokens werden neu gezählt. Der zusammengeführte Abschnitt wird gelöscht (er liegt im [Papierkorb](../trash.md)), und was auf ihn folgte, setzt sich vom vorherigen Abschnitt aus fort. Zusammenfassungen, die die beiden Abschnitte abdecken, werden veraltet, wie nach einer Bearbeitung. Der [Verlauf](version-history.md#backups-copies-and-the-trash) des zusammengeführten Abschnitts wird entfernt, und der verbleibende Abschnitt hat den verbundenen Text als Version **Zusammengeführt**. Der Abschnitt kann nicht zusammengeführt werden, wenn er der erste Abschnitt des Buches ist oder wenn der Abschnitt davor weitere Fortsetzungen hat (Swipes des Abschnitts): Lösche sie oder mache sie zuerst zu einem Zweig.
<a id="images"></a>

## Bilder

Ein Abschnitt kann Bilder enthalten: eine Karte, ein Charakterporträt, eine Illustration. Wähle **Images** im Abschnittsmenü, um die Liste der Bilder des Abschnitts zu öffnen.

![Der Dialog „Bilder" eines Abschnitts](../../images/images-dialog.png)

- **Bild hinzufügen** (oder eine Datei darauf ziehen) lädt ein Bild im Format PNG, JPEG, GIF oder WebP mit bis zu 10 MB hoch. WebP-Bilder werden beim Hochladen in PNG umgewandelt, weil Word- und PDF-Dateien kein WebP enthalten können.
- **Bildunterschrift** wird unter dem Bild angezeigt. Sie kann leer bleiben.
- **Position im Abschnitt** ist ein 3x3-Raster. Die Spalte ist die Seite des Textes (links, Mitte, rechts), die Zeile ist die Stelle darin: oben liegt vor dem Text, die Mitte mitten im Text, unten nach dem Text. Klicke auf ein Feld, um es auszuwählen.
- **Text umfließt das Bild** lässt den Text um das Bild herumlaufen, statt über und unter ihm zu stehen. Links oder rechts läuft der Text neben dem Bild. In der mittleren Spalte steht der Text auf beiden Seiten: Einige Blöcke des Textes (etwa 400 Zeichen, mindestens zwei Blöcke) werden an dieser Zeile zu zwei Spalten, der erste Teil links vom Bild und der Rest rechts davon, sodass der Text in der linken Spalte nach unten läuft und in der rechten weitergeht. Zwei Bilder an derselben Stelle stehen zwischen den Spalten übereinander. Wenn der Text keinen Platz für zwei Spalten hat (nur ein Absatz, oder die Blöcke sind schon vom Bereich darüber belegt), steht das Bild als eigener, zentrierter Block da.
- **Breite** ist die Breite des Bildes in Prozent der Textbreite. **Automatisch** behält die Größe des Bildes bei (nie breiter als der Text; ein Bild mit Text auf beiden Seiten hat 30 %). Ein Bild, neben dem der Text läuft, ist höchstens 60 % breit, eines mit Text auf beiden Seiten höchstens 40 %, damit dem Text etwas Platz bleibt. Die Höhe folgt den Proportionen des Bildes.
- Die Papierkorb-Schaltfläche entfernt das Bild aus dem Abschnitt.

![Die Position eines Bildes: in der Mitte, vom Text umflossen](../../images/images-position.png)

**Vorschau wie im Viewer** (eine Schaltfläche im Dialog und derselbe Eintrag im Abschnittsmenü, wenn der Abschnitt Bilder hat) zeigt den Abschnitt so, wie der [Viewer](publishing.md) ihn darstellt, mit dem Textstil des Buches: die Bilder an den Stellen, an die du sie gesetzt hast, und mit einem Schalter für einen breiten oder einen schmalen (Handy-)Bildschirm. Sie verwendet den Text im Editor so, wie er gerade ist, gespeichert oder nicht.

![Die Vorschau: der Text in zwei Spalten mit dem Bild dazwischen](../../images/images-preview.png)

Der Story-Editor selbst verwendet die Position nicht: Er zeigt die Bilder als Liste unter dem Text des Abschnitts. Die Position wird vom Viewer und von den [Exporten](export.md#images) verwendet.

Wo im Text ein Bild steht, hängt nicht von mitgespeicherten Zahlen ab: Der Text wird zwischen seinen Blöcken geteilt (Absätze, Listen, Zitate und Codeblöcke werden nie zerschnitten), sodass die Bilder an ihrem Platz bleiben, wenn du den Text bearbeitest. Die Mitte ist die Stelle zwischen Blöcken, die der Mitte des Textes am nächsten liegt; ein Bild, das der Text unten umfließt, wird vor den letzten Block gesetzt, damit zumindest dieser Block neben ihm läuft. Bilder an derselben Stelle bleiben in der Reihenfolge der Liste; Bilder, die an derselben Stelle nebeneinander liegen (und die der Text nicht umfließt), stehen in einer Reihe, wenn sie hineinpassen. PDF und Word tun das für Bilder, die eine Breite haben.

Bilder sind **nicht Teil des Textes**. Das Modell sieht sie nie, sie stehen nicht im Prompt, sie zählen nicht als Tokens und sie verändern die [Zusammenfassungen](summaries.md) nicht. Sie sind auch kein Markdown: Ein im Text geschriebener Link `![](...)` ist kein Bild des Abschnitts, verwende stattdessen **Bilder**.

Gut zu wissen:

- **Neu generieren** behält die Bilder des Abschnitts, auch wenn die Generierung fehlschlägt. **Variante** schreibt einen neuen Abschnitt (eine neue Version neben der alten), der ohne Bilder beginnt. **Geschichte verzweigen** kopiert die Bilder in den neuen Abschnitt.
- Bilder gehören zu deinem Konto. Im [Viewer](publishing.md) sehen auch die Leser eines veröffentlichten Buches sie, es sei denn, du deaktivierst **Die Bilder den Lesern zeigen** im Tab *About* des Buches.
- Ein [Backup](backups.md) merkt sich, welche Bilder ein Abschnitt hat, aber nicht die Bilddateien. Wenn du ein Backup in ein anderes Konto oder in eine andere Installation wiederherstellst, erhältst du Abschnitte ohne ihre Bilder.
- Wenn du ein Bild aus einem Abschnitt entfernst, wird es nur vom Abschnitt gelöst. Die Datei bleibt erhalten und wird weiterhin in den [Resources](../resources.md) aufgeführt, wo du sie herunterladen, ersetzen oder löschen kannst. Wenn du sie dort löschst, wird sie aus jedem Abschnitt entfernt, der sie verwendet. Die Datei selbst bleibt im Datenordner.

<a id="summaries"></a>

## Zusammenfassungen

Die Schaltfläche **Zusammenfassungen** in der unteren Leiste (links neben dem Einstellungsmenü ⚙) öffnet die Übersicht der Zusammenfassungen des Zweigs, in der sie bearbeitet, gelöscht und zu Meta-Zusammenfassungen zusammengeführt werden können. Der Tooltip der Schaltfläche zeigt, wie viele Tokens die verwendeten Zusammenfassungen im Prompt belegen. Siehe [Zusammenfassungen](summaries.md#the-summaries-overview).

<a id="how-much-of-the-context-the-story-takes"></a>

## Wie viel vom Kontext die Geschichte belegt

Das Einstellungsmenü (⚙) enthält **Tokens des Zweigs**. Es zeigt, noch bevor du etwas generierst, was die Geschichte des aktiven Zweigs vom Prompt belegt: einen Balken für die Geschichte **ohne Zusammenfassungen** (alle Abschnitte) und **mit Zusammenfassungen** (die Zusammenfassungen und die Abschnitte nach der neuesten) sowie eine Tabelle mit den Abschnitten, den Tokens und dem Anteil am **Prompt-Budget** (der Kontext des Modells des Buches abzüglich des Platzes für die Antwort). Es zählen nur Zusammenfassungen, die die Geschichte noch beschreiben; diejenigen, die nicht mehr passen, werden genannt und beim Generieren eines Abschnitts verworfen. Das Lore, das System-Template und die Anweisungen des Zuges beanspruchen Platz aus demselben Budget. Ohne ein Modell mit einer Kontextgröße hat die Tabelle keine Anteile.

![Tokens des Zweigs](../../images/branch-tokens.png)

<a id="which-lore-entries-were-used"></a>

## Welche Lore-Einträge verwendet wurden

**Lore-Nutzung** im Einstellungsmenü (⚙, **Analyse**) zeigt, welche Einträge des Lorebooks des Buches von den Generierungen verwendet wurden und welche nie, sodass ein Lorebook danach gekürzt werden kann, was es tatsächlich bewirkt, und nicht nach Vermutungen. Jede Generierung zeichnet auf, welche Einträge in ihren Prompt gelangt sind (und die Tokens jedes Eintrags); das Fenster summiert das über die Abschnitte:

- **Abschnitte** legt fest, was gezählt wird: der **Aktiver Zweig** oder **Alle Zweige**, also jeder Zweig und jede Variante des Buches.
- **Ab Abschnitt** und **Bis Abschnitt** begrenzen den Bereich, nummeriert wie in der Gliederung (der erste Abschnitt eines Zweigs ist 1, bei allen Zweigen ist die Nummer die Tiefe des Abschnitts im Baum); lass sie leer für Anfang und Ende.
- **Anzeigen** behält die Einträge, die in den gezählten Abschnitten **Nie verwendet**, **Manchmal verwendet** oder **Immer verwendet** wurden.

![Das Fenster „Lore-Nutzung"](../../images/lore-usage.png)

Die Tabelle hat eine Zeile für jeden Eintrag der Lorebooks des Buches, die am häufigsten verwendeten zuerst: sein Lorebook, ob er nie, manchmal oder immer verwendet wurde, in wie vielen Abschnitten (von den Abschnitten, die eine Aufzeichnung haben, mit dem Prozentwert), die Tokens, die er insgesamt und pro Verwendung gekostet hat, sowie den ersten und den letzten Abschnitt, der ihn verwendet hat. Klicke auf eine Spaltenüberschrift, um zu sortieren. Ein Eintrag, der früher verwendet wurde, aber jetzt nicht mehr in den Lorebooks des Buches ist (gelöscht, verschoben, oder sein Lorebook ist abgeschaltet oder gehört nicht mehr zum Buch), bleibt in der Liste und ist mit *derzeit nicht im Lorebook* markiert; ein gelöschter hat keinen Namen. Bei einem Eintrag mit einer [Kurzfassung](../lorebooks/entries.md#short-versions) steht im Status außerdem, in wie vielen Abschnitten der Prompt die Kurzfassung enthielt und in wie vielen das Modell den Eintrag geöffnet hat; die Tokens schließen ein, was es geöffnet hat.

Es werden nur die Abschnitte gezählt, die eine Aufzeichnung haben: Ein von Hand getippter Abschnitt, einer, der geschrieben wurde, bevor Marginalia diese Aufzeichnung führte, oder einer, der geschrieben wurde, als das Buch kein Lorebook hatte, hat keine, und das Fenster nennt ihre Anzahl. *Immer verwendet*e Einträge könnten konstante Einträge sein, *nie verwendete* sind Kandidaten zum Entfernen oder für einen besseren Filter; [**Aktivierung in der Vorschau anzeigen**](../lorebooks/entries.md#preview-activation) im Lorebook-Editor zeigt, warum ein Eintrag jetzt nicht ausgelöst wird.
<a id="text-styles"></a>

## Textstile

Das Einstellungsmenü (⚙) in der unteren Leiste enthält **Appearance → Stile für Text ändern**, ein Menü mit einem Eintrag pro Stil, nach Namen sortiert.
Wie du einen Stil erstellst, steht in der [Anleitung zu Stilen](styling-guide.md).
Ein Stil legt fest, wie der Text der Teile aussieht: Schriftart, Größe, Farben, Ausrichtung, Überschriften ... Die Anwendung bringt zwei
Stile mit, die sich nicht ändern lassen: **Normal** (das Aussehen der Anwendung) und **Book** (ein buchartiger Lesestil, den der
[Viewer](publishing.md) verwendet). Eigene Stile kannst du unter [Settings → Styles](../account.md#styles) anlegen.

- Der erste Eintrag, **Standard (...)**, folgt deinem *Standardstil* (dem Stil, der in *Settings → Styles* markiert ist, Normal, wenn du
  keinen gewählt hast). Ein neues Buch hat keinen eigenen Stil und zeigt diesen an.
- Wenn du einen anderen Eintrag wählst, wird der Stil **im Buch** gespeichert und überschreibt so den Standard nur für dieses Buch; der angehakte Eintrag
  ist der, den das Buch gerade hat. **Standard** nimmt die Wahl zurück.
- Ein Stil, den du löschst, fällt in den Büchern, die ihn verwendet haben, auf deinen Standard zurück.

![Appearance, Stile für Text ändern: die Stile zur Auswahl](../../images/story-style-menu.png)

Im Stil **Book** sind Absätze im Blocksatz gesetzt, und lange Wörter werden automatisch getrennt, und zwar mit dem Wörterbuch der
**Sprache** des Buchs (festgelegt im [Tab About](managing-books.md#the-about-tab)). Die Silbentrennung übernimmt der Browser;
für einige seltene Sprachen gibt es dort kein Wörterbuch, und der Text wird dann einfach nicht getrennt.

Bücher, bei denen der alte Schalter *Stile für Text ändern* eingeschaltet war, zeigen weiterhin den Stil Book an, bis du einen anderen Eintrag wählst.

<a id="highlighting-generated-text"></a>

## Generierten Text hervorheben

Das Einstellungsmenü (⚙) enthält außerdem den Schalter **Generierten Text hervorheben**. Solange er eingeschaltet ist, werden die Wörter, die ein Modell geschrieben hat,
in jedem Teil hervorgehoben, sodass auffällt, was du hinzugefügt oder umgeschrieben hast. Marginalia verfolgt den Text durch die
[Versionen des Teils](version-history.md): Jede Version wird über die vorherige gelegt, und die Wörter, die beide gemeinsam haben, behalten
ihren Urheber. Ein Satz, den du in einen generierten Text getippt hast, bleibt also deiner, egal wie oft das Modell den Rest umschreibt. Ein Teil,
den du nie bearbeitet hast, wird ganz hervorgehoben; bei einem Teil, den du selbst geschrieben hast, wird nichts hervorgehoben. Was ein Agent geschrieben hat, zählt als
Text des Modells. Der Schalter wird nicht gespeichert: Beim erneuten Öffnen der Seite ist er wieder ausgeschaltet.

Ein Teil, dessen [Verlauf ausgeschaltet ist](version-history.md), hat keine Versionen, die sich verfolgen ließen: Er wird mit dem Text verglichen, den das Modell
zuerst generiert hat. Die Hervorhebung funktioniert auch auf dem [Smartphone](../phone.md).

Dieselbe Zählung liefert das Verhältnis: Der Tab **Info** des Buchs enthält **Urheberschaft des Zweigs** mit einer Schaltfläche **Berechnen**, die anzeigt,
wie viel Prozent der Wörter des aktiven Zweigs du geschrieben hast und wie viele ein Modell generiert hat. Der
[Export](export.md) kann die Datei mit einer entsprechenden Angabe abschließen.

![Hervorgehobener generierter Text und das Einstellungsmenü](../../images/highlight-generated.png)

<a id="commands"></a>

## Befehle

Neben dem Menü unter der Geschichte gibt es eine **Befehlszeile**: Tippe `/`, um die Befehle zu sehen, wähle einen aus und drücke **Enter**
(oder die Play-Schaltfläche), um ihn auszuführen. Was ein Befehl zurückgibt, wird in einem kleinen Fenster über der Zeile angezeigt. Unter
[Befehle](../commands/index.md) steht, wie du Argumente schreibst, was die Hilfe anzeigt und wie du einen Befehl abbrichst, der etwas
länger dauert. Die Befehlszeile gibt es bisher nur im Story-Tab des Desktop-Layouts.

<a id="search-and-replace"></a>

## Suchen und Ersetzen

Das Einstellungsmenü (⚙) enthält außerdem **Verlauf des Buchs löschen** und **Papierkorb des Verlaufs leeren**, siehe [Versionsverlauf](version-history.md#deleting-versions).

Das Einstellungsmenü (⚙) enthält außerdem **Suchen und Ersetzen**, womit du ein Wort, einen Namen oder eine Wendung in der gesamten Geschichte auf einmal
änderst. Das Fenster hat ein Feld **Suchen nach** und ein Feld **Ersetzen durch** sowie diese Optionen:

![Das Einstellungsmenü mit Suchen und Ersetzen](../../images/story-settings-menu.png)

![Das Fenster Suchen und Ersetzen mit einem eingegebenen Suchtext](../../images/search-replace-dialog.png)

| Option | Standard | Bedeutung |
|---|---|---|
| **Per Regex suchen** | aus | Der Suchtext ist ein [regulärer Ausdruck](../regular-expressions.md), und der Ersatztext kann dessen Gruppen verwenden (`$1`). Andernfalls wird der Text so gesucht, wie du ihn eingegeben hast. |
| **Groß-/Kleinschreibung beachten** | an | Ein Text wird nur in der Schreibweise gefunden, in der du ihn eingegeben hast (*John* findet nicht *john*). Aus: Die Groß-/Kleinschreibung spielt keine Rolle. Gesperrt, solange **Per Regex suchen** eingeschaltet ist. |
| **In Zusammenfassungen suchen** | an | Auch die [Zusammenfassungen](summaries.md) werden durchsucht und geändert. |
| **In allen Zweigen suchen** | aus | Es werden alle [Zweige](branches-and-story-tree.md) durchsucht, sonst nur der aktive. |
| **Alle Zusammenfassungen neu validieren** | an | Nach dem Ersetzen ist jede [Zusammenfassung](summaries.md) des Buchs wieder gültig, siehe unten. |

Bei einem regulären Ausdruck wird die Groß-/Kleinschreibung immer so genommen, wie du sie getippt hast. Beginne ihn mit `(?i)`, um sie zu ignorieren. Drücke **Suchen**
(die Schaltfläche rechts neben den Feldern; auf dem Smartphone darunter). Der Fortschrittsbalken zeigt, wie weit die Suche ist, und **Stopp**
daneben unterbricht sie. Eine Suche ändert nichts.

Die Tabelle listet jeden Teil der Geschichte und jede Zusammenfassung mit einem Treffer auf, jeweils mit Typ und ID. Öffne eine Zeile, um die
Treffer darin zu sehen: den Text um den Treffer herum, wie er ist und wie er nach dem Ersetzen sein wird. Ein Treffer oder ein Ersatz, der
zu lang zum Anzeigen ist, wird als *[gesuchter Text]* bzw. *[Ersatztext]* geschrieben.

![Die Treffer einer Suche, der erste Teil geöffnet](../../images/search-replace-found.png)

Wenn du in den Feldern **Suchen nach** oder **Ersetzen durch** **Enter** drückst, hat das dieselbe Wirkung wie **Suchen**.

Wenn die Suche beendet ist, sind die Felder und Optionen gesperrt, und die Schaltfläche **Ersetzen** ist aktiviert. **Erneut suchen** verwirft,
was gefunden wurde, und entsperrt das Fenster, sodass du die Suche ändern kannst. **Ersetzen** ändert die Geschichte: Das Fenster ist
vollständig eingefroren (auch **Stopp** funktioniert nicht), bis der Vorgang abgeschlossen ist, und ist danach wieder leer. Ersetzte Teile werden als
bearbeitet markiert, als hättest du sie selbst bearbeitet.

Ein Ersetzen im Text, den eine [Zusammenfassung](summaries.md#when-summaries-become-outdated) beschreibt, würde die Zusammenfassung veralten lassen.
Ist **Alle Zusammenfassungen neu validieren** eingeschaltet, berechnet Marginalia den Prüfwert jeder Zusammenfassung des Buchs neu (auch der aller
Zweige, auch der, die das Ersetzen nicht berührt hat, und auch der, die vorher schon veraltet waren), sodass danach alle gültig sind. Dadurch wird auch eine veraltete Zusammenfassung gültig, ohne dass ihr Text geprüft wurde. Nutze die Option also, wenn du weißt, dass die
Zusammenfassungen noch das Richtige aussagen.

Ist die Option ausgeschaltet, werden nur die Zusammenfassungen aktualisiert, die von der Suche erfasst werden. Die nicht erfassten (Zusammenfassungen von
Zweigen, die nicht durchsucht werden und ihre früheren Teile mit dem aktiven Zweig teilen; oder alle, wenn Zusammenfassungen
nicht durchsucht werden) veralten. Gibt es solche Zusammenfassungen, sagt Marginalia dir, wie viele es sind, und fragt, ob es weitergehen soll. Eine
Zusammenfassung, die schon veraltet war, bleibt es.

![Die Warnung vor Zusammenfassungen, die veralten würden](../../images/search-replace-warning.png)

Im [Smartphone-Layout](../phone.md) stehen im selben Fenster die Felder und Schaltflächen untereinander, und die Tabelle hat eine
Spalte, die Typ und ID zeigt, darunter den Treffer und den Ersatz.

Die [Übersicht der Zusammenfassungen](summaries.md#search-and-replace-in-the-summaries) hat dasselbe Fenster nur für die Zusammenfassungen.

Dasselbe Suchen und Ersetzen lässt sich über die [Befehlszeile](../commands/index.md#commands-that-come-with-marginalia)
mit `/search-replace-parts` ausführen; vor dem Ersetzen wird nachgefragt.
<a id="importing-into-the-book"></a>

## In das Buch importieren

Das Einstellungsmenü (⚙) enthält **Importieren** (unter **Import & Export**). Es ist das Fenster des Tabs „Books“, das aus einer Datei ein neues Buch erstellt (siehe [Bücher verwalten](managing-books.md#creating-a-book)), und zwar für das Buch, in dem du dich gerade befindest: Die Abschnitte werden stattdessen **der Geschichte hinzugefügt**. Als **Source** kannst du das Zip-Archiv mit `.md`-Dateien, ein Dokument (Word, LibreOffice, RTF, Markdown, Klartext, EPUB), das Zip eines Obsidian-Vaults oder das Zip eines Scrivener-Projekts wählen; jede Quelle hat denselben Text und dieselben Optionen wie dort (die Wörter pro Abschnitt und die Überschriftenebene der Kapitel), und eine Zeile sagt dir, was der Import erzeugen wird. Die Chats von SillyTavern und LM Studio werden nicht angeboten: Sie sind ein Baum aus Verzweigungen, der mitten in einer Geschichte keinen Platz hat.

**Die Abschnitte platzieren** legt fest, wohin sie kommen:

- **Am Ende der Geschichte**: nach dem letzten Abschnitt des aktiven Zweigs (bei einem leeren Buch der erste Abschnitt).
- **Vor einem Abschnitt** oder **Nach einem Abschnitt**: Wähle den Abschnitt aus der Liste (die Zahlen sind die Positionen im aktiven Zweig, mit dem Textanfang). Die Abschnitte werden zwischen zwei Abschnitte gesetzt: Alles, was auf die Stelle folgte, mit all seinen Zweigen, folgt den neuen Abschnitten, und kein Abschnitt wird verändert oder neu erstellt. Das Ende der Geschichte bleibt, wo es war (die Geschichte ist um so viele Abschnitte länger).
  Die Zusammenfassungen, die die Stelle abdecken, sind veraltet, da sie die Geschichte ohne die neuen Abschnitte beschreiben: Das Fenster [Zusammenfassungen](summaries.md) zeigt sie an und erstellt sie neu.

![Das Importfenster eines Buchs](../images/book-import-into.png)

Die Abschnitte eines Archivs sind die Dateien in der Reihenfolge ihrer Namen, wobei Zahlen in den Namen als Zahlen verglichen werden (`2.md` vor `10.md`), auch in Ordnern des Archivs. Ordner, versteckte Dateien (`.name`), der Ordner `__MACOSX` und Dateien, die nicht `.md` sind, werden übersprungen. Die Datei ist der Text des Abschnitts, so wie er ist; er wird nicht an das Modell gesendet und nicht verändert; alle Abschnitte gelten als von dir geschrieben.

Der Import zeigt einen Fortschrittsbalken mit der Anzahl der erledigten Abschnitte. **Stopp** beendet ihn nach dem Abschnitt, der gerade gespeichert wird: Die bereits hinzugefügten Abschnitte bleiben in der Geschichte (der Import wird nicht rückgängig gemacht), und eine Meldung nennt, wie viele importiert wurden.

<a id="after-an-import"></a>

### Nach einem Import

Wenn die Abschnitte im Buch sind, bietet das Fenster **Import abgeschlossen** zwei Dinge an, die das Weiterschreiben an einer langen Geschichte erleichtern (ein Buch, das gerade als neues Buch importiert wurde, wird zuerst geöffnet, und das Fenster liegt davor). Beide findest du auch im Einstellungsmenü (⚙, **Analyse**), sodass du sie später oder erneut ausführen kannst:

- **Create summaries...** schreibt die Zusammenfassungen des Importierten, siehe [Zusammenfassungen erstellen](summaries.md#create-summaries). Tu das zuerst: Ein Agent sperrt das Buch, solange er arbeitet.
- **Take lore notes with an agent...** startet einen [Agenten](../agents.md), der die Geschichte liest und die Figuren, Orte, Dinge und Begriffe, die er findet, als Einträge des Lorebooks des Buchs aufschreibt, siehe [Lore-Notizen](../agents.md#lore-notes-of-an-imported-book).

**Nicht jetzt** schließt das Fenster und tut keines von beiden.

![Das Fenster nach einem Import](../../images/import-finished.png)

Derselbe Import in ein Lorebook wird unter [Import & Export](../lorebooks/import-export.md#importing-an-archive-of-text-files) beschrieben.

<a id="exporting-the-story"></a>

## Die Geschichte exportieren

Das Einstellungsmenü (⚙) enthält außerdem **Geschichte exportieren**, das den aktiven Zweig als Text-, Markdown-, HTML-, Word-, PDF- oder EPUB-Datei speichert. Siehe [Ein Buch exportieren](export.md).

<a id="what-the-model-gets"></a>

## Was das Modell erhält

Für jeden neuen Abschnitt sendet Marginalia:

1. Das **Master-Template** als Systemnachricht: Rolle, Einträge des [Lorebooks](../lorebooks/index.md), Erzählperspektive, Zeitform, Stil und [Zusammenfassungen](summaries.md). Der Jailbreak-Prompt des [Inferenzanbieters](../inference-providers.md#general-settings) steht, falls aktiviert, ganz am Anfang.
2. Die vorherigen Abschnitte des aktiven Zweigs als frühere Antworten des Modells selbst – so viele, wie in das [Kontextlimit](../protocols.md#limits) passen, die neuesten zuerst. Ältere Abschnitte, die nicht mehr passen, werden weggelassen (es sei denn, eine [Zusammenfassung](summaries.md) deckt sie ab).
3. Den **User-Prompt** mit den Anweisungen für den neuen Abschnitt.

*Prompt anzeigen* bei einem beliebigen Abschnitt zeigt genau, was gesendet wurde. Die Templates findest du unter [Buch-Prompts](prompts.md).
