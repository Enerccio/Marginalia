---
label: Buch-Sicherungen
order: 50
---

# Buch-Sicherungen

Eine Buch-Sicherung ist ein Schnappschuss eines einzelnen Buches: seine Einstellungen und Prompts, alle Teile in allen Verzweigungen, Zusammenfassungen, Tags und das Lorebook. Mit Sicherungen kehrst du zu einem früheren Stand der Geschichte zurück, erstellst eine Kopie eines Buches oder überträgst ein Buch in eine andere Marginalia-Installation oder zu einem anderen Benutzer.

Buch-Sicherungen sind getrennt von den [Datenbank-Sicherungen](../administration/database-backups.md), die Administratoren für die gesamte Installation anlegen.

![Der Tab Sicherungen eines Buches](../../images/book-backups.png)

<a id="taking-a-backup"></a>

## Eine Sicherung erstellen

Klicke im Tab **Sicherungen** des Buches auf **Sicherung erstellen**. Die Sicherung erscheint oben in der Liste mit ihrem **Datum**, der Anzahl der **Nachrichten** (Teile), die sie enthält, und der Anzahl der **Bilder** (die [Bilder der Teile](story-editor.md#images)), die ihre Teile verwenden.

Sicherungen können auch automatisch erstellt werden, siehe [unten](#automatic-backups).

Eine Sicherung enthält den gesamten Geschichtsbaum, die Zusammenfassungen und die [Anmerkungen](annotations.md) der Teile; beim Wiederherstellen, beim Kopieren eines Buches und beim Importieren einer Sicherung kommen die Notizen zurück.

<a id="the-history-of-the-parts"></a>

## Der Verlauf der Teile

Eine Sicherung enthält den [Versionsverlauf](version-history.md) der Teile nur, wenn du es verlangst: Setze das Häkchen bei **Versionsverlauf einbeziehen** neben **Sicherung erstellen** (es ist zunächst nicht gesetzt, weil der Verlauf um ein Vielfaches größer sein kann als die Geschichte selbst). Beim Wiederherstellen einer solchen Sicherung, als Buch oder als Kopie, kommen die Versionen mit ihren Namen, den Überlegungen der generierten Versionen und dem Papierkorb des Verlaufs zurück; die Versionen werden auf das Limit des Buches gekürzt, in das sie kommen. Die automatischen Sicherungen enthalten nie den Verlauf. Das Wiederherstellen einer Sicherung ohne Verlauf gibt jedem Teil eine erste Version, wie bei einem Buch aus der Zeit vor dem Verlauf.

<a id="backups-and-folders"></a>

## Sicherungen und Ordner

Eine Sicherung merkt sich die [Ordner](folders.md), in denen ihr Buch lag, vom obersten abwärts, jeweils mit Name, Beschreibung, Sprache und den Texteinstellungen, die der Ordner festlegt. **Restore as new book** und **Sicherung klonen** legen das neue Buch in dem Ordner ab, den die Sicherung nennt, falls du ihn noch hast; andernfalls in den Ordnern mit denselben Namen (ein vorhandener wird so verwendet, wie er ist, ein fehlender wird mit den Einstellungen angelegt, die er hatte). Eine Sicherung ohne Ordner oder mit Ordnern, die sich nicht anlegen lassen, wird auf der obersten Ebene wiederhergestellt. **Wiederherstellen** bei einem Buch (vollständig oder nur Nachrichten) lässt das Buch in seinem Ordner. Die Tags eines Ordners sind nicht in der Sicherung enthalten. Ältere Sicherungen werden wie bisher wiederhergestellt.

<a id="pictures-in-a-backup"></a>

## Bilder in einer Sicherung

Eine Sicherung merkt sich, **welche Bilder** die Teile haben (und ihre Bildunterschriften), aber **nicht die Bilddateien**. So bleiben Sicherungen, auch die automatischen, klein. Die Bilder bleiben in deinen [Ressourcen](../resources.md). Um die Bilder mit einer Sicherung mitzunehmen, packst du sie beim [Exportieren](#exporting-and-importing) ein.

<a id="restoring-a-backup"></a>

## Eine Sicherung wiederherstellen

Klicke neben der Sicherung auf **Wiederherstellen** und wähle:

| Option | Was wiederhergestellt wird |
|---|---|
| **Vollständige Wiederherstellung** | Alles: Name, Beschreibung, Veröffentlichung, Prompts und weitere Buch-Einstellungen, Tags, Modell, Protokoll, Lorebook und alle Teile. |
| **Nur Nachrichten wiederherstellen** | Nur die Teile (alle Verzweigungen) und Zusammenfassungen. Die aktuellen Einstellungen, Prompts und das Lorebook des Buches bleiben unverändert. |

!!!warning
Das Wiederherstellen ersetzt **alle Teile** des Buches durch die aus der Sicherung. Teile, die nach der Sicherung geschrieben wurden, sind weg. Erstelle zuerst eine Sicherung des aktuellen Standes, falls du ihn eventuell zurückhaben möchtest.
!!!

Das Buchfenster schließt sich und öffnet sich wieder mit dem wiederhergestellten Buch.

Die Bilder der wiederhergestellten Teile und alle anderen Dateien, auf die die Teile verweisen (zum Beispiel das Audio eines [Hörbuchs](../extensions/audiobook.md)), sind diejenigen, die die Sicherung auflistet, solange du sie noch in den [Ressourcen](../resources.md) hast. Eine Ressource, die du inzwischen gelöscht hast, fehlt dann im Teil. Das Wiederherstellen bringt gelöschte Dateien nicht zurück, es sei denn, die Sicherung stammt aus einem Export mit Ressourcen, den du [importiert](#importing-a-backup) hast.

**Modell und Protokoll** werden unter deinen Inferenz-Anbietern und Protokollen gesucht: zuerst genau das aus der Sicherung, dann eines mit demselben Namen. Gibt es keins von beiden, behält das Buch sein aktuelles Modell bzw. Protokoll.

**Lorebooks** in der Sicherung werden mit deinen verglichen. Existiert ein Lorebook mit demselben Namen, aber anderer Identität, fragt Marginalia bei jedem einzelnen, ob es **Mit vorhandenem verknüpfen** oder aus der Sicherung **Neu erstellen** soll. Lorebooks, die du gar nicht hast, können importiert (**Importieren**) oder weggelassen (**Nicht importieren**) werden.

![Auswahl, was mit den Lorebooks geschehen soll](../../images/lorebook-import.png)

<a id="copying-a-book"></a>

## Ein Buch kopieren

**Sicherung klonen** erstellt aus der Sicherung ein neues Buch unter einem Namen, den du eingibst. Das ursprüngliche Buch bleibt unverändert. Nutze das, um mit einer Kopie des Buches etwas Radikales auszuprobieren oder um ein neues Buch mit demselben Anfang zu beginnen.

Verweist die Sicherung auf Ressourcen (Bilder, das Audio eines Hörbuchs, andere Dateien), fragt Marginalia: **Mit Ressourcen** oder **Ohne Ressourcen**:

- *Mit Ressourcen* gibt dem neuen Buch **eigene Kopien** davon (dieselben Dateien, neue Einträge in den [Ressourcen](../resources.md)), sodass das Löschen oder Ersetzen eines Bildes in einem Buch das andere nicht berührt. Ressourcen, die du seit der Erstellung der Sicherung gelöscht hast, werden weggelassen.
- *Ohne Ressourcen* klont nur den Text.

![Klonen mit oder ohne Ressourcen](../../images/backup-clone-images.png)
<a id="exporting-and-importing"></a>

## Exportieren und Importieren

**Exportieren** lädt die Sicherung als JSON-Datei herunter (`<book name>_backup.json`). Bewahre sie als zusätzliche Kopie auf oder nimm sie in eine andere Installation mit.

Wenn die Sicherung auf Ressourcen verweist, fragt Marginalia, ob sie mit eingepackt werden sollen (die Bilder der Abschnitte und jede weitere Datei, die in ihren Daten genannt wird, etwa das Audio eines Hörbuchs):

![Eine Sicherung mit Bildern exportieren](../../images/backup-export-images.png)

- **Ohne Ressourcen** lädt das JSON sofort herunter, wie oben. Die Ressourcen werden darin nur referenziert.
- **Mit Ressourcen** packt die Sicherung und alle ihre Ressourcen in eine **ZIP-Datei** (`<book name>_backup.zip`). Ein Fortschrittsbalken zeigt, wie viele schon fertig sind; die Datei wird Stück für Stück auf der Festplatte aufgebaut, jeweils eine Datei nach der anderen, sodass selbst ein Buch mit vielen großen Dateien nicht viel Arbeitsspeicher braucht. Das Hörbuch eines langen Buchs umfasst Hunderte von Megabyte: Packe es nur ein, wenn du es wirklich brauchst. Sobald die Datei fertig ist, klicke auf **Herunterladen**. Die Datei wird nur so lange aufbewahrt, bis du diesen Dialog schließt.

Wenn sich eine Ressource nicht einpacken lässt, weil du sie gelöscht hast oder ihre Datei fehlt, teilt dir der Dialog mit, wie viele ausgelassen wurden.

Das Kontrollkästchen **Geerbte Einstellungen in den Export aufnehmen** (standardmäßig aktiviert, neben den Export-Schaltflächen) legt fest, was die Datei über die Einstellungen sagt, die das Buch von seinen [Ordnern](folders.md#where-the-settings-of-a-book-come-from) erhält. Ist es aktiviert, werden Sprache, Mastervorlage, Erzählperspektive, Zeitform, Stil und Prompts, die das Buch nicht selbst festlegt, als eigene Werte in die Datei geschrieben. Sie stammen aus den Ordnern, in denen das Buch bei der Sicherung lag (der nächstliegende zuerst), und danach aus deinen Einstellungen. So liest sich das Buch in einer Installation oder einem Konto ohne solche Ordner und Einstellungen genauso; eingebaute Standardwerte werden nicht geschrieben. Ist es deaktiviert, enthält die Datei nur das, was das Buch selbst festlegt. Die Datei sagt nie, in welchem Ordner das Buch liegt: Wo ein Buch abgelegt wird, ist eine lokale Entscheidung. (Der Export der Geschichte, [Ein Buch exportieren](export.md), schreibt nur den Text und enthält keine Einstellungen.)

Die ZIP-Datei enthält `backup.json` (dasselbe JSON), `resources.json` (die Liste der Ressourcen) und die Dateien. Du musst sie nicht entpacken: Beide Wege, eine Sicherung zurückzuholen, akzeptieren sowohl die `.zip` als auch die `.json`.

Es gibt zwei Wege, eine Sicherungsdatei zurückzuholen:

- **Sicherung importieren** im Tab *Sicherungen* fügt die Datei der Sicherungsliste **dieses Buchs** hinzu. Nichts ändert sich, bis du sie *Wiederherstellen*.
- **Sicherung als neues Buch importieren** im Tab *Einstellungen* erstellt aus der Datei ein **neues Buch**.

Beide akzeptieren eine `.json`- oder eine `.zip`-Datei. Die Datei wird auf den Server hochgeladen und dort gelesen, daher ist auch eine große Sicherung kein Problem.

<a id="importing-a-backup"></a>

### Eine Sicherung importieren

Ist die Datei eine ZIP-Datei mit Bildern, werden die Bilder zuerst zu deinen [Ressourcen](../resources.md) hinzugefügt, und die Sicherung verwendet sie anschließend. Ein Bild, das du schon hast (dieselbe Datei), wird nicht noch einmal gespeichert: Das vorhandene wird verwendet, sodass der Import deines eigenen Exports nichts hinzufügt. Eine JSON-Datei ohne Bilder wird unverändert importiert.

Beim Import **als neues Buch** erhält das neue Buch **eigene Einträge** in den Ressourcen, auch wenn du dieselben Bilder bereits hast: Die Einträge verweisen auf dieselben Dateien, sodass kein Speicherplatz doppelt belegt wird. Hat die Datei keine Bilder (ein reines JSON), erhält das neue Buch Kopien derjenigen Bilder, die in der Datei aufgeführt sind und die du noch hast; die, die du nicht hast, werden ausgelassen. Alles in der Datei, was kein brauchbares Bild ist (kein PNG, JPEG, GIF oder WebP, oder zu groß), wird ignoriert.

<a id="importing-a-backup-as-a-new-book"></a>

### Eine Sicherung als neues Buch importieren

1. Öffne den Tab **Einstellungen** und klicke auf **Sicherung als neues Buch importieren**.
2. Gib den **Namen des neuen Buchs** ein – das Hochladen wird freigeschaltet, sobald der Name ausgefüllt ist.
3. Lade die Sicherungsdatei hoch.
4. Entscheide über die Lorebooks, falls du gefragt wirst.

Das neue Buch erscheint im Tab *Bücher*.

<a id="deleting-backups"></a>

## Sicherungen löschen

Die Papierkorb-Schaltfläche entfernt eine Sicherung endgültig. Automatische Sicherungen werden nicht rotiert: Sie bleiben, bis du sie löschst.

<a id="automatic-backups"></a>

## Automatische Sicherungen

Marginalia kann beim Schreiben selbstständig eine Sicherung anlegen. Lege den Standard für alle Bücher unter **Einstellungen → General Settings → Backup Strategy** fest:

| Strategie | |
|---|---|
| **Keine Sicherungen** | Keine automatischen Sicherungen. |
| **Nach N Nachrichten** | Eine Sicherung nach jeweils *N* generierten Abschnitten. |
| **Nach N Minuten** | Eine Sicherung nach einem generierten Abschnitt, wenn seit der letzten automatischen Sicherung mindestens *N* Minuten vergangen sind. |

Um für ein einzelnes Buch eine andere Strategie zu verwenden, aktiviere im Tab *Sicherungen* des Buchs **Abweichung je Manuskript** und wähle dort die Strategie und die Zahl. Wenn du das Häkchen wieder entfernst, kehrt das Buch zum Standard aus den *Einstellungen* zurück.

Automatische Sicherungen werden nur angelegt, nachdem ein Abschnitt generiert wurde. Ein Buch, das du nur liest, erhält also keine neuen Sicherungen.

<a id="where-backups-are-stored"></a>

## Wo Sicherungen gespeichert werden

Jede Sicherung ist eine JSON-Datei im Datenordner von Marginalia:

```
~/.marginalia/data/<your login>/backups/manuscripts/<book id>/
```

Bei der [Docker-Version](../getting-started/docker-server.md) ist das `./data/data/<login>/...` auf dem Host. Die Dateien liegen nicht in der Datenbank, daher enthält eine [Datenbanksicherung](../administration/database-backups.md) sie nicht. Nimm den gesamten Ordner `.marginalia` in deine eigenen Sicherungen auf.

Die Bilddateien sind ebenfalls nicht in den Sicherungen enthalten, sie liegen im Ordner `data/<your login>/images` neben `backups`. Sie sind auch nicht in einer [Datenbanksicherung](../administration/database-backups.md) enthalten, siehe dort.
