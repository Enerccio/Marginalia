---
label: Erweiterungen
order: 930
icon: plug
---

# Erweiterungen

Erweiterungen fügen Marginalia Funktionen hinzu, ohne die Anwendung selbst zu verändern. Dreißig Erweiterungen werden mit Marginalia ausgeliefert:

| Erweiterung | Was sie hinzufügt |
|---|---|
| [xAI Grok](grok.md) | Die Grok-Modelle von xAI als Inferenzanbieter, über die eigene API von xAI, mit dem Reasoning getrennt von der Antwort dargestellt. |
| [Arc Outline](arc-outline.md) | Die Handlungsbögen des Buches und ihre Kapitel samt Status in der Seitenleiste; das Modell kann einen Bogen für Sie schreiben. |
| [Anthropic Claude](anthropic.md) | Die Claude-Modelle von Anthropic als Inferenzanbieter, über die eigene API von Anthropic, mit den Thinking-Zusammenfassungen als Reasoning dargestellt. |
| [Audiobook](audiobook.md) | Macht aus einem Buch ein Hörbuch mit einem Sprachserver: eine Stimme für den Erzähler und jede Figur, ein Studio für die Endfassung, Export als mp3 mit Kapitelmarken. [Den Sprachserver einrichten](audiobook-server.md). |
| [Author's Note](authors-note.md) | Eine Notiz an das Modell, die in jede Generierung des Buches eingefügt wird. |
| [Beta Readers](beta-readers.md) | Leser, die Sie erfinden (Personas), und ein Chat mit ihnen über das Buch, allein oder in einer Gruppe. |
| [Book Description Generator](book-description-generator.md) | Schreibt mit dem Modell den Namen und die Beschreibung des Buches aus einem Bereich seiner Geschichte, mit dem Button des Tabs About. |
| [Chapter Marker](chapter-marker.md) | Kapitelüberschriften in der Gliederung der Geschichte, aus Markdown-Überschriften in den Teilen. |
| [Character Tracker](character-tracker.md) | Die Figuren des Buches mit ihren Beziehungen und eine Karte davon. |
| [Conlang Translator](conlang-translator.md) | Die Rede Ihrer Figuren in einer von Ihnen beschriebenen Kunstsprache, mit dem dahinter bewahrten Englisch für die Modelle und einem Klick für den Leser. |
| [Gemma 4 tools fix](gemma-4-tools-fix.md) | Lässt Function Calling mit alten Gemma-4-Modellen funktionieren, deren API für Tool-Ergebnisse eine andere Rolle verlangt; mit einem aktuellen Chat-Template nicht nötig. |
| [Google Gemini](google-genai.md) | Die Gemini-Modelle von Google als Inferenzanbieter, über die eigene API von Google, mit den Thinking-Zusammenfassungen als Reasoning dargestellt. |
| [Image Generator](image-generator.md) | Erstellt ein Bild zu einem Teil der Geschichte: Das Modell schreibt den Prompt, ComfyUI oder eine Bild-API im OpenAI-Stil zeichnet es, Sie würfeln neu und übernehmen es. |
| [Prompt History](prompt-history.md) | Behält die letzten 20 an die Modelle gesendeten Anfragen Ihrer Sitzung (und pro Agentenlauf) mit den Antworten und dem Reasoning, zum Debuggen von Plugins und zum Prüfen von Prompts; geöffnet über Settings → Extension Settings oder die Konsole eines Agenten. |
| [Prompt Inspector](prompt-inspector.md) | Zeigt den Prompt einer Generierung und fragt nach, bevor er an das Modell gesendet wird; ein- und ausgeschaltet im Einstellungsmenü der Geschichte. |
| [Instruction Exporter](instruction-exporter.md) | Kopiert die Anweisungen, Szeneneinstellungen und Figuren der Geschichte in die Zwischenablage. |
| [Knowledge Tracker](knowledge-tracker.md) | Was jede verfolgte Figur weiß und nicht weiß, in den Prompt eingefügt, damit das Modell Figuren kein Wissen mehr andichtet, das sie nicht haben können. |
| [Lore Generator](lore-generator.md) | Schreibt mit dem Modell den Inhalt eines Lorebook-Eintrags, ausgehend von der Lore, die Sie bereits haben. |
| [Lore Updater](lore-updater.md) | Versionen von Lore-Einträgen in einem Buch, wenn die Geschichte sie verändert: Die Turns verwenden die Version, die an ihrem Teil gilt, der Lore-Tab bearbeitet sie, ein Modell kann die Geschichte lesen und neue Versionen vorschlagen, und eine Version kann in den Eintrag geschrieben werden. |
| [Lorebook VCS](lorebook-vcs.md) | Versionsverlauf für Lorebook-Einträge. |
| [Manga Generator](manga-generator.md) | Macht aus Teilen der Geschichte ein Manga-Skript aus Seiten und Panels und Tags für die Bildgenerierung. |
| [Tools for the model](tools.md) | Der Button **Tools** der Generatoren: welche Tool-Suiten (Namen, Orte) das Modell verwenden darf und welche ihrer Kategorien. |
| [Name generator](name-generator.md) | Namen, die das Modell verwendet, statt sie zu erfinden: rund 1270 Namenslisten, als Markow-Ketten. |
| [Name provider](name-provider.md) | Echte Namen, aus denen das Modell auswählen kann: Vor- und Nachnamen aus etwa 100 Ländern, mit der Originalschreibweise. |
| [Place provider](place-provider.md) | Echte Orte, die das Modell nachschlagen kann: Städte, Meere, Buchten, Flüsse, Berge und mehr mit Koordinaten und Ländern, was sich in der Umgebung eines Ortes befindet und die Entfernung zwischen zweien. |
| [Real Language Translator](real-language-translator.md) | Die Rede Ihrer Figuren in einer echten Sprache (Japanisch für eine Geschichte, die in Japan spielt), mit dem dahinter bewahrten Englisch für die Modelle und einem Klick für den Leser. |
| [Reviewer](reviewer.md) | Vom Modell geschriebene Rezensionen von Teilen der Geschichte - Leserreaktionen, Kritik. |
| [Side Query](side-query.md) | Ein Chat mit dem Modell über Ihr Buch, neben der Geschichte. |
| [Converter](sillytavern-converter.md) | Ein SillyTavern-Chat neben der Geschichte und Turn-Details, die das Modell daraus vorbereitet, um den Chat als Geschichte umzuschreiben; oder die Teile eines älteren Buches (aus einem Backup oder dem Buch selbst) mit ihren Anweisungen, um es neu zu entwerfen. |
| [State Tracker](state-tracker.md) | Der aktuelle Zustand verfolgter Figuren (Kleidung, was sie bei sich tragen, die Waffe in der Hand, Verletzungen, Stimmung oder Ihre eigenen Kategorien), in den Prompt eingefügt, damit das Modell sich daran hält. |
| [Story Notes](story-notes.md) | Ein kleines Wiki aus Ihren eigenen Seiten (Tags, Verknüpfungen untereinander) in der Seitenleiste, für Handlung, Ideen und Regeln der Welt; der Plot-Assistent und Agenten können die Seiten lesen und ändern, die Sie erlauben. |
| [Temporary NPCs](temporary-npcs.md) | Nebenfiguren als Name und Text, gespeichert für alle Ihre Bücher, einen Ordner oder ein Buch, mit einem Kontrollkästchen, das sie in den Prompt der Turns des Buches aufnimmt; der Lore Generator kann sie schreiben. |
| [Read Aloud](tts-reader.md) | Liest ein veröffentlichtes Buch im Viewer mit der Stimme Ihres Geräts laut vor. |
| [Chinese localization](chinese-localization.md) | Vereinfachtes Chinesisch als Sprache der Benutzeroberfläche. |

<a id="installing"></a>

## Installieren

Erweiterungen werden von einem **Administrator** für die gesamte Marginalia-Installation unter *Admin → Extensions* installiert:
Es sind JAR-Dateien, die mit **Load Extension (.jar)** hochgeladen werden. Einzelheiten finden Sie unter [Erweiterungen verwalten](../administration/extensions.md).

Nach der Installation steht eine Erweiterung jedem Benutzer zur Verfügung. Eine Erweiterung, die geladen wird, während Marginalia läuft, erscheint in
danach geöffneten Fenstern: Schließen Sie ein Buch und öffnen Sie es erneut (oder laden Sie die Seite neu), um sie zu sehen.

!!!warning Passende Versionen verwenden
Erweiterungen greifen in die Benutzeroberfläche einer bestimmten Marginalia-Version ein. Eine Erweiterung, die für eine andere Version gebaut wurde, funktioniert möglicherweise nicht mehr
oder beeinträchtigt Teile der Anwendung. Verwenden Sie die Erweiterungen, die zu Ihrer Version von Marginalia gehören.
!!!

Die oben genannten Erweiterungen sind Teil des Marginalia-Quellcodes (`marginalia/plugins`) und werden separat gebaut;
siehe die [Plugins-README](https://github.com/Enerccio/Marginalia/blob/master/marginalia/plugins/README.md).

<a id="extensions-on-a-phone"></a>

## Erweiterungen auf dem Smartphone

Das [Smartphone-Layout](../phone.md) hat eigene Klassen, daher muss eine Erweiterung es unterstützen. Arc Outline, Author's Note, Beta Readers, Chapter Marker,
Character Tracker, Instruction Exporter und Reviewer tun das; Side Query, Lore Generator und Lorebook VCS fügen auf dem Smartphone nichts hinzu (siehe [Marginalia auf dem Smartphone verwenden](../phone.md#extensions)). Name generator, Name provider, Place provider, Gemma 4 tools fix und Google Gemini haben keine eigenen Bildschirme (Google Gemini fügt dem Modell-Dialog nur einen Anbieter hinzu, den es auch auf dem Smartphone gibt), und die Chinese localization steht in der Sprachauswahl des Smartphone-Menüs. Erweiterungen werden über die Seite Admin installiert,
die ein Smartphone nicht hat.

<a id="extension-settings"></a>

## Einstellungen von Erweiterungen

Erweiterungen mit Einstellungen fügen **Settings → Extension Settings** (dem dritten Tab der Seite *Settings*) einen Abschnitt hinzu.
Diese Einstellungen gehören zu Ihrem Konto, wie der Rest von *Settings*, und werden mit dessen Button **Save** gespeichert.

<a id="where-extension-data-is-kept"></a>

## Wo die Daten von Erweiterungen liegen

Erweiterungen speichern ihre Daten zusammen mit den Daten, zu denen sie gehören - Rezensionen beim Teil der Geschichte, Unterhaltungen beim
Buch, Revisionen beim Lorebook -, sodass sie in [Datenbank-Backups](../administration/database-backups.md) enthalten sind.
Ob sie auch Teil von [Buch-Backups](../books/backups.md) und Exporten sind, steht auf der Seite der jeweiligen Erweiterung.

Das Deinstallieren einer Erweiterung löscht ihre Daten nicht: Installieren Sie sie erneut, sind sie wieder da.
