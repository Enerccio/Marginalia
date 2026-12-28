---
label: Konto & Einstellungen
order: 920
icon: person
---

# Konto & Einstellungen

Alles, was du in Marginalia anlegst, gehört zu deinem Konto: Bücher, Lorebooks, Tags, Inferenzanbieter, Protokolle und Einstellungen. Andere Benutzer sehen sie nicht (außer Bücher, die du [veröffentlichst](books/publishing.md)), und du siehst ihre nicht.

<a id="your-account"></a>

## Dein Konto

Die Schaltflächen am unteren Rand des Arbeitsbereichs:

| Schaltfläche | |
|---|---|
| **Sprache** | Die Sprache der Benutzeroberfläche, siehe [Sprache](#language). |
| Sonnen-/Mond-Schaltfläche | Neben der Sprache: wechselt zwischen dem dunklen und dem hellen Design, siehe [Design](#theme). |
| **Passwort ändern** | Ändert dein Passwort, deinen Benutzernamen und deinen vollständigen Namen, siehe unten. |
| **Abmelden** | Meldet dich auf diesem Gerät ab. |
| **Administration** | Nur für Administratoren, siehe [Administration](administration/index.md). |

<a id="changing-the-password"></a>

### Das Passwort ändern

**Passwort ändern** öffnet einen Dialog mit deinem **Benutzername**, **Vollständiger Name**, **Aktuelles Passwort**, **Passwort** und **Passwort wiederholen**:

- Gib bei jeder Änderung dein **aktuelles Passwort** ein (lass das Feld leer, wenn dein Konto kein Passwort hat);
- um das Passwort zu ändern, gib das neue in beide Passwortfelder ein;
- lass beide Passwortfelder leer, wenn du nur den Namen ändern und das Passwort behalten möchtest;
- setze das Häkchen bei **Log out everywhere else (other browsers and all saved logins)**, um dein Konto auf allen anderen Geräten abzumelden, ohne das Passwort zu ändern, siehe unten;
- der Benutzername darf nicht von einem anderen Konto verwendet werden, auch nicht in anderer Groß- und Kleinschreibung, und er darf kein `/ \ : * ? " < > |` enthalten, nicht mit einem Punkt beginnen oder enden und nicht auf `-deleted` enden. Wenn du ihn änderst, werden deine Dateien mit umgezogen, und dein Konto wird auf deinen anderen Geräten abgemeldet.

Klicke auf **OK**, um zu speichern. Bei einem falschen aktuellen Passwort wird nichts gespeichert.

Wenn du das Passwort änderst, werden alle gespeicherten Anmeldungen (*Angemeldet bleiben*) auf allen Geräten beendet, auch auf diesem: Sie müssen sich mit dem neuen Passwort erneut anmelden. Auch deine anderen Sitzungen, die gerade geöffnet sind (ein Browser auf einem anderen Gerät, der noch den Arbeitsbereich zeigt), werden beendet; nur die, in der du gerade arbeitest, läuft weiter. Wenn ein Gerät verloren gegangen ist oder dein Passwort bekannt wurde, meldet die Passwortänderung dieses Gerät ab.

**Log out everywhere else** bewirkt dasselbe ohne neues Passwort: Jede gespeicherte Anmeldung deines Kontos wird vergessen, und jede andere offene Sitzung wird beendet. Nutze das, wenn du irgendwo angemeldet geblieben bist, zum Beispiel auf einem Computer, der nicht dir gehört. Dafür brauchst du dein aktuelles Passwort wie bei jeder anderen Änderung in diesem Dialog. Die Sitzung, in der du dich befindest, bleibt bestehen, aber auch ihre gespeicherte Anmeldung wird vergessen, sodass dieser Browser beim nächsten Mal ebenfalls nach dem Passwort fragt.

Eine Generierung, die eine beendete Sitzung gestartet hat (auch durch Abmelden), wird mit ihr beendet; Agenten arbeiten weiter, und du findest ihre Ergebnisse, wenn du zurückkommst.

<a id="language"></a>

### Sprache

Die Auswahl **Sprache** über den Schaltflächen stellt die Benutzeroberfläche auf eine andere Sprache um. Die Wahl wird in deinem Konto gespeichert: Die Seite lädt mit der neuen Sprache neu, ebenso jede andere Seite, die du geöffnet hast (auch auf einem anderen Gerät), und sie wird beim nächsten Anmelden wieder verwendet. Der Anmeldebildschirm erscheint in der Sprache, die dein Browser anfordert, sofern die Anwendung sie hat (sonst in der Standardsprache); solange du keine Sprache wählst, bleibt die Anwendung auch nach der Anmeldung in dieser.

Die Liste enthält nur die Sprachen, die installiert sind. Englisch, Japanisch, Französisch, Spanisch, Deutsch, Koreanisch und Italienisch gehören zum Lieferumfang von Marginalia; ein Administrator kann weitere hinzufügen, indem er eine [Erweiterung](extensions/index.md) lädt, zum Beispiel die [chinesische Lokalisierung](extensions/chinese-localization.md). Texte, die eine Sprache nicht übersetzt, werden auf Englisch angezeigt. Die mitgelieferten Erweiterungen bringen ihre eigenen Texte auf Japanisch, Chinesisch, Französisch, Spanisch, Deutsch, Koreanisch und Italienisch mit (die chinesischen erscheinen, wenn die chinesische Lokalisierung geladen ist). Datumsangaben werden so geschrieben, wie es die jeweilige Sprache tut. Deine Bücher und ihre Texte werden nicht übersetzt, nur die Oberfläche.

![Die Sprachauswahl](../images/language-selector.png)

![Der Arbeitsbereich auf Japanisch](../images/ui-japanese.png)

<a id="theme"></a>

### Design

Die Schaltfläche neben der Auswahl **Sprache** schaltet die Benutzeroberfläche zwischen dem dunklen Design (dem Standard) und dem hellen um. Die Wahl wird in deinem Konto gespeichert und beim nächsten Anmelden auf jedem Gerät wieder verwendet; eine Seite, die in einem anderen Tab schon geöffnet ist, ändert sich, sobald sie neu geladen wird. Diagramme und die Beziehungskarte übernehmen die Farben des Designs, wenn sie geöffnet werden.

![Der Arbeitsbereich im hellen Design](../images/theme-light.png)

<a id="logging-in"></a>

### Anmelden

**Angemeldet bleiben** auf dem Anmeldebildschirm hält dich auf diesem Gerät 30 Tage lang angemeldet (auf einem Server ist dafür HTTPS nötig, siehe [Server (Docker)](getting-started/docker-server.md#https-and-reverse-proxy)). **Abmelden** beendet das.

Ein Konto kann ein leeres Passwort haben; dann meldest du dich nur mit dem Benutzernamen an. Wenn ein Administrator dein vergessenes Passwort gelöscht hat, melde dich auf diese Weise an und vergib sofort mit **Passwort ändern** ein neues Passwort. Das ist praktisch für die Desktop-App auf deinem eigenen Computer, aber tu es niemals auf einem Server, den andere erreichen können.

<a id="settings"></a>

## Einstellungen

Der Tab **Einstellungen** enthält deine Standardwerte für alle deine Bücher.

![Der Tab Einstellungen](../images/settings-defaults.png)

Oben befinden sich drei Schaltflächen:

- **Sicherung als neues Buch importieren** - erstellt aus einer Sicherungsdatei ein Buch, siehe [Buchsicherungen](books/backups.md#importing-a-backup-as-a-new-book);
- **Änderungen verwerfen** - verwirft die nicht gespeicherten Änderungen und lädt die gespeicherten Einstellungen neu;
- **Speichern** - speichert die Einstellungen.

!!!info Nicht gespeicherte Änderungen
Einstellungen werden nicht automatisch gespeichert. Sobald du ein Feld änderst (auch Einstellungen von Erweiterungen), erscheint oben *Unsaved changes*, und die anderen Tabs, **Administration** und **Abmelden** sind gesperrt. Klicke auf **Speichern** oder **Änderungen verwerfen**, um sie wieder freizugeben.
!!!

<a id="general-settings"></a>

### Allgemeine Einstellungen

| Feld | |
|---|---|
| **Standardmodell** | Der [Inferenzanbieter](inference-providers.md), mit dem neue Bücher beginnen. |
| **Standardprotokoll** | Das [Protokoll](protocols.md), mit dem neue Bücher beginnen. |
| **Standardmodell für Anmerkungen**, **Standardprotokoll für Anmerkungen** | Das Modell, das [einen Abschnitt annotiert](books/annotations.md#letting-a-model-annotate), wenn du für den Lauf kein anderes wählst. Leer bedeutet das Modell des Buches. |
| **Sicherungsstrategie** | Automatische [Buchsicherungen](books/backups.md#automatic-backups) für Bücher ohne eigene Strategie: *Keine Sicherungen*, *Nach N Nachrichten* oder *Nach N Minuten*, mit der Zahl daneben. |
| **Aufbewahrte Versionen je Abschnitt** | Wie viele frühere Versionen des Textes eines Abschnitts der [Verlauf](books/version-history.md#how-many-versions-are-kept) für alle deine Bücher aufbewahrt, sofern nicht ein Ordner, ein Buch oder der Administrator es stärker begrenzt. Leer setzt hier keine Grenze; **0** bewahrt keinen Verlauf auf. |
| **Auf einmal geladene Abschnitte in der Geschichte** | Wie viele Abschnitte eines Buches die [Geschichte](books/story-editor.md) und der [Viewer](books/publishing.md) geladen halten. Die Geschichte beginnt mit den letzten Abschnitten, der Viewer dort, wo du aufgehört hast zu lesen (oder bei den ersten Abschnitten); die Abschnitte davor und danach werden beim Scrollen nachgeladen, und die weit entfernten werden wieder verworfen. Leer lädt alle Abschnitte auf einmal. |
| **Minuten, die ein pausierter Lauf wartet** | Wie lange ein Lauf, den du im [Panel der Läufe](books/story-editor.md#the-panel-of-the-runs) pausiert hast ([was auf einen generierten Abschnitt folgt](books/story-editor.md#what-follows-a-generated-part), das **Automatisch schreiben** des Planers), vor seinem nächsten Schritt wartet, wenn du nicht auf **Fortsetzen** klickst. Standardmäßig 15; **0** wartet, bis du ihn fortsetzt. |
| **Tagesziel: geschriebene Wörter**, **Tagesziel: Minuten Bearbeitung** | Das Ziel eines Tages für den Kalender der [Schreibstatistik](books/statistics.md#the-daily-goal): die Wörter, die du selbst schreibst, und die Minuten, die du bearbeitest, über alle deine Bücher. Leer bedeutet kein Ziel. |
| **Schreibstatistik erfassen**, **Keep statistics for (months)** | Ob deine [Schreibstatistik](books/statistics.md#privacy-clearing-not-recording-keeping-less) gezählt wird und wie viele Monate davon aufbewahrt werden (leer oder 0: alle). Ein Administrator kann die Erfassung für alle abschalten und eine kürzere Dauer festlegen. |

*Standardmodell* und *Standardprotokoll* werden nur beim Anlegen eines Buches verwendet; wenn du sie änderst, ändern sich bestehende Bücher nicht. Die Erweiterung [Lore Generator](extensions/lore-generator.md) hat kein Buch und generiert mit ihnen. Die Sicherungsstrategie gilt für alle Bücher ohne *Abweichung je Manuskript*, ab ihrem nächsten generierten Abschnitt.
<a id="templates"></a>

### Vorlagen

Die Standardwerte für die [Buchprompts](books/prompts.md):

| Feld | |
|---|---|
| **Sprache der Prompts** | Die Sprache der eingebauten Prompts: Englisch (der Standard), Japanisch, Französisch, Spanisch, Deutsch, Italienisch, Koreanisch oder Chinesisch, wenn die [chinesische Lokalisierung](extensions/chinese-localization.md) geladen ist. Siehe [Sprache der Prompts](#prompt-language) weiter unten. |
| **Hauptvorlage** | Der Rahmen des Prompts, siehe [Hauptvorlage](books/prompts.md#master-template). |
| **Erzählperspektive (POV)**, **Zeitform** | Die Erzählstimme und die Zeitform. |
| **Stil** | Richtlinien für Stil und Ton. |
| **Standard-Benutzerprompt** | Die Anfrage für jeden Abschnitt, siehe [Benutzerprompt](books/prompts.md#user-prompt). |
| **Standard-Zusammenfassungsprompt** | Die Anfrage für eine [Zusammenfassung](books/summaries.md#the-summary-prompt). |
| **Standard-Metazusammenfassungsprompt** | Die Anfrage für eine [Metazusammenfassung](books/summaries.md#the-meta-summary-prompt), die Zusammenfassungen zusammenführt. |
| **Systemprompt für Überarbeitungen**, **Überarbeitungsprompt** | Die Systemnachricht und die letzte Nachricht einer [Überarbeitung](books/story-editor.md#redrafting-a-part) eines Abschnitts, siehe [Überarbeitungsprompt](books/prompts.md#redraft-prompt). |
| **Systemprompt für Anmerkungen**, **Annotationsprompt** | Die Systemnachricht und die letzte Nachricht der Anfrage an ein Modell, einen Abschnitt zu [annotieren](books/annotations.md#letting-a-model-annotate), siehe [Annotationsprompt](books/prompts.md#annotate-prompt). |
| **Annotate Instructions** | Worauf das Modell beim Annotieren achtet, für die Bücher und Ordner, die nichts festlegen, siehe [Annotationsprompt](books/prompts.md#annotate-prompt). |
| **Impersonate-Prompt** | Die Anfrage an ein Modell, an deiner Stelle [die Anweisungen](books/story-editor.md#drafting-the-instructions) für den nächsten Zug zu entwerfen, siehe [Impersonate-Prompt](books/prompts.md#impersonate-prompt). |
| **Verdichtungsprompt der Agenten** | Nur für Benutzer, die [Agenten](agents.md) verwenden dürfen. Was deine Agenten gefragt werden, wenn du sie [`/compact`](agents.md#running-a-command-yourself), falls ihr eigener Verdichtungsprompt leer ist; leer bedeutet hier der Prompt, den dein Administrator festgelegt hat, sonst der eingebaute. |
| **Anweisungen der Agenten (agents.md)** | Nur für Benutzer, die [Agenten](agents.md) verwenden dürfen. Deine Anweisungen für die Agenten, die keine eigenen haben; sie werden bei jedem Lauf zu deren Prompt hinzugefügt. Leer bedeutet keine. |
| **Nachricht an eine URL, wenn ein Agent dich braucht**, **Format der Nachricht**, **Auch wenn die Anwendung geöffnet ist**, **Testnachricht senden** | Nur für Benutzer mit der Berechtigung [*Notifications*](administration/permissions.md) (und nicht nur für diejenigen, die [Agenten](agents.md) verwenden), im Tab *Allgemein*, und nur wenn dein Administrator es erlaubt. Wohin eine kurze Nachricht gesendet wird, wenn ein Agent etwas fragt, auf dich wartet, fertig wird oder scheitert und die Anwendung bei dir geschlossen ist: siehe [Wenn du nicht da bist](agents.md#when-you-are-not-there). |
| **Systemprompt der Agenten** | Nur für Benutzer, die [Agenten](agents.md) verwenden dürfen. Als was deine Agenten sich verstehen sollen, wenn ihr eigener Systemprompt leer ist; leer bedeutet hier der Prompt, den dein Administrator festgelegt hat, sonst der eingebaute. Reiner Text, keine Vorlage. |

![Der Tab „Templates"](../images/settings-templates.png)

Weiter unten stehen für Benutzer, die Agenten verwenden dürfen, die Prompts der Agenten:

![Die Prompts der Agenten im Tab „Templates"](../images/settings-templates-agents.png)

Jedes Feld zeigt den eingebauten Standard in Grau, solange es leer ist, und hat das Hinweis-Popover mit
**Standardvorlage einfügen** und den verfügbaren [Variablen und Makros](templates/index.md).

<a id="prompt-language"></a>

#### Sprache der Prompts

**Sprache der Prompts** legt die Sprache der eingebauten Prompts fest: wofür ein leeres Feld steht (der graue Text ändert sich,
sobald du eine andere Sprache wählst) und damit, was das Modell für Generierung, Zusammenfassungen, Überarbeitung, Anmerkungen
und Impersonate geschickt bekommt. Die Prompts der Plugins, die eigene haben (Arc Outline, Beta Readers, Book Description Generator,
Lore Generator, Manga Generator, SillyTavern Converter, Knowledge Tracker, Audiobook, Storyboard), und die der Agenten richten sich ebenfalls danach.
Sie ist unabhängig von der Sprache der Oberfläche: Du kannst die Anwendung auf Englisch verwenden und japanische Prompts senden.
Ein Modell befolgt die Anweisungen am besten in der Sprache der Geschichte, wähle also die, in der deine Bücher geschrieben sind. Nur die
eingebauten Prompts ändern sich: Ein Prompt, den du selbst geschrieben hast, hier oder in einem Buch oder Ordner, bleibt unverändert. Ein [Agent](agents.md)
liest seine Prompts und Hinweise in seiner eigenen Sprache (*Sprache* in den Einstellungen des Agenten), nicht in dieser.

Diese Standardwerte gelten für **jedes Buch, dessen eigenes Feld leer ist**, und zwar sofort – nicht nur für neue Bücher. Ein Buch, das
auf seinem Tab *Prompts* einen eigenen Wert festlegt, behält ihn. Also:

- Lege hier fest, was alle deine Bücher gemeinsam haben;
- lege auf dem Tab *Prompts* fest, was für ein einzelnes Buch besonders ist;
- leere das Feld eines Buchs, um es wieder auf den Standard aus den *Einstellungen* zurückzusetzen.

<a id="styles"></a>

### Stile

Die Textstile deiner Bücher: wie der Text der Abschnitte in der Geschichte und im Reader aussieht. Der Tab listet die Stile **Normal**
und **Buch** auf, die die Anwendung mitbringt und die sich nicht ändern lassen (sie sind als *eingebaut* markiert), sowie deine eigenen.
Wähle einen Stil aus, um ihn rechts zu bearbeiten; die Schaltflächen unter der Liste:

- **Duplizieren** – erstellt aus dem ausgewählten Stil einen eigenen (auch aus einem eingebauten: So fängst du an), mit dem Namen
  *... (copy)*, den du dann umbenennen und ändern kannst;
- **Löschen** – löscht einen eigenen Stil; ein eingebauter Stil lässt sich nicht löschen;
- **Als Standard festlegen** – macht den Stil zu dem, den die Bücher verwenden, sofern sie im Einstellungsmenü der Geschichte
  nicht [einen anderen wählen](books/story-editor.md#text-styles). Der Standardstil ist in der Liste als *Standard* markiert.
- **Exportieren** und **Importieren** – speichern den ausgewählten Stil als `.style.json`-Datei und fügen die Stile einer solchen Datei zu deinen eigenen hinzu (sie werden erst gespeichert, wenn du die Einstellungen speicherst). Siehe [Einen Stil teilen](books/styling-guide.md#share-a-style-export-and-import).

Der [Styling-Leitfaden](books/styling-guide.md) geht jede Option durch und enthält einen Beispielstil zum Herunterladen.

![Der Tab „Styles" mit dem Horror-Stil aus dem Styling-Leitfaden](../images/settings-styles.png)

Für einen eigenen Stil hat das Formular rechts einen **Namen**, das Kästchen **Für Exporte (für Bücher nicht angeboten)** und zwei Tabs. Ein Stil ist
entweder für Bücher oder für Exporte: Ein Stil für Exporte wird im [Exportdialog](books/export.md#print-styles) angeboten (die Anwendung bringt
vier mit, die Erscheinungsbilder der Exporte als HTML, EPUB, PDF und Word) und kann nicht der Standardstil der Bücher sein, und ein Stil für Bücher wird im Exportdialog
nicht angeboten. Die Liste markiert sie mit *(export)*.

- **Optionen** – in Gruppen: *Text* (Schriftart, Größe, Zeilenhöhe, Buchstaben- und Wortabstand, Farbe, Ausrichtung, Silbentrennung, der Abstand
  zwischen Absätzen, der **Einzug der ersten Zeile** von Absätzen und eine **Initiale** nach Überschriften), *Seite* (die Breite der Textspalte,
  zentriert, und die **Hintergrundfarbe**, die den gesamten Bereich hinter dem Text füllt), *Hervorhebungen, Links und Code* (die Farben von kursivem und fettem Text und von Links, die
  Schrift von Code), *Zitate*, *Überschriften* (Schriftart, Größe der ersten Ebene, Farbe, Ausrichtung, Kapitälchen) sowie das Symbol und die
  Farbe des *Szenenwechsels* (`---`). Ein Feld nimmt jeden CSS-Wert an (`1.1rem`, `#336699`, `var(--lumo-body-text-color)`); ein leeres Feld
  behält das Aussehen der Anwendung bei. Die Schriftfelder bieten gängige Schriftfamilien an und nehmen auch eigene entgegen.
- **Eigenes CSS** – dein eigenes CSS, das nach den Optionen hinzugefügt und innerhalb des Stils angewendet wird, sodass eine Regel, die du schreibst, nur für den
  Text mit diesem Stil gilt: `.chat-message-markdown p { text-indent: 1.5em !important; }` rückt Absätze ein, einfache Deklarationen
  (`font-size: 1.2rem;`) gelten für den gesamten Text. Darunter zeigt **Generiertes CSS** das Stylesheet, das die Optionen erzeugen (nur lesbar).
  Die geschweiften Klammern `{ }` müssen zusammenpassen, sonst wird der Stil nicht gespeichert.

![Der Tab „Custom CSS" eines Stils](../images/settings-styles-css.png)

Unter dem Formular zeigt die **Vorschau** einen Beispieltext in diesem Stil und folgt jeder Änderung, während du tippst.

Wie die anderen Tabs wird der Tab „Styles" mit dem **Speichern** der Einstellungen gespeichert, und **Änderungen verwerfen** verwirft auch seine Änderungen:
Duplizieren, Bearbeiten, Löschen und das Festlegen des Standards ändern nur die Arbeitskopie, und *Unsaved changes* (und
das Schloss) erscheint, sobald du eines davon tust. Ein Stil ohne Namen oder ein eigenes CSS, dessen geschweifte Klammern nicht zusammenpassen, wird
beim Speichern abgelehnt.
<a id="exports"></a>

### Exporte

Womit jedes Dateiformat exportiert wird: Der Tab hat für jedes Format, bei dem sich etwas einstellen lässt, einen eigenen Abschnitt (**Nur Text**, **Markdown**, **HTML**,
**Word**, **PDF**, **EPUB**, **Markdown mit Front Matter**, **Obsidian-Vault**; klicke auf den Namen, um ihn zu öffnen).

- **Druckstil** (HTML, Word, PDF und EPUB, die Formate mit Schriften und Farben) – der Stil, den der [Export-Dialog](books/export.md) für das Format vorauswählt.
  Er beginnt mit dem Aussehen, das die Anwendung für das Format mitbringt (**HTML-Seite**, **PDF-Buch** ...); die Liste enthält die
  [Stile für Exporte](#styles), die eingebauten und deine eigenen. Wähle einen anderen, um dieses Format jedes Mal in diesem Stil zu exportieren, bis du die
  Auswahl im Dialog für einen einzelnen Export änderst.
- **Front Matter** (Markdown mit Front Matter und der Obsidian-Vault) – der YAML-Block am Anfang der Datei, mit `{{title}}`, `{{author}}`,
  `{{language}}` und `{{exportDate}}`. Leer bedeutet den Standardblock.
- **Titelseite** (jedes Format außer denen für andere Werkzeuge; beim Obsidian-Vault steht sie in der Notiz des Buches) – die Vorlage der Titelseite, eine Handlebars-Vorlage, die Markdown schreibt, mit `{{title}}` und
  `{{author}}` (das Info-Symbol im Feld listet sie auf). Leer bedeutet die Standardvorlage: der Titel als Überschrift und der Autor kursiv darunter.
  **Fill default** im Info-Popover bringt dich zum Standard.
- **Erklärung zur Urheberschaft** (jedes Format außer dem SillyTavern-Chat) – der Text, den das Kontrollkästchen *Urheberangabe einfügen* des Exports
  am Ende hinzufügt: `{{title}}`, `{{author}}`, `{{totalWords}}`, `{{writtenWords}}`, `{{generatedWords}}`, `{{writtenPercent}}`,
  `{{generatedPercent}}` und `{{models}}` (die Modelle durch Kommas getrennt, leer, wenn es keines gibt). Leer bedeutet den Standardtext.

Das sind deine Versionen: Ein Buch oder ein Ordner kann eine eigene haben, siehe [Vorlage der Titelseite](books/export.md#title-page-template). Der Tab wird mit dem **Speichern** der Einstellungen gespeichert, und **Änderungen verwerfen** verwirft seine Änderungen, wie bei den anderen. Eine Vorlage, die nicht gültig ist,
wird beim Speichern abgelehnt. Ein Stil, den du im Tab „Styles“ erstellst, kann hier ausgewählt werden, nachdem du gespeichert hast.

![Der Tab „Exports“ mit geöffnetem HTML-Abschnitt](../images/settings-exports.png)

### Tags

Eine Tabelle all deiner Tags (die du Büchern, Lorebooks und Lorebook-Einträgen gibst) mit der Anzahl der Objekte, mit denen jedes
Tag verbunden ist. Klicke auf eine Spaltenüberschrift, um danach zu sortieren. Anders als die anderen Tabs wirkt dieser sofort: Er gehört nicht zu den
ungespeicherten Änderungen und hat nichts zu speichern.

![Der Tab „Tags“](../images/settings-tags.png)

| Schaltfläche | |
|---|---|
| **Umbenennen** (Stift) | Fragt nach dem neuen Namen des Tags; jedes Objekt behält das Tag unter dem neuen Namen. |
| **Löschen** (Mülleimer) | Fragt nach einer Bestätigung, löscht dann das Tag und entfernt es von allen Objekten, die es haben. |

Wenn der neue Name der Name eines anderen Tags ist (Namen werden ohne Beachtung der Groß- und Kleinschreibung verglichen), würde das Umbenennen die beiden Tags
gleich machen, daher wirst du gefragt, ob du sie **zusammenführen** möchtest. Beim Zusammenführen wird alles, was mit dem umbenannten Tag markiert ist, auf das bestehende
Tag verschoben und das umbenannte gelöscht; ein Objekt, das beide hat, erhält das bestehende Tag am Ende nur einmal. Brichst du ab, ändert sich nichts,
und das Tag behält seinen alten Namen.

![Nachfrage, ob zwei Tags zusammengeführt werden sollen](../images/tag-merge.png)

<a id="keyboard-shortcuts"></a>

### Tastaturkürzel

Die Tasten der [Kürzel des Story-Editors](books/story-editor.md#keyboard-shortcuts) (sie funktionieren im Story-Editor
auf einem Computer, das [Smartphone-Layout](phone.md) hat keine).
Die Tabelle listet jede Aktion mit ihrer Taste auf, zuerst die Aktionen des Story-Editors, dann die der Menüs und die, die [Erweiterungen](extensions/index.md) mitbringen, und die Tasten der Schaltflächen des Fensters [Organise](books/folders.md#organise) der Bücherliste. Jeder Eintrag des Menüs der Story-Einstellungen, des Menüs eines Abschnitts und des Rechtsklickmenüs seines Textes ist hier eine Aktion (die meisten haben keine Taste, bis du ihnen eine gibst), und die Menüs zeigen die Taste neben dem Eintrag an.

| Schaltfläche | |
|---|---|
| **Aufnehmen** | Drücke die neue Tastenkombination (Modifikatortasten zuerst oder gleichzeitig, z. B. `Ctrl+Shift+K`); ein Klick an eine beliebige andere Stelle bricht ab. |
| **Auf Standard zurücksetzen** | Gibt der Aktion ihre Standardtaste zurück. |
| **Leeren** | Die Aktion hat keine Taste. |

Ein roter Hinweis nennt eine Taste, die sich zwei Aktionen teilen, eine Taste, die der Browser für sich behält (`Ctrl+N`, `Ctrl+T`, `Ctrl+W` und ähnliche,
die Seite bekommt sie nie), und `Alt` mit einem Buchstaben (gibt auf manchen Tastaturen, z. B. unter macOS, ein Zeichen ein). Eine Taste ohne
`Ctrl`, `Alt` oder `Meta` funktioniert nur, wenn kein Textfeld den Fokus hat. Die Tasten werden mit **Speichern** wie die anderen
Einstellungen gespeichert und gelten sofort in den geöffneten Stories.

![Einstellungen, Tastaturkürzel](../images/settings-shortcuts.png)

<a id="notifications"></a>

### Benachrichtigungen

Eine Desktop-Benachrichtigung des Browsers, wenn ein Modell fertig ist, damit du den Tab verlassen kannst, während es arbeitet. Der Tab hat ein Kontrollkästchen
**Desktop-Benachrichtigungen verwenden**, die Schaltflächen darunter und eine Liste dessen, was benachrichtigt:

- **Generierung der Geschichte**, **Mit KI kommentieren**, **Mit KI kommentieren (automatic)**, **Überarbeiten**, **Überarbeiten (automatic)**, **Anweisungen entwerfen**,
  **Zusammenfassung**, **Alle Zusammenfassungen neu zusammenfassen** und **Hilfeassistent** sowie das, was [Erweiterungen](extensions/index.md) hinzufügen, benannt nach der Erweiterung
  (*Rezensent: eine Rezension generieren*, *Lore Generator: Lore generieren*, *Bildgenerator: das Bild generieren*, *Gliederung der Handlungsbögen: Kapitel generieren* ...).
  Die mit *(automatic)* gekennzeichneten Einträge des *Manga-Generators* sind sein Dauermodus.
- Die mit *(automatic)* gekennzeichneten Einträge sind die Durchläufe, die das Buch selbst startet, die [automatische Kommentierung](books/story-editor.md) nach einer Generierung
  und die darauf folgende Überarbeitung. Sie werden getrennt von dem Dialog gewählt, den du selbst öffnest: Ist **Mit KI kommentieren** angehakt und
  **Mit KI kommentieren (automatic)** nicht, bleibt die automatische Kommentierung stumm; ist nur der automatische Eintrag angehakt, benachrichtigt nur die automatische
  Kommentierung.
- Ein Durchlauf, der mit einem Fehler endet, benachrichtigt ebenfalls (*… failed*), einer, den du selbst abbrichst, nicht.

Das Kontrollkästchen schaltet Benachrichtigungen für dein Konto ein und aktiviert zwei Schaltflächen. **Diesen Browser registrieren** fragt den Browser nach der
Erlaubnis (ab diesem Klick); die Zeile unter den Schaltflächen sagt, was dieser Browser meldet: erlaubt, blockiert (erlaube es in den Seiteneinstellungen
des Browsers) oder noch nicht gefragt. Die Erlaubnis gehört zum Browser, nicht zu deinem Konto: Jeder Browser und jedes Gerät, auf dem du
Benachrichtigungen haben möchtest, muss einmal registriert werden, das Kontrollkästchen und die Liste sind überall gleich. **Testbenachrichtigung senden** zeigt sofort eine an,
auch wenn die Seite im Vordergrund ist.

Das Feld **Filter** schränkt die Liste nach Namen ein, **Angezeigte markieren** und **Markierung der angezeigten aufheben** wirken auf die Einträge, die es zeigt, und lassen die anderen,
wie sie sind. Eine Benachrichtigung wird nur angezeigt, solange du nicht auf die Seite schaust (anderer Tab oder das Fenster ist nicht im Vordergrund); ein Klick darauf
holt die Seite wieder nach vorn.

Benachrichtigungen brauchen eine `https://`-Adresse oder `localhost`: Bei einer einfachen `http://`-Adresse eines Servers in deinem Netzwerk bietet der Browser sie nicht
an, und der Tab weist darauf hin. Ein Tab, den der Browser schlafen gelegt hat (meist auf einem Smartphone), kann sie ebenfalls nicht anzeigen. Der Tab wird mit dem
**Speichern** der Einstellungen gespeichert, wie die anderen.

<a id="phrase-watch-list"></a>

### Beobachtungsliste für Formulierungen

Deine [Beobachtungsliste für Formulierungen](books/annotations.md#watching-for-phrases), die jedes Buch verwendet (Ordner und Bücher fügen ihre eigene hinzu), und die
**Kommentarvorlagen**, aus denen ihre Einträge und die Einträge der Ordner und Bücher wählen: was die Notiz zu einer gefundenen Formulierung sagt,
ihr Typ und ob sie an das Modell weitergegeben wird. Wird wie die anderen Tabs mit dem **Speichern** der Einstellungen gespeichert.

![Die Beobachtungsliste für Formulierungen in den Einstellungen](../images/settings-phrase-watch.png)
<a id="api-keys"></a>

### API-Schlüssel

Schlüssel für Programme und Skripte, die Marginalia über die HTTP-API nutzen (`/api/v1`): Ein Programm sendet den Schlüssel im Header
`Authorization: Bearer <key>` und tut in deinen Büchern, was auch du tun könntest. Nur für Administratoren und für Benutzer mit der Berechtigung
[*API-Zugriff*](administration/permissions.md), oder für alle, wenn der Administrator die API für jeden Benutzer geöffnet hat; ohne diese Berechtigung weist
der Tab darauf hin. Der Administrator kann API-Schlüssel auch ausschalten (**Admin → API-Zugriff**); dann weist der Tab ebenfalls darauf hin.

![Der Tab „API-Schlüssel“](../images/settings-api-keys.png)

![Ein neuer Schlüssel, nur einmal angezeigt](../images/api-key-created.png)

**Neuer API-Schlüssel** fragt nach einem **Name** (was den Schlüssel nutzt, damit du weißt, welchen du widerrufen musst), dem **Zugriff** und danach, wann er
**Läuft ab** (nach einer Anzahl von Tagen, oder nie, wenn das Feld leer bleibt). Der Zugriff ist eine beliebige Kombination aus:

| Zugriff | |
|---|---|
| **Lesen** | Deine Bücher und Ordner sowie die Befehle, die nur lesen. |
| **Write** | Jeder Befehl, auch die, die etwas ändern oder löschen; schließt *Lesen* ein. |
| **Die Installation aktualisieren** | Nur für Administratoren: die [Aktualisierung](administration/updates.md) der Installation (ihr Status, ihr Protokoll, das Starten). |
| **Die Erweiterungen verwalten** | Nur für Administratoren: [Erweiterungen](administration/extensions.md) installieren, aktualisieren, anhalten und entfernen. |

Jeder Schlüssel kann die Version von Marginalia lesen. Gib einem Schlüssel nur das, was sein Programm braucht: Ein Skript, das Plugins installiert, braucht nur
*Die Erweiterungen verwalten*, und ein solcher Schlüssel kann deine Bücher nicht anrühren. Die Aktualisierung und die Erweiterungen funktionieren für einen Schlüssel nicht mehr, wenn sein Besitzer kein Administrator mehr ist; seine übrigen
Zugriffsrechte bleiben bestehen.

Der Schlüssel wird einmal angezeigt, direkt nachdem er erstellt wurde: Kopiere ihn dann, denn Marginalia speichert nur einen Fingerabdruck davon und kann ihn nicht erneut anzeigen. Die
Liste zeigt deine Schlüssel mit dem Anfang jedes Schlüssels, dem Erstellungsdatum, dem Ablaufdatum und der letzten Verwendung; die Papierkorb-Schaltfläche
**widerruft** einen Schlüssel, und die Programme, die ihn nutzen, verlieren sofort den Zugriff. Die Stift-Schaltfläche **bearbeitet** einen Schlüssel: seinen Namen, seinen Zugriff und
die Tage bis zum Ablauf (leer: nie; die verbleibenden Tage sind eingetragen, und ein Schlüssel, der abgelaufen ist, behält sein Ablaufdatum, solange du keine
neuen Tage eingibst). Der Schlüssel selbst bleibt derselbe, sodass die Programme, die ihn nutzen, mit dem neuen Zugriff weiterarbeiten. Ein Schlüssel funktioniert außerdem nicht mehr, wenn er
abläuft oder wenn ein Administrator die Berechtigung entzieht. Die Schlüssel werden gespeichert, wenn du sie erstellst, bearbeitest oder widerrufst, nicht durch
**Speichern** in den Einstellungen.

<a id="devices"></a>

#### Geräte

Wenn der Administrator die **Geräteanmeldung** anbietet (**Admin → API-Zugriff**), kann sich ein Programm oder ein Gerät ohne Schlüssel anmelden:

1. Es zeigt einen Code wie `WDJB-MJHT` und einen Link zu diesem Marginalia an.
2. Öffne den Link (melde dich zuerst an, falls du dazu aufgefordert wirst), oder klicke in diesem Tab auf **Gerät verbinden** und gib den Code ein.
3. Prüfe den Namen des Geräts und klicke dann auf **Genehmigen** (oder **Ablehnen**).

**Gerät koppeln** zeigt stattdessen einen QR-Code an: Ein Gerät mit Kamera scannt ihn, ohne dass ein Code eingetippt werden muss. Das Fenster nennt dann den Namen des Geräts:
Klicke auf **Genehmigen**, um es zu verbinden (oder auf **Ablehnen**). Lass das Fenster geöffnet, bis es meldet, dass das Gerät verbunden ist. Wenn die Adresse darin `localhost` lautet, ändere sie in die Adresse, unter der das Gerät dich erreicht
(die Adresse dieses Computers in deinem Netzwerk oder die öffentliche Adresse des Servers). Der Code funktioniert nur einmal und nur, solange das Fenster geöffnet ist.

![Gerät koppeln: die Adresse, unter der das Gerät dich erreicht, und der QR-Code zum Scannen](../images/api-pair-device.png)

Ein Gerät liest und schreibt, aktualisiert aber nie die Installation und verwaltet nie die Erweiterungen. Es wird zusammen mit deinen Schlüsseln aufgelistet und auf dieselbe Weise widerrufen; es bleibt angemeldet (es erneuert seine Token selbstständig), bis du es widerrufst, der Administrator die Geräteanmeldung ausschaltet oder es
so lange nicht benutzt wird, wie der Administrator festgelegt hat.

**Die API-Seite**: Öffne `/api/v1/` deines Marginalia in einem Browser (zum Beispiel `https://marginalia.example.org/api/v1/`), um jeden
Aufruf, seine Argumente und seine Antworten zu sehen. Füge oben einen Schlüssel in **API-Schlüssel** ein: Die Seite listet dann auch jeden Befehl auf, den dieser Schlüssel
ausführen darf, jeweils mit seinen Argumenten, und **Try it out** → **Execute** sendet den Aufruf mit diesem Schlüssel und zeigt die Antwort an. Die Aufrufe sind
echt: Ein Befehl ändert dein Buch, eine Aktualisierung startet den Server neu. Die Seite behält den Schlüssel nur, solange der Tab geöffnet ist, und nie auf der Festplatte.

Die Liste deiner Bücher nennt den [Ordner](books/folders.md), in dem sich jedes Buch befindet (seinen Namen und seinen Pfad), und die Liste deiner Ordner
zeigt, wie sie verschachtelt sind und welche Bücher jeder enthält. Ein Buch, bei dem auf seinem
[Tab „About“](books/managing-books.md#the-about-tab) **Nur in der erweiterten API** angehakt ist, wird in beiden Listen weggelassen, es sei denn, das Programm verlangt alle Bücher (`?all`); ein
Programm kann trotzdem über seine UUID damit arbeiten.

Für Entwickler sind die Aufrufe im [Entwicklerhandbuch](../developer/api.md) beschrieben.

<a id="extension-settings"></a>

### Einstellungen der Erweiterungen

Einstellungen der installierten [Erweiterungen](extensions/index.md), ein Abschnitt pro Erweiterung (zum Beispiel *Einstellungen des Rezensenten*
und *Einstellungen der Nebenabfrage*). Sie werden mit derselben Schaltfläche **Speichern** gespeichert. Der Tab ist leer, wenn keine Erweiterung mit
Einstellungen installiert ist.

![Der Tab „Extension Settings“ mit den Einstellungen des Lore Generators](../images/settings-extensions.png)
