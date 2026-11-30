---
label: Anthropic Claude
order: 25
---

# Anthropic Claude

Fügt die Claude-Modelle von Anthropic als [Inferenzanbieter](../inference-providers.md) hinzu, über die eigene API von Anthropic statt über
eine OpenAI-kompatible.

Claude ist auch über Aggregatoren wie OpenRouter mit dem normalen Anbieter *OpenAI Compatible* erreichbar. Diese Erweiterung
spricht direkt mit der Claude API (dem Anthropic SDK) und liefert, was ein kompatibler Endpunkt nicht kann: die
**Zusammenfassungen des Denkens des Modells**, die als Reasoning angezeigt werden, den Aufwand von Claude 4.6 und neueren Modellen und die genauen Token-Zahlen, die Anthropic
meldet und zählt.

!!!warning Ihr Geschichtentext geht an Anthropic
Jede Anfrage einer KI, die diesen Anbieter verwendet – der Prompt mit der Geschichte, den Lorebook-Einträgen und den Zusammenfassungen, die
Antworten des Modells, die Dateien und Bilder, die ein Agent oder ein Befehl sendet –, wird an die Server von Anthropic geschickt
(`api.anthropic.com` oder den Proxy, den Sie einstellen). Die Nutzungsbedingungen und die Datenschutzrichtlinie von Anthropic für die API bestimmen, was dort damit geschieht
(Aufbewahrung, Schutzmechanismen, die eine Anfrage ablehnen können). Die anderen Anbieter senden an den Server, den Sie gewählt haben, und das kann Ihr eigener sein.
Verwenden Sie diesen Anbieter nicht für Text, den Sie nicht an Anthropic senden dürfen. Auf einem mit anderen Benutzern geteilten Server sendet ein Administrator, der
eine KI dieses Anbieters freigibt, den Geschichtentext aller, die sie verwenden, an Anthropic.
!!!

<a id="installing"></a>

## Installation

Laden Sie die Erweiterung unter *Admin → Extensions*, wie unter [Erweiterungen verwalten](../administration/extensions.md) beschrieben.
Die JAR ist groß (etwa 36 MB): Sie enthält das SDK von Anthropic und die Bibliotheken, die nur das SDK braucht. Nichts anderes in
Marginalia verwendet sie.

Sobald sie geladen ist, hat die Liste **Type** im Dialog für Inferenzanbieter einen neuen Eintrag, **Extension**, und die Liste **Provider**
oben im Tab *Per Type Settings* bietet **Anthropic Claude** an (er wird für Sie ausgewählt, solange er der einzige ist).
Ohne eine geladene Erweiterung, die KIs bereitstellt, wird **Extension** nicht angeboten.

<a id="adding-a-claude-provider"></a>

## Einen Claude-Anbieter hinzufügen

1. Holen Sie sich einen API-Schlüssel in der [Claude Console](https://platform.claude.com).
2. Klicken Sie im Tab **Inference Providers** auf **Add Inference Provider**, geben Sie einen **Name** ein und wählen Sie den Typ **Extension** und
   den Anbieter **Anthropic Claude**.
3. Füllen Sie die *General Settings* (Kontextgröße, Antwortgröße, [Reasoning](#reasoning)) und die Einstellungen des
   Anbieters im Tab *Per Type Settings* aus und klicken Sie dann auf **Test Connection**.

| Feld | |
|---|---|
| **Api Key** | Der Schlüssel aus der Claude Console. Er wird verschlüsselt gespeichert und nicht mehr angezeigt; wenn Sie den Anbieter bearbeiten, klicken Sie auf **Reset**, um einen anderen einzugeben. |
| **Model** | Das zu verwendende Modell, z. B. `claude-opus-5-5` oder `claude-sonnet-5-5`. **Refresh** listet die Modelle auf, die Ihr Schlüssel verwenden kann; Sie können auch einen Namen eintippen, der nicht in der Liste steht. |
| **URL** | Optional. Leer wird die API von Anthropic verwendet (`api.anthropic.com`); setzen Sie sie, um die Anfragen über einen Proxy zu senden. |
| **Timeout (seconds)** | Wie lange auf eine Antwort von Anthropic gewartet wird und, sobald das Schreiben begonnen hat, auf weiteren Text. Der Standard ist 300. |
| **Retries** | Wie oft eine Anfrage wiederholt wird, wenn Anthropic mit einer Ratenbegrenzung (429) oder einem Serverfehler (5xx, auch 529 *overloaded*) antwortet oder nicht erreichbar ist. Der Standard ist 2, 0 schaltet die Wiederholungen aus. |

**Test Connection** listet die Modelle auf und fragt beim gewählten Modell ein paar Tokens an, mit den Werten im Dialog (bevor Sie
sie speichern).

![Die Per Type Settings des Anbieters Anthropic Claude](../../images/plugin-anthropic.png)

![Die Liste der Inferenzanbieter mit einem Claude-Anbieter](../../images/plugin-anthropic-list.png)

## Reasoning

Die Reasoning-Einstellungen sind die der allgemeinen Einstellungen des Anbieters, wie bei jedem Anbieter:

- Ist **Enabled Reasoning** ausgeschaltet, wird nichts über das Denken gesendet. Die Modelle, die standardmäßig denken (Opus 5.5 lässt sich das nicht
  abstellen), tun es, und ihr Denken wird nicht angezeigt; die anderen denken nicht.
- Ist es eingeschaltet, sendet das Modell Zusammenfassungen seines Denkens, und sie werden als Reasoning des Geschichtenteils angezeigt. Bei Claude 4.6
  und neuer ist der **Reasoning Effort** der Aufwand des Modells (low, medium, high) mit adaptivem Denken: Das Modell entscheidet,
  wie viel es nachdenkt. Bei den früheren Modellen (Claude 4.5 und davor, darunter Haiku 4.5) ist es ein Budget von 1 024, 8 192 oder
  24 576 Denk-Tokens. **None** ist dasselbe wie ausgeschaltet.

Denk-Tokens zählen als erzeugte Tokens und gehen von der Antwortgröße ab, die Sie eingestellt haben: Verbraucht das Modell sie ganz für
das Denken, kommt der Geschichtenteil leer zurück, und die Fehlermeldung sagt, dass die Antwortgröße aufgebraucht wurde. Erhöhen Sie **Max Response Tokens**
oder senken Sie den Aufwand. Claude braucht bei jeder Anfrage eine Antwortgröße: Wenn weder der Anbieter noch das Protokoll eine festlegt,
werden 16 000 verwendet.

<a id="what-works"></a>

## Was funktioniert

Alles, was eine Geschichte braucht, funktioniert wie bei einem OpenAI-kompatiblen Anbieter: Streaming, das Abbrechen einer Erzeugung, Zusammenfassungen,
[Erweiterungen, die das Modell aufrufen](index.md), Funktionen, die das Modell aufrufen kann (der
[Name generator](name-generator.md) bietet einige an), sowie Bilder (JPEG, PNG, GIF, WebP), PDF- und Textdateien, die an eine
Nachricht angehängt sind. Die Tokens, die ein Benutzer verbraucht, werden in den Spalten **Tokens sent** und **Tokens generated** anhand der Zahlen gezählt, die
Anthropic meldet (aus dem Cache gelesene und in ihn geschriebene Tokens zählen als gesendet), und es gelten die
[Limits](../inference-providers.md#limits-of-shared-providers) eines geteilten Anbieters.

Die in der Geschichte angezeigten Token-Zahlen (die Größe eines Teils, der Prompt) werden von Anthropic gezählt (mit der Anfrage `count_tokens` des
Modells), einmal für jeden Text: Die Antworten werden gemerkt. Wenn Anthropic nicht gefragt werden kann (kein Schlüssel, kein Netzwerk, ein Fehler),
schätzt Marginalia die Zahl eine Minute lang selbst und versucht es dann erneut; ein Text, der gespeichert oder bearbeitet wird, während ein anderes Speichern
läuft, wird ebenfalls geschätzt. Die Bilder des Lorebooks, die mit einem Prompt mitgehen, werden auf dieselbe Weise von Anthropic gezählt.

Zwei Dinge unterscheiden sich von anderen Anbietern:

- **Temperatur, Top p und die Penalties des Protokolls werden nicht gesendet.** Die aktuelle Claude API lehnt sie ab; das Modell
  sampelt mit seinen eigenen Einstellungen. Die Antwortgröße des Protokolls wird verwendet.
- Eine Unterhaltung muss mit einer Nachricht des Benutzers beginnen und enden, und Claude setzt keine Antwort fort. Der Prompt eines
  Buches tut das immer; eine Anfrage einer Erweiterung, die das nicht tut, wird mit einem Fehler „bad request“ abgelehnt.

<a id="when-the-extension-is-not-loaded"></a>

## Wenn die Erweiterung nicht geladen ist

Die Anbieter, die Sie angelegt haben, bleiben in der Liste, wenn die Erweiterung entladen wird, mit dem Typ *Extension: anthropic*, und
funktionieren wieder, wenn die Erweiterung geladen ist. Solange sie nicht geladen ist, kann ein Buch, das einen solchen Anbieter verwendet, nichts erzeugen: Die Fehlermeldung
fordert Sie auf, die Erweiterung zu laden oder einen anderen Anbieter zu wählen. Der Anbieter lässt sich weiterhin öffnen, und seine allgemeinen Einstellungen
können geändert werden; die Claude-Einstellungen werden nur angezeigt, wenn die Erweiterung geladen ist, und sie bleiben unangetastet.

<a id="not-supported"></a>

## Nicht unterstützt

- **Amazon Bedrock, Google Vertex AI und Microsoft Foundry.** Nur API-Schlüssel der Claude API werden unterstützt.
- Prompt-Caching und die Werkzeuge, die auf den Servern von Anthropic laufen (Websuche, Codeausführung).
