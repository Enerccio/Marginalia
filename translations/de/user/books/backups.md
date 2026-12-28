---
label: Buch-Sicherungen
order: 50
---

# Buch-Sicherungen

Eine Buch-Sicherung ist eine Momentaufnahme eines Buchs: seiner Einstellungen und Prompts, aller Teile in allen Verzweigungen, der Zusammenfassungen, der Tags und des Lorebooks. Mit Sicherungen kannst du zu einem früheren Stand der Geschichte zurückkehren, eine Kopie eines Buchs anlegen oder ein Buch in eine andere Marginalia-Installation oder zu einem anderen Benutzer übertragen.

Buch-Sicherungen sind unabhängig von den [Datenbank-Sicherungen](../administration/database-backups.md), die Administratoren von der gesamten Installation anlegen.

![Der Tab „Sicherungen“ eines Buchs](../../images/book-backups.png)

<a id="taking-a-backup"></a>

## Eine Sicherung erstellen

Klicke im Tab **Sicherungen** des Buchs auf **Sicherung erstellen**. Die Sicherung erscheint oben in der Liste mit ihrem **Datum**, der Anzahl der **Nachrichten** (Teile), die sie enthält, und der Anzahl der **Bilder** (die [Bilder der Teile](story-editor.md#images)), die ihre Teile verwenden.

Sicherungen können auch automatisch erstellt werden, siehe [unten](#automatic-backups).

Eine Sicherung enthält den gesamten Geschichtsbaum, die Zusammenfassungen und die [Anmerkungen](annotations.md) der Teile; beim Wiederherstellen, beim Kopieren eines Buchs und beim Importieren einer Sicherung kommen die Notizen zurück.

<a id="the-history-of-the-parts"></a>

## Der Verlauf der Teile

Eine Sicherung enthält den [Versionsverlauf](version-history.md) der Teile nur, wenn du es willst: Aktiviere **Versionsverlauf einbeziehen** neben **Sicherung erstellen** (die Option ist zunächst deaktiviert, weil der Verlauf um ein Mehrfaches größer sein kann als die Geschichte selbst). Wenn du eine solche Sicherung wiederherstellst, als Buch oder als Kopie, kommen die Versionen mit ihren Namen, den Überlegungen der generierten Versionen und dem Papierkorb des Verlaufs zurück; die Versionen werden auf das Limit des Buchs gekürzt, in das sie kommen. Die automatischen Sicherungen enthalten nie den Verlauf. Wenn du eine Sicherung ohne Verlauf wiederherstellst, erhält jeder Teil eine erste Version, wie bei einem Buch aus der Zeit vor dem Verlauf.

<a id="backups-and-folders"></a>

## Sicherungen und Ordner

Eine Sicherung merkt sich die [Ordner](folders.md), in denen sich das Buch befand, vom obersten abwärts, jeweils mit Name, Beschreibung, Sprache und den Texteinstellungen, die der Ordner festlegt. **Restore as new book** und **Sicherung klonen** legen das neue Buch in dem Ordner ab, den die Sicherung nennt, falls du ihn noch hast; andernfalls in den Ordnern mit denselben Namen (ein vorhandener wird unverändert verwendet, ein fehlender wird mit den Einstellungen angelegt, die er hatte). Eine Sicherung ohne Ordner oder Ordner, die nicht angelegt werden können, werden auf der obersten Ebene wiederhergestellt. **Wiederherstellen** bei einem Buch (vollständig oder nur Nachrichten) belässt das Buch in seinem Ordner. Die Tags eines Ordners sind nicht in der Sicherung enthalten. Ältere Sicherungen werden wie bisher wiederhergestellt.

<a id="pictures-in-a-backup"></a>

## Bilder in einer Sicherung

Eine Sicherung merkt sich, **welche Bilder** die Teile haben (und ihre Bildunterschriften), aber **nicht die Bilddateien**. So bleiben Sicherungen, auch die automatischen, klein. Die Bilder bleiben in deinen [Ressourcen](../resources.md). Um die Bilder mit einer Sicherung mitzunehmen, packst du sie beim [Exportieren](#exporting-and-importing) ein.

<a id="restoring-a-backup"></a>

## Eine Sicherung wiederherstellen

Klicke neben der Sicherung auf **Wiederherstellen** und wähle:

| Option | Was wiederhergestellt wird |
|---|---|
| **Vollständige Wiederherstellung** | Alles: Name, Beschreibung, Veröffentlichung, Prompts und weitere Buch-Einstellungen, Tags, Modell, Protokoll, Lorebook und alle Teile. |
| **Nur Nachrichten wiederherstellen** | Nur die Teile (alle Verzweigungen) und Zusammenfassungen. Die aktuellen Einstellungen, Prompts und das Lorebook des Buchs bleiben, wie sie sind. |

!!!warning
Beim Wiederherstellen werden **alle Teile** des Buchs durch die der Sicherung ersetzt. Teile, die nach der Sicherung geschrieben wurden, gehen verloren.
Erstelle zuerst eine Sicherung des aktuellen Stands, falls du ihn eventuell zurückhaben möchtest.
!!!

Das Buchfenster schließt sich und öffnet sich erneut mit dem wiederhergestellten Buch.

Die Bilder der wiederhergestellten Teile und alle anderen Dateien, auf die die Teile verweisen (zum Beispiel das Audio eines [Hörbuchs](../extensions/audiobook.md)), sind die, die die Sicherung auflistet, sofern du sie noch in den [Ressourcen](../resources.md) hast. Eine Ressource, die du seitdem gelöscht hast, fehlt dann im Teil. Das Wiederherstellen bringt gelöschte Dateien nicht zurück, es sei denn, die Sicherung stammt aus einem Export mit Ressourcen, den du [importiert](#importing-a-backup) hast.

**Modell und Protokoll** werden unter deinen Inferenz-Anbietern und Protokollen gesucht: zuerst das exakte aus der Sicherung, dann eines mit demselben Namen. Gibt es keines von beiden, behält das Buch sein aktuelles Modell bzw. Protokoll.

**Lorebooks** in der Sicherung werden mit deinen verglichen. Gibt es ein Lorebook mit demselben Namen, aber anderer Identität, fragt Marginalia bei jedem einzelnen nach, ob du es **Mit vorhandenem verknüpfen** oder aus der Sicherung **Neu erstellen** möchtest. Lorebooks, die du gar nicht hast, können importiert (**Importieren**) oder weggelassen (**Nicht importieren**) werden.

![Auswählen, was mit Lorebooks geschehen soll](../../images/lorebook-import.png)

<a id="copying-a-book"></a>

## Ein Buch kopieren

**Sicherung klonen** erstellt aus der Sicherung ein neues Buch unter einem Namen, den du eingibst. Das ursprüngliche Buch bleibt unverändert. Nutze das, um mit einer Kopie des Buchs etwas Radikales auszuprobieren oder um ein neues Buch mit demselben Anfang zu beginnen.

Verweist die Sicherung auf Ressourcen (Bilder, das Audio eines Hörbuchs, andere Dateien), fragt Marginalia nach **Mit Ressourcen** oder **Ohne Ressourcen**:

- *Mit Ressourcen* gibt dem neuen Buch **eigene Kopien** davon (dieselben Dateien, neue Einträge in den [Ressourcen](../resources.md)), sodass das Löschen oder Ersetzen eines Bilds in einem Buch das andere nicht berührt. Ressourcen, die du seit der Erstellung der Sicherung gelöscht hast, werden weggelassen.
- *Ohne Ressourcen* klont nur den Text.

![Klonen mit oder ohne Ressourcen](../../images/backup-clone-images.png)
<a id="exporting-and-importing"></a>

## Exportieren und Importieren

**Exportieren** lädt die Sicherung als JSON-Datei herunter (`<book name>_backup.json`). Bewahre sie als zusätzliche Kopie auf oder nimm sie mit auf eine andere Installation.

Verweist die Sicherung auf Ressourcen, fragt Marginalia, ob sie mit eingepackt werden sollen (die Bilder der Abschnitte und jede andere Datei, die in ihren Daten genannt wird, etwa das Audio eines Hörbuchs):

![Eine Sicherung mit Bildern exportieren](../../images/backup-export-images.png)

- **Ohne Ressourcen** lädt sofort die JSON-Datei herunter, wie oben. Die Ressourcen werden darin nur referenziert.
- **Mit Ressourcen** packt die Sicherung und alle ihre Ressourcen in eine **ZIP-Datei** (`<book name>_backup.zip`). Ein Fortschrittsbalken zeigt, wie viele bereits fertig sind; die Datei wird Stück für Stück auf der Festplatte aufgebaut, jeweils eine Datei nach der anderen, sodass selbst ein Buch mit vielen großen Dateien nicht viel Arbeitsspeicher braucht. Das Hörbuch eines langen Buchs umfasst hunderte Megabyte: Packe es nur ein, wenn du es wirklich brauchst. Sobald die Datei fertig ist, klicke auf **Herunterladen**. Die Datei bleibt nur so lange erhalten, bis du diesen Dialog schließt.

Kann eine Ressource nicht eingepackt werden, weil du sie gelöscht hast oder ihre Datei fehlt, teilt dir der Dialog mit, wie viele ausgelassen wurden.

Das Kontrollkästchen **Geerbte Einstellungen in den Export aufnehmen** (standardmäßig aktiviert, neben den Export-Schaltflächen) bestimmt, was die Datei über die Einstellungen aussagt, die das Buch von seinen [Ordnern](folders.md#where-the-settings-of-a-book-come-from) bekommt. Ist es aktiviert, werden Sprache, Master-Vorlage, Erzählperspektive, Zeitform, Stil und Prompts, die das Buch nicht selbst festlegt, als eigene Werte in die Datei geschrieben. Sie stammen aus den Ordnern, in denen das Buch zum Zeitpunkt der Sicherung lag (der nächstgelegene zuerst), und danach aus deinen Einstellungen. So liest sich das Buch gleich, auch in einer Installation oder einem Konto, in dem es solche Ordner und Einstellungen nicht gibt; eingebaute Standardwerte werden nicht geschrieben. Ist es deaktiviert, enthält die Datei nur, was das Buch selbst festlegt. Die Datei verrät nie, in welchem Ordner das Buch liegt: Wo ein Buch abgelegt ist, ist eine lokale Entscheidung. (Der Export der Geschichte, [Ein Buch exportieren](export.md), schreibt nur den Text und enthält keine Einstellungen.)

Die ZIP-Datei enthält `backup.json` (dieselbe JSON-Datei), `resources.json` (die Liste der Ressourcen) und die Dateien. Du musst sie nicht entpacken: Beide Wege, eine Sicherung zurückzuholen, akzeptieren die `.zip` ebenso wie die `.json`.

Es gibt zwei Wege, eine Sicherungsdatei zurückzuholen:

- **Sicherung importieren** im Tab *Sicherungen* fügt die Datei der Sicherungsliste **dieses Buchs** hinzu. Es ändert sich nichts, bis du sie *wiederherstellst*.
- **Sicherung als neues Buch importieren** im Tab *Einstellungen* erstellt aus der Datei ein **neues Buch**.

Beide akzeptieren eine `.json`- oder eine `.zip`-Datei. Die Datei wird auf den Server hochgeladen und von dort gelesen, daher ist auch eine große Sicherung kein Problem.

<a id="external-files"></a>

### Externe Dateien

Dateien in einem [Speicherort](../administration/storage-locations.md) des Administrators, etwa Videos, werden nicht in die ZIP-Datei gepackt. Sie enthält nur die Verweise darauf, und Marginalia sagt dir, wie viele es sind. Wird das Buch auf derselben Installation vom selben Benutzer wiederhergestellt, findet es die Dateien wieder. Überall sonst wird das Buch zwar ebenfalls wiederhergestellt, aber diese Dateien sind nicht verfügbar.

<a id="importing-a-backup"></a>

### Eine Sicherung importieren

Ist die Datei eine ZIP-Datei mit Bildern, werden die Bilder zuerst zu deinen [Ressourcen](../resources.md) hinzugefügt, und die Sicherung verwendet sie danach. Ein Bild, das du bereits hast (dieselbe Datei), wird nicht erneut gespeichert: Das vorhandene wird verwendet, sodass der Import deines eigenen Exports nichts hinzufügt. Eine JSON-Datei ohne Bilder wird unverändert importiert.

Beim Import **als neues Buch** erhält das neue Buch **eigene Einträge** in den Ressourcen, auch wenn du dieselben Bilder schon hast: Die Einträge verweisen auf dieselben Dateien, daher wird kein Speicherplatz doppelt belegt. Hat die Datei keine Bilder (eine reine JSON-Datei), bekommt das neue Buch Kopien der Bilder, die in der Datei aufgeführt sind und die du noch hast; die, die du nicht hast, werden ausgelassen. Alles in der Datei, was kein brauchbares Bild ist (kein PNG, JPEG, GIF oder WebP, oder zu groß), wird ignoriert.

<a id="importing-a-backup-as-a-new-book"></a>

### Eine Sicherung als neues Buch importieren

1. Öffne den Tab **Einstellungen** und klicke auf **Sicherung als neues Buch importieren**.
2. Gib den **Namen des neuen Buchs** ein - der Upload wird aktiviert, sobald der Name ausgefüllt ist.
3. Lade die Sicherungsdatei hoch.
4. Entscheide über die Lorebooks, falls du gefragt wirst.

Das neue Buch erscheint im Tab *Bücher*.

<a id="deleting-backups"></a>

## Sicherungen löschen

Die Papierkorb-Schaltfläche entfernt eine Sicherung endgültig. Automatische Sicherungen werden nicht rotiert: Sie bleiben, bis du sie löschst.

<a id="automatic-backups"></a>

## Automatische Sicherungen

Marginalia kann während des Schreibens selbstständig eine Sicherung anlegen. Lege den Standard für alle Bücher unter **Einstellungen → General Settings → Backup Strategy** fest:

| Strategie | |
|---|---|
| **Keine Sicherungen** | Keine automatischen Sicherungen. |
| **Nach N Nachrichten** | Eine Sicherung nach je *N* generierten Abschnitten. |
| **Nach N Minuten** | Eine Sicherung nach einem generierten Abschnitt, wenn seit der letzten automatischen Sicherung mindestens *N* Minuten vergangen sind. |

Um für ein Buch eine andere Strategie zu verwenden, aktiviere im Tab *Sicherungen* des Buchs **Abweichung je Manuskript** und wähle dort die Strategie und die Zahl. Wenn du das Häkchen entfernst, kehrt das Buch zum Standard aus den *Einstellungen* zurück.

Automatische Sicherungen werden nur angelegt, nachdem ein Abschnitt generiert wurde; ein Buch, das du nur liest, bekommt also keine neuen Sicherungen.

<a id="where-backups-are-stored"></a>

## Wo Sicherungen gespeichert werden

Jede Sicherung ist eine JSON-Datei im Datenordner von Marginalia:

```
~/.marginalia/data/<your login>/backups/manuscripts/<book id>/
```

Bei der [Docker-Version](../getting-started/docker-server.md) ist das `./data/data/<login>/...` auf dem Host. Die Dateien liegen nicht in der Datenbank, daher enthält eine [Datenbanksicherung](../administration/database-backups.md) sie nicht. Nimm den gesamten Ordner `.marginalia` in deine eigenen Sicherungen auf.

Auch die Bilddateien sind nicht in den Sicherungen enthalten; sie liegen im Ordner `data/<your login>/images` neben `backups`. Sie sind ebenfalls nicht in einer [Datenbanksicherung](../administration/database-backups.md) enthalten, siehe dort.
