---
label: Inferenzanbieter
order: 980
icon: server
---

# Inferenzanbieter

Ein Inferenzanbieter ist eine Verbindung zu einem Modell: die API-Adresse, der API-Schlüssel, das Modell und seine Grenzen. Jedes
Buch verwendet einen Anbieter. Du kannst so viele anlegen, wie du möchtest, zum Beispiel ein großes Cloud-Modell für die Geschichte und ein kleines
lokales zum Experimentieren, und ein Buch jederzeit zwischen ihnen umschalten.

Anbieter gehören zu deinem Konto. Andere Benutzer sehen weder sie noch ihre API-Schlüssel. API-Schlüssel werden verschlüsselt gespeichert (siehe
[Der Datenordner](administration/index.md#the-data-folder)).

Um einen Anbieter hinzuzufügen, brauchst du die Berechtigung **Create own models**, die dir ein Administrator erteilt (Administratoren haben
sie immer, siehe [Berechtigungen](administration/permissions.md)). Ohne sie kannst du nur die Anbieter verwenden, die die
Administratoren mit dir [teilen](#shared-providers); die Schaltfläche **Add Inference Provider** wird nicht angezeigt.

![Der Tab „Inference Providers“](../images/inference-providers-list.png)

<a id="supported-apis"></a>

## Unterstützte APIs

Marginalia funktioniert mit jeder API, die die Schnittstelle **OpenAI Chat Completions** implementiert (`/v1/chat/completions`,
mit Streaming). Die meisten Dienste und lokalen Server tun das:

| Dienst | OpenAI-URL |
|---|---|
| OpenAI | `https://api.openai.com/v1` |
| OpenRouter | `https://openrouter.ai/api/v1` |
| LiteLLM proxy | `http://localhost:4000/v1` |
| llama.cpp (`llama-server`) | `http://localhost:8080/v1` |
| LM Studio | `http://localhost:1234/v1` |
| Ollama | `http://localhost:11434/v1` |
| vLLM | `http://localhost:8000/v1` |

Die Ports sind die Standardwerte des jeweiligen Servers; verwende die, auf denen dein Server tatsächlich läuft.

!!!warning Port 8080
Die Docker-Version von Marginalia verwendet ebenfalls Port 8080. Wenn du llama.cpp auf demselben Rechner betreibst, starte es auf einem anderen
Port (`llama-server --port 8081`).
!!!

!!!
Bei der [Docker-Version](getting-started/docker-server.md) bezeichnet `localhost` den Marginalia-Container. Verwende
`http://host.docker.internal:<port>/v1` für einen Modellserver auf demselben Rechner, siehe
[Modelle auf demselben Rechner](getting-started/docker-server.md#models-on-the-same-machine).
!!!
<a id="adding-a-provider"></a>

## Einen Anbieter hinzufügen

Öffnen Sie den Tab **Inference Providers** und klicken Sie auf **Add Inference Provider**. Vorhandene Anbieter bearbeiten Sie mit der Stift-Schaltfläche und löschen sie mit der Papierkorb-Schaltfläche. Die Schaltfläche zum Klonen (zwei Blätter) legt eine Kopie eines Anbieters unter einem Namen an, den Sie bestätigen (den des Originals mit *(Copy)*): Die Kopie hat dieselbe Adresse, dasselbe Modell, denselben **API key** (oder die Einstellungen der Erweiterung), dieselben Reasoning-Einstellungen, Token-Limits und Parameter, sodass ein zweites Modell beim selben Dienst nur einen Namen und einen Klick braucht. Die Kopie ist nicht freigegeben und hat weder eigene Limits noch eigene Nutzungsdaten. Klonen können Sie nur Ihre eigenen Anbieter (nicht den freigegebenen Anbieter eines Administrators, dessen Schlüssel Sie nicht sehen dürfen) und nur, wenn Sie Anbieter anlegen dürfen.

Oben im Dialog:

| Feld | |
|---|---|
| **Name** | Ihr Name für den Anbieter, der angezeigt wird, wenn Sie ein Modell für ein Buch auswählen. Nehmen Sie das Modell mit auf, z. B. `OpenRouter - Claude Sonnet`. |
| **Type** | Die Art der API: **OpenAI Compatible** oder **Extension** für einen Anbieter, den eine [Erweiterung](extensions/index.md) mitbringt (er wird nur angeboten, solange eine solche Erweiterung geladen ist, z. B. [Google Gemini](extensions/google-genai.md) oder [Anthropic Claude](extensions/anthropic.md)). Der Typ kann nicht mehr geändert werden, nachdem der Anbieter angelegt wurde. |
| **Provider** | Nur beim Typ **Extension**: von welcher Erweiterung dieser Anbieter stammt. Ihre eigenen Einstellungen füllen den Tab *Per Type Settings*. |

### Per Type Settings

![Per Type Settings mit geladener Modellliste](../images/inference-provider.png)

Der Tab ist höher als der Dialog und lässt sich scrollen. Die unteren Felder:

![Timeout, Wiederholungen, zusätzliche Parameter und Test Connection](../images/inference-provider-2.png)

| Feld | |
|---|---|
| **OpenAI URL (ends with /v1)** | Die Basisadresse der API, siehe [die Tabelle oben](#supported-apis). Ohne `/chat/completions`. |
| **Api Key** | Der Schlüssel des Dienstes. Ein lokaler Server prüft ihn normalerweise nicht: Lassen Sie das Feld leer, dann sendet Marginalia den Platzhalter `none`. |
| **Model** | Das zu verwendende Modell. Klicken Sie auf **Refresh**, um die Liste der Modelle von der API zu laden, oder geben Sie die Modell-ID selbst ein (z. B. `anthropic/claude-sonnet-4.5` bei OpenRouter). |
| **Timeout (seconds)** | Wie lange auf die Antwort der API gewartet wird, und auf weiteren Text, sobald sie zu schreiben begonnen hat. Der Standardwert ist 300. Reasoning-Modelle brauchen vor dem ersten Text unter Umständen Minuten; eine Anfrage, bei der so lange nichts ankommt, schlägt mit einer Timeout-Meldung fehl (das Denken eines Modells zählt als Text, ein Modell, das weiterdenkt, wird also nicht abgebrochen). Eine Änderung gilt ab der nächsten Anfrage, auch für einen Agenten, der gerade arbeitet. |
| **Retries** | Wie oft eine Anfrage wiederholt wird, wenn die API mit einem Rate-Limit (429) oder einem Serverfehler (5xx) antwortet oder nicht erreichbar ist. Die Wartezeit zwischen den Versuchen wird länger, und ein `Retry-After`-Header der API wird beachtet. Der Standardwert ist 2, 0 schaltet das Wiederholen ab. Nur der Beginn einer Anfrage wird wiederholt, bereits angekommener Text wird nie doppelt geschrieben. |
| **Tokenizer** | Wie Marginalia die Tokens der Texte für diesen Anbieter zählt. **Automatic** (der Standard) probiert nacheinander die Tokenizer-Endpunkte des Servers aus (OpenAI, llama.cpp, LiteLLM) und verwendet den ersten, der antwortet, und eine lokale Schätzung, wenn keiner antwortet. Wählen Sie einen aus, um nur diesen zu verwenden, oder **LOCAL_TOKKIT** für die lokale Schätzung, die den Server nie aufruft (nützlich, wenn der Server zum Zählen ein anderes Modell laden müsste). Auch ein Tokenizer aus einem Plugin ist hier aufgeführt; er erhält die Adresse, das Modell und den Text, nie den API-Schlüssel, und nur, wenn Sie ihn auswählen. **Test tokenizer** zählt einen Beispieltext mit dem, was der Anbieter versuchen würde, und zeigt, was jeder geantwortet hat. Wenn Sie einen Anbieter anlegen, ist ein zur Adresse passender Plugin-Tokenizer vorausgewählt, bis Sie selbst wählen. |
| **Send the thinking back** | Ob das Modell in der nächsten Anfrage sein eigenes Denken zurückbekommt, siehe [Das Denken zurücksenden](#send-the-thinking-back). Nur für OpenAI-kompatible Anbieter: Die Anbieter für Anthropic und Google senden von selbst, was ihre APIs benötigen. |
| **Additional Parameters** | Ein JSON-Objekt mit zusätzlichen Feldern für jede Anfrage an diesen Anbieter, z. B. `{"top_k": 40, "min_p": 0.05}` für einen lokalen Server oder `{"provider": {"order": ["anthropic"]}}` für OpenRouter. Ein hier gesetztes Feld hat Vorrang vor derselben Einstellung aus dem [Protokoll](protocols.md) (z. B. `temperature`) oder dem Antwortlimit (`max_completion_tokens`). Muss ein gültiges JSON-Objekt oder leer sein. |

Wenn Sie einen vorhandenen Anbieter bearbeiten, wird der API-Schlüssel nicht erneut angezeigt. Er bleibt unverändert erhalten, sofern Sie nicht auf **Reset Api Key** klicken und einen neuen eingeben.

**Refresh** fragt mit URL und Schlüssel aus dem Formular die Modellliste der API ab (`/v1/models`). Schlägt das mit *Failed to download model list* fehl, prüfen Sie die URL (sie muss mit `/v1` enden), den Schlüssel und ob der Server läuft. Manche Dienste listen keine Modelle auf; geben Sie stattdessen die Modell-ID ein.

**Test Connection** prüft die Werte im Formular, ohne zu speichern: Es fragt die Modellliste der API ab und dann beim ausgewählten **Model** eine Antwort von einem Token an, ohne Wiederholungen. Eine Erfolgsmeldung bedeutet, dass URL, Schlüssel und Modell zusammen funktionieren. Ein Fehlschlag nennt die Ursache (siehe [Fehlermeldungen](#error-messages)). Manche Dienste haben keine Modellliste; der Test braucht dann nur die Antwort von einem Token.

### General Settings

![General Settings eines Inference-Anbieters](../images/inference-provider-general.png)

| Feld | |
|---|---|
| **Max Context Size** | Pflichtfeld. Wie viele Tokens das Modell insgesamt annimmt, Prompt und Antwort zusammen. |
| **Max Response Tokens** | Pflichtfeld. Die längste Antwort, die das Modell schreiben darf. Wird als `max_completion_tokens` an die API gesendet, und so viel vom Kontext wird für die Antwort freigehalten. Muss kleiner als *Max Context Size* sein. |
| **Connections** | Wie viele Anfragen gleichzeitig zu diesem Modell unterwegs sein dürfen: alle zusammen, von jedem Benutzer und jeder Art (Ihre Generierung, eine Nebenabfrage, eine Übersetzung, eine Anmerkung, [Agenten](agents.md#one-model-several-agents), Plugins). Die anderen warten, bis sie an der Reihe sind, in der Reihenfolge ihres Eintreffens; eine Generierung, die warten muss, meldet *Waiting for the model: N requests before this one*, und **Stop** nimmt sie aus der Warteschlange. **1** (der Standard) für einen lokalen Server mit einem Slot (eine GPU); ein Cloud-Modell, das mehrere Anfragen gleichzeitig beantwortet, kann mehr haben, sodass eine Nebenabfrage neben einer Generierung laufen kann. |
| **GPU lock** | Nur wenn der Administrator [GPUs](administration/gpus.md) eingerichtet hat: die Sperre der GPU, auf der dieses Modell läuft, wenn die Karte mit anderen Modellen oder mit Bild- und Sprachservern geteilt wird. Jede Anfrage wartet dann, bis sie auf der GPU an der Reihe ist (mitgezählt bei den Anfragen davor), und wenn die GPU etwas anderes geladen hat, wird sie zuerst freigeräumt und dieses Modell mit den Schritten der Sperre geladen. Leer: keine Sperre. |
| **Multimodal (accepts images)** | Das Modell versteht Bilder, daher werden die [Bilder der Lorebook-Einträge](lorebooks/lorebooks.md#editing-in-full-screen), die ein Zug verwendet, zusammen mit ihrem Text gesendet. Standardmäßig aus: Schalten Sie es nur für ein Modell ein, das Bilder annimmt; ein Modell ohne Bildverständnis lehnt die Anfrage ab, und der Zug schlägt fehl. Die Bilder von Einträgen im Lore-Block gehen in einer eigenen Nachricht direkt nach dem System-Prompt mit (mit einer kurzen Antwort des Modells), die anderen mit Ihrem Prompt. |
| **Image placement** | (mit *Multimodal*) Wohin die Bilder kommen. *In the system message* (nur OpenAI-kompatibel): Die Bilder des Lore-Blocks kommen direkt in die Systemnachricht, neben den Text der Lore; nur für einen Server und ein Chat-Template, die dort Bilder annehmen – die meisten tun das nicht, und die Anfrage schlägt fehl. *Before the text of the user message*: Jedes Bild steht vor dem Text seiner Nachricht, so wie Gemma 4 es erwartet. *After the text of the user message* (der Standard): danach. Audio und Dateien folgen immer nach dem Text. |
| **Function definitions** | Wo das Modell die Funktionen liest, die es aufrufen kann (in [Agenten](agents.md), Nebenabfragen und Plugins, die Funktionen anbieten). *In the system message* (der Standard): nur als Tools der Anfrage, die das Chat-Template des Modells in den System-Zug einfügt. *Before* / *After the text of the user message*: zusätzlich am Anfang oder Ende der letzten Benutzernachricht ausgeschrieben. Die Tools werden immer auch mitgesendet, der Server braucht sie, um einen Aufruf zu erkennen. |
| **Function call rule**, **Rule placement** | Eine Regel, die jeder Anfrage mit Funktionsangebot hinzugefügt wird, für Modelle, die einen Aufruf als Text in ihre Antwort schreiben, statt ihn auszuführen, oder die aufhören, Funktionen aufzurufen. Zum Beispiel: *Du handelst ausschließlich über Funktionsaufrufe. Schreibe einen Aufruf nie als Text in deine Antwort; um eine Funktion zu verwenden, rufe sie auf.* Die Platzierung legt fest, wohin sie kommt: in die Systemnachricht oder an den Anfang oder das Ende der letzten Benutzernachricht (der Standard); Gemma 4 befolgt sie in der Benutzernachricht deutlich besser. Leer: keine Regel. |
| **Merge subsequent roles** | Bevor eine Anfrage gesendet wird, werden aufeinanderfolgende Nachrichten derselben Rolle (user, user, user) zu einer Nachricht zusammengefügt, getrennt durch eine Leerzeile. Verwenden Sie dies bei einem llama.cpp-Server und einem Modell mit Sliding-Window-Attention (Gemma), wenn ein Plugin einen Block als Benutzernachricht direkt vor Ihrer letzten einfügt (zum Beispiel der Knowledge Tracker oder State Tracker): Der Block wird dann zum Anfang der letzten Benutzernachricht, wo llama.cpp einen Checkpoint des Prompts behält, sodass die Geschichte davor im Cache bleibt und nur das Ende neu gelesen wird. Funktionsaufrufe und ihre Ergebnisse werden nie zusammengefügt, ebenso wenig zwei Nachrichten, die beide Bilder enthalten. |
| **Needs Jailbreak**, **Jailbreak Prompt** | Ein zusätzlicher Prompt für Modelle, die sich weigern, bestimmte Inhalte zu schreiben. Ist das Häkchen gesetzt, wird der Jailbreak-Prompt ganz an den Anfang des Prompts gestellt. |
| **Enable Reasoning**, **Reasoning Effort** | Für Reasoning-Modelle („denkende“ Modelle), siehe [Reasoning-Modelle](#reasoning-models). |

Marginalia hält **Max Response Tokens** des Kontexts für die Antwort frei und füllt den Rest mit dem Prompt: Templates, [Lorebook](lorebooks/index.md)-Einträge und [Zusammenfassungen](books/summaries.md) werden mitgerechnet, und die ältesten Teile der Geschichte, die nicht mehr hineinpassen, werden weggelassen. Bei einem Kontext von 32 000 Tokens und Antworten von bis zu 2 000 Tokens erhält der Prompt 30 000 Tokens.

Entnehmen Sie **Max Context Size** der Dokumentation des Dienstes und setzen Sie den Wert etwas niedriger an: Token-Zählungen sind nicht immer exakt, und eine Anfrage, die das tatsächliche Limit überschreitet, schlägt fehl. Ein [Protokoll](protocols.md) kann beide Limits für manche Bücher senken, aber nicht erhöhen.
<a id="error-messages"></a>

## Fehlermeldungen

Wenn die API eine Anfrage ablehnt, zeigt Marginalia statt eines internen Fehlers an, was zu beheben ist, gefolgt von dem, was die API selbst gemeldet hat:

![Ein Fehler des Providers, wie er dem Benutzer angezeigt wird](../images/error-dialog.png)

| Meldung | Ursache |
|---|---|
| *The provider rejected the API key.* | Falscher, abgelaufener oder fehlender **Api Key**. |
| *The API key is not allowed to use this model or endpoint.* | Der Schlüssel ist gültig, hat aber keinen Zugriff auf das Modell. |
| *The provider does not know the configured model.* | Falsches **Model**; mit **Refresh** siehst du die Namen, die die API kennt. |
| *Nothing was found at the configured URL.* | Falsche **OpenAI URL**; sie endet meist auf `/v1`. |
| *The prompt does not fit into the context of the model.* | **Max Context Size** ist höher als das, was das Modell tatsächlich annimmt. Setze den Wert herab. |
| *The provider is limiting requests.* | Ratenbegrenzung oder aufgebrauchtes Kontingent, auch nach den erneuten Versuchen. |
| *The provider failed to process the request.* | Der Dienst hat ein Problem (5xx), auch nach den erneuten Versuchen. |
| *The provider did not answer in time.* | Erhöhe **Timeout (seconds)** oder prüfe den Server. |
| *Cannot connect to the provider.* | Der Server läuft nicht oder ist von Marginalia aus nicht erreichbar, oder die URL enthält einen Tippfehler. |
| *The provider rejected the request.* | Eine andere Ablehnung, oft wegen eines nicht unterstützten Feldes in **Additional Parameters** oder wegen Reasoning, das das Modell nicht unterstützt. |

<a id="warning-before-sending"></a>

## Warnung vor dem Senden

Marginalia füllt den Kontext nur bis zu **Max Context Size** minus **Max Response Tokens**. Ist der fertige Prompt trotzdem größer (zum Beispiel, weil eine Erweiterung Text hinzugefügt hat oder die Tokenzählung falsch lag), zeigt eine Warnung die geschätzten Größen an, bevor die Anfrage gesendet wird. Die Anfrage wird dennoch gesendet; die API lehnt sie möglicherweise ab oder kürzt den Prompt.

![Die Warnung vor einem Prompt, der möglicherweise nicht passt](../images/context-warning.png)

<a id="reasoning-models"></a>

## Reasoning-Modelle

Reasoning-Modelle denken nach, bevor sie antworten. Ist **Enable Reasoning** angehakt, sendet Marginalia den gewählten **Reasoning Effort** (*None*, *Low*, *Medium* oder *High*) als `reasoning_effort` an die API. Mehr Aufwand bedeutet meist besser durchdachten Text, aber langsamere und teurere Antworten. Nicht jede API unterstützt den Parameter; wenn Anfragen mit aktiviertem Reasoning fehlschlagen, schalte es aus.

Wenn das Modell sein Reasoning zurückgibt (je nach Server als `reasoning_content` oder `reasoning`), wird es über dem generierten Teil unter **View Reasoning** angezeigt. Das Reasoning gehört nicht zur Geschichte und wird nicht an das Modell zurückgesendet, es sei denn, du stellst **Send the thinking back** ein (siehe unten).

<a id="send-the-thinking-back"></a>

### Das Denken zurücksenden

**Send the thinking back** (in den *Per Type Settings* eines OpenAI-kompatiblen Providers) legt fest, ob das Denken des Modells in der nächsten Anfrage an das Modell zurückgeht, und zwar als `reasoning_content` seiner früheren Nachricht:

| Wert | |
|---|---|
| **None** (Standard) | Nie. Richtig für die meisten Modelle und Server und für APIs, die ein unbekanntes Feld ablehnen. |
| **Between tool calls** | Nur solange die Tool-Aufrufe einer Antwort andauern: Das Modell, das ein Tool aufgerufen hat, bekommt sein eigenes Denken zusammen mit dem Ergebnis zurück. Eine neue Nachricht von dir beginnt ohne das alte Denken. Das verlangt Google für Gemma 4 (*thoughts must not be removed between the function calls*, zwischen den Gesprächszügen aber entfernt). |
| **Always** | Auch mit den früheren Antworten, die ein Denken enthalten, sofern der Chat es aufbewahrt (der Plot-Assistent der Arc Outline tut das). Ein Server, dessen Template altes Denken von selbst verwirft, wie das von Gemma 4, ignoriert es. |

Die Einstellung gilt für die Tool-Schleife (den Plot-Assistenten und die Generatoren, die Tools verwenden) und für Agenten: Ein Agent bekommt das Denken seiner früheren Runden zurück, solange die Tool-Aufrufe eines Zuges andauern (das Denken wird bei der Nachricht in der Konsole aufbewahrt, nicht in der gespeicherten Nachricht). Der Server muss das Feld annehmen: llama.cpp tut das (es liest `reasoning_content`, nicht `reasoning`), auch hinter LiteLLM; ein Provider, der unbekannte Nachrichtenfelder ablehnt, schlägt fehl, dann lass die Einstellung auf *None*.

![Reasoning eines generierten Teils](../images/reasoning-view.png)

Das Reasoning zählt zur Antwort: Gib Reasoning-Modellen ein größeres **Max Response Tokens**, sonst wird der Text nach langem Reasoning möglicherweise abgeschnitten.

<a id="token-counting"></a>

## Tokenzählung

Marginalia zählt Tokens, um zu entscheiden, wie viel von der Geschichte in den Prompt passt. Es fragt den Provider, wenn es kann, und probiert diese Methoden der Reihe nach:

1. den OpenAI-Endpunkt zur Tokenzählung (`/v1/responses/input_tokens`),
2. den Endpunkt `/tokenize` von llama.cpp,
3. den Endpunkt `/tokenize` von LiteLLM,
4. den Endpunkt `/v1/messages/count_tokens` von LiteLLM (für Anthropic-Modelle),
5. eine lokale Schätzung mit dem OpenAI-Tokenizer.

Die erste Methode, die funktioniert, wird von da an verwendet. Die lokale Schätzung liegt bei den meisten Modellen nah dran, ist aber nicht exakt. Das ist ein weiterer Grund, **Max Context Size** etwas unter dem tatsächlichen Limit zu halten. Provider vom Typ *Extension* zählen so, wie ihre Erweiterung es vorgibt; die für [Google Gemini](extensions/google-genai.md) und [Anthropic Claude](extensions/anthropic.md) lassen den Provider zählen.

## Prompt-Cache

Jede Anfrage, die Marginalia für eine Art von Arbeit stellt (ein neuer Teil, eine Anmerkung, eine Neufassung, eine Zusammenfassung ...), trägt den Header `X-Session-ID`, einen Hash, der für denselben Benutzer und dieselbe Art gleich ist. Ein Server oder Proxy, der einen Prompt-Cache führt, kann damit den Cache der vorherigen Anfrage dieser Art finden. Ein Server, der den Header nicht kennt, ignoriert ihn. Siehe [Prompt-Cache und Sitzungs-ID](prompt-cache.md), mit einem Beispiel für einen Slot von llama.cpp, der auf der Festplatte gehalten wird.

<a id="shared-providers"></a>

## Gemeinsam genutzte Provider

Auf einer Installation mit mehreren Benutzern kann ein Administrator einen Provider **freigeben**: Hake im Dialog des Providers **Shared with all users** an (das Kontrollkästchen gibt es nur für Administratoren). Jeder Benutzer findet ihn dann in der Liste **Model** seiner Bücher und in seinem Tab **Inference Providers**, mit *Shared* **Yes** markiert. Die Benutzer können ihn verwenden, aber sie können ihn weder öffnen noch seine Adresse oder seinen API-Schlüssel sehen, ihn ändern oder löschen; das kann nur sein Eigentümer. Bücher, Backups und Wiederherstellungen, die auf einen gemeinsam genutzten Provider verweisen, funktionieren weiterhin für alle, die ihn sehen können.

![Ein gemeinsam genutzter Provider im Tab Inference Providers eines normalen Benutzers](../images/provider-shared-user.png)

Wenn ein Provider freigegeben wird, können die anderen Benutzer das Kontingent des Eigentümers bei dem Dienst verbrauchen. Wie du Benutzer daran hinderst, eigene Provider hinzuzufügen, sodass sie nur die freigegebenen nutzen können, steht unter [Benutzer und Provider](administration/users.md#users-and-providers).
<a id="limits-of-shared-providers"></a>

## Limits für geteilte Anbieter

Ein Administrator kann begrenzen, was jeder Benutzer mit einem geteilten Anbieter tun darf. Im Tab **Inference Providers** hat der Administrator, dem ein geteilter Anbieter gehört, in dessen Zeile die Schaltfläche **Limits** (eine Person mit einem Schloss). Sie öffnet eine Tabelle mit den festgelegten Limits. **Add limit** legt ein neues an: Wählen Sie den Benutzer und eine Art von Limit.

![Die Limits eines geteilten Anbieters](../images/provider-limits.png)

| Art des Limits | Bedeutung |
|---|---|
| Unlimited | Kein Limit (dasselbe, wie keines zu haben). |
| Token limit | Der Benutzer kann pro Zeitraum bis zur angegebenen Anzahl von Tokens verbrauchen. |
| Not available | Der Benutzer kann den Anbieter nicht verwenden; alles, was eine Anfrage an ihn senden würde, schlägt fehl. |

Ein **Token limit** hat einen **reset** (täglich, wöchentlich ab Montag oder monatlich; Kalenderzeiträume in der Zeitzone des Servers) und drei Limits, die jeweils leer bleiben können, wenn es keine Begrenzung geben soll: die **gesendeten** Tokens (**sent**), die **erzeugten** Tokens (**generated**) und beide zusammen (**in total**). Was zuerst erreicht wird, stoppt den Benutzer bis zum nächsten Zurücksetzen. Sind alle drei gesetzt, darf die Summe aus dem Limit für gesendete und dem für erzeugte Tokens nicht unter dem Gesamtlimit liegen (das Gesamtlimit könnte dann nie erreicht werden), sonst lässt sich der Dialog nicht speichern. Ein Gesamtlimit von 100,000 mit 100,000 gesendeten und 20,000 erzeugten Tokens ist zum Beispiel in Ordnung, ein Gesamtlimit von 100,000 mit 20,000 gesendeten und 10,000 erzeugten dagegen nicht.

![Ein Limit hinzufügen](../images/provider-limit-edit.png)

Nichts wird zeitgesteuert zurückgesetzt: Der Verbrauch beginnt wieder bei null, wenn der Benutzer den Anbieter in einem neuen Zeitraum zum ersten Mal verwendet (oder sich seine Limits ansieht). Die Größe einer Anfrage ist schon vor dem Senden bekannt. Deshalb wird eine Anfrage abgelehnt, deren Prompt den Benutzer über das Limit **sent** oder **in total** bringen würde (der Prompt wird mit der eigenen Schätzung von Marginalia gemessen, die etwas von der Zählung des Dienstes abweichen kann). Die **erzeugten** Tokens sind nicht im Voraus bekannt: Sie werden gezählt, wenn die Anfrage endet. Der Benutzer wird also erst gestoppt, sobald das Limit erreicht ist, und die letzte Antwort kann darüber hinausgehen. Benutzer ohne Limit in der Tabelle sind nicht begrenzt.

Damit die erzeugten Tokens das Limit nicht überschreiten, aktivieren Sie **Hard limit** (nur zusammen mit einem Limit für die erzeugten Tokens verfügbar). Eine Anfrage reserviert Platz für die größte Antwort, die sie zulässt (die **Max Response Size** des Anbieters oder die niedrigere des Protokolls), und bei einem harten Limit wird sie abgelehnt, wenn diese Reserve nicht in den Rest des Limits für erzeugte Tokens passt. Ein hartes Limit, das niedriger ist als die Antwortgröße des Anbieters, lehnt also jede Anfrage ab; die Tabelle und die Info des Benutzers zeigen neben einem solchen Limit *hard* an. Das harte Limit erfasst nur die erzeugten Tokens, das Limit **in total** kann weiterhin durch die letzte Antwort überschritten werden.

Jeder Benutzer sieht die geteilten Anbieter in seinem Tab als schreibgeschützte Zeilen. Die Schaltfläche **info** (der Kreis mit einem *i*) eines geteilten Anbieters zeigt das eigene Limit: was in diesem Zeitraum verbraucht wurde, die Limits und wann sie zurückgesetzt werden. Ist ein Limit erreicht, zeigen der Story-Editor, die Zusammenfassungen und die Erweiterungen eine Fehlermeldung an, statt die Anfrage zu senden.

![Die Limits, die ein Benutzer sieht, mit dem Verbrauch in diesem Zeitraum](../images/provider-limit-info.png)

<a id="usage"></a>

## Verbrauch

Der Tab **Inference Providers** zeigt für jeden Anbieter die **Tokens sent** (der Prompt, „Prefill“) und die **Tokens generated** (die Antwort, einschließlich Reasoning), die Sie mit ihm verbraucht haben, zusammengezählt über alle Ihre Bücher, Zusammenfassungen und Erweiterungen. Ein geteilter Anbieter führt für jeden Benutzer eine eigene Zählung, Sie sehen also nur Ihren Anteil.

Administratoren haben in dem Tab außerdem die Schaltfläche **Usage per user**. Sie öffnet eine Tabelle mit dem, was jeder Benutzer bei jedem Anbieter verbraucht hat (gesendete Tokens, erzeugte Tokens, Anfragen und der Zeitpunkt der letzten Anfrage).

![Verbrauch pro Benutzer](../images/provider-usage.png)

Die Zahlen sind die, die der Dienst meldet. Meldet ein Dienst sie nicht (oder brechen Sie eine Anfrage mittendrin ab), wird mit der lokalen Schätzung gezählt, die unter [Token-Zählung](#token-counting) beschrieben ist; diese Zahlen sind also nur ungefähr. Eine Anfrage, die fehlschlägt, bevor Text angekommen ist, wird nicht gezählt. Sofern ein Administrator Ihnen bei einem geteilten Anbieter kein [Limit](#limits-of-shared-providers) gesetzt hat, dienen die Zählungen nur zur Information.

!!!
Marginalia bittet den Dienst, die Token-Anzahlen zu melden (`stream_options` mit `include_usage`). Um das für einen Anbieter zu ändern, tragen Sie ein eigenes `stream_options` in dessen **Additional Parameters** ein, zum Beispiel `{"stream_options": {"include_usage": false}}`: Es ersetzt das, was Marginalia sendet, und die lokale Schätzung wird verwendet.
!!!

<a id="using-a-provider-in-a-book"></a>

## Einen Anbieter in einem Buch verwenden

Jedes Buch hat sein Modell im Feld **Model** seines Tabs **About**. Um einen Anbieter für alle neuen Bücher zu verwenden, wählen Sie ihn im Tab **Settings** als **Default Model** aus. Ein Wechsel des Anbieters eines Buches wirkt sich ab dem nächsten erzeugten Teil aus; zuvor geschriebene Teile bleiben, wie sie sind.

<a id="troubleshooting"></a>

## Fehlerbehebung

| Problem | Was zu prüfen ist |
|---|---|
| *Failed to download model list* | Die URL endet auf `/v1`, der API-Schlüssel, der Server läuft und ist von Marginalia aus erreichbar. Geben Sie die Modell-ID ein, wenn der Dienst keine Modellliste hat. |
| *The provider did not answer in time.* | Erhöhen Sie **Timeout (seconds)** des Anbieters; Reasoning-Modelle brauchen unter Umständen Minuten. |
| *The provider is limiting requests.* | Warten Sie oder erhöhen Sie **Retries**. |
| *Book is missing model.* | Das Buch hat keinen Anbieter. Wählen Sie einen unter **About → Model** aus. |
| *Contextual limit not sufficient.* | Der Prompt ganz ohne Story passt nicht in den Kontext abzüglich der Antwort-Tokens. Erhöhen Sie **Max Context Size** (oder **Max Context Tokens** des Protokolls), senken Sie **Max Response Tokens** oder kürzen Sie die Vorlagen und Lorebook-Einträge. |
| Der Text bricht mittendrin ab | **Max Response Tokens** (oder **Max Reply Tokens** des Protokolls) ist zu niedrig, besonders bei Reasoning-Modellen. |
| Fehler von der API bei eingeschaltetem Reasoning | Die API unterstützt `reasoning_effort` nicht. Schalten Sie **Enable Reasoning** aus. |
