---
label: Lore Generator
order: 10
---

# Lore Generator

Lässt das Modell den Inhalt eines [Lorebook-Eintrags](../lorebooks/entries.md) für Sie schreiben. Es liest die Lore, die Sie bereits
haben, sodass der neue Eintrag zur Welt passt, und verdichtet das Ergebnis zu der kurzen, dichten Form, in der Lore-Einträge am besten funktionieren.

!!!
Der Lore Generator funktioniert im [Smartphone-Layout](../phone.md#extensions): Der Zauberstab-Button steht in der Zeile eines Eintrags, und im Fenster steht der Prompt über dem Ergebnis.
!!!

<a id="opening-the-generator"></a>

## Den Generator öffnen

Ist die Erweiterung installiert, erhält jede Zeile des Lorebook-Editors einen Zauberstab-Button (**Generate lore entry**). Er öffnet
den Generator für diesen Eintrag. Hat der Eintrag bereits Inhalt, weist der Dialog oben darauf hin: Wenn Sie das Ergebnis in
den Eintrag kopieren, wird der Inhalt ersetzt.

Andere Erweiterungen können dasselbe Fenster für einen eigenen Text öffnen: **Write with the Lore Generator** im Dialog eines
[temporären NPCs](temporary-npcs.md). Das Modell sieht dann die gesamte Lore des Buches, und **Use the text** tritt an die Stelle von
**Copy to Lore Entry**: Es gibt den verdichteten Text an diesen Dialog zurück und schließt das Fenster. Mit einem Lore-Eintrag wird
nichts gespeichert.

Auch der [Vollbild-Editor](../lorebooks/lorebooks.md#editing-in-full-screen) hat den Zauberstab: in jeder Zeile seiner Liste der
Einträge und als **Generate lore entry** in der Namenszeile eines Eintrags-Tabs. Was Sie in den Eintrag kopieren, erscheint sofort in seinem Tab.
Wird der Editor aus einem Buch geöffnet (über seinen Tab *Lorebook* oder den Lorebook-Tab der Geschichte), kennt er das Buch, sodass das Buch das Modell bezahlt,
wie auf der Lorebook-Seite.

Der Generator startet mit Ihrem **Default Model** und **Default Protocol** aus *Settings*, siehe
[Konto und Einstellungen](../account.md). Mit den Listen **Model** und **Protocols** unter der Kopfzeile des Dialogs können Sie
für diese Generierung ein anderes Modell oder Protokoll verwenden (die Auswahl wird nicht gespeichert); das Protokoll ist optional. Ohne Modell
zeigt er nur eine Warnung.

![Der Lore Generator](../../images/plugin-loregenerator.png)

<a id="what-the-model-sees"></a>

## Was das Modell sieht

Die beiden Auswahlfelder oben im Dialog bestimmen, welche Lore in die Anfrage kommt:

| Auswahl | |
|---|---|
| **Current Lorebook** (Standard) / **All Lore** | Nur die Einträge des Lorebooks, in dem der Eintrag liegt, unter Auslassung seiner [Unter-Lorebooks](../lorebooks/lorebooks.md); oder die Einträge dieses Lorebooks zusammen mit allen seinen Unter-Lorebooks. |
| **Only up to position (n)** (Standard) / **All entries** | *n* ist die Reihenfolge des Eintrags. Nur die Einträge, die vor ihm kommen, werden gezeigt (eine niedrigere Reihenfolge oder dieselbe Reihenfolge und früher erstellt), sodass das Modell auf dem aufbaut, was bereits existiert, und keine Lore bekommt, die nach dem Eintrag geschrieben wurde. *All entries* zeigt alles. |

Der Eintrag, den Sie generieren, ist nie enthalten, mit oder ohne Inhalt. Ob andere Einträge oder Lorebooks
aktiviert sind, ihre Tags und Filter und ihr Einfügemodus werden ignoriert: Was Sie hier auswählen, wird gesendet, in der
Reihenfolge, in der die Einträge in einen Prompt eingefügt werden. Die Templates der Einträge werden wie üblich verarbeitet.

## Prompts

Der Generierungs-Prompt ist das, was Sie das Modell schreiben lassen. Die Prompts stehen in der Liste neben den Auswahlfeldern, in derselben
oberen Zeile; der Text des ausgewählten steht im Textbereich links, und Sie können ihn für eine einzelne
Generierung ändern, ohne zu speichern. Die beiden Hälften des Dialogs sind durch einen Teiler getrennt, den Sie ziehen können.

| Button | |
|---|---|
| **Save** | Speichert den Text unter dem ausgewählten Namen. |
| **Save as** | Fragt nach einem Namen und speichert den Text als neuen Prompt (oder ersetzt nach Rückfrage einen mit diesem Namen). |
| **Delete** | Löscht den ausgewählten Prompt. Wird der letzte gelöscht, kommt der eingebaute Prompt `DEFAULT` zurück. |

Der eingebaute Prompt hat Platzhalter in Klammern (das Thema, die aufzunehmenden Einzelheiten, die Länge, die Struktur):
Füllen Sie sie aus, bevor Sie ihn ausführen. Prompts gehören zu Ihrem Konto, und der zuletzt verwendete ist beim nächsten Öffnen
des Dialogs wieder ausgewählt.

<a id="managing-the-prompts-in-the-settings"></a>

### Die Prompts in den Einstellungen verwalten

*Settings → Extension Settings → Lore Generator* listet alle Ihre Generierungs-Prompts mit der ersten Zeile eines jeden auf. Wählen Sie einen aus,
um seinen Text unter der Liste zu bearbeiten. **New** fügt unter einem von Ihnen vergebenen Namen einen leeren Prompt hinzu, **Rename** ändert den Namen (der
Prompt behält seinen Platz und bleibt der zuletzt verwendete, wenn er es war), **Duplicate** kopiert den ausgewählten Prompt direkt unter ihn als
*name (copy)*, und **Delete** entfernt ihn nach Rückfrage; wird der letzte gelöscht, kommt der eingebaute Prompt `DEFAULT`
zurück. Wie bei den anderen Einstellungen werden die Änderungen gespeichert, wenn Sie auf der Einstellungsseite auf **Save** klicken.

<a id="generation-and-compaction"></a>

## Generierung und Verdichtung

Die rechte Seite hat zwei Tabs.

**Generation** - **Run Generation** sendet die Lore, gefolgt vom Generierungs-Prompt. Die Antwort erscheint, während sie
geschrieben wird, mit dem Reasoning des Modells (falls es eines gibt) in einem Abschnitt *Thinking Process* darüber. **Stop** (anstelle von
*Run Generation*) beendet sie vorzeitig; was bis dahin geschrieben wurde, bleibt erhalten.

**Compaction** - verfügbar, sobald es eine Generierung gibt. **Run Compaction** sendet dieselbe Lore, gefolgt vom
Verdichtungs-Prompt, in dem der generierte Text enthalten ist, und das Modell verdichtet ihn zu einem kompakten Eintrag. Der Verdichtungs-Prompt
wird unter *Settings → Extension Settings → Lore Generator* festgelegt; ist er leer, wird der eingebaute verwendet (er
entfernt die Prosa und behält die Fakten). Wenn Sie die Generierung erneut ausführen, wird die Verdichtung verworfen.

![Die Verdichtung eines generierten Eintrags](../../images/plugin-loregenerator-compaction.png)

Während das Modell arbeitet, sind alle Bedienelemente außer **Stop** gesperrt; auch den Dialog können Sie nicht schließen.

<a id="remembered-per-entry"></a>

### Pro Eintrag gemerkt

Wenn Sie **Copy to Lore Entry** verwenden, werden die Optionen dieser Generierung mit dem Eintrag gespeichert: der Prompt-Text, welcher gespeicherte
Prompt es war, die Auswahl für Lore und Einträge und die markierten Namenskategorien. Öffnen Sie den Generator für diesen Eintrag
erneut, werden sie wiederhergestellt und haben Vorrang vor dem zuletzt verwendeten Prompt und Ihren gespeicherten Namenskategorien. Ein Eintrag, in den
nie generiert wurde, öffnet sich mit den üblichen Standardwerten. Die Optionen gehören zum Eintrag, sodass sie mit Backups und
Exporten des Lorebooks mitwandern.

### Tools

Ist eine Suite von [Tools für das Modell](tools.md) installiert (Namen vom [Name generator](name-generator.md) oder vom
[Name provider](name-provider.md), Orte vom [Place provider](place-provider.md)), hat die obere Zeile einen Button **Tools**.
Er öffnet das Fenster, in dem Sie wählen, welche Suiten und bei denen mit Kategorien welche Kategorien das Modell verwenden darf; siehe
[Tools für das Modell](tools.md) zur Funktionsweise. Solange etwas angehakt ist, kann das Modell die Tools während der
Generierung aufrufen (nicht bei der Verdichtung), und der Hinweis jeder Suite, die es erhält, wird an das Ende des Generierungs-Prompts angehängt. Die Auswahl
wird mit Ihrem Konto und mit dem Eintrag gespeichert.

<a id="attachments"></a>

### Anhänge

Unter dem Prompt können Sie Dateien hinzufügen, die das Modell ansehen soll: Referenzbilder, eine Karte, ein Figurenblatt. Ziehen Sie sie auf
den Upload-Bereich, wählen Sie sie aus oder fügen Sie sie mit Ctrl+V in den Prompt ein (ein Screenshot oder eine kopierte Datei wird zu einem
Anhang; eingefügter Text wird wie üblich eingefügt). Bis zu 20 MB je Datei. Sie werden mit Name, Typ und Größe aufgelistet, und der Papierkorb-Button
entfernt eine. Sie werden mit der Generierung gesendet, nicht mit der Verdichtung, und Sie können sie nur hinzufügen und löschen, solange
keine Generierung läuft.

Ob das Modell sie verwenden kann, hängt vom Modell und vom [Inferenzanbieter](../inference-providers.md) ab: Bilder
werden als Bilder gesendet, Audio nur als WAV oder MP3, andere Dateien als Dateien. Lehnt der Anbieter einen Anhang ab, erhalten Sie eine
Meldung, und es wird nichts generiert.

<a id="copying-the-result"></a>

## Das Ergebnis kopieren

**Copy to Lore Entry** ist verfügbar, wenn die Verdichtung ein Ergebnis hat. Der verdichtete Text wird zum **content** des
Eintrags, und der generierte Text vor der Verdichtung kommt in seine **note**. Beide werden ersetzt. Besteht die Verdichtung
aus einem Codeblock (der eingebaute Prompt verlangt das, damit sich der Text leicht kopieren lässt), wird der Codeblock darum
entfernt. Das Lorebook wird aktualisiert, und der Dialog bleibt offen; **Exit** schließt ihn.
<a id="commands"></a>

## Befehle

Der Generator funktioniert auch ohne den Dialog, als drei [Befehle](../commands/index.md) für die Befehlszeile und für
[Agenten](../agents.md). Sie führen dieselben zwei Schritte aus wie der Dialog und speichern, wie der Dialog, nichts: Sie geben
den Text zurück, und ihn in einen Eintrag zu übernehmen (was **Copy to Lore Entry** tut), ist Sache des Aufrufers, sodass alle drei nur lesen. Das
Lorebook und der Eintrag werden mit ihrer Nummer angegeben, wie bei `/list-lorebooks` und `/list-lore-entries`; das Modell ist Ihr Standardmodell
und -protokoll.

| Befehl | Was er tut |
|---|---|
| `/list-lore-templates [template]` | Listet Ihre gespeicherten Generierungs-Prompts auf (Name, Länge, Textanfang) und den zuletzt verwendeten. Mit einem Namen gibt er den ganzen Text dieses Prompts zurück. |
| `/generate-lore-entry [prompt [template [lorebook [entry [order [scope [limit [images [compact]]]]]]]]]` | Generiert einen Text mit der Lore des Lorebooks, verdichtet ihn (wie `/compact-lore-entry`) und gibt den verdichteten Text zurück; mit `compact` `false` gibt er den generierten Text unverändert zurück. Der gesendete Text besteht aus einem Template, gefolgt vom Prompt des Aufrufers (siehe unten). Mit `images` sieht das Modell auch Bilder, wie bei den Anhängen des Dialogs. |
| `/compact-lore-entry text [lorebook [entry [order [scope [limit]]]]]` | Verdichtet den Text mit derselben Lore und gibt das Ergebnis ohne den Codeblock darum zurück. |

Der Eintrag, für den der Text gedacht ist, bestimmt, welche Lore das Modell sieht. Geben Sie sein Handle oder seine Nummer als `entry` an (und das `lorebook`, in dem er liegt, per Handle oder Nummer, wenn Sie die Nummer angeben), und die Lore ist dieselbe wie im
Dialog: mit `limit` `UP_TO_POSITION` (dem Standard) die Einträge davor, der Eintrag selbst nie. Ein Eintrag, den es
noch nicht gibt, hat keine Nummer: Geben Sie stattdessen die `order` an, die er erhalten wird (die `order` von `/list-lore-entries`, niedriger kommt zuerst),
und das Modell sieht die Einträge vor dieser Reihenfolge; ohne beides wird der Text für einen neuen Eintrag nach allen anderen geschrieben.
`scope` ist `CURRENT_LOREBOOK` (der Standard) oder `ALL_LORE`, `limit` ist `UP_TO_POSITION` oder `ALL_ENTRIES`, wie im Dialog.

Eine Generierung ist nur so gut wie ihr Prompt, daher geht der Befehl immer von einem Ihrer gespeicherten Generierungs-Prompts aus (siehe
[Prompts](#prompts)): dem in `template` genannten oder, wenn keiner genannt ist, dem zuletzt verwendeten. Der `prompt` des Aufrufers
folgt ihm unter der Überschrift *Task for this entry* und ist der Ort für das Thema, die Fakten, die Länge und die Abschnitte,
worum das Template bittet. `template` `none` sendet den Prompt allein, für einen Aufrufer, der den gesamten
Prompt selbst geschrieben hat, zum Beispiel nachdem er den Text eines Templates von `/list-lore-templates` geholt und bearbeitet hat. Ein Befehl,
der mit einem Template und ohne Prompt aufgerufen wird, sendet nur das Template.

Die `images` von `/generate-lore-entry` sind die Bilder, die der Dialog an die Generierung anhängen würde. Ein [Agent](../agents.md) übergibt eine Liste von
Pfaden zu Bilddateien seines Arbeitsbereichs (`/refs/map.png`; höchstens 8, PNG, JPEG, GIF oder WebP, bei großen Bildern verkleinert), die Sie dort mit
**Upload file** im Tab Workspace ablegen. Die Befehlsleiste hat keine Möglichkeit, ein Bild zu benennen, daher ist `images` für Agenten gedacht. Ihr Standardmodell sieht die
Bilder: Nimmt es keine Bilder an, schlägt der Befehl fehl und sagt das. Nur die Generierung nimmt Bilder, wie im Dialog; die Verdichtung arbeitet allein mit dem Text.

Der Parameter `compact` von `/generate-lore-entry` ist standardmäßig `true`: Der Befehl generiert und verdichtet in einem Aufruf, sodass ein [Agent](../agents.md) nur einen Befehl braucht und den zweiten Schritt nicht vergessen kann. Übergeben Sie `compact` `false`, um den langen generierten Text zu erhalten (zum Beispiel zum Prüfen oder Bearbeiten), und führen Sie später `/compact-lore-entry` darauf aus.

Das Modell erhält hier keine Tools. Ein Aufrufer, der Namen möchte, fragt sie vorher ab, mit `/generate-names` des
[Name generator](name-generator.md) oder `/pick-real-names` des [Name provider](name-provider.md), und schreibt die, die ihm
gefallen, in den Prompt. Ein Agent kann auch den Text eines Templates von `/list-lore-templates` holen, ihn ändern und das
Ergebnis als Prompt übergeben.

<a id="storage"></a>

## Speicherung

Die Prompts und der Verdichtungs-Prompt werden mit Ihren Einstellungen gespeichert, sodass [Datenbank-Backups](../administration/database-backups.md)
sie enthalten. Mit dem Lorebook wird nichts gespeichert; der generierte Text existiert nur im Dialog, bis Sie ihn kopieren.
