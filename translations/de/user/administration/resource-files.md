---
label: Ressourcendateien
order: 85
---

# Ressourcendateien

Die Dateien von [Ressourcen](../resources.md) (die Bilder, die Nutzer an Story-Abschnitte anhängen, hochgeladene Dateien) werden im
Datenordner jedes Nutzers gespeichert, in `data/<login>/images` und `data/<login>/resources`. Wenn du eine Ressource löschst oder ihren
Inhalt ersetzt, ändert sich nur die Datenbank: Die Datei bleibt auf der Festplatte, und weder die [Bereinigung](cleanup.md) noch sonst etwas
entfernt sie. **Ressourcendateien** findet die Dateien, die nichts mehr verwendet, lässt dich sie herunterladen und löscht sie von der
Festplatte, damit du den Speicherplatz zurückbekommst.

<a id="cleaning-up-the-files"></a>

## Dateien bereinigen

1. Öffne den Tab **Ressourcendateien** der Admin-Seite und klicke auf **Dateien scannen**. Ein Fortschrittsbalken zeigt die Ordner, die gerade gelesen werden.
   Dabei wird nichts verändert.
2. Die Tabelle listet die Dateien auf, **auf die keine Ressource verweist**: den Pfad (`<user folder>/images/<file>`), die Größe und das Datum der
   letzten Änderung. Alle sind angehakt. Entferne den Haken bei dem, was du behalten willst; **Alle auswählen** und **Keine auswählen** ändern
   alle auf einmal, und der Pfeil in der Kopfzeile der ersten Spalte macht dasselbe. Eine Zeile über der Tabelle zeigt, wie viele der Dateien
   unbenutzt sind, wie groß sie zusammen sind und wie viele angehakt sind.
3. Klicke optional auf **Als ZIP herunterladen**, um die angehakten Dateien in einem Archiv zu erhalten (die Einträge sind nach ihrem Pfad benannt), oder auf den
   Pfeil in einer Zeile für eine einzelne Datei. Das ist die Sicherung, die du vor dem Löschen aufbewahren solltest.
4. **Ausgewählte löschen** entfernt die angehakten Dateien von der Festplatte, nachdem du bestätigt hast. **Schließen** leert die Tabelle, ohne
   etwas zu löschen.

![Der Tab Ressourcendateien nach einem Scan](../../images/admin-resource-files.png)

!!!warning
Gelöschte Dateien lassen sich nicht wiederherstellen. Lade sie im Zweifelsfall vorher als ZIP herunter.
!!!

<a id="what-counts-as-used"></a>

## Was als benutzt gilt

Eine Datei gilt als benutzt, wenn **irgendeine Ressource irgendeines Nutzers auf sie verweist**, auch eine gelöschte: Eine Ressource im
[Papierkorb](../trash.md) lässt sich wiederherstellen, und ihr Bild muss dann wieder funktionieren. Die Dateien gelöschter Ressourcen werden also
erst aufgelistet, nachdem die [Bereinigung](cleanup.md) die Ressourcen aus der Datenbank entfernt hat, zusammen mit den Dateien von Inhalten, die
ersetzt wurden (die alte Datei bleibt zurück), und Dateien, die fehlgeschlagene Uploads hinterlassen haben.

Die Dateien werden anhand ihres Namens (eine zufällige Kennung) verglichen, in den Ordnern aller Nutzer, auch in den `<login>-deleted`-Ordnern
gelöschter Nutzer: Deren Dateien gelten weiterhin als *benutzt*, bis die Bereinigung den Nutzer und seine Ressourcen endgültig entfernt.

Die Dateien, die Marginalia in den verwalteten [Speicherorten](storage-locations.md) abgelegt hat, werden ebenfalls gescannt; die Tabelle zeigt den Namen
des Speicherorts vor dem Pfad. Eine Datei dort wird aufgelistet, sobald sie eine Stunde alt ist, sodass ein Upload, der noch läuft, sicher ist. Verknüpfte
Speicherorte und Speicherorte, deren Festplatte nicht vorhanden ist, werden nie angetastet.

Ansonsten werden nur die Ordner `images` und `resources` der Ordner im Datenordner gelesen, sonst nichts (Datenbank-Backups,
Agent-Arbeitsbereiche und so weiter bleiben unberührt).

Eine Datei, die ein Nutzer nach dem Scan hochlädt, wird nicht gelöscht: **Ausgewählte löschen** liest die Datenbank erneut und behält die Dateien, auf die
Ressourcen bis dahin verweisen (die Meldung nennt, wie viele Dateien behalten wurden).

Der Scan liest den Datenordner, was bei vielen Dateien eine Weile dauern kann; **Stopp** am Fortschrittsbalken bricht ihn ab.
