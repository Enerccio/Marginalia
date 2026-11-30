---
label: Google Gemini
order: 14
---

# Google Gemini

Aggiunge i modelli Gemini di Google come [provider di inferenza](../inference-providers.md), tramite l'API di Google anziché una compatibile con OpenAI.

Google offre anche un endpoint compatibile con OpenAI, che funziona con il normale provider *OpenAI Compatible*. Questa estensione comunica direttamente con l'API Gemini (il Google Gen AI SDK), il che offre ciò che l'endpoint compatibile non ha: i **riassunti del ragionamento del modello** mostrati come ragionamento, il livello di ragionamento di Gemini 3 e il budget di ragionamento dei modelli precedenti, i filtri di sicurezza e il conteggio esatto dei token riportato da Google.

!!!warning Il testo della tua storia viene inviato a Google
Ogni richiesta di un'AI che usa questo provider - il prompt con la storia, le voci del lorebook e i riassunti, le risposte del modello, i file e le immagini inviati da un agente o da un comando - viene inviata ai server di Google (`generativelanguage.googleapis.com`, o al proxy che hai impostato). Sono i termini di servizio e l'informativa sulla privacy di Google per l'API Gemini a stabilire cosa succede lì a quei dati (conservazione, eventuale uso per migliorare i modelli; dipende dal piano della tua chiave API). Gli altri provider inviano i dati al server che hai scelto, che può anche essere tuo. Non usare questo provider per testi che non puoi inviare a Google. Su un server condiviso con altri utenti, un amministratore che condivide un'AI di questo provider invia a Google il testo della storia di tutti quelli che la usano.
!!!

<a id="installing"></a>

## Installazione

Carica l'estensione in *Admin → Extensions*, come descritto in [Gestione delle estensioni](../administration/extensions.md).
Il file JAR è grande (circa 14 MB): contiene l'SDK di Google e le librerie che servono solo all'SDK. Nient'altro in Marginalia le usa.

Una volta caricata, l'elenco **Type** della finestra del provider di inferenza ha una nuova voce, **Extension**, e l'elenco **Provider** in cima alla scheda *Per Type Settings* offre **Google Gemini** (viene scelto automaticamente finché è l'unico).
Se non è caricata nessuna estensione che fornisce AI, **Extension** non viene proposta.

<a id="adding-a-gemini-provider"></a>

## Aggiungere un provider Gemini

1. Ottieni una chiave API in [Google AI Studio](https://aistudio.google.com/apikey).
2. Nella scheda **Inference Providers** fai clic su **Add Inference Provider**, inserisci un **Name**, scegli il tipo **Extension** e il provider **Google Gemini**.
3. Compila le *General Settings* (dimensione del contesto, dimensione della risposta, [ragionamento](#reasoning)) e le impostazioni del provider nella scheda *Per Type Settings*, poi fai clic su **Test Connection**.

![Le impostazioni generali di un provider di tipo Extension](../../images/plugin-googlegenai-general.png)

![Le Per Type Settings del provider Google Gemini](../../images/plugin-googlegenai.png)

Il provider compare poi nell'elenco come tutti gli altri, con il nome del provider nella colonna *Type*:

![L'elenco Inference Providers con un provider Google Gemini](../../images/plugin-googlegenai-list.png)

| Campo | |
|---|---|
| **Api Key** | La chiave di Google AI Studio. Viene salvata cifrata e non viene più mostrata; quando modifichi il provider, fai clic su **Reset** per inserirne un'altra. |
| **Model** | Il modello da usare, per esempio `gemini-2.5-flash` o `gemini-3-pro-preview`. **Refresh** elenca i modelli che la tua chiave può usare per scrivere testo; puoi digitare un nome che non è nell'elenco. |
| **URL** | Facoltativo. Se è vuoto usa l'API di Google (`generativelanguage.googleapis.com`); impostalo per far passare le richieste attraverso un proxy. |
| **Timeout (seconds)** | Quanto tempo attendere che Google risponda, e che arrivi altro testo una volta che ha iniziato a scrivere. Il valore predefinito è 300. |
| **Retries** | Quante volte una richiesta viene ripetuta quando Google risponde con un limite di frequenza (429) o un errore del server (5xx), o non è raggiungibile. Il valore predefinito è 2; con 0 i nuovi tentativi sono disattivati. |
| **Turn off the safety filters** | Invia `BLOCK_NONE` per le categorie di sicurezza regolabili (molestie, incitamento all'odio, contenuti sessualmente espliciti, contenuti pericolosi). La narrativa si scontra spesso con i filtri. Google blocca comunque alcuni contenuti, qualunque cosa venga inviata. |

**Test Connection** elenca i modelli e chiede a quello scelto pochi token, usando i valori presenti nella finestra (prima che tu li salvi).

<a id="reasoning"></a>

## Ragionamento

Le impostazioni del ragionamento sono quelle delle impostazioni generali del provider, come per qualsiasi provider:

- Con **Enabled Reasoning** disattivato il modello ragiona come fa per impostazione predefinita e il ragionamento non viene mostrato.
- Con l'opzione attivata, il modello invia i riassunti del suo ragionamento, che vengono mostrati come ragionamento della parte di storia. Il campo **Reasoning Effort** stabilisce quanto ragiona: per i modelli Gemini 3 è il livello di ragionamento (low, medium, high), per i modelli precedenti un budget di 1 024, 8 192 o 24 576 token di ragionamento. **None** equivale a disattivato.

I token di ragionamento contano come token generati e vengono sottratti dalla dimensione della risposta che hai impostato: se il modello la consuma tutta per ragionare, la parte di storia torna vuota e l'errore dice che la dimensione della risposta è stata esaurita. Aumenta **Max Response Tokens** o riduci l'impegno di ragionamento.

<a id="what-works"></a>

## Cosa funziona

Tutto ciò che serve a una storia funziona come con un provider compatibile con OpenAI: lo streaming, l'interruzione di una generazione, i riassunti, le [estensioni che chiamano il modello](index.md), le funzioni che il modello può chiamare (il [Generatore di nomi](name-generator.md) ne offre alcune) e le immagini e i file allegati a un messaggio. I token usati da un utente sono conteggiati nelle colonne **Tokens sent** e **Tokens generated** in base ai numeri riportati da Google, e si applicano i [limiti](../inference-providers.md#limits-of-shared-providers) di un provider condiviso.

I conteggi dei token mostrati nella storia (la dimensione di una parte, il prompt) sono calcolati da Google (la richiesta `countTokens` del modello), una volta per ogni testo: le risposte vengono ricordate. Quando non è possibile interrogare Google (nessuna chiave, nessuna rete, un errore), Marginalia stima il conteggio da sé per un minuto e poi riprova con Google; viene stimato anche un testo salvato o modificato mentre è in corso un altro salvataggio. La stima differisce un po' da quanto Google addebita. Le immagini del lore che accompagnano un prompt sono conteggiate da Google allo stesso modo.

<a id="when-the-extension-is-not-loaded"></a>

## Quando l'estensione non è caricata

I provider che hai creato restano nell'elenco quando l'estensione viene scaricata dalla memoria, con il tipo *Extension: google-genai*, e tornano a funzionare quando l'estensione viene caricata. Finché non è caricata, un libro che usa un provider di questo tipo non può generare: l'errore ti dice di caricare l'estensione o di scegliere un altro provider. Il provider può comunque essere aperto e le sue impostazioni generali modificate; le impostazioni di Gemini sono mostrate solo quando l'estensione è caricata, e non vengono toccate.

<a id="not-supported"></a>

## Non supportato

- **Vertex AI** (Google Cloud con un progetto e credenziali). Sono supportate solo le chiavi API dell'API Gemini.
- La generazione di immagini e gli altri tipi di output di Gemini: viene scritto solo testo.
