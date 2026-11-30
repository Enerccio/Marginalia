---
label: Knowledge Tracker
order: 11
---

# Knowledge Tracker

Behält den Überblick darüber, was die Figuren deiner Geschichte wissen und was sie **nicht** wissen, und schreibt das in den Prompt. Ein Modell neigt dazu, eine Figur Dinge über Menschen wissen zu lassen, denen sie nie begegnet ist (ihren Namen, ihren Beruf, ihr Gesicht), solange die Anweisungen nicht davor schützen. Mit dem Knowledge Tracker sagt der Prompt für jede verfolgte Figur in der Szene, was diese Figur weiß und dass sie sonst nichts weiß.

!!!
Du bestimmst, wer verfolgt wird. Nur die Figuren, die du im Tab hinzufügst, werden dem Modell beschrieben, und nur solange sie zu den *present characters* des Teils gehören, der gerade geschrieben wird. Aus dem Text der Geschichte wird nichts erraten.
!!!

<a id="the-knowledge-tab"></a>

## Der Tab Knowledge

Die linke Seitenleiste des [Story-Editors](../books/story-editor.md) bekommt neben *Outline* einen Tab **Knowledge**. Alles wird im Buch gespeichert, sobald du es änderst.

![Der Tab Knowledge](../../images/plugin-knowledgetracker.png)

**Track a character** fragt nach einem **name** und optional nach **aliases**: den anderen Namen, unter denen die Figur im Feld *Present Characters* eines Teils eingetragen wird, durch Kommas getrennt. Ein Name oder Alias kann nur zu einer einzigen verfolgten Figur gehören.

**Import from the Character Tracker** (das Personensymbol neben **Track a character**) beginnt, Figuren aus dem [Character Tracker](character-tracker.md) desselben Buchs zu verfolgen. Es listet die Figuren, die das Buch noch nicht verfolgt (weder als Name noch als Alias), mit ihren Kurzbeschreibungen auf, alle angehakt. Entferne den Haken bei denen, die du weglassen willst, und drücke **Import**. Übernommen werden nur die Namen: Kurzbeschreibung und Notiz beschreiben eine Figur, sie sind nichts, was die Figur weiß. Mit **Their relationships count as meetings** hat eine importierte Figur die Personen getroffen, mit denen sie im Character Tracker in Beziehung steht (sie werden in ihre Liste **Has met** geschrieben, als hättest du sie selbst eingetragen, sodass die Verarbeitung sie behält).

**Who has met whom** (das Handschlagsymbol neben dem Import) legt die Begegnungen zwischen verfolgten Figuren auf einmal fest, ohne dass du Namen schreiben musst. Wähle links eine Figur aus; rechts hat jede andere verfolgte Figur ein Kontrollkästchen, das angehakt ist, wenn die ausgewählte Figur sie getroffen hat. Setze den Haken, um die Begegnung hinzuzufügen, entferne ihn, um sie zu löschen. Jede Änderung wird sofort gespeichert, und die Karten zeigen sie an, wenn du das Fenster schließt. Eine Begegnung gilt nur in eine Richtung: Wenn du Thomas bei Fiora anhakst, wird Fiora nicht bei Thomas angehakt, außer **Mutual** ist angehakt. Dann wird jedes Setzen oder Entfernen eines Hakens auf beiden Seiten zugleich vorgenommen, was schneller geht, wenn die beiden sich bereits kennen (das gilt für die Änderungen, die du vornimmst, während es angehakt ist, nicht für bereits festgelegte Begegnungen). Eine angehakte Begegnung zählt als deine (die Verarbeitung behält sie). Eine, deren Haken du entfernst, die aber in der Geschichte vorkommt, kehrt zurück, wenn der betreffende Teil erneut gelesen wird. Dafür braucht es mindestens zwei verfolgte Figuren.

Öffne eine Figur mit dem Pfeil auf ihrer Karte, um zu sehen, was sie weiß:

| | |
|---|---|
| **Knows** (grün) / **Does not know** (rot) | Ein kurzer Satz über irgendetwas: eine Person, einen Ort, ein Geheimnis, ein Ereignis (*Peter weiß von der Verschwörung gegen den Herzog*, *Fiora weiß nicht, dass Thomas ihr Vater ist*). Schreib ausdrücklich auf, was eine Figur **nicht** weiß, denn genau daran hält sich das Modell. |
| Die Reihenfolge und **#12** | Das neueste Wissen steht oben (auch beim alten Wissen). Ein Eintrag, den das Modell gelernt hat, endet mit der kleinen Nummer des Teils, in dem er gelernt wurde (**#12**): Ein Klick scrollt die Geschichte zu diesem Teil und lässt ihn kurz aufleuchten (auf dem Telefon wird zuerst die Seitenleiste geschlossen). Einträge, die du selbst geschrieben hast, haben keine Nummer, ebenso Einträge, deren Teil nicht auf dem aktiven Zweig liegt (ein anderer Zweig, oder der Teil wurde gelöscht). |
| **Add knowledge** | Fügt einen Eintrag hinzu, der sofort aktiv ist. Beschränke ihn auf **einen Gedanken**: Ein Eintrag, der zwei Dinge aussagt (*weiß nicht, wer Thomas ist, ist ihm nie begegnet*), wird zurückgezogen, sobald eines davon nicht mehr stimmt. Die Schaltfläche **edit** ändert den Text und die Art. |
| **Retract** (der durchgestrichene Kreis) | Der Eintrag stimmt nicht mehr (*ist Thomas nicht begegnet*, nachdem die beiden sich getroffen haben). Er wird nicht gelöscht, sondern wird zu *Old knowledge* und nicht mehr an das Modell gesendet. |
| **Lock** (das Vorhängeschloss, bei Einträgen, die das Modell gelernt hat) | Der [Aufräumdurchlauf](#tidying-the-knowledge) bekommt einen gesperrten Eintrag nie zu sehen: Nutze das für alles, was bleiben muss, einen Verrat, ein Geheimnis. Die Geschichte kann einem gesperrten Eintrag trotzdem widersprechen (eine Figur, die ihr Gedächtnis verliert): Dann zieht das Lesen der Geschichte ihn wie gewohnt zurück. |
| **Delete** | Entfernt einen Eintrag nach einer Rückfrage endgültig. Retract behält ihn, nimm also im Zweifel das. |
| **Select items** (neben **Add knowledge**) | Viele Einträge schnell löschen: Jeder Eintrag der Figur, auch jeder alte, bekommt ein Kontrollkästchen. **Select all** / **Deselect all** setzt oder entfernt alle Haken, **Delete selected (n)** entfernt die angehakten nach einer einzigen Rückfrage endgültig, **Cancel** verlässt die Auswahl. |
| **Has met** | Die Personen, denen die Figur begegnet ist, festgehalten von der [Verarbeitung](#processing). Die Verarbeitung kann auch einen Namen notieren, der keine Person ist (eine Anmerkung im Feld der anwesenden Figuren): Öffne **Edit** und ändere die Liste **Has met**, ein Name nach dem anderen, durch Kommas getrennt. Die Namen, die du schreibst, bleiben erhalten, wenn die Geschichte erneut gelesen wird; einer, den du entfernst, kehrt nur zurück, wenn der Teil, in dem er vorkam, erneut gelesen wird. |
| **Old knowledge (n)** | Standardmäßig eingeklappt. Jeder alte Eintrag gibt an, warum er alt ist: *retracted* (mit der Nummer des Teils, bei dessen Lesen er zurückgezogen wurde, falls das Modell das getan hat), bei einer Durchsicht *declined* oder *tidied*. Er kann **copied**, **edited**, **restored** (er ist dann wieder aktiv, ab jetzt) oder gelöscht werden. |

<a id="mass-changes"></a>

### Massenänderungen

Die Schaltfläche **Mass changes** (das Listensymbol neben **Track a character**) öffnet ein Fenster mit allen verfolgten Figuren und all ihren Einträgen, auch den alten, in einer Tabelle mit Kontrollkästchen: die Art, der Text, der Zustand (*Active* oder alt: *retracted*, *declined in a review*, *tidied*), die Herkunft (*Initial state*, *Written by hand*, *Learned from the story*) und der Teil, in dem der Eintrag gelernt wurde. Hake Einträge in beliebig vielen Tabellen an (das Kästchen in der Kopfzeile einer Tabelle hakt alle ihre Einträge an, **Select all** / **Deselect all** in der unteren Leiste alle Einträge aller Figuren), und dann:

| | |
|---|---|
| **Retract selected (n)** | Die angehakten aktiven Einträge werden zu altem Wissen, so wie **Retract** es bei einem einzelnen tut. |
| **Restore selected (n)** | Die angehakten alten Einträge sind wieder aktiv, ab jetzt. |
| **Delete selected (n)** | Entfernt die angehakten Einträge nach einer einzigen Rückfrage endgültig. |
| **Copy selected (n)** | Kopiert die angehakten Einträge aller Figuren, um sie bei einer anderen Figur einzufügen. |
| **Paste (n)** (in der Kopfzeile jeder Figur) | Fügt die kopierten Einträge zu dieser Figur hinzu. Ein eingefügter Eintrag zählt als von Hand geschrieben (ein anfänglicher bleibt anfänglich) und behält seine Art, seine Sperre und ob er alt ist. Einer, den die Figur schon hat (gleiche Art und gleicher Text), wird übersprungen. Die kopierten Einträge bleiben bis zum nächsten Kopieren erhalten, auch nachdem das Fenster geschlossen wurde, sodass sie bei mehreren Figuren eingefügt werden können. |

Die Zahlen auf den Schaltflächen geben an, wie viele der angehakten Einträge die jeweilige Schaltfläche ändert. Die Haken bleiben nach einer Änderung gesetzt, sodass zurückgezogene Einträge anschließend gelöscht werden können.

**Export to JSON** (oben im Fenster) lädt die verfolgten Figuren des Buchs (Namen, Aliase, Einträge mit Art, Zustand, Herkunft und Sperre sowie die Personen, denen sie begegnet sind) als Datei herunter. Von der Verarbeitung ist nichts enthalten, sodass die Datei zu jedem Buch passt. **Import from JSON** liest eine solche Datei in das Buch ein und fügt ausschließlich hinzu: Eine Figur, deren Namen das Buch bereits verfolgt (als Name oder als Alias), erhält die Aliase, Einträge und getroffenen Personen, die sie noch nicht hat (ein Eintrag mit gleicher Art und gleichem Text wird übersprungen), die anderen werden zu neuen verfolgten Figuren. Ein Alias, den bereits eine andere Figur hat, wird weggelassen. Hinter einem importierten Eintrag steht kein Teil dieses Buchs, deshalb verwirft eine erneute Verarbeitung ihn nie: Einer, den das Modell gelernt hat, zählt als von Hand geschrieben, ein alter bleibt alt. Die Meldung nach dem Import sagt, wie viele Figuren hinzugefügt oder aktualisiert wurden und wie viele Einträge hinzugefügt wurden oder bereits vorhanden waren.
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

Nur aktive Einträge werden gesendet. Die letzte Zeile (die Zeile zur **geschlossenen Welt**) hält das Modell davon ab, der Figur Wissen zu geben, das sie nicht haben kann. Sie bezieht sich auf das, was die Geschichte erzählt (Personen, Orte, Geheimnisse, Pläne, Ereignisse), nicht auf das, was ein Mensch dieser Welt ohnehin weiß. Eine Figur kennt also weiterhin ihre eigene Stadt. Du kannst die Zeile in den Einstellungen abschalten. Eine verfolgte Figur, die nicht anwesend ist, bekommt gar nichts, nicht einmal eine Zeile, die besagt, dass sie nichts weiß.

<a id="who-is-present"></a>

### Wer anwesend ist

Der Block wird anhand des Feldes **Present Characters** des Teils erstellt. Das Feld ist ein Freitextfeld und wird deshalb großzügig ausgelegt:

- Text in Klammern wird ignoriert: `Tomáš (tired), Mizuki` sind Tomáš und Mizuki;
- die Namen werden an den **Trennzeichen** getrennt (Standard: `,` `;` ein Zeilenumbruch, `/`, `|`, `、` `，` `；`);
- was nach ` - ` oder `:` steht, ist eine Anmerkung und wird weggelassen (`Mara - wounded`);
- Groß- und Kleinschreibung, Akzente und ein vorangestelltes *the* spielen keine Rolle;
- ein Name muss **als Ganzes** übereinstimmen: *Maras Bruder* ist nicht *Mara*. Verwende die Aliasnamen, wenn eine Figur auf mehr als eine Weise geschrieben wird. Der Gedanke dahinter: Ein verpasster Treffer kostet einen Block, während ein falscher Treffer eine Figur beschreiben würde, die gar nicht in der Szene ist.

Das Feld *Point of View* wird nicht eigens ausgewertet. Trage die Figur, aus deren Sicht erzählt wird, also auch bei den anwesenden Figuren ein.

<a id="processing"></a>

## Verarbeitung

Das Plugin folgt der Geschichte. Die **Verarbeitung** liest die Teile des aktiven Zweigs der Reihe nach, beginnend beim **Startpunkt**, und führt einen **Cursor** (den zuletzt gelesenen Teil). Ohne das Modell hält sie fest, wer wem begegnet ist: Eine verfolgte Figur ist jedem Namen begegnet, der gemeinsam mit ihr im Feld der anwesenden Figuren steht, und der Block führt diese Namen auf. Mit dem Modell findet sie außerdem, was die Figuren **erfahren haben** (siehe [Lesen, was die Figuren erfahren](#reading-what-the-characters-learn)).

![Das Verarbeitungsfeld](../../images/plugin-knowledgetracker-processing.png)

Das Feld oben im Tab zeigt den aktuellen Stand. Es lädt sich von selbst neu, wenn ein neuer Teil endgültig ist (nach der automatischen Annotation und Überarbeitung, falls das Buch diese hat). Wenn du Teile auf anderem Weg hinzufügst, bearbeitest oder löschst, drücke die Schaltfläche **Refresh** (die Pfeile neben dem Zahnrad), um die Geschichte erneut einzulesen. Es bietet:

- **Process now**: liest die Teile, die noch nicht verarbeitet sind.
- **Process next part**: liest nur den ersten noch nicht verarbeiteten Teil, also Schritt für Schritt (mit dem Modell: eine Anfrage für diesen Teil, unabhängig davon, was bei *Parts per run* steht). Nutze dies, um die Einstellungen auszuprobieren oder um zu sehen, was das Modell in einem einzelnen Teil findet. Der Befehl `knowledge-process` mit `parts` auf 1 gesetzt bewirkt dasselbe.
- **Start point**: der Teil, bei dem die Verarbeitung beginnt (standardmäßig *Start of the book*). Teile davor werden nie gelesen. Verschiebst du ihn nach hinten in der Geschichte zurück, werden die Teile ab dem neuen Start erneut gelesen; verschiebst du ihn nach vorn, bleibt das bereits Gelesene erhalten.
- **Processed parts**: die zuletzt gelesenen Teile. Ein Teil, dessen Text sich **seit der Verarbeitung geändert hat** (du hast ihn bearbeitet oder überarbeiten lassen), wird markiert; deswegen wird nichts von selbst neu verarbeitet. Die Schaltfläche einer Zeile, **Reprocess from here**, nimmt zurück, was aus diesem und den späteren Teilen stammt (Einträge und Rücknahmen, die du von Hand geschrieben hast, bleiben erhalten), und liest diese Teile erneut.

Wenn du in der Figurenliste an diesen Schaltflächen vorbei nach unten scrollst, werden **Process now**, **Process next part** und **Tidy knowledge** auch in der Leiste oben im Tab angeboten, sodass du die Verarbeitung starten kannst, ohne wieder nach oben zu scrollen.

Was das Plugin von selbst tut, wenn **Process new parts automatically** eingeschaltet ist (standardmäßig ist es ausgeschaltet):

- Bevor eine Generierung beginnt, werden die seit dem letzten Mal geschriebenen Teile verarbeitet, damit der Prompt weiß, wer wem begegnet ist. Ein Teil, der gerade durch ein *Regenerate* oder einen Swipe ersetzt wird, bleibt unberührt. Mit dem Modell wird dabei nur dann mit dem Modell gelesen, wenn **Ask before applying** ausgeschaltet ist (siehe unten). Andernfalls wird nur festgehalten, wer wem begegnet ist, und die Suche mit dem Modell startest du über den Tab, denn mitten in einer Generierung wird dir nie eine Prüfung aufgezwungen.
- Wenn ein Teil **neu generiert** wird und der neue Text eintrifft, wird zurückgenommen, was aus dem alten Text gelernt wurde.
- Wenn du **swipst** oder zu einem anderen Zweig wechselst, geht der Cursor auf den letzten Teil zurück, den beide Zweige gemeinsam haben.
<a id="reading-what-the-characters-learn"></a>

## Lesen, was die Figuren erfahren

Setze in den Einstellungen den Haken bei **Read what the characters learn with the model**. Dann fragt **Process now** das Modell für die nächsten Teile der Geschichte, was jede verfolgte Figur, die darin vorkommt, **erfahren hat**: was sie gesehen, gehört, gelesen oder gesagt bekommen hat. Außerdem gibt das Modell an, welchen Einträgen die Geschichte **widerspricht** (*hat Thomas nie getroffen*, nachdem die beiden sich begegnet sind). Die Anfrage enthält die Teile (mit ihrer Erzählperspektive und den anwesenden Figuren), das, was jede verfolgte Figur jetzt weiß, und, je nach deiner Wahl, das Lorebook. Das Modell wird angewiesen, wegzulassen, was jemand aus dieser Welt ohnehin weiß (wer der König ist) und was sich aus der Figur selbst ergibt (ein Sukkubus weiß, dass sie einen Schwanz hat), und nichts zu melden, dessen es sich nicht sicher ist. Nach einer verfolgten Figur, die in keinem der Teile anwesend ist, wird gar nicht erst gefragt.

Jeder Durchlauf ist eine Anfrage an das Modell. Wenn **Process now** mehr als drei davon bräuchte (ein langes Stück Geschichte, das noch nicht verarbeitet wurde, oder ein niedrig eingestelltes **Parts per run**), sagt es dir zuerst, wie viele Teile und Anfragen das sind und wie viel Text ungefähr durch das Modell geht, und startet erst, wenn du bestätigst. Jede Anfrage enthält außerdem die Anweisungen, das Lorebook und das Wissen der Figuren, die tatsächlichen Kosten sind also höher als die des Textes allein.

Ist **Ask before applying** ausgeschaltet, werden die Änderungen sofort übernommen, und jede wird in das Protokoll **Applied automatically** im Abschnitt Processing des Tabs geschrieben: wer was bekommen oder verloren hat und aus welchem Teil. Im Protokoll lässt sich nichts bearbeiten, aber jede Zeile hat eine Schaltfläche **Revert**: Ein hinzugefügter Eintrag wird abgelehnt (er bleibt unter *Old knowledge*, so wie eine abgelehnte Ergänzung in der Überprüfung), ein zurückgezogener Eintrag wird wieder aktiv. Eine Zeile, deren Eintrag du seither von Hand bearbeitet, gelöscht oder zurückgezogen hast, bleibt unangetastet. Das Protokoll behält die letzten 200 Änderungen.

<a id="returning-to-an-earlier-point"></a>

### Zu einem früheren Stand zurückkehren

Vor jedem Durchlauf, der das Wissen verändert (ein Durchlauf aus dem Tab mit oder ohne Überprüfung, das automatische Lesen neuer Teile, die Befehle `knowledge-process` und `knowledge-tidy`, ein Aufräumen und ein Lesen ohne das Modell), legt der Tracker einen **Checkpoint** an: den gesamten Zustand seiner Figuren, wie der Durchlauf ihn vorgefunden hat, samt der Stelle, bis zu der er gelesen hatte (*Start of the book* vor dem ersten Durchlauf).
**Checkpoints** im Bereich Processing listet sie auf, die neuesten zuerst: den Teil, bis zu dem der Tracker gelesen hatte, die Uhrzeit, welche Art von Durchlauf als Nächstes kam und wie viel er hinzugefügt und zurückgezogen hat. Aufgelistet werden nur Checkpoints, deren Teil auf dem aktiven Zweig liegt.

**Return to this point** in einer Zeile macht diesen Durchlauf und alles danach rückgängig: Die Figuren und ihr Wissen, die verarbeiteten Teile und das Protokoll der automatischen Änderungen sind dann die des Checkpoints, und der nächste Durchlauf liest die Teile nach dessen Teil erneut, auch die des rückgängig gemachten Durchlaufs. Deine Einstellungen und der Startpunkt bleiben, wie sie jetzt sind. Vorher wird nachgefragt, denn alles, was nach dem Checkpoint erfahren wurde, wird rückgängig gemacht, auch die Änderungen, die du seither von Hand vorgenommen hast. Was der Tracker hatte, wird als Checkpoint aufbewahrt (*before a return to a checkpoint*), sodass du dorthin zurückkehren kannst. Nutze das, wenn ein Durchlauf oder eine Reihe von Durchläufen schiefgegangen ist, oder wenn du eine ältere Sicherung des Buches wiederhergestellt hast und der Tracker von einem Stand aus aufholen soll, dem du vertraust.

Der Tracker behält die letzten 20 Checkpoints eines Buches und immer den vor dem jüngsten Durchlauf, egal wie viele Anfragen dieser Durchlauf gebraucht hat (ein langer Durchlauf legt vor jeder seiner Anfragen einen Checkpoint an): Diese Zeile trägt den Hinweis *the latest run starts here*, sodass sich der ganze Durchlauf rückgängig machen lässt, auch wenn seine anderen Checkpoints die älteren verdrängt haben. Die Checkpoints werden bei deinen Dateien aufbewahrt (*Resources*, nach Buch gruppiert), nicht im Buch, daher sind sie in Buchsicherungen und Kopien nicht enthalten.

Ist **Ask before applying** ausgeschaltet, wird der neue Teil gelesen, sobald er endgültig ist: wenn die Generierung beendet ist, oder, falls beim Buch die automatische Anmerkung (und Neufassung) oder eine Übersetzung eingeschaltet ist, wenn diese erledigt ist. So liest das Modell den Text, den du behältst, und arbeitet, während du ihn liest. Das ist ein Schritt dessen, [was auf den Teil folgt](../books/story-editor.md#what-follows-a-generated-part). Die nächste Generierung findet das Wissen dann auf dem neuesten Stand vor und wartet nicht. Was übrig bleibt (ein Durchlauf, den du gestoppt hast, ein Fenster, das du geschlossen hast), wird wie bisher vor der nächsten Generierung gelesen.

Während das Modell arbeitet, schwebt ein kleines **Fortschrittsfenster** über der Seite. Es ist **nicht modal**: Du kannst die Geschichte weiter lesen und bearbeiten, und du kannst das Fenster an seinem Titel **verschieben**. Wenn du es schließt, wird es nur ausgeblendet, die Arbeit läuft weiter (**Cancel** bricht sie ab).

![Das Fortschrittsfenster](../../images/plugin-knowledgetracker-progress.png)

Während das Modell antwortet, zeigt das Fenster unter **What the model is writing** an, was gerade eintrifft: zuerst seine Überlegungen und dann die Antwort, sodass langes Warten auf ein langsames Modell nicht nur aus einem leeren Balken besteht. Ist die Anfrage abgeschlossen, bleibt derselbe Text unter **What the model thought** erhalten (ein Block für jede Anfrage des Durchlaufs, mit dem, was sie als Antwort geliefert hat), auch wenn das Modell **nichts** vorgeschlagen hat und sich keine Überprüfung öffnet: Der Tab behält eine Schaltfläche **Last run: what the model thought**, die das Fenster wieder öffnet, sodass du sehen kannst, warum nichts hinzugefügt wurde.

Hat das Modell geantwortet, teilt das Fenster dies mit und zeigt **Review changes** an; dieselbe Schaltfläche findest du im Bereich Processing des Tabs (*3 changes to review*). **Die Überprüfung öffnet sich nie von selbst.** Sie ist eine Tabelle der Änderungen, nach Figuren gruppiert:

![Die Änderungen überprüfen](../../images/plugin-knowledgetracker-review.png)

Unter der Tabelle enthält **What the model thought** (anfangs eingeklappt) die Überlegungen, die das Modell vor seiner Antwort angestellt hat, sofern das Modell sie mitschickt: Sie zeigen, warum eine Änderung vorgeschlagen wurde oder warum eine fehlt, die du erwartet hast, sodass du die Änderung beurteilen kannst, bevor du sie übernimmst. Bei einem Modell ohne Reasoning wird dort nichts angezeigt.

| | |
|---|---|
| Das Kontrollkästchen | Ob die Änderung übernommen wird. Anfangs sind alle angehakt; jede Figur hat **Check all** / **Uncheck all**. |
| **Retract** / **Add** | Ein Zurückziehen macht einen Eintrag alt (er bleibt erhalten, siehe [der Tab](#the-knowledge-tab)). Eine Ergänzung ist ein neuer Eintrag, *Knows* oder *Does not know*. Text und Art einer Ergänzung lassen sich **bearbeiten**, bevor sie übernommen wird. |
| Das Zitat | Die Worte des Teils, die es belegen, und in welchem Teil es steht. Ein Zitat, das in diesem Teil nicht gefunden wird, ist markiert: Möglicherweise hat das Modell es erfunden, prüfe es, bevor du zustimmst. |

**Apply** übernimmt die angehakten Änderungen und macht weiter. **Cancel** stoppt die gesamte Reihe und ändert nichts: Beim nächsten Mal werden dieselben Teile erneut vorgeschlagen. Eine Ergänzung, bei der du den Haken entfernst, wird samt ihrem Zitat **als altes Wissen aufbewahrt** (du kannst sie wiederherstellen); ein nicht angehaktes Zurückziehen lässt den Eintrag, wie er ist. Was das Modell gesagt hat und nicht verwendet werden konnte (eine Figur, nach der es nicht gefragt wurde, ein Eintrag, den es nicht gibt, eine Änderung ohne Zitat, etwas, das die Figur bereits weiß), wird unter *Left out* aufgeführt.
Was übernommen wurde, trägt seinen Teil, sodass **Reprocess from here** es wieder zurücknimmt. Hat sich die Geschichte während deiner Überprüfung geändert (ein anderer Zweig, ein gelöschter Teil), werden die Änderungen nicht übernommen, und du verarbeitest erneut.

Teile werden in **Durchläufen** zu je **Parts per run** gelesen (standardmäßig 1); ein Teil, der nicht in den Kontext des Modells passt, wird auf das gekürzt, was passt. Eine Reihe läuft weiter, Durchlauf für Durchlauf, bis zum letzten abgeschlossenen Teil; in einer Reihe, die dich fragt, wird ein Durchlauf, in dem das Modell nichts gefunden hat, ohne Nachfrage übersprungen. Ist **Ask before applying** ausgeschaltet, werden die Änderungen sofort übernommen, und das Fenster führt ein Protokoll mit einer Zeile pro Durchlauf.

!!!
Der Prompt wurde mit einem Modell an einigen wenigen Szenen getestet, nicht in großem Umfang: Er verhindert, dass Figuren etwas erfahren, das sie nicht wahrgenommen haben, aber prüfe, was vorgeschlagen wird, besonders bei Figuren, die in einer langen Szene vorkommen. Die Anfrage wird an das Modell geschickt, das du unten auswählst, mit den üblichen Kosten und dem üblichen Datenschutz dieses Dienstes.
!!!
<a id="tidying-the-knowledge"></a>

## Das Wissen aufräumen

Das Modell schreibt auf, was jede Figur erfährt, und bei einer langen Geschichte wächst die Liste, mit mehr Kleinigkeiten, als du bei jeder Anfrage an das Modell schicken möchtest. **Tidy knowledge** (neben **Process now**, benötigt die Modelleinstellung) bittet das Modell, noch einmal zu lesen, was eine Figur weiß, mit den zuletzt verarbeiteten Teilen der Geschichte als Kontext, und

- einen Eintrag zu **verwerfen**, der es nicht wert ist, behalten zu werden: Belangloses, ein Detail einer Szene, das alle Anwesenden gesehen haben (die Geschichte hält es fest), etwas, das durch spätere Ereignisse überholt ist, etwas, das dasselbe besagt wie ein anderer Eintrag;
- mehrere Einträge zur selben Sache zu einem **zusammenzuführen**, der alle Fakten bewahrt.

Ein verworfener oder zusammengeführter Eintrag wird nicht gelöscht: Er wird zu *Old knowledge* und kann wiederhergestellt werden. Die Änderungen werden wie die einer Lesung geprüft (darüber entscheidet **Ask before applying**) oder sofort angewendet und mit einer Schaltfläche **Revert** ins Protokoll geschrieben.

Der Durchlauf darf nur anfassen, was das Modell gelernt hat und du nicht **gesperrt** hast. Die anfänglichen Einträge, die von Hand hinzugefügten oder bearbeiteten, die gesperrten und die alten werden nie geändert (die ersten beiden Arten und die gesperrten werden dem Modell gezeigt, damit es erkennen kann, was ein Eintrag doppeln würde). Dass ein Geheimnis lange in keinem Teil erwähnt wurde, ist kein Grund, es zu verwerfen, und der Prompt sagt das auch; im Zweifel behält das Modell den Eintrag. Eine Figur mit weniger als **Tidy: from this many items** (8) Einträgen, die das Modell gelernt hat, wird nicht aufgeräumt, und **Tidy: parts of context** (10) gibt an, wie viele der zuletzt verarbeiteten Teile es liest.

**Tidy automatically** (eine Einstellung, standardmäßig aus) führt das Aufräumen von selbst am Ende eines Laufs aus, dessen Änderungen ohne Nachfrage angewendet werden (**Ask before applying** aus, also auch beim automatischen Lesen der neuen Teile), sobald das Modell seit dem letzten Aufräumen **Tidy after this many parts** (10) Teile gelesen hat. Was dabei geändert wird, wird angewendet und mit einer Schaltfläche **Revert** ins Protokoll geschrieben, und das Protokoll des Laufs weist darauf hin. Ein Lauf, den du prüfst, startet nie von selbst ein Aufräumen, und eine Figur mit zu wenigen Einträgen wird übersprungen, ohne das Modell zu fragen.

Dasselbe aus der Befehlsleiste: `knowledge-tidy` (`ask true`, um die Änderungen als Liste zu erhalten; der geöffnete Tab zeigt dann die Schaltfläche zum Prüfen) sowie `lock-knowledge` / `unlock-knowledge` mit der Figur und der Nummer des Eintrags.

<a id="settings"></a>

## Einstellungen

Das Zahnrad neben *Track a character*:

| Einstellung | |
|---|---|
| **In prompt** | Fügt den Block in den Prompt jeder Generierung ein. Die Schaltfläche ist grün, solange dies eingeschaltet ist. |
| **Depth** | Wohin der Block kommt, gezählt in Nachrichten vom Ende des Prompts: `0` nach den Anweisungen des Zuges, `1` direkt davor. Er steht nie vor dem System-Prompt. |
| **Role** | Ob er als *System*-, *Assistant*- oder *User*-Nachricht gesendet wird. |
| **Say that nothing else is known** | Die Zeile für die geschlossene Welt. |
| **Give what the characters know to the annotation** | An (Standard): [Annotate with AI](#annotating-with-what-the-characters-know) erhält, was die verfolgten Figuren des Teils zu dessen Beginn wussten. |
| **Process new parts automatically** | Siehe [Verarbeitung](#processing). |
| **Read what the characters learn with the model** | Die Verarbeitung fragt das Modell, was jede verfolgte Figur erfahren hat, und schlägt es vor. Aus (Standard): Die Verarbeitung vermerkt nur, wer wem begegnet ist, was nichts kostet. |
| **Ask before applying** | An (Standard): Jeder Vorschlag wird dir zur Prüfung angezeigt. Aus: Er wird sofort angewendet und protokolliert. |
| **Let the model read earlier parts** | Während das Modell die neuen Teile liest, darf es den Teil lesen, in dem ein Eintrag gelernt wurde (bei den Einträgen steht „learned in part 12“), um zu sehen, ob das Gelesene ihn bestätigt, wiederholt oder ihm widerspricht: etwa Hörensagen, das nun mit eigenen Augen gesehen wird. Höchstens 5 Lesezugriffe auf je einen Teil pro Anfrage, der Text eines langen Teils wird auf das gekürzt, was in den Kontext passt, und die Prüfansicht zeigt, welche Teile gelesen wurden. Jeder Lesezugriff ist eine weitere Runde zum Modell, daher ist dies standardmäßig aus. Ein Modell, das keine Funktionen aufrufen kann, liest die Anfrage wie bisher. |
| **Parts per run** | Wie viele Teile eine Anfrage liest. Mehr ist günstiger, ergibt aber eine längere Antwort und eine mühsamere Prüfung. |
| **Tidy automatically**, **Tidy after this many parts** | Der Aufräumdurchlauf startet von selbst am Ende eines Laufs, der seine Änderungen ohne Nachfrage anwendet, jeweils nach so vielen Teilen (10). Standardmäßig aus. |
| **Tidy: parts of context** | Wie viele der zuletzt verarbeiteten Teile der Aufräumdurchlauf liest (10). |
| **Tidy: from this many items** | Eine Figur mit weniger Einträgen, die das Modell gelernt hat (und die nicht gesperrt sind), wird nicht aufgeräumt (8). |
| **Lorebook for the model** | *Entries the parts activate* (Standard: die Einträge, die eine Generierung für diese Teile verwenden würde), *The whole lorebook* (jeder Eintrag; wenn das nicht in den Kontext passt, werden die aktivierten gesendet, und der Hinweis sagt das) oder *No lorebook*. |
| **Model / Protocol for the extraction** | Leer: das Modell des Buchs. Ein günstigeres Modell reicht dafür aus, und auf einem Server, der nur einen Prompt-Cache hält, verhindert ein separates Modell, dass dieser ersetzt wird. |
| **Separators of this book** | Wie das Feld der anwesenden Figuren in Namen aufgeteilt wird, ein Trennzeichen pro Zeile (ein Zeilenumbruch ist `\n`). Ein Wort wie `and` trennt zwischen Leerzeichen, daher bleibt *Jack and Jill* ein einziger Name, bis du es hinzufügst. |
| **My separators (all books)** | Dasselbe für alle deine Bücher. Die eigenen Trennzeichen des Buchs haben Vorrang; gibt es weder die einen noch die anderen, werden die eingebauten verwendet. |

**Use these settings for new books** (unter den Modelleinstellungen) speichert die Einstellungen dieses Buchs, einschließlich des Lesens mit dem Modell, des Modells und des Protokolls, als diejenigen, mit denen ein Buch dort beginnt, wo der Knowledge Tracker noch nie benutzt wurde. So liest ein neues Buch schon beim ersten Lauf mit deinem Modell. Die Trennzeichen des Buchs bleiben bei diesem Buch. **Forget the settings for new books** kehrt zu den eingebauten Einstellungen zurück. Bücher, die den Tracker bereits verwenden, behalten ihre eigenen Einstellungen.

## Prompts

Die Systemnachricht für das Lesen (**Knowledge extraction prompt**) und die für den Aufräumdurchlauf (**Knowledge tidy prompt**) sind [vererbte Einstellungen](../books/prompts.md#inherited-settings): Ein Buch verwendet seine eigene, sonst die des nächsthöheren Ordners, der eine festlegt, sonst deine, sonst den eingebauten Text, der mit einem echten Modell getestet wurde.

Lege sie im Tab *Prompts* des Buchs unter *Extension Settings* fest, im Dialog eines Ordners oder für alle deine Bücher unter *Settings → Extension Settings → Knowledge Tracker* (ist das Feld leer, wird der eingebaute Text in Grau angezeigt). Behalte das JSON-Antwortformat des eingebauten Textes bei: Das Plugin liest die Antwort anhand dieses Formats. Die Anweisungen für `read_part` fügt das Plugin hinzu, wenn das Modell frühere Teile lesen darf, dein Prompt braucht sie also nicht.
<a id="annotating-with-what-the-characters-know"></a>

## Annotieren mit dem Wissen der Figuren

Der Block oben verhindert, dass das Modell eine Figur *beim Schreiben* allwissend macht. Dieselben Aufzeichnungen helfen auch dabei, die Patzer zu finden, die sich trotzdem eingeschlichen haben. Wenn ein Modell [einen Teil annotiert](../books/annotations.md#letting-a-model-annotate) (**Annotate with AI**, ein Bereich von Teilen, die automatische Annotation, `/generate-annotation`), teilt ihm der Tracker mit, was die verfolgten Figuren dieses Teils wussten, **als der Teil beginnt**, und der Editor markiert eine Figur, die etwas sagt, denkt oder tut, was sie nicht wissen kann: *Fiora begrüßt Thomas mit Namen; laut den Aufzeichnungen ist sie ihm nie begegnet.* Die Anmerkung nennt die betreffende Tatsache.

- **Es gelten die Tatsachen des Teils, nicht die vom Ende des Buches.** Was eine Figur in einem späteren Teil erfahren hat, ist noch nicht bekannt; ein Eintrag, den ein späterer Teil zurücknimmt, war noch wahr. Was der Teil selbst mitbringt (was erfahren wird, wem man begegnet, was in ihm nicht mehr wahr ist), wird getrennt aufgeführt, damit die erste Hälfte des Teils nicht an der zweiten gemessen wird.
- **Welche Figuren.** Die verfolgten Figuren, die unter *Present Characters* des Teils stehen, aus deren Sicht er erzählt ist oder die in seinem Text genannt werden (als ganzes Wort, unabhängig von Groß- und Kleinschreibung, auch mit Aliasnamen).
- **Einträge, die zu keinem Zeitpunkt Tatsachen sind**, werden weggelassen: die, die du von Hand zurückgenommen hast, die, die der Aufräumdurchlauf verworfen hat, und die, die du bei einer Durchsicht abgelehnt hast.
- **Nur, was aufgezeichnet ist.** Dem Modell wird gesagt, dass das, was die Aufzeichnungen nicht erwähnen, keine Tatsache ist. Es markiert also keine Figur wegen etwas, von dem der Tracker schlicht nie gehört hat. *Say that nothing else is known* ergänzt außerdem „(nobody else)“ bei den Personen, denen eine Figur begegnet ist.
- Wurde ein Teil vor dem geprüften nicht vom Tracker gelesen, weisen die Tatsachen darauf hin: Was die Figuren dort erfahren haben, fehlt, und mit **Process now** vorab fällt die Prüfung besser aus.
- Die Tatsachen kosten Tokens in der Anfrage der Annotation, allerdings nur bei den Teilen, in denen eine verfolgte Figur vorkommt. Abschalten kannst du sie mit **Give what the characters know to the annotation**.

<a id="the-block-as-a-macro"></a>

## Der Block als Makro

Anstelle der automatischen Einfügung (oder zusätzlich zu ihr) kannst du den Block selbst mit dem [{%{`{{command::knowledge-tracker-block::<characters>}}`}%}-Makro](../templates/macros.md#commands) platzieren. Das Argument ist die Liste der Figuren der Szene, sodass eine Vorlage das Feld des Teils übergeben kann:

```
{%{{{command::knowledge-tracker-block::{{presentCharacters}}}}}%}
```

Das Makro gibt den Block aus, egal ob **In prompt** eingeschaltet ist oder nicht. Schalte die Option also aus, wenn du das Makro verwendest, sonst bekommt das Modell den Block zweimal. Tiefe und Rolle gelten für das Makro nicht (der Block ist Teil der Nachricht, die es enthält). Es gibt nichts aus, wenn keine der aufgelisteten Figuren verfolgt wird. Die Antwort eines Befehlsmakros wird bei dem Teil gespeichert, an den der neue Teil anschließt. Eine zweite Generierung vom selben Teil aus sieht deshalb eine Änderung nicht, die du dazwischen vorgenommen hast; ein Neugenerieren und ein Swipe fragen erneut ab.

<a id="commands"></a>

## Befehle

Für die [Befehlszeile](../commands/index.md) und für Agenten:

| Befehl | |
|---|---|
| `knowledge-status` | Die Einstellungen und der Stand der Verarbeitung. |
| `list-tracked-characters`, `add-tracked-character`, `update-tracked-character`, `delete-tracked-character` | Die verfolgten Figuren, angesprochen über Name, Alias oder Nummer. |
| `list-knowledge`, `add-knowledge`, `retract-knowledge`, `restore-knowledge`, `delete-knowledge` | Die Einträge einer Figur, angesprochen über ihre Nummer in `list-knowledge`. |
| `knowledge-process` | Verarbeitet jetzt (`parts`: höchstens so viele). Bei eingeschaltetem Modell gibt `ask true` das, was das Modell gefunden hat, als nummerierte Änderungen zurück und hält sie zurück: Noch wird nichts geändert. Der geöffnete Tab Knowledge zeigt eine Schaltfläche **changes found by a command**, die die gewohnte Durchsicht öffnet (Apply / Cancel); ein Agent wendet die Änderungen mit `apply-knowledge-changes` an. |
| `apply-knowledge-changes` | Wendet die zurückgehaltenen Änderungen an, alle oder die mit den angegebenen Nummern (dasselbe wie **Apply** in der Durchsicht des Tabs). |
| `knowledge-tidy` | Der Aufräumdurchlauf. Mit `ask true` gibt er die Änderungen als nummerierte Liste zurück und hält sie zurück (der Tab zeigt eine Schaltfläche, um sie durchzusehen; `apply-knowledge-changes` wendet sie an). |
| `lock-knowledge`, `unlock-knowledge` | Sperrt einen Eintrag (Figur, Nummer des Eintrags), damit der Aufräumdurchlauf ihn in Ruhe lässt, oder entsperrt ihn. |
| `knowledge-reprocess` | Verarbeitet ab einem Teil neu (dessen Handle oder Position); fragt vorher nach. Bei eingeschaltetem Modell wird nur der Stand zurückgesetzt, `knowledge-process` liest die Teile erneut. |
| `knowledge-set-start` | Setzt den Startpunkt; ohne Angabe eines Teils ist es der Anfang des Buches. |
| `knowledge-tracker-block` | Der Block als Text, für das Makro. |

Die Befehlszeile trennt ihre Argumente an Leerzeichen: Setze eine Liste von Figuren in Anführungszeichen (`/knowledge-tracker-block "Fiora, Mara"`).

<a id="storage"></a>

## Speicherung

Alles wird mit dem Buch gespeichert (in seinen Attributen) und ist damit Teil von [Buch-Backups](../books/backups.md) und Kopien. Die [Checkpoints](#returning-to-an-earlier-point) sind es nicht: Sie sind eigene Dateien von dir, die mit dem Buch verknüpft sind.
