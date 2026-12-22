---
label: Ein Buch exportieren
order: 55
---

# Ein Buch exportieren

Der Export macht aus der Geschichte eine Datei, die du lesen, drucken, verschicken oder anderswo veröffentlichen kannst. Anders als ein
[Backup](backups.md) enthält er nur den Text, als fertiges Buch.

Exportiert wird nur der [aktive Zweig](branches-and-story-tree.md) – also dieselben Teile, die der Geschichten-Editor zeigt. Um
eine andere Version der Geschichte zu exportieren, wechsle zuerst zu diesem Zweig.

<a id="exporting"></a>

## Exportieren

1. Öffne das Buch und gehe zum Tab **Story**.
2. Öffne das Einstellungsmenü (⚙) in der unteren Leiste und wähle **Geschichte exportieren**.
3. Fülle den Dialog aus und wähle **Exportieren**.
4. Marginalia sammelt die Teile des Zweigs und schreibt die Datei, was bei einem langen Buch einen Moment dauert. Ein Fortschrittsbalken
   zeigt, wie weit es ist.
5. Sobald die Datei fertig ist, bietet ein Dialog sie zum Herunterladen an. Wähle die Schaltfläche **Herunterladen**, um sie zu speichern.

![Der Dialog „Geschichte exportieren“](../../images/export-dialog.png)

| Feld | |
|---|---|
| **Format** | Der Dateityp, siehe unten. |
| **Druckstil** | Nur für die Formate mit Schriften und Farben (HTML, Word, PDF, EPUB). Das Aussehen des Textes, ausgewählt aus den Stilen *für Exporte*: Die Anwendung bringt für jedes dieser Formate einen mit, **HTML-Seite**, **E-Book (EPUB)**, **PDF-Buch** und **Word-Dokument**. Das sind die Looks, die die Exporte schon immer hatten; sie werden von selbst gewählt, wenn du das Format auswählst, und du kannst eigene erstellen, siehe [Druckstile](#print-styles). Der Stil, den du in [Settings → Exports](../account.md#exports) für das Format gewählt hast, ist vorausgewählt. |
| **Dateiname** | Name der heruntergeladenen Datei ohne Endung, die Marginalia selbst anfügt. Beginnt mit dem Namen des Buches. |
| **Buchtitel** | Der Titel in der Datei (Titelseite und Dateieigenschaften). Beginnt mit dem Namen des Buches; wenn du ihn änderst, wird das Buch nicht umbenannt. |
| **Autor** | Beginnt mit deinem vollständigen Namen aus deinem [Konto](../account.md). Leer bedeutet kein Autor. |
| **Ab Nachricht**, **Bis Nachricht** | Welche Teile exportiert werden. Die Teile werden ab 1 in der Reihenfolge der Geschichte gezählt, Teile ohne Text werden nicht mitgezählt. Lass **Bis Nachricht** leer, um bis zum Ende zu exportieren. |
| **Titelseite einfügen** | Beginnt die Datei mit einer ersten Seite, die den Titel und den Autor enthält. |
| **Urheberangabe einfügen** | Beendet die Datei mit einer kurzen Angabe, wer die Worte geschrieben hat: wie viele Wörter du geschrieben hast und wie viele ein Modell erzeugt hat, in Wörtern und Prozent, mit den Modellen. Manche Verlage und Wettbewerbe verlangen sie. Sie wird aus dem [Versionsverlauf](version-history.md) der exportierten Teile berechnet (siehe [Generierten Text hervorheben](story-editor.md#highlighting-generated-text)). Wird für den SillyTavern-Chat nicht angeboten. Der Wortlaut ist eine Vorlage in [Settings → Exports](../account.md#exports). |

![Der fertige Export, bereit zum Herunterladen](../../images/export-download.png)

<a id="formats"></a>

## Formate

| Format | |
|---|---|
| **Nur Text** (`.txt`) | Nur der Text in UTF-8. Formatierungen wie *Kursivschrift* entfallen, Absätze werden durch eine Leerzeile getrennt. |
| **Markdown** (`.md`) | Der Text so, wie er in der Geschichte geschrieben ist, für Editoren wie Obsidian oder Typora, eine statische Website oder ein Repository. Hervorhebungen, Überschriften, Zitate, Listen, Codeblöcke und Szenenwechsel bleiben Markdown. Rohes HTML im Text bleibt so, wie es getippt wurde; das Markdown-Leseprogramm entscheidet, ob es angezeigt wird. |
| **HTML** (`.html`) | Eine Seite mit eingebundenem buchähnlichem Stil, sodass sie in jedem Browser gleich aussieht. Sie lässt sich drucken und braucht keine externen Dateien. |
| **Word-Dokument** (`.docx`) | Lässt sich in Word, LibreOffice und ähnlichen Programmen öffnen. Blocksatz, Titel und Autor sind in den Dateieigenschaften gesetzt. |
| **PDF** (`.pdf`) | A5-Seiten mit eingebetteten Schriften, die lateinischen, griechischen und kyrillischen Text abdecken, sowie eine mitgelieferte japanische Schrift (Noto Sans JP) für Kana, Kanji und japanische Satzzeichen. Text in einer anderen Schrift (nur chinesische Zeichen, Koreanisch, Arabisch) wird nicht dargestellt: Das PDF hat dafür keine Schrift. |
| **EPUB** (`.epub`) | Ein E-Book für E-Reader und Lese-Apps. Lange Bücher werden innerhalb der EPUB in mehrere Dateien aufgeteilt, damit die Lesegeräte schnell bleiben. |
| **HTML für Archive of Our Own** (`.html`) | Zum Veröffentlichen auf AO3, siehe [unten](#for-other-tools). |
| **Markdown mit Front Matter** (`.md`) | Für Generatoren statischer Websites, siehe [unten](#for-other-tools). |
| **SillyTavern-Chat** (`.jsonl`) | Die Geschichte als Chat, siehe [unten](#for-other-tools). |
| **Obsidian-Vault** (`.zip`) | Die Kapitel und das Lorebook als verlinkte Notizen, siehe [unten](#for-other-tools). |
| **LaTeX** (`.zip`) | Ein LaTeX-Projekt des Buches (`main.tex` und die Bilder), siehe [unten](#for-other-tools). |

Der Text der Teile ist Markdown. Hervorhebungen, Überschriften, Zitate, Listen, Codeblöcke und Szenenwechsel (`---`) bleiben in
jedem Format erhalten, das sie darstellen kann. Rohes HTML im Text wird als Text angezeigt und nie ausgeführt.

<a id="footnotes"></a>

## Fußnoten

Eine Fußnote wird im Text eines Teils als `[^1]` an der Stelle der Markierung und `[^1]: the note` in einer eigenen Zeile geschrieben (die Bezeichnung kann ein beliebiges Wort sein). Jedes Format unterstützt sie: **Markdown** behält die Syntax, **HTML**, **EPUB** und **HTML für Archive of Our Own** setzen eine kleine hochgestellte Zahl, die zu den Anmerkungen unter dem Text des Teils verlinkt (AO3 bekommt das einfache Markup, das sein Editor beibehält), **Nur Text** schreibt die Markierung als `[1]` und die Anmerkungen als Zeilen, die mit `[1]` beginnen, nach dem Text des Teils, so wie eine Endnote aussieht. **Word** und **PDF** haben echte Fußnoten: Die Markierung ist eine kleine hochgestellte Zahl, und die Anmerkung steht unten auf derselben Seite in kleinerer Schrift (im PDF unter einem kurzen Strich, und die Seiten werden so umbrochen, bis jede Seite den Platz hat, den ihre Anmerkungen brauchen; Word nummeriert und platziert die Anmerkungen selbst, sodass sie mitwandern, wenn du das Dokument bearbeitest). Auch Erweiterungen können sie nutzen: Die Erweiterung Conlang Translator schreibt das Englische jeder Rede als Fußnote.

<a id="images"></a>

## Bilder

[Bilder](story-editor.md#images) der Teile werden dort platziert, wo ihre Position es vorgibt (nach dem Text, sofern du keinen anderen
Ort gewählt hast), mit ihren Bildunterschriften und in der Breite, die du ihnen gegeben hast (ein Prozentsatz der Textbreite; ohne Breite behält das Bild
seine Größe, auf die Seite verkleinert). Nicht jedes Format kann Text neben ein Bild setzen:

| Format | |
|---|---|
| **HTML**, **EPUB** | Eingebettet (in der Seite oder als Dateien des Buches). Der Text umfließt die Bilder links oder rechts; ein Bild in der Mitte steht zwischen zwei Textspalten. Auf einem schmalen Bildschirm stehen sie über dem Text, und ein Lesegerät ohne Spalten (manche E-Reader) zeigt den ersten Text, das Bild und den Rest untereinander. Bilder, die an einer Stelle nebeneinander stehen, bilden eine Reihe. |
| **Word-Dokument** | Das Bild, das der Text umfließt, steht in einer kleinen Tabelle, die Word an den Rand oder in die Mitte setzt, und Word lässt den Text darum herumlaufen (bei der Mitte auf beiden Seiten, Zeile für Zeile); die Bildunterschrift steht unter dem Bild. Bilder mit einer Breite, die nebeneinander passen, bilden eine Tabellenzeile. |
| **PDF** | Der Text umfließt die Bilder am Rand, die Bildunterschrift wird unter dem Bild gezeichnet. Ein Bild in der Mitte steht zwischen zwei Spalten linksbündigen Textes (ein Streifen, der am Ende einer Seite nicht mehr passt, beginnt auf der nächsten). Bilder mit einer Breite, die nebeneinander passen, bilden eine Reihe. Ein Bild, das für den Rest der Seite zu hoch ist, kommt auf die nächste Seite. |
| **Markdown** | Als `![caption](data:...)`-Bilder in die Datei eingebettet, mit der Bildunterschrift in Kursivschrift darunter, sodass es weiterhin eine einzige Datei ist. Die Position im Text bleibt erhalten; die Breite und der umfließende Text nicht. Nicht jedes Leseprogramm zeigt eingebettete Bilder an (GitHub nicht), und ein Buch mit vielen Bildern hat sehr lange Zeilen. Hänge Bilder daher nur dann an die Teile an, wenn du sie in einem Markdown-Export haben willst. |
| **Nur Text** | An ihrer Stelle im Text mit `[Image]` oder `[Image: caption]` markiert. |
| **HTML für Archive of Our Own** | Mit `[Image: caption]` markiert: AO3 übernimmt Bilder nur aus Links. |
| **Obsidian-Vault** | Im Ordner `Attachments` des Vaults gespeichert und an ihrer Stelle in die Notiz ihres Kapitels eingebettet, mit der Bildunterschrift in Kursivschrift. |
| **LaTeX** | Im Ordner `images` des Projekts gespeichert und an ihrer Stelle in den Text eingebunden (eine Abbildung in der Breite des Bildes, nie breiter als der Text) mit der Bildunterschrift darunter. Der Text umfließt sie nicht. |
| **SillyTavern-Chat** | Weggelassen, ein Chat hat nur Text. |
<a id="for-other-tools"></a>

## Für andere Tools

Diese Formate sind für ein Programm gedacht, das sie einliest, nicht zum Lesen. Sie haben die Auswahl *Druckstil* nicht.

**HTML für Archive of Our Own.** AO3 verlangt den Titel, den Autor und die Kapiteltitel in eigenen Feldern und verwirft, was es nicht kennt (Style-Blöcke, die Seite um den Text herum, Bilder, die keine Links sind). Deshalb hat die Datei keine Titelseite. Öffne sie in einem Browser, um zu sehen, wie das Werk nach dem Einfügen aussehen wird. Jedes Kapitel (ein Abschnitt, der mit einer Überschrift beginnt, und die Abschnitte danach bis zur nächsten Überschrift) hat seinen Titel über zwei Kommentaren, `BEGIN chapter N` und `END chapter N`: Kopiere, was dazwischen steht, in den HTML-Editor des Kapitels auf AO3 und den Titel in dessen Titelfeld. Der Text ist sauberes HTML ohne Zeilenumbrüche zwischen den Tags, weil AO3 jeden Zeilenumbruch in ein `<br>` verwandelt.

**Markdown mit Front Matter.** Dasselbe Markdown wie beim Format *Markdown*, aber die Datei beginnt statt mit einer Titelseite mit einem YAML-Block (`title`, `author`, `lang`, `date` des Exports), den Jekyll, Hugo, Eleventy und ähnliche Generatoren lesen. **Titelseite einfügen** hat darauf keine Wirkung. Der Block ist eine Vorlage, die du unter [Settings → Exports](../account.md#exports) ändern kannst (`{{title}}`, `{{author}}`, `{{language}}`, `{{exportDate}}`; der Titel und der Autor sind bereits für die Verwendung in doppelten Anführungszeichen maskiert).

**SillyTavern-Chat.** Eine JSON-Lines-Datei, die der Chat-Import von SillyTavern liest: Die Figur trägt den Namen des Buches, und du bist der Autor. Jeder Abschnitt der Geschichte ist eine Nachricht der Figur (der Text), und wenn der Abschnitt mit Anweisungen geschrieben wurde, stehen diese davor als deine Nachricht. Das Reasoning des Modells, falls der Abschnitt eines hat, bleibt als Reasoning der Nachricht erhalten. Die Titelseite gilt hier nicht.

**Obsidian-Vault.** Eine ZIP-Datei mit einem Ordner, der nach dem Buch benannt ist; entpacke sie und öffne den Ordner als Vault. Sie enthält eine Notiz mit dem Namen des Buches (das Front Matter, die Titelseite und die Listen der Kapitel und des Lore), eine Notiz für jedes Kapitel in `Chapters` (mit Links zum vorherigen und zum nächsten Kapitel), eine Notiz für jeden aktivierten Eintrag des [Lorebooks](../lorebooks/index.md) des Buches und seiner Unter-Lorebooks in `Lore/<lorebook>` (die Tags des Eintrags sind die Tags der Notiz, sein Kommentar ist ein Callout) und die Bilder in `Attachments`. In jeder Notiz ist die erste Erwähnung des Namens eines Eintrags (ein Name mit mindestens drei Zeichen, ganze Wörter, in genau dieser Schreibweise) ein Link zu seiner Notiz, sodass die Graphansicht zeigt, welcher Eintrag in welchem Kapitel vorkommt. Ein Abschnitt mit einer Überschrift beginnt ein Kapitel; Abschnitte vor der ersten Überschrift bilden die Notiz *Anfang* (oder *Geschichte*, wenn das Buch keine Überschriften hat). Das Front Matter und die Titelseite sind Vorlagen, die du unter [Settings → Exports](../account.md#exports) ändern kannst.

**LaTeX.** Eine ZIP-Datei mit einem Ordner, der nach dem Buch benannt ist. `main.tex` ist ein `book`, das sich mit `pdflatex`, `xelatex` oder `lualatex` kompilieren lässt, und die Bilder der Abschnitte liegen in `images`. Die Titelseite ist ein `titlepage`, das aus der [Titelseiten-Vorlage](../account.md#exports) erstellt wird. Die oberste Überschriftsebene der Geschichte ist ein Kapitel, die nächste Ebene ein Abschnitt und so weiter; sie sind nicht nummeriert (eine Geschichte benennt ihre Kapitel selbst), werden aber in einem Inhaltsverzeichnis aufgeführt. Hervorhebungen, Zitate, Listen, Codeblöcke und Szenenwechsel werden zu dem, was sie in LaTeX sind, die Fußnoten sind echte Fußnoten, Zeichen, die für LaTeX eine Bedeutung haben, werden als Text geschrieben, und die Sprache des Buches bestimmt die Silbentrennung (`babel`), wenn sie zu den gängigen gehört. Ein Buch mit japanischem, chinesischem oder koreanischem Text braucht `xelatex` oder `lualatex` (`pdflatex` bricht mit einer Meldung ab): Die Datei lädt dafür `xeCJK` oder `luatexja`, und mit `xelatex` legst du eine Schrift fest, die deine Zeichen enthält (die Zeile, die du ändern musst, steht im Kommentar darüber, zum Beispiel `\setCJKmainfont{Noto Serif CJK JP}`); sonst wird nur die chinesische Schrift verwendet, die mit `xeCJK` mitgeliefert wird. Lade die ZIP-Datei zu [Overleaf](https://www.overleaf.com) hoch oder entpacke sie und führe `pdflatex main.tex` aus (zweimal, für das Inhaltsverzeichnis). Der Druckstil gilt hier nicht: Das Aussehen ist das der Klasse; ändere es in der Präambel von `main.tex`.

<a id="print-styles"></a>

## Druckstile

Der Export verwendet die Textstile aus [Settings → Styles](../account.md#styles), die mit **For exports** markiert sind. Stile sind entweder für Bücher (die Geschichte und der Reader) oder für Exporte: Das Menü *Stile für Text ändern* und der Reader zeigen nur die erste Art, der Export-Dialog nur die zweite. Die vier eingebauten Stile sind die Erscheinungsbilder der Formate; mit **Duplizieren** kopierst du einen davon (oder einen Buchstil und setzt das Häkchen bei **For exports**), um deinen eigenen zu erstellen, zum Beispiel den Buchstil für Papier. Der Stil wird für Papier umgerechnet: Farben, die vom Theme der Anwendung abhängen (der helle Text des dunklen Themes), werden für eine weiße Seite zu den dunklen.

| Format | Was der Stil liefert |
|---|---|
| **HTML** | Das gesamte Stylesheet des Stils, einschließlich des **custom CSS**, der **drop caps**, der Textbreite und des Hintergrunds; die Titelseite und das Inhaltsverzeichnis behalten das Aussehen des Formats. |
| **EPUB** | Das Stylesheet des Stils ohne das custom CSS (nicht alle E-Reader verstehen es; manche Reader setzen außerdem eigene Schriften und Größen). |
| **PDF** | Die Schriftfamilie (Serif, Sans oder Monospace der eingebetteten Schriften, ausgewählt aus dem Font-Stack), Größe, Zeilenhöhe, Ausrichtung, der Abstand zwischen Absätzen, der Einzug der ersten Zeile, die **background color** der Seite (die ganze Seite, auch die Titelseite), die Farben von Text, Kursivem, Fettem, Zitaten, Überschriften und Szenenwechsel, die Ausrichtung und Größe der Überschriften und das Symbol des Szenenwechsels. |
| **Word-Dokument** | Dasselbe wie beim PDF, nur mit der im Stil genannten Schrift (Word zeigt seine eigene, wenn sie auf dem Computer fehlt) statt der eingebetteten. Der Hintergrund ist die Farbe der Seite: Word zeigt sie auf dem Bildschirm an, druckt sie aber nicht, wenn *Print background colors and images* in den Druckoptionen nicht aktiviert ist. |

Drop Caps, das custom CSS (PDF, Word, EPUB), Kapitälchen in Überschriften und die Textbreite werden in den PDF- und Word-Dateien nicht umgesetzt.

<a id="title-page-template"></a>

## Titelseiten-Vorlage

Die Titelseite wird aus einer Vorlage erstellt, einer für jedes Format. Ändere sie unter [Settings → Exports](../account.md#exports): Die Vorlage ist Markdown mit `{{title}}` (der Buchtitel des Dialogs) und `{{author}}`, zum Beispiel `## {{title}}` und einer Zeile `written by {{author}}`. Standard ist der Titel als Überschrift und der Autor in Kursivschrift.

Dieselben Vorlagen (die Titelseite, das Front Matter, die Urheberschaftserklärung) lassen sich **für ein Buch oder für einen Ordner** ändern: Im Tab *Prompts* des Buches und im Ordnerfenster hat die **Einstellungen der Erweiterung** ein Panel für jedes Exportformat, mit einem Feld für jede seiner Vorlagen. Zuerst wird die Version des Buches selbst verwendet, sonst die des nächstgelegenen Ordners darüber, sonst deine aus *Settings → Exports*, sonst der Standard, sodass eine Reihe ihre eigene Titelseite haben kann. Ein leeres Feld wird geerbt und zeigt an, von wo.
<a id="table-of-contents"></a>

## Inhaltsverzeichnis

Wenn der Text Kapitel enthält, erhält die Datei nach der Titelseite ein Inhaltsverzeichnis. Ein Kapitel ist ein Teil der
Geschichte, der eine Markdown-Überschrift enthält (eine Zeile, die mit `#` beginnt, z. B. `# Chapter 3: The Harbour`) – dieselbe Regel, die das
Plugin [Chapter Marker](../extensions/chapter-marker.md) in der Seitenleiste der Geschichte verwendet. Die erste Überschrift eines Teils ist sein Titel, Teile
ohne Überschrift gehören zum davorliegenden Kapitel. Eine Geschichte ohne Überschrift hat kein Inhaltsverzeichnis.

Die Wörter, die der Export selbst hinzufügt, etwa der Titel des Inhaltsverzeichnisses, stehen in der Sprache des Buchs (in den
Einstellungen des Buchs festgelegt), nicht in der Sprache der Oberfläche; für eine Sprache, für die die Anwendung keine Texte hat, wird Englisch verwendet.

![Die Titelseite und das Inhaltsverzeichnis eines exportierten PDFs](../../images/export-result.png)

In PDF, Word und EPUB beginnt jedes Kapitel auf einer neuen Seite. Auch die Titelseite und das Inhaltsverzeichnis sind jeweils
eigene Seiten.

Die Einträge sind Links zu den Kapiteln:

| Format | |
|---|---|
| **HTML** | Links zu den Kapiteln der Seite. |
| **PDF** | Anklickbare Einträge mit der Seite des Kapitels; die Kapitel stehen außerdem in der Gliederung (den Lesezeichen), die dein PDF-Reader neben den Seiten anzeigt. |
| **EPUB** | Das Inhaltsverzeichnis des Readers, das zugleich eine Seite des Buchs nach der Titelseite ist. |
| **Word-Dokument** (`.docx`) | Anklickbare Einträge mit der Seite des Kapitels. Word fragt beim Öffnen der Datei, ob die Felder aktualisiert werden sollen; antworte mit **Ja**, um die Seitenzahlen einzutragen (LibreOffice trägt sie von selbst ein). Es ist eine Liste von Links und kein Word-Inhaltsverzeichnisfeld. |
| **Markdown** | Kein Inhaltsverzeichnis. Die Kapitelüberschriften bleiben im Text, und die meisten Markdown-Editoren erstellen daraus eine Gliederung. |
| **Nur Text** | Kein Inhaltsverzeichnis. |

<a id="page-numbers"></a>

## Seitenzahlen

Die PDF- und Word-Dateien haben die Seitenzahl in der Fußzeile jeder Seite außer der Titelseite. Die Zahl entspricht der
Position der Seite in der Datei: Die Titelseite ist also Seite 1, und die erste Seite danach ist Seite 2. Die anderen Formate
haben keine eigenen Seiten.

<a id="the-title-page"></a>

## Die Titelseite

Mit **Titelseite einfügen** beginnt die Datei mit dem Buchtitel und dem Autor auf einer eigenen Seite. Die Seite wird aus einer
eingebauten Vorlage (`DEFAULT_EXPORT_HEADER_TEMPLATE`) erzeugt, die in der Anwendung noch nicht bearbeitet werden kann.

<a id="good-to-know"></a>

## Gut zu wissen

- Der Export ist eine Momentaufnahme des Zweigs in dem Moment, in dem du **Exportieren** wählst. Teile, die danach generiert oder bearbeitet werden, sind nicht in der
  Datei.
- Die exportierte Datei wird nur so lange aufbewahrt, bis du den Download-Dialog schließt. Exportiere noch einmal, wenn du sie später brauchst.
- Zusammenfassungen, Lorebooks, Anweisungen und das Reasoning des Modells werden nicht exportiert, nur der Text und die Bilder der Teile. Um
  alles zu sichern, erstelle ein [Backup](backups.md).
