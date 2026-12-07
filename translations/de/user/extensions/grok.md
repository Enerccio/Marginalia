---
label: xAI Grok
order: 26
---

# xAI Grok

Fügt die Grok-Modelle von xAI als [Inference-Provider](../inference-providers.md) hinzu, über die eigene API von xAI.

Grok ist auch mit dem normalen Provider *OpenAI Compatible* und der URL `https://api.x.ai/v1` erreichbar. Diese Erweiterung spricht die API von xAI direkt an. Dadurch wird das Reasoning als solches angezeigt, du erhältst die genauen Token-Zahlen, die xAI meldet (die Reasoning-Tokens inbegriffen) und zählt, sowie eine Modellliste und einen Verbindungstest, die auf den Dienst zugeschnitten sind.

!!!warning Dein Story-Text geht an xAI
Jede Anfrage einer KI, die diesen Provider nutzt – der Prompt mit der Story, den Lorebook-Einträgen und den Zusammenfassungen, die Antworten des Modells, die Bilder, die ein Agent oder ein Befehl sendet –, wird an die Server von xAI geschickt (`api.x.ai` oder den Proxy, den du einstellst). Was dort damit geschieht, bestimmen die Nutzungsbedingungen und die Datenschutzerklärung von xAI für die API. Die anderen Provider senden an den Server, den du gewählt hast, und das kann dein eigener sein. Verwende diesen Provider nicht für Text, den du nicht an xAI senden darfst. Auf einem Server, den du mit anderen Benutzern teilst, gilt: Gibt ein Administrator eine KI dieses Providers frei, wird der Story-Text aller, die sie nutzen, an xAI gesendet.
!!!

<a id="installing"></a>

## Installation

Lade die Erweiterung unter *Admin → Extensions*, wie unter [Erweiterungen verwalten](../administration/extensions.md) beschrieben. Sobald sie geladen ist, enthält die Liste **Type** im Dialog des Inference-Providers den Eintrag **Extension**, und die Liste **Provider** oben im Tab *Per Type Settings* bietet **xAI Grok** an.

<a id="adding-a-grok-provider"></a>

## Einen Grok-Provider hinzufügen

1. Hole dir einen API-Schlüssel in der [xAI Console](https://console.x.ai).
2. Klicke im Tab **Inference Providers** auf **Add Inference Provider**, gib einen **Name** ein, wähle den Typ **Extension** und den Provider **xAI Grok**.
3. Fülle die *General Settings* aus (Kontextgröße, Antwortgröße, [Reasoning](#reasoning)) sowie die Einstellungen des Providers im Tab *Per Type Settings* und klicke dann auf **Test Connection**.

![Ein Grok-Provider](../../images/plugin-grok.png)

![Der Grok-Provider in der Liste](../../images/plugin-grok-list.png)

| Feld | |
|---|---|
| **Api Key** | Der Schlüssel aus der xAI Console. Er wird verschlüsselt gespeichert und nicht wieder angezeigt; wenn du den Provider bearbeitest, klicke auf **Reset**, um einen anderen einzugeben. |
| **Model** | Das zu verwendende Modell, z. B. `grok-4` oder `grok-3-mini`. **Refresh** listet die Modelle auf, die dein Schlüssel nutzen kann; du kannst auch einen Namen eintippen, der nicht in der Liste steht. |
| **URL** | Optional. Bleibt das Feld leer, wird die API von xAI (`https://api.x.ai/v1`) verwendet. Trage hier etwas ein, um die Anfragen über einen Proxy zu senden. |
| **Timeout (seconds)** | Wie lange auf eine Antwort von xAI gewartet wird und, sobald das Schreiben begonnen hat, auf weiteren Text. Der Standardwert ist 300. |
| **Retries** | Wie oft eine Anfrage wiederholt wird, wenn xAI mit einem Rate-Limit (429) oder einem Serverfehler (5xx) antwortet oder nicht erreichbar ist. Der Standardwert ist 2, 0 schaltet das Wiederholen aus. |
| **Send the reasoning effort** | *Automatic* sendet den Reasoning-Aufwand nur an `grok-3-mini`, *Always* an jedes Modell, *Never* an keines. Ein Aufwand *Custom* wird nie gesendet. |

**Test Connection** listet die Modelle auf und fordert beim gewählten Modell einige Tokens an, und zwar mit den Werten im Dialog (noch bevor du sie speicherst).

## Reasoning

Die Reasoning-Einstellungen sind die aus den allgemeinen Einstellungen des Providers, wie bei jedem Provider. Ist Reasoning eingeschaltet, kommt das Reasoning, das ein Modell zeigt, als Reasoning des Story-Teils an. Der Aufwand wird nur an die Modelle gesendet, die ihn annehmen (`grok-3-mini`: *low*, oder *high* bei medium und high); die anderen Grok-Modelle denken so, wie sie es standardmäßig tun, und lehnen den Parameter ab.

<a id="what-works"></a>

## Was funktioniert

Streaming, Anhalten, JSON-Schemas, Funktionen, die das Modell aufrufen kann, Bilder (JPEG, PNG) und Textdateien als Anhänge, die Limits geteilter KIs und die Nutzungszählung funktionieren wie beim OpenAI-kompatiblen Provider. Die Nutzung ist das, was xAI meldet; die Reasoning-Tokens zählen als generierte Tokens. Die Temperatur, top p und die Penalties des [Protokolls](../protocols.md) werden gesendet, wenn sie aktiviert sind; einige Reasoning-Modelle lehnen die Penalties ab. Nicht unterstützt werden: die serverseitigen Tools von xAI (Live-Suche, Codeausführung) sowie die Bild- oder Videoerzeugung.
