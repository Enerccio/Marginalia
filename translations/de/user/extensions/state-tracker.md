---
label: Zustandstracker
order: 29
---

# Zustandstracker

Behält den aktuellen **Zustand** deiner Figuren im Blick: was sie tragen, was sie dabeihaben, die Waffe zur Hand, ihre Verletzungen,
ihre Stimmung oder alles andere, was du festlegst. Der Tracker legt den Zustand der Figuren in der Szene in den Prompt. Ein Modell vergisst
leicht, dass das Schwert vor zwei Kapiteln verloren ging oder dass der Umhang durchnässt ist. Mit dem Zustandstracker steht im Prompt für
jede verfolgte Figur in der Szene, was jetzt für sie gilt.

!!!
Du bestimmst, wer verfolgt wird und was über sie verfolgt wird. Nur die Figuren, die du im Tab hinzufügst, werden dem Modell beschrieben,
und nur solange sie zu den *anwesenden Figuren* des Abschnitts gehören, der gerade geschrieben wird. Du kannst den Zustand selbst pflegen oder ein
Modell die Geschichte lesen und die Änderungen vorschlagen lassen (siehe [Der Geschichte folgen](#following-the-story)).
!!!

<a id="categories"></a>

## Kategorien

Eine **Kategorie** ist eine Sache, die über eine Figur verfolgt werden kann. Jede Kategorie hat:

- einen **Namen**, so nennt der Prompt sie auch (*Kleidung*, *Waffe zur Hand*, *Dabei*);
- eine **Art**:
  - **Einzelner Wert**: ein kurzer Wert, wobei ein neuer Wert den alten ersetzt (die Waffe zur Hand, der Aufenthaltsort).
  - **Liste**: Einträge, die einzeln hinzugefügt und entfernt werden (was jemand dabeihat, die Verletzungen).
  - **Beschreibung**: ein Text, der als Ganzes neu geschrieben wird (die Kleidung, die Stimmung).
- eine **Anweisung für das Modell**: was in die Kategorie gehört und was nicht. Das Modell liest sie, wenn es der
  Geschichte folgt.
- **Nur, was der Text sagt**: Ist die Option an, ändert sich der Wert nur, wenn der Text es sagt; ist sie aus, auch bei offensichtlichen Folgen (nass
  nach dem Schwimmen).
- **„keine“ sagen, wenn leer**: Der Prompt sagt *keine*, wenn die Figur keinen Wert hat (eine verlorene Waffe), statt die
  Kategorie wegzulassen.

<a id="my-categories"></a>

### Meine Kategorien

Deine eigenen Kategorien findest du unter **Settings → Extension Settings → State Tracker**. Bücher kopieren ihre Kategorien von dort. Bis
du sie änderst, hast du fünf eingebaute: *Kleidung*, *Waffe zur Hand*, *Dabei*, *Verletzungen* und *Stimmung*. Füge dort Kategorien hinzu, bearbeite und
lösche sie und klicke im Einstellungsbildschirm auf **Speichern**. **Auf die eingebauten Kategorien zurücksetzen** bringt die
eingebauten fünf zurück.

<a id="the-categories-of-a-book"></a>

### Die Kategorien eines Buchs

Ein Buch behält von jeder Kategorie, die es verwendet, eine **eigene Kopie**, damit ein Backup oder ein Export des Buchs alles enthält und das Löschen
einer deiner Kategorien nie ein Buch beschädigt. Die Schaltfläche **Kategorien dieses Buchs** im Tab „State“ listet sie auf:

- **Aus meinen Kategorien hinzufügen** kopiert eine deiner Kategorien in das Buch.
- **Neue Kategorie für dieses Buch** erstellt eine Kategorie, die nur in diesem Buch existiert (die Fracht eines Schiffs, eine magische Einstimmung). Eine solche
  Kategorie ist mit *Nur in diesem Buch* markiert. **In meinen Kategorien speichern** fügt sie deinen Kategorien hinzu, sodass auch andere Bücher sie nutzen können.
- Eine Kopie, die nicht mehr mit deiner Kategorie übereinstimmt, ist mit *Weicht von deiner Kategorie ab* markiert. **Aus meinen Kategorien aktualisieren**
  übernimmt deine Version. Nichts wird ohne dein Zutun aktualisiert, weil eine geänderte Anweisung ändert, was das Modell tut.
- Das Bearbeiten einer Kategorie ändert sie nur in diesem Buch. Ihre Art lässt sich nicht ändern, solange Figuren Werte darin haben.
- Löscht du eine Kategorie aus dem Buch, werden die Werte jeder Figur darin gelöscht.

<a id="the-state-tab"></a>

## Der Tab „State“

Die linke Seitenleiste des [Story-Editors](../books/story-editor.md) erhält einen Tab **State**. Alles wird im Buch gespeichert, sobald du es
änderst.

![Der Tab „State“ mit einer verfolgten Figur](../../images/plugin-statetracker.png)

![Der Verlauf eines Werts](../../images/plugin-statetracker-history.png)

**Eine Figur verfolgen** fragt nach einem **Namen**, optional nach **Aliasen** (den anderen Namen, unter denen die Figur im Feld
*Anwesende Figuren* eines Abschnitts steht, durch Kommas getrennt) und nach den **verfolgten Kategorien**. Die Liste bietet die Kategorien des
Buchs und deine eigenen an; wählst du eine von deinen, wird sie ins Buch kopiert. Ein Pferd kann nur *Verletzungen* verfolgen, während die Heldin
alles verfolgt.

**Aus dem Figuren-Tracker importieren** (das Personen-Symbol neben **Eine Figur verfolgen**) beginnt, Figuren aus dem
[Figuren-Tracker](character-tracker.md) desselben Buchs zu verfolgen. Es listet die Figuren auf, die das Buch noch nicht verfolgt (als Name
oder Alias), mit ihren Kurzbeschreibungen, alle angehakt; hake die ab, die du auslassen willst, prüfe die **verfolgten Kategorien**, die jede
importierte Figur bekommt (die des Buchs und deine eigenen, wie oben), und klicke auf **Importieren**. Es werden nur die Namen übernommen; eine Figur kann
später mit dem Stift weitere Kategorien erhalten.

Jede verfolgte Figur hat eine Karte, zunächst geschlossen: Öffne sie mit dem Pfeil auf der Karte, um ihre Kategorien zu sehen, jeweils mit
ihrem aktuellen Wert oder ihren aktuellen Werten:

- **+** setzt den Wert einer Kategorie vom Typ „Einzelner Wert“ oder „Beschreibung“ (der aktuelle Wert geht in den Verlauf) oder fügt einer Liste einen Eintrag hinzu.
- Der Stift bearbeitet einen Wert, das Kreuz **entfernt** ihn: Er stimmt nicht mehr, deshalb geht er in den Verlauf und wird nicht an das Modell gesendet.
- Das Schloss markiert einen Wert als **gesperrt** (eine Narbe, das Familienschwert). Das [Aufräumen](#tidying-the-state) lässt gesperrte Werte in Ruhe; die
  Geschichte kann sie trotzdem ändern.
- **Verlauf** zeigt die früheren Werte der Kategorie und warum sie endeten (*ersetzt*, *entfernt* oder *aufgeräumt*) und, wenn das Modell sie
  beendet hat, den Abschnitt, in dem es das gelesen hat. **Wiederherstellen** macht einen früheren
  Wert wieder zum aktuellen (bei einer Kategorie vom Typ „Einzelner Wert“ oder „Beschreibung“ geht der aktuelle stattdessen in den Verlauf). Löschen entfernt einen
  Wert endgültig.

Der Stift der Figur bearbeitet ihren Namen, ihre Aliase und ihre Kategorien. Wenn du eine Kategorie abhakst, wird sie ausgeblendet, ihre Werte bleiben aber erhalten; hakst du sie
wieder an, kommen sie zurück. Der Papierkorb beendet das Verfolgen der Figur und löscht ihren gesamten Zustand.
<a id="following-the-story"></a>

## Der Geschichte folgen

Mit dem Bereich **Verarbeitung** oben im Tab „State“ kann ein Modell die Geschichte lesen und herausfinden, was sich verändert hat: ein Umhang, der im Fluss durchnässt wurde, eine Laterne, die an jemand anderen weitergegeben wurde, ein gezogenes Schwert, ein verlorener Brief. Es liest die Abschnitte des aktiven Zweigs der Reihe nach, ab dem **Startpunkt** (standardmäßig der Anfang des Buchs; Abschnitte davor werden nie gelesen), und merkt sich, wie weit es gekommen ist.

![Die Verarbeitungseinstellungen](../../images/plugin-statetracker-settings.png)

![Die Prüfung der vorgeschlagenen Änderungen](../../images/plugin-statetracker-review.png)

- **Jetzt verarbeiten** liest die Abschnitte, die noch nicht verarbeitet sind, **Nächsten Abschnitt verarbeiten** nur den nächsten. Bei einer langen Reihe wird zuerst gefragt, wie viele Anfragen nötig sein werden. Wenn du in der Liste der Figuren an diesen Schaltflächen vorbei nach unten scrollst, werden **Jetzt verarbeiten**, **Nächsten Abschnitt verarbeiten** und **Zustand aufräumen** auch in der Leiste am oberen Rand des Tabs angeboten.
- Das Modell erhält die verfolgten Figuren, die in den Abschnitten vorkommen, mit ihren Kategorien, der Anweisung zu jeder Kategorie und den aktuellen Werten, und antwortet mit den Änderungen. Jede Änderung braucht ein Zitat aus dem Abschnitt. Änderungen, die nicht passen (eine Kategorie, die die Figur nicht verfolgt, ein Wert, den sie schon hat, ein Zitat aus einem Abschnitt, den es nicht gibt), werden weggelassen.
- Ein Bereich zeigt den Fortschritt und das, was das Modell schreibt, während es schreibt; du kannst währenddessen weiterlesen und weiterschreiben. Ist **Vor dem Anwenden fragen** eingeschaltet (die Voreinstellung), wartet der Lauf auf dich: **Review changes** zeigt die Änderungen pro Figur, mit dem Wert, der endet, durchgestrichen und dem neuen Wert, den du korrigieren kannst, sowie dem Zitat. Entferne das Häkchen bei dem, was falsch ist, und klicke auf **Anwenden**; **Abbrechen** lässt alles, wie es war, und dieselben Abschnitte werden beim nächsten Mal erneut vorgeschlagen.
- Bei einem Wert, den das Modell gelesen hat, ist der Abschnitt zu sehen, aus dem er stammt. **Processed parts** listet die Abschnitte auf, die gelesen wurden; **Ab hier neu verarbeiten** nimmt alles zurück, was ab diesem und aus den späteren Abschnitten gelesen wurde (Werte, die du selbst geschrieben oder korrigiert hast, bleiben), und liest sie erneut. Tu das, wenn du einen früheren Abschnitt umgeschrieben hast. Ein neu generierter Abschnitt, ein Swipe oder ein anderer Zweig nehmen von selbst zurück, was aus den Abschnitten stammte, die nicht mehr da sind.

<a id="the-story-clock"></a>

### Die Geschichtsuhr

Ist **Geschichtsuhr** eingeschaltet (in den Einstellungen, standardmäßig aus), verfolgt das Modell auch die Zeit der Geschichte. In derselben Anfrage wie der Zustand meldet es für jeden Abschnitt, was dieser über die Zeit sagt: *am nächsten Morgen*, *drei Tage später*, *in jener Nacht*, *der vierzigste Tag, seit du erwacht bist*, *am zwanzigsten April*, ein vages *die Wochen verschwammen* (als ungefähr markiert) oder eine Rückblende, eine Erinnerung oder ein Traum aus der Vergangenheit, die die Uhr nicht weiterstellen und am Zustand nichts ändern. Das Modell rechnet nicht: Das Plugin zählt die Tage zusammen.

![Die Geschichtsuhr in den Verarbeitungseinstellungen](../../images/plugin-statetracker-clock.png)

![Die Zeit eines Abschnitts von Hand festlegen](../../images/plugin-statetracker-clock-dialog.png)

- **Tag 1 ist der Tag von** nennt das Ereignis, ab dem die Tage gezählt werden (*das Erwachen*): Die Zeit lautet dann *Tag 14 nach dem Erwachen, Abend*. **Tag am Startpunkt**, **Tageszeit** und **Datum am Startpunkt** geben die Zeit vor dem ersten Abschnitt an, der gelesen wird; mit einem Datum zählt die Uhr auch Daten (*20. April 1453*).
- Der Bereich Verarbeitung zeigt die aktuelle **Geschichtszeit**, und jeder verarbeitete Abschnitt zeigt die Zeit nach ihm. Ein genannter Tag oder ein genanntes Datum ersetzt eine davor liegende Schätzung. Ein Abschnitt, der nur die Tageszeit auf eine frühere verschiebt (vom Abend zu *sie erwachte im ersten Licht*), stellt die Uhr auf den nächsten Tag.
- Die Uhr-Schaltfläche eines Abschnitts (oder der Zeile mit der Geschichtszeit, beim letzten Abschnitt) **legt die Zeit von Hand fest**: ein Fixpunkt (Tag, Tageszeit, Datum), den ein erneutes Lesen des Abschnitts nicht ersetzt und von dem aus die Uhr weiterzählt. **Fixpunkt entfernen** im selben Dialog lässt die Lesart des Modells wieder gelten.
- In der Prüfung steht die Zeit an erster Stelle, unter **Geschichtszeit**, mit dem Zitat zu jedem Abschnitt; entferne das Häkchen bei dem, was falsch ist.
- Der Prompt-Block beginnt mit der Zeit (*Story time: day 14 after the awakening, evening.*), auch wenn keine verfolgte Figur in der Szene ist.
- Ein Wert merkt sich den Geschichtstag, an dem er gesetzt wurde (*Tag 4*). Das Aufräumen sieht, wie lange das her ist (*eine Tasse Tee, vor 9 Tagen gesetzt*), und entfernt, was Zeit hatte zu verblassen.
- Bei eingeschalteter Uhr wird jeder Abschnitt an das Modell geschickt, auch die ohne verfolgte Figur, denn jeder Abschnitt kann die Zeit verschieben.
- Eine erneute Verarbeitung, eine neue Generierung oder ein anderer Zweig nimmt zurück, was aus den Abschnitten gelesen wurde, die weg sind, wie beim Zustand; Fixpunkte, die du gesetzt hast, bleiben.

<a id="the-log-of-automatic-changes"></a>

### Das Protokoll automatischer Änderungen

Was ohne Prüfung angewendet wird (ein Lauf mit ausgeschaltetem **Vor dem Anwenden fragen**, das automatische Aufräumen, ein Befehl ohne `ask`), wird im Bereich Verarbeitung unter **Applied automatically** festgehalten: wer, welche Kategorie, aus welchem Abschnitt (oder *aufgeräumt*) und was sich geändert hat (*+ Laterne*, *− Seil*, *Kurzschwert → Axt*). Im Protokoll lässt sich nichts bearbeiten, aber jede Zeile hat eine Schaltfläche **Revert**. Sie wirkt, als hättest du in der Prüfung das Häkchen bei der Änderung entfernt: Der Wert, den die Änderung erzeugt hat, wird gelöscht, und der Wert, den sie beendet hat, ist wieder aktuell. Eine Zeile bleibt unberührt, wenn du den Wert seitdem von Hand geändert hast (bearbeitet, entfernt, wiederhergestellt oder gelöscht oder einer einzelnen Kategorie einen anderen Wert gegeben). Das Protokoll behält die letzten 200 Änderungen.

![Das Protokoll automatischer Änderungen](../../images/plugin-statetracker-log.png)

<a id="returning-to-an-earlier-point"></a>

### Zu einem früheren Punkt zurückkehren

Vor jedem Lauf, der Änderungen anwendet (ein Lauf des Tabs mit oder ohne Prüfung, das automatische Lesen neuer Abschnitte, die Befehle, ein Aufräumen), legt der Tracker einen **Checkpoint** an: den gesamten Zustand seiner Figuren, wie ihn der Lauf vorgefunden hat, mit der Geschichtsuhr und der Stelle, bis zu der gelesen wurde (*Anfang des Buchs* vor dem ersten Lauf). **Checkpoints** im Bereich Verarbeitung listet sie auf, die neuesten zuerst: den Abschnitt, bis zu dem der Tracker gelesen hatte, die Zeit, welche Art von Lauf danach kam und wie viele Änderungen er angewendet hat. Aufgelistet werden nur Checkpoints, deren Abschnitt auf dem aktiven Zweig liegt.

![Eine zurückgenommene Änderung](../../images/plugin-statetracker-reverted.png)

**Return to this point** in einer Zeile macht diesen Lauf und alles danach rückgängig: Die Werte der Figuren (aktuelle und vergangene), die Markierungen der Geschichtsuhr, die verarbeiteten Abschnitte und das Protokoll automatischer Änderungen entsprechen dann dem Checkpoint, und der nächste Lauf liest die Abschnitte nach dessen Abschnitt erneut, auch die des rückgängig gemachten Laufs. Was der Tracker vorher hatte, wird als Checkpoint aufbewahrt (*before a return to a checkpoint*), sodass du dorthin zurückkehren kannst. Deine Einstellungen, der Startpunkt, die Einstellungen der Uhr und die Kategorien des Buchs bleiben, wie sie jetzt sind (eine Kategorie, die du seitdem gelöscht hast, kommt zurück, wenn die Werte des Checkpoints sie verwenden). Es wird zuerst nachgefragt, denn alles, was nach dem Checkpoint gelesen wurde, wird rückgängig gemacht, auch die Änderungen, die du seitdem von Hand vorgenommen hast. Nutze es, wenn eine Reihe von Läufen schiefgegangen ist oder wenn du eine ältere Sicherung des Buchs wiederhergestellt hast und der Tracker von einem Punkt aus aufholen soll, dem du vertraust.

Der Tracker behält die letzten 20 Checkpoints eines Buchs und immer den vor dem letzten Lauf, egal wie viele Anfragen dieser Lauf gebraucht hat (ein langer Lauf legt vor jeder seiner Anfragen einen Checkpoint an): Diese Zeile lautet *the latest run starts here*, sodass sich der ganze Lauf auch dann rückgängig machen lässt, wenn seine anderen Checkpoints die älteren verdrängt haben. Sie werden bei deinen Dateien aufbewahrt (*Ressourcen*, nach Buch gruppiert), nicht im Buch, daher enthalten Buchsicherungen und Kopien sie nicht.

<a id="tidying-the-state"></a>

### Den Zustand aufräumen

Manche Zustände verblassen, ohne dass die Geschichte es sagt: eine Stimmung, nasse Kleidung, Atemlosigkeit, eine Tasse, die noch lange nach dem Essen gehalten wird. **Zustand aufräumen** im Bereich Verarbeitung fragt das Modell danach. Es liest die letzten verarbeiteten Abschnitte mit den aktuellen Werten der verfolgten Figuren, die in diesen Abschnitten vorkommen, und kann für jeden Wert:

![Die Prüfung eines Aufräumens](../../images/plugin-statetracker-tidy-review.png)

- ihn **entfernen**: Er stimmt nicht mehr oder ist es nicht mehr wert, behalten zu werden;
- ihn **aktualisieren**: Die Abschnitte zeigen, dass er sich weiterentwickelt hat (aus der Wut ist Erleichterung geworden);
- Listeneinträge **zusammenführen**, die dasselbe meinen (*Seil* und *aufgerolltes Seil*).

Werte, die es nicht erwähnt, bleiben unverändert, ebenso gesperrte Werte. Zu jeder Änderung gehört eine Begründung. Ein Wert, den das Aufräumen schreibt (eine Aktualisierung oder eine Zusammenführung), wird mit *durch das Aufräumen* und dem zuletzt gelesenen Abschnitt markiert, da die Geschichte ihn nicht ausdrücklich nennt; wenn du ihn bearbeitest, wird er zu deinem. Du prüfst ihn wie jeden anderen Lauf (oder er wird sofort angewendet, wenn **Vor dem Anwenden fragen** ausgeschaltet ist). Ein Wert, den das Aufräumen beendet, kommt als *aufgeräumt* in den Verlauf, und **Ab hier neu verarbeiten** beim letzten Abschnitt, der vor dem Aufräumen gelesen wurde, macht es rückgängig. Figuren, die in den letzten Abschnitten nicht vorkommen, bleiben unberührt, ein Seil, das jemand trägt, der seit zwanzig Kapiteln fehlt, bleibt also.

Ist **Automatisch aufräumen** eingeschaltet (die Voreinstellung), läuft das Aufräumen auch von selbst am Ende eines Laufs, der seine Änderungen ohne Nachfrage anwendet, sobald seit dem letzten Aufräumen **Aufräumen nach so vielen Abschnitten** Abschnitte (standardmäßig 10) gelesen wurden. Ein Lauf, den du prüfst, startet nie ein Aufräumen, damit dir nicht eine zweite Prüfung aufgezwungen wird.

In den Einstellungen (dem Zahnrad):

- **Neue Abschnitte automatisch verarbeiten**: Wenn ein Abschnitt endgültig ist, liest das Modell ihn (spätestens vor der nächsten Generierung), als ein Schritt von [dem, was auf den Abschnitt folgt](../books/story-editor.md#what-follows-a-generated-part), neben dem Knowledge Tracker.
  Ist **Vor dem Anwenden fragen** eingeschaltet, wird er nur gelesen, wenn du auf **Jetzt verarbeiten** klickst: Eine Prüfung wird dir nie mitten im Schreiben aufgezwungen.
- **Vor dem Anwenden fragen**: Ausgeschaltet werden die Änderungen sofort angewendet und ins Protokoll geschrieben (siehe unten).
- **Abschnitte je Lauf**: wie viele Abschnitte eine Anfrage liest.
- **Automatisch aufräumen** und **Aufräumen nach so vielen Abschnitten**: siehe [Den Zustand aufräumen](#tidying-the-state). Das Aufräumen liest auch
  so viele der zuletzt verarbeiteten Abschnitte.
- **Lorebook für das Modell**: die Einträge, die die Abschnitte aktivieren (Voreinstellung), das ganze Lorebook oder keine.
- **Modell für die Extraktion** und **Protokoll für die Extraktion**: leer bedeutet das Modell des Buchs.
- **Diese Einstellungen für neue Bücher verwenden** speichert die Einstellungen dieses Buchs (das Modell und das Protokoll eingeschlossen, die Trennzeichen bleiben beim Buch) als diejenigen, mit denen ein Buch beginnt, in dem der State Tracker noch nie verwendet wurde. **Forget the settings for new books** kehrt zu den eingebauten Einstellungen zurück. Bücher, die den Tracker bereits verwenden, behalten ihre eigenen Einstellungen.
## Prompts

Die Systemnachricht für das Auslesen (**Prompt zur Zustandsextraktion**) und die für das Aufräumen (**Prompt zum Aufräumen des Zustands**) sind
[vererbte Einstellungen](../books/prompts.md#inherited-settings): Ein Buch verwendet seine eigene, sonst die des nächsten übergeordneten Ordners, der eine festlegt,
sonst deine eigene, sonst den eingebauten Text in der Sprache deines Prompts (der englische wurde mit einem echten Modell getestet).

Du legst sie im Tab *Prompts* des Buchs unter *Einstellungen der Erweiterung*, im Dialog eines Ordners oder für alle deine Bücher unter
*Settings → Extension Settings → State Tracker* fest (ist das Feld leer, wird der eingebaute Text grau angezeigt). Behalte das JSON-Antwortformat des
eingebauten Textes bei: Das Plugin liest die Antwort danach aus. Die Regeln der [Story-Uhr](#the-story-clock) fügt das Plugin nach
dem Extraktions-Prompt hinzu, wenn das Buch der Zeit folgt, du musst sie also nicht in deinen Prompt aufnehmen.

<a id="in-the-prompt"></a>

## Im Prompt

Die Zahnrad-Schaltfläche enthält die Einstellungen des Buchs:

- **Im Prompt** fügt den Zustand der verfolgten Figuren der Szene in den Prompt jeder Generierung ein (das Zahnrad wird
  grün, solange die Option aktiv ist).
- **Tiefe** und **Rolle** legen fest, wo der Zustand eingefügt wird, wie bei der Autorennotiz: *Tiefe* ist die Anzahl der Nachrichten danach (0 nach den
  Anweisungen des Zuges, 1 direkt davor).
- **Namenstrenner** legen fest, wie das Feld *Anwesende Figuren* aufgeteilt wird (standardmäßig `,` `;` `/` `|` und Zeilenumbrüche). Anmerkungen in
  Klammern werden ignoriert, sodass `Mara (asleep), Fiora` beides findet.

Der Prompt erhält die Figuren der Szene, die etwas zu sagen haben:

```
The current state of the characters of this scene. Keep to it; it changes only when the story changes it:

Fiora:
- Wearing: torn green cloak, leather boots
- Weapon at hand: none
- Carrying: rope; lantern
```

Denselben Text kannst du mit dem Makro
{%{`{{command::state-tracker-block::{{presentCharacters}}}}`}%} an beliebiger Stelle in einer Vorlage einfügen (jede Liste von Namen funktioniert als Argument). Das Makro gibt den
Zustand aus, unabhängig davon, ob **Im Prompt** aktiv ist. Schalte diese Option also aus, wenn du das Makro verwendest, sonst erhält das Modell den Zustand doppelt.

<a id="commands"></a>

## Befehle

Für die Befehlsleiste und für Agenten:

| Befehl | Was er bewirkt |
|---|---|
| `state-status` | Die Einstellungen, die Kategorien des Buchs und deine eigenen Kategorien, von denen es keine Kopie hat. |
| `list-state-characters` | Die verfolgten Figuren mit ihren Kategorien. |
| `track-state-character` | Beginnt, eine Figur zu verfolgen: Name, Aliasse, Kategorien nach Namen. |
| `stop-tracking-state-character` | Beendet die Verfolgung einer Figur und löscht ihren Zustand (fragt vorher nach). |
| `list-character-state` | Die Werte einer Figur, aktuelle und vergangene, nummeriert. |
| `set-character-state` | Setzt einen Wert: Figur, Kategorie, Text. |
| `remove-character-state` | Entfernt einen Wert anhand seiner Nummer: Er wandert in den Verlauf. |
| `state-tracker-block` | Der Text des Prompts für eine Liste von Figuren (das Makro). |
| `state-process` | Lässt das Modell die nächsten Teile lesen und wendet die Änderungen an; mit `ask true` gibt er sie stattdessen nummeriert zurück. |
| `apply-state-changes` | Wendet die Änderungen an, die `state-process` oder `state-tidy` zurückgegeben haben, alle oder die angegebenen Nummern. |
| `set-story-time` | Setzt die Geschichtszeit nach einem verarbeiteten Teil von Hand (Tag, Tageszeit, Datum); ohne diese Angaben entfernt er den Fixpunkt. |
| `state-tidy` | Lässt das Modell verblasste Werte verwerfen, aktualisieren oder zusammenführen; mit `ask true` gibt er die Änderungen stattdessen nummeriert zurück. |
| `state-reprocess` | Nimmt zurück, was aus einem Teil und den späteren gelesen wurde (fragt vorher nach). |
| `state-set-start` | Legt den Teil fest, an dem das Lesen beginnt. |
