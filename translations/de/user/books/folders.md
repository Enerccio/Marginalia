---
label: Ordner
order: 98
---

# Ordner

Ordner sortieren deine Bücher so, wie Ordner auf einer Festplatte Dateien sortieren. Ein Ordner enthält Bücher und weitere Ordner, so tief verschachtelt, wie du möchtest, und die Bücherliste zeigt jeweils einen Ordner an. Ein Ordner kann außerdem **Einstellungen** enthalten (Sprache, Erzählperspektive, Zeitform, Stil, die Vorlagen und die Prompts): Die Bücher darin und in den darunterliegenden Ordnern schreiben mit diesen Einstellungen, sofern sie keine eigenen haben. Das ist der Hauptgrund, Ordner zu verwenden: Lege den Stil einer Reihe einmal fest, und jedes Buch der Reihe übernimmt ihn.

![Der Tab „Bücher“ mit Ordnern](../../images/books-folders.png)

<a id="moving-around"></a>

## Sich zurechtfinden

Oberhalb der Bücher zeigt die Liste die Ordner des aktuellen Ordners an, in der Reihenfolge der sortierten Spalten. Klicke auf den **Namen** eines Ordners, um ihn zu öffnen. Der Pfad aus Schaltflächen über der Liste (`Books / Sci-fi / Expanse`) zeigt, wo du dich befindest; klicke auf einen Teil davon, um dorthin zurückzukehren.

Das Kontrollkästchen **Unterordner einbeziehen** listet jedes Buch unterhalb des aktuellen Ordners auf, in beliebiger Tiefe (auf der obersten Ebene sind das alle deine Bücher), und fügt eine Spalte **Ordner** mit dem jeweiligen Speicherort hinzu. Der aktuelle Ordner und das Kontrollkästchen werden gespeichert, auch wenn du die Seite neu lädst.

Eine Ordnerzeile zeigt, wie viele Bücher darunter liegen, in beliebiger Tiefe. Eine Buchzeile zeigt die Wörter und Tokens des [aktiven Zweigs](branches-and-story-tree.md). Die Filter **Name** und **Tags** wirken sowohl auf Ordner als auch auf Bücher (Ordner haben Tags, siehe [Ordner taggen](#tagging-folders)), im aktuellen Ordner oder, mit *Unterordner einbeziehen*, auch darunter.

Das **Zuletzt geändert** eines Ordners richtet sich nach seinen Büchern: Wenn sich ein Buch darin oder in einem darunterliegenden Ordner ändert (oder einer seiner Abschnitte), wird auch der Ordner aktualisiert. Sortiere danach, um zu sehen, wo du zuletzt geschrieben hast. Ein Buch zu öffnen oder zu verschieben zählt nicht.

<a id="what-the-buttons-do"></a>

### Was die Schaltflächen bewirken

| Schaltfläche | |
|---|---|
| **Neuer Ordner** (Kopfzeile) | Legt einen Ordner im aktuellen Ordner an. Ein Name darf nicht leer sein, nicht länger als 255 Zeichen sein und kein `/` enthalten, und er darf nicht der Name eines anderen Ordners am selben Ort sein (Groß- und Kleinschreibung spielt keine Rolle). |
| das Zahnrad eines Ordners | Die [Einstellungen des Ordners](#folder-settings). |
| der Stift eines Ordners | Benennt ihn um. |
| der Papierkorb eines Ordners | Löscht ihn, siehe [Einen Ordner löschen](#deleting-a-folder). |
| **In Ordner verschieben** (bei einem Buch) | Wählt den Ordner, in den das Buch gelegt wird. |
| der Stern eines Buches | Macht es zum [Favoriten](#favorites). |
| **Buch hinzufügen**, die Importe | Das neue Buch kommt in den **aktuellen Ordner**. Ein [Klon](managing-books.md#cloning-a-book) wird neben sein Original gelegt. |

<a id="folder-settings"></a>

## Ordnereinstellungen

Das Zahnrad eines Ordners öffnet seine Einstellungen (das Fenster **Organisieren** hat dieselbe Schaltfläche, Taste `i`):

![Die Einstellungen eines Ordners](../../images/folder-settings.png)

- **Name**, **Beschreibung** und **Tags**.
- **Sprache** sowie dieselben Felder wie im Tab [Prompts](prompts.md) eines Buches: Mastervorlage, Erzählperspektive, Zeitform, Stil und die Prompts.
- **Aufbewahrte Versionen je Abschnitt**: wie viele frühere Versionen eines Abschnitts der [Verlauf](version-history.md#how-many-versions-are-kept) für die Bücher im Ordner und in den darunterliegenden Ordnern aufbewahrt. Von allen Grenzwerten oberhalb eines Buches gilt der strengste.
- **Einstellungen der Erweiterung**, wenn eine geladene [Erweiterung](../extensions/index.md) Einstellungen hat, die Bücher erben, siehe [Einstellungen von Erweiterungen](prompts.md#settings-of-extensions).
- **Phrasen-Beobachtungsliste**: die Phrasen, auf die die Bücher im Ordner geprüft werden. Sie werden zu denen aus deinen Einstellungen und aus den übergeordneten Ordnern hinzugefügt, siehe [Auf Phrasen achten](annotations.md#watching-for-phrases).

Alles ist optional. Ein leeres Feld wird *geerbt* und sagt das auch: Der graue Text im Feld ist der Wert, den es erbt, und die Zeile darunter nennt die Herkunft. Klicke auf **Speichern**, um den Ordner zu speichern; Name und Beschreibung lassen sich jederzeit ändern, eine Änderung der Sprache oder einer Texteinstellung wird jedoch abgelehnt, solange ein Agent an einem Buch im Ordner oder darunter arbeitet: Die Meldung nennt das Buch, [pausiere oder beende zuerst seinen Lauf](../agents.md).

<a id="where-the-settings-of-a-book-come-from"></a>

### Woher die Einstellungen eines Buches kommen

Ein Buch verwendet für jede dieser Einstellungen die erste der folgenden Quellen, die nicht leer ist:

1. das **Buch** selbst (seine Tabs *Info* und *Prompts*),
2. der **Ordner**, in dem das Buch liegt,
3. der Ordner darüber und so weiter bis ganz nach oben,
4. deine **Benutzereinstellungen** (*Settings → Templates*, siehe [Konto und Einstellungen](../account.md)),
5. der **Eingebaute Standard**.

Ein leerer Text gilt als nicht gesetzt. Das wird erst nachgeschlagen, wenn es gebraucht wird (wenn ein Abschnitt generiert, eine Zusammenfassung erstellt, ein Abschnitt neu entworfen wird ...); beim Verschieben in einen Ordner wird nichts ins Buch kopiert: **Ein Buch in einen anderen Ordner zu verschieben ändert, wie es schreibt**, und die Änderung einer Ordnereinstellung ändert jedes darunterliegende Buch, das keine eigene Einstellung hat.

Der Tab [Prompts](prompts.md#inherited-settings) eines Buches zeigt das an: Unter jedem Feld steht, woher sein Wert stammt (*Geerbt vom Ordner „Sci-fi“*, *Aus deinen Einstellungen geerbt* oder *Eingebauter Standard*).

<a id="language"></a>

### Sprache

Das Feld **Sprache** eines Buches (der Tab [Info](managing-books.md#the-about-tab)) und eines Ordners kann leer bleiben, was *erben* bedeutet: Das Buch übernimmt die Sprache des nächsten darüberliegenden Ordners, der eine festlegt, sonst Englisch. Ein leeres Feld zeigt, um welche Sprache es sich handelt und woher sie kommt. Das Feld hat eine Schaltfläche zum Leeren; wer es leert, erbt wieder (früher wurde daraus Englisch). Alles, was die Sprache eines Buches anzeigt oder verwendet, nutzt die Sprache, die es zusammen mit seinen Ordnern hat: die Silbentrennung des Textes, der Export und die Tabelle [Mass Change Language](#mass-changes).

<a id="deleting-a-folder"></a>

## Einen Ordner löschen

Die Papierkorb-Schaltfläche eines Ordners fragt nach, was geschehen soll:

- **Ein leerer Ordner** wird nach einer Bestätigung gelöscht;
- **ein Ordner mit Büchern oder Ordnern darin** bietet **Den Inhalt in den übergeordneten Ordner verschieben** (die Voreinstellung) oder **Delete everything in it as well**. Die zweite Option fragt noch einmal nach, mit der Anzahl der Bücher und Ordner, und schickt die Bücher in den [Papierkorb](../trash.md), aus dem du sie zurückholen kannst. Ein gelöschter Ordner selbst wird im Papierkorb nicht aufgeführt.

Wenn ein Ordner darin denselben Namen hat wie ein Ordner im übergeordneten Ordner, wird das Hochschieben des Inhalts abgelehnt (Namen sind eindeutig): Benenne zuerst einen von beiden um. Ein Ordner mit einem Buch, an dem ein Agent arbeitet, kann nicht gelöscht oder verschoben werden, da sich die Einstellungen dieses Buches mitten im Lauf ändern würden.
<a id="organise"></a>

## Organisieren

**Organise** (im Menü **Manage** in der Kopfzeile der Liste) öffnet ein Fenster mit zwei Bereichen, die jeweils einen Ordner zeigen, um Bücher und Ordner von einem in den anderen zu verschieben und zu kopieren, ohne jeden einzeln zu öffnen. Es öffnet sich mit dem linken Bereich im Ordner, in dem du warst, und mit dem rechten Bereich in dem Ordner, den er zuletzt angezeigt hat.

![Das Fenster „Organisieren“](../../images/organise-dialog.png)

| Taste | |
|---|---|
| Links / Rechts / Tab | Wechselt in den anderen Bereich. |
| Hoch / Runter | Bewegt den Cursor. |
| Enter | Öffnet den Ordner unter dem Cursor. |
| Rücktaste | Geht eine Ebene nach oben. |
| Leertaste oder Einfg | Markiert den Eintrag unter dem Cursor; Shift + Hoch / Runter markiert beim Bewegen. |
| Klick auf ein Kontrollkästchen | Markiert den Eintrag oder hebt die Markierung auf; **Shift + Klick** markiert (oder löst) alle Einträge zwischen diesem und dem zuvor angeklickten Kästchen. |

Eine Reihe von Schaltflächen am unteren Rand wirkt auf das, was **markiert** ist (oder, wenn nichts markiert ist, auf das, was unter dem Cursor liegt), und zeigt ihre Taste in Klammern:

| Schaltfläche | Taste | |
|---|---|---|
| **Kopieren** | `c` | Kopiert in den Ordner des *anderen* Bereichs. |
| **Verschieben** | `m` | Verschiebt in den Ordner des anderen Bereichs. |
| **Neuer Ordner** | `n` | Legt einen Ordner im Ordner des aktiven Bereichs an. |
| **Umbenennen** | `Shift+r` | Benennt den Ordner oder das Buch unter dem Cursor um. |
| **Löschen** | `Delete` | Löscht ihn, wie in der Liste. |
| **Ordnereinstellungen** | `i` | Die [Einstellungen](#folder-settings) des Ordners unter dem Cursor. |
| **Modell/Protokoll für Massenänderungen**, **Sprache für Massenänderungen**, **Massenumbenennung**, **Bücher taggen** | `p`, `l`, `Shift+n`, `t` | Die [Massenänderungen](#mass-changes) für die markierten Bücher oder für die Bücher im Ordner des aktiven Bereichs (mit eigener Option *Unterordner einbeziehen*). Nach einer Massenumbenennung zeigen die Bereiche die neuen Namen. |
| **Erweiterte Suche** | `f` | Die [Suche](managing-books.md#advanced-search) im Ordner des aktiven Bereichs, auf Wunsch mit *Unterordner einbeziehen*. Ein Ergebnis hat die Schaltfläche **Im Ordner anzeigen**, die den Bereich dorthin bringt und das Buch markiert. |
| **Ordner in der Liste anzeigen** | `o` | Schließt das Fenster und öffnet den Ordner des aktiven Bereichs in der Bücherliste. |

Wenn du das Fenster schließt, wird die Bücherliste neu geladen, sodass alles, was du angelegt, verschoben, kopiert, umbenannt oder gelöscht hast, sofort sichtbar ist (wenn der Ordner, in dem die Liste war, nicht mehr existiert, springt sie auf die oberste Ebene).

Die Tasten sind Aktionen der [Tastenkürzel](../account.md#keyboard-shortcuts) in den *Einstellungen*: Ändere oder entferne sie dort (standardmäßig gibt es keine Funktionstasten, ein Mac und die Browser belegen sie selbst). Die Schaltflächen zeigen die Taste an, die du festgelegt hast.

<a id="copying"></a>

### Kopieren

Eine **Kopie** eines Buchs ist ein [Klon](managing-books.md#cloning-a-book); das Fenster fragt, ob nur der aktuelle Zweig übernommen werden soll. Die Kopie eines Ordners ist ein neuer Ordner mit den Einstellungen, der Beschreibung und den Tags des Originals sowie Kopien aller darin enthaltenen Bücher und Ordner. Ein Kopiervorgang kann lange dauern, deshalb läuft er hinter einem Fortschrittsbalken, der sich nicht abbrechen lässt. Schlägt er auf halbem Weg fehl, bleiben die zuvor angelegten Kopien erhalten, jede vollständig.

Ein **Verschieben** geschieht sofort und lässt sich rückgängig machen, indem du zurückverschiebst. Ein Ordner kann nicht in sich selbst oder in einen Ordner unterhalb von ihm verschoben werden.

<a id="when-a-name-is-taken"></a>

### Wenn ein Name schon vergeben ist

Wenn der Zielordner bereits einen Ordner mit demselben Namen enthält, fragt das Fenster, was mit diesem Ordner geschehen soll; mit **Auf alle anwenden** gilt die Wahl für alle weiteren:

| Auswahl | |
|---|---|
| **Umbenennen** | Der Ordner bekommt einen anderen Namen. |
| **Überspringen** | Er bleibt, wo er ist (und wird nicht kopiert). |
| **Zusammenführen** | Sein Inhalt wird in den vorhandenen Ordner übernommen; gleichnamige Ordner darin werden ihrerseits zusammengeführt. |

Bücher geraten nie in Konflikt: Ihre Namen dürfen sich wiederholen.

<a id="mass-changes"></a>

## Massenänderungen

Das Menü **Manage → Mass changes** der Liste (und die Schaltflächen von „Organisieren“) ändert viele Bücher auf einmal. **Modell/Protokoll für Massenänderungen** weist den Büchern ein Modell und/oder ein Protokoll zu, **Sprache für Massenänderungen** eine Sprache, **Massenumbenennung** fügt ihren Namen ein Präfix oder Postfix hinzu, ersetzt darin einen Text oder nummeriert sie, **Massenänderung: Nur in der erweiterten API** nimmt sie aus der Bücherliste der HTTP-API heraus oder führt sie wieder auf (nur im Menü), **Bücher taggen** und **Ordner taggen** fügen einen Tag hinzu oder entfernen ihn. Siehe [Bücher verwalten](managing-books.md#tagging-many-books-at-once). Aus der Liste heraus wirken sie auf die Bücher des aktuellen Ordners, mit eigener Option **Unterordner einbeziehen**.

<a id="favorites"></a>

## Favoriten

Der Stern in einer Bücherzeile macht ein Buch zum **Favoriten**. Solange du einen hast, zeigt die oberste Ebene den virtuellen Ordner **Favoriten** (mit einem Stern) mit den Lieblingsbüchern aus allen deinen Ordnern. Er ist nur eine Ansicht: Du kannst darin kein Buch und keinen Ordner anlegen, und wenn du den Stern entfernst, verschwindet das Buch daraus, nicht aber aus seinem Ordner. Favoriten werden in deinen Einstellungen gespeichert.

<a id="tagging-folders"></a>

## Ordner taggen

Ordner haben Tags wie Bücher. Mit **Manage → Mass changes → Ordner taggen** versiehst du viele Ordner auf einmal mit Tags. Die Tags eines Ordners ändern die Tags seiner Bücher nicht, und sie sind nicht Teil eines [Backups](backups.md).

<a id="folders-and-other-features"></a>

## Ordner und andere Funktionen

- **Backups.** Ein [Backup](backups.md#backups-and-folders) merkt sich die Ordner seines Buchs, und eine exportierte Datei kann die Einstellungen enthalten, die das Buch erbt.
- **Agenten.** Ein [Agent](../agents.md#agents-and-folders) schreibt mit den Einstellungen der Ordner seines Buchs.
- **Hilfeassistent.** Wenn du es erlaubst, kann der [Assistent](../administration/help-assistant.md#your-books) deine Bücher und Ordner nachschlagen.
- **Smartphone.** Das [Smartphone-Layout](../phone.md#books) zeigt dieselben Ordner als Karten und legt sie an, benennt sie um, richtet sie ein und löscht sie; „Organisieren“ und die Massenänderungen sind im Menü **⋮** der Kopfzeile.
- **Viewer.** Der [Viewer](publishing.md#folders-in-the-list) listet die Ordner ebenfalls auf und öffnet sich in dem, den du zuletzt verlassen hast.
