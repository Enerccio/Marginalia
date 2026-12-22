---
label: Inferenzanbieter
order: 980
icon: server
---

# Inferenzanbieter

Ein Inferenzanbieter ist eine Verbindung zu einem Modell: die API-Adresse, der API-Schlüssel, das Modell und seine Grenzen. Jedes Buch nutzt einen Anbieter. Du kannst beliebig viele haben, zum Beispiel ein großes Cloud-Modell für die Geschichte und ein kleines lokales für Experimente, und ein Buch jederzeit zwischen ihnen wechseln.

Anbieter gehören zu deinem Konto. Andere Nutzer sehen weder sie noch ihre API-Schlüssel. API-Schlüssel werden verschlüsselt gespeichert (siehe [Der Datenordner](administration/index.md#the-data-folder)).

Zum Hinzufügen eines Anbieters brauchst du die Berechtigung **Eigene Modelle anlegen**, die dir ein Administrator erteilt (Administratoren haben sie immer, siehe [Berechtigungen](administration/permissions.md)). Ohne sie kannst du nur die Anbieter verwenden, die Administratoren mit dir [teilen](#shared-providers); die Schaltfläche **Inferenzanbieter hinzufügen** wird nicht angezeigt.

![Der Tab „Inference Providers"](../images/inference-providers-list.png)

<a id="supported-apis"></a>

## Unterstützte APIs

Marginalia funktioniert mit jeder API, die die **OpenAI Chat Completions**-Schnittstelle (`/v1/chat/completions`, mit Streaming) umsetzt. Die meisten Dienste und lokalen Server tun das:

| Dienst | OpenAI-URL |
|---|---|
| OpenAI | `https://api.openai.com/v1` |
| OpenRouter | `https://openrouter.ai/api/v1` |
| LiteLLM-Proxy | `http://localhost:4000/v1` |
| llama.cpp (`llama-server`) | `http://localhost:8080/v1` |
| LM Studio | `http://localhost:1234/v1` |
| Ollama | `http://localhost:11434/v1` |
| vLLM | `http://localhost:8000/v1` |

Die Ports sind die Standardwerte des jeweiligen Servers; verwende die, auf denen dein Server tatsächlich läuft.

!!!warning Port 8080
Die Docker-Version von Marginalia nutzt ebenfalls Port 8080. Wenn du llama.cpp auf demselben Rechner betreibst, starte es auf einem anderen Port (`llama-server --port 8081`).
!!!

!!!
Bei der [Docker-Version](getting-started/docker-server.md) bezeichnet `localhost` den Marginalia-Container. Verwende `http://host.docker.internal:<port>/v1` für einen Modellserver auf demselben Rechner, siehe [Modelle auf demselben Rechner](getting-started/docker-server.md#models-on-the-same-machine).
!!!
<a id="adding-a-provider"></a>

## Einen Anbieter hinzufügen

Öffne den Tab **Inferenzanbieter** und klicke auf **Inferenzanbieter hinzufügen**. Bestehende Anbieter bearbeitest du mit dem Stift-Button und löschst sie mit dem Papierkorb-Button. Mit dem Klon-Button (zwei Blätter) erstellst du eine Kopie eines Anbieters unter einem Namen, den du bestätigst (vorgeschlagen wird der Name des Originals mit *(Copy)*): Die Kopie hat dieselbe Adresse, dasselbe Modell, denselben **API-Schlüssel** (oder die Einstellungen der Erweiterung), dasselbe Reasoning, dieselben Token-Grenzen und Parameter, sodass ein zweites Modell auf demselben Dienst nur einen Namen und einen Klick braucht. Die Kopie wird nicht geteilt und hat keine eigenen Limits oder eine eigene Nutzung. Du kannst nur deine eigenen Anbieter klonen (nicht den geteilten Anbieter eines Administrators, dessen Schlüssel du nicht sehen darfst), und nur dann, wenn du Anbieter erstellen darfst.

Oben im Dialog:

| Feld | |
|---|---|
| **Name** | Dein Name für den Anbieter, der angezeigt wird, wenn du ein Modell für ein Buch auswählst. Nimm das Modell mit auf, z. B. `OpenRouter - Claude Sonnet`. |
| **Typ** | Die Art der API: **OpenAI-kompatibel** oder **Erweiterung** für einen Anbieter, den eine [Erweiterung](extensions/index.md) mitbringt (er wird nur angeboten, solange eine solche Erweiterung geladen ist, z. B. [Google Gemini](extensions/google-genai.md) oder [Anthropic Claude](extensions/anthropic.md)). Der Typ kann nach dem Erstellen des Anbieters nicht mehr geändert werden. |
| **Anbieter** | Nur für den Typ **Erweiterung**: von welcher Erweiterung dieser Anbieter stammt. Ihre eigenen Einstellungen füllen den Tab *Einstellungen je Typ*. |
| **Grenze der Inhaltseinstufung** | Leer (keine Grenze), **Allgemein**, **Für Erwachsene** oder **Explizit**: Lorebooks mit einer höheren Einstufung und ihre Unter-Lorebooks werden nie an dieses Modell gesendet, ebenso wenig die Einträge und die Abschnitte von Einträgen mit einer höheren Einstufung. Siehe [Inhaltseinstufungen](lorebooks/lorebooks.md#content-ratings). Ein Klon behält die Grenze. |

<a id="per-type-settings"></a>

### Einstellungen je Typ

![Einstellungen je Typ mit geladener Modellliste](../images/inference-provider.png)

Der Tab ist höher als der Dialog und lässt sich scrollen. Die unteren Felder:

![Zeitlimit, Wiederholungen, zusätzliche Parameter und Verbindung testen](../images/inference-provider-2.png)

| Feld | |
|---|---|
| **OpenAI-URL (endet auf /v1)** | Die Basisadresse der API, siehe [die Tabelle oben](#supported-apis). Ohne `/chat/completions`. |
| **API-Schlüssel** | Der Schlüssel des Dienstes. Ein lokaler Server prüft ihn meist nicht: Lass das Feld leer, dann sendet Marginalia den Platzhalter `none`. |
| **Modell** | Das Modell, das verwendet werden soll. Klicke auf **Aktualisieren**, um die Modellliste von der API zu laden, oder tippe die Modell-ID selbst ein (z. B. `anthropic/claude-sonnet-4.5` bei OpenRouter). |
| **Zeitlimit (Sekunden)** | Wie lange auf die Antwort der API gewartet wird, und auf weiteren Text, nachdem sie zu schreiben begonnen hat. Der Standardwert ist 300. Reasoning-Modelle brauchen unter Umständen Minuten bis zum ersten Text; eine Anfrage, von der so lange nichts zu hören ist, schlägt mit einer Zeitüberschreitungsmeldung fehl (das Denken eines Modells zählt als Text, ein Modell, das weiterdenkt, wird also nicht abgebrochen). Eine Änderung gilt für die nächste Anfrage, auch für die eines Agenten, der gerade arbeitet. |
| **Wiederholungen** | Wie oft eine Anfrage wiederholt wird, wenn die API mit einem Ratenlimit (429) oder einem Serverfehler (5xx) antwortet oder nicht erreichbar ist. Die Wartezeit zwischen den Versuchen wächst, und ein `Retry-After`-Header der API wird beachtet. Der Standardwert ist 2, mit 0 werden Wiederholungen abgeschaltet. Wiederholt wird nur der Beginn einer Anfrage, bereits eingetroffener Text wird nie doppelt geschrieben. [Annotationen](books/annotations.md), der [Knowledge Tracker](extensions/knowledge-tracker.md) und der [State Tracker](extensions/state-tracker.md) fragen außerdem genauso oft erneut, wenn die Antwort des Modells zwar eingetroffen ist, sich aber nicht lesen lässt (ein defektes JSON). |
| **Tokenizer** | Wie Marginalia die Tokens der Texte für diesen Anbieter zählt. **Automatisch** (der Standard) probiert nacheinander die Tokenizer-Endpunkte des Servers durch (OpenAI, llama.cpp, LiteLLM), verwendet den ersten, der antwortet, und eine lokale Schätzung, wenn keiner antwortet. Wähle einen aus, um nur diesen zu verwenden, oder **LOCAL_TOKKIT** für die lokale Schätzung, die den Server nie aufruft (nützlich, wenn das Zählen den Server dazu bringen würde, ein anderes Modell zu laden). Ein Modell mit einer **GPU-Sperre** wird von selbst mit der lokalen Schätzung gezählt, solange die GPU etwas anderes hält, sodass das Zählen es nie außerhalb seiner Runde auf der GPU lädt. Ein Tokenizer aus einem Plugin wird hier ebenfalls aufgeführt; er erhält die Adresse, das Modell und den Text, nie den API-Schlüssel, und nur, wenn du ihn auswählst. **Tokenizer testen** zählt einen Beispieltext mit dem, was der Anbieter versuchen würde, und zeigt, was jeder geantwortet hat. Wenn du einen Anbieter erstellst, ist ein Plugin-Tokenizer, der zur Adresse passt, vorausgewählt, bis du selbst wählst. |
| **Das Denken zurücksenden** | Ob das Modell in der nächsten Anfrage sein eigenes Denken zurückbekommt, siehe [Das Denken zurücksenden](#send-the-thinking-back). Nur für OpenAI-kompatible Anbieter: Die Anbieter von Anthropic und Google senden von selbst, was ihre APIs brauchen. |
| **Zusätzliche Parameter** | Ein JSON-Objekt mit zusätzlichen Feldern für jede Anfrage an diesen Anbieter, z. B. `{"top_k": 40, "min_p": 0.05}` für einen lokalen Server oder `{"provider": {"order": ["anthropic"]}}` für OpenRouter. Ein hier gesetztes Feld hat Vorrang vor derselben Einstellung aus dem [Protokoll](protocols.md) (z. B. `temperature`) oder der Antwortgrenze (`max_completion_tokens`). Muss ein gültiges JSON-Objekt oder leer sein. |

Wenn du einen bestehenden Anbieter bearbeitest, wird der API-Schlüssel nicht erneut angezeigt. Er bleibt unverändert, außer du klickst auf **API-Schlüssel zurücksetzen** und gibst einen neuen ein.

**Aktualisieren** fragt die API mit der URL und dem Schlüssel aus dem Formular nach ihrer Modellliste (`/v1/models`). Wenn es mit *Failed to download model list* fehlschlägt, prüfe die URL (sie muss auf `/v1` enden), den Schlüssel und ob der Server läuft. Manche Dienste listen keine Modelle auf; tippe dann stattdessen die Modell-ID ein.

**Verbindung testen** prüft die Werte im Formular, ohne zu speichern: Es fragt die API nach ihrer Modellliste und dann nach einer Ein-Token-Antwort des ausgewählten **Modells**, ohne Wiederholungen. Eine Erfolgsmeldung bedeutet, dass URL, Schlüssel und Modell zusammenpassen. Ein Fehler nennt die Ursache (siehe [Fehlermeldungen](#error-messages)). Manche Dienste haben keine Modellliste; der Test braucht dann nur die Ein-Token-Antwort.

<a id="general-settings"></a>

### Allgemeine Einstellungen

![Allgemeine Einstellungen eines Inferenzanbieters](../images/inference-provider-general.png)

| Feld | |
|---|---|
| **Maximale Kontextgröße** | Erforderlich. Wie viele Tokens das Modell insgesamt annimmt, Prompt und Antwort zusammen. |
| **Maximale Antwort-Tokens** | Erforderlich. Die längste Antwort, die das Modell schreiben darf. Wird als `max_completion_tokens` an die API gesendet, und so viel vom Kontext wird für die Antwort freigehalten. Muss kleiner sein als *Maximale Kontextgröße*. |
| **Verbindungen** | Wie viele Anfragen gleichzeitig zu diesem Modell unterwegs sein dürfen: alle, von jedem Benutzer und jeder Art (deine Generierung, eine Nebenanfrage, eine Übersetzung, eine Annotation, [Agenten](agents.md#one-model-several-agents), Plugins). Die anderen warten in der Reihenfolge, in der sie kamen, auf ihren Zug; eine Generierung, die warten muss, zeigt *Waiting for the model: N requests before this one*, und **Stopp** nimmt sie aus der Warteschlange. **1** (der Standard) für einen lokalen Server mit einem Slot (eine GPU); ein Cloud-Modell, das mehrere Anfragen gleichzeitig beantwortet, kann mehr haben, sodass eine Nebenanfrage neben einer Generierung laufen kann. |
| **GPU-Sperre** | Nur wenn der Administrator [GPUs](administration/gpus.md) eingerichtet hat: die Sperre der GPU, auf der dieses Modell läuft, wenn die Karte mit anderen Modellen oder mit Bild- und Sprachservern geteilt wird. Jede Anfrage wartet dann auf ihren Zug auf der GPU (mitgezählt mit den Anfragen davor) und gibt die GPU, wenn sie etwas anderes hält, frei und lädt dieses Modell zuerst mit den Schritten der Sperre. Leer: keine Sperre. |
| **Multimodal (nimmt Bilder an)** | Das Modell versteht Bilder, sodass die [Bilder der Lorebook-Einträge](lorebooks/lorebooks.md#editing-in-full-screen), die ein Zug verwendet, zusammen mit ihrem Text gesendet werden. Standardmäßig aus: Schalte es nur für ein Modell ein, das Bilder annimmt; ein Modell ohne Bildverständnis lehnt die Anfrage ab, und der Zug schlägt fehl. Die Bilder von Einträgen im Lore-Block gehen in einer eigenen Nachricht direkt nach dem System-Prompt (mit einer kurzen Antwort des Modells), die übrigen mit deinem Prompt. |
| **Position der Bilder** | (mit *Multimodal*) Wohin die Bilder gehen. *In der Systemnachricht* (nur OpenAI-kompatibel): Die Bilder des Lore-Blocks gehen in die Systemnachricht selbst, neben den Text der Lore; nur für einen Server und ein Chat-Template, die dort Bilder annehmen, die meisten tun es nicht, und die Anfrage schlägt fehl. *Vor dem Text der Benutzernachricht*: Jedes Bild geht vor den Text seiner Nachricht, wie es Gemma 4 verlangt. *Nach dem Text der Benutzernachricht* (der Standard): dahinter. Audio und Dateien folgen immer dem Text. |
| **Funktionsdefinitionen** | Wo das Modell die Funktionen liest, die es aufrufen kann (in [Agenten](agents.md), Nebenanfragen und Plugins, die Funktionen anbieten). *In der Systemnachricht* (der Standard): nur als Tools der Anfrage, die das Chat-Template des Modells in den System-Turn setzt. *Vor* / *Nach dem Text der Benutzernachricht*: zusätzlich am Anfang oder Ende der letzten Benutzernachricht ausgeschrieben. Die Tools werden immer ebenfalls gesendet, der Server braucht sie, um einen Aufruf zu erkennen. |
| **Regel für Funktionsaufrufe**, **Position der Regel** | Eine Regel, die jeder Anfrage hinzugefügt wird, die Funktionen anbietet, für Modelle, die einen Aufruf als Text in ihre Antwort schreiben, statt ihn auszuführen, oder die aufhören, Aufrufe zu machen. Zum Beispiel: *You act only through function calls. Never write a call as text in your reply; to use a function, call it.* Die Position legt fest, wohin sie kommt: in die Systemnachricht oder an den Anfang oder das Ende der letzten Benutzernachricht (der Standard); Gemma 4 befolgt sie in der Benutzernachricht deutlich besser. Leer: keine Regel. |
| **Aufeinanderfolgende Rollen zusammenführen** | Bevor eine Anfrage gesendet wird, werden aufeinanderfolgende Nachrichten derselben Rolle (user, user, user) zu einer Nachricht verbunden, getrennt durch eine Leerzeile. Verwende es bei einem llama.cpp-Server und einem Modell mit Sliding-Window-Attention (Gemma), wenn ein Plugin direkt vor deiner letzten Nachricht einen Block als Benutzernachricht einfügt (zum Beispiel der Knowledge Tracker oder der State Tracker): Der Block wird dann zum Anfang der letzten Benutzernachricht, wo llama.cpp einen Checkpoint des Prompts hält, sodass die Geschichte davor im Cache bleibt und nur das Ende erneut gelesen wird. Funktionsaufrufe und ihre Ergebnisse werden nie zusammengeführt, ebenso wenig zwei Nachrichten, die beide Bilder haben. |
| **Benötigt Jailbreak**, **Jailbreak-Prompt** | Ein zusätzlicher Prompt für Modelle, die sich weigern, bestimmte Inhalte zu schreiben. Wenn das Häkchen gesetzt ist, wird der Jailbreak-Prompt ganz an den Anfang des Prompts gestellt. |
| **Reasoning aktivieren**, **Reasoning-Aufwand** | Für Reasoning-Modelle („Denk“-Modelle), siehe [Reasoning-Modelle](#reasoning-models). |

Marginalia hält **Maximale Antwort-Tokens** des Kontexts für die Antwort frei und füllt den Rest mit dem Prompt: Templates, Einträge des [Lorebooks](lorebooks/index.md) und [Zusammenfassungen](books/summaries.md) werden mitgezählt, und die ältesten Teile der Geschichte, die nicht hineinpassen, werden weggelassen. Bei einem Kontext von 32 000 Tokens und Antworten von bis zu 2 000 Tokens bekommt der Prompt 30 000 Tokens.

Entnimm die **Maximale Kontextgröße** der Dokumentation des Dienstes und setze sie etwas niedriger an: Token-Zahlen sind nicht immer exakt, und eine Anfrage, die das tatsächliche Limit überschreitet, schlägt fehl. Ein [Protokoll](protocols.md) kann beide Grenzen für manche Bücher senken, aber nicht erhöhen.
<a id="error-messages"></a>

## Fehlermeldungen

Wenn die API eine Anfrage ablehnt, sagt Marginalia, was du korrigieren musst, statt eine interne Fehlermeldung anzuzeigen. Danach folgt, was die API selbst gemeldet hat:

![Ein Fehler des Anbieters, wie er dem Benutzer angezeigt wird](../images/error-dialog.png)

| Meldung | Ursache |
|---|---|
| *The provider rejected the API key.* | Falscher, abgelaufener oder fehlender **API-Schlüssel**. |
| *Der API-Schlüssel darf dieses Modell oder diesen Endpunkt nicht verwenden.* | Der Schlüssel ist gültig, hat aber keinen Zugriff auf das Modell. |
| *The provider does not know the configured model.* | Falsches **Modell**; mit **Aktualisieren** siehst du die Namen, die die API kennt. |
| *Nothing was found at the configured URL.* | Falsche **OpenAI URL**; sie endet meist auf `/v1`. |
| *The prompt does not fit into the context of the model.* | **Maximale Kontextgröße** ist höher, als das Modell tatsächlich akzeptiert. Senke sie. |
| *The provider is limiting requests.* | Rate-Limit oder aufgebrauchtes Kontingent, auch nach den Wiederholungsversuchen. |
| *The provider failed to process the request.* | Der Dienst hat ein Problem (5xx), auch nach den Wiederholungsversuchen. |
| *The provider did not answer in time.* | Erhöhe das **Zeitlimit (Sekunden)** oder prüfe den Server. |
| *Cannot connect to the provider.* | Der Server läuft nicht oder ist von Marginalia aus nicht erreichbar, oder die URL enthält einen Tippfehler. |
| *The provider rejected the request.* | Eine andere Ablehnung, oft ein nicht unterstütztes Feld in den **Zusätzlichen Parametern** oder Reasoning, das das Modell nicht unterstützt. |

<a id="warning-before-sending"></a>

## Warnung vor dem Senden

Marginalia füllt den Kontext nur bis zur **Maximalen Kontextgröße** abzüglich der **Maximalen Antwort-Tokens**. Ist der fertige Prompt dennoch größer (zum Beispiel weil eine Erweiterung Text hinzugefügt hat oder die Token-Zählung danebenlag), zeigt eine Warnung die geschätzten Größen an, bevor die Anfrage gesendet wird. Die Anfrage wird trotzdem gesendet; die API kann sie ablehnen oder den Prompt abschneiden.

![Die Warnung vor einem Prompt, der möglicherweise nicht passt](../images/context-warning.png)

<a id="reasoning-models"></a>

## Reasoning-Modelle

Reasoning-Modelle denken nach, bevor sie antworten. Ist **Reasoning aktivieren** angehakt, sendet Marginalia den gewählten **Reasoning-Aufwand** (*Keiner*, *Niedrig*, *Mittel* oder *Hoch*) als `reasoning_effort` an die API. Mehr Aufwand bedeutet meist besser geplanten Text, aber langsamere und teurere Antworten. Nicht jede API unterstützt den Parameter; wenn Anfragen mit aktiviertem Reasoning fehlschlagen, schalte es aus.

Manche Modelle erwarten andere Werte: Das Chat-Template eines lokalen Modells verlangt vielleicht `xhigh` oder `off` und lehnt `medium` ab. Wähle *Benutzerdefiniert* und gib den Wert unter **Eigener Reasoning-Aufwand** ein; er wird genau so gesendet, wie du ihn schreibst (solange das Feld leer ist, wird nichts gesendet). Die Anbieter der Erweiterungen (Anthropic, Google Gen AI, Grok) verwenden den Text nicht und lassen das Modell mit seiner Voreinstellung denken.

Wenn das Modell sein Reasoning zurückgibt (als `reasoning_content` oder `reasoning`, je nach Server), wird es über dem generierten Abschnitt unter **Reasoning anzeigen** dargestellt. Das Reasoning gehört nicht zur Geschichte und wird nicht an das Modell zurückgesendet, es sei denn, du stellst **Das Denken zurücksenden** ein (siehe unten).

<a id="send-the-thinking-back"></a>

### Das Denken zurücksenden

**Das Denken zurücksenden** (in den *Einstellungen je Typ* eines OpenAI-kompatiblen Anbieters) legt fest, ob das Denken des Modells in der nächsten Anfrage als `reasoning_content` seiner früheren Nachricht an das Modell zurückgeht:

| Wert | |
|---|---|
| **Keines** (Standard) | Nie. Richtig für die meisten Modelle und Server und für APIs, die ein unbekanntes Feld ablehnen. |
| **Zwischen Tool-Aufrufen** | Nur solange die Tool-Aufrufe einer Antwort weiterlaufen: Das Modell, das ein Tool aufgerufen hat, bekommt sein eigenes Denken zusammen mit dem Ergebnis zurück. Eine neue Nachricht von dir beginnt ohne das alte Denken. Das verlangt Google für Gemma 4 (*thoughts must not be removed between the function calls*, aber zwischen den Gesprächsrunden entfernt). |
| **Immer** | Auch bei den früheren Antworten, die Denken enthalten, wo der Chat es aufbewahrt (der Plot-Assistent der Arc Outline tut das). Ein Server, dessen Template altes Denken selbst verwirft, wie der von Gemma 4, ignoriert es. |

Es gilt für die Tool-Schleife (den Plot-Assistenten, die Generatoren, die Tools verwenden) und für Agenten: Ein Agent bekommt das Denken seiner früheren Runden zurück, solange die Tool-Aufrufe eines Zuges weiterlaufen (das Denken wird mit der Nachricht in der Konsole aufbewahrt, nicht in der gespeicherten Nachricht). Der Server muss das Feld annehmen: llama.cpp tut das (es liest `reasoning_content`, nicht `reasoning`), auch hinter LiteLLM; ein Anbieter, der unbekannte Nachrichtenfelder ablehnt, schlägt fehl, dann lass die Einstellung auf *Keines*.

![Reasoning eines generierten Abschnitts](../images/reasoning-view.png)

Reasoning zählt zur Antwort: Gib Reasoning-Modellen eine größere Zahl bei **Maximale Antwort-Tokens**, sonst kann der Text nach langem Reasoning abgeschnitten werden.

<a id="token-counting"></a>

## Token-Zählung

Marginalia zählt Tokens, um zu entscheiden, wie viel von der Geschichte in den Prompt passt. Es fragt nach Möglichkeit den Anbieter und probiert diese Methoden der Reihe nach:

1. den Endpunkt zur Token-Zählung von OpenAI (`/v1/responses/input_tokens`),
2. den Endpunkt `/tokenize` von llama.cpp,
3. den Endpunkt `/tokenize` von LiteLLM,
4. den Endpunkt `/v1/messages/count_tokens` von LiteLLM (für Anthropic-Modelle),
5. eine lokale Schätzung mit dem OpenAI-Tokenizer.

Die erste Methode, die funktioniert, wird von da an verwendet. Die lokale Schätzung liegt bei den meisten Modellen nah dran, ist aber nicht exakt. Das ist ein weiterer Grund, die **Maximale Kontextgröße** etwas unter dem tatsächlichen Limit zu halten. Anbieter vom Typ *Erweiterung* zählen so, wie es ihre Erweiterung vorgibt; die Anbieter [Google Gemini](extensions/google-genai.md) und [Anthropic Claude](extensions/anthropic.md) bitten den Anbieter zu zählen.

## Prompt-Cache

Jede Anfrage, die Marginalia für eine Art von Arbeit stellt (ein neuer Abschnitt, eine Anmerkung, eine Überarbeitung, eine Zusammenfassung ...), trägt den Header `X-Session-ID`, einen Hash, der für denselben Benutzer und dieselbe Art gleich bleibt. Ein Server oder Proxy mit Prompt-Cache kann ihn nutzen, um den Cache der vorherigen Anfrage dieser Art zu finden. Ein Server, der ihn nicht kennt, ignoriert ihn. Siehe [Prompt-Cache und Session-ID](prompt-cache.md), mit einem Beispiel für einen Slot von llama.cpp, der auf der Festplatte gehalten wird.

<a id="shared-providers"></a>

## Geteilte Anbieter

Bei einer Installation mit mehreren Benutzern kann ein Administrator einen Anbieter **teilen**: Hake im Dialog des Anbieters **Mit allen Benutzern geteilt** an (das Kontrollkästchen gibt es nur für Administratoren). Jeder Benutzer findet ihn dann in der **Modell**-Liste seiner Bücher und in seinem Tab **Inferenzanbieter**, mit *Geteilt* **Ja** markiert. Sie können ihn verwenden, aber nicht öffnen, seine Adresse oder seinen API-Schlüssel sehen, ihn ändern oder löschen; das kann nur sein Besitzer. Bücher, Backups und Wiederherstellungen, die sich auf einen geteilten Anbieter beziehen, funktionieren weiter für alle, die ihn sehen können.

![Ein geteilter Anbieter im Tab Inferenzanbieter eines normalen Benutzers](../images/provider-shared-user.png)

Wenn du einen Anbieter teilst, können die anderen Benutzer das Kontingent des Besitzers beim Dienst verbrauchen. Wie du Benutzer daran hinderst, eigene Anbieter hinzuzufügen, sodass sie nur die geteilten verwenden können, steht unter [Benutzer und Anbieter](administration/users.md#users-and-providers).
<a id="limits-of-shared-providers"></a>

## Limits gemeinsam genutzter Anbieter

Ein Administrator kann einschränken, was jeder Benutzer mit einem gemeinsam genutzten Anbieter tun darf. Im Tab **Inferenzanbieter** hat der Administrator, dem ein gemeinsam genutzter Anbieter gehört, in dessen Zeile eine Schaltfläche **Limits** (ein Benutzer mit einem Schloss). Sie öffnet eine Tabelle mit den festgelegten Limits. Mit **Limit hinzufügen** legst du ein neues an: Wähle den Benutzer und einen Limit-Typ.

![Die Limits eines gemeinsam genutzten Anbieters](../images/provider-limits.png)

| Limit-Typ | Bedeutung |
|---|---|
| Unlimited | Kein Limit (dasselbe, als hätte der Benutzer keines). |
| Token limit | Der Benutzer kann pro Zeitraum bis zur angegebenen Anzahl an Tokens nutzen. |
| Not available | Der Benutzer kann den Anbieter nicht nutzen; alles, was eine Anfrage an ihn senden würde, schlägt fehl. |

Ein **Token-Limit** hat einen **Reset** (täglich, wöchentlich ab Montag oder monatlich; Kalenderzeiträume in der Zeitzone des Servers) und drei Limits, die jeweils leer bleiben können, wenn es keine Begrenzung geben soll: die **gesendeten** Tokens, die **generierten** Tokens und beide zusammen (**insgesamt**). Welches Limit zuerst erreicht wird, stoppt den Benutzer bis zum nächsten Reset. Sind alle drei gesetzt, darf die Summe aus dem Limit für gesendete und dem Limit für generierte Tokens nicht unter dem Gesamtlimit liegen (das Gesamtlimit könnte sonst nie erreicht werden); andernfalls verweigert der Dialog das Speichern. Ein Gesamtlimit von 100.000 mit 100.000 gesendeten und 20.000 generierten Tokens ist zum Beispiel in Ordnung, ein Gesamtlimit von 100.000 mit 20.000 gesendeten und 10.000 generierten Tokens dagegen nicht.

![Ein Limit hinzufügen](../images/provider-limit-edit.png)

Nichts wird per Zeitgeber zurückgesetzt: Die verbrauchten Tokens beginnen bei null, wenn der Benutzer den Anbieter (oder seine Limits) in einem neuen Zeitraum zum ersten Mal verwendet. Die Größe einer Anfrage ist bekannt, bevor sie gesendet wird. Eine Anfrage, deren Prompt den Benutzer über das Limit für **gesendete** oder **insgesamt** bringen würde, wird daher abgelehnt (der Prompt wird mit der eigenen Schätzung von Marginalia gemessen, die ein wenig von der Zählung des Dienstes abweichen kann). Die **generierten** Tokens sind vorher nicht bekannt: Sie werden gezählt, wenn die Anfrage endet. Der Benutzer wird also erst gestoppt, wenn das Limit erreicht ist, und die letzte Antwort kann darüber hinausgehen. Benutzer ohne Eintrag in der Tabelle sind nicht begrenzt.

Damit die generierten Tokens nicht überschritten werden, aktiviere **Hard limit** (nur mit einem Limit für generierte Tokens verfügbar). Eine Anfrage reserviert Platz für die größte Antwort, die sie zulässt (die **Max Response Size** des Anbieters oder die niedrigere des Protokolls). Mit einem harten Limit wird sie abgelehnt, wenn diese Reserve nicht in den Rest des Limits für generierte Tokens passt. Ein hartes Limit, das niedriger ist als die Antwortgröße des Anbieters, lehnt also jede Anfrage ab; die Tabelle und die Info des Benutzers zeigen *hart* neben einem solchen Limit. Das harte Limit gilt nur für die generierten Tokens, das Limit **insgesamt** kann von der letzten Antwort weiterhin überschritten werden.

Jeder Benutzer sieht die gemeinsam genutzten Anbieter in seinem Tab als schreibgeschützte Zeilen. Die Schaltfläche **info** (der Kreis mit einem *i*) eines gemeinsam genutzten Anbieters zeigt das eigene Limit: was im aktuellen Zeitraum verbraucht wurde, die Limits und wann sie zurückgesetzt werden. Wird ein Limit erreicht, zeigen der Story-Editor, die Zusammenfassungen und die Erweiterungen einen Fehler an, statt die Anfrage zu senden.

![Die Limits, die ein Benutzer sieht, mit dem Verbrauch im aktuellen Zeitraum](../images/provider-limit-info.png)

<a id="usage"></a>

## Nutzung

Der Tab **Inferenzanbieter** zeigt pro Anbieter die **Gesendete Tokens** (den Prompt, „Prefill“) und **Generierte Tokens** (die Antwort, Reasoning eingeschlossen), die du damit verbraucht hast, summiert über alle deine Bücher, Zusammenfassungen und Erweiterungen. Ein gemeinsam genutzter Anbieter hat für jeden Benutzer eine eigene Zählung, du siehst also nur deinen Anteil.

Administratoren erhalten im Tab außerdem eine Schaltfläche **Nutzung je Benutzer**, die eine Tabelle öffnet mit dem, was jeder Benutzer von jedem Anbieter verbraucht hat (gesendete Tokens, generierte Tokens, Anfragen und der Zeitpunkt der letzten).

![Nutzung je Benutzer](../images/provider-usage.png)

Die Zahlen sind das, was der Dienst meldet. Meldet ein Dienst sie nicht (oder brichst du eine Anfrage mittendrin ab), wird mit der lokalen Schätzung gezählt, die unter [Token-Zählung](#token-counting) beschrieben ist; diese Zahlen sind dann ungefähr. Eine Anfrage, die fehlschlägt, bevor Text eingetroffen ist, wird nicht gezählt. Solange kein Administrator ein [Limit](#limits-of-shared-providers) für dich bei einem gemeinsam genutzten Anbieter gesetzt hat, dienen die Zahlen nur zur Information.

!!!
Marginalia bittet den Dienst, die Token-Zahlen zu melden (`stream_options` mit `include_usage`). Um das für einen Anbieter zu ändern, trage in dessen **Zusätzliche Parameter** dein eigenes `stream_options` ein, zum Beispiel `{"stream_options": {"include_usage": false}}`: Es ersetzt, was Marginalia sendet, und die lokale Schätzung wird verwendet.
!!!

<a id="using-a-provider-in-a-book"></a>

## Einen Anbieter in einem Buch verwenden

Jedes Buch hat sein Modell im Feld **Modell** seines Tabs **Info / Über**. Um einen Anbieter für alle neuen Bücher zu verwenden, wähle ihn im Tab **Einstellungen** als **Standardmodell** aus. Wenn du den Anbieter eines Buches wechselst, gilt das ab dem nächsten generierten Abschnitt; zuvor geschriebene Abschnitte bleiben, wie sie sind.

<a id="troubleshooting"></a>

## Fehlerbehebung

| Problem | Was du prüfen solltest |
|---|---|
| *Failed to download model list* | Die URL endet mit `/v1`, der API-Schlüssel, ob der Server läuft und von Marginalia aus erreichbar ist. Gib die Modell-ID von Hand ein, wenn der Dienst keine Modellliste hat. |
| *The provider did not answer in time.* | Erhöhe das **Zeitlimit (Sekunden)** des Anbieters; Reasoning-Modelle brauchen unter Umständen Minuten. |
| *The provider is limiting requests.* | Warte oder erhöhe die **Wiederholungen**. |
| *Dem Buch fehlt ein Modell.* | Das Buch hat keinen Anbieter. Wähle einen unter **Info / Über → Modell**. |
| *Das Kontextlimit reicht nicht aus.* | Der Prompt ohne jede Geschichte passt nicht in den Kontext abzüglich der Antwort-Tokens. Erhöhe die **Maximale Kontextgröße** (oder die **Maximale Kontext-Tokens** des Protokolls), verringere die **Maximale Antwort-Tokens** oder kürze die Vorlagen und Lorebook-Einträge. |
| Text bricht mitten drin ab | Die **Maximale Antwort-Tokens** (oder die **Maximale Antwort-Tokens** des Protokolls) sind zu niedrig, besonders bei Reasoning-Modellen. |
| Fehler der API bei aktiviertem Reasoning | Die API unterstützt `reasoning_effort` nicht. Deaktiviere **Reasoning aktivieren**. |
