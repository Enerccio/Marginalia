---
label: Google Gemini
order: 14
---

# Google Gemini

Fügt die Gemini-Modelle von Google als [Inference-Provider](../inference-providers.md) hinzu, und zwar über Googles eigene API statt über eine OpenAI-kompatible.

Google bietet auch einen OpenAI-kompatiblen Endpunkt an, der mit dem normalen Provider *OpenAI Compatible* funktioniert. Diese Erweiterung spricht die Gemini API direkt an (über das Google Gen AI SDK) und bietet damit, was der kompatible Endpunkt nicht kann: die **Zusammenfassungen des Denkprozesses des Modells**, die als Reasoning angezeigt werden, die Denkstufe von Gemini 3 und das Denkbudget der früheren Modelle, die Sicherheitsfilter und die genauen Token-Zahlen, die Google meldet.

!!!warning Dein Geschichtentext geht an Google
Jede Anfrage einer KI, die diesen Provider verwendet – der Prompt mit der Geschichte, den Lorebook-Einträgen und den Zusammenfassungen, die Antworten des Modells, die Dateien und Bilder, die ein Agent oder ein Befehl sendet –, wird an die Server von Google geschickt
(`generativelanguage.googleapis.com` oder den Proxy, den du eingestellt hast). Was dort damit geschieht, bestimmen die Nutzungsbedingungen und die Datenschutzerklärung von Google für die Gemini API
(Aufbewahrung, Verwendung zur Verbesserung der Modelle; das hängt vom Tarif deines API-Schlüssels ab). Die
anderen Provider senden an den Server, den du gewählt hast, und das kann dein eigener sein. Verwende diesen Provider nicht für Text, den du nicht an
Google senden darfst. Auf einem Server, den du mit anderen Benutzern teilst, sendet ein Administrator, der eine KI dieses Providers freigibt, den Geschichtentext
aller, die sie verwenden, an Google.
!!!

<a id="installing"></a>

## Installation

Lade die Erweiterung unter *Admin → Extensions*, wie in [Erweiterungen verwalten](../administration/extensions.md) beschrieben.
Die JAR-Datei ist groß (etwa 14 MB): Sie enthält das SDK von Google und die Bibliotheken, die nur das SDK braucht. Sonst verwendet nichts in Marginalia
diese Bibliotheken.

Sobald die Erweiterung geladen ist, hat die Liste **Type** im Dialog des Inference-Providers einen neuen Eintrag, **Extension**, und die Liste **Provider**
oben auf dem Tab *Per Type Settings* bietet **Google Gemini** an (es ist bereits ausgewählt, solange es der einzige Eintrag ist).
Ist keine Erweiterung geladen, die KIs bereitstellt, wird **Extension** nicht angeboten.

<a id="adding-a-gemini-provider"></a>

## Einen Gemini-Provider hinzufügen

1. Hole dir einen API-Schlüssel in [Google AI Studio](https://aistudio.google.com/apikey).
2. Klicke auf dem Tab **Inference Providers** auf **Add Inference Provider**, gib einen **Name** ein, wähle den Typ **Extension** und
   den Provider **Google Gemini**.
3. Fülle die *General Settings* (Kontextgröße, Antwortgröße, [Reasoning](#reasoning)) und die Einstellungen des
   Providers auf dem Tab *Per Type Settings* aus und klicke dann auf **Test Connection**.

![Die allgemeinen Einstellungen eines Providers vom Typ Extension](../../images/plugin-googlegenai-general.png)

![Die Per Type Settings des Providers Google Gemini](../../images/plugin-googlegenai.png)

Der Provider steht dann wie jeder andere in der Liste, mit dem Namen des Providers in der Spalte *Type*:

![Die Liste Inference Providers mit einem Google-Gemini-Provider](../../images/plugin-googlegenai-list.png)

| Feld | |
|---|---|
| **Api Key** | Der Schlüssel aus Google AI Studio. Er wird verschlüsselt gespeichert und nicht wieder angezeigt; wenn du den Provider bearbeitest, klicke auf **Reset**, um einen anderen einzugeben. |
| **Model** | Das Modell, das verwendet werden soll, z. B. `gemini-2.5-flash` oder `gemini-3-pro-preview`. **Refresh** listet die Modelle auf, die dein Schlüssel zum Schreiben von Text verwenden kann; du kannst auch einen Namen eintippen, der nicht in der Liste steht. |
| **URL** | Optional. Bleibt das Feld leer, wird die API von Google (`generativelanguage.googleapis.com`) verwendet; trage hier etwas ein, um die Anfragen über einen Proxy zu schicken. |
| **Timeout (seconds)** | Wie lange auf eine Antwort von Google gewartet wird und, wenn das Schreiben begonnen hat, auf weiteren Text. Der Standardwert ist 300. |
| **Retries** | Wie oft eine Anfrage wiederholt wird, wenn Google mit einer Ratenbegrenzung (429) oder einem Serverfehler (5xx) antwortet oder nicht erreichbar ist. Der Standardwert ist 2, 0 schaltet die Wiederholungen ab. |
| **Turn off the safety filters** | Sendet `BLOCK_NONE` für die einstellbaren Sicherheitskategorien (Belästigung, Hassrede, sexuell explizite Inhalte, gefährliche Inhalte). Belletristik läuft oft in diese Filter. Manche Inhalte blockiert Google trotzdem, egal was gesendet wird. |

**Test Connection** listet die Modelle auf und fordert vom gewählten Modell ein paar Tokens an, und zwar mit den Werten aus dem Dialog (bevor du sie speicherst).

## Reasoning

Die Reasoning-Einstellungen sind die aus den allgemeinen Einstellungen des Providers, wie bei jedem Provider:

- Ist **Enabled Reasoning** ausgeschaltet, denkt das Modell so, wie es das standardmäßig tut, und sein Denkprozess wird nicht angezeigt.
- Ist es eingeschaltet, sendet das Modell die Zusammenfassungen seines Denkprozesses, und sie werden als Reasoning des Geschichtenteils angezeigt. Der
  **Reasoning Effort** legt fest, wie viel es nachdenkt: Bei Gemini-3-Modellen ist es die Denkstufe (niedrig, mittel, hoch), bei den
  früheren Modellen ein Budget von 1 024, 8 192 oder 24 576 Denk-Tokens. **None** entspricht ausgeschaltet; bei **Custom** denkt das
  Modell so viel, wie es das standardmäßig tut.

Denk-Tokens zählen als erzeugte Tokens und werden von der Antwortgröße abgezogen, die du eingestellt hast: Verbraucht das Modell alles zum Nachdenken, kommt der Geschichtenteil leer zurück, und die Fehlermeldung besagt, dass die Antwortgröße aufgebraucht wurde. Erhöhe **Max Response Tokens**
oder verringere den Aufwand.

<a id="what-works"></a>

## Was funktioniert

Alles, was eine Geschichte braucht, funktioniert wie bei einem OpenAI-kompatiblen Provider: Streaming, das Abbrechen einer Generierung, Zusammenfassungen,
[Erweiterungen, die das Modell aufrufen](index.md), Funktionen, die das Modell aufrufen kann (der
[Name generator](name-generator.md) bietet einige an), sowie Bilder und Dateien, die an eine Nachricht angehängt sind. Die Tokens, die ein Benutzer verbraucht, werden in den
Spalten **Tokens sent** und **Tokens generated** anhand der Zahlen gezählt, die Google meldet, und die
[Limits](../inference-providers.md#limits-of-shared-providers) eines freigegebenen Providers gelten.

Die Token-Zahlen, die in der Geschichte angezeigt werden (die Größe eines Teils, der Prompt), werden von Google gezählt (über die Anfrage `countTokens` des
Modells), einmal für jeden Text: Die Antworten werden gemerkt. Wenn Google nicht befragt werden kann (kein Schlüssel, kein Netzwerk, ein Fehler), schätzt Marginalia
die Anzahl eine Minute lang selbst und versucht es dann wieder bei Google; ein Text, der gespeichert oder bearbeitet wird, während gerade ein anderer Speichervorgang
läuft, wird ebenfalls geschätzt. Die Schätzung weicht ein wenig von dem ab, was Google abrechnet. Die Bilder aus der Lore, die mit einem
Prompt mitgeschickt werden, zählt Google auf dieselbe Weise.

<a id="when-the-extension-is-not-loaded"></a>

## Wenn die Erweiterung nicht geladen ist

Die Provider, die du angelegt hast, bleiben in der Liste, wenn die Erweiterung entladen wird, mit dem Typ *Extension: google-genai*, und
funktionieren wieder, sobald die Erweiterung geladen ist. Solange sie nicht geladen ist, kann ein Buch, das einen solchen Provider verwendet, nichts generieren: Die Fehlermeldung
fordert dich auf, die Erweiterung zu laden oder einen anderen Provider zu wählen. Der Provider lässt sich weiterhin öffnen, und seine allgemeinen Einstellungen
lassen sich ändern; die Gemini-Einstellungen werden nur angezeigt, wenn die Erweiterung geladen ist, und bleiben unangetastet.

<a id="not-supported"></a>

## Nicht unterstützt

- **Vertex AI** (Google Cloud mit einem Projekt und Zugangsdaten). Unterstützt werden nur API-Schlüssel der Gemini API.
- Bildgenerierung und die anderen Ausgabearten von Gemini: Es wird nur Text geschrieben.
