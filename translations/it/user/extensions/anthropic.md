---
label: Anthropic Claude
order: 25
---

# Anthropic Claude

Aggiunge i modelli Claude di Anthropic come [provider di inferenza](../inference-providers.md), tramite l'API di Anthropic invece che tramite una compatibile con OpenAI.

Claude è raggiungibile anche attraverso aggregatori come OpenRouter, con il normale provider *OpenAI Compatible*. Questa estensione comunica direttamente con l'API di Claude (l'SDK di Anthropic), il che offre cose che un endpoint compatibile non offre: i **riassunti del ragionamento del modello**, mostrati come ragionamento, l'impegno dei modelli Claude 4.6 e successivi, e i conteggi esatti dei token che Anthropic riporta e calcola.

!!!warning Il testo della tua storia viene inviato ad Anthropic
Ogni richiesta di un'IA che usa questo provider (il prompt con la storia, le voci del lorebook e i riassunti, le risposte del modello, i file e le immagini inviati da un agente o da un comando) viene inviata ai server di Anthropic (`api.anthropic.com`, o il proxy che hai impostato). Sono i termini e l'informativa sulla privacy di Anthropic per l'API a decidere che cosa ne succede lì (conservazione, protezioni che possono rifiutare una richiesta). Gli altri provider inviano i dati al server che hai scelto, che può essere il tuo. Non usare questo provider per testi che non puoi inviare ad Anthropic. Su un server condiviso con altri utenti, un amministratore che condivide un'IA di questo provider fa sì che il testo delle storie di chiunque la usi venga inviato ad Anthropic.
!!!

<a id="installing"></a>

## Installazione

Carica l'estensione in *Admin → Extensions*, come descritto in [Gestire le estensioni](../administration/extensions.md).
Il file JAR è grande (circa 36 MB): contiene l'SDK di Anthropic e le librerie che servono solo all'SDK. Nient'altro in Marginalia le usa.

Una volta caricata, l'elenco **Type** della finestra del provider di inferenza ha una nuova voce, **Extension**, e l'elenco **Provider** in cima alla scheda *Per Type Settings* propone **Anthropic Claude** (viene scelto automaticamente finché è l'unico).
Senza un'estensione caricata che fornisca IA, **Extension** non viene proposto.

<a id="adding-a-claude-provider"></a>

## Aggiungere un provider Claude

1. Ottieni una chiave API nella [Claude Console](https://platform.claude.com).
2. Nella scheda **Inference Providers** fai clic su **Add Inference Provider**, inserisci un **Name**, scegli il tipo **Extension** e il provider **Anthropic Claude**.
3. Compila le *General Settings* (dimensione del contesto, dimensione della risposta, [ragionamento](#reasoning)) e le impostazioni del provider nella scheda *Per Type Settings*, poi fai clic su **Test Connection**.

| Campo | |
|---|---|
| **Api Key** | La chiave della Claude Console. Viene memorizzata cifrata e non viene più mostrata; quando modifichi il provider, fai clic su **Reset** per inserirne un'altra. |
| **Model** | Il modello da usare, ad esempio `claude-opus-5-5` o `claude-sonnet-5-5`. **Refresh** elenca i modelli che la tua chiave può usare; puoi digitare un nome che non è nell'elenco. |
| **URL** | Facoltativo. Se è vuoto usa l'API di Anthropic (`api.anthropic.com`); impostalo per inviare le richieste attraverso un proxy. |
| **Timeout (seconds)** | Quanto aspettare che Anthropic risponda e, una volta che ha iniziato a scrivere, che arrivi altro testo. Il valore predefinito è 300. |
| **Retries** | Quante volte una richiesta viene ripetuta quando Anthropic risponde con un limite di frequenza (429) o un errore del server (5xx, anche 529 *overloaded*), oppure non è raggiungibile. Il valore predefinito è 2; 0 disattiva i nuovi tentativi. |

**Test Connection** elenca i modelli e chiede a quello scelto alcuni token, con i valori presenti nella finestra (prima che tu li salvi).

![Le Per Type Settings del provider Anthropic Claude](../../images/plugin-anthropic.png)

![L'elenco Inference Providers con un provider Claude](../../images/plugin-anthropic-list.png)

<a id="reasoning"></a>

## Ragionamento

Le impostazioni di ragionamento sono quelle delle impostazioni generali del provider, come per qualsiasi provider:

- Con **Enabled Reasoning** disattivato non viene inviato nulla riguardo al ragionamento. I modelli che ragionano per impostazione predefinita (a Opus 5.5 non si può chiedere di non farlo) lo fanno, e il loro ragionamento non viene mostrato; gli altri non ragionano.
- Con l'opzione attivata, il modello invia riassunti del proprio ragionamento, che vengono mostrati come ragionamento della parte della storia. Per Claude 4.6 e successivi il **Reasoning Effort** è l'impegno del modello (low, medium, high) con ragionamento adattivo: è il modello a decidere quanto ragionare. Per i modelli precedenti (Claude 4.5 e precedenti, tra cui Haiku 4.5) è un budget di 1 024, 8 192 o 24 576 token di ragionamento. **None** equivale a disattivato.

I token di ragionamento contano come token generati e vengono sottratti dalla dimensione della risposta che hai impostato: se il modello la usa tutta per ragionare, la parte della storia torna vuota e l'errore segnala che la dimensione della risposta è stata esaurita. Aumenta **Max Response Tokens** o riduci l'impegno. Claude richiede una dimensione della risposta in ogni richiesta: quando né il provider né il protocollo ne impostano una, viene usato 16 000.

<a id="what-works"></a>

## Che cosa funziona

Tutto ciò che serve a una storia funziona come con un provider compatibile con OpenAI: lo streaming, l'interruzione di una generazione, i riassunti, le [estensioni che chiamano il modello](index.md), le funzioni che il modello può chiamare (il [generatore di nomi](name-generator.md) ne offre alcune), e le immagini (JPEG, PNG, GIF, WebP), i file PDF e di testo allegati a un messaggio. I token usati da un utente vengono conteggiati nelle colonne **Tokens sent** e **Tokens generated** a partire dai numeri riportati da Anthropic (i token letti dalla cache e scritti in essa contano come inviati), e si applicano i [limiti](../inference-providers.md#limits-of-shared-providers) di un provider condiviso.

I conteggi dei token mostrati nella storia (la dimensione di una parte, il prompt) sono calcolati da Anthropic (la richiesta `count_tokens` del modello), una volta per ogni testo: le risposte vengono ricordate. Quando non è possibile interrogare Anthropic (nessuna chiave, nessuna rete, un errore), Marginalia stima da sé il conteggio per un minuto e poi riprova; anche un testo salvato o modificato mentre è in corso un altro salvataggio viene stimato. Le immagini del lore che accompagnano un prompt sono conteggiate da Anthropic allo stesso modo.

Due cose differiscono dagli altri provider:

- **Temperature, top p e le penalità del protocollo non vengono inviate.** L'attuale API di Claude le rifiuta; il modello campiona con le proprie impostazioni. La dimensione della risposta del protocollo viene usata.
- Una conversazione deve iniziare e finire con un messaggio dell'utente, e Claude non continua una risposta. Il prompt di un libro rispetta sempre questa regola; una richiesta di un'estensione che non la rispetta viene rifiutata con un errore "bad request".

<a id="when-the-extension-is-not-loaded"></a>

## Quando l'estensione non è caricata

I provider che hai creato restano nell'elenco quando l'estensione viene rimossa dalla memoria, con il tipo *Extension: anthropic*, e tornano a funzionare quando l'estensione viene caricata. Finché non è caricata, un libro che usa un provider di questo tipo non può generare: l'errore ti dice di caricare l'estensione o di scegliere un altro provider. Il provider si può comunque aprire e se ne possono modificare le impostazioni generali; le impostazioni di Claude vengono mostrate solo quando l'estensione è caricata, e non vengono toccate.

<a id="not-supported"></a>

## Non supportato

- **Amazon Bedrock, Google Vertex AI e Microsoft Foundry.** Sono supportate solo le chiavi API dell'API di Claude.
- Il prompt caching e gli strumenti eseguiti sui server di Anthropic (ricerca web, esecuzione di codice).
