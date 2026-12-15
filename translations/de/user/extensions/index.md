---
label: Erweiterungen
order: 930
icon: plug
---

# Erweiterungen

Erweiterungen fügen Marginalia Funktionen hinzu, ohne die Anwendung selbst zu verändern. Dreißig Erweiterungen werden mit Marginalia ausgeliefert:

| Erweiterung | Was sie hinzufügt |
|---|---|
| [xAI Grok](grok.md) | Die Grok-Modelle von xAI als Inferenzanbieter, über die eigene API von xAI, wobei das Reasoning getrennt von der Antwort angezeigt wird. |
| [Arc Outline](arc-outline.md) | Die Handlungsbögen des Buches und ihre Kapitel mit ihrem Status in der Seitenleiste; das Modell kann einen Handlungsbogen für Sie schreiben. |
| [Anthropic Claude](anthropic.md) | Die Claude-Modelle von Anthropic als Inferenzanbieter, über die eigene API von Anthropic, wobei die Denkzusammenfassungen als Reasoning angezeigt werden. |
| [Audiobook](audiobook.md) | Macht aus einem Buch ein Hörbuch mit einem Sprachserver: eine Stimme für den Erzähler und für jede Figur, ein Studio für die endgültige Fassung, Export als mp3 mit Kapitelmarken. [Den Sprachserver einrichten](audiobook-server.md). |
| [Author's Note](authors-note.md) | Eine Notiz an das Modell, die in jede Generierung des Buches eingefügt wird. |
| [Beta Readers](beta-readers.md) | Leser, die Sie erfinden (Personas), und ein Chat mit ihnen über das Buch, allein oder in einer Gruppe. |
| [Book Description Generator](book-description-generator.md) | Schreibt mit dem Modell den Namen und die Beschreibung des Buches aus einem Abschnitt seiner Geschichte, über die Schaltfläche des Tabs About. |
| [Chapter Marker](chapter-marker.md) | Kapitelüberschriften in der Gliederung der Geschichte, aus Markdown-Überschriften in den Abschnitten. |
| [Character Tracker](character-tracker.md) | Die Figuren des Buches mit ihren Beziehungen und eine Karte davon. |
| [Conlang Translator](conlang-translator.md) | Die Rede Ihrer Figuren in einer von Ihnen beschriebenen Kunstsprache, wobei das Englische für die Modelle dahinter erhalten bleibt und der Leser es per Klick einblenden kann. |
| [Gemma 4 tools fix](gemma-4-tools-fix.md) | Sorgt dafür, dass Function Calling mit alten Gemma-4-Modellen funktioniert, deren API für Werkzeugergebnisse eine andere Rolle erwartet; mit einer aktuellen Chat-Vorlage nicht nötig. |
| [Google Gemini](google-genai.md) | Die Gemini-Modelle von Google als Inferenzanbieter, über die eigene API von Google, wobei die Denkzusammenfassungen als Reasoning angezeigt werden. |
| [Image Generator](image-generator.md) | Erzeugt ein Bild zu einem Abschnitt der Geschichte: Das Modell schreibt den Prompt, ComfyUI oder eine Bilder-API im OpenAI-Stil zeichnet es, Sie würfeln neu und übernehmen es. |
| [Prompt History](prompt-history.md) | Speichert die letzten 20 an die Modelle gesendeten Anfragen Ihrer Sitzung (und je Agentenlauf) mit den Antworten und dem Reasoning, zum Debuggen von Plugins und zum Prüfen von Prompts; geöffnet über Einstellungen → Extension Settings oder die Konsole eines Agenten. |
| [Prompt Inspector](prompt-inspector.md) | Zeigt den Prompt einer Generierung und fragt nach, bevor er an das Modell gesendet wird; ein- und ausgeschaltet im Einstellungsmenü der Geschichte. |
| [Instruction Exporter](instruction-exporter.md) | Kopiert die Anweisungen, Szeneneinstellungen und Figuren der Geschichte in die Zwischenablage. |
| [Knowledge Tracker](knowledge-tracker.md) | Was jede verfolgte Figur weiß und nicht weiß, in den Prompt eingefügt, damit das Modell Figuren kein Wissen mehr gibt, das sie nicht haben können. |
| [Lore Generator](lore-generator.md) | Schreibt mit dem Modell den Inhalt eines Lorebook-Eintrags, ausgehend von der Lore, die Sie bereits haben. |
| [Lore Updater](lore-updater.md) | Versionen von Lore-Einträgen in einem Buch, während die Geschichte sie ändert: Die Turns verwenden die Version, die an ihrem Abschnitt gilt, der Tab Lore bearbeitet sie, ein Modell kann die Geschichte lesen und neue Versionen vorschlagen, und eine Version kann in den Eintrag geschrieben werden. |
| [Lorebook VCS](lorebook-vcs.md) | Änderungsverlauf für Lorebook-Einträge. |
| [Manga Generator](manga-generator.md) | Macht aus Abschnitten der Geschichte ein Manga-Skript aus Seiten und Panels sowie Tags für die Bildgenerierung. |
| [Tools for the model](tools.md) | Die Schaltfläche **Tools** der Generatoren: welche Werkzeugsammlungen (Namen, Orte) das Modell verwenden darf und welche ihrer Kategorien. |
| [Name generator](name-generator.md) | Namen, die das Modell verwenden kann, statt sie zu erfinden: etwa 1270 Namenslisten als Markow-Ketten. |
| [Name provider](name-provider.md) | Echte Namen, aus denen das Modell auswählen kann: Vor- und Nachnamen aus etwa 100 Ländern, mit der Originalschreibweise. |
| [Place provider](place-provider.md) | Echte Orte, die das Modell nachschlagen kann: Städte, Meere, Buchten, Flüsse, Berge und mehr mit Koordinaten und Ländern, was sich um einen Ort herum befindet und die Entfernung zwischen zweien. |
| [Real Language Translator](real-language-translator.md) | Die Rede Ihrer Figuren in einer echten Sprache (Japanisch für eine Geschichte, die in Japan spielt), wobei das Englische für die Modelle dahinter erhalten bleibt und der Leser es per Klick einblenden kann. |
| [Reviewer](reviewer.md) | Vom Modell geschriebene Rezensionen von Geschichtsabschnitten - Leserreaktionen, Kritik. |
| [Side Query](side-query.md) | Ein Chat mit dem Modell über Ihr Buch, neben der Geschichte. |
| [Converter](sillytavern-converter.md) | Ein SillyTavern-Chat neben der Geschichte und Turn-Details, die das Modell daraus vorbereitet, um den Chat als Geschichte umzuschreiben; oder die Abschnitte eines älteren Buches (aus einem Backup oder dem Buch selbst) mit ihren Anweisungen, um es neu zu entwerfen. |
| [State Tracker](state-tracker.md) | Der aktuelle Zustand verfolgter Figuren (Kleidung, was sie bei sich tragen, die Waffe in der Hand, Verletzungen, Stimmung oder Ihre eigenen Kategorien), in den Prompt eingefügt, damit das Modell sich daran hält. |
| [Story Notes](story-notes.md) | Ein kleines Wiki aus Ihren eigenen Seiten (Tags, Verknüpfungen zwischen ihnen) in der Seitenleiste, für Handlungen, Ideen und Regeln der Welt; der Plot-Assistent und Agenten können die Seiten lesen und ändern, die Sie erlauben. |
| [Temporary NPCs](temporary-npcs.md) | Nebenfiguren als Name und Text, für alle Ihre Bücher, einen Ordner oder ein einzelnes Buch gespeichert, mit einem Kontrollkästchen, das sie in den Prompt der Turns des Buches aufnimmt; der Lore Generator kann sie schreiben. |
| [Read Aloud](tts-reader.md) | Liest ein veröffentlichtes Buch im Viewer mit der Stimme Ihres Geräts vor. |
| [Chinese localization](chinese-localization.md) | Vereinfachtes Chinesisch als Sprache der Benutzeroberfläche. |

<a id="installing"></a>

## Installation

Erweiterungen werden von einem **Administrator** für die gesamte Marginalia-Installation installiert, unter *Admin → Extensions*:
Es sind JAR-Dateien, die mit **Erweiterung laden (.jar)** hochgeladen werden. Einzelheiten stehen unter [Erweiterungen verwalten](../administration/extensions.md).

Nach der Installation steht eine Erweiterung jedem Benutzer zur Verfügung. Eine Erweiterung, die geladen wird, während Marginalia läuft, erscheint in Fenstern, die danach geöffnet werden: Schließen Sie ein Buch und öffnen Sie es erneut (oder laden Sie die Seite neu), um sie zu sehen.

!!!warning Passende Versionen verwenden
Erweiterungen greifen in die Benutzeroberfläche genau einer Marginalia-Version ein. Eine Erweiterung, die für eine andere Version gebaut wurde, funktioniert möglicherweise nicht mehr oder beschädigt Teile der Anwendung. Verwenden Sie die Erweiterungen, die zu Ihrer Marginalia-Version gehören.
!!!

Die oben genannten Erweiterungen sind Teil des Marginalia-Quellcodes (`marginalia/plugins`) und werden separat gebaut;
siehe die [Plugins-README](https://github.com/Enerccio/Marginalia/blob/master/marginalia/plugins/README.md).

<a id="extensions-on-a-phone"></a>

## Erweiterungen auf dem Smartphone

Das [Smartphone-Layout](../phone.md) hat eigene Klassen, deshalb muss eine Erweiterung es unterstützen. Arc Outline, Author's Note, Beta Readers, Chapter Marker,
Character Tracker, Instruction Exporter und Reviewer tun das; Side Query, Lore Generator und Lorebook VCS fügen auf dem Smartphone nichts hinzu (siehe [Marginalia auf dem Smartphone verwenden](../phone.md#extensions)). Name generator, Name provider, Place provider, Gemma 4 tools fix und Google Gemini haben keine eigenen Bildschirme (Google Gemini fügt nur dem Modelldialog einen Anbieter hinzu, den es auch auf dem Smartphone gibt), und die Chinese localization steht in der Sprachauswahl des Smartphone-Menüs. Erweiterungen werden auf der Admin-Seite installiert,
die ein Smartphone nicht hat.

<a id="extension-settings"></a>

## Einstellungen von Erweiterungen

Erweiterungen mit Einstellungen fügen einen Abschnitt unter **Einstellungen → Extension Settings** hinzu (dem dritten Tab der Seite *Einstellungen*).
Diese Einstellungen gehören zu Ihrem Konto, wie der Rest der *Einstellungen*, und werden mit der Schaltfläche **Speichern** gespeichert.

<a id="where-extension-data-is-kept"></a>

## Wo die Daten von Erweiterungen liegen

Erweiterungen speichern ihre Daten zusammen mit den Daten, zu denen sie gehören - Rezensionen beim Geschichtsabschnitt, Unterhaltungen beim Buch, Revisionen beim Lorebook -, sodass sie in den [Datenbank-Backups](../administration/database-backups.md) enthalten sind.
Ob sie auch Teil der [Buch-Backups](../books/backups.md) und Exporte sind, steht auf der Seite der jeweiligen Erweiterung.

Das Deinstallieren einer Erweiterung löscht ihre Daten nicht: Wird sie erneut installiert, sind sie wieder da.
