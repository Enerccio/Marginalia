---
label: Bereinigung
order: 80
---

# Bereinigung

Wenn Nutzer in Marginalia etwas löschen – ein Buch, einen Geschichtsteil, ein Lorebook, einen Inferenzanbieter –, verschwindet es aus ihren Listen, bleibt aber in der Datenbank. Dadurch ist das Löschen sicher, und Verweise funktionieren weiter (ein Buch kennt noch immer den Anbieter, der seine Teile geschrieben hat). Bis dahin können Nutzer ihre gelöschten Objekte im Tab [Papierkorb](../trash.md) wiederherstellen. Die **Bereinigung** entfernt solche gelöschten Daten endgültig, damit die Datenbank klein bleibt.

![Der Tab Bereinigung](../../images/admin-cleanup.png)

<a id="running-a-cleanup"></a>

## Eine Bereinigung ausführen

!!!warning
Eine Bereinigung kann nicht rückgängig gemacht werden; was sie entfernt, ist auch aus dem [Papierkorb](../trash.md) verschwunden. [Erstelle zuerst ein Datenbank-Backup](database-backups.md).
!!!

1. Öffne den Tab **Bereinigung** der Admin-Seite und klicke auf **Analysieren**. Dabei wird noch nichts geändert.
2. Prüfe das Ergebnis (siehe unten).
3. Klicke auf **Bereinigung ausführen** und bestätige *n Objekte werden endgültig entfernt*.

Die Bereinigung betrifft die Daten aller Nutzer.

Die Bereinigung löscht Einträge aus der Datenbank und nur die Dateien von [Agenten](../agents.md): den Arbeitsbereich eines entfernten Agenten und den Ordner eines entfernten Durchlaufs. Die Dateien gelöschter und nicht verwendeter [Ressourcen](../resources.md) (Bilder der Teile, Audio) bleiben im Datenordner ihres Besitzers, bis du sie im Tab [Ressourcendateien](resource-files.md) entfernst.

<a id="seeing-what-is-deleted"></a>

## Sehen, was gelöscht ist

Der **Papierkorb** unter den Tabellen listet die gelöschten Objekte aller Nutzer auf, eine Zeile pro Objekt (öffne ihn, um die Tabelle zu laden). So siehst du, was eine Bereinigung entfernen würde, und kannst wiederherstellen, was jemand von dir zurückhaben möchte. Es ist dieselbe Tabelle wie im Tab [Papierkorb](../trash.md), einschließlich der Filter nach Nutzer und Typ und des Links *Erweiterter Inhalt*.

![Der Bereich Papierkorb im Tab Bereinigung](../../images/admin-trash.png)

<a id="reading-the-analysis"></a>

## Die Analyse lesen

Die erste Tabelle hat eine Zeile pro Art von Daten:

| Spalte | |
|---|---|
| **Entität** | Die Art der Daten: `Manuscript` (Bücher), `ChatMessage` (Geschichtsteile), `Lorebook`, `LorebookEntry`, `AI` (Inferenzanbieter), `Protocol`, `Summary`, `Tag`, `TagRelation`, `User` ... |
| **Gelöscht** | Wie viele gelöscht sind. |
| **Zu entfernen** | Wie viele durch *Bereinigung ausführen* entfernt werden, einschließlich der Daten, die zu gelöschten Objekten gehören. |
| **Blockiert** | Gelöscht, aber noch in Verwendung, daher bleiben sie erhalten. |

**Gelöschte Objekte, die noch verwendet werden** listet die blockierten Objekte mit Namen und **Referenziert von** auf – also was sie noch verwendet.

<a id="what-is-removed"></a>

## Was entfernt wird

Die Bereinigung entfernt gelöschte Objekte, die nichts Aktives mehr verwendet, zusammen mit den Daten, die nur zu ihnen gehören:

| Gelöscht | Wird damit entfernt |
|---|---|
| ein Buch | alle seine Geschichtsteile, Zusammenfassungen und Tag-Verknüpfungen |
| ein Lorebook | seine Einträge und Tag-Verknüpfungen; andere Lorebooks binden es nicht mehr als Unter-Lorebook ein |
| ein Geschichtsteil | der Teil (seine Kinder wurden bereits zu seinem übergeordneten Teil verschoben) und seine Zusammenfassung |
| ein Inferenzanbieter oder ein Protokoll | wird aus den Standardwerten der Nutzer in den *Einstellungen* geleert |
| ein Tag | seine Verknüpfungen zu Büchern und Einträgen |
| ein Nutzer | alles, was er besaß: Bücher (mit ihren Geschichtsteilen und Zusammenfassungen), Lorebooks, Inferenzanbieter, Protokolle, Tags und Einstellungen |

Die Bereinigung entfernt außerdem die [Ressourcen](../resources.md), die nichts mehr verwendet, obwohl sie niemand gelöscht hat: Dateien, die einem Objekt hinzugefügt wurden (das Audio eines [Hörbuchs](../extensions/audiobook.md), ein Bild eines Teils) und deren Objekt nicht mehr in der Datenbank ist oder durch diese Bereinigung entfernt wird, sofern auch kein anderes Objekt sie nennt. Ein aus dem Teil erstellter Zweig hat dieselben Bilder und Clips, sie bleiben also bestehen, solange der Zweig existiert; das Gleiche gilt für die Dateien, die ein gelöschtes Objekt nennt, das noch im Papierkorb liegt. Sie zählen unter **Zu entfernen** bei `Resource`, nicht unter *Gelöscht*. Eine Datei, die von keinem Objekt verwendet wird (*nichts* im Tab Ressourcen), bleibt erhalten.

<a id="what-is-kept"></a>

## Was erhalten bleibt

Ein gelöschtes Objekt ist **blockiert** – es bleibt erhalten –, solange noch etwas Aktives es verwendet:

| Blockiert | Weil | Zum Aufheben |
|---|---|---|
| ein gelöschter Inferenzanbieter oder ein gelöschtes Protokoll | ein Buch verwendet es noch als Modell oder Protokoll | wähle im Tab *Info / Über* des Buchs ein anderes aus oder lösche das Buch |
| ein gelöschtes Lorebook (mit seinen Einträgen) | ein Buch verwendet es noch | wähle im Buch ein anderes Lorebook aus oder leere die Auswahl |
| ein gelöschter Geschichtsteil | er ist der letzte Teil des aktiven Zweigs eines Buchs | wechsle im Buch zu einem anderen Zweig oder lösche das Buch |
| ein gelöschter Nutzer | etwas eines anderen Nutzers verwendet noch seine Daten (ein Buch, das seinen Inferenzanbieter oder sein Lorebook nutzt) | ändere das Buch des anderen Nutzers oder lösche es |

Führe *Analysieren* nach dem Aufheben der Blockierung erneut aus.

<a id="reference-model"></a>

## Referenzmodell

Das **Referenzmodell** ganz unten listet jede Referenz zwischen den Arten von Daten und ihre Richtlinie auf – nützlich, wenn du verstehen möchtest, warum etwas blockiert ist:

| Richtlinie | Bedeutung |
|---|---|
| **Blockiert die Entfernung** | Ein gelöschtes Ziel bleibt erhalten, solange ein aktives Objekt darauf verweist. |
| **Wird mit dem Ziel entfernt** | Das verweisende Objekt gehört zum Ziel und wird mit ihm entfernt (Einträge mit ihrem Lorebook). |
| **Besitzt das Ziel** | Das Ziel gehört zum verweisenden Objekt (eine Zusammenfassung zu ihrem Teil). |
| **Wird beim Entfernen geleert** | Die Referenz wird entfernt, wenn das Ziel entfernt wird (Unter-Lorebooks, Standardmodell). |

Erweiterungen können mit eigenen Regeln an der Bereinigung teilnehmen.
