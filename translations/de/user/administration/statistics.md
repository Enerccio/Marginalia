---
label: Statistik
order: 87
---

# Statistik

Die [Schreibstatistik](../books/statistics.md) aller Benutzer (die Wörter, die aufgewendete Zeit, der Umfang jedes Buches, Tag für Tag) wird in der Datenbank gespeichert. Sie hält fest, wann die Benutzer an ihren Büchern gearbeitet haben, sowie die Namen und Ordner der Bücher, auch der gelöschten. Auf dem Tab **Statistik** der Admin-Seite kannst du das einschränken. Benutzer können dasselbe für sich selbst in ihren [Einstellungen](../account.md) tun und ihre eigene Statistik in den Statistikfenstern löschen.

![Der Tab Statistik der Admin-Seite](../../images/admin-statistics.png)

| | |
|---|---|
| **Schreibstatistik erfassen** | Ist die Option ausgeschaltet, wird die Erfassung für alle Benutzer beendet, unabhängig von ihrer eigenen Wahl. Bereits Erfasstes wird dadurch nicht gelöscht. Die Statistikfenster weisen darauf hin, dass nichts Neues gezählt wird. |
| **Keep statistics for (months)** | Die Tage, die älter sind, werden einmal täglich (gegen 4:20 Uhr und kurz nach dem Start) sowie beim Speichern endgültig aus der Statistik aller Benutzer gelöscht. Leer oder 0 behält alles. Ein Benutzer kann für sich selbst einen kürzeren Zeitraum wählen, nie einen längeren. |
| **Die Statistik des Benutzers löschen** | Löscht nach einer Rückfrage die gesamte Statistik des gewählten Benutzers. Seine Bücher bleiben unverändert. |
| **Die Statistik aller löschen** | Dasselbe für alle Benutzer. |

Gelöschte Statistiken lassen sich nicht wiederherstellen, außer aus einem [Datenbank-Backup](database-backups.md): Die Statistik ist Teil der Datenbank (das Backup eines einzelnen Buches enthält sie nicht).

Die [Bereinigung](cleanup.md) lässt die Statistik unangetastet, denn sie besteht nicht aus gelöschten Objekten: Sie verweist über die ID auf das Buch und überdauert es absichtlich.
