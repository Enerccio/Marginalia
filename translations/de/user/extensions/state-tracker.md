---
label: State Tracker
order: 29
---

# State Tracker

Behält den aktuellen **Zustand** deiner Figuren im Blick: was sie tragen, was sie bei sich haben, die Waffe in ihrer Hand, ihre Verletzungen,
ihre Stimmung oder alles andere, was du festlegst. Der Zustand der Figuren in der Szene wird in den Prompt aufgenommen. Ein Modell vergisst
leicht, dass das Schwert vor zwei Kapiteln verloren ging oder dass der Umhang durchnässt ist. Mit dem State Tracker sagt der Prompt für
jede verfolgte Figur in der Szene, was jetzt auf sie zutrifft.

!!!
Du bestimmst, wer verfolgt wird und was dabei über die Figur festgehalten wird. Nur die Figuren, die du im Tab hinzufügst, werden dem Modell beschrieben,
und nur solange sie zu den *anwesenden Figuren* des Abschnitts gehören, der gerade geschrieben wird. Du kannst den Zustand selbst pflegen oder ein
Modell die Geschichte lesen und Änderungen vorschlagen lassen (siehe [Der Geschichte folgen](#following-the-story)).
!!!

<a id="categories"></a>

## Kategorien

Eine **Kategorie** ist eine Sache, die über eine Figur verfolgt werden kann. Jede Kategorie hat:

- einen **Namen**, so wird sie auch im Prompt genannt (*Wearing*, *Weapon at hand*, *Carrying*);
- eine **Art**:
  - **Single value**: ein kurzer Wert, und ein neuer Wert ersetzt den alten (die Waffe in der Hand, der Aufenthaltsort).
  - **List**: Einträge, die einzeln hinzugefügt und entfernt werden (was jemand bei sich hat, die Verletzungen).
  - **Description**: ein Text, der als Ganzes neu geschrieben wird (die Kleidung, die Stimmung).
- eine **Anweisung für das Modell**: was in die Kategorie gehört und was nicht. Das Modell liest sie, wenn es der
  Geschichte folgt.
- **Only what the text says**: eingeschaltet ändert sich der Wert nur, wenn der Text es sagt; ausgeschaltet auch bei offensichtlichen Folgen (nass
  nach dem Schwimmen).
- **Say "none" when empty**: Der Prompt sagt *none*, wenn die Figur keinen Wert hat (eine verlorene Waffe), statt die
  Kategorie wegzulassen.

<a id="my-categories"></a>

### Meine Kategorien

Deine eigenen Kategorien findest du unter **Settings → Extension Settings → State Tracker**. Bücher kopieren ihre Kategorien von dort. Solange
du sie nicht änderst, hast du fünf eingebaute: *Wearing*, *Weapon at hand*, *Carrying*, *Injuries* und *Mood*. Dort kannst du Kategorien hinzufügen, bearbeiten und
löschen; drücke danach im Bildschirm Settings auf **Save**. **Reset to the built-in categories** stellt die
fünf eingebauten wieder her.

<a id="the-categories-of-a-book"></a>

### Die Kategorien eines Buches

Ein Buch behält seine **eigene Kopie** jeder Kategorie, die es verwendet. So enthält eine Sicherung oder ein Export des Buches alles, und wenn du
eine deiner Kategorien löschst, geht dabei nie ein Buch kaputt. Die Schaltfläche **Categories of this book** im Tab State listet sie auf:

- **Add from my categories** kopiert eine deiner Kategorien in das Buch.
- **New category for this book** erstellt eine Kategorie, die es nur in diesem Buch gibt (die Fracht eines Schiffes, eine magische Einstimmung). Eine solche
  Kategorie ist mit *Only in this book* gekennzeichnet. **Save to my categories** fügt sie deinen Kategorien hinzu, damit auch andere Bücher sie nutzen können.
- Eine Kopie, die nicht mehr mit deiner Kategorie übereinstimmt, ist mit *Differs from your category* gekennzeichnet. **Update from my categories**
  übernimmt deine Version. Ohne dein Zutun wird nichts aktualisiert, denn eine geänderte Anweisung ändert, was das Modell tut.
- Wenn du eine Kategorie bearbeitest, ändert sie sich nur in diesem Buch. Ihre Art lässt sich nicht ändern, solange Figuren Werte darin haben.
- Löschst du eine Kategorie aus dem Buch, werden die Werte aller Figuren darin gelöscht.

<a id="the-state-tab"></a>

## Der Tab State

Die linke Seitenleiste des [Story-Editors](../books/story-editor.md) erhält einen Tab **State**. Alles wird im Buch gespeichert, sobald du
es änderst.

![Der Tab State mit einer verfolgten Figur](../../images/plugin-statetracker.png)

![Der Verlauf eines Wertes](../../images/plugin-statetracker-history.png)

**Track a character** fragt nach einem **Namen**, optional nach **Aliasnamen** (die anderen Namen, unter denen die Figur im
Feld *Present Characters* eines Abschnitts geschrieben wird, durch Kommas getrennt) und nach den **verfolgten Kategorien**. Die Liste bietet die Kategorien des
Buches und deine eigenen an; wählst du eine deiner eigenen, wird sie in das Buch kopiert. Bei einem Pferd kannst du nur *Injuries* verfolgen, bei der Heldin
dagegen alles.

**Import from the Character Tracker** (das Personensymbol neben **Track a character**) beginnt, Figuren aus dem
[Character Tracker](character-tracker.md) desselben Buches zu verfolgen. Aufgelistet werden die Figuren, die das Buch noch nicht verfolgt (weder als Name
noch als Aliasname), mit ihren Kurzbeschreibungen, alle angehakt. Entferne den Haken bei denen, die du auslassen willst, prüfe die **verfolgten Kategorien**, die jede
importierte Figur erhält (die des Buches und deine eigenen, wie oben), und drücke **Import**. Übernommen werden nur die Namen; andere Kategorien kann eine Figur
später über das Stiftsymbol bekommen.

Jede verfolgte Figur hat eine Karte, die zunächst geschlossen ist: Öffne sie mit dem Pfeil auf der Karte, um ihre Kategorien zu sehen, jeweils mit
ihrem aktuellen Wert oder ihren aktuellen Werten:

- **+** setzt den Wert einer Kategorie der Art Single value oder Description (der aktuelle Wert wandert in den Verlauf) oder fügt einer Liste einen Eintrag hinzu.
- Der Stift bearbeitet einen Wert, das Kreuz **entfernt** ihn: Er trifft nicht mehr zu, wandert also in den Verlauf und wird nicht an das Modell gesendet.
- Das Schloss markiert einen Wert als **gesperrt** (eine Narbe, das Familienschwert). Das [Aufräumen](#tidying-the-state) lässt gesperrte Werte in Ruhe; die
  Geschichte kann sie trotzdem ändern.
- **History** zeigt die früheren Werte der Kategorie, warum sie endeten (*replaced*, *removed* oder *tidied*) und, wenn das Modell
  sie beendet hat, in welchem Abschnitt es das gelesen hat. **Restore** macht einen früheren
  Wert wieder zum aktuellen (bei einer Kategorie der Art Single value oder Description wandert dafür der aktuelle in den Verlauf). Delete entfernt einen
  Wert endgültig.

Mit dem Stift der Figur bearbeitest du ihren Namen, ihre Aliasnamen und ihre Kategorien. Entfernst du den Haken bei einer Kategorie, wird sie ausgeblendet, ihre Werte bleiben aber erhalten; setzt du den Haken
wieder, sind sie zurück. Der Papierkorb beendet das Verfolgen der Figur und löscht ihren gesamten Zustand.
<a id="following-the-story"></a>

## Der Geschichte folgen

Im Panel **Processing** oben im Tab „State“ kann ein Modell die Geschichte lesen und herausfinden, was sich verändert hat: ein im Fluss durchnässter Umhang, eine Laterne, die den Besitzer gewechselt hat, ein gezogenes Schwert, ein verlorener Brief. Es liest die Teile des aktiven Zweigs der Reihe nach, ab dem **Start point** (standardmäßig der Anfang des Buches; Teile davor werden nie gelesen), und merkt sich, wie weit es gekommen ist.

![Die Einstellungen für die Verarbeitung](../../images/plugin-statetracker-settings.png)

![Die Prüfung der vorgeschlagenen Änderungen](../../images/plugin-statetracker-review.png)

- **Process now** liest die Teile, die noch nicht verarbeitet sind, **Process next part** nur den nächsten. Bei einer langen Reihe wirst du vorher gefragt, wobei du erfährst, wie viele Anfragen nötig sein werden. Wenn du in der Liste der Figuren so weit nach unten scrollst, dass diese Schaltflächen nicht mehr zu sehen sind, werden **Process now**, **Process next part** und **Tidy the state** auch in der Leiste oben im Tab angeboten.
- Das Modell erhält die verfolgten Figuren, die in den Teilen vorkommen, mit ihren Kategorien, der Anweisung zu jeder davon und den aktuellen Werten, und antwortet mit den Änderungen. Jede Änderung braucht ein Zitat aus dem Teil. Änderungen, die nicht passen (eine Kategorie, die für die Figur nicht verfolgt wird, ein Wert, den sie schon hat, ein Zitat aus einem Teil, den es nicht gibt), werden weggelassen.
- Ein Panel zeigt den Fortschritt und was das Modell schreibt, während es schreibt; du kannst währenddessen weiterlesen und weiterschreiben. Ist **Ask before applying** eingeschaltet (Standard), wartet der Durchlauf auf dich: **Review changes** zeigt die Änderungen pro Figur, mit dem durchgestrichenen Wert, der endet, dem neuen Wert, den du korrigieren kannst, und dem Zitat. Entferne das Häkchen bei allem, was falsch ist, und drücke **Apply**; **Cancel** lässt alles, wie es war, und beim nächsten Mal werden dieselben Teile erneut vorgeschlagen.
- Ein Wert, den das Modell gelesen hat, zeigt den Teil, aus dem er stammt. **Processed parts** listet die gelesenen Teile auf; **Reprocess from here** nimmt alles zurück, was aus diesem und den späteren Teilen gelesen wurde (Werte, die du selbst geschrieben oder korrigiert hast, bleiben), und liest sie erneut. Tu das, nachdem du einen früheren Teil umgeschrieben hast. Ein neu generierter Teil, ein Swipe oder ein anderer Zweig nehmen von selbst zurück, was aus den Teilen stammte, die nicht mehr da sind.

<a id="the-story-clock"></a>

### Die Uhr der Geschichte

Ist **Story clock** eingeschaltet (in den Einstellungen, standardmäßig aus), verfolgt das Modell auch die Zeit der Geschichte. In derselben Anfrage wie beim Zustand meldet es für jeden Teil, was dieser über die Zeit aussagt: *am nächsten Morgen*, *drei Tage später*, *in jener Nacht*, *der vierzigste Tag, seit du erwacht bist*, *am zwanzigsten April*, ein vages *die Wochen verschwammen ineinander* (als ungefähr markiert) oder eine Rückblende, eine Erinnerung oder ein Traum aus der Vergangenheit, was die Uhr nicht weiterstellt und am Zustand nichts ändert. Das Modell rechnet nicht: Das Plugin zählt die Tage zusammen.

![Die Uhr der Geschichte in den Einstellungen für die Verarbeitung](../../images/plugin-statetracker-clock.png)

![Die Zeit eines Teils von Hand festlegen](../../images/plugin-statetracker-clock-dialog.png)

- **Day 1 is the day of** benennt das Ereignis, von dem an die Tage gezählt werden (*the awakening*): Die Zeit lautet dann *Day 14 after the awakening, evening*. **Day at the start point**, **Time of day** und **Date at the start point** geben die Zeit vor dem ersten gelesenen Teil an; mit einem Datum zählt die Uhr auch Kalenderdaten (*20 April 1453*).
- Das Panel „Processing“ zeigt die aktuelle **story time**, und jeder verarbeitete Teil zeigt die Zeit, die nach ihm gilt. Ein ausdrücklich genannter Tag oder ein Datum ersetzt eine vorherige Schätzung. Ein Teil, der nur die Tageszeit auf eine frühere verschiebt (vom Abend zu *sie erwachte beim ersten Licht*), stellt die Uhr auf den nächsten Tag.
- Mit der Uhr-Schaltfläche eines Teils (oder der Zeile mit der Zeit der Geschichte, für den letzten Teil) **legst du die Zeit von Hand fest**: ein Fixpunkt (Tag, Tageszeit, Datum), den ein erneutes Lesen des Teils nicht ersetzt und von dem aus die Uhr weiterzählt. **Remove the fixed point** im selben Dialog lässt wieder das gelten, was das Modell gelesen hat.
- In der Prüfung steht die Zeit an erster Stelle, unter **Story time**, mit dem Zitat jedes Teils; entferne das Häkchen bei allem, was falsch ist.
- Der Prompt-Block beginnt mit der Zeit (*Story time: day 14 after the awakening, evening.*), auch wenn keine verfolgte Figur in der Szene ist.
- Ein Wert merkt sich den Tag der Geschichte, an dem er gesetzt wurde (*day 4*). Beim Aufräumen ist zu sehen, wie lange das her ist (*eine Tasse Tee, gesetzt vor 9 Tagen*), und es wird entfernt, was inzwischen Zeit hatte zu vergehen.
- Ist die Uhr eingeschaltet, wird jeder Teil an das Modell geschickt, auch solche ohne verfolgte Figur, denn jeder Teil kann die Zeit weiterstellen.
- Erneutes Verarbeiten, Neugenerieren oder ein anderer Zweig nehmen wie beim Zustand zurück, was aus den nun fehlenden Teilen gelesen wurde; von dir gesetzte Fixpunkte bleiben.

<a id="the-log-of-automatic-changes"></a>

### Das Protokoll der automatischen Änderungen

Was ohne Prüfung angewendet wird (ein Durchlauf mit ausgeschaltetem **Ask before applying**, das automatische Aufräumen, ein Befehl ohne `ask`), wird im Panel „Processing“ unter **Applied automatically** festgehalten: wer, welche Kategorie, aus welchem Teil (oder *tidied*) und was sich geändert hat (*+ Laterne*, *− Seil*, *Kurzschwert → Axt*). Im Protokoll lässt sich nichts bearbeiten, aber jede Zeile hat eine Schaltfläche **Revert**. Sie wirkt so, als hättest du in der Prüfung das Häkchen bei der Änderung entfernt: Der Wert, den die Änderung erzeugt hat, wird gelöscht, und der Wert, den sie beendet hat, ist wieder aktuell. Eine Zeile bleibt unangetastet, wenn du den Wert seither von Hand geändert hast (ihn bearbeitet, entfernt, wiederhergestellt oder gelöscht oder einer Einzelwert-Kategorie einen anderen Wert gegeben hast). Das Protokoll behält die letzten 200 Änderungen.

![Das Protokoll der automatischen Änderungen](../../images/plugin-statetracker-log.png)

<a id="returning-to-an-earlier-point"></a>

### Zu einem früheren Punkt zurückkehren

Vor jedem Durchlauf, der Änderungen anwendet (ein Durchlauf aus dem Tab mit oder ohne Prüfung, das automatische Lesen neuer Teile, die Befehle, ein Aufräumen), legt der Tracker einen **Checkpoint** an: den gesamten Zustand seiner Figuren, wie der Durchlauf ihn vorgefunden hat, mit der Uhr der Geschichte und der Stelle, bis zu der er gelesen hatte (*Start of the book* vor dem ersten Durchlauf). **Checkpoints** im Panel „Processing“ listet sie auf, die neuesten zuerst: den Teil, bis zu dem der Tracker gelesen hatte, die Zeit, welche Art von Durchlauf als Nächstes kam und wie viele Änderungen er angewendet hat. Aufgelistet werden nur Checkpoints, deren Teil auf dem aktiven Zweig liegt.

![Eine zurückgenommene Änderung](../../images/plugin-statetracker-reverted.png)

**Return to this point** in einer Zeile macht diesen Durchlauf und alles danach rückgängig: Die Werte der Figuren (aktuelle und vergangene), die Markierungen der Uhr der Geschichte, die verarbeiteten Teile und das Protokoll der automatischen Änderungen sind dann die des Checkpoints, und der nächste Durchlauf liest die Teile nach dessen Teil erneut, auch die des rückgängig gemachten Durchlaufs. Was der Tracker bis dahin hatte, wird als Checkpoint aufbewahrt (*before a return to a checkpoint*), sodass du dorthin zurückkehren kannst. Deine Einstellungen, der Startpunkt, die Einstellungen der Uhr und die Kategorien des Buches bleiben, wie sie jetzt sind (eine seither gelöschte Kategorie kommt zurück, wenn die Werte des Checkpoints sie verwenden). Vorher wirst du gefragt, denn alles, was nach dem Checkpoint gelesen wurde, wird rückgängig gemacht, auch die Änderungen, die du seitdem von Hand vorgenommen hast. Nutze diese Funktion, wenn eine Reihe von Durchläufen schiefgegangen ist, oder nachdem du eine ältere Sicherung des Buches wiederhergestellt hast und der Tracker von einem Punkt aus aufholen soll, dem du vertraust.

Der Tracker behält die letzten 20 Checkpoints eines Buches und immer auch den vor dem jüngsten Durchlauf, egal wie viele Anfragen dieser Durchlauf gebraucht hat (ein langer Durchlauf legt vor jeder seiner Anfragen einen Checkpoint an): In dieser Zeile steht *the latest run starts here*, sodass sich der ganze Durchlauf rückgängig machen lässt, selbst wenn seine übrigen Checkpoints die älteren verdrängt haben. Sie werden bei deinen Dateien aufbewahrt (*Resources*, nach Büchern gruppiert), nicht im Buch, daher sind sie in Sicherungen und Kopien eines Buches nicht enthalten.

<a id="tidying-the-state"></a>

### Den Zustand aufräumen

Manche Zustände verfliegen, ohne dass die Geschichte es erwähnt: eine Stimmung, nasse Kleidung, Atemlosigkeit, eine Tasse, die noch lange nach dem Essen in der Hand ist. **Tidy the state** im Panel „Processing“ befragt das Modell dazu. Es liest die zuletzt verarbeiteten Teile zusammen mit den aktuellen Werten der verfolgten Figuren, die in diesen Teilen vorkommen, und kann bei jedem Wert Folgendes tun:

![Die Prüfung eines Aufräumens](../../images/plugin-statetracker-tidy-review.png)

- ihn **entfernen**: Er trifft nicht mehr zu oder ist es nicht mehr wert, behalten zu werden;
- ihn **aktualisieren**: Die Teile zeigen, dass er sich weiterentwickelt hat (aus dem Ärger ist Erleichterung geworden);
- Listeneinträge **zusammenführen**, die dasselbe meinen (*Seil* und *aufgerolltes Seil*).

Werte, die es nicht erwähnt, bleiben, wie sie sind, ebenso gesperrte Werte. Zu jeder Änderung gehört eine Begründung. Ein Wert, den das Aufräumen schreibt (durch Aktualisieren oder Zusammenführen), wird mit *by the tidy* und dem letzten gelesenen Teil markiert, da die Geschichte ihn nicht ausdrücklich genannt hat; bearbeitest du ihn, wird er zu deinem eigenen. Du prüfst das Aufräumen wie jeden anderen Durchlauf (oder es wird sofort angewendet, wenn **Ask before applying** ausgeschaltet ist). Ein Wert, den das Aufräumen beendet, wandert als *tidied* in den Verlauf, und **Reprocess from here** beim letzten Teil, der vor dem Aufräumen gelesen wurde, macht das rückgängig. Figuren, die in den letzten Teilen nicht vorkommen, bleiben unangetastet: Ein Seil, das jemand trägt, der seit zwanzig Kapiteln nicht mehr aufgetaucht ist, bleibt also erhalten.

Ist **Tidy automatically** eingeschaltet (Standard), läuft das Aufräumen auch von selbst am Ende eines Durchlaufs, der seine Änderungen ohne Nachfrage anwendet, sobald seit dem letzten Aufräumen so viele Teile gelesen wurden, wie bei **Tidy after this many parts** eingestellt ist (standardmäßig 10). Ein Durchlauf, den du prüfst, startet nie ein Aufräumen, damit dir keine zweite Prüfung aufgezwungen wird.

In den Einstellungen (das Zahnrad):

- **Process new parts automatically**: Sobald ein Teil endgültig ist, liest das Modell ihn (spätestens vor der nächsten Generierung), als einen Schritt dessen, [was auf den Teil folgt](../books/story-editor.md#what-follows-a-generated-part), neben dem Knowledge Tracker. Ist **Ask before applying** eingeschaltet, wird er erst gelesen, wenn du **Process now** drückst: Mitten im Schreiben wird dir nie eine Prüfung aufgezwungen.
- **Ask before applying**: Ist die Option aus, werden die Änderungen sofort angewendet und ins Protokoll geschrieben (siehe unten).
- **Parts per run**: wie viele Teile eine Anfrage liest.
- **Tidy automatically** und **Tidy after this many parts**: siehe [Den Zustand aufräumen](#tidying-the-state). Das Aufräumen liest auch genau so viele der zuletzt verarbeiteten Teile.
- **Lorebook for the model**: die Einträge, die durch die Teile aktiviert werden (Standard), das ganze Lorebook oder nichts davon.
- **Model for the extraction** und **Protocol for the extraction**: Leer bedeutet das Modell des Buches.
- **Use these settings for new books** speichert die Einstellungen dieses Buches (einschließlich Modell und Protokoll; die Trennzeichen bleiben beim Buch) als die Einstellungen, mit denen ein Buch startet, in dem der State Tracker noch nie verwendet wurde. **Forget the settings for new books** kehrt zu den eingebauten Einstellungen zurück. Bücher, die den Tracker bereits verwenden, behalten ihre eigenen Einstellungen.
## Prompts

Die Systemnachricht des Auslesens (**State extraction prompt**) und die des Aufräumens (**State tidy prompt**) sind [vererbte Einstellungen](../books/prompts.md#inherited-settings): Ein Buch verwendet seine eigene, sonst die des nächsten darüberliegenden Ordners, der eine festlegt, sonst deine, sonst den eingebauten Text in deiner Prompt-Sprache (der englische wurde mit einem echten Modell getestet).

Du legst sie im Tab *Prompts* des Buches unter *Extension Settings* fest, im Dialog eines Ordners oder für alle deine Bücher unter *Settings → Extension Settings → State Tracker* (ein leeres Feld zeigt den eingebauten Text in Grau). Behalte das JSON-Antwortformat des eingebauten Textes bei: Das Plugin liest die Antwort anhand dieses Formats. Die Regeln der [Story-Uhr](#the-story-clock) fügt das Plugin hinter dem Extraction-Prompt an, wenn das Buch die Zeit verfolgt, dein Prompt braucht sie also nicht.

<a id="in-the-prompt"></a>

## Im Prompt

Hinter der Zahnrad-Schaltfläche liegen die Einstellungen des Buches:

- **In prompt** fügt den Zustand der verfolgten Figuren der Szene in den Prompt jeder Generierung ein (das Zahnrad wird grün, solange die Option aktiv ist).
- **Depth** und **Role** bestimmen, wo er eingefügt wird, wie bei der Author's Note: *Depth* ist die Anzahl der Nachrichten, die danach folgen (0 hinter den Anweisungen des Zuges, 1 direkt davor).
- **Name separators** legen fest, wie das Feld *Present Characters* aufgeteilt wird (standardmäßig an `,` `;` `/` `|` und Zeilenumbrüchen). Anmerkungen in Klammern werden ignoriert, sodass `Mara (asleep), Fiora` beide findet.

In den Prompt kommen die Figuren der Szene, über die es etwas zu sagen gibt:

```
The current state of the characters of this scene. Keep to it; it changes only when the story changes it:

Fiora:
- Wearing: torn green cloak, leather boots
- Weapon at hand: none
- Carrying: rope; lantern
```

Du kannst denselben Text mit dem Makro {%{`{{command::state-tracker-block::{{presentCharacters}}}}`}%} an beliebiger Stelle in eine Vorlage setzen (als Argument funktioniert jede Liste von Namen). Das Makro gibt den Zustand aus, egal ob **In prompt** aktiv ist oder nicht. Schalte die Option also aus, wenn du das Makro verwendest, sonst bekommt das Modell den Zustand zweimal.

<a id="commands"></a>

## Befehle

Für die Befehlsleiste und für Agenten:

| Befehl | Was er tut |
|---|---|
| `state-status` | Die Einstellungen, die Kategorien des Buches und diejenigen von deinen, von denen es keine Kopie hat. |
| `list-state-characters` | Die verfolgten Figuren mit ihren Kategorien. |
| `track-state-character` | Beginnt, eine Figur zu verfolgen: Name, Aliasnamen, Kategorien nach Namen. |
| `stop-tracking-state-character` | Beendet das Verfolgen einer Figur und löscht ihren Zustand (fragt vorher nach). |
| `list-character-state` | Die Werte einer Figur, aktuelle und frühere, nummeriert. |
| `set-character-state` | Setzt einen Wert: Figur, Kategorie, Text. |
| `remove-character-state` | Entfernt einen Wert anhand seiner Nummer: Er wandert in den Verlauf. |
| `state-tracker-block` | Der Text des Prompts für eine Liste von Figuren (das Makro). |
| `state-process` | Lässt das Modell die nächsten Teile lesen und wendet die Änderungen an; mit `ask true` gibt der Befehl sie stattdessen nummeriert zurück. |
| `apply-state-changes` | Wendet die Änderungen an, die `state-process` oder `state-tidy` zurückgegeben hat, alle oder nur die angegebenen Nummern. |
| `set-story-time` | Setzt die Story-Zeit nach einem verarbeiteten Teil von Hand (Tag, Tageszeit, Datum); ohne diese Angaben wird der Fixpunkt entfernt. |
| `state-tidy` | Lässt das Modell die verblassten Werte verwerfen, aktualisieren oder zusammenführen; mit `ask true` gibt der Befehl die Änderungen stattdessen nummeriert zurück. |
| `state-reprocess` | Nimmt zurück, was aus einem Teil und den späteren gelesen wurde (fragt vorher nach). |
| `state-set-start` | Legt den Teil fest, bei dem das Lesen beginnt. |
