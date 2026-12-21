---
label: Ein Buch exportieren
order: 55
---

# Ein Buch exportieren

Beim Export wird aus der Geschichte eine Datei, die du lesen, drucken, verschicken oder anderswo veröffentlichen kannst. Anders als ein
[Backup](backups.md) enthält sie nur den Text, als fertiges Buch.

Exportiert wird nur der [aktive Zweig](branches-and-story-tree.md) – dieselben Teile, die der Geschichtseditor anzeigt. Um eine andere
Version der Geschichte zu exportieren, wechsle zuerst zu diesem Zweig.

<a id="exporting"></a>

## Exportieren

1. Öffne das Buch und gehe zum Tab **Geschichte**.
2. Öffne das Einstellungsmenü (⚙) in der unteren Leiste und wähle **Geschichte exportieren**.
3. Fülle den Dialog aus und wähle **Exportieren**.
4. Marginalia sammelt die Teile des Zweigs und schreibt die Datei, was bei einem langen Buch einen Moment dauert. Ein Fortschrittsbalken
   zeigt, wie weit der Vorgang ist.
5. Sobald die Datei fertig ist, bietet ein Dialog sie zum Herunterladen an. Wähle die Schaltfläche **Herunterladen**, um sie zu speichern.

![Der Dialog zum Exportieren der Geschichte](../../images/export-dialog.png)

| Feld | |
|---|---|
| **Format** | Der Dateityp, siehe unten. |
| **Druckstil** | Nur für die Formate, die Schriften und Farben haben (HTML, Word, PDF, EPUB). Das Aussehen des Textes, ausgewählt aus den Stilen *für Exporte*: Die Anwendung bringt für jedes dieser Formate einen mit, **HTML-Seite**, **E-Book (EPUB)**, **PDF-Buch** und **Word-Dokument**. Das ist das Aussehen, das die Exporte schon immer hatten, und es wird von selbst gewählt, wenn du das Format auswählst. Du kannst auch eigene Stile erstellen, siehe [Druckstile](#print-styles). Vorausgewählt ist der Stil, den du unter [Einstellungen → Exporte](../account.md#exports) für das Format festgelegt hast. |
| **Dateiname** | Name der heruntergeladenen Datei ohne die Endung, die Marginalia anhängt. Zu Beginn der Name des Buches. |
| **Buchtitel** | Der Titel in der Datei (Titelseite und Dateieigenschaften). Zu Beginn der Name des Buches; eine Änderung benennt das Buch nicht um. |
| **Autor** | Zu Beginn dein vollständiger Name aus deinem [Konto](../account.md). Leer bedeutet kein Autor. |
| **Ab Nachricht**, **Bis Nachricht** | Welche Teile exportiert werden. Die Teile werden ab 1 in der Reihenfolge der Geschichte gezählt, Teile ohne Text zählen nicht mit. Lass **Bis Nachricht** leer, um bis zum Ende zu exportieren. |
| **Titelseite einfügen** | Beginnt die Datei mit einer ersten Seite, auf der Titel und Autor stehen. |
| **Urheberangabe einfügen** | Beendet die Datei mit einer kurzen Angabe dazu, wer die Wörter geschrieben hat: wie viele Wörter du geschrieben hast und wie viele ein Modell erzeugt hat, in Wörtern und Prozent, mit den Modellen. Manche Verlage und Wettbewerbe verlangen das. Die Angabe wird aus dem [Versionsverlauf](version-history.md) der exportierten Teile ermittelt (siehe [Generierten Text hervorheben](story-editor.md#highlighting-generated-text)). Für den SillyTavern-Chat nicht verfügbar. Der Wortlaut ist eine Vorlage unter [Einstellungen → Exporte](../account.md#exports). |

![Der fertige Export, bereit zum Herunterladen](../../images/export-download.png)

<a id="formats"></a>

## Formate

| Format | |
|---|---|
| **Nur Text** (`.txt`) | Nur der Text in UTF-8. Formatierungen wie *Kursivschrift* entfallen, Absätze werden durch eine Leerzeile getrennt. |
| **Markdown** (`.md`) | Der Text, wie er in der Geschichte geschrieben ist, für Editoren wie Obsidian oder Typora, eine statische Website oder ein Repository. Hervorhebungen, Überschriften, Zitate, Listen, Codeblöcke und Szenenwechsel bleiben Markdown. Rohes HTML im Text bleibt wie eingegeben, der Markdown-Reader entscheidet, ob er es anzeigt. |
| **HTML** (`.html`) | Eine einzelne Seite mit eingebautem buchähnlichem Stil, sodass sie in jedem Browser gleich aussieht. Sie lässt sich drucken und hat keine externen Dateien. |
| **Word-Dokument** (`.docx`) | Lässt sich in Word, LibreOffice und ähnlichen Programmen öffnen. Text im Blocksatz, Titel und Autor sind in den Dateieigenschaften eingetragen. |
| **PDF** (`.pdf`) | A5-Seiten mit eingebetteten Schriften, die lateinischen, griechischen und kyrillischen Text abdecken, und einer mitgelieferten japanischen Schrift (Noto Sans JP) für Kana, Kanji und japanische Satzzeichen. Text in anderen Schriftsystemen (rein chinesische Zeichen, Koreanisch, Arabisch) wird nicht dargestellt: Das PDF hat keine Schrift dafür. |
| **EPUB** (`.epub`) | Ein E-Book für E-Reader und Lese-Apps. Lange Bücher werden innerhalb des EPUB auf mehrere Dateien aufgeteilt, damit die Reader schnell bleiben. |
| **HTML für Archive of Our Own** (`.html`) | Zum Veröffentlichen auf AO3, siehe [unten](#for-other-tools). |
| **Markdown mit Front Matter** (`.md`) | Für Generatoren statischer Websites, siehe [unten](#for-other-tools). |
| **SillyTavern-Chat** (`.jsonl`) | Die Geschichte als Chat, siehe [unten](#for-other-tools). |
| **Obsidian-Vault** (`.zip`) | Die Kapitel und das Lorebook als verknüpfte Notizen, siehe [unten](#for-other-tools). |
| **LaTeX** (`.zip`) | Ein LaTeX-Projekt des Buches (`main.tex` und die Bilder), siehe [unten](#for-other-tools). |

Der Text der Teile ist Markdown. Hervorhebungen, Überschriften, Zitate, Listen, Codeblöcke und Szenenwechsel (`---`) bleiben in
jedem Format erhalten, das sie darstellen kann. Rohes HTML im Text wird als Text angezeigt und nie ausgeführt.

<a id="footnotes"></a>

## Fußnoten

Eine Fußnote wird im Text eines Teils als `[^1]` an der Stelle des Fußnotenzeichens geschrieben und als `[^1]: the note` in einer eigenen Zeile (die Bezeichnung kann ein beliebiges Wort sein). Jedes Format kennt sie: **Markdown** behält die Syntax bei, **HTML**, **EPUB** und **HTML für Archive of Our Own** setzen eine kleine hochgestellte Zahl, die auf die Anmerkungen unter dem Text des Teils verlinkt (AO3 erhält das schlichte Markup, das sein Editor beibehält), **Nur Text** schreibt das Zeichen als `[1]` und die Anmerkungen als Zeilen, die mit `[1]` beginnen, nach dem Text des Teils, so wie eine Endnote aussieht. **Word** und **PDF** haben echte Fußnoten: Das Zeichen ist eine kleine hochgestellte Zahl, und die Anmerkung steht unten auf derselben Seite in kleinerer Schrift (im PDF unter einer kurzen Linie, und die Seiten werden so umbrochen, dass jede Seite den Platz hat, den ihre Anmerkungen brauchen; Word nummeriert und platziert die Anmerkungen selbst, sodass sie mitwandern, wenn du das Dokument bearbeitest). Auch Erweiterungen können sie nutzen: Die Erweiterung Conlang Translator schreibt die englische Fassung jeder Rede als Fußnote.

<a id="images"></a>

## Bilder

[Bilder](story-editor.md#images) der Teile werden dort platziert, wo ihre Position es vorgibt (nach dem Text, sofern du keine andere
Stelle gewählt hast), mit ihren Bildunterschriften, in der Breite, die du ihnen gegeben hast (ein Prozentsatz der Textbreite; ohne Breite behält das Bild
seine Größe und wird nur auf die Seite verkleinert). Nicht jedes Format kann Text neben ein Bild setzen:

| Format | |
|---|---|
| **HTML**, **EPUB** | Eingebettet (in der Seite oder als Dateien des Buches). Der Text umfließt die Bilder links oder rechts; ein Bild in der Mitte steht zwischen zwei Textspalten. Auf schmalen Bildschirmen stehen sie über dem Text, und ein Reader ohne Spalten (manche E-Reader) zeigt den ersten Text, das Bild und den Rest untereinander. Bilder, die an einer Stelle nebeneinander liegen, stehen in einer Reihe. |
| **Word-Dokument** | Das Bild, das der Text umfließt, befindet sich in einer kleinen Tabelle, die Word an der Seite oder in der Mitte platziert, und Word lässt den Text darum herumfließen (in der Mitte auf beiden Seiten, Zeile für Zeile); die Bildunterschrift steht unter dem Bild. Bilder mit einer Breite, die nebeneinander passen, bilden eine Tabellenzeile. |
| **PDF** | Der Text umfließt die Bilder an der Seite, die Bildunterschrift wird unter das Bild gesetzt. Ein Bild in der Mitte steht zwischen zwei Spalten linksbündigen Textes (ein Block, der nicht mehr ans Ende einer Seite passt, beginnt auf der nächsten). Bilder mit einer Breite, die nebeneinander passen, bilden eine Reihe. Ein Bild, das für den Rest der Seite zu hoch ist, kommt auf die nächste Seite. |
| **Markdown** | In die Datei als `![caption](data:...)`-Bilder eingebettet, mit der Bildunterschrift kursiv darunter, sodass es bei einer einzigen Datei bleibt. Die Position im Text bleibt erhalten; die Breite und der umfließende Text nicht. Nicht jeder Reader zeigt eingebettete Bilder an (GitHub nicht), und ein Buch mit vielen Bildern hat sehr lange Zeilen. Hänge den Teilen also nur dann Bilder an, wenn du sie in einem Markdown-Export haben willst. |
| **Nur Text** | An ihrer Stelle im Text mit `[Image]` oder `[Image: caption]` gekennzeichnet. |
| **HTML für Archive of Our Own** | Mit `[Image: caption]` gekennzeichnet: AO3 übernimmt Bilder nur von Links. |
| **Obsidian-Vault** | Im Ordner `Attachments` des Vaults gespeichert und an ihrer Stelle in die Notiz ihres Kapitels eingebettet, mit der Bildunterschrift kursiv. |
| **LaTeX** | Im Ordner `images` des Projekts gespeichert und an ihrer Stelle in den Text eingebunden (eine Abbildung in der Breite des Bildes, nie breiter als der Text), mit der Bildunterschrift darunter. Der Text umfließt sie nicht. |
| **SillyTavern-Chat** | Ausgelassen, ein Chat hat nur Text. |
<a id="for-other-tools"></a>

## Für andere Werkzeuge

Diese Formate sind für ein Werkzeug gemacht, das sie einliest, nicht zum Lesen. Sie haben die Auswahl *Druckstil* nicht.

**HTML für Archive of Our Own.** AO3 fragt Titel, Autor und Kapiteltitel in eigenen Feldern ab und verwirft, was es nicht kennt (Stilblöcke, die Seite um den Text herum, Bilder, die keine Links sind), deshalb hat die Datei keine Titelseite. Öffne sie in einem Browser, um das Werk so zu sehen, wie es nach dem Einfügen aussehen wird. Bei jedem Kapitel (ein Teil, der mit einer Überschrift beginnt, und die folgenden Teile bis zur nächsten Überschrift) steht der Titel über zwei Kommentaren, `BEGIN chapter N` und `END chapter N`: Kopiere, was dazwischen steht, in den HTML-Editor des Kapitels auf AO3 und den Titel in dessen Titelfeld. Der Text ist sauberes HTML ohne Zeilenumbrüche zwischen den Tags, weil AO3 aus jedem Zeilenumbruch ein `<br>` macht.

**Markdown mit Front Matter.** Dasselbe Markdown wie beim Format *Markdown*, nur beginnt die Datei anstelle einer Titelseite mit einem YAML-Block (`title`, `author`, `lang`, `date` des Exports), den Jekyll, Hugo, Eleventy und ähnliche Generatoren lesen; **Titelseite einfügen** hat darauf keine Wirkung. Der Block ist eine Vorlage, die du unter [Settings → Exports](../account.md#exports) ändern kannst (`{{title}}`, `{{author}}`, `{{language}}`, `{{exportDate}}`; Titel und Autor sind bereits für die Verwendung innerhalb doppelter Anführungszeichen maskiert).

**SillyTavern-Chat.** Eine JSON-Lines-Datei, die der Chat-Import von SillyTavern liest: Der Charakter ist nach dem Buch benannt, und du bist der Autor. Jeder Teil der Geschichte ist eine Nachricht des Charakters (der Text), und wenn der Teil mit Anweisungen geschrieben wurde, stehen diese davor als deine Nachricht. Die Überlegungen des Modells werden, falls der Teil welche hat, als Überlegungen der Nachricht beibehalten. Die Titelseite gilt hier nicht.

**Obsidian-Vault.** Eine ZIP-Datei mit einem nach dem Buch benannten Ordner; entpacke sie und öffne den Ordner als Vault. Er enthält eine nach dem Buch benannte Notiz (die Front Matter, die Titelseite und die Listen der Kapitel und der Lore), eine Notiz für jedes Kapitel in `Chapters` (mit Links zum vorherigen und nächsten Kapitel), eine Notiz für jeden aktivierten Eintrag des [Lorebooks](../lorebooks/index.md) des Buches und seiner untergeordneten Lorebooks in `Lore/<lorebook>` (die Tags des Eintrags sind die Tags der Notiz, sein Kommentar ist ein Callout) und die Bilder in `Attachments`. In jeder Notiz ist die erste Erwähnung des Namens eines Eintrags (ein Name aus mindestens drei Zeichen, ganze Wörter, in derselben Schreibweise) ein Link auf dessen Notiz, sodass die Graphansicht zeigt, welcher Eintrag in welchem Kapitel vorkommt. Ein Teil mit einer Überschrift beginnt ein Kapitel; Teile vor der ersten Überschrift bilden die Notiz *Anfang* (oder *Geschichte*, wenn das Buch keine Überschriften hat). Die Front Matter und die Titelseite sind Vorlagen, die du unter [Settings → Exports](../account.md#exports) ändern kannst.

**LaTeX.** Eine ZIP-Datei mit einem nach dem Buch benannten Ordner. `main.tex` ist ein `book`, das sich mit `pdflatex`, `xelatex` oder `lualatex` kompilieren lässt, und die Bilder der Teile liegen in `images`. Die Titelseite ist eine `titlepage`, die aus der [Vorlage für die Titelseite](../account.md#exports) erzeugt wird. Die oberste Überschriftenebene der Geschichte wird zum Kapitel, die nächste Ebene zum Abschnitt und so weiter; sie werden nicht nummeriert (eine Geschichte benennt ihre Kapitel selbst), aber in einem Inhaltsverzeichnis aufgeführt. Hervorhebungen, Zitate, Listen, Codeblöcke und Szenenwechsel werden zu dem, was sie in LaTeX sind, die Fußnoten sind echte Fußnoten, die Zeichen, die für LaTeX eine Bedeutung haben, werden als Text geschrieben, und die Sprache des Buches bestimmt die Silbentrennung (`babel`), wenn es eine der gängigen ist. Ein Buch mit japanischem, chinesischem oder koreanischem Text braucht `xelatex` oder `lualatex` (`pdflatex` bricht mit einer Meldung ab): Die Datei lädt dafür `xeCJK` oder `luatexja`, und mit `xelatex` legst du eine Schrift fest, die deine Zeichen enthält (die zu ändernde Zeile steht im Kommentar darüber, zum Beispiel `\setCJKmainfont{Noto Serif CJK JP}`), andernfalls wird nur die chinesische Schrift verwendet, die mit `xeCJK` mitgeliefert wird. Lade die ZIP-Datei bei [Overleaf](https://www.overleaf.com) hoch oder entpacke sie und führe `pdflatex main.tex` aus (zweimal, für das Inhaltsverzeichnis). Der Druckstil gilt hier nicht: Das Aussehen ist das der Klasse, ändere es in der Präambel von `main.tex`.

<a id="print-styles"></a>

## Druckstile

Der Export verwendet die Textstile aus [Settings → Styles](../account.md#styles), die als **For exports** markiert sind. Stile sind entweder für Bücher (die Geschichte und den Reader) oder für Exporte: Das Menü *Stile für Text ändern* und der Reader zeigen nur die erste Art, der Exportdialog nur die zweite. Die vier mitgelieferten Stile sind das Aussehen der Formate; **Duplizieren** einen davon (oder einen Buchstil, und setze den Haken bei **For exports**), um einen eigenen zu erstellen, zum Beispiel den Buchstil auf Papier. Der Stil wird für Papier berechnet: Farben, die vom Design der Anwendung abhängen (der helle Text des dunklen Designs), werden zu den dunklen für eine weiße Seite.

| Format | Was der Stil liefert |
|---|---|
| **HTML** | Das gesamte Stylesheet des Stils, einschließlich des **custom CSS**, der **drop caps**, der Textbreite und des Hintergrunds; die Titelseite und das Inhaltsverzeichnis behalten das Aussehen des Formats. |
| **EPUB** | Das Stylesheet des Stils ohne das eigene CSS (nicht alle E-Reader verstehen es; manche Reader legen auch eigene Schriften und Größen fest). |
| **PDF** | Die Schriftfamilie (Serifen-, serifenlose oder Festbreitenschrift der eingebetteten Schriften, ausgewählt aus dem Font-Stack), Größe, Zeilenhöhe, Ausrichtung, den Abstand zwischen Absätzen, den Erstzeileneinzug, die **background color** der Seite (die ganze Seite, auch die Titelseite), die Farben von Text, Kursivem, Fettem, Zitaten, Überschriften und Szenenwechsel, die Ausrichtung und Größe der Überschriften und das Symbol des Szenenwechsels. |
| **Word-Dokument** | Dasselbe wie beim PDF, aber mit der im Stil genannten Schrift (Word zeigt eine eigene an, wenn sie auf dem Computer fehlt) anstelle der eingebetteten. Der Hintergrund ist die Farbe der Seite: Word zeigt sie auf dem Bildschirm an, druckt sie aber nur, wenn *Print background colors and images* in den Druckoptionen aktiviert ist. |

Drop Caps, das eigene CSS (PDF, Word, EPUB), Kapitälchen in Überschriften und die Textbreite werden in den PDF- und Word-Dateien nicht umgesetzt.

<a id="title-page-template"></a>

## Vorlage für die Titelseite

Die Titelseite wird aus einer Vorlage erzeugt, eine für alle Formate. Ändere sie unter [Settings → Exports](../account.md#exports): Die Vorlage ist Markdown mit `{{title}}` (der Buchtitel aus dem Dialog) und `{{author}}`, zum Beispiel `## {{title}}` und eine Zeile `written by {{author}}`. Standardmäßig steht dort der Titel als Überschrift und der Autor kursiv.

Dieselben Vorlagen (die Titelseite, die Front Matter, die Erklärung zur Urheberschaft) lassen sich **für ein einzelnes Buch oder für einen Ordner** ändern: Im Tab *Prompts* des Buches und im Ordnerfenster gibt es unter **Einstellungen der Erweiterung** für jedes Exportformat ein Panel mit einem Feld für jede seiner Vorlagen. Zuerst wird die eigene Version des Buches verwendet, sonst die des nächstgelegenen Ordners darüber, sonst deine aus *Settings → Exports*, sonst die Standardvorlage, sodass eine Reihe ihre eigene Titelseite haben kann. Ein leeres Feld wird geerbt und gibt an, von wo.
<a id="table-of-contents"></a>

## Inhaltsverzeichnis

Wenn der Text Kapitel enthält, bekommt die Datei nach der Titelseite ein Inhaltsverzeichnis. Ein Kapitel ist ein Teil der
Geschichte, der eine Markdown-Überschrift enthält (eine Zeile, die mit `#` beginnt, z. B. `# Chapter 3: The Harbour`) – dieselbe Regel, die das
Plugin [Chapter Marker](../extensions/chapter-marker.md) in der Seitenleiste der Geschichte verwendet. Die erste Überschrift eines Teils ist sein Titel, Teile
ohne Überschrift gehören zum Kapitel davor. Eine Geschichte ganz ohne Überschrift hat kein Inhaltsverzeichnis.

Die Wörter, die der Export selbst hinzufügt, etwa der Titel des Inhaltsverzeichnisses, sind in der Sprache des Buchs (festgelegt in
den Einstellungen des Buchs), nicht in der Sprache der Oberfläche; für eine Sprache, für die die Anwendung keine Texte hat, wird Englisch verwendet.

![Die Titelseite und das Inhaltsverzeichnis eines exportierten PDFs](../../images/export-result.png)

In PDF, Word und EPUB beginnt jedes Kapitel auf einer neuen Seite. Auch die Titelseite und das Inhaltsverzeichnis sind eigene
Seiten.

Die Einträge sind Links zu den Kapiteln:

| Format | |
|---|---|
| **HTML** | Links zu den Kapiteln der Seite. |
| **PDF** | Anklickbare Einträge mit der Seite des Kapitels, und die Kapitel stehen außerdem in der Gliederung (den Lesezeichen), die dein PDF-Reader neben den Seiten anzeigt. |
| **EPUB** | Das Inhaltsverzeichnis des Readers, das zugleich eine Seite des Buchs nach der Titelseite ist. |
| **Word-Dokument** (`.docx`) | Anklickbare Einträge mit der Seite des Kapitels. Word fragt beim Öffnen der Datei, ob die Felder aktualisiert werden sollen; antworte mit **Ja**, damit die Seitenzahlen eingetragen werden (LibreOffice trägt sie selbst ein). Es handelt sich um eine Liste von Links und nicht um ein Word-Feld für ein Inhaltsverzeichnis. |
| **Markdown** | Kein Inhaltsverzeichnis. Die Kapitelüberschriften bleiben im Text, und die meisten Markdown-Editoren erstellen daraus eine Gliederung. |
| **Nur Text** | Kein Inhaltsverzeichnis. |

<a id="page-numbers"></a>

## Seitenzahlen

Die PDF- und Word-Dateien haben in der Fußzeile jeder Seite außer der Titelseite die Seitenzahl. Die Zahl ist die
Position der Seite in der Datei, die Titelseite ist also Seite 1 und die erste Seite danach Seite 2. Die anderen Formate
haben keine eigenen Seiten.

<a id="the-title-page"></a>

## Die Titelseite

Mit **Titelseite einfügen** beginnt die Datei mit dem Buchtitel und dem Autor auf einer eigenen Seite. Die Seite wird
aus einer eingebauten Vorlage (`DEFAULT_EXPORT_HEADER_TEMPLATE`) erzeugt, die sich in der Anwendung noch nicht bearbeiten lässt.

<a id="good-to-know"></a>

## Gut zu wissen

- Der Export ist eine Momentaufnahme des Zweigs zu dem Zeitpunkt, an dem du **Exportieren** wählst. Teile, die danach generiert oder bearbeitet werden, sind nicht in
  der Datei enthalten.
- Die exportierte Datei wird nur so lange aufbewahrt, bis du den Download-Dialog schließt. Exportiere erneut, wenn du sie später brauchst.
- Zusammenfassungen, Lorebooks, Anweisungen und die Überlegungen des Modells werden nicht exportiert, nur der Text und die Bilder der Teile. Um
  alles zu sichern, erstelle ein [Backup](backups.md).
