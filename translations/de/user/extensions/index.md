---
label: Erweiterungen
order: 930
icon: plug
---

# Erweiterungen

Erweiterungen fügen Marginalia Funktionen hinzu, ohne die Anwendung selbst zu verändern. Dreißig Erweiterungen werden mit Marginalia mitgeliefert:

| Erweiterung | Was sie hinzufügt |
|---|---|
| [xAI Grok](grok.md) | Die Grok-Modelle von xAI als Inferenz-Anbieter, über die eigene API von xAI, wobei das Reasoning getrennt von der Antwort angezeigt wird. |
| [Arc Outline](arc-outline.md) | Die Handlungsbögen des Buches und ihre Kapitel samt Status in der Seitenleiste; das Modell kann einen Handlungsbogen für dich schreiben. |
| [Anthropic Claude](anthropic.md) | Die Claude-Modelle von Anthropic als Inferenz-Anbieter, über die eigene API von Anthropic, wobei die Zusammenfassungen des Denkprozesses als Reasoning angezeigt werden. |
| [Audiobook](audiobook.md) | Verwandelt ein Buch mit einem Sprachserver in ein Hörbuch: eine Stimme für den Erzähler und für jede Figur, ein Studio für die endgültige Fassung, Export als mp3 mit Kapitelmarken. [Den Sprachserver einrichten](audiobook-server.md). |
| [Author's Note](authors-note.md) | Eine Notiz an das Modell, die in jede Generierung des Buches eingefügt wird. |
| [Beta Readers](beta-readers.md) | Leser, die du dir ausdenkst (Personas), und ein Chat mit ihnen über das Buch, allein oder in der Gruppe. |
| [Book Description Generator](book-description-generator.md) | Schreibt mit dem Modell den Namen und die Beschreibung des Buches aus einem Abschnitt der Geschichte, über die Schaltfläche im Tab „About“. |
| [Chapter Marker](chapter-marker.md) | Kapiteltitel in der Gliederung der Geschichte, aus Markdown-Überschriften in den Abschnitten. |
| [Character Tracker](character-tracker.md) | Die Figuren des Buches mit ihren Beziehungen und eine Karte davon. |
| [Conlang Translator](conlang-translator.md) | Die Rede deiner Figuren in einer von dir beschriebenen Kunstsprache, wobei das Englische für die Modelle erhalten bleibt und die Leser es per Klick einblenden können. |
| [Gemma 4 tools fix](gemma-4-tools-fix.md) | Sorgt dafür, dass Function Calling mit alten Gemma-4-Modellen funktioniert, deren API für Tool-Ergebnisse eine andere Rolle erwartet; mit einem aktuellen Chat-Template nicht nötig. |
| [Google Gemini](google-genai.md) | Die Gemini-Modelle von Google als Inferenz-Anbieter, über die eigene API von Google, wobei die Zusammenfassungen des Denkprozesses als Reasoning angezeigt werden. |
| [Image Generator](image-generator.md) | Erzeugt ein Bild zu einem Abschnitt der Geschichte: Das Modell schreibt den Prompt, ComfyUI oder eine Bilder-API im OpenAI-Stil zeichnet es, du würfelst neu und übernimmst es. |
| [Prompt History](prompt-history.md) | Behält die letzten 20 an die Modelle gesendeten Anfragen deiner Sitzung (und pro Agentenlauf) samt Antworten und Reasoning, zum Debuggen von Plugins und zum Prüfen von Prompts; geöffnet über Einstellungen → Extension Settings oder die Konsole eines Agenten. |
| [Prompt Inspector](prompt-inspector.md) | Zeigt den Prompt einer Generierung und fragt nach, bevor er an das Modell gesendet wird; ein- und ausgeschaltet im Einstellungsmenü der Geschichte. |
| [Instruction Exporter](instruction-exporter.md) | Kopiert die Anweisungen, Szeneneinstellungen und Figuren der Geschichte in die Zwischenablage. |
| [Knowledge Tracker](knowledge-tracker.md) | Was jede verfolgte Figur weiß und nicht weiß, in den Prompt eingefügt, damit das Modell Figuren kein Wissen mehr zuschreibt, das sie nicht haben können. |
| [Lore Generator](lore-generator.md) | Schreibt den Inhalt eines Lorebook-Eintrags mit dem Modell, ausgehend vom Lore, den du schon hast. |
| [Lore Updater](lore-updater.md) | Versionen von Lore-Einträgen in einem Buch, wie die Geschichte sie verändert: Die Turns verwenden die Version, die an ihrem Abschnitt gilt, der Tab Lore bearbeitet sie, ein Modell kann die Geschichte lesen und neue Versionen vorschlagen, und eine Version kann in den Eintrag geschrieben werden. |
| [Lorebook VCS](lorebook-vcs.md) | Versionsverlauf für Lorebook-Einträge. |
| [Manga Generator](manga-generator.md) | Verwandelt Abschnitte der Geschichte in ein Manga-Skript aus Seiten und Panels und in Tags für die Bildgenerierung. |
| [Tools for the model](tools.md) | Die Schaltfläche **Tools** der Generatoren: welche Tool-Suiten (Namen, Orte) das Modell verwenden darf und welche ihrer Kategorien. |
| [Name generator](name-generator.md) | Namen, die das Modell verwenden kann, statt sie zu erfinden: etwa 1270 Namenslisten, als Markow-Ketten. |
| [Name provider](name-provider.md) | Echte Namen, aus denen das Modell auswählen kann: Vor- und Nachnamen aus etwa 100 Ländern, in der Originalschreibweise. |
| [Place provider](place-provider.md) | Echte Orte, die das Modell nachschlagen kann: Städte, Meere, Buchten, Flüsse, Berge und mehr mit Koordinaten und Ländern, was sich in der Umgebung eines Ortes befindet und die Entfernung zwischen zwei Orten. |
| [Real Language Translator](real-language-translator.md) | Die Rede deiner Figuren in einer echten Sprache (Japanisch für eine Geschichte, die in Japan spielt), wobei das Englische für die Modelle erhalten bleibt und die Leser es per Klick einblenden können. |
| [Reviewer](reviewer.md) | Vom Modell geschriebene Rezensionen von Abschnitten der Geschichte – Leserreaktionen, Kritik. |
| [Side Query](side-query.md) | Ein Chat mit dem Modell über dein Buch, neben der Geschichte. |
| [Converter](sillytavern-converter.md) | Ein SillyTavern-Chat neben der Geschichte und Turn-Details, die das Modell daraus vorbereitet, um den Chat als Geschichte umzuschreiben; oder die Abschnitte eines älteren Buches (aus einem Backup oder dem Buch selbst) mit ihren Anweisungen, um es neu zu entwerfen. |
| [State Tracker](state-tracker.md) | Der aktuelle Zustand verfolgter Figuren (Kleidung, was sie tragen, die Waffe in der Hand, Verletzungen, Stimmung oder deine eigenen Kategorien), in den Prompt eingefügt, damit das Modell sich daran hält. |
| [Story Notes](story-notes.md) | Ein kleines Wiki aus deinen eigenen Seiten (Tags, Links zwischen ihnen) in der Seitenleiste, für Handlungen, Ideen und Regeln der Welt; der Plot-Assistent und Agenten können die Seiten lesen und ändern, die du erlaubst. |
| [Temporary NPCs](temporary-npcs.md) | Nebenfiguren als Name und Text, aufbewahrt für alle deine Bücher, einen Ordner oder ein Buch, mit einem Kontrollkästchen, das sie in den Prompt der Turns des Buches aufnimmt; der Lore Generator kann sie schreiben. |
| [Read Aloud](tts-reader.md) | Liest ein veröffentlichtes Buch im Viewer mit der Stimme deines Geräts vor. |
| [Chinese localization](chinese-localization.md) | Vereinfachtes Chinesisch als Sprache der Benutzeroberfläche. |

<a id="installing"></a>

## Installation

Erweiterungen werden von einem **Administrator** für die gesamte Marginalia-Installation installiert, unter *Admin → Extensions*:
Es sind JAR-Dateien, die mit **Erweiterung laden (.jar)** hochgeladen werden. Einzelheiten findest du unter [Erweiterungen verwalten](../administration/extensions.md).

Nach der Installation steht eine Erweiterung jedem Benutzer zur Verfügung. Eine Erweiterung, die geladen wird, während Marginalia läuft, erscheint in Fenstern, die danach geöffnet werden: Schließe ein Buch und öffne es erneut (oder lade die Seite neu), um sie zu sehen.

!!!warning Passende Versionen verwenden
Erweiterungen greifen in die Benutzeroberfläche einer bestimmten Marginalia-Version ein. Eine Erweiterung, die für eine andere Version gebaut wurde, funktioniert möglicherweise nicht mehr oder beschädigt Teile der Anwendung. Verwende die Erweiterungen, die mit deiner Version von Marginalia mitgeliefert werden.
!!!

Die oben genannten Erweiterungen sind Teil des Marginalia-Quellcodes (`marginalia/plugins`) und werden separat gebaut; siehe die [Plugins-README](https://github.com/Enerccio/Marginalia/blob/master/marginalia/plugins/README.md).

<a id="extensions-on-a-phone"></a>

## Erweiterungen auf dem Smartphone

Das [Smartphone-Layout](../phone.md) hat eigene Klassen, daher muss eine Erweiterung es unterstützen. Arc Outline, Author's Note, Beta Readers, Chapter Marker, Character Tracker, Instruction Exporter und Reviewer tun das; Side Query, Lore Generator und Lorebook VCS fügen auf dem Smartphone nichts hinzu (siehe [Marginalia auf dem Smartphone verwenden](../phone.md#extensions)). Name generator, Name provider, Place provider, Gemma 4 tools fix und Google Gemini haben keine eigenen Bildschirme (Google Gemini fügt nur dem Modelldialog einen Anbieter hinzu, den es auch auf dem Smartphone gibt), und die Chinese localization steckt in der Sprachauswahl des Smartphone-Menüs. Erweiterungen werden über die Admin-Seite installiert, die es auf dem Smartphone nicht gibt.

<a id="extension-settings"></a>

## Einstellungen der Erweiterungen

Erweiterungen mit Einstellungen fügen einen Abschnitt zu **Einstellungen → Extension Settings** hinzu (dem dritten Tab der Seite *Einstellungen*).
Diese Einstellungen gehören zu deinem Konto, wie der Rest der *Einstellungen*, und werden mit der Schaltfläche **Speichern** gespeichert.

<a id="where-extension-data-is-kept"></a>

## Wo die Daten der Erweiterungen liegen

Erweiterungen bewahren ihre Daten zusammen mit den Daten auf, zu denen sie gehören – Rezensionen beim Abschnitt der Geschichte, Gespräche beim Buch, Revisionen beim Lorebook –, sodass sie in den [Datenbank-Backups](../administration/database-backups.md) enthalten sind.
Ob sie auch Teil der [Buch-Backups](../books/backups.md) und Exporte sind, wird auf der Seite der jeweiligen Erweiterung beschrieben.

Das Deinstallieren einer Erweiterung löscht ihre Daten nicht: Installierst du sie erneut, sind sie wieder da.
