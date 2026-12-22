---
label: Konverter
order: 16
---

# Konverter

!!!
Diese Erweiterung hieß vor Version 1.6.0 *SillyTavern Converter*. Nur der Name hat sich geändert; ihre Dateien, die mit deinen Büchern gespeicherten Daten und die gespeicherten Layouts sind dieselben.
!!!

Schreibe einen [SillyTavern](https://github.com/SillyTavern/SillyTavern)-Rollenspiel-Chat Zug für Zug als Geschichte um: Lade den Chat (oder eine [LM Studio](https://lmstudio.ai)-Unterhaltung) in ein Buch, lass das Modell ihn anhand des Chats und der Lore des Buches in *Zugdetails* aufteilen und übernimm jeden Zug mit einem Klick in das neue Zugformular der Geschichte.

Die Quelle muss kein Chat sein: Der Konverter kann auch die Teile eines anderen Buches von dir (aus einer Sicherungsdatei oder dem Buch selbst) übernehmen und dir deren Anweisungen nacheinander geben, um [ein Buch neu zu entwerfen](#redrafting-a-book).

Wenn du aus einem Chat direkt ein Buch machen möchtest (jede Nachricht, oder jedes Paar aus Nutzer- und Assistentennachricht, einen Teil), siehe [Import aus SillyTavern](../books/managing-books.md#importing-from-sillytavern). Der Konverter ist für den anderen Weg gedacht: Du behältst den Chat neben dir und schreibst die Geschichte mit dem Modell neu, aus Anweisungen, die aus dem Chat entstehen.

!!!
Der Konverter funktioniert auch im [Telefon-Layout](../phone.md#extensions), siehe [Auf dem Telefon](#on-a-phone).
!!!

<a id="the-converter-tab"></a>

## Der Tab „Konverter“

Die linke Seitenleiste des [Story-Editors](../books/story-editor.md) erhält einen Tab **Konverter** (kleine Schrift; der Tab lässt sich scrollen, wenn die Seitenleiste niedrig ist). Über seinen beiden Listen liegt der Abschnitt **In Zugdetails konvertieren**, der geschlossen bleibt, bis du ihn öffnest, damit die Listen den Platz bekommen. Er enthält:

| | |
|---|---|
| **Modell** und **Protokoll** | Womit der Zauberstab arbeitet. Sie starten mit dem Modell und dem Protokoll des Buches; die Auswahl wird mit dem Buch gespeichert. |
| **Von**, **Bis** | Der Bereich der Nachrichten, mit dem der Zauberstab arbeitet. Tippe die Zahlen ein, klicke im Chat oder nutze **Alle**. |
| Token-Anzahl | Wie viele Tokens die Anfrage braucht: die Nachrichten des Bereichs plus der Prompt und die Lore (einmal gezählt). Damit hältst du den Bereich innerhalb des Kontexts des Modells. |
| **Bereich konvertieren** | Der Zauberstab: fragt das Modell nach den Zugdetails des Bereichs. Er wird zu **Stopp**, solange das Modell arbeitet. |
| Stift-Button | Bearbeitet den Prompt des Zauberstabs (Variablen `{{backgroundLore}}`, `{{chat}}`, `{{firstMessage}}`, `{{lastMessage}}`, `{{previousTurn}}`), mit einem Button **Standard**. |
| **An Zügen ausrichten** | Verschiebt den Bereich an die Grenzen der Züge, siehe unten. Wird mit dem Buch gespeichert. |
| **Automatikmodus** | Zeigt die Steuerelemente, die den ganzen Bereich in Stapeln konvertieren, siehe unten. |

<a id="align-to-turns"></a>

### An Zügen ausrichten

Ein Zug der Geschichte besteht aus den Nachrichten des Nutzers (den Anweisungen), gefolgt von der Nachricht der Figur. Ist **An Zügen ausrichten** angehakt, wird jeder Bereich, den du wählst (per Klick, durch Eintippen der Zahlen oder mit **Alle**), an die Grenzen der Züge verschoben: Der Anfang geht zurück zur ersten Nachricht seines Zugs, und das Ende geht zurück zur letzten Nachricht der Figur davor, sodass der Bereich nie mit einer Nachricht des Nutzers endet, die zum folgenden Zug gehört. Das Ende des Chats bleibt, wo es ist. Ein Bereich, der ganz in den Nachrichten des Nutzers vor einer Antwort liegt, wird nach vorn bis zu dieser Antwort erweitert.

<a id="auto-mode"></a>

### Automatikmodus

Der **Automatikmodus** zeigt eine Zeile mit **Nachrichten je Stapel**, dem Button **In Stapeln konvertieren** und der Angabe, wie viele Anfragen das ergibt, samt den Tokens, die sie insgesamt brauchen. Der Button teilt den aktuellen Bereich in Stapel mit so vielen Nachrichten und sendet sie nacheinander (nach einer Rückfrage) an das Modell, genauso wie der Zauberstab es für einen Bereich tut. Mit **An Zügen ausrichten** endet jeder Stapel am Ende eines Zugs (bei der letzten Nachricht der Figur innerhalb der Größe oder am Ende des Zugs, wenn er länger als die Größe ist), sodass kein Zug in zwei Teile geschnitten wird; ohne diese Option werden die Stapel genau nach der Zahl geschnitten, und ein Zug an der Grenze kann in zwei Teile zerfallen.

Während der Lauf andauert, zeigt der Chat den Stapel, an dem er gerade ist, die Statuszeile nennt, der wievielte von wie vielen Stapeln es ist, und der Button wird zu **Stopp**. Die Zugdetails jedes Stapels werden gespeichert, sobald er fertig ist, wie beim Zauberstab (die Züge, die den Bereich berühren und die du nicht angehakt hast, werden ersetzt). Wenn alle Stapel fertig sind, ist der Bereich so, wie du ihn hattest, und der Tab **Zugdetails** öffnet sich. Ein Stapel, dessen Antwort nicht brauchbar ist (leer oder nicht passend zu dem, was verlangt wurde), wird erneut gesendet, insgesamt bis zu dreimal. Wenn du stoppst oder ein Stapel weiterhin scheitert, nennt die Benachrichtigung den Grund, und der Bereich ist das, was übrig bleibt, sodass du von dort aus weitermachen kannst.

<a id="what-a-range-continues-from"></a>

### Woran ein Bereich anknüpft

Der Prompt teilt dem Modell die Details des letzten Zugs mit, der vor dem Bereich endet (Szenerie, POV-Figur, anwesende Figuren und Anweisungen, in `{{previousTurn}}`), damit die Züge des Bereichs denselben Blickwinkel und dieselbe Szene beibehalten, bis der Chat sie ändert. So knüpft ein Stapel des Automatikmodus an den vorherigen an: Die Zugdetails eines Stapels werden gespeichert, bevor der nächste gesendet wird. Gibt es keinen Zug vor dem Bereich, entfällt dieser Teil des Prompts.

<a id="the-chat"></a>

## Der Chat

Lade die Datei `.jsonl` eines Chats hoch (in SillyTavern liegt sie in `data/<user>/chats/<character>/`, oder exportiere sie aus dem Chat) oder eine Unterhaltung von LM Studio (`<number>.conversation.json` im Ordner `.lmstudio/conversations` deines Home-Ordners). Die beiden werden anhand des Dateiinhalts unterschieden. Der Chat darf keine Verzweigungen haben: Von jeder Nachricht wird der Swipe gelesen, der angezeigt wurde (bei LM Studio die Version, die angezeigt wurde), und versteckte Systemnachrichten sowie leere Nachrichten werden weggelassen; der System-Prompt einer LM-Studio-Unterhaltung, ihr Denken und die Aufrufe von Werkzeugen sind keine Nachrichten des Chats. Wenn dein Chat Verzweigungen hat, importiere zuerst die, die du umschreiben möchtest (siehe [Import aus SillyTavern](../books/managing-books.md#importing-from-sillytavern) zum Zusammenführen von Verzweigungen zu einem Baum).

Der Tab **Chat** ist eine Tabelle der Nachrichten: ein Kontrollkästchen, die Nummer und die Nachricht, wobei der Name des Sprechers fett über dem Text steht (die Nachrichten des Nutzers sind mit `»` markiert).

- Hake das Kontrollkästchen einer Nachricht an, die du durchgesehen hast, damit du siehst, was noch übrig ist. Der Button mit dem Doppelpfeil über der Tabelle scrollt zur nächsten nicht angehakten Nachricht (nach der, die du zuletzt angehakt oder angeklickt hast; am Ende beginnt er wieder oben).
- **Klicke** auf eine Nachricht, um sie zum Bereich zu machen, und **Shift+Klick** auf eine andere, um den Bereich bis zu ihr zu erweitern. Der Bereich wird hervorgehoben, und die Token-Anzahl folgt.
- Der Button mit dem Kreuz über der Tabelle entfernt den Chat und die Zugdetails aus dem Buch (nach einer Rückfrage).

![Der Tab „Konverter“ mit einem Chat und dem gewählten Bereich](../../images/plugin-stconverter-chat.png)

<a id="turn-details"></a>

## Zugdetails

Nutze den Zauberstab, und der Tab **Zugdetails** öffnet sich mit dem, was das Modell vorbereitet hat, in der Reihenfolge des Chats. Eine Zeile ist ein Zug: die Nachrichten, aus denen er besteht, und in einem Element die Szenerie, die POV-Figur, die anwesenden Figuren und die Anweisungen, jeweils unter einer fetten Zeile mit ihrem Namen. Das Modell soll jede Nachricht des Bereichs genau einmal abdecken; Nummern außerhalb des Bereichs werden auf ihn zugeschnitten.

- **Klicke auf eine Zeile**, um das Formular *Neuer Zug* der Geschichte zu öffnen und alle vier Felder des Zugs hineinzukopieren. Ändere, was du möchtest, und generiere. (Das Kontrollkästchen und der Löschen-Button einer Zeile öffnen das Formular nicht.)
- Hake das Kontrollkästchen eines Zugs an, den du benutzt hast; der Doppelpfeil springt zum nächsten nicht angehakten Zug.
- Der Zusammenführen-Button eines Zugs **führt ihn mit dem nächsten zusammen**: Es öffnet sich ein Formular mit den Details beider Züge, bereits vereint (die Szenerien und die Anweisungen untereinander, die anwesenden Figuren beider, die POV-Figur des ersten; hat der zweite Zug eine andere, weist das Formular darauf hin). Ändere, was nicht passt, und drücke **Zusammenführen** (oder <kbd>Ctrl/Cmd+Enter</kbd>): Die beiden Zeilen werden zu einer, die die Nachrichten von beiden abdeckt und nur dann angehakt ist, wenn beide es waren.
- Mit den Pfeilen eines Zugs **verschiebst du ihn nach oben oder unten** in der Liste, um die Züge in einer anderen Reihenfolge zu schreiben, als der Chat sie hat (ein Zug behält die Nachrichten, die er abdeckt). Züge, die aus den Teilen eines Buches entstanden sind, lassen sich nicht verschieben; ihre Reihenfolge ist die der Teile.
- Wenn du den Zauberstab erneut für einen Bereich ausführst, **ersetzt** er die früheren Züge, die den Bereich berühren, mit Ausnahme der angehakten; die neuen Züge kommen in der Reihenfolge des Chats an ihren Platz, und die Reihenfolge, die du durch das Verschieben von Zügen hergestellt hast, bleibt erhalten.

![Die vom Modell vorbereiteten Zugdetails](../../images/plugin-stconverter-turns.png)
<a id="redrafting-a-book"></a>

## Ein Buch neu entwerfen

Um ein Buch Abschnitt für Abschnitt neu zu schreiben, lade das alte Buch als Quelle. Solange der Tab keine Quelle hat, zeigt er **Einen Chat hochladen**, **Eine Sicherung laden** und
**Ein Buch wählen**:

- **Ein Buch wählen** öffnet eine Liste deiner Bücher (nicht des Buchs, in dem du dich gerade befindest). Geladen werden die Abschnitte des Zweigs, auf dem das Buch steht,
  vom ersten Abschnitt bis zu dem, an dem das Buch jetzt ist.
- **Eine Sicherung laden** nimmt eine Sicherungsdatei eines Buchs: die JSON-Datei, die `.zip` mit den Bildern oder eine Datei, die du aus den
  [Sicherungen](../books/backups.md) eines Buchs heruntergeladen hast. Die Sicherung wird nur gelesen, es wird nichts wiederhergestellt. Der Zweig ist derjenige, auf dem das Buch
  stand, als die Sicherung erstellt wurde.

Von jedem Abschnitt behält der Konverter die Anweisungen, die Szenerie, die Perspektivfigur, die anwesenden Figuren und den Text des Abschnitts,
sonst nichts (keine Zusammenfassungen, kein Lorebook, keine Gedankengänge, keine Bilder, keine anderen Zweige und keine Einstellungen), damit ein langes Buch klein bleibt.
Ein Buch ohne Abschnitte lädt nichts, und eine Sicherung, deren Abschnitte nicht bis zum ersten Abschnitt zurückführen, wird als beschädigt abgelehnt.

Der Tab hat dann zwei Listen, wie bei einem Chat, aber ohne den Zauberstab (das Buch hat seine Anweisungen schon, deshalb entfällt der Bereich **Convert
to turn details**):

- **Abschnitte** ist der Text jedes Abschnitts, mit demselben Kontrollkästchen und dem Pfeil zum nächsten nicht abgehakten Abschnitt. Lies den alten Text neben
  der Geschichte, die du schreibst.
- **Zugdetails** hat eine Zeile pro Abschnitt mit Szenerie, Perspektivfigur, anwesenden Figuren und Anweisungen.
  **Klicke auf eine Zeile**, um sie wie bei einem Chat in das Formular für den neuen Zug der Geschichte zu übernehmen, und erzeuge den neuen Abschnitt. Hake die
  erledigten Züge ab. Zwei Züge lassen sich wie bei einem Chat **zusammenführen** (die Schaltfläche zum Zusammenführen beim ersten von beiden), um zwei Abschnitte
  des alten Buchs als einen zu schreiben; die zusammengeführten Züge werden mit dem Buch gespeichert.

Mit einem Buch wird nur eine Quelle gespeichert. Um eine andere zu laden, entferne die aktuelle mit dem Kreuz (nach einer Rückfrage); dadurch
gehen auch die Häkchen verloren, die du darin gesetzt hast.

<a id="on-a-phone"></a>

## Auf dem Smartphone

Im Smartphone-Layout befindet sich der Tab **Konverter** in der Schublade der Geschichte, neben der Gliederung und den anderen Tabs von Erweiterungen (die
Schublade öffnest du mit der Schaltfläche oben links in der Geschichte). Alles oben Beschriebene funktioniert genauso, mit diesen Unterschieden:

- Es gibt keine Shift-Taste, deshalb **wählst du den Bereich mit zwei Tipps**: Tippe auf eine Nachricht, um den Bereich zu beginnen, und auf eine andere, um ihn zu beenden (der Bereich
  reicht von der einen zur anderen, in beliebiger Reihenfolge); der nächste Tipp beginnt einen neuen Bereich. Du kannst auch **Von** und **Bis** eintippen oder **Alle** verwenden.
- Die Zugdetails haben keine Spalte für die Nummern der Nachrichten: Sie stehen in der ersten Zeile jedes Zugs (**Nachr.**).
- **Tippe auf einen Zug**, dann schließt sich die Schublade und das Formular für den neuen Zug der Geschichte öffnet sich mit den vier Feldern darin.
- Der Tab lässt sich im Querformat leichter bedienen; die Dialoge (der Prompt des Zauberstabs, die Auswahl eines Buchs) passen auf den Bildschirm.

<a id="storage"></a>

## Speicherung

Die hochgeladene Datei wird als [Ressource](../resources.md) von dir gespeichert (ein Chat von SillyTavern kann mehrere Megabyte groß sein, mit allem,
was SillyTavern zu den Nachrichten hinzufügt) und mit dem Buch verknüpft. Die Abschnitte eines Buchs werden auf dieselbe Weise als kleine JSON-Datei
(`<book name>.redraft.json`) mit den Anweisungen und dem Text gespeichert; das Buch behält nur die Häkchen. Die Häkchen, die Zugdetails, das Modell und der Prompt werden in
den Attributen des Buchs gespeichert, sodass sie in den [Buchsicherungen](../books/backups.md) und in Kopien enthalten sind.

!!!warning
Die Datei des Chats ist nicht in den Buchsicherungen enthalten, und eine Kopie eines Buchs verweist auf dieselbe Datei. Nach einer Wiederherstellung sind die Häkchen und Zugdetails
wieder da, aber der Konverter fragt erneut nach dem Chat (lade dieselbe Datei hoch; dadurch werden die Zugdetails
und die Häkchen ersetzt). Dasselbe gilt für die Abschnitte eines Buchs: Lade das Buch oder die Sicherung erneut und hake noch einmal ab. Das Entfernen der Quelle
mit dem Kreuz löscht die Ressource.
!!!
