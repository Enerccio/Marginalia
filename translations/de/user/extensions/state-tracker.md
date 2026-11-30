---
label: State Tracker
order: 29
---

# State Tracker

Behält den aktuellen **Zustand** Ihrer Figuren im Blick: was sie tragen, was sie bei sich haben, die Waffe zur Hand, ihre Verletzungen,
ihre Stimmung oder alles andere, was Sie festlegen. Der Zustand der Figuren in der Szene wird in den Prompt eingefügt. Ein Modell vergisst
leicht, dass das Schwert vor zwei Kapiteln verloren ging oder dass der Umhang durchnässt ist. Mit dem State Tracker sagt der Prompt für
jede verfolgte Figur in der Szene, was jetzt auf sie zutrifft.

!!!
Sie bestimmen, wer verfolgt wird und was über diese Figuren festgehalten wird. Dem Modell werden nur die Figuren beschrieben, die Sie im Tab hinzufügen,
und auch nur dann, wenn sie zu den *anwesenden Figuren* des Teils gehören, der gerade geschrieben wird. Sie können den Zustand selbst pflegen oder ein
Modell die Geschichte lesen und die Änderungen vorschlagen lassen (siehe [Der Geschichte folgen](#following-the-story)).
!!!

<a id="categories"></a>

## Kategorien

Eine **Kategorie** ist eine Sache, die sich über eine Figur verfolgen lässt. Jede Kategorie hat:

- einen **Namen**, mit dem sie auch im Prompt bezeichnet wird (*Wearing*, *Weapon at hand*, *Carrying*);
- eine **Art**:
  - **Single value**: ein kurzer Wert, wobei ein neuer Wert den alten ersetzt (die Waffe zur Hand, der Aufenthaltsort).
  - **List**: Einträge, die einzeln hinzugefügt und entfernt werden (was jemand bei sich hat, die Verletzungen).
  - **Description**: ein Text, der als Ganzes neu geschrieben wird (die Kleidung, die Stimmung).
- eine **Anweisung für das Modell**: was in die Kategorie gehört und was nicht. Das Modell liest sie, wenn es der
  Geschichte folgt.
- **Only what the text says**: Ist die Option aktiviert, ändert sich der Wert nur, wenn der Text es sagt; ist sie deaktiviert, auch bei offensichtlichen Folgen (nass
  nach dem Schwimmen).
- **Say "none" when empty**: Der Prompt sagt *none*, wenn die Figur keinen Wert hat (eine verlorene Waffe), statt die
  Kategorie wegzulassen.

<a id="my-categories"></a>

### Eigene Kategorien

Ihre eigenen Kategorien finden Sie unter **Settings → Extension Settings → State Tracker**. Bücher kopieren ihre Kategorien von dort. Solange
Sie nichts daran ändern, haben Sie fünf eingebaute: *Wearing*, *Weapon at hand*, *Carrying*, *Injuries* und *Mood*. Dort können Sie Kategorien
hinzufügen, bearbeiten und löschen; drücken Sie anschließend **Save** im Bildschirm Settings. **Reset to the built-in categories** stellt die
fünf eingebauten wieder her.

<a id="the-categories-of-a-book"></a>

### Die Kategorien eines Buches

Ein Buch behält von jeder Kategorie, die es verwendet, eine **eigene Kopie**. So enthält eine Sicherung oder ein Export des Buches alles, und das Löschen
einer Ihrer Kategorien macht nie ein Buch kaputt. Die Schaltfläche **Categories of this book** im Tab State listet sie auf:

- **Add from my categories** kopiert eine Ihrer Kategorien in das Buch.
- **New category for this book** legt eine Kategorie an, die es nur in diesem Buch gibt (die Fracht eines Schiffes, eine magische Bindung). Eine solche
  Kategorie ist mit *Only in this book* gekennzeichnet. **Save to my categories** fügt sie Ihren Kategorien hinzu, damit auch andere Bücher sie verwenden können.
- Eine Kopie, die nicht mehr mit Ihrer Kategorie übereinstimmt, ist mit *Differs from your category* gekennzeichnet. **Update from my categories**
  übernimmt Ihre Version. Nichts wird ohne Ihr Zutun aktualisiert, denn eine geänderte Anweisung ändert, was das Modell tut.
- Wenn Sie eine Kategorie bearbeiten, ändert sie sich nur in diesem Buch. Ihre Art lässt sich nicht ändern, solange Figuren Werte darin haben.
- Wenn Sie eine Kategorie aus dem Buch löschen, werden die Werte aller Figuren darin gelöscht.

<a id="the-state-tab"></a>

## Der Tab State

Die linke Seitenleiste des [Story-Editors](../books/story-editor.md) erhält einen Tab **State**. Alles wird im Buch gespeichert, während Sie
es ändern.

![Der Tab State mit einer verfolgten Figur](../../images/plugin-statetracker.png)

![Der Verlauf eines Wertes](../../images/plugin-statetracker-history.png)

**Track a character** fragt nach einem **Namen**, optional nach **Aliasnamen** (den anderen Namen, unter denen die Figur im Feld
*Present Characters* eines Teils steht, durch Kommas getrennt) und nach den **verfolgten Kategorien**. Die Liste bietet die Kategorien
des Buches und Ihre eigenen an; wählen Sie eine Ihrer eigenen, wird sie in das Buch kopiert. Bei einem Pferd lassen sich nur die *Injuries* verfolgen, während bei der Heldin
alles verfolgt wird.

**Import from the Character Tracker** (das Personensymbol neben **Track a character**) beginnt, Figuren aus dem
[Character Tracker](character-tracker.md) desselben Buches zu verfolgen. Aufgelistet werden die Figuren, die das Buch noch nicht verfolgt (weder als Namen
noch als Aliasnamen), mit ihren Kurzbeschreibungen, und alle sind angehakt. Entfernen Sie den Haken bei denen, die Sie weglassen möchten, prüfen Sie die **verfolgten Kategorien**, die jede
importierte Figur erhält (die des Buches und Ihre eigenen, wie oben), und drücken Sie **Import**. Übernommen werden nur die Namen; eine Figur kann
später über den Stift weitere Kategorien erhalten.

Jede verfolgte Figur hat eine Karte, die zunächst zugeklappt ist: Öffnen Sie sie mit dem Pfeil auf der Karte, um ihre Kategorien zu sehen, jede
mit ihrem aktuellen Wert oder ihren aktuellen Werten:

- **+** setzt den Wert einer Kategorie der Art Single value oder Description (der aktuelle Wert wandert in den Verlauf) oder fügt einer Liste einen Eintrag hinzu.
- Der Stift bearbeitet einen Wert, das Kreuz **entfernt** ihn: Er trifft nicht mehr zu, wandert also in den Verlauf und wird nicht an das Modell gesendet.
- Das Schloss kennzeichnet einen Wert als **gesperrt** (eine Narbe, das Familienschwert). Das [Aufräumen](#tidying-the-state) lässt gesperrte Werte in Ruhe; die
  Geschichte kann sie trotzdem ändern.
- **History** zeigt die früheren Werte der Kategorie, jeweils mit dem Grund, warum sie nicht mehr gelten (*replaced*, *removed* oder *tidied*), und, wenn das Modell
  sie beendet hat, mit dem Teil, in dem es das gelesen hat. **Restore** macht einen früheren
  Wert wieder zum aktuellen (bei einer Kategorie der Art Single value oder Description wandert dafür der aktuelle in den Verlauf). Delete entfernt einen
  Wert endgültig.

Der Stift bei der Figur bearbeitet ihren Namen, ihre Aliasnamen und ihre Kategorien. Entfernen Sie den Haken bei einer Kategorie, wird sie ausgeblendet, ihre Werte bleiben aber erhalten; haken Sie
sie wieder an, sind die Werte wieder da. Der Papierkorb beendet das Verfolgen der Figur und löscht ihren gesamten Zustand.
<a id="following-the-story"></a>

## Der Geschichte folgen

Mit dem Bereich **Processing** oben im Tab State kann ein Modell die Geschichte lesen und herausfinden, was sich verändert hat: ein im Fluss durchnässter Umhang, eine Laterne, die den Besitzer wechselt, ein gezogenes Schwert, ein verlorener Brief. Es liest die Teile des aktiven Zweigs der Reihe nach, ab dem **Start point** (standardmäßig der Anfang des Buches; Teile davor werden nie gelesen), und merkt sich, wie weit es gekommen ist.

![Die Einstellungen der Verarbeitung](../../images/plugin-statetracker-settings.png)

![Die Prüfung der vorgeschlagenen Änderungen](../../images/plugin-statetracker-review.png)

- **Process now** liest die noch nicht verarbeiteten Teile, **Process next part** nur den nächsten. Bei einer langen Serie wird zuerst nachgefragt, wie viele Anfragen sie benötigen wird. Wenn Sie in der Liste der Figuren über diese Schaltflächen hinausscrollen, werden **Process now**, **Process next part** und **Tidy the state** auch in der Leiste oben im Tab angeboten.
- Das Modell erhält die verfolgten Figuren, die in den Teilen vorkommen, mit ihren Kategorien, der Anweisung zu jeder davon und den aktuellen Werten und antwortet mit den Änderungen. Jede Änderung braucht ein Zitat aus dem Teil. Änderungen, die nicht passen (eine Kategorie, die für die Figur nicht verfolgt wird, ein Wert, den sie schon hat, ein Zitat aus einem Teil, den es nicht gibt), werden weggelassen.
- Ein Fenster zeigt den Fortschritt und was das Modell schreibt, während es schreibt; Sie können währenddessen weiterlesen und weiterschreiben. Ist **Ask before applying** eingeschaltet (die Voreinstellung), wartet der Durchlauf auf Sie: **Review changes** zeigt die Änderungen pro Figur, wobei der Wert, der endet, durchgestrichen ist, dazu den neuen Wert, den Sie korrigieren können, und das Zitat. Entfernen Sie den Haken bei allem, was falsch ist, und drücken Sie **Apply**; **Cancel** lässt alles, wie es war, und dieselben Teile werden beim nächsten Mal erneut vorgeschlagen.
- Ein vom Modell gelesener Wert zeigt den Teil, aus dem er stammt. **Processed parts** listet die gelesenen Teile auf; **Reprocess from here** nimmt alles zurück, was aus diesem und den späteren Teilen gelesen wurde (Werte, die Sie selbst geschrieben oder korrigiert haben, bleiben), und liest sie erneut. Tun Sie das, nachdem Sie einen früheren Teil umgeschrieben haben. Ein neu generierter Teil, ein Swipe oder ein anderer Zweig nehmen von selbst zurück, was aus den Teilen stammte, die nicht mehr da sind.

<a id="the-story-clock"></a>

### Die Uhr der Geschichte

Ist **Story clock** eingeschaltet (in den Einstellungen, standardmäßig aus), verfolgt das Modell auch die Zeit der Geschichte. In derselben Anfrage wie für den Zustand meldet es für jeden Teil, was dieser über die Zeit sagt: *am nächsten Morgen*, *drei Tage später*, *in jener Nacht*, *der vierzigste Tag, seit du erwacht bist*, *am zwanzigsten April*, ein vages *die Wochen verschwammen ineinander* (als ungefähr markiert) oder eine Rückblende, eine Erinnerung oder ein Traum von der Vergangenheit, was die Uhr nicht weiterstellt und nichts am Zustand ändert. Das Modell zählt nicht: Das Plugin addiert die Tage.

![Die Uhr der Geschichte in den Einstellungen der Verarbeitung](../../images/plugin-statetracker-clock.png)

![Die Zeit eines Teils von Hand korrigieren](../../images/plugin-statetracker-clock-dialog.png)

- **Day 1 is the day of** benennt das Ereignis, von dem an die Tage gezählt werden (*the awakening*): Die Zeit lautet dann *Day 14 after the awakening, evening*. **Day at the start point**, **Time of day** und **Date at the start point** geben die Zeit vor dem ersten gelesenen Teil an; mit einem Datum zählt die Uhr auch Kalenderdaten (*20 April 1453*).
- Der Bereich Processing zeigt jetzt die **story time**, und jeder verarbeitete Teil zeigt die Zeit nach ihm. Ein ausdrücklich genannter Tag oder ein genanntes Datum ersetzt eine frühere Schätzung. Ein Teil, der nur die Tageszeit auf eine frühere verschiebt (vom Abend zu *sie erwachte beim ersten Licht*), stellt die Uhr auf den nächsten Tag.
- Die Uhr-Schaltfläche eines Teils (oder der Zeile mit der Zeit der Geschichte, für den letzten Teil) **stellt die Zeit von Hand ein**: ein Fixpunkt (Tag, Tageszeit, Datum), den ein erneutes Lesen des Teils nicht ersetzt und von dem aus die Uhr weiterzählt. **Remove the fixed point** im selben Dialog lässt wieder die Lesart des Modells gelten.
- Bei der Prüfung steht die Zeit an erster Stelle, unter **Story time**, mit dem Zitat jedes Teils; entfernen Sie den Haken bei allem, was falsch ist.
- Der Prompt-Block beginnt mit der Zeit (*Story time: day 14 after the awakening, evening.*), auch wenn keine verfolgte Figur in der Szene ist.
- Ein Wert merkt sich den Tag der Geschichte, an dem er gesetzt wurde (*day 4*). Das Aufräumen sieht, wie lange das her ist (*eine Tasse Tee, vor 9 Tagen gesetzt*), und streicht, was Zeit hatte zu verblassen.
- Ist die Uhr eingeschaltet, wird jeder Teil an das Modell geschickt, auch solche ohne verfolgte Figur, weil jeder Teil die Zeit weiterstellen kann.
- Eine erneute Verarbeitung, eine Neugenerierung oder ein anderer Zweig nehmen zurück, was aus den verschwundenen Teilen gelesen wurde, wie beim Zustand; von Ihnen gesetzte Fixpunkte bleiben.

<a id="the-log-of-automatic-changes"></a>

### Das Protokoll der automatischen Änderungen

Was ohne Prüfung angewendet wird (ein Durchlauf mit ausgeschaltetem **Ask before applying**, das automatische Aufräumen, ein Befehl ohne `ask`), wird im Bereich Processing unter **Applied automatically** festgehalten: wer, welche Kategorie, aus welchem Teil (oder *tidied*) und was sich geändert hat (*+ Laterne*, *− Seil*, *Kurzschwert → Axt*). Im Protokoll lässt sich nichts bearbeiten, aber jede Zeile hat eine Schaltfläche **Revert**. Sie wirkt so, als hätten Sie bei der Prüfung den Haken bei der Änderung entfernt: Der Wert, den die Änderung erzeugt hat, wird gelöscht, und der Wert, den sie beendet hat, gilt wieder. Eine Zeile bleibt unangetastet, wenn Sie den Wert seitdem von Hand geändert haben (ihn bearbeitet, entfernt, wiederhergestellt oder gelöscht oder einer Kategorie mit Einzelwert einen anderen Wert gegeben haben). Das Protokoll behält die letzten 200 Änderungen.

![Das Protokoll der automatischen Änderungen](../../images/plugin-statetracker-log.png)

<a id="returning-to-an-earlier-point"></a>

### Zu einem früheren Stand zurückkehren

Vor jedem Durchlauf, der Änderungen anwendet (ein Durchlauf aus dem Tab mit oder ohne Prüfung, das automatische Lesen neuer Teile, die Befehle, ein Aufräumen), legt der Tracker einen **checkpoint** an: den gesamten Zustand seiner Figuren, wie der Durchlauf ihn vorgefunden hat, mit der Uhr der Geschichte und der Stelle, bis zu der er gelesen hatte (*Start of the book* vor dem ersten Durchlauf). **Checkpoints** im Bereich Processing listet sie auf, die neuesten zuerst: den Teil, bis zu dem der Tracker gelesen hatte, die Zeit, welche Art von Durchlauf als Nächstes kam und wie viele Änderungen er angewendet hat. Aufgelistet werden nur Checkpoints, deren Teil im aktiven Zweig liegt.

![Eine zurückgenommene Änderung](../../images/plugin-statetracker-reverted.png)

**Return to this point** in einer Zeile macht diesen Durchlauf und alles danach rückgängig: Die Werte der Figuren (aktuelle und vergangene), die Markierungen der Uhr der Geschichte, die verarbeiteten Teile und das Protokoll der automatischen Änderungen sind die des Checkpoints, und der nächste Durchlauf liest die Teile nach dessen Teil erneut, auch die des rückgängig gemachten Durchlaufs. Was der Tracker hatte, wird als Checkpoint aufbewahrt (*before a return to a checkpoint*), sodass Sie dorthin zurückkehren können. Ihre Einstellungen, der Startpunkt, die Einstellungen der Uhr und die Kategorien des Buches bleiben, wie sie jetzt sind (eine inzwischen gelöschte Kategorie kommt zurück, wenn die Werte des Checkpoints sie verwenden). Vorher wird nachgefragt, weil alles rückgängig gemacht wird, was nach dem Checkpoint gelesen wurde, auch die Änderungen, die Sie seitdem von Hand vorgenommen haben. Nutzen Sie das, wenn eine Reihe von Durchläufen schiefgegangen ist, oder nachdem Sie eine ältere Sicherung des Buches wiederhergestellt haben und der Tracker von einem Stand aus aufholen soll, dem Sie vertrauen.

Der Tracker behält die letzten 20 Checkpoints eines Buches und immer den vor dem jüngsten Durchlauf, wie viele Anfragen dieser Durchlauf auch benötigt hat (ein langer Durchlauf legt vor jeder seiner Anfragen einen Checkpoint an): Diese Zeile trägt den Hinweis *the latest run starts here*, sodass sich der ganze Durchlauf auch dann rückgängig machen lässt, wenn seine anderen Checkpoints die älteren verdrängt haben. Sie werden bei Ihren Dateien aufbewahrt (*Resources*, nach Büchern gruppiert), nicht im Buch, sodass Sicherungen und Kopien des Buches sie nicht enthalten.

<a id="tidying-the-state"></a>

### Den Zustand aufräumen

Manche Zustände verblassen, ohne dass die Geschichte es sagt: eine Stimmung, nasse Kleidung, Atemlosigkeit, eine Tasse, die noch lange nach dem Essen in der Hand ist. **Tidy the state** im Bereich Processing fragt das Modell danach. Es liest die zuletzt verarbeiteten Teile zusammen mit den aktuellen Werten der verfolgten Figuren, die in diesen Teilen vorkommen, und kann für jeden Wert Folgendes tun:

![Die Prüfung eines Aufräumens](../../images/plugin-statetracker-tidy-review.png)

- ihn **streichen**: Er trifft nicht mehr zu oder ist es nicht mehr wert, behalten zu werden;
- ihn **aktualisieren**: Die Teile zeigen, dass er sich weiterentwickelt hat (aus der Wut ist Erleichterung geworden);
- Listeneinträge **zusammenführen**, die dasselbe meinen (*Seil* und *Seilrolle*).

Werte, die es nicht erwähnt, bleiben, wie sie sind, ebenso gesperrte Werte. Jede Änderung wird begründet. Ein Wert, den das Aufräumen schreibt (eine Aktualisierung oder Zusammenführung), wird mit *by the tidy* und dem letzten gelesenen Teil gekennzeichnet, da die Geschichte ihn nicht ausgesprochen hat; wenn Sie ihn bearbeiten, wird er zu Ihrem. Sie prüfen das Ergebnis wie bei jedem anderen Durchlauf (oder es wird sofort angewendet, wenn **Ask before applying** ausgeschaltet ist). Ein Wert, den das Aufräumen beendet, wandert als *tidied* in den Verlauf, und **Reprocess from here** beim letzten Teil, der vor dem Aufräumen gelesen wurde, macht das rückgängig. Figuren, die in den letzten Teilen nicht vorkommen, bleiben unangetastet, sodass ein Seil, das jemand trägt, der seit zwanzig Kapiteln nicht mehr aufgetreten ist, erhalten bleibt.

Ist **Tidy automatically** eingeschaltet (die Voreinstellung), läuft das Aufräumen auch von selbst am Ende eines Durchlaufs, der seine Änderungen ohne Nachfrage anwendet, sobald seit dem letzten Aufräumen **Tidy after this many parts** Teile (standardmäßig 10) gelesen wurden. Ein Durchlauf, den Sie prüfen, startet nie ein Aufräumen, damit Ihnen keine zweite Prüfung aufgezwungen wird.

In den Einstellungen (das Zahnrad):

- **Process new parts automatically**: Wenn ein Teil endgültig ist, liest ihn das Modell (spätestens vor der nächsten Generierung). Ist **Ask before applying** eingeschaltet, wird er erst gelesen, wenn Sie **Process now** drücken: Mitten im Schreiben wird Ihnen nie eine Prüfung aufgezwungen.
- **Ask before applying**: Ausgeschaltet werden die Änderungen sofort angewendet und im Protokoll festgehalten (siehe unten).
- **Parts per run**: wie viele Teile eine Anfrage liest.
- **Tidy automatically** und **Tidy after this many parts**: siehe [Den Zustand aufräumen](#tidying-the-state). Das Aufräumen liest außerdem ebenso viele der zuletzt verarbeiteten Teile.
- **Lorebook for the model**: die Einträge, die von den Teilen aktiviert werden (Voreinstellung), das ganze Lorebook oder nichts davon.
- **Model for the extraction** und **Protocol for the extraction**: Leer bedeutet das Modell des Buches.
- **Use these settings for new books** speichert die Einstellungen dieses Buches (Modell und Protokoll eingeschlossen, die Trennzeichen bleiben beim Buch) als diejenigen, mit denen ein Buch beginnt, in dem der State Tracker noch nie verwendet wurde. **Forget the settings for new books** kehrt zu den eingebauten Einstellungen zurück. Bücher, die den Tracker bereits verwenden, behalten ihre eigenen Einstellungen.
## Prompts

Die Systemnachricht für das Auslesen (**State extraction prompt**) und die für das Aufräumen (**State tidy prompt**) sind
[vererbte Einstellungen](../books/prompts.md#inherited-settings): Ein Buch verwendet seine eigene, sonst die des nächsten übergeordneten Ordners, der eine festlegt,
sonst deine, sonst den eingebauten Text in deiner Prompt-Sprache (der englische wurde mit einem echten Modell getestet).

Lege sie im Tab *Prompts* des Buchs unter *Extension Settings* fest, im Dialog eines Ordners oder für alle deine Bücher unter
*Settings → Extension Settings → State Tracker* (ein leeres Feld zeigt den eingebauten Text in Grau). Behalte das JSON-Antwortformat des
eingebauten Textes bei: Das Plugin liest die Antwort anhand dieses Formats. Die Regeln der [Story-Uhr](#the-story-clock) fügt das Plugin
nach dem Prompt für das Auslesen hinzu, wenn das Buch die Zeit verfolgt, dein Prompt braucht sie also nicht.

<a id="in-the-prompt"></a>

## Im Prompt

Die Zahnrad-Schaltfläche enthält die Einstellungen des Buchs:

- **In prompt** fügt den Zustand der verfolgten Figuren der Szene in den Prompt jeder Generierung ein (das Zahnrad wird
  grün, solange die Option eingeschaltet ist).
- **Depth** und **Role** legen fest, wohin er kommt, wie bei der Author's Note: *Depth* ist die Anzahl der Nachrichten danach (0 nach den
  Anweisungen des Zuges, 1 direkt davor).
- **Name separators** legen fest, wie das Feld *Present Characters* aufgeteilt wird (standardmäßig `,` `;` `/` `|` und Zeilenumbrüche). Anmerkungen in
  Klammern werden ignoriert, sodass `Mara (asleep), Fiora` beide findet.

Der Prompt erhält die Figuren der Szene, zu denen es etwas zu sagen gibt:

```
The current state of the characters of this scene. Keep to it; it changes only when the story changes it:

Fiora:
- Wearing: torn green cloak, leather boots
- Weapon at hand: none
- Carrying: rope; lantern
```

Denselben Text kannst du mit dem Makro
{%{`{{command::state-tracker-block::{{presentCharacters}}}}`}%} an beliebiger Stelle in eine Vorlage setzen (als Argument funktioniert jede Liste von Namen). Das Makro gibt den
Zustand aus, egal ob **In prompt** eingeschaltet ist oder nicht. Schalte die Option also aus, wenn du das Makro verwendest, sonst bekommt das Modell den Zustand doppelt.

<a id="commands"></a>

## Befehle

Für die Befehlsleiste und für Agenten:

| Befehl | Was er tut |
|---|---|
| `state-status` | Die Einstellungen, die Kategorien des Buchs und die von deinen, von denen es keine Kopie hat. |
| `list-state-characters` | Die verfolgten Figuren mit ihren Kategorien. |
| `track-state-character` | Beginnt, eine Figur zu verfolgen: Name, Aliasse, Kategorien nach Namen. |
| `stop-tracking-state-character` | Beendet das Verfolgen einer Figur und löscht ihren Zustand (fragt vorher nach). |
| `list-character-state` | Die Werte einer Figur, aktuelle und frühere, nummeriert. |
| `set-character-state` | Setzt einen Wert: Figur, Kategorie, Text. |
| `remove-character-state` | Entfernt einen Wert anhand seiner Nummer: Er wandert in den Verlauf. |
| `state-tracker-block` | Der Text des Prompts für eine Liste von Figuren (das Makro). |
| `state-process` | Lässt das Modell die nächsten Teile lesen und wendet die Änderungen an; mit `ask true` gibt der Befehl sie stattdessen nummeriert zurück. |
| `apply-state-changes` | Wendet die Änderungen an, die `state-process` oder `state-tidy` zurückgegeben hat, alle oder die angegebenen Nummern. |
| `set-story-time` | Setzt die Story-Zeit nach einem verarbeiteten Teil von Hand (Tag, Tageszeit, Datum); ohne diese Angaben entfernt der Befehl den Fixpunkt. |
| `state-tidy` | Lässt das Modell die verblassten Werte verwerfen, aktualisieren oder zusammenführen; mit `ask true` gibt der Befehl die Änderungen stattdessen nummeriert zurück. |
| `state-reprocess` | Nimmt zurück, was aus einem Teil und den späteren ausgelesen wurde (fragt vorher nach). |
| `state-set-start` | Legt den Teil fest, bei dem das Auslesen beginnt. |
