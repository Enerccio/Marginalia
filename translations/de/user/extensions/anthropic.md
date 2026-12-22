---
label: Anthropic Claude
order: 25
---

# Anthropic Claude

Fügt Claude-Modelle von Anthropic als [Inferenzanbieter](../inference-providers.md) hinzu, und zwar über die eigene API von Anthropic statt über eine OpenAI-kompatible.

Claude ist auch über Aggregatoren wie OpenRouter mit dem normalen Anbieter *OpenAI-kompatibel* erreichbar. Diese Erweiterung spricht direkt mit der Claude-API (dem Anthropic SDK). Das bietet Dinge, die ein kompatibler Endpunkt nicht bietet: die **Zusammenfassungen des Denkens des Modells**, die als Reasoning angezeigt werden, den Aufwand bei Claude 4.6 und späteren Modellen sowie die genauen Token-Zahlen, die Anthropic meldet und zählt.

!!!warning Dein Story-Text geht an Anthropic
Jede Anfrage einer KI, die diesen Anbieter verwendet – der Prompt mit der Geschichte, den Lorebook-Einträgen und den Zusammenfassungen, die Antworten des Modells, die Dateien und Bilder, die ein Agent oder ein Befehl sendet – wird an die Server von Anthropic gesendet (`api.anthropic.com`, oder den Proxy, den du eingestellt hast). Die Nutzungsbedingungen und die Datenschutzerklärung von Anthropic für die API entscheiden, was dort damit geschieht (Aufbewahrung, Schutzmaßnahmen, die eine Anfrage ablehnen können). Die anderen Anbieter senden an den Server, den du gewählt hast, und das kann dein eigener sein.
Verwende diesen Anbieter nicht für Text, den du nicht an Anthropic senden darfst. Auf einem Server, den sich mehrere Nutzer teilen, sendet eine Administratorin oder ein Administrator, die oder der eine KI dieses Anbieters freigibt, den Story-Text aller, die sie nutzen, an Anthropic.
!!!

<a id="installing"></a>

## Installation

Lade die Erweiterung unter *Admin → Extensions*, wie in [Erweiterungen verwalten](../administration/extensions.md) beschrieben.
Die JAR-Datei ist groß (etwa 36 MB): Sie enthält das SDK von Anthropic und die Bibliotheken, die nur das SDK braucht. Nichts anderes in Marginalia verwendet sie.

Sobald sie geladen ist, hat die Liste **Typ** im Dialog des Inferenzanbieters einen neuen Eintrag, **Erweiterung**, und die Liste **Anbieter** oben im Tab *Einstellungen je Typ* bietet **Anthropic Claude** an (er wird für dich ausgewählt, solange er der einzige ist).
Ohne eine geladene Erweiterung, die KIs bereitstellt, wird **Erweiterung** nicht angeboten.

<a id="adding-a-claude-provider"></a>

## Einen Claude-Anbieter hinzufügen

1. Hole dir einen API-Schlüssel in der [Claude Console](https://platform.claude.com).
2. Klicke im Tab **Inferenzanbieter** auf **Inferenzanbieter hinzufügen**, gib einen **Name** ein, wähle den Typ **Erweiterung** und den Anbieter **Anthropic Claude**.
3. Fülle die *Allgemeinen Einstellungen* aus (Kontextgröße, Antwortgröße, [Reasoning](#reasoning)) sowie die Einstellungen des Anbieters im Tab *Einstellungen je Typ* und klicke dann auf **Verbindung testen**.

| Feld | |
|---|---|
| **API-Schlüssel** | Der Schlüssel der Claude Console. Er wird verschlüsselt gespeichert und nicht erneut angezeigt; wenn du den Anbieter bearbeitest, klicke auf **Zurücksetzen**, um einen anderen einzugeben. |
| **Modell** | Das Modell, das verwendet werden soll, z. B. `claude-opus-5-5` oder `claude-sonnet-5-5`. **Aktualisieren** listet die Modelle auf, die dein Schlüssel nutzen kann; du kannst auch einen Namen eintippen, der nicht in der Liste steht. |
| **URL** | Optional. Leer wird die API von Anthropic verwendet (`api.anthropic.com`); trage hier etwas ein, um die Anfragen über einen Proxy zu senden. |
| **Zeitlimit (Sekunden)** | Wie lange auf eine Antwort von Anthropic gewartet wird und, sobald Anthropic zu schreiben begonnen hat, auf weiteren Text. Der Standard ist 300. |
| **Wiederholungen** | Wie oft eine Anfrage wiederholt wird, wenn Anthropic mit einem Ratenlimit (429) oder einem Serverfehler (5xx, auch 529 *overloaded*) antwortet oder nicht erreichbar ist. Der Standard ist 2, mit 0 werden Wiederholungen abgeschaltet. |
| **Prompt-Cache** | Wie lange Anthropic den gelesenen Prompt aufbewahrt, damit die nächste Anfrage, die genauso beginnt, diesen Teil aus dem Cache liest: **5 Minuten** (der Standard), **1 Stunde** oder **Aus**. Siehe [Prompt-Cache](#prompt-caching). |

**Verbindung testen** listet die Modelle auf und bittet das gewählte Modell um ein paar Tokens, und zwar mit den Werten im Dialog (bevor du sie speicherst).

![Die Einstellungen je Typ des Anbieters Anthropic Claude](../../images/plugin-anthropic.png)

![Die Liste der Inferenzanbieter mit einem Claude-Anbieter](../../images/plugin-anthropic-list.png)

## Reasoning

Die Reasoning-Einstellungen sind die der allgemeinen Einstellungen des Anbieters, wie bei jedem Anbieter:

- Bei ausgeschaltetem **Enabled Reasoning** wird nichts zum Denken gesendet. Die Modelle, die standardmäßig denken (bei Opus 5.5 lässt sich das nicht abschalten), tun es trotzdem, und ihr Denken wird nicht angezeigt; die anderen denken nicht.
- Bei eingeschaltetem Reasoning sendet das Modell Zusammenfassungen seines Denkens, und sie werden als Reasoning des Story-Teils angezeigt. Bei Claude 4.6 und später ist der **Reasoning-Aufwand** der Aufwand des Modells (low, medium, high) mit adaptivem Denken: Das Modell entscheidet, wie viel es denkt. Bei den früheren Modellen (Claude 4.5 und davor, darunter Haiku 4.5) ist er ein Budget von 1 024, 8 192 oder 24 576 Denk-Tokens. **Keiner** ist dasselbe wie aus; **Benutzerdefiniert** gibt den früheren Modellen 8 192 Tokens und überlässt den Aufwand der neueren dem Modell.

Denk-Tokens zählen als generierte Tokens und werden von der Antwortgröße abgezogen, die du eingestellt hast: Wenn das Modell sie ganz zum Denken verbraucht, kommt der Story-Teil leer zurück, und die Fehlermeldung sagt, dass die Antwortgröße aufgebraucht wurde. Erhöhe die **Maximale Antwort-Tokens** oder senke den Aufwand. Claude braucht bei jeder Anfrage eine Antwortgröße: Wenn weder der Anbieter noch das Protokoll eine festlegt, werden 16 000 verwendet.

<a id="what-works"></a>

## Was funktioniert

Alles, was eine Geschichte braucht, funktioniert wie bei einem OpenAI-kompatiblen Anbieter: Streaming, Abbrechen einer Generierung, Zusammenfassungen, [Erweiterungen, die das Modell aufrufen](index.md), Funktionen, die das Modell aufrufen kann (der [Namensgenerator](name-generator.md) bietet einige an), und Bilder (JPEG, PNG, GIF, WebP), PDF- und Textdateien, die an eine Nachricht angehängt sind. Die Tokens, die ein Nutzer verbraucht, werden in den Spalten **Gesendete Tokens** und **Generierte Tokens** anhand der Zahlen gezählt, die Anthropic meldet (aus dem Cache gelesene und in ihn geschriebene Tokens zählen als gesendet), und die [Limits](../inference-providers.md#limits-of-shared-providers) eines gemeinsam genutzten Anbieters gelten.

Die in der Geschichte angezeigten Token-Zahlen (die Größe eines Teils, der Prompt) werden von Anthropic gezählt (über die Anfrage `count_tokens` des Modells), und zwar einmal für jeden Text: Die Antworten werden gemerkt. Wenn Anthropic nicht gefragt werden kann (kein Schlüssel, kein Netzwerk, ein Fehler), schätzt Marginalia die Zahl eine Minute lang selbst und versucht es dann erneut; auch ein Text, der gespeichert oder bearbeitet wird, während ein anderer Speichervorgang läuft, wird geschätzt. Die Bilder des Lorebooks, die zu einem Prompt gehören, werden von Anthropic auf dieselbe Weise gezählt.

Zwei Dinge unterscheiden sich von anderen Anbietern:

- **Temperature, Top P und die Penalties des Protokolls werden nicht gesendet.** Die aktuelle Claude-API lehnt sie ab; das Modell sampelt mit seinen eigenen Einstellungen. Die Antwortgröße des Protokolls wird verwendet.
- Eine Unterhaltung muss mit einer Nachricht des Nutzers beginnen und enden, und Claude setzt eine Antwort nicht fort. Der Prompt eines Buchs tut das immer; eine Anfrage einer Erweiterung, die das nicht tut, wird mit dem Fehler „bad request“ abgelehnt.

<a id="prompt-caching"></a>

## Prompt-Cache

Jeder neue Teil sendet den ganzen Prompt erneut: die Anweisungen, die Lorebook-Einträge, die Zusammenfassungen und die bisherige Geschichte. Ist der **Prompt-Cache** eingeschaltet, behält Anthropic, was es gelesen hat, und die nächste Anfrage liest den Teil, der genauso beginnt, stattdessen aus dem Cache. Das Lesen aus dem Cache kostet viel weniger als das Lesen des Prompts und lässt die Antwort früher beginnen; das Schreiben in den Cache kostet etwas mehr als normale Eingabe (bei **1 Stunde** mehr als bei **5 Minuten**). Die Zeit beginnt mit jeder Anfrage, die den Cache nutzt, von vorn, daher passt **5 Minuten** zum Schreiben in gleichmäßigem Tempo und **1 Stunde** zu langen Pausen zwischen den Teilen.

Der Cache hilft nur so weit, wie der neue Prompt wie der alte beginnt (siehe [Warum ein Cache nicht helfen kann](../prompt-cache.md#why-a-cache-may-not-help)): Ein Lorebook-Eintrag, der nahe am Anfang des Prompts hinzukommt oder wegfällt, macht den Rest neu. Ein kurzer Prompt wird gar nicht gecacht (das Minimum hängt vom Modell ab). Wie viele Tokens aus dem Cache kamen, gehört zur Nutzung, die Anthropic meldet. Stelle ihn auf **Aus** für einen Proxy, der die Einstellung ablehnt.

<a id="when-the-extension-is-not-loaded"></a>

## Wenn die Erweiterung nicht geladen ist

Die Anbieter, die du angelegt hast, bleiben in der Liste, wenn die Erweiterung entladen wird, mit dem Typ *Extension: anthropic*, und funktionieren wieder, wenn die Erweiterung geladen wird. Solange sie nicht geladen ist, kann ein Buch, das einen solchen Anbieter verwendet, nichts generieren: Die Fehlermeldung sagt dir, dass du die Erweiterung laden oder einen anderen Anbieter wählen sollst. Der Anbieter lässt sich weiterhin öffnen und seine allgemeinen Einstellungen lassen sich ändern; die Claude-Einstellungen werden nur angezeigt, wenn die Erweiterung geladen ist, und sie bleiben unberührt.

<a id="not-supported"></a>

## Nicht unterstützt

- **Amazon Bedrock, Google Vertex AI und Microsoft Foundry.** Nur API-Schlüssel der Claude-API werden unterstützt.
- Die Werkzeuge, die auf den Servern von Anthropic laufen (Websuche, Codeausführung).
