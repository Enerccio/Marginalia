---
label: Provider di inferenza
order: 980
icon: server
---

# Provider di inferenza

Un provider di inferenza è una connessione a un modello: l'indirizzo dell'API, la chiave API, il modello e i suoi limiti. Ogni libro usa un solo provider. Puoi averne quanti ne vuoi, per esempio un grande modello cloud per la storia e uno piccolo locale per gli esperimenti, e passare un libro dall'uno all'altro in qualsiasi momento.

I provider appartengono al tuo account. Gli altri utenti non vedono né i provider né le loro chiavi API. Le chiavi API vengono salvate cifrate (vedi [La cartella dei dati](administration/index.md#the-data-folder)).

Per aggiungere un provider serve il permesso **Crea modelli propri**, che ti viene assegnato da un amministratore (gli amministratori lo hanno sempre, vedi [Permessi](administration/permissions.md)). Senza questo permesso puoi usare solo i provider che gli amministratori [condividono](#shared-providers) con te; il pulsante **Aggiungi provider di inferenza** non viene mostrato.

![La scheda Inference Providers](../images/inference-providers-list.png)

<a id="supported-apis"></a>

## API supportate

Marginalia funziona con qualsiasi API che implementi l'interfaccia **OpenAI Chat Completions** (`/v1/chat/completions`, con streaming). La maggior parte dei servizi e dei server locali la implementa:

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

Apri la scheda **Provider di inferenza** e fai clic su **Aggiungi provider di inferenza**. I provider esistenti si modificano con il pulsante a forma di penna e si eliminano con il pulsante a forma di cestino. Il pulsante di clonazione (due fogli) crea una copia di un provider con un nome che confermi (quello dell'originale con *(Copy)*): la copia ha lo stesso indirizzo, lo stesso modello, la stessa **Chiave API** (o le impostazioni dell'estensione), lo stesso ragionamento, gli stessi limiti di token e gli stessi parametri, quindi per un secondo modello sullo stesso servizio bastano un nome e un clic. La copia non è condivisa e non ha limiti né consumi propri. Puoi clonare solo i tuoi provider (non un provider condiviso da un amministratore, di cui non devi vedere la chiave) e solo se hai il permesso di creare provider.

Nella parte superiore della finestra di dialogo:

| Campo | |
|---|---|
| **Nome** | Il nome che dai al provider, mostrato quando scegli un modello per un libro. Includi il modello, ad esempio `OpenRouter - Claude Sonnet`. |
| **Tipo** | Il tipo di API: **Compatibile con OpenAI**, oppure **Estensione** per un provider fornito da un'[estensione](extensions/index.md) (è disponibile solo mentre è caricata un'estensione di questo genere, ad esempio [Google Gemini](extensions/google-genai.md) o [Anthropic Claude](extensions/anthropic.md)). Il tipo non si può cambiare dopo la creazione del provider. |
| **Provider** | Solo per il tipo **Estensione**: indica di quale estensione è questo provider. Le sue impostazioni compaiono nella scheda *Impostazioni per tipo*. |
| **Limite di classificazione dei contenuti** | Vuoto (nessun limite), **Generale**, **Per adulti** o **Esplicito**: i lorebook con una classificazione superiore, e i loro sotto-lorebook, non vengono mai inviati a questo modello, e nemmeno le voci e le sezioni di voci con una classificazione superiore. Vedi [Classificazione dei contenuti](lorebooks/lorebooks.md#content-ratings). Un clone conserva il limite. |

<a id="per-type-settings"></a>

### Impostazioni per tipo

![Impostazioni per tipo con l'elenco dei modelli caricato](../images/inference-provider.png)

La scheda è più alta della finestra di dialogo e si può scorrere. I campi in basso:

![Timeout, tentativi, parametri aggiuntivi e Prova la connessione](../images/inference-provider-2.png)

| Campo | |
|---|---|
| **URL OpenAI (termina con /v1)** | L'indirizzo di base dell'API, vedi [la tabella sopra](#supported-apis). Senza `/chat/completions`. |
| **Chiave API** | La chiave del servizio. Un server locale di solito non la controlla: lascia il campo vuoto e Marginalia invia il segnaposto `none`. |
| **Modello** | Il modello da usare. Fai clic su **Aggiorna** per caricare l'elenco dei modelli dall'API, oppure scrivi tu l'ID del modello (ad esempio `anthropic/claude-sonnet-4.5` su OpenRouter). |
| **Timeout (secondi)** | Quanto aspettare che l'API risponda e, una volta che ha iniziato a scrivere, che arrivi altro testo. Il valore predefinito è 300. I modelli di ragionamento possono impiegare minuti prima di produrre il primo testo; una richiesta che non riceve nulla per tutto questo tempo fallisce con un messaggio di timeout (il ragionamento di un modello conta come testo, quindi un modello che continua a ragionare non viene interrotto). Una modifica vale dalla richiesta successiva, anche per un agente che sta lavorando. |
| **Tentativi** | Quante volte viene ripetuta una richiesta quando l'API risponde con un limite di frequenza (429) o un errore del server (5xx), oppure non è raggiungibile. L'attesa tra un tentativo e l'altro aumenta, e un'intestazione `Retry-After` dell'API viene rispettata. Il valore predefinito è 2, 0 disattiva i nuovi tentativi. Viene ritentato solo l'avvio di una richiesta, il testo già arrivato non viene mai scritto due volte. Anche le [annotazioni](books/annotations.md), il [Knowledge Tracker](extensions/knowledge-tracker.md) e lo [State Tracker](extensions/state-tracker.md) ripetono la richiesta, lo stesso numero di volte, quando la risposta del modello è arrivata ma non si riesce a leggere (un JSON non valido). |
| **Tokenizer** | Come Marginalia conta i token dei testi per questo provider. **Automatico** (il valore predefinito) prova uno dopo l'altro gli endpoint di tokenizzazione del server (OpenAI, llama.cpp, LiteLLM) e usa il primo che risponde, oppure una stima locale se non risponde nessuno. Scegline uno per usare solo quello, oppure **LOCAL_TOKKIT** per la stima locale che non chiama mai il server (utile quando il conteggio costringerebbe il server a caricare un altro modello). Un modello con un **Blocco GPU** viene contato automaticamente con la stima locale mentre la GPU è occupata da qualcos'altro, così il conteggio non lo carica mai al di fuori del suo turno sulla GPU. Qui è elencato anche un tokenizer fornito da un plugin; riceve l'indirizzo, il modello e il testo, mai la chiave API, e solo quando lo scegli. **Prova il tokenizer** conta un testo di esempio con ciò che il provider proverebbe e mostra la risposta di ciascuno. Quando crei un provider, un tokenizer di un plugin adatto all'indirizzo è preselezionato finché non ne scegli uno tu. |
| **Rinvia il ragionamento** | Se il modello riceve di nuovo il proprio ragionamento nella richiesta successiva, vedi [Rinvia il ragionamento](#send-the-thinking-back). Solo per i provider compatibili con OpenAI: i provider Anthropic e Google inviano da sé ciò che serve alle loro API. |
| **Parametri aggiuntivi** | Un oggetto JSON con campi extra per ogni richiesta a questo provider, ad esempio `{"top_k": 40, "min_p": 0.05}` per un server locale, oppure `{"provider": {"order": ["anthropic"]}}` per OpenRouter. Un campo impostato qui prevale sulla stessa impostazione del [protocollo](protocols.md) (ad esempio `temperature`) o del limite di risposta (`max_completion_tokens`). Deve essere un oggetto JSON valido oppure vuoto. |

Quando modifichi un provider esistente, la chiave API non viene mostrata di nuovo. Resta invariata, a meno che tu non faccia clic su **Reimposta la chiave API** e ne inserisca una nuova.

**Aggiorna** chiede all'API l'elenco dei modelli (`/v1/models`) usando l'URL e la chiave del modulo. Se fallisce con *Failed to download model list*, controlla l'URL (deve terminare con `/v1`), la chiave e che il server sia in esecuzione. Alcuni servizi non elencano i modelli; in questo caso scrivi l'ID del modello.

**Prova la connessione** verifica i valori del modulo senza salvare: chiede all'API l'elenco dei modelli e poi una risposta di un solo token dal **Modello** selezionato, senza nuovi tentativi. Un messaggio di successo significa che URL, chiave e modello funzionano insieme. In caso di errore viene indicata la causa (vedi [Messaggi di errore](#error-messages)). Alcuni servizi non hanno un elenco dei modelli; per la prova basta allora la risposta di un solo token.

<a id="general-settings"></a>

### Impostazioni generali

![Impostazioni generali di un provider di inferenza](../images/inference-provider-general.png)

| Campo | |
|---|---|
| **Dimensione massima del contesto** | Obbligatorio. Quanti token accetta il modello in totale, prompt e risposta insieme. |
| **Token massimi di risposta** | Obbligatorio. La risposta più lunga che il modello può scrivere. Viene inviato all'API come `max_completion_tokens`, e altrettanto spazio del contesto viene lasciato libero per la risposta. Deve essere inferiore a *Dimensione massima del contesto*. |
| **Connessioni** | Quante richieste possono essere in corso contemporaneamente verso questo modello: tutte, di ogni utente e di ogni tipo (la tua generazione, una richiesta secondaria, una traduzione, un'annotazione, gli [agenti](agents.md#one-model-several-agents), i plugin). Le altre aspettano il loro turno, nell'ordine in cui sono arrivate; una generazione che deve aspettare mostra *Waiting for the model: N requests before this one*, e **Interrompi** la toglie dalla coda. **1** (il valore predefinito) per un server locale con un solo slot (una GPU); un modello cloud che risponde a più richieste insieme può averne di più, così una richiesta secondaria può essere eseguita in parallelo a una generazione. |
| **Blocco GPU** | Solo se l'amministratore ha configurato delle [GPU](administration/gpus.md): il blocco della GPU su cui gira questo modello, quando la scheda è condivisa con altri modelli o con server di immagini e voce. Ogni richiesta aspetta allora il suo turno sulla GPU (contato insieme alle richieste che la precedono) e, se la GPU è occupata da qualcos'altro, prima la libera e carica questo modello con i passaggi del blocco. Vuoto: nessun blocco. |
| **Multimodale (accetta immagini)** | Il modello capisce le immagini, quindi le [immagini delle voci del lorebook](lorebooks/lorebooks.md#editing-in-full-screen) usate in un turno vengono inviate insieme al loro testo. Disattivato per impostazione predefinita: attivalo solo per un modello che accetta immagini, perché un modello senza capacità visive rifiuta la richiesta e il turno fallisce. Le immagini delle voci nel blocco del lore vanno in un messaggio a parte subito dopo il prompt di sistema (con una breve risposta del modello), le altre insieme al tuo prompt. |
| **Posizione delle immagini** | (con *Multimodale*) Dove vanno le immagini. *Nel messaggio di sistema* (solo per provider compatibili con OpenAI): le immagini del blocco del lore vanno nel messaggio di sistema stesso, accanto al testo del lore; solo per un server e un chat template che accettano immagini in quel punto, la maggior parte non lo fa e la richiesta fallisce. *Prima del testo del messaggio dell'utente*: ogni immagine va prima del testo del suo messaggio, come richiede Gemma 4. *Dopo il testo del messaggio dell'utente* (il valore predefinito): dopo il testo. Audio e file seguono sempre il testo. |
| **Definizioni delle funzioni** | Dove il modello legge le funzioni che può chiamare (negli [agenti](agents.md), nelle richieste secondarie e nei plugin che offrono funzioni). *Nel messaggio di sistema* (il valore predefinito): solo come tools della richiesta, che il chat template del modello inserisce nel turno di sistema. *Prima* / *Dopo il testo del messaggio dell'utente*: vengono anche scritte per esteso all'inizio o alla fine dell'ultimo messaggio dell'utente. I tools vengono sempre inviati comunque, perché al server servono per riconoscere una chiamata. |
| **Regola delle chiamate di funzione**, **Posizione della regola** | Una regola aggiunta a ogni richiesta che offre funzioni, per i modelli che scrivono una chiamata come testo nella risposta invece di eseguirla, o che smettono di fare chiamate. Ad esempio: *Agisci solo tramite chiamate di funzione. Non scrivere mai una chiamata come testo nella risposta; per usare una funzione, chiamala.* La posizione indica dove va la regola: nel messaggio di sistema, oppure all'inizio o alla fine dell'ultimo messaggio dell'utente (il valore predefinito); Gemma 4 la segue molto meglio nel messaggio dell'utente. Vuoto: nessuna regola. |
| **Unisci ruoli consecutivi** | Prima dell'invio di una richiesta, i messaggi consecutivi dello stesso ruolo (utente, utente, utente) vengono uniti in un unico messaggio, separati da una riga vuota. Usala con un server llama.cpp e un modello con sliding window attention (Gemma) quando un plugin inserisce un blocco come messaggio dell'utente subito prima del tuo ultimo messaggio (ad esempio il Knowledge Tracker o lo State Tracker): il blocco diventa così l'inizio dell'ultimo messaggio dell'utente, dove llama.cpp conserva un checkpoint del prompt, quindi la storia che lo precede resta in cache e viene riletta solo la parte finale. Le chiamate di funzione e i loro risultati non vengono mai uniti, e nemmeno due messaggi che contengono entrambi immagini. |
| **Richiede jailbreak**, **Prompt di jailbreak** | Un prompt aggiuntivo per i modelli che si rifiutano di scrivere certi contenuti. Se la casella è selezionata, il prompt di jailbreak viene messo proprio all'inizio del prompt. |
| **Abilita il ragionamento**, **Impegno di ragionamento** | Per i modelli di ragionamento ("thinking"), vedi [Modelli di ragionamento](#reasoning-models). |

Marginalia lascia libera per la risposta una parte del contesto pari ai **Token massimi di risposta** e riempie il resto con il prompt: vengono conteggiati i template, le voci del [lorebook](lorebooks/index.md) e i [riassunti](books/summaries.md), e le parti più vecchie della storia che non ci stanno vengono escluse. Con un contesto di 32 000 token e risposte fino a 2 000 token, al prompt spettano 30 000 token.

Prendi il valore di **Dimensione massima del contesto** dalla documentazione del servizio e impostalo un po' più basso: i conteggi dei token non sono sempre esatti, e una richiesta che supera il limite reale fallisce. Un [protocollo](protocols.md) può abbassare entrambi i limiti per alcuni libri, ma non alzarli.
<a id="error-messages"></a>

## Messaggi di errore

Quando l'API rifiuta una richiesta, Marginalia dice che cosa correggere invece di mostrare un errore interno, seguito da ciò che ha risposto l'API stessa:

![Un errore del provider mostrato all'utente](../images/error-dialog.png)

| Messaggio | Causa |
|---|---|
| *The provider rejected the API key.* | **Chiave API** errata, scaduta o mancante. |
| *La chiave API non è autorizzata a usare questo modello o questo endpoint.* | La chiave è valida ma non ha accesso al modello. |
| *The provider does not know the configured model.* | **Modello** errato; usa **Aggiorna** per vedere i nomi noti all'API. |
| *Nothing was found at the configured URL.* | **OpenAI URL** errato; di solito termina con `/v1`. |
| *The prompt does not fit into the context of the model.* | **Dimensione massima del contesto** è superiore a quanto il modello accetta davvero. Riducila. |
| *The provider is limiting requests.* | Limite di frequenza o quota esaurita, anche dopo i nuovi tentativi. |
| *The provider failed to process the request.* | Il servizio ha un problema (5xx), anche dopo i nuovi tentativi. |
| *The provider did not answer in time.* | Aumenta **Timeout (secondi)**, oppure controlla il server. |
| *Cannot connect to the provider.* | Il server non è in esecuzione o non è raggiungibile da Marginalia, oppure l'URL contiene un errore di battitura. |
| *The provider rejected the request.* | Un altro rifiuto, spesso un campo non supportato in **Parametri aggiuntivi** o un ragionamento che il modello non supporta. |

<a id="warning-before-sending"></a>

## Avviso prima dell'invio

Marginalia riempie il contesto solo fino a **Dimensione massima del contesto** meno **Token massimi di risposta**. Se il prompt finito è comunque più grande (per esempio perché un'estensione ha aggiunto del testo, o il conteggio dei token era sbagliato), prima dell'invio della richiesta un avviso mostra le dimensioni stimate. La richiesta viene inviata lo stesso; l'API può rifiutarla o tagliare il prompt.

![L'avviso su un prompt che potrebbe non starci](../images/context-warning.png)

<a id="reasoning-models"></a>

## Modelli con ragionamento

I modelli con ragionamento pensano prima di rispondere. Con **Abilita il ragionamento** selezionato, Marginalia invia all'API l'**Impegno di ragionamento** scelto (*Nessuno*, *Basso*, *Medio* o *Alto*) come `reasoning_effort`. Un impegno maggiore di solito significa un testo meglio pianificato, ma risposte più lente e più costose. Non tutte le API supportano il parametro; se le richieste falliscono con il ragionamento abilitato, disattivalo.

Alcuni modelli accettano altri valori: il modello di chat di un modello locale può volere `xhigh` o `off`, e rifiutare `medium`. Scegli *Personalizzato* e digita il valore in **Impegno di ragionamento personalizzato**; viene inviato esattamente come lo scrivi (finché il campo è vuoto non viene inviato nulla). I provider delle estensioni (Anthropic, Google Gen AI, Grok) non usano il testo e lasciano che il modello pensi secondo la sua impostazione predefinita.

Quando il modello restituisce il suo ragionamento (come `reasoning_content` o `reasoning`, a seconda del server), questo compare sopra la parte generata sotto **Mostra il ragionamento**. Il ragionamento non fa parte della storia e non viene rinviato al modello, a meno che tu non imposti **Rinvia il ragionamento** (vedi sotto).

<a id="send-the-thinking-back"></a>

### Rinvia il ragionamento

**Rinvia il ragionamento** (in *Impostazioni per tipo* di un provider compatibile con OpenAI) stabilisce se il ragionamento del modello gli viene restituito, come `reasoning_content` del suo messaggio precedente, nella richiesta successiva:

| Valore | |
|---|---|
| **Nessuno** (predefinito) | Mai. È la scelta giusta per la maggior parte dei modelli e dei server, e per le API che rifiutano un campo sconosciuto. |
| **Tra le chiamate agli strumenti** | Solo finché proseguono le chiamate agli strumenti di una stessa risposta: il modello che ha chiamato uno strumento riceve indietro il proprio ragionamento insieme al risultato. Un tuo nuovo messaggio riparte senza il vecchio ragionamento. È ciò che Google chiede per Gemma 4 (*i ragionamenti non vanno rimossi tra le chiamate di funzione*, ma vanno rimossi tra un turno e l'altro). |
| **Sempre** | Anche con le risposte precedenti che hanno un ragionamento, dove la chat lo conserva (lo fa la procedura guidata per la trama dello Schema dell'arco). Un server il cui modello di chat elimina da sé i vecchi ragionamenti, come quello di Gemma 4, lo ignora. |

Vale per il ciclo degli strumenti (la procedura guidata per la trama, i generatori che usano strumenti) e per gli agenti: un agente riceve indietro il ragionamento dei suoi passaggi precedenti finché proseguono le chiamate agli strumenti di uno stesso turno (il ragionamento è conservato con il messaggio nella console, non nel messaggio salvato). Il server deve accettare il campo: llama.cpp lo fa (legge `reasoning_content`, non `reasoning`), anche dietro LiteLLM; un provider che rifiuta i campi sconosciuti nei messaggi dà errore, e in tal caso lascialo su *Nessuno*.

![Ragionamento di una parte generata](../images/reasoning-view.png)

Il ragionamento conta ai fini della risposta: assegna ai modelli con ragionamento un valore più alto di **Token massimi di risposta**, altrimenti il testo potrebbe essere troncato dopo un lungo ragionamento.

<a id="token-counting"></a>

## Conteggio dei token

Marginalia conta i token per decidere quanta parte della storia sta nel prompt. Quando può lo chiede al provider, e prova questi metodi nell'ordine:

1. l'endpoint di conteggio dei token di OpenAI (`/v1/responses/input_tokens`),
2. l'endpoint `/tokenize` di llama.cpp,
3. l'endpoint `/tokenize` di LiteLLM,
4. l'endpoint `/v1/messages/count_tokens` di LiteLLM (per i modelli Anthropic),
5. una stima locale con il tokenizer di OpenAI.

Da quel momento in poi viene usato il primo metodo che funziona. La stima locale è vicina al valore reale per la maggior parte dei modelli ma non è esatta, il che è un altro motivo per tenere **Dimensione massima del contesto** un po' al di sotto del limite effettivo. I provider di tipo *Estensione* contano come indicato dalla loro estensione; quelli di [Google Gemini](extensions/google-genai.md) e [Anthropic Claude](extensions/anthropic.md) chiedono il conteggio al provider.

<a id="prompt-cache"></a>

## Cache dei prompt

Ogni richiesta che Marginalia fa per un tipo di lavoro (una nuova parte, un'annotazione, una riscrittura, un riassunto...) porta l'intestazione `X-Session-ID`, un hash che è uguale per lo stesso utente e lo stesso tipo. Un server o un proxy che mantiene una cache dei prompt può usarlo per trovare la cache della richiesta precedente di quel tipo. Un server che non lo conosce lo ignora. Vedi [Cache dei prompt e id di sessione](prompt-cache.md), con un esempio per uno slot di llama.cpp conservato su disco.

<a id="shared-providers"></a>

## Provider condivisi

In un'installazione con più utenti, un amministratore può **condividere** un provider: seleziona **Condiviso con tutti gli utenti** nella finestra del provider (la casella c'è solo per gli amministratori). Ogni utente lo trova quindi nell'elenco **Modello** dei propri libri e nella scheda **Provider di inferenza**, contrassegnato *Condiviso* **Sì**. Può usarlo, ma non può aprirlo, vederne l'indirizzo o la chiave API, modificarlo o eliminarlo; può farlo solo il proprietario. I libri, i backup e i ripristini che fanno riferimento a un provider condiviso continuano a funzionare per chiunque possa vederlo.

![Un provider condiviso nella scheda Provider di inferenza di un utente normale](../images/provider-shared-user.png)

Condividere un provider permette agli altri utenti di consumare la quota del proprietario presso il servizio. Per impedire agli utenti di aggiungere provider propri, in modo che possano usare solo quelli condivisi, vedi [Utenti e provider](administration/users.md#users-and-providers).
<a id="limits-of-shared-providers"></a>

## Limiti dei provider condivisi

Un amministratore può limitare ciò che ogni utente può fare con un provider condiviso. Nella scheda **Provider di inferenza**, l'amministratore proprietario di un provider condiviso ha nella riga corrispondente un pulsante **Limiti** (un utente con un lucchetto), che apre una tabella con i limiti impostati. **Aggiungi limite** ne crea uno nuovo: scegli l'utente e un tipo di limite.

![I limiti di un provider condiviso](../images/provider-limits.png)

| Tipo di limite | Significato |
|---|---|
| Unlimited | Nessun limite (è come non averne). |
| Token limit | L'utente può usare fino al numero di token indicato per periodo. |
| Not available | L'utente non può usare il provider; qualsiasi operazione che gli invierebbe una richiesta fallisce. |

Un **token limit** ha un **reset** (giornaliero, settimanale dal lunedì o mensile; periodi di calendario nel fuso orario del server) e tre limiti, ciascuno dei quali può essere lasciato vuoto per non porre alcun limite: i token **inviati**, i token **generati** e la somma dei due (**in totale**). Il primo che viene raggiunto blocca l'utente fino al reset successivo. Se sono impostati tutti e tre, la somma del limite degli inviati e di quello dei generati non deve essere inferiore al totale (altrimenti il totale non potrebbe mai essere raggiunto), e in tal caso la finestra di dialogo rifiuta di salvare. Per esempio, un totale di 100,000 con 100,000 inviati e 20,000 generati va bene, mentre un totale di 100,000 con 20,000 inviati e 10,000 generati no.

![Aggiunta di un limite](../images/provider-limit-edit.png)

Nulla viene azzerato a orari prestabiliti: il conteggio dei token usati riparte da zero quando l'utente usa il provider (o consulta i propri limiti) per la prima volta in un nuovo periodo. La dimensione di una richiesta è nota prima dell'invio, quindi una richiesta il cui prompt porterebbe l'utente oltre il limite degli **inviati** o **in totale** viene rifiutata (il prompt è misurato con la stima di Marginalia, che può differire un po' dal conteggio del servizio). I token **generati** non sono noti in anticipo: vengono contati al termine della richiesta, perciò l'utente viene bloccato solo una volta raggiunto il limite, e l'ultima risposta può superarlo. Gli utenti senza un limite nella tabella non sono soggetti a limitazioni.

Per evitare che i token generati superino il limite, spunta **Hard limit** (disponibile solo con un limite sui token generati). Una richiesta riserva spazio per la risposta più grande che consente (la **Max Response Size** del provider, oppure quella, se inferiore, del protocollo) e, con un limite rigido, viene rifiutata quando questa riserva non rientra in ciò che resta del limite dei token generati. Di conseguenza, un limite rigido inferiore alla dimensione della risposta del provider fa rifiutare ogni richiesta; la tabella e le informazioni per l'utente mostrano *rigido* accanto a un limite di questo tipo. Il limite rigido riguarda solo i token generati: il limite **in totale** può comunque essere superato dall'ultima risposta.

Ogni utente vede nella propria scheda i provider condivisi come righe in sola lettura. Il pulsante **info** (il cerchio con una *i*) di un provider condiviso mostra il suo limite personale: quanto ha usato nel periodo corrente, i limiti e quando si azzerano. Quando un limite viene raggiunto, l'editor della storia, i riassunti e le estensioni mostrano un errore invece di inviare la richiesta.

![I limiti che vede un utente, con quanto usato nel periodo corrente](../images/provider-limit-info.png)

<a id="usage"></a>

## Utilizzo

La scheda **Provider di inferenza** mostra, per ogni provider, i **Token inviati** (il prompt, "prefill") e i **Token generati** (la risposta, ragionamento incluso) che hai usato con quel provider, sommati su tutti i tuoi libri, riassunti ed estensioni. Un provider condiviso ha un conteggio separato per ogni utente, quindi vedi solo la tua parte.

Gli amministratori dispongono nella scheda anche di un pulsante **Utilizzo per utente**, che apre una tabella con ciò che ogni utente ha usato di ogni provider (token inviati, token generati, richieste e data e ora dell'ultima).

![Utilizzo per utente](../images/provider-usage.png)

I numeri sono quelli riportati dal servizio. Se un servizio non li riporta (o se interrompi una richiesta a metà), il conteggio si basa sulla stima locale descritta in [Conteggio dei token](#token-counting), quindi quei numeri sono approssimativi. Una richiesta che fallisce prima che arrivi del testo non viene contata. A meno che un amministratore non abbia impostato per te un [limite](#limits-of-shared-providers) su un provider condiviso, i conteggi sono solo informativi.

!!!
Marginalia chiede al servizio di riportare il conteggio dei token (`stream_options` con `include_usage`). Per modificare questo comportamento per un provider, inserisci il tuo `stream_options` nei suoi **Parametri aggiuntivi**, per esempio `{"stream_options": {"include_usage": false}}`: sostituisce ciò che invia Marginalia, e viene usata la stima locale.
!!!

<a id="using-a-provider-in-a-book"></a>

## Usare un provider in un libro

Ogni libro ha il suo modello nel campo **Modello** della sua scheda **Informazioni**. Per usare un provider per tutti i nuovi libri, selezionalo come **Modello predefinito** nella scheda **Impostazioni**. Il cambio di provider di un libro ha effetto dalla successiva parte generata; le parti scritte in precedenza restano come sono.

<a id="troubleshooting"></a>

## Risoluzione dei problemi

| Problema | Cosa controllare |
|---|---|
| *Failed to download model list* | L'URL termina con `/v1`, la chiave API, il server è in esecuzione e raggiungibile da Marginalia. Se il servizio non ha un elenco dei modelli, digita l'ID del modello. |
| *The provider did not answer in time.* | Aumenta il **Timeout (secondi)** del provider; i modelli con ragionamento possono impiegare diversi minuti. |
| *The provider is limiting requests.* | Attendi, oppure aumenta i **Tentativi**. |
| *Al libro manca il modello.* | Il libro non ha un provider. Selezionane uno in **Informazioni → Modello**. |
| *Limite di contesto insufficiente.* | Il prompt, anche senza la storia, non entra nel contesto al netto dei token della risposta. Aumenta la **Dimensione massima del contesto** (o i **Token massimi di contesto** del protocollo), riduci i **Token massimi di risposta**, oppure accorcia i template e le voci del lorebook. |
| Il testo si interrompe a metà | **Token massimi di risposta** (o il valore **Token massimi di risposta** del protocollo) è troppo basso, soprattutto per i modelli con ragionamento. |
| Errori dall'API con il ragionamento attivo | L'API non supporta `reasoning_effort`. Disattiva **Abilita il ragionamento**. |
