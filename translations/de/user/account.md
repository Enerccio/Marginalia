---
label: Konto & Einstellungen
order: 920
icon: person
---

# Konto & Einstellungen

Alles, was Sie in Marginalia anlegen, gehört zu Ihrem Konto: Bücher, Lorebooks, Tags, Inferenzanbieter, Protokolle und Einstellungen. Andere Nutzer sehen diese Inhalte nicht (außer Büchern, die Sie [veröffentlichen](books/publishing.md)), und Sie sehen ihre nicht.

<a id="your-account"></a>

## Ihr Konto

Die Schaltflächen am unteren Rand des Arbeitsbereichs:

| Schaltfläche | |
|---|---|
| **Sprache** | Die Sprache der Benutzeroberfläche, siehe [Sprache](#language). |
| Sonnen-/Mond-Schaltfläche | Neben der Sprache: wechselt zwischen dem dunklen und dem hellen Design, siehe [Design](#theme). |
| **Passwort ändern** | Ändert Ihr Passwort, Ihren Benutzernamen und Ihren vollständigen Namen, siehe unten. |
| **Abmelden** | Meldet Sie auf diesem Gerät ab. |
| **Administration** | Nur für Administratoren, siehe [Administration](administration/index.md). |

<a id="changing-the-password"></a>

### Passwort ändern

**Passwort ändern** öffnet einen Dialog mit Ihrem **Benutzernamen**, Ihrem **Vollständigen Namen**, dem **Aktuellen Passwort**, dem **Passwort** und **Passwort wiederholen**:

- Geben Sie für jede Änderung Ihr **aktuelles Passwort** ein (lassen Sie das Feld leer, wenn Ihr Konto kein Passwort hat);
- um das Passwort zu ändern, geben Sie das neue in beiden Passwortfeldern ein;
- lassen Sie beide Passwortfelder leer, wenn Sie nur den Namen ändern und das Passwort behalten möchten;
- setzen Sie ein Häkchen bei **Log out everywhere else (other browsers and all saved logins)**, um Ihr Konto auf allen anderen Geräten abzumelden, ohne das Passwort zu ändern, siehe unten;
- der Benutzername darf nicht von einem anderen Konto verwendet werden, auch nicht in anderer Groß- und Kleinschreibung, und er darf kein `/ \ : * ? " < > |` enthalten, nicht mit einem Punkt beginnen oder enden und nicht auf `-deleted` enden. Wenn Sie ihn ändern, werden Ihre Dateien mit umgezogen, und Ihr Konto wird auf Ihren anderen Geräten abgemeldet.

Klicken Sie auf **OK**, um zu speichern. Bei einem falschen aktuellen Passwort wird nichts gespeichert.

Wenn Sie das Passwort ändern, werden alle gespeicherten Anmeldungen (*Angemeldet bleiben*) beendet, auf jedem Gerät und auch auf diesem: Sie müssen sich mit dem neuen Passwort erneut anmelden. Auch Ihre anderen Sitzungen, die gerade geöffnet sind (ein Browser auf einem anderen Gerät, der noch den Arbeitsbereich zeigt), werden beendet; nur die, in der Sie gerade arbeiten, läuft weiter. Wenn ein Gerät verloren ging oder Ihr Passwort bekannt wurde, meldet die Änderung des Passworts dieses Gerät ab.

**Log out everywhere else** bewirkt dasselbe ohne neues Passwort: Jede gespeicherte Anmeldung Ihres Kontos wird vergessen, und jede andere offene Sitzung wird beendet. Nutzen Sie das, wenn Sie irgendwo angemeldet geblieben sind, zum Beispiel an einem Computer, der Ihnen nicht gehört. Es braucht Ihr aktuelles Passwort wie jede andere Änderung in diesem Dialog. Die Sitzung, in der Sie sich befinden, bleibt bestehen, aber auch ihre gespeicherte Anmeldung wird vergessen, sodass dieser Browser beim nächsten Mal ebenfalls nach dem Passwort fragt.

Eine Generierung, die eine beendete Sitzung gestartet hat (auch durch Abmelden), wird mit ihr gestoppt; Agenten arbeiten weiter, und Sie finden ihre Ergebnisse, wenn Sie zurückkommen.

<a id="language"></a>

### Sprache

Die Auswahl **Sprache** über den Schaltflächen stellt die Benutzeroberfläche auf eine andere Sprache um. Die Wahl wird in Ihrem Konto gespeichert: Die Seite wird mit der neuen Sprache neu geladen, ebenso jede andere Seite, die Sie geöffnet haben (auch auf einem anderen Gerät), und sie wird bei der nächsten Anmeldung wieder verwendet. Die Anmeldeseite erscheint in der Sprache, die Ihr Browser anfordert, wenn die Anwendung sie hat (sonst in der Standardsprache); solange Sie keine Sprache gewählt haben, bleibt die Anwendung auch nach der Anmeldung in dieser Sprache.

Die Liste enthält nur die Sprachen, die installiert sind. Englisch, Japanisch, Französisch, Spanisch, Deutsch, Koreanisch und Italienisch gehören zum Lieferumfang von Marginalia; ein Administrator kann weitere hinzufügen, indem er eine [Erweiterung](extensions/index.md) lädt, zum Beispiel die [chinesische Lokalisierung](extensions/chinese-localization.md). Texte, die eine Sprache nicht übersetzt, werden auf Englisch angezeigt. Die mitgelieferten Erweiterungen bringen ihre eigenen Texte auf Japanisch, Chinesisch, Französisch, Spanisch, Deutsch, Koreanisch und Italienisch mit (die chinesischen erscheinen, wenn die chinesische Lokalisierung geladen ist). Datumsangaben werden so geschrieben, wie es in der jeweiligen Sprache üblich ist. Ihre Bücher und deren Texte werden nicht übersetzt, nur die Oberfläche.

![Die Sprachauswahl](../images/language-selector.png)

![Der Arbeitsbereich auf Japanisch](../images/ui-japanese.png)

<a id="theme"></a>

### Design

Die Schaltfläche neben der Auswahl **Sprache** schaltet die Benutzeroberfläche zwischen dem dunklen Design (der Voreinstellung) und dem hellen um. Die Wahl wird in Ihrem Konto gespeichert und bei der nächsten Anmeldung auf jedem Gerät wieder verwendet; eine Seite, die in einem anderen Tab schon geöffnet ist, ändert sich, wenn sie neu geladen wird. Diagramme und die Beziehungskarte übernehmen die Farben des Designs, wenn sie geöffnet werden.

![Der Arbeitsbereich im hellen Design](../images/theme-light.png)

<a id="logging-in"></a>

### Anmelden

**Angemeldet bleiben** auf der Anmeldeseite hält Sie auf diesem Gerät 30 Tage lang angemeldet (auf einem Server wird dafür HTTPS benötigt, siehe [Server (Docker)](getting-started/docker-server.md#https-and-reverse-proxy)). **Abmelden** beendet das.

Ein Konto kann ein leeres Passwort haben; dann melden Sie sich nur mit dem Benutzernamen an. Wenn ein Administrator Ihr vergessenes Passwort gelöscht hat, melden Sie sich auf diese Weise an und legen sofort mit **Passwort ändern** ein neues Passwort fest. Das ist praktisch für die Desktop-App auf Ihrem eigenen Computer, aber tun Sie es niemals auf einem Server, den andere erreichen können.

<a id="settings"></a>

## Einstellungen

Der Tab **Einstellungen** enthält Ihre Voreinstellungen für alle Ihre Bücher.

![Der Tab Einstellungen](../images/settings-defaults.png)

Oben befinden sich drei Schaltflächen:

- **Sicherung als neues Buch importieren** - erstellt aus einer Sicherungsdatei ein Buch, siehe [Buchsicherungen](books/backups.md#importing-a-backup-as-a-new-book);
- **Änderungen verwerfen** - verwirft die nicht gespeicherten Änderungen und lädt die gespeicherten Einstellungen neu;
- **Speichern** - speichert die Einstellungen.

!!!info Nicht gespeicherte Änderungen
Einstellungen werden nicht automatisch gespeichert. Sobald Sie ein Feld ändern (auch Einstellungen von Erweiterungen), erscheint oben *Unsaved changes*, und die anderen Tabs, **Administration** und **Abmelden** sind gesperrt. Klicken Sie auf **Speichern** oder **Änderungen verwerfen**, um sie wieder freizugeben.
!!!

<a id="general-settings"></a>

### Allgemeine Einstellungen

| Feld | |
|---|---|
| **Standardmodell** | Der [Inferenzanbieter](inference-providers.md), mit dem neue Bücher beginnen. |
| **Standardprotokoll** | Das [Protokoll](protocols.md), mit dem neue Bücher beginnen. |
| **Standardmodell für Anmerkungen**, **Standardprotokoll für Anmerkungen** | Das Modell, das einen [Abschnitt annotiert](books/annotations.md#letting-a-model-annotate), wenn Sie für den Lauf kein anderes wählen. Leer bedeutet das Modell des Buches. |
| **Sicherungsstrategie** | Automatische [Buchsicherungen](books/backups.md#automatic-backups) für Bücher ohne eigene Strategie: *Keine Sicherungen*, *Nach N Nachrichten* oder *Nach N Minuten*, mit der Zahl daneben. |
| **Aufbewahrte Versionen je Abschnitt** | Wie viele frühere Versionen des Textes eines Abschnitts der [Verlauf](books/version-history.md#how-many-versions-are-kept) für alle Ihre Bücher aufbewahrt, sofern ein Ordner, ein Buch oder der Administrator nicht stärker begrenzt. Leer setzt hier keine Grenze; **0** bewahrt keinen Verlauf auf. |
| **Auf einmal geladene Abschnitte in der Geschichte** | Wie viele Abschnitte eines Buches die [Geschichte](books/story-editor.md) und der [Viewer](books/publishing.md) geladen halten. Die Geschichte beginnt mit den letzten Abschnitten, der Viewer dort, wo Sie mit dem Lesen aufgehört haben (oder bei den ersten Abschnitten); die Abschnitte davor und danach werden beim Scrollen nachgeladen, und die weit entfernten werden wieder entfernt. Leer lädt alle Abschnitte auf einmal. |
| **Minuten, die ein pausierter Lauf wartet** | Wie lange ein Lauf, den Sie im [Panel der Läufe](books/story-editor.md#the-panel-of-the-runs) pausiert haben ([was auf einen generierten Abschnitt folgt](books/story-editor.md#what-follows-a-generated-part), das **Automatisch schreiben** des Planers), vor seinem nächsten Schritt wartet, wenn Sie nicht auf **Fortsetzen** klicken. Standardmäßig 15; **0** wartet, bis Sie ihn fortsetzen. |
| **Tagesziel: geschriebene Wörter**, **Tagesziel: Minuten Bearbeitung** | Das Ziel eines Tages für den Kalender der [Schreibstatistik](books/statistics.md#the-daily-goal): die Wörter, die Sie selbst schreiben, und die Minuten, die Sie bearbeiten, über alle Ihre Bücher. Leer bedeutet kein Ziel. |
| **Schreibstatistik erfassen**, **Keep statistics for (months)** | Ob Ihre [Schreibstatistik](books/statistics.md#privacy-clearing-not-recording-keeping-less) gezählt wird und wie viele Monate davon aufbewahrt werden (leer oder 0: alle). Ein Administrator kann die Erfassung für alle abschalten und eine kürzere Zeit festlegen. |

*Standardmodell* und *Standardprotokoll* werden nur verwendet, wenn ein Buch angelegt wird; wenn Sie sie ändern, ändern sich bestehende Bücher nicht. Die Erweiterung [Lore Generator](extensions/lore-generator.md) hat kein Buch und generiert mit ihnen. Die Sicherungsstrategie gilt für alle Bücher ohne eine *Abweichung je Manuskript*, ab ihrem nächsten generierten Abschnitt.
<a id="templates"></a>

### Vorlagen

Die Standardwerte für die [Buchprompts](books/prompts.md):

| Feld | |
|---|---|
| **Sprache der Prompts** | Die Sprache der eingebauten Prompts: Englisch (Standard), Japanisch, Französisch, Spanisch, Deutsch, Italienisch, Koreanisch oder Chinesisch, wenn die [chinesische Lokalisierung](extensions/chinese-localization.md) geladen ist. Siehe [Sprache der Prompts](#prompt-language) weiter unten. |
| **Hauptvorlage** | Der Rahmen des Prompts, siehe [Hauptvorlage](books/prompts.md#master-template). |
| **Erzählperspektive (POV)**, **Zeitform** | Die Erzählstimme und die Zeitform. |
| **Stil** | Richtlinien für Stil und Ton. |
| **Standard-Benutzerprompt** | Die Anfrage für jeden Abschnitt, siehe [Benutzerprompt](books/prompts.md#user-prompt). |
| **Standard-Zusammenfassungsprompt** | Die Anfrage für eine [Zusammenfassung](books/summaries.md#the-summary-prompt). |
| **Standard-Metazusammenfassungsprompt** | Die Anfrage für eine [Metazusammenfassung](books/summaries.md#the-meta-summary-prompt), die Zusammenfassungen zusammenführt. |
| **Systemprompt für Überarbeitungen**, **Überarbeitungsprompt** | Die Systemnachricht und die letzte Nachricht einer [Überarbeitung](books/story-editor.md#redrafting-a-part) eines Abschnitts, siehe [Überarbeitungsprompt](books/prompts.md#redraft-prompt). |
| **Systemprompt für Anmerkungen**, **Annotationsprompt** | Die Systemnachricht und die letzte Nachricht der Anfrage an ein Modell, einen Abschnitt zu [annotieren](books/annotations.md#letting-a-model-annotate), siehe [Annotationsprompt](books/prompts.md#annotate-prompt). |
| **Annotate Instructions** | Worauf das Modell beim Annotieren achtet, für die Bücher und Ordner, die nichts festlegen, siehe [Annotationsprompt](books/prompts.md#annotate-prompt). |
| **Impersonate-Prompt** | Die Anfrage an ein Modell, die Anweisungen für die nächste Runde [an deiner Stelle zu entwerfen](books/story-editor.md#drafting-the-instructions), siehe [Impersonate-Prompt](books/prompts.md#impersonate-prompt). |
| **Verdichtungsprompt der Agenten** | Nur für Nutzer, die [Agenten](agents.md) verwenden dürfen. Was deine Agenten gefragt werden, wenn du sie [`/compact`](agents.md#running-a-command-yourself), sofern ihr eigener Verdichtungsprompt leer ist; leer bedeutet hier den Prompt, den deine Administratorin oder dein Administrator festgelegt hat, sonst den eingebauten. |
| **Anweisungen der Agenten (agents.md)** | Nur für Nutzer, die [Agenten](agents.md) verwenden dürfen. Deine Anweisungen für die Agenten, die keine eigenen haben; sie werden bei jedem Durchlauf an deren Prompt angehängt. Leer bedeutet keine. |
| **Nachricht an eine URL, wenn ein Agent dich braucht**, **Format der Nachricht**, **Auch wenn die Anwendung geöffnet ist**, **Testnachricht senden** | Nur für Nutzer mit der Berechtigung [*Notifications*](administration/permissions.md) (und nicht nur für diejenigen, die [Agenten](agents.md) verwenden), im Tab *Allgemein*, und nur wenn deine Administratorin oder dein Administrator es erlaubt. Wohin eine kurze Nachricht gesendet wird, wenn ein Agent etwas fragt, auf dich wartet, fertig wird oder scheitert und die Anwendung geschlossen ist: siehe [Wenn du nicht da bist](agents.md#when-you-are-not-there). |
| **Systemprompt der Agenten** | Nur für Nutzer, die [Agenten](agents.md) verwenden dürfen. Als was deine Agenten sich verstehen sollen, wenn ihr eigener Systemprompt leer ist; leer bedeutet hier den Prompt, den deine Administratorin oder dein Administrator festgelegt hat, sonst den eingebauten. Reiner Text, keine Vorlage. |

![Der Tab Vorlagen](../images/settings-templates.png)

Weiter unten stehen für Nutzer, die Agenten verwenden dürfen, die Prompts der Agenten:

![Die Prompts der Agenten im Tab Vorlagen](../images/settings-templates-agents.png)

Jedes Feld zeigt den eingebauten Standard in Grau, solange es leer ist, und hat ein Hinweis-Popover mit
**Standardvorlage einfügen** und den verfügbaren [Variablen und Makros](templates/index.md).

<a id="prompt-language"></a>

#### Sprache der Prompts

**Sprache der Prompts** legt die Sprache der eingebauten Prompts fest: wofür ein leeres Feld steht (der graue Text ändert sich,
sobald du eine andere Sprache wählst) und damit, was für Generierung, Zusammenfassungen, Überarbeitung, Annotationen
und Impersonate an das Modell gesendet wird. Die Prompts der Plugins, die eigene haben (Arc Outline, Beta Readers, Book Description Generator,
Lore Generator, Manga Generator, SillyTavern Converter, Knowledge Tracker, Audiobook), und die der Agenten richten sich ebenfalls danach.
Sie ist unabhängig von der Sprache der Oberfläche: Du kannst die Anwendung auf Englisch nutzen und japanische Prompts senden.
Ein Modell befolgt die Anweisungen am besten in der Sprache der Geschichte, wähle also die, in der deine Bücher geschrieben sind. Nur die
eingebauten Prompts ändern sich: Ein Prompt, den du selbst geschrieben hast, hier oder in einem Buch oder Ordner, bleibt, wie er ist. Ein [Agent](agents.md)
liest seine Prompts und Hinweise in seiner eigenen Sprache (*Sprache* in den Einstellungen des Agenten), nicht in dieser.

Diese Standardwerte gelten für **jedes Buch, dessen eigenes Feld leer ist**, und zwar sofort – nicht nur für neue Bücher. Ein Buch,
das im Tab *Prompts* einen eigenen Wert festlegt, behält ihn. Also:

- Lege hier fest, was alle deine Bücher gemeinsam haben;
- lege im Tab *Prompts* fest, was für ein Buch besonders ist;
- leere das Feld eines Buchs, um es wieder auf den Standard aus den *Einstellungen* zurückzusetzen.

<a id="styles"></a>

### Stile

Die Textstile deiner Bücher: wie der Text der Abschnitte in der Geschichte und im Reader aussieht. Der Tab listet die Stile **Normal**
und **Buch** auf, die die Anwendung mitbringt und die nicht geändert werden können (sie sind als *eingebaut* markiert), sowie deine eigenen.
Wähle einen Stil aus, um ihn rechts zu bearbeiten; die Schaltflächen unter der Liste:

- **Duplizieren** – erstellt aus dem gewählten Stil einen eigenen Stil (auch aus einem eingebauten: So fängst du an), mit dem Namen
  *... (Kopie)*, den du anschließend umbenennen und ändern kannst;
- **Löschen** – löscht einen eigenen Stil; ein eingebauter Stil kann nicht gelöscht werden;
- **Als Standard festlegen** – macht den Stil zu dem, den die Bücher verwenden, sofern sie im Einstellungsmenü der Geschichte nicht [einen anderen wählen](books/story-editor.md#text-styles). Der Standardstil ist in der Liste als *Standard* markiert.
- **Exportieren** und **Importieren** – speichern den gewählten Stil als `.style.json`-Datei und fügen die Stile einer solchen Datei zu deinen eigenen hinzu (erst gespeichert, wenn du die Einstellungen speicherst). Siehe [Einen Stil teilen](books/styling-guide.md#share-a-style-export-and-import).

Die [Stilanleitung](books/styling-guide.md) geht jede Option durch und enthält einen Beispielstil zum Herunterladen.

![Der Tab Stile, mit dem Horrorstil aus der Stilanleitung ausgewählt](../images/settings-styles.png)

Bei einem eigenen Stil hat das Formular rechts einen **Namen**, das Kästchen **Für Exporte (für Bücher nicht angeboten)** und zwei Tabs. Ein Stil ist
entweder für Bücher oder für Exporte: Ein Stil für Exporte wird im [Exportdialog](books/export.md#print-styles) angeboten (die Anwendung bringt
vier mit, die Optik der Exporte nach HTML, EPUB, PDF und Word) und kann nicht der Standardstil der Bücher sein; ein Stil für Bücher wird im Exportdialog nicht angeboten. Die Liste markiert sie mit *(Export)*.

- **Optionen** – in Gruppen: *Text* (Schriftart, Größe, Zeilenhöhe, Buchstaben- und Wortabstand, Farbe, Ausrichtung, Silbentrennung, der Abstand
  zwischen Absätzen, der **Einzug der ersten Zeile** von Absätzen und eine **Initiale** nach Überschriften), *Seite* (die Breite der Textspalte,
  zentriert, und die **Hintergrundfarbe**, die den gesamten Bereich hinter dem Text füllt), *Hervorhebungen, Links und Code* (die Farben von kursivem und fettem Text und von Links, die
  Schriftart von Code), *Zitate*, *Überschriften* (Schriftart, Größe der ersten Ebene, Farbe, Ausrichtung, Kapitälchen) sowie das Symbol und die
  Farbe des *Szenenwechsels* (`---`). Ein Feld nimmt jeden CSS-Wert an (`1.1rem`, `#336699`, `var(--lumo-body-text-color)`); ein leeres Feld
  behält das Aussehen der Anwendung bei. Die Schriftfelder bieten gängige Schriftfamilien an und nehmen auch eigene entgegen.
- **Eigenes CSS** – dein eigenes CSS, das nach den Optionen eingefügt und innerhalb des Stils angewendet wird, sodass eine Regel, die du schreibst, nur für den
  Text mit diesem Stil gilt: `.chat-message-markdown p { text-indent: 1.5em !important; }` rückt Absätze ein, einfache Deklarationen
  (`font-size: 1.2rem;`) gelten für den gesamten Text. Darunter zeigt **Generiertes CSS** das Stylesheet, das die Optionen erzeugen (nur lesbar).
  Die geschweiften Klammern `{ }` müssen zusammenpassen, sonst wird der Stil nicht gespeichert.

![Der Tab Eigenes CSS eines Stils](../images/settings-styles-css.png)

Unter dem Formular zeigt die **Vorschau** einen Beispieltext in diesem Stil und folgt jeder Änderung, während du tippst.

Wie die anderen Tabs wird der Tab Stile mit **Speichern** der Einstellungen gespeichert, und **Änderungen verwerfen** verwirft auch seine Änderungen:
Duplizieren, Bearbeiten, Löschen und das Festlegen des Standards ändern nur die Arbeitskopie, und *Unsaved changes* (und
das Schloss) erscheint, sobald du eines davon tust. Ein Stil ohne Namen oder ein eigenes CSS, dessen geschweifte Klammern nicht zusammenpassen, wird
beim Speichern abgelehnt.
<a id="exports"></a>

### Exporte

Womit jedes Dateiformat exportiert wird: Der Tab hat für jedes Format, bei dem sich etwas einstellen lässt, einen eigenen Abschnitt (**Nur Text**, **Markdown**, **HTML**,
**Wort**, **PDF**, **EPUB**, **Markdown mit Front Matter**, **Obsidian-Vault**; ein Klick auf den Namen öffnet ihn).

- **Druckstil** (HTML, Word, PDF und EPUB, die Formate mit Schriften und Farben) – der Stil, den der [Export-Dialog](books/export.md) für das Format vorauswählt.
  Er beginnt mit dem Erscheinungsbild, das die Anwendung für das Format mitbringt (**HTML-Seite**, **PDF-Buch** ...); die Liste enthält die
  [Stile für Exporte](#styles), die eingebauten und Ihre eigenen. Wählen Sie einen anderen, um dieses Format jedes Mal in ihm zu exportieren, bis Sie die
  Auswahl im Dialog für einen einzelnen Export ändern.
- **Front Matter** (Markdown mit Front Matter und der Obsidian-Vault) – der YAML-Block am Anfang der Datei, mit `{{title}}`, `{{author}}`,
  `{{language}}` und `{{exportDate}}`. Leer bedeutet der Standardblock.
- **Titelseite** (jedes Format außer denen für andere Werkzeuge; beim Obsidian-Vault steht sie in der Notiz des Buches) – die Vorlage der Titelseite, eine Handlebars-Vorlage, die Markdown schreibt, mit `{{title}}` und
  `{{author}}` (das Info-Symbol im Feld listet sie auf). Leer bedeutet die Standardvorlage: der Titel als Überschrift und darunter der Autor in Kursivschrift.
  **Fill default** im Info-Popover bringt Sie zur Standardvorlage.
- **Erklärung zur Urheberschaft** (jedes Format außer dem SillyTavern-Chat) – der Text, den das Kontrollkästchen *Urheberangabe einfügen* beim Export
  am Ende anfügt: `{{title}}`, `{{author}}`, `{{totalWords}}`, `{{writtenWords}}`, `{{generatedWords}}`, `{{writtenPercent}}`,
  `{{generatedPercent}}` und `{{models}}` (die Modelle durch Kommas getrennt, leer, wenn es keines gibt). Leer bedeutet der Standardtext.

Das sind Ihre Versionen: Ein Buch oder ein Ordner kann eine eigene haben, siehe [Vorlage der Titelseite](books/export.md#title-page-template). Der Tab wird mit **Speichern** der Einstellungen gespeichert, und **Änderungen verwerfen** wirft seine Änderungen weg, wie bei den anderen. Eine Vorlage, die nicht gültig ist,
wird beim Speichern abgelehnt. Ein Stil, den Sie im Tab „Styles“ erstellen, kann hier nach dem Speichern ausgewählt werden.

![Der Tab „Exports“ mit geöffnetem HTML-Abschnitt](../images/settings-exports.png)

### Tags

Eine Tabelle all Ihrer Tags (derjenigen, die Sie Büchern, Lorebooks und Lorebook-Einträgen geben) mit der Anzahl der Objekte, mit denen
jeder Tag verknüpft ist. Ein Klick auf eine Spaltenüberschrift sortiert danach. Anders als die anderen Tabs wirkt er sofort: Er gehört nicht zu den
ungespeicherten Änderungen und hat nichts zu speichern.

![Der Tab „Tags“](../images/settings-tags.png)

| Button | |
|---|---|
| **Umbenennen** (Stift) | Fragt nach dem neuen Namen des Tags; jedes Objekt behält den Tag unter dem neuen Namen. |
| **Löschen** (Papierkorb) | Fragt nach einer Bestätigung, löscht dann den Tag und entfernt ihn von allen Objekten, die ihn haben. |

Ist der neue Name der Name eines anderen Tags (Namen werden ohne Beachtung der Groß- und Kleinschreibung verglichen), würde das Umbenennen die beiden Tags
zu einem machen, daher werden Sie gefragt, ob sie **zusammengeführt** werden sollen. Das Zusammenführen verschiebt alles, was mit dem umbenannten Tag versehen ist, zum bestehenden
Tag und löscht den umbenannten; ein Objekt, das beide hat, erhält den bestehenden Tag nur einmal. Brechen Sie ab, ändert sich nichts,
und der Tag behält seinen alten Namen.

![Die Frage, ob zwei Tags zusammengeführt werden sollen](../images/tag-merge.png)

<a id="keyboard-shortcuts"></a>

### Tastenkürzel

Die Tasten der [Tastenkürzel des Story-Editors](books/story-editor.md#keyboard-shortcuts) (sie funktionieren im Story-Editor
auf einem Computer, das [Telefon-Layout](phone.md) hat keine).
Die Tabelle listet jede Aktion auf, auch die, die [Erweiterungen](extensions/index.md) mitbringen, mit ihrer Taste, sowie die Tasten der Buttons des Fensters [Organise](books/folders.md#organise) der Bücherliste. Jeder Eintrag im Einstellungsmenü der Geschichte, im Menü eines Abschnitts und im Rechtsklickmenü seines Textes ist hier eine Aktion (die meisten haben keine Taste, bis Sie ihnen eine geben), und die Menüs zeigen die Taste neben dem Eintrag.

| Button | |
|---|---|
| **Aufnehmen** | Drücken Sie die neue Tastenkombination (Modifikatoren zuerst oder zugleich, z. B. `Ctrl+Shift+K`); ein Klick irgendwo anders bricht ab. |
| **Auf Standard zurücksetzen** | Gibt der Aktion ihre Standardtaste zurück. |
| **Leeren** | Die Aktion hat keine Taste. |

Ein roter Hinweis nennt eine Taste, die sich zwei Aktionen teilen, eine Taste, die der Browser für sich behält (`Ctrl+N`, `Ctrl+T`, `Ctrl+W` und ähnliche,
die Seite erhält sie nie), und `Alt` mit einem Buchstaben (gibt auf manchen Tastaturen ein Zeichen ein, z. B. unter macOS). Eine Taste ohne
`Ctrl`, `Alt` oder `Meta` funktioniert nur, wenn kein Textfeld den Fokus hat. Die Tasten werden wie die anderen
Einstellungen mit **Speichern** gespeichert und gelten sofort in den geöffneten Geschichten.

![Einstellungen, Tastenkürzel](../images/settings-shortcuts.png)

<a id="notifications"></a>

### Benachrichtigungen

Eine Desktop-Benachrichtigung des Browsers, wenn ein Modell fertig ist, damit Sie den Tab verlassen können, während es arbeitet. Der Tab hat ein Kontrollkästchen
**Desktop-Benachrichtigungen verwenden**, die Buttons darunter und eine Liste dessen, was benachrichtigt:

- **Generierung der Geschichte**, **Mit KI kommentieren**, **Mit KI kommentieren (automatic)**, **Überarbeiten**, **Überarbeiten (automatic)**, **Anweisungen entwerfen**,
  **Zusammenfassung**, **Alle Zusammenfassungen neu zusammenfassen** und **Hilfeassistent** sowie das, was [Erweiterungen](extensions/index.md) hinzufügen, benannt nach der Erweiterung
  (*Rezensent: eine Rezension generieren*, *Lore Generator: Lore generieren*, *Bildgenerator: das Bild generieren*, *Gliederung der Handlungsbögen: Kapitel generieren* ...).
  Die mit *(automatic)* markierten Einträge des *Manga-Generators* sind sein Dauermodus.
- Die mit *(automatic)* markierten Einträge sind die Läufe, die das Buch von selbst startet, die [automatische Kommentierung](books/story-editor.md) nach einer Generierung
  und die Überarbeitung, die ihr folgt. Sie werden getrennt von dem Dialog gewählt, den Sie selbst öffnen: Ist **Mit KI kommentieren** angehakt und
  **Mit KI kommentieren (automatic)** nicht, bleibt die automatische Kommentierung stumm; ist nur der automatische Eintrag angehakt, benachrichtigt nur die automatische
  Kommentierung.
- Ein Lauf, der mit einem Fehler endet, benachrichtigt ebenfalls (*… failed*), einer, den Sie selbst stoppen, nicht.

Das Kontrollkästchen schaltet Benachrichtigungen für Ihr Konto ein und aktiviert zwei Buttons. **Diesen Browser registrieren** fragt den Browser nach der
Berechtigung (ab diesem Klick); die Zeile unter den Buttons sagt, was dieser Browser meldet: erlaubt, blockiert (erlauben Sie es in den Website-Einstellungen
des Browsers) oder noch nicht gefragt. Die Berechtigung gehört dem Browser, nicht Ihrem Konto: Jeder Browser und jedes Gerät, in dem Sie
Benachrichtigungen wollen, muss einmal registriert werden, das Kontrollkästchen und die Liste sind überall dieselben. **Testbenachrichtigung senden** zeigt sofort eine an,
auch wenn die Seite im Vordergrund ist.

Das Feld **Filter** schränkt die Liste nach Namen ein, **Angezeigte markieren** und **Markierung der angezeigten aufheben** wirken auf die Einträge, die es zeigt, und lassen die anderen
unverändert. Eine Benachrichtigung wird nur gezeigt, solange Sie nicht auf die Seite schauen (ein anderer Tab, oder das Fenster ist nicht im Vordergrund); ein Klick darauf
bringt die Seite zurück.

Benachrichtigungen brauchen eine `https://`-Adresse oder `localhost`: Bei einer einfachen `http://`-Adresse eines Servers in Ihrem Netzwerk bietet der Browser sie nicht
an, und der Tab sagt das. Ein Tab, den der Browser schlafen gelegt hat (meist auf einem Telefon), kann sie ebenfalls nicht zeigen. Der Tab wird mit dem
**Speichern** der Einstellungen gespeichert, wie die anderen.

<a id="phrase-watch-list"></a>

### Beobachtungsliste für Formulierungen

Ihre [Beobachtungsliste für Formulierungen](books/annotations.md#watching-for-phrases), die jedes Buch verwendet (Ordner und Bücher ergänzen ihre eigene), und die
**Kommentarvorlagen**, aus denen ihre Einträge und die Einträge der Ordner und Bücher wählen: was die Notiz zu einer gefundenen Formulierung sagt,
ihren Typ und ob sie dem Modell übergeben wird. Wird wie die anderen Tabs mit **Speichern** der Einstellungen gespeichert.

![Die Beobachtungsliste für Formulierungen in den Einstellungen](../images/settings-phrase-watch.png)
<a id="api-keys"></a>

### API-Schlüssel

Schlüssel für Programme und Skripte, die Marginalia über seine HTTP-API (`/api/v1`) verwenden: Ein Programm sendet den Schlüssel im Header
`Authorization: Bearer <key>` und tut in deinen Büchern, was du selbst tun könntest. Nur für Administratoren und Benutzer mit der Berechtigung
[*API-Zugriff*](administration/permissions.md), oder für alle, wenn der Administrator die API für jeden Benutzer geöffnet hat; ohne diese Berechtigung weist der Tab
darauf hin. Der Administrator kann API-Schlüssel auch abschalten (**Admin → API-Zugriff**); der Tab weist dann darauf hin.

![Der Tab mit den API-Schlüsseln](../images/settings-api-keys.png)

![Ein neuer Schlüssel, der nur einmal angezeigt wird](../images/api-key-created.png)

**Neuer API-Schlüssel** fragt nach einem **Name** (was den Schlüssel verwendet, damit du weißt, welchen du widerrufen musst), dem **Zugriff** und dem Zeitpunkt, zu dem er
**Läuft ab** (nach einer Anzahl von Tagen, oder nie, wenn das Feld leer ist). Der Zugriff ist eine beliebige Kombination aus:

| Zugriff | |
|---|---|
| **Lesen** | Deine Bücher und Ordner sowie die Befehle, die nur lesen. |
| **Write** | Jeder Befehl, auch solche, die ändern oder löschen; schließt *Lesen* ein. |
| **Die Installation aktualisieren** | Nur für Administratoren: die [Aktualisierung](administration/updates.md) der Installation (ihr Status, ihr Protokoll, das Starten). |
| **Die Erweiterungen verwalten** | Nur für Administratoren: [Erweiterungen](administration/extensions.md) installieren, aktualisieren, stoppen und entfernen. |

Jeder Schlüssel kann die Version von Marginalia lesen. Gib einem Schlüssel nur, was sein Programm braucht: Ein Skript, das Plugins installiert, braucht nur
*Die Erweiterungen verwalten*, und ein solcher Schlüssel kann deine Bücher nicht anrühren. Die Aktualisierung und die Erweiterungen funktionieren für einen Schlüssel nicht mehr, wenn sein Besitzer kein Administrator mehr ist; sein übriger
Zugriff bleibt bestehen.

Der Schlüssel wird nur einmal angezeigt, direkt nach dem Erstellen: Kopiere ihn dann, denn Marginalia bewahrt nur einen Fingerabdruck davon auf und kann ihn nicht erneut anzeigen. Die
Liste zeigt deine Schlüssel mit dem Anfang jedes Schlüssels, wann er erstellt wurde, wann er abläuft und wann er zuletzt verwendet wurde; die Schaltfläche mit dem Papierkorb
**widerruft** einen Schlüssel, und die Programme, die ihn verwenden, verlieren sofort den Zugriff. Die Schaltfläche mit dem Stift **bearbeitet** einen Schlüssel: seinen Namen, seinen Zugriff und
die Tage bis zum Ablauf (leer: nie; die verbleibenden Tage sind bereits eingetragen, und ein abgelaufener Schlüssel behält sein Ablaufdatum, sofern du nicht
neue Tage eingibst). Der Schlüssel selbst bleibt derselbe, sodass die Programme, die ihn verwenden, mit dem neuen Zugriff weiterarbeiten. Ein Schlüssel funktioniert auch dann nicht mehr, wenn er
abläuft und wenn ein Administrator die Berechtigung entzieht. Die Schlüssel werden gespeichert, sobald du sie erstellst, bearbeitest oder widerrufst, nicht durch das
**Speichern** der Einstellungen.

<a id="devices"></a>

#### Geräte

Wenn der Administrator die **device login** anbietet (**Admin → API-Zugriff**), kann sich ein Programm oder ein Gerät ohne Schlüssel anmelden:

1. Es zeigt einen Code wie `WDJB-MJHT` und einen Link zu diesem Marginalia an.
2. Öffne den Link (melde dich zuerst an, falls du dazu aufgefordert wirst), oder drücke in diesem Tab auf **Gerät verbinden** und gib den Code ein.
3. Prüfe den Namen des Geräts und drücke dann auf **Genehmigen** (oder **Ablehnen**).

**Gerät koppeln** zeigt stattdessen einen QR-Code an: Ein Gerät mit Kamera scannt ihn und wird von selbst genehmigt, ohne dass ein Code eingetippt werden muss. Lass das
Fenster geöffnet, bis es meldet, dass das Gerät verbunden ist. Wenn die Adresse darin `localhost` lautet, ändere sie in die Adresse, die das Gerät erreicht
(die Adresse dieses Computers in deinem Netzwerk oder die öffentliche des Servers). Der Code funktioniert nur einmal und nur, solange das Fenster geöffnet ist.

![Gerät koppeln: die Adresse, die das Gerät erreicht, und der zu scannende QR-Code](../images/api-pair-device.png)

Ein Gerät liest und schreibt, aktualisiert aber nie die Installation und verwaltet nie die Erweiterungen. Es wird zusammen mit deinen Schlüsseln aufgelistet und auf
dieselbe Weise widerrufen; es bleibt angemeldet (es erneuert seine Tokens von selbst), bis du es widerrufst, der Administrator die Geräteanmeldung abschaltet oder es
so lange nicht verwendet wird, wie der Administrator festgelegt hat.

**Die API-Seite**: Öffne `/api/v1/` deines Marginalia in einem Browser (zum Beispiel `https://marginalia.example.org/api/v1/`), um jeden
Aufruf, seine Argumente und seine Antworten zu sehen. Füge oben bei **API-Schlüssel** einen Schlüssel ein: Die Seite listet dann auch jeden Befehl auf, den dieser Schlüssel
ausführen darf, jeweils mit seinen Argumenten, und **Try it out** → **Execute** sendet den Aufruf mit diesem Schlüssel und zeigt die Antwort an. Die Aufrufe sind
echt: Ein Befehl ändert dein Buch, eine Aktualisierung startet den Server neu. Die Seite behält den Schlüssel nur, solange der Tab geöffnet ist, niemals auf der Festplatte.

Die Liste deiner Bücher gibt an, in welchem [Ordner](books/folders.md) sich jedes Buch befindet (sein Name und sein Pfad), und die Liste deiner Ordner
zeigt, wie sie verschachtelt sind und welche Bücher jeder enthält. Ein Buch, bei dem auf seinem
[About-Tab](books/managing-books.md#the-about-tab) **Nur in der erweiterten API** angehakt ist, wird aus beiden Listen ausgelassen, sofern das Programm nicht alle Bücher anfordert (`?all`); ein
Programm kann trotzdem über seine uuid damit arbeiten.

Für Entwickler sind die Aufrufe im [Entwicklerhandbuch](../developer/api.md) beschrieben.

### Extension Settings

Einstellungen der installierten [Erweiterungen](extensions/index.md), ein Abschnitt pro Erweiterung (zum Beispiel *Einstellungen des Rezensenten*
und *Einstellungen der Nebenabfrage*). Sie werden mit derselben Schaltfläche **Speichern** gespeichert. Der Tab ist leer, wenn keine Erweiterung mit
Einstellungen installiert ist.

![Der Tab Extension Settings mit den Einstellungen des Lore Generator](../images/settings-extensions.png)
