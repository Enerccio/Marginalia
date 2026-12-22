---
label: Lorebook-VCS
order: 9
---

# Lorebook-VCS

Revisionsverlauf für [Lorebook-Einträge](../lorebooks/entries.md): Bewahre frühere Versionen deines Lores auf und wechsle
zwischen ihnen – zum Beispiel den Zustand der Welt vor und nach einem Krieg oder eine Figur zu verschiedenen Zeitpunkten
der Geschichte.

!!!
Das Lorebook-VCS funktioniert im [Handy-Layout](../phone.md#extensions): Das Panel befindet sich unter der Zeile *Aktiviert* des Lorebooks, die Revisionen eines Eintrags stehen oben in seinem Formular.
!!!

!!!
Im [Vollbild-Editor](../lorebooks/lorebooks.md#editing-in-full-screen) befindet sich die Zeile **Lorebook-Revisionen** über der Liste der
Einträge, und die Revisionsleiste eines Eintrags steht unter der Namenszeile seines Tabs. Wenn du die Revision wechselst, wird sie sofort im Tab angezeigt.
!!!

Eine Revision ist ein Schnappschuss des gesamten Eintrags: Name, Inhalt, Notiz, Aktiviert, Reihenfolge, Filter und Filtermodus, Einfügemodus,
*Den Inhalt nicht nach anderen Einträgen durchsuchen*, Tags und negative Tags. (Revisionen, die vor der Einführung dieser Option erstellt wurden,
gelten als ausgeschaltet.)

![Die Revisionsleiste eines Eintrags](../../images/plugin-lorebookvcs.png)

<a id="entry-revisions"></a>

## Eintragsrevisionen

Wenn die Erweiterung installiert ist, beginnen die Details (⌄) jedes Lorebook-Eintrags mit einer Revisionsleiste:

```
Revision: 2 / 3            [−]  [‹]  [Rev 2 (2026-10-08 14:30:12) ▾]  [›]  [+]
Modified: 2026-10-08 14:30:12
```

Revisionen funktionieren wie Slots. Der Eintrag zeigt immer eine davon an – die **aktuelle Revision** – und alles, was du
im Eintrag änderst, gehört zu dieser Revision. Die Generierung verwendet immer den Eintrag so, wie er gerade ist, die aktuelle Revision ist also diejenige, die das
Modell sieht.

| Bedienelement | |
|---|---|
| **+** | Speichert den Eintrag in seinem jetzigen Zustand als neue Revision und macht sie zur aktuellen. |
| **‹** / **›** oder die Liste | Wechselt zur vorherigen / nächsten / gewählten Revision. Deine Änderungen bleiben in der Revision, die du verlässt; die andere wird in den Eintrag geladen. |
| **−** | Löscht die aktuelle Revision und wechselt zur vorherigen. Die letzte verbleibende Revision kann nicht gelöscht werden. |
| *n / total*, *Modified* | Welche Revision aktuell ist und wann sie zuletzt geändert wurde. |

Wenn die Details eines Eintrags zum ersten Mal geöffnet werden, wird sein aktueller Zustand zur Revision 1.

Ein typischer Ablauf:

1. Öffne den Eintrag einer Figur und klicke auf **+** – Revision 2 ist eine Kopie von Revision 1.
2. Ändere Revision 2 so, dass sie die Figur nach den Ereignissen von Kapitel 10 beschreibt.
3. Schreibe weiter. Wenn du zurückgehst, um Kapitel 5 zu bearbeiten, wechselst du mit **‹** zu Revision 1; später wechselst du mit **›** wieder zurück.

<a id="lorebook-revisions"></a>

## Lorebook-Revisionen

Der Lorebook-Editor erhält eine Zeile **Lorebook-Revisionen** mit zwei Schaltflächen. Sie wirken auf das Lorebook, das im
Editor ausgewählt ist:

| Schaltfläche | |
|---|---|
| Export | Lädt den Verlauf aller Einträge des Lorebooks als `<lorebook>_vcs_history.json` herunter. |
| Import | **Marginalia-VCS-JSON importieren** – ein Verlauf, der von dieser Erweiterung exportiert wurde; **JSON der SillyTavern-VCS-Erweiterung importieren** – Verlauf aus SillyTaverns Erweiterung für die Versionshistorie von Lorebooks. |

Ein Import **ersetzt** den Verlauf des Lorebooks; wenn das Lorebook bereits einen Verlauf hat oder die Datei aus
einem anderen Lorebook exportiert wurde, fragt der Import zuerst nach einer Bestätigung.

Ein Marginalia-Verlauf wird den Einträgen zunächst anhand der Einträge selbst zugeordnet. Einträge, die dabei nicht gefunden werden – zum Beispiel,
wenn der Verlauf aus einer anderen Kopie des Lorebooks stammt –, werden anhand von Name und Reihenfolge ihrer aktuellen
Revision zugeordnet, oder allein anhand des Namens, wenn nur ein Eintrag diesen trägt. Verläufe, die zu keinem Eintrag passen, werden übersprungen; die Bestätigung
nennt ihre Anzahl.

Der SillyTavern-Verlauf wird den Einträgen anhand ihrer Position im Lorebook zugeordnet. Importiere ihn daher in ein Lorebook,
das [aus derselben World Info importiert wurde](../lorebooks/import-export.md#importing-sillytavern-world-info), bevor du Einträge hinzufügst oder
löschst. Die Trigger-Schlüssel seiner Revisionen werden zum Filter des Eintrags, auf dieselbe Weise, wie der
[World-Info-Import](../lorebooks/import-export.md#importing-sillytavern-world-info) sie umwandelt.

<a id="storage"></a>

## Speicherung

Der Verlauf wird zusammen mit dem Lorebook in der Datenbank gespeichert, daher enthalten ihn [Datenbank-Backups](../administration/database-backups.md).
Die Daten, die eine Erweiterung in einem Lorebook ablegt, werden außerdem in die [Lorebook-Exporte](../lorebooks/import-export.md#exporting)
und in die Lorebooks der [Buch-Backups](../books/backups.md) geschrieben sowie in die Kopien der Lorebooks eines Buchs, mit denen
[Agenten](../agents.md) arbeiten. Beim Import eines Lorebooks werden jedoch neue Einträge erstellt, und der Verlauf gehört zur Identität
der alten Einträge, sodass er an ihnen nicht erscheint. Um den Verlauf in eine importierte Kopie zu übertragen, exportiere ihn aus dem Original und
importiere ihn in die Kopie – die Einträge werden dann anhand von Name und Reihenfolge zugeordnet (siehe [Lorebook-Revisionen](#lorebook-revisions)).
