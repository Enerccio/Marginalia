---
label: Google Gemini
order: 14
---

# Google Gemini

Fügt die Gemini-Modelle von Google als [Inferenzanbieter](../inference-providers.md) hinzu, und zwar über Googles eigene API statt über eine OpenAI-kompatible.

Google bietet außerdem einen OpenAI-kompatiblen Endpunkt an, der mit dem normalen Anbieter *OpenAI-kompatibel* funktioniert. Diese Erweiterung spricht die Gemini-API direkt an (über das Google Gen AI SDK). Dadurch bekommst du Dinge, die der kompatible Endpunkt nicht bietet: die **Zusammenfassungen des Denkens des Modells**, die als Reasoning angezeigt werden, die Denkstufe von Gemini 3 und das Denkbudget der früheren Modelle, die Sicherheitsfilter und die genauen Token-Zahlen, die Google meldet.

!!!warning Dein Geschichtstext geht an Google
Jede Anfrage einer KI, die diesen Anbieter verwendet – der Prompt mit der Geschichte, den Lorebook-Einträgen und den Zusammenfassungen, die Antworten des Modells, die Dateien und Bilder, die ein Agent oder ein Befehl sendet –, wird an die Server von Google gesendet (`generativelanguage.googleapis.com` oder den Proxy, den du festgelegt hast). Die Nutzungsbedingungen und die Datenschutzerklärung von Google für die Gemini-API bestimmen, was dort damit geschieht (Speicherdauer, ob der Text zur Verbesserung von Modellen verwendet wird; das hängt vom Tarif deines API-Schlüssels ab). Die anderen Anbieter senden an den Server, den du gewählt hast, und das kann dein eigener sein. Verwende diesen Anbieter nicht für Text, den du nicht an Google senden darfst. Auf einem Server, den du mit anderen Nutzern teilst, sendet ein Administrator, der eine KI dieses Anbieters freigibt, den Geschichtstext aller, die sie verwenden, an Google.
!!!

<a id="installing"></a>

## Installation

Lade die Erweiterung unter *Admin → Extensions*, wie in [Erweiterungen verwalten](../administration/extensions.md) beschrieben.
Die JAR-Datei ist groß (etwa 14 MB): Sie enthält das SDK von Google und die Bibliotheken, die nur das SDK braucht. Sonst verwendet nichts in Marginalia sie.

Sobald sie geladen ist, hat die Liste **Typ** im Dialog des Inferenzanbieters einen neuen Eintrag, **Erweiterung**, und die Liste **Anbieter** oben im Tab *Einstellungen je Typ* bietet **Google Gemini** an (er wird für dich ausgewählt, solange er der einzige ist). Ohne eine geladene Erweiterung, die KIs bereitstellt, wird **Erweiterung** nicht angeboten.

<a id="adding-a-gemini-provider"></a>

## Einen Gemini-Anbieter hinzufügen

1. Hol dir einen API-Schlüssel in [Google AI Studio](https://aistudio.google.com/apikey).
2. Klicke im Tab **Inferenzanbieter** auf **Inferenzanbieter hinzufügen**, gib einen **Name** ein, wähle den Typ **Erweiterung** und den Anbieter **Google Gemini**.
3. Fülle die *Allgemeinen Einstellungen* (Kontextgröße, Antwortgröße, [Reasoning](#reasoning)) und die Einstellungen des Anbieters im Tab *Einstellungen je Typ* aus und klicke dann auf **Verbindung testen**.

![Die allgemeinen Einstellungen eines Anbieters vom Typ Erweiterung](../../images/plugin-googlegenai-general.png)

![Die Einstellungen je Typ des Anbieters Google Gemini](../../images/plugin-googlegenai.png)

Der Anbieter steht danach wie jeder andere in der Liste, mit dem Namen des Anbieters in der Spalte *Typ*:

![Die Liste Inferenzanbieter mit einem Google-Gemini-Anbieter](../../images/plugin-googlegenai-list.png)

| Feld | |
|---|---|
| **API-Schlüssel** | Der Schlüssel von Google AI Studio. Er wird verschlüsselt gespeichert und nicht erneut angezeigt; wenn du den Anbieter bearbeitest, klicke auf **Zurücksetzen**, um einen anderen einzugeben. |
| **Modell** | Das Modell, das verwendet werden soll, z. B. `gemini-2.5-flash` oder `gemini-3-pro-preview`. **Aktualisieren** listet die Modelle auf, die dein Schlüssel zum Schreiben von Text verwenden kann; du kannst auch einen Namen eingeben, der nicht in der Liste steht. |
| **URL** | Optional. Leer verwendet die API von Google (`generativelanguage.googleapis.com`); trage hier etwas ein, um die Anfragen über einen Proxy zu senden. |
| **Zeitlimit (Sekunden)** | Wie lange auf eine Antwort von Google gewartet wird und auf weiteren Text, nachdem Google zu schreiben begonnen hat. Der Standardwert ist 300. |
| **Wiederholungen** | Wie oft eine Anfrage wiederholt wird, wenn Google mit einem Ratenlimit (429) oder einem Serverfehler (5xx) antwortet oder nicht erreichbar ist. Der Standardwert ist 2, bei 0 wird das Wiederholen ausgeschaltet. |
| **Sicherheitsfilter ausschalten** | Sendet `BLOCK_NONE` für die einstellbaren Sicherheitskategorien (Belästigung, Hassrede, sexuell explizite Inhalte, gefährliche Inhalte). Fiktion stößt oft an die Filter. Google blockiert manche Inhalte trotzdem, egal was gesendet wird. |

**Verbindung testen** listet die Modelle auf und fragt das gewählte Modell nach ein paar Tokens, und zwar mit den Werten im Dialog (bevor du sie speicherst).

## Reasoning

Die Reasoning-Einstellungen sind die der allgemeinen Einstellungen des Anbieters, wie bei jedem Anbieter:

- Ist **Enabled Reasoning** aus, denkt das Modell so, wie es es standardmäßig tut, und sein Denken wird nicht angezeigt.
- Ist es an, sendet das Modell die Zusammenfassungen seines Denkens, und sie werden als Reasoning des Geschichtsteils angezeigt. Der **Reasoning-Aufwand** legt fest, wie viel es denkt: Bei Gemini-3-Modellen ist es die Denkstufe (niedrig, mittel, hoch), bei den früheren Modellen ein Budget von 1 024, 8 192 oder 24 576 Denk-Tokens. **Keines** entspricht „aus“; bei **Benutzerdefiniert** denkt das Modell so viel, wie es standardmäßig denkt.

Denk-Tokens zählen als generierte Tokens, und sie werden von der Antwortgröße abgezogen, die du festgelegt hast: Verbraucht das Modell sie ganz zum Denken, kommt der Geschichtsteil leer zurück, und der Fehler sagt, dass die Antwortgröße aufgebraucht wurde. Erhöhe **Maximale Antwort-Tokens** oder senke den Aufwand.

<a id="what-works"></a>

## Was funktioniert

Alles, was eine Geschichte braucht, funktioniert wie bei einem OpenAI-kompatiblen Anbieter: Streaming, Abbrechen einer Generierung, Zusammenfassungen, [Erweiterungen, die das Modell aufrufen](index.md), Funktionen, die das Modell aufrufen kann (der [Namensgenerator](name-generator.md) bietet einige an), sowie Bilder und Dateien, die an eine Nachricht angehängt sind. Die Tokens, die ein Nutzer verbraucht, werden in den Spalten **Gesendete Tokens** und **Generierte Tokens** anhand der Zahlen gezählt, die Google meldet, und die [Limits](../inference-providers.md#limits-of-shared-providers) eines geteilten Anbieters gelten.

Die in der Geschichte angezeigten Token-Zahlen (die Größe eines Teils, der Prompt) werden von Google gezählt (über die Anfrage `countTokens` des Modells), und zwar einmal für jeden Text: Die Antworten werden gemerkt. Kann Google nicht gefragt werden (kein Schlüssel, kein Netzwerk, ein Fehler), schätzt Marginalia die Zahl eine Minute lang selbst und versucht es dann wieder bei Google; ein Text, der gespeichert oder bearbeitet wird, während ein anderer Speichervorgang läuft, wird ebenfalls geschätzt. Die Schätzung weicht etwas von dem ab, was Google abrechnet. Die Bilder des Lore, die zu einem Prompt gehören, werden von Google auf die gleiche Weise gezählt.

<a id="when-the-extension-is-not-loaded"></a>

## Wenn die Erweiterung nicht geladen ist

Die Anbieter, die du angelegt hast, bleiben in der Liste, wenn die Erweiterung entladen wird, mit dem Typ *Extension: google-genai*, und funktionieren wieder, sobald die Erweiterung geladen ist. Solange sie nicht geladen ist, kann ein Buch, das einen solchen Anbieter verwendet, nichts generieren: Der Fehler fordert dich auf, die Erweiterung zu laden oder einen anderen Anbieter zu wählen. Der Anbieter kann weiterhin geöffnet und seine allgemeinen Einstellungen können geändert werden; die Gemini-Einstellungen werden nur angezeigt, wenn die Erweiterung geladen ist, und sie bleiben unangetastet.

<a id="not-supported"></a>

## Nicht unterstützt

- **Vertex AI** (Google Cloud mit Projekt und Zugangsdaten). Unterstützt werden nur API-Schlüssel der Gemini-API.
- Bildgenerierung und die anderen Ausgabetypen von Gemini: Es wird nur Text geschrieben.
