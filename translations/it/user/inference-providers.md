---
label: Provider di inferenza
order: 980
icon: server
---

# Provider di inferenza

Un provider di inferenza è una connessione a un modello: l'indirizzo dell'API, la chiave API, il modello e i suoi limiti. Ogni libro usa un provider. Puoi averne quanti ne vuoi, per esempio un grande modello in cloud per la storia e uno piccolo in locale per gli esperimenti, e passare un libro dall'uno all'altro in qualsiasi momento.

I provider appartengono al tuo account. Gli altri utenti non vedono né loro né le loro chiavi API. Le chiavi API sono memorizzate cifrate (vedi [La cartella dei dati](administration/index.md#the-data-folder)).

Per aggiungere un provider serve il permesso **Create own models**, che ti assegna un amministratore (gli amministratori ce l'hanno sempre, vedi [Permessi](administration/permissions.md)). Senza questo permesso puoi usare solo i provider che gli amministratori [condividono](#shared-providers) con te; il pulsante **Add Inference Provider** non viene mostrato.

![La scheda Inference Providers](../images/inference-providers-list.png)

<a id="supported-apis"></a>

## API supportate

Marginalia funziona con qualsiasi API che implementi l'interfaccia **OpenAI Chat Completions** (`/v1/chat/completions`, con streaming). La maggior parte dei servizi e dei server locali lo fa:

| Servizio | URL OpenAI |
|---|---|
| OpenAI | `https://api.openai.com/v1` |
| OpenRouter | `https://openrouter.ai/api/v1` |
| Proxy LiteLLM | `http://localhost:4000/v1` |
| llama.cpp (`llama-server`) | `http://localhost:8080/v1` |
| LM Studio | `http://localhost:1234/v1` |
| Ollama | `http://localhost:11434/v1` |
| vLLM | `http://localhost:8000/v1` |

Le porte sono quelle predefinite di ciascun server; usa quelle su cui il tuo server è effettivamente in esecuzione.

!!!warning Porta 8080
Anche la versione Docker di Marginalia usa la porta 8080. Se esegui llama.cpp sulla stessa macchina, avvialo su un'altra porta (`llama-server --port 8081`).
!!!

!!!
Con la [versione Docker](getting-started/docker-server.md), `localhost` indica il container di Marginalia. Usa `http://host.docker.internal:<port>/v1` per un server di modelli sulla stessa macchina, vedi [Modelli sulla stessa macchina](getting-started/docker-server.md#models-on-the-same-machine).
!!!
<a id="adding-a-provider"></a>

## Aggiungere un provider

Apri la scheda **Inference Providers** e fai clic su **Add Inference Provider**. I provider esistenti si modificano con il
pulsante con la penna e si eliminano con quello con il cestino. Il pulsante di clonazione (due fogli) crea una copia di un
provider con un nome che devi confermare (quello dell'originale con *(Copy)*): la copia ha lo stesso indirizzo, modello,
**API key** (o le impostazioni dell'estensione), ragionamento, limiti di token e parametri, perciò per aggiungere un secondo
modello sullo stesso servizio bastano un nome e un clic. La copia non è condivisa e non ha limiti né consumi propri. Puoi
clonare solo i tuoi provider (non quello condiviso da un amministratore, la cui chiave non devi vedere) e solo quando hai il
permesso di creare provider.

Nella parte alta della finestra di dialogo:

| Campo | |
|---|---|
| **Name** | Il nome che dai al provider, mostrato quando scegli un modello per un libro. Includi il modello, per esempio `OpenRouter - Claude Sonnet`. |
| **Type** | Il tipo di API: **OpenAI Compatible**, oppure **Extension** per un provider fornito da un'[estensione](extensions/index.md) (è proposto solo mentre è caricata un'estensione di questo genere, per esempio [Google Gemini](extensions/google-genai.md) o [Anthropic Claude](extensions/anthropic.md)). Il tipo non si può cambiare dopo che il provider è stato creato. |
| **Provider** | Solo per il tipo **Extension**: indica di quale estensione è questo provider. Le sue impostazioni riempiono la scheda *Per Type Settings*. |

### Per Type Settings

![Per Type Settings con l'elenco dei modelli caricato](../images/inference-provider.png)

La scheda è più alta della finestra di dialogo e si può scorrere. I campi in basso:

![Timeout, tentativi, parametri aggiuntivi e Test Connection](../images/inference-provider-2.png)

| Campo | |
|---|---|
| **OpenAI URL (ends with /v1)** | L'indirizzo di base dell'API, vedi [la tabella qui sopra](#supported-apis). Senza `/chat/completions`. |
| **Api Key** | La chiave del servizio. Un server locale di solito non la controlla: lascia il campo vuoto e Marginalia invia il segnaposto `none`. |
| **Model** | Il modello da usare. Fai clic su **Refresh** per caricare l'elenco dei modelli dall'API, oppure scrivi tu l'ID del modello (per esempio `anthropic/claude-sonnet-4.5` su OpenRouter). |
| **Timeout (seconds)** | Quanto aspettare che l'API risponda, e che arrivi altro testo una volta che ha cominciato a scrivere. Il valore predefinito è 300. I modelli con ragionamento possono impiegare minuti prima del primo testo; una richiesta che non riceve nulla per questo tempo fallisce con un messaggio di timeout (il pensiero di un modello conta come testo, quindi un modello che continua a pensare non viene interrotto). Una modifica vale dalla richiesta successiva, anche per un agente che sta lavorando. |
| **Retries** | Quante volte una richiesta viene ripetuta quando l'API risponde con un limite di frequenza (429) o un errore del server (5xx), oppure non è raggiungibile. L'attesa tra un tentativo e l'altro aumenta, e un'intestazione `Retry-After` dell'API viene rispettata. Il valore predefinito è 2, con 0 non si fanno nuovi tentativi. Si ritenta solo l'avvio di una richiesta, il testo già arrivato non viene mai scritto due volte. |
| **Tokenizer** | Come Marginalia conta i token dei testi per questo provider. **Automatic** (predefinito) prova uno dopo l'altro gli endpoint di tokenizzazione del server (OpenAI, llama.cpp, LiteLLM) e usa il primo che risponde, oppure una stima locale se non risponde nessuno. Scegline uno per usare solo quello, oppure **LOCAL_TOKKIT** per la stima locale che non interroga mai il server (utile quando il conteggio costringerebbe il server a caricare un altro modello). Qui è elencato anche un tokenizer fornito da un plugin; riceve l'indirizzo, il modello e il testo, mai la chiave API, e solo quando lo scegli. **Test tokenizer** conta un testo di esempio con ciò che il provider proverebbe e mostra che cosa ha risposto ciascuno. Quando crei un provider, un tokenizer di un plugin adatto all'indirizzo è preselezionato finché non ne scegli uno tu. |
| **Send the thinking back** | Se il modello riceve il proprio pensiero nella richiesta successiva, vedi [Send the thinking back](#send-the-thinking-back). Solo per i provider compatibili con OpenAI: i provider Anthropic e Google inviano da sé ciò che le loro API richiedono. |
| **Additional Parameters** | Un oggetto JSON con campi aggiuntivi per ogni richiesta a questo provider, per esempio `{"top_k": 40, "min_p": 0.05}` per un server locale, oppure `{"provider": {"order": ["anthropic"]}}` per OpenRouter. Un campo impostato qui prevale sulla stessa impostazione del [protocollo](protocols.md) (per esempio `temperature`) o sul limite della risposta (`max_completion_tokens`). Deve essere un oggetto JSON valido oppure restare vuoto. |

Quando modifichi un provider esistente, la chiave API non viene più mostrata. Resta invariata, a meno che tu non faccia clic su
**Reset Api Key** e ne inserisca una nuova.

**Refresh** chiede all'API l'elenco dei suoi modelli (`/v1/models`) con l'URL e la chiave del modulo. Se fallisce con
*Failed to download model list*, controlla l'URL (deve terminare con `/v1`), la chiave e che il server sia in funzione.
Alcuni servizi non elencano i modelli; in questo caso scrivi tu l'ID del modello.

**Test Connection** controlla i valori del modulo senza salvare: chiede all'API l'elenco dei suoi modelli e poi una
risposta di un solo token al **Model** selezionato, senza nuovi tentativi. Un messaggio di successo significa che URL, chiave
e modello funzionano insieme. In caso di errore ne viene indicata la causa (vedi [Messaggi di errore](#error-messages)). Alcuni servizi
non hanno un elenco dei modelli; allora per la prova serve solo la risposta di un token.

### General Settings

![General Settings di un provider di inferenza](../images/inference-provider-general.png)

| Campo | |
|---|---|
| **Max Context Size** | Obbligatorio. Quanti token il modello accetta in totale, prompt e risposta insieme. |
| **Max Response Tokens** | Obbligatorio. La risposta più lunga che il modello può scrivere. Viene inviato all'API come `max_completion_tokens`, e altrettanto contesto viene tenuto libero per la risposta. Deve essere inferiore a *Max Context Size*. |
| **Connections** | Quante richieste possono essere in corso contemporaneamente verso questo modello: tutte, di ogni utente e di ogni genere (la tua generazione, una richiesta secondaria, una traduzione, un'annotazione, gli [agenti](agents.md#one-model-several-agents), i plugin). Le altre aspettano il proprio turno, nell'ordine in cui sono arrivate; una generazione che deve aspettare mostra *Waiting for the model: N requests before this one*, e **Stop** la toglie dalla coda. **1** (predefinito) per un server locale con un solo slot (una sola GPU); un modello in cloud che risponde a più richieste alla volta può averne di più, così una richiesta secondaria può essere eseguita accanto a una generazione. |
| **GPU lock** | Solo quando l'amministratore ha configurato delle [GPU](administration/gpus.md): il blocco della GPU su cui gira questo modello, quando la scheda è condivisa con altri modelli o con server di immagini e voce. Ogni richiesta aspetta allora il proprio turno sulla GPU (conteggiata insieme alle richieste che la precedono) e, quando la GPU contiene qualcos'altro, la libera e carica questo modello seguendo prima i passaggi del blocco. Vuoto: nessun blocco. |
| **Multimodal (accepts images)** | Il modello comprende le immagini, quindi le [immagini delle voci del lorebook](lorebooks/lorebooks.md#editing-in-full-screen) usate in un turno vengono inviate insieme al loro testo. Disattivato per impostazione predefinita: attivalo solo per un modello che accetta immagini, perché un modello senza visione rifiuta la richiesta e il turno fallisce. Le immagini delle voci nel blocco del lore vanno in un messaggio a parte subito dopo il prompt di sistema (con una breve risposta del modello), le altre con il tuo prompt. |
| **Image placement** | (con *Multimodal*) Dove vanno le immagini. *In the system message* (solo con OpenAI compatible): le immagini del blocco del lore vanno nel messaggio di sistema stesso, accanto al testo del lore; solo per un server e un chat template che lì accettano immagini, la maggior parte non lo fa e la richiesta fallisce. *Before the text of the user message*: ogni immagine va prima del testo del suo messaggio, come vuole Gemma 4. *After the text of the user message* (predefinito): dopo il testo. Audio e file seguono sempre il testo. |
| **Function definitions** | Dove il modello legge le funzioni che può chiamare (negli [agenti](agents.md), nelle richieste secondarie e nei plugin che offrono funzioni). *In the system message* (predefinito): solo come strumenti della richiesta, che il chat template del modello inserisce nel turno di sistema. *Before* / *After the text of the user message*: scritte anche per esteso all'inizio o alla fine dell'ultimo messaggio dell'utente. Gli strumenti vengono sempre inviati comunque, perché il server ne ha bisogno per riconoscere una chiamata. |
| **Function call rule**, **Rule placement** | Una regola aggiunta a ogni richiesta che offre funzioni, per i modelli che scrivono una chiamata come testo nella risposta invece di eseguirla, o che smettono di fare chiamate. Per esempio: *Agisci solo tramite chiamate di funzione. Non scrivere mai una chiamata come testo nella tua risposta; per usare una funzione, chiamala.* La posizione indica dove va: nel messaggio di sistema, oppure all'inizio o alla fine dell'ultimo messaggio dell'utente (predefinito); Gemma 4 la segue molto meglio nel messaggio dell'utente. Vuoto: nessuna regola. |
| **Merge subsequent roles** | Prima che una richiesta venga inviata, i messaggi consecutivi con lo stesso ruolo (utente, utente, utente) vengono uniti in un unico messaggio, separati da una riga vuota. Usalo con un server llama.cpp e un modello con attenzione a finestra scorrevole (Gemma) quando un plugin inserisce un blocco come messaggio dell'utente subito prima del tuo ultimo (per esempio Knowledge Tracker o State Tracker): il blocco diventa così l'inizio dell'ultimo messaggio dell'utente, dove llama.cpp conserva un checkpoint del prompt, perciò la storia che lo precede resta in cache e viene riletta solo la parte finale. Le chiamate di funzione e i loro risultati non vengono mai uniti, e nemmeno due messaggi che hanno entrambi delle immagini. |
| **Needs Jailbreak**, **Jailbreak Prompt** | Un prompt aggiuntivo per i modelli che si rifiutano di scrivere certi contenuti. Se la casella è selezionata, il prompt di jailbreak viene messo proprio all'inizio del prompt. |
| **Enable Reasoning**, **Reasoning Effort** | Per i modelli con ragionamento ("thinking"), vedi [Modelli con ragionamento](#reasoning-models). |

Marginalia tiene libera per la risposta una parte del contesto pari a **Max Response Tokens** e riempie il resto con il prompt:
i template, le voci del [lorebook](lorebooks/index.md) e i [riassunti](books/summaries.md) sono compresi nel conteggio, e le parti più
vecchie della storia che non ci stanno vengono lasciate fuori. Con un contesto di 32 000 token e risposte fino a 2 000 token,
al prompt spettano 30 000 token.

Prendi **Max Context Size** dalla documentazione del servizio, e impostalo un po' più basso: i conteggi dei token non sono
sempre esatti, e una richiesta che supera il limite reale fallisce. Un [protocollo](protocols.md) può abbassare entrambi i limiti
per alcuni libri, ma non alzarli.
<a id="error-messages"></a>

## Messaggi di errore

Quando l'API rifiuta una richiesta, Marginalia dice che cosa correggere invece di mostrare un errore interno, seguito da ciò che ha detto
l'API stessa:

![Un errore del provider mostrato all'utente](../images/error-dialog.png)

| Messaggio | Causa |
|---|---|
| *The provider rejected the API key.* | **Api Key** errata, scaduta o mancante. |
| *The API key is not allowed to use this model or endpoint.* | La chiave è valida ma non ha accesso al modello. |
| *The provider does not know the configured model.* | **Model** errato; usa **Refresh** per vedere i nomi che l'API conosce. |
| *Nothing was found at the configured URL.* | **OpenAI URL** errato; di solito termina con `/v1`. |
| *The prompt does not fit into the context of the model.* | **Max Context Size** è più alto di quanto il modello accetti davvero. Abbassalo. |
| *The provider is limiting requests.* | Limite di frequenza o quota esaurita, anche dopo i nuovi tentativi. |
| *The provider failed to process the request.* | Il servizio ha un problema (5xx), anche dopo i nuovi tentativi. |
| *The provider did not answer in time.* | Aumenta **Timeout (seconds)**, oppure controlla il server. |
| *Cannot connect to the provider.* | Il server non è in esecuzione o non è raggiungibile da Marginalia, oppure l'URL contiene un errore di battitura. |
| *The provider rejected the request.* | Un altro tipo di rifiuto, spesso un campo non supportato in **Additional Parameters** o un ragionamento che il modello non supporta. |

<a id="warning-before-sending"></a>

## Avviso prima dell'invio

Marginalia riempie il contesto solo fino a **Max Context Size** meno **Max Response Tokens**. Se il prompt finito è
comunque più grande (per esempio perché un'estensione ha aggiunto del testo, o il conteggio dei token era sbagliato), un avviso mostra le
dimensioni stimate prima che la richiesta venga inviata. La richiesta viene inviata lo stesso; l'API può rifiutarla o tagliare il prompt.

![L'avviso su un prompt che potrebbe non starci](../images/context-warning.png)

<a id="reasoning-models"></a>

## Modelli con ragionamento

I modelli con ragionamento pensano prima di rispondere. Con **Enable Reasoning** selezionato, Marginalia invia all'API il
**Reasoning Effort** scelto (*None*, *Low*, *Medium* o *High*) come `reasoning_effort`. Un impegno maggiore di solito significa
un testo pianificato meglio, ma risposte più lente e costose. Non tutte le API supportano il parametro; se le richieste
falliscono con il ragionamento attivato, disattivalo.

Quando il modello restituisce il proprio ragionamento (come `reasoning_content` o `reasoning`, a seconda del server), questo viene mostrato
sopra la parte generata sotto **View Reasoning**. Il ragionamento non fa parte della storia e non viene rimandato al
modello, a meno che tu non imposti **Send the thinking back** (qui sotto).

<a id="send-the-thinking-back"></a>

### Rimandare indietro il ragionamento

**Send the thinking back** (in *Per Type Settings* di un provider compatibile con OpenAI) stabilisce se il ragionamento del modello gli viene rimandato, come `reasoning_content` del suo
messaggio precedente, nella richiesta successiva:

| Valore | |
|---|---|
| **None** (predefinito) | Mai. È la scelta giusta per la maggior parte dei modelli e dei server, e per le API che rifiutano un campo sconosciuto. |
| **Between tool calls** | Solo finché proseguono le chiamate agli strumenti di una stessa risposta: il modello che ha chiamato uno strumento riceve indietro il proprio ragionamento insieme al risultato. Un tuo nuovo messaggio riparte senza il vecchio ragionamento. È ciò che Google chiede per Gemma 4 (*i pensieri non devono essere rimossi tra le chiamate di funzione*, ma vanno rimossi tra un turno e l'altro). |
| **Always** | Anche con le risposte precedenti che hanno un ragionamento, dove la chat lo conserva (la procedura guidata per la trama dell'Arc Outline lo fa). Un server il cui template scarta da sé il vecchio ragionamento, come quello di Gemma 4, lo ignora. |

Si applica al ciclo degli strumenti (la procedura guidata per la trama, i generatori che usano strumenti) e agli agenti: un agente riceve indietro il ragionamento dei
suoi giri precedenti finché proseguono le chiamate agli strumenti di uno stesso turno (il ragionamento è conservato insieme al messaggio nella
console, non nel messaggio salvato). Il server deve accettare il campo: llama.cpp lo fa (legge
`reasoning_content`, non `reasoning`), anche dietro LiteLLM; un provider che rifiuta i campi sconosciuti nei messaggi dà errore, e in tal caso
lascia l'impostazione su *None*.

![Il ragionamento di una parte generata](../images/reasoning-view.png)

Il ragionamento conta come parte della risposta: assegna ai modelli con ragionamento un **Max Response Tokens** più grande, altrimenti il testo potrebbe essere
troncato dopo un lungo ragionamento.

<a id="token-counting"></a>

## Conteggio dei token

Marginalia conta i token per decidere quanta parte della storia entra nel prompt. Quando può, lo chiede al provider,
e prova questi metodi in ordine:

1. l'endpoint di conteggio dei token di OpenAI (`/v1/responses/input_tokens`),
2. l'endpoint `/tokenize` di llama.cpp,
3. l'endpoint `/tokenize` di LiteLLM,
4. l'endpoint `/v1/messages/count_tokens` di LiteLLM (per i modelli Anthropic),
5. una stima locale con il tokenizer di OpenAI.

Da quel momento in poi viene usato il primo metodo che funziona. La stima locale è vicina al valore reale per la maggior parte dei modelli, ma non esatta, e questo è
un altro motivo per tenere **Max Context Size** un po' al di sotto del limite reale. I provider di tipo *Extension* contano
come stabilisce la loro estensione; quelli [Google Gemini](extensions/google-genai.md) e [Anthropic Claude](extensions/anthropic.md) chiedono il conteggio al provider.

<a id="prompt-cache"></a>

## Cache dei prompt

Ogni richiesta che Marginalia fa per un certo tipo di lavoro (una nuova parte, un'annotazione, una riscrittura, un riassunto...) porta l'intestazione
`X-Session-ID`, un hash che è lo stesso per lo stesso utente e lo stesso tipo. Un server o un proxy che mantiene una cache dei prompt può usarlo
per trovare la cache della richiesta precedente di quel tipo. Un server che non lo conosce lo ignora. Vedi
[Cache dei prompt e id di sessione](prompt-cache.md), con un esempio per uno slot di llama.cpp conservato su disco.

<a id="shared-providers"></a>

## Provider condivisi

In un'installazione con più utenti, un amministratore può **condividere** un provider: seleziona **Shared with all users** nella
finestra di dialogo del provider (la casella è presente solo per gli amministratori). Ogni utente lo trova allora nell'elenco **Model**
dei propri libri e nella propria scheda **Inference Providers**, contrassegnato *Shared* **Yes**. Gli utenti possono usarlo, ma non possono
aprirlo, vederne l'indirizzo o la chiave API, modificarlo o eliminarlo; può farlo solo il suo proprietario. I libri, i backup e i ripristini che fanno riferimento a
un provider condiviso continuano a funzionare per tutti coloro che possono vederlo.

![Un provider condiviso nella scheda Inference Providers di un utente normale](../images/provider-shared-user.png)

Condividere un provider permette agli altri utenti di consumare la quota che il proprietario ha presso il servizio. Per impedire agli utenti di aggiungere provider
propri, in modo che possano usare solo quelli condivisi, vedi
[Utenti e provider](administration/users.md#users-and-providers).
<a id="limits-of-shared-providers"></a>

## Limiti dei provider condivisi

Un amministratore può limitare ciò che ogni utente può fare con un provider condiviso. Nella scheda **Inference Providers**, l'amministratore proprietario di un provider condiviso trova nella sua riga un pulsante **Limits** (un utente con un lucchetto), che apre una tabella con i limiti impostati. **Add limit** ne crea uno nuovo: scegli l'utente e il tipo di limite.

![I limiti di un provider condiviso](../images/provider-limits.png)

| Tipo di limite | Significato |
|---|---|
| Unlimited | Nessun limite (equivale a non averne uno). |
| Token limit | L'utente può usare fino al numero indicato di token per periodo. |
| Not available | L'utente non può usare il provider; tutto ciò che gli invierebbe una richiesta fallisce. |

Un **limite di token** ha un **azzeramento** (giornaliero, settimanale a partire dal lunedì, o mensile; periodi di calendario nel fuso orario del server) e tre limiti, ognuno dei quali può essere lasciato vuoto per non porre limiti: i token **inviati**, i token **generati** e i due insieme (**in totale**). Il primo che viene raggiunto blocca l'utente fino al successivo azzeramento. Se sono impostati tutti e tre, la somma del limite degli inviati e di quello dei generati non deve essere inferiore al totale (altrimenti il totale non potrebbe mai essere raggiunto), o la finestra di dialogo rifiuta di salvare. Per esempio, un totale di 100,000 con 100,000 inviati e 20,000 generati va bene, mentre un totale di 100,000 con 20,000 inviati e 10,000 generati no.

![Aggiunta di un limite](../images/provider-limit-edit.png)

Nulla viene azzerato a orari prestabiliti: il conteggio dei token usati riparte da zero quando l'utente usa il provider (o consulta i propri limiti) per la prima volta in un nuovo periodo. La dimensione di una richiesta è nota prima dell'invio, quindi una richiesta il cui prompt porterebbe l'utente oltre il limite degli **inviati** o quello **in totale** viene rifiutata (il prompt è misurato con la stima di Marginalia, che può differire leggermente dal conteggio del servizio). I token **generati** non sono noti in anticipo: vengono contati quando la richiesta termina, perciò l'utente viene bloccato solo una volta raggiunto il limite, e l'ultima risposta può superarlo. Gli utenti che non hanno un limite nella tabella non sono limitati.

Per evitare che i token generati sforino, spunta **Hard limit** (disponibile solo con un limite dei token generati). Una richiesta riserva lo spazio per la risposta più grande che consente (il **Max Response Size** del provider, o quello più basso del protocollo) e, con un limite rigido, viene rifiutata quando quella riserva non sta in ciò che resta del limite dei generati. Di conseguenza, un limite rigido inferiore alla dimensione della risposta del provider fa rifiutare ogni richiesta; la tabella e le informazioni dell'utente mostrano *hard* accanto a un limite di questo tipo. Il limite rigido riguarda solo i token generati: il limite **in totale** può comunque essere superato dall'ultima risposta.

Ogni utente vede i provider condivisi nella propria scheda come righe di sola lettura. Il pulsante **info** (il cerchio con una *i*) di un provider condiviso mostra il suo limite personale: quanto ha usato nel periodo in corso, i limiti e quando si azzerano. Quando un limite viene raggiunto, l'editor della storia, i riassunti e le estensioni mostrano un errore invece di inviare la richiesta.

![I limiti visti da un utente, con quanto è stato usato nel periodo in corso](../images/provider-limit-info.png)

<a id="usage"></a>

## Consumo

La scheda **Inference Providers** mostra, per ogni provider, i **Tokens sent** (il prompt, "prefill") e i **Tokens generated** (la risposta, ragionamento compreso) che hai usato con esso, sommati su tutti i tuoi libri, riassunti ed estensioni. Un provider condiviso ha un conteggio separato per ogni utente, quindi vedi solo la tua parte.

Gli amministratori hanno inoltre nella scheda un pulsante **Usage per user**, che apre una tabella con ciò che ogni utente ha usato di ogni provider (token inviati, token generati, richieste e ora dell'ultima).

![Consumo per utente](../images/provider-usage.png)

I numeri sono quelli comunicati dal servizio. Se un servizio non li comunica (o se interrompi una richiesta a metà), il conteggio si basa sulla stima locale descritta in [Conteggio dei token](#token-counting), quindi quei numeri sono approssimativi. Una richiesta che fallisce prima che sia arrivato del testo non viene contata. A meno che un amministratore non abbia impostato per te un [limite](#limits-of-shared-providers) su un provider condiviso, i conteggi hanno solo valore informativo.

!!!
Marginalia chiede al servizio di comunicare il conteggio dei token (`stream_options` con `include_usage`). Per cambiare questo comportamento per un provider, inserisci un tuo `stream_options` nei suoi **Additional Parameters**, per esempio `{"stream_options": {"include_usage": false}}`: sostituisce ciò che invia Marginalia, e viene usata la stima locale.
!!!

<a id="using-a-provider-in-a-book"></a>

## Usare un provider in un libro

Ogni libro ha il suo modello nel campo **Model** della sua scheda **About**. Per usare un provider per tutti i nuovi libri, selezionalo come **Default Model** nella scheda **Settings**. Il cambio del provider di un libro ha effetto a partire dalla successiva parte generata; le parti scritte in precedenza restano come sono.

<a id="troubleshooting"></a>

## Risoluzione dei problemi

| Problema | Cosa controllare |
|---|---|
| *Failed to download model list* | L'URL termina con `/v1`, la chiave API, il server è in esecuzione e raggiungibile da Marginalia. Digita l'ID del modello se il servizio non ha un elenco dei modelli. |
| *The provider did not answer in time.* | Aumenta **Timeout (seconds)** del provider; i modelli con ragionamento possono richiedere alcuni minuti. |
| *The provider is limiting requests.* | Aspetta, oppure aumenta **Retries**. |
| *Book is missing model.* | Il libro non ha un provider. Selezionane uno in **About → Model**. |
| *Contextual limit not sufficient.* | Il prompt, anche senza alcuna parte della storia, non sta nel contesto una volta sottratti i token della risposta. Aumenta **Max Context Size** (o **Max Context Tokens** del protocollo), riduci **Max Response Tokens**, oppure accorcia i template e le voci del lorebook. |
| Il testo si interrompe a metà | **Max Response Tokens** (o **Max Reply Tokens** del protocollo) è troppo basso, soprattutto per i modelli con ragionamento. |
| Errori dall'API con il ragionamento attivo | L'API non supporta `reasoning_effort`. Disattiva **Enable Reasoning**. |
