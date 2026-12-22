---
label: Ressourcendateien
order: 85
---

# Ressourcendateien

Die Dateien von [Ressourcen](../resources.md) (die Bilder, die Benutzer an Geschichtsabschnitte anhängen, hochgeladene Dateien) werden im
Datenordner jedes Benutzers gespeichert, in `data/<login>/images` und `data/<login>/resources`. Wenn du eine Ressource löschst oder ihren
Inhalt ersetzt, ändert sich nur die Datenbank: Die Datei bleibt auf der Festplatte, und weder die [Bereinigung](cleanup.md) noch
sonst etwas entfernt sie. **Ressourcendateien** findet die Dateien, die nichts mehr verwendet, lässt dich sie herunterladen und löscht sie von der
Festplatte, um den Speicherplatz zurückzugewinnen.

<a id="cleaning-up-the-files"></a>

## Dateien bereinigen

1. Öffne den Tab **Ressourcendateien** auf der Admin-Seite und klicke auf **Dateien scannen**. Ein Fortschrittsbalken zeigt die Ordner an, die gerade gelesen werden.
   Dabei wird nichts verändert.
2. Die Tabelle listet die Dateien auf, **auf die keine Ressource verweist**: den Pfad (`<user folder>/images/<file>`), die Größe und das Datum der
   letzten Änderung. Alle sind angehakt. Entferne den Haken bei dem, was du behalten möchtest; **Alle auswählen** und **Keine auswählen** ändern
   alle auf einmal, und der Pfeil in der Kopfzeile der ersten Spalte tut dasselbe. Eine Zeile über der Tabelle zeigt, wie viele der Dateien
   unbenutzt sind, wie groß sie zusammen sind und wie viele angehakt sind.
3. Klicke optional auf **Als ZIP herunterladen**, um die angehakten Dateien in einem Archiv zu erhalten (die Einträge sind nach ihrem Pfad benannt), oder
   auf den Pfeil in einer Zeile für eine einzelne Datei. Das ist die Sicherung, die du vor dem Löschen aufbewahren solltest.
4. **Ausgewählte löschen** entfernt die angehakten Dateien nach deiner Bestätigung von der Festplatte. **Schließen** leert die Tabelle, ohne
   etwas zu löschen.

![Der Tab Ressourcendateien nach einem Scan](../../images/admin-resource-files.png)

!!!warning
Gelöschte Dateien lassen sich nicht wiederherstellen. Lade sie im Zweifelsfall zuerst als ZIP herunter.
!!!

<a id="what-counts-as-used"></a>

## Was als verwendet gilt

Eine Datei gilt als verwendet, wenn **irgendeine Ressource irgendeines Benutzers auf sie verweist**, auch eine gelöschte: Eine Ressource im
[Papierkorb](../trash.md) lässt sich wiederherstellen, und ihr Bild muss dann wieder funktionieren. Die Dateien gelöschter Ressourcen werden daher erst aufgelistet,
nachdem die [Bereinigung](cleanup.md) die Ressourcen aus der Datenbank entfernt hat, zusammen mit den Dateien von ersetzten Inhalten (die alte Datei bleibt
zurück) und Dateien, die fehlgeschlagene Uploads hinterlassen haben.

Die Dateien werden anhand ihres Namens (eine zufällige Kennung) verglichen, und zwar in den Ordnern aller Benutzer, auch in den `<login>-deleted`-Ordnern
gelöschter Benutzer: Deren Dateien bleiben *verwendet*, bis die Bereinigung den Benutzer und seine Ressourcen endgültig entfernt.

Gelesen werden nur die Ordner `images` und `resources` in den Ordnern des Datenordners, sonst nichts (Datenbanksicherungen,
Agenten-Arbeitsbereiche und so weiter werden nicht angetastet).

Eine Datei, die ein Benutzer nach dem Scan hochlädt, wird nicht gelöscht: **Ausgewählte löschen** liest die Datenbank erneut ein und behält die Dateien, auf die
bis dahin Ressourcen verweisen (die Meldung nennt, wie viele Dateien behalten wurden).

Der Scan liest den Datenordner, was bei vielen Dateien eine Weile dauern kann; **Stopp** im Fortschrittsbalken bricht ihn ab.
