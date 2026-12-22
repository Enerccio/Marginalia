---
label: Marginalia auf dem Smartphone nutzen
order: 985
icon: device-mobile
---

# Marginalia auf dem Smartphone nutzen

Marginalia hat ein Layout, das für Smartphones gemacht ist. Du schreibst, bearbeitest und generierst Abschnitte neu, bearbeitest Lorebooks, verwaltest deine Modelle und (als Administrator) die Installation direkt im Browser deines Smartphones. Das Smartphone-Layout ist **keine Kopie des Desktop-Layouts**: Dieselben Dinge sind in einer Spalte angeordnet, einige Fenster sind einfacher, und nicht jede Erweiterung funktioniert darin. Diese Seite listet die Unterschiede auf.

Zum Lesen eines Buches auf dem Smartphone gibt es außerdem den [Viewer](books/publishing.md), der genau dafür gemacht ist.

<a id="when-the-phone-layout-is-used"></a>

## Wann das Smartphone-Layout verwendet wird

Marginalia prüft die Breite des Browserfensters, **wenn die Seite geladen wird**. Bei weniger als 768 Pixeln erhältst du das Smartphone-Layout, bei allem, was breiter ist, den normalen [Arbeitsbereich](index.md#the-workspace).

- Tablets und Smartphones im Querformat sind meist breiter als 768 Pixel und erhalten das Desktop-Layout.
- Das Layout wird **nicht während der Arbeit umgeschaltet**. Wenn du das Smartphone oder Tablet drehst oder die Fenstergröße änderst, bleibt das Layout so, wie es war, bis du **die Seite neu lädst**. Um also auf einem Tablet oder einem gedrehten Smartphone das größere Desktop-Layout zu bekommen, drehe das Gerät und lade die Seite neu; um zum Smartphone-Layout zurückzukehren, drehe es zurück und lade erneut.
- Auch ein schmales Browserfenster auf dem Desktop erhält das Smartphone-Layout, was praktisch ist, um es auszuprobieren.

Wie das Desktop-Layout kann auch das Smartphone-Layout wie eine App zum Startbildschirm hinzugefügt werden (*Install app* / *Add to Home Screen* im Browsermenü).

<a id="the-workspace"></a>

## Der Arbeitsbereich

Die Tabs auf der linken Seite werden durch eine **Schublade** (Drawer) ersetzt. Tippe auf die Menütaste in der oberen Leiste, um sie zu öffnen, und tippe auf einen Tab, um dorthin zu wechseln. Der aktuelle Tab füllt den gesamten Bildschirm, und sein Name steht in der oberen Leiste.

![Der Arbeitsbereich auf dem Smartphone mit geöffneter Schublade](../images/phone-workspace-drawer.png)

Die Schublade enthält dieselben Tabs wie der Desktop – *Bücher*, *Lorebooks*, *Einstellungen*, *Protokolle*, *Inferenzanbieter*, *Buch-Agenten* und *Lorebook-Agenten* (nur für Benutzer, die [Agenten](agents.md#on-a-phone) verwenden dürfen), *Ressourcen* und *Papierkorb* – und für Administratoren *Administration* (die Schaltfläche des Desktops ist hier ein Tab). Unten befinden sich die Auswahl **Sprache**, **Passwort ändern** und **Abmelden**. Erweiterungen können Schaltflächen hinzufügen, aber nur an den Stellen, die sie auf dem Smartphone kennen, siehe [Erweiterungen](#extensions).

Solange der Tab *Einstellungen* ungespeicherte Änderungen enthält, ist die Schublade wie auf dem Desktop gesperrt: Speichere oder verwirf zuerst die Änderungen.

<a id="books"></a>

### Bücher

Die Bücherliste besteht aus einer Spalte. Darüber befinden sich der Namensfilter, der Tag-Filter und die Sortierschaltflächen (*Zuletzt geändert*, *Erstellt*, *Name*; tippe erneut auf die aktive Schaltfläche, um die Reihenfolge umzukehren), danach **Buch hinzufügen**, die Lupe (die [erweiterte Suche](books/managing-books.md#advanced-search): einzuschließende und auszuschließende Tags, Daten, Anzahl der Abschnitte und Text) und Aktualisieren. Jedes Buch hat Schaltflächen: Der Stern macht es zum Favoriten, **In Ordner verschieben** legt es in einen [Ordner](books/folders.md), der Stift öffnet es und der Papierkorb löscht es (in den [Papierkorb](trash.md)).

![Die Bücherliste auf dem Smartphone](../images/phone-book-list.png)

Die Liste zeigt wie auf dem Desktop jeweils einen [Ordner](books/folders.md): den Pfad des aktuellen Ordners als Schaltflächen, mit denen du zurückgehen kannst, das Kontrollkästchen **Unterordner einbeziehen**, dann die Ordner über den Büchern (tippe auf einen, um hineinzugehen; er zeigt, wie viele Bücher darin liegen) und auf der obersten Ebene den virtuellen Ordner **Favoriten**. Die Namens- und Tag-Filter durchsuchen den aktuellen Ordner oder, mit *Unterordner einbeziehen*, alles darunter. **Buch hinzufügen** und die Importe legen das neue Buch in den Ordner, in dem du dich gerade befindest. Der aktuelle Ordner wird gespeichert.

![Ordner auf dem Smartphone](../images/phone-folders.png)

![Das Menü der Bücherliste](../images/phone-books-menu.png)

Ein Ordner wird mit der Schaltfläche **Neuer Ordner** in der Kopfzeile erstellt und über die Schaltfläche **⋮** seiner Zeile umbenannt, eingerichtet (Beschreibung, Tags, Sprache, Modell und Protokoll für seine Bücher) oder gelöscht. Die Schaltfläche **⋮** in der Kopfzeile enthält die Fenster, die auf viele Bücher wirken: **Organisieren** (die zwei Ordnerbereiche liegen auf dem Smartphone übereinander, es gibt keinen Tastaturhinweis), **Bücher taggen**, **Ordner taggen** und die Massenänderungen von [Ordnern](books/folders.md) (Modell und Protokoll, Sprache, Umbenennen). Auch die Sprache eines Buches kann hier von einem Ordner geerbt werden, und der Tab *Prompts* zeigt, woher jeder Wert stammt.

### Lorebooks

Das Smartphone bietet den **vollständigen Lorebook-Editor** des Desktops, in einer Spalte angeordnet. Das Lorebook wird in einem Auswahlfeld gewählt; die Schaltfläche **⋮** daneben öffnet das Menü des Lorebooks: **Lorebook hinzufügen**, **Clone**, **Löschen**, **Importieren** (eine Lorebook-Datei, eine SillyTavern-Datei, ein Zip-Archiv mit Markdown-Dateien, ein Lorebook, das ein anderer Benutzer teilt), **Exportieren** (das Lorebook oder das SillyTavern-Format), **Lorebooks taggen** und **Beschreibung bearbeiten**. Unter dem Kontrollkästchen *Aktiviert*, dem Token-Zähler und den Schaltflächen für **Suchen und Ersetzen** und die **Aktivierungsvorschau** öffnet der Abschnitt **Settings** den Namen, die Unter-Lorebooks, die Tags, die Scan-Tiefe und *Mit anderen Benutzern teilen* des Lorebooks. Siehe [Lorebooks](lorebooks/index.md).

Darunter befinden sich **Eintrag hinzufügen** (und das **⋮** mit der Massenbearbeitung und den Tags vieler Einträge), das Suchfeld und die Einträge. Ein Eintrag zeigt zugeklappt in einer Zeile sein Kontrollkästchen „Aktiviert“ und seinen Namen; aufgeklappt hat er ein Formular: Name, Reihenfolge, Tags, Filtermodus und Text, Einfügemodus, negative Tags, den Aktivierungskontext und seinen Bereich, *Auch die Zusammenfassungen durchsuchen*, *Prevent recursion*, *Nur über andere Einträge*, den Inhalt, die Notiz und **Delete entry**. Alles, was geändert wird, wird sofort gespeichert, wie auf dem Desktop. Unter dem Suchfeld befinden sich die Tag- und Statusfelder, die die Liste einschränken; **Einträge auswählen** im Menü **⋮** setzt vor jeden Eintrag ein Kontrollkästchen und zeigt für die markierten Einträge **Ausgewählte löschen** an. Was hier fehlt: das Kontrollkästchen *Nur Wurzel-Lorebooks*.

Der Tab **Lorebook** in der Schublade der Geschichte zeigt das Lore des Buches wie der Desktop-Tab: ein Suchfeld, die Einträge, die sich zu ihrem Inhalt aufklappen lassen, und den Stift, mit dem du den Text eines Eintrags bearbeitest.

Derselbe Editor wird im Tab *Lorebook* eines Buches verwendet. Wenn das Lorebook des Buches Unter-Lorebooks hat, wechselt das Feld **Angezeigtes Lorebook** darunter den Tab zu einem beliebigen davon und wieder zurück, ohne das Lorebook des Buches zu ändern. Solange ein [Agent](agents.md) an einem Buch arbeitet, das das Lorebook verwendet, wird das Lorebook als Text angezeigt, und nichts darin kann geändert werden.

![Ein Lorebook auf dem Smartphone](../images/phone-lorebook.png)

![Das Menü des Lorebooks](../images/phone-lorebook-menu.png)

![Die Einstellungen des Lorebooks](../images/phone-lorebook-settings.png)

![Ein zum Formular aufgeklappter Eintrag, darüber die Revisionen des Lorebook VCS](../images/phone-lorebook-entry.png)

Die Schaltfläche neben dem Kontrollkästchen *Aktiviert* öffnet **Suchen und Ersetzen** für die Einträge des Lorebooks, siehe [Einträge](lorebooks/entries.md#search-and-replace).

![Suchen und Ersetzen eines Lorebooks auf dem Smartphone](../images/phone-lorebook-search-replace.png)

<a id="settings-protocols-providers-resources-trash"></a>

### Einstellungen, Protokolle, Anbieter, Ressourcen, Papierkorb

- **Einstellungen** sind dieselben wie auf dem Desktop, in einer schmalen Spalte angeordnet; **Sicherung als neues Buch importieren** ist die Schaltfläche über *Änderungen verwerfen*.
- **Protokolle** und **Inferenzanbieter** listen jeden Eintrag als Text mit den Schaltflächen daneben auf (darunter bei Anbietern, die mehr davon haben). Die Bearbeitungsdialoge sind die des Desktops, sodass ein Protokoll auch vom Smartphone aus [geteilt](protocols.md#sharing-a-protocol) werden kann, und die Schaltfläche **Von anderem Benutzer importieren** über der Liste importiert ein Protokoll, das ein anderer Benutzer teilt.
- **Ressourcen** gruppiert die Dateien nach dem Objekt, das sie verwendet (öffne eine Gruppe mit ihrem Pfeil); jede Datei ist eine Karte (ein Bild, Name, Typ, Größe, Datum und die Schaltflächen zum Herunterladen, Ersetzen und Löschen) mit einem Kontrollkästchen für *Ausgewählte löschen*; wenn du eine Gruppe ankreuzt, werden alle ihre Dateien gelöscht.
- **Papierkorb** zeigt jedes gelöschte Objekt als Karte (Name, Typ, Zeitpunkt des Löschens). Die Erklärung zum Papierkorb steht hinter der Schaltfläche *i*; die Schaltflächen der Filter werden in eine zweite Zeile umgebrochen. Das Wiederherstellen funktioniert wie im [Papierkorb](trash.md) beschrieben.

![Die Ressourcen auf dem Smartphone](../images/phone-resources.png)

![Die Inferenzanbieter auf dem Smartphone, mit der Info-Schaltfläche eines geteilten Anbieters](../images/phone-providers.png)

![Der Papierkorb auf dem Smartphone](../images/phone-trash.png)
<a id="the-book-window"></a>

## Das Buchfenster

Wenn du ein Buch öffnest, wird es im **Vollbild** angezeigt. Die Schaltfläche zum Schließen ist das **✕** in der oberen Ecke, und die Tabs – *Info / Über*, *Prompts*, *Lorebook*, *Geschichte*, *Zweigansicht*, *Sicherungen* – bilden eine Reihe, die du seitwärts scrollst. Sie tun dasselbe wie am Desktop (siehe [Bücher](books/index.md)), mit ihren Feldern in einer Spalte.

<a id="the-story"></a>

### Die Geschichte

Der Tab „Geschichte“ ist eine Spalte aus Abschnitten. Die Unterschiede zum [Story-Editor](books/story-editor.md):

![Die Geschichte eines Buchs auf einem Smartphone](../images/phone-book-story.png)

- Die **Gliederung** (und die Tabs, die Erweiterungen daneben hinzufügen, etwa die [Autorennotiz](extensions/authors-note.md)) befindet sich in einer **Schublade**. Öffne sie mit der Schaltfläche oben links.
- Die Schaltfläche **Zusammenfassungen** und das Einstellungsmenü (⚙, mit *Stile für Text ändern*, *Suchen und Ersetzen*, *Importieren*, *Massenlöschung* und *Geschichte exportieren*) befinden sich in der oberen Leiste, nicht unten.
- Die Schaltfläche **+** für einen neuen Abschnitt befindet sich unten.
- Das Fenster **Zusammenfassungen** hat seine Menüleiste (*Suchen und Ersetzen*, *Create summaries...*, *Alle Zusammenfassungen neu zusammenfassen*, *Zusammenfassungen exportieren*, *Zusammenfassungen importieren*) in einer eigenen Zeile; auf einem schmalen Bildschirm liegen die Einträge hinter der Schaltfläche **⋯**. [Zusammenfassungen importieren](books/summaries.md#export-and-import-of-the-summaries) ist dasselbe Fenster wie am Desktop, in der Breite des Bildschirms.

![Zusammenfassungen importieren auf einem Smartphone](../images/phone-summaries-import.png)
- [Anmerkungen](books/annotations.md): Der Tab **Anmerkungen** befindet sich in der Schublade neben der Gliederung; ein Tippen auf eine unterstrichene Passage öffnet die zugehörige Notiz; **Abschnitt kommentieren** und **Mit KI kommentieren** befinden sich im Menü des Abschnitts, **Auswahl kommentieren** im Menü, das sich bei einem langen Druck auf den markierten Text öffnet.
- **Suchen und Ersetzen** öffnet dasselbe Fenster wie am Desktop, mit den Feldern und Schaltflächen untereinander:

  ![Suchen und Ersetzen in der Geschichte auf einem Smartphone](../images/phone-search-replace.png)

- Ein Abschnitt besteht nur aus seinem Text unter einer kleinen Zeile mit zwei Symbolen. Das erste ist das **Menü** des Abschnitts (bearbeiten, neu generieren, Swipe, verzweigen, Verlauf, Prompt anzeigen, Bilder, Zusammenfassung, löschen); das zweite öffnet ein **Popup** mit dem, was der Desktop in der Spalte rechts neben einem Abschnitt zeigt: die IDs, das Modell, das Protokoll, Tokens, Wörter und die Details zum Durchgang.
- **Verlauf** im Menü eines Abschnitts öffnet den [Versionsverlauf](books/version-history.md) als Vollbildseite: Die Versionen sind Karten oberhalb der ausgewählten Version, mit denselben Aktionen wie am Desktop.

  ![Der Versionsverlauf eines Abschnitts auf einem Smartphone](../images/phone-history.png)

- **Statistik** befindet sich im Einstellungsmenü der Geschichte (die Statistik des Buchs) und als Schaltfläche in der Kopfzeile der Bücherliste (alle Bücher). Das Fenster ist eine Vollbildseite; sein Kalender zeigt die letzten 16 Wochen (am Desktop ein Jahr), siehe [Schreibstatistik](books/statistics.md).

  ![Die Statistik aller Bücher auf einem Smartphone](../images/phone-statistics.png)

- Die Übersicht der [Zusammenfassungen](books/summaries.md) behält eine feste Breite und scrollt seitwärts.

## Administration

Ein Administrator hat den Tab **Administration** in der Schublade, mit denselben Tabs wie auf der [Desktop-Seite](administration/index.md) in einer Reihe, die du seitwärts scrollst: *Benutzer*, *Datenbanksicherungen*, *Bereinigung*, *Ressourcendateien*, *Hilfeassistent*, *Agenten*, *Befehle der Agenten*, *Aktualisieren* und *Erweiterungen*. Die Listen (Benutzer, Sicherungen, Erweiterungen) sind Karten, deren Schaltflächen unter dem Text stehen, und die Symbolleisten brechen in eine zweite Zeile um. Beim Installieren einer Erweiterung (*Load Extension*) und beim Hochladen einer Datenbanksicherung öffnet sich die Dateiauswahl des Smartphones. Andere Benutzer sehen den Tab nicht.

![Die Benutzer im Tab Administration auf einem Smartphone](../images/phone-admin-users.png)

![Die Datenbanksicherungen auf einem Smartphone](../images/phone-admin-backups.png)

<a id="what-is-missing"></a>

## Was fehlt

Das Smartphone kann das, was der Desktop kann, mit diesen Unterschieden:

| Fehlt oder ist anders auf dem Smartphone | Wo du es erledigst |
|---|---|
| Das Kontrollkästchen *Nur Wurzel-Lorebooks* und die Auswahl vieler Lorebook-Einträge, um sie auf einmal zu löschen | Desktop-Layout. |
| Die Befehlsleiste, Tastenkürzel, die Diff-Ansicht eines neu generierten Abschnitts und die Notizen am Rand | Desktop-Layout, sie brauchen eine Tastatur oder einen breiten Bildschirm. |
| Fenster mit vielen Spalten oder zwei Bereichen (die Übersicht der [Zusammenfassungen](books/summaries.md), die Unterhaltung der Beta Readers, der Manga-Generator) sind klein | Sie funktionieren: Im Querformat geht es leichter. |

Alles, was nicht in dieser Liste steht, funktioniert wie am Desktop: Abschnitte generieren, bearbeiten, neu generieren, swipen und verzweigen, Zusammenfassungen und Meta-Zusammenfassungen, Buch-Prompts, der Zweigbaum, Buchsicherungen, Export, Ressourcen, der Papierkorb, Lorebooks und die Administration.

<a id="extensions"></a>

## Erweiterungen

Das Smartphone-Layout hat eigene Klassen, deshalb muss eine Erweiterung es ausdrücklich unterstützen. Die Erweiterungen, die mit Marginalia mitgeliefert werden:

| Erweiterung | Auf dem Smartphone |
|---|---|
| [Arc Outline](extensions/arc-outline.md) | Funktioniert. Der Tab Arcs befindet sich in der Gliederungsschublade. |
| [Author's Note](extensions/authors-note.md) | Funktioniert. Die Notiz befindet sich in der Gliederungsschublade der Geschichte. |
| [Beta Readers](extensions/beta-readers.md) | Funktioniert. Der Tab Beta Readers befindet sich in der Gliederungsschublade; der Platz für die Unterhaltung ist klein, im Querformat geht es leichter. |
| [Book Description Generator](extensions/book-description-generator.md) | Funktioniert. Die Schaltfläche befindet sich am Ende des Tabs Info / Über; der Dialog zeigt die Optionen oberhalb des Ergebnisses. |
| [Chapter Marker](extensions/chapter-marker.md) | Funktioniert. Die Kapiteltitel befinden sich in der Gliederungsschublade. |
| [Character Tracker](extensions/character-tracker.md) | Funktioniert. Der Tab Characters befindet sich in der Gliederungsschublade. |
| [Story Notes](extensions/story-notes.md) | Funktioniert. Der Tab Notes befindet sich in der Gliederungsschublade; der Seitendialog passt auf den Bildschirm, eine lange Seite schreibt sich im Querformat leichter. |
| [Conlang Translator](extensions/conlang-translator.md) | Teilweise. Das Panel unter *Settings → Extension Settings*, der Editor, die Überprüfung und der Assistent funktionieren (das Lexikonraster scrollt seitwärts), ebenso das Tippen auf eine übersetzte Rede im Viewer; die Seite der Geschichte (**Translate dialogs**, **Abschnitte übersetzen (Plansprache)**, der Klick in der Geschichte) wurde auf einem Smartphone nicht ausprobiert, siehe [Einschränkungen](extensions/conlang-translator.md#limits). |
| [Converter](extensions/sillytavern-converter.md) | Funktioniert. Der Tab Converter befindet sich in der Gliederungsschublade; der Bereich des Chats wird mit zwei Tipps gewählt, siehe [Auf dem Smartphone](extensions/sillytavern-converter.md#on-a-phone). |
| [Instruction Exporter](extensions/instruction-exporter.md) | Funktioniert. **Anweisungen exportieren** befindet sich im Einstellungsmenü der Geschichte. |
| [Manga Generator](extensions/manga-generator.md) | Funktioniert. **Manga-Generator** befindet sich im Einstellungsmenü der Geschichte; sein Fenster ist groß, deshalb geht es im Querformat leichter. |
| [Reviewer](extensions/reviewer.md) | Funktioniert. Seine Einträge befinden sich im Menü eines Abschnitts, seine Einstellungen unter *Settings → Extension Settings*. |
| [Side Query](extensions/side-query.md) | Funktioniert. Der Tab Side Query befindet sich in der Gliederungsschublade. |
| [Lore Generator](extensions/lore-generator.md) | Funktioniert. Die Zauberstab-Schaltfläche befindet sich in der Zeile jedes Lorebook-Eintrags; ihr Fenster zeigt den Prompt oberhalb des Ergebnisses. |
| [Lorebook VCS](extensions/lorebook-vcs.md) | Funktioniert. Das Panel des Lorebooks befindet sich unter seiner Zeile *Aktiviert*, die Revisionen eines Eintrags stehen oben in seinem Formular. |
| [Image Generator](extensions/image-generator.md) | Funktioniert. **Bild generieren** befindet sich im Menü eines Abschnitts. |

Erweiterungen aus anderen Quellen verhalten sich auf dem Smartphone möglicherweise anders oder fügen gar nichts hinzu; sie erscheinen dort, wo ihr Autor sie zum Laufen gebracht hat. Wenn eine Erweiterung zu fehlen scheint, prüfe sie im Desktop-Layout. Wie eine Erweiterung das Smartphone unterstützt, steht im [Entwicklerhandbuch](../developer/plugins/extendable.md#the-phone-twins).

<a id="tips"></a>

## Tipps

- Langen Text schreibst du auf dem Smartphone leichter im Querformat. Das Layout bleibt nach dem Drehen das Smartphone-Layout, bis du die Seite neu lädst.
- Wenn du etwas brauchst, das auf dem Smartphone fehlt, drehe das Smartphone auf die Seite und lade neu, oder öffne Marginalia in einem breiteren Fenster; deine Bücher und Einstellungen sind überall dieselben.
- Um Marginalia von einem Smartphone aus zu erreichen, muss es als [Server](getting-started/docker-server.md) laufen: Die [Desktop-App](getting-started/desktop-app.md) lauscht nur auf deinem Computer.
