---
label: Konto & Einstellungen
order: 920
icon: person
---

# Konto & Einstellungen

Alles, was Sie in Marginalia erstellen, gehört zu Ihrem Konto: Bücher, Lorebooks, Tags, Inferenzanbieter, Protokolle
und Einstellungen. Andere Benutzer sehen diese Dinge nicht (außer Büchern, die Sie [veröffentlichen](books/publishing.md)), und Sie sehen die der anderen nicht.

<a id="your-account"></a>

## Ihr Konto

Die Schaltflächen unten im Arbeitsbereich:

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

- geben Sie bei jeder Änderung Ihr **aktuelles Passwort** ein (lassen Sie das Feld leer, wenn Ihr Konto kein Passwort hat);
- um das Passwort zu ändern, geben Sie das neue in beide Passwortfelder ein;
- lassen Sie beide Passwortfelder leer, um nur den Namen zu ändern und das Passwort zu behalten;
- setzen Sie den Haken bei **Log out everywhere else (other browsers and all saved logins)**, um Ihr Konto auf allen anderen Geräten abzumelden,
  ohne das Passwort zu ändern, siehe unten;
- der Benutzername darf nicht von einem anderen Konto verwendet werden, auch nicht in anderer Groß- und Kleinschreibung, und er darf
  `/ \ : * ? " < > |` nicht enthalten, nicht mit einem Punkt beginnen oder enden und nicht auf `-deleted` enden. Wenn Sie ihn ändern, ziehen Ihre Dateien mit um,
  und Ihr Konto wird auf Ihren anderen Geräten abgemeldet.

Klicken Sie zum Speichern auf **OK**. Ist das aktuelle Passwort falsch, wird nichts gespeichert.

Wenn Sie das Passwort ändern, enden alle gespeicherten Anmeldungen (*Save login*) auf jedem Gerät, auch auf diesem: Dort muss man sich
erneut mit dem neuen Passwort anmelden. Auch Ihre anderen gerade offenen Sitzungen (ein Browser auf einem anderen Gerät, der noch
den Arbeitsbereich anzeigt) werden beendet; nur die Sitzung, in der Sie gerade arbeiten, läuft weiter. Wenn ein Gerät verloren gegangen oder Ihr Passwort bekannt geworden ist,
wird dieses Gerät durch das Ändern des Passworts abgemeldet.

**Log out everywhere else** bewirkt dasselbe ohne neues Passwort: Jede gespeicherte Anmeldung Ihres Kontos wird vergessen und
jede andere offene Sitzung beendet. Nutzen Sie diese Option, wenn Sie irgendwo angemeldet geblieben sind, zum Beispiel auf einem Computer, der
nicht Ihnen gehört. Wie jede andere Änderung in diesem Dialog erfordert sie Ihr aktuelles Passwort. Die Sitzung, in der Sie sich befinden, bleibt bestehen, aber
ihre gespeicherte Anmeldung wird ebenfalls vergessen, sodass auch dieser Browser beim nächsten Mal nach dem Passwort fragt.

Eine Generierung, die von einer beendeten Sitzung gestartet wurde (auch beim Abmelden), wird mit ihr abgebrochen; Agenten arbeiten weiter, und Sie finden
ihre Ergebnisse, wenn Sie zurückkommen.

<a id="language"></a>

### Sprache

Mit der Auswahl **Language** über den Schaltflächen stellen Sie die Benutzeroberfläche auf eine andere Sprache um. Die Wahl wird in
Ihrem Konto gespeichert: Die Seite wird in der neuen Sprache neu geladen, ebenso jede andere Seite, die Sie offen haben (auch auf einem anderen
Gerät), und die Sprache wird bei der nächsten Anmeldung wieder verwendet. Der Anmeldebildschirm selbst erscheint immer in der Standardsprache.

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
bereits in einem anderen Tab offen ist, ändert sich erst beim Neuladen. Diagramme und die Beziehungskarte übernehmen die Farben des Designs,
wenn sie geöffnet werden.

![Der Arbeitsbereich im hellen Design](../images/theme-light.png)

<a id="logging-in"></a>

### Anmelden

**Save login** auf dem Anmeldebildschirm hält Sie auf diesem Gerät 30 Tage lang angemeldet (auf einem Server ist dafür HTTPS erforderlich, siehe
[Server (Docker)](getting-started/docker-server.md#https-and-reverse-proxy)). **Logout** beendet das.

Ein Konto kann ein leeres Passwort haben; dann melden Sie sich nur mit dem Benutzernamen an. Wenn ein Administrator Ihr
vergessenes Passwort gelöscht hat, melden Sie sich auf diese Weise an und legen Sie sofort mit **Change Password** ein neues fest. Ein leeres Passwort ist praktisch für die Desktop-App auf
Ihrem eigenen Computer, verwenden Sie es aber niemals auf einem Server, den andere erreichen können.

<a id="settings"></a>

## Einstellungen

Der Tab **Settings** enthält Ihre Voreinstellungen für alle Ihre Bücher.

![Der Tab Settings](../images/settings-defaults.png)

Oben befinden sich drei Schaltflächen:

- **Import Backup as New Book** - erstellt ein Buch aus einer Sicherungsdatei, siehe
  [Buchsicherungen](books/backups.md#importing-a-backup-as-a-new-book);
- **Discard Changes** - verwirft die nicht gespeicherten Änderungen und lädt die gespeicherten Einstellungen erneut;
- **Save** - speichert die Einstellungen.

!!!info Nicht gespeicherte Änderungen
Einstellungen werden nicht automatisch gespeichert. Sobald Sie ein Feld ändern (auch Einstellungen von Erweiterungen), erscheint oben
*Unsaved changes*, und die anderen Tabs, **Admin** und **Logout** werden gesperrt. Klicken Sie auf **Save** oder **Discard Changes**, um
sie wieder freizugeben.
!!!

<a id="general-settings"></a>

### Allgemeine Einstellungen

| Feld | |
|---|---|
| **Default Model** | Der [Inferenzanbieter](inference-providers.md), mit dem neue Bücher beginnen. |
| **Default Protocol** | Das [Protokoll](protocols.md), mit dem neue Bücher beginnen. |
| **Default model for annotating**, **Default protocol for annotating** | Das Modell, das [einen Teil annotiert](books/annotations.md#letting-a-model-annotate), wenn Sie für den Durchlauf kein anderes wählen. Leer bedeutet: das Modell des Buchs. |
| **Backup Strategy** | Automatische [Buchsicherungen](books/backups.md#automatic-backups) für Bücher ohne eigene Strategie: *No Backups*, *After N Messages* oder *After N Minutes*, mit der Zahl daneben. |
| **Versions kept per part** | Wie viele frühere Versionen des Textes eines Teils der [Verlauf](books/version-history.md#how-many-versions-are-kept) für alle Ihre Bücher aufbewahrt, sofern nicht ein Ordner, ein Buch oder der Administrator dies stärker begrenzt. Ein leeres Feld setzt hier keine Grenze; bei **0** wird kein Verlauf aufbewahrt. |
| **Parts loaded at once in the story** | Wie viele Teile eines Buchs die [Geschichte](books/story-editor.md) und der [Viewer](books/publishing.md) geladen halten. Die Geschichte beginnt mit den letzten Teilen, der Viewer dort, wo Sie zu lesen aufgehört haben (oder mit den ersten Teilen); die Teile davor und danach werden beim Scrollen geladen, und die weit entfernten werden wieder verworfen. Ein leeres Feld lädt alle Teile auf einmal. |
| **Minutes a paused run waits** | Wie lange ein Durchlauf, den Sie im [Fenster der Durchläufe](books/story-editor.md#the-panel-of-the-runs) angehalten haben ([was auf einen generierten Teil folgt](books/story-editor.md#what-follows-a-generated-part), **Write automatically** des Planers), vor seinem nächsten Schritt wartet, wenn Sie nicht auf **Resume** klicken. Standardmäßig 15; bei **0** wartet er, bis Sie ihn fortsetzen. |
| **Daily goal: words written**, **Daily goal: minutes of editing** | Das Tagesziel für den Kalender der [Schreibstatistik](books/statistics.md#the-daily-goal): die Wörter, die Sie selbst schreiben, und die Minuten, die Sie bearbeiten, über alle Ihre Bücher hinweg. Leer bedeutet: kein Ziel. |
| **Record writing statistics**, **Keep statistics for (months)** | Ob Ihre [Schreibstatistik](books/statistics.md#privacy-clearing-not-recording-keeping-less) erfasst wird und wie viele Monate davon aufbewahrt werden (leer oder 0: alle). Ein Administrator kann die Erfassung für alle abschalten und eine kürzere Dauer festlegen. |

*Default Model* und *Default Protocol* werden nur beim Erstellen eines Buchs verwendet; wenn Sie sie ändern, ändern sich bestehende
Bücher nicht. Die Erweiterung [Lore Generator](extensions/lore-generator.md) hat kein Buch und generiert mit diesen Voreinstellungen. Die Sicherungsstrategie gilt für alle Bücher ohne *Per manuscript override*, ab ihrem nächsten generierten Teil.
<a id="templates"></a>

### Vorlagen

Die Standardwerte für die [Buch-Prompts](books/prompts.md):

| Feld | |
|---|---|
| **Prompt language** | Die Sprache der eingebauten Prompts: Englisch (der Standard), Japanisch, Französisch, Spanisch, Deutsch, Italienisch, Koreanisch oder Chinesisch, wenn die [chinesische Lokalisierung](extensions/chinese-localization.md) geladen ist. Siehe unten [Prompt-Sprache](#prompt-language). |
| **Master Template** | Der Rahmen des Prompts, siehe [Master-Vorlage](books/prompts.md#master-template). |
| **Point of View (POV)**, **Tense** | Die Erzählperspektive und die Zeitform. |
| **Style** | Vorgaben zu Stil und Ton. |
| **Default User Prompt** | Die Anfrage für jeden Teil, siehe [User-Prompt](books/prompts.md#user-prompt). |
| **Default Summary Prompt** | Die Anfrage für eine [Zusammenfassung](books/summaries.md#the-summary-prompt). |
| **Default Meta Summary Prompt** | Die Anfrage für eine [Meta-Zusammenfassung](books/summaries.md#the-meta-summary-prompt), die Zusammenfassungen zusammenführt. |
| **Redraft System Prompt**, **Redraft Prompt** | Die Systemnachricht und die letzte Nachricht einer [Neufassung](books/story-editor.md#redrafting-a-part) eines Teils, siehe [Redraft-Prompt](books/prompts.md#redraft-prompt). |
| **Annotate System Prompt**, **Annotate Prompt** | Die Systemnachricht und die letzte Nachricht der Anfrage, mit der ein Modell einen Teil [annotieren](books/annotations.md#letting-a-model-annotate) soll, siehe [Annotate-Prompt](books/prompts.md#annotate-prompt). |
| **Annotate Instructions** | Worauf das Modell beim Annotieren achtet, für die Bücher und Ordner, die nichts festlegen, siehe [Annotate-Prompt](books/prompts.md#annotate-prompt). |
| **Impersonate Prompt** | Die Anfrage, mit der ein Modell an Ihrer Stelle [die Anweisungen](books/story-editor.md#drafting-the-instructions) für den nächsten Zug entwerfen soll, siehe [Impersonate-Prompt](books/prompts.md#impersonate-prompt). |
| **Compaction prompt of agents** | Nur für Benutzer, die [Agenten](agents.md) verwenden dürfen. Worum Ihre Agenten gebeten werden, wenn Sie sie mit [`/compact`](agents.md#running-a-command-yourself) verdichten, falls deren eigener Verdichtungs-Prompt leer ist; ist dieses Feld leer, gilt der Prompt, den Ihr Administrator festgelegt hat, sonst der eingebaute. |
| **Instructions of agents (agents.md)** | Nur für Benutzer, die [Agenten](agents.md) verwenden dürfen. Ihre Anweisungen für die Agenten, die keine eigenen haben; sie werden bei jedem Lauf zu deren Prompt hinzugefügt. Leer bedeutet keine. |
| **Message to a URL when an agent needs you**, **Format of the message**, **Also when the application is open**, **Send a test message** | Nur für Benutzer mit der Berechtigung [*Notifications*](administration/permissions.md) (und nicht nur für jene, die [Agenten](agents.md) verwenden), im Tab *General*, und nur, wenn Ihr Administrator es erlaubt. Wohin eine kurze Nachricht geschickt werden soll, wenn ein Agent etwas fragt, auf Sie wartet, fertig ist oder scheitert und Sie die Anwendung geschlossen haben: siehe [Wenn Sie nicht da sind](agents.md#when-you-are-not-there). |
| **System prompt of agents** | Nur für Benutzer, die [Agenten](agents.md) verwenden dürfen. Was Ihren Agenten als ihre Rolle vorgegeben wird, wenn deren eigener System-Prompt leer ist; ist dieses Feld leer, gilt der Prompt, den Ihr Administrator festgelegt hat, sonst der eingebaute. Reiner Text, keine Vorlage. |

![Der Tab „Templates“](../images/settings-templates.png)

Weiter unten stehen für Benutzer, die Agenten verwenden dürfen, die Prompts der Agenten:

![Die Prompts der Agenten im Tab „Templates“](../images/settings-templates-agents.png)

Jedes Feld zeigt, solange es leer ist, den eingebauten Standard in Grau an und hat das Hinweis-Popover mit
**Insert Default Template** und den verfügbaren [Variablen und Makros](templates/index.md).

<a id="prompt-language"></a>

#### Prompt-Sprache

**Prompt language** wählt die Sprache der eingebauten Prompts: wofür ein leeres Feld steht (der graue Text ändert sich,
sobald Sie eine andere Sprache wählen), und damit, was dem Modell für Generierung, Zusammenfassungen, Neufassungen,
Annotationen und Impersonate geschickt wird. Auch die Prompts der Plugins, die eigene haben (Arc Outline, Beta Readers,
Book Description Generator, Lore Generator, Manga Generator, SillyTavern Converter, Knowledge Tracker, Audiobook), und
die der Agenten richten sich danach. Die Einstellung ist unabhängig von der Sprache der Oberfläche: Sie können die
Anwendung auf Englisch verwenden und japanische Prompts senden. Ein Modell folgt den Anweisungen am besten in der
Sprache der Geschichte, wählen Sie also die, in der Ihre Bücher geschrieben sind. Nur die eingebauten Prompts ändern
sich: Ein Prompt, den Sie selbst geschrieben haben, hier oder in einem Buch oder Ordner, bleibt, wie er ist. Ein
[Agent](agents.md) liest seine Prompts und Hinweise in seiner eigenen Sprache (*Language* in den Einstellungen des
Agenten), nicht in dieser.

Diese Standardwerte gelten sofort für **jedes Buch, dessen eigenes Feld leer ist** – nicht nur für neue Bücher. Ein
Buch, das in seinem Tab *Prompts* einen eigenen Wert festlegt, behält ihn. Also:

- legen Sie hier fest, was alle Ihre Bücher gemeinsam haben;
- legen Sie im Tab *Prompts* eines Buches fest, was nur für dieses Buch gilt;
- leeren Sie das Feld eines Buches, um zum Standard aus *Settings* zurückzukehren.

<a id="styles"></a>

### Stile

Die Textstile Ihrer Bücher: wie der Text der Teile in der Geschichte und im Lesemodus aussieht. Der Tab listet die Stile
**Normal** und **Book** auf, die die Anwendung mitbringt und die nicht geändert werden können (sie sind mit *built in*
gekennzeichnet), sowie Ihre eigenen. Wählen Sie einen Stil aus, um ihn rechts zu bearbeiten; die Schaltflächen unter der
Liste:

- **Duplicate** – erstellt aus dem ausgewählten Stil einen eigenen (auch aus einem eingebauten: So fangen Sie an) mit dem
  Namen *... (copy)*, den Sie dann umbenennen und ändern können;
- **Delete** – löscht einen Ihrer Stile; ein eingebauter Stil kann nicht gelöscht werden;
- **Set as default** – macht den Stil zu demjenigen, den die Bücher verwenden, sofern sie im Einstellungsmenü der
  Geschichte keinen [anderen wählen](books/story-editor.md#text-styles). Der Standardstil ist in der Liste mit *default* gekennzeichnet.
- **Export** und **Import** – speichern den ausgewählten Stil als `.style.json`-Datei und fügen die Stile aus einer solchen Datei
  zu Ihren eigenen hinzu (sie werden erst gespeichert, wenn Sie die Einstellungen speichern). Siehe [Einen Stil teilen](books/styling-guide.md#share-a-style-export-and-import).

Der [Leitfaden zur Gestaltung](books/styling-guide.md) geht alle Optionen durch und enthält einen Beispielstil zum Herunterladen.

![Der Tab „Styles“, mit ausgewähltem Horror-Stil aus dem Leitfaden zur Gestaltung](../images/settings-styles.png)

Bei einem eigenen Stil hat das Formular rechts einen **Name**, das Kontrollkästchen **For exports (not offered for books)** und zwei Tabs. Ein Stil ist
entweder für Bücher oder für Exporte gedacht: Ein Stil für Exporte wird im [Export-Dialog](books/export.md#print-styles) angeboten (die Anwendung bringt
vier mit, die Erscheinungsbilder der Exporte als HTML, EPUB, PDF und Word) und kann nicht der Standardstil der Bücher sein, und ein Stil für Bücher wird
im Export-Dialog nicht angeboten. Die Liste kennzeichnet die Export-Stile mit *(export)*.

- **Options** – in Gruppen: *Text* (Schriftart, Größe, Zeilenhöhe, Zeichen- und Wortabstand, Farbe, Ausrichtung, Silbentrennung, der Abstand
  zwischen Absätzen, der **Erstzeileneinzug** der Absätze und eine **Initiale** nach Überschriften), *Page* (die Breite der
  zentrierten Textspalte und die **Hintergrundfarbe**, die die gesamte Fläche hinter dem Text füllt), *Emphasis, links and code* (die Farben von kursivem und fettem Text und von Links, die
  Schriftart für Code), *Quotes*, *Headings* (Schriftart, Größe der ersten Ebene, Farbe, Ausrichtung, Kapitälchen) sowie Symbol und
  Farbe des *Scene break* (`---`). In ein Feld kann jeder CSS-Wert eingetragen werden (`1.1rem`, `#336699`, `var(--lumo-body-text-color)`); ein leeres Feld
  behält das Aussehen der Anwendung bei. Die Schriftfelder bieten gängige Schriftkombinationen an und nehmen auch Ihre eigenen an.
- **Custom CSS** – Ihr eigenes CSS, das nach den Optionen hinzugefügt und innerhalb des Stils angewendet wird, sodass eine Regel, die Sie schreiben, nur für
  den Text mit diesem Stil gilt: `.chat-message-markdown p { text-indent: 1.5em !important; }` rückt Absätze ein, einfache Deklarationen
  (`font-size: 1.2rem;`) gelten für den gesamten Text. Darunter zeigt **Generated CSS** das Stylesheet, das aus den Optionen entsteht (nur lesbar).
  Die geschweiften Klammern `{ }` müssen paarweise zusammenpassen, sonst wird der Stil nicht gespeichert.

![Der Tab „Custom CSS“ eines Stils](../images/settings-styles-css.png)

Unter dem Formular zeigt die **Preview** einen Beispieltext in diesem Stil und folgt jeder Änderung, während Sie tippen.

Wie die anderen Tabs wird auch der Tab „Styles“ mit dem **Save** der Einstellungen gespeichert, und **Discard Changes** verwirft auch seine
Änderungen: Duplizieren, Bearbeiten, Löschen und das Festlegen des Standards ändern nur die Arbeitskopie, und *Unsaved changes* (sowie
das Schloss) erscheint, sobald Sie eines davon tun. Ein Stil ohne Namen oder eigenes CSS, dessen geschweifte Klammern nicht zusammenpassen, wird
beim Speichern abgelehnt.
<a id="exports"></a>

### Exporte

Womit jedes Dateiformat exportiert wird: Der Tab hat für jedes Format, bei dem es etwas einzustellen gibt, einen eigenen Abschnitt (**Plain text**, **Markdown**, **HTML**,
**Word**, **PDF**, **EPUB**, **Markdown with front matter**, **Obsidian vault**; klicke auf den Namen, um ihn zu öffnen).

- **Print style** (HTML, Word, PDF und EPUB, also die Formate mit Schriften und Farben) - der Stil, den der [Exportdialog](books/export.md) für das
  Format vorauswählt. Anfangs ist das das Aussehen, das die Anwendung für das Format mitbringt (**HTML page**, **PDF book**...); die Liste enthält die
  [Stile für Exporte](#styles), die eingebauten und deine eigenen. Wähle einen anderen, um dieses Format jedes Mal darin zu exportieren, bis du die
  Auswahl im Dialog für einen einzelnen Export änderst.
- **Front matter** (Markdown mit Front Matter und der Obsidian-Vault) - der YAML-Block am Anfang der Datei, mit `{{title}}`, `{{author}}`,
  `{{language}}` und `{{exportDate}}`. Bleibt das Feld leer, wird der Standardblock verwendet.
- **Title page** (alle Formate außer denen für andere Werkzeuge; beim Obsidian-Vault steht sie in der Notiz des Buchs) - die Vorlage für die Titelseite, eine Handlebars-Vorlage, die Markdown schreibt, mit `{{title}}` und
  `{{author}}` (das Info-Symbol im Feld listet sie auf). Bleibt das Feld leer, gilt die Standardvorlage: der Titel als Überschrift und darunter der Autor in Kursivschrift.
  **Fill default** im Info-Popover gibt dir die Standardvorlage als Ausgangspunkt.
- **Authorship statement** (alle Formate außer dem SillyTavern-Chat) - der Text, den das Kontrollkästchen *Include authorship statement* beim Export
  am Ende anfügt: `{{title}}`, `{{author}}`, `{{totalWords}}`, `{{writtenWords}}`, `{{generatedWords}}`, `{{writtenPercent}}`,
  `{{generatedPercent}}` und `{{models}}` (die Modelle durch Kommas getrennt, leer, wenn es keines gibt). Bleibt das Feld leer, wird der Standardtext verwendet.

Das sind deine Versionen: Ein Buch oder ein Ordner kann eigene haben, siehe [Vorlage für die Titelseite](books/export.md#title-page-template). Der Tab wird mit dem **Save** der Einstellungen gespeichert, und **Discard Changes** verwirft seine Änderungen, wie bei den anderen Tabs. Eine ungültige Vorlage
wird beim Speichern abgelehnt. Ein Stil, den du im Tab „Styles“ anlegst, kann hier ausgewählt werden, nachdem du gespeichert hast.

![Der Tab „Exports“ mit geöffnetem HTML-Abschnitt](../images/settings-exports.png)

### Tags

Eine Tabelle aller deiner Tags (die du Büchern, Lorebooks und Lorebook-Einträgen gibst) mit der Anzahl der Objekte, mit denen jedes
Tag verknüpft ist. Klicke auf eine Spaltenüberschrift, um danach zu sortieren. Anders als die übrigen Tabs wirkt dieser sofort: Er gehört nicht zu den
ungespeicherten Änderungen und es gibt nichts zu speichern.

![Der Tab „Tags“](../images/settings-tags.png)

| Schaltfläche | |
|---|---|
| **Rename** (Stift) | Fragt nach dem neuen Namen des Tags; jedes Objekt behält das Tag unter dem neuen Namen. |
| **Delete** (Papierkorb) | Bittet um Bestätigung, löscht dann das Tag und entfernt es von allen Objekten, die es haben. |

Ist der neue Name bereits der Name eines anderen Tags (Groß- und Kleinschreibung wird beim Vergleich ignoriert), würde das Umbenennen die beiden Tags
gleich machen. Deshalb wirst du gefragt, ob du sie **zusammenführen** möchtest. Beim Zusammenführen wandert alles, was mit dem umbenannten Tag versehen ist, zum vorhandenen
Tag, und das umbenannte wird gelöscht; ein Objekt, das beide hat, trägt danach das vorhandene Tag einmal. Brichst du ab, ändert sich
nichts, und das Tag behält seinen alten Namen.

![Nachfrage, ob zwei Tags zusammengeführt werden sollen](../images/tag-merge.png)

<a id="keyboard-shortcuts"></a>

### Tastenkürzel

Die Tasten der [Tastenkürzel im Story-Editor](books/story-editor.md#keyboard-shortcuts) (sie funktionieren im Story-Editor
am Computer, das [Smartphone-Layout](phone.md) hat keine).
Die Tabelle führt jede Aktion mit ihrer Taste auf, auch die, die [Erweiterungen](extensions/index.md) mitbringen, sowie die Tasten der Schaltflächen im Fenster [Organise](books/folders.md#organise) der Bücherliste. Jeder Punkt im Einstellungsmenü der Story, im Menü eines Teils und im Rechtsklickmenü seines Textes ist hier eine Aktion (die meisten haben keine Taste, bis du ihnen eine gibst), und die Menüs zeigen die Taste neben dem Menüpunkt an.

| Schaltfläche | |
|---|---|
| **Record** | Drücke die neue Tastenkombination (Zusatztasten zuerst oder gleichzeitig, z. B. `Ctrl+Shift+K`); ein Klick an eine andere Stelle bricht ab. |
| **Reset to default** | Gibt der Aktion ihre Standardtaste zurück. |
| **Clear** | Die Aktion hat keine Taste. |

Ein roter Hinweis nennt eine Taste, die sich zwei Aktionen teilen, eine Taste, die der Browser für sich behält (`Ctrl+N`, `Ctrl+T`, `Ctrl+W` und Ähnliches,
die Seite bekommt sie nie), und `Alt` mit einem Buchstaben (erzeugt auf manchen Tastaturen ein Zeichen, z. B. unter macOS). Eine Taste ohne
`Ctrl`, `Alt` oder `Meta` funktioniert nur, wenn kein Textfeld den Fokus hat. Die Tasten werden wie die anderen
Einstellungen mit **Save** gespeichert und gelten sofort in den geöffneten Storys.

![Einstellungen, Tastenkürzel](../images/settings-shortcuts.png)

<a id="notifications"></a>

### Benachrichtigungen

Eine Desktop-Benachrichtigung des Browsers, wenn ein Modell fertig ist, damit du den Tab verlassen kannst, während es arbeitet. Der Tab hat ein Kontrollkästchen
**Use desktop notifications**, die unten beschriebenen Schaltflächen und eine Liste dessen, was benachrichtigt:

- **Story generation**, **Annotate with AI**, **Annotate with AI (automatic)**, **Redraft**, **Redraft (automatic)**, **Draft Instructions**,
  **Summary**, **Resummarize all summaries** und **Help assistant** sowie das, was [Erweiterungen](extensions/index.md) hinzufügen, benannt nach der Erweiterung
  (*Reviewer: generate a review*, *Lore Generator: generate lore*, *Image Generator: generate the image*, *Arc Outline: generate chapters*...).
  Die mit *(automatic)* markierten Einträge des *Manga Generator* sind sein fortlaufender Modus.
- Die mit *(automatic)* markierten Einträge sind die Läufe, die das Buch von selbst startet: die [automatische Anmerkung](books/story-editor.md) nach einer Generierung
  und die darauf folgende Überarbeitung. Sie werden getrennt von dem Dialog ausgewählt, den du selbst öffnest: Ist **Annotate with AI** angehakt und
  **Annotate with AI (automatic)** nicht, läuft die automatische Anmerkung still; ist nur der automatische Eintrag angehakt, benachrichtigt nur die automatische
  Anmerkung.
- Ein Lauf, der mit einem Fehler endet, benachrichtigt ebenfalls (*… failed*), einer, den du selbst stoppst, nicht.

Das Kontrollkästchen schaltet die Benachrichtigungen für dein Konto ein und aktiviert zwei Schaltflächen. **Register this browser** bittet den Browser um die
Berechtigung (durch diesen Klick); die Zeile unter den Schaltflächen zeigt, was dieser Browser meldet: erlaubt, blockiert (erlaube es in den Website-Einstellungen
des Browsers) oder noch nicht gefragt. Die Berechtigung gehört zum Browser, nicht zu deinem Konto: Jeder Browser und jedes Gerät, in dem du
Benachrichtigungen haben möchtest, muss einmal registriert werden; das Kontrollkästchen und die Liste sind überall gleich. **Send a test notification** zeigt sofort eine
an, auch während die Seite im Vordergrund ist.

Das Feld **Filter** grenzt die Liste nach Namen ein, **Check shown** und **Uncheck shown** wirken auf die angezeigten Einträge und lassen die anderen, wie
sie sind. Eine Benachrichtigung erscheint nur, während du die Seite nicht ansiehst (anderer Tab, oder das Fenster ist nicht im Vordergrund); ein Klick darauf
holt die Seite zurück.

Benachrichtigungen brauchen eine `https://`-Adresse oder `localhost`: Bei einer einfachen `http://`-Adresse eines Servers in deinem Netzwerk bietet der Browser sie
nicht an, und der Tab weist darauf hin. Auch ein Tab, den der Browser in den Ruhezustand versetzt hat (meist auf dem Smartphone), kann sie nicht anzeigen. Der Tab wird wie die anderen mit dem
**Save** der Einstellungen gespeichert.

<a id="phrase-watch-list"></a>

### Phrasen-Beobachtungsliste

Deine [Phrasen-Beobachtungsliste](books/annotations.md#watching-for-phrases), die jedes Buch verwendet (Ordner und Bücher ergänzen ihre eigenen), und die
**Anmerkungsvorlagen**, aus denen ihre Einträge und die Einträge der Ordner und Bücher wählen: was die Notiz zu einer gefundenen Phrase besagt,
welchen Typ sie hat und ob sie dem Modell mitgegeben wird. Gespeichert wird wie bei den anderen Tabs mit dem **Save** der Einstellungen.

![Die Phrasen-Beobachtungsliste in den Einstellungen](../images/settings-phrase-watch.png)
<a id="api-keys"></a>

### API-Schlüssel

Schlüssel für Programme und Skripte, die Marginalia über seine HTTP-API (`/api/v1`) nutzen: Ein Programm sendet den Schlüssel im Header
`Authorization: Bearer <key>` und kann dann in Ihren Büchern alles tun, was Sie selbst tun könnten. Nur für Administratoren und Benutzer mit der Berechtigung
[*API access*](administration/permissions.md), oder für alle, wenn der Administrator die API für jeden Benutzer geöffnet hat; ohne diese Berechtigung weist der Tab
darauf hin. Der Administrator kann API-Schlüssel auch abschalten (**Admin → API access**); auch darauf weist der Tab dann hin.

![Der Tab für API-Schlüssel](../images/settings-api-keys.png)

![Ein neuer Schlüssel, der nur einmal angezeigt wird](../images/api-key-created.png)

**New API key** fragt nach einem **Name** (was den Schlüssel verwendet, damit Sie wissen, welchen Sie widerrufen müssen), dem **Access** und danach, wann er
abläuft (**Expires**: nach einer Anzahl von Tagen, oder nie, wenn das Feld leer ist). Der Zugriff ist eine beliebige Kombination aus:

| Zugriff | |
|---|---|
| **Read** | Ihre Bücher und Ordner sowie die Befehle, die nur lesen. |
| **Write** | Jeder Befehl, auch solche, die ändern oder löschen; schließt *Read* ein. |
| **Update the installation** | Nur für Administratoren: die [Aktualisierung](administration/updates.md) der Installation (ihr Status, ihr Protokoll, ihr Start). |
| **Manage the extensions** | Nur für Administratoren: [Erweiterungen](administration/extensions.md) installieren, aktualisieren, anhalten und entfernen. |

Jeder Schlüssel kann die Version von Marginalia lesen. Geben Sie einem Schlüssel nur, was sein Programm braucht: Ein Skript, das Plugins installiert, braucht nur
*Manage the extensions*, und ein solcher Schlüssel kann Ihre Bücher nicht anrühren. Die Aktualisierung und die Erweiterungen funktionieren für einen Schlüssel nicht mehr, wenn sein Besitzer kein Administrator mehr ist; sein übriger
Zugriff bleibt bestehen.

Der Schlüssel wird nur einmal angezeigt, direkt nachdem er erstellt wurde: Kopieren Sie ihn dann, denn Marginalia speichert nur einen Fingerabdruck davon und kann ihn nicht erneut anzeigen. Die
Liste zeigt Ihre Schlüssel mit dem Anfang jedes Schlüssels, wann er erstellt wurde, wann er abläuft und wann er zuletzt benutzt wurde; die Papierkorb-Schaltfläche
**widerruft** einen Schlüssel, und die Programme, die ihn verwenden, verlieren sofort den Zugriff. Die Stift-Schaltfläche **bearbeitet** einen Schlüssel: seinen Namen, seinen Zugriff und
die Tage, bis er abläuft (leer: nie; die verbleibenden Tage sind bereits eingetragen, und ein abgelaufener Schlüssel behält sein Ablaufdatum, sofern Sie nicht
neue Tage eingeben). Der Schlüssel selbst bleibt gleich, sodass die Programme, die ihn verwenden, mit dem neuen Zugriff weiterarbeiten. Ein Schlüssel funktioniert auch dann nicht mehr, wenn er
abläuft oder wenn ein Administrator die Berechtigung entzieht. Die Schlüssel werden gespeichert, wenn Sie sie erstellen, bearbeiten oder widerrufen, nicht über das
**Save** der Einstellungen.

<a id="devices"></a>

#### Geräte

Wenn der Administrator die **device login** anbietet (**Admin → API access**), kann sich ein Programm oder ein Gerät ohne Schlüssel anmelden:

1. Es zeigt einen Code wie `WDJB-MJHT` und einen Link zu diesem Marginalia an.
2. Öffnen Sie den Link (melden Sie sich zuerst an, falls Sie dazu aufgefordert werden), oder drücken Sie in diesem Tab auf **Connect a device** und tippen Sie den Code ein.
3. Prüfen Sie den Namen des Geräts und drücken Sie dann auf **Approve** (oder **Deny**).

**Pair a device** zeigt stattdessen einen QR-Code: Ein Gerät mit Kamera scannt ihn und wird von selbst bestätigt, ohne dass ein Code eingetippt werden muss. Lassen Sie das
Fenster geöffnet, bis es meldet, dass das Gerät verbunden ist. Wenn die Adresse darin `localhost` lautet, ändern Sie sie in die Adresse, unter der das Gerät Marginalia erreicht
(die Adresse dieses Computers in Ihrem Netzwerk oder die öffentliche Adresse des Servers). Der Code funktioniert nur einmal und nur, solange das Fenster geöffnet ist.

![Pair a device: die Adresse, die das Gerät erreicht, und der QR-Code zum Scannen](../images/api-pair-device.png)

Ein Gerät liest und schreibt, aktualisiert aber nie die Installation und verwaltet nie die Erweiterungen. Es wird zusammen mit Ihren Schlüsseln aufgelistet und auf
dieselbe Weise widerrufen; es bleibt angemeldet (es erneuert seine Tokens selbst), bis Sie es widerrufen, der Administrator die Geräteanmeldung abschaltet oder es
so lange nicht benutzt wird, wie der Administrator festgelegt hat.

**Die API-Seite**: Öffnen Sie `/api/v1/` Ihres Marginalia in einem Browser (zum Beispiel `https://marginalia.example.org/api/v1/`), um jeden
Aufruf, seine Argumente und seine Antworten zu sehen. Fügen Sie oben bei **API key** einen Schlüssel ein: Die Seite listet dann auch jeden Befehl auf, den dieser Schlüssel
ausführen darf, jeweils mit seinen Argumenten, und **Try it out** → **Execute** sendet den Aufruf mit diesem Schlüssel und zeigt die Antwort. Die Aufrufe sind
echt: Ein Befehl ändert Ihr Buch, eine Aktualisierung startet den Server neu. Die Seite behält den Schlüssel nur, solange der Browser-Tab geöffnet ist, und speichert ihn nie auf der Festplatte.

Die Liste Ihrer Bücher nennt den [Ordner](books/folders.md), in dem jedes Buch liegt (Name und Pfad), und die Liste Ihrer Ordner
zeigt, wie diese verschachtelt sind und welche Bücher jeder enthält. Ein Buch, bei dem **Only in the extended API** in seinem
[Tab „About“](books/managing-books.md#the-about-tab) angekreuzt ist, fehlt in beiden Listen, sofern das Programm nicht nach allen Büchern fragt (`?all`); ein
Programm kann trotzdem über die uuid des Buches damit arbeiten.

Für Entwickler sind die Aufrufe im [Entwicklerhandbuch](../developer/api.md) beschrieben.

### Extension Settings

Einstellungen der installierten [Erweiterungen](extensions/index.md), ein Abschnitt pro Erweiterung (zum Beispiel *Reviewer Settings*
und *SideQuery Settings*). Sie werden mit derselben Schaltfläche **Save** gespeichert. Der Tab ist leer, wenn keine Erweiterung mit
Einstellungen installiert ist.

![Der Tab Extension Settings mit den Einstellungen des Lore Generator](../images/settings-extensions.png)
