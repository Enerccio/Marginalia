---
label: Marginalia auf dem Smartphone nutzen
order: 985
icon: device-mobile
---

# Marginalia auf dem Smartphone nutzen

Marginalia hat ein Layout, das für Smartphones gemacht ist. Du schreibst, bearbeitest und regenerierst Abschnitte, bearbeitest Lorebooks, verwaltest deine Modelle und (als Administrator) die Installation direkt im Browser deines Smartphones. Das Smartphone-Layout ist **keine Kopie des Desktop-Layouts**: Dieselben Dinge sind in einer Spalte angeordnet, einige Fenster sind einfacher aufgebaut, und nicht jede Erweiterung funktioniert darin. Diese Seite listet die Unterschiede auf.

Zum Lesen eines Buches auf dem Smartphone gibt es außerdem den [Viewer](books/publishing.md), der genau dafür gemacht ist.

<a id="when-the-phone-layout-is-used"></a>

## Wann das Smartphone-Layout verwendet wird

Marginalia prüft die Breite des Browserfensters **beim Laden der Seite**. Ist es schmaler als 768 Pixel, bekommst du das Smartphone-Layout, bei allem, was breiter ist, den normalen [Arbeitsbereich](index.md#the-workspace).

- Tablets und Smartphones im Querformat sind meist breiter als 768 Pixel und bekommen das Desktop-Layout.
- Das Layout wird **nicht während der Arbeit umgeschaltet**. Wenn du das Smartphone oder Tablet drehst oder die Fenstergröße änderst, bleibt das Layout so, wie es war, bis du die **Seite neu lädst**. Um auf einem Tablet oder einem gedrehten Smartphone das größere Desktop-Layout zu erhalten, drehst du das Gerät und lädst neu; um zum Smartphone-Layout zurückzukehren, drehst du es zurück und lädst erneut.
- Auch ein schmales Browserfenster auf dem Desktop bekommt das Smartphone-Layout, was praktisch ist, um es auszuprobieren.

Wie das Desktop-Layout kann auch das Smartphone-Layout wie eine App zum Startbildschirm hinzugefügt werden (*App installieren* / *Zum Startbildschirm hinzufügen* im Browsermenü).

<a id="the-workspace"></a>

## Der Arbeitsbereich

Die Tabs auf der linken Seite werden durch eine **Schublade** (Drawer) ersetzt. Tippe auf die Menütaste in der oberen Leiste, um sie zu öffnen, und tippe auf einen Tab, um dorthin zu wechseln. Der aktuelle Tab füllt den ganzen Bildschirm, und sein Name steht in der oberen Leiste.

![Der Smartphone-Arbeitsbereich mit geöffneter Schublade](../images/phone-workspace-drawer.png)

Die Schublade hat dieselben Tabs wie der Desktop – *Bücher*, *Lorebooks*, *Einstellungen*, *Protokolle*, *Inferenzanbieter*, *Buch-Agenten* und *Lorebook-Agenten* (nur für Benutzer, die [Agenten](agents.md#on-a-phone) verwenden dürfen), *Ressourcen* und *Papierkorb* – und für Administratoren *Administration* (die Schaltfläche des Desktops ist hier ein Tab). Ganz unten findest du die Auswahl **Sprache**, **Passwort ändern** und **Abmelden**. Erweiterungen können Schaltflächen hinzufügen, aber auf dem Smartphone nur an den Stellen, die sie dort kennen, siehe [Erweiterungen](#extensions).

Solange der Tab *Einstellungen* ungespeicherte Änderungen hat, ist die Schublade wie auf dem Desktop gesperrt: Speichere oder verwirf die Änderungen zuerst.

<a id="books"></a>

### Bücher

Die Bücherliste besteht aus einer Spalte. Darüber befinden sich der Namensfilter, der Tag-Filter und die Sortierschaltflächen (*Zuletzt geändert*, *Erstellt*, *Name*; tippe erneut auf die aktive, um die Reihenfolge umzukehren), dann **Buch hinzufügen**, die Lupe (die [erweiterte Suche](books/managing-books.md#advanced-search): Tags zum Ein- und Ausschließen, Datumsangaben, Anzahl der Abschnitte und Text) und die Aktualisierung. Jedes Buch hat Schaltflächen: Der Stern macht es zum Favoriten, **In Ordner verschieben** legt es in einen [Ordner](books/folders.md), der Stift öffnet es, und der Papierkorb löscht es (in den [Papierkorb](trash.md)).

![Die Bücherliste auf einem Smartphone](../images/phone-book-list.png)

Die Liste zeigt wie auf dem Desktop jeweils einen [Ordner](books/folders.md): den Pfad des aktuellen Ordners als Schaltflächen zum Zurückgehen, das Kontrollkästchen **Unterordner einbeziehen**, dann die Ordner über den Büchern (tippe auf einen, um hineinzugehen; er zeigt an, wie viele Bücher darin liegen) und auf der obersten Ebene den virtuellen Ordner **Favoriten**. Der Namens- und der Tag-Filter durchsuchen den aktuellen Ordner oder, mit *Unterordner einbeziehen*, alles darunter. **Buch hinzufügen** und die Importe legen das neue Buch in dem Ordner ab, in dem du dich befindest. Der Ordner, in dem du dich befindest, wird gespeichert.

![Ordner auf einem Smartphone](../images/phone-folders.png)

![Das Menü der Bücherliste](../images/phone-books-menu.png)

Ein Ordner wird mit der Schaltfläche **Neuer Ordner** in der Kopfzeile angelegt und über die Schaltfläche **⋮** in seiner Zeile umbenannt, eingerichtet (Beschreibung, Tags, Sprache, Modell und Protokoll für seine Bücher) oder gelöscht. Die Schaltfläche **⋮** in der Kopfzeile enthält die Fenster, die auf viele Bücher wirken: **Organisieren** (die zwei Ordnerbereiche liegen auf dem Smartphone übereinander, einen Tastaturhinweis gibt es nicht), **Bücher taggen**, **Ordner taggen** und die Massenänderungen für [Ordner](books/folders.md) (Modell und Protokoll, Sprache, Umbenennen). Auch die Sprache eines Buches kann hier von einem Ordner geerbt werden, und der Tab *Prompts* zeigt, woher jeder Wert stammt.

### Lorebooks

Das Smartphone bietet den **vollständigen Lorebook-Editor** des Desktops, in einer Spalte angeordnet. Das Lorebook wird in einem Auswahlfeld gewählt; die Schaltfläche **⋮** daneben öffnet das Menü des Lorebooks: **Lorebook hinzufügen**, **Clone**, **Löschen**, **Importieren** (eine Lorebook-Datei, eine SillyTavern-Datei, ein Zip-Archiv mit Markdown-Dateien, ein Lorebook, das ein anderer Benutzer teilt), **Exportieren** (das Lorebook oder das SillyTavern-Format), **Lorebooks taggen** und **Beschreibung bearbeiten**. Unter dem Kontrollkästchen *Aktiviert*, der Token-Anzahl und den Schaltflächen für **Suchen und Ersetzen** und die **Aktivierungsvorschau** öffnet der Abschnitt **Einstellungen** Name, Unter-Lorebooks, Tags, Scan-Tiefe und *Mit anderen Benutzern teilen* des Lorebooks. Siehe [Lorebooks](lorebooks/index.md).

Darunter folgen **Eintrag hinzufügen** (und das **⋮** mit der Massenbearbeitung und den Tags für viele Einträge), das Suchfeld und die Einträge. Ein Eintrag zeigt zugeklappt in einer Zeile sein Kontrollkästchen zum Aktivieren und seinen Namen; aufgeklappt hat er ein Formular: Name, Reihenfolge, Tags, Filtermodus und Text, Einfügemodus, negative Tags, der Aktivierungskontext und sein Bereich, *Auch die Zusammenfassungen durchsuchen*, *Prevent recursion*, *Nur über andere Einträge*, der Inhalt, die Notiz und **Delete entry**. Alles, was geändert wird, wird sofort gespeichert, wie auf dem Desktop. Unter dem Suchfeld befinden sich die Tag- und Statusfelder, die die Liste einschränken; **Einträge auswählen** im Menü **⋮** setzt vor jeden Eintrag ein Kontrollkästchen und zeigt **Ausgewählte löschen** für die markierten an. Was hier fehlt: das Kontrollkästchen *Nur Wurzel-Lorebooks*.

Der Tab **Lorebook** in der Schublade der Geschichte zeigt das Lore des Buches wie der Desktop-Tab: ein Suchfeld, die Einträge, die sich zu ihrem Inhalt aufklappen, und den Stift, mit dem du den Text eines Eintrags bearbeitest.

Derselbe Editor wird im Tab *Lorebook* eines Buches verwendet. Wenn das Lorebook des Buches Unter-Lorebooks hat, schaltet das Feld **Angezeigtes Lorebook** darunter den Tab auf eines davon und wieder zurück, ohne das Lorebook des Buches zu ändern. Solange ein [Agent](agents.md) an einem Buch arbeitet, das das Lorebook verwendet, wird das Lorebook als Text angezeigt, und nichts darin kann geändert werden.

![Ein Lorebook auf einem Smartphone](../images/phone-lorebook.png)

![Das Menü des Lorebooks](../images/phone-lorebook-menu.png)

![Die Einstellungen des Lorebooks](../images/phone-lorebook-settings.png)

![Ein zum Formular aufgeklappter Eintrag, darüber die Revisionen des Lorebook VCS](../images/phone-lorebook-entry.png)

Die Schaltfläche neben dem Kontrollkästchen *Aktiviert* öffnet **Suchen und Ersetzen** für die Einträge des Lorebooks, siehe [Einträge](lorebooks/entries.md#search-and-replace).

![Suchen und Ersetzen in einem Lorebook auf einem Smartphone](../images/phone-lorebook-search-replace.png)

<a id="settings-protocols-providers-resources-trash"></a>

### Einstellungen, Protokolle, Anbieter, Ressourcen, Papierkorb

- Die **Einstellungen** entsprechen denen des Desktops, in einer schmalen Spalte angeordnet; **Sicherung als neues Buch importieren** ist die Schaltfläche über *Änderungen verwerfen*.
- **Protokolle** und **Inferenzanbieter** listen jeden Eintrag als Text mit den Schaltflächen daneben auf (bei Anbietern, die mehr davon haben, darunter). Die Bearbeitungsdialoge sind die des Desktops, sodass du ein Protokoll auch vom Smartphone aus [teilen](protocols.md#sharing-a-protocol) kannst, und die Schaltfläche **Von anderem Benutzer importieren** über der Liste importiert ein Protokoll, das ein anderer Benutzer teilt.
- **Ressourcen** gruppiert die Dateien nach dem Objekt, das sie verwendet (öffne eine Gruppe mit ihrem Pfeil); jede Datei ist eine Karte (ein Bild, Name, Typ, Größe, Datum und die Schaltflächen zum Herunterladen, Ersetzen und Löschen) mit einem Kontrollkästchen für *Ausgewählte löschen*; wenn du eine Gruppe ankreuzt, werden alle ihre Dateien gelöscht.
- Der **Papierkorb** zeigt jedes gelöschte Objekt als Karte (Name, Typ, Zeitpunkt des Löschens). Die Erklärung zum Papierkorb steht hinter der Schaltfläche *i*; die Schaltflächen der Filter brechen in eine zweite Zeile um. Das Wiederherstellen funktioniert wie im [Papierkorb](trash.md) beschrieben.

![Die Ressourcen auf einem Smartphone](../images/phone-resources.png)

![Die Inferenzanbieter auf einem Smartphone, mit der Info-Schaltfläche eines geteilten Anbieters](../images/phone-providers.png)

![Der Papierkorb auf einem Smartphone](../images/phone-trash.png)
<a id="the-book-window"></a>

## Das Buchfenster

Wenn du ein Buch öffnest, wird es im **Vollbild** angezeigt. Zum Schließen dient das **✕** in der oberen Ecke. Die Tabs – *Info / Über*, *Prompts*, *Lorebook*, *Geschichte*, *Zweigansicht*, *Sicherungen* – bilden eine Reihe, die du seitlich scrollen kannst. Sie tun dasselbe wie auf dem Desktop (siehe [Bücher](books/index.md)), die Felder stehen dabei in einer Spalte.

<a id="the-story"></a>

### Die Geschichte

Der Tab „Geschichte" besteht aus einer Spalte mit Abschnitten. Die Unterschiede zum [Story-Editor](books/story-editor.md):

![Die Geschichte eines Buches auf dem Smartphone](../images/phone-book-story.png)

- Die **Gliederung** (und die Tabs, die Erweiterungen daneben hinzufügen, etwa die [Autorennotiz](extensions/authors-note.md))
  befindet sich in einer **Schublade**. Öffne sie mit der Schaltfläche oben links.
- Die Schaltfläche **Zusammenfassungen** und das Einstellungsmenü (⚙, mit *Stile für Text ändern*, *Suchen und Ersetzen*, *Importieren*, *Massenlöschung* und *Geschichte exportieren*) befinden sich in der oberen Leiste, nicht
  unten.
- Die Schaltfläche **+** für einen neuen Abschnitt befindet sich unten.
- Das Fenster **Zusammenfassungen** hat seine Menüleiste (*Suchen und Ersetzen*, *Create summaries...*, *Alle Zusammenfassungen neu zusammenfassen*, *Zusammenfassungen exportieren*, *Zusammenfassungen importieren*) in einer eigenen Zeile;
  auf einem schmalen Bildschirm verbergen sich die Einträge hinter der Schaltfläche **⋯**. [Das Importieren von Zusammenfassungen](books/summaries.md#export-and-import-of-the-summaries)
  erfolgt im selben Fenster wie auf dem Desktop, nur in der Breite des Bildschirms.

![Zusammenfassungen importieren auf dem Smartphone](../images/phone-summaries-import.png)
- [Anmerkungen](books/annotations.md): Der Tab **Anmerkungen** befindet sich in der Schublade neben der Gliederung; ein Tippen auf eine unterstrichene Passage
  öffnet die zugehörige Notiz; **Abschnitt kommentieren** und **Mit KI kommentieren** befinden sich im Menü des Abschnitts, **Auswahl kommentieren** im Menü, das sich bei langem Drücken auf den markierten Text öffnet.
- **Suchen und Ersetzen** öffnet dasselbe Fenster wie auf dem Desktop, wobei Felder und Schaltflächen untereinander stehen:

  ![Suchen und Ersetzen in der Geschichte auf dem Smartphone](../images/phone-search-replace.png)

- Ein Abschnitt besteht nur aus seinem Text unter einer kleinen Zeile mit zwei Symbolen. Das erste ist das **Menü** des Abschnitts (bearbeiten, neu generieren,
  Swipe, verzweigen, Verlauf, Prompt anzeigen, Bilder, Zusammenfassung, löschen); das zweite öffnet ein **Popup** mit dem, was der Desktop in der
  Spalte rechts neben einem Abschnitt zeigt: die IDs, das Modell, das Protokoll, Tokens, Wörter und die Details zum Durchlauf.
- **Verlauf** im Menü eines Abschnitts öffnet den [Versionsverlauf](books/version-history.md) als Seite im Vollbild: Die Versionen sind
  Karten oberhalb der ausgewählten Version, mit denselben Aktionen wie auf dem Desktop.

  ![Der Versionsverlauf eines Abschnitts auf dem Smartphone](../images/phone-history.png)

- **Statistik** befindet sich im Einstellungsmenü der Geschichte (die Statistik des Buches) sowie als Schaltfläche in der Kopfzeile der Bücherliste
  (alle Bücher). Das Fenster ist eine Seite im Vollbild; sein Kalender zeigt die letzten 16 Wochen (auf dem Desktop ein Jahr), siehe
  [Schreibstatistik](books/statistics.md).

  ![Die Statistik aller Bücher auf dem Smartphone](../images/phone-statistics.png)

- Die Übersicht der [Zusammenfassungen](books/summaries.md) behält eine feste Breite und lässt sich seitlich scrollen.

## Administration

Administratoren haben in der Schublade den Tab **Administration**, mit denselben Tabs wie auf der [Desktop-Seite](administration/index.md), in einer Reihe, die du seitlich scrollen kannst:
*Benutzer*, *Datenbanksicherungen*, *Bereinigung*, *Ressourcendateien*, *Hilfeassistent*, *Agenten*, *Befehle der Agenten*, *Aktualisieren* und *Erweiterungen*. Die Listen (Benutzer, Sicherungen, Erweiterungen) sind
Karten, deren Schaltflächen unter dem Text stehen, und die Werkzeugleisten brechen in eine zweite Zeile um. Beim Installieren einer Erweiterung (*Load Extension*) und beim Hochladen einer Datenbanksicherung öffnet sich die Dateiauswahl des Smartphones. Andere Benutzer sehen den Tab nicht.

![Die Benutzer im Tab Administration auf dem Smartphone](../images/phone-admin-users.png)

![Die Datenbanksicherungen auf dem Smartphone](../images/phone-admin-backups.png)

<a id="what-is-missing"></a>

## Was fehlt

Das Smartphone kann alles, was der Desktop kann, mit diesen Unterschieden:

| Fehlt oder ist auf dem Smartphone anders | Wo du es erledigst |
|---|---|
| Das Kontrollkästchen *Nur Wurzel-Lorebooks* und die Auswahl vieler Lorebook-Einträge, um sie auf einmal zu löschen | Desktop-Layout. |
| Die Befehlsleiste, Tastenkürzel, die Diff-Ansicht eines neu generierten Abschnitts und die Notizen am Rand | Desktop-Layout, dafür brauchst du eine Tastatur oder einen breiten Bildschirm. |
| Fenster mit vielen Spalten oder zwei Bereichen (die Übersicht der [Zusammenfassungen](books/summaries.md), die Unterhaltung der Beta Readers, der Manga-Generator) sind klein | Sie funktionieren: Im Querformat geht es leichter. |

Alles, was nicht in dieser Liste steht, funktioniert wie auf dem Desktop: Generieren, Bearbeiten, Neu generieren, Swipen und Verzweigen von
Abschnitten, Zusammenfassungen und Meta-Zusammenfassungen, Buch-Prompts, der Zweigbaum, Buchsicherungen, Export, Ressourcen, der Papierkorb, Lorebooks und die Administration.

<a id="extensions"></a>

## Erweiterungen

Das Smartphone-Layout hat eigene Klassen, deshalb muss eine Erweiterung es ausdrücklich unterstützen. Die Erweiterungen, die mit
Marginalia mitgeliefert werden:

| Erweiterung | Auf dem Smartphone |
|---|---|
| [Arc Outline](extensions/arc-outline.md) | Funktioniert. Der Tab „Arcs" befindet sich in der Schublade mit der Gliederung. |
| [Author's Note](extensions/authors-note.md) | Funktioniert. Die Notiz befindet sich in der Gliederungsschublade der Geschichte. |
| [Beta Readers](extensions/beta-readers.md) | Funktioniert. Der Tab „Beta Readers" befindet sich in der Gliederungsschublade; der Platz für die Unterhaltung ist klein, im Querformat geht es leichter. |
| [Book Description Generator](extensions/book-description-generator.md) | Funktioniert. Die Schaltfläche befindet sich am Ende des Tabs *Info / Über*; der Dialog zeigt die Optionen oberhalb des Ergebnisses. |
| [Chapter Marker](extensions/chapter-marker.md) | Funktioniert. Die Kapitelüberschriften befinden sich in der Gliederungsschublade. |
| [Character Tracker](extensions/character-tracker.md) | Funktioniert. Der Tab „Characters" befindet sich in der Gliederungsschublade. |
| [Story Notes](extensions/story-notes.md) | Funktioniert. Der Tab „Notes" befindet sich in der Gliederungsschublade; der Seitendialog passt auf den Bildschirm, eine lange Seite schreibt sich im Querformat leichter. |
| [Conlang Translator](extensions/conlang-translator.md) | Teilweise. Das Panel unter *Settings → Extension Settings*, der Editor, die Prüfung und der Assistent funktionieren (das Lexikonraster lässt sich seitlich scrollen), ebenso das Tippen auf eine übersetzte Rede im Viewer; die Seite der Geschichte (**Translate dialogs**, **Abschnitte übersetzen (Plansprache)**, der Klick in der Geschichte) wurde auf einem Smartphone nicht getestet, siehe [Einschränkungen](extensions/conlang-translator.md#limits). |
| [Converter](extensions/sillytavern-converter.md) | Funktioniert. Der Tab „Converter" befindet sich in der Gliederungsschublade; der Bereich des Chats wird mit zwei Tipps gewählt, siehe [Auf dem Smartphone](extensions/sillytavern-converter.md#on-a-phone). |
| [Instruction Exporter](extensions/instruction-exporter.md) | Funktioniert. **Anweisungen exportieren** befindet sich im Einstellungsmenü der Geschichte. |
| [Manga-Generator](extensions/manga-generator.md) | Funktioniert. **Manga-Generator** befindet sich im Einstellungsmenü der Geschichte; sein Fenster ist groß, daher geht es im Querformat leichter. |
| [Storyboard](extensions/storyboard.md) | Für große Bildschirme gemacht: Sein Fenster hat mehrere Bereiche nebeneinander. Nutze einen Computer. |
| [Reviewer](extensions/reviewer.md) | Funktioniert. Seine Einträge befinden sich im Menü eines Abschnitts, seine Einstellungen unter *Settings → Extension Settings*. |
| [Side Query](extensions/side-query.md) | Funktioniert. Der Tab „Side Query" befindet sich in der Gliederungsschublade. |
| [Lore Generator](extensions/lore-generator.md) | Funktioniert. Die Zauberstab-Schaltfläche befindet sich in der Zeile jedes Lorebook-Eintrags; sein Fenster zeigt den Prompt oberhalb des Ergebnisses. |
| [Lorebook VCS](extensions/lorebook-vcs.md) | Funktioniert. Das Panel des Lorebooks befindet sich unter der Zeile *Aktiviert*, die Revisionen eines Eintrags stehen oben in seinem Formular. |
| [Image Generator](extensions/image-generator.md) | Funktioniert. **Bild generieren** befindet sich im Menü eines Abschnitts. |

Erweiterungen aus anderen Quellen verhalten sich auf dem Smartphone möglicherweise anders oder fügen dort gar nichts hinzu; sie erscheinen dort, wo ihr
Autor sie zum Laufen gebracht hat. Wenn eine Erweiterung zu fehlen scheint, prüfe sie im Desktop-Layout. Wie eine Erweiterung
das Smartphone unterstützt, ist im [Entwicklerhandbuch](../developer/plugins/extendable.md#the-phone-twins) beschrieben.

<a id="tips"></a>

## Tipps

- Längere Texte lassen sich auf dem Smartphone im Querformat leichter schreiben. Das Layout bleibt nach dem Drehen das Smartphone-Layout, bis du
  die Seite neu lädst.
- Wenn du etwas brauchst, das auf dem Smartphone fehlt, drehe das Smartphone auf die Seite und lade neu oder öffne Marginalia in einem
  breiteren Fenster; deine Bücher und Einstellungen sind überall dieselben.
- Damit du Marginalia von einem Smartphone aus erreichst, muss es als [Server](getting-started/docker-server.md) laufen: Die
  [Desktop-App](getting-started/desktop-app.md) lauscht nur auf deinem Computer.
