---
label: Wissens-Tracker
order: 11
---

# Wissens-Tracker

Der Wissens-Tracker hält fest, was die Figuren deiner Geschichte wissen und was sie **nicht** wissen, und schreibt es in den Prompt. Ein Modell neigt dazu, eine Figur Dinge über Menschen wissen zu lassen, denen sie nie begegnet ist (ihren Namen, ihren Beruf, ihr Gesicht), es sei denn, die Anweisungen verhindern das. Mit dem Wissens-Tracker steht im Prompt für jede verfolgte Figur in der Szene, was diese Figur weiß und dass sie sonst nichts weiß.

!!!
Du bestimmst, wer verfolgt wird. Nur die Figuren, die du im Tab hinzufügst, werden dem Modell beschrieben, und zwar nur, solange sie zu den *anwesenden Figuren* des Abschnitts gehören, der gerade geschrieben wird. Aus dem Geschichtstext wird nichts erraten.
!!!

<a id="the-knowledge-tab"></a>

## Der Tab „Knowledge“

Die linke Seitenleiste des [Story-Editors](../books/story-editor.md) erhält neben *Outline* einen Tab **Knowledge**. Alles wird im Buch gespeichert, sobald du etwas änderst.

![Der Tab „Knowledge“](../../images/plugin-knowledgetracker.png)

**Eine Figur verfolgen** fragt nach einem **Namen** und optional nach **Aliasen**: den anderen Namen, unter denen die Figur im Feld *Anwesende Figuren* eines Abschnitts steht, durch Kommas getrennt. Ein Name oder Alias kann nur zu einer verfolgten Figur gehören.

**Aus dem Figuren-Tracker importieren** (das Personen-Symbol neben **Eine Figur verfolgen**) beginnt, Figuren aus dem [Character Tracker](character-tracker.md) desselben Buchs zu verfolgen. Es listet die Figuren auf, die das Buch noch nicht verfolgt (weder als Name noch als Alias), mit ihren Taglines, alle angehakt; entferne das Häkchen bei denen, die du auslassen möchtest, und klicke auf **Importieren**. Es werden nur die Namen übernommen: Tagline und Notiz beschreiben eine Figur, sie sind nichts, was sie weiß. Mit **Their relationships count as meetings** hat eine importierte Figur die Personen getroffen, mit denen sie im Character Tracker verbunden ist (sie werden in ihre Liste **Ist begegnet** eingetragen, als hättest du sie selbst geschrieben, sodass die Verarbeitung sie behält).

**Wer ist wem begegnet** (das Handschlag-Symbol neben dem Import) legt die Begegnungen zwischen verfolgten Figuren auf einmal fest, ohne dass du Namen schreiben musst. Wähle links eine Figur; rechts hat jede andere verfolgte Figur ein Kontrollkästchen, das angehakt ist, wenn die gewählte Figur ihr begegnet ist. Setze ein Häkchen, um die Begegnung hinzuzufügen, und nimm es weg, um sie zu entfernen; jede Änderung wird sofort gespeichert, und die Karten zeigen sie, wenn du das Fenster schließt. Eine Begegnung gilt nur in einer Richtung: Wenn du Thomas bei Fiora anhakst, ist Fiora bei Thomas nicht angehakt, es sei denn, **Mutual** ist angehakt: Dann wird jedes Anhaken oder Abhaken auf beiden Seiten gleichzeitig vorgenommen, was schneller geht, wenn die beiden sich schon kennen (es gilt für die Änderungen, die du vornimmst, während es angehakt ist, nicht für bereits festgelegte Begegnungen). Eine angehakte Begegnung gilt als deine eigene (die Verarbeitung behält sie); eine, die du abhakst, die aber aus der Geschichte hervorgeht, kommt zurück, wenn dieser Abschnitt erneut gelesen wird. Dafür braucht es mindestens zwei verfolgte Figuren.

Öffne eine Figur mit dem Pfeil auf ihrer Karte, um zu sehen, was sie weiß:

| | |
|---|---|
| **Weiß** (grün) / **Weiß nicht** (rot) | Ein kurzer Satz über beliebige Dinge: eine Person, einen Ort, ein Geheimnis, ein Ereignis (*Peter weiß von dem Komplott gegen den Herzog*, *Fiora weiß nicht, dass Thomas ihr Vater ist*). Schreibe ausdrücklich auf, was eine Figur **nicht** weiß, denn das beachtet das Modell. |
| Die Reihenfolge und **#12** | Das neueste Wissen steht oben (altes Wissen ebenfalls). Ein Eintrag, den das Modell erfahren hat, endet mit der kleinen Nummer des Abschnitts, in dem er erfahren wurde (**#12**): Ein Klick scrollt die Geschichte zu diesem Abschnitt und lässt ihn aufblitzen (auf dem Smartphone wird zuerst die Seitenleiste geschlossen). Von dir geschriebene Einträge haben keine Nummer, ebenso wenig solche, deren Abschnitt nicht auf dem aktiven Zweig liegt (ein anderer Zweig, oder der Abschnitt wurde gelöscht). |
| **Wissen hinzufügen** | Fügt einen Eintrag hinzu, sofort aktiv. Beschränke dich auf **einen Gedanken**: Ein Eintrag, der zwei Dinge sagt (*weiß nicht, wer Thomas ist, ist ihm nie begegnet*), wird zurückgezogen, sobald eines davon nicht mehr stimmt. Mit der Schaltfläche **Bearbeiten** änderst du den Text und die Art. |
| **Zurückziehen** (der Kreis mit Schrägstrich) | Der Eintrag stimmt nicht mehr (*ist Thomas nicht begegnet*, nachdem sie sich begegnet sind). Er wird nicht gelöscht: Er wird zu *altem Wissen* und nicht mehr an das Modell gesendet. |
| **Sperren** (das Vorhängeschloss, bei Einträgen, die das Modell erfahren hat) | Der [Aufräumdurchgang](#tidying-the-knowledge) sieht einen gesperrten Eintrag nie: Nutze das für alles, was bleiben muss, einen Verrat, ein Geheimnis. Die Geschichte kann einem gesperrten Eintrag trotzdem widersprechen (eine Figur, die ihr Gedächtnis verliert): Dann zieht das Lesen der Geschichte ihn wie gewohnt zurück. |
| **Löschen** | Entfernt einen Eintrag endgültig, nach einer Rückfrage. Zurückziehen behält ihn, nimm es also im Zweifel. |
| **Elemente auswählen** (neben **Wissen hinzufügen**) | Viele Einträge schnell löschen: Jeder Eintrag der Figur, auch alte, erhält ein Kontrollkästchen. **Alle auswählen** / **Auswahl aufheben** hakt alle an oder entfernt alle Häkchen, **Delete selected (n)** entfernt die angehakten endgültig nach einer einzigen Rückfrage, **Abbrechen** verlässt die Auswahl. |
| **Ist begegnet** | Die Personen, denen die Figur begegnet ist, von der [Verarbeitung](#processing) notiert. Die Verarbeitung kann einen Namen notieren, der keine Person ist (eine Notiz im Feld der anwesenden Figuren): Öffne **Bearbeiten** und ändere die Liste **Ist begegnet**, ein Name nach dem anderen, durch Kommas getrennt. Die Namen, die du schreibst, bleiben bestehen, wenn die Geschichte erneut gelesen wird; einer, den du entfernst, kommt nur zurück, wenn der Abschnitt, in dem er gesehen wurde, erneut gelesen wird. |
| **Old knowledge (n)** | Standardmäßig eingeklappt. Jeder alte Eintrag sagt, warum er alt ist: *zurückgezogen* (mit der Nummer des Abschnitts, dessen Lesen ihn zurückgezogen hat, wenn es das Modell war), *abgelehnt* in einer Überprüfung oder *aufgeräumt*. Er kann **kopiert**, **bearbeitet**, **wiederhergestellt** (er ist von nun an wieder aktiv) oder gelöscht werden. |

<a id="mass-changes"></a>

### Massenänderungen

Die Schaltfläche **Massenänderungen** (das Listen-Symbol neben **Eine Figur verfolgen**) öffnet ein Fenster mit jeder verfolgten Figur und allen ihren Einträgen, auch den alten, in einem Raster mit Kontrollkästchen: die Art, der Text, der Zustand (*Aktiv* oder alt: *zurückgezogen*, *in einer Überprüfung abgelehnt*, *aufgeräumt*), die Herkunft (*Anfangszustand*, *Von Hand geschrieben*, *Aus der Geschichte erfahren*) und der Abschnitt, in dem er erfahren wurde. Hake Einträge in beliebig vielen Rastern an (das Kästchen in der Kopfzeile eines Rasters hakt alle seine Einträge an, **Alle auswählen** / **Auswahl aufheben** in der unteren Leiste alle Einträge aller Figuren), dann:

| | |
|---|---|
| **Retract selected (n)** | Die angehakten aktiven Einträge werden zu altem Wissen, so wie **Zurückziehen** es bei einem einzelnen tut. |
| **Restore selected (n)** | Die angehakten alten Einträge sind von nun an wieder aktiv. |
| **Delete selected (n)** | Entfernt die angehakten Einträge endgültig, nach einer Rückfrage. |
| **Copy selected (n)** | Kopiert die angehakten Einträge aller Figuren, um sie bei einer anderen Figur einzufügen. |
| **Paste (n)** (in der Kopfzeile jeder Figur) | Fügt die kopierten Einträge dieser Figur hinzu. Ein eingefügter Eintrag gilt als von Hand geschrieben (ein anfänglicher bleibt anfänglich) und behält seine Art, seine Sperre und ob er alt ist; einer, den die Figur schon hat (gleiche Art und gleicher Text), wird übersprungen. Die kopierten Einträge bleiben bis zum nächsten Kopieren erhalten, auch nach dem Schließen des Fensters, sodass sie bei mehreren Figuren eingefügt werden können. |

Die Zahlen auf den Schaltflächen sagen, wie viele der angehakten Einträge die jeweilige Aktion ändert. Die Häkchen bleiben nach einer Änderung bestehen, sodass zurückgezogene Einträge anschließend gelöscht werden können.

**Als JSON exportieren** (oben im Fenster) lädt die verfolgten Figuren des Buchs (Namen, Aliase, Einträge mit Art, Zustand, Herkunft und Sperre, die Personen, denen sie begegnet sind) als Datei herunter; nichts von der Verarbeitung, sodass sie zu jedem Buch passt. **Aus JSON importieren** liest eine solche Datei in das Buch ein und fügt nur hinzu: Eine Figur, deren Namen das Buch schon verfolgt (als Name oder Alias), erhält die Aliase, Einträge und getroffenen Personen, die sie noch nicht hat (ein Eintrag mit gleicher Art und gleichem Text wird übersprungen), die anderen werden zu neuen verfolgten Figuren; ein Alias, den eine andere Figur schon hat, wird weggelassen. Ein importierter Eintrag hat keinen Abschnitt dieses Buchs hinter sich, sodass ein erneutes Verarbeiten ihn nie verwirft: Einer, den das Modell erfahren hat, gilt als von Hand geschrieben, ein alter bleibt alt. Die Meldung nach dem Import sagt, wie viele Figuren hinzugefügt oder aktualisiert wurden und wie viele Einträge hinzugefügt wurden oder schon vorhanden waren.
<a id="what-goes-into-the-prompt"></a>

## Was in den Prompt gelangt

Für jede verfolgte Figur, die zu den anwesenden Figuren gehört, erhält der Prompt einen Block wie diesen:

```
What the characters of this scene know. A character acts only on the knowledge listed for it:

Fiora knows: Mara, a courier of the Guild of Lamps and the sister of her friend Nell; she owes the Guild of Lamps forty crowns.
Fiora does not know: that her father is alive, or that Thomas is her father.
Fiora has met: Mara.
Fiora is currently with: Mara, Thomas.
Fiora has never met or heard of anyone else in this story and knows nothing else of its secrets, plans or events.
```

Es werden nur aktive Einträge gesendet. Die letzte Zeile (die Zeile der **geschlossenen Welt**) verhindert, dass das Modell der Figur Wissen andichtet, das sie nicht haben kann. Sie betrifft das, was die Geschichte erzählt (Personen, Orte, Geheimnisse, Pläne, Ereignisse), nicht das, was ein Mensch dieser Welt ohnehin weiß; eine Figur kennt also weiterhin ihre eigene Stadt. Du kannst diese Zeile in den Einstellungen ausschalten. Eine verfolgte Figur, die nicht anwesend ist, bekommt gar nichts, nicht einmal eine Zeile, die besagt, dass sie etwas nicht weiß.

<a id="who-is-present"></a>

### Wer anwesend ist

Der Block wird aus dem Feld **Anwesende Figuren** des Abschnitts erstellt. Das Feld ist freier Text und wird deshalb großzügig gelesen:

- Text in Klammern wird ignoriert: `Tomáš (tired), Mizuki` ist Tomáš und Mizuki;
- die Namen werden an den **Trennzeichen** getrennt (Standard: `,` `;` ein Zeilenumbruch, `/`, `|`, `、` `，` `；`);
- was nach ` - ` oder `:` steht, ist eine Anmerkung und wird verworfen (`Mara - wounded`);
- Groß- und Kleinschreibung, Akzente und ein vorangestelltes *the* spielen keine Rolle;
- ein Name muss **als Ganzes** passen: *Maras Bruder* ist nicht *Mara*. Nutze die Aliasse, wenn eine Figur auf mehrere Arten geschrieben wird. Der Grund: Ein verpasster Treffer kostet einen Block, ein falscher Treffer dagegen würde eine Figur beschreiben, die gar nicht in der Szene ist.

Das Feld *Point of View* wird nicht für sich allein gelesen, trage die Erzählperspektive-Figur also zusätzlich unter den anwesenden Figuren ein.

<a id="processing"></a>

## Verarbeitung

Das Plugin folgt der Geschichte. Die **Verarbeitung** liest die Abschnitte des aktiven Zweigs der Reihe nach, ab dem **Startpunkt**, und führt einen **Cursor** (der zuletzt gelesene Abschnitt). Ohne das Modell hält sie fest, wer wem begegnet ist: Eine verfolgte Figur ist jedem Namen begegnet, der zusammen mit ihr im Feld der anwesenden Figuren steht, und der Block listet diese auf. Mit dem Modell findet sie zusätzlich, was die Figuren **erfahren** haben (siehe [Lesen, was die Figuren erfahren](#reading-what-the-characters-learn)).

![Das Verarbeitungsfenster](../../images/plugin-knowledgetracker-processing.png)

Das Panel oben im Tab zeigt, wo die Verarbeitung steht. Es lädt sich von selbst neu, wenn ein neuer Abschnitt final ist (nach der automatischen Annotation und Überarbeitung, falls das Buch sie hat). Wenn du Abschnitte auf andere Weise hinzufügst, bearbeitest oder löschst, klicke auf **Aktualisieren** (die Pfeile neben dem Zahnrad), um die Geschichte neu zu lesen. Es enthält:

- **Jetzt verarbeiten**: liest die Abschnitte, die noch nicht verarbeitet sind.
- **Nächsten Abschnitt verarbeiten**: liest nur den ersten noch nicht verarbeiteten Abschnitt, Schritt für Schritt (mit dem Modell: eine Anfrage für diesen Abschnitt, unabhängig davon, was *Abschnitte je Lauf* vorgibt). Damit kannst du die Einstellungen ausprobieren oder ansehen, was das Modell in einem einzelnen Abschnitt findet. Der Befehl `knowledge-process` mit `parts` auf 1 tut dasselbe.
- **Startpunkt**: der Abschnitt, bei dem die Verarbeitung beginnt (standardmäßig *Anfang des Buchs*). Abschnitte davor werden nie gelesen. Verschiebst du ihn nach hinten, werden die Abschnitte ab dem neuen Start erneut gelesen; verschiebst du ihn nach vorn, bleibt das bereits Gelesene erhalten.
- **Verarbeitete Abschnitte**: die zuletzt gelesenen Abschnitte. Ein Abschnitt, dessen Text sich **seit der Verarbeitung geändert hat** (du hast ihn bearbeitet oder neu überarbeitet), wird markiert; deswegen wird nichts von selbst neu verarbeitet. Die Schaltfläche in einer Zeile, **Ab hier neu verarbeiten**, nimmt zurück, was aus diesem und den späteren Abschnitten stammt (von Hand geschriebene Einträge und Rücknahmen bleiben), und liest sie erneut.

Wenn du die Liste der Figuren so weit nach unten scrollst, dass diese Schaltflächen aus dem Blick geraten, werden **Jetzt verarbeiten**, **Nächsten Abschnitt verarbeiten** und **Wissen aufräumen** auch in der Leiste oben im Tab angeboten, sodass du verarbeiten kannst, ohne wieder nach oben zu scrollen.

Was das Plugin von selbst tut, wenn **Neue Abschnitte automatisch verarbeiten** eingeschaltet ist (standardmäßig ist es aus):

- Bevor eine Generierung beginnt, werden die seit dem letzten Mal geschriebenen Abschnitte verarbeitet, damit der Prompt weiß, wer wem begegnet ist. Ein Abschnitt, der gerade durch *Neu generieren* oder einen Swipe ersetzt wird, bleibt unberührt. Mit dem Modell wird nur dann mit dem Modell gelesen, wenn **Vor dem Anwenden fragen** ausgeschaltet ist (siehe unten); andernfalls wird nur festgehalten, wer wem begegnet ist, und was das Modell findet, startest du im Tab, weil dir mitten in einer Generierung nie eine Prüfung aufgezwungen wird.
- Wird ein Abschnitt **neu generiert** und der neue Text trifft ein, wird zurückgenommen, was aus dem alten Text gelernt wurde.
- Wenn du **swipst** oder zu einem anderen Zweig wechselst, springt der Cursor zurück zum letzten Abschnitt, den beide Zweige gemeinsam haben.
<a id="reading-what-the-characters-learn"></a>

## Lesen, was die Figuren erfahren

Aktiviere in den Einstellungen **Mit dem Modell lesen, was die Figuren erfahren**. Dann fragt **Jetzt verarbeiten** das Modell für die nächsten
Abschnitte der Geschichte, was jede verfolgte Figur, die darin vorkommt, **erfahren hat**: was sie gesehen, gehört, gelesen oder erzählt bekommen hat. Außerdem
sagt es, welche Einträge die Geschichte **widerlegt** (*hat Thomas nie getroffen*, nachdem sie sich begegnet sind). Die Anfrage enthält die Abschnitte (mit
ihrer Erzählperspektive und den anwesenden Figuren), was jede verfolgte Figur im Moment weiß und, je nach deiner Wahl, das Lorebook. Das Modell
soll weglassen, was ein Mensch aus dieser Welt ohnehin weiß (wer der König ist) und was sich aus der Figur selbst ergibt
(eine Sukkubus weiß, dass sie einen Schwanz hat), und nichts melden, dessen es sich nicht sicher ist. Eine verfolgte Figur, die in
keinem der Abschnitte vorkommt, wird gar nicht erst befragt.

Jeder Lauf ist eine Anfrage an das Modell. Wenn **Jetzt verarbeiten** mehr als drei davon bräuchte (ein langes Stück Geschichte,
das noch nicht verarbeitet wurde, oder ein niedrig eingestellter Wert bei **Abschnitte je Lauf**), sagt es dir zuerst, wie viele Abschnitte und Anfragen das sind und
ungefähr wie viel Text durch das Modell geht, und beginnt erst, wenn du bestätigst. Jede Anfrage enthält außerdem die
Anweisungen, das Lorebook und das Wissen der Figuren, die tatsächlichen Kosten liegen also höher als beim Text allein.

Wenn **Vor dem Anwenden fragen** ausgeschaltet ist, werden die Änderungen sofort angewendet, und jede wird im Protokoll **Applied
automatically** im Bereich „Processing“ des Tabs festgehalten: wer was bekommen oder verloren hat, aus welchem Abschnitt. Im Protokoll ist nichts
bearbeitbar, aber jede Zeile hat einen Button **Revert**: Ein hinzugefügter Eintrag wird abgelehnt (er bleibt unter *Old knowledge*, so wie ein abgelehnter
Zusatz in der Prüfung), ein zurückgezogener Eintrag wird wieder aktiv. Eine Zeile, deren Eintrag du seither von Hand bearbeitet, gelöscht oder zurückgezogen hast,
bleibt unberührt. Das Protokoll behält die letzten 200 Änderungen.

<a id="returning-to-an-earlier-point"></a>

### Zu einem früheren Zeitpunkt zurückkehren

Vor jedem Lauf, der das Wissen verändert (ein Lauf des Tabs mit oder ohne Prüfung, das automatische Lesen neuer Abschnitte, die
Befehle `knowledge-process` und `knowledge-tidy`, eine Aufräumaktion und ein Lesen ohne das Modell), legt der Tracker einen **Checkpoint** an: den
gesamten Zustand seiner Figuren, wie der Lauf ihn vorgefunden hat, samt der Stelle, bis zu der gelesen wurde (*Anfang des Buchs* vor dem ersten Lauf).
**Checkpoints** im Bereich „Processing“ listet sie auf, die neuesten zuerst: den Abschnitt, bis zu dem der Tracker gelesen hatte, die Uhrzeit, welche Art von Lauf
danach kam und wie viel er hinzugefügt und zurückgezogen hat. Es werden nur Checkpoints aufgelistet, deren Abschnitt auf dem aktiven Zweig liegt.

**Return to this point** in einer Zeile macht diesen Lauf und alle danach rückgängig: Die Figuren und ihr Wissen, die verarbeiteten
Abschnitte und das Protokoll der automatischen Änderungen entsprechen dem Checkpoint, und der nächste Lauf liest die Abschnitte nach dessen Abschnitt erneut,
auch die des rückgängig gemachten Laufs. Deine Einstellungen und der Startpunkt bleiben so, wie sie jetzt sind. Es fragt vorher nach, denn alles, was
nach dem Checkpoint erfahren wurde, wird rückgängig gemacht, auch die Änderungen, die du seitdem von Hand vorgenommen hast. Was der Tracker hatte, wird als Checkpoint
aufbewahrt (*before a return to a checkpoint*), sodass du dorthin zurückkehren kannst. Nutze es, wenn ein Lauf oder eine Reihe von Läufen danebenging, oder nachdem du
ein älteres Backup des Buchs wiederhergestellt hast und der Tracker ab einem Punkt aufholen soll, dem du vertraust.

Der Tracker behält die letzten 20 Checkpoints eines Buchs und immer den vor dem letzten Lauf, egal wie viele Anfragen dieser Lauf
gebraucht hat (ein langer Lauf legt vor jeder seiner Anfragen einen Checkpoint an): Diese Zeile trägt den Hinweis *the latest run starts here*, sodass der ganze Lauf
rückgängig gemacht werden kann, auch wenn seine übrigen Checkpoints die älteren verdrängt haben. Sie werden bei deinen Dateien aufbewahrt (*Ressourcen*, nach Buch gruppiert), nicht im
Buch, daher enthalten Buch-Backups und Kopien sie nicht.

Wenn **Vor dem Anwenden fragen** ausgeschaltet ist, wird der neue Abschnitt gelesen, sobald er endgültig ist: wenn die Generierung beendet ist oder, falls
für das Buch die automatische Annotation (und Überarbeitung) oder eine Übersetzung eingeschaltet ist, wenn diese fertig ist, sodass das Modell den Text liest, den du behältst, und arbeitet,
während du liest. Das ist ein Schritt von [dem, was auf den Abschnitt folgt](../books/story-editor.md#what-follows-a-generated-part). Die nächste Generierung findet das Wissen dann auf dem neuesten Stand vor und muss nicht warten. Was übrig bleibt (ein Lauf, den du
abgebrochen hast, ein Fenster, das du geschlossen hast), wird wie bisher vor der nächsten Generierung gelesen.

Während das Modell arbeitet, schwebt ein kleines **Fortschrittsfenster** über der Seite. Es ist **nicht modal**: Du kannst weiterlesen und
die Geschichte bearbeiten, und du kannst es an seinem Titel **ziehen**. Wenn du es schließt, wird es nur ausgeblendet, die Arbeit geht weiter (**Abbrechen** stoppt sie).

![Das Fortschrittsfenster](../../images/plugin-knowledgetracker-progress.png)

Während das Modell antwortet, zeigt das Fenster **Was das Modell schreibt**, sobald es entsteht: erst seine Überlegungen, dann die Antwort, sodass
eine lange Wartezeit bei einem langsamen Modell kein leerer Balken ist. Ist die Anfrage beendet, bleibt derselbe Text unter **Was das Modell gedacht hat** (ein
Block für jede Anfrage des Laufs, mit dem, was es geantwortet hat), auch wenn es **nichts** vorgeschlagen hat und keine Prüfung sich öffnet: Der Tab behält einen
Button **Letzter Lauf: was das Modell gedacht hat**, der das Fenster wieder öffnet, sodass du sehen kannst, warum nichts hinzugefügt wurde.

Wenn das Modell geantwortet hat, teilt das Fenster es mit und zeigt **Änderungen prüfen**; derselbe Button befindet sich im Verarbeitungsbereich
des Tabs (*3 changes to review*). **Die Prüfung öffnet sich nie von selbst.** Sie ist eine Tabelle der Änderungen, nach
Figuren gruppiert:

![Die Änderungen prüfen](../../images/plugin-knowledgetracker-review.png)

Unter der Tabelle enthält **Was das Modell gedacht hat** (zunächst eingeklappt) die Überlegungen des Modells, die seiner Antwort vorausgingen, sofern das Modell sie
mitschickt: Sie zeigen, warum eine Änderung vorgeschlagen wurde oder warum eine erwartete fehlt, sodass du die Änderung beurteilen kannst, bevor du sie anwendest. Ein Modell, das
nicht überlegt, zeigt dort nichts.

| | |
|---|---|
| Das Kontrollkästchen | Ob die Änderung angewendet wird. Zunächst sind alle markiert; jede Figur hat **Alle markieren** / **Markierung aller aufheben**. |
| **Retract** / **Add** | Eine Rücknahme macht einen Eintrag alt (er bleibt erhalten, siehe [den Tab](#the-knowledge-tab)). Eine Ergänzung ist ein neuer Eintrag, *Weiß* oder *Weiß nicht*. Der Text und die Art einer Ergänzung lassen sich vor dem Anwenden **bearbeiten**. |
| Das Zitat | Die Worte des Abschnitts, die es belegen, und in welchem Abschnitt es steht. Ein Zitat, das in diesem Abschnitt nicht gefunden wird, ist markiert: Das Modell hat es vielleicht erfunden, prüfe es, bevor du zustimmst. |

**Anwenden** wendet die markierten Änderungen an und macht weiter. **Abbrechen** beendet die ganze Reihe und ändert nichts: Dieselben Abschnitte
werden beim nächsten Mal erneut vorgeschlagen. Eine Ergänzung, deren Markierung du aufhebst, wird **als altes Wissen aufbewahrt**, samt Zitat (du kannst sie wiederherstellen);
eine nicht markierte Rücknahme lässt den Eintrag, wie er ist. Was das Modell gesagt hat, das sich nicht verwenden ließ (eine Figur, nach der nicht gefragt wurde,
ein Eintrag, den es nicht gibt, eine Änderung ohne Zitat, etwas, das die Figur schon weiß), steht unter *Weggelassen*.
Was angewendet wurde, trägt seinen Abschnitt, sodass **Ab hier neu verarbeiten** es wieder zurücknimmt. Wenn sich die Geschichte während
der Prüfung geändert hat (anderer Zweig, gelöschter Abschnitt), werden die Änderungen nicht angewendet und du verarbeitest erneut.

Abschnitte werden in **Läufen** zu je **Abschnitte je Lauf** gelesen (standardmäßig 1); ein Abschnitt, der nicht in den Kontext des Modells passt, wird
auf das gekürzt, was hineinpasst. Eine Reihe läuft Lauf um Lauf weiter, bis zum letzten abgeschlossenen Abschnitt; in einer Reihe, die dich fragt, wird ein Lauf, in dem
das Modell nichts gefunden hat, ohne Nachfrage übersprungen. Wenn **Vor dem Anwenden fragen** ausgeschaltet ist, werden die Änderungen sofort angewendet, und das
Fenster führt ein Protokoll mit einer Zeile pro Lauf.

!!!
Der Prompt wurde an einem Modell mit ein paar Szenen getestet, nicht umfassend: Er verhindert, dass Figuren erfahren, was sie nicht
wahrgenommen haben, aber prüfe, was vorgeschlagen wird, besonders bei Figuren, die in einer langen Szene vorkommen. Die Anfrage geht an das Modell,
das du unten auswählst, mit den üblichen Kosten und dem üblichen Datenschutz dieses Dienstes.
!!!
<a id="tidying-the-knowledge"></a>

## Das Wissen aufräumen

Das Modell hält fest, was jede Figur erfährt, und über eine lange Geschichte wächst die Liste, mit mehr Kleinigkeiten, als du bei jeder Anfrage an das Modell schicken möchtest. **Wissen aufräumen** (neben **Jetzt verarbeiten**, setzt die Modelleinstellung voraus) bittet das Modell, noch einmal zu lesen, was eine Figur weiß, und zwar mit den zuletzt verarbeiteten Abschnitten der Geschichte als Kontext, und

- einen Eintrag zu **streichen**, der es nicht wert ist, behalten zu werden: Nebensächlichkeiten, ein Detail einer Szene, das alle Anwesenden gesehen haben (die Geschichte enthält es ja), etwas, das spätere Ereignisse überholt haben, etwas, das dasselbe sagt wie ein anderer Eintrag;
- mehrere Einträge zur selben Sache zu **einem** zusammenzuführen, der alle Fakten behält.

Ein gestrichener oder zusammengeführter Eintrag wird nicht gelöscht: Er wird zu *Altem Wissen* und kann wiederhergestellt werden. Die Änderungen werden wie die einer Lesung geprüft (**Vor dem Anwenden fragen** entscheidet darüber) oder sofort angewendet und mit einer Schaltfläche **Revert** im Protokoll festgehalten.

Anfassen darf der Durchgang nur, was das Modell gelernt hat und was du nicht **gesperrt** hast. Die Anfangseinträge, die von dir hinzugefügten oder von Hand bearbeiteten, die gesperrten und die alten Einträge werden nie verändert (die ersten beiden Arten und die gesperrten werden dem Modell gezeigt, damit es sehen kann, was ein Eintrag doppeln würde). Ein Geheimnis, das lange kein Abschnitt erwähnt hat, ist kein Grund, es zu streichen, und der Prompt sagt das auch; im Zweifel behält das Modell den Eintrag. Eine Figur mit weniger als **Aufräumen: ab so vielen Elementen** (8) Einträgen, die das Modell gelernt hat, wird nicht aufgeräumt, und **Aufräumen: Kontextabschnitte** (10) legt fest, wie viele der zuletzt verarbeiteten Abschnitte das Modell liest.

**Automatisch aufräumen** (eine Einstellung, standardmäßig aus) startet das Aufräumen von selbst am Ende eines Laufs, dessen Änderungen ohne Nachfrage angewendet werden (**Vor dem Anwenden fragen** aus, also auch das automatische Lesen der neuen Abschnitte), sobald das Modell seit dem letzten Aufräumen **Aufräumen nach so vielen Abschnitten** (10) Abschnitte gelesen hat. Was dabei geändert wird, wird angewendet und mit einer Schaltfläche **Revert** im Protokoll festgehalten, und das Protokoll des Laufs weist darauf hin. Ein Lauf, den du prüfst, startet nie von selbst ein Aufräumen, und eine Figur mit zu wenigen Einträgen wird übersprungen, ohne das Modell zu fragen.

Dasselbe über die Befehlsleiste: `knowledge-tidy` (`ask true`, um die Änderungen als Liste zu erhalten; der geöffnete Tab zeigt dann die Schaltfläche zur Prüfung), und `lock-knowledge` / `unlock-knowledge` mit der Figur und der Nummer des Eintrags.

<a id="settings"></a>

## Einstellungen

Das Zahnrad neben *Eine Figur verfolgen*:

| Einstellung | |
|---|---|
| **Im Prompt** | Fügt den Block in den Prompt jeder Generierung ein. Die Schaltfläche wird grün, solange die Einstellung aktiv ist. |
| **Tiefe** | Wo er eingefügt wird, gezählt in Nachrichten vom Ende des Prompts: `0` nach den Anweisungen des Zuges, `1` direkt davor. Er steht nie vor dem System-Prompt. |
| **Rolle** | Ob er als *System*-, *Assistent*- oder *Benutzer*-Nachricht gesendet wird. |
| **Sagen, dass sonst nichts bekannt ist** | Die Zeile der geschlossenen Welt. |
| **Das, was die Figuren wissen, an die Anmerkung geben** | An (Standard): [Mit KI annotieren](#annotating-with-what-the-characters-know) erhält, was die verfolgten Figuren des Abschnitts wussten, als er beginnt. |
| **Neue Abschnitte automatisch verarbeiten** | Siehe [Verarbeitung](#processing). |
| **Mit dem Modell lesen, was die Figuren erfahren** | Die Verarbeitung fragt das Modell, was jede verfolgte Figur erfahren hat, und schlägt es vor. Aus (Standard): Die Verarbeitung vermerkt nur, wer wen getroffen hat, was nichts kostet. |
| **Vor dem Anwenden fragen** | An (Standard): Jeder Vorschlag wird zur Prüfung angezeigt. Aus: Er wird sofort angewendet und protokolliert. |
| **Das Modell frühere Abschnitte lesen lassen** | Beim Lesen der neuen Abschnitte darf das Modell den Abschnitt lesen, in dem ein Eintrag gelernt wurde (die Einträge sagen „learned in part 12“), um zu sehen, ob das, was es liest, ihn bestätigt, wiederholt oder ihm widerspricht: zum Beispiel Gehörtes, das nun mit eigenen Augen gesehen wird. Höchstens 5 Lesevorgänge je Abschnitt und Anfrage, der Text eines langen Abschnitts wird auf das gekürzt, was in den Kontext passt, und die Prüfung zeigt, welche Abschnitte es gelesen hat. Jeder Lesevorgang ist eine weitere Runde zum Modell, deshalb ist die Einstellung standardmäßig aus. Ein Modell, das keine Funktionen aufrufen kann, liest die Anfrage wie bisher. |
| **Abschnitte je Lauf** | Wie viele Abschnitte eine Anfrage liest. Mehr ist günstiger, ergibt aber eine längere Antwort und eine schwierigere Prüfung. |
| **Automatisch aufräumen**, **Aufräumen nach so vielen Abschnitten** | Das Aufräumen läuft von selbst am Ende eines Laufs, der seine Änderungen ohne Nachfrage anwendet, jeweils nach so vielen Abschnitten (10). Standardmäßig aus. |
| **Aufräumen: Kontextabschnitte** | Wie viele der zuletzt verarbeiteten Abschnitte der Aufräumdurchgang liest (10). |
| **Aufräumen: ab so vielen Elementen** | Eine Figur mit weniger Einträgen, die das Modell gelernt hat (und die nicht gesperrt sind), wird nicht aufgeräumt (8). |
| **Lorebook für das Modell** | *Einträge, die die Abschnitte aktivieren* (Standard: die Einträge, die eine Generierung für diese Abschnitte verwenden würde), *Das gesamte Lorebook* (jeder Eintrag; wenn es nicht in den Kontext passt, werden die aktivierten gesendet und der Hinweis sagt es) oder *Kein Lorebook*. |
| **Model / Protocol for the extraction** | Leer: das Modell des Buchs. Dafür genügt ein günstigeres Modell, und auf einem Server, der einen Prompt-Cache hält, verhindert ein eigenes Modell, dass er ersetzt wird. |
| **Trennzeichen dieses Buchs** | Wie das Feld der anwesenden Figuren in Namen aufgeteilt wird, einer pro Zeile (ein Zeilenumbruch ist `\n`). Ein Wort wie `and` trennt zwischen Leerzeichen, daher bleibt *Jack and Jill* ein Name, bis du ihn hinzufügst. |
| **Meine Trennzeichen (alle Bücher)** | Dasselbe für alle deine Bücher. Die eigenen Trennzeichen des Buchs haben Vorrang; gibt es keine von beiden, werden die eingebauten verwendet. |

**Diese Einstellungen für neue Bücher verwenden** (unter den Modelleinstellungen) speichert die Einstellungen dieses Buchs, das Lesen mit dem Modell, Modell und Protokoll eingeschlossen, als die, mit denen ein Buch beginnt, in dem der Knowledge Tracker nie benutzt wurde, sodass ein neues Buch schon ab dem ersten Lauf mit deinem Modell liest. Die Trennzeichen des Buchs bleiben bei ihm. **Einstellungen für neue Bücher vergessen** kehrt zu den eingebauten Einstellungen zurück. Bücher, die den Tracker bereits verwenden, behalten ihre eigenen Einstellungen.

## Prompts

Die Systemnachricht der Lesung (**Prompt zur Wissensextraktion**) und die des Aufräumdurchgangs (**Prompt zum Aufräumen des Wissens**) sind [vererbte Einstellungen](../books/prompts.md#inherited-settings): Ein Buch verwendet seine eigene, sonst den nächsten Ordner darüber, der eine festlegt, sonst deine, sonst den eingebauten Text, der gegen ein echtes Modell getestet wurde.

Lege sie im Tab *Prompts* des Buchs unter *Einstellungen der Erweiterung* fest, im Dialog eines Ordners oder für alle deine Bücher unter *Settings → Extension Settings → Knowledge Tracker* (leer zeigt den eingebauten Text in Grau). Behalte das JSON-Antwortformat des eingebauten Textes bei: Das Plugin liest die Antwort danach aus. Die Anweisungen für `read_part` fügt das Plugin hinzu, wenn das Modell frühere Abschnitte lesen darf, dein Prompt braucht sie also nicht.
<a id="annotating-with-what-the-characters-know"></a>

## Mit dem Wissen der Figuren kommentieren

Der Block oben hindert das Modell daran, eine Figur allwissend werden zu lassen, *während es schreibt*. Dieselben Aufzeichnungen helfen auch, die Ausrutscher zu finden, die sich trotzdem eingeschlichen haben. Wenn ein Modell [einen Abschnitt kommentiert](../books/annotations.md#letting-a-model-annotate) (**Mit KI kommentieren**, ein Bereich von Abschnitten, die automatische Kommentierung, `/generate-annotation`), teilt der Tracker ihm mit, was die verfolgten Figuren dieses Abschnitts wussten, **als der Abschnitt beginnt**, und der Editor markiert eine Figur, die etwas sagt, denkt oder tut, was sie nicht wissen kann: *Fiora begrüßt Thomas mit Namen; den Aufzeichnungen zufolge ist sie ihm nie begegnet.* Die Anmerkung nennt den Fakt.

- **Die Fakten sind die des Abschnitts, nicht die vom Ende des Buches.** Was eine Figur in einem späteren Abschnitt erfahren hat, ist noch nicht bekannt; ein Eintrag, den ein späterer Abschnitt zurücknimmt, war noch wahr. Was der Abschnitt selbst bringt (was man erfährt, wem man begegnet, was in ihm aufhört wahr zu sein), wird gesondert aufgeführt, damit die erste Hälfte des Abschnitts nicht gegen die zweite geprüft wird.
- **Welche Figuren.** Die verfolgten, die zu den *Anwesenden Figuren* des Abschnitts gehören, seine Erzählperspektive sind oder in seinem Text genannt werden (als ganzes Wort, ohne Beachtung der Groß- und Kleinschreibung, auch Aliasse).
- **Einträge, die an keiner Stelle Fakten sind,** bleiben außen vor: die, die du von Hand zurückgenommen hast, die, die der Aufräumdurchgang verworfen hat, und die, die du in einer Prüfung abgelehnt hast.
- **Nur das Aufgezeichnete.** Dem Modell wird gesagt, dass etwas, das die Aufzeichnungen nicht nennen, kein Fakt ist; es markiert also keine Figur wegen etwas, wovon der Tracker schlicht nie gehört hat. *Sagen, dass sonst nichts bekannt ist* fügt außerdem „(nobody else)“ zu der Angabe hinzu, wem eine Figur begegnet ist.
- Wenn ein Abschnitt vor dem geprüften vom Tracker nicht gelesen wurde, weisen die Fakten darauf hin: Was die Figuren dort erfahren haben, fehlt, und **Jetzt verarbeiten** liefert zuerst eine bessere Prüfung.
- Die Fakten kosten Tokens in der Anfrage der Kommentierung, und zwar nur für die Abschnitte, die eine verfolgte Figur haben. Schalte sie mit **Give what the characters know to the annotation** ab.

<a id="the-block-as-a-macro"></a>

## Der Block als Makro

Anstelle der automatischen Einfügung (oder zusätzlich dazu) kannst du den Block selbst mit dem [Makro {%{`{{command::knowledge-tracker-block::<characters>}}`}%}](../templates/macros.md#commands) platzieren. Das Argument ist die Liste der Figuren der Szene, sodass eine Vorlage das Feld des Abschnitts übergeben kann:

```
{%{{{command::knowledge-tracker-block::{{presentCharacters}}}}}%}
```

Das Makro gibt den Block aus, unabhängig davon, ob **Im Prompt** eingeschaltet ist; schalte diese Option also aus, wenn du das Makro verwendest, sonst bekommt das Modell den Block doppelt. Tiefe und Rolle gelten für das Makro nicht (der Block ist Teil der Nachricht, die ihn enthält). Es gibt nichts aus, wenn keine der aufgeführten Figuren verfolgt wird. Die Antwort eines Befehlsmakros wird bei dem Abschnitt gespeichert, von dem aus der neue Abschnitt fortgesetzt wird; eine zweite Generierung vom selben Abschnitt aus sieht daher keine Änderung, die du zwischenzeitlich vorgenommen hast; eine Neugenerierung und ein Swipe fragen erneut an.

<a id="commands"></a>

## Befehle

Für die [Befehlszeile](../commands/index.md) und für Agenten:

| Befehl | |
|---|---|
| `knowledge-status` | Die Einstellungen und der Stand der Verarbeitung. |
| `list-tracked-characters`, `add-tracked-character`, `update-tracked-character`, `delete-tracked-character` | Die verfolgten Figuren, angesprochen über Name, Alias oder Nummer. |
| `list-knowledge`, `add-knowledge`, `retract-knowledge`, `restore-knowledge`, `delete-knowledge` | Die Einträge einer Figur, angesprochen über ihre Nummer in `list-knowledge`. |
| `knowledge-process` | Verarbeitet jetzt (`parts`: höchstens so viele). Bei eingeschaltetem Modell gibt `ask true` zurück, was das Modell gefunden hat, als nummerierte Änderungen, und hält sie zurück: Noch wird nichts geändert. Der geöffnete Tab Knowledge zeigt eine Schaltfläche **changes found by a command**, die die übliche Prüfung öffnet (Apply / Cancel); ein Agent wendet sie mit `apply-knowledge-changes` an. |
| `apply-knowledge-changes` | Wendet die zurückgehaltenen Änderungen an, alle oder die angegebenen Nummern (dasselbe wie **Anwenden** in der Prüfung des Tabs). |
| `knowledge-tidy` | Der Aufräumdurchgang. Mit `ask true` gibt er die Änderungen als nummerierte Liste zurück und hält sie zurück (der Tab zeigt eine Schaltfläche, um sie zu prüfen; `apply-knowledge-changes` wendet sie an). |
| `lock-knowledge`, `unlock-knowledge` | Einen Eintrag sperren (Figur, Eintragsnummer), damit der Aufräumdurchgang ihn in Ruhe lässt, oder wieder entsperren. |
| `knowledge-reprocess` | Ab einem Abschnitt neu verarbeiten (sein Handle oder seine Position); fragt vorher nach. Bei eingeschaltetem Modell setzt es nur den Stand zurück, `knowledge-process` liest die Abschnitte erneut. |
| `knowledge-set-start` | Legt den Startpunkt fest; ohne Abschnitt der Anfang des Buches. |
| `knowledge-tracker-block` | Der Block als Text, für das Makro. |

Die Befehlszeile trennt ihre Argumente an Leerzeichen: Setze eine Liste von Figuren in Anführungszeichen (`/knowledge-tracker-block "Fiora, Mara"`).

<a id="storage"></a>

## Speicherung

Alles wird mit dem Buch gespeichert (in seinen Attributen), ist also Teil der [Buch-Backups](../books/backups.md) und Kopien. Die [Checkpoints](#returning-to-an-earlier-point) sind es nicht: Sie sind Dateien von dir, die mit dem Buch verknüpft sind.
