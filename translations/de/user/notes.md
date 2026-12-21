---
label: Notizen
order: 950
icon: note
---

# Notizen

Deine Notizen sind ein kleines eigenes Wiki: Seiten mit Titel, Schlagwörtern und Markdown-Text, die wie die Seiten von Wikipedia miteinander verlinkt werden können. Die **globalen Notizen** gehören dir und nicht einem Buch. Du kannst sie von überall in der Anwendung aus öffnen. Ein Buch kann außerdem eigene Seiten haben (die Erweiterung [Story-Notizen](extensions/story-notes.md) zeigt sie im Story-Editor an). Beide werden auf die gleiche Weise durchsucht und geschrieben, und ein Link kann von der einen Art zur anderen führen.

<a id="opening-the-global-notes"></a>

## Die globalen Notizen öffnen

Die runde Schaltfläche mit dem Haftnotizzettel öffnet deine globalen Notizen neben dem, was du gerade tust: der Buchliste, dem Story-Editor, einem Einstellungsdialog. Die Seite und ihre Dialoge rücken zur Seite, sodass du eine Notiz lesen und gleichzeitig schreiben kannst. Dieselbe Schaltfläche schließt sie wieder. Ziehe am Rand der Notizen, um sie breiter oder schmaler zu machen; die Breite wird in deinem Browser gespeichert. Auf dem Smartphone schieben sich die Notizen von unten auf den Bildschirm.

Wenn du sie zum ersten Mal öffnest, siehst du die **Hauptseite**. Sie wird für dich leer angelegt und ist ein guter Ort für Links zu den Seiten, die du am häufigsten brauchst.

<a id="reading-and-browsing"></a>

## Lesen und Durchstöbern

Eine Seite wird so angezeigt, wie du sie lesen würdest: mit Titel, Schlagwörtern und Text. Jedes `[[link]]` im Text kann angeklickt werden und öffnet die Seite, die es nennt. Ein Link auf eine Seite, die es noch nicht gibt, öffnet einen Platzhalter mit **Erstellen**, der diese Seite anlegt. Unter dem Text stehen die Seiten, die **link here**.

Die Schaltflächen neben den Reitern führen **back** zur Seite, von der du kamst, zur **Hauptseite** und starten eine **neue Seite**.

| Reiter | |
|---|---|
| **Lesen** | Die Seite wie oben beschrieben. |
| **Bearbeiten** | Der Titel, die Schlagwörter (durch Kommas getrennt), der Text in Markdown und *Für Assistenten sichtbar*. **Speichern** sichert die Seite, **Abbrechen** führt zurück zum Lesen, **Seite löschen** entfernt sie (die Hauptseite kann nicht gelöscht werden). Beim Verlassen einer geänderten Seite wird vorher nachgefragt, bevor die Änderungen verworfen werden. |
| **Alle Seiten** | Alle Seiten dieser Notizen nach Titel, mit der ersten Zeile des Textes und den Schlagwörtern; beim Scrollen werden weitere geladen. Klicke auf eine, um sie zu lesen. |
| **Suchen** | Durchsucht die Titel, die Schlagwörter und den Text aller deiner Seiten, der globalen und der aller Bücher. Ein Treffer aus einem anderen Bereich zeigt, wo er liegt. Alle Wörter der Suchanfrage müssen in einer Seite vorkommen. `"two words"` sucht die Wörter zusammen, und `drag*` sucht Wörter, die mit *drag* beginnen. |

Ein Titel ist unter den Seiten derselben Notizen eindeutig (Groß- und Kleinschreibung spielt keine Rolle). Er darf keine Klammern, keinen senkrechten Strich (`|`) und keinen Zeilenumbruch enthalten, denn ein Link könnte ihn sonst nicht benennen. Wenn du eine Seite umbenennst, werden die Links auf sie in deinen anderen Seiten angepasst.

## Links

| Geschrieben | Führt zu |
|---|---|
| `[[Title]]` | Die Seite *Titel* derselben Notizen (der globalen oder desselben Buches). |
| `[[Title\|other words]]` | Dieselbe Seite, angezeigt mit *anderen Worten*. |
| `[[global:Title]]` | Die Seite *Titel* deiner globalen Notizen, aus den Notizen eines Buches heraus. |
| `[[<book uuid>:Title]]` | Die Seite *Titel* in den Notizen eines Buches. |

**Bilder.** Im Bearbeitungsmodus lädt **Bild hinzufügen** ein Bild auf die Seite hoch (oder du ziehst es dorthin). Die Bilder der Seite werden unter ihrem Text aufgelistet: Ein Klick auf eines fügt es an der Cursorposition in den Text ein (als `![name](resource:…)`). Das Kreuz entfernt es beim Speichern von der Seite. Die Kopierschaltfläche kopiert das Bild in die Zwischenablage, damit du es in einem anderen Programm einfügen kannst (Browser erlauben das nur auf einer Seite, die über HTTPS oder von deinem eigenen Computer ausgeliefert wird). Ein Bild, das der Text noch anzeigt, bleibt erhalten. Die Bilder werden beim Kopieren oder Sichern eines Buches mitgenommen.

Du musst dir Titel oder IDs nicht merken: Während du `[[` in den Text tippst, schlägt dir eine Liste darunter passende Ziele vor, und zwar die Seiten dieser Notizen, deine **globalen Notizen** und deine **Bücher** (mit den Ordnern, in denen sie liegen). Klicke eine an oder wähle sie mit den Pfeiltasten und Enter aus. Eine Seite vervollständigt den Link. Die globalen Notizen oder ein Buch setzen ihr Präfix (`global:`, die uuid des Buches), und die Liste zeigt dann deren Seiten. Escape blendet die Liste aus, bis du wieder tippst.

Eine Seite eines anderen Buches oder der globalen Notizen öffnet sich an derselben Stelle, mit einer Zeile, die angibt, wem die Seite gehört.

<a id="where-they-are-kept"></a>

## Wo sie gespeichert sind

Die Seiten werden mit deinem Konto in der Datenbank gespeichert; andere Benutzer sehen sie nie. Die Seiten eines Buches sind in dessen [Sicherungen](books/backups.md) und Kopien enthalten und kommen mit ihnen zurück. Sie werden endgültig gelöscht, wenn das Buch endgültig gelöscht wird. Die globalen Notizen werden zusammen mit deinen übrigen Daten in den Datenbanksicherungen des Administrators aufbewahrt.
