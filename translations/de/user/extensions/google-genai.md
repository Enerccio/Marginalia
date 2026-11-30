---
label: Google Gemini
order: 14
---

# Google Gemini

Fügt die Gemini-Modelle von Google als [Inferenzanbieter](../inference-providers.md) hinzu, über die eigene API von Google statt über eine
OpenAI-kompatible.

Google bietet auch einen OpenAI-kompatiblen Endpunkt an, der mit dem normalen Anbieter *OpenAI Compatible* funktioniert. Diese
Erweiterung spricht direkt mit der Gemini-API (dem Google Gen AI SDK). Dadurch bekommen Sie, was der kompatible Endpunkt
nicht bietet: die **Zusammenfassungen der Überlegungen des Modells**, die als Reasoning angezeigt werden, die Denkstufe von Gemini 3 und das Denkbudget
der früheren Modelle, die Sicherheitsfilter und die genauen Token-Zahlen, die Google meldet.

!!!warning Der Text Ihrer Geschichte geht an Google
Jede Anfrage einer KI, die diesen Anbieter verwendet – der Prompt mit der Geschichte, den Lorebook-Einträgen und den Zusammenfassungen, die
Antworten des Modells, die Dateien und Bilder, die ein Agent oder ein Befehl sendet – wird an die Server von Google
(`generativelanguage.googleapis.com` oder den Proxy, den Sie eingestellt haben) gesendet. Was dort damit geschieht (Aufbewahrung, ob die Daten zur Verbesserung der Modelle
verwendet werden), bestimmen die Nutzungsbedingungen und die Datenschutzerklärung von Google für die Gemini-API; das hängt vom Tarif Ihres API-Schlüssels ab. Die
anderen Anbieter senden an den Server, den Sie gewählt haben, und das kann Ihr eigener sein. Verwenden Sie diesen Anbieter nicht für Texte, die Sie nicht an
Google senden dürfen. Auf einem Server, den Sie mit anderen Benutzern teilen, sorgt ein Administrator, der eine KI dieses Anbieters freigibt, dafür, dass der Text der Geschichten
aller, die sie verwenden, an Google gesendet wird.
!!!

<a id="installing"></a>

## Installation

Laden Sie die Erweiterung unter *Admin → Extensions*, wie in [Erweiterungen verwalten](../administration/extensions.md) beschrieben.
Das JAR ist groß (etwa 14 MB): Es enthält das SDK von Google und die Bibliotheken, die nur das SDK braucht. Sonst verwendet sie
nichts in Marginalia.

Sobald sie geladen ist, hat die Liste **Type** im Dialog für den Inferenzanbieter einen neuen Eintrag, **Extension**, und die Liste **Provider**
oben auf dem Tab *Per Type Settings* bietet **Google Gemini** an (er wird für Sie ausgewählt, solange er der einzige ist).
Ohne eine geladene Erweiterung, die KIs bereitstellt, wird **Extension** nicht angeboten.

<a id="adding-a-gemini-provider"></a>

## Einen Gemini-Anbieter hinzufügen

1. Holen Sie sich einen API-Schlüssel in [Google AI Studio](https://aistudio.google.com/apikey).
2. Klicken Sie auf dem Tab **Inference Providers** auf **Add Inference Provider**, geben Sie einen **Name** ein, wählen Sie den Typ **Extension** und
   den Anbieter **Google Gemini**.
3. Füllen Sie die *General Settings* (Kontextgröße, Antwortgröße, [Reasoning](#reasoning)) und die Einstellungen des
   Anbieters auf dem Tab *Per Type Settings* aus und klicken Sie dann auf **Test Connection**.

![Die allgemeinen Einstellungen eines Anbieters vom Typ Extension](../../images/plugin-googlegenai-general.png)

![Die Per Type Settings des Anbieters Google Gemini](../../images/plugin-googlegenai.png)

Der Anbieter steht dann wie jeder andere in der Liste, mit dem Namen des Anbieters in der Spalte *Type*:

![Die Liste Inference Providers mit einem Google-Gemini-Anbieter](../../images/plugin-googlegenai-list.png)

| Feld | |
|---|---|
| **Api Key** | Der Schlüssel aus Google AI Studio. Er wird verschlüsselt gespeichert und nicht wieder angezeigt; wenn Sie den Anbieter bearbeiten, klicken Sie auf **Reset**, um einen anderen einzugeben. |
| **Model** | Das zu verwendende Modell, z. B. `gemini-2.5-flash` oder `gemini-3-pro-preview`. **Refresh** listet die Modelle auf, die Ihr Schlüssel zum Schreiben von Text verwenden kann; Sie können auch einen Namen eintippen, der nicht in der Liste steht. |
| **URL** | Optional. Bleibt das Feld leer, wird die API von Google verwendet (`generativelanguage.googleapis.com`); tragen Sie etwas ein, um die Anfragen über einen Proxy zu senden. |
| **Timeout (seconds)** | Wie lange auf eine Antwort von Google gewartet wird und, sobald das Modell zu schreiben begonnen hat, auf weiteren Text. Der Standardwert ist 300. |
| **Retries** | Wie oft eine Anfrage wiederholt wird, wenn Google mit einem Ratenlimit (429) oder einem Serverfehler (5xx) antwortet oder nicht erreichbar ist. Der Standardwert ist 2, 0 schaltet die Wiederholungen aus. |
| **Turn off the safety filters** | Sendet `BLOCK_NONE` für die einstellbaren Sicherheitskategorien (Belästigung, Hassrede, sexuell explizite Inhalte, gefährliche Inhalte). Belletristik läuft oft in die Filter. Manche Inhalte blockiert Google trotzdem, egal was gesendet wird. |

**Test Connection** listet die Modelle auf und bittet das gewählte Modell um ein paar Tokens, mit den Werten aus dem Dialog (bevor Sie
sie speichern).

## Reasoning

Die Reasoning-Einstellungen sind die aus den allgemeinen Einstellungen des Anbieters, wie bei jedem Anbieter:

- Ist **Enabled Reasoning** ausgeschaltet, denkt das Modell so, wie es das standardmäßig tut, und seine Überlegungen werden nicht angezeigt.
- Ist es eingeschaltet, sendet das Modell die Zusammenfassungen seiner Überlegungen, und sie werden als Reasoning des Story-Teils angezeigt. Der
  **Reasoning Effort** legt fest, wie viel es nachdenkt: Bei Gemini-3-Modellen ist es die Denkstufe (low, medium, high), bei den
  früheren Modellen ein Budget von 1 024, 8 192 oder 24 576 Denk-Tokens. **None** ist dasselbe wie ausgeschaltet.

Denk-Tokens zählen als erzeugte Tokens und werden von der Antwortgröße abgezogen, die Sie eingestellt haben: Verbraucht das Modell alles für das
Nachdenken, kommt der Story-Teil leer zurück, und die Fehlermeldung sagt, dass die Antwortgröße aufgebraucht wurde. Erhöhen Sie **Max Response Tokens**
oder verringern Sie den Aufwand.

<a id="what-works"></a>

## Was funktioniert

Alles, was eine Geschichte braucht, funktioniert wie bei einem OpenAI-kompatiblen Anbieter: Streaming, das Anhalten einer Generierung, Zusammenfassungen,
[Erweiterungen, die das Modell aufrufen](index.md), Funktionen, die das Modell aufrufen kann (der
[Namensgenerator](name-generator.md) bietet einige an), sowie Bilder und Dateien, die an eine Nachricht angehängt sind. Die Tokens, die ein Benutzer verbraucht, werden in den
Spalten **Tokens sent** und **Tokens generated** anhand der Zahlen gezählt, die Google meldet, und die
[Limits](../inference-providers.md#limits-of-shared-providers) eines freigegebenen Anbieters gelten.

Die in der Geschichte angezeigten Token-Zahlen (die Größe eines Teils, der Prompt) werden von Google gezählt (die Anfrage `countTokens` des
Modells), einmal für jeden Text: Die Antworten werden gemerkt. Wenn Google nicht gefragt werden kann (kein Schlüssel, kein Netzwerk, ein Fehler), schätzt Marginalia
die Zahl eine Minute lang selbst und versucht es dann wieder bei Google; ein Text, der gespeichert oder bearbeitet wird, während gerade ein anderer Speichervorgang
läuft, wird ebenfalls geschätzt. Die Schätzung weicht ein wenig von dem ab, was Google abrechnet. Die Bilder aus der Lore, die mit einem
Prompt mitgeschickt werden, zählt Google auf dieselbe Weise.

<a id="when-the-extension-is-not-loaded"></a>

## Wenn die Erweiterung nicht geladen ist

Die Anbieter, die Sie angelegt haben, bleiben in der Liste, wenn die Erweiterung entladen wird, mit dem Typ *Extension: google-genai*, und
funktionieren wieder, wenn die Erweiterung geladen wird. Solange sie nicht geladen ist, kann ein Buch, das einen solchen Anbieter verwendet, nichts generieren: Die Fehlermeldung
fordert Sie auf, die Erweiterung zu laden oder einen anderen Anbieter zu wählen. Der Anbieter lässt sich weiterhin öffnen, und seine allgemeinen Einstellungen lassen sich
ändern; die Gemini-Einstellungen werden nur angezeigt, wenn die Erweiterung geladen ist, und bleiben unangetastet.

<a id="not-supported"></a>

## Nicht unterstützt

- **Vertex AI** (Google Cloud mit einem Projekt und Anmeldedaten). Unterstützt werden nur API-Schlüssel der Gemini-API.
- Bilderzeugung und die anderen Ausgabearten von Gemini: Es wird nur Text geschrieben.
