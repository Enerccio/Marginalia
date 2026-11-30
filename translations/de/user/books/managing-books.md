---
label: Bücher verwalten
order: 100
---

# Bücher verwalten
<a id="the-book-list"></a>

## Die Bücherliste

Der Tab **Books** listet Ihre Bücher auf. Bücher anderer Benutzer werden nicht angezeigt. Die Liste zeigt immer nur einen [Ordner](folders.md), wobei die Ordner des aktuellen Ordners über seinen Büchern stehen; auf der obersten Ebene, ohne angelegte Ordner, sind es einfach alle Ihre Bücher.

![Der Tab Books](../../images/books.png)

| Spalte | |
|---|---|
| **Name** | Der Name des Buches. |
| **Tags** | Die Tags des Buches. |
| **Created** | Wann das Buch angelegt wurde. |
| **Last Modified** | Wann das Buch zuletzt geändert wurde. |

Die Liste ist nach *Last Modified* sortiert, die neuesten zuerst. Klicken Sie auf eine Spaltenüberschrift, um nach dieser Spalte zu sortieren; sind mehrere Spalten zur Sortierung ausgewählt, wird die Liste der Reihe nach nach allen sortiert.

Die Zeile unter den Überschriften filtert die Liste:

- **Name** - Bücher, deren Name mit dem Text *beginnt*. Verwenden Sie `*` als Platzhalter: `*dragon` findet jedes Buch, das irgendwo im Namen „dragon“ enthält.
- **Tags** - Bücher, die *alle* ausgewählten Tags haben.

Die Schaltfläche zum Aktualisieren am Ende der Filterzeile lädt die Liste neu.

Jede Zeile hat Schaltflächen: Der Stern macht das Buch zu einem [Favoriten](folders.md#favorites), der Stift öffnet es, **Move to folder** legt es in einen [Ordner](folders.md), die Schaltfläche zum Klonen erstellt eine Kopie davon und die Papierkorb-Schaltfläche löscht es. In der Kopfzeile finden Sie **New folder**, das Menü **Manage** (**Organise**, das Fenster zum [Verschieben und Kopieren](folders.md#organise) von Büchern und Ordnern, **Tag books**, **Statistics** und das Untermenü **Mass changes**) sowie **Import**, das aus vorhandenen Dateien ein neues Buch macht (siehe [Ein Buch importieren](#importing-a-book)).

<a id="a-book-is-open-in-one-window"></a>

### Ein Buch ist in einem Fenster geöffnet

Ein Buch kann immer nur in einem Fenster geöffnet sein, auch über Ihre Browser-Tabs, andere Browser und Ihr Telefon hinweg. Wenn Sie ein Buch öffnen, das anderswo geöffnet ist, sagt Marginalia, seit wann, und bietet **Open here** an: Das Buch wird dann hier geöffnet, und sein Fenster an der anderen Stelle schließt sich mit einer Begründung (wird dort gerade ein Teil generiert, weist die Frage darauf hin, und **Open here** stoppt die Generierung; was bis dahin geschrieben wurde, bleibt erhalten). **Cancel** lässt es, wo es ist. Wenn Sie sich anmelden und Marginalia das zuletzt geöffnete Buch wieder öffnet, nimmt es das Buch keinem anderen Fenster weg: Es lässt das Buch geschlossen und sagt Ihnen, wo es ist. Ein Fenster in einem geschlossenen Tab oder auf einem ausgeschalteten Gerät behält das Buch nicht: **Open here** übernimmt es sofort.

<a id="advanced-search"></a>

### Erweiterte Suche

**Search** (in der Kopfzeile neben **Manage**; auf dem Telefon die Lupe in der Kopfzeile) öffnet ein Fenster, das Bücher nach mehr Kriterien findet, als die Filterzeile bietet. Füllen Sie aus, was Sie prüfen möchten, lassen Sie den Rest leer und drücken Sie **Search** (oder Enter in einem Textfeld):

| Feld | Findet Bücher ... |
| ----- | -------------- |
| **Name** | deren Name den Text enthält (`*` ist ein Platzhalter). |
| **Tags to include** | die die Tags haben: *All of the tags* oder *Any of the tags*, je nachdem, was Sie neben dem Feld wählen. |
| **Tags to exclude** | die die Tags nicht haben: Mit *Any of the tags* wird ein Buch ausgelassen, das mindestens eines davon hat, mit *All of the tags* nur ein Buch, das jedes einzelne davon hat. |
| **Created from / to**, **Modified from / to** | die in diesem Zeitraum angelegt oder zuletzt geändert wurden; der Tag eines *to*-Datums ist eingeschlossen. |
| **Number of parts from / to** | mit so vielen Teilen in allen ihren Zweigen (Teile im Papierkorb werden nicht mitgezählt). |
| **Text** | mit einem Teil, der jedes Wort des Textes enthält. Wörter, `"phrases"` und `*` funktionieren wie in [der Suche in der Geschichte](story-editor.md#searching-the-story). |
| **Include versions** | aus (Standard): Nur der aktuelle Text der Teile wird durchsucht; an: Ein Buch wird auch gefunden, wenn eine frühere Version eines seiner Teile die Wörter enthält, siehe [Versionsverlauf](version-history.md#searching-the-old-text). |
| **Search in all branches** | aus (Standard): Der Text wird nur in dem Zweig gesucht, in dem sich das Buch befindet (die Geschichte, wie Sie sie beim Öffnen des Buches sehen); an: in den Teilen aller Zweige. |

Ein Buch muss jede Prüfung bestehen, die Sie ausgefüllt haben. Die gefundenen Bücher werden darunter mit ihren Tags aufgelistet, die zuletzt geänderten zuerst; ein Klick auf eine Spaltenüberschrift sortiert sie. Die Ordner-Schaltfläche öffnet ein Buch (in seinem Fenster über der Suche, sodass Sie beim Schließen des Buches wieder bei den Ergebnissen sind). **Clear** leert die Felder.

![Die erweiterte Suche der Bücher](../../images/book-search-advanced.png)

<a id="cloning-a-book"></a>

### Ein Buch klonen

Die Schaltfläche zum Klonen fragt nach dem **Name** des neuen Buches (standardmäßig der Name des Originals mit *(Copy)*) und hat das Kontrollkästchen **Only current branch**, das standardmäßig angehakt ist. Das neue Buch ist ein eigenständiges Buch und erhält:

![Ein Buch klonen](../../images/book-clone.png)

- die Einstellungen des Buches (Beschreibung, Sprache, Prompts, Erzählperspektive, Zeitform, Stil, Backup-Einstellungen), die Daten, die Erweiterungen im Buch speichern, und die Tags;
- dasselbe **Model**, **Protocol** und **lorebook**. Das Lorebook wird *verknüpft*, nicht kopiert: Eine Änderung daran zeigt sich in beiden Büchern;
- die Geschichte mit einer eigenen Kopie der Teile, ihrer Zusammenfassungen und Bilder. Mit **Only current branch** werden nur die Teile vom Anfang bis zum Ende des [aktiven Zweigs](branches-and-story-tree.md) kopiert; ohne diese Option alle Zweige.

Der Klon beginnt einen eigenen [Versionsverlauf](version-history.md#backups-copies-and-the-trash) (eine Version pro Teil); der Verlauf des Originals wird nicht kopiert.

Der Klon ist nicht veröffentlicht, selbst wenn das Original es ist. Das Original wird nicht verändert. Der Klon wird in denselben [Ordner](folders.md) wie das Original gelegt.

<a id="tagging-many-books-at-once"></a>

### Viele Bücher auf einmal taggen

**Tag books** (im Menü **Manage** der Kopfzeile) öffnet ein Fenster, in dem Sie ein Tag an viele Bücher vergeben oder von ihnen entfernen können, ohne jedes einzeln zu öffnen. Wählen Sie das **Tag** (oder tippen Sie ein neues ein und drücken Sie Enter), und die Liste zeigt jedes Buch mit seinen Tags; die Bücher, die das gewählte Tag haben, stehen oben und zeigen es hervorgehoben. Jede Zeile hat eine Schaltfläche **+**, die das Tag diesem Buch zuweist, und eine Schaltfläche **-**, die es entfernt. Um dasselbe für mehrere Bücher zu tun, haken Sie deren Kontrollkästchen an (das Kästchen in der Kopfzeile hakt alle an) und verwenden Sie unten **Apply the tag to the checked** oder **Remove the tag from the checked**. Ein Buch, an dem ein Agent arbeitet, ist ausgegraut: Es ist gesperrt und kann daher weder angehakt noch geändert werden, bis der Lauf pausiert oder gestoppt wird. Dasselbe Fenster taggt [Lorebooks und ihre Einträge](../lorebooks/lorebooks.md#tagging-many-at-once).

![Bücher taggen](../../images/multi-tag-books.png)

<a id="changing-the-model-and-protocol-of-many-books"></a>

### Modell und Protokoll vieler Bücher ändern

Das Untermenü **Mass changes** des Menüs **Manage** hat den Eintrag **Mass Change Model/Protocol**. Er öffnet ein Fenster, in dem Sie ein **Model** und/oder ein **Protocol** für viele Bücher setzen, ohne jedes einzeln zu öffnen. Lassen Sie ein Feld leer (es zeigt *Do not replace*), bleibt dieser Teil der Bücher, wie er ist: Wählen Sie nur ein Modell, um die Modelle zu ändern und die Protokolle zu behalten. Die Tabelle listet die Bücher des aktuellen [Ordners](folders.md) nach Namen auf, mit dem Modell und Protokoll, die sie derzeit haben; **Include subfolders** fügt die Bücher darunter hinzu. Tippen Sie in den Filter unter **Name**, um die Liste einzugrenzen, haken Sie die zu ändernden Bücher an (das Kästchen in der Kopfzeile hakt alle angezeigten Bücher an) und drücken Sie **Replace and exit**. Bücher, die der Filter ausblendet, werden abgehakt, sodass nur das geändert wird, was Sie sehen. Ein Buch, an dem ein Agent arbeitet, ist ausgegraut: Es ist gesperrt und kann daher weder angehakt noch geändert werden, bis der Lauf pausiert oder gestoppt wird.

![Modell und Protokoll vieler Bücher ändern](../../images/mass-change-model-protocol.png)

Der Eintrag **Mass Change Language** desselben Menüs funktioniert genauso für die **Language** der Bücher: Wählen Sie die Sprache, filtern Sie die Bücher und haken Sie sie an, dann drücken Sie **Replace and exit**. Die Tabelle zeigt die Sprache, die jedes Buch derzeit hat, einschließlich dessen, was es von seinen Ordnern erbt (siehe [Sprache](folders.md#language)).

![Die Sprache vieler Bücher ändern](../../images/mass-change-language.png)

Der Eintrag **Mass Change Only in the Extended API** setzt das Kästchen [Nur in der erweiterten API](#the-about-tab) bei vielen Büchern: Haken Sie es an, um die Bücher aus der Bücherliste der [HTTP-API](../account.md#api-keys) herauszuhalten, haken Sie es ab, um sie wieder aufzulisten, dann filtern Sie die Bücher, haken Sie sie an und drücken Sie **Replace and exit**. Die Tabelle zeigt die Einstellung, die jedes Buch derzeit hat.

<a id="renaming-many-books"></a>

### Viele Bücher umbenennen

Der Eintrag **Mass Rename** benennt die angehakten Bücher auf einmal um. Wählen Sie, wie:

| Methode | Was sie bewirkt |
|---|---|
| **Add prefix** | Setzt den **Text to add** vor den Namen. |
| **Add postfix** | Setzt den **Text to add** hinter den Namen. |
| **Find and replace** | Ersetzt jedes Vorkommen von **Find** im Namen durch **Replace with** (ein leeres Feld entfernt es). Der Text wird so genommen, wie er ist, nicht als Muster; **Case sensitive** ist standardmäßig aus. |
| **Number the books** | Nummeriert die Bücher: Das **Name pattern** ist der neue Name, mit `{name}` für den aktuellen Namen und `{n}` für die Nummer, zum Beispiel `{name} {n}`, `{n}. {name}` oder `Chapter {n}`. Das erste angehakte Buch erhält **Start at**, jedes folgende um **Step** mehr, und **Digits** füllt die Nummer mit Nullen auf (`007`). |

![Die Bücher aller Ordner nummerieren](../../images/mass-rename.png)

Die Spalte **New name** zeigt schon während der Eingabe, was jedes angehakte Buch erhalten würde. Prüfen Sie sie also, bevor Sie **Rename** drücken. Eine Nummerierung zählt die angehakten Bücher in der Reihenfolge der Liste (nach Namen). Leerzeichen am Anfang und Ende des neuen Namens werden entfernt. Nichts wird umbenannt, und das Fenster bleibt offen, wenn ein Text fehlt, wenn das Muster kein `{n}` enthält, wenn sich kein Name ändern würde oder wenn ein Name am Ende leer wäre. Filtern, **Include subfolders** und gesperrte Bücher funktionieren wie bei den anderen Massenänderungen.

**Tag books** und der Eintrag **Tag folders** wirken auf dieselbe Weise auf die Bücher bzw. auf die Ordner des aktuellen Ordners.
## Creating a book

1. Klicken Sie auf **Add Book**.
2. Geben Sie den Namen ein und bestätigen Sie.

Das neue Buch wird in den [Ordner](folders.md) gelegt, den die Liste gerade anzeigt; das gilt auch für importierte Bücher. Es öffnet sich sofort. Es beginnt mit Ihrem **Default Model** und Ihrem **Default Protocol** aus dem Tab *Settings*
(siehe [Konto & Einstellungen](../account.md)), sofern Sie diese festgelegt haben; andernfalls wählen Sie beides vor dem Generieren im Tab *About*
aus.

<a id="importing-a-book"></a>

### Ein Buch importieren

**Import** in der Kopfzeile der Liste (auf dem Smartphone die Datei-Schaltfläche) öffnet ein einziges Fenster für alles, woraus ein neues Buch entstehen kann.
Wählen Sie unter **Source** die Quelle; der Text, die akzeptierten Dateien und die Optionen unter dem Namen richten sich danach:

| Quelle | Upload | Optionen |
|---|---|---|
| **Import from archive** | eine `.zip` mit `.md`-Dateien, ein Teil je Datei, siehe [In das Buch importieren](story-editor.md#importing-into-the-book) | keine |
| **Import from SillyTavern** | ein oder mehrere `.jsonl`-Chats, siehe [unten](#importing-from-sillytavern) | Nachrichten von Benutzer und Assistent zusammenführen |
| **Import from LM Studio** | eine oder mehrere Unterhaltungen, siehe [unten](#importing-from-lm-studio) | Nachrichten von Benutzer und Assistent zusammenführen |
| **Import from a document** | ein Manuskript in einer Datei (Word, LibreOffice, RTF, Markdown, reiner Text, EPUB), siehe [unten](#importing-a-finished-manuscript) | Wörter pro Teil, Überschriftenebene der Kapitel |
| **Import from an Obsidian vault** | die `.zip` eines Vaults, siehe [unten](#from-an-obsidian-vault-or-a-scrivener-project) | dieselben |
| **Import from a Scrivener project** | die `.zip` eines `.scriv`-Projekts, siehe [unten](#from-an-obsidian-vault-or-a-scrivener-project) | dieselben |

Laden Sie die Datei hoch, geben Sie dem Buch einen Namen (er wird aus der Datei, dem Titel eines Dokuments oder der Figur eines Chats übernommen; lassen Sie das Feld leer, heißt das Buch
*New book*) und klicken Sie auf **Import**. Ein Fortschrittsfenster mit **Stop** zeigt, wie die Teile gespeichert werden;
beim Anhalten bleibt erhalten, was bereits gespeichert wurde. Eine Datei, die die gewählte Quelle nicht lesen kann, wird mit einer Warnung abgelehnt, die anderen Uploads bleiben bestehen.

Dasselbe Fenster, aufgerufen über das Einstellungsmenü (⚙) eines Buches, fügt die Teile an einer von Ihnen gewählten Stelle in dieses Buch ein, siehe
[In das Buch importieren](story-editor.md#importing-into-the-book).

![Die Quellen des Importfensters](../../images/import-source.png)

![Eine ZIP-Datei mit Textdateien als neues Buch importieren](../../images/archive-upload.png)

<a id="importing-a-finished-manuscript"></a>

### Ein fertiges Manuskript importieren

Haben Sie bereits einen Entwurf, wählen Sie **Import from a document** und laden Sie die Datei hoch: eine `.docx` (Word), `.odt` (LibreOffice,
OpenOffice), `.rtf` (Rich Text, aus WordPad, TextEdit und jedem anderen Programm), `.md` (eine Markdown-Datei), `.txt` (reiner Text) oder `.epub` (ein E-Book). Der Text wird zu den Teilen eines neuen Buches und vollständig als von Ihnen geschrieben markiert (der Import zählt in der
[Statistik](statistics.md) nicht als Schreiben, und im Verlauf eines Teils steht *Import from a document*).

- **Kapitel.** Ein Absatz mit einer Formatvorlage *Überschrift* (in einer Markdown-Datei eine `#`-Überschrift) beginnt ein Kapitel, und jedes Kapitel beginnt mit seiner Überschrift (die erste
  Überschrift eines Teils ist sein Kapiteltitel, wie beim [Export](export.md)). **Chapters start at heading level** legt fest, welche Überschriften
  das sind: die gewählte Ebene und die darüberliegenden (anfangs ist die oberste Ebene gewählt, die im Dokument vorkommt); tiefere
  Überschriften bleiben als kleinere Überschriften im Text. Ein Dokument ohne Überschriften ist ein einziges Kapitel. Der *Titel* des Dokuments wird nicht
  als Text importiert, sondern gibt dem Buch seinen Namen (in einer Markdown-Datei ist das der `title:` eines Kopfbereichs am Anfang oder eine einzelne `#`-Überschrift vor
  `##`-Kapiteln). Eine reine Textdatei hat keine Überschriften. Deshalb beginnt eine eigene Zeile mit `Chapter 12`, `Part IV: The Return`,
  `Book two` oder `Prologue` (auch `Epilogue`, `Interlude`, `Preface`, `Foreword`, `Afterword`) ein Kapitel; die Wahl der Überschriftenebene
  ist dann nicht nötig.
- **Wörter pro Teil.** Der Text wird zwischen Absätzen in Teile von ungefähr so vielen Wörtern zerlegt (anfangs 1000), und zwar an der Absatzgrenze,
  die der Zahl am nächsten liegt. Ein Teil enthält nie das Ende eines Kapitels und den Anfang des nächsten, und ein Kapitel wird nicht
  unnötig zerschnitten: Was am Ende eines Kapitels übrig bliebe, bleibt beim vorherigen Teil, wenn es weniger als die Hälfte der Zahl ist.
  Ein Kapitel mit bis zum Anderthalbfachen der Zahl ist also ein einziger Teil. Ein Absatz, der länger als die Zahl ist, wird nicht zerschnitten.
- Eine Zeile unter dem Namen zeigt, wie viele Kapitel, Wörter und Teile beim Import entstehen; sie ändert sich, wenn Sie die Optionen ändern.
- **Absätze einer Textdatei.** Leerzeilen trennen die Absätze, und die Zeilen eines Absatzes werden zusammengefügt (an einer
  festen Spalte umbrochener Text wird zu einem Absatz); in einer Datei ohne Leerzeilen steht in jeder Zeile ein eigener Absatz. Eine Markdown-Datei bleibt so,
  wie sie geschrieben ist, und wird an Leerzeilen, Überschriften und Codeblöcken geteilt; auch Text in Windows-1252 statt UTF-8 wird gelesen.
- **Formatierung.** Kursiv und fett bleiben erhalten (als Markdown `*italic*`, `**bold**`); die übrige Formatierung (Schriftarten, Größen,
  Ausrichtung), Bilder, Kopf- und Fußzeilen, Fußnoten, Kommentare und gelöschter Text aus nachverfolgten Änderungen werden nicht importiert. Tabellen werden
  Zelle für Zelle gelesen.

![Ein Word-Dokument importieren, zerlegt in Teile von etwa 500 Wörtern](../../images/document-import.png)

Eine alte `.doc`-Datei muss zuerst als `.docx`, `.odt` oder `.rtf` gespeichert werden.

**Ein EPUB** wird Seite für Seite in seiner Lesereihenfolge gelesen. Die Überschriften der Seiten (`h1` bis `h6`) sind die Kapitel; eine Seite ohne
Überschrift, die im Inhaltsverzeichnis des E-Books benannt ist, erhält diesen Namen als Überschrift. Das Cover, das Inhaltsverzeichnis, Fußnoten und
die Lesungen von Ruby-Text werden ausgelassen, und der Titel des E-Books gibt dem Buch seinen Namen. Ein durch DRM geschütztes Buch kann nicht gelesen werden.

<a id="from-an-obsidian-vault-or-a-scrivener-project"></a>

#### Aus einem Obsidian-Vault oder einem Scrivener-Projekt

Beides sind Ordner. Packen Sie den Ordner also zuerst als ZIP-Datei (auf dem Mac mit **Komprimieren** im Finder; das `.scriv` von Scrivener ist ebenfalls ein Ordner) und laden Sie die `.zip` hoch. Die Optionen sind
dieselben wie bei einem Dokument.

- **Obsidian-Vault.** Jede Notiz (`.md`) ist ein Kapitel, benannt nach der Notiz (oder nach dem `title:` ihres Kopfbereichs), in der Reihenfolge der Pfade, wobei Zahlen
  als Zahlen gezählt werden (`Chapter 2` vor `Chapter 10`). Ein Ordner ist ein Abschnitt über seinen Notizen, und die Überschriften innerhalb einer Notiz liegen unterhalb
  der Überschrift der Notiz selbst. Links `[[Note|text]]` werden zu ihrem Text; Einbettungen (`[[file]]` mit einem `!` davor), Kommentare `%%...%%`, Block-IDs und die Markierung eines Callouts werden entfernt; eine
  Hervorhebung `==text==` wird zu normalem Text. Versteckte Ordner (`.obsidian`, `.trash`), Anhänge und Notizen ohne Text werden übersprungen. Enthält der
  Vault Notizen, die nicht zur Geschichte gehören, löschen Sie diese vor dem Packen.
- **Scrivener-Projekt.** Importiert wird das Manuskript (der Ordner *Draft* im Binder, Scrivener 2 und 3), nicht die Recherche, der Papierkorb oder die Dokumente,
  die nicht *included in compile* sind. Ein Ordner oder ein Dokument mit untergeordneten Dokumenten ist eine Überschrift (seine Tiefe im Binder ist die
  Ebene, sein Titel der Text); die Dokumente, die den gesamten Inhalt eines Ordners ausmachen, sind seine Szenen, eine nach der anderen mit einem Szenenwechsel
  dazwischen (ihre Titel werden nicht verwendet). Ein Dokument, das direkt im Manuskript oder in einem Ordner mit weiteren Ordnern liegt, ist ein Kapitel mit seinem Titel. Der
  Name des Projekts gibt dem Buch seinen Namen.

Unabhängig von der Quelle wird das neue Buch geöffnet, sobald der Import beendet ist (auch wenn Sie ihn angehalten haben), und das Fenster [**Import finished**](story-editor.md#after-an-import) bietet an,
die Zusammenfassungen der Teile schreiben und einen Agenten die Lore-Notizen anlegen zu lassen.

### Importing from SillyTavern

Um ein Rollenspiel oder eine Geschichte fortzusetzen, die Sie in [SillyTavern](https://github.com/SillyTavern/SillyTavern) begonnen haben, verwenden Sie
**Import → Import from SillyTavern**. Exportieren Sie in SillyTavern den Chat
(*Manage chat files*, oder nehmen Sie die `.jsonl`-Dateien aus `data/<user>/chats/<character>/`) und gehen Sie dann so vor:

1. Laden Sie **einen oder mehrere** `.jsonl`-Chats hoch. Eine Datei, die kein SillyTavern-Chat ist, wird abgelehnt, die anderen bleiben.
2. Geben Sie dem Buch einen Namen (er wird aus der Figur des ersten Chats übernommen).
3. Aktivieren Sie **Merge user and assistant messages into one part**, wenn Sie einen Teil pro Gesprächsrunde möchten: Die Nachricht des Benutzers
   (mehrere Nachrichten hintereinander werden mit einer Leerzeile verbunden) wird zu den *instructions* des Teils und die darauf folgende Antwort
   zu seinem Text. Ohne diese Option ist jede Nachricht ein eigener Teil mit der Nachricht als Text, sodass sich das Buch wie
   der Chat liest.
4. Klicken Sie auf **Import**. Ein Fortschrittsfenster mit **Stop** zeigt, wie die Teile gespeichert werden; beim Anhalten bleibt erhalten, was bereits gespeichert wurde.

![Einen SillyTavern-Chat importieren](../../images/sillytavern-import.png)

SillyTavern kopiert den Chat, wenn Sie einen *branch* oder einen *checkpoint* erstellen, sodass die Chats einer Geschichte denselben
Anfang haben. Laden Sie sie zusammen hoch, dann findet Marginalia die gemeinsamen Nachrichten und speichert sie nur einmal: Die Chats werden zu den
Zweigen eines Baums, durch den Sie in der [Baumansicht](story-editor.md) navigieren können. Die *swipes* (alternative Antworten) einer Nachricht werden zu Geschwisterteilen, und das Buch öffnet sich am Ende des zuletzt geschriebenen Chats (nach dem Datum seiner
letzten Nachricht). Chats, die nicht mit derselben Nachricht beginnen, werden zu getrennten ersten Teilen. Versteckte (System-)Nachrichten werden
übersprungen, ebenso leere swipes. Das Reasoning und der Modellname einer Antwort werden beim Teil gespeichert.

### Importing from LM Studio

Um eine Unterhaltung fortzusetzen, die Sie in [LM Studio](https://lmstudio.ai) geführt haben, verwenden Sie **Import → Import from LM Studio**.
LM Studio speichert jede Unterhaltung in einer Datei `<number>.conversation.json` im Ordner `.lmstudio/conversations` Ihres Benutzerordners (unter Windows
`%USERPROFILE%\.lmstudio\conversations`). Es funktioniert wie [der Import aus SillyTavern](#importing-from-sillytavern):

1. Laden Sie **eine oder mehrere** Unterhaltungen hoch. Eine Datei, die keine Unterhaltung aus LM Studio ist, wird abgelehnt, die anderen bleiben.
2. Geben Sie dem Buch einen Namen (er wird mit dem Namen der Unterhaltung ausgefüllt oder mit dem Dateinamen, wenn sie keinen hat).
3. Aktivieren Sie **Merge user and assistant messages into one part** für einen Teil pro Gesprächsrunde (Ihre Nachricht bildet die *instructions* des Teils), oder lassen Sie
   die Option deaktiviert, damit jede Nachricht ein eigener Teil wird.
4. Klicken Sie auf **Import**.

![Das Fenster für den Import aus LM Studio mit einer hochgeladenen Unterhaltung](../../images/lmstudio-import.png)

Die Versionen einer Nachricht, die LM Studio aufbewahrt (neu generierte Antworten, von Ihnen bearbeiteter Text), werden zu Geschwisterteilen, und das Buch öffnet sich bei der Version, die
angezeigt wurde; Unterhaltungen mit gemeinsamem Anfang werden zu einem Baum zusammengeführt. Die Denkschritte eines Reasoning-Modells werden
als Reasoning des Teils zusammen mit dem Modellnamen gespeichert. Der System-Prompt der Unterhaltung, Tool-Aufrufe und angehängte Dateien werden nicht
importiert.

Um ein Buch aus einer Sicherungsdatei zu erstellen, verwenden Sie **Import Backup as New Book** im Tab *Settings*, siehe
[Buchsicherungen](backups.md#importing-a-backup-as-a-new-book).
<a id="the-about-tab"></a>

## Der Tab About

![Der Tab About eines Buchs](../../images/book-about.png)

| Feld | |
|---|---|
| **Name** | Der Name des Buchs. |
| **Tags** | Tags zum Sortieren deiner Bücher und zur Aktivierung von [Lorebooks](../lorebooks/entries.md). Tippe, um einen vorhandenen Tag auszuwählen oder einen neuen anzulegen. |
| **Description** | Worum es in dem Buch geht. Steht den Prompt-Vorlagen als Buchbeschreibung zur Verfügung. |
| **Language** | Die Sprache, in der das Buch geschrieben ist. Sie wird für die automatische Silbentrennung des Texts im Lesestil „Buch“ und im [Viewer](publishing.md) verwendet; was das Modell schreibt, ändert sie nicht. Leer bedeutet *übernehmen*: die Sprache des nächstgelegenen [Ordners](folders.md#language) oberhalb des Buchs, der eine festlegt, sonst Englisch; das Feld zeigt dann an, welche Sprache gilt und woher sie stammt. |
| **Model** | Der [Inferenzanbieter](../inference-providers.md), der dieses Buch schreibt. |
| **Protocols** | Das [Protokoll](../protocols.md) mit den Einstellungen für die Generierung. |
| **Versions kept per part** | Wie viele frühere Versionen des Texts eines Teils der [Verlauf](version-history.md) aufbewahrt. Leer bedeutet *übernehmen*: Die graue Zahl im Feld ist die geltende Grenze, und die Zeile darunter sagt, welcher Ordner, deine Einstellungen oder der Administrator sie festlegt. **0** bewahrt keinen Verlauf auf. |
| **Published** | Erlaubt anderen Benutzern, das Buch zu lesen, siehe [Veröffentlichen & Viewer](publishing.md). Sobald das Häkchen gesetzt ist, wird der Leselink des Buchs (`<address of Marginalia>/view/<book ID>`) unter dem Kontrollkästchen angezeigt; kopiere ihn und schicke ihn an die Leser. |
| **Show the images to readers** | Standardmäßig angehakt. Leser eines veröffentlichten Buchs sehen die Bilder seiner Teile; entferne das Häkchen, um ihnen nur den Text zu zeigen. Deine eigenen Bilder siehst du immer. |
| **Only in the extended API** | Standardmäßig nicht angehakt. Programme, die die [HTTP-API](../account.md#api-keys) verwenden, sehen das Buch in ihrer Bücherliste nur, wenn sie alle Bücher abfragen; über seine uuid können sie trotzdem damit arbeiten. Gedacht für Bücher, die ein Skript nicht von sich aus aufgreifen soll, etwa Entwürfe oder archivierte Bücher. |

Änderungen werden schon beim Tippen gespeichert.

Darunter stehen Zählwerte, die nur angezeigt werden:

| | |
|---|---|
| **Total Word Count**, **Total Token Count** | Alle Teile des Buchs, in allen Zweigen. |
| **Active Branch Word Count**, **Active Branch Token Count** | Nur die Teile des [aktiven Zweigs](branches-and-story-tree.md). |
| **Authorship of the branch** | Drücke **Calculate**: wie viel Prozent der Wörter des aktiven Zweigs du geschrieben hast und wie viel ein Modell generiert hat, dazu die Anzahl der Wörter. Ermittelt wird das aus dem [Versionsverlauf](version-history.md) jedes Teils, daher dauert es bei einem langen Buch eine Weile; ein Teil, dessen Verlauf abgeschaltet ist, wird mit dem Text verglichen, den das Modell zuerst generiert hat. Siehe [Generierten Text hervorheben](story-editor.md#highlighting-generated-text). |

Ein Buch braucht ein Modell und ein Protokoll, um zu generieren. Ohne sie bricht die Generierung mit *Book is missing model.* oder
*Book is missing protocol.* ab.

<a id="deleting-a-book"></a>

## Ein Buch löschen

Klicke in der Bücherliste auf die Papierkorb-Schaltfläche und bestätige. Das Buch verschwindet aus deiner Liste.

Ein Buch wird nicht gelöscht, solange etwas daran arbeitet: ein Teil, der gerade generiert wird, ein Stapel von Zusammenfassungen, eine Übersetzung, ein Fenster für Überarbeitung oder
Anmerkungen oder das in einem anderen Fenster geöffnete Buch. Marginalia sagt dann, was im Weg steht (*This is in use: ...*); warte, bis es fertig ist, oder
stoppe es, und lösche erneut. Dasselbe gilt für das Wiederherstellen eines [Backups](backups.md) in das Buch, während ein anderes Fenster oder ein Lauf daran arbeitet.

Gelöschte Bücher werden nicht sofort aus der Datenbank entfernt. Bis ein Administrator sie mit all ihren Teilen
über [Cleanup](../administration/cleanup.md) entfernt, kannst du das Buch über den Tab [Trash](../trash.md) zurückholen. Bis dahin sind die Daten auch noch in den
[Datenbank-Backups](../administration/database-backups.md) enthalten. Die eigenen [Backups](backups.md) des Buchs sind Dateien und bleiben,
wo sie sind.
