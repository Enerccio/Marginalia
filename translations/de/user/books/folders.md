---
label: Ordner
order: 98
---

# Ordner

Ordner sortieren deine Bücher so, wie Ordner auf einer Festplatte Dateien sortieren. Ein Ordner enthält Bücher und weitere Ordner, beliebig tief verschachtelt, und die Bücherliste zeigt immer einen Ordner auf einmal. Ein Ordner kann außerdem **Einstellungen** enthalten (Sprache, Erzählperspektive, Zeitform, Stil, die Vorlagen und die Prompts): Die Bücher darin und in den Ordnern darunter schreiben damit, sofern sie keine eigenen haben. Das ist der wichtigste Grund, Ordner zu verwenden: Lege den Stil einer Reihe einmal fest, und jedes Buch der Reihe hat ihn.

![Der Tab Books mit Ordnern](../../images/books-folders.png)

<a id="moving-around"></a>

## Sich zurechtfinden

Über den Büchern zeigt die Liste die Ordner des aktuellen Ordners, in der Reihenfolge der sortierten Spalten. Klicke auf den **Namen** eines Ordners, um ihn zu öffnen. Der Pfad aus Schaltflächen über der Liste (`Books / Sci-fi / Expanse`) zeigt, wo du bist; klicke auf einen Teil davon, um dorthin zurückzugehen.

Das Kontrollkästchen **Include subfolders** listet alle Bücher unterhalb des aktuellen Ordners auf, in beliebiger Tiefe (auf der obersten Ebene sind das alle deine Bücher), und fügt eine Spalte **Folder** mit dem Ort jedes Buchs hinzu. Der aktuelle Ordner und das Kontrollkästchen werden gemerkt, auch wenn du die Seite neu lädst.

Die Zeile eines Ordners zeigt, wie viele Bücher darunter liegen, in beliebiger Tiefe. Die Zeile eines Buchs zeigt die Wörter und Tokens seines [aktiven Zweigs](branches-and-story-tree.md). Die Filter **Name** und **Tags** wirken sowohl auf Ordner als auch auf Bücher (Ordner haben Tags, siehe [Ordner mit Tags versehen](#tagging-folders)), und zwar im aktuellen Ordner oder, mit *Include subfolders*, darunter.

Das **Last Modified** eines Ordners richtet sich nach seinen Büchern: Wenn sich ein Buch darin oder in einem Ordner darunter ändert (oder einer seiner Teile), wird auch der Ordner als geändert markiert. Sortiere danach, um zu sehen, wo du zuletzt geschrieben hast. Ein Buch zu öffnen oder zu verschieben zählt nicht.

<a id="what-the-buttons-do"></a>

### Was die Schaltflächen tun

| Schaltfläche | |
|---|---|
| **New folder** (Kopfzeile) | Legt einen Ordner im aktuellen an. Ein Name darf nicht leer sein, nicht länger als 255 Zeichen sein und kein `/` enthalten, und er darf nicht der Name eines anderen Ordners am selben Ort sein (Groß- und Kleinschreibung spielt keine Rolle). |
| das Zahnrad eines Ordners | Die [Einstellungen des Ordners](#folder-settings). |
| der Stift eines Ordners | Benennt ihn um. |
| der Papierkorb eines Ordners | Löscht ihn, siehe [Einen Ordner löschen](#deleting-a-folder). |
| **Move to folder** (ein Buch) | Wählt den Ordner aus, in den das Buch gelegt wird. |
| der Stern eines Buchs | Macht es zu einem [Favoriten](#favorites). |
| **Add Book**, die Importe | Das neue Buch kommt in den **aktuellen Ordner**. Ein [Klon](managing-books.md#cloning-a-book) wird neben sein Original gelegt. |

<a id="folder-settings"></a>

## Ordnereinstellungen

Das Zahnrad eines Ordners öffnet seine Einstellungen (das Fenster **Organise** hat dieselbe Schaltfläche, Taste `i`):

![Die Einstellungen eines Ordners](../../images/folder-settings.png)

- **Name**, **Description** und **Tags**.
- **Language** und dieselben Felder wie der Tab [Prompts](prompts.md) eines Buchs: Master-Vorlage, Erzählperspektive, Zeitform, Stil und die Prompts.
- **Versions kept per part**: wie viele frühere Versionen eines Teils der [Verlauf](version-history.md#how-many-versions-are-kept) für die Bücher in dem Ordner und in den Ordnern darunter aufbewahrt. Von allen Grenzen oberhalb eines Buchs gilt die strengste.
- **Extension Settings**, wenn eine geladene [Erweiterung](../extensions/index.md) Einstellungen hat, die Bücher erben, siehe [Einstellungen von Erweiterungen](prompts.md#settings-of-extensions).
- **Phrase watch list**: die Wendungen, auf die die Bücher in dem Ordner geprüft werden, zusätzlich zu denen aus deinen Einstellungen und aus den Ordnern darüber, siehe [Auf Wendungen achten](annotations.md#watching-for-phrases).

Alles ist optional. Ein leeres Feld wird *geerbt*, und das wird auch angezeigt: Der graue Text im Feld ist der Wert, den es erbt, und die Zeile darunter sagt, woher er stammt. Drücke **Save**, um den Ordner zu speichern; Name und Beschreibung lassen sich jederzeit ändern, aber eine Änderung der Sprache oder einer Texteinstellung wird abgelehnt, während ein Agent an einem Buch in dem Ordner oder darunter arbeitet: Die Meldung nennt das Buch, [pausiere oder stoppe zuerst seinen Lauf](../agents.md).

<a id="where-the-settings-of-a-book-come-from"></a>

### Woher die Einstellungen eines Buchs kommen

Ein Buch verwendet für jede dieser Einstellungen die erste der folgenden, die nicht leer ist:

1. das **Buch** selbst (seine Tabs *About* und *Prompts*),
2. den **Ordner**, in dem das Buch liegt,
3. den Ordner darüber, und so weiter bis nach ganz oben,
4. deine **Benutzereinstellungen** (*Settings → Templates*, siehe [Konto & Einstellungen](../account.md)),
5. den **eingebauten Standard**.

Ein leerer Text gilt als nicht gesetzt. Nachgeschlagen wird erst, wenn der Wert gebraucht wird (wenn ein Teil generiert, eine Zusammenfassung erstellt, ein Teil neu entworfen wird...), nichts wird in das Buch kopiert, wenn du es in einen Ordner legst: **Ein Buch in einen anderen Ordner zu verschieben ändert, wie es schreibt**, und eine Einstellung eines Ordners zu ändern, ändert jedes Buch darunter, das keine eigene setzt.

Der Tab [Prompts](prompts.md#inherited-settings) eines Buchs zeigt das an: Unter jedem Feld steht, woher sein Wert kommt (*Inherited from the folder "Sci-fi"*, *Inherited from your settings* oder *Built-in default*).

<a id="language"></a>

### Sprache

Das Feld **Language** eines Buchs (der Tab [About](managing-books.md#the-about-tab)) und eines Ordners kann leer bleiben, was *erben* bedeutet: Das Buch übernimmt die Sprache des nächsten Ordners darüber, der eine festlegt, andernfalls Englisch. Ein leeres Feld zeigt, welche Sprache das ist und woher sie kommt. Das Feld hat eine Schaltfläche zum Leeren; wenn du es leerst, wird wieder geerbt (früher wurde daraus Englisch). Alles, was die Sprache eines Buchs anzeigt oder verwendet, nimmt diejenige, die es zusammen mit seinen Ordnern hat: die Silbentrennung des Textes, der Export und die Tabelle [Mass Change Language](#mass-changes).

<a id="deleting-a-folder"></a>

## Einen Ordner löschen

Die Papierkorb-Schaltfläche eines Ordners fragt, was zu tun ist:

- **ein leerer Ordner** wird nach einer Bestätigung gelöscht;
- **ein Ordner mit Büchern oder Ordnern darin** bietet **Move its content to the folder above** (der Standard) oder **Delete everything in it as well** an. Das zweite fragt noch einmal nach, mit der Anzahl der Bücher und Ordner, und schickt die Bücher in den [Trash](../trash.md), aus dem du sie zurückholen kannst. Ein gelöschter Ordner selbst wird im Trash nicht aufgeführt.

Wenn ein Ordner darin denselben Namen hat wie ein Ordner im übergeordneten Ordner, wird das Hochschieben des Inhalts abgelehnt (Namen sind eindeutig): Benenne zuerst einen von beiden um. Ein Ordner mit einem Buch, an dem ein Agent arbeitet, kann weder gelöscht noch verschoben werden, da sich sonst die Einstellungen dieses Buchs während des Laufs ändern würden.
<a id="organise"></a>

## Organisieren

**Organise** (im Menü **Manage** in der Kopfzeile der Liste) öffnet ein Fenster mit zwei Bereichen, die jeweils einen Ordner anzeigen, um Bücher und
Ordner vom einen in den anderen zu verschieben und zu kopieren, ohne jeden einzeln zu öffnen. Beim Öffnen zeigt der linke Bereich den Ordner, in dem du warst, und der rechte
den Ordner, den er zuletzt angezeigt hat.

![Das Fenster Organise](../../images/organise-dialog.png)

| Taste | |
|---|---|
| Left / Right / Tab | Der andere Bereich. |
| Up / Down | Der Cursor. |
| Enter | Öffnet den Ordner unter dem Cursor. |
| Backspace | Geht eine Ebene nach oben. |
| Space oder Insert | Markiert den Eintrag unter dem Cursor; Shift + Up / Down markiert beim Bewegen. |
| Klick auf ein Kontrollkästchen | Markiert den Eintrag oder hebt die Markierung auf; **Shift + Klick** markiert (oder entfernt die Markierung von) allen Einträgen zwischen ihm und dem zuvor angeklickten Kästchen. |

Eine Reihe von Schaltflächen am unteren Rand wirkt auf das, was **markiert** ist (oder, wenn nichts markiert ist, auf das, was unter dem Cursor steht), und
zeigt die jeweilige Taste in Klammern:

| Schaltfläche | Taste | |
|---|---|---|
| **Copy** | `c` | Kopiert in den Ordner des *anderen* Bereichs. |
| **Move** | `m` | Verschiebt in den Ordner des anderen Bereichs. |
| **New folder** | `n` | Legt einen Ordner im Ordner des aktiven Bereichs an. |
| **Rename** | `Shift+r` | Benennt den Ordner oder das Buch unter dem Cursor um. |
| **Delete** | `Delete` | Löscht den Eintrag, wie in der Liste. |
| **Folder settings** | `i` | Die [Einstellungen](#folder-settings) des Ordners unter dem Cursor. |
| **Mass Change Model/Protocol**, **Mass Change Language**, **Mass Rename**, **Tag books** | `p`, `l`, `Shift+n`, `t` | Die [Massenänderungen](#mass-changes) für die markierten Bücher oder für die Bücher im Ordner des aktiven Bereichs (mit eigenem *Include subfolders*). Nach einem Massen-Umbenennen zeigen die Bereiche die neuen Namen. |
| **Advanced search** | `f` | Die [Suche](managing-books.md#advanced-search) im Ordner des aktiven Bereichs, wahlweise mit *Include subfolders*. Ein Treffer hat **Show in folder**, was den Bereich dorthin führt und das Buch markiert. |
| **Show folder in the list** | `o` | Schließt das Fenster und öffnet den Ordner des aktiven Bereichs in der Bücherliste. |

Wenn du das Fenster schließt, wird die Bücherliste neu eingelesen, sodass alles, was du angelegt, verschoben, kopiert, umbenannt oder gelöscht hast, sofort sichtbar ist (gibt es den Ordner, in dem
die Liste stand, nicht mehr, wechselt sie zur obersten Ebene).

Die Tasten sind Aktionen der [Tastenkürzel](../account.md#keyboard-shortcuts) in den *Settings*: Du kannst sie dort ändern oder entfernen
(standardmäßig werden keine Funktionstasten verwendet, weil ein Mac und die Browser sie für sich beanspruchen). Die Schaltflächen zeigen die Taste, die du festgelegt hast.

<a id="copying"></a>

### Kopieren

Eine **Kopie** eines Buches ist ein [Klon](managing-books.md#cloning-a-book); das Fenster fragt, ob nur der aktuelle Zweig übernommen werden
soll. Die Kopie eines Ordners ist ein neuer Ordner mit den Einstellungen, der Beschreibung und den Tags des Originals sowie Kopien aller Bücher
und Ordner darin. Das Kopieren kann lange dauern, daher läuft es hinter einem Fortschrittsbalken und lässt sich nicht abbrechen. Schlägt es auf halbem Weg fehl, bleiben
die bis dahin erstellten Kopien erhalten, jede davon vollständig.

Ein **Verschieben** geschieht sofort und lässt sich rückgängig machen, indem du zurückverschiebst. Ein Ordner kann weder in sich selbst noch in einen Ordner unterhalb von ihm verschoben werden.

<a id="when-a-name-is-taken"></a>

### Wenn ein Name schon vergeben ist

Gibt es im Ziel bereits einen Ordner mit demselben Namen, fragt das Fenster, was mit diesem Ordner geschehen soll, mit **Apply to all**
für die übrigen:

| Auswahl | |
|---|---|
| **Rename** | Der Ordner erhält einen anderen Namen. |
| **Skip** | Er bleibt, wo er ist (und wird nicht kopiert). |
| **Merge** | Sein Inhalt wird in den vorhandenen Ordner gelegt; gleichnamige Ordner darin werden ihrerseits zusammengeführt. |

Bei Büchern gibt es nie Konflikte: Ihre Namen dürfen mehrfach vorkommen.

<a id="mass-changes"></a>

## Massenänderungen

Das Menü **Manage → Mass changes** der Liste (und die Schaltflächen von Organise) ändern viele Bücher auf einmal. **Mass Change
Model/Protocol** weist den Büchern ein Modell und/oder ein Protokoll zu, **Mass Change Language** eine Sprache, **Mass Rename**
fügt ihren Namen ein Präfix oder Postfix hinzu, ersetzt darin einen Text oder nummeriert sie, **Mass Change Only in the Extended API**
hält sie aus der Bücherliste der HTTP-API heraus oder führt sie dort wieder auf (nur im Menü), **Tag books**
und **Tag folders** fügen einen Tag hinzu oder entfernen ihn. Siehe [Bücher verwalten](managing-books.md#tagging-many-books-at-once). Von der Liste aus
wirken sie auf die Bücher des aktuellen Ordners, mit eigenem **Include subfolders**.

<a id="favorites"></a>

## Favoriten

Der Stern in der Zeile eines Buches macht es zu einem **Favoriten**. Solange du mindestens einen hast, zeigt die oberste Ebene den virtuellen Ordner **Favorites**
(einen Stern) mit den Favoritenbüchern aus allen deinen Ordnern. Er ist nur eine Ansicht: Du kannst darin weder ein Buch noch einen Ordner anlegen, und wenn du
den Stern entfernst, verschwindet das Buch aus dieser Ansicht, nicht aus seinem Ordner. Favoriten werden in deinen Einstellungen gespeichert.

<a id="tagging-folders"></a>

## Ordner mit Tags versehen

Ordner haben Tags, genau wie Bücher. **Manage → Mass changes → Tag folders** versieht viele Ordner auf einmal mit Tags. Die Tags eines Ordners
ändern nichts an den Tags seiner Bücher, und sie sind nicht Teil eines [Backups](backups.md).

<a id="folders-and-other-features"></a>

## Ordner und andere Funktionen

- **Backups.** Ein [Backup](backups.md#backups-and-folders) merkt sich die Ordner seines Buches, und eine exportierte Datei kann die
  Einstellungen mitführen, die das Buch erbt.
- **Agenten.** Ein [Agent](../agents.md#agents-and-folders) schreibt mit den Einstellungen der Ordner seines Buches.
- **Hilfe-Assistent.** Wenn du es erlaubst, kann der [Assistent](../administration/help-assistant.md#your-books) deine
  Bücher und Ordner nachschlagen.
- **Telefon.** Das [Telefon-Layout](../phone.md#books) zeigt dieselben Ordner als Karten und legt sie an, benennt sie um, richtet sie ein und löscht sie; Organise und die Massenänderungen findest du im Menü **⋮** in seiner Kopfzeile.
- **Viewer.** Der [Viewer](publishing.md#folders-in-the-list) listet die Ordner ebenfalls auf und öffnet sich in dem, den du zuletzt verlassen hast.
