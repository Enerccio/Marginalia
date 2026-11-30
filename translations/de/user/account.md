---
label: Konto & Einstellungen
order: 920
icon: person
---

# Konto & Einstellungen

Alles, was Sie in Marginalia anlegen, gehört zu Ihrem Konto: Bücher, Lorebooks, Tags, Inferenzanbieter, Protokolle
und Einstellungen. Andere Benutzer sehen diese Dinge nicht (ausgenommen Bücher, die Sie [veröffentlichen](books/publishing.md)), und Sie sehen ihre nicht.

<a id="your-account"></a>

## Ihr Konto

Die Schaltflächen am unteren Rand des Arbeitsbereichs:

| Schaltfläche | |
|---|---|
| **Language** | Die Sprache der Benutzeroberfläche, siehe [Sprache](#language). |
| Sonne-/Mond-Schaltfläche | Neben der Sprache: wechselt zwischen dem dunklen und dem hellen Design, siehe [Design](#theme). |
| **Change Password** | Ändert Ihr Passwort, Ihren Benutzernamen und Ihren vollständigen Namen, siehe unten. |
| **Logout** | Meldet Sie auf diesem Gerät ab. |
| **Admin** | Nur für Administratoren, siehe [Administration](administration/index.md). |

<a id="changing-the-password"></a>

### Das Passwort ändern

**Change Password** öffnet einen Dialog mit den Feldern **Username**, **Full Name**, **Current Password**, **Password** und
**Repeat password**:

- Geben Sie bei jeder Änderung Ihr **aktuelles Passwort** ein (lassen Sie das Feld leer, wenn Ihr Konto kein Passwort hat).
- Um das Passwort zu ändern, geben Sie das neue in beide Passwortfelder ein.
- Lassen Sie beide Passwortfelder leer, um nur den Namen zu ändern und das Passwort zu behalten.
- Aktivieren Sie **Log out everywhere else (other browsers and all saved logins)**, um Ihr Konto auf allen anderen Geräten abzumelden,
  ohne das Passwort zu ändern, siehe unten.
- Der Benutzername darf nicht schon von einem anderen Konto verwendet werden, auch nicht in anderer Groß- und Kleinschreibung, und er darf
  `/ \ : * ? " < > |` nicht enthalten, nicht mit einem Punkt beginnen oder enden und nicht auf `-deleted` enden. Wenn Sie ihn ändern, ziehen Ihre Dateien mit um, und
  Ihr Konto wird auf Ihren anderen Geräten abgemeldet.

Klicken Sie zum Speichern auf **OK**. Bei einem falschen aktuellen Passwort wird nichts gespeichert.

Eine Passwortänderung beendet alle gespeicherten Anmeldungen (*Save login*) auf jedem Gerät, auch auf diesem: Dort müssen Sie sich
mit dem neuen Passwort erneut anmelden. Auch Ihre anderen gerade offenen Sitzungen (etwa ein Browser auf einem anderen Gerät, der noch
den Arbeitsbereich anzeigt) werden beendet; nur die Sitzung, in der Sie arbeiten, läuft weiter. Wenn ein Gerät verloren gegangen oder Ihr Passwort bekannt geworden ist,
wird dieses Gerät durch die Passwortänderung abgemeldet.

**Log out everywhere else** bewirkt dasselbe ohne neues Passwort: Jede gespeicherte Anmeldung Ihres Kontos wird vergessen und
jede andere offene Sitzung beendet. Nutzen Sie die Option, wenn Sie irgendwo angemeldet geblieben sind, zum Beispiel auf einem Computer,
der nicht Ihnen gehört. Wie jede andere Änderung in diesem Dialog erfordert sie Ihr aktuelles Passwort. Die Sitzung, in der Sie sich befinden, bleibt bestehen, aber
ihre gespeicherte Anmeldung wird ebenfalls vergessen, sodass auch dieser Browser beim nächsten Mal nach dem Passwort fragt.

Eine Generierung, die von einer beendeten Sitzung gestartet wurde (auch durch Abmelden), wird mit ihr abgebrochen; Agenten arbeiten weiter, und Sie finden
ihre Ergebnisse, wenn Sie zurückkommen.

<a id="language"></a>

### Sprache

Die Auswahl **Language** über den Schaltflächen stellt die Benutzeroberfläche auf eine andere Sprache um. Die Wahl wird in
Ihrem Konto gespeichert: Die Seite wird in der neuen Sprache neu geladen, ebenso jede andere Seite, die Sie geöffnet haben (auch auf einem
anderen Gerät), und die Sprache wird bei der nächsten Anmeldung wieder verwendet. Der Anmeldebildschirm selbst erscheint immer in der Standardsprache.

Die Liste enthält nur die installierten Sprachen. Englisch, Japanisch, Französisch, Spanisch, Deutsch, Koreanisch und Italienisch werden mit Marginalia geliefert; ein Administrator
kann weitere hinzufügen, indem er eine [Erweiterung](extensions/index.md) lädt, zum Beispiel die
[chinesische Lokalisierung](extensions/chinese-localization.md). Texte, die eine Sprache nicht übersetzt, werden auf Englisch angezeigt. Die mitgelieferten Erweiterungen bringen eigene Texte auf Japanisch, Chinesisch, Französisch, Spanisch, Deutsch, Koreanisch und Italienisch mit (die chinesischen erscheinen, wenn die chinesische Lokalisierung geladen ist).
Datumsangaben werden so geschrieben, wie es in der jeweiligen Sprache üblich ist. Ihre Bücher und deren Texte werden nicht übersetzt, nur die Oberfläche.

![Die Auswahl Language](../images/language-selector.png)

![Der Arbeitsbereich auf Japanisch](../images/ui-japanese.png)

<a id="theme"></a>

### Design

Die Schaltfläche neben der Auswahl **Language** wechselt die Benutzeroberfläche zwischen dem dunklen Design (Standard) und dem
hellen. Die Wahl wird in Ihrem Konto gespeichert und bei der nächsten Anmeldung auf jedem Gerät wieder verwendet; eine Seite, die
bereits in einem anderen Tab geöffnet ist, ändert sich, wenn sie neu geladen wird. Diagramme und die Beziehungskarte übernehmen die Farben des Designs,
wenn sie geöffnet werden.

![Der Arbeitsbereich im hellen Design](../images/theme-light.png)

<a id="logging-in"></a>

### Anmelden

**Save login** auf dem Anmeldebildschirm hält Sie auf diesem Gerät 30 Tage lang angemeldet (auf einem Server ist dafür HTTPS nötig, siehe
[Server (Docker)](getting-started/docker-server.md#https-and-reverse-proxy)). **Logout** beendet diese Anmeldung.

Ein Konto kann ein leeres Passwort haben; Sie melden sich dann nur mit dem Benutzernamen an. Wenn ein Administrator Ihr
vergessenes Passwort gelöscht hat, melden Sie sich auf diese Weise an und legen Sie sofort mit **Change Password** ein neues Passwort fest. Ein leeres Passwort ist praktisch für die Desktop-App auf
Ihrem eigenen Computer, aber verwenden Sie es niemals auf einem Server, den andere erreichen können.

<a id="settings"></a>

## Einstellungen

Der Tab **Settings** enthält Ihre Standardwerte für alle Ihre Bücher.

![Der Tab Settings](../images/settings-defaults.png)

Oben befinden sich drei Schaltflächen:

- **Import Backup as New Book** - erstellt ein Buch aus einer Sicherungsdatei, siehe
  [Buchsicherungen](books/backups.md#importing-a-backup-as-a-new-book);
- **Discard Changes** - verwirft die nicht gespeicherten Änderungen und lädt die gespeicherten Einstellungen erneut;
- **Save** - speichert die Einstellungen.

!!!info Nicht gespeicherte Änderungen
Einstellungen werden nicht automatisch gespeichert. Sobald Sie ein Feld ändern (auch Einstellungen von Erweiterungen), erscheint oben
*Unsaved changes*, und die anderen Tabs, **Admin** und **Logout** sind gesperrt. Klicken Sie auf **Save** oder **Discard Changes**, um
sie zu entsperren.
!!!

<a id="general-settings"></a>

### Allgemeine Einstellungen

| Feld | |
|---|---|
| **Default Model** | Der [Inferenzanbieter](inference-providers.md), mit dem neue Bücher beginnen. |
| **Default Protocol** | Das [Protokoll](protocols.md), mit dem neue Bücher beginnen. |
| **Default model for annotating**, **Default protocol for annotating** | Das Modell, das [einen Teil annotiert](books/annotations.md#letting-a-model-annotate), wenn Sie für den Durchlauf kein anderes wählen. Leer bedeutet: das Modell des Buches. |
| **Backup Strategy** | Automatische [Buchsicherungen](books/backups.md#automatic-backups) für Bücher ohne eigene Strategie: *No Backups*, *After N Messages* oder *After N Minutes*, mit der Zahl daneben. |
| **Versions kept per part** | Wie viele frühere Versionen des Textes eines Teils der [Verlauf](books/version-history.md#how-many-versions-are-kept) für alle Ihre Bücher aufbewahrt, sofern ein Ordner, ein Buch oder der Administrator dies nicht stärker begrenzt. Leer setzt hier keine Grenze; **0** bewahrt keinen Verlauf auf. |
| **Parts loaded at once in the story** | Wie viele Teile eines Buches die [Geschichte](books/story-editor.md) und der [Betrachter](books/publishing.md) geladen halten. Die Geschichte beginnt mit den letzten Teilen, der Betrachter dort, wo Sie zu lesen aufgehört haben (oder bei den ersten Teilen); die Teile davor und danach werden beim Scrollen geladen, und die weit von Ihnen entfernten werden wieder entladen. Leer lädt alle Teile auf einmal. |
| **Daily goal: words written**, **Daily goal: minutes of editing** | Das Tagesziel für den Kalender der [Schreibstatistik](books/statistics.md#the-daily-goal): die Wörter, die Sie selbst schreiben, und die Minuten, die Sie mit Bearbeiten verbringen, über alle Ihre Bücher hinweg. Leer bedeutet kein Ziel. |
| **Record writing statistics**, **Keep statistics for (months)** | Ob Ihre [Schreibstatistik](books/statistics.md#privacy-clearing-not-recording-keeping-less) erfasst wird und wie viele Monate davon aufbewahrt werden (leer oder 0: alle). Ein Administrator kann die Erfassung für alle abschalten und eine kürzere Aufbewahrungszeit festlegen. |

*Default Model* und *Default Protocol* werden nur beim Erstellen eines Buches verwendet; wenn Sie sie ändern, ändern sich bestehende
Bücher nicht. Die Erweiterung [Lore Generator](extensions/lore-generator.md) hat kein Buch und generiert mit diesen Werten. Die Sicherungsstrategie gilt für alle Bücher ohne *Per manuscript override*, und zwar ab ihrem nächsten generierten Teil.
### Templates

Die Standardwerte für die [Buch-Prompts](books/prompts.md):

| Feld | |
|---|---|
| **Prompt language** | Die Sprache der eingebauten Prompts: Englisch (Standard), Japanisch, Französisch, Spanisch, Deutsch, Italienisch, Koreanisch oder Chinesisch, wenn die [chinesische Lokalisierung](extensions/chinese-localization.md) geladen ist. Siehe unten [Prompt language](#prompt-language). |
| **Master Template** | Der Rahmen des Prompts, siehe [Master-Template](books/prompts.md#master-template). |
| **Point of View (POV)**, **Tense** | Die Erzählperspektive und die Zeitform. |
| **Style** | Vorgaben zu Stil und Ton. |
| **Default User Prompt** | Die Anfrage für jeden Teil, siehe [User-Prompt](books/prompts.md#user-prompt). |
| **Default Summary Prompt** | Die Anfrage für eine [Zusammenfassung](books/summaries.md#the-summary-prompt). |
| **Default Meta Summary Prompt** | Die Anfrage für eine [Meta-Zusammenfassung](books/summaries.md#the-meta-summary-prompt), die Zusammenfassungen zusammenführt. |
| **Redraft System Prompt**, **Redraft Prompt** | Die Systemnachricht und die letzte Nachricht bei einer [Neufassung](books/story-editor.md#redrafting-a-part) eines Teils, siehe [Redraft-Prompt](books/prompts.md#redraft-prompt). |
| **Annotate System Prompt**, **Annotate Prompt** | Die Systemnachricht und die letzte Nachricht der Anfrage, mit der ein Modell einen Teil [annotieren](books/annotations.md#letting-a-model-annotate) soll, siehe [Annotate-Prompt](books/prompts.md#annotate-prompt). |
| **Annotate Instructions** | Worauf das Modell beim Annotieren achtet, für die Bücher und Ordner, die nichts festlegen, siehe [Annotate-Prompt](books/prompts.md#annotate-prompt). |
| **Impersonate Prompt** | Die Anfrage, mit der ein Modell an deiner Stelle [die Anweisungen](books/story-editor.md#drafting-the-instructions) für den nächsten Zug entwirft, siehe [Impersonate-Prompt](books/prompts.md#impersonate-prompt). |
| **Compaction prompt of agents** | Nur für Benutzer, die [Agenten](agents.md) verwenden dürfen. Worum deine Agenten gebeten werden, wenn du sie mit [`/compact`](agents.md#running-a-command-yourself) verdichtest und ihr eigener Compaction-Prompt leer ist; ist dieses Feld leer, gilt der von deinem Administrator festgelegte, andernfalls der eingebaute. |
| **Instructions of agents (agents.md)** | Nur für Benutzer, die [Agenten](agents.md) verwenden dürfen. Deine Anweisungen für die Agenten, die keine eigenen haben; sie werden bei jedem Lauf an deren Prompt angehängt. Leer bedeutet keine. |
| **Message to a URL when an agent needs you**, **Format of the message**, **Also when the application is open**, **Send a test message** | Nur für Benutzer mit der Berechtigung [*Notifications*](administration/permissions.md) (und nicht nur für jene, die [Agenten](agents.md) verwenden), im Tab *General*, und nur, wenn dein Administrator es erlaubt. Wohin eine kurze Nachricht geschickt wird, wenn ein Agent etwas fragt, auf dich wartet, fertig ist oder scheitert und du die Anwendung geschlossen hast: siehe [Wenn du nicht da bist](agents.md#when-you-are-not-there). |
| **System prompt of agents** | Nur für Benutzer, die [Agenten](agents.md) verwenden dürfen. Was deine Agenten laut Vorgabe sein sollen, wenn ihr eigener System-Prompt leer ist; ist dieses Feld leer, gilt der von deinem Administrator festgelegte, andernfalls der eingebaute. Reiner Text, kein Template. |

![Der Tab „Templates“](../images/settings-templates.png)

Weiter unten stehen für Benutzer, die Agenten verwenden dürfen, die Prompts der Agenten:

![Die Prompts der Agenten im Tab „Templates“](../images/settings-templates-agents.png)

Jedes Feld zeigt, solange es leer ist, den eingebauten Standard in Grau an und hat das Hinweis-Popover mit
**Insert Default Template** sowie den verfügbaren [Variablen und Makros](templates/index.md).

#### Prompt language

**Prompt language** wählt die Sprache der eingebauten Prompts: wofür ein leeres Feld steht (der graue Text ändert sich,
sobald du eine andere Sprache wählst), und damit, was dem Modell für Generierung, Zusammenfassungen, Neufassung, Annotationen
und Impersonate geschickt wird. Auch die Prompts der Plugins, die eigene haben (Arc Outline, Beta Readers, Book Description Generator,
Lore Generator, Manga Generator, SillyTavern Converter, Knowledge Tracker, Audiobook), und die der Agenten richten sich danach.
Die Einstellung ist unabhängig von der Sprache der Oberfläche: Du kannst die Anwendung auf Englisch verwenden und japanische Prompts senden.
Ein Modell befolgt die Anweisungen am besten in der Sprache der Geschichte, wähle also die Sprache, in der deine Bücher geschrieben sind. Nur die
eingebauten Prompts ändern sich: Ein Prompt, den du selbst geschrieben hast, hier oder in einem Buch oder Ordner, bleibt, wie er ist. Ein [Agent](agents.md)
liest seine Prompts und Hinweise in seiner eigenen Sprache (*Language* in den Einstellungen des Agenten), nicht in dieser.

Diese Standardwerte gelten für **jedes Buch, dessen eigenes Feld leer ist**, und zwar sofort - nicht nur für neue Bücher. Ein Buch, das
auf seinem Tab *Prompts* einen eigenen Wert festlegt, behält ihn. Also:

- lege hier fest, was alle deine Bücher gemeinsam haben;
- lege auf dem Tab *Prompts* eines Buches fest, was nur für dieses eine Buch gilt;
- leere das Feld eines Buches, um es wieder auf den Standard aus den *Settings* zurückzusetzen.

### Styles

Die Textstile deiner Bücher: wie der Text der Teile in der Geschichte und im Reader aussieht. Der Tab listet die Stile **Normal**
und **Book** auf, die die Anwendung mitbringt und die nicht geändert werden können (sie sind als *built in* gekennzeichnet), sowie deine eigenen.
Wähle einen Stil aus, um ihn rechts zu bearbeiten; die Schaltflächen unter der Liste:

- **Duplicate** - erstellt aus dem ausgewählten Stil einen eigenen (auch aus einem eingebauten: so fängst du an), mit dem Namen
  *... (copy)*, den du dann umbenennen und ändern kannst;
- **Delete** - löscht einen deiner Stile; ein eingebauter Stil kann nicht gelöscht werden;
- **Set as default** - macht den Stil zu dem, den die Bücher verwenden, sofern sie nicht im Einstellungsmenü der Geschichte
  [einen anderen wählen](books/story-editor.md#text-styles). Der Standardstil ist in der Liste als *default* gekennzeichnet.
- **Export** und **Import** - speichert den ausgewählten Stil als `.style.json`-Datei und fügt die Stile einer solchen Datei zu deinen eigenen hinzu (nicht gespeichert,
  bis du die Einstellungen speicherst). Siehe [Einen Stil teilen](books/styling-guide.md#share-a-style-export-and-import).

Der [Styling-Leitfaden](books/styling-guide.md) geht jede Option durch und bietet einen Beispielstil zum Herunterladen.

![Der Tab „Styles“, mit ausgewähltem Horror-Stil aus dem Styling-Leitfaden](../images/settings-styles.png)

Bei einem eigenen Stil hat das Formular rechts einen **Name**, das Kästchen **For exports (not offered for books)** und zwei Tabs. Ein Stil ist
entweder für Bücher oder für Exporte gedacht: Ein Stil für Exporte wird im [Exportdialog](books/export.md#print-styles) angeboten (die Anwendung bringt
vier mit, die Erscheinungsbilder der HTML-, EPUB-, PDF- und Word-Exporte) und kann nicht der Standardstil der Bücher sein, und ein Stil für Bücher wird
nicht im Exportdialog angeboten. In der Liste sind die Exportstile mit *(export)* gekennzeichnet.

- **Options** - in Gruppen: *Text* (Schriftart, Größe, Zeilenhöhe, Buchstaben- und Wortabstand, Farbe, Ausrichtung, Silbentrennung, der Abstand
  zwischen Absätzen, der **first line indent** von Absätzen und ein **drop cap** nach Überschriften), *Page* (die Breite der Textspalte,
  zentriert, und die **background color**, die die gesamte Fläche hinter dem Text füllt), *Emphasis, links and code* (die Farben von kursivem und fettem Text und von Links, die
  Schriftart für Code), *Quotes*, *Headings* (Schriftart, Größe der ersten Ebene, Farbe, Ausrichtung, Kapitälchen) sowie Symbol und
  Farbe des *Scene break* (`---`). Ein Feld nimmt jeden CSS-Wert an (`1.1rem`, `#336699`, `var(--lumo-body-text-color)`); ein leeres Feld
  behält das Aussehen der Anwendung bei. Die Schriftartfelder bieten gängige Schriftartlisten an und akzeptieren auch deine eigenen.
- **Custom CSS** - eigenes CSS, das nach den Optionen hinzugefügt und innerhalb des Stils angewendet wird, sodass eine Regel, die du schreibst, nur für den
  Text mit diesem Stil gilt: `.chat-message-markdown p { text-indent: 1.5em !important; }` rückt Absätze ein, einfache Deklarationen
  (`font-size: 1.2rem;`) gelten für den gesamten Text. Darunter zeigt **Generated CSS** das Stylesheet, das die Optionen erzeugen (schreibgeschützt).
  Die geschweiften Klammern `{ }` müssen paarweise zusammenpassen, sonst wird der Stil nicht gespeichert.

![Der Tab „Custom CSS“ eines Stils](../images/settings-styles-css.png)

Unter dem Formular zeigt die **Preview** einen Beispieltext in diesem Stil und folgt jeder Änderung, während du tippst.

Wie die anderen Tabs wird der Tab „Styles“ mit dem **Save** der Einstellungen gespeichert, und **Discard Changes** verwirft auch
seine Änderungen: Duplizieren, Bearbeiten, Löschen und das Festlegen des Standards ändern nur die Arbeitskopie, und *Unsaved changes* (sowie
das Schloss) erscheint, sobald du eines davon tust. Ein Stil ohne Namen oder mit eigenem CSS, dessen geschweifte Klammern nicht zusammenpassen, wird
beim Speichern abgelehnt.
<a id="exports"></a>

### Exporte

Womit jedes Dateiformat exportiert wird: Der Tab hat einen Abschnitt für jedes Format, bei dem es etwas einzustellen gibt (**Plain text**, **Markdown**, **HTML**,
**Word**, **PDF**, **EPUB**, **Markdown with front matter**, **Obsidian vault**; klicke auf den Namen, um ihn zu öffnen).

- **Print style** (HTML, Word, PDF und EPUB, die Formate mit Schriften und Farben) – der Stil, den der [Exportdialog](books/export.md) für das
  Format vorauswählt. Anfangs ist das der Look, den die Anwendung für das Format mitbringt (**HTML page**, **PDF book**...); die Liste enthält die
  [Stile für Exporte](#styles), die eingebauten und deine eigenen. Wähle einen anderen, um dieses Format jedes Mal damit zu exportieren, bis du die
  Auswahl im Dialog für einen einzelnen Export änderst.
- **Front matter** (Markdown with front matter und der Obsidian vault) – der YAML-Block, mit dem die Datei beginnt, mit `{{title}}`, `{{author}}`,
  `{{language}}` und `{{exportDate}}`. Ist das Feld leer, gilt der Standardblock.
- **Title page** (jedes Format außer denen für andere Werkzeuge; der Obsidian vault hat sie in der Notiz des Buches) – die Vorlage der Titelseite, eine Handlebars-Vorlage, die Markdown schreibt, mit `{{title}}` und
  `{{author}}` (das Info-Symbol im Feld listet sie auf). Ist das Feld leer, gilt die Standardvorlage: der Titel als Überschrift und darunter der Autor in Kursivschrift.
  Mit **Fill default** im Info-Popover beginnst du mit der Standardvorlage.
- **Authorship statement** (jedes Format außer dem SillyTavern-Chat) – der Text, den das Kontrollkästchen *Include authorship statement* des Exports
  am Ende anfügt: `{{title}}`, `{{author}}`, `{{totalWords}}`, `{{writtenWords}}`, `{{generatedWords}}`, `{{writtenPercent}}`,
  `{{generatedPercent}}` und `{{models}}` (die Modelle, durch Kommas getrennt, leer, wenn es keines gibt). Ist das Feld leer, gilt der Standardtext.

Dies sind deine Versionen: Ein Buch oder ein Ordner kann eigene haben, siehe [Vorlage der Titelseite](books/export.md#title-page-template). Der Tab wird mit dem **Save** der Einstellungen gespeichert, und **Discard Changes** verwirft seine Änderungen, wie bei den anderen. Eine ungültige Vorlage
wird beim Speichern abgelehnt. Ein Stil, den du im Tab Styles anlegst, kann hier ausgewählt werden, nachdem du gespeichert hast.

![Der Tab Exports mit geöffnetem Abschnitt HTML](../images/settings-exports.png)

### Tags

Eine Tabelle aller deiner Tags (die du Büchern, Lorebooks und Lorebook-Einträgen gibst) mit der Anzahl der Objekte, mit denen jeder
Tag verknüpft ist. Klicke auf eine Spaltenüberschrift, um danach zu sortieren. Anders als die anderen Tabs wirkt er sofort: Er gehört nicht zu den
ungespeicherten Änderungen und hat nichts zu speichern.

![Der Tab Tags](../images/settings-tags.png)

| Schaltfläche | |
|---|---|
| **Rename** (Stift) | Fragt nach dem neuen Namen des Tags; jedes Objekt behält den Tag unter dem neuen Namen. |
| **Delete** (Papierkorb) | Fragt nach einer Bestätigung, löscht dann den Tag und entfernt ihn von allen Objekten, die ihn haben. |

Wenn der neue Name der Name eines anderen Tags ist (beim Vergleich der Namen wird die Groß- und Kleinschreibung ignoriert), würden durch das Umbenennen die beiden Tags
gleich, daher wirst du gefragt, ob du sie **zusammenführen** möchtest. Merge überträgt alles, was mit dem umbenannten Tag versehen ist, auf den vorhandenen
Tag und löscht den umbenannten; ein Objekt, das beide hat, hat am Ende den vorhandenen Tag einmal. Bei Cancel ändert sich
nichts, der Tag behält seinen alten Namen.

![Nachfrage, ob zwei Tags zusammengeführt werden sollen](../images/tag-merge.png)

<a id="keyboard-shortcuts"></a>

### Tastenkürzel

Die Tasten der [Tastenkürzel des Story-Editors](books/story-editor.md#keyboard-shortcuts) (sie funktionieren im
Story-Editor am Computer, das [Smartphone-Layout](phone.md) hat keine).
Die Tabelle listet jede Aktion mit ihrer Taste auf, auch die, die [Erweiterungen](extensions/index.md) mitbringen, sowie die Tasten der Schaltflächen im Fenster [Organise](books/folders.md#organise) der Bücherliste. Jeder Eintrag im Einstellungsmenü der Story, im Menü eines Teils und im Rechtsklickmenü seines Textes ist hier eine Aktion (die meisten haben keine Taste, bis du ihnen eine gibst), und die Menüs zeigen die Taste neben dem Eintrag an.

| Schaltfläche | |
|---|---|
| **Record** | Drücke die neue Tastenkombination (Zusatztasten zuerst oder gleichzeitig, z. B. `Ctrl+Shift+K`); ein Klick an eine andere Stelle bricht ab. |
| **Reset to default** | Gibt der Aktion ihre Standardtaste zurück. |
| **Clear** | Die Aktion hat keine Taste. |

Ein roter Hinweis nennt eine Taste, die sich zwei Aktionen teilen, eine Taste, die der Browser für sich selbst behält (`Ctrl+N`, `Ctrl+T`, `Ctrl+W` und dergleichen,
die Seite bekommt sie nie), und `Alt` mit einem Buchstaben (erzeugt auf manchen Tastaturen ein Zeichen, z. B. unter macOS). Eine Taste ohne
`Ctrl`, `Alt` oder `Meta` funktioniert nur, wenn kein Textfeld den Fokus hat. Die Tasten werden wie die anderen Einstellungen mit **Save** gespeichert
und gelten sofort in den geöffneten Storys.

![Einstellungen, Keyboard shortcuts](../images/settings-shortcuts.png)

<a id="notifications"></a>

### Benachrichtigungen

Eine Desktop-Benachrichtigung des Browsers, wenn ein Modell fertig ist, sodass du den Tab verlassen kannst, während es arbeitet. Der Tab hat ein Kontrollkästchen
**Use desktop notifications**, die unten beschriebenen Schaltflächen und eine Liste dessen, was benachrichtigt:

- **Story generation**, **Annotate with AI**, **Annotate with AI (automatic)**, **Redraft**, **Redraft (automatic)**, **Draft Instructions**,
  **Summary**, **Resummarize all summaries** und **Help assistant** sowie das, was [Erweiterungen](extensions/index.md) hinzufügen, benannt nach der Erweiterung
  (*Reviewer: generate a review*, *Lore Generator: generate lore*, *Image Generator: generate the image*, *Arc Outline: generate chapters*...).
  Die mit *(automatic)* gekennzeichneten Einträge des *Manga Generator* sind sein fortlaufender Modus.
- Die mit *(automatic)* gekennzeichneten Einträge sind die Läufe, die das Buch von selbst startet, die [automatische Annotation](books/story-editor.md) nach einer Generierung
  und die darauf folgende Überarbeitung. Sie werden getrennt von dem Dialog ausgewählt, den du selbst öffnest: Ist **Annotate with AI** angehakt und
  **Annotate with AI (automatic)** nicht, läuft die automatische Annotation still; ist nur der automatische Eintrag angehakt, benachrichtigt nur die automatische
  Annotation.
- Ein Lauf, der mit einem Fehler endet, benachrichtigt ebenfalls (*… failed*), einer, den du selbst abbrichst, nicht.

Das Kontrollkästchen schaltet die Benachrichtigungen für dein Konto ein und aktiviert zwei Schaltflächen. **Register this browser** bittet den Browser um die
Berechtigung (durch diesen Klick); die Zeile unter den Schaltflächen gibt an, was dieser Browser sagt: erlaubt, blockiert (erlaube es in den Website-Einstellungen
des Browsers) oder noch nicht gefragt. Die Berechtigung gehört zum Browser, nicht zu deinem Konto: Jeder Browser und jedes Gerät, auf dem du
Benachrichtigungen möchtest, muss einmal registriert werden, das Kontrollkästchen und die Liste sind überall gleich. **Send a test notification** zeigt sofort
eine an, auch während die Seite im Vordergrund ist.

Das Feld **Filter** grenzt die Liste nach Namen ein, **Check shown** und **Uncheck shown** wirken auf die angezeigten Einträge und lassen die anderen,
wie sie sind. Eine Benachrichtigung wird nur angezeigt, während du die Seite nicht ansiehst (ein anderer Tab, oder das Fenster ist nicht im Vordergrund); ein Klick darauf
holt die Seite wieder nach vorn.

Benachrichtigungen benötigen eine `https://`-Adresse oder `localhost`: Unter einer einfachen `http://`-Adresse eines Servers in deinem Netzwerk bietet der Browser
sie nicht an, und der Tab weist darauf hin. Auch ein Tab, den der Browser in den Ruhezustand versetzt hat (meist auf einem Smartphone), kann sie nicht anzeigen. Der Tab wird mit dem
**Save** der Einstellungen gespeichert, wie die anderen.

<a id="phrase-watch-list"></a>

### Beobachtungsliste für Phrasen

Deine [Beobachtungsliste für Phrasen](books/annotations.md#watching-for-phrases), die jedes Buch verwendet (Ordner und Bücher fügen ihre eigenen hinzu), und die
**Annotationsvorlagen**, aus denen ihre Einträge und die Einträge der Ordner und Bücher auswählen: was die Notiz zu einer gefundenen Phrase besagt,
ihren Typ und ob sie dem Modell mitgegeben wird. Gespeichert mit dem **Save** der Einstellungen, wie die anderen Tabs.

![Die Beobachtungsliste für Phrasen in den Einstellungen](../images/settings-phrase-watch.png)
<a id="api-keys"></a>

### API-Schlüssel

Schlüssel für Programme und Skripte, die Marginalia über seine HTTP-API (`/api/v1`) nutzen: Ein Programm sendet den Schlüssel im Header
`Authorization: Bearer <key>` und tut in deinen Büchern, was du selbst tun könntest. Nur für Administratoren und Benutzer mit der Berechtigung
[*API access*](administration/permissions.md); ohne sie weist der Tab darauf hin.

![Der Tab für API-Schlüssel](../images/settings-api-keys.png)

![Ein neuer Schlüssel, einmalig angezeigt](../images/api-key-created.png)

**New API key** fragt nach einem **Name** (was den Schlüssel verwendet, damit du weißt, welchen du widerrufen musst), dem **Access** und danach, wann er abläuft: **Expires** (nach einer Anzahl von Tagen oder nie, wenn das Feld leer ist). Der Zugriff ist eine beliebige Kombination aus:

| Access | |
|---|---|
| **Read** | Deine Bücher und Ordner sowie die Befehle, die nur lesen. |
| **Write** | Jeder Befehl, auch solche, die ändern oder löschen; schließt *Read* ein. |
| **Update the installation** | Nur für Administratoren: das [Update](administration/updates.md) der Installation (sein Status, sein Protokoll, das Starten). |
| **Manage the extensions** | Nur für Administratoren: [Erweiterungen](administration/extensions.md) installieren, aktualisieren, anhalten und entfernen. |

Jeder Schlüssel kann die Version von Marginalia lesen. Gib einem Schlüssel nur das, was sein Programm braucht: Ein Skript, das Plugins installiert, braucht nur
*Manage the extensions*, und ein solcher Schlüssel kann deine Bücher nicht anrühren. Das Update und die Erweiterungen funktionieren für einen Schlüssel nicht mehr, sobald sein Besitzer kein Administrator mehr ist; sein übriger
Zugriff bleibt erhalten.

Der Schlüssel wird nur einmal angezeigt, direkt nachdem er erstellt wurde: Kopiere ihn dann, denn Marginalia speichert nur einen Fingerabdruck davon und kann ihn nicht erneut anzeigen. Die
Liste zeigt deine Schlüssel mit dem Anfang jedes Schlüssels, wann er erstellt wurde, wann er abläuft und wann er zuletzt verwendet wurde; die Schaltfläche mit dem Papierkorb
**widerruft** einen Schlüssel, und die Programme, die ihn verwenden, verlieren sofort den Zugriff. Die Schaltfläche mit dem Stift **bearbeitet** einen Schlüssel: seinen Namen, seinen Zugriff und
die Tage bis zum Ablauf (leer: nie; die verbleibenden Tage sind bereits eingetragen, und ein abgelaufener Schlüssel behält sein Ablaufdatum, sofern du nicht
neue Tage eingibst). Der Schlüssel selbst bleibt derselbe, sodass die Programme, die ihn verwenden, mit dem neuen Zugriff weiterarbeiten. Ein Schlüssel funktioniert auch dann nicht mehr, wenn er
abläuft und wenn ein Administrator die Berechtigung entzieht. Die Schlüssel werden gespeichert, wenn du sie erstellst, bearbeitest oder widerrufst, nicht über das
**Save** der Einstellungen.

**Die API-Seite**: Öffne `/api/v1/` deines Marginalia in einem Browser (zum Beispiel `https://marginalia.example.org/api/v1/`), um jeden
Aufruf, seine Argumente und seine Antworten zu sehen. Füge oben einen Schlüssel in **API key** ein: Die Seite listet dann auch jeden Befehl auf, den dieser Schlüssel
ausführen darf, jeweils mit seinen Argumenten, und **Try it out** → **Execute** sendet den Aufruf mit diesem Schlüssel und zeigt die Antwort. Die Aufrufe sind
echt: Ein Befehl ändert dein Buch, ein Update startet den Server neu. Die Seite behält den Schlüssel nur, solange der Browser-Tab geöffnet ist, und nie auf der Festplatte.

Die Liste deiner Bücher nennt den [Ordner](books/folders.md), in dem jedes Buch liegt (seinen Namen und seinen Pfad), und die Liste deiner Ordner
zeigt, wie sie verschachtelt sind und welche Bücher jeder enthält. Ein Buch, bei dem auf seinem
[Tab About](books/managing-books.md#the-about-tab) die Option **Only in the extended API** angehakt ist, wird in beiden Listen weggelassen, sofern das Programm nicht nach allen Büchern fragt (`?all`); ein
Programm kann trotzdem über seine UUID damit arbeiten.

Für Entwickler sind die Aufrufe im [Entwicklerhandbuch](../developer/api.md) beschrieben.

### Extension Settings

Einstellungen der installierten [Erweiterungen](extensions/index.md), ein Abschnitt pro Erweiterung (zum Beispiel *Reviewer Settings*
und *SideQuery Settings*). Sie werden mit derselben Schaltfläche **Save** gespeichert. Der Tab ist leer, wenn keine Erweiterung mit
Einstellungen installiert ist.

![Der Tab Extension Settings mit den Einstellungen des Lore Generator](../images/settings-extensions.png)
