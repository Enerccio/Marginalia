---
label: Konverter
order: 16
---

# Konverter

!!!
Diese Erweiterung hieß vor Version 1.6.0 *SillyTavern Converter*. Nur der Name hat sich geändert; ihre Dateien, die mit deinen Büchern gespeicherten Daten und die gespeicherten Layouts sind dieselben.
!!!

Schreibe einen [SillyTavern](https://github.com/SillyTavern/SillyTavern)-Rollenspiel-Chat Zug für Zug als Geschichte um: Lade den Chat (oder eine [LM Studio](https://lmstudio.ai)-Unterhaltung) in ein Buch, lass das Modell ihn anhand des Chats und des Lorebooks des Buches in *Zugdetails* aufteilen und übernimm jeden Zug mit einem Klick in das neue Zugformular der Geschichte.

Die Quelle muss kein Chat sein: Der Konverter kann auch die Teile eines anderen Buches von dir (aus einer Sicherungsdatei oder aus dem Buch selbst) nehmen und dir deren Anweisungen einzeln liefern, um [ein Buch neu zu entwerfen](#redrafting-a-book).

Wenn du direkt aus einem Chat ein Buch erstellen willst (jede Nachricht, oder jedes Paar aus Nutzer und Assistent, einen Teil), siehe [Import aus SillyTavern](../books/managing-books.md#importing-from-sillytavern). Der Konverter ist für den anderen Weg gedacht: Du behältst den Chat neben dir und schreibst die Geschichte mit dem Modell neu, anhand von Anweisungen, die aus dem Chat entstehen.

!!!
Der Konverter funktioniert auch im [Handy-Layout](../phone.md#extensions), siehe [Auf dem Handy](#on-a-phone).
!!!

<a id="the-converter-tab"></a>

## Der Tab „Converter“

Die linke Seitenleiste des [Story-Editors](../books/story-editor.md) bekommt einen Tab **Converter** (kleine Schrift; der Tab scrollt, wenn die Seitenleiste niedrig ist). Über den beiden Listen liegt der Abschnitt **In Zugdetails konvertieren**, der geschlossen bleibt, bis du ihn öffnest, damit die Listen den Platz bekommen. Er enthält:

| | |
|---|---|
| **Modell** und **Protokoll** | Womit der Zauberstab arbeitet. Sie beginnen mit dem Modell und dem Protokoll des Buches; die Auswahl wird mit dem Buch gespeichert. |
| **Von**, **Bis** | Der Bereich der Nachrichten, mit dem der Zauberstab arbeitet. Tippe die Zahlen ein, klicke im Chat oder nutze **Alle**. |
| Token-Anzahl | Wie viele Token die Anfrage braucht: die Nachrichten des Bereichs plus den Prompt und das Lore (einmal gezählt). Nutze sie, um den Bereich innerhalb des Kontexts des Modells zu halten. |
| **Bereich konvertieren** | Der Zauberstab: fragt das Modell nach den Zugdetails des Bereichs. Er wird zu **Stopp**, solange das Modell arbeitet. |
| Stift-Button | Bearbeitet den Prompt des Zauberstabs (Variablen `{{backgroundLore}}`, `{{chat}}`, `{{firstMessage}}`, `{{lastMessage}}`, `{{previousTurn}}`), mit einem Button **Standard**. |
| **An Zügen ausrichten** | Verschiebt den Bereich auf die Grenzen der Züge, siehe unten. Wird mit dem Buch gespeichert. |
| **Automatikmodus** | Zeigt die Steuerelemente, die den ganzen Bereich in Stapeln konvertieren, siehe unten. |

<a id="align-to-turns"></a>

### An Zügen ausrichten

Ein Zug der Geschichte besteht aus den Nachrichten des Nutzers (den Anweisungen), gefolgt von der Nachricht der Figur. Ist **An Zügen ausrichten** angehakt, wird jeder Bereich, den du wählst (durch Klicken, Eintippen der Zahlen oder **Alle**), auf die Grenzen der Züge verschoben: Der Anfang geht zurück zur ersten Nachricht seines Zuges, und das Ende geht zurück zur letzten Nachricht der Figur davor, sodass der Bereich nie mit einer Nachricht des Nutzers endet, die zum nächsten Zug gehört. Das Ende des Chats bleibt, wo es ist. Ein Bereich, der ganz in den Nachrichten des Nutzers vor einer Antwort liegt, wird nach vorn bis zu dieser Antwort erweitert.

<a id="auto-mode"></a>

### Automatikmodus

Der **Automatikmodus** zeigt eine Zeile mit **Nachrichten je Stapel**, den Button **In Stapeln konvertieren** und die Zahl der Anfragen, die das ergibt, samt den Token, die sie insgesamt brauchen. Der Button teilt den aktuellen Bereich in Stapel dieser Größe und schickt sie nacheinander (nach einer Rückfrage) an das Modell, genauso wie der Zauberstab es für einen Bereich tut. Mit **An Zügen ausrichten** endet jeder Stapel am Ende eines Zuges (die letzte Nachricht der Figur innerhalb der Größe, oder das Ende des Zuges, wenn er länger als die Größe ist), sodass kein Zug in zwei Teile geschnitten wird; ohne diese Option werden die Stapel genau nach der Zahl geschnitten, und ein Zug an der Grenze kann in zwei Teile zerfallen.

Während der Lauf andauert, zeigt der Chat den Stapel, an dem er gerade ist, die Statuszeile nennt, welcher Stapel von wie vielen es ist, und der Button wird zu **Stopp**. Die Zugdetails jedes Stapels werden gespeichert, sobald er fertig ist, wie beim Zauberstab (die Züge, die den Bereich berühren und die du nicht angehakt hast, werden ersetzt). Sind alle Stapel fertig, ist der Bereich so, wie du ihn hattest, und der Tab **Zugdetails** öffnet sich. Ein Stapel, dessen Antwort unbrauchbar ist (leer oder nicht dem Verlangten entsprechend), wird erneut gesendet, insgesamt bis zu dreimal. Wenn du stoppst oder ein Stapel weiterhin fehlschlägt, nennt die Benachrichtigung den Grund, und der Bereich ist das, was übrig bleibt, sodass du von dort aus weitermachen kannst.

<a id="what-a-range-continues-from"></a>

### Woran ein Bereich anschließt

Der Prompt teilt dem Modell die Details des letzten Zuges mit, der vor dem Bereich endet (seine Szenerie, die Perspektivfigur, die anwesenden Figuren und die Anweisungen, in `{{previousTurn}}`), sodass die Züge des Bereichs in derselben Szene bleiben, bis der Chat sie ändert. Die Perspektivfigur wird für jeden Zug anhand seiner Nachrichten gewählt: diejenige, deren Gedanken sie erzählen. So setzt ein Stapel des Automatikmodus den vorherigen fort: Die Zugdetails eines Stapels werden gespeichert, bevor der nächste gesendet wird. Gibt es keinen Zug vor dem Bereich, entfällt dieser Teil des Prompts.

<a id="the-chat"></a>

## Der Chat

Lade die Datei `.jsonl` eines Chats hoch (in SillyTavern liegt sie in `data/<user>/chats/<character>/`, oder exportiere sie aus dem Chat) oder eine Unterhaltung von LM Studio (`<number>.conversation.json` im Ordner `.lmstudio/conversations` deines Home-Ordners). Beide werden an ihrem Dateiinhalt unterschieden. Der Chat darf keine Verzweigungen haben: Von jeder Nachricht wird der Swipe gelesen, der angezeigt wurde (bei LM Studio die Version, die angezeigt wurde), und versteckte Systemnachrichten sowie leere werden weggelassen; der System-Prompt einer LM-Studio-Unterhaltung, ihr Denken und die Aufrufe von Werkzeugen sind keine Nachrichten des Chats. Wenn dein Chat Verzweigungen hat, importiere zuerst die, die du umschreiben willst (siehe [Import aus SillyTavern](../books/managing-books.md#importing-from-sillytavern) zum Zusammenführen von Verzweigungen zu einem Baum).

Der Tab **Chat** ist eine Tabelle der Nachrichten: ein Kontrollkästchen, die Nummer und die Nachricht, mit dem Namen des Sprechers fett über dem Text (die Nachrichten des Nutzers sind mit `»` markiert).

- Hake das Kontrollkästchen einer Nachricht an, die du durchgesehen hast, damit du siehst, was noch übrig ist. Der Button mit dem Doppelpfeil über der Tabelle scrollt zur nächsten nicht angehakten Nachricht (nach der, die du zuletzt angehakt oder angeklickt hast; am Ende beginnt er wieder oben).
- **Klicke** auf eine Nachricht, um sie zum Bereich zu machen, und **Shift+Klick** auf eine andere, um den Bereich bis dorthin zu erweitern. Der Bereich wird hervorgehoben, und die Token-Anzahl folgt.
- **Namen ändern** gibt den Figuren andere Namen, siehe unten.
- Der Button mit dem Kreuz über der Tabelle entfernt den Chat und die Zugdetails aus dem Buch (nach einer Rückfrage).

![Der Tab „Converter“ mit einem Chat und dem gewählten Bereich](../../images/plugin-stconverter-chat.png)

<a id="rename-names"></a>

### Namen ändern

Wenn die Figuren in deiner Geschichte andere Namen haben als im Chat (zum Beispiel weil du sie beim [Importieren des Lores](../lorebooks/import-export.md#renaming-characters) geändert hast), drücke **Namen ändern** über den Nachrichten. Jede Zeile enthält einen alten Namen, aus der Liste gewählt (wer im Chat spricht, und die Figuren der Zugdetails) oder eingetippt, und seinen neuen Namen. **Speichern** ändert die Namen sofort in den Nachrichten und in den vorhandenen Zugdetails, auch den angehakten, und das Modell erhält die Nachrichten mit den neuen Namen; nichts muss erneut hochgeladen oder konvertiert werden.

- Ein alter Name wird überall ersetzt, wo er als ganzes Wort steht, unabhängig von Groß- und Kleinschreibung. Füge für jede im Chat verwendete Form eine Zeile hinzu (*Alice Liddell* und *Alice*).
- **Umbenennungen des Lorebooks hinzufügen** fügt die Umbenennungen hinzu, die beim Import des Lores des Buches gemacht wurden. Der Button ist da, wenn das Lorebook des Buches (oder eines seiner Unter-Lorebooks) die Einträge hat, die der Import mit **Dem Modell die Umbenennungen mitteilen** erzeugt.
- Die alten Namen sind immer die aus der Datei, die unverändert bleibt: Ändere eine Zeile, um einer Figur einen anderen Namen zu geben, oder entferne sie, um den alten Namen zurückzubekommen.

Die Umbenennungen werden mit dem Buch gespeichert, auch für den nächsten Chat, den du lädst. Sie funktionieren genauso für die Teile eines Buches.
<a id="turn-details"></a>

## Zugdetails

Nimm den Zauberstab, und der Tab **Zugdetails** öffnet sich mit dem, was das Modell vorbereitet hat, in der Reihenfolge des Chats. Eine Zeile ist ein Zug:
die Nachrichten, aus denen er besteht, und in einem Element die Szenenbeschreibung, die POV-Figur, die anwesenden Figuren und
die Anweisungen, jeweils unter einer fett gesetzten Zeile mit ihrem Namen.
Das Modell soll jede Nachricht des Bereichs genau einmal abdecken; Nummern außerhalb des Bereichs werden auf ihn zugeschnitten.

- **Klicke auf eine Zeile**, um das Formular *Neuer Zug* der Geschichte zu öffnen und alle vier Felder des Zugs hineinzukopieren. Ändere, was du
  möchtest, und generiere. (Das Kontrollkästchen und die Löschen-Schaltfläche einer Zeile öffnen das Formular nicht.)
- Setze ein Häkchen bei einem Zug, den du verwendet hast; der Doppelpfeil springt zum nächsten Zug ohne Häkchen.
- Die Zusammenführen-Schaltfläche eines Zugs **führt ihn mit dem nächsten zusammen**: Es öffnet sich ein Formular, in dem die Details beider Züge schon vereint sind (die Szenenbeschreibungen
  und die Anweisungen untereinander, die anwesenden Figuren beider Züge, die POV-Figur des ersten; hat der zweite Zug eine andere, sagt das Formular es). Ändere, was nicht passt, und drücke **Zusammenführen**
  (oder <kbd>Ctrl/Cmd+Enter</kbd>): Die beiden Zeilen werden zu einer, die die Nachrichten beider abdeckt und nur dann mit Häkchen versehen ist, wenn beide es waren.
- Mit den Pfeilen eines Zugs **verschiebst du ihn nach oben oder unten** in der Liste, um die Züge in einer anderen Reihenfolge zu schreiben, als der Chat sie hat (ein Zug
  behält die Nachrichten, die er abdeckt). Züge, die aus den Abschnitten eines Buchs entstanden sind, lassen sich nicht verschieben, ihre Reihenfolge ist die der Abschnitte.
- Wenn du den Zauberstab erneut für einen Bereich ausführst, **ersetzt** das die früheren Züge, die den Bereich berühren, außer den mit Häkchen; die neuen
  Züge kommen an ihren Platz in der Reihenfolge des Chats, und die Reihenfolge, die du durch Verschieben gemacht hast, bleibt erhalten.
- **Von vorn beginnen** löscht alle Zugdetails, auch die mit Häkchen (nach einer Rückfrage), und wählt den ganzen Chat als Bereich, um ihn
  erneut zu konvertieren, zum Beispiel mit einem anderen Prompt oder Modell. Der Chat mit seinen Häkchen, die Umbenennungen, der Prompt und das Modell bleiben erhalten.

![Die vom Modell vorbereiteten Zugdetails](../../images/plugin-stconverter-turns.png)

<a id="redrafting-a-book"></a>

## Ein Buch neu entwerfen

Um ein Buch Abschnitt für Abschnitt neu zu schreiben, lade das alte als Quelle. Der Tab zeigt **Einen Chat hochladen**, **Eine Sicherung laden** und
**Ein Buch wählen**, solange er keine Quelle hat:

- **Ein Buch wählen** öffnet eine Liste deiner Bücher (nicht das, in dem du gerade bist). Die Abschnitte des Zweigs, auf dem das Buch steht, werden geladen,
  vom ersten Abschnitt bis zu dem, an dem das Buch jetzt steht.
- **Eine Sicherung laden** nimmt eine Sicherungsdatei eines Buchs: die JSON-Datei, die `.zip` mit den Bildern oder eine Datei, die du aus den
  [Sicherungen](../books/backups.md) eines Buchs heruntergeladen hast. Die Sicherung wird nur gelesen, es wird nichts wiederhergestellt. Der Zweig ist der, auf dem das Buch
  zum Zeitpunkt der Sicherung stand.

Von jedem Abschnitt behält der Konverter die Anweisungen, die Szenenbeschreibung, die POV-Figur, die anwesenden Figuren und den Text des Abschnitts
und sonst nichts (keine Zusammenfassungen, kein Lorebook, keine Gedankengänge, Bilder, anderen Zweige oder Einstellungen), sodass ein langes Buch klein bleibt.
Ein Buch ohne Abschnitte lädt nichts, und eine Sicherung, deren Abschnitte nicht zum ersten Abschnitt zurückführen, wird als beschädigt abgelehnt.

Der Tab hat dann zwei Listen, wie bei einem Chat, aber ohne den Zauberstab (das Buch hat seine Anweisungen schon, deshalb gibt es den Abschnitt **Convert
to turn details** nicht):

- **Abschnitte** ist der Text jedes Abschnitts, mit demselben Kontrollkästchen und dem Pfeil zum nächsten Abschnitt ohne Häkchen. Lies den alten Text neben
  der Geschichte, die du schreibst.
- **Zugdetails** hat eine Zeile pro Abschnitt mit Szenenbeschreibung, POV-Figur, anwesenden Figuren und Anweisungen.
  **Klicke auf eine Zeile**, um sie wie bei einem Chat in das Formular *Neuer Zug* der Geschichte zu übernehmen, und generiere den neuen Abschnitt. Setze bei den
  Zügen, die du erledigt hast, ein Häkchen. Zwei Züge lassen sich wie bei einem Chat **zusammenführen** (die Zusammenführen-Schaltfläche des ersten), um zwei Abschnitte
  des alten Buchs als einen zu schreiben; die zusammengeführten Züge bleiben beim Buch erhalten.

Mit einem Buch wird nur eine Quelle gespeichert. Um eine andere zu laden, entferne die aktuelle mit dem Kreuz (nach einer Rückfrage); dadurch gehen auch
die darauf gesetzten Häkchen verloren.

<a id="on-a-phone"></a>

## Auf dem Smartphone

Im Smartphone-Layout befindet sich der Tab **Konverter** in der Schublade der Geschichte, neben der Gliederung und den anderen Tabs der Erweiterungen (öffne die
Schublade mit der Schaltfläche oben links in der Geschichte). Alles oben Beschriebene funktioniert gleich, mit diesen Unterschieden:

- Es gibt keine Umschalttaste (Shift), daher **wählst du den Bereich mit zwei Tipps**: Tippe auf eine Nachricht, um den Bereich zu beginnen, und auf eine andere, um ihn zu beenden (der Bereich reicht
  von der einen zur anderen, in beliebiger Reihenfolge); der nächste Tipp beginnt einen neuen Bereich. Du kannst auch **Von** und **Bis** eintippen oder **Alle** verwenden.
- Die Zugdetails haben keine Spalte für die Nummern der Nachrichten: Sie stehen in der ersten Zeile jedes Zugs (**Nachr.**).
- **Tippe auf einen Zug**, dann schließt sich die Schublade und das Formular *Neuer Zug* der Geschichte öffnet sich mit den vier Feldern darin.
- Der Tab lässt sich im Querformat leichter bedienen; die Dialoge (der Prompt des Zauberstabs, die Auswahl eines Buchs) passen auf den Bildschirm.

<a id="storage"></a>

## Speicherung

Die hochgeladene Datei wird als eine deiner [Ressourcen](../resources.md) gespeichert (ein Chat von SillyTavern kann mehrere Megabyte groß sein, mit allem,
was SillyTavern den Nachrichten hinzufügt) und mit dem Buch verknüpft. Die Abschnitte eines Buchs werden auf die gleiche Weise als kleine JSON-Datei
(`<book name>.redraft.json`) mit den Anweisungen und dem Text gespeichert; das Buch behält nur die Häkchen. Die Häkchen, die Zugdetails, die Umbenennungen, das Modell und der Prompt werden in
den Attributen des Buchs gespeichert, sodass sie in den [Buchsicherungen](../books/backups.md) und in Kopien enthalten sind.

!!!warning
Die Datei des Chats ist nicht in den Buchsicherungen enthalten, und eine Kopie eines Buchs verweist auf dieselbe Datei. Nach einer Wiederherstellung sind die Häkchen und Zugdetails
wieder da, aber der Konverter fragt erneut nach dem Chat (lade dieselbe Datei hoch; dadurch werden die Zugdetails
und die Häkchen ersetzt). Dasselbe gilt für die Abschnitte eines Buchs: Lade das Buch oder die Sicherung erneut und setze die Häkchen neu. Wenn du die Quelle
mit dem Kreuz entfernst, wird die Ressource gelöscht.
!!!
