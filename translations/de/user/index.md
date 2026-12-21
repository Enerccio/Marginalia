---
label: Benutzerhandbuch
icon: person
expanded: true
order: 900
---

# Benutzerhandbuch

Dieser Teil des Handbuchs richtet sich an alle, die mit Marginalia schreiben, und an alle, die es für andere betreiben. Er erklärt
jeden Bildschirm und jede Einstellung, von der Installation von Marginalia und dem Anschluss eines Modells über das Verzweigen einer Geschichte und den Aufbau eines
Lorebooks bis zur Sicherung der Datenbank. Programmierkenntnisse brauchst du dafür nicht; einige Seiten über Vorlagen
gehen tiefer für alle, die genau steuern möchten, was an das Modell gesendet wird.

Wenn du neu bist, beginne mit [Erste Schritte](getting-started/index.md) – dort kommst du in wenigen Minuten von der Installation zum ersten
generierten Abschnitt eines Buchs.

<a id="how-marginalia-works"></a>

## So funktioniert Marginalia

Du schreibst eine Geschichte gemeinsam mit einem großen Sprachmodell. Für jeden **Abschnitt** der Geschichte sagst du, was passieren soll –
die Szene, aus wessen Perspektive, wer anwesend ist, ein paar Sätze mit Anweisungen – und das Modell schreibt den Text.
Vor jedem Abschnitt baut Marginalia den Prompt für das Modell zusammen aus:

```mermaid
flowchart LR
    instr["Your instructions<br/>for the next part"] --> prompt
    story["The story so far<br/>(active branch)"] --> prompt
    sum["Summaries<br/>of older parts"] --> prompt
    lore["Lorebook entries<br/>relevant now"] --> prompt
    \style["Book prompts<br/>POV, tense, style"] --> prompt
    prompt["Prompt<br/>(templates)"] --> model["Model<br/>(inference provider + protocol)"]
    model --> part["New part"]
```

Alles in diesem Bild lässt sich anpassen, und das Benutzerhandbuch ist danach gegliedert.

<a id="core-concepts"></a>

## Grundbegriffe

| Begriff                | Was es ist                                                                                                                                                             | Mehr dazu                                                 |
|------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-----------------------------------------------------------|
| **Buch**               | Eine Geschichte mit allem, was dazugehört: Abschnitte, Prompts, Lorebook, Zusammenfassungen, Sicherungen.                                                             | [Bücher](books/index.md)                                   |
| **Abschnitt**          | Ein Stück der Geschichte, normalerweise eine Antwort des Modells. Du kannst ihn bearbeiten, neu generieren oder löschen.                                              | [Story-Editor](books/story-editor.md)                     |
| **Zweig**              | Abschnitte bilden einen Baum: Du kannst eine andere Version eines Abschnitts schreiben oder von jedem früheren aus anders weiterschreiben. Der *aktive Zweig* ist das, was du siehst und was das Modell liest. | [Zweige und Story-Baum](books/branches-and-story-tree.md) |
| **Lorebook**           | Notizen über die Welt und die Figuren. Jeder **Eintrag** kommt nur dann in den Prompt, wenn er relevant ist, z. B. wenn der Name einer Figur auftaucht.              | [Lorebooks](lorebooks/index.md)                           |
| **Zusammenfassung**    | Eine verdichtete Fassung älterer Abschnitte, damit auch ein langes Buch noch in das passt, was das Modell auf einmal lesen kann.                                      | [Zusammenfassungen](books/summaries.md)                           |
| **Metazusammenfassung** | Eine Zusammenfassung von Zusammenfassungen: Mehrere Zusammenfassungen werden zu einem kürzeren Text zusammengeführt, um Platz im Kontext zu schaffen.              | [Zusammenfassungen](books/summaries.md#meta-summaries)            |
| **Vorlage**            | Der Text mit Platzhaltern und Makros, aus dem der Prompt gebaut wird. Jedes Buch hat eigene Prompts, mit Standardwerten in den *Einstellungen*.                      | [Vorlagen und Makros](templates/index.md)                  |
| **Inferenzanbieter**   | Die Verbindung zu einem Modell: API-Adresse, API-Schlüssel, Modell und dessen Grenzen.                                                                                | [Inferenzanbieter](inference-providers.md)             |
| **Protokoll**          | Einstellungen für die Generierung: Temperatur, Top P, Penalties und optionale Grenzen. Der Anbieter bestimmt, *welches* Modell schreibt, das Protokoll, *wie*.        | [Protokolle](protocols.md)                                 |
| **Ordner**             | Ein Platz für Bücher, beliebig tief verschachtelbar. Er kann auch Einstellungen (Sprache, Stil, Prompts) enthalten, die die Bücher darin erben.                       | [Ordner](books/folders.md)                               |
| **Tag**                | Ein Etikett für Bücher und Lorebooks; Tags legen außerdem fest, welche Lorebook-Einträge ein Buch verwendet.                                                          | [Bücher verwalten](books/managing-books.md)                 |
| **Erweiterung**        | Ein Plugin, das Funktionen hinzufügt, etwa Kapitelmarken oder KI-Rezensionen.                                                                                         | [Erweiterungen](extensions/index.md)                         |
| **Befehl**             | Eine kleine Aktion, die du ausführst, indem du `/name` in die Befehlszeile neben dem Story-Menü eingibst; Erweiterungen bringen eigene mit.                              | [Befehle](commands/index.md)                             |
| **Agent**              | Ein LLM, das selbstständig an einem Buch arbeitet, über die Befehle, auf einer Kopie des Buchs; du prüfst, was es getan hat, und übernimmst es oder verwirfst es.    | [Agenten](agents.md)                                       |

Alles, was du erstellst, gehört zu deinem Konto. Andere Nutzer desselben Marginalia sehen deine Bücher, Lorebooks,
Anbieter und Einstellungen nicht – nur Bücher, die du [veröffentlichst](books/publishing.md), sowie Lorebooks und Protokolle, die du
[teilst](lorebooks/lorebooks.md#sharing-a-lorebook) (andere können eine Kopie importieren, auch von [Protokollen](protocols.md#sharing-a-protocol)).

<a id="the-workspace"></a>

## Der Arbeitsbereich

Nach dem Anmelden siehst du den Arbeitsbereich. Die Tabs links sind die Hauptbereiche von Marginalia, jeder mit einem kleinen Symbol gekennzeichnet:

![Der Arbeitsbereich](../images/workspace.png)

| Tab                     |                                                                                                             |
|-------------------------|-------------------------------------------------------------------------------------------------------------|
| **Bücher**              | Deine Bücher. Öffne eines, um zu schreiben. Siehe [Bücher](books/index.md).                                                 |
| **Lorebooks**           | Alle deine Lorebooks und ihre Einträge. Siehe [Lorebooks](lorebooks/index.md).                                  |
| **Einstellungen**       | Deine Standardwerte: Modell, Protokoll und die Standard-Prompts für neue Bücher. Siehe [Konto und Einstellungen](account.md). |
| **Protokolle**          | Einstellungen für die Generierung. Siehe [Protokolle](protocols.md).                                                         |
| **Inferenzanbieter**    | Verbindungen zu Modellen. Siehe [Inferenzanbieter](inference-providers.md).                                   |
| **Ressourcen**          | Die Dateien, die du hochgeladen hast, etwa Bilder von Abschnitten. Siehe [Ressourcen](resources.md).                           |
| **Papierkorb**          | Was du gelöscht hast, bis ein Administrator aufräumt. Von hier aus kannst du es wiederherstellen. Siehe [Papierkorb](trash.md).            |
| **Buch-Agenten**, **Lorebook-Agenten** | (Experimentell) Deine Agenten für Bücher und für Lorebooks, ihre Läufe und die zu prüfenden Ergebnisse. Nur für Nutzer, die Agenten verwenden dürfen. Siehe [Agenten](agents.md). |

Ganz unten findest du **Passwort ändern**, **Abmelden** und, für Administratoren, **Administration**. Erweiterungen können weitere Tabs
und Schaltflächen hinzufügen.

Auf einem schmalen Bildschirm (unter 768 Pixel) bekommst du stattdessen ein einfacheres [Smartphone-Layout](phone.md): Die Tabs liegen in einer ausklappbaren Leiste (einschließlich
Administration), und die Fenster sind einspaltig. Das Layout wird beim Laden der Seite gewählt: Wenn du das Gerät gedreht oder die Fenstergröße geändert hast,
lade die Seite neu, um das andere zu erhalten.

<a id="sections-of-this-guide"></a>

## Abschnitte dieses Handbuchs

| Abschnitt                                     | Inhalt                                                                                                                                                                                                               |
|-----------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| [Erste Schritte](getting-started/index.md)   | Installation der [Desktop-App](getting-started/desktop-app.md) oder eines [Servers](getting-started/docker-server.md), der [erste Start](getting-started/first-start.md) und ein [Schnelleinstieg](getting-started/quick-start.md). |
| [Inferenzanbieter](inference-providers.md) | Cloud- und lokale Modelle anbinden, Kontextgrenzen, Reasoning-Modelle.                                                                                                                                               |
| [Ressourcen](resources.md)                    | Die Dateien, die du hochgeladen hast: herunterladen, ersetzen und löschen.                                                                                                                                           |
| [Notizen](notes.md) | Deine globalen Notizen, ein Wiki, das du neben allem öffnen kannst: Seiten lesen, schreiben und durchsuchen, Links zwischen ihnen und zu den Seiten von Büchern. |
| [Papierkorb](trash.md)                        | Gelöschte Bücher, Lorebooks und andere Objekte und wie man sie wiederherstellt.                                                                          |
| [Protokolle](protocols.md)                    | Temperatur, Top P, Penalties und Grenzen je Protokoll.                                                                                                                                                               |
| [Bücher](books/index.md)                      | Bücher verwalten (klonen, Tags, aus einem Archiv importieren), der Story-Editor (Suchen und Ersetzen), Zweige, Buch-Prompts, Zusammenfassungen, Sicherungen und Veröffentlichen.                                                       |
| [Lorebooks](lorebooks/index.md)               | Lorebooks anlegen, Einträge und wie sie aktiviert werden, Import und Export (auch für SillyTavern).                                                                                                                  |
| [Vorlagen und Makros](templates/index.md)     | Was an das Modell gesendet wird und wie man es ändert; die Makro-Referenz.                                                                                                                                           |
| [Erweiterungen](extensions/index.md)          | Die mitgelieferten Erweiterungen: Author's Note, Chapter Marker, Gemma 4 tools fix, Google Gemini, Instruction Exporter, Lore Generator, Lorebook VCS, Name generator, Name provider, Place provider, Reviewer, Side Query, Arc Outline, Character Tracker und die chinesische Lokalisierung.                                                                                              |
| [Agenten](agents.md) | (Experimentell) Ein Modell selbstständig an einem Buch arbeiten lassen: Agenten, die Konsole, das Ergebnis prüfen und übernehmen, Grenzen. |
| [Befehle](commands/index.md) | Die Befehlszeile neben dem Story-Menü: Befehle ausführen, Argumente schreiben, einen langen Befehl abbrechen. |
| [Reguläre Ausdrücke](regular-expressions.md) | Die regulären Ausdrücke beim Suchen und Ersetzen und in den Filtern sowie das Zeitlimit. |
| [Konto und Einstellungen](account.md)         | Dein Passwort, dein Benutzername und deine Standardeinstellungen.                                                                                                                                                    |
| [Administration](administration/index.md)     | Für Administratoren: Nutzer und ihre Berechtigungen, Datenbanksicherungen, Aufräumen, Erweiterungen installieren, der Hilfe-Assistent und Agenten.                                                                                       |
| [Marginalia auf dem Smartphone nutzen](phone.md) | Das Smartphone-Layout: wie es sich vom Desktop unterscheidet, was fehlt, welche Erweiterungen funktionieren.                                                                                                        |
| [Fehlerbehebung und FAQ](troubleshooting.md)  | Protokolldateien, häufige Probleme und ihre Lösungen.                                                                                                                                                                |

<a id="conventions"></a>

## Konventionen

- Die Namen von Tabs, Schaltflächen und Feldern stehen **fett** oder *kursiv* und so geschrieben, wie sie in Marginalia erscheinen, z. B.
  *Administration → Users*.
- `~/.marginalia` ist der Datenordner in deinem Benutzerverzeichnis (`%USERPROFILE%\.marginalia` unter Windows); auf einem Docker-Server
  ist es der Ordner `./data` neben `docker-compose.yml`.
- Die meisten Änderungen werden gespeichert, sobald du sie vornimmst. Die Ausnahme ist der Tab *Einstellungen*, der eine Schaltfläche **Speichern** hat.
