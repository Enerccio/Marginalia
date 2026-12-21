---
label: Inferenzanbieter
order: 980
icon: server
---

# Inferenzanbieter

Ein Inferenzanbieter ist eine Verbindung zu einem Modell: die API-Adresse, der API-Schlüssel, das Modell und seine Grenzwerte. Jedes Buch verwendet einen Anbieter. Du kannst beliebig viele anlegen, zum Beispiel ein großes Cloud-Modell für die Geschichte und ein kleines lokales für Experimente, und ein Buch jederzeit zwischen ihnen umschalten.

Anbieter gehören zu deinem Konto. Andere Benutzer sehen weder sie noch ihre API-Schlüssel. API-Schlüssel werden verschlüsselt gespeichert (siehe
[Der Datenordner](administration/index.md#the-data-folder)).

Um einen Anbieter hinzuzufügen, brauchst du die Berechtigung **Eigene Modelle anlegen**, die dir ein Administrator erteilt (Administratoren haben sie immer, siehe [Berechtigungen](administration/permissions.md)). Ohne sie kannst du nur die Anbieter verwenden, die die Administratoren mit dir [teilen](#shared-providers); die Schaltfläche **Inferenzanbieter hinzufügen** wird dann nicht angezeigt.

![Der Tab „Inference Providers“](../images/inference-providers-list.png)

<a id="supported-apis"></a>

## Unterstützte APIs

Marginalia funktioniert mit jeder API, die die Schnittstelle **OpenAI Chat Completions** umsetzt (`/v1/chat/completions`,
mit Streaming). Die meisten Dienste und lokalen Server tun das:

| Dienst | OpenAI-URL |
|---|---|
| OpenAI | `https://api.openai.com/v1` |
| OpenRouter | `https://openrouter.ai/api/v1` |
| LiteLLM-Proxy | `http://localhost:4000/v1` |
| llama.cpp (`llama-server`) | `http://localhost:8080/v1` |
| LM Studio | `http://localhost:1234/v1` |
| Ollama | `http://localhost:11434/v1` |
| vLLM | `http://localhost:8000/v1` |

Die Ports sind die Standardwerte der jeweiligen Server; verwende die, auf denen dein Server tatsächlich läuft.

!!!warning Port 8080
Auch die Docker-Version von Marginalia verwendet Port 8080. Wenn du llama.cpp auf demselben Rechner betreibst, starte es auf einem anderen
Port (`llama-server --port 8081`).
!!!

!!!
Bei der [Docker-Version](getting-started/docker-server.md) bezeichnet `localhost` den Marginalia-Container. Verwende
`http://host.docker.internal:<port>/v1` für einen Modellserver auf demselben Rechner, siehe
[Modelle auf demselben Rechner](getting-started/docker-server.md#models-on-the-same-machine).
!!!
<a id="adding-a-provider"></a>

## Einen Anbieter hinzufügen

Öffnen Sie den Tab **Inferenzanbieter** und klicken Sie auf **Inferenzanbieter hinzufügen**. Vorhandene Anbieter bearbeiten Sie mit der Stift-Schaltfläche und löschen sie mit der Papierkorb-Schaltfläche. Die Klon-Schaltfläche (zwei Blätter) erstellt eine Kopie eines Anbieters unter einem Namen, den Sie bestätigen (dem des Originals mit *(Copy)*): Die Kopie hat dieselbe Adresse, dasselbe Modell, denselben **API-Schlüssel** (oder die Einstellungen der Erweiterung), dieselben Reasoning-Einstellungen, Token-Limits und Parameter, sodass ein zweites Modell beim selben Dienst nur einen Namen und einen Klick braucht.
Die Kopie ist nicht freigegeben und hat keine eigenen Limits oder Nutzungsdaten. Sie können nur Ihre eigenen Anbieter klonen (nicht den freigegebenen eines Administrators, dessen Schlüssel Sie nicht sehen dürfen) und nur, wenn Sie Anbieter anlegen dürfen.

Oben im Dialog:

| Feld | |
|---|---|
| **Name** | Ihr Name für den Anbieter, der angezeigt wird, wenn Sie ein Modell für ein Buch auswählen. Nennen Sie darin das Modell, z. B. `OpenRouter - Claude Sonnet`. |
| **Typ** | Die Art der API: **OpenAI-kompatibel** oder **Erweiterung** für einen Anbieter, den eine [Erweiterung](extensions/index.md) mitbringt (er wird nur angeboten, solange eine solche Erweiterung geladen ist, z. B. [Google Gemini](extensions/google-genai.md) oder [Anthropic Claude](extensions/anthropic.md)). Der Typ kann nach dem Anlegen des Anbieters nicht mehr geändert werden. |
| **Anbieter** | Nur beim Typ **Erweiterung**: Der Anbieter welcher Erweiterung dies ist. Deren eigene Einstellungen füllen den Tab *Einstellungen je Typ*. |
| **Grenze der Inhaltseinstufung** | Leer (keine Grenze), **Allgemein**, **Für Erwachsene** oder **Explizit**: Lorebooks, die höher eingestuft sind, und ihre Unter-Lorebooks werden nie an dieses Modell gesendet, ebenso wenig die höher eingestuften Einträge und Abschnitte von Einträgen. Siehe [Inhaltseinstufungen](lorebooks/lorebooks.md#content-ratings). Ein Klon behält die Grenze. |

<a id="per-type-settings"></a>

### Einstellungen je Typ

![Einstellungen je Typ mit geladener Modellliste](../images/inference-provider.png)

Der Tab ist höher als der Dialog und lässt sich scrollen. Die unteren Felder:

![Zeitlimit, Wiederholungen, zusätzliche Parameter und Verbindung testen](../images/inference-provider-2.png)

| Feld | |
|---|---|
| **OpenAI-URL (endet auf /v1)** | Die Basisadresse der API, siehe [die Tabelle oben](#supported-apis). Ohne `/chat/completions`. |
| **API-Schlüssel** | Der Schlüssel des Dienstes. Ein lokaler Server prüft ihn meist nicht: Lassen Sie das Feld leer, dann sendet Marginalia den Platzhalter `none`. |
| **Modell** | Das zu verwendende Modell. Klicken Sie auf **Aktualisieren**, um die Modellliste von der API zu laden, oder geben Sie die Modell-ID selbst ein (z. B. `anthropic/claude-sonnet-4.5` bei OpenRouter). |
| **Zeitlimit (Sekunden)** | Wie lange auf eine Antwort der API gewartet wird und auf weiteren Text, nachdem sie zu schreiben begonnen hat. Der Standard ist 300. Reasoning-Modelle brauchen unter Umständen Minuten bis zum ersten Text; eine Anfrage, bei der so lange nichts ankommt, schlägt mit einer Meldung zur Zeitüberschreitung fehl (das Denken eines Modells zählt als Text, ein Modell, das weiterdenkt, wird also nicht abgebrochen). Eine Änderung gilt ab der nächsten Anfrage, auch bei einem Agenten, der gerade arbeitet. |
| **Wiederholungen** | Wie oft eine Anfrage wiederholt wird, wenn die API mit einer Ratenbegrenzung (429) oder einem Serverfehler (5xx) antwortet oder nicht erreichbar ist. Die Wartezeit zwischen den Versuchen wächst, und ein `Retry-After`-Header der API wird beachtet. Der Standard ist 2, 0 schaltet Wiederholungen ab. Nur der Beginn einer Anfrage wird wiederholt, bereits angekommener Text wird nie doppelt geschrieben. Die [Anmerkungen](books/annotations.md), der [Knowledge Tracker](extensions/knowledge-tracker.md) und der [State Tracker](extensions/state-tracker.md) fragen außerdem ebenso oft erneut, wenn die Antwort des Modells angekommen ist, sich aber nicht lesen lässt (ein fehlerhaftes JSON). |
| **Tokenizer** | Wie Marginalia die Tokens der Texte für diesen Anbieter zählt. **Automatisch** (der Standard) probiert die Tokenizer-Endpunkte des Servers nacheinander durch (OpenAI, llama.cpp, LiteLLM) und verwendet den ersten, der antwortet, und eine lokale Schätzung, wenn keiner antwortet. Wählen Sie einen aus, um nur diesen zu verwenden, oder **LOCAL_TOKKIT** für die lokale Schätzung, die den Server nie aufruft (nützlich, wenn das Zählen den Server dazu bringen würde, ein anderes Modell zu laden). Ein Modell mit einer **GPU-Sperre** wird von selbst mit der lokalen Schätzung gezählt, solange die GPU etwas anderes geladen hat, sodass das Zählen es nie außerhalb seiner Reihe auf der GPU lädt. Auch ein Tokenizer aus einem Plugin wird hier aufgeführt; er erhält die Adresse, das Modell und den Text, nie den API-Schlüssel, und nur dann, wenn Sie ihn wählen. **Tokenizer testen** zählt einen Beispieltext mit dem, was der Anbieter probieren würde, und zeigt, was jeder geantwortet hat. Wenn Sie einen Anbieter anlegen, ist ein Plugin-Tokenizer, der zur Adresse passt, vorausgewählt, bis Sie selbst wählen. |
| **Das Denken zurücksenden** | Ob das Modell sein eigenes Denken in der nächsten Anfrage zurückbekommt, siehe [Das Denken zurücksenden](#send-the-thinking-back). Nur für OpenAI-kompatible Anbieter: Die Anbieter für Anthropic und Google senden von selbst, was ihre APIs benötigen. |
| **Zusätzliche Parameter** | Ein JSON-Objekt mit zusätzlichen Feldern für jede Anfrage an diesen Anbieter, z. B. `{"top_k": 40, "min_p": 0.05}` für einen lokalen Server oder `{"provider": {"order": ["anthropic"]}}` für OpenRouter. Ein hier gesetztes Feld hat Vorrang vor derselben Einstellung aus dem [Protokoll](protocols.md) (z. B. `temperature`) oder dem Antwortlimit (`max_completion_tokens`). Muss ein gültiges JSON-Objekt oder leer sein. |

Wenn Sie einen vorhandenen Anbieter bearbeiten, wird der API-Schlüssel nicht erneut angezeigt. Er bleibt unverändert, es sei denn, Sie klicken auf
**API-Schlüssel zurücksetzen** und geben einen neuen ein.

**Aktualisieren** fragt die API mit der URL und dem Schlüssel aus dem Formular nach ihrer Modellliste (`/v1/models`). Wenn das mit
*Failed to download model list* fehlschlägt, prüfen Sie die URL (sie muss auf `/v1` enden), den Schlüssel und ob der Server läuft.
Manche Dienste listen keine Modelle auf; geben Sie dann die Modell-ID ein.

**Verbindung testen** prüft die Werte im Formular, ohne zu speichern: Die API wird nach ihrer Modellliste gefragt und dann nach einer Antwort von einem Token des gewählten Werts im Feld **Modell**, ohne Wiederholungen. Eine Erfolgsmeldung bedeutet, dass URL, Schlüssel und Modell zusammen funktionieren. Ein Fehlschlag nennt die Ursache (siehe [Fehlermeldungen](#error-messages)). Manche Dienste haben keine Modellliste; dann braucht der Test nur die Antwort von einem Token.

<a id="general-settings"></a>

### Allgemeine Einstellungen

![Allgemeine Einstellungen eines Inferenzanbieters](../images/inference-provider-general.png)

| Feld | |
|---|---|
| **Maximale Kontextgröße** | Erforderlich. Wie viele Tokens das Modell insgesamt annimmt, Prompt und Antwort zusammen. |
| **Maximale Antwort-Tokens** | Erforderlich. Die längste Antwort, die das Modell schreiben darf. Wird als `max_completion_tokens` an die API gesendet, und so viel vom Kontext wird für die Antwort freigehalten. Muss kleiner sein als *Maximale Kontextgröße*. |
| **Verbindungen** | Wie viele Anfragen gleichzeitig zu diesem Modell unterwegs sein dürfen: alle zusammen, von jedem Benutzer und jeder Art (Ihre Generierung, eine Nebenabfrage, eine Übersetzung, eine Anmerkung, [Agenten](agents.md#one-model-several-agents), Plugins). Die übrigen warten, bis sie an der Reihe sind, in der Reihenfolge ihres Eintreffens; eine Generierung, die warten muss, zeigt *Waiting for the model: N requests before this one*, und **Stopp** nimmt sie aus der Warteschlange. **1** (der Standard) für einen lokalen Server mit einem Slot (eine GPU); ein Cloud-Modell, das mehrere Anfragen gleichzeitig beantwortet, kann mehr haben, sodass eine Nebenabfrage neben einer Generierung laufen kann. |
| **GPU-Sperre** | Nur wenn der Administrator [GPUs](administration/gpus.md) eingerichtet hat: die Sperre der GPU, auf der dieses Modell läuft, wenn die Karte mit anderen Modellen oder mit Bild- und Sprachservern geteilt wird. Jede Anfrage wartet dann, bis sie auf der GPU an der Reihe ist (gezählt zusammen mit den Anfragen davor), und wenn die GPU etwas anderes geladen hat, wird sie zuerst freigegeben und dieses Modell mit den Schritten der Sperre geladen. Leer: keine Sperre. |
| **Multimodal (nimmt Bilder an)** | Das Modell versteht Bilder, daher werden die [Bilder der Lorebook-Einträge](lorebooks/lorebooks.md#editing-in-full-screen), die ein Zug verwendet, zusammen mit ihrem Text gesendet. Standardmäßig aus: Schalten Sie es nur für ein Modell ein, das Bilder annimmt; ein Modell ohne Bildverständnis lehnt die Anfrage ab, und der Zug schlägt fehl. Die Bilder von Einträgen im Lore-Block kommen in eine eigene Nachricht direkt nach dem Systemprompt (mit einer kurzen Antwort des Modells), die anderen zu Ihrem Prompt. |
| **Position der Bilder** | (mit *Multimodal*) Wohin die Bilder kommen. *In der Systemnachricht* (nur OpenAI-kompatibel): Die Bilder des Lore-Blocks kommen in die Systemnachricht selbst, neben den Text der Lore; nur für einen Server und ein Chat-Template, die dort Bilder annehmen, die meisten tun das nicht, und die Anfrage schlägt fehl. *Vor dem Text der Benutzernachricht*: Jedes Bild steht vor dem Text seiner Nachricht, so wie Gemma 4 es haben möchte. *Nach dem Text der Benutzernachricht* (der Standard): danach. Audio und Dateien folgen immer auf den Text. |
| **Funktionsdefinitionen** | Wo das Modell die Funktionen liest, die es aufrufen kann (bei [Agenten](agents.md), Nebenabfragen und Plugins, die Funktionen anbieten). *In der Systemnachricht* (der Standard): nur als Tools der Anfrage, die das Chat-Template des Modells in den Systemzug einsetzt. *Vor* / *Nach dem Text der Benutzernachricht*: zusätzlich ausgeschrieben am Anfang oder Ende der letzten Benutzernachricht. Die Tools werden immer auch mitgesendet, der Server braucht sie, um einen Aufruf zu erkennen. |
| **Regel für Funktionsaufrufe**, **Position der Regel** | Eine Regel, die jeder Anfrage hinzugefügt wird, die Funktionen anbietet, für Modelle, die einen Aufruf als Text in ihre Antwort schreiben, statt ihn auszuführen, oder die aufhören, Funktionen aufzurufen. Zum Beispiel: *You act only through function calls. Never write a call as text in your reply; to use a function, call it.* Die Position legt fest, wohin sie kommt: in die Systemnachricht oder an den Anfang oder das Ende der letzten Benutzernachricht (der Standard); Gemma 4 befolgt sie in der Benutzernachricht viel besser. Leer: keine Regel. |
| **Aufeinanderfolgende Rollen zusammenführen** | Bevor eine Anfrage gesendet wird, werden aufeinanderfolgende Nachrichten derselben Rolle (user, user, user) zu einer Nachricht verbunden, getrennt durch eine Leerzeile. Verwenden Sie dies bei einem llama.cpp-Server und einem Modell mit Sliding Window Attention (Gemma), wenn ein Plugin direkt vor Ihrer letzten Nachricht einen Block als Benutzernachricht einfügt (zum Beispiel der Knowledge Tracker oder State Tracker): Der Block wird dann zum Anfang der letzten Benutzernachricht, wo llama.cpp einen Checkpoint des Prompts hält, sodass die Geschichte davor im Cache bleibt und nur das Ende erneut gelesen wird. Funktionsaufrufe und ihre Ergebnisse werden nie verbunden, ebenso wenig zwei Nachrichten, die beide Bilder enthalten. |
| **Benötigt Jailbreak**, **Jailbreak-Prompt** | Ein zusätzlicher Prompt für Modelle, die sich weigern, bestimmte Inhalte zu schreiben. Wenn aktiviert, wird der Jailbreak-Prompt ganz an den Anfang des Prompts gesetzt. |
| **Reasoning aktivieren**, **Reasoning-Aufwand** | Für Reasoning-Modelle („denkende“ Modelle), siehe [Reasoning-Modelle](#reasoning-models). |

Marginalia hält **Maximale Antwort-Tokens** des Kontexts für die Antwort frei und füllt den Rest mit dem Prompt:
Templates, [Lorebook](lorebooks/index.md)-Einträge und [Zusammenfassungen](books/summaries.md) werden mitgezählt, und die ältesten Teile der Geschichte, die nicht mehr hineinpassen, werden weggelassen. Bei einem Kontext von 32 000 Tokens und Antworten von bis zu 2 000 Tokens erhält der Prompt 30 000 Tokens.

Übernehmen Sie **Maximale Kontextgröße** aus der Dokumentation des Dienstes und setzen Sie den Wert etwas niedriger an: Token-Zählungen sind nicht immer exakt, und eine Anfrage, die das tatsächliche Limit überschreitet, schlägt fehl. Ein [Protokoll](protocols.md) kann beide Limits für manche Bücher senken, aber nicht erhöhen.
<a id="error-messages"></a>

## Fehlermeldungen

Wenn die API eine Anfrage ablehnt, zeigt Marginalia keinen internen Fehler, sondern sagt, was zu korrigieren ist, gefolgt von dem, was die API selbst gemeldet hat:

![Ein Fehler des Anbieters, wie er dem Benutzer angezeigt wird](../images/error-dialog.png)

| Meldung | Ursache |
|---|---|
| *The provider rejected the API key.* | **API-Schlüssel** falsch, abgelaufen oder nicht angegeben. |
| *Der API-Schlüssel darf dieses Modell oder diesen Endpunkt nicht verwenden.* | Der Schlüssel ist gültig, hat aber keinen Zugriff auf das Modell. |
| *The provider does not know the configured model.* | Falsches **Modell**; mit **Aktualisieren** siehst du die Namen, die die API kennt. |
| *Nothing was found at the configured URL.* | Falsche **OpenAI URL**; sie endet meist auf `/v1`. |
| *The prompt does not fit into the context of the model.* | **Maximale Kontextgröße** ist höher als das, was das Modell tatsächlich annimmt. Verringere den Wert. |
| *The provider is limiting requests.* | Ratenbegrenzung oder aufgebrauchtes Kontingent, auch nach den Wiederholungsversuchen. |
| *The provider failed to process the request.* | Der Dienst hat ein Problem (5xx), auch nach den Wiederholungsversuchen. |
| *The provider did not answer in time.* | Erhöhe **Zeitlimit (Sekunden)** oder prüfe den Server. |
| *Cannot connect to the provider.* | Der Server läuft nicht oder ist von Marginalia aus nicht erreichbar, oder die URL enthält einen Tippfehler. |
| *The provider rejected the request.* | Eine andere Ablehnung, oft wegen eines nicht unterstützten Felds in **Zusätzliche Parameter** oder wegen Reasoning, das das Modell nicht unterstützt. |

<a id="warning-before-sending"></a>

## Warnung vor dem Senden

Marginalia füllt den Kontext nur bis **Maximale Kontextgröße** minus **Maximale Antwort-Tokens**. Ist der fertige Prompt trotzdem größer (zum Beispiel, weil eine Erweiterung Text hinzugefügt hat oder die Token-Zählung ungenau war), zeigt eine Warnung die geschätzten Größen an, bevor die Anfrage gesendet wird. Die Anfrage wird dennoch gesendet; die API kann sie ablehnen oder den Prompt kürzen.

![Die Warnung zu einem Prompt, der möglicherweise nicht passt](../images/context-warning.png)

<a id="reasoning-models"></a>

## Reasoning-Modelle

Reasoning-Modelle denken nach, bevor sie antworten. Ist **Reasoning aktivieren** angehakt, sendet Marginalia den gewählten **Reasoning-Aufwand** (*Keine*, *Niedrig*, *Mittel* oder *Hoch*) als `reasoning_effort` an die API. Mehr Aufwand bedeutet meist besser geplanten Text, aber langsamere und teurere Antworten. Nicht jede API unterstützt den Parameter; wenn Anfragen mit aktiviertem Reasoning fehlschlagen, schalte es aus.

Manche Modelle erwarten andere Werte: Das Chat-Template eines lokalen Modells verlangt vielleicht `xhigh` oder `off` und lehnt `medium` ab. Wähle *Benutzerdefiniert* und trage den Wert unter **Eigener Reasoning-Aufwand** ein; er wird genau so gesendet, wie du ihn schreibst (solange das Feld leer ist, wird nichts gesendet). Die Anbieter von Erweiterungen (Anthropic, Google Gen AI, Grok) verwenden den Text nicht und lassen das Modell mit seiner Voreinstellung denken.

Wenn das Modell sein Reasoning zurückgibt (als `reasoning_content` oder `reasoning`, je nach Server), wird es über dem erzeugten Teil unter **Reasoning anzeigen** angezeigt. Das Reasoning gehört nicht zur Geschichte und wird nicht an das Modell zurückgesendet, es sei denn, du stellst **Das Denken zurücksenden** ein (siehe unten).

<a id="send-the-thinking-back"></a>

### Das Denken zurücksenden

**Das Denken zurücksenden** (unter *Einstellungen je Typ* eines OpenAI-kompatiblen Anbieters) legt fest, ob das Denken des Modells in der nächsten Anfrage an das Modell zurückgeht, und zwar als `reasoning_content` seiner früheren Nachricht:

| Wert | |
|---|---|
| **Keine** (Standard) | Nie. Richtig für die meisten Modelle und Server und für APIs, die ein unbekanntes Feld ablehnen. |
| **Zwischen Tool-Aufrufen** | Nur solange die Tool-Aufrufe einer Antwort laufen: Das Modell, das ein Tool aufgerufen hat, bekommt mit dem Ergebnis sein eigenes Denken zurück. Eine neue Nachricht von dir beginnt ohne das alte Denken. Das verlangt Google für Gemma 4 (*Gedanken dürfen zwischen den Funktionsaufrufen nicht entfernt werden*, werden aber zwischen den Gesprächsrunden entfernt). |
| **Immer** | Auch bei den früheren Antworten, die ein Denken enthalten, sofern der Chat es aufbewahrt (der Plot-Assistent der Arc Outline tut das). Ein Server, dessen Template altes Denken selbst verwirft, wie das von Gemma 4, ignoriert es. |

Die Einstellung gilt für die Tool-Schleife (den Plot-Assistenten und die Generatoren, die Tools verwenden) und für Agenten: Ein Agent bekommt das Denken seiner früheren Runden zurück, solange die Tool-Aufrufe eines Zuges laufen (das Denken wird mit der Nachricht in der Konsole aufbewahrt, nicht in der gespeicherten Nachricht). Der Server muss das Feld annehmen: llama.cpp tut das (es liest `reasoning_content`, nicht `reasoning`), auch hinter LiteLLM; ein Anbieter, der unbekannte Nachrichtenfelder ablehnt, liefert dann einen Fehler. In diesem Fall lass die Einstellung auf *Keine*.

![Reasoning eines erzeugten Teils](../images/reasoning-view.png)

Das Reasoning zählt zur Antwort: Gib Reasoning-Modellen höhere **Maximale Antwort-Tokens**, sonst wird der Text nach einem langen Reasoning möglicherweise abgeschnitten.

<a id="token-counting"></a>

## Token-Zählung

Marginalia zählt Tokens, um zu entscheiden, wie viel von der Geschichte in den Prompt passt. Wenn möglich, fragt es den Anbieter und probiert diese Methoden der Reihe nach aus:

1. den Endpunkt von OpenAI zum Zählen der Tokens (`/v1/responses/input_tokens`),
2. den Endpunkt `/tokenize` von llama.cpp,
3. den Endpunkt `/tokenize` von LiteLLM,
4. den Endpunkt `/v1/messages/count_tokens` von LiteLLM (für Modelle von Anthropic),
5. eine lokale Schätzung mit dem Tokenizer von OpenAI.

Die erste Methode, die funktioniert, wird von da an verwendet. Die lokale Schätzung liegt bei den meisten Modellen nah am richtigen Wert, ist aber nicht exakt. Das ist ein weiterer Grund, **Maximale Kontextgröße** etwas unter der tatsächlichen Grenze zu halten. Anbieter vom Typ *Erweiterung* zählen so, wie es ihre Erweiterung vorgibt; die Anbieter [Google Gemini](extensions/google-genai.md) und [Anthropic Claude](extensions/anthropic.md) lassen den Anbieter zählen.

## Prompt-Cache

Jede Anfrage, die Marginalia für eine Art von Arbeit stellt (ein neuer Teil, eine Anmerkung, eine Neufassung, eine Zusammenfassung...), trägt den Header `X-Session-ID`, einen Hash, der für denselben Benutzer und dieselbe Art gleich ist. Ein Server oder Proxy, der einen Prompt-Cache führt, kann damit den Cache der vorherigen Anfrage dieser Art finden. Ein Server, der den Header nicht kennt, ignoriert ihn. Siehe [Prompt-Cache und Sitzungs-ID](prompt-cache.md), mit einem Beispiel für einen Slot von llama.cpp, der auf der Festplatte gespeichert wird.

<a id="shared-providers"></a>

## Geteilte Anbieter

In einer Installation mit mehreren Benutzern kann ein Administrator einen Anbieter **teilen**: Hake im Dialog des Anbieters **Mit allen Benutzern geteilt** an (das Kontrollkästchen gibt es nur für Administratoren). Jeder Benutzer findet ihn dann in der Liste **Modell** seiner Bücher und in seinem Tab **Inferenzanbieter**, gekennzeichnet mit *Geteilt* **Ja**. Die Benutzer können ihn verwenden, aber sie können ihn nicht öffnen, weder seine Adresse noch seinen API-Schlüssel sehen und ihn weder ändern noch löschen; das kann nur sein Besitzer. Bücher, Backups und Wiederherstellungen, die auf einen geteilten Anbieter verweisen, funktionieren weiterhin für alle, die ihn sehen können.

![Ein geteilter Anbieter im Tab Inferenzanbieter eines normalen Benutzers](../images/provider-shared-user.png)

Wenn du einen Anbieter teilst, können die anderen Benutzer das Kontingent des Besitzers bei dem Dienst verbrauchen. Wie du Benutzer daran hinderst, eigene Anbieter hinzuzufügen, sodass sie nur die geteilten verwenden können, steht unter [Benutzer und Anbieter](administration/users.md#users-and-providers).
<a id="limits-of-shared-providers"></a>

## Grenzen gemeinsam genutzter Anbieter

Ein Administrator kann begrenzen, was jeder Benutzer mit einem gemeinsam genutzten Anbieter tun darf. Im Tab **Inferenzanbieter** hat der
Administrator, dem ein gemeinsam genutzter Anbieter gehört, in dessen Zeile eine Schaltfläche **Limits** (ein Benutzer mit einem Schloss), die eine Tabelle mit
den festgelegten Limits öffnet. **Limit hinzufügen** legt ein neues an: Wähle den Benutzer und eine Limitart aus.

![Die Limits eines gemeinsam genutzten Anbieters](../images/provider-limits.png)

| Limitart | Bedeutung |
|---|---|
| Unlimited | Kein Limit (dasselbe, wie keines zu haben). |
| Token limit | Der Benutzer kann pro Zeitraum bis zur angegebenen Anzahl Tokens verbrauchen. |
| Not available | Der Benutzer kann den Anbieter nicht nutzen; alles, was eine Anfrage an ihn senden würde, schlägt fehl. |

Ein **Token limit** hat einen **reset** (täglich, wöchentlich ab Montag oder monatlich; Kalenderzeiträume in der Zeitzone des
Servers) und drei Limits, die jeweils leer bleiben können, wenn es kein Limit geben soll: die **gesendeten** Tokens, die **generierten** Tokens und
beide zusammen (**insgesamt**). Was zuerst erreicht wird, stoppt den Benutzer bis zum nächsten Zurücksetzen. Sind alle drei gesetzt, darf die
Summe aus dem Limit für gesendete und dem für generierte Tokens nicht unter dem Gesamtlimit liegen (das Gesamtlimit könnte dann nie erreicht werden), sonst verweigert der Dialog
das Speichern. Zum Beispiel ist ein Gesamtlimit von 100,000 mit 100,000 gesendeten und 20,000 generierten in Ordnung, ein Gesamtlimit von 100,000 mit
20,000 gesendeten und 10,000 generierten dagegen nicht.

![Ein Limit hinzufügen](../images/provider-limit-edit.png)

Nichts wird zeitgesteuert zurückgesetzt: Die verbrauchten Tokens beginnen wieder bei null, wenn der Benutzer den Anbieter in einem neuen Zeitraum zum ersten Mal nutzt
(oder sich seine Limits ansieht). Die Größe einer Anfrage ist bekannt, bevor sie gesendet wird, daher wird eine Anfrage abgelehnt, deren Prompt den
Benutzer über das Limit für **gesendete** Tokens oder das **Gesamtlimit** bringen würde (der Prompt wird mit Marginalias eigener Schätzung gemessen,
die ein wenig von der Zählung des Dienstes abweichen kann). Die **generierten** Tokens sind nicht im Voraus bekannt: Sie werden gezählt,
wenn die Anfrage endet, sodass der Benutzer erst gestoppt wird, sobald das Limit erreicht ist, und die letzte Antwort darüber hinausgehen kann. Benutzer
ohne Limit in der Tabelle sind nicht beschränkt.

Damit die generierten Tokens das Limit nicht überschreiten, aktiviere **Hard limit** (nur bei einem Limit für die generierten Tokens verfügbar).
Eine Anfrage reserviert Platz für die größte Antwort, die sie zulässt (die **Max Response Size** des Anbieters oder den niedrigeren Wert
des Protokolls), und bei einem harten Limit wird sie abgelehnt, wenn diese Reserve nicht in das passt, was vom Limit für generierte Tokens
übrig ist. Ein hartes Limit, das unter der Antwortgröße des Anbieters liegt, lehnt also jede Anfrage ab; die Tabelle und die Info des
Benutzers zeigen neben einem solchen Limit *hart* an. Das harte Limit gilt nur für die generierten Tokens, das **Gesamtlimit** kann weiterhin
durch die letzte Antwort überschritten werden.

Jeder Benutzer sieht die gemeinsam genutzten Anbieter in seinem Tab als schreibgeschützte Zeilen. Die Schaltfläche **info** (der Kreis mit einem *i*) eines
gemeinsam genutzten Anbieters zeigt sein eigenes Limit: was er in diesem Zeitraum verbraucht hat, die Limits und wann sie zurückgesetzt werden. Ist ein Limit
erreicht, zeigen der Story-Editor, die Zusammenfassungen und die Erweiterungen einen Fehler an, anstatt die Anfrage zu senden.

![Die Limits, die ein Benutzer sieht, mit dem Verbrauch in diesem Zeitraum](../images/provider-limit-info.png)

<a id="usage"></a>

## Nutzung

Der Tab **Inferenzanbieter** zeigt für jeden Anbieter die **Gesendeten Tokens** (den Prompt, „prefill“) und die **Generierten Tokens** (die
Antwort, einschließlich Reasoning), die du mit ihm verbraucht hast, summiert über all deine Bücher, Zusammenfassungen und Erweiterungen. Ein gemeinsam genutzter
Anbieter führt für jeden Benutzer eine eigene Zählung, sodass du nur deinen Anteil siehst.

Administratoren haben im Tab außerdem eine Schaltfläche **Nutzung je Benutzer**, die eine Tabelle mit dem öffnet, was jeder Benutzer bei jedem
Anbieter verbraucht hat (gesendete Tokens, generierte Tokens, Anfragen und Zeitpunkt der letzten).

![Nutzung je Benutzer](../images/provider-usage.png)

Die Zahlen sind die, die der Dienst meldet. Ein Dienst, der sie nicht meldet (oder eine Anfrage, die du mittendrin abbrichst),
wird mit der lokalen Schätzung gezählt, die unter [Token-Zählung](#token-counting) beschrieben ist, daher sind diese Zahlen Näherungswerte.
Eine Anfrage, die fehlschlägt, bevor irgendein Text angekommen ist, wird nicht gezählt. Sofern ein Administrator für dich bei einem gemeinsam genutzten Anbieter kein
[Limit](#limits-of-shared-providers) festgelegt hat, dienen die Zählungen nur zur Information.

!!!
Marginalia bittet den Dienst, die Token-Zahlen zu melden (`stream_options` mit `include_usage`). Um das für einen
Anbieter zu ändern, trage ein eigenes `stream_options` in dessen Feld **Zusätzliche Parameter** ein, zum Beispiel
`{"stream_options": {"include_usage": false}}`: Es ersetzt, was Marginalia sendet, und die lokale Schätzung wird verwendet.
!!!

<a id="using-a-provider-in-a-book"></a>

## Einen Anbieter in einem Buch verwenden

Jedes Buch hat sein Modell im Feld **Modell** seines Tabs **Info**. Um einen Anbieter für alle neuen Bücher zu verwenden, wähle ihn
als **Standardmodell** im Tab **Einstellungen** aus. Wird der Anbieter eines Buches geändert, wirkt sich das ab dem nächsten generierten
Teil aus; zuvor geschriebene Teile bleiben, wie sie sind.

<a id="troubleshooting"></a>

## Fehlerbehebung

| Problem | Was zu prüfen ist |
|---|---|
| *Failed to download model list* | URL endet auf `/v1`, API-Schlüssel, der Server läuft und ist von Marginalia aus erreichbar. Gib die Modell-ID ein, falls der Dienst keine Modellliste hat. |
| *The provider did not answer in time.* | Erhöhe **Zeitlimit (Sekunden)** des Anbieters; Reasoning-Modelle können Minuten brauchen. |
| *The provider is limiting requests.* | Warte oder erhöhe **Wiederholungen**. |
| *Dem Buch fehlt ein Modell.* | Das Buch hat keinen Anbieter. Wähle einen unter **Info → Modell** aus. |
| *Das Kontextlimit reicht nicht aus.* | Der Prompt ohne jede Story passt nicht in den Kontext abzüglich der Antwort-Tokens. Erhöhe **Maximale Kontextgröße** (oder **Maximale Kontext-Tokens** des Protokolls), verringere **Maximale Antwort-Tokens** oder kürze die Vorlagen und Lorebook-Einträge. |
| Text bricht mittendrin ab | **Maximale Antwort-Tokens** (oder **Maximale Antwort-Tokens** des Protokolls) ist zu niedrig, besonders bei Reasoning-Modellen. |
| Fehler von der API bei aktiviertem Reasoning | Die API unterstützt `reasoning_effort` nicht. Deaktiviere **Reasoning aktivieren**. |
