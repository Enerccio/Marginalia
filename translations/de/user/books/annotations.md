---
label: Anmerkungen
order: 95
---

# Anmerkungen

Eine **Anmerkung** ist eine Notiz für dich zu einer Textstelle in einem Abschnitt: *schwache Szene*, *Zeitablauf stimmt nicht*, *nochmal ansehen*. Sie funktioniert wie
ein Kommentar in einem Textverarbeitungsprogramm: Der Text der Geschichte bleibt sauber, die Textstelle wird nur markiert, und die Notiz steht daneben. Notizen können auch von einem Modell oder von einer [Erweiterung](../extensions/index.md) stammen, die die Geschichte prüft.

Eine Anmerkung ist **für die Autorin oder den Autor** gedacht. Sie wird nicht an das Modell gesendet, außer du legst das für diese Notiz fest, siehe
[Eine Notiz an das Modell geben](#giving-a-note-to-the-model).

<a id="what-an-annotation-is"></a>

## Was eine Anmerkung ist

| | |
|---|---|
| **Textstelle** | Die Wörter, um die es in der Notiz geht, oder der **ganze Abschnitt**. |
| **Notiz** | Was du dir merken möchtest. |
| **Typ** | Ein optionales Wort deiner Wahl (*Kontinuität*, *Stil*, *Tempo* ...). |
| **Quelle** | Wer sie geschrieben hat: du, ein Modell (*KI*), ein *Agent* oder eine *Erweiterung*. Die Markierung im Text hat für jede Quelle eine andere Farbe. |
| **Status** | *Offen*, *Erledigt*, *Verworfen* oder *Verwaist*. Nur offene Notizen werden im Text markiert. |

Ein Abschnitt kann beliebig viele Anmerkungen haben, auch zu sich überlappenden Textstellen.

<a id="making-an-annotation"></a>

## Eine Anmerkung erstellen

**Zu einer Textstelle.** Markiere die Wörter im Text des Abschnitts (sie dürfen formatiert sein, die Auswahl muss nicht
exakt sein), klicke dann mit der **rechten Maustaste** darauf (auf dem Smartphone: lange drücken) und wähle **Auswahl kommentieren**, oder drücke die zugehörige [Taste](story-editor.md#keyboard-shortcuts) (`a`). Das Fenster zeigt die Textstelle; schreibe die Notiz, optional einen Typ und ob das Modell die Notiz erhält, und klicke auf **Speichern**. Das Menü (☰) des Abschnitts hat keinen solchen Eintrag: Beim Öffnen verschwindet die Auswahl. Das Rechtsklickmenü enthält **Auswahl kommentieren**, [**Auswahl überarbeiten**](story-editor.md#redrafting-only-a-passage) und **Kopieren** und ersetzt
das Menü des Browsers auf dem Text eines Abschnitts, daher gibt es dort auch **Kopieren**. Solange der Abschnitt bearbeitet wird, wird die Auswahl im
Editor verwendet: Die Bearbeitung wird zuerst gespeichert.

**Zum ganzen Abschnitt.** Wähle **Abschnitt kommentieren** im Menü des Abschnitts.

**Mit einem Modell.** Wähle **Mit KI kommentieren**, siehe [unten](#letting-a-model-annotate).

**Über die Kommandozeile** (und für Erweiterungen): [`/create-annotation`](../commands/index.md#annotations).

![Das Rechtsklickmenü im Text eines Abschnitts](../../images/story-text-menu.png)

![Das Fenster für eine neue Anmerkung](../../images/annotation-dialog.png)

<a id="reading-the-annotations"></a>

## Die Anmerkungen lesen

Eine Textstelle mit einer offenen Notiz ist mit einer **Wellenlinie** unterstrichen, deren Farbe zeigt, wer die Notiz geschrieben hat (blau du, orange ein
Modell, grün ein Agent, rot eine Erweiterung). Eine Notiz innerhalb einer anderen wird tiefer unterstrichen, sodass beide zu sehen sind.

![Die Notiz zu einer unterstrichenen Textstelle, an der Markierung geöffnet](../../images/annotation-popover.png)

- **Klicke auf den unterstrichenen Text**, um die Notizen zu sehen, die diese Stelle betreffen (alle, wenn sich Textstellen überlappen). Sie öffnen sich
  neben dem Text; auf dem Smartphone tippst du auf die Textstelle.
- Eine **Sprechblase mit einer Zahl** in der Kopfzeile eines Abschnitts zählt die Notizen des Abschnitts, die **Zu prüfen** sind. Klicke darauf, um
  sie alle zu sehen, auch die zum ganzen Abschnitt und die, die ihre Textstelle verloren haben.
- Am **Rand** (im Zahnradmenü der Geschichte, **Anmerkungen am Rand**; nur am Desktop, und es wird für dich gespeichert) stehen die Notizen jedes Abschnitts in einer Spalte
  links neben seinem Text, in der Reihenfolge ihrer Textstellen, statt im Popover. Die Notiz unter dem Mauszeiger und ihre unterstrichene Textstelle leuchten gemeinsam auf, und ein Klick auf
  eine Textstelle bringt ihre Notiz ins Bild. Es sind dieselben Notizen (erledigen, bearbeiten ...); erledigte und verworfene Notizen werden dort nicht angezeigt, da sie nicht unterstrichen sind.
- Der Tab **Anmerkungen** listet die Notizen des ganzen Buchs auf, nach Abschnitt gruppiert in der Reihenfolge der Geschichte, mit einem Filter
  (*Zu prüfen*, *Abgeschlossen*, *Alle*). **In der Geschichte anzeigen** (oder die Nummer des Abschnitts) bringt dich zum Abschnitt.

![Die Notizen am Rand eines Abschnitts](../../images/annotations-margin.png)

![Der Tab Anmerkungen](../../images/annotations-tab.png)

Jede Notiz zeigt, wer sie geschrieben hat, ihren Typ, ihren Status, die Textstelle, die Notiz selbst und diese Aktionen:

| | |
|---|---|
| ✓ **Erledigen** | Das Problem ist behoben. Die Notiz verschwindet aus dem Text und bleibt in der Liste. |
| ✗ **Verwerfen** | Die Notiz ist es nicht wert, bearbeitet zu werden. Gleiches Verhalten. |
| ↶ **Wieder öffnen** | Holt eine abgeschlossene Notiz zurück. |
| ✎ **Bearbeiten** | Ändert die Notiz und den Typ. |
| 🗑 **Löschen** | Löscht die Notiz; sie lässt sich aus dem [Papierkorb](../trash.md) wiederherstellen. |
| **Mit dem Abschnitt an das Modell geben** | Siehe unten. |
| **An die Auswahl anheften** | Für eine Notiz ohne Textstelle: Markiere Text im Abschnitt und klicke dann darauf. |

<a id="annotations-follow-the-text"></a>

## Anmerkungen folgen dem Text

Du musst beim Bearbeiten nicht darauf achten, wo eine Notiz steht. Marginalia hält die Textstelle jeder Notiz bei den Wörtern, um die es
ging:

- Text, der **vor** der Textstelle hinzugefügt oder entfernt wird, verschiebt sie;
- eine Bearbeitung **innerhalb** der Textstelle macht sie länger oder kürzer;
- Wörter, die du **direkt am Anfang oder Ende** der Textstelle tippst, liegen außerhalb davon;
- wenn du einen Tippfehler in einer Textstelle aus einem einzigen Wort korrigierst, bleibt die Notiz an diesem Wort.

Wird die Textstelle **gelöscht** oder so umgeschrieben, dass sie nicht mehr gefunden werden kann, wird die Notiz **Verwaist**. Sie bleibt erhalten: Hefte
sie an eine andere Textstelle (**An die Auswahl anheften**), verwirf sie oder lösche sie. Wenn du die Wörter zurückholst (Rückgängig), findet die Notiz
ihre Textstelle wieder.

Wird ein Abschnitt **neu generiert**, ist der Text neu, und die Notizen finden ihre Textstellen anhand der Wörter, die sie zitiert haben, wieder;
die, deren Wörter verschwunden sind, werden verwaist. Wenn zwei Abschnitte [zusammengeführt](story-editor.md#merging-a-part-into-the-previous-one) werden, wandern die Notizen des späteren in
den zusammengeführten Abschnitt. Eine **Verzweigung** eines Abschnitts kopiert seine Notizen. Notizen sind Teil von [Backups](backups.md), von Kopien eines Buchs und
von Exporten eines Backups.
<a id="letting-a-model-annotate"></a>

## Ein Modell Anmerkungen machen lassen

**Mit KI kommentieren** im Menü eines Abschnitts bittet ein Modell, ihn zu prüfen. Du gibst an, worauf geachtet werden soll (*Kontinuitätsfehler markieren*,
*schwache Dialoge*, *widerspricht dem Lore*; leer verwendet, was das Buch, sein Ordner oder deine Einstellungen
[einmal festgelegt haben](prompts.md#annotate-prompt), sonst die Aufgabe des Prompts), wählst das Modell und klickst auf **Kommentieren**.

Das Modell liest den Abschnitt so wie die [Überarbeitung](story-editor.md#redrafting-a-part): den Abschnitt, die Geschichte davor (ältere
Geschichte als [Zusammenfassungen](summaries.md)), so viel von der Geschichte danach, wie hineinpasst, den Lore und den Stil des Buchs sowie die
Anmerkungen, die der Abschnitt schon hat, damit es sie nicht wiederholt. Es nennt nie Positionen: Es **zitiert** die Stelle, und Marginalia
sucht das Zitat im Text. Ein Zitat, das nicht gefunden wird, geht nicht verloren: Die Anmerkung wird als Anmerkung zum ganzen Abschnitt vorgeschlagen
und mit *im Text nicht gefunden* gekennzeichnet.

**Dem Buch wird nichts hinzugefügt, bis du zustimmst.** Die Anmerkungen, die das Modell vorschlägt, werden jeweils mit einem Kontrollkästchen aufgelistet (alle
angehakt); entferne den Haken bei denen, die du nicht möchtest, und wähle **Die ausgewählten Anmerkungen hinzufügen**.

Das Fenster blockiert die Geschichte am Computer nicht und kann, während das Modell arbeitet, in die Ecke der Seite eingeklappt werden, siehe
[Neben dem Fenster arbeiten](story-editor.md#working-beside-the-redraft-and-annotation-windows).

| Option | |
|---|---|
| **Modell** | Das Modell, das prüft. Leer ist das **Standardmodell für Anmerkungen** aus deinen [Einstellungen](../account.md#general-settings), sonst das Modell des Buchs. Prüfen ist Analyse, daher ist dies oft nicht das Modell, das die Prosa schreibt. |
| **Antwortformat** | *Automatisch* (strukturiert, wenn das Modell in JSON antworten kann), *Strukturiert (JSON)*, *Textblöcke* (für Modelle, die sich nicht an ein Format halten) oder *Freie Kritik, dann Extraktion* (das Modell schreibt eine freie Rezension, ein zweites Modell, meist ein günstigeres, macht daraus Anmerkungen: Wähle es unter **Model that extracts the notes**). |

![Die Anmerkungen, die ein Modell für einen Abschnitt vorschlägt](../../images/annotate-ai-proposals.png)

**Ein Bereich von Abschnitten (Stapel).** **Mit KI kommentieren** im Menü eines Abschnitts prüft nur diesen Abschnitt. Um mehrere zu prüfen, öffne das
Einstellungsmenü (⚙) der Geschichte und wähle **Einen Bereich von Abschnitten mit KI kommentieren** (auch auf dem Smartphone). Es ist dasselbe Fenster mit
**Ab Abschnitt** und **Bis Abschnitt** zur Auswahl (beide sind erforderlich, **Kommentieren** wartet darauf; es spielt keine Rolle, welcher
der frühere ist; nur Abschnitte mit Text werden aufgelistet). **Kommentieren** prüft dann die Abschnitte des Bereichs nacheinander, mit denselben Anweisungen, demselben Antwortformat
und demselben Modell, jeden gelesen mit der Geschichte um ihn herum wie einen einzelnen Abschnitt. Die Vorschläge werden unter der Nummer
ihres Abschnitts aufgelistet, alle angehakt, und **Die ausgewählten Anmerkungen hinzufügen** fügt jede ihrem eigenen Abschnitt hinzu. **Stopp** beendet den laufenden Abschnitt
und startet keine weiteren; was bis dahin gefunden wurde, bleibt in der Liste. Ein Abschnitt, dessen Antwort nicht gelesen werden kann oder der
nicht in den Kontext des Modells passt, wird übersprungen (das Fenster sagt, welcher) und der Durchlauf geht weiter; ein Ausfall des Modells beendet den Durchlauf.
Jeder Abschnitt ist eine Anfrage an das Modell, ein langer Bereich kostet also entsprechend viele Anfragen (und Tokens).

![Einen Bereich von Abschnitten kommentieren: Die Vorschläge werden unter der Nummer ihres Abschnitts aufgelistet](../../images/annotate-ai-batch.png)

**Fakten aus Erweiterungen.** Eine [Erweiterung](../extensions/index.md), die mehr über die Geschichte weiß, als ihr Text sagt, kann dies dem
Prüfer mitgeben, der dann die Stellen, die ihr widersprechen, als Kontinuitätsfehler markiert. Der [Knowledge Tracker](../extensions/knowledge-tracker.md#annotating-with-what-the-characters-know)
tut das: Er teilt dem Modell mit, was jede verfolgte Figur des Abschnitts zu Beginn des Abschnitts wusste, sodass eine Figur, die einen Namen benutzt, den sie nie
gehört hat, angemerkt wird. Die Fakten stehen im integrierten [Annotate-Prompt](prompts.md#annotate-prompt) (ein eigener Prompt muss
`{%{{{facts}}}%}` verwenden); ohne eine solche Erweiterung bleibt der Prompt, wie er war.

Wenn eine Antwort nicht gelesen werden kann, teilt Marginalia dem Modell mit, was falsch ist, und fragt erneut, so oft wie die
**Wiederholungen** der KI angeben (2, sofern du es nicht geändert hast, siehe [Modelle](../inference-providers.md)); kann sie dann immer noch nicht gelesen werden, wird die
Antwort des Modells angezeigt, damit die Arbeit nicht verloren geht. Der Prompt ist der [Annotate-Prompt](prompts.md#annotate-prompt).

<a id="annotating-every-new-part-automatically"></a>

### Jeden neuen Abschnitt automatisch kommentieren

Das Einstellungsmenü (⚙) der Geschichte enthält **Automatische Anmerkungen** (auch auf dem Smartphone; ein Häkchen zeigt, dass es aktiviert ist). Damit
prüft das Buch jeden Abschnitt direkt nach dem Generieren und überarbeitet ihn auf Wunsch. Die Einstellungen werden mit dem Buch gespeichert:

| Option | |
|---|---|
| **Modell**, **Protokoll** | Das Modell, das prüft. Leer ist das Modell des Buchs (nicht das **Standardmodell für Anmerkungen** deiner Einstellungen, mit dem das Fenster beginnt, das du selbst öffnest). |
| **Worauf geachtet werden soll** | Die Anweisungen, wie bei **Mit KI kommentieren**. Leer verwendet, was das Buch erbt (siehe [Annotate-Prompt](prompts.md#annotate-prompt)), sonst die Aufgabe des Prompts; wenn du es leer lässt, zeigt das Feld danach den Text, der verwendet wurde. |
| **Jeden generierten Abschnitt automatisch kommentieren** | Schaltet es ein. Nachdem ein Abschnitt generiert wurde (ein neuer Abschnitt, ein Swipe oder eine Neugenerierung; nicht einer, der gestoppt wurde oder fehlgeschlagen ist), prüft das Modell ihn **sofort**, ohne Fenster: Das [Panel der Durchläufe](story-editor.md#the-panel-of-the-runs) zeigt es als einen Schritt dessen, [was auf den Abschnitt folgt](story-editor.md#what-follows-a-generated-part). |
| **Add the annotations without asking** | Wenn das Modell fertig ist, werden die gefundenen Anmerkungen hinzugefügt. Ohne diese Option öffnet sich das Anmerkungsfenster mit den Vorschlägen (auf der Seite, auf der du generiert hast; über **Prüfen** im Panel auf jeder Seite) und wartet darauf, dass du sie auswählst, so als hättest du es selbst gestartet. |
| **Danach den Abschnitt überarbeiten, um die Anmerkungen zu berücksichtigen** | Nur zusammen mit der obigen Option. Nachdem Anmerkungen hinzugefügt wurden, [überarbeitet](story-editor.md#redrafting-a-part) das Modell den Abschnitt, mit den offenen Anmerkungen des Abschnitts und ohne eigene Anweisungen. Es schreibt mit dem Modell des Buchs und verändert keine Zusammenfassungen: Der Abschnitt ist neu, keine Zusammenfassung beschreibt ihn. Ein Modell, das nichts gefunden hat, hat nichts zu überarbeiten. |
| **Apply the redraft without asking** | Nur zusammen mit der Überarbeitung. Wenn das Modell fertig ist, ersetzt die Überarbeitung den Text des Abschnitts, und die Anmerkungen, die sie berücksichtigt hat, werden als erledigt markiert. Ohne diese Option, oder wenn du den Abschnitt geändert hast, während das Modell schrieb, öffnet sich das Überarbeitungsfenster mit dem Ergebnis und wartet auf dich. |

Das Überarbeitungsfenster, das auf dich wartet, hat zwei Tabs: **Überarbeiteter Text** (der Text, seine Begründung und die Unterschiede zum Abschnitt) und **Originaltext mit Anmerkungen** (der Abschnitt, wie er war, mit den Stellen der offenen Anmerkungen markiert wie in der Geschichte, und den Anmerkungen darunter; klicke auf eine Markierung, um zu ihrer Anmerkung zu springen, oder zeige auf eines von beiden, um beide hervorzuheben). Sieh dir das Original an, um zu erkennen, was das Modell berücksichtigen sollte, ändere den Text oder wende ihn an.

![Die Einstellungen der automatischen Anmerkungen](../../images/annotate-auto.png)

**Das Schließen eines Fensters, das auf dich wartet, oder Stopp im Panel beendet, was auf den Abschnitt folgt.** Es wird nichts mehr hinzugefügt oder angewendet, und
die späteren Schritte (eine Übersetzung, das Audio) werden nicht ausgeführt; die Meldung des Panels nennt sie, sodass du sie von Hand ausführen kannst. Was bereits
hinzugefügt oder angewendet wurde, bleibt. Während die Überarbeitung läuft, kann kein neuer Abschnitt generiert werden (er würde vom alten Text aus fortfahren); während die Anmerkungen
erstellt werden, ist das möglich.

Jeder generierte Abschnitt kostet mindestens eine weitere Anfrage an das Modell (zwei mit der Überarbeitung). Wenn du mit einem lokalen Server generierst, der nur einen Prompt in seinem Cache behält,
ersetzt die Prüfung darin die Geschichte, und die nächste Generierung muss die Geschichte erneut lesen: Wähle ein anderes **Modell** für die Prüfung oder
einen zweiten Server.
<a id="watching-for-phrases"></a>

## Auf Phrasen achten

Eine **Phrasen-Beobachtungsliste** nennt die Wörter, die du nicht in deiner Prosa haben möchtest: Klischees (*ein Schauer lief ihr über den Rücken*, *Wandteppich*), die Marotten eines Modells oder einen Namen, den du aufgegeben hast. Ein Abschnitt wird **ohne Modell** darauf geprüft, und jede Stelle, an der eine Phrase gefunden wird, wird zu einer Anmerkung an dieser Passage (ihre Quelle ist *Phrasen-Beobachtungsliste*, und der passende Eintrag wird mit genannt). Von da an ist sie eine Notiz wie jede andere: Lass die [Überarbeitung](#redrafting-to-address-the-notes) sich darum kümmern, oder **Verwerfen** einen Treffer, der in Ordnung ist (zum Beispiel im Dialog).

![Die Phrasen-Beobachtungsliste eines Buchs](../../images/phrase-watch-dialog.png)

Die Phrasen sind in der Ausgabe des Modells nicht verboten. Ein Verbot würde eine Phrase erst stoppen, nachdem sie begonnen hat, und das Modell zum nächstliegenden Synonym drängen; mit einer Notiz am fertigen Text lässt sich die Passage als Ganzes neu schreiben.

**Wo die Listen sind.** In deinen Einstellungen gibt es einen Tab **Phrasen-Beobachtungsliste** mit deiner Liste, die jedes Buch verwendet; ein [Ordner](folders.md#folder-settings) fügt eine Liste für die Bücher darin und in den darunterliegenden Ordnern hinzu, und ein Buch seine eigene, unter **Phrasen-Beobachtungsliste** im Einstellungsmenü (⚙) der Geschichte. Die Listen addieren sich. Ein Eintrag mit derselben Phrase wie ein geerbter ersetzt diesen (etwa um ihm eine andere Vorlage zu geben), und ein mit **Hier aus** markierter nimmt ihn für diesen Ordner oder dieses Buch heraus; die geerbten Phrasen stehen unter deinen eigenen, jeweils mit **Hier ausschalten**.

**Wie eine Phrase gefunden wird.** Ohne Rücksicht auf Groß- und Kleinschreibung und nur als ganze Wörter (*Wandteppich* wird in *Wandteppiche* nicht gefunden); jedes Leerzeichen und jeder Zeilenumbruch passt auf jedes andere, und gerade und geschwungene Anführungszeichen und Apostrophe passen zueinander. Aktiviere **Regulärer Ausdruck**, um stattdessen einen [regulären Ausdruck](../regular-expressions.md) zu schreiben, ebenfalls ohne Rücksicht auf Groß- und Kleinschreibung. Ein Ausdruck, der nicht verwendet werden kann, wird beim Speichern abgelehnt. In einem Abschnitt werden höchstens 100 Notizen angelegt.

**Anmerkungsvorlagen.** Was eine Notiz sagt, ist eine **Anmerkungsvorlage** deiner Einstellungen (im selben Tab): ein Name, die **Notiz**, in der `{%{{{match}}}%}` die gefundenen Wörter und `{%{{{phrase}}}%}` der Eintrag der Liste ist, ein **Typ** (die Farbe der Markierung) und **Mit dem Abschnitt an das Modell geben** (siehe [Eine Notiz an das Modell geben](#giving-a-note-to-the-model)). Jeder Eintrag einer Liste wählt eine aus; ein Eintrag ohne Vorlage erhält eine eingebaute Notiz (*Beobachtete Phrase: „…"*), ohne Typ und nicht an das Modell gegeben.

**Wann die Abschnitte geprüft werden.** Unter **Phrasen-Beobachtungsliste** des Buchs:

| Option | |
|---|---|
| **Beobachtete Phrasen in jedem erzeugten Teil annotieren** | Nachdem ein Abschnitt erzeugt wurde, wird er direkt nach der [automatischen Annotation](#annotating-every-new-part-automatically) geprüft (ein Schritt dessen, [was auf den Abschnitt folgt](story-editor.md#what-follows-a-generated-part), ob die automatische Annotation an ist oder nicht). Wenn das Buch auch automatisch überarbeitet (**Add the annotations without asking** und **Then redraft the part…** der automatischen Annotation), kümmert sich die Überarbeitung auch um diese Notizen; eine ohne Nachfrage angewendete Überarbeitung wird erneut geprüft, und wenn sie eine Phrase wieder eingeschrieben hat, wird sie erneut überarbeitet, höchstens dreimal (die Treffer der letzten bleiben als Notizen für dich stehen). Auch die Abschnitte, die ein [Agent](../agents.md) schreibt, werden geprüft. |
| **Speichern und Geschichte durchsuchen** | Speichert die Liste und prüft jetzt die Abschnitte des aktiven Zweigs, für ein bereits geschriebenes Buch: alle oder die von **Ab Abschnitt** bis **Bis Abschnitt** (die Nummern der Abschnitte im Zweig). Der Befehl `/scan-phrases [from to]` macht dasselbe. |

Eine Stelle, die schon eine Notiz der Liste für dieselbe Phrase hat, bekommt keine zweite, auch nicht, wenn du sie verworfen hast, sodass die Geschichte nach einer Änderung erneut durchsucht werden kann. Eine erledigte Notiz zählt nicht: Steht die Phrase noch da (eine Überarbeitung hat sie wieder eingeschrieben), bekommt sie eine neue Notiz. Die Anmerkungsvorlagen gehören zu deinen Einstellungen: Ein Buch, das mit dem exportiert wird, was es erbt, nimmt die Phrasen mit, und auf einer anderen Installation ist ihre Notiz die eingebaute.

<a id="giving-a-note-to-the-model"></a>

## Eine Notiz an das Modell geben

Aktiviere **Mit dem Abschnitt an das Modell geben** bei einer Notiz, und sie wird auch zu einer Notiz an das Modell: Die Notizen der Abschnitte, die im Prompt sind, gehen als `{%{{{annotations}}}%}` in die Master-Vorlage ein (die eingebaute Vorlage hat einen Block *Author's notes on the story*; eine eigene Vorlage muss die Variable verwenden). Nur **offene** Notizen mit diesem Häkchen werden weitergegeben, und nur für die Abschnitte, die in den Prompt passen. Nutze es für das, was das Modell beim Weiterschreiben im Kopf behalten soll (*diese Figur versteckt den Brief*), nicht für Bearbeitungshinweise.

<a id="redrafting-to-address-the-notes"></a>

## Überarbeiten, um die Notizen zu berücksichtigen

Hat ein Abschnitt offene Notizen, gibt es im Fenster der [Überarbeitung](story-editor.md#redrafting-a-part) ein Kontrollkästchen **Deal with the open annotations of the part**. Ist es aktiviert, erhält das Modell die Notizen (die Passage und die Notiz) zusammen mit deinen Anweisungen und schreibt den Abschnitt so um, dass sie berücksichtigt werden; wenn du die Überarbeitung **Anwenden**, werden diese Notizen als erledigt markiert. In der [Überarbeitung einer Auswahl](story-editor.md#redrafting-only-a-passage) werden nur die Notizen weitergegeben, deren Passage sich mit der Auswahl überschneidet.

<a id="commands"></a>

## Befehle

[`/list-annotations`](../commands/index.md#annotations), `/get-annotation`, `/create-annotation`, `/update-annotation`, `/resolve-annotation`, `/reattach-annotation` und `/delete-annotation` arbeiten von der Befehlszeile aus mit den Notizen. Erweiterungen können dieselben Befehle verwenden. [`/generate-annotation <part>`](../commands/index.md#annotations) ist **Mit KI kommentieren** als Befehl: Das Modell prüft den Abschnitt mit dem Modell des Buchs (ein Agent verwendet sein eigenes Modell, wenn *Das Buch mit dem Modell des Agenten schreiben* aktiviert ist; `profile` wählt ein anderes Modellprofil des Agenten), mit den Anweisungen, dem Antwortformat und dem Prompt des Buchs, und jede Notiz, die es findet, wird sofort hinzugefügt, da niemand da ist, der sie auswählt. Es ist eine einzige Anfrage an das Modell, sie läuft also allein und kostet Tokens.

<a id="annotations-and-agents"></a>

## Anmerkungen und Agenten

Ein [Agent](../agents.md) liest und schreibt Anmerkungen mit denselben Befehlen: Er kann ein ganzes Buch annotieren (*Kontinuität*, *Stil* ...), Notizen erledigen, mit denen er sich befasst hat, sie bearbeiten oder löschen. Er arbeitet an einer Kopie des Buchs, sodass nichts deine Notizen erreicht, bis du [das Ergebnis prüfst](../agents.md#reviewing-the-result):

- Eine Notiz, die der Agent angelegt hat, ist eine Zeile **Annotation - Added**, eine, die er erledigt, verworfen oder umgeschrieben hat, ist **Geändert** (mit Notiz, Typ, Status und *an das Modell geben* als Feldern, jedes mit einem eigenen Kästchen **Diese Änderung übernehmen**), eine, die er gelöscht hat, ist **Gelöscht**. Die Notizen eines Abschnitts, den der Agent gelöscht hat, verschwinden mit dem Abschnitt und haben keine Zeilen.
- Die Zeile nennt, in welchem Abschnitt die Notiz steht (`3: ` und den Anfang der Notiz); **In der Kopie anzeigen** öffnet den Abschnitt in der Kopie des Agenten. Eine Notiz an einem Abschnitt, den der Agent geschrieben hat, braucht diesen Abschnitt: Wenn du die Notiz ankreuzt, wird auch der Abschnitt angekreuzt.
- **Nur Anmerkungen** über der Liste kreuzt allein die Notizen an. Die Passage einer übernommenen Notiz ist dieselbe, wenn der Text des Abschnitts derselbe ist; wenn du den neuen Text des Abschnitts vom Agenten übernimmst oder dein eigener Text abweicht, findet die Notiz ihre Wörter im Text deines Buchs wieder und wird, wenn sie das nicht kann, zu einer Notiz über den ganzen Abschnitt.
- Eine Notiz, die du geschrieben hast, während der Agent pausiert war, kommt in seine Kopie, wenn er fortfährt (und eine Notiz, die du erledigt hast, ist dort erledigt), sodass er davon weiß; eine Notiz, die du und der Agent beide geändert haben, ist ein Konflikt wie jeder andere.
