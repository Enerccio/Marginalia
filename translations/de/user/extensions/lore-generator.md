---
label: Lore-Generator
order: 10
---

# Lore-Generator

Lässt das Modell den Inhalt eines [Lorebook-Eintrags](../lorebooks/entries.md) für dich schreiben. Es liest die Lore, die du bereits hast, sodass der neue Eintrag zur Welt passt, und verdichtet das Ergebnis in die kurze, dichte Form, in der Lore-Einträge am besten funktionieren.

!!!
Der Lore-Generator funktioniert im [Smartphone-Layout](../phone.md#extensions): Der Zauberstab-Button befindet sich in der Zeile eines Eintrags, und im Fenster steht der Prompt über dem Ergebnis.
!!!

<a id="opening-the-generator"></a>

## Den Generator öffnen

Ist die Erweiterung installiert, erhält jede Zeile des Lorebook-Editors einen Zauberstab-Button (**Lore-Eintrag generieren**). Er öffnet den Generator für diesen Eintrag. Hat der Eintrag bereits Inhalt, weist der Dialog oben darauf hin: Wenn du das Ergebnis in den Eintrag kopierst, wird der Inhalt ersetzt.

Andere Erweiterungen können dasselbe Fenster für einen eigenen Text öffnen: **Mit dem Lore-Generator schreiben** im Dialog eines [temporären NPCs](temporary-npcs.md). Das Modell sieht dann die gesamte Lore des Buches, und **Text übernehmen** tritt an die Stelle von **In Lore-Eintrag kopieren**: Es gibt den verdichteten Text an diesen Dialog zurück und schließt das Fenster. Mit einem Lore-Eintrag wird nichts gespeichert.

Der [Vollbild-Editor](../lorebooks/lorebooks.md#editing-in-full-screen) hat den Zauberstab ebenfalls: in jeder Zeile seiner Eintragsliste und als **Lore-Eintrag generieren** in der Namenszeile eines Eintrags-Tabs. Was du in den Eintrag kopierst, erscheint sofort in dessen Tab. Wird der Editor aus einem Buch heraus geöffnet (über seinen Tab *Lorebook* oder den Lorebook-Tab der Geschichte), kennt er das Buch, sodass das Buch das Modell bezahlt wie auf der Lorebook-Seite.

Der Generator startet mit deinem **Standardmodell** und **Standardprotokoll** aus den **Einstellungen**, siehe [Konto & Einstellungen](../account.md). Mit den Listen **Modell** und **Protokolle** unter der Kopfzeile des Dialogs kannst du für diese Generierung ein anderes Modell oder Protokoll verwenden (die Auswahl wird nicht gespeichert); das Protokoll ist optional. Ohne Modell erscheint nur eine Warnung.

![Der Lore-Generator](../../images/plugin-loregenerator.png)

<a id="what-the-model-sees"></a>

## Was das Modell sieht

Die beiden Auswahlmöglichkeiten oben im Dialog bestimmen, welche Lore in die Anfrage aufgenommen wird:

| Auswahl | |
|---|---|
| **Aktuelles Lorebook** (Standard) / **Gesamte Lore** | Nur die Einträge des Lorebooks, in dem der Eintrag liegt, ohne seine [Unter-Lorebooks](../lorebooks/lorebooks.md); oder die Einträge dieses Lorebooks zusammen mit allen seinen Unter-Lorebooks. |
| **Only up to position (n)** (Standard) / **Alle Einträge** | *n* ist die Reihenfolge des Eintrags. Es werden nur die Einträge gezeigt, die davor kommen (eine niedrigere Reihenfolge, oder dieselbe Reihenfolge und früher erstellt), sodass das Modell auf dem aufbaut, was schon existiert, und keine Lore erhält, die erst nach dem Eintrag geschrieben wurde. *Alle Einträge* zeigt alles. |

Der Eintrag, den du generierst, ist nie enthalten, ob mit oder ohne Inhalt. Ob andere Einträge oder Lorebooks aktiviert sind, ihre Tags und Filter sowie ihr Einfügemodus werden ignoriert: Was du hier auswählst, wird gesendet, und zwar in der Reihenfolge, in der die Einträge in einen Prompt eingefügt werden. Die Templates der Einträge werden wie gewohnt verarbeitet.

## Prompts

Der Generierungs-Prompt ist das, worum du das Modell zum Schreiben bittest. Die Prompts sind in der Auswahlliste neben den Auswahlmöglichkeiten in derselben oberen Zeile aufgeführt; der Text des ausgewählten steht im Textfeld links, und du kannst ihn für eine einzelne Generierung ändern, ohne ihn zu speichern. Die beiden Hälften des Dialogs sind durch einen Teiler getrennt, den du ziehen kannst.

| Button | |
|---|---|
| **Speichern** | Speichert den Text unter dem ausgewählten Namen. |
| **Speichern unter** | Fragt nach einem Namen und speichert den Text als neuen Prompt (oder ersetzt nach Rückfrage einen Prompt mit diesem Namen). |
| **Löschen** | Löscht den ausgewählten Prompt. Wird der letzte gelöscht, kommt der eingebaute Prompt `DEFAULT` zurück. |

Der eingebaute Prompt enthält Platzhalter in Klammern (das Thema, die aufzunehmenden Details, die Länge, die Struktur): Fülle sie aus, bevor du ihn ausführst. Prompts gehören zu deinem Konto, und der zuletzt verwendete ist beim nächsten Öffnen des Dialogs wieder ausgewählt.

<a id="managing-the-prompts-in-the-settings"></a>

### Die Prompts in den Einstellungen verwalten

*Einstellungen → Extension Settings → Lore Generator* listet alle deine Generierungs-Prompts mit der jeweils ersten Zeile auf. Wähle einen aus, um seinen Text unter der Liste zu bearbeiten. **Neu** fügt unter einem Namen, den du vergibst, einen leeren Prompt hinzu, **Umbenennen** ändert den Namen (der Prompt behält seinen Platz und bleibt der zuletzt verwendete, falls er es war), **Duplizieren** kopiert den ausgewählten Prompt direkt unter sich als *Name (copy)*, und **Löschen** entfernt ihn nach einer Rückfrage; wird der letzte gelöscht, kommt der eingebaute Prompt `DEFAULT` zurück. Wie die übrigen Einstellungen werden die Änderungen gespeichert, wenn du auf der Einstellungsseite auf **Speichern** klickst.

<a id="generation-and-compaction"></a>

## Generierung und Verdichtung

Die rechte Seite hat zwei Tabs.

**Generierung** - **Generierung ausführen** sendet die Lore, gefolgt vom Generierungs-Prompt. Die Antwort erscheint, während sie geschrieben wird, mit den Überlegungen des Modells (falls es welche liefert) in einem Abschnitt *Denkprozess* darüber. **Stopp** (anstelle von *Generierung ausführen*) beendet sie vorzeitig; was bis dahin geschrieben wurde, bleibt erhalten.

**Verdichtung** - verfügbar, sobald es eine Generierung gibt. **Verdichtung ausführen** sendet dieselbe Lore, gefolgt vom Verdichtungs-Prompt, in den der generierte Text eingefügt ist, und das Modell kondensiert ihn zu einem kompakten Eintrag. Der Verdichtungs-Prompt wird unter *Einstellungen → Extension Settings → Lore Generator* festgelegt; ist er leer, wird der eingebaute verwendet (er entfernt die Prosa und behält die Fakten). Führst du die Generierung erneut aus, wird die Verdichtung verworfen.

![Die Verdichtung eines generierten Eintrags](../../images/plugin-loregenerator-compaction.png)

Solange das Modell arbeitet, sind alle Bedienelemente außer **Stopp** gesperrt; auch den Dialog kannst du nicht schließen.

<a id="remembered-per-entry"></a>

### Pro Eintrag gespeichert

Wenn du **In Lore-Eintrag kopieren** wählst, werden die Optionen dieser Generierung mit dem Eintrag gespeichert: der Prompt-Text, aus welchem gespeicherten Prompt er stammt, die Auswahl zu Lore und Einträgen und die angehakten Namenskategorien. Öffnest du den Generator für diesen Eintrag erneut, werden sie wiederhergestellt und haben Vorrang vor dem zuletzt verwendeten Prompt und deinen gespeicherten Namenskategorien. Ein Eintrag, für den nie generiert wurde, öffnet sich mit den üblichen Standardwerten. Die Optionen gehören zum Eintrag, sodass sie in Backups und Exporten des Lorebooks mitwandern.

<a id="tools"></a>

### Werkzeuge

Ist eine Suite von [Werkzeugen für das Modell](tools.md) installiert (Namen aus dem [Namensgenerator](name-generator.md) oder dem [Namensanbieter](name-provider.md), Orte aus dem [Ortsanbieter](place-provider.md)), hat die obere Zeile einen Button **Tools**. Er öffnet das Fenster, in dem du auswählst, welche Suiten und, bei denen mit Kategorien, welche Kategorien das Modell verwenden darf; wie das funktioniert, steht unter [Werkzeuge für das Modell](tools.md). Solange etwas angehakt ist, kann das Modell die Werkzeuge während der Generierung aufrufen (nicht während der Verdichtung), und der Hinweis jeder Suite, die es erhält, wird ans Ende des Generierungs-Prompts angehängt. Die Auswahl wird mit deinem Konto und mit dem Eintrag gespeichert.

<a id="attachments"></a>

### Anhänge

Unter dem Prompt kannst du Dateien hinzufügen, die sich das Modell ansehen soll: Referenzbilder, eine Karte, einen Charakterbogen. Ziehe sie auf den Upload-Bereich, wähle sie aus oder füge sie mit Ctrl+V in den Prompt ein (ein Screenshot oder eine kopierte Datei wird zum Anhang; eingefügter Text wird wie gewohnt eingesetzt). Bis zu 20 MB pro Datei. Sie werden mit Name, Typ und Größe aufgelistet, und der Papierkorb-Button entfernt eine Datei. Sie werden mit der Generierung gesendet, nicht mit der Verdichtung, und du kannst sie nur hinzufügen und löschen, solange keine Generierung läuft.

Ob das Modell sie verwenden kann, hängt vom Modell und vom [Inferenzanbieter](../inference-providers.md) ab: Bilder werden als Bilder gesendet, Audio nur als WAV oder MP3, andere Dateien als Dateien. Lehnt der Anbieter einen Anhang ab, erhältst du eine Meldung, und es wird nichts generiert.

<a id="copying-the-result"></a>

## Das Ergebnis kopieren

**In Lore-Eintrag kopieren** ist verfügbar, wenn die Verdichtung ein Ergebnis hat. Der verdichtete Text wird zum **Inhalt** des Eintrags, und der generierte Text vor der Verdichtung kommt in dessen **Notiz**. Beides wird ersetzt. Besteht die Verdichtung aus einem einzigen Codeblock (der eingebaute Prompt verlangt das, damit sich der Text leicht kopieren lässt), wird der umgebende Codeblock entfernt. Das Lorebook wird aktualisiert, und der Dialog bleibt geöffnet; **Beenden** schließt ihn.
<a id="commands"></a>

## Befehle

Der Generator funktioniert auch ohne den Dialog, und zwar als drei [Befehle](../commands/index.md) für die Befehlszeile und für
[Agenten](../agents.md). Sie führen dieselben zwei Schritte aus wie der Dialog und speichern, wie der Dialog, nichts: Sie geben
den Text zurück, und ihn in einen Eintrag zu übernehmen (was **In Lore-Eintrag kopieren** tut), ist Sache des Aufrufers, sodass alle drei nur lesen. Das
Lorebook und der Eintrag werden per Nummer angegeben, wie in `/list-lorebooks` und `/list-lore-entries`; das Modell ist dein Standardmodell
und -protokoll.

| Befehl | Was er tut |
|---|---|
| `/list-lore-templates [template]` | Listet deine gespeicherten Generierungs-Prompts auf (Name, Länge, Textanfang) sowie den zuletzt verwendeten. Mit einem Namen gibt er den vollständigen Text dieses Prompts zurück. |
| `/generate-lore-entry [prompt [template [lorebook [entry [order [scope [limit [images [compact]]]]]]]]]` | Generiert einen Text mit dem Lore des Lorebooks, verdichtet ihn (wie `/compact-lore-entry`) und gibt den verdichteten Text zurück; mit `compact` `false` gibt er den generierten Text unverändert zurück. Der gesendete Text besteht aus einer Vorlage, gefolgt vom Prompt des Aufrufers (siehe unten). Mit `images` betrachtet das Modell auch Bilder, wie bei den Anhängen des Dialogs. |
| `/compact-lore-entry text [lorebook [entry [order [scope [limit]]]]]` | Verdichtet den Text mit demselben Lore und gibt das Ergebnis ohne den umgebenden Codeblock zurück. |

Der Eintrag, für den der Text gedacht ist, bestimmt, welchen Lore das Modell sieht. Gib sein Handle oder seine Nummer als `entry` an (und bei der Nummer zusätzlich das `lorebook`, in dem er liegt, per Handle oder Nummer), dann ist der Lore derselbe wie im
Dialog: mit `limit` `UP_TO_POSITION` (Standard) die Einträge davor, der Eintrag selbst nie. Ein Eintrag, den es noch nicht
gibt, hat keine Nummer: Gib stattdessen die `order` an, die er bekommen wird (die `order` von `/list-lore-entries`, niedriger kommt zuerst),
und das Modell sieht die Einträge vor dieser Reihenfolge; ohne beides wird der Text für einen neuen Eintrag nach allen anderen geschrieben.
`scope` ist `CURRENT_LOREBOOK` (Standard) oder `ALL_LORE`, `limit` ist `UP_TO_POSITION` oder `ALL_ENTRIES`, wie im Dialog.

Eine Generierung ist nur so gut wie ihr Prompt, deshalb geht der Befehl immer von einem deiner gespeicherten Generierungs-Prompts aus (siehe
[Prompts](#prompts)): dem, der in `template` genannt wird, oder dem zuletzt verwendeten, wenn keiner genannt ist. Der `prompt` des Aufrufers
folgt darauf unter der Überschrift *Task for this entry*, und dort gehören Thema, Fakten, Länge und Abschnitte hinein,
wonach die Vorlage fragt. `template` `none` sendet nur den Prompt, für einen Aufrufer, der den gesamten
Prompt selbst geschrieben hat, zum Beispiel nachdem er den Text einer Vorlage von `/list-lore-templates` geholt und bearbeitet hat. Ein Befehl,
der mit einer Vorlage und ohne Prompt aufgerufen wird, sendet nur die Vorlage.

Die `images` von `/generate-lore-entry` sind die Bilder, die der Dialog der Generierung anhängen würde. Ein [Agent](../agents.md) übergibt eine Liste von
Pfaden zu Bilddateien seines Arbeitsbereichs (`/refs/map.png`; höchstens 8, PNG, JPEG, GIF oder WebP, bei Größe verkleinert), die du dort mit
**Datei hochladen** im Tab Workspace ablegst. Die Befehlsleiste bietet keine Möglichkeit, ein Bild anzugeben, daher ist `images` für Agenten gedacht. Es ist dein Standardmodell, das die
Bilder betrachtet: Nimmt es keine Bilder an, schlägt der Befehl fehl und sagt das auch. Nur die Generierung nimmt Bilder entgegen, wie im Dialog; die Verdichtung arbeitet allein mit dem Text.

Der Parameter `compact` von `/generate-lore-entry` steht standardmäßig auf `true`: Der Befehl generiert und verdichtet in einem Aufruf, sodass ein [Agent](../agents.md) nur einen einzigen Befehl braucht und den zweiten Schritt nicht vergessen kann. Übergib `compact` `false`, um den langen generierten Text zu erhalten (zum Beispiel, um ihn zu prüfen oder zu bearbeiten), und führe `/compact-lore-entry` später darauf aus.

Das Modell bekommt hier keine Werkzeuge. Ein Aufrufer, der Namen möchte, fragt zuerst danach, mit `/generate-names` des
[Namensgenerators](name-generator.md) oder `/pick-real-names` des [Namensanbieters](name-provider.md), und schreibt die, die ihm
gefallen, in den Prompt. Ein Agent kann auch den Text einer Vorlage von `/list-lore-templates` holen, ändern und das
Ergebnis als Prompt übergeben.

<a id="storage"></a>

## Speicherung

Die Prompts und der Verdichtungs-Prompt werden mit deinen Einstellungen gespeichert, sodass [Datenbank-Backups](../administration/database-backups.md)
sie enthalten. Mit dem Lorebook wird nichts gespeichert; der generierte Text existiert nur im Dialog, bis du ihn kopierst.
