---
label: Notizen
order: 950
icon: note
---

# Notizen

Ihre Notizen sind ein kleines eigenes Wiki: Seiten mit einem Titel, Tags und Markdown-Text, die wie die Seiten von
Wikipedia miteinander verlinkt sind. Die **globalen Notizen** gehören Ihnen, nicht einem Buch, und lassen sich von überall in der Anwendung öffnen. Auch ein Buch kann
eigene Seiten haben (die Erweiterung [Story Notes](extensions/story-notes.md) zeigt sie im Story-Editor); beide werden
auf die gleiche Weise durchsucht und geschrieben, und ein Link kann von der einen zur anderen führen.

<a id="opening-the-global-notes"></a>

## Die globalen Notizen öffnen

Der runde Button mit dem Haftnotizzettel öffnet Ihre globalen Notizen neben dem, womit Sie gerade arbeiten: der Bücherliste, dem Story-Editor, einem Einstellungsdialog. Die Seite und ihre Dialoge machen Platz für die Notizen, sodass Sie eine Notiz lesen und gleichzeitig schreiben können.
Derselbe Button schließt sie wieder. Ziehen Sie am Rand der Notizen, um sie breiter oder schmaler zu machen; die Breite wird in
Ihrem Browser gespeichert. Auf dem Smartphone fahren die Notizen vom unteren Bildschirmrand herauf, und der Button ist ausgeblendet, solange die Schublade mit den Tabs geöffnet ist.

Wenn Sie die Notizen zum ersten Mal öffnen, sehen Sie die **Hauptseite**, die leer für Sie angelegt wird: ein guter Ort für Links zu den Seiten,
die Sie am häufigsten brauchen.

<a id="reading-and-browsing"></a>

## Lesen und Stöbern

Eine Seite wird so angezeigt, wie Sie sie lesen würden: mit Titel, Tags und Text. Jedes `[[link]]` im Text lässt sich anklicken und öffnet
die Seite, die es nennt; ein Link auf eine Seite, die noch nicht existiert, öffnet einen Platzhalter mit **Erstellen**, womit Sie diese Seite anlegen.
Unter dem Text stehen die Seiten, die **hierher verlinken**.

Die Buttons neben den Tabs führen **zurück** zur vorherigen Seite, zur **Hauptseite** und starten eine **neue Seite**.

| Tab | |
|---|---|
| **Lesen** | Die Seite, wie oben beschrieben. |
| **Bearbeiten** | Der Titel, die Tags (durch Kommas getrennt), der Text in Markdown und *Für Assistenten sichtbar*. **Speichern** sichert die Seite, **Abbrechen** kehrt zum Lesen zurück, **Seite löschen** entfernt sie (die Hauptseite kann nicht gelöscht werden). Wenn Sie eine geänderte Seite verlassen, wird zuvor nachgefragt, ob die Änderungen verworfen werden sollen. |
| **Alle Seiten** | Alle Seiten dieser Notizen nach Titel, mit der ersten Textzeile und den Tags; beim Scrollen werden weitere geladen. Klicken Sie eine an, um sie zu lesen. |
| **Suchen** | Durchsucht die Titel, die Tags und den Text **aller** Ihrer Seiten, der globalen und der aller Bücher; bei einem Treffer von anderswo steht dabei, wo er sich befindet. Alle Wörter der Suchanfrage müssen auf einer Seite vorkommen; `"two words"` sucht die Wörter zusammenhängend und `drag*` Wörter, die mit *drag* beginnen. |

Ein Titel ist unter den Seiten derselben Notizen eindeutig (Groß- und Kleinschreibung spielen keine Rolle) und darf keine Klammern, keinen senkrechten Strich (`|`) und keinen
Zeilenumbruch enthalten: Ein Link könnte ihn nicht benennen. Wenn Sie eine Seite umbenennen, werden die Links auf sie in Ihren anderen Seiten angepasst.

## Links

| Geschrieben | Führt zu |
|---|---|
| `[[Title]]` | Der Seite *Title* derselben Notizen (der globalen oder desselben Buches). |
| `[[Title\|other words]]` | Derselben Seite, angezeigt mit *other words*. |
| `[[global:Title]]` | Der Seite *Title* Ihrer globalen Notizen, aus den Notizen eines Buches heraus. |
| `[[<book uuid>:Title]]` | Der Seite *Title* der Notizen eines Buches. |

**Bilder.** Unter „Bearbeiten“ lädt **Bild hinzufügen** ein Bild auf die Seite hoch (oder legen Sie es per Drag-and-drop dort ab). Die Bilder der Seite sind unter
ihrem Text aufgelistet: Klicken Sie eines an, um es dort in den Text einzufügen, wo der Cursor steht (als `![name](resource:…)`), und das Kreuz entfernt es beim Speichern
von der Seite. Der Kopieren-Button kopiert das Bild in die Zwischenablage, damit Sie es in ein anderes Programm einfügen können (Browser erlauben dies nur auf
einer über HTTPS ausgelieferten Seite oder auf Ihrem eigenen Computer). Ein Bild, das der Text noch anzeigt, bleibt erhalten. Die Bilder werden mitkopiert, wenn das Buch kopiert oder gesichert wird.

Sie müssen sich keine Titel oder IDs merken: Während Sie `[[` im Text tippen, schlägt Ihnen eine Liste darunter vor, was zu dem passt, was Sie
bisher eingegeben haben: die Seiten dieser Notizen, Ihre **globalen Notizen** und Ihre **Bücher** (mit den Ordnern, in denen sie liegen). Klicken Sie einen Eintrag an
oder wählen Sie ihn mit den Pfeiltasten und Enter. Eine Seite vervollständigt den Link. Die globalen Notizen oder ein Buch setzen ihr Präfix ein
(`global:`, die UUID des Buches), und die Liste zeigt dann deren Seiten. Esc blendet die Liste aus, bis Sie weitertippen.

Eine Seite aus einem anderen Buch oder aus den globalen Notizen öffnet sich an derselben Stelle, mit einer Zeile, die angibt, wem die Seite gehört.

<a id="where-they-are-kept"></a>

## Wo sie gespeichert sind

Die Seiten werden mit Ihrem Konto in der Datenbank gespeichert; andere Benutzer sehen sie nie. Die Seiten eines Buches sind in dessen
[Backups](books/backups.md) und Kopien enthalten und kommen mit ihnen zurück; sie werden endgültig gelöscht, wenn das Buch endgültig gelöscht wird.
Die globalen Notizen werden zusammen mit Ihren übrigen Daten in den Datenbank-Backups des Administrators aufbewahrt.
