---
label: Bücher verwalten
order: 100
---

# Bücher verwalten
<a id="the-book-list"></a>

## Die Bücherliste

Der Tab **Bücher** listet deine Bücher auf. Bücher anderer Benutzer werden nicht angezeigt. Die Liste zeigt jeweils einen [Ordner](folders.md) auf einmal, die
Ordner des aktuellen Ordners stehen über seinen Büchern; auf der obersten Ebene, wenn noch keine Ordner angelegt sind, sind es einfach alle deine Bücher.

![Der Tab Bücher](../../images/books.png)

| Spalte | |
|---|---|
| **Name** | Der Name des Buches. |
| **Tags** | Die Tags des Buches. |
| **Erstellt** | Wann das Buch erstellt wurde. |
| **Zuletzt geändert** | Wann das Buch zuletzt geändert wurde. |

Die Liste ist nach *Zuletzt geändert* sortiert, das neueste zuerst. Klicke auf eine Spaltenüberschrift, um danach zu sortieren; sind mehrere Spalten sortiert, wird die Liste nach allen davon der Reihe nach sortiert.

Die Zeile unter den Überschriften filtert die Liste:

- **Name** - Bücher, deren Name mit dem Text *beginnt*. Verwende `*` als Platzhalter: `*dragon` findet jedes Buch, in dessen Namen irgendwo
  „dragon" vorkommt.
- **Tags** - Bücher, die *alle* gewählten Tags haben.

Die Aktualisieren-Schaltfläche am Ende der Filterzeile lädt die Liste neu.

Jede Zeile hat Schaltflächen: Der Stern macht das Buch zum [Favoriten](folders.md#favorites), der Stift öffnet es, **In Ordner verschieben** legt es
in einen [Ordner](folders.md), die Klon-Schaltfläche erstellt eine Kopie und die Papierkorb-Schaltfläche löscht es. In der Kopfzeile findest du **Neuer Ordner**,
das Menü **Verwalten** (**Organisieren**, das Fenster zum [Verschieben und Kopieren](folders.md#organise) von Büchern und Ordnern, **Bücher taggen**,
**Statistik** und das Untermenü **Massenänderungen**) und **Importieren**, womit du aus vorhandenen Dateien ein neues Buch erstellst (siehe [Ein Buch importieren](#importing-a-book)).

<a id="a-book-is-open-in-one-window"></a>

### Ein Buch ist in einem Fenster geöffnet

Ein Buch kann immer nur in einem Fenster geöffnet sein, auch über Browser-Tabs, andere Browser und dein Smartphone hinweg. Wenn du ein Buch öffnest, das
anderswo geöffnet ist, sagt Marginalia, seit wann, und fragt nach **Hier öffnen**: Das Buch öffnet sich dann hier, und sein Fenster am anderen Ort
wird geschlossen, mit einer Begründung (wird dort gerade ein Abschnitt generiert, weist die Frage darauf hin, und **Hier öffnen** beendet die Generierung; was bis dahin
geschrieben wurde, bleibt erhalten). **Abbrechen** lässt es, wo es ist. Wenn du dich anmeldest und Marginalia das Buch öffnet, das du zuletzt geöffnet hattest, nimmt es das
Buch nicht aus einem anderen Fenster: Es lässt es geschlossen und sagt dir, wo es ist. Ein Fenster in einem geschlossenen Tab oder auf einem Gerät, das ausgegangen ist,
hält das Buch nicht fest: **Hier öffnen** übernimmt es sofort.

<a id="advanced-search"></a>

### Erweiterte Suche

**Suchen** (in der Kopfzeile neben **Verwalten**; auf dem Smartphone die Lupe in der Kopfzeile) öffnet ein Fenster, das Bücher nach mehr Kriterien findet, als die Filterzeile es kann. Fülle aus, was du prüfen willst, lass den Rest leer und drücke **Suchen** (oder Enter in einem Textfeld):

| Feld | Findet Bücher... |
| ----- | -------------- |
| **Name** | deren Name den Text enthält (`*` ist ein Platzhalter). |
| **Einzuschließende Tags** | die die Tags haben: *Alle Tags* oder *Beliebiger Tag*, wie du es neben dem Feld wählst. |
| **Auszuschließende Tags** | die die Tags nicht haben: Bei *Beliebiger Tag* wird ein Buch mit mindestens einem davon ausgeschlossen, bei *Alle Tags* nur ein Buch, das jeden davon hat. |
| **Created from / to**, **Modified from / to** | die im Zeitraum erstellt oder zuletzt geändert wurden; der Tag eines *bis*-Datums ist eingeschlossen. |
| **Number of parts from / to** | mit so vielen Abschnitten in allen Zweigen (Abschnitte im Papierkorb werden nicht gezählt). |
| **Text** | mit einem Abschnitt, der jedes Wort des Textes enthält. Wörter, `"phrases"` und `*` funktionieren wie in [der Suche der Geschichte](story-editor.md#searching-the-story). |
| **Versionen einbeziehen** | aus (Standard): Es wird nur der aktuelle Text der Abschnitte durchsucht; ein: Ein Buch wird auch gefunden, wenn eine frühere Version eines seiner Abschnitte die Wörter enthält, siehe [Versionsverlauf](version-history.md#searching-the-old-text). |
| **In allen Zweigen suchen** | aus (Standard): Der Text wird nur in dem Zweig durchsucht, in dem das Buch steht (die Geschichte, wie du sie beim Öffnen des Buches siehst); ein: in den Abschnitten aller Zweige. |

Ein Buch muss jede ausgefüllte Prüfung bestehen. Die gefundenen Bücher werden darunter mit ihren Tags aufgelistet, das zuletzt geänderte zuerst;
ein Klick auf eine Spaltenüberschrift sortiert sie. Die Ordner-Schaltfläche öffnet ein Buch (in einem Fenster über der Suche, sodass du beim Schließen des
Buches zu den Ergebnissen zurückkehrst). **Leeren** leert die Felder.

![Die erweiterte Suche der Bücher](../../images/book-search-advanced.png)

<a id="cloning-a-book"></a>

### Ein Buch klonen

Die Klon-Schaltfläche fragt nach dem **Name** des neuen Buches (standardmäßig der Name des Originals mit *(Copy)*) und hat das
Kontrollkästchen **Nur aktueller Zweig**, standardmäßig angehakt. Das neue Buch ist ein eigenständiges Buch, das Folgendes erhält:

![Ein Buch klonen](../../images/book-clone.png)

- die Einstellungen des Buches (Beschreibung, Sprache, Prompts, Erzählperspektive, Zeitform, Stil, Backup-Einstellungen), die Daten,
  die Erweiterungen im Buch ablegen, und die Tags;
- dasselbe **Modell**, dasselbe **Protokoll** und dasselbe **Lorebook**. Das Lorebook wird *verknüpft*, nicht kopiert: Eine Änderung daran zeigt sich in beiden
  Büchern;
- die Geschichte mit einer eigenen Kopie der Abschnitte, ihrer Zusammenfassungen und Bilder. Mit **Nur aktueller Zweig** werden nur die Abschnitte vom
  Anfang bis zum Ende des [aktiven Zweigs](branches-and-story-tree.md) kopiert; ohne diese Option werden alle Zweige kopiert.

Der Klon beginnt einen eigenen [Versionsverlauf](version-history.md#backups-copies-and-the-trash) (eine Version pro Abschnitt); der Verlauf des Originals wird nicht kopiert.

Der Klon ist nicht veröffentlicht, auch wenn das Original es ist. Das Original wird nicht verändert. Der Klon wird in denselben
[Ordner](folders.md) wie das Original gelegt.

<a id="tagging-many-books-at-once"></a>

### Viele Bücher auf einmal taggen

**Bücher taggen** (im Menü **Verwalten** der Kopfzeile) öffnet ein Fenster, das einen Tag auf viele Bücher setzt oder von ihnen entfernt, ohne
jedes zu öffnen. Wähle den **Tag** (oder tippe einen neuen und drücke Enter), und die Liste zeigt jedes Buch mit seinen Tags; die Bücher, die
den gewählten Tag haben, stehen zuerst und zeigen ihn hervorgehoben. Jede Zeile hat eine **+**-Schaltfläche, die den Tag auf dieses Buch anwendet, und eine
**-**-Schaltfläche, die ihn entfernt. Um dasselbe für mehrere Bücher zu tun, hake ihre Kontrollkästchen an (das Kästchen in der Kopfzeile markiert alle)
und verwende unten **Den Tag auf die Markierten anwenden** oder **Den Tag von den Markierten entfernen**. Ein Buch, an dem ein Agent arbeitet, ist
ausgegraut: Es ist gesperrt und kann nicht angehakt oder geändert werden, bis der Lauf pausiert oder beendet wird. Dasselbe Fenster taggt
[Lorebooks und ihre Einträge](../lorebooks/lorebooks.md#tagging-many-at-once).

![Bücher taggen](../../images/multi-tag-books.png)

<a id="changing-the-model-and-protocol-of-many-books"></a>

### Modell und Protokoll vieler Bücher ändern

Das Untermenü **Massenänderungen** im Menü **Verwalten** enthält den Eintrag **Modell/Protokoll für Massenänderungen**. Er öffnet ein Fenster, das ein
**Modell** und/oder ein **Protokoll** auf viele Bücher setzt, ohne jedes zu öffnen. Lass ein Feld leer (es zeigt *Nicht ersetzen*), und dieser
Teil der Bücher bleibt, wie er ist: Wähle nur ein Modell, um die Modelle zu ändern und die Protokolle beizubehalten. Die Tabelle listet die Bücher des
aktuellen [Ordners](folders.md) nach Namen mit dem Modell und dem Protokoll auf, die sie jetzt haben; **Unterordner einbeziehen** fügt die Bücher
darunter hinzu. Tippe in den Filter unter **Name**, um die Liste einzugrenzen, hake die
Bücher an, die geändert werden sollen (das Kästchen in der Kopfzeile markiert alle angezeigten Bücher), und drücke **Ersetzen und beenden**. Bücher, die der
Filter ausblendet, sind nicht angehakt, sodass nur geändert wird, was du siehst. Ein Buch, an dem ein Agent arbeitet, ist ausgegraut: Es ist gesperrt und kann
nicht angehakt oder geändert werden, bis der Lauf pausiert oder beendet wird.

![Modell und Protokoll vieler Bücher ändern](../../images/mass-change-model-protocol.png)

Der Eintrag **Sprache für Massenänderungen** desselben Menüs funktioniert genauso für die **Sprache** der Bücher: Wähle die Sprache,
filtere und hake die Bücher an, drücke **Ersetzen und beenden**. Die Tabelle zeigt die Sprache, die jedes Buch jetzt hat, mit dem, was es
von seinen Ordnern erbt (siehe [Sprache](folders.md#language)).

![Die Sprache vieler Bücher ändern](../../images/mass-change-language.png)

Der Eintrag **Massenänderung: Nur in der erweiterten API** setzt das Kontrollkästchen [Only in the extended API](#the-about-tab) bei vielen Büchern: Hake es an,
um die Bücher aus der Bücherliste der [HTTP-API](../account.md#api-keys) herauszuhalten, hebe den Haken auf, um sie wieder aufzulisten, filtere dann und
hake die Bücher an und drücke **Ersetzen und beenden**. Die Tabelle zeigt die Einstellung, die jedes Buch jetzt hat.

<a id="renaming-many-books"></a>

### Viele Bücher umbenennen

Der Eintrag **Massenumbenennung** benennt die angehakten Bücher auf einmal um. Wähle, wie:

| Möglichkeit | Was sie bewirkt |
|---|---|
| **Präfix hinzufügen** | Setzt den **Hinzuzufügender Text** vor den Namen. |
| **Postfix hinzufügen** | Setzt den **Hinzuzufügender Text** hinter den Namen. |
| **Suchen und ersetzen** | Ersetzt jedes Vorkommen von **Suchen** im Namen durch **Ersetzen durch** (leer entfernt es). Der Text wird so genommen, wie er ist, nicht als Muster; **Groß-/Kleinschreibung beachten** ist standardmäßig aus. |
| **Bücher nummerieren** | Gibt den Büchern Nummern: Das **Namensmuster** ist der neue Name, mit `{name}` für den aktuellen Namen und `{n}` für die Nummer, zum Beispiel `{name} {n}`, `{n}. {name}` oder `Chapter {n}`. Das erste angehakte Buch erhält **Beginnen bei**, jedes weitere um die **Schrittweite** mehr, und **Stellen** füllt die Nummer mit Nullen auf (`007`). |

![Die Bücher aller Ordner nummerieren](../../images/mass-rename.png)

Die Spalte **Neuer Name** zeigt, was jedes angehakte Buch bekäme, während du tippst; prüfe es also, bevor du **Umbenennen** drückst. Eine
Nummerierung zählt die angehakten Bücher in der Reihenfolge der Liste (nach Name). Leerzeichen am Anfang und am Ende des neuen Namens werden
entfernt. Nichts wird umbenannt, und das Fenster bleibt offen, wenn ein Text fehlt, wenn das Muster kein `{n}` hat, wenn sich kein Name
ändern würde oder wenn ein Name leer würde. Filtern, **Unterordner einbeziehen** und gesperrte Bücher funktionieren wie bei den anderen Massenänderungen.

**Bücher taggen** und der Eintrag **Ordner taggen** arbeiten auf die gleiche Weise mit den Büchern bzw. den Ordnern des aktuellen Ordners.
<a id="creating-a-book"></a>

## Ein Buch erstellen

1. Klicke auf **Buch hinzufügen**.
2. Gib den Namen ein und bestätige.

Das neue Buch wird in den [Ordner](folders.md) gelegt, den die Liste gerade anzeigt; das gilt auch für Bücher, die du importierst. Es wird sofort geöffnet. Es startet mit deinem **Standardmodell** und deinem **Standardprotokoll** aus dem Tab *Einstellungen* (siehe [Konto und Einstellungen](../account.md)), sofern du sie festgelegt hast; andernfalls wähle sie im Tab *Info* aus, bevor du generierst.

<a id="importing-a-book"></a>

### Ein Buch importieren

**Importieren** in der Kopfzeile der Liste (auf dem Smartphone die Datei-Schaltfläche) öffnet ein Fenster für alles, woraus ein neues Buch entstehen kann.
Wähle die **Quelle**; der Text, die akzeptierten Dateien und die Optionen unter dem Namen richten sich danach:

| Quelle | Upload | Optionen |
|---|---|---|
| **Aus Archiv importieren** | ein `.zip` mit `.md`-Dateien, ein Abschnitt pro Datei, siehe [In das Buch importieren](story-editor.md#importing-into-the-book) | keine |
| **Aus SillyTavern importieren** | ein oder mehrere `.jsonl`-Chats, siehe [unten](#importing-from-sillytavern) | Benutzer- und Assistentennachrichten zusammenführen |
| **Aus LM Studio importieren** | eine oder mehrere Unterhaltungen, siehe [unten](#importing-from-lm-studio) | Benutzer- und Assistentennachrichten zusammenführen |
| **Aus einem Dokument importieren** | ein Manuskript in einer Datei (Word, LibreOffice, RTF, Markdown, reiner Text, EPUB), siehe [unten](#importing-a-finished-manuscript) | Wörter pro Abschnitt, Überschriftenebene der Kapitel |
| **Aus einem Obsidian-Vault importieren** | das `.zip` eines Vaults, siehe [unten](#from-an-obsidian-vault-or-a-scrivener-project) | dieselben |
| **Aus einem Scrivener-Projekt importieren** | das `.zip` eines `.scriv`-Projekts, siehe [unten](#from-an-obsidian-vault-or-a-scrivener-project) | dieselben |

Lade die Datei hoch, gib dem Buch einen Namen (er wird aus der Datei, dem Titel eines Dokuments oder der Figur eines Chats übernommen; lässt du ihn leer, heißt das Buch *New book*) und klicke auf **Importieren**. Ein Fortschrittsfenster mit **Stopp** zeigt, welche Abschnitte gerade gespeichert werden; wenn du stoppst, bleibt das bereits Gespeicherte erhalten. Eine Datei, die die Quelle nicht lesen kann, wird mit einer Warnung abgelehnt, die anderen Uploads bleiben bestehen.

Dasselbe Fenster fügt über das Einstellungsmenü (⚙) eines Buches die Abschnitte an einer von dir gewählten Stelle zu diesem Buch hinzu, siehe [In das Buch importieren](story-editor.md#importing-into-the-book).

![Die Quellen des Importfensters](../../images/import-source.png)

![Ein Zip mit Textdateien als neues Buch importieren](../../images/archive-upload.png)

<a id="importing-a-finished-manuscript"></a>

### Ein fertiges Manuskript importieren

Für einen bereits vorhandenen Entwurf wähle **Aus einem Dokument importieren** und lade die Datei hoch: `.docx` (Word), `.odt` (LibreOffice, OpenOffice), `.rtf` (Rich Text, aus WordPad, TextEdit und jedem anderen Programm), `.md` (eine Markdown-Datei), `.txt` (reiner Text) oder `.epub` (ein E-Book). Der Text wird zu den Abschnitten eines neuen Buches, alle als von dir geschrieben markiert (der Import zählt in der [Statistik](statistics.md) nicht als Schreiben, und der Verlauf eines Abschnitts lautet *Aus einem Dokument importieren*).

- **Kapitel.** Ein Absatz im Stil *Überschrift* (in einer Markdown-Datei eine `#`-Überschrift) beginnt ein Kapitel, und jedes Kapitel beginnt mit seiner Überschrift (die erste Überschrift eines Abschnitts ist sein Kapiteltitel, wie beim [Export](export.md)). **Kapitel beginnen bei Überschriftenebene** legt fest, welche Überschriften das sind: die gewählte Ebene und die darüberliegenden (zunächst ist die flachste Ebene des Dokuments gewählt); tiefere Überschriften bleiben als kleinere Überschriften im Text. Ein Dokument ohne Überschriften ist ein einziges Kapitel. Der *Titel* des Dokuments wird nicht als Text importiert, sondern benennt das Buch (in einer Markdown-Datei der `title:` eines Headers am Anfang oder eine einzelne `#`-Überschrift vor den `##`-Kapiteln). Eine reine Textdatei hat keine Überschriften, daher beginnt eine eigene Zeile mit `Chapter 12`, `Part IV: The Return`, `Book two` oder `Prologue` (auch `Epilogue`, `Interlude`, `Preface`, `Foreword`, `Afterword`) ein Kapitel; die Wahl der Überschriftenebene entfällt dann.
- **Wörter pro Abschnitt.** Der Text wird zwischen Absätzen in Abschnitte von etwa dieser Wortzahl geschnitten (zunächst 1000), und zwar an der Absatzgrenze, die der Zahl am nächsten liegt. Ein Abschnitt enthält nie das Ende eines Kapitels und den Anfang des nächsten, und ein Kapitel wird nicht ohne Grund zerteilt: Was am Ende eines Kapitels übrig bliebe, wenn es weniger als die Hälfte der Zahl ist, bleibt beim vorherigen Abschnitt, sodass ein Kapitel von bis zu anderthalbfacher Länge der Zahl ein einziger Abschnitt ist. Ein Absatz, der länger ist als die Zahl, wird nicht zerteilt.
- Eine Zeile unter dem Namen zeigt, wie viele Kapitel, Wörter und Abschnitte der Import ergibt; sie ändert sich, wenn du die Optionen änderst.
- **Absätze einer Textdatei.** Leerzeilen trennen die Absätze, und die Zeilen eines Absatzes werden verbunden (an einer Spalte umbrochener Text wird zu einem Absatz); eine Datei ohne Leerzeilen hat in jeder Zeile einen Absatz. Eine Markdown-Datei bleibt so erhalten, wie sie geschrieben ist, und wird an Leerzeilen, Überschriften und Codeblöcken geschnitten; auch Text in Windows-1252 statt UTF-8 wird gelesen.
- **Formatierung.** Kursiv und Fett bleiben erhalten (als Markdown `*italic*`, `**bold**`); die übrige Formatierung (Schriftarten, Größen, Ausrichtung), Bilder, Kopf- und Fußzeilen, Fußnoten, Kommentare und gelöschter Text nachverfolgter Änderungen werden nicht importiert. Tabellen werden Zelle für Zelle gelesen.

![Ein Word-Dokument importieren, in Abschnitte von etwa 500 Wörtern geschnitten](../../images/document-import.png)

Eine alte `.doc`-Datei muss zuerst als `.docx`, `.odt` oder `.rtf` gespeichert werden.

**Ein EPUB** wird Seite für Seite in seiner Lesereihenfolge gelesen. Die Überschriften der Seiten (`h1` bis `h6`) sind die Kapitel; eine Seite ohne Überschrift, die das Inhaltsverzeichnis des E-Books nennt, erhält diesen Namen als Überschrift. Das Cover, das Inhaltsverzeichnis, Fußnoten und die Lesungen von Ruby-Text werden weggelassen, und der Titel des E-Books benennt das Buch. Ein durch DRM geschütztes Buch kann nicht gelesen werden.

<a id="from-an-obsidian-vault-or-a-scrivener-project"></a>

#### Aus einem Obsidian-Vault oder einem Scrivener-Projekt

Beides sind Ordner, also packe den Ordner zuerst in ein Zip (auf dem Mac **Komprimieren** im Finder; auch das `.scriv` von Scrivener ist ein Ordner) und lade das `.zip` hoch. Die Optionen sind dieselben wie bei einem Dokument.

- **Obsidian-Vault.** Jede Notiz (`.md`) ist ein Kapitel, benannt nach der Notiz (oder dem `title:` ihres Headers), in der Reihenfolge der Pfade, wobei Zahlen als Zahlen gezählt werden (`Chapter 2` vor `Chapter 10`). Ein Ordner ist ein Abschnitt über seinen Notizen, und die Überschriften innerhalb einer Notiz liegen unterhalb der eigenen Überschrift der Notiz. Links `[[Note|text]]` werden zu ihrem Text; Einbettungen (`[[file]]` mit einem `!` davor), Kommentare `%%...%%`, Block-IDs und die Markierung eines Callouts werden entfernt; eine Hervorhebung `==text==` wird zu einfachem Text. Versteckte Ordner (`.obsidian`, `.trash`), Anhänge und Notizen ohne Text werden übersprungen. Enthält der Vault Notizen, die nicht zur Geschichte gehören, lösche sie vor dem Packen.
- **Scrivener-Projekt.** Das Manuskript (der Ordner *Entwurf* des Binders, Scrivener 2 und 3) wird importiert, nicht die Recherche, der Papierkorb oder die Dokumente, die nicht *in die Kompilierung einbezogen* sind. Ein Ordner oder ein Dokument, das weitere Dokumente unter sich hat, ist eine Überschrift (seine Tiefe im Binder ist ihre Ebene, sein Titel der Text); die Dokumente, die ein Ordner ausschließlich enthält, sind seine Szenen, eine nach der anderen mit einem Szenenwechsel dazwischen (ihre Titel werden nicht verwendet). Ein Dokument direkt im Manuskript oder in einem Ordner aus weiteren Ordnern ist ein Kapitel mit seinem Titel. Der Name des Projekts benennt das Buch.

Gleich aus welcher Quelle: Das neue Buch wird nach Abschluss des Imports geöffnet (auch wenn du ihn gestoppt hast), und das Fenster [**Import abgeschlossen**](story-editor.md#after-an-import) bietet an, die Zusammenfassungen der Abschnitte zu schreiben und einen Agenten die Lore-Notizen übernehmen zu lassen.

<a id="importing-from-sillytavern"></a>

### Aus SillyTavern importieren

Um ein Rollenspiel oder eine Geschichte fortzusetzen, die du in [SillyTavern](https://github.com/SillyTavern/SillyTavern) begonnen hast, nutze **Importieren → Aus SillyTavern importieren**. Exportiere in SillyTavern den Chat (*Manage chat files*, oder nimm die `.jsonl`-Dateien aus `data/<user>/chats/<character>/`), dann:

1. Lade **einen oder mehrere** `.jsonl`-Chats hoch. Eine Datei, die kein SillyTavern-Chat ist, wird abgelehnt, die anderen bleiben bestehen.
2. Gib dem Buch einen Namen (er wird aus der Figur des ersten Chats übernommen).
3. Setze das Häkchen bei **Benutzer- und Assistentennachrichten zu einem Abschnitt zusammenführen**, wenn du einen Abschnitt pro Runde möchtest: Die Nachricht des Benutzers (mehrere aufeinanderfolgende Nachrichten werden mit einer Leerzeile verbunden) wird zu den *Anweisungen* des Abschnitts und die Antwort darauf zu seinem Text. Ohne das Häkchen ist jede Nachricht ein eigener Abschnitt, wobei ihr Text der Text des Abschnitts ist, sodass sich das Buch liest wie der Chat.
4. Klicke auf **Importieren**. Ein Fortschrittsfenster mit **Stopp** zeigt, welche Abschnitte gerade gespeichert werden; wenn du stoppst, bleibt das bereits Gespeicherte erhalten.

![Einen SillyTavern-Chat importieren](../../images/sillytavern-import.png)

SillyTavern kopiert den Chat, wenn du einen *Branch* oder einen *Checkpoint* erstellst, deshalb teilen die Chats einer Geschichte ihren Anfang. Lade sie gemeinsam hoch, dann findet Marginalia die gemeinsamen Nachrichten und speichert sie nur einmal: Die Chats werden zu den Zweigen eines Baums, den du in der [Baumansicht](story-editor.md) durchlaufen kannst. Die *Swipes* (alternative Antworten) einer Nachricht werden zu Geschwister-Abschnitten, und das Buch öffnet sich am Ende des zuletzt geschriebenen Chats (nach dem Datum seiner letzten Nachricht). Chats, die nicht mit derselben Nachricht beginnen, werden zu getrennten ersten Abschnitten. Versteckte (System-)Nachrichten werden übersprungen, ebenso leere Swipes. Das Reasoning und der Modellname einer Antwort bleiben beim Abschnitt erhalten.

<a id="importing-from-lm-studio"></a>

### Aus LM Studio importieren

Um eine Unterhaltung fortzusetzen, die du in [LM Studio](https://lmstudio.ai) geführt hast, nutze **Importieren → Aus LM Studio importieren**. LM Studio speichert jede Unterhaltung in einer Datei `<number>.conversation.json` im Ordner `.lmstudio/conversations` deines Home-Ordners (unter Windows `%USERPROFILE%\.lmstudio\conversations`). Es funktioniert wie [Aus SillyTavern importieren](#importing-from-sillytavern):

1. Lade **eine oder mehrere** Unterhaltungen hoch. Eine Datei, die keine LM-Studio-Unterhaltung ist, wird abgelehnt, die anderen bleiben bestehen.
2. Gib dem Buch einen Namen (er wird mit dem Namen der Unterhaltung gefüllt oder, wenn sie keinen hat, mit dem Namen der Datei).
3. Setze das Häkchen bei **Benutzer- und Assistentennachrichten zu einem Abschnitt zusammenführen** für einen Abschnitt pro Runde (deine Nachricht sind die *Anweisungen* des Abschnitts), oder lass es aus, damit jede Nachricht ein eigener Abschnitt ist.
4. Klicke auf **Importieren**.

![Das Fenster des Imports aus LM Studio mit einer hochgeladenen Unterhaltung](../../images/lmstudio-import.png)

Die Versionen einer Nachricht, die LM Studio aufbewahrt (die Antworten, die du neu generiert hast, der Text, den du bearbeitet hast), werden zu Geschwister-Abschnitten, und die Version, die angezeigt wurde, ist diejenige, bei der sich das Buch öffnet; Unterhaltungen, die ihren Anfang teilen, werden zu einem Baum verbunden. Das Denken eines Reasoning-Modells bleibt als Reasoning des Abschnitts erhalten, zusammen mit dem Modellnamen. Der System-Prompt der Unterhaltung, Tool-Aufrufe und angehängte Dateien werden nicht importiert.

Um ein Buch aus einer Sicherungsdatei zu beginnen, nutze **Sicherung als neues Buch importieren** im Tab *Einstellungen*, siehe [Buchsicherungen](backups.md#importing-a-backup-as-a-new-book).
<a id="the-about-tab"></a>

## Der Tab „About“

![Der Tab „About“ eines Buchs](../../images/book-about.png)

| Feld | |
|---|---|
| **Name** | Der Name des Buchs. |
| **Tags** | Tags zum Sortieren deiner Bücher und für die Aktivierung von [Lorebooks](../lorebooks/entries.md). Tippe, um einen vorhandenen Tag auszuwählen oder einen neuen anzulegen. |
| **Beschreibung** | Worum es in dem Buch geht. Steht den Prompt-Vorlagen als Buchbeschreibung zur Verfügung. |
| **Sprache** | Die Sprache, in der das Buch geschrieben ist. Wird für die automatische Silbentrennung des Textes im Buch-Lesestil und im [Viewer](publishing.md) verwendet; sie ändert nicht, was das Modell schreibt. Leer bedeutet *erben*: Es gilt die Sprache des nächsten [Ordners](folders.md#language) oberhalb des Buchs, der eine festlegt, sonst Englisch; das Feld zeigt dann, welche Sprache es ist und woher sie kommt. |
| **Modell** | Der [Inferenzanbieter](../inference-providers.md), der dieses Buch schreibt. |
| **Protokolle** | Das [Protokoll](../protocols.md) mit den Generierungseinstellungen. |
| **Aufbewahrte Versionen je Abschnitt** | Wie viele frühere Versionen des Textes eines Abschnitts der [Verlauf](version-history.md) aufbewahrt. Leer bedeutet *erben*: Die graue Zahl im Feld ist das Limit, das gilt, und die Zeile darunter nennt, welcher Ordner, deine Einstellungen oder der Administrator es festlegt. **0** bewahrt keinen Verlauf auf. |
| **Veröffentlicht** | Lässt andere Nutzer das Buch lesen, siehe [Publishing & viewer](publishing.md). Sobald das Kästchen angehakt ist, wird der Leser-Link des Buchs (`<address of Marginalia>/view/<book ID>`) unter dem Kästchen angezeigt; kopiere ihn und schicke ihn an die Leser. |
| **Die Bilder den Lesern zeigen** | Standardmäßig angehakt. Leser eines veröffentlichten Buchs sehen die Bilder seiner Abschnitte; entferne den Haken, um ihnen nur den Text zu zeigen. Du siehst deine eigenen Bilder immer. |
| **Nur in der erweiterten API** | Standardmäßig nicht angehakt. Programme, die die [HTTP-API](../account.md#api-keys) nutzen, sehen das Buch in ihrer Bücherliste nur dann, wenn sie nach allen Büchern fragen; sie können es trotzdem über seine UUID bearbeiten. Gedacht für Bücher, die ein Skript nicht standardmäßig erfassen soll, etwa Entwürfe oder archivierte Bücher. |

Änderungen werden beim Tippen gespeichert.

Darunter stehen reine Anzeigewerte:

| | |
|---|---|
| **Wörter insgesamt**, **Tokens insgesamt** | Alle Abschnitte des Buchs, in allen Zweigen. |
| **Wörter des aktiven Zweigs**, **Tokens des aktiven Zweigs** | Nur die Abschnitte des [aktiven Zweigs](branches-and-story-tree.md). |
| **Urheberschaft des Zweigs** | Klicke auf **Berechnen**: Du siehst, wie viel Prozent der Wörter des aktiven Zweigs du geschrieben hast und wie viele ein Modell generiert hat, sowie die Anzahl der Wörter. Der Wert wird aus dem [Versionsverlauf](version-history.md) jedes Abschnitts ermittelt; bei einem langen Buch dauert das daher eine Weile, und ein Abschnitt, dessen Verlauf ausgeschaltet ist, wird mit dem Text verglichen, den das Modell zuerst generiert hat. Siehe [Generierten Text hervorheben](story-editor.md#highlighting-generated-text). |

Ein Buch braucht ein Modell und ein Protokoll, um zu generieren. Fehlen sie, bricht die Generierung mit *Dem Buch fehlt ein Modell.* oder
*Dem Buch fehlt ein Protokoll.* ab.

<a id="deleting-a-book"></a>

## Ein Buch löschen

Klicke in der Bücherliste auf die Papierkorb-Schaltfläche und bestätige. Das Buch verschwindet aus deiner Liste.

Ein Buch wird nicht gelöscht, solange etwas daran arbeitet: ein Abschnitt, der gerade generiert wird, ein Zusammenfassungsstapel, eine Übersetzung, ein Überarbeitungs- oder Annotationsfenster oder das Buch, das in einem anderen Fenster geöffnet ist. Marginalia sagt dir dann, was im Weg steht (*This is in use: ...*); warte, bis es fertig ist, oder
brich es ab, und lösche erneut. Dasselbe gilt für das Wiederherstellen eines [Backups](backups.md) in das Buch, während ein anderes Fenster oder ein Lauf daran arbeitet.

Gelöschte Bücher werden nicht sofort aus der Datenbank entfernt. Bis ein Administrator sie samt allen Abschnitten
mit [Cleanup](../administration/cleanup.md) entfernt, kannst du das Buch über den Tab [Trash](../trash.md) zurückholen. Bis dahin sind die Daten noch in den
[Datenbank-Backups](../administration/database-backups.md) enthalten. Die [Backups](backups.md) des Buchs selbst sind Dateien und bleiben
dort, wo sie sind.
