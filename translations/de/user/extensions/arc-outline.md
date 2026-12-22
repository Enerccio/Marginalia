---
label: Handlungsbogen-Gliederung
order: 24
---

# Handlungsbogen-Gliederung

Der Plan deines Buches in der Seitenleiste: Handlungsbögen, jeweils in Kapitel unterteilt, mit dem Status jedes einzelnen, und ein Modell, das Handlungsbögen und Kapitel für dich schreiben kann. Die Gliederung ist nicht Teil des Prompts der Geschichte; die Generatoren und die [Side Query](side-query.md) können sie verwenden, wenn du sie darum bittest.

<a id="the-arcs-tab"></a>

## Der Tab „Handlungsbögen"

Die linke Seitenleiste des [Story-Editors](../books/story-editor.md) erhält neben *Outline* einen Tab **Handlungsbögen**. **Neuen Handlungsbogen hinzufügen** öffnet den Dialog eines Handlungsbogens:

| Feld | |
|---|---|
| Title | Pflichtfeld. |
| Description | Was darin passiert. |
| Note (private) | Notizen für dich selbst. |
| State | **Geplant**, **Aktuell** oder **Abgeschlossen**. |
| Verknüpfter Abschnitt | Der Teil der Geschichte, zu dem der Handlungsbogen oder das Kapitel gehört, siehe [unten](#linking-to-the-story). |

Kapitel haben dieselben Felder. Die Liste zeigt jeden Handlungsbogen als Karte, darunter eingerückt seine Kapitel. Die Farbe einer Karte richtet sich nach ihrem Status: grau für geplante, blau für den aktuellen, grün mit abgedunkeltem Titel für abgeschlossene. Die Schaltflächen einer Karte:

| Schaltfläche | |
|---|---|
| Kalender / Play / Haken | Der Status; öffnet ein Menü, um ihn zu ändern. |
| Chevron (Handlungsbögen) | Blendet die Kapitel des Handlungsbogens aus oder ein. |
| Chevron (Kapitel mit Notiz) | Zeigt oder verbirgt die Notiz des Kapitels unter seiner Beschreibung, damit du sie lesen kannst, ohne den Dialog zu öffnen. |
| Pfeile | Verschieben den Handlungsbogen oder das Kapitel nach oben oder unten. |
| Plus (Handlungsbögen) | Fügt am Ende des Handlungsbogens ein Kapitel hinzu. |
| Zauberstab (Handlungsbögen) | Bittet das Modell, Kapitel für den Handlungsbogen zu schreiben, siehe [unten](#generating-chapters). |
| Pinnnadel | Verknüpft (pinnt) den Handlungsbogen oder das Kapitel mit dem Abschnitt, der in der Geschichte am deutlichsten sichtbar ist, siehe [unten](#linking-to-the-story). |
| Zielscheibe (Handlungsbögen und Kapitel mit verknüpftem Abschnitt) | Scrollt die Geschichte zu dem Abschnitt, mit dem sie verknüpft sind. |
| Stift | Öffnet ihn im Dialog. |
| Papierkorb | Löscht ihn (einen Handlungsbogen samt allen Kapiteln) nach einer Bestätigung. |
| Roboter (generierte Handlungsbögen und Kapitel) | Zeigt, was das Modell geschrieben hat, siehe [unten](#generating-an-arc). |

Neben dem Zauberstab oben befindet sich ein Stift mit Feder: Er entwirft die Anweisungen für den nächsten Durchgang anhand des aktuellen Kapitels, siehe [unten](#drafting-the-instructions-for-the-current-chapter).

![Der Tab „Handlungsbögen": ein abgeschlossener, ein aktueller und ein geplanter Handlungsbogen](../../images/plugin-arcoutline-tab.png)

<a id="linking-to-the-story"></a>

### Mit der Geschichte verknüpfen

Ein Handlungsbogen oder ein Kapitel kann **mit einem Abschnitt der Geschichte verknüpft** werden, sodass du vom Plan direkt zur Stelle im Text springen kannst. Der Dialog hat das Feld **Verknüpfter Abschnitt**: die Position des Abschnitts im aktiven Zweig, ab 1 gezählt, wie es der Tab *Outline* zeigt (`#12`). Gib sie ein, oder drücke die Schaltfläche **Link** daneben, um den Abschnitt zu übernehmen, der in diesem Moment in der Geschichte am **deutlichsten sichtbar** ist (scrolle zuerst zur Stelle, öffne dann den Dialog); die Schaltfläche **Zielscheibe** scrollt die Geschichte zu dem Abschnitt im Feld. Ein verknüpfter Handlungsbogen oder ein verknüpftes Kapitel hat die Zielscheibe auch auf seiner Karte. Die **Pinnnadel** auf einer Karte macht dasselbe wie die Link-Schaltfläche, aber ohne Dialog: Scrolle die Geschichte dorthin, wo das Kapitel beginnt, und drücke sie. Der Link ist die Position im Zweig, er zeigt also auf einen anderen Abschnitt, wenn davor Abschnitte gelöscht oder eingefügt werden; ändere ihn dann. Ein Import aus der Geschichte verknüpft die Kapitel für dich, siehe [unten](#importing-an-arc-from-the-story).

<a id="chapter-headings-in-the-text"></a>

### Kapitelüberschriften im Text

**Kapitelüberschriften im Text** im Menü des Zauberstabs oben schreibt eine Überschrift an den Anfang des Abschnitts, mit dem jedes Kapitel [verknüpft](#linking-to-the-story) ist, zum Beispiel `# Chapter 4: The Storm`, sodass der Text der Geschichte seine Kapitel trägt (die Chapter-Marker-Erweiterung und Exporte greifen sie auf). Der Dialog listet die Überschriften, die er schreiben würde, samt ihrem Abschnitt auf, während du etwas änderst:

| Option | |
|---|---|
| Arcs get headings too | Aus: Nur Kapitel erhalten eine Überschrift (`#`), die Handlungsbögen bleiben außen vor. An: Jeder Handlungsbogen erhält eine Überschrift (`#`) und seine Kapitel eine Ebene darunter (`##`). Ein Handlungsbogen, der selbst nicht verknüpft ist, geht an den Abschnitt seines ersten verknüpften Kapitels. |
| Prefix of the arcs / of the chapters | Das Wort vor der Nummer, zunächst *Part* und *Chapter*. Leer ergibt `4. The Storm`. |
| Numbers | Arabisch (1, 2, 3), römisch (I, II, III) oder keine. Kapitel werden nach ihrer Position in der Gliederung nummeriert, verknüpft oder nicht, sodass ein noch nicht geschriebenes Kapitel seine Nummer frei hält. |
| Number the chapters from 1 in every arc | Andernfalls werden die Kapitel durch das ganze Buch hindurch nummeriert. |
| Put the titles into the headings | Aus ergibt `Chapter 4` allein. |
| Remove every other heading of the story first | Jede Überschriftenzeile des aktiven Zweigs wird entfernt, bevor die neuen Überschriften geschrieben werden, für den Fall, dass Kapitel seit dem letzten Durchlauf anderswo verknüpft wurden. |
| Keep the summaries valid | Zunächst an. Eine Überschrift ändert nichts am Geschehen, daher werden die Zusammenfassungen, die die Geschichte vor der Änderung beschrieben haben, wieder als gültig markiert (Zusammenfassungen, die bereits veraltet waren, bleiben veraltet). |

**Überschriften schreiben** fügt sie ein; Überschriften, mit denen ein Abschnitt bereits beginnt, werden ersetzt, sodass ein erneuter Durchlauf nach einer Änderung der Gliederung sie nicht doppelt einfügt. **Alle Überschriften entfernen** (nach einer Bestätigung) löscht jede Überschriftenzeile aus dem Text des aktiven Zweigs. Jeder geänderte Abschnitt behält seinen alten Text in seinem Verlauf. Ein abgeschlossenes oder aktuelles Kapitel ohne Link und ein Link hinter dem Ende des aktiven Zweigs erhalten keine Überschrift und werden gemeldet. Die Optionen werden gespeichert.

<a id="the-note-of-a-chapter"></a>

### Die Notiz eines Kapitels

Ein Kapitel mit einer Notiz zeigt rechts einen Chevron. Er öffnet die Notiz in der Liste unter der Beschreibung, sodass du die Details eines Kapitels (zum Beispiel die, die das Modell dafür geschrieben hat) lesen kannst, ohne den Dialog zu öffnen; drücke ihn erneut, um die Notiz zu verbergen. Welche Notizen geöffnet sind, wird nicht gespeichert.

![Ein Kapitel mit angezeigter Notiz](../../images/plugin-arcoutline-note.png)

<a id="moving-chapters-between-arcs"></a>

### Kapitel zwischen Handlungsbögen verschieben

Ein Kapitel, das von der ersten Stelle seines Handlungsbogens nach oben verschoben wird, landet am Ende des vorherigen Handlungsbogens; eines, das von der letzten Stelle nach unten verschoben wird, landet am Anfang des nächsten. Drücke den Pfeil immer wieder, um ein Kapitel so weit zu bringen, wie du möchtest.

<a id="drafting-the-instructions-for-the-current-chapter"></a>

### Die Anweisungen für das aktuelle Kapitel entwerfen

Der Stift mit Feder neben *Neuen Handlungsbogen hinzufügen* öffnet das Fenster, in dem das Modell die [Anweisungen entwerfen](../books/story-editor.md#drafting-the-instructions) kann, und zwar für den nächsten Durchgang, mit den Daten des Kapitels, bei dem die Geschichte gerade steht, als **Plan der Geschichte**. Das aktuelle Kapitel ist das erste Kapitel, das als **Aktuell** markiert ist; wenn es keines gibt, das erste, das nicht **Abgeschlossen** ist; ein als aktuell markierter Handlungsbogen, der noch keine Kapitel hat, steht für sich allein. Das Modell erhält diesen Handlungsbogen und dieses Kapitel mit ihren Beschreibungen und Notizen sowie Titel und Beschreibung (nicht die Notiz) des darauffolgenden Kapitels, mit dem Hinweis, dass die Geschichte dort noch nicht ankommen darf. Das Fenster beginnt mit dem, was du in *Anweisungen* im Panel des neuen Durchgangs eingegeben hast, als Vorgabe; **Use as Instructions** übernimmt den Entwurf in dieses Panel und öffnet es. Ohne aktuelles Kapitel weist die Schaltfläche darauf hin.

Dieselben Daten sind eine Quelle für die [Side Query](side-query.md), siehe [unten](#the-outline-as-a-source-for-other-extensions).

<a id="finishing-an-arc"></a>

### Einen Handlungsbogen abschließen

Wenn du einen Handlungsbogen als **Abgeschlossen** markierst, werden auch alle seine Kapitel als **Abgeschlossen** markiert. Wenn du einen Handlungsbogen auf einen anderen Status setzt, bleiben seine Kapitel unverändert.

Die Gliederung wird mit dem Buch gespeichert, sobald du sie änderst, und ist daher in dessen Backups enthalten.

<a id="the-outline-as-a-source-for-other-extensions"></a>

## Die Gliederung als Quelle für andere Erweiterungen

Die Gliederung wird anderen Erweiterungen als Datenquelle über das Buch angeboten: In der [Side Query](side-query.md) aktivierst du im Plug-Popover **Arc outline**, um die Handlungsbögen, ihre Status, Beschreibungen und Kapitel mit deinen Fragen mitzusenden. Es gibt zwei Versionen: **Arc outline** ist die knappe (nur Beschreibungen), **Arc outline (with notes)** fügt die Notiz jedes Handlungsbogens und Kapitels unter dessen Beschreibung hinzu, und dort stehen die Details generierter Handlungsbögen und Kapitel. Deine privaten Notizen werden nur gesendet, wenn du die zweite aktivierst. Eine dritte Quelle, **Arc outline: current chapter**, sendet nur den Handlungsbogen und das Kapitel, bei denen die Geschichte steht (siehe [Die Anweisungen für das aktuelle Kapitel entwerfen](#drafting-the-instructions-for-the-current-chapter)).
<a id="generating-an-arc"></a>

## Einen Handlungsbogen generieren

Die Zauberstab-Schaltfläche neben **Neuen Handlungsbogen hinzufügen** öffnet ein Menü mit drei Einträgen: **Einen Handlungsbogen generieren** bittet das Modell, einen neuen Handlungsbogen zu schreiben, **Aus der Geschichte importieren** fasst zusammen, was du bereits geschrieben hast, siehe [unten](#importing-an-arc-from-the-story), und **Die Handlung entwickeln** ist ein Gespräch mit dem Modell darüber, wohin die Geschichte führt, siehe [unten](#developing-the-plot-in-a-conversation).

![Das Menü des Zauberstabs](../../images/plugin-arcoutline-menu.png)

Der Dialog **Einen Handlungsbogen generieren** hat zwei Hälften.

Links:

| | |
|---|---|
| Prompt | Die Anweisungen für das Modell, mit drei Variablen: `{{backgroundLore}}` (die Einträge des Lorebooks des Buches und seiner Unter-Lorebooks), `{{existingArcs}}` (deine Handlungsbögen und Kapitel mit ihren Status und Beschreibungen, aber ohne deine privaten Notizen) und `{{specification}}`. Er beginnt als der Prompt aus *Einstellungen → Extension Settings → Arc Outline* (der Standard-Prompt, wenn du ihn nicht geändert hast); was du hier bearbeitest, gilt nur für diese Generierung. |
| Specification | Was du von dem Handlungsbogen erwartest: das Thema, die Figuren, wohin er führen soll. Kann leer sein. |
| Tools | Nur wenn eine Suite von [Tools für das Modell](tools.md) installiert ist (Namen, Orte): welche Suiten und welche ihrer Kategorien das Modell verwenden darf, statt Dinge zu erfinden, genau wie im [Lore Generator](lore-generator.md). |
| Model, Protocols | Beginnen mit dem Modell und dem Protokoll des Buches (deinen Standardwerten aus den *Einstellungen*, wenn das Buch keine hat). Ändere sie, um für diese eine Generierung ein anderes Modell zu verwenden; die Auswahl wird nicht gespeichert. |
| Generieren | Startet das Modell. Solange es läuft, ist die Schaltfläche ein rotes **Stopp**, und alles andere im Dialog ist deaktiviert. |

Rechts siehst du das **Reasoning** des Modells, während es geschrieben wird, und, sobald die Antwort beginnt, den **Handlungsbogen**, den es vorschlägt – einen Namen, eine knappe Beschreibung und eine längere Notiz –, dargestellt wie ein Handlungsbogen der Gliederung (die Notiz unter seiner Beschreibung) und wachsend, während die Antwort eintrifft. Die Beschreibung ist das, was die Gliederung anzeigt, daher wird das Modell gebeten, sie auf ein paar Sätze zu beschränken und die Details in die Notiz zu schreiben, die später in der **Notiz** des gespeicherten Handlungsbogens landet.
Wenn das Modell fertig ist, wird seine Antwort geprüft; ist sie kein gültiger Handlungsbogen (zum Beispiel fehlt die Notiz), teilt der Dialog dies mit, und der Handlungsbogen kann nicht gespeichert werden.

![Einen Handlungsbogen generieren](../../images/plugin-arcoutline-generate-arc.png)

**Als Handlungsbogen speichern** fügt den Handlungsbogen am Ende der Gliederung hinzu. Um es noch einmal zu versuchen, drücke erneut auf **Generieren**, mit dem gleichen oder einem geänderten Prompt oder einer geänderten Specification; die vorherige Antwort wird ersetzt.

<a id="importing-an-arc-from-the-story"></a>

## Einen Handlungsbogen aus der Geschichte importieren

**Aus der Geschichte importieren** im Menü des Zauberstabs bittet das Modell, einen Teil deiner Geschichte zu lesen und als einen Handlungsbogen mit seinen Kapiteln aufzuschreiben, sodass du ein bereits geschriebenes Buch in die Gliederung übernehmen kannst. Das Modell liest immer den [aktiven Zweig](../books/branches-and-story-tree.md) des Buches, so wie er ist, wenn du den Dialog öffnest. Der Dialog gleicht dem für Handlungsbögen, mit diesen Optionen links:

| | |
|---|---|
| From message, To message | Der Bereich der Geschichte, der gesendet wird. Die Nachrichten des Zweigs, die Text enthalten, sind ab 1 nummeriert; zunächst ist der gesamte Zweig ausgewählt. Unter jedem Feld siehst du den Anfang der Nachricht, auf die es zeigt. |
| Number of chapters (optional) | Wähle eine Zahl, um genau so viele Kapitel zu erhalten (eine Antwort mit einer anderen Anzahl wird abgelehnt); lass das Feld leer, damit das Modell die Geschichte dort einteilt, wo sie sich natürlich gliedert. |
| Link the chapters to the parts of the story | Zunächst aktiviert. Die Nachrichten werden innerhalb des gesendeten Bereichs ab 1 nummeriert, und das Modell gibt an, in welcher Nachricht jedes Kapitel beginnt; das Kapitel wird mit diesem Teil der Geschichte [verknüpft](#linking-to-the-story) (nummeriert im gesamten Zweig, sodass es unabhängig vom Bereich stimmt), und der Handlungsbogen mit dem Teil, in dem sein erstes Kapitel beginnt. Nennt eine Antwort eine Nachricht, die nicht gesendet wurde, bleibt das Kapitel unverknüpft. |
| State of the imported arc and its chapters | Zunächst **Abgeschlossen**, weil die Geschichte geschrieben ist; wähle **Aktuell** oder **Geplant**, wenn du es brauchst. |
| Token counter | Wie viele Nachrichten der Bereich umfasst und wie viele Tokens sie ungefähr haben, sowie die ungefähre Tokenzahl des gesamten Prompts (Anweisungen, Lore, Gliederung und Geschichte) neben dem, was das Modell verarbeiten kann. Er wird zu einer Warnung, wenn der Prompt nicht passt; wähle dann weniger Nachrichten. Er folgt dem Bereich, der Anzahl der Kapitel, dem Prompt und dem Modell. |
| Prompt | Die Anweisungen für das Modell, mit den Variablen `{{backgroundLore}}`, `{{existingArcs}}`, `{{story}}` (die Nachrichten des Bereichs) und `{{numberOfChapters}}`. Er beginnt als der **Prompt für den Import der Geschichte** aus *Einstellungen → Extension Settings → Arc Outline*. |

![Einen Handlungsbogen aus der Geschichte importieren](../../images/plugin-arcoutline-import.png)

Hier gibt es keine Tools, denn die Namen stehen in der Geschichte. Rechts siehst du das Reasoning, dann den Handlungsbogen und seine Kapitel, so wie das Modell sie schreibt. **Als Handlungsbogen speichern** fügt den Handlungsbogen mit seinen Kapiteln am Ende der Gliederung hinzu; jedes davon behält das Reasoning und die Antwort des Modells und hat seine eigene Roboter-Schaltfläche. Eine lange Geschichte importierst du am besten in mehreren Schritten, ein Handlungsbogen pro Bereich.
<a id="developing-the-plot-in-a-conversation"></a>

## Die Handlung in einem Gespräch entwickeln

**Die Handlung entwickeln** im Menü des Zauberstabs öffnet einen Chat mit dem Modell über die Handlung. Durch das Gespräch ändert sich nichts im Buch: Das Modell sieht, was du ihm zu senden wählst, antwortet, und wenn ihr euch auf etwas geeinigt habt, gibst du es mit einem Klick an den Handlungsbogen-Generator weiter.

Links wählst du, was das Modell sieht und wie es dir hilft (die Auswahl wird für das nächste Mal gespeichert), rechts ist der Chat:

![Der Handlungsassistent: links die Optionen, rechts das Gespräch](../../images/plugin-arcoutline-wizard.png)

| | |
|---|---|
| Modell, Protokolle | Beginnen mit dem Modell und den Protokollen des Buches. Eine Änderung gilt nur für dieses Gespräch. |
| Wie das Modell hilft | **Freies Gespräch** (du führst), **Richtungen erkunden** (mehrere unterschiedliche Wege, wie die Geschichte weitergehen kann), **Probleme finden** (nie aufgelöste Handlungsfäden, Versprechen, die niemand hält, Widersprüche zum Lore-Wissen, Tempo) oder **Eine Idee ausbauen** (deine Idee, ausgebaut zu einer Prämisse, Wendepunkten, einem Ende und Kapiteln, die nach deinen Handlungsbögen passen). |
| Lorebook senden | Die Einträge des Lorebooks des Buches und seiner Unter-Lorebooks. |
| Gliederung senden | **Nicht gesendet**, **Nur Beschreibungen** oder **Mit den Notizen** (auch deine privaten Notizen). |
| Notizen senden | Nur wenn [Story Notes](story-notes.md) installiert ist: **Nicht gesendet**, **Titel und erste Zeilen** (die Voreinstellung) oder **Volltext** deiner Notizen, ohne die Seiten, die du vor Assistenten verborgen hast. |
| Zusammenfassungen der Geschichte senden | Die Zusammenfassungen ersetzen die Geschichte bis zur neuesten von ihnen, so wie es eine Generierung sendet. |
| Die neuesten Teile der Geschichte senden | Die Teile nach der neuesten Zusammenfassung (alle, wenn Zusammenfassungen aus sind), und zwar die neuesten, die in **Tokens der Geschichte** passen. Jeder Teil wird dem Modell unter seiner Nummer in der Gliederung der Geschichte gezeigt. |
| Tokens der Geschichte | Die höchste Zahl an Tokens für Teile der Geschichte. Leer: ein Drittel dessen, was das Modell aufnimmt. |
| Prompt | Die Anweisungen für das Modell, mit den Variablen `{{backgroundLore}}`, `{{outline}}`, `{{notes}}`, `{{summaries}}`, `{{story}}` und `{{mode}}`. Die Änderung wird gespeichert. |

Unter den Optionen steht eine Zeile, die angibt, wie viele Zusammenfassungen und Teile der Geschichte das Modell bekommt und wie viele Tokens die Anfrage von dem belegt, was das Modell aufnimmt. Sie wird zu einer Warnung, wenn es nicht passt; sende weniger oder [fasse den Chat zusammen](#chats-branches-and-summaries). Das Buch wird für jede Nachricht neu gelesen, sodass eine Änderung an der Gliederung oder an der Geschichte schon in der nächsten Antwort berücksichtigt wird.

Rechts ist der Chat. Tippe eine Nachricht und drücke **Senden** (während das Modell schreibt, heißt die Schaltfläche **Stopp**; was bereits angekommen ist, bleibt erhalten). Jede Nachricht hat Schaltflächen: kopieren, **von hier verzweigen**, löschen und bei einer Antwort des Modells außerdem einen Zauberstab, **Aus dieser Nachricht einen Handlungsbogen generieren**, der den Handlungsbogen-Generator mit der Nachricht als Vorgabe öffnet. Bitte das Modell zuerst, das, was ihr entschieden habt, als Vorgabe zusammenzufassen, wenn die Diskussion lang war.

<a id="letting-the-model-change-the-book"></a>

### Das Modell das Buch ändern lassen

Unter den Optionen steht **Was das Modell tun darf**. Ist keine davon angehakt, ist der Chat nur ein Gespräch. Hake eine Gruppe an, und das Modell bekommt Werkzeuge dafür und kann sie benutzen,
wenn du darum bittest oder zustimmst; ihm ist aufgetragen, nachzusehen, bevor es etwas hinzufügt, lieber zu ergänzen als zu ersetzen und zu sagen, was es getan hat:

| Gruppe | Das Modell kann |
|---|---|
| **Planer** | die Szenen des [Planers](../books/story-editor.md#the-planner-tab) auflisten, hinzufügen, ändern, verschieben, löschen und als erledigt markieren. |
| **Lorebook** | das Lore-Wissen durchsuchen und lesen, Einträge erstellen und bestehende ändern (nicht löschen). |
| **Gliederung** | die Gliederung lesen, Handlungsbögen und Kapitel hinzufügen, ändern und verschieben (nicht löschen). |
| **Notizen** (wenn [Story Notes](story-notes.md) installiert ist) | deine Notizen durchsuchen und lesen und ihren Links folgen, eine Seite hinzufügen oder zu einer etwas ergänzen, wenn du es bittest, etwas festzuhalten, und Text in einer Seite ändern (keine Seite löschen). Seiten, die du vor Assistenten verborgen hast, sind nicht erreichbar. |
| **Figuren** (wenn der [Character Tracker](character-tracker.md) installiert ist) | die Figuren des Buches und ihre Beziehungen lesen, Figuren und Beziehungen hinzufügen, sie ändern (Name, Tagline, Notiz, Farbe) und löschen. Nur vor dem Löschen wird gefragt, vor einer Änderung nicht: Du siehst sie im Chat und im Tab „Figuren“. Das Modell darf eine Figur mit ihrer Nummer in der Liste nennen; die Rückfrage und der Chat zeigen dazu den Namen der Figur. |
| **Generatoren** | die Handlungsbogen- und Kapitelgeneratoren aufrufen und, wenn der [Lore Generator](lore-generator.md) installiert ist, einen Lore-Eintrag generieren. Sie liefern einen Entwurf und speichern nichts, es sei denn, dem Modell wird es gesagt; es zeigt dir den Entwurf und speichert ihn, wenn du zustimmst. |
| **Tools** (Schaltfläche, wenn eine [Tool-Suite](tools.md) installiert ist) | die Namenswerkzeuge (Namen, Orte), wie in den Generatoren, damit es dir echte Namen vorschlagen kann. |

- **Vor dem Ändern oder Löschen etwas fragen** (standardmäßig an): Das Ändern des Textes von Bestehendem (ein Lore-Eintrag, eine Szene, ein Handlungsbogen) und das Löschen werden dir zuerst gezeigt, mit
  dem, was das Modell übergeben will, und das Modell wartet auf **Erlauben** oder **Ablehnen**. Das Hinzufügen einer Szene, eines Eintrags oder eines Handlungsbogens wird nicht erfragt: Du siehst es im Chat und im Planer,
  im Lorebook oder in der Gliederung und kannst es löschen.
- Jedes Werkzeug, das das Modell aufgerufen hat, ist unter seiner Antwort aufgelistet (eine Zeile mit dem Namen und einer Markierung: ✓ hat funktioniert, ✗ ist fehlgeschlagen; öffne sie, um zu sehen, was übergeben wurde und was zurückkam).
  Die nächsten Nachrichten tragen die Aufrufe des Modells und deren Ergebnisse mit (ein langes Ergebnis wird gekürzt), damit es weiß, was es schon getan hat, und nicht denselben Eintrag noch einmal anlegt; sie zählen auf das Token-Limit des Chats.
- Was die Werkzeuge kosten: Ihre Beschreibungen sind Teil jeder Anfrage, ein Modell mit knappem Kontext hat also weniger Platz. Nur Modelle, die Funktionen aufrufen können, funktionieren damit; der Dialog weist darauf hin, wenn ein Modell
  das nicht kann.

![Das Modell hat dem Planer zwei Szenen hinzugefügt; seine Aufrufe sind unter der Antwort aufgelistet](../../images/plugin-arcoutline-wizard-tools.png)

<a id="chats-branches-and-summaries"></a>

### Chats, Zweige und Zusammenfassungen

Ein Buch hat beliebig viele Chats; wähle einen in der Liste über den Nachrichten, **+** startet einen neuen, der Stift benennt ihn um (bis dahin trägt er den Namen deiner ersten Nachricht) und der Papierkorb löscht ihn. Sie werden mit dem Buch gespeichert.

- **Zweig** kopiert den Chat so, wie er ist, in einen neuen Chat; die Zweig-Schaltfläche an einer Nachricht kopiert ihn bis einschließlich dieser Nachricht, um das Gespräch von dort aus in eine andere Richtung zu lenken. Die Kopie hat danach nichts mehr mit dem Original zu tun.
- **Den Chat zusammenfassen** fragt zuerst, was die Zusammenfassung behalten oder hervorheben soll (optional, zum Beispiel „behalte die Wendung mit dem Verräter und das Ende, das wir verworfen haben“; leer: das Modell entscheidet), bittet dann das Modell um eine Zusammenfassung des Chats (was ihr entschieden habt, was ihr verworfen habt, was noch offen ist, die Namen, die festgelegt wurden) und fügt sie als Nachricht hinzu. Von da an bekommt das Modell diese Zusammenfassung und die Nachrichten danach, **nicht** die Nachrichten darüber, die abgeblendet auf dem Bildschirm bleiben. Nutze es, wenn der Chat für das Modell zu lang geworden ist oder um mit einem sauberen Stand neu zu beginnen, ohne die Entscheidungen zu verlieren. Fasse später erneut zusammen, und die neue Zusammenfassung deckt die alte ab. Verzweige zuerst, wenn du den ganzen Chat für das Modell behalten willst.

![Die Frage, was die Zusammenfassung behalten soll](../../images/plugin-arcoutline-wizard-summarize.png)

![Der Chat nach der Zusammenfassung: Die Nachrichten darüber bleiben abgeblendet auf dem Bildschirm](../../images/plugin-arcoutline-wizard-summary.png)
<a id="generating-chapters"></a>

## Kapitel generieren

Der Zauberstab-Button an einem Handlungsbogen bittet das Modell, diesen Handlungsbogen in Kapitel zu unterteilen. Der Dialog ähnelt dem für Handlungsbögen, mit diesen Auswahlmöglichkeiten auf der linken Seite:

| | |
|---|---|
| Was das Modell von der Geschichte weiß | **Die gesamte bisherige Geschichte**: die Handlungsbögen bis zu diesem, mit allen ihren Kapiteln. **Nur Zusammenfassungen der Handlungsbögen**: dieselben Handlungsbögen ohne Kapitel. **Zusammenfassungen der Handlungsbögen und abgeschlossene Kapitel**: dieselben Handlungsbögen, aber nur mit den Kapiteln, die du als *Abgeschlossen* markiert hast. Handlungsbögen nach diesem werden nie gesendet. |
| Was du dir von den Kapiteln allgemein wünschst | Tempo, Ton, was geschehen muss. Kann leer bleiben. |
| Number of chapters | Schreibe sie in Worten ("etwa acht") oder wähle eine genaue Zahl. Eine Zahl fügt für jedes Kapitel ein Textfeld hinzu, in dem du angeben kannst, was es enthalten soll; alle sind optional. Wenn du eines der beiden verwendest, wird das andere geleert. Bei einer genauen Zahl wird eine Antwort mit einer anderen Anzahl von Kapiteln abgelehnt. |
| Prompt | Die Anweisungen für das Modell, mit den Variablen `{{backgroundLore}}`, `{{outline}}`, `{{numberOfChapters}}`, `{{generalSpecification}}` und `{{chapterSpecification}}`. Es beginnt als der **Prompt zur Generierung von Kapiteln** unter *Settings → Extension Settings → Arc Outline*. |

Auf der rechten Seite siehst du die Überlegungen des Modells, dann den Handlungsbogen mit den Kapiteln, die er bereits hat, und die neuen Kapitel, während das Modell sie schreibt. **Als Kapitel speichern** fügt sie am Ende des Handlungsbogens hinzu, jedes mit einer knappen Beschreibung und den Details in seiner Notiz (wie bei Handlungsbögen). Jedes neue Kapitel behält die Überlegungen und die Antwort des Modells und hat einen eigenen Roboter-Button.

![Die Kapitel eines Handlungsbogens generieren](../../images/plugin-arcoutline-generate-chapters.png)

Ein vom Modell geschriebener Handlungsbogen oder ein Kapitel behält seine **Überlegungen** (Reasoning) und die **Antwort**, aus der er hervorgegangen ist. Der Roboter-Button daran öffnet sie in einem kleinen Popover, aus dem Weg.

![Was das Modell für einen Handlungsbogen geschrieben hat](../../images/plugin-arcoutline-generated.png)

<a id="commands"></a>

## Befehle

Die Gliederung und ihre Generatoren sind auch [Befehle](../commands/index.md), für die Kommandozeile und für [Agenten](../agents.md). Sie arbeiten mit dem Buch, das geöffnet ist (bei einem Agenten: mit seiner Arbeitskopie), und ein geöffneter Tab „Arcs“ zeigt die Änderung sofort an. Handlungsbögen und Kapitel werden über ihre **Nummer** angegeben, so wie die Gliederung sie anzeigt: Der erste Handlungsbogen ist `1`, das erste Kapitel eines Handlungsbogens ist `1` (die Nummern ändern sich, wenn davor etwas hinzugefügt, entfernt oder verschoben wird). Ein Befehl, der einen Handlungsbogen oder ein Kapitel ändert, übernimmt nur die Felder, die du ihm gibst; ein leerer Text leert eine Beschreibung oder eine Notiz.

| Command | What it does |
|---|---|
| `/get-arc-outline [arc [notes]]` | Die Handlungsbögen mit ihren Kapiteln, Zuständen und Beschreibungen als JSON. Die privaten Notizen nur mit `notes` `true`; `arc` liefert nur diesen einen Handlungsbogen. Nur lesend. |
| `/add-arc title [description [note [state [position]]]]` | Fügt einen Handlungsbogen hinzu, am Ende oder bei `position`. |
| `/update-arc arc [title [description [note [state]]]]` | Ändert einen Handlungsbogen. `state` ist `PLANNED`, `CURRENT` oder `FINISHED` (einen Handlungsbogen abzuschließen schließt seine Kapitel ab). |
| `/move-arc arc position` | Verschiebt einen Handlungsbogen an die Stelle `position` (1 ist die erste). |
| `/delete-arc arc` | Löscht einen Handlungsbogen mit seinen Kapiteln, nach einer Bestätigung. |
| `/add-outline-chapter arc title [description [note [state [position]]]]` | Fügt einem Handlungsbogen ein Kapitel hinzu. |
| `/update-outline-chapter arc chapter [title [description [note [state]]]]` | Ändert ein Kapitel. |
| `/move-outline-chapter arc chapter position [to_arc]` | Verschiebt ein Kapitel innerhalb seines Handlungsbogens oder in den Handlungsbogen `to_arc`. |
| `/delete-outline-chapter arc chapter` | Löscht ein Kapitel, nach einer Bestätigung. |
| `/generate-arc [specification [save]]` | Bittet das Modell um einen neuen Handlungsbogen, wie *Einen Handlungsbogen generieren* es tut. |
| `/generate-outline-chapters arc [specification [count [context [save]]]]` | Bittet das Modell um die Kapitel eines Handlungsbogens, wie der Zauberstab am Handlungsbogen es tut. `count` ist eine genaue Anzahl von Kapiteln, `context` ist `EVERYTHING` (der Standard), `ARCS_ONLY` oder `ARCS_AND_FINISHED`, entsprechend der Auswahl *Was das Modell von der Geschichte weiß*. |
| `/import-arc-from-story [from [to [count [state [save [mapParts]]]]]]` | Bittet das Modell, die Nachrichten `from` bis `to` des aktiven Zweigs (nummeriert unter den Nachrichten mit Text, wie bei *Aus der Geschichte importieren*) als Handlungsbogen mit Kapiteln zusammenzufassen. `state` (Standard `FINISHED`) ist der Zustand des gespeicherten Handlungsbogens und seiner Kapitel. Mit `mapParts` `true` wird jedes Kapitel mit der Nachricht verknüpft, in der es beginnt (sein *Verknüpfter Abschnitt*, wie es das Kontrollkästchen *Map parts* des Dialogs tut), und die Antwort enthält den Abschnitt jedes Kapitels. |

Die drei generierenden Befehle verwenden dieselben Prompts wie die Dialoge (deine *Extension Settings → Arc Outline* oder die Standardwerte), das Modell und das Protokoll des Buches (dein Standardmodell, wenn das Buch keines hat) und keine Werkzeuge: Wer Namen braucht, erhält sie mit den Befehlen des [Namensgenerators](name-generator.md) oder des [Namensanbieters](name-provider.md) und schreibt sie in die Spezifikation. Wie die Dialoge speichern sie nur auf Anfrage: Mit `save` `false` (der Standard) geben sie den Handlungsbogen oder die Kapitel als JSON zurück und speichern nichts, mit `save` `true` fügen sie sie der Gliederung hinzu (einen Handlungsbogen am Ende, Kapitel am Ende des Handlungsbogens), und die Antwort enthält ihre Nummern. Eine Geschichte, die für das Modell zu lang ist, wird von `/import-arc-from-story` abgelehnt: Wähle weniger Nachrichten. Die generierenden Befehle brauchen eine Weile und enden, wenn der Lauf angehalten wird.

Hinzufügen und Ändern ist nicht destruktiv; nur die beiden `delete`-Befehle sind es, bei denen ein Agent so eingestellt werden kann, dass er dich vorher fragt.
