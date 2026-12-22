---
label: Notizen
order: 950
icon: note
---

# Notizen

Deine Notizen sind ein kleines Wiki für dich allein: Seiten mit Titel, Tags und Markdown-Text, die wie die Seiten von Wikipedia miteinander verlinkt sind. Die **globalen Notizen** gehören dir und nicht einem Buch, und du kannst sie von überall in der Anwendung aus öffnen. Auch ein Buch kann eigene Seiten haben (die Erweiterung [Story Notes](extensions/story-notes.md) zeigt sie im Story-Editor); beide werden auf dieselbe Weise durchsucht und geschrieben, und ein Link kann von der einen zur anderen führen.

<a id="opening-the-global-notes"></a>

## Die globalen Notizen öffnen

Der runde Button mit dem Haftzettel öffnet deine globalen Notizen neben dem, was du gerade tust: der Bücherliste, dem Story-Editor, einem Einstellungsdialog. Die Seite und ihre Dialoge machen ihnen Platz, sodass du eine Notiz lesen und gleichzeitig schreiben kannst. Derselbe Button schließt sie wieder. Ziehe am Rand der Notizen, um sie breiter oder schmaler zu machen; die Breite wird in deinem Browser gespeichert. Auf einem Smartphone schieben sich die Notizen von unten ins Bild, und der Button ist ausgeblendet, solange die Schublade mit den Tabs geöffnet ist.

Wenn du sie zum ersten Mal öffnest, siehst du die **Hauptseite**, die leer für dich angelegt wird: ein guter Ort für Links zu den Seiten, die du am häufigsten brauchst.

<a id="reading-and-browsing"></a>

## Lesen und Stöbern

Eine Seite wird so angezeigt, wie du sie lesen würdest: mit Titel, Tags und Text. Jedes `[[link]]` im Text lässt sich anklicken und öffnet die Seite, die es nennt; ein Link zu einer Seite, die noch nicht existiert, öffnet einen Platzhalter mit **Erstellen**, womit du diese Seite anlegst. Unter dem Text stehen die Seiten, die **hierher verlinken**.

Die Buttons neben den Tabs führen **zurück** zur Seite, von der du gekommen bist, zur **Hauptseite** und starten eine **neue Seite**.

| Tab | |
|---|---|
| **Lesen** | Die Seite, wie oben beschrieben. |
| **Bearbeiten** | Der Titel, die Tags (durch Kommas getrennt), der Text in Markdown und *Für Assistenten sichtbar*. **Speichern** sichert die Änderungen, **Abbrechen** kehrt zum Lesen zurück, **Seite löschen** entfernt die Seite (die Hauptseite kann nicht gelöscht werden). Wenn du eine geänderte Seite verlässt, wirst du gefragt, bevor die Änderungen verworfen werden. |
| **Alle Seiten** | Jede Seite dieser Notizen nach Titel, mit der ersten Textzeile und den Tags; beim Scrollen werden weitere geladen. Klicke eine an, um sie zu lesen. |
| **Suchen** | Durchsucht die Titel, die Tags und den Text **aller** deiner Seiten, der globalen und der von jedem Buch; ein Ergebnis von anderswo sagt, wo es steht. Alle Wörter der Suchanfrage müssen auf einer Seite vorkommen; `"two words"` sucht die Wörter zusammen, und `drag*` sucht Wörter, die mit *drag* beginnen. |

Ein Titel ist unter den Seiten derselben Notizen eindeutig (Groß- und Kleinschreibung spielt keine Rolle) und darf keine Klammern, keinen senkrechten Strich (`|`) und keinen Zeilenumbruch enthalten: Ein Link könnte ihn sonst nicht benennen. Wenn du eine Seite umbenennst, ändern sich die Links darauf in deinen anderen Seiten.

## Links

| Geschrieben | Führt zu |
|---|---|
| `[[Title]]` | Der Seite *Title* derselben Notizen (der globalen oder desselben Buchs). |
| `[[Title\|other words]]` | Derselben Seite, mit dem Text *other words*. |
| `[[global:Title]]` | Der Seite *Title* deiner globalen Notizen, aus den Notizen eines Buchs. |
| `[[<book uuid>:Title]]` | Der Seite *Title* der Notizen eines Buchs. |

**Bilder.** Unter Bearbeiten lädt **Bild hinzufügen** ein Bild auf die Seite hoch (oder ziehe es dorthin). Die Bilder der Seite sind unter ihrem Text aufgelistet: Klicke eines an, um es dort in den Text einzufügen, wo der Cursor steht (als `![name](resource:…)`); das Kreuz entfernt es von der Seite, sobald du speicherst. Der Kopieren-Button kopiert das Bild in die Zwischenablage, damit du es in ein anderes Programm einfügen kannst (Browser erlauben das nur auf einer Seite, die über HTTPS ausgeliefert wird, oder von deinem eigenen Computer aus). Ein Bild, das der Text noch zeigt, bleibt erhalten. Die Bilder werden mitkopiert oder mitgesichert, wenn das Buch kopiert oder gesichert wird.

Du musst dir weder Titel noch IDs merken: Während du `[[` im Text tippst, schlägt dir eine Liste darunter vor, was zu dem passt, was du bisher getippt hast: die Seiten dieser Notizen, deine **globalen Notizen** und deine **Bücher** (mit den Ordnern, in denen sie liegen). Klicke einen Eintrag an oder wähle ihn mit den Pfeiltasten und Enter. Eine Seite vervollständigt den Link. Die globalen Notizen oder ein Buch setzen ihr Präfix ein (`global:`, die UUID des Buchs), und die Liste zeigt dann ihre Seiten. Esc blendet die Liste aus, bis du weitertippst.

Eine Seite eines anderen Buchs oder der globalen Notizen öffnet sich an derselben Stelle, mit einer Zeile, die sagt, wem die Seite gehört.

<a id="where-they-are-kept"></a>

## Wo sie gespeichert sind

Die Seiten werden mit deinem Konto in der Datenbank gespeichert; andere Nutzer sehen sie nie. Die Seiten eines Buchs sind in seinen [Backups](books/backups.md) und Kopien enthalten und kommen mit ihnen zurück; sie werden endgültig gelöscht, wenn das Buch endgültig gelöscht wird. Die globalen Notizen werden zusammen mit deinen übrigen Daten in den Datenbank-Backups des Administrators aufbewahrt.
