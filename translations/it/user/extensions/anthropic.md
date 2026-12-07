---
label: Anthropic Claude
order: 25
---

# Anthropic Claude

Aggiunge i modelli Claude di Anthropic come [provider di inferenza](../inference-providers.md), tramite l'API di Anthropic anziché una
compatibile con OpenAI.

Claude è raggiungibile anche attraverso aggregatori come OpenRouter con il normale provider *OpenAI Compatible*. Questa estensione
dialoga direttamente con l'API di Claude (l'SDK di Anthropic), e offre ciò che un endpoint compatibile non dà: i **riassunti
del ragionamento del modello** mostrati come reasoning, l'effort dei modelli Claude 4.6 e successivi e il conteggio esatto dei token che Anthropic
calcola e comunica.

!!!warning Il testo della tua storia viene inviato ad Anthropic
Ogni richiesta di un'AI che usa questo provider (il prompt con la storia, le voci del lorebook e i riassunti, le
risposte del modello, i file e le immagini inviati da un agente o da un comando) viene inviata ai server di Anthropic
(`api.anthropic.com`, oppure al proxy che hai impostato). Cosa ne succede lì è stabilito dalle condizioni e dall'informativa sulla privacy di Anthropic per l'API
(conservazione, misure di sicurezza che possono rifiutare una richiesta). Gli altri provider inviano al server che hai scelto, che può anche essere il tuo.
Non usare questo provider per testi che non ti è consentito inviare ad Anthropic. Su un server condiviso con altri utenti, un amministratore che
condivide un'AI di questo provider fa inviare ad Anthropic il testo delle storie di tutti coloro che la usano.
!!!

<a id="installing"></a>

## Installazione

Carica l'estensione in *Admin → Extensions*, come descritto in [Gestire le estensioni](../administration/extensions.md).
Il file JAR è grande (circa 36 MB): contiene l'SDK di Anthropic e le librerie che servono solo all'SDK. Nient'altro in
Marginalia le usa.

Una volta caricata, l'elenco **Type** della finestra di dialogo del provider di inferenza ha una nuova voce, **Extension**, e l'elenco **Provider**
in cima alla scheda *Per Type Settings* propone **Anthropic Claude** (viene scelto automaticamente finché è l'unico).
Se non è caricata nessuna estensione che fornisce AI, la voce **Extension** non viene proposta.

<a id="adding-a-claude-provider"></a>

## Aggiungere un provider Claude

1. Procurati una chiave API nella [Claude Console](https://platform.claude.com).
2. Nella scheda **Inference Providers** fai clic su **Add Inference Provider**, inserisci un **Name**, scegli il tipo **Extension** e
   il provider **Anthropic Claude**.
3. Compila le *General Settings* (dimensione del contesto, dimensione della risposta, [reasoning](#reasoning)) e le impostazioni del
   provider nella scheda *Per Type Settings*, poi fai clic su **Test Connection**.

| Campo | |
|---|---|
| **Api Key** | La chiave della Claude Console. Viene salvata cifrata e non viene più mostrata; quando modifichi il provider, fai clic su **Reset** per inserirne un'altra. |
| **Model** | Il modello da usare, per esempio `claude-opus-5-5` o `claude-sonnet-5-5`. **Refresh** elenca i modelli utilizzabili con la tua chiave; puoi anche digitare un nome che non è nell'elenco. |
| **URL** | Facoltativo. Se è vuoto si usa l'API di Anthropic (`api.anthropic.com`); impostalo per far passare le richieste attraverso un proxy. |
| **Timeout (seconds)** | Quanto aspettare la risposta di Anthropic e, una volta che ha iniziato a scrivere, l'arrivo di altro testo. Il valore predefinito è 300. |
| **Retries** | Quante volte una richiesta viene ripetuta quando Anthropic risponde con un limite di frequenza (429) o un errore del server (5xx, anche 529 *overloaded*), oppure non è raggiungibile. Il valore predefinito è 2; 0 disattiva i nuovi tentativi. |
| **Prompt caching** | Per quanto tempo Anthropic conserva il prompt che ha letto, in modo che la richiesta successiva che inizia allo stesso modo legga quella parte dalla cache: **5 minutes** (predefinito), **1 hour** oppure **Off**. Vedi [Cache del prompt](#prompt-caching). |

**Test Connection** elenca i modelli e chiede a quello scelto pochi token, usando i valori presenti nella finestra di dialogo (prima che tu
li salvi).

![Le Per Type Settings del provider Anthropic Claude](../../images/plugin-anthropic.png)

![L'elenco Inference Providers con un provider Claude](../../images/plugin-anthropic-list.png)

## Reasoning

Le impostazioni del reasoning sono quelle delle impostazioni generali del provider, come per qualsiasi altro provider:

- Con **Enabled Reasoning** disattivato non viene inviato nulla che riguardi il ragionamento. I modelli che ragionano per impostazione predefinita (a Opus 5.5 non si può
  dire di non farlo) lo fanno comunque, e il loro ragionamento non viene mostrato; gli altri non ragionano.
- Con l'opzione attivata, il modello invia riassunti del suo ragionamento, mostrati come reasoning della parte di storia. Per Claude 4.6
  e successivi, **Reasoning Effort** è l'effort del modello (low, medium, high) con ragionamento adattivo: è il modello a decidere
  quanto ragionare. Per i modelli precedenti (Claude 4.5 e anteriori, tra cui Haiku 4.5) è un budget di 1 024, 8 192 o
  24 576 token di ragionamento. **None** equivale a disattivato; **Custom** assegna ai modelli precedenti 8 192 token e lascia al
  modello la scelta dell'effort in quelli più recenti.

I token di ragionamento contano come token generati e vengono sottratti dalla dimensione della risposta che hai impostato: se il modello la usa tutta per
ragionare, la parte di storia torna vuota e l'errore dice che la dimensione della risposta è stata esaurita. Aumenta **Max Response Tokens**
o riduci l'effort. Claude richiede una dimensione della risposta in ogni richiesta: quando non la impostano né il provider né il protocollo,
si usa 16 000.

<a id="what-works"></a>

## Cosa funziona

Tutto ciò che serve a una storia funziona come con un provider compatibile con OpenAI: lo streaming, l'interruzione di una generazione, i riassunti,
le [estensioni che chiamano il modello](index.md), le funzioni che il modello può chiamare (il
[Generatore di nomi](name-generator.md) ne offre alcune), e le immagini (JPEG, PNG, GIF, WebP), i file PDF e di testo allegati a un
messaggio. I token usati da un utente vengono conteggiati nelle colonne **Tokens sent** e **Tokens generated** in base ai numeri
comunicati da Anthropic (i token letti dalla cache e quelli scritti in essa contano come inviati), e si applicano i
[limiti](../inference-providers.md#limits-of-shared-providers) di un provider condiviso.

I conteggi dei token mostrati nella storia (la dimensione di una parte, il prompt) sono calcolati da Anthropic (la richiesta `count_tokens` del
modello), una sola volta per ogni testo: le risposte vengono memorizzate. Quando non è possibile interpellare Anthropic (nessuna chiave, nessuna rete, un errore),
Marginalia stima da sé il conteggio per un minuto e poi riprova; viene stimato anche un testo salvato o modificato mentre è in corso
un altro salvataggio. Le immagini del lore che accompagnano un prompt vengono contate da Anthropic allo stesso modo.

Due cose differiscono dagli altri provider:

- **Temperature, top p e le penalità del protocollo non vengono inviate.** L'attuale API di Claude le rifiuta; il modello
  campiona con le proprie impostazioni. La dimensione della risposta del protocollo viene invece usata.
- Una conversazione deve iniziare e finire con un messaggio dell'utente, e Claude non continua una risposta. Il prompt di un
  libro rispetta sempre questa regola; una richiesta di un'estensione che non la rispetta viene rifiutata con un errore "bad request".

<a id="prompt-caching"></a>

## Cache del prompt

Ogni nuova parte invia di nuovo l'intero prompt: le istruzioni, le voci del lorebook, i riassunti e la storia fino a quel punto.
Con **Prompt caching** attivato, Anthropic conserva ciò che ha letto, e la richiesta successiva legge invece dalla cache la parte che inizia
allo stesso modo. Leggere dalla cache costa molto meno che leggere il prompt e fa iniziare prima la risposta; scrivere
nella cache costa un po' più di un normale input (di più per **1 hour** che per **5 minutes**). Il tempo riparte a ogni
richiesta che usa la cache, quindi **5 minutes** è adatto a chi scrive a ritmo costante e **1 hour** a chi fa lunghe pause tra una parte e l'altra.

La cache aiuta solo nella misura in cui il nuovo prompt inizia come quello vecchio (vedi
[Perché una cache potrebbe non aiutare](../prompt-cache.md#why-a-cache-may-not-help)): una voce del lorebook che compare o scompare vicino all'inizio
del prompt rende nuovo tutto il resto. Un prompt breve non viene messo in cache affatto (il minimo dipende dal modello). Quanti
token sono arrivati dalla cache fa parte dei dati di utilizzo comunicati da Anthropic. Impostalo su **Off** per un proxy che rifiuta questa impostazione.

<a id="when-the-extension-is-not-loaded"></a>

## Quando l'estensione non è caricata

I provider che hai creato restano nell'elenco quando l'estensione viene scaricata, con il tipo *Extension: anthropic*, e
tornano a funzionare quando l'estensione viene caricata. Finché non è caricata, un libro che usa uno di questi provider non può generare: l'errore
ti dice di caricare l'estensione o di scegliere un altro provider. Il provider si può comunque aprire e se ne possono modificare le impostazioni
generali; le impostazioni di Claude sono mostrate solo quando l'estensione è caricata, e non vengono toccate.

<a id="not-supported"></a>

## Non supportato

- **Amazon Bedrock, Google Vertex AI e Microsoft Foundry.** Sono supportate solo le chiavi API dell'API di Claude.
- Gli strumenti che vengono eseguiti sui server di Anthropic (ricerca web, esecuzione di codice).
