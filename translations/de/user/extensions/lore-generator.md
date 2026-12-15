---
label: Lore Generator
order: 10
---

# Lore Generator

Lässt das Modell den Inhalt eines [Lorebook-Eintrags](../lorebooks/entries.md) für Sie schreiben. Es liest die Lore, die Sie bereits
haben, damit der neue Eintrag zur Welt passt, und verdichtet das Ergebnis in die kurze, dichte Form, in der Lore-Einträge am besten funktionieren.

!!!
Der Lore Generator funktioniert im [Smartphone-Layout](../phone.md#extensions): Die Zauberstab-Schaltfläche befindet sich in der Zeile eines Eintrags, und im Fenster steht der Prompt über dem Ergebnis.
!!!

<a id="opening-the-generator"></a>

## Den Generator öffnen

Ist die Erweiterung installiert, erhält jede Zeile des Lorebook-Editors eine Zauberstab-Schaltfläche (**Lore-Eintrag generieren**). Sie öffnet
den Generator für diesen Eintrag. Hat der Eintrag bereits Inhalt, weist der Dialog oben darauf hin: Das Kopieren des Ergebnisses in
den Eintrag ersetzt den Inhalt.

Andere Erweiterungen können dasselbe Fenster für einen eigenen Text öffnen: **Mit dem Lore-Generator schreiben** im Dialog eines
[temporären NPCs](temporary-npcs.md). Das Modell sieht dann die gesamte Lore des Buches, und **Text übernehmen** tritt an die Stelle von
**In Lore-Eintrag kopieren**: Es gibt den verdichteten Text an diesen Dialog zurück und schließt das Fenster. Bei einem Lore-Eintrag wird
nichts gespeichert.

Der [Vollbild-Editor](../lorebooks/lorebooks.md#editing-in-full-screen) hat den Zauberstab ebenfalls: in jeder Zeile seiner Liste von
Einträgen und als **Lore-Eintrag generieren** in der Namenszeile eines Eintrags-Tabs. Was Sie in den Eintrag kopieren, erscheint sofort in dessen Tab.
Wird er aus einem Buch geöffnet (dessen Tab *Lorebook* oder dem Lorebook-Tab der Geschichte), kennt der Editor das Buch, sodass das Buch das
Modell bezahlt, wie auf der Lorebook-Seite.

Der Generator startet mit Ihrem **Standardmodell** und **Standardprotokoll** aus den *Einstellungen*, siehe
[Konto und Einstellungen](../account.md). Mit den Listen **Modell** und **Protokolle** unter der Kopfzeile des Dialogs können Sie
für diese Generierung ein anderes Modell oder Protokoll verwenden (die Auswahl wird nicht gespeichert); das Protokoll ist optional. Ohne Modell
erscheint nur eine Warnung.

![Der Lore-Generator](../../images/plugin-loregenerator.png)

<a id="what-the-model-sees"></a>

## Was das Modell sieht

Die beiden Auswahlmöglichkeiten oben im Dialog bestimmen, welche Lore in die Anfrage gelangt:

| Auswahl | |
|---|---|
| **Aktuelles Lorebook** (Standard) / **Gesamte Lore** | Nur die Einträge des Lorebooks, in dem der Eintrag steht, ohne dessen [Unter-Lorebooks](../lorebooks/lorebooks.md); oder die Einträge dieses Lorebooks zusammen mit allen seinen Unter-Lorebooks. |
| **Only up to position (n)** (Standard) / **Alle Einträge** | *n* ist die Reihenfolge des Eintrags. Es werden nur die Einträge gezeigt, die vor ihm kommen (eine niedrigere Reihenfolge oder dieselbe Reihenfolge und früher erstellt), sodass das Modell auf dem aufbaut, was bereits existiert, und keine Lore erhält, die nach dem Eintrag geschrieben wurde. *Alle Einträge* zeigt alles. |

Der Eintrag, den Sie gerade generieren, ist nie enthalten, ob mit oder ohne Inhalt. Ob andere Einträge oder Lorebooks
aktiviert sind, ihre Tags und Filter und ihr Einfügemodus werden ignoriert: Was Sie hier auswählen, wird gesendet, in der
Reihenfolge, in der die Einträge in einen Prompt eingefügt werden. Die Vorlagen der Einträge werden wie üblich verarbeitet.

## Prompts

Der Generierungs-Prompt ist das, was Sie das Modell schreiben lassen. Die Prompts sind in dem Feld neben den Auswahlmöglichkeiten aufgelistet, in derselben
obersten Zeile; der Text des ausgewählten steht im Textfeld links, und Sie können ihn für eine einzelne
Generierung ändern, ohne zu speichern. Die beiden Hälften des Dialogs sind durch einen Teiler getrennt, den Sie ziehen können.

| Schaltfläche | |
|---|---|
| **Speichern** | Speichert den Text unter dem ausgewählten Namen. |
| **Speichern unter** | Fragt nach einem Namen und speichert den Text als neuen Prompt (oder ersetzt nach Rückfrage einen Prompt dieses Namens). |
| **Löschen** | Löscht den ausgewählten Prompt. Wird der letzte gelöscht, kommt der eingebaute Prompt `DEFAULT` zurück. |

Der eingebaute Prompt hat Platzhalter in Klammern (das Thema, die aufzunehmenden Details, die Länge, die Struktur):
Füllen Sie sie aus, bevor Sie ihn ausführen. Prompts gehören zu Ihrem Konto, und der, den Sie zuletzt verwendet haben, ist beim nächsten Öffnen
des Dialogs wieder ausgewählt.

<a id="managing-the-prompts-in-the-settings"></a>

### Die Prompts in den Einstellungen verwalten

*Einstellungen → Extension Settings → Lore Generator* listet alle Ihre Generierungs-Prompts mit der ersten Zeile jedes Prompts auf. Wählen Sie einen aus,
um seinen Text unter der Liste zu bearbeiten. **Neu** fügt unter einem von Ihnen angegebenen Namen einen leeren Prompt hinzu, **Umbenennen** ändert den Namen (der
Prompt behält seinen Platz und bleibt der zuletzt verwendete, falls er es war), **Duplizieren** kopiert den ausgewählten Prompt direkt unter ihn als
*Name (copy)*, und **Löschen** entfernt ihn nach Rückfrage; wird der letzte gelöscht, kommt der eingebaute Prompt `DEFAULT`
zurück. Wie bei den anderen Einstellungen werden die Änderungen gespeichert, wenn Sie auf der Einstellungsseite auf **Speichern** klicken.

<a id="generation-and-compaction"></a>

## Generierung und Verdichtung

Die rechte Seite hat zwei Tabs.

**Generierung** - **Generierung ausführen** sendet die Lore, gefolgt vom Generierungs-Prompt. Die Antwort erscheint, während sie
geschrieben wird, mit dem Reasoning des Modells (falls es eines liefert) in einem Abschnitt *Denkprozess* darüber. **Stopp** (anstelle von
*Generierung ausführen*) beendet sie vorzeitig; was bis dahin geschrieben wurde, bleibt erhalten.

**Verdichtung** - verfügbar, sobald es eine Generierung gibt. **Verdichtung ausführen** sendet dieselbe Lore, gefolgt vom
Verdichtungs-Prompt mit dem erzeugten Text darin, und das Modell kondensiert ihn zu einem kompakten Eintrag. Der Verdichtungs-Prompt
wird unter *Einstellungen → Extension Settings → Lore Generator* festgelegt; ist er leer, wird der eingebaute verwendet (er
entfernt die Prosa und behält die Fakten). Eine erneute Generierung verwirft die Verdichtung.

![Die Verdichtung eines erzeugten Eintrags](../../images/plugin-loregenerator-compaction.png)

Solange das Modell arbeitet, sind alle Bedienelemente außer **Stopp** gesperrt; auch den Dialog können Sie nicht schließen.

<a id="remembered-per-entry"></a>

### Je Eintrag gemerkt

Wenn Sie **In Lore-Eintrag kopieren**, werden die Optionen dieser Generierung beim Eintrag gespeichert: der Prompt-Text, welcher gespeicherte
Prompt es war, die Auswahl von Lore und Einträgen und die angehakten Namenskategorien. Öffnen Sie den Generator erneut für diesen Eintrag,
werden sie wiederhergestellt und haben Vorrang vor dem zuletzt verwendeten Prompt und Ihren gespeicherten Namenskategorien. Ein Eintrag, der
noch nie generiert wurde, öffnet sich mit den üblichen Standardwerten. Die Optionen gehören zum Eintrag, daher werden sie mit Backups und
Exporten des Lorebooks mitgeführt.

### Tools

Ist eine Sammlung von [Werkzeugen für das Modell](tools.md) installiert (Namen aus dem [Name generator](name-generator.md) oder dem
[Name provider](name-provider.md), Orte aus dem [Place provider](place-provider.md)), hat die oberste Zeile eine Schaltfläche **Tools**.
Sie öffnet das Fenster, in dem Sie wählen, welche Sammlungen und bei denen mit Kategorien welche Kategorien das Modell verwenden darf; siehe
[Tools for the model](tools.md) für die Funktionsweise. Solange etwas angehakt ist, kann das Modell die Werkzeuge während der
Generierung aufrufen (nicht bei der Verdichtung), und der Hinweis jeder Sammlung, die es erhält, wird an das Ende des Generierungs-Prompts angefügt. Die Auswahl
wird mit Ihrem Konto und mit dem Eintrag gespeichert.

<a id="attachments"></a>

### Anhänge

Unter dem Prompt können Sie Dateien hinzufügen, die das Modell ansehen soll: Referenzbilder, eine Karte, einen Charakterbogen. Ziehen Sie sie auf
den Upload-Bereich, wählen Sie sie aus oder fügen Sie sie mit Ctrl+V in den Prompt ein (ein Screenshot oder eine kopierte Datei wird zu einem
Anhang; eingefügter Text wird wie üblich eingefügt). Bis zu 20 MB je Datei. Sie werden mit Name, Typ und Größe aufgelistet, und die Papierkorb-Schaltfläche
entfernt einen. Sie werden mit der Generierung gesendet, nicht mit der Verdichtung, und Sie können sie nur hinzufügen und löschen, solange
keine Generierung läuft.

Ob das Modell sie verwenden kann, hängt vom Modell und vom [Inferenzanbieter](../inference-providers.md) ab: Bilder
werden als Bilder gesendet, Audio nur als WAV oder MP3, andere Dateien als Dateien. Lehnt der Anbieter einen Anhang ab, erhalten Sie eine
Meldung, und es wird nichts generiert.

<a id="copying-the-result"></a>

## Das Ergebnis kopieren

**In Lore-Eintrag kopieren** ist verfügbar, wenn die Verdichtung ein Ergebnis hat. Der verdichtete Text wird zum **Inhalt** des
Eintrags, und der erzeugte Text vor der Verdichtung kommt in dessen **Notiz**. Beides wird ersetzt. Besteht die Verdichtung
aus einem Codeblock (der eingebaute Prompt verlangt das, damit sich der Text leicht kopieren lässt), wird der Codeblock darum
entfernt. Das Lorebook wird aktualisiert, und der Dialog bleibt offen; **Beenden** schließt ihn.
<a id="commands"></a>

## Befehle

Der Generator funktioniert auch ohne den Dialog, als drei [Befehle](../commands/index.md) für die Befehlszeile und für
[Agenten](../agents.md). Sie führen dieselben zwei Schritte aus wie der Dialog und speichern wie dieser nichts: Sie geben
den Text zurück, und ihn in einen Eintrag zu übernehmen (was **In Lore-Eintrag kopieren** tut), ist Sache des Aufrufers, sodass alle drei nur lesen. Das
Lorebook und der Eintrag werden per Nummer angegeben, wie in `/list-lorebooks` und `/list-lore-entries`; das Modell ist Ihr Standardmodell
und -protokoll.

| Befehl | Was er tut |
|---|---|
| `/list-lore-templates [template]` | Listet Ihre gespeicherten Generierungs-Prompts auf (Name, Länge, Textanfang) und den zuletzt verwendeten. Mit einem Namen gibt er den ganzen Text dieses Prompts zurück. |
| `/generate-lore-entry [prompt [template [lorebook [entry [order [scope [limit [images [compact]]]]]]]]]` | Erzeugt einen Text mit der Lore des Lorebooks, verdichtet ihn (wie `/compact-lore-entry`) und gibt den verdichteten Text zurück; mit `compact` `false` gibt er den erzeugten Text unverändert zurück. Der gesendete Text ist eine Vorlage, gefolgt vom Prompt des Aufrufers (siehe unten). Mit `images` betrachtet das Modell auch Bilder, wie bei den Anhängen des Dialogs. |
| `/compact-lore-entry text [lorebook [entry [order [scope [limit]]]]]` | Verdichtet den Text mit derselben Lore und gibt das Ergebnis ohne den umgebenden Codeblock zurück. |

Der Eintrag, für den der Text bestimmt ist, legt fest, welche Lore das Modell sieht. Geben Sie sein Handle oder seine Nummer als `entry` an (und das `lorebook`, in dem er steht, per Handle oder Nummer, wenn Sie die Nummer angeben), und die Lore ist dieselbe wie im
Dialog: mit `limit` `UP_TO_POSITION` (der Standard) die Einträge davor, der Eintrag selbst nie. Ein Eintrag, den es
noch nicht gibt, hat keine Nummer: Geben Sie stattdessen die `order` an, die er erhalten wird (die `order` von `/list-lore-entries`, niedriger kommt zuerst),
und das Modell sieht die Einträge vor dieser Reihenfolge; ohne beides wird der Text für einen neuen Eintrag nach allen anderen geschrieben.
`scope` ist `CURRENT_LOREBOOK` (der Standard) oder `ALL_LORE`, `limit` ist `UP_TO_POSITION` oder `ALL_ENTRIES`, wie im Dialog.

Eine Generierung ist nur so gut wie ihr Prompt, deshalb geht der Befehl immer von einem Ihrer gespeicherten Generierungs-Prompts aus (siehe
[Prompts](#prompts)): dem in `template` genannten oder, wenn keiner genannt ist, dem zuletzt verwendeten. Der `prompt` des Aufrufers
folgt ihm unter der Überschrift *Task for this entry* und ist der Ort für Thema, Fakten, Länge und Abschnitte,
worum die Vorlage bittet. `template` `none` sendet den Prompt allein, für einen Aufrufer, der den gesamten
Prompt selbst geschrieben hat, zum Beispiel nachdem er den Text einer Vorlage mit `/list-lore-templates` geholt und bearbeitet hat. Ein Befehl,
der mit einer Vorlage und ohne Prompt aufgerufen wird, sendet nur die Vorlage.

Die `images` von `/generate-lore-entry` sind die Bilder, die der Dialog an die Generierung anhängen würde. Ein [Agent](../agents.md) übergibt eine Liste mit
Pfaden von Bilddateien seines Arbeitsbereichs (`/refs/map.png`; höchstens 8, PNG, JPEG, GIF oder WebP, bei großen Bildern verkleinert), die Sie dort mit
**Datei hochladen** im Tab Workspace ablegen. Die Befehlsleiste kann kein Bild benennen, deshalb ist `images` für Agenten gedacht. Ihr Standardmodell betrachtet die
Bilder: Nimmt es keine Bilder an, schlägt der Befehl fehl und sagt das. Nur die Generierung nimmt Bilder, wie im Dialog; die Verdichtung arbeitet allein mit dem Text.

Der Parameter `compact` von `/generate-lore-entry` ist standardmäßig `true`: Der Befehl erzeugt und verdichtet in einem Aufruf, sodass ein [Agent](../agents.md) mit einem einzigen Befehl auskommt und den zweiten Schritt nicht vergessen kann. Übergeben Sie `compact` `false`, um den langen erzeugten Text zu erhalten (zum Beispiel um ihn durchzusehen oder zu bearbeiten), und führen Sie `/compact-lore-entry` später darauf aus.

Das Modell erhält hier keine Werkzeuge. Ein Aufrufer, der Namen möchte, fragt sie vorher ab, mit `/generate-names` des
[Name generator](name-generator.md) oder `/pick-real-names` des [Name provider](name-provider.md), und schreibt die, die ihm
gefallen, in den Prompt. Ein Agent kann auch den Text einer Vorlage aus `/list-lore-templates` nehmen, ändern und das
Ergebnis als Prompt übergeben.

<a id="storage"></a>

## Speicherung

Die Prompts und der Verdichtungs-Prompt werden mit Ihren Einstellungen gespeichert, daher sind sie in den [Datenbank-Backups](../administration/database-backups.md)
enthalten. Mit dem Lorebook wird nichts gespeichert; der erzeugte Text existiert nur im Dialog, bis Sie ihn kopieren.
