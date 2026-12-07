---
label: xAI Grok
order: 26
---

# xAI Grok

Aggiunge i modelli Grok di xAI come [provider di inferenza](../inference-providers.md), attraverso l'API di xAI.

Grok è raggiungibile anche con il normale provider *OpenAI Compatible* e l'URL `https://api.x.ai/v1`. Questa estensione comunica
direttamente con l'API di xAI, il che permette di avere il ragionamento mostrato come tale, i conteggi esatti dei token riportati da xAI (inclusi i token
di ragionamento) e il relativo conteggio, oltre a un elenco dei modelli e a una verifica della connessione pensati per il servizio.

!!!warning Il testo della tua storia viene inviato a xAI
Ogni richiesta di un'IA che usa questo provider - il prompt con la storia, le voci del lorebook e i riassunti, le
risposte del modello, le immagini inviate da un agente o da un comando - viene inviata ai server di xAI (`api.x.ai`, o il proxy che hai impostato).
Sono i termini di servizio e l'informativa sulla privacy di xAI per l'API a stabilire che cosa ne succede lì. Gli altri provider inviano i dati al server che hai scelto,
che può essere il tuo. Non usare questo provider per testi che non ti è consentito inviare a xAI. Su un server condiviso con altri utenti, un
amministratore che condivide un'IA di questo provider invia a xAI il testo delle storie di tutti coloro che la usano.
!!!

<a id="installing"></a>

## Installazione

Carica l'estensione in *Admin → Extensions*, come descritto in [Gestione delle estensioni](../administration/extensions.md). Una volta
caricata, l'elenco **Type** della finestra di dialogo del provider di inferenza contiene la voce **Extension**, e l'elenco **Provider** in cima
alla scheda *Per Type Settings* propone **xAI Grok**.

<a id="adding-a-grok-provider"></a>

## Aggiungere un provider Grok

1. Ottieni una chiave API nella [xAI Console](https://console.x.ai).
2. Nella scheda **Inference Providers** fai clic su **Add Inference Provider**, inserisci un **Name**, scegli il tipo **Extension** e il
   provider **xAI Grok**.
3. Compila le *General Settings* (dimensione del contesto, dimensione della risposta, [ragionamento](#reasoning)) e le impostazioni del provider nella
   scheda *Per Type Settings*, quindi fai clic su **Test Connection**.

![Un provider Grok](../../images/plugin-grok.png)

![Il provider Grok nell'elenco](../../images/plugin-grok-list.png)

| Campo | |
|---|---|
| **Api Key** | La chiave della xAI Console. Viene memorizzata cifrata e non viene più mostrata; quando modifichi il provider, fai clic su **Reset** per inserirne un'altra. |
| **Model** | Il modello da usare, ad esempio `grok-4` o `grok-3-mini`. **Refresh** elenca i modelli che la tua chiave può usare; puoi anche digitare un nome che non è nell'elenco. |
| **URL** | Facoltativo. Se vuoto usa l'API di xAI (`https://api.x.ai/v1`); impostalo per far passare le richieste attraverso un proxy. |
| **Timeout (seconds)** | Quanto tempo attendere che xAI risponda, e che arrivi altro testo una volta che ha iniziato a scrivere. Il valore predefinito è 300. |
| **Retries** | Quante volte viene ripetuta una richiesta quando xAI risponde con un limite di frequenza (429) o un errore del server (5xx), oppure non è raggiungibile. Il valore predefinito è 2, 0 disattiva i nuovi tentativi. |
| **Send the reasoning effort** | *Automatic* invia lo sforzo solo a `grok-3-mini`, *Always* a tutti i modelli, *Never* a nessuno. Uno sforzo *Custom* non viene mai inviato. |

**Test Connection** elenca i modelli e chiede qualche token a quello scelto, con i valori presenti nella finestra di dialogo (prima ancora di salvarli).

<a id="reasoning"></a>

## Ragionamento

Le impostazioni del ragionamento sono quelle delle impostazioni generali del provider, come per qualsiasi provider. Con il ragionamento attivo, il
ragionamento mostrato da un modello arriva come ragionamento della parte della storia. Lo sforzo viene inviato solo ai modelli che lo accettano
(`grok-3-mini`: *low*, oppure *high* per medio e alto); gli altri modelli Grok ragionano come fanno per impostazione predefinita e rifiutano il parametro.

<a id="what-works"></a>

## Che cosa funziona

Lo streaming, l'interruzione, gli schemi JSON, le funzioni che il modello può richiamare, le immagini (JPEG, PNG) e i file di testo come allegati, i limiti
delle IA condivise e il conteggio dell'utilizzo funzionano come con il provider compatibile con OpenAI. L'utilizzo è quello riportato da xAI; i token
di ragionamento contano come token generati. La temperatura, il top p e le penalità del [protocollo](../protocols.md) vengono inviati quando
sono abilitati; alcuni modelli di ragionamento rifiutano le penalità. Non sono supportati: gli strumenti lato server di xAI (ricerca in tempo reale, esecuzione di codice)
e la generazione di immagini o video.
