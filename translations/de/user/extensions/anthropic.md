---
label: Anthropic Claude
order: 25
---

# Anthropic Claude

Fügt die Claude-Modelle von Anthropic als [Inferenzanbieter](../inference-providers.md) hinzu, und zwar über die eigene API von Anthropic statt über
eine OpenAI-kompatible.

Claude ist auch über Aggregatoren wie OpenRouter mit dem normalen Anbieter *OpenAI Compatible* erreichbar. Diese Erweiterung
spricht direkt mit der Claude-API (über das Anthropic SDK). Das bringt dir Dinge, die ein kompatibler Endpunkt nicht bietet: die **Zusammenfassungen
der Gedankengänge des Modells**, die als Reasoning angezeigt werden, den Effort der Modelle ab Claude 4.6 und die genauen Token-Zahlen, die Anthropic
meldet und zählt.

!!!warning Dein Story-Text geht an Anthropic
Jede Anfrage einer KI, die diesen Anbieter nutzt – der Prompt mit der Story, den Lorebook-Einträgen und den Zusammenfassungen, die
Antworten des Modells, die Dateien und Bilder, die ein Agent oder ein Befehl sendet –, wird an die Server von Anthropic geschickt
(`api.anthropic.com` oder den Proxy, den du einstellst). Die Nutzungsbedingungen und die Datenschutzerklärung von Anthropic für die API bestimmen, was dort damit geschieht
(Aufbewahrung, Schutzmechanismen, die eine Anfrage ablehnen können). Die anderen Anbieter senden an den Server, den du gewählt hast, und das kann dein eigener sein.
Verwende diesen Anbieter nicht für Texte, die du nicht an Anthropic senden darfst. Auf einem Server, den du mit anderen Benutzern teilst, sendet ein Administrator, der
eine KI dieses Anbieters freigibt, den Story-Text aller, die sie nutzen, an Anthropic.
!!!

<a id="installing"></a>

## Installation

Lade die Erweiterung unter *Admin → Extensions*, wie in [Erweiterungen verwalten](../administration/extensions.md) beschrieben.
Die JAR-Datei ist groß (etwa 36 MB): Sie enthält das SDK von Anthropic und die Bibliotheken, die nur das SDK braucht. Sonst nutzt sie
nichts in Marginalia.

Sobald die Erweiterung geladen ist, hat die Liste **Type** im Dialog für Inferenzanbieter einen neuen Eintrag, **Extension**, und die Liste **Provider**
oben im Tab *Per Type Settings* bietet **Anthropic Claude** an (der Eintrag wird automatisch gewählt, solange er der einzige ist).
Ohne eine geladene Erweiterung, die KIs bereitstellt, wird **Extension** nicht angeboten.

<a id="adding-a-claude-provider"></a>

## Einen Claude-Anbieter hinzufügen

1. Hole dir einen API-Schlüssel in der [Claude Console](https://platform.claude.com).
2. Klicke im Tab **Inference Providers** auf **Add Inference Provider**, gib einen **Name** ein, wähle den Typ **Extension** und
   den Anbieter **Anthropic Claude**.
3. Fülle die *General Settings* (Kontextgröße, Antwortgröße, [Reasoning](#reasoning)) und die Einstellungen des
   Anbieters im Tab *Per Type Settings* aus und klicke dann auf **Test Connection**.

| Feld | |
|---|---|
| **Api Key** | Der Schlüssel aus der Claude Console. Er wird verschlüsselt gespeichert und nicht wieder angezeigt; wenn du den Anbieter bearbeitest, klicke auf **Reset**, um einen anderen einzugeben. |
| **Model** | Das zu verwendende Modell, z. B. `claude-opus-5-5` oder `claude-sonnet-5-5`. **Refresh** listet die Modelle auf, die dein Schlüssel nutzen kann; du kannst auch einen Namen eintippen, der nicht in der Liste steht. |
| **URL** | Optional. Ist das Feld leer, wird die API von Anthropic verwendet (`api.anthropic.com`). Trage etwas ein, um die Anfragen über einen Proxy zu senden. |
| **Timeout (seconds)** | Wie lange auf eine Antwort von Anthropic gewartet wird, und auf weiteren Text, nachdem das Schreiben begonnen hat. Der Standardwert ist 300. |
| **Retries** | Wie oft eine Anfrage wiederholt wird, wenn Anthropic mit einem Rate-Limit (429) oder einem Serverfehler (5xx, auch 529 *overloaded*) antwortet oder nicht erreichbar ist. Der Standardwert ist 2, 0 schaltet die Wiederholungen aus. |
| **Prompt caching** | Wie lange Anthropic den gelesenen Prompt aufbewahrt, damit die nächste Anfrage, die genauso beginnt, diesen Teil aus dem Cache liest: **5 minutes** (Standard), **1 hour** oder **Off**. Siehe [Prompt-Caching](#prompt-caching). |

**Test Connection** listet die Modelle auf und fragt beim gewählten Modell ein paar Tokens an, und zwar mit den Werten im Dialog (bevor du
sie speicherst).

![Die Per Type Settings des Anbieters Anthropic Claude](../../images/plugin-anthropic.png)

![Die Liste Inference Providers mit einem Claude-Anbieter](../../images/plugin-anthropic-list.png)

## Reasoning

Die Reasoning-Einstellungen sind die aus den allgemeinen Einstellungen des Anbieters, wie bei jedem Anbieter:

- Ist **Enabled Reasoning** ausgeschaltet, wird nichts zum Nachdenken mitgesendet. Die Modelle, die standardmäßig nachdenken (Opus 5.5 lässt sich das nicht
  abgewöhnen), tun es, und ihre Gedankengänge werden nicht angezeigt; die anderen denken nicht nach.
- Ist es eingeschaltet, sendet das Modell Zusammenfassungen seiner Gedankengänge, und sie werden als Reasoning des Story-Teils angezeigt. Bei Claude 4.6
  und neuer ist der **Reasoning Effort** der Effort des Modells (low, medium, high) mit adaptivem Nachdenken: Das Modell entscheidet,
  wie viel es nachdenkt. Bei den früheren Modellen (Claude 4.5 und davor, darunter Haiku 4.5) ist es ein Budget von 1 024, 8 192 oder
  24 576 Tokens zum Nachdenken. **None** ist dasselbe wie ausgeschaltet; **Custom** gibt den früheren Modellen 8 192 Tokens und überlässt
  bei den neueren den Effort dem Modell.

Tokens zum Nachdenken zählen als generierte Tokens, und sie gehen von der Antwortgröße ab, die du eingestellt hast: Verbraucht das Modell alles fürs
Nachdenken, kommt der Story-Teil leer zurück, und die Fehlermeldung sagt, dass die Antwortgröße aufgebraucht wurde. Erhöhe **Max Response Tokens**
oder verringere den Effort. Claude braucht bei jeder Anfrage eine Antwortgröße: Wenn weder der Anbieter noch das Protokoll eine festlegt,
werden 16 000 verwendet.

<a id="what-works"></a>

## Was funktioniert

Alles, was eine Story braucht, funktioniert wie bei einem OpenAI-kompatiblen Anbieter: Streaming, das Abbrechen einer Generierung, Zusammenfassungen,
[Erweiterungen, die das Modell aufrufen](index.md), Funktionen, die das Modell aufrufen kann (der
[Namensgenerator](name-generator.md) bietet einige an), sowie Bilder (JPEG, PNG, GIF, WebP), PDF- und Textdateien, die an eine
Nachricht angehängt sind. Die Tokens, die ein Benutzer verbraucht, werden in den Spalten **Tokens sent** und **Tokens generated** anhand der Zahlen gezählt,
die Anthropic meldet (aus dem Cache gelesene und in ihn geschriebene Tokens zählen als gesendet), und die
[Limits](../inference-providers.md#limits-of-shared-providers) eines freigegebenen Anbieters gelten.

Die Token-Zahlen, die in der Story angezeigt werden (die Größe eines Teils, der Prompt), werden von Anthropic gezählt (über die `count_tokens`-Anfrage
des Modells), und zwar einmal für jeden Text: Die Antworten werden gemerkt. Kann Anthropic nicht gefragt werden (kein Schlüssel, kein Netzwerk, ein Fehler),
schätzt Marginalia die Zahl eine Minute lang selbst und versucht es dann erneut; ein Text, der gespeichert oder bearbeitet wird, während noch ein anderer Speichervorgang
läuft, wird ebenfalls geschätzt. Die Bilder aus der Lore, die mit einem Prompt mitgeschickt werden, zählt Anthropic auf dieselbe Weise.

Zwei Dinge sind anders als bei anderen Anbietern:

- **Temperature, Top p und die Penalties des Protokolls werden nicht gesendet.** Die aktuelle Claude-API lehnt sie ab; das Modell
  verwendet beim Sampling seine eigenen Einstellungen. Die Antwortgröße des Protokolls wird verwendet.
- Eine Unterhaltung muss mit einer Nachricht des Benutzers beginnen und enden, und Claude setzt keine Antwort fort. Der Prompt eines
  Buchs erfüllt das immer; eine Anfrage einer Erweiterung, die das nicht tut, wird mit dem Fehler „bad request“ abgelehnt.

## Prompt-Caching

Jeder neue Teil sendet den gesamten Prompt erneut: die Anweisungen, die Lorebook-Einträge, die Zusammenfassungen und die bisherige Story.
Ist **Prompt caching** eingeschaltet, bewahrt Anthropic auf, was es gelesen hat, und die nächste Anfrage liest den Teil, der genauso beginnt, stattdessen aus
dem Cache. Das Lesen aus dem Cache kostet viel weniger als das Lesen des Prompts und lässt die Antwort früher beginnen; das Schreiben
in den Cache kostet etwas mehr als normale Eingabe (bei **1 hour** mehr als bei **5 minutes**). Die Zeit beginnt mit jeder
Anfrage, die den Cache nutzt, von Neuem. **5 minutes** passt also, wenn du in gleichmäßigem Tempo schreibst, und **1 hour** bei langen Pausen zwischen den Teilen.

Der Cache hilft nur so weit, wie der neue Prompt genauso beginnt wie der alte (siehe
[Warum ein Cache vielleicht nicht hilft](../prompt-cache.md#why-a-cache-may-not-help)): Ein Lorebook-Eintrag, der nahe am Anfang
des Prompts hinzukommt oder wegfällt, macht alles danach neu. Ein kurzer Prompt wird gar nicht gecacht (das Minimum hängt vom Modell ab). Wie viele
Tokens aus dem Cache kamen, ist Teil des Verbrauchs, den Anthropic meldet. Stelle die Option für einen Proxy, der diese Einstellung ablehnt, auf **Off**.

<a id="when-the-extension-is-not-loaded"></a>

## Wenn die Erweiterung nicht geladen ist

Die Anbieter, die du angelegt hast, bleiben mit dem Typ *Extension: anthropic* in der Liste, wenn die Erweiterung entladen wird, und
funktionieren wieder, sobald sie geladen ist. Solange sie nicht geladen ist, kann ein Buch, das einen solchen Anbieter verwendet, nichts generieren: Die Fehlermeldung
fordert dich auf, die Erweiterung zu laden oder einen anderen Anbieter zu wählen. Der Anbieter lässt sich trotzdem öffnen, und seine allgemeinen Einstellungen können
geändert werden; die Claude-Einstellungen werden nur angezeigt, wenn die Erweiterung geladen ist, und bleiben unangetastet.

<a id="not-supported"></a>

## Nicht unterstützt

- **Amazon Bedrock, Google Vertex AI und Microsoft Foundry.** Nur API-Schlüssel der Claude-API werden unterstützt.
- Die Tools, die auf den Servern von Anthropic laufen (Websuche, Codeausführung).
