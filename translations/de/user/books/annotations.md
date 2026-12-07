---
label: Anmerkungen
order: 95
---

# Anmerkungen

Eine **Anmerkung** ist eine Notiz für dich zu einer Textstelle in einem Teil: *schwache Szene*, *Zeitablauf stimmt nicht*, *nochmal ansehen*. Sie funktioniert wie ein Kommentar in einer Textverarbeitung: Der Text der Geschichte bleibt sauber, die Stelle wird nur markiert, und die Notiz steht daneben. Notizen können auch von einem Modell oder von einer [Erweiterung](../extensions/index.md) stammen, die die Geschichte prüft.

Eine Anmerkung ist **für den Autor** bestimmt. Sie wird nicht an das Modell geschickt, es sei denn, du legst das für die jeweilige Notiz fest, siehe [Eine Notiz an das Modell geben](#giving-a-note-to-the-model).

<a id="what-an-annotation-is"></a>

## Was eine Anmerkung ist

| | |
|---|---|
| **Textstelle** | Die Wörter, um die es in der Notiz geht, oder der **ganze Teil**. |
| **Notiz** | Was du dir merken möchtest. |
| **Typ** | Ein optionales Wort, das du selbst wählst (*Kontinuität*, *Stil*, *Tempo*...). |
| **Quelle** | Wer sie geschrieben hat: du, ein Modell (*AI*), ein *agent* oder eine *extension*. Die Markierung im Text hat für jede Quelle eine andere Farbe. |
| **Status** | *Open*, *Resolved*, *Dismissed* oder *Orphaned*. Nur offene Notizen werden im Text markiert. |

Ein Teil kann beliebig viele Anmerkungen haben, auch auf sich überschneidenden Textstellen.

<a id="making-an-annotation"></a>

## Eine Anmerkung erstellen

**Zu einer Textstelle.** Markiere die Wörter im Text des Teils (sie dürfen formatiert sein, und die Auswahl muss nicht exakt sein), mache dann einen **Rechtsklick** darauf (auf dem Telefon: lange drücken) und wähle **Annotate selection**, oder drücke die zugehörige [Taste](story-editor.md#keyboard-shortcuts) (`a`). Das Fenster zeigt die Textstelle; schreibe die Notiz, gib optional einen Typ an, lege fest, ob das Modell die Notiz bekommt, und klicke auf **Save**. Das Menü (☰) des Teils hat keinen solchen Eintrag: Wenn du es öffnest, geht die Auswahl verloren. Das Rechtsklick-Menü enthält **Annotate selection**, [**Redraft selection**](story-editor.md#redrafting-only-a-passage) und **Copy**. Es ersetzt beim Text eines Teils das Menü des Browsers, deshalb gibt es dort auch **Copy**. Während der Teil bearbeitet wird, gilt die Auswahl im Editor: Die Bearbeitung wird zuerst gespeichert.

**Zum ganzen Teil.** Wähle **Annotate part** im Menü des Teils.

**Mit einem Modell.** Wähle **Annotate with AI**, siehe [unten](#letting-a-model-annotate).

**Von der Kommandozeile aus** (und für Erweiterungen): [`/create-annotation`](../commands/index.md#annotations).

![Das Rechtsklick-Menü im Text eines Teils](../../images/story-text-menu.png)

![Das Fenster für eine neue Anmerkung](../../images/annotation-dialog.png)

<a id="reading-the-annotations"></a>

## Die Anmerkungen lesen

Eine Textstelle mit einer offenen Notiz ist mit einer **Wellenlinie** unterstrichen, deren Farbe zeigt, wer die Notiz geschrieben hat (blau du, orange ein Modell, grün ein Agent, rot eine Erweiterung). Eine Notiz innerhalb einer anderen wird tiefer unterstrichen, sodass beide sichtbar sind.

![Die Notiz zu einer unterstrichenen Textstelle, direkt an der Markierung geöffnet](../../images/annotation-popover.png)

- **Klicke auf den unterstrichenen Text**, um die Notizen zu sehen, die diese Stelle abdecken (alle, wo sich Textstellen überschneiden). Sie öffnen sich neben dem Text; auf dem Telefon tippst du auf die Textstelle.
- Eine **Sprechblase mit einer Zahl** in der Kopfzeile eines Teils zählt die Notizen des Teils, die du dir ansehen solltest. Klicke darauf, um alle zu sehen, auch die zum ganzen Teil und die, die ihre Textstelle verloren haben.
- Am **Rand** (Zahnradmenü der Geschichte, **Annotations in the margin**; nur am Desktop, und die Einstellung wird für dich gespeichert) stehen die Notizen jedes Teils in einer Spalte links vom Text, in der Reihenfolge ihrer Textstellen, statt im Popover. Die Notiz unter dem Mauszeiger und ihre unterstrichene Textstelle werden gemeinsam hervorgehoben, und ein Klick auf eine Textstelle holt ihre Notiz ins Blickfeld. Es sind dieselben Notizen (erledigen, bearbeiten...); erledigte und verworfene Notizen werden dort nicht angezeigt, so wie sie auch nicht unterstrichen sind.
- Der Tab **Annotations** listet die Notizen des ganzen Buchs auf, nach Teilen gruppiert in der Reihenfolge der Geschichte, mit einem Filter (*Need a look*, *Closed*, *All*). **Show in story** (oder die Nummer des Teils) bringt dich zum Teil.

![Die Notizen am Rand eines Teils](../../images/annotations-margin.png)

![Der Tab Annotations](../../images/annotations-tab.png)

Jede Notiz zeigt, wer sie geschrieben hat, ihren Typ, ihren Status, die Textstelle, die Notiz selbst und diese Aktionen:

| | |
|---|---|
| ✓ **Resolve** | Das Problem ist erledigt. Die Notiz verschwindet aus dem Text und bleibt in der Liste. |
| ✗ **Dismiss** | Es lohnt sich nicht, sich mit der Notiz zu befassen. Ansonsten wie oben. |
| ↶ **Reopen** | Holt eine geschlossene Notiz zurück. |
| ✎ **Edit** | Ändert die Notiz und den Typ. |
| 🗑 **Delete** | Löscht die Notiz; sie lässt sich aus dem [Papierkorb](../trash.md) wiederherstellen. |
| **Give to the model with the part** | Siehe unten. |
| **Attach to selection** | Für eine Notiz ohne Textstelle: Markiere Text im Teil und klicke dann darauf. |

<a id="annotations-follow-the-text"></a>

## Anmerkungen folgen dem Text

Beim Bearbeiten musst du dich nicht darum kümmern, wo eine Notiz sitzt. Marginalia hält die Textstelle jeder Notiz bei den Wörtern, um die es ging:

- Text, der **vor** der Textstelle eingefügt oder gelöscht wird, verschiebt sie;
- eine Änderung **innerhalb** der Textstelle macht sie länger oder kürzer;
- Wörter, die du **direkt am Anfang oder Ende** der Textstelle tippst, liegen außerhalb davon;
- wenn du einen Tippfehler in einer Textstelle aus nur einem Wort korrigierst, bleibt die Notiz bei diesem Wort.

Wird die Textstelle **gelöscht** oder so umgeschrieben, dass sie nicht mehr gefunden werden kann, erhält die Notiz den Status **Orphaned** (verwaist). Sie bleibt erhalten: Hänge sie an eine andere Textstelle (**Attach to selection**), verwirf sie oder lösche sie. Wenn du die Wörter zurückholst (Rückgängig), findet die Notiz ihre Textstelle wieder.

Wird ein Teil **neu generiert**, ist der Text neu, deshalb suchen die Notizen ihre Textstellen anhand der zitierten Wörter wieder; Notizen, deren Wörter verschwunden sind, verwaisen. Werden zwei Teile [zusammengeführt](story-editor.md#merging-a-part-into-the-previous-one), wandern die Notizen des späteren Teils in den zusammengeführten Teil. Ein **Zweig** eines Teils kopiert dessen Notizen. Notizen sind in [Backups](backups.md), in Kopien eines Buchs und in Exporten eines Backups enthalten.
<a id="letting-a-model-annotate"></a>

## Ein Modell Anmerkungen machen lassen

**Annotate with AI** im Menü eines Teils bittet ein Modell, den Teil zu prüfen. Du sagst, worauf es achten soll (*markiere Anschlussfehler*, *schwache Dialoge*, *widerspricht der Lore*; ein leeres Feld verwendet, was das Buch, sein Ordner oder deine Einstellungen [einmal festlegen](prompts.md#annotate-prompt), sonst die Aufgabe des Prompts), wählst das Modell und klickst auf **Annotate**.

Das Modell liest den Teil so wie bei der [Überarbeitung](story-editor.md#redrafting-a-part): den Teil selbst, die Geschichte davor (ältere Abschnitte als [Zusammenfassungen](summaries.md)), so viel von der Geschichte danach, wie hineinpasst, die Lore und den Stil des Buches sowie die Anmerkungen, die der Teil bereits hat, damit es sie nicht wiederholt. Es gibt nie Positionen an: Es **zitiert** die Stelle, und Marginalia sucht das Zitat im Text. Wird ein Zitat nicht gefunden, geht nichts verloren: Die Anmerkung wird als Anmerkung zum ganzen Teil vorgeschlagen und mit *not found in the text* gekennzeichnet.

**Nichts wird dem Buch hinzugefügt, bevor du es annimmst.** Die Anmerkungen, die das Modell vorschlägt, werden jeweils mit einem Kontrollkästchen aufgelistet (alle angehakt); entferne den Haken bei denen, die du nicht willst, und wähle **Add the selected annotations**.

Am Computer blockiert das Fenster die Geschichte nicht, und du kannst es in eine Ecke der Seite einklappen, während das Modell arbeitet, siehe [Neben dem Fenster arbeiten](story-editor.md#working-beside-the-redraft-and-annotation-windows).

| Option | |
|---|---|
| **Model** | Das Modell, das prüft. Ein leeres Feld bedeutet das **Default model for annotating** aus deinen [Einstellungen](../account.md#general-settings), sonst das Modell des Buches. Prüfen ist Analyse, daher ist das oft nicht das Modell, das die Prosa schreibt. |
| **Answer format** | *Automatic* (strukturiert, wenn das Modell in JSON antworten kann), *Structured (JSON)*, *Text blocks* (für Modelle, die sich nicht an ein Format halten) oder *Free critique, then extraction* (das Modell schreibt eine freie Kritik, ein zweites Modell, meist ein günstigeres, macht daraus Anmerkungen: Wähle es unter **Model that extracts the notes**). |

![Die Anmerkungen, die ein Modell für einen Teil vorschlägt](../../images/annotate-ai-proposals.png)

**Ein Bereich von Teilen (Stapelverarbeitung).** **Annotate with AI** im Menü eines Teils prüft nur diesen Teil. Um mehrere zu prüfen, öffne das Einstellungsmenü (⚙) der Geschichte und wähle **Annotate a range of parts with AI** (auch auf dem Telefon). Es ist dasselbe Fenster, in dem du zusätzlich **From part** und **To part** wählst (beide sind erforderlich, **Annotate** wartet darauf; welcher der frühere ist, spielt keine Rolle; nur Teile mit Text werden aufgelistet). **Annotate** prüft dann die Teile des Bereichs nacheinander, mit denselben Anweisungen, demselben Antwortformat und demselben Modell, und jeder wird wie ein einzelner Teil mit der Geschichte um ihn herum gelesen. Die Vorschläge werden unter der Nummer ihres Teils aufgelistet, alle angehakt, und **Add the selected annotations** fügt jeden seinem eigenen Teil hinzu. **Stop** bricht den laufenden Teil ab und beginnt keine weiteren; was bis dahin gefunden wurde, bleibt in der Liste. Ein Teil, dessen Antwort nicht gelesen werden kann oder der nicht in den Kontext des Modells passt, wird übersprungen (das Fenster sagt, welcher), und der Durchlauf geht weiter; ein Fehler des Modells beendet den Durchlauf. Jeder Teil ist eine Anfrage an das Modell, ein langer Bereich kostet also entsprechend viele Anfragen (und Tokens).

![Anmerkungen für einen Bereich von Teilen: Die Vorschläge sind unter der Nummer ihres Teils aufgelistet](../../images/annotate-ai-batch.png)

**Fakten aus Erweiterungen.** Eine [Erweiterung](../extensions/index.md), die mehr über die Geschichte weiß, als ihr Text sagt, kann dieses Wissen an den Prüfer weitergeben, der dann Stellen, die ihm widersprechen, als Anschlussfehler markiert. Der [Knowledge Tracker](../extensions/knowledge-tracker.md#annotating-with-what-the-characters-know) tut das: Er teilt dem Modell mit, was jede verfolgte Figur des Teils zu dessen Beginn wusste, sodass angemerkt wird, wenn eine Figur einen Namen verwendet, den sie nie gehört hat. Die Fakten stehen im eingebauten [Prompt für Anmerkungen](prompts.md#annotate-prompt) (ein eigener Prompt muss `{%{{{facts}}}%}` verwenden); ohne eine solche Erweiterung bleibt der Prompt unverändert.

Wenn eine Antwort nicht gelesen werden kann, sagt Marginalia dem Modell, was daran nicht stimmt, und fragt erneut, so oft, wie unter **Retries** der KI angegeben ist (2, sofern du es nicht geändert hast, siehe [Modelle](../inference-providers.md)); kann sie dann immer noch nicht gelesen werden, wird die Antwort des Modells angezeigt, damit die Arbeit nicht verloren geht. Der Prompt ist der [Prompt für Anmerkungen](prompts.md#annotate-prompt).

<a id="annotating-every-new-part-automatically"></a>

### Jeden neuen Teil automatisch mit Anmerkungen versehen

Das Einstellungsmenü (⚙) der Geschichte enthält **Automatic annotation** (auch auf dem Telefon; ein Häkchen zeigt, dass es eingeschaltet ist). Damit prüft das Buch jeden Teil direkt nach seiner Generierung und überarbeitet ihn auf Wunsch. Die Einstellungen werden mit dem Buch gespeichert:

| Option | |
|---|---|
| **Model**, **Protocol** | Das Modell, das prüft. Ein leeres Feld bedeutet das Modell des Buches (nicht das **Default model for annotating** deiner Einstellungen, mit dem das Fenster startet, das du selbst öffnest). |
| **What to look for** | Die Anweisungen, wie bei **Annotate with AI**. Ein leeres Feld verwendet, was das Buch erbt (siehe [Prompt für Anmerkungen](prompts.md#annotate-prompt)), sonst die Aufgabe des Prompts; wenn du mit leerem Feld startest, zeigt das Feld anschließend den Text, der verwendet wurde. |
| **Annotate every generated part automatically** | Schaltet die Funktion ein. Nachdem ein Teil generiert wurde (ein neuer Teil, ein Swipe oder eine Neugenerierung; nicht einer, der abgebrochen wurde oder fehlgeschlagen ist), prüft das Modell ihn **sofort**, ohne Fenster: Das [Panel der Durchläufe](story-editor.md#the-panel-of-the-runs) zeigt dies als einen Schritt dessen, [was auf den Teil folgt](story-editor.md#what-follows-a-generated-part). |
| **Add the annotations without asking** | Wenn das Modell fertig ist, werden die gefundenen Anmerkungen hinzugefügt. Ohne diese Option öffnet sich das Anmerkungsfenster mit den Vorschlägen (auf der Seite, auf der du generiert hast; über **Review** im Panel auf jeder Seite) und wartet darauf, dass du auswählst, wie wenn du es selbst startest. |
| **Then redraft the part to address the annotations** | Nur zusammen mit der Option darüber. Nachdem Anmerkungen hinzugefügt wurden, [überarbeitet](story-editor.md#redrafting-a-part) das Modell den Teil, mit den offenen Anmerkungen des Teils und ohne eigene Anweisungen. Es schreibt mit dem Modell des Buches und rührt die Zusammenfassungen nicht an: Der Teil ist neu, keine Zusammenfassung beschreibt ihn. Hat das Modell nichts gefunden, gibt es nichts zu überarbeiten. |
| **Apply the redraft without asking** | Nur zusammen mit der Überarbeitung. Wenn das Modell fertig ist, ersetzt die Überarbeitung den Text des Teils, und die behandelten Anmerkungen werden als erledigt markiert. Ohne diese Option, oder wenn du den Teil geändert hast, während das Modell schrieb, öffnet sich das Überarbeitungsfenster mit dem Ergebnis und wartet auf dich. |

Das Überarbeitungsfenster, das auf dich wartet, hat zwei Tabs: **Redrafted text** (der Text, seine Begründung und die Unterschiede zum Teil) und **Original text with annotations** (der Teil, wie er war, mit den wie in der Geschichte markierten Stellen der offenen Anmerkungen und den Anmerkungen darunter; klicke auf eine Markierung, um zu ihrer Anmerkung zu springen, oder zeige auf eines von beiden, um beide hervorzuheben). Sieh dir das Original an, um zu erkennen, womit sich das Modell befassen sollte, und ändere dann den Text oder übernimm ihn.

![Die Einstellungen der automatischen Anmerkungen](../../images/annotate-auto.png)

**Ein wartendes Fenster zu schließen oder Stop im Panel zu wählen beendet, was auf den Teil folgt.** Es wird nichts weiter hinzugefügt oder übernommen, und die späteren Schritte (eine Übersetzung, das Audio) werden nicht ausgeführt; die Meldung des Panels nennt sie, sodass du sie von Hand erledigen kannst. Was bereits hinzugefügt oder übernommen wurde, bleibt erhalten. Während die Überarbeitung läuft, kann kein neuer Teil generiert werden (er würde an den alten Text anschließen); während die Anmerkungen erstellt werden, ist das möglich.

Jeder generierte Teil kostet mindestens eine weitere Anfrage an das Modell (zwei mit der Überarbeitung). Wenn du mit einem lokalen Server generierst, der nur einen Prompt in seinem Cache behält, ersetzt die Prüfung darin die Geschichte, und die nächste Generierung muss die Geschichte erneut lesen: Wähle für die Prüfung ein anderes **Model** oder einen zweiten Server.
<a id="watching-for-phrases"></a>

## Auf Formulierungen achten

Eine **Liste beobachteter Formulierungen** nennt die Wörter, die du nicht im Text haben willst: Klischees (*ein Schauer lief ihr über den Rücken*, *Geflecht*), die Marotten eines Modells, einen Namen, den du verworfen hast. Ein Abschnitt wird **ohne Modell** darauf geprüft, und jede Stelle, an der eine Formulierung gefunden wird, wird zu einer Anmerkung an dieser Passage (ihre Quelle ist *Phrase watch list*, und der passende Eintrag wird mitgenannt). Von da an ist sie eine Notiz wie jede andere: Überlass sie der [Überarbeitung](#redrafting-to-address-the-notes), oder verwirf mit **Dismiss** einen Treffer, der in Ordnung ist (etwa in wörtlicher Rede).

![Die Liste beobachteter Formulierungen eines Buchs](../../images/phrase-watch-dialog.png)

Die Formulierungen werden dem Modell nicht in der Ausgabe verboten. Ein Verbot würde eine Formulierung erst stoppen, nachdem sie begonnen hat, und das Modell zum nächstliegenden Synonym drängen; eine Notiz am fertigen Text erlaubt es, die Passage als Ganzes neu zu schreiben.

**Wo die Listen sind.** Deine Einstellungen haben einen Reiter **Phrase watch list** mit deiner Liste, die jedes Buch verwendet; ein [Ordner](folders.md#folder-settings) ergänzt eine Liste für die Bücher darin und in den Ordnern darunter, und ein Buch seine eigene, unter **Phrase watch list** im Einstellungsmenü (⚙) der Geschichte. Die Listen addieren sich. Ein Eintrag mit derselben Formulierung wie ein geerbter ersetzt diesen (etwa um ihm eine andere Vorlage zu geben), und ein mit **Off here** markierter Eintrag nimmt ihn für diesen Ordner oder dieses Buch heraus; die geerbten Formulierungen sind unter deinen eigenen aufgeführt, jede mit **Switch off here**.

**Wie eine Formulierung gefunden wird.** Ohne Rücksicht auf Groß- und Kleinschreibung und nur als ganze Wörter (*Geflecht* wird nicht in *Geflechte* gefunden); jedes Leerzeichen und jeder Zeilenumbruch passt zu jedem anderen, und gerade und typografische Anführungszeichen und Apostrophe passen zueinander. Setze den Haken bei **Regular expression**, um stattdessen einen [regulären Ausdruck](../regular-expressions.md) zu schreiben, ebenfalls ohne Rücksicht auf Groß- und Kleinschreibung. Ein Ausdruck, der nicht verwendet werden kann, wird beim Speichern abgelehnt. In einem Abschnitt werden höchstens 100 Notizen angelegt.

**Anmerkungsvorlagen.** Was in einer Notiz steht, legt eine **annotation template** (Anmerkungsvorlage) in deinen Einstellungen fest (im selben Reiter): ein Name, die **Note**, in der `{%{{{match}}}%}` für die gefundenen Wörter und `{%{{{phrase}}}%}` für den Eintrag der Liste steht, ein **Type** (die Farbe der Markierung) und **Give to the model with the part** (siehe [Eine Notiz an das Modell geben](#giving-a-note-to-the-model)). Jeder Eintrag einer Liste wählt eine davon aus; ein Eintrag ohne Vorlage erhält eine eingebaute Notiz (*Watched phrase: "…"*), ohne Typ und nicht an das Modell weitergegeben.

**Wann die Abschnitte geprüft werden.** Unter **Phrase watch list** des Buchs:

| Option | |
|---|---|
| **Annotate the watched phrases in every generated part** | Nachdem ein Abschnitt erzeugt wurde, wird er direkt nach der [automatischen Anmerkung](#annotating-every-new-part-automatically) geprüft (ein Schritt dessen, [was auf den Abschnitt folgt](story-editor.md#what-follows-a-generated-part), egal ob die automatische Anmerkung eingeschaltet ist oder nicht). Wenn das Buch auch automatisch überarbeitet (**Add the annotations without asking** und **Then redraft the part…** der automatischen Anmerkung), kümmert sich die Überarbeitung auch um diese Notizen; eine ohne Rückfrage übernommene Überarbeitung wird erneut geprüft, und wenn sie eine Formulierung wieder hineingeschrieben hat, wird noch einmal überarbeitet, höchstens dreimal (die Treffer der letzten Fassung bleiben als Notizen für dich stehen). Die Abschnitte, die ein [Agent](../agents.md) schreibt, werden ebenfalls geprüft. |
| **Save and scan the story** | Speichert die Liste und prüft jetzt die Abschnitte des aktiven Zweigs, für ein Buch, das schon geschrieben ist: alle oder die von **From part** bis **To part** (die Nummern der Abschnitte im Zweig). Der Befehl `/scan-phrases [from to]` macht dasselbe. |

Eine Stelle, die bereits eine Notiz der Liste für dieselbe Formulierung hat, bekommt keine zweite, auch wenn du sie verworfen hast; so kann die Geschichte nach Änderungen erneut durchsucht werden. Eine erledigte Notiz zählt nicht: Wenn die Formulierung noch da ist (eine Überarbeitung hat sie wieder hineingeschrieben), bekommt sie eine neue Notiz. Die Anmerkungsvorlagen gehören zu deinen Einstellungen: Ein Buch, das mit allem Geerbten exportiert wird, nimmt die Formulierungen mit, und auf einer anderen Installation erhalten sie die eingebaute Notiz.

<a id="giving-a-note-to-the-model"></a>

## Eine Notiz an das Modell geben

Setze bei einer Notiz den Haken bei **Give to the model with the part**, und sie wird auch zu einer Notiz an das Modell: Die Notizen der Abschnitte, die im Prompt stehen, gelangen als `{%{{{annotations}}}%}` in die Hauptvorlage (die eingebaute Vorlage hat einen Block *Author's notes on the story*; eine eigene Vorlage muss die Variable verwenden). Weitergegeben werden nur **offene** Notizen mit diesem Haken, und nur für die Abschnitte, die in den Prompt passen. Nutze das für Dinge, die das Modell beim Weiterschreiben im Kopf behalten soll (*diese Figur versteckt den Brief*), nicht für Lektoratsbemerkungen.

<a id="redrafting-to-address-the-notes"></a>

## Überarbeiten, um die Notizen zu berücksichtigen

Wenn ein Abschnitt offene Notizen hat, gibt es im Fenster zur [Überarbeitung](story-editor.md#redrafting-a-part) ein Kontrollkästchen **Deal with the open annotations of the part**. Ist es angehakt, bekommt das Modell die Notizen (die Passage und die Notiz) zusammen mit deinen Anweisungen und schreibt den Abschnitt so um, dass sie berücksichtigt werden; wenn du die Überarbeitung mit **Apply** übernimmst, werden diese Notizen als erledigt markiert. Bei der [Überarbeitung einer Auswahl](story-editor.md#redrafting-only-a-passage) werden nur die Notizen weitergegeben, deren Passage sich mit der Auswahl überschneidet.

<a id="commands"></a>

## Befehle

[`/list-annotations`](../commands/index.md#annotations), `/get-annotation`, `/create-annotation`, `/update-annotation`,
`/resolve-annotation`, `/reattach-annotation` und `/delete-annotation` arbeiten von der Befehlszeile aus mit den Notizen.
Erweiterungen können dieselben Befehle verwenden. [`/generate-annotation <part>`](../commands/index.md#annotations) ist **Annotate with AI** als Befehl: Das Modell begutachtet den Abschnitt mit dem Modell des Buchs (ein Agent verwendet sein eigenes Modell, wenn *Write the book with the model of the agent* eingeschaltet ist; `profile` wählt ein anderes Modellprofil des Agenten), mit den Anweisungen, dem Antwortformat und dem Prompt des Buchs, und jede gefundene Notiz wird sofort hinzugefügt, da niemand da ist, der eine Auswahl trifft. Es ist eine Anfrage an das Modell, läuft also für sich allein und kostet Tokens.

<a id="annotations-and-agents"></a>

## Anmerkungen und Agenten

Ein [Agent](../agents.md) liest und schreibt Anmerkungen mit denselben Befehlen: Er kann ein ganzes Buch mit Anmerkungen versehen (*Kontinuität*, *Stil*...), Notizen, um die er sich gekümmert hat, als erledigt markieren, sie bearbeiten oder löschen. Er arbeitet an einer Kopie des Buchs, sodass nichts deine Notizen erreicht, bevor du [das Ergebnis geprüft](../agents.md#reviewing-the-result) hast:

- Eine Notiz, die der Agent angelegt hat, ist eine Zeile **Annotation - Added**; eine, die er erledigt, verworfen oder umgeschrieben hat, ist **Changed** (mit Notiz, Typ, Status und *give to the model* als Feldern, jedes mit eigenem Kästchen **Take this change**); eine, die er gelöscht hat, ist **Deleted**. Die Notizen eines Abschnitts, den der Agent gelöscht hat, verschwinden mit dem Abschnitt und haben keine Zeilen.
- Die Zeile sagt, in welchem Abschnitt die Notiz steht (`3: ` und der Anfang der Notiz); **Show in the copy** öffnet den Abschnitt in der Kopie des Agenten. Eine Notiz an einem Abschnitt, den der Agent geschrieben hat, braucht diesen Abschnitt: Wer die Notiz ankreuzt, kreuzt auch den Abschnitt an.
- **Only annotations** über der Liste kreuzt nur die Notizen an. Die Passage einer übernommenen Notiz ist dieselbe, wenn der Text des Abschnitts derselbe ist; wenn du den neuen Text des Abschnitts vom Agenten übernimmst oder dein eigener Text abweicht, sucht die Notiz ihre Wörter im Text deines Buchs erneut und wird, wenn das nicht gelingt, zu einer Notiz über den ganzen Abschnitt.
- Eine Notiz, die du geschrieben hast, während der Agent pausiert war, kommt beim Fortsetzen in seine Kopie (und eine Notiz, die du erledigt hast, ist dort erledigt), sodass er davon weiß; eine Notiz, die sowohl du als auch der Agent geändert haben, ist ein Konflikt wie jeder andere.
